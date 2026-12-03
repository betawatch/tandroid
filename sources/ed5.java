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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class ed5 extends ky0 implements as7, VoIPService.StateListener, ta4 {
    public static ed5 o5;
    public static boolean p5;
    public static boolean q5;
    public static boolean r5;
    public static boolean s5;
    public final kc5 A1;
    public final l79 A2;
    public float A3;
    public boolean A4;
    public final un B1;
    public boolean B2;
    public dd5 B3;
    public boolean B4;
    public final sa5 C1;
    public final dl0 C2;
    public dd5 C3;
    public RenderNode C4;
    public final xb5 D1;
    public final dl0 D2;
    public long D3;
    public float D4;
    public final zc5 E1;
    public float E2;
    public float E3;
    public final String[] E4;
    public final mc5 F1;
    public float F2;
    public float F3;
    public ObjectAnimator F4;
    public final sb5 G1;
    public float G2;
    public boolean G3;
    public ObjectAnimator G4;
    public final TextView H1;
    public RadialGradient H2;
    public boolean H3;
    public final nb5 H4;
    public final qb5 I1;
    public final Matrix I2;
    public int I3;
    public uf5 I4;
    public final ura J1;
    public final Paint J2;
    public float J3;
    public ld5 J4;
    public final lc5 K1;
    public float K2;
    public int K3;
    public fe5 K4;
    public final ura L1;
    public float L2;
    public boolean L3;
    public jd5 L4;
    public final uc5 M1;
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
    public le2 P2;
    public final za5 P3;
    public AnimatorSet P4;
    public final ImageView Q1;
    public final boolean Q2;
    public final fb5 Q3;
    public hc5 Q4;
    public final yd5 R1;
    public final String R2;
    public final tb5 R3;
    public int R4;
    public final int S1;
    public final ad5 S2;
    public float S3;
    public int S4;
    public final RadialProgressView T1;
    public final qa5 T2;
    public ActionBarPopupWindow$ActionBarPopupWindowLayout T3;
    public int T4;
    public final Drawable U1;
    public final ta5 U2;
    public boolean U3;
    public int U4;
    public final View V1;
    public final Paint V2;
    public boolean V3;
    public int V4;
    public AnimatorSet W1;
    public final LinearLayout W2;
    public tr5 W3;
    public int W4;
    public LaunchActivity X1;
    public final r7 X2;
    public oc5 X3;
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
    public final va5 a4;
    public int a5;
    public gk5 b2;
    public final a8 b3;
    public final mc9 b4;
    public int b5;
    public gk5 c2;
    public final a8 c3;
    public final nf5 c4;
    public int c5;
    public int d2;
    public final a8 d3;
    public final kd5 d4;
    public int d5;
    public sc5 e2;
    public final a8 e3;
    public ViewTreeObserver.OnPreDrawListener e4;
    public int e5;
    public final ArrayList f2;
    public final uc6 f3;
    public final gf1 f4;
    public int f5;
    public ec5 g2;
    public final wc6 g3;
    public boolean g4;
    public int g5;
    public final bb5 h1;
    public boolean h2;
    public final tc6 h3;
    public final ArrayList h4;
    public final ic5 h5;
    public final ga5 i1;
    public long i2;
    public final a8 i3;
    public boolean i4;
    public Boolean i5;
    public final k5 j1;
    public boolean j2;
    public final a8 j3;
    public final r95 j4;
    public Integer j5;
    public final ma5 k1;
    public boolean k2;
    public final a8 k3;
    public final ra5 k4;
    public final cn0 k5;
    public final nsc l1;
    public final RectF l2;
    public final a8 l3;
    public final go3 l4;
    public final cn0 l5;
    public final nsc m1;
    public boolean m2;
    public final a8 m3;
    public final r95 m4;
    public final ua4 m5;
    public final nsc n1;
    public boolean n2;
    public final a8 n3;
    public final LongSparseIntArray n4;
    public final cn0 n5;
    public final nsc o1;
    public float o2;
    public final a8 o3;
    public final db5 o4;
    public final nsc p1;
    public vb5 p2;
    public final a8 p3;
    public final ab5 p4;
    public final nsc q1;
    public TLRPC.Peer q2;
    public final LinearLayout q3;
    public LinearLayout q4;
    public final nsc r1;
    public TLObject r2;
    public final TextView r3;
    public boolean r4;
    public final na5 s1;
    public final Paint s2;
    public final o9d s3;
    public final l79 s4;
    public final Paint t1;
    public final ArrayList t2;
    public r95 t3;
    public byte t4;
    public final mb5 u1;
    public final ArrayList u2;
    public mh5 u3;
    public boolean u4;
    public final lb5 v1;
    public final ArrayList v2;
    public byte v3;
    public final View v4;
    public final jb5 w1;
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
    public r99 z1;
    public final l79 z2;
    public final dd5[] z3;
    public final wa5 z4;

    public ed5(final LaunchActivity launchActivity, k5 k5Var, le2 le2Var, TLRPC.Chat chat, TLRPC.InputPeer inputPeer, boolean z, String str) {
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
        this.s3 = new o9d(new r95(this, (byte) 4));
        byte b = 0;
        this.v3 = (byte) 0;
        this.x3 = new Paint(7);
        this.y3 = new Paint(7);
        this.z3 = new dd5[8];
        this.A3 = 1.0f;
        this.L3 = true;
        this.M3 = new int[4];
        this.N3 = new ArrayList();
        this.O3 = new ArrayList();
        this.f4 = new gf1();
        this.h4 = new ArrayList();
        this.j4 = new r95(this, b);
        this.k4 = new ra5(this);
        this.l4 = new go3((byte) 13);
        this.m4 = new r95(this, (byte) 2);
        this.n4 = new LongSparseIntArray();
        this.y4 = new int[2];
        this.B4 = true;
        this.E4 = new String[2];
        this.O4 = -1;
        this.h5 = new ic5(this);
        j63 j63Var = j63.f;
        this.k5 = new cn0(2, this, j63Var, 350L);
        this.l5 = new cn0(3, this, j63Var, 220L, true);
        this.m5 = new ua4(4, this, j63Var, 350L);
        final ed5 ed5Var = this;
        ed5Var.n5 = new cn0(5, this, j63Var, 350L);
        ol.T(ed5Var.getWindow());
        ed5Var.Q0 = true;
        ed5Var.j1 = k5Var;
        ed5Var.P2 = le2Var;
        ed5Var.N2 = inputPeer;
        ed5Var.O2 = chat;
        ed5Var.R2 = str;
        ed5Var.a = k5Var.a;
        ed5Var.Q2 = z;
        ed5Var.H0 = new v73();
        ed5Var.O0 = true;
        ed5Var.P0 = true;
        ed5Var.S1 = zg7.s1(ed5Var.a).l4.D.f();
        ed5Var.U = true;
        r5 = false;
        q5 = false;
        s5 = false;
        ed5Var.x0 = new cb5(ed5Var);
        ed5Var.r = true;
        ed5Var.h = true;
        if (Build.VERSION.SDK_INT >= 30) {
            ed5Var.getWindow().setNavigationBarColor(-16777216);
        }
        ed5Var.s = true;
        ed5Var.E0 = -1;
        ed5Var.H4 = new nb5(ed5Var);
        ed5Var.setOnDismissListener(new x95(ed5Var, b));
        ed5Var.o0 = (byte) 75;
        zc5 zc5Var = new zc5(ed5Var, launchActivity);
        ed5Var.E1 = zc5Var;
        wi2 wi2Var = new wi2(true);
        int i2 = xtb.hh;
        wi2Var.b(xtb.u0(i2));
        wi2Var.d();
        xb5 xb5Var = new xb5(ed5Var, launchActivity, wi2Var);
        ed5Var.D1 = xb5Var;
        xb5Var.setSubtitle("");
        xb5Var.getSubtitleTextView().setVisibility(0);
        xb5Var.u();
        xb5Var.getAdditionalSubtitleTextView().setPadding(ol.M(24.0f), 0, 0, 0);
        ol.R3(1.0f, xb5Var.getAdditionalSubtitleTextView(), ed5Var.i4, false);
        xb5Var.getAdditionalSubtitleTextView().setTextColor(xtb.u0(i2));
        int i3 = xtb.ch;
        vub.l(xb5Var, 6, i3, null);
        xb5Var.setBackButtonImage(R.drawable.ic_ab_back);
        xb5Var.setOccupyStatusBar(false);
        xb5Var.setAllowOverlayTitle(false);
        int i4 = xtb.Yg;
        vub.l(xb5Var, 1, i4, null);
        vub.l(xb5Var, 3, xtb.z8, null);
        vub.c(xb5Var, i4);
        vub.l(xb5Var, 6, i3, null);
        xb5Var.setActionBarMenuOnItemClick(new fc5(ed5Var, launchActivity));
        TLRPC.InputPeer groupCallPeer = inputPeer != null ? inputPeer : VoIPService.getSharedInstance().getGroupCallPeer();
        if (groupCallPeer == null) {
            TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
            ed5Var.q2 = tL_peerUser;
            i = i4;
            tL_peerUser.user_id = k5Var.e().e();
        } else {
            i = i4;
            if (groupCallPeer instanceof TLRPC.TL_inputPeerChannel) {
                TLRPC.TL_peerChannel tL_peerChannel = new TLRPC.TL_peerChannel();
                ed5Var.q2 = tL_peerChannel;
                tL_peerChannel.channel_id = groupCallPeer.channel_id;
            } else if (groupCallPeer instanceof TLRPC.TL_inputPeerUser) {
                TLRPC.TL_peerUser tL_peerUser2 = new TLRPC.TL_peerUser();
                ed5Var.q2 = tL_peerUser2;
                tL_peerUser2.user_id = groupCallPeer.user_id;
            } else if (groupCallPeer instanceof TLRPC.TL_inputPeerChat) {
                TLRPC.TL_peerChat tL_peerChat = new TLRPC.TL_peerChat();
                ed5Var.q2 = tL_peerChat;
                tL_peerChat.chat_id = groupCallPeer.chat_id;
            }
        }
        VoIPService.audioLevelsCallback = new s95(ed5Var, (byte) 2);
        k5Var.c().b(ed5Var, es7.v2);
        k5Var.c().b(ed5Var, es7.M0);
        k5Var.c().b(ed5Var, es7.T);
        k5Var.c().b(ed5Var, es7.u1);
        k5Var.c().b(ed5Var, es7.A2);
        k5Var.c().b(ed5Var, es7.E0);
        k5Var.c().b(ed5Var, es7.j0);
        k5Var.c().b(ed5Var, 2);
        k5Var.c().b(ed5Var, es7.y2);
        k5Var.c().b(ed5Var, es7.x2);
        k5Var.c().b(ed5Var, es7.T3);
        es7.e().b(ed5Var, es7.Q4);
        es7.e().b(ed5Var, es7.C2);
        ed5Var.U1 = launchActivity.getResources().getDrawable(R.drawable.sheet_shadow_round).mutate();
        l79 l79Var = new l79(R.raw.voip_filled, ol.M(46.0f), ol.M(46.0f), true, null);
        ed5Var.z2 = l79Var;
        ed5Var.A2 = new l79(R.raw.hand_2, ol.M(46.0f), ol.M(46.0f), true, null);
        kc5 kc5Var = new kc5(ed5Var, launchActivity);
        ed5Var.A1 = kc5Var;
        ed5Var.b = kc5Var;
        kc5Var.setClipToPadding(false);
        ed5Var.b.setFocusable(true);
        ed5Var.b.setFocusableInTouchMode(true);
        ed5Var.b.setWillNotDraw(false);
        ViewGroup viewGroup = ed5Var.b;
        int i5 = ed5Var.s0;
        viewGroup.setPadding(i5, 0, i5, 0);
        ed5Var.b.setKeepScreenOn(true);
        ed5Var.b.setClipChildren(false);
        ed5Var.O1 = new ImageReceiver(ed5Var.b);
        if (inputPeer != null) {
            ura uraVar = new ura(launchActivity);
            ed5Var.J1 = uraVar;
            uraVar.setGravity(17);
            uraVar.setTextColor(-1);
            uraVar.setTypeface(ol.o());
            uraVar.setTextSize(18);
            uraVar.k(pf6.L0(2131743073));
            ed5Var.b.addView(uraVar, tye.d(-2, -2.0f, 49, 21.0f, 0.0f, 21.0f, 311.0f));
            lc5 lc5Var = new lc5(ed5Var, launchActivity);
            ed5Var.K1 = lc5Var;
            lc5Var.setGravity(17);
            lc5Var.setTextColor(-1);
            lc5Var.setTypeface(ol.o());
            lc5Var.setTextSize(60);
            ed5Var.b.addView(lc5Var, tye.d(-2, -2.0f, 49, 21.0f, 0.0f, 21.0f, 231.0f));
            ura uraVar2 = new ura(launchActivity);
            ed5Var.L1 = uraVar2;
            uraVar2.setGravity(17);
            uraVar2.setTextColor(-1);
            uraVar2.setTypeface(ol.o());
            uraVar2.setTextSize(18);
            ed5Var.b.addView(uraVar2, tye.d(-2, -2.0f, 49, 21.0f, 0.0f, 21.0f, 201.0f));
        }
        mc5 mc5Var = new mc5(ed5Var, launchActivity);
        ed5Var.F1 = mc5Var;
        mc5Var.setClipToPadding(false);
        mc5Var.setClipChildren(false);
        uc5 uc5Var = new uc5(ed5Var);
        ed5Var.M1 = uc5Var;
        uc5Var.o = j63Var;
        uc5Var.d = (short) 350;
        uc5Var.c = (short) 350;
        uc5Var.e = (short) 350;
        uc5Var.C = false;
        mc5Var.setItemAnimator(uc5Var);
        mc5Var.setOnScrollListener(new nc5(ed5Var));
        mc5Var.setVerticalScrollBarEnabled(false);
        ed5Var.getContext();
        lg4 lg4Var = new lg4(q5 ? 6 : 2, mc5Var);
        ed5Var.N1 = lg4Var;
        mc5Var.setLayoutManager(lg4Var);
        ga5 ga5Var = new ga5(ed5Var);
        ed5Var.i1 = ga5Var;
        lg4Var.O = ga5Var;
        mc5Var.i(new ha5(ed5Var));
        lg4Var.W = false;
        ed5Var.b.addView(mc5Var, tye.d(-1, -1.0f, 51, 14.0f, 14.0f, 14.0f, 231.0f));
        mc5Var.setAdapter(zc5Var);
        mc5Var.setTopBottomSelectorRadius(13);
        vub.I(xtb.Vg, mc5Var);
        mc5Var.setOnItemClickListener(new bw2((Object) ed5Var, (Object) launchActivity, (Object) le2Var, (byte) 13));
        mc5Var.setOnItemLongClickListener(new s95(ed5Var, (byte) 3));
        mc9 mc9Var = new mc9(launchActivity);
        ed5Var.b4 = mc9Var;
        ed5Var.b.addView(mc9Var, tye.d(-1, -1.0f, 51, 14.0f, 14.0f, 324.0f, 14.0f));
        nf5 nf5Var = new nf5(le2Var, ed5Var.a, ed5Var);
        ed5Var.c4 = nf5Var;
        mc9Var.setAdapter(nf5Var);
        m95 m95Var = new m95(6, false);
        mc9Var.setLayoutManager(m95Var);
        m95Var.O = new ja5(ed5Var);
        final byte b2 = 1;
        mc9Var.setOnItemClickListener(new ac9(ed5Var) { // from class: q95
            public final /* synthetic */ ed5 b;

            {
                this.b = ed5Var;
            }

            @Override // ac9
            public final void c(int i6, View view) {
                byte b3 = b2;
                ed5 ed5Var2 = this.b;
                switch (b3) {
                    case 0:
                        jd5 jd5Var = (jd5) view;
                        if (jd5Var.getVideoParticipant() != null) {
                            ed5Var2.Q0(jd5Var.getVideoParticipant());
                            break;
                        } else {
                            ed5Var2.Q0(new me2(jd5Var.getParticipant(), false));
                            break;
                        }
                    default:
                        ld5 ld5Var = (ld5) view;
                        if (ld5Var.getParticipant() != null) {
                            ed5Var2.Q0(ld5Var.getParticipant());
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
        mc9Var.setItemAnimator(new ka5(ed5Var));
        mc9Var.setOnScrollListener(new la5(ed5Var));
        nf5Var.H(mc9Var, false, false);
        mc9Var.setVisibility(8);
        ma5 ma5Var = new ma5(ed5Var, launchActivity);
        ed5Var.k1 = ma5Var;
        int u0 = xtb.u0(xtb.Ah);
        int red = Color.red(u0);
        int green = Color.green(u0);
        int blue = Color.blue(u0);
        ed5Var.I2 = new Matrix();
        ed5Var.H2 = new RadialGradient(0.0f, 0.0f, ol.M(72.72727f), new int[]{Color.argb(50, red, green, blue), Color.argb(0, red, green, blue)}, (float[]) null, Shader.TileMode.CLAMP);
        Paint paint = new Paint(1);
        ed5Var.J2 = paint;
        paint.setShader(ed5Var.H2);
        dl0 dl0Var = new dl0(9);
        ed5Var.C2 = dl0Var;
        dl0 dl0Var2 = new dl0(12);
        ed5Var.D2 = dl0Var2;
        dl0Var.a = ol.M(62.0f) * 0.45454547f;
        dl0Var.b = ol.M(72.0f) * 0.45454547f;
        dl0Var.b();
        dl0Var2.a = ol.M(65.0f) * 0.45454547f;
        dl0Var2.b = ol.M(75.0f) * 0.45454547f;
        dl0Var2.b();
        int i6 = xtb.zh;
        dl0Var.d.setColor(lo2.o(xtb.u0(i6), 38));
        dl0Var2.d.setColor(lo2.o(xtb.u0(i6), 76));
        nsc nscVar = new nsc(launchActivity, 50.0f);
        ed5Var.o1 = nscVar;
        nscVar.setCheckable(true);
        nscVar.setTextSize(12);
        ma5Var.a(nscVar);
        nscVar.setOnClickListener(new p95(ed5Var, (byte) 6));
        nsc nscVar2 = new nsc(launchActivity, 50.0f);
        ed5Var.n1 = nscVar2;
        nscVar2.setCheckable(true);
        nscVar2.setTextSize(12);
        nscVar2.d(false, false);
        nscVar2.setCrossOffset(-ol.O(3.5f));
        nscVar2.c(R.drawable.calls_video, -1, 0, 1.0f, true, pf6.L0(2131743127), false, false);
        nsc nscVar3 = new nsc(launchActivity, 50.0f);
        ed5Var.l1 = nscVar3;
        nscVar3.setCheckable(true);
        nscVar3.setTextSize(12);
        nscVar3.d(false, false);
        o79 o79Var = new o79(launchActivity);
        nscVar3.addView(o79Var, tye.d(32, 32.0f, 1, 0.0f, 10.0f, 0.0f, 0.0f));
        l79 l79Var2 = new l79(R.raw.camera_flip, ol.M(24.0f), ol.M(24.0f), true, null);
        ed5Var.s4 = l79Var2;
        o79Var.setAnimation(l79Var2);
        nscVar3.setOnClickListener(new p95(ed5Var, (byte) 9));
        ma5Var.a(nscVar3);
        nsc nscVar4 = new nsc(launchActivity, 50.0f);
        ed5Var.m1 = nscVar4;
        nscVar4.setCheckable(true);
        nscVar4.setTextSize(12);
        nscVar4.d(false, false);
        ImageView imageView = new ImageView(launchActivity);
        ed5Var.Q1 = imageView;
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        ed5Var.P1 = R.drawable.filled_sound_on;
        imageView.setImageResource(R.drawable.filled_sound_on);
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        imageView.setScaleX(1.11f);
        imageView.setScaleY(1.11f);
        nscVar4.addView(imageView, tye.d(30, 30.0f, 1, 0.0f, 11.0f, 0.0f, 0.0f));
        nscVar4.setOnClickListener(new p95(ed5Var, (byte) 10));
        ma5Var.a(nscVar4);
        ma5Var.a(nscVar2);
        nsc nscVar5 = new nsc(launchActivity, 50.0f);
        ed5Var.p1 = nscVar5;
        nscVar5.setTextSize(12);
        nscVar5.c(R.drawable.calls_decline, -1, xtb.u0(xtb.uh), 0.3f, false, pf6.L0(2131743002), false, false);
        final byte b3 = 1;
        nscVar5.setOnClickListener(new View.OnClickListener(ed5Var) { // from class: w95
            public final /* synthetic */ ed5 b;

            {
                this.b = ed5Var;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b3;
                LaunchActivity launchActivity3 = launchActivity;
                ed5 ed5Var2 = this.b;
                switch (b4) {
                    case 0:
                        LaunchActivity launchActivity4 = ed5Var2.X1;
                        if (launchActivity4 != null && launchActivity4.checkSelfPermission("android.permission.CAMERA") != 0) {
                            ed5Var2.X1.requestPermissions(new String[]{"android.permission.CAMERA"}, es7.o1);
                            break;
                        } else if (VoIPService.getSharedInstance() != null) {
                            if (VoIPService.getSharedInstance().getVideoState(false) == 2) {
                                VoIPService.getSharedInstance().setVideoState(false, 0);
                                ed5Var2.G1(true, false);
                                ed5Var2.F1(false);
                                ed5Var2.P2.B();
                                ed5Var2.y0(true);
                                ed5Var2.k1.requestLayout();
                                break;
                            } else {
                                ed5Var2.Y1[0].d(1, false);
                                if (ed5Var2.p2 == null) {
                                    VoIPService sharedInstance = VoIPService.getSharedInstance();
                                    if (sharedInstance != null) {
                                        sharedInstance.createCaptureDevice(false);
                                    }
                                    vb5 vb5Var = new vb5(ed5Var2, launchActivity3, VoIPService.getSharedInstance().getVideoState(true) != 2);
                                    ed5Var2.p2 = vb5Var;
                                    vb5Var.setBottomPadding(ed5Var2.b.getPaddingBottom());
                                    ed5Var2.c.addView(ed5Var2.p2);
                                    if (sharedInstance != null && !sharedInstance.isFrontFaceCamera()) {
                                        sharedInstance.switchCamera();
                                        break;
                                    }
                                }
                            }
                        }
                        break;
                    default:
                        za5 za5Var = ed5Var2.P3;
                        fw3 fw3Var = za5Var.i0;
                        if (za5Var.h0) {
                            ol.r(fw3Var);
                        }
                        ol.e3(fw3Var, 3000L);
                        za5Var.h0 = true;
                        le2 le2Var2 = ed5Var2.P2;
                        if (le2Var2 != null && !le2Var2.k()) {
                            ed5Var2.z1();
                            ed5.g1(launchActivity3, new r95(ed5Var2, (byte) 5), false, false);
                            break;
                        } else {
                            ed5Var2.dismiss();
                            break;
                        }
                }
            }
        });
        nsc nscVar6 = new nsc(launchActivity, 50.0f);
        ed5Var.q1 = nscVar6;
        nscVar6.setCheckable(true);
        nscVar6.b(true, false);
        nscVar6.setTextSize(12);
        nscVar6.c(R.drawable.filled_voice_comment_32, -1, 0, 1.0f, true, pf6.L0(2131742932), false, false);
        na5 na5Var = new na5(ed5Var, launchActivity);
        ed5Var.s1 = na5Var;
        na5Var.setAnimation(l79Var);
        na5Var.setScaleType(ImageView.ScaleType.CENTER);
        nsc nscVar7 = new nsc(launchActivity, 50.0f);
        ed5Var.r1 = nscVar7;
        nscVar7.setDrawBackground(false);
        nscVar7.setTextSize(12);
        nscVar7.c(0, 0, 0, 1.0f, true, "Text", false, false);
        nscVar7.addView(na5Var, tye.e(50, 50, 49));
        ma5Var.a(nscVar7);
        nscVar7.setOnClickListener(new pa5(ed5Var));
        ma5Var.a(nscVar6);
        ma5Var.a(nscVar5);
        RadialProgressView radialProgressView = new RadialProgressView(launchActivity);
        ed5Var.T1 = radialProgressView;
        radialProgressView.setSize(ol.M(50.0f));
        radialProgressView.setStrokeWidth(2.0f);
        radialProgressView.setProgressColor(xtb.u0(xtb.Fh));
        xb5Var.setAlpha(0.0f);
        xb5Var.getBackButton().setScaleX(0.9f);
        xb5Var.getBackButton().setScaleY(0.9f);
        xb5Var.getBackButton().setTranslationX(-ol.M(14.0f));
        xb5Var.getTitleTextView().setTranslationY(ol.M(23.0f));
        xb5Var.getSubtitleTextView().setTranslationY(ol.M(20.0f));
        xb5Var.getAdditionalSubtitleTextView().setTranslationY(ol.M(20.0f));
        r7 r7Var = new r7(launchActivity, (r6) null, xtb.u0(i));
        ed5Var.X2 = r7Var;
        r7Var.setLongClickEnabled(false);
        r7Var.setIcon(R.drawable.ic_ab_other);
        r7Var.setContentDescription(pf6.L0(2131754834));
        r7Var.setSubMenuOpenSide(2);
        r7Var.setDelegate(new s95(ed5Var, (byte) 5));
        int i7 = xtb.Zg;
        vub.Q(r7Var, xtb.e0(xtb.u0(i7), 6), null, vub.M(i7));
        r7Var.setOnClickListener(new p95(ed5Var, (byte) 11));
        r7Var.O(xtb.u0(i), false);
        r7Var.O(xtb.u0(i), true);
        r7 r7Var2 = new r7(launchActivity, (r6) null, xtb.u0(i));
        ed5Var.Y2 = r7Var2;
        r7Var2.setLongClickEnabled(false);
        r7Var2.setIcon(R.drawable.msg_voice_pip);
        r7Var2.setContentDescription(pf6.L0(2131754803));
        vub.Q(r7Var2, xtb.e0(xtb.u0(i7), 6), null, vub.M(i7));
        r7Var2.setOnClickListener(new p95(ed5Var, (byte) 12));
        r7 r7Var3 = new r7(launchActivity, (r6) null, xtb.u0(i));
        ed5Var.Z2 = r7Var3;
        r7Var3.setLongClickEnabled(false);
        r7Var3.setIcon(R.drawable.msg_screencast);
        r7Var3.setContentDescription(pf6.L0(2131754803));
        vub.Q(r7Var3, xtb.e0(xtb.u0(i7), 6), null, vub.M(i7));
        r7Var3.setOnClickListener(new p95(ed5Var, b));
        qa5 qa5Var = new qa5(ed5Var, launchActivity, launchActivity);
        ed5Var.T2 = qa5Var;
        sa5 sa5Var = new sa5(launchActivity);
        ed5Var.C1 = sa5Var;
        sa5Var.setAlpha(0.0f);
        Paint paint2 = new Paint(1);
        ed5Var.V2 = paint2;
        paint2.setColor(-12761513);
        ta5 ta5Var = new ta5(ed5Var, ed5Var.getContext());
        ed5Var.U2 = ta5Var;
        vub.X(ta5Var, i, ed5Var.H0);
        ta5Var.setTextSize(1, 11.0f);
        ta5Var.setText(pf6.L0(2131743112));
        ta5Var.setMaxLines(1);
        ta5Var.setGravity(17);
        ta5Var.setTypeface(ol.o());
        ta5Var.setPadding(ol.M(8.0f), ol.M(0.0f), ol.M(8.0f), ol.M(0.0f));
        if (!ed5Var.d1()) {
            ta5Var.setVisibility(8);
        }
        LinearLayout linearLayout = new LinearLayout(ed5Var.getContext());
        ed5Var.W2 = linearLayout;
        linearLayout.setOrientation(0);
        TLRPC.InputPeer inputPeer2 = groupCallPeer;
        linearLayout.addView(qa5Var, tye.l(1.0f, 0, -2));
        linearLayout.addView(ta5Var, tye.k(6.0f, 4.0f, 0.0f, 0.0f, -2, 18));
        ed5Var.b.addView(sa5Var, tye.d(-1, -2.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        ed5Var.b.addView(linearLayout, tye.d(-2, -2.0f, 51, 23.0f, 0.0f, 48.0f, 0.0f));
        ed5Var.b.addView(xb5Var, tye.d(-1, -2.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout2 = new LinearLayout(launchActivity);
        ed5Var.q3 = linearLayout2;
        linearLayout2.setOrientation(0);
        linearLayout2.addView(r7Var3, tye.o(48, 48));
        linearLayout2.addView(r7Var2, tye.o(48, 48));
        linearLayout2.addView(r7Var, tye.o(48, 48));
        ed5Var.b.addView(linearLayout2, tye.e(-2, 48, 53));
        View view = new View(launchActivity);
        ed5Var.V1 = view;
        view.setAlpha(0.0f);
        vub.h(xtb.V5, null, view);
        ed5Var.b.addView(view, tye.c(1.0f, -1));
        for (int i8 = 0; i8 < 2; i8++) {
            ed5Var.Y1[i8] = new ua5(ed5Var, launchActivity);
            ed5Var.Y1[i8].setAdditionalTranslationY(ol.M(10.0f));
            ed5Var.Y1[i8].setTranslationZ(ol.M(5.0f));
            ed5Var.b.addView(ed5Var.Y1[i8], tye.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
        }
        l5 l5Var = new l5(launchActivity, true);
        ed5Var.Z1 = l5Var;
        l5Var.setTag(R.id.fit_width_tag, Integer.valueOf(es7.O3));
        ed5Var.X2.h(l5Var, ol.M(48.0f));
        ed5Var.X2.setShowSubmenuByMove(false);
        int i9 = xtb.Vg;
        vub.Q(l5Var, xtb.Y(xtb.u0(i9), 6, 6), null, vub.M(i9));
        r7 r7Var4 = ed5Var.X2;
        a8 d = r7Var4.d(1, 0, null, pf6.L0(2131743039), true, true, r7Var4.n0);
        ed5Var.l3 = d;
        d.n(true, false);
        r7 r7Var5 = ed5Var.X2;
        a8 d2 = r7Var5.d(2, 0, null, pf6.L0(2131742992), true, true, r7Var5.n0);
        ed5Var.m3 = d2;
        d2.n(false, true);
        int i10 = xtb.nh;
        d.setCheckColor(i10);
        d.d(xtb.u0(i10), xtb.u0(i10));
        d2.setCheckColor(i10);
        d2.d(xtb.u0(i10), xtb.u0(i10));
        Paint paint3 = new Paint(1);
        paint3.setColor(xtb.u0(xtb.Yg));
        paint3.setStyle(Paint.Style.STROKE);
        paint3.setStrokeWidth(ol.M(1.5f));
        paint3.setStrokeCap(Paint.Cap.ROUND);
        a8 f = ed5Var.X2.f(null, pf6.L0(2131743037), 10, true, R.drawable.msg_voice_speaker);
        ed5Var.c3 = f;
        f.setItemHeight(56);
        a8 f2 = ed5Var.X2.f(null, pf6.L0(2131742920), 11, true, R.drawable.msg_noise_on);
        ed5Var.d3 = f2;
        f2.setItemHeight(56);
        uc6 uc6Var = new uc6(tc6.a());
        ed5Var.f3 = uc6Var;
        a8 f3 = ed5Var.X2.f(uc6Var, pf6.L0(2131744953), 14, false, 0);
        ed5Var.e3 = f3;
        f3.setItemHeight(56);
        f3.setRightIcon(R.drawable.msg_settings);
        f3.setSubtext(pf6.L0(tc6.a() ? 2131744951 : 2131744952));
        f3.getRightIcon().setBackground(xtb.e0(xtb.u0(i9), 1));
        int i11 = (pf6.a0 ? 3 : 5) | 16;
        ImageView rightIcon = f3.getRightIcon();
        boolean z2 = pf6.a0;
        rightIcon.setLayoutParams(tye.d(40, 40.0f, i11, z2 ? 4.0f : 0.0f, 0.0f, z2 ? 0.0f : 4.0f, 0.0f));
        View view2 = new View(launchActivity);
        view2.setBackgroundColor(lo2.f(0.3f, xtb.u0(xtb.Xg), -16777216));
        boolean z3 = pf6.a0;
        FrameLayout.LayoutParams d3 = tye.d(-1, 28.0f, i11, z3 ? 52.0f : 0.0f, 0.0f, z3 ? 0.0f : 52.0f, 0.0f);
        d3.width = 1;
        view2.setLayoutParams(d3);
        f3.addView(view2);
        View[] viewArr = {f3.getTextView(), f3.getSubtextView()};
        for (int i12 = 0; i12 < 2; i12++) {
            View view3 = viewArr[i12];
            if (view3 != null) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view3.getLayoutParams();
                layoutParams.leftMargin = pf6.a0 ? ol.M(60.0f) : 0;
                layoutParams.rightMargin = pf6.a0 ? 0 : ol.M(60.0f);
                view3.setLayoutParams(layoutParams);
            }
        }
        ed5Var.e3.getRightIcon().setContentDescription(pf6.L0(2131744926));
        ed5Var.e3.getRightIcon().setOnClickListener(new p95(ed5Var, (byte) 1));
        TextView b4 = ed5Var.X2.b(lo2.f(0.3f, xtb.u0(xtb.Xg), -16777216));
        ed5Var.r3 = b4;
        ((ViewGroup.MarginLayoutParams) b4.getLayoutParams()).topMargin = 0;
        ((ViewGroup.MarginLayoutParams) b4.getLayoutParams()).bottomMargin = 0;
        a8 f4 = ed5Var.X2.f(ed5Var.S2, pf6.L0(ne2.W(ed5Var.O2) ? 2131743123 : 2131743022), 6, true, R.drawable.msg_edit);
        ed5Var.b3 = f4;
        a8 f5 = ed5Var.X2.f(ed5Var.S2, pf6.L0(2131743023), 7, false, R.drawable.msg_permissions);
        ed5Var.i3 = f5;
        a8 e = ed5Var.X2.e(3, R.drawable.msg_link, pf6.L0(2131742975));
        ed5Var.a3 = e;
        ad5 ad5Var = new ad5();
        ed5Var.S2 = ad5Var;
        a8 e2 = ed5Var.X2.e(9, R.drawable.msg_screencast, pf6.L0(2131743074));
        ed5Var.k3 = e2;
        a8 f6 = ed5Var.X2.f(ad5Var, pf6.L0(2131742986), 5, true, 0);
        ed5Var.j3 = f6;
        ad5Var.g = f6.getImageView();
        a8 e3 = ed5Var.X2.e(12, R.drawable.menu_stream_comments_24, pf6.L0(2131743122));
        ed5Var.o3 = e3;
        a8 e4 = ed5Var.X2.e(13, R.drawable._menu_stream_comments_off_24, pf6.L0(2131743124));
        ed5Var.p3 = e4;
        a8 e5 = ed5Var.X2.e(4, R.drawable.msg_cancel, pf6.L0(ed5Var.b1() ? 2131743017 : ne2.W(ed5Var.O2) ? 2131743119 : 2131743018));
        ed5Var.n3 = e5;
        ed5Var.X2.setPopupItemsSelectorColor(xtb.u0(xtb.Vg));
        ed5Var.X2.getPopupLayout().setFitItems(true);
        int i13 = xtb.Yg;
        e3.d(xtb.u0(i13), xtb.u0(i13));
        e4.d(xtb.u0(i13), xtb.u0(i13));
        ed5Var.c3.d(xtb.u0(i13), xtb.u0(i13));
        ed5Var.d3.d(xtb.u0(i13), xtb.u0(i13));
        u1(ed5Var.e3, xtb.u0(i13));
        int i14 = xtb.mh;
        e5.d(xtb.u0(i14), xtb.u0(i14));
        e.d(xtb.u0(i13), xtb.u0(i13));
        f4.d(xtb.u0(i13), xtb.u0(i13));
        f5.d(xtb.u0(i13), xtb.u0(i13));
        f6.d(xtb.u0(i13), xtb.u0(i13));
        e2.d(xtb.u0(i13), xtb.u0(i13));
        if (ed5Var.P2 != null) {
            ed5Var.Y0();
        }
        if (ed5Var.b1()) {
            ed5Var.e2 = new sc5();
            VoIPService sharedInstance = VoIPService.getSharedInstance();
            ed5Var.e2.b((sharedInstance == null || (conferenceCall = sharedInstance.conference) == null) ? null : conferenceCall.getEmojis());
        }
        ed5Var.I1(false);
        ed5Var.D1.getTitleTextView().setOnClickListener(new p95(ed5Var, (byte) 2));
        va5 va5Var = new va5(ed5Var, launchActivity);
        ed5Var.a4 = va5Var;
        wa5 wa5Var = new wa5(ed5Var);
        ed5Var.z4 = wa5Var;
        final byte b5 = 0;
        va5Var.setClipToPadding(false);
        wa5Var.C = false;
        wa5Var.o = j63.f;
        wa5Var.d = (short) 350;
        wa5Var.c = (short) 350;
        wa5Var.e = (short) 350;
        va5Var.setItemAnimator(wa5Var);
        va5Var.setOnScrollListener(new xa5(ed5Var));
        va5Var.setClipChildren(false);
        v86 v86Var = new v86();
        v86Var.i1(0);
        va5Var.setLayoutManager(v86Var);
        kd5 kd5Var = new kd5(le2Var, ed5Var.a, ed5Var);
        ed5Var.d4 = kd5Var;
        va5Var.setAdapter(kd5Var);
        kd5Var.F(va5Var, false);
        va5Var.setOnItemClickListener(new ac9(ed5Var) { // from class: q95
            public final /* synthetic */ ed5 b;

            {
                this.b = ed5Var;
            }

            @Override // ac9
            public final void c(int i62, View view4) {
                byte b32 = b5;
                ed5 ed5Var2 = this.b;
                switch (b32) {
                    case 0:
                        jd5 jd5Var = (jd5) view4;
                        if (jd5Var.getVideoParticipant() != null) {
                            ed5Var2.Q0(jd5Var.getVideoParticipant());
                            break;
                        } else {
                            ed5Var2.Q0(new me2(jd5Var.getParticipant(), false));
                            break;
                        }
                    default:
                        ld5 ld5Var = (ld5) view4;
                        if (ld5Var.getParticipant() != null) {
                            ed5Var2.Q0(ld5Var.getParticipant());
                            break;
                        }
                        break;
                }
            }
        });
        va5Var.setOnItemLongClickListener(new s95(ed5Var, b5));
        va5Var.setVisibility(8);
        va5Var.i(new ya5());
        za5 za5Var = new za5(ed5Var, launchActivity, ed5Var.F1, va5Var, ed5Var.N3, ed5Var.P2, this);
        ed5Var.P3 = za5Var;
        za5Var.setClipChildren(false);
        kd5Var.E(ed5Var.N3, za5Var);
        if (ed5Var.b4 != null) {
            ed5Var.c4.G(ed5Var.N3, za5Var);
        }
        ab5 ab5Var = new ab5(ed5Var, launchActivity);
        ed5Var.p4 = ab5Var;
        bb5 bb5Var = new bb5(ed5Var, launchActivity, ed5Var.D1, ed5Var.F1, ab5Var);
        ed5Var.h1 = bb5Var;
        bb5Var.setImagesLayerNum(ConnectionsManager.DEFAULT_DATACENTER_ID);
        bb5Var.setInvalidateWithParent(true);
        ab5Var.setProfileGalleryView(bb5Var);
        db5 db5Var = new db5(ed5Var, launchActivity);
        ed5Var.o4 = db5Var;
        db5Var.setVisibility(8);
        bb5Var.setVisibility(0);
        bb5Var.b(new eb5(ed5Var));
        fb5 fb5Var = new fb5(ed5Var, launchActivity);
        ed5Var.Q3 = fb5Var;
        ed5Var.b.addView(za5Var);
        za5Var.addView(va5Var, tye.d(-1, 80.0f, 80, 0.0f, 0.0f, 0.0f, 100.0f));
        ed5Var.k1.setWillNotDraw(false);
        View view4 = new View(launchActivity);
        ed5Var.v4 = view4;
        int[] iArr = ed5Var.y4;
        iArr[0] = ed5Var.K3;
        iArr[1] = 0;
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, ed5Var.y4);
        ed5Var.x4 = gradientDrawable;
        view4.setBackground(gradientDrawable);
        ed5Var.b.addView(view4, tye.e(-1, 60, 83));
        View view5 = new View(launchActivity);
        ed5Var.w4 = view5;
        view5.setBackgroundColor(ed5Var.y4[0]);
        ed5Var.b.addView(view5, tye.e(-1, 0, 83));
        yd5 yd5Var = new yd5(launchActivity);
        ed5Var.R1 = yd5Var;
        yd5Var.setDelegate(new gb5(ed5Var));
        yd5Var.setClickCellDelegate(new hb5(ed5Var));
        le2 le2Var2 = ed5Var.P2;
        if (le2Var2 != null) {
            yd5Var.H0(ed5Var.j1.a, le2Var2.h(false));
        }
        ed5Var.b.addView(yd5Var, tye.d(-1, -1.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        wc6 wc6Var = new wc6(launchActivity);
        ed5Var.g3 = wc6Var;
        wc6Var.setOnContentHeightChanged(new r95(ed5Var, (byte) 1));
        ed5Var.b.addView(wc6Var, tye.d(-1, -1.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        ed5Var.h3 = new tc6(new ib5(ed5Var));
        un unVar = new un(launchActivity, false, true, true);
        ed5Var.B1 = unVar;
        unVar.setGravity(17);
        unVar.setTextSize(ol.M(15.0f));
        unVar.setTextColor(-1);
        unVar.b(0.4f, 320L, j63.h);
        unVar.setTypeface(ol.o());
        ed5Var.b.addView(ed5Var.k1);
        jb5 jb5Var = new jb5(ed5Var, launchActivity, ed5Var.A1, LaunchActivity.Q(), ed5Var.H0);
        ed5Var.w1 = jb5Var;
        jb5Var.K = true;
        jb5Var.setFilters(new InputFilter[]{new InputFilter.LengthFilter(ed5Var.S1)});
        jb5Var.getEditText().setLinkTextColor(-11683585);
        jb5Var.setHint(pf6.L0(2131743569));
        jb5Var.getEditText().addTextChangedListener(new kb5(ed5Var));
        jb5Var.v();
        lb5 lb5Var = new lb5(ed5Var, launchActivity);
        ed5Var.v1 = lb5Var;
        ed5Var.b.addView(lb5Var, tye.c(-1.0f, -1));
        mb5 mb5Var = new mb5(launchActivity);
        ed5Var.u1 = mb5Var;
        mb5Var.addView(jb5Var, tye.d(-1, -2.0f, 80, 0.0f, 0.0f, 48.0f, 0.0f));
        mb5Var.addView(unVar, tye.d(52, 16.0f, 85, 0.0f, 0.0f, 0.0f, 32.0f));
        unVar.setTranslationY(-ol.M(20.0f));
        ed5Var.b.addView(mb5Var, tye.e(-1, -2, 80));
        ImageView imageView2 = new ImageView(launchActivity);
        ed5Var.y1 = imageView2;
        int i15 = xtb.i6;
        vub.R(imageView2, xtb.f0(ed5Var.Q(i15), 1, -1), null, vub.M(i15), ed5Var.H0);
        int i16 = xtb.f7;
        stb stbVar = ed5Var.H0;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        vub.s(imageView2, i16, stbVar, mode);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView2.setScaleType(scaleType);
        imageView2.setImageResource(R.drawable.arrow_more);
        imageView2.setOnClickListener(new p95(ed5Var, (byte) 3));
        ImageView imageView3 = new ImageView(launchActivity);
        ed5Var.x1 = imageView3;
        vub.R(imageView3, xtb.f0(ed5Var.Q(i15), 1, -1), null, vub.M(i15), ed5Var.H0);
        vub.s(imageView3, xtb.v6, ed5Var.H0, mode);
        imageView3.setScaleType(scaleType);
        imageView3.setImageResource(R.drawable.ic_send);
        imageView3.setOnClickListener(new p95(ed5Var, (byte) 4));
        mb5Var.addView(imageView2, tye.e(48, 48, 85));
        mb5Var.addView(imageView3, tye.e(48, 48, 85));
        ed5Var.b.addView(fb5Var);
        db5Var.addView(bb5Var, tye.c(-1.0f, -1));
        db5Var.addView(ab5Var, tye.d(-1, -1.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        ed5Var.b.addView(db5Var, tye.d(-1, -1.0f, 0, 14.0f, 14.0f, 14.0f, 14.0f));
        ed5Var.y0(false);
        ed5Var.E1.f();
        if (r5) {
            ed5Var.c4.I(ed5Var.b4, false);
        }
        ed5Var.y2 = ed5Var.E1.b();
        if (inputPeer != null) {
            TextView textView = new TextView(launchActivity);
            ed5Var.H1 = textView;
            textView.setGravity(17);
            textView.setTextColor(-8682615);
            textView.setTextSize(1, 14.0f);
            if (ne2.T(ed5Var.O2) && (chat2 = ed5Var.O2) != null && !chat2.megagroup) {
                textView.setTag(1);
            }
            ed5Var.b.addView(textView, tye.d(-2, -2.0f, 81, 21.0f, 0.0f, 21.0f, 100.0f));
            fv7 fv7Var = new fv7(launchActivity);
            fv7Var.setTextColor(-1);
            fv7Var.setSelectorColor(-9598483);
            fv7Var.setTextOffset(ol.M(10.0f));
            fv7Var.setItemCount(5);
            ob5 ob5Var = new ob5(launchActivity);
            ob5Var.setItemCount(5);
            ob5Var.setTextColor(-1);
            ob5Var.setSelectorColor(-9598483);
            ob5Var.setTextOffset(-ol.M(10.0f));
            pb5 pb5Var = new pb5(launchActivity);
            pb5Var.setItemCount(5);
            pb5Var.setTextColor(-1);
            pb5Var.setSelectorColor(-9598483);
            pb5Var.setTextOffset(-ol.M(34.0f));
            qb5 qb5Var = new qb5(launchActivity);
            ed5Var.I1 = qb5Var;
            qb5Var.setLines(1);
            qb5Var.setSingleLine(true);
            qb5Var.setEllipsize(TextUtils.TruncateAt.END);
            qb5Var.setGravity(17);
            qb5Var.setTextColor(-1);
            qb5Var.setTypeface(ol.o());
            qb5Var.setTextSize(1, 14.0f);
            ed5Var.b.addView(qb5Var, tye.d(-1, 48.0f, 81, 21.0f, 0.0f, 21.0f, 20.5f));
            launchActivity2 = launchActivity;
            qb5Var.setOnClickListener(new t95(ed5Var, fv7Var, ob5Var, pb5Var, chat, k5Var, inputPeer2, (byte) 0));
            sb5 sb5Var = new sb5(launchActivity2, fv7Var, ob5Var, pb5Var);
            ed5Var.G1 = sb5Var;
            sb5Var.setWeightSum(1.0f);
            sb5Var.setOrientation(0);
            ed5Var.b.addView(sb5Var, tye.d(-1, 270.0f, 51, 0.0f, 50.0f, 0.0f, 0.0f));
            long currentTimeMillis = System.currentTimeMillis();
            Calendar calendar = Calendar.getInstance();
            calendar.setTimeInMillis(currentTimeMillis);
            int i17 = calendar.get(1);
            int i18 = calendar.get(6);
            sb5Var.addView(fv7Var, tye.l(0.5f, 0, es7.s4));
            fv7Var.setMinValue(0);
            fv7Var.setMaxValue(365);
            fv7Var.setWrapSelectorWheel(false);
            fv7Var.setFormatter(new mn0(currentTimeMillis, calendar, i17, (byte) 1));
            au auVar = new au((Object) this, (Object) fv7Var, (Object) ob5Var, (Object) pb5Var, (byte) 12);
            fv7Var.setOnValueChangedListener(auVar);
            ob5Var.setMinValue(0);
            ob5Var.setMaxValue(23);
            sb5Var.addView(ob5Var, tye.l(0.2f, 0, es7.s4));
            ob5Var.setFormatter(new v95((byte) 0));
            ob5Var.setOnValueChangedListener(auVar);
            pb5Var.setMinValue(0);
            pb5Var.setMaxValue(59);
            pb5Var.setValue(0);
            pb5Var.setFormatter(new v95((byte) 1));
            sb5Var.addView(pb5Var, tye.l(0.3f, 0, es7.s4));
            pb5Var.setOnValueChangedListener(auVar);
            calendar.setTimeInMillis(currentTimeMillis + 10800000);
            calendar.set(12, 0);
            calendar.set(13, 0);
            calendar.set(14, 0);
            int i19 = calendar.get(6);
            int i20 = calendar.get(12);
            int i21 = calendar.get(11);
            fv7Var.setValue(i18 != i19 ? 1 : 0);
            pb5Var.setValue(i20);
            ob5Var.setValue(i21);
            ed5Var = this;
            qj.g(qb5Var, textView, 0L, 604800L, 2, fv7Var, ob5Var, pb5Var);
        } else {
            launchActivity2 = launchActivity;
        }
        tb5 tb5Var = new tb5(ed5Var, (ViewGroup) ed5Var.getWindow().getDecorView(), ed5Var.b);
        ed5Var.R3 = tb5Var;
        tb5Var.E = new ub5(ed5Var);
        bb5Var.setPinchToZoomHelper(tb5Var);
        final byte b6 = 0;
        ed5Var.n1.setOnClickListener(new View.OnClickListener(ed5Var) { // from class: w95
            public final /* synthetic */ ed5 b;

            {
                this.b = ed5Var;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view6) {
                byte b42 = b6;
                LaunchActivity launchActivity3 = launchActivity2;
                ed5 ed5Var2 = this.b;
                switch (b42) {
                    case 0:
                        LaunchActivity launchActivity4 = ed5Var2.X1;
                        if (launchActivity4 != null && launchActivity4.checkSelfPermission("android.permission.CAMERA") != 0) {
                            ed5Var2.X1.requestPermissions(new String[]{"android.permission.CAMERA"}, es7.o1);
                            break;
                        } else if (VoIPService.getSharedInstance() != null) {
                            if (VoIPService.getSharedInstance().getVideoState(false) == 2) {
                                VoIPService.getSharedInstance().setVideoState(false, 0);
                                ed5Var2.G1(true, false);
                                ed5Var2.F1(false);
                                ed5Var2.P2.B();
                                ed5Var2.y0(true);
                                ed5Var2.k1.requestLayout();
                                break;
                            } else {
                                ed5Var2.Y1[0].d(1, false);
                                if (ed5Var2.p2 == null) {
                                    VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                                    if (sharedInstance2 != null) {
                                        sharedInstance2.createCaptureDevice(false);
                                    }
                                    vb5 vb5Var = new vb5(ed5Var2, launchActivity3, VoIPService.getSharedInstance().getVideoState(true) != 2);
                                    ed5Var2.p2 = vb5Var;
                                    vb5Var.setBottomPadding(ed5Var2.b.getPaddingBottom());
                                    ed5Var2.c.addView(ed5Var2.p2);
                                    if (sharedInstance2 != null && !sharedInstance2.isFrontFaceCamera()) {
                                        sharedInstance2.switchCamera();
                                        break;
                                    }
                                }
                            }
                        }
                        break;
                    default:
                        za5 za5Var2 = ed5Var2.P3;
                        fw3 fw3Var = za5Var2.i0;
                        if (za5Var2.h0) {
                            ol.r(fw3Var);
                        }
                        ol.e3(fw3Var, 3000L);
                        za5Var2.h0 = true;
                        le2 le2Var22 = ed5Var2.P2;
                        if (le2Var22 != null && !le2Var22.k()) {
                            ed5Var2.z1();
                            ed5.g1(launchActivity3, new r95(ed5Var2, (byte) 5), false, false);
                            break;
                        } else {
                            ed5Var2.dismiss();
                            break;
                        }
                }
            }
        });
        ed5Var.E1(false);
        ed5Var.z1();
        ed5Var.F1(false);
        ed5Var.G1(false, false);
        ed5Var.p1(0.0f);
        ed5Var.H1();
        ed5Var.b.addView(new FrameLayout(launchActivity2), tye.e(-1, es7.d3, 87));
        ed5Var.q1.setOnClickListener(new p95(ed5Var, (byte) 5));
        ed5Var.E0();
        e5f.a(ed5Var.n1);
        e5f.a(ed5Var.o1);
        e5f.a(ed5Var.l1);
        e5f.a(ed5Var.m1);
        e5f.a(ed5Var.r1);
        e5f.a(ed5Var.p1);
        e5f.a(ed5Var.q1);
        ViewGroup viewGroup2 = ed5Var.b;
        s95 s95Var = new s95(ed5Var, (byte) 1);
        WeakHashMap weakHashMap = knc.a;
        cnc.i(viewGroup2, s95Var);
    }

    public static void N0(LaunchActivity launchActivity, k5 k5Var, TLRPC.Chat chat, TLRPC.InputPeer inputPeer, boolean z, String str) {
        LaunchActivity launchActivity2;
        ed5 ed5Var;
        TLRPC.GroupCall groupCall;
        le2 le2Var;
        if (o5 == null && ow9.Q0 == null) {
            if (inputPeer != null) {
                le2 g1 = zg7.s1(k5Var.a).g1(chat.id, false, null);
                if (g1 != null && (groupCall = g1.b) != null && groupCall.rtmp_stream && !g1.k()) {
                    return;
                }
                launchActivity2 = launchActivity;
                ed5 ed5Var2 = new ed5(launchActivity2, k5Var, g1, chat, inputPeer, z, str);
                o5 = ed5Var2;
                ed5Var = ed5Var2;
            } else {
                if (VoIPService.getSharedInstance() == null || (le2Var = VoIPService.getSharedInstance().groupCall) == null) {
                    return;
                }
                TLRPC.GroupCall groupCall2 = le2Var.b;
                if (groupCall2 != null && groupCall2.rtmp_stream && !le2Var.k()) {
                    if (ow9.Q0 != null || launchActivity == null) {
                        return;
                    }
                    ow9 ow9Var = new ow9(launchActivity, k5Var, le2Var, zg7.s1(k5Var.a).M0(Long.valueOf(le2Var.c)));
                    ow9.Q0 = ow9Var;
                    ow9Var.show();
                    return;
                }
                TLRPC.Chat M0 = zg7.s1(k5Var.a).M0(Long.valueOf(le2Var.c));
                le2Var.b(true);
                ed5Var = new ed5(launchActivity, k5Var, le2Var, M0, null, z, str);
                o5 = ed5Var;
                launchActivity2 = launchActivity;
            }
            ed5Var.X1 = launchActivity2;
            ol.d3(new go3((byte) 12));
        }
    }

    public static String R0(int i) {
        String str;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (i == 0) {
            return pf6.M0(2131743137, null);
        }
        if (i == 1) {
            return (sharedInstance == null || !sharedInstance.isHeadsetPlugged()) ? pf6.M0(2131743138, null) : pf6.M0(2131743139, null);
        }
        if (i != 2) {
            return null;
        }
        return (sharedInstance == null || (str = sharedInstance.currentBluetoothDeviceName) == null) ? pf6.M0(2131743141, null) : str;
    }

    public static String S0(int i) {
        String str;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        return i == 2 ? (sharedInstance == null || (str = sharedInstance.currentBluetoothDeviceName) == null) ? pf6.M0(2131743136, null) : pf6.a0(null, null, 2131743135, str) : i == 1 ? (sharedInstance == null || !sharedInstance.isHeadsetPlugged()) ? pf6.M0(2131743133, null) : pf6.M0(2131743134, null) : pf6.M0(2131743132, null);
    }

    public static String W0() {
        return mz3.i[(int) Math.floor(Math.random() * 8.0d)][(int) Math.floor(Math.random() * r0.length)];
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
            pd pdVar = alertDialog$Builder.a;
            if (isConference) {
                pdVar.S = pf6.M0(2131743106, null);
                pdVar.U = pf6.M0(2131743107, null);
            } else if (ne2.W(chat)) {
                pdVar.S = pf6.M0(2131743109, null);
                pdVar.U = pf6.M0(2131743110, null);
            } else {
                pdVar.S = pf6.M0(2131742999, null);
                pdVar.U = pf6.M0(2131743000, null);
            }
            sharedInstance.getAccount();
            ii2[] ii2VarArr = new ii2[1];
            LinearLayout j = dn9.j(context, 1);
            if (!sharedInstance.isConference() || (le2Var != null && (groupCall = le2Var.b) != null && groupCall.creator)) {
                ii2 ii2Var = new ii2(context, 1);
                ii2VarArr[0] = ii2Var;
                ii2Var.setBackground(xtb.L0(false));
                if (z) {
                    ii2VarArr[0].setTextColor(xtb.w0(null, xtb.j5, false));
                } else {
                    ii2VarArr[0].setTextColor(xtb.w0(null, xtb.Yg, false));
                    CheckBoxSquare checkBoxSquare = (CheckBoxSquare) ii2VarArr[0].getCheckBoxView();
                    int i = xtb.ih;
                    int i2 = xtb.gh;
                    int i3 = xtb.eh;
                    checkBoxSquare.s = i;
                    checkBoxSquare.w = i2;
                    checkBoxSquare.x = i3;
                    checkBoxSquare.invalidate();
                }
                ii2VarArr[0].setTag(0);
                if (sharedInstance.isConference()) {
                    ii2VarArr[0].e(pf6.M0(2131743108, null), "", false, false, false);
                } else if (ne2.W(chat)) {
                    ii2VarArr[0].e(pf6.M0(2131743111, null), "", false, false, false);
                } else {
                    ii2VarArr[0].e(pf6.M0(2131743001, null), "", false, false, false);
                }
                ii2VarArr[0].setPadding(pf6.a0 ? ol.M(16.0f) : ol.M(8.0f), 0, pf6.a0 ? ol.M(8.0f) : ol.M(16.0f), 0);
                j.addView(ii2VarArr[0], tye.o(-1, -2));
                ii2VarArr[0].setOnClickListener(new qe(ii2VarArr, (byte) 2));
            }
            alertDialog$Builder.n(j);
            pdVar.J = xtb.gh;
            alertDialog$Builder.j(pf6.M0(2131743002, null), new ko1((Object) le2Var, (Object) ii2VarArr, selfId, (Object) runnable, (byte) 4));
            alertDialog$Builder.g(pf6.M0(2131752562, null), null);
            if (z) {
                pdVar.Q0 = false;
            }
            if (z) {
                if (Build.VERSION.SDK_INT >= 26) {
                    pdVar.getWindow().setType(2038);
                } else {
                    pdVar.getWindow().setType(2003);
                }
                pdVar.getWindow().clearFlags(2);
            }
            if (!z) {
                pdVar.j(xtb.w0(null, xtb.lh, false));
            }
            pdVar.show();
            if (z) {
                return;
            }
            TextView textView = (TextView) pdVar.c(-1);
            if (textView != null) {
                vub.X(textView, xtb.mh, null);
            }
            pdVar.o(xtb.w0(null, xtb.Yg, false));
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
                    if (t87.B1(((me2) arrayList.get(i)).a.peer) == t87.B1(groupCallParticipant.peer)) {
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

    @Override // ky0
    public final boolean A() {
        return !this.P3.b;
    }

    public final int A0() {
        mc5 mc5Var = this.F1;
        int childCount = mc5Var.getChildCount();
        int i = ConnectionsManager.DEFAULT_DATACENTER_ID;
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = mc5Var.getChildAt(i2);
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
        mc5 mc5Var = this.F1;
        int childCount = mc5Var.getChildCount();
        float f = 2.1474836E9f;
        for (int i = 0; i < childCount; i++) {
            if (RecyclerView.S(mc5Var.getChildAt(i)) >= 0) {
                f = Math.min(f, r7.getTop());
            }
        }
        if (f < 0.0f || f == 2.1474836E9f) {
            f = childCount != 0 ? 0.0f : mc5Var.getPaddingTop();
        }
        byte b = 1;
        boolean z = f <= ((float) (a.getCurrentActionBarHeight() - ol.M(14.0f)));
        float M = f + ol.M(14.0f) + a.getCurrentActionBarHeight();
        xb5 xb5Var = this.D1;
        Object tag = xb5Var.getTag();
        if (z) {
            if (tag == null) {
                num = 1;
                xb5Var.setTag(num);
                animatorSet = this.W1;
                if (animatorSet != null) {
                    animatorSet.cancel();
                    this.W1 = null;
                }
                v0(xb5Var.getTag() != null);
                ViewPropertyAnimator duration = xb5Var.getBackButton().animate().scaleX(!z ? 1.0f : 0.9f).scaleY(z ? 1.0f : 0.9f).translationX(!z ? 0.0f : -ol.M(14.0f)).setDuration(300L);
                j63 j63Var = j63.f;
                duration.setInterpolator(j63Var).start();
                xb5Var.getTitleTextView().animate().translationY(!z ? 0.0f : ol.M(23.0f)).setDuration(300L).setInterpolator(j63Var).start();
                objectAnimator = this.F4;
                if (objectAnimator != null) {
                    objectAnimator.removeAllListeners();
                    this.F4.cancel();
                }
                ura subtitleTextView = xb5Var.getSubtitleTextView();
                Property property = View.TRANSLATION_Y;
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(subtitleTextView, (Property<ura, Float>) property, xb5Var.getSubtitleTextView().getTranslationY(), !z ? 0.0f : ol.M(20.0f));
                this.F4 = ofFloat;
                ofFloat.setDuration(300L);
                this.F4.setInterpolator(j63Var);
                this.F4.addListener(new ai4((byte) 4, this, z));
                this.F4.start();
                objectAnimator2 = this.G4;
                if (objectAnimator2 != null) {
                    objectAnimator2.cancel();
                }
                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(xb5Var.getAdditionalSubtitleTextView(), (Property<ura, Float>) property, !z ? 0.0f : ol.M(20.0f));
                this.G4 = ofFloat2;
                ofFloat2.setDuration(300L);
                this.G4.setInterpolator(j63Var);
                this.G4.start();
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.W1 = animatorSet2;
                animatorSet2.setDuration(140L);
                AnimatorSet animatorSet3 = this.W1;
                Property property2 = View.ALPHA;
                animatorSet3.playTogether(ObjectAnimator.ofFloat(xb5Var, (Property<xb5, Float>) property2, !z ? 1.0f : 0.0f), ObjectAnimator.ofFloat(this.C1, (Property<sa5, Float>) property2, !z ? 1.0f : 0.0f), ObjectAnimator.ofFloat(this.V1, (Property<View, Float>) property2, !z ? 1.0f : 0.0f));
                this.W1.addListener(new cc5(this, b));
                this.W1.start();
                this.P3.w.setClickable(z || q5);
            }
        } else if (tag != null) {
            num = null;
            xb5Var.setTag(num);
            animatorSet = this.W1;
            if (animatorSet != null) {
            }
            v0(xb5Var.getTag() != null);
            ViewPropertyAnimator duration2 = xb5Var.getBackButton().animate().scaleX(!z ? 1.0f : 0.9f).scaleY(z ? 1.0f : 0.9f).translationX(!z ? 0.0f : -ol.M(14.0f)).setDuration(300L);
            j63 j63Var2 = j63.f;
            duration2.setInterpolator(j63Var2).start();
            xb5Var.getTitleTextView().animate().translationY(!z ? 0.0f : ol.M(23.0f)).setDuration(300L).setInterpolator(j63Var2).start();
            objectAnimator = this.F4;
            if (objectAnimator != null) {
            }
            ura subtitleTextView2 = xb5Var.getSubtitleTextView();
            Property property3 = View.TRANSLATION_Y;
            ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(subtitleTextView2, (Property<ura, Float>) property3, xb5Var.getSubtitleTextView().getTranslationY(), !z ? 0.0f : ol.M(20.0f));
            this.F4 = ofFloat3;
            ofFloat3.setDuration(300L);
            this.F4.setInterpolator(j63Var2);
            this.F4.addListener(new ai4((byte) 4, this, z));
            this.F4.start();
            objectAnimator2 = this.G4;
            if (objectAnimator2 != null) {
            }
            ObjectAnimator ofFloat22 = ObjectAnimator.ofFloat(xb5Var.getAdditionalSubtitleTextView(), (Property<ura, Float>) property3, !z ? 0.0f : ol.M(20.0f));
            this.G4 = ofFloat22;
            ofFloat22.setDuration(300L);
            this.G4.setInterpolator(j63Var2);
            this.G4.start();
            AnimatorSet animatorSet22 = new AnimatorSet();
            this.W1 = animatorSet22;
            animatorSet22.setDuration(140L);
            AnimatorSet animatorSet32 = this.W1;
            Property property22 = View.ALPHA;
            animatorSet32.playTogether(ObjectAnimator.ofFloat(xb5Var, (Property<xb5, Float>) property22, !z ? 1.0f : 0.0f), ObjectAnimator.ofFloat(this.C1, (Property<sa5, Float>) property22, !z ? 1.0f : 0.0f), ObjectAnimator.ofFloat(this.V1, (Property<View, Float>) property22, !z ? 1.0f : 0.0f));
            this.W1.addListener(new cc5(this, b));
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
            boolean z2 = tc6.a() && (le2Var = this.P2) != null && !le2Var.k() && o5 == this;
            tc6 tc6Var = this.h3;
            if (!z2) {
                if (tc6Var.d) {
                    tc6 tc6Var2 = this.h3;
                    if (tc6Var2.d) {
                        tc6Var2.d = false;
                        Thread thread = tc6Var2.e;
                        if (thread != null) {
                            thread.interrupt();
                            tc6Var2.e = null;
                        }
                        try {
                            NativeInstance.setIncomingAudioCapture(false);
                        } catch (Throwable unused) {
                        }
                    }
                    wc6 wc6Var = this.g3;
                    wc6Var.getClass();
                    ArrayList arrayList = new ArrayList(wc6Var.a);
                    int size = arrayList.size();
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        vc6 vc6Var = (vc6) obj;
                        wc6Var.a.remove(vc6Var);
                        wc6Var.removeView(vc6Var);
                    }
                    return;
                }
                return;
            }
            if (tc6Var.d) {
                return;
            }
            final tc6 tc6Var3 = this.h3;
            Context context = getContext();
            int i2 = this.j1.a;
            TLRPC.Chat chat = this.O2;
            long j = chat != null ? -chat.id : 0L;
            if (tc6Var3.d) {
                return;
            }
            tc6Var3.d = true;
            final no3 c0 = DictationAsr.c0(ip3.d(context, i2, j));
            boolean y = DictationAsr.y();
            tc6Var3.c = y;
            if (y) {
                ExecutorService executorService = DictationLid.a;
                if (DictationAsr.y()) {
                    lo3[] S = DictationAsr.S();
                    int length = S.length;
                    int i3 = 0;
                    while (true) {
                        if (i3 >= length) {
                            z = false;
                            break;
                        }
                        lo3 lo3Var = S[i3];
                        if (DictationAsr.z(lo3Var) && DictationAsr.F(lo3Var)) {
                            z = true;
                            break;
                        }
                        i3++;
                    }
                    DictationLid.a(context, z, true);
                }
            }
            StringBuilder sb = new StringBuilder("Dictation: live captions: ");
            sb.append(c0);
            dn9.s(tc6Var3.c ? ", tinylid" : "", sb);
            DictationAsr.s0((lo3) c0.b, false, new mo3() { // from class: pc6
                @Override // mo3
                public final void a(boolean z3) {
                    tc6 tc6Var4 = tc6.this;
                    no3 no3Var = c0;
                    if (tc6Var4.d) {
                        if (!z3) {
                            tc6Var4.d = false;
                            return;
                        }
                        NativeInstance.setIncomingAudioCapture(true);
                        Thread thread2 = new Thread(new x96(tc6Var4, no3Var, (byte) 4), "LiveCaptions");
                        tc6Var4.e = thread2;
                        thread2.start();
                    }
                }
            });
        }
    }

    public final void C0() {
        if (this.G3) {
            this.G3 = false;
            ol.r(this.m4);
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
        dd5[] dd5VarArr;
        boolean z3;
        dd5 dd5Var;
        dd5 dd5Var2;
        boolean z4;
        boolean z5;
        int i2;
        if (!d1() && this.v3 == i && z) {
            return;
        }
        String str2 = "";
        l79 l79Var = this.z2;
        if (i == 7) {
            M0 = pf6.M0(2131743031, null);
            K5 = l79Var.K(es7.f3);
        } else {
            if (i != 6) {
                if (i != 5) {
                    if (i == 0) {
                        M0 = pf6.M0(2131742955, null);
                        str2 = pf6.M0(2131742939, null);
                        byte b2 = this.v3;
                        if (b2 == 3) {
                            int i3 = l79Var.f;
                            K3 = (i3 == 136 || i3 == 173 || i3 == 274 || i3 == 311) ? l79Var.K(99) : false;
                        } else if (b2 == 5) {
                            K3 = l79Var.K(404);
                        } else if (b2 == 7) {
                            K3 = l79Var.K(376);
                        } else if (b2 == 6) {
                            K3 = l79Var.K(es7.L3);
                        } else if (b2 == 2) {
                            K4 = l79Var.K(36);
                        } else {
                            K3 = l79Var.K(99);
                        }
                    } else if (i == 1) {
                        M0 = pf6.M0(b1() ? 2131742870 : 2131742869, null);
                        K3 = l79Var.K(this.v3 == 4 ? 99 : 69);
                    } else if (b1() && i == 2) {
                        M0 = pf6.M0(2131742929, null);
                        K3 = l79Var.K(99);
                    } else {
                        if (i != 4) {
                            TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) this.P2.d.f(t87.B1(this.q2));
                            boolean z6 = (groupCallParticipant == null || groupCallParticipant.can_self_unmute || !groupCallParticipant.muted || B0()) ? false : true;
                            byte b3 = this.v3;
                            if (z6) {
                                K2 = b3 == 7 ? l79Var.K(es7.h5) : b3 == 6 ? l79Var.K(es7.w4) : b3 == 1 ? l79Var.K(es7.C2) : l79Var.K(es7.R1);
                            } else if (b3 == 5) {
                                K2 = l79Var.K(404);
                            } else if (b3 == 7) {
                                K2 = l79Var.K(376);
                            } else {
                                if (b3 != 6) {
                                    K = (b3 == 2 || b3 == 4) ? l79Var.K(36) : l79Var.K(99);
                                    if (i != 3) {
                                        M0 = pf6.M0(2131751766, null);
                                    } else {
                                        M0 = pf6.M0(2131742929, null);
                                        str2 = pf6.M0(2131742928, null);
                                    }
                                    z2 = z6;
                                    str = str2;
                                    String y = !TextUtils.isEmpty(str) ? jg4.y(M0, " ", str) : M0;
                                    nsc nscVar = this.r1;
                                    nscVar.setContentDescription(y);
                                    nscVar.c(0, 0, 0, 1.0f, true, M0, false, z);
                                    na5 na5Var = this.s1;
                                    if (z) {
                                        if (K) {
                                            if (i == 5) {
                                                l79Var.H(376);
                                            } else if (i == 7) {
                                                l79Var.H(es7.C2);
                                            } else if (i == 6) {
                                                l79Var.H(es7.h5);
                                            } else if (i == 0) {
                                                byte b4 = this.v3;
                                                if (b4 == 5) {
                                                    l79Var.H(376);
                                                } else if (b4 == 7) {
                                                    l79Var.H(es7.O5);
                                                } else if (b4 == 6) {
                                                    l79Var.H(es7.f3);
                                                } else if (b4 == 2) {
                                                    l79Var.H(0);
                                                    i2 = 0;
                                                    na5Var.d();
                                                    na5Var.setVisibility(i2);
                                                    this.v3 = i;
                                                } else {
                                                    l79Var.H(69);
                                                }
                                            } else {
                                                if (i == 1 || (this.v3 == 2 && b1())) {
                                                    i2 = 0;
                                                    l79Var.H(this.v3 != 4 ? 36 : 69);
                                                } else if (i == 4) {
                                                    l79Var.H(99);
                                                } else {
                                                    byte b5 = this.v3;
                                                    if (z2) {
                                                        if (b5 == 7) {
                                                            l79Var.H(es7.w4);
                                                        } else if (b5 == 6) {
                                                            l79Var.H(es7.L3);
                                                        } else if (b5 == 1) {
                                                            l79Var.H(es7.R1);
                                                        } else {
                                                            l79Var.H(99);
                                                        }
                                                    } else if (b5 == 5) {
                                                        l79Var.H(376);
                                                    } else if (b5 == 7) {
                                                        l79Var.H(es7.O5);
                                                    } else if (b5 == 6) {
                                                        l79Var.H(es7.f3);
                                                    } else if (b5 == 2 || b5 == 4) {
                                                        i2 = 0;
                                                        l79Var.H(0);
                                                    } else {
                                                        l79Var.H(69);
                                                    }
                                                }
                                                na5Var.d();
                                                na5Var.setVisibility(i2);
                                                this.v3 = i;
                                            }
                                        }
                                        i2 = 0;
                                        na5Var.d();
                                        na5Var.setVisibility(i2);
                                        this.v3 = i;
                                    } else {
                                        this.v3 = i;
                                        l79Var.I(l79Var.f - 1, false, true);
                                        na5Var.setVisibility(0);
                                    }
                                    nscVar.invalidate();
                                    b = this.v3;
                                    dd5VarArr = this.z3;
                                    if (dd5VarArr[b] == null) {
                                        dd5VarArr[b] = new dd5(b);
                                        byte b6 = this.v3;
                                        if (b6 == 3) {
                                            dd5VarArr[b6].g = null;
                                        } else {
                                            boolean c1 = c1(b6);
                                            byte b7 = this.v3;
                                            if (c1) {
                                                dd5VarArr[b7].g = new LinearGradient(0.0f, 400.0f, 400.0f, 0.0f, new int[]{xtb.w0(null, xtb.Zh, false), xtb.w0(null, xtb.bi, false), xtb.w0(null, xtb.ai, false)}, (float[]) null, Shader.TileMode.CLAMP);
                                            } else {
                                                if (b7 != 1) {
                                                    dd5 dd5Var3 = dd5VarArr[b7];
                                                    z3 = false;
                                                    dd5Var3.g = new RadialGradient(200.0f, 200.0f, 200.0f, new int[]{xtb.w0(null, xtb.Ah, false), xtb.w0(null, xtb.zh, false)}, (float[]) null, Shader.TileMode.CLAMP);
                                                    dd5Var = dd5VarArr[this.v3];
                                                    dd5Var2 = this.C3;
                                                    if (dd5Var == dd5Var2) {
                                                        this.B3 = dd5Var2;
                                                        this.C3 = dd5Var;
                                                        if (dd5Var2 == null || !z) {
                                                            this.A3 = 1.0f;
                                                            this.B3 = null;
                                                        } else {
                                                            this.A3 = 0.0f;
                                                        }
                                                    } else {
                                                        dd5Var = dd5Var2;
                                                    }
                                                    if (!z) {
                                                        if (dd5Var != null) {
                                                            byte b8 = dd5Var.i;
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
                                                dd5VarArr[b7].g = new RadialGradient(200.0f, 200.0f, 200.0f, new int[]{xtb.w0(null, xtb.wh, false), xtb.w0(null, xtb.yh, false)}, (float[]) null, Shader.TileMode.CLAMP);
                                            }
                                        }
                                    }
                                    z3 = false;
                                    dd5Var = dd5VarArr[this.v3];
                                    dd5Var2 = this.C3;
                                    if (dd5Var == dd5Var2) {
                                    }
                                    if (!z) {
                                    }
                                    this.k1.invalidate();
                                }
                                K2 = l79Var.K(es7.L3);
                            }
                            K = K2;
                            if (i != 3) {
                            }
                            z2 = z6;
                            str = str2;
                            if (!TextUtils.isEmpty(str)) {
                            }
                            nsc nscVar2 = this.r1;
                            nscVar2.setContentDescription(y);
                            nscVar2.c(0, 0, 0, 1.0f, true, M0, false, z);
                            na5 na5Var2 = this.s1;
                            if (z) {
                            }
                            nscVar2.invalidate();
                            b = this.v3;
                            dd5VarArr = this.z3;
                            if (dd5VarArr[b] == null) {
                            }
                            z3 = false;
                            dd5Var = dd5VarArr[this.v3];
                            dd5Var2 = this.C3;
                            if (dd5Var == dd5Var2) {
                            }
                            if (!z) {
                            }
                            this.k1.invalidate();
                        }
                        M0 = pf6.M0(2131742925, null);
                        str2 = pf6.M0(2131742926, null);
                        K3 = l79Var.K(es7.R1);
                    }
                    K = K3;
                    str = str2;
                    z2 = false;
                    if (!TextUtils.isEmpty(str)) {
                    }
                    nsc nscVar22 = this.r1;
                    nscVar22.setContentDescription(y);
                    nscVar22.c(0, 0, 0, 1.0f, true, M0, false, z);
                    na5 na5Var22 = this.s1;
                    if (z) {
                    }
                    nscVar22.invalidate();
                    b = this.v3;
                    dd5VarArr = this.z3;
                    if (dd5VarArr[b] == null) {
                    }
                    z3 = false;
                    dd5Var = dd5VarArr[this.v3];
                    dd5Var2 = this.C3;
                    if (dd5Var == dd5Var2) {
                    }
                    if (!z) {
                    }
                    this.k1.invalidate();
                }
                M0 = pf6.M0(2131742968, null);
                K4 = l79Var.K(377);
                K = K4;
                str = str2;
                z2 = false;
                if (!TextUtils.isEmpty(str)) {
                }
                nsc nscVar222 = this.r1;
                nscVar222.setContentDescription(y);
                nscVar222.c(0, 0, 0, 1.0f, true, M0, false, z);
                na5 na5Var222 = this.s1;
                if (z) {
                }
                nscVar222.invalidate();
                b = this.v3;
                dd5VarArr = this.z3;
                if (dd5VarArr[b] == null) {
                }
                z3 = false;
                dd5Var = dd5VarArr[this.v3];
                dd5Var2 = this.C3;
                if (dd5Var == dd5Var2) {
                }
                if (!z) {
                }
                this.k1.invalidate();
            }
            M0 = pf6.M0(2131742976, null);
            K5 = l79Var.K(es7.O5);
        }
        str = "";
        K = K5;
        z2 = false;
        if (!TextUtils.isEmpty(str)) {
        }
        nsc nscVar2222 = this.r1;
        nscVar2222.setContentDescription(y);
        nscVar2222.c(0, 0, 0, 1.0f, true, M0, false, z);
        na5 na5Var2222 = this.s1;
        if (z) {
        }
        nscVar2222.invalidate();
        b = this.v3;
        dd5VarArr = this.z3;
        if (dd5VarArr[b] == null) {
        }
        z3 = false;
        dd5Var = dd5VarArr[this.v3];
        dd5Var2 = this.C3;
        if (dd5Var == dd5Var2) {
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
            ma5 ma5Var = this.k1;
            ma5Var.setAlpha(f3);
            this.P3.setProgressToHideUi(f);
            this.a4.invalidate();
            this.b.invalidate();
            ma5Var.invalidate();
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
            fb5 fb5Var = this.Q3;
            if (fb5Var.getVisibility() == 0 && fb5Var.getAlpha() == 1.0f) {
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
        a8 a8Var = this.j3;
        if (z) {
            a8Var.setSubtext(ol.h0(i, false, false));
        } else {
            a8Var.setSubtext(null);
        }
    }

    @Override // ky0
    public final void E() {
        LaunchActivity launchActivity;
        le2 le2Var;
        le2 le2Var2;
        TLRPC.GroupCall groupCall;
        ArrayList arrayList = this.N3;
        ArrayList arrayList2 = this.O3;
        za5 za5Var = this.P3;
        if (za5Var != null) {
            if (this.e4 != null) {
                this.F1.getViewTreeObserver().removeOnPreDrawListener(this.e4);
                this.e4 = null;
            }
            arrayList2.clear();
            arrayList2.addAll(arrayList);
            for (int i = 0; i < arrayList2.size(); i++) {
                ((fe5) arrayList2.get(i)).f();
                za5Var.removeView((View) arrayList2.get(i));
                ((fe5) arrayList2.get(i)).e();
                ((fe5) arrayList2.get(i)).b(true);
            }
            arrayList.clear();
            if (za5Var.getParent() != null) {
                arrayList.clear();
                this.b.removeView(za5Var);
            }
        }
        tc6 tc6Var = this.h3;
        if (tc6Var.d) {
            tc6Var.d = false;
            Thread thread = tc6Var.e;
            if (thread != null) {
                thread.interrupt();
                tc6Var.e = null;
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
        me5.k(getContext());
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
            es7.e().a(new dc5(j, launchActivity2, k5Var), es7.u2);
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
        sb5 sb5Var = this.G1;
        if ((sb5Var == null || this.P2 != null) && this.M2 == null) {
            this.L2 = 1.0f;
            this.K2 = 1.0f;
            if (sb5Var == null) {
                return;
            }
        }
        if (!z) {
            ra5 ra5Var = this.k4;
            ol.r(ra5Var);
            ra5Var.run();
            le2 le2Var = this.P2;
            mc5 mc5Var = this.F1;
            if (le2Var == null || le2Var.k()) {
                mc5Var.setVisibility(4);
            } else {
                mc5Var.setVisibility(0);
            }
            boolean W = ne2.W(this.O2);
            a8 a8Var = this.n3;
            if (W) {
                a8Var.setText(pf6.M0(2131743126, null));
            } else {
                a8Var.setText(pf6.M0(2131743033, null));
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
        sb5Var.setAlpha(f3);
        this.J1.setAlpha(f);
        this.L1.setAlpha(f);
        lc5 lc5Var = this.K1;
        lc5Var.setAlpha(f);
        lc5Var.setScaleX(interpolation);
        lc5Var.setScaleY(interpolation);
        qb5 qb5Var = this.I1;
        qb5Var.setScaleX(f3);
        qb5Var.setScaleY(f3);
        qb5Var.setAlpha(f3);
        this.H1.setAlpha(f3);
        this.X2.setAlpha(f);
        int i = f3 != 0.0f ? 0 : 4;
        if (i != sb5Var.getVisibility()) {
            sb5Var.setVisibility(i);
            qb5Var.setVisibility(i);
        }
    }

    public final void F0() {
        float f = this.s3.b.a;
        int i = f > 0.0f ? 0 : 8;
        mb5 mb5Var = this.u1;
        mb5Var.setAlpha(f);
        lb5 lb5Var = this.v1;
        lb5Var.setAlpha(f);
        if (mb5Var.getVisibility() != i) {
            mb5Var.setVisibility(i);
            lb5Var.setVisibility(i);
            if (i == 8) {
                jb5 jb5Var = this.w1;
                if (jb5Var.isFocused()) {
                    jb5Var.clearFocus();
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
        ma5 ma5Var = this.k1;
        if (sharedInstance == null) {
            nscVar.c(R.drawable.msg_voiceshare, -1, 0, 0.3f, true, pf6.M0(2131743075, null), false, z);
            boolean z2 = ne2.t0(this.O2) || (ne2.N(this.O2) && ne2.w(3, this.O2));
            fd5 fd5Var = (fd5) ma5Var.c.get(nscVar);
            if (fd5Var != null) {
                fd5Var.d.a(z2, z);
                nscVar.setEnabled(z2);
            }
            nscVar.b(true, false);
            return;
        }
        fd5 fd5Var2 = (fd5) ma5Var.c.get(nscVar);
        if (fd5Var2 != null) {
            fd5Var2.d.a(true, z);
            nscVar.setEnabled(true);
        }
        boolean z3 = sharedInstance.isBluetoothOn() || sharedInstance.isBluetoothWillOn();
        boolean z4 = !z3 && sharedInstance.isSpeakerphoneOn();
        if (z3) {
            nscVar.c(R.drawable.calls_bluetooth, -1, 0, 0.1f, true, pf6.M0(2131743141, null), false, z);
        } else if (z4) {
            nscVar.c(R.drawable.calls_speaker, -1, 0, 0.3f, true, pf6.M0(2131742877, null), false, z);
        } else if (sharedInstance.isHeadsetPlugged()) {
            nscVar.c(R.drawable.calls_headphones, -1, 0, 0.1f, true, pf6.M0(2131743139, null), false, z);
        } else {
            nscVar.c(R.drawable.calls_speaker, -1, 0, 0.1f, true, pf6.M0(2131742877, null), false, z);
        }
        nscVar.b(z4, z);
        T0();
        VoIPService sharedInstance2 = VoIPService.getSharedInstance();
        int i = (sharedInstance2 == null || !sharedInstance2.isBluetoothHeadsetConnected()) ? R.drawable.filled_sound_on : R.drawable.filled_calls_bluetooth_s;
        if (this.P1 != i) {
            this.P1 = i;
            ol.M3(this.Q1, i);
        }
        nsc nscVar2 = this.m1;
        if (nscVar2.getVisibility() == 0) {
            nscVar2.c(0, -1, 0, 1.0f, true, R0(T0()), false, z);
            nscVar2.b(T0() != 1, z);
        }
    }

    public final void G0() {
        r99 r99Var = this.z1;
        if (r99Var != null) {
            float f = this.s3.b.a * this.l5.e;
            r99Var.setAlpha(f);
            int i = f > 0.0f ? 0 : 8;
            if (this.z1.getVisibility() != i) {
                this.z1.setVisibility(i);
                if (i == 8) {
                    this.z1.k();
                }
            }
            r99 r99Var2 = this.z1;
            if (r99Var2.O0 || f != 1.0f) {
                return;
            }
            r99Var2.O0 = true;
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
        le2 le2Var = this.P2;
        nsc nscVar4 = this.p1;
        int i3 = 6;
        if (le2Var == null || le2Var.k()) {
            if (B0()) {
                i3 = 5;
            } else if (this.P2.b.schedule_start_subscribed) {
                i3 = 7;
            }
            C1(i3, z);
            nscVar4.c(R.drawable.calls_decline, -1, xtb.w0(null, xtb.uh, false), 0.3f, false, pf6.M0(2131751998, null), false, false);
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
                TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) this.P2.d.f(t87.B1(this.q2));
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
                za5 za5Var = this.P3;
                int i6 = i5 + ((za5Var == null && za5Var.b) ? 8 : 0) + (!z8 ? 16 : 0);
                z9 = (this.d2 | 2) == (i6 | 2);
                this.d2 = i6;
                boolean z11 = z3;
                nsc nscVar5 = this.n1;
                if (z5) {
                    nscVar5.c(R.drawable.calls_video, -1, 0, 1.0f, true, pf6.M0(2131743127, null), !z11, z);
                    nscVar5.b(true, false);
                }
                nsc nscVar6 = this.l1;
                if (i2 != 0) {
                    nscVar6.c(0, -1, 0, 1.0f, true, pf6.M0(2131743044, null), false, false);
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
                        ol.M3(this.Q1, i7);
                    }
                    nscVar2 = nscVar5;
                    nscVar = nscVar6;
                    nscVar7.c(0, -1, 0, 1.0f, true, R0(T0()), false, z);
                    nscVar3 = nscVar7;
                    z10 = z;
                    nscVar3.b(T0() != 1, z10);
                }
                nsc nscVar8 = nscVar3;
                nscVar4.c(R.drawable.calls_decline, -1, xtb.w0(null, xtb.uh, false), 0.3f, false, pf6.M0(2131743002, null), false, false);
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
        TLRPC.GroupCallParticipant groupCallParticipant2 = (TLRPC.GroupCallParticipant) this.P2.d.f(t87.B1(this.q2));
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
        TLRPC.GroupCallParticipant groupCallParticipant3 = (TLRPC.GroupCallParticipant) this.P2.d.f(t87.B1(this.q2));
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
        za5 za5Var2 = this.P3;
        int i62 = i52 + ((za5Var2 == null && za5Var2.b) ? 8 : 0) + (!z8 ? 16 : 0);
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
        nscVar4.c(R.drawable.calls_decline, -1, xtb.w0(null, xtb.uh, false), 0.3f, false, pf6.M0(2131743002, null), false, false);
        if (z9) {
            F1(false);
        }
        nscVar2.d(true, z10);
        nscVar.d(true, z10);
        nscVar82.d(true, z10);
    }

    public final void H0() {
        boolean z = r5;
        ma5 ma5Var = this.k1;
        if (z) {
            ma5Var.setTranslationX(0.0f);
            ma5Var.setTranslationY(0.0f);
            return;
        }
        boolean z2 = q5;
        cn0 cn0Var = this.k5;
        if (z2) {
            ma5Var.setTranslationX(cn0Var.e * ol.M(94.0f));
            ma5Var.setTranslationY(0.0f);
        } else {
            ma5Var.setTranslationX(0.0f);
            ma5Var.setTranslationY(cn0Var.e * ol.M(94.0f));
        }
    }

    public final void H1() {
        boolean z;
        TLRPC.Chat M0;
        TLRPC.User user;
        xb5 xb5Var = this.D1;
        if (xb5Var == null || this.P2 == null) {
            return;
        }
        SpannableStringBuilder spannableStringBuilder = null;
        int i = 0;
        for (int i2 = 0; i2 < this.P2.P.m(); i2++) {
            long j = this.P2.P.j(i2);
            TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) this.P2.P.f(j);
            if (!groupCallParticipant.self) {
                za5 za5Var = this.P3;
                za5Var.getClass();
                if (za5Var.x.get(t87.B1(groupCallParticipant.peer)) <= 0 && this.n4.get(j, 0) != 1) {
                    long B1 = t87.B1(groupCallParticipant.peer);
                    if (spannableStringBuilder == null) {
                        spannableStringBuilder = new SpannableStringBuilder();
                    }
                    if (i < 2) {
                        int i3 = this.a;
                        if (B1 > 0) {
                            user = zg7.s1(i3).X1(Long.valueOf(B1));
                            M0 = null;
                        } else {
                            M0 = zg7.s1(i3).M0(Long.valueOf(B1));
                            user = null;
                        }
                        if (user != null || M0 != null) {
                            if (i != 0) {
                                spannableStringBuilder.append((CharSequence) ", ");
                            }
                            if (user != null) {
                                spannableStringBuilder.append(mhc.k(user, true), new zdc(ol.o()), 0);
                            } else {
                                spannableStringBuilder.append(M0.title, new zdc(ol.o()), 0);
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
            String J0 = pf6.J0(i, "MembersAreSpeakingToast");
            int indexOf = J0.indexOf("un1");
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(J0);
            spannableStringBuilder2.replace(indexOf, indexOf + 3, (CharSequence) spannableStringBuilder);
            xb5Var.getAdditionalSubtitleTextView().k(spannableStringBuilder2);
            z = true;
        } else {
            z = false;
        }
        xb5Var.getSubtitleTextView().k(pf6.G(this.P2.b.participants_count + ((this.E1.M || VoIPService.getSharedInstance() == null) ? 0 : !VoIPService.getSharedInstance().isJoined() ? 1 : 0), d1() ? "ViewersWatching" : "Participants", new Object[0]));
        if (z != this.i4) {
            this.i4 = z;
            xb5Var.invalidate();
            xb5Var.getSubtitleTextView().setPivotX(0.0f);
            xb5Var.getSubtitleTextView().setPivotY(xb5Var.getMeasuredHeight() >> 1);
            xb5Var.getSubtitleTextView().animate().scaleX(this.i4 ? 0.98f : 1.0f).scaleY(this.i4 ? 0.9f : 1.0f).alpha(this.i4 ? 0.0f : 1.0f).setDuration(150L);
            ol.S3(xb5Var.getAdditionalSubtitleTextView(), this.i4);
        }
    }

    public final void I0() {
        boolean z = r5;
        va5 va5Var = this.a4;
        if (z) {
            va5Var.setTranslationX(0.0f);
            va5Var.setTranslationY(0.0f);
            return;
        }
        boolean z2 = q5;
        cn0 cn0Var = this.k5;
        if (z2) {
            va5Var.setTranslationX(cn0Var.e * ol.M(94.0f));
            va5Var.setTranslationY(0.0f);
        } else {
            va5Var.setTranslationX(0.0f);
            va5Var.setTranslationY(cn0Var.e * ol.M(94.0f));
        }
    }

    public final void I1(boolean z) {
        le2 le2Var = this.P2;
        qa5 qa5Var = this.T2;
        if (le2Var == null) {
            if (ne2.W(this.O2)) {
                qa5Var.b(pf6.M0(2131743100, null), z);
                return;
            } else {
                qa5Var.b(pf6.M0(2131742979, null), z);
                return;
            }
        }
        boolean isEmpty = TextUtils.isEmpty(le2Var.b.title);
        xb5 xb5Var = this.D1;
        if (isEmpty) {
            TLRPC.Chat chat = this.O2;
            if (chat != null && !chat.title.equals(xb5Var.getTitle())) {
                TLRPC.Chat chat2 = this.O2;
                xb5 xb5Var2 = this.D1;
                if (z) {
                    xb5Var2.R(chat2.title, true, 180L, null);
                    xb5Var.getTitleTextView().setOnClickListener(new p95(this, (byte) 8));
                } else {
                    xb5Var2.setTitle(chat2.title);
                }
                if (!ne2.W(this.O2)) {
                    qa5Var.b(pf6.M0(2131742944, null), z);
                } else if (d1()) {
                    qa5Var.b(this.O2.title, z);
                } else {
                    qa5Var.b(pf6.M0(2131743085, null), z);
                }
            } else if (this.O2 == null) {
                xb5Var.setTitle(pf6.M0(2131751780, null));
                qa5Var.b(pf6.M0(2131751780, null), z);
            }
        } else if (!this.P2.b.title.equals(xb5Var.getTitle())) {
            le2 le2Var2 = this.P2;
            xb5 xb5Var3 = this.D1;
            if (z) {
                xb5Var3.R(le2Var2.b.title, true, 180L, null);
                xb5Var.getTitleTextView().setOnClickListener(new p95(this, (byte) 7));
            } else {
                xb5Var3.setTitle(le2Var2.b.title);
            }
            qa5Var.b(this.P2.b.title, z);
        }
        ura titleTextView = xb5Var.getTitleTextView();
        if (!this.P2.w) {
            if (titleTextView.getRightDrawable() != null) {
                titleTextView.i(null);
                qa5Var.getTextView().setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
                qa5Var.getNextTextView().setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
                return;
            }
            return;
        }
        if (titleTextView.getRightDrawable() == null) {
            titleTextView.i(new bd5(titleTextView));
            TextView textView = qa5Var.getTextView();
            textView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, new bd5(textView), (Drawable) null);
            TextView nextTextView = qa5Var.getNextTextView();
            nextTextView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, new bd5(nextTextView), (Drawable) null);
        }
    }

    public final void J0() {
        int i;
        float f = this.m5.f;
        o9d o9dVar = this.s3;
        float S1 = ol.S1(r5 ? (1.0f - this.n5.e) * ol.M(-91.0f) : q5 ? 0.0f : ((this.k5.e * ol.M(94.0f)) - (ol.M(104.0f) * this.P3.c)) - ol.M(91.0f), -((o9dVar.d() - this.b.getPaddingBottom()) + f + (ol.M(68.0f) * this.l5.e) + ol.M(10.0f)), o9dVar.b.a);
        float measuredHeight = ((this.b.getMeasuredHeight() - this.o2) + S1) - this.r0;
        float max = Math.max((measuredHeight / 3.0f) * 2.0f, measuredHeight - ol.M(250.0f));
        wc6 wc6Var = this.g3;
        if (wc6Var != null) {
            i = wc6Var.getContentHeight();
            wc6Var.setTranslationY(S1);
        } else {
            i = 0;
        }
        float f2 = i;
        yd5 yd5Var = this.R1;
        yd5Var.setTranslationY(S1 - f2);
        yd5Var.setVisibleHeight((int) Math.max(0.0f, max - f2));
    }

    public final void J1() {
        float f;
        x21 x21Var;
        if (this.E != null) {
            int M = ol.M(74.0f);
            float f2 = this.o2 - M;
            if (this.r0 + f2 < a.getCurrentActionBarHeight()) {
                f = Math.min(1.0f, ((a.getCurrentActionBarHeight() - f2) - this.r0) / ((M - this.r0) - ol.M(14.0f)));
                f2 -= (int) ((a.getCurrentActionBarHeight() - r0) * f);
            } else {
                f = 0.0f;
            }
            this.E.setTranslationY(ol.S1(((-r0.getTop()) - this.E.getHeight()) + f2 + this.b.getPaddingTop() + ol.M(10.0f), this.D1.getY() + (-this.E.getTop()) + r4.getHeight(), f));
            t31 t31Var = t31.x;
            if (t31Var == null || (x21Var = t31Var.e) == null || x21Var.getParent() == null || x21Var.getParent().getParent() != this.E) {
                return;
            }
            x21Var.setTop(f > 0.5f);
        }
    }

    public final void K0() {
        if (this.z1 != null) {
            this.z1.setTranslationY((-this.s3.d()) + this.b.getPaddingBottom() + ((-this.l5.e) * ol.M(64.0f)));
        }
    }

    public final void L0() {
        float f = this.l5.e;
        float S1 = ol.S1(0.25f, 1.0f, f);
        ImageView imageView = this.y1;
        imageView.setScaleX(S1);
        imageView.setScaleY(ol.S1(0.25f, 1.0f, f));
        imageView.setAlpha(f);
        imageView.setClickable(f > 0.9f);
        float f2 = 1.0f - f;
        float S12 = ol.S1(0.25f, 1.0f, f2);
        ImageView imageView2 = this.x1;
        imageView2.setScaleX(S12);
        imageView2.setScaleY(ol.S1(0.25f, 1.0f, f2));
        imageView2.setAlpha(f2);
        imageView2.setClickable(f2 > 0.9f);
    }

    public final void M0() {
        fe5 fe5Var = this.K4;
        if (fe5Var != null) {
            fe5Var.a.setRoundCorners(ol.M(8.0f));
            fe5 fe5Var2 = this.K4;
            fe5Var2.h = false;
            fe5Var2.j(false);
            this.K4.invalidate();
            this.P3.invalidate();
        }
        uf5 uf5Var = this.I4;
        if (uf5Var != null && !this.M4 && uf5Var.getParent() != null) {
            this.b.removeView(this.I4);
        }
        uf5 uf5Var2 = this.I4;
        if (uf5Var2 != null) {
            uf5Var2.setProgressToAvatarPreview(0.0f);
            this.I4.setAboutVisible(false);
            this.I4.getAvatarImageView().setAlpha(1.0f);
        }
        jd5 jd5Var = this.L4;
        if (jd5Var != null) {
            jd5Var.getAvatarImageView().setAlpha(1.0f);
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

    @Override // ky0
    public final ArrayList P() {
        return new ArrayList();
    }

    public final void P0(int[] iArr, int i) {
        if (d1()) {
            int i2 = xtb.Bh;
            iArr[0] = xtb.w0(null, i2, false);
            iArr[1] = ol.S0(this.J3, 1.0f, xtb.w0(null, xtb.Ch, false), xtb.w0(null, xtb.qh, false));
            iArr[2] = ol.S0(this.J3, 1.0f, xtb.w0(null, xtb.bh, false), xtb.w0(null, i2, false));
        } else if (i == 0) {
            iArr[0] = xtb.w0(null, xtb.Ah, false);
            iArr[1] = ol.S0(this.J3, 1.0f, xtb.w0(null, xtb.ph, false), xtb.w0(null, xtb.qh, false));
            iArr[2] = xtb.w0(null, xtb.oh, false);
        } else if (i == 1) {
            iArr[0] = xtb.w0(null, xtb.xh, false);
            iArr[1] = ol.S0(this.J3, 1.0f, xtb.w0(null, xtb.sh, false), xtb.w0(null, xtb.th, false));
            iArr[2] = xtb.w0(null, xtb.rh, false);
        } else if (c1(i)) {
            iArr[0] = xtb.w0(null, xtb.bi, false);
            iArr[1] = xtb.w0(null, xtb.ci, false);
            iArr[2] = xtb.w0(null, xtb.di, false);
        } else {
            int i3 = xtb.Bh;
            iArr[0] = xtb.w0(null, i3, false);
            iArr[1] = ol.S0(this.J3, 1.0f, xtb.w0(null, xtb.Dh, false), xtb.w0(null, xtb.Eh, false));
            iArr[2] = ol.S0(this.J3, 1.0f, xtb.w0(null, xtb.bh, false), xtb.w0(null, i3, false));
        }
        if (c1(i)) {
            iArr[3] = lo2.f(0.5f, xtb.w0(null, xtb.Zh, false), xtb.w0(null, xtb.bi, false));
        } else if (i == 1) {
            iArr[3] = lo2.f(0.75f, xtb.w0(null, xtb.sh, false), lo2.f(0.5f, xtb.w0(null, xtb.wh, false), xtb.w0(null, xtb.yh, false)));
        } else {
            iArr[3] = lo2.f(0.5f, xtb.w0(null, xtb.Ah, false), xtb.w0(null, xtb.zh, false));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void Q0(me2 me2Var) {
        me2 me2Var2;
        if (me2Var == null) {
            this.X1.setRequestedOrientation(-1);
        }
        if (VoIPService.getSharedInstance() != null) {
            za5 za5Var = this.P3;
            if (za5Var.r != null) {
                return;
            }
            boolean z = r5;
            ViewTreeObserver.OnPreDrawListener onPreDrawListener = this.e4;
            mc5 mc5Var = this.F1;
            byte b = 1;
            int i = 0;
            Object[] objArr = 0;
            Object[] objArr2 = 0;
            if (!z) {
                if (onPreDrawListener != null) {
                    mc5Var.getViewTreeObserver().removeOnPreDrawListener(this.e4);
                    this.e4 = null;
                }
                if (me2Var == null) {
                    if (mc5Var.getVisibility() == 0) {
                        ViewTreeObserver viewTreeObserver = mc5Var.getViewTreeObserver();
                        bc5 bc5Var = new bc5(this, b);
                        this.e4 = bc5Var;
                        viewTreeObserver.addOnPreDrawListener(bc5Var);
                        return;
                    }
                    mc5Var.setVisibility(0);
                    y0(false);
                    this.h2 = true;
                    ViewTreeObserver viewTreeObserver2 = mc5Var.getViewTreeObserver();
                    bc5 bc5Var2 = new bc5(this, objArr == true ? 1 : 0);
                    this.e4 = bc5Var2;
                    viewTreeObserver2.addOnPreDrawListener(bc5Var2);
                    return;
                }
                va5 va5Var = this.a4;
                if (va5Var.getVisibility() == 0) {
                    za5Var.h(me2Var);
                    ol.W3(va5Var);
                    return;
                }
                va5Var.setVisibility(0);
                kd5 kd5Var = this.d4;
                kd5Var.G(va5Var, false);
                this.h2 = true;
                if (!za5Var.b) {
                    ArrayList arrayList = kd5Var.e;
                    v86 v86Var = (v86) va5Var.getLayoutManager();
                    if (v86Var != null) {
                        while (true) {
                            if (i >= arrayList.size()) {
                                break;
                            }
                            if (((me2) arrayList.get(i)).equals(me2Var)) {
                                v86Var.g1(i, ol.M(13.0f));
                                break;
                            }
                            i++;
                        }
                    }
                }
                ViewTreeObserver viewTreeObserver3 = mc5Var.getViewTreeObserver();
                z zVar = new z(this, me2Var, (byte) 3);
                this.e4 = zVar;
                viewTreeObserver3.addOnPreDrawListener(zVar);
                return;
            }
            if (onPreDrawListener != null) {
                mc5Var.getViewTreeObserver().removeOnPreDrawListener(this.e4);
                this.e4 = null;
            }
            ArrayList arrayList2 = new ArrayList();
            nf5 nf5Var = this.c4;
            ArrayList arrayList3 = this.N3;
            ArrayList arrayList4 = this.O3;
            if (me2Var == null) {
                arrayList4.clear();
                arrayList4.addAll(arrayList3);
                for (int i2 = 0; i2 < arrayList4.size(); i2++) {
                    fe5 fe5Var = (fe5) arrayList4.get(i2);
                    ld5 ld5Var = fe5Var.c;
                    if (ld5Var != null) {
                        ld5Var.setRenderer(null);
                        jd5 jd5Var = fe5Var.d;
                        if (jd5Var != null) {
                            jd5Var.setRenderer(null);
                        }
                        ld5 ld5Var2 = fe5Var.e;
                        if (ld5Var2 != null) {
                            ld5Var2.setRenderer(null);
                        }
                        arrayList2.add(fe5Var.x);
                        fe5Var.b(false);
                        fe5Var.animate().alpha(0.0f).setListener(new wb5(this, fe5Var, objArr2 == true ? 1 : 0));
                    }
                }
                this.B4 = false;
                nf5Var.H(this.b4, true, true);
            } else {
                arrayList4.clear();
                arrayList4.addAll(arrayList3);
                for (int i3 = 0; i3 < arrayList4.size(); i3++) {
                    fe5 fe5Var2 = (fe5) arrayList4.get(i3);
                    if (fe5Var2.e != null && ((me2Var2 = fe5Var2.x) == null || !me2Var2.equals(me2Var))) {
                        arrayList2.add(fe5Var2.x);
                        fe5Var2.b(false);
                        jd5 jd5Var2 = fe5Var2.d;
                        if (jd5Var2 != null) {
                            jd5Var2.setRenderer(null);
                        }
                        ld5 ld5Var3 = fe5Var2.c;
                        if (ld5Var3 != null) {
                            ld5Var3.setRenderer(null);
                        }
                        fe5Var2.animate().alpha(0.0f).setListener(new wb5(this, fe5Var2, b));
                    }
                }
                this.B4 = true;
                nf5Var.r = false;
                if (!arrayList2.isEmpty()) {
                    ol.d3(new ji4(this, arrayList2, (byte) 20));
                }
            }
            boolean z2 = !za5Var.b;
            ViewTreeObserver viewTreeObserver4 = mc5Var.getViewTreeObserver();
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
        TLRPC.Chat M0 = zg7.s1(i).M0(Long.valueOf(U0()));
        byte b = 0;
        if (M0 != null && !ne2.t0(M0)) {
            TLRPC.ChatFull N0 = zg7.s1(i2).N0(U0());
            String K = ne2.K(this.O2, false);
            String o = !TextUtils.isEmpty(K) ? ny6.o(zg7.s1(i2).N2, "/", K, new StringBuilder()) : (N0 == null || (tL_chatInviteExported = N0.exported_invite) == null) ? null : tL_chatInviteExported.link;
            if (!TextUtils.isEmpty(o)) {
                j1(null, o, true, z);
                return;
            }
            TLRPC.TL_messages_exportChatInvite tL_messages_exportChatInvite = new TLRPC.TL_messages_exportChatInvite();
            tL_messages_exportChatInvite.peer = zg7.l1(this.O2);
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
                ConnectionsManager.getInstance(i2).sendRequest(exportgroupcallinvite, new y95(this, i3, z, b));
                i3++;
            }
        }
    }

    public final UndoView X0() {
        if (!r5) {
            za5 za5Var = this.P3;
            if (za5Var.b) {
                return za5Var.getUndoView();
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
        yd5 yd5Var = this.R1;
        if (yd5Var != null) {
            yd5Var.H0(this.j1.a, le2Var.h(false));
        }
        this.D1.setTitleRightMargin(ol.M(48.0f) << 1);
        ArrayList arrayList = this.P2.e;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((TLRPC.GroupCallParticipant) arrayList.get(i)).lastActiveDate = r6.active_date;
        }
        VoIPService.getSharedInstance().registerStateListener(this);
        lc5 lc5Var = this.K1;
        if (lc5Var == null || lc5Var.getVisibility() != 0) {
            return;
        }
        this.p1.c(R.drawable.calls_decline, -1, xtb.w0(null, xtb.uh, false), 0.3f, false, pf6.M0(2131743002, null), false, true);
        F1(true);
        this.n3.setText(pf6.M0(ne2.W(this.O2) ? 2131743119 : 2131743018, null));
        mc5 mc5Var = this.F1;
        mc5Var.setVisibility(0);
        r7 r7Var = this.Y2;
        r7Var.setVisibility(0);
        AnimatorSet animatorSet = new AnimatorSet();
        Property property = View.ALPHA;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(mc5Var, (Property<mc5, Float>) property, 0.0f, 1.0f);
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(mc5Var, (Property<mc5, Float>) View.TRANSLATION_Y, ol.M(200.0f), 0.0f);
        Property property2 = View.SCALE_X;
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(lc5Var, (Property<lc5, Float>) property2, 0.0f);
        Property property3 = View.SCALE_Y;
        ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(lc5Var, (Property<lc5, Float>) property3, 0.0f);
        ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(lc5Var, (Property<lc5, Float>) property, 0.0f);
        ura uraVar = this.J1;
        ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat(uraVar, (Property<ura, Float>) property2, 0.0f);
        ObjectAnimator ofFloat7 = ObjectAnimator.ofFloat(uraVar, (Property<ura, Float>) property3, 0.0f);
        ObjectAnimator ofFloat8 = ObjectAnimator.ofFloat(uraVar, (Property<ura, Float>) property, 0.0f);
        ura uraVar2 = this.L1;
        animatorSet.playTogether(ofFloat, ofFloat2, ofFloat3, ofFloat4, ofFloat5, ofFloat6, ofFloat7, ofFloat8, ObjectAnimator.ofFloat(uraVar2, (Property<ura, Float>) property2, 0.0f), ObjectAnimator.ofFloat(uraVar2, (Property<ura, Float>) property3, 0.0f), ObjectAnimator.ofFloat(uraVar2, (Property<ura, Float>) property, 0.0f), ObjectAnimator.ofFloat(r7Var, (Property<r7, Float>) property2, 0.0f, 1.0f), ObjectAnimator.ofFloat(r7Var, (Property<r7, Float>) property3, 0.0f, 1.0f), ObjectAnimator.ofFloat(r7Var, (Property<r7, Float>) property, 0.0f, 1.0f));
        animatorSet.setInterpolator(j63.g);
        animatorSet.addListener(new cc5(this, b));
        animatorSet.setDuration(300L);
        animatorSet.start();
    }

    public final void Z0(long j, boolean z) {
        if (this.P2 != null) {
            k5 k5Var = this.j1;
            TLRPC.User X1 = zg7.s1(k5Var.a).X1(Long.valueOf(j));
            if (X1 != null) {
                byte b = 0;
                pd[] pdVarArr = {new pd(3, null, getContext())};
                TL_phone.inviteToGroupCall invitetogroupcall = new TL_phone.inviteToGroupCall();
                le2 le2Var = this.P2;
                invitetogroupcall.call = le2Var.h(le2Var.a);
                TLRPC.TL_inputUser tL_inputUser = new TLRPC.TL_inputUser();
                tL_inputUser.user_id = X1.id;
                tL_inputUser.access_hash = X1.access_hash;
                invitetogroupcall.users.add(tL_inputUser);
                int sendRequest = ConnectionsManager.getInstance(k5Var.a).sendRequest(invitetogroupcall, new da5(this, j, pdVarArr, X1, z, invitetogroupcall));
                if (sendRequest != 0) {
                    ol.e3(new ea5(this, pdVarArr, sendRequest, b), 500L);
                }
            }
        }
    }

    public final boolean a1() {
        int M = ol.M(74.0f);
        float f = this.o2 - M;
        return (((((float) this.r0) + f) > ((float) a.getCurrentActionBarHeight()) ? 1 : ((((float) this.r0) + f) == ((float) a.getCurrentActionBarHeight()) ? 0 : -1)) < 0 ? Math.min(1.0f, ((((float) a.getCurrentActionBarHeight()) - f) - ((float) this.r0)) / ((float) ((M - this.r0) - ol.M(14.0f)))) : 0.0f) > 0.5f;
    }

    public final boolean b1() {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        return sharedInstance != null && sharedInstance.isConference();
    }

    public final boolean d1() {
        le2 le2Var = this.P2;
        return le2Var != null && le2Var.b.rtmp_stream;
    }

    @Override // as7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ConferenceCall conferenceCall;
        TLRPC.GroupCallParticipant groupCallParticipant;
        TLRPC.GroupCallParticipant groupCallParticipant2;
        me2 me2Var;
        VoIPService sharedInstance;
        byte b;
        byte b2;
        int i3 = es7.v2;
        mc5 mc5Var = this.F1;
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
                    ve4.g(th, true);
                }
                this.i2 = SystemClock.elapsedRealtime();
                ol.e3(new r95(this, b4), 3000L);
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
            int childCount = mc5Var.getChildCount();
            for (int i5 = 0; i5 < childCount; i5++) {
                View childAt = mc5Var.getChildAt(i5);
                if (childAt instanceof uf5) {
                    ((uf5) childAt).a(true, false);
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
                        ArrayList arrayList = zg7.s1(k5Var.a).y;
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
                        TLRPC.User X1 = zg7.s1(k5Var.a).X1(l2);
                        if (X1 != null) {
                            if (this.P2.b.participants_count < 250 || mhc.y(X1) || X1.verified || i4 != 0) {
                                X0().k(0L, 44, X1, this.O2, null, null);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    TLRPC.Chat M0 = zg7.s1(k5Var.a).M0(Long.valueOf(-longValue));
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
        if (i == es7.x2) {
            za5 za5Var = this.P3;
            if (za5Var.b && this.P2 != null) {
                boolean c = za5Var.c();
                le2 le2Var3 = this.P2;
                if (le2Var3 != null && za5Var.b && (me2Var = za5Var.e) != null && le2Var3.d.f(t87.B1(me2Var.a.peer)) == null) {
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
                        if (this.P2.P.g(t87.B1(me2Var3.a.peer), null) != null) {
                            TLRPC.GroupCallParticipant groupCallParticipant3 = me2Var3.a;
                            if (!groupCallParticipant3.muted_by_you && za5Var.d != t87.B1(groupCallParticipant3.peer)) {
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
            za5Var.setVisibleParticipant(true);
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
                AlertDialog$Builder K = qj.K(getContext(), pf6.M0(2131742944, null), "GROUPCALL_PARTICIPANTS_TOO_MUCH".equals(str) ? ne2.W(this.O2) ? pf6.M0(2131743090, null) : pf6.M0(2131742957, null) : ("ANONYMOUS_CALLS_DISABLED".equals(str) || "GROUPCALL_ANONYMOUS_FORBIDDEN".equals(str)) ? ne2.W(this.O2) ? pf6.M0(2131743116, null) : pf6.M0(2131743008, null) : z00.k(new StringBuilder(pf6.M0(2131751062, null)), "\n", str));
                K.i(new x95(this, b3));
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
            long B1 = t87.B1(this.q2);
            le2 le2Var4 = this.P2;
            if (le2Var4 == null || chatFull.id != (-B1) || (groupCallParticipant2 = (TLRPC.GroupCallParticipant) le2Var4.d.f(B1)) == null) {
                return;
            }
            groupCallParticipant2.about = chatFull.about;
            y0(true);
            ol.W3(mc5Var);
            if (this.q4 != null) {
                while (i4 < this.q4.getChildCount()) {
                    View childAt2 = this.q4.getChildAt(i4);
                    if ((childAt2 instanceof a8) && childAt2.getTag() != null && ((Integer) childAt2.getTag()).intValue() == 10) {
                        ((a8) childAt2).j(pf6.M0(TextUtils.isEmpty(groupCallParticipant2.about) ? 2131743144 : 2131743054, null), TextUtils.isEmpty(groupCallParticipant2.about) ? R.drawable.msg_addbio : R.drawable.msg_info, null);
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
            int childCount2 = mc5Var.getChildCount();
            long longValue2 = ((Long) objArr[0]).longValue();
            while (i4 < childCount2) {
                pd9 H = mc5Var.H(mc5Var.getChildAt(i4));
                if (H != null) {
                    View view = H.a;
                    if (view instanceof uf5) {
                        uf5 uf5Var = (uf5) view;
                        if (uf5Var.getParticipant() != null) {
                            uf5Var.getParticipant().lastVisibleDate = longValue2;
                        }
                    }
                }
                i4++;
            }
            return;
        }
        if (i == es7.E0) {
            Long l3 = (Long) objArr[0];
            long B12 = t87.B1(this.q2);
            if (this.P2 == null || B12 != l3.longValue() || (groupCallParticipant = (TLRPC.GroupCallParticipant) this.P2.d.f(B12)) == null) {
                return;
            }
            groupCallParticipant.about = ((TLRPC.UserFull) objArr[1]).about;
            y0(true);
            ol.W3(mc5Var);
            if (this.q4 != null) {
                while (i4 < this.q4.getChildCount()) {
                    View childAt3 = this.q4.getChildAt(i4);
                    if ((childAt3 instanceof a8) && childAt3.getTag() != null && ((Integer) childAt3.getTag()).intValue() == 10) {
                        ((a8) childAt3).j(pf6.M0(TextUtils.isEmpty(groupCallParticipant.about) ? 2131743145 : 2131743055, null), TextUtils.isEmpty(groupCallParticipant.about) ? R.drawable.msg_addbio : R.drawable.msg_info, null);
                    }
                    i4++;
                }
                return;
            }
            return;
        }
        if (i == es7.j0) {
            y0(true);
            ol.W3(mc5Var);
            return;
        }
        if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i7 = zg7.s5;
            if ((intValue & 16) != 0) {
                y0(true);
            } else if ((intValue & TLObject.FLAG_19) == 0) {
                return;
            }
            ol.W3(mc5Var);
            return;
        }
        if (i == es7.y2) {
            vb5 vb5Var = this.p2;
            if (vb5Var != null) {
                vb5Var.a(true, true);
            }
            z1();
            return;
        }
        if (i == es7.T3) {
            VoIPService sharedInstance2 = VoIPService.getSharedInstance();
            sc5 sc5Var = this.e2;
            if (sharedInstance2 != null && (conferenceCall = sharedInstance2.conference) != null) {
                strArr = conferenceCall.getEmojis();
            }
            sc5Var.b(strArr);
        }
    }

    @Override // ky0, android.app.Dialog, android.content.DialogInterface, xg0
    public final void dismiss() {
        LaunchActivity launchActivity = this.X1;
        launchActivity.a1.remove(this.j4);
        this.X1.setRequestedOrientation(-1);
        p5 = false;
        mh5 mh5Var = this.u3;
        if (mh5Var != null) {
            mh5Var.dismiss();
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

    public final void e1(LaunchActivity launchActivity, le2 le2Var, View view, int i) {
        TLRPC.Chat chat;
        final Long l;
        boolean z;
        final ke2 ke2Var;
        if (view instanceof ld5) {
            Q0(((ld5) view).getParticipant());
            return;
        }
        if (view instanceof uf5) {
            v1((uf5) view);
            return;
        }
        boolean z2 = view instanceof md5;
        final byte b = 0;
        final byte b2 = 1;
        zc5 zc5Var = this.E1;
        if (!z2) {
            if (i != zc5Var.x) {
                if (i != zc5Var.y) {
                    if (i == zc5Var.E) {
                        k1();
                        return;
                    }
                    return;
                }
                le2 le2Var2 = this.P2;
                if (le2Var2 == null || le2Var2.b == null) {
                    return;
                }
                thc thcVar = new thc(launchActivity, this.a, new v73());
                le2 le2Var3 = this.P2;
                thcVar.o2.addAll(le2Var3 != null ? (Collection) Collection.-EL.stream(le2Var3.e).map(new w00((byte) 8)).collect(Collectors.toSet()) : null);
                thcVar.a1(false, true);
                thcVar.n2 = new r95(this, (byte) 9);
                thcVar.a1(false, true);
                thcVar.p2 = new gg2((Object) this, (Object) le2Var, (byte) 25);
                thcVar.show();
                return;
            }
            if (ne2.T(this.O2) && (chat = this.O2) != null && !chat.megagroup && ne2.t0(chat)) {
                V0(false);
                return;
            }
            k5 k5Var = this.j1;
            TLRPC.ChatFull N0 = zg7.s1(k5Var.a).N0(U0());
            if (N0 != null) {
                this.m2 = false;
                Context context = getContext();
                int i2 = k5Var.a;
                TLRPC.Chat chat2 = this.O2;
                le2 le2Var4 = this.P2;
                mh5 mh5Var = new mh5(context, i2, chat2, N0, le2Var4.d, le2Var4.n);
                this.u3 = mh5Var;
                mh5Var.setOnDismissListener(new x95(this, (byte) 3));
                mh5 mh5Var2 = this.u3;
                mh5Var2.W1 = new ia5(this);
                mh5Var2.show();
                return;
            }
            return;
        }
        md5 md5Var = (md5) view;
        if (md5Var.getUser() != null) {
            if (!b1()) {
                this.X1.N0(this.a);
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", md5Var.getUser().id);
                if (md5Var.a.getImageReceiver().E()) {
                    bundle.putBoolean("expandPhoto", true);
                }
                this.X1.t0(new ProfileActivity(bundle, null));
                dismiss();
                return;
            }
            int i3 = i - zc5Var.n;
            if (i3 < 0 || i3 >= this.P2.m.size()) {
                int i4 = i - zc5Var.s;
                if (i4 < 0 || i4 >= this.P2.l.size()) {
                    int i5 = i - zc5Var.f;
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
                    cy5 I = cy5.I(this.c, this.H0, md5Var);
                    I.l(R.drawable.msg_endcall, pf6.M0(2131749206, null), new Runnable(this) { // from class: ba5
                        public final /* synthetic */ ed5 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b3 = b;
                            final byte b4 = 0;
                            Long l2 = l;
                            ke2 ke2Var2 = ke2Var;
                            final ed5 ed5Var = this.b;
                            final byte b5 = 1;
                            ed5Var.getClass();
                            switch (b3) {
                                case 0:
                                    TL_phone.declineConferenceCallInvite declineconferencecallinvite = new TL_phone.declineConferenceCallInvite();
                                    declineconferencecallinvite.msg_id = ke2Var2.a;
                                    ConnectionsManager.getInstance(ed5Var.a).sendRequest(declineconferencecallinvite, new RequestDelegate() { // from class: ca5
                                        @Override // org.telegram.tgnet.RequestDelegate
                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                            byte b6 = b5;
                                            ed5 ed5Var2 = ed5Var;
                                            switch (b6) {
                                                case 0:
                                                    if (!(tLObject instanceof TLRPC.Updates)) {
                                                        ed5Var2.getClass();
                                                        break;
                                                    } else {
                                                        zg7.s1(ed5Var2.a).X3((TLRPC.Updates) tLObject, false);
                                                        break;
                                                    }
                                                default:
                                                    if (!(tLObject instanceof TLRPC.Updates)) {
                                                        ed5Var2.getClass();
                                                        break;
                                                    } else {
                                                        zg7.s1(ed5Var2.a).X3((TLRPC.Updates) tLObject, false);
                                                        break;
                                                    }
                                            }
                                        }
                                    });
                                    le2 le2Var5 = ed5Var.P2;
                                    if (le2Var5 != null) {
                                        ke2Var2.b = false;
                                        le2Var5.k.put(l2, ke2Var2);
                                        ed5Var.y0(true);
                                        break;
                                    }
                                    break;
                                default:
                                    TL_phone.declineConferenceCallInvite declineconferencecallinvite2 = new TL_phone.declineConferenceCallInvite();
                                    declineconferencecallinvite2.msg_id = ke2Var2.a;
                                    ConnectionsManager.getInstance(ed5Var.a).sendRequest(declineconferencecallinvite2, new RequestDelegate() { // from class: ca5
                                        @Override // org.telegram.tgnet.RequestDelegate
                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                            byte b6 = b4;
                                            ed5 ed5Var2 = ed5Var;
                                            switch (b6) {
                                                case 0:
                                                    if (!(tLObject instanceof TLRPC.Updates)) {
                                                        ed5Var2.getClass();
                                                        break;
                                                    } else {
                                                        zg7.s1(ed5Var2.a).X3((TLRPC.Updates) tLObject, false);
                                                        break;
                                                    }
                                                default:
                                                    if (!(tLObject instanceof TLRPC.Updates)) {
                                                        ed5Var2.getClass();
                                                        break;
                                                    } else {
                                                        zg7.s1(ed5Var2.a).X3((TLRPC.Updates) tLObject, false);
                                                        break;
                                                    }
                                            }
                                        }
                                    });
                                    ArrayList arrayList2 = new ArrayList();
                                    arrayList2.add(Integer.valueOf(ke2Var2.a));
                                    zg7.s1(ed5Var.a).X(arrayList2, null, null, 0L, 0, true, 0);
                                    le2 le2Var6 = ed5Var.P2;
                                    if (le2Var6 != null) {
                                        le2Var6.j.remove(l2);
                                        ed5Var.P2.n.remove(l2);
                                        ed5Var.P2.k.remove(l2);
                                        ed5Var.y0(true);
                                        break;
                                    }
                                    break;
                            }
                        }
                    }, ke2Var.a());
                    I.b(R.drawable.msg_remove, pf6.M0(2131749217, null), new Runnable(this) { // from class: ba5
                        public final /* synthetic */ ed5 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b3 = b2;
                            final byte b4 = 0;
                            Long l2 = l;
                            ke2 ke2Var2 = ke2Var;
                            final ed5 ed5Var = this.b;
                            final byte b5 = 1;
                            ed5Var.getClass();
                            switch (b3) {
                                case 0:
                                    TL_phone.declineConferenceCallInvite declineconferencecallinvite = new TL_phone.declineConferenceCallInvite();
                                    declineconferencecallinvite.msg_id = ke2Var2.a;
                                    ConnectionsManager.getInstance(ed5Var.a).sendRequest(declineconferencecallinvite, new RequestDelegate() { // from class: ca5
                                        @Override // org.telegram.tgnet.RequestDelegate
                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                            byte b6 = b5;
                                            ed5 ed5Var2 = ed5Var;
                                            switch (b6) {
                                                case 0:
                                                    if (!(tLObject instanceof TLRPC.Updates)) {
                                                        ed5Var2.getClass();
                                                        break;
                                                    } else {
                                                        zg7.s1(ed5Var2.a).X3((TLRPC.Updates) tLObject, false);
                                                        break;
                                                    }
                                                default:
                                                    if (!(tLObject instanceof TLRPC.Updates)) {
                                                        ed5Var2.getClass();
                                                        break;
                                                    } else {
                                                        zg7.s1(ed5Var2.a).X3((TLRPC.Updates) tLObject, false);
                                                        break;
                                                    }
                                            }
                                        }
                                    });
                                    le2 le2Var5 = ed5Var.P2;
                                    if (le2Var5 != null) {
                                        ke2Var2.b = false;
                                        le2Var5.k.put(l2, ke2Var2);
                                        ed5Var.y0(true);
                                        break;
                                    }
                                    break;
                                default:
                                    TL_phone.declineConferenceCallInvite declineconferencecallinvite2 = new TL_phone.declineConferenceCallInvite();
                                    declineconferencecallinvite2.msg_id = ke2Var2.a;
                                    ConnectionsManager.getInstance(ed5Var.a).sendRequest(declineconferencecallinvite2, new RequestDelegate() { // from class: ca5
                                        @Override // org.telegram.tgnet.RequestDelegate
                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                            byte b6 = b4;
                                            ed5 ed5Var2 = ed5Var;
                                            switch (b6) {
                                                case 0:
                                                    if (!(tLObject instanceof TLRPC.Updates)) {
                                                        ed5Var2.getClass();
                                                        break;
                                                    } else {
                                                        zg7.s1(ed5Var2.a).X3((TLRPC.Updates) tLObject, false);
                                                        break;
                                                    }
                                                default:
                                                    if (!(tLObject instanceof TLRPC.Updates)) {
                                                        ed5Var2.getClass();
                                                        break;
                                                    } else {
                                                        zg7.s1(ed5Var2.a).X3((TLRPC.Updates) tLObject, false);
                                                        break;
                                                    }
                                            }
                                        }
                                    });
                                    ArrayList arrayList2 = new ArrayList();
                                    arrayList2.add(Integer.valueOf(ke2Var2.a));
                                    zg7.s1(ed5Var.a).X(arrayList2, null, null, 0L, 0, true, 0);
                                    le2 le2Var6 = ed5Var.P2;
                                    if (le2Var6 != null) {
                                        le2Var6.j.remove(l2);
                                        ed5Var.P2.n.remove(l2);
                                        ed5Var.P2.k.remove(l2);
                                        ed5Var.y0(true);
                                        break;
                                    }
                                    break;
                            }
                        }
                    }, false);
                    I.Z(xtb.c0(ol.M(8.0f), ol.M(8.0f), this.s2.getColor()));
                    I.s = (short) 96;
                    I.c0();
                    return;
                }
                l = (Long) this.P2.l.get(i - zc5Var.s);
            } else {
                l = (Long) this.P2.m.get(i - zc5Var.n);
            }
            z = true;
            if (z) {
            }
        }
    }

    @Override // ky0
    public final boolean f0() {
        p5 = true;
        es7.e().k(es7.E2, new Object[0]);
        me5.k(getContext());
        return false;
    }

    public final void f1(ky0 ky0Var, pd pdVar, EditTextBoldCursor editTextBoldCursor, boolean z) {
        if (this.m2) {
            return;
        }
        e eVar = (e) this.X1.N().getFragmentStack().get(this.X1.N().getFragmentStack().size() - 1);
        if (eVar instanceof bw1) {
            boolean ea = ((bw1) eVar).ea();
            this.m2 = true;
            this.n2 = true;
            ol.e3(new sg((Object) ky0Var, (Object) editTextBoldCursor, z, (Object) pdVar, (byte) 19), ea ? 200L : 0L);
            return;
        }
        this.m2 = true;
        this.n2 = true;
        if (ky0Var != null) {
            ky0Var.r0(true);
        } else if (pdVar != null) {
            pdVar.k(true);
        }
        if (z) {
            ol.e3(new l(editTextBoldCursor, (byte) 2), 100L);
        }
    }

    public final void h1() {
        s5 = true;
        ArrayList arrayList = this.O3;
        arrayList.clear();
        arrayList.addAll(this.N3);
        for (int i = 0; i < arrayList.size(); i++) {
            ((fe5) arrayList.get(i)).j(false);
        }
        kc5 kc5Var = this.A1;
        e2d e2dVar = kc5Var.w;
        if (e2dVar != null) {
            e2dVar.b(false);
        }
        kc5Var.G = true;
        this.w1.u();
    }

    public final void i1() {
        s5 = false;
        this.E1.f();
        va5 va5Var = this.a4;
        if (va5Var.getVisibility() == 0) {
            this.d4.G(va5Var, false);
        }
        if (r5) {
            this.c4.I(this.b4, false);
        }
        ArrayList arrayList = this.O3;
        arrayList.clear();
        arrayList.addAll(this.N3);
        for (int i = 0; i < arrayList.size(); i++) {
            ((fe5) arrayList.get(i)).j(true);
        }
        kc5 kc5Var = this.A1;
        e2d e2dVar = kc5Var.w;
        if (e2dVar != null) {
            e2dVar.b(true);
        }
        kc5Var.G = false;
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
            ol.g(str);
            if (ol.D3()) {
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
                    str5 = ne2.W(this.O2) ? pf6.a0("VoipChannelInviteText", null, 2131743118, str4) : pf6.a0("VoipGroupInviteText", null, 2131743010, str4);
                }
                ec5 ec5Var = new ec5(this, getContext(), str5, str3, str4, str3);
                this.g2 = ec5Var;
                ec5Var.j2 = new nz3((Object) this, (byte) 10);
                ec5Var.setOnDismissListener(new x95(this, (byte) 2));
                ol.e3(new r95(this, (byte) 7), !z3 ? 200L : 0L);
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
        ec5 ec5Var2 = new ec5(this, getContext(), str5, str3, str4, str3);
        this.g2 = ec5Var2;
        ec5Var2.j2 = new nz3((Object) this, (byte) 10);
        ec5Var2.setOnDismissListener(new x95(this, (byte) 2));
        ol.e3(new r95(this, (byte) 7), !z3 ? 200L : 0L);
    }

    public final void k1() {
        le2 le2Var = this.P2;
        if (le2Var == null || le2Var.b == null) {
            return;
        }
        pd pdVar = new pd(3, null, getContext());
        pdVar.q(300L);
        TL_phone.exportGroupCallInvite exportgroupcallinvite = new TL_phone.exportGroupCallInvite();
        TLRPC.TL_inputGroupCall tL_inputGroupCall = new TLRPC.TL_inputGroupCall();
        exportgroupcallinvite.call = tL_inputGroupCall;
        TLRPC.GroupCall groupCall = this.P2.b;
        tL_inputGroupCall.id = groupCall.id;
        tL_inputGroupCall.access_hash = groupCall.access_hash;
        ConnectionsManager.getInstance(this.a).sendRequest(exportgroupcallinvite, new wrc(this, pdVar, exportgroupcallinvite, (byte) 1));
    }

    @Override // ky0
    public final void l0() {
        try {
            super.l0();
            RadialProgressView radialProgressView = this.T1;
            if (radialProgressView != null) {
                radialProgressView.setProgressColor(xtb.w0(null, xtb.Fh, false));
            }
            r7 r7Var = this.X2;
            if (r7Var != null) {
                int i = xtb.Yg;
                r7Var.O(xtb.w0(null, i, false), false);
                r7Var.O(xtb.w0(null, i, false), true);
                r7Var.setPopupItemsSelectorColor(xtb.w0(null, xtb.Vg, false));
            }
            int w0 = xtb.w0(null, xtb.Yg, false);
            u1(this.o3, w0);
            u1(this.p3, w0);
            u1(this.c3, w0);
            u1(this.d3, w0);
            u1(this.e3, w0);
            u1(this.n3, xtb.w0(null, xtb.mh, false));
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
    /* JADX WARN: Type inference failed for: r12v7, types: [boolean[], java.lang.String, md, stb] */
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
            TLObject X1 = j > 0 ? zg7.s1(k5Var.a).X1(Long.valueOf(j)) : zg7.s1(k5Var.a).M0(Long.valueOf(-j));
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
                int i5 = xtb.gh;
                pd pdVar = alertDialog$Builder.a;
                pdVar.J = i5;
                TextView textView2 = new TextView(getContext());
                int i6 = xtb.Yg;
                vub.X(textView2, i6, null);
                textView2.setTextSize(1, 16.0f);
                textView2.setGravity((pf6.a0 ? 5 : 3) | 48);
                ?? frameLayout2 = new FrameLayout(getContext());
                alertDialog$Builder.n(frameLayout2);
                oc0 oc0Var = new oc0((stb) null);
                oc0Var.s(ol.M(12.0f));
                af0 af0Var = new af0(getContext());
                af0Var.setRoundRadius(ol.M(20.0f));
                frameLayout2.addView(af0Var, tye.d(40, 40.0f, (pf6.a0 ? 5 : 3) | 48, 22.0f, 5.0f, 22.0f, 0.0f));
                oc0Var.o(X1);
                boolean z2 = X1 instanceof TLRPC.User;
                if (z2) {
                    TLRPC.User user = (TLRPC.User) X1;
                    af0Var.g(user, oc0Var);
                    str = mhc.k(user, true);
                } else {
                    TLRPC.Chat chat = (TLRPC.Chat) X1;
                    af0Var.g(chat, oc0Var);
                    str = chat.title;
                }
                TextView textView3 = new TextView(getContext());
                jg4.w(textView3, i6, null, 1, 20.0f);
                textView3.setLines(1);
                textView3.setMaxLines(1);
                textView3.setSingleLine(true);
                textView3.setGravity((pf6.a0 ? 5 : 3) | 16);
                textView3.setEllipsize(TextUtils.TruncateAt.END);
                TLRPC.Chat chat2 = this.O2;
                String str5 = chat2 != null ? chat2.title : "";
                if (i != 2) {
                    textView3.setText(pf6.M0(2131743040, null));
                    dn9.r(null, null, 2131743041, new Object[]{str, str5}, textView2);
                } else if (b1()) {
                    textView3.setText(pf6.M0(2131743059, null));
                    dn9.r(null, null, 2131743060, new Object[]{str}, textView2);
                } else {
                    textView3.setText(pf6.M0(2131742983, null));
                    if (ne2.W(this.O2)) {
                        dn9.r(null, null, 2131743102, new Object[]{str, str5}, textView2);
                    } else {
                        dn9.r(null, null, 2131742984, new Object[]{str, str5}, textView2);
                    }
                }
                boolean z3 = pf6.a0;
                frameLayout2.addView(textView3, tye.d(-1, -2.0f, (z3 ? 5 : 3) | 48, z3 ? 21 : 76, 11.0f, z3 ? 76 : 21, 0.0f));
                frameLayout2.addView(textView2, tye.d(-2, -2.0f, (pf6.a0 ? 5 : 3) | 48, 24.0f, 57.0f, 24.0f, 9.0f));
                if (i == 2) {
                    r12 = 0;
                    alertDialog$Builder.j(pf6.M0(2131742949, null), new x54(this, X1, (byte) 5));
                } else {
                    r12 = 0;
                    r12 = 0;
                    if (z2) {
                        alertDialog$Builder.j(pf6.M0(2131743042, null), new nt0((Object) this, X1, j, (byte) 4));
                    }
                }
                alertDialog$Builder.g(pf6.M0(2131752562, r12), r12);
                pdVar.j(xtb.w0(r12, xtb.lh, false));
                pdVar.show();
                if (i != 2 || (textView = (TextView) pdVar.c(-1)) == null) {
                    return;
                }
                vub.X(textView, xtb.mh, r12);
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
                tr5 tr5Var = this.W3;
                if (tr5Var == null || !tr5Var.g()) {
                    TLRPC.User f = ygc.h(k5Var.a).f();
                    tr5 tr5Var2 = new tr5(0, true, true);
                    this.W3 = tr5Var2;
                    tr5Var2.I = true;
                    tr5Var2.S = true;
                    tr5Var2.H = true;
                    tr5Var2.K = true;
                    tr5Var2.T = true;
                    tr5Var2.a = this.X1.N().getLastFragment();
                    tr5 tr5Var3 = this.W3;
                    oc5 oc5Var = new oc5(this, j);
                    this.X3 = oc5Var;
                    tr5Var3.b = oc5Var;
                    TLRPC.UserProfilePhoto userProfilePhoto = f.photo;
                    tr5Var3.n((userProfilePhoto == null || userProfilePhoto.photo_big == null || (userProfilePhoto instanceof TLRPC.TL_userProfilePhotoEmpty)) ? false : true, new r95(this, b2), new h5(b), 0);
                    return;
                }
                return;
            }
            if (i == 10) {
                String str6 = groupCallParticipant.about;
                Context context = getContext();
                int i7 = this.a;
                Pattern pattern = qj.a;
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(context);
                String M0 = j > 0 ? pf6.M0(2131743406, null) : pf6.M0(2131751416, null);
                final pd pdVar2 = alertDialog$Builder2.a;
                pdVar2.S = M0;
                pdVar2.U = pf6.M0(j > 0 ? 2131743034 : 2131751419, null);
                FrameLayout frameLayout3 = new FrameLayout(context);
                frameLayout3.setClipChildren(false);
                if (j < 0) {
                    frameLayout = frameLayout3;
                    long j2 = -j;
                    z = false;
                    if (zg7.s1(i7).N0(j2) == null) {
                        zg7.s1(i7).d3(ConnectionsManager.generateClassGuid(), j2, true);
                        z = false;
                    }
                } else {
                    z = 0;
                    frameLayout = frameLayout3;
                }
                NumberTextView numberTextView = new NumberTextView(context);
                EditText editText2 = new EditText(context);
                int i8 = xtb.Yg;
                vub.X(editText2, i8, null);
                editText2.setHint(j > 0 ? pf6.M0(2131743406, null) : pf6.M0(2131751416, null));
                editText2.setTextSize(1, 16.0f);
                editText2.setBackground(xtb.T(context));
                editText2.setMaxLines(4);
                editText2.setRawInputType(147457);
                editText2.setImeOptions(6);
                int i9 = j > 0 ? 70 : es7.d4;
                di diVar = new di(i9, context, numberTextView);
                InputFilter[] inputFilterArr = new InputFilter[1];
                inputFilterArr[z] = diVar;
                editText2.setFilters(inputFilterArr);
                numberTextView.setCenterAlign(true);
                numberTextView.setTextSize(15);
                numberTextView.setTextColor(xtb.w0(null, xtb.B6, z));
                numberTextView.setImportantForAccessibility(2);
                ViewGroup viewGroup = frameLayout;
                viewGroup.addView(numberTextView, tye.d(20, 20.0f, pf6.a0 ? 3 : 5, 0.0f, 14.0f, 21.0f, 0.0f));
                editText2.setPadding(pf6.a0 ? ol.M(24.0f) : 0, ol.M(8.0f), pf6.a0 ? 0 : ol.M(24.0f), ol.M(8.0f));
                editText2.addTextChangedListener(new ei(i9, numberTextView));
                ol.U3(numberTextView, false, 0.0f, true, false);
                editText2.setText(str6);
                editText2.setSelection(editText2.getText().toString().length());
                alertDialog$Builder2.n(viewGroup);
                final sf sfVar = new sf(j, i7, (Object) editText2, (byte) 0);
                alertDialog$Builder2.j(pf6.M0(2131745661, null), sfVar);
                alertDialog$Builder2.g(pf6.M0(2131752562, null), null);
                pdVar2.O = new df(editText2, true ? 1 : 0);
                viewGroup.addView(editText2, tye.d(-1, -2.0f, 0, 23.0f, 12.0f, 23.0f, 21.0f));
                editText2.requestFocus();
                ol.F3(editText2);
                editText2.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: tf
                    @Override // android.widget.TextView.OnEditorActionListener
                    public final boolean onEditorAction(TextView textView4, int i10, KeyEvent keyEvent) {
                        if (i10 == 6 || (j > 0 && keyEvent.getKeyCode() == 66)) {
                            pd pdVar3 = pdVar2;
                            if (pdVar3.isShowing()) {
                                sfVar.n(pdVar3, 0);
                                return true;
                            }
                        }
                        return false;
                    }
                });
                pdVar2.j(xtb.w0(null, xtb.lh, false));
                pdVar2.show();
                pdVar2.o(xtb.w0(null, i8, false));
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
            Pattern pattern2 = qj.a;
            if (uh3.D(j)) {
                TLRPC.User X12 = zg7.s1(i10).X1(Long.valueOf(j));
                str2 = X12.first_name;
                str3 = X12.last_name;
            } else {
                str2 = zg7.s1(i10).M0(Long.valueOf(-j)).title;
                str3 = null;
            }
            ?? alertDialog$Builder3 = new AlertDialog$Builder(context2);
            if (j > 0) {
                i3 = 2131743053;
                r15 = 0;
            } else {
                r15 = 0;
                i3 = 2131743052;
            }
            String M02 = pf6.M0(i3, r15);
            pd pdVar3 = alertDialog$Builder3.a;
            pdVar3.S = M02;
            LinearLayout j3 = dn9.j(context2, 1);
            EditText editText3 = new EditText(context2);
            int i11 = xtb.Yg;
            vub.X(editText3, i11, r15);
            editText3.setTextSize(1, 16.0f);
            editText3.setMaxLines(1);
            editText3.setLines(1);
            editText3.setSingleLine(true);
            editText3.setGravity(pf6.a0 ? 5 : 3);
            editText3.setInputType(49152);
            editText3.setImeOptions(j > 0 ? 5 : 6);
            if (j > 0) {
                i4 = 2131750646;
                str4 = null;
            } else {
                str4 = null;
                i4 = 2131743051;
            }
            editText3.setHint(pf6.M0(i4, str4));
            editText3.setBackground(xtb.T(context2));
            editText3.setPadding(0, ol.M(8.0f), 0, ol.M(8.0f));
            editText3.requestFocus();
            if (j > 0) {
                editText = new EditText(context2);
                vub.X(editText, i11, null);
                editText.setTextSize(1, 16.0f);
                editText.setMaxLines(1);
                editText.setLines(1);
                editText.setSingleLine(true);
                editText.setGravity(pf6.a0 ? 5 : 3);
                editText.setInputType(49152);
                editText.setImeOptions(6);
                editText.setHint(pf6.M0(2131748775, null));
                editText.setBackground(xtb.T(context2));
                editText.setPadding(0, ol.M(8.0f), 0, ol.M(8.0f));
            } else {
                editText = null;
            }
            ol.F3(editText3);
            j3.addView(editText3, tye.t(-1, -2, 0, 23, 12, 23, 21));
            if (editText != null) {
                j3.addView(editText, tye.t(-1, -2, 0, 23, 12, 23, 21));
            }
            editText3.setText(str2);
            editText3.setSelection(editText3.getText().toString().length());
            if (editText != null) {
                editText.setText(str3);
                editText.setSelection(editText.getText().toString().length());
            }
            alertDialog$Builder3.n(j3);
            EditText editText4 = editText;
            nf nfVar = new nf(editText3, j, i10, editText4);
            alertDialog$Builder3.j(pf6.M0(2131745661, null), nfVar);
            alertDialog$Builder3.g(pf6.M0(2131752562, null), null);
            byte b3 = 0;
            pdVar3.O = new of(editText3, editText4, b3);
            pdVar3.j(xtb.w0(null, xtb.lh, false));
            pdVar3.show();
            pdVar3.o(xtb.w0(null, i11, false));
            pf pfVar = new pf(pdVar3, nfVar, b3);
            if (editText4 != null) {
                editText4.setOnEditorActionListener(pfVar);
            } else {
                editText3.setOnEditorActionListener(pfVar);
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
    public final void n1(boolean z, uf5 uf5Var) {
        boolean z2;
        int i;
        float f;
        final float f2;
        float f3;
        fe5 fe5Var;
        char c;
        float f4;
        float f5;
        ValueAnimator ofFloat;
        fe5 fe5Var2;
        fe5 fe5Var3;
        float paddingLeft = this.b.getPaddingLeft() + ol.M(14.0f);
        float paddingTop = this.b.getPaddingTop() + ol.M(14.0f);
        boolean z3 = this.M4;
        bb5 bb5Var = this.h1;
        mc5 mc5Var = this.F1;
        if (z3) {
            f2 = (mc5Var.getX() + (uf5Var.getX() + uf5Var.getAvatarImageView().getX())) - paddingLeft;
            f = (mc5Var.getY() + (uf5Var.getY() + uf5Var.getAvatarImageView().getY())) - paddingTop;
            f3 = uf5Var.getAvatarImageView().getMeasuredHeight() / mc5Var.getMeasuredWidth();
            i = (int) ((uf5Var.getAvatarImageView().getMeasuredHeight() >> 1) / f3);
        } else {
            if (this.K4 == null) {
                this.A4 = true;
                z2 = true;
            } else {
                if (!z) {
                    if (bb5Var.E0.k(bb5Var.getCurrentItem()) != 0) {
                        z2 = false;
                        this.A4 = z2;
                    }
                }
                z2 = true;
                this.A4 = z2;
            }
            ld5 ld5Var = this.J4;
            za5 za5Var = this.P3;
            if (ld5Var == null || !z2) {
                jd5 jd5Var = this.L4;
                if (jd5Var != null) {
                    fe5 fe5Var4 = this.K4;
                    va5 va5Var = this.a4;
                    if (fe5Var4 == null) {
                        float x = (za5Var.getX() + (va5Var.getX() + (this.L4.getX() + jd5Var.getAvatarImageView().getX()))) - paddingLeft;
                        float y = (za5Var.getY() + (va5Var.getY() + (this.L4.getY() + this.L4.getAvatarImageView().getY()))) - paddingTop;
                        f3 = this.L4.getAvatarImageView().getMeasuredHeight() / mc5Var.getMeasuredWidth();
                        i = (int) ((this.L4.getAvatarImageView().getMeasuredHeight() >> 1) / f3);
                        f = y;
                        f2 = x;
                        if (!this.A4 && (fe5Var = this.K4) != null) {
                            fe5Var.invalidate();
                            za5Var.invalidate();
                            fe5 fe5Var5 = this.K4;
                            fe5Var5.h = false;
                            fe5Var5.j(false);
                            this.K4 = null;
                        }
                    } else if (z2) {
                        f2 = (za5Var.getX() + (va5Var.getX() + jd5Var.getX())) - paddingLeft;
                        f = (za5Var.getY() + (va5Var.getY() + this.L4.getY())) - paddingTop;
                        i = 0;
                    }
                }
                i = 0;
                f = 0.0f;
                f2 = 0.0f;
                f3 = 0.96f;
                if (!this.A4) {
                    fe5Var.invalidate();
                    za5Var.invalidate();
                    fe5 fe5Var52 = this.K4;
                    fe5Var52.h = false;
                    fe5Var52.j(false);
                    this.K4 = null;
                }
            } else {
                float x2 = (mc5Var.getX() + ld5Var.getX()) - paddingLeft;
                f = ((mc5Var.getY() + this.J4.getY()) + ol.M(2.0f)) - paddingTop;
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
        ab5 ab5Var = this.p4;
        if (z) {
            db5 db5Var = this.o4;
            db5Var.setScaleX(f7);
            db5Var.setScaleY(f7);
            db5Var.setTranslationX(f2);
            db5Var.setTranslationY(f6);
            ab5Var.setAlpha(0.0f);
        }
        bb5Var.N(i2, i2);
        if (this.V3) {
            fb5 fb5Var = this.Q3;
            if (z) {
                fb5Var.setAlpha(0.0f);
            }
            op8.s(fb5Var.animate(), z ? 1.0f : 0.0f, 220L);
        }
        op8.s(ab5Var.animate(), z ? 1.0f : 0.0f, 220L);
        if (!z && (fe5Var3 = this.K4) != null) {
            fe5Var3.h = false;
            fe5Var3.j(true);
            if (bb5Var.E0.k(bb5Var.getCurrentItem()) != 0) {
                be5 be5Var = this.K4.a;
                be5Var.F = false;
                c = 0;
                be5Var.G = 0L;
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
                ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: u95
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        ed5 ed5Var = ed5.this;
                        ed5Var.S3 = floatValue;
                        ed5Var.P3.n = floatValue;
                        float f8 = (floatValue * 1.0f) + ((1.0f - floatValue) * f7);
                        db5 db5Var2 = ed5Var.o4;
                        db5Var2.setScaleX(f8);
                        db5Var2.setScaleY(f8);
                        db5Var2.setTranslationX((1.0f - ed5Var.S3) * f2);
                        db5Var2.setTranslationY((1.0f - ed5Var.S3) * f6);
                        if (!ed5Var.V3) {
                            ed5Var.H4.setAlpha((int) (ed5Var.S3 * 100.0f));
                        }
                        fe5 fe5Var6 = ed5Var.K4;
                        if (fe5Var6 != null) {
                            fe5Var6.a.setRoundCorners((1.0f - ed5Var.S3) * ol.M(8.0f));
                        }
                        db5Var2.invalidate();
                        ed5Var.b.invalidate();
                        bb5 bb5Var2 = ed5Var.h1;
                        int i3 = (int) ((1.0f - ed5Var.S3) * i2);
                        bb5Var2.N(i3, i3);
                    }
                });
                this.O4 = es7.f(this.j1.a).p(new int[]{es7.b0, es7.Y1, es7.C}, this.O4, true);
                fe5Var2 = this.J4 != null ? this.K4 : null;
                if (fe5Var2 != null) {
                    fe5Var2.f = true;
                }
                ofFloat.addListener(new cx((Object) this, (Object) fe5Var2, z, (byte) 4));
                if (!this.M4 || this.K4 == null) {
                    ofFloat.setInterpolator(j63.f);
                    ofFloat.setDuration(220L);
                    ofFloat.start();
                } else {
                    ofFloat.setInterpolator(j63.f);
                    ofFloat.setDuration(220L);
                    this.K4.a.setAnimateNextDuration(220L);
                    be5 be5Var2 = this.K4.a;
                    if (be5Var2.F) {
                        be5Var2.H.add(ofFloat);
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
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: u95
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ed5 ed5Var = ed5.this;
                ed5Var.S3 = floatValue;
                ed5Var.P3.n = floatValue;
                float f8 = (floatValue * 1.0f) + ((1.0f - floatValue) * f7);
                db5 db5Var2 = ed5Var.o4;
                db5Var2.setScaleX(f8);
                db5Var2.setScaleY(f8);
                db5Var2.setTranslationX((1.0f - ed5Var.S3) * f2);
                db5Var2.setTranslationY((1.0f - ed5Var.S3) * f6);
                if (!ed5Var.V3) {
                    ed5Var.H4.setAlpha((int) (ed5Var.S3 * 100.0f));
                }
                fe5 fe5Var6 = ed5Var.K4;
                if (fe5Var6 != null) {
                    fe5Var6.a.setRoundCorners((1.0f - ed5Var.S3) * ol.M(8.0f));
                }
                db5Var2.invalidate();
                ed5Var.b.invalidate();
                bb5 bb5Var2 = ed5Var.h1;
                int i3 = (int) ((1.0f - ed5Var.S3) * i2);
                bb5Var2.N(i3, i3);
            }
        });
        this.O4 = es7.f(this.j1.a).p(new int[]{es7.b0, es7.Y1, es7.C}, this.O4, true);
        if (this.J4 != null) {
        }
        if (fe5Var2 != null) {
        }
        ofFloat.addListener(new cx((Object) this, (Object) fe5Var2, z, (byte) 4));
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
        GroupCallMessagesController.getInstance(this.a).sendCallMessage(peer != null ? uh3.n(peer) : ygc.h(this.a).n, tL_textWithEntities, j, h);
    }

    @Override // org.telegram.messenger.voip.VoIPService.StateListener
    public final void onAudioSettingsChanged() {
        F1(true);
        if (VoIPService.getSharedInstance() == null || VoIPService.getSharedInstance().isMicMute()) {
            r1(0.0f);
        }
        mc5 mc5Var = this.F1;
        if (mc5Var.getVisibility() == 0) {
            ol.W3(mc5Var);
        }
        va5 va5Var = this.a4;
        if (va5Var.getVisibility() == 0) {
            ol.W3(va5Var);
        }
        ArrayList arrayList = this.O3;
        arrayList.clear();
        arrayList.addAll(this.N3);
        for (int i = 0; i < arrayList.size(); i++) {
            ((fe5) arrayList.get(i)).j(true);
        }
    }

    @Override // ky0, android.app.Dialog
    public final void onBackPressed() {
        vb5 vb5Var = this.p2;
        if (vb5Var != null) {
            vb5Var.a(false, false);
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
            ((fe5) arrayList.get(i)).j(true);
        }
        vb5 vb5Var = this.p2;
        if (vb5Var == null || VoIPService.getSharedInstance() == null) {
            return;
        }
        vb5Var.h.d.setMirror(VoIPService.getSharedInstance().isFrontFaceCamera());
    }

    @Override // ky0, android.app.Dialog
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
        za5 za5Var = this.P3;
        float max = Math.max(f, za5Var == null ? 0.0f : za5Var.c);
        int i = xtb.ah;
        int w0 = xtb.w0(null, i, false);
        int i2 = xtb.Xg;
        int S0 = ol.S0(f, 1.0f, w0, xtb.w0(null, i2, false));
        this.K3 = S0;
        this.C1.setBackgroundColor(S0);
        this.X2.I(-14472653);
        this.U1.setColorFilter(new PorterDuffColorFilter(this.K3, PorterDuff.Mode.MULTIPLY));
        this.F0 = ol.S0(max, 1.0f, xtb.w0(null, i, false), xtb.w0(null, i2, false));
        int S02 = ol.S0(f, 1.0f, xtb.w0(null, xtb.bh, false), xtb.w0(null, xtb.kh, false));
        sc5 sc5Var = this.e2;
        if (sc5Var != null) {
            sc5Var.j = S02;
            tb tbVar = sc5Var.g;
            if (tbVar != null) {
                tbVar.invalidate();
            }
        }
        this.s2.setColor(S02);
        this.t1.setColor(S02);
        this.u1.invalidate();
        mc5 mc5Var = this.F1;
        mc5Var.setGlowColor(S02);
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
        int S03 = ol.S0(f, 1.0f, xtb.w0(null, xtb.uh, false), xtb.w0(null, xtb.vh, false));
        this.p1.a(S03, S03);
        int S04 = ol.S0(f, 1.0f, xtb.w0(null, xtb.ch, false), xtb.w0(null, xtb.fh, false));
        int S05 = ol.S0(f, 1.0f, xtb.w0(null, xtb.dh, false), xtb.w0(null, xtb.ih, false));
        int v0 = xtb.v0(xtb.Fi, this.H0);
        int childCount = mc5Var.getChildCount();
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt = mc5Var.getChildAt(i4);
            if (childAt instanceof of5) {
                of5 of5Var = (of5) childAt;
                if (b1()) {
                    of5Var.a(v0, v0);
                } else {
                    of5Var.a(S05, S04);
                }
            } else {
                boolean z = childAt instanceof uf5;
                xb5 xb5Var = this.D1;
                if (z) {
                    ((uf5) childAt).f(xb5Var.getTag() != null ? xtb.ih : xtb.dh, S05);
                } else if (childAt instanceof md5) {
                    ((md5) childAt).a(xb5Var.getTag() != null ? xtb.ih : xtb.dh, S05);
                }
            }
        }
        this.b.invalidate();
        mc5Var.invalidate();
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
        uq3 uq3Var = Utilities.d;
        Objects.requireNonNull(uq3Var);
        byte b = 0;
        connectionsManager.sendRequestTyped(togglegroupcallsettings, new fg2(uq3Var, b), new aa5(this, b));
    }

    public final void r1(float f) {
        mc5 mc5Var;
        TLRPC.GroupCallParticipant groupCallParticipant;
        pd9 L;
        if (VoIPService.getSharedInstance() == null || VoIPService.getSharedInstance().isMicMute()) {
            f = 0.0f;
        }
        float min = (float) (Math.min(8500.0d, 4000.0f * f) / 8500.0d);
        this.F2 = min;
        this.G2 = (min - this.E2) / 265.0f;
        le2 le2Var = this.P2;
        if (le2Var == null || (mc5Var = this.F1) == null || (groupCallParticipant = (TLRPC.GroupCallParticipant) le2Var.d.f(t87.B1(this.q2))) == null) {
            return;
        }
        za5 za5Var = this.P3;
        if (za5Var.b) {
            int i = 0;
            while (true) {
                va5 va5Var = this.a4;
                if (i >= va5Var.getChildCount()) {
                    break;
                }
                jd5 jd5Var = (jd5) va5Var.getChildAt(i);
                if (t87.B1(jd5Var.getParticipant().peer) == t87.B1(groupCallParticipant.peer)) {
                    jd5Var.setAmplitude(f * 15.0f);
                }
                i++;
            }
        } else {
            int indexOf = (this.h2 ? this.t2 : this.P2.g).indexOf(groupCallParticipant);
            if (indexOf >= 0 && (L = mc5Var.L(indexOf + this.E1.d)) != null) {
                View view = L.a;
                if (view instanceof uf5) {
                    ((uf5) view).setAmplitude(f * 15.0f);
                    if (view == this.I4 && !this.Z3) {
                        this.b.invalidate();
                    }
                }
            }
        }
        za5Var.i(groupCallParticipant, f * 15.0f);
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

    @Override // ky0, android.app.Dialog
    public final void show() {
        super.show();
        B1();
    }

    public final void t1(float f) {
        int i;
        this.o2 = f;
        this.F1.setTopGlowOffset((int) (f - ((FrameLayout.LayoutParams) r0.getLayoutParams()).topMargin));
        float M = f - ol.M(74.0f);
        float f2 = this.r0 + M;
        float currentActionBarHeight = a.getCurrentActionBarHeight() << 1;
        za5 za5Var = this.P3;
        ta5 ta5Var = this.U2;
        qa5 qa5Var = this.T2;
        if (f2 < currentActionBarHeight) {
            float min = Math.min(1.0f, (((a.getCurrentActionBarHeight() << 1) - M) - this.r0) / (a.getCurrentActionBarHeight() + ((r0 - this.r0) - ol.M(14.0f))));
            i = (int) (ol.M(ol.P1() ? 17.0f : 13.0f) * min);
            if (Math.abs(Math.min(1.0f, min) - this.J3) > 1.0E-4f) {
                p1(Math.min(1.0f, min));
            }
            float v = cq1.v(min, 0.1f, 1.2f, 1.0f);
            qa5Var.setScaleX(Math.max(0.9f, v));
            qa5Var.setScaleY(Math.max(0.9f, v));
            float f3 = 1.0f - (min * 1.2f);
            qa5Var.setAlpha((1.0f - za5Var.c) * Math.max(0.0f, f3));
            ta5Var.setScaleX(Math.max(0.9f, v));
            ta5Var.setScaleY(Math.max(0.9f, v));
            ta5Var.setAlpha((1.0f - za5Var.c) * Math.max(0.0f, f3));
        } else {
            qa5Var.setScaleX(1.0f);
            qa5Var.setScaleY(1.0f);
            qa5Var.setAlpha(1.0f - za5Var.c);
            ta5Var.setScaleX(1.0f);
            ta5Var.setScaleY(1.0f);
            ta5Var.setAlpha(1.0f - za5Var.c);
            if (this.J3 > 1.0E-4f) {
                p1(0.0f);
            }
            i = 0;
        }
        J0();
        float f4 = i;
        this.q3.setTranslationY(Math.max(ol.M(4.0f), (f - ol.M(53.0f)) - f4));
        this.W2.setTranslationY(Math.max(ol.M(4.0f), (f - ol.M(44.0f)) - f4));
        sb5 sb5Var = this.G1;
        if (sb5Var != null) {
            sb5Var.setTranslationY(Math.max(ol.M(4.0f), (f - ol.M(44.0f)) - f4));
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
        uf5 uf5Var;
        cd5 cd5Var;
        Integer num;
        Integer num2;
        ViewGroup viewGroup;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout;
        Integer num3;
        boolean z;
        int i;
        TLRPC.GroupCall groupCall;
        long j;
        dr5 m;
        dr5 m2;
        boolean z2;
        oc5 oc5Var;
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
            hc5 hc5Var = this.Q4;
            if (hc5Var != null) {
                hc5Var.dismiss();
                this.Q4 = null;
                return false;
            }
            M0();
            if (view instanceof ld5) {
                ld5 ld5Var = (ld5) view;
                if (ld5Var.getParticipant() != this.P2.z) {
                    uf5Var = new uf5(ld5Var.getContext());
                    uf5Var.e(this.j1, ld5Var.getParticipant().a, this.P2, t87.B1(this.q2), null, false);
                    bm bmVar = uf5Var.s;
                    if (bmVar != null) {
                        bmVar.f();
                    }
                    this.M4 = false;
                    this.J4 = ld5Var;
                    this.K4 = ld5Var.getRenderer();
                    if (!r5 && !q5) {
                        this.b.addView(uf5Var, tye.d(-1, -2.0f, 0, 14.0f, 0.0f, 14.0f, 0.0f));
                    }
                    if (uf5Var != null) {
                        boolean z4 = (q5 || r5 || ol.E) ? false : true;
                        TLRPC.GroupCallParticipant participant = uf5Var.getParticipant();
                        if (participant != null) {
                            Rect rect = new Rect();
                            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(getContext(), null);
                            actionBarPopupWindow$ActionBarPopupWindowLayout2.setBackgroundDrawable(null);
                            actionBarPopupWindow$ActionBarPopupWindowLayout2.setPadding(0, 0, 0, 0);
                            actionBarPopupWindow$ActionBarPopupWindowLayout2.setOnTouchListener(new qq1(this, rect));
                            actionBarPopupWindow$ActionBarPopupWindowLayout2.setDispatchKeyEventListener(new s95(this, b));
                            LinearLayout linearLayout = new LinearLayout(getContext());
                            LinearLayout linearLayout2 = !participant.muted_by_you ? new LinearLayout(getContext()) : null;
                            this.q4 = linearLayout;
                            gc5 gc5Var = new gc5(getContext(), linearLayout, linearLayout2);
                            gc5Var.setMinimumWidth(ol.M(240.0f));
                            gc5Var.setOrientation(1);
                            boolean z5 = z4;
                            int S0 = ol.S0(this.J3, 1.0f, xtb.w0(null, xtb.bh, false), xtb.w0(null, xtb.kh, false));
                            if (linearLayout2 == null || uf5Var.c() || participant.muted_by_you || (participant.muted && !participant.can_self_unmute)) {
                                cd5Var = null;
                            } else {
                                Drawable mutate = getContext().getResources().getDrawable(R.drawable.popup_fixed_alert).mutate();
                                mutate.setColorFilter(new PorterDuffColorFilter(S0, PorterDuff.Mode.MULTIPLY));
                                linearLayout2.setBackgroundDrawable(mutate);
                                gc5Var.addView(linearLayout2, tye.k(0.0f, 0.0f, 0.0f, 0.0f, -2, -2));
                                cd5Var = new cd5(this, getContext(), participant);
                                linearLayout2.addView(cd5Var, -1, 48);
                            }
                            linearLayout.setMinimumWidth(ol.M(240.0f));
                            linearLayout.setOrientation(1);
                            Drawable mutate2 = getContext().getResources().getDrawable(R.drawable.popup_fixed_alert).mutate();
                            mutate2.setColorFilter(new PorterDuffColorFilter(S0, PorterDuff.Mode.MULTIPLY));
                            linearLayout.setBackgroundDrawable(mutate2);
                            gc5Var.addView(linearLayout, tye.k(0.0f, cd5Var != null ? -8.0f : 0.0f, 0.0f, 0.0f, -2, -2));
                            fd fdVar = new fd(getContext(), gc5Var);
                            fdVar.setClipToPadding(false);
                            actionBarPopupWindow$ActionBarPopupWindowLayout2.addView(fdVar, tye.c(-2.0f, -2));
                            long B1 = t87.B1(participant.peer);
                            cd5 cd5Var2 = cd5Var;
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
                                zg7 s1 = zg7.s1(k5Var.a);
                                actionBarPopupWindow$ActionBarPopupWindowLayout = actionBarPopupWindow$ActionBarPopupWindowLayout2;
                                num = 6;
                                num2 = 8;
                                long j2 = participant.peer.user_id;
                                num3 = valueOf2;
                                viewGroup = linearLayout;
                                am6 am6Var = (am6) s1.q1.f(U0());
                                TLRPC.ChannelParticipant channelParticipant = am6Var == null ? null : (TLRPC.ChannelParticipant) am6Var.f(j2);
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
                                TLRPC.ChatFull N0 = zg7.s1(k5Var.a).N0(U0());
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
                            if (uf5Var.c()) {
                                if (b1() && uf5Var.L) {
                                    str = null;
                                    z00.s(null, 2131743032, arrayList, R.drawable.msg_handdown, arrayList2);
                                    arrayList3.add(7);
                                } else {
                                    str = null;
                                }
                                arrayList.add(pf6.M0(uf5Var.b.getImageReceiver().E() ? 2131743143 : 2131742880, str));
                                arrayList2.add(Integer.valueOf(R.drawable.msg_addphoto));
                                arrayList3.add(9);
                                String str4 = participant.about;
                                if (B1 > 0) {
                                    if (TextUtils.isEmpty(str4)) {
                                        i4 = 2131743145;
                                        str3 = null;
                                    } else {
                                        str3 = null;
                                        i4 = 2131743055;
                                    }
                                    arrayList.add(pf6.M0(i4, str3));
                                } else {
                                    arrayList.add(pf6.M0(TextUtils.isEmpty(str4) ? 2131743144 : 2131743054, null));
                                }
                                arrayList2.add(Integer.valueOf(TextUtils.isEmpty(participant.about) ? R.drawable.msg_addbio : R.drawable.msg_info));
                                arrayList3.add(10);
                                if (B1 > 0) {
                                    i3 = 2131743053;
                                    str2 = null;
                                } else {
                                    str2 = null;
                                    i3 = 2131743052;
                                }
                                arrayList.add(pf6.M0(i3, str2));
                                arrayList2.add(Integer.valueOf(R.drawable.msg_edit));
                                arrayList3.add(11);
                            } else if (B0()) {
                                if (!b1() && z && participant.muted) {
                                    if (b1() && participant.muted_by_you) {
                                        z00.t(null, 2131742956, arrayList, arrayList2, valueOf3);
                                        arrayList3.add(4);
                                    }
                                } else if (!participant.muted || participant.can_self_unmute) {
                                    z00.t(null, 2131742997, arrayList, arrayList2, num3);
                                    arrayList3.add(0);
                                } else {
                                    arrayList.add(pf6.M0(2131743038, null));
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
                                        z00.s(null, 2131742991, arrayList, R.drawable.msg_channel, arrayList2);
                                        arrayList3.add(num2);
                                        if (b1()) {
                                            i = z ? 2 : 2;
                                        } else {
                                            le2 le2Var = this.P2;
                                            if (le2Var != null && (groupCall = le2Var.b) != null && groupCall.creator) {
                                                z00.s(null, 2131742949, arrayList, R.drawable.msg_block2, arrayList2);
                                                arrayList3.add(Integer.valueOf(i));
                                            }
                                        }
                                    }
                                }
                                z00.s(null, 2131742989, arrayList, R.drawable.msg_openprofile, arrayList2);
                                arrayList3.add(num);
                                if (b1()) {
                                }
                            } else {
                                Integer num4 = num;
                                Integer num5 = num2;
                                if (participant.muted_by_you) {
                                    z00.t(null, 2131742956, arrayList, arrayList2, valueOf3);
                                    arrayList3.add(4);
                                } else {
                                    z00.t(null, 2131742996, arrayList, arrayList2, num3);
                                    arrayList3.add(5);
                                }
                                TLRPC.Peer peer2 = participant.peer;
                                if (peer2 != null) {
                                    long j4 = peer2.channel_id;
                                    if (j4 != 0 && !ne2.m0(this.a, j4)) {
                                        z00.t(null, 2131742991, arrayList, arrayList2, valueOf);
                                        arrayList3.add(num5);
                                    }
                                }
                                z00.t(null, 2131742990, arrayList, arrayList2, valueOf);
                                arrayList3.add(num4);
                            }
                            int size2 = arrayList.size();
                            int i7 = 0;
                            while (i7 < size2) {
                                a8 a8Var = new a8(getContext(), i7 == 0, i7 == size2 + (-1));
                                if (((Integer) arrayList3.get(i7)).intValue() != 2) {
                                    int i8 = xtb.Yg;
                                    z3 = false;
                                    r52 = 0;
                                    a8Var.d(xtb.w0(null, i8, false), xtb.w0(null, i8, false));
                                } else {
                                    z3 = false;
                                    r52 = 0;
                                    int i9 = xtb.mh;
                                    a8Var.d(xtb.w0(null, i9, false), xtb.w0(null, i9, false));
                                }
                                a8Var.setSelectorColor(xtb.w0(r52, xtb.Vg, z3));
                                a8Var.j((CharSequence) arrayList.get(i7), ((Integer) arrayList2.get(i7)).intValue(), r52);
                                viewGroup.addView(a8Var);
                                a8Var.setTag(arrayList3.get(i7));
                                TLRPC.GroupCallParticipant groupCallParticipant = participant;
                                ArrayList arrayList4 = arrayList3;
                                a8Var.setOnClickListener(new qf((Object) this, i7, (Object) arrayList4, (Object) groupCallParticipant, (byte) 4));
                                i7++;
                                arrayList3 = arrayList4;
                                participant = groupCallParticipant;
                            }
                            fdVar.addView(gc5Var, tye.x(-2, -2, 51));
                            mc5 mc5Var = this.F1;
                            mc5Var.G0();
                            this.N1.X = false;
                            this.I4 = uf5Var;
                            uf5Var.setAboutVisible(true);
                            this.b.invalidate();
                            mc5Var.invalidate();
                            AnimatorSet animatorSet = this.P4;
                            if (animatorSet != null) {
                                animatorSet.cancel();
                            }
                            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout3 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                            this.T3 = actionBarPopupWindow$ActionBarPopupWindowLayout3;
                            if (B1 > 0) {
                                int i10 = k5Var.a;
                                int i11 = k5Var.a;
                                TLRPC.User X1 = zg7.s1(i10).X1(Long.valueOf(B1));
                                m = dr5.m(i11, 0, X1);
                                m2 = dr5.m(i11, 1, X1);
                                j = B1;
                                if (zg7.s1(this.a).Y1(j) == null) {
                                    zg7.s1(this.a).n3(0, X1, false);
                                }
                            } else {
                                j = B1;
                                int i12 = k5Var.a;
                                int i13 = k5Var.a;
                                TLRPC.Chat M0 = zg7.s1(i12).M0(Long.valueOf(-j));
                                m = dr5.m(i13, 0, M0);
                                m2 = dr5.m(i13, 1, M0);
                            }
                            fe5 fe5Var = this.K4;
                            boolean z7 = fe5Var != null && fe5Var.w;
                            if (m != null || z7) {
                                if (z5) {
                                    af0 avatarImageView = this.I4.getAvatarImageView();
                                    bb5 bb5Var = this.h1;
                                    bb5Var.setParentAvatarImage(avatarImageView);
                                    bb5Var.setHasActiveVideo(z7);
                                    bb5Var.M(j, true);
                                    bb5Var.setCreateThumbFromParent(true);
                                    bb5Var.H(null, m, m2, true);
                                    fe5 fe5Var2 = this.K4;
                                    if (fe5Var2 != null) {
                                        fe5Var2.h = true;
                                        fe5Var2.j(true);
                                    }
                                    if (t87.B1(this.q2) == j && this.W3 != null && (oc5Var = this.X3) != null && (fileLocation = oc5Var.c) != null) {
                                        bb5Var.A(oc5Var.d, dr5.e(fileLocation));
                                    }
                                }
                                z2 = z5;
                            } else {
                                z2 = false;
                            }
                            if (z2) {
                                boolean z8 = true;
                                this.U3 = true;
                                actionBarPopupWindow$ActionBarPopupWindowLayout3.measure(View.MeasureSpec.makeMeasureSpec(ol.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(ol.M(1000.0f), TLObject.FLAG_31));
                                this.b.addView(this.T3, tye.c(-2.0f, -2));
                                this.V3 = true;
                                fb5 fb5Var = this.Q3;
                                if (fb5Var == null) {
                                    i2 = 0;
                                } else {
                                    int measuredWidth = (int) ((this.b.getMeasuredWidth() - (this.s0 << 1)) / 6.0f);
                                    int measuredHeight2 = (int) ((this.b.getMeasuredHeight() - ol.m) / 6.0f);
                                    Bitmap createBitmap = Bitmap.createBitmap(measuredWidth, measuredHeight2, Bitmap.Config.ARGB_8888);
                                    Canvas canvas = new Canvas(createBitmap);
                                    canvas.scale(0.16666667f, 0.16666667f);
                                    canvas.save();
                                    canvas.translate(0.0f, -ol.m);
                                    this.X1.N().getView().draw(canvas);
                                    canvas.drawColor(lo2.o(-16777216, 76));
                                    canvas.restore();
                                    canvas.save();
                                    canvas.translate(this.b.getX(), -ol.m);
                                    this.r4 = true;
                                    this.b.draw(canvas);
                                    i2 = 0;
                                    this.r4 = false;
                                    Utilities.stackBlurBitmap(createBitmap, Math.max(7, Math.max(measuredWidth, measuredHeight2) / es7.J2));
                                    fb5Var.setBackground(new BitmapDrawable(createBitmap));
                                    fb5Var.setAlpha(0.0f);
                                    fb5Var.setVisibility(0);
                                    fb5Var.bringToFront();
                                    z8 = true;
                                }
                                this.N4 = z8;
                                this.o4.setVisibility(i2);
                                if (cd5Var2 != null) {
                                    cd5Var2.invalidate();
                                }
                                n1(z8, uf5Var);
                                jd5 jd5Var = this.L4;
                                if (jd5Var != null) {
                                    jd5Var.getAvatarImageView().setAlpha(0.0f);
                                }
                                return z8;
                            }
                            this.U3 = false;
                            hc5 hc5Var2 = new hc5(this, actionBarPopupWindow$ActionBarPopupWindowLayout3);
                            this.Q4 = hc5Var2;
                            hc5Var2.e = true;
                            hc5Var2.c = (short) 220;
                            hc5Var2.setOutsideTouchable(true);
                            this.Q4.setClippingEnabled(true);
                            this.Q4.setAnimationStyle(R.style.PopupContextAnimation);
                            this.Q4.setFocusable(true);
                            actionBarPopupWindow$ActionBarPopupWindowLayout3.measure(View.MeasureSpec.makeMeasureSpec(ol.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(ol.M(1000.0f), TLObject.FLAG_31));
                            this.Q4.setInputMethodMode(2);
                            this.Q4.setSoftInputMode(0);
                            this.Q4.getContentView().setFocusableInTouchMode(true);
                            jd5 jd5Var2 = this.L4;
                            if (jd5Var2 != null) {
                                boolean z9 = q5;
                                za5 za5Var = this.P3;
                                va5 va5Var = this.a4;
                                if (z9) {
                                    x = ol.M(32.0f) + (((int) (za5Var.getX() + (va5Var.getX() + jd5Var2.getX()))) - actionBarPopupWindow$ActionBarPopupWindowLayout3.getMeasuredWidth());
                                    y = ((int) (za5Var.getY() + (va5Var.getY() + this.L4.getY()))) - ol.M(6.0f);
                                } else {
                                    int x2 = ((int) (za5Var.getX() + (va5Var.getX() + jd5Var2.getX()))) - ol.M(14.0f);
                                    y = (int) ((za5Var.getY() + (va5Var.getY() + this.L4.getY())) - actionBarPopupWindow$ActionBarPopupWindowLayout3.getMeasuredHeight());
                                    x = x2;
                                }
                            } else {
                                x = (int) (((mc5Var.getX() + mc5Var.getMeasuredWidth()) + ol.M(8.0f)) - actionBarPopupWindow$ActionBarPopupWindowLayout3.getMeasuredWidth());
                                if (this.M4) {
                                    y2 = uf5Var.getY() + mc5Var.getY();
                                    measuredHeight = uf5Var.getClipHeight();
                                } else if (this.J4 != null) {
                                    y2 = this.J4.getY() + mc5Var.getY();
                                    measuredHeight = this.J4.getMeasuredHeight();
                                } else {
                                    y = (int) mc5Var.getY();
                                }
                                y = (int) (y2 + measuredHeight);
                            }
                            this.Q4.showAtLocation(mc5Var, 51, x, y);
                            this.P4 = new AnimatorSet();
                            ArrayList arrayList5 = new ArrayList();
                            arrayList5.add(ObjectAnimator.ofInt(this.H4, fo.b, 0, 100));
                            this.P4.playTogether(arrayList5);
                            this.P4.setDuration(150L);
                            this.P4.start();
                            return true;
                        }
                    }
                }
            } else {
                if (view instanceof jd5) {
                    jd5 jd5Var3 = (jd5) view;
                    if (jd5Var3.getParticipant() != this.P2.z.a) {
                        uf5Var = new uf5(jd5Var3.getContext());
                        uf5Var.e(this.j1, jd5Var3.getParticipant(), this.P2, t87.B1(this.q2), null, false);
                        bm bmVar2 = uf5Var.s;
                        if (bmVar2 != null) {
                            bmVar2.f();
                        }
                        this.M4 = false;
                        this.L4 = jd5Var3;
                        fe5 renderer = jd5Var3.getRenderer();
                        this.K4 = renderer;
                        if (renderer != null && renderer.b) {
                            this.K4 = null;
                        }
                        this.b.addView(uf5Var, tye.d(-1, -2.0f, 0, 14.0f, 0.0f, 14.0f, 0.0f));
                    }
                } else {
                    uf5Var = (uf5) view;
                    this.M4 = true;
                }
                if (uf5Var != null) {
                }
            }
        }
        return false;
    }

    public final void w1(View view) {
        if (this.b2 == null) {
            gk5 gk5Var = new gk5(8, null, getContext(), true);
            this.b2 = gk5Var;
            gk5Var.setAlpha(0.0f);
            this.b2.setVisibility(4);
            this.b2.setShowingDuration(3000L);
            this.b.addView(this.b2, tye.d(-2, -2.0f, 51, 19.0f, 0.0f, 19.0f, 0.0f));
            boolean W = ne2.W(this.O2);
            gk5 gk5Var2 = this.b2;
            if (W) {
                gk5Var2.setText(pf6.M0(2131743103, null));
            } else {
                gk5Var2.setText(pf6.M0(2131742985, null));
            }
            this.b2.b();
        }
        this.b2.setExtraTranslationY(-ol.m);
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
        uq3 uq3Var = Utilities.d;
        Objects.requireNonNull(uq3Var);
        connectionsManager.sendRequestTyped(togglegroupcallsettings, new fg2(uq3Var, (byte) 0), new aa5(this, (byte) 1));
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
        mc5 mc5Var;
        zc5 zc5Var;
        za5 za5Var;
        mc5 mc5Var2;
        boolean z2;
        int i;
        ArrayList arrayList;
        int i2;
        int size;
        int i3;
        ArrayList arrayList2;
        int i4;
        int i5;
        mc5 mc5Var3;
        za5 za5Var2;
        boolean z3;
        va5 va5Var;
        ?? r0;
        ?? r8;
        le2 le2Var;
        boolean z4;
        me2 me2Var;
        me2 me2Var2;
        pd9 H;
        co4 co4Var;
        ed5 ed5Var = this;
        zc5 zc5Var2 = ed5Var.E1;
        za5 za5Var3 = ed5Var.P3;
        if (za5Var3 == null || (mc5Var = ed5Var.F1) == null || ed5Var.P2 == null || ed5Var.h2) {
            return;
        }
        if (za5Var3.b) {
            za5Var3.setVisibleParticipant(true);
        }
        long B1 = t87.B1(ed5Var.P2.J);
        if (B1 != t87.B1(ed5Var.q2) && ed5Var.P2.d.f(B1) != null) {
            ed5Var.q2 = ed5Var.P2.J;
        }
        int childCount = mc5Var.getChildCount();
        int i6 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        View view = null;
        int i7 = 0;
        for (int i8 = 0; i8 < childCount; i8++) {
            View childAt = mc5Var.getChildAt(i8);
            pd9 H2 = mc5Var.H(childAt);
            if (H2 != null && H2.b() != -1 && H2.c() != -1 && (view == null || childAt.getTop() < i6)) {
                i7 = H2.c();
                i6 = childAt.getTop();
                view = childAt;
            }
        }
        ArrayList arrayList3 = ed5Var.f2;
        arrayList3.clear();
        if (!r5) {
            arrayList3.addAll(ed5Var.P2.f);
        } else if (za5Var3.b) {
            arrayList3.addAll(ed5Var.P2.f);
            me2 me2Var3 = za5Var3.e;
            if (me2Var3 != null) {
                arrayList3.remove(me2Var3);
            }
        }
        if (mc5Var.getItemAnimator() != null && !z) {
            mc5Var.setItemAnimator(null);
        } else if (mc5Var.getItemAnimator() == null && z) {
            mc5Var.setItemAnimator(ed5Var.M1);
        }
        try {
            co4Var = new co4((Object) zc5Var2, (byte) 6);
            try {
                try {
                    z2 = true;
                } catch (Exception e) {
                    e = e;
                    zc5Var = zc5Var2;
                    z2 = true;
                }
            } catch (Exception e2) {
                e = e2;
                zc5Var = zc5Var2;
                mc5Var2 = mc5Var;
                z2 = true;
                i = childCount;
                arrayList = arrayList3;
                i2 = i7;
                za5Var = za5Var3;
            }
        } catch (Exception e3) {
            e = e3;
            zc5Var = zc5Var2;
            za5Var = za5Var3;
            mc5Var2 = mc5Var;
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
                        za5Var = za5Var3;
                    } catch (Exception e4) {
                        e = e4;
                        za5Var = za5Var3;
                    }
                    try {
                        mc5Var2 = mc5Var;
                        try {
                            try {
                                try {
                                    try {
                                        arrayList = arrayList3;
                                        i2 = i9;
                                        i = childCount;
                                        ed5Var = this;
                                        zc5Var = zc5Var2;
                                        try {
                                            ed5Var.s1(zc5Var2.L, zc5Var2.x, zc5Var2.d, zc5Var2.e, zc5Var2.f, zc5Var2.h, zc5Var2.n, zc5Var2.r, zc5Var2.s, zc5Var2.w, zc5Var2.H, zc5Var2.I, zc5Var2.J, zc5Var2.K, zc5Var2.y, zc5Var2.E);
                                            zc5Var.E();
                                            z2 = true;
                                        } catch (Exception e5) {
                                            e = e5;
                                            z2 = true;
                                        }
                                    } catch (Exception e6) {
                                        e = e6;
                                        ed5Var = this;
                                        arrayList = arrayList3;
                                        i2 = i9;
                                        z2 = true;
                                        i = childCount;
                                        zc5Var = zc5Var2;
                                        ve4.g(e, z2);
                                        zc5Var.f();
                                        ArrayList arrayList4 = ed5Var.P2.e;
                                        size = arrayList4.size();
                                        while (i3 < size) {
                                        }
                                        if (view != null) {
                                        }
                                        ArrayList arrayList5 = ed5Var.t2;
                                        arrayList5.clear();
                                        arrayList5.addAll(ed5Var.P2.g);
                                        ArrayList arrayList6 = ed5Var.u2;
                                        arrayList6.clear();
                                        arrayList2 = arrayList;
                                        arrayList6.addAll(arrayList2);
                                        ArrayList arrayList7 = ed5Var.v2;
                                        arrayList7.clear();
                                        arrayList7.addAll(ed5Var.P2.j);
                                        ArrayList arrayList8 = ed5Var.w2;
                                        arrayList8.clear();
                                        arrayList8.addAll(ed5Var.P2.m);
                                        ArrayList arrayList9 = ed5Var.x2;
                                        arrayList9.clear();
                                        arrayList9.addAll(ed5Var.P2.l);
                                        zc5 zc5Var3 = zc5Var;
                                        ed5Var.y2 = zc5Var3.G;
                                        i4 = i;
                                        i5 = 0;
                                        while (true) {
                                            mc5Var3 = mc5Var2;
                                            if (i5 < i4) {
                                            }
                                            i5++;
                                            mc5Var2 = mc5Var3;
                                        }
                                        boolean c = za5Var.c();
                                        za5Var2 = za5Var;
                                        if (za5Var2.b) {
                                            if (!arrayList2.isEmpty()) {
                                            }
                                            kd5 kd5Var = ed5Var.d4;
                                            va5Var = ed5Var.a4;
                                            kd5Var.G(va5Var, z2);
                                            if (va5Var.getVisibility() == 0) {
                                            }
                                            if (r5) {
                                            }
                                            if (mc5Var3.getVisibility() == 0) {
                                            }
                                            r0 = ed5Var.O3;
                                            r0.clear();
                                            r0.addAll(ed5Var.N3);
                                            while (r8 < r0.size()) {
                                            }
                                            le2Var = ed5Var.P2;
                                            if (le2Var != null) {
                                            }
                                            le2 le2Var2 = ed5Var.P2;
                                            if (le2Var2 != null) {
                                            }
                                            ed5Var.n5.a(z4, z);
                                            if (z4 == ed5Var.u4) {
                                            }
                                        }
                                        z3 = false;
                                        kd5 kd5Var2 = ed5Var.d4;
                                        va5Var = ed5Var.a4;
                                        kd5Var2.G(va5Var, z2);
                                        if (va5Var.getVisibility() == 0) {
                                        }
                                        if (r5) {
                                        }
                                        if (mc5Var3.getVisibility() == 0) {
                                        }
                                        r0 = ed5Var.O3;
                                        r0.clear();
                                        r0.addAll(ed5Var.N3);
                                        while (r8 < r0.size()) {
                                        }
                                        le2Var = ed5Var.P2;
                                        if (le2Var != null) {
                                        }
                                        le2 le2Var22 = ed5Var.P2;
                                        if (le2Var22 != null) {
                                        }
                                        ed5Var.n5.a(z4, z);
                                        if (z4 == ed5Var.u4) {
                                        }
                                    }
                                    try {
                                        b38.a(ed5Var.h5, true).b(co4Var);
                                    } catch (Exception e7) {
                                        e = e7;
                                        ve4.g(e, z2);
                                        zc5Var.f();
                                        ArrayList arrayList42 = ed5Var.P2.e;
                                        size = arrayList42.size();
                                        while (i3 < size) {
                                        }
                                        if (view != null) {
                                        }
                                        ArrayList arrayList52 = ed5Var.t2;
                                        arrayList52.clear();
                                        arrayList52.addAll(ed5Var.P2.g);
                                        ArrayList arrayList62 = ed5Var.u2;
                                        arrayList62.clear();
                                        arrayList2 = arrayList;
                                        arrayList62.addAll(arrayList2);
                                        ArrayList arrayList72 = ed5Var.v2;
                                        arrayList72.clear();
                                        arrayList72.addAll(ed5Var.P2.j);
                                        ArrayList arrayList82 = ed5Var.w2;
                                        arrayList82.clear();
                                        arrayList82.addAll(ed5Var.P2.m);
                                        ArrayList arrayList92 = ed5Var.x2;
                                        arrayList92.clear();
                                        arrayList92.addAll(ed5Var.P2.l);
                                        zc5 zc5Var32 = zc5Var;
                                        ed5Var.y2 = zc5Var32.G;
                                        i4 = i;
                                        i5 = 0;
                                        while (true) {
                                            mc5Var3 = mc5Var2;
                                            if (i5 < i4) {
                                            }
                                            i5++;
                                            mc5Var2 = mc5Var3;
                                        }
                                        boolean c2 = za5Var.c();
                                        za5Var2 = za5Var;
                                        if (za5Var2.b) {
                                        }
                                        z3 = false;
                                        kd5 kd5Var22 = ed5Var.d4;
                                        va5Var = ed5Var.a4;
                                        kd5Var22.G(va5Var, z2);
                                        if (va5Var.getVisibility() == 0) {
                                        }
                                        if (r5) {
                                        }
                                        if (mc5Var3.getVisibility() == 0) {
                                        }
                                        r0 = ed5Var.O3;
                                        r0.clear();
                                        r0.addAll(ed5Var.N3);
                                        while (r8 < r0.size()) {
                                        }
                                        le2Var = ed5Var.P2;
                                        if (le2Var != null) {
                                        }
                                        le2 le2Var222 = ed5Var.P2;
                                        if (le2Var222 != null) {
                                        }
                                        ed5Var.n5.a(z4, z);
                                        if (z4 == ed5Var.u4) {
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
                            zc5Var = zc5Var2;
                            ve4.g(e, z2);
                            zc5Var.f();
                            ArrayList arrayList422 = ed5Var.P2.e;
                            size = arrayList422.size();
                            while (i3 < size) {
                            }
                            if (view != null) {
                            }
                            ArrayList arrayList522 = ed5Var.t2;
                            arrayList522.clear();
                            arrayList522.addAll(ed5Var.P2.g);
                            ArrayList arrayList622 = ed5Var.u2;
                            arrayList622.clear();
                            arrayList2 = arrayList;
                            arrayList622.addAll(arrayList2);
                            ArrayList arrayList722 = ed5Var.v2;
                            arrayList722.clear();
                            arrayList722.addAll(ed5Var.P2.j);
                            ArrayList arrayList822 = ed5Var.w2;
                            arrayList822.clear();
                            arrayList822.addAll(ed5Var.P2.m);
                            ArrayList arrayList922 = ed5Var.x2;
                            arrayList922.clear();
                            arrayList922.addAll(ed5Var.P2.l);
                            zc5 zc5Var322 = zc5Var;
                            ed5Var.y2 = zc5Var322.G;
                            i4 = i;
                            i5 = 0;
                            while (true) {
                                mc5Var3 = mc5Var2;
                                if (i5 < i4) {
                                }
                                i5++;
                                mc5Var2 = mc5Var3;
                            }
                            boolean c22 = za5Var.c();
                            za5Var2 = za5Var;
                            if (za5Var2.b) {
                            }
                            z3 = false;
                            kd5 kd5Var222 = ed5Var.d4;
                            va5Var = ed5Var.a4;
                            kd5Var222.G(va5Var, z2);
                            if (va5Var.getVisibility() == 0) {
                            }
                            if (r5) {
                            }
                            if (mc5Var3.getVisibility() == 0) {
                            }
                            r0 = ed5Var.O3;
                            r0.clear();
                            r0.addAll(ed5Var.N3);
                            while (r8 < r0.size()) {
                            }
                            le2Var = ed5Var.P2;
                            if (le2Var != null) {
                            }
                            le2 le2Var2222 = ed5Var.P2;
                            if (le2Var2222 != null) {
                            }
                            ed5Var.n5.a(z4, z);
                            if (z4 == ed5Var.u4) {
                            }
                        }
                    } catch (Exception e11) {
                        e = e11;
                        mc5Var2 = mc5Var;
                        i = childCount;
                        arrayList = arrayList3;
                        i2 = i9;
                        zc5Var = zc5Var2;
                        ve4.g(e, z2);
                        zc5Var.f();
                        ArrayList arrayList4222 = ed5Var.P2.e;
                        size = arrayList4222.size();
                        while (i3 < size) {
                        }
                        if (view != null) {
                        }
                        ArrayList arrayList5222 = ed5Var.t2;
                        arrayList5222.clear();
                        arrayList5222.addAll(ed5Var.P2.g);
                        ArrayList arrayList6222 = ed5Var.u2;
                        arrayList6222.clear();
                        arrayList2 = arrayList;
                        arrayList6222.addAll(arrayList2);
                        ArrayList arrayList7222 = ed5Var.v2;
                        arrayList7222.clear();
                        arrayList7222.addAll(ed5Var.P2.j);
                        ArrayList arrayList8222 = ed5Var.w2;
                        arrayList8222.clear();
                        arrayList8222.addAll(ed5Var.P2.m);
                        ArrayList arrayList9222 = ed5Var.x2;
                        arrayList9222.clear();
                        arrayList9222.addAll(ed5Var.P2.l);
                        zc5 zc5Var3222 = zc5Var;
                        ed5Var.y2 = zc5Var3222.G;
                        i4 = i;
                        i5 = 0;
                        while (true) {
                            mc5Var3 = mc5Var2;
                            if (i5 < i4) {
                            }
                            i5++;
                            mc5Var2 = mc5Var3;
                        }
                        boolean c222 = za5Var.c();
                        za5Var2 = za5Var;
                        if (za5Var2.b) {
                        }
                        z3 = false;
                        kd5 kd5Var2222 = ed5Var.d4;
                        va5Var = ed5Var.a4;
                        kd5Var2222.G(va5Var, z2);
                        if (va5Var.getVisibility() == 0) {
                        }
                        if (r5) {
                        }
                        if (mc5Var3.getVisibility() == 0) {
                        }
                        r0 = ed5Var.O3;
                        r0.clear();
                        r0.addAll(ed5Var.N3);
                        while (r8 < r0.size()) {
                        }
                        le2Var = ed5Var.P2;
                        if (le2Var != null) {
                        }
                        le2 le2Var22222 = ed5Var.P2;
                        if (le2Var22222 != null) {
                        }
                        ed5Var.n5.a(z4, z);
                        if (z4 == ed5Var.u4) {
                        }
                    }
                } catch (Exception e12) {
                    e = e12;
                    i2 = i7;
                    za5Var = za5Var3;
                    mc5Var2 = mc5Var;
                    i = childCount;
                    arrayList = arrayList3;
                }
            } catch (Exception e13) {
                e = e13;
                zc5Var = zc5Var2;
                arrayList = arrayList3;
                i2 = i7;
                za5Var = za5Var3;
                mc5Var2 = mc5Var;
                i = childCount;
            }
        } catch (Exception e14) {
            e = e14;
            zc5Var = zc5Var2;
            i = childCount;
            arrayList = arrayList3;
            i2 = i7;
            za5Var = za5Var3;
            mc5Var2 = mc5Var;
            ve4.g(e, z2);
            zc5Var.f();
            ArrayList arrayList42222 = ed5Var.P2.e;
            size = arrayList42222.size();
            while (i3 < size) {
            }
            if (view != null) {
            }
            ArrayList arrayList52222 = ed5Var.t2;
            arrayList52222.clear();
            arrayList52222.addAll(ed5Var.P2.g);
            ArrayList arrayList62222 = ed5Var.u2;
            arrayList62222.clear();
            arrayList2 = arrayList;
            arrayList62222.addAll(arrayList2);
            ArrayList arrayList72222 = ed5Var.v2;
            arrayList72222.clear();
            arrayList72222.addAll(ed5Var.P2.j);
            ArrayList arrayList82222 = ed5Var.w2;
            arrayList82222.clear();
            arrayList82222.addAll(ed5Var.P2.m);
            ArrayList arrayList92222 = ed5Var.x2;
            arrayList92222.clear();
            arrayList92222.addAll(ed5Var.P2.l);
            zc5 zc5Var32222 = zc5Var;
            ed5Var.y2 = zc5Var32222.G;
            i4 = i;
            i5 = 0;
            while (true) {
                mc5Var3 = mc5Var2;
                if (i5 < i4) {
                }
                i5++;
                mc5Var2 = mc5Var3;
            }
            boolean c2222 = za5Var.c();
            za5Var2 = za5Var;
            if (za5Var2.b) {
            }
            z3 = false;
            kd5 kd5Var22222 = ed5Var.d4;
            va5Var = ed5Var.a4;
            kd5Var22222.G(va5Var, z2);
            if (va5Var.getVisibility() == 0) {
            }
            if (r5) {
            }
            if (mc5Var3.getVisibility() == 0) {
            }
            r0 = ed5Var.O3;
            r0.clear();
            r0.addAll(ed5Var.N3);
            while (r8 < r0.size()) {
            }
            le2Var = ed5Var.P2;
            if (le2Var != null) {
            }
            le2 le2Var222222 = ed5Var.P2;
            if (le2Var222222 != null) {
            }
            ed5Var.n5.a(z4, z);
            if (z4 == ed5Var.u4) {
            }
        }
        ArrayList arrayList422222 = ed5Var.P2.e;
        size = arrayList422222.size();
        for (i3 = 0; i3 < size; i3++) {
            ((TLRPC.GroupCallParticipant) arrayList422222.get(i3)).lastActiveDate = r3.active_date;
        }
        if (view != null) {
            ed5Var.N1.g1(i2, view.getTop() - mc5Var2.getPaddingTop());
        }
        ArrayList arrayList522222 = ed5Var.t2;
        arrayList522222.clear();
        arrayList522222.addAll(ed5Var.P2.g);
        ArrayList arrayList622222 = ed5Var.u2;
        arrayList622222.clear();
        arrayList2 = arrayList;
        arrayList622222.addAll(arrayList2);
        ArrayList arrayList722222 = ed5Var.v2;
        arrayList722222.clear();
        arrayList722222.addAll(ed5Var.P2.j);
        ArrayList arrayList822222 = ed5Var.w2;
        arrayList822222.clear();
        arrayList822222.addAll(ed5Var.P2.m);
        ArrayList arrayList922222 = ed5Var.x2;
        arrayList922222.clear();
        arrayList922222.addAll(ed5Var.P2.l);
        zc5 zc5Var322222 = zc5Var;
        ed5Var.y2 = zc5Var322222.G;
        i4 = i;
        i5 = 0;
        while (true) {
            mc5Var3 = mc5Var2;
            if (i5 < i4) {
                break;
            }
            View childAt2 = mc5Var3.getChildAt(i5);
            if (((childAt2 instanceof uf5) || (childAt2 instanceof md5)) && (H = mc5Var3.H(childAt2)) != null) {
                if (childAt2 instanceof uf5) {
                    ((uf5) childAt2).setDrawDivider(H.b() != zc5Var322222.G + (-2) ? z2 : false);
                } else {
                    ((md5) childAt2).setDrawDivider(H.b() != zc5Var322222.G + (-2) ? z2 : false);
                }
            }
            i5++;
            mc5Var2 = mc5Var3;
        }
        boolean c22222 = za5Var.c();
        za5Var2 = za5Var;
        if (za5Var2.b && (me2Var2 = za5Var2.e) != null && !le2.E(me2Var2.a, me2Var2.b, ed5Var.P2)) {
            if (!arrayList2.isEmpty()) {
                z3 = false;
                ed5Var.Q0(null);
            } else if (c22222) {
                z3 = false;
                ed5Var.Q0((me2) arrayList2.get(0));
            }
            kd5 kd5Var222222 = ed5Var.d4;
            va5Var = ed5Var.a4;
            kd5Var222222.G(va5Var, z2);
            if (va5Var.getVisibility() == 0) {
                ol.W3(va5Var);
            }
            if (r5) {
                ed5Var.c4.I(ed5Var.b4, z2);
            }
            if (mc5Var3.getVisibility() == 0) {
                ol.W3(mc5Var3);
            }
            r0 = ed5Var.O3;
            r0.clear();
            r0.addAll(ed5Var.N3);
            for (r8 = z3; r8 < r0.size(); r8++) {
                ((fe5) r0.get(r8)).j(z2);
            }
            le2Var = ed5Var.P2;
            if (le2Var != null && za5Var2.b && (me2Var = za5Var2.e) != null) {
                le2Var.d.f(t87.B1(me2Var.a.peer));
            }
            le2 le2Var2222222 = ed5Var.P2;
            z4 = (le2Var2222222 != null || le2Var2222222.f.isEmpty()) ? z3 : z2;
            ed5Var.n5.a(z4, z);
            if (z4 == ed5Var.u4) {
                ed5Var.u4 = z4;
                if (r5) {
                    ed5Var.b.requestLayout();
                    return;
                }
                return;
            }
            return;
        }
        z3 = false;
        kd5 kd5Var2222222 = ed5Var.d4;
        va5Var = ed5Var.a4;
        kd5Var2222222.G(va5Var, z2);
        if (va5Var.getVisibility() == 0) {
        }
        if (r5) {
        }
        if (mc5Var3.getVisibility() == 0) {
        }
        r0 = ed5Var.O3;
        r0.clear();
        r0.addAll(ed5Var.N3);
        while (r8 < r0.size()) {
        }
        le2Var = ed5Var.P2;
        if (le2Var != null) {
            le2Var.d.f(t87.B1(me2Var.a.peer));
        }
        le2 le2Var22222222 = ed5Var.P2;
        if (le2Var22222222 != null) {
        }
        ed5Var.n5.a(z4, z);
        if (z4 == ed5Var.u4) {
        }
    }

    public final void y1(boolean z) {
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        le2 le2Var = this.P2;
        nsc nscVar = this.q1;
        nsc nscVar2 = this.m1;
        nsc nscVar3 = this.o1;
        nsc nscVar4 = this.l1;
        nsc nscVar5 = this.n1;
        nsc nscVar6 = this.p1;
        nsc nscVar7 = this.r1;
        ma5 ma5Var = this.k1;
        boolean z7 = false;
        if (le2Var == null || le2Var.k()) {
            ma5Var.c(nscVar7, this.K2 > 0.1f, z);
            ma5Var.c(nscVar6, this.K2 > 0.1f, z);
            ma5Var.c(nscVar3, this.K2 > 0.1f, z);
            ma5Var.c(nscVar5, false, z);
            ma5Var.c(nscVar4, false, z);
            ma5Var.c(nscVar2, false, z);
            ma5Var.c(nscVar, false, z);
            return;
        }
        boolean z8 = VoIPService.getSharedInstance() != null && VoIPService.getSharedInstance().getVideoState(false) == 2;
        TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) this.P2.d.f(t87.B1(this.q2));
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
        ma5Var.c(nscVar7, true, z);
        ma5Var.c(nscVar6, true, z);
        ma5Var.c(nscVar5, z4, z);
        ma5Var.c(nscVar4, z7, z);
        ma5Var.c(nscVar3, z3, z);
        ma5Var.c(nscVar2, z5, z);
        ma5Var.c(nscVar, z2, z);
    }

    @Override // ky0
    public final boolean z() {
        return false;
    }

    public final void z0(ld5 ld5Var, boolean z) {
        if (this.I) {
            return;
        }
        if (!z) {
            if (ld5Var.getRenderer() != null) {
                ld5Var.getRenderer().setPrimaryView(null);
                ld5Var.setRenderer(null);
                return;
            }
            return;
        }
        if (ld5Var.getRenderer() == null) {
            ld5Var.setRenderer(fe5.c(this.N3, this.P3, ld5Var, null, null, ld5Var.getParticipant(), this.P2, this));
        }
    }

    public final void z1() {
        le2 le2Var;
        TLRPC.GroupCall groupCall;
        TLRPC.GroupCall groupCall2;
        TLRPC.Chat chat;
        TLRPC.Chat chat2;
        le2 le2Var2 = this.P2;
        r7 r7Var = this.X2;
        r7 r7Var2 = this.Z2;
        if (le2Var2 == null || le2Var2.k()) {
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
        TLRPC.Chat M0 = zg7.s1(k5Var.a).M0(Long.valueOf(U0()));
        if (M0 != null) {
            this.O2 = M0;
        }
        boolean y = ne2.y(3, this.O2);
        a8 a8Var = this.a3;
        if (y || (((!ne2.T(this.O2) || ((chat2 = this.O2) != null && chat2.megagroup)) && (ne2.t0(this.O2) || ne2.y(3, this.O2))) || (ne2.T(this.O2) && (chat = this.O2) != null && !chat.megagroup && ne2.t0(chat)))) {
            a8Var.setVisibility(0);
        } else {
            a8Var.setVisibility(8);
        }
        le2 le2Var3 = this.P2;
        a8 a8Var2 = this.p3;
        a8 a8Var3 = this.o3;
        if (le2Var3 == null || (groupCall2 = le2Var3.b) == null || !groupCall2.can_change_messages_enabled) {
            a8Var3.setVisibility(8);
            a8Var2.setVisibility(8);
        } else {
            a8Var3.setVisibility(groupCall2.messages_enabled ? 8 : 0);
            a8Var2.setVisibility(this.P2.b.messages_enabled ? 0 : 8);
        }
        TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) this.P2.d.f(t87.B1(this.q2));
        le2 le2Var4 = this.P2;
        a8 a8Var4 = this.d3;
        if (le2Var4 == null || le2Var4.k() || !(groupCallParticipant == null || groupCallParticipant.can_self_unmute || !groupCallParticipant.muted)) {
            a8Var4.setVisibility(8);
        } else {
            a8Var4.setVisibility(0);
        }
        a8Var4.setIcon(mka.D0 ? R.drawable.msg_noise_on : R.drawable.msg_noise_off);
        a8Var4.setSubtext(pf6.M0(mka.D0 ? 2131742918 : 2131742919, null));
        le2 le2Var5 = this.P2;
        int i = (le2Var5 == null || le2Var5.k() || !DictationAsr.J()) ? 8 : 0;
        a8 a8Var5 = this.e3;
        a8Var5.setVisibility(i);
        boolean a = tc6.a();
        this.f3.a(a, false);
        a8Var5.setSubtext(pf6.M0(a ? 2131744951 : 2131744952, null));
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
            ad5 ad5Var = this.S2;
            ad5Var.f = z;
            ad5Var.d = 1.0f;
            ad5Var.invalidateSelf();
            boolean z2 = this.P2.w;
            r95 r95Var = this.t3;
            if (z2) {
                if (r95Var == null) {
                    r95 r95Var2 = new r95(this, (byte) 6);
                    this.t3 = r95Var2;
                    ol.e3(r95Var2, 1000L);
                }
                a8Var8.setText(pf6.M0(2131742961, null));
            } else {
                if (r95Var != null) {
                    ol.r(r95Var);
                    this.t3 = null;
                }
                a8Var8.setText(pf6.M0(2131742986, null));
            }
            if (VoIPService.getSharedInstance() == null || VoIPService.getSharedInstance().getVideoState(true) != 2) {
                a8Var9.j(pf6.M0(2131743074, null), R.drawable.msg_screencast, null);
            } else {
                a8Var9.j(pf6.M0(2131743072, null), R.drawable.msg_screencast_off, null);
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
                a8Var9.j(pf6.M0(2131743072, null), R.drawable.msg_screencast_off, null);
                a8Var9.setContentDescription(pf6.M0(2131743072, null));
            } else {
                a8Var9.j(pf6.M0(2131743074, null), R.drawable.msg_screencast, null);
                a8Var9.setContentDescription(pf6.M0(2131743074, null));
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
        r7Var.Q(4, (b1() && ((le2Var = this.P2) == null || (groupCall = le2Var.b) == null || !groupCall.creator)) ? false : true);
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
            long B1 = t87.B1(this.q2);
            boolean D = uh3.D(B1);
            int i2 = k5Var.a;
            l5Var.setObject(D ? zg7.s1(i2).X1(Long.valueOf(B1)) : zg7.s1(i2).M0(Long.valueOf(-B1)));
        }
        TLRPC.Chat chat3 = this.O2;
        if (chat3 == null || ne2.W(chat3) || !d1() || a8Var.getVisibility() != 8) {
            r7Var.setVisibility(0);
        } else {
            r7Var.setVisibility(8);
        }
        LinearLayout linearLayout = this.W2;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) linearLayout.getLayoutParams();
        if (layoutParams.rightMargin != ol.M(96.0f)) {
            layoutParams.rightMargin = ol.M(96.0f);
            linearLayout.requestLayout();
        }
        ((FrameLayout.LayoutParams) this.q3.getLayoutParams()).rightMargin = 0;
        this.D1.setTitleRightMargin(ol.M(48.0f) << 1);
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

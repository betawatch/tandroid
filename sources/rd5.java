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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class rd5 extends sy0 implements ss7, VoIPService.StateListener, ka4 {
    public static rd5 r5;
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
    public c99 C1;
    public final a79 C2;
    public final qd5[] C3;
    public final cc5 C4;
    public final ad5 D1;
    public final a79 D2;
    public float D3;
    public boolean D4;
    public final xo E1;
    public boolean E2;
    public qd5 E3;
    public boolean E4;
    public final b72 F1;
    public final bm0 F2;
    public qd5 F3;
    public RenderNode F4;
    public final pz0 G1;
    public final bm0 G2;
    public long G3;
    public float G4;
    public final md5 H1;
    public float H2;
    public float H3;
    public final String[] H4;
    public final mx I1;
    public float I2;
    public float I3;
    public ObjectAnimator I4;
    public final nj J1;
    public float J2;
    public boolean J3;
    public ObjectAnimator J4;
    public final TextView K1;
    public RadialGradient K2;
    public boolean K3;
    public final lc5 K4;
    public final w8 L1;
    public final Matrix L2;
    public int L3;
    public vf5 L4;
    public final kpa M1;
    public final Paint M2;
    public float M3;
    public xd5 M4;
    public final bd5 N1;
    public float N2;
    public int N3;
    public qe5 N4;
    public final kpa O1;
    public float O2;
    public boolean O3;
    public vd5 O4;
    public final hd5 P1;
    public ValueAnimator P2;
    public final int[] P3;
    public boolean P4;
    public final ig4 Q1;
    public h4c Q2;
    public final ArrayList Q3;
    public boolean Q4;
    public final ImageReceiver R1;
    public iqb R2;
    public final ArrayList R3;
    public int R4;
    public int S1;
    public ed2 S2;
    public final dc5 S3;
    public AnimatorSet S4;
    public final ImageView T1;
    public final boolean T2;
    public final wb T3;
    public yc5 T4;
    public final ke5 U1;
    public final String U2;
    public final pc5 U3;
    public int U4;
    public final int V1;
    public final nd5 V2;
    public float V3;
    public int V4;
    public final RadialProgressView W1;
    public final bc5 W2;
    public ActionBarPopupWindow$ActionBarPopupWindowLayout W3;
    public int W4;
    public final Drawable X1;
    public final w8 X2;
    public boolean X3;
    public int X4;
    public final View Y1;
    public final Paint Y2;
    public boolean Y3;
    public int Y4;
    public AnimatorSet Z1;
    public final LinearLayout Z2;
    public hr5 Z3;
    public int Z4;
    public LaunchActivity a2;
    public final t7 a3;
    public cd5 a4;
    public int a5;
    public final UndoView[] b2;
    public final t7 b3;
    public int b4;
    public int b5;
    public final m5 c2;
    public final t7 c3;
    public boolean c4;
    public int c5;
    public boolean d2;
    public final c8 d3;
    public final pv d4;
    public int d5;
    public xj5 e2;
    public final c8 e3;
    public final rb9 e4;
    public int e5;
    public xj5 f2;
    public final c8 f3;
    public final of5 f4;
    public int f5;
    public int g2;
    public final c8 g3;
    public final wd5 g4;
    public int g5;
    public fd5 h2;
    public final c8 h3;
    public ViewTreeObserver.OnPreDrawListener h4;
    public int h5;
    public final ArrayList i2;
    public final fc6 i3;
    public final gf1 i4;
    public int i5;
    public v j2;
    public final hc6 j3;
    public boolean j4;
    public int j5;
    public final fc5 k1;
    public boolean k2;
    public final ec6 k3;
    public final ArrayList k4;
    public final vj4 k5;
    public final vb5 l1;
    public long l2;
    public final c8 l3;
    public boolean l4;
    public Boolean l5;
    public final l5 m1;
    public boolean m2;
    public final c8 m3;
    public final ib5 m4;
    public Integer m5;
    public final zb5 n1;
    public boolean n2;
    public final c8 n3;
    public final bt3 n4;
    public final zn0 n5;
    public final kvf o1;
    public final RectF o2;
    public final c8 o3;
    public final hp3 o4;
    public final zn0 o5;
    public final kvf p1;
    public boolean p2;
    public final c8 p3;
    public final ib5 p4;
    public final la4 p5;
    public final kvf q1;
    public boolean q2;
    public final c8 q3;
    public final LongSparseIntArray q4;
    public final zn0 q5;
    public final kvf r1;
    public float r2;
    public final c8 r3;
    public final hc5 r4;
    public final kvf s1;
    public qc5 s2;
    public final c8 s3;
    public final ec5 s4;
    public final kvf t1;
    public bnc t2;
    public final LinearLayout t3;
    public LinearLayout t4;
    public final kvf u1;
    public TLObject u2;
    public final TextView u3;
    public boolean u4;
    public final aj1 v1;
    public final Paint v2;
    public final ybg v3;
    public final a79 v4;
    public final Paint w1;
    public final ArrayList w2;
    public ib5 w3;
    public byte w4;
    public final c6 x1;
    public final ArrayList x2;
    public gh5 x3;
    public boolean x4;
    public final kc5 y1;
    public final ArrayList y2;
    public byte y3;
    public final View y4;
    public final jc5 z1;
    public final ArrayList z2;
    public boolean z3;
    public final View z4;

    public rd5(final LaunchActivity launchActivity, l5 l5Var, ed2 ed2Var, iqb iqbVar, h4c h4cVar, boolean z, String str) {
        super((wue) null, (Context) launchActivity, true, true);
        int i;
        final LaunchActivity launchActivity2;
        iqb iqbVar2;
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
        this.v3 = new ybg(new ib5(this, (byte) 7));
        byte b = 0;
        this.y3 = (byte) 0;
        this.A3 = new Paint(7);
        this.B3 = new Paint(7);
        this.C3 = new qd5[8];
        this.D3 = 1.0f;
        this.O3 = true;
        this.P3 = new int[4];
        this.Q3 = new ArrayList();
        this.R3 = new ArrayList();
        this.i4 = new gf1();
        this.k4 = new ArrayList();
        this.m4 = new ib5(this, b);
        this.n4 = new bt3(this, (byte) 15);
        this.o4 = new hp3((byte) 11);
        this.p4 = new ib5(this, (byte) 2);
        this.q4 = new LongSparseIntArray();
        this.B4 = new int[2];
        this.E4 = true;
        this.H4 = new String[2];
        this.R4 = -1;
        byte b2 = 1;
        this.k5 = new vj4(this, b2);
        t43 t43Var = t43.f;
        this.n5 = new zn0(2, this, t43Var, 350L);
        this.o5 = new zn0(3, this, t43Var, 220L, true);
        this.p5 = new la4(4, this, t43Var, 350L);
        this.q5 = new zn0(5, this, t43Var, 350L);
        pm.T(getWindow());
        this.T0 = true;
        this.m1 = l5Var;
        this.S2 = ed2Var;
        this.Q2 = h4cVar;
        this.R2 = iqbVar;
        this.U2 = str;
        this.a = l5Var.a;
        this.T2 = z;
        this.K0 = new i63();
        this.R0 = true;
        this.S0 = true;
        this.V1 = gg7.w1(this.a).r4.K.f();
        this.X = true;
        u5 = false;
        t5 = false;
        v5 = false;
        this.A0 = new gc5(this);
        this.r = true;
        this.h = true;
        if (Build.VERSION.SDK_INT >= 30) {
            getWindow().setNavigationBarColor(-16777216);
        }
        this.s = true;
        this.H0 = -1;
        this.K4 = new lc5(this);
        setOnDismissListener(new nb5(this, b));
        this.r0 = (byte) 75;
        md5 md5Var = new md5(this, launchActivity);
        this.H1 = md5Var;
        qh2 qh2Var = new qh2(true);
        int i2 = ave.Zg;
        qh2Var.b(ave.t0(i2));
        qh2Var.d();
        pz0 pz0Var = new pz0(this, launchActivity, qh2Var, b2);
        this.G1 = pz0Var;
        pz0Var.setSubtitle("");
        pz0Var.getSubtitleTextView().setVisibility(0);
        pz0Var.w();
        pz0Var.getAdditionalSubtitleTextView().setPadding(pm.M(24.0f), 0, 0, 0);
        pm.V3(1.0f, pz0Var.getAdditionalSubtitleTextView(), this.l4, false);
        pz0Var.getAdditionalSubtitleTextView().setTextColor(ave.t0(i2));
        int i3 = ave.Ug;
        bwe.l(pz0Var, 6, i3, null);
        pz0Var.setBackButtonImage(R.drawable.ic_ab_back);
        pz0Var.setOccupyStatusBar(false);
        pz0Var.setAllowOverlayTitle(false);
        int i4 = ave.Qg;
        bwe.l(pz0Var, 1, i4, null);
        bwe.l(pz0Var, 3, ave.t8, null);
        bwe.c(pz0Var, i4);
        bwe.l(pz0Var, 6, i3, null);
        pz0Var.setActionBarMenuOnItemClick(new aa2(this, launchActivity, b2));
        h4c groupCallPeer = h4cVar != null ? h4cVar : VoIPService.getSharedInstance().getGroupCallPeer();
        if (groupCallPeer == null) {
            wnc wncVar = new wnc();
            this.t2 = wncVar;
            i = i4;
            wncVar.user_id = l5Var.e().e();
        } else {
            i = i4;
            if (groupCallPeer instanceof j4c) {
                snc sncVar = new snc();
                this.t2 = sncVar;
                sncVar.channel_id = groupCallPeer.channel_id;
            } else if (groupCallPeer instanceof r4c) {
                wnc wncVar2 = new wnc();
                this.t2 = wncVar2;
                wncVar2.user_id = groupCallPeer.user_id;
            } else if (groupCallPeer instanceof n4c) {
                unc uncVar = new unc();
                this.t2 = uncVar;
                uncVar.chat_id = groupCallPeer.chat_id;
            }
        }
        VoIPService.audioLevelsCallback = new jb5(this, (byte) 2);
        l5Var.c().b(this, ws7.x2);
        l5Var.c().b(this, ws7.O0);
        l5Var.c().b(this, ws7.V);
        l5Var.c().b(this, ws7.w1);
        l5Var.c().b(this, ws7.C2);
        l5Var.c().b(this, ws7.G0);
        l5Var.c().b(this, ws7.l0);
        l5Var.c().b(this, 2);
        l5Var.c().b(this, ws7.A2);
        l5Var.c().b(this, ws7.z2);
        l5Var.c().b(this, ws7.Y3);
        ws7.e().b(this, ws7.W4);
        ws7.e().b(this, ws7.E2);
        this.X1 = launchActivity.getResources().getDrawable(R.drawable.sheet_shadow_round).mutate();
        a79 a79Var = new a79(R.raw.voip_filled, pm.M(46.0f), pm.M(46.0f), true, null);
        this.C2 = a79Var;
        this.D2 = new a79(R.raw.hand_2, pm.M(46.0f), pm.M(46.0f), true, null);
        ad5 ad5Var = new ad5(this, launchActivity);
        this.D1 = ad5Var;
        this.b = ad5Var;
        ad5Var.setClipToPadding(false);
        this.b.setFocusable(true);
        this.b.setFocusableInTouchMode(true);
        this.b.setWillNotDraw(false);
        ViewGroup viewGroup = this.b;
        int i5 = this.v0;
        viewGroup.setPadding(i5, 0, i5, 0);
        this.b.setKeepScreenOn(true);
        this.b.setClipChildren(false);
        this.R1 = new ImageReceiver(this.b);
        if (h4cVar != null) {
            kpa kpaVar = new kpa(launchActivity);
            this.M1 = kpaVar;
            kpaVar.setGravity(17);
            kpaVar.setTextColor(-1);
            kpaVar.setTypeface(pm.o());
            kpaVar.setTextSize(18);
            kpaVar.k(rf6.L0(2131742843));
            this.b.addView(kpaVar, g2i.d(-2, -2.0f, 49, 21.0f, 0.0f, 21.0f, 311.0f));
            bd5 bd5Var = new bd5(this, launchActivity);
            this.N1 = bd5Var;
            bd5Var.setGravity(17);
            bd5Var.setTextColor(-1);
            bd5Var.setTypeface(pm.o());
            bd5Var.setTextSize(60);
            this.b.addView(bd5Var, g2i.d(-2, -2.0f, 49, 21.0f, 0.0f, 21.0f, 231.0f));
            kpa kpaVar2 = new kpa(launchActivity);
            this.O1 = kpaVar2;
            kpaVar2.setGravity(17);
            kpaVar2.setTextColor(-1);
            kpaVar2.setTypeface(pm.o());
            kpaVar2.setTextSize(18);
            this.b.addView(kpaVar2, g2i.d(-2, -2.0f, 49, 21.0f, 0.0f, 21.0f, 201.0f));
        }
        mx mxVar = new mx(this, launchActivity);
        this.I1 = mxVar;
        byte b3 = 0;
        mxVar.setClipToPadding(false);
        mxVar.setClipChildren(false);
        hd5 hd5Var = new hd5(this);
        this.P1 = hd5Var;
        hd5Var.o = t43Var;
        hd5Var.d = (short) 350;
        hd5Var.c = (short) 350;
        hd5Var.e = (short) 350;
        hd5Var.C = false;
        mxVar.setItemAnimator(hd5Var);
        mxVar.setOnScrollListener(new yb5(this, (byte) 2));
        mxVar.setVerticalScrollBarEnabled(false);
        getContext();
        ig4 ig4Var = new ig4(t5 ? 6 : 2, mxVar);
        this.Q1 = ig4Var;
        mxVar.setLayoutManager(ig4Var);
        vb5 vb5Var = new vb5(this, b3);
        this.l1 = vb5Var;
        ig4Var.O = vb5Var;
        mxVar.i(new ys(this, (byte) 9));
        ig4Var.W = false;
        this.b.addView(mxVar, g2i.d(-1, -1.0f, 51, 14.0f, 14.0f, 14.0f, 231.0f));
        mxVar.setAdapter(md5Var);
        mxVar.setTopBottomSelectorRadius(13);
        bwe.I(ave.Ng, mxVar);
        mxVar.setOnItemClickListener(new qu2((Object) this, (Object) launchActivity, (Object) ed2Var, (byte) 13));
        mxVar.setOnItemLongClickListener(new jb5(this, (byte) 3));
        rb9 rb9Var = new rb9(launchActivity);
        this.e4 = rb9Var;
        this.b.addView(rb9Var, g2i.d(-1, -1.0f, 51, 14.0f, 14.0f, 324.0f, 14.0f));
        of5 of5Var = new of5(ed2Var, this.a, this);
        this.f4 = of5Var;
        rb9Var.setAdapter(of5Var);
        va5 va5Var = new va5(6, false);
        rb9Var.setLayoutManager(va5Var);
        final byte b4 = 1;
        va5Var.O = new vb5(this, b4);
        rb9Var.setOnItemClickListener(new fb9(this) { // from class: hb5
            public final /* synthetic */ rd5 b;

            {
                this.b = this;
            }

            @Override // fb9
            public final void f(int i6, View view) {
                byte b5 = b4;
                rd5 rd5Var = this.b;
                switch (b5) {
                    case 0:
                        vd5 vd5Var = (vd5) view;
                        if (vd5Var.getVideoParticipant() != null) {
                            rd5Var.R0(vd5Var.getVideoParticipant());
                            break;
                        } else {
                            rd5Var.R0(new fd2(vd5Var.getParticipant(), false));
                            break;
                        }
                    default:
                        xd5 xd5Var = (xd5) view;
                        if (xd5Var.getParticipant() != null) {
                            rd5Var.R0(xd5Var.getParticipant());
                            break;
                        }
                        break;
                }
            }
        });
        ad3 ad3Var = new ad3();
        ad3Var.C = false;
        ad3Var.o = t43Var;
        ad3Var.d = (short) 350;
        ad3Var.c = (short) 350;
        ad3Var.e = (short) 350;
        rb9Var.setItemAnimator(new xb5(this));
        rb9Var.setOnScrollListener(new yb5(this, (byte) 0));
        of5Var.H(rb9Var, false, false);
        rb9Var.setVisibility(8);
        zb5 zb5Var = new zb5(this, launchActivity);
        this.n1 = zb5Var;
        int t0 = ave.t0(ave.sh);
        int red = Color.red(t0);
        int green = Color.green(t0);
        int blue = Color.blue(t0);
        this.L2 = new Matrix();
        this.K2 = new RadialGradient(0.0f, 0.0f, pm.M(72.72727f), new int[]{Color.argb(50, red, green, blue), Color.argb(0, red, green, blue)}, (float[]) null, Shader.TileMode.CLAMP);
        Paint paint = new Paint(1);
        this.M2 = paint;
        paint.setShader(this.K2);
        bm0 bm0Var = new bm0(9);
        this.F2 = bm0Var;
        bm0 bm0Var2 = new bm0(12);
        this.G2 = bm0Var2;
        bm0Var.a = pm.M(62.0f) * 0.45454547f;
        bm0Var.b = pm.M(72.0f) * 0.45454547f;
        bm0Var.b();
        bm0Var2.a = pm.M(65.0f) * 0.45454547f;
        bm0Var2.b = pm.M(75.0f) * 0.45454547f;
        bm0Var2.b();
        int i6 = ave.rh;
        bm0Var.d.setColor(en2.p(ave.t0(i6), 38));
        bm0Var2.d.setColor(en2.p(ave.t0(i6), 76));
        kvf kvfVar = new kvf(launchActivity, 50.0f);
        this.r1 = kvfVar;
        kvfVar.setCheckable(true);
        kvfVar.setTextSize(12);
        zb5Var.a(kvfVar);
        kvfVar.setOnClickListener(new gb5(this, (byte) 8));
        kvf kvfVar2 = new kvf(launchActivity, 50.0f);
        this.q1 = kvfVar2;
        kvfVar2.setCheckable(true);
        kvfVar2.setTextSize(12);
        kvfVar2.d(false, false);
        kvfVar2.setCrossOffset(-pm.O(3.5f));
        kvfVar2.c(R.drawable.calls_video, -1, 0, 1.0f, true, rf6.L0(2131742897), false, false);
        kvf kvfVar3 = new kvf(launchActivity, 50.0f);
        this.o1 = kvfVar3;
        kvfVar3.setCheckable(true);
        kvfVar3.setTextSize(12);
        kvfVar3.d(false, false);
        d79 d79Var = new d79(launchActivity);
        kvfVar3.addView(d79Var, g2i.d(32, 32.0f, 1, 0.0f, 10.0f, 0.0f, 0.0f));
        a79 a79Var2 = new a79(R.raw.camera_flip, pm.M(24.0f), pm.M(24.0f), true, null);
        this.v4 = a79Var2;
        d79Var.setAnimation(a79Var2);
        kvfVar3.setOnClickListener(new gb5(this, (byte) 11));
        zb5Var.a(kvfVar3);
        kvf kvfVar4 = new kvf(launchActivity, 50.0f);
        this.p1 = kvfVar4;
        kvfVar4.setCheckable(true);
        kvfVar4.setTextSize(12);
        kvfVar4.d(false, false);
        ImageView imageView = new ImageView(launchActivity);
        this.T1 = imageView;
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        this.S1 = R.drawable.filled_sound_on;
        imageView.setImageResource(R.drawable.filled_sound_on);
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        imageView.setScaleX(1.11f);
        imageView.setScaleY(1.11f);
        kvfVar4.addView(imageView, g2i.d(30, 30.0f, 1, 0.0f, 11.0f, 0.0f, 0.0f));
        kvfVar4.setOnClickListener(new gb5(this, (byte) 12));
        zb5Var.a(kvfVar4);
        zb5Var.a(kvfVar2);
        kvf kvfVar5 = new kvf(launchActivity, 50.0f);
        this.s1 = kvfVar5;
        kvfVar5.setTextSize(12);
        kvfVar5.c(R.drawable.calls_decline, -1, ave.t0(ave.mh), 0.3f, false, rf6.L0(2131742772), false, false);
        final byte b5 = 1;
        kvfVar5.setOnClickListener(new View.OnClickListener(this) { // from class: mb5
            public final /* synthetic */ rd5 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b6 = b5;
                LaunchActivity launchActivity3 = launchActivity;
                rd5 rd5Var = this.b;
                switch (b6) {
                    case 0:
                        LaunchActivity launchActivity4 = rd5Var.a2;
                        if (launchActivity4 != null && launchActivity4.checkSelfPermission("android.permission.CAMERA") != 0) {
                            rd5Var.a2.requestPermissions(new String[]{"android.permission.CAMERA"}, ws7.o1);
                            break;
                        } else if (VoIPService.getSharedInstance() != null) {
                            if (VoIPService.getSharedInstance().getVideoState(false) == 2) {
                                VoIPService.getSharedInstance().setVideoState(false, 0);
                                rd5Var.H1(true, false);
                                rd5Var.G1(false);
                                rd5Var.S2.B();
                                rd5Var.y0(true);
                                rd5Var.n1.requestLayout();
                                break;
                            } else {
                                rd5Var.b2[0].d(false, 1);
                                if (rd5Var.s2 == null) {
                                    VoIPService sharedInstance = VoIPService.getSharedInstance();
                                    if (sharedInstance != null) {
                                        sharedInstance.createCaptureDevice(false);
                                    }
                                    qc5 qc5Var = new qc5(rd5Var, launchActivity3, VoIPService.getSharedInstance().getVideoState(true) != 2);
                                    rd5Var.s2 = qc5Var;
                                    qc5Var.setBottomPadding(rd5Var.b.getPaddingBottom());
                                    rd5Var.c.addView(rd5Var.s2);
                                    if (sharedInstance != null && !sharedInstance.isFrontFaceCamera()) {
                                        sharedInstance.switchCamera();
                                        break;
                                    }
                                }
                            }
                        }
                        break;
                    default:
                        dc5 dc5Var = rd5Var.S3;
                        bt3 bt3Var = dc5Var.l0;
                        if (dc5Var.k0) {
                            pm.r(bt3Var);
                        }
                        pm.i3(bt3Var, 3000L);
                        dc5Var.k0 = true;
                        ed2 ed2Var2 = rd5Var.S2;
                        if (ed2Var2 != null && !ed2Var2.k()) {
                            rd5Var.A1();
                            rd5.h1(launchActivity3, new ib5(rd5Var, (byte) 4), false, false);
                            break;
                        } else {
                            rd5Var.dismiss();
                            break;
                        }
                }
            }
        });
        kvf kvfVar6 = new kvf(launchActivity, 50.0f);
        this.t1 = kvfVar6;
        kvfVar6.setCheckable(true);
        kvfVar6.b(true, false);
        kvfVar6.setTextSize(12);
        kvfVar6.c(R.drawable.filled_voice_comment_32, -1, 0, 1.0f, true, rf6.L0(2131742702), false, false);
        aj1 aj1Var = new aj1((byte) 2, launchActivity, this);
        this.v1 = aj1Var;
        aj1Var.setAnimation(a79Var);
        aj1Var.setScaleType(ImageView.ScaleType.CENTER);
        kvf kvfVar7 = new kvf(launchActivity, 50.0f);
        this.u1 = kvfVar7;
        kvfVar7.setDrawBackground(false);
        kvfVar7.setTextSize(12);
        kvfVar7.c(0, 0, 0, 1.0f, true, "Text", false, false);
        kvfVar7.addView(aj1Var, g2i.e(50, 50, 49));
        zb5Var.a(kvfVar7);
        kvfVar7.setOnClickListener(new ce3(this));
        zb5Var.a(kvfVar6);
        zb5Var.a(kvfVar5);
        RadialProgressView radialProgressView = new RadialProgressView(launchActivity);
        this.W1 = radialProgressView;
        radialProgressView.setSize(pm.M(50.0f));
        radialProgressView.setStrokeWidth(2.0f);
        radialProgressView.setProgressColor(ave.t0(ave.xh));
        pz0Var.setAlpha(0.0f);
        pz0Var.getBackButton().setScaleX(0.9f);
        pz0Var.getBackButton().setScaleY(0.9f);
        pz0Var.getBackButton().setTranslationX(-pm.M(14.0f));
        pz0Var.getTitleTextView().setTranslationY(pm.M(23.0f));
        pz0Var.getSubtitleTextView().setTranslationY(pm.M(20.0f));
        pz0Var.getAdditionalSubtitleTextView().setTranslationY(pm.M(20.0f));
        t7 t7Var = new t7(launchActivity, (t6) null, ave.t0(i));
        this.a3 = t7Var;
        t7Var.setLongClickEnabled(false);
        t7Var.setIcon(R.drawable.ic_ab_other);
        t7Var.setContentDescription(rf6.L0(2131754834));
        t7Var.setSubMenuOpenSide(2);
        t7Var.setDelegate(new jb5(this, (byte) 5));
        int i7 = ave.Rg;
        bwe.Q(t7Var, ave.c0(ave.t0(i7), 6), null, bwe.M(i7));
        t7Var.setOnClickListener(new gb5(this, (byte) 0));
        t7Var.P(ave.t0(i), false);
        t7Var.P(ave.t0(i), true);
        t7 t7Var2 = new t7(launchActivity, (t6) null, ave.t0(i));
        this.b3 = t7Var2;
        t7Var2.setLongClickEnabled(false);
        t7Var2.setIcon(R.drawable.msg_voice_pip);
        t7Var2.setContentDescription(rf6.L0(2131754803));
        bwe.Q(t7Var2, ave.c0(ave.t0(i7), 6), null, bwe.M(i7));
        t7Var2.setOnClickListener(new gb5(this, (byte) 1));
        t7 t7Var3 = new t7(launchActivity, (t6) null, ave.t0(i));
        this.c3 = t7Var3;
        t7Var3.setLongClickEnabled(false);
        t7Var3.setIcon(R.drawable.msg_screencast);
        t7Var3.setContentDescription(rf6.L0(2131754803));
        bwe.Q(t7Var3, ave.c0(ave.t0(i7), 6), null, bwe.M(i7));
        t7Var3.setOnClickListener(new gb5(this, (byte) 2));
        bc5 bc5Var = new bc5(this, launchActivity, launchActivity, (byte) 0);
        this.W2 = bc5Var;
        b72 b72Var = new b72(launchActivity, (byte) 9);
        this.F1 = b72Var;
        b72Var.setAlpha(0.0f);
        Paint paint2 = new Paint(1);
        this.Y2 = paint2;
        paint2.setColor(-12761513);
        w8 w8Var = new w8(this, getContext());
        this.X2 = w8Var;
        bwe.X(w8Var, i, this.K0);
        w8Var.setTextSize(1, 11.0f);
        w8Var.setText(rf6.L0(2131742882));
        w8Var.setMaxLines(1);
        w8Var.setGravity(17);
        w8Var.setTypeface(pm.o());
        h4c h4cVar2 = groupCallPeer;
        w8Var.setPadding(pm.M(8.0f), pm.M(0.0f), pm.M(8.0f), pm.M(0.0f));
        if (!e1()) {
            w8Var.setVisibility(8);
        }
        LinearLayout linearLayout = new LinearLayout(getContext());
        this.Z2 = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.addView(bc5Var, g2i.l(1.0f, 0, -2));
        linearLayout.addView(w8Var, g2i.k(6.0f, 4.0f, 0.0f, 0.0f, -2, 18));
        this.b.addView(b72Var, g2i.d(-1, -2.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        this.b.addView(linearLayout, g2i.d(-2, -2.0f, 51, 23.0f, 0.0f, 48.0f, 0.0f));
        this.b.addView(pz0Var, g2i.d(-1, -2.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout2 = new LinearLayout(launchActivity);
        this.t3 = linearLayout2;
        linearLayout2.setOrientation(0);
        linearLayout2.addView(t7Var3, g2i.o(48, 48));
        linearLayout2.addView(t7Var2, g2i.o(48, 48));
        linearLayout2.addView(t7Var, g2i.o(48, 48));
        this.b.addView(linearLayout2, g2i.e(-2, 48, 53));
        View view = new View(launchActivity);
        this.Y1 = view;
        view.setAlpha(0.0f);
        bwe.h(ave.P5, null, view);
        this.b.addView(view, g2i.c(1.0f, -1));
        for (int i8 = 0; i8 < 2; i8++) {
            this.b2[i8] = new rs1((byte) 2, launchActivity, this);
            this.b2[i8].setAdditionalTranslationY(pm.M(10.0f));
            this.b2[i8].setTranslationZ(pm.M(5.0f));
            this.b.addView(this.b2[i8], g2i.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
        }
        m5 m5Var = new m5(launchActivity, true);
        this.c2 = m5Var;
        m5Var.setTag(R.id.fit_width_tag, 240);
        this.a3.h(m5Var, pm.M(48.0f));
        this.a3.setShowSubmenuByMove(false);
        int i9 = ave.Ng;
        bwe.Q(m5Var, ave.W(ave.t0(i9), 6, 6), null, bwe.M(i9));
        t7 t7Var4 = this.a3;
        byte b6 = 3;
        c8 d = t7Var4.d(1, 0, null, rf6.L0(2131742809), true, true, t7Var4.q0);
        this.o3 = d;
        d.o(true, false);
        t7 t7Var5 = this.a3;
        c8 d2 = t7Var5.d(2, 0, null, rf6.L0(2131742762), true, true, t7Var5.q0);
        this.p3 = d2;
        d2.o(false, true);
        int i10 = ave.fh;
        d.setCheckColor(i10);
        d.d(ave.t0(i10), ave.t0(i10));
        d2.setCheckColor(i10);
        d2.d(ave.t0(i10), ave.t0(i10));
        Paint paint3 = new Paint(1);
        paint3.setColor(ave.t0(ave.Qg));
        paint3.setStyle(Paint.Style.STROKE);
        paint3.setStrokeWidth(pm.M(1.5f));
        paint3.setStrokeCap(Paint.Cap.ROUND);
        c8 f = this.a3.f(null, rf6.L0(2131742807), 10, true, R.drawable.msg_voice_speaker);
        this.f3 = f;
        f.setItemHeight(56);
        c8 f2 = this.a3.f(null, rf6.L0(2131742690), 11, true, R.drawable.msg_noise_on);
        this.g3 = f2;
        f2.setItemHeight(56);
        fc6 fc6Var = new fc6(ec6.a());
        this.i3 = fc6Var;
        c8 f3 = this.a3.f(fc6Var, rf6.L0(2131744730), 14, false, 0);
        this.h3 = f3;
        f3.setItemHeight(56);
        f3.setRightIcon(R.drawable.msg_settings);
        f3.setSubtext(rf6.L0(ec6.a() ? 2131744728 : 2131744729));
        f3.getRightIcon().setBackground(ave.c0(ave.t0(i9), 1));
        int i11 = (rf6.a0 ? 3 : 5) | 16;
        ImageView rightIcon = f3.getRightIcon();
        boolean z2 = rf6.a0;
        rightIcon.setLayoutParams(g2i.d(40, 40.0f, i11, z2 ? 4.0f : 0.0f, 0.0f, z2 ? 0.0f : 4.0f, 0.0f));
        View view2 = new View(launchActivity);
        view2.setBackgroundColor(en2.f(0.3f, ave.t0(ave.Pg), -16777216));
        boolean z3 = rf6.a0;
        FrameLayout.LayoutParams d3 = g2i.d(-1, 28.0f, i11, z3 ? 52.0f : 0.0f, 0.0f, z3 ? 0.0f : 52.0f, 0.0f);
        d3.width = 1;
        view2.setLayoutParams(d3);
        f3.addView(view2);
        View[] viewArr = {f3.getTextView(), f3.getSubtextView()};
        int i12 = 0;
        for (int i13 = 2; i12 < i13; i13 = 2) {
            View view3 = viewArr[i12];
            if (view3 != null) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view3.getLayoutParams();
                layoutParams.leftMargin = rf6.a0 ? pm.M(60.0f) : 0;
                layoutParams.rightMargin = rf6.a0 ? 0 : pm.M(60.0f);
                view3.setLayoutParams(layoutParams);
            }
            i12++;
        }
        this.h3.getRightIcon().setContentDescription(rf6.L0(2131744701));
        this.h3.getRightIcon().setOnClickListener(new gb5(this, b6));
        TextView b7 = this.a3.b(en2.f(0.3f, ave.t0(ave.Pg), -16777216));
        this.u3 = b7;
        ((ViewGroup.MarginLayoutParams) b7.getLayoutParams()).topMargin = 0;
        ((ViewGroup.MarginLayoutParams) b7.getLayoutParams()).bottomMargin = 0;
        c8 f4 = this.a3.f(this.V2, rf6.L0(gd2.W(this.R2) ? 2131742893 : 2131742792), 6, true, R.drawable.msg_edit);
        this.e3 = f4;
        c8 f5 = this.a3.f(this.V2, rf6.L0(2131742793), 7, false, R.drawable.msg_permissions);
        this.l3 = f5;
        c8 e = this.a3.e(3, R.drawable.msg_link, rf6.L0(2131742745));
        this.d3 = e;
        nd5 nd5Var = new nd5();
        this.V2 = nd5Var;
        c8 e2 = this.a3.e(9, R.drawable.msg_screencast, rf6.L0(2131742844));
        this.n3 = e2;
        c8 f6 = this.a3.f(nd5Var, rf6.L0(2131742756), 5, true, 0);
        this.m3 = f6;
        nd5Var.g = f6.getImageView();
        c8 e3 = this.a3.e(12, R.drawable.menu_stream_comments_24, rf6.L0(2131742892));
        this.r3 = e3;
        c8 e4 = this.a3.e(13, R.drawable._menu_stream_comments_off_24, rf6.L0(2131742894));
        this.s3 = e4;
        byte b8 = 4;
        c8 e5 = this.a3.e(4, R.drawable.msg_cancel, rf6.L0(c1() ? 2131742787 : gd2.W(this.R2) ? 2131742889 : 2131742788));
        this.q3 = e5;
        this.a3.setPopupItemsSelectorColor(ave.t0(ave.Ng));
        this.a3.getPopupLayout().setFitItems(true);
        int i14 = ave.Qg;
        e3.d(ave.t0(i14), ave.t0(i14));
        e4.d(ave.t0(i14), ave.t0(i14));
        this.f3.d(ave.t0(i14), ave.t0(i14));
        this.g3.d(ave.t0(i14), ave.t0(i14));
        v1(this.h3, ave.t0(i14));
        int i15 = ave.eh;
        e5.d(ave.t0(i15), ave.t0(i15));
        e.d(ave.t0(i14), ave.t0(i14));
        f4.d(ave.t0(i14), ave.t0(i14));
        f5.d(ave.t0(i14), ave.t0(i14));
        f6.d(ave.t0(i14), ave.t0(i14));
        e2.d(ave.t0(i14), ave.t0(i14));
        if (this.S2 != null) {
            Z0();
        }
        if (c1()) {
            this.h2 = new fd5();
            VoIPService sharedInstance = VoIPService.getSharedInstance();
            this.h2.b((sharedInstance == null || (conferenceCall = sharedInstance.conference) == null) ? null : conferenceCall.getEmojis());
        }
        J1(false);
        this.G1.getTitleTextView().setOnClickListener(new gb5(this, b8));
        pv pvVar = new pv((byte) 24, (Context) launchActivity, (Object) this);
        this.d4 = pvVar;
        cc5 cc5Var = new cc5(this);
        this.C4 = cc5Var;
        final byte b9 = 0;
        pvVar.setClipToPadding(false);
        cc5Var.C = false;
        cc5Var.o = t43.f;
        cc5Var.d = (short) 350;
        cc5Var.c = (short) 350;
        cc5Var.e = (short) 350;
        pvVar.setItemAnimator(cc5Var);
        byte b10 = 1;
        pvVar.setOnScrollListener(new yb5(this, b10));
        pvVar.setClipChildren(false);
        l86 l86Var = new l86();
        l86Var.i1(0);
        pvVar.setLayoutManager(l86Var);
        wd5 wd5Var = new wd5(ed2Var, this.a, this);
        this.g4 = wd5Var;
        pvVar.setAdapter(wd5Var);
        wd5Var.F(pvVar, false);
        pvVar.setOnItemClickListener(new fb9(this) { // from class: hb5
            public final /* synthetic */ rd5 b;

            {
                this.b = this;
            }

            @Override // fb9
            public final void f(int i62, View view4) {
                byte b52 = b9;
                rd5 rd5Var = this.b;
                switch (b52) {
                    case 0:
                        vd5 vd5Var = (vd5) view4;
                        if (vd5Var.getVideoParticipant() != null) {
                            rd5Var.R0(vd5Var.getVideoParticipant());
                            break;
                        } else {
                            rd5Var.R0(new fd2(vd5Var.getParticipant(), false));
                            break;
                        }
                    default:
                        xd5 xd5Var = (xd5) view4;
                        if (xd5Var.getParticipant() != null) {
                            rd5Var.R0(xd5Var.getParticipant());
                            break;
                        }
                        break;
                }
            }
        });
        pvVar.setOnItemLongClickListener(new jb5(this, b9));
        pvVar.setVisibility(8);
        pvVar.i(new di3((byte) 6));
        dc5 dc5Var = new dc5(this, launchActivity, this.I1, pvVar, this.Q3, this.S2, this);
        this.S3 = dc5Var;
        dc5Var.setClipChildren(false);
        wd5Var.E(this.Q3, dc5Var);
        if (this.e4 != null) {
            this.f4.G(this.Q3, dc5Var);
        }
        ec5 ec5Var = new ec5(this, launchActivity);
        this.s4 = ec5Var;
        fc5 fc5Var = new fc5(this, launchActivity, this.G1, this.I1, ec5Var);
        this.k1 = fc5Var;
        fc5Var.setImagesLayerNum(ConnectionsManager.DEFAULT_DATACENTER_ID);
        fc5Var.setInvalidateWithParent(true);
        ec5Var.setProfileGalleryView(fc5Var);
        hc5 hc5Var = new hc5(this, launchActivity);
        this.r4 = hc5Var;
        hc5Var.setVisibility(8);
        fc5Var.setVisibility(0);
        fc5Var.b(new sw(this, b10));
        wb wbVar = new wb((byte) 16, launchActivity, this);
        this.T3 = wbVar;
        this.b.addView(dc5Var);
        dc5Var.addView(pvVar, g2i.d(-1, 80.0f, 80, 0.0f, 0.0f, 0.0f, 100.0f));
        this.n1.setWillNotDraw(false);
        View view4 = new View(launchActivity);
        this.y4 = view4;
        int[] iArr = this.B4;
        iArr[0] = this.N3;
        iArr[1] = 0;
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, this.B4);
        this.A4 = gradientDrawable;
        view4.setBackground(gradientDrawable);
        this.b.addView(view4, g2i.e(-1, 60, 83));
        View view5 = new View(launchActivity);
        this.z4 = view5;
        view5.setBackgroundColor(this.B4[0]);
        this.b.addView(view5, g2i.e(-1, 0, 83));
        ke5 ke5Var = new ke5(launchActivity);
        this.U1 = ke5Var;
        ke5Var.setDelegate(new ic5(this));
        ke5Var.setClickCellDelegate(new b93(this));
        ed2 ed2Var2 = this.S2;
        if (ed2Var2 != null) {
            ke5Var.J0(this.m1.a, ed2Var2.h(false));
        }
        this.b.addView(ke5Var, g2i.d(-1, -1.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        hc6 hc6Var = new hc6(launchActivity);
        this.j3 = hc6Var;
        hc6Var.setOnContentHeightChanged(new ib5(this, b10));
        this.b.addView(hc6Var, g2i.d(-1, -1.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        this.k3 = new ec6(new wb5(this));
        xo xoVar = new xo(launchActivity, false, true, true);
        this.E1 = xoVar;
        xoVar.setGravity(17);
        xoVar.setTextSize(pm.M(15.0f));
        xoVar.setTextColor(-1);
        xoVar.b(0.4f, 320L, t43.h);
        xoVar.setTypeface(pm.o());
        this.b.addView(this.n1);
        jc5 jc5Var = new jc5(this, launchActivity, this.D1, LaunchActivity.R(), this.K0);
        this.z1 = jc5Var;
        jc5Var.N = true;
        jc5Var.setFilters(new InputFilter[]{new InputFilter.LengthFilter(this.V1)});
        jc5Var.getEditText().setLinkTextColor(-11683585);
        jc5Var.setHint(rf6.L0(2131743341));
        jc5Var.getEditText().addTextChangedListener(new ez4(this, (byte) 3));
        jc5Var.v();
        kc5 kc5Var = new kc5(this, launchActivity);
        this.y1 = kc5Var;
        this.b.addView(kc5Var, g2i.c(-1.0f, -1));
        c6 c6Var = new c6(launchActivity, (byte) 19);
        this.x1 = c6Var;
        c6Var.addView(jc5Var, g2i.d(-1, -2.0f, 80, 0.0f, 0.0f, 48.0f, 0.0f));
        c6Var.addView(xoVar, g2i.d(52, 16.0f, 85, 0.0f, 0.0f, 0.0f, 32.0f));
        xoVar.setTranslationY(-pm.M(20.0f));
        this.b.addView(c6Var, g2i.e(-1, -2, 80));
        ImageView imageView2 = new ImageView(launchActivity);
        this.B1 = imageView2;
        int i16 = ave.c6;
        bwe.R(imageView2, ave.d0(O(i16), 1, -1), null, bwe.M(i16), this.K0);
        int i17 = ave.Z6;
        wue wueVar = this.K0;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        bwe.s(imageView2, i17, wueVar, mode);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView2.setScaleType(scaleType);
        imageView2.setImageResource(R.drawable.arrow_more);
        imageView2.setOnClickListener(new gb5(this, (byte) 5));
        ImageView imageView3 = new ImageView(launchActivity);
        this.A1 = imageView3;
        bwe.R(imageView3, ave.d0(O(i16), 1, -1), null, bwe.M(i16), this.K0);
        bwe.s(imageView3, ave.p6, this.K0, mode);
        imageView3.setScaleType(scaleType);
        imageView3.setImageResource(R.drawable.ic_send);
        imageView3.setOnClickListener(new gb5(this, (byte) 6));
        c6Var.addView(imageView2, g2i.e(48, 48, 85));
        c6Var.addView(imageView3, g2i.e(48, 48, 85));
        this.b.addView(wbVar);
        hc5Var.addView(fc5Var, g2i.c(-1.0f, -1));
        hc5Var.addView(ec5Var, g2i.d(-1, -1.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        this.b.addView(hc5Var, g2i.d(-1, -1.0f, 0, 14.0f, 14.0f, 14.0f, 14.0f));
        y0(false);
        this.H1.f();
        if (u5) {
            this.f4.I(this.e4, false);
        }
        this.B2 = this.H1.b();
        if (h4cVar != null) {
            TextView textView = new TextView(launchActivity);
            this.K1 = textView;
            textView.setGravity(17);
            textView.setTextColor(-8682615);
            textView.setTextSize(1, 14.0f);
            if (gd2.T(this.R2) && (iqbVar2 = this.R2) != null && !iqbVar2.megagroup) {
                textView.setTag(1);
            }
            this.b.addView(textView, g2i.d(-2, -2.0f, 81, 21.0f, 0.0f, 21.0f, 100.0f));
            vv7 vv7Var = new vv7(launchActivity);
            vv7Var.setTextColor(-1);
            vv7Var.setSelectorColor(-9598483);
            vv7Var.setTextOffset(pm.M(10.0f));
            vv7Var.setItemCount(5);
            mc5 mc5Var = new mc5(launchActivity);
            mc5Var.setItemCount(5);
            mc5Var.setTextColor(-1);
            mc5Var.setSelectorColor(-9598483);
            mc5Var.setTextOffset(-pm.M(10.0f));
            nc5 nc5Var = new nc5(launchActivity);
            nc5Var.setItemCount(5);
            nc5Var.setTextColor(-1);
            nc5Var.setSelectorColor(-9598483);
            nc5Var.setTextOffset(-pm.M(34.0f));
            w8 w8Var2 = new w8(launchActivity);
            this.L1 = w8Var2;
            w8Var2.setLines(1);
            w8Var2.setSingleLine(true);
            w8Var2.setEllipsize(TextUtils.TruncateAt.END);
            w8Var2.setGravity(17);
            w8Var2.setTextColor(-1);
            w8Var2.setTypeface(pm.o());
            w8Var2.setTextSize(1, 14.0f);
            this.b.addView(w8Var2, g2i.d(-1, 48.0f, 81, 21.0f, 0.0f, 21.0f, 20.5f));
            w8Var2.setOnClickListener(new lb5(this, vv7Var, mc5Var, nc5Var, iqbVar, l5Var, h4cVar2, (byte) 0));
            nj njVar = new nj(launchActivity, vv7Var, mc5Var, nc5Var, (byte) 7);
            launchActivity2 = launchActivity;
            this.J1 = njVar;
            njVar.setWeightSum(1.0f);
            njVar.setOrientation(0);
            this.b.addView(njVar, g2i.d(-1, 270.0f, 51, 0.0f, 50.0f, 0.0f, 0.0f));
            long currentTimeMillis = System.currentTimeMillis();
            Calendar calendar = Calendar.getInstance();
            calendar.setTimeInMillis(currentTimeMillis);
            int i18 = calendar.get(1);
            int i19 = calendar.get(6);
            njVar.addView(vv7Var, g2i.l(0.5f, 0, ws7.s4));
            vv7Var.setMinValue(0);
            vv7Var.setMaxValue(365);
            vv7Var.setWrapSelectorWheel(false);
            vv7Var.setFormatter(new jo0(currentTimeMillis, calendar, i18, (byte) 1));
            zu zuVar = new zu((Object) this, (Object) vv7Var, (Object) mc5Var, (Object) nc5Var, (byte) 12);
            vv7Var.setOnValueChangedListener(zuVar);
            mc5Var.setMinValue(0);
            mc5Var.setMaxValue(23);
            njVar.addView(mc5Var, g2i.l(0.2f, 0, ws7.s4));
            mc5Var.setFormatter(new c85((byte) 4));
            mc5Var.setOnValueChangedListener(zuVar);
            nc5Var.setMinValue(0);
            nc5Var.setMaxValue(59);
            nc5Var.setValue(0);
            nc5Var.setFormatter(new c85((byte) 5));
            njVar.addView(nc5Var, g2i.l(0.3f, 0, ws7.s4));
            nc5Var.setOnValueChangedListener(zuVar);
            calendar.setTimeInMillis(currentTimeMillis + 10800000);
            calendar.set(12, 0);
            calendar.set(13, 0);
            calendar.set(14, 0);
            int i20 = calendar.get(6);
            int i21 = calendar.get(12);
            int i22 = calendar.get(11);
            vv7Var.setValue(i19 != i20 ? 1 : 0);
            nc5Var.setValue(i21);
            mc5Var.setValue(i22);
            sk.g(w8Var2, textView, 0L, 604800L, 2, vv7Var, mc5Var, nc5Var);
        } else {
            launchActivity2 = launchActivity;
        }
        final byte b11 = 0;
        pc5 pc5Var = new pc5(this, (ViewGroup) getWindow().getDecorView(), this.b, b11);
        this.U3 = pc5Var;
        pc5Var.E = new gc5(this);
        fc5Var.setPinchToZoomHelper(pc5Var);
        this.q1.setOnClickListener(new View.OnClickListener(this) { // from class: mb5
            public final /* synthetic */ rd5 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view6) {
                byte b62 = b11;
                LaunchActivity launchActivity3 = launchActivity2;
                rd5 rd5Var = this.b;
                switch (b62) {
                    case 0:
                        LaunchActivity launchActivity4 = rd5Var.a2;
                        if (launchActivity4 != null && launchActivity4.checkSelfPermission("android.permission.CAMERA") != 0) {
                            rd5Var.a2.requestPermissions(new String[]{"android.permission.CAMERA"}, ws7.o1);
                            break;
                        } else if (VoIPService.getSharedInstance() != null) {
                            if (VoIPService.getSharedInstance().getVideoState(false) == 2) {
                                VoIPService.getSharedInstance().setVideoState(false, 0);
                                rd5Var.H1(true, false);
                                rd5Var.G1(false);
                                rd5Var.S2.B();
                                rd5Var.y0(true);
                                rd5Var.n1.requestLayout();
                                break;
                            } else {
                                rd5Var.b2[0].d(false, 1);
                                if (rd5Var.s2 == null) {
                                    VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                                    if (sharedInstance2 != null) {
                                        sharedInstance2.createCaptureDevice(false);
                                    }
                                    qc5 qc5Var = new qc5(rd5Var, launchActivity3, VoIPService.getSharedInstance().getVideoState(true) != 2);
                                    rd5Var.s2 = qc5Var;
                                    qc5Var.setBottomPadding(rd5Var.b.getPaddingBottom());
                                    rd5Var.c.addView(rd5Var.s2);
                                    if (sharedInstance2 != null && !sharedInstance2.isFrontFaceCamera()) {
                                        sharedInstance2.switchCamera();
                                        break;
                                    }
                                }
                            }
                        }
                        break;
                    default:
                        dc5 dc5Var2 = rd5Var.S3;
                        bt3 bt3Var = dc5Var2.l0;
                        if (dc5Var2.k0) {
                            pm.r(bt3Var);
                        }
                        pm.i3(bt3Var, 3000L);
                        dc5Var2.k0 = true;
                        ed2 ed2Var22 = rd5Var.S2;
                        if (ed2Var22 != null && !ed2Var22.k()) {
                            rd5Var.A1();
                            rd5.h1(launchActivity3, new ib5(rd5Var, (byte) 4), false, false);
                            break;
                        } else {
                            rd5Var.dismiss();
                            break;
                        }
                }
            }
        });
        F1(false);
        A1();
        G1(false);
        H1(false, false);
        q1(0.0f);
        I1();
        this.b.addView(new FrameLayout(launchActivity2), g2i.e(-1, ws7.d3, 87));
        this.t1.setOnClickListener(new gb5(this, (byte) 7));
        E0();
        u8i.a(this.q1);
        u8i.a(this.r1);
        u8i.a(this.o1);
        u8i.a(this.p1);
        u8i.a(this.u1);
        u8i.a(this.s1);
        u8i.a(this.t1);
        ViewGroup viewGroup2 = this.b;
        jb5 jb5Var = new jb5(this, (byte) 1);
        WeakHashMap weakHashMap = fqf.a;
        xpf.i(viewGroup2, jb5Var);
    }

    public static void O0(LaunchActivity launchActivity, l5 l5Var, iqb iqbVar, h4c h4cVar, boolean z, String str) {
        LaunchActivity launchActivity2;
        rd5 rd5Var;
        tyb tybVar;
        ed2 ed2Var;
        if (r5 == null && ev9.T0 == null) {
            if (h4cVar != null) {
                ed2 i1 = gg7.w1(l5Var.a).i1(iqbVar.id, false, null);
                if (i1 != null && (tybVar = i1.b) != null && tybVar.rtmp_stream && !i1.k()) {
                    return;
                }
                launchActivity2 = launchActivity;
                rd5 rd5Var2 = new rd5(launchActivity2, l5Var, i1, iqbVar, h4cVar, z, str);
                r5 = rd5Var2;
                rd5Var = rd5Var2;
            } else {
                if (VoIPService.getSharedInstance() == null || (ed2Var = VoIPService.getSharedInstance().groupCall) == null) {
                    return;
                }
                tyb tybVar2 = ed2Var.b;
                if (tybVar2 != null && tybVar2.rtmp_stream && !ed2Var.k()) {
                    if (ev9.T0 != null || launchActivity == null) {
                        return;
                    }
                    ev9 ev9Var = new ev9(launchActivity, l5Var, ed2Var, gg7.w1(l5Var.a).O0(Long.valueOf(ed2Var.c)));
                    ev9.T0 = ev9Var;
                    ev9Var.show();
                    return;
                }
                iqb O0 = gg7.w1(l5Var.a).O0(Long.valueOf(ed2Var.c));
                ed2Var.b(true);
                rd5Var = new rd5(launchActivity, l5Var, ed2Var, O0, null, z, str);
                r5 = rd5Var;
                launchActivity2 = launchActivity;
            }
            rd5Var.a2 = launchActivity2;
            pm.h3(new hp3((byte) 10));
        }
    }

    public static String S0(int i) {
        String str;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (i == 0) {
            return rf6.M0(2131742907, null);
        }
        if (i == 1) {
            return (sharedInstance == null || !sharedInstance.isHeadsetPlugged()) ? rf6.M0(2131742908, null) : rf6.M0(2131742909, null);
        }
        if (i != 2) {
            return null;
        }
        return (sharedInstance == null || (str = sharedInstance.currentBluetoothDeviceName) == null) ? rf6.M0(2131742911, null) : str;
    }

    public static String T0(int i) {
        String str;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        return i == 2 ? (sharedInstance == null || (str = sharedInstance.currentBluetoothDeviceName) == null) ? rf6.M0(2131742906, null) : rf6.a0(null, null, 2131742905, str) : i == 1 ? (sharedInstance == null || !sharedInstance.isHeadsetPlugged()) ? rf6.M0(2131742903, null) : rf6.M0(2131742904, null) : rf6.M0(2131742902, null);
    }

    public static String X0() {
        return pz3.h[(int) Math.floor(Math.random() * 8.0d)][(int) Math.floor(Math.random() * r0.length)];
    }

    public static boolean d1(int i) {
        return i == 2 || i == 4 || i == 5 || i == 6 || i == 7;
    }

    public static void h1(Context context, Runnable runnable, boolean z, boolean z2) {
        tyb tybVar;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            iqb chat = sharedInstance.getChat();
            ed2 ed2Var = sharedInstance.groupCall;
            long selfId = sharedInstance.getSelfId();
            if (z2 || !gd2.w(14, chat)) {
                m1(ed2Var, false, selfId, runnable);
                return;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
            boolean isConference = sharedInstance.isConference();
            bf bfVar = alertDialog$Builder.a;
            if (isConference) {
                bfVar.V = rf6.M0(2131742876, null);
                bfVar.X = rf6.M0(2131742877, null);
            } else if (gd2.W(chat)) {
                bfVar.V = rf6.M0(2131742879, null);
                bfVar.X = rf6.M0(2131742880, null);
            } else {
                bfVar.V = rf6.M0(2131742769, null);
                bfVar.X = rf6.M0(2131742770, null);
            }
            sharedInstance.getAccount();
            bh2[] bh2VarArr = new bh2[1];
            LinearLayout j = dd8.j(context, 1);
            if (!sharedInstance.isConference() || (ed2Var != null && (tybVar = ed2Var.b) != null && tybVar.creator)) {
                bh2 bh2Var = new bh2(context, 1);
                bh2VarArr[0] = bh2Var;
                bh2Var.setBackground(ave.L0(false));
                if (z) {
                    bh2VarArr[0].setTextColor(ave.v0(null, ave.d5, false));
                } else {
                    bh2VarArr[0].setTextColor(ave.v0(null, ave.Qg, false));
                    CheckBoxSquare checkBoxSquare = (CheckBoxSquare) bh2VarArr[0].getCheckBoxView();
                    int i = ave.ah;
                    int i2 = ave.Yg;
                    int i3 = ave.Wg;
                    checkBoxSquare.s = i;
                    checkBoxSquare.w = i2;
                    checkBoxSquare.x = i3;
                    checkBoxSquare.invalidate();
                }
                bh2VarArr[0].setTag(0);
                if (sharedInstance.isConference()) {
                    bh2VarArr[0].e(rf6.M0(2131742878, null), "", false, false, false);
                } else if (gd2.W(chat)) {
                    bh2VarArr[0].e(rf6.M0(2131742881, null), "", false, false, false);
                } else {
                    bh2VarArr[0].e(rf6.M0(2131742771, null), "", false, false, false);
                }
                bh2VarArr[0].setPadding(rf6.a0 ? pm.M(16.0f) : pm.M(8.0f), 0, rf6.a0 ? pm.M(8.0f) : pm.M(16.0f), 0);
                j.addView(bh2VarArr[0], g2i.o(-1, -2));
                bh2VarArr[0].setOnClickListener(new ui(bh2VarArr, (byte) 2));
            }
            alertDialog$Builder.n(j);
            bfVar.M = ave.Yg;
            alertDialog$Builder.j(rf6.M0(2131742772, null), new bo1((Object) ed2Var, (Object) bh2VarArr, selfId, (Object) runnable, (byte) 4));
            alertDialog$Builder.g(rf6.M0(2131752532, null), null);
            if (z) {
                bfVar.Q0 = false;
            }
            if (z) {
                if (Build.VERSION.SDK_INT >= 26) {
                    bfVar.getWindow().setType(2038);
                } else {
                    bfVar.getWindow().setType(2003);
                }
                bfVar.getWindow().clearFlags(2);
            }
            if (!z) {
                bfVar.k(ave.v0(null, ave.dh, false));
            }
            bfVar.show();
            if (z) {
                return;
            }
            TextView textView = (TextView) bfVar.d(-1);
            if (textView != null) {
                bwe.X(textView, ave.eh, null);
            }
            bfVar.p(ave.v0(null, ave.Qg, false));
        }
    }

    public static void m1(ed2 ed2Var, boolean z, long j, Runnable runnable) {
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().hangUp(z ? 1 : 0);
        }
        if (ed2Var != null) {
            ArrayList arrayList = ed2Var.f;
            ArrayList arrayList2 = ed2Var.e;
            xyb xybVar = (xyb) ed2Var.d.f(j);
            if (xybVar != null) {
                ed2Var.d.e(j);
                arrayList2.remove(xybVar);
                ed2Var.g.remove(xybVar);
                int i = 0;
                while (i < arrayList.size()) {
                    if (z77.G1(((fd2) arrayList.get(i)).a.peer) == z77.G1(xybVar.peer)) {
                        arrayList.remove(i);
                        i--;
                    }
                    i++;
                }
                tyb tybVar = ed2Var.b;
                tybVar.participants_count--;
            }
            for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                xyb xybVar2 = (xyb) arrayList2.get(i2);
                xybVar2.lastActiveDate = xybVar2.lastSpeakTime;
            }
        }
        if (runnable != null) {
            runnable.run();
        }
        ws7.e().k(ws7.w2, new Object[0]);
    }

    public static void v1(c8 c8Var, int i) {
        if (c8Var != null) {
            c8Var.d(i, i);
            if (c8Var.getRightIcon() != null) {
                c8Var.getRightIcon().setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN));
            }
        }
    }

    @Override // sy0
    public final boolean A() {
        return !this.S3.b;
    }

    public final int A0() {
        mx mxVar = this.I1;
        int childCount = mxVar.getChildCount();
        int i = ConnectionsManager.DEFAULT_DATACENTER_ID;
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = mxVar.getChildAt(i2);
            if (RecyclerView.U(childAt) >= 0) {
                i = Math.min(i, childAt.getTop());
            }
        }
        return i;
    }

    public final void A1() {
        ed2 ed2Var;
        tyb tybVar;
        tyb tybVar2;
        iqb iqbVar;
        iqb iqbVar2;
        ed2 ed2Var2 = this.S2;
        t7 t7Var = this.a3;
        t7 t7Var2 = this.c3;
        if (ed2Var2 == null || ed2Var2.k()) {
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
        l5 l5Var = this.m1;
        iqb O0 = gg7.w1(l5Var.a).O0(Long.valueOf(V0()));
        if (O0 != null) {
            this.R2 = O0;
        }
        boolean y = gd2.y(3, this.R2);
        c8 c8Var = this.d3;
        if (y || (((!gd2.T(this.R2) || ((iqbVar2 = this.R2) != null && iqbVar2.megagroup)) && (gd2.t0(this.R2) || gd2.y(3, this.R2))) || (gd2.T(this.R2) && (iqbVar = this.R2) != null && !iqbVar.megagroup && gd2.t0(iqbVar)))) {
            c8Var.setVisibility(0);
        } else {
            c8Var.setVisibility(8);
        }
        ed2 ed2Var3 = this.S2;
        c8 c8Var2 = this.s3;
        c8 c8Var3 = this.r3;
        if (ed2Var3 == null || (tybVar2 = ed2Var3.b) == null || !tybVar2.can_change_messages_enabled) {
            c8Var3.setVisibility(8);
            c8Var2.setVisibility(8);
        } else {
            c8Var3.setVisibility(tybVar2.messages_enabled ? 8 : 0);
            c8Var2.setVisibility(this.S2.b.messages_enabled ? 0 : 8);
        }
        xyb xybVar = (xyb) this.S2.d.f(z77.G1(this.t2));
        ed2 ed2Var4 = this.S2;
        c8 c8Var4 = this.g3;
        if (ed2Var4 == null || ed2Var4.k() || !(xybVar == null || xybVar.can_self_unmute || !xybVar.muted)) {
            c8Var4.setVisibility(8);
        } else {
            c8Var4.setVisibility(0);
        }
        c8Var4.setIcon(oia.E0 ? R.drawable.msg_noise_on : R.drawable.msg_noise_off);
        c8Var4.setSubtext(rf6.M0(oia.E0 ? 2131742688 : 2131742689, null));
        ed2 ed2Var5 = this.S2;
        int i = (ed2Var5 == null || ed2Var5.k() || !DictationAsr.a0()) ? 8 : 0;
        c8 c8Var5 = this.h3;
        c8Var5.setVisibility(i);
        boolean a = ec6.a();
        this.i3.a(a, false);
        c8Var5.setSubtext(rf6.M0(a ? 2131744728 : 2131744729, null));
        C1();
        boolean B0 = B0();
        c8 c8Var6 = this.q3;
        c8 c8Var7 = this.e3;
        c8 c8Var8 = this.m3;
        c8 c8Var9 = this.n3;
        if (B0) {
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
            nd5 nd5Var = this.V2;
            nd5Var.f = z;
            nd5Var.d = 1.0f;
            nd5Var.invalidateSelf();
            boolean z2 = this.S2.w;
            ib5 ib5Var = this.w3;
            if (z2) {
                if (ib5Var == null) {
                    ib5 ib5Var2 = new ib5(this, (byte) 5);
                    this.w3 = ib5Var2;
                    pm.i3(ib5Var2, 1000L);
                }
                c8Var8.setText(rf6.M0(2131742731, null));
            } else {
                if (ib5Var != null) {
                    pm.r(ib5Var);
                    this.w3 = null;
                }
                c8Var8.setText(rf6.M0(2131742756, null));
            }
            if (VoIPService.getSharedInstance() == null || VoIPService.getSharedInstance().getVideoState(true) != 2) {
                c8Var9.k(rf6.M0(2131742844, null), R.drawable.msg_screencast, null);
            } else {
                c8Var9.k(rf6.M0(2131742842, null), R.drawable.msg_screencast_off, null);
            }
            E1();
        } else {
            boolean z3 = (xybVar == null || xybVar.can_self_unmute || !xybVar.muted || B0()) ? false : true;
            boolean z4 = VoIPService.getSharedInstance() != null && VoIPService.getSharedInstance().getVideoState(true) == 2;
            if (z3 || (!(this.S2.c() || z4) || this.S2.k())) {
                t7Var2.setVisibility(8);
                c8Var9.setVisibility(8);
            } else if (z4) {
                t7Var2.setVisibility(8);
                c8Var9.setVisibility(0);
                c8Var9.k(rf6.M0(2131742842, null), R.drawable.msg_screencast_off, null);
                c8Var9.setContentDescription(rf6.M0(2131742842, null));
            } else {
                c8Var9.k(rf6.M0(2131742844, null), R.drawable.msg_screencast, null);
                c8Var9.setContentDescription(rf6.M0(2131742844, null));
                t7Var2.setVisibility(8);
                c8Var9.setVisibility(0);
            }
            c8Var6.setVisibility(8);
            c8Var7.setVisibility(8);
            c8Var8.setVisibility(8);
        }
        boolean B02 = B0();
        c8 c8Var10 = this.l3;
        if (B02 && this.S2.b.can_change_join_muted && !c1()) {
            c8Var10.setVisibility(0);
        } else {
            c8Var10.setVisibility(8);
        }
        t7Var.R(4, (c1() && ((ed2Var = this.S2) == null || (tybVar = ed2Var.b) == null || !tybVar.creator)) ? false : true);
        this.f3.setVisibility(0);
        int visibility = c8Var7.getVisibility();
        TextView textView = this.u3;
        if (visibility == 0 || c8Var10.getVisibility() == 0 || c8Var.getVisibility() == 0 || c8Var9.getVisibility() == 0 || c8Var8.getVisibility() == 0 || c8Var6.getVisibility() == 0) {
            textView.setVisibility(0);
        } else {
            textView.setVisibility(8);
        }
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        m5 m5Var = this.c2;
        if (((sharedInstance == null || !VoIPService.getSharedInstance().hasFewPeers) && !this.T2) || e1() || this.t2 == null) {
            m5Var.setVisibility(8);
        } else {
            m5Var.setVisibility(0);
            long G1 = z77.G1(this.t2);
            boolean D = nth.D(G1);
            int i2 = l5Var.a;
            m5Var.setObject(D ? gg7.w1(i2).b2(Long.valueOf(G1)) : gg7.w1(i2).O0(Long.valueOf(-G1)));
        }
        iqb iqbVar3 = this.R2;
        if (iqbVar3 == null || gd2.W(iqbVar3) || !e1() || c8Var.getVisibility() != 8) {
            t7Var.setVisibility(0);
        } else {
            t7Var.setVisibility(8);
        }
        LinearLayout linearLayout = this.Z2;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) linearLayout.getLayoutParams();
        if (layoutParams.rightMargin != pm.M(96.0f)) {
            layoutParams.rightMargin = pm.M(96.0f);
            linearLayout.requestLayout();
        }
        ((FrameLayout.LayoutParams) this.t3.getLayoutParams()).rightMargin = 0;
        this.G1.setTitleRightMargin(pm.M(48.0f) << 1);
    }

    public final boolean B0() {
        tyb tybVar;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance == null || !sharedInstance.isConference()) {
            return gd2.w(14, this.R2);
        }
        ed2 ed2Var = this.S2;
        return (ed2Var == null || (tybVar = ed2Var.b) == null || !tybVar.creator) ? false : true;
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
        mx mxVar = this.I1;
        int childCount = mxVar.getChildCount();
        float f = 2.1474836E9f;
        for (int i = 0; i < childCount; i++) {
            if (RecyclerView.U(mxVar.getChildAt(i)) >= 0) {
                f = Math.min(f, r7.getTop());
            }
        }
        if (f < 0.0f || f == 2.1474836E9f) {
            f = childCount != 0 ? 0.0f : mxVar.getPaddingTop();
        }
        boolean z = f <= ((float) (a.getCurrentActionBarHeight() - pm.M(14.0f)));
        float M = f + pm.M(14.0f) + a.getCurrentActionBarHeight();
        pz0 pz0Var = this.G1;
        Object tag = pz0Var.getTag();
        if (z) {
            if (tag == null) {
                num = 1;
                pz0Var.setTag(num);
                animatorSet = this.Z1;
                if (animatorSet != null) {
                    animatorSet.cancel();
                    this.Z1 = null;
                }
                v0(pz0Var.getTag() != null);
                ViewPropertyAnimator duration = pz0Var.getBackButton().animate().scaleX(!z ? 1.0f : 0.9f).scaleY(z ? 1.0f : 0.9f).translationX(!z ? 0.0f : -pm.M(14.0f)).setDuration(300L);
                t43 t43Var = t43.f;
                duration.setInterpolator(t43Var).start();
                pz0Var.getTitleTextView().animate().translationY(!z ? 0.0f : pm.M(23.0f)).setDuration(300L).setInterpolator(t43Var).start();
                objectAnimator = this.I4;
                if (objectAnimator != null) {
                    objectAnimator.removeAllListeners();
                    this.I4.cancel();
                }
                kpa subtitleTextView = pz0Var.getSubtitleTextView();
                Property property = View.TRANSLATION_Y;
                byte b = 2;
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(subtitleTextView, (Property<kpa, Float>) property, pz0Var.getSubtitleTextView().getTranslationY(), !z ? 0.0f : pm.M(20.0f));
                this.I4 = ofFloat;
                ofFloat.setDuration(300L);
                this.I4.setInterpolator(t43Var);
                this.I4.addListener(new ij4(this, z, (byte) 3));
                this.I4.start();
                objectAnimator2 = this.J4;
                if (objectAnimator2 != null) {
                    objectAnimator2.cancel();
                }
                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(pz0Var.getAdditionalSubtitleTextView(), (Property<kpa, Float>) property, !z ? 0.0f : pm.M(20.0f));
                this.J4 = ofFloat2;
                ofFloat2.setDuration(300L);
                this.J4.setInterpolator(t43Var);
                this.J4.start();
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.Z1 = animatorSet2;
                animatorSet2.setDuration(140L);
                AnimatorSet animatorSet3 = this.Z1;
                Property property2 = View.ALPHA;
                animatorSet3.playTogether(ObjectAnimator.ofFloat(pz0Var, (Property<pz0, Float>) property2, !z ? 1.0f : 0.0f), ObjectAnimator.ofFloat(this.F1, (Property<b72, Float>) property2, !z ? 1.0f : 0.0f), ObjectAnimator.ofFloat(this.Y1, (Property<View, Float>) property2, !z ? 1.0f : 0.0f));
                this.Z1.addListener(new oc5(this, b));
                this.Z1.start();
                this.S3.w.setClickable(z || t5);
            }
        } else if (tag != null) {
            num = null;
            pz0Var.setTag(num);
            animatorSet = this.Z1;
            if (animatorSet != null) {
            }
            v0(pz0Var.getTag() != null);
            ViewPropertyAnimator duration2 = pz0Var.getBackButton().animate().scaleX(!z ? 1.0f : 0.9f).scaleY(z ? 1.0f : 0.9f).translationX(!z ? 0.0f : -pm.M(14.0f)).setDuration(300L);
            t43 t43Var2 = t43.f;
            duration2.setInterpolator(t43Var2).start();
            pz0Var.getTitleTextView().animate().translationY(!z ? 0.0f : pm.M(23.0f)).setDuration(300L).setInterpolator(t43Var2).start();
            objectAnimator = this.I4;
            if (objectAnimator != null) {
            }
            kpa subtitleTextView2 = pz0Var.getSubtitleTextView();
            Property property3 = View.TRANSLATION_Y;
            byte b2 = 2;
            ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(subtitleTextView2, (Property<kpa, Float>) property3, pz0Var.getSubtitleTextView().getTranslationY(), !z ? 0.0f : pm.M(20.0f));
            this.I4 = ofFloat3;
            ofFloat3.setDuration(300L);
            this.I4.setInterpolator(t43Var2);
            this.I4.addListener(new ij4(this, z, (byte) 3));
            this.I4.start();
            objectAnimator2 = this.J4;
            if (objectAnimator2 != null) {
            }
            ObjectAnimator ofFloat22 = ObjectAnimator.ofFloat(pz0Var.getAdditionalSubtitleTextView(), (Property<kpa, Float>) property3, !z ? 0.0f : pm.M(20.0f));
            this.J4 = ofFloat22;
            ofFloat22.setDuration(300L);
            this.J4.setInterpolator(t43Var2);
            this.J4.start();
            AnimatorSet animatorSet22 = new AnimatorSet();
            this.Z1 = animatorSet22;
            animatorSet22.setDuration(140L);
            AnimatorSet animatorSet32 = this.Z1;
            Property property22 = View.ALPHA;
            animatorSet32.playTogether(ObjectAnimator.ofFloat(pz0Var, (Property<pz0, Float>) property22, !z ? 1.0f : 0.0f), ObjectAnimator.ofFloat(this.F1, (Property<b72, Float>) property22, !z ? 1.0f : 0.0f), ObjectAnimator.ofFloat(this.Y1, (Property<View, Float>) property22, !z ? 1.0f : 0.0f));
            this.Z1.addListener(new oc5(this, b2));
            this.Z1.start();
            this.S3.w.setClickable(z || t5);
        }
        if (this.r2 != M) {
            u1(M);
        }
    }

    @Override // sy0
    public final void C() {
        LaunchActivity launchActivity;
        ed2 ed2Var;
        ed2 ed2Var2;
        tyb tybVar;
        ArrayList arrayList = this.Q3;
        ArrayList arrayList2 = this.R3;
        dc5 dc5Var = this.S3;
        if (dc5Var != null) {
            if (this.h4 != null) {
                this.I1.getViewTreeObserver().removeOnPreDrawListener(this.h4);
                this.h4 = null;
            }
            arrayList2.clear();
            arrayList2.addAll(arrayList);
            for (int i = 0; i < arrayList2.size(); i++) {
                ((qe5) arrayList2.get(i)).f();
                dc5Var.removeView((View) arrayList2.get(i));
                ((qe5) arrayList2.get(i)).e();
                ((qe5) arrayList2.get(i)).b(true);
            }
            arrayList.clear();
            if (dc5Var.getParent() != null) {
                arrayList.clear();
                this.b.removeView(dc5Var);
            }
        }
        ec6 ec6Var = this.k3;
        if (ec6Var.d) {
            ec6Var.d = false;
            Thread thread = ec6Var.e;
            if (thread != null) {
                thread.interrupt();
                ec6Var.e = null;
            }
            try {
                NativeInstance.setIncomingAudioCapture(false);
            } catch (Throwable unused) {
            }
        }
        super.C();
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().unregisterStateListener(this);
            VoIPService.getSharedInstance().setSinks(null, null);
        }
        if (r5 == this) {
            r5 = null;
        }
        s5 = false;
        VoIPService.audioLevelsCallback = null;
        we5.k(getContext());
        ed2 ed2Var3 = this.S2;
        if (ed2Var3 != null) {
            ArrayList arrayList3 = ed2Var3.e;
            for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                ((xyb) arrayList3.get(i2)).hasCameraFrame = 0;
                ((xyb) arrayList3.get(i2)).hasPresentationFrame = 0;
                ((xyb) arrayList3.get(i2)).videoIndex = 0;
            }
            ed2Var3.B();
        }
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().clearRemoteSinks();
        }
        if (!this.n2 || (launchActivity = this.a2) == null || launchActivity.isFinishing() || (ed2Var = this.S2) == null) {
            return;
        }
        LaunchActivity launchActivity2 = this.a2;
        l5 l5Var = this.m1;
        long j = ed2Var.b.id;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance == null || (ed2Var2 = sharedInstance.groupCall) == null || (tybVar = ed2Var2.b) == null || tybVar.id != j) {
            ws7.e().a(new wc5(j, launchActivity2, l5Var), ws7.w2);
        } else {
            O0(launchActivity2, l5Var, null, null, false, null);
        }
    }

    public final void C0() {
        if (this.J3) {
            this.J3 = false;
            pm.r(this.p4);
        }
        if (this.K3) {
            this.K3 = false;
            MotionEvent obtain = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
            this.u1.onTouchEvent(obtain);
            obtain.recycle();
        }
    }

    public final void C1() {
        boolean z;
        ed2 ed2Var;
        if (this.k3 != null) {
            int i = 0;
            boolean z2 = ec6.a() && (ed2Var = this.S2) != null && !ed2Var.k() && r5 == this;
            ec6 ec6Var = this.k3;
            if (!z2) {
                if (ec6Var.d) {
                    ec6 ec6Var2 = this.k3;
                    if (ec6Var2.d) {
                        ec6Var2.d = false;
                        Thread thread = ec6Var2.e;
                        if (thread != null) {
                            thread.interrupt();
                            ec6Var2.e = null;
                        }
                        try {
                            NativeInstance.setIncomingAudioCapture(false);
                        } catch (Throwable unused) {
                        }
                    }
                    hc6 hc6Var = this.j3;
                    hc6Var.getClass();
                    ArrayList arrayList = new ArrayList(hc6Var.a);
                    int size = arrayList.size();
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        gc6 gc6Var = (gc6) obj;
                        hc6Var.a.remove(gc6Var);
                        hc6Var.removeView(gc6Var);
                    }
                    return;
                }
                return;
            }
            if (ec6Var.d) {
                return;
            }
            final ec6 ec6Var3 = this.k3;
            Context context = getContext();
            int i2 = this.m1.a;
            iqb iqbVar = this.R2;
            long j = iqbVar != null ? -iqbVar.id : 0L;
            if (ec6Var3.d) {
                return;
            }
            ec6Var3.d = true;
            final oh2 w0 = DictationAsr.w0(dp3.f(context, i2, j));
            boolean M = DictationAsr.M();
            ec6Var3.c = M;
            if (M) {
                ExecutorService executorService = DictationLid.a;
                if (DictationAsr.R()) {
                    io3[] k0 = DictationAsr.k0();
                    int length = k0.length;
                    int i3 = 0;
                    while (true) {
                        if (i3 >= length) {
                            z = false;
                            break;
                        }
                        io3 io3Var = k0[i3];
                        if (DictationAsr.N(io3Var) && DictationAsr.V(io3Var)) {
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
            dd8.q(ec6Var3.c ? ", tinylid" : "", sb);
            DictationAsr.O0((io3) w0.b, false, new jo3() { // from class: bc6
                @Override // jo3
                public final void a(boolean z3) {
                    ec6 ec6Var4 = ec6.this;
                    oh2 oh2Var = w0;
                    if (ec6Var4.d) {
                        if (!z3) {
                            ec6Var4.d = false;
                            return;
                        }
                        NativeInstance.setIncomingAudioCapture(true);
                        Thread thread2 = new Thread(new b36(ec6Var4, oh2Var, (byte) 18), "LiveCaptions");
                        ec6Var4.e = thread2;
                        thread2.start();
                    }
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001d  */
    /* JADX WARN: Removed duplicated region for block: B:13:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void D0() {
        boolean z;
        if (!this.Q4) {
            wb wbVar = this.T3;
            if (wbVar.getVisibility() == 0 && wbVar.getAlpha() == 1.0f) {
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
        qd5[] qd5VarArr;
        boolean z3;
        qd5 qd5Var;
        qd5 qd5Var2;
        boolean z4;
        boolean z5;
        int i2;
        if (!e1() && this.y3 == i && z) {
            return;
        }
        String str2 = "";
        a79 a79Var = this.C2;
        if (i == 7) {
            M0 = rf6.M0(2131742801, null);
            L5 = a79Var.L(ws7.f3);
        } else {
            if (i != 6) {
                if (i != 5) {
                    if (i == 0) {
                        M0 = rf6.M0(2131742725, null);
                        str2 = rf6.M0(2131742709, null);
                        byte b2 = this.y3;
                        if (b2 == 3) {
                            int i3 = a79Var.f;
                            L3 = (i3 == 136 || i3 == 173 || i3 == 274 || i3 == 311) ? a79Var.L(99) : false;
                        } else if (b2 == 5) {
                            L3 = a79Var.L(404);
                        } else if (b2 == 7) {
                            L3 = a79Var.L(376);
                        } else if (b2 == 6) {
                            L3 = a79Var.L(ws7.M3);
                        } else if (b2 == 2) {
                            L4 = a79Var.L(36);
                        } else {
                            L3 = a79Var.L(99);
                        }
                    } else if (i == 1) {
                        M0 = rf6.M0(c1() ? 2131742640 : 2131742639, null);
                        L3 = a79Var.L(this.y3 == 4 ? 99 : 69);
                    } else if (c1() && i == 2) {
                        M0 = rf6.M0(2131742699, null);
                        L3 = a79Var.L(99);
                    } else {
                        if (i != 4) {
                            xyb xybVar = (xyb) this.S2.d.f(z77.G1(this.t2));
                            boolean z6 = (xybVar == null || xybVar.can_self_unmute || !xybVar.muted || B0()) ? false : true;
                            byte b3 = this.y3;
                            if (z6) {
                                L2 = b3 == 7 ? a79Var.L(ws7.h5) : b3 == 6 ? a79Var.L(ws7.w4) : b3 == 1 ? a79Var.L(ws7.C2) : a79Var.L(136);
                            } else if (b3 == 5) {
                                L2 = a79Var.L(404);
                            } else if (b3 == 7) {
                                L2 = a79Var.L(376);
                            } else {
                                if (b3 != 6) {
                                    L = (b3 == 2 || b3 == 4) ? a79Var.L(36) : a79Var.L(99);
                                    if (i != 3) {
                                        M0 = rf6.M0(2131751732, null);
                                    } else {
                                        M0 = rf6.M0(2131742699, null);
                                        str2 = rf6.M0(2131742698, null);
                                    }
                                    z2 = z6;
                                    str = str2;
                                    String o = !TextUtils.isEmpty(str) ? zo6.o(M0, " ", str) : M0;
                                    kvf kvfVar = this.u1;
                                    kvfVar.setContentDescription(o);
                                    kvfVar.c(0, 0, 0, 1.0f, true, M0, false, z);
                                    aj1 aj1Var = this.v1;
                                    if (z) {
                                        if (L) {
                                            if (i == 5) {
                                                a79Var.I(376);
                                            } else if (i == 7) {
                                                a79Var.I(ws7.C2);
                                            } else if (i == 6) {
                                                a79Var.I(ws7.h5);
                                            } else if (i == 0) {
                                                byte b4 = this.y3;
                                                if (b4 == 5) {
                                                    a79Var.I(376);
                                                } else if (b4 == 7) {
                                                    a79Var.I(ws7.O5);
                                                } else if (b4 == 6) {
                                                    a79Var.I(ws7.f3);
                                                } else if (b4 == 2) {
                                                    a79Var.I(0);
                                                    i2 = 0;
                                                    aj1Var.d();
                                                    aj1Var.setVisibility(i2);
                                                    this.y3 = i;
                                                } else {
                                                    a79Var.I(69);
                                                }
                                            } else {
                                                if (i == 1 || (this.y3 == 2 && c1())) {
                                                    i2 = 0;
                                                    a79Var.I(this.y3 != 4 ? 36 : 69);
                                                } else if (i == 4) {
                                                    a79Var.I(99);
                                                } else {
                                                    byte b5 = this.y3;
                                                    if (z2) {
                                                        if (b5 == 7) {
                                                            a79Var.I(ws7.w4);
                                                        } else if (b5 == 6) {
                                                            a79Var.I(ws7.M3);
                                                        } else if (b5 == 1) {
                                                            a79Var.I(136);
                                                        } else {
                                                            a79Var.I(99);
                                                        }
                                                    } else if (b5 == 5) {
                                                        a79Var.I(376);
                                                    } else if (b5 == 7) {
                                                        a79Var.I(ws7.O5);
                                                    } else if (b5 == 6) {
                                                        a79Var.I(ws7.f3);
                                                    } else if (b5 == 2 || b5 == 4) {
                                                        i2 = 0;
                                                        a79Var.I(0);
                                                    } else {
                                                        a79Var.I(69);
                                                    }
                                                }
                                                aj1Var.d();
                                                aj1Var.setVisibility(i2);
                                                this.y3 = i;
                                            }
                                        }
                                        i2 = 0;
                                        aj1Var.d();
                                        aj1Var.setVisibility(i2);
                                        this.y3 = i;
                                    } else {
                                        this.y3 = i;
                                        a79Var.J(a79Var.f - 1, false, true);
                                        aj1Var.setVisibility(0);
                                    }
                                    kvfVar.invalidate();
                                    b = this.y3;
                                    qd5VarArr = this.C3;
                                    if (qd5VarArr[b] == null) {
                                        qd5VarArr[b] = new qd5(b);
                                        byte b6 = this.y3;
                                        if (b6 == 3) {
                                            qd5VarArr[b6].g = null;
                                        } else {
                                            boolean d1 = d1(b6);
                                            byte b7 = this.y3;
                                            if (d1) {
                                                qd5VarArr[b7].g = new LinearGradient(0.0f, 400.0f, 400.0f, 0.0f, new int[]{ave.v0(null, ave.Rh, false), ave.v0(null, ave.Th, false), ave.v0(null, ave.Sh, false)}, (float[]) null, Shader.TileMode.CLAMP);
                                            } else {
                                                if (b7 != 1) {
                                                    qd5 qd5Var3 = qd5VarArr[b7];
                                                    z3 = false;
                                                    qd5Var3.g = new RadialGradient(200.0f, 200.0f, 200.0f, new int[]{ave.v0(null, ave.sh, false), ave.v0(null, ave.rh, false)}, (float[]) null, Shader.TileMode.CLAMP);
                                                    qd5Var = qd5VarArr[this.y3];
                                                    qd5Var2 = this.F3;
                                                    if (qd5Var == qd5Var2) {
                                                        this.E3 = qd5Var2;
                                                        this.F3 = qd5Var;
                                                        if (qd5Var2 == null || !z) {
                                                            this.D3 = 1.0f;
                                                            this.E3 = null;
                                                        } else {
                                                            this.D3 = 0.0f;
                                                        }
                                                    } else {
                                                        qd5Var = qd5Var2;
                                                    }
                                                    if (!z) {
                                                        if (qd5Var != null) {
                                                            byte b8 = qd5Var.i;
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
                                                qd5VarArr[b7].g = new RadialGradient(200.0f, 200.0f, 200.0f, new int[]{ave.v0(null, ave.oh, false), ave.v0(null, ave.qh, false)}, (float[]) null, Shader.TileMode.CLAMP);
                                            }
                                        }
                                    }
                                    z3 = false;
                                    qd5Var = qd5VarArr[this.y3];
                                    qd5Var2 = this.F3;
                                    if (qd5Var == qd5Var2) {
                                    }
                                    if (!z) {
                                    }
                                    this.n1.invalidate();
                                }
                                L2 = a79Var.L(ws7.M3);
                            }
                            L = L2;
                            if (i != 3) {
                            }
                            z2 = z6;
                            str = str2;
                            if (!TextUtils.isEmpty(str)) {
                            }
                            kvf kvfVar2 = this.u1;
                            kvfVar2.setContentDescription(o);
                            kvfVar2.c(0, 0, 0, 1.0f, true, M0, false, z);
                            aj1 aj1Var2 = this.v1;
                            if (z) {
                            }
                            kvfVar2.invalidate();
                            b = this.y3;
                            qd5VarArr = this.C3;
                            if (qd5VarArr[b] == null) {
                            }
                            z3 = false;
                            qd5Var = qd5VarArr[this.y3];
                            qd5Var2 = this.F3;
                            if (qd5Var == qd5Var2) {
                            }
                            if (!z) {
                            }
                            this.n1.invalidate();
                        }
                        M0 = rf6.M0(2131742695, null);
                        str2 = rf6.M0(2131742696, null);
                        L3 = a79Var.L(136);
                    }
                    L = L3;
                    str = str2;
                    z2 = false;
                    if (!TextUtils.isEmpty(str)) {
                    }
                    kvf kvfVar22 = this.u1;
                    kvfVar22.setContentDescription(o);
                    kvfVar22.c(0, 0, 0, 1.0f, true, M0, false, z);
                    aj1 aj1Var22 = this.v1;
                    if (z) {
                    }
                    kvfVar22.invalidate();
                    b = this.y3;
                    qd5VarArr = this.C3;
                    if (qd5VarArr[b] == null) {
                    }
                    z3 = false;
                    qd5Var = qd5VarArr[this.y3];
                    qd5Var2 = this.F3;
                    if (qd5Var == qd5Var2) {
                    }
                    if (!z) {
                    }
                    this.n1.invalidate();
                }
                M0 = rf6.M0(2131742738, null);
                L4 = a79Var.L(377);
                L = L4;
                str = str2;
                z2 = false;
                if (!TextUtils.isEmpty(str)) {
                }
                kvf kvfVar222 = this.u1;
                kvfVar222.setContentDescription(o);
                kvfVar222.c(0, 0, 0, 1.0f, true, M0, false, z);
                aj1 aj1Var222 = this.v1;
                if (z) {
                }
                kvfVar222.invalidate();
                b = this.y3;
                qd5VarArr = this.C3;
                if (qd5VarArr[b] == null) {
                }
                z3 = false;
                qd5Var = qd5VarArr[this.y3];
                qd5Var2 = this.F3;
                if (qd5Var == qd5Var2) {
                }
                if (!z) {
                }
                this.n1.invalidate();
            }
            M0 = rf6.M0(2131742746, null);
            L5 = a79Var.L(ws7.O5);
        }
        str = "";
        L = L5;
        z2 = false;
        if (!TextUtils.isEmpty(str)) {
        }
        kvf kvfVar2222 = this.u1;
        kvfVar2222.setContentDescription(o);
        kvfVar2222.c(0, 0, 0, 1.0f, true, M0, false, z);
        aj1 aj1Var2222 = this.v1;
        if (z) {
        }
        kvfVar2222.invalidate();
        b = this.y3;
        qd5VarArr = this.C3;
        if (qd5VarArr[b] == null) {
        }
        z3 = false;
        qd5Var = qd5VarArr[this.y3];
        qd5Var2 = this.F3;
        if (qd5Var == qd5Var2) {
        }
        if (!z) {
        }
        this.n1.invalidate();
    }

    public final void E0() {
        this.x1.setTranslationY((-this.v3.d()) + this.b.getPaddingBottom());
        this.y1.invalidate();
        L0();
        K0();
        I0();
        J0();
        M0();
        this.n1.setAlpha(1.0f - this.n5.e);
        F0();
        H0();
    }

    public final void E1() {
        if (this.S2 == null) {
            return;
        }
        int currentTime = ConnectionsManager.getInstance(this.m1.a).getCurrentTime();
        ed2 ed2Var = this.S2;
        int i = currentTime - ed2Var.b.record_start_date;
        boolean z = ed2Var.w;
        c8 c8Var = this.m3;
        if (z) {
            c8Var.setSubtext(pm.h0(i, false, false));
        } else {
            c8Var.setSubtext(null);
        }
    }

    public final void F0() {
        float f = this.v3.b.a;
        int i = f > 0.0f ? 0 : 8;
        c6 c6Var = this.x1;
        c6Var.setAlpha(f);
        kc5 kc5Var = this.y1;
        kc5Var.setAlpha(f);
        if (c6Var.getVisibility() != i) {
            c6Var.setVisibility(i);
            kc5Var.setVisibility(i);
            if (i == 8) {
                jc5 jc5Var = this.z1;
                if (jc5Var.isFocused()) {
                    jc5Var.clearFocus();
                }
            }
        }
    }

    public final void F1(boolean z) {
        float interpolation;
        float f;
        nj njVar = this.J1;
        if ((njVar == null || this.S2 != null) && this.P2 == null) {
            this.O2 = 1.0f;
            this.N2 = 1.0f;
            if (njVar == null) {
                return;
            }
        }
        if (!z) {
            bt3 bt3Var = this.n4;
            pm.r(bt3Var);
            bt3Var.run();
            ed2 ed2Var = this.S2;
            mx mxVar = this.I1;
            if (ed2Var == null || ed2Var.k()) {
                mxVar.setVisibility(4);
            } else {
                mxVar.setVisibility(0);
            }
            boolean W = gd2.W(this.R2);
            c8 c8Var = this.q3;
            if (W) {
                c8Var.setText(rf6.M0(2131742896, null));
            } else {
                c8Var.setText(rf6.M0(2131742803, null));
            }
        }
        float f2 = this.N2;
        if (f2 > 0.6f) {
            interpolation = 1.05f - (t43.f.getInterpolation((f2 - 0.6f) / 0.4f) * 0.05f);
            this.O2 = 1.0f;
            f = 1.0f;
        } else {
            t43 t43Var = t43.f;
            this.O2 = t43Var.getInterpolation(f2 / 0.6f);
            interpolation = 1.05f * t43Var.getInterpolation(this.N2 / 0.6f);
            f = this.N2 / 0.6f;
        }
        z1(true);
        float f3 = 1.0f - f;
        njVar.setAlpha(f3);
        this.M1.setAlpha(f);
        this.O1.setAlpha(f);
        bd5 bd5Var = this.N1;
        bd5Var.setAlpha(f);
        bd5Var.setScaleX(interpolation);
        bd5Var.setScaleY(interpolation);
        w8 w8Var = this.L1;
        w8Var.setScaleX(f3);
        w8Var.setScaleY(f3);
        w8Var.setAlpha(f3);
        this.K1.setAlpha(f3);
        this.a3.setAlpha(f);
        int i = f3 != 0.0f ? 0 : 4;
        if (i != njVar.getVisibility()) {
            njVar.setVisibility(i);
            w8Var.setVisibility(i);
        }
    }

    public final void G1(boolean z) {
        kvf kvfVar = this.r1;
        if (kvfVar == null || kvfVar.getVisibility() != 0) {
            return;
        }
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        zb5 zb5Var = this.n1;
        if (sharedInstance == null) {
            kvfVar.c(R.drawable.msg_voiceshare, -1, 0, 0.3f, true, rf6.M0(2131742845, null), false, z);
            boolean z2 = gd2.t0(this.R2) || (gd2.N(this.R2) && gd2.w(3, this.R2));
            sd5 sd5Var = (sd5) zb5Var.c.get(kvfVar);
            if (sd5Var != null) {
                sd5Var.d.a(z2, z);
                kvfVar.setEnabled(z2);
            }
            kvfVar.b(true, false);
            return;
        }
        sd5 sd5Var2 = (sd5) zb5Var.c.get(kvfVar);
        if (sd5Var2 != null) {
            sd5Var2.d.a(true, z);
            kvfVar.setEnabled(true);
        }
        boolean z3 = sharedInstance.isBluetoothOn() || sharedInstance.isBluetoothWillOn();
        boolean z4 = !z3 && sharedInstance.isSpeakerphoneOn();
        if (z3) {
            kvfVar.c(R.drawable.calls_bluetooth, -1, 0, 0.1f, true, rf6.M0(2131742911, null), false, z);
        } else if (z4) {
            kvfVar.c(R.drawable.calls_speaker, -1, 0, 0.3f, true, rf6.M0(2131742647, null), false, z);
        } else if (sharedInstance.isHeadsetPlugged()) {
            kvfVar.c(R.drawable.calls_headphones, -1, 0, 0.1f, true, rf6.M0(2131742909, null), false, z);
        } else {
            kvfVar.c(R.drawable.calls_speaker, -1, 0, 0.1f, true, rf6.M0(2131742647, null), false, z);
        }
        kvfVar.b(z4, z);
        U0();
        VoIPService sharedInstance2 = VoIPService.getSharedInstance();
        int i = (sharedInstance2 == null || !sharedInstance2.isBluetoothHeadsetConnected()) ? R.drawable.filled_sound_on : R.drawable.filled_calls_bluetooth_s;
        if (this.S1 != i) {
            this.S1 = i;
            pm.Q3(this.T1, i);
        }
        kvf kvfVar2 = this.p1;
        if (kvfVar2.getVisibility() == 0) {
            kvfVar2.c(0, -1, 0, 1.0f, true, S0(U0()), false, z);
            kvfVar2.b(U0() != 1, z);
        }
    }

    public final void H0() {
        c99 c99Var = this.C1;
        if (c99Var != null) {
            float f = this.v3.b.a * this.o5.e;
            c99Var.setAlpha(f);
            int i = f > 0.0f ? 0 : 8;
            if (this.C1.getVisibility() != i) {
                this.C1.setVisibility(i);
                if (i == 8) {
                    this.C1.k();
                }
            }
            c99 c99Var2 = this.C1;
            if (c99Var2.R0 || f != 1.0f) {
                return;
            }
            c99Var2.R0 = true;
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
        kvf kvfVar;
        kvf kvfVar2;
        kvf kvfVar3;
        boolean z10;
        ed2 ed2Var = this.S2;
        kvf kvfVar4 = this.s1;
        int i3 = 6;
        if (ed2Var == null || ed2Var.k()) {
            if (B0()) {
                i3 = 5;
            } else if (this.S2.b.schedule_start_subscribed) {
                i3 = 7;
            }
            D1(i3, z);
            kvfVar4.c(R.drawable.calls_decline, -1, ave.v0(null, ave.mh, false), 0.3f, false, rf6.M0(2131751964, null), false, false);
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
                C0();
                D1(3, z);
                z3 = VoIPService.getSharedInstance() == null && VoIPService.getSharedInstance().getVideoState(false) == 2;
                xyb xybVar = (xyb) this.S2.d.f(z77.G1(this.t2));
                z4 = xybVar == null && !xybVar.can_self_unmute && xybVar.muted && !B0();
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
                dc5 dc5Var = this.S3;
                int i6 = i5 + ((dc5Var == null && dc5Var.b) ? 8 : 0) + (!z8 ? 16 : 0);
                z9 = (this.g2 | 2) == (i6 | 2);
                this.g2 = i6;
                boolean z11 = z3;
                kvf kvfVar5 = this.q1;
                if (z5) {
                    kvfVar5.c(R.drawable.calls_video, -1, 0, 1.0f, true, rf6.M0(2131742897, null), !z11, z);
                    kvfVar5.b(true, false);
                }
                kvf kvfVar6 = this.o1;
                if (i2 != 0) {
                    kvfVar6.c(0, -1, 0, 1.0f, true, rf6.M0(2131742814, null), false, false);
                    kvfVar6.b(true, false);
                }
                kvf kvfVar7 = this.p1;
                if (z8) {
                    kvfVar = kvfVar6;
                    kvfVar2 = kvfVar5;
                    kvfVar3 = kvfVar7;
                    z10 = z;
                } else {
                    U0();
                    VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                    int i7 = (sharedInstance2 == null || !sharedInstance2.isBluetoothHeadsetConnected()) ? R.drawable.filled_sound_on : R.drawable.filled_calls_bluetooth_s;
                    if (this.S1 != i7) {
                        this.S1 = i7;
                        pm.Q3(this.T1, i7);
                    }
                    kvfVar2 = kvfVar5;
                    kvfVar = kvfVar6;
                    kvfVar7.c(0, -1, 0, 1.0f, true, S0(U0()), false, z);
                    kvfVar3 = kvfVar7;
                    z10 = z;
                    kvfVar3.b(U0() != 1, z10);
                }
                kvf kvfVar8 = kvfVar3;
                kvfVar4.c(R.drawable.calls_decline, -1, ave.v0(null, ave.mh, false), 0.3f, false, rf6.M0(2131742772, null), false, false);
                if (z9 && z6) {
                    G1(false);
                }
                kvfVar2.d(true, z10);
                kvfVar.d(true, z10);
                kvfVar8.d(true, z10);
            }
        }
        if (this.u2 != null) {
            Y0().k(0L, 37, this.u2, this.R2, null, null);
            this.u2 = null;
        }
        xyb xybVar2 = (xyb) this.S2.d.f(z77.G1(this.t2));
        if (sharedInstance.micSwitching || xybVar2 == null || xybVar2.can_self_unmute || !xybVar2.muted || B0()) {
            boolean isMicMute = sharedInstance.isMicMute();
            if (!sharedInstance.micSwitching && z2 && xybVar2 != null && xybVar2.muted && !isMicMute) {
                C0();
                sharedInstance.setMicMute(true, false, false);
                isMicMute = true;
            }
            if (isMicMute) {
                D1(0, z);
            } else {
                D1(1, z);
            }
        } else {
            C0();
            if (xybVar2.raise_hand_rating != j) {
                D1(4, z);
            } else {
                D1(2, z);
            }
            sharedInstance.setMicMute(true, false, false);
        }
        if (VoIPService.getSharedInstance() == null) {
        }
        xyb xybVar3 = (xyb) this.S2.d.f(z77.G1(this.t2));
        if (xybVar3 == null) {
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
        dc5 dc5Var2 = this.S3;
        int i62 = i52 + ((dc5Var2 == null && dc5Var2.b) ? 8 : 0) + (!z8 ? 16 : 0);
        if ((this.g2 | 2) == (i62 | 2)) {
        }
        this.g2 = i62;
        boolean z112 = z3;
        kvf kvfVar52 = this.q1;
        if (z5) {
        }
        kvf kvfVar62 = this.o1;
        if (i2 != 0) {
        }
        kvf kvfVar72 = this.p1;
        if (z8) {
        }
        kvf kvfVar82 = kvfVar3;
        kvfVar4.c(R.drawable.calls_decline, -1, ave.v0(null, ave.mh, false), 0.3f, false, rf6.M0(2131742772, null), false, false);
        if (z9) {
            G1(false);
        }
        kvfVar2.d(true, z10);
        kvfVar.d(true, z10);
        kvfVar82.d(true, z10);
    }

    public final void I0() {
        boolean z = u5;
        zb5 zb5Var = this.n1;
        if (z) {
            zb5Var.setTranslationX(0.0f);
            zb5Var.setTranslationY(0.0f);
            return;
        }
        boolean z2 = t5;
        zn0 zn0Var = this.n5;
        if (z2) {
            zb5Var.setTranslationX(zn0Var.e * pm.M(94.0f));
            zb5Var.setTranslationY(0.0f);
        } else {
            zb5Var.setTranslationX(0.0f);
            zb5Var.setTranslationY(zn0Var.e * pm.M(94.0f));
        }
    }

    public final void I1() {
        boolean z;
        iqb O0;
        s8d s8dVar;
        pz0 pz0Var = this.G1;
        if (pz0Var == null || this.S2 == null) {
            return;
        }
        SpannableStringBuilder spannableStringBuilder = null;
        int i = 0;
        for (int i2 = 0; i2 < this.S2.P.m(); i2++) {
            long j = this.S2.P.j(i2);
            xyb xybVar = (xyb) this.S2.P.f(j);
            if (!xybVar.self) {
                dc5 dc5Var = this.S3;
                dc5Var.getClass();
                if (dc5Var.x.get(z77.G1(xybVar.peer)) <= 0 && this.q4.get(j, 0) != 1) {
                    long G1 = z77.G1(xybVar.peer);
                    if (spannableStringBuilder == null) {
                        spannableStringBuilder = new SpannableStringBuilder();
                    }
                    if (i < 2) {
                        int i3 = this.a;
                        if (G1 > 0) {
                            s8dVar = gg7.w1(i3).b2(Long.valueOf(G1));
                            O0 = null;
                        } else {
                            O0 = gg7.w1(i3).O0(Long.valueOf(G1));
                            s8dVar = null;
                        }
                        if (s8dVar != null || O0 != null) {
                            if (i != 0) {
                                spannableStringBuilder.append((CharSequence) ", ");
                            }
                            if (s8dVar != null) {
                                spannableStringBuilder.append(iif.k(s8dVar, true), new xef(pm.o()), 0);
                            } else {
                                spannableStringBuilder.append(O0.title, new xef(pm.o()), 0);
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
            String J0 = rf6.J0(i, "MembersAreSpeakingToast");
            int indexOf = J0.indexOf("un1");
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(J0);
            spannableStringBuilder2.replace(indexOf, indexOf + 3, (CharSequence) spannableStringBuilder);
            pz0Var.getAdditionalSubtitleTextView().k(spannableStringBuilder2);
            z = true;
        } else {
            z = false;
        }
        pz0Var.getSubtitleTextView().k(rf6.G(this.S2.b.participants_count + ((this.H1.P || VoIPService.getSharedInstance() == null) ? 0 : !VoIPService.getSharedInstance().isJoined() ? 1 : 0), e1() ? "ViewersWatching" : "Participants", new Object[0]));
        if (z != this.l4) {
            this.l4 = z;
            pz0Var.invalidate();
            pz0Var.getSubtitleTextView().setPivotX(0.0f);
            pz0Var.getSubtitleTextView().setPivotY(pz0Var.getMeasuredHeight() >> 1);
            pz0Var.getSubtitleTextView().animate().scaleX(this.l4 ? 0.98f : 1.0f).scaleY(this.l4 ? 0.9f : 1.0f).alpha(this.l4 ? 0.0f : 1.0f).setDuration(150L);
            pm.W3(pz0Var.getAdditionalSubtitleTextView(), this.l4);
        }
    }

    public final void J0() {
        boolean z = u5;
        pv pvVar = this.d4;
        if (z) {
            pvVar.setTranslationX(0.0f);
            pvVar.setTranslationY(0.0f);
            return;
        }
        boolean z2 = t5;
        zn0 zn0Var = this.n5;
        if (z2) {
            pvVar.setTranslationX(zn0Var.e * pm.M(94.0f));
            pvVar.setTranslationY(0.0f);
        } else {
            pvVar.setTranslationX(0.0f);
            pvVar.setTranslationY(zn0Var.e * pm.M(94.0f));
        }
    }

    public final void J1(boolean z) {
        ed2 ed2Var = this.S2;
        bc5 bc5Var = this.W2;
        if (ed2Var == null) {
            if (gd2.W(this.R2)) {
                bc5Var.b(rf6.M0(2131742870, null), z);
                return;
            } else {
                bc5Var.b(rf6.M0(2131742749, null), z);
                return;
            }
        }
        boolean isEmpty = TextUtils.isEmpty(ed2Var.b.title);
        pz0 pz0Var = this.G1;
        if (isEmpty) {
            iqb iqbVar = this.R2;
            if (iqbVar != null && !iqbVar.title.equals(pz0Var.getTitle())) {
                iqb iqbVar2 = this.R2;
                pz0 pz0Var2 = this.G1;
                if (z) {
                    pz0Var2.S(iqbVar2.title, true, 180L, null);
                    pz0Var.getTitleTextView().setOnClickListener(new gb5(this, (byte) 10));
                } else {
                    pz0Var2.setTitle(iqbVar2.title);
                }
                if (!gd2.W(this.R2)) {
                    bc5Var.b(rf6.M0(2131742714, null), z);
                } else if (e1()) {
                    bc5Var.b(this.R2.title, z);
                } else {
                    bc5Var.b(rf6.M0(2131742855, null), z);
                }
            } else if (this.R2 == null) {
                pz0Var.setTitle(rf6.M0(2131751746, null));
                bc5Var.b(rf6.M0(2131751746, null), z);
            }
        } else if (!this.S2.b.title.equals(pz0Var.getTitle())) {
            ed2 ed2Var2 = this.S2;
            pz0 pz0Var3 = this.G1;
            if (z) {
                pz0Var3.S(ed2Var2.b.title, true, 180L, null);
                pz0Var.getTitleTextView().setOnClickListener(new gb5(this, (byte) 9));
            } else {
                pz0Var3.setTitle(ed2Var2.b.title);
            }
            bc5Var.b(this.S2.b.title, z);
        }
        kpa titleTextView = pz0Var.getTitleTextView();
        if (!this.S2.w) {
            if (titleTextView.getRightDrawable() != null) {
                titleTextView.i(null);
                bc5Var.getTextView().setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
                bc5Var.getNextTextView().setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
                return;
            }
            return;
        }
        if (titleTextView.getRightDrawable() == null) {
            titleTextView.i(new od5(titleTextView));
            TextView textView = bc5Var.getTextView();
            textView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, new od5(textView), (Drawable) null);
            TextView nextTextView = bc5Var.getNextTextView();
            nextTextView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, new od5(nextTextView), (Drawable) null);
        }
    }

    public final void K0() {
        int i;
        float f = this.p5.f;
        ybg ybgVar = this.v3;
        float V1 = pm.V1(u5 ? (1.0f - this.q5.e) * pm.M(-91.0f) : t5 ? 0.0f : ((this.n5.e * pm.M(94.0f)) - (pm.M(104.0f) * this.S3.c)) - pm.M(91.0f), -((ybgVar.d() - this.b.getPaddingBottom()) + f + (pm.M(68.0f) * this.o5.e) + pm.M(10.0f)), ybgVar.b.a);
        float measuredHeight = ((this.b.getMeasuredHeight() - this.r2) + V1) - this.u0;
        float max = Math.max((measuredHeight / 3.0f) * 2.0f, measuredHeight - pm.M(250.0f));
        hc6 hc6Var = this.j3;
        if (hc6Var != null) {
            i = hc6Var.getContentHeight();
            hc6Var.setTranslationY(V1);
        } else {
            i = 0;
        }
        float f2 = i;
        ke5 ke5Var = this.U1;
        ke5Var.setTranslationY(V1 - f2);
        ke5Var.setVisibleHeight((int) Math.max(0.0f, max - f2));
    }

    public final void K1() {
        float f;
        h31 h31Var;
        if (this.H != null) {
            int M = pm.M(74.0f);
            float f2 = this.r2 - M;
            if (this.u0 + f2 < a.getCurrentActionBarHeight()) {
                f = Math.min(1.0f, ((a.getCurrentActionBarHeight() - f2) - this.u0) / ((M - this.u0) - pm.M(14.0f)));
                f2 -= (int) ((a.getCurrentActionBarHeight() - r0) * f);
            } else {
                f = 0.0f;
            }
            this.H.setTranslationY(pm.V1(((-r0.getTop()) - this.H.getHeight()) + f2 + this.b.getPaddingTop() + pm.M(10.0f), this.G1.getY() + (-this.H.getTop()) + r4.getHeight(), f));
            c41 c41Var = c41.x;
            if (c41Var == null || (h31Var = c41Var.e) == null || h31Var.getParent() == null || h31Var.getParent().getParent() != this.H) {
                return;
            }
            h31Var.setTop(f > 0.5f);
        }
    }

    public final void L0() {
        if (this.C1 != null) {
            this.C1.setTranslationY((-this.v3.d()) + this.b.getPaddingBottom() + ((-this.o5.e) * pm.M(64.0f)));
        }
    }

    public final void M0() {
        float f = this.o5.e;
        float V1 = pm.V1(0.25f, 1.0f, f);
        ImageView imageView = this.B1;
        imageView.setScaleX(V1);
        imageView.setScaleY(pm.V1(0.25f, 1.0f, f));
        imageView.setAlpha(f);
        imageView.setClickable(f > 0.9f);
        float f2 = 1.0f - f;
        float V12 = pm.V1(0.25f, 1.0f, f2);
        ImageView imageView2 = this.A1;
        imageView2.setScaleX(V12);
        imageView2.setScaleY(pm.V1(0.25f, 1.0f, f2));
        imageView2.setAlpha(f2);
        imageView2.setClickable(f2 > 0.9f);
    }

    @Override // sy0
    public final ArrayList N() {
        return new ArrayList();
    }

    public final void N0() {
        qe5 qe5Var = this.N4;
        if (qe5Var != null) {
            qe5Var.a.setRoundCorners(pm.M(8.0f));
            qe5 qe5Var2 = this.N4;
            qe5Var2.h = false;
            qe5Var2.j(false);
            this.N4.invalidate();
            this.S3.invalidate();
        }
        vf5 vf5Var = this.L4;
        if (vf5Var != null && !this.P4 && vf5Var.getParent() != null) {
            this.b.removeView(this.L4);
        }
        vf5 vf5Var2 = this.L4;
        if (vf5Var2 != null) {
            vf5Var2.setProgressToAvatarPreview(0.0f);
            this.L4.setAboutVisible(false);
            this.L4.getAvatarImageView().setAlpha(1.0f);
        }
        vd5 vd5Var = this.O4;
        if (vd5Var != null) {
            vd5Var.getAvatarImageView().setAlpha(1.0f);
        }
        this.L4 = null;
        this.M4 = null;
        this.O4 = null;
        this.N4 = null;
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
            y0(true);
        }
        D0();
    }

    @Override // ka4
    public final void Q(int i, float f, float f2, la4 la4Var) {
        if (i == 2) {
            K0();
            I0();
            J0();
            float f3 = 1.0f - this.n5.e;
            zb5 zb5Var = this.n1;
            zb5Var.setAlpha(f3);
            this.S3.setProgressToHideUi(f);
            this.d4.invalidate();
            this.b.invalidate();
            zb5Var.invalidate();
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

    public final void Q0(int[] iArr, int i) {
        if (e1()) {
            int i2 = ave.th;
            iArr[0] = ave.v0(null, i2, false);
            iArr[1] = pm.U0(this.M3, 1.0f, ave.v0(null, ave.uh, false), ave.v0(null, ave.ih, false));
            iArr[2] = pm.U0(this.M3, 1.0f, ave.v0(null, ave.Tg, false), ave.v0(null, i2, false));
        } else if (i == 0) {
            iArr[0] = ave.v0(null, ave.sh, false);
            iArr[1] = pm.U0(this.M3, 1.0f, ave.v0(null, ave.hh, false), ave.v0(null, ave.ih, false));
            iArr[2] = ave.v0(null, ave.gh, false);
        } else if (i == 1) {
            iArr[0] = ave.v0(null, ave.ph, false);
            iArr[1] = pm.U0(this.M3, 1.0f, ave.v0(null, ave.kh, false), ave.v0(null, ave.lh, false));
            iArr[2] = ave.v0(null, ave.jh, false);
        } else if (d1(i)) {
            iArr[0] = ave.v0(null, ave.Th, false);
            iArr[1] = ave.v0(null, ave.Uh, false);
            iArr[2] = ave.v0(null, ave.Vh, false);
        } else {
            int i3 = ave.th;
            iArr[0] = ave.v0(null, i3, false);
            iArr[1] = pm.U0(this.M3, 1.0f, ave.v0(null, ave.vh, false), ave.v0(null, ave.wh, false));
            iArr[2] = pm.U0(this.M3, 1.0f, ave.v0(null, ave.Tg, false), ave.v0(null, i3, false));
        }
        if (d1(i)) {
            iArr[3] = en2.f(0.5f, ave.v0(null, ave.Rh, false), ave.v0(null, ave.Th, false));
        } else if (i == 1) {
            iArr[3] = en2.f(0.75f, ave.v0(null, ave.kh, false), en2.f(0.5f, ave.v0(null, ave.oh, false), ave.v0(null, ave.qh, false)));
        } else {
            iArr[3] = en2.f(0.5f, ave.v0(null, ave.sh, false), ave.v0(null, ave.rh, false));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void R0(fd2 fd2Var) {
        fd2 fd2Var2;
        if (fd2Var == null) {
            this.a2.setRequestedOrientation(-1);
        }
        if (VoIPService.getSharedInstance() != null) {
            dc5 dc5Var = this.S3;
            if (dc5Var.r != null) {
                return;
            }
            boolean z = u5;
            ViewTreeObserver.OnPreDrawListener onPreDrawListener = this.h4;
            byte b = 3;
            mx mxVar = this.I1;
            byte b2 = 1;
            int i = 0;
            Object[] objArr = 0;
            Object[] objArr2 = 0;
            if (!z) {
                if (onPreDrawListener != null) {
                    mxVar.getViewTreeObserver().removeOnPreDrawListener(this.h4);
                    this.h4 = null;
                }
                if (fd2Var == null) {
                    if (mxVar.getVisibility() == 0) {
                        ViewTreeObserver viewTreeObserver = mxVar.getViewTreeObserver();
                        vc5 vc5Var = new vc5(this, b2);
                        this.h4 = vc5Var;
                        viewTreeObserver.addOnPreDrawListener(vc5Var);
                        return;
                    }
                    mxVar.setVisibility(0);
                    y0(false);
                    this.k2 = true;
                    ViewTreeObserver viewTreeObserver2 = mxVar.getViewTreeObserver();
                    vc5 vc5Var2 = new vc5(this, objArr == true ? 1 : 0);
                    this.h4 = vc5Var2;
                    viewTreeObserver2.addOnPreDrawListener(vc5Var2);
                    return;
                }
                pv pvVar = this.d4;
                if (pvVar.getVisibility() == 0) {
                    dc5Var.h(fd2Var);
                    pm.a4(pvVar);
                    return;
                }
                pvVar.setVisibility(0);
                wd5 wd5Var = this.g4;
                wd5Var.G(pvVar, false);
                this.k2 = true;
                if (!dc5Var.b) {
                    ArrayList arrayList = wd5Var.e;
                    l86 l86Var = (l86) pvVar.getLayoutManager();
                    if (l86Var != null) {
                        while (true) {
                            if (i >= arrayList.size()) {
                                break;
                            }
                            if (((fd2) arrayList.get(i)).equals(fd2Var)) {
                                l86Var.g1(i, pm.M(13.0f));
                                break;
                            }
                            i++;
                        }
                    }
                }
                ViewTreeObserver viewTreeObserver3 = mxVar.getViewTreeObserver();
                y yVar = new y(this, fd2Var, b);
                this.h4 = yVar;
                viewTreeObserver3.addOnPreDrawListener(yVar);
                return;
            }
            if (onPreDrawListener != null) {
                mxVar.getViewTreeObserver().removeOnPreDrawListener(this.h4);
                this.h4 = null;
            }
            ArrayList arrayList2 = new ArrayList();
            of5 of5Var = this.f4;
            ArrayList arrayList3 = this.Q3;
            ArrayList arrayList4 = this.R3;
            if (fd2Var == null) {
                arrayList4.clear();
                arrayList4.addAll(arrayList3);
                for (int i2 = 0; i2 < arrayList4.size(); i2++) {
                    qe5 qe5Var = (qe5) arrayList4.get(i2);
                    xd5 xd5Var = qe5Var.c;
                    if (xd5Var != null) {
                        xd5Var.setRenderer(null);
                        vd5 vd5Var = qe5Var.d;
                        if (vd5Var != null) {
                            vd5Var.setRenderer(null);
                        }
                        xd5 xd5Var2 = qe5Var.e;
                        if (xd5Var2 != null) {
                            xd5Var2.setRenderer(null);
                        }
                        arrayList2.add(qe5Var.x);
                        qe5Var.b(false);
                        qe5Var.animate().alpha(0.0f).setListener(new rc5(this, qe5Var, objArr2 == true ? 1 : 0));
                    }
                }
                this.E4 = false;
                of5Var.H(this.e4, true, true);
            } else {
                arrayList4.clear();
                arrayList4.addAll(arrayList3);
                for (int i3 = 0; i3 < arrayList4.size(); i3++) {
                    qe5 qe5Var2 = (qe5) arrayList4.get(i3);
                    if (qe5Var2.e != null && ((fd2Var2 = qe5Var2.x) == null || !fd2Var2.equals(fd2Var))) {
                        arrayList2.add(qe5Var2.x);
                        qe5Var2.b(false);
                        vd5 vd5Var2 = qe5Var2.d;
                        if (vd5Var2 != null) {
                            vd5Var2.setRenderer(null);
                        }
                        xd5 xd5Var3 = qe5Var2.c;
                        if (xd5Var3 != null) {
                            xd5Var3.setRenderer(null);
                        }
                        qe5Var2.animate().alpha(0.0f).setListener(new rc5(this, qe5Var2, b2));
                    }
                }
                this.E4 = true;
                of5Var.r = false;
                if (!arrayList2.isEmpty()) {
                    pm.h3(new b85(this, arrayList2, b));
                }
            }
            boolean z2 = !dc5Var.b;
            ViewTreeObserver viewTreeObserver4 = mxVar.getViewTreeObserver();
            cq1 cq1Var = new cq1(this, fd2Var, z2);
            this.h4 = cq1Var;
            viewTreeObserver4.addOnPreDrawListener(cq1Var);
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
        iqb iqbVar = this.R2;
        if (iqbVar == null) {
            return 0L;
        }
        return iqbVar.id;
    }

    public final void W0(boolean z) {
        kxb kxbVar;
        l5 l5Var = this.m1;
        int i = l5Var.a;
        int i2 = l5Var.a;
        iqb O0 = gg7.w1(i).O0(Long.valueOf(V0()));
        byte b = 0;
        if (O0 != null && !gd2.t0(O0)) {
            lqb P0 = gg7.w1(i2).P0(V0());
            String K = gd2.K(false, this.R2);
            String q = !TextUtils.isEmpty(K) ? zo6.q(gg7.w1(i2).S2, "/", K, new StringBuilder()) : (P0 == null || (kxbVar = P0.exported_invite) == null) ? null : kxbVar.link;
            if (!TextUtils.isEmpty(q)) {
                k1(null, q, true, z);
                return;
            }
            a9e a9eVar = new a9e();
            a9eVar.peer = gg7.o1(this.R2);
            ConnectionsManager.getInstance(i2).sendRequest(a9eVar, new vj1((Object) this, (Object) P0, z, (byte) 4));
            return;
        }
        if (this.S2 != null) {
            int i3 = 0;
            while (i3 < 2) {
                vje vjeVar = new vje();
                ed2 ed2Var = this.S2;
                vjeVar.call = ed2Var.h(ed2Var.a);
                vjeVar.can_self_unmute = i3 == 1;
                ConnectionsManager.getInstance(i2).sendRequest(vjeVar, new ob5(this, i3, z, b));
                i3++;
            }
        }
    }

    public final UndoView Y0() {
        if (!u5) {
            dc5 dc5Var = this.S3;
            if (dc5Var.b) {
                return dc5Var.getUndoView();
            }
        }
        UndoView[] undoViewArr = this.b2;
        if (undoViewArr[0].getVisibility() == 0) {
            UndoView undoView = undoViewArr[0];
            undoViewArr[0] = undoViewArr[1];
            undoViewArr[1] = undoView;
            undoView.d(true, 2);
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
        byte b = 1;
        this.m2 = true;
        this.w2.addAll(this.S2.g);
        this.x2.addAll(this.i2);
        this.y2.addAll(this.S2.j);
        this.z2.addAll(this.S2.m);
        this.A2.addAll(this.S2.l);
        this.L3 = sharedInstance.getCallState();
        ed2 ed2Var = this.S2;
        if (ed2Var == null) {
            ed2 ed2Var2 = sharedInstance.groupCall;
            this.S2 = ed2Var2;
            this.g4.c = ed2Var2;
            this.S3.setGroupCall(ed2Var2);
            ed2Var = this.S2;
            this.f4.c = ed2Var;
        }
        ke5 ke5Var = this.U1;
        if (ke5Var != null) {
            ke5Var.J0(this.m1.a, ed2Var.h(false));
        }
        this.G1.setTitleRightMargin(pm.M(48.0f) << 1);
        ArrayList arrayList = this.S2.e;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((xyb) arrayList.get(i)).lastActiveDate = r6.active_date;
        }
        VoIPService.getSharedInstance().registerStateListener(this);
        bd5 bd5Var = this.N1;
        if (bd5Var == null || bd5Var.getVisibility() != 0) {
            return;
        }
        this.s1.c(R.drawable.calls_decline, -1, ave.v0(null, ave.mh, false), 0.3f, false, rf6.M0(2131742772, null), false, true);
        G1(true);
        this.q3.setText(rf6.M0(gd2.W(this.R2) ? 2131742889 : 2131742788, null));
        mx mxVar = this.I1;
        mxVar.setVisibility(0);
        t7 t7Var = this.b3;
        t7Var.setVisibility(0);
        AnimatorSet animatorSet = new AnimatorSet();
        Property property = View.ALPHA;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(mxVar, (Property<mx, Float>) property, 0.0f, 1.0f);
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(mxVar, (Property<mx, Float>) View.TRANSLATION_Y, pm.M(200.0f), 0.0f);
        Property property2 = View.SCALE_X;
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(bd5Var, (Property<bd5, Float>) property2, 0.0f);
        Property property3 = View.SCALE_Y;
        ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(bd5Var, (Property<bd5, Float>) property3, 0.0f);
        ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(bd5Var, (Property<bd5, Float>) property, 0.0f);
        kpa kpaVar = this.M1;
        ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat(kpaVar, (Property<kpa, Float>) property2, 0.0f);
        ObjectAnimator ofFloat7 = ObjectAnimator.ofFloat(kpaVar, (Property<kpa, Float>) property3, 0.0f);
        ObjectAnimator ofFloat8 = ObjectAnimator.ofFloat(kpaVar, (Property<kpa, Float>) property, 0.0f);
        kpa kpaVar2 = this.O1;
        animatorSet.playTogether(ofFloat, ofFloat2, ofFloat3, ofFloat4, ofFloat5, ofFloat6, ofFloat7, ofFloat8, ObjectAnimator.ofFloat(kpaVar2, (Property<kpa, Float>) property2, 0.0f), ObjectAnimator.ofFloat(kpaVar2, (Property<kpa, Float>) property3, 0.0f), ObjectAnimator.ofFloat(kpaVar2, (Property<kpa, Float>) property, 0.0f), ObjectAnimator.ofFloat(t7Var, (Property<t7, Float>) property2, 0.0f, 1.0f), ObjectAnimator.ofFloat(t7Var, (Property<t7, Float>) property3, 0.0f, 1.0f), ObjectAnimator.ofFloat(t7Var, (Property<t7, Float>) property, 0.0f, 1.0f));
        animatorSet.setInterpolator(t43.g);
        animatorSet.addListener(new oc5(this, b));
        animatorSet.setDuration(300L);
        animatorSet.start();
    }

    public final void a1(long j, boolean z) {
        if (this.S2 != null) {
            l5 l5Var = this.m1;
            s8d b2 = gg7.w1(l5Var.a).b2(Long.valueOf(j));
            if (b2 != null) {
                byte b = 1;
                bf[] bfVarArr = {new bf(3, null, getContext())};
                eke ekeVar = new eke();
                ekeVar.users = new ArrayList<>();
                ed2 ed2Var = this.S2;
                ekeVar.call = ed2Var.h(ed2Var.a);
                x7c x7cVar = new x7c();
                x7cVar.user_id = b2.id;
                x7cVar.access_hash = b2.access_hash;
                ekeVar.users.add(x7cVar);
                int sendRequest = ConnectionsManager.getInstance(l5Var.a).sendRequest(ekeVar, new sb5(this, j, bfVarArr, b2, z, ekeVar));
                if (sendRequest != 0) {
                    pm.i3(new t85(this, bfVarArr, sendRequest, b), 500L);
                }
            }
        }
    }

    public final boolean b1() {
        int M = pm.M(74.0f);
        float f = this.r2 - M;
        return (((((float) this.u0) + f) > ((float) a.getCurrentActionBarHeight()) ? 1 : ((((float) this.u0) + f) == ((float) a.getCurrentActionBarHeight()) ? 0 : -1)) < 0 ? Math.min(1.0f, ((((float) a.getCurrentActionBarHeight()) - f) - ((float) this.u0)) / ((float) ((M - this.u0) - pm.M(14.0f)))) : 0.0f) > 0.5f;
    }

    public final boolean c1() {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        return sharedInstance != null && sharedInstance.isConference();
    }

    @Override // ss7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ConferenceCall conferenceCall;
        xyb xybVar;
        xyb xybVar2;
        fd2 fd2Var;
        VoIPService sharedInstance;
        byte b;
        byte b2;
        int i3 = ws7.x2;
        mx mxVar = this.I1;
        String[] strArr = null;
        int i4 = 0;
        byte b3 = 1;
        if (i == i3) {
            Long l = (Long) objArr[1];
            ed2 ed2Var = this.S2;
            if (ed2Var == null || ed2Var.b.id != l.longValue()) {
                return;
            }
            ed2 ed2Var2 = this.S2;
            if (ed2Var2.b instanceof ezb) {
                dismiss();
                return;
            }
            long j = this.l2;
            byte b4 = 3;
            l5 l5Var = this.m1;
            if (j == 0 && (((b2 = this.y3) == 7 || b2 == 5 || b2 == 6) && !ed2Var2.k())) {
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
                    intent.putExtra("account", l5Var.a);
                    intent.putExtra("scheduleDate", this.b4);
                    this.a2.startService(intent);
                } catch (Throwable th) {
                    qe4.g(th, true);
                }
                this.l2 = SystemClock.elapsedRealtime();
                pm.i3(new ib5(this, b4), 3000L);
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
            int childCount = mxVar.getChildCount();
            for (int i5 = 0; i5 < childCount; i5++) {
                View childAt = mxVar.getChildAt(i5);
                if (childAt instanceof vf5) {
                    ((vf5) childAt).a(true, false);
                }
            }
            if (this.L4 != null) {
                this.k2 = true;
            } else {
                y0(true);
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
                        ArrayList arrayList = gg7.w1(l5Var.a).y;
                        if (arrayList != null) {
                            int size = arrayList.size();
                            int i6 = 0;
                            while (true) {
                                if (i6 >= size) {
                                    break;
                                }
                                Object obj = arrayList.get(i6);
                                i6++;
                                if (((qub) obj).id == longValue) {
                                    i4 = 1;
                                    break;
                                }
                            }
                        }
                    } catch (Exception unused) {
                    }
                    if (nth.D(longValue)) {
                        s8d b22 = gg7.w1(l5Var.a).b2(l2);
                        if (b22 != null) {
                            if (this.S2.b.participants_count < 250 || iif.y(b22) || b22.verified || i4 != 0) {
                                Y0().k(0L, 44, b22, this.R2, null, null);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    iqb O0 = gg7.w1(l5Var.a).O0(Long.valueOf(-longValue));
                    if (O0 != null) {
                        if (this.S2.b.participants_count < 250 || !gd2.r0(O0) || O0.verified || i4 != 0) {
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
        if (i == ws7.z2) {
            dc5 dc5Var = this.S3;
            if (dc5Var.b && this.S2 != null) {
                boolean c = dc5Var.c();
                ed2 ed2Var3 = this.S2;
                if (ed2Var3 != null && dc5Var.b && (fd2Var = dc5Var.e) != null && ed2Var3.d.f(z77.G1(fd2Var.a.peer)) == null) {
                    c = true;
                }
                if (c) {
                    fd2 fd2Var2 = null;
                    while (true) {
                        ArrayList arrayList2 = this.i2;
                        if (i4 >= arrayList2.size()) {
                            break;
                        }
                        fd2 fd2Var3 = (fd2) arrayList2.get(i4);
                        if (this.S2.P.g(z77.G1(fd2Var3.a.peer), null) != null) {
                            xyb xybVar3 = fd2Var3.a;
                            if (!xybVar3.muted_by_you && dc5Var.d != z77.G1(xybVar3.peer)) {
                                fd2Var2 = fd2Var3;
                            }
                        }
                        i4++;
                    }
                    if (fd2Var2 != null) {
                        R0(fd2Var2);
                    }
                }
            }
            dc5Var.setVisibleParticipant(true);
            I1();
            return;
        }
        if (i == ws7.W4) {
            s1(((Float) objArr[0]).floatValue());
            return;
        }
        if (i == ws7.O0) {
            if (((Integer) objArr[0]).intValue() == 6) {
                String str = (String) objArr[1];
                AlertDialog$Builder K = sk.K(getContext(), rf6.M0(2131742714, null), "GROUPCALL_PARTICIPANTS_TOO_MUCH".equals(str) ? gd2.W(this.R2) ? rf6.M0(2131742860, null) : rf6.M0(2131742727, null) : ("ANONYMOUS_CALLS_DISABLED".equals(str) || "GROUPCALL_ANONYMOUS_FORBIDDEN".equals(str)) ? gd2.W(this.R2) ? rf6.M0(2131742886, null) : rf6.M0(2131742778, null) : c50.k(new StringBuilder(rf6.M0(2131751028, null)), "\n", str));
                K.i(new nb5(this, b3));
                try {
                    K.o();
                    return;
                } catch (Exception e) {
                    qe4.g(e, true);
                    return;
                }
            }
            return;
        }
        if (i == ws7.E2) {
            if (VoIPService.getSharedInstance() == null) {
                dismiss();
                return;
            }
            return;
        }
        if (i == ws7.V) {
            lqb lqbVar = (lqb) objArr[0];
            if (lqbVar.id == V0()) {
                A1();
                H1(isShowing(), false);
            }
            long G1 = z77.G1(this.t2);
            ed2 ed2Var4 = this.S2;
            if (ed2Var4 == null || lqbVar.id != (-G1) || (xybVar2 = (xyb) ed2Var4.d.f(G1)) == null) {
                return;
            }
            xybVar2.about = lqbVar.about;
            y0(true);
            pm.a4(mxVar);
            if (this.t4 != null) {
                while (i4 < this.t4.getChildCount()) {
                    View childAt2 = this.t4.getChildAt(i4);
                    if ((childAt2 instanceof c8) && childAt2.getTag() != null && ((Integer) childAt2.getTag()).intValue() == 10) {
                        ((c8) childAt2).k(rf6.M0(TextUtils.isEmpty(xybVar2.about) ? 2131742914 : 2131742824, null), TextUtils.isEmpty(xybVar2.about) ? R.drawable.msg_addbio : R.drawable.msg_info, null);
                    }
                    i4++;
                }
                return;
            }
            return;
        }
        if (i == ws7.w1) {
            if (((Long) objArr[0]).longValue() == V0()) {
                A1();
                H1(isShowing(), false);
                return;
            }
            return;
        }
        if (i == ws7.C2) {
            int childCount2 = mxVar.getChildCount();
            long longValue2 = ((Long) objArr[0]).longValue();
            while (i4 < childCount2) {
                rc9 J = mxVar.J(mxVar.getChildAt(i4));
                if (J != null) {
                    View view = J.a;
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
        if (i == ws7.G0) {
            Long l3 = (Long) objArr[0];
            long G12 = z77.G1(this.t2);
            if (this.S2 == null || G12 != l3.longValue() || (xybVar = (xyb) this.S2.d.f(G12)) == null) {
                return;
            }
            xybVar.about = ((t8d) objArr[1]).about;
            y0(true);
            pm.a4(mxVar);
            if (this.t4 != null) {
                while (i4 < this.t4.getChildCount()) {
                    View childAt3 = this.t4.getChildAt(i4);
                    if ((childAt3 instanceof c8) && childAt3.getTag() != null && ((Integer) childAt3.getTag()).intValue() == 10) {
                        ((c8) childAt3).k(rf6.M0(TextUtils.isEmpty(xybVar.about) ? 2131742915 : 2131742825, null), TextUtils.isEmpty(xybVar.about) ? R.drawable.msg_addbio : R.drawable.msg_info, null);
                    }
                    i4++;
                }
                return;
            }
            return;
        }
        if (i == ws7.l0) {
            y0(true);
            pm.a4(mxVar);
            return;
        }
        if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i7 = gg7.A5;
            if ((intValue & 16) != 0) {
                y0(true);
            } else if ((intValue & TLObject.FLAG_19) == 0) {
                return;
            }
            pm.a4(mxVar);
            return;
        }
        if (i == ws7.A2) {
            qc5 qc5Var = this.s2;
            if (qc5Var != null) {
                qc5Var.a(true, true);
            }
            A1();
            return;
        }
        if (i == ws7.Y3) {
            VoIPService sharedInstance2 = VoIPService.getSharedInstance();
            fd5 fd5Var = this.h2;
            if (sharedInstance2 != null && (conferenceCall = sharedInstance2.conference) != null) {
                strArr = conferenceCall.getEmojis();
            }
            fd5Var.b(strArr);
        }
    }

    @Override // sy0, android.app.Dialog, android.content.DialogInterface, th0
    public final void dismiss() {
        LaunchActivity launchActivity = this.a2;
        launchActivity.d1.remove(this.m4);
        this.a2.setRequestedOrientation(-1);
        s5 = false;
        gh5 gh5Var = this.x3;
        if (gh5Var != null) {
            gh5Var.dismiss();
        }
        this.k2 = true;
        ws7.e().k(ws7.G2, new Object[0]);
        l5 l5Var = this.m1;
        int i = l5Var.a;
        int i2 = l5Var.a;
        ws7.f(i).n(this, ws7.O0);
        ws7.f(i2).n(this, ws7.x2);
        ws7.f(i2).n(this, ws7.V);
        ws7.f(i2).n(this, ws7.w1);
        ws7.f(i2).n(this, ws7.C2);
        ws7.f(i2).n(this, ws7.G0);
        ws7.f(i2).n(this, ws7.l0);
        ws7.f(i2).n(this, 2);
        ws7.f(i2).n(this, ws7.A2);
        ws7.f(i2).n(this, ws7.z2);
        ws7.f(i2).n(this, ws7.Y3);
        ws7.e().n(this, ws7.W4);
        ws7.e().n(this, ws7.E2);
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
        ed2 ed2Var = this.S2;
        return ed2Var != null && ed2Var.b.rtmp_stream;
    }

    @Override // sy0
    public final boolean f0() {
        s5 = true;
        ws7.e().k(ws7.G2, new Object[0]);
        we5.k(getContext());
        return false;
    }

    public final void f1(LaunchActivity launchActivity, ed2 ed2Var, View view, int i) {
        iqb iqbVar;
        final Long l;
        boolean z;
        final dd2 dd2Var;
        if (view instanceof xd5) {
            R0(((xd5) view).getParticipant());
            return;
        }
        if (view instanceof vf5) {
            w1((vf5) view);
            return;
        }
        boolean z2 = view instanceof yd5;
        final byte b = 0;
        final byte b2 = 1;
        md5 md5Var = this.H1;
        if (!z2) {
            if (i != md5Var.x) {
                if (i != md5Var.y) {
                    if (i == md5Var.H) {
                        l1();
                        return;
                    }
                    return;
                }
                ed2 ed2Var2 = this.S2;
                if (ed2Var2 == null || ed2Var2.b == null) {
                    return;
                }
                qif qifVar = new qif(launchActivity, this.a, new i63());
                ed2 ed2Var3 = this.S2;
                qifVar.r2.addAll(ed2Var3 != null ? (Collection) Collection.-EL.stream(ed2Var3.e).map(new q10((byte) 8)).collect(Collectors.toSet()) : null);
                qifVar.b1(false, true);
                qifVar.q2 = new ib5(this, (byte) 9);
                qifVar.b1(false, true);
                qifVar.s2 = new ye2((Object) this, (Object) ed2Var, (byte) 26);
                qifVar.show();
                return;
            }
            if (gd2.T(this.R2) && (iqbVar = this.R2) != null && !iqbVar.megagroup && gd2.t0(iqbVar)) {
                W0(false);
                return;
            }
            l5 l5Var = this.m1;
            lqb P0 = gg7.w1(l5Var.a).P0(V0());
            if (P0 != null) {
                this.p2 = false;
                Context context = getContext();
                int i2 = l5Var.a;
                iqb iqbVar2 = this.R2;
                ed2 ed2Var4 = this.S2;
                gh5 gh5Var = new gh5(context, i2, iqbVar2, P0, ed2Var4.d, ed2Var4.n);
                this.x3 = gh5Var;
                gh5Var.setOnDismissListener(new nb5(this, (byte) 3));
                gh5 gh5Var2 = this.x3;
                gh5Var2.Z1 = new wb5(this);
                gh5Var2.show();
                return;
            }
            return;
        }
        yd5 yd5Var = (yd5) view;
        if (yd5Var.getUser() != null) {
            if (!c1()) {
                this.a2.P0(this.a);
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", yd5Var.getUser().id);
                if (yd5Var.a.getImageReceiver().D()) {
                    bundle.putBoolean("expandPhoto", true);
                }
                this.a2.u0(new ProfileActivity(bundle, null));
                dismiss();
                return;
            }
            int i3 = i - md5Var.n;
            if (i3 < 0 || i3 >= this.S2.m.size()) {
                int i4 = i - md5Var.s;
                if (i4 < 0 || i4 >= this.S2.l.size()) {
                    int i5 = i - md5Var.f;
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
                    if (!z || (dd2Var = (dd2) this.S2.k.get(l)) == null) {
                    }
                    wx5 I = wx5.I(this.c, this.K0, yd5Var);
                    I.l(R.drawable.msg_endcall, rf6.M0(2131749102, null), new Runnable(this) { // from class: qb5
                        public final /* synthetic */ rd5 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b3 = b;
                            final byte b4 = 0;
                            Long l2 = l;
                            dd2 dd2Var2 = dd2Var;
                            final rd5 rd5Var = this.b;
                            final byte b5 = 1;
                            rd5Var.getClass();
                            switch (b3) {
                                case 0:
                                    nje njeVar = new nje();
                                    njeVar.msg_id = dd2Var2.a;
                                    ConnectionsManager.getInstance(rd5Var.a).sendRequest(njeVar, new RequestDelegate() { // from class: rb5
                                        @Override // org.telegram.tgnet.RequestDelegate
                                        public final void run(TLObject tLObject, jxb jxbVar) {
                                            byte b6 = b5;
                                            rd5 rd5Var2 = rd5Var;
                                            switch (b6) {
                                                case 0:
                                                    if (!(tLObject instanceof g8d)) {
                                                        rd5Var2.getClass();
                                                        break;
                                                    } else {
                                                        gg7.w1(rd5Var2.a).d4((g8d) tLObject, false);
                                                        break;
                                                    }
                                                default:
                                                    if (!(tLObject instanceof g8d)) {
                                                        rd5Var2.getClass();
                                                        break;
                                                    } else {
                                                        gg7.w1(rd5Var2.a).d4((g8d) tLObject, false);
                                                        break;
                                                    }
                                            }
                                        }
                                    });
                                    ed2 ed2Var5 = rd5Var.S2;
                                    if (ed2Var5 != null) {
                                        dd2Var2.b = false;
                                        ed2Var5.k.put(l2, dd2Var2);
                                        rd5Var.y0(true);
                                        break;
                                    }
                                    break;
                                default:
                                    nje njeVar2 = new nje();
                                    njeVar2.msg_id = dd2Var2.a;
                                    ConnectionsManager.getInstance(rd5Var.a).sendRequest(njeVar2, new RequestDelegate() { // from class: rb5
                                        @Override // org.telegram.tgnet.RequestDelegate
                                        public final void run(TLObject tLObject, jxb jxbVar) {
                                            byte b6 = b4;
                                            rd5 rd5Var2 = rd5Var;
                                            switch (b6) {
                                                case 0:
                                                    if (!(tLObject instanceof g8d)) {
                                                        rd5Var2.getClass();
                                                        break;
                                                    } else {
                                                        gg7.w1(rd5Var2.a).d4((g8d) tLObject, false);
                                                        break;
                                                    }
                                                default:
                                                    if (!(tLObject instanceof g8d)) {
                                                        rd5Var2.getClass();
                                                        break;
                                                    } else {
                                                        gg7.w1(rd5Var2.a).d4((g8d) tLObject, false);
                                                        break;
                                                    }
                                            }
                                        }
                                    });
                                    ArrayList arrayList2 = new ArrayList();
                                    arrayList2.add(Integer.valueOf(dd2Var2.a));
                                    gg7.w1(rd5Var.a).X(arrayList2, null, null, 0L, 0, true, 0);
                                    ed2 ed2Var6 = rd5Var.S2;
                                    if (ed2Var6 != null) {
                                        ed2Var6.j.remove(l2);
                                        rd5Var.S2.n.remove(l2);
                                        rd5Var.S2.k.remove(l2);
                                        rd5Var.y0(true);
                                        break;
                                    }
                                    break;
                            }
                        }
                    }, dd2Var.a());
                    I.b(R.drawable.msg_remove, rf6.M0(2131749113, null), new Runnable(this) { // from class: qb5
                        public final /* synthetic */ rd5 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b3 = b2;
                            final byte b4 = 0;
                            Long l2 = l;
                            dd2 dd2Var2 = dd2Var;
                            final rd5 rd5Var = this.b;
                            final byte b5 = 1;
                            rd5Var.getClass();
                            switch (b3) {
                                case 0:
                                    nje njeVar = new nje();
                                    njeVar.msg_id = dd2Var2.a;
                                    ConnectionsManager.getInstance(rd5Var.a).sendRequest(njeVar, new RequestDelegate() { // from class: rb5
                                        @Override // org.telegram.tgnet.RequestDelegate
                                        public final void run(TLObject tLObject, jxb jxbVar) {
                                            byte b6 = b5;
                                            rd5 rd5Var2 = rd5Var;
                                            switch (b6) {
                                                case 0:
                                                    if (!(tLObject instanceof g8d)) {
                                                        rd5Var2.getClass();
                                                        break;
                                                    } else {
                                                        gg7.w1(rd5Var2.a).d4((g8d) tLObject, false);
                                                        break;
                                                    }
                                                default:
                                                    if (!(tLObject instanceof g8d)) {
                                                        rd5Var2.getClass();
                                                        break;
                                                    } else {
                                                        gg7.w1(rd5Var2.a).d4((g8d) tLObject, false);
                                                        break;
                                                    }
                                            }
                                        }
                                    });
                                    ed2 ed2Var5 = rd5Var.S2;
                                    if (ed2Var5 != null) {
                                        dd2Var2.b = false;
                                        ed2Var5.k.put(l2, dd2Var2);
                                        rd5Var.y0(true);
                                        break;
                                    }
                                    break;
                                default:
                                    nje njeVar2 = new nje();
                                    njeVar2.msg_id = dd2Var2.a;
                                    ConnectionsManager.getInstance(rd5Var.a).sendRequest(njeVar2, new RequestDelegate() { // from class: rb5
                                        @Override // org.telegram.tgnet.RequestDelegate
                                        public final void run(TLObject tLObject, jxb jxbVar) {
                                            byte b6 = b4;
                                            rd5 rd5Var2 = rd5Var;
                                            switch (b6) {
                                                case 0:
                                                    if (!(tLObject instanceof g8d)) {
                                                        rd5Var2.getClass();
                                                        break;
                                                    } else {
                                                        gg7.w1(rd5Var2.a).d4((g8d) tLObject, false);
                                                        break;
                                                    }
                                                default:
                                                    if (!(tLObject instanceof g8d)) {
                                                        rd5Var2.getClass();
                                                        break;
                                                    } else {
                                                        gg7.w1(rd5Var2.a).d4((g8d) tLObject, false);
                                                        break;
                                                    }
                                            }
                                        }
                                    });
                                    ArrayList arrayList2 = new ArrayList();
                                    arrayList2.add(Integer.valueOf(dd2Var2.a));
                                    gg7.w1(rd5Var.a).X(arrayList2, null, null, 0L, 0, true, 0);
                                    ed2 ed2Var6 = rd5Var.S2;
                                    if (ed2Var6 != null) {
                                        ed2Var6.j.remove(l2);
                                        rd5Var.S2.n.remove(l2);
                                        rd5Var.S2.k.remove(l2);
                                        rd5Var.y0(true);
                                        break;
                                    }
                                    break;
                            }
                        }
                    }, false);
                    I.Z(ave.a0(pm.M(8.0f), pm.M(8.0f), this.v2.getColor()));
                    I.s = (short) 96;
                    I.c0();
                    return;
                }
                l = (Long) this.S2.l.get(i - md5Var.s);
            } else {
                l = (Long) this.S2.m.get(i - md5Var.n);
            }
            z = true;
            if (z) {
            }
        }
    }

    public final void g1(sy0 sy0Var, bf bfVar, EditTextBoldCursor editTextBoldCursor, boolean z) {
        if (this.p2) {
            return;
        }
        e eVar = (e) this.a2.O().getFragmentStack().get(this.a2.O().getFragmentStack().size() - 1);
        if (eVar instanceof wu1) {
            boolean pa = ((wu1) eVar).pa();
            this.p2 = true;
            this.q2 = true;
            pm.i3(new gi((Object) sy0Var, (Object) editTextBoldCursor, z, (Object) bfVar, (byte) 20), pa ? 200L : 0L);
            return;
        }
        this.p2 = true;
        this.q2 = true;
        if (sy0Var != null) {
            sy0Var.r0(true);
        } else if (bfVar != null) {
            bfVar.l(true);
        }
        if (z) {
            pm.i3(new k(editTextBoldCursor, (byte) 2), 100L);
        }
    }

    public final void i1() {
        v5 = true;
        ArrayList arrayList = this.R3;
        arrayList.clear();
        arrayList.addAll(this.Q3);
        for (int i = 0; i < arrayList.size(); i++) {
            ((qe5) arrayList.get(i)).j(false);
        }
        ad5 ad5Var = this.D1;
        w4g w4gVar = ad5Var.w;
        if (w4gVar != null) {
            w4gVar.b(false);
        }
        ad5Var.J = true;
        this.z1.u();
    }

    public final void j1() {
        v5 = false;
        this.H1.f();
        pv pvVar = this.d4;
        if (pvVar.getVisibility() == 0) {
            this.g4.G(pvVar, false);
        }
        if (u5) {
            this.f4.I(this.e4, false);
        }
        ArrayList arrayList = this.R3;
        arrayList.clear();
        arrayList.addAll(this.Q3);
        for (int i = 0; i < arrayList.size(); i++) {
            ((qe5) arrayList.get(i)).j(true);
        }
        ad5 ad5Var = this.D1;
        w4g w4gVar = ad5Var.w;
        if (w4gVar != null) {
            w4gVar.b(true);
        }
        ad5Var.J = false;
        this.z1.v();
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00b6  */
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
            pm.g(str);
            if (pm.H3()) {
                Y0().k(0L, 33, null, null, null, null);
                return;
            }
            return;
        }
        LaunchActivity launchActivity = this.a2;
        if (launchActivity != null) {
            e eVar = (e) launchActivity.O().getFragmentStack().get(this.a2.O().getFragmentStack().size() - 1);
            if (eVar instanceof wu1) {
                z3 = ((wu1) eVar).pa();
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
                    str5 = gd2.W(this.R2) ? rf6.a0("VoipChannelInviteText", null, 2131742888, str4) : rf6.a0("VoipGroupInviteText", null, 2131742780, str4);
                }
                v vVar = new v(this, getContext(), str5, str3, str4, str3);
                this.j2 = vVar;
                vVar.m2 = new ic5(this);
                vVar.setOnDismissListener(new nb5(this, (byte) 2));
                pm.i3(new ib5(this, (byte) 6), !z3 ? 200L : 0L);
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
        v vVar2 = new v(this, getContext(), str5, str3, str4, str3);
        this.j2 = vVar2;
        vVar2.m2 = new ic5(this);
        vVar2.setOnDismissListener(new nb5(this, (byte) 2));
        pm.i3(new ib5(this, (byte) 6), !z3 ? 200L : 0L);
    }

    @Override // sy0
    public final void l0() {
        try {
            super.l0();
            RadialProgressView radialProgressView = this.W1;
            if (radialProgressView != null) {
                radialProgressView.setProgressColor(ave.v0(null, ave.xh, false));
            }
            t7 t7Var = this.a3;
            if (t7Var != null) {
                int i = ave.Qg;
                t7Var.P(ave.v0(null, i, false), false);
                t7Var.P(ave.v0(null, i, false), true);
                t7Var.setPopupItemsSelectorColor(ave.v0(null, ave.Ng, false));
            }
            int v0 = ave.v0(null, ave.Qg, false);
            v1(this.r3, v0);
            v1(this.s3, v0);
            v1(this.f3, v0);
            v1(this.g3, v0);
            v1(this.h3, v0);
            v1(this.q3, ave.v0(null, ave.eh, false));
            v1(this.d3, v0);
            v1(this.e3, v0);
            v1(this.l3, v0);
            v1(this.m3, v0);
            v1(this.n3, v0);
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    public final void l1() {
        ed2 ed2Var = this.S2;
        if (ed2Var == null || ed2Var.b == null) {
            return;
        }
        bf bfVar = new bf(3, null, getContext());
        bfVar.r(300L);
        vje vjeVar = new vje();
        d2c d2cVar = new d2c();
        vjeVar.call = d2cVar;
        tyb tybVar = this.S2.b;
        d2cVar.id = tybVar.id;
        d2cVar.access_hash = tybVar.access_hash;
        ConnectionsManager.getInstance(this.a).sendRequest(vjeVar, new wo0((Object) this, (Object) bfVar, (Object) vjeVar, (byte) 29));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v10, types: [boolean[], java.lang.String, te, wue] */
    /* JADX WARN: Type inference failed for: r14v11 */
    /* JADX WARN: Type inference failed for: r14v30 */
    /* JADX WARN: Type inference failed for: r14v9 */
    /* JADX WARN: Type inference failed for: r15v16 */
    /* JADX WARN: Type inference failed for: r15v3 */
    /* JADX WARN: Type inference failed for: r15v4, types: [java.lang.String, wue] */
    /* JADX WARN: Type inference failed for: r22v3 */
    /* JADX WARN: Type inference failed for: r22v4 */
    /* JADX WARN: Type inference failed for: r22v6 */
    /* JADX WARN: Type inference failed for: r22v7 */
    /* JADX WARN: Type inference failed for: r5v5, types: [android.view.View, android.view.ViewGroup, android.widget.FrameLayout] */
    /* JADX WARN: Type inference failed for: r6v2, types: [org.telegram.ui.ActionBar.AlertDialog$Builder] */
    /* JADX WARN: Type inference failed for: r7v1, types: [org.telegram.ui.ActionBar.AlertDialog$Builder] */
    public final void n1(xyb xybVar, final long j, int i) {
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
        boolean z;
        FrameLayout frameLayout;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            l5 l5Var = this.m1;
            TLObject b2 = j > 0 ? gg7.w1(l5Var.a).b2(Long.valueOf(j)) : gg7.w1(l5Var.a).O0(Long.valueOf(-j));
            byte b = 8;
            if (i == 0 || i == 2 || i == 3) {
                if (i == 0) {
                    if (VoIPService.getSharedInstance() != null) {
                        VoIPService.getSharedInstance().editCallMember(b2, Boolean.TRUE, null, null, null, null);
                        Y0().k(0L, 30, b2, null, null, null);
                        return;
                    }
                    return;
                }
                ?? alertDialog$Builder = new AlertDialog$Builder(getContext());
                int i5 = ave.Yg;
                bf bfVar = alertDialog$Builder.a;
                bfVar.M = i5;
                TextView textView2 = new TextView(getContext());
                int i6 = ave.Qg;
                bwe.X(textView2, i6, null);
                textView2.setTextSize(1, 16.0f);
                textView2.setGravity((rf6.a0 ? 5 : 3) | 48);
                ?? frameLayout2 = new FrameLayout(getContext());
                alertDialog$Builder.n(frameLayout2);
                nd0 nd0Var = new nd0((wue) null);
                nd0Var.s(pm.M(12.0f));
                wf0 wf0Var = new wf0(getContext());
                wf0Var.setRoundRadius(pm.M(20.0f));
                frameLayout2.addView(wf0Var, g2i.d(40, 40.0f, (rf6.a0 ? 5 : 3) | 48, 22.0f, 5.0f, 22.0f, 0.0f));
                nd0Var.q(b2);
                boolean z2 = b2 instanceof s8d;
                if (z2) {
                    s8d s8dVar = (s8d) b2;
                    wf0Var.g(s8dVar, nd0Var);
                    str = iif.k(s8dVar, true);
                } else {
                    iqb iqbVar = (iqb) b2;
                    wf0Var.g(iqbVar, nd0Var);
                    str = iqbVar.title;
                }
                TextView textView3 = new TextView(getContext());
                of4.x(textView3, i6, null, 1, 20.0f);
                textView3.setLines(1);
                textView3.setMaxLines(1);
                textView3.setSingleLine(true);
                textView3.setGravity((rf6.a0 ? 5 : 3) | 16);
                textView3.setEllipsize(TextUtils.TruncateAt.END);
                iqb iqbVar2 = this.R2;
                String str5 = iqbVar2 != null ? iqbVar2.title : "";
                if (i != 2) {
                    textView3.setText(rf6.M0(2131742810, null));
                    dd8.p(null, null, 2131742811, new Object[]{str, str5}, textView2);
                } else if (c1()) {
                    textView3.setText(rf6.M0(2131742829, null));
                    dd8.p(null, null, 2131742830, new Object[]{str}, textView2);
                } else {
                    textView3.setText(rf6.M0(2131742753, null));
                    if (gd2.W(this.R2)) {
                        dd8.p(null, null, 2131742872, new Object[]{str, str5}, textView2);
                    } else {
                        dd8.p(null, null, 2131742754, new Object[]{str, str5}, textView2);
                    }
                }
                boolean z3 = rf6.a0;
                frameLayout2.addView(textView3, g2i.d(-1, -2.0f, (z3 ? 5 : 3) | 48, z3 ? 21 : 76, 11.0f, z3 ? 76 : 21, 0.0f));
                frameLayout2.addView(textView2, g2i.d(-2, -2.0f, (rf6.a0 ? 5 : 3) | 48, 24.0f, 57.0f, 24.0f, 9.0f));
                if (i == 2) {
                    r14 = 0;
                    alertDialog$Builder.j(rf6.M0(2131742719, null), new sv3(this, b2, b));
                } else {
                    r14 = 0;
                    r14 = 0;
                    if (z2) {
                        alertDialog$Builder.j(rf6.M0(2131742812, null), new wt0((Object) this, b2, j, (byte) 4));
                    }
                }
                alertDialog$Builder.g(rf6.M0(2131752532, r14), r14);
                bfVar.k(ave.v0(r14, ave.dh, false));
                bfVar.show();
                if (i != 2 || (textView = (TextView) bfVar.d(-1)) == null) {
                    return;
                }
                bwe.X(textView, ave.eh, r14);
                return;
            }
            byte b3 = 6;
            if (i == 6) {
                this.a2.P0(this.a);
                Bundle bundle = new Bundle();
                if (j > 0) {
                    bundle.putLong("user_id", j);
                } else {
                    bundle.putLong("chat_id", -j);
                }
                this.a2.u0(new wu1(bundle));
                dismiss();
                return;
            }
            if (i == 8) {
                this.a2.P0(this.a);
                e eVar = (e) this.a2.O().getFragmentStack().get(this.a2.O().getFragmentStack().size() - 1);
                if ((eVar instanceof wu1) && ((wu1) eVar).a() == j) {
                    dismiss();
                    return;
                }
                Bundle bundle2 = new Bundle();
                if (j > 0) {
                    bundle2.putLong("user_id", j);
                } else {
                    bundle2.putLong("chat_id", -j);
                }
                this.a2.u0(new wu1(bundle2));
                dismiss();
                return;
            }
            if (i == 7) {
                sharedInstance.editCallMember(b2, Boolean.TRUE, null, null, Boolean.FALSE, null);
                D1(2, true);
                return;
            }
            if (i == 9) {
                hr5 hr5Var = this.Z3;
                if (hr5Var == null || !hr5Var.g()) {
                    s8d f = zhf.h(l5Var.a).f();
                    hr5 hr5Var2 = new hr5(0, true, true);
                    this.Z3 = hr5Var2;
                    hr5Var2.L = true;
                    hr5Var2.V = true;
                    hr5Var2.K = true;
                    hr5Var2.N = true;
                    hr5Var2.W = true;
                    hr5Var2.a = this.a2.O().getLastFragment();
                    hr5 hr5Var3 = this.Z3;
                    cd5 cd5Var = new cd5(this, j);
                    this.a4 = cd5Var;
                    hr5Var3.b = cd5Var;
                    q9d q9dVar = f.photo;
                    hr5Var3.n((q9dVar == null || q9dVar.photo_big == null || (q9dVar instanceof s9d)) ? false : true, new ib5(this, b), new j5(b3), 0);
                    return;
                }
                return;
            }
            if (i == 10) {
                String str6 = xybVar.about;
                Context context = getContext();
                int i7 = this.a;
                Pattern pattern = sk.a;
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(context);
                String M0 = j > 0 ? rf6.M0(2131743178, null) : rf6.M0(2131751382, null);
                final bf bfVar2 = alertDialog$Builder2.a;
                bfVar2.V = M0;
                bfVar2.X = rf6.M0(j > 0 ? 2131742804 : 2131751385, null);
                FrameLayout frameLayout3 = new FrameLayout(context);
                frameLayout3.setClipChildren(false);
                if (j < 0) {
                    frameLayout = frameLayout3;
                    long j2 = -j;
                    z = false;
                    if (gg7.w1(i7).P0(j2) == null) {
                        gg7.w1(i7).h3(ConnectionsManager.generateClassGuid(), j2, true);
                        z = false;
                    }
                } else {
                    z = 0;
                    frameLayout = frameLayout3;
                }
                NumberTextView numberTextView = new NumberTextView(context);
                EditText editText2 = new EditText(context);
                int i8 = ave.Qg;
                bwe.X(editText2, i8, null);
                editText2.setHint(j > 0 ? rf6.M0(2131743178, null) : rf6.M0(2131751382, null));
                editText2.setTextSize(1, 16.0f);
                editText2.setBackground(ave.R(context));
                editText2.setMaxLines(4);
                editText2.setRawInputType(147457);
                editText2.setImeOptions(6);
                int i9 = j > 0 ? 70 : ws7.d4;
                jj jjVar = new jj(i9, context, numberTextView);
                InputFilter[] inputFilterArr = new InputFilter[1];
                inputFilterArr[z] = jjVar;
                editText2.setFilters(inputFilterArr);
                numberTextView.setCenterAlign(true);
                numberTextView.setTextSize(15);
                numberTextView.setTextColor(ave.v0(null, ave.v6, z));
                numberTextView.setImportantForAccessibility(2);
                ViewGroup viewGroup = frameLayout;
                viewGroup.addView(numberTextView, g2i.d(20, 20.0f, rf6.a0 ? 3 : 5, 0.0f, 14.0f, 21.0f, 0.0f));
                editText2.setPadding(rf6.a0 ? pm.M(24.0f) : 0, pm.M(8.0f), rf6.a0 ? 0 : pm.M(24.0f), pm.M(8.0f));
                editText2.addTextChangedListener(new kj(i9, numberTextView));
                pm.Y3(numberTextView, false, 0.0f, true, false);
                editText2.setText(str6);
                editText2.setSelection(editText2.getText().toString().length());
                alertDialog$Builder2.n(viewGroup);
                final eh ehVar = new eh(j, i7, (Object) editText2, (byte) 0);
                alertDialog$Builder2.j(rf6.M0(2131745475, null), ehVar);
                alertDialog$Builder2.g(rf6.M0(2131752532, null), null);
                bfVar2.R = new ng(editText2, true ? 1 : 0);
                viewGroup.addView(editText2, g2i.d(-1, -2.0f, 0, 23.0f, 12.0f, 23.0f, 21.0f));
                editText2.requestFocus();
                pm.J3(editText2);
                editText2.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: fh
                    @Override // android.widget.TextView.OnEditorActionListener
                    public final boolean onEditorAction(TextView textView4, int i10, KeyEvent keyEvent) {
                        if (i10 == 6 || (j > 0 && keyEvent.getKeyCode() == 66)) {
                            bf bfVar3 = bfVar2;
                            if (bfVar3.isShowing()) {
                                ehVar.q(bfVar3, 0);
                                return true;
                            }
                        }
                        return false;
                    }
                });
                bfVar2.k(ave.v0(null, ave.dh, false));
                bfVar2.show();
                bfVar2.p(ave.v0(null, i8, false));
                return;
            }
            if (i != 11) {
                if (i == 5) {
                    sharedInstance.editCallMember(b2, Boolean.TRUE, null, null, null, null);
                    Y0().m(0L, b2, 35);
                    sharedInstance.setParticipantVolume(xybVar, 0);
                    return;
                }
                if ((xybVar.flags & 128) == 0 || xybVar.volume != 0) {
                    i2 = 1;
                    sharedInstance.editCallMember(b2, Boolean.FALSE, null, null, null, null);
                } else {
                    xybVar.volume = 10000;
                    xybVar.volume_by_admin = false;
                    i2 = 1;
                    sharedInstance.editCallMember(b2, Boolean.FALSE, null, 10000, null, null);
                }
                sharedInstance.setParticipantVolume(xybVar, gd2.H(xybVar));
                Y0().k(0L, i == i2 ? 31 : 36, b2, null, null, null);
                return;
            }
            Context context2 = getContext();
            int i10 = this.a;
            Pattern pattern2 = sk.a;
            if (nth.D(j)) {
                s8d b22 = gg7.w1(i10).b2(Long.valueOf(j));
                str2 = b22.first_name;
                str3 = b22.last_name;
            } else {
                str2 = gg7.w1(i10).O0(Long.valueOf(-j)).title;
                str3 = null;
            }
            ?? alertDialog$Builder3 = new AlertDialog$Builder(context2);
            if (j > 0) {
                i3 = 2131742823;
                r15 = 0;
            } else {
                r15 = 0;
                i3 = 2131742822;
            }
            String M02 = rf6.M0(i3, r15);
            bf bfVar3 = alertDialog$Builder3.a;
            bfVar3.V = M02;
            LinearLayout j3 = dd8.j(context2, 1);
            EditText editText3 = new EditText(context2);
            int i11 = ave.Qg;
            bwe.X(editText3, i11, r15);
            editText3.setTextSize(1, 16.0f);
            editText3.setMaxLines(1);
            editText3.setLines(1);
            editText3.setSingleLine(true);
            editText3.setGravity(rf6.a0 ? 5 : 3);
            editText3.setInputType(49152);
            editText3.setImeOptions(j > 0 ? 5 : 6);
            if (j > 0) {
                i4 = 2131750612;
                str4 = null;
            } else {
                str4 = null;
                i4 = 2131742821;
            }
            editText3.setHint(rf6.M0(i4, str4));
            editText3.setBackground(ave.R(context2));
            editText3.setPadding(0, pm.M(8.0f), 0, pm.M(8.0f));
            editText3.requestFocus();
            if (j > 0) {
                editText = new EditText(context2);
                bwe.X(editText, i11, null);
                editText.setTextSize(1, 16.0f);
                editText.setMaxLines(1);
                editText.setLines(1);
                editText.setSingleLine(true);
                editText.setGravity(rf6.a0 ? 5 : 3);
                editText.setInputType(49152);
                editText.setImeOptions(6);
                editText.setHint(rf6.M0(2131748668, null));
                editText.setBackground(ave.R(context2));
                editText.setPadding(0, pm.M(8.0f), 0, pm.M(8.0f));
            } else {
                editText = null;
            }
            pm.J3(editText3);
            j3.addView(editText3, g2i.t(-1, -2, 0, 23, 12, 23, 21));
            if (editText != null) {
                j3.addView(editText, g2i.t(-1, -2, 0, 23, 12, 23, 21));
            }
            editText3.setText(str2);
            editText3.setSelection(editText3.getText().toString().length());
            if (editText != null) {
                editText.setText(str3);
                editText.setSelection(editText.getText().toString().length());
            }
            alertDialog$Builder3.n(j3);
            EditText editText4 = editText;
            zg zgVar = new zg(editText3, j, i10, editText4);
            alertDialog$Builder3.j(rf6.M0(2131745475, null), zgVar);
            alertDialog$Builder3.g(rf6.M0(2131752532, null), null);
            byte b4 = 0;
            bfVar3.R = new ah(editText3, editText4, b4);
            bfVar3.k(ave.v0(null, ave.dh, false));
            bfVar3.show();
            bfVar3.p(ave.v0(null, i11, false));
            bh bhVar = new bh(bfVar3, zgVar, b4);
            if (editText4 != null) {
                editText4.setOnEditorActionListener(bhVar);
            } else {
                editText3.setOnEditorActionListener(bhVar);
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
    public final void o1(boolean z, vf5 vf5Var) {
        boolean z2;
        int i;
        float f;
        final float f2;
        float f3;
        qe5 qe5Var;
        char c;
        float f4;
        float f5;
        ValueAnimator ofFloat;
        qe5 qe5Var2;
        qe5 qe5Var3;
        float paddingLeft = this.b.getPaddingLeft() + pm.M(14.0f);
        float paddingTop = this.b.getPaddingTop() + pm.M(14.0f);
        boolean z3 = this.P4;
        fc5 fc5Var = this.k1;
        mx mxVar = this.I1;
        if (z3) {
            f2 = (mxVar.getX() + (vf5Var.getX() + vf5Var.getAvatarImageView().getX())) - paddingLeft;
            f = (mxVar.getY() + (vf5Var.getY() + vf5Var.getAvatarImageView().getY())) - paddingTop;
            f3 = vf5Var.getAvatarImageView().getMeasuredHeight() / mxVar.getMeasuredWidth();
            i = (int) ((vf5Var.getAvatarImageView().getMeasuredHeight() >> 1) / f3);
        } else {
            if (this.N4 == null) {
                this.D4 = true;
                z2 = true;
            } else {
                if (!z) {
                    if (fc5Var.H0.k(fc5Var.getCurrentItem()) != 0) {
                        z2 = false;
                        this.D4 = z2;
                    }
                }
                z2 = true;
                this.D4 = z2;
            }
            xd5 xd5Var = this.M4;
            dc5 dc5Var = this.S3;
            if (xd5Var == null || !z2) {
                vd5 vd5Var = this.O4;
                if (vd5Var != null) {
                    qe5 qe5Var4 = this.N4;
                    pv pvVar = this.d4;
                    if (qe5Var4 == null) {
                        float x = (dc5Var.getX() + (pvVar.getX() + (this.O4.getX() + vd5Var.getAvatarImageView().getX()))) - paddingLeft;
                        float y = (dc5Var.getY() + (pvVar.getY() + (this.O4.getY() + this.O4.getAvatarImageView().getY()))) - paddingTop;
                        f3 = this.O4.getAvatarImageView().getMeasuredHeight() / mxVar.getMeasuredWidth();
                        i = (int) ((this.O4.getAvatarImageView().getMeasuredHeight() >> 1) / f3);
                        f = y;
                        f2 = x;
                        if (!this.D4 && (qe5Var = this.N4) != null) {
                            qe5Var.invalidate();
                            dc5Var.invalidate();
                            qe5 qe5Var5 = this.N4;
                            qe5Var5.h = false;
                            qe5Var5.j(false);
                            this.N4 = null;
                        }
                    } else if (z2) {
                        f2 = (dc5Var.getX() + (pvVar.getX() + vd5Var.getX())) - paddingLeft;
                        f = (dc5Var.getY() + (pvVar.getY() + this.O4.getY())) - paddingTop;
                        i = 0;
                    }
                }
                i = 0;
                f = 0.0f;
                f2 = 0.0f;
                f3 = 0.96f;
                if (!this.D4) {
                    qe5Var.invalidate();
                    dc5Var.invalidate();
                    qe5 qe5Var52 = this.N4;
                    qe5Var52.h = false;
                    qe5Var52.j(false);
                    this.N4 = null;
                }
            } else {
                float x2 = (mxVar.getX() + xd5Var.getX()) - paddingLeft;
                f = ((mxVar.getY() + this.M4.getY()) + pm.M(2.0f)) - paddingTop;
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
        ec5 ec5Var = this.s4;
        if (z) {
            hc5 hc5Var = this.r4;
            hc5Var.setScaleX(f7);
            hc5Var.setScaleY(f7);
            hc5Var.setTranslationX(f2);
            hc5Var.setTranslationY(f6);
            ec5Var.setAlpha(0.0f);
        }
        fc5Var.N(i2, i2);
        if (this.Y3) {
            wb wbVar = this.T3;
            if (z) {
                wbVar.setAlpha(0.0f);
            }
            qp8.t(wbVar.animate(), z ? 1.0f : 0.0f, 220L);
        }
        qp8.t(ec5Var.animate(), z ? 1.0f : 0.0f, 220L);
        if (!z && (qe5Var3 = this.N4) != null) {
            qe5Var3.h = false;
            qe5Var3.j(true);
            if (fc5Var.H0.k(fc5Var.getCurrentItem()) != 0) {
                me5 me5Var = this.N4.a;
                me5Var.I = false;
                c = 0;
                me5Var.J = 0L;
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
                ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: kb5
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        rd5 rd5Var = rd5.this;
                        rd5Var.V3 = floatValue;
                        rd5Var.S3.n = floatValue;
                        float f8 = (floatValue * 1.0f) + ((1.0f - floatValue) * f7);
                        hc5 hc5Var2 = rd5Var.r4;
                        hc5Var2.setScaleX(f8);
                        hc5Var2.setScaleY(f8);
                        hc5Var2.setTranslationX((1.0f - rd5Var.V3) * f2);
                        hc5Var2.setTranslationY((1.0f - rd5Var.V3) * f6);
                        if (!rd5Var.Y3) {
                            rd5Var.K4.setAlpha((int) (rd5Var.V3 * 100.0f));
                        }
                        qe5 qe5Var6 = rd5Var.N4;
                        if (qe5Var6 != null) {
                            qe5Var6.a.setRoundCorners((1.0f - rd5Var.V3) * pm.M(8.0f));
                        }
                        hc5Var2.invalidate();
                        rd5Var.b.invalidate();
                        fc5 fc5Var2 = rd5Var.k1;
                        int i3 = (int) ((1.0f - rd5Var.V3) * i2);
                        fc5Var2.N(i3, i3);
                    }
                });
                this.R4 = ws7.f(this.m1.a).p(new int[]{ws7.d0, ws7.a2, ws7.C}, this.R4, true);
                qe5Var2 = this.M4 != null ? this.N4 : null;
                if (qe5Var2 != null) {
                    qe5Var2.f = true;
                }
                ofFloat.addListener(new ux((Object) this, (Object) qe5Var2, z, (byte) 4));
                if (!this.P4 || this.N4 == null) {
                    ofFloat.setInterpolator(t43.f);
                    ofFloat.setDuration(220L);
                    ofFloat.start();
                } else {
                    ofFloat.setInterpolator(t43.f);
                    ofFloat.setDuration(220L);
                    this.N4.a.setAnimateNextDuration(220L);
                    me5 me5Var2 = this.N4.a;
                    if (me5Var2.I) {
                        me5Var2.K.add(ofFloat);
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
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: kb5
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                rd5 rd5Var = rd5.this;
                rd5Var.V3 = floatValue;
                rd5Var.S3.n = floatValue;
                float f8 = (floatValue * 1.0f) + ((1.0f - floatValue) * f7);
                hc5 hc5Var2 = rd5Var.r4;
                hc5Var2.setScaleX(f8);
                hc5Var2.setScaleY(f8);
                hc5Var2.setTranslationX((1.0f - rd5Var.V3) * f2);
                hc5Var2.setTranslationY((1.0f - rd5Var.V3) * f6);
                if (!rd5Var.Y3) {
                    rd5Var.K4.setAlpha((int) (rd5Var.V3 * 100.0f));
                }
                qe5 qe5Var6 = rd5Var.N4;
                if (qe5Var6 != null) {
                    qe5Var6.a.setRoundCorners((1.0f - rd5Var.V3) * pm.M(8.0f));
                }
                hc5Var2.invalidate();
                rd5Var.b.invalidate();
                fc5 fc5Var2 = rd5Var.k1;
                int i3 = (int) ((1.0f - rd5Var.V3) * i2);
                fc5Var2.N(i3, i3);
            }
        });
        this.R4 = ws7.f(this.m1.a).p(new int[]{ws7.d0, ws7.a2, ws7.C}, this.R4, true);
        if (this.M4 != null) {
        }
        if (qe5Var2 != null) {
        }
        ofFloat.addListener(new ux((Object) this, (Object) qe5Var2, z, (byte) 4));
        if (this.P4) {
        }
        ofFloat.setInterpolator(t43.f);
        ofFloat.setDuration(220L);
        ofFloat.start();
        D0();
    }

    @Override // org.telegram.messenger.voip.VoIPService.StateListener
    public final void onAudioSettingsChanged() {
        G1(true);
        if (VoIPService.getSharedInstance() == null || VoIPService.getSharedInstance().isMicMute()) {
            s1(0.0f);
        }
        mx mxVar = this.I1;
        if (mxVar.getVisibility() == 0) {
            pm.a4(mxVar);
        }
        pv pvVar = this.d4;
        if (pvVar.getVisibility() == 0) {
            pm.a4(pvVar);
        }
        ArrayList arrayList = this.R3;
        arrayList.clear();
        arrayList.addAll(this.Q3);
        for (int i = 0; i < arrayList.size(); i++) {
            ((qe5) arrayList.get(i)).j(true);
        }
    }

    @Override // sy0, android.app.Dialog
    public final void onBackPressed() {
        qc5 qc5Var = this.s2;
        if (qc5Var != null) {
            qc5Var.a(false, false);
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
            ((qe5) arrayList.get(i)).j(true);
        }
        qc5 qc5Var = this.s2;
        if (qc5Var == null || VoIPService.getSharedInstance() == null) {
            return;
        }
        qc5Var.h.d.setMirror(VoIPService.getSharedInstance().isFrontFaceCamera());
    }

    @Override // sy0, android.app.Dialog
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
        c2c h;
        this.z1.setText("");
        ed2 ed2Var = this.S2;
        if (ed2Var == null || ed2Var.b == null || (h = ed2Var.h(ed2Var.a)) == null) {
            return;
        }
        ed2 ed2Var2 = this.S2;
        long j = ed2Var2.b.id;
        bnc bncVar = ed2Var2.J;
        GroupCallMessagesController.getInstance(this.a).sendCallMessage(bncVar != null ? nth.n(bncVar) : zhf.h(this.a).n, tL_textWithEntities, j, h);
    }

    public final void q1(float f) {
        this.M3 = f;
        dc5 dc5Var = this.S3;
        float max = Math.max(f, dc5Var == null ? 0.0f : dc5Var.c);
        int i = ave.Sg;
        int v0 = ave.v0(null, i, false);
        int i2 = ave.Pg;
        int U0 = pm.U0(f, 1.0f, v0, ave.v0(null, i2, false));
        this.N3 = U0;
        this.F1.setBackgroundColor(U0);
        this.a3.J(-14472653);
        this.X1.setColorFilter(new PorterDuffColorFilter(this.N3, PorterDuff.Mode.MULTIPLY));
        this.I0 = pm.U0(max, 1.0f, ave.v0(null, i, false), ave.v0(null, i2, false));
        int U02 = pm.U0(f, 1.0f, ave.v0(null, ave.Tg, false), ave.v0(null, ave.ch, false));
        fd5 fd5Var = this.h2;
        if (fd5Var != null) {
            fd5Var.j = U02;
            wb wbVar = fd5Var.g;
            if (wbVar != null) {
                wbVar.invalidate();
            }
        }
        this.v2.setColor(U02);
        this.w1.setColor(U02);
        this.x1.invalidate();
        mx mxVar = this.I1;
        mxVar.setGlowColor(U02);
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
        int U03 = pm.U0(f, 1.0f, ave.v0(null, ave.mh, false), ave.v0(null, ave.nh, false));
        this.s1.a(U03, U03);
        int U04 = pm.U0(f, 1.0f, ave.v0(null, ave.Ug, false), ave.v0(null, ave.Xg, false));
        int U05 = pm.U0(f, 1.0f, ave.v0(null, ave.Vg, false), ave.v0(null, ave.ah, false));
        int u0 = ave.u0(ave.xi, this.K0);
        int childCount = mxVar.getChildCount();
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt = mxVar.getChildAt(i4);
            if (childAt instanceof pf5) {
                pf5 pf5Var = (pf5) childAt;
                if (c1()) {
                    pf5Var.a(u0, u0);
                } else {
                    pf5Var.a(U05, U04);
                }
            } else {
                boolean z = childAt instanceof vf5;
                pz0 pz0Var = this.G1;
                if (z) {
                    ((vf5) childAt).f(pz0Var.getTag() != null ? ave.ah : ave.Vg, U05);
                } else if (childAt instanceof yd5) {
                    ((yd5) childAt).a(pz0Var.getTag() != null ? ave.ah : ave.Vg, U05);
                }
            }
        }
        this.b.invalidate();
        mxVar.invalidate();
        this.c.invalidate();
    }

    public final void r1(boolean z) {
        if (this.S2 == null) {
            return;
        }
        wke wkeVar = new wke();
        ed2 ed2Var = this.S2;
        wkeVar.call = ed2Var.h(ed2Var.a);
        wkeVar.messages_enabled = Boolean.valueOf(z);
        this.l5 = Boolean.valueOf(z);
        z1(true);
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(this.m1.a);
        tq3 tq3Var = Utilities.d;
        Objects.requireNonNull(tq3Var);
        byte b = 0;
        connectionsManager.sendRequestTyped(wkeVar, new xe2(tq3Var, b), new pb5(this, b));
    }

    public final void s1(float f) {
        mx mxVar;
        xyb xybVar;
        rc9 N;
        if (VoIPService.getSharedInstance() == null || VoIPService.getSharedInstance().isMicMute()) {
            f = 0.0f;
        }
        float min = (float) (Math.min(8500.0d, 4000.0f * f) / 8500.0d);
        this.I2 = min;
        this.J2 = (min - this.H2) / 265.0f;
        ed2 ed2Var = this.S2;
        if (ed2Var == null || (mxVar = this.I1) == null || (xybVar = (xyb) ed2Var.d.f(z77.G1(this.t2))) == null) {
            return;
        }
        dc5 dc5Var = this.S3;
        if (dc5Var.b) {
            int i = 0;
            while (true) {
                pv pvVar = this.d4;
                if (i >= pvVar.getChildCount()) {
                    break;
                }
                vd5 vd5Var = (vd5) pvVar.getChildAt(i);
                if (z77.G1(vd5Var.getParticipant().peer) == z77.G1(xybVar.peer)) {
                    vd5Var.setAmplitude(f * 15.0f);
                }
                i++;
            }
        } else {
            int indexOf = (this.k2 ? this.w2 : this.S2.g).indexOf(xybVar);
            if (indexOf >= 0 && (N = mxVar.N(indexOf + this.H1.d)) != null) {
                View view = N.a;
                if (view instanceof vf5) {
                    ((vf5) view).setAmplitude(f * 15.0f);
                    if (view == this.L4 && !this.c4) {
                        this.b.invalidate();
                    }
                }
            }
        }
        dc5Var.i(xybVar, f * 15.0f);
    }

    @Override // sy0, android.app.Dialog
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
        float M = f - pm.M(74.0f);
        float f2 = this.u0 + M;
        float currentActionBarHeight = a.getCurrentActionBarHeight() << 1;
        dc5 dc5Var = this.S3;
        w8 w8Var = this.X2;
        bc5 bc5Var = this.W2;
        if (f2 < currentActionBarHeight) {
            float min = Math.min(1.0f, (((a.getCurrentActionBarHeight() << 1) - M) - this.u0) / (a.getCurrentActionBarHeight() + ((r0 - this.u0) - pm.M(14.0f))));
            i = (int) (pm.M(pm.S1() ? 17.0f : 13.0f) * min);
            if (Math.abs(Math.min(1.0f, min) - this.M3) > 1.0E-4f) {
                q1(Math.min(1.0f, min));
            }
            float f3 = vp1.f(min, 0.1f, 1.2f, 1.0f);
            bc5Var.setScaleX(Math.max(0.9f, f3));
            bc5Var.setScaleY(Math.max(0.9f, f3));
            float f4 = 1.0f - (min * 1.2f);
            bc5Var.setAlpha((1.0f - dc5Var.c) * Math.max(0.0f, f4));
            w8Var.setScaleX(Math.max(0.9f, f3));
            w8Var.setScaleY(Math.max(0.9f, f3));
            w8Var.setAlpha((1.0f - dc5Var.c) * Math.max(0.0f, f4));
        } else {
            bc5Var.setScaleX(1.0f);
            bc5Var.setScaleY(1.0f);
            bc5Var.setAlpha(1.0f - dc5Var.c);
            w8Var.setScaleX(1.0f);
            w8Var.setScaleY(1.0f);
            w8Var.setAlpha(1.0f - dc5Var.c);
            if (this.M3 > 1.0E-4f) {
                q1(0.0f);
            }
            i = 0;
        }
        K0();
        float f5 = i;
        this.t3.setTranslationY(Math.max(pm.M(4.0f), (f - pm.M(53.0f)) - f5));
        this.Z2.setTranslationY(Math.max(pm.M(4.0f), (f - pm.M(44.0f)) - f5));
        nj njVar = this.J1;
        if (njVar != null) {
            njVar.setTranslationY(Math.max(pm.M(4.0f), (f - pm.M(44.0f)) - f5));
        }
        this.b.invalidate();
        K1();
    }

    /* JADX WARN: Code restructure failed: missing block: B:213:0x049e, code lost:
    
        if (gd2.w(2, r35.R2) != false) goto L183;
     */
    /* JADX WARN: Code restructure failed: missing block: B:253:0x02fa, code lost:
    
        if ((r5 instanceof osb) == false) goto L102;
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
        vf5 vf5Var;
        pd5 pd5Var;
        Integer num;
        Integer num2;
        ViewGroup viewGroup;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout;
        Integer num3;
        boolean z;
        int i;
        tyb tybVar;
        long j;
        tq5 m;
        tq5 m2;
        boolean z2;
        cd5 cd5Var;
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
        rsb rsbVar;
        Integer valueOf = Integer.valueOf(R.drawable.msg_msgbubble3);
        Integer valueOf2 = Integer.valueOf(R.drawable.msg_voice_muted);
        byte b = 4;
        Integer valueOf3 = Integer.valueOf(R.drawable.msg_voice_unmuted);
        if (!this.P1.k() && getContext() != null) {
            if (this.Q4 || this.X3) {
                P0(true);
                return false;
            }
            yc5 yc5Var = this.T4;
            if (yc5Var != null) {
                yc5Var.dismiss();
                this.T4 = null;
                return false;
            }
            N0();
            if (view instanceof xd5) {
                xd5 xd5Var = (xd5) view;
                if (xd5Var.getParticipant() != this.S2.z) {
                    vf5Var = new vf5(xd5Var.getContext());
                    vf5Var.e(this.m1, xd5Var.getParticipant().a, this.S2, z77.G1(this.t2), null, false);
                    cn cnVar = vf5Var.s;
                    if (cnVar != null) {
                        cnVar.f();
                    }
                    this.P4 = false;
                    this.M4 = xd5Var;
                    this.N4 = xd5Var.getRenderer();
                    if (!u5 && !t5) {
                        this.b.addView(vf5Var, g2i.d(-1, -2.0f, 0, 14.0f, 0.0f, 14.0f, 0.0f));
                    }
                    if (vf5Var != null) {
                        boolean z4 = (t5 || u5 || pm.E) ? false : true;
                        xyb participant = vf5Var.getParticipant();
                        if (participant != null) {
                            Rect rect = new Rect();
                            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(getContext(), null);
                            actionBarPopupWindow$ActionBarPopupWindowLayout2.setBackgroundDrawable(null);
                            actionBarPopupWindow$ActionBarPopupWindowLayout2.setPadding(0, 0, 0, 0);
                            actionBarPopupWindow$ActionBarPopupWindowLayout2.setOnTouchListener(new mq1(this, rect));
                            actionBarPopupWindow$ActionBarPopupWindowLayout2.setDispatchKeyEventListener(new jb5(this, b));
                            LinearLayout linearLayout = new LinearLayout(getContext());
                            LinearLayout linearLayout2 = !participant.muted_by_you ? new LinearLayout(getContext()) : null;
                            this.t4 = linearLayout;
                            xc5 xc5Var = new xc5(getContext(), linearLayout, linearLayout2);
                            xc5Var.setMinimumWidth(pm.M(240.0f));
                            xc5Var.setOrientation(1);
                            boolean z5 = z4;
                            int U0 = pm.U0(this.M3, 1.0f, ave.v0(null, ave.Tg, false), ave.v0(null, ave.ch, false));
                            if (linearLayout2 == null || vf5Var.c() || participant.muted_by_you || (participant.muted && !participant.can_self_unmute)) {
                                pd5Var = null;
                            } else {
                                Drawable mutate = getContext().getResources().getDrawable(R.drawable.popup_fixed_alert).mutate();
                                mutate.setColorFilter(new PorterDuffColorFilter(U0, PorterDuff.Mode.MULTIPLY));
                                linearLayout2.setBackgroundDrawable(mutate);
                                xc5Var.addView(linearLayout2, g2i.k(0.0f, 0.0f, 0.0f, 0.0f, -2, -2));
                                pd5Var = new pd5(this, getContext(), participant);
                                linearLayout2.addView(pd5Var, -1, 48);
                            }
                            linearLayout.setMinimumWidth(pm.M(240.0f));
                            linearLayout.setOrientation(1);
                            Drawable mutate2 = getContext().getResources().getDrawable(R.drawable.popup_fixed_alert).mutate();
                            mutate2.setColorFilter(new PorterDuffColorFilter(U0, PorterDuff.Mode.MULTIPLY));
                            linearLayout.setBackgroundDrawable(mutate2);
                            xc5Var.addView(linearLayout, g2i.k(0.0f, pd5Var != null ? -8.0f : 0.0f, 0.0f, 0.0f, -2, -2));
                            je jeVar = new je(getContext(), xc5Var);
                            jeVar.setClipToPadding(false);
                            actionBarPopupWindow$ActionBarPopupWindowLayout2.addView(jeVar, g2i.c(-2.0f, -2));
                            long G1 = z77.G1(participant.peer);
                            pd5 pd5Var2 = pd5Var;
                            ArrayList arrayList = new ArrayList(2);
                            ArrayList arrayList2 = new ArrayList(2);
                            ArrayList arrayList3 = new ArrayList(2);
                            boolean z6 = participant.peer instanceof wnc;
                            l5 l5Var = this.m1;
                            if (!z6) {
                                num = 6;
                                num2 = 8;
                                viewGroup = linearLayout;
                                actionBarPopupWindow$ActionBarPopupWindowLayout = actionBarPopupWindow$ActionBarPopupWindowLayout2;
                                num3 = valueOf2;
                            } else if (gd2.T(this.R2)) {
                                gg7 w1 = gg7.w1(l5Var.a);
                                actionBarPopupWindow$ActionBarPopupWindowLayout = actionBarPopupWindow$ActionBarPopupWindowLayout2;
                                num = 6;
                                num2 = 8;
                                long j2 = participant.peer.user_id;
                                num3 = valueOf2;
                                viewGroup = linearLayout;
                                bm6 bm6Var = (bm6) w1.v1.f(V0());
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
                                lqb P0 = gg7.w1(l5Var.a).P0(V0());
                                if (P0 != null && (rsbVar = P0.participants) != null) {
                                    int size = rsbVar.participants.size();
                                    int i5 = 0;
                                    while (true) {
                                        if (i5 >= size) {
                                            break;
                                        }
                                        ksb ksbVar = P0.participants.participants.get(i5);
                                        lqb lqbVar = P0;
                                        int i6 = size;
                                        if (ksbVar.user_id != participant.peer.user_id) {
                                            i5++;
                                            P0 = lqbVar;
                                            size = i6;
                                        } else if (!(ksbVar instanceof msb)) {
                                        }
                                    }
                                }
                                z = false;
                            }
                            if (vf5Var.c()) {
                                if (c1() && vf5Var.O) {
                                    str = null;
                                    c50.t(null, 2131742802, arrayList, R.drawable.msg_handdown, arrayList2);
                                    arrayList3.add(7);
                                } else {
                                    str = null;
                                }
                                arrayList.add(rf6.M0(vf5Var.b.getImageReceiver().D() ? 2131742913 : 2131742650, str));
                                arrayList2.add(Integer.valueOf(R.drawable.msg_addphoto));
                                arrayList3.add(9);
                                String str4 = participant.about;
                                if (G1 > 0) {
                                    if (TextUtils.isEmpty(str4)) {
                                        i4 = 2131742915;
                                        str3 = null;
                                    } else {
                                        str3 = null;
                                        i4 = 2131742825;
                                    }
                                    arrayList.add(rf6.M0(i4, str3));
                                } else {
                                    arrayList.add(rf6.M0(TextUtils.isEmpty(str4) ? 2131742914 : 2131742824, null));
                                }
                                arrayList2.add(Integer.valueOf(TextUtils.isEmpty(participant.about) ? R.drawable.msg_addbio : R.drawable.msg_info));
                                arrayList3.add(10);
                                if (G1 > 0) {
                                    i3 = 2131742823;
                                    str2 = null;
                                } else {
                                    str2 = null;
                                    i3 = 2131742822;
                                }
                                arrayList.add(rf6.M0(i3, str2));
                                arrayList2.add(Integer.valueOf(R.drawable.msg_edit));
                                arrayList3.add(11);
                            } else if (B0()) {
                                if (!c1() && z && participant.muted) {
                                    if (c1() && participant.muted_by_you) {
                                        c50.u(null, 2131742726, arrayList, arrayList2, valueOf3);
                                        arrayList3.add(4);
                                    }
                                } else if (!participant.muted || participant.can_self_unmute) {
                                    c50.u(null, 2131742767, arrayList, arrayList2, num3);
                                    arrayList3.add(0);
                                } else {
                                    arrayList.add(rf6.M0(2131742808, null));
                                    if (participant.raise_hand_rating != 0) {
                                        arrayList2.add(Integer.valueOf(R.drawable.msg_allowspeak));
                                    } else {
                                        arrayList2.add(valueOf3);
                                    }
                                    arrayList3.add(1);
                                }
                                bnc bncVar = participant.peer;
                                if (bncVar != null) {
                                    long j3 = bncVar.channel_id;
                                    if (j3 != 0 && !gd2.m0(this.a, j3)) {
                                        c50.t(null, 2131742761, arrayList, R.drawable.msg_channel, arrayList2);
                                        arrayList3.add(num2);
                                        if (c1()) {
                                            i = z ? 2 : 2;
                                        } else {
                                            ed2 ed2Var = this.S2;
                                            if (ed2Var != null && (tybVar = ed2Var.b) != null && tybVar.creator) {
                                                c50.t(null, 2131742719, arrayList, R.drawable.msg_block2, arrayList2);
                                                arrayList3.add(Integer.valueOf(i));
                                            }
                                        }
                                    }
                                }
                                c50.t(null, 2131742759, arrayList, R.drawable.msg_openprofile, arrayList2);
                                arrayList3.add(num);
                                if (c1()) {
                                }
                            } else {
                                Integer num4 = num;
                                Integer num5 = num2;
                                if (participant.muted_by_you) {
                                    c50.u(null, 2131742726, arrayList, arrayList2, valueOf3);
                                    arrayList3.add(4);
                                } else {
                                    c50.u(null, 2131742766, arrayList, arrayList2, num3);
                                    arrayList3.add(5);
                                }
                                bnc bncVar2 = participant.peer;
                                if (bncVar2 != null) {
                                    long j4 = bncVar2.channel_id;
                                    if (j4 != 0 && !gd2.m0(this.a, j4)) {
                                        c50.u(null, 2131742761, arrayList, arrayList2, valueOf);
                                        arrayList3.add(num5);
                                    }
                                }
                                c50.u(null, 2131742760, arrayList, arrayList2, valueOf);
                                arrayList3.add(num4);
                            }
                            int size2 = arrayList.size();
                            int i7 = 0;
                            while (i7 < size2) {
                                c8 c8Var = new c8(getContext(), i7 == 0, i7 == size2 + (-1));
                                if (((Integer) arrayList3.get(i7)).intValue() != 2) {
                                    int i8 = ave.Qg;
                                    z3 = false;
                                    r52 = 0;
                                    c8Var.d(ave.v0(null, i8, false), ave.v0(null, i8, false));
                                } else {
                                    z3 = false;
                                    r52 = 0;
                                    int i9 = ave.eh;
                                    c8Var.d(ave.v0(null, i9, false), ave.v0(null, i9, false));
                                }
                                c8Var.setSelectorColor(ave.v0(r52, ave.Ng, z3));
                                c8Var.k((CharSequence) arrayList.get(i7), ((Integer) arrayList2.get(i7)).intValue(), r52);
                                viewGroup.addView(c8Var);
                                c8Var.setTag(arrayList3.get(i7));
                                xyb xybVar = participant;
                                ArrayList arrayList4 = arrayList3;
                                c8Var.setOnClickListener(new ch((Object) this, i7, (Object) arrayList4, (Object) xybVar, (byte) 4));
                                i7++;
                                arrayList3 = arrayList4;
                                participant = xybVar;
                            }
                            jeVar.addView(xc5Var, g2i.x(-2, -2, 51));
                            mx mxVar = this.I1;
                            mxVar.I0();
                            this.Q1.X = false;
                            this.L4 = vf5Var;
                            vf5Var.setAboutVisible(true);
                            this.b.invalidate();
                            mxVar.invalidate();
                            AnimatorSet animatorSet = this.S4;
                            if (animatorSet != null) {
                                animatorSet.cancel();
                            }
                            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout3 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                            this.W3 = actionBarPopupWindow$ActionBarPopupWindowLayout3;
                            if (G1 > 0) {
                                int i10 = l5Var.a;
                                int i11 = l5Var.a;
                                s8d b2 = gg7.w1(i10).b2(Long.valueOf(G1));
                                m = tq5.m(i11, 0, b2);
                                m2 = tq5.m(i11, 1, b2);
                                j = G1;
                                if (gg7.w1(this.a).c2(j) == null) {
                                    gg7.w1(this.a).r3(0, b2, false);
                                }
                            } else {
                                j = G1;
                                int i12 = l5Var.a;
                                int i13 = l5Var.a;
                                iqb O0 = gg7.w1(i12).O0(Long.valueOf(-j));
                                m = tq5.m(i13, 0, O0);
                                m2 = tq5.m(i13, 1, O0);
                            }
                            qe5 qe5Var = this.N4;
                            boolean z7 = qe5Var != null && qe5Var.w;
                            if (m != null || z7) {
                                if (z5) {
                                    wf0 avatarImageView = this.L4.getAvatarImageView();
                                    fc5 fc5Var = this.k1;
                                    fc5Var.setParentAvatarImage(avatarImageView);
                                    fc5Var.setHasActiveVideo(z7);
                                    fc5Var.M(j, true);
                                    fc5Var.setCreateThumbFromParent(true);
                                    fc5Var.H(null, m, m2, true);
                                    qe5 qe5Var2 = this.N4;
                                    if (qe5Var2 != null) {
                                        qe5Var2.h = true;
                                        qe5Var2.j(true);
                                    }
                                    if (z77.G1(this.t2) == j && this.Z3 != null && (cd5Var = this.a4) != null && (fileLocation = cd5Var.c) != null) {
                                        fc5Var.A(cd5Var.d, tq5.e(fileLocation));
                                    }
                                }
                                z2 = z5;
                            } else {
                                z2 = false;
                            }
                            if (z2) {
                                boolean z8 = true;
                                this.X3 = true;
                                actionBarPopupWindow$ActionBarPopupWindowLayout3.measure(View.MeasureSpec.makeMeasureSpec(pm.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(pm.M(1000.0f), TLObject.FLAG_31));
                                this.b.addView(this.W3, g2i.c(-2.0f, -2));
                                this.Y3 = true;
                                wb wbVar = this.T3;
                                if (wbVar == null) {
                                    i2 = 0;
                                } else {
                                    int measuredWidth = (int) ((this.b.getMeasuredWidth() - (this.v0 << 1)) / 6.0f);
                                    int measuredHeight2 = (int) ((this.b.getMeasuredHeight() - pm.m) / 6.0f);
                                    Bitmap createBitmap = Bitmap.createBitmap(measuredWidth, measuredHeight2, Bitmap.Config.ARGB_8888);
                                    Canvas canvas = new Canvas(createBitmap);
                                    canvas.scale(0.16666667f, 0.16666667f);
                                    canvas.save();
                                    canvas.translate(0.0f, -pm.m);
                                    this.a2.O().getView().draw(canvas);
                                    canvas.drawColor(en2.p(-16777216, 76));
                                    canvas.restore();
                                    canvas.save();
                                    canvas.translate(this.b.getX(), -pm.m);
                                    this.u4 = true;
                                    this.b.draw(canvas);
                                    i2 = 0;
                                    this.u4 = false;
                                    Utilities.stackBlurBitmap(createBitmap, Math.max(7, Math.max(measuredWidth, measuredHeight2) / ws7.J2));
                                    wbVar.setBackground(new BitmapDrawable(createBitmap));
                                    wbVar.setAlpha(0.0f);
                                    wbVar.setVisibility(0);
                                    wbVar.bringToFront();
                                    z8 = true;
                                }
                                this.Q4 = z8;
                                this.r4.setVisibility(i2);
                                if (pd5Var2 != null) {
                                    pd5Var2.invalidate();
                                }
                                o1(z8, vf5Var);
                                vd5 vd5Var = this.O4;
                                if (vd5Var != null) {
                                    vd5Var.getAvatarImageView().setAlpha(0.0f);
                                }
                                return z8;
                            }
                            this.X3 = false;
                            yc5 yc5Var2 = new yc5(this, actionBarPopupWindow$ActionBarPopupWindowLayout3);
                            this.T4 = yc5Var2;
                            yc5Var2.e = true;
                            yc5Var2.c = (short) 220;
                            yc5Var2.setOutsideTouchable(true);
                            this.T4.setClippingEnabled(true);
                            this.T4.setAnimationStyle(R.style.PopupContextAnimation);
                            this.T4.setFocusable(true);
                            actionBarPopupWindow$ActionBarPopupWindowLayout3.measure(View.MeasureSpec.makeMeasureSpec(pm.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(pm.M(1000.0f), TLObject.FLAG_31));
                            this.T4.setInputMethodMode(2);
                            this.T4.setSoftInputMode(0);
                            this.T4.getContentView().setFocusableInTouchMode(true);
                            vd5 vd5Var2 = this.O4;
                            if (vd5Var2 != null) {
                                boolean z9 = t5;
                                dc5 dc5Var = this.S3;
                                pv pvVar = this.d4;
                                if (z9) {
                                    x = pm.M(32.0f) + (((int) (dc5Var.getX() + (pvVar.getX() + vd5Var2.getX()))) - actionBarPopupWindow$ActionBarPopupWindowLayout3.getMeasuredWidth());
                                    y = ((int) (dc5Var.getY() + (pvVar.getY() + this.O4.getY()))) - pm.M(6.0f);
                                } else {
                                    int x2 = ((int) (dc5Var.getX() + (pvVar.getX() + vd5Var2.getX()))) - pm.M(14.0f);
                                    y = (int) ((dc5Var.getY() + (pvVar.getY() + this.O4.getY())) - actionBarPopupWindow$ActionBarPopupWindowLayout3.getMeasuredHeight());
                                    x = x2;
                                }
                            } else {
                                x = (int) (((mxVar.getX() + mxVar.getMeasuredWidth()) + pm.M(8.0f)) - actionBarPopupWindow$ActionBarPopupWindowLayout3.getMeasuredWidth());
                                if (this.P4) {
                                    y2 = vf5Var.getY() + mxVar.getY();
                                    measuredHeight = vf5Var.getClipHeight();
                                } else if (this.M4 != null) {
                                    y2 = this.M4.getY() + mxVar.getY();
                                    measuredHeight = this.M4.getMeasuredHeight();
                                } else {
                                    y = (int) mxVar.getY();
                                }
                                y = (int) (y2 + measuredHeight);
                            }
                            this.T4.showAtLocation(mxVar, 51, x, y);
                            this.S4 = new AnimatorSet();
                            ArrayList arrayList5 = new ArrayList();
                            arrayList5.add(ObjectAnimator.ofInt(this.K4, hp.b, 0, 100));
                            this.S4.playTogether(arrayList5);
                            this.S4.setDuration(150L);
                            this.S4.start();
                            return true;
                        }
                    }
                }
            } else {
                if (view instanceof vd5) {
                    vd5 vd5Var3 = (vd5) view;
                    if (vd5Var3.getParticipant() != this.S2.z.a) {
                        vf5Var = new vf5(vd5Var3.getContext());
                        vf5Var.e(this.m1, vd5Var3.getParticipant(), this.S2, z77.G1(this.t2), null, false);
                        cn cnVar2 = vf5Var.s;
                        if (cnVar2 != null) {
                            cnVar2.f();
                        }
                        this.P4 = false;
                        this.O4 = vd5Var3;
                        qe5 renderer = vd5Var3.getRenderer();
                        this.N4 = renderer;
                        if (renderer != null && renderer.b) {
                            this.N4 = null;
                        }
                        this.b.addView(vf5Var, g2i.d(-1, -2.0f, 0, 14.0f, 0.0f, 14.0f, 0.0f));
                    }
                } else {
                    vf5Var = (vf5) view;
                    this.P4 = true;
                }
                if (vf5Var != null) {
                }
            }
        }
        return false;
    }

    public final void x1(View view) {
        if (this.e2 == null) {
            xj5 xj5Var = new xj5(8, null, getContext(), true);
            this.e2 = xj5Var;
            xj5Var.setAlpha(0.0f);
            this.e2.setVisibility(4);
            this.e2.setShowingDuration(3000L);
            this.b.addView(this.e2, g2i.d(-2, -2.0f, 51, 19.0f, 0.0f, 19.0f, 0.0f));
            boolean W = gd2.W(this.R2);
            xj5 xj5Var2 = this.e2;
            if (W) {
                xj5Var2.setText(rf6.M0(2131742873, null));
            } else {
                xj5Var2.setText(rf6.M0(2131742755, null));
            }
            this.e2.b();
        }
        this.e2.setExtraTranslationY(-pm.m);
        this.e2.c(view);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0244 A[EDGE_INSN: B:119:0x0244->B:120:0x0244 BREAK  A[LOOP:2: B:94:0x0200->B:101:0x023f], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:122:0x024e  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0264  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0285  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x028c  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0299  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x02ad A[LOOP:3: B:140:0x02a7->B:142:0x02ad, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:146:0x02bd  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x02d6  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x02ec  */
    /* JADX WARN: Removed duplicated region for block: B:164:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0271  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x019d A[LOOP:1: B:88:0x019b->B:89:0x019d, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0204  */
    /* JADX WARN: Type inference failed for: r0v30, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v7, types: [int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void y0(boolean z) {
        mx mxVar;
        md5 md5Var;
        dc5 dc5Var;
        mx mxVar2;
        boolean z2;
        int i;
        ArrayList arrayList;
        int i2;
        int size;
        int i3;
        ArrayList arrayList2;
        int i4;
        int i5;
        mx mxVar3;
        dc5 dc5Var2;
        boolean z3;
        pv pvVar;
        ?? r0;
        ?? r8;
        ed2 ed2Var;
        boolean z4;
        fd2 fd2Var;
        fd2 fd2Var2;
        rc9 J;
        b93 b93Var;
        rd5 rd5Var = this;
        md5 md5Var2 = rd5Var.H1;
        dc5 dc5Var3 = rd5Var.S3;
        if (dc5Var3 == null || (mxVar = rd5Var.I1) == null || rd5Var.S2 == null || rd5Var.k2) {
            return;
        }
        if (dc5Var3.b) {
            dc5Var3.setVisibleParticipant(true);
        }
        long G1 = z77.G1(rd5Var.S2.J);
        if (G1 != z77.G1(rd5Var.t2) && rd5Var.S2.d.f(G1) != null) {
            rd5Var.t2 = rd5Var.S2.J;
        }
        int childCount = mxVar.getChildCount();
        int i6 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        View view = null;
        int i7 = 0;
        for (int i8 = 0; i8 < childCount; i8++) {
            View childAt = mxVar.getChildAt(i8);
            rc9 J2 = mxVar.J(childAt);
            if (J2 != null && J2.b() != -1 && J2.c() != -1 && (view == null || childAt.getTop() < i6)) {
                i7 = J2.c();
                i6 = childAt.getTop();
                view = childAt;
            }
        }
        ArrayList arrayList3 = rd5Var.i2;
        arrayList3.clear();
        if (!u5) {
            arrayList3.addAll(rd5Var.S2.f);
        } else if (dc5Var3.b) {
            arrayList3.addAll(rd5Var.S2.f);
            fd2 fd2Var3 = dc5Var3.e;
            if (fd2Var3 != null) {
                arrayList3.remove(fd2Var3);
            }
        }
        if (mxVar.getItemAnimator() != null && !z) {
            mxVar.setItemAnimator(null);
        } else if (mxVar.getItemAnimator() == null && z) {
            mxVar.setItemAnimator(rd5Var.P1);
        }
        try {
            b93Var = new b93(md5Var2);
            try {
                try {
                    z2 = true;
                } catch (Exception e) {
                    e = e;
                    md5Var = md5Var2;
                    z2 = true;
                }
            } catch (Exception e2) {
                e = e2;
                md5Var = md5Var2;
                mxVar2 = mxVar;
                z2 = true;
                i = childCount;
                arrayList = arrayList3;
                i2 = i7;
                dc5Var = dc5Var3;
            }
        } catch (Exception e3) {
            e = e3;
            md5Var = md5Var2;
            dc5Var = dc5Var3;
            mxVar2 = mxVar;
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
                        dc5Var = dc5Var3;
                    } catch (Exception e4) {
                        e = e4;
                        dc5Var = dc5Var3;
                    }
                    try {
                        mxVar2 = mxVar;
                        try {
                            try {
                                try {
                                    try {
                                        arrayList = arrayList3;
                                        i2 = i9;
                                        i = childCount;
                                        rd5Var = this;
                                        md5Var = md5Var2;
                                        try {
                                            rd5Var.t1(md5Var2.O, md5Var2.x, md5Var2.d, md5Var2.e, md5Var2.f, md5Var2.h, md5Var2.n, md5Var2.r, md5Var2.s, md5Var2.w, md5Var2.K, md5Var2.L, md5Var2.M, md5Var2.N, md5Var2.y, md5Var2.H);
                                            md5Var.E();
                                            z2 = true;
                                            try {
                                                f48.a(rd5Var.k5, true).b(b93Var);
                                            } catch (Exception e5) {
                                                e = e5;
                                                qe4.g(e, z2);
                                                md5Var.f();
                                                ArrayList arrayList4 = rd5Var.S2.e;
                                                size = arrayList4.size();
                                                while (i3 < size) {
                                                }
                                                if (view != null) {
                                                }
                                                ArrayList arrayList5 = rd5Var.w2;
                                                arrayList5.clear();
                                                arrayList5.addAll(rd5Var.S2.g);
                                                ArrayList arrayList6 = rd5Var.x2;
                                                arrayList6.clear();
                                                arrayList2 = arrayList;
                                                arrayList6.addAll(arrayList2);
                                                ArrayList arrayList7 = rd5Var.y2;
                                                arrayList7.clear();
                                                arrayList7.addAll(rd5Var.S2.j);
                                                ArrayList arrayList8 = rd5Var.z2;
                                                arrayList8.clear();
                                                arrayList8.addAll(rd5Var.S2.m);
                                                ArrayList arrayList9 = rd5Var.A2;
                                                arrayList9.clear();
                                                arrayList9.addAll(rd5Var.S2.l);
                                                md5 md5Var3 = md5Var;
                                                rd5Var.B2 = md5Var3.J;
                                                i4 = i;
                                                i5 = 0;
                                                while (true) {
                                                    mxVar3 = mxVar2;
                                                    if (i5 < i4) {
                                                    }
                                                    i5++;
                                                    mxVar2 = mxVar3;
                                                }
                                                boolean c = dc5Var.c();
                                                dc5Var2 = dc5Var;
                                                if (dc5Var2.b) {
                                                    if (!arrayList2.isEmpty()) {
                                                    }
                                                    wd5 wd5Var = rd5Var.g4;
                                                    pvVar = rd5Var.d4;
                                                    wd5Var.G(pvVar, z2);
                                                    if (pvVar.getVisibility() == 0) {
                                                    }
                                                    if (u5) {
                                                    }
                                                    if (mxVar3.getVisibility() == 0) {
                                                    }
                                                    r0 = rd5Var.R3;
                                                    r0.clear();
                                                    r0.addAll(rd5Var.Q3);
                                                    while (r8 < r0.size()) {
                                                    }
                                                    ed2Var = rd5Var.S2;
                                                    if (ed2Var != null) {
                                                    }
                                                    ed2 ed2Var2 = rd5Var.S2;
                                                    if (ed2Var2 != null) {
                                                    }
                                                    rd5Var.q5.a(z4, z);
                                                    if (z4 == rd5Var.x4) {
                                                    }
                                                }
                                                z3 = false;
                                                wd5 wd5Var2 = rd5Var.g4;
                                                pvVar = rd5Var.d4;
                                                wd5Var2.G(pvVar, z2);
                                                if (pvVar.getVisibility() == 0) {
                                                }
                                                if (u5) {
                                                }
                                                if (mxVar3.getVisibility() == 0) {
                                                }
                                                r0 = rd5Var.R3;
                                                r0.clear();
                                                r0.addAll(rd5Var.Q3);
                                                while (r8 < r0.size()) {
                                                }
                                                ed2Var = rd5Var.S2;
                                                if (ed2Var != null) {
                                                }
                                                ed2 ed2Var22 = rd5Var.S2;
                                                if (ed2Var22 != null) {
                                                }
                                                rd5Var.q5.a(z4, z);
                                                if (z4 == rd5Var.x4) {
                                                }
                                            }
                                        } catch (Exception e6) {
                                            e = e6;
                                            z2 = true;
                                        }
                                    } catch (Exception e7) {
                                        e = e7;
                                        rd5Var = this;
                                        arrayList = arrayList3;
                                        i2 = i9;
                                        z2 = true;
                                        i = childCount;
                                        md5Var = md5Var2;
                                        qe4.g(e, z2);
                                        md5Var.f();
                                        ArrayList arrayList42 = rd5Var.S2.e;
                                        size = arrayList42.size();
                                        while (i3 < size) {
                                        }
                                        if (view != null) {
                                        }
                                        ArrayList arrayList52 = rd5Var.w2;
                                        arrayList52.clear();
                                        arrayList52.addAll(rd5Var.S2.g);
                                        ArrayList arrayList62 = rd5Var.x2;
                                        arrayList62.clear();
                                        arrayList2 = arrayList;
                                        arrayList62.addAll(arrayList2);
                                        ArrayList arrayList72 = rd5Var.y2;
                                        arrayList72.clear();
                                        arrayList72.addAll(rd5Var.S2.j);
                                        ArrayList arrayList82 = rd5Var.z2;
                                        arrayList82.clear();
                                        arrayList82.addAll(rd5Var.S2.m);
                                        ArrayList arrayList92 = rd5Var.A2;
                                        arrayList92.clear();
                                        arrayList92.addAll(rd5Var.S2.l);
                                        md5 md5Var32 = md5Var;
                                        rd5Var.B2 = md5Var32.J;
                                        i4 = i;
                                        i5 = 0;
                                        while (true) {
                                            mxVar3 = mxVar2;
                                            if (i5 < i4) {
                                            }
                                            i5++;
                                            mxVar2 = mxVar3;
                                        }
                                        boolean c2 = dc5Var.c();
                                        dc5Var2 = dc5Var;
                                        if (dc5Var2.b) {
                                        }
                                        z3 = false;
                                        wd5 wd5Var22 = rd5Var.g4;
                                        pvVar = rd5Var.d4;
                                        wd5Var22.G(pvVar, z2);
                                        if (pvVar.getVisibility() == 0) {
                                        }
                                        if (u5) {
                                        }
                                        if (mxVar3.getVisibility() == 0) {
                                        }
                                        r0 = rd5Var.R3;
                                        r0.clear();
                                        r0.addAll(rd5Var.Q3);
                                        while (r8 < r0.size()) {
                                        }
                                        ed2Var = rd5Var.S2;
                                        if (ed2Var != null) {
                                        }
                                        ed2 ed2Var222 = rd5Var.S2;
                                        if (ed2Var222 != null) {
                                        }
                                        rd5Var.q5.a(z4, z);
                                        if (z4 == rd5Var.x4) {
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
                            md5Var = md5Var2;
                            qe4.g(e, z2);
                            md5Var.f();
                            ArrayList arrayList422 = rd5Var.S2.e;
                            size = arrayList422.size();
                            while (i3 < size) {
                            }
                            if (view != null) {
                            }
                            ArrayList arrayList522 = rd5Var.w2;
                            arrayList522.clear();
                            arrayList522.addAll(rd5Var.S2.g);
                            ArrayList arrayList622 = rd5Var.x2;
                            arrayList622.clear();
                            arrayList2 = arrayList;
                            arrayList622.addAll(arrayList2);
                            ArrayList arrayList722 = rd5Var.y2;
                            arrayList722.clear();
                            arrayList722.addAll(rd5Var.S2.j);
                            ArrayList arrayList822 = rd5Var.z2;
                            arrayList822.clear();
                            arrayList822.addAll(rd5Var.S2.m);
                            ArrayList arrayList922 = rd5Var.A2;
                            arrayList922.clear();
                            arrayList922.addAll(rd5Var.S2.l);
                            md5 md5Var322 = md5Var;
                            rd5Var.B2 = md5Var322.J;
                            i4 = i;
                            i5 = 0;
                            while (true) {
                                mxVar3 = mxVar2;
                                if (i5 < i4) {
                                }
                                i5++;
                                mxVar2 = mxVar3;
                            }
                            boolean c22 = dc5Var.c();
                            dc5Var2 = dc5Var;
                            if (dc5Var2.b) {
                            }
                            z3 = false;
                            wd5 wd5Var222 = rd5Var.g4;
                            pvVar = rd5Var.d4;
                            wd5Var222.G(pvVar, z2);
                            if (pvVar.getVisibility() == 0) {
                            }
                            if (u5) {
                            }
                            if (mxVar3.getVisibility() == 0) {
                            }
                            r0 = rd5Var.R3;
                            r0.clear();
                            r0.addAll(rd5Var.Q3);
                            while (r8 < r0.size()) {
                            }
                            ed2Var = rd5Var.S2;
                            if (ed2Var != null) {
                            }
                            ed2 ed2Var2222 = rd5Var.S2;
                            if (ed2Var2222 != null) {
                            }
                            rd5Var.q5.a(z4, z);
                            if (z4 == rd5Var.x4) {
                            }
                        }
                    } catch (Exception e11) {
                        e = e11;
                        mxVar2 = mxVar;
                        i = childCount;
                        arrayList = arrayList3;
                        i2 = i9;
                        md5Var = md5Var2;
                        qe4.g(e, z2);
                        md5Var.f();
                        ArrayList arrayList4222 = rd5Var.S2.e;
                        size = arrayList4222.size();
                        while (i3 < size) {
                        }
                        if (view != null) {
                        }
                        ArrayList arrayList5222 = rd5Var.w2;
                        arrayList5222.clear();
                        arrayList5222.addAll(rd5Var.S2.g);
                        ArrayList arrayList6222 = rd5Var.x2;
                        arrayList6222.clear();
                        arrayList2 = arrayList;
                        arrayList6222.addAll(arrayList2);
                        ArrayList arrayList7222 = rd5Var.y2;
                        arrayList7222.clear();
                        arrayList7222.addAll(rd5Var.S2.j);
                        ArrayList arrayList8222 = rd5Var.z2;
                        arrayList8222.clear();
                        arrayList8222.addAll(rd5Var.S2.m);
                        ArrayList arrayList9222 = rd5Var.A2;
                        arrayList9222.clear();
                        arrayList9222.addAll(rd5Var.S2.l);
                        md5 md5Var3222 = md5Var;
                        rd5Var.B2 = md5Var3222.J;
                        i4 = i;
                        i5 = 0;
                        while (true) {
                            mxVar3 = mxVar2;
                            if (i5 < i4) {
                            }
                            i5++;
                            mxVar2 = mxVar3;
                        }
                        boolean c222 = dc5Var.c();
                        dc5Var2 = dc5Var;
                        if (dc5Var2.b) {
                        }
                        z3 = false;
                        wd5 wd5Var2222 = rd5Var.g4;
                        pvVar = rd5Var.d4;
                        wd5Var2222.G(pvVar, z2);
                        if (pvVar.getVisibility() == 0) {
                        }
                        if (u5) {
                        }
                        if (mxVar3.getVisibility() == 0) {
                        }
                        r0 = rd5Var.R3;
                        r0.clear();
                        r0.addAll(rd5Var.Q3);
                        while (r8 < r0.size()) {
                        }
                        ed2Var = rd5Var.S2;
                        if (ed2Var != null) {
                        }
                        ed2 ed2Var22222 = rd5Var.S2;
                        if (ed2Var22222 != null) {
                        }
                        rd5Var.q5.a(z4, z);
                        if (z4 == rd5Var.x4) {
                        }
                    }
                } catch (Exception e12) {
                    e = e12;
                    i2 = i7;
                    dc5Var = dc5Var3;
                    mxVar2 = mxVar;
                    i = childCount;
                    arrayList = arrayList3;
                }
            } catch (Exception e13) {
                e = e13;
                md5Var = md5Var2;
                arrayList = arrayList3;
                i2 = i7;
                dc5Var = dc5Var3;
                mxVar2 = mxVar;
                i = childCount;
            }
        } catch (Exception e14) {
            e = e14;
            md5Var = md5Var2;
            i = childCount;
            arrayList = arrayList3;
            i2 = i7;
            dc5Var = dc5Var3;
            mxVar2 = mxVar;
            qe4.g(e, z2);
            md5Var.f();
            ArrayList arrayList42222 = rd5Var.S2.e;
            size = arrayList42222.size();
            while (i3 < size) {
            }
            if (view != null) {
            }
            ArrayList arrayList52222 = rd5Var.w2;
            arrayList52222.clear();
            arrayList52222.addAll(rd5Var.S2.g);
            ArrayList arrayList62222 = rd5Var.x2;
            arrayList62222.clear();
            arrayList2 = arrayList;
            arrayList62222.addAll(arrayList2);
            ArrayList arrayList72222 = rd5Var.y2;
            arrayList72222.clear();
            arrayList72222.addAll(rd5Var.S2.j);
            ArrayList arrayList82222 = rd5Var.z2;
            arrayList82222.clear();
            arrayList82222.addAll(rd5Var.S2.m);
            ArrayList arrayList92222 = rd5Var.A2;
            arrayList92222.clear();
            arrayList92222.addAll(rd5Var.S2.l);
            md5 md5Var32222 = md5Var;
            rd5Var.B2 = md5Var32222.J;
            i4 = i;
            i5 = 0;
            while (true) {
                mxVar3 = mxVar2;
                if (i5 < i4) {
                }
                i5++;
                mxVar2 = mxVar3;
            }
            boolean c2222 = dc5Var.c();
            dc5Var2 = dc5Var;
            if (dc5Var2.b) {
            }
            z3 = false;
            wd5 wd5Var22222 = rd5Var.g4;
            pvVar = rd5Var.d4;
            wd5Var22222.G(pvVar, z2);
            if (pvVar.getVisibility() == 0) {
            }
            if (u5) {
            }
            if (mxVar3.getVisibility() == 0) {
            }
            r0 = rd5Var.R3;
            r0.clear();
            r0.addAll(rd5Var.Q3);
            while (r8 < r0.size()) {
            }
            ed2Var = rd5Var.S2;
            if (ed2Var != null) {
            }
            ed2 ed2Var222222 = rd5Var.S2;
            if (ed2Var222222 != null) {
            }
            rd5Var.q5.a(z4, z);
            if (z4 == rd5Var.x4) {
            }
        }
        ArrayList arrayList422222 = rd5Var.S2.e;
        size = arrayList422222.size();
        for (i3 = 0; i3 < size; i3++) {
            ((xyb) arrayList422222.get(i3)).lastActiveDate = r3.active_date;
        }
        if (view != null) {
            rd5Var.Q1.g1(i2, view.getTop() - mxVar2.getPaddingTop());
        }
        ArrayList arrayList522222 = rd5Var.w2;
        arrayList522222.clear();
        arrayList522222.addAll(rd5Var.S2.g);
        ArrayList arrayList622222 = rd5Var.x2;
        arrayList622222.clear();
        arrayList2 = arrayList;
        arrayList622222.addAll(arrayList2);
        ArrayList arrayList722222 = rd5Var.y2;
        arrayList722222.clear();
        arrayList722222.addAll(rd5Var.S2.j);
        ArrayList arrayList822222 = rd5Var.z2;
        arrayList822222.clear();
        arrayList822222.addAll(rd5Var.S2.m);
        ArrayList arrayList922222 = rd5Var.A2;
        arrayList922222.clear();
        arrayList922222.addAll(rd5Var.S2.l);
        md5 md5Var322222 = md5Var;
        rd5Var.B2 = md5Var322222.J;
        i4 = i;
        i5 = 0;
        while (true) {
            mxVar3 = mxVar2;
            if (i5 < i4) {
                break;
            }
            View childAt2 = mxVar3.getChildAt(i5);
            if (((childAt2 instanceof vf5) || (childAt2 instanceof yd5)) && (J = mxVar3.J(childAt2)) != null) {
                if (childAt2 instanceof vf5) {
                    ((vf5) childAt2).setDrawDivider(J.b() != md5Var322222.J + (-2) ? z2 : false);
                } else {
                    ((yd5) childAt2).setDrawDivider(J.b() != md5Var322222.J + (-2) ? z2 : false);
                }
            }
            i5++;
            mxVar2 = mxVar3;
        }
        boolean c22222 = dc5Var.c();
        dc5Var2 = dc5Var;
        if (dc5Var2.b && (fd2Var2 = dc5Var2.e) != null && !ed2.E(fd2Var2.a, fd2Var2.b, rd5Var.S2)) {
            if (!arrayList2.isEmpty()) {
                z3 = false;
                rd5Var.R0(null);
            } else if (c22222) {
                z3 = false;
                rd5Var.R0((fd2) arrayList2.get(0));
            }
            wd5 wd5Var222222 = rd5Var.g4;
            pvVar = rd5Var.d4;
            wd5Var222222.G(pvVar, z2);
            if (pvVar.getVisibility() == 0) {
                pm.a4(pvVar);
            }
            if (u5) {
                rd5Var.f4.I(rd5Var.e4, z2);
            }
            if (mxVar3.getVisibility() == 0) {
                pm.a4(mxVar3);
            }
            r0 = rd5Var.R3;
            r0.clear();
            r0.addAll(rd5Var.Q3);
            for (r8 = z3; r8 < r0.size(); r8++) {
                ((qe5) r0.get(r8)).j(z2);
            }
            ed2Var = rd5Var.S2;
            if (ed2Var != null && dc5Var2.b && (fd2Var = dc5Var2.e) != null) {
                ed2Var.d.f(z77.G1(fd2Var.a.peer));
            }
            ed2 ed2Var2222222 = rd5Var.S2;
            z4 = (ed2Var2222222 != null || ed2Var2222222.f.isEmpty()) ? z3 : z2;
            rd5Var.q5.a(z4, z);
            if (z4 == rd5Var.x4) {
                rd5Var.x4 = z4;
                if (u5) {
                    rd5Var.b.requestLayout();
                    return;
                }
                return;
            }
            return;
        }
        z3 = false;
        wd5 wd5Var2222222 = rd5Var.g4;
        pvVar = rd5Var.d4;
        wd5Var2222222.G(pvVar, z2);
        if (pvVar.getVisibility() == 0) {
        }
        if (u5) {
        }
        if (mxVar3.getVisibility() == 0) {
        }
        r0 = rd5Var.R3;
        r0.clear();
        r0.addAll(rd5Var.Q3);
        while (r8 < r0.size()) {
        }
        ed2Var = rd5Var.S2;
        if (ed2Var != null) {
            ed2Var.d.f(z77.G1(fd2Var.a.peer));
        }
        ed2 ed2Var22222222 = rd5Var.S2;
        if (ed2Var22222222 != null) {
        }
        rd5Var.q5.a(z4, z);
        if (z4 == rd5Var.x4) {
        }
    }

    public final void y1() {
        ed2 ed2Var = this.S2;
        if (ed2Var == null || ed2Var.b == null) {
            return;
        }
        wke wkeVar = new wke();
        ed2 ed2Var2 = this.S2;
        wkeVar.call = ed2Var2.h(ed2Var2.a);
        wkeVar.join_muted = Boolean.valueOf(this.S2.b.join_muted);
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(this.m1.a);
        tq3 tq3Var = Utilities.d;
        Objects.requireNonNull(tq3Var);
        connectionsManager.sendRequestTyped(wkeVar, new xe2(tq3Var, (byte) 0), new pb5(this, (byte) 1));
    }

    @Override // sy0
    public final boolean z() {
        return false;
    }

    public final void z0(xd5 xd5Var, boolean z) {
        if (this.L) {
            return;
        }
        if (!z) {
            if (xd5Var.getRenderer() != null) {
                xd5Var.getRenderer().setPrimaryView(null);
                xd5Var.setRenderer(null);
                return;
            }
            return;
        }
        if (xd5Var.getRenderer() == null) {
            xd5Var.setRenderer(qe5.c(this.Q3, this.S3, xd5Var, null, null, xd5Var.getParticipant(), this.S2, this));
        }
    }

    public final void z1(boolean z) {
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        ed2 ed2Var = this.S2;
        kvf kvfVar = this.t1;
        kvf kvfVar2 = this.p1;
        kvf kvfVar3 = this.r1;
        kvf kvfVar4 = this.o1;
        kvf kvfVar5 = this.q1;
        kvf kvfVar6 = this.s1;
        kvf kvfVar7 = this.u1;
        zb5 zb5Var = this.n1;
        boolean z7 = false;
        if (ed2Var == null || ed2Var.k()) {
            zb5Var.c(kvfVar7, this.N2 > 0.1f, z);
            zb5Var.c(kvfVar6, this.N2 > 0.1f, z);
            zb5Var.c(kvfVar3, this.N2 > 0.1f, z);
            zb5Var.c(kvfVar5, false, z);
            zb5Var.c(kvfVar4, false, z);
            zb5Var.c(kvfVar2, false, z);
            zb5Var.c(kvfVar, false, z);
            return;
        }
        boolean z8 = VoIPService.getSharedInstance() != null && VoIPService.getSharedInstance().getVideoState(false) == 2;
        xyb xybVar = (xyb) this.S2.d.f(z77.G1(this.t2));
        boolean z9 = (xybVar == null || xybVar.can_self_unmute || !xybVar.muted || B0()) ? false : true;
        Boolean bool = this.l5;
        if (bool != null) {
            z2 = bool.booleanValue();
        } else {
            tyb tybVar = this.S2.b;
            z2 = tybVar != null && tybVar.messages_enabled;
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
        zb5Var.c(kvfVar7, true, z);
        zb5Var.c(kvfVar6, true, z);
        zb5Var.c(kvfVar5, z4, z);
        zb5Var.c(kvfVar4, z7, z);
        zb5Var.c(kvfVar3, z3, z);
        zb5Var.c(kvfVar2, z5, z);
        zb5Var.c(kvfVar, z2, z);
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

    @Override // ka4
    public final void G0(float f, int i) {
    }

    @Override // org.telegram.messenger.voip.VoIPService.StateListener
    public final void onMediaStateUpdated(int i, int i2) {
    }
}

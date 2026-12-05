// default package

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.app.KeyguardManager;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.PowerManager;
import android.text.Layout;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.transition.ChangeBounds;
import android.transition.Fade;
import android.transition.Transition;
import android.transition.TransitionManager;
import android.transition.TransitionSet;
import android.util.Property;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityManager;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.WeakHashMap;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.voip.EncryptionKeyEmojifier;
import org.telegram.messenger.voip.Instance;
import org.telegram.messenger.voip.VideoCapturerDevice;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.messenger.voip.VoIPServiceState;
import org.telegram.messenger.voip.VoipAudioManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
import org.webrtc.EglBase;
import org.webrtc.MediaStreamTrack;
import org.webrtc.RendererCommon;
import org.webrtc.VideoSink;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class esc implements VoIPService.StateListener, nt7 {
    public static esc m1;
    public AnimatorSet A0;
    public boolean B0;
    public boolean C0;
    public boolean D0;
    public ds5 E;
    public boolean E0;
    public TextView F;
    public float F0;
    public wtc G;
    public boolean G0;
    public dsc H;
    public boolean H0;
    public ImageView I;
    public boolean I0;
    public ImageView J;
    public boolean J0;
    public int K;
    public long K0;
    public c51 L;
    public int M;
    public rsc M0;
    public ijc N;
    public puc N0;
    public zvb O;
    public puc O0;
    public FrameLayout P;
    public ValueAnimator P0;
    public u8 Q;
    public hp0 R;
    public boolean R0;
    public g7 S;
    public TextView T;
    public dy0 U;
    public boolean U0;
    public v54 V;
    public float V0;
    public float W0;
    public float X0;
    public asc Y;
    public float Y0;
    public mrc Z;
    public float Z0;
    public final int a;
    public mrc a0;
    public boolean a1;
    public Activity b;
    public boolean b0;
    public float b1;
    public final TLRPC.User c;
    public mub c0;
    public float c1;
    public final TLRPC.User d;
    public ztc d0;
    public int d1;
    public wuc e;
    public ztc e0;
    public int e1;
    public wuc f;
    public o4 f0;
    public boolean g0;
    public boolean g1;
    public wuc h;
    public View h0;
    public boolean h1;
    public View i0;
    public ValueAnimator i1;
    public crc j0;
    public boolean j1;
    public ztc k1;
    public boolean l1;
    public boolean m0;
    public bsc n;
    public boolean n0;
    public yrc o0;
    public int p0;
    public int q0;
    public WindowInsets r0;
    public zrc s;
    public boolean s0;
    public float t0;
    public xrc u0;
    public int v0;
    public ouc w;
    public AccessibilityManager w0;
    public luc x;
    public quc y;
    public boolean z0;
    public final brc r = new brc();
    public final bf0[] W = new bf0[4];
    public final Drawable[] X = new Drawable[4];
    public final Paint k0 = new Paint();
    public final Paint l0 = new Paint();
    public boolean x0 = true;
    public float y0 = 1.0f;
    public final co L0 = new co((int[]) null);
    public final wwb Q0 = new wwb(this, 16);
    public final prc S0 = new prc(this, 12);
    public final prc T0 = new prc(this, 13);
    public float f1 = 1.0f;

    public esc(int i) {
        this.a = i;
        this.c = kh7.s1(i).X1(Long.valueOf(nic.h(i).e()));
        VoIPServiceState sharedState = VoIPService.getSharedState();
        if (sharedState == null) {
            return;
        }
        this.d = sharedState.getUser();
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().registerStateListener(this);
        }
        sharedState.isOutgoing();
        this.q0 = -1;
        this.p0 = sharedState.getCallState();
        rt7.e().b(this, rt7.T4);
        rt7.f(i).b(this, rt7.R4);
        rt7.e().b(this, rt7.n4);
        rt7.e().b(this, rt7.F2);
        rt7.e().b(this, rt7.L5);
    }

    public static void h(int[] iArr, int i) {
        esc escVar = m1;
        if (escVar != null) {
            if (i == 101) {
                if (VoIPService.getSharedState() == null) {
                    escVar.u0.b();
                    return;
                }
                if (iArr.length > 0 && iArr[0] == 0) {
                    escVar.i(new wua((byte) 12));
                } else if (!escVar.b.shouldShowRequestPermissionRationale("android.permission.RECORD_AUDIO")) {
                    if (VoIPService.getSharedState() != null) {
                        VoIPService.getSharedState().declineIncomingCall();
                    }
                    psc.h(escVar.b, new prc(escVar, (byte) 4), i);
                    return;
                }
            }
            if (i == 102) {
                if (VoIPService.getSharedState() == null) {
                    escVar.u0.b();
                } else {
                    if (iArr.length <= 0 || iArr[0] != 0) {
                        return;
                    }
                    escVar.t();
                }
            }
        }
    }

    public static void n(Activity activity, int i) {
        int size;
        esc escVar = m1;
        if (escVar != null && escVar.u0.getParent() == null) {
            esc escVar2 = m1;
            if (escVar2 != null) {
                escVar2.d0.d.e();
                m1.e0.d.e();
                m1.c0.e();
                xrc xrcVar = m1.u0;
                if (xrcVar != null) {
                    xrcVar.d();
                }
                m1.b();
            }
            m1 = null;
        }
        if (m1 != null || activity.isFinishing()) {
            return;
        }
        boolean z = vsc.d() != null;
        if (VoIPService.getSharedState() == null || VoIPService.getSharedState().getUser() == null) {
            return;
        }
        esc escVar3 = new esc(i);
        escVar3.b = activity;
        m1 = escVar3;
        xrc xrcVar2 = new xrc(activity, !z, escVar3);
        m1.J0 = ((KeyguardManager) activity.getSystemService("keyguard")).inKeyguardRestrictedInputMode();
        ((PowerManager) activity.getSystemService("power")).isInteractive();
        m1.getClass();
        xrcVar2.setLockOnScreen(m1.J0);
        escVar3.u0 = xrcVar2;
        orc orcVar = new orc(escVar3, (byte) 3);
        WeakHashMap weakHashMap = zoc.a;
        roc.i(xrcVar2, orcVar);
        ((WindowManager) activity.getSystemService("window")).addView(xrcVar2, iuc.a());
        escVar3.t0 = ViewConfiguration.get(activity).getScaledTouchSlop();
        escVar3.w0 = (AccessibilityManager) activity.getSystemService(AccessibilityManager.class);
        zrc zrcVar = new zrc(escVar3, activity);
        zrcVar.setClipToPadding(false);
        zrcVar.setClipChildren(false);
        zrcVar.setBackgroundColor(-16777216);
        escVar3.x();
        escVar3.s = zrcVar;
        VoIPServiceState sharedState = VoIPService.getSharedState();
        boolean z2 = sharedState != null && sharedState.isConference();
        brc brcVar = escVar3.r;
        escVar3.w = new ouc(activity, z2, brcVar);
        ztc ztcVar = new ztc(activity, false, true, false, false);
        escVar3.d0 = ztcVar;
        RendererCommon.ScalingType scalingType = RendererCommon.ScalingType.SCALE_ASPECT_FIT;
        ztcVar.d.setScalingType(scalingType);
        escVar3.d0.d.setEnableHardwareScaler(true);
        escVar3.d0.d.setRotateTextureWithScreen(true);
        escVar3.d0.b0 = (byte) 1;
        zrcVar.addView(escVar3.w, j0f.c(-1.0f, -1));
        TLRPC.User user = escVar3.d;
        luc lucVar = new luc(activity, user, brcVar);
        escVar3.x = lucVar;
        zrcVar.addView(lucVar, j0f.c(-1.0f, -1));
        quc qucVar = new quc(activity);
        byte b = 2;
        if (rc6.e(512)) {
            int i2 = lvb.a;
            Calendar calendar = Calendar.getInstance();
            calendar.setTimeInMillis(System.currentTimeMillis());
            int i3 = calendar.get(2);
            int i4 = calendar.get(5);
            calendar.get(12);
            calendar.get(11);
            if ((i3 == 11 && i4 >= 24 && i4 <= 31) || (i3 == 0 && i4 == 1)) {
                qucVar.a = new cva(0);
            }
        }
        escVar3.y = qucVar;
        zrcVar.addView(qucVar, j0f.c(220.0f, -1));
        zrcVar.addView(escVar3.d0);
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        new we0(orientation, new int[]{-14994098, -14328963}).f(ng9.I0(1), new lxb(escVar3, (byte) 1), 0L);
        mrc mrcVar = new mrc(activity);
        escVar3.Z = mrcVar;
        mrcVar.setDelegate(new orc(escVar3, b));
        escVar3.Z.d(1.0f, 1.0f);
        escVar3.b0 = true;
        ztc ztcVar2 = new ztc(activity, true, false);
        escVar3.e0 = ztcVar2;
        ztcVar2.d.setIsCamera(true);
        escVar3.e0.d.setUseCameraRotation(true);
        escVar3.Z.setOnTapListener(new qrc(escVar3, (byte) 1));
        escVar3.e0.d.setMirror(true);
        escVar3.Z.addView(escVar3.e0);
        mrc mrcVar2 = new mrc(activity);
        escVar3.a0 = mrcVar2;
        mrcVar2.T = true;
        mrcVar2.c(true, false);
        mub mubVar = new mub(activity);
        escVar3.c0 = mubVar;
        mubVar.setEnableHardwareScaler(true);
        escVar3.c0.setIsCamera(false);
        escVar3.c0.setFpsReduction(30.0f);
        escVar3.c0.setScalingType(scalingType);
        escVar3.a0.addView(escVar3.c0, j0f.e(-1, -2, 17));
        escVar3.a0.setOnTapListener(new qrc(escVar3, b));
        escVar3.a0.setVisibility(8);
        zrcVar.addView(escVar3.Z, j0f.c(-2.0f, -2));
        zrcVar.addView(escVar3.a0);
        View view = new View(activity);
        escVar3.h0 = view;
        view.setBackground(new GradientDrawable(orientation, new int[]{0, mo2.o(-16777216, rt7.K1)}));
        zrcVar.addView(escVar3.h0, j0f.e(-1, rt7.p2, 80));
        View view2 = new View(activity);
        escVar3.i0 = view2;
        view2.setBackground(new GradientDrawable(orientation, new int[]{mo2.o(-16777216, rt7.m1), 0}));
        zrcVar.addView(escVar3.i0, j0f.e(-1, rt7.p2, 48));
        zvb zvbVar = new zvb((byte) 23, activity, escVar3);
        escVar3.O = zvbVar;
        zvbVar.setOrientation(0);
        escVar3.O.setPadding(0, 0, 0, pl.M(30.0f));
        escVar3.O.setClipToPadding(false);
        escVar3.O.setContentDescription(ag6.M0(2131742895, null));
        escVar3.O.setOnClickListener(new qrc(escVar3, (byte) 3));
        escVar3.Q = new u8(activity, brcVar);
        FrameLayout frameLayout = new FrameLayout(activity);
        escVar3.P = frameLayout;
        frameLayout.addView(escVar3.Q, j0f.d(-2, -2.0f, 3, 0.0f, 16.0f, 0.0f, 0.0f));
        escVar3.P.setVisibility(8);
        escVar3.P.setOnClickListener(new qrc(escVar3, (byte) 4));
        g7 g7Var = new g7(activity, brcVar);
        escVar3.S = g7Var;
        g7Var.setOrientation(1);
        TextView textView = new TextView(activity);
        escVar3.T = textView;
        textView.setText(ag6.M0(2131743084, null));
        escVar3.T.setTextSize(1, 15.0f);
        escVar3.T.setTypeface(pl.o());
        escVar3.T.setTextColor(-1);
        escVar3.T.setGravity(17);
        dy0 dy0Var = new dy0((byte) 9, activity, escVar3);
        escVar3.U = dy0Var;
        dy0Var.setTextSize(1, 15.0f);
        escVar3.U.setTextColor(-1);
        escVar3.U.setGravity(17);
        escVar3.U.setText(ag6.a0("CallEmojiKeyTooltip", null, 2131752600, TextUtils.ellipsize(bjc.k(user, true), escVar3.U.getPaint(), pl.M(300.0f), TextUtils.TruncateAt.END)));
        escVar3.S.setVisibility(8);
        escVar3.S.addView(escVar3.T);
        escVar3.S.addView(escVar3.U, j0f.k(0.0f, 8.0f, 0.0f, 0.0f, -2, -2));
        escVar3.S.setPadding(pl.M(18.0f), pl.M(80.0f), pl.M(18.0f), pl.M(18.0f));
        int i5 = 0;
        while (i5 < 4) {
            bf0 bf0Var = new bf0(activity);
            bf0[] bf0VarArr = escVar3.W;
            bf0VarArr[i5] = bf0Var;
            bf0VarArr[i5].getImageReceiver().S0 = true;
            escVar3.O.addView(bf0VarArr[i5], j0f.k(i5 == 0 ? 0.0f : 6.0f, 0.0f, 0.0f, 0.0f, 25, 25));
            i5++;
        }
        asc ascVar = new asc(escVar3, activity);
        escVar3.Y = ascVar;
        ascVar.setOrientation(1);
        escVar3.Y.setFocusable(true);
        escVar3.Y.setFocusableInTouchMode(true);
        escVar3.E = new ds5(activity);
        pc0 pc0Var = new pc0((hvb) null);
        pc0Var.q(user);
        ds5 ds5Var = escVar3.E;
        int i6 = escVar3.a;
        ds5Var.b.n(lr5.m(i6, 0, user), null, pc0Var, user);
        escVar3.E.setRoundRadius(pl.M(135.0f) / 2);
        TextView textView2 = new TextView(activity);
        escVar3.F = textView2;
        textView2.setTextSize(1, 28.0f);
        escVar3.F.setText(ux3.m(ix2.m(0, user.first_name, user.last_name), escVar3.F.getPaint().getFontMetricsInt(), false, null, 0));
        escVar3.F.setMaxLines(2);
        escVar3.F.setEllipsize(TextUtils.TruncateAt.END);
        escVar3.F.setTextColor(-1);
        escVar3.F.setGravity(1);
        escVar3.F.setImportantForAccessibility(2);
        escVar3.Y.addView(escVar3.F, j0f.t(-2, -2, 1, 8, 0, 8, 6));
        wtc wtcVar = new wtc(activity);
        wtcVar.a = new TextView[2];
        int i7 = 0;
        for (int i8 = 2; i7 < i8; i8 = 2) {
            wtcVar.a[i7] = new TextView(activity);
            wtcVar.a[i7].setTextSize(1, 15.0f);
            wtcVar.a[i7].setTextColor(-1);
            wtcVar.a[i7].setGravity(1);
            wtcVar.addView(wtcVar.a[i7]);
            i7++;
        }
        FrameLayout frameLayout2 = new FrameLayout(activity);
        wtcVar.c = frameLayout2;
        uu8 uu8Var = new uu8(wtcVar, activity, brcVar);
        uu8Var.setTextSize(1, 15.0f);
        uu8Var.setTextColor(-1);
        uu8Var.setGravity(1);
        uu8Var.setPadding(pl.M(12.0f), pl.M(2.0f), pl.M(12.0f), pl.M(2.0f));
        uu8Var.setText(ag6.M0(2131742810, null));
        frameLayout2.addView(uu8Var, j0f.d(-2, -2.0f, 1, 0.0f, 0.0f, 0.0f, 0.0f));
        frameLayout2.setVisibility(8);
        wtcVar.addView(frameLayout2, j0f.d(-1, -2.0f, 0, 0.0f, 44.0f, 0.0f, 0.0f));
        TextView textView3 = new TextView(activity);
        wtcVar.b = textView3;
        textView3.setTextSize(1, 15.0f);
        textView3.setTextColor(-1);
        textView3.setGravity(1);
        wtcVar.addView(textView3, j0f.d(-1, -2.0f, 0, 0.0f, 22.0f, 0.0f, 0.0f));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(ag6.M0(2131742846, null));
        SpannableString spannableString = new SpannableString(".");
        spannableString.setSpan(new jrc(new View[]{textView3}), 0, 1, 33);
        spannableStringBuilder.append((CharSequence) spannableString);
        textView3.setText(spannableStringBuilder);
        textView3.setVisibility(8);
        auc aucVar = new auc(activity);
        wtcVar.d = aucVar;
        wtcVar.addView(aucVar, j0f.c(-2.0f, -1));
        escVar3.G = wtcVar;
        WeakHashMap weakHashMap2 = zoc.a;
        wtcVar.setImportantForAccessibility(4);
        escVar3.Y.addView(escVar3.G, j0f.t(-2, -2, 1, 0, 0, 0, 6));
        if (sharedState != null && sharedState.getUser() != null && sharedState.isConference() && sharedState.getGroupCall() != null) {
            dsc dscVar = new dsc(activity);
            escVar3.H = dscVar;
            long j = sharedState.getUser().id;
            ArrayList<TLRPC.GroupCallParticipant> groupParticipants = sharedState.getGroupParticipants();
            int i9 = sharedState.getGroupCall().participants_count;
            if (groupParticipants != null) {
                size = groupParticipants.size();
            } else if (i9 <= 0) {
                dscVar.setVisibility(8);
                escVar3.Y.addView(escVar3.H, j0f.k(0.0f, 22.0f, 0.0f, 0.0f, -1, 30));
            } else {
                size = 0;
            }
            int max = Math.max(i9, size);
            int min = Math.min(3, groupParticipants == null ? 0 : groupParticipants.size());
            gd0 gd0Var = dscVar.b;
            gd0Var.i(min);
            int i10 = 0;
            while (i10 < min) {
                gd0Var.j(i10, i6, kh7.s1(i6).b2(uh3.n(groupParticipants.get(i10).peer)));
                i10++;
                j = j;
            }
            long j2 = j;
            gd0Var.a(false, true);
            if (max == 1 && (groupParticipants == null || groupParticipants.size() == 0 || (groupParticipants.size() == 1 && uh3.n(groupParticipants.get(0).peer) == j2))) {
                dscVar.setVisibility(8);
            } else {
                dscVar.c = new asb(ag6.H(',', "Participants", max), 14.0f, pl.o());
                dscVar.setVisibility(0);
                dscVar.invalidate();
            }
            escVar3.Y.addView(escVar3.H, j0f.k(0.0f, 22.0f, 0.0f, 0.0f, -1, 30));
        }
        escVar3.Y.setClipChildren(false);
        escVar3.Y.setClipToPadding(false);
        escVar3.Y.setPadding(0, 0, 0, pl.M(15.0f));
        escVar3.V = new v54(activity);
        escVar3.R = new hp0(activity, brcVar);
        escVar3.V.setAlpha(0.0f);
        escVar3.R.setVisibility(8);
        zrcVar.addView(escVar3.E, j0f.d(rt7.h3, 204.0f, 1, 0.0f, 93.0f, 0.0f, 0.0f));
        zrcVar.addView(escVar3.Y, j0f.d(-1, -2.0f, 0, 0.0f, 135.0f, 0.0f, 0.0f));
        zrcVar.addView(escVar3.P, j0f.d(-2, -2.0f, 1, 0.0f, 0.0f, 0.0f, 0.0f));
        zrcVar.addView(escVar3.S, j0f.d(rt7.a5, -2.0f, 49, 0.0f, 118.0f, 0.0f, 0.0f));
        zrcVar.addView(escVar3.O, j0f.d(-2, -2.0f, 1, 0.0f, 0.0f, 0.0f, 0.0f));
        zrcVar.addView(escVar3.V, j0f.d(-1, 52.0f, 5, 0.0f, 0.0f, 0.0f, 0.0f));
        zrcVar.addView(escVar3.R, j0f.d(-1, -2.0f, 3, 0.0f, 380.0f, 0.0f, 0.0f));
        escVar3.j0 = new crc(activity);
        escVar3.e = new wuc(activity, brcVar);
        escVar3.f = new wuc(activity, brcVar);
        escVar3.h = new wuc(activity, brcVar);
        escVar3.n = new bsc(activity, 52.0f);
        escVar3.e.setTranslationY(pl.M(100.0f));
        escVar3.e.setScaleX(0.0f);
        escVar3.e.setScaleY(0.0f);
        escVar3.e.animate().setStartDelay(150L).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(250L).start();
        escVar3.f.setTranslationY(pl.M(100.0f));
        escVar3.f.setScaleX(0.0f);
        escVar3.f.setScaleY(0.0f);
        escVar3.f.animate().setStartDelay(166L).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(250L).start();
        escVar3.h.setTranslationY(pl.M(100.0f));
        escVar3.h.setScaleX(0.0f);
        escVar3.h.setScaleY(0.0f);
        escVar3.h.animate().setStartDelay(182L).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(250L).start();
        escVar3.n.setTranslationY(pl.M(100.0f));
        escVar3.n.setScaleX(0.0f);
        escVar3.n.setScaleY(0.0f);
        escVar3.n.animate().setStartDelay(198L).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(250L).start();
        escVar3.j0.addView(escVar3.e);
        escVar3.j0.addView(escVar3.f);
        escVar3.j0.addView(escVar3.h);
        escVar3.j0.addView(escVar3.n);
        o4 o4Var = new o4(activity);
        escVar3.f0 = o4Var;
        o4Var.setListener(new csc(escVar3));
        escVar3.f0.setScaleX(1.15f);
        escVar3.f0.setScaleY(1.15f);
        zrcVar.addView(escVar3.j0, j0f.e(-1, -2, 80));
        float f = pl.Q1() ? 100 : 27;
        zrcVar.addView(escVar3.f0, j0f.d(-1, 186.0f, 80, f, 0.0f, f, 0.0f));
        ImageView imageView = new ImageView(activity);
        escVar3.J = imageView;
        imageView.setBackground(lvb.f0(mo2.o(-1, 76), 1, -1));
        escVar3.J.setImageResource(R.drawable.msg_addcontact);
        escVar3.J.setPadding(pl.M(16.0f), pl.M(16.0f), pl.M(16.0f), pl.M(16.0f));
        zrcVar.addView(escVar3.J, j0f.e(56, 56, 53));
        x6f.a(escVar3.J);
        ImageView imageView2 = new ImageView(activity);
        escVar3.I = imageView2;
        imageView2.setBackground(lvb.f0(mo2.o(-1, 76), 1, -1));
        escVar3.I.setImageResource(R.drawable.msg_call_minimize_shadow);
        escVar3.I.setPadding(pl.M(16.0f), pl.M(16.0f), pl.M(16.0f), pl.M(16.0f));
        escVar3.I.setContentDescription(ag6.M0(2131753741, null));
        zrcVar.addView(escVar3.I, j0f.e(56, 56, 51));
        x6f.a(escVar3.I);
        c51 c51Var = new c51((Context) activity, (byte) 5);
        escVar3.L = c51Var;
        c51Var.setContentDescription(ag6.M0(2131742832, null));
        escVar3.L.setBackground(lvb.f0(mo2.o(-1, 76), 1, -1));
        escVar3.L.setPadding(pl.M(12.0f), pl.M(12.0f), pl.M(12.0f), pl.M(12.0f));
        zrcVar.addView(escVar3.L, j0f.d(56, 56.0f, 53, 0.0f, 56.0f, 0.0f, 0.0f));
        escVar3.L.setAlpha(0.0f);
        escVar3.L.setOnClickListener(new qrc(escVar3, (byte) 5));
        byte b2 = 6;
        escVar3.I.setOnClickListener(new qrc(escVar3, b2));
        escVar3.J.setOnClickListener(new npb(escVar3, activity, (byte) 16));
        if (escVar3.u0.b) {
            escVar3.I.setVisibility(8);
            escVar3.J.setVisibility(8);
        }
        rsc rscVar = new rsc(activity);
        rscVar.a = new HashMap();
        rscVar.b = new ArrayList();
        rscVar.c = new ArrayList();
        TextPaint textPaint = new TextPaint();
        rscVar.r = textPaint;
        rscVar.setOrientation(1);
        rscVar.n = brcVar;
        TransitionSet transitionSet = new TransitionSet();
        rscVar.d = transitionSet;
        byte b3 = 5;
        transitionSet.addTransition(new Fade(2).setDuration(150L)).addTransition(new ChangeBounds().setDuration(200L)).addTransition(new i7(b3).setDuration(200L));
        transitionSet.setOrdering(0);
        textPaint.setTextSize(pl.M(14.0f));
        escVar3.M0 = rscVar;
        rscVar.setGravity(80);
        escVar3.M0.setOnViewsUpdated(new prc(escVar3, b3));
        zrcVar.addView(escVar3.M0, j0f.d(-1, 200.0f, 80, 16.0f, 0.0f, 16.0f, 0.0f));
        puc pucVar = new puc(activity, 3, brcVar, true);
        pucVar.q(true);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        pucVar.L = alignment;
        pucVar.d = -1L;
        pucVar.r0 = new prc(escVar3, b2);
        pucVar.U = true;
        pucVar.h = pl.M(320.0f);
        pucVar.e = true;
        pucVar.n(10.0f, 6.0f, 10.0f, 6.0f);
        pucVar.r(8.0f);
        escVar3.N0 = pucVar;
        pucVar.u(ag6.M0(2131743848, null));
        zrcVar.addView(escVar3.N0, j0f.d(-2, -2.0f, 80, 19.0f, 0.0f, 19.0f, 0.0f));
        puc pucVar2 = new puc(activity, 1, brcVar, false);
        pucVar2.q(true);
        pucVar2.L = alignment;
        pucVar2.d = 4000L;
        pucVar2.U = true;
        pucVar2.h = pl.M(320.0f);
        pucVar2.e = true;
        pucVar2.n(10.0f, 6.0f, 10.0f, 6.0f);
        pucVar2.r(8.0f);
        escVar3.O0 = pucVar2;
        pucVar2.u(ag6.M0(2131742895, null));
        zrcVar.addView(escVar3.O0, j0f.d(-2, -2.0f, 1, 0.0f, 0.0f, 0.0f, 0.0f));
        escVar3.y();
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            if (!escVar3.U0) {
                TL_phone.PhoneCall phoneCall = sharedInstance.privateCall;
                escVar3.U0 = phoneCall != null && phoneCall.video;
            }
            escVar3.f();
        }
        xrcVar2.addView(zrcVar);
        if (z) {
            escVar3.F0 = 0.0f;
            escVar3.I0 = true;
            VoIPService sharedInstance2 = VoIPService.getSharedInstance();
            if (sharedInstance2 != null && sharedInstance2.getVideoState(false) == 2) {
                escVar3.d0.setStub(vsc.d().s);
                escVar3.e0.setStub(vsc.d().r);
            }
            escVar3.u0.setAlpha(0.0f);
            escVar3.y();
            escVar3.E0 = true;
            vsc.T = true;
            if (vsc.V != null) {
                vsc.U.getClass();
                throw null;
            }
            escVar3.L0.d();
            pl.f3(new prc(escVar3, (byte) 11), 32L);
        } else {
            escVar3.F0 = 1.0f;
            escVar3.x();
        }
        wsc.c();
    }

    public final ValueAnimator a(boolean z) {
        char c;
        float measuredWidth;
        final float measuredHeight;
        final float f;
        final boolean z2;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        boolean z3;
        this.Z.animate().cancel();
        float f7 = vsc.d().d.x + vsc.d().F;
        float f8 = vsc.d().d.y + vsc.d().G;
        final float x = this.Z.getX();
        final float y = this.Z.getY();
        final float scaleX = this.Z.getScaleX();
        vsc.U.getClass();
        final float measuredWidth2 = f7 - ((this.d0.getMeasuredWidth() - (this.d0.getMeasuredWidth() * 0.25f)) / 2.0f);
        final float measuredHeight2 = f8 - ((this.d0.getMeasuredHeight() - (this.d0.getMeasuredHeight() * 0.25f)) / 2.0f);
        boolean z4 = this.m0;
        mrc mrcVar = this.Z;
        final float f9 = 0.0f;
        if (z4) {
            int measuredWidth3 = mrcVar.getMeasuredWidth();
            if (!this.n0 || measuredWidth3 == 0) {
                c = 0;
                f5 = 0.0f;
                measuredWidth = 1.0f;
                f6 = 1.0f;
                z3 = false;
            } else {
                f5 = (this.u0.getMeasuredWidth() / measuredWidth3) * 0.25f * 0.4f;
                c = 0;
                measuredWidth = cq1.g(vsc.d().f, 0.25f, 0.4f, (vsc.d().f * 0.25f) + (f7 - ((this.Z.getMeasuredWidth() - (this.Z.getMeasuredWidth() * f5)) / 2.0f))) - pl.M(4.0f);
                f6 = cq1.g(vsc.d().h, 0.25f, 0.4f, (vsc.d().h * 0.25f) + (f8 - ((this.Z.getMeasuredHeight() - (this.Z.getMeasuredHeight() * f5)) / 2.0f))) - pl.M(4.0f);
                z3 = true;
            }
            float f10 = f5;
            measuredHeight = f6;
            z2 = z3;
            f = f10;
        } else {
            c = 0;
            measuredWidth = f7 - ((mrcVar.getMeasuredWidth() - (this.Z.getMeasuredWidth() * 0.25f)) / 2.0f);
            measuredHeight = f8 - ((this.Z.getMeasuredHeight() - (this.Z.getMeasuredHeight() * 0.25f)) / 2.0f);
            f = 0.25f;
            z2 = true;
        }
        final float f11 = measuredWidth;
        final float M = this.m0 ? pl.M(4.0f) : 0.0f;
        final float M2 = (pl.M(4.0f) * 1.0f) / f;
        if (this.m0) {
            vsc.U.getClass();
        } else {
            f9 = 1.0f;
        }
        if (z) {
            if (z2) {
                this.Z.setScaleX(f);
                this.Z.setScaleY(f);
                this.Z.setTranslationX(f11);
                this.Z.setTranslationY(measuredHeight);
                this.Z.setCornerRadius(M2);
                this.Z.setAlpha(f9);
            }
            this.d0.setScaleX(0.25f);
            this.d0.setScaleY(0.25f);
            this.d0.setTranslationX(measuredWidth2);
            this.d0.setTranslationY(measuredHeight2);
            f2 = 0.25f;
            this.d0.setRoundCorners((pl.M(6.0f) * 1.0f) / 0.25f);
        } else {
            f2 = 0.25f;
        }
        if (z) {
            f4 = 1.0f;
            f3 = 0.0f;
        } else {
            f3 = 1.0f;
            f4 = 0.0f;
        }
        float[] fArr = new float[2];
        fArr[c] = f4;
        fArr[1] = f3;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(fArr);
        this.F0 = z ? 0.0f : 1.0f;
        x();
        final float f12 = f2;
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: trc
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float f13 = 1.0f - floatValue;
                esc escVar = esc.this;
                escVar.F0 = f13;
                escVar.x();
                if (z2) {
                    float f14 = (f * floatValue) + (scaleX * f13);
                    escVar.Z.setScaleX(f14);
                    escVar.Z.setScaleY(f14);
                    escVar.Z.setTranslationX((f11 * floatValue) + (x * f13));
                    escVar.Z.setTranslationY((measuredHeight * floatValue) + (y * f13));
                    escVar.Z.setCornerRadius((M2 * floatValue) + (M * f13));
                    escVar.Z.setAlpha((f9 * floatValue) + (1.0f * f13));
                }
                float f15 = (f12 * floatValue) + (1.0f * f13);
                escVar.d0.setScaleX(f15);
                escVar.d0.setScaleY(f15);
                float f16 = 0.0f * f13;
                float f17 = (measuredWidth2 * floatValue) + f16;
                float f18 = (measuredHeight2 * floatValue) + f16;
                escVar.d0.setTranslationX(f17);
                escVar.d0.setTranslationY(f18);
                escVar.d0.setRoundCorners(((pl.M(4.0f) * floatValue) * 1.0f) / f15);
                if (!escVar.Z.Q) {
                    escVar.e0.d(false, floatValue);
                }
                escVar.u0.invalidate();
            }
        });
        return ofFloat;
    }

    public final void b() {
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().unregisterStateListener(this);
        }
        rt7.e().n(this, rt7.T4);
        rt7.f(this.a).n(this, rt7.R4);
        rt7.e().n(this, rt7.n4);
        rt7.e().n(this, rt7.F2);
        rt7.e().n(this, rt7.L5);
        ijc ijcVar = this.N;
        if (ijcVar != null) {
            ijcVar.dismiss();
            this.N = null;
        }
    }

    public final void c(boolean z) {
        ValueAnimator ofFloat;
        if (this.B0 && this.C0 != z && this.x0) {
            this.C0 = z;
            luc lucVar = this.x;
            byte b = 1;
            if (lucVar.L && z != lucVar.F) {
                lucVar.F = z;
                float[] fArr = {1.0f, 0.0f};
                if (z) {
                    // fill-array-data instruction
                    fArr[0] = 0.0f;
                    fArr[1] = 1.0f;
                    ofFloat = ValueAnimator.ofFloat(fArr);
                } else {
                    ofFloat = ValueAnimator.ofFloat(fArr);
                }
                lucVar.c = ofFloat;
                ofFloat.addUpdateListener(new kuc(lucVar, b));
                lucVar.c.setInterpolator(j63.f);
                lucVar.c.setDuration(200L);
                lucVar.c.start();
            }
            if (z) {
                int i = tla.a1;
                if (i < 2) {
                    tla.a1 = i + 2;
                    SharedPreferences.Editor edit = kh7.e1().edit();
                    edit.putInt("callEncryptionHintDisplayedCount", tla.a1);
                    edit.apply();
                }
                this.O0.f(true);
                pl.r(this.S0);
                this.R0 = false;
                if (this.E.getVisibility() == 0) {
                    this.E.animate().setStartDelay(0L).translationY(pl.M(48.0f)).scaleY(0.1f).scaleX(0.1f).alpha(0.0f).setDuration(200L).setInterpolator(j63.f).start();
                }
                this.P.animate().setListener(null).cancel();
                this.P.setVisibility(0);
                this.P.setAlpha(0.0f);
                this.P.setScaleX(0.3f);
                this.P.setScaleY(0.3f);
                this.P.animate().alpha(1.0f).scaleY(1.0f).scaleX(1.0f).setDuration(340L).setInterpolator(j63.g).start();
                ViewPropertyAnimator translationY = this.O.animate().scaleX(1.72f).scaleY(1.72f).translationY(pl.M(140.0f));
                j63 j63Var = j63.f;
                xq8.t(translationY, j63Var, 400L);
                this.S.animate().setListener(null).cancel();
                this.S.setVisibility(0);
                this.S.setTranslationY(-pl.M(120.0f));
                this.S.setScaleX(0.7f);
                this.S.setScaleY(0.7f);
                this.S.setAlpha(0.0f);
                this.S.animate().alpha(1.0f).translationY(0.0f).scaleX(1.0f).scaleY(1.0f).setDuration(400L).setListener(new urc(this, (byte) 3)).setInterpolator(j63Var).start();
            } else {
                if (this.E.getVisibility() == 0) {
                    this.E.animate().setStartDelay(50L).translationY(0.0f).scaleX(1.0f).scaleY(1.0f).alpha(1.0f).setDuration(250L).setInterpolator(j63.f).start();
                }
                this.P.animate().setListener(null).cancel();
                ViewPropertyAnimator duration = this.P.animate().alpha(0.0f).scaleY(0.3f).scaleX(0.3f).setDuration(230L);
                j63 j63Var2 = j63.f;
                duration.setInterpolator(j63Var2).setListener(new ki4(this.P)).start();
                this.O.animate().scaleX(1.0f).scaleY(1.0f).translationY(0.0f).setInterpolator(j63Var2).setDuration(280L).start();
                this.S.animate().setListener(null).cancel();
                this.S.animate().alpha(0.0f).scaleY(0.7f).scaleX(0.7f).translationY(-pl.M(120.0f)).setListener(new urc(this, (byte) 4)).setDuration(250L).setInterpolator(j63Var2).start();
            }
            this.q0 = this.p0;
            y();
        }
    }

    public final void d() {
        this.u0.b();
    }

    @Override // nt7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == rt7.R4) {
            if (this.p0 != 17 || VoIPService.getSharedInstance() == null) {
                return;
            }
            this.e0.d.e();
            this.d0.d.e();
            this.c0.e();
            f();
            VoIPService.getSharedInstance().registerStateListener(this);
            return;
        }
        if (i == rt7.n4) {
            v(true);
            return;
        }
        if (i == rt7.F2) {
            this.u0.b();
            return;
        }
        if (i == rt7.T4) {
            this.E.setAmplitude(((Float) objArr[0]).floatValue() * 15.0f);
            return;
        }
        if (i == rt7.L5) {
            boolean booleanValue = ((Boolean) objArr[0]).booleanValue();
            this.g0 = booleanValue;
            if (booleanValue) {
                this.E.b(true, true);
            }
        }
    }

    public final void e() {
        esc escVar;
        byte b = 0;
        if (this.g1) {
            this.g1 = false;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
            this.i1 = ofFloat;
            escVar = this;
            ofFloat.addUpdateListener(new cw4(escVar, this.f1, this.Y0, this.Z0, (byte) 2));
            escVar.i1.addListener(new urc(escVar, b));
            escVar.i1.setDuration(350L);
            escVar.i1.setInterpolator(j63.f);
            escVar.i1.start();
        } else {
            escVar = this;
        }
        escVar.h1 = false;
        escVar.a1 = false;
    }

    public final void f() {
        this.e0.d.b(VideoCapturerDevice.getEglBase().getEglBaseContext(), new vrc(this));
        this.d0.d.c(VideoCapturerDevice.getEglBase().getEglBaseContext(), new wrc(this), EglBase.CONFIG_PLAIN, new fsc());
        this.c0.b(VideoCapturerDevice.getEglBase().getEglBaseContext(), null);
    }

    public final void g() {
        if (this.G0 || this.E0) {
            return;
        }
        yrc yrcVar = this.o0;
        if (yrcVar != null) {
            yrcVar.a(false, false);
            return;
        }
        if (this.m0 && this.n0 && this.H0) {
            this.H0 = false;
            this.Z.setRelativePosition(this.a0);
            this.b0 = false;
            this.q0 = this.p0;
            y();
            return;
        }
        if (this.C0) {
            c(false);
            return;
        }
        if (this.S.getVisibility() == 8) {
            if (!this.D0 || VoIPService.getSharedInstance() == null || VoIPService.getSharedInstance().isConverting()) {
                this.u0.b();
                return;
            }
            if (this.G0 || m1 == null) {
                return;
            }
            byte b = 1;
            this.G0 = true;
            if (VoIPService.getSharedInstance() != null) {
                int measuredHeight = m1.u0.getMeasuredHeight();
                esc escVar = m1;
                vsc.f(escVar.b, escVar.a, escVar.u0.getMeasuredWidth(), measuredHeight, 1);
                WindowInsets windowInsets = m1.r0;
                if (windowInsets != null) {
                    vsc.W = windowInsets.getSystemWindowInsetTop();
                    m1.r0.getSystemWindowInsetBottom();
                }
            }
            if (vsc.d() != null) {
                ViewPropertyAnimator duration = this.L.animate().alpha(0.0f).setDuration(150L);
                j63 j63Var = j63.f;
                duration.setInterpolator(j63Var).start();
                this.I.animate().alpha(0.0f).setDuration(150L).setInterpolator(j63Var).start();
                this.J.animate().alpha(0.0f).setDuration(150L).setInterpolator(j63Var).start();
                this.O.animate().alpha(0.0f).setDuration(150L).setInterpolator(j63Var).start();
                this.Y.animate().alpha(0.0f).setDuration(150L).setInterpolator(j63Var).start();
                this.j0.animate().alpha(0.0f).setDuration(350L).setInterpolator(j63Var).start();
                this.h0.animate().alpha(0.0f).setDuration(350L).setInterpolator(j63Var).start();
                this.i0.animate().alpha(0.0f).setDuration(350L).setInterpolator(j63Var).start();
                this.a0.animate().alpha(0.0f).setDuration(350L).setInterpolator(j63Var).start();
                this.M0.animate().alpha(0.0f).setDuration(350L).setInterpolator(j63Var).start();
                vsc.T = true;
                this.E0 = true;
                ValueAnimator a = a(false);
                this.L0.d();
                a.addListener(new urc(this, b));
                a.setDuration(350L);
                a.setInterpolator(j63Var);
                a.start();
            }
        }
    }

    public final void i(Runnable runnable) {
        if (this.f.getVisibility() == 0) {
            this.f0.getLocationOnScreen(new int[2]);
            o4 o4Var = this.f0;
            ValueAnimator valueAnimator = o4Var.c0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                o4Var.c0 = null;
                o4Var.V.stop();
            }
            runnable.run();
            return;
        }
        this.n.animate().cancel();
        this.e.animate().cancel();
        this.h.animate().cancel();
        this.f.animate().cancel();
        this.f0.getLocationOnScreen(new int[2]);
        o4 o4Var2 = this.f0;
        ValueAnimator valueAnimator2 = o4Var2.c0;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
            o4Var2.c0 = null;
            o4Var2.V.stop();
        }
        this.n.c(R.drawable.calls_decline, -1, -1041108, 1.0f, true, ag6.M0(2131743004, null), false, false);
        this.e.d(5, false, false);
        this.h.d(1, false, false);
        this.f.d(3, true, false);
        this.n.setVisibility(0);
        this.e.setVisibility(0);
        this.h.setVisibility(0);
        this.f.setVisibility(0);
        this.n.setAlpha(0.0f);
        this.e.setAlpha(0.0f);
        this.h.setAlpha(0.0f);
        this.f.setAlpha(0.0f);
        final ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f0.getLayoutParams();
        final int marginEnd = marginLayoutParams.getMarginEnd();
        final int M = pl.M(24.0f);
        final int M2 = pl.M(62.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: rrc
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator3) {
                float floatValue = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                esc escVar = esc.this;
                escVar.f0.setTranslationY(M2 * floatValue);
                int i = (int) (marginEnd - ((r0 + M) * floatValue));
                ViewGroup.MarginLayoutParams marginLayoutParams2 = marginLayoutParams;
                marginLayoutParams2.leftMargin = i;
                marginLayoutParams2.rightMargin = i;
                escVar.f0.requestLayout();
            }
        });
        o4 o4Var3 = this.f0;
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(o4Var3, (Property<o4, Float>) View.SCALE_X, o4Var3.getScaleX(), 1.0f, 1.0f, 1.0f);
        o4 o4Var4 = this.f0;
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(o4Var4, (Property<o4, Float>) View.SCALE_Y, o4Var4.getScaleY(), 1.0f, 1.0f, 1.0f);
        o4 o4Var5 = this.f0;
        animatorSet.playTogether(ofFloat, ofFloat2, ofFloat3, ObjectAnimator.ofFloat(o4Var5, (Property<o4, Float>) View.ALPHA, o4Var5.getAlpha(), this.f0.getAlpha(), 0.0f, 0.0f));
        animatorSet.setDuration(400L);
        animatorSet.setInterpolator(new LinearInterpolator());
        animatorSet.addListener(new ik8((Object) this, (Object) runnable, (byte) 22));
        animatorSet.start();
        pl.f3(new prc(this, (byte) 7), 133L);
    }

    public final void j(wuc wucVar, VoIPService voIPService) {
        if (!this.n0) {
            wucVar.d(2, false, false);
            wucVar.setOnBtnClickedListener(null);
            wucVar.setEnabled(false);
        } else {
            wucVar.setEnabled(true);
            if (voIPService.isFrontFaceCamera()) {
                wucVar.d(2, !voIPService.isSwitchingCamera(), false);
            } else {
                wucVar.d(2, voIPService.isSwitchingCamera(), false);
            }
            wucVar.setOnBtnClickedListener(new wa8((Object) this, (Object) voIPService, (Object) wucVar, (byte) 19));
        }
    }

    public final void k(wuc wucVar, VoIPService voIPService, boolean z) {
        wucVar.d(1, voIPService.isMicMute(), false);
        mrc mrcVar = this.Z;
        boolean isMicMute = voIPService.isMicMute();
        ValueAnimator valueAnimator = mrcVar.g0;
        if (z) {
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(mrcVar.L, isMicMute ? 1.0f : 0.0f);
            mrcVar.g0 = ofFloat;
            ofFloat.addUpdateListener(mrcVar.h0);
            mrcVar.g0.setDuration(150L);
            mrcVar.g0.start();
        } else {
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            mrcVar.L = isMicMute ? 1.0f : 0.0f;
            mrcVar.invalidate();
        }
        wucVar.setOnBtnClickedListener(new orc(this, (byte) 4));
    }

    public final void l(final wuc wucVar, final VoIPService voIPService) {
        VoipAudioManager voipAudioManager = VoipAudioManager.get();
        final int i = 0;
        if (voIPService.isBluetoothOn()) {
            wucVar.d(4, false, false);
            i = 2;
        } else if (voipAudioManager.isSpeakerphoneOn()) {
            wucVar.d(5, true, false);
        } else {
            wucVar.d(5, false, false);
            i = 1;
        }
        wucVar.setEnabled(true);
        wucVar.setOnBtnClickedListener(new uuc() { // from class: src
            @Override // uuc
            public final void c(vuc vucVar) {
                if (VoIPService.getSharedInstance() != null) {
                    esc escVar = esc.this;
                    pl.r(escVar.S0);
                    escVar.R0 = false;
                    VoIPService.getSharedInstance().toggleSpeakerphoneOrShowRouteSheet(escVar.b, false, Integer.valueOf(i));
                    escVar.l(wucVar, voIPService);
                }
            }
        });
    }

    public final void m(wuc wucVar, VoIPService voIPService, boolean z) {
        if (!((this.n0 || this.m0) ? true : voIPService.isVideoAvailable())) {
            wucVar.d(3, true, false);
            wucVar.setOnClickListener(null);
            wucVar.setEnabled(false);
            return;
        }
        if (!this.n0) {
            wucVar.d(3, true, z);
        } else if (voIPService.isScreencast()) {
            wucVar.d(3, false, z);
        } else {
            wucVar.d(3, false, z);
        }
        wucVar.setOnBtnClickedListener(new orc(this, (byte) 5));
        wucVar.setEnabled(true);
    }

    public final void o(boolean z, boolean z2) {
        boolean z3 = (this.n0 || this.m0) ? false : true;
        ds5 ds5Var = this.E;
        byte b = 8;
        if (!z) {
            ds5Var.animate().setListener(null).cancel();
            this.E.setTranslationY(0.0f);
            this.E.setAlpha(1.0f);
            this.E.setScaleX(1.0f);
            this.E.setScaleY(1.0f);
            this.E.setVisibility(z3 ? 0 : 8);
        } else if (z3) {
            if (ds5Var.getTag() == null) {
                this.E.animate().setListener(null).cancel();
                this.E.setVisibility(0);
                if (!this.C0) {
                    ds5 ds5Var2 = this.E;
                    if (z2) {
                        ds5Var2.setAlpha(0.0f);
                        this.E.animate().alpha(1.0f).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(150L).setInterpolator(j63.f).start();
                    } else {
                        ds5Var2.setAlpha(0.0f);
                        this.E.setTranslationY(-pl.M(135.0f));
                        this.E.animate().alpha(1.0f).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(150L).setInterpolator(j63.f).start();
                    }
                } else if (z2) {
                    this.E.setAlpha(0.0f);
                    this.E.setTranslationY(pl.M(48.0f));
                    this.E.setScaleX(0.1f);
                    this.E.setScaleY(0.1f);
                }
            }
        } else if (ds5Var.getTag() != null) {
            this.E.animate().setListener(null).cancel();
            this.E.setTranslationY(0.0f);
            this.E.animate().alpha(0.0f).setDuration(150L).scaleX(0.1f).scaleY(0.1f).setInterpolator(j63.f).setListener(new urc(this, b)).start();
        }
        this.E.setTag(z3 ? 1 : null);
    }

    @Override // org.telegram.messenger.voip.VoIPService.StateListener
    public final void onAudioSettingsChanged() {
        u(true);
    }

    @Override // org.telegram.messenger.voip.VoIPService.StateListener
    public final void onCameraSwitch(boolean z) {
        this.q0 = this.p0;
        y();
    }

    @Override // org.telegram.messenger.voip.VoIPService.StateListener
    public final void onMediaStateUpdated(int i, int i2) {
        this.q0 = this.p0;
        if (i2 == 2 && !this.U0) {
            this.U0 = true;
        }
        wsc.c();
        y();
    }

    @Override // org.telegram.messenger.voip.VoIPService.StateListener
    public final void onSignalBarsCountChanged(int i) {
        ouc oucVar;
        byte b = 1;
        if (i > 0) {
            this.j1 = true;
        }
        if (this.G == null || (oucVar = this.w) == null) {
            return;
        }
        int i2 = oucVar.W;
        if ((i2 == 2 || i2 == 3) && this.j1) {
            pl.f3(new eqc(this, i, b), 400L);
        }
    }

    @Override // org.telegram.messenger.voip.VoIPService.StateListener
    public final void onStateChanged(int i) {
        int i2 = this.p0;
        if (i2 != i) {
            this.q0 = i2;
            this.p0 = i;
            if (this.u0 != null) {
                y();
            }
        }
    }

    @Override // org.telegram.messenger.voip.VoIPService.StateListener
    public final void onVideoAvailableChange(boolean z) {
        this.q0 = this.p0;
        if (z && !this.U0) {
            this.U0 = true;
        }
        y();
    }

    public final void p(CharSequence charSequence) {
        TextView textView;
        if (this.b.isFinishing()) {
            return;
        }
        u73 u73Var = new u73(0, null, this.b);
        boolean[] zArr = new boolean[3];
        u73Var.S = ag6.M0(2131743001, null);
        u73Var.U = charSequence;
        u73Var.m0 = ag6.M0(2131747505, null);
        u73Var.n0 = null;
        u73Var.show();
        for (int i = 0; i < 3; i++) {
            if (zArr[i] && (textView = (TextView) u73Var.c(-(i + 1))) != null) {
                jwb.X(textView, lvb.q7, u73Var.j1);
            }
        }
        u73Var.setCanceledOnTouchOutside(true);
        u73Var.setOnDismissListener(new rg8(this, (byte) 15));
    }

    public final void q(int i, boolean z) {
        AnimatorSet animatorSet;
        if (this.Z.getTag() == null || ((Integer) this.Z.getTag()).intValue() != 2) {
            this.Z.setUiVisible(this.x0);
        }
        if (!z && (animatorSet = this.A0) != null) {
            animatorSet.removeAllListeners();
            this.A0.cancel();
        }
        mrc mrcVar = this.Z;
        if (i != 0) {
            boolean z2 = (mrcVar.getTag() == null || ((Integer) this.Z.getTag()).intValue() == 0) ? false : z;
            mrc mrcVar2 = this.Z;
            if (!z) {
                mrcVar2.setVisibility(0);
            } else if (mrcVar2.getTag() != null && ((Integer) this.Z.getTag()).intValue() == 0) {
                if (this.Z.getVisibility() == 8) {
                    this.Z.setAlpha(0.0f);
                    this.Z.setScaleX(0.7f);
                    this.Z.setScaleY(0.7f);
                    this.Z.setVisibility(0);
                }
                AnimatorSet animatorSet2 = this.A0;
                if (animatorSet2 != null) {
                    animatorSet2.removeAllListeners();
                    this.A0.cancel();
                }
                AnimatorSet animatorSet3 = new AnimatorSet();
                animatorSet3.playTogether(ObjectAnimator.ofFloat(this.Z, (Property<mrc, Float>) View.ALPHA, 0.0f, 1.0f), ObjectAnimator.ofFloat(this.Z, (Property<mrc, Float>) View.SCALE_X, 0.7f, 1.0f), ObjectAnimator.ofFloat(this.Z, (Property<mrc, Float>) View.SCALE_Y, 0.7f, 1.0f));
                this.A0 = animatorSet3;
                animatorSet3.setDuration(150L).start();
            }
            if (this.Z.getTag() == null || ((Integer) this.Z.getTag()).intValue() != 2) {
                mrc mrcVar3 = this.Z;
                if (mrcVar3.E < 0.0f) {
                    mrcVar3.d(1.0f, 1.0f);
                    this.b0 = true;
                }
            }
            this.Z.c(i == 2, z2);
            this.b0 = i != 2;
        } else if (!z) {
            mrcVar.setVisibility(8);
        } else if (mrcVar.getTag() != null && ((Integer) this.Z.getTag()).intValue() != 0) {
            AnimatorSet animatorSet4 = this.A0;
            if (animatorSet4 != null) {
                animatorSet4.removeAllListeners();
                this.A0.cancel();
            }
            AnimatorSet animatorSet5 = new AnimatorSet();
            mrc mrcVar4 = this.Z;
            animatorSet5.playTogether(ObjectAnimator.ofFloat(mrcVar4, (Property<mrc, Float>) View.ALPHA, mrcVar4.getAlpha(), 0.0f));
            if (this.Z.getTag() != null && ((Integer) this.Z.getTag()).intValue() == 2) {
                mrc mrcVar5 = this.Z;
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(mrcVar5, (Property<mrc, Float>) View.SCALE_X, mrcVar5.getScaleX(), 0.7f);
                mrc mrcVar6 = this.Z;
                animatorSet5.playTogether(ofFloat, ObjectAnimator.ofFloat(mrcVar6, (Property<mrc, Float>) View.SCALE_Y, mrcVar6.getScaleX(), 0.7f));
            }
            this.A0 = animatorSet5;
            animatorSet5.addListener(new urc(this, (byte) 7));
            this.A0.setDuration(250L).setInterpolator(j63.f);
            this.A0.setStartDelay(50L);
            this.A0.start();
        }
        this.Z.setTag(Integer.valueOf(i));
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0263  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0287  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x026d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void r(boolean z) {
        int i;
        ValueAnimator valueAnimator = this.P0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        boolean z2 = this.x0;
        wwb wwbVar = this.Q0;
        if (z) {
            if (!z2) {
                this.N0.f(true);
                this.O0.f(true);
                ViewPropertyAnimator translationY = this.F.animate().alpha(1.0f).setDuration(150L).translationY(0.0f);
                j63 j63Var = j63.f;
                translationY.setInterpolator(j63Var).start();
                this.G.animate().alpha(1.0f).setDuration(150L).translationY(0.0f).setInterpolator(j63Var).start();
                this.L.animate().alpha(1.0f).translationY(0.0f).setDuration(150L).setInterpolator(j63Var).start();
                this.I.animate().alpha(1.0f).translationY(0.0f).setDuration(150L).setInterpolator(j63Var).start();
                this.J.animate().alpha(1.0f).translationY(0.0f).setDuration(150L).setInterpolator(j63Var).start();
                this.O.animate().alpha(1.0f).translationY(0.0f).setDuration(150L).setInterpolator(j63Var).start();
                this.j0.animate().alpha(1.0f).translationY(0.0f).setDuration(150L).setInterpolator(j63Var).start();
                this.h0.animate().alpha(1.0f).setDuration(150L).setInterpolator(j63Var).start();
                this.i0.animate().alpha(1.0f).setDuration(150L).setInterpolator(j63Var).start();
                ValueAnimator ofFloat = ValueAnimator.ofFloat(this.y0, 1.0f);
                this.P0 = ofFloat;
                ofFloat.addUpdateListener(wwbVar);
                this.P0.setDuration(150L).setInterpolator(j63Var);
                this.P0.start();
                this.j0.setEnabled(true);
            }
        } else if (z2) {
            ViewPropertyAnimator duration = this.L.animate().alpha(0.0f).translationY(-pl.M(10.0f)).setDuration(150L);
            j63 j63Var2 = j63.f;
            duration.setInterpolator(j63Var2).start();
            this.I.animate().alpha(0.0f).translationY(-pl.M(10.0f)).setDuration(150L).setInterpolator(j63Var2).start();
            this.J.animate().alpha(0.0f).translationY(-pl.M(10.0f)).setDuration(150L).setInterpolator(j63Var2).start();
            this.O.animate().alpha(0.0f).translationY(-pl.M(10.0f)).setDuration(150L).setInterpolator(j63Var2).start();
            this.F.animate().alpha(0.0f).setDuration(150L).translationY(-pl.M(10.0f)).setInterpolator(j63Var2).start();
            this.G.animate().alpha(0.0f).setDuration(150L).translationY(-pl.M(10.0f)).setInterpolator(j63Var2).start();
            this.j0.animate().alpha(0.0f).translationY(pl.M(10.0f)).setDuration(150L).setInterpolator(j63Var2).start();
            this.h0.animate().alpha(0.0f).setDuration(150L).setInterpolator(j63Var2).start();
            this.i0.animate().alpha(0.0f).setDuration(150L).setInterpolator(j63Var2).start();
            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(this.y0, 0.0f);
            this.P0 = ofFloat2;
            ofFloat2.addUpdateListener(wwbVar);
            this.P0.setDuration(150L).setInterpolator(j63Var2);
            this.P0.start();
            pl.r(this.S0);
            this.R0 = false;
            this.j0.setEnabled(false);
            this.O0.f(true);
            i = rt7.f2;
            this.x0 = z;
            xrc xrcVar = this.u0;
            if (z) {
                xrcVar.setSystemUiVisibility(xrcVar.getSystemUiVisibility() | 4);
            } else {
                xrcVar.setSystemUiVisibility(xrcVar.getSystemUiVisibility() & (-5));
            }
            this.M0.animate().translationY((-pl.M(16.0f)) - (this.x0 ? pl.M(80.0f) : 0)).setDuration(150L).setStartDelay(i).setInterpolator(j63.f).start();
        }
        i = 0;
        this.x0 = z;
        xrc xrcVar2 = this.u0;
        if (z) {
        }
        this.M0.animate().translationY((-pl.M(16.0f)) - (this.x0 ? pl.M(80.0f) : 0)).setDuration(150L).setStartDelay(i).setInterpolator(j63.f).start();
    }

    public final void s() {
        if (VoIPService.getSharedInstance() != null) {
            prc prcVar = this.S0;
            pl.r(prcVar);
            this.R0 = false;
            if (this.z0 && this.x0) {
                pl.f3(prcVar, 3000L);
                this.R0 = true;
            }
        }
    }

    public final void t() {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            if (this.w0.isTouchExplorationEnabled()) {
                this.s.announceForAccessibility(!this.n0 ? ag6.M0(2131754727, null) : ag6.M0(2131754728, null));
            }
            if (this.n0) {
                this.e0.c();
                sharedInstance.setVideoState(false, 0);
                sharedInstance.clearCamera();
                this.q0 = this.p0;
                y();
                return;
            }
            if (this.o0 == null) {
                sharedInstance.createCaptureDevice(false);
                if (!sharedInstance.isFrontFaceCamera()) {
                    sharedInstance.switchCamera();
                }
                this.u0.setLockOnScreen(true);
                this.f.getLocationOnScreen(new int[2]);
                yrc yrcVar = new yrc(this, this.s.getContext(), r0[0], r0[1]);
                this.o0 = yrcVar;
                WindowInsets windowInsets = this.r0;
                if (windowInsets != null) {
                    yrcVar.setBottomPadding(windowInsets.getSystemWindowInsetBottom());
                }
                this.s.addView(this.o0);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void u(boolean z) {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            if (z) {
                TransitionSet transitionSet = new TransitionSet();
                Transition duration = new i7((byte) 4).setDuration(250L);
                j63 j63Var = j63.f;
                transitionSet.addTransition(duration.setInterpolator(j63Var)).addTransition(new ChangeBounds().setDuration(250L).setInterpolator(j63Var));
                transitionSet.excludeChildren(cuc.class, true);
                transitionSet.excludeChildren(wuc.class, true);
                TransitionManager.beginDelayedTransition(this.j0, transitionSet);
            }
            int i = this.p0;
            if (i == 11) {
                this.e.setVisibility(8);
                this.f.setVisibility(8);
                this.h.setVisibility(8);
                this.n.setVisibility(8);
                return;
            }
            int i2 = 0;
            if (i == 15 || i == 17) {
                TL_phone.PhoneCall phoneCall = sharedInstance.privateCall;
                if (phoneCall != null && phoneCall.video && i == 15) {
                    if (sharedInstance.isScreencast() || !(this.n0 || this.m0)) {
                        l(this.e, sharedInstance);
                        this.L.animate().alpha(0.0f).start();
                    } else {
                        j(this.e, sharedInstance);
                        if (this.x0) {
                            this.L.animate().alpha(1.0f).start();
                        }
                    }
                    m(this.f, sharedInstance, false);
                    k(this.h, sharedInstance, z);
                } else {
                    this.e.setVisibility(8);
                    this.f.setVisibility(8);
                    this.h.setVisibility(8);
                }
                this.n.setVisibility(8);
            } else {
                if (m1 == null) {
                    return;
                }
                if (sharedInstance.isScreencast() || !(this.n0 || this.m0)) {
                    l(this.e, sharedInstance);
                    this.L.setTag(null);
                    this.L.animate().alpha(0.0f).start();
                } else {
                    j(this.e, sharedInstance);
                    if (this.x0) {
                        this.L.setTag(1);
                        this.L.animate().alpha(1.0f).start();
                    }
                }
                m(this.f, sharedInstance, false);
                k(this.h, sharedInstance, z);
                this.n.c(R.drawable.calls_decline, -1, -1041108, 1.0f, true, ag6.M0(2131743004, null), false, z);
                this.n.setOnClickListener(new qrc(this, null == true ? 1 : 0));
            }
            if (this.e.getVisibility() == 0) {
                this.e.f = 0;
                i2 = 16;
            }
            if (this.f.getVisibility() == 0) {
                this.f.f = i2;
                i2 += 16;
            }
            if (this.h.getVisibility() == 0) {
                this.h.f = i2;
                i2 += 16;
            }
            if (this.n.getVisibility() == 0) {
                this.n.G = i2;
            }
            w();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0158  */
    /* JADX WARN: Type inference failed for: r0v17, types: [bf0] */
    /* JADX WARN: Type inference failed for: r0v18, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r0v19 */
    /* JADX WARN: Type inference failed for: r0v20, types: [em] */
    /* JADX WARN: Type inference failed for: r0v35 */
    /* JADX WARN: Type inference failed for: r2v19, types: [bf0] */
    /* JADX WARN: Type inference failed for: r2v20, types: [bf0] */
    /* JADX WARN: Type inference failed for: r2v3, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r2v5, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r2v6, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r2v7, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r2v8, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r2v9, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r3v12, types: [int] */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v25 */
    /* JADX WARN: Type inference failed for: r6v0, types: [bf0[]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void v(boolean z) {
        VoIPService sharedInstance;
        byte[] bArr;
        ?? r6;
        Drawable[] drawableArr;
        boolean z2;
        vl vlVar;
        String[] strArr;
        TLRPC.Document document;
        ?? r0;
        int i;
        if (this.B0 || (sharedInstance = VoIPService.getSharedInstance()) == null) {
            return;
        }
        boolean z3 = false;
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byteArrayOutputStream.write(sharedInstance.getEncryptionKey());
            byteArrayOutputStream.write(sharedInstance.getGA());
            bArr = byteArrayOutputStream.toByteArray();
        } catch (Exception e) {
            ef4.g(e, false);
            bArr = null;
        }
        if (bArr != null) {
            String[] emojifyForCall = EncryptionKeyEmojifier.emojifyForCall(Utilities.o(bArr.length, bArr));
            int i2 = 0;
            while (true) {
                r6 = this.W;
                drawableArr = this.X;
                if (i2 >= 4) {
                    break;
                }
                ux3.k(emojifyForCall[i2]);
                qx3 g = ux3.g(emojifyForCall[i2]);
                if (g != null) {
                    g.setBounds(z3 ? 1 : 0, z3 ? 1 : 0, pl.M(40.0f), pl.M(40.0f));
                    g.b();
                    int[] iArr = new int[1];
                    TextPaint textPaint = new TextPaint(1);
                    textPaint.setTextSize(pl.M(28.0f));
                    CharSequence m = ux3.m(emojifyForCall[i2], textPaint.getFontMetricsInt(), z3, iArr, z3 ? 1 : 0);
                    boolean z4 = m instanceof Spannable;
                    int i3 = this.a;
                    if (z4) {
                        Spannable spannable = (Spannable) m;
                        rx3[] rx3VarArr = (rx3[]) spannable.getSpans(z3 ? 1 : 0, spannable.length(), rx3.class);
                        pm[] pmVarArr = (pm[]) spannable.getSpans(z3 ? 1 : 0, spannable.length(), pm.class);
                        if (rx3VarArr != null) {
                            if ((iArr[z3 ? 1 : 0] - rx3VarArr.length) - (pmVarArr == null ? z3 ? 1 : 0 : pmVarArr.length) <= 0) {
                                int length = rx3VarArr.length;
                                int i4 = z3 ? 1 : 0;
                                ?? r3 = z3;
                                while (i4 < length) {
                                    rx3 rx3Var = rx3VarArr[i4];
                                    TLRPC.TL_inputStickerSetShortName tL_inputStickerSetShortName = new TLRPC.TL_inputStickerSetShortName();
                                    tL_inputStickerSetShortName.short_name = "StaticEmoji";
                                    TLRPC.TL_messages_stickerSet m0 = sw6.d0(i3).m0(tL_inputStickerSetShortName, Integer.valueOf((int) r3), false, true, new pw9(this, (byte) 23));
                                    if (m0 != null) {
                                        String replace = rx3Var.d.replace("️", "");
                                        ArrayList<TLRPC.Document> arrayList = m0.documents;
                                        int size = arrayList.size();
                                        int i5 = 0;
                                        while (true) {
                                            if (i5 >= size) {
                                                strArr = emojifyForCall;
                                                i = length;
                                                document = null;
                                                break;
                                            }
                                            TLRPC.Document document2 = arrayList.get(i5);
                                            i5++;
                                            strArr = emojifyForCall;
                                            document = document2;
                                            ArrayList<TLRPC.Document> arrayList2 = arrayList;
                                            i = length;
                                            if (TextUtils.equals(e97.V(document, null, null).replace("️", ""), replace)) {
                                                break;
                                            }
                                            length = i;
                                            emojifyForCall = strArr;
                                            arrayList = arrayList2;
                                        }
                                        if (document != null) {
                                            break;
                                        }
                                        i4++;
                                        length = i;
                                        emojifyForCall = strArr;
                                        r3 = 0;
                                    }
                                }
                            }
                        }
                        strArr = emojifyForCall;
                        document = null;
                        if (document == null) {
                            Drawable drawable = drawableArr[i2];
                            if ((drawable instanceof em) && ((em) drawable).h() == document.id) {
                                r0 = (em) drawableArr[i2];
                            } else {
                                em emVar = new em(21, i3, document);
                                drawableArr[i2] = emVar;
                                r0 = emVar;
                            }
                            r0.q(strArr[i2]);
                            r6[i2].setAnimatedEmojiDrawable(r0);
                            r6[i2].getImageReceiver().f();
                            g = r0;
                        } else {
                            r6[i2].setImageDrawable(g);
                        }
                        r6[i2].setVisibility(8);
                    }
                    strArr = emojifyForCall;
                    document = null;
                    if (document == null) {
                    }
                    r6[i2].setVisibility(8);
                } else {
                    strArr = emojifyForCall;
                }
                drawableArr[i2] = g;
                i2++;
                emojifyForCall = strArr;
                z3 = false;
            }
            int i6 = 0;
            for (int i7 = 0; i7 < 4; i7++) {
                Drawable drawable2 = drawableArr[i7];
                if (drawable2 instanceof qx3) {
                    z2 = ((qx3) drawable2).a();
                } else {
                    if ((drawable2 instanceof em) && (vlVar = ((em) drawable2).k) != null) {
                        Drawable drawable3 = vlVar.b0;
                        if (!(drawable3 instanceof qx3) || ((qx3) drawable3).a()) {
                            z2 = true;
                        }
                    }
                    z2 = false;
                }
                if (z2) {
                    i6++;
                }
            }
            if (i6 == 4) {
                this.B0 = true;
                for (int i8 = 0; i8 < 4; i8++) {
                    if (r6[i8].getVisibility() != 0) {
                        r6[i8].setVisibility(0);
                        if (z) {
                            r6[i8].setAlpha(0.0f);
                            r6[i8].setScaleX(0.0f);
                            r6[i8].setScaleY(0.0f);
                            xq8.t(r6[i8].animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f), j63.k, 250L);
                        }
                    }
                }
                this.O0.postDelayed(new prc(this, (byte) 9), 1000L);
            }
        }
    }

    public final void w() {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance == null) {
            return;
        }
        int i = sharedInstance.isBluetoothOn() ? R.drawable.calls_bluetooth : VoipAudioManager.get().isSpeakerphoneOn() ? R.drawable.calls_speaker : sharedInstance.isHeadsetPlugged() ? R.drawable.calls_menu_headset : R.drawable.calls_menu_phone;
        int i2 = this.K;
        c51 c51Var = this.L;
        if (i2 != i) {
            pl.N3(c51Var, i);
        } else {
            c51Var.setImageResource(i);
        }
        this.K = i;
    }

    public final void x() {
        this.k0.setColor(mo2.o(-16777216, (int) (this.y0 * 102.0f * this.F0)));
        this.l0.setColor(mo2.o(-16777216, (int) (127.5f * this.F0)));
        zrc zrcVar = this.s;
        if (zrcVar != null) {
            zrcVar.invalidate();
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:128:0x083c  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0916  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x096a  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0644  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x0a09  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x0a4e  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x0a6f  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x0b38  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x0b89  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x0b81  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x0aa9  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x0ad1  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x0af0  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x0ac3  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x0a7b  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x0bd6  */
    /* JADX WARN: Removed duplicated region for block: B:280:0x0bf4  */
    /* JADX WARN: Removed duplicated region for block: B:288:0x0cbb  */
    /* JADX WARN: Removed duplicated region for block: B:303:0x0d32  */
    /* JADX WARN: Removed duplicated region for block: B:308:0x0d4d A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:313:0x0d58  */
    /* JADX WARN: Removed duplicated region for block: B:316:0x0d5f  */
    /* JADX WARN: Removed duplicated region for block: B:321:0x0d8c  */
    /* JADX WARN: Removed duplicated region for block: B:324:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:325:0x0d71  */
    /* JADX WARN: Removed duplicated region for block: B:331:0x0c6b  */
    /* JADX WARN: Removed duplicated region for block: B:335:0x0be9  */
    /* JADX WARN: Removed duplicated region for block: B:343:0x09dd  */
    /* JADX WARN: Removed duplicated region for block: B:356:0x08c9  */
    /* JADX WARN: Removed duplicated region for block: B:379:0x07be  */
    /* JADX WARN: Removed duplicated region for block: B:381:0x0748  */
    /* JADX WARN: Removed duplicated region for block: B:392:0x072f  */
    /* JADX WARN: Removed duplicated region for block: B:401:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x072d  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x073c  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x07b7  */
    /* JADX WARN: Type inference failed for: r12v25 */
    /* JADX WARN: Type inference failed for: r12v28 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void y() {
        boolean z;
        boolean z2;
        int i;
        boolean z3;
        boolean z4;
        int M;
        boolean z5;
        int i2;
        int childsHight;
        mrc mrcVar;
        mrc mrcVar2;
        boolean z6;
        boolean z7;
        boolean z8;
        ztc ztcVar;
        VideoSink videoSink;
        boolean isMicMute;
        int i3;
        int remoteAudioState;
        TLRPC.User user;
        int i4;
        int remoteVideoState;
        boolean z9;
        TL_phone.PhoneCall phoneCall;
        VoIPService.SharedUIParams sharedUIParams;
        long j;
        j63 j63Var;
        Layout layout;
        int lineCount;
        float f;
        float f2;
        TL_phone.PhoneCall phoneCall2;
        float f3;
        boolean z10;
        boolean z11;
        TextView textView;
        byte b;
        if (this.G0 || this.E0) {
            return;
        }
        boolean z12 = true;
        boolean z13 = this.q0 != -1;
        VoIPServiceState sharedState = VoIPService.getSharedState();
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        int i5 = this.p0;
        TLRPC.User user2 = this.d;
        int i6 = 2;
        if (i5 == 1 || i5 == 2) {
            this.G.b(ag6.M0(2131743012, null), true, z13);
        } else {
            if (i5 != 3) {
                if (i5 == 4) {
                    this.G.b(ag6.M0(2131743001, null), false, z13);
                    VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                    String lastError = sharedInstance2 != null ? sharedInstance2.getLastError() : Instance.ERROR_UNKNOWN;
                    if (TextUtils.equals(lastError, Instance.ERROR_UNKNOWN)) {
                        pl.f3(new prc(this, (byte) 2), 1000L);
                    } else if (TextUtils.equals(lastError, Instance.ERROR_INCOMPATIBLE)) {
                        p(pl.U2(ag6.a0("VoipPeerIncompatible", null, 2131742856, ix2.m(0, user2.first_name, user2.last_name))));
                    } else if (TextUtils.equals(lastError, Instance.ERROR_PEER_OUTDATED)) {
                        if (this.U0) {
                            String a0 = ag6.a0("VoipPeerVideoOutdated", null, 2131742854, bjc.k(user2, true));
                            boolean[] zArr = new boolean[1];
                            u73 u73Var = new u73(0, null, this.b);
                            boolean[] zArr2 = new boolean[3];
                            u73Var.S = ag6.M0(2131743001, null);
                            u73Var.U = pl.U2(a0);
                            String M0 = ag6.M0(2131752562, null);
                            orc orcVar = new orc(this, (byte) 1);
                            u73Var.o0 = M0;
                            u73Var.p0 = orcVar;
                            String M02 = ag6.M0(2131742853, null);
                            q3a q3aVar = new q3a(this, zArr, (byte) 22);
                            u73Var.m0 = M02;
                            u73Var.n0 = q3aVar;
                            u73Var.show();
                            for (int i7 = 0; i7 < 3; i7++) {
                                if (zArr2[i7] && (textView = (TextView) u73Var.c(-(i7 + 1))) != null) {
                                    jwb.X(textView, lvb.q7, u73Var.j1);
                                }
                            }
                            u73Var.setCanceledOnTouchOutside(true);
                            u73Var.setOnDismissListener(new pf(this, zArr, (byte) 17));
                        } else {
                            p(pl.U2(ag6.a0("VoipPeerOutdated", null, 2131742855, bjc.k(user2, true))));
                        }
                    } else if (TextUtils.equals(lastError, Instance.ERROR_PRIVACY)) {
                        p(pl.U2(ag6.a0(null, null, 2131752579, ix2.m(0, user2.first_name, user2.last_name))));
                        rj.i0(this.b, this.a, user2.id);
                    } else if (TextUtils.equals(lastError, Instance.ERROR_AUDIO_IO)) {
                        p("Error initializing audio hardware");
                    } else if (TextUtils.equals(lastError, Instance.ERROR_LOCALIZED)) {
                        this.u0.b();
                    } else if (TextUtils.equals(lastError, Instance.ERROR_CONNECTION_SERVICE)) {
                        p(ag6.M0(2131743003, null));
                    } else {
                        pl.f3(new prc(this, (byte) 1), 1000L);
                    }
                } else if (i5 != 5) {
                    switch (i5) {
                        case 11:
                            boolean z14 = sharedInstance != null && sharedInstance.hasRate();
                            this.e0.c();
                            if (!z14 || this.G0) {
                                pl.f3(new prc(this, (byte) 0), 200L);
                                break;
                            } else {
                                if (this.x0) {
                                    int[] iArr = new int[2];
                                    int i8 = pl.q.x;
                                    this.n.getLocationOnScreen(iArr);
                                    int measuredWidth = ((i8 - iArr[0]) - ((this.n.getMeasuredWidth() - pl.M(52.0f)) / 2)) - pl.M(52.0f);
                                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.V.getLayoutParams();
                                    marginLayoutParams.rightMargin = measuredWidth;
                                    marginLayoutParams.leftMargin = measuredWidth;
                                    this.V.setTranslationY(iArr[1]);
                                    this.V.setAlpha(1.0f);
                                    this.V.setLayoutParams(marginLayoutParams);
                                    this.j0.animate().alpha(0.0f).setDuration(80L).start();
                                    pl.f3(new umc(this, sharedInstance, (byte) 15), 2L);
                                    b = 0;
                                } else {
                                    this.j0.setVisibility(8);
                                    FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.V.getLayoutParams();
                                    layoutParams.rightMargin = pl.M(18.0f);
                                    layoutParams.leftMargin = pl.M(18.0f);
                                    int M2 = pl.M(36.0f);
                                    layoutParams.bottomMargin = M2;
                                    WindowInsets windowInsets = this.r0;
                                    if (windowInsets != null) {
                                        layoutParams.bottomMargin = windowInsets.getSystemWindowInsetBottom() + M2;
                                    }
                                    layoutParams.gravity = 80;
                                    this.V.setLayoutParams(layoutParams);
                                    this.V.animate().alpha(1.0f).setDuration(250L).start();
                                    b = 0;
                                    this.V.a(new nrc(this, sharedInstance, b), false);
                                }
                                this.R.setVisibility(b);
                                hp0 hp0Var = this.R;
                                orc orcVar2 = new orc(this, b);
                                j99[] j99VarArr = (j99[]) hp0Var.d;
                                hp0Var.e = orcVar2;
                                fu fuVar = (fu) hp0Var.c;
                                fuVar.setVisibility(b);
                                ((FrameLayout) hp0Var.b).setVisibility(b);
                                AnimatorSet animatorSet = new AnimatorSet();
                                Property property = View.ALPHA;
                                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(fuVar, (Property<fu, Float>) property, 0.0f, 1.0f);
                                Property property2 = View.SCALE_X;
                                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(fuVar, (Property<fu, Float>) property2, 0.7f, 1.0f);
                                Property property3 = View.SCALE_Y;
                                ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(fuVar, (Property<fu, Float>) property3, 0.7f, 1.0f);
                                float f4 = 0.0f;
                                Property property4 = View.TRANSLATION_Y;
                                animatorSet.playTogether(ofFloat, ofFloat2, ofFloat3, ObjectAnimator.ofFloat(fuVar, (Property<fu, Float>) property4, pl.M(24.0f), 0.0f));
                                animatorSet.setInterpolator(j63.f);
                                animatorSet.setDuration(250L);
                                int i9 = 0;
                                while (i9 < j99VarArr.length) {
                                    AnimatorSet animatorSet2 = new AnimatorSet();
                                    j99VarArr[i9].setAlpha(f4);
                                    float[] fArr = new float[i6];
                                    // fill-array-data instruction
                                    fArr[0] = 0.0f;
                                    fArr[1] = 1.0f;
                                    ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(j99VarArr[i9], (Property<j99, Float>) property, fArr);
                                    float[] fArr2 = new float[i6];
                                    // fill-array-data instruction
                                    fArr2[0] = 0.3f;
                                    fArr2[1] = 1.0f;
                                    ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(j99VarArr[i9], (Property<j99, Float>) property2, fArr2);
                                    AnimatorSet animatorSet3 = animatorSet;
                                    float[] fArr3 = new float[i6];
                                    // fill-array-data instruction
                                    fArr3[0] = 0.3f;
                                    fArr3[1] = 1.0f;
                                    ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat(j99VarArr[i9], (Property<j99, Float>) property3, fArr3);
                                    j99 j99Var = j99VarArr[i9];
                                    Property property5 = property3;
                                    float[] fArr4 = new float[i6];
                                    fArr4[0] = pl.M(30.0f);
                                    fArr4[1] = 0.0f;
                                    ObjectAnimator ofFloat7 = ObjectAnimator.ofFloat(j99Var, (Property<j99, Float>) property4, fArr4);
                                    int i10 = i6;
                                    Animator[] animatorArr = new Animator[4];
                                    animatorArr[0] = ofFloat4;
                                    animatorArr[1] = ofFloat5;
                                    animatorArr[i10] = ofFloat6;
                                    animatorArr[3] = ofFloat7;
                                    animatorSet2.playTogether(animatorArr);
                                    animatorSet2.setDuration(250L);
                                    animatorSet2.setStartDelay(i9 << 4);
                                    animatorSet2.start();
                                    i9++;
                                    animatorSet = animatorSet3;
                                    i6 = i10;
                                    property3 = property5;
                                    f4 = 0.0f;
                                }
                                int i11 = i6;
                                animatorSet.start();
                                if (this.C0) {
                                    this.C0 = false;
                                    ViewPropertyAnimator duration = this.P.animate().alpha(0.0f).scaleY(0.3f).scaleX(0.3f).setDuration(250L);
                                    j63 j63Var2 = j63.f;
                                    duration.setInterpolator(j63Var2).setListener(new ki4(this.P)).start();
                                    this.O.animate().scaleX(1.0f).scaleY(1.0f).translationY(0.0f).setInterpolator(j63Var2).setDuration(250L).start();
                                    this.S.animate().alpha(0.0f).scaleY(0.7f).scaleX(0.7f).translationY(-pl.M(120.0f)).setListener(new ki4(this.P)).setDuration(250L).setInterpolator(j63Var2).start();
                                }
                                for (bf0 bf0Var : this.W) {
                                    bf0Var.animate().alpha(0.0f).scaleX(0.0f).scaleY(0.0f).setInterpolator(j63.f).setDuration(250L).start();
                                }
                                this.F.animate().alpha(0.0f).setDuration(70L).setListener(new urc(this, (byte) 5)).start();
                                ViewPropertyAnimator alpha = this.L.animate().alpha(0.0f);
                                j63 j63Var3 = j63.f;
                                xq8.t(alpha, j63Var3, 250L);
                                this.L.setVisibility(8);
                                this.G.d(false, true);
                                this.G.c(false);
                                auc aucVar = this.G.d;
                                aucVar.n = true;
                                aucVar.invalidate();
                                ds5 ds5Var = this.E;
                                ds5Var.setShowWaves(false);
                                AnimatorSet animatorSet4 = ds5Var.c;
                                if (animatorSet4 != null) {
                                    animatorSet4.cancel();
                                }
                                AnimatorSet animatorSet5 = new AnimatorSet();
                                ds5Var.c = animatorSet5;
                                Property property6 = View.ALPHA;
                                float[] fArr5 = new float[i11];
                                fArr5[0] = ds5Var.getAlpha();
                                fArr5[1] = 1.0f;
                                ObjectAnimator ofFloat8 = ObjectAnimator.ofFloat(ds5Var, (Property<ds5, Float>) property6, fArr5);
                                Property property7 = View.TRANSLATION_Y;
                                float[] fArr6 = new float[i11];
                                fArr6[0] = ds5Var.getTranslationY();
                                fArr6[1] = -pl.M(24.0f);
                                ObjectAnimator ofFloat9 = ObjectAnimator.ofFloat(ds5Var, (Property<ds5, Float>) property7, fArr6);
                                Property property8 = View.SCALE_X;
                                float[] fArr7 = new float[3];
                                fArr7[0] = ds5Var.getScaleX();
                                fArr7[1] = 0.9f;
                                fArr7[i11] = 1.0f;
                                ObjectAnimator ofFloat10 = ObjectAnimator.ofFloat(ds5Var, (Property<ds5, Float>) property8, fArr7);
                                Property property9 = View.SCALE_Y;
                                float[] fArr8 = new float[3];
                                fArr8[0] = ds5Var.getScaleY();
                                fArr8[1] = 0.9f;
                                fArr8[i11] = 1.0f;
                                ObjectAnimator ofFloat11 = ObjectAnimator.ofFloat(ds5Var, (Property<ds5, Float>) property9, fArr8);
                                Animator[] animatorArr2 = new Animator[4];
                                animatorArr2[0] = ofFloat8;
                                animatorArr2[1] = ofFloat9;
                                animatorArr2[i11] = ofFloat10;
                                animatorArr2[3] = ofFloat11;
                                animatorSet5.playTogether(animatorArr2);
                                ds5Var.c.setInterpolator(j63Var3);
                                ds5Var.c.setDuration(300L);
                                ds5Var.c.setStartDelay(250L);
                                ds5Var.c.start();
                                u(true);
                                this.n.setVisibility(4);
                                this.a0.setAlpha(0.0f);
                                this.a0.setVisibility(8);
                                this.Z.setAlpha(0.0f);
                                this.Z.setVisibility(8);
                                yrc yrcVar = this.o0;
                                if (yrcVar != null) {
                                    yrcVar.a(false, false);
                                }
                                this.M0.animate().alpha(0.0f).setDuration(250L).start();
                                break;
                            }
                            break;
                        case 12:
                            if (this.q0 != 12) {
                                this.G.b(ag6.M0(2131743002, null), true, z13);
                                break;
                            }
                            break;
                        case 13:
                            this.G.b(ag6.M0(2131742811, null), true, z13);
                            break;
                        case 14:
                            this.G.b(ag6.M0(2131742839, null), true, z13);
                            break;
                        case 15:
                            this.f0.setRetryMod(false);
                            if (sharedState != null) {
                                if (sharedState.isConference()) {
                                    this.G.b(ag6.M0(2131742891, null), false, z13);
                                    this.f0.setTranslationY(0.0f);
                                } else if (sharedState.isCallingVideo()) {
                                    this.G.b(ag6.M0(2131742890, null), false, z13);
                                    this.f0.setTranslationY(-pl.M(60.0f));
                                }
                                z = false;
                                z2 = false;
                                break;
                            }
                            this.G.b(ag6.M0(2131742893, null), false, z13);
                            this.f0.setTranslationY(0.0f);
                            z = false;
                            z2 = false;
                        case 16:
                            if (this.q0 != 16) {
                                this.G.b(ag6.M0(2131742838, null), true, z13);
                                break;
                            }
                            break;
                        case 17:
                            this.G.b(ag6.M0(2131743085, null), false, z13);
                            this.f0.setRetryMod(true);
                            this.n0 = false;
                            this.m0 = false;
                            z = false;
                            z2 = false;
                            break;
                    }
                    if (this.o0 == null) {
                        return;
                    }
                    boolean z15 = this.m0 || this.n0;
                    if (sharedInstance != null) {
                        this.m0 = sharedInstance.getRemoteVideoState() == 2;
                        if (sharedInstance.getVideoState(false) != 2) {
                            z10 = true;
                            if (sharedInstance.getVideoState(false) != 1) {
                                z11 = false;
                                this.n0 = z11;
                                if (z11 && !this.U0) {
                                    this.U0 = z10;
                                }
                            }
                        } else {
                            z10 = true;
                        }
                        z11 = z10;
                        this.n0 = z11;
                        if (z11) {
                            this.U0 = z10;
                        }
                    }
                    if (z13) {
                        this.Z.b();
                        this.a0.b();
                    }
                    if (this.m0) {
                        if (this.E0) {
                            f3 = 1.0f;
                        } else {
                            f3 = 1.0f;
                            this.w.setAlpha(1.0f);
                        }
                        ztc ztcVar2 = this.d0;
                        if (z13) {
                            ztcVar2.animate().alpha(f3).setDuration(250L).start();
                        } else {
                            ztcVar2.animate().cancel();
                            this.d0.setAlpha(f3);
                        }
                        if (!this.d0.d.c.P && !this.I0) {
                            i = 0;
                            this.m0 = false;
                            if (!this.n0 || this.m0) {
                                this.w.setVisibility(4);
                            } else {
                                this.w.setVisibility(i);
                                ztc ztcVar3 = this.d0;
                                if (z13) {
                                    ztcVar3.animate().alpha(0.0f).setDuration(250L).start();
                                } else {
                                    ztcVar3.animate().cancel();
                                    this.d0.setAlpha(0.0f);
                                }
                            }
                            z3 = this.n0;
                            if (z3 || !this.m0) {
                                this.H0 = false;
                            }
                            z4 = (z3 || !this.H0 || pl.H1(this.b)) ? false : true;
                            o(z13, z15);
                            M = this.E.getTag() != null ? 0 : pl.M(135.0f) + pl.M(12.0f);
                            if (z13) {
                                this.f0.setVisibility(z12 ? 0 : 8);
                            } else {
                                if (z12 && this.f0.getTag() == null) {
                                    this.f0.animate().setListener(null).cancel();
                                    if (this.f0.getVisibility() == 8) {
                                        this.f0.setVisibility(0);
                                        this.f0.setAlpha(0.0f);
                                    }
                                    this.f0.animate().alpha(1.0f);
                                }
                                if (!z12 && this.f0.getTag() != null) {
                                    this.f0.animate().setListener(null).cancel();
                                    this.f0.animate().setListener(new urc(this, (byte) 9)).alpha(0.0f);
                                }
                            }
                            this.f0.setEnabled(z12);
                            this.f0.setTag(!z12 ? 1 : null);
                            this.u0.setLockOnScreen(this.J0);
                            z5 = this.p0 != 3 && (this.n0 || this.m0);
                            this.z0 = z5;
                            if (!z5 && !this.x0) {
                                r(true);
                            }
                            if (this.x0 && this.z0 && !this.R0 && sharedInstance != null) {
                                pl.f3(this.S0, 3000L);
                                this.R0 = true;
                            }
                            int i12 = this.p0;
                            boolean z16 = i12 == 11 && this.x0;
                            boolean z17 = (!z12 || i12 == 16 || i12 == 11 || i12 == 12 || i12 == 14 || i12 == 6 || !this.x0 || sharedInstance == null || (phoneCall2 = sharedInstance.privateCall) == null || !phoneCall2.conference_supported) ? false : true;
                            ImageView imageView = this.I;
                            if (z13) {
                                imageView.setVisibility(z16 ? 0 : 8);
                                this.I.setAlpha(z16 ? 1.0f : 0.0f);
                                this.J.setVisibility(z17 ? 0 : 8);
                                this.J.setAlpha(z17 ? 1.0f : 0.0f);
                                this.M0.setTranslationY((-pl.M(16.0f)) - (this.x0 ? pl.M(80.0f) : 0));
                            } else {
                                if (z16) {
                                    imageView.animate().alpha(1.0f).start();
                                } else {
                                    if (imageView.getVisibility() != 0) {
                                        this.I.setVisibility(0);
                                        f = 0.0f;
                                        this.I.setAlpha(0.0f);
                                    } else {
                                        f = 0.0f;
                                    }
                                    this.I.animate().alpha(f).start();
                                }
                                ImageView imageView2 = this.J;
                                if (z17) {
                                    imageView2.animate().alpha(1.0f).start();
                                } else {
                                    if (imageView2.getVisibility() != 0) {
                                        this.J.setVisibility(0);
                                        f2 = 0.0f;
                                        this.J.setAlpha(0.0f);
                                    } else {
                                        f2 = 0.0f;
                                    }
                                    this.J.animate().alpha(f2).start();
                                }
                                this.M0.animate().translationY((-pl.M(16.0f)) - (this.x0 ? pl.M(80.0f) : 0)).setDuration(150L).setInterpolator(j63.f).start();
                            }
                            i2 = this.p0;
                            if (i2 != 10 && i2 != 11) {
                                u(z13);
                            }
                            if (z2) {
                                this.G.e(z13);
                            }
                            this.G.d(z, z13);
                            if (this.E.getVisibility() == 0 && this.C0) {
                                M += pl.M(24.0f);
                                layout = this.U.getLayout();
                                if (layout != null && (lineCount = layout.getLineCount()) > 2) {
                                    M = cq1.i(lineCount, 2, pl.M(20.0f), M);
                                }
                            }
                            if (this.p0 == 11 && !this.n0 && !this.m0) {
                                M -= pl.M(24.0f);
                            }
                            if (!this.n0 || this.m0) {
                                M -= pl.M(60.0f);
                            }
                            if (z13) {
                                this.Y.setTranslationY(M);
                            } else {
                                if (this.C0 && (this.n0 || this.m0)) {
                                    ViewPropertyAnimator duration2 = this.Y.animate().setStartDelay(0L).alpha(0.0f).setDuration(150L);
                                    j63Var = j63.f;
                                    duration2.setInterpolator(j63Var).start();
                                    j = 250;
                                } else {
                                    j = 250;
                                    ViewPropertyAnimator duration3 = this.Y.animate().setStartDelay(250L).alpha(1.0f).setDuration(150L);
                                    j63Var = j63.f;
                                    duration3.setInterpolator(j63Var).start();
                                }
                                if (M != this.v0) {
                                    ViewPropertyAnimator animate = this.Y.animate();
                                    if (this.p0 != 11) {
                                        j = 0;
                                    }
                                    animate.setStartDelay(j).translationY(M).setDuration(200L).setInterpolator(j63Var).start();
                                }
                            }
                            this.v0 = M;
                            boolean z18 = sharedInstance == null && sharedInstance.isScreencast();
                            int i13 = this.p0;
                            this.D0 = i13 == 11 && i13 != 17 && ((this.n0 && !z18) || this.m0);
                            if (sharedInstance != null) {
                                if (this.n0) {
                                    sharedInstance.sharedUIParams.tapToVideoTooltipWasShowed = true;
                                }
                                this.e0.setIsScreencast(sharedInstance.isScreencast());
                                this.e0.d.setMirror(sharedInstance.isFrontFaceCamera());
                                ytc ytcVar = (!this.n0 || sharedInstance.isScreencast()) ? null : this.e0.d;
                                if (!this.l1 || (ztcVar = this.k1) == null) {
                                    if (z4) {
                                        videoSink = this.c0;
                                        sharedInstance.setSinks(ytcVar, videoSink);
                                        if (z13) {
                                            rsc rscVar = this.M0;
                                            rscVar.f = false;
                                            if (!rscVar.e && rscVar.getParent() != null) {
                                                TransitionManager.beginDelayedTransition(rscVar, rscVar.d);
                                            }
                                        }
                                        isMicMute = sharedInstance.isMicMute();
                                        rsc rscVar2 = this.M0;
                                        if (isMicMute) {
                                            rscVar2.c("self-muted");
                                        } else {
                                            rscVar2.a(R.drawable.calls_mute_mini, ag6.M0(2131742879, null), "self-muted");
                                        }
                                        if ((!this.n0 || this.m0) && (((i3 = this.p0) == 3 || i3 == 5) && sharedInstance.getCallDuration() > 500)) {
                                            remoteAudioState = sharedInstance.getRemoteAudioState();
                                            rsc rscVar3 = this.M0;
                                            if (remoteAudioState != 0) {
                                                user = user2;
                                                i4 = 1;
                                                rscVar3.a(R.drawable.calls_mute_mini, ag6.a0("VoipUserMicrophoneIsOff", null, 2131742820, rscVar3.b(bjc.k(user, true))), "muted");
                                            } else {
                                                user = user2;
                                                i4 = 1;
                                                rscVar3.c("muted");
                                            }
                                            remoteVideoState = sharedInstance.getRemoteVideoState();
                                            rsc rscVar4 = this.M0;
                                            if (remoteVideoState != 0) {
                                                Object[] objArr = new Object[i4];
                                                objArr[0] = rscVar4.b(bjc.k(user, i4));
                                                rscVar4.a(R.drawable.calls_camera_mini, ag6.a0("VoipUserCameraIsOff", null, 2131742821, objArr), MediaStreamTrack.VIDEO_TRACK_KIND);
                                            } else {
                                                rscVar4.c(MediaStreamTrack.VIDEO_TRACK_KIND);
                                            }
                                        } else {
                                            int remoteAudioState2 = sharedInstance.getRemoteAudioState();
                                            rsc rscVar5 = this.M0;
                                            if (remoteAudioState2 == 0) {
                                                rscVar5.a(R.drawable.calls_mute_mini, ag6.a0("VoipUserMicrophoneIsOff", null, 2131742820, rscVar5.b(bjc.k(user2, true))), "muted");
                                            } else {
                                                rscVar5.c("muted");
                                            }
                                            this.M0.c(MediaStreamTrack.VIDEO_TRACK_KIND);
                                        }
                                        if (this.M0.getChildCount() == 0 && this.m0 && (phoneCall = sharedInstance.privateCall) != null && !phoneCall.video) {
                                            sharedUIParams = sharedInstance.sharedUIParams;
                                            if (!sharedUIParams.tapToVideoTooltipWasShowed) {
                                                sharedUIParams.tapToVideoTooltipWasShowed = true;
                                                this.N0.setTranslationY(-((this.s.getMeasuredHeight() - this.j0.getY()) + pl.M(6.0f)));
                                                this.N0.p(0.0f, this.f.getX() + this.j0.getX() + pl.M(14.0f));
                                                this.N0.w();
                                                z9 = true;
                                                if (z13) {
                                                    rsc rscVar6 = this.M0;
                                                    if (rscVar6.f) {
                                                        rscVar6.e = z9;
                                                        pl.f3(new nnc(rscVar6, (byte) 8), 700L);
                                                    }
                                                    rscVar6.f = false;
                                                }
                                            }
                                        }
                                        if (this.M0.getChildCount() != 0) {
                                            z9 = true;
                                            this.N0.f(true);
                                            if (z13) {
                                            }
                                        }
                                        z9 = true;
                                        if (z13) {
                                        }
                                    } else {
                                        ztcVar = this.d0;
                                    }
                                }
                                videoSink = ztcVar.d;
                                sharedInstance.setSinks(ytcVar, videoSink);
                                if (z13) {
                                }
                                isMicMute = sharedInstance.isMicMute();
                                rsc rscVar22 = this.M0;
                                if (isMicMute) {
                                }
                                if (this.n0) {
                                }
                                remoteAudioState = sharedInstance.getRemoteAudioState();
                                rsc rscVar32 = this.M0;
                                if (remoteAudioState != 0) {
                                }
                                remoteVideoState = sharedInstance.getRemoteVideoState();
                                rsc rscVar42 = this.M0;
                                if (remoteVideoState != 0) {
                                }
                                if (this.M0.getChildCount() == 0) {
                                    sharedUIParams = sharedInstance.sharedUIParams;
                                    if (!sharedUIParams.tapToVideoTooltipWasShowed) {
                                    }
                                }
                                if (this.M0.getChildCount() != 0) {
                                }
                                z9 = true;
                                if (z13) {
                                }
                            }
                            childsHight = this.M0.getChildsHight();
                            mrcVar = this.a0;
                            if (mrcVar.getParent() == null && z13) {
                                mrcVar.U = childsHight;
                            } else {
                                mrcVar.U = childsHight;
                            }
                            mrcVar2 = this.Z;
                            if (mrcVar2.getParent() == null && z13) {
                                mrcVar2.U = childsHight;
                            } else {
                                mrcVar2.U = childsHight;
                            }
                            this.Z.setUiVisible(this.x0);
                            this.a0.setUiVisible(this.x0);
                            if (this.n0) {
                                z6 = true;
                                q(0, z13);
                            } else if (!this.m0 || this.H0) {
                                z6 = true;
                                q(1, z13);
                            } else {
                                q(2, z13);
                                z6 = true;
                            }
                            mrc mrcVar3 = this.a0;
                            if (z4) {
                                if (mrcVar3.getTag() != null) {
                                    this.a0.setIsActive(false);
                                    this.a0.animate().alpha(0.0f).scaleX(0.5f).scaleY(0.5f).setListener(new urc(this, (byte) 6)).setDuration(150L).setInterpolator(j63.f).start();
                                    this.a0.setTag(null);
                                }
                            } else if (mrcVar3.getTag() == null) {
                                this.a0.setIsActive(z6);
                                if (this.a0.getVisibility() != 0) {
                                    this.a0.setVisibility(0);
                                    this.a0.setAlpha(0.0f);
                                    this.a0.setScaleX(0.5f);
                                    this.a0.setScaleY(0.5f);
                                }
                                this.a0.animate().setListener(null).cancel();
                                mrc mrcVar4 = this.a0;
                                mrcVar4.d0 = true;
                                mrcVar4.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).setInterpolator(j63.f).setStartDelay(150L).withEndAction(new prc(this, (byte) 3)).start();
                                this.a0.setTag(1);
                            }
                            this.Z.a();
                            this.a0.a();
                            w();
                            if (this.p0 == 3) {
                                luc lucVar = this.x;
                                if (lucVar.L && !lucVar.E) {
                                    lucVar.E = true;
                                    int M3 = pl.M(12.0f);
                                    lucVar.G = M3;
                                    ValueAnimator ofInt = ValueAnimator.ofInt(0, M3);
                                    lucVar.c = ofInt;
                                    ofInt.addUpdateListener(new kuc(lucVar, (byte) 0));
                                    lucVar.c.setInterpolator(j63.g);
                                    lucVar.c.setDuration(200L);
                                    lucVar.c.start();
                                }
                                this.E.a();
                                int i14 = this.w.W;
                                if (i14 != 2 && i14 != 3) {
                                    int[] iArr2 = new int[2];
                                    this.E.getLocationOnScreen(iArr2);
                                    z7 = true;
                                    this.w.b(pl.M(106.0f) + iArr2[0], pl.M(106.0f) + iArr2[1], this.q0 != -1);
                                    z8 = (!this.n0 || this.m0) ? z7 : false;
                                    this.y.setState(z8);
                                    this.x.setState(z8);
                                    this.r.e(z8);
                                    if (this.m0 && !z15 && this.g0) {
                                        this.g0 = false;
                                        if (sharedInstance != null) {
                                            sharedInstance.playStartRecordSound();
                                        }
                                    }
                                    View view = this.i0;
                                    if (z8) {
                                        if (view.getVisibility() != 0) {
                                            this.i0.setVisibility(0);
                                            this.h0.setVisibility(0);
                                        }
                                    } else if (view.getVisibility() != 4) {
                                        this.i0.setVisibility(4);
                                        this.h0.setVisibility(4);
                                    }
                                    prc prcVar = this.T0;
                                    pl.r(prcVar);
                                    if (this.p0 == 3) {
                                        pl.f3(prcVar, 10000L);
                                        return;
                                    }
                                    return;
                                }
                            }
                            z7 = true;
                            if (this.n0) {
                            }
                            this.y.setState(z8);
                            this.x.setState(z8);
                            this.r.e(z8);
                            if (this.m0) {
                                this.g0 = false;
                                if (sharedInstance != null) {
                                }
                            }
                            View view2 = this.i0;
                            if (z8) {
                            }
                            prc prcVar2 = this.T0;
                            pl.r(prcVar2);
                            if (this.p0 == 3) {
                            }
                        }
                    }
                    i = 0;
                    if (this.n0) {
                    }
                    this.w.setVisibility(4);
                    z3 = this.n0;
                    if (z3) {
                    }
                    this.H0 = false;
                    if (z3) {
                    }
                    o(z13, z15);
                    if (this.E.getTag() != null) {
                    }
                    if (z13) {
                    }
                    this.f0.setEnabled(z12);
                    this.f0.setTag(!z12 ? 1 : null);
                    this.u0.setLockOnScreen(this.J0);
                    if (this.p0 != 3) {
                    }
                    this.z0 = z5;
                    if (!z5) {
                        r(true);
                    }
                    if (this.x0) {
                        pl.f3(this.S0, 3000L);
                        this.R0 = true;
                    }
                    int i122 = this.p0;
                    if (i122 == 11) {
                    }
                    if (!z12) {
                    }
                    ImageView imageView3 = this.I;
                    if (z13) {
                    }
                    i2 = this.p0;
                    if (i2 != 10) {
                        u(z13);
                    }
                    if (z2) {
                    }
                    this.G.d(z, z13);
                    if (this.E.getVisibility() == 0) {
                        M += pl.M(24.0f);
                        layout = this.U.getLayout();
                        if (layout != null) {
                            M = cq1.i(lineCount, 2, pl.M(20.0f), M);
                        }
                    }
                    if (this.p0 == 11) {
                        M -= pl.M(24.0f);
                    }
                    if (!this.n0) {
                    }
                    M -= pl.M(60.0f);
                    if (z13) {
                    }
                    this.v0 = M;
                    if (sharedInstance == null) {
                    }
                    int i132 = this.p0;
                    this.D0 = i132 == 11 && i132 != 17 && ((this.n0 && !z18) || this.m0);
                    if (sharedInstance != null) {
                    }
                    childsHight = this.M0.getChildsHight();
                    mrcVar = this.a0;
                    if (mrcVar.getParent() == null) {
                    }
                    mrcVar.U = childsHight;
                    mrcVar2 = this.Z;
                    if (mrcVar2.getParent() == null) {
                    }
                    mrcVar2.U = childsHight;
                    this.Z.setUiVisible(this.x0);
                    this.a0.setUiVisible(this.x0);
                    if (this.n0) {
                    }
                    mrc mrcVar32 = this.a0;
                    if (z4) {
                    }
                    this.Z.a();
                    this.a0.a();
                    w();
                    if (this.p0 == 3) {
                    }
                    z7 = true;
                    if (this.n0) {
                    }
                    this.y.setState(z8);
                    this.x.setState(z8);
                    this.r.e(z8);
                    if (this.m0) {
                    }
                    View view22 = this.i0;
                    if (z8) {
                    }
                    prc prcVar22 = this.T0;
                    pl.r(prcVar22);
                    if (this.p0 == 3) {
                    }
                }
            }
            v(z13);
            if (this.p0 == 5) {
                z = this.s0;
                if (!z && this.q0 != 5) {
                    this.G.b(ag6.M0(2131743012, null), true, z13);
                }
                z12 = false;
                z2 = false;
                if (this.o0 == null) {
                }
            } else {
                z2 = true;
                this.s0 = true;
                z = false;
                z12 = false;
                if (this.o0 == null) {
                }
            }
        }
        z = false;
        z12 = false;
        z2 = false;
        if (this.o0 == null) {
        }
    }

    @Override // org.telegram.messenger.voip.VoIPService.StateListener
    public final void onCameraFirstFrameAvailable() {
    }

    @Override // org.telegram.messenger.voip.VoIPService.StateListener
    public final void onScreenOnChange(boolean z) {
    }
}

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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class enc implements VoIPService.StateListener, ap7 {
    public static enc m1;
    public AnimatorSet A0;
    public boolean B0;
    public boolean C0;
    public boolean D0;
    public ap5 E;
    public boolean E0;
    public TextView F;
    public float F0;
    public xoc G;
    public boolean G0;
    public dnc H;
    public boolean H0;
    public ImageView I;
    public boolean I0;
    public ImageView J;
    public boolean J0;
    public int K;
    public long K0;
    public e41 L;
    public int M;
    public rnc M0;
    public jec N;
    public qpc N0;
    public drb O;
    public qpc O0;
    public FrameLayout P;
    public ValueAnimator P0;
    public t8 Q;
    public jo0 R;
    public boolean R0;
    public f7 S;
    public TextView T;
    public fx0 U;
    public boolean U0;
    public a44 V;
    public float V0;
    public float W0;
    public float X0;
    public anc Y;
    public float Y0;
    public mmc Z;
    public float Z0;
    public final int a;
    public mmc a0;
    public boolean a1;
    public Activity b;
    public boolean b0;
    public float b1;
    public final TLRPC.User c;
    public rpb c0;
    public float c1;
    public final TLRPC.User d;
    public apc d0;
    public int d1;
    public xpc e;
    public apc e0;
    public int e1;
    public xpc f;
    public o4 f0;
    public boolean g0;
    public boolean g1;
    public xpc h;
    public View h0;
    public boolean h1;
    public View i0;
    public ValueAnimator i1;
    public cmc j0;
    public boolean j1;
    public apc k1;
    public boolean l1;
    public boolean m0;
    public bnc n;
    public boolean n0;
    public ymc o0;
    public int p0;
    public int q0;
    public WindowInsets r0;
    public zmc s;
    public boolean s0;
    public float t0;
    public xmc u0;
    public int v0;
    public ppc w;
    public AccessibilityManager w0;
    public mpc x;
    public rpc y;
    public boolean z0;
    public final bmc r = new bmc();
    public final de0[] W = new de0[4];
    public final Drawable[] X = new Drawable[4];
    public final Paint k0 = new Paint();
    public final Paint l0 = new Paint();
    public boolean x0 = true;
    public float y0 = 1.0f;
    public final on L0 = new on(null);
    public final h2c Q0 = new h2c(this, 8);
    public final pmc S0 = new pmc(this, 12);
    public final pmc T0 = new pmc(this, 13);
    public float f1 = 1.0f;

    public enc(int i) {
        this.a = i;
        this.c = ce7.s1(i).X1(Long.valueOf(pdc.h(i).e()));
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
        ep7.e().b(this, ep7.R4);
        ep7.f(i).b(this, ep7.P4);
        ep7.e().b(this, ep7.l4);
        ep7.e().b(this, ep7.E2);
        ep7.e().b(this, ep7.J5);
    }

    public static void h(int[] iArr, int i) {
        enc encVar = m1;
        if (encVar != null) {
            if (i == 101) {
                if (VoIPService.getSharedState() == null) {
                    encVar.u0.b();
                    return;
                }
                if (iArr.length > 0 && iArr[0] == 0) {
                    encVar.i(new bva((byte) 9));
                } else if (!encVar.b.shouldShowRequestPermissionRationale("android.permission.RECORD_AUDIO")) {
                    if (VoIPService.getSharedState() != null) {
                        VoIPService.getSharedState().declineIncomingCall();
                    }
                    pnc.h(encVar.b, new pmc(encVar, (byte) 4), i);
                    return;
                }
            }
            if (i == 102) {
                if (VoIPService.getSharedState() == null) {
                    encVar.u0.b();
                } else {
                    if (iArr.length <= 0 || iArr[0] != 0) {
                        return;
                    }
                    encVar.t();
                }
            }
        }
    }

    public static void n(Activity activity, int i) {
        int size;
        enc encVar = m1;
        if (encVar != null && encVar.u0.getParent() == null) {
            enc encVar2 = m1;
            if (encVar2 != null) {
                encVar2.d0.d.e();
                m1.e0.d.e();
                m1.c0.e();
                xmc xmcVar = m1.u0;
                if (xmcVar != null) {
                    xmcVar.d();
                }
                m1.b();
            }
            m1 = null;
        }
        if (m1 != null || activity.isFinishing()) {
            return;
        }
        boolean z = wnc.d() != null;
        if (VoIPService.getSharedState() == null || VoIPService.getSharedState().getUser() == null) {
            return;
        }
        enc encVar3 = new enc(i);
        encVar3.b = activity;
        m1 = encVar3;
        xmc xmcVar2 = new xmc(activity, !z, encVar3);
        m1.J0 = ((KeyguardManager) activity.getSystemService("keyguard")).inKeyguardRestrictedInputMode();
        ((PowerManager) activity.getSystemService("power")).isInteractive();
        m1.getClass();
        xmcVar2.setLockOnScreen(m1.J0);
        encVar3.u0 = xmcVar2;
        omc omcVar = new omc(encVar3, (byte) 3);
        WeakHashMap weakHashMap = zjc.a;
        rjc.i(xmcVar2, omcVar);
        ((WindowManager) activity.getSystemService("window")).addView(xmcVar2, jpc.a());
        encVar3.t0 = ViewConfiguration.get(activity).getScaledTouchSlop();
        encVar3.w0 = (AccessibilityManager) activity.getSystemService(AccessibilityManager.class);
        zmc zmcVar = new zmc(encVar3, activity);
        zmcVar.setClipToPadding(false);
        zmcVar.setClipChildren(false);
        zmcVar.setBackgroundColor(-16777216);
        encVar3.x();
        encVar3.s = zmcVar;
        VoIPServiceState sharedState = VoIPService.getSharedState();
        boolean z2 = sharedState != null && sharedState.isConference();
        bmc bmcVar = encVar3.r;
        encVar3.w = new ppc(activity, z2, bmcVar);
        apc apcVar = new apc(activity, false, true, false, false);
        encVar3.d0 = apcVar;
        RendererCommon.ScalingType scalingType = RendererCommon.ScalingType.SCALE_ASPECT_FIT;
        apcVar.d.setScalingType(scalingType);
        encVar3.d0.d.setEnableHardwareScaler(true);
        encVar3.d0.d.setRotateTextureWithScreen(true);
        encVar3.d0.b0 = (byte) 1;
        zmcVar.addView(encVar3.w, que.c(-1.0f, -1));
        TLRPC.User user = encVar3.d;
        mpc mpcVar = new mpc(activity, user, bmcVar);
        encVar3.x = mpcVar;
        zmcVar.addView(mpcVar, que.c(-1.0f, -1));
        rpc rpcVar = new rpc(activity);
        byte b = 2;
        if (l96.e(512)) {
            int i2 = pqb.a;
            Calendar calendar = Calendar.getInstance();
            calendar.setTimeInMillis(System.currentTimeMillis());
            int i3 = calendar.get(2);
            int i4 = calendar.get(5);
            calendar.get(12);
            calendar.get(11);
            if ((i3 == 11 && i4 >= 24 && i4 <= 31) || (i3 == 0 && i4 == 1)) {
                rpcVar.a = new jqa(0);
            }
        }
        encVar3.y = rpcVar;
        zmcVar.addView(rpcVar, que.c(220.0f, -1));
        zmcVar.addView(encVar3.d0);
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        new yd0(orientation, new int[]{-14994098, -14328963}).f(wj6.A(1), new osb(encVar3, (byte) 1), 0L);
        mmc mmcVar = new mmc(activity);
        encVar3.Z = mmcVar;
        mmcVar.setDelegate(new omc(encVar3, b));
        encVar3.Z.d(1.0f, 1.0f);
        encVar3.b0 = true;
        apc apcVar2 = new apc(activity, true, false);
        encVar3.e0 = apcVar2;
        apcVar2.d.setIsCamera(true);
        encVar3.e0.d.setUseCameraRotation(true);
        encVar3.Z.setOnTapListener(new qmc(encVar3, (byte) 1));
        encVar3.e0.d.setMirror(true);
        encVar3.Z.addView(encVar3.e0);
        mmc mmcVar2 = new mmc(activity);
        encVar3.a0 = mmcVar2;
        mmcVar2.T = true;
        mmcVar2.c(true, false);
        rpb rpbVar = new rpb(activity);
        encVar3.c0 = rpbVar;
        rpbVar.setEnableHardwareScaler(true);
        encVar3.c0.setIsCamera(false);
        encVar3.c0.setFpsReduction(30.0f);
        encVar3.c0.setScalingType(scalingType);
        encVar3.a0.addView(encVar3.c0, que.e(-1, -2, 17));
        encVar3.a0.setOnTapListener(new qmc(encVar3, b));
        encVar3.a0.setVisibility(8);
        zmcVar.addView(encVar3.Z, que.c(-2.0f, -2));
        zmcVar.addView(encVar3.a0);
        View view = new View(activity);
        encVar3.h0 = view;
        view.setBackground(new GradientDrawable(orientation, new int[]{0, en2.o(-16777216, ep7.K1)}));
        zmcVar.addView(encVar3.h0, que.e(-1, ep7.p2, 80));
        View view2 = new View(activity);
        encVar3.i0 = view2;
        view2.setBackground(new GradientDrawable(orientation, new int[]{en2.o(-16777216, ep7.m1), 0}));
        zmcVar.addView(encVar3.i0, que.e(-1, ep7.p2, 48));
        drb drbVar = new drb((byte) 23, activity, encVar3);
        encVar3.O = drbVar;
        drbVar.setOrientation(0);
        encVar3.O.setPadding(0, 0, 0, gl.M(30.0f));
        encVar3.O.setClipToPadding(false);
        encVar3.O.setContentDescription(sc6.M0(2131742946, null));
        encVar3.O.setOnClickListener(new qmc(encVar3, (byte) 3));
        encVar3.Q = new t8(activity, bmcVar);
        FrameLayout frameLayout = new FrameLayout(activity);
        encVar3.P = frameLayout;
        frameLayout.addView(encVar3.Q, que.d(-2, -2.0f, 3, 0.0f, 16.0f, 0.0f, 0.0f));
        encVar3.P.setVisibility(8);
        encVar3.P.setOnClickListener(new qmc(encVar3, (byte) 4));
        f7 f7Var = new f7(activity, bmcVar);
        encVar3.S = f7Var;
        f7Var.setOrientation(1);
        TextView textView = new TextView(activity);
        encVar3.T = textView;
        textView.setText(sc6.M0(2131743135, null));
        encVar3.T.setTextSize(1, 15.0f);
        encVar3.T.setTypeface(gl.o());
        encVar3.T.setTextColor(-1);
        encVar3.T.setGravity(17);
        fx0 fx0Var = new fx0((byte) 8, activity, encVar3);
        encVar3.U = fx0Var;
        fx0Var.setTextSize(1, 15.0f);
        encVar3.U.setTextColor(-1);
        encVar3.U.setGravity(17);
        encVar3.U.setText(sc6.a0("CallEmojiKeyTooltip", null, 2131752600, TextUtils.ellipsize(cec.k(user, true), encVar3.U.getPaint(), gl.M(300.0f), TextUtils.TruncateAt.END)));
        encVar3.S.setVisibility(8);
        encVar3.S.addView(encVar3.T);
        encVar3.S.addView(encVar3.U, que.k(0.0f, 8.0f, 0.0f, 0.0f, -2, -2));
        encVar3.S.setPadding(gl.M(18.0f), gl.M(80.0f), gl.M(18.0f), gl.M(18.0f));
        int i5 = 0;
        while (i5 < 4) {
            de0 de0Var = new de0(activity);
            de0[] de0VarArr = encVar3.W;
            de0VarArr[i5] = de0Var;
            de0VarArr[i5].getImageReceiver().S0 = true;
            encVar3.O.addView(de0VarArr[i5], que.k(i5 == 0 ? 0.0f : 6.0f, 0.0f, 0.0f, 0.0f, 25, 25));
            i5++;
        }
        anc ancVar = new anc(encVar3, activity);
        encVar3.Y = ancVar;
        ancVar.setOrientation(1);
        encVar3.Y.setFocusable(true);
        encVar3.Y.setFocusableInTouchMode(true);
        encVar3.E = new ap5(activity);
        rb0 rb0Var = new rb0((kqb) null);
        rb0Var.q(user);
        ap5 ap5Var = encVar3.E;
        int i6 = encVar3.a;
        ap5Var.b.n(io5.m(i6, 0, user), null, rb0Var, user);
        encVar3.E.setRoundRadius(gl.M(135.0f) / 2);
        TextView textView2 = new TextView(activity);
        encVar3.F = textView2;
        textView2.setTextSize(1, 28.0f);
        encVar3.F.setText(yv3.m(uv2.m(0, user.first_name, user.last_name), encVar3.F.getPaint().getFontMetricsInt(), false, null, 0));
        encVar3.F.setMaxLines(2);
        encVar3.F.setEllipsize(TextUtils.TruncateAt.END);
        encVar3.F.setTextColor(-1);
        encVar3.F.setGravity(1);
        encVar3.F.setImportantForAccessibility(2);
        encVar3.Y.addView(encVar3.F, que.t(-2, -2, 1, 8, 0, 8, 6));
        xoc xocVar = new xoc(activity);
        xocVar.a = new TextView[2];
        int i7 = 0;
        for (int i8 = 2; i7 < i8; i8 = 2) {
            xocVar.a[i7] = new TextView(activity);
            xocVar.a[i7].setTextSize(1, 15.0f);
            xocVar.a[i7].setTextColor(-1);
            xocVar.a[i7].setGravity(1);
            xocVar.addView(xocVar.a[i7]);
            i7++;
        }
        FrameLayout frameLayout2 = new FrameLayout(activity);
        xocVar.c = frameLayout2;
        jq8 jq8Var = new jq8(xocVar, activity, bmcVar);
        jq8Var.setTextSize(1, 15.0f);
        jq8Var.setTextColor(-1);
        jq8Var.setGravity(1);
        jq8Var.setPadding(gl.M(12.0f), gl.M(2.0f), gl.M(12.0f), gl.M(2.0f));
        jq8Var.setText(sc6.M0(2131742861, null));
        frameLayout2.addView(jq8Var, que.d(-2, -2.0f, 1, 0.0f, 0.0f, 0.0f, 0.0f));
        frameLayout2.setVisibility(8);
        xocVar.addView(frameLayout2, que.d(-1, -2.0f, 0, 0.0f, 44.0f, 0.0f, 0.0f));
        TextView textView3 = new TextView(activity);
        xocVar.b = textView3;
        textView3.setTextSize(1, 15.0f);
        textView3.setTextColor(-1);
        textView3.setGravity(1);
        xocVar.addView(textView3, que.d(-1, -2.0f, 0, 0.0f, 22.0f, 0.0f, 0.0f));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(sc6.M0(2131742897, null));
        SpannableString spannableString = new SpannableString(".");
        spannableString.setSpan(new t0(new View[]{textView3}), 0, 1, 33);
        spannableStringBuilder.append((CharSequence) spannableString);
        textView3.setText(spannableStringBuilder);
        textView3.setVisibility(8);
        bpc bpcVar = new bpc(activity);
        xocVar.d = bpcVar;
        xocVar.addView(bpcVar, que.c(-2.0f, -1));
        encVar3.G = xocVar;
        WeakHashMap weakHashMap2 = zjc.a;
        xocVar.setImportantForAccessibility(4);
        encVar3.Y.addView(encVar3.G, que.t(-2, -2, 1, 0, 0, 0, 6));
        if (sharedState != null && sharedState.getUser() != null && sharedState.isConference() && sharedState.getGroupCall() != null) {
            dnc dncVar = new dnc(activity);
            encVar3.H = dncVar;
            long j = sharedState.getUser().id;
            ArrayList<TLRPC.GroupCallParticipant> groupParticipants = sharedState.getGroupParticipants();
            int i9 = sharedState.getGroupCall().participants_count;
            if (groupParticipants != null) {
                size = groupParticipants.size();
            } else if (i9 <= 0) {
                dncVar.setVisibility(8);
                encVar3.Y.addView(encVar3.H, que.k(0.0f, 22.0f, 0.0f, 0.0f, -1, 30));
            } else {
                size = 0;
            }
            int max = Math.max(i9, size);
            int min = Math.min(3, groupParticipants == null ? 0 : groupParticipants.size());
            ic0 ic0Var = dncVar.b;
            ic0Var.i(min);
            int i10 = 0;
            while (i10 < min) {
                ic0Var.j(i10, i6, ce7.s1(i6).b2(fg3.n(groupParticipants.get(i10).peer)));
                i10++;
                j = j;
            }
            long j2 = j;
            ic0Var.a(false, true);
            if (max == 1 && (groupParticipants == null || groupParticipants.size() == 0 || (groupParticipants.size() == 1 && fg3.n(groupParticipants.get(0).peer) == j2))) {
                dncVar.setVisibility(8);
            } else {
                dncVar.c = new enb(sc6.H(',', "Participants", max), 14.0f, gl.o());
                dncVar.setVisibility(0);
                dncVar.invalidate();
            }
            encVar3.Y.addView(encVar3.H, que.k(0.0f, 22.0f, 0.0f, 0.0f, -1, 30));
        }
        encVar3.Y.setClipChildren(false);
        encVar3.Y.setClipToPadding(false);
        encVar3.Y.setPadding(0, 0, 0, gl.M(15.0f));
        encVar3.V = new a44(activity);
        encVar3.R = new jo0(activity, bmcVar);
        encVar3.V.setAlpha(0.0f);
        encVar3.R.setVisibility(8);
        zmcVar.addView(encVar3.E, que.d(ep7.h3, 204.0f, 1, 0.0f, 93.0f, 0.0f, 0.0f));
        zmcVar.addView(encVar3.Y, que.d(-1, -2.0f, 0, 0.0f, 135.0f, 0.0f, 0.0f));
        zmcVar.addView(encVar3.P, que.d(-2, -2.0f, 1, 0.0f, 0.0f, 0.0f, 0.0f));
        zmcVar.addView(encVar3.S, que.d(ep7.a5, -2.0f, 49, 0.0f, 118.0f, 0.0f, 0.0f));
        zmcVar.addView(encVar3.O, que.d(-2, -2.0f, 1, 0.0f, 0.0f, 0.0f, 0.0f));
        zmcVar.addView(encVar3.V, que.d(-1, 52.0f, 5, 0.0f, 0.0f, 0.0f, 0.0f));
        zmcVar.addView(encVar3.R, que.d(-1, -2.0f, 3, 0.0f, 380.0f, 0.0f, 0.0f));
        encVar3.j0 = new cmc(activity);
        encVar3.e = new xpc(activity, bmcVar);
        encVar3.f = new xpc(activity, bmcVar);
        encVar3.h = new xpc(activity, bmcVar);
        encVar3.n = new bnc(activity, 52.0f);
        encVar3.e.setTranslationY(gl.M(100.0f));
        encVar3.e.setScaleX(0.0f);
        encVar3.e.setScaleY(0.0f);
        encVar3.e.animate().setStartDelay(150L).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(250L).start();
        encVar3.f.setTranslationY(gl.M(100.0f));
        encVar3.f.setScaleX(0.0f);
        encVar3.f.setScaleY(0.0f);
        encVar3.f.animate().setStartDelay(166L).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(250L).start();
        encVar3.h.setTranslationY(gl.M(100.0f));
        encVar3.h.setScaleX(0.0f);
        encVar3.h.setScaleY(0.0f);
        encVar3.h.animate().setStartDelay(182L).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(250L).start();
        encVar3.n.setTranslationY(gl.M(100.0f));
        encVar3.n.setScaleX(0.0f);
        encVar3.n.setScaleY(0.0f);
        encVar3.n.animate().setStartDelay(198L).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(250L).start();
        encVar3.j0.addView(encVar3.e);
        encVar3.j0.addView(encVar3.f);
        encVar3.j0.addView(encVar3.h);
        encVar3.j0.addView(encVar3.n);
        o4 o4Var = new o4(activity);
        encVar3.f0 = o4Var;
        o4Var.setListener(new cnc(encVar3));
        encVar3.f0.setScaleX(1.15f);
        encVar3.f0.setScaleY(1.15f);
        zmcVar.addView(encVar3.j0, que.e(-1, -2, 80));
        float f = gl.P1() ? 100 : 27;
        zmcVar.addView(encVar3.f0, que.d(-1, 186.0f, 80, f, 0.0f, f, 0.0f));
        ImageView imageView = new ImageView(activity);
        encVar3.J = imageView;
        imageView.setBackground(pqb.f0(en2.o(-1, 76), 1, -1));
        encVar3.J.setImageResource(R.drawable.msg_addcontact);
        encVar3.J.setPadding(gl.M(16.0f), gl.M(16.0f), gl.M(16.0f), gl.M(16.0f));
        zmcVar.addView(encVar3.J, que.e(56, 56, 53));
        g1f.a(encVar3.J);
        ImageView imageView2 = new ImageView(activity);
        encVar3.I = imageView2;
        imageView2.setBackground(pqb.f0(en2.o(-1, 76), 1, -1));
        encVar3.I.setImageResource(R.drawable.msg_call_minimize_shadow);
        encVar3.I.setPadding(gl.M(16.0f), gl.M(16.0f), gl.M(16.0f), gl.M(16.0f));
        encVar3.I.setContentDescription(sc6.M0(2131753741, null));
        zmcVar.addView(encVar3.I, que.e(56, 56, 51));
        g1f.a(encVar3.I);
        e41 e41Var = new e41((Context) activity, (byte) 5);
        encVar3.L = e41Var;
        e41Var.setContentDescription(sc6.M0(2131742883, null));
        encVar3.L.setBackground(pqb.f0(en2.o(-1, 76), 1, -1));
        encVar3.L.setPadding(gl.M(12.0f), gl.M(12.0f), gl.M(12.0f), gl.M(12.0f));
        zmcVar.addView(encVar3.L, que.d(56, 56.0f, 53, 0.0f, 56.0f, 0.0f, 0.0f));
        encVar3.L.setAlpha(0.0f);
        encVar3.L.setOnClickListener(new qmc(encVar3, (byte) 5));
        byte b2 = 6;
        encVar3.I.setOnClickListener(new qmc(encVar3, b2));
        encVar3.J.setOnClickListener(new slb(encVar3, activity, (byte) 14));
        if (encVar3.u0.b) {
            encVar3.I.setVisibility(8);
            encVar3.J.setVisibility(8);
        }
        rnc rncVar = new rnc(activity);
        rncVar.a = new HashMap();
        rncVar.b = new ArrayList();
        rncVar.c = new ArrayList();
        TextPaint textPaint = new TextPaint();
        rncVar.r = textPaint;
        rncVar.setOrientation(1);
        rncVar.n = bmcVar;
        TransitionSet transitionSet = new TransitionSet();
        rncVar.d = transitionSet;
        byte b3 = 5;
        transitionSet.addTransition(new Fade(2).setDuration(150L)).addTransition(new ChangeBounds().setDuration(200L)).addTransition(new h7(b3).setDuration(200L));
        transitionSet.setOrdering(0);
        textPaint.setTextSize(gl.M(14.0f));
        encVar3.M0 = rncVar;
        rncVar.setGravity(80);
        encVar3.M0.setOnViewsUpdated(new pmc(encVar3, b3));
        zmcVar.addView(encVar3.M0, que.d(-1, 200.0f, 80, 16.0f, 0.0f, 16.0f, 0.0f));
        qpc qpcVar = new qpc(activity, 3, bmcVar, true);
        qpcVar.q(true);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        qpcVar.L = alignment;
        qpcVar.d = -1L;
        qpcVar.r0 = new pmc(encVar3, b2);
        qpcVar.U = true;
        qpcVar.h = gl.M(320.0f);
        qpcVar.e = true;
        qpcVar.n(10.0f, 6.0f, 10.0f, 6.0f);
        qpcVar.r(8.0f);
        encVar3.N0 = qpcVar;
        qpcVar.u(sc6.M0(2131743899, null));
        zmcVar.addView(encVar3.N0, que.d(-2, -2.0f, 80, 19.0f, 0.0f, 19.0f, 0.0f));
        qpc qpcVar2 = new qpc(activity, 1, bmcVar, false);
        qpcVar2.q(true);
        qpcVar2.L = alignment;
        qpcVar2.d = 4000L;
        qpcVar2.U = true;
        qpcVar2.h = gl.M(320.0f);
        qpcVar2.e = true;
        qpcVar2.n(10.0f, 6.0f, 10.0f, 6.0f);
        qpcVar2.r(8.0f);
        encVar3.O0 = qpcVar2;
        qpcVar2.u(sc6.M0(2131742946, null));
        zmcVar.addView(encVar3.O0, que.d(-2, -2.0f, 1, 0.0f, 0.0f, 0.0f, 0.0f));
        encVar3.y();
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            if (!encVar3.U0) {
                TL_phone.PhoneCall phoneCall = sharedInstance.privateCall;
                encVar3.U0 = phoneCall != null && phoneCall.video;
            }
            encVar3.f();
        }
        xmcVar2.addView(zmcVar);
        if (z) {
            encVar3.F0 = 0.0f;
            encVar3.I0 = true;
            VoIPService sharedInstance2 = VoIPService.getSharedInstance();
            if (sharedInstance2 != null && sharedInstance2.getVideoState(false) == 2) {
                encVar3.d0.setStub(wnc.d().s);
                encVar3.e0.setStub(wnc.d().r);
            }
            encVar3.u0.setAlpha(0.0f);
            encVar3.y();
            encVar3.E0 = true;
            wnc.T = true;
            if (wnc.V != null) {
                wnc.U.getClass();
                throw null;
            }
            encVar3.L0.d();
            gl.e3(new pmc(encVar3, (byte) 11), 32L);
        } else {
            encVar3.F0 = 1.0f;
            encVar3.x();
        }
        xnc.c();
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
        float f7 = wnc.d().d.x + wnc.d().F;
        float f8 = wnc.d().d.y + wnc.d().G;
        final float x = this.Z.getX();
        final float y = this.Z.getY();
        final float scaleX = this.Z.getScaleX();
        wnc.U.getClass();
        final float measuredWidth2 = f7 - ((this.d0.getMeasuredWidth() - (this.d0.getMeasuredWidth() * 0.25f)) / 2.0f);
        final float measuredHeight2 = f8 - ((this.d0.getMeasuredHeight() - (this.d0.getMeasuredHeight() * 0.25f)) / 2.0f);
        boolean z4 = this.m0;
        mmc mmcVar = this.Z;
        final float f9 = 0.0f;
        if (z4) {
            int measuredWidth3 = mmcVar.getMeasuredWidth();
            if (!this.n0 || measuredWidth3 == 0) {
                c = 0;
                f5 = 0.0f;
                measuredWidth = 1.0f;
                f6 = 1.0f;
                z3 = false;
            } else {
                f5 = (this.u0.getMeasuredWidth() / measuredWidth3) * 0.25f * 0.4f;
                c = 0;
                measuredWidth = dp1.v(wnc.d().f, 0.25f, 0.4f, (wnc.d().f * 0.25f) + (f7 - ((this.Z.getMeasuredWidth() - (this.Z.getMeasuredWidth() * f5)) / 2.0f))) - gl.M(4.0f);
                f6 = dp1.v(wnc.d().h, 0.25f, 0.4f, (wnc.d().h * 0.25f) + (f8 - ((this.Z.getMeasuredHeight() - (this.Z.getMeasuredHeight() * f5)) / 2.0f))) - gl.M(4.0f);
                z3 = true;
            }
            float f10 = f5;
            measuredHeight = f6;
            z2 = z3;
            f = f10;
        } else {
            c = 0;
            measuredWidth = f7 - ((mmcVar.getMeasuredWidth() - (this.Z.getMeasuredWidth() * 0.25f)) / 2.0f);
            measuredHeight = f8 - ((this.Z.getMeasuredHeight() - (this.Z.getMeasuredHeight() * 0.25f)) / 2.0f);
            f = 0.25f;
            z2 = true;
        }
        final float f11 = measuredWidth;
        final float M = this.m0 ? gl.M(4.0f) : 0.0f;
        final float M2 = (gl.M(4.0f) * 1.0f) / f;
        if (this.m0) {
            wnc.U.getClass();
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
            this.d0.setRoundCorners((gl.M(6.0f) * 1.0f) / 0.25f);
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
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: tmc
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float f13 = 1.0f - floatValue;
                enc encVar = enc.this;
                encVar.F0 = f13;
                encVar.x();
                if (z2) {
                    float f14 = (f * floatValue) + (scaleX * f13);
                    encVar.Z.setScaleX(f14);
                    encVar.Z.setScaleY(f14);
                    encVar.Z.setTranslationX((f11 * floatValue) + (x * f13));
                    encVar.Z.setTranslationY((measuredHeight * floatValue) + (y * f13));
                    encVar.Z.setCornerRadius((M2 * floatValue) + (M * f13));
                    encVar.Z.setAlpha((f9 * floatValue) + (1.0f * f13));
                }
                float f15 = (f12 * floatValue) + (1.0f * f13);
                encVar.d0.setScaleX(f15);
                encVar.d0.setScaleY(f15);
                float f16 = 0.0f * f13;
                float f17 = (measuredWidth2 * floatValue) + f16;
                float f18 = (measuredHeight2 * floatValue) + f16;
                encVar.d0.setTranslationX(f17);
                encVar.d0.setTranslationY(f18);
                encVar.d0.setRoundCorners(((gl.M(4.0f) * floatValue) * 1.0f) / f15);
                if (!encVar.Z.Q) {
                    encVar.e0.d(false, floatValue);
                }
                encVar.u0.invalidate();
            }
        });
        return ofFloat;
    }

    public final void b() {
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().unregisterStateListener(this);
        }
        ep7.e().n(this, ep7.R4);
        ep7.f(this.a).n(this, ep7.P4);
        ep7.e().n(this, ep7.l4);
        ep7.e().n(this, ep7.E2);
        ep7.e().n(this, ep7.J5);
        jec jecVar = this.N;
        if (jecVar != null) {
            jecVar.dismiss();
            this.N = null;
        }
    }

    public final void c(boolean z) {
        ValueAnimator ofFloat;
        if (this.B0 && this.C0 != z && this.x0) {
            this.C0 = z;
            mpc mpcVar = this.x;
            byte b = 1;
            if (mpcVar.L && z != mpcVar.F) {
                mpcVar.F = z;
                float[] fArr = {1.0f, 0.0f};
                if (z) {
                    // fill-array-data instruction
                    fArr[0] = 0.0f;
                    fArr[1] = 1.0f;
                    ofFloat = ValueAnimator.ofFloat(fArr);
                } else {
                    ofFloat = ValueAnimator.ofFloat(fArr);
                }
                mpcVar.c = ofFloat;
                ofFloat.addUpdateListener(new lpc(mpcVar, b));
                mpcVar.c.setInterpolator(t43.f);
                mpcVar.c.setDuration(200L);
                mpcVar.c.start();
            }
            if (z) {
                int i = kha.b1;
                if (i < 2) {
                    kha.b1 = i + 2;
                    SharedPreferences.Editor edit = ce7.e1().edit();
                    edit.putInt("callEncryptionHintDisplayedCount", kha.b1);
                    edit.apply();
                }
                this.O0.f(true);
                gl.r(this.S0);
                this.R0 = false;
                if (this.E.getVisibility() == 0) {
                    this.E.animate().setStartDelay(0L).translationY(gl.M(48.0f)).scaleY(0.1f).scaleX(0.1f).alpha(0.0f).setDuration(200L).setInterpolator(t43.f).start();
                }
                this.P.animate().setListener(null).cancel();
                this.P.setVisibility(0);
                this.P.setAlpha(0.0f);
                this.P.setScaleX(0.3f);
                this.P.setScaleY(0.3f);
                this.P.animate().alpha(1.0f).scaleY(1.0f).scaleX(1.0f).setDuration(340L).setInterpolator(t43.g).start();
                ViewPropertyAnimator translationY = this.O.animate().scaleX(1.72f).scaleY(1.72f).translationY(gl.M(140.0f));
                t43 t43Var = t43.f;
                km8.t(translationY, t43Var, 400L);
                this.S.animate().setListener(null).cancel();
                this.S.setVisibility(0);
                this.S.setTranslationY(-gl.M(120.0f));
                this.S.setScaleX(0.7f);
                this.S.setScaleY(0.7f);
                this.S.setAlpha(0.0f);
                this.S.animate().alpha(1.0f).translationY(0.0f).scaleX(1.0f).scaleY(1.0f).setDuration(400L).setListener(new umc(this, (byte) 3)).setInterpolator(t43Var).start();
            } else {
                if (this.E.getVisibility() == 0) {
                    this.E.animate().setStartDelay(50L).translationY(0.0f).scaleX(1.0f).scaleY(1.0f).alpha(1.0f).setDuration(250L).setInterpolator(t43.f).start();
                }
                this.P.animate().setListener(null).cancel();
                ViewPropertyAnimator duration = this.P.animate().alpha(0.0f).scaleY(0.3f).scaleX(0.3f).setDuration(230L);
                t43 t43Var2 = t43.f;
                duration.setInterpolator(t43Var2).setListener(new dg4(this.P)).start();
                this.O.animate().scaleX(1.0f).scaleY(1.0f).translationY(0.0f).setInterpolator(t43Var2).setDuration(280L).start();
                this.S.animate().setListener(null).cancel();
                this.S.animate().alpha(0.0f).scaleY(0.7f).scaleX(0.7f).translationY(-gl.M(120.0f)).setListener(new umc(this, (byte) 4)).setDuration(250L).setInterpolator(t43Var2).start();
            }
            this.q0 = this.p0;
            y();
        }
    }

    public final void d() {
        this.u0.b();
    }

    @Override // ap7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ep7.P4) {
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
        if (i == ep7.l4) {
            v(true);
            return;
        }
        if (i == ep7.E2) {
            this.u0.b();
            return;
        }
        if (i == ep7.R4) {
            this.E.setAmplitude(((Float) objArr[0]).floatValue() * 15.0f);
            return;
        }
        if (i == ep7.J5) {
            boolean booleanValue = ((Boolean) objArr[0]).booleanValue();
            this.g0 = booleanValue;
            if (booleanValue) {
                this.E.b(true, true);
            }
        }
    }

    public final void e() {
        enc encVar;
        byte b = 0;
        if (this.g1) {
            this.g1 = false;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
            this.i1 = ofFloat;
            encVar = this;
            ofFloat.addUpdateListener(new yt4(encVar, this.f1, this.Y0, this.Z0, (byte) 2));
            encVar.i1.addListener(new umc(encVar, b));
            encVar.i1.setDuration(350L);
            encVar.i1.setInterpolator(t43.f);
            encVar.i1.start();
        } else {
            encVar = this;
        }
        encVar.h1 = false;
        encVar.a1 = false;
    }

    public final void f() {
        this.e0.d.b(VideoCapturerDevice.getEglBase().getEglBaseContext(), new vmc(this));
        this.d0.d.c(VideoCapturerDevice.getEglBase().getEglBaseContext(), new wmc(this), EglBase.CONFIG_PLAIN, new fnc());
        this.c0.b(VideoCapturerDevice.getEglBase().getEglBaseContext(), null);
    }

    public final void g() {
        if (this.G0 || this.E0) {
            return;
        }
        ymc ymcVar = this.o0;
        if (ymcVar != null) {
            ymcVar.a(false, false);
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
                enc encVar = m1;
                wnc.f(encVar.b, encVar.a, encVar.u0.getMeasuredWidth(), measuredHeight, 1);
                WindowInsets windowInsets = m1.r0;
                if (windowInsets != null) {
                    wnc.W = windowInsets.getSystemWindowInsetTop();
                    m1.r0.getSystemWindowInsetBottom();
                }
            }
            if (wnc.d() != null) {
                ViewPropertyAnimator duration = this.L.animate().alpha(0.0f).setDuration(150L);
                t43 t43Var = t43.f;
                duration.setInterpolator(t43Var).start();
                this.I.animate().alpha(0.0f).setDuration(150L).setInterpolator(t43Var).start();
                this.J.animate().alpha(0.0f).setDuration(150L).setInterpolator(t43Var).start();
                this.O.animate().alpha(0.0f).setDuration(150L).setInterpolator(t43Var).start();
                this.Y.animate().alpha(0.0f).setDuration(150L).setInterpolator(t43Var).start();
                this.j0.animate().alpha(0.0f).setDuration(350L).setInterpolator(t43Var).start();
                this.h0.animate().alpha(0.0f).setDuration(350L).setInterpolator(t43Var).start();
                this.i0.animate().alpha(0.0f).setDuration(350L).setInterpolator(t43Var).start();
                this.a0.animate().alpha(0.0f).setDuration(350L).setInterpolator(t43Var).start();
                this.M0.animate().alpha(0.0f).setDuration(350L).setInterpolator(t43Var).start();
                wnc.T = true;
                this.E0 = true;
                ValueAnimator a = a(false);
                this.L0.d();
                a.addListener(new umc(this, b));
                a.setDuration(350L);
                a.setInterpolator(t43Var);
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
        this.n.c(R.drawable.calls_decline, -1, -1041108, 1.0f, true, sc6.M0(2131743055, null), false, false);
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
        final int M = gl.M(24.0f);
        final int M2 = gl.M(62.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: rmc
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator3) {
                float floatValue = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                enc encVar = enc.this;
                encVar.f0.setTranslationY(M2 * floatValue);
                int i = (int) (marginEnd - ((r0 + M) * floatValue));
                ViewGroup.MarginLayoutParams marginLayoutParams2 = marginLayoutParams;
                marginLayoutParams2.leftMargin = i;
                marginLayoutParams2.rightMargin = i;
                encVar.f0.requestLayout();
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
        animatorSet.addListener(new xf8((Object) this, (Object) runnable, (byte) 22));
        animatorSet.start();
        gl.e3(new pmc(this, (byte) 7), 133L);
    }

    public final void j(xpc xpcVar, VoIPService voIPService) {
        if (!this.n0) {
            xpcVar.d(2, false, false);
            xpcVar.setOnBtnClickedListener(null);
            xpcVar.setEnabled(false);
        } else {
            xpcVar.setEnabled(true);
            if (voIPService.isFrontFaceCamera()) {
                xpcVar.d(2, !voIPService.isSwitchingCamera(), false);
            } else {
                xpcVar.d(2, voIPService.isSwitchingCamera(), false);
            }
            xpcVar.setOnBtnClickedListener(new n68((Object) this, (Object) voIPService, (Object) xpcVar, (byte) 19));
        }
    }

    public final void k(xpc xpcVar, VoIPService voIPService, boolean z) {
        xpcVar.d(1, voIPService.isMicMute(), false);
        mmc mmcVar = this.Z;
        boolean isMicMute = voIPService.isMicMute();
        ValueAnimator valueAnimator = mmcVar.g0;
        if (z) {
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(mmcVar.L, isMicMute ? 1.0f : 0.0f);
            mmcVar.g0 = ofFloat;
            ofFloat.addUpdateListener(mmcVar.h0);
            mmcVar.g0.setDuration(150L);
            mmcVar.g0.start();
        } else {
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            mmcVar.L = isMicMute ? 1.0f : 0.0f;
            mmcVar.invalidate();
        }
        xpcVar.setOnBtnClickedListener(new omc(this, (byte) 4));
    }

    public final void l(final xpc xpcVar, final VoIPService voIPService) {
        VoipAudioManager voipAudioManager = VoipAudioManager.get();
        final int i = 0;
        if (voIPService.isBluetoothOn()) {
            xpcVar.d(4, false, false);
            i = 2;
        } else if (voipAudioManager.isSpeakerphoneOn()) {
            xpcVar.d(5, true, false);
        } else {
            xpcVar.d(5, false, false);
            i = 1;
        }
        xpcVar.setEnabled(true);
        xpcVar.setOnBtnClickedListener(new vpc() { // from class: smc
            @Override // vpc
            public final void c(wpc wpcVar) {
                if (VoIPService.getSharedInstance() != null) {
                    enc encVar = enc.this;
                    gl.r(encVar.S0);
                    encVar.R0 = false;
                    VoIPService.getSharedInstance().toggleSpeakerphoneOrShowRouteSheet(encVar.b, false, Integer.valueOf(i));
                    encVar.l(xpcVar, voIPService);
                }
            }
        });
    }

    public final void m(xpc xpcVar, VoIPService voIPService, boolean z) {
        if (!((this.n0 || this.m0) ? true : voIPService.isVideoAvailable())) {
            xpcVar.d(3, true, false);
            xpcVar.setOnClickListener(null);
            xpcVar.setEnabled(false);
            return;
        }
        if (!this.n0) {
            xpcVar.d(3, true, z);
        } else if (voIPService.isScreencast()) {
            xpcVar.d(3, false, z);
        } else {
            xpcVar.d(3, false, z);
        }
        xpcVar.setOnBtnClickedListener(new omc(this, (byte) 5));
        xpcVar.setEnabled(true);
    }

    public final void o(boolean z, boolean z2) {
        boolean z3 = (this.n0 || this.m0) ? false : true;
        ap5 ap5Var = this.E;
        byte b = 8;
        if (!z) {
            ap5Var.animate().setListener(null).cancel();
            this.E.setTranslationY(0.0f);
            this.E.setAlpha(1.0f);
            this.E.setScaleX(1.0f);
            this.E.setScaleY(1.0f);
            this.E.setVisibility(z3 ? 0 : 8);
        } else if (z3) {
            if (ap5Var.getTag() == null) {
                this.E.animate().setListener(null).cancel();
                this.E.setVisibility(0);
                if (!this.C0) {
                    ap5 ap5Var2 = this.E;
                    if (z2) {
                        ap5Var2.setAlpha(0.0f);
                        this.E.animate().alpha(1.0f).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(150L).setInterpolator(t43.f).start();
                    } else {
                        ap5Var2.setAlpha(0.0f);
                        this.E.setTranslationY(-gl.M(135.0f));
                        this.E.animate().alpha(1.0f).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(150L).setInterpolator(t43.f).start();
                    }
                } else if (z2) {
                    this.E.setAlpha(0.0f);
                    this.E.setTranslationY(gl.M(48.0f));
                    this.E.setScaleX(0.1f);
                    this.E.setScaleY(0.1f);
                }
            }
        } else if (ap5Var.getTag() != null) {
            this.E.animate().setListener(null).cancel();
            this.E.setTranslationY(0.0f);
            this.E.animate().alpha(0.0f).setDuration(150L).scaleX(0.1f).scaleY(0.1f).setInterpolator(t43.f).setListener(new umc(this, b)).start();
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
        xnc.c();
        y();
    }

    @Override // org.telegram.messenger.voip.VoIPService.StateListener
    public final void onSignalBarsCountChanged(int i) {
        ppc ppcVar;
        if (i > 0) {
            this.j1 = true;
        }
        if (this.G == null || (ppcVar = this.w) == null) {
            return;
        }
        int i2 = ppcVar.W;
        if ((i2 == 2 || i2 == 3) && this.j1) {
            gl.e3(new vf7((Object) this, i, (byte) 27), 400L);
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
        e63 e63Var = new e63(0, null, this.b);
        boolean[] zArr = new boolean[3];
        e63Var.S = sc6.M0(2131743052, null);
        e63Var.U = charSequence;
        e63Var.m0 = sc6.M0(2131747550, null);
        e63Var.n0 = null;
        e63Var.show();
        for (int i = 0; i < 3; i++) {
            if (zArr[i] && (textView = (TextView) e63Var.c(-(i + 1))) != null) {
                nrb.X(textView, pqb.q7, e63Var.j1);
            }
        }
        e63Var.setCanceledOnTouchOutside(true);
        e63Var.setOnDismissListener(new gn8(this, (byte) 14));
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
        mmc mmcVar = this.Z;
        if (i != 0) {
            boolean z2 = (mmcVar.getTag() == null || ((Integer) this.Z.getTag()).intValue() == 0) ? false : z;
            mmc mmcVar2 = this.Z;
            if (!z) {
                mmcVar2.setVisibility(0);
            } else if (mmcVar2.getTag() != null && ((Integer) this.Z.getTag()).intValue() == 0) {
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
                animatorSet3.playTogether(ObjectAnimator.ofFloat(this.Z, (Property<mmc, Float>) View.ALPHA, 0.0f, 1.0f), ObjectAnimator.ofFloat(this.Z, (Property<mmc, Float>) View.SCALE_X, 0.7f, 1.0f), ObjectAnimator.ofFloat(this.Z, (Property<mmc, Float>) View.SCALE_Y, 0.7f, 1.0f));
                this.A0 = animatorSet3;
                animatorSet3.setDuration(150L).start();
            }
            if (this.Z.getTag() == null || ((Integer) this.Z.getTag()).intValue() != 2) {
                mmc mmcVar3 = this.Z;
                if (mmcVar3.E < 0.0f) {
                    mmcVar3.d(1.0f, 1.0f);
                    this.b0 = true;
                }
            }
            this.Z.c(i == 2, z2);
            this.b0 = i != 2;
        } else if (!z) {
            mmcVar.setVisibility(8);
        } else if (mmcVar.getTag() != null && ((Integer) this.Z.getTag()).intValue() != 0) {
            AnimatorSet animatorSet4 = this.A0;
            if (animatorSet4 != null) {
                animatorSet4.removeAllListeners();
                this.A0.cancel();
            }
            AnimatorSet animatorSet5 = new AnimatorSet();
            mmc mmcVar4 = this.Z;
            animatorSet5.playTogether(ObjectAnimator.ofFloat(mmcVar4, (Property<mmc, Float>) View.ALPHA, mmcVar4.getAlpha(), 0.0f));
            if (this.Z.getTag() != null && ((Integer) this.Z.getTag()).intValue() == 2) {
                mmc mmcVar5 = this.Z;
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(mmcVar5, (Property<mmc, Float>) View.SCALE_X, mmcVar5.getScaleX(), 0.7f);
                mmc mmcVar6 = this.Z;
                animatorSet5.playTogether(ofFloat, ObjectAnimator.ofFloat(mmcVar6, (Property<mmc, Float>) View.SCALE_Y, mmcVar6.getScaleX(), 0.7f));
            }
            this.A0 = animatorSet5;
            animatorSet5.addListener(new umc(this, (byte) 7));
            this.A0.setDuration(250L).setInterpolator(t43.f);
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
        h2c h2cVar = this.Q0;
        if (z) {
            if (!z2) {
                this.N0.f(true);
                this.O0.f(true);
                ViewPropertyAnimator translationY = this.F.animate().alpha(1.0f).setDuration(150L).translationY(0.0f);
                t43 t43Var = t43.f;
                translationY.setInterpolator(t43Var).start();
                this.G.animate().alpha(1.0f).setDuration(150L).translationY(0.0f).setInterpolator(t43Var).start();
                this.L.animate().alpha(1.0f).translationY(0.0f).setDuration(150L).setInterpolator(t43Var).start();
                this.I.animate().alpha(1.0f).translationY(0.0f).setDuration(150L).setInterpolator(t43Var).start();
                this.J.animate().alpha(1.0f).translationY(0.0f).setDuration(150L).setInterpolator(t43Var).start();
                this.O.animate().alpha(1.0f).translationY(0.0f).setDuration(150L).setInterpolator(t43Var).start();
                this.j0.animate().alpha(1.0f).translationY(0.0f).setDuration(150L).setInterpolator(t43Var).start();
                this.h0.animate().alpha(1.0f).setDuration(150L).setInterpolator(t43Var).start();
                this.i0.animate().alpha(1.0f).setDuration(150L).setInterpolator(t43Var).start();
                ValueAnimator ofFloat = ValueAnimator.ofFloat(this.y0, 1.0f);
                this.P0 = ofFloat;
                ofFloat.addUpdateListener(h2cVar);
                this.P0.setDuration(150L).setInterpolator(t43Var);
                this.P0.start();
                this.j0.setEnabled(true);
            }
        } else if (z2) {
            ViewPropertyAnimator duration = this.L.animate().alpha(0.0f).translationY(-gl.M(10.0f)).setDuration(150L);
            t43 t43Var2 = t43.f;
            duration.setInterpolator(t43Var2).start();
            this.I.animate().alpha(0.0f).translationY(-gl.M(10.0f)).setDuration(150L).setInterpolator(t43Var2).start();
            this.J.animate().alpha(0.0f).translationY(-gl.M(10.0f)).setDuration(150L).setInterpolator(t43Var2).start();
            this.O.animate().alpha(0.0f).translationY(-gl.M(10.0f)).setDuration(150L).setInterpolator(t43Var2).start();
            this.F.animate().alpha(0.0f).setDuration(150L).translationY(-gl.M(10.0f)).setInterpolator(t43Var2).start();
            this.G.animate().alpha(0.0f).setDuration(150L).translationY(-gl.M(10.0f)).setInterpolator(t43Var2).start();
            this.j0.animate().alpha(0.0f).translationY(gl.M(10.0f)).setDuration(150L).setInterpolator(t43Var2).start();
            this.h0.animate().alpha(0.0f).setDuration(150L).setInterpolator(t43Var2).start();
            this.i0.animate().alpha(0.0f).setDuration(150L).setInterpolator(t43Var2).start();
            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(this.y0, 0.0f);
            this.P0 = ofFloat2;
            ofFloat2.addUpdateListener(h2cVar);
            this.P0.setDuration(150L).setInterpolator(t43Var2);
            this.P0.start();
            gl.r(this.S0);
            this.R0 = false;
            this.j0.setEnabled(false);
            this.O0.f(true);
            i = ep7.f2;
            this.x0 = z;
            xmc xmcVar = this.u0;
            if (z) {
                xmcVar.setSystemUiVisibility(xmcVar.getSystemUiVisibility() | 4);
            } else {
                xmcVar.setSystemUiVisibility(xmcVar.getSystemUiVisibility() & (-5));
            }
            this.M0.animate().translationY((-gl.M(16.0f)) - (this.x0 ? gl.M(80.0f) : 0)).setDuration(150L).setStartDelay(i).setInterpolator(t43.f).start();
        }
        i = 0;
        this.x0 = z;
        xmc xmcVar2 = this.u0;
        if (z) {
        }
        this.M0.animate().translationY((-gl.M(16.0f)) - (this.x0 ? gl.M(80.0f) : 0)).setDuration(150L).setStartDelay(i).setInterpolator(t43.f).start();
    }

    public final void s() {
        if (VoIPService.getSharedInstance() != null) {
            pmc pmcVar = this.S0;
            gl.r(pmcVar);
            this.R0 = false;
            if (this.z0 && this.x0) {
                gl.e3(pmcVar, 3000L);
                this.R0 = true;
            }
        }
    }

    public final void t() {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            if (this.w0.isTouchExplorationEnabled()) {
                this.s.announceForAccessibility(!this.n0 ? sc6.M0(2131754727, null) : sc6.M0(2131754728, null));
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
                ymc ymcVar = new ymc(this, this.s.getContext(), r0[0], r0[1]);
                this.o0 = ymcVar;
                WindowInsets windowInsets = this.r0;
                if (windowInsets != null) {
                    ymcVar.setBottomPadding(windowInsets.getSystemWindowInsetBottom());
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
                Transition duration = new h7((byte) 4).setDuration(250L);
                t43 t43Var = t43.f;
                transitionSet.addTransition(duration.setInterpolator(t43Var)).addTransition(new ChangeBounds().setDuration(250L).setInterpolator(t43Var));
                transitionSet.excludeChildren(dpc.class, true);
                transitionSet.excludeChildren(xpc.class, true);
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
                this.n.c(R.drawable.calls_decline, -1, -1041108, 1.0f, true, sc6.M0(2131743055, null), false, z);
                this.n.setOnClickListener(new qmc(this, null == true ? 1 : 0));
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
    /* JADX WARN: Type inference failed for: r0v17, types: [de0] */
    /* JADX WARN: Type inference failed for: r0v18, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r0v19 */
    /* JADX WARN: Type inference failed for: r0v20, types: [vl] */
    /* JADX WARN: Type inference failed for: r0v35 */
    /* JADX WARN: Type inference failed for: r2v19, types: [de0] */
    /* JADX WARN: Type inference failed for: r2v20, types: [de0] */
    /* JADX WARN: Type inference failed for: r2v3, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r2v5, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r2v6, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r2v7, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r2v8, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r2v9, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r3v12, types: [int] */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v25 */
    /* JADX WARN: Type inference failed for: r6v0, types: [de0[]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void v(boolean z) {
        VoIPService sharedInstance;
        byte[] bArr;
        ?? r6;
        Drawable[] drawableArr;
        boolean z2;
        ml mlVar;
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
            yc4.g(e, false);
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
                yv3.k(emojifyForCall[i2]);
                uv3 g = yv3.g(emojifyForCall[i2]);
                if (g != null) {
                    g.setBounds(z3 ? 1 : 0, z3 ? 1 : 0, gl.M(40.0f), gl.M(40.0f));
                    g.b();
                    int[] iArr = new int[1];
                    TextPaint textPaint = new TextPaint(1);
                    textPaint.setTextSize(gl.M(28.0f));
                    CharSequence m = yv3.m(emojifyForCall[i2], textPaint.getFontMetricsInt(), z3, iArr, z3 ? 1 : 0);
                    boolean z4 = m instanceof Spannable;
                    int i3 = this.a;
                    if (z4) {
                        Spannable spannable = (Spannable) m;
                        vv3[] vv3VarArr = (vv3[]) spannable.getSpans(z3 ? 1 : 0, spannable.length(), vv3.class);
                        gm[] gmVarArr = (gm[]) spannable.getSpans(z3 ? 1 : 0, spannable.length(), gm.class);
                        if (vv3VarArr != null) {
                            if ((iArr[z3 ? 1 : 0] - vv3VarArr.length) - (gmVarArr == null ? z3 ? 1 : 0 : gmVarArr.length) <= 0) {
                                int length = vv3VarArr.length;
                                int i4 = z3 ? 1 : 0;
                                ?? r3 = z3;
                                while (i4 < length) {
                                    vv3 vv3Var = vv3VarArr[i4];
                                    TLRPC.TL_inputStickerSetShortName tL_inputStickerSetShortName = new TLRPC.TL_inputStickerSetShortName();
                                    tL_inputStickerSetShortName.short_name = "StaticEmoji";
                                    TLRPC.TL_messages_stickerSet m0 = ot6.d0(i3).m0(tL_inputStickerSetShortName, Integer.valueOf((int) r3), false, true, new ak9(this, (byte) 24));
                                    if (m0 != null) {
                                        String replace = vv3Var.d.replace("️", "");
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
                                            if (TextUtils.equals(y57.V(document, null, null).replace("️", ""), replace)) {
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
                            if ((drawable instanceof vl) && ((vl) drawable).h() == document.id) {
                                r0 = (vl) drawableArr[i2];
                            } else {
                                vl vlVar = new vl(21, i3, document);
                                drawableArr[i2] = vlVar;
                                r0 = vlVar;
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
                if (drawable2 instanceof uv3) {
                    z2 = ((uv3) drawable2).a();
                } else {
                    if ((drawable2 instanceof vl) && (mlVar = ((vl) drawable2).k) != null) {
                        Drawable drawable3 = mlVar.b0;
                        if (!(drawable3 instanceof uv3) || ((uv3) drawable3).a()) {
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
                            km8.t(r6[i8].animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f), t43.k, 250L);
                        }
                    }
                }
                this.O0.postDelayed(new pmc(this, (byte) 9), 1000L);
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
        e41 e41Var = this.L;
        if (i2 != i) {
            gl.M3(e41Var, i);
        } else {
            e41Var.setImageResource(i);
        }
        this.K = i;
    }

    public final void x() {
        this.k0.setColor(en2.o(-16777216, (int) (this.y0 * 102.0f * this.F0)));
        this.l0.setColor(en2.o(-16777216, (int) (127.5f * this.F0)));
        zmc zmcVar = this.s;
        if (zmcVar != null) {
            zmcVar.invalidate();
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0839  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0913  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0967  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0642  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0a0c  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x0a51  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x0a72  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x0b35  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x0b86  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x0b7e  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x0aac  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x0ad0  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x0aef  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x0ac4  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x0a7e  */
    /* JADX WARN: Removed duplicated region for block: B:274:0x0bd3  */
    /* JADX WARN: Removed duplicated region for block: B:281:0x0bf1  */
    /* JADX WARN: Removed duplicated region for block: B:289:0x0cb8  */
    /* JADX WARN: Removed duplicated region for block: B:304:0x0d2f  */
    /* JADX WARN: Removed duplicated region for block: B:309:0x0d4a A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:314:0x0d55  */
    /* JADX WARN: Removed duplicated region for block: B:317:0x0d5c  */
    /* JADX WARN: Removed duplicated region for block: B:322:0x0d89  */
    /* JADX WARN: Removed duplicated region for block: B:325:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:326:0x0d6e  */
    /* JADX WARN: Removed duplicated region for block: B:332:0x0c68  */
    /* JADX WARN: Removed duplicated region for block: B:336:0x0be6  */
    /* JADX WARN: Removed duplicated region for block: B:344:0x09dd  */
    /* JADX WARN: Removed duplicated region for block: B:357:0x08c6  */
    /* JADX WARN: Removed duplicated region for block: B:380:0x07bc  */
    /* JADX WARN: Removed duplicated region for block: B:382:0x0746  */
    /* JADX WARN: Removed duplicated region for block: B:393:0x072d  */
    /* JADX WARN: Removed duplicated region for block: B:402:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x072b  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x073a  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x07b5  */
    /* JADX WARN: Type inference failed for: r2v56 */
    /* JADX WARN: Type inference failed for: r2v60 */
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
        boolean z6;
        int childsHight;
        mmc mmcVar;
        mmc mmcVar2;
        boolean z7;
        boolean z8;
        boolean z9;
        apc apcVar;
        VideoSink videoSink;
        boolean isMicMute;
        int i3;
        int remoteAudioState;
        int i4;
        int remoteVideoState;
        boolean z10;
        TL_phone.PhoneCall phoneCall;
        VoIPService.SharedUIParams sharedUIParams;
        t43 t43Var;
        Layout layout;
        int lineCount;
        float f;
        float f2;
        TL_phone.PhoneCall phoneCall2;
        float f3;
        boolean z11;
        boolean z12;
        TextView textView;
        byte b;
        if (this.G0 || this.E0) {
            return;
        }
        boolean z13 = true;
        boolean z14 = this.q0 != -1;
        VoIPServiceState sharedState = VoIPService.getSharedState();
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        int i5 = this.p0;
        TLRPC.User user = this.d;
        int i6 = 2;
        char c = 2;
        if (i5 == 1 || i5 == 2) {
            this.G.b(sc6.M0(2131743063, null), true, z14);
        } else {
            if (i5 != 3) {
                if (i5 == 4) {
                    this.G.b(sc6.M0(2131743052, null), false, z14);
                    VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                    String lastError = sharedInstance2 != null ? sharedInstance2.getLastError() : Instance.ERROR_UNKNOWN;
                    if (TextUtils.equals(lastError, Instance.ERROR_UNKNOWN)) {
                        gl.e3(new pmc(this, (byte) 2), 1000L);
                    } else if (TextUtils.equals(lastError, Instance.ERROR_INCOMPATIBLE)) {
                        p(gl.T2(sc6.a0("VoipPeerIncompatible", null, 2131742907, uv2.m(0, user.first_name, user.last_name))));
                    } else if (TextUtils.equals(lastError, Instance.ERROR_PEER_OUTDATED)) {
                        if (this.U0) {
                            String a0 = sc6.a0("VoipPeerVideoOutdated", null, 2131742905, cec.k(user, true));
                            boolean[] zArr = new boolean[1];
                            e63 e63Var = new e63(0, null, this.b);
                            boolean[] zArr2 = new boolean[3];
                            e63Var.S = sc6.M0(2131743052, null);
                            e63Var.U = gl.T2(a0);
                            String M0 = sc6.M0(2131752562, null);
                            omc omcVar = new omc(this, (byte) 1);
                            e63Var.o0 = M0;
                            e63Var.p0 = omcVar;
                            String M02 = sc6.M0(2131742904, null);
                            kz9 kz9Var = new kz9(this, zArr, (byte) 22);
                            e63Var.m0 = M02;
                            e63Var.n0 = kz9Var;
                            e63Var.show();
                            for (int i7 = 0; i7 < 3; i7++) {
                                if (zArr2[i7] && (textView = (TextView) e63Var.c(-(i7 + 1))) != null) {
                                    nrb.X(textView, pqb.q7, e63Var.j1);
                                }
                            }
                            e63Var.setCanceledOnTouchOutside(true);
                            e63Var.setOnDismissListener(new ff(this, zArr, (byte) 17));
                        } else {
                            p(gl.T2(sc6.a0("VoipPeerOutdated", null, 2131742906, cec.k(user, true))));
                        }
                    } else if (TextUtils.equals(lastError, Instance.ERROR_PRIVACY)) {
                        p(gl.T2(sc6.a0(null, null, 2131752579, uv2.m(0, user.first_name, user.last_name))));
                        ij.i0(this.b, this.a, user.id);
                    } else if (TextUtils.equals(lastError, Instance.ERROR_AUDIO_IO)) {
                        p("Error initializing audio hardware");
                    } else if (TextUtils.equals(lastError, Instance.ERROR_LOCALIZED)) {
                        this.u0.b();
                    } else if (TextUtils.equals(lastError, Instance.ERROR_CONNECTION_SERVICE)) {
                        p(sc6.M0(2131743054, null));
                    } else {
                        gl.e3(new pmc(this, (byte) 1), 1000L);
                    }
                } else if (i5 != 5) {
                    switch (i5) {
                        case 11:
                            boolean z15 = sharedInstance != null && sharedInstance.hasRate();
                            this.e0.c();
                            if (!z15 || this.G0) {
                                gl.e3(new pmc(this, (byte) 0), 200L);
                                break;
                            } else {
                                if (this.x0) {
                                    int[] iArr = new int[2];
                                    int i8 = gl.q.x;
                                    this.n.getLocationOnScreen(iArr);
                                    int measuredWidth = ((i8 - iArr[0]) - ((this.n.getMeasuredWidth() - gl.M(52.0f)) / 2)) - gl.M(52.0f);
                                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.V.getLayoutParams();
                                    marginLayoutParams.rightMargin = measuredWidth;
                                    marginLayoutParams.leftMargin = measuredWidth;
                                    this.V.setTranslationY(iArr[1]);
                                    this.V.setAlpha(1.0f);
                                    this.V.setLayoutParams(marginLayoutParams);
                                    this.j0.animate().alpha(0.0f).setDuration(80L).start();
                                    gl.e3(new fmc(this, sharedInstance, c), 2L);
                                    b = 0;
                                } else {
                                    this.j0.setVisibility(8);
                                    FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.V.getLayoutParams();
                                    layoutParams.rightMargin = gl.M(18.0f);
                                    layoutParams.leftMargin = gl.M(18.0f);
                                    int M2 = gl.M(36.0f);
                                    layoutParams.bottomMargin = M2;
                                    WindowInsets windowInsets = this.r0;
                                    if (windowInsets != null) {
                                        layoutParams.bottomMargin = windowInsets.getSystemWindowInsetBottom() + M2;
                                    }
                                    layoutParams.gravity = 80;
                                    this.V.setLayoutParams(layoutParams);
                                    this.V.animate().alpha(1.0f).setDuration(250L).start();
                                    b = 0;
                                    this.V.a(new nmc(this, sharedInstance, b), false);
                                }
                                this.R.setVisibility(b);
                                jo0 jo0Var = this.R;
                                omc omcVar2 = new omc(this, b);
                                y49[] y49VarArr = (y49[]) jo0Var.d;
                                jo0Var.e = omcVar2;
                                st stVar = (st) jo0Var.c;
                                stVar.setVisibility(b);
                                ((FrameLayout) jo0Var.b).setVisibility(b);
                                AnimatorSet animatorSet = new AnimatorSet();
                                Property property = View.ALPHA;
                                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(stVar, (Property<st, Float>) property, 0.0f, 1.0f);
                                Property property2 = View.SCALE_X;
                                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(stVar, (Property<st, Float>) property2, 0.7f, 1.0f);
                                Property property3 = View.SCALE_Y;
                                ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(stVar, (Property<st, Float>) property3, 0.7f, 1.0f);
                                float f4 = 0.0f;
                                Property property4 = View.TRANSLATION_Y;
                                animatorSet.playTogether(ofFloat, ofFloat2, ofFloat3, ObjectAnimator.ofFloat(stVar, (Property<st, Float>) property4, gl.M(24.0f), 0.0f));
                                animatorSet.setInterpolator(t43.f);
                                animatorSet.setDuration(250L);
                                int i9 = 0;
                                while (i9 < y49VarArr.length) {
                                    AnimatorSet animatorSet2 = new AnimatorSet();
                                    y49VarArr[i9].setAlpha(f4);
                                    float[] fArr = new float[i6];
                                    // fill-array-data instruction
                                    fArr[0] = 0.0f;
                                    fArr[1] = 1.0f;
                                    ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(y49VarArr[i9], (Property<y49, Float>) property, fArr);
                                    float[] fArr2 = new float[i6];
                                    // fill-array-data instruction
                                    fArr2[0] = 0.3f;
                                    fArr2[1] = 1.0f;
                                    ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(y49VarArr[i9], (Property<y49, Float>) property2, fArr2);
                                    AnimatorSet animatorSet3 = animatorSet;
                                    float[] fArr3 = new float[i6];
                                    // fill-array-data instruction
                                    fArr3[0] = 0.3f;
                                    fArr3[1] = 1.0f;
                                    ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat(y49VarArr[i9], (Property<y49, Float>) property3, fArr3);
                                    y49 y49Var = y49VarArr[i9];
                                    Property property5 = property3;
                                    float[] fArr4 = new float[i6];
                                    fArr4[0] = gl.M(30.0f);
                                    fArr4[1] = 0.0f;
                                    ObjectAnimator ofFloat7 = ObjectAnimator.ofFloat(y49Var, (Property<y49, Float>) property4, fArr4);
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
                                    t43 t43Var2 = t43.f;
                                    duration.setInterpolator(t43Var2).setListener(new dg4(this.P)).start();
                                    this.O.animate().scaleX(1.0f).scaleY(1.0f).translationY(0.0f).setInterpolator(t43Var2).setDuration(250L).start();
                                    this.S.animate().alpha(0.0f).scaleY(0.7f).scaleX(0.7f).translationY(-gl.M(120.0f)).setListener(new dg4(this.P)).setDuration(250L).setInterpolator(t43Var2).start();
                                }
                                for (de0 de0Var : this.W) {
                                    de0Var.animate().alpha(0.0f).scaleX(0.0f).scaleY(0.0f).setInterpolator(t43.f).setDuration(250L).start();
                                }
                                this.F.animate().alpha(0.0f).setDuration(70L).setListener(new umc(this, (byte) 5)).start();
                                ViewPropertyAnimator alpha = this.L.animate().alpha(0.0f);
                                t43 t43Var3 = t43.f;
                                km8.t(alpha, t43Var3, 250L);
                                this.L.setVisibility(8);
                                this.G.d(false, true);
                                this.G.c(false);
                                bpc bpcVar = this.G.d;
                                bpcVar.n = true;
                                bpcVar.invalidate();
                                ap5 ap5Var = this.E;
                                ap5Var.setShowWaves(false);
                                AnimatorSet animatorSet4 = ap5Var.c;
                                if (animatorSet4 != null) {
                                    animatorSet4.cancel();
                                }
                                AnimatorSet animatorSet5 = new AnimatorSet();
                                ap5Var.c = animatorSet5;
                                Property property6 = View.ALPHA;
                                float[] fArr5 = new float[i11];
                                fArr5[0] = ap5Var.getAlpha();
                                fArr5[1] = 1.0f;
                                ObjectAnimator ofFloat8 = ObjectAnimator.ofFloat(ap5Var, (Property<ap5, Float>) property6, fArr5);
                                Property property7 = View.TRANSLATION_Y;
                                float[] fArr6 = new float[i11];
                                fArr6[0] = ap5Var.getTranslationY();
                                fArr6[1] = -gl.M(24.0f);
                                ObjectAnimator ofFloat9 = ObjectAnimator.ofFloat(ap5Var, (Property<ap5, Float>) property7, fArr6);
                                Property property8 = View.SCALE_X;
                                float[] fArr7 = new float[3];
                                fArr7[0] = ap5Var.getScaleX();
                                fArr7[1] = 0.9f;
                                fArr7[i11] = 1.0f;
                                ObjectAnimator ofFloat10 = ObjectAnimator.ofFloat(ap5Var, (Property<ap5, Float>) property8, fArr7);
                                Property property9 = View.SCALE_Y;
                                float[] fArr8 = new float[3];
                                fArr8[0] = ap5Var.getScaleY();
                                fArr8[1] = 0.9f;
                                fArr8[i11] = 1.0f;
                                ObjectAnimator ofFloat11 = ObjectAnimator.ofFloat(ap5Var, (Property<ap5, Float>) property9, fArr8);
                                Animator[] animatorArr2 = new Animator[4];
                                animatorArr2[0] = ofFloat8;
                                animatorArr2[1] = ofFloat9;
                                animatorArr2[i11] = ofFloat10;
                                animatorArr2[3] = ofFloat11;
                                animatorSet5.playTogether(animatorArr2);
                                ap5Var.c.setInterpolator(t43Var3);
                                ap5Var.c.setDuration(300L);
                                ap5Var.c.setStartDelay(250L);
                                ap5Var.c.start();
                                u(true);
                                this.n.setVisibility(4);
                                this.a0.setAlpha(0.0f);
                                this.a0.setVisibility(8);
                                this.Z.setAlpha(0.0f);
                                this.Z.setVisibility(8);
                                ymc ymcVar = this.o0;
                                if (ymcVar != null) {
                                    ymcVar.a(false, false);
                                }
                                this.M0.animate().alpha(0.0f).setDuration(250L).start();
                                break;
                            }
                            break;
                        case 12:
                            if (this.q0 != 12) {
                                this.G.b(sc6.M0(2131743053, null), true, z14);
                                break;
                            }
                            break;
                        case 13:
                            this.G.b(sc6.M0(2131742862, null), true, z14);
                            break;
                        case 14:
                            this.G.b(sc6.M0(2131742890, null), true, z14);
                            break;
                        case 15:
                            this.f0.setRetryMod(false);
                            if (sharedState != null) {
                                if (sharedState.isConference()) {
                                    this.G.b(sc6.M0(2131742942, null), false, z14);
                                    this.f0.setTranslationY(0.0f);
                                } else if (sharedState.isCallingVideo()) {
                                    this.G.b(sc6.M0(2131742941, null), false, z14);
                                    this.f0.setTranslationY(-gl.M(60.0f));
                                }
                                z = false;
                                z2 = false;
                                break;
                            }
                            this.G.b(sc6.M0(2131742944, null), false, z14);
                            this.f0.setTranslationY(0.0f);
                            z = false;
                            z2 = false;
                        case 16:
                            if (this.q0 != 16) {
                                this.G.b(sc6.M0(2131742889, null), true, z14);
                                break;
                            }
                            break;
                        case 17:
                            this.G.b(sc6.M0(2131743136, null), false, z14);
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
                    boolean z16 = this.m0 || this.n0;
                    if (sharedInstance != null) {
                        this.m0 = sharedInstance.getRemoteVideoState() == 2;
                        if (sharedInstance.getVideoState(false) != 2) {
                            z11 = true;
                            if (sharedInstance.getVideoState(false) != 1) {
                                z12 = false;
                                this.n0 = z12;
                                if (z12 && !this.U0) {
                                    this.U0 = z11;
                                }
                            }
                        } else {
                            z11 = true;
                        }
                        z12 = z11;
                        this.n0 = z12;
                        if (z12) {
                            this.U0 = z11;
                        }
                    }
                    if (z14) {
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
                        apc apcVar2 = this.d0;
                        if (z14) {
                            apcVar2.animate().alpha(f3).setDuration(250L).start();
                        } else {
                            apcVar2.animate().cancel();
                            this.d0.setAlpha(f3);
                        }
                        if (!this.d0.d.c.P && !this.I0) {
                            i = 0;
                            this.m0 = false;
                            if (!this.n0 || this.m0) {
                                this.w.setVisibility(4);
                            } else {
                                this.w.setVisibility(i);
                                apc apcVar3 = this.d0;
                                if (z14) {
                                    apcVar3.animate().alpha(0.0f).setDuration(250L).start();
                                } else {
                                    apcVar3.animate().cancel();
                                    this.d0.setAlpha(0.0f);
                                }
                            }
                            z3 = this.n0;
                            if (z3 || !this.m0) {
                                this.H0 = false;
                            }
                            z4 = (z3 || !this.H0 || gl.G1(this.b)) ? false : true;
                            o(z14, z16);
                            M = this.E.getTag() != null ? 0 : gl.M(135.0f) + gl.M(12.0f);
                            if (z14) {
                                this.f0.setVisibility(z13 ? 0 : 8);
                            } else {
                                if (z13 && this.f0.getTag() == null) {
                                    this.f0.animate().setListener(null).cancel();
                                    if (this.f0.getVisibility() == 8) {
                                        this.f0.setVisibility(0);
                                        this.f0.setAlpha(0.0f);
                                    }
                                    this.f0.animate().alpha(1.0f);
                                }
                                if (!z13 && this.f0.getTag() != null) {
                                    this.f0.animate().setListener(null).cancel();
                                    this.f0.animate().setListener(new umc(this, (byte) 9)).alpha(0.0f);
                                }
                            }
                            this.f0.setEnabled(z13);
                            this.f0.setTag(!z13 ? 1 : null);
                            this.u0.setLockOnScreen(this.J0);
                            z5 = this.p0 != 3 && (this.n0 || this.m0);
                            this.z0 = z5;
                            if (!z5 && !this.x0) {
                                r(true);
                            }
                            if (this.x0 && this.z0 && !this.R0 && sharedInstance != null) {
                                gl.e3(this.S0, 3000L);
                                this.R0 = true;
                            }
                            int i12 = this.p0;
                            boolean z17 = i12 == 11 && this.x0;
                            boolean z18 = (!z13 || i12 == 16 || i12 == 11 || i12 == 12 || i12 == 14 || i12 == 6 || !this.x0 || sharedInstance == null || (phoneCall2 = sharedInstance.privateCall) == null || !phoneCall2.conference_supported) ? false : true;
                            ImageView imageView = this.I;
                            if (z14) {
                                imageView.setVisibility(z17 ? 0 : 8);
                                this.I.setAlpha(z17 ? 1.0f : 0.0f);
                                this.J.setVisibility(z18 ? 0 : 8);
                                this.J.setAlpha(z18 ? 1.0f : 0.0f);
                                this.M0.setTranslationY((-gl.M(16.0f)) - (this.x0 ? gl.M(80.0f) : 0));
                            } else {
                                if (z17) {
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
                                if (z18) {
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
                                this.M0.animate().translationY((-gl.M(16.0f)) - (this.x0 ? gl.M(80.0f) : 0)).setDuration(150L).setInterpolator(t43.f).start();
                            }
                            i2 = this.p0;
                            if (i2 != 10 && i2 != 11) {
                                u(z14);
                            }
                            if (z2) {
                                this.G.e(z14);
                            }
                            this.G.d(z, z14);
                            if (this.E.getVisibility() == 0 && this.C0) {
                                M += gl.M(24.0f);
                                layout = this.U.getLayout();
                                if (layout != null && (lineCount = layout.getLineCount()) > 2) {
                                    M = dp1.h(lineCount, 2, gl.M(20.0f), M);
                                }
                            }
                            if (this.p0 == 11 && !this.n0 && !this.m0) {
                                M -= gl.M(24.0f);
                            }
                            if (!this.n0 || this.m0) {
                                M -= gl.M(60.0f);
                            }
                            if (z14) {
                                z6 = z16;
                                this.Y.setTranslationY(M);
                            } else {
                                if (this.C0 && (this.n0 || this.m0)) {
                                    ViewPropertyAnimator duration2 = this.Y.animate().setStartDelay(0L).alpha(0.0f).setDuration(150L);
                                    t43 t43Var4 = t43.f;
                                    duration2.setInterpolator(t43Var4).start();
                                    t43Var = t43Var4;
                                    z6 = z16;
                                } else {
                                    z6 = z16;
                                    ViewPropertyAnimator duration3 = this.Y.animate().setStartDelay(250L).alpha(1.0f).setDuration(150L);
                                    t43Var = t43.f;
                                    duration3.setInterpolator(t43Var).start();
                                }
                                if (M != this.v0) {
                                    this.Y.animate().setStartDelay(this.p0 == 11 ? 250L : 0L).translationY(M).setDuration(200L).setInterpolator(t43Var).start();
                                }
                            }
                            this.v0 = M;
                            boolean z19 = sharedInstance == null && sharedInstance.isScreencast();
                            int i13 = this.p0;
                            this.D0 = i13 == 11 && i13 != 17 && ((this.n0 && !z19) || this.m0);
                            if (sharedInstance != null) {
                                if (this.n0) {
                                    sharedInstance.sharedUIParams.tapToVideoTooltipWasShowed = true;
                                }
                                this.e0.setIsScreencast(sharedInstance.isScreencast());
                                this.e0.d.setMirror(sharedInstance.isFrontFaceCamera());
                                VideoSink videoSink2 = (!this.n0 || sharedInstance.isScreencast()) ? null : this.e0.d;
                                if (!this.l1 || (apcVar = this.k1) == null) {
                                    if (z4) {
                                        videoSink = this.c0;
                                        sharedInstance.setSinks(videoSink2, videoSink);
                                        if (z14) {
                                            rnc rncVar = this.M0;
                                            rncVar.f = false;
                                            if (!rncVar.e && rncVar.getParent() != null) {
                                                TransitionManager.beginDelayedTransition(rncVar, rncVar.d);
                                            }
                                        }
                                        isMicMute = sharedInstance.isMicMute();
                                        rnc rncVar2 = this.M0;
                                        if (isMicMute) {
                                            rncVar2.c("self-muted");
                                        } else {
                                            rncVar2.a(R.drawable.calls_mute_mini, sc6.M0(2131742930, null), "self-muted");
                                        }
                                        if ((!this.n0 || this.m0) && (((i3 = this.p0) == 3 || i3 == 5) && sharedInstance.getCallDuration() > 500)) {
                                            remoteAudioState = sharedInstance.getRemoteAudioState();
                                            rnc rncVar3 = this.M0;
                                            if (remoteAudioState != 0) {
                                                i4 = 1;
                                                rncVar3.a(R.drawable.calls_mute_mini, sc6.a0("VoipUserMicrophoneIsOff", null, 2131742871, rncVar3.b(cec.k(user, true))), "muted");
                                            } else {
                                                i4 = 1;
                                                rncVar3.c("muted");
                                            }
                                            remoteVideoState = sharedInstance.getRemoteVideoState();
                                            rnc rncVar4 = this.M0;
                                            if (remoteVideoState != 0) {
                                                Object[] objArr = new Object[i4];
                                                objArr[0] = rncVar4.b(cec.k(user, i4));
                                                rncVar4.a(R.drawable.calls_camera_mini, sc6.a0("VoipUserCameraIsOff", null, 2131742872, objArr), MediaStreamTrack.VIDEO_TRACK_KIND);
                                            } else {
                                                rncVar4.c(MediaStreamTrack.VIDEO_TRACK_KIND);
                                            }
                                        } else {
                                            int remoteAudioState2 = sharedInstance.getRemoteAudioState();
                                            rnc rncVar5 = this.M0;
                                            if (remoteAudioState2 == 0) {
                                                rncVar5.a(R.drawable.calls_mute_mini, sc6.a0("VoipUserMicrophoneIsOff", null, 2131742871, rncVar5.b(cec.k(user, true))), "muted");
                                            } else {
                                                rncVar5.c("muted");
                                            }
                                            this.M0.c(MediaStreamTrack.VIDEO_TRACK_KIND);
                                        }
                                        if (this.M0.getChildCount() == 0 && this.m0 && (phoneCall = sharedInstance.privateCall) != null && !phoneCall.video) {
                                            sharedUIParams = sharedInstance.sharedUIParams;
                                            if (!sharedUIParams.tapToVideoTooltipWasShowed) {
                                                sharedUIParams.tapToVideoTooltipWasShowed = true;
                                                this.N0.setTranslationY(-((this.s.getMeasuredHeight() - this.j0.getY()) + gl.M(6.0f)));
                                                this.N0.p(0.0f, this.f.getX() + this.j0.getX() + gl.M(14.0f));
                                                this.N0.w();
                                                z10 = true;
                                                if (z14) {
                                                    rnc rncVar6 = this.M0;
                                                    if (rncVar6.f) {
                                                        rncVar6.e = z10;
                                                        gl.e3(new l1c(rncVar6, (byte) 28), 700L);
                                                    }
                                                    rncVar6.f = false;
                                                }
                                            }
                                        }
                                        if (this.M0.getChildCount() != 0) {
                                            z10 = true;
                                            this.N0.f(true);
                                            if (z14) {
                                            }
                                        }
                                        z10 = true;
                                        if (z14) {
                                        }
                                    } else {
                                        apcVar = this.d0;
                                    }
                                }
                                videoSink = apcVar.d;
                                sharedInstance.setSinks(videoSink2, videoSink);
                                if (z14) {
                                }
                                isMicMute = sharedInstance.isMicMute();
                                rnc rncVar22 = this.M0;
                                if (isMicMute) {
                                }
                                if (this.n0) {
                                }
                                remoteAudioState = sharedInstance.getRemoteAudioState();
                                rnc rncVar32 = this.M0;
                                if (remoteAudioState != 0) {
                                }
                                remoteVideoState = sharedInstance.getRemoteVideoState();
                                rnc rncVar42 = this.M0;
                                if (remoteVideoState != 0) {
                                }
                                if (this.M0.getChildCount() == 0) {
                                    sharedUIParams = sharedInstance.sharedUIParams;
                                    if (!sharedUIParams.tapToVideoTooltipWasShowed) {
                                    }
                                }
                                if (this.M0.getChildCount() != 0) {
                                }
                                z10 = true;
                                if (z14) {
                                }
                            }
                            childsHight = this.M0.getChildsHight();
                            mmcVar = this.a0;
                            if (mmcVar.getParent() == null && z14) {
                                mmcVar.U = childsHight;
                            } else {
                                mmcVar.U = childsHight;
                            }
                            mmcVar2 = this.Z;
                            if (mmcVar2.getParent() == null && z14) {
                                mmcVar2.U = childsHight;
                            } else {
                                mmcVar2.U = childsHight;
                            }
                            this.Z.setUiVisible(this.x0);
                            this.a0.setUiVisible(this.x0);
                            if (this.n0) {
                                z7 = true;
                                q(0, z14);
                            } else if (!this.m0 || this.H0) {
                                z7 = true;
                                q(1, z14);
                            } else {
                                q(2, z14);
                                z7 = true;
                            }
                            mmc mmcVar3 = this.a0;
                            if (z4) {
                                if (mmcVar3.getTag() != null) {
                                    this.a0.setIsActive(false);
                                    this.a0.animate().alpha(0.0f).scaleX(0.5f).scaleY(0.5f).setListener(new umc(this, (byte) 6)).setDuration(150L).setInterpolator(t43.f).start();
                                    this.a0.setTag(null);
                                }
                            } else if (mmcVar3.getTag() == null) {
                                this.a0.setIsActive(z7);
                                if (this.a0.getVisibility() != 0) {
                                    this.a0.setVisibility(0);
                                    this.a0.setAlpha(0.0f);
                                    this.a0.setScaleX(0.5f);
                                    this.a0.setScaleY(0.5f);
                                }
                                this.a0.animate().setListener(null).cancel();
                                mmc mmcVar4 = this.a0;
                                mmcVar4.d0 = true;
                                mmcVar4.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).setInterpolator(t43.f).setStartDelay(150L).withEndAction(new pmc(this, (byte) 3)).start();
                                this.a0.setTag(1);
                            }
                            this.Z.a();
                            this.a0.a();
                            w();
                            if (this.p0 == 3) {
                                mpc mpcVar = this.x;
                                if (mpcVar.L && !mpcVar.E) {
                                    mpcVar.E = true;
                                    int M3 = gl.M(12.0f);
                                    mpcVar.G = M3;
                                    ValueAnimator ofInt = ValueAnimator.ofInt(0, M3);
                                    mpcVar.c = ofInt;
                                    ofInt.addUpdateListener(new lpc(mpcVar, (byte) 0));
                                    mpcVar.c.setInterpolator(t43.g);
                                    mpcVar.c.setDuration(200L);
                                    mpcVar.c.start();
                                }
                                this.E.a();
                                int i14 = this.w.W;
                                if (i14 != 2 && i14 != 3) {
                                    int[] iArr2 = new int[2];
                                    this.E.getLocationOnScreen(iArr2);
                                    z8 = true;
                                    this.w.b(gl.M(106.0f) + iArr2[0], gl.M(106.0f) + iArr2[1], this.q0 != -1);
                                    z9 = (!this.n0 || this.m0) ? z8 : false;
                                    this.y.setState(z9);
                                    this.x.setState(z9);
                                    this.r.e(z9);
                                    if (this.m0 && !z6 && this.g0) {
                                        this.g0 = false;
                                        if (sharedInstance != null) {
                                            sharedInstance.playStartRecordSound();
                                        }
                                    }
                                    View view = this.i0;
                                    if (z9) {
                                        if (view.getVisibility() != 0) {
                                            this.i0.setVisibility(0);
                                            this.h0.setVisibility(0);
                                        }
                                    } else if (view.getVisibility() != 4) {
                                        this.i0.setVisibility(4);
                                        this.h0.setVisibility(4);
                                    }
                                    pmc pmcVar = this.T0;
                                    gl.r(pmcVar);
                                    if (this.p0 == 3) {
                                        gl.e3(pmcVar, 10000L);
                                        return;
                                    }
                                    return;
                                }
                            }
                            z8 = true;
                            if (this.n0) {
                            }
                            this.y.setState(z9);
                            this.x.setState(z9);
                            this.r.e(z9);
                            if (this.m0) {
                                this.g0 = false;
                                if (sharedInstance != null) {
                                }
                            }
                            View view2 = this.i0;
                            if (z9) {
                            }
                            pmc pmcVar2 = this.T0;
                            gl.r(pmcVar2);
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
                    o(z14, z16);
                    if (this.E.getTag() != null) {
                    }
                    if (z14) {
                    }
                    this.f0.setEnabled(z13);
                    this.f0.setTag(!z13 ? 1 : null);
                    this.u0.setLockOnScreen(this.J0);
                    if (this.p0 != 3) {
                    }
                    this.z0 = z5;
                    if (!z5) {
                        r(true);
                    }
                    if (this.x0) {
                        gl.e3(this.S0, 3000L);
                        this.R0 = true;
                    }
                    int i122 = this.p0;
                    if (i122 == 11) {
                    }
                    if (!z13) {
                    }
                    ImageView imageView3 = this.I;
                    if (z14) {
                    }
                    i2 = this.p0;
                    if (i2 != 10) {
                        u(z14);
                    }
                    if (z2) {
                    }
                    this.G.d(z, z14);
                    if (this.E.getVisibility() == 0) {
                        M += gl.M(24.0f);
                        layout = this.U.getLayout();
                        if (layout != null) {
                            M = dp1.h(lineCount, 2, gl.M(20.0f), M);
                        }
                    }
                    if (this.p0 == 11) {
                        M -= gl.M(24.0f);
                    }
                    if (!this.n0) {
                    }
                    M -= gl.M(60.0f);
                    if (z14) {
                    }
                    this.v0 = M;
                    if (sharedInstance == null) {
                    }
                    int i132 = this.p0;
                    this.D0 = i132 == 11 && i132 != 17 && ((this.n0 && !z19) || this.m0);
                    if (sharedInstance != null) {
                    }
                    childsHight = this.M0.getChildsHight();
                    mmcVar = this.a0;
                    if (mmcVar.getParent() == null) {
                    }
                    mmcVar.U = childsHight;
                    mmcVar2 = this.Z;
                    if (mmcVar2.getParent() == null) {
                    }
                    mmcVar2.U = childsHight;
                    this.Z.setUiVisible(this.x0);
                    this.a0.setUiVisible(this.x0);
                    if (this.n0) {
                    }
                    mmc mmcVar32 = this.a0;
                    if (z4) {
                    }
                    this.Z.a();
                    this.a0.a();
                    w();
                    if (this.p0 == 3) {
                    }
                    z8 = true;
                    if (this.n0) {
                    }
                    this.y.setState(z9);
                    this.x.setState(z9);
                    this.r.e(z9);
                    if (this.m0) {
                    }
                    View view22 = this.i0;
                    if (z9) {
                    }
                    pmc pmcVar22 = this.T0;
                    gl.r(pmcVar22);
                    if (this.p0 == 3) {
                    }
                }
            }
            v(z14);
            if (this.p0 == 5) {
                z = this.s0;
                if (!z && this.q0 != 5) {
                    this.G.b(sc6.M0(2131743063, null), true, z14);
                }
                z13 = false;
                z2 = false;
                if (this.o0 == null) {
                }
            } else {
                z2 = true;
                this.s0 = true;
                z = false;
                z13 = false;
                if (this.o0 == null) {
                }
            }
        }
        z = false;
        z13 = false;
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

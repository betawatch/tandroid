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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class noc implements VoIPService.StateListener, hq7 {
    public static noc m1;
    public AnimatorSet A0;
    public boolean B0;
    public boolean C0;
    public boolean D0;
    public eq5 E;
    public boolean E0;
    public TextView F;
    public float F0;
    public hqc G;
    public boolean G0;
    public moc H;
    public boolean H0;
    public ImageView I;
    public boolean I0;
    public ImageView J;
    public boolean J0;
    public int K;
    public long K0;
    public e41 L;
    public int M;
    public bpc M0;
    public qfc N;
    public arc N0;
    public lsb O;
    public arc O0;
    public FrameLayout P;
    public ValueAnimator P0;
    public t8 Q;
    public jo0 R;
    public boolean R0;
    public f7 S;
    public TextView T;
    public fx0 U;
    public boolean U0;
    public d44 V;
    public float V0;
    public float W0;
    public float X0;
    public joc Y;
    public float Y0;
    public vnc Z;
    public float Z0;
    public final int a;
    public vnc a0;
    public boolean a1;
    public Activity b;
    public boolean b0;
    public float b1;
    public final TLRPC.User c;
    public zqb c0;
    public float c1;
    public final TLRPC.User d;
    public kqc d0;
    public int d1;
    public hrc e;
    public kqc e0;
    public int e1;
    public hrc f;
    public o4 f0;
    public boolean g0;
    public boolean g1;
    public hrc h;
    public View h0;
    public boolean h1;
    public View i0;
    public ValueAnimator i1;
    public knc j0;
    public boolean j1;
    public kqc k1;
    public boolean l1;
    public boolean m0;
    public koc n;
    public boolean n0;
    public hoc o0;
    public int p0;
    public int q0;
    public WindowInsets r0;
    public ioc s;
    public boolean s0;
    public float t0;
    public goc u0;
    public int v0;
    public zqc w;
    public AccessibilityManager w0;
    public wqc x;
    public brc y;
    public boolean z0;
    public final jnc r = new jnc();
    public final de0[] W = new de0[4];
    public final Drawable[] X = new Drawable[4];
    public final Paint k0 = new Paint();
    public final Paint l0 = new Paint();
    public boolean x0 = true;
    public float y0 = 1.0f;
    public final pn L0 = new pn((int[]) null);
    public final o3c Q0 = new o3c(this, 8);
    public final ync S0 = new ync(this, 12);
    public final ync T0 = new ync(this, 13);
    public float f1 = 1.0f;

    public noc(int i) {
        this.a = i;
        this.c = ef7.s1(i).X1(Long.valueOf(wec.h(i).e()));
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
        lq7.e().b(this, lq7.R4);
        lq7.f(i).b(this, lq7.P4);
        lq7.e().b(this, lq7.l4);
        lq7.e().b(this, lq7.D2);
        lq7.e().b(this, lq7.J5);
    }

    public static void h(int[] iArr, int i) {
        noc nocVar = m1;
        if (nocVar != null) {
            if (i == 101) {
                if (VoIPService.getSharedState() == null) {
                    nocVar.u0.b();
                    return;
                }
                if (iArr.length > 0 && iArr[0] == 0) {
                    nocVar.i(new jwa((byte) 10));
                } else if (!nocVar.b.shouldShowRequestPermissionRationale("android.permission.RECORD_AUDIO")) {
                    if (VoIPService.getSharedState() != null) {
                        VoIPService.getSharedState().declineIncomingCall();
                    }
                    yoc.h(nocVar.b, new ync(nocVar, (byte) 4), i);
                    return;
                }
            }
            if (i == 102) {
                if (VoIPService.getSharedState() == null) {
                    nocVar.u0.b();
                } else {
                    if (iArr.length <= 0 || iArr[0] != 0) {
                        return;
                    }
                    nocVar.t();
                }
            }
        }
    }

    public static void n(Activity activity, int i) {
        int size;
        noc nocVar = m1;
        if (nocVar != null && nocVar.u0.getParent() == null) {
            noc nocVar2 = m1;
            if (nocVar2 != null) {
                nocVar2.d0.d.e();
                m1.e0.d.e();
                m1.c0.e();
                goc gocVar = m1.u0;
                if (gocVar != null) {
                    gocVar.d();
                }
                m1.b();
            }
            m1 = null;
        }
        if (m1 != null || activity.isFinishing()) {
            return;
        }
        boolean z = fpc.d() != null;
        if (VoIPService.getSharedState() == null || VoIPService.getSharedState().getUser() == null) {
            return;
        }
        noc nocVar3 = new noc(i);
        nocVar3.b = activity;
        m1 = nocVar3;
        goc gocVar2 = new goc(activity, !z, nocVar3);
        m1.J0 = ((KeyguardManager) activity.getSystemService("keyguard")).inKeyguardRestrictedInputMode();
        ((PowerManager) activity.getSystemService("power")).isInteractive();
        m1.getClass();
        gocVar2.setLockOnScreen(m1.J0);
        nocVar3.u0 = gocVar2;
        xnc xncVar = new xnc(nocVar3, (byte) 3);
        WeakHashMap weakHashMap = hlc.a;
        zkc.i(gocVar2, xncVar);
        ((WindowManager) activity.getSystemService("window")).addView(gocVar2, tqc.a());
        nocVar3.t0 = ViewConfiguration.get(activity).getScaledTouchSlop();
        nocVar3.w0 = (AccessibilityManager) activity.getSystemService(AccessibilityManager.class);
        ioc iocVar = new ioc(nocVar3, activity);
        iocVar.setClipToPadding(false);
        iocVar.setClipChildren(false);
        iocVar.setBackgroundColor(-16777216);
        nocVar3.x();
        nocVar3.s = iocVar;
        VoIPServiceState sharedState = VoIPService.getSharedState();
        boolean z2 = sharedState != null && sharedState.isConference();
        jnc jncVar = nocVar3.r;
        nocVar3.w = new zqc(activity, z2, jncVar);
        kqc kqcVar = new kqc(activity, false, true, false, false);
        nocVar3.d0 = kqcVar;
        RendererCommon.ScalingType scalingType = RendererCommon.ScalingType.SCALE_ASPECT_FIT;
        kqcVar.d.setScalingType(scalingType);
        nocVar3.d0.d.setEnableHardwareScaler(true);
        nocVar3.d0.d.setRotateTextureWithScreen(true);
        nocVar3.d0.b0 = (byte) 1;
        iocVar.addView(nocVar3.w, rwe.c(-1.0f, -1));
        TLRPC.User user = nocVar3.d;
        wqc wqcVar = new wqc(activity, user, jncVar);
        nocVar3.x = wqcVar;
        iocVar.addView(wqcVar, rwe.c(-1.0f, -1));
        brc brcVar = new brc(activity);
        byte b = 2;
        if (oa6.e(512)) {
            int i2 = xrb.a;
            Calendar calendar = Calendar.getInstance();
            calendar.setTimeInMillis(System.currentTimeMillis());
            int i3 = calendar.get(2);
            int i4 = calendar.get(5);
            calendar.get(12);
            calendar.get(11);
            if ((i3 == 11 && i4 >= 24 && i4 <= 31) || (i3 == 0 && i4 == 1)) {
                brcVar.a = new rra(0);
            }
        }
        nocVar3.y = brcVar;
        iocVar.addView(brcVar, rwe.c(220.0f, -1));
        iocVar.addView(nocVar3.d0);
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        new yd0(orientation, new int[]{-14994098, -14328963}).f(al6.A(1), new wtb(nocVar3, (byte) 1), 0L);
        vnc vncVar = new vnc(activity);
        nocVar3.Z = vncVar;
        vncVar.setDelegate(new xnc(nocVar3, b));
        nocVar3.Z.d(1.0f, 1.0f);
        nocVar3.b0 = true;
        kqc kqcVar2 = new kqc(activity, true, false);
        nocVar3.e0 = kqcVar2;
        kqcVar2.d.setIsCamera(true);
        nocVar3.e0.d.setUseCameraRotation(true);
        nocVar3.Z.setOnTapListener(new znc(nocVar3, (byte) 1));
        nocVar3.e0.d.setMirror(true);
        nocVar3.Z.addView(nocVar3.e0);
        vnc vncVar2 = new vnc(activity);
        nocVar3.a0 = vncVar2;
        vncVar2.T = true;
        vncVar2.c(true, false);
        zqb zqbVar = new zqb(activity);
        nocVar3.c0 = zqbVar;
        zqbVar.setEnableHardwareScaler(true);
        nocVar3.c0.setIsCamera(false);
        nocVar3.c0.setFpsReduction(30.0f);
        nocVar3.c0.setScalingType(scalingType);
        nocVar3.a0.addView(nocVar3.c0, rwe.e(-1, -2, 17));
        nocVar3.a0.setOnTapListener(new znc(nocVar3, b));
        nocVar3.a0.setVisibility(8);
        iocVar.addView(nocVar3.Z, rwe.c(-2.0f, -2));
        iocVar.addView(nocVar3.a0);
        View view = new View(activity);
        nocVar3.h0 = view;
        view.setBackground(new GradientDrawable(orientation, new int[]{0, fn2.o(-16777216, lq7.K1)}));
        iocVar.addView(nocVar3.h0, rwe.e(-1, lq7.p2, 80));
        View view2 = new View(activity);
        nocVar3.i0 = view2;
        view2.setBackground(new GradientDrawable(orientation, new int[]{fn2.o(-16777216, lq7.m1), 0}));
        iocVar.addView(nocVar3.i0, rwe.e(-1, lq7.p2, 48));
        lsb lsbVar = new lsb((byte) 23, activity, nocVar3);
        nocVar3.O = lsbVar;
        lsbVar.setOrientation(0);
        nocVar3.O.setPadding(0, 0, 0, hl.M(30.0f));
        nocVar3.O.setClipToPadding(false);
        nocVar3.O.setContentDescription(xd6.M0(2131742946, null));
        nocVar3.O.setOnClickListener(new znc(nocVar3, (byte) 3));
        nocVar3.Q = new t8(activity, jncVar);
        FrameLayout frameLayout = new FrameLayout(activity);
        nocVar3.P = frameLayout;
        frameLayout.addView(nocVar3.Q, rwe.d(-2, -2.0f, 3, 0.0f, 16.0f, 0.0f, 0.0f));
        nocVar3.P.setVisibility(8);
        nocVar3.P.setOnClickListener(new znc(nocVar3, (byte) 4));
        f7 f7Var = new f7(activity, jncVar);
        nocVar3.S = f7Var;
        f7Var.setOrientation(1);
        TextView textView = new TextView(activity);
        nocVar3.T = textView;
        textView.setText(xd6.M0(2131743135, null));
        nocVar3.T.setTextSize(1, 15.0f);
        nocVar3.T.setTypeface(hl.o());
        nocVar3.T.setTextColor(-1);
        nocVar3.T.setGravity(17);
        fx0 fx0Var = new fx0((byte) 8, activity, nocVar3);
        nocVar3.U = fx0Var;
        fx0Var.setTextSize(1, 15.0f);
        nocVar3.U.setTextColor(-1);
        nocVar3.U.setGravity(17);
        nocVar3.U.setText(xd6.a0("CallEmojiKeyTooltip", null, 2131752600, TextUtils.ellipsize(jfc.k(user, true), nocVar3.U.getPaint(), hl.M(300.0f), TextUtils.TruncateAt.END)));
        nocVar3.S.setVisibility(8);
        nocVar3.S.addView(nocVar3.T);
        nocVar3.S.addView(nocVar3.U, rwe.k(0.0f, 8.0f, 0.0f, 0.0f, -2, -2));
        nocVar3.S.setPadding(hl.M(18.0f), hl.M(80.0f), hl.M(18.0f), hl.M(18.0f));
        int i5 = 0;
        while (i5 < 4) {
            de0 de0Var = new de0(activity);
            de0[] de0VarArr = nocVar3.W;
            de0VarArr[i5] = de0Var;
            de0VarArr[i5].getImageReceiver().S0 = true;
            nocVar3.O.addView(de0VarArr[i5], rwe.k(i5 == 0 ? 0.0f : 6.0f, 0.0f, 0.0f, 0.0f, 25, 25));
            i5++;
        }
        joc jocVar = new joc(nocVar3, activity);
        nocVar3.Y = jocVar;
        jocVar.setOrientation(1);
        nocVar3.Y.setFocusable(true);
        nocVar3.Y.setFocusableInTouchMode(true);
        nocVar3.E = new eq5(activity);
        rb0 rb0Var = new rb0((trb) null);
        rb0Var.q(user);
        eq5 eq5Var = nocVar3.E;
        int i6 = nocVar3.a;
        eq5Var.b.n(mp5.m(i6, 0, user), null, rb0Var, user);
        nocVar3.E.setRoundRadius(hl.M(135.0f) / 2);
        TextView textView2 = new TextView(activity);
        nocVar3.F = textView2;
        textView2.setTextSize(1, 28.0f);
        nocVar3.F.setText(bw3.m(wv2.m(0, user.first_name, user.last_name), nocVar3.F.getPaint().getFontMetricsInt(), false, null, 0));
        nocVar3.F.setMaxLines(2);
        nocVar3.F.setEllipsize(TextUtils.TruncateAt.END);
        nocVar3.F.setTextColor(-1);
        nocVar3.F.setGravity(1);
        nocVar3.F.setImportantForAccessibility(2);
        nocVar3.Y.addView(nocVar3.F, rwe.t(-2, -2, 1, 8, 0, 8, 6));
        hqc hqcVar = new hqc(activity);
        hqcVar.a = new TextView[2];
        int i7 = 0;
        for (int i8 = 2; i7 < i8; i8 = 2) {
            hqcVar.a[i7] = new TextView(activity);
            hqcVar.a[i7].setTextSize(1, 15.0f);
            hqcVar.a[i7].setTextColor(-1);
            hqcVar.a[i7].setGravity(1);
            hqcVar.addView(hqcVar.a[i7]);
            i7++;
        }
        FrameLayout frameLayout2 = new FrameLayout(activity);
        hqcVar.c = frameLayout2;
        rr8 rr8Var = new rr8(hqcVar, activity, jncVar);
        rr8Var.setTextSize(1, 15.0f);
        rr8Var.setTextColor(-1);
        rr8Var.setGravity(1);
        rr8Var.setPadding(hl.M(12.0f), hl.M(2.0f), hl.M(12.0f), hl.M(2.0f));
        rr8Var.setText(xd6.M0(2131742861, null));
        frameLayout2.addView(rr8Var, rwe.d(-2, -2.0f, 1, 0.0f, 0.0f, 0.0f, 0.0f));
        frameLayout2.setVisibility(8);
        hqcVar.addView(frameLayout2, rwe.d(-1, -2.0f, 0, 0.0f, 44.0f, 0.0f, 0.0f));
        TextView textView3 = new TextView(activity);
        hqcVar.b = textView3;
        textView3.setTextSize(1, 15.0f);
        textView3.setTextColor(-1);
        textView3.setGravity(1);
        hqcVar.addView(textView3, rwe.d(-1, -2.0f, 0, 0.0f, 22.0f, 0.0f, 0.0f));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(xd6.M0(2131742897, null));
        SpannableString spannableString = new SpannableString(".");
        spannableString.setSpan(new snc(new View[]{textView3}), 0, 1, 33);
        spannableStringBuilder.append((CharSequence) spannableString);
        textView3.setText(spannableStringBuilder);
        textView3.setVisibility(8);
        lqc lqcVar = new lqc(activity);
        hqcVar.d = lqcVar;
        hqcVar.addView(lqcVar, rwe.c(-2.0f, -1));
        nocVar3.G = hqcVar;
        WeakHashMap weakHashMap2 = hlc.a;
        hqcVar.setImportantForAccessibility(4);
        nocVar3.Y.addView(nocVar3.G, rwe.t(-2, -2, 1, 0, 0, 0, 6));
        if (sharedState != null && sharedState.getUser() != null && sharedState.isConference() && sharedState.getGroupCall() != null) {
            moc mocVar = new moc(activity);
            nocVar3.H = mocVar;
            long j = sharedState.getUser().id;
            ArrayList<TLRPC.GroupCallParticipant> groupParticipants = sharedState.getGroupParticipants();
            int i9 = sharedState.getGroupCall().participants_count;
            if (groupParticipants != null) {
                size = groupParticipants.size();
            } else if (i9 <= 0) {
                mocVar.setVisibility(8);
                nocVar3.Y.addView(nocVar3.H, rwe.k(0.0f, 22.0f, 0.0f, 0.0f, -1, 30));
            } else {
                size = 0;
            }
            int max = Math.max(i9, size);
            int min = Math.min(3, groupParticipants == null ? 0 : groupParticipants.size());
            ic0 ic0Var = mocVar.b;
            ic0Var.i(min);
            int i10 = 0;
            while (i10 < min) {
                ic0Var.j(i10, i6, ef7.s1(i6).b2(ig3.n(groupParticipants.get(i10).peer)));
                i10++;
                j = j;
            }
            long j2 = j;
            ic0Var.a(false, true);
            if (max == 1 && (groupParticipants == null || groupParticipants.size() == 0 || (groupParticipants.size() == 1 && ig3.n(groupParticipants.get(0).peer) == j2))) {
                mocVar.setVisibility(8);
            } else {
                mocVar.c = new mob(xd6.H(',', "Participants", max), 14.0f, hl.o());
                mocVar.setVisibility(0);
                mocVar.invalidate();
            }
            nocVar3.Y.addView(nocVar3.H, rwe.k(0.0f, 22.0f, 0.0f, 0.0f, -1, 30));
        }
        nocVar3.Y.setClipChildren(false);
        nocVar3.Y.setClipToPadding(false);
        nocVar3.Y.setPadding(0, 0, 0, hl.M(15.0f));
        nocVar3.V = new d44(activity);
        nocVar3.R = new jo0(activity, jncVar);
        nocVar3.V.setAlpha(0.0f);
        nocVar3.R.setVisibility(8);
        iocVar.addView(nocVar3.E, rwe.d(lq7.h3, 204.0f, 1, 0.0f, 93.0f, 0.0f, 0.0f));
        iocVar.addView(nocVar3.Y, rwe.d(-1, -2.0f, 0, 0.0f, 135.0f, 0.0f, 0.0f));
        iocVar.addView(nocVar3.P, rwe.d(-2, -2.0f, 1, 0.0f, 0.0f, 0.0f, 0.0f));
        iocVar.addView(nocVar3.S, rwe.d(lq7.a5, -2.0f, 49, 0.0f, 118.0f, 0.0f, 0.0f));
        iocVar.addView(nocVar3.O, rwe.d(-2, -2.0f, 1, 0.0f, 0.0f, 0.0f, 0.0f));
        iocVar.addView(nocVar3.V, rwe.d(-1, 52.0f, 5, 0.0f, 0.0f, 0.0f, 0.0f));
        iocVar.addView(nocVar3.R, rwe.d(-1, -2.0f, 3, 0.0f, 380.0f, 0.0f, 0.0f));
        nocVar3.j0 = new knc(activity);
        nocVar3.e = new hrc(activity, jncVar);
        nocVar3.f = new hrc(activity, jncVar);
        nocVar3.h = new hrc(activity, jncVar);
        nocVar3.n = new koc(activity, 52.0f);
        nocVar3.e.setTranslationY(hl.M(100.0f));
        nocVar3.e.setScaleX(0.0f);
        nocVar3.e.setScaleY(0.0f);
        nocVar3.e.animate().setStartDelay(150L).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(250L).start();
        nocVar3.f.setTranslationY(hl.M(100.0f));
        nocVar3.f.setScaleX(0.0f);
        nocVar3.f.setScaleY(0.0f);
        nocVar3.f.animate().setStartDelay(166L).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(250L).start();
        nocVar3.h.setTranslationY(hl.M(100.0f));
        nocVar3.h.setScaleX(0.0f);
        nocVar3.h.setScaleY(0.0f);
        nocVar3.h.animate().setStartDelay(182L).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(250L).start();
        nocVar3.n.setTranslationY(hl.M(100.0f));
        nocVar3.n.setScaleX(0.0f);
        nocVar3.n.setScaleY(0.0f);
        nocVar3.n.animate().setStartDelay(198L).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(250L).start();
        nocVar3.j0.addView(nocVar3.e);
        nocVar3.j0.addView(nocVar3.f);
        nocVar3.j0.addView(nocVar3.h);
        nocVar3.j0.addView(nocVar3.n);
        o4 o4Var = new o4(activity);
        nocVar3.f0 = o4Var;
        o4Var.setListener(new loc(nocVar3));
        nocVar3.f0.setScaleX(1.15f);
        nocVar3.f0.setScaleY(1.15f);
        iocVar.addView(nocVar3.j0, rwe.e(-1, -2, 80));
        float f = hl.P1() ? 100 : 27;
        iocVar.addView(nocVar3.f0, rwe.d(-1, 186.0f, 80, f, 0.0f, f, 0.0f));
        ImageView imageView = new ImageView(activity);
        nocVar3.J = imageView;
        imageView.setBackground(xrb.f0(fn2.o(-1, 76), 1, -1));
        nocVar3.J.setImageResource(R.drawable.msg_addcontact);
        nocVar3.J.setPadding(hl.M(16.0f), hl.M(16.0f), hl.M(16.0f), hl.M(16.0f));
        iocVar.addView(nocVar3.J, rwe.e(56, 56, 53));
        c3f.a(nocVar3.J);
        ImageView imageView2 = new ImageView(activity);
        nocVar3.I = imageView2;
        imageView2.setBackground(xrb.f0(fn2.o(-1, 76), 1, -1));
        nocVar3.I.setImageResource(R.drawable.msg_call_minimize_shadow);
        nocVar3.I.setPadding(hl.M(16.0f), hl.M(16.0f), hl.M(16.0f), hl.M(16.0f));
        nocVar3.I.setContentDescription(xd6.M0(2131753741, null));
        iocVar.addView(nocVar3.I, rwe.e(56, 56, 51));
        c3f.a(nocVar3.I);
        e41 e41Var = new e41((Context) activity, (byte) 5);
        nocVar3.L = e41Var;
        e41Var.setContentDescription(xd6.M0(2131742883, null));
        nocVar3.L.setBackground(xrb.f0(fn2.o(-1, 76), 1, -1));
        nocVar3.L.setPadding(hl.M(12.0f), hl.M(12.0f), hl.M(12.0f), hl.M(12.0f));
        iocVar.addView(nocVar3.L, rwe.d(56, 56.0f, 53, 0.0f, 56.0f, 0.0f, 0.0f));
        nocVar3.L.setAlpha(0.0f);
        nocVar3.L.setOnClickListener(new znc(nocVar3, (byte) 5));
        byte b2 = 6;
        nocVar3.I.setOnClickListener(new znc(nocVar3, b2));
        nocVar3.J.setOnClickListener(new anb(nocVar3, activity, (byte) 14));
        if (nocVar3.u0.b) {
            nocVar3.I.setVisibility(8);
            nocVar3.J.setVisibility(8);
        }
        bpc bpcVar = new bpc(activity);
        bpcVar.a = new HashMap();
        bpcVar.b = new ArrayList();
        bpcVar.c = new ArrayList();
        TextPaint textPaint = new TextPaint();
        bpcVar.r = textPaint;
        bpcVar.setOrientation(1);
        bpcVar.n = jncVar;
        TransitionSet transitionSet = new TransitionSet();
        bpcVar.d = transitionSet;
        byte b3 = 5;
        transitionSet.addTransition(new Fade(2).setDuration(150L)).addTransition(new ChangeBounds().setDuration(200L)).addTransition(new h7(b3).setDuration(200L));
        transitionSet.setOrdering(0);
        textPaint.setTextSize(hl.M(14.0f));
        nocVar3.M0 = bpcVar;
        bpcVar.setGravity(80);
        nocVar3.M0.setOnViewsUpdated(new ync(nocVar3, b3));
        iocVar.addView(nocVar3.M0, rwe.d(-1, 200.0f, 80, 16.0f, 0.0f, 16.0f, 0.0f));
        arc arcVar = new arc(activity, 3, jncVar, true);
        arcVar.q(true);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        arcVar.L = alignment;
        arcVar.d = -1L;
        arcVar.r0 = new ync(nocVar3, b2);
        arcVar.U = true;
        arcVar.h = hl.M(320.0f);
        arcVar.e = true;
        arcVar.n(10.0f, 6.0f, 10.0f, 6.0f);
        arcVar.r(8.0f);
        nocVar3.N0 = arcVar;
        arcVar.u(xd6.M0(2131743899, null));
        iocVar.addView(nocVar3.N0, rwe.d(-2, -2.0f, 80, 19.0f, 0.0f, 19.0f, 0.0f));
        arc arcVar2 = new arc(activity, 1, jncVar, false);
        arcVar2.q(true);
        arcVar2.L = alignment;
        arcVar2.d = 4000L;
        arcVar2.U = true;
        arcVar2.h = hl.M(320.0f);
        arcVar2.e = true;
        arcVar2.n(10.0f, 6.0f, 10.0f, 6.0f);
        arcVar2.r(8.0f);
        nocVar3.O0 = arcVar2;
        arcVar2.u(xd6.M0(2131742946, null));
        iocVar.addView(nocVar3.O0, rwe.d(-2, -2.0f, 1, 0.0f, 0.0f, 0.0f, 0.0f));
        nocVar3.y();
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            if (!nocVar3.U0) {
                TL_phone.PhoneCall phoneCall = sharedInstance.privateCall;
                nocVar3.U0 = phoneCall != null && phoneCall.video;
            }
            nocVar3.f();
        }
        gocVar2.addView(iocVar);
        if (z) {
            nocVar3.F0 = 0.0f;
            nocVar3.I0 = true;
            VoIPService sharedInstance2 = VoIPService.getSharedInstance();
            if (sharedInstance2 != null && sharedInstance2.getVideoState(false) == 2) {
                nocVar3.d0.setStub(fpc.d().s);
                nocVar3.e0.setStub(fpc.d().r);
            }
            nocVar3.u0.setAlpha(0.0f);
            nocVar3.y();
            nocVar3.E0 = true;
            fpc.T = true;
            if (fpc.V != null) {
                fpc.U.getClass();
                throw null;
            }
            nocVar3.L0.d();
            hl.e3(new ync(nocVar3, (byte) 11), 32L);
        } else {
            nocVar3.F0 = 1.0f;
            nocVar3.x();
        }
        gpc.c();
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
        float f7 = fpc.d().d.x + fpc.d().F;
        float f8 = fpc.d().d.y + fpc.d().G;
        final float x = this.Z.getX();
        final float y = this.Z.getY();
        final float scaleX = this.Z.getScaleX();
        fpc.U.getClass();
        final float measuredWidth2 = f7 - ((this.d0.getMeasuredWidth() - (this.d0.getMeasuredWidth() * 0.25f)) / 2.0f);
        final float measuredHeight2 = f8 - ((this.d0.getMeasuredHeight() - (this.d0.getMeasuredHeight() * 0.25f)) / 2.0f);
        boolean z4 = this.m0;
        vnc vncVar = this.Z;
        final float f9 = 0.0f;
        if (z4) {
            int measuredWidth3 = vncVar.getMeasuredWidth();
            if (!this.n0 || measuredWidth3 == 0) {
                c = 0;
                f5 = 0.0f;
                measuredWidth = 1.0f;
                f6 = 1.0f;
                z3 = false;
            } else {
                f5 = (this.u0.getMeasuredWidth() / measuredWidth3) * 0.25f * 0.4f;
                c = 0;
                measuredWidth = dp1.v(fpc.d().f, 0.25f, 0.4f, (fpc.d().f * 0.25f) + (f7 - ((this.Z.getMeasuredWidth() - (this.Z.getMeasuredWidth() * f5)) / 2.0f))) - hl.M(4.0f);
                f6 = dp1.v(fpc.d().h, 0.25f, 0.4f, (fpc.d().h * 0.25f) + (f8 - ((this.Z.getMeasuredHeight() - (this.Z.getMeasuredHeight() * f5)) / 2.0f))) - hl.M(4.0f);
                z3 = true;
            }
            float f10 = f5;
            measuredHeight = f6;
            z2 = z3;
            f = f10;
        } else {
            c = 0;
            measuredWidth = f7 - ((vncVar.getMeasuredWidth() - (this.Z.getMeasuredWidth() * 0.25f)) / 2.0f);
            measuredHeight = f8 - ((this.Z.getMeasuredHeight() - (this.Z.getMeasuredHeight() * 0.25f)) / 2.0f);
            f = 0.25f;
            z2 = true;
        }
        final float f11 = measuredWidth;
        final float M = this.m0 ? hl.M(4.0f) : 0.0f;
        final float M2 = (hl.M(4.0f) * 1.0f) / f;
        if (this.m0) {
            fpc.U.getClass();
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
            this.d0.setRoundCorners((hl.M(6.0f) * 1.0f) / 0.25f);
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
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: coc
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float f13 = 1.0f - floatValue;
                noc nocVar = noc.this;
                nocVar.F0 = f13;
                nocVar.x();
                if (z2) {
                    float f14 = (f * floatValue) + (scaleX * f13);
                    nocVar.Z.setScaleX(f14);
                    nocVar.Z.setScaleY(f14);
                    nocVar.Z.setTranslationX((f11 * floatValue) + (x * f13));
                    nocVar.Z.setTranslationY((measuredHeight * floatValue) + (y * f13));
                    nocVar.Z.setCornerRadius((M2 * floatValue) + (M * f13));
                    nocVar.Z.setAlpha((f9 * floatValue) + (1.0f * f13));
                }
                float f15 = (f12 * floatValue) + (1.0f * f13);
                nocVar.d0.setScaleX(f15);
                nocVar.d0.setScaleY(f15);
                float f16 = 0.0f * f13;
                float f17 = (measuredWidth2 * floatValue) + f16;
                float f18 = (measuredHeight2 * floatValue) + f16;
                nocVar.d0.setTranslationX(f17);
                nocVar.d0.setTranslationY(f18);
                nocVar.d0.setRoundCorners(((hl.M(4.0f) * floatValue) * 1.0f) / f15);
                if (!nocVar.Z.Q) {
                    nocVar.e0.d(false, floatValue);
                }
                nocVar.u0.invalidate();
            }
        });
        return ofFloat;
    }

    public final void b() {
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().unregisterStateListener(this);
        }
        lq7.e().n(this, lq7.R4);
        lq7.f(this.a).n(this, lq7.P4);
        lq7.e().n(this, lq7.l4);
        lq7.e().n(this, lq7.D2);
        lq7.e().n(this, lq7.J5);
        qfc qfcVar = this.N;
        if (qfcVar != null) {
            qfcVar.dismiss();
            this.N = null;
        }
    }

    public final void c(boolean z) {
        ValueAnimator ofFloat;
        if (this.B0 && this.C0 != z && this.x0) {
            this.C0 = z;
            wqc wqcVar = this.x;
            byte b = 1;
            if (wqcVar.L && z != wqcVar.F) {
                wqcVar.F = z;
                float[] fArr = {1.0f, 0.0f};
                if (z) {
                    // fill-array-data instruction
                    fArr[0] = 0.0f;
                    fArr[1] = 1.0f;
                    ofFloat = ValueAnimator.ofFloat(fArr);
                } else {
                    ofFloat = ValueAnimator.ofFloat(fArr);
                }
                wqcVar.c = ofFloat;
                ofFloat.addUpdateListener(new vqc(wqcVar, b));
                wqcVar.c.setInterpolator(v43.f);
                wqcVar.c.setDuration(200L);
                wqcVar.c.start();
            }
            if (z) {
                int i = qia.b1;
                if (i < 2) {
                    qia.b1 = i + 2;
                    SharedPreferences.Editor edit = ef7.e1().edit();
                    edit.putInt("callEncryptionHintDisplayedCount", qia.b1);
                    edit.apply();
                }
                this.O0.f(true);
                hl.r(this.S0);
                this.R0 = false;
                if (this.E.getVisibility() == 0) {
                    this.E.animate().setStartDelay(0L).translationY(hl.M(48.0f)).scaleY(0.1f).scaleX(0.1f).alpha(0.0f).setDuration(200L).setInterpolator(v43.f).start();
                }
                this.P.animate().setListener(null).cancel();
                this.P.setVisibility(0);
                this.P.setAlpha(0.0f);
                this.P.setScaleX(0.3f);
                this.P.setScaleY(0.3f);
                this.P.animate().alpha(1.0f).scaleY(1.0f).scaleX(1.0f).setDuration(340L).setInterpolator(v43.g).start();
                ViewPropertyAnimator translationY = this.O.animate().scaleX(1.72f).scaleY(1.72f).translationY(hl.M(140.0f));
                v43 v43Var = v43.f;
                tn8.t(translationY, v43Var, 400L);
                this.S.animate().setListener(null).cancel();
                this.S.setVisibility(0);
                this.S.setTranslationY(-hl.M(120.0f));
                this.S.setScaleX(0.7f);
                this.S.setScaleY(0.7f);
                this.S.setAlpha(0.0f);
                this.S.animate().alpha(1.0f).translationY(0.0f).scaleX(1.0f).scaleY(1.0f).setDuration(400L).setListener(new doc(this, (byte) 3)).setInterpolator(v43Var).start();
            } else {
                if (this.E.getVisibility() == 0) {
                    this.E.animate().setStartDelay(50L).translationY(0.0f).scaleX(1.0f).scaleY(1.0f).alpha(1.0f).setDuration(250L).setInterpolator(v43.f).start();
                }
                this.P.animate().setListener(null).cancel();
                ViewPropertyAnimator duration = this.P.animate().alpha(0.0f).scaleY(0.3f).scaleX(0.3f).setDuration(230L);
                v43 v43Var2 = v43.f;
                duration.setInterpolator(v43Var2).setListener(new jg4(this.P)).start();
                this.O.animate().scaleX(1.0f).scaleY(1.0f).translationY(0.0f).setInterpolator(v43Var2).setDuration(280L).start();
                this.S.animate().setListener(null).cancel();
                this.S.animate().alpha(0.0f).scaleY(0.7f).scaleX(0.7f).translationY(-hl.M(120.0f)).setListener(new doc(this, (byte) 4)).setDuration(250L).setInterpolator(v43Var2).start();
            }
            this.q0 = this.p0;
            y();
        }
    }

    public final void d() {
        this.u0.b();
    }

    @Override // hq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == lq7.P4) {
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
        if (i == lq7.l4) {
            v(true);
            return;
        }
        if (i == lq7.D2) {
            this.u0.b();
            return;
        }
        if (i == lq7.R4) {
            this.E.setAmplitude(((Float) objArr[0]).floatValue() * 15.0f);
            return;
        }
        if (i == lq7.J5) {
            boolean booleanValue = ((Boolean) objArr[0]).booleanValue();
            this.g0 = booleanValue;
            if (booleanValue) {
                this.E.b(true, true);
            }
        }
    }

    public final void e() {
        noc nocVar;
        byte b = 0;
        if (this.g1) {
            this.g1 = false;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
            this.i1 = ofFloat;
            nocVar = this;
            ofFloat.addUpdateListener(new du4(nocVar, this.f1, this.Y0, this.Z0, (byte) 2));
            nocVar.i1.addListener(new doc(nocVar, b));
            nocVar.i1.setDuration(350L);
            nocVar.i1.setInterpolator(v43.f);
            nocVar.i1.start();
        } else {
            nocVar = this;
        }
        nocVar.h1 = false;
        nocVar.a1 = false;
    }

    public final void f() {
        this.e0.d.b(VideoCapturerDevice.getEglBase().getEglBaseContext(), new eoc(this));
        this.d0.d.c(VideoCapturerDevice.getEglBase().getEglBaseContext(), new foc(this), EglBase.CONFIG_PLAIN, new ooc());
        this.c0.b(VideoCapturerDevice.getEglBase().getEglBaseContext(), null);
    }

    public final void g() {
        if (this.G0 || this.E0) {
            return;
        }
        hoc hocVar = this.o0;
        if (hocVar != null) {
            hocVar.a(false, false);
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
                noc nocVar = m1;
                fpc.f(nocVar.b, nocVar.a, nocVar.u0.getMeasuredWidth(), measuredHeight, 1);
                WindowInsets windowInsets = m1.r0;
                if (windowInsets != null) {
                    fpc.W = windowInsets.getSystemWindowInsetTop();
                    m1.r0.getSystemWindowInsetBottom();
                }
            }
            if (fpc.d() != null) {
                ViewPropertyAnimator duration = this.L.animate().alpha(0.0f).setDuration(150L);
                v43 v43Var = v43.f;
                duration.setInterpolator(v43Var).start();
                this.I.animate().alpha(0.0f).setDuration(150L).setInterpolator(v43Var).start();
                this.J.animate().alpha(0.0f).setDuration(150L).setInterpolator(v43Var).start();
                this.O.animate().alpha(0.0f).setDuration(150L).setInterpolator(v43Var).start();
                this.Y.animate().alpha(0.0f).setDuration(150L).setInterpolator(v43Var).start();
                this.j0.animate().alpha(0.0f).setDuration(350L).setInterpolator(v43Var).start();
                this.h0.animate().alpha(0.0f).setDuration(350L).setInterpolator(v43Var).start();
                this.i0.animate().alpha(0.0f).setDuration(350L).setInterpolator(v43Var).start();
                this.a0.animate().alpha(0.0f).setDuration(350L).setInterpolator(v43Var).start();
                this.M0.animate().alpha(0.0f).setDuration(350L).setInterpolator(v43Var).start();
                fpc.T = true;
                this.E0 = true;
                ValueAnimator a = a(false);
                this.L0.d();
                a.addListener(new doc(this, b));
                a.setDuration(350L);
                a.setInterpolator(v43Var);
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
        this.n.c(R.drawable.calls_decline, -1, -1041108, 1.0f, true, xd6.M0(2131743055, null), false, false);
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
        final int M = hl.M(24.0f);
        final int M2 = hl.M(62.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: aoc
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator3) {
                float floatValue = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                noc nocVar = noc.this;
                nocVar.f0.setTranslationY(M2 * floatValue);
                int i = (int) (marginEnd - ((r0 + M) * floatValue));
                ViewGroup.MarginLayoutParams marginLayoutParams2 = marginLayoutParams;
                marginLayoutParams2.leftMargin = i;
                marginLayoutParams2.rightMargin = i;
                nocVar.f0.requestLayout();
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
        animatorSet.addListener(new fh8((Object) this, (Object) runnable, (byte) 22));
        animatorSet.start();
        hl.e3(new ync(this, (byte) 7), 133L);
    }

    public final void j(hrc hrcVar, VoIPService voIPService) {
        if (!this.n0) {
            hrcVar.d(2, false, false);
            hrcVar.setOnBtnClickedListener(null);
            hrcVar.setEnabled(false);
        } else {
            hrcVar.setEnabled(true);
            if (voIPService.isFrontFaceCamera()) {
                hrcVar.d(2, !voIPService.isSwitchingCamera(), false);
            } else {
                hrcVar.d(2, voIPService.isSwitchingCamera(), false);
            }
            hrcVar.setOnBtnClickedListener(new u78((Object) this, (Object) voIPService, (Object) hrcVar, (byte) 19));
        }
    }

    public final void k(hrc hrcVar, VoIPService voIPService, boolean z) {
        hrcVar.d(1, voIPService.isMicMute(), false);
        vnc vncVar = this.Z;
        boolean isMicMute = voIPService.isMicMute();
        ValueAnimator valueAnimator = vncVar.g0;
        if (z) {
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(vncVar.L, isMicMute ? 1.0f : 0.0f);
            vncVar.g0 = ofFloat;
            ofFloat.addUpdateListener(vncVar.h0);
            vncVar.g0.setDuration(150L);
            vncVar.g0.start();
        } else {
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            vncVar.L = isMicMute ? 1.0f : 0.0f;
            vncVar.invalidate();
        }
        hrcVar.setOnBtnClickedListener(new xnc(this, (byte) 4));
    }

    public final void l(final hrc hrcVar, final VoIPService voIPService) {
        VoipAudioManager voipAudioManager = VoipAudioManager.get();
        final int i = 0;
        if (voIPService.isBluetoothOn()) {
            hrcVar.d(4, false, false);
            i = 2;
        } else if (voipAudioManager.isSpeakerphoneOn()) {
            hrcVar.d(5, true, false);
        } else {
            hrcVar.d(5, false, false);
            i = 1;
        }
        hrcVar.setEnabled(true);
        hrcVar.setOnBtnClickedListener(new frc() { // from class: boc
            @Override // frc
            public final void c(grc grcVar) {
                if (VoIPService.getSharedInstance() != null) {
                    noc nocVar = noc.this;
                    hl.r(nocVar.S0);
                    nocVar.R0 = false;
                    VoIPService.getSharedInstance().toggleSpeakerphoneOrShowRouteSheet(nocVar.b, false, Integer.valueOf(i));
                    nocVar.l(hrcVar, voIPService);
                }
            }
        });
    }

    public final void m(hrc hrcVar, VoIPService voIPService, boolean z) {
        if (!((this.n0 || this.m0) ? true : voIPService.isVideoAvailable())) {
            hrcVar.d(3, true, false);
            hrcVar.setOnClickListener(null);
            hrcVar.setEnabled(false);
            return;
        }
        if (!this.n0) {
            hrcVar.d(3, true, z);
        } else if (voIPService.isScreencast()) {
            hrcVar.d(3, false, z);
        } else {
            hrcVar.d(3, false, z);
        }
        hrcVar.setOnBtnClickedListener(new xnc(this, (byte) 5));
        hrcVar.setEnabled(true);
    }

    public final void o(boolean z, boolean z2) {
        boolean z3 = (this.n0 || this.m0) ? false : true;
        eq5 eq5Var = this.E;
        byte b = 8;
        if (!z) {
            eq5Var.animate().setListener(null).cancel();
            this.E.setTranslationY(0.0f);
            this.E.setAlpha(1.0f);
            this.E.setScaleX(1.0f);
            this.E.setScaleY(1.0f);
            this.E.setVisibility(z3 ? 0 : 8);
        } else if (z3) {
            if (eq5Var.getTag() == null) {
                this.E.animate().setListener(null).cancel();
                this.E.setVisibility(0);
                if (!this.C0) {
                    eq5 eq5Var2 = this.E;
                    if (z2) {
                        eq5Var2.setAlpha(0.0f);
                        this.E.animate().alpha(1.0f).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(150L).setInterpolator(v43.f).start();
                    } else {
                        eq5Var2.setAlpha(0.0f);
                        this.E.setTranslationY(-hl.M(135.0f));
                        this.E.animate().alpha(1.0f).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(150L).setInterpolator(v43.f).start();
                    }
                } else if (z2) {
                    this.E.setAlpha(0.0f);
                    this.E.setTranslationY(hl.M(48.0f));
                    this.E.setScaleX(0.1f);
                    this.E.setScaleY(0.1f);
                }
            }
        } else if (eq5Var.getTag() != null) {
            this.E.animate().setListener(null).cancel();
            this.E.setTranslationY(0.0f);
            this.E.animate().alpha(0.0f).setDuration(150L).scaleX(0.1f).scaleY(0.1f).setInterpolator(v43.f).setListener(new doc(this, b)).start();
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
        gpc.c();
        y();
    }

    @Override // org.telegram.messenger.voip.VoIPService.StateListener
    public final void onSignalBarsCountChanged(int i) {
        zqc zqcVar;
        if (i > 0) {
            this.j1 = true;
        }
        if (this.G == null || (zqcVar = this.w) == null) {
            return;
        }
        int i2 = zqcVar.W;
        if ((i2 == 2 || i2 == 3) && this.j1) {
            hl.e3(new yg7((Object) this, i, (byte) 26), 400L);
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
        h63 h63Var = new h63(0, null, this.b);
        boolean[] zArr = new boolean[3];
        h63Var.S = xd6.M0(2131743052, null);
        h63Var.U = charSequence;
        h63Var.m0 = xd6.M0(2131747550, null);
        h63Var.n0 = null;
        h63Var.show();
        for (int i = 0; i < 3; i++) {
            if (zArr[i] && (textView = (TextView) h63Var.c(-(i + 1))) != null) {
                vsb.X(textView, xrb.q7, h63Var.j1);
            }
        }
        h63Var.setCanceledOnTouchOutside(true);
        h63Var.setOnDismissListener(new oo8(this, (byte) 14));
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
        vnc vncVar = this.Z;
        if (i != 0) {
            boolean z2 = (vncVar.getTag() == null || ((Integer) this.Z.getTag()).intValue() == 0) ? false : z;
            vnc vncVar2 = this.Z;
            if (!z) {
                vncVar2.setVisibility(0);
            } else if (vncVar2.getTag() != null && ((Integer) this.Z.getTag()).intValue() == 0) {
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
                animatorSet3.playTogether(ObjectAnimator.ofFloat(this.Z, (Property<vnc, Float>) View.ALPHA, 0.0f, 1.0f), ObjectAnimator.ofFloat(this.Z, (Property<vnc, Float>) View.SCALE_X, 0.7f, 1.0f), ObjectAnimator.ofFloat(this.Z, (Property<vnc, Float>) View.SCALE_Y, 0.7f, 1.0f));
                this.A0 = animatorSet3;
                animatorSet3.setDuration(150L).start();
            }
            if (this.Z.getTag() == null || ((Integer) this.Z.getTag()).intValue() != 2) {
                vnc vncVar3 = this.Z;
                if (vncVar3.E < 0.0f) {
                    vncVar3.d(1.0f, 1.0f);
                    this.b0 = true;
                }
            }
            this.Z.c(i == 2, z2);
            this.b0 = i != 2;
        } else if (!z) {
            vncVar.setVisibility(8);
        } else if (vncVar.getTag() != null && ((Integer) this.Z.getTag()).intValue() != 0) {
            AnimatorSet animatorSet4 = this.A0;
            if (animatorSet4 != null) {
                animatorSet4.removeAllListeners();
                this.A0.cancel();
            }
            AnimatorSet animatorSet5 = new AnimatorSet();
            vnc vncVar4 = this.Z;
            animatorSet5.playTogether(ObjectAnimator.ofFloat(vncVar4, (Property<vnc, Float>) View.ALPHA, vncVar4.getAlpha(), 0.0f));
            if (this.Z.getTag() != null && ((Integer) this.Z.getTag()).intValue() == 2) {
                vnc vncVar5 = this.Z;
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(vncVar5, (Property<vnc, Float>) View.SCALE_X, vncVar5.getScaleX(), 0.7f);
                vnc vncVar6 = this.Z;
                animatorSet5.playTogether(ofFloat, ObjectAnimator.ofFloat(vncVar6, (Property<vnc, Float>) View.SCALE_Y, vncVar6.getScaleX(), 0.7f));
            }
            this.A0 = animatorSet5;
            animatorSet5.addListener(new doc(this, (byte) 7));
            this.A0.setDuration(250L).setInterpolator(v43.f);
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
        o3c o3cVar = this.Q0;
        if (z) {
            if (!z2) {
                this.N0.f(true);
                this.O0.f(true);
                ViewPropertyAnimator translationY = this.F.animate().alpha(1.0f).setDuration(150L).translationY(0.0f);
                v43 v43Var = v43.f;
                translationY.setInterpolator(v43Var).start();
                this.G.animate().alpha(1.0f).setDuration(150L).translationY(0.0f).setInterpolator(v43Var).start();
                this.L.animate().alpha(1.0f).translationY(0.0f).setDuration(150L).setInterpolator(v43Var).start();
                this.I.animate().alpha(1.0f).translationY(0.0f).setDuration(150L).setInterpolator(v43Var).start();
                this.J.animate().alpha(1.0f).translationY(0.0f).setDuration(150L).setInterpolator(v43Var).start();
                this.O.animate().alpha(1.0f).translationY(0.0f).setDuration(150L).setInterpolator(v43Var).start();
                this.j0.animate().alpha(1.0f).translationY(0.0f).setDuration(150L).setInterpolator(v43Var).start();
                this.h0.animate().alpha(1.0f).setDuration(150L).setInterpolator(v43Var).start();
                this.i0.animate().alpha(1.0f).setDuration(150L).setInterpolator(v43Var).start();
                ValueAnimator ofFloat = ValueAnimator.ofFloat(this.y0, 1.0f);
                this.P0 = ofFloat;
                ofFloat.addUpdateListener(o3cVar);
                this.P0.setDuration(150L).setInterpolator(v43Var);
                this.P0.start();
                this.j0.setEnabled(true);
            }
        } else if (z2) {
            ViewPropertyAnimator duration = this.L.animate().alpha(0.0f).translationY(-hl.M(10.0f)).setDuration(150L);
            v43 v43Var2 = v43.f;
            duration.setInterpolator(v43Var2).start();
            this.I.animate().alpha(0.0f).translationY(-hl.M(10.0f)).setDuration(150L).setInterpolator(v43Var2).start();
            this.J.animate().alpha(0.0f).translationY(-hl.M(10.0f)).setDuration(150L).setInterpolator(v43Var2).start();
            this.O.animate().alpha(0.0f).translationY(-hl.M(10.0f)).setDuration(150L).setInterpolator(v43Var2).start();
            this.F.animate().alpha(0.0f).setDuration(150L).translationY(-hl.M(10.0f)).setInterpolator(v43Var2).start();
            this.G.animate().alpha(0.0f).setDuration(150L).translationY(-hl.M(10.0f)).setInterpolator(v43Var2).start();
            this.j0.animate().alpha(0.0f).translationY(hl.M(10.0f)).setDuration(150L).setInterpolator(v43Var2).start();
            this.h0.animate().alpha(0.0f).setDuration(150L).setInterpolator(v43Var2).start();
            this.i0.animate().alpha(0.0f).setDuration(150L).setInterpolator(v43Var2).start();
            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(this.y0, 0.0f);
            this.P0 = ofFloat2;
            ofFloat2.addUpdateListener(o3cVar);
            this.P0.setDuration(150L).setInterpolator(v43Var2);
            this.P0.start();
            hl.r(this.S0);
            this.R0 = false;
            this.j0.setEnabled(false);
            this.O0.f(true);
            i = lq7.f2;
            this.x0 = z;
            goc gocVar = this.u0;
            if (z) {
                gocVar.setSystemUiVisibility(gocVar.getSystemUiVisibility() | 4);
            } else {
                gocVar.setSystemUiVisibility(gocVar.getSystemUiVisibility() & (-5));
            }
            this.M0.animate().translationY((-hl.M(16.0f)) - (this.x0 ? hl.M(80.0f) : 0)).setDuration(150L).setStartDelay(i).setInterpolator(v43.f).start();
        }
        i = 0;
        this.x0 = z;
        goc gocVar2 = this.u0;
        if (z) {
        }
        this.M0.animate().translationY((-hl.M(16.0f)) - (this.x0 ? hl.M(80.0f) : 0)).setDuration(150L).setStartDelay(i).setInterpolator(v43.f).start();
    }

    public final void s() {
        if (VoIPService.getSharedInstance() != null) {
            ync yncVar = this.S0;
            hl.r(yncVar);
            this.R0 = false;
            if (this.z0 && this.x0) {
                hl.e3(yncVar, 3000L);
                this.R0 = true;
            }
        }
    }

    public final void t() {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            if (this.w0.isTouchExplorationEnabled()) {
                this.s.announceForAccessibility(!this.n0 ? xd6.M0(2131754727, null) : xd6.M0(2131754728, null));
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
                hoc hocVar = new hoc(this, this.s.getContext(), r0[0], r0[1]);
                this.o0 = hocVar;
                WindowInsets windowInsets = this.r0;
                if (windowInsets != null) {
                    hocVar.setBottomPadding(windowInsets.getSystemWindowInsetBottom());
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
                v43 v43Var = v43.f;
                transitionSet.addTransition(duration.setInterpolator(v43Var)).addTransition(new ChangeBounds().setDuration(250L).setInterpolator(v43Var));
                transitionSet.excludeChildren(nqc.class, true);
                transitionSet.excludeChildren(hrc.class, true);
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
                this.n.c(R.drawable.calls_decline, -1, -1041108, 1.0f, true, xd6.M0(2131743055, null), false, z);
                this.n.setOnClickListener(new znc(this, null == true ? 1 : 0));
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
    /* JADX WARN: Type inference failed for: r0v20, types: [wl] */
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
        nl nlVar;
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
            ed4.g(e, false);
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
                bw3.k(emojifyForCall[i2]);
                xv3 g = bw3.g(emojifyForCall[i2]);
                if (g != null) {
                    g.setBounds(z3 ? 1 : 0, z3 ? 1 : 0, hl.M(40.0f), hl.M(40.0f));
                    g.b();
                    int[] iArr = new int[1];
                    TextPaint textPaint = new TextPaint(1);
                    textPaint.setTextSize(hl.M(28.0f));
                    CharSequence m = bw3.m(emojifyForCall[i2], textPaint.getFontMetricsInt(), z3, iArr, z3 ? 1 : 0);
                    boolean z4 = m instanceof Spannable;
                    int i3 = this.a;
                    if (z4) {
                        Spannable spannable = (Spannable) m;
                        yv3[] yv3VarArr = (yv3[]) spannable.getSpans(z3 ? 1 : 0, spannable.length(), yv3.class);
                        hm[] hmVarArr = (hm[]) spannable.getSpans(z3 ? 1 : 0, spannable.length(), hm.class);
                        if (yv3VarArr != null) {
                            if ((iArr[z3 ? 1 : 0] - yv3VarArr.length) - (hmVarArr == null ? z3 ? 1 : 0 : hmVarArr.length) <= 0) {
                                int length = yv3VarArr.length;
                                int i4 = z3 ? 1 : 0;
                                ?? r3 = z3;
                                while (i4 < length) {
                                    yv3 yv3Var = yv3VarArr[i4];
                                    TLRPC.TL_inputStickerSetShortName tL_inputStickerSetShortName = new TLRPC.TL_inputStickerSetShortName();
                                    tL_inputStickerSetShortName.short_name = "StaticEmoji";
                                    TLRPC.TL_messages_stickerSet m0 = qu6.d0(i3).m0(tL_inputStickerSetShortName, Integer.valueOf((int) r3), false, true, new hl9(this, (byte) 24));
                                    if (m0 != null) {
                                        String replace = yv3Var.d.replace("️", "");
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
                                            if (TextUtils.equals(a77.V(document, null, null).replace("️", ""), replace)) {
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
                            if ((drawable instanceof wl) && ((wl) drawable).h() == document.id) {
                                r0 = (wl) drawableArr[i2];
                            } else {
                                wl wlVar = new wl(21, i3, document);
                                drawableArr[i2] = wlVar;
                                r0 = wlVar;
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
                if (drawable2 instanceof xv3) {
                    z2 = ((xv3) drawable2).a();
                } else {
                    if ((drawable2 instanceof wl) && (nlVar = ((wl) drawable2).k) != null) {
                        Drawable drawable3 = nlVar.b0;
                        if (!(drawable3 instanceof xv3) || ((xv3) drawable3).a()) {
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
                            tn8.t(r6[i8].animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f), v43.k, 250L);
                        }
                    }
                }
                this.O0.postDelayed(new ync(this, (byte) 9), 1000L);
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
            hl.M3(e41Var, i);
        } else {
            e41Var.setImageResource(i);
        }
        this.K = i;
    }

    public final void x() {
        this.k0.setColor(fn2.o(-16777216, (int) (this.y0 * 102.0f * this.F0)));
        this.l0.setColor(fn2.o(-16777216, (int) (127.5f * this.F0)));
        ioc iocVar = this.s;
        if (iocVar != null) {
            iocVar.invalidate();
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
    /* JADX WARN: Removed duplicated region for block: B:244:0x0b7e  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x0aac  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x0ad0  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x0aef  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x0ac4  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x0a7e  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x0bd3  */
    /* JADX WARN: Removed duplicated region for block: B:282:0x0bf1  */
    /* JADX WARN: Removed duplicated region for block: B:290:0x0cb8  */
    /* JADX WARN: Removed duplicated region for block: B:305:0x0d2f  */
    /* JADX WARN: Removed duplicated region for block: B:310:0x0d4a A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:315:0x0d55  */
    /* JADX WARN: Removed duplicated region for block: B:318:0x0d5c  */
    /* JADX WARN: Removed duplicated region for block: B:323:0x0d89  */
    /* JADX WARN: Removed duplicated region for block: B:326:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:327:0x0d6e  */
    /* JADX WARN: Removed duplicated region for block: B:333:0x0c68  */
    /* JADX WARN: Removed duplicated region for block: B:337:0x0be6  */
    /* JADX WARN: Removed duplicated region for block: B:345:0x09dd  */
    /* JADX WARN: Removed duplicated region for block: B:358:0x08c6  */
    /* JADX WARN: Removed duplicated region for block: B:381:0x07bc  */
    /* JADX WARN: Removed duplicated region for block: B:383:0x0746  */
    /* JADX WARN: Removed duplicated region for block: B:394:0x072d  */
    /* JADX WARN: Removed duplicated region for block: B:403:? A[RETURN, SYNTHETIC] */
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
        vnc vncVar;
        vnc vncVar2;
        boolean z7;
        boolean z8;
        boolean z9;
        kqc kqcVar;
        VideoSink videoSink;
        boolean isMicMute;
        int i3;
        int remoteAudioState;
        int i4;
        int remoteVideoState;
        boolean z10;
        boolean z11;
        TL_phone.PhoneCall phoneCall;
        VoIPService.SharedUIParams sharedUIParams;
        v43 v43Var;
        Layout layout;
        int lineCount;
        float f;
        float f2;
        TL_phone.PhoneCall phoneCall2;
        float f3;
        boolean z12;
        boolean z13;
        TextView textView;
        byte b;
        if (this.G0 || this.E0) {
            return;
        }
        boolean z14 = true;
        boolean z15 = this.q0 != -1;
        VoIPServiceState sharedState = VoIPService.getSharedState();
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        int i5 = this.p0;
        byte b2 = 3;
        TLRPC.User user = this.d;
        int i6 = 2;
        if (i5 == 1 || i5 == 2) {
            this.G.b(xd6.M0(2131743063, null), true, z15);
        } else {
            if (i5 != 3) {
                if (i5 == 4) {
                    this.G.b(xd6.M0(2131743052, null), false, z15);
                    VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                    String lastError = sharedInstance2 != null ? sharedInstance2.getLastError() : Instance.ERROR_UNKNOWN;
                    if (TextUtils.equals(lastError, Instance.ERROR_UNKNOWN)) {
                        hl.e3(new ync(this, (byte) 2), 1000L);
                    } else if (TextUtils.equals(lastError, Instance.ERROR_INCOMPATIBLE)) {
                        p(hl.T2(xd6.a0("VoipPeerIncompatible", null, 2131742907, wv2.m(0, user.first_name, user.last_name))));
                    } else if (TextUtils.equals(lastError, Instance.ERROR_PEER_OUTDATED)) {
                        if (this.U0) {
                            String a0 = xd6.a0("VoipPeerVideoOutdated", null, 2131742905, jfc.k(user, true));
                            boolean[] zArr = new boolean[1];
                            h63 h63Var = new h63(0, null, this.b);
                            boolean[] zArr2 = new boolean[3];
                            h63Var.S = xd6.M0(2131743052, null);
                            h63Var.U = hl.T2(a0);
                            String M0 = xd6.M0(2131752562, null);
                            xnc xncVar = new xnc(this, (byte) 1);
                            h63Var.o0 = M0;
                            h63Var.p0 = xncVar;
                            String M02 = xd6.M0(2131742904, null);
                            r0a r0aVar = new r0a(this, zArr, (byte) 22);
                            h63Var.m0 = M02;
                            h63Var.n0 = r0aVar;
                            h63Var.show();
                            for (int i7 = 0; i7 < 3; i7++) {
                                if (zArr2[i7] && (textView = (TextView) h63Var.c(-(i7 + 1))) != null) {
                                    vsb.X(textView, xrb.q7, h63Var.j1);
                                }
                            }
                            h63Var.setCanceledOnTouchOutside(true);
                            h63Var.setOnDismissListener(new gf(this, zArr, (byte) 17));
                        } else {
                            p(hl.T2(xd6.a0("VoipPeerOutdated", null, 2131742906, jfc.k(user, true))));
                        }
                    } else if (TextUtils.equals(lastError, Instance.ERROR_PRIVACY)) {
                        p(hl.T2(xd6.a0(null, null, 2131752579, wv2.m(0, user.first_name, user.last_name))));
                        jj.i0(this.b, this.a, user.id);
                    } else if (TextUtils.equals(lastError, Instance.ERROR_AUDIO_IO)) {
                        p("Error initializing audio hardware");
                    } else if (TextUtils.equals(lastError, Instance.ERROR_LOCALIZED)) {
                        this.u0.b();
                    } else if (TextUtils.equals(lastError, Instance.ERROR_CONNECTION_SERVICE)) {
                        p(xd6.M0(2131743054, null));
                    } else {
                        hl.e3(new ync(this, (byte) 1), 1000L);
                    }
                } else if (i5 != 5) {
                    switch (i5) {
                        case 11:
                            boolean z16 = sharedInstance != null && sharedInstance.hasRate();
                            this.e0.c();
                            if (!z16 || this.G0) {
                                hl.e3(new ync(this, (byte) 0), 200L);
                                break;
                            } else {
                                if (this.x0) {
                                    int[] iArr = new int[2];
                                    int i8 = hl.q.x;
                                    this.n.getLocationOnScreen(iArr);
                                    int measuredWidth = ((i8 - iArr[0]) - ((this.n.getMeasuredWidth() - hl.M(52.0f)) / 2)) - hl.M(52.0f);
                                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.V.getLayoutParams();
                                    marginLayoutParams.rightMargin = measuredWidth;
                                    marginLayoutParams.leftMargin = measuredWidth;
                                    this.V.setTranslationY(iArr[1]);
                                    this.V.setAlpha(1.0f);
                                    this.V.setLayoutParams(marginLayoutParams);
                                    this.j0.animate().alpha(0.0f).setDuration(80L).start();
                                    hl.e3(new nnc(this, sharedInstance, b2), 2L);
                                    b = 0;
                                } else {
                                    this.j0.setVisibility(8);
                                    FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.V.getLayoutParams();
                                    layoutParams.rightMargin = hl.M(18.0f);
                                    layoutParams.leftMargin = hl.M(18.0f);
                                    int M2 = hl.M(36.0f);
                                    layoutParams.bottomMargin = M2;
                                    WindowInsets windowInsets = this.r0;
                                    if (windowInsets != null) {
                                        layoutParams.bottomMargin = windowInsets.getSystemWindowInsetBottom() + M2;
                                    }
                                    layoutParams.gravity = 80;
                                    this.V.setLayoutParams(layoutParams);
                                    this.V.animate().alpha(1.0f).setDuration(250L).start();
                                    b = 0;
                                    this.V.a(new wnc(this, sharedInstance, b), false);
                                }
                                this.R.setVisibility(b);
                                jo0 jo0Var = this.R;
                                xnc xncVar2 = new xnc(this, b);
                                e69[] e69VarArr = (e69[]) jo0Var.d;
                                jo0Var.e = xncVar2;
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
                                Property property4 = View.TRANSLATION_Y;
                                float f4 = 0.0f;
                                animatorSet.playTogether(ofFloat, ofFloat2, ofFloat3, ObjectAnimator.ofFloat(stVar, (Property<st, Float>) property4, hl.M(24.0f), 0.0f));
                                animatorSet.setInterpolator(v43.f);
                                animatorSet.setDuration(250L);
                                int i9 = 0;
                                while (i9 < e69VarArr.length) {
                                    AnimatorSet animatorSet2 = new AnimatorSet();
                                    e69VarArr[i9].setAlpha(f4);
                                    float[] fArr = new float[i6];
                                    // fill-array-data instruction
                                    fArr[0] = 0.0f;
                                    fArr[1] = 1.0f;
                                    ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(e69VarArr[i9], (Property<e69, Float>) property, fArr);
                                    float[] fArr2 = new float[i6];
                                    // fill-array-data instruction
                                    fArr2[0] = 0.3f;
                                    fArr2[1] = 1.0f;
                                    ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(e69VarArr[i9], (Property<e69, Float>) property2, fArr2);
                                    AnimatorSet animatorSet3 = animatorSet;
                                    float[] fArr3 = new float[i6];
                                    // fill-array-data instruction
                                    fArr3[0] = 0.3f;
                                    fArr3[1] = 1.0f;
                                    ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat(e69VarArr[i9], (Property<e69, Float>) property3, fArr3);
                                    e69 e69Var = e69VarArr[i9];
                                    Property property5 = property3;
                                    float[] fArr4 = new float[i6];
                                    fArr4[0] = hl.M(30.0f);
                                    fArr4[1] = 0.0f;
                                    ObjectAnimator ofFloat7 = ObjectAnimator.ofFloat(e69Var, (Property<e69, Float>) property4, fArr4);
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
                                    v43 v43Var2 = v43.f;
                                    duration.setInterpolator(v43Var2).setListener(new jg4(this.P)).start();
                                    this.O.animate().scaleX(1.0f).scaleY(1.0f).translationY(0.0f).setInterpolator(v43Var2).setDuration(250L).start();
                                    this.S.animate().alpha(0.0f).scaleY(0.7f).scaleX(0.7f).translationY(-hl.M(120.0f)).setListener(new jg4(this.P)).setDuration(250L).setInterpolator(v43Var2).start();
                                }
                                for (de0 de0Var : this.W) {
                                    de0Var.animate().alpha(0.0f).scaleX(0.0f).scaleY(0.0f).setInterpolator(v43.f).setDuration(250L).start();
                                }
                                this.F.animate().alpha(0.0f).setDuration(70L).setListener(new doc(this, (byte) 5)).start();
                                ViewPropertyAnimator alpha = this.L.animate().alpha(0.0f);
                                v43 v43Var3 = v43.f;
                                tn8.t(alpha, v43Var3, 250L);
                                this.L.setVisibility(8);
                                this.G.d(false, true);
                                this.G.c(false);
                                lqc lqcVar = this.G.d;
                                lqcVar.n = true;
                                lqcVar.invalidate();
                                eq5 eq5Var = this.E;
                                eq5Var.setShowWaves(false);
                                AnimatorSet animatorSet4 = eq5Var.c;
                                if (animatorSet4 != null) {
                                    animatorSet4.cancel();
                                }
                                AnimatorSet animatorSet5 = new AnimatorSet();
                                eq5Var.c = animatorSet5;
                                Property property6 = View.ALPHA;
                                float[] fArr5 = new float[i11];
                                fArr5[0] = eq5Var.getAlpha();
                                fArr5[1] = 1.0f;
                                ObjectAnimator ofFloat8 = ObjectAnimator.ofFloat(eq5Var, (Property<eq5, Float>) property6, fArr5);
                                Property property7 = View.TRANSLATION_Y;
                                float[] fArr6 = new float[i11];
                                fArr6[0] = eq5Var.getTranslationY();
                                fArr6[1] = -hl.M(24.0f);
                                ObjectAnimator ofFloat9 = ObjectAnimator.ofFloat(eq5Var, (Property<eq5, Float>) property7, fArr6);
                                Property property8 = View.SCALE_X;
                                float[] fArr7 = new float[3];
                                fArr7[0] = eq5Var.getScaleX();
                                fArr7[1] = 0.9f;
                                fArr7[i11] = 1.0f;
                                ObjectAnimator ofFloat10 = ObjectAnimator.ofFloat(eq5Var, (Property<eq5, Float>) property8, fArr7);
                                Property property9 = View.SCALE_Y;
                                float[] fArr8 = new float[3];
                                fArr8[0] = eq5Var.getScaleY();
                                fArr8[1] = 0.9f;
                                fArr8[i11] = 1.0f;
                                ObjectAnimator ofFloat11 = ObjectAnimator.ofFloat(eq5Var, (Property<eq5, Float>) property9, fArr8);
                                Animator[] animatorArr2 = new Animator[4];
                                animatorArr2[0] = ofFloat8;
                                animatorArr2[1] = ofFloat9;
                                animatorArr2[i11] = ofFloat10;
                                animatorArr2[3] = ofFloat11;
                                animatorSet5.playTogether(animatorArr2);
                                eq5Var.c.setInterpolator(v43Var3);
                                eq5Var.c.setDuration(300L);
                                eq5Var.c.setStartDelay(250L);
                                eq5Var.c.start();
                                u(true);
                                this.n.setVisibility(4);
                                this.a0.setAlpha(0.0f);
                                this.a0.setVisibility(8);
                                this.Z.setAlpha(0.0f);
                                this.Z.setVisibility(8);
                                hoc hocVar = this.o0;
                                if (hocVar != null) {
                                    hocVar.a(false, false);
                                }
                                this.M0.animate().alpha(0.0f).setDuration(250L).start();
                                break;
                            }
                            break;
                        case 12:
                            if (this.q0 != 12) {
                                this.G.b(xd6.M0(2131743053, null), true, z15);
                                break;
                            }
                            break;
                        case 13:
                            this.G.b(xd6.M0(2131742862, null), true, z15);
                            break;
                        case 14:
                            this.G.b(xd6.M0(2131742890, null), true, z15);
                            break;
                        case 15:
                            this.f0.setRetryMod(false);
                            if (sharedState != null) {
                                if (sharedState.isConference()) {
                                    this.G.b(xd6.M0(2131742942, null), false, z15);
                                    this.f0.setTranslationY(0.0f);
                                } else if (sharedState.isCallingVideo()) {
                                    this.G.b(xd6.M0(2131742941, null), false, z15);
                                    this.f0.setTranslationY(-hl.M(60.0f));
                                }
                                z = false;
                                z2 = false;
                                break;
                            }
                            this.G.b(xd6.M0(2131742944, null), false, z15);
                            this.f0.setTranslationY(0.0f);
                            z = false;
                            z2 = false;
                        case 16:
                            if (this.q0 != 16) {
                                this.G.b(xd6.M0(2131742889, null), true, z15);
                                break;
                            }
                            break;
                        case 17:
                            this.G.b(xd6.M0(2131743136, null), false, z15);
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
                    boolean z17 = this.m0 || this.n0;
                    if (sharedInstance != null) {
                        this.m0 = sharedInstance.getRemoteVideoState() == 2;
                        if (sharedInstance.getVideoState(false) != 2) {
                            z12 = true;
                            if (sharedInstance.getVideoState(false) != 1) {
                                z13 = false;
                                this.n0 = z13;
                                if (z13 && !this.U0) {
                                    this.U0 = z12;
                                }
                            }
                        } else {
                            z12 = true;
                        }
                        z13 = z12;
                        this.n0 = z13;
                        if (z13) {
                            this.U0 = z12;
                        }
                    }
                    if (z15) {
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
                        kqc kqcVar2 = this.d0;
                        if (z15) {
                            kqcVar2.animate().alpha(f3).setDuration(250L).start();
                        } else {
                            kqcVar2.animate().cancel();
                            this.d0.setAlpha(f3);
                        }
                        if (!this.d0.d.c.P && !this.I0) {
                            i = 0;
                            this.m0 = false;
                            if (!this.n0 || this.m0) {
                                this.w.setVisibility(4);
                            } else {
                                this.w.setVisibility(i);
                                kqc kqcVar3 = this.d0;
                                if (z15) {
                                    kqcVar3.animate().alpha(0.0f).setDuration(250L).start();
                                } else {
                                    kqcVar3.animate().cancel();
                                    this.d0.setAlpha(0.0f);
                                }
                            }
                            z3 = this.n0;
                            if (z3 || !this.m0) {
                                this.H0 = false;
                            }
                            z4 = (z3 || !this.H0 || hl.G1(this.b)) ? false : true;
                            o(z15, z17);
                            M = this.E.getTag() != null ? 0 : hl.M(135.0f) + hl.M(12.0f);
                            if (z15) {
                                this.f0.setVisibility(z14 ? 0 : 8);
                            } else {
                                if (z14 && this.f0.getTag() == null) {
                                    this.f0.animate().setListener(null).cancel();
                                    if (this.f0.getVisibility() == 8) {
                                        this.f0.setVisibility(0);
                                        this.f0.setAlpha(0.0f);
                                    }
                                    this.f0.animate().alpha(1.0f);
                                }
                                if (!z14 && this.f0.getTag() != null) {
                                    this.f0.animate().setListener(null).cancel();
                                    this.f0.animate().setListener(new doc(this, (byte) 9)).alpha(0.0f);
                                }
                            }
                            this.f0.setEnabled(z14);
                            this.f0.setTag(!z14 ? 1 : null);
                            this.u0.setLockOnScreen(this.J0);
                            z5 = this.p0 != 3 && (this.n0 || this.m0);
                            this.z0 = z5;
                            if (!z5 && !this.x0) {
                                r(true);
                            }
                            if (this.x0 && this.z0 && !this.R0 && sharedInstance != null) {
                                hl.e3(this.S0, 3000L);
                                this.R0 = true;
                            }
                            int i12 = this.p0;
                            boolean z18 = i12 == 11 && this.x0;
                            boolean z19 = (!z14 || i12 == 16 || i12 == 11 || i12 == 12 || i12 == 14 || i12 == 6 || !this.x0 || sharedInstance == null || (phoneCall2 = sharedInstance.privateCall) == null || !phoneCall2.conference_supported) ? false : true;
                            ImageView imageView = this.I;
                            if (z15) {
                                imageView.setVisibility(z18 ? 0 : 8);
                                this.I.setAlpha(z18 ? 1.0f : 0.0f);
                                this.J.setVisibility(z19 ? 0 : 8);
                                this.J.setAlpha(z19 ? 1.0f : 0.0f);
                                this.M0.setTranslationY((-hl.M(16.0f)) - (this.x0 ? hl.M(80.0f) : 0));
                            } else {
                                if (z18) {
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
                                if (z19) {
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
                                this.M0.animate().translationY((-hl.M(16.0f)) - (this.x0 ? hl.M(80.0f) : 0)).setDuration(150L).setInterpolator(v43.f).start();
                            }
                            i2 = this.p0;
                            if (i2 != 10 && i2 != 11) {
                                u(z15);
                            }
                            if (z2) {
                                this.G.e(z15);
                            }
                            this.G.d(z, z15);
                            if (this.E.getVisibility() == 0 && this.C0) {
                                M += hl.M(24.0f);
                                layout = this.U.getLayout();
                                if (layout != null && (lineCount = layout.getLineCount()) > 2) {
                                    M = dp1.h(lineCount, 2, hl.M(20.0f), M);
                                }
                            }
                            if (this.p0 == 11 && !this.n0 && !this.m0) {
                                M -= hl.M(24.0f);
                            }
                            if (!this.n0 || this.m0) {
                                M -= hl.M(60.0f);
                            }
                            if (z15) {
                                z6 = z17;
                                this.Y.setTranslationY(M);
                            } else {
                                if (this.C0 && (this.n0 || this.m0)) {
                                    ViewPropertyAnimator duration2 = this.Y.animate().setStartDelay(0L).alpha(0.0f).setDuration(150L);
                                    v43 v43Var4 = v43.f;
                                    duration2.setInterpolator(v43Var4).start();
                                    v43Var = v43Var4;
                                    z6 = z17;
                                } else {
                                    z6 = z17;
                                    ViewPropertyAnimator duration3 = this.Y.animate().setStartDelay(250L).alpha(1.0f).setDuration(150L);
                                    v43Var = v43.f;
                                    duration3.setInterpolator(v43Var).start();
                                }
                                if (M != this.v0) {
                                    this.Y.animate().setStartDelay(this.p0 == 11 ? 250L : 0L).translationY(M).setDuration(200L).setInterpolator(v43Var).start();
                                }
                            }
                            this.v0 = M;
                            boolean z20 = sharedInstance == null && sharedInstance.isScreencast();
                            int i13 = this.p0;
                            this.D0 = i13 == 11 && i13 != 17 && ((this.n0 && !z20) || this.m0);
                            if (sharedInstance != null) {
                                if (this.n0) {
                                    sharedInstance.sharedUIParams.tapToVideoTooltipWasShowed = true;
                                }
                                this.e0.setIsScreencast(sharedInstance.isScreencast());
                                this.e0.d.setMirror(sharedInstance.isFrontFaceCamera());
                                VideoSink videoSink2 = (!this.n0 || sharedInstance.isScreencast()) ? null : this.e0.d;
                                if (!this.l1 || (kqcVar = this.k1) == null) {
                                    if (z4) {
                                        videoSink = this.c0;
                                        sharedInstance.setSinks(videoSink2, videoSink);
                                        if (z15) {
                                            bpc bpcVar = this.M0;
                                            bpcVar.f = false;
                                            if (!bpcVar.e && bpcVar.getParent() != null) {
                                                TransitionManager.beginDelayedTransition(bpcVar, bpcVar.d);
                                            }
                                        }
                                        isMicMute = sharedInstance.isMicMute();
                                        bpc bpcVar2 = this.M0;
                                        if (isMicMute) {
                                            bpcVar2.c("self-muted");
                                        } else {
                                            bpcVar2.a(R.drawable.calls_mute_mini, xd6.M0(2131742930, null), "self-muted");
                                        }
                                        if ((!this.n0 || this.m0) && (((i3 = this.p0) == 3 || i3 == 5) && sharedInstance.getCallDuration() > 500)) {
                                            remoteAudioState = sharedInstance.getRemoteAudioState();
                                            bpc bpcVar3 = this.M0;
                                            if (remoteAudioState != 0) {
                                                i4 = 1;
                                                bpcVar3.a(R.drawable.calls_mute_mini, xd6.a0("VoipUserMicrophoneIsOff", null, 2131742871, bpcVar3.b(jfc.k(user, true))), "muted");
                                            } else {
                                                i4 = 1;
                                                bpcVar3.c("muted");
                                            }
                                            remoteVideoState = sharedInstance.getRemoteVideoState();
                                            bpc bpcVar4 = this.M0;
                                            if (remoteVideoState != 0) {
                                                Object[] objArr = new Object[i4];
                                                objArr[0] = bpcVar4.b(jfc.k(user, i4));
                                                bpcVar4.a(R.drawable.calls_camera_mini, xd6.a0("VoipUserCameraIsOff", null, 2131742872, objArr), MediaStreamTrack.VIDEO_TRACK_KIND);
                                            } else {
                                                bpcVar4.c(MediaStreamTrack.VIDEO_TRACK_KIND);
                                            }
                                        } else {
                                            int remoteAudioState2 = sharedInstance.getRemoteAudioState();
                                            bpc bpcVar5 = this.M0;
                                            if (remoteAudioState2 == 0) {
                                                bpcVar5.a(R.drawable.calls_mute_mini, xd6.a0("VoipUserMicrophoneIsOff", null, 2131742871, bpcVar5.b(jfc.k(user, true))), "muted");
                                            } else {
                                                bpcVar5.c("muted");
                                            }
                                            this.M0.c(MediaStreamTrack.VIDEO_TRACK_KIND);
                                        }
                                        if (this.M0.getChildCount() == 0 && this.m0 && (phoneCall = sharedInstance.privateCall) != null && !phoneCall.video) {
                                            sharedUIParams = sharedInstance.sharedUIParams;
                                            if (!sharedUIParams.tapToVideoTooltipWasShowed) {
                                                sharedUIParams.tapToVideoTooltipWasShowed = true;
                                                this.N0.setTranslationY(-((this.s.getMeasuredHeight() - this.j0.getY()) + hl.M(6.0f)));
                                                this.N0.p(0.0f, this.f.getX() + this.j0.getX() + hl.M(14.0f));
                                                this.N0.w();
                                                z10 = true;
                                                if (z15) {
                                                    bpc bpcVar6 = this.M0;
                                                    if (bpcVar6.f) {
                                                        bpcVar6.e = z10;
                                                        z11 = false;
                                                        hl.e3(new zoc(bpcVar6, null == true ? 1 : 0), 700L);
                                                    } else {
                                                        z11 = false;
                                                    }
                                                    bpcVar6.f = z11;
                                                }
                                            }
                                        }
                                        if (this.M0.getChildCount() != 0) {
                                            z10 = true;
                                            this.N0.f(true);
                                            if (z15) {
                                            }
                                        }
                                        z10 = true;
                                        if (z15) {
                                        }
                                    } else {
                                        kqcVar = this.d0;
                                    }
                                }
                                videoSink = kqcVar.d;
                                sharedInstance.setSinks(videoSink2, videoSink);
                                if (z15) {
                                }
                                isMicMute = sharedInstance.isMicMute();
                                bpc bpcVar22 = this.M0;
                                if (isMicMute) {
                                }
                                if (this.n0) {
                                }
                                remoteAudioState = sharedInstance.getRemoteAudioState();
                                bpc bpcVar32 = this.M0;
                                if (remoteAudioState != 0) {
                                }
                                remoteVideoState = sharedInstance.getRemoteVideoState();
                                bpc bpcVar42 = this.M0;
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
                                if (z15) {
                                }
                            }
                            childsHight = this.M0.getChildsHight();
                            vncVar = this.a0;
                            if (vncVar.getParent() == null && z15) {
                                vncVar.U = childsHight;
                            } else {
                                vncVar.U = childsHight;
                            }
                            vncVar2 = this.Z;
                            if (vncVar2.getParent() == null && z15) {
                                vncVar2.U = childsHight;
                            } else {
                                vncVar2.U = childsHight;
                            }
                            this.Z.setUiVisible(this.x0);
                            this.a0.setUiVisible(this.x0);
                            if (this.n0) {
                                z7 = true;
                                q(0, z15);
                            } else if (!this.m0 || this.H0) {
                                z7 = true;
                                q(1, z15);
                            } else {
                                q(2, z15);
                                z7 = true;
                            }
                            vnc vncVar3 = this.a0;
                            if (z4) {
                                if (vncVar3.getTag() != null) {
                                    this.a0.setIsActive(false);
                                    this.a0.animate().alpha(0.0f).scaleX(0.5f).scaleY(0.5f).setListener(new doc(this, (byte) 6)).setDuration(150L).setInterpolator(v43.f).start();
                                    this.a0.setTag(null);
                                }
                            } else if (vncVar3.getTag() == null) {
                                this.a0.setIsActive(z7);
                                if (this.a0.getVisibility() != 0) {
                                    this.a0.setVisibility(0);
                                    this.a0.setAlpha(0.0f);
                                    this.a0.setScaleX(0.5f);
                                    this.a0.setScaleY(0.5f);
                                }
                                this.a0.animate().setListener(null).cancel();
                                vnc vncVar4 = this.a0;
                                vncVar4.d0 = true;
                                vncVar4.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).setInterpolator(v43.f).setStartDelay(150L).withEndAction(new ync(this, (byte) 3)).start();
                                this.a0.setTag(1);
                            }
                            this.Z.a();
                            this.a0.a();
                            w();
                            if (this.p0 == 3) {
                                wqc wqcVar = this.x;
                                if (wqcVar.L && !wqcVar.E) {
                                    wqcVar.E = true;
                                    int M3 = hl.M(12.0f);
                                    wqcVar.G = M3;
                                    ValueAnimator ofInt = ValueAnimator.ofInt(0, M3);
                                    wqcVar.c = ofInt;
                                    ofInt.addUpdateListener(new vqc(wqcVar, (byte) 0));
                                    wqcVar.c.setInterpolator(v43.g);
                                    wqcVar.c.setDuration(200L);
                                    wqcVar.c.start();
                                }
                                this.E.a();
                                int i14 = this.w.W;
                                if (i14 != 2 && i14 != 3) {
                                    int[] iArr2 = new int[2];
                                    this.E.getLocationOnScreen(iArr2);
                                    z8 = true;
                                    this.w.b(hl.M(106.0f) + iArr2[0], hl.M(106.0f) + iArr2[1], this.q0 != -1);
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
                                    ync yncVar = this.T0;
                                    hl.r(yncVar);
                                    if (this.p0 == 3) {
                                        hl.e3(yncVar, 10000L);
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
                            ync yncVar2 = this.T0;
                            hl.r(yncVar2);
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
                    o(z15, z17);
                    if (this.E.getTag() != null) {
                    }
                    if (z15) {
                    }
                    this.f0.setEnabled(z14);
                    this.f0.setTag(!z14 ? 1 : null);
                    this.u0.setLockOnScreen(this.J0);
                    if (this.p0 != 3) {
                    }
                    this.z0 = z5;
                    if (!z5) {
                        r(true);
                    }
                    if (this.x0) {
                        hl.e3(this.S0, 3000L);
                        this.R0 = true;
                    }
                    int i122 = this.p0;
                    if (i122 == 11) {
                    }
                    if (!z14) {
                    }
                    ImageView imageView3 = this.I;
                    if (z15) {
                    }
                    i2 = this.p0;
                    if (i2 != 10) {
                        u(z15);
                    }
                    if (z2) {
                    }
                    this.G.d(z, z15);
                    if (this.E.getVisibility() == 0) {
                        M += hl.M(24.0f);
                        layout = this.U.getLayout();
                        if (layout != null) {
                            M = dp1.h(lineCount, 2, hl.M(20.0f), M);
                        }
                    }
                    if (this.p0 == 11) {
                        M -= hl.M(24.0f);
                    }
                    if (!this.n0) {
                    }
                    M -= hl.M(60.0f);
                    if (z15) {
                    }
                    this.v0 = M;
                    if (sharedInstance == null) {
                    }
                    int i132 = this.p0;
                    this.D0 = i132 == 11 && i132 != 17 && ((this.n0 && !z20) || this.m0);
                    if (sharedInstance != null) {
                    }
                    childsHight = this.M0.getChildsHight();
                    vncVar = this.a0;
                    if (vncVar.getParent() == null) {
                    }
                    vncVar.U = childsHight;
                    vncVar2 = this.Z;
                    if (vncVar2.getParent() == null) {
                    }
                    vncVar2.U = childsHight;
                    this.Z.setUiVisible(this.x0);
                    this.a0.setUiVisible(this.x0);
                    if (this.n0) {
                    }
                    vnc vncVar32 = this.a0;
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
                    ync yncVar22 = this.T0;
                    hl.r(yncVar22);
                    if (this.p0 == 3) {
                    }
                }
            }
            v(z15);
            if (this.p0 == 5) {
                z = this.s0;
                if (!z && this.q0 != 5) {
                    this.G.b(xd6.M0(2131743063, null), true, z15);
                }
                z14 = false;
                z2 = false;
                if (this.o0 == null) {
                }
            } else {
                z2 = true;
                this.s0 = true;
                z = false;
                z14 = false;
                if (this.o0 == null) {
                }
            }
        }
        z = false;
        z14 = false;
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

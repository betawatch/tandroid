// default package

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.app.KeyguardManager;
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
import org.webrtc.EglBase;
import org.webrtc.MediaStreamTrack;
import org.webrtc.RendererCommon;
import org.webrtc.VideoSink;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class mtf implements VoIPService.StateListener, ss7 {
    public static mtf p1;
    public boolean C0;
    public AnimatorSet D0;
    public boolean E0;
    public boolean F0;
    public boolean G0;
    public jr5 H;
    public boolean H0;
    public TextView I;
    public float I0;
    public evf J;
    public boolean J0;
    public bd K;
    public boolean K0;
    public ImageView L;
    public boolean L0;
    public ImageView M;
    public boolean M0;
    public int N;
    public long N0;
    public j51 O;
    public int P;
    public ztf P0;
    public qif Q;
    public xvf Q0;
    public ktf R;
    public xvf R0;
    public FrameLayout S;
    public ValueAnimator S0;
    public w8 T;
    public xp0 U;
    public boolean U0;
    public h7 V;
    public TextView W;
    public ky0 X;
    public boolean X0;
    public c54 Y;
    public float Y0;
    public float Z0;
    public final int a;
    public float a1;
    public Activity b;
    public ktf b0;
    public float b1;
    public final s8d c;
    public wsf c0;
    public float c1;
    public final s8d d;
    public wsf d0;
    public boolean d1;
    public ewf e;
    public boolean e0;
    public float e1;
    public ewf f;
    public due f0;
    public float f1;
    public hvf g0;
    public int g1;
    public ewf h;
    public hvf h0;
    public int h1;
    public q4 i0;
    public boolean j0;
    public boolean j1;
    public View k0;
    public boolean k1;
    public View l0;
    public ValueAnimator l1;
    public lsf m0;
    public boolean m1;
    public ltf n;
    public hvf n1;
    public boolean o1;
    public boolean p0;
    public boolean q0;
    public itf r0;
    public jtf s;
    public int s0;
    public int t0;
    public WindowInsets u0;
    public boolean v0;
    public wvf w;
    public float w0;
    public tvf x;
    public htf x0;
    public yvf y;
    public int y0;
    public AccessibilityManager z0;
    public final ksf r = new ksf();
    public final wf0[] Z = new wf0[4];
    public final Drawable[] a0 = new Drawable[4];
    public final Paint n0 = new Paint();
    public final Paint o0 = new Paint();
    public boolean A0 = true;
    public float B0 = 1.0f;
    public final ep O0 = new ep((int[]) null);
    public final fbb T0 = new fbb(this, 24);
    public final zsf V0 = new zsf(this, 12);
    public final zsf W0 = new zsf(this, 13);
    public float i1 = 1.0f;

    public mtf(int i) {
        this.a = i;
        this.c = gg7.w1(i).b2(Long.valueOf(zhf.h(i).e()));
        VoIPServiceState sharedState = VoIPService.getSharedState();
        if (sharedState == null) {
            return;
        }
        this.d = sharedState.getUser();
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().registerStateListener(this);
        }
        sharedState.isOutgoing();
        this.t0 = -1;
        this.s0 = sharedState.getCallState();
        ws7.e().b(this, ws7.X4);
        ws7.f(i).b(this, ws7.V4);
        ws7.e().b(this, ws7.r4);
        ws7.e().b(this, ws7.F2);
        ws7.e().b(this, ws7.P5);
    }

    public static void h(int[] iArr, int i) {
        mtf mtfVar = p1;
        if (mtfVar != null) {
            if (i == 101) {
                if (VoIPService.getSharedState() == null) {
                    mtfVar.x0.b();
                    return;
                }
                if (iArr.length > 0 && iArr[0] == 0) {
                    mtfVar.i(new doa((byte) 14));
                } else if (!mtfVar.b.shouldShowRequestPermissionRationale("android.permission.RECORD_AUDIO")) {
                    if (VoIPService.getSharedState() != null) {
                        VoIPService.getSharedState().declineIncomingCall();
                    }
                    pei.h(mtfVar.b, new zsf(mtfVar, (byte) 4), i);
                    return;
                }
            }
            if (i == 102) {
                if (VoIPService.getSharedState() == null) {
                    mtfVar.x0.b();
                } else {
                    if (iArr.length <= 0 || iArr[0] != 0) {
                        return;
                    }
                    mtfVar.t();
                }
            }
        }
    }

    public static void n(Activity activity, int i) {
        VoIPServiceState voIPServiceState;
        int size;
        mtf mtfVar = p1;
        if (mtfVar != null && mtfVar.x0.getParent() == null) {
            mtf mtfVar2 = p1;
            if (mtfVar2 != null) {
                mtfVar2.g0.d.e();
                p1.h0.d.e();
                p1.f0.e();
                htf htfVar = p1.x0;
                if (htfVar != null) {
                    htfVar.d();
                }
                p1.b();
            }
            p1 = null;
        }
        if (p1 != null || activity.isFinishing()) {
            return;
        }
        boolean z = duf.d() != null;
        if (VoIPService.getSharedState() == null || VoIPService.getSharedState().getUser() == null) {
            return;
        }
        mtf mtfVar3 = new mtf(i);
        mtfVar3.b = activity;
        p1 = mtfVar3;
        htf htfVar2 = new htf(activity, !z, mtfVar3);
        p1.M0 = ((KeyguardManager) activity.getSystemService("keyguard")).inKeyguardRestrictedInputMode();
        ((PowerManager) activity.getSystemService("power")).isInteractive();
        p1.getClass();
        htfVar2.setLockOnScreen(p1.M0);
        mtfVar3.x0 = htfVar2;
        ysf ysfVar = new ysf(mtfVar3, (byte) 3);
        WeakHashMap weakHashMap = fqf.a;
        xpf.i(htfVar2, ysfVar);
        ((WindowManager) activity.getSystemService("window")).addView(htfVar2, qvf.a());
        mtfVar3.w0 = ViewConfiguration.get(activity).getScaledTouchSlop();
        mtfVar3.z0 = (AccessibilityManager) activity.getSystemService(AccessibilityManager.class);
        jtf jtfVar = new jtf(mtfVar3, activity);
        jtfVar.setClipToPadding(false);
        jtfVar.setClipChildren(false);
        jtfVar.setBackgroundColor(-16777216);
        mtfVar3.x();
        mtfVar3.s = jtfVar;
        VoIPServiceState sharedState = VoIPService.getSharedState();
        boolean z2 = sharedState != null && sharedState.isConference();
        ksf ksfVar = mtfVar3.r;
        mtfVar3.w = new wvf(activity, z2, ksfVar);
        hvf hvfVar = new hvf(activity, false, true, false, false);
        mtfVar3.g0 = hvfVar;
        RendererCommon.ScalingType scalingType = RendererCommon.ScalingType.SCALE_ASPECT_FIT;
        hvfVar.d.setScalingType(scalingType);
        mtfVar3.g0.d.setEnableHardwareScaler(true);
        mtfVar3.g0.d.setRotateTextureWithScreen(true);
        mtfVar3.g0.e0 = (byte) 1;
        jtfVar.addView(mtfVar3.w, g2i.c(-1.0f, -1));
        s8d s8dVar = mtfVar3.d;
        tvf tvfVar = new tvf(activity, s8dVar, ksfVar);
        mtfVar3.x = tvfVar;
        jtfVar.addView(tvfVar, g2i.c(-1.0f, -1));
        yvf yvfVar = new yvf(activity);
        byte b = 2;
        if (a3i.e(512)) {
            int i2 = ave.a;
            Calendar calendar = Calendar.getInstance();
            voIPServiceState = sharedState;
            calendar.setTimeInMillis(System.currentTimeMillis());
            int i3 = calendar.get(2);
            int i4 = calendar.get(5);
            calendar.get(12);
            calendar.get(11);
            if ((i3 == 11 && i4 >= 24 && i4 <= 31) || (i3 == 0 && i4 == 1)) {
                yvfVar.a = new bra(0);
            }
        } else {
            voIPServiceState = sharedState;
        }
        mtfVar3.y = yvfVar;
        jtfVar.addView(yvfVar, g2i.c(220.0f, -1));
        jtfVar.addView(mtfVar3.g0);
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        new qf0(orientation, new int[]{-14994098, -14328963}).f(tq9.m0(1), new axe(mtfVar3, (byte) 1), 0L);
        wsf wsfVar = new wsf(activity);
        mtfVar3.c0 = wsfVar;
        wsfVar.setDelegate(new ysf(mtfVar3, b));
        mtfVar3.c0.d(1.0f, 1.0f);
        mtfVar3.e0 = true;
        hvf hvfVar2 = new hvf(activity, true, false);
        mtfVar3.h0 = hvfVar2;
        hvfVar2.d.setIsCamera(true);
        mtfVar3.h0.d.setUseCameraRotation(true);
        mtfVar3.c0.setOnTapListener(new atf(mtfVar3, (byte) 1));
        mtfVar3.h0.d.setMirror(true);
        mtfVar3.c0.addView(mtfVar3.h0);
        wsf wsfVar2 = new wsf(activity);
        mtfVar3.d0 = wsfVar2;
        wsfVar2.W = true;
        wsfVar2.c(true, false);
        due dueVar = new due(activity);
        mtfVar3.f0 = dueVar;
        dueVar.setEnableHardwareScaler(true);
        mtfVar3.f0.setIsCamera(false);
        mtfVar3.f0.setFpsReduction(30.0f);
        mtfVar3.f0.setScalingType(scalingType);
        mtfVar3.d0.addView(mtfVar3.f0, g2i.e(-1, -2, 17));
        mtfVar3.d0.setOnTapListener(new atf(mtfVar3, b));
        mtfVar3.d0.setVisibility(8);
        jtfVar.addView(mtfVar3.c0, g2i.c(-2.0f, -2));
        jtfVar.addView(mtfVar3.d0);
        View view = new View(activity);
        mtfVar3.k0 = view;
        view.setBackground(new GradientDrawable(orientation, new int[]{0, en2.p(-16777216, ws7.K1)}));
        jtfVar.addView(mtfVar3.k0, g2i.e(-1, ws7.p2, 80));
        View view2 = new View(activity);
        mtfVar3.l0 = view2;
        view2.setBackground(new GradientDrawable(orientation, new int[]{en2.p(-16777216, ws7.m1), 0}));
        jtfVar.addView(mtfVar3.l0, g2i.e(-1, ws7.p2, 48));
        ktf ktfVar = new ktf(mtfVar3, activity, (byte) 0);
        mtfVar3.R = ktfVar;
        ktfVar.setOrientation(0);
        mtfVar3.R.setPadding(0, 0, 0, pm.M(30.0f));
        mtfVar3.R.setClipToPadding(false);
        mtfVar3.R.setContentDescription(rf6.M0(2131742710, null));
        mtfVar3.R.setOnClickListener(new atf(mtfVar3, (byte) 3));
        mtfVar3.T = new w8(activity, ksfVar);
        FrameLayout frameLayout = new FrameLayout(activity);
        mtfVar3.S = frameLayout;
        frameLayout.addView(mtfVar3.T, g2i.d(-2, -2.0f, 3, 0.0f, 16.0f, 0.0f, 0.0f));
        mtfVar3.S.setVisibility(8);
        mtfVar3.S.setOnClickListener(new atf(mtfVar3, (byte) 4));
        h7 h7Var = new h7(activity, ksfVar);
        mtfVar3.V = h7Var;
        h7Var.setOrientation(1);
        TextView textView = new TextView(activity);
        mtfVar3.W = textView;
        textView.setText(rf6.M0(2131742899, null));
        mtfVar3.W.setTextSize(1, 15.0f);
        mtfVar3.W.setTypeface(pm.o());
        mtfVar3.W.setTextColor(-1);
        mtfVar3.W.setGravity(17);
        ky0 ky0Var = new ky0((byte) 9, activity, mtfVar3);
        mtfVar3.X = ky0Var;
        ky0Var.setTextSize(1, 15.0f);
        mtfVar3.X.setTextColor(-1);
        mtfVar3.X.setGravity(17);
        mtfVar3.X.setText(rf6.a0("CallEmojiKeyTooltip", null, 2131752570, TextUtils.ellipsize(iif.k(s8dVar, true), mtfVar3.X.getPaint(), pm.M(300.0f), TextUtils.TruncateAt.END)));
        mtfVar3.V.setVisibility(8);
        mtfVar3.V.addView(mtfVar3.W);
        mtfVar3.V.addView(mtfVar3.X, g2i.k(0.0f, 8.0f, 0.0f, 0.0f, -2, -2));
        mtfVar3.V.setPadding(pm.M(18.0f), pm.M(80.0f), pm.M(18.0f), pm.M(18.0f));
        int i5 = 0;
        while (i5 < 4) {
            wf0 wf0Var = new wf0(activity);
            wf0[] wf0VarArr = mtfVar3.Z;
            wf0VarArr[i5] = wf0Var;
            wf0VarArr[i5].getImageReceiver().V0 = true;
            mtfVar3.R.addView(wf0VarArr[i5], g2i.k(i5 == 0 ? 0.0f : 6.0f, 0.0f, 0.0f, 0.0f, 25, 25));
            i5++;
        }
        ktf ktfVar2 = new ktf(mtfVar3, activity, (byte) 1);
        mtfVar3.b0 = ktfVar2;
        ktfVar2.setOrientation(1);
        mtfVar3.b0.setFocusable(true);
        mtfVar3.b0.setFocusableInTouchMode(true);
        mtfVar3.H = new jr5(activity);
        nd0 nd0Var = new nd0((wue) null);
        nd0Var.p(s8dVar);
        jr5 jr5Var = mtfVar3.H;
        int i6 = mtfVar3.a;
        jr5Var.b.n(tq5.m(i6, 0, s8dVar), null, nd0Var, s8dVar);
        mtfVar3.H.setRoundRadius(pm.M(135.0f) / 2);
        TextView textView2 = new TextView(activity);
        mtfVar3.I = textView2;
        textView2.setTextSize(1, 28.0f);
        mtfVar3.I.setText(wx3.m(uv2.m(0, s8dVar.first_name, s8dVar.last_name), mtfVar3.I.getPaint().getFontMetricsInt(), false, null, 0));
        mtfVar3.I.setMaxLines(2);
        mtfVar3.I.setEllipsize(TextUtils.TruncateAt.END);
        mtfVar3.I.setTextColor(-1);
        mtfVar3.I.setGravity(1);
        mtfVar3.I.setImportantForAccessibility(2);
        mtfVar3.b0.addView(mtfVar3.I, g2i.t(-2, -2, 1, 8, 0, 8, 6));
        evf evfVar = new evf(activity);
        evfVar.a = new TextView[2];
        for (int i7 = 0; i7 < 2; i7++) {
            evfVar.a[i7] = new TextView(activity);
            evfVar.a[i7].setTextSize(1, 15.0f);
            evfVar.a[i7].setTextColor(-1);
            evfVar.a[i7].setGravity(1);
            evfVar.addView(evfVar.a[i7]);
        }
        FrameLayout frameLayout2 = new FrameLayout(activity);
        evfVar.c = frameLayout2;
        gt8 gt8Var = new gt8(evfVar, activity, ksfVar);
        gt8Var.setTextSize(1, 15.0f);
        gt8Var.setTextColor(-1);
        gt8Var.setGravity(1);
        gt8Var.setPadding(pm.M(12.0f), pm.M(2.0f), pm.M(12.0f), pm.M(2.0f));
        gt8Var.setText(rf6.M0(2131742625, null));
        frameLayout2.addView(gt8Var, g2i.d(-2, -2.0f, 1, 0.0f, 0.0f, 0.0f, 0.0f));
        frameLayout2.setVisibility(8);
        evfVar.addView(frameLayout2, g2i.d(-1, -2.0f, 0, 0.0f, 44.0f, 0.0f, 0.0f));
        TextView textView3 = new TextView(activity);
        evfVar.b = textView3;
        textView3.setTextSize(1, 15.0f);
        textView3.setTextColor(-1);
        textView3.setGravity(1);
        evfVar.addView(textView3, g2i.d(-1, -2.0f, 0, 0.0f, 22.0f, 0.0f, 0.0f));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(rf6.M0(2131742661, null));
        SpannableString spannableString = new SpannableString(".");
        spannableString.setSpan(new tsf(new View[]{textView3}), 0, 1, 33);
        spannableStringBuilder.append((CharSequence) spannableString);
        textView3.setText(spannableStringBuilder);
        textView3.setVisibility(8);
        ivf ivfVar = new ivf(activity);
        evfVar.d = ivfVar;
        evfVar.addView(ivfVar, g2i.c(-2.0f, -1));
        mtfVar3.J = evfVar;
        WeakHashMap weakHashMap2 = fqf.a;
        evfVar.setImportantForAccessibility(4);
        mtfVar3.b0.addView(mtfVar3.J, g2i.t(-2, -2, 1, 0, 0, 0, 6));
        if (voIPServiceState != null && voIPServiceState.getUser() != null && voIPServiceState.isConference() && voIPServiceState.getGroupCall() != null) {
            bd bdVar = new bd(activity, (byte) 12);
            mtfVar3.K = bdVar;
            long j = voIPServiceState.getUser().id;
            ArrayList<xyb> groupParticipants = voIPServiceState.getGroupParticipants();
            int i8 = voIPServiceState.getGroupCall().participants_count;
            ce0 ce0Var = (ce0) bdVar.c;
            if (groupParticipants != null) {
                size = groupParticipants.size();
            } else if (i8 <= 0) {
                bdVar.setVisibility(8);
                mtfVar3.b0.addView(mtfVar3.K, g2i.k(0.0f, 22.0f, 0.0f, 0.0f, -1, 30));
            } else {
                size = 0;
            }
            int max = Math.max(i8, size);
            int min = Math.min(3, groupParticipants == null ? 0 : groupParticipants.size());
            ce0Var.i(min);
            int i9 = 0;
            while (i9 < min) {
                ce0Var.j(i9, i6, gg7.w1(i6).f2(nth.n(groupParticipants.get(i9).peer)));
                i9++;
                j = j;
            }
            long j2 = j;
            ce0Var.a(false, true);
            if (max == 1 && (groupParticipants == null || groupParticipants.size() == 0 || (groupParticipants.size() == 1 && nth.n(groupParticipants.get(0).peer) == j2))) {
                bdVar.setVisibility(8);
            } else {
                bdVar.d = new ore(rf6.H(',', "Participants", max), 14.0f, pm.o());
                bdVar.setVisibility(0);
                bdVar.invalidate();
            }
            mtfVar3.b0.addView(mtfVar3.K, g2i.k(0.0f, 22.0f, 0.0f, 0.0f, -1, 30));
        }
        mtfVar3.b0.setClipChildren(false);
        mtfVar3.b0.setClipToPadding(false);
        mtfVar3.b0.setPadding(0, 0, 0, pm.M(15.0f));
        mtfVar3.Y = new c54(activity);
        mtfVar3.U = new xp0(activity, ksfVar);
        mtfVar3.Y.setAlpha(0.0f);
        mtfVar3.U.setVisibility(8);
        jtfVar.addView(mtfVar3.H, g2i.d(ws7.h3, 204.0f, 1, 0.0f, 93.0f, 0.0f, 0.0f));
        jtfVar.addView(mtfVar3.b0, g2i.d(-1, -2.0f, 0, 0.0f, 135.0f, 0.0f, 0.0f));
        jtfVar.addView(mtfVar3.S, g2i.d(-2, -2.0f, 1, 0.0f, 0.0f, 0.0f, 0.0f));
        jtfVar.addView(mtfVar3.V, g2i.d(ws7.a5, -2.0f, 49, 0.0f, 118.0f, 0.0f, 0.0f));
        jtfVar.addView(mtfVar3.R, g2i.d(-2, -2.0f, 1, 0.0f, 0.0f, 0.0f, 0.0f));
        jtfVar.addView(mtfVar3.Y, g2i.d(-1, 52.0f, 5, 0.0f, 0.0f, 0.0f, 0.0f));
        jtfVar.addView(mtfVar3.U, g2i.d(-1, -2.0f, 3, 0.0f, 380.0f, 0.0f, 0.0f));
        mtfVar3.m0 = new lsf(activity);
        mtfVar3.e = new ewf(activity, ksfVar);
        mtfVar3.f = new ewf(activity, ksfVar);
        mtfVar3.h = new ewf(activity, ksfVar);
        mtfVar3.n = new ltf(activity, 52.0f);
        mtfVar3.e.setTranslationY(pm.M(100.0f));
        mtfVar3.e.setScaleX(0.0f);
        mtfVar3.e.setScaleY(0.0f);
        mtfVar3.e.animate().setStartDelay(150L).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(250L).start();
        mtfVar3.f.setTranslationY(pm.M(100.0f));
        mtfVar3.f.setScaleX(0.0f);
        mtfVar3.f.setScaleY(0.0f);
        mtfVar3.f.animate().setStartDelay(166L).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(250L).start();
        mtfVar3.h.setTranslationY(pm.M(100.0f));
        mtfVar3.h.setScaleX(0.0f);
        mtfVar3.h.setScaleY(0.0f);
        mtfVar3.h.animate().setStartDelay(182L).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(250L).start();
        mtfVar3.n.setTranslationY(pm.M(100.0f));
        mtfVar3.n.setScaleX(0.0f);
        mtfVar3.n.setScaleY(0.0f);
        mtfVar3.n.animate().setStartDelay(198L).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(250L).start();
        mtfVar3.m0.addView(mtfVar3.e);
        mtfVar3.m0.addView(mtfVar3.f);
        mtfVar3.m0.addView(mtfVar3.h);
        mtfVar3.m0.addView(mtfVar3.n);
        q4 q4Var = new q4(activity);
        mtfVar3.i0 = q4Var;
        q4Var.setListener(new m59(mtfVar3, (byte) 24));
        mtfVar3.i0.setScaleX(1.15f);
        mtfVar3.i0.setScaleY(1.15f);
        jtfVar.addView(mtfVar3.m0, g2i.e(-1, -2, 80));
        float f = pm.S1() ? 100 : 27;
        jtfVar.addView(mtfVar3.i0, g2i.d(-1, 186.0f, 80, f, 0.0f, f, 0.0f));
        ImageView imageView = new ImageView(activity);
        mtfVar3.M = imageView;
        imageView.setBackground(ave.d0(en2.p(-1, 76), 1, -1));
        mtfVar3.M.setImageResource(R.drawable.msg_addcontact);
        mtfVar3.M.setPadding(pm.M(16.0f), pm.M(16.0f), pm.M(16.0f), pm.M(16.0f));
        jtfVar.addView(mtfVar3.M, g2i.e(56, 56, 53));
        u8i.a(mtfVar3.M);
        ImageView imageView2 = new ImageView(activity);
        mtfVar3.L = imageView2;
        imageView2.setBackground(ave.d0(en2.p(-1, 76), 1, -1));
        mtfVar3.L.setImageResource(R.drawable.msg_call_minimize_shadow);
        mtfVar3.L.setPadding(pm.M(16.0f), pm.M(16.0f), pm.M(16.0f), pm.M(16.0f));
        mtfVar3.L.setContentDescription(rf6.M0(2131753710, null));
        jtfVar.addView(mtfVar3.L, g2i.e(56, 56, 51));
        u8i.a(mtfVar3.L);
        byte b2 = 6;
        j51 j51Var = new j51(activity, b2);
        mtfVar3.O = j51Var;
        j51Var.setContentDescription(rf6.M0(2131742647, null));
        mtfVar3.O.setBackground(ave.d0(en2.p(-1, 76), 1, -1));
        mtfVar3.O.setPadding(pm.M(12.0f), pm.M(12.0f), pm.M(12.0f), pm.M(12.0f));
        jtfVar.addView(mtfVar3.O, g2i.d(56, 56.0f, 53, 0.0f, 56.0f, 0.0f, 0.0f));
        mtfVar3.O.setAlpha(0.0f);
        mtfVar3.O.setOnClickListener(new atf(mtfVar3, (byte) 5));
        mtfVar3.L.setOnClickListener(new atf(mtfVar3, b2));
        mtfVar3.M.setOnClickListener(new kpe(mtfVar3, activity, (byte) 16));
        if (mtfVar3.x0.b) {
            mtfVar3.L.setVisibility(8);
            mtfVar3.M.setVisibility(8);
        }
        ztf ztfVar = new ztf(activity);
        ztfVar.a = new HashMap();
        ztfVar.b = new ArrayList();
        ztfVar.c = new ArrayList();
        TextPaint textPaint = new TextPaint();
        ztfVar.r = textPaint;
        ztfVar.setOrientation(1);
        ztfVar.n = ksfVar;
        TransitionSet transitionSet = new TransitionSet();
        ztfVar.d = transitionSet;
        byte b3 = 5;
        transitionSet.addTransition(new Fade(2).setDuration(150L)).addTransition(new ChangeBounds().setDuration(200L)).addTransition(new j7(b3).setDuration(200L));
        transitionSet.setOrdering(0);
        textPaint.setTextSize(pm.M(14.0f));
        mtfVar3.P0 = ztfVar;
        ztfVar.setGravity(80);
        mtfVar3.P0.setOnViewsUpdated(new zsf(mtfVar3, b3));
        jtfVar.addView(mtfVar3.P0, g2i.d(-1, 200.0f, 80, 16.0f, 0.0f, 16.0f, 0.0f));
        xvf xvfVar = new xvf(activity, 3, ksfVar, true);
        xvfVar.r(true);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        xvfVar.O = alignment;
        xvfVar.d = -1L;
        xvfVar.u0 = new zsf(mtfVar3, b2);
        xvfVar.a0 = true;
        xvfVar.h = pm.M(320.0f);
        xvfVar.e = true;
        xvfVar.o(10.0f, 6.0f, 10.0f, 6.0f);
        xvfVar.s(8.0f);
        mtfVar3.Q0 = xvfVar;
        xvfVar.v(rf6.M0(2131743667, null));
        jtfVar.addView(mtfVar3.Q0, g2i.d(-2, -2.0f, 80, 19.0f, 0.0f, 19.0f, 0.0f));
        xvf xvfVar2 = new xvf(activity, 1, ksfVar, false);
        xvfVar2.r(true);
        xvfVar2.O = alignment;
        xvfVar2.d = 4000L;
        xvfVar2.a0 = true;
        xvfVar2.h = pm.M(320.0f);
        xvfVar2.e = true;
        xvfVar2.o(10.0f, 6.0f, 10.0f, 6.0f);
        xvfVar2.s(8.0f);
        mtfVar3.R0 = xvfVar2;
        xvfVar2.v(rf6.M0(2131742710, null));
        jtfVar.addView(mtfVar3.R0, g2i.d(-2, -2.0f, 1, 0.0f, 0.0f, 0.0f, 0.0f));
        mtfVar3.y();
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            if (!mtfVar3.X0) {
                znc zncVar = sharedInstance.privateCall;
                mtfVar3.X0 = zncVar != null && zncVar.video;
            }
            mtfVar3.f();
        }
        htfVar2.addView(jtfVar);
        if (z) {
            mtfVar3.I0 = 0.0f;
            mtfVar3.L0 = true;
            VoIPService sharedInstance2 = VoIPService.getSharedInstance();
            if (sharedInstance2 != null && sharedInstance2.getVideoState(false) == 2) {
                mtfVar3.g0.setStub(duf.d().s);
                mtfVar3.h0.setStub(duf.d().r);
            }
            mtfVar3.x0.setAlpha(0.0f);
            mtfVar3.y();
            mtfVar3.H0 = true;
            duf.W = true;
            if (duf.Y != null) {
                duf.X.getClass();
                throw null;
            }
            mtfVar3.O0.d();
            pm.i3(new zsf(mtfVar3, (byte) 11), 32L);
        } else {
            mtfVar3.I0 = 1.0f;
            mtfVar3.x();
        }
        euf.b();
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
        this.c0.animate().cancel();
        float f7 = duf.d().d.x + duf.d().I;
        float f8 = duf.d().d.y + duf.d().J;
        final float x = this.c0.getX();
        final float y = this.c0.getY();
        final float scaleX = this.c0.getScaleX();
        duf.X.getClass();
        final float measuredWidth2 = f7 - ((this.g0.getMeasuredWidth() - (this.g0.getMeasuredWidth() * 0.25f)) / 2.0f);
        final float measuredHeight2 = f8 - ((this.g0.getMeasuredHeight() - (this.g0.getMeasuredHeight() * 0.25f)) / 2.0f);
        boolean z4 = this.p0;
        wsf wsfVar = this.c0;
        final float f9 = 0.0f;
        if (z4) {
            int measuredWidth3 = wsfVar.getMeasuredWidth();
            if (!this.q0 || measuredWidth3 == 0) {
                c = 0;
                f5 = 0.0f;
                measuredWidth = 1.0f;
                f6 = 1.0f;
                z3 = false;
            } else {
                f5 = (this.x0.getMeasuredWidth() / measuredWidth3) * 0.25f * 0.4f;
                c = 0;
                measuredWidth = vp1.f(duf.d().f, 0.25f, 0.4f, (duf.d().f * 0.25f) + (f7 - ((this.c0.getMeasuredWidth() - (this.c0.getMeasuredWidth() * f5)) / 2.0f))) - pm.M(4.0f);
                f6 = vp1.f(duf.d().h, 0.25f, 0.4f, (duf.d().h * 0.25f) + (f8 - ((this.c0.getMeasuredHeight() - (this.c0.getMeasuredHeight() * f5)) / 2.0f))) - pm.M(4.0f);
                z3 = true;
            }
            float f10 = f5;
            measuredHeight = f6;
            z2 = z3;
            f = f10;
        } else {
            c = 0;
            measuredWidth = f7 - ((wsfVar.getMeasuredWidth() - (this.c0.getMeasuredWidth() * 0.25f)) / 2.0f);
            measuredHeight = f8 - ((this.c0.getMeasuredHeight() - (this.c0.getMeasuredHeight() * 0.25f)) / 2.0f);
            f = 0.25f;
            z2 = true;
        }
        final float f11 = measuredWidth;
        final float M = this.p0 ? pm.M(4.0f) : 0.0f;
        final float M2 = (pm.M(4.0f) * 1.0f) / f;
        if (this.p0) {
            duf.X.getClass();
        } else {
            f9 = 1.0f;
        }
        if (z) {
            if (z2) {
                this.c0.setScaleX(f);
                this.c0.setScaleY(f);
                this.c0.setTranslationX(f11);
                this.c0.setTranslationY(measuredHeight);
                this.c0.setCornerRadius(M2);
                this.c0.setAlpha(f9);
            }
            this.g0.setScaleX(0.25f);
            this.g0.setScaleY(0.25f);
            this.g0.setTranslationX(measuredWidth2);
            this.g0.setTranslationY(measuredHeight2);
            f2 = 0.25f;
            this.g0.setRoundCorners((pm.M(6.0f) * 1.0f) / 0.25f);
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
        this.I0 = z ? 0.0f : 1.0f;
        x();
        final float f12 = f2;
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: dtf
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float f13 = 1.0f - floatValue;
                mtf mtfVar = mtf.this;
                mtfVar.I0 = f13;
                mtfVar.x();
                if (z2) {
                    float f14 = (f * floatValue) + (scaleX * f13);
                    mtfVar.c0.setScaleX(f14);
                    mtfVar.c0.setScaleY(f14);
                    mtfVar.c0.setTranslationX((f11 * floatValue) + (x * f13));
                    mtfVar.c0.setTranslationY((measuredHeight * floatValue) + (y * f13));
                    mtfVar.c0.setCornerRadius((M2 * floatValue) + (M * f13));
                    mtfVar.c0.setAlpha((f9 * floatValue) + (1.0f * f13));
                }
                float f15 = (f12 * floatValue) + (1.0f * f13);
                mtfVar.g0.setScaleX(f15);
                mtfVar.g0.setScaleY(f15);
                float f16 = 0.0f * f13;
                float f17 = (measuredWidth2 * floatValue) + f16;
                float f18 = (measuredHeight2 * floatValue) + f16;
                mtfVar.g0.setTranslationX(f17);
                mtfVar.g0.setTranslationY(f18);
                mtfVar.g0.setRoundCorners(((pm.M(4.0f) * floatValue) * 1.0f) / f15);
                if (!mtfVar.c0.T) {
                    mtfVar.h0.d(false, floatValue);
                }
                mtfVar.x0.invalidate();
            }
        });
        return ofFloat;
    }

    public final void b() {
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().unregisterStateListener(this);
        }
        ws7.e().n(this, ws7.X4);
        ws7.f(this.a).n(this, ws7.V4);
        ws7.e().n(this, ws7.r4);
        ws7.e().n(this, ws7.F2);
        ws7.e().n(this, ws7.P5);
        qif qifVar = this.Q;
        if (qifVar != null) {
            qifVar.dismiss();
            this.Q = null;
        }
    }

    public final void c(boolean z) {
        ValueAnimator ofFloat;
        if (this.E0 && this.F0 != z && this.A0) {
            this.F0 = z;
            tvf tvfVar = this.x;
            byte b = 1;
            if (tvfVar.O && z != tvfVar.I) {
                tvfVar.I = z;
                float[] fArr = {1.0f, 0.0f};
                if (z) {
                    // fill-array-data instruction
                    fArr[0] = 0.0f;
                    fArr[1] = 1.0f;
                    ofFloat = ValueAnimator.ofFloat(fArr);
                } else {
                    ofFloat = ValueAnimator.ofFloat(fArr);
                }
                tvfVar.c = ofFloat;
                ofFloat.addUpdateListener(new svf(tvfVar, b));
                tvfVar.c.setInterpolator(t43.f);
                tvfVar.c.setDuration(200L);
                tvfVar.c.start();
            }
            if (z) {
                int i = oia.b1;
                if (i < 2) {
                    oia.b1 = i + 2;
                    SharedPreferences.Editor edit = gg7.g1().edit();
                    edit.putInt("callEncryptionHintDisplayedCount", oia.b1);
                    edit.apply();
                }
                this.R0.f(true);
                pm.r(this.V0);
                this.U0 = false;
                if (this.H.getVisibility() == 0) {
                    this.H.animate().setStartDelay(0L).translationY(pm.M(48.0f)).scaleY(0.1f).scaleX(0.1f).alpha(0.0f).setDuration(200L).setInterpolator(t43.f).start();
                }
                this.S.animate().setListener(null).cancel();
                this.S.setVisibility(0);
                this.S.setAlpha(0.0f);
                this.S.setScaleX(0.3f);
                this.S.setScaleY(0.3f);
                this.S.animate().alpha(1.0f).scaleY(1.0f).scaleX(1.0f).setDuration(340L).setInterpolator(t43.g).start();
                ViewPropertyAnimator translationY = this.R.animate().scaleX(1.72f).scaleY(1.72f).translationY(pm.M(140.0f));
                t43 t43Var = t43.f;
                qp8.u(translationY, t43Var, 400L);
                this.V.animate().setListener(null).cancel();
                this.V.setVisibility(0);
                this.V.setTranslationY(-pm.M(120.0f));
                this.V.setScaleX(0.7f);
                this.V.setScaleY(0.7f);
                this.V.setAlpha(0.0f);
                this.V.animate().alpha(1.0f).translationY(0.0f).scaleX(1.0f).scaleY(1.0f).setDuration(400L).setListener(new etf(this, (byte) 3)).setInterpolator(t43Var).start();
            } else {
                if (this.H.getVisibility() == 0) {
                    this.H.animate().setStartDelay(50L).translationY(0.0f).scaleX(1.0f).scaleY(1.0f).alpha(1.0f).setDuration(250L).setInterpolator(t43.f).start();
                }
                this.S.animate().setListener(null).cancel();
                ViewPropertyAnimator duration = this.S.animate().alpha(0.0f).scaleY(0.3f).scaleX(0.3f).setDuration(230L);
                t43 t43Var2 = t43.f;
                duration.setInterpolator(t43Var2).setListener(new ij4(this.S)).start();
                this.R.animate().scaleX(1.0f).scaleY(1.0f).translationY(0.0f).setInterpolator(t43Var2).setDuration(280L).start();
                this.V.animate().setListener(null).cancel();
                this.V.animate().alpha(0.0f).scaleY(0.7f).scaleX(0.7f).translationY(-pm.M(120.0f)).setListener(new etf(this, (byte) 4)).setDuration(250L).setInterpolator(t43Var2).start();
            }
            this.t0 = this.s0;
            y();
        }
    }

    public final void d() {
        this.x0.b();
    }

    @Override // ss7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ws7.V4) {
            if (this.s0 != 17 || VoIPService.getSharedInstance() == null) {
                return;
            }
            this.h0.d.e();
            this.g0.d.e();
            this.f0.e();
            f();
            VoIPService.getSharedInstance().registerStateListener(this);
            return;
        }
        if (i == ws7.r4) {
            v(true);
            return;
        }
        if (i == ws7.F2) {
            this.x0.b();
            return;
        }
        if (i == ws7.X4) {
            this.H.setAmplitude(((Float) objArr[0]).floatValue() * 15.0f);
            return;
        }
        if (i == ws7.P5) {
            boolean booleanValue = ((Boolean) objArr[0]).booleanValue();
            this.j0 = booleanValue;
            if (booleanValue) {
                this.H.b(true, true);
            }
        }
    }

    public final void e() {
        mtf mtfVar;
        byte b = 0;
        if (this.j1) {
            this.j1 = false;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
            this.l1 = ofFloat;
            mtfVar = this;
            ofFloat.addUpdateListener(new ov4(mtfVar, this.i1, this.b1, this.c1, (byte) 2));
            mtfVar.l1.addListener(new etf(mtfVar, b));
            mtfVar.l1.setDuration(350L);
            mtfVar.l1.setInterpolator(t43.f);
            mtfVar.l1.start();
        } else {
            mtfVar = this;
        }
        mtfVar.k1 = false;
        mtfVar.d1 = false;
    }

    public final void f() {
        this.h0.d.b(VideoCapturerDevice.getEglBase().getEglBaseContext(), new ftf(this));
        this.g0.d.c(VideoCapturerDevice.getEglBase().getEglBaseContext(), new gtf(this), EglBase.CONFIG_PLAIN, new otf());
        this.f0.b(VideoCapturerDevice.getEglBase().getEglBaseContext(), null);
    }

    public final void g() {
        if (this.J0 || this.H0) {
            return;
        }
        itf itfVar = this.r0;
        if (itfVar != null) {
            itfVar.a(false, false);
            return;
        }
        if (this.p0 && this.q0 && this.K0) {
            this.K0 = false;
            this.c0.setRelativePosition(this.d0);
            this.e0 = false;
            this.t0 = this.s0;
            y();
            return;
        }
        if (this.F0) {
            c(false);
            return;
        }
        if (this.V.getVisibility() == 8) {
            if (!this.G0 || VoIPService.getSharedInstance() == null || VoIPService.getSharedInstance().isConverting()) {
                this.x0.b();
                return;
            }
            if (this.J0 || p1 == null) {
                return;
            }
            byte b = 1;
            this.J0 = true;
            if (VoIPService.getSharedInstance() != null) {
                int measuredHeight = p1.x0.getMeasuredHeight();
                mtf mtfVar = p1;
                duf.f(mtfVar.b, mtfVar.a, mtfVar.x0.getMeasuredWidth(), measuredHeight, 1);
                WindowInsets windowInsets = p1.u0;
                if (windowInsets != null) {
                    duf.Z = windowInsets.getSystemWindowInsetTop();
                    p1.u0.getSystemWindowInsetBottom();
                }
            }
            if (duf.d() != null) {
                ViewPropertyAnimator duration = this.O.animate().alpha(0.0f).setDuration(150L);
                t43 t43Var = t43.f;
                duration.setInterpolator(t43Var).start();
                this.L.animate().alpha(0.0f).setDuration(150L).setInterpolator(t43Var).start();
                this.M.animate().alpha(0.0f).setDuration(150L).setInterpolator(t43Var).start();
                this.R.animate().alpha(0.0f).setDuration(150L).setInterpolator(t43Var).start();
                this.b0.animate().alpha(0.0f).setDuration(150L).setInterpolator(t43Var).start();
                this.m0.animate().alpha(0.0f).setDuration(350L).setInterpolator(t43Var).start();
                this.k0.animate().alpha(0.0f).setDuration(350L).setInterpolator(t43Var).start();
                this.l0.animate().alpha(0.0f).setDuration(350L).setInterpolator(t43Var).start();
                this.d0.animate().alpha(0.0f).setDuration(350L).setInterpolator(t43Var).start();
                this.P0.animate().alpha(0.0f).setDuration(350L).setInterpolator(t43Var).start();
                duf.W = true;
                this.H0 = true;
                ValueAnimator a = a(false);
                this.O0.d();
                a.addListener(new etf(this, b));
                a.setDuration(350L);
                a.setInterpolator(t43Var);
                a.start();
            }
        }
    }

    public final void i(Runnable runnable) {
        if (this.f.getVisibility() == 0) {
            this.i0.getLocationOnScreen(new int[2]);
            q4 q4Var = this.i0;
            ValueAnimator valueAnimator = q4Var.f0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                q4Var.f0 = null;
                q4Var.b0.stop();
            }
            runnable.run();
            return;
        }
        this.n.animate().cancel();
        this.e.animate().cancel();
        this.h.animate().cancel();
        this.f.animate().cancel();
        this.i0.getLocationOnScreen(new int[2]);
        q4 q4Var2 = this.i0;
        ValueAnimator valueAnimator2 = q4Var2.f0;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
            q4Var2.f0 = null;
            q4Var2.b0.stop();
        }
        this.n.c(R.drawable.calls_decline, -1, -1041108, 1.0f, true, rf6.M0(2131742819, null), false, false);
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
        final ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.i0.getLayoutParams();
        final int marginEnd = marginLayoutParams.getMarginEnd();
        final int M = pm.M(24.0f);
        final int M2 = pm.M(62.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: btf
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator3) {
                float floatValue = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                mtf mtfVar = mtf.this;
                mtfVar.i0.setTranslationY(M2 * floatValue);
                int i = (int) (marginEnd - ((r0 + M) * floatValue));
                ViewGroup.MarginLayoutParams marginLayoutParams2 = marginLayoutParams;
                marginLayoutParams2.leftMargin = i;
                marginLayoutParams2.rightMargin = i;
                mtfVar.i0.requestLayout();
            }
        });
        q4 q4Var3 = this.i0;
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(q4Var3, (Property<q4, Float>) View.SCALE_X, q4Var3.getScaleX(), 1.0f, 1.0f, 1.0f);
        q4 q4Var4 = this.i0;
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(q4Var4, (Property<q4, Float>) View.SCALE_Y, q4Var4.getScaleY(), 1.0f, 1.0f, 1.0f);
        q4 q4Var5 = this.i0;
        animatorSet.playTogether(ofFloat, ofFloat2, ofFloat3, ObjectAnimator.ofFloat(q4Var5, (Property<q4, Float>) View.ALPHA, q4Var5.getAlpha(), this.i0.getAlpha(), 0.0f, 0.0f));
        animatorSet.setDuration(400L);
        animatorSet.setInterpolator(new LinearInterpolator());
        animatorSet.addListener(new j68((Object) this, (Object) runnable, (byte) 25));
        animatorSet.start();
        pm.i3(new zsf(this, (byte) 7), 133L);
    }

    public final void j(ewf ewfVar, VoIPService voIPService) {
        if (!this.q0) {
            ewfVar.d(2, false, false);
            ewfVar.setOnBtnClickedListener(null);
            ewfVar.setEnabled(false);
        } else {
            ewfVar.setEnabled(true);
            if (voIPService.isFrontFaceCamera()) {
                ewfVar.d(2, !voIPService.isSwitchingCamera(), false);
            } else {
                ewfVar.d(2, voIPService.isSwitchingCamera(), false);
            }
            ewfVar.setOnBtnClickedListener(new da8((Object) this, (Object) voIPService, (Object) ewfVar, (byte) 19));
        }
    }

    public final void k(ewf ewfVar, VoIPService voIPService, boolean z) {
        ewfVar.d(1, voIPService.isMicMute(), false);
        wsf wsfVar = this.c0;
        boolean isMicMute = voIPService.isMicMute();
        ValueAnimator valueAnimator = wsfVar.j0;
        if (z) {
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(wsfVar.O, isMicMute ? 1.0f : 0.0f);
            wsfVar.j0 = ofFloat;
            ofFloat.addUpdateListener(wsfVar.k0);
            wsfVar.j0.setDuration(150L);
            wsfVar.j0.start();
        } else {
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            wsfVar.O = isMicMute ? 1.0f : 0.0f;
            wsfVar.invalidate();
        }
        ewfVar.setOnBtnClickedListener(new ysf(this, (byte) 4));
    }

    public final void l(final ewf ewfVar, final VoIPService voIPService) {
        VoipAudioManager voipAudioManager = VoipAudioManager.get();
        final int i = 0;
        if (voIPService.isBluetoothOn()) {
            ewfVar.d(4, false, false);
            i = 2;
        } else if (voipAudioManager.isSpeakerphoneOn()) {
            ewfVar.d(5, true, false);
        } else {
            ewfVar.d(5, false, false);
            i = 1;
        }
        ewfVar.setEnabled(true);
        ewfVar.setOnBtnClickedListener(new cwf() { // from class: ctf
            @Override // cwf
            public final void b(dwf dwfVar) {
                if (VoIPService.getSharedInstance() != null) {
                    mtf mtfVar = mtf.this;
                    pm.r(mtfVar.V0);
                    mtfVar.U0 = false;
                    VoIPService.getSharedInstance().toggleSpeakerphoneOrShowRouteSheet(mtfVar.b, false, Integer.valueOf(i));
                    mtfVar.l(ewfVar, voIPService);
                }
            }
        });
    }

    public final void m(ewf ewfVar, VoIPService voIPService, boolean z) {
        if (!((this.q0 || this.p0) ? true : voIPService.isVideoAvailable())) {
            ewfVar.d(3, true, false);
            ewfVar.setOnClickListener(null);
            ewfVar.setEnabled(false);
            return;
        }
        if (!this.q0) {
            ewfVar.d(3, true, z);
        } else if (voIPService.isScreencast()) {
            ewfVar.d(3, false, z);
        } else {
            ewfVar.d(3, false, z);
        }
        ewfVar.setOnBtnClickedListener(new ysf(this, (byte) 5));
        ewfVar.setEnabled(true);
    }

    public final void o(boolean z, boolean z2) {
        boolean z3 = (this.q0 || this.p0) ? false : true;
        jr5 jr5Var = this.H;
        byte b = 8;
        if (!z) {
            jr5Var.animate().setListener(null).cancel();
            this.H.setTranslationY(0.0f);
            this.H.setAlpha(1.0f);
            this.H.setScaleX(1.0f);
            this.H.setScaleY(1.0f);
            this.H.setVisibility(z3 ? 0 : 8);
        } else if (z3) {
            if (jr5Var.getTag() == null) {
                this.H.animate().setListener(null).cancel();
                this.H.setVisibility(0);
                if (!this.F0) {
                    jr5 jr5Var2 = this.H;
                    if (z2) {
                        jr5Var2.setAlpha(0.0f);
                        this.H.animate().alpha(1.0f).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(150L).setInterpolator(t43.f).start();
                    } else {
                        jr5Var2.setAlpha(0.0f);
                        this.H.setTranslationY(-pm.M(135.0f));
                        this.H.animate().alpha(1.0f).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(150L).setInterpolator(t43.f).start();
                    }
                } else if (z2) {
                    this.H.setAlpha(0.0f);
                    this.H.setTranslationY(pm.M(48.0f));
                    this.H.setScaleX(0.1f);
                    this.H.setScaleY(0.1f);
                }
            }
        } else if (jr5Var.getTag() != null) {
            this.H.animate().setListener(null).cancel();
            this.H.setTranslationY(0.0f);
            this.H.animate().alpha(0.0f).setDuration(150L).scaleX(0.1f).scaleY(0.1f).setInterpolator(t43.f).setListener(new etf(this, b)).start();
        }
        this.H.setTag(z3 ? 1 : null);
    }

    @Override // org.telegram.messenger.voip.VoIPService.StateListener
    public final void onAudioSettingsChanged() {
        u(true);
    }

    @Override // org.telegram.messenger.voip.VoIPService.StateListener
    public final void onCameraSwitch(boolean z) {
        this.t0 = this.s0;
        y();
    }

    @Override // org.telegram.messenger.voip.VoIPService.StateListener
    public final void onMediaStateUpdated(int i, int i2) {
        this.t0 = this.s0;
        if (i2 == 2 && !this.X0) {
            this.X0 = true;
        }
        euf.b();
        y();
    }

    @Override // org.telegram.messenger.voip.VoIPService.StateListener
    public final void onSignalBarsCountChanged(int i) {
        wvf wvfVar;
        if (i > 0) {
            this.m1 = true;
        }
        if (this.J == null || (wvfVar = this.w) == null) {
            return;
        }
        int i2 = wvfVar.c0;
        if ((i2 == 2 || i2 == 3) && this.m1) {
            pm.i3(new y9f(this, i, (byte) 5), 400L);
        }
    }

    @Override // org.telegram.messenger.voip.VoIPService.StateListener
    public final void onStateChanged(int i) {
        int i2 = this.s0;
        if (i2 != i) {
            this.t0 = i2;
            this.s0 = i;
            if (this.x0 != null) {
                y();
            }
        }
    }

    @Override // org.telegram.messenger.voip.VoIPService.StateListener
    public final void onVideoAvailableChange(boolean z) {
        this.t0 = this.s0;
        if (z && !this.X0) {
            this.X0 = true;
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
        h63Var.V = rf6.M0(2131742816, null);
        h63Var.X = charSequence;
        h63Var.p0 = rf6.M0(2131747363, null);
        h63Var.q0 = null;
        h63Var.show();
        for (int i = 0; i < 3; i++) {
            if (zArr[i] && (textView = (TextView) h63Var.d(-(i + 1))) != null) {
                bwe.X(textView, ave.k7, h63Var.m1);
            }
        }
        h63Var.setCanceledOnTouchOutside(true);
        h63Var.setOnDismissListener(new of8(this, (byte) 16));
    }

    public final void q(int i, boolean z) {
        AnimatorSet animatorSet;
        if (this.c0.getTag() == null || ((Integer) this.c0.getTag()).intValue() != 2) {
            this.c0.setUiVisible(this.A0);
        }
        if (!z && (animatorSet = this.D0) != null) {
            animatorSet.removeAllListeners();
            this.D0.cancel();
        }
        wsf wsfVar = this.c0;
        if (i != 0) {
            boolean z2 = (wsfVar.getTag() == null || ((Integer) this.c0.getTag()).intValue() == 0) ? false : z;
            wsf wsfVar2 = this.c0;
            if (!z) {
                wsfVar2.setVisibility(0);
            } else if (wsfVar2.getTag() != null && ((Integer) this.c0.getTag()).intValue() == 0) {
                if (this.c0.getVisibility() == 8) {
                    this.c0.setAlpha(0.0f);
                    this.c0.setScaleX(0.7f);
                    this.c0.setScaleY(0.7f);
                    this.c0.setVisibility(0);
                }
                AnimatorSet animatorSet2 = this.D0;
                if (animatorSet2 != null) {
                    animatorSet2.removeAllListeners();
                    this.D0.cancel();
                }
                AnimatorSet animatorSet3 = new AnimatorSet();
                animatorSet3.playTogether(ObjectAnimator.ofFloat(this.c0, (Property<wsf, Float>) View.ALPHA, 0.0f, 1.0f), ObjectAnimator.ofFloat(this.c0, (Property<wsf, Float>) View.SCALE_X, 0.7f, 1.0f), ObjectAnimator.ofFloat(this.c0, (Property<wsf, Float>) View.SCALE_Y, 0.7f, 1.0f));
                this.D0 = animatorSet3;
                animatorSet3.setDuration(150L).start();
            }
            if (this.c0.getTag() == null || ((Integer) this.c0.getTag()).intValue() != 2) {
                wsf wsfVar3 = this.c0;
                if (wsfVar3.H < 0.0f) {
                    wsfVar3.d(1.0f, 1.0f);
                    this.e0 = true;
                }
            }
            this.c0.c(i == 2, z2);
            this.e0 = i != 2;
        } else if (!z) {
            wsfVar.setVisibility(8);
        } else if (wsfVar.getTag() != null && ((Integer) this.c0.getTag()).intValue() != 0) {
            AnimatorSet animatorSet4 = this.D0;
            if (animatorSet4 != null) {
                animatorSet4.removeAllListeners();
                this.D0.cancel();
            }
            AnimatorSet animatorSet5 = new AnimatorSet();
            wsf wsfVar4 = this.c0;
            animatorSet5.playTogether(ObjectAnimator.ofFloat(wsfVar4, (Property<wsf, Float>) View.ALPHA, wsfVar4.getAlpha(), 0.0f));
            if (this.c0.getTag() != null && ((Integer) this.c0.getTag()).intValue() == 2) {
                wsf wsfVar5 = this.c0;
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(wsfVar5, (Property<wsf, Float>) View.SCALE_X, wsfVar5.getScaleX(), 0.7f);
                wsf wsfVar6 = this.c0;
                animatorSet5.playTogether(ofFloat, ObjectAnimator.ofFloat(wsfVar6, (Property<wsf, Float>) View.SCALE_Y, wsfVar6.getScaleX(), 0.7f));
            }
            this.D0 = animatorSet5;
            animatorSet5.addListener(new etf(this, (byte) 7));
            this.D0.setDuration(250L).setInterpolator(t43.f);
            this.D0.setStartDelay(50L);
            this.D0.start();
        }
        this.c0.setTag(Integer.valueOf(i));
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0263  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0287  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x026d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void r(boolean z) {
        int i;
        ValueAnimator valueAnimator = this.S0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        boolean z2 = this.A0;
        fbb fbbVar = this.T0;
        if (z) {
            if (!z2) {
                this.Q0.f(true);
                this.R0.f(true);
                ViewPropertyAnimator translationY = this.I.animate().alpha(1.0f).setDuration(150L).translationY(0.0f);
                t43 t43Var = t43.f;
                translationY.setInterpolator(t43Var).start();
                this.J.animate().alpha(1.0f).setDuration(150L).translationY(0.0f).setInterpolator(t43Var).start();
                this.O.animate().alpha(1.0f).translationY(0.0f).setDuration(150L).setInterpolator(t43Var).start();
                this.L.animate().alpha(1.0f).translationY(0.0f).setDuration(150L).setInterpolator(t43Var).start();
                this.M.animate().alpha(1.0f).translationY(0.0f).setDuration(150L).setInterpolator(t43Var).start();
                this.R.animate().alpha(1.0f).translationY(0.0f).setDuration(150L).setInterpolator(t43Var).start();
                this.m0.animate().alpha(1.0f).translationY(0.0f).setDuration(150L).setInterpolator(t43Var).start();
                this.k0.animate().alpha(1.0f).setDuration(150L).setInterpolator(t43Var).start();
                this.l0.animate().alpha(1.0f).setDuration(150L).setInterpolator(t43Var).start();
                ValueAnimator ofFloat = ValueAnimator.ofFloat(this.B0, 1.0f);
                this.S0 = ofFloat;
                ofFloat.addUpdateListener(fbbVar);
                this.S0.setDuration(150L).setInterpolator(t43Var);
                this.S0.start();
                this.m0.setEnabled(true);
            }
        } else if (z2) {
            ViewPropertyAnimator duration = this.O.animate().alpha(0.0f).translationY(-pm.M(10.0f)).setDuration(150L);
            t43 t43Var2 = t43.f;
            duration.setInterpolator(t43Var2).start();
            this.L.animate().alpha(0.0f).translationY(-pm.M(10.0f)).setDuration(150L).setInterpolator(t43Var2).start();
            this.M.animate().alpha(0.0f).translationY(-pm.M(10.0f)).setDuration(150L).setInterpolator(t43Var2).start();
            this.R.animate().alpha(0.0f).translationY(-pm.M(10.0f)).setDuration(150L).setInterpolator(t43Var2).start();
            this.I.animate().alpha(0.0f).setDuration(150L).translationY(-pm.M(10.0f)).setInterpolator(t43Var2).start();
            this.J.animate().alpha(0.0f).setDuration(150L).translationY(-pm.M(10.0f)).setInterpolator(t43Var2).start();
            this.m0.animate().alpha(0.0f).translationY(pm.M(10.0f)).setDuration(150L).setInterpolator(t43Var2).start();
            this.k0.animate().alpha(0.0f).setDuration(150L).setInterpolator(t43Var2).start();
            this.l0.animate().alpha(0.0f).setDuration(150L).setInterpolator(t43Var2).start();
            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(this.B0, 0.0f);
            this.S0 = ofFloat2;
            ofFloat2.addUpdateListener(fbbVar);
            this.S0.setDuration(150L).setInterpolator(t43Var2);
            this.S0.start();
            pm.r(this.V0);
            this.U0 = false;
            this.m0.setEnabled(false);
            this.R0.f(true);
            i = ws7.f2;
            this.A0 = z;
            htf htfVar = this.x0;
            if (z) {
                htfVar.setSystemUiVisibility(htfVar.getSystemUiVisibility() | 4);
            } else {
                htfVar.setSystemUiVisibility(htfVar.getSystemUiVisibility() & (-5));
            }
            this.P0.animate().translationY((-pm.M(16.0f)) - (this.A0 ? pm.M(80.0f) : 0)).setDuration(150L).setStartDelay(i).setInterpolator(t43.f).start();
        }
        i = 0;
        this.A0 = z;
        htf htfVar2 = this.x0;
        if (z) {
        }
        this.P0.animate().translationY((-pm.M(16.0f)) - (this.A0 ? pm.M(80.0f) : 0)).setDuration(150L).setStartDelay(i).setInterpolator(t43.f).start();
    }

    public final void s() {
        if (VoIPService.getSharedInstance() != null) {
            zsf zsfVar = this.V0;
            pm.r(zsfVar);
            this.U0 = false;
            if (this.C0 && this.A0) {
                pm.i3(zsfVar, 3000L);
                this.U0 = true;
            }
        }
    }

    public final void t() {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            if (this.z0.isTouchExplorationEnabled()) {
                this.s.announceForAccessibility(!this.q0 ? rf6.M0(2131754727, null) : rf6.M0(2131754728, null));
            }
            if (this.q0) {
                this.h0.c();
                sharedInstance.setVideoState(false, 0);
                sharedInstance.clearCamera();
                this.t0 = this.s0;
                y();
                return;
            }
            if (this.r0 == null) {
                sharedInstance.createCaptureDevice(false);
                if (!sharedInstance.isFrontFaceCamera()) {
                    sharedInstance.switchCamera();
                }
                this.x0.setLockOnScreen(true);
                this.f.getLocationOnScreen(new int[2]);
                itf itfVar = new itf(this, this.s.getContext(), r0[0], r0[1]);
                this.r0 = itfVar;
                WindowInsets windowInsets = this.u0;
                if (windowInsets != null) {
                    itfVar.setBottomPadding(windowInsets.getSystemWindowInsetBottom());
                }
                this.s.addView(this.r0);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void u(boolean z) {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            if (z) {
                TransitionSet transitionSet = new TransitionSet();
                Transition duration = new j7((byte) 4).setDuration(250L);
                t43 t43Var = t43.f;
                transitionSet.addTransition(duration.setInterpolator(t43Var)).addTransition(new ChangeBounds().setDuration(250L).setInterpolator(t43Var));
                transitionSet.excludeChildren(kvf.class, true);
                transitionSet.excludeChildren(ewf.class, true);
                TransitionManager.beginDelayedTransition(this.m0, transitionSet);
            }
            int i = this.s0;
            if (i == 11) {
                this.e.setVisibility(8);
                this.f.setVisibility(8);
                this.h.setVisibility(8);
                this.n.setVisibility(8);
                return;
            }
            int i2 = 0;
            if (i == 15 || i == 17) {
                znc zncVar = sharedInstance.privateCall;
                if (zncVar != null && zncVar.video && i == 15) {
                    if (sharedInstance.isScreencast() || !(this.q0 || this.p0)) {
                        l(this.e, sharedInstance);
                        this.O.animate().alpha(0.0f).start();
                    } else {
                        j(this.e, sharedInstance);
                        if (this.A0) {
                            this.O.animate().alpha(1.0f).start();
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
                if (p1 == null) {
                    return;
                }
                if (sharedInstance.isScreencast() || !(this.q0 || this.p0)) {
                    l(this.e, sharedInstance);
                    this.O.setTag(null);
                    this.O.animate().alpha(0.0f).start();
                } else {
                    j(this.e, sharedInstance);
                    if (this.A0) {
                        this.O.setTag(1);
                        this.O.animate().alpha(1.0f).start();
                    }
                }
                m(this.f, sharedInstance, false);
                k(this.h, sharedInstance, z);
                this.n.c(R.drawable.calls_decline, -1, -1041108, 1.0f, true, rf6.M0(2131742819, null), false, z);
                this.n.setOnClickListener(new atf(this, null == true ? 1 : 0));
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
                this.n.J = i2;
            }
            w();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0158  */
    /* JADX WARN: Type inference failed for: r0v17, types: [wf0] */
    /* JADX WARN: Type inference failed for: r0v18, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r0v19 */
    /* JADX WARN: Type inference failed for: r0v20, types: [en] */
    /* JADX WARN: Type inference failed for: r0v35 */
    /* JADX WARN: Type inference failed for: r2v19, types: [wf0] */
    /* JADX WARN: Type inference failed for: r2v20, types: [wf0] */
    /* JADX WARN: Type inference failed for: r2v3, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r2v5, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r2v6, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r2v7, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r2v8, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r2v9, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r3v12, types: [int] */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v25 */
    /* JADX WARN: Type inference failed for: r6v0, types: [wf0[]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void v(boolean z) {
        VoIPService sharedInstance;
        byte[] bArr;
        ?? r6;
        Drawable[] drawableArr;
        boolean z2;
        vm vmVar;
        String[] strArr;
        TLRPC.Document document;
        ?? r0;
        int i;
        if (this.E0 || (sharedInstance = VoIPService.getSharedInstance()) == null) {
            return;
        }
        boolean z3 = false;
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byteArrayOutputStream.write(sharedInstance.getEncryptionKey());
            byteArrayOutputStream.write(sharedInstance.getGA());
            bArr = byteArrayOutputStream.toByteArray();
        } catch (Exception e) {
            qe4.g(e, false);
            bArr = null;
        }
        if (bArr != null) {
            String[] emojifyForCall = EncryptionKeyEmojifier.emojifyForCall(Utilities.o(bArr.length, bArr, 0));
            int i2 = 0;
            while (true) {
                r6 = this.Z;
                drawableArr = this.a0;
                if (i2 >= 4) {
                    break;
                }
                wx3.k(emojifyForCall[i2]);
                sx3 g = wx3.g(emojifyForCall[i2]);
                if (g != null) {
                    g.setBounds(z3 ? 1 : 0, z3 ? 1 : 0, pm.M(40.0f), pm.M(40.0f));
                    g.b();
                    int[] iArr = new int[1];
                    TextPaint textPaint = new TextPaint(1);
                    textPaint.setTextSize(pm.M(28.0f));
                    CharSequence m = wx3.m(emojifyForCall[i2], textPaint.getFontMetricsInt(), z3, iArr, z3 ? 1 : 0);
                    boolean z4 = m instanceof Spannable;
                    int i3 = this.a;
                    if (z4) {
                        Spannable spannable = (Spannable) m;
                        tx3[] tx3VarArr = (tx3[]) spannable.getSpans(z3 ? 1 : 0, spannable.length(), tx3.class);
                        pn[] pnVarArr = (pn[]) spannable.getSpans(z3 ? 1 : 0, spannable.length(), pn.class);
                        if (tx3VarArr != null) {
                            if ((iArr[z3 ? 1 : 0] - tx3VarArr.length) - (pnVarArr == null ? z3 ? 1 : 0 : pnVarArr.length) <= 0) {
                                int length = tx3VarArr.length;
                                int i4 = z3 ? 1 : 0;
                                ?? r3 = z3;
                                while (i4 < length) {
                                    tx3 tx3Var = tx3VarArr[i4];
                                    c7c c7cVar = new c7c();
                                    c7cVar.short_name = "StaticEmoji";
                                    dpd n0 = cw6.e0(i3).n0(c7cVar, Integer.valueOf((int) r3), false, true, new pk9(this, (byte) 28));
                                    if (n0 != null) {
                                        String replace = tx3Var.d.replace("️", "");
                                        ArrayList<TLRPC.Document> arrayList = n0.documents;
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
                                            if (TextUtils.equals(z77.W(document, null, null).replace("️", ""), replace)) {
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
                            if ((drawable instanceof en) && ((en) drawable).h() == document.id) {
                                r0 = (en) drawableArr[i2];
                            } else {
                                en enVar = new en(21, i3, document);
                                drawableArr[i2] = enVar;
                                r0 = enVar;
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
                if (drawable2 instanceof sx3) {
                    z2 = ((sx3) drawable2).a();
                } else {
                    if ((drawable2 instanceof en) && (vmVar = ((en) drawable2).k) != null) {
                        Drawable drawable3 = vmVar.e0;
                        if (!(drawable3 instanceof sx3) || ((sx3) drawable3).a()) {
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
                this.E0 = true;
                for (int i8 = 0; i8 < 4; i8++) {
                    if (r6[i8].getVisibility() != 0) {
                        r6[i8].setVisibility(0);
                        if (z) {
                            r6[i8].setAlpha(0.0f);
                            r6[i8].setScaleX(0.0f);
                            r6[i8].setScaleY(0.0f);
                            qp8.u(r6[i8].animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f), t43.k, 250L);
                        }
                    }
                }
                this.R0.postDelayed(new zsf(this, (byte) 9), 1000L);
            }
        }
    }

    public final void w() {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance == null) {
            return;
        }
        int i = sharedInstance.isBluetoothOn() ? R.drawable.calls_bluetooth : VoipAudioManager.get().isSpeakerphoneOn() ? R.drawable.calls_speaker : sharedInstance.isHeadsetPlugged() ? R.drawable.calls_menu_headset : R.drawable.calls_menu_phone;
        int i2 = this.N;
        j51 j51Var = this.O;
        if (i2 != i) {
            pm.Q3(j51Var, i);
        } else {
            j51Var.setImageResource(i);
        }
        this.N = i;
    }

    public final void x() {
        this.n0.setColor(en2.p(-16777216, (int) (this.B0 * 102.0f * this.I0)));
        this.o0.setColor(en2.p(-16777216, (int) (127.5f * this.I0)));
        jtf jtfVar = this.s;
        if (jtfVar != null) {
            jtfVar.invalidate();
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:128:0x083a  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0914  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0968  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0642  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x0a07  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x0a4c  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x0a6d  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x0b36  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x0b87  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x0b7f  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x0aa7  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x0acf  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x0aee  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x0ac1  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x0a79  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x0bd4  */
    /* JADX WARN: Removed duplicated region for block: B:280:0x0bf2  */
    /* JADX WARN: Removed duplicated region for block: B:288:0x0cb9  */
    /* JADX WARN: Removed duplicated region for block: B:303:0x0d30  */
    /* JADX WARN: Removed duplicated region for block: B:308:0x0d4b A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:313:0x0d56  */
    /* JADX WARN: Removed duplicated region for block: B:316:0x0d5d  */
    /* JADX WARN: Removed duplicated region for block: B:321:0x0d8a  */
    /* JADX WARN: Removed duplicated region for block: B:324:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:325:0x0d6f  */
    /* JADX WARN: Removed duplicated region for block: B:331:0x0c69  */
    /* JADX WARN: Removed duplicated region for block: B:335:0x0be7  */
    /* JADX WARN: Removed duplicated region for block: B:343:0x09db  */
    /* JADX WARN: Removed duplicated region for block: B:356:0x08c7  */
    /* JADX WARN: Removed duplicated region for block: B:379:0x07bc  */
    /* JADX WARN: Removed duplicated region for block: B:381:0x0746  */
    /* JADX WARN: Removed duplicated region for block: B:392:0x072d  */
    /* JADX WARN: Removed duplicated region for block: B:401:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x072b  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x073a  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x07b5  */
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
        wsf wsfVar;
        wsf wsfVar2;
        boolean z6;
        boolean z7;
        boolean z8;
        hvf hvfVar;
        VideoSink videoSink;
        boolean isMicMute;
        int i3;
        int remoteAudioState;
        s8d s8dVar;
        int i4;
        int remoteVideoState;
        boolean z9;
        znc zncVar;
        VoIPService.SharedUIParams sharedUIParams;
        long j;
        t43 t43Var;
        Layout layout;
        int lineCount;
        float f;
        float f2;
        znc zncVar2;
        float f3;
        boolean z10;
        boolean z11;
        TextView textView;
        byte b;
        if (this.J0 || this.H0) {
            return;
        }
        boolean z12 = true;
        z12 = true;
        boolean z13 = this.t0 != -1;
        VoIPServiceState sharedState = VoIPService.getSharedState();
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        int i5 = this.s0;
        s8d s8dVar2 = this.d;
        int i6 = 2;
        if (i5 == 1 || i5 == 2) {
            this.J.b(rf6.M0(2131742827, null), true, z13);
        } else {
            if (i5 != 3) {
                if (i5 == 4) {
                    this.J.b(rf6.M0(2131742816, null), false, z13);
                    VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                    String lastError = sharedInstance2 != null ? sharedInstance2.getLastError() : Instance.ERROR_UNKNOWN;
                    if (TextUtils.equals(lastError, Instance.ERROR_UNKNOWN)) {
                        pm.i3(new zsf(this, (byte) 2), 1000L);
                    } else if (TextUtils.equals(lastError, Instance.ERROR_INCOMPATIBLE)) {
                        p(pm.X2(rf6.a0("VoipPeerIncompatible", null, 2131742671, uv2.m(0, s8dVar2.first_name, s8dVar2.last_name))));
                    } else if (TextUtils.equals(lastError, Instance.ERROR_PEER_OUTDATED)) {
                        if (this.X0) {
                            String a0 = rf6.a0("VoipPeerVideoOutdated", null, 2131742669, iif.k(s8dVar2, true));
                            boolean[] zArr = new boolean[1];
                            h63 h63Var = new h63(0, null, this.b);
                            boolean[] zArr2 = new boolean[3];
                            h63Var.V = rf6.M0(2131742816, null);
                            h63Var.X = pm.X2(a0);
                            String M0 = rf6.M0(2131752532, null);
                            ysf ysfVar = new ysf(this, (byte) 1);
                            h63Var.r0 = M0;
                            h63Var.s0 = ysfVar;
                            String M02 = rf6.M0(2131742668, null);
                            zs9 zs9Var = new zs9((Object) this, (Object) zArr, (byte) 29);
                            h63Var.p0 = M02;
                            h63Var.q0 = zs9Var;
                            h63Var.show();
                            for (int i7 = 0; i7 < 3; i7++) {
                                if (zArr2[i7] && (textView = (TextView) h63Var.d(-(i7 + 1))) != null) {
                                    bwe.X(textView, ave.k7, h63Var.m1);
                                }
                            }
                            h63Var.setCanceledOnTouchOutside(true);
                            h63Var.setOnDismissListener(new ah(this, zArr, (byte) 17));
                        } else {
                            p(pm.X2(rf6.a0("VoipPeerOutdated", null, 2131742670, iif.k(s8dVar2, true))));
                        }
                    } else if (TextUtils.equals(lastError, Instance.ERROR_PRIVACY)) {
                        p(pm.X2(rf6.a0(null, null, 2131752549, uv2.m(0, s8dVar2.first_name, s8dVar2.last_name))));
                        sk.i0(this.b, this.a, s8dVar2.id);
                    } else if (TextUtils.equals(lastError, Instance.ERROR_AUDIO_IO)) {
                        p("Error initializing audio hardware");
                    } else if (TextUtils.equals(lastError, Instance.ERROR_LOCALIZED)) {
                        this.x0.b();
                    } else if (TextUtils.equals(lastError, Instance.ERROR_CONNECTION_SERVICE)) {
                        p(rf6.M0(2131742818, null));
                    } else {
                        pm.i3(new zsf(this, (byte) 1), 1000L);
                    }
                } else if (i5 != 5) {
                    switch (i5) {
                        case 11:
                            boolean z14 = sharedInstance != null && sharedInstance.hasRate();
                            this.h0.c();
                            if (!z14 || this.J0) {
                                pm.i3(new zsf(this, (byte) 0), 200L);
                                break;
                            } else {
                                if (this.A0) {
                                    int[] iArr = new int[2];
                                    int i8 = pm.q.x;
                                    this.n.getLocationOnScreen(iArr);
                                    int measuredWidth = ((i8 - iArr[0]) - ((this.n.getMeasuredWidth() - pm.M(52.0f)) / 2)) - pm.M(52.0f);
                                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.Y.getLayoutParams();
                                    marginLayoutParams.rightMargin = measuredWidth;
                                    marginLayoutParams.leftMargin = measuredWidth;
                                    this.Y.setTranslationY(iArr[1]);
                                    this.Y.setAlpha(1.0f);
                                    this.Y.setLayoutParams(marginLayoutParams);
                                    this.m0.animate().alpha(0.0f).setDuration(80L).start();
                                    pm.i3(new psf(this, sharedInstance, true ? (byte) 1 : (byte) 0), 2L);
                                    b = 0;
                                } else {
                                    this.m0.setVisibility(8);
                                    FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.Y.getLayoutParams();
                                    layoutParams.rightMargin = pm.M(18.0f);
                                    layoutParams.leftMargin = pm.M(18.0f);
                                    int M2 = pm.M(36.0f);
                                    layoutParams.bottomMargin = M2;
                                    WindowInsets windowInsets = this.u0;
                                    if (windowInsets != null) {
                                        layoutParams.bottomMargin = windowInsets.getSystemWindowInsetBottom() + M2;
                                    }
                                    layoutParams.gravity = 80;
                                    this.Y.setLayoutParams(layoutParams);
                                    this.Y.animate().alpha(1.0f).setDuration(250L).start();
                                    b = 0;
                                    this.Y.a(new xsf(this, sharedInstance, b), false);
                                }
                                this.U.setVisibility(b);
                                xp0 xp0Var = this.U;
                                ysf ysfVar2 = new ysf(this, b);
                                q79[] q79VarArr = (q79[]) xp0Var.d;
                                xp0Var.e = ysfVar2;
                                o2a o2aVar = (o2a) xp0Var.c;
                                o2aVar.setVisibility(b);
                                ((FrameLayout) xp0Var.b).setVisibility(b);
                                AnimatorSet animatorSet = new AnimatorSet();
                                Property property = View.ALPHA;
                                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(o2aVar, (Property<o2a, Float>) property, 0.0f, 1.0f);
                                Property property2 = View.SCALE_X;
                                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(o2aVar, (Property<o2a, Float>) property2, 0.7f, 1.0f);
                                Property property3 = View.SCALE_Y;
                                ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(o2aVar, (Property<o2a, Float>) property3, 0.7f, 1.0f);
                                float f4 = 0.0f;
                                Property property4 = View.TRANSLATION_Y;
                                animatorSet.playTogether(ofFloat, ofFloat2, ofFloat3, ObjectAnimator.ofFloat(o2aVar, (Property<o2a, Float>) property4, pm.M(24.0f), 0.0f));
                                animatorSet.setInterpolator(t43.f);
                                animatorSet.setDuration(250L);
                                int i9 = 0;
                                while (i9 < q79VarArr.length) {
                                    AnimatorSet animatorSet2 = new AnimatorSet();
                                    q79VarArr[i9].setAlpha(f4);
                                    float[] fArr = new float[i6];
                                    // fill-array-data instruction
                                    fArr[0] = 0.0f;
                                    fArr[1] = 1.0f;
                                    ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(q79VarArr[i9], (Property<q79, Float>) property, fArr);
                                    float[] fArr2 = new float[i6];
                                    // fill-array-data instruction
                                    fArr2[0] = 0.3f;
                                    fArr2[1] = 1.0f;
                                    ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(q79VarArr[i9], (Property<q79, Float>) property2, fArr2);
                                    AnimatorSet animatorSet3 = animatorSet;
                                    float[] fArr3 = new float[i6];
                                    // fill-array-data instruction
                                    fArr3[0] = 0.3f;
                                    fArr3[1] = 1.0f;
                                    ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat(q79VarArr[i9], (Property<q79, Float>) property3, fArr3);
                                    q79 q79Var = q79VarArr[i9];
                                    Property property5 = property3;
                                    float[] fArr4 = new float[i6];
                                    fArr4[0] = pm.M(30.0f);
                                    fArr4[1] = 0.0f;
                                    ObjectAnimator ofFloat7 = ObjectAnimator.ofFloat(q79Var, (Property<q79, Float>) property4, fArr4);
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
                                if (this.F0) {
                                    this.F0 = false;
                                    ViewPropertyAnimator duration = this.S.animate().alpha(0.0f).scaleY(0.3f).scaleX(0.3f).setDuration(250L);
                                    t43 t43Var2 = t43.f;
                                    duration.setInterpolator(t43Var2).setListener(new ij4(this.S)).start();
                                    this.R.animate().scaleX(1.0f).scaleY(1.0f).translationY(0.0f).setInterpolator(t43Var2).setDuration(250L).start();
                                    this.V.animate().alpha(0.0f).scaleY(0.7f).scaleX(0.7f).translationY(-pm.M(120.0f)).setListener(new ij4(this.S)).setDuration(250L).setInterpolator(t43Var2).start();
                                }
                                for (wf0 wf0Var : this.Z) {
                                    wf0Var.animate().alpha(0.0f).scaleX(0.0f).scaleY(0.0f).setInterpolator(t43.f).setDuration(250L).start();
                                }
                                this.I.animate().alpha(0.0f).setDuration(70L).setListener(new etf(this, (byte) 5)).start();
                                ViewPropertyAnimator alpha = this.O.animate().alpha(0.0f);
                                t43 t43Var3 = t43.f;
                                qp8.u(alpha, t43Var3, 250L);
                                this.O.setVisibility(8);
                                this.J.d(false, true);
                                this.J.c(false);
                                ivf ivfVar = this.J.d;
                                ivfVar.n = true;
                                ivfVar.invalidate();
                                jr5 jr5Var = this.H;
                                jr5Var.setShowWaves(false);
                                AnimatorSet animatorSet4 = jr5Var.c;
                                if (animatorSet4 != null) {
                                    animatorSet4.cancel();
                                }
                                AnimatorSet animatorSet5 = new AnimatorSet();
                                jr5Var.c = animatorSet5;
                                Property property6 = View.ALPHA;
                                float[] fArr5 = new float[i11];
                                fArr5[0] = jr5Var.getAlpha();
                                fArr5[1] = 1.0f;
                                ObjectAnimator ofFloat8 = ObjectAnimator.ofFloat(jr5Var, (Property<jr5, Float>) property6, fArr5);
                                Property property7 = View.TRANSLATION_Y;
                                float[] fArr6 = new float[i11];
                                fArr6[0] = jr5Var.getTranslationY();
                                fArr6[1] = -pm.M(24.0f);
                                ObjectAnimator ofFloat9 = ObjectAnimator.ofFloat(jr5Var, (Property<jr5, Float>) property7, fArr6);
                                Property property8 = View.SCALE_X;
                                float[] fArr7 = new float[3];
                                fArr7[0] = jr5Var.getScaleX();
                                fArr7[1] = 0.9f;
                                fArr7[i11] = 1.0f;
                                ObjectAnimator ofFloat10 = ObjectAnimator.ofFloat(jr5Var, (Property<jr5, Float>) property8, fArr7);
                                Property property9 = View.SCALE_Y;
                                float[] fArr8 = new float[3];
                                fArr8[0] = jr5Var.getScaleY();
                                fArr8[1] = 0.9f;
                                fArr8[i11] = 1.0f;
                                ObjectAnimator ofFloat11 = ObjectAnimator.ofFloat(jr5Var, (Property<jr5, Float>) property9, fArr8);
                                Animator[] animatorArr2 = new Animator[4];
                                animatorArr2[0] = ofFloat8;
                                animatorArr2[1] = ofFloat9;
                                animatorArr2[i11] = ofFloat10;
                                animatorArr2[3] = ofFloat11;
                                animatorSet5.playTogether(animatorArr2);
                                jr5Var.c.setInterpolator(t43Var3);
                                jr5Var.c.setDuration(300L);
                                jr5Var.c.setStartDelay(250L);
                                jr5Var.c.start();
                                u(true);
                                this.n.setVisibility(4);
                                this.d0.setAlpha(0.0f);
                                this.d0.setVisibility(8);
                                this.c0.setAlpha(0.0f);
                                this.c0.setVisibility(8);
                                itf itfVar = this.r0;
                                if (itfVar != null) {
                                    itfVar.a(false, false);
                                }
                                this.P0.animate().alpha(0.0f).setDuration(250L).start();
                                break;
                            }
                            break;
                        case 12:
                            if (this.t0 != 12) {
                                this.J.b(rf6.M0(2131742817, null), true, z13);
                                break;
                            }
                            break;
                        case 13:
                            this.J.b(rf6.M0(2131742626, null), true, z13);
                            break;
                        case 14:
                            this.J.b(rf6.M0(2131742654, null), true, z13);
                            break;
                        case 15:
                            this.i0.setRetryMod(false);
                            if (sharedState != null) {
                                if (sharedState.isConference()) {
                                    this.J.b(rf6.M0(2131742706, null), false, z13);
                                    this.i0.setTranslationY(0.0f);
                                } else if (sharedState.isCallingVideo()) {
                                    this.J.b(rf6.M0(2131742705, null), false, z13);
                                    this.i0.setTranslationY(-pm.M(60.0f));
                                }
                                z = false;
                                z2 = false;
                                break;
                            }
                            this.J.b(rf6.M0(2131742708, null), false, z13);
                            this.i0.setTranslationY(0.0f);
                            z = false;
                            z2 = false;
                        case 16:
                            if (this.t0 != 16) {
                                this.J.b(rf6.M0(2131742653, null), true, z13);
                                break;
                            }
                            break;
                        case 17:
                            this.J.b(rf6.M0(2131742900, null), false, z13);
                            this.i0.setRetryMod(true);
                            this.q0 = false;
                            this.p0 = false;
                            z = false;
                            z2 = false;
                            break;
                    }
                    if (this.r0 == null) {
                        return;
                    }
                    boolean z15 = this.p0 || this.q0;
                    if (sharedInstance != null) {
                        this.p0 = sharedInstance.getRemoteVideoState() == 2;
                        if (sharedInstance.getVideoState(false) != 2) {
                            z10 = true;
                            if (sharedInstance.getVideoState(false) != 1) {
                                z11 = false;
                                this.q0 = z11;
                                if (z11 && !this.X0) {
                                    this.X0 = z10;
                                }
                            }
                        } else {
                            z10 = true;
                        }
                        z11 = z10;
                        this.q0 = z11;
                        if (z11) {
                            this.X0 = z10;
                        }
                    }
                    if (z13) {
                        this.c0.b();
                        this.d0.b();
                    }
                    if (this.p0) {
                        if (this.H0) {
                            f3 = 1.0f;
                        } else {
                            f3 = 1.0f;
                            this.w.setAlpha(1.0f);
                        }
                        hvf hvfVar2 = this.g0;
                        if (z13) {
                            hvfVar2.animate().alpha(f3).setDuration(250L).start();
                        } else {
                            hvfVar2.animate().cancel();
                            this.g0.setAlpha(f3);
                        }
                        if (!this.g0.d.c.S && !this.L0) {
                            i = 0;
                            this.p0 = false;
                            if (!this.q0 || this.p0) {
                                this.w.setVisibility(4);
                            } else {
                                this.w.setVisibility(i);
                                hvf hvfVar3 = this.g0;
                                if (z13) {
                                    hvfVar3.animate().alpha(0.0f).setDuration(250L).start();
                                } else {
                                    hvfVar3.animate().cancel();
                                    this.g0.setAlpha(0.0f);
                                }
                            }
                            z3 = this.q0;
                            if (z3 || !this.p0) {
                                this.K0 = false;
                            }
                            z4 = (z3 || !this.K0 || pm.J1(this.b)) ? false : true;
                            o(z13, z15);
                            M = this.H.getTag() != null ? 0 : pm.M(135.0f) + pm.M(12.0f);
                            if (z13) {
                                this.i0.setVisibility(z12 ? 0 : 8);
                            } else {
                                if (z12 && this.i0.getTag() == null) {
                                    this.i0.animate().setListener(null).cancel();
                                    if (this.i0.getVisibility() == 8) {
                                        this.i0.setVisibility(0);
                                        this.i0.setAlpha(0.0f);
                                    }
                                    this.i0.animate().alpha(1.0f);
                                }
                                if (!z12 && this.i0.getTag() != null) {
                                    this.i0.animate().setListener(null).cancel();
                                    this.i0.animate().setListener(new etf(this, (byte) 9)).alpha(0.0f);
                                }
                            }
                            this.i0.setEnabled(z12);
                            this.i0.setTag(!z12 ? 1 : null);
                            this.x0.setLockOnScreen(this.M0);
                            z5 = this.s0 != 3 && (this.q0 || this.p0);
                            this.C0 = z5;
                            if (!z5 && !this.A0) {
                                r(true);
                            }
                            if (this.A0 && this.C0 && !this.U0 && sharedInstance != null) {
                                pm.i3(this.V0, 3000L);
                                this.U0 = true;
                            }
                            int i12 = this.s0;
                            boolean z16 = i12 == 11 && this.A0;
                            boolean z17 = (!z12 || i12 == 16 || i12 == 11 || i12 == 12 || i12 == 14 || i12 == 6 || !this.A0 || sharedInstance == null || (zncVar2 = sharedInstance.privateCall) == null || !zncVar2.conference_supported) ? false : true;
                            ImageView imageView = this.L;
                            if (z13) {
                                imageView.setVisibility(z16 ? 0 : 8);
                                this.L.setAlpha(z16 ? 1.0f : 0.0f);
                                this.M.setVisibility(z17 ? 0 : 8);
                                this.M.setAlpha(z17 ? 1.0f : 0.0f);
                                this.P0.setTranslationY((-pm.M(16.0f)) - (this.A0 ? pm.M(80.0f) : 0));
                            } else {
                                if (z16) {
                                    imageView.animate().alpha(1.0f).start();
                                } else {
                                    if (imageView.getVisibility() != 0) {
                                        this.L.setVisibility(0);
                                        f = 0.0f;
                                        this.L.setAlpha(0.0f);
                                    } else {
                                        f = 0.0f;
                                    }
                                    this.L.animate().alpha(f).start();
                                }
                                ImageView imageView2 = this.M;
                                if (z17) {
                                    imageView2.animate().alpha(1.0f).start();
                                } else {
                                    if (imageView2.getVisibility() != 0) {
                                        this.M.setVisibility(0);
                                        f2 = 0.0f;
                                        this.M.setAlpha(0.0f);
                                    } else {
                                        f2 = 0.0f;
                                    }
                                    this.M.animate().alpha(f2).start();
                                }
                                this.P0.animate().translationY((-pm.M(16.0f)) - (this.A0 ? pm.M(80.0f) : 0)).setDuration(150L).setInterpolator(t43.f).start();
                            }
                            i2 = this.s0;
                            if (i2 != 10 && i2 != 11) {
                                u(z13);
                            }
                            if (z2) {
                                this.J.e(z13);
                            }
                            this.J.d(z, z13);
                            if (this.H.getVisibility() == 0 && this.F0) {
                                M += pm.M(24.0f);
                                layout = this.X.getLayout();
                                if (layout != null && (lineCount = layout.getLineCount()) > 2) {
                                    M = vp1.i(lineCount, 2, pm.M(20.0f), M);
                                }
                            }
                            if (this.s0 == 11 && !this.q0 && !this.p0) {
                                M -= pm.M(24.0f);
                            }
                            if (!this.q0 || this.p0) {
                                M -= pm.M(60.0f);
                            }
                            if (z13) {
                                this.b0.setTranslationY(M);
                            } else {
                                if (this.F0 && (this.q0 || this.p0)) {
                                    ViewPropertyAnimator duration2 = this.b0.animate().setStartDelay(0L).alpha(0.0f).setDuration(150L);
                                    t43Var = t43.f;
                                    duration2.setInterpolator(t43Var).start();
                                    j = 250;
                                } else {
                                    j = 250;
                                    ViewPropertyAnimator duration3 = this.b0.animate().setStartDelay(250L).alpha(1.0f).setDuration(150L);
                                    t43Var = t43.f;
                                    duration3.setInterpolator(t43Var).start();
                                }
                                if (M != this.y0) {
                                    ViewPropertyAnimator animate = this.b0.animate();
                                    if (this.s0 != 11) {
                                        j = 0;
                                    }
                                    animate.setStartDelay(j).translationY(M).setDuration(200L).setInterpolator(t43Var).start();
                                }
                            }
                            this.y0 = M;
                            boolean z18 = sharedInstance == null && sharedInstance.isScreencast();
                            int i13 = this.s0;
                            this.G0 = i13 == 11 && i13 != 17 && ((this.q0 && !z18) || this.p0);
                            if (sharedInstance != null) {
                                if (this.q0) {
                                    sharedInstance.sharedUIParams.tapToVideoTooltipWasShowed = true;
                                }
                                this.h0.setIsScreencast(sharedInstance.isScreencast());
                                this.h0.d.setMirror(sharedInstance.isFrontFaceCamera());
                                VideoSink videoSink2 = (!this.q0 || sharedInstance.isScreencast()) ? null : this.h0.d;
                                if (!this.o1 || (hvfVar = this.n1) == null) {
                                    if (z4) {
                                        videoSink = this.f0;
                                        sharedInstance.setSinks(videoSink2, videoSink);
                                        if (z13) {
                                            ztf ztfVar = this.P0;
                                            ztfVar.f = false;
                                            if (!ztfVar.e && ztfVar.getParent() != null) {
                                                TransitionManager.beginDelayedTransition(ztfVar, ztfVar.d);
                                            }
                                        }
                                        isMicMute = sharedInstance.isMicMute();
                                        ztf ztfVar2 = this.P0;
                                        if (isMicMute) {
                                            ztfVar2.c("self-muted");
                                        } else {
                                            ztfVar2.a(R.drawable.calls_mute_mini, rf6.M0(2131742694, null), "self-muted");
                                        }
                                        if ((!this.q0 || this.p0) && (((i3 = this.s0) == 3 || i3 == 5) && sharedInstance.getCallDuration() > 500)) {
                                            remoteAudioState = sharedInstance.getRemoteAudioState();
                                            ztf ztfVar3 = this.P0;
                                            if (remoteAudioState != 0) {
                                                s8dVar = s8dVar2;
                                                i4 = 1;
                                                ztfVar3.a(R.drawable.calls_mute_mini, rf6.a0("VoipUserMicrophoneIsOff", null, 2131742635, ztfVar3.b(iif.k(s8dVar, true))), "muted");
                                            } else {
                                                s8dVar = s8dVar2;
                                                i4 = 1;
                                                ztfVar3.c("muted");
                                            }
                                            remoteVideoState = sharedInstance.getRemoteVideoState();
                                            ztf ztfVar4 = this.P0;
                                            if (remoteVideoState != 0) {
                                                Object[] objArr = new Object[i4];
                                                objArr[0] = ztfVar4.b(iif.k(s8dVar, i4));
                                                ztfVar4.a(R.drawable.calls_camera_mini, rf6.a0("VoipUserCameraIsOff", null, 2131742636, objArr), MediaStreamTrack.VIDEO_TRACK_KIND);
                                            } else {
                                                ztfVar4.c(MediaStreamTrack.VIDEO_TRACK_KIND);
                                            }
                                        } else {
                                            int remoteAudioState2 = sharedInstance.getRemoteAudioState();
                                            ztf ztfVar5 = this.P0;
                                            if (remoteAudioState2 == 0) {
                                                ztfVar5.a(R.drawable.calls_mute_mini, rf6.a0("VoipUserMicrophoneIsOff", null, 2131742635, ztfVar5.b(iif.k(s8dVar2, true))), "muted");
                                            } else {
                                                ztfVar5.c("muted");
                                            }
                                            this.P0.c(MediaStreamTrack.VIDEO_TRACK_KIND);
                                        }
                                        if (this.P0.getChildCount() == 0 && this.p0 && (zncVar = sharedInstance.privateCall) != null && !zncVar.video) {
                                            sharedUIParams = sharedInstance.sharedUIParams;
                                            if (!sharedUIParams.tapToVideoTooltipWasShowed) {
                                                sharedUIParams.tapToVideoTooltipWasShowed = true;
                                                this.Q0.setTranslationY(-((this.s.getMeasuredHeight() - this.m0.getY()) + pm.M(6.0f)));
                                                this.Q0.q(0.0f, this.f.getX() + this.m0.getX() + pm.M(14.0f));
                                                this.Q0.y();
                                                z9 = true;
                                                if (z13) {
                                                    ztf ztfVar6 = this.P0;
                                                    if (ztfVar6.f) {
                                                        ztfVar6.e = z9;
                                                        pm.i3(new tof(ztfVar6, (byte) 8), 700L);
                                                    }
                                                    ztfVar6.f = false;
                                                }
                                            }
                                        }
                                        if (this.P0.getChildCount() != 0) {
                                            z9 = true;
                                            this.Q0.f(true);
                                            if (z13) {
                                            }
                                        }
                                        z9 = true;
                                        if (z13) {
                                        }
                                    } else {
                                        hvfVar = this.g0;
                                    }
                                }
                                videoSink = hvfVar.d;
                                sharedInstance.setSinks(videoSink2, videoSink);
                                if (z13) {
                                }
                                isMicMute = sharedInstance.isMicMute();
                                ztf ztfVar22 = this.P0;
                                if (isMicMute) {
                                }
                                if (this.q0) {
                                }
                                remoteAudioState = sharedInstance.getRemoteAudioState();
                                ztf ztfVar32 = this.P0;
                                if (remoteAudioState != 0) {
                                }
                                remoteVideoState = sharedInstance.getRemoteVideoState();
                                ztf ztfVar42 = this.P0;
                                if (remoteVideoState != 0) {
                                }
                                if (this.P0.getChildCount() == 0) {
                                    sharedUIParams = sharedInstance.sharedUIParams;
                                    if (!sharedUIParams.tapToVideoTooltipWasShowed) {
                                    }
                                }
                                if (this.P0.getChildCount() != 0) {
                                }
                                z9 = true;
                                if (z13) {
                                }
                            }
                            childsHight = this.P0.getChildsHight();
                            wsfVar = this.d0;
                            if (wsfVar.getParent() == null && z13) {
                                wsfVar.a0 = childsHight;
                            } else {
                                wsfVar.a0 = childsHight;
                            }
                            wsfVar2 = this.c0;
                            if (wsfVar2.getParent() == null && z13) {
                                wsfVar2.a0 = childsHight;
                            } else {
                                wsfVar2.a0 = childsHight;
                            }
                            this.c0.setUiVisible(this.A0);
                            this.d0.setUiVisible(this.A0);
                            if (this.q0) {
                                z6 = true;
                                q(0, z13);
                            } else if (!this.p0 || this.K0) {
                                z6 = true;
                                q(1, z13);
                            } else {
                                q(2, z13);
                                z6 = true;
                            }
                            wsf wsfVar3 = this.d0;
                            if (z4) {
                                if (wsfVar3.getTag() != null) {
                                    this.d0.setIsActive(false);
                                    this.d0.animate().alpha(0.0f).scaleX(0.5f).scaleY(0.5f).setListener(new etf(this, (byte) 6)).setDuration(150L).setInterpolator(t43.f).start();
                                    this.d0.setTag(null);
                                }
                            } else if (wsfVar3.getTag() == null) {
                                this.d0.setIsActive(z6);
                                if (this.d0.getVisibility() != 0) {
                                    this.d0.setVisibility(0);
                                    this.d0.setAlpha(0.0f);
                                    this.d0.setScaleX(0.5f);
                                    this.d0.setScaleY(0.5f);
                                }
                                this.d0.animate().setListener(null).cancel();
                                wsf wsfVar4 = this.d0;
                                wsfVar4.g0 = true;
                                wsfVar4.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).setInterpolator(t43.f).setStartDelay(150L).withEndAction(new zsf(this, (byte) 3)).start();
                                this.d0.setTag(1);
                            }
                            this.c0.a();
                            this.d0.a();
                            w();
                            if (this.s0 == 3) {
                                tvf tvfVar = this.x;
                                if (tvfVar.O && !tvfVar.H) {
                                    tvfVar.H = true;
                                    int M3 = pm.M(12.0f);
                                    tvfVar.J = M3;
                                    ValueAnimator ofInt = ValueAnimator.ofInt(0, M3);
                                    tvfVar.c = ofInt;
                                    ofInt.addUpdateListener(new svf(tvfVar, (byte) 0));
                                    tvfVar.c.setInterpolator(t43.g);
                                    tvfVar.c.setDuration(200L);
                                    tvfVar.c.start();
                                }
                                this.H.a();
                                int i14 = this.w.c0;
                                if (i14 != 2 && i14 != 3) {
                                    int[] iArr2 = new int[2];
                                    this.H.getLocationOnScreen(iArr2);
                                    z7 = true;
                                    this.w.b(pm.M(106.0f) + iArr2[0], pm.M(106.0f) + iArr2[1], this.t0 != -1);
                                    z8 = (!this.q0 || this.p0) ? z7 : false;
                                    this.y.setState(z8);
                                    this.x.setState(z8);
                                    this.r.e(z8);
                                    if (this.p0 && !z15 && this.j0) {
                                        this.j0 = false;
                                        if (sharedInstance != null) {
                                            sharedInstance.playStartRecordSound();
                                        }
                                    }
                                    View view = this.l0;
                                    if (z8) {
                                        if (view.getVisibility() != 0) {
                                            this.l0.setVisibility(0);
                                            this.k0.setVisibility(0);
                                        }
                                    } else if (view.getVisibility() != 4) {
                                        this.l0.setVisibility(4);
                                        this.k0.setVisibility(4);
                                    }
                                    zsf zsfVar = this.W0;
                                    pm.r(zsfVar);
                                    if (this.s0 == 3) {
                                        pm.i3(zsfVar, 10000L);
                                        return;
                                    }
                                    return;
                                }
                            }
                            z7 = true;
                            if (this.q0) {
                            }
                            this.y.setState(z8);
                            this.x.setState(z8);
                            this.r.e(z8);
                            if (this.p0) {
                                this.j0 = false;
                                if (sharedInstance != null) {
                                }
                            }
                            View view2 = this.l0;
                            if (z8) {
                            }
                            zsf zsfVar2 = this.W0;
                            pm.r(zsfVar2);
                            if (this.s0 == 3) {
                            }
                        }
                    }
                    i = 0;
                    if (this.q0) {
                    }
                    this.w.setVisibility(4);
                    z3 = this.q0;
                    if (z3) {
                    }
                    this.K0 = false;
                    if (z3) {
                    }
                    o(z13, z15);
                    if (this.H.getTag() != null) {
                    }
                    if (z13) {
                    }
                    this.i0.setEnabled(z12);
                    this.i0.setTag(!z12 ? 1 : null);
                    this.x0.setLockOnScreen(this.M0);
                    if (this.s0 != 3) {
                    }
                    this.C0 = z5;
                    if (!z5) {
                        r(true);
                    }
                    if (this.A0) {
                        pm.i3(this.V0, 3000L);
                        this.U0 = true;
                    }
                    int i122 = this.s0;
                    if (i122 == 11) {
                    }
                    if (!z12) {
                    }
                    ImageView imageView3 = this.L;
                    if (z13) {
                    }
                    i2 = this.s0;
                    if (i2 != 10) {
                        u(z13);
                    }
                    if (z2) {
                    }
                    this.J.d(z, z13);
                    if (this.H.getVisibility() == 0) {
                        M += pm.M(24.0f);
                        layout = this.X.getLayout();
                        if (layout != null) {
                            M = vp1.i(lineCount, 2, pm.M(20.0f), M);
                        }
                    }
                    if (this.s0 == 11) {
                        M -= pm.M(24.0f);
                    }
                    if (!this.q0) {
                    }
                    M -= pm.M(60.0f);
                    if (z13) {
                    }
                    this.y0 = M;
                    if (sharedInstance == null) {
                    }
                    int i132 = this.s0;
                    this.G0 = i132 == 11 && i132 != 17 && ((this.q0 && !z18) || this.p0);
                    if (sharedInstance != null) {
                    }
                    childsHight = this.P0.getChildsHight();
                    wsfVar = this.d0;
                    if (wsfVar.getParent() == null) {
                    }
                    wsfVar.a0 = childsHight;
                    wsfVar2 = this.c0;
                    if (wsfVar2.getParent() == null) {
                    }
                    wsfVar2.a0 = childsHight;
                    this.c0.setUiVisible(this.A0);
                    this.d0.setUiVisible(this.A0);
                    if (this.q0) {
                    }
                    wsf wsfVar32 = this.d0;
                    if (z4) {
                    }
                    this.c0.a();
                    this.d0.a();
                    w();
                    if (this.s0 == 3) {
                    }
                    z7 = true;
                    if (this.q0) {
                    }
                    this.y.setState(z8);
                    this.x.setState(z8);
                    this.r.e(z8);
                    if (this.p0) {
                    }
                    View view22 = this.l0;
                    if (z8) {
                    }
                    zsf zsfVar22 = this.W0;
                    pm.r(zsfVar22);
                    if (this.s0 == 3) {
                    }
                }
            }
            v(z13);
            if (this.s0 == 5) {
                z = this.v0;
                if (!z && this.t0 != 5) {
                    this.J.b(rf6.M0(2131742827, null), true, z13);
                }
                z12 = false;
                z2 = false;
                if (this.r0 == null) {
                }
            } else {
                z2 = true;
                this.v0 = true;
                z = false;
                z12 = false;
                if (this.r0 == null) {
                }
            }
        }
        z = false;
        z12 = false;
        z2 = false;
        if (this.r0 == null) {
        }
    }

    @Override // org.telegram.messenger.voip.VoIPService.StateListener
    public final void onCameraFirstFrameAvailable() {
    }

    @Override // org.telegram.messenger.voip.VoIPService.StateListener
    public final void onScreenOnChange(boolean z) {
    }
}

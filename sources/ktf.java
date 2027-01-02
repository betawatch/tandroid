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
import org.webrtc.EglBase;
import org.webrtc.MediaStreamTrack;
import org.webrtc.RendererCommon;
import org.webrtc.VideoSink;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ktf implements VoIPService.StateListener, fq7 {
    public static ktf p1;
    public boolean C0;
    public AnimatorSet D0;
    public boolean E0;
    public boolean F0;
    public boolean G0;
    public lp5 H;
    public boolean H0;
    public TextView I;
    public float I0;
    public cvf J;
    public boolean J0;
    public bd K;
    public boolean K0;
    public ImageView L;
    public boolean L0;
    public ImageView M;
    public boolean M0;
    public int N;
    public long N0;
    public d51 O;
    public int P;
    public xtf P0;
    public pif Q;
    public vvf Q0;
    public itf R;
    public vvf R0;
    public FrameLayout S;
    public ValueAnimator S0;
    public w8 T;
    public up0 U;
    public boolean U0;
    public h7 V;
    public TextView W;
    public fy0 X;
    public boolean X0;
    public k34 Y;
    public float Y0;
    public float Z0;
    public final int a;
    public float a1;
    public Activity b;
    public itf b0;
    public float b1;
    public final w8d c;
    public usf c0;
    public float c1;
    public final w8d d;
    public usf d0;
    public boolean d1;
    public cwf e;
    public boolean e0;
    public float e1;
    public cwf f;
    public hue f0;
    public float f1;
    public fvf g0;
    public int g1;
    public cwf h;
    public fvf h0;
    public int h1;
    public q4 i0;
    public boolean j0;
    public boolean j1;
    public View k0;
    public boolean k1;
    public View l0;
    public ValueAnimator l1;
    public jsf m0;
    public boolean m1;
    public jtf n;
    public fvf n1;
    public boolean o1;
    public boolean p0;
    public boolean q0;
    public gtf r0;
    public htf s;
    public int s0;
    public int t0;
    public WindowInsets u0;
    public boolean v0;
    public uvf w;
    public float w0;
    public rvf x;
    public ftf x0;
    public wvf y;
    public int y0;
    public AccessibilityManager z0;
    public final isf r = new isf();
    public final vf0[] Z = new vf0[4];
    public final Drawable[] a0 = new Drawable[4];
    public final Paint n0 = new Paint();
    public final Paint o0 = new Paint();
    public boolean A0 = true;
    public float B0 = 1.0f;
    public final ep O0 = new ep((int[]) null);
    public final w5b T0 = new w5b(this, 24);
    public final xsf V0 = new xsf(this, 12);
    public final xsf W0 = new xsf(this, 13);
    public float i1 = 1.0f;

    public ktf(int i) {
        this.a = i;
        this.c = rd7.w1(i).b2(Long.valueOf(yhf.h(i).e()));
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
        jq7.e().b(this, jq7.X4);
        jq7.f(i).b(this, jq7.V4);
        jq7.e().b(this, jq7.r4);
        jq7.e().b(this, jq7.F2);
        jq7.e().b(this, jq7.P5);
    }

    public static void h(int[] iArr, int i) {
        ktf ktfVar = p1;
        if (ktfVar != null) {
            if (i == 101) {
                if (VoIPService.getSharedState() == null) {
                    ktfVar.x0.b();
                    return;
                }
                if (iArr.length > 0 && iArr[0] == 0) {
                    ktfVar.i(new hja((byte) 14));
                } else if (!ktfVar.b.shouldShowRequestPermissionRationale("android.permission.RECORD_AUDIO")) {
                    if (VoIPService.getSharedState() != null) {
                        VoIPService.getSharedState().declineIncomingCall();
                    }
                    efi.h(ktfVar.b, new xsf(ktfVar, (byte) 4), i);
                    return;
                }
            }
            if (i == 102) {
                if (VoIPService.getSharedState() == null) {
                    ktfVar.x0.b();
                } else {
                    if (iArr.length <= 0 || iArr[0] != 0) {
                        return;
                    }
                    ktfVar.t();
                }
            }
        }
    }

    public static void n(Activity activity, int i) {
        boolean z;
        int size;
        ktf ktfVar = p1;
        if (ktfVar != null && ktfVar.x0.getParent() == null) {
            ktf ktfVar2 = p1;
            if (ktfVar2 != null) {
                ktfVar2.g0.d.e();
                p1.h0.d.e();
                p1.f0.e();
                ftf ftfVar = p1.x0;
                if (ftfVar != null) {
                    ftfVar.d();
                }
                p1.b();
            }
            p1 = null;
        }
        if (p1 != null || activity.isFinishing()) {
            return;
        }
        boolean z2 = buf.d() != null;
        if (VoIPService.getSharedState() == null || VoIPService.getSharedState().getUser() == null) {
            return;
        }
        ktf ktfVar3 = new ktf(i);
        ktfVar3.b = activity;
        p1 = ktfVar3;
        ftf ftfVar2 = new ftf(activity, !z2, ktfVar3);
        p1.M0 = ((KeyguardManager) activity.getSystemService("keyguard")).inKeyguardRestrictedInputMode();
        ((PowerManager) activity.getSystemService("power")).isInteractive();
        p1.getClass();
        ftfVar2.setLockOnScreen(p1.M0);
        ktfVar3.x0 = ftfVar2;
        wsf wsfVar = new wsf(ktfVar3, (byte) 3);
        WeakHashMap weakHashMap = eqf.a;
        wpf.i(ftfVar2, wsfVar);
        ((WindowManager) activity.getSystemService("window")).addView(ftfVar2, ovf.a());
        ktfVar3.w0 = ViewConfiguration.get(activity).getScaledTouchSlop();
        ktfVar3.z0 = (AccessibilityManager) activity.getSystemService(AccessibilityManager.class);
        htf htfVar = new htf(ktfVar3, activity);
        htfVar.setClipToPadding(false);
        htfVar.setClipChildren(false);
        htfVar.setBackgroundColor(-16777216);
        ktfVar3.x();
        ktfVar3.s = htfVar;
        VoIPServiceState sharedState = VoIPService.getSharedState();
        boolean z3 = sharedState != null && sharedState.isConference();
        isf isfVar = ktfVar3.r;
        ktfVar3.w = new uvf(activity, z3, isfVar);
        fvf fvfVar = new fvf(activity, false, true, false, false);
        ktfVar3.g0 = fvfVar;
        RendererCommon.ScalingType scalingType = RendererCommon.ScalingType.SCALE_ASPECT_FIT;
        fvfVar.d.setScalingType(scalingType);
        ktfVar3.g0.d.setEnableHardwareScaler(true);
        ktfVar3.g0.d.setRotateTextureWithScreen(true);
        ktfVar3.g0.e0 = (byte) 1;
        htfVar.addView(ktfVar3.w, f2i.c(-1.0f, -1));
        w8d w8dVar = ktfVar3.d;
        rvf rvfVar = new rvf(activity, w8dVar, isfVar);
        ktfVar3.x = rvfVar;
        htfVar.addView(rvfVar, f2i.c(-1.0f, -1));
        wvf wvfVar = new wvf(activity);
        byte b = 2;
        if (a3i.e(512)) {
            int i2 = eve.a;
            Calendar calendar = Calendar.getInstance();
            z = z2;
            calendar.setTimeInMillis(System.currentTimeMillis());
            int i3 = calendar.get(2);
            int i4 = calendar.get(5);
            calendar.get(12);
            calendar.get(11);
            if ((i3 == 11 && i4 >= 24 && i4 <= 31) || (i3 == 0 && i4 == 1)) {
                wvfVar.a = new fma(0);
            }
        } else {
            z = z2;
        }
        ktfVar3.y = wvfVar;
        htfVar.addView(wvfVar, f2i.c(220.0f, -1));
        htfVar.addView(ktfVar3.g0);
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        new pf0(orientation, new int[]{-14994098, -14328963}).f(mm9.I1(1), new exe(ktfVar3, (byte) 1), 0L);
        usf usfVar = new usf(activity);
        ktfVar3.c0 = usfVar;
        usfVar.setDelegate(new wsf(ktfVar3, b));
        ktfVar3.c0.d(1.0f, 1.0f);
        ktfVar3.e0 = true;
        fvf fvfVar2 = new fvf(activity, true, false);
        ktfVar3.h0 = fvfVar2;
        fvfVar2.d.setIsCamera(true);
        ktfVar3.h0.d.setUseCameraRotation(true);
        ktfVar3.c0.setOnTapListener(new ysf(ktfVar3, (byte) 1));
        ktfVar3.h0.d.setMirror(true);
        ktfVar3.c0.addView(ktfVar3.h0);
        usf usfVar2 = new usf(activity);
        ktfVar3.d0 = usfVar2;
        usfVar2.W = true;
        usfVar2.c(true, false);
        hue hueVar = new hue(activity);
        ktfVar3.f0 = hueVar;
        hueVar.setEnableHardwareScaler(true);
        ktfVar3.f0.setIsCamera(false);
        ktfVar3.f0.setFpsReduction(30.0f);
        ktfVar3.f0.setScalingType(scalingType);
        ktfVar3.d0.addView(ktfVar3.f0, f2i.e(-1, -2, 17));
        ktfVar3.d0.setOnTapListener(new ysf(ktfVar3, b));
        ktfVar3.d0.setVisibility(8);
        htfVar.addView(ktfVar3.c0, f2i.c(-2.0f, -2));
        htfVar.addView(ktfVar3.d0);
        View view = new View(activity);
        ktfVar3.k0 = view;
        view.setBackground(new GradientDrawable(orientation, new int[]{0, im2.p(-16777216, jq7.K1)}));
        htfVar.addView(ktfVar3.k0, f2i.e(-1, jq7.p2, 80));
        View view2 = new View(activity);
        ktfVar3.l0 = view2;
        view2.setBackground(new GradientDrawable(orientation, new int[]{im2.p(-16777216, jq7.m1), 0}));
        htfVar.addView(ktfVar3.l0, f2i.e(-1, jq7.p2, 48));
        itf itfVar = new itf(ktfVar3, activity, (byte) 0);
        ktfVar3.R = itfVar;
        itfVar.setOrientation(0);
        ktfVar3.R.setPadding(0, 0, 0, pm.M(30.0f));
        ktfVar3.R.setClipToPadding(false);
        ktfVar3.R.setContentDescription(md6.M0(2131742648, null));
        ktfVar3.R.setOnClickListener(new ysf(ktfVar3, (byte) 3));
        ktfVar3.T = new w8(activity, isfVar);
        FrameLayout frameLayout = new FrameLayout(activity);
        ktfVar3.S = frameLayout;
        frameLayout.addView(ktfVar3.T, f2i.d(-2, -2.0f, 3, 0.0f, 16.0f, 0.0f, 0.0f));
        ktfVar3.S.setVisibility(8);
        ktfVar3.S.setOnClickListener(new ysf(ktfVar3, (byte) 4));
        h7 h7Var = new h7(activity, isfVar);
        ktfVar3.V = h7Var;
        h7Var.setOrientation(1);
        TextView textView = new TextView(activity);
        ktfVar3.W = textView;
        textView.setText(md6.M0(2131742837, null));
        ktfVar3.W.setTextSize(1, 15.0f);
        ktfVar3.W.setTypeface(pm.o());
        ktfVar3.W.setTextColor(-1);
        ktfVar3.W.setGravity(17);
        fy0 fy0Var = new fy0((byte) 9, activity, ktfVar3);
        ktfVar3.X = fy0Var;
        fy0Var.setTextSize(1, 15.0f);
        ktfVar3.X.setTextColor(-1);
        ktfVar3.X.setGravity(17);
        ktfVar3.X.setText(md6.a0("CallEmojiKeyTooltip", null, 2131752570, TextUtils.ellipsize(hif.k(w8dVar, true), ktfVar3.X.getPaint(), pm.M(300.0f), TextUtils.TruncateAt.END)));
        ktfVar3.V.setVisibility(8);
        ktfVar3.V.addView(ktfVar3.W);
        ktfVar3.V.addView(ktfVar3.X, f2i.k(0.0f, 8.0f, 0.0f, 0.0f, -2, -2));
        ktfVar3.V.setPadding(pm.M(18.0f), pm.M(80.0f), pm.M(18.0f), pm.M(18.0f));
        int i5 = 0;
        while (i5 < 4) {
            vf0 vf0Var = new vf0(activity);
            vf0[] vf0VarArr = ktfVar3.Z;
            vf0VarArr[i5] = vf0Var;
            vf0VarArr[i5].getImageReceiver().V0 = true;
            ktfVar3.R.addView(vf0VarArr[i5], f2i.k(i5 == 0 ? 0.0f : 6.0f, 0.0f, 0.0f, 0.0f, 25, 25));
            i5++;
        }
        itf itfVar2 = new itf(ktfVar3, activity, (byte) 1);
        ktfVar3.b0 = itfVar2;
        itfVar2.setOrientation(1);
        ktfVar3.b0.setFocusable(true);
        ktfVar3.b0.setFocusableInTouchMode(true);
        ktfVar3.H = new lp5(activity);
        md0 md0Var = new md0((ave) null);
        md0Var.p(w8dVar);
        lp5 lp5Var = ktfVar3.H;
        int i6 = ktfVar3.a;
        lp5Var.b.m(vo5.m(i6, 0, w8dVar), null, md0Var, w8dVar);
        ktfVar3.H.setRoundRadius(pm.M(135.0f) / 2);
        TextView textView2 = new TextView(activity);
        ktfVar3.I = textView2;
        textView2.setTextSize(1, 28.0f);
        ktfVar3.I.setText(lw3.m(wu2.m(0, w8dVar.first_name, w8dVar.last_name), ktfVar3.I.getPaint().getFontMetricsInt(), false, null, 0));
        ktfVar3.I.setMaxLines(2);
        ktfVar3.I.setEllipsize(TextUtils.TruncateAt.END);
        ktfVar3.I.setTextColor(-1);
        ktfVar3.I.setGravity(1);
        ktfVar3.I.setImportantForAccessibility(2);
        ktfVar3.b0.addView(ktfVar3.I, f2i.t(-2, -2, 1, 8, 0, 8, 6));
        cvf cvfVar = new cvf(activity);
        cvfVar.a = new TextView[2];
        for (int i7 = 0; i7 < 2; i7++) {
            cvfVar.a[i7] = new TextView(activity);
            cvfVar.a[i7].setTextSize(1, 15.0f);
            cvfVar.a[i7].setTextColor(-1);
            cvfVar.a[i7].setGravity(1);
            cvfVar.addView(cvfVar.a[i7]);
        }
        FrameLayout frameLayout2 = new FrameLayout(activity);
        cvfVar.c = frameLayout2;
        dq8 dq8Var = new dq8(cvfVar, activity, isfVar);
        dq8Var.setTextSize(1, 15.0f);
        dq8Var.setTextColor(-1);
        dq8Var.setGravity(1);
        dq8Var.setPadding(pm.M(12.0f), pm.M(2.0f), pm.M(12.0f), pm.M(2.0f));
        dq8Var.setText(md6.M0(2131742563, null));
        frameLayout2.addView(dq8Var, f2i.d(-2, -2.0f, 1, 0.0f, 0.0f, 0.0f, 0.0f));
        frameLayout2.setVisibility(8);
        cvfVar.addView(frameLayout2, f2i.d(-1, -2.0f, 0, 0.0f, 44.0f, 0.0f, 0.0f));
        TextView textView3 = new TextView(activity);
        cvfVar.b = textView3;
        textView3.setTextSize(1, 15.0f);
        textView3.setTextColor(-1);
        textView3.setGravity(1);
        cvfVar.addView(textView3, f2i.d(-1, -2.0f, 0, 0.0f, 22.0f, 0.0f, 0.0f));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(md6.M0(2131742599, null));
        SpannableString spannableString = new SpannableString(".");
        spannableString.setSpan(new rsf(new View[]{textView3}), 0, 1, 33);
        spannableStringBuilder.append((CharSequence) spannableString);
        textView3.setText(spannableStringBuilder);
        textView3.setVisibility(8);
        gvf gvfVar = new gvf(activity);
        cvfVar.d = gvfVar;
        cvfVar.addView(gvfVar, f2i.c(-2.0f, -1));
        ktfVar3.J = cvfVar;
        WeakHashMap weakHashMap2 = eqf.a;
        cvfVar.setImportantForAccessibility(4);
        ktfVar3.b0.addView(ktfVar3.J, f2i.t(-2, -2, 1, 0, 0, 0, 6));
        if (sharedState != null && sharedState.getUser() != null && sharedState.isConference() && sharedState.getGroupCall() != null) {
            bd bdVar = new bd(activity, (byte) 12);
            ktfVar3.K = bdVar;
            long j = sharedState.getUser().id;
            ArrayList<pwb> groupParticipants = sharedState.getGroupParticipants();
            int i8 = sharedState.getGroupCall().participants_count;
            be0 be0Var = (be0) bdVar.c;
            if (groupParticipants != null) {
                size = groupParticipants.size();
            } else if (i8 <= 0) {
                bdVar.setVisibility(8);
                ktfVar3.b0.addView(ktfVar3.K, f2i.k(0.0f, 22.0f, 0.0f, 0.0f, -1, 30));
            } else {
                size = 0;
            }
            int max = Math.max(i8, size);
            int min = Math.min(3, groupParticipants == null ? 0 : groupParticipants.size());
            be0Var.i(min);
            int i9 = 0;
            while (i9 < min) {
                be0Var.j(i9, i6, rd7.w1(i6).f2(pth.n(groupParticipants.get(i9).peer)));
                i9++;
                bdVar = bdVar;
            }
            bd bdVar2 = bdVar;
            be0Var.a(false, true);
            if (max == 1 && (groupParticipants == null || groupParticipants.size() == 0 || (groupParticipants.size() == 1 && pth.n(groupParticipants.get(0).peer) == j))) {
                bdVar2.setVisibility(8);
            } else {
                bdVar2.d = new tre(md6.H(',', "Participants", max), 14.0f, pm.o());
                bdVar2.setVisibility(0);
                bdVar2.invalidate();
            }
            ktfVar3.b0.addView(ktfVar3.K, f2i.k(0.0f, 22.0f, 0.0f, 0.0f, -1, 30));
        }
        ktfVar3.b0.setClipChildren(false);
        ktfVar3.b0.setClipToPadding(false);
        ktfVar3.b0.setPadding(0, 0, 0, pm.M(15.0f));
        ktfVar3.Y = new k34(activity);
        ktfVar3.U = new up0(activity, isfVar);
        ktfVar3.Y.setAlpha(0.0f);
        ktfVar3.U.setVisibility(8);
        htfVar.addView(ktfVar3.H, f2i.d(jq7.h3, 204.0f, 1, 0.0f, 93.0f, 0.0f, 0.0f));
        htfVar.addView(ktfVar3.b0, f2i.d(-1, -2.0f, 0, 0.0f, 135.0f, 0.0f, 0.0f));
        htfVar.addView(ktfVar3.S, f2i.d(-2, -2.0f, 1, 0.0f, 0.0f, 0.0f, 0.0f));
        htfVar.addView(ktfVar3.V, f2i.d(jq7.a5, -2.0f, 49, 0.0f, 118.0f, 0.0f, 0.0f));
        htfVar.addView(ktfVar3.R, f2i.d(-2, -2.0f, 1, 0.0f, 0.0f, 0.0f, 0.0f));
        htfVar.addView(ktfVar3.Y, f2i.d(-1, 52.0f, 5, 0.0f, 0.0f, 0.0f, 0.0f));
        htfVar.addView(ktfVar3.U, f2i.d(-1, -2.0f, 3, 0.0f, 380.0f, 0.0f, 0.0f));
        ktfVar3.m0 = new jsf(activity);
        ktfVar3.e = new cwf(activity, isfVar);
        ktfVar3.f = new cwf(activity, isfVar);
        ktfVar3.h = new cwf(activity, isfVar);
        ktfVar3.n = new jtf(activity, 52.0f);
        ktfVar3.e.setTranslationY(pm.M(100.0f));
        ktfVar3.e.setScaleX(0.0f);
        ktfVar3.e.setScaleY(0.0f);
        ktfVar3.e.animate().setStartDelay(150L).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(250L).start();
        ktfVar3.f.setTranslationY(pm.M(100.0f));
        ktfVar3.f.setScaleX(0.0f);
        ktfVar3.f.setScaleY(0.0f);
        ktfVar3.f.animate().setStartDelay(166L).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(250L).start();
        ktfVar3.h.setTranslationY(pm.M(100.0f));
        ktfVar3.h.setScaleX(0.0f);
        ktfVar3.h.setScaleY(0.0f);
        ktfVar3.h.animate().setStartDelay(182L).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(250L).start();
        ktfVar3.n.setTranslationY(pm.M(100.0f));
        ktfVar3.n.setScaleX(0.0f);
        ktfVar3.n.setScaleY(0.0f);
        ktfVar3.n.animate().setStartDelay(198L).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(250L).start();
        ktfVar3.m0.addView(ktfVar3.e);
        ktfVar3.m0.addView(ktfVar3.f);
        ktfVar3.m0.addView(ktfVar3.h);
        ktfVar3.m0.addView(ktfVar3.n);
        q4 q4Var = new q4(activity);
        ktfVar3.i0 = q4Var;
        q4Var.setListener(new cla(ktfVar3, (byte) 11));
        ktfVar3.i0.setScaleX(1.15f);
        ktfVar3.i0.setScaleY(1.15f);
        htfVar.addView(ktfVar3.m0, f2i.e(-1, -2, 80));
        float f = pm.S1() ? 100 : 27;
        htfVar.addView(ktfVar3.i0, f2i.d(-1, 186.0f, 80, f, 0.0f, f, 0.0f));
        ImageView imageView = new ImageView(activity);
        ktfVar3.M = imageView;
        imageView.setBackground(eve.d0(im2.p(-1, 76), 1, -1));
        ktfVar3.M.setImageResource(R.drawable.msg_addcontact);
        ktfVar3.M.setPadding(pm.M(16.0f), pm.M(16.0f), pm.M(16.0f), pm.M(16.0f));
        htfVar.addView(ktfVar3.M, f2i.e(56, 56, 53));
        bai.a(ktfVar3.M);
        ImageView imageView2 = new ImageView(activity);
        ktfVar3.L = imageView2;
        imageView2.setBackground(eve.d0(im2.p(-1, 76), 1, -1));
        ktfVar3.L.setImageResource(R.drawable.msg_call_minimize_shadow);
        ktfVar3.L.setPadding(pm.M(16.0f), pm.M(16.0f), pm.M(16.0f), pm.M(16.0f));
        ktfVar3.L.setContentDescription(md6.M0(2131753710, null));
        htfVar.addView(ktfVar3.L, f2i.e(56, 56, 51));
        bai.a(ktfVar3.L);
        byte b2 = 6;
        d51 d51Var = new d51(activity, b2);
        ktfVar3.O = d51Var;
        d51Var.setContentDescription(md6.M0(2131742585, null));
        ktfVar3.O.setBackground(eve.d0(im2.p(-1, 76), 1, -1));
        ktfVar3.O.setPadding(pm.M(12.0f), pm.M(12.0f), pm.M(12.0f), pm.M(12.0f));
        htfVar.addView(ktfVar3.O, f2i.d(56, 56.0f, 53, 0.0f, 56.0f, 0.0f, 0.0f));
        ktfVar3.O.setAlpha(0.0f);
        ktfVar3.O.setOnClickListener(new ysf(ktfVar3, (byte) 5));
        ktfVar3.L.setOnClickListener(new ysf(ktfVar3, b2));
        ktfVar3.M.setOnClickListener(new ppe(ktfVar3, activity, (byte) 16));
        if (ktfVar3.x0.b) {
            ktfVar3.L.setVisibility(8);
            ktfVar3.M.setVisibility(8);
        }
        xtf xtfVar = new xtf(activity);
        xtfVar.a = new HashMap();
        xtfVar.b = new ArrayList();
        xtfVar.c = new ArrayList();
        TextPaint textPaint = new TextPaint();
        xtfVar.r = textPaint;
        xtfVar.setOrientation(1);
        xtfVar.n = isfVar;
        TransitionSet transitionSet = new TransitionSet();
        xtfVar.d = transitionSet;
        byte b3 = 5;
        transitionSet.addTransition(new Fade(2).setDuration(150L)).addTransition(new ChangeBounds().setDuration(200L)).addTransition(new j7(b3).setDuration(200L));
        transitionSet.setOrdering(0);
        textPaint.setTextSize(pm.M(14.0f));
        ktfVar3.P0 = xtfVar;
        xtfVar.setGravity(80);
        ktfVar3.P0.setOnViewsUpdated(new xsf(ktfVar3, b3));
        htfVar.addView(ktfVar3.P0, f2i.d(-1, 200.0f, 80, 16.0f, 0.0f, 16.0f, 0.0f));
        vvf vvfVar = new vvf(activity, 3, isfVar, true);
        vvfVar.r(true);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        vvfVar.O = alignment;
        vvfVar.d = -1L;
        vvfVar.u0 = new xsf(ktfVar3, b2);
        vvfVar.a0 = true;
        vvfVar.h = pm.M(320.0f);
        vvfVar.e = true;
        vvfVar.o(10.0f, 6.0f, 10.0f, 6.0f);
        vvfVar.s(8.0f);
        ktfVar3.Q0 = vvfVar;
        vvfVar.v(md6.M0(2131743605, null));
        htfVar.addView(ktfVar3.Q0, f2i.d(-2, -2.0f, 80, 19.0f, 0.0f, 19.0f, 0.0f));
        vvf vvfVar2 = new vvf(activity, 1, isfVar, false);
        vvfVar2.r(true);
        vvfVar2.O = alignment;
        vvfVar2.d = 4000L;
        vvfVar2.a0 = true;
        vvfVar2.h = pm.M(320.0f);
        vvfVar2.e = true;
        vvfVar2.o(10.0f, 6.0f, 10.0f, 6.0f);
        vvfVar2.s(8.0f);
        ktfVar3.R0 = vvfVar2;
        vvfVar2.v(md6.M0(2131742648, null));
        htfVar.addView(ktfVar3.R0, f2i.d(-2, -2.0f, 1, 0.0f, 0.0f, 0.0f, 0.0f));
        ktfVar3.y();
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            if (!ktfVar3.X0) {
                xmc xmcVar = sharedInstance.privateCall;
                ktfVar3.X0 = xmcVar != null && xmcVar.video;
            }
            ktfVar3.f();
        }
        ftfVar2.addView(htfVar);
        if (z) {
            ktfVar3.I0 = 0.0f;
            ktfVar3.L0 = true;
            VoIPService sharedInstance2 = VoIPService.getSharedInstance();
            if (sharedInstance2 != null && sharedInstance2.getVideoState(false) == 2) {
                ktfVar3.g0.setStub(buf.d().s);
                ktfVar3.h0.setStub(buf.d().r);
            }
            ktfVar3.x0.setAlpha(0.0f);
            ktfVar3.y();
            ktfVar3.H0 = true;
            buf.W = true;
            if (buf.Y != null) {
                buf.X.getClass();
                throw null;
            }
            ktfVar3.O0.d();
            pm.i3(new xsf(ktfVar3, (byte) 11), 32L);
        } else {
            ktfVar3.I0 = 1.0f;
            ktfVar3.x();
        }
        cuf.c();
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
        float f7 = buf.d().d.x + buf.d().I;
        float f8 = buf.d().d.y + buf.d().J;
        final float x = this.c0.getX();
        final float y = this.c0.getY();
        final float scaleX = this.c0.getScaleX();
        buf.X.getClass();
        final float measuredWidth2 = f7 - ((this.g0.getMeasuredWidth() - (this.g0.getMeasuredWidth() * 0.25f)) / 2.0f);
        final float measuredHeight2 = f8 - ((this.g0.getMeasuredHeight() - (this.g0.getMeasuredHeight() * 0.25f)) / 2.0f);
        boolean z4 = this.p0;
        usf usfVar = this.c0;
        final float f9 = 0.0f;
        if (z4) {
            int measuredWidth3 = usfVar.getMeasuredWidth();
            if (!this.q0 || measuredWidth3 == 0) {
                c = 0;
                f5 = 0.0f;
                measuredWidth = 1.0f;
                f6 = 1.0f;
                z3 = false;
            } else {
                f5 = (this.x0.getMeasuredWidth() / measuredWidth3) * 0.25f * 0.4f;
                c = 0;
                measuredWidth = op1.f(buf.d().f, 0.25f, 0.4f, (buf.d().f * 0.25f) + (f7 - ((this.c0.getMeasuredWidth() - (this.c0.getMeasuredWidth() * f5)) / 2.0f))) - pm.M(4.0f);
                f6 = op1.f(buf.d().h, 0.25f, 0.4f, (buf.d().h * 0.25f) + (f8 - ((this.c0.getMeasuredHeight() - (this.c0.getMeasuredHeight() * f5)) / 2.0f))) - pm.M(4.0f);
                z3 = true;
            }
            float f10 = f5;
            measuredHeight = f6;
            z2 = z3;
            f = f10;
        } else {
            c = 0;
            measuredWidth = f7 - ((usfVar.getMeasuredWidth() - (this.c0.getMeasuredWidth() * 0.25f)) / 2.0f);
            measuredHeight = f8 - ((this.c0.getMeasuredHeight() - (this.c0.getMeasuredHeight() * 0.25f)) / 2.0f);
            f = 0.25f;
            z2 = true;
        }
        final float f11 = measuredWidth;
        final float M = this.p0 ? pm.M(4.0f) : 0.0f;
        final float M2 = (pm.M(4.0f) * 1.0f) / f;
        if (this.p0) {
            buf.X.getClass();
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
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: btf
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float f13 = 1.0f - floatValue;
                ktf ktfVar = ktf.this;
                ktfVar.I0 = f13;
                ktfVar.x();
                if (z2) {
                    float f14 = (f * floatValue) + (scaleX * f13);
                    ktfVar.c0.setScaleX(f14);
                    ktfVar.c0.setScaleY(f14);
                    ktfVar.c0.setTranslationX((f11 * floatValue) + (x * f13));
                    ktfVar.c0.setTranslationY((measuredHeight * floatValue) + (y * f13));
                    ktfVar.c0.setCornerRadius((M2 * floatValue) + (M * f13));
                    ktfVar.c0.setAlpha((f9 * floatValue) + (1.0f * f13));
                }
                float f15 = (f12 * floatValue) + (1.0f * f13);
                ktfVar.g0.setScaleX(f15);
                ktfVar.g0.setScaleY(f15);
                float f16 = 0.0f * f13;
                float f17 = (measuredWidth2 * floatValue) + f16;
                float f18 = (measuredHeight2 * floatValue) + f16;
                ktfVar.g0.setTranslationX(f17);
                ktfVar.g0.setTranslationY(f18);
                ktfVar.g0.setRoundCorners(((pm.M(4.0f) * floatValue) * 1.0f) / f15);
                if (!ktfVar.c0.T) {
                    ktfVar.h0.d(false, floatValue);
                }
                ktfVar.x0.invalidate();
            }
        });
        return ofFloat;
    }

    public final void b() {
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().unregisterStateListener(this);
        }
        jq7.e().n(this, jq7.X4);
        jq7.f(this.a).n(this, jq7.V4);
        jq7.e().n(this, jq7.r4);
        jq7.e().n(this, jq7.F2);
        jq7.e().n(this, jq7.P5);
        pif pifVar = this.Q;
        if (pifVar != null) {
            pifVar.dismiss();
            this.Q = null;
        }
    }

    public final void c(boolean z) {
        ValueAnimator ofFloat;
        if (this.E0 && this.F0 != z && this.A0) {
            this.F0 = z;
            rvf rvfVar = this.x;
            byte b = 1;
            if (rvfVar.O && z != rvfVar.I) {
                rvfVar.I = z;
                float[] fArr = {1.0f, 0.0f};
                if (z) {
                    // fill-array-data instruction
                    fArr[0] = 0.0f;
                    fArr[1] = 1.0f;
                    ofFloat = ValueAnimator.ofFloat(fArr);
                } else {
                    ofFloat = ValueAnimator.ofFloat(fArr);
                }
                rvfVar.c = ofFloat;
                ofFloat.addUpdateListener(new qvf(rvfVar, b));
                rvfVar.c.setInterpolator(q33.f);
                rvfVar.c.setDuration(200L);
                rvfVar.c.start();
            }
            if (z) {
                int i = yda.b1;
                if (i < 2) {
                    yda.b1 = i + 2;
                    SharedPreferences.Editor edit = rd7.g1().edit();
                    edit.putInt("callEncryptionHintDisplayedCount", yda.b1);
                    edit.apply();
                }
                this.R0.f(true);
                pm.r(this.V0);
                this.U0 = false;
                if (this.H.getVisibility() == 0) {
                    this.H.animate().setStartDelay(0L).translationY(pm.M(48.0f)).scaleY(0.1f).scaleX(0.1f).alpha(0.0f).setDuration(200L).setInterpolator(q33.f).start();
                }
                this.S.animate().setListener(null).cancel();
                this.S.setVisibility(0);
                this.S.setAlpha(0.0f);
                this.S.setScaleX(0.3f);
                this.S.setScaleY(0.3f);
                this.S.animate().alpha(1.0f).scaleY(1.0f).scaleX(1.0f).setDuration(340L).setInterpolator(q33.g).start();
                ViewPropertyAnimator translationY = this.R.animate().scaleX(1.72f).scaleY(1.72f).translationY(pm.M(140.0f));
                q33 q33Var = q33.f;
                qm8.u(translationY, q33Var, 400L);
                this.V.animate().setListener(null).cancel();
                this.V.setVisibility(0);
                this.V.setTranslationY(-pm.M(120.0f));
                this.V.setScaleX(0.7f);
                this.V.setScaleY(0.7f);
                this.V.setAlpha(0.0f);
                this.V.animate().alpha(1.0f).translationY(0.0f).scaleX(1.0f).scaleY(1.0f).setDuration(400L).setListener(new ctf(this, (byte) 3)).setInterpolator(q33Var).start();
            } else {
                if (this.H.getVisibility() == 0) {
                    this.H.animate().setStartDelay(50L).translationY(0.0f).scaleX(1.0f).scaleY(1.0f).alpha(1.0f).setDuration(250L).setInterpolator(q33.f).start();
                }
                this.S.animate().setListener(null).cancel();
                ViewPropertyAnimator duration = this.S.animate().alpha(0.0f).scaleY(0.3f).scaleX(0.3f).setDuration(230L);
                q33 q33Var2 = q33.f;
                duration.setInterpolator(q33Var2).setListener(new ph4(this.S)).start();
                this.R.animate().scaleX(1.0f).scaleY(1.0f).translationY(0.0f).setInterpolator(q33Var2).setDuration(280L).start();
                this.V.animate().setListener(null).cancel();
                this.V.animate().alpha(0.0f).scaleY(0.7f).scaleX(0.7f).translationY(-pm.M(120.0f)).setListener(new ctf(this, (byte) 4)).setDuration(250L).setInterpolator(q33Var2).start();
            }
            this.t0 = this.s0;
            y();
        }
    }

    public final void d() {
        this.x0.b();
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == jq7.V4) {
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
        if (i == jq7.r4) {
            v(true);
            return;
        }
        if (i == jq7.F2) {
            this.x0.b();
            return;
        }
        if (i == jq7.X4) {
            this.H.setAmplitude(((Float) objArr[0]).floatValue() * 15.0f);
            return;
        }
        if (i == jq7.P5) {
            boolean booleanValue = ((Boolean) objArr[0]).booleanValue();
            this.j0 = booleanValue;
            if (booleanValue) {
                this.H.b(true, true);
            }
        }
    }

    public final void e() {
        ktf ktfVar;
        byte b = 0;
        if (this.j1) {
            this.j1 = false;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
            this.l1 = ofFloat;
            ktfVar = this;
            ofFloat.addUpdateListener(new ut4(ktfVar, this.i1, this.b1, this.c1, (byte) 2));
            ktfVar.l1.addListener(new ctf(ktfVar, b));
            ktfVar.l1.setDuration(350L);
            ktfVar.l1.setInterpolator(q33.f);
            ktfVar.l1.start();
        } else {
            ktfVar = this;
        }
        ktfVar.k1 = false;
        ktfVar.d1 = false;
    }

    public final void f() {
        this.h0.d.b(VideoCapturerDevice.getEglBase().getEglBaseContext(), new dtf(this));
        this.g0.d.c(VideoCapturerDevice.getEglBase().getEglBaseContext(), new etf(this), EglBase.CONFIG_PLAIN, new mtf());
        this.f0.b(VideoCapturerDevice.getEglBase().getEglBaseContext(), null);
    }

    public final void g() {
        if (this.J0 || this.H0) {
            return;
        }
        gtf gtfVar = this.r0;
        if (gtfVar != null) {
            gtfVar.a(false, false);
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
                ktf ktfVar = p1;
                buf.f(ktfVar.b, ktfVar.a, ktfVar.x0.getMeasuredWidth(), measuredHeight, 1);
                WindowInsets windowInsets = p1.u0;
                if (windowInsets != null) {
                    buf.Z = windowInsets.getSystemWindowInsetTop();
                    p1.u0.getSystemWindowInsetBottom();
                }
            }
            if (buf.d() != null) {
                ViewPropertyAnimator duration = this.O.animate().alpha(0.0f).setDuration(150L);
                q33 q33Var = q33.f;
                duration.setInterpolator(q33Var).start();
                this.L.animate().alpha(0.0f).setDuration(150L).setInterpolator(q33Var).start();
                this.M.animate().alpha(0.0f).setDuration(150L).setInterpolator(q33Var).start();
                this.R.animate().alpha(0.0f).setDuration(150L).setInterpolator(q33Var).start();
                this.b0.animate().alpha(0.0f).setDuration(150L).setInterpolator(q33Var).start();
                this.m0.animate().alpha(0.0f).setDuration(350L).setInterpolator(q33Var).start();
                this.k0.animate().alpha(0.0f).setDuration(350L).setInterpolator(q33Var).start();
                this.l0.animate().alpha(0.0f).setDuration(350L).setInterpolator(q33Var).start();
                this.d0.animate().alpha(0.0f).setDuration(350L).setInterpolator(q33Var).start();
                this.P0.animate().alpha(0.0f).setDuration(350L).setInterpolator(q33Var).start();
                buf.W = true;
                this.H0 = true;
                ValueAnimator a = a(false);
                this.O0.d();
                a.addListener(new ctf(this, b));
                a.setDuration(350L);
                a.setInterpolator(q33Var);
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
        this.n.c(R.drawable.calls_decline, -1, -1041108, 1.0f, true, md6.M0(2131742757, null), false, false);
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
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: zsf
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator3) {
                float floatValue = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                ktf ktfVar = ktf.this;
                ktfVar.i0.setTranslationY(M2 * floatValue);
                int i = (int) (marginEnd - ((r0 + M) * floatValue));
                ViewGroup.MarginLayoutParams marginLayoutParams2 = marginLayoutParams;
                marginLayoutParams2.leftMargin = i;
                marginLayoutParams2.rightMargin = i;
                ktfVar.i0.requestLayout();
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
        animatorSet.addListener(new t38((Object) this, (Object) runnable, (byte) 25));
        animatorSet.start();
        pm.i3(new xsf(this, (byte) 7), 133L);
    }

    public final void j(cwf cwfVar, VoIPService voIPService) {
        if (!this.q0) {
            cwfVar.d(2, false, false);
            cwfVar.setOnBtnClickedListener(null);
            cwfVar.setEnabled(false);
        } else {
            cwfVar.setEnabled(true);
            if (voIPService.isFrontFaceCamera()) {
                cwfVar.d(2, !voIPService.isSwitchingCamera(), false);
            } else {
                cwfVar.d(2, voIPService.isSwitchingCamera(), false);
            }
            cwfVar.setOnBtnClickedListener(new k78((Object) this, (Object) voIPService, (Object) cwfVar, (byte) 19));
        }
    }

    public final void k(cwf cwfVar, VoIPService voIPService, boolean z) {
        cwfVar.d(1, voIPService.isMicMute(), false);
        usf usfVar = this.c0;
        boolean isMicMute = voIPService.isMicMute();
        ValueAnimator valueAnimator = usfVar.j0;
        if (z) {
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(usfVar.O, isMicMute ? 1.0f : 0.0f);
            usfVar.j0 = ofFloat;
            ofFloat.addUpdateListener(usfVar.k0);
            usfVar.j0.setDuration(150L);
            usfVar.j0.start();
        } else {
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            usfVar.O = isMicMute ? 1.0f : 0.0f;
            usfVar.invalidate();
        }
        cwfVar.setOnBtnClickedListener(new wsf(this, (byte) 4));
    }

    public final void l(final cwf cwfVar, final VoIPService voIPService) {
        VoipAudioManager voipAudioManager = VoipAudioManager.get();
        final int i = 0;
        if (voIPService.isBluetoothOn()) {
            cwfVar.d(4, false, false);
            i = 2;
        } else if (voipAudioManager.isSpeakerphoneOn()) {
            cwfVar.d(5, true, false);
        } else {
            cwfVar.d(5, false, false);
            i = 1;
        }
        cwfVar.setEnabled(true);
        cwfVar.setOnBtnClickedListener(new awf() { // from class: atf
            @Override // awf
            public final void b(bwf bwfVar) {
                if (VoIPService.getSharedInstance() != null) {
                    ktf ktfVar = ktf.this;
                    pm.r(ktfVar.V0);
                    ktfVar.U0 = false;
                    VoIPService.getSharedInstance().toggleSpeakerphoneOrShowRouteSheet(ktfVar.b, false, Integer.valueOf(i));
                    ktfVar.l(cwfVar, voIPService);
                }
            }
        });
    }

    public final void m(cwf cwfVar, VoIPService voIPService, boolean z) {
        if (!((this.q0 || this.p0) ? true : voIPService.isVideoAvailable())) {
            cwfVar.d(3, true, false);
            cwfVar.setOnClickListener(null);
            cwfVar.setEnabled(false);
            return;
        }
        if (!this.q0) {
            cwfVar.d(3, true, z);
        } else if (voIPService.isScreencast()) {
            cwfVar.d(3, false, z);
        } else {
            cwfVar.d(3, false, z);
        }
        cwfVar.setOnBtnClickedListener(new wsf(this, (byte) 5));
        cwfVar.setEnabled(true);
    }

    public final void o(boolean z, boolean z2) {
        boolean z3 = (this.q0 || this.p0) ? false : true;
        lp5 lp5Var = this.H;
        byte b = 8;
        if (!z) {
            lp5Var.animate().setListener(null).cancel();
            this.H.setTranslationY(0.0f);
            this.H.setAlpha(1.0f);
            this.H.setScaleX(1.0f);
            this.H.setScaleY(1.0f);
            this.H.setVisibility(z3 ? 0 : 8);
        } else if (z3) {
            if (lp5Var.getTag() == null) {
                this.H.animate().setListener(null).cancel();
                this.H.setVisibility(0);
                if (!this.F0) {
                    lp5 lp5Var2 = this.H;
                    if (z2) {
                        lp5Var2.setAlpha(0.0f);
                        this.H.animate().alpha(1.0f).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(150L).setInterpolator(q33.f).start();
                    } else {
                        lp5Var2.setAlpha(0.0f);
                        this.H.setTranslationY(-pm.M(135.0f));
                        this.H.animate().alpha(1.0f).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(150L).setInterpolator(q33.f).start();
                    }
                } else if (z2) {
                    this.H.setAlpha(0.0f);
                    this.H.setTranslationY(pm.M(48.0f));
                    this.H.setScaleX(0.1f);
                    this.H.setScaleY(0.1f);
                }
            }
        } else if (lp5Var.getTag() != null) {
            this.H.animate().setListener(null).cancel();
            this.H.setTranslationY(0.0f);
            this.H.animate().alpha(0.0f).setDuration(150L).scaleX(0.1f).scaleY(0.1f).setInterpolator(q33.f).setListener(new ctf(this, b)).start();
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
        cuf.c();
        y();
    }

    @Override // org.telegram.messenger.voip.VoIPService.StateListener
    public final void onSignalBarsCountChanged(int i) {
        uvf uvfVar;
        if (i > 0) {
            this.m1 = true;
        }
        if (this.J == null || (uvfVar = this.w) == null) {
            return;
        }
        int i2 = uvfVar.c0;
        if ((i2 == 2 || i2 == 3) && this.m1) {
            pm.i3(new aaf(this, i, (byte) 5), 400L);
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
        c53 c53Var = new c53(0, null, this.b);
        boolean[] zArr = new boolean[3];
        c53Var.V = md6.M0(2131742754, null);
        c53Var.X = charSequence;
        c53Var.p0 = md6.M0(2131747363, null);
        c53Var.q0 = null;
        c53Var.show();
        for (int i = 0; i < 3; i++) {
            if (zArr[i] && (textView = (TextView) c53Var.d(-(i + 1))) != null) {
                fwe.X(textView, eve.k7, c53Var.m1);
            }
        }
        c53Var.setCanceledOnTouchOutside(true);
        c53Var.setOnDismissListener(new vc8(this, (byte) 16));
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
        usf usfVar = this.c0;
        if (i != 0) {
            boolean z2 = (usfVar.getTag() == null || ((Integer) this.c0.getTag()).intValue() == 0) ? false : z;
            usf usfVar2 = this.c0;
            if (!z) {
                usfVar2.setVisibility(0);
            } else if (usfVar2.getTag() != null && ((Integer) this.c0.getTag()).intValue() == 0) {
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
                animatorSet3.playTogether(ObjectAnimator.ofFloat(this.c0, (Property<usf, Float>) View.ALPHA, 0.0f, 1.0f), ObjectAnimator.ofFloat(this.c0, (Property<usf, Float>) View.SCALE_X, 0.7f, 1.0f), ObjectAnimator.ofFloat(this.c0, (Property<usf, Float>) View.SCALE_Y, 0.7f, 1.0f));
                this.D0 = animatorSet3;
                animatorSet3.setDuration(150L).start();
            }
            if (this.c0.getTag() == null || ((Integer) this.c0.getTag()).intValue() != 2) {
                usf usfVar3 = this.c0;
                if (usfVar3.H < 0.0f) {
                    usfVar3.d(1.0f, 1.0f);
                    this.e0 = true;
                }
            }
            this.c0.c(i == 2, z2);
            this.e0 = i != 2;
        } else if (!z) {
            usfVar.setVisibility(8);
        } else if (usfVar.getTag() != null && ((Integer) this.c0.getTag()).intValue() != 0) {
            AnimatorSet animatorSet4 = this.D0;
            if (animatorSet4 != null) {
                animatorSet4.removeAllListeners();
                this.D0.cancel();
            }
            AnimatorSet animatorSet5 = new AnimatorSet();
            usf usfVar4 = this.c0;
            animatorSet5.playTogether(ObjectAnimator.ofFloat(usfVar4, (Property<usf, Float>) View.ALPHA, usfVar4.getAlpha(), 0.0f));
            if (this.c0.getTag() != null && ((Integer) this.c0.getTag()).intValue() == 2) {
                usf usfVar5 = this.c0;
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(usfVar5, (Property<usf, Float>) View.SCALE_X, usfVar5.getScaleX(), 0.7f);
                usf usfVar6 = this.c0;
                animatorSet5.playTogether(ofFloat, ObjectAnimator.ofFloat(usfVar6, (Property<usf, Float>) View.SCALE_Y, usfVar6.getScaleX(), 0.7f));
            }
            this.D0 = animatorSet5;
            animatorSet5.addListener(new ctf(this, (byte) 7));
            this.D0.setDuration(250L).setInterpolator(q33.f);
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
        w5b w5bVar = this.T0;
        if (z) {
            if (!z2) {
                this.Q0.f(true);
                this.R0.f(true);
                ViewPropertyAnimator translationY = this.I.animate().alpha(1.0f).setDuration(150L).translationY(0.0f);
                q33 q33Var = q33.f;
                translationY.setInterpolator(q33Var).start();
                this.J.animate().alpha(1.0f).setDuration(150L).translationY(0.0f).setInterpolator(q33Var).start();
                this.O.animate().alpha(1.0f).translationY(0.0f).setDuration(150L).setInterpolator(q33Var).start();
                this.L.animate().alpha(1.0f).translationY(0.0f).setDuration(150L).setInterpolator(q33Var).start();
                this.M.animate().alpha(1.0f).translationY(0.0f).setDuration(150L).setInterpolator(q33Var).start();
                this.R.animate().alpha(1.0f).translationY(0.0f).setDuration(150L).setInterpolator(q33Var).start();
                this.m0.animate().alpha(1.0f).translationY(0.0f).setDuration(150L).setInterpolator(q33Var).start();
                this.k0.animate().alpha(1.0f).setDuration(150L).setInterpolator(q33Var).start();
                this.l0.animate().alpha(1.0f).setDuration(150L).setInterpolator(q33Var).start();
                ValueAnimator ofFloat = ValueAnimator.ofFloat(this.B0, 1.0f);
                this.S0 = ofFloat;
                ofFloat.addUpdateListener(w5bVar);
                this.S0.setDuration(150L).setInterpolator(q33Var);
                this.S0.start();
                this.m0.setEnabled(true);
            }
        } else if (z2) {
            ViewPropertyAnimator duration = this.O.animate().alpha(0.0f).translationY(-pm.M(10.0f)).setDuration(150L);
            q33 q33Var2 = q33.f;
            duration.setInterpolator(q33Var2).start();
            this.L.animate().alpha(0.0f).translationY(-pm.M(10.0f)).setDuration(150L).setInterpolator(q33Var2).start();
            this.M.animate().alpha(0.0f).translationY(-pm.M(10.0f)).setDuration(150L).setInterpolator(q33Var2).start();
            this.R.animate().alpha(0.0f).translationY(-pm.M(10.0f)).setDuration(150L).setInterpolator(q33Var2).start();
            this.I.animate().alpha(0.0f).setDuration(150L).translationY(-pm.M(10.0f)).setInterpolator(q33Var2).start();
            this.J.animate().alpha(0.0f).setDuration(150L).translationY(-pm.M(10.0f)).setInterpolator(q33Var2).start();
            this.m0.animate().alpha(0.0f).translationY(pm.M(10.0f)).setDuration(150L).setInterpolator(q33Var2).start();
            this.k0.animate().alpha(0.0f).setDuration(150L).setInterpolator(q33Var2).start();
            this.l0.animate().alpha(0.0f).setDuration(150L).setInterpolator(q33Var2).start();
            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(this.B0, 0.0f);
            this.S0 = ofFloat2;
            ofFloat2.addUpdateListener(w5bVar);
            this.S0.setDuration(150L).setInterpolator(q33Var2);
            this.S0.start();
            pm.r(this.V0);
            this.U0 = false;
            this.m0.setEnabled(false);
            this.R0.f(true);
            i = jq7.f2;
            this.A0 = z;
            ftf ftfVar = this.x0;
            if (z) {
                ftfVar.setSystemUiVisibility(ftfVar.getSystemUiVisibility() | 4);
            } else {
                ftfVar.setSystemUiVisibility(ftfVar.getSystemUiVisibility() & (-5));
            }
            this.P0.animate().translationY((-pm.M(16.0f)) - (this.A0 ? pm.M(80.0f) : 0)).setDuration(150L).setStartDelay(i).setInterpolator(q33.f).start();
        }
        i = 0;
        this.A0 = z;
        ftf ftfVar2 = this.x0;
        if (z) {
        }
        this.P0.animate().translationY((-pm.M(16.0f)) - (this.A0 ? pm.M(80.0f) : 0)).setDuration(150L).setStartDelay(i).setInterpolator(q33.f).start();
    }

    public final void s() {
        if (VoIPService.getSharedInstance() != null) {
            xsf xsfVar = this.V0;
            pm.r(xsfVar);
            this.U0 = false;
            if (this.C0 && this.A0) {
                pm.i3(xsfVar, 3000L);
                this.U0 = true;
            }
        }
    }

    public final void t() {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            if (this.z0.isTouchExplorationEnabled()) {
                this.s.announceForAccessibility(!this.q0 ? md6.M0(2131754727, null) : md6.M0(2131754728, null));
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
                gtf gtfVar = new gtf(this, this.s.getContext(), r0[0], r0[1]);
                this.r0 = gtfVar;
                WindowInsets windowInsets = this.u0;
                if (windowInsets != null) {
                    gtfVar.setBottomPadding(windowInsets.getSystemWindowInsetBottom());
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
                q33 q33Var = q33.f;
                transitionSet.addTransition(duration.setInterpolator(q33Var)).addTransition(new ChangeBounds().setDuration(250L).setInterpolator(q33Var));
                transitionSet.excludeChildren(ivf.class, true);
                transitionSet.excludeChildren(cwf.class, true);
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
                xmc xmcVar = sharedInstance.privateCall;
                if (xmcVar != null && xmcVar.video && i == 15) {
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
                this.n.c(R.drawable.calls_decline, -1, -1041108, 1.0f, true, md6.M0(2131742757, null), false, z);
                this.n.setOnClickListener(new ysf(this, null == true ? 1 : 0));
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
    /* JADX WARN: Type inference failed for: r0v17, types: [vf0] */
    /* JADX WARN: Type inference failed for: r0v18, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r0v19 */
    /* JADX WARN: Type inference failed for: r0v20, types: [en] */
    /* JADX WARN: Type inference failed for: r0v35 */
    /* JADX WARN: Type inference failed for: r2v19, types: [vf0] */
    /* JADX WARN: Type inference failed for: r2v20, types: [vf0] */
    /* JADX WARN: Type inference failed for: r2v3, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r2v5, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r2v6, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r2v7, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r2v8, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r2v9, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r3v12, types: [int] */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v25 */
    /* JADX WARN: Type inference failed for: r6v0, types: [vf0[]] */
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
        dsb dsbVar;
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
            xc4.g(e, false);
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
                lw3.k(emojifyForCall[i2]);
                hw3 g = lw3.g(emojifyForCall[i2]);
                if (g != null) {
                    g.setBounds(z3 ? 1 : 0, z3 ? 1 : 0, pm.M(40.0f), pm.M(40.0f));
                    g.b();
                    int[] iArr = new int[1];
                    TextPaint textPaint = new TextPaint(1);
                    textPaint.setTextSize(pm.M(28.0f));
                    CharSequence m = lw3.m(emojifyForCall[i2], textPaint.getFontMetricsInt(), z3, iArr, z3 ? 1 : 0);
                    boolean z4 = m instanceof Spannable;
                    int i3 = this.a;
                    if (z4) {
                        Spannable spannable = (Spannable) m;
                        iw3[] iw3VarArr = (iw3[]) spannable.getSpans(z3 ? 1 : 0, spannable.length(), iw3.class);
                        pn[] pnVarArr = (pn[]) spannable.getSpans(z3 ? 1 : 0, spannable.length(), pn.class);
                        if (iw3VarArr != null) {
                            if ((iArr[z3 ? 1 : 0] - iw3VarArr.length) - (pnVarArr == null ? z3 ? 1 : 0 : pnVarArr.length) <= 0) {
                                int length = iw3VarArr.length;
                                int i4 = z3 ? 1 : 0;
                                ?? r3 = z3;
                                while (i4 < length) {
                                    iw3 iw3Var = iw3VarArr[i4];
                                    m5c m5cVar = new m5c();
                                    m5cVar.short_name = "StaticEmoji";
                                    jpd n0 = ut6.e0(i3).n0(m5cVar, Integer.valueOf((int) r3), false, true, new tg9(this, (byte) 28));
                                    if (n0 != null) {
                                        String replace = iw3Var.d.replace("️", "");
                                        ArrayList<dsb> arrayList = n0.documents;
                                        int size = arrayList.size();
                                        int i5 = 0;
                                        while (true) {
                                            if (i5 >= size) {
                                                strArr = emojifyForCall;
                                                i = length;
                                                dsbVar = null;
                                                break;
                                            }
                                            dsb dsbVar2 = arrayList.get(i5);
                                            i5++;
                                            strArr = emojifyForCall;
                                            dsbVar = dsbVar2;
                                            ArrayList<dsb> arrayList2 = arrayList;
                                            i = length;
                                            if (TextUtils.equals(n57.W(dsbVar, null, null).replace("️", ""), replace)) {
                                                break;
                                            }
                                            length = i;
                                            emojifyForCall = strArr;
                                            arrayList = arrayList2;
                                        }
                                        if (dsbVar != null) {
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
                        dsbVar = null;
                        if (dsbVar == null) {
                            Drawable drawable = drawableArr[i2];
                            if ((drawable instanceof en) && ((en) drawable).h() == dsbVar.id) {
                                r0 = (en) drawableArr[i2];
                            } else {
                                en enVar = new en(21, i3, dsbVar);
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
                    dsbVar = null;
                    if (dsbVar == null) {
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
                if (drawable2 instanceof hw3) {
                    z2 = ((hw3) drawable2).a();
                } else {
                    if ((drawable2 instanceof en) && (vmVar = ((en) drawable2).k) != null) {
                        Drawable drawable3 = vmVar.e0;
                        if (!(drawable3 instanceof hw3) || ((hw3) drawable3).a()) {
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
                            qm8.u(r6[i8].animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f), q33.k, 250L);
                        }
                    }
                }
                this.R0.postDelayed(new xsf(this, (byte) 9), 1000L);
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
        d51 d51Var = this.O;
        if (i2 != i) {
            pm.Q3(d51Var, i);
        } else {
            d51Var.setImageResource(i);
        }
        this.N = i;
    }

    public final void x() {
        this.n0.setColor(im2.p(-16777216, (int) (this.B0 * 102.0f * this.I0)));
        this.o0.setColor(im2.p(-16777216, (int) (127.5f * this.I0)));
        htf htfVar = this.s;
        if (htfVar != null) {
            htfVar.invalidate();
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
    /* JADX WARN: Removed duplicated region for block: B:274:0x0bd2  */
    /* JADX WARN: Removed duplicated region for block: B:281:0x0bf0  */
    /* JADX WARN: Removed duplicated region for block: B:289:0x0cb7  */
    /* JADX WARN: Removed duplicated region for block: B:304:0x0d2e  */
    /* JADX WARN: Removed duplicated region for block: B:309:0x0d49 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:314:0x0d54  */
    /* JADX WARN: Removed duplicated region for block: B:317:0x0d5b  */
    /* JADX WARN: Removed duplicated region for block: B:322:0x0d88  */
    /* JADX WARN: Removed duplicated region for block: B:325:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:326:0x0d6d  */
    /* JADX WARN: Removed duplicated region for block: B:332:0x0c67  */
    /* JADX WARN: Removed duplicated region for block: B:336:0x0be5  */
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
        usf usfVar;
        usf usfVar2;
        boolean z7;
        boolean z8;
        boolean z9;
        fvf fvfVar;
        VideoSink videoSink;
        boolean isMicMute;
        int i3;
        int remoteAudioState;
        int i4;
        int remoteVideoState;
        boolean z10;
        xmc xmcVar;
        VoIPService.SharedUIParams sharedUIParams;
        q33 q33Var;
        Layout layout;
        int lineCount;
        float f;
        float f2;
        xmc xmcVar2;
        float f3;
        boolean z11;
        boolean z12;
        TextView textView;
        byte b;
        if (this.J0 || this.H0) {
            return;
        }
        boolean z13 = true;
        z13 = true;
        boolean z14 = this.t0 != -1;
        VoIPServiceState sharedState = VoIPService.getSharedState();
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        int i5 = this.s0;
        w8d w8dVar = this.d;
        int i6 = 2;
        if (i5 == 1 || i5 == 2) {
            this.J.b(md6.M0(2131742765, null), true, z14);
        } else {
            if (i5 != 3) {
                if (i5 == 4) {
                    this.J.b(md6.M0(2131742754, null), false, z14);
                    VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                    String lastError = sharedInstance2 != null ? sharedInstance2.getLastError() : Instance.ERROR_UNKNOWN;
                    if (TextUtils.equals(lastError, Instance.ERROR_UNKNOWN)) {
                        pm.i3(new xsf(this, (byte) 2), 1000L);
                    } else if (TextUtils.equals(lastError, Instance.ERROR_INCOMPATIBLE)) {
                        p(pm.X2(md6.a0("VoipPeerIncompatible", null, 2131742609, wu2.m(0, w8dVar.first_name, w8dVar.last_name))));
                    } else if (TextUtils.equals(lastError, Instance.ERROR_PEER_OUTDATED)) {
                        if (this.X0) {
                            String a0 = md6.a0("VoipPeerVideoOutdated", null, 2131742607, hif.k(w8dVar, true));
                            boolean[] zArr = new boolean[1];
                            c53 c53Var = new c53(0, null, this.b);
                            boolean[] zArr2 = new boolean[3];
                            c53Var.V = md6.M0(2131742754, null);
                            c53Var.X = pm.X2(a0);
                            String M0 = md6.M0(2131752532, null);
                            wsf wsfVar = new wsf(this, (byte) 1);
                            c53Var.r0 = M0;
                            c53Var.s0 = wsfVar;
                            String M02 = md6.M0(2131742606, null);
                            qo9 qo9Var = new qo9((Object) this, (Object) zArr, (byte) 29);
                            c53Var.p0 = M02;
                            c53Var.q0 = qo9Var;
                            c53Var.show();
                            for (int i7 = 0; i7 < 3; i7++) {
                                if (zArr2[i7] && (textView = (TextView) c53Var.d(-(i7 + 1))) != null) {
                                    fwe.X(textView, eve.k7, c53Var.m1);
                                }
                            }
                            c53Var.setCanceledOnTouchOutside(true);
                            c53Var.setOnDismissListener(new ch(this, zArr, (byte) 17));
                        } else {
                            p(pm.X2(md6.a0("VoipPeerOutdated", null, 2131742608, hif.k(w8dVar, true))));
                        }
                    } else if (TextUtils.equals(lastError, Instance.ERROR_PRIVACY)) {
                        p(pm.X2(md6.a0(null, null, 2131752549, wu2.m(0, w8dVar.first_name, w8dVar.last_name))));
                        sk.i0(this.b, this.a, w8dVar.id);
                    } else if (TextUtils.equals(lastError, Instance.ERROR_AUDIO_IO)) {
                        p("Error initializing audio hardware");
                    } else if (TextUtils.equals(lastError, Instance.ERROR_LOCALIZED)) {
                        this.x0.b();
                    } else if (TextUtils.equals(lastError, Instance.ERROR_CONNECTION_SERVICE)) {
                        p(md6.M0(2131742756, null));
                    } else {
                        pm.i3(new xsf(this, (byte) 1), 1000L);
                    }
                } else if (i5 != 5) {
                    switch (i5) {
                        case 11:
                            boolean z15 = sharedInstance != null && sharedInstance.hasRate();
                            this.h0.c();
                            if (!z15 || this.J0) {
                                pm.i3(new xsf(this, (byte) 0), 200L);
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
                                    pm.i3(new nsf(this, sharedInstance, true ? (byte) 1 : (byte) 0), 2L);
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
                                    this.Y.a(new vsf(this, sharedInstance, b), false);
                                }
                                this.U.setVisibility(b);
                                up0 up0Var = this.U;
                                wsf wsfVar2 = new wsf(this, b);
                                c49[] c49VarArr = (c49[]) up0Var.d;
                                up0Var.e = wsfVar2;
                                ey9 ey9Var = (ey9) up0Var.c;
                                ey9Var.setVisibility(b);
                                ((FrameLayout) up0Var.b).setVisibility(b);
                                AnimatorSet animatorSet = new AnimatorSet();
                                Property property = View.ALPHA;
                                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(ey9Var, (Property<ey9, Float>) property, 0.0f, 1.0f);
                                Property property2 = View.SCALE_X;
                                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(ey9Var, (Property<ey9, Float>) property2, 0.7f, 1.0f);
                                Property property3 = View.SCALE_Y;
                                ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(ey9Var, (Property<ey9, Float>) property3, 0.7f, 1.0f);
                                float f4 = 0.0f;
                                Property property4 = View.TRANSLATION_Y;
                                animatorSet.playTogether(ofFloat, ofFloat2, ofFloat3, ObjectAnimator.ofFloat(ey9Var, (Property<ey9, Float>) property4, pm.M(24.0f), 0.0f));
                                animatorSet.setInterpolator(q33.f);
                                animatorSet.setDuration(250L);
                                int i9 = 0;
                                while (i9 < c49VarArr.length) {
                                    AnimatorSet animatorSet2 = new AnimatorSet();
                                    c49VarArr[i9].setAlpha(f4);
                                    float[] fArr = new float[i6];
                                    // fill-array-data instruction
                                    fArr[0] = 0.0f;
                                    fArr[1] = 1.0f;
                                    ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(c49VarArr[i9], (Property<c49, Float>) property, fArr);
                                    float[] fArr2 = new float[i6];
                                    // fill-array-data instruction
                                    fArr2[0] = 0.3f;
                                    fArr2[1] = 1.0f;
                                    ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(c49VarArr[i9], (Property<c49, Float>) property2, fArr2);
                                    AnimatorSet animatorSet3 = animatorSet;
                                    float[] fArr3 = new float[i6];
                                    // fill-array-data instruction
                                    fArr3[0] = 0.3f;
                                    fArr3[1] = 1.0f;
                                    ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat(c49VarArr[i9], (Property<c49, Float>) property3, fArr3);
                                    c49 c49Var = c49VarArr[i9];
                                    Property property5 = property3;
                                    float[] fArr4 = new float[i6];
                                    fArr4[0] = pm.M(30.0f);
                                    fArr4[1] = 0.0f;
                                    ObjectAnimator ofFloat7 = ObjectAnimator.ofFloat(c49Var, (Property<c49, Float>) property4, fArr4);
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
                                    q33 q33Var2 = q33.f;
                                    duration.setInterpolator(q33Var2).setListener(new ph4(this.S)).start();
                                    this.R.animate().scaleX(1.0f).scaleY(1.0f).translationY(0.0f).setInterpolator(q33Var2).setDuration(250L).start();
                                    this.V.animate().alpha(0.0f).scaleY(0.7f).scaleX(0.7f).translationY(-pm.M(120.0f)).setListener(new ph4(this.S)).setDuration(250L).setInterpolator(q33Var2).start();
                                }
                                for (vf0 vf0Var : this.Z) {
                                    vf0Var.animate().alpha(0.0f).scaleX(0.0f).scaleY(0.0f).setInterpolator(q33.f).setDuration(250L).start();
                                }
                                this.I.animate().alpha(0.0f).setDuration(70L).setListener(new ctf(this, (byte) 5)).start();
                                ViewPropertyAnimator alpha = this.O.animate().alpha(0.0f);
                                q33 q33Var3 = q33.f;
                                qm8.u(alpha, q33Var3, 250L);
                                this.O.setVisibility(8);
                                this.J.d(false, true);
                                this.J.c(false);
                                gvf gvfVar = this.J.d;
                                gvfVar.n = true;
                                gvfVar.invalidate();
                                lp5 lp5Var = this.H;
                                lp5Var.setShowWaves(false);
                                AnimatorSet animatorSet4 = lp5Var.c;
                                if (animatorSet4 != null) {
                                    animatorSet4.cancel();
                                }
                                AnimatorSet animatorSet5 = new AnimatorSet();
                                lp5Var.c = animatorSet5;
                                Property property6 = View.ALPHA;
                                float[] fArr5 = new float[i11];
                                fArr5[0] = lp5Var.getAlpha();
                                fArr5[1] = 1.0f;
                                ObjectAnimator ofFloat8 = ObjectAnimator.ofFloat(lp5Var, (Property<lp5, Float>) property6, fArr5);
                                Property property7 = View.TRANSLATION_Y;
                                float[] fArr6 = new float[i11];
                                fArr6[0] = lp5Var.getTranslationY();
                                fArr6[1] = -pm.M(24.0f);
                                ObjectAnimator ofFloat9 = ObjectAnimator.ofFloat(lp5Var, (Property<lp5, Float>) property7, fArr6);
                                Property property8 = View.SCALE_X;
                                float[] fArr7 = new float[3];
                                fArr7[0] = lp5Var.getScaleX();
                                fArr7[1] = 0.9f;
                                fArr7[i11] = 1.0f;
                                ObjectAnimator ofFloat10 = ObjectAnimator.ofFloat(lp5Var, (Property<lp5, Float>) property8, fArr7);
                                Property property9 = View.SCALE_Y;
                                float[] fArr8 = new float[3];
                                fArr8[0] = lp5Var.getScaleY();
                                fArr8[1] = 0.9f;
                                fArr8[i11] = 1.0f;
                                ObjectAnimator ofFloat11 = ObjectAnimator.ofFloat(lp5Var, (Property<lp5, Float>) property9, fArr8);
                                Animator[] animatorArr2 = new Animator[4];
                                animatorArr2[0] = ofFloat8;
                                animatorArr2[1] = ofFloat9;
                                animatorArr2[i11] = ofFloat10;
                                animatorArr2[3] = ofFloat11;
                                animatorSet5.playTogether(animatorArr2);
                                lp5Var.c.setInterpolator(q33Var3);
                                lp5Var.c.setDuration(300L);
                                lp5Var.c.setStartDelay(250L);
                                lp5Var.c.start();
                                u(true);
                                this.n.setVisibility(4);
                                this.d0.setAlpha(0.0f);
                                this.d0.setVisibility(8);
                                this.c0.setAlpha(0.0f);
                                this.c0.setVisibility(8);
                                gtf gtfVar = this.r0;
                                if (gtfVar != null) {
                                    gtfVar.a(false, false);
                                }
                                this.P0.animate().alpha(0.0f).setDuration(250L).start();
                                break;
                            }
                            break;
                        case 12:
                            if (this.t0 != 12) {
                                this.J.b(md6.M0(2131742755, null), true, z14);
                                break;
                            }
                            break;
                        case 13:
                            this.J.b(md6.M0(2131742564, null), true, z14);
                            break;
                        case 14:
                            this.J.b(md6.M0(2131742592, null), true, z14);
                            break;
                        case 15:
                            this.i0.setRetryMod(false);
                            if (sharedState != null) {
                                if (sharedState.isConference()) {
                                    this.J.b(md6.M0(2131742644, null), false, z14);
                                    this.i0.setTranslationY(0.0f);
                                } else if (sharedState.isCallingVideo()) {
                                    this.J.b(md6.M0(2131742643, null), false, z14);
                                    this.i0.setTranslationY(-pm.M(60.0f));
                                }
                                z = false;
                                z2 = false;
                                break;
                            }
                            this.J.b(md6.M0(2131742646, null), false, z14);
                            this.i0.setTranslationY(0.0f);
                            z = false;
                            z2 = false;
                        case 16:
                            if (this.t0 != 16) {
                                this.J.b(md6.M0(2131742591, null), true, z14);
                                break;
                            }
                            break;
                        case 17:
                            this.J.b(md6.M0(2131742838, null), false, z14);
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
                    boolean z16 = this.p0 || this.q0;
                    if (sharedInstance != null) {
                        this.p0 = sharedInstance.getRemoteVideoState() == 2;
                        if (sharedInstance.getVideoState(false) != 2) {
                            z11 = true;
                            if (sharedInstance.getVideoState(false) != 1) {
                                z12 = false;
                                this.q0 = z12;
                                if (z12 && !this.X0) {
                                    this.X0 = z11;
                                }
                            }
                        } else {
                            z11 = true;
                        }
                        z12 = z11;
                        this.q0 = z12;
                        if (z12) {
                            this.X0 = z11;
                        }
                    }
                    if (z14) {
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
                        fvf fvfVar2 = this.g0;
                        if (z14) {
                            fvfVar2.animate().alpha(f3).setDuration(250L).start();
                        } else {
                            fvfVar2.animate().cancel();
                            this.g0.setAlpha(f3);
                        }
                        if (!this.g0.d.c.S && !this.L0) {
                            i = 0;
                            this.p0 = false;
                            if (!this.q0 || this.p0) {
                                this.w.setVisibility(4);
                            } else {
                                this.w.setVisibility(i);
                                fvf fvfVar3 = this.g0;
                                if (z14) {
                                    fvfVar3.animate().alpha(0.0f).setDuration(250L).start();
                                } else {
                                    fvfVar3.animate().cancel();
                                    this.g0.setAlpha(0.0f);
                                }
                            }
                            z3 = this.q0;
                            if (z3 || !this.p0) {
                                this.K0 = false;
                            }
                            z4 = (z3 || !this.K0 || pm.J1(this.b)) ? false : true;
                            o(z14, z16);
                            M = this.H.getTag() != null ? 0 : pm.M(135.0f) + pm.M(12.0f);
                            if (z14) {
                                this.i0.setVisibility(z13 ? 0 : 8);
                            } else {
                                if (z13 && this.i0.getTag() == null) {
                                    this.i0.animate().setListener(null).cancel();
                                    if (this.i0.getVisibility() == 8) {
                                        this.i0.setVisibility(0);
                                        this.i0.setAlpha(0.0f);
                                    }
                                    this.i0.animate().alpha(1.0f);
                                }
                                if (!z13 && this.i0.getTag() != null) {
                                    this.i0.animate().setListener(null).cancel();
                                    this.i0.animate().setListener(new ctf(this, (byte) 9)).alpha(0.0f);
                                }
                            }
                            this.i0.setEnabled(z13);
                            this.i0.setTag(!z13 ? 1 : null);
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
                            boolean z17 = i12 == 11 && this.A0;
                            boolean z18 = (!z13 || i12 == 16 || i12 == 11 || i12 == 12 || i12 == 14 || i12 == 6 || !this.A0 || sharedInstance == null || (xmcVar2 = sharedInstance.privateCall) == null || !xmcVar2.conference_supported) ? false : true;
                            ImageView imageView = this.L;
                            if (z14) {
                                imageView.setVisibility(z17 ? 0 : 8);
                                this.L.setAlpha(z17 ? 1.0f : 0.0f);
                                this.M.setVisibility(z18 ? 0 : 8);
                                this.M.setAlpha(z18 ? 1.0f : 0.0f);
                                this.P0.setTranslationY((-pm.M(16.0f)) - (this.A0 ? pm.M(80.0f) : 0));
                            } else {
                                if (z17) {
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
                                if (z18) {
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
                                this.P0.animate().translationY((-pm.M(16.0f)) - (this.A0 ? pm.M(80.0f) : 0)).setDuration(150L).setInterpolator(q33.f).start();
                            }
                            i2 = this.s0;
                            if (i2 != 10 && i2 != 11) {
                                u(z14);
                            }
                            if (z2) {
                                this.J.e(z14);
                            }
                            this.J.d(z, z14);
                            if (this.H.getVisibility() == 0 && this.F0) {
                                M += pm.M(24.0f);
                                layout = this.X.getLayout();
                                if (layout != null && (lineCount = layout.getLineCount()) > 2) {
                                    M = op1.i(lineCount, 2, pm.M(20.0f), M);
                                }
                            }
                            if (this.s0 == 11 && !this.q0 && !this.p0) {
                                M -= pm.M(24.0f);
                            }
                            if (!this.q0 || this.p0) {
                                M -= pm.M(60.0f);
                            }
                            if (z14) {
                                z6 = z16;
                                this.b0.setTranslationY(M);
                            } else {
                                if (this.F0 && (this.q0 || this.p0)) {
                                    ViewPropertyAnimator duration2 = this.b0.animate().setStartDelay(0L).alpha(0.0f).setDuration(150L);
                                    q33 q33Var4 = q33.f;
                                    duration2.setInterpolator(q33Var4).start();
                                    q33Var = q33Var4;
                                    z6 = z16;
                                } else {
                                    z6 = z16;
                                    ViewPropertyAnimator duration3 = this.b0.animate().setStartDelay(250L).alpha(1.0f).setDuration(150L);
                                    q33Var = q33.f;
                                    duration3.setInterpolator(q33Var).start();
                                }
                                if (M != this.y0) {
                                    this.b0.animate().setStartDelay(this.s0 == 11 ? 250L : 0L).translationY(M).setDuration(200L).setInterpolator(q33Var).start();
                                }
                            }
                            this.y0 = M;
                            boolean z19 = sharedInstance == null && sharedInstance.isScreencast();
                            int i13 = this.s0;
                            this.G0 = i13 == 11 && i13 != 17 && ((this.q0 && !z19) || this.p0);
                            if (sharedInstance != null) {
                                if (this.q0) {
                                    sharedInstance.sharedUIParams.tapToVideoTooltipWasShowed = true;
                                }
                                this.h0.setIsScreencast(sharedInstance.isScreencast());
                                this.h0.d.setMirror(sharedInstance.isFrontFaceCamera());
                                VideoSink videoSink2 = (!this.q0 || sharedInstance.isScreencast()) ? null : this.h0.d;
                                if (!this.o1 || (fvfVar = this.n1) == null) {
                                    if (z4) {
                                        videoSink = this.f0;
                                        sharedInstance.setSinks(videoSink2, videoSink);
                                        if (z14) {
                                            xtf xtfVar = this.P0;
                                            xtfVar.f = false;
                                            if (!xtfVar.e && xtfVar.getParent() != null) {
                                                TransitionManager.beginDelayedTransition(xtfVar, xtfVar.d);
                                            }
                                        }
                                        isMicMute = sharedInstance.isMicMute();
                                        xtf xtfVar2 = this.P0;
                                        if (isMicMute) {
                                            xtfVar2.c("self-muted");
                                        } else {
                                            xtfVar2.a(R.drawable.calls_mute_mini, md6.M0(2131742632, null), "self-muted");
                                        }
                                        if ((!this.q0 || this.p0) && (((i3 = this.s0) == 3 || i3 == 5) && sharedInstance.getCallDuration() > 500)) {
                                            remoteAudioState = sharedInstance.getRemoteAudioState();
                                            xtf xtfVar3 = this.P0;
                                            if (remoteAudioState != 0) {
                                                i4 = 1;
                                                xtfVar3.a(R.drawable.calls_mute_mini, md6.a0("VoipUserMicrophoneIsOff", null, 2131742573, xtfVar3.b(hif.k(w8dVar, true))), "muted");
                                            } else {
                                                i4 = 1;
                                                xtfVar3.c("muted");
                                            }
                                            remoteVideoState = sharedInstance.getRemoteVideoState();
                                            xtf xtfVar4 = this.P0;
                                            if (remoteVideoState != 0) {
                                                Object[] objArr = new Object[i4];
                                                objArr[0] = xtfVar4.b(hif.k(w8dVar, i4));
                                                xtfVar4.a(R.drawable.calls_camera_mini, md6.a0("VoipUserCameraIsOff", null, 2131742574, objArr), MediaStreamTrack.VIDEO_TRACK_KIND);
                                            } else {
                                                xtfVar4.c(MediaStreamTrack.VIDEO_TRACK_KIND);
                                            }
                                        } else {
                                            int remoteAudioState2 = sharedInstance.getRemoteAudioState();
                                            xtf xtfVar5 = this.P0;
                                            if (remoteAudioState2 == 0) {
                                                xtfVar5.a(R.drawable.calls_mute_mini, md6.a0("VoipUserMicrophoneIsOff", null, 2131742573, xtfVar5.b(hif.k(w8dVar, true))), "muted");
                                            } else {
                                                xtfVar5.c("muted");
                                            }
                                            this.P0.c(MediaStreamTrack.VIDEO_TRACK_KIND);
                                        }
                                        if (this.P0.getChildCount() == 0 && this.p0 && (xmcVar = sharedInstance.privateCall) != null && !xmcVar.video) {
                                            sharedUIParams = sharedInstance.sharedUIParams;
                                            if (!sharedUIParams.tapToVideoTooltipWasShowed) {
                                                sharedUIParams.tapToVideoTooltipWasShowed = true;
                                                this.Q0.setTranslationY(-((this.s.getMeasuredHeight() - this.m0.getY()) + pm.M(6.0f)));
                                                this.Q0.q(0.0f, this.f.getX() + this.m0.getX() + pm.M(14.0f));
                                                this.Q0.y();
                                                z10 = true;
                                                if (z14) {
                                                    xtf xtfVar6 = this.P0;
                                                    if (xtfVar6.f) {
                                                        xtfVar6.e = z10;
                                                        pm.i3(new fpf(xtfVar6, (byte) 7), 700L);
                                                    }
                                                    xtfVar6.f = false;
                                                }
                                            }
                                        }
                                        if (this.P0.getChildCount() != 0) {
                                            z10 = true;
                                            this.Q0.f(true);
                                            if (z14) {
                                            }
                                        }
                                        z10 = true;
                                        if (z14) {
                                        }
                                    } else {
                                        fvfVar = this.g0;
                                    }
                                }
                                videoSink = fvfVar.d;
                                sharedInstance.setSinks(videoSink2, videoSink);
                                if (z14) {
                                }
                                isMicMute = sharedInstance.isMicMute();
                                xtf xtfVar22 = this.P0;
                                if (isMicMute) {
                                }
                                if (this.q0) {
                                }
                                remoteAudioState = sharedInstance.getRemoteAudioState();
                                xtf xtfVar32 = this.P0;
                                if (remoteAudioState != 0) {
                                }
                                remoteVideoState = sharedInstance.getRemoteVideoState();
                                xtf xtfVar42 = this.P0;
                                if (remoteVideoState != 0) {
                                }
                                if (this.P0.getChildCount() == 0) {
                                    sharedUIParams = sharedInstance.sharedUIParams;
                                    if (!sharedUIParams.tapToVideoTooltipWasShowed) {
                                    }
                                }
                                if (this.P0.getChildCount() != 0) {
                                }
                                z10 = true;
                                if (z14) {
                                }
                            }
                            childsHight = this.P0.getChildsHight();
                            usfVar = this.d0;
                            if (usfVar.getParent() == null && z14) {
                                usfVar.a0 = childsHight;
                            } else {
                                usfVar.a0 = childsHight;
                            }
                            usfVar2 = this.c0;
                            if (usfVar2.getParent() == null && z14) {
                                usfVar2.a0 = childsHight;
                            } else {
                                usfVar2.a0 = childsHight;
                            }
                            this.c0.setUiVisible(this.A0);
                            this.d0.setUiVisible(this.A0);
                            if (this.q0) {
                                z7 = true;
                                q(0, z14);
                            } else if (!this.p0 || this.K0) {
                                z7 = true;
                                q(1, z14);
                            } else {
                                q(2, z14);
                                z7 = true;
                            }
                            usf usfVar3 = this.d0;
                            if (z4) {
                                if (usfVar3.getTag() != null) {
                                    this.d0.setIsActive(false);
                                    this.d0.animate().alpha(0.0f).scaleX(0.5f).scaleY(0.5f).setListener(new ctf(this, (byte) 6)).setDuration(150L).setInterpolator(q33.f).start();
                                    this.d0.setTag(null);
                                }
                            } else if (usfVar3.getTag() == null) {
                                this.d0.setIsActive(z7);
                                if (this.d0.getVisibility() != 0) {
                                    this.d0.setVisibility(0);
                                    this.d0.setAlpha(0.0f);
                                    this.d0.setScaleX(0.5f);
                                    this.d0.setScaleY(0.5f);
                                }
                                this.d0.animate().setListener(null).cancel();
                                usf usfVar4 = this.d0;
                                usfVar4.g0 = true;
                                usfVar4.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).setInterpolator(q33.f).setStartDelay(150L).withEndAction(new xsf(this, (byte) 3)).start();
                                this.d0.setTag(1);
                            }
                            this.c0.a();
                            this.d0.a();
                            w();
                            if (this.s0 == 3) {
                                rvf rvfVar = this.x;
                                if (rvfVar.O && !rvfVar.H) {
                                    rvfVar.H = true;
                                    int M3 = pm.M(12.0f);
                                    rvfVar.J = M3;
                                    ValueAnimator ofInt = ValueAnimator.ofInt(0, M3);
                                    rvfVar.c = ofInt;
                                    ofInt.addUpdateListener(new qvf(rvfVar, (byte) 0));
                                    rvfVar.c.setInterpolator(q33.g);
                                    rvfVar.c.setDuration(200L);
                                    rvfVar.c.start();
                                }
                                this.H.a();
                                int i14 = this.w.c0;
                                if (i14 != 2 && i14 != 3) {
                                    int[] iArr2 = new int[2];
                                    this.H.getLocationOnScreen(iArr2);
                                    z8 = true;
                                    this.w.b(pm.M(106.0f) + iArr2[0], pm.M(106.0f) + iArr2[1], this.t0 != -1);
                                    z9 = (!this.q0 || this.p0) ? z8 : false;
                                    this.y.setState(z9);
                                    this.x.setState(z9);
                                    this.r.e(z9);
                                    if (this.p0 && !z6 && this.j0) {
                                        this.j0 = false;
                                        if (sharedInstance != null) {
                                            sharedInstance.playStartRecordSound();
                                        }
                                    }
                                    View view = this.l0;
                                    if (z9) {
                                        if (view.getVisibility() != 0) {
                                            this.l0.setVisibility(0);
                                            this.k0.setVisibility(0);
                                        }
                                    } else if (view.getVisibility() != 4) {
                                        this.l0.setVisibility(4);
                                        this.k0.setVisibility(4);
                                    }
                                    xsf xsfVar = this.W0;
                                    pm.r(xsfVar);
                                    if (this.s0 == 3) {
                                        pm.i3(xsfVar, 10000L);
                                        return;
                                    }
                                    return;
                                }
                            }
                            z8 = true;
                            if (this.q0) {
                            }
                            this.y.setState(z9);
                            this.x.setState(z9);
                            this.r.e(z9);
                            if (this.p0) {
                                this.j0 = false;
                                if (sharedInstance != null) {
                                }
                            }
                            View view2 = this.l0;
                            if (z9) {
                            }
                            xsf xsfVar2 = this.W0;
                            pm.r(xsfVar2);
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
                    o(z14, z16);
                    if (this.H.getTag() != null) {
                    }
                    if (z14) {
                    }
                    this.i0.setEnabled(z13);
                    this.i0.setTag(!z13 ? 1 : null);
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
                    if (!z13) {
                    }
                    ImageView imageView3 = this.L;
                    if (z14) {
                    }
                    i2 = this.s0;
                    if (i2 != 10) {
                        u(z14);
                    }
                    if (z2) {
                    }
                    this.J.d(z, z14);
                    if (this.H.getVisibility() == 0) {
                        M += pm.M(24.0f);
                        layout = this.X.getLayout();
                        if (layout != null) {
                            M = op1.i(lineCount, 2, pm.M(20.0f), M);
                        }
                    }
                    if (this.s0 == 11) {
                        M -= pm.M(24.0f);
                    }
                    if (!this.q0) {
                    }
                    M -= pm.M(60.0f);
                    if (z14) {
                    }
                    this.y0 = M;
                    if (sharedInstance == null) {
                    }
                    int i132 = this.s0;
                    this.G0 = i132 == 11 && i132 != 17 && ((this.q0 && !z19) || this.p0);
                    if (sharedInstance != null) {
                    }
                    childsHight = this.P0.getChildsHight();
                    usfVar = this.d0;
                    if (usfVar.getParent() == null) {
                    }
                    usfVar.a0 = childsHight;
                    usfVar2 = this.c0;
                    if (usfVar2.getParent() == null) {
                    }
                    usfVar2.a0 = childsHight;
                    this.c0.setUiVisible(this.A0);
                    this.d0.setUiVisible(this.A0);
                    if (this.q0) {
                    }
                    usf usfVar32 = this.d0;
                    if (z4) {
                    }
                    this.c0.a();
                    this.d0.a();
                    w();
                    if (this.s0 == 3) {
                    }
                    z8 = true;
                    if (this.q0) {
                    }
                    this.y.setState(z9);
                    this.x.setState(z9);
                    this.r.e(z9);
                    if (this.p0) {
                    }
                    View view22 = this.l0;
                    if (z9) {
                    }
                    xsf xsfVar22 = this.W0;
                    pm.r(xsfVar22);
                    if (this.s0 == 3) {
                    }
                }
            }
            v(z14);
            if (this.s0 == 5) {
                z = this.v0;
                if (!z && this.t0 != 5) {
                    this.J.b(md6.M0(2131742765, null), true, z14);
                }
                z13 = false;
                z2 = false;
                if (this.r0 == null) {
                }
            } else {
                z2 = true;
                this.v0 = true;
                z = false;
                z13 = false;
                if (this.r0 == null) {
                }
            }
        }
        z = false;
        z13 = false;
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

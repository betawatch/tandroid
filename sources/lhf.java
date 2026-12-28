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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class lhf implements VoIPService.StateListener, uv7 {
    public static lhf p1;
    public boolean C0;
    public AnimatorSet D0;
    public boolean E0;
    public boolean F0;
    public boolean G0;
    public qu5 H;
    public boolean H0;
    public TextView I;
    public float I0;
    public gjf J;
    public boolean J0;
    public zc K;
    public boolean K0;
    public ImageView L;
    public boolean L0;
    public ImageView M;
    public boolean M0;
    public int N;
    public long N0;
    public u51 O;
    public int P;
    public aif P0;
    public u6f Q;
    public zjf Q0;
    public jhf R;
    public zjf R0;
    public FrameLayout S;
    public ValueAnimator S0;
    public u8 T;
    public fq0 U;
    public boolean U0;
    public f7 V;
    public TextView W;
    public vy0 X;
    public boolean X0;
    public z64 Y;
    public float Y0;
    public float Z0;
    public final int a;
    public float a1;
    public Activity b;
    public jhf b0;
    public float b1;
    public final qzc c;
    public ugf c0;
    public float c1;
    public final qzc d;
    public ugf d0;
    public boolean d1;
    public gkf e;
    public boolean e0;
    public float e1;
    public gkf f;
    public die f0;
    public float f1;
    public jjf g0;
    public int g1;
    public gkf h;
    public jjf h0;
    public int h1;
    public o4 i0;
    public boolean j0;
    public boolean j1;
    public View k0;
    public boolean k1;
    public View l0;
    public ValueAnimator l1;
    public kgf m0;
    public boolean m1;
    public khf n;
    public jjf n1;
    public boolean o1;
    public boolean p0;
    public boolean q0;
    public hhf r0;
    public ihf s;
    public int s0;
    public int t0;
    public WindowInsets u0;
    public boolean v0;
    public yjf w;
    public float w0;
    public vjf x;
    public ghf x0;
    public akf y;
    public int y0;
    public AccessibilityManager z0;
    public final jgf r = new jgf();
    public final cg0[] Z = new cg0[4];
    public final Drawable[] a0 = new Drawable[4];
    public final Paint n0 = new Paint();
    public final Paint o0 = new Paint();
    public boolean A0 = true;
    public float B0 = 1.0f;
    public final cp O0 = new cp((int[]) null);
    public final ogb T0 = new ogb(this, 24);
    public final xgf V0 = new xgf(this, 12);
    public final xgf W0 = new xgf(this, 13);
    public float i1 = 1.0f;

    public lhf(int i) {
        this.a = i;
        this.c = gj7.w1(i).b2(Long.valueOf(b6f.h(i).e()));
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
        yv7.e().b(this, yv7.X4);
        yv7.f(i).b(this, yv7.V4);
        yv7.e().b(this, yv7.r4);
        yv7.e().b(this, yv7.F2);
        yv7.e().b(this, yv7.P5);
    }

    public static void h(int[] iArr, int i) {
        lhf lhfVar = p1;
        if (lhfVar != null) {
            if (i == 101) {
                if (VoIPService.getSharedState() == null) {
                    lhfVar.x0.b();
                    return;
                }
                if (iArr.length > 0 && iArr[0] == 0) {
                    lhfVar.i(new u0b((byte) 10));
                } else if (!lhfVar.b.shouldShowRequestPermissionRationale("android.permission.RECORD_AUDIO")) {
                    if (VoIPService.getSharedState() != null) {
                        VoIPService.getSharedState().declineIncomingCall();
                    }
                    yhf.h(lhfVar.b, new xgf(lhfVar, (byte) 4), i);
                    return;
                }
            }
            if (i == 102) {
                if (VoIPService.getSharedState() == null) {
                    lhfVar.x0.b();
                } else {
                    if (iArr.length <= 0 || iArr[0] != 0) {
                        return;
                    }
                    lhfVar.t();
                }
            }
        }
    }

    public static void n(Activity activity, int i) {
        int size;
        lhf lhfVar = p1;
        if (lhfVar != null && lhfVar.x0.getParent() == null) {
            lhf lhfVar2 = p1;
            if (lhfVar2 != null) {
                lhfVar2.g0.d.e();
                p1.h0.d.e();
                p1.f0.e();
                ghf ghfVar = p1.x0;
                if (ghfVar != null) {
                    ghfVar.d();
                }
                p1.b();
            }
            p1 = null;
        }
        if (p1 != null || activity.isFinishing()) {
            return;
        }
        boolean z = eif.d() != null;
        if (VoIPService.getSharedState() == null || VoIPService.getSharedState().getUser() == null) {
            return;
        }
        lhf lhfVar3 = new lhf(i);
        lhfVar3.b = activity;
        p1 = lhfVar3;
        ghf ghfVar2 = new ghf(activity, !z, lhfVar3);
        p1.M0 = ((KeyguardManager) activity.getSystemService("keyguard")).inKeyguardRestrictedInputMode();
        ((PowerManager) activity.getSystemService("power")).isInteractive();
        p1.getClass();
        ghfVar2.setLockOnScreen(p1.M0);
        lhfVar3.x0 = ghfVar2;
        wgf wgfVar = new wgf(lhfVar3, (byte) 3);
        WeakHashMap weakHashMap = fef.a;
        xdf.i(ghfVar2, wgfVar);
        ((WindowManager) activity.getSystemService("window")).addView(ghfVar2, sjf.a());
        lhfVar3.w0 = ViewConfiguration.get(activity).getScaledTouchSlop();
        lhfVar3.z0 = (AccessibilityManager) activity.getSystemService(AccessibilityManager.class);
        ihf ihfVar = new ihf(lhfVar3, activity);
        ihfVar.setClipToPadding(false);
        ihfVar.setClipChildren(false);
        ihfVar.setBackgroundColor(-16777216);
        lhfVar3.x();
        lhfVar3.s = ihfVar;
        VoIPServiceState sharedState = VoIPService.getSharedState();
        boolean z2 = sharedState != null && sharedState.isConference();
        jgf jgfVar = lhfVar3.r;
        lhfVar3.w = new yjf(activity, z2, jgfVar);
        jjf jjfVar = new jjf(activity, false, true, false, false);
        lhfVar3.g0 = jjfVar;
        RendererCommon.ScalingType scalingType = RendererCommon.ScalingType.SCALE_ASPECT_FIT;
        jjfVar.d.setScalingType(scalingType);
        lhfVar3.g0.d.setEnableHardwareScaler(true);
        lhfVar3.g0.d.setRotateTextureWithScreen(true);
        lhfVar3.g0.e0 = (byte) 1;
        ihfVar.addView(lhfVar3.w, nqh.c(-1.0f, -1));
        qzc qzcVar = lhfVar3.d;
        vjf vjfVar = new vjf(activity, qzcVar, jgfVar);
        lhfVar3.x = vjfVar;
        ihfVar.addView(vjfVar, nqh.c(-1.0f, -1));
        akf akfVar = new akf(activity);
        byte b = 2;
        if (crh.e(512)) {
            int i2 = aje.a;
            Calendar calendar = Calendar.getInstance();
            calendar.setTimeInMillis(System.currentTimeMillis());
            int i3 = calendar.get(2);
            int i4 = calendar.get(5);
            calendar.get(12);
            calendar.get(11);
            if ((i3 == 11 && i4 >= 24 && i4 <= 31) || (i3 == 0 && i4 == 1)) {
                akfVar.a = new yva(0);
            }
        }
        lhfVar3.y = akfVar;
        ihfVar.addView(akfVar, nqh.c(220.0f, -1));
        ihfVar.addView(lhfVar3.g0);
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        new wf0(orientation, new int[]{-14994098, -14328963}).f(yu9.M0(1), new ble(lhfVar3, (byte) 1), 0L);
        ugf ugfVar = new ugf(activity);
        lhfVar3.c0 = ugfVar;
        ugfVar.setDelegate(new wgf(lhfVar3, b));
        lhfVar3.c0.d(1.0f, 1.0f);
        lhfVar3.e0 = true;
        jjf jjfVar2 = new jjf(activity, true, false);
        lhfVar3.h0 = jjfVar2;
        jjfVar2.d.setIsCamera(true);
        lhfVar3.h0.d.setUseCameraRotation(true);
        lhfVar3.c0.setOnTapListener(new ygf(lhfVar3, (byte) 1));
        lhfVar3.h0.d.setMirror(true);
        lhfVar3.c0.addView(lhfVar3.h0);
        ugf ugfVar2 = new ugf(activity);
        lhfVar3.d0 = ugfVar2;
        ugfVar2.W = true;
        ugfVar2.c(true, false);
        die dieVar = new die(activity);
        lhfVar3.f0 = dieVar;
        dieVar.setEnableHardwareScaler(true);
        lhfVar3.f0.setIsCamera(false);
        lhfVar3.f0.setFpsReduction(30.0f);
        lhfVar3.f0.setScalingType(scalingType);
        lhfVar3.d0.addView(lhfVar3.f0, nqh.e(-1, -2, 17));
        lhfVar3.d0.setOnTapListener(new ygf(lhfVar3, b));
        lhfVar3.d0.setVisibility(8);
        ihfVar.addView(lhfVar3.c0, nqh.c(-2.0f, -2));
        ihfVar.addView(lhfVar3.d0);
        View view = new View(activity);
        lhfVar3.k0 = view;
        view.setBackground(new GradientDrawable(orientation, new int[]{0, ro2.p(-16777216, yv7.K1)}));
        ihfVar.addView(lhfVar3.k0, nqh.e(-1, yv7.p2, 80));
        View view2 = new View(activity);
        lhfVar3.l0 = view2;
        view2.setBackground(new GradientDrawable(orientation, new int[]{ro2.p(-16777216, yv7.m1), 0}));
        ihfVar.addView(lhfVar3.l0, nqh.e(-1, yv7.p2, 48));
        jhf jhfVar = new jhf(lhfVar3, activity, (byte) 0);
        lhfVar3.R = jhfVar;
        jhfVar.setOrientation(0);
        lhfVar3.R.setPadding(0, 0, 0, nm.M(30.0f));
        lhfVar3.R.setClipToPadding(false);
        lhfVar3.R.setContentDescription(ki6.M0(2131742747, null));
        lhfVar3.R.setOnClickListener(new ygf(lhfVar3, (byte) 3));
        lhfVar3.T = new u8(activity, jgfVar);
        FrameLayout frameLayout = new FrameLayout(activity);
        lhfVar3.S = frameLayout;
        frameLayout.addView(lhfVar3.T, nqh.d(-2, -2.0f, 3, 0.0f, 16.0f, 0.0f, 0.0f));
        lhfVar3.S.setVisibility(8);
        lhfVar3.S.setOnClickListener(new ygf(lhfVar3, (byte) 4));
        f7 f7Var = new f7(activity, jgfVar);
        lhfVar3.V = f7Var;
        f7Var.setOrientation(1);
        TextView textView = new TextView(activity);
        lhfVar3.W = textView;
        textView.setText(ki6.M0(2131742936, null));
        lhfVar3.W.setTextSize(1, 15.0f);
        lhfVar3.W.setTypeface(nm.o());
        lhfVar3.W.setTextColor(-1);
        lhfVar3.W.setGravity(17);
        vy0 vy0Var = new vy0((byte) 9, activity, lhfVar3);
        lhfVar3.X = vy0Var;
        vy0Var.setTextSize(1, 15.0f);
        lhfVar3.X.setTextColor(-1);
        lhfVar3.X.setGravity(17);
        lhfVar3.X.setText(ki6.a0("CallEmojiKeyTooltip", null, 2131752570, TextUtils.ellipsize(n6f.k(qzcVar, true), lhfVar3.X.getPaint(), nm.M(300.0f), TextUtils.TruncateAt.END)));
        lhfVar3.V.setVisibility(8);
        lhfVar3.V.addView(lhfVar3.W);
        lhfVar3.V.addView(lhfVar3.X, nqh.k(0.0f, 8.0f, 0.0f, 0.0f, -2, -2));
        lhfVar3.V.setPadding(nm.M(18.0f), nm.M(80.0f), nm.M(18.0f), nm.M(18.0f));
        int i5 = 0;
        while (i5 < 4) {
            cg0 cg0Var = new cg0(activity);
            cg0[] cg0VarArr = lhfVar3.Z;
            cg0VarArr[i5] = cg0Var;
            cg0VarArr[i5].getImageReceiver().V0 = true;
            lhfVar3.R.addView(cg0VarArr[i5], nqh.k(i5 == 0 ? 0.0f : 6.0f, 0.0f, 0.0f, 0.0f, 25, 25));
            i5++;
        }
        jhf jhfVar2 = new jhf(lhfVar3, activity, (byte) 1);
        lhfVar3.b0 = jhfVar2;
        jhfVar2.setOrientation(1);
        lhfVar3.b0.setFocusable(true);
        lhfVar3.b0.setFocusableInTouchMode(true);
        lhfVar3.H = new qu5(activity);
        sd0 sd0Var = new sd0((wie) null);
        sd0Var.p(qzcVar);
        qu5 qu5Var = lhfVar3.H;
        int i6 = lhfVar3.a;
        qu5Var.b.m(yt5.m(i6, 0, qzcVar), null, sd0Var, qzcVar);
        lhfVar3.H.setRoundRadius(nm.M(135.0f) / 2);
        TextView textView2 = new TextView(activity);
        lhfVar3.I = textView2;
        textView2.setTextSize(1, 28.0f);
        lhfVar3.I.setText(nz3.m(hx2.m(0, qzcVar.first_name, qzcVar.last_name), lhfVar3.I.getPaint().getFontMetricsInt(), false, null, 0));
        lhfVar3.I.setMaxLines(2);
        lhfVar3.I.setEllipsize(TextUtils.TruncateAt.END);
        lhfVar3.I.setTextColor(-1);
        lhfVar3.I.setGravity(1);
        lhfVar3.I.setImportantForAccessibility(2);
        lhfVar3.b0.addView(lhfVar3.I, nqh.t(-2, -2, 1, 8, 0, 8, 6));
        gjf gjfVar = new gjf(activity);
        gjfVar.a = new TextView[2];
        int i7 = 0;
        for (int i8 = 2; i7 < i8; i8 = 2) {
            gjfVar.a[i7] = new TextView(activity);
            gjfVar.a[i7].setTextSize(1, 15.0f);
            gjfVar.a[i7].setTextColor(-1);
            gjfVar.a[i7].setGravity(1);
            gjfVar.addView(gjfVar.a[i7]);
            i7++;
        }
        FrameLayout frameLayout2 = new FrameLayout(activity);
        gjfVar.c = frameLayout2;
        pw8 pw8Var = new pw8(gjfVar, activity, jgfVar);
        pw8Var.setTextSize(1, 15.0f);
        pw8Var.setTextColor(-1);
        pw8Var.setGravity(1);
        pw8Var.setPadding(nm.M(12.0f), nm.M(2.0f), nm.M(12.0f), nm.M(2.0f));
        pw8Var.setText(ki6.M0(2131742662, null));
        frameLayout2.addView(pw8Var, nqh.d(-2, -2.0f, 1, 0.0f, 0.0f, 0.0f, 0.0f));
        frameLayout2.setVisibility(8);
        gjfVar.addView(frameLayout2, nqh.d(-1, -2.0f, 0, 0.0f, 44.0f, 0.0f, 0.0f));
        TextView textView3 = new TextView(activity);
        gjfVar.b = textView3;
        textView3.setTextSize(1, 15.0f);
        textView3.setTextColor(-1);
        textView3.setGravity(1);
        gjfVar.addView(textView3, nqh.d(-1, -2.0f, 0, 0.0f, 22.0f, 0.0f, 0.0f));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(ki6.M0(2131742698, null));
        SpannableString spannableString = new SpannableString(".");
        spannableString.setSpan(new rgf(new View[]{textView3}), 0, 1, 33);
        spannableStringBuilder.append((CharSequence) spannableString);
        textView3.setText(spannableStringBuilder);
        textView3.setVisibility(8);
        kjf kjfVar = new kjf(activity);
        gjfVar.d = kjfVar;
        gjfVar.addView(kjfVar, nqh.c(-2.0f, -1));
        lhfVar3.J = gjfVar;
        WeakHashMap weakHashMap2 = fef.a;
        gjfVar.setImportantForAccessibility(4);
        lhfVar3.b0.addView(lhfVar3.J, nqh.t(-2, -2, 1, 0, 0, 0, 6));
        if (sharedState != null && sharedState.getUser() != null && sharedState.isConference() && sharedState.getGroupCall() != null) {
            zc zcVar = new zc(activity, (byte) 10);
            lhfVar3.K = zcVar;
            long j = sharedState.getUser().id;
            ArrayList<d1c> groupParticipants = sharedState.getGroupParticipants();
            int i9 = sharedState.getGroupCall().participants_count;
            he0 he0Var = (he0) zcVar.b;
            if (groupParticipants != null) {
                size = groupParticipants.size();
            } else if (i9 <= 0) {
                zcVar.setVisibility(8);
                lhfVar3.b0.addView(lhfVar3.K, nqh.k(0.0f, 22.0f, 0.0f, 0.0f, -1, 30));
            } else {
                size = 0;
            }
            int max = Math.max(i9, size);
            int min = Math.min(3, groupParticipants == null ? 0 : groupParticipants.size());
            he0Var.i(min);
            int i10 = 0;
            while (i10 < min) {
                he0Var.j(i10, i6, gj7.w1(i6).f2(fj3.n(groupParticipants.get(i10).peer)));
                i10++;
                j = j;
            }
            long j2 = j;
            he0Var.a(false, true);
            if (max == 1 && (groupParticipants == null || groupParticipants.size() == 0 || (groupParticipants.size() == 1 && fj3.n(groupParticipants.get(0).peer) == j2))) {
                zcVar.setVisibility(8);
            } else {
                zcVar.d = new qfe(ki6.H(',', "Participants", max), 14.0f, nm.o());
                zcVar.setVisibility(0);
                zcVar.invalidate();
            }
            lhfVar3.b0.addView(lhfVar3.K, nqh.k(0.0f, 22.0f, 0.0f, 0.0f, -1, 30));
        }
        lhfVar3.b0.setClipChildren(false);
        lhfVar3.b0.setClipToPadding(false);
        lhfVar3.b0.setPadding(0, 0, 0, nm.M(15.0f));
        lhfVar3.Y = new z64(activity);
        lhfVar3.U = new fq0(activity, jgfVar);
        lhfVar3.Y.setAlpha(0.0f);
        lhfVar3.U.setVisibility(8);
        ihfVar.addView(lhfVar3.H, nqh.d(yv7.h3, 204.0f, 1, 0.0f, 93.0f, 0.0f, 0.0f));
        ihfVar.addView(lhfVar3.b0, nqh.d(-1, -2.0f, 0, 0.0f, 135.0f, 0.0f, 0.0f));
        ihfVar.addView(lhfVar3.S, nqh.d(-2, -2.0f, 1, 0.0f, 0.0f, 0.0f, 0.0f));
        ihfVar.addView(lhfVar3.V, nqh.d(yv7.a5, -2.0f, 49, 0.0f, 118.0f, 0.0f, 0.0f));
        ihfVar.addView(lhfVar3.R, nqh.d(-2, -2.0f, 1, 0.0f, 0.0f, 0.0f, 0.0f));
        ihfVar.addView(lhfVar3.Y, nqh.d(-1, 52.0f, 5, 0.0f, 0.0f, 0.0f, 0.0f));
        ihfVar.addView(lhfVar3.U, nqh.d(-1, -2.0f, 3, 0.0f, 380.0f, 0.0f, 0.0f));
        lhfVar3.m0 = new kgf(activity);
        lhfVar3.e = new gkf(activity, jgfVar);
        lhfVar3.f = new gkf(activity, jgfVar);
        lhfVar3.h = new gkf(activity, jgfVar);
        lhfVar3.n = new khf(activity, 52.0f);
        lhfVar3.e.setTranslationY(nm.M(100.0f));
        lhfVar3.e.setScaleX(0.0f);
        lhfVar3.e.setScaleY(0.0f);
        lhfVar3.e.animate().setStartDelay(150L).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(250L).start();
        lhfVar3.f.setTranslationY(nm.M(100.0f));
        lhfVar3.f.setScaleX(0.0f);
        lhfVar3.f.setScaleY(0.0f);
        lhfVar3.f.animate().setStartDelay(166L).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(250L).start();
        lhfVar3.h.setTranslationY(nm.M(100.0f));
        lhfVar3.h.setScaleX(0.0f);
        lhfVar3.h.setScaleY(0.0f);
        lhfVar3.h.animate().setStartDelay(182L).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(250L).start();
        lhfVar3.n.setTranslationY(nm.M(100.0f));
        lhfVar3.n.setScaleX(0.0f);
        lhfVar3.n.setScaleY(0.0f);
        lhfVar3.n.animate().setStartDelay(198L).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(250L).start();
        lhfVar3.m0.addView(lhfVar3.e);
        lhfVar3.m0.addView(lhfVar3.f);
        lhfVar3.m0.addView(lhfVar3.h);
        lhfVar3.m0.addView(lhfVar3.n);
        o4 o4Var = new o4(activity);
        lhfVar3.i0 = o4Var;
        o4Var.setListener(new afe(lhfVar3, (byte) 5));
        lhfVar3.i0.setScaleX(1.15f);
        lhfVar3.i0.setScaleY(1.15f);
        ihfVar.addView(lhfVar3.m0, nqh.e(-1, -2, 80));
        float f = nm.S1() ? 100 : 27;
        ihfVar.addView(lhfVar3.i0, nqh.d(-1, 186.0f, 80, f, 0.0f, f, 0.0f));
        ImageView imageView = new ImageView(activity);
        lhfVar3.M = imageView;
        imageView.setBackground(aje.d0(ro2.p(-1, 76), 1, -1));
        lhfVar3.M.setImageResource(R.drawable.msg_addcontact);
        lhfVar3.M.setPadding(nm.M(16.0f), nm.M(16.0f), nm.M(16.0f), nm.M(16.0f));
        ihfVar.addView(lhfVar3.M, nqh.e(56, 56, 53));
        cxh.a(lhfVar3.M);
        ImageView imageView2 = new ImageView(activity);
        lhfVar3.L = imageView2;
        imageView2.setBackground(aje.d0(ro2.p(-1, 76), 1, -1));
        lhfVar3.L.setImageResource(R.drawable.msg_call_minimize_shadow);
        lhfVar3.L.setPadding(nm.M(16.0f), nm.M(16.0f), nm.M(16.0f), nm.M(16.0f));
        lhfVar3.L.setContentDescription(ki6.M0(2131753710, null));
        ihfVar.addView(lhfVar3.L, nqh.e(56, 56, 51));
        cxh.a(lhfVar3.L);
        byte b2 = 6;
        u51 u51Var = new u51(activity, b2);
        lhfVar3.O = u51Var;
        u51Var.setContentDescription(ki6.M0(2131742684, null));
        lhfVar3.O.setBackground(aje.d0(ro2.p(-1, 76), 1, -1));
        lhfVar3.O.setPadding(nm.M(12.0f), nm.M(12.0f), nm.M(12.0f), nm.M(12.0f));
        ihfVar.addView(lhfVar3.O, nqh.d(56, 56.0f, 53, 0.0f, 56.0f, 0.0f, 0.0f));
        lhfVar3.O.setAlpha(0.0f);
        lhfVar3.O.setOnClickListener(new ygf(lhfVar3, (byte) 5));
        lhfVar3.L.setOnClickListener(new ygf(lhfVar3, b2));
        lhfVar3.M.setOnClickListener(new lde(lhfVar3, activity, (byte) 16));
        if (lhfVar3.x0.b) {
            lhfVar3.L.setVisibility(8);
            lhfVar3.M.setVisibility(8);
        }
        aif aifVar = new aif(activity);
        aifVar.a = new HashMap();
        aifVar.b = new ArrayList();
        aifVar.c = new ArrayList();
        TextPaint textPaint = new TextPaint();
        aifVar.r = textPaint;
        aifVar.setOrientation(1);
        aifVar.n = jgfVar;
        TransitionSet transitionSet = new TransitionSet();
        aifVar.d = transitionSet;
        byte b3 = 5;
        transitionSet.addTransition(new Fade(2).setDuration(150L)).addTransition(new ChangeBounds().setDuration(200L)).addTransition(new h7(b3).setDuration(200L));
        transitionSet.setOrdering(0);
        textPaint.setTextSize(nm.M(14.0f));
        lhfVar3.P0 = aifVar;
        aifVar.setGravity(80);
        lhfVar3.P0.setOnViewsUpdated(new xgf(lhfVar3, b3));
        ihfVar.addView(lhfVar3.P0, nqh.d(-1, 200.0f, 80, 16.0f, 0.0f, 16.0f, 0.0f));
        zjf zjfVar = new zjf(activity, 3, jgfVar, true);
        zjfVar.r(true);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        zjfVar.O = alignment;
        zjfVar.d = -1L;
        zjfVar.u0 = new xgf(lhfVar3, b2);
        zjfVar.a0 = true;
        zjfVar.h = nm.M(320.0f);
        zjfVar.e = true;
        zjfVar.o(10.0f, 6.0f, 10.0f, 6.0f);
        zjfVar.s(8.0f);
        lhfVar3.Q0 = zjfVar;
        zjfVar.v(ki6.M0(2131743703, null));
        ihfVar.addView(lhfVar3.Q0, nqh.d(-2, -2.0f, 80, 19.0f, 0.0f, 19.0f, 0.0f));
        zjf zjfVar2 = new zjf(activity, 1, jgfVar, false);
        zjfVar2.r(true);
        zjfVar2.O = alignment;
        zjfVar2.d = 4000L;
        zjfVar2.a0 = true;
        zjfVar2.h = nm.M(320.0f);
        zjfVar2.e = true;
        zjfVar2.o(10.0f, 6.0f, 10.0f, 6.0f);
        zjfVar2.s(8.0f);
        lhfVar3.R0 = zjfVar2;
        zjfVar2.v(ki6.M0(2131742747, null));
        ihfVar.addView(lhfVar3.R0, nqh.d(-2, -2.0f, 1, 0.0f, 0.0f, 0.0f, 0.0f));
        lhfVar3.y();
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            if (!lhfVar3.X0) {
                wic wicVar = sharedInstance.privateCall;
                lhfVar3.X0 = wicVar != null && wicVar.video;
            }
            lhfVar3.f();
        }
        ghfVar2.addView(ihfVar);
        if (z) {
            lhfVar3.I0 = 0.0f;
            lhfVar3.L0 = true;
            VoIPService sharedInstance2 = VoIPService.getSharedInstance();
            if (sharedInstance2 != null && sharedInstance2.getVideoState(false) == 2) {
                lhfVar3.g0.setStub(eif.d().s);
                lhfVar3.h0.setStub(eif.d().r);
            }
            lhfVar3.x0.setAlpha(0.0f);
            lhfVar3.y();
            lhfVar3.H0 = true;
            eif.W = true;
            if (eif.Y != null) {
                eif.X.getClass();
                throw null;
            }
            lhfVar3.O0.d();
            nm.i3(new xgf(lhfVar3, (byte) 11), 32L);
        } else {
            lhfVar3.I0 = 1.0f;
            lhfVar3.x();
        }
        fif.c();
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
        float f7 = eif.d().d.x + eif.d().I;
        float f8 = eif.d().d.y + eif.d().J;
        final float x = this.c0.getX();
        final float y = this.c0.getY();
        final float scaleX = this.c0.getScaleX();
        eif.X.getClass();
        final float measuredWidth2 = f7 - ((this.g0.getMeasuredWidth() - (this.g0.getMeasuredWidth() * 0.25f)) / 2.0f);
        final float measuredHeight2 = f8 - ((this.g0.getMeasuredHeight() - (this.g0.getMeasuredHeight() * 0.25f)) / 2.0f);
        boolean z4 = this.p0;
        ugf ugfVar = this.c0;
        final float f9 = 0.0f;
        if (z4) {
            int measuredWidth3 = ugfVar.getMeasuredWidth();
            if (!this.q0 || measuredWidth3 == 0) {
                c = 0;
                f5 = 0.0f;
                measuredWidth = 1.0f;
                f6 = 1.0f;
                z3 = false;
            } else {
                f5 = (this.x0.getMeasuredWidth() / measuredWidth3) * 0.25f * 0.4f;
                c = 0;
                measuredWidth = mq1.f(eif.d().f, 0.25f, 0.4f, (eif.d().f * 0.25f) + (f7 - ((this.c0.getMeasuredWidth() - (this.c0.getMeasuredWidth() * f5)) / 2.0f))) - nm.M(4.0f);
                f6 = mq1.f(eif.d().h, 0.25f, 0.4f, (eif.d().h * 0.25f) + (f8 - ((this.c0.getMeasuredHeight() - (this.c0.getMeasuredHeight() * f5)) / 2.0f))) - nm.M(4.0f);
                z3 = true;
            }
            float f10 = f5;
            measuredHeight = f6;
            z2 = z3;
            f = f10;
        } else {
            c = 0;
            measuredWidth = f7 - ((ugfVar.getMeasuredWidth() - (this.c0.getMeasuredWidth() * 0.25f)) / 2.0f);
            measuredHeight = f8 - ((this.c0.getMeasuredHeight() - (this.c0.getMeasuredHeight() * 0.25f)) / 2.0f);
            f = 0.25f;
            z2 = true;
        }
        final float f11 = measuredWidth;
        final float M = this.p0 ? nm.M(4.0f) : 0.0f;
        final float M2 = (nm.M(4.0f) * 1.0f) / f;
        if (this.p0) {
            eif.X.getClass();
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
            this.g0.setRoundCorners((nm.M(6.0f) * 1.0f) / 0.25f);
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
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: bhf
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float f13 = 1.0f - floatValue;
                lhf lhfVar = lhf.this;
                lhfVar.I0 = f13;
                lhfVar.x();
                if (z2) {
                    float f14 = (f * floatValue) + (scaleX * f13);
                    lhfVar.c0.setScaleX(f14);
                    lhfVar.c0.setScaleY(f14);
                    lhfVar.c0.setTranslationX((f11 * floatValue) + (x * f13));
                    lhfVar.c0.setTranslationY((measuredHeight * floatValue) + (y * f13));
                    lhfVar.c0.setCornerRadius((M2 * floatValue) + (M * f13));
                    lhfVar.c0.setAlpha((f9 * floatValue) + (1.0f * f13));
                }
                float f15 = (f12 * floatValue) + (1.0f * f13);
                lhfVar.g0.setScaleX(f15);
                lhfVar.g0.setScaleY(f15);
                float f16 = 0.0f * f13;
                float f17 = (measuredWidth2 * floatValue) + f16;
                float f18 = (measuredHeight2 * floatValue) + f16;
                lhfVar.g0.setTranslationX(f17);
                lhfVar.g0.setTranslationY(f18);
                lhfVar.g0.setRoundCorners(((nm.M(4.0f) * floatValue) * 1.0f) / f15);
                if (!lhfVar.c0.T) {
                    lhfVar.h0.d(false, floatValue);
                }
                lhfVar.x0.invalidate();
            }
        });
        return ofFloat;
    }

    public final void b() {
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().unregisterStateListener(this);
        }
        yv7.e().n(this, yv7.X4);
        yv7.f(this.a).n(this, yv7.V4);
        yv7.e().n(this, yv7.r4);
        yv7.e().n(this, yv7.F2);
        yv7.e().n(this, yv7.P5);
        u6f u6fVar = this.Q;
        if (u6fVar != null) {
            u6fVar.dismiss();
            this.Q = null;
        }
    }

    public final void c(boolean z) {
        ValueAnimator ofFloat;
        if (this.E0 && this.F0 != z && this.A0) {
            this.F0 = z;
            vjf vjfVar = this.x;
            byte b = 1;
            if (vjfVar.O && z != vjfVar.I) {
                vjfVar.I = z;
                float[] fArr = {1.0f, 0.0f};
                if (z) {
                    // fill-array-data instruction
                    fArr[0] = 0.0f;
                    fArr[1] = 1.0f;
                    ofFloat = ValueAnimator.ofFloat(fArr);
                } else {
                    ofFloat = ValueAnimator.ofFloat(fArr);
                }
                vjfVar.c = ofFloat;
                ofFloat.addUpdateListener(new ujf(vjfVar, b));
                vjfVar.c.setInterpolator(h63.f);
                vjfVar.c.setDuration(200L);
                vjfVar.c.start();
            }
            if (z) {
                int i = fna.b1;
                if (i < 2) {
                    fna.b1 = i + 2;
                    SharedPreferences.Editor edit = gj7.g1().edit();
                    edit.putInt("callEncryptionHintDisplayedCount", fna.b1);
                    edit.apply();
                }
                this.R0.f(true);
                nm.r(this.V0);
                this.U0 = false;
                if (this.H.getVisibility() == 0) {
                    this.H.animate().setStartDelay(0L).translationY(nm.M(48.0f)).scaleY(0.1f).scaleX(0.1f).alpha(0.0f).setDuration(200L).setInterpolator(h63.f).start();
                }
                this.S.animate().setListener(null).cancel();
                this.S.setVisibility(0);
                this.S.setAlpha(0.0f);
                this.S.setScaleX(0.3f);
                this.S.setScaleY(0.3f);
                this.S.animate().alpha(1.0f).scaleY(1.0f).scaleX(1.0f).setDuration(340L).setInterpolator(h63.g).start();
                ViewPropertyAnimator translationY = this.R.animate().scaleX(1.72f).scaleY(1.72f).translationY(nm.M(140.0f));
                h63 h63Var = h63.f;
                vs8.u(translationY, h63Var, 400L);
                this.V.animate().setListener(null).cancel();
                this.V.setVisibility(0);
                this.V.setTranslationY(-nm.M(120.0f));
                this.V.setScaleX(0.7f);
                this.V.setScaleY(0.7f);
                this.V.setAlpha(0.0f);
                this.V.animate().alpha(1.0f).translationY(0.0f).scaleX(1.0f).scaleY(1.0f).setDuration(400L).setListener(new chf(this, (byte) 3)).setInterpolator(h63Var).start();
            } else {
                if (this.H.getVisibility() == 0) {
                    this.H.animate().setStartDelay(50L).translationY(0.0f).scaleX(1.0f).scaleY(1.0f).alpha(1.0f).setDuration(250L).setInterpolator(h63.f).start();
                }
                this.S.animate().setListener(null).cancel();
                ViewPropertyAnimator duration = this.S.animate().alpha(0.0f).scaleY(0.3f).scaleX(0.3f).setDuration(230L);
                h63 h63Var2 = h63.f;
                duration.setInterpolator(h63Var2).setListener(new vl4(this.S)).start();
                this.R.animate().scaleX(1.0f).scaleY(1.0f).translationY(0.0f).setInterpolator(h63Var2).setDuration(280L).start();
                this.V.animate().setListener(null).cancel();
                this.V.animate().alpha(0.0f).scaleY(0.7f).scaleX(0.7f).translationY(-nm.M(120.0f)).setListener(new chf(this, (byte) 4)).setDuration(250L).setInterpolator(h63Var2).start();
            }
            this.t0 = this.s0;
            y();
        }
    }

    public final void d() {
        this.x0.b();
    }

    @Override // uv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yv7.V4) {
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
        if (i == yv7.r4) {
            v(true);
            return;
        }
        if (i == yv7.F2) {
            this.x0.b();
            return;
        }
        if (i == yv7.X4) {
            this.H.setAmplitude(((Float) objArr[0]).floatValue() * 15.0f);
            return;
        }
        if (i == yv7.P5) {
            boolean booleanValue = ((Boolean) objArr[0]).booleanValue();
            this.j0 = booleanValue;
            if (booleanValue) {
                this.H.b(true, true);
            }
        }
    }

    public final void e() {
        lhf lhfVar;
        byte b = 0;
        if (this.j1) {
            this.j1 = false;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
            this.l1 = ofFloat;
            lhfVar = this;
            ofFloat.addUpdateListener(new dy4(lhfVar, this.i1, this.b1, this.c1, (byte) 2));
            lhfVar.l1.addListener(new chf(lhfVar, b));
            lhfVar.l1.setDuration(350L);
            lhfVar.l1.setInterpolator(h63.f);
            lhfVar.l1.start();
        } else {
            lhfVar = this;
        }
        lhfVar.k1 = false;
        lhfVar.d1 = false;
    }

    public final void f() {
        this.h0.d.b(VideoCapturerDevice.getEglBase().getEglBaseContext(), new dhf(this));
        this.g0.d.c(VideoCapturerDevice.getEglBase().getEglBaseContext(), new fhf(this), EglBase.CONFIG_PLAIN, new nhf());
        this.f0.b(VideoCapturerDevice.getEglBase().getEglBaseContext(), null);
    }

    public final void g() {
        if (this.J0 || this.H0) {
            return;
        }
        hhf hhfVar = this.r0;
        if (hhfVar != null) {
            hhfVar.a(false, false);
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
                lhf lhfVar = p1;
                eif.f(lhfVar.b, lhfVar.a, lhfVar.x0.getMeasuredWidth(), measuredHeight, 1);
                WindowInsets windowInsets = p1.u0;
                if (windowInsets != null) {
                    eif.Z = windowInsets.getSystemWindowInsetTop();
                    p1.u0.getSystemWindowInsetBottom();
                }
            }
            if (eif.d() != null) {
                ViewPropertyAnimator duration = this.O.animate().alpha(0.0f).setDuration(150L);
                h63 h63Var = h63.f;
                duration.setInterpolator(h63Var).start();
                this.L.animate().alpha(0.0f).setDuration(150L).setInterpolator(h63Var).start();
                this.M.animate().alpha(0.0f).setDuration(150L).setInterpolator(h63Var).start();
                this.R.animate().alpha(0.0f).setDuration(150L).setInterpolator(h63Var).start();
                this.b0.animate().alpha(0.0f).setDuration(150L).setInterpolator(h63Var).start();
                this.m0.animate().alpha(0.0f).setDuration(350L).setInterpolator(h63Var).start();
                this.k0.animate().alpha(0.0f).setDuration(350L).setInterpolator(h63Var).start();
                this.l0.animate().alpha(0.0f).setDuration(350L).setInterpolator(h63Var).start();
                this.d0.animate().alpha(0.0f).setDuration(350L).setInterpolator(h63Var).start();
                this.P0.animate().alpha(0.0f).setDuration(350L).setInterpolator(h63Var).start();
                eif.W = true;
                this.H0 = true;
                ValueAnimator a = a(false);
                this.O0.d();
                a.addListener(new chf(this, b));
                a.setDuration(350L);
                a.setInterpolator(h63Var);
                a.start();
            }
        }
    }

    public final void i(Runnable runnable) {
        if (this.f.getVisibility() == 0) {
            this.i0.getLocationOnScreen(new int[2]);
            o4 o4Var = this.i0;
            ValueAnimator valueAnimator = o4Var.f0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                o4Var.f0 = null;
                o4Var.b0.stop();
            }
            runnable.run();
            return;
        }
        this.n.animate().cancel();
        this.e.animate().cancel();
        this.h.animate().cancel();
        this.f.animate().cancel();
        this.i0.getLocationOnScreen(new int[2]);
        o4 o4Var2 = this.i0;
        ValueAnimator valueAnimator2 = o4Var2.f0;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
            o4Var2.f0 = null;
            o4Var2.b0.stop();
        }
        this.n.c(R.drawable.calls_decline, -1, -1041108, 1.0f, true, ki6.M0(2131742856, null), false, false);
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
        final int M = nm.M(24.0f);
        final int M2 = nm.M(62.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: zgf
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator3) {
                float floatValue = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                lhf lhfVar = lhf.this;
                lhfVar.i0.setTranslationY(M2 * floatValue);
                int i = (int) (marginEnd - ((r0 + M) * floatValue));
                ViewGroup.MarginLayoutParams marginLayoutParams2 = marginLayoutParams;
                marginLayoutParams2.leftMargin = i;
                marginLayoutParams2.rightMargin = i;
                lhfVar.i0.requestLayout();
            }
        });
        o4 o4Var3 = this.i0;
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(o4Var3, (Property<o4, Float>) View.SCALE_X, o4Var3.getScaleX(), 1.0f, 1.0f, 1.0f);
        o4 o4Var4 = this.i0;
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(o4Var4, (Property<o4, Float>) View.SCALE_Y, o4Var4.getScaleY(), 1.0f, 1.0f, 1.0f);
        o4 o4Var5 = this.i0;
        animatorSet.playTogether(ofFloat, ofFloat2, ofFloat3, ObjectAnimator.ofFloat(o4Var5, (Property<o4, Float>) View.ALPHA, o4Var5.getAlpha(), this.i0.getAlpha(), 0.0f, 0.0f));
        animatorSet.setDuration(400L);
        animatorSet.setInterpolator(new LinearInterpolator());
        animatorSet.addListener(new e98((Object) this, (Object) runnable, (byte) 25));
        animatorSet.start();
        nm.i3(new xgf(this, (byte) 7), 133L);
    }

    public final void j(gkf gkfVar, VoIPService voIPService) {
        if (!this.q0) {
            gkfVar.d(2, false, false);
            gkfVar.setOnBtnClickedListener(null);
            gkfVar.setEnabled(false);
        } else {
            gkfVar.setEnabled(true);
            if (voIPService.isFrontFaceCamera()) {
                gkfVar.d(2, !voIPService.isSwitchingCamera(), false);
            } else {
                gkfVar.d(2, voIPService.isSwitchingCamera(), false);
            }
            gkfVar.setOnBtnClickedListener(new bd8((Object) this, (Object) voIPService, (Object) gkfVar, (byte) 19));
        }
    }

    public final void k(gkf gkfVar, VoIPService voIPService, boolean z) {
        gkfVar.d(1, voIPService.isMicMute(), false);
        ugf ugfVar = this.c0;
        boolean isMicMute = voIPService.isMicMute();
        ValueAnimator valueAnimator = ugfVar.j0;
        if (z) {
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(ugfVar.O, isMicMute ? 1.0f : 0.0f);
            ugfVar.j0 = ofFloat;
            ofFloat.addUpdateListener(ugfVar.k0);
            ugfVar.j0.setDuration(150L);
            ugfVar.j0.start();
        } else {
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ugfVar.O = isMicMute ? 1.0f : 0.0f;
            ugfVar.invalidate();
        }
        gkfVar.setOnBtnClickedListener(new wgf(this, (byte) 4));
    }

    public final void l(final gkf gkfVar, final VoIPService voIPService) {
        VoipAudioManager voipAudioManager = VoipAudioManager.get();
        final int i = 0;
        if (voIPService.isBluetoothOn()) {
            gkfVar.d(4, false, false);
            i = 2;
        } else if (voipAudioManager.isSpeakerphoneOn()) {
            gkfVar.d(5, true, false);
        } else {
            gkfVar.d(5, false, false);
            i = 1;
        }
        gkfVar.setEnabled(true);
        gkfVar.setOnBtnClickedListener(new ekf() { // from class: ahf
            @Override // ekf
            public final void b(fkf fkfVar) {
                if (VoIPService.getSharedInstance() != null) {
                    lhf lhfVar = lhf.this;
                    nm.r(lhfVar.V0);
                    lhfVar.U0 = false;
                    VoIPService.getSharedInstance().toggleSpeakerphoneOrShowRouteSheet(lhfVar.b, false, Integer.valueOf(i));
                    lhfVar.l(gkfVar, voIPService);
                }
            }
        });
    }

    public final void m(gkf gkfVar, VoIPService voIPService, boolean z) {
        if (!((this.q0 || this.p0) ? true : voIPService.isVideoAvailable())) {
            gkfVar.d(3, true, false);
            gkfVar.setOnClickListener(null);
            gkfVar.setEnabled(false);
            return;
        }
        if (!this.q0) {
            gkfVar.d(3, true, z);
        } else if (voIPService.isScreencast()) {
            gkfVar.d(3, false, z);
        } else {
            gkfVar.d(3, false, z);
        }
        gkfVar.setOnBtnClickedListener(new wgf(this, (byte) 5));
        gkfVar.setEnabled(true);
    }

    public final void o(boolean z, boolean z2) {
        boolean z3 = (this.q0 || this.p0) ? false : true;
        qu5 qu5Var = this.H;
        byte b = 8;
        if (!z) {
            qu5Var.animate().setListener(null).cancel();
            this.H.setTranslationY(0.0f);
            this.H.setAlpha(1.0f);
            this.H.setScaleX(1.0f);
            this.H.setScaleY(1.0f);
            this.H.setVisibility(z3 ? 0 : 8);
        } else if (z3) {
            if (qu5Var.getTag() == null) {
                this.H.animate().setListener(null).cancel();
                this.H.setVisibility(0);
                if (!this.F0) {
                    qu5 qu5Var2 = this.H;
                    if (z2) {
                        qu5Var2.setAlpha(0.0f);
                        this.H.animate().alpha(1.0f).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(150L).setInterpolator(h63.f).start();
                    } else {
                        qu5Var2.setAlpha(0.0f);
                        this.H.setTranslationY(-nm.M(135.0f));
                        this.H.animate().alpha(1.0f).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(150L).setInterpolator(h63.f).start();
                    }
                } else if (z2) {
                    this.H.setAlpha(0.0f);
                    this.H.setTranslationY(nm.M(48.0f));
                    this.H.setScaleX(0.1f);
                    this.H.setScaleY(0.1f);
                }
            }
        } else if (qu5Var.getTag() != null) {
            this.H.animate().setListener(null).cancel();
            this.H.setTranslationY(0.0f);
            this.H.animate().alpha(0.0f).setDuration(150L).scaleX(0.1f).scaleY(0.1f).setInterpolator(h63.f).setListener(new chf(this, b)).start();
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
        fif.c();
        y();
    }

    @Override // org.telegram.messenger.voip.VoIPService.StateListener
    public final void onSignalBarsCountChanged(int i) {
        yjf yjfVar;
        if (i > 0) {
            this.m1 = true;
        }
        if (this.J == null || (yjfVar = this.w) == null) {
            return;
        }
        int i2 = yjfVar.c0;
        byte b = 2;
        if ((i2 == 2 || i2 == 3) && this.m1) {
            nm.i3(new u7f(this, i, b), 400L);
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
        v73 v73Var = new v73(0, null, this.b);
        boolean[] zArr = new boolean[3];
        v73Var.V = ki6.M0(2131742853, null);
        v73Var.X = charSequence;
        v73Var.p0 = ki6.M0(2131747396, null);
        v73Var.q0 = null;
        v73Var.show();
        for (int i = 0; i < 3; i++) {
            if (zArr[i] && (textView = (TextView) v73Var.d(-(i + 1))) != null) {
                cke.X(textView, aje.k7, v73Var.m1);
            }
        }
        v73Var.setCanceledOnTouchOutside(true);
        v73Var.setOnDismissListener(new ri8(this, (byte) 16));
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
        ugf ugfVar = this.c0;
        if (i != 0) {
            boolean z2 = (ugfVar.getTag() == null || ((Integer) this.c0.getTag()).intValue() == 0) ? false : z;
            ugf ugfVar2 = this.c0;
            if (!z) {
                ugfVar2.setVisibility(0);
            } else if (ugfVar2.getTag() != null && ((Integer) this.c0.getTag()).intValue() == 0) {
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
                animatorSet3.playTogether(ObjectAnimator.ofFloat(this.c0, (Property<ugf, Float>) View.ALPHA, 0.0f, 1.0f), ObjectAnimator.ofFloat(this.c0, (Property<ugf, Float>) View.SCALE_X, 0.7f, 1.0f), ObjectAnimator.ofFloat(this.c0, (Property<ugf, Float>) View.SCALE_Y, 0.7f, 1.0f));
                this.D0 = animatorSet3;
                animatorSet3.setDuration(150L).start();
            }
            if (this.c0.getTag() == null || ((Integer) this.c0.getTag()).intValue() != 2) {
                ugf ugfVar3 = this.c0;
                if (ugfVar3.H < 0.0f) {
                    ugfVar3.d(1.0f, 1.0f);
                    this.e0 = true;
                }
            }
            this.c0.c(i == 2, z2);
            this.e0 = i != 2;
        } else if (!z) {
            ugfVar.setVisibility(8);
        } else if (ugfVar.getTag() != null && ((Integer) this.c0.getTag()).intValue() != 0) {
            AnimatorSet animatorSet4 = this.D0;
            if (animatorSet4 != null) {
                animatorSet4.removeAllListeners();
                this.D0.cancel();
            }
            AnimatorSet animatorSet5 = new AnimatorSet();
            ugf ugfVar4 = this.c0;
            animatorSet5.playTogether(ObjectAnimator.ofFloat(ugfVar4, (Property<ugf, Float>) View.ALPHA, ugfVar4.getAlpha(), 0.0f));
            if (this.c0.getTag() != null && ((Integer) this.c0.getTag()).intValue() == 2) {
                ugf ugfVar5 = this.c0;
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(ugfVar5, (Property<ugf, Float>) View.SCALE_X, ugfVar5.getScaleX(), 0.7f);
                ugf ugfVar6 = this.c0;
                animatorSet5.playTogether(ofFloat, ObjectAnimator.ofFloat(ugfVar6, (Property<ugf, Float>) View.SCALE_Y, ugfVar6.getScaleX(), 0.7f));
            }
            this.D0 = animatorSet5;
            animatorSet5.addListener(new chf(this, (byte) 7));
            this.D0.setDuration(250L).setInterpolator(h63.f);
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
        ogb ogbVar = this.T0;
        if (z) {
            if (!z2) {
                this.Q0.f(true);
                this.R0.f(true);
                ViewPropertyAnimator translationY = this.I.animate().alpha(1.0f).setDuration(150L).translationY(0.0f);
                h63 h63Var = h63.f;
                translationY.setInterpolator(h63Var).start();
                this.J.animate().alpha(1.0f).setDuration(150L).translationY(0.0f).setInterpolator(h63Var).start();
                this.O.animate().alpha(1.0f).translationY(0.0f).setDuration(150L).setInterpolator(h63Var).start();
                this.L.animate().alpha(1.0f).translationY(0.0f).setDuration(150L).setInterpolator(h63Var).start();
                this.M.animate().alpha(1.0f).translationY(0.0f).setDuration(150L).setInterpolator(h63Var).start();
                this.R.animate().alpha(1.0f).translationY(0.0f).setDuration(150L).setInterpolator(h63Var).start();
                this.m0.animate().alpha(1.0f).translationY(0.0f).setDuration(150L).setInterpolator(h63Var).start();
                this.k0.animate().alpha(1.0f).setDuration(150L).setInterpolator(h63Var).start();
                this.l0.animate().alpha(1.0f).setDuration(150L).setInterpolator(h63Var).start();
                ValueAnimator ofFloat = ValueAnimator.ofFloat(this.B0, 1.0f);
                this.S0 = ofFloat;
                ofFloat.addUpdateListener(ogbVar);
                this.S0.setDuration(150L).setInterpolator(h63Var);
                this.S0.start();
                this.m0.setEnabled(true);
            }
        } else if (z2) {
            ViewPropertyAnimator duration = this.O.animate().alpha(0.0f).translationY(-nm.M(10.0f)).setDuration(150L);
            h63 h63Var2 = h63.f;
            duration.setInterpolator(h63Var2).start();
            this.L.animate().alpha(0.0f).translationY(-nm.M(10.0f)).setDuration(150L).setInterpolator(h63Var2).start();
            this.M.animate().alpha(0.0f).translationY(-nm.M(10.0f)).setDuration(150L).setInterpolator(h63Var2).start();
            this.R.animate().alpha(0.0f).translationY(-nm.M(10.0f)).setDuration(150L).setInterpolator(h63Var2).start();
            this.I.animate().alpha(0.0f).setDuration(150L).translationY(-nm.M(10.0f)).setInterpolator(h63Var2).start();
            this.J.animate().alpha(0.0f).setDuration(150L).translationY(-nm.M(10.0f)).setInterpolator(h63Var2).start();
            this.m0.animate().alpha(0.0f).translationY(nm.M(10.0f)).setDuration(150L).setInterpolator(h63Var2).start();
            this.k0.animate().alpha(0.0f).setDuration(150L).setInterpolator(h63Var2).start();
            this.l0.animate().alpha(0.0f).setDuration(150L).setInterpolator(h63Var2).start();
            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(this.B0, 0.0f);
            this.S0 = ofFloat2;
            ofFloat2.addUpdateListener(ogbVar);
            this.S0.setDuration(150L).setInterpolator(h63Var2);
            this.S0.start();
            nm.r(this.V0);
            this.U0 = false;
            this.m0.setEnabled(false);
            this.R0.f(true);
            i = yv7.f2;
            this.A0 = z;
            ghf ghfVar = this.x0;
            if (z) {
                ghfVar.setSystemUiVisibility(ghfVar.getSystemUiVisibility() | 4);
            } else {
                ghfVar.setSystemUiVisibility(ghfVar.getSystemUiVisibility() & (-5));
            }
            this.P0.animate().translationY((-nm.M(16.0f)) - (this.A0 ? nm.M(80.0f) : 0)).setDuration(150L).setStartDelay(i).setInterpolator(h63.f).start();
        }
        i = 0;
        this.A0 = z;
        ghf ghfVar2 = this.x0;
        if (z) {
        }
        this.P0.animate().translationY((-nm.M(16.0f)) - (this.A0 ? nm.M(80.0f) : 0)).setDuration(150L).setStartDelay(i).setInterpolator(h63.f).start();
    }

    public final void s() {
        if (VoIPService.getSharedInstance() != null) {
            xgf xgfVar = this.V0;
            nm.r(xgfVar);
            this.U0 = false;
            if (this.C0 && this.A0) {
                nm.i3(xgfVar, 3000L);
                this.U0 = true;
            }
        }
    }

    public final void t() {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            if (this.z0.isTouchExplorationEnabled()) {
                this.s.announceForAccessibility(!this.q0 ? ki6.M0(2131754727, null) : ki6.M0(2131754728, null));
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
                hhf hhfVar = new hhf(this, this.s.getContext(), r0[0], r0[1]);
                this.r0 = hhfVar;
                WindowInsets windowInsets = this.u0;
                if (windowInsets != null) {
                    hhfVar.setBottomPadding(windowInsets.getSystemWindowInsetBottom());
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
                Transition duration = new h7((byte) 4).setDuration(250L);
                h63 h63Var = h63.f;
                transitionSet.addTransition(duration.setInterpolator(h63Var)).addTransition(new ChangeBounds().setDuration(250L).setInterpolator(h63Var));
                transitionSet.excludeChildren(mjf.class, true);
                transitionSet.excludeChildren(gkf.class, true);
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
                wic wicVar = sharedInstance.privateCall;
                if (wicVar != null && wicVar.video && i == 15) {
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
                this.n.c(R.drawable.calls_decline, -1, -1041108, 1.0f, true, ki6.M0(2131742856, null), false, z);
                this.n.setOnClickListener(new ygf(this, null == true ? 1 : 0));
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
    /* JADX WARN: Type inference failed for: r0v17, types: [cg0] */
    /* JADX WARN: Type inference failed for: r0v18, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r0v19 */
    /* JADX WARN: Type inference failed for: r0v20, types: [cn] */
    /* JADX WARN: Type inference failed for: r0v35 */
    /* JADX WARN: Type inference failed for: r2v19, types: [cg0] */
    /* JADX WARN: Type inference failed for: r2v20, types: [cg0] */
    /* JADX WARN: Type inference failed for: r2v3, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r2v5, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r2v6, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r2v7, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r2v8, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r2v9, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r3v12, types: [int] */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v25 */
    /* JADX WARN: Type inference failed for: r6v0, types: [cg0[]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void v(boolean z) {
        VoIPService sharedInstance;
        byte[] bArr;
        ?? r6;
        Drawable[] drawableArr;
        boolean z2;
        tm tmVar;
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
            tg4.g(e, false);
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
                nz3.k(emojifyForCall[i2]);
                jz3 g = nz3.g(emojifyForCall[i2]);
                if (g != null) {
                    g.setBounds(z3 ? 1 : 0, z3 ? 1 : 0, nm.M(40.0f), nm.M(40.0f));
                    g.b();
                    int[] iArr = new int[1];
                    TextPaint textPaint = new TextPaint(1);
                    textPaint.setTextSize(nm.M(28.0f));
                    CharSequence m = nz3.m(emojifyForCall[i2], textPaint.getFontMetricsInt(), z3, iArr, z3 ? 1 : 0);
                    boolean z4 = m instanceof Spannable;
                    int i3 = this.a;
                    if (z4) {
                        Spannable spannable = (Spannable) m;
                        kz3[] kz3VarArr = (kz3[]) spannable.getSpans(z3 ? 1 : 0, spannable.length(), kz3.class);
                        nn[] nnVarArr = (nn[]) spannable.getSpans(z3 ? 1 : 0, spannable.length(), nn.class);
                        if (kz3VarArr != null) {
                            if ((iArr[z3 ? 1 : 0] - kz3VarArr.length) - (nnVarArr == null ? z3 ? 1 : 0 : nnVarArr.length) <= 0) {
                                int length = kz3VarArr.length;
                                int i4 = z3 ? 1 : 0;
                                ?? r3 = z3;
                                while (i4 < length) {
                                    kz3 kz3Var = kz3VarArr[i4];
                                    h8c h8cVar = new h8c();
                                    h8cVar.short_name = "StaticEmoji";
                                    TLRPC.TL_messages_stickerSet n0 = sy6.e0(i3).n0(h8cVar, Integer.valueOf((int) r3), false, true, new mo9(this, (byte) 28));
                                    if (n0 != null) {
                                        String replace = kz3Var.d.replace("️", "");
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
                                            if (TextUtils.equals(xa7.W(document, null, null).replace("️", ""), replace)) {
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
                            if ((drawable instanceof cn) && ((cn) drawable).h() == document.id) {
                                r0 = (cn) drawableArr[i2];
                            } else {
                                cn cnVar = new cn(21, i3, document);
                                drawableArr[i2] = cnVar;
                                r0 = cnVar;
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
                if (drawable2 instanceof jz3) {
                    z2 = ((jz3) drawable2).a();
                } else {
                    if ((drawable2 instanceof cn) && (tmVar = ((cn) drawable2).k) != null) {
                        Drawable drawable3 = tmVar.e0;
                        if (!(drawable3 instanceof jz3) || ((jz3) drawable3).a()) {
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
                            vs8.u(r6[i8].animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f), h63.k, 250L);
                        }
                    }
                }
                this.R0.postDelayed(new xgf(this, (byte) 9), 1000L);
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
        u51 u51Var = this.O;
        if (i2 != i) {
            nm.Q3(u51Var, i);
        } else {
            u51Var.setImageResource(i);
        }
        this.N = i;
    }

    public final void x() {
        this.n0.setColor(ro2.p(-16777216, (int) (this.B0 * 102.0f * this.I0)));
        this.o0.setColor(ro2.p(-16777216, (int) (127.5f * this.I0)));
        ihf ihfVar = this.s;
        if (ihfVar != null) {
            ihfVar.invalidate();
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:129:0x083b  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0915  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0969  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0644  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0a0e  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x0a53  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x0a74  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x0b37  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x0b88  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x0b80  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x0aae  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x0ad2  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x0af1  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x0ac6  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x0a80  */
    /* JADX WARN: Removed duplicated region for block: B:274:0x0bd4  */
    /* JADX WARN: Removed duplicated region for block: B:281:0x0bf2  */
    /* JADX WARN: Removed duplicated region for block: B:289:0x0cb9  */
    /* JADX WARN: Removed duplicated region for block: B:304:0x0d30  */
    /* JADX WARN: Removed duplicated region for block: B:309:0x0d4b A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:314:0x0d56  */
    /* JADX WARN: Removed duplicated region for block: B:317:0x0d5d  */
    /* JADX WARN: Removed duplicated region for block: B:322:0x0d8a  */
    /* JADX WARN: Removed duplicated region for block: B:325:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:326:0x0d6f  */
    /* JADX WARN: Removed duplicated region for block: B:332:0x0c69  */
    /* JADX WARN: Removed duplicated region for block: B:336:0x0be7  */
    /* JADX WARN: Removed duplicated region for block: B:344:0x09df  */
    /* JADX WARN: Removed duplicated region for block: B:357:0x08c8  */
    /* JADX WARN: Removed duplicated region for block: B:380:0x07be  */
    /* JADX WARN: Removed duplicated region for block: B:382:0x0748  */
    /* JADX WARN: Removed duplicated region for block: B:393:0x072f  */
    /* JADX WARN: Removed duplicated region for block: B:402:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x072d  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x073c  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x07b7  */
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
        ugf ugfVar;
        ugf ugfVar2;
        boolean z7;
        boolean z8;
        boolean z9;
        jjf jjfVar;
        VideoSink videoSink;
        boolean isMicMute;
        int i3;
        int remoteAudioState;
        int i4;
        int remoteVideoState;
        boolean z10;
        wic wicVar;
        VoIPService.SharedUIParams sharedUIParams;
        h63 h63Var;
        Layout layout;
        int lineCount;
        float f;
        float f2;
        wic wicVar2;
        float f3;
        boolean z11;
        boolean z12;
        TextView textView;
        byte b;
        if (this.J0 || this.H0) {
            return;
        }
        boolean z13 = true;
        boolean z14 = this.t0 != -1;
        VoIPServiceState sharedState = VoIPService.getSharedState();
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        int i5 = this.s0;
        qzc qzcVar = this.d;
        int i6 = 2;
        if (i5 == 1 || i5 == 2) {
            this.J.b(ki6.M0(2131742864, null), true, z14);
        } else {
            if (i5 != 3) {
                if (i5 == 4) {
                    this.J.b(ki6.M0(2131742853, null), false, z14);
                    VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                    String lastError = sharedInstance2 != null ? sharedInstance2.getLastError() : Instance.ERROR_UNKNOWN;
                    if (TextUtils.equals(lastError, Instance.ERROR_UNKNOWN)) {
                        nm.i3(new xgf(this, (byte) 2), 1000L);
                    } else if (TextUtils.equals(lastError, Instance.ERROR_INCOMPATIBLE)) {
                        p(nm.X2(ki6.a0("VoipPeerIncompatible", null, 2131742708, hx2.m(0, qzcVar.first_name, qzcVar.last_name))));
                    } else if (TextUtils.equals(lastError, Instance.ERROR_PEER_OUTDATED)) {
                        if (this.X0) {
                            String a0 = ki6.a0("VoipPeerVideoOutdated", null, 2131742706, n6f.k(qzcVar, true));
                            boolean[] zArr = new boolean[1];
                            v73 v73Var = new v73(0, null, this.b);
                            boolean[] zArr2 = new boolean[3];
                            v73Var.V = ki6.M0(2131742853, null);
                            v73Var.X = nm.X2(a0);
                            String M0 = ki6.M0(2131752532, null);
                            wgf wgfVar = new wgf(this, (byte) 1);
                            v73Var.r0 = M0;
                            v73Var.s0 = wgfVar;
                            String M02 = ki6.M0(2131742705, null);
                            dx9 dx9Var = new dx9((Object) this, (Object) zArr, (byte) 29);
                            v73Var.p0 = M02;
                            v73Var.q0 = dx9Var;
                            v73Var.show();
                            for (int i7 = 0; i7 < 3; i7++) {
                                if (zArr2[i7] && (textView = (TextView) v73Var.d(-(i7 + 1))) != null) {
                                    cke.X(textView, aje.k7, v73Var.m1);
                                }
                            }
                            v73Var.setCanceledOnTouchOutside(true);
                            v73Var.setOnDismissListener(new yg(this, zArr, (byte) 17));
                        } else {
                            p(nm.X2(ki6.a0("VoipPeerOutdated", null, 2131742707, n6f.k(qzcVar, true))));
                        }
                    } else if (TextUtils.equals(lastError, Instance.ERROR_PRIVACY)) {
                        p(nm.X2(ki6.a0(null, null, 2131752549, hx2.m(0, qzcVar.first_name, qzcVar.last_name))));
                        qk.i0(this.b, this.a, qzcVar.id);
                    } else if (TextUtils.equals(lastError, Instance.ERROR_AUDIO_IO)) {
                        p("Error initializing audio hardware");
                    } else if (TextUtils.equals(lastError, Instance.ERROR_LOCALIZED)) {
                        this.x0.b();
                    } else if (TextUtils.equals(lastError, Instance.ERROR_CONNECTION_SERVICE)) {
                        p(ki6.M0(2131742855, null));
                    } else {
                        nm.i3(new xgf(this, (byte) 1), 1000L);
                    }
                } else if (i5 != 5) {
                    switch (i5) {
                        case 11:
                            boolean z15 = sharedInstance != null && sharedInstance.hasRate();
                            this.h0.c();
                            if (!z15 || this.J0) {
                                nm.i3(new xgf(this, (byte) 0), 200L);
                                break;
                            } else {
                                if (this.A0) {
                                    int[] iArr = new int[2];
                                    int i8 = nm.q.x;
                                    this.n.getLocationOnScreen(iArr);
                                    int measuredWidth = ((i8 - iArr[0]) - ((this.n.getMeasuredWidth() - nm.M(52.0f)) / 2)) - nm.M(52.0f);
                                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.Y.getLayoutParams();
                                    marginLayoutParams.rightMargin = measuredWidth;
                                    marginLayoutParams.leftMargin = measuredWidth;
                                    this.Y.setTranslationY(iArr[1]);
                                    this.Y.setAlpha(1.0f);
                                    this.Y.setLayoutParams(marginLayoutParams);
                                    this.m0.animate().alpha(0.0f).setDuration(80L).start();
                                    nm.i3(new g7f((Object) this, (Object) sharedInstance, (byte) 24), 2L);
                                    b = 0;
                                } else {
                                    this.m0.setVisibility(8);
                                    FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.Y.getLayoutParams();
                                    layoutParams.rightMargin = nm.M(18.0f);
                                    layoutParams.leftMargin = nm.M(18.0f);
                                    int M2 = nm.M(36.0f);
                                    layoutParams.bottomMargin = M2;
                                    WindowInsets windowInsets = this.u0;
                                    if (windowInsets != null) {
                                        layoutParams.bottomMargin = windowInsets.getSystemWindowInsetBottom() + M2;
                                    }
                                    layoutParams.gravity = 80;
                                    this.Y.setLayoutParams(layoutParams);
                                    this.Y.animate().alpha(1.0f).setDuration(250L).start();
                                    b = 0;
                                    this.Y.a(new vgf(this, sharedInstance, b), false);
                                }
                                this.U.setVisibility(b);
                                fq0 fq0Var = this.U;
                                wgf wgfVar2 = new wgf(this, b);
                                fb9[] fb9VarArr = (fb9[]) fq0Var.d;
                                fq0Var.e = wgfVar2;
                                u6a u6aVar = (u6a) fq0Var.c;
                                u6aVar.setVisibility(b);
                                ((FrameLayout) fq0Var.b).setVisibility(b);
                                AnimatorSet animatorSet = new AnimatorSet();
                                Property property = View.ALPHA;
                                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(u6aVar, (Property<u6a, Float>) property, 0.0f, 1.0f);
                                Property property2 = View.SCALE_X;
                                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(u6aVar, (Property<u6a, Float>) property2, 0.7f, 1.0f);
                                Property property3 = View.SCALE_Y;
                                ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(u6aVar, (Property<u6a, Float>) property3, 0.7f, 1.0f);
                                float f4 = 0.0f;
                                Property property4 = View.TRANSLATION_Y;
                                animatorSet.playTogether(ofFloat, ofFloat2, ofFloat3, ObjectAnimator.ofFloat(u6aVar, (Property<u6a, Float>) property4, nm.M(24.0f), 0.0f));
                                animatorSet.setInterpolator(h63.f);
                                animatorSet.setDuration(250L);
                                int i9 = 0;
                                while (i9 < fb9VarArr.length) {
                                    AnimatorSet animatorSet2 = new AnimatorSet();
                                    fb9VarArr[i9].setAlpha(f4);
                                    float[] fArr = new float[i6];
                                    // fill-array-data instruction
                                    fArr[0] = 0.0f;
                                    fArr[1] = 1.0f;
                                    ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(fb9VarArr[i9], (Property<fb9, Float>) property, fArr);
                                    float[] fArr2 = new float[i6];
                                    // fill-array-data instruction
                                    fArr2[0] = 0.3f;
                                    fArr2[1] = 1.0f;
                                    ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(fb9VarArr[i9], (Property<fb9, Float>) property2, fArr2);
                                    AnimatorSet animatorSet3 = animatorSet;
                                    float[] fArr3 = new float[i6];
                                    // fill-array-data instruction
                                    fArr3[0] = 0.3f;
                                    fArr3[1] = 1.0f;
                                    ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat(fb9VarArr[i9], (Property<fb9, Float>) property3, fArr3);
                                    fb9 fb9Var = fb9VarArr[i9];
                                    Property property5 = property3;
                                    float[] fArr4 = new float[i6];
                                    fArr4[0] = nm.M(30.0f);
                                    fArr4[1] = 0.0f;
                                    ObjectAnimator ofFloat7 = ObjectAnimator.ofFloat(fb9Var, (Property<fb9, Float>) property4, fArr4);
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
                                    h63 h63Var2 = h63.f;
                                    duration.setInterpolator(h63Var2).setListener(new vl4(this.S)).start();
                                    this.R.animate().scaleX(1.0f).scaleY(1.0f).translationY(0.0f).setInterpolator(h63Var2).setDuration(250L).start();
                                    this.V.animate().alpha(0.0f).scaleY(0.7f).scaleX(0.7f).translationY(-nm.M(120.0f)).setListener(new vl4(this.S)).setDuration(250L).setInterpolator(h63Var2).start();
                                }
                                for (cg0 cg0Var : this.Z) {
                                    cg0Var.animate().alpha(0.0f).scaleX(0.0f).scaleY(0.0f).setInterpolator(h63.f).setDuration(250L).start();
                                }
                                this.I.animate().alpha(0.0f).setDuration(70L).setListener(new chf(this, (byte) 5)).start();
                                ViewPropertyAnimator alpha = this.O.animate().alpha(0.0f);
                                h63 h63Var3 = h63.f;
                                vs8.u(alpha, h63Var3, 250L);
                                this.O.setVisibility(8);
                                this.J.d(false, true);
                                this.J.c(false);
                                kjf kjfVar = this.J.d;
                                kjfVar.n = true;
                                kjfVar.invalidate();
                                qu5 qu5Var = this.H;
                                qu5Var.setShowWaves(false);
                                AnimatorSet animatorSet4 = qu5Var.c;
                                if (animatorSet4 != null) {
                                    animatorSet4.cancel();
                                }
                                AnimatorSet animatorSet5 = new AnimatorSet();
                                qu5Var.c = animatorSet5;
                                Property property6 = View.ALPHA;
                                float[] fArr5 = new float[i11];
                                fArr5[0] = qu5Var.getAlpha();
                                fArr5[1] = 1.0f;
                                ObjectAnimator ofFloat8 = ObjectAnimator.ofFloat(qu5Var, (Property<qu5, Float>) property6, fArr5);
                                Property property7 = View.TRANSLATION_Y;
                                float[] fArr6 = new float[i11];
                                fArr6[0] = qu5Var.getTranslationY();
                                fArr6[1] = -nm.M(24.0f);
                                ObjectAnimator ofFloat9 = ObjectAnimator.ofFloat(qu5Var, (Property<qu5, Float>) property7, fArr6);
                                Property property8 = View.SCALE_X;
                                float[] fArr7 = new float[3];
                                fArr7[0] = qu5Var.getScaleX();
                                fArr7[1] = 0.9f;
                                fArr7[i11] = 1.0f;
                                ObjectAnimator ofFloat10 = ObjectAnimator.ofFloat(qu5Var, (Property<qu5, Float>) property8, fArr7);
                                Property property9 = View.SCALE_Y;
                                float[] fArr8 = new float[3];
                                fArr8[0] = qu5Var.getScaleY();
                                fArr8[1] = 0.9f;
                                fArr8[i11] = 1.0f;
                                ObjectAnimator ofFloat11 = ObjectAnimator.ofFloat(qu5Var, (Property<qu5, Float>) property9, fArr8);
                                Animator[] animatorArr2 = new Animator[4];
                                animatorArr2[0] = ofFloat8;
                                animatorArr2[1] = ofFloat9;
                                animatorArr2[i11] = ofFloat10;
                                animatorArr2[3] = ofFloat11;
                                animatorSet5.playTogether(animatorArr2);
                                qu5Var.c.setInterpolator(h63Var3);
                                qu5Var.c.setDuration(300L);
                                qu5Var.c.setStartDelay(250L);
                                qu5Var.c.start();
                                u(true);
                                this.n.setVisibility(4);
                                this.d0.setAlpha(0.0f);
                                this.d0.setVisibility(8);
                                this.c0.setAlpha(0.0f);
                                this.c0.setVisibility(8);
                                hhf hhfVar = this.r0;
                                if (hhfVar != null) {
                                    hhfVar.a(false, false);
                                }
                                this.P0.animate().alpha(0.0f).setDuration(250L).start();
                                break;
                            }
                            break;
                        case 12:
                            if (this.t0 != 12) {
                                this.J.b(ki6.M0(2131742854, null), true, z14);
                                break;
                            }
                            break;
                        case 13:
                            this.J.b(ki6.M0(2131742663, null), true, z14);
                            break;
                        case 14:
                            this.J.b(ki6.M0(2131742691, null), true, z14);
                            break;
                        case 15:
                            this.i0.setRetryMod(false);
                            if (sharedState != null) {
                                if (sharedState.isConference()) {
                                    this.J.b(ki6.M0(2131742743, null), false, z14);
                                    this.i0.setTranslationY(0.0f);
                                } else if (sharedState.isCallingVideo()) {
                                    this.J.b(ki6.M0(2131742742, null), false, z14);
                                    this.i0.setTranslationY(-nm.M(60.0f));
                                }
                                z = false;
                                z2 = false;
                                break;
                            }
                            this.J.b(ki6.M0(2131742745, null), false, z14);
                            this.i0.setTranslationY(0.0f);
                            z = false;
                            z2 = false;
                        case 16:
                            if (this.t0 != 16) {
                                this.J.b(ki6.M0(2131742690, null), true, z14);
                                break;
                            }
                            break;
                        case 17:
                            this.J.b(ki6.M0(2131742937, null), false, z14);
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
                        jjf jjfVar2 = this.g0;
                        if (z14) {
                            jjfVar2.animate().alpha(f3).setDuration(250L).start();
                        } else {
                            jjfVar2.animate().cancel();
                            this.g0.setAlpha(f3);
                        }
                        if (!this.g0.d.c.S && !this.L0) {
                            i = 0;
                            this.p0 = false;
                            if (!this.q0 || this.p0) {
                                this.w.setVisibility(4);
                            } else {
                                this.w.setVisibility(i);
                                jjf jjfVar3 = this.g0;
                                if (z14) {
                                    jjfVar3.animate().alpha(0.0f).setDuration(250L).start();
                                } else {
                                    jjfVar3.animate().cancel();
                                    this.g0.setAlpha(0.0f);
                                }
                            }
                            z3 = this.q0;
                            if (z3 || !this.p0) {
                                this.K0 = false;
                            }
                            z4 = (z3 || !this.K0 || nm.J1(this.b)) ? false : true;
                            o(z14, z16);
                            M = this.H.getTag() != null ? 0 : nm.M(135.0f) + nm.M(12.0f);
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
                                    this.i0.animate().setListener(new chf(this, (byte) 9)).alpha(0.0f);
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
                                nm.i3(this.V0, 3000L);
                                this.U0 = true;
                            }
                            int i12 = this.s0;
                            boolean z17 = i12 == 11 && this.A0;
                            boolean z18 = (!z13 || i12 == 16 || i12 == 11 || i12 == 12 || i12 == 14 || i12 == 6 || !this.A0 || sharedInstance == null || (wicVar2 = sharedInstance.privateCall) == null || !wicVar2.conference_supported) ? false : true;
                            ImageView imageView = this.L;
                            if (z14) {
                                imageView.setVisibility(z17 ? 0 : 8);
                                this.L.setAlpha(z17 ? 1.0f : 0.0f);
                                this.M.setVisibility(z18 ? 0 : 8);
                                this.M.setAlpha(z18 ? 1.0f : 0.0f);
                                this.P0.setTranslationY((-nm.M(16.0f)) - (this.A0 ? nm.M(80.0f) : 0));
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
                                this.P0.animate().translationY((-nm.M(16.0f)) - (this.A0 ? nm.M(80.0f) : 0)).setDuration(150L).setInterpolator(h63.f).start();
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
                                M += nm.M(24.0f);
                                layout = this.X.getLayout();
                                if (layout != null && (lineCount = layout.getLineCount()) > 2) {
                                    M = mq1.i(lineCount, 2, nm.M(20.0f), M);
                                }
                            }
                            if (this.s0 == 11 && !this.q0 && !this.p0) {
                                M -= nm.M(24.0f);
                            }
                            if (!this.q0 || this.p0) {
                                M -= nm.M(60.0f);
                            }
                            if (z14) {
                                z6 = z16;
                                this.b0.setTranslationY(M);
                            } else {
                                if (this.F0 && (this.q0 || this.p0)) {
                                    ViewPropertyAnimator duration2 = this.b0.animate().setStartDelay(0L).alpha(0.0f).setDuration(150L);
                                    h63 h63Var4 = h63.f;
                                    duration2.setInterpolator(h63Var4).start();
                                    h63Var = h63Var4;
                                    z6 = z16;
                                } else {
                                    z6 = z16;
                                    ViewPropertyAnimator duration3 = this.b0.animate().setStartDelay(250L).alpha(1.0f).setDuration(150L);
                                    h63Var = h63.f;
                                    duration3.setInterpolator(h63Var).start();
                                }
                                if (M != this.y0) {
                                    this.b0.animate().setStartDelay(this.s0 == 11 ? 250L : 0L).translationY(M).setDuration(200L).setInterpolator(h63Var).start();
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
                                ijf ijfVar = (!this.q0 || sharedInstance.isScreencast()) ? null : this.h0.d;
                                if (!this.o1 || (jjfVar = this.n1) == null) {
                                    if (z4) {
                                        videoSink = this.f0;
                                        sharedInstance.setSinks(ijfVar, videoSink);
                                        if (z14) {
                                            aif aifVar = this.P0;
                                            aifVar.f = false;
                                            if (!aifVar.e && aifVar.getParent() != null) {
                                                TransitionManager.beginDelayedTransition(aifVar, aifVar.d);
                                            }
                                        }
                                        isMicMute = sharedInstance.isMicMute();
                                        aif aifVar2 = this.P0;
                                        if (isMicMute) {
                                            aifVar2.c("self-muted");
                                        } else {
                                            aifVar2.a(R.drawable.calls_mute_mini, ki6.M0(2131742731, null), "self-muted");
                                        }
                                        if ((!this.q0 || this.p0) && (((i3 = this.s0) == 3 || i3 == 5) && sharedInstance.getCallDuration() > 500)) {
                                            remoteAudioState = sharedInstance.getRemoteAudioState();
                                            aif aifVar3 = this.P0;
                                            if (remoteAudioState != 0) {
                                                i4 = 1;
                                                aifVar3.a(R.drawable.calls_mute_mini, ki6.a0("VoipUserMicrophoneIsOff", null, 2131742672, aifVar3.b(n6f.k(qzcVar, true))), "muted");
                                            } else {
                                                i4 = 1;
                                                aifVar3.c("muted");
                                            }
                                            remoteVideoState = sharedInstance.getRemoteVideoState();
                                            aif aifVar4 = this.P0;
                                            if (remoteVideoState != 0) {
                                                Object[] objArr = new Object[i4];
                                                objArr[0] = aifVar4.b(n6f.k(qzcVar, i4));
                                                aifVar4.a(R.drawable.calls_camera_mini, ki6.a0("VoipUserCameraIsOff", null, 2131742673, objArr), MediaStreamTrack.VIDEO_TRACK_KIND);
                                            } else {
                                                aifVar4.c(MediaStreamTrack.VIDEO_TRACK_KIND);
                                            }
                                        } else {
                                            int remoteAudioState2 = sharedInstance.getRemoteAudioState();
                                            aif aifVar5 = this.P0;
                                            if (remoteAudioState2 == 0) {
                                                aifVar5.a(R.drawable.calls_mute_mini, ki6.a0("VoipUserMicrophoneIsOff", null, 2131742672, aifVar5.b(n6f.k(qzcVar, true))), "muted");
                                            } else {
                                                aifVar5.c("muted");
                                            }
                                            this.P0.c(MediaStreamTrack.VIDEO_TRACK_KIND);
                                        }
                                        if (this.P0.getChildCount() == 0 && this.p0 && (wicVar = sharedInstance.privateCall) != null && !wicVar.video) {
                                            sharedUIParams = sharedInstance.sharedUIParams;
                                            if (!sharedUIParams.tapToVideoTooltipWasShowed) {
                                                sharedUIParams.tapToVideoTooltipWasShowed = true;
                                                this.Q0.setTranslationY(-((this.s.getMeasuredHeight() - this.m0.getY()) + nm.M(6.0f)));
                                                this.Q0.q(0.0f, this.f.getX() + this.m0.getX() + nm.M(14.0f));
                                                this.Q0.y();
                                                z10 = true;
                                                if (z14) {
                                                    aif aifVar6 = this.P0;
                                                    if (aifVar6.f) {
                                                        aifVar6.e = z10;
                                                        nm.i3(new ehf(aifVar6, (byte) 3), 700L);
                                                    }
                                                    aifVar6.f = false;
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
                                        jjfVar = this.g0;
                                    }
                                }
                                videoSink = jjfVar.d;
                                sharedInstance.setSinks(ijfVar, videoSink);
                                if (z14) {
                                }
                                isMicMute = sharedInstance.isMicMute();
                                aif aifVar22 = this.P0;
                                if (isMicMute) {
                                }
                                if (this.q0) {
                                }
                                remoteAudioState = sharedInstance.getRemoteAudioState();
                                aif aifVar32 = this.P0;
                                if (remoteAudioState != 0) {
                                }
                                remoteVideoState = sharedInstance.getRemoteVideoState();
                                aif aifVar42 = this.P0;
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
                            ugfVar = this.d0;
                            if (ugfVar.getParent() == null && z14) {
                                ugfVar.a0 = childsHight;
                            } else {
                                ugfVar.a0 = childsHight;
                            }
                            ugfVar2 = this.c0;
                            if (ugfVar2.getParent() == null && z14) {
                                ugfVar2.a0 = childsHight;
                            } else {
                                ugfVar2.a0 = childsHight;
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
                            ugf ugfVar3 = this.d0;
                            if (z4) {
                                if (ugfVar3.getTag() != null) {
                                    this.d0.setIsActive(false);
                                    this.d0.animate().alpha(0.0f).scaleX(0.5f).scaleY(0.5f).setListener(new chf(this, (byte) 6)).setDuration(150L).setInterpolator(h63.f).start();
                                    this.d0.setTag(null);
                                }
                            } else if (ugfVar3.getTag() == null) {
                                this.d0.setIsActive(z7);
                                if (this.d0.getVisibility() != 0) {
                                    this.d0.setVisibility(0);
                                    this.d0.setAlpha(0.0f);
                                    this.d0.setScaleX(0.5f);
                                    this.d0.setScaleY(0.5f);
                                }
                                this.d0.animate().setListener(null).cancel();
                                ugf ugfVar4 = this.d0;
                                ugfVar4.g0 = true;
                                ugfVar4.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).setInterpolator(h63.f).setStartDelay(150L).withEndAction(new xgf(this, (byte) 3)).start();
                                this.d0.setTag(1);
                            }
                            this.c0.a();
                            this.d0.a();
                            w();
                            if (this.s0 == 3) {
                                vjf vjfVar = this.x;
                                if (vjfVar.O && !vjfVar.H) {
                                    vjfVar.H = true;
                                    int M3 = nm.M(12.0f);
                                    vjfVar.J = M3;
                                    ValueAnimator ofInt = ValueAnimator.ofInt(0, M3);
                                    vjfVar.c = ofInt;
                                    ofInt.addUpdateListener(new ujf(vjfVar, (byte) 0));
                                    vjfVar.c.setInterpolator(h63.g);
                                    vjfVar.c.setDuration(200L);
                                    vjfVar.c.start();
                                }
                                this.H.a();
                                int i14 = this.w.c0;
                                if (i14 != 2 && i14 != 3) {
                                    int[] iArr2 = new int[2];
                                    this.H.getLocationOnScreen(iArr2);
                                    z8 = true;
                                    this.w.b(nm.M(106.0f) + iArr2[0], nm.M(106.0f) + iArr2[1], this.t0 != -1);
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
                                    xgf xgfVar = this.W0;
                                    nm.r(xgfVar);
                                    if (this.s0 == 3) {
                                        nm.i3(xgfVar, 10000L);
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
                            xgf xgfVar2 = this.W0;
                            nm.r(xgfVar2);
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
                        nm.i3(this.V0, 3000L);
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
                        M += nm.M(24.0f);
                        layout = this.X.getLayout();
                        if (layout != null) {
                            M = mq1.i(lineCount, 2, nm.M(20.0f), M);
                        }
                    }
                    if (this.s0 == 11) {
                        M -= nm.M(24.0f);
                    }
                    if (!this.q0) {
                    }
                    M -= nm.M(60.0f);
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
                    ugfVar = this.d0;
                    if (ugfVar.getParent() == null) {
                    }
                    ugfVar.a0 = childsHight;
                    ugfVar2 = this.c0;
                    if (ugfVar2.getParent() == null) {
                    }
                    ugfVar2.a0 = childsHight;
                    this.c0.setUiVisible(this.A0);
                    this.d0.setUiVisible(this.A0);
                    if (this.q0) {
                    }
                    ugf ugfVar32 = this.d0;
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
                    xgf xgfVar22 = this.W0;
                    nm.r(xgfVar22);
                    if (this.s0 == 3) {
                    }
                }
            }
            v(z14);
            if (this.s0 == 5) {
                z = this.v0;
                if (!z && this.t0 != 5) {
                    this.J.b(ki6.M0(2131742864, null), true, z14);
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

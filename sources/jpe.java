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
import org.telegram.tgnet.tl.TL_phone;
import org.webrtc.EglBase;
import org.webrtc.MediaStreamTrack;
import org.webrtc.RendererCommon;
import org.webrtc.VideoSink;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class jpe implements VoIPService.StateListener, m28 {
    public static jpe p1;
    public boolean C0;
    public AnimatorSet D0;
    public boolean E0;
    public boolean F0;
    public boolean G0;
    public e06 H;
    public boolean H0;
    public TextView I;
    public float I0;
    public fre J;
    public boolean J0;
    public ipe K;
    public boolean K0;
    public ImageView L;
    public boolean L0;
    public ImageView M;
    public boolean M0;
    public int N;
    public long N0;
    public w61 O;
    public int P;
    public zpe P0;
    public uee Q;
    public yre Q0;
    public tqd R;
    public yre R0;
    public FrameLayout S;
    public ValueAnimator S0;
    public w8 T;
    public dr0 U;
    public boolean U0;
    public h7 V;
    public TextView W;
    public vz0 X;
    public boolean X0;
    public oa4 Y;
    public float Y0;
    public float Z0;
    public final int a;
    public float a1;
    public Activity b;
    public fpe b0;
    public float b1;
    public final TLRPC.User c;
    public roe c0;
    public float c1;
    public final TLRPC.User d;
    public roe d0;
    public boolean d1;
    public fse e;
    public boolean e0;
    public float e1;
    public fse f;
    public ipd f0;
    public float f1;
    public ire g0;
    public int g1;
    public fse h;
    public ire h0;
    public int h1;
    public o4 i0;
    public boolean j0;
    public boolean j1;
    public View k0;
    public boolean k1;
    public View l0;
    public ValueAnimator l1;
    public goe m0;
    public boolean m1;
    public gpe n;
    public ire n1;
    public boolean o1;
    public boolean p0;
    public boolean q0;
    public dpe r0;
    public epe s;
    public int s0;
    public int t0;
    public WindowInsets u0;
    public boolean v0;
    public xre w;
    public float w0;
    public ure x;
    public cpe x0;
    public zre y;
    public int y0;
    public AccessibilityManager z0;
    public final foe r = new foe();
    public final vg0[] Z = new vg0[4];
    public final Drawable[] a0 = new Drawable[4];
    public final Paint n0 = new Paint();
    public final Paint o0 = new Paint();
    public boolean A0 = true;
    public float B0 = 1.0f;
    public final pp O0 = new pp((int[]) null);
    public final zqb T0 = new zqb(this, 24);
    public final uoe V0 = new uoe(this, 12);
    public final uoe W0 = new uoe(this, 13);
    public float i1 = 1.0f;

    public jpe(int i) {
        this.a = i;
        this.c = wp7.w1(i).b2(Long.valueOf(aee.h(i).e()));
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
        q28.e().b(this, q28.X4);
        q28.f(i).b(this, q28.V4);
        q28.e().b(this, q28.r4);
        q28.e().b(this, q28.F2);
        q28.e().b(this, q28.P5);
    }

    public static void h(int[] iArr, int i) {
        jpe jpeVar = p1;
        if (jpeVar != null) {
            if (i == 101) {
                if (VoIPService.getSharedState() == null) {
                    jpeVar.x0.b();
                    return;
                }
                if (iArr.length > 0 && iArr[0] == 0) {
                    jpeVar.i(new xab((byte) 10));
                } else if (!jpeVar.b.shouldShowRequestPermissionRationale("android.permission.RECORD_AUDIO")) {
                    if (VoIPService.getSharedState() != null) {
                        VoIPService.getSharedState().declineIncomingCall();
                    }
                    wpe.h(jpeVar.b, new uoe(jpeVar, (byte) 4), i);
                    return;
                }
            }
            if (i == 102) {
                if (VoIPService.getSharedState() == null) {
                    jpeVar.x0.b();
                } else {
                    if (iArr.length <= 0 || iArr[0] != 0) {
                        return;
                    }
                    jpeVar.t();
                }
            }
        }
    }

    public static void n(Activity activity, int i) {
        int size;
        jpe jpeVar = p1;
        if (jpeVar != null && jpeVar.x0.getParent() == null) {
            jpe jpeVar2 = p1;
            if (jpeVar2 != null) {
                jpeVar2.g0.d.e();
                p1.h0.d.e();
                p1.f0.e();
                cpe cpeVar = p1.x0;
                if (cpeVar != null) {
                    cpeVar.d();
                }
                p1.b();
            }
            p1 = null;
        }
        if (p1 != null || activity.isFinishing()) {
            return;
        }
        boolean z = dqe.d() != null;
        if (VoIPService.getSharedState() == null || VoIPService.getSharedState().getUser() == null) {
            return;
        }
        jpe jpeVar3 = new jpe(i);
        jpeVar3.b = activity;
        p1 = jpeVar3;
        cpe cpeVar2 = new cpe(activity, !z, jpeVar3);
        p1.M0 = ((KeyguardManager) activity.getSystemService("keyguard")).inKeyguardRestrictedInputMode();
        ((PowerManager) activity.getSystemService("power")).isInteractive();
        p1.getClass();
        cpeVar2.setLockOnScreen(p1.M0);
        jpeVar3.x0 = cpeVar2;
        toe toeVar = new toe(jpeVar3, (byte) 3);
        WeakHashMap weakHashMap = dme.a;
        vle.i(cpeVar2, toeVar);
        ((WindowManager) activity.getSystemService("window")).addView(cpeVar2, rre.a());
        jpeVar3.w0 = ViewConfiguration.get(activity).getScaledTouchSlop();
        jpeVar3.z0 = (AccessibilityManager) activity.getSystemService(AccessibilityManager.class);
        epe epeVar = new epe(jpeVar3, activity);
        epeVar.setClipToPadding(false);
        epeVar.setClipChildren(false);
        epeVar.setBackgroundColor(-16777216);
        jpeVar3.x();
        jpeVar3.s = epeVar;
        VoIPServiceState sharedState = VoIPService.getSharedState();
        boolean z2 = sharedState != null && sharedState.isConference();
        foe foeVar = jpeVar3.r;
        jpeVar3.w = new xre(activity, z2, foeVar);
        ire ireVar = new ire(activity, false, true, false, false);
        jpeVar3.g0 = ireVar;
        RendererCommon.ScalingType scalingType = RendererCommon.ScalingType.SCALE_ASPECT_FIT;
        ireVar.d.setScalingType(scalingType);
        jpeVar3.g0.d.setEnableHardwareScaler(true);
        jpeVar3.g0.d.setRotateTextureWithScreen(true);
        jpeVar3.g0.e0 = (byte) 1;
        epeVar.addView(jpeVar3.w, hyg.c(-1.0f, -1));
        TLRPC.User user = jpeVar3.d;
        ure ureVar = new ure(activity, user, foeVar);
        jpeVar3.x = ureVar;
        epeVar.addView(ureVar, hyg.c(-1.0f, -1));
        zre zreVar = new zre(activity);
        byte b = 2;
        if (gl6.e(512)) {
            int i2 = fqd.a;
            Calendar calendar = Calendar.getInstance();
            calendar.setTimeInMillis(System.currentTimeMillis());
            int i3 = calendar.get(2);
            int i4 = calendar.get(5);
            calendar.get(12);
            calendar.get(11);
            if ((i3 == 11 && i4 >= 24 && i4 <= 31) || (i3 == 0 && i4 == 1)) {
                zreVar.a = new b6b(0);
            }
        }
        jpeVar3.y = zreVar;
        epeVar.addView(zreVar, hyg.c(220.0f, -1));
        epeVar.addView(jpeVar3.g0);
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        new pg0(orientation, new int[]{-14994098, -14328963}).f(xef.W0(1), new jsd(jpeVar3, (byte) 1), 0L);
        roe roeVar = new roe(activity);
        jpeVar3.c0 = roeVar;
        roeVar.setDelegate(new toe(jpeVar3, b));
        jpeVar3.c0.d(1.0f, 1.0f);
        jpeVar3.e0 = true;
        ire ireVar2 = new ire(activity, true, false);
        jpeVar3.h0 = ireVar2;
        ireVar2.d.setIsCamera(true);
        jpeVar3.h0.d.setUseCameraRotation(true);
        jpeVar3.c0.setOnTapListener(new voe(jpeVar3, (byte) 1));
        jpeVar3.h0.d.setMirror(true);
        jpeVar3.c0.addView(jpeVar3.h0);
        roe roeVar2 = new roe(activity);
        jpeVar3.d0 = roeVar2;
        roeVar2.W = true;
        roeVar2.c(true, false);
        ipd ipdVar = new ipd(activity);
        jpeVar3.f0 = ipdVar;
        ipdVar.setEnableHardwareScaler(true);
        jpeVar3.f0.setIsCamera(false);
        jpeVar3.f0.setFpsReduction(30.0f);
        jpeVar3.f0.setScalingType(scalingType);
        jpeVar3.d0.addView(jpeVar3.f0, hyg.e(-1, -2, 17));
        jpeVar3.d0.setOnTapListener(new voe(jpeVar3, b));
        jpeVar3.d0.setVisibility(8);
        epeVar.addView(jpeVar3.c0, hyg.c(-2.0f, -2));
        epeVar.addView(jpeVar3.d0);
        View view = new View(activity);
        jpeVar3.k0 = view;
        view.setBackground(new GradientDrawable(orientation, new int[]{0, fr2.p(-16777216, q28.K1)}));
        epeVar.addView(jpeVar3.k0, hyg.e(-1, q28.p2, 80));
        View view2 = new View(activity);
        jpeVar3.l0 = view2;
        view2.setBackground(new GradientDrawable(orientation, new int[]{fr2.p(-16777216, q28.m1), 0}));
        epeVar.addView(jpeVar3.l0, hyg.e(-1, q28.p2, 48));
        tqd tqdVar = new tqd((byte) 22, activity, jpeVar3);
        jpeVar3.R = tqdVar;
        tqdVar.setOrientation(0);
        jpeVar3.R.setPadding(0, 0, 0, an.M(30.0f));
        jpeVar3.R.setClipToPadding(false);
        jpeVar3.R.setContentDescription(oo6.M0(2131742747, null));
        jpeVar3.R.setOnClickListener(new voe(jpeVar3, (byte) 3));
        jpeVar3.T = new w8(activity, foeVar);
        FrameLayout frameLayout = new FrameLayout(activity);
        jpeVar3.S = frameLayout;
        frameLayout.addView(jpeVar3.T, hyg.d(-2, -2.0f, 3, 0.0f, 16.0f, 0.0f, 0.0f));
        jpeVar3.S.setVisibility(8);
        jpeVar3.S.setOnClickListener(new voe(jpeVar3, (byte) 4));
        h7 h7Var = new h7(activity, foeVar);
        jpeVar3.V = h7Var;
        h7Var.setOrientation(1);
        TextView textView = new TextView(activity);
        jpeVar3.W = textView;
        textView.setText(oo6.M0(2131742936, null));
        jpeVar3.W.setTextSize(1, 15.0f);
        jpeVar3.W.setTypeface(an.o());
        jpeVar3.W.setTextColor(-1);
        jpeVar3.W.setGravity(17);
        vz0 vz0Var = new vz0((byte) 9, activity, jpeVar3);
        jpeVar3.X = vz0Var;
        vz0Var.setTextSize(1, 15.0f);
        jpeVar3.X.setTextColor(-1);
        jpeVar3.X.setGravity(17);
        jpeVar3.X.setText(oo6.a0("CallEmojiKeyTooltip", null, 2131752570, TextUtils.ellipsize(nee.k(user, true), jpeVar3.X.getPaint(), an.M(300.0f), TextUtils.TruncateAt.END)));
        jpeVar3.V.setVisibility(8);
        jpeVar3.V.addView(jpeVar3.W);
        jpeVar3.V.addView(jpeVar3.X, hyg.k(0.0f, 8.0f, 0.0f, 0.0f, -2, -2));
        jpeVar3.V.setPadding(an.M(18.0f), an.M(80.0f), an.M(18.0f), an.M(18.0f));
        int i5 = 0;
        while (i5 < 4) {
            vg0 vg0Var = new vg0(activity);
            vg0[] vg0VarArr = jpeVar3.Z;
            vg0VarArr[i5] = vg0Var;
            vg0VarArr[i5].getImageReceiver().V0 = true;
            jpeVar3.R.addView(vg0VarArr[i5], hyg.k(i5 == 0 ? 0.0f : 6.0f, 0.0f, 0.0f, 0.0f, 25, 25));
            i5++;
        }
        fpe fpeVar = new fpe(jpeVar3, activity);
        jpeVar3.b0 = fpeVar;
        fpeVar.setOrientation(1);
        jpeVar3.b0.setFocusable(true);
        jpeVar3.b0.setFocusableInTouchMode(true);
        jpeVar3.H = new e06(activity);
        je0 je0Var = new je0((bqd) null);
        je0Var.q(user);
        e06 e06Var = jpeVar3.H;
        int i6 = jpeVar3.a;
        e06Var.b.m(mz5.m(i6, 0, user), null, je0Var, user);
        jpeVar3.H.setRoundRadius(an.M(135.0f) / 2);
        TextView textView2 = new TextView(activity);
        jpeVar3.I = textView2;
        textView2.setTextSize(1, 28.0f);
        jpeVar3.I.setText(o24.m(a03.m(0, user.first_name, user.last_name), jpeVar3.I.getPaint().getFontMetricsInt(), false, null, 0));
        jpeVar3.I.setMaxLines(2);
        jpeVar3.I.setEllipsize(TextUtils.TruncateAt.END);
        jpeVar3.I.setTextColor(-1);
        jpeVar3.I.setGravity(1);
        jpeVar3.I.setImportantForAccessibility(2);
        jpeVar3.b0.addView(jpeVar3.I, hyg.t(-2, -2, 1, 8, 0, 8, 6));
        fre freVar = new fre(activity);
        freVar.a = new TextView[2];
        int i7 = 0;
        for (int i8 = 2; i7 < i8; i8 = 2) {
            freVar.a[i7] = new TextView(activity);
            freVar.a[i7].setTextSize(1, 15.0f);
            freVar.a[i7].setTextColor(-1);
            freVar.a[i7].setGravity(1);
            freVar.addView(freVar.a[i7]);
            i7++;
        }
        FrameLayout frameLayout2 = new FrameLayout(activity);
        freVar.c = frameLayout2;
        d49 d49Var = new d49(freVar, activity, foeVar);
        d49Var.setTextSize(1, 15.0f);
        d49Var.setTextColor(-1);
        d49Var.setGravity(1);
        d49Var.setPadding(an.M(12.0f), an.M(2.0f), an.M(12.0f), an.M(2.0f));
        d49Var.setText(oo6.M0(2131742662, null));
        frameLayout2.addView(d49Var, hyg.d(-2, -2.0f, 1, 0.0f, 0.0f, 0.0f, 0.0f));
        frameLayout2.setVisibility(8);
        freVar.addView(frameLayout2, hyg.d(-1, -2.0f, 0, 0.0f, 44.0f, 0.0f, 0.0f));
        TextView textView3 = new TextView(activity);
        freVar.b = textView3;
        textView3.setTextSize(1, 15.0f);
        textView3.setTextColor(-1);
        textView3.setGravity(1);
        freVar.addView(textView3, hyg.d(-1, -2.0f, 0, 0.0f, 22.0f, 0.0f, 0.0f));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(oo6.M0(2131742698, null));
        SpannableString spannableString = new SpannableString(".");
        spannableString.setSpan(new noe(new View[]{textView3}), 0, 1, 33);
        spannableStringBuilder.append((CharSequence) spannableString);
        textView3.setText(spannableStringBuilder);
        textView3.setVisibility(8);
        jre jreVar = new jre(activity);
        freVar.d = jreVar;
        freVar.addView(jreVar, hyg.c(-2.0f, -1));
        jpeVar3.J = freVar;
        WeakHashMap weakHashMap2 = dme.a;
        freVar.setImportantForAccessibility(4);
        jpeVar3.b0.addView(jpeVar3.J, hyg.t(-2, -2, 1, 0, 0, 0, 6));
        if (sharedState != null && sharedState.getUser() != null && sharedState.isConference() && sharedState.getGroupCall() != null) {
            ipe ipeVar = new ipe(activity);
            jpeVar3.K = ipeVar;
            long j = sharedState.getUser().id;
            ArrayList<TLRPC.GroupCallParticipant> groupParticipants = sharedState.getGroupParticipants();
            int i9 = sharedState.getGroupCall().participants_count;
            if (groupParticipants != null) {
                size = groupParticipants.size();
            } else if (i9 <= 0) {
                ipeVar.setVisibility(8);
                jpeVar3.b0.addView(jpeVar3.K, hyg.k(0.0f, 22.0f, 0.0f, 0.0f, -1, 30));
            } else {
                size = 0;
            }
            int max = Math.max(i9, size);
            int min = Math.min(3, groupParticipants == null ? 0 : groupParticipants.size());
            af0 af0Var = ipeVar.b;
            af0Var.i(min);
            int i10 = 0;
            while (i10 < min) {
                af0Var.j(i10, i6, wp7.w1(i6).f2(cm3.n(groupParticipants.get(i10).peer)));
                i10++;
                j = j;
            }
            long j2 = j;
            af0Var.a(false, true);
            if (max == 1 && (groupParticipants == null || groupParticipants.size() == 0 || (groupParticipants.size() == 1 && cm3.n(groupParticipants.get(0).peer) == j2))) {
                ipeVar.setVisibility(8);
            } else {
                ipeVar.c = new vmd(oo6.H(',', "Participants", max), 14.0f, an.o());
                ipeVar.setVisibility(0);
                ipeVar.invalidate();
            }
            jpeVar3.b0.addView(jpeVar3.K, hyg.k(0.0f, 22.0f, 0.0f, 0.0f, -1, 30));
        }
        jpeVar3.b0.setClipChildren(false);
        jpeVar3.b0.setClipToPadding(false);
        jpeVar3.b0.setPadding(0, 0, 0, an.M(15.0f));
        jpeVar3.Y = new oa4(activity);
        jpeVar3.U = new dr0(activity, foeVar);
        jpeVar3.Y.setAlpha(0.0f);
        jpeVar3.U.setVisibility(8);
        epeVar.addView(jpeVar3.H, hyg.d(q28.h3, 204.0f, 1, 0.0f, 93.0f, 0.0f, 0.0f));
        epeVar.addView(jpeVar3.b0, hyg.d(-1, -2.0f, 0, 0.0f, 135.0f, 0.0f, 0.0f));
        epeVar.addView(jpeVar3.S, hyg.d(-2, -2.0f, 1, 0.0f, 0.0f, 0.0f, 0.0f));
        epeVar.addView(jpeVar3.V, hyg.d(q28.a5, -2.0f, 49, 0.0f, 118.0f, 0.0f, 0.0f));
        epeVar.addView(jpeVar3.R, hyg.d(-2, -2.0f, 1, 0.0f, 0.0f, 0.0f, 0.0f));
        epeVar.addView(jpeVar3.Y, hyg.d(-1, 52.0f, 5, 0.0f, 0.0f, 0.0f, 0.0f));
        epeVar.addView(jpeVar3.U, hyg.d(-1, -2.0f, 3, 0.0f, 380.0f, 0.0f, 0.0f));
        jpeVar3.m0 = new goe(activity);
        jpeVar3.e = new fse(activity, foeVar);
        jpeVar3.f = new fse(activity, foeVar);
        jpeVar3.h = new fse(activity, foeVar);
        jpeVar3.n = new gpe(activity, 52.0f);
        jpeVar3.e.setTranslationY(an.M(100.0f));
        jpeVar3.e.setScaleX(0.0f);
        jpeVar3.e.setScaleY(0.0f);
        jpeVar3.e.animate().setStartDelay(150L).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(250L).start();
        jpeVar3.f.setTranslationY(an.M(100.0f));
        jpeVar3.f.setScaleX(0.0f);
        jpeVar3.f.setScaleY(0.0f);
        jpeVar3.f.animate().setStartDelay(166L).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(250L).start();
        jpeVar3.h.setTranslationY(an.M(100.0f));
        jpeVar3.h.setScaleX(0.0f);
        jpeVar3.h.setScaleY(0.0f);
        jpeVar3.h.animate().setStartDelay(182L).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(250L).start();
        jpeVar3.n.setTranslationY(an.M(100.0f));
        jpeVar3.n.setScaleX(0.0f);
        jpeVar3.n.setScaleY(0.0f);
        jpeVar3.n.animate().setStartDelay(198L).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(250L).start();
        jpeVar3.m0.addView(jpeVar3.e);
        jpeVar3.m0.addView(jpeVar3.f);
        jpeVar3.m0.addView(jpeVar3.h);
        jpeVar3.m0.addView(jpeVar3.n);
        o4 o4Var = new o4(activity);
        jpeVar3.i0 = o4Var;
        o4Var.setListener(new hpe(jpeVar3));
        jpeVar3.i0.setScaleX(1.15f);
        jpeVar3.i0.setScaleY(1.15f);
        epeVar.addView(jpeVar3.m0, hyg.e(-1, -2, 80));
        float f = an.S1() ? 100 : 27;
        epeVar.addView(jpeVar3.i0, hyg.d(-1, 186.0f, 80, f, 0.0f, f, 0.0f));
        ImageView imageView = new ImageView(activity);
        jpeVar3.M = imageView;
        imageView.setBackground(fqd.d0(fr2.p(-1, 76), 1, -1));
        jpeVar3.M.setImageResource(R.drawable.msg_addcontact);
        jpeVar3.M.setPadding(an.M(16.0f), an.M(16.0f), an.M(16.0f), an.M(16.0f));
        epeVar.addView(jpeVar3.M, hyg.e(56, 56, 53));
        y4h.a(jpeVar3.M);
        ImageView imageView2 = new ImageView(activity);
        jpeVar3.L = imageView2;
        imageView2.setBackground(fqd.d0(fr2.p(-1, 76), 1, -1));
        jpeVar3.L.setImageResource(R.drawable.msg_call_minimize_shadow);
        jpeVar3.L.setPadding(an.M(16.0f), an.M(16.0f), an.M(16.0f), an.M(16.0f));
        jpeVar3.L.setContentDescription(oo6.M0(2131753710, null));
        epeVar.addView(jpeVar3.L, hyg.e(56, 56, 51));
        y4h.a(jpeVar3.L);
        byte b2 = 6;
        w61 w61Var = new w61(activity, b2);
        jpeVar3.O = w61Var;
        w61Var.setContentDescription(oo6.M0(2131742684, null));
        jpeVar3.O.setBackground(fqd.d0(fr2.p(-1, 76), 1, -1));
        jpeVar3.O.setPadding(an.M(12.0f), an.M(12.0f), an.M(12.0f), an.M(12.0f));
        epeVar.addView(jpeVar3.O, hyg.d(56, 56.0f, 53, 0.0f, 56.0f, 0.0f, 0.0f));
        jpeVar3.O.setAlpha(0.0f);
        jpeVar3.O.setOnClickListener(new voe(jpeVar3, (byte) 5));
        jpeVar3.L.setOnClickListener(new voe(jpeVar3, b2));
        jpeVar3.M.setOnClickListener(new kkd(jpeVar3, activity, (byte) 16));
        if (jpeVar3.x0.b) {
            jpeVar3.L.setVisibility(8);
            jpeVar3.M.setVisibility(8);
        }
        zpe zpeVar = new zpe(activity);
        zpeVar.a = new HashMap();
        zpeVar.b = new ArrayList();
        zpeVar.c = new ArrayList();
        TextPaint textPaint = new TextPaint();
        zpeVar.r = textPaint;
        zpeVar.setOrientation(1);
        zpeVar.n = foeVar;
        TransitionSet transitionSet = new TransitionSet();
        zpeVar.d = transitionSet;
        byte b3 = 5;
        transitionSet.addTransition(new Fade(2).setDuration(150L)).addTransition(new ChangeBounds().setDuration(200L)).addTransition(new j7(b3).setDuration(200L));
        transitionSet.setOrdering(0);
        textPaint.setTextSize(an.M(14.0f));
        jpeVar3.P0 = zpeVar;
        zpeVar.setGravity(80);
        jpeVar3.P0.setOnViewsUpdated(new uoe(jpeVar3, b3));
        epeVar.addView(jpeVar3.P0, hyg.d(-1, 200.0f, 80, 16.0f, 0.0f, 16.0f, 0.0f));
        yre yreVar = new yre(activity, 3, foeVar, true);
        yreVar.r(true);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        yreVar.O = alignment;
        yreVar.d = -1L;
        yreVar.u0 = new uoe(jpeVar3, b2);
        yreVar.a0 = true;
        yreVar.h = an.M(320.0f);
        yreVar.e = true;
        yreVar.o(10.0f, 6.0f, 10.0f, 6.0f);
        yreVar.s(8.0f);
        jpeVar3.Q0 = yreVar;
        yreVar.v(oo6.M0(2131743703, null));
        epeVar.addView(jpeVar3.Q0, hyg.d(-2, -2.0f, 80, 19.0f, 0.0f, 19.0f, 0.0f));
        yre yreVar2 = new yre(activity, 1, foeVar, false);
        yreVar2.r(true);
        yreVar2.O = alignment;
        yreVar2.d = 4000L;
        yreVar2.a0 = true;
        yreVar2.h = an.M(320.0f);
        yreVar2.e = true;
        yreVar2.o(10.0f, 6.0f, 10.0f, 6.0f);
        yreVar2.s(8.0f);
        jpeVar3.R0 = yreVar2;
        yreVar2.v(oo6.M0(2131742747, null));
        epeVar.addView(jpeVar3.R0, hyg.d(-2, -2.0f, 1, 0.0f, 0.0f, 0.0f, 0.0f));
        jpeVar3.y();
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            if (!jpeVar3.X0) {
                TL_phone.PhoneCall phoneCall = sharedInstance.privateCall;
                jpeVar3.X0 = phoneCall != null && phoneCall.video;
            }
            jpeVar3.f();
        }
        cpeVar2.addView(epeVar);
        if (z) {
            jpeVar3.I0 = 0.0f;
            jpeVar3.L0 = true;
            VoIPService sharedInstance2 = VoIPService.getSharedInstance();
            if (sharedInstance2 != null && sharedInstance2.getVideoState(false) == 2) {
                jpeVar3.g0.setStub(dqe.d().s);
                jpeVar3.h0.setStub(dqe.d().r);
            }
            jpeVar3.x0.setAlpha(0.0f);
            jpeVar3.y();
            jpeVar3.H0 = true;
            dqe.W = true;
            if (dqe.Y != null) {
                dqe.X.getClass();
                throw null;
            }
            jpeVar3.O0.d();
            an.i3(new uoe(jpeVar3, (byte) 11), 32L);
        } else {
            jpeVar3.I0 = 1.0f;
            jpeVar3.x();
        }
        eqe.d();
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
        float f7 = dqe.d().d.x + dqe.d().I;
        float f8 = dqe.d().d.y + dqe.d().J;
        final float x = this.c0.getX();
        final float y = this.c0.getY();
        final float scaleX = this.c0.getScaleX();
        dqe.X.getClass();
        final float measuredWidth2 = f7 - ((this.g0.getMeasuredWidth() - (this.g0.getMeasuredWidth() * 0.25f)) / 2.0f);
        final float measuredHeight2 = f8 - ((this.g0.getMeasuredHeight() - (this.g0.getMeasuredHeight() * 0.25f)) / 2.0f);
        boolean z4 = this.p0;
        roe roeVar = this.c0;
        final float f9 = 0.0f;
        if (z4) {
            int measuredWidth3 = roeVar.getMeasuredWidth();
            if (!this.q0 || measuredWidth3 == 0) {
                c = 0;
                f5 = 0.0f;
                measuredWidth = 1.0f;
                f6 = 1.0f;
                z3 = false;
            } else {
                f5 = (this.x0.getMeasuredWidth() / measuredWidth3) * 0.25f * 0.4f;
                c = 0;
                measuredWidth = wr1.f(dqe.d().f, 0.25f, 0.4f, (dqe.d().f * 0.25f) + (f7 - ((this.c0.getMeasuredWidth() - (this.c0.getMeasuredWidth() * f5)) / 2.0f))) - an.M(4.0f);
                f6 = wr1.f(dqe.d().h, 0.25f, 0.4f, (dqe.d().h * 0.25f) + (f8 - ((this.c0.getMeasuredHeight() - (this.c0.getMeasuredHeight() * f5)) / 2.0f))) - an.M(4.0f);
                z3 = true;
            }
            float f10 = f5;
            measuredHeight = f6;
            z2 = z3;
            f = f10;
        } else {
            c = 0;
            measuredWidth = f7 - ((roeVar.getMeasuredWidth() - (this.c0.getMeasuredWidth() * 0.25f)) / 2.0f);
            measuredHeight = f8 - ((this.c0.getMeasuredHeight() - (this.c0.getMeasuredHeight() * 0.25f)) / 2.0f);
            f = 0.25f;
            z2 = true;
        }
        final float f11 = measuredWidth;
        final float M = this.p0 ? an.M(4.0f) : 0.0f;
        final float M2 = (an.M(4.0f) * 1.0f) / f;
        if (this.p0) {
            dqe.X.getClass();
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
            this.g0.setRoundCorners((an.M(6.0f) * 1.0f) / 0.25f);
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
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: yoe
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float f13 = 1.0f - floatValue;
                jpe jpeVar = jpe.this;
                jpeVar.I0 = f13;
                jpeVar.x();
                if (z2) {
                    float f14 = (f * floatValue) + (scaleX * f13);
                    jpeVar.c0.setScaleX(f14);
                    jpeVar.c0.setScaleY(f14);
                    jpeVar.c0.setTranslationX((f11 * floatValue) + (x * f13));
                    jpeVar.c0.setTranslationY((measuredHeight * floatValue) + (y * f13));
                    jpeVar.c0.setCornerRadius((M2 * floatValue) + (M * f13));
                    jpeVar.c0.setAlpha((f9 * floatValue) + (1.0f * f13));
                }
                float f15 = (f12 * floatValue) + (1.0f * f13);
                jpeVar.g0.setScaleX(f15);
                jpeVar.g0.setScaleY(f15);
                float f16 = 0.0f * f13;
                float f17 = (measuredWidth2 * floatValue) + f16;
                float f18 = (measuredHeight2 * floatValue) + f16;
                jpeVar.g0.setTranslationX(f17);
                jpeVar.g0.setTranslationY(f18);
                jpeVar.g0.setRoundCorners(((an.M(4.0f) * floatValue) * 1.0f) / f15);
                if (!jpeVar.c0.T) {
                    jpeVar.h0.d(false, floatValue);
                }
                jpeVar.x0.invalidate();
            }
        });
        return ofFloat;
    }

    public final void b() {
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().unregisterStateListener(this);
        }
        q28.e().n(this, q28.X4);
        q28.f(this.a).n(this, q28.V4);
        q28.e().n(this, q28.r4);
        q28.e().n(this, q28.F2);
        q28.e().n(this, q28.P5);
        uee ueeVar = this.Q;
        if (ueeVar != null) {
            ueeVar.dismiss();
            this.Q = null;
        }
    }

    public final void c(boolean z) {
        ValueAnimator ofFloat;
        if (this.E0 && this.F0 != z && this.A0) {
            this.F0 = z;
            ure ureVar = this.x;
            byte b = 1;
            if (ureVar.O && z != ureVar.I) {
                ureVar.I = z;
                float[] fArr = {1.0f, 0.0f};
                if (z) {
                    // fill-array-data instruction
                    fArr[0] = 0.0f;
                    fArr[1] = 1.0f;
                    ofFloat = ValueAnimator.ofFloat(fArr);
                } else {
                    ofFloat = ValueAnimator.ofFloat(fArr);
                }
                ureVar.c = ofFloat;
                ofFloat.addUpdateListener(new tre(ureVar, b));
                ureVar.c.setInterpolator(c93.f);
                ureVar.c.setDuration(200L);
                ureVar.c.start();
            }
            if (z) {
                int i = pwa.b1;
                if (i < 2) {
                    pwa.b1 = i + 2;
                    SharedPreferences.Editor edit = wp7.g1().edit();
                    edit.putInt("callEncryptionHintDisplayedCount", pwa.b1);
                    edit.apply();
                }
                this.R0.f(true);
                an.r(this.V0);
                this.U0 = false;
                if (this.H.getVisibility() == 0) {
                    this.H.animate().setStartDelay(0L).translationY(an.M(48.0f)).scaleY(0.1f).scaleX(0.1f).alpha(0.0f).setDuration(200L).setInterpolator(c93.f).start();
                }
                this.S.animate().setListener(null).cancel();
                this.S.setVisibility(0);
                this.S.setAlpha(0.0f);
                this.S.setScaleX(0.3f);
                this.S.setScaleY(0.3f);
                this.S.animate().alpha(1.0f).scaleY(1.0f).scaleX(1.0f).setDuration(340L).setInterpolator(c93.g).start();
                ViewPropertyAnimator translationY = this.R.animate().scaleX(1.72f).scaleY(1.72f).translationY(an.M(140.0f));
                c93 c93Var = c93.f;
                g09.u(translationY, c93Var, 400L);
                this.V.animate().setListener(null).cancel();
                this.V.setVisibility(0);
                this.V.setTranslationY(-an.M(120.0f));
                this.V.setScaleX(0.7f);
                this.V.setScaleY(0.7f);
                this.V.setAlpha(0.0f);
                this.V.animate().alpha(1.0f).translationY(0.0f).scaleX(1.0f).scaleY(1.0f).setDuration(400L).setListener(new zoe(this, (byte) 3)).setInterpolator(c93Var).start();
            } else {
                if (this.H.getVisibility() == 0) {
                    this.H.animate().setStartDelay(50L).translationY(0.0f).scaleX(1.0f).scaleY(1.0f).alpha(1.0f).setDuration(250L).setInterpolator(c93.f).start();
                }
                this.S.animate().setListener(null).cancel();
                ViewPropertyAnimator duration = this.S.animate().alpha(0.0f).scaleY(0.3f).scaleX(0.3f).setDuration(230L);
                c93 c93Var2 = c93.f;
                duration.setInterpolator(c93Var2).setListener(new op4(this.S)).start();
                this.R.animate().scaleX(1.0f).scaleY(1.0f).translationY(0.0f).setInterpolator(c93Var2).setDuration(280L).start();
                this.V.animate().setListener(null).cancel();
                this.V.animate().alpha(0.0f).scaleY(0.7f).scaleX(0.7f).translationY(-an.M(120.0f)).setListener(new zoe(this, (byte) 4)).setDuration(250L).setInterpolator(c93Var2).start();
            }
            this.t0 = this.s0;
            y();
        }
    }

    public final void d() {
        this.x0.b();
    }

    @Override // m28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == q28.V4) {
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
        if (i == q28.r4) {
            v(true);
            return;
        }
        if (i == q28.F2) {
            this.x0.b();
            return;
        }
        if (i == q28.X4) {
            this.H.setAmplitude(((Float) objArr[0]).floatValue() * 15.0f);
            return;
        }
        if (i == q28.P5) {
            boolean booleanValue = ((Boolean) objArr[0]).booleanValue();
            this.j0 = booleanValue;
            if (booleanValue) {
                this.H.b(true, true);
            }
        }
    }

    public final void e() {
        jpe jpeVar;
        byte b = 0;
        if (this.j1) {
            this.j1 = false;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
            this.l1 = ofFloat;
            jpeVar = this;
            ofFloat.addUpdateListener(new c25(jpeVar, this.i1, this.b1, this.c1, (byte) 2));
            jpeVar.l1.addListener(new zoe(jpeVar, b));
            jpeVar.l1.setDuration(350L);
            jpeVar.l1.setInterpolator(c93.f);
            jpeVar.l1.start();
        } else {
            jpeVar = this;
        }
        jpeVar.k1 = false;
        jpeVar.d1 = false;
    }

    public final void f() {
        this.h0.d.b(VideoCapturerDevice.getEglBase().getEglBaseContext(), new ape(this));
        this.g0.d.c(VideoCapturerDevice.getEglBase().getEglBaseContext(), new bpe(this), EglBase.CONFIG_PLAIN, new lpe());
        this.f0.b(VideoCapturerDevice.getEglBase().getEglBaseContext(), null);
    }

    public final void g() {
        if (this.J0 || this.H0) {
            return;
        }
        dpe dpeVar = this.r0;
        if (dpeVar != null) {
            dpeVar.a(false, false);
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
                jpe jpeVar = p1;
                dqe.f(jpeVar.b, jpeVar.a, jpeVar.x0.getMeasuredWidth(), measuredHeight, 1);
                WindowInsets windowInsets = p1.u0;
                if (windowInsets != null) {
                    dqe.Z = windowInsets.getSystemWindowInsetTop();
                    p1.u0.getSystemWindowInsetBottom();
                }
            }
            if (dqe.d() != null) {
                ViewPropertyAnimator duration = this.O.animate().alpha(0.0f).setDuration(150L);
                c93 c93Var = c93.f;
                duration.setInterpolator(c93Var).start();
                this.L.animate().alpha(0.0f).setDuration(150L).setInterpolator(c93Var).start();
                this.M.animate().alpha(0.0f).setDuration(150L).setInterpolator(c93Var).start();
                this.R.animate().alpha(0.0f).setDuration(150L).setInterpolator(c93Var).start();
                this.b0.animate().alpha(0.0f).setDuration(150L).setInterpolator(c93Var).start();
                this.m0.animate().alpha(0.0f).setDuration(350L).setInterpolator(c93Var).start();
                this.k0.animate().alpha(0.0f).setDuration(350L).setInterpolator(c93Var).start();
                this.l0.animate().alpha(0.0f).setDuration(350L).setInterpolator(c93Var).start();
                this.d0.animate().alpha(0.0f).setDuration(350L).setInterpolator(c93Var).start();
                this.P0.animate().alpha(0.0f).setDuration(350L).setInterpolator(c93Var).start();
                dqe.W = true;
                this.H0 = true;
                ValueAnimator a = a(false);
                this.O0.d();
                a.addListener(new zoe(this, b));
                a.setDuration(350L);
                a.setInterpolator(c93Var);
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
        this.n.c(R.drawable.calls_decline, -1, -1041108, 1.0f, true, oo6.M0(2131742856, null), false, false);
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
        final int M = an.M(24.0f);
        final int M2 = an.M(62.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: woe
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator3) {
                float floatValue = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                jpe jpeVar = jpe.this;
                jpeVar.i0.setTranslationY(M2 * floatValue);
                int i = (int) (marginEnd - ((r0 + M) * floatValue));
                ViewGroup.MarginLayoutParams marginLayoutParams2 = marginLayoutParams;
                marginLayoutParams2.leftMargin = i;
                marginLayoutParams2.rightMargin = i;
                jpeVar.i0.requestLayout();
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
        animatorSet.addListener(new ag8((Object) this, (Object) runnable, (byte) 24));
        animatorSet.start();
        an.i3(new uoe(this, (byte) 7), 133L);
    }

    public final void j(fse fseVar, VoIPService voIPService) {
        if (!this.q0) {
            fseVar.d(2, false, false);
            fseVar.setOnBtnClickedListener(null);
            fseVar.setEnabled(false);
        } else {
            fseVar.setEnabled(true);
            if (voIPService.isFrontFaceCamera()) {
                fseVar.d(2, !voIPService.isSwitchingCamera(), false);
            } else {
                fseVar.d(2, voIPService.isSwitchingCamera(), false);
            }
            fseVar.setOnBtnClickedListener(new ek8((Object) this, (Object) voIPService, (Object) fseVar, (byte) 19));
        }
    }

    public final void k(fse fseVar, VoIPService voIPService, boolean z) {
        fseVar.d(1, voIPService.isMicMute(), false);
        roe roeVar = this.c0;
        boolean isMicMute = voIPService.isMicMute();
        ValueAnimator valueAnimator = roeVar.j0;
        if (z) {
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(roeVar.O, isMicMute ? 1.0f : 0.0f);
            roeVar.j0 = ofFloat;
            ofFloat.addUpdateListener(roeVar.k0);
            roeVar.j0.setDuration(150L);
            roeVar.j0.start();
        } else {
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            roeVar.O = isMicMute ? 1.0f : 0.0f;
            roeVar.invalidate();
        }
        fseVar.setOnBtnClickedListener(new toe(this, (byte) 4));
    }

    public final void l(final fse fseVar, final VoIPService voIPService) {
        VoipAudioManager voipAudioManager = VoipAudioManager.get();
        final int i = 0;
        if (voIPService.isBluetoothOn()) {
            fseVar.d(4, false, false);
            i = 2;
        } else if (voipAudioManager.isSpeakerphoneOn()) {
            fseVar.d(5, true, false);
        } else {
            fseVar.d(5, false, false);
            i = 1;
        }
        fseVar.setEnabled(true);
        fseVar.setOnBtnClickedListener(new dse() { // from class: xoe
            @Override // dse
            public final void c(ese eseVar) {
                if (VoIPService.getSharedInstance() != null) {
                    jpe jpeVar = jpe.this;
                    an.r(jpeVar.V0);
                    jpeVar.U0 = false;
                    VoIPService.getSharedInstance().toggleSpeakerphoneOrShowRouteSheet(jpeVar.b, false, Integer.valueOf(i));
                    jpeVar.l(fseVar, voIPService);
                }
            }
        });
    }

    public final void m(fse fseVar, VoIPService voIPService, boolean z) {
        if (!((this.q0 || this.p0) ? true : voIPService.isVideoAvailable())) {
            fseVar.d(3, true, false);
            fseVar.setOnClickListener(null);
            fseVar.setEnabled(false);
            return;
        }
        if (!this.q0) {
            fseVar.d(3, true, z);
        } else if (voIPService.isScreencast()) {
            fseVar.d(3, false, z);
        } else {
            fseVar.d(3, false, z);
        }
        fseVar.setOnBtnClickedListener(new toe(this, (byte) 5));
        fseVar.setEnabled(true);
    }

    public final void o(boolean z, boolean z2) {
        boolean z3 = (this.q0 || this.p0) ? false : true;
        e06 e06Var = this.H;
        byte b = 8;
        if (!z) {
            e06Var.animate().setListener(null).cancel();
            this.H.setTranslationY(0.0f);
            this.H.setAlpha(1.0f);
            this.H.setScaleX(1.0f);
            this.H.setScaleY(1.0f);
            this.H.setVisibility(z3 ? 0 : 8);
        } else if (z3) {
            if (e06Var.getTag() == null) {
                this.H.animate().setListener(null).cancel();
                this.H.setVisibility(0);
                if (!this.F0) {
                    e06 e06Var2 = this.H;
                    if (z2) {
                        e06Var2.setAlpha(0.0f);
                        this.H.animate().alpha(1.0f).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(150L).setInterpolator(c93.f).start();
                    } else {
                        e06Var2.setAlpha(0.0f);
                        this.H.setTranslationY(-an.M(135.0f));
                        this.H.animate().alpha(1.0f).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(150L).setInterpolator(c93.f).start();
                    }
                } else if (z2) {
                    this.H.setAlpha(0.0f);
                    this.H.setTranslationY(an.M(48.0f));
                    this.H.setScaleX(0.1f);
                    this.H.setScaleY(0.1f);
                }
            }
        } else if (e06Var.getTag() != null) {
            this.H.animate().setListener(null).cancel();
            this.H.setTranslationY(0.0f);
            this.H.animate().alpha(0.0f).setDuration(150L).scaleX(0.1f).scaleY(0.1f).setInterpolator(c93.f).setListener(new zoe(this, b)).start();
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
        eqe.d();
        y();
    }

    @Override // org.telegram.messenger.voip.VoIPService.StateListener
    public final void onSignalBarsCountChanged(int i) {
        xre xreVar;
        if (i > 0) {
            this.m1 = true;
        }
        if (this.J == null || (xreVar = this.w) == null) {
            return;
        }
        int i2 = xreVar.c0;
        byte b = 2;
        if ((i2 == 2 || i2 == 3) && this.m1) {
            an.i3(new vfe(this, i, b), 400L);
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
        ra3 ra3Var = new ra3(0, null, this.b);
        boolean[] zArr = new boolean[3];
        ra3Var.V = oo6.M0(2131742853, null);
        ra3Var.X = charSequence;
        ra3Var.p0 = oo6.M0(2131747396, null);
        ra3Var.q0 = null;
        ra3Var.show();
        for (int i = 0; i < 3; i++) {
            if (zArr[i] && (textView = (TextView) ra3Var.d(-(i + 1))) != null) {
                hrd.X(textView, fqd.k7, ra3Var.m1);
            }
        }
        ra3Var.setCanceledOnTouchOutside(true);
        ra3Var.setOnDismissListener(new aq8(this, (byte) 16));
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
        roe roeVar = this.c0;
        if (i != 0) {
            boolean z2 = (roeVar.getTag() == null || ((Integer) this.c0.getTag()).intValue() == 0) ? false : z;
            roe roeVar2 = this.c0;
            if (!z) {
                roeVar2.setVisibility(0);
            } else if (roeVar2.getTag() != null && ((Integer) this.c0.getTag()).intValue() == 0) {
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
                animatorSet3.playTogether(ObjectAnimator.ofFloat(this.c0, (Property<roe, Float>) View.ALPHA, 0.0f, 1.0f), ObjectAnimator.ofFloat(this.c0, (Property<roe, Float>) View.SCALE_X, 0.7f, 1.0f), ObjectAnimator.ofFloat(this.c0, (Property<roe, Float>) View.SCALE_Y, 0.7f, 1.0f));
                this.D0 = animatorSet3;
                animatorSet3.setDuration(150L).start();
            }
            if (this.c0.getTag() == null || ((Integer) this.c0.getTag()).intValue() != 2) {
                roe roeVar3 = this.c0;
                if (roeVar3.H < 0.0f) {
                    roeVar3.d(1.0f, 1.0f);
                    this.e0 = true;
                }
            }
            this.c0.c(i == 2, z2);
            this.e0 = i != 2;
        } else if (!z) {
            roeVar.setVisibility(8);
        } else if (roeVar.getTag() != null && ((Integer) this.c0.getTag()).intValue() != 0) {
            AnimatorSet animatorSet4 = this.D0;
            if (animatorSet4 != null) {
                animatorSet4.removeAllListeners();
                this.D0.cancel();
            }
            AnimatorSet animatorSet5 = new AnimatorSet();
            roe roeVar4 = this.c0;
            animatorSet5.playTogether(ObjectAnimator.ofFloat(roeVar4, (Property<roe, Float>) View.ALPHA, roeVar4.getAlpha(), 0.0f));
            if (this.c0.getTag() != null && ((Integer) this.c0.getTag()).intValue() == 2) {
                roe roeVar5 = this.c0;
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(roeVar5, (Property<roe, Float>) View.SCALE_X, roeVar5.getScaleX(), 0.7f);
                roe roeVar6 = this.c0;
                animatorSet5.playTogether(ofFloat, ObjectAnimator.ofFloat(roeVar6, (Property<roe, Float>) View.SCALE_Y, roeVar6.getScaleX(), 0.7f));
            }
            this.D0 = animatorSet5;
            animatorSet5.addListener(new zoe(this, (byte) 7));
            this.D0.setDuration(250L).setInterpolator(c93.f);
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
        zqb zqbVar = this.T0;
        if (z) {
            if (!z2) {
                this.Q0.f(true);
                this.R0.f(true);
                ViewPropertyAnimator translationY = this.I.animate().alpha(1.0f).setDuration(150L).translationY(0.0f);
                c93 c93Var = c93.f;
                translationY.setInterpolator(c93Var).start();
                this.J.animate().alpha(1.0f).setDuration(150L).translationY(0.0f).setInterpolator(c93Var).start();
                this.O.animate().alpha(1.0f).translationY(0.0f).setDuration(150L).setInterpolator(c93Var).start();
                this.L.animate().alpha(1.0f).translationY(0.0f).setDuration(150L).setInterpolator(c93Var).start();
                this.M.animate().alpha(1.0f).translationY(0.0f).setDuration(150L).setInterpolator(c93Var).start();
                this.R.animate().alpha(1.0f).translationY(0.0f).setDuration(150L).setInterpolator(c93Var).start();
                this.m0.animate().alpha(1.0f).translationY(0.0f).setDuration(150L).setInterpolator(c93Var).start();
                this.k0.animate().alpha(1.0f).setDuration(150L).setInterpolator(c93Var).start();
                this.l0.animate().alpha(1.0f).setDuration(150L).setInterpolator(c93Var).start();
                ValueAnimator ofFloat = ValueAnimator.ofFloat(this.B0, 1.0f);
                this.S0 = ofFloat;
                ofFloat.addUpdateListener(zqbVar);
                this.S0.setDuration(150L).setInterpolator(c93Var);
                this.S0.start();
                this.m0.setEnabled(true);
            }
        } else if (z2) {
            ViewPropertyAnimator duration = this.O.animate().alpha(0.0f).translationY(-an.M(10.0f)).setDuration(150L);
            c93 c93Var2 = c93.f;
            duration.setInterpolator(c93Var2).start();
            this.L.animate().alpha(0.0f).translationY(-an.M(10.0f)).setDuration(150L).setInterpolator(c93Var2).start();
            this.M.animate().alpha(0.0f).translationY(-an.M(10.0f)).setDuration(150L).setInterpolator(c93Var2).start();
            this.R.animate().alpha(0.0f).translationY(-an.M(10.0f)).setDuration(150L).setInterpolator(c93Var2).start();
            this.I.animate().alpha(0.0f).setDuration(150L).translationY(-an.M(10.0f)).setInterpolator(c93Var2).start();
            this.J.animate().alpha(0.0f).setDuration(150L).translationY(-an.M(10.0f)).setInterpolator(c93Var2).start();
            this.m0.animate().alpha(0.0f).translationY(an.M(10.0f)).setDuration(150L).setInterpolator(c93Var2).start();
            this.k0.animate().alpha(0.0f).setDuration(150L).setInterpolator(c93Var2).start();
            this.l0.animate().alpha(0.0f).setDuration(150L).setInterpolator(c93Var2).start();
            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(this.B0, 0.0f);
            this.S0 = ofFloat2;
            ofFloat2.addUpdateListener(zqbVar);
            this.S0.setDuration(150L).setInterpolator(c93Var2);
            this.S0.start();
            an.r(this.V0);
            this.U0 = false;
            this.m0.setEnabled(false);
            this.R0.f(true);
            i = q28.f2;
            this.A0 = z;
            cpe cpeVar = this.x0;
            if (z) {
                cpeVar.setSystemUiVisibility(cpeVar.getSystemUiVisibility() | 4);
            } else {
                cpeVar.setSystemUiVisibility(cpeVar.getSystemUiVisibility() & (-5));
            }
            this.P0.animate().translationY((-an.M(16.0f)) - (this.A0 ? an.M(80.0f) : 0)).setDuration(150L).setStartDelay(i).setInterpolator(c93.f).start();
        }
        i = 0;
        this.A0 = z;
        cpe cpeVar2 = this.x0;
        if (z) {
        }
        this.P0.animate().translationY((-an.M(16.0f)) - (this.A0 ? an.M(80.0f) : 0)).setDuration(150L).setStartDelay(i).setInterpolator(c93.f).start();
    }

    public final void s() {
        if (VoIPService.getSharedInstance() != null) {
            uoe uoeVar = this.V0;
            an.r(uoeVar);
            this.U0 = false;
            if (this.C0 && this.A0) {
                an.i3(uoeVar, 3000L);
                this.U0 = true;
            }
        }
    }

    public final void t() {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            if (this.z0.isTouchExplorationEnabled()) {
                this.s.announceForAccessibility(!this.q0 ? oo6.M0(2131754727, null) : oo6.M0(2131754728, null));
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
                dpe dpeVar = new dpe(this, this.s.getContext(), r0[0], r0[1]);
                this.r0 = dpeVar;
                WindowInsets windowInsets = this.u0;
                if (windowInsets != null) {
                    dpeVar.setBottomPadding(windowInsets.getSystemWindowInsetBottom());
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
                c93 c93Var = c93.f;
                transitionSet.addTransition(duration.setInterpolator(c93Var)).addTransition(new ChangeBounds().setDuration(250L).setInterpolator(c93Var));
                transitionSet.excludeChildren(lre.class, true);
                transitionSet.excludeChildren(fse.class, true);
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
                TL_phone.PhoneCall phoneCall = sharedInstance.privateCall;
                if (phoneCall != null && phoneCall.video && i == 15) {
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
                this.n.c(R.drawable.calls_decline, -1, -1041108, 1.0f, true, oo6.M0(2131742856, null), false, z);
                this.n.setOnClickListener(new voe(this, null == true ? 1 : 0));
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
    /* JADX WARN: Type inference failed for: r0v17, types: [vg0] */
    /* JADX WARN: Type inference failed for: r0v18, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r0v19 */
    /* JADX WARN: Type inference failed for: r0v20, types: [pn] */
    /* JADX WARN: Type inference failed for: r0v35 */
    /* JADX WARN: Type inference failed for: r2v19, types: [vg0] */
    /* JADX WARN: Type inference failed for: r2v20, types: [vg0] */
    /* JADX WARN: Type inference failed for: r2v3, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r2v5, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r2v6, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r2v7, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r2v8, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r2v9, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r3v12, types: [int] */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v25 */
    /* JADX WARN: Type inference failed for: r6v0, types: [vg0[]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void v(boolean z) {
        VoIPService sharedInstance;
        byte[] bArr;
        ?? r6;
        Drawable[] drawableArr;
        boolean z2;
        gn gnVar;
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
            lk4.g(e, false);
            bArr = null;
        }
        if (bArr != null) {
            String[] emojifyForCall = EncryptionKeyEmojifier.emojifyForCall(Utilities.o(bArr.length, bArr));
            int i2 = 0;
            while (true) {
                r6 = this.Z;
                drawableArr = this.a0;
                if (i2 >= 4) {
                    break;
                }
                o24.k(emojifyForCall[i2]);
                k24 g = o24.g(emojifyForCall[i2]);
                if (g != null) {
                    g.setBounds(z3 ? 1 : 0, z3 ? 1 : 0, an.M(40.0f), an.M(40.0f));
                    g.b();
                    int[] iArr = new int[1];
                    TextPaint textPaint = new TextPaint(1);
                    textPaint.setTextSize(an.M(28.0f));
                    CharSequence m = o24.m(emojifyForCall[i2], textPaint.getFontMetricsInt(), z3, iArr, z3 ? 1 : 0);
                    boolean z4 = m instanceof Spannable;
                    int i3 = this.a;
                    if (z4) {
                        Spannable spannable = (Spannable) m;
                        l24[] l24VarArr = (l24[]) spannable.getSpans(z3 ? 1 : 0, spannable.length(), l24.class);
                        ao[] aoVarArr = (ao[]) spannable.getSpans(z3 ? 1 : 0, spannable.length(), ao.class);
                        if (l24VarArr != null) {
                            if ((iArr[z3 ? 1 : 0] - l24VarArr.length) - (aoVarArr == null ? z3 ? 1 : 0 : aoVarArr.length) <= 0) {
                                int length = l24VarArr.length;
                                int i4 = z3 ? 1 : 0;
                                ?? r3 = z3;
                                while (i4 < length) {
                                    l24 l24Var = l24VarArr[i4];
                                    TLRPC.TL_inputStickerSetShortName tL_inputStickerSetShortName = new TLRPC.TL_inputStickerSetShortName();
                                    tL_inputStickerSetShortName.short_name = "StaticEmoji";
                                    TLRPC.TL_messages_stickerSet n0 = c57.e0(i3).n0(tL_inputStickerSetShortName, Integer.valueOf((int) r3), false, true, new sw9(this, (byte) 28));
                                    if (n0 != null) {
                                        String replace = l24Var.d.replace("️", "");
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
                                            if (TextUtils.equals(hh7.W(document, null, null).replace("️", ""), replace)) {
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
                            if ((drawable instanceof pn) && ((pn) drawable).h() == document.id) {
                                r0 = (pn) drawableArr[i2];
                            } else {
                                pn pnVar = new pn(21, i3, document);
                                drawableArr[i2] = pnVar;
                                r0 = pnVar;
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
                if (drawable2 instanceof k24) {
                    z2 = ((k24) drawable2).a();
                } else {
                    if ((drawable2 instanceof pn) && (gnVar = ((pn) drawable2).k) != null) {
                        Drawable drawable3 = gnVar.e0;
                        if (!(drawable3 instanceof k24) || ((k24) drawable3).a()) {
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
                            g09.u(r6[i8].animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f), c93.k, 250L);
                        }
                    }
                }
                this.R0.postDelayed(new uoe(this, (byte) 9), 1000L);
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
        w61 w61Var = this.O;
        if (i2 != i) {
            an.Q3(w61Var, i);
        } else {
            w61Var.setImageResource(i);
        }
        this.N = i;
    }

    public final void x() {
        this.n0.setColor(fr2.p(-16777216, (int) (this.B0 * 102.0f * this.I0)));
        this.o0.setColor(fr2.p(-16777216, (int) (127.5f * this.I0)));
        epe epeVar = this.s;
        if (epeVar != null) {
            epeVar.invalidate();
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
    /* JADX WARN: Removed duplicated region for block: B:244:0x0b80  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x0aae  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x0ad2  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x0af1  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x0ac6  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x0a80  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x0bd5  */
    /* JADX WARN: Removed duplicated region for block: B:282:0x0bf3  */
    /* JADX WARN: Removed duplicated region for block: B:290:0x0cba  */
    /* JADX WARN: Removed duplicated region for block: B:305:0x0d31  */
    /* JADX WARN: Removed duplicated region for block: B:310:0x0d4c A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:315:0x0d57  */
    /* JADX WARN: Removed duplicated region for block: B:318:0x0d5e  */
    /* JADX WARN: Removed duplicated region for block: B:323:0x0d8b  */
    /* JADX WARN: Removed duplicated region for block: B:326:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:327:0x0d70  */
    /* JADX WARN: Removed duplicated region for block: B:333:0x0c6a  */
    /* JADX WARN: Removed duplicated region for block: B:337:0x0be8  */
    /* JADX WARN: Removed duplicated region for block: B:345:0x09df  */
    /* JADX WARN: Removed duplicated region for block: B:358:0x08c8  */
    /* JADX WARN: Removed duplicated region for block: B:381:0x07be  */
    /* JADX WARN: Removed duplicated region for block: B:383:0x0748  */
    /* JADX WARN: Removed duplicated region for block: B:394:0x072f  */
    /* JADX WARN: Removed duplicated region for block: B:403:? A[RETURN, SYNTHETIC] */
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
        roe roeVar;
        roe roeVar2;
        boolean z7;
        boolean z8;
        boolean z9;
        ire ireVar;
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
        c93 c93Var;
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
        if (this.J0 || this.H0) {
            return;
        }
        boolean z14 = true;
        boolean z15 = this.t0 != -1;
        VoIPServiceState sharedState = VoIPService.getSharedState();
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        int i5 = this.s0;
        TLRPC.User user = this.d;
        int i6 = 2;
        if (i5 == 1 || i5 == 2) {
            this.J.b(oo6.M0(2131742864, null), true, z15);
        } else {
            if (i5 != 3) {
                if (i5 == 4) {
                    this.J.b(oo6.M0(2131742853, null), false, z15);
                    VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                    String lastError = sharedInstance2 != null ? sharedInstance2.getLastError() : Instance.ERROR_UNKNOWN;
                    if (TextUtils.equals(lastError, Instance.ERROR_UNKNOWN)) {
                        an.i3(new uoe(this, (byte) 2), 1000L);
                    } else if (TextUtils.equals(lastError, Instance.ERROR_INCOMPATIBLE)) {
                        p(an.X2(oo6.a0("VoipPeerIncompatible", null, 2131742708, a03.m(0, user.first_name, user.last_name))));
                    } else if (TextUtils.equals(lastError, Instance.ERROR_PEER_OUTDATED)) {
                        if (this.X0) {
                            String a0 = oo6.a0("VoipPeerVideoOutdated", null, 2131742706, nee.k(user, true));
                            boolean[] zArr = new boolean[1];
                            ra3 ra3Var = new ra3(0, null, this.b);
                            boolean[] zArr2 = new boolean[3];
                            ra3Var.V = oo6.M0(2131742853, null);
                            ra3Var.X = an.X2(a0);
                            String M0 = oo6.M0(2131752532, null);
                            toe toeVar = new toe(this, (byte) 1);
                            ra3Var.r0 = M0;
                            ra3Var.s0 = toeVar;
                            String M02 = oo6.M0(2131742705, null);
                            m5a m5aVar = new m5a((Object) this, (Object) zArr, (byte) 29);
                            ra3Var.p0 = M02;
                            ra3Var.q0 = m5aVar;
                            ra3Var.show();
                            for (int i7 = 0; i7 < 3; i7++) {
                                if (zArr2[i7] && (textView = (TextView) ra3Var.d(-(i7 + 1))) != null) {
                                    hrd.X(textView, fqd.k7, ra3Var.m1);
                                }
                            }
                            ra3Var.setCanceledOnTouchOutside(true);
                            ra3Var.setOnDismissListener(new bh(this, zArr, (byte) 17));
                        } else {
                            p(an.X2(oo6.a0("VoipPeerOutdated", null, 2131742707, nee.k(user, true))));
                        }
                    } else if (TextUtils.equals(lastError, Instance.ERROR_PRIVACY)) {
                        p(an.X2(oo6.a0(null, null, 2131752549, a03.m(0, user.first_name, user.last_name))));
                        dl.i0(this.b, this.a, user.id);
                    } else if (TextUtils.equals(lastError, Instance.ERROR_AUDIO_IO)) {
                        p("Error initializing audio hardware");
                    } else if (TextUtils.equals(lastError, Instance.ERROR_LOCALIZED)) {
                        this.x0.b();
                    } else if (TextUtils.equals(lastError, Instance.ERROR_CONNECTION_SERVICE)) {
                        p(oo6.M0(2131742855, null));
                    } else {
                        an.i3(new uoe(this, (byte) 1), 1000L);
                    }
                } else if (i5 != 5) {
                    switch (i5) {
                        case 11:
                            boolean z16 = sharedInstance != null && sharedInstance.hasRate();
                            this.h0.c();
                            if (!z16 || this.J0) {
                                an.i3(new uoe(this, (byte) 0), 200L);
                                break;
                            } else {
                                if (this.A0) {
                                    int[] iArr = new int[2];
                                    int i8 = an.q.x;
                                    this.n.getLocationOnScreen(iArr);
                                    int measuredWidth = ((i8 - iArr[0]) - ((this.n.getMeasuredWidth() - an.M(52.0f)) / 2)) - an.M(52.0f);
                                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.Y.getLayoutParams();
                                    marginLayoutParams.rightMargin = measuredWidth;
                                    marginLayoutParams.leftMargin = measuredWidth;
                                    this.Y.setTranslationY(iArr[1]);
                                    this.Y.setAlpha(1.0f);
                                    this.Y.setLayoutParams(marginLayoutParams);
                                    this.m0.animate().alpha(0.0f).setDuration(80L).start();
                                    an.i3(new hfe((Object) this, (Object) sharedInstance, (byte) 24), 2L);
                                    b = 0;
                                } else {
                                    this.m0.setVisibility(8);
                                    FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.Y.getLayoutParams();
                                    layoutParams.rightMargin = an.M(18.0f);
                                    layoutParams.leftMargin = an.M(18.0f);
                                    int M2 = an.M(36.0f);
                                    layoutParams.bottomMargin = M2;
                                    WindowInsets windowInsets = this.u0;
                                    if (windowInsets != null) {
                                        layoutParams.bottomMargin = windowInsets.getSystemWindowInsetBottom() + M2;
                                    }
                                    layoutParams.gravity = 80;
                                    this.Y.setLayoutParams(layoutParams);
                                    this.Y.animate().alpha(1.0f).setDuration(250L).start();
                                    b = 0;
                                    this.Y.a(new soe(this, sharedInstance, b), false);
                                }
                                this.U.setVisibility(b);
                                dr0 dr0Var = this.U;
                                toe toeVar2 = new toe(this, b);
                                gj9[] gj9VarArr = (gj9[]) dr0Var.d;
                                dr0Var.e = toeVar2;
                                qfa qfaVar = (qfa) dr0Var.c;
                                qfaVar.setVisibility(b);
                                ((FrameLayout) dr0Var.b).setVisibility(b);
                                AnimatorSet animatorSet = new AnimatorSet();
                                Property property = View.ALPHA;
                                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(qfaVar, (Property<qfa, Float>) property, 0.0f, 1.0f);
                                Property property2 = View.SCALE_X;
                                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(qfaVar, (Property<qfa, Float>) property2, 0.7f, 1.0f);
                                Property property3 = View.SCALE_Y;
                                ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(qfaVar, (Property<qfa, Float>) property3, 0.7f, 1.0f);
                                float f4 = 0.0f;
                                Property property4 = View.TRANSLATION_Y;
                                animatorSet.playTogether(ofFloat, ofFloat2, ofFloat3, ObjectAnimator.ofFloat(qfaVar, (Property<qfa, Float>) property4, an.M(24.0f), 0.0f));
                                animatorSet.setInterpolator(c93.f);
                                animatorSet.setDuration(250L);
                                int i9 = 0;
                                while (i9 < gj9VarArr.length) {
                                    AnimatorSet animatorSet2 = new AnimatorSet();
                                    gj9VarArr[i9].setAlpha(f4);
                                    float[] fArr = new float[i6];
                                    // fill-array-data instruction
                                    fArr[0] = 0.0f;
                                    fArr[1] = 1.0f;
                                    ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(gj9VarArr[i9], (Property<gj9, Float>) property, fArr);
                                    float[] fArr2 = new float[i6];
                                    // fill-array-data instruction
                                    fArr2[0] = 0.3f;
                                    fArr2[1] = 1.0f;
                                    ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(gj9VarArr[i9], (Property<gj9, Float>) property2, fArr2);
                                    AnimatorSet animatorSet3 = animatorSet;
                                    float[] fArr3 = new float[i6];
                                    // fill-array-data instruction
                                    fArr3[0] = 0.3f;
                                    fArr3[1] = 1.0f;
                                    ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat(gj9VarArr[i9], (Property<gj9, Float>) property3, fArr3);
                                    gj9 gj9Var = gj9VarArr[i9];
                                    Property property5 = property3;
                                    float[] fArr4 = new float[i6];
                                    fArr4[0] = an.M(30.0f);
                                    fArr4[1] = 0.0f;
                                    ObjectAnimator ofFloat7 = ObjectAnimator.ofFloat(gj9Var, (Property<gj9, Float>) property4, fArr4);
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
                                    c93 c93Var2 = c93.f;
                                    duration.setInterpolator(c93Var2).setListener(new op4(this.S)).start();
                                    this.R.animate().scaleX(1.0f).scaleY(1.0f).translationY(0.0f).setInterpolator(c93Var2).setDuration(250L).start();
                                    this.V.animate().alpha(0.0f).scaleY(0.7f).scaleX(0.7f).translationY(-an.M(120.0f)).setListener(new op4(this.S)).setDuration(250L).setInterpolator(c93Var2).start();
                                }
                                for (vg0 vg0Var : this.Z) {
                                    vg0Var.animate().alpha(0.0f).scaleX(0.0f).scaleY(0.0f).setInterpolator(c93.f).setDuration(250L).start();
                                }
                                this.I.animate().alpha(0.0f).setDuration(70L).setListener(new zoe(this, (byte) 5)).start();
                                ViewPropertyAnimator alpha = this.O.animate().alpha(0.0f);
                                c93 c93Var3 = c93.f;
                                g09.u(alpha, c93Var3, 250L);
                                this.O.setVisibility(8);
                                this.J.d(false, true);
                                this.J.c(false);
                                jre jreVar = this.J.d;
                                jreVar.n = true;
                                jreVar.invalidate();
                                e06 e06Var = this.H;
                                e06Var.setShowWaves(false);
                                AnimatorSet animatorSet4 = e06Var.c;
                                if (animatorSet4 != null) {
                                    animatorSet4.cancel();
                                }
                                AnimatorSet animatorSet5 = new AnimatorSet();
                                e06Var.c = animatorSet5;
                                Property property6 = View.ALPHA;
                                float[] fArr5 = new float[i11];
                                fArr5[0] = e06Var.getAlpha();
                                fArr5[1] = 1.0f;
                                ObjectAnimator ofFloat8 = ObjectAnimator.ofFloat(e06Var, (Property<e06, Float>) property6, fArr5);
                                Property property7 = View.TRANSLATION_Y;
                                float[] fArr6 = new float[i11];
                                fArr6[0] = e06Var.getTranslationY();
                                fArr6[1] = -an.M(24.0f);
                                ObjectAnimator ofFloat9 = ObjectAnimator.ofFloat(e06Var, (Property<e06, Float>) property7, fArr6);
                                Property property8 = View.SCALE_X;
                                float[] fArr7 = new float[3];
                                fArr7[0] = e06Var.getScaleX();
                                fArr7[1] = 0.9f;
                                fArr7[i11] = 1.0f;
                                ObjectAnimator ofFloat10 = ObjectAnimator.ofFloat(e06Var, (Property<e06, Float>) property8, fArr7);
                                Property property9 = View.SCALE_Y;
                                float[] fArr8 = new float[3];
                                fArr8[0] = e06Var.getScaleY();
                                fArr8[1] = 0.9f;
                                fArr8[i11] = 1.0f;
                                ObjectAnimator ofFloat11 = ObjectAnimator.ofFloat(e06Var, (Property<e06, Float>) property9, fArr8);
                                Animator[] animatorArr2 = new Animator[4];
                                animatorArr2[0] = ofFloat8;
                                animatorArr2[1] = ofFloat9;
                                animatorArr2[i11] = ofFloat10;
                                animatorArr2[3] = ofFloat11;
                                animatorSet5.playTogether(animatorArr2);
                                e06Var.c.setInterpolator(c93Var3);
                                e06Var.c.setDuration(300L);
                                e06Var.c.setStartDelay(250L);
                                e06Var.c.start();
                                u(true);
                                this.n.setVisibility(4);
                                this.d0.setAlpha(0.0f);
                                this.d0.setVisibility(8);
                                this.c0.setAlpha(0.0f);
                                this.c0.setVisibility(8);
                                dpe dpeVar = this.r0;
                                if (dpeVar != null) {
                                    dpeVar.a(false, false);
                                }
                                this.P0.animate().alpha(0.0f).setDuration(250L).start();
                                break;
                            }
                            break;
                        case 12:
                            if (this.t0 != 12) {
                                this.J.b(oo6.M0(2131742854, null), true, z15);
                                break;
                            }
                            break;
                        case 13:
                            this.J.b(oo6.M0(2131742663, null), true, z15);
                            break;
                        case 14:
                            this.J.b(oo6.M0(2131742691, null), true, z15);
                            break;
                        case 15:
                            this.i0.setRetryMod(false);
                            if (sharedState != null) {
                                if (sharedState.isConference()) {
                                    this.J.b(oo6.M0(2131742743, null), false, z15);
                                    this.i0.setTranslationY(0.0f);
                                } else if (sharedState.isCallingVideo()) {
                                    this.J.b(oo6.M0(2131742742, null), false, z15);
                                    this.i0.setTranslationY(-an.M(60.0f));
                                }
                                z = false;
                                z2 = false;
                                break;
                            }
                            this.J.b(oo6.M0(2131742745, null), false, z15);
                            this.i0.setTranslationY(0.0f);
                            z = false;
                            z2 = false;
                        case 16:
                            if (this.t0 != 16) {
                                this.J.b(oo6.M0(2131742690, null), true, z15);
                                break;
                            }
                            break;
                        case 17:
                            this.J.b(oo6.M0(2131742937, null), false, z15);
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
                    boolean z17 = this.p0 || this.q0;
                    if (sharedInstance != null) {
                        this.p0 = sharedInstance.getRemoteVideoState() == 2;
                        if (sharedInstance.getVideoState(false) != 2) {
                            z12 = true;
                            if (sharedInstance.getVideoState(false) != 1) {
                                z13 = false;
                                this.q0 = z13;
                                if (z13 && !this.X0) {
                                    this.X0 = z12;
                                }
                            }
                        } else {
                            z12 = true;
                        }
                        z13 = z12;
                        this.q0 = z13;
                        if (z13) {
                            this.X0 = z12;
                        }
                    }
                    if (z15) {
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
                        ire ireVar2 = this.g0;
                        if (z15) {
                            ireVar2.animate().alpha(f3).setDuration(250L).start();
                        } else {
                            ireVar2.animate().cancel();
                            this.g0.setAlpha(f3);
                        }
                        if (!this.g0.d.c.S && !this.L0) {
                            i = 0;
                            this.p0 = false;
                            if (!this.q0 || this.p0) {
                                this.w.setVisibility(4);
                            } else {
                                this.w.setVisibility(i);
                                ire ireVar3 = this.g0;
                                if (z15) {
                                    ireVar3.animate().alpha(0.0f).setDuration(250L).start();
                                } else {
                                    ireVar3.animate().cancel();
                                    this.g0.setAlpha(0.0f);
                                }
                            }
                            z3 = this.q0;
                            if (z3 || !this.p0) {
                                this.K0 = false;
                            }
                            z4 = (z3 || !this.K0 || an.J1(this.b)) ? false : true;
                            o(z15, z17);
                            M = this.H.getTag() != null ? 0 : an.M(135.0f) + an.M(12.0f);
                            if (z15) {
                                this.i0.setVisibility(z14 ? 0 : 8);
                            } else {
                                if (z14 && this.i0.getTag() == null) {
                                    this.i0.animate().setListener(null).cancel();
                                    if (this.i0.getVisibility() == 8) {
                                        this.i0.setVisibility(0);
                                        this.i0.setAlpha(0.0f);
                                    }
                                    this.i0.animate().alpha(1.0f);
                                }
                                if (!z14 && this.i0.getTag() != null) {
                                    this.i0.animate().setListener(null).cancel();
                                    this.i0.animate().setListener(new zoe(this, (byte) 9)).alpha(0.0f);
                                }
                            }
                            this.i0.setEnabled(z14);
                            this.i0.setTag(!z14 ? 1 : null);
                            this.x0.setLockOnScreen(this.M0);
                            z5 = this.s0 != 3 && (this.q0 || this.p0);
                            this.C0 = z5;
                            if (!z5 && !this.A0) {
                                r(true);
                            }
                            if (this.A0 && this.C0 && !this.U0 && sharedInstance != null) {
                                an.i3(this.V0, 3000L);
                                this.U0 = true;
                            }
                            int i12 = this.s0;
                            boolean z18 = i12 == 11 && this.A0;
                            boolean z19 = (!z14 || i12 == 16 || i12 == 11 || i12 == 12 || i12 == 14 || i12 == 6 || !this.A0 || sharedInstance == null || (phoneCall2 = sharedInstance.privateCall) == null || !phoneCall2.conference_supported) ? false : true;
                            ImageView imageView = this.L;
                            if (z15) {
                                imageView.setVisibility(z18 ? 0 : 8);
                                this.L.setAlpha(z18 ? 1.0f : 0.0f);
                                this.M.setVisibility(z19 ? 0 : 8);
                                this.M.setAlpha(z19 ? 1.0f : 0.0f);
                                this.P0.setTranslationY((-an.M(16.0f)) - (this.A0 ? an.M(80.0f) : 0));
                            } else {
                                if (z18) {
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
                                if (z19) {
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
                                this.P0.animate().translationY((-an.M(16.0f)) - (this.A0 ? an.M(80.0f) : 0)).setDuration(150L).setInterpolator(c93.f).start();
                            }
                            i2 = this.s0;
                            if (i2 != 10 && i2 != 11) {
                                u(z15);
                            }
                            if (z2) {
                                this.J.e(z15);
                            }
                            this.J.d(z, z15);
                            if (this.H.getVisibility() == 0 && this.F0) {
                                M += an.M(24.0f);
                                layout = this.X.getLayout();
                                if (layout != null && (lineCount = layout.getLineCount()) > 2) {
                                    M = wr1.i(lineCount, 2, an.M(20.0f), M);
                                }
                            }
                            if (this.s0 == 11 && !this.q0 && !this.p0) {
                                M -= an.M(24.0f);
                            }
                            if (!this.q0 || this.p0) {
                                M -= an.M(60.0f);
                            }
                            if (z15) {
                                z6 = z17;
                                this.b0.setTranslationY(M);
                            } else {
                                if (this.F0 && (this.q0 || this.p0)) {
                                    ViewPropertyAnimator duration2 = this.b0.animate().setStartDelay(0L).alpha(0.0f).setDuration(150L);
                                    c93 c93Var4 = c93.f;
                                    duration2.setInterpolator(c93Var4).start();
                                    c93Var = c93Var4;
                                    z6 = z17;
                                } else {
                                    z6 = z17;
                                    ViewPropertyAnimator duration3 = this.b0.animate().setStartDelay(250L).alpha(1.0f).setDuration(150L);
                                    c93Var = c93.f;
                                    duration3.setInterpolator(c93Var).start();
                                }
                                if (M != this.y0) {
                                    this.b0.animate().setStartDelay(this.s0 == 11 ? 250L : 0L).translationY(M).setDuration(200L).setInterpolator(c93Var).start();
                                }
                            }
                            this.y0 = M;
                            boolean z20 = sharedInstance == null && sharedInstance.isScreencast();
                            int i13 = this.s0;
                            this.G0 = i13 == 11 && i13 != 17 && ((this.q0 && !z20) || this.p0);
                            if (sharedInstance != null) {
                                if (this.q0) {
                                    sharedInstance.sharedUIParams.tapToVideoTooltipWasShowed = true;
                                }
                                this.h0.setIsScreencast(sharedInstance.isScreencast());
                                this.h0.d.setMirror(sharedInstance.isFrontFaceCamera());
                                VideoSink videoSink2 = (!this.q0 || sharedInstance.isScreencast()) ? null : this.h0.d;
                                if (!this.o1 || (ireVar = this.n1) == null) {
                                    if (z4) {
                                        videoSink = this.f0;
                                        sharedInstance.setSinks(videoSink2, videoSink);
                                        if (z15) {
                                            zpe zpeVar = this.P0;
                                            zpeVar.f = false;
                                            if (!zpeVar.e && zpeVar.getParent() != null) {
                                                TransitionManager.beginDelayedTransition(zpeVar, zpeVar.d);
                                            }
                                        }
                                        isMicMute = sharedInstance.isMicMute();
                                        zpe zpeVar2 = this.P0;
                                        if (isMicMute) {
                                            zpeVar2.c("self-muted");
                                        } else {
                                            zpeVar2.a(R.drawable.calls_mute_mini, oo6.M0(2131742731, null), "self-muted");
                                        }
                                        if ((!this.q0 || this.p0) && (((i3 = this.s0) == 3 || i3 == 5) && sharedInstance.getCallDuration() > 500)) {
                                            remoteAudioState = sharedInstance.getRemoteAudioState();
                                            zpe zpeVar3 = this.P0;
                                            if (remoteAudioState != 0) {
                                                i4 = 1;
                                                zpeVar3.a(R.drawable.calls_mute_mini, oo6.a0("VoipUserMicrophoneIsOff", null, 2131742672, zpeVar3.b(nee.k(user, true))), "muted");
                                            } else {
                                                i4 = 1;
                                                zpeVar3.c("muted");
                                            }
                                            remoteVideoState = sharedInstance.getRemoteVideoState();
                                            zpe zpeVar4 = this.P0;
                                            if (remoteVideoState != 0) {
                                                Object[] objArr = new Object[i4];
                                                objArr[0] = zpeVar4.b(nee.k(user, i4));
                                                zpeVar4.a(R.drawable.calls_camera_mini, oo6.a0("VoipUserCameraIsOff", null, 2131742673, objArr), MediaStreamTrack.VIDEO_TRACK_KIND);
                                            } else {
                                                zpeVar4.c(MediaStreamTrack.VIDEO_TRACK_KIND);
                                            }
                                        } else {
                                            int remoteAudioState2 = sharedInstance.getRemoteAudioState();
                                            zpe zpeVar5 = this.P0;
                                            if (remoteAudioState2 == 0) {
                                                zpeVar5.a(R.drawable.calls_mute_mini, oo6.a0("VoipUserMicrophoneIsOff", null, 2131742672, zpeVar5.b(nee.k(user, true))), "muted");
                                            } else {
                                                zpeVar5.c("muted");
                                            }
                                            this.P0.c(MediaStreamTrack.VIDEO_TRACK_KIND);
                                        }
                                        if (this.P0.getChildCount() == 0 && this.p0 && (phoneCall = sharedInstance.privateCall) != null && !phoneCall.video) {
                                            sharedUIParams = sharedInstance.sharedUIParams;
                                            if (!sharedUIParams.tapToVideoTooltipWasShowed) {
                                                sharedUIParams.tapToVideoTooltipWasShowed = true;
                                                this.Q0.setTranslationY(-((this.s.getMeasuredHeight() - this.m0.getY()) + an.M(6.0f)));
                                                this.Q0.q(0.0f, this.f.getX() + this.m0.getX() + an.M(14.0f));
                                                this.Q0.y();
                                                z10 = true;
                                                if (z15) {
                                                    zpe zpeVar6 = this.P0;
                                                    if (zpeVar6.f) {
                                                        zpeVar6.e = z10;
                                                        z11 = false;
                                                        an.i3(new xpe(zpeVar6, null == true ? 1 : 0), 700L);
                                                    } else {
                                                        z11 = false;
                                                    }
                                                    zpeVar6.f = z11;
                                                }
                                            }
                                        }
                                        if (this.P0.getChildCount() != 0) {
                                            z10 = true;
                                            this.Q0.f(true);
                                            if (z15) {
                                            }
                                        }
                                        z10 = true;
                                        if (z15) {
                                        }
                                    } else {
                                        ireVar = this.g0;
                                    }
                                }
                                videoSink = ireVar.d;
                                sharedInstance.setSinks(videoSink2, videoSink);
                                if (z15) {
                                }
                                isMicMute = sharedInstance.isMicMute();
                                zpe zpeVar22 = this.P0;
                                if (isMicMute) {
                                }
                                if (this.q0) {
                                }
                                remoteAudioState = sharedInstance.getRemoteAudioState();
                                zpe zpeVar32 = this.P0;
                                if (remoteAudioState != 0) {
                                }
                                remoteVideoState = sharedInstance.getRemoteVideoState();
                                zpe zpeVar42 = this.P0;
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
                                if (z15) {
                                }
                            }
                            childsHight = this.P0.getChildsHight();
                            roeVar = this.d0;
                            if (roeVar.getParent() == null && z15) {
                                roeVar.a0 = childsHight;
                            } else {
                                roeVar.a0 = childsHight;
                            }
                            roeVar2 = this.c0;
                            if (roeVar2.getParent() == null && z15) {
                                roeVar2.a0 = childsHight;
                            } else {
                                roeVar2.a0 = childsHight;
                            }
                            this.c0.setUiVisible(this.A0);
                            this.d0.setUiVisible(this.A0);
                            if (this.q0) {
                                z7 = true;
                                q(0, z15);
                            } else if (!this.p0 || this.K0) {
                                z7 = true;
                                q(1, z15);
                            } else {
                                q(2, z15);
                                z7 = true;
                            }
                            roe roeVar3 = this.d0;
                            if (z4) {
                                if (roeVar3.getTag() != null) {
                                    this.d0.setIsActive(false);
                                    this.d0.animate().alpha(0.0f).scaleX(0.5f).scaleY(0.5f).setListener(new zoe(this, (byte) 6)).setDuration(150L).setInterpolator(c93.f).start();
                                    this.d0.setTag(null);
                                }
                            } else if (roeVar3.getTag() == null) {
                                this.d0.setIsActive(z7);
                                if (this.d0.getVisibility() != 0) {
                                    this.d0.setVisibility(0);
                                    this.d0.setAlpha(0.0f);
                                    this.d0.setScaleX(0.5f);
                                    this.d0.setScaleY(0.5f);
                                }
                                this.d0.animate().setListener(null).cancel();
                                roe roeVar4 = this.d0;
                                roeVar4.g0 = true;
                                roeVar4.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).setInterpolator(c93.f).setStartDelay(150L).withEndAction(new uoe(this, (byte) 3)).start();
                                this.d0.setTag(1);
                            }
                            this.c0.a();
                            this.d0.a();
                            w();
                            if (this.s0 == 3) {
                                ure ureVar = this.x;
                                if (ureVar.O && !ureVar.H) {
                                    ureVar.H = true;
                                    int M3 = an.M(12.0f);
                                    ureVar.J = M3;
                                    ValueAnimator ofInt = ValueAnimator.ofInt(0, M3);
                                    ureVar.c = ofInt;
                                    ofInt.addUpdateListener(new tre(ureVar, (byte) 0));
                                    ureVar.c.setInterpolator(c93.g);
                                    ureVar.c.setDuration(200L);
                                    ureVar.c.start();
                                }
                                this.H.a();
                                int i14 = this.w.c0;
                                if (i14 != 2 && i14 != 3) {
                                    int[] iArr2 = new int[2];
                                    this.H.getLocationOnScreen(iArr2);
                                    z8 = true;
                                    this.w.b(an.M(106.0f) + iArr2[0], an.M(106.0f) + iArr2[1], this.t0 != -1);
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
                                    uoe uoeVar = this.W0;
                                    an.r(uoeVar);
                                    if (this.s0 == 3) {
                                        an.i3(uoeVar, 10000L);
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
                            uoe uoeVar2 = this.W0;
                            an.r(uoeVar2);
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
                    o(z15, z17);
                    if (this.H.getTag() != null) {
                    }
                    if (z15) {
                    }
                    this.i0.setEnabled(z14);
                    this.i0.setTag(!z14 ? 1 : null);
                    this.x0.setLockOnScreen(this.M0);
                    if (this.s0 != 3) {
                    }
                    this.C0 = z5;
                    if (!z5) {
                        r(true);
                    }
                    if (this.A0) {
                        an.i3(this.V0, 3000L);
                        this.U0 = true;
                    }
                    int i122 = this.s0;
                    if (i122 == 11) {
                    }
                    if (!z14) {
                    }
                    ImageView imageView3 = this.L;
                    if (z15) {
                    }
                    i2 = this.s0;
                    if (i2 != 10) {
                        u(z15);
                    }
                    if (z2) {
                    }
                    this.J.d(z, z15);
                    if (this.H.getVisibility() == 0) {
                        M += an.M(24.0f);
                        layout = this.X.getLayout();
                        if (layout != null) {
                            M = wr1.i(lineCount, 2, an.M(20.0f), M);
                        }
                    }
                    if (this.s0 == 11) {
                        M -= an.M(24.0f);
                    }
                    if (!this.q0) {
                    }
                    M -= an.M(60.0f);
                    if (z15) {
                    }
                    this.y0 = M;
                    if (sharedInstance == null) {
                    }
                    int i132 = this.s0;
                    this.G0 = i132 == 11 && i132 != 17 && ((this.q0 && !z20) || this.p0);
                    if (sharedInstance != null) {
                    }
                    childsHight = this.P0.getChildsHight();
                    roeVar = this.d0;
                    if (roeVar.getParent() == null) {
                    }
                    roeVar.a0 = childsHight;
                    roeVar2 = this.c0;
                    if (roeVar2.getParent() == null) {
                    }
                    roeVar2.a0 = childsHight;
                    this.c0.setUiVisible(this.A0);
                    this.d0.setUiVisible(this.A0);
                    if (this.q0) {
                    }
                    roe roeVar32 = this.d0;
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
                    uoe uoeVar22 = this.W0;
                    an.r(uoeVar22);
                    if (this.s0 == 3) {
                    }
                }
            }
            v(z15);
            if (this.s0 == 5) {
                z = this.v0;
                if (!z && this.t0 != 5) {
                    this.J.b(oo6.M0(2131742864, null), true, z15);
                }
                z14 = false;
                z2 = false;
                if (this.r0 == null) {
                }
            } else {
                z2 = true;
                this.v0 = true;
                z = false;
                z14 = false;
                if (this.r0 == null) {
                }
            }
        }
        z = false;
        z14 = false;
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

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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class r7d implements VoIPService.StateListener, f38 {
    public static r7d p1;
    public boolean C0;
    public AnimatorSet D0;
    public boolean E0;
    public boolean F0;
    public boolean G0;
    public o06 H;
    public boolean H0;
    public TextView I;
    public float I0;
    public n9d J;
    public boolean J0;
    public q7d K;
    public boolean K0;
    public ImageView L;
    public boolean L0;
    public ImageView M;
    public boolean M0;
    public int N;
    public long N0;
    public d71 O;
    public int P;
    public f8d P0;
    public bxc Q;
    public had Q0;
    public z8c R;
    public had R0;
    public FrameLayout S;
    public ValueAnimator S0;
    public w8 T;
    public ir0 U;
    public boolean U0;
    public h7 V;
    public TextView W;
    public a01 X;
    public boolean X0;
    public va4 Y;
    public float Y0;
    public float Z0;
    public final int a;
    public float a1;
    public Activity b;
    public n7d b0;
    public float b1;
    public final TLRPC.User c;
    public z6d c0;
    public float c1;
    public final TLRPC.User d;
    public z6d d0;
    public boolean d1;
    public oad e;
    public boolean e0;
    public float e1;
    public oad f;
    public n7c f0;
    public float f1;
    public r9d g0;
    public int g1;
    public oad h;
    public r9d h0;
    public int h1;
    public o4 i0;
    public boolean j0;
    public boolean j1;
    public View k0;
    public boolean k1;
    public View l0;
    public ValueAnimator l1;
    public p6d m0;
    public boolean m1;
    public o7d n;
    public r9d n1;
    public boolean o1;
    public boolean p0;
    public boolean q0;
    public l7d r0;
    public m7d s;
    public int s0;
    public int t0;
    public WindowInsets u0;
    public boolean v0;
    public gad w;
    public float w0;
    public dad x;
    public k7d x0;
    public iad y;
    public int y0;
    public AccessibilityManager z0;
    public final o6d r = new o6d();
    public final yg0[] Z = new yg0[4];
    public final Drawable[] a0 = new Drawable[4];
    public final Paint n0 = new Paint();
    public final Paint o0 = new Paint();
    public boolean A0 = true;
    public float B0 = 1.0f;
    public final rp O0 = new rp((int[]) null);
    public final usb T0 = new usb(this, 23);
    public final c7d V0 = new c7d(this, 12);
    public final c7d W0 = new c7d(this, 13);
    public float i1 = 1.0f;

    public r7d(int i) {
        this.a = i;
        this.c = pq7.v1(i).a2(Long.valueOf(hwc.h(i).e()));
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
        j38.e().b(this, j38.X4);
        j38.f(i).b(this, j38.V4);
        j38.e().b(this, j38.r4);
        j38.e().b(this, j38.F2);
        j38.e().b(this, j38.P5);
    }

    public static void h(int[] iArr, int i) {
        r7d r7dVar = p1;
        if (r7dVar != null) {
            if (i == 101) {
                if (VoIPService.getSharedState() == null) {
                    r7dVar.x0.b();
                    return;
                }
                if (iArr.length > 0 && iArr[0] == 0) {
                    r7dVar.i(new ccb((byte) 11));
                } else if (!r7dVar.b.shouldShowRequestPermissionRationale("android.permission.RECORD_AUDIO")) {
                    if (VoIPService.getSharedState() != null) {
                        VoIPService.getSharedState().declineIncomingCall();
                    }
                    d8d.h(r7dVar.b, new c7d(r7dVar, (byte) 4), i);
                    return;
                }
            }
            if (i == 102) {
                if (VoIPService.getSharedState() == null) {
                    r7dVar.x0.b();
                } else {
                    if (iArr.length <= 0 || iArr[0] != 0) {
                        return;
                    }
                    r7dVar.t();
                }
            }
        }
    }

    public static void n(Activity activity, int i) {
        int size;
        r7d r7dVar = p1;
        if (r7dVar != null && r7dVar.x0.getParent() == null) {
            r7d r7dVar2 = p1;
            if (r7dVar2 != null) {
                r7dVar2.g0.d.e();
                p1.h0.d.e();
                p1.f0.e();
                k7d k7dVar = p1.x0;
                if (k7dVar != null) {
                    k7dVar.d();
                }
                p1.b();
            }
            p1 = null;
        }
        if (p1 != null || activity.isFinishing()) {
            return;
        }
        boolean z = k8d.d() != null;
        if (VoIPService.getSharedState() == null || VoIPService.getSharedState().getUser() == null) {
            return;
        }
        r7d r7dVar3 = new r7d(i);
        r7dVar3.b = activity;
        p1 = r7dVar3;
        k7d k7dVar2 = new k7d(activity, !z, r7dVar3);
        p1.M0 = ((KeyguardManager) activity.getSystemService("keyguard")).inKeyguardRestrictedInputMode();
        ((PowerManager) activity.getSystemService("power")).isInteractive();
        p1.getClass();
        k7dVar2.setLockOnScreen(p1.M0);
        r7dVar3.x0 = k7dVar2;
        b7d b7dVar = new b7d(r7dVar3, (byte) 3);
        WeakHashMap weakHashMap = m4d.a;
        e4d.i(k7dVar2, b7dVar);
        ((WindowManager) activity.getSystemService("window")).addView(k7dVar2, aad.a());
        r7dVar3.w0 = ViewConfiguration.get(activity).getScaledTouchSlop();
        r7dVar3.z0 = (AccessibilityManager) activity.getSystemService(AccessibilityManager.class);
        m7d m7dVar = new m7d(r7dVar3, activity);
        m7dVar.setClipToPadding(false);
        m7dVar.setClipChildren(false);
        m7dVar.setBackgroundColor(-16777216);
        r7dVar3.x();
        r7dVar3.s = m7dVar;
        VoIPServiceState sharedState = VoIPService.getSharedState();
        boolean z2 = sharedState != null && sharedState.isConference();
        o6d o6dVar = r7dVar3.r;
        r7dVar3.w = new gad(activity, z2, o6dVar);
        r9d r9dVar = new r9d(activity, false, true, false, false);
        r7dVar3.g0 = r9dVar;
        RendererCommon.ScalingType scalingType = RendererCommon.ScalingType.SCALE_ASPECT_FIT;
        r9dVar.d.setScalingType(scalingType);
        r7dVar3.g0.d.setEnableHardwareScaler(true);
        r7dVar3.g0.d.setRotateTextureWithScreen(true);
        r7dVar3.g0.e0 = (byte) 1;
        m7dVar.addView(r7dVar3.w, mgf.c(-1.0f, -1));
        TLRPC.User user = r7dVar3.d;
        dad dadVar = new dad(activity, user, o6dVar);
        r7dVar3.x = dadVar;
        m7dVar.addView(dadVar, mgf.c(-1.0f, -1));
        iad iadVar = new iad(activity);
        byte b = 2;
        if (ol6.e(512)) {
            int i2 = l8c.a;
            Calendar calendar = Calendar.getInstance();
            calendar.setTimeInMillis(System.currentTimeMillis());
            int i3 = calendar.get(2);
            int i4 = calendar.get(5);
            calendar.get(12);
            calendar.get(11);
            if ((i3 == 11 && i4 >= 24 && i4 <= 31) || (i3 == 0 && i4 == 1)) {
                iadVar.a = new h7b(0);
            }
        }
        r7dVar3.y = iadVar;
        m7dVar.addView(iadVar, mgf.c(220.0f, -1));
        m7dVar.addView(r7dVar3.g0);
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        new sg0(orientation, new int[]{-14994098, -14328963}).f(fxd.b1(1), new qac(r7dVar3, (byte) 1), 0L);
        z6d z6dVar = new z6d(activity);
        r7dVar3.c0 = z6dVar;
        z6dVar.setDelegate(new b7d(r7dVar3, b));
        r7dVar3.c0.d(1.0f, 1.0f);
        r7dVar3.e0 = true;
        r9d r9dVar2 = new r9d(activity, true, false);
        r7dVar3.h0 = r9dVar2;
        r9dVar2.d.setIsCamera(true);
        r7dVar3.h0.d.setUseCameraRotation(true);
        r7dVar3.c0.setOnTapListener(new d7d(r7dVar3, (byte) 1));
        r7dVar3.h0.d.setMirror(true);
        r7dVar3.c0.addView(r7dVar3.h0);
        z6d z6dVar2 = new z6d(activity);
        r7dVar3.d0 = z6dVar2;
        z6dVar2.W = true;
        z6dVar2.c(true, false);
        n7c n7cVar = new n7c(activity);
        r7dVar3.f0 = n7cVar;
        n7cVar.setEnableHardwareScaler(true);
        r7dVar3.f0.setIsCamera(false);
        r7dVar3.f0.setFpsReduction(30.0f);
        r7dVar3.f0.setScalingType(scalingType);
        r7dVar3.d0.addView(r7dVar3.f0, mgf.e(-1, -2, 17));
        r7dVar3.d0.setOnTapListener(new d7d(r7dVar3, b));
        r7dVar3.d0.setVisibility(8);
        m7dVar.addView(r7dVar3.c0, mgf.c(-2.0f, -2));
        m7dVar.addView(r7dVar3.d0);
        View view = new View(activity);
        r7dVar3.k0 = view;
        view.setBackground(new GradientDrawable(orientation, new int[]{0, or2.p(-16777216, j38.K1)}));
        m7dVar.addView(r7dVar3.k0, mgf.e(-1, j38.p2, 80));
        View view2 = new View(activity);
        r7dVar3.l0 = view2;
        view2.setBackground(new GradientDrawable(orientation, new int[]{or2.p(-16777216, j38.m1), 0}));
        m7dVar.addView(r7dVar3.l0, mgf.e(-1, j38.p2, 48));
        z8c z8cVar = new z8c((byte) 22, activity, r7dVar3);
        r7dVar3.R = z8cVar;
        z8cVar.setOrientation(0);
        r7dVar3.R.setPadding(0, 0, 0, cn.M(30.0f));
        r7dVar3.R.setClipToPadding(false);
        r7dVar3.R.setContentDescription(xo6.M0(2131742744, null));
        r7dVar3.R.setOnClickListener(new d7d(r7dVar3, (byte) 3));
        r7dVar3.T = new w8(activity, o6dVar);
        FrameLayout frameLayout = new FrameLayout(activity);
        r7dVar3.S = frameLayout;
        frameLayout.addView(r7dVar3.T, mgf.d(-2, -2.0f, 3, 0.0f, 16.0f, 0.0f, 0.0f));
        r7dVar3.S.setVisibility(8);
        r7dVar3.S.setOnClickListener(new d7d(r7dVar3, (byte) 4));
        h7 h7Var = new h7(activity, o6dVar);
        r7dVar3.V = h7Var;
        h7Var.setOrientation(1);
        TextView textView = new TextView(activity);
        r7dVar3.W = textView;
        textView.setText(xo6.M0(2131742933, null));
        r7dVar3.W.setTextSize(1, 15.0f);
        r7dVar3.W.setTypeface(cn.o());
        r7dVar3.W.setTextColor(-1);
        r7dVar3.W.setGravity(17);
        a01 a01Var = new a01((byte) 9, activity, r7dVar3);
        r7dVar3.X = a01Var;
        a01Var.setTextSize(1, 15.0f);
        r7dVar3.X.setTextColor(-1);
        r7dVar3.X.setGravity(17);
        r7dVar3.X.setText(xo6.a0("CallEmojiKeyTooltip", null, 2131752570, TextUtils.ellipsize(uwc.k(user, true), r7dVar3.X.getPaint(), cn.M(300.0f), TextUtils.TruncateAt.END)));
        r7dVar3.V.setVisibility(8);
        r7dVar3.V.addView(r7dVar3.W);
        r7dVar3.V.addView(r7dVar3.X, mgf.k(0.0f, 8.0f, 0.0f, 0.0f, -2, -2));
        r7dVar3.V.setPadding(cn.M(18.0f), cn.M(80.0f), cn.M(18.0f), cn.M(18.0f));
        int i5 = 0;
        while (i5 < 4) {
            yg0 yg0Var = new yg0(activity);
            yg0[] yg0VarArr = r7dVar3.Z;
            yg0VarArr[i5] = yg0Var;
            yg0VarArr[i5].getImageReceiver().V0 = true;
            r7dVar3.R.addView(yg0VarArr[i5], mgf.k(i5 == 0 ? 0.0f : 6.0f, 0.0f, 0.0f, 0.0f, 25, 25));
            i5++;
        }
        n7d n7dVar = new n7d(r7dVar3, activity);
        r7dVar3.b0 = n7dVar;
        n7dVar.setOrientation(1);
        r7dVar3.b0.setFocusable(true);
        r7dVar3.b0.setFocusableInTouchMode(true);
        r7dVar3.H = new o06(activity);
        le0 le0Var = new le0((h8c) null);
        le0Var.q(user);
        o06 o06Var = r7dVar3.H;
        int i6 = r7dVar3.a;
        o06Var.b.m(xz5.m(i6, 0, user), null, le0Var, user);
        r7dVar3.H.setRoundRadius(cn.M(135.0f) / 2);
        TextView textView2 = new TextView(activity);
        r7dVar3.I = textView2;
        textView2.setTextSize(1, 28.0f);
        r7dVar3.I.setText(u24.m(j03.m(0, user.first_name, user.last_name), r7dVar3.I.getPaint().getFontMetricsInt(), false, null, 0));
        r7dVar3.I.setMaxLines(2);
        r7dVar3.I.setEllipsize(TextUtils.TruncateAt.END);
        r7dVar3.I.setTextColor(-1);
        r7dVar3.I.setGravity(1);
        r7dVar3.I.setImportantForAccessibility(2);
        r7dVar3.b0.addView(r7dVar3.I, mgf.t(-2, -2, 1, 8, 0, 8, 6));
        n9d n9dVar = new n9d(activity);
        n9dVar.a = new TextView[2];
        int i7 = 0;
        for (int i8 = 2; i7 < i8; i8 = 2) {
            n9dVar.a[i7] = new TextView(activity);
            n9dVar.a[i7].setTextSize(1, 15.0f);
            n9dVar.a[i7].setTextColor(-1);
            n9dVar.a[i7].setGravity(1);
            n9dVar.addView(n9dVar.a[i7]);
            i7++;
        }
        FrameLayout frameLayout2 = new FrameLayout(activity);
        n9dVar.c = frameLayout2;
        h59 h59Var = new h59(n9dVar, activity, o6dVar);
        h59Var.setTextSize(1, 15.0f);
        h59Var.setTextColor(-1);
        h59Var.setGravity(1);
        h59Var.setPadding(cn.M(12.0f), cn.M(2.0f), cn.M(12.0f), cn.M(2.0f));
        h59Var.setText(xo6.M0(2131742659, null));
        frameLayout2.addView(h59Var, mgf.d(-2, -2.0f, 1, 0.0f, 0.0f, 0.0f, 0.0f));
        frameLayout2.setVisibility(8);
        n9dVar.addView(frameLayout2, mgf.d(-1, -2.0f, 0, 0.0f, 44.0f, 0.0f, 0.0f));
        TextView textView3 = new TextView(activity);
        n9dVar.b = textView3;
        textView3.setTextSize(1, 15.0f);
        textView3.setTextColor(-1);
        textView3.setGravity(1);
        n9dVar.addView(textView3, mgf.d(-1, -2.0f, 0, 0.0f, 22.0f, 0.0f, 0.0f));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(xo6.M0(2131742695, null));
        SpannableString spannableString = new SpannableString(".");
        spannableString.setSpan(new w6d(new View[]{textView3}), 0, 1, 33);
        spannableStringBuilder.append((CharSequence) spannableString);
        textView3.setText(spannableStringBuilder);
        textView3.setVisibility(8);
        s9d s9dVar = new s9d(activity);
        n9dVar.d = s9dVar;
        n9dVar.addView(s9dVar, mgf.c(-2.0f, -1));
        r7dVar3.J = n9dVar;
        WeakHashMap weakHashMap2 = m4d.a;
        n9dVar.setImportantForAccessibility(4);
        r7dVar3.b0.addView(r7dVar3.J, mgf.t(-2, -2, 1, 0, 0, 0, 6));
        if (sharedState != null && sharedState.getUser() != null && sharedState.isConference() && sharedState.getGroupCall() != null) {
            q7d q7dVar = new q7d(activity);
            r7dVar3.K = q7dVar;
            long j = sharedState.getUser().id;
            ArrayList<TLRPC.GroupCallParticipant> groupParticipants = sharedState.getGroupParticipants();
            int i9 = sharedState.getGroupCall().participants_count;
            if (groupParticipants != null) {
                size = groupParticipants.size();
            } else if (i9 <= 0) {
                q7dVar.setVisibility(8);
                r7dVar3.b0.addView(r7dVar3.K, mgf.k(0.0f, 22.0f, 0.0f, 0.0f, -1, 30));
            } else {
                size = 0;
            }
            int max = Math.max(i9, size);
            int min = Math.min(3, groupParticipants == null ? 0 : groupParticipants.size());
            cf0 cf0Var = q7dVar.b;
            cf0Var.i(min);
            int i10 = 0;
            while (i10 < min) {
                cf0Var.j(i10, i6, pq7.v1(i6).e2(km3.n(groupParticipants.get(i10).peer)));
                i10++;
                j = j;
            }
            long j2 = j;
            cf0Var.a(false, true);
            if (max == 1 && (groupParticipants == null || groupParticipants.size() == 0 || (groupParticipants.size() == 1 && km3.n(groupParticipants.get(0).peer) == j2))) {
                q7dVar.setVisibility(8);
            } else {
                q7dVar.c = new z4c(xo6.H(',', "Participants", max), 14.0f, cn.o());
                q7dVar.setVisibility(0);
                q7dVar.invalidate();
            }
            r7dVar3.b0.addView(r7dVar3.K, mgf.k(0.0f, 22.0f, 0.0f, 0.0f, -1, 30));
        }
        r7dVar3.b0.setClipChildren(false);
        r7dVar3.b0.setClipToPadding(false);
        r7dVar3.b0.setPadding(0, 0, 0, cn.M(15.0f));
        r7dVar3.Y = new va4(activity);
        r7dVar3.U = new ir0(activity, o6dVar);
        r7dVar3.Y.setAlpha(0.0f);
        r7dVar3.U.setVisibility(8);
        m7dVar.addView(r7dVar3.H, mgf.d(j38.h3, 204.0f, 1, 0.0f, 93.0f, 0.0f, 0.0f));
        m7dVar.addView(r7dVar3.b0, mgf.d(-1, -2.0f, 0, 0.0f, 135.0f, 0.0f, 0.0f));
        m7dVar.addView(r7dVar3.S, mgf.d(-2, -2.0f, 1, 0.0f, 0.0f, 0.0f, 0.0f));
        m7dVar.addView(r7dVar3.V, mgf.d(j38.a5, -2.0f, 49, 0.0f, 118.0f, 0.0f, 0.0f));
        m7dVar.addView(r7dVar3.R, mgf.d(-2, -2.0f, 1, 0.0f, 0.0f, 0.0f, 0.0f));
        m7dVar.addView(r7dVar3.Y, mgf.d(-1, 52.0f, 5, 0.0f, 0.0f, 0.0f, 0.0f));
        m7dVar.addView(r7dVar3.U, mgf.d(-1, -2.0f, 3, 0.0f, 380.0f, 0.0f, 0.0f));
        r7dVar3.m0 = new p6d(activity);
        r7dVar3.e = new oad(activity, o6dVar);
        r7dVar3.f = new oad(activity, o6dVar);
        r7dVar3.h = new oad(activity, o6dVar);
        r7dVar3.n = new o7d(activity, 52.0f);
        r7dVar3.e.setTranslationY(cn.M(100.0f));
        r7dVar3.e.setScaleX(0.0f);
        r7dVar3.e.setScaleY(0.0f);
        r7dVar3.e.animate().setStartDelay(150L).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(250L).start();
        r7dVar3.f.setTranslationY(cn.M(100.0f));
        r7dVar3.f.setScaleX(0.0f);
        r7dVar3.f.setScaleY(0.0f);
        r7dVar3.f.animate().setStartDelay(166L).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(250L).start();
        r7dVar3.h.setTranslationY(cn.M(100.0f));
        r7dVar3.h.setScaleX(0.0f);
        r7dVar3.h.setScaleY(0.0f);
        r7dVar3.h.animate().setStartDelay(182L).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(250L).start();
        r7dVar3.n.setTranslationY(cn.M(100.0f));
        r7dVar3.n.setScaleX(0.0f);
        r7dVar3.n.setScaleY(0.0f);
        r7dVar3.n.animate().setStartDelay(198L).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(250L).start();
        r7dVar3.m0.addView(r7dVar3.e);
        r7dVar3.m0.addView(r7dVar3.f);
        r7dVar3.m0.addView(r7dVar3.h);
        r7dVar3.m0.addView(r7dVar3.n);
        o4 o4Var = new o4(activity);
        r7dVar3.i0 = o4Var;
        o4Var.setListener(new p7d(r7dVar3));
        r7dVar3.i0.setScaleX(1.15f);
        r7dVar3.i0.setScaleY(1.15f);
        m7dVar.addView(r7dVar3.m0, mgf.e(-1, -2, 80));
        float f = cn.S1() ? 100 : 27;
        m7dVar.addView(r7dVar3.i0, mgf.d(-1, 186.0f, 80, f, 0.0f, f, 0.0f));
        ImageView imageView = new ImageView(activity);
        r7dVar3.M = imageView;
        imageView.setBackground(l8c.d0(or2.p(-1, 76), 1, -1));
        r7dVar3.M.setImageResource(R.drawable.msg_addcontact);
        r7dVar3.M.setPadding(cn.M(16.0f), cn.M(16.0f), cn.M(16.0f), cn.M(16.0f));
        m7dVar.addView(r7dVar3.M, mgf.e(56, 56, 53));
        anf.a(r7dVar3.M);
        ImageView imageView2 = new ImageView(activity);
        r7dVar3.L = imageView2;
        imageView2.setBackground(l8c.d0(or2.p(-1, 76), 1, -1));
        r7dVar3.L.setImageResource(R.drawable.msg_call_minimize_shadow);
        r7dVar3.L.setPadding(cn.M(16.0f), cn.M(16.0f), cn.M(16.0f), cn.M(16.0f));
        r7dVar3.L.setContentDescription(xo6.M0(2131753710, null));
        m7dVar.addView(r7dVar3.L, mgf.e(56, 56, 51));
        anf.a(r7dVar3.L);
        byte b2 = 6;
        d71 d71Var = new d71(activity, b2);
        r7dVar3.O = d71Var;
        d71Var.setContentDescription(xo6.M0(2131742681, null));
        r7dVar3.O.setBackground(l8c.d0(or2.p(-1, 76), 1, -1));
        r7dVar3.O.setPadding(cn.M(12.0f), cn.M(12.0f), cn.M(12.0f), cn.M(12.0f));
        m7dVar.addView(r7dVar3.O, mgf.d(56, 56.0f, 53, 0.0f, 56.0f, 0.0f, 0.0f));
        r7dVar3.O.setAlpha(0.0f);
        r7dVar3.O.setOnClickListener(new d7d(r7dVar3, (byte) 5));
        r7dVar3.L.setOnClickListener(new d7d(r7dVar3, b2));
        r7dVar3.M.setOnClickListener(new o2c(r7dVar3, activity, (byte) 16));
        if (r7dVar3.x0.b) {
            r7dVar3.L.setVisibility(8);
            r7dVar3.M.setVisibility(8);
        }
        f8d f8dVar = new f8d(activity);
        f8dVar.a = new HashMap();
        f8dVar.b = new ArrayList();
        f8dVar.c = new ArrayList();
        TextPaint textPaint = new TextPaint();
        f8dVar.r = textPaint;
        f8dVar.setOrientation(1);
        f8dVar.n = o6dVar;
        TransitionSet transitionSet = new TransitionSet();
        f8dVar.d = transitionSet;
        byte b3 = 5;
        transitionSet.addTransition(new Fade(2).setDuration(150L)).addTransition(new ChangeBounds().setDuration(200L)).addTransition(new j7(b3).setDuration(200L));
        transitionSet.setOrdering(0);
        textPaint.setTextSize(cn.M(14.0f));
        r7dVar3.P0 = f8dVar;
        f8dVar.setGravity(80);
        r7dVar3.P0.setOnViewsUpdated(new c7d(r7dVar3, b3));
        m7dVar.addView(r7dVar3.P0, mgf.d(-1, 200.0f, 80, 16.0f, 0.0f, 16.0f, 0.0f));
        had hadVar = new had(activity, 3, o6dVar, true);
        hadVar.r(true);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        hadVar.O = alignment;
        hadVar.d = -1L;
        hadVar.u0 = new c7d(r7dVar3, b2);
        hadVar.a0 = true;
        hadVar.h = cn.M(320.0f);
        hadVar.e = true;
        hadVar.o(10.0f, 6.0f, 10.0f, 6.0f);
        hadVar.s(8.0f);
        r7dVar3.Q0 = hadVar;
        hadVar.v(xo6.M0(2131743700, null));
        m7dVar.addView(r7dVar3.Q0, mgf.d(-2, -2.0f, 80, 19.0f, 0.0f, 19.0f, 0.0f));
        had hadVar2 = new had(activity, 1, o6dVar, false);
        hadVar2.r(true);
        hadVar2.O = alignment;
        hadVar2.d = 4000L;
        hadVar2.a0 = true;
        hadVar2.h = cn.M(320.0f);
        hadVar2.e = true;
        hadVar2.o(10.0f, 6.0f, 10.0f, 6.0f);
        hadVar2.s(8.0f);
        r7dVar3.R0 = hadVar2;
        hadVar2.v(xo6.M0(2131742744, null));
        m7dVar.addView(r7dVar3.R0, mgf.d(-2, -2.0f, 1, 0.0f, 0.0f, 0.0f, 0.0f));
        r7dVar3.y();
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            if (!r7dVar3.X0) {
                TL_phone.PhoneCall phoneCall = sharedInstance.privateCall;
                r7dVar3.X0 = phoneCall != null && phoneCall.video;
            }
            r7dVar3.f();
        }
        k7dVar2.addView(m7dVar);
        if (z) {
            r7dVar3.I0 = 0.0f;
            r7dVar3.L0 = true;
            VoIPService sharedInstance2 = VoIPService.getSharedInstance();
            if (sharedInstance2 != null && sharedInstance2.getVideoState(false) == 2) {
                r7dVar3.g0.setStub(k8d.d().s);
                r7dVar3.h0.setStub(k8d.d().r);
            }
            r7dVar3.x0.setAlpha(0.0f);
            r7dVar3.y();
            r7dVar3.H0 = true;
            k8d.W = true;
            if (k8d.Y != null) {
                k8d.X.getClass();
                throw null;
            }
            r7dVar3.O0.d();
            cn.h3(new c7d(r7dVar3, (byte) 11), 32L);
        } else {
            r7dVar3.I0 = 1.0f;
            r7dVar3.x();
        }
        l8d.d();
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
        float f7 = k8d.d().d.x + k8d.d().I;
        float f8 = k8d.d().d.y + k8d.d().J;
        final float x = this.c0.getX();
        final float y = this.c0.getY();
        final float scaleX = this.c0.getScaleX();
        k8d.X.getClass();
        final float measuredWidth2 = f7 - ((this.g0.getMeasuredWidth() - (this.g0.getMeasuredWidth() * 0.25f)) / 2.0f);
        final float measuredHeight2 = f8 - ((this.g0.getMeasuredHeight() - (this.g0.getMeasuredHeight() * 0.25f)) / 2.0f);
        boolean z4 = this.p0;
        z6d z6dVar = this.c0;
        final float f9 = 0.0f;
        if (z4) {
            int measuredWidth3 = z6dVar.getMeasuredWidth();
            if (!this.q0 || measuredWidth3 == 0) {
                c = 0;
                f5 = 0.0f;
                measuredWidth = 1.0f;
                f6 = 1.0f;
                z3 = false;
            } else {
                f5 = (this.x0.getMeasuredWidth() / measuredWidth3) * 0.25f * 0.4f;
                c = 0;
                measuredWidth = ds1.f(k8d.d().f, 0.25f, 0.4f, (k8d.d().f * 0.25f) + (f7 - ((this.c0.getMeasuredWidth() - (this.c0.getMeasuredWidth() * f5)) / 2.0f))) - cn.M(4.0f);
                f6 = ds1.f(k8d.d().h, 0.25f, 0.4f, (k8d.d().h * 0.25f) + (f8 - ((this.c0.getMeasuredHeight() - (this.c0.getMeasuredHeight() * f5)) / 2.0f))) - cn.M(4.0f);
                z3 = true;
            }
            float f10 = f5;
            measuredHeight = f6;
            z2 = z3;
            f = f10;
        } else {
            c = 0;
            measuredWidth = f7 - ((z6dVar.getMeasuredWidth() - (this.c0.getMeasuredWidth() * 0.25f)) / 2.0f);
            measuredHeight = f8 - ((this.c0.getMeasuredHeight() - (this.c0.getMeasuredHeight() * 0.25f)) / 2.0f);
            f = 0.25f;
            z2 = true;
        }
        final float f11 = measuredWidth;
        final float M = this.p0 ? cn.M(4.0f) : 0.0f;
        final float M2 = (cn.M(4.0f) * 1.0f) / f;
        if (this.p0) {
            k8d.X.getClass();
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
            this.g0.setRoundCorners((cn.M(6.0f) * 1.0f) / 0.25f);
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
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: g7d
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float f13 = 1.0f - floatValue;
                r7d r7dVar = r7d.this;
                r7dVar.I0 = f13;
                r7dVar.x();
                if (z2) {
                    float f14 = (f * floatValue) + (scaleX * f13);
                    r7dVar.c0.setScaleX(f14);
                    r7dVar.c0.setScaleY(f14);
                    r7dVar.c0.setTranslationX((f11 * floatValue) + (x * f13));
                    r7dVar.c0.setTranslationY((measuredHeight * floatValue) + (y * f13));
                    r7dVar.c0.setCornerRadius((M2 * floatValue) + (M * f13));
                    r7dVar.c0.setAlpha((f9 * floatValue) + (1.0f * f13));
                }
                float f15 = (f12 * floatValue) + (1.0f * f13);
                r7dVar.g0.setScaleX(f15);
                r7dVar.g0.setScaleY(f15);
                float f16 = 0.0f * f13;
                float f17 = (measuredWidth2 * floatValue) + f16;
                float f18 = (measuredHeight2 * floatValue) + f16;
                r7dVar.g0.setTranslationX(f17);
                r7dVar.g0.setTranslationY(f18);
                r7dVar.g0.setRoundCorners(((cn.M(4.0f) * floatValue) * 1.0f) / f15);
                if (!r7dVar.c0.T) {
                    r7dVar.h0.d(false, floatValue);
                }
                r7dVar.x0.invalidate();
            }
        });
        return ofFloat;
    }

    public final void b() {
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().unregisterStateListener(this);
        }
        j38.e().n(this, j38.X4);
        j38.f(this.a).n(this, j38.V4);
        j38.e().n(this, j38.r4);
        j38.e().n(this, j38.F2);
        j38.e().n(this, j38.P5);
        bxc bxcVar = this.Q;
        if (bxcVar != null) {
            bxcVar.dismiss();
            this.Q = null;
        }
    }

    public final void c(boolean z) {
        ValueAnimator ofFloat;
        if (this.E0 && this.F0 != z && this.A0) {
            this.F0 = z;
            dad dadVar = this.x;
            byte b = 1;
            if (dadVar.O && z != dadVar.I) {
                dadVar.I = z;
                float[] fArr = {1.0f, 0.0f};
                if (z) {
                    // fill-array-data instruction
                    fArr[0] = 0.0f;
                    fArr[1] = 1.0f;
                    ofFloat = ValueAnimator.ofFloat(fArr);
                } else {
                    ofFloat = ValueAnimator.ofFloat(fArr);
                }
                dadVar.c = ofFloat;
                ofFloat.addUpdateListener(new cad(dadVar, b));
                dadVar.c.setInterpolator(m93.f);
                dadVar.c.setDuration(200L);
                dadVar.c.start();
            }
            if (z) {
                int i = yxa.b1;
                if (i < 2) {
                    yxa.b1 = i + 2;
                    SharedPreferences.Editor edit = pq7.f1().edit();
                    edit.putInt("callEncryptionHintDisplayedCount", yxa.b1);
                    edit.apply();
                }
                this.R0.f(true);
                cn.r(this.V0);
                this.U0 = false;
                if (this.H.getVisibility() == 0) {
                    this.H.animate().setStartDelay(0L).translationY(cn.M(48.0f)).scaleY(0.1f).scaleX(0.1f).alpha(0.0f).setDuration(200L).setInterpolator(m93.f).start();
                }
                this.S.animate().setListener(null).cancel();
                this.S.setVisibility(0);
                this.S.setAlpha(0.0f);
                this.S.setScaleX(0.3f);
                this.S.setScaleY(0.3f);
                this.S.animate().alpha(1.0f).scaleY(1.0f).scaleX(1.0f).setDuration(340L).setInterpolator(m93.g).start();
                ViewPropertyAnimator translationY = this.R.animate().scaleX(1.72f).scaleY(1.72f).translationY(cn.M(140.0f));
                m93 m93Var = m93.f;
                j19.u(translationY, m93Var, 400L);
                this.V.animate().setListener(null).cancel();
                this.V.setVisibility(0);
                this.V.setTranslationY(-cn.M(120.0f));
                this.V.setScaleX(0.7f);
                this.V.setScaleY(0.7f);
                this.V.setAlpha(0.0f);
                this.V.animate().alpha(1.0f).translationY(0.0f).scaleX(1.0f).scaleY(1.0f).setDuration(400L).setListener(new h7d(this, (byte) 3)).setInterpolator(m93Var).start();
            } else {
                if (this.H.getVisibility() == 0) {
                    this.H.animate().setStartDelay(50L).translationY(0.0f).scaleX(1.0f).scaleY(1.0f).alpha(1.0f).setDuration(250L).setInterpolator(m93.f).start();
                }
                this.S.animate().setListener(null).cancel();
                ViewPropertyAnimator duration = this.S.animate().alpha(0.0f).scaleY(0.3f).scaleX(0.3f).setDuration(230L);
                m93 m93Var2 = m93.f;
                duration.setInterpolator(m93Var2).setListener(new yp4(this.S)).start();
                this.R.animate().scaleX(1.0f).scaleY(1.0f).translationY(0.0f).setInterpolator(m93Var2).setDuration(280L).start();
                this.V.animate().setListener(null).cancel();
                this.V.animate().alpha(0.0f).scaleY(0.7f).scaleX(0.7f).translationY(-cn.M(120.0f)).setListener(new h7d(this, (byte) 4)).setDuration(250L).setInterpolator(m93Var2).start();
            }
            this.t0 = this.s0;
            y();
        }
    }

    public final void d() {
        this.x0.b();
    }

    @Override // f38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == j38.V4) {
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
        if (i == j38.r4) {
            v(true);
            return;
        }
        if (i == j38.F2) {
            this.x0.b();
            return;
        }
        if (i == j38.X4) {
            this.H.setAmplitude(((Float) objArr[0]).floatValue() * 15.0f);
            return;
        }
        if (i == j38.P5) {
            boolean booleanValue = ((Boolean) objArr[0]).booleanValue();
            this.j0 = booleanValue;
            if (booleanValue) {
                this.H.b(true, true);
            }
        }
    }

    public final void e() {
        r7d r7dVar;
        byte b = 0;
        if (this.j1) {
            this.j1 = false;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
            this.l1 = ofFloat;
            r7dVar = this;
            ofFloat.addUpdateListener(new j25(r7dVar, this.i1, this.b1, this.c1, (byte) 2));
            r7dVar.l1.addListener(new h7d(r7dVar, b));
            r7dVar.l1.setDuration(350L);
            r7dVar.l1.setInterpolator(m93.f);
            r7dVar.l1.start();
        } else {
            r7dVar = this;
        }
        r7dVar.k1 = false;
        r7dVar.d1 = false;
    }

    public final void f() {
        this.h0.d.b(VideoCapturerDevice.getEglBase().getEglBaseContext(), new i7d(this));
        this.g0.d.c(VideoCapturerDevice.getEglBase().getEglBaseContext(), new j7d(this), EglBase.CONFIG_PLAIN, new t7d());
        this.f0.b(VideoCapturerDevice.getEglBase().getEglBaseContext(), null);
    }

    public final void g() {
        if (this.J0 || this.H0) {
            return;
        }
        l7d l7dVar = this.r0;
        if (l7dVar != null) {
            l7dVar.a(false, false);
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
                r7d r7dVar = p1;
                k8d.f(r7dVar.b, r7dVar.a, r7dVar.x0.getMeasuredWidth(), measuredHeight, 1);
                WindowInsets windowInsets = p1.u0;
                if (windowInsets != null) {
                    k8d.Z = windowInsets.getSystemWindowInsetTop();
                    p1.u0.getSystemWindowInsetBottom();
                }
            }
            if (k8d.d() != null) {
                ViewPropertyAnimator duration = this.O.animate().alpha(0.0f).setDuration(150L);
                m93 m93Var = m93.f;
                duration.setInterpolator(m93Var).start();
                this.L.animate().alpha(0.0f).setDuration(150L).setInterpolator(m93Var).start();
                this.M.animate().alpha(0.0f).setDuration(150L).setInterpolator(m93Var).start();
                this.R.animate().alpha(0.0f).setDuration(150L).setInterpolator(m93Var).start();
                this.b0.animate().alpha(0.0f).setDuration(150L).setInterpolator(m93Var).start();
                this.m0.animate().alpha(0.0f).setDuration(350L).setInterpolator(m93Var).start();
                this.k0.animate().alpha(0.0f).setDuration(350L).setInterpolator(m93Var).start();
                this.l0.animate().alpha(0.0f).setDuration(350L).setInterpolator(m93Var).start();
                this.d0.animate().alpha(0.0f).setDuration(350L).setInterpolator(m93Var).start();
                this.P0.animate().alpha(0.0f).setDuration(350L).setInterpolator(m93Var).start();
                k8d.W = true;
                this.H0 = true;
                ValueAnimator a = a(false);
                this.O0.d();
                a.addListener(new h7d(this, b));
                a.setDuration(350L);
                a.setInterpolator(m93Var);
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
        this.n.c(R.drawable.calls_decline, -1, -1041108, 1.0f, true, xo6.M0(2131742853, null), false, false);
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
        final int M = cn.M(24.0f);
        final int M2 = cn.M(62.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: e7d
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator3) {
                float floatValue = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                r7d r7dVar = r7d.this;
                r7dVar.i0.setTranslationY(M2 * floatValue);
                int i = (int) (marginEnd - ((r0 + M) * floatValue));
                ViewGroup.MarginLayoutParams marginLayoutParams2 = marginLayoutParams;
                marginLayoutParams2.leftMargin = i;
                marginLayoutParams2.rightMargin = i;
                r7dVar.i0.requestLayout();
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
        animatorSet.addListener(new fh8((Object) this, (Object) runnable, (byte) 24));
        animatorSet.start();
        cn.h3(new c7d(this, (byte) 7), 133L);
    }

    public final void j(oad oadVar, VoIPService voIPService) {
        if (!this.q0) {
            oadVar.d(2, false, false);
            oadVar.setOnBtnClickedListener(null);
            oadVar.setEnabled(false);
        } else {
            oadVar.setEnabled(true);
            if (voIPService.isFrontFaceCamera()) {
                oadVar.d(2, !voIPService.isSwitchingCamera(), false);
            } else {
                oadVar.d(2, voIPService.isSwitchingCamera(), false);
            }
            oadVar.setOnBtnClickedListener(new kl8((Object) this, (Object) voIPService, (Object) oadVar, (byte) 19));
        }
    }

    public final void k(oad oadVar, VoIPService voIPService, boolean z) {
        oadVar.d(1, voIPService.isMicMute(), false);
        z6d z6dVar = this.c0;
        boolean isMicMute = voIPService.isMicMute();
        ValueAnimator valueAnimator = z6dVar.j0;
        if (z) {
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(z6dVar.O, isMicMute ? 1.0f : 0.0f);
            z6dVar.j0 = ofFloat;
            ofFloat.addUpdateListener(z6dVar.k0);
            z6dVar.j0.setDuration(150L);
            z6dVar.j0.start();
        } else {
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            z6dVar.O = isMicMute ? 1.0f : 0.0f;
            z6dVar.invalidate();
        }
        oadVar.setOnBtnClickedListener(new b7d(this, (byte) 4));
    }

    public final void l(final oad oadVar, final VoIPService voIPService) {
        VoipAudioManager voipAudioManager = VoipAudioManager.get();
        final int i = 0;
        if (voIPService.isBluetoothOn()) {
            oadVar.d(4, false, false);
            i = 2;
        } else if (voipAudioManager.isSpeakerphoneOn()) {
            oadVar.d(5, true, false);
        } else {
            oadVar.d(5, false, false);
            i = 1;
        }
        oadVar.setEnabled(true);
        oadVar.setOnBtnClickedListener(new mad() { // from class: f7d
            @Override // mad
            public final void c(nad nadVar) {
                if (VoIPService.getSharedInstance() != null) {
                    r7d r7dVar = r7d.this;
                    cn.r(r7dVar.V0);
                    r7dVar.U0 = false;
                    VoIPService.getSharedInstance().toggleSpeakerphoneOrShowRouteSheet(r7dVar.b, false, Integer.valueOf(i));
                    r7dVar.l(oadVar, voIPService);
                }
            }
        });
    }

    public final void m(oad oadVar, VoIPService voIPService, boolean z) {
        if (!((this.q0 || this.p0) ? true : voIPService.isVideoAvailable())) {
            oadVar.d(3, true, false);
            oadVar.setOnClickListener(null);
            oadVar.setEnabled(false);
            return;
        }
        if (!this.q0) {
            oadVar.d(3, true, z);
        } else if (voIPService.isScreencast()) {
            oadVar.d(3, false, z);
        } else {
            oadVar.d(3, false, z);
        }
        oadVar.setOnBtnClickedListener(new b7d(this, (byte) 5));
        oadVar.setEnabled(true);
    }

    public final void o(boolean z, boolean z2) {
        boolean z3 = (this.q0 || this.p0) ? false : true;
        o06 o06Var = this.H;
        byte b = 8;
        if (!z) {
            o06Var.animate().setListener(null).cancel();
            this.H.setTranslationY(0.0f);
            this.H.setAlpha(1.0f);
            this.H.setScaleX(1.0f);
            this.H.setScaleY(1.0f);
            this.H.setVisibility(z3 ? 0 : 8);
        } else if (z3) {
            if (o06Var.getTag() == null) {
                this.H.animate().setListener(null).cancel();
                this.H.setVisibility(0);
                if (!this.F0) {
                    o06 o06Var2 = this.H;
                    if (z2) {
                        o06Var2.setAlpha(0.0f);
                        this.H.animate().alpha(1.0f).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(150L).setInterpolator(m93.f).start();
                    } else {
                        o06Var2.setAlpha(0.0f);
                        this.H.setTranslationY(-cn.M(135.0f));
                        this.H.animate().alpha(1.0f).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(150L).setInterpolator(m93.f).start();
                    }
                } else if (z2) {
                    this.H.setAlpha(0.0f);
                    this.H.setTranslationY(cn.M(48.0f));
                    this.H.setScaleX(0.1f);
                    this.H.setScaleY(0.1f);
                }
            }
        } else if (o06Var.getTag() != null) {
            this.H.animate().setListener(null).cancel();
            this.H.setTranslationY(0.0f);
            this.H.animate().alpha(0.0f).setDuration(150L).scaleX(0.1f).scaleY(0.1f).setInterpolator(m93.f).setListener(new h7d(this, b)).start();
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
        l8d.d();
        y();
    }

    @Override // org.telegram.messenger.voip.VoIPService.StateListener
    public final void onSignalBarsCountChanged(int i) {
        gad gadVar;
        if (i > 0) {
            this.m1 = true;
        }
        if (this.J == null || (gadVar = this.w) == null) {
            return;
        }
        int i2 = gadVar.c0;
        byte b = 2;
        if ((i2 == 2 || i2 == 3) && this.m1) {
            cn.h3(new byc(this, i, b), 400L);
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
        ab3 ab3Var = new ab3(0, null, this.b);
        boolean[] zArr = new boolean[3];
        ab3Var.V = xo6.M0(2131742850, null);
        ab3Var.X = charSequence;
        ab3Var.p0 = xo6.M0(2131747393, null);
        ab3Var.q0 = null;
        ab3Var.show();
        for (int i = 0; i < 3; i++) {
            if (zArr[i] && (textView = (TextView) ab3Var.d(-(i + 1))) != null) {
                n9c.X(textView, l8c.k7, ab3Var.m1);
            }
        }
        ab3Var.setCanceledOnTouchOutside(true);
        ab3Var.setOnDismissListener(new fr8(this, (byte) 16));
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
        z6d z6dVar = this.c0;
        if (i != 0) {
            boolean z2 = (z6dVar.getTag() == null || ((Integer) this.c0.getTag()).intValue() == 0) ? false : z;
            z6d z6dVar2 = this.c0;
            if (!z) {
                z6dVar2.setVisibility(0);
            } else if (z6dVar2.getTag() != null && ((Integer) this.c0.getTag()).intValue() == 0) {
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
                animatorSet3.playTogether(ObjectAnimator.ofFloat(this.c0, (Property<z6d, Float>) View.ALPHA, 0.0f, 1.0f), ObjectAnimator.ofFloat(this.c0, (Property<z6d, Float>) View.SCALE_X, 0.7f, 1.0f), ObjectAnimator.ofFloat(this.c0, (Property<z6d, Float>) View.SCALE_Y, 0.7f, 1.0f));
                this.D0 = animatorSet3;
                animatorSet3.setDuration(150L).start();
            }
            if (this.c0.getTag() == null || ((Integer) this.c0.getTag()).intValue() != 2) {
                z6d z6dVar3 = this.c0;
                if (z6dVar3.H < 0.0f) {
                    z6dVar3.d(1.0f, 1.0f);
                    this.e0 = true;
                }
            }
            this.c0.c(i == 2, z2);
            this.e0 = i != 2;
        } else if (!z) {
            z6dVar.setVisibility(8);
        } else if (z6dVar.getTag() != null && ((Integer) this.c0.getTag()).intValue() != 0) {
            AnimatorSet animatorSet4 = this.D0;
            if (animatorSet4 != null) {
                animatorSet4.removeAllListeners();
                this.D0.cancel();
            }
            AnimatorSet animatorSet5 = new AnimatorSet();
            z6d z6dVar4 = this.c0;
            animatorSet5.playTogether(ObjectAnimator.ofFloat(z6dVar4, (Property<z6d, Float>) View.ALPHA, z6dVar4.getAlpha(), 0.0f));
            if (this.c0.getTag() != null && ((Integer) this.c0.getTag()).intValue() == 2) {
                z6d z6dVar5 = this.c0;
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(z6dVar5, (Property<z6d, Float>) View.SCALE_X, z6dVar5.getScaleX(), 0.7f);
                z6d z6dVar6 = this.c0;
                animatorSet5.playTogether(ofFloat, ObjectAnimator.ofFloat(z6dVar6, (Property<z6d, Float>) View.SCALE_Y, z6dVar6.getScaleX(), 0.7f));
            }
            this.D0 = animatorSet5;
            animatorSet5.addListener(new h7d(this, (byte) 7));
            this.D0.setDuration(250L).setInterpolator(m93.f);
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
        usb usbVar = this.T0;
        if (z) {
            if (!z2) {
                this.Q0.f(true);
                this.R0.f(true);
                ViewPropertyAnimator translationY = this.I.animate().alpha(1.0f).setDuration(150L).translationY(0.0f);
                m93 m93Var = m93.f;
                translationY.setInterpolator(m93Var).start();
                this.J.animate().alpha(1.0f).setDuration(150L).translationY(0.0f).setInterpolator(m93Var).start();
                this.O.animate().alpha(1.0f).translationY(0.0f).setDuration(150L).setInterpolator(m93Var).start();
                this.L.animate().alpha(1.0f).translationY(0.0f).setDuration(150L).setInterpolator(m93Var).start();
                this.M.animate().alpha(1.0f).translationY(0.0f).setDuration(150L).setInterpolator(m93Var).start();
                this.R.animate().alpha(1.0f).translationY(0.0f).setDuration(150L).setInterpolator(m93Var).start();
                this.m0.animate().alpha(1.0f).translationY(0.0f).setDuration(150L).setInterpolator(m93Var).start();
                this.k0.animate().alpha(1.0f).setDuration(150L).setInterpolator(m93Var).start();
                this.l0.animate().alpha(1.0f).setDuration(150L).setInterpolator(m93Var).start();
                ValueAnimator ofFloat = ValueAnimator.ofFloat(this.B0, 1.0f);
                this.S0 = ofFloat;
                ofFloat.addUpdateListener(usbVar);
                this.S0.setDuration(150L).setInterpolator(m93Var);
                this.S0.start();
                this.m0.setEnabled(true);
            }
        } else if (z2) {
            ViewPropertyAnimator duration = this.O.animate().alpha(0.0f).translationY(-cn.M(10.0f)).setDuration(150L);
            m93 m93Var2 = m93.f;
            duration.setInterpolator(m93Var2).start();
            this.L.animate().alpha(0.0f).translationY(-cn.M(10.0f)).setDuration(150L).setInterpolator(m93Var2).start();
            this.M.animate().alpha(0.0f).translationY(-cn.M(10.0f)).setDuration(150L).setInterpolator(m93Var2).start();
            this.R.animate().alpha(0.0f).translationY(-cn.M(10.0f)).setDuration(150L).setInterpolator(m93Var2).start();
            this.I.animate().alpha(0.0f).setDuration(150L).translationY(-cn.M(10.0f)).setInterpolator(m93Var2).start();
            this.J.animate().alpha(0.0f).setDuration(150L).translationY(-cn.M(10.0f)).setInterpolator(m93Var2).start();
            this.m0.animate().alpha(0.0f).translationY(cn.M(10.0f)).setDuration(150L).setInterpolator(m93Var2).start();
            this.k0.animate().alpha(0.0f).setDuration(150L).setInterpolator(m93Var2).start();
            this.l0.animate().alpha(0.0f).setDuration(150L).setInterpolator(m93Var2).start();
            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(this.B0, 0.0f);
            this.S0 = ofFloat2;
            ofFloat2.addUpdateListener(usbVar);
            this.S0.setDuration(150L).setInterpolator(m93Var2);
            this.S0.start();
            cn.r(this.V0);
            this.U0 = false;
            this.m0.setEnabled(false);
            this.R0.f(true);
            i = j38.f2;
            this.A0 = z;
            k7d k7dVar = this.x0;
            if (z) {
                k7dVar.setSystemUiVisibility(k7dVar.getSystemUiVisibility() | 4);
            } else {
                k7dVar.setSystemUiVisibility(k7dVar.getSystemUiVisibility() & (-5));
            }
            this.P0.animate().translationY((-cn.M(16.0f)) - (this.A0 ? cn.M(80.0f) : 0)).setDuration(150L).setStartDelay(i).setInterpolator(m93.f).start();
        }
        i = 0;
        this.A0 = z;
        k7d k7dVar2 = this.x0;
        if (z) {
        }
        this.P0.animate().translationY((-cn.M(16.0f)) - (this.A0 ? cn.M(80.0f) : 0)).setDuration(150L).setStartDelay(i).setInterpolator(m93.f).start();
    }

    public final void s() {
        if (VoIPService.getSharedInstance() != null) {
            c7d c7dVar = this.V0;
            cn.r(c7dVar);
            this.U0 = false;
            if (this.C0 && this.A0) {
                cn.h3(c7dVar, 3000L);
                this.U0 = true;
            }
        }
    }

    public final void t() {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            if (this.z0.isTouchExplorationEnabled()) {
                this.s.announceForAccessibility(!this.q0 ? xo6.M0(2131754727, null) : xo6.M0(2131754728, null));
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
                l7d l7dVar = new l7d(this, this.s.getContext(), r0[0], r0[1]);
                this.r0 = l7dVar;
                WindowInsets windowInsets = this.u0;
                if (windowInsets != null) {
                    l7dVar.setBottomPadding(windowInsets.getSystemWindowInsetBottom());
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
                m93 m93Var = m93.f;
                transitionSet.addTransition(duration.setInterpolator(m93Var)).addTransition(new ChangeBounds().setDuration(250L).setInterpolator(m93Var));
                transitionSet.excludeChildren(u9d.class, true);
                transitionSet.excludeChildren(oad.class, true);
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
                this.n.c(R.drawable.calls_decline, -1, -1041108, 1.0f, true, xo6.M0(2131742853, null), false, z);
                this.n.setOnClickListener(new d7d(this, null == true ? 1 : 0));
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
    /* JADX WARN: Type inference failed for: r0v17, types: [yg0] */
    /* JADX WARN: Type inference failed for: r0v18, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r0v19 */
    /* JADX WARN: Type inference failed for: r0v20, types: [rn] */
    /* JADX WARN: Type inference failed for: r0v35 */
    /* JADX WARN: Type inference failed for: r2v19, types: [yg0] */
    /* JADX WARN: Type inference failed for: r2v20, types: [yg0] */
    /* JADX WARN: Type inference failed for: r2v3, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r2v5, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r2v6, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r2v7, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r2v8, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r2v9, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r3v12, types: [int] */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v25 */
    /* JADX WARN: Type inference failed for: r6v0, types: [yg0[]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void v(boolean z) {
        VoIPService sharedInstance;
        byte[] bArr;
        ?? r6;
        Drawable[] drawableArr;
        boolean z2;
        in inVar;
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
            tk4.g(e, false);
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
                u24.k(emojifyForCall[i2]);
                q24 g = u24.g(emojifyForCall[i2]);
                if (g != null) {
                    g.setBounds(z3 ? 1 : 0, z3 ? 1 : 0, cn.M(40.0f), cn.M(40.0f));
                    g.b();
                    int[] iArr = new int[1];
                    TextPaint textPaint = new TextPaint(1);
                    textPaint.setTextSize(cn.M(28.0f));
                    CharSequence m = u24.m(emojifyForCall[i2], textPaint.getFontMetricsInt(), z3, iArr, z3 ? 1 : 0);
                    boolean z4 = m instanceof Spannable;
                    int i3 = this.a;
                    if (z4) {
                        Spannable spannable = (Spannable) m;
                        r24[] r24VarArr = (r24[]) spannable.getSpans(z3 ? 1 : 0, spannable.length(), r24.class);
                        co[] coVarArr = (co[]) spannable.getSpans(z3 ? 1 : 0, spannable.length(), co.class);
                        if (r24VarArr != null) {
                            if ((iArr[z3 ? 1 : 0] - r24VarArr.length) - (coVarArr == null ? z3 ? 1 : 0 : coVarArr.length) <= 0) {
                                int length = r24VarArr.length;
                                int i4 = z3 ? 1 : 0;
                                ?? r3 = z3;
                                while (i4 < length) {
                                    r24 r24Var = r24VarArr[i4];
                                    TLRPC.TL_inputStickerSetShortName tL_inputStickerSetShortName = new TLRPC.TL_inputStickerSetShortName();
                                    tL_inputStickerSetShortName.short_name = "StaticEmoji";
                                    TLRPC.TL_messages_stickerSet n0 = x57.e0(i3).n0(tL_inputStickerSetShortName, Integer.valueOf((int) r3), false, true, new fz9(this, (byte) 29));
                                    if (n0 != null) {
                                        String replace = r24Var.d.replace("️", "");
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
                                            if (TextUtils.equals(fi7.W(document, null, null).replace("️", ""), replace)) {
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
                            if ((drawable instanceof rn) && ((rn) drawable).h() == document.id) {
                                r0 = (rn) drawableArr[i2];
                            } else {
                                rn rnVar = new rn(21, i3, document);
                                drawableArr[i2] = rnVar;
                                r0 = rnVar;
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
                if (drawable2 instanceof q24) {
                    z2 = ((q24) drawable2).a();
                } else {
                    if ((drawable2 instanceof rn) && (inVar = ((rn) drawable2).k) != null) {
                        Drawable drawable3 = inVar.e0;
                        if (!(drawable3 instanceof q24) || ((q24) drawable3).a()) {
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
                            j19.u(r6[i8].animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f), m93.k, 250L);
                        }
                    }
                }
                this.R0.postDelayed(new c7d(this, (byte) 9), 1000L);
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
        d71 d71Var = this.O;
        if (i2 != i) {
            cn.P3(d71Var, i);
        } else {
            d71Var.setImageResource(i);
        }
        this.N = i;
    }

    public final void x() {
        this.n0.setColor(or2.p(-16777216, (int) (this.B0 * 102.0f * this.I0)));
        this.o0.setColor(or2.p(-16777216, (int) (127.5f * this.I0)));
        m7d m7dVar = this.s;
        if (m7dVar != null) {
            m7dVar.invalidate();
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
    /* JADX WARN: Removed duplicated region for block: B:274:0x0bd5  */
    /* JADX WARN: Removed duplicated region for block: B:281:0x0bf3  */
    /* JADX WARN: Removed duplicated region for block: B:289:0x0cba  */
    /* JADX WARN: Removed duplicated region for block: B:304:0x0d31  */
    /* JADX WARN: Removed duplicated region for block: B:309:0x0d4c A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:314:0x0d57  */
    /* JADX WARN: Removed duplicated region for block: B:317:0x0d5e  */
    /* JADX WARN: Removed duplicated region for block: B:322:0x0d8b  */
    /* JADX WARN: Removed duplicated region for block: B:325:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:326:0x0d70  */
    /* JADX WARN: Removed duplicated region for block: B:332:0x0c6a  */
    /* JADX WARN: Removed duplicated region for block: B:336:0x0be8  */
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
        z6d z6dVar;
        z6d z6dVar2;
        boolean z7;
        boolean z8;
        boolean z9;
        r9d r9dVar;
        VideoSink videoSink;
        boolean isMicMute;
        int i3;
        int remoteAudioState;
        int i4;
        int remoteVideoState;
        boolean z10;
        TL_phone.PhoneCall phoneCall;
        VoIPService.SharedUIParams sharedUIParams;
        m93 m93Var;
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
        if (this.J0 || this.H0) {
            return;
        }
        boolean z13 = true;
        boolean z14 = this.t0 != -1;
        VoIPServiceState sharedState = VoIPService.getSharedState();
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        int i5 = this.s0;
        TLRPC.User user = this.d;
        int i6 = 2;
        if (i5 == 1 || i5 == 2) {
            this.J.b(xo6.M0(2131742861, null), true, z14);
        } else {
            if (i5 != 3) {
                if (i5 == 4) {
                    this.J.b(xo6.M0(2131742850, null), false, z14);
                    VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                    String lastError = sharedInstance2 != null ? sharedInstance2.getLastError() : Instance.ERROR_UNKNOWN;
                    if (TextUtils.equals(lastError, Instance.ERROR_UNKNOWN)) {
                        cn.h3(new c7d(this, (byte) 2), 1000L);
                    } else if (TextUtils.equals(lastError, Instance.ERROR_INCOMPATIBLE)) {
                        p(cn.W2(xo6.a0("VoipPeerIncompatible", null, 2131742705, j03.m(0, user.first_name, user.last_name))));
                    } else if (TextUtils.equals(lastError, Instance.ERROR_PEER_OUTDATED)) {
                        if (this.X0) {
                            String a0 = xo6.a0("VoipPeerVideoOutdated", null, 2131742703, uwc.k(user, true));
                            boolean[] zArr = new boolean[1];
                            ab3 ab3Var = new ab3(0, null, this.b);
                            boolean[] zArr2 = new boolean[3];
                            ab3Var.V = xo6.M0(2131742850, null);
                            ab3Var.X = cn.W2(a0);
                            String M0 = xo6.M0(2131752532, null);
                            b7d b7dVar = new b7d(this, (byte) 1);
                            ab3Var.r0 = M0;
                            ab3Var.s0 = b7dVar;
                            String M02 = xo6.M0(2131742702, null);
                            l9a l9aVar = new l9a((Object) this, (Object) zArr, (byte) 27);
                            ab3Var.p0 = M02;
                            ab3Var.q0 = l9aVar;
                            ab3Var.show();
                            for (int i7 = 0; i7 < 3; i7++) {
                                if (zArr2[i7] && (textView = (TextView) ab3Var.d(-(i7 + 1))) != null) {
                                    n9c.X(textView, l8c.k7, ab3Var.m1);
                                }
                            }
                            ab3Var.setCanceledOnTouchOutside(true);
                            ab3Var.setOnDismissListener(new ch(this, zArr, (byte) 17));
                        } else {
                            p(cn.W2(xo6.a0("VoipPeerOutdated", null, 2131742704, uwc.k(user, true))));
                        }
                    } else if (TextUtils.equals(lastError, Instance.ERROR_PRIVACY)) {
                        p(cn.W2(xo6.a0(null, null, 2131752549, j03.m(0, user.first_name, user.last_name))));
                        el.i0(this.b, this.a, user.id);
                    } else if (TextUtils.equals(lastError, Instance.ERROR_AUDIO_IO)) {
                        p("Error initializing audio hardware");
                    } else if (TextUtils.equals(lastError, Instance.ERROR_LOCALIZED)) {
                        this.x0.b();
                    } else if (TextUtils.equals(lastError, Instance.ERROR_CONNECTION_SERVICE)) {
                        p(xo6.M0(2131742852, null));
                    } else {
                        cn.h3(new c7d(this, (byte) 1), 1000L);
                    }
                } else if (i5 != 5) {
                    switch (i5) {
                        case 11:
                            boolean z15 = sharedInstance != null && sharedInstance.hasRate();
                            this.h0.c();
                            if (!z15 || this.J0) {
                                cn.h3(new c7d(this, (byte) 0), 200L);
                                break;
                            } else {
                                if (this.A0) {
                                    int[] iArr = new int[2];
                                    int i8 = cn.q.x;
                                    this.n.getLocationOnScreen(iArr);
                                    int measuredWidth = ((i8 - iArr[0]) - ((this.n.getMeasuredWidth() - cn.M(52.0f)) / 2)) - cn.M(52.0f);
                                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.Y.getLayoutParams();
                                    marginLayoutParams.rightMargin = measuredWidth;
                                    marginLayoutParams.leftMargin = measuredWidth;
                                    this.Y.setTranslationY(iArr[1]);
                                    this.Y.setAlpha(1.0f);
                                    this.Y.setLayoutParams(marginLayoutParams);
                                    this.m0.animate().alpha(0.0f).setDuration(80L).start();
                                    cn.h3(new fxc(this, sharedInstance, (byte) 28), 2L);
                                    b = 0;
                                } else {
                                    this.m0.setVisibility(8);
                                    FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.Y.getLayoutParams();
                                    layoutParams.rightMargin = cn.M(18.0f);
                                    layoutParams.leftMargin = cn.M(18.0f);
                                    int M2 = cn.M(36.0f);
                                    layoutParams.bottomMargin = M2;
                                    WindowInsets windowInsets = this.u0;
                                    if (windowInsets != null) {
                                        layoutParams.bottomMargin = windowInsets.getSystemWindowInsetBottom() + M2;
                                    }
                                    layoutParams.gravity = 80;
                                    this.Y.setLayoutParams(layoutParams);
                                    this.Y.animate().alpha(1.0f).setDuration(250L).start();
                                    b = 0;
                                    this.Y.a(new a7d(this, sharedInstance, b), false);
                                }
                                this.U.setVisibility(b);
                                ir0 ir0Var = this.U;
                                b7d b7dVar2 = new b7d(this, b);
                                mk9[] mk9VarArr = (mk9[]) ir0Var.d;
                                ir0Var.e = b7dVar2;
                                wga wgaVar = (wga) ir0Var.c;
                                wgaVar.setVisibility(b);
                                ((FrameLayout) ir0Var.b).setVisibility(b);
                                AnimatorSet animatorSet = new AnimatorSet();
                                Property property = View.ALPHA;
                                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(wgaVar, (Property<wga, Float>) property, 0.0f, 1.0f);
                                Property property2 = View.SCALE_X;
                                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(wgaVar, (Property<wga, Float>) property2, 0.7f, 1.0f);
                                Property property3 = View.SCALE_Y;
                                ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(wgaVar, (Property<wga, Float>) property3, 0.7f, 1.0f);
                                float f4 = 0.0f;
                                Property property4 = View.TRANSLATION_Y;
                                animatorSet.playTogether(ofFloat, ofFloat2, ofFloat3, ObjectAnimator.ofFloat(wgaVar, (Property<wga, Float>) property4, cn.M(24.0f), 0.0f));
                                animatorSet.setInterpolator(m93.f);
                                animatorSet.setDuration(250L);
                                int i9 = 0;
                                while (i9 < mk9VarArr.length) {
                                    AnimatorSet animatorSet2 = new AnimatorSet();
                                    mk9VarArr[i9].setAlpha(f4);
                                    float[] fArr = new float[i6];
                                    // fill-array-data instruction
                                    fArr[0] = 0.0f;
                                    fArr[1] = 1.0f;
                                    ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(mk9VarArr[i9], (Property<mk9, Float>) property, fArr);
                                    float[] fArr2 = new float[i6];
                                    // fill-array-data instruction
                                    fArr2[0] = 0.3f;
                                    fArr2[1] = 1.0f;
                                    ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(mk9VarArr[i9], (Property<mk9, Float>) property2, fArr2);
                                    AnimatorSet animatorSet3 = animatorSet;
                                    float[] fArr3 = new float[i6];
                                    // fill-array-data instruction
                                    fArr3[0] = 0.3f;
                                    fArr3[1] = 1.0f;
                                    ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat(mk9VarArr[i9], (Property<mk9, Float>) property3, fArr3);
                                    mk9 mk9Var = mk9VarArr[i9];
                                    Property property5 = property3;
                                    float[] fArr4 = new float[i6];
                                    fArr4[0] = cn.M(30.0f);
                                    fArr4[1] = 0.0f;
                                    ObjectAnimator ofFloat7 = ObjectAnimator.ofFloat(mk9Var, (Property<mk9, Float>) property4, fArr4);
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
                                    m93 m93Var2 = m93.f;
                                    duration.setInterpolator(m93Var2).setListener(new yp4(this.S)).start();
                                    this.R.animate().scaleX(1.0f).scaleY(1.0f).translationY(0.0f).setInterpolator(m93Var2).setDuration(250L).start();
                                    this.V.animate().alpha(0.0f).scaleY(0.7f).scaleX(0.7f).translationY(-cn.M(120.0f)).setListener(new yp4(this.S)).setDuration(250L).setInterpolator(m93Var2).start();
                                }
                                for (yg0 yg0Var : this.Z) {
                                    yg0Var.animate().alpha(0.0f).scaleX(0.0f).scaleY(0.0f).setInterpolator(m93.f).setDuration(250L).start();
                                }
                                this.I.animate().alpha(0.0f).setDuration(70L).setListener(new h7d(this, (byte) 5)).start();
                                ViewPropertyAnimator alpha = this.O.animate().alpha(0.0f);
                                m93 m93Var3 = m93.f;
                                j19.u(alpha, m93Var3, 250L);
                                this.O.setVisibility(8);
                                this.J.d(false, true);
                                this.J.c(false);
                                s9d s9dVar = this.J.d;
                                s9dVar.n = true;
                                s9dVar.invalidate();
                                o06 o06Var = this.H;
                                o06Var.setShowWaves(false);
                                AnimatorSet animatorSet4 = o06Var.c;
                                if (animatorSet4 != null) {
                                    animatorSet4.cancel();
                                }
                                AnimatorSet animatorSet5 = new AnimatorSet();
                                o06Var.c = animatorSet5;
                                Property property6 = View.ALPHA;
                                float[] fArr5 = new float[i11];
                                fArr5[0] = o06Var.getAlpha();
                                fArr5[1] = 1.0f;
                                ObjectAnimator ofFloat8 = ObjectAnimator.ofFloat(o06Var, (Property<o06, Float>) property6, fArr5);
                                Property property7 = View.TRANSLATION_Y;
                                float[] fArr6 = new float[i11];
                                fArr6[0] = o06Var.getTranslationY();
                                fArr6[1] = -cn.M(24.0f);
                                ObjectAnimator ofFloat9 = ObjectAnimator.ofFloat(o06Var, (Property<o06, Float>) property7, fArr6);
                                Property property8 = View.SCALE_X;
                                float[] fArr7 = new float[3];
                                fArr7[0] = o06Var.getScaleX();
                                fArr7[1] = 0.9f;
                                fArr7[i11] = 1.0f;
                                ObjectAnimator ofFloat10 = ObjectAnimator.ofFloat(o06Var, (Property<o06, Float>) property8, fArr7);
                                Property property9 = View.SCALE_Y;
                                float[] fArr8 = new float[3];
                                fArr8[0] = o06Var.getScaleY();
                                fArr8[1] = 0.9f;
                                fArr8[i11] = 1.0f;
                                ObjectAnimator ofFloat11 = ObjectAnimator.ofFloat(o06Var, (Property<o06, Float>) property9, fArr8);
                                Animator[] animatorArr2 = new Animator[4];
                                animatorArr2[0] = ofFloat8;
                                animatorArr2[1] = ofFloat9;
                                animatorArr2[i11] = ofFloat10;
                                animatorArr2[3] = ofFloat11;
                                animatorSet5.playTogether(animatorArr2);
                                o06Var.c.setInterpolator(m93Var3);
                                o06Var.c.setDuration(300L);
                                o06Var.c.setStartDelay(250L);
                                o06Var.c.start();
                                u(true);
                                this.n.setVisibility(4);
                                this.d0.setAlpha(0.0f);
                                this.d0.setVisibility(8);
                                this.c0.setAlpha(0.0f);
                                this.c0.setVisibility(8);
                                l7d l7dVar = this.r0;
                                if (l7dVar != null) {
                                    l7dVar.a(false, false);
                                }
                                this.P0.animate().alpha(0.0f).setDuration(250L).start();
                                break;
                            }
                            break;
                        case 12:
                            if (this.t0 != 12) {
                                this.J.b(xo6.M0(2131742851, null), true, z14);
                                break;
                            }
                            break;
                        case 13:
                            this.J.b(xo6.M0(2131742660, null), true, z14);
                            break;
                        case 14:
                            this.J.b(xo6.M0(2131742688, null), true, z14);
                            break;
                        case 15:
                            this.i0.setRetryMod(false);
                            if (sharedState != null) {
                                if (sharedState.isConference()) {
                                    this.J.b(xo6.M0(2131742740, null), false, z14);
                                    this.i0.setTranslationY(0.0f);
                                } else if (sharedState.isCallingVideo()) {
                                    this.J.b(xo6.M0(2131742739, null), false, z14);
                                    this.i0.setTranslationY(-cn.M(60.0f));
                                }
                                z = false;
                                z2 = false;
                                break;
                            }
                            this.J.b(xo6.M0(2131742742, null), false, z14);
                            this.i0.setTranslationY(0.0f);
                            z = false;
                            z2 = false;
                        case 16:
                            if (this.t0 != 16) {
                                this.J.b(xo6.M0(2131742687, null), true, z14);
                                break;
                            }
                            break;
                        case 17:
                            this.J.b(xo6.M0(2131742934, null), false, z14);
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
                        r9d r9dVar2 = this.g0;
                        if (z14) {
                            r9dVar2.animate().alpha(f3).setDuration(250L).start();
                        } else {
                            r9dVar2.animate().cancel();
                            this.g0.setAlpha(f3);
                        }
                        if (!this.g0.d.c.S && !this.L0) {
                            i = 0;
                            this.p0 = false;
                            if (!this.q0 || this.p0) {
                                this.w.setVisibility(4);
                            } else {
                                this.w.setVisibility(i);
                                r9d r9dVar3 = this.g0;
                                if (z14) {
                                    r9dVar3.animate().alpha(0.0f).setDuration(250L).start();
                                } else {
                                    r9dVar3.animate().cancel();
                                    this.g0.setAlpha(0.0f);
                                }
                            }
                            z3 = this.q0;
                            if (z3 || !this.p0) {
                                this.K0 = false;
                            }
                            z4 = (z3 || !this.K0 || cn.J1(this.b)) ? false : true;
                            o(z14, z16);
                            M = this.H.getTag() != null ? 0 : cn.M(135.0f) + cn.M(12.0f);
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
                                    this.i0.animate().setListener(new h7d(this, (byte) 9)).alpha(0.0f);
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
                                cn.h3(this.V0, 3000L);
                                this.U0 = true;
                            }
                            int i12 = this.s0;
                            boolean z17 = i12 == 11 && this.A0;
                            boolean z18 = (!z13 || i12 == 16 || i12 == 11 || i12 == 12 || i12 == 14 || i12 == 6 || !this.A0 || sharedInstance == null || (phoneCall2 = sharedInstance.privateCall) == null || !phoneCall2.conference_supported) ? false : true;
                            ImageView imageView = this.L;
                            if (z14) {
                                imageView.setVisibility(z17 ? 0 : 8);
                                this.L.setAlpha(z17 ? 1.0f : 0.0f);
                                this.M.setVisibility(z18 ? 0 : 8);
                                this.M.setAlpha(z18 ? 1.0f : 0.0f);
                                this.P0.setTranslationY((-cn.M(16.0f)) - (this.A0 ? cn.M(80.0f) : 0));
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
                                this.P0.animate().translationY((-cn.M(16.0f)) - (this.A0 ? cn.M(80.0f) : 0)).setDuration(150L).setInterpolator(m93.f).start();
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
                                M += cn.M(24.0f);
                                layout = this.X.getLayout();
                                if (layout != null && (lineCount = layout.getLineCount()) > 2) {
                                    M = ds1.i(lineCount, 2, cn.M(20.0f), M);
                                }
                            }
                            if (this.s0 == 11 && !this.q0 && !this.p0) {
                                M -= cn.M(24.0f);
                            }
                            if (!this.q0 || this.p0) {
                                M -= cn.M(60.0f);
                            }
                            if (z14) {
                                z6 = z16;
                                this.b0.setTranslationY(M);
                            } else {
                                if (this.F0 && (this.q0 || this.p0)) {
                                    ViewPropertyAnimator duration2 = this.b0.animate().setStartDelay(0L).alpha(0.0f).setDuration(150L);
                                    m93 m93Var4 = m93.f;
                                    duration2.setInterpolator(m93Var4).start();
                                    m93Var = m93Var4;
                                    z6 = z16;
                                } else {
                                    z6 = z16;
                                    ViewPropertyAnimator duration3 = this.b0.animate().setStartDelay(250L).alpha(1.0f).setDuration(150L);
                                    m93Var = m93.f;
                                    duration3.setInterpolator(m93Var).start();
                                }
                                if (M != this.y0) {
                                    this.b0.animate().setStartDelay(this.s0 == 11 ? 250L : 0L).translationY(M).setDuration(200L).setInterpolator(m93Var).start();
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
                                p9d p9dVar = (!this.q0 || sharedInstance.isScreencast()) ? null : this.h0.d;
                                if (!this.o1 || (r9dVar = this.n1) == null) {
                                    if (z4) {
                                        videoSink = this.f0;
                                        sharedInstance.setSinks(p9dVar, videoSink);
                                        if (z14) {
                                            f8d f8dVar = this.P0;
                                            f8dVar.f = false;
                                            if (!f8dVar.e && f8dVar.getParent() != null) {
                                                TransitionManager.beginDelayedTransition(f8dVar, f8dVar.d);
                                            }
                                        }
                                        isMicMute = sharedInstance.isMicMute();
                                        f8d f8dVar2 = this.P0;
                                        if (isMicMute) {
                                            f8dVar2.c("self-muted");
                                        } else {
                                            f8dVar2.a(R.drawable.calls_mute_mini, xo6.M0(2131742728, null), "self-muted");
                                        }
                                        if ((!this.q0 || this.p0) && (((i3 = this.s0) == 3 || i3 == 5) && sharedInstance.getCallDuration() > 500)) {
                                            remoteAudioState = sharedInstance.getRemoteAudioState();
                                            f8d f8dVar3 = this.P0;
                                            if (remoteAudioState != 0) {
                                                i4 = 1;
                                                f8dVar3.a(R.drawable.calls_mute_mini, xo6.a0("VoipUserMicrophoneIsOff", null, 2131742669, f8dVar3.b(uwc.k(user, true))), "muted");
                                            } else {
                                                i4 = 1;
                                                f8dVar3.c("muted");
                                            }
                                            remoteVideoState = sharedInstance.getRemoteVideoState();
                                            f8d f8dVar4 = this.P0;
                                            if (remoteVideoState != 0) {
                                                Object[] objArr = new Object[i4];
                                                objArr[0] = f8dVar4.b(uwc.k(user, i4));
                                                f8dVar4.a(R.drawable.calls_camera_mini, xo6.a0("VoipUserCameraIsOff", null, 2131742670, objArr), MediaStreamTrack.VIDEO_TRACK_KIND);
                                            } else {
                                                f8dVar4.c(MediaStreamTrack.VIDEO_TRACK_KIND);
                                            }
                                        } else {
                                            int remoteAudioState2 = sharedInstance.getRemoteAudioState();
                                            f8d f8dVar5 = this.P0;
                                            if (remoteAudioState2 == 0) {
                                                f8dVar5.a(R.drawable.calls_mute_mini, xo6.a0("VoipUserMicrophoneIsOff", null, 2131742669, f8dVar5.b(uwc.k(user, true))), "muted");
                                            } else {
                                                f8dVar5.c("muted");
                                            }
                                            this.P0.c(MediaStreamTrack.VIDEO_TRACK_KIND);
                                        }
                                        if (this.P0.getChildCount() == 0 && this.p0 && (phoneCall = sharedInstance.privateCall) != null && !phoneCall.video) {
                                            sharedUIParams = sharedInstance.sharedUIParams;
                                            if (!sharedUIParams.tapToVideoTooltipWasShowed) {
                                                sharedUIParams.tapToVideoTooltipWasShowed = true;
                                                this.Q0.setTranslationY(-((this.s.getMeasuredHeight() - this.m0.getY()) + cn.M(6.0f)));
                                                this.Q0.q(0.0f, this.f.getX() + this.m0.getX() + cn.M(14.0f));
                                                this.Q0.y();
                                                z10 = true;
                                                if (z14) {
                                                    f8d f8dVar6 = this.P0;
                                                    if (f8dVar6.f) {
                                                        f8dVar6.e = z10;
                                                        cn.h3(new bpc(f8dVar6, (byte) 29), 700L);
                                                    }
                                                    f8dVar6.f = false;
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
                                        r9dVar = this.g0;
                                    }
                                }
                                videoSink = r9dVar.d;
                                sharedInstance.setSinks(p9dVar, videoSink);
                                if (z14) {
                                }
                                isMicMute = sharedInstance.isMicMute();
                                f8d f8dVar22 = this.P0;
                                if (isMicMute) {
                                }
                                if (this.q0) {
                                }
                                remoteAudioState = sharedInstance.getRemoteAudioState();
                                f8d f8dVar32 = this.P0;
                                if (remoteAudioState != 0) {
                                }
                                remoteVideoState = sharedInstance.getRemoteVideoState();
                                f8d f8dVar42 = this.P0;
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
                            z6dVar = this.d0;
                            if (z6dVar.getParent() == null && z14) {
                                z6dVar.a0 = childsHight;
                            } else {
                                z6dVar.a0 = childsHight;
                            }
                            z6dVar2 = this.c0;
                            if (z6dVar2.getParent() == null && z14) {
                                z6dVar2.a0 = childsHight;
                            } else {
                                z6dVar2.a0 = childsHight;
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
                            z6d z6dVar3 = this.d0;
                            if (z4) {
                                if (z6dVar3.getTag() != null) {
                                    this.d0.setIsActive(false);
                                    this.d0.animate().alpha(0.0f).scaleX(0.5f).scaleY(0.5f).setListener(new h7d(this, (byte) 6)).setDuration(150L).setInterpolator(m93.f).start();
                                    this.d0.setTag(null);
                                }
                            } else if (z6dVar3.getTag() == null) {
                                this.d0.setIsActive(z7);
                                if (this.d0.getVisibility() != 0) {
                                    this.d0.setVisibility(0);
                                    this.d0.setAlpha(0.0f);
                                    this.d0.setScaleX(0.5f);
                                    this.d0.setScaleY(0.5f);
                                }
                                this.d0.animate().setListener(null).cancel();
                                z6d z6dVar4 = this.d0;
                                z6dVar4.g0 = true;
                                z6dVar4.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).setInterpolator(m93.f).setStartDelay(150L).withEndAction(new c7d(this, (byte) 3)).start();
                                this.d0.setTag(1);
                            }
                            this.c0.a();
                            this.d0.a();
                            w();
                            if (this.s0 == 3) {
                                dad dadVar = this.x;
                                if (dadVar.O && !dadVar.H) {
                                    dadVar.H = true;
                                    int M3 = cn.M(12.0f);
                                    dadVar.J = M3;
                                    ValueAnimator ofInt = ValueAnimator.ofInt(0, M3);
                                    dadVar.c = ofInt;
                                    ofInt.addUpdateListener(new cad(dadVar, (byte) 0));
                                    dadVar.c.setInterpolator(m93.g);
                                    dadVar.c.setDuration(200L);
                                    dadVar.c.start();
                                }
                                this.H.a();
                                int i14 = this.w.c0;
                                if (i14 != 2 && i14 != 3) {
                                    int[] iArr2 = new int[2];
                                    this.H.getLocationOnScreen(iArr2);
                                    z8 = true;
                                    this.w.b(cn.M(106.0f) + iArr2[0], cn.M(106.0f) + iArr2[1], this.t0 != -1);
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
                                    c7d c7dVar = this.W0;
                                    cn.r(c7dVar);
                                    if (this.s0 == 3) {
                                        cn.h3(c7dVar, 10000L);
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
                            c7d c7dVar2 = this.W0;
                            cn.r(c7dVar2);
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
                        cn.h3(this.V0, 3000L);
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
                        M += cn.M(24.0f);
                        layout = this.X.getLayout();
                        if (layout != null) {
                            M = ds1.i(lineCount, 2, cn.M(20.0f), M);
                        }
                    }
                    if (this.s0 == 11) {
                        M -= cn.M(24.0f);
                    }
                    if (!this.q0) {
                    }
                    M -= cn.M(60.0f);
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
                    z6dVar = this.d0;
                    if (z6dVar.getParent() == null) {
                    }
                    z6dVar.a0 = childsHight;
                    z6dVar2 = this.c0;
                    if (z6dVar2.getParent() == null) {
                    }
                    z6dVar2.a0 = childsHight;
                    this.c0.setUiVisible(this.A0);
                    this.d0.setUiVisible(this.A0);
                    if (this.q0) {
                    }
                    z6d z6dVar32 = this.d0;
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
                    c7d c7dVar22 = this.W0;
                    cn.r(c7dVar22);
                    if (this.s0 == 3) {
                    }
                }
            }
            v(z14);
            if (this.s0 == 5) {
                z = this.v0;
                if (!z && this.t0 != 5) {
                    this.J.b(xo6.M0(2131742861, null), true, z14);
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

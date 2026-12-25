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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class h6d implements VoIPService.StateListener, r28 {
    public static h6d p1;
    public boolean C0;
    public AnimatorSet D0;
    public boolean E0;
    public boolean F0;
    public boolean G0;
    public k06 H;
    public boolean H0;
    public TextView I;
    public float I0;
    public b8d J;
    public boolean J0;
    public g6d K;
    public boolean K0;
    public ImageView L;
    public boolean L0;
    public ImageView M;
    public boolean M0;
    public int N;
    public long N0;
    public b71 O;
    public int P;
    public v6d P0;
    public svc Q;
    public v8d Q0;
    public r7c R;
    public v8d R0;
    public FrameLayout S;
    public ValueAnimator S0;
    public w8 T;
    public hr0 U;
    public boolean U0;
    public h7 V;
    public TextView W;
    public zz0 X;
    public boolean X0;
    public ta4 Y;
    public float Y0;
    public float Z0;
    public final int a;
    public float a1;
    public Activity b;
    public d6d b0;
    public float b1;
    public final TLRPC.User c;
    public o5d c0;
    public float c1;
    public final TLRPC.User d;
    public o5d d0;
    public boolean d1;
    public c9d e;
    public boolean e0;
    public float e1;
    public c9d f;
    public g6c f0;
    public float f1;
    public f8d g0;
    public int g1;
    public c9d h;
    public f8d h0;
    public int h1;
    public o4 i0;
    public boolean j0;
    public boolean j1;
    public View k0;
    public boolean k1;
    public View l0;
    public ValueAnimator l1;
    public e5d m0;
    public boolean m1;
    public e6d n;
    public f8d n1;
    public boolean o1;
    public boolean p0;
    public boolean q0;
    public b6d r0;
    public c6d s;
    public int s0;
    public int t0;
    public WindowInsets u0;
    public boolean v0;
    public u8d w;
    public float w0;
    public r8d x;
    public a6d x0;
    public w8d y;
    public int y0;
    public AccessibilityManager z0;
    public final d5d r = new d5d();
    public final yg0[] Z = new yg0[4];
    public final Drawable[] a0 = new Drawable[4];
    public final Paint n0 = new Paint();
    public final Paint o0 = new Paint();
    public boolean A0 = true;
    public float B0 = 1.0f;
    public final rp O0 = new rp((int[]) null);
    public final grb T0 = new grb(this, 24);
    public final r5d V0 = new r5d(this, 12);
    public final r5d W0 = new r5d(this, 13);
    public float i1 = 1.0f;

    public h6d(int i) {
        this.a = i;
        this.c = cq7.w1(i).b2(Long.valueOf(yuc.h(i).e()));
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
        v28.e().b(this, v28.X4);
        v28.f(i).b(this, v28.V4);
        v28.e().b(this, v28.r4);
        v28.e().b(this, v28.F2);
        v28.e().b(this, v28.P5);
    }

    public static void h(int[] iArr, int i) {
        h6d h6dVar = p1;
        if (h6dVar != null) {
            if (i == 101) {
                if (VoIPService.getSharedState() == null) {
                    h6dVar.x0.b();
                    return;
                }
                if (iArr.length > 0 && iArr[0] == 0) {
                    h6dVar.i(new ebb((byte) 11));
                } else if (!h6dVar.b.shouldShowRequestPermissionRationale("android.permission.RECORD_AUDIO")) {
                    if (VoIPService.getSharedState() != null) {
                        VoIPService.getSharedState().declineIncomingCall();
                    }
                    t6d.h(h6dVar.b, new r5d(h6dVar, (byte) 4), i);
                    return;
                }
            }
            if (i == 102) {
                if (VoIPService.getSharedState() == null) {
                    h6dVar.x0.b();
                } else {
                    if (iArr.length <= 0 || iArr[0] != 0) {
                        return;
                    }
                    h6dVar.t();
                }
            }
        }
    }

    public static void n(Activity activity, int i) {
        int size;
        h6d h6dVar = p1;
        if (h6dVar != null && h6dVar.x0.getParent() == null) {
            h6d h6dVar2 = p1;
            if (h6dVar2 != null) {
                h6dVar2.g0.d.e();
                p1.h0.d.e();
                p1.f0.e();
                a6d a6dVar = p1.x0;
                if (a6dVar != null) {
                    a6dVar.d();
                }
                p1.b();
            }
            p1 = null;
        }
        if (p1 != null || activity.isFinishing()) {
            return;
        }
        boolean z = z6d.d() != null;
        if (VoIPService.getSharedState() == null || VoIPService.getSharedState().getUser() == null) {
            return;
        }
        h6d h6dVar3 = new h6d(i);
        h6dVar3.b = activity;
        p1 = h6dVar3;
        a6d a6dVar2 = new a6d(activity, !z, h6dVar3);
        p1.M0 = ((KeyguardManager) activity.getSystemService("keyguard")).inKeyguardRestrictedInputMode();
        ((PowerManager) activity.getSystemService("power")).isInteractive();
        p1.getClass();
        a6dVar2.setLockOnScreen(p1.M0);
        h6dVar3.x0 = a6dVar2;
        q5d q5dVar = new q5d(h6dVar3, (byte) 3);
        WeakHashMap weakHashMap = b3d.a;
        t2d.i(a6dVar2, q5dVar);
        ((WindowManager) activity.getSystemService("window")).addView(a6dVar2, o8d.a());
        h6dVar3.w0 = ViewConfiguration.get(activity).getScaledTouchSlop();
        h6dVar3.z0 = (AccessibilityManager) activity.getSystemService(AccessibilityManager.class);
        c6d c6dVar = new c6d(h6dVar3, activity);
        c6dVar.setClipToPadding(false);
        c6dVar.setClipChildren(false);
        c6dVar.setBackgroundColor(-16777216);
        h6dVar3.x();
        h6dVar3.s = c6dVar;
        VoIPServiceState sharedState = VoIPService.getSharedState();
        boolean z2 = sharedState != null && sharedState.isConference();
        d5d d5dVar = h6dVar3.r;
        h6dVar3.w = new u8d(activity, z2, d5dVar);
        f8d f8dVar = new f8d(activity, false, true, false, false);
        h6dVar3.g0 = f8dVar;
        RendererCommon.ScalingType scalingType = RendererCommon.ScalingType.SCALE_ASPECT_FIT;
        f8dVar.d.setScalingType(scalingType);
        h6dVar3.g0.d.setEnableHardwareScaler(true);
        h6dVar3.g0.d.setRotateTextureWithScreen(true);
        h6dVar3.g0.e0 = (byte) 1;
        c6dVar.addView(h6dVar3.w, eff.c(-1.0f, -1));
        TLRPC.User user = h6dVar3.d;
        r8d r8dVar = new r8d(activity, user, d5dVar);
        h6dVar3.x = r8dVar;
        c6dVar.addView(r8dVar, eff.c(-1.0f, -1));
        w8d w8dVar = new w8d(activity);
        byte b = 2;
        if (ml6.e(512)) {
            int i2 = d7c.a;
            Calendar calendar = Calendar.getInstance();
            calendar.setTimeInMillis(System.currentTimeMillis());
            int i3 = calendar.get(2);
            int i4 = calendar.get(5);
            calendar.get(12);
            calendar.get(11);
            if ((i3 == 11 && i4 >= 24 && i4 <= 31) || (i3 == 0 && i4 == 1)) {
                w8dVar.a = new i6b(0);
            }
        }
        h6dVar3.y = w8dVar;
        c6dVar.addView(w8dVar, eff.c(220.0f, -1));
        c6dVar.addView(h6dVar3.g0);
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        new sg0(orientation, new int[]{-14994098, -14328963}).f(wvd.a1(1), new h9c(h6dVar3, (byte) 1), 0L);
        o5d o5dVar = new o5d(activity);
        h6dVar3.c0 = o5dVar;
        o5dVar.setDelegate(new q5d(h6dVar3, b));
        h6dVar3.c0.d(1.0f, 1.0f);
        h6dVar3.e0 = true;
        f8d f8dVar2 = new f8d(activity, true, false);
        h6dVar3.h0 = f8dVar2;
        f8dVar2.d.setIsCamera(true);
        h6dVar3.h0.d.setUseCameraRotation(true);
        h6dVar3.c0.setOnTapListener(new s5d(h6dVar3, (byte) 1));
        h6dVar3.h0.d.setMirror(true);
        h6dVar3.c0.addView(h6dVar3.h0);
        o5d o5dVar2 = new o5d(activity);
        h6dVar3.d0 = o5dVar2;
        o5dVar2.W = true;
        o5dVar2.c(true, false);
        g6c g6cVar = new g6c(activity);
        h6dVar3.f0 = g6cVar;
        g6cVar.setEnableHardwareScaler(true);
        h6dVar3.f0.setIsCamera(false);
        h6dVar3.f0.setFpsReduction(30.0f);
        h6dVar3.f0.setScalingType(scalingType);
        h6dVar3.d0.addView(h6dVar3.f0, eff.e(-1, -2, 17));
        h6dVar3.d0.setOnTapListener(new s5d(h6dVar3, b));
        h6dVar3.d0.setVisibility(8);
        c6dVar.addView(h6dVar3.c0, eff.c(-2.0f, -2));
        c6dVar.addView(h6dVar3.d0);
        View view = new View(activity);
        h6dVar3.k0 = view;
        view.setBackground(new GradientDrawable(orientation, new int[]{0, mr2.p(-16777216, v28.K1)}));
        c6dVar.addView(h6dVar3.k0, eff.e(-1, v28.p2, 80));
        View view2 = new View(activity);
        h6dVar3.l0 = view2;
        view2.setBackground(new GradientDrawable(orientation, new int[]{mr2.p(-16777216, v28.m1), 0}));
        c6dVar.addView(h6dVar3.l0, eff.e(-1, v28.p2, 48));
        r7c r7cVar = new r7c((byte) 22, activity, h6dVar3);
        h6dVar3.R = r7cVar;
        r7cVar.setOrientation(0);
        h6dVar3.R.setPadding(0, 0, 0, cn.M(30.0f));
        h6dVar3.R.setClipToPadding(false);
        h6dVar3.R.setContentDescription(uo6.M0(2131742747, null));
        h6dVar3.R.setOnClickListener(new s5d(h6dVar3, (byte) 3));
        h6dVar3.T = new w8(activity, d5dVar);
        FrameLayout frameLayout = new FrameLayout(activity);
        h6dVar3.S = frameLayout;
        frameLayout.addView(h6dVar3.T, eff.d(-2, -2.0f, 3, 0.0f, 16.0f, 0.0f, 0.0f));
        h6dVar3.S.setVisibility(8);
        h6dVar3.S.setOnClickListener(new s5d(h6dVar3, (byte) 4));
        h7 h7Var = new h7(activity, d5dVar);
        h6dVar3.V = h7Var;
        h7Var.setOrientation(1);
        TextView textView = new TextView(activity);
        h6dVar3.W = textView;
        textView.setText(uo6.M0(2131742936, null));
        h6dVar3.W.setTextSize(1, 15.0f);
        h6dVar3.W.setTypeface(cn.o());
        h6dVar3.W.setTextColor(-1);
        h6dVar3.W.setGravity(17);
        zz0 zz0Var = new zz0((byte) 9, activity, h6dVar3);
        h6dVar3.X = zz0Var;
        zz0Var.setTextSize(1, 15.0f);
        h6dVar3.X.setTextColor(-1);
        h6dVar3.X.setGravity(17);
        h6dVar3.X.setText(uo6.a0("CallEmojiKeyTooltip", null, 2131752570, TextUtils.ellipsize(lvc.k(user, true), h6dVar3.X.getPaint(), cn.M(300.0f), TextUtils.TruncateAt.END)));
        h6dVar3.V.setVisibility(8);
        h6dVar3.V.addView(h6dVar3.W);
        h6dVar3.V.addView(h6dVar3.X, eff.k(0.0f, 8.0f, 0.0f, 0.0f, -2, -2));
        h6dVar3.V.setPadding(cn.M(18.0f), cn.M(80.0f), cn.M(18.0f), cn.M(18.0f));
        int i5 = 0;
        while (i5 < 4) {
            yg0 yg0Var = new yg0(activity);
            yg0[] yg0VarArr = h6dVar3.Z;
            yg0VarArr[i5] = yg0Var;
            yg0VarArr[i5].getImageReceiver().V0 = true;
            h6dVar3.R.addView(yg0VarArr[i5], eff.k(i5 == 0 ? 0.0f : 6.0f, 0.0f, 0.0f, 0.0f, 25, 25));
            i5++;
        }
        d6d d6dVar = new d6d(h6dVar3, activity);
        h6dVar3.b0 = d6dVar;
        d6dVar.setOrientation(1);
        h6dVar3.b0.setFocusable(true);
        h6dVar3.b0.setFocusableInTouchMode(true);
        h6dVar3.H = new k06(activity);
        le0 le0Var = new le0((z6c) null);
        le0Var.q(user);
        k06 k06Var = h6dVar3.H;
        int i6 = h6dVar3.a;
        k06Var.b.m(tz5.m(i6, 0, user), null, le0Var, user);
        h6dVar3.H.setRoundRadius(cn.M(135.0f) / 2);
        TextView textView2 = new TextView(activity);
        h6dVar3.I = textView2;
        textView2.setTextSize(1, 28.0f);
        h6dVar3.I.setText(s24.m(h03.m(0, user.first_name, user.last_name), h6dVar3.I.getPaint().getFontMetricsInt(), false, null, 0));
        h6dVar3.I.setMaxLines(2);
        h6dVar3.I.setEllipsize(TextUtils.TruncateAt.END);
        h6dVar3.I.setTextColor(-1);
        h6dVar3.I.setGravity(1);
        h6dVar3.I.setImportantForAccessibility(2);
        h6dVar3.b0.addView(h6dVar3.I, eff.t(-2, -2, 1, 8, 0, 8, 6));
        b8d b8dVar = new b8d(activity);
        b8dVar.a = new TextView[2];
        int i7 = 0;
        for (int i8 = 2; i7 < i8; i8 = 2) {
            b8dVar.a[i7] = new TextView(activity);
            b8dVar.a[i7].setTextSize(1, 15.0f);
            b8dVar.a[i7].setTextColor(-1);
            b8dVar.a[i7].setGravity(1);
            b8dVar.addView(b8dVar.a[i7]);
            i7++;
        }
        FrameLayout frameLayout2 = new FrameLayout(activity);
        b8dVar.c = frameLayout2;
        i49 i49Var = new i49(b8dVar, activity, d5dVar);
        i49Var.setTextSize(1, 15.0f);
        i49Var.setTextColor(-1);
        i49Var.setGravity(1);
        i49Var.setPadding(cn.M(12.0f), cn.M(2.0f), cn.M(12.0f), cn.M(2.0f));
        i49Var.setText(uo6.M0(2131742662, null));
        frameLayout2.addView(i49Var, eff.d(-2, -2.0f, 1, 0.0f, 0.0f, 0.0f, 0.0f));
        frameLayout2.setVisibility(8);
        b8dVar.addView(frameLayout2, eff.d(-1, -2.0f, 0, 0.0f, 44.0f, 0.0f, 0.0f));
        TextView textView3 = new TextView(activity);
        b8dVar.b = textView3;
        textView3.setTextSize(1, 15.0f);
        textView3.setTextColor(-1);
        textView3.setGravity(1);
        b8dVar.addView(textView3, eff.d(-1, -2.0f, 0, 0.0f, 22.0f, 0.0f, 0.0f));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(uo6.M0(2131742698, null));
        SpannableString spannableString = new SpannableString(".");
        spannableString.setSpan(new l5d(new View[]{textView3}), 0, 1, 33);
        spannableStringBuilder.append((CharSequence) spannableString);
        textView3.setText(spannableStringBuilder);
        textView3.setVisibility(8);
        g8d g8dVar = new g8d(activity);
        b8dVar.d = g8dVar;
        b8dVar.addView(g8dVar, eff.c(-2.0f, -1));
        h6dVar3.J = b8dVar;
        WeakHashMap weakHashMap2 = b3d.a;
        b8dVar.setImportantForAccessibility(4);
        h6dVar3.b0.addView(h6dVar3.J, eff.t(-2, -2, 1, 0, 0, 0, 6));
        if (sharedState != null && sharedState.getUser() != null && sharedState.isConference() && sharedState.getGroupCall() != null) {
            g6d g6dVar = new g6d(activity);
            h6dVar3.K = g6dVar;
            long j = sharedState.getUser().id;
            ArrayList<TLRPC.GroupCallParticipant> groupParticipants = sharedState.getGroupParticipants();
            int i9 = sharedState.getGroupCall().participants_count;
            if (groupParticipants != null) {
                size = groupParticipants.size();
            } else if (i9 <= 0) {
                g6dVar.setVisibility(8);
                h6dVar3.b0.addView(h6dVar3.K, eff.k(0.0f, 22.0f, 0.0f, 0.0f, -1, 30));
            } else {
                size = 0;
            }
            int max = Math.max(i9, size);
            int min = Math.min(3, groupParticipants == null ? 0 : groupParticipants.size());
            cf0 cf0Var = g6dVar.b;
            cf0Var.i(min);
            int i10 = 0;
            while (i10 < min) {
                cf0Var.j(i10, i6, cq7.w1(i6).f2(im3.n(groupParticipants.get(i10).peer)));
                i10++;
                j = j;
            }
            long j2 = j;
            cf0Var.a(false, true);
            if (max == 1 && (groupParticipants == null || groupParticipants.size() == 0 || (groupParticipants.size() == 1 && im3.n(groupParticipants.get(0).peer) == j2))) {
                g6dVar.setVisibility(8);
            } else {
                g6dVar.c = new t3c(uo6.H(',', "Participants", max), 14.0f, cn.o());
                g6dVar.setVisibility(0);
                g6dVar.invalidate();
            }
            h6dVar3.b0.addView(h6dVar3.K, eff.k(0.0f, 22.0f, 0.0f, 0.0f, -1, 30));
        }
        h6dVar3.b0.setClipChildren(false);
        h6dVar3.b0.setClipToPadding(false);
        h6dVar3.b0.setPadding(0, 0, 0, cn.M(15.0f));
        h6dVar3.Y = new ta4(activity);
        h6dVar3.U = new hr0(activity, d5dVar);
        h6dVar3.Y.setAlpha(0.0f);
        h6dVar3.U.setVisibility(8);
        c6dVar.addView(h6dVar3.H, eff.d(v28.h3, 204.0f, 1, 0.0f, 93.0f, 0.0f, 0.0f));
        c6dVar.addView(h6dVar3.b0, eff.d(-1, -2.0f, 0, 0.0f, 135.0f, 0.0f, 0.0f));
        c6dVar.addView(h6dVar3.S, eff.d(-2, -2.0f, 1, 0.0f, 0.0f, 0.0f, 0.0f));
        c6dVar.addView(h6dVar3.V, eff.d(v28.a5, -2.0f, 49, 0.0f, 118.0f, 0.0f, 0.0f));
        c6dVar.addView(h6dVar3.R, eff.d(-2, -2.0f, 1, 0.0f, 0.0f, 0.0f, 0.0f));
        c6dVar.addView(h6dVar3.Y, eff.d(-1, 52.0f, 5, 0.0f, 0.0f, 0.0f, 0.0f));
        c6dVar.addView(h6dVar3.U, eff.d(-1, -2.0f, 3, 0.0f, 380.0f, 0.0f, 0.0f));
        h6dVar3.m0 = new e5d(activity);
        h6dVar3.e = new c9d(activity, d5dVar);
        h6dVar3.f = new c9d(activity, d5dVar);
        h6dVar3.h = new c9d(activity, d5dVar);
        h6dVar3.n = new e6d(activity, 52.0f);
        h6dVar3.e.setTranslationY(cn.M(100.0f));
        h6dVar3.e.setScaleX(0.0f);
        h6dVar3.e.setScaleY(0.0f);
        h6dVar3.e.animate().setStartDelay(150L).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(250L).start();
        h6dVar3.f.setTranslationY(cn.M(100.0f));
        h6dVar3.f.setScaleX(0.0f);
        h6dVar3.f.setScaleY(0.0f);
        h6dVar3.f.animate().setStartDelay(166L).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(250L).start();
        h6dVar3.h.setTranslationY(cn.M(100.0f));
        h6dVar3.h.setScaleX(0.0f);
        h6dVar3.h.setScaleY(0.0f);
        h6dVar3.h.animate().setStartDelay(182L).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(250L).start();
        h6dVar3.n.setTranslationY(cn.M(100.0f));
        h6dVar3.n.setScaleX(0.0f);
        h6dVar3.n.setScaleY(0.0f);
        h6dVar3.n.animate().setStartDelay(198L).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(250L).start();
        h6dVar3.m0.addView(h6dVar3.e);
        h6dVar3.m0.addView(h6dVar3.f);
        h6dVar3.m0.addView(h6dVar3.h);
        h6dVar3.m0.addView(h6dVar3.n);
        o4 o4Var = new o4(activity);
        h6dVar3.i0 = o4Var;
        o4Var.setListener(new f6d(h6dVar3));
        h6dVar3.i0.setScaleX(1.15f);
        h6dVar3.i0.setScaleY(1.15f);
        c6dVar.addView(h6dVar3.m0, eff.e(-1, -2, 80));
        float f = cn.S1() ? 100 : 27;
        c6dVar.addView(h6dVar3.i0, eff.d(-1, 186.0f, 80, f, 0.0f, f, 0.0f));
        ImageView imageView = new ImageView(activity);
        h6dVar3.M = imageView;
        imageView.setBackground(d7c.d0(mr2.p(-1, 76), 1, -1));
        h6dVar3.M.setImageResource(R.drawable.msg_addcontact);
        h6dVar3.M.setPadding(cn.M(16.0f), cn.M(16.0f), cn.M(16.0f), cn.M(16.0f));
        c6dVar.addView(h6dVar3.M, eff.e(56, 56, 53));
        slf.a(h6dVar3.M);
        ImageView imageView2 = new ImageView(activity);
        h6dVar3.L = imageView2;
        imageView2.setBackground(d7c.d0(mr2.p(-1, 76), 1, -1));
        h6dVar3.L.setImageResource(R.drawable.msg_call_minimize_shadow);
        h6dVar3.L.setPadding(cn.M(16.0f), cn.M(16.0f), cn.M(16.0f), cn.M(16.0f));
        h6dVar3.L.setContentDescription(uo6.M0(2131753710, null));
        c6dVar.addView(h6dVar3.L, eff.e(56, 56, 51));
        slf.a(h6dVar3.L);
        byte b2 = 6;
        b71 b71Var = new b71(activity, b2);
        h6dVar3.O = b71Var;
        b71Var.setContentDescription(uo6.M0(2131742684, null));
        h6dVar3.O.setBackground(d7c.d0(mr2.p(-1, 76), 1, -1));
        h6dVar3.O.setPadding(cn.M(12.0f), cn.M(12.0f), cn.M(12.0f), cn.M(12.0f));
        c6dVar.addView(h6dVar3.O, eff.d(56, 56.0f, 53, 0.0f, 56.0f, 0.0f, 0.0f));
        h6dVar3.O.setAlpha(0.0f);
        h6dVar3.O.setOnClickListener(new s5d(h6dVar3, (byte) 5));
        h6dVar3.L.setOnClickListener(new s5d(h6dVar3, b2));
        h6dVar3.M.setOnClickListener(new i1c(h6dVar3, activity, (byte) 16));
        if (h6dVar3.x0.b) {
            h6dVar3.L.setVisibility(8);
            h6dVar3.M.setVisibility(8);
        }
        v6d v6dVar = new v6d(activity);
        v6dVar.a = new HashMap();
        v6dVar.b = new ArrayList();
        v6dVar.c = new ArrayList();
        TextPaint textPaint = new TextPaint();
        v6dVar.r = textPaint;
        v6dVar.setOrientation(1);
        v6dVar.n = d5dVar;
        TransitionSet transitionSet = new TransitionSet();
        v6dVar.d = transitionSet;
        byte b3 = 5;
        transitionSet.addTransition(new Fade(2).setDuration(150L)).addTransition(new ChangeBounds().setDuration(200L)).addTransition(new j7(b3).setDuration(200L));
        transitionSet.setOrdering(0);
        textPaint.setTextSize(cn.M(14.0f));
        h6dVar3.P0 = v6dVar;
        v6dVar.setGravity(80);
        h6dVar3.P0.setOnViewsUpdated(new r5d(h6dVar3, b3));
        c6dVar.addView(h6dVar3.P0, eff.d(-1, 200.0f, 80, 16.0f, 0.0f, 16.0f, 0.0f));
        v8d v8dVar = new v8d(activity, 3, d5dVar, true);
        v8dVar.r(true);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        v8dVar.O = alignment;
        v8dVar.d = -1L;
        v8dVar.u0 = new r5d(h6dVar3, b2);
        v8dVar.a0 = true;
        v8dVar.h = cn.M(320.0f);
        v8dVar.e = true;
        v8dVar.o(10.0f, 6.0f, 10.0f, 6.0f);
        v8dVar.s(8.0f);
        h6dVar3.Q0 = v8dVar;
        v8dVar.v(uo6.M0(2131743703, null));
        c6dVar.addView(h6dVar3.Q0, eff.d(-2, -2.0f, 80, 19.0f, 0.0f, 19.0f, 0.0f));
        v8d v8dVar2 = new v8d(activity, 1, d5dVar, false);
        v8dVar2.r(true);
        v8dVar2.O = alignment;
        v8dVar2.d = 4000L;
        v8dVar2.a0 = true;
        v8dVar2.h = cn.M(320.0f);
        v8dVar2.e = true;
        v8dVar2.o(10.0f, 6.0f, 10.0f, 6.0f);
        v8dVar2.s(8.0f);
        h6dVar3.R0 = v8dVar2;
        v8dVar2.v(uo6.M0(2131742747, null));
        c6dVar.addView(h6dVar3.R0, eff.d(-2, -2.0f, 1, 0.0f, 0.0f, 0.0f, 0.0f));
        h6dVar3.y();
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            if (!h6dVar3.X0) {
                TL_phone.PhoneCall phoneCall = sharedInstance.privateCall;
                h6dVar3.X0 = phoneCall != null && phoneCall.video;
            }
            h6dVar3.f();
        }
        a6dVar2.addView(c6dVar);
        if (z) {
            h6dVar3.I0 = 0.0f;
            h6dVar3.L0 = true;
            VoIPService sharedInstance2 = VoIPService.getSharedInstance();
            if (sharedInstance2 != null && sharedInstance2.getVideoState(false) == 2) {
                h6dVar3.g0.setStub(z6d.d().s);
                h6dVar3.h0.setStub(z6d.d().r);
            }
            h6dVar3.x0.setAlpha(0.0f);
            h6dVar3.y();
            h6dVar3.H0 = true;
            z6d.W = true;
            if (z6d.Y != null) {
                z6d.X.getClass();
                throw null;
            }
            h6dVar3.O0.d();
            cn.h3(new r5d(h6dVar3, (byte) 11), 32L);
        } else {
            h6dVar3.I0 = 1.0f;
            h6dVar3.x();
        }
        a7d.d();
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
        float f7 = z6d.d().d.x + z6d.d().I;
        float f8 = z6d.d().d.y + z6d.d().J;
        final float x = this.c0.getX();
        final float y = this.c0.getY();
        final float scaleX = this.c0.getScaleX();
        z6d.X.getClass();
        final float measuredWidth2 = f7 - ((this.g0.getMeasuredWidth() - (this.g0.getMeasuredWidth() * 0.25f)) / 2.0f);
        final float measuredHeight2 = f8 - ((this.g0.getMeasuredHeight() - (this.g0.getMeasuredHeight() * 0.25f)) / 2.0f);
        boolean z4 = this.p0;
        o5d o5dVar = this.c0;
        final float f9 = 0.0f;
        if (z4) {
            int measuredWidth3 = o5dVar.getMeasuredWidth();
            if (!this.q0 || measuredWidth3 == 0) {
                c = 0;
                f5 = 0.0f;
                measuredWidth = 1.0f;
                f6 = 1.0f;
                z3 = false;
            } else {
                f5 = (this.x0.getMeasuredWidth() / measuredWidth3) * 0.25f * 0.4f;
                c = 0;
                measuredWidth = bs1.f(z6d.d().f, 0.25f, 0.4f, (z6d.d().f * 0.25f) + (f7 - ((this.c0.getMeasuredWidth() - (this.c0.getMeasuredWidth() * f5)) / 2.0f))) - cn.M(4.0f);
                f6 = bs1.f(z6d.d().h, 0.25f, 0.4f, (z6d.d().h * 0.25f) + (f8 - ((this.c0.getMeasuredHeight() - (this.c0.getMeasuredHeight() * f5)) / 2.0f))) - cn.M(4.0f);
                z3 = true;
            }
            float f10 = f5;
            measuredHeight = f6;
            z2 = z3;
            f = f10;
        } else {
            c = 0;
            measuredWidth = f7 - ((o5dVar.getMeasuredWidth() - (this.c0.getMeasuredWidth() * 0.25f)) / 2.0f);
            measuredHeight = f8 - ((this.c0.getMeasuredHeight() - (this.c0.getMeasuredHeight() * 0.25f)) / 2.0f);
            f = 0.25f;
            z2 = true;
        }
        final float f11 = measuredWidth;
        final float M = this.p0 ? cn.M(4.0f) : 0.0f;
        final float M2 = (cn.M(4.0f) * 1.0f) / f;
        if (this.p0) {
            z6d.X.getClass();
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
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: v5d
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float f13 = 1.0f - floatValue;
                h6d h6dVar = h6d.this;
                h6dVar.I0 = f13;
                h6dVar.x();
                if (z2) {
                    float f14 = (f * floatValue) + (scaleX * f13);
                    h6dVar.c0.setScaleX(f14);
                    h6dVar.c0.setScaleY(f14);
                    h6dVar.c0.setTranslationX((f11 * floatValue) + (x * f13));
                    h6dVar.c0.setTranslationY((measuredHeight * floatValue) + (y * f13));
                    h6dVar.c0.setCornerRadius((M2 * floatValue) + (M * f13));
                    h6dVar.c0.setAlpha((f9 * floatValue) + (1.0f * f13));
                }
                float f15 = (f12 * floatValue) + (1.0f * f13);
                h6dVar.g0.setScaleX(f15);
                h6dVar.g0.setScaleY(f15);
                float f16 = 0.0f * f13;
                float f17 = (measuredWidth2 * floatValue) + f16;
                float f18 = (measuredHeight2 * floatValue) + f16;
                h6dVar.g0.setTranslationX(f17);
                h6dVar.g0.setTranslationY(f18);
                h6dVar.g0.setRoundCorners(((cn.M(4.0f) * floatValue) * 1.0f) / f15);
                if (!h6dVar.c0.T) {
                    h6dVar.h0.d(false, floatValue);
                }
                h6dVar.x0.invalidate();
            }
        });
        return ofFloat;
    }

    public final void b() {
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().unregisterStateListener(this);
        }
        v28.e().n(this, v28.X4);
        v28.f(this.a).n(this, v28.V4);
        v28.e().n(this, v28.r4);
        v28.e().n(this, v28.F2);
        v28.e().n(this, v28.P5);
        svc svcVar = this.Q;
        if (svcVar != null) {
            svcVar.dismiss();
            this.Q = null;
        }
    }

    public final void c(boolean z) {
        ValueAnimator ofFloat;
        if (this.E0 && this.F0 != z && this.A0) {
            this.F0 = z;
            r8d r8dVar = this.x;
            byte b = 1;
            if (r8dVar.O && z != r8dVar.I) {
                r8dVar.I = z;
                float[] fArr = {1.0f, 0.0f};
                if (z) {
                    // fill-array-data instruction
                    fArr[0] = 0.0f;
                    fArr[1] = 1.0f;
                    ofFloat = ValueAnimator.ofFloat(fArr);
                } else {
                    ofFloat = ValueAnimator.ofFloat(fArr);
                }
                r8dVar.c = ofFloat;
                ofFloat.addUpdateListener(new q8d(r8dVar, b));
                r8dVar.c.setInterpolator(k93.f);
                r8dVar.c.setDuration(200L);
                r8dVar.c.start();
            }
            if (z) {
                int i = xwa.b1;
                if (i < 2) {
                    xwa.b1 = i + 2;
                    SharedPreferences.Editor edit = cq7.g1().edit();
                    edit.putInt("callEncryptionHintDisplayedCount", xwa.b1);
                    edit.apply();
                }
                this.R0.f(true);
                cn.r(this.V0);
                this.U0 = false;
                if (this.H.getVisibility() == 0) {
                    this.H.animate().setStartDelay(0L).translationY(cn.M(48.0f)).scaleY(0.1f).scaleX(0.1f).alpha(0.0f).setDuration(200L).setInterpolator(k93.f).start();
                }
                this.S.animate().setListener(null).cancel();
                this.S.setVisibility(0);
                this.S.setAlpha(0.0f);
                this.S.setScaleX(0.3f);
                this.S.setScaleY(0.3f);
                this.S.animate().alpha(1.0f).scaleY(1.0f).scaleX(1.0f).setDuration(340L).setInterpolator(k93.g).start();
                ViewPropertyAnimator translationY = this.R.animate().scaleX(1.72f).scaleY(1.72f).translationY(cn.M(140.0f));
                k93 k93Var = k93.f;
                k09.u(translationY, k93Var, 400L);
                this.V.animate().setListener(null).cancel();
                this.V.setVisibility(0);
                this.V.setTranslationY(-cn.M(120.0f));
                this.V.setScaleX(0.7f);
                this.V.setScaleY(0.7f);
                this.V.setAlpha(0.0f);
                this.V.animate().alpha(1.0f).translationY(0.0f).scaleX(1.0f).scaleY(1.0f).setDuration(400L).setListener(new w5d(this, (byte) 3)).setInterpolator(k93Var).start();
            } else {
                if (this.H.getVisibility() == 0) {
                    this.H.animate().setStartDelay(50L).translationY(0.0f).scaleX(1.0f).scaleY(1.0f).alpha(1.0f).setDuration(250L).setInterpolator(k93.f).start();
                }
                this.S.animate().setListener(null).cancel();
                ViewPropertyAnimator duration = this.S.animate().alpha(0.0f).scaleY(0.3f).scaleX(0.3f).setDuration(230L);
                k93 k93Var2 = k93.f;
                duration.setInterpolator(k93Var2).setListener(new wp4(this.S)).start();
                this.R.animate().scaleX(1.0f).scaleY(1.0f).translationY(0.0f).setInterpolator(k93Var2).setDuration(280L).start();
                this.V.animate().setListener(null).cancel();
                this.V.animate().alpha(0.0f).scaleY(0.7f).scaleX(0.7f).translationY(-cn.M(120.0f)).setListener(new w5d(this, (byte) 4)).setDuration(250L).setInterpolator(k93Var2).start();
            }
            this.t0 = this.s0;
            y();
        }
    }

    public final void d() {
        this.x0.b();
    }

    @Override // r28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v28.V4) {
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
        if (i == v28.r4) {
            v(true);
            return;
        }
        if (i == v28.F2) {
            this.x0.b();
            return;
        }
        if (i == v28.X4) {
            this.H.setAmplitude(((Float) objArr[0]).floatValue() * 15.0f);
            return;
        }
        if (i == v28.P5) {
            boolean booleanValue = ((Boolean) objArr[0]).booleanValue();
            this.j0 = booleanValue;
            if (booleanValue) {
                this.H.b(true, true);
            }
        }
    }

    public final void e() {
        h6d h6dVar;
        byte b = 0;
        if (this.j1) {
            this.j1 = false;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
            this.l1 = ofFloat;
            h6dVar = this;
            ofFloat.addUpdateListener(new h25(h6dVar, this.i1, this.b1, this.c1, (byte) 2));
            h6dVar.l1.addListener(new w5d(h6dVar, b));
            h6dVar.l1.setDuration(350L);
            h6dVar.l1.setInterpolator(k93.f);
            h6dVar.l1.start();
        } else {
            h6dVar = this;
        }
        h6dVar.k1 = false;
        h6dVar.d1 = false;
    }

    public final void f() {
        this.h0.d.b(VideoCapturerDevice.getEglBase().getEglBaseContext(), new x5d(this));
        this.g0.d.c(VideoCapturerDevice.getEglBase().getEglBaseContext(), new y5d(this), EglBase.CONFIG_PLAIN, new j6d());
        this.f0.b(VideoCapturerDevice.getEglBase().getEglBaseContext(), null);
    }

    public final void g() {
        if (this.J0 || this.H0) {
            return;
        }
        b6d b6dVar = this.r0;
        if (b6dVar != null) {
            b6dVar.a(false, false);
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
                h6d h6dVar = p1;
                z6d.f(h6dVar.b, h6dVar.a, h6dVar.x0.getMeasuredWidth(), measuredHeight, 1);
                WindowInsets windowInsets = p1.u0;
                if (windowInsets != null) {
                    z6d.Z = windowInsets.getSystemWindowInsetTop();
                    p1.u0.getSystemWindowInsetBottom();
                }
            }
            if (z6d.d() != null) {
                ViewPropertyAnimator duration = this.O.animate().alpha(0.0f).setDuration(150L);
                k93 k93Var = k93.f;
                duration.setInterpolator(k93Var).start();
                this.L.animate().alpha(0.0f).setDuration(150L).setInterpolator(k93Var).start();
                this.M.animate().alpha(0.0f).setDuration(150L).setInterpolator(k93Var).start();
                this.R.animate().alpha(0.0f).setDuration(150L).setInterpolator(k93Var).start();
                this.b0.animate().alpha(0.0f).setDuration(150L).setInterpolator(k93Var).start();
                this.m0.animate().alpha(0.0f).setDuration(350L).setInterpolator(k93Var).start();
                this.k0.animate().alpha(0.0f).setDuration(350L).setInterpolator(k93Var).start();
                this.l0.animate().alpha(0.0f).setDuration(350L).setInterpolator(k93Var).start();
                this.d0.animate().alpha(0.0f).setDuration(350L).setInterpolator(k93Var).start();
                this.P0.animate().alpha(0.0f).setDuration(350L).setInterpolator(k93Var).start();
                z6d.W = true;
                this.H0 = true;
                ValueAnimator a = a(false);
                this.O0.d();
                a.addListener(new w5d(this, b));
                a.setDuration(350L);
                a.setInterpolator(k93Var);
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
        this.n.c(R.drawable.calls_decline, -1, -1041108, 1.0f, true, uo6.M0(2131742856, null), false, false);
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
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: t5d
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator3) {
                float floatValue = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                h6d h6dVar = h6d.this;
                h6dVar.i0.setTranslationY(M2 * floatValue);
                int i = (int) (marginEnd - ((r0 + M) * floatValue));
                ViewGroup.MarginLayoutParams marginLayoutParams2 = marginLayoutParams;
                marginLayoutParams2.leftMargin = i;
                marginLayoutParams2.rightMargin = i;
                h6dVar.i0.requestLayout();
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
        animatorSet.addListener(new fg8((Object) this, (Object) runnable, (byte) 24));
        animatorSet.start();
        cn.h3(new r5d(this, (byte) 7), 133L);
    }

    public final void j(c9d c9dVar, VoIPService voIPService) {
        if (!this.q0) {
            c9dVar.d(2, false, false);
            c9dVar.setOnBtnClickedListener(null);
            c9dVar.setEnabled(false);
        } else {
            c9dVar.setEnabled(true);
            if (voIPService.isFrontFaceCamera()) {
                c9dVar.d(2, !voIPService.isSwitchingCamera(), false);
            } else {
                c9dVar.d(2, voIPService.isSwitchingCamera(), false);
            }
            c9dVar.setOnBtnClickedListener(new jk8((Object) this, (Object) voIPService, (Object) c9dVar, (byte) 19));
        }
    }

    public final void k(c9d c9dVar, VoIPService voIPService, boolean z) {
        c9dVar.d(1, voIPService.isMicMute(), false);
        o5d o5dVar = this.c0;
        boolean isMicMute = voIPService.isMicMute();
        ValueAnimator valueAnimator = o5dVar.j0;
        if (z) {
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(o5dVar.O, isMicMute ? 1.0f : 0.0f);
            o5dVar.j0 = ofFloat;
            ofFloat.addUpdateListener(o5dVar.k0);
            o5dVar.j0.setDuration(150L);
            o5dVar.j0.start();
        } else {
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            o5dVar.O = isMicMute ? 1.0f : 0.0f;
            o5dVar.invalidate();
        }
        c9dVar.setOnBtnClickedListener(new q5d(this, (byte) 4));
    }

    public final void l(final c9d c9dVar, final VoIPService voIPService) {
        VoipAudioManager voipAudioManager = VoipAudioManager.get();
        final int i = 0;
        if (voIPService.isBluetoothOn()) {
            c9dVar.d(4, false, false);
            i = 2;
        } else if (voipAudioManager.isSpeakerphoneOn()) {
            c9dVar.d(5, true, false);
        } else {
            c9dVar.d(5, false, false);
            i = 1;
        }
        c9dVar.setEnabled(true);
        c9dVar.setOnBtnClickedListener(new a9d() { // from class: u5d
            @Override // a9d
            public final void c(b9d b9dVar) {
                if (VoIPService.getSharedInstance() != null) {
                    h6d h6dVar = h6d.this;
                    cn.r(h6dVar.V0);
                    h6dVar.U0 = false;
                    VoIPService.getSharedInstance().toggleSpeakerphoneOrShowRouteSheet(h6dVar.b, false, Integer.valueOf(i));
                    h6dVar.l(c9dVar, voIPService);
                }
            }
        });
    }

    public final void m(c9d c9dVar, VoIPService voIPService, boolean z) {
        if (!((this.q0 || this.p0) ? true : voIPService.isVideoAvailable())) {
            c9dVar.d(3, true, false);
            c9dVar.setOnClickListener(null);
            c9dVar.setEnabled(false);
            return;
        }
        if (!this.q0) {
            c9dVar.d(3, true, z);
        } else if (voIPService.isScreencast()) {
            c9dVar.d(3, false, z);
        } else {
            c9dVar.d(3, false, z);
        }
        c9dVar.setOnBtnClickedListener(new q5d(this, (byte) 5));
        c9dVar.setEnabled(true);
    }

    public final void o(boolean z, boolean z2) {
        boolean z3 = (this.q0 || this.p0) ? false : true;
        k06 k06Var = this.H;
        byte b = 8;
        if (!z) {
            k06Var.animate().setListener(null).cancel();
            this.H.setTranslationY(0.0f);
            this.H.setAlpha(1.0f);
            this.H.setScaleX(1.0f);
            this.H.setScaleY(1.0f);
            this.H.setVisibility(z3 ? 0 : 8);
        } else if (z3) {
            if (k06Var.getTag() == null) {
                this.H.animate().setListener(null).cancel();
                this.H.setVisibility(0);
                if (!this.F0) {
                    k06 k06Var2 = this.H;
                    if (z2) {
                        k06Var2.setAlpha(0.0f);
                        this.H.animate().alpha(1.0f).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(150L).setInterpolator(k93.f).start();
                    } else {
                        k06Var2.setAlpha(0.0f);
                        this.H.setTranslationY(-cn.M(135.0f));
                        this.H.animate().alpha(1.0f).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(150L).setInterpolator(k93.f).start();
                    }
                } else if (z2) {
                    this.H.setAlpha(0.0f);
                    this.H.setTranslationY(cn.M(48.0f));
                    this.H.setScaleX(0.1f);
                    this.H.setScaleY(0.1f);
                }
            }
        } else if (k06Var.getTag() != null) {
            this.H.animate().setListener(null).cancel();
            this.H.setTranslationY(0.0f);
            this.H.animate().alpha(0.0f).setDuration(150L).scaleX(0.1f).scaleY(0.1f).setInterpolator(k93.f).setListener(new w5d(this, b)).start();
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
        a7d.d();
        y();
    }

    @Override // org.telegram.messenger.voip.VoIPService.StateListener
    public final void onSignalBarsCountChanged(int i) {
        u8d u8dVar;
        if (i > 0) {
            this.m1 = true;
        }
        if (this.J == null || (u8dVar = this.w) == null) {
            return;
        }
        int i2 = u8dVar.c0;
        byte b = 2;
        if ((i2 == 2 || i2 == 3) && this.m1) {
            cn.h3(new twc(this, i, b), 400L);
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
        ya3 ya3Var = new ya3(0, null, this.b);
        boolean[] zArr = new boolean[3];
        ya3Var.V = uo6.M0(2131742853, null);
        ya3Var.X = charSequence;
        ya3Var.p0 = uo6.M0(2131747396, null);
        ya3Var.q0 = null;
        ya3Var.show();
        for (int i = 0; i < 3; i++) {
            if (zArr[i] && (textView = (TextView) ya3Var.d(-(i + 1))) != null) {
                f8c.X(textView, d7c.k7, ya3Var.m1);
            }
        }
        ya3Var.setCanceledOnTouchOutside(true);
        ya3Var.setOnDismissListener(new fq8(this, (byte) 16));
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
        o5d o5dVar = this.c0;
        if (i != 0) {
            boolean z2 = (o5dVar.getTag() == null || ((Integer) this.c0.getTag()).intValue() == 0) ? false : z;
            o5d o5dVar2 = this.c0;
            if (!z) {
                o5dVar2.setVisibility(0);
            } else if (o5dVar2.getTag() != null && ((Integer) this.c0.getTag()).intValue() == 0) {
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
                animatorSet3.playTogether(ObjectAnimator.ofFloat(this.c0, (Property<o5d, Float>) View.ALPHA, 0.0f, 1.0f), ObjectAnimator.ofFloat(this.c0, (Property<o5d, Float>) View.SCALE_X, 0.7f, 1.0f), ObjectAnimator.ofFloat(this.c0, (Property<o5d, Float>) View.SCALE_Y, 0.7f, 1.0f));
                this.D0 = animatorSet3;
                animatorSet3.setDuration(150L).start();
            }
            if (this.c0.getTag() == null || ((Integer) this.c0.getTag()).intValue() != 2) {
                o5d o5dVar3 = this.c0;
                if (o5dVar3.H < 0.0f) {
                    o5dVar3.d(1.0f, 1.0f);
                    this.e0 = true;
                }
            }
            this.c0.c(i == 2, z2);
            this.e0 = i != 2;
        } else if (!z) {
            o5dVar.setVisibility(8);
        } else if (o5dVar.getTag() != null && ((Integer) this.c0.getTag()).intValue() != 0) {
            AnimatorSet animatorSet4 = this.D0;
            if (animatorSet4 != null) {
                animatorSet4.removeAllListeners();
                this.D0.cancel();
            }
            AnimatorSet animatorSet5 = new AnimatorSet();
            o5d o5dVar4 = this.c0;
            animatorSet5.playTogether(ObjectAnimator.ofFloat(o5dVar4, (Property<o5d, Float>) View.ALPHA, o5dVar4.getAlpha(), 0.0f));
            if (this.c0.getTag() != null && ((Integer) this.c0.getTag()).intValue() == 2) {
                o5d o5dVar5 = this.c0;
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(o5dVar5, (Property<o5d, Float>) View.SCALE_X, o5dVar5.getScaleX(), 0.7f);
                o5d o5dVar6 = this.c0;
                animatorSet5.playTogether(ofFloat, ObjectAnimator.ofFloat(o5dVar6, (Property<o5d, Float>) View.SCALE_Y, o5dVar6.getScaleX(), 0.7f));
            }
            this.D0 = animatorSet5;
            animatorSet5.addListener(new w5d(this, (byte) 7));
            this.D0.setDuration(250L).setInterpolator(k93.f);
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
        grb grbVar = this.T0;
        if (z) {
            if (!z2) {
                this.Q0.f(true);
                this.R0.f(true);
                ViewPropertyAnimator translationY = this.I.animate().alpha(1.0f).setDuration(150L).translationY(0.0f);
                k93 k93Var = k93.f;
                translationY.setInterpolator(k93Var).start();
                this.J.animate().alpha(1.0f).setDuration(150L).translationY(0.0f).setInterpolator(k93Var).start();
                this.O.animate().alpha(1.0f).translationY(0.0f).setDuration(150L).setInterpolator(k93Var).start();
                this.L.animate().alpha(1.0f).translationY(0.0f).setDuration(150L).setInterpolator(k93Var).start();
                this.M.animate().alpha(1.0f).translationY(0.0f).setDuration(150L).setInterpolator(k93Var).start();
                this.R.animate().alpha(1.0f).translationY(0.0f).setDuration(150L).setInterpolator(k93Var).start();
                this.m0.animate().alpha(1.0f).translationY(0.0f).setDuration(150L).setInterpolator(k93Var).start();
                this.k0.animate().alpha(1.0f).setDuration(150L).setInterpolator(k93Var).start();
                this.l0.animate().alpha(1.0f).setDuration(150L).setInterpolator(k93Var).start();
                ValueAnimator ofFloat = ValueAnimator.ofFloat(this.B0, 1.0f);
                this.S0 = ofFloat;
                ofFloat.addUpdateListener(grbVar);
                this.S0.setDuration(150L).setInterpolator(k93Var);
                this.S0.start();
                this.m0.setEnabled(true);
            }
        } else if (z2) {
            ViewPropertyAnimator duration = this.O.animate().alpha(0.0f).translationY(-cn.M(10.0f)).setDuration(150L);
            k93 k93Var2 = k93.f;
            duration.setInterpolator(k93Var2).start();
            this.L.animate().alpha(0.0f).translationY(-cn.M(10.0f)).setDuration(150L).setInterpolator(k93Var2).start();
            this.M.animate().alpha(0.0f).translationY(-cn.M(10.0f)).setDuration(150L).setInterpolator(k93Var2).start();
            this.R.animate().alpha(0.0f).translationY(-cn.M(10.0f)).setDuration(150L).setInterpolator(k93Var2).start();
            this.I.animate().alpha(0.0f).setDuration(150L).translationY(-cn.M(10.0f)).setInterpolator(k93Var2).start();
            this.J.animate().alpha(0.0f).setDuration(150L).translationY(-cn.M(10.0f)).setInterpolator(k93Var2).start();
            this.m0.animate().alpha(0.0f).translationY(cn.M(10.0f)).setDuration(150L).setInterpolator(k93Var2).start();
            this.k0.animate().alpha(0.0f).setDuration(150L).setInterpolator(k93Var2).start();
            this.l0.animate().alpha(0.0f).setDuration(150L).setInterpolator(k93Var2).start();
            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(this.B0, 0.0f);
            this.S0 = ofFloat2;
            ofFloat2.addUpdateListener(grbVar);
            this.S0.setDuration(150L).setInterpolator(k93Var2);
            this.S0.start();
            cn.r(this.V0);
            this.U0 = false;
            this.m0.setEnabled(false);
            this.R0.f(true);
            i = v28.f2;
            this.A0 = z;
            a6d a6dVar = this.x0;
            if (z) {
                a6dVar.setSystemUiVisibility(a6dVar.getSystemUiVisibility() | 4);
            } else {
                a6dVar.setSystemUiVisibility(a6dVar.getSystemUiVisibility() & (-5));
            }
            this.P0.animate().translationY((-cn.M(16.0f)) - (this.A0 ? cn.M(80.0f) : 0)).setDuration(150L).setStartDelay(i).setInterpolator(k93.f).start();
        }
        i = 0;
        this.A0 = z;
        a6d a6dVar2 = this.x0;
        if (z) {
        }
        this.P0.animate().translationY((-cn.M(16.0f)) - (this.A0 ? cn.M(80.0f) : 0)).setDuration(150L).setStartDelay(i).setInterpolator(k93.f).start();
    }

    public final void s() {
        if (VoIPService.getSharedInstance() != null) {
            r5d r5dVar = this.V0;
            cn.r(r5dVar);
            this.U0 = false;
            if (this.C0 && this.A0) {
                cn.h3(r5dVar, 3000L);
                this.U0 = true;
            }
        }
    }

    public final void t() {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            if (this.z0.isTouchExplorationEnabled()) {
                this.s.announceForAccessibility(!this.q0 ? uo6.M0(2131754727, null) : uo6.M0(2131754728, null));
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
                b6d b6dVar = new b6d(this, this.s.getContext(), r0[0], r0[1]);
                this.r0 = b6dVar;
                WindowInsets windowInsets = this.u0;
                if (windowInsets != null) {
                    b6dVar.setBottomPadding(windowInsets.getSystemWindowInsetBottom());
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
                k93 k93Var = k93.f;
                transitionSet.addTransition(duration.setInterpolator(k93Var)).addTransition(new ChangeBounds().setDuration(250L).setInterpolator(k93Var));
                transitionSet.excludeChildren(i8d.class, true);
                transitionSet.excludeChildren(c9d.class, true);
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
                this.n.c(R.drawable.calls_decline, -1, -1041108, 1.0f, true, uo6.M0(2131742856, null), false, z);
                this.n.setOnClickListener(new s5d(this, null == true ? 1 : 0));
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
            rk4.g(e, false);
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
                s24.k(emojifyForCall[i2]);
                o24 g = s24.g(emojifyForCall[i2]);
                if (g != null) {
                    g.setBounds(z3 ? 1 : 0, z3 ? 1 : 0, cn.M(40.0f), cn.M(40.0f));
                    g.b();
                    int[] iArr = new int[1];
                    TextPaint textPaint = new TextPaint(1);
                    textPaint.setTextSize(cn.M(28.0f));
                    CharSequence m = s24.m(emojifyForCall[i2], textPaint.getFontMetricsInt(), z3, iArr, z3 ? 1 : 0);
                    boolean z4 = m instanceof Spannable;
                    int i3 = this.a;
                    if (z4) {
                        Spannable spannable = (Spannable) m;
                        p24[] p24VarArr = (p24[]) spannable.getSpans(z3 ? 1 : 0, spannable.length(), p24.class);
                        co[] coVarArr = (co[]) spannable.getSpans(z3 ? 1 : 0, spannable.length(), co.class);
                        if (p24VarArr != null) {
                            if ((iArr[z3 ? 1 : 0] - p24VarArr.length) - (coVarArr == null ? z3 ? 1 : 0 : coVarArr.length) <= 0) {
                                int length = p24VarArr.length;
                                int i4 = z3 ? 1 : 0;
                                ?? r3 = z3;
                                while (i4 < length) {
                                    p24 p24Var = p24VarArr[i4];
                                    TLRPC.TL_inputStickerSetShortName tL_inputStickerSetShortName = new TLRPC.TL_inputStickerSetShortName();
                                    tL_inputStickerSetShortName.short_name = "StaticEmoji";
                                    TLRPC.TL_messages_stickerSet n0 = i57.e0(i3).n0(tL_inputStickerSetShortName, Integer.valueOf((int) r3), false, true, new yw9(this, (byte) 28));
                                    if (n0 != null) {
                                        String replace = p24Var.d.replace("️", "");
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
                                            if (TextUtils.equals(qh7.W(document, null, null).replace("️", ""), replace)) {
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
                if (drawable2 instanceof o24) {
                    z2 = ((o24) drawable2).a();
                } else {
                    if ((drawable2 instanceof rn) && (inVar = ((rn) drawable2).k) != null) {
                        Drawable drawable3 = inVar.e0;
                        if (!(drawable3 instanceof o24) || ((o24) drawable3).a()) {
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
                            k09.u(r6[i8].animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f), k93.k, 250L);
                        }
                    }
                }
                this.R0.postDelayed(new r5d(this, (byte) 9), 1000L);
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
        b71 b71Var = this.O;
        if (i2 != i) {
            cn.P3(b71Var, i);
        } else {
            b71Var.setImageResource(i);
        }
        this.N = i;
    }

    public final void x() {
        this.n0.setColor(mr2.p(-16777216, (int) (this.B0 * 102.0f * this.I0)));
        this.o0.setColor(mr2.p(-16777216, (int) (127.5f * this.I0)));
        c6d c6dVar = this.s;
        if (c6dVar != null) {
            c6dVar.invalidate();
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
        o5d o5dVar;
        o5d o5dVar2;
        boolean z7;
        boolean z8;
        boolean z9;
        f8d f8dVar;
        VideoSink videoSink;
        boolean isMicMute;
        int i3;
        int remoteAudioState;
        int i4;
        int remoteVideoState;
        boolean z10;
        TL_phone.PhoneCall phoneCall;
        VoIPService.SharedUIParams sharedUIParams;
        k93 k93Var;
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
            this.J.b(uo6.M0(2131742864, null), true, z14);
        } else {
            if (i5 != 3) {
                if (i5 == 4) {
                    this.J.b(uo6.M0(2131742853, null), false, z14);
                    VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                    String lastError = sharedInstance2 != null ? sharedInstance2.getLastError() : Instance.ERROR_UNKNOWN;
                    if (TextUtils.equals(lastError, Instance.ERROR_UNKNOWN)) {
                        cn.h3(new r5d(this, (byte) 2), 1000L);
                    } else if (TextUtils.equals(lastError, Instance.ERROR_INCOMPATIBLE)) {
                        p(cn.W2(uo6.a0("VoipPeerIncompatible", null, 2131742708, h03.m(0, user.first_name, user.last_name))));
                    } else if (TextUtils.equals(lastError, Instance.ERROR_PEER_OUTDATED)) {
                        if (this.X0) {
                            String a0 = uo6.a0("VoipPeerVideoOutdated", null, 2131742706, lvc.k(user, true));
                            boolean[] zArr = new boolean[1];
                            ya3 ya3Var = new ya3(0, null, this.b);
                            boolean[] zArr2 = new boolean[3];
                            ya3Var.V = uo6.M0(2131742853, null);
                            ya3Var.X = cn.W2(a0);
                            String M0 = uo6.M0(2131752532, null);
                            q5d q5dVar = new q5d(this, (byte) 1);
                            ya3Var.r0 = M0;
                            ya3Var.s0 = q5dVar;
                            String M02 = uo6.M0(2131742705, null);
                            l8a l8aVar = new l8a((Object) this, (Object) zArr, (byte) 28);
                            ya3Var.p0 = M02;
                            ya3Var.q0 = l8aVar;
                            ya3Var.show();
                            for (int i7 = 0; i7 < 3; i7++) {
                                if (zArr2[i7] && (textView = (TextView) ya3Var.d(-(i7 + 1))) != null) {
                                    f8c.X(textView, d7c.k7, ya3Var.m1);
                                }
                            }
                            ya3Var.setCanceledOnTouchOutside(true);
                            ya3Var.setOnDismissListener(new ch(this, zArr, (byte) 17));
                        } else {
                            p(cn.W2(uo6.a0("VoipPeerOutdated", null, 2131742707, lvc.k(user, true))));
                        }
                    } else if (TextUtils.equals(lastError, Instance.ERROR_PRIVACY)) {
                        p(cn.W2(uo6.a0(null, null, 2131752549, h03.m(0, user.first_name, user.last_name))));
                        el.i0(this.b, this.a, user.id);
                    } else if (TextUtils.equals(lastError, Instance.ERROR_AUDIO_IO)) {
                        p("Error initializing audio hardware");
                    } else if (TextUtils.equals(lastError, Instance.ERROR_LOCALIZED)) {
                        this.x0.b();
                    } else if (TextUtils.equals(lastError, Instance.ERROR_CONNECTION_SERVICE)) {
                        p(uo6.M0(2131742855, null));
                    } else {
                        cn.h3(new r5d(this, (byte) 1), 1000L);
                    }
                } else if (i5 != 5) {
                    switch (i5) {
                        case 11:
                            boolean z15 = sharedInstance != null && sharedInstance.hasRate();
                            this.h0.c();
                            if (!z15 || this.J0) {
                                cn.h3(new r5d(this, (byte) 0), 200L);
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
                                    cn.h3(new yvc(this, sharedInstance, (byte) 25), 2L);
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
                                    this.Y.a(new p5d(this, sharedInstance, b), false);
                                }
                                this.U.setVisibility(b);
                                hr0 hr0Var = this.U;
                                q5d q5dVar2 = new q5d(this, b);
                                lj9[] lj9VarArr = (lj9[]) hr0Var.d;
                                hr0Var.e = q5dVar2;
                                xfa xfaVar = (xfa) hr0Var.c;
                                xfaVar.setVisibility(b);
                                ((FrameLayout) hr0Var.b).setVisibility(b);
                                AnimatorSet animatorSet = new AnimatorSet();
                                Property property = View.ALPHA;
                                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(xfaVar, (Property<xfa, Float>) property, 0.0f, 1.0f);
                                Property property2 = View.SCALE_X;
                                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(xfaVar, (Property<xfa, Float>) property2, 0.7f, 1.0f);
                                Property property3 = View.SCALE_Y;
                                ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(xfaVar, (Property<xfa, Float>) property3, 0.7f, 1.0f);
                                float f4 = 0.0f;
                                Property property4 = View.TRANSLATION_Y;
                                animatorSet.playTogether(ofFloat, ofFloat2, ofFloat3, ObjectAnimator.ofFloat(xfaVar, (Property<xfa, Float>) property4, cn.M(24.0f), 0.0f));
                                animatorSet.setInterpolator(k93.f);
                                animatorSet.setDuration(250L);
                                int i9 = 0;
                                while (i9 < lj9VarArr.length) {
                                    AnimatorSet animatorSet2 = new AnimatorSet();
                                    lj9VarArr[i9].setAlpha(f4);
                                    float[] fArr = new float[i6];
                                    // fill-array-data instruction
                                    fArr[0] = 0.0f;
                                    fArr[1] = 1.0f;
                                    ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(lj9VarArr[i9], (Property<lj9, Float>) property, fArr);
                                    float[] fArr2 = new float[i6];
                                    // fill-array-data instruction
                                    fArr2[0] = 0.3f;
                                    fArr2[1] = 1.0f;
                                    ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(lj9VarArr[i9], (Property<lj9, Float>) property2, fArr2);
                                    AnimatorSet animatorSet3 = animatorSet;
                                    float[] fArr3 = new float[i6];
                                    // fill-array-data instruction
                                    fArr3[0] = 0.3f;
                                    fArr3[1] = 1.0f;
                                    ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat(lj9VarArr[i9], (Property<lj9, Float>) property3, fArr3);
                                    lj9 lj9Var = lj9VarArr[i9];
                                    Property property5 = property3;
                                    float[] fArr4 = new float[i6];
                                    fArr4[0] = cn.M(30.0f);
                                    fArr4[1] = 0.0f;
                                    ObjectAnimator ofFloat7 = ObjectAnimator.ofFloat(lj9Var, (Property<lj9, Float>) property4, fArr4);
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
                                    k93 k93Var2 = k93.f;
                                    duration.setInterpolator(k93Var2).setListener(new wp4(this.S)).start();
                                    this.R.animate().scaleX(1.0f).scaleY(1.0f).translationY(0.0f).setInterpolator(k93Var2).setDuration(250L).start();
                                    this.V.animate().alpha(0.0f).scaleY(0.7f).scaleX(0.7f).translationY(-cn.M(120.0f)).setListener(new wp4(this.S)).setDuration(250L).setInterpolator(k93Var2).start();
                                }
                                for (yg0 yg0Var : this.Z) {
                                    yg0Var.animate().alpha(0.0f).scaleX(0.0f).scaleY(0.0f).setInterpolator(k93.f).setDuration(250L).start();
                                }
                                this.I.animate().alpha(0.0f).setDuration(70L).setListener(new w5d(this, (byte) 5)).start();
                                ViewPropertyAnimator alpha = this.O.animate().alpha(0.0f);
                                k93 k93Var3 = k93.f;
                                k09.u(alpha, k93Var3, 250L);
                                this.O.setVisibility(8);
                                this.J.d(false, true);
                                this.J.c(false);
                                g8d g8dVar = this.J.d;
                                g8dVar.n = true;
                                g8dVar.invalidate();
                                k06 k06Var = this.H;
                                k06Var.setShowWaves(false);
                                AnimatorSet animatorSet4 = k06Var.c;
                                if (animatorSet4 != null) {
                                    animatorSet4.cancel();
                                }
                                AnimatorSet animatorSet5 = new AnimatorSet();
                                k06Var.c = animatorSet5;
                                Property property6 = View.ALPHA;
                                float[] fArr5 = new float[i11];
                                fArr5[0] = k06Var.getAlpha();
                                fArr5[1] = 1.0f;
                                ObjectAnimator ofFloat8 = ObjectAnimator.ofFloat(k06Var, (Property<k06, Float>) property6, fArr5);
                                Property property7 = View.TRANSLATION_Y;
                                float[] fArr6 = new float[i11];
                                fArr6[0] = k06Var.getTranslationY();
                                fArr6[1] = -cn.M(24.0f);
                                ObjectAnimator ofFloat9 = ObjectAnimator.ofFloat(k06Var, (Property<k06, Float>) property7, fArr6);
                                Property property8 = View.SCALE_X;
                                float[] fArr7 = new float[3];
                                fArr7[0] = k06Var.getScaleX();
                                fArr7[1] = 0.9f;
                                fArr7[i11] = 1.0f;
                                ObjectAnimator ofFloat10 = ObjectAnimator.ofFloat(k06Var, (Property<k06, Float>) property8, fArr7);
                                Property property9 = View.SCALE_Y;
                                float[] fArr8 = new float[3];
                                fArr8[0] = k06Var.getScaleY();
                                fArr8[1] = 0.9f;
                                fArr8[i11] = 1.0f;
                                ObjectAnimator ofFloat11 = ObjectAnimator.ofFloat(k06Var, (Property<k06, Float>) property9, fArr8);
                                Animator[] animatorArr2 = new Animator[4];
                                animatorArr2[0] = ofFloat8;
                                animatorArr2[1] = ofFloat9;
                                animatorArr2[i11] = ofFloat10;
                                animatorArr2[3] = ofFloat11;
                                animatorSet5.playTogether(animatorArr2);
                                k06Var.c.setInterpolator(k93Var3);
                                k06Var.c.setDuration(300L);
                                k06Var.c.setStartDelay(250L);
                                k06Var.c.start();
                                u(true);
                                this.n.setVisibility(4);
                                this.d0.setAlpha(0.0f);
                                this.d0.setVisibility(8);
                                this.c0.setAlpha(0.0f);
                                this.c0.setVisibility(8);
                                b6d b6dVar = this.r0;
                                if (b6dVar != null) {
                                    b6dVar.a(false, false);
                                }
                                this.P0.animate().alpha(0.0f).setDuration(250L).start();
                                break;
                            }
                            break;
                        case 12:
                            if (this.t0 != 12) {
                                this.J.b(uo6.M0(2131742854, null), true, z14);
                                break;
                            }
                            break;
                        case 13:
                            this.J.b(uo6.M0(2131742663, null), true, z14);
                            break;
                        case 14:
                            this.J.b(uo6.M0(2131742691, null), true, z14);
                            break;
                        case 15:
                            this.i0.setRetryMod(false);
                            if (sharedState != null) {
                                if (sharedState.isConference()) {
                                    this.J.b(uo6.M0(2131742743, null), false, z14);
                                    this.i0.setTranslationY(0.0f);
                                } else if (sharedState.isCallingVideo()) {
                                    this.J.b(uo6.M0(2131742742, null), false, z14);
                                    this.i0.setTranslationY(-cn.M(60.0f));
                                }
                                z = false;
                                z2 = false;
                                break;
                            }
                            this.J.b(uo6.M0(2131742745, null), false, z14);
                            this.i0.setTranslationY(0.0f);
                            z = false;
                            z2 = false;
                        case 16:
                            if (this.t0 != 16) {
                                this.J.b(uo6.M0(2131742690, null), true, z14);
                                break;
                            }
                            break;
                        case 17:
                            this.J.b(uo6.M0(2131742937, null), false, z14);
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
                        f8d f8dVar2 = this.g0;
                        if (z14) {
                            f8dVar2.animate().alpha(f3).setDuration(250L).start();
                        } else {
                            f8dVar2.animate().cancel();
                            this.g0.setAlpha(f3);
                        }
                        if (!this.g0.d.c.S && !this.L0) {
                            i = 0;
                            this.p0 = false;
                            if (!this.q0 || this.p0) {
                                this.w.setVisibility(4);
                            } else {
                                this.w.setVisibility(i);
                                f8d f8dVar3 = this.g0;
                                if (z14) {
                                    f8dVar3.animate().alpha(0.0f).setDuration(250L).start();
                                } else {
                                    f8dVar3.animate().cancel();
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
                                    this.i0.animate().setListener(new w5d(this, (byte) 9)).alpha(0.0f);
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
                                this.P0.animate().translationY((-cn.M(16.0f)) - (this.A0 ? cn.M(80.0f) : 0)).setDuration(150L).setInterpolator(k93.f).start();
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
                                    M = bs1.i(lineCount, 2, cn.M(20.0f), M);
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
                                    k93 k93Var4 = k93.f;
                                    duration2.setInterpolator(k93Var4).start();
                                    k93Var = k93Var4;
                                    z6 = z16;
                                } else {
                                    z6 = z16;
                                    ViewPropertyAnimator duration3 = this.b0.animate().setStartDelay(250L).alpha(1.0f).setDuration(150L);
                                    k93Var = k93.f;
                                    duration3.setInterpolator(k93Var).start();
                                }
                                if (M != this.y0) {
                                    this.b0.animate().setStartDelay(this.s0 == 11 ? 250L : 0L).translationY(M).setDuration(200L).setInterpolator(k93Var).start();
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
                                d8d d8dVar = (!this.q0 || sharedInstance.isScreencast()) ? null : this.h0.d;
                                if (!this.o1 || (f8dVar = this.n1) == null) {
                                    if (z4) {
                                        videoSink = this.f0;
                                        sharedInstance.setSinks(d8dVar, videoSink);
                                        if (z14) {
                                            v6d v6dVar = this.P0;
                                            v6dVar.f = false;
                                            if (!v6dVar.e && v6dVar.getParent() != null) {
                                                TransitionManager.beginDelayedTransition(v6dVar, v6dVar.d);
                                            }
                                        }
                                        isMicMute = sharedInstance.isMicMute();
                                        v6d v6dVar2 = this.P0;
                                        if (isMicMute) {
                                            v6dVar2.c("self-muted");
                                        } else {
                                            v6dVar2.a(R.drawable.calls_mute_mini, uo6.M0(2131742731, null), "self-muted");
                                        }
                                        if ((!this.q0 || this.p0) && (((i3 = this.s0) == 3 || i3 == 5) && sharedInstance.getCallDuration() > 500)) {
                                            remoteAudioState = sharedInstance.getRemoteAudioState();
                                            v6d v6dVar3 = this.P0;
                                            if (remoteAudioState != 0) {
                                                i4 = 1;
                                                v6dVar3.a(R.drawable.calls_mute_mini, uo6.a0("VoipUserMicrophoneIsOff", null, 2131742672, v6dVar3.b(lvc.k(user, true))), "muted");
                                            } else {
                                                i4 = 1;
                                                v6dVar3.c("muted");
                                            }
                                            remoteVideoState = sharedInstance.getRemoteVideoState();
                                            v6d v6dVar4 = this.P0;
                                            if (remoteVideoState != 0) {
                                                Object[] objArr = new Object[i4];
                                                objArr[0] = v6dVar4.b(lvc.k(user, i4));
                                                v6dVar4.a(R.drawable.calls_camera_mini, uo6.a0("VoipUserCameraIsOff", null, 2131742673, objArr), MediaStreamTrack.VIDEO_TRACK_KIND);
                                            } else {
                                                v6dVar4.c(MediaStreamTrack.VIDEO_TRACK_KIND);
                                            }
                                        } else {
                                            int remoteAudioState2 = sharedInstance.getRemoteAudioState();
                                            v6d v6dVar5 = this.P0;
                                            if (remoteAudioState2 == 0) {
                                                v6dVar5.a(R.drawable.calls_mute_mini, uo6.a0("VoipUserMicrophoneIsOff", null, 2131742672, v6dVar5.b(lvc.k(user, true))), "muted");
                                            } else {
                                                v6dVar5.c("muted");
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
                                                    v6d v6dVar6 = this.P0;
                                                    if (v6dVar6.f) {
                                                        v6dVar6.e = z10;
                                                        cn.h3(new z5d(v6dVar6, (byte) 2), 700L);
                                                    }
                                                    v6dVar6.f = false;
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
                                        f8dVar = this.g0;
                                    }
                                }
                                videoSink = f8dVar.d;
                                sharedInstance.setSinks(d8dVar, videoSink);
                                if (z14) {
                                }
                                isMicMute = sharedInstance.isMicMute();
                                v6d v6dVar22 = this.P0;
                                if (isMicMute) {
                                }
                                if (this.q0) {
                                }
                                remoteAudioState = sharedInstance.getRemoteAudioState();
                                v6d v6dVar32 = this.P0;
                                if (remoteAudioState != 0) {
                                }
                                remoteVideoState = sharedInstance.getRemoteVideoState();
                                v6d v6dVar42 = this.P0;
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
                            o5dVar = this.d0;
                            if (o5dVar.getParent() == null && z14) {
                                o5dVar.a0 = childsHight;
                            } else {
                                o5dVar.a0 = childsHight;
                            }
                            o5dVar2 = this.c0;
                            if (o5dVar2.getParent() == null && z14) {
                                o5dVar2.a0 = childsHight;
                            } else {
                                o5dVar2.a0 = childsHight;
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
                            o5d o5dVar3 = this.d0;
                            if (z4) {
                                if (o5dVar3.getTag() != null) {
                                    this.d0.setIsActive(false);
                                    this.d0.animate().alpha(0.0f).scaleX(0.5f).scaleY(0.5f).setListener(new w5d(this, (byte) 6)).setDuration(150L).setInterpolator(k93.f).start();
                                    this.d0.setTag(null);
                                }
                            } else if (o5dVar3.getTag() == null) {
                                this.d0.setIsActive(z7);
                                if (this.d0.getVisibility() != 0) {
                                    this.d0.setVisibility(0);
                                    this.d0.setAlpha(0.0f);
                                    this.d0.setScaleX(0.5f);
                                    this.d0.setScaleY(0.5f);
                                }
                                this.d0.animate().setListener(null).cancel();
                                o5d o5dVar4 = this.d0;
                                o5dVar4.g0 = true;
                                o5dVar4.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).setInterpolator(k93.f).setStartDelay(150L).withEndAction(new r5d(this, (byte) 3)).start();
                                this.d0.setTag(1);
                            }
                            this.c0.a();
                            this.d0.a();
                            w();
                            if (this.s0 == 3) {
                                r8d r8dVar = this.x;
                                if (r8dVar.O && !r8dVar.H) {
                                    r8dVar.H = true;
                                    int M3 = cn.M(12.0f);
                                    r8dVar.J = M3;
                                    ValueAnimator ofInt = ValueAnimator.ofInt(0, M3);
                                    r8dVar.c = ofInt;
                                    ofInt.addUpdateListener(new q8d(r8dVar, (byte) 0));
                                    r8dVar.c.setInterpolator(k93.g);
                                    r8dVar.c.setDuration(200L);
                                    r8dVar.c.start();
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
                                    r5d r5dVar = this.W0;
                                    cn.r(r5dVar);
                                    if (this.s0 == 3) {
                                        cn.h3(r5dVar, 10000L);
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
                            r5d r5dVar2 = this.W0;
                            cn.r(r5dVar2);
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
                            M = bs1.i(lineCount, 2, cn.M(20.0f), M);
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
                    o5dVar = this.d0;
                    if (o5dVar.getParent() == null) {
                    }
                    o5dVar.a0 = childsHight;
                    o5dVar2 = this.c0;
                    if (o5dVar2.getParent() == null) {
                    }
                    o5dVar2.a0 = childsHight;
                    this.c0.setUiVisible(this.A0);
                    this.d0.setUiVisible(this.A0);
                    if (this.q0) {
                    }
                    o5d o5dVar32 = this.d0;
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
                    r5d r5dVar22 = this.W0;
                    cn.r(r5dVar22);
                    if (this.s0 == 3) {
                    }
                }
            }
            v(z14);
            if (this.s0 == 5) {
                z = this.v0;
                if (!z && this.t0 != 5) {
                    this.J.b(uo6.M0(2131742864, null), true, z14);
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

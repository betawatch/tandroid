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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class i5d implements VoIPService.StateListener, r18 {
    public static i5d p1;
    public boolean C0;
    public AnimatorSet D0;
    public boolean E0;
    public boolean F0;
    public boolean G0;
    public hz5 H;
    public boolean H0;
    public TextView I;
    public float I0;
    public b7d J;
    public boolean J0;
    public h5d K;
    public boolean K0;
    public ImageView L;
    public boolean L0;
    public ImageView M;
    public boolean M0;
    public int N;
    public long N0;
    public d61 O;
    public int P;
    public w5d P0;
    public tuc Q;
    public v7d Q0;
    public y6c R;
    public v7d R0;
    public FrameLayout S;
    public ValueAnimator S0;
    public w8 T;
    public iq0 U;
    public boolean U0;
    public h7 V;
    public TextView W;
    public bz0 X;
    public boolean X0;
    public o94 Y;
    public float Y0;
    public float Z0;
    public final int a;
    public float a1;
    public Activity b;
    public e5d b0;
    public float b1;
    public final TLRPC.User c;
    public q4d c0;
    public float c1;
    public final TLRPC.User d;
    public q4d d0;
    public boolean d1;
    public c8d e;
    public boolean e0;
    public float e1;
    public c8d f;
    public l5c f0;
    public float f1;
    public e7d g0;
    public int g1;
    public c8d h;
    public e7d h0;
    public int h1;
    public o4 i0;
    public boolean j0;
    public boolean j1;
    public View k0;
    public boolean k1;
    public View l0;
    public ValueAnimator l1;
    public f4d m0;
    public boolean m1;
    public f5d n;
    public e7d n1;
    public boolean o1;
    public boolean p0;
    public boolean q0;
    public c5d r0;
    public d5d s;
    public int s0;
    public int t0;
    public WindowInsets u0;
    public boolean v0;
    public u7d w;
    public float w0;
    public r7d x;
    public b5d x0;
    public w7d y;
    public int y0;
    public AccessibilityManager z0;
    public final e4d r = new e4d();
    public final xf0[] Z = new xf0[4];
    public final Drawable[] a0 = new Drawable[4];
    public final Paint n0 = new Paint();
    public final Paint o0 = new Paint();
    public boolean A0 = true;
    public float B0 = 1.0f;
    public final ro O0 = new ro((int[]) null);
    public final grb T0 = new grb(this, 22);
    public final t4d V0 = new t4d(this, 12);
    public final t4d W0 = new t4d(this, 13);
    public float i1 = 1.0f;

    public i5d(int i) {
        this.a = i;
        this.c = ep7.s1(i).X1(Long.valueOf(ztc.h(i).e()));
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
        v18.e().b(this, v18.T4);
        v18.f(i).b(this, v18.R4);
        v18.e().b(this, v18.n4);
        v18.e().b(this, v18.F2);
        v18.e().b(this, v18.L5);
    }

    public static void h(int[] iArr, int i) {
        i5d i5dVar = p1;
        if (i5dVar != null) {
            if (i == 101) {
                if (VoIPService.getSharedState() == null) {
                    i5dVar.x0.b();
                    return;
                }
                if (iArr.length > 0 && iArr[0] == 0) {
                    i5dVar.i(new f5b((byte) 12));
                } else if (!i5dVar.b.shouldShowRequestPermissionRationale("android.permission.RECORD_AUDIO")) {
                    if (VoIPService.getSharedState() != null) {
                        VoIPService.getSharedState().declineIncomingCall();
                    }
                    u5d.h(i5dVar.b, new t4d(i5dVar, (byte) 4), i);
                    return;
                }
            }
            if (i == 102) {
                if (VoIPService.getSharedState() == null) {
                    i5dVar.x0.b();
                } else {
                    if (iArr.length <= 0 || iArr[0] != 0) {
                        return;
                    }
                    i5dVar.t();
                }
            }
        }
    }

    public static void n(Activity activity, int i) {
        int size;
        i5d i5dVar = p1;
        if (i5dVar != null && i5dVar.x0.getParent() == null) {
            i5d i5dVar2 = p1;
            if (i5dVar2 != null) {
                i5dVar2.g0.d.e();
                p1.h0.d.e();
                p1.f0.e();
                b5d b5dVar = p1.x0;
                if (b5dVar != null) {
                    b5dVar.d();
                }
                p1.b();
            }
            p1 = null;
        }
        if (p1 != null || activity.isFinishing()) {
            return;
        }
        boolean z = a6d.d() != null;
        if (VoIPService.getSharedState() == null || VoIPService.getSharedState().getUser() == null) {
            return;
        }
        i5d i5dVar3 = new i5d(i);
        i5dVar3.b = activity;
        p1 = i5dVar3;
        b5d b5dVar2 = new b5d(activity, !z, i5dVar3);
        p1.M0 = ((KeyguardManager) activity.getSystemService("keyguard")).inKeyguardRestrictedInputMode();
        ((PowerManager) activity.getSystemService("power")).isInteractive();
        p1.getClass();
        b5dVar2.setLockOnScreen(p1.M0);
        i5dVar3.x0 = b5dVar2;
        s4d s4dVar = new s4d(i5dVar3, (byte) 3);
        WeakHashMap weakHashMap = c2d.a;
        u1d.i(b5dVar2, s4dVar);
        ((WindowManager) activity.getSystemService("window")).addView(b5dVar2, o7d.a());
        i5dVar3.w0 = ViewConfiguration.get(activity).getScaledTouchSlop();
        i5dVar3.z0 = (AccessibilityManager) activity.getSystemService(AccessibilityManager.class);
        d5d d5dVar = new d5d(i5dVar3, activity);
        d5dVar.setClipToPadding(false);
        d5dVar.setClipChildren(false);
        d5dVar.setBackgroundColor(-16777216);
        i5dVar3.x();
        i5dVar3.s = d5dVar;
        VoIPServiceState sharedState = VoIPService.getSharedState();
        boolean z2 = sharedState != null && sharedState.isConference();
        e4d e4dVar = i5dVar3.r;
        i5dVar3.w = new u7d(activity, z2, e4dVar);
        e7d e7dVar = new e7d(activity, false, true, false, false);
        i5dVar3.g0 = e7dVar;
        RendererCommon.ScalingType scalingType = RendererCommon.ScalingType.SCALE_ASPECT_FIT;
        e7dVar.d.setScalingType(scalingType);
        i5dVar3.g0.d.setEnableHardwareScaler(true);
        i5dVar3.g0.d.setRotateTextureWithScreen(true);
        i5dVar3.g0.e0 = (byte) 1;
        d5dVar.addView(i5dVar3.w, zdf.c(-1.0f, -1));
        TLRPC.User user = i5dVar3.d;
        r7d r7dVar = new r7d(activity, user, e4dVar);
        i5dVar3.x = r7dVar;
        d5dVar.addView(r7dVar, zdf.c(-1.0f, -1));
        w7d w7dVar = new w7d(activity);
        byte b = 2;
        if (fk6.e(512)) {
            int i2 = j6c.a;
            Calendar calendar = Calendar.getInstance();
            calendar.setTimeInMillis(System.currentTimeMillis());
            int i3 = calendar.get(2);
            int i4 = calendar.get(5);
            calendar.get(12);
            calendar.get(11);
            if ((i3 == 11 && i4 >= 24 && i4 <= 31) || (i3 == 0 && i4 == 1)) {
                w7dVar.a = new l5b(0);
            }
        }
        i5dVar3.y = w7dVar;
        d5dVar.addView(w7dVar, zdf.c(220.0f, -1));
        d5dVar.addView(i5dVar3.g0);
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        new sf0(orientation, new int[]{-14994098, -14328963}).f(sud.g0(1), new o8c(i5dVar3, (byte) 1), 0L);
        q4d q4dVar = new q4d(activity);
        i5dVar3.c0 = q4dVar;
        q4dVar.setDelegate(new s4d(i5dVar3, b));
        i5dVar3.c0.d(1.0f, 1.0f);
        i5dVar3.e0 = true;
        e7d e7dVar2 = new e7d(activity, true, false);
        i5dVar3.h0 = e7dVar2;
        e7dVar2.d.setIsCamera(true);
        i5dVar3.h0.d.setUseCameraRotation(true);
        i5dVar3.c0.setOnTapListener(new u4d(i5dVar3, (byte) 1));
        i5dVar3.h0.d.setMirror(true);
        i5dVar3.c0.addView(i5dVar3.h0);
        q4d q4dVar2 = new q4d(activity);
        i5dVar3.d0 = q4dVar2;
        q4dVar2.W = true;
        q4dVar2.c(true, false);
        l5c l5cVar = new l5c(activity);
        i5dVar3.f0 = l5cVar;
        l5cVar.setEnableHardwareScaler(true);
        i5dVar3.f0.setIsCamera(false);
        i5dVar3.f0.setFpsReduction(30.0f);
        i5dVar3.f0.setScalingType(scalingType);
        i5dVar3.d0.addView(i5dVar3.f0, zdf.e(-1, -2, 17));
        i5dVar3.d0.setOnTapListener(new u4d(i5dVar3, b));
        i5dVar3.d0.setVisibility(8);
        d5dVar.addView(i5dVar3.c0, zdf.c(-2.0f, -2));
        d5dVar.addView(i5dVar3.d0);
        View view = new View(activity);
        i5dVar3.k0 = view;
        view.setBackground(new GradientDrawable(orientation, new int[]{0, lq2.o(-16777216, v18.K1)}));
        d5dVar.addView(i5dVar3.k0, zdf.e(-1, v18.p2, 80));
        View view2 = new View(activity);
        i5dVar3.l0 = view2;
        view2.setBackground(new GradientDrawable(orientation, new int[]{lq2.o(-16777216, v18.m1), 0}));
        d5dVar.addView(i5dVar3.l0, zdf.e(-1, v18.p2, 48));
        y6c y6cVar = new y6c((byte) 22, activity, i5dVar3);
        i5dVar3.R = y6cVar;
        y6cVar.setOrientation(0);
        i5dVar3.R.setPadding(0, 0, 0, cm.M(30.0f));
        i5dVar3.R.setClipToPadding(false);
        i5dVar3.R.setContentDescription(on6.M0(2131742820, null));
        i5dVar3.R.setOnClickListener(new u4d(i5dVar3, (byte) 3));
        i5dVar3.T = new w8(activity, e4dVar);
        FrameLayout frameLayout = new FrameLayout(activity);
        i5dVar3.S = frameLayout;
        frameLayout.addView(i5dVar3.T, zdf.d(-2, -2.0f, 3, 0.0f, 16.0f, 0.0f, 0.0f));
        i5dVar3.S.setVisibility(8);
        i5dVar3.S.setOnClickListener(new u4d(i5dVar3, (byte) 4));
        h7 h7Var = new h7(activity, e4dVar);
        i5dVar3.V = h7Var;
        h7Var.setOrientation(1);
        TextView textView = new TextView(activity);
        i5dVar3.W = textView;
        textView.setText(on6.M0(2131743009, null));
        i5dVar3.W.setTextSize(1, 15.0f);
        i5dVar3.W.setTypeface(cm.o());
        i5dVar3.W.setTextColor(-1);
        i5dVar3.W.setGravity(17);
        bz0 bz0Var = new bz0((byte) 9, activity, i5dVar3);
        i5dVar3.X = bz0Var;
        bz0Var.setTextSize(1, 15.0f);
        i5dVar3.X.setTextColor(-1);
        i5dVar3.X.setGravity(17);
        i5dVar3.X.setText(on6.a0("CallEmojiKeyTooltip", null, 2131752602, TextUtils.ellipsize(muc.k(user, true), i5dVar3.X.getPaint(), cm.M(300.0f), TextUtils.TruncateAt.END)));
        i5dVar3.V.setVisibility(8);
        i5dVar3.V.addView(i5dVar3.W);
        i5dVar3.V.addView(i5dVar3.X, zdf.k(0.0f, 8.0f, 0.0f, 0.0f, -2, -2));
        i5dVar3.V.setPadding(cm.M(18.0f), cm.M(80.0f), cm.M(18.0f), cm.M(18.0f));
        int i5 = 0;
        while (i5 < 4) {
            xf0 xf0Var = new xf0(activity);
            xf0[] xf0VarArr = i5dVar3.Z;
            xf0VarArr[i5] = xf0Var;
            xf0VarArr[i5].getImageReceiver().V0 = true;
            i5dVar3.R.addView(xf0VarArr[i5], zdf.k(i5 == 0 ? 0.0f : 6.0f, 0.0f, 0.0f, 0.0f, 25, 25));
            i5++;
        }
        e5d e5dVar = new e5d(i5dVar3, activity);
        i5dVar3.b0 = e5dVar;
        e5dVar.setOrientation(1);
        i5dVar3.b0.setFocusable(true);
        i5dVar3.b0.setFocusableInTouchMode(true);
        i5dVar3.H = new hz5(activity);
        ld0 ld0Var = new ld0((f6c) null);
        ld0Var.q(user);
        hz5 hz5Var = i5dVar3.H;
        int i6 = i5dVar3.a;
        hz5Var.b.m(qy5.m(i6, 0, user), null, ld0Var, user);
        i5dVar3.H.setRoundRadius(cm.M(135.0f) / 2);
        TextView textView2 = new TextView(activity);
        i5dVar3.I = textView2;
        textView2.setTextSize(1, 28.0f);
        i5dVar3.I.setText(m14.m(gz2.m(0, user.first_name, user.last_name), i5dVar3.I.getPaint().getFontMetricsInt(), false, null, 0));
        i5dVar3.I.setMaxLines(2);
        i5dVar3.I.setEllipsize(TextUtils.TruncateAt.END);
        i5dVar3.I.setTextColor(-1);
        i5dVar3.I.setGravity(1);
        i5dVar3.I.setImportantForAccessibility(2);
        i5dVar3.b0.addView(i5dVar3.I, zdf.t(-2, -2, 1, 8, 0, 8, 6));
        b7d b7dVar = new b7d(activity);
        b7dVar.a = new TextView[2];
        int i7 = 0;
        for (int i8 = 2; i7 < i8; i8 = 2) {
            b7dVar.a[i7] = new TextView(activity);
            b7dVar.a[i7].setTextSize(1, 15.0f);
            b7dVar.a[i7].setTextColor(-1);
            b7dVar.a[i7].setGravity(1);
            b7dVar.addView(b7dVar.a[i7]);
            i7++;
        }
        FrameLayout frameLayout2 = new FrameLayout(activity);
        b7dVar.c = frameLayout2;
        u39 u39Var = new u39(b7dVar, activity, e4dVar);
        u39Var.setTextSize(1, 15.0f);
        u39Var.setTextColor(-1);
        u39Var.setGravity(1);
        u39Var.setPadding(cm.M(12.0f), cm.M(2.0f), cm.M(12.0f), cm.M(2.0f));
        u39Var.setText(on6.M0(2131742735, null));
        frameLayout2.addView(u39Var, zdf.d(-2, -2.0f, 1, 0.0f, 0.0f, 0.0f, 0.0f));
        frameLayout2.setVisibility(8);
        b7dVar.addView(frameLayout2, zdf.d(-1, -2.0f, 0, 0.0f, 44.0f, 0.0f, 0.0f));
        TextView textView3 = new TextView(activity);
        b7dVar.b = textView3;
        textView3.setTextSize(1, 15.0f);
        textView3.setTextColor(-1);
        textView3.setGravity(1);
        b7dVar.addView(textView3, zdf.d(-1, -2.0f, 0, 0.0f, 22.0f, 0.0f, 0.0f));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(on6.M0(2131742771, null));
        SpannableString spannableString = new SpannableString(".");
        spannableString.setSpan(new n4d(new View[]{textView3}), 0, 1, 33);
        spannableStringBuilder.append((CharSequence) spannableString);
        textView3.setText(spannableStringBuilder);
        textView3.setVisibility(8);
        f7d f7dVar = new f7d(activity);
        b7dVar.d = f7dVar;
        b7dVar.addView(f7dVar, zdf.c(-2.0f, -1));
        i5dVar3.J = b7dVar;
        WeakHashMap weakHashMap2 = c2d.a;
        b7dVar.setImportantForAccessibility(4);
        i5dVar3.b0.addView(i5dVar3.J, zdf.t(-2, -2, 1, 0, 0, 0, 6));
        if (sharedState != null && sharedState.getUser() != null && sharedState.isConference() && sharedState.getGroupCall() != null) {
            h5d h5dVar = new h5d(activity);
            i5dVar3.K = h5dVar;
            long j = sharedState.getUser().id;
            ArrayList<TLRPC.GroupCallParticipant> groupParticipants = sharedState.getGroupParticipants();
            int i9 = sharedState.getGroupCall().participants_count;
            if (groupParticipants != null) {
                size = groupParticipants.size();
            } else if (i9 <= 0) {
                h5dVar.setVisibility(8);
                i5dVar3.b0.addView(i5dVar3.K, zdf.k(0.0f, 22.0f, 0.0f, 0.0f, -1, 30));
            } else {
                size = 0;
            }
            int max = Math.max(i9, size);
            int min = Math.min(3, groupParticipants == null ? 0 : groupParticipants.size());
            ce0 ce0Var = h5dVar.b;
            ce0Var.i(min);
            int i10 = 0;
            while (i10 < min) {
                ce0Var.j(i10, i6, ep7.s1(i6).b2(gl3.n(groupParticipants.get(i10).peer)));
                i10++;
                j = j;
            }
            long j2 = j;
            ce0Var.a(false, true);
            if (max == 1 && (groupParticipants == null || groupParticipants.size() == 0 || (groupParticipants.size() == 1 && gl3.n(groupParticipants.get(0).peer) == j2))) {
                h5dVar.setVisibility(8);
            } else {
                h5dVar.c = new y2c(on6.H(',', "Participants", max), 14.0f, cm.o());
                h5dVar.setVisibility(0);
                h5dVar.invalidate();
            }
            i5dVar3.b0.addView(i5dVar3.K, zdf.k(0.0f, 22.0f, 0.0f, 0.0f, -1, 30));
        }
        i5dVar3.b0.setClipChildren(false);
        i5dVar3.b0.setClipToPadding(false);
        i5dVar3.b0.setPadding(0, 0, 0, cm.M(15.0f));
        i5dVar3.Y = new o94(activity);
        i5dVar3.U = new iq0(activity, e4dVar);
        i5dVar3.Y.setAlpha(0.0f);
        i5dVar3.U.setVisibility(8);
        d5dVar.addView(i5dVar3.H, zdf.d(v18.h3, 204.0f, 1, 0.0f, 93.0f, 0.0f, 0.0f));
        d5dVar.addView(i5dVar3.b0, zdf.d(-1, -2.0f, 0, 0.0f, 135.0f, 0.0f, 0.0f));
        d5dVar.addView(i5dVar3.S, zdf.d(-2, -2.0f, 1, 0.0f, 0.0f, 0.0f, 0.0f));
        d5dVar.addView(i5dVar3.V, zdf.d(v18.a5, -2.0f, 49, 0.0f, 118.0f, 0.0f, 0.0f));
        d5dVar.addView(i5dVar3.R, zdf.d(-2, -2.0f, 1, 0.0f, 0.0f, 0.0f, 0.0f));
        d5dVar.addView(i5dVar3.Y, zdf.d(-1, 52.0f, 5, 0.0f, 0.0f, 0.0f, 0.0f));
        d5dVar.addView(i5dVar3.U, zdf.d(-1, -2.0f, 3, 0.0f, 380.0f, 0.0f, 0.0f));
        i5dVar3.m0 = new f4d(activity);
        i5dVar3.e = new c8d(activity, e4dVar);
        i5dVar3.f = new c8d(activity, e4dVar);
        i5dVar3.h = new c8d(activity, e4dVar);
        i5dVar3.n = new f5d(activity, 52.0f);
        i5dVar3.e.setTranslationY(cm.M(100.0f));
        i5dVar3.e.setScaleX(0.0f);
        i5dVar3.e.setScaleY(0.0f);
        i5dVar3.e.animate().setStartDelay(150L).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(250L).start();
        i5dVar3.f.setTranslationY(cm.M(100.0f));
        i5dVar3.f.setScaleX(0.0f);
        i5dVar3.f.setScaleY(0.0f);
        i5dVar3.f.animate().setStartDelay(166L).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(250L).start();
        i5dVar3.h.setTranslationY(cm.M(100.0f));
        i5dVar3.h.setScaleX(0.0f);
        i5dVar3.h.setScaleY(0.0f);
        i5dVar3.h.animate().setStartDelay(182L).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(250L).start();
        i5dVar3.n.setTranslationY(cm.M(100.0f));
        i5dVar3.n.setScaleX(0.0f);
        i5dVar3.n.setScaleY(0.0f);
        i5dVar3.n.animate().setStartDelay(198L).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(250L).start();
        i5dVar3.m0.addView(i5dVar3.e);
        i5dVar3.m0.addView(i5dVar3.f);
        i5dVar3.m0.addView(i5dVar3.h);
        i5dVar3.m0.addView(i5dVar3.n);
        o4 o4Var = new o4(activity);
        i5dVar3.i0 = o4Var;
        o4Var.setListener(new g5d(i5dVar3));
        i5dVar3.i0.setScaleX(1.15f);
        i5dVar3.i0.setScaleY(1.15f);
        d5dVar.addView(i5dVar3.m0, zdf.e(-1, -2, 80));
        float f = cm.R1() ? 100 : 27;
        d5dVar.addView(i5dVar3.i0, zdf.d(-1, 186.0f, 80, f, 0.0f, f, 0.0f));
        ImageView imageView = new ImageView(activity);
        i5dVar3.M = imageView;
        imageView.setBackground(j6c.c0(lq2.o(-1, 76), 1, -1));
        i5dVar3.M.setImageResource(R.drawable.msg_addcontact);
        i5dVar3.M.setPadding(cm.M(16.0f), cm.M(16.0f), cm.M(16.0f), cm.M(16.0f));
        d5dVar.addView(i5dVar3.M, zdf.e(56, 56, 53));
        nkf.a(i5dVar3.M);
        ImageView imageView2 = new ImageView(activity);
        i5dVar3.L = imageView2;
        imageView2.setBackground(j6c.c0(lq2.o(-1, 76), 1, -1));
        i5dVar3.L.setImageResource(R.drawable.msg_call_minimize_shadow);
        i5dVar3.L.setPadding(cm.M(16.0f), cm.M(16.0f), cm.M(16.0f), cm.M(16.0f));
        i5dVar3.L.setContentDescription(on6.M0(2131753742, null));
        d5dVar.addView(i5dVar3.L, zdf.e(56, 56, 51));
        nkf.a(i5dVar3.L);
        byte b2 = 6;
        d61 d61Var = new d61(activity, b2);
        i5dVar3.O = d61Var;
        d61Var.setContentDescription(on6.M0(2131742757, null));
        i5dVar3.O.setBackground(j6c.c0(lq2.o(-1, 76), 1, -1));
        i5dVar3.O.setPadding(cm.M(12.0f), cm.M(12.0f), cm.M(12.0f), cm.M(12.0f));
        d5dVar.addView(i5dVar3.O, zdf.d(56, 56.0f, 53, 0.0f, 56.0f, 0.0f, 0.0f));
        i5dVar3.O.setAlpha(0.0f);
        i5dVar3.O.setOnClickListener(new u4d(i5dVar3, (byte) 5));
        i5dVar3.L.setOnClickListener(new u4d(i5dVar3, b2));
        i5dVar3.M.setOnClickListener(new n0c(i5dVar3, activity, (byte) 16));
        if (i5dVar3.x0.b) {
            i5dVar3.L.setVisibility(8);
            i5dVar3.M.setVisibility(8);
        }
        w5d w5dVar = new w5d(activity);
        w5dVar.a = new HashMap();
        w5dVar.b = new ArrayList();
        w5dVar.c = new ArrayList();
        TextPaint textPaint = new TextPaint();
        w5dVar.r = textPaint;
        w5dVar.setOrientation(1);
        w5dVar.n = e4dVar;
        TransitionSet transitionSet = new TransitionSet();
        w5dVar.d = transitionSet;
        byte b3 = 5;
        transitionSet.addTransition(new Fade(2).setDuration(150L)).addTransition(new ChangeBounds().setDuration(200L)).addTransition(new j7(b3).setDuration(200L));
        transitionSet.setOrdering(0);
        textPaint.setTextSize(cm.M(14.0f));
        i5dVar3.P0 = w5dVar;
        w5dVar.setGravity(80);
        i5dVar3.P0.setOnViewsUpdated(new t4d(i5dVar3, b3));
        d5dVar.addView(i5dVar3.P0, zdf.d(-1, 200.0f, 80, 16.0f, 0.0f, 16.0f, 0.0f));
        v7d v7dVar = new v7d(activity, 3, e4dVar, true);
        v7dVar.r(true);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        v7dVar.O = alignment;
        v7dVar.d = -1L;
        v7dVar.u0 = new t4d(i5dVar3, b2);
        v7dVar.a0 = true;
        v7dVar.h = cm.M(320.0f);
        v7dVar.e = true;
        v7dVar.o(10.0f, 6.0f, 10.0f, 6.0f);
        v7dVar.s(8.0f);
        i5dVar3.Q0 = v7dVar;
        v7dVar.v(on6.M0(2131743774, null));
        d5dVar.addView(i5dVar3.Q0, zdf.d(-2, -2.0f, 80, 19.0f, 0.0f, 19.0f, 0.0f));
        v7d v7dVar2 = new v7d(activity, 1, e4dVar, false);
        v7dVar2.r(true);
        v7dVar2.O = alignment;
        v7dVar2.d = 4000L;
        v7dVar2.a0 = true;
        v7dVar2.h = cm.M(320.0f);
        v7dVar2.e = true;
        v7dVar2.o(10.0f, 6.0f, 10.0f, 6.0f);
        v7dVar2.s(8.0f);
        i5dVar3.R0 = v7dVar2;
        v7dVar2.v(on6.M0(2131742820, null));
        d5dVar.addView(i5dVar3.R0, zdf.d(-2, -2.0f, 1, 0.0f, 0.0f, 0.0f, 0.0f));
        i5dVar3.y();
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            if (!i5dVar3.X0) {
                TL_phone.PhoneCall phoneCall = sharedInstance.privateCall;
                i5dVar3.X0 = phoneCall != null && phoneCall.video;
            }
            i5dVar3.f();
        }
        b5dVar2.addView(d5dVar);
        if (z) {
            i5dVar3.I0 = 0.0f;
            i5dVar3.L0 = true;
            VoIPService sharedInstance2 = VoIPService.getSharedInstance();
            if (sharedInstance2 != null && sharedInstance2.getVideoState(false) == 2) {
                i5dVar3.g0.setStub(a6d.d().s);
                i5dVar3.h0.setStub(a6d.d().r);
            }
            i5dVar3.x0.setAlpha(0.0f);
            i5dVar3.y();
            i5dVar3.H0 = true;
            a6d.W = true;
            if (a6d.Y != null) {
                a6d.X.getClass();
                throw null;
            }
            i5dVar3.O0.d();
            cm.g3(new t4d(i5dVar3, (byte) 11), 32L);
        } else {
            i5dVar3.I0 = 1.0f;
            i5dVar3.x();
        }
        b6d.d();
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
        float f7 = a6d.d().d.x + a6d.d().I;
        float f8 = a6d.d().d.y + a6d.d().J;
        final float x = this.c0.getX();
        final float y = this.c0.getY();
        final float scaleX = this.c0.getScaleX();
        a6d.X.getClass();
        final float measuredWidth2 = f7 - ((this.g0.getMeasuredWidth() - (this.g0.getMeasuredWidth() * 0.25f)) / 2.0f);
        final float measuredHeight2 = f8 - ((this.g0.getMeasuredHeight() - (this.g0.getMeasuredHeight() * 0.25f)) / 2.0f);
        boolean z4 = this.p0;
        q4d q4dVar = this.c0;
        final float f9 = 0.0f;
        if (z4) {
            int measuredWidth3 = q4dVar.getMeasuredWidth();
            if (!this.q0 || measuredWidth3 == 0) {
                c = 0;
                f5 = 0.0f;
                measuredWidth = 1.0f;
                f6 = 1.0f;
                z3 = false;
            } else {
                f5 = (this.x0.getMeasuredWidth() / measuredWidth3) * 0.25f * 0.4f;
                c = 0;
                measuredWidth = fr1.f(a6d.d().f, 0.25f, 0.4f, (a6d.d().f * 0.25f) + (f7 - ((this.c0.getMeasuredWidth() - (this.c0.getMeasuredWidth() * f5)) / 2.0f))) - cm.M(4.0f);
                f6 = fr1.f(a6d.d().h, 0.25f, 0.4f, (a6d.d().h * 0.25f) + (f8 - ((this.c0.getMeasuredHeight() - (this.c0.getMeasuredHeight() * f5)) / 2.0f))) - cm.M(4.0f);
                z3 = true;
            }
            float f10 = f5;
            measuredHeight = f6;
            z2 = z3;
            f = f10;
        } else {
            c = 0;
            measuredWidth = f7 - ((q4dVar.getMeasuredWidth() - (this.c0.getMeasuredWidth() * 0.25f)) / 2.0f);
            measuredHeight = f8 - ((this.c0.getMeasuredHeight() - (this.c0.getMeasuredHeight() * 0.25f)) / 2.0f);
            f = 0.25f;
            z2 = true;
        }
        final float f11 = measuredWidth;
        final float M = this.p0 ? cm.M(4.0f) : 0.0f;
        final float M2 = (cm.M(4.0f) * 1.0f) / f;
        if (this.p0) {
            a6d.X.getClass();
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
            this.g0.setRoundCorners((cm.M(6.0f) * 1.0f) / 0.25f);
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
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: x4d
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float f13 = 1.0f - floatValue;
                i5d i5dVar = i5d.this;
                i5dVar.I0 = f13;
                i5dVar.x();
                if (z2) {
                    float f14 = (f * floatValue) + (scaleX * f13);
                    i5dVar.c0.setScaleX(f14);
                    i5dVar.c0.setScaleY(f14);
                    i5dVar.c0.setTranslationX((f11 * floatValue) + (x * f13));
                    i5dVar.c0.setTranslationY((measuredHeight * floatValue) + (y * f13));
                    i5dVar.c0.setCornerRadius((M2 * floatValue) + (M * f13));
                    i5dVar.c0.setAlpha((f9 * floatValue) + (1.0f * f13));
                }
                float f15 = (f12 * floatValue) + (1.0f * f13);
                i5dVar.g0.setScaleX(f15);
                i5dVar.g0.setScaleY(f15);
                float f16 = 0.0f * f13;
                float f17 = (measuredWidth2 * floatValue) + f16;
                float f18 = (measuredHeight2 * floatValue) + f16;
                i5dVar.g0.setTranslationX(f17);
                i5dVar.g0.setTranslationY(f18);
                i5dVar.g0.setRoundCorners(((cm.M(4.0f) * floatValue) * 1.0f) / f15);
                if (!i5dVar.c0.T) {
                    i5dVar.h0.d(false, floatValue);
                }
                i5dVar.x0.invalidate();
            }
        });
        return ofFloat;
    }

    public final void b() {
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().unregisterStateListener(this);
        }
        v18.e().n(this, v18.T4);
        v18.f(this.a).n(this, v18.R4);
        v18.e().n(this, v18.n4);
        v18.e().n(this, v18.F2);
        v18.e().n(this, v18.L5);
        tuc tucVar = this.Q;
        if (tucVar != null) {
            tucVar.dismiss();
            this.Q = null;
        }
    }

    public final void c(boolean z) {
        ValueAnimator ofFloat;
        if (this.E0 && this.F0 != z && this.A0) {
            this.F0 = z;
            r7d r7dVar = this.x;
            byte b = 1;
            if (r7dVar.O && z != r7dVar.I) {
                r7dVar.I = z;
                float[] fArr = {1.0f, 0.0f};
                if (z) {
                    // fill-array-data instruction
                    fArr[0] = 0.0f;
                    fArr[1] = 1.0f;
                    ofFloat = ValueAnimator.ofFloat(fArr);
                } else {
                    ofFloat = ValueAnimator.ofFloat(fArr);
                }
                r7dVar.c = ofFloat;
                ofFloat.addUpdateListener(new q7d(r7dVar, b));
                r7dVar.c.setInterpolator(i83.f);
                r7dVar.c.setDuration(200L);
                r7dVar.c.start();
            }
            if (z) {
                int i = hwa.b1;
                if (i < 2) {
                    hwa.b1 = i + 2;
                    SharedPreferences.Editor edit = ep7.e1().edit();
                    edit.putInt("callEncryptionHintDisplayedCount", hwa.b1);
                    edit.apply();
                }
                this.R0.f(true);
                cm.r(this.V0);
                this.U0 = false;
                if (this.H.getVisibility() == 0) {
                    this.H.animate().setStartDelay(0L).translationY(cm.M(48.0f)).scaleY(0.1f).scaleX(0.1f).alpha(0.0f).setDuration(200L).setInterpolator(i83.f).start();
                }
                this.S.animate().setListener(null).cancel();
                this.S.setVisibility(0);
                this.S.setAlpha(0.0f);
                this.S.setScaleX(0.3f);
                this.S.setScaleY(0.3f);
                this.S.animate().alpha(1.0f).scaleY(1.0f).scaleX(1.0f).setDuration(340L).setInterpolator(i83.g).start();
                ViewPropertyAnimator translationY = this.R.animate().scaleX(1.72f).scaleY(1.72f).translationY(cm.M(140.0f));
                i83 i83Var = i83.f;
                wz8.u(translationY, i83Var, 400L);
                this.V.animate().setListener(null).cancel();
                this.V.setVisibility(0);
                this.V.setTranslationY(-cm.M(120.0f));
                this.V.setScaleX(0.7f);
                this.V.setScaleY(0.7f);
                this.V.setAlpha(0.0f);
                this.V.animate().alpha(1.0f).translationY(0.0f).scaleX(1.0f).scaleY(1.0f).setDuration(400L).setListener(new y4d(this, (byte) 3)).setInterpolator(i83Var).start();
            } else {
                if (this.H.getVisibility() == 0) {
                    this.H.animate().setStartDelay(50L).translationY(0.0f).scaleX(1.0f).scaleY(1.0f).alpha(1.0f).setDuration(250L).setInterpolator(i83.f).start();
                }
                this.S.animate().setListener(null).cancel();
                ViewPropertyAnimator duration = this.S.animate().alpha(0.0f).scaleY(0.3f).scaleX(0.3f).setDuration(230L);
                i83 i83Var2 = i83.f;
                duration.setInterpolator(i83Var2).setListener(new ro4(this.S)).start();
                this.R.animate().scaleX(1.0f).scaleY(1.0f).translationY(0.0f).setInterpolator(i83Var2).setDuration(280L).start();
                this.V.animate().setListener(null).cancel();
                this.V.animate().alpha(0.0f).scaleY(0.7f).scaleX(0.7f).translationY(-cm.M(120.0f)).setListener(new y4d(this, (byte) 4)).setDuration(250L).setInterpolator(i83Var2).start();
            }
            this.t0 = this.s0;
            y();
        }
    }

    public final void d() {
        this.x0.b();
    }

    @Override // r18
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v18.R4) {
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
        if (i == v18.n4) {
            v(true);
            return;
        }
        if (i == v18.F2) {
            this.x0.b();
            return;
        }
        if (i == v18.T4) {
            this.H.setAmplitude(((Float) objArr[0]).floatValue() * 15.0f);
            return;
        }
        if (i == v18.L5) {
            boolean booleanValue = ((Boolean) objArr[0]).booleanValue();
            this.j0 = booleanValue;
            if (booleanValue) {
                this.H.b(true, true);
            }
        }
    }

    public final void e() {
        i5d i5dVar;
        byte b = 0;
        if (this.j1) {
            this.j1 = false;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
            this.l1 = ofFloat;
            i5dVar = this;
            ofFloat.addUpdateListener(new e15(i5dVar, this.i1, this.b1, this.c1, (byte) 2));
            i5dVar.l1.addListener(new y4d(i5dVar, b));
            i5dVar.l1.setDuration(350L);
            i5dVar.l1.setInterpolator(i83.f);
            i5dVar.l1.start();
        } else {
            i5dVar = this;
        }
        i5dVar.k1 = false;
        i5dVar.d1 = false;
    }

    public final void f() {
        this.h0.d.b(VideoCapturerDevice.getEglBase().getEglBaseContext(), new z4d(this));
        this.g0.d.c(VideoCapturerDevice.getEglBase().getEglBaseContext(), new a5d(this), EglBase.CONFIG_PLAIN, new k5d());
        this.f0.b(VideoCapturerDevice.getEglBase().getEglBaseContext(), null);
    }

    public final void g() {
        if (this.J0 || this.H0) {
            return;
        }
        c5d c5dVar = this.r0;
        if (c5dVar != null) {
            c5dVar.a(false, false);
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
                i5d i5dVar = p1;
                a6d.f(i5dVar.b, i5dVar.a, i5dVar.x0.getMeasuredWidth(), measuredHeight, 1);
                WindowInsets windowInsets = p1.u0;
                if (windowInsets != null) {
                    a6d.Z = windowInsets.getSystemWindowInsetTop();
                    p1.u0.getSystemWindowInsetBottom();
                }
            }
            if (a6d.d() != null) {
                ViewPropertyAnimator duration = this.O.animate().alpha(0.0f).setDuration(150L);
                i83 i83Var = i83.f;
                duration.setInterpolator(i83Var).start();
                this.L.animate().alpha(0.0f).setDuration(150L).setInterpolator(i83Var).start();
                this.M.animate().alpha(0.0f).setDuration(150L).setInterpolator(i83Var).start();
                this.R.animate().alpha(0.0f).setDuration(150L).setInterpolator(i83Var).start();
                this.b0.animate().alpha(0.0f).setDuration(150L).setInterpolator(i83Var).start();
                this.m0.animate().alpha(0.0f).setDuration(350L).setInterpolator(i83Var).start();
                this.k0.animate().alpha(0.0f).setDuration(350L).setInterpolator(i83Var).start();
                this.l0.animate().alpha(0.0f).setDuration(350L).setInterpolator(i83Var).start();
                this.d0.animate().alpha(0.0f).setDuration(350L).setInterpolator(i83Var).start();
                this.P0.animate().alpha(0.0f).setDuration(350L).setInterpolator(i83Var).start();
                a6d.W = true;
                this.H0 = true;
                ValueAnimator a = a(false);
                this.O0.d();
                a.addListener(new y4d(this, b));
                a.setDuration(350L);
                a.setInterpolator(i83Var);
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
        this.n.c(R.drawable.calls_decline, -1, -1041108, 1.0f, true, on6.M0(2131742929, null), false, false);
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
        final int M = cm.M(24.0f);
        final int M2 = cm.M(62.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: v4d
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator3) {
                float floatValue = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                i5d i5dVar = i5d.this;
                i5dVar.i0.setTranslationY(M2 * floatValue);
                int i = (int) (marginEnd - ((r0 + M) * floatValue));
                ViewGroup.MarginLayoutParams marginLayoutParams2 = marginLayoutParams;
                marginLayoutParams2.leftMargin = i;
                marginLayoutParams2.rightMargin = i;
                i5dVar.i0.requestLayout();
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
        animatorSet.addListener(new sf8((Object) this, (Object) runnable, (byte) 24));
        animatorSet.start();
        cm.g3(new t4d(this, (byte) 7), 133L);
    }

    public final void j(c8d c8dVar, VoIPService voIPService) {
        if (!this.q0) {
            c8dVar.d(2, false, false);
            c8dVar.setOnBtnClickedListener(null);
            c8dVar.setEnabled(false);
        } else {
            c8dVar.setEnabled(true);
            if (voIPService.isFrontFaceCamera()) {
                c8dVar.d(2, !voIPService.isSwitchingCamera(), false);
            } else {
                c8dVar.d(2, voIPService.isSwitchingCamera(), false);
            }
            c8dVar.setOnBtnClickedListener(new xj8((Object) this, (Object) voIPService, (Object) c8dVar, (byte) 19));
        }
    }

    public final void k(c8d c8dVar, VoIPService voIPService, boolean z) {
        c8dVar.d(1, voIPService.isMicMute(), false);
        q4d q4dVar = this.c0;
        boolean isMicMute = voIPService.isMicMute();
        ValueAnimator valueAnimator = q4dVar.j0;
        if (z) {
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(q4dVar.O, isMicMute ? 1.0f : 0.0f);
            q4dVar.j0 = ofFloat;
            ofFloat.addUpdateListener(q4dVar.k0);
            q4dVar.j0.setDuration(150L);
            q4dVar.j0.start();
        } else {
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            q4dVar.O = isMicMute ? 1.0f : 0.0f;
            q4dVar.invalidate();
        }
        c8dVar.setOnBtnClickedListener(new s4d(this, (byte) 4));
    }

    public final void l(final c8d c8dVar, final VoIPService voIPService) {
        VoipAudioManager voipAudioManager = VoipAudioManager.get();
        final int i = 0;
        if (voIPService.isBluetoothOn()) {
            c8dVar.d(4, false, false);
            i = 2;
        } else if (voipAudioManager.isSpeakerphoneOn()) {
            c8dVar.d(5, true, false);
        } else {
            c8dVar.d(5, false, false);
            i = 1;
        }
        c8dVar.setEnabled(true);
        c8dVar.setOnBtnClickedListener(new a8d() { // from class: w4d
            @Override // a8d
            public final void c(b8d b8dVar) {
                if (VoIPService.getSharedInstance() != null) {
                    i5d i5dVar = i5d.this;
                    cm.r(i5dVar.V0);
                    i5dVar.U0 = false;
                    VoIPService.getSharedInstance().toggleSpeakerphoneOrShowRouteSheet(i5dVar.b, false, Integer.valueOf(i));
                    i5dVar.l(c8dVar, voIPService);
                }
            }
        });
    }

    public final void m(c8d c8dVar, VoIPService voIPService, boolean z) {
        if (!((this.q0 || this.p0) ? true : voIPService.isVideoAvailable())) {
            c8dVar.d(3, true, false);
            c8dVar.setOnClickListener(null);
            c8dVar.setEnabled(false);
            return;
        }
        if (!this.q0) {
            c8dVar.d(3, true, z);
        } else if (voIPService.isScreencast()) {
            c8dVar.d(3, false, z);
        } else {
            c8dVar.d(3, false, z);
        }
        c8dVar.setOnBtnClickedListener(new s4d(this, (byte) 5));
        c8dVar.setEnabled(true);
    }

    public final void o(boolean z, boolean z2) {
        boolean z3 = (this.q0 || this.p0) ? false : true;
        hz5 hz5Var = this.H;
        byte b = 8;
        if (!z) {
            hz5Var.animate().setListener(null).cancel();
            this.H.setTranslationY(0.0f);
            this.H.setAlpha(1.0f);
            this.H.setScaleX(1.0f);
            this.H.setScaleY(1.0f);
            this.H.setVisibility(z3 ? 0 : 8);
        } else if (z3) {
            if (hz5Var.getTag() == null) {
                this.H.animate().setListener(null).cancel();
                this.H.setVisibility(0);
                if (!this.F0) {
                    hz5 hz5Var2 = this.H;
                    if (z2) {
                        hz5Var2.setAlpha(0.0f);
                        this.H.animate().alpha(1.0f).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(150L).setInterpolator(i83.f).start();
                    } else {
                        hz5Var2.setAlpha(0.0f);
                        this.H.setTranslationY(-cm.M(135.0f));
                        this.H.animate().alpha(1.0f).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(150L).setInterpolator(i83.f).start();
                    }
                } else if (z2) {
                    this.H.setAlpha(0.0f);
                    this.H.setTranslationY(cm.M(48.0f));
                    this.H.setScaleX(0.1f);
                    this.H.setScaleY(0.1f);
                }
            }
        } else if (hz5Var.getTag() != null) {
            this.H.animate().setListener(null).cancel();
            this.H.setTranslationY(0.0f);
            this.H.animate().alpha(0.0f).setDuration(150L).scaleX(0.1f).scaleY(0.1f).setInterpolator(i83.f).setListener(new y4d(this, b)).start();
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
        b6d.d();
        y();
    }

    @Override // org.telegram.messenger.voip.VoIPService.StateListener
    public final void onSignalBarsCountChanged(int i) {
        u7d u7dVar;
        if (i > 0) {
            this.m1 = true;
        }
        if (this.J == null || (u7dVar = this.w) == null) {
            return;
        }
        int i2 = u7dVar.c0;
        byte b = 2;
        if ((i2 == 2 || i2 == 3) && this.m1) {
            cm.g3(new pvc(this, i, b), 400L);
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
        w93 w93Var = new w93(0, null, this.b);
        boolean[] zArr = new boolean[3];
        w93Var.V = on6.M0(2131742926, null);
        w93Var.X = charSequence;
        w93Var.p0 = on6.M0(2131747437, null);
        w93Var.q0 = null;
        w93Var.show();
        for (int i = 0; i < 3; i++) {
            if (zArr[i] && (textView = (TextView) w93Var.d(-(i + 1))) != null) {
                m7c.X(textView, j6c.k7, w93Var.m1);
            }
        }
        w93Var.setCanceledOnTouchOutside(true);
        w93Var.setOnDismissListener(new rp8(this, (byte) 15));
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
        q4d q4dVar = this.c0;
        if (i != 0) {
            boolean z2 = (q4dVar.getTag() == null || ((Integer) this.c0.getTag()).intValue() == 0) ? false : z;
            q4d q4dVar2 = this.c0;
            if (!z) {
                q4dVar2.setVisibility(0);
            } else if (q4dVar2.getTag() != null && ((Integer) this.c0.getTag()).intValue() == 0) {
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
                animatorSet3.playTogether(ObjectAnimator.ofFloat(this.c0, (Property<q4d, Float>) View.ALPHA, 0.0f, 1.0f), ObjectAnimator.ofFloat(this.c0, (Property<q4d, Float>) View.SCALE_X, 0.7f, 1.0f), ObjectAnimator.ofFloat(this.c0, (Property<q4d, Float>) View.SCALE_Y, 0.7f, 1.0f));
                this.D0 = animatorSet3;
                animatorSet3.setDuration(150L).start();
            }
            if (this.c0.getTag() == null || ((Integer) this.c0.getTag()).intValue() != 2) {
                q4d q4dVar3 = this.c0;
                if (q4dVar3.H < 0.0f) {
                    q4dVar3.d(1.0f, 1.0f);
                    this.e0 = true;
                }
            }
            this.c0.c(i == 2, z2);
            this.e0 = i != 2;
        } else if (!z) {
            q4dVar.setVisibility(8);
        } else if (q4dVar.getTag() != null && ((Integer) this.c0.getTag()).intValue() != 0) {
            AnimatorSet animatorSet4 = this.D0;
            if (animatorSet4 != null) {
                animatorSet4.removeAllListeners();
                this.D0.cancel();
            }
            AnimatorSet animatorSet5 = new AnimatorSet();
            q4d q4dVar4 = this.c0;
            animatorSet5.playTogether(ObjectAnimator.ofFloat(q4dVar4, (Property<q4d, Float>) View.ALPHA, q4dVar4.getAlpha(), 0.0f));
            if (this.c0.getTag() != null && ((Integer) this.c0.getTag()).intValue() == 2) {
                q4d q4dVar5 = this.c0;
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(q4dVar5, (Property<q4d, Float>) View.SCALE_X, q4dVar5.getScaleX(), 0.7f);
                q4d q4dVar6 = this.c0;
                animatorSet5.playTogether(ofFloat, ObjectAnimator.ofFloat(q4dVar6, (Property<q4d, Float>) View.SCALE_Y, q4dVar6.getScaleX(), 0.7f));
            }
            this.D0 = animatorSet5;
            animatorSet5.addListener(new y4d(this, (byte) 7));
            this.D0.setDuration(250L).setInterpolator(i83.f);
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
                i83 i83Var = i83.f;
                translationY.setInterpolator(i83Var).start();
                this.J.animate().alpha(1.0f).setDuration(150L).translationY(0.0f).setInterpolator(i83Var).start();
                this.O.animate().alpha(1.0f).translationY(0.0f).setDuration(150L).setInterpolator(i83Var).start();
                this.L.animate().alpha(1.0f).translationY(0.0f).setDuration(150L).setInterpolator(i83Var).start();
                this.M.animate().alpha(1.0f).translationY(0.0f).setDuration(150L).setInterpolator(i83Var).start();
                this.R.animate().alpha(1.0f).translationY(0.0f).setDuration(150L).setInterpolator(i83Var).start();
                this.m0.animate().alpha(1.0f).translationY(0.0f).setDuration(150L).setInterpolator(i83Var).start();
                this.k0.animate().alpha(1.0f).setDuration(150L).setInterpolator(i83Var).start();
                this.l0.animate().alpha(1.0f).setDuration(150L).setInterpolator(i83Var).start();
                ValueAnimator ofFloat = ValueAnimator.ofFloat(this.B0, 1.0f);
                this.S0 = ofFloat;
                ofFloat.addUpdateListener(grbVar);
                this.S0.setDuration(150L).setInterpolator(i83Var);
                this.S0.start();
                this.m0.setEnabled(true);
            }
        } else if (z2) {
            ViewPropertyAnimator duration = this.O.animate().alpha(0.0f).translationY(-cm.M(10.0f)).setDuration(150L);
            i83 i83Var2 = i83.f;
            duration.setInterpolator(i83Var2).start();
            this.L.animate().alpha(0.0f).translationY(-cm.M(10.0f)).setDuration(150L).setInterpolator(i83Var2).start();
            this.M.animate().alpha(0.0f).translationY(-cm.M(10.0f)).setDuration(150L).setInterpolator(i83Var2).start();
            this.R.animate().alpha(0.0f).translationY(-cm.M(10.0f)).setDuration(150L).setInterpolator(i83Var2).start();
            this.I.animate().alpha(0.0f).setDuration(150L).translationY(-cm.M(10.0f)).setInterpolator(i83Var2).start();
            this.J.animate().alpha(0.0f).setDuration(150L).translationY(-cm.M(10.0f)).setInterpolator(i83Var2).start();
            this.m0.animate().alpha(0.0f).translationY(cm.M(10.0f)).setDuration(150L).setInterpolator(i83Var2).start();
            this.k0.animate().alpha(0.0f).setDuration(150L).setInterpolator(i83Var2).start();
            this.l0.animate().alpha(0.0f).setDuration(150L).setInterpolator(i83Var2).start();
            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(this.B0, 0.0f);
            this.S0 = ofFloat2;
            ofFloat2.addUpdateListener(grbVar);
            this.S0.setDuration(150L).setInterpolator(i83Var2);
            this.S0.start();
            cm.r(this.V0);
            this.U0 = false;
            this.m0.setEnabled(false);
            this.R0.f(true);
            i = v18.f2;
            this.A0 = z;
            b5d b5dVar = this.x0;
            if (z) {
                b5dVar.setSystemUiVisibility(b5dVar.getSystemUiVisibility() | 4);
            } else {
                b5dVar.setSystemUiVisibility(b5dVar.getSystemUiVisibility() & (-5));
            }
            this.P0.animate().translationY((-cm.M(16.0f)) - (this.A0 ? cm.M(80.0f) : 0)).setDuration(150L).setStartDelay(i).setInterpolator(i83.f).start();
        }
        i = 0;
        this.A0 = z;
        b5d b5dVar2 = this.x0;
        if (z) {
        }
        this.P0.animate().translationY((-cm.M(16.0f)) - (this.A0 ? cm.M(80.0f) : 0)).setDuration(150L).setStartDelay(i).setInterpolator(i83.f).start();
    }

    public final void s() {
        if (VoIPService.getSharedInstance() != null) {
            t4d t4dVar = this.V0;
            cm.r(t4dVar);
            this.U0 = false;
            if (this.C0 && this.A0) {
                cm.g3(t4dVar, 3000L);
                this.U0 = true;
            }
        }
    }

    public final void t() {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            if (this.z0.isTouchExplorationEnabled()) {
                this.s.announceForAccessibility(!this.q0 ? on6.M0(2131754727, null) : on6.M0(2131754728, null));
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
                c5d c5dVar = new c5d(this, this.s.getContext(), r0[0], r0[1]);
                this.r0 = c5dVar;
                WindowInsets windowInsets = this.u0;
                if (windowInsets != null) {
                    c5dVar.setBottomPadding(windowInsets.getSystemWindowInsetBottom());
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
                i83 i83Var = i83.f;
                transitionSet.addTransition(duration.setInterpolator(i83Var)).addTransition(new ChangeBounds().setDuration(250L).setInterpolator(i83Var));
                transitionSet.excludeChildren(h7d.class, true);
                transitionSet.excludeChildren(c8d.class, true);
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
                this.n.c(R.drawable.calls_decline, -1, -1041108, 1.0f, true, on6.M0(2131742929, null), false, z);
                this.n.setOnClickListener(new u4d(this, null == true ? 1 : 0));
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
    /* JADX WARN: Type inference failed for: r0v17, types: [xf0] */
    /* JADX WARN: Type inference failed for: r0v18, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r0v19 */
    /* JADX WARN: Type inference failed for: r0v20, types: [rm] */
    /* JADX WARN: Type inference failed for: r0v35 */
    /* JADX WARN: Type inference failed for: r2v19, types: [xf0] */
    /* JADX WARN: Type inference failed for: r2v20, types: [xf0] */
    /* JADX WARN: Type inference failed for: r2v3, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r2v5, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r2v6, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r2v7, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r2v8, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r2v9, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r3v12, types: [int] */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v25 */
    /* JADX WARN: Type inference failed for: r6v0, types: [xf0[]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void v(boolean z) {
        VoIPService sharedInstance;
        byte[] bArr;
        ?? r6;
        Drawable[] drawableArr;
        boolean z2;
        im imVar;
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
            pj4.g(e, false);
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
                m14.k(emojifyForCall[i2]);
                i14 g = m14.g(emojifyForCall[i2]);
                if (g != null) {
                    g.setBounds(z3 ? 1 : 0, z3 ? 1 : 0, cm.M(40.0f), cm.M(40.0f));
                    g.b();
                    int[] iArr = new int[1];
                    TextPaint textPaint = new TextPaint(1);
                    textPaint.setTextSize(cm.M(28.0f));
                    CharSequence m = m14.m(emojifyForCall[i2], textPaint.getFontMetricsInt(), z3, iArr, z3 ? 1 : 0);
                    boolean z4 = m instanceof Spannable;
                    int i3 = this.a;
                    if (z4) {
                        Spannable spannable = (Spannable) m;
                        j14[] j14VarArr = (j14[]) spannable.getSpans(z3 ? 1 : 0, spannable.length(), j14.class);
                        cn[] cnVarArr = (cn[]) spannable.getSpans(z3 ? 1 : 0, spannable.length(), cn.class);
                        if (j14VarArr != null) {
                            if ((iArr[z3 ? 1 : 0] - j14VarArr.length) - (cnVarArr == null ? z3 ? 1 : 0 : cnVarArr.length) <= 0) {
                                int length = j14VarArr.length;
                                int i4 = z3 ? 1 : 0;
                                ?? r3 = z3;
                                while (i4 < length) {
                                    j14 j14Var = j14VarArr[i4];
                                    TLRPC.TL_inputStickerSetShortName tL_inputStickerSetShortName = new TLRPC.TL_inputStickerSetShortName();
                                    tL_inputStickerSetShortName.short_name = "StaticEmoji";
                                    TLRPC.TL_messages_stickerSet m0 = l47.d0(i3).m0(tL_inputStickerSetShortName, Integer.valueOf((int) r3), false, true, new nx9(this, (byte) 27));
                                    if (m0 != null) {
                                        String replace = j14Var.d.replace("️", "");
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
                                            if (TextUtils.equals(ug7.V(document, null, null).replace("️", ""), replace)) {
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
                            if ((drawable instanceof rm) && ((rm) drawable).h() == document.id) {
                                r0 = (rm) drawableArr[i2];
                            } else {
                                rm rmVar = new rm(21, i3, document);
                                drawableArr[i2] = rmVar;
                                r0 = rmVar;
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
                if (drawable2 instanceof i14) {
                    z2 = ((i14) drawable2).a();
                } else {
                    if ((drawable2 instanceof rm) && (imVar = ((rm) drawable2).k) != null) {
                        Drawable drawable3 = imVar.e0;
                        if (!(drawable3 instanceof i14) || ((i14) drawable3).a()) {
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
                            wz8.u(r6[i8].animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f), i83.k, 250L);
                        }
                    }
                }
                this.R0.postDelayed(new t4d(this, (byte) 9), 1000L);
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
        d61 d61Var = this.O;
        if (i2 != i) {
            cm.O3(d61Var, i);
        } else {
            d61Var.setImageResource(i);
        }
        this.N = i;
    }

    public final void x() {
        this.n0.setColor(lq2.o(-16777216, (int) (this.B0 * 102.0f * this.I0)));
        this.o0.setColor(lq2.o(-16777216, (int) (127.5f * this.I0)));
        d5d d5dVar = this.s;
        if (d5dVar != null) {
            d5dVar.invalidate();
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:14:0x0038. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0839  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0913  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0967  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0a06  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x063e  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x0a50  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x0a71  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x0b34  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x0b85  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x0bd5  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x0bf3  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x0cba  */
    /* JADX WARN: Removed duplicated region for block: B:281:0x0d31  */
    /* JADX WARN: Removed duplicated region for block: B:286:0x0d4c A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:291:0x0d57  */
    /* JADX WARN: Removed duplicated region for block: B:294:0x0d5e  */
    /* JADX WARN: Removed duplicated region for block: B:299:0x0d8b  */
    /* JADX WARN: Removed duplicated region for block: B:302:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:303:0x0d70  */
    /* JADX WARN: Removed duplicated region for block: B:309:0x0c6a  */
    /* JADX WARN: Removed duplicated region for block: B:313:0x0be8  */
    /* JADX WARN: Removed duplicated region for block: B:318:0x0b7d  */
    /* JADX WARN: Removed duplicated region for block: B:328:0x0aab  */
    /* JADX WARN: Removed duplicated region for block: B:331:0x0acf  */
    /* JADX WARN: Removed duplicated region for block: B:332:0x0aee  */
    /* JADX WARN: Removed duplicated region for block: B:333:0x0ac3  */
    /* JADX WARN: Removed duplicated region for block: B:334:0x0a7d  */
    /* JADX WARN: Removed duplicated region for block: B:340:0x0b9d  */
    /* JADX WARN: Removed duplicated region for block: B:346:0x09da  */
    /* JADX WARN: Removed duplicated region for block: B:359:0x08c8  */
    /* JADX WARN: Removed duplicated region for block: B:382:0x07bd  */
    /* JADX WARN: Removed duplicated region for block: B:384:0x0744  */
    /* JADX WARN: Removed duplicated region for block: B:396:0x0729  */
    /* JADX WARN: Removed duplicated region for block: B:405:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0727  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0736  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x07b6  */
    /* JADX WARN: Type inference failed for: r3v61 */
    /* JADX WARN: Type inference failed for: r3v65 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void y() {
        TLRPC.User user;
        boolean z;
        int i;
        boolean z2;
        boolean z3;
        int M;
        int i2;
        boolean z4;
        float f;
        int i3;
        VoIPService voIPService;
        int childsHight;
        q4d q4dVar;
        q4d q4dVar2;
        boolean z5;
        boolean z6;
        boolean z7;
        e7d e7dVar;
        VideoSink videoSink;
        boolean isMicMute;
        int i4;
        int remoteAudioState;
        int i5;
        int remoteVideoState;
        boolean z8;
        TL_phone.PhoneCall phoneCall;
        VoIPService.SharedUIParams sharedUIParams;
        long j;
        i83 i83Var;
        Layout layout;
        int lineCount;
        float f2;
        float f3;
        TL_phone.PhoneCall phoneCall2;
        float f4;
        boolean z9;
        boolean z10;
        TextView textView;
        int i6;
        if (this.J0 || this.H0) {
            return;
        }
        boolean z11 = true;
        byte b = 0;
        boolean z12 = this.t0 != -1;
        VoIPServiceState sharedState = VoIPService.getSharedState();
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        int i7 = this.s0;
        byte b2 = 17;
        TLRPC.User user2 = this.d;
        int i8 = 2;
        if (i7 == 1 || i7 == 2) {
            user = user2;
            this.J.b(on6.M0(2131742937, null), true, z12);
        } else {
            if (i7 != 3) {
                if (i7 == 4) {
                    user = user2;
                    this.J.b(on6.M0(2131742926, null), false, z12);
                    VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                    String lastError = sharedInstance2 != null ? sharedInstance2.getLastError() : Instance.ERROR_UNKNOWN;
                    if (TextUtils.equals(lastError, Instance.ERROR_UNKNOWN)) {
                        cm.g3(new t4d(this, (byte) 2), 1000L);
                    } else if (TextUtils.equals(lastError, Instance.ERROR_INCOMPATIBLE)) {
                        p(cm.V2(on6.a0("VoipPeerIncompatible", null, 2131742781, gz2.m(0, user.first_name, user.last_name))));
                    } else if (TextUtils.equals(lastError, Instance.ERROR_PEER_OUTDATED)) {
                        if (this.X0) {
                            String a0 = on6.a0("VoipPeerVideoOutdated", null, 2131742779, muc.k(user, true));
                            boolean[] zArr = new boolean[1];
                            w93 w93Var = new w93(0, null, this.b);
                            boolean[] zArr2 = new boolean[3];
                            w93Var.V = on6.M0(2131742926, null);
                            w93Var.X = cm.V2(a0);
                            String M0 = on6.M0(2131752564, null);
                            s4d s4dVar = new s4d(this, (byte) 1);
                            w93Var.r0 = M0;
                            w93Var.s0 = s4dVar;
                            String M02 = on6.M0(2131742778, null);
                            g8a g8aVar = new g8a((Object) this, (Object) zArr, (byte) 27);
                            w93Var.p0 = M02;
                            w93Var.q0 = g8aVar;
                            w93Var.show();
                            for (int i9 = 0; i9 < 3; i9++) {
                                if (zArr2[i9] && (textView = (TextView) w93Var.d(-(i9 + 1))) != null) {
                                    m7c.X(textView, j6c.k7, w93Var.m1);
                                }
                            }
                            w93Var.setCanceledOnTouchOutside(true);
                            w93Var.setOnDismissListener(new cg(this, zArr, (byte) 17));
                        } else {
                            p(cm.V2(on6.a0("VoipPeerOutdated", null, 2131742780, muc.k(user, true))));
                        }
                    } else if (TextUtils.equals(lastError, Instance.ERROR_PRIVACY)) {
                        p(cm.V2(on6.a0(null, null, 2131752581, gz2.m(0, user.first_name, user.last_name))));
                        ek.i0(this.b, this.a, user.id);
                    } else if (TextUtils.equals(lastError, Instance.ERROR_AUDIO_IO)) {
                        p("Error initializing audio hardware");
                    } else if (TextUtils.equals(lastError, Instance.ERROR_LOCALIZED)) {
                        this.x0.b();
                    } else if (TextUtils.equals(lastError, Instance.ERROR_CONNECTION_SERVICE)) {
                        p(on6.M0(2131742928, null));
                    } else {
                        cm.g3(new t4d(this, (byte) 1), 1000L);
                    }
                } else if (i7 != 5) {
                    switch (i7) {
                        case 11:
                            boolean z13 = sharedInstance != null && sharedInstance.hasRate();
                            this.h0.c();
                            if (!z13 || this.J0) {
                                user = user2;
                                cm.g3(new t4d(this, (byte) 0), 200L);
                                break;
                            } else {
                                if (this.A0) {
                                    int[] iArr = new int[2];
                                    int i10 = cm.q.x;
                                    this.n.getLocationOnScreen(iArr);
                                    int measuredWidth = ((i10 - iArr[0]) - ((this.n.getMeasuredWidth() - cm.M(52.0f)) / 2)) - cm.M(52.0f);
                                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.Y.getLayoutParams();
                                    marginLayoutParams.rightMargin = measuredWidth;
                                    marginLayoutParams.leftMargin = measuredWidth;
                                    this.Y.setTranslationY(iArr[1]);
                                    this.Y.setAlpha(1.0f);
                                    this.Y.setLayoutParams(marginLayoutParams);
                                    i6 = 3;
                                    user = user2;
                                    this.m0.animate().alpha(0.0f).setDuration(80L).start();
                                    cm.g3(new gyc(this, sharedInstance, b2), 2L);
                                } else {
                                    i6 = 3;
                                    user = user2;
                                    this.m0.setVisibility(8);
                                    FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.Y.getLayoutParams();
                                    layoutParams.rightMargin = cm.M(18.0f);
                                    layoutParams.leftMargin = cm.M(18.0f);
                                    int M2 = cm.M(36.0f);
                                    layoutParams.bottomMargin = M2;
                                    WindowInsets windowInsets = this.u0;
                                    if (windowInsets != null) {
                                        layoutParams.bottomMargin = windowInsets.getSystemWindowInsetBottom() + M2;
                                    }
                                    layoutParams.gravity = 80;
                                    this.Y.setLayoutParams(layoutParams);
                                    this.Y.animate().alpha(1.0f).setDuration(250L).start();
                                    this.Y.a(new r4d(this, sharedInstance, b), false);
                                }
                                this.U.setVisibility(0);
                                iq0 iq0Var = this.U;
                                s4d s4dVar2 = new s4d(this, b);
                                ri9[] ri9VarArr = (ri9[]) iq0Var.d;
                                iq0Var.e = s4dVar2;
                                gfa gfaVar = (gfa) iq0Var.c;
                                gfaVar.setVisibility(0);
                                ((FrameLayout) iq0Var.b).setVisibility(0);
                                AnimatorSet animatorSet = new AnimatorSet();
                                int i11 = i6;
                                Property property = View.ALPHA;
                                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(gfaVar, (Property<gfa, Float>) property, 0.0f, 1.0f);
                                Property property2 = View.SCALE_X;
                                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(gfaVar, (Property<gfa, Float>) property2, 0.7f, 1.0f);
                                Property property3 = View.SCALE_Y;
                                ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(gfaVar, (Property<gfa, Float>) property3, 0.7f, 1.0f);
                                float f5 = 0.0f;
                                Property property4 = View.TRANSLATION_Y;
                                ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(gfaVar, (Property<gfa, Float>) property4, cm.M(24.0f), 0.0f);
                                Animator[] animatorArr = new Animator[4];
                                animatorArr[0] = ofFloat;
                                animatorArr[1] = ofFloat2;
                                animatorArr[2] = ofFloat3;
                                animatorArr[i11] = ofFloat4;
                                animatorSet.playTogether(animatorArr);
                                animatorSet.setInterpolator(i83.f);
                                animatorSet.setDuration(250L);
                                int i12 = 0;
                                while (i12 < ri9VarArr.length) {
                                    AnimatorSet animatorSet2 = new AnimatorSet();
                                    ri9VarArr[i12].setAlpha(f5);
                                    float[] fArr = new float[i8];
                                    // fill-array-data instruction
                                    fArr[0] = 0.0f;
                                    fArr[1] = 1.0f;
                                    ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(ri9VarArr[i12], (Property<ri9, Float>) property, fArr);
                                    float[] fArr2 = new float[i8];
                                    // fill-array-data instruction
                                    fArr2[0] = 0.3f;
                                    fArr2[1] = 1.0f;
                                    ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat(ri9VarArr[i12], (Property<ri9, Float>) property2, fArr2);
                                    AnimatorSet animatorSet3 = animatorSet;
                                    float[] fArr3 = new float[i8];
                                    // fill-array-data instruction
                                    fArr3[0] = 0.3f;
                                    fArr3[1] = 1.0f;
                                    ObjectAnimator ofFloat7 = ObjectAnimator.ofFloat(ri9VarArr[i12], (Property<ri9, Float>) property3, fArr3);
                                    ri9 ri9Var = ri9VarArr[i12];
                                    float[] fArr4 = new float[i8];
                                    fArr4[0] = cm.M(30.0f);
                                    fArr4[1] = 0.0f;
                                    ObjectAnimator ofFloat8 = ObjectAnimator.ofFloat(ri9Var, (Property<ri9, Float>) property4, fArr4);
                                    int i13 = i8;
                                    Animator[] animatorArr2 = new Animator[4];
                                    animatorArr2[0] = ofFloat5;
                                    animatorArr2[1] = ofFloat6;
                                    animatorArr2[i13] = ofFloat7;
                                    animatorArr2[i11] = ofFloat8;
                                    animatorSet2.playTogether(animatorArr2);
                                    animatorSet2.setDuration(250L);
                                    animatorSet2.setStartDelay(i12 << 4);
                                    animatorSet2.start();
                                    i12++;
                                    animatorSet = animatorSet3;
                                    i8 = i13;
                                    f5 = 0.0f;
                                }
                                int i14 = i8;
                                animatorSet.start();
                                if (this.F0) {
                                    this.F0 = false;
                                    ViewPropertyAnimator duration = this.S.animate().alpha(0.0f).scaleY(0.3f).scaleX(0.3f).setDuration(250L);
                                    i83 i83Var2 = i83.f;
                                    duration.setInterpolator(i83Var2).setListener(new ro4(this.S)).start();
                                    this.R.animate().scaleX(1.0f).scaleY(1.0f).translationY(0.0f).setInterpolator(i83Var2).setDuration(250L).start();
                                    this.V.animate().alpha(0.0f).scaleY(0.7f).scaleX(0.7f).translationY(-cm.M(120.0f)).setListener(new ro4(this.S)).setDuration(250L).setInterpolator(i83Var2).start();
                                }
                                for (xf0 xf0Var : this.Z) {
                                    xf0Var.animate().alpha(0.0f).scaleX(0.0f).scaleY(0.0f).setInterpolator(i83.f).setDuration(250L).start();
                                }
                                this.I.animate().alpha(0.0f).setDuration(70L).setListener(new y4d(this, (byte) 5)).start();
                                ViewPropertyAnimator alpha = this.O.animate().alpha(0.0f);
                                i83 i83Var3 = i83.f;
                                wz8.u(alpha, i83Var3, 250L);
                                this.O.setVisibility(8);
                                this.J.d(false, true);
                                this.J.c(false);
                                f7d f7dVar = this.J.d;
                                f7dVar.n = true;
                                f7dVar.invalidate();
                                hz5 hz5Var = this.H;
                                hz5Var.setShowWaves(false);
                                AnimatorSet animatorSet4 = hz5Var.c;
                                if (animatorSet4 != null) {
                                    animatorSet4.cancel();
                                }
                                AnimatorSet animatorSet5 = new AnimatorSet();
                                hz5Var.c = animatorSet5;
                                Property property5 = View.ALPHA;
                                float[] fArr5 = new float[i14];
                                fArr5[0] = hz5Var.getAlpha();
                                fArr5[1] = 1.0f;
                                ObjectAnimator ofFloat9 = ObjectAnimator.ofFloat(hz5Var, (Property<hz5, Float>) property5, fArr5);
                                Property property6 = View.TRANSLATION_Y;
                                float[] fArr6 = new float[i14];
                                fArr6[0] = hz5Var.getTranslationY();
                                fArr6[1] = -cm.M(24.0f);
                                ObjectAnimator ofFloat10 = ObjectAnimator.ofFloat(hz5Var, (Property<hz5, Float>) property6, fArr6);
                                Property property7 = View.SCALE_X;
                                float[] fArr7 = new float[i11];
                                fArr7[0] = hz5Var.getScaleX();
                                fArr7[1] = 0.9f;
                                fArr7[i14] = 1.0f;
                                ObjectAnimator ofFloat11 = ObjectAnimator.ofFloat(hz5Var, (Property<hz5, Float>) property7, fArr7);
                                Property property8 = View.SCALE_Y;
                                float[] fArr8 = new float[i11];
                                fArr8[0] = hz5Var.getScaleY();
                                fArr8[1] = 0.9f;
                                fArr8[i14] = 1.0f;
                                ObjectAnimator ofFloat12 = ObjectAnimator.ofFloat(hz5Var, (Property<hz5, Float>) property8, fArr8);
                                Animator[] animatorArr3 = new Animator[4];
                                animatorArr3[0] = ofFloat9;
                                animatorArr3[1] = ofFloat10;
                                animatorArr3[i14] = ofFloat11;
                                animatorArr3[i11] = ofFloat12;
                                animatorSet5.playTogether(animatorArr3);
                                hz5Var.c.setInterpolator(i83Var3);
                                hz5Var.c.setDuration(300L);
                                hz5Var.c.setStartDelay(250L);
                                hz5Var.c.start();
                                u(true);
                                this.n.setVisibility(4);
                                this.d0.setAlpha(0.0f);
                                this.d0.setVisibility(8);
                                this.c0.setAlpha(0.0f);
                                this.c0.setVisibility(8);
                                c5d c5dVar = this.r0;
                                if (c5dVar != null) {
                                    c5dVar.a(false, false);
                                }
                                this.P0.animate().alpha(0.0f).setDuration(250L).start();
                                break;
                            }
                            break;
                        case 12:
                            if (this.t0 != 12) {
                                this.J.b(on6.M0(2131742927, null), true, z12);
                            }
                            user = user2;
                            break;
                        case 13:
                            this.J.b(on6.M0(2131742736, null), true, z12);
                            user = user2;
                            break;
                        case 14:
                            this.J.b(on6.M0(2131742764, null), true, z12);
                            user = user2;
                            break;
                        case 15:
                            this.i0.setRetryMod(false);
                            if (sharedState != null) {
                                if (sharedState.isConference()) {
                                    this.J.b(on6.M0(2131742816, null), false, z12);
                                    this.i0.setTranslationY(0.0f);
                                } else if (sharedState.isCallingVideo()) {
                                    this.J.b(on6.M0(2131742815, null), false, z12);
                                    this.i0.setTranslationY(-cm.M(60.0f));
                                }
                                z = false;
                                user = user2;
                                break;
                            }
                            this.J.b(on6.M0(2131742818, null), false, z12);
                            this.i0.setTranslationY(0.0f);
                            z = false;
                            user = user2;
                        case 16:
                            if (this.t0 != 16) {
                                this.J.b(on6.M0(2131742763, null), true, z12);
                            }
                            user = user2;
                            break;
                        case 17:
                            this.J.b(on6.M0(2131743010, null), false, z12);
                            this.i0.setRetryMod(true);
                            this.q0 = false;
                            this.p0 = false;
                            z = false;
                            user = user2;
                            break;
                        default:
                            user = user2;
                            break;
                    }
                    if (this.r0 == null) {
                        return;
                    }
                    boolean z14 = this.p0 || this.q0;
                    if (sharedInstance != null) {
                        this.p0 = sharedInstance.getRemoteVideoState() == 2;
                        if (sharedInstance.getVideoState(false) != 2) {
                            z9 = true;
                            if (sharedInstance.getVideoState(false) != 1) {
                                z10 = false;
                                this.q0 = z10;
                                if (z10 && !this.X0) {
                                    this.X0 = z9;
                                }
                            }
                        } else {
                            z9 = true;
                        }
                        z10 = z9;
                        this.q0 = z10;
                        if (z10) {
                            this.X0 = z9;
                        }
                    }
                    if (z12) {
                        this.c0.b();
                        this.d0.b();
                    }
                    if (this.p0) {
                        if (this.H0) {
                            f4 = 1.0f;
                        } else {
                            f4 = 1.0f;
                            this.w.setAlpha(1.0f);
                        }
                        e7d e7dVar2 = this.g0;
                        if (z12) {
                            e7dVar2.animate().alpha(f4).setDuration(250L).start();
                        } else {
                            e7dVar2.animate().cancel();
                            this.g0.setAlpha(f4);
                        }
                        if (!this.g0.d.c.S && !this.L0) {
                            i = 0;
                            this.p0 = false;
                            if (!this.q0 || this.p0) {
                                this.w.setVisibility(4);
                            } else {
                                this.w.setVisibility(i);
                                e7d e7dVar3 = this.g0;
                                if (z12) {
                                    e7dVar3.animate().alpha(0.0f).setDuration(250L).start();
                                } else {
                                    e7dVar3.animate().cancel();
                                    this.g0.setAlpha(0.0f);
                                }
                            }
                            z2 = this.q0;
                            if (z2 || !this.p0) {
                                this.K0 = false;
                            }
                            z3 = (z2 || !this.K0 || cm.I1(this.b)) ? false : true;
                            o(z12, z14);
                            M = this.H.getTag() != null ? 0 : cm.M(135.0f) + cm.M(12.0f);
                            if (z12) {
                                this.i0.setVisibility(z11 ? 0 : 8);
                                i2 = 8;
                            } else {
                                if (z11 && this.i0.getTag() == null) {
                                    this.i0.animate().setListener(null).cancel();
                                    i2 = 8;
                                    if (this.i0.getVisibility() == 8) {
                                        this.i0.setVisibility(0);
                                        this.i0.setAlpha(0.0f);
                                    }
                                    this.i0.animate().alpha(1.0f);
                                } else {
                                    i2 = 8;
                                }
                                if (!z11 && this.i0.getTag() != null) {
                                    this.i0.animate().setListener(null).cancel();
                                    this.i0.animate().setListener(new y4d(this, (byte) 9)).alpha(0.0f);
                                }
                            }
                            this.i0.setEnabled(z11);
                            this.i0.setTag(!z11 ? 1 : null);
                            this.x0.setLockOnScreen(this.M0);
                            z4 = this.s0 != 3 && (this.q0 || this.p0);
                            this.C0 = z4;
                            if (!z4 && !this.A0) {
                                r(true);
                            }
                            if (this.A0 && this.C0 && !this.U0 && sharedInstance != null) {
                                cm.g3(this.V0, 3000L);
                                this.U0 = true;
                            }
                            int i15 = this.s0;
                            boolean z15 = i15 == 11 && this.A0;
                            boolean z16 = (!z11 || i15 == 16 || i15 == 11 || i15 == 12 || i15 == 14 || i15 == 6 || !this.A0 || sharedInstance == null || (phoneCall2 = sharedInstance.privateCall) == null || !phoneCall2.conference_supported) ? false : true;
                            ImageView imageView = this.L;
                            if (z12) {
                                f = 12.0f;
                                imageView.setVisibility(z15 ? 0 : i2);
                                this.L.setAlpha(z15 ? 1.0f : 0.0f);
                                ImageView imageView2 = this.M;
                                if (z16) {
                                    i2 = 0;
                                }
                                imageView2.setVisibility(i2);
                                this.M.setAlpha(z16 ? 1.0f : 0.0f);
                                this.P0.setTranslationY((-cm.M(16.0f)) - (this.A0 ? cm.M(80.0f) : 0));
                            } else {
                                if (z15) {
                                    imageView.animate().alpha(1.0f).start();
                                } else {
                                    if (imageView.getVisibility() != 0) {
                                        this.L.setVisibility(0);
                                        f2 = 0.0f;
                                        this.L.setAlpha(0.0f);
                                    } else {
                                        f2 = 0.0f;
                                    }
                                    this.L.animate().alpha(f2).start();
                                }
                                ImageView imageView3 = this.M;
                                if (z16) {
                                    imageView3.animate().alpha(1.0f).start();
                                } else {
                                    if (imageView3.getVisibility() != 0) {
                                        this.M.setVisibility(0);
                                        f3 = 0.0f;
                                        this.M.setAlpha(0.0f);
                                    } else {
                                        f3 = 0.0f;
                                    }
                                    this.M.animate().alpha(f3).start();
                                }
                                this.P0.animate().translationY((-cm.M(16.0f)) - (this.A0 ? cm.M(80.0f) : 0)).setDuration(150L).setInterpolator(i83.f).start();
                                f = 12.0f;
                            }
                            i3 = this.s0;
                            if (i3 != 10 && i3 != 11) {
                                u(z12);
                            }
                            if (b != 0) {
                                this.J.e(z12);
                            }
                            this.J.d(z, z12);
                            if (this.H.getVisibility() == 0 && this.F0) {
                                M += cm.M(24.0f);
                                layout = this.X.getLayout();
                                if (layout != null && (lineCount = layout.getLineCount()) > 2) {
                                    M = fr1.i(lineCount, 2, cm.M(20.0f), M);
                                }
                            }
                            if (this.s0 == 11 && !this.q0 && !this.p0) {
                                M -= cm.M(24.0f);
                            }
                            if (!this.q0 || this.p0) {
                                M -= cm.M(60.0f);
                            }
                            if (z12) {
                                this.b0.setTranslationY(M);
                            } else {
                                if (this.F0 && (this.q0 || this.p0)) {
                                    ViewPropertyAnimator duration2 = this.b0.animate().setStartDelay(0L).alpha(0.0f).setDuration(150L);
                                    i83 i83Var4 = i83.f;
                                    duration2.setInterpolator(i83Var4).start();
                                    i83Var = i83Var4;
                                    j = 250;
                                } else {
                                    j = 250;
                                    ViewPropertyAnimator duration3 = this.b0.animate().setStartDelay(250L).alpha(1.0f).setDuration(150L);
                                    i83Var = i83.f;
                                    duration3.setInterpolator(i83Var).start();
                                }
                                if (M != this.y0) {
                                    this.b0.animate().setStartDelay(this.s0 == 11 ? j : 0L).translationY(M).setDuration(200L).setInterpolator(i83Var).start();
                                }
                            }
                            this.y0 = M;
                            boolean z17 = sharedInstance == null && sharedInstance.isScreencast();
                            int i16 = this.s0;
                            this.G0 = i16 == 11 && i16 != 17 && ((this.q0 && !z17) || this.p0);
                            if (sharedInstance == null) {
                                if (this.q0) {
                                    voIPService = sharedInstance;
                                    voIPService.sharedUIParams.tapToVideoTooltipWasShowed = true;
                                } else {
                                    voIPService = sharedInstance;
                                }
                                this.h0.setIsScreencast(voIPService.isScreencast());
                                this.h0.d.setMirror(voIPService.isFrontFaceCamera());
                                d7d d7dVar = (!this.q0 || voIPService.isScreencast()) ? null : this.h0.d;
                                if (!this.o1 || (e7dVar = this.n1) == null) {
                                    if (z3) {
                                        videoSink = this.f0;
                                        voIPService.setSinks(d7dVar, videoSink);
                                        if (z12) {
                                            w5d w5dVar = this.P0;
                                            w5dVar.f = false;
                                            if (!w5dVar.e && w5dVar.getParent() != null) {
                                                TransitionManager.beginDelayedTransition(w5dVar, w5dVar.d);
                                            }
                                        }
                                        isMicMute = voIPService.isMicMute();
                                        w5d w5dVar2 = this.P0;
                                        if (isMicMute) {
                                            w5dVar2.c("self-muted");
                                        } else {
                                            w5dVar2.a(R.drawable.calls_mute_mini, on6.M0(2131742804, null), "self-muted");
                                        }
                                        if ((!this.q0 || this.p0) && (((i4 = this.s0) == 3 || i4 == 5) && voIPService.getCallDuration() > 500)) {
                                            remoteAudioState = voIPService.getRemoteAudioState();
                                            w5d w5dVar3 = this.P0;
                                            if (remoteAudioState != 0) {
                                                i5 = 1;
                                                w5dVar3.a(R.drawable.calls_mute_mini, on6.a0("VoipUserMicrophoneIsOff", null, 2131742745, w5dVar3.b(muc.k(user, true))), "muted");
                                            } else {
                                                i5 = 1;
                                                w5dVar3.c("muted");
                                            }
                                            remoteVideoState = voIPService.getRemoteVideoState();
                                            w5d w5dVar4 = this.P0;
                                            if (remoteVideoState != 0) {
                                                Object[] objArr = new Object[i5];
                                                objArr[0] = w5dVar4.b(muc.k(user, i5));
                                                w5dVar4.a(R.drawable.calls_camera_mini, on6.a0("VoipUserCameraIsOff", null, 2131742746, objArr), MediaStreamTrack.VIDEO_TRACK_KIND);
                                            } else {
                                                w5dVar4.c(MediaStreamTrack.VIDEO_TRACK_KIND);
                                            }
                                        } else {
                                            int remoteAudioState2 = voIPService.getRemoteAudioState();
                                            w5d w5dVar5 = this.P0;
                                            if (remoteAudioState2 == 0) {
                                                w5dVar5.a(R.drawable.calls_mute_mini, on6.a0("VoipUserMicrophoneIsOff", null, 2131742745, w5dVar5.b(muc.k(user, true))), "muted");
                                            } else {
                                                w5dVar5.c("muted");
                                            }
                                            this.P0.c(MediaStreamTrack.VIDEO_TRACK_KIND);
                                        }
                                        if (this.P0.getChildCount() == 0 && this.p0 && (phoneCall = voIPService.privateCall) != null && !phoneCall.video) {
                                            sharedUIParams = voIPService.sharedUIParams;
                                            if (!sharedUIParams.tapToVideoTooltipWasShowed) {
                                                sharedUIParams.tapToVideoTooltipWasShowed = true;
                                                this.Q0.setTranslationY(-((this.s.getMeasuredHeight() - this.m0.getY()) + cm.M(6.0f)));
                                                this.Q0.q(0.0f, this.f.getX() + this.m0.getX() + cm.M(14.0f));
                                                this.Q0.x();
                                                z8 = true;
                                                if (z12) {
                                                    w5d w5dVar6 = this.P0;
                                                    if (w5dVar6.f) {
                                                        w5dVar6.e = z8;
                                                        cm.g3(new noc(w5dVar6, (byte) 27), 700L);
                                                    }
                                                    w5dVar6.f = false;
                                                }
                                            }
                                        }
                                        if (this.P0.getChildCount() != 0) {
                                            z8 = true;
                                            this.Q0.f(true);
                                            if (z12) {
                                            }
                                        }
                                        z8 = true;
                                        if (z12) {
                                        }
                                    } else {
                                        e7dVar = this.g0;
                                    }
                                }
                                videoSink = e7dVar.d;
                                voIPService.setSinks(d7dVar, videoSink);
                                if (z12) {
                                }
                                isMicMute = voIPService.isMicMute();
                                w5d w5dVar22 = this.P0;
                                if (isMicMute) {
                                }
                                if (this.q0) {
                                }
                                remoteAudioState = voIPService.getRemoteAudioState();
                                w5d w5dVar32 = this.P0;
                                if (remoteAudioState != 0) {
                                }
                                remoteVideoState = voIPService.getRemoteVideoState();
                                w5d w5dVar42 = this.P0;
                                if (remoteVideoState != 0) {
                                }
                                if (this.P0.getChildCount() == 0) {
                                    sharedUIParams = voIPService.sharedUIParams;
                                    if (!sharedUIParams.tapToVideoTooltipWasShowed) {
                                    }
                                }
                                if (this.P0.getChildCount() != 0) {
                                }
                                z8 = true;
                                if (z12) {
                                }
                            } else {
                                voIPService = sharedInstance;
                            }
                            childsHight = this.P0.getChildsHight();
                            q4dVar = this.d0;
                            if (q4dVar.getParent() == null && z12) {
                                q4dVar.a0 = childsHight;
                            } else {
                                q4dVar.a0 = childsHight;
                            }
                            q4dVar2 = this.c0;
                            if (q4dVar2.getParent() == null && z12) {
                                q4dVar2.a0 = childsHight;
                            } else {
                                q4dVar2.a0 = childsHight;
                            }
                            this.c0.setUiVisible(this.A0);
                            this.d0.setUiVisible(this.A0);
                            if (this.q0) {
                                z5 = true;
                                q(0, z12);
                            } else if (!this.p0 || this.K0) {
                                z5 = true;
                                q(1, z12);
                            } else {
                                q(2, z12);
                                z5 = true;
                            }
                            q4d q4dVar3 = this.d0;
                            if (z3) {
                                if (q4dVar3.getTag() != null) {
                                    this.d0.setIsActive(false);
                                    this.d0.animate().alpha(0.0f).scaleX(0.5f).scaleY(0.5f).setListener(new y4d(this, (byte) 6)).setDuration(150L).setInterpolator(i83.f).start();
                                    this.d0.setTag(null);
                                }
                            } else if (q4dVar3.getTag() == null) {
                                this.d0.setIsActive(z5);
                                if (this.d0.getVisibility() != 0) {
                                    this.d0.setVisibility(0);
                                    this.d0.setAlpha(0.0f);
                                    this.d0.setScaleX(0.5f);
                                    this.d0.setScaleY(0.5f);
                                }
                                this.d0.animate().setListener(null).cancel();
                                q4d q4dVar4 = this.d0;
                                q4dVar4.g0 = true;
                                q4dVar4.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).setInterpolator(i83.f).setStartDelay(150L).withEndAction(new t4d(this, (byte) 3)).start();
                                this.d0.setTag(1);
                            }
                            this.c0.a();
                            this.d0.a();
                            w();
                            if (this.s0 == 3) {
                                r7d r7dVar = this.x;
                                if (r7dVar.O && !r7dVar.H) {
                                    r7dVar.H = true;
                                    int M3 = cm.M(f);
                                    r7dVar.J = M3;
                                    ValueAnimator ofInt = ValueAnimator.ofInt(0, M3);
                                    r7dVar.c = ofInt;
                                    ofInt.addUpdateListener(new q7d(r7dVar, (byte) 0));
                                    r7dVar.c.setInterpolator(i83.g);
                                    r7dVar.c.setDuration(200L);
                                    r7dVar.c.start();
                                }
                                this.H.a();
                                int i17 = this.w.c0;
                                if (i17 != 2 && i17 != 3) {
                                    int[] iArr2 = new int[2];
                                    this.H.getLocationOnScreen(iArr2);
                                    z6 = true;
                                    this.w.b(cm.M(106.0f) + iArr2[0], cm.M(106.0f) + iArr2[1], this.t0 != -1);
                                    z7 = (!this.q0 || this.p0) ? z6 : false;
                                    this.y.setState(z7);
                                    this.x.setState(z7);
                                    this.r.e(z7);
                                    if (this.p0 && !z14 && this.j0) {
                                        this.j0 = false;
                                        if (voIPService != null) {
                                            voIPService.playStartRecordSound();
                                        }
                                    }
                                    View view = this.l0;
                                    if (z7) {
                                        if (view.getVisibility() != 0) {
                                            this.l0.setVisibility(0);
                                            this.k0.setVisibility(0);
                                        }
                                    } else if (view.getVisibility() != 4) {
                                        this.l0.setVisibility(4);
                                        this.k0.setVisibility(4);
                                    }
                                    t4d t4dVar = this.W0;
                                    cm.r(t4dVar);
                                    if (this.s0 == 3) {
                                        cm.g3(t4dVar, 10000L);
                                        return;
                                    }
                                    return;
                                }
                            }
                            z6 = true;
                            if (this.q0) {
                            }
                            this.y.setState(z7);
                            this.x.setState(z7);
                            this.r.e(z7);
                            if (this.p0) {
                                this.j0 = false;
                                if (voIPService != null) {
                                }
                            }
                            View view2 = this.l0;
                            if (z7) {
                            }
                            t4d t4dVar2 = this.W0;
                            cm.r(t4dVar2);
                            if (this.s0 == 3) {
                            }
                        }
                    }
                    i = 0;
                    if (this.q0) {
                    }
                    this.w.setVisibility(4);
                    z2 = this.q0;
                    if (z2) {
                    }
                    this.K0 = false;
                    if (z2) {
                    }
                    o(z12, z14);
                    if (this.H.getTag() != null) {
                    }
                    if (z12) {
                    }
                    this.i0.setEnabled(z11);
                    this.i0.setTag(!z11 ? 1 : null);
                    this.x0.setLockOnScreen(this.M0);
                    if (this.s0 != 3) {
                    }
                    this.C0 = z4;
                    if (!z4) {
                        r(true);
                    }
                    if (this.A0) {
                        cm.g3(this.V0, 3000L);
                        this.U0 = true;
                    }
                    int i152 = this.s0;
                    if (i152 == 11) {
                    }
                    if (!z11) {
                    }
                    ImageView imageView4 = this.L;
                    if (z12) {
                    }
                    i3 = this.s0;
                    if (i3 != 10) {
                        u(z12);
                    }
                    if (b != 0) {
                    }
                    this.J.d(z, z12);
                    if (this.H.getVisibility() == 0) {
                        M += cm.M(24.0f);
                        layout = this.X.getLayout();
                        if (layout != null) {
                            M = fr1.i(lineCount, 2, cm.M(20.0f), M);
                        }
                    }
                    if (this.s0 == 11) {
                        M -= cm.M(24.0f);
                    }
                    if (!this.q0) {
                    }
                    M -= cm.M(60.0f);
                    if (z12) {
                    }
                    this.y0 = M;
                    if (sharedInstance == null) {
                    }
                    int i162 = this.s0;
                    this.G0 = i162 == 11 && i162 != 17 && ((this.q0 && !z17) || this.p0);
                    if (sharedInstance == null) {
                    }
                    childsHight = this.P0.getChildsHight();
                    q4dVar = this.d0;
                    if (q4dVar.getParent() == null) {
                    }
                    q4dVar.a0 = childsHight;
                    q4dVar2 = this.c0;
                    if (q4dVar2.getParent() == null) {
                    }
                    q4dVar2.a0 = childsHight;
                    this.c0.setUiVisible(this.A0);
                    this.d0.setUiVisible(this.A0);
                    if (this.q0) {
                    }
                    q4d q4dVar32 = this.d0;
                    if (z3) {
                    }
                    this.c0.a();
                    this.d0.a();
                    w();
                    if (this.s0 == 3) {
                    }
                    z6 = true;
                    if (this.q0) {
                    }
                    this.y.setState(z7);
                    this.x.setState(z7);
                    this.r.e(z7);
                    if (this.p0) {
                    }
                    View view22 = this.l0;
                    if (z7) {
                    }
                    t4d t4dVar22 = this.W0;
                    cm.r(t4dVar22);
                    if (this.s0 == 3) {
                    }
                }
            }
            user = user2;
            v(z12);
            if (this.s0 == 5) {
                z = this.v0;
                if (!z && this.t0 != 5) {
                    this.J.b(on6.M0(2131742937, null), true, z12);
                }
                z11 = false;
                b = 0;
                if (this.r0 == null) {
                }
            } else {
                this.v0 = true;
                b = 1;
                z = false;
                z11 = false;
                if (this.r0 == null) {
                }
            }
        }
        z = false;
        z11 = false;
        b = 0;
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

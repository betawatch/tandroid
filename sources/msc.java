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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class msc implements VoIPService.StateListener, ut7 {
    public static msc m1;
    public AnimatorSet A0;
    public boolean B0;
    public boolean C0;
    public boolean D0;
    public ks5 E;
    public boolean E0;
    public TextView F;
    public float F0;
    public duc G;
    public boolean G0;
    public lsc H;
    public boolean H0;
    public ImageView I;
    public boolean I0;
    public ImageView J;
    public boolean J0;
    public int K;
    public long K0;
    public h51 L;
    public int M;
    public zsc M0;
    public pjc N;
    public wuc N0;
    public gwb O;
    public wuc O0;
    public FrameLayout P;
    public ValueAnimator P0;
    public v8 Q;
    public mp0 R;
    public boolean R0;
    public h7 S;
    public TextView T;
    public iy0 U;
    public boolean U0;
    public z54 V;
    public float V0;
    public float W0;
    public float X0;
    public isc Y;
    public float Y0;
    public urc Z;
    public float Z0;
    public final int a;
    public urc a0;
    public boolean a1;
    public Activity b;
    public boolean b0;
    public float b1;
    public final TLRPC.User c;
    public tub c0;
    public float c1;
    public final TLRPC.User d;
    public guc d0;
    public int d1;
    public dvc e;
    public guc e0;
    public int e1;
    public dvc f;
    public o4 f0;
    public boolean g0;
    public boolean g1;
    public dvc h;
    public View h0;
    public boolean h1;
    public View i0;
    public ValueAnimator i1;
    public jrc j0;
    public boolean j1;
    public guc k1;
    public boolean l1;
    public boolean m0;
    public jsc n;
    public boolean n0;
    public gsc o0;
    public int p0;
    public int q0;
    public WindowInsets r0;
    public hsc s;
    public boolean s0;
    public float t0;
    public fsc u0;
    public int v0;
    public vuc w;
    public AccessibilityManager w0;
    public suc x;
    public xuc y;
    public boolean z0;
    public final irc r = new irc();
    public final gf0[] W = new gf0[4];
    public final Drawable[] X = new Drawable[4];
    public final Paint k0 = new Paint();
    public final Paint l0 = new Paint();
    public boolean x0 = true;
    public float y0 = 1.0f;
    public final io L0 = new io((int[]) null);
    public final dxb Q0 = new dxb(this, 16);
    public final xrc S0 = new xrc(this, 12);
    public final xrc T0 = new xrc(this, 13);
    public float f1 = 1.0f;

    public msc(int i) {
        this.a = i;
        this.c = qh7.s1(i).X1(Long.valueOf(uic.h(i).e()));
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
        yt7.e().b(this, yt7.T4);
        yt7.f(i).b(this, yt7.R4);
        yt7.e().b(this, yt7.n4);
        yt7.e().b(this, yt7.F2);
        yt7.e().b(this, yt7.L5);
    }

    public static void h(int[] iArr, int i) {
        msc mscVar = m1;
        if (mscVar != null) {
            if (i == 101) {
                if (VoIPService.getSharedState() == null) {
                    mscVar.u0.b();
                    return;
                }
                if (iArr.length > 0 && iArr[0] == 0) {
                    mscVar.i(new eva((byte) 12));
                } else if (!mscVar.b.shouldShowRequestPermissionRationale("android.permission.RECORD_AUDIO")) {
                    if (VoIPService.getSharedState() != null) {
                        VoIPService.getSharedState().declineIncomingCall();
                    }
                    xsc.h(mscVar.b, new xrc(mscVar, (byte) 4), i);
                    return;
                }
            }
            if (i == 102) {
                if (VoIPService.getSharedState() == null) {
                    mscVar.u0.b();
                } else {
                    if (iArr.length <= 0 || iArr[0] != 0) {
                        return;
                    }
                    mscVar.t();
                }
            }
        }
    }

    public static void n(Activity activity, int i) {
        int size;
        msc mscVar = m1;
        if (mscVar != null && mscVar.u0.getParent() == null) {
            msc mscVar2 = m1;
            if (mscVar2 != null) {
                mscVar2.d0.d.e();
                m1.e0.d.e();
                m1.c0.e();
                fsc fscVar = m1.u0;
                if (fscVar != null) {
                    fscVar.d();
                }
                m1.b();
            }
            m1 = null;
        }
        if (m1 != null || activity.isFinishing()) {
            return;
        }
        boolean z = dtc.d() != null;
        if (VoIPService.getSharedState() == null || VoIPService.getSharedState().getUser() == null) {
            return;
        }
        msc mscVar3 = new msc(i);
        mscVar3.b = activity;
        m1 = mscVar3;
        fsc fscVar2 = new fsc(activity, !z, mscVar3);
        m1.J0 = ((KeyguardManager) activity.getSystemService("keyguard")).inKeyguardRestrictedInputMode();
        ((PowerManager) activity.getSystemService("power")).isInteractive();
        m1.getClass();
        fscVar2.setLockOnScreen(m1.J0);
        mscVar3.u0 = fscVar2;
        wrc wrcVar = new wrc(mscVar3, (byte) 3);
        WeakHashMap weakHashMap = gpc.a;
        yoc.i(fscVar2, wrcVar);
        ((WindowManager) activity.getSystemService("window")).addView(fscVar2, puc.a());
        mscVar3.t0 = ViewConfiguration.get(activity).getScaledTouchSlop();
        mscVar3.w0 = (AccessibilityManager) activity.getSystemService(AccessibilityManager.class);
        hsc hscVar = new hsc(mscVar3, activity);
        hscVar.setClipToPadding(false);
        hscVar.setClipChildren(false);
        hscVar.setBackgroundColor(-16777216);
        mscVar3.x();
        mscVar3.s = hscVar;
        VoIPServiceState sharedState = VoIPService.getSharedState();
        boolean z2 = sharedState != null && sharedState.isConference();
        irc ircVar = mscVar3.r;
        mscVar3.w = new vuc(activity, z2, ircVar);
        guc gucVar = new guc(activity, false, true, false, false);
        mscVar3.d0 = gucVar;
        RendererCommon.ScalingType scalingType = RendererCommon.ScalingType.SCALE_ASPECT_FIT;
        gucVar.d.setScalingType(scalingType);
        mscVar3.d0.d.setEnableHardwareScaler(true);
        mscVar3.d0.d.setRotateTextureWithScreen(true);
        mscVar3.d0.b0 = (byte) 1;
        hscVar.addView(mscVar3.w, n0f.c(-1.0f, -1));
        TLRPC.User user = mscVar3.d;
        suc sucVar = new suc(activity, user, ircVar);
        mscVar3.x = sucVar;
        hscVar.addView(sucVar, n0f.c(-1.0f, -1));
        xuc xucVar = new xuc(activity);
        byte b = 2;
        if (wc6.e(512)) {
            int i2 = svb.a;
            Calendar calendar = Calendar.getInstance();
            calendar.setTimeInMillis(System.currentTimeMillis());
            int i3 = calendar.get(2);
            int i4 = calendar.get(5);
            calendar.get(12);
            calendar.get(11);
            if ((i3 == 11 && i4 >= 24 && i4 <= 31) || (i3 == 0 && i4 == 1)) {
                xucVar.a = new kva(0);
            }
        }
        mscVar3.y = xucVar;
        hscVar.addView(xucVar, n0f.c(220.0f, -1));
        hscVar.addView(mscVar3.d0);
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        new bf0(orientation, new int[]{-14994098, -14328963}).f(in6.D0(1), new sxb(mscVar3, (byte) 1), 0L);
        urc urcVar = new urc(activity);
        mscVar3.Z = urcVar;
        urcVar.setDelegate(new wrc(mscVar3, b));
        mscVar3.Z.d(1.0f, 1.0f);
        mscVar3.b0 = true;
        guc gucVar2 = new guc(activity, true, false);
        mscVar3.e0 = gucVar2;
        gucVar2.d.setIsCamera(true);
        mscVar3.e0.d.setUseCameraRotation(true);
        mscVar3.Z.setOnTapListener(new yrc(mscVar3, (byte) 1));
        mscVar3.e0.d.setMirror(true);
        mscVar3.Z.addView(mscVar3.e0);
        urc urcVar2 = new urc(activity);
        mscVar3.a0 = urcVar2;
        urcVar2.T = true;
        urcVar2.c(true, false);
        tub tubVar = new tub(activity);
        mscVar3.c0 = tubVar;
        tubVar.setEnableHardwareScaler(true);
        mscVar3.c0.setIsCamera(false);
        mscVar3.c0.setFpsReduction(30.0f);
        mscVar3.c0.setScalingType(scalingType);
        mscVar3.a0.addView(mscVar3.c0, n0f.e(-1, -2, 17));
        mscVar3.a0.setOnTapListener(new yrc(mscVar3, b));
        mscVar3.a0.setVisibility(8);
        hscVar.addView(mscVar3.Z, n0f.c(-2.0f, -2));
        hscVar.addView(mscVar3.a0);
        View view = new View(activity);
        mscVar3.h0 = view;
        view.setBackground(new GradientDrawable(orientation, new int[]{0, qo2.o(-16777216, yt7.K1)}));
        hscVar.addView(mscVar3.h0, n0f.e(-1, yt7.p2, 80));
        View view2 = new View(activity);
        mscVar3.i0 = view2;
        view2.setBackground(new GradientDrawable(orientation, new int[]{qo2.o(-16777216, yt7.m1), 0}));
        hscVar.addView(mscVar3.i0, n0f.e(-1, yt7.p2, 48));
        gwb gwbVar = new gwb((byte) 23, activity, mscVar3);
        mscVar3.O = gwbVar;
        gwbVar.setOrientation(0);
        mscVar3.O.setPadding(0, 0, 0, ul.M(30.0f));
        mscVar3.O.setClipToPadding(false);
        mscVar3.O.setContentDescription(fg6.M0(2131742896, null));
        mscVar3.O.setOnClickListener(new yrc(mscVar3, (byte) 3));
        mscVar3.Q = new v8(activity, ircVar);
        FrameLayout frameLayout = new FrameLayout(activity);
        mscVar3.P = frameLayout;
        frameLayout.addView(mscVar3.Q, n0f.d(-2, -2.0f, 3, 0.0f, 16.0f, 0.0f, 0.0f));
        mscVar3.P.setVisibility(8);
        mscVar3.P.setOnClickListener(new yrc(mscVar3, (byte) 4));
        h7 h7Var = new h7(activity, ircVar);
        mscVar3.S = h7Var;
        h7Var.setOrientation(1);
        TextView textView = new TextView(activity);
        mscVar3.T = textView;
        textView.setText(fg6.M0(2131743085, null));
        mscVar3.T.setTextSize(1, 15.0f);
        mscVar3.T.setTypeface(ul.o());
        mscVar3.T.setTextColor(-1);
        mscVar3.T.setGravity(17);
        iy0 iy0Var = new iy0((byte) 9, activity, mscVar3);
        mscVar3.U = iy0Var;
        iy0Var.setTextSize(1, 15.0f);
        mscVar3.U.setTextColor(-1);
        mscVar3.U.setGravity(17);
        mscVar3.U.setText(fg6.a0("CallEmojiKeyTooltip", null, 2131752601, TextUtils.ellipsize(ijc.k(user, true), mscVar3.U.getPaint(), ul.M(300.0f), TextUtils.TruncateAt.END)));
        mscVar3.S.setVisibility(8);
        mscVar3.S.addView(mscVar3.T);
        mscVar3.S.addView(mscVar3.U, n0f.k(0.0f, 8.0f, 0.0f, 0.0f, -2, -2));
        mscVar3.S.setPadding(ul.M(18.0f), ul.M(80.0f), ul.M(18.0f), ul.M(18.0f));
        int i5 = 0;
        while (i5 < 4) {
            gf0 gf0Var = new gf0(activity);
            gf0[] gf0VarArr = mscVar3.W;
            gf0VarArr[i5] = gf0Var;
            gf0VarArr[i5].getImageReceiver().S0 = true;
            mscVar3.O.addView(gf0VarArr[i5], n0f.k(i5 == 0 ? 0.0f : 6.0f, 0.0f, 0.0f, 0.0f, 25, 25));
            i5++;
        }
        isc iscVar = new isc(mscVar3, activity);
        mscVar3.Y = iscVar;
        iscVar.setOrientation(1);
        mscVar3.Y.setFocusable(true);
        mscVar3.Y.setFocusableInTouchMode(true);
        mscVar3.E = new ks5(activity);
        uc0 uc0Var = new uc0((nvb) null);
        uc0Var.q(user);
        ks5 ks5Var = mscVar3.E;
        int i6 = mscVar3.a;
        ks5Var.b.n(sr5.m(i6, 0, user), null, uc0Var, user);
        mscVar3.E.setRoundRadius(ul.M(135.0f) / 2);
        TextView textView2 = new TextView(activity);
        mscVar3.F = textView2;
        textView2.setTextSize(1, 28.0f);
        mscVar3.F.setText(yx3.m(nx2.m(0, user.first_name, user.last_name), mscVar3.F.getPaint().getFontMetricsInt(), false, null, 0));
        mscVar3.F.setMaxLines(2);
        mscVar3.F.setEllipsize(TextUtils.TruncateAt.END);
        mscVar3.F.setTextColor(-1);
        mscVar3.F.setGravity(1);
        mscVar3.F.setImportantForAccessibility(2);
        mscVar3.Y.addView(mscVar3.F, n0f.t(-2, -2, 1, 8, 0, 8, 6));
        duc ducVar = new duc(activity);
        ducVar.a = new TextView[2];
        int i7 = 0;
        for (int i8 = 2; i7 < i8; i8 = 2) {
            ducVar.a[i7] = new TextView(activity);
            ducVar.a[i7].setTextSize(1, 15.0f);
            ducVar.a[i7].setTextColor(-1);
            ducVar.a[i7].setGravity(1);
            ducVar.addView(ducVar.a[i7]);
            i7++;
        }
        FrameLayout frameLayout2 = new FrameLayout(activity);
        ducVar.c = frameLayout2;
        av8 av8Var = new av8(ducVar, activity, ircVar);
        av8Var.setTextSize(1, 15.0f);
        av8Var.setTextColor(-1);
        av8Var.setGravity(1);
        av8Var.setPadding(ul.M(12.0f), ul.M(2.0f), ul.M(12.0f), ul.M(2.0f));
        av8Var.setText(fg6.M0(2131742811, null));
        frameLayout2.addView(av8Var, n0f.d(-2, -2.0f, 1, 0.0f, 0.0f, 0.0f, 0.0f));
        frameLayout2.setVisibility(8);
        ducVar.addView(frameLayout2, n0f.d(-1, -2.0f, 0, 0.0f, 44.0f, 0.0f, 0.0f));
        TextView textView3 = new TextView(activity);
        ducVar.b = textView3;
        textView3.setTextSize(1, 15.0f);
        textView3.setTextColor(-1);
        textView3.setGravity(1);
        ducVar.addView(textView3, n0f.d(-1, -2.0f, 0, 0.0f, 22.0f, 0.0f, 0.0f));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(fg6.M0(2131742847, null));
        SpannableString spannableString = new SpannableString(".");
        spannableString.setSpan(new rrc(new View[]{textView3}), 0, 1, 33);
        spannableStringBuilder.append((CharSequence) spannableString);
        textView3.setText(spannableStringBuilder);
        textView3.setVisibility(8);
        huc hucVar = new huc(activity);
        ducVar.d = hucVar;
        ducVar.addView(hucVar, n0f.c(-2.0f, -1));
        mscVar3.G = ducVar;
        WeakHashMap weakHashMap2 = gpc.a;
        ducVar.setImportantForAccessibility(4);
        mscVar3.Y.addView(mscVar3.G, n0f.t(-2, -2, 1, 0, 0, 0, 6));
        if (sharedState != null && sharedState.getUser() != null && sharedState.isConference() && sharedState.getGroupCall() != null) {
            lsc lscVar = new lsc(activity);
            mscVar3.H = lscVar;
            long j = sharedState.getUser().id;
            ArrayList<TLRPC.GroupCallParticipant> groupParticipants = sharedState.getGroupParticipants();
            int i9 = sharedState.getGroupCall().participants_count;
            if (groupParticipants != null) {
                size = groupParticipants.size();
            } else if (i9 <= 0) {
                lscVar.setVisibility(8);
                mscVar3.Y.addView(mscVar3.H, n0f.k(0.0f, 22.0f, 0.0f, 0.0f, -1, 30));
            } else {
                size = 0;
            }
            int max = Math.max(i9, size);
            int min = Math.min(3, groupParticipants == null ? 0 : groupParticipants.size());
            ld0 ld0Var = lscVar.b;
            ld0Var.i(min);
            int i10 = 0;
            while (i10 < min) {
                ld0Var.j(i10, i6, qh7.s1(i6).b2(ai3.n(groupParticipants.get(i10).peer)));
                i10++;
                j = j;
            }
            long j2 = j;
            ld0Var.a(false, true);
            if (max == 1 && (groupParticipants == null || groupParticipants.size() == 0 || (groupParticipants.size() == 1 && ai3.n(groupParticipants.get(0).peer) == j2))) {
                lscVar.setVisibility(8);
            } else {
                lscVar.c = new hsb(fg6.H(',', "Participants", max), 14.0f, ul.o());
                lscVar.setVisibility(0);
                lscVar.invalidate();
            }
            mscVar3.Y.addView(mscVar3.H, n0f.k(0.0f, 22.0f, 0.0f, 0.0f, -1, 30));
        }
        mscVar3.Y.setClipChildren(false);
        mscVar3.Y.setClipToPadding(false);
        mscVar3.Y.setPadding(0, 0, 0, ul.M(15.0f));
        mscVar3.V = new z54(activity);
        mscVar3.R = new mp0(activity, ircVar);
        mscVar3.V.setAlpha(0.0f);
        mscVar3.R.setVisibility(8);
        hscVar.addView(mscVar3.E, n0f.d(yt7.h3, 204.0f, 1, 0.0f, 93.0f, 0.0f, 0.0f));
        hscVar.addView(mscVar3.Y, n0f.d(-1, -2.0f, 0, 0.0f, 135.0f, 0.0f, 0.0f));
        hscVar.addView(mscVar3.P, n0f.d(-2, -2.0f, 1, 0.0f, 0.0f, 0.0f, 0.0f));
        hscVar.addView(mscVar3.S, n0f.d(yt7.a5, -2.0f, 49, 0.0f, 118.0f, 0.0f, 0.0f));
        hscVar.addView(mscVar3.O, n0f.d(-2, -2.0f, 1, 0.0f, 0.0f, 0.0f, 0.0f));
        hscVar.addView(mscVar3.V, n0f.d(-1, 52.0f, 5, 0.0f, 0.0f, 0.0f, 0.0f));
        hscVar.addView(mscVar3.R, n0f.d(-1, -2.0f, 3, 0.0f, 380.0f, 0.0f, 0.0f));
        mscVar3.j0 = new jrc(activity);
        mscVar3.e = new dvc(activity, ircVar);
        mscVar3.f = new dvc(activity, ircVar);
        mscVar3.h = new dvc(activity, ircVar);
        mscVar3.n = new jsc(activity, 52.0f);
        mscVar3.e.setTranslationY(ul.M(100.0f));
        mscVar3.e.setScaleX(0.0f);
        mscVar3.e.setScaleY(0.0f);
        mscVar3.e.animate().setStartDelay(150L).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(250L).start();
        mscVar3.f.setTranslationY(ul.M(100.0f));
        mscVar3.f.setScaleX(0.0f);
        mscVar3.f.setScaleY(0.0f);
        mscVar3.f.animate().setStartDelay(166L).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(250L).start();
        mscVar3.h.setTranslationY(ul.M(100.0f));
        mscVar3.h.setScaleX(0.0f);
        mscVar3.h.setScaleY(0.0f);
        mscVar3.h.animate().setStartDelay(182L).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(250L).start();
        mscVar3.n.setTranslationY(ul.M(100.0f));
        mscVar3.n.setScaleX(0.0f);
        mscVar3.n.setScaleY(0.0f);
        mscVar3.n.animate().setStartDelay(198L).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(250L).start();
        mscVar3.j0.addView(mscVar3.e);
        mscVar3.j0.addView(mscVar3.f);
        mscVar3.j0.addView(mscVar3.h);
        mscVar3.j0.addView(mscVar3.n);
        o4 o4Var = new o4(activity);
        mscVar3.f0 = o4Var;
        o4Var.setListener(new ksc(mscVar3));
        mscVar3.f0.setScaleX(1.15f);
        mscVar3.f0.setScaleY(1.15f);
        hscVar.addView(mscVar3.j0, n0f.e(-1, -2, 80));
        float f = ul.Q1() ? 100 : 27;
        hscVar.addView(mscVar3.f0, n0f.d(-1, 186.0f, 80, f, 0.0f, f, 0.0f));
        ImageView imageView = new ImageView(activity);
        mscVar3.J = imageView;
        imageView.setBackground(svb.f0(qo2.o(-1, 76), 1, -1));
        mscVar3.J.setImageResource(R.drawable.msg_addcontact);
        mscVar3.J.setPadding(ul.M(16.0f), ul.M(16.0f), ul.M(16.0f), ul.M(16.0f));
        hscVar.addView(mscVar3.J, n0f.e(56, 56, 53));
        b7f.a(mscVar3.J);
        ImageView imageView2 = new ImageView(activity);
        mscVar3.I = imageView2;
        imageView2.setBackground(svb.f0(qo2.o(-1, 76), 1, -1));
        mscVar3.I.setImageResource(R.drawable.msg_call_minimize_shadow);
        mscVar3.I.setPadding(ul.M(16.0f), ul.M(16.0f), ul.M(16.0f), ul.M(16.0f));
        mscVar3.I.setContentDescription(fg6.M0(2131753741, null));
        hscVar.addView(mscVar3.I, n0f.e(56, 56, 51));
        b7f.a(mscVar3.I);
        h51 h51Var = new h51((Context) activity, (byte) 5);
        mscVar3.L = h51Var;
        h51Var.setContentDescription(fg6.M0(2131742833, null));
        mscVar3.L.setBackground(svb.f0(qo2.o(-1, 76), 1, -1));
        mscVar3.L.setPadding(ul.M(12.0f), ul.M(12.0f), ul.M(12.0f), ul.M(12.0f));
        hscVar.addView(mscVar3.L, n0f.d(56, 56.0f, 53, 0.0f, 56.0f, 0.0f, 0.0f));
        mscVar3.L.setAlpha(0.0f);
        mscVar3.L.setOnClickListener(new yrc(mscVar3, (byte) 5));
        byte b2 = 6;
        mscVar3.I.setOnClickListener(new yrc(mscVar3, b2));
        mscVar3.J.setOnClickListener(new vpb(mscVar3, activity, (byte) 16));
        if (mscVar3.u0.b) {
            mscVar3.I.setVisibility(8);
            mscVar3.J.setVisibility(8);
        }
        zsc zscVar = new zsc(activity);
        zscVar.a = new HashMap();
        zscVar.b = new ArrayList();
        zscVar.c = new ArrayList();
        TextPaint textPaint = new TextPaint();
        zscVar.r = textPaint;
        zscVar.setOrientation(1);
        zscVar.n = ircVar;
        TransitionSet transitionSet = new TransitionSet();
        zscVar.d = transitionSet;
        byte b3 = 5;
        transitionSet.addTransition(new Fade(2).setDuration(150L)).addTransition(new ChangeBounds().setDuration(200L)).addTransition(new j7(b3).setDuration(200L));
        transitionSet.setOrdering(0);
        textPaint.setTextSize(ul.M(14.0f));
        mscVar3.M0 = zscVar;
        zscVar.setGravity(80);
        mscVar3.M0.setOnViewsUpdated(new xrc(mscVar3, b3));
        hscVar.addView(mscVar3.M0, n0f.d(-1, 200.0f, 80, 16.0f, 0.0f, 16.0f, 0.0f));
        wuc wucVar = new wuc(activity, 3, ircVar, true);
        wucVar.q(true);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        wucVar.L = alignment;
        wucVar.d = -1L;
        wucVar.r0 = new xrc(mscVar3, b2);
        wucVar.U = true;
        wucVar.h = ul.M(320.0f);
        wucVar.e = true;
        wucVar.n(10.0f, 6.0f, 10.0f, 6.0f);
        wucVar.r(8.0f);
        mscVar3.N0 = wucVar;
        wucVar.u(fg6.M0(2131743849, null));
        hscVar.addView(mscVar3.N0, n0f.d(-2, -2.0f, 80, 19.0f, 0.0f, 19.0f, 0.0f));
        wuc wucVar2 = new wuc(activity, 1, ircVar, false);
        wucVar2.q(true);
        wucVar2.L = alignment;
        wucVar2.d = 4000L;
        wucVar2.U = true;
        wucVar2.h = ul.M(320.0f);
        wucVar2.e = true;
        wucVar2.n(10.0f, 6.0f, 10.0f, 6.0f);
        wucVar2.r(8.0f);
        mscVar3.O0 = wucVar2;
        wucVar2.u(fg6.M0(2131742896, null));
        hscVar.addView(mscVar3.O0, n0f.d(-2, -2.0f, 1, 0.0f, 0.0f, 0.0f, 0.0f));
        mscVar3.y();
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            if (!mscVar3.U0) {
                TL_phone.PhoneCall phoneCall = sharedInstance.privateCall;
                mscVar3.U0 = phoneCall != null && phoneCall.video;
            }
            mscVar3.f();
        }
        fscVar2.addView(hscVar);
        if (z) {
            mscVar3.F0 = 0.0f;
            mscVar3.I0 = true;
            VoIPService sharedInstance2 = VoIPService.getSharedInstance();
            if (sharedInstance2 != null && sharedInstance2.getVideoState(false) == 2) {
                mscVar3.d0.setStub(dtc.d().s);
                mscVar3.e0.setStub(dtc.d().r);
            }
            mscVar3.u0.setAlpha(0.0f);
            mscVar3.y();
            mscVar3.E0 = true;
            dtc.T = true;
            if (dtc.V != null) {
                dtc.U.getClass();
                throw null;
            }
            mscVar3.L0.d();
            ul.f3(new xrc(mscVar3, (byte) 11), 32L);
        } else {
            mscVar3.F0 = 1.0f;
            mscVar3.x();
        }
        etc.c();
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
        float f7 = dtc.d().d.x + dtc.d().F;
        float f8 = dtc.d().d.y + dtc.d().G;
        final float x = this.Z.getX();
        final float y = this.Z.getY();
        final float scaleX = this.Z.getScaleX();
        dtc.U.getClass();
        final float measuredWidth2 = f7 - ((this.d0.getMeasuredWidth() - (this.d0.getMeasuredWidth() * 0.25f)) / 2.0f);
        final float measuredHeight2 = f8 - ((this.d0.getMeasuredHeight() - (this.d0.getMeasuredHeight() * 0.25f)) / 2.0f);
        boolean z4 = this.m0;
        urc urcVar = this.Z;
        final float f9 = 0.0f;
        if (z4) {
            int measuredWidth3 = urcVar.getMeasuredWidth();
            if (!this.n0 || measuredWidth3 == 0) {
                c = 0;
                f5 = 0.0f;
                measuredWidth = 1.0f;
                f6 = 1.0f;
                z3 = false;
            } else {
                f5 = (this.u0.getMeasuredWidth() / measuredWidth3) * 0.25f * 0.4f;
                c = 0;
                measuredWidth = iq1.h(dtc.d().f, 0.25f, 0.4f, (dtc.d().f * 0.25f) + (f7 - ((this.Z.getMeasuredWidth() - (this.Z.getMeasuredWidth() * f5)) / 2.0f))) - ul.M(4.0f);
                f6 = iq1.h(dtc.d().h, 0.25f, 0.4f, (dtc.d().h * 0.25f) + (f8 - ((this.Z.getMeasuredHeight() - (this.Z.getMeasuredHeight() * f5)) / 2.0f))) - ul.M(4.0f);
                z3 = true;
            }
            float f10 = f5;
            measuredHeight = f6;
            z2 = z3;
            f = f10;
        } else {
            c = 0;
            measuredWidth = f7 - ((urcVar.getMeasuredWidth() - (this.Z.getMeasuredWidth() * 0.25f)) / 2.0f);
            measuredHeight = f8 - ((this.Z.getMeasuredHeight() - (this.Z.getMeasuredHeight() * 0.25f)) / 2.0f);
            f = 0.25f;
            z2 = true;
        }
        final float f11 = measuredWidth;
        final float M = this.m0 ? ul.M(4.0f) : 0.0f;
        final float M2 = (ul.M(4.0f) * 1.0f) / f;
        if (this.m0) {
            dtc.U.getClass();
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
            this.d0.setRoundCorners((ul.M(6.0f) * 1.0f) / 0.25f);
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
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: bsc
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float f13 = 1.0f - floatValue;
                msc mscVar = msc.this;
                mscVar.F0 = f13;
                mscVar.x();
                if (z2) {
                    float f14 = (f * floatValue) + (scaleX * f13);
                    mscVar.Z.setScaleX(f14);
                    mscVar.Z.setScaleY(f14);
                    mscVar.Z.setTranslationX((f11 * floatValue) + (x * f13));
                    mscVar.Z.setTranslationY((measuredHeight * floatValue) + (y * f13));
                    mscVar.Z.setCornerRadius((M2 * floatValue) + (M * f13));
                    mscVar.Z.setAlpha((f9 * floatValue) + (1.0f * f13));
                }
                float f15 = (f12 * floatValue) + (1.0f * f13);
                mscVar.d0.setScaleX(f15);
                mscVar.d0.setScaleY(f15);
                float f16 = 0.0f * f13;
                float f17 = (measuredWidth2 * floatValue) + f16;
                float f18 = (measuredHeight2 * floatValue) + f16;
                mscVar.d0.setTranslationX(f17);
                mscVar.d0.setTranslationY(f18);
                mscVar.d0.setRoundCorners(((ul.M(4.0f) * floatValue) * 1.0f) / f15);
                if (!mscVar.Z.Q) {
                    mscVar.e0.d(false, floatValue);
                }
                mscVar.u0.invalidate();
            }
        });
        return ofFloat;
    }

    public final void b() {
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().unregisterStateListener(this);
        }
        yt7.e().n(this, yt7.T4);
        yt7.f(this.a).n(this, yt7.R4);
        yt7.e().n(this, yt7.n4);
        yt7.e().n(this, yt7.F2);
        yt7.e().n(this, yt7.L5);
        pjc pjcVar = this.N;
        if (pjcVar != null) {
            pjcVar.dismiss();
            this.N = null;
        }
    }

    public final void c(boolean z) {
        ValueAnimator ofFloat;
        if (this.B0 && this.C0 != z && this.x0) {
            this.C0 = z;
            suc sucVar = this.x;
            byte b = 1;
            if (sucVar.L && z != sucVar.F) {
                sucVar.F = z;
                float[] fArr = {1.0f, 0.0f};
                if (z) {
                    // fill-array-data instruction
                    fArr[0] = 0.0f;
                    fArr[1] = 1.0f;
                    ofFloat = ValueAnimator.ofFloat(fArr);
                } else {
                    ofFloat = ValueAnimator.ofFloat(fArr);
                }
                sucVar.c = ofFloat;
                ofFloat.addUpdateListener(new ruc(sucVar, b));
                sucVar.c.setInterpolator(n63.f);
                sucVar.c.setDuration(200L);
                sucVar.c.start();
            }
            if (z) {
                int i = fma.a1;
                if (i < 2) {
                    fma.a1 = i + 2;
                    SharedPreferences.Editor edit = qh7.e1().edit();
                    edit.putInt("callEncryptionHintDisplayedCount", fma.a1);
                    edit.apply();
                }
                this.O0.f(true);
                ul.r(this.S0);
                this.R0 = false;
                if (this.E.getVisibility() == 0) {
                    this.E.animate().setStartDelay(0L).translationY(ul.M(48.0f)).scaleY(0.1f).scaleX(0.1f).alpha(0.0f).setDuration(200L).setInterpolator(n63.f).start();
                }
                this.P.animate().setListener(null).cancel();
                this.P.setVisibility(0);
                this.P.setAlpha(0.0f);
                this.P.setScaleX(0.3f);
                this.P.setScaleY(0.3f);
                this.P.animate().alpha(1.0f).scaleY(1.0f).scaleX(1.0f).setDuration(340L).setInterpolator(n63.g).start();
                ViewPropertyAnimator translationY = this.O.animate().scaleX(1.72f).scaleY(1.72f).translationY(ul.M(140.0f));
                n63 n63Var = n63.f;
                er8.t(translationY, n63Var, 400L);
                this.S.animate().setListener(null).cancel();
                this.S.setVisibility(0);
                this.S.setTranslationY(-ul.M(120.0f));
                this.S.setScaleX(0.7f);
                this.S.setScaleY(0.7f);
                this.S.setAlpha(0.0f);
                this.S.animate().alpha(1.0f).translationY(0.0f).scaleX(1.0f).scaleY(1.0f).setDuration(400L).setListener(new csc(this, (byte) 3)).setInterpolator(n63Var).start();
            } else {
                if (this.E.getVisibility() == 0) {
                    this.E.animate().setStartDelay(50L).translationY(0.0f).scaleX(1.0f).scaleY(1.0f).alpha(1.0f).setDuration(250L).setInterpolator(n63.f).start();
                }
                this.P.animate().setListener(null).cancel();
                ViewPropertyAnimator duration = this.P.animate().alpha(0.0f).scaleY(0.3f).scaleX(0.3f).setDuration(230L);
                n63 n63Var2 = n63.f;
                duration.setInterpolator(n63Var2).setListener(new oi4(this.P)).start();
                this.O.animate().scaleX(1.0f).scaleY(1.0f).translationY(0.0f).setInterpolator(n63Var2).setDuration(280L).start();
                this.S.animate().setListener(null).cancel();
                this.S.animate().alpha(0.0f).scaleY(0.7f).scaleX(0.7f).translationY(-ul.M(120.0f)).setListener(new csc(this, (byte) 4)).setDuration(250L).setInterpolator(n63Var2).start();
            }
            this.q0 = this.p0;
            y();
        }
    }

    public final void d() {
        this.u0.b();
    }

    @Override // ut7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yt7.R4) {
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
        if (i == yt7.n4) {
            v(true);
            return;
        }
        if (i == yt7.F2) {
            this.u0.b();
            return;
        }
        if (i == yt7.T4) {
            this.E.setAmplitude(((Float) objArr[0]).floatValue() * 15.0f);
            return;
        }
        if (i == yt7.L5) {
            boolean booleanValue = ((Boolean) objArr[0]).booleanValue();
            this.g0 = booleanValue;
            if (booleanValue) {
                this.E.b(true, true);
            }
        }
    }

    public final void e() {
        msc mscVar;
        byte b = 0;
        if (this.g1) {
            this.g1 = false;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
            this.i1 = ofFloat;
            mscVar = this;
            ofFloat.addUpdateListener(new hw4(mscVar, this.f1, this.Y0, this.Z0, (byte) 2));
            mscVar.i1.addListener(new csc(mscVar, b));
            mscVar.i1.setDuration(350L);
            mscVar.i1.setInterpolator(n63.f);
            mscVar.i1.start();
        } else {
            mscVar = this;
        }
        mscVar.h1 = false;
        mscVar.a1 = false;
    }

    public final void f() {
        this.e0.d.b(VideoCapturerDevice.getEglBase().getEglBaseContext(), new dsc(this));
        this.d0.d.c(VideoCapturerDevice.getEglBase().getEglBaseContext(), new esc(this), EglBase.CONFIG_PLAIN, new nsc());
        this.c0.b(VideoCapturerDevice.getEglBase().getEglBaseContext(), null);
    }

    public final void g() {
        if (this.G0 || this.E0) {
            return;
        }
        gsc gscVar = this.o0;
        if (gscVar != null) {
            gscVar.a(false, false);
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
                msc mscVar = m1;
                dtc.f(mscVar.b, mscVar.a, mscVar.u0.getMeasuredWidth(), measuredHeight, 1);
                WindowInsets windowInsets = m1.r0;
                if (windowInsets != null) {
                    dtc.W = windowInsets.getSystemWindowInsetTop();
                    m1.r0.getSystemWindowInsetBottom();
                }
            }
            if (dtc.d() != null) {
                ViewPropertyAnimator duration = this.L.animate().alpha(0.0f).setDuration(150L);
                n63 n63Var = n63.f;
                duration.setInterpolator(n63Var).start();
                this.I.animate().alpha(0.0f).setDuration(150L).setInterpolator(n63Var).start();
                this.J.animate().alpha(0.0f).setDuration(150L).setInterpolator(n63Var).start();
                this.O.animate().alpha(0.0f).setDuration(150L).setInterpolator(n63Var).start();
                this.Y.animate().alpha(0.0f).setDuration(150L).setInterpolator(n63Var).start();
                this.j0.animate().alpha(0.0f).setDuration(350L).setInterpolator(n63Var).start();
                this.h0.animate().alpha(0.0f).setDuration(350L).setInterpolator(n63Var).start();
                this.i0.animate().alpha(0.0f).setDuration(350L).setInterpolator(n63Var).start();
                this.a0.animate().alpha(0.0f).setDuration(350L).setInterpolator(n63Var).start();
                this.M0.animate().alpha(0.0f).setDuration(350L).setInterpolator(n63Var).start();
                dtc.T = true;
                this.E0 = true;
                ValueAnimator a = a(false);
                this.L0.d();
                a.addListener(new csc(this, b));
                a.setDuration(350L);
                a.setInterpolator(n63Var);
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
        this.n.c(R.drawable.calls_decline, -1, -1041108, 1.0f, true, fg6.M0(2131743005, null), false, false);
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
        final int M = ul.M(24.0f);
        final int M2 = ul.M(62.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: zrc
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator3) {
                float floatValue = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                msc mscVar = msc.this;
                mscVar.f0.setTranslationY(M2 * floatValue);
                int i = (int) (marginEnd - ((r0 + M) * floatValue));
                ViewGroup.MarginLayoutParams marginLayoutParams2 = marginLayoutParams;
                marginLayoutParams2.leftMargin = i;
                marginLayoutParams2.rightMargin = i;
                mscVar.f0.requestLayout();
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
        animatorSet.addListener(new li8((Object) this, (Object) runnable, (byte) 23));
        animatorSet.start();
        ul.f3(new xrc(this, (byte) 7), 133L);
    }

    public final void j(dvc dvcVar, VoIPService voIPService) {
        if (!this.n0) {
            dvcVar.d(2, false, false);
            dvcVar.setOnBtnClickedListener(null);
            dvcVar.setEnabled(false);
        } else {
            dvcVar.setEnabled(true);
            if (voIPService.isFrontFaceCamera()) {
                dvcVar.d(2, !voIPService.isSwitchingCamera(), false);
            } else {
                dvcVar.d(2, voIPService.isSwitchingCamera(), false);
            }
            dvcVar.setOnBtnClickedListener(new db8((Object) this, (Object) voIPService, (Object) dvcVar, (byte) 19));
        }
    }

    public final void k(dvc dvcVar, VoIPService voIPService, boolean z) {
        dvcVar.d(1, voIPService.isMicMute(), false);
        urc urcVar = this.Z;
        boolean isMicMute = voIPService.isMicMute();
        ValueAnimator valueAnimator = urcVar.g0;
        if (z) {
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(urcVar.L, isMicMute ? 1.0f : 0.0f);
            urcVar.g0 = ofFloat;
            ofFloat.addUpdateListener(urcVar.h0);
            urcVar.g0.setDuration(150L);
            urcVar.g0.start();
        } else {
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            urcVar.L = isMicMute ? 1.0f : 0.0f;
            urcVar.invalidate();
        }
        dvcVar.setOnBtnClickedListener(new wrc(this, (byte) 4));
    }

    public final void l(final dvc dvcVar, final VoIPService voIPService) {
        VoipAudioManager voipAudioManager = VoipAudioManager.get();
        final int i = 0;
        if (voIPService.isBluetoothOn()) {
            dvcVar.d(4, false, false);
            i = 2;
        } else if (voipAudioManager.isSpeakerphoneOn()) {
            dvcVar.d(5, true, false);
        } else {
            dvcVar.d(5, false, false);
            i = 1;
        }
        dvcVar.setEnabled(true);
        dvcVar.setOnBtnClickedListener(new bvc() { // from class: asc
            @Override // bvc
            public final void c(cvc cvcVar) {
                if (VoIPService.getSharedInstance() != null) {
                    msc mscVar = msc.this;
                    ul.r(mscVar.S0);
                    mscVar.R0 = false;
                    VoIPService.getSharedInstance().toggleSpeakerphoneOrShowRouteSheet(mscVar.b, false, Integer.valueOf(i));
                    mscVar.l(dvcVar, voIPService);
                }
            }
        });
    }

    public final void m(dvc dvcVar, VoIPService voIPService, boolean z) {
        if (!((this.n0 || this.m0) ? true : voIPService.isVideoAvailable())) {
            dvcVar.d(3, true, false);
            dvcVar.setOnClickListener(null);
            dvcVar.setEnabled(false);
            return;
        }
        if (!this.n0) {
            dvcVar.d(3, true, z);
        } else if (voIPService.isScreencast()) {
            dvcVar.d(3, false, z);
        } else {
            dvcVar.d(3, false, z);
        }
        dvcVar.setOnBtnClickedListener(new wrc(this, (byte) 5));
        dvcVar.setEnabled(true);
    }

    public final void o(boolean z, boolean z2) {
        boolean z3 = (this.n0 || this.m0) ? false : true;
        ks5 ks5Var = this.E;
        byte b = 8;
        if (!z) {
            ks5Var.animate().setListener(null).cancel();
            this.E.setTranslationY(0.0f);
            this.E.setAlpha(1.0f);
            this.E.setScaleX(1.0f);
            this.E.setScaleY(1.0f);
            this.E.setVisibility(z3 ? 0 : 8);
        } else if (z3) {
            if (ks5Var.getTag() == null) {
                this.E.animate().setListener(null).cancel();
                this.E.setVisibility(0);
                if (!this.C0) {
                    ks5 ks5Var2 = this.E;
                    if (z2) {
                        ks5Var2.setAlpha(0.0f);
                        this.E.animate().alpha(1.0f).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(150L).setInterpolator(n63.f).start();
                    } else {
                        ks5Var2.setAlpha(0.0f);
                        this.E.setTranslationY(-ul.M(135.0f));
                        this.E.animate().alpha(1.0f).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(150L).setInterpolator(n63.f).start();
                    }
                } else if (z2) {
                    this.E.setAlpha(0.0f);
                    this.E.setTranslationY(ul.M(48.0f));
                    this.E.setScaleX(0.1f);
                    this.E.setScaleY(0.1f);
                }
            }
        } else if (ks5Var.getTag() != null) {
            this.E.animate().setListener(null).cancel();
            this.E.setTranslationY(0.0f);
            this.E.animate().alpha(0.0f).setDuration(150L).scaleX(0.1f).scaleY(0.1f).setInterpolator(n63.f).setListener(new csc(this, b)).start();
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
        etc.c();
        y();
    }

    @Override // org.telegram.messenger.voip.VoIPService.StateListener
    public final void onSignalBarsCountChanged(int i) {
        vuc vucVar;
        byte b = 1;
        if (i > 0) {
            this.j1 = true;
        }
        if (this.G == null || (vucVar = this.w) == null) {
            return;
        }
        int i2 = vucVar.W;
        if ((i2 == 2 || i2 == 3) && this.j1) {
            ul.f3(new lqc(this, i, b), 400L);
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
        z73 z73Var = new z73(0, null, this.b);
        boolean[] zArr = new boolean[3];
        z73Var.S = fg6.M0(2131743002, null);
        z73Var.U = charSequence;
        z73Var.m0 = fg6.M0(2131747506, null);
        z73Var.n0 = null;
        z73Var.show();
        for (int i = 0; i < 3; i++) {
            if (zArr[i] && (textView = (TextView) z73Var.f(-(i + 1))) != null) {
                qwb.X(textView, svb.q7, z73Var.r1);
            }
        }
        z73Var.setCanceledOnTouchOutside(true);
        z73Var.setOnDismissListener(new yg8(this, (byte) 15));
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
        urc urcVar = this.Z;
        if (i != 0) {
            boolean z2 = (urcVar.getTag() == null || ((Integer) this.Z.getTag()).intValue() == 0) ? false : z;
            urc urcVar2 = this.Z;
            if (!z) {
                urcVar2.setVisibility(0);
            } else if (urcVar2.getTag() != null && ((Integer) this.Z.getTag()).intValue() == 0) {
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
                animatorSet3.playTogether(ObjectAnimator.ofFloat(this.Z, (Property<urc, Float>) View.ALPHA, 0.0f, 1.0f), ObjectAnimator.ofFloat(this.Z, (Property<urc, Float>) View.SCALE_X, 0.7f, 1.0f), ObjectAnimator.ofFloat(this.Z, (Property<urc, Float>) View.SCALE_Y, 0.7f, 1.0f));
                this.A0 = animatorSet3;
                animatorSet3.setDuration(150L).start();
            }
            if (this.Z.getTag() == null || ((Integer) this.Z.getTag()).intValue() != 2) {
                urc urcVar3 = this.Z;
                if (urcVar3.E < 0.0f) {
                    urcVar3.d(1.0f, 1.0f);
                    this.b0 = true;
                }
            }
            this.Z.c(i == 2, z2);
            this.b0 = i != 2;
        } else if (!z) {
            urcVar.setVisibility(8);
        } else if (urcVar.getTag() != null && ((Integer) this.Z.getTag()).intValue() != 0) {
            AnimatorSet animatorSet4 = this.A0;
            if (animatorSet4 != null) {
                animatorSet4.removeAllListeners();
                this.A0.cancel();
            }
            AnimatorSet animatorSet5 = new AnimatorSet();
            urc urcVar4 = this.Z;
            animatorSet5.playTogether(ObjectAnimator.ofFloat(urcVar4, (Property<urc, Float>) View.ALPHA, urcVar4.getAlpha(), 0.0f));
            if (this.Z.getTag() != null && ((Integer) this.Z.getTag()).intValue() == 2) {
                urc urcVar5 = this.Z;
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(urcVar5, (Property<urc, Float>) View.SCALE_X, urcVar5.getScaleX(), 0.7f);
                urc urcVar6 = this.Z;
                animatorSet5.playTogether(ofFloat, ObjectAnimator.ofFloat(urcVar6, (Property<urc, Float>) View.SCALE_Y, urcVar6.getScaleX(), 0.7f));
            }
            this.A0 = animatorSet5;
            animatorSet5.addListener(new csc(this, (byte) 7));
            this.A0.setDuration(250L).setInterpolator(n63.f);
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
        dxb dxbVar = this.Q0;
        if (z) {
            if (!z2) {
                this.N0.f(true);
                this.O0.f(true);
                ViewPropertyAnimator translationY = this.F.animate().alpha(1.0f).setDuration(150L).translationY(0.0f);
                n63 n63Var = n63.f;
                translationY.setInterpolator(n63Var).start();
                this.G.animate().alpha(1.0f).setDuration(150L).translationY(0.0f).setInterpolator(n63Var).start();
                this.L.animate().alpha(1.0f).translationY(0.0f).setDuration(150L).setInterpolator(n63Var).start();
                this.I.animate().alpha(1.0f).translationY(0.0f).setDuration(150L).setInterpolator(n63Var).start();
                this.J.animate().alpha(1.0f).translationY(0.0f).setDuration(150L).setInterpolator(n63Var).start();
                this.O.animate().alpha(1.0f).translationY(0.0f).setDuration(150L).setInterpolator(n63Var).start();
                this.j0.animate().alpha(1.0f).translationY(0.0f).setDuration(150L).setInterpolator(n63Var).start();
                this.h0.animate().alpha(1.0f).setDuration(150L).setInterpolator(n63Var).start();
                this.i0.animate().alpha(1.0f).setDuration(150L).setInterpolator(n63Var).start();
                ValueAnimator ofFloat = ValueAnimator.ofFloat(this.y0, 1.0f);
                this.P0 = ofFloat;
                ofFloat.addUpdateListener(dxbVar);
                this.P0.setDuration(150L).setInterpolator(n63Var);
                this.P0.start();
                this.j0.setEnabled(true);
            }
        } else if (z2) {
            ViewPropertyAnimator duration = this.L.animate().alpha(0.0f).translationY(-ul.M(10.0f)).setDuration(150L);
            n63 n63Var2 = n63.f;
            duration.setInterpolator(n63Var2).start();
            this.I.animate().alpha(0.0f).translationY(-ul.M(10.0f)).setDuration(150L).setInterpolator(n63Var2).start();
            this.J.animate().alpha(0.0f).translationY(-ul.M(10.0f)).setDuration(150L).setInterpolator(n63Var2).start();
            this.O.animate().alpha(0.0f).translationY(-ul.M(10.0f)).setDuration(150L).setInterpolator(n63Var2).start();
            this.F.animate().alpha(0.0f).setDuration(150L).translationY(-ul.M(10.0f)).setInterpolator(n63Var2).start();
            this.G.animate().alpha(0.0f).setDuration(150L).translationY(-ul.M(10.0f)).setInterpolator(n63Var2).start();
            this.j0.animate().alpha(0.0f).translationY(ul.M(10.0f)).setDuration(150L).setInterpolator(n63Var2).start();
            this.h0.animate().alpha(0.0f).setDuration(150L).setInterpolator(n63Var2).start();
            this.i0.animate().alpha(0.0f).setDuration(150L).setInterpolator(n63Var2).start();
            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(this.y0, 0.0f);
            this.P0 = ofFloat2;
            ofFloat2.addUpdateListener(dxbVar);
            this.P0.setDuration(150L).setInterpolator(n63Var2);
            this.P0.start();
            ul.r(this.S0);
            this.R0 = false;
            this.j0.setEnabled(false);
            this.O0.f(true);
            i = yt7.f2;
            this.x0 = z;
            fsc fscVar = this.u0;
            if (z) {
                fscVar.setSystemUiVisibility(fscVar.getSystemUiVisibility() | 4);
            } else {
                fscVar.setSystemUiVisibility(fscVar.getSystemUiVisibility() & (-5));
            }
            this.M0.animate().translationY((-ul.M(16.0f)) - (this.x0 ? ul.M(80.0f) : 0)).setDuration(150L).setStartDelay(i).setInterpolator(n63.f).start();
        }
        i = 0;
        this.x0 = z;
        fsc fscVar2 = this.u0;
        if (z) {
        }
        this.M0.animate().translationY((-ul.M(16.0f)) - (this.x0 ? ul.M(80.0f) : 0)).setDuration(150L).setStartDelay(i).setInterpolator(n63.f).start();
    }

    public final void s() {
        if (VoIPService.getSharedInstance() != null) {
            xrc xrcVar = this.S0;
            ul.r(xrcVar);
            this.R0 = false;
            if (this.z0 && this.x0) {
                ul.f3(xrcVar, 3000L);
                this.R0 = true;
            }
        }
    }

    public final void t() {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            if (this.w0.isTouchExplorationEnabled()) {
                this.s.announceForAccessibility(!this.n0 ? fg6.M0(2131754727, null) : fg6.M0(2131754728, null));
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
                gsc gscVar = new gsc(this, this.s.getContext(), r0[0], r0[1]);
                this.o0 = gscVar;
                WindowInsets windowInsets = this.r0;
                if (windowInsets != null) {
                    gscVar.setBottomPadding(windowInsets.getSystemWindowInsetBottom());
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
                Transition duration = new j7((byte) 4).setDuration(250L);
                n63 n63Var = n63.f;
                transitionSet.addTransition(duration.setInterpolator(n63Var)).addTransition(new ChangeBounds().setDuration(250L).setInterpolator(n63Var));
                transitionSet.excludeChildren(juc.class, true);
                transitionSet.excludeChildren(dvc.class, true);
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
                this.n.c(R.drawable.calls_decline, -1, -1041108, 1.0f, true, fg6.M0(2131743005, null), false, z);
                this.n.setOnClickListener(new yrc(this, null == true ? 1 : 0));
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
    /* JADX WARN: Type inference failed for: r0v17, types: [gf0] */
    /* JADX WARN: Type inference failed for: r0v18, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r0v19 */
    /* JADX WARN: Type inference failed for: r0v20, types: [jm] */
    /* JADX WARN: Type inference failed for: r0v35 */
    /* JADX WARN: Type inference failed for: r2v19, types: [gf0] */
    /* JADX WARN: Type inference failed for: r2v20, types: [gf0] */
    /* JADX WARN: Type inference failed for: r2v3, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r2v5, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r2v6, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r2v7, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r2v8, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r2v9, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r3v12, types: [int] */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v25 */
    /* JADX WARN: Type inference failed for: r6v0, types: [gf0[]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void v(boolean z) {
        VoIPService sharedInstance;
        byte[] bArr;
        ?? r6;
        Drawable[] drawableArr;
        boolean z2;
        am amVar;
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
            if4.g(e, false);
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
                yx3.k(emojifyForCall[i2]);
                ux3 g = yx3.g(emojifyForCall[i2]);
                if (g != null) {
                    g.setBounds(z3 ? 1 : 0, z3 ? 1 : 0, ul.M(40.0f), ul.M(40.0f));
                    g.b();
                    int[] iArr = new int[1];
                    TextPaint textPaint = new TextPaint(1);
                    textPaint.setTextSize(ul.M(28.0f));
                    CharSequence m = yx3.m(emojifyForCall[i2], textPaint.getFontMetricsInt(), z3, iArr, z3 ? 1 : 0);
                    boolean z4 = m instanceof Spannable;
                    int i3 = this.a;
                    if (z4) {
                        Spannable spannable = (Spannable) m;
                        vx3[] vx3VarArr = (vx3[]) spannable.getSpans(z3 ? 1 : 0, spannable.length(), vx3.class);
                        um[] umVarArr = (um[]) spannable.getSpans(z3 ? 1 : 0, spannable.length(), um.class);
                        if (vx3VarArr != null) {
                            if ((iArr[z3 ? 1 : 0] - vx3VarArr.length) - (umVarArr == null ? z3 ? 1 : 0 : umVarArr.length) <= 0) {
                                int length = vx3VarArr.length;
                                int i4 = z3 ? 1 : 0;
                                ?? r3 = z3;
                                while (i4 < length) {
                                    vx3 vx3Var = vx3VarArr[i4];
                                    TLRPC.TL_inputStickerSetShortName tL_inputStickerSetShortName = new TLRPC.TL_inputStickerSetShortName();
                                    tL_inputStickerSetShortName.short_name = "StaticEmoji";
                                    TLRPC.TL_messages_stickerSet m0 = yw6.d0(i3).m0(tL_inputStickerSetShortName, Integer.valueOf((int) r3), false, true, new ax9(this, (byte) 23));
                                    if (m0 != null) {
                                        String replace = vx3Var.d.replace("️", "");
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
                                            if (TextUtils.equals(k97.V(document, null, null).replace("️", ""), replace)) {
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
                            if ((drawable instanceof jm) && ((jm) drawable).h() == document.id) {
                                r0 = (jm) drawableArr[i2];
                            } else {
                                jm jmVar = new jm(21, i3, document);
                                drawableArr[i2] = jmVar;
                                r0 = jmVar;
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
                if (drawable2 instanceof ux3) {
                    z2 = ((ux3) drawable2).a();
                } else {
                    if ((drawable2 instanceof jm) && (amVar = ((jm) drawable2).k) != null) {
                        Drawable drawable3 = amVar.b0;
                        if (!(drawable3 instanceof ux3) || ((ux3) drawable3).a()) {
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
                            er8.t(r6[i8].animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f), n63.k, 250L);
                        }
                    }
                }
                this.O0.postDelayed(new xrc(this, (byte) 9), 1000L);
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
        h51 h51Var = this.L;
        if (i2 != i) {
            ul.N3(h51Var, i);
        } else {
            h51Var.setImageResource(i);
        }
        this.K = i;
    }

    public final void x() {
        this.k0.setColor(qo2.o(-16777216, (int) (this.y0 * 102.0f * this.F0)));
        this.l0.setColor(qo2.o(-16777216, (int) (127.5f * this.F0)));
        hsc hscVar = this.s;
        if (hscVar != null) {
            hscVar.invalidate();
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
        urc urcVar;
        urc urcVar2;
        boolean z6;
        boolean z7;
        boolean z8;
        guc gucVar;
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
        n63 n63Var;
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
            this.G.b(fg6.M0(2131743013, null), true, z13);
        } else {
            if (i5 != 3) {
                if (i5 == 4) {
                    this.G.b(fg6.M0(2131743002, null), false, z13);
                    VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                    String lastError = sharedInstance2 != null ? sharedInstance2.getLastError() : Instance.ERROR_UNKNOWN;
                    if (TextUtils.equals(lastError, Instance.ERROR_UNKNOWN)) {
                        ul.f3(new xrc(this, (byte) 2), 1000L);
                    } else if (TextUtils.equals(lastError, Instance.ERROR_INCOMPATIBLE)) {
                        p(ul.U2(fg6.a0("VoipPeerIncompatible", null, 2131742857, nx2.m(0, user2.first_name, user2.last_name))));
                    } else if (TextUtils.equals(lastError, Instance.ERROR_PEER_OUTDATED)) {
                        if (this.U0) {
                            String a0 = fg6.a0("VoipPeerVideoOutdated", null, 2131742855, ijc.k(user2, true));
                            boolean[] zArr = new boolean[1];
                            z73 z73Var = new z73(0, null, this.b);
                            boolean[] zArr2 = new boolean[3];
                            z73Var.S = fg6.M0(2131743002, null);
                            z73Var.U = ul.U2(a0);
                            String M0 = fg6.M0(2131752563, null);
                            wrc wrcVar = new wrc(this, (byte) 1);
                            z73Var.o0 = M0;
                            z73Var.p0 = wrcVar;
                            String M02 = fg6.M0(2131742854, null);
                            b7a b7aVar = new b7a(this, zArr, (byte) 22);
                            z73Var.m0 = M02;
                            z73Var.n0 = b7aVar;
                            z73Var.show();
                            for (int i7 = 0; i7 < 3; i7++) {
                                if (zArr2[i7] && (textView = (TextView) z73Var.f(-(i7 + 1))) != null) {
                                    qwb.X(textView, svb.q7, z73Var.r1);
                                }
                            }
                            z73Var.setCanceledOnTouchOutside(true);
                            z73Var.setOnDismissListener(new vf(this, zArr, (byte) 17));
                        } else {
                            p(ul.U2(fg6.a0("VoipPeerOutdated", null, 2131742856, ijc.k(user2, true))));
                        }
                    } else if (TextUtils.equals(lastError, Instance.ERROR_PRIVACY)) {
                        p(ul.U2(fg6.a0(null, null, 2131752580, nx2.m(0, user2.first_name, user2.last_name))));
                        xj.i0(this.b, this.a, user2.id);
                    } else if (TextUtils.equals(lastError, Instance.ERROR_AUDIO_IO)) {
                        p("Error initializing audio hardware");
                    } else if (TextUtils.equals(lastError, Instance.ERROR_LOCALIZED)) {
                        this.u0.b();
                    } else if (TextUtils.equals(lastError, Instance.ERROR_CONNECTION_SERVICE)) {
                        p(fg6.M0(2131743004, null));
                    } else {
                        ul.f3(new xrc(this, (byte) 1), 1000L);
                    }
                } else if (i5 != 5) {
                    switch (i5) {
                        case 11:
                            boolean z14 = sharedInstance != null && sharedInstance.hasRate();
                            this.e0.c();
                            if (!z14 || this.G0) {
                                ul.f3(new xrc(this, (byte) 0), 200L);
                                break;
                            } else {
                                if (this.x0) {
                                    int[] iArr = new int[2];
                                    int i8 = ul.q.x;
                                    this.n.getLocationOnScreen(iArr);
                                    int measuredWidth = ((i8 - iArr[0]) - ((this.n.getMeasuredWidth() - ul.M(52.0f)) / 2)) - ul.M(52.0f);
                                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.V.getLayoutParams();
                                    marginLayoutParams.rightMargin = measuredWidth;
                                    marginLayoutParams.leftMargin = measuredWidth;
                                    this.V.setTranslationY(iArr[1]);
                                    this.V.setAlpha(1.0f);
                                    this.V.setLayoutParams(marginLayoutParams);
                                    this.j0.animate().alpha(0.0f).setDuration(80L).start();
                                    ul.f3(new bnc(this, sharedInstance, (byte) 15), 2L);
                                    b = 0;
                                } else {
                                    this.j0.setVisibility(8);
                                    FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.V.getLayoutParams();
                                    layoutParams.rightMargin = ul.M(18.0f);
                                    layoutParams.leftMargin = ul.M(18.0f);
                                    int M2 = ul.M(36.0f);
                                    layoutParams.bottomMargin = M2;
                                    WindowInsets windowInsets = this.r0;
                                    if (windowInsets != null) {
                                        layoutParams.bottomMargin = windowInsets.getSystemWindowInsetBottom() + M2;
                                    }
                                    layoutParams.gravity = 80;
                                    this.V.setLayoutParams(layoutParams);
                                    this.V.animate().alpha(1.0f).setDuration(250L).start();
                                    b = 0;
                                    this.V.a(new vrc(this, sharedInstance, b), false);
                                }
                                this.R.setVisibility(b);
                                mp0 mp0Var = this.R;
                                wrc wrcVar2 = new wrc(this, b);
                                s99[] s99VarArr = (s99[]) mp0Var.d;
                                mp0Var.e = wrcVar2;
                                ku kuVar = (ku) mp0Var.c;
                                kuVar.setVisibility(b);
                                ((FrameLayout) mp0Var.b).setVisibility(b);
                                AnimatorSet animatorSet = new AnimatorSet();
                                Property property = View.ALPHA;
                                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(kuVar, (Property<ku, Float>) property, 0.0f, 1.0f);
                                Property property2 = View.SCALE_X;
                                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(kuVar, (Property<ku, Float>) property2, 0.7f, 1.0f);
                                Property property3 = View.SCALE_Y;
                                ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(kuVar, (Property<ku, Float>) property3, 0.7f, 1.0f);
                                float f4 = 0.0f;
                                Property property4 = View.TRANSLATION_Y;
                                animatorSet.playTogether(ofFloat, ofFloat2, ofFloat3, ObjectAnimator.ofFloat(kuVar, (Property<ku, Float>) property4, ul.M(24.0f), 0.0f));
                                animatorSet.setInterpolator(n63.f);
                                animatorSet.setDuration(250L);
                                int i9 = 0;
                                while (i9 < s99VarArr.length) {
                                    AnimatorSet animatorSet2 = new AnimatorSet();
                                    s99VarArr[i9].setAlpha(f4);
                                    float[] fArr = new float[i6];
                                    // fill-array-data instruction
                                    fArr[0] = 0.0f;
                                    fArr[1] = 1.0f;
                                    ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(s99VarArr[i9], (Property<s99, Float>) property, fArr);
                                    float[] fArr2 = new float[i6];
                                    // fill-array-data instruction
                                    fArr2[0] = 0.3f;
                                    fArr2[1] = 1.0f;
                                    ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(s99VarArr[i9], (Property<s99, Float>) property2, fArr2);
                                    AnimatorSet animatorSet3 = animatorSet;
                                    float[] fArr3 = new float[i6];
                                    // fill-array-data instruction
                                    fArr3[0] = 0.3f;
                                    fArr3[1] = 1.0f;
                                    ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat(s99VarArr[i9], (Property<s99, Float>) property3, fArr3);
                                    s99 s99Var = s99VarArr[i9];
                                    Property property5 = property3;
                                    float[] fArr4 = new float[i6];
                                    fArr4[0] = ul.M(30.0f);
                                    fArr4[1] = 0.0f;
                                    ObjectAnimator ofFloat7 = ObjectAnimator.ofFloat(s99Var, (Property<s99, Float>) property4, fArr4);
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
                                    n63 n63Var2 = n63.f;
                                    duration.setInterpolator(n63Var2).setListener(new oi4(this.P)).start();
                                    this.O.animate().scaleX(1.0f).scaleY(1.0f).translationY(0.0f).setInterpolator(n63Var2).setDuration(250L).start();
                                    this.S.animate().alpha(0.0f).scaleY(0.7f).scaleX(0.7f).translationY(-ul.M(120.0f)).setListener(new oi4(this.P)).setDuration(250L).setInterpolator(n63Var2).start();
                                }
                                for (gf0 gf0Var : this.W) {
                                    gf0Var.animate().alpha(0.0f).scaleX(0.0f).scaleY(0.0f).setInterpolator(n63.f).setDuration(250L).start();
                                }
                                this.F.animate().alpha(0.0f).setDuration(70L).setListener(new csc(this, (byte) 5)).start();
                                ViewPropertyAnimator alpha = this.L.animate().alpha(0.0f);
                                n63 n63Var3 = n63.f;
                                er8.t(alpha, n63Var3, 250L);
                                this.L.setVisibility(8);
                                this.G.d(false, true);
                                this.G.c(false);
                                huc hucVar = this.G.d;
                                hucVar.n = true;
                                hucVar.invalidate();
                                ks5 ks5Var = this.E;
                                ks5Var.setShowWaves(false);
                                AnimatorSet animatorSet4 = ks5Var.c;
                                if (animatorSet4 != null) {
                                    animatorSet4.cancel();
                                }
                                AnimatorSet animatorSet5 = new AnimatorSet();
                                ks5Var.c = animatorSet5;
                                Property property6 = View.ALPHA;
                                float[] fArr5 = new float[i11];
                                fArr5[0] = ks5Var.getAlpha();
                                fArr5[1] = 1.0f;
                                ObjectAnimator ofFloat8 = ObjectAnimator.ofFloat(ks5Var, (Property<ks5, Float>) property6, fArr5);
                                Property property7 = View.TRANSLATION_Y;
                                float[] fArr6 = new float[i11];
                                fArr6[0] = ks5Var.getTranslationY();
                                fArr6[1] = -ul.M(24.0f);
                                ObjectAnimator ofFloat9 = ObjectAnimator.ofFloat(ks5Var, (Property<ks5, Float>) property7, fArr6);
                                Property property8 = View.SCALE_X;
                                float[] fArr7 = new float[3];
                                fArr7[0] = ks5Var.getScaleX();
                                fArr7[1] = 0.9f;
                                fArr7[i11] = 1.0f;
                                ObjectAnimator ofFloat10 = ObjectAnimator.ofFloat(ks5Var, (Property<ks5, Float>) property8, fArr7);
                                Property property9 = View.SCALE_Y;
                                float[] fArr8 = new float[3];
                                fArr8[0] = ks5Var.getScaleY();
                                fArr8[1] = 0.9f;
                                fArr8[i11] = 1.0f;
                                ObjectAnimator ofFloat11 = ObjectAnimator.ofFloat(ks5Var, (Property<ks5, Float>) property9, fArr8);
                                Animator[] animatorArr2 = new Animator[4];
                                animatorArr2[0] = ofFloat8;
                                animatorArr2[1] = ofFloat9;
                                animatorArr2[i11] = ofFloat10;
                                animatorArr2[3] = ofFloat11;
                                animatorSet5.playTogether(animatorArr2);
                                ks5Var.c.setInterpolator(n63Var3);
                                ks5Var.c.setDuration(300L);
                                ks5Var.c.setStartDelay(250L);
                                ks5Var.c.start();
                                u(true);
                                this.n.setVisibility(4);
                                this.a0.setAlpha(0.0f);
                                this.a0.setVisibility(8);
                                this.Z.setAlpha(0.0f);
                                this.Z.setVisibility(8);
                                gsc gscVar = this.o0;
                                if (gscVar != null) {
                                    gscVar.a(false, false);
                                }
                                this.M0.animate().alpha(0.0f).setDuration(250L).start();
                                break;
                            }
                            break;
                        case 12:
                            if (this.q0 != 12) {
                                this.G.b(fg6.M0(2131743003, null), true, z13);
                                break;
                            }
                            break;
                        case 13:
                            this.G.b(fg6.M0(2131742812, null), true, z13);
                            break;
                        case 14:
                            this.G.b(fg6.M0(2131742840, null), true, z13);
                            break;
                        case 15:
                            this.f0.setRetryMod(false);
                            if (sharedState != null) {
                                if (sharedState.isConference()) {
                                    this.G.b(fg6.M0(2131742892, null), false, z13);
                                    this.f0.setTranslationY(0.0f);
                                } else if (sharedState.isCallingVideo()) {
                                    this.G.b(fg6.M0(2131742891, null), false, z13);
                                    this.f0.setTranslationY(-ul.M(60.0f));
                                }
                                z = false;
                                z2 = false;
                                break;
                            }
                            this.G.b(fg6.M0(2131742894, null), false, z13);
                            this.f0.setTranslationY(0.0f);
                            z = false;
                            z2 = false;
                        case 16:
                            if (this.q0 != 16) {
                                this.G.b(fg6.M0(2131742839, null), true, z13);
                                break;
                            }
                            break;
                        case 17:
                            this.G.b(fg6.M0(2131743086, null), false, z13);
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
                        guc gucVar2 = this.d0;
                        if (z13) {
                            gucVar2.animate().alpha(f3).setDuration(250L).start();
                        } else {
                            gucVar2.animate().cancel();
                            this.d0.setAlpha(f3);
                        }
                        if (!this.d0.d.c.P && !this.I0) {
                            i = 0;
                            this.m0 = false;
                            if (!this.n0 || this.m0) {
                                this.w.setVisibility(4);
                            } else {
                                this.w.setVisibility(i);
                                guc gucVar3 = this.d0;
                                if (z13) {
                                    gucVar3.animate().alpha(0.0f).setDuration(250L).start();
                                } else {
                                    gucVar3.animate().cancel();
                                    this.d0.setAlpha(0.0f);
                                }
                            }
                            z3 = this.n0;
                            if (z3 || !this.m0) {
                                this.H0 = false;
                            }
                            z4 = (z3 || !this.H0 || ul.H1(this.b)) ? false : true;
                            o(z13, z15);
                            M = this.E.getTag() != null ? 0 : ul.M(135.0f) + ul.M(12.0f);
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
                                    this.f0.animate().setListener(new csc(this, (byte) 9)).alpha(0.0f);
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
                                ul.f3(this.S0, 3000L);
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
                                this.M0.setTranslationY((-ul.M(16.0f)) - (this.x0 ? ul.M(80.0f) : 0));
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
                                this.M0.animate().translationY((-ul.M(16.0f)) - (this.x0 ? ul.M(80.0f) : 0)).setDuration(150L).setInterpolator(n63.f).start();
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
                                M += ul.M(24.0f);
                                layout = this.U.getLayout();
                                if (layout != null && (lineCount = layout.getLineCount()) > 2) {
                                    M = iq1.j(lineCount, 2, ul.M(20.0f), M);
                                }
                            }
                            if (this.p0 == 11 && !this.n0 && !this.m0) {
                                M -= ul.M(24.0f);
                            }
                            if (!this.n0 || this.m0) {
                                M -= ul.M(60.0f);
                            }
                            if (z13) {
                                this.Y.setTranslationY(M);
                            } else {
                                if (this.C0 && (this.n0 || this.m0)) {
                                    ViewPropertyAnimator duration2 = this.Y.animate().setStartDelay(0L).alpha(0.0f).setDuration(150L);
                                    n63Var = n63.f;
                                    duration2.setInterpolator(n63Var).start();
                                    j = 250;
                                } else {
                                    j = 250;
                                    ViewPropertyAnimator duration3 = this.Y.animate().setStartDelay(250L).alpha(1.0f).setDuration(150L);
                                    n63Var = n63.f;
                                    duration3.setInterpolator(n63Var).start();
                                }
                                if (M != this.v0) {
                                    ViewPropertyAnimator animate = this.Y.animate();
                                    if (this.p0 != 11) {
                                        j = 0;
                                    }
                                    animate.setStartDelay(j).translationY(M).setDuration(200L).setInterpolator(n63Var).start();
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
                                fuc fucVar = (!this.n0 || sharedInstance.isScreencast()) ? null : this.e0.d;
                                if (!this.l1 || (gucVar = this.k1) == null) {
                                    if (z4) {
                                        videoSink = this.c0;
                                        sharedInstance.setSinks(fucVar, videoSink);
                                        if (z13) {
                                            zsc zscVar = this.M0;
                                            zscVar.f = false;
                                            if (!zscVar.e && zscVar.getParent() != null) {
                                                TransitionManager.beginDelayedTransition(zscVar, zscVar.d);
                                            }
                                        }
                                        isMicMute = sharedInstance.isMicMute();
                                        zsc zscVar2 = this.M0;
                                        if (isMicMute) {
                                            zscVar2.c("self-muted");
                                        } else {
                                            zscVar2.a(R.drawable.calls_mute_mini, fg6.M0(2131742880, null), "self-muted");
                                        }
                                        if ((!this.n0 || this.m0) && (((i3 = this.p0) == 3 || i3 == 5) && sharedInstance.getCallDuration() > 500)) {
                                            remoteAudioState = sharedInstance.getRemoteAudioState();
                                            zsc zscVar3 = this.M0;
                                            if (remoteAudioState != 0) {
                                                user = user2;
                                                i4 = 1;
                                                zscVar3.a(R.drawable.calls_mute_mini, fg6.a0("VoipUserMicrophoneIsOff", null, 2131742821, zscVar3.b(ijc.k(user, true))), "muted");
                                            } else {
                                                user = user2;
                                                i4 = 1;
                                                zscVar3.c("muted");
                                            }
                                            remoteVideoState = sharedInstance.getRemoteVideoState();
                                            zsc zscVar4 = this.M0;
                                            if (remoteVideoState != 0) {
                                                Object[] objArr = new Object[i4];
                                                objArr[0] = zscVar4.b(ijc.k(user, i4));
                                                zscVar4.a(R.drawable.calls_camera_mini, fg6.a0("VoipUserCameraIsOff", null, 2131742822, objArr), MediaStreamTrack.VIDEO_TRACK_KIND);
                                            } else {
                                                zscVar4.c(MediaStreamTrack.VIDEO_TRACK_KIND);
                                            }
                                        } else {
                                            int remoteAudioState2 = sharedInstance.getRemoteAudioState();
                                            zsc zscVar5 = this.M0;
                                            if (remoteAudioState2 == 0) {
                                                zscVar5.a(R.drawable.calls_mute_mini, fg6.a0("VoipUserMicrophoneIsOff", null, 2131742821, zscVar5.b(ijc.k(user2, true))), "muted");
                                            } else {
                                                zscVar5.c("muted");
                                            }
                                            this.M0.c(MediaStreamTrack.VIDEO_TRACK_KIND);
                                        }
                                        if (this.M0.getChildCount() == 0 && this.m0 && (phoneCall = sharedInstance.privateCall) != null && !phoneCall.video) {
                                            sharedUIParams = sharedInstance.sharedUIParams;
                                            if (!sharedUIParams.tapToVideoTooltipWasShowed) {
                                                sharedUIParams.tapToVideoTooltipWasShowed = true;
                                                this.N0.setTranslationY(-((this.s.getMeasuredHeight() - this.j0.getY()) + ul.M(6.0f)));
                                                this.N0.p(0.0f, this.f.getX() + this.j0.getX() + ul.M(14.0f));
                                                this.N0.w();
                                                z9 = true;
                                                if (z13) {
                                                    zsc zscVar6 = this.M0;
                                                    if (zscVar6.f) {
                                                        zscVar6.e = z9;
                                                        ul.f3(new unc(zscVar6, (byte) 8), 700L);
                                                    }
                                                    zscVar6.f = false;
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
                                        gucVar = this.d0;
                                    }
                                }
                                videoSink = gucVar.d;
                                sharedInstance.setSinks(fucVar, videoSink);
                                if (z13) {
                                }
                                isMicMute = sharedInstance.isMicMute();
                                zsc zscVar22 = this.M0;
                                if (isMicMute) {
                                }
                                if (this.n0) {
                                }
                                remoteAudioState = sharedInstance.getRemoteAudioState();
                                zsc zscVar32 = this.M0;
                                if (remoteAudioState != 0) {
                                }
                                remoteVideoState = sharedInstance.getRemoteVideoState();
                                zsc zscVar42 = this.M0;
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
                            urcVar = this.a0;
                            if (urcVar.getParent() == null && z13) {
                                urcVar.U = childsHight;
                            } else {
                                urcVar.U = childsHight;
                            }
                            urcVar2 = this.Z;
                            if (urcVar2.getParent() == null && z13) {
                                urcVar2.U = childsHight;
                            } else {
                                urcVar2.U = childsHight;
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
                            urc urcVar3 = this.a0;
                            if (z4) {
                                if (urcVar3.getTag() != null) {
                                    this.a0.setIsActive(false);
                                    this.a0.animate().alpha(0.0f).scaleX(0.5f).scaleY(0.5f).setListener(new csc(this, (byte) 6)).setDuration(150L).setInterpolator(n63.f).start();
                                    this.a0.setTag(null);
                                }
                            } else if (urcVar3.getTag() == null) {
                                this.a0.setIsActive(z6);
                                if (this.a0.getVisibility() != 0) {
                                    this.a0.setVisibility(0);
                                    this.a0.setAlpha(0.0f);
                                    this.a0.setScaleX(0.5f);
                                    this.a0.setScaleY(0.5f);
                                }
                                this.a0.animate().setListener(null).cancel();
                                urc urcVar4 = this.a0;
                                urcVar4.d0 = true;
                                urcVar4.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).setInterpolator(n63.f).setStartDelay(150L).withEndAction(new xrc(this, (byte) 3)).start();
                                this.a0.setTag(1);
                            }
                            this.Z.a();
                            this.a0.a();
                            w();
                            if (this.p0 == 3) {
                                suc sucVar = this.x;
                                if (sucVar.L && !sucVar.E) {
                                    sucVar.E = true;
                                    int M3 = ul.M(12.0f);
                                    sucVar.G = M3;
                                    ValueAnimator ofInt = ValueAnimator.ofInt(0, M3);
                                    sucVar.c = ofInt;
                                    ofInt.addUpdateListener(new ruc(sucVar, (byte) 0));
                                    sucVar.c.setInterpolator(n63.g);
                                    sucVar.c.setDuration(200L);
                                    sucVar.c.start();
                                }
                                this.E.a();
                                int i14 = this.w.W;
                                if (i14 != 2 && i14 != 3) {
                                    int[] iArr2 = new int[2];
                                    this.E.getLocationOnScreen(iArr2);
                                    z7 = true;
                                    this.w.b(ul.M(106.0f) + iArr2[0], ul.M(106.0f) + iArr2[1], this.q0 != -1);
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
                                    xrc xrcVar = this.T0;
                                    ul.r(xrcVar);
                                    if (this.p0 == 3) {
                                        ul.f3(xrcVar, 10000L);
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
                            xrc xrcVar2 = this.T0;
                            ul.r(xrcVar2);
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
                        ul.f3(this.S0, 3000L);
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
                        M += ul.M(24.0f);
                        layout = this.U.getLayout();
                        if (layout != null) {
                            M = iq1.j(lineCount, 2, ul.M(20.0f), M);
                        }
                    }
                    if (this.p0 == 11) {
                        M -= ul.M(24.0f);
                    }
                    if (!this.n0) {
                    }
                    M -= ul.M(60.0f);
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
                    urcVar = this.a0;
                    if (urcVar.getParent() == null) {
                    }
                    urcVar.U = childsHight;
                    urcVar2 = this.Z;
                    if (urcVar2.getParent() == null) {
                    }
                    urcVar2.U = childsHight;
                    this.Z.setUiVisible(this.x0);
                    this.a0.setUiVisible(this.x0);
                    if (this.n0) {
                    }
                    urc urcVar32 = this.a0;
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
                    xrc xrcVar22 = this.T0;
                    ul.r(xrcVar22);
                    if (this.p0 == 3) {
                    }
                }
            }
            v(z13);
            if (this.p0 == 5) {
                z = this.s0;
                if (!z && this.q0 != 5) {
                    this.G.b(fg6.M0(2131743013, null), true, z13);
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

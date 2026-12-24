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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class hyc implements VoIPService.StateListener, tw7 {
    public static hyc m1;
    public AnimatorSet A0;
    public boolean B0;
    public boolean C0;
    public boolean D0;
    public xu5 E;
    public boolean E0;
    public TextView F;
    public float F0;
    public zzc G;
    public boolean G0;
    public gyc H;
    public boolean H0;
    public ImageView I;
    public boolean I0;
    public ImageView J;
    public boolean J0;
    public int K;
    public long K0;
    public j51 L;
    public int M;
    public uyc M0;
    public toc N;
    public t0d N0;
    public d1c O;
    public t0d O0;
    public FrameLayout P;
    public ValueAnimator P0;
    public w8 Q;
    public qp0 R;
    public boolean R0;
    public h7 S;
    public TextView T;
    public jy0 U;
    public boolean U0;
    public q64 V;
    public float V0;
    public float W0;
    public float X0;
    public dyc Y;
    public float Y0;
    public oxc Z;
    public float Z0;
    public final int a;
    public oxc a0;
    public boolean a1;
    public Activity b;
    public boolean b0;
    public float b1;
    public final TLRPC.User c;
    public qzb c0;
    public float c1;
    public final TLRPC.User d;
    public c0d d0;
    public int d1;
    public a1d e;
    public c0d e0;
    public int e1;
    public a1d f;
    public o4 f0;
    public boolean g0;
    public boolean g1;
    public a1d h;
    public View h0;
    public boolean h1;
    public View i0;
    public ValueAnimator i1;
    public exc j0;
    public boolean j1;
    public c0d k1;
    public boolean l1;
    public boolean m0;
    public eyc n;
    public boolean n0;
    public byc o0;
    public int p0;
    public int q0;
    public WindowInsets r0;
    public cyc s;
    public boolean s0;
    public float t0;
    public ayc u0;
    public int v0;
    public s0d w;
    public AccessibilityManager w0;
    public p0d x;
    public u0d y;
    public boolean z0;
    public final dxc r = new dxc();
    public final mf0[] W = new mf0[4];
    public final Drawable[] X = new Drawable[4];
    public final Paint k0 = new Paint();
    public final Paint l0 = new Paint();
    public boolean x0 = true;
    public float y0 = 1.0f;
    public final qo L0 = new qo((int[]) null);
    public final wlb Q0 = new wlb(this, 21);
    public final rxc S0 = new rxc(this, 12);
    public final rxc T0 = new rxc(this, 13);
    public float f1 = 1.0f;

    public hyc(int i) {
        this.a = i;
        this.c = pk7.u1(i).Z1(Long.valueOf(znc.h(i).e()));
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
        xw7.e().b(this, xw7.W4);
        xw7.f(i).b(this, xw7.U4);
        xw7.e().b(this, xw7.q4);
        xw7.e().b(this, xw7.F2);
        xw7.e().b(this, xw7.O5);
    }

    public static void h(int[] iArr, int i) {
        hyc hycVar = m1;
        if (hycVar != null) {
            if (i == 101) {
                if (VoIPService.getSharedState() == null) {
                    hycVar.u0.b();
                    return;
                }
                if (iArr.length > 0 && iArr[0] == 0) {
                    hycVar.i(new g4b((byte) 11));
                } else if (!hycVar.b.shouldShowRequestPermissionRationale("android.permission.RECORD_AUDIO")) {
                    if (VoIPService.getSharedState() != null) {
                        VoIPService.getSharedState().declineIncomingCall();
                    }
                    syc.h(hycVar.b, new rxc(hycVar, (byte) 4), i);
                    return;
                }
            }
            if (i == 102) {
                if (VoIPService.getSharedState() == null) {
                    hycVar.u0.b();
                } else {
                    if (iArr.length <= 0 || iArr[0] != 0) {
                        return;
                    }
                    hycVar.t();
                }
            }
        }
    }

    public static void n(Activity activity, int i) {
        int size;
        hyc hycVar = m1;
        if (hycVar != null && hycVar.u0.getParent() == null) {
            hyc hycVar2 = m1;
            if (hycVar2 != null) {
                hycVar2.d0.d.e();
                m1.e0.d.e();
                m1.c0.e();
                ayc aycVar = m1.u0;
                if (aycVar != null) {
                    aycVar.d();
                }
                m1.b();
            }
            m1 = null;
        }
        if (m1 != null || activity.isFinishing()) {
            return;
        }
        boolean z = yyc.d() != null;
        if (VoIPService.getSharedState() == null || VoIPService.getSharedState().getUser() == null) {
            return;
        }
        hyc hycVar3 = new hyc(i);
        hycVar3.b = activity;
        m1 = hycVar3;
        ayc aycVar2 = new ayc(activity, !z, hycVar3);
        m1.J0 = ((KeyguardManager) activity.getSystemService("keyguard")).inKeyguardRestrictedInputMode();
        ((PowerManager) activity.getSystemService("power")).isInteractive();
        m1.getClass();
        aycVar2.setLockOnScreen(m1.J0);
        hycVar3.u0 = aycVar2;
        qxc qxcVar = new qxc(hycVar3, (byte) 3);
        WeakHashMap weakHashMap = cvc.a;
        uuc.i(aycVar2, qxcVar);
        ((WindowManager) activity.getSystemService("window")).addView(aycVar2, m0d.a());
        hycVar3.t0 = ViewConfiguration.get(activity).getScaledTouchSlop();
        hycVar3.w0 = (AccessibilityManager) activity.getSystemService(AccessibilityManager.class);
        cyc cycVar = new cyc(hycVar3, activity);
        cycVar.setClipToPadding(false);
        cycVar.setClipChildren(false);
        cycVar.setBackgroundColor(-16777216);
        hycVar3.x();
        hycVar3.s = cycVar;
        VoIPServiceState sharedState = VoIPService.getSharedState();
        boolean z2 = sharedState != null && sharedState.isConference();
        dxc dxcVar = hycVar3.r;
        hycVar3.w = new s0d(activity, z2, dxcVar);
        c0d c0dVar = new c0d(activity, false, true, false, false);
        hycVar3.d0 = c0dVar;
        RendererCommon.ScalingType scalingType = RendererCommon.ScalingType.SCALE_ASPECT_FIT;
        c0dVar.d.setScalingType(scalingType);
        hycVar3.d0.d.setEnableHardwareScaler(true);
        hycVar3.d0.d.setRotateTextureWithScreen(true);
        hycVar3.d0.b0 = (byte) 1;
        cycVar.addView(hycVar3.w, o6f.c(-1.0f, -1));
        TLRPC.User user = hycVar3.d;
        p0d p0dVar = new p0d(activity, user, dxcVar);
        hycVar3.x = p0dVar;
        cycVar.addView(p0dVar, o6f.c(-1.0f, -1));
        u0d u0dVar = new u0d(activity);
        byte b = 2;
        if (nf6.e(512)) {
            int i2 = p0c.a;
            Calendar calendar = Calendar.getInstance();
            calendar.setTimeInMillis(System.currentTimeMillis());
            int i3 = calendar.get(2);
            int i4 = calendar.get(5);
            calendar.get(12);
            calendar.get(11);
            if ((i3 == 11 && i4 >= 24 && i4 <= 31) || (i3 == 0 && i4 == 1)) {
                u0dVar.a = new nza(0);
            }
        }
        hycVar3.y = u0dVar;
        cycVar.addView(u0dVar, o6f.c(220.0f, -1));
        cycVar.addView(hycVar3.d0);
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        new hf0(orientation, new int[]{-14994098, -14328963}).f(mnd.S0(1), new t2c(hycVar3, (byte) 1), 0L);
        oxc oxcVar = new oxc(activity);
        hycVar3.Z = oxcVar;
        oxcVar.setDelegate(new qxc(hycVar3, b));
        hycVar3.Z.d(1.0f, 1.0f);
        hycVar3.b0 = true;
        c0d c0dVar2 = new c0d(activity, true, false);
        hycVar3.e0 = c0dVar2;
        c0dVar2.d.setIsCamera(true);
        hycVar3.e0.d.setUseCameraRotation(true);
        hycVar3.Z.setOnTapListener(new sxc(hycVar3, (byte) 1));
        hycVar3.e0.d.setMirror(true);
        hycVar3.Z.addView(hycVar3.e0);
        oxc oxcVar2 = new oxc(activity);
        hycVar3.a0 = oxcVar2;
        oxcVar2.T = true;
        oxcVar2.c(true, false);
        qzb qzbVar = new qzb(activity);
        hycVar3.c0 = qzbVar;
        qzbVar.setEnableHardwareScaler(true);
        hycVar3.c0.setIsCamera(false);
        hycVar3.c0.setFpsReduction(30.0f);
        hycVar3.c0.setScalingType(scalingType);
        hycVar3.a0.addView(hycVar3.c0, o6f.e(-1, -2, 17));
        hycVar3.a0.setOnTapListener(new sxc(hycVar3, b));
        hycVar3.a0.setVisibility(8);
        cycVar.addView(hycVar3.Z, o6f.c(-2.0f, -2));
        cycVar.addView(hycVar3.a0);
        View view = new View(activity);
        hycVar3.h0 = view;
        view.setBackground(new GradientDrawable(orientation, new int[]{0, fp2.p(-16777216, xw7.K1)}));
        cycVar.addView(hycVar3.h0, o6f.e(-1, xw7.p2, 80));
        View view2 = new View(activity);
        hycVar3.i0 = view2;
        view2.setBackground(new GradientDrawable(orientation, new int[]{fp2.p(-16777216, xw7.m1), 0}));
        cycVar.addView(hycVar3.i0, o6f.e(-1, xw7.p2, 48));
        d1c d1cVar = new d1c((byte) 21, activity, hycVar3);
        hycVar3.O = d1cVar;
        d1cVar.setOrientation(0);
        hycVar3.O.setPadding(0, 0, 0, bm.M(30.0f));
        hycVar3.O.setClipToPadding(false);
        hycVar3.O.setContentDescription(wi6.M0(2131742775, null));
        hycVar3.O.setOnClickListener(new sxc(hycVar3, (byte) 3));
        hycVar3.Q = new w8(activity, dxcVar);
        FrameLayout frameLayout = new FrameLayout(activity);
        hycVar3.P = frameLayout;
        frameLayout.addView(hycVar3.Q, o6f.d(-2, -2.0f, 3, 0.0f, 16.0f, 0.0f, 0.0f));
        hycVar3.P.setVisibility(8);
        hycVar3.P.setOnClickListener(new sxc(hycVar3, (byte) 4));
        h7 h7Var = new h7(activity, dxcVar);
        hycVar3.S = h7Var;
        h7Var.setOrientation(1);
        TextView textView = new TextView(activity);
        hycVar3.T = textView;
        textView.setText(wi6.M0(2131742964, null));
        hycVar3.T.setTextSize(1, 15.0f);
        hycVar3.T.setTypeface(bm.o());
        hycVar3.T.setTextColor(-1);
        hycVar3.T.setGravity(17);
        jy0 jy0Var = new jy0((byte) 9, activity, hycVar3);
        hycVar3.U = jy0Var;
        jy0Var.setTextSize(1, 15.0f);
        hycVar3.U.setTextColor(-1);
        hycVar3.U.setGravity(17);
        hycVar3.U.setText(wi6.a0("CallEmojiKeyTooltip", null, 2131752602, TextUtils.ellipsize(moc.k(user, true), hycVar3.U.getPaint(), bm.M(300.0f), TextUtils.TruncateAt.END)));
        hycVar3.S.setVisibility(8);
        hycVar3.S.addView(hycVar3.T);
        hycVar3.S.addView(hycVar3.U, o6f.k(0.0f, 8.0f, 0.0f, 0.0f, -2, -2));
        hycVar3.S.setPadding(bm.M(18.0f), bm.M(80.0f), bm.M(18.0f), bm.M(18.0f));
        int i5 = 0;
        while (i5 < 4) {
            mf0 mf0Var = new mf0(activity);
            mf0[] mf0VarArr = hycVar3.W;
            mf0VarArr[i5] = mf0Var;
            mf0VarArr[i5].getImageReceiver().S0 = true;
            hycVar3.O.addView(mf0VarArr[i5], o6f.k(i5 == 0 ? 0.0f : 6.0f, 0.0f, 0.0f, 0.0f, 25, 25));
            i5++;
        }
        dyc dycVar = new dyc(hycVar3, activity);
        hycVar3.Y = dycVar;
        dycVar.setOrientation(1);
        hycVar3.Y.setFocusable(true);
        hycVar3.Y.setFocusableInTouchMode(true);
        hycVar3.E = new xu5(activity);
        ad0 ad0Var = new ad0((k0c) null);
        ad0Var.q(user);
        xu5 xu5Var = hycVar3.E;
        int i6 = hycVar3.a;
        xu5Var.b.n(gu5.m(i6, 0, user), null, ad0Var, user);
        hycVar3.E.setRoundRadius(bm.M(135.0f) / 2);
        TextView textView2 = new TextView(activity);
        hycVar3.F = textView2;
        textView2.setTextSize(1, 28.0f);
        hycVar3.F.setText(sy3.m(yx2.m(0, user.first_name, user.last_name), hycVar3.F.getPaint().getFontMetricsInt(), false, null, 0));
        hycVar3.F.setMaxLines(2);
        hycVar3.F.setEllipsize(TextUtils.TruncateAt.END);
        hycVar3.F.setTextColor(-1);
        hycVar3.F.setGravity(1);
        hycVar3.F.setImportantForAccessibility(2);
        hycVar3.Y.addView(hycVar3.F, o6f.t(-2, -2, 1, 8, 0, 8, 6));
        zzc zzcVar = new zzc(activity);
        zzcVar.a = new TextView[2];
        int i7 = 0;
        for (int i8 = 2; i7 < i8; i8 = 2) {
            zzcVar.a[i7] = new TextView(activity);
            zzcVar.a[i7].setTextSize(1, 15.0f);
            zzcVar.a[i7].setTextColor(-1);
            zzcVar.a[i7].setGravity(1);
            zzcVar.addView(zzcVar.a[i7]);
            i7++;
        }
        FrameLayout frameLayout2 = new FrameLayout(activity);
        zzcVar.c = frameLayout2;
        qy8 qy8Var = new qy8(zzcVar, activity, dxcVar);
        qy8Var.setTextSize(1, 15.0f);
        qy8Var.setTextColor(-1);
        qy8Var.setGravity(1);
        qy8Var.setPadding(bm.M(12.0f), bm.M(2.0f), bm.M(12.0f), bm.M(2.0f));
        qy8Var.setText(wi6.M0(2131742690, null));
        frameLayout2.addView(qy8Var, o6f.d(-2, -2.0f, 1, 0.0f, 0.0f, 0.0f, 0.0f));
        frameLayout2.setVisibility(8);
        zzcVar.addView(frameLayout2, o6f.d(-1, -2.0f, 0, 0.0f, 44.0f, 0.0f, 0.0f));
        TextView textView3 = new TextView(activity);
        zzcVar.b = textView3;
        textView3.setTextSize(1, 15.0f);
        textView3.setTextColor(-1);
        textView3.setGravity(1);
        zzcVar.addView(textView3, o6f.d(-1, -2.0f, 0, 0.0f, 22.0f, 0.0f, 0.0f));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(wi6.M0(2131742726, null));
        SpannableString spannableString = new SpannableString(".");
        spannableString.setSpan(new lxc(new View[]{textView3}), 0, 1, 33);
        spannableStringBuilder.append((CharSequence) spannableString);
        textView3.setText(spannableStringBuilder);
        textView3.setVisibility(8);
        d0d d0dVar = new d0d(activity);
        zzcVar.d = d0dVar;
        zzcVar.addView(d0dVar, o6f.c(-2.0f, -1));
        hycVar3.G = zzcVar;
        WeakHashMap weakHashMap2 = cvc.a;
        zzcVar.setImportantForAccessibility(4);
        hycVar3.Y.addView(hycVar3.G, o6f.t(-2, -2, 1, 0, 0, 0, 6));
        if (sharedState != null && sharedState.getUser() != null && sharedState.isConference() && sharedState.getGroupCall() != null) {
            gyc gycVar = new gyc(activity);
            hycVar3.H = gycVar;
            long j = sharedState.getUser().id;
            ArrayList<TLRPC.GroupCallParticipant> groupParticipants = sharedState.getGroupParticipants();
            int i9 = sharedState.getGroupCall().participants_count;
            if (groupParticipants != null) {
                size = groupParticipants.size();
            } else if (i9 <= 0) {
                gycVar.setVisibility(8);
                hycVar3.Y.addView(hycVar3.H, o6f.k(0.0f, 22.0f, 0.0f, 0.0f, -1, 30));
            } else {
                size = 0;
            }
            int max = Math.max(i9, size);
            int min = Math.min(3, groupParticipants == null ? 0 : groupParticipants.size());
            rd0 rd0Var = gycVar.b;
            rd0Var.i(min);
            int i10 = 0;
            while (i10 < min) {
                rd0Var.j(i10, i6, pk7.u1(i6).d2(qi3.n(groupParticipants.get(i10).peer)));
                i10++;
                j = j;
            }
            long j2 = j;
            rd0Var.a(false, true);
            if (max == 1 && (groupParticipants == null || groupParticipants.size() == 0 || (groupParticipants.size() == 1 && qi3.n(groupParticipants.get(0).peer) == j2))) {
                gycVar.setVisibility(8);
            } else {
                gycVar.c = new dxb(wi6.H(',', "Participants", max), 14.0f, bm.o());
                gycVar.setVisibility(0);
                gycVar.invalidate();
            }
            hycVar3.Y.addView(hycVar3.H, o6f.k(0.0f, 22.0f, 0.0f, 0.0f, -1, 30));
        }
        hycVar3.Y.setClipChildren(false);
        hycVar3.Y.setClipToPadding(false);
        hycVar3.Y.setPadding(0, 0, 0, bm.M(15.0f));
        hycVar3.V = new q64(activity);
        hycVar3.R = new qp0(activity, dxcVar);
        hycVar3.V.setAlpha(0.0f);
        hycVar3.R.setVisibility(8);
        cycVar.addView(hycVar3.E, o6f.d(xw7.h3, 204.0f, 1, 0.0f, 93.0f, 0.0f, 0.0f));
        cycVar.addView(hycVar3.Y, o6f.d(-1, -2.0f, 0, 0.0f, 135.0f, 0.0f, 0.0f));
        cycVar.addView(hycVar3.P, o6f.d(-2, -2.0f, 1, 0.0f, 0.0f, 0.0f, 0.0f));
        cycVar.addView(hycVar3.S, o6f.d(xw7.a5, -2.0f, 49, 0.0f, 118.0f, 0.0f, 0.0f));
        cycVar.addView(hycVar3.O, o6f.d(-2, -2.0f, 1, 0.0f, 0.0f, 0.0f, 0.0f));
        cycVar.addView(hycVar3.V, o6f.d(-1, 52.0f, 5, 0.0f, 0.0f, 0.0f, 0.0f));
        cycVar.addView(hycVar3.R, o6f.d(-1, -2.0f, 3, 0.0f, 380.0f, 0.0f, 0.0f));
        hycVar3.j0 = new exc(activity);
        hycVar3.e = new a1d(activity, dxcVar);
        hycVar3.f = new a1d(activity, dxcVar);
        hycVar3.h = new a1d(activity, dxcVar);
        hycVar3.n = new eyc(activity, 52.0f);
        hycVar3.e.setTranslationY(bm.M(100.0f));
        hycVar3.e.setScaleX(0.0f);
        hycVar3.e.setScaleY(0.0f);
        hycVar3.e.animate().setStartDelay(150L).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(250L).start();
        hycVar3.f.setTranslationY(bm.M(100.0f));
        hycVar3.f.setScaleX(0.0f);
        hycVar3.f.setScaleY(0.0f);
        hycVar3.f.animate().setStartDelay(166L).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(250L).start();
        hycVar3.h.setTranslationY(bm.M(100.0f));
        hycVar3.h.setScaleX(0.0f);
        hycVar3.h.setScaleY(0.0f);
        hycVar3.h.animate().setStartDelay(182L).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(250L).start();
        hycVar3.n.setTranslationY(bm.M(100.0f));
        hycVar3.n.setScaleX(0.0f);
        hycVar3.n.setScaleY(0.0f);
        hycVar3.n.animate().setStartDelay(198L).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(250L).start();
        hycVar3.j0.addView(hycVar3.e);
        hycVar3.j0.addView(hycVar3.f);
        hycVar3.j0.addView(hycVar3.h);
        hycVar3.j0.addView(hycVar3.n);
        o4 o4Var = new o4(activity);
        hycVar3.f0 = o4Var;
        o4Var.setListener(new fyc(hycVar3));
        hycVar3.f0.setScaleX(1.15f);
        hycVar3.f0.setScaleY(1.15f);
        cycVar.addView(hycVar3.j0, o6f.e(-1, -2, 80));
        float f = bm.S1() ? 100 : 27;
        cycVar.addView(hycVar3.f0, o6f.d(-1, 186.0f, 80, f, 0.0f, f, 0.0f));
        ImageView imageView = new ImageView(activity);
        hycVar3.J = imageView;
        imageView.setBackground(p0c.d0(fp2.p(-1, 76), 1, -1));
        hycVar3.J.setImageResource(R.drawable.msg_addcontact);
        hycVar3.J.setPadding(bm.M(16.0f), bm.M(16.0f), bm.M(16.0f), bm.M(16.0f));
        cycVar.addView(hycVar3.J, o6f.e(56, 56, 53));
        cdf.a(hycVar3.J);
        ImageView imageView2 = new ImageView(activity);
        hycVar3.I = imageView2;
        imageView2.setBackground(p0c.d0(fp2.p(-1, 76), 1, -1));
        hycVar3.I.setImageResource(R.drawable.msg_call_minimize_shadow);
        hycVar3.I.setPadding(bm.M(16.0f), bm.M(16.0f), bm.M(16.0f), bm.M(16.0f));
        hycVar3.I.setContentDescription(wi6.M0(2131753742, null));
        cycVar.addView(hycVar3.I, o6f.e(56, 56, 51));
        cdf.a(hycVar3.I);
        j51 j51Var = new j51((Context) activity, (byte) 5);
        hycVar3.L = j51Var;
        j51Var.setContentDescription(wi6.M0(2131742712, null));
        hycVar3.L.setBackground(p0c.d0(fp2.p(-1, 76), 1, -1));
        hycVar3.L.setPadding(bm.M(12.0f), bm.M(12.0f), bm.M(12.0f), bm.M(12.0f));
        cycVar.addView(hycVar3.L, o6f.d(56, 56.0f, 53, 0.0f, 56.0f, 0.0f, 0.0f));
        hycVar3.L.setAlpha(0.0f);
        hycVar3.L.setOnClickListener(new sxc(hycVar3, (byte) 5));
        byte b2 = 6;
        hycVar3.I.setOnClickListener(new sxc(hycVar3, b2));
        hycVar3.J.setOnClickListener(new sub(hycVar3, activity, (byte) 16));
        if (hycVar3.u0.b) {
            hycVar3.I.setVisibility(8);
            hycVar3.J.setVisibility(8);
        }
        uyc uycVar = new uyc(activity);
        uycVar.a = new HashMap();
        uycVar.b = new ArrayList();
        uycVar.c = new ArrayList();
        TextPaint textPaint = new TextPaint();
        uycVar.r = textPaint;
        uycVar.setOrientation(1);
        uycVar.n = dxcVar;
        TransitionSet transitionSet = new TransitionSet();
        uycVar.d = transitionSet;
        byte b3 = 5;
        transitionSet.addTransition(new Fade(2).setDuration(150L)).addTransition(new ChangeBounds().setDuration(200L)).addTransition(new j7(b3).setDuration(200L));
        transitionSet.setOrdering(0);
        textPaint.setTextSize(bm.M(14.0f));
        hycVar3.M0 = uycVar;
        uycVar.setGravity(80);
        hycVar3.M0.setOnViewsUpdated(new rxc(hycVar3, b3));
        cycVar.addView(hycVar3.M0, o6f.d(-1, 200.0f, 80, 16.0f, 0.0f, 16.0f, 0.0f));
        t0d t0dVar = new t0d(activity, 3, dxcVar, true);
        t0dVar.q(true);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        t0dVar.L = alignment;
        t0dVar.d = -1L;
        t0dVar.r0 = new rxc(hycVar3, b2);
        t0dVar.U = true;
        t0dVar.h = bm.M(320.0f);
        t0dVar.e = true;
        t0dVar.n(10.0f, 6.0f, 10.0f, 6.0f);
        t0dVar.r(8.0f);
        hycVar3.N0 = t0dVar;
        t0dVar.u(wi6.M0(2131743731, null));
        cycVar.addView(hycVar3.N0, o6f.d(-2, -2.0f, 80, 19.0f, 0.0f, 19.0f, 0.0f));
        t0d t0dVar2 = new t0d(activity, 1, dxcVar, false);
        t0dVar2.q(true);
        t0dVar2.L = alignment;
        t0dVar2.d = 4000L;
        t0dVar2.U = true;
        t0dVar2.h = bm.M(320.0f);
        t0dVar2.e = true;
        t0dVar2.n(10.0f, 6.0f, 10.0f, 6.0f);
        t0dVar2.r(8.0f);
        hycVar3.O0 = t0dVar2;
        t0dVar2.u(wi6.M0(2131742775, null));
        cycVar.addView(hycVar3.O0, o6f.d(-2, -2.0f, 1, 0.0f, 0.0f, 0.0f, 0.0f));
        hycVar3.y();
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            if (!hycVar3.U0) {
                TL_phone.PhoneCall phoneCall = sharedInstance.privateCall;
                hycVar3.U0 = phoneCall != null && phoneCall.video;
            }
            hycVar3.f();
        }
        aycVar2.addView(cycVar);
        if (z) {
            hycVar3.F0 = 0.0f;
            hycVar3.I0 = true;
            VoIPService sharedInstance2 = VoIPService.getSharedInstance();
            if (sharedInstance2 != null && sharedInstance2.getVideoState(false) == 2) {
                hycVar3.d0.setStub(yyc.d().s);
                hycVar3.e0.setStub(yyc.d().r);
            }
            hycVar3.u0.setAlpha(0.0f);
            hycVar3.y();
            hycVar3.E0 = true;
            yyc.T = true;
            if (yyc.V != null) {
                yyc.U.getClass();
                throw null;
            }
            hycVar3.L0.d();
            bm.h3(new rxc(hycVar3, (byte) 11), 32L);
        } else {
            hycVar3.F0 = 1.0f;
            hycVar3.x();
        }
        zyc.b();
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
        float f7 = yyc.d().d.x + yyc.d().F;
        float f8 = yyc.d().d.y + yyc.d().G;
        final float x = this.Z.getX();
        final float y = this.Z.getY();
        final float scaleX = this.Z.getScaleX();
        yyc.U.getClass();
        final float measuredWidth2 = f7 - ((this.d0.getMeasuredWidth() - (this.d0.getMeasuredWidth() * 0.25f)) / 2.0f);
        final float measuredHeight2 = f8 - ((this.d0.getMeasuredHeight() - (this.d0.getMeasuredHeight() * 0.25f)) / 2.0f);
        boolean z4 = this.m0;
        oxc oxcVar = this.Z;
        final float f9 = 0.0f;
        if (z4) {
            int measuredWidth3 = oxcVar.getMeasuredWidth();
            if (!this.n0 || measuredWidth3 == 0) {
                c = 0;
                f5 = 0.0f;
                measuredWidth = 1.0f;
                f6 = 1.0f;
                z3 = false;
            } else {
                f5 = (this.u0.getMeasuredWidth() / measuredWidth3) * 0.25f * 0.4f;
                c = 0;
                measuredWidth = xr1.i(yyc.d().f, 0.25f, 0.4f, (yyc.d().f * 0.25f) + (f7 - ((this.Z.getMeasuredWidth() - (this.Z.getMeasuredWidth() * f5)) / 2.0f))) - bm.M(4.0f);
                f6 = xr1.i(yyc.d().h, 0.25f, 0.4f, (yyc.d().h * 0.25f) + (f8 - ((this.Z.getMeasuredHeight() - (this.Z.getMeasuredHeight() * f5)) / 2.0f))) - bm.M(4.0f);
                z3 = true;
            }
            float f10 = f5;
            measuredHeight = f6;
            z2 = z3;
            f = f10;
        } else {
            c = 0;
            measuredWidth = f7 - ((oxcVar.getMeasuredWidth() - (this.Z.getMeasuredWidth() * 0.25f)) / 2.0f);
            measuredHeight = f8 - ((this.Z.getMeasuredHeight() - (this.Z.getMeasuredHeight() * 0.25f)) / 2.0f);
            f = 0.25f;
            z2 = true;
        }
        final float f11 = measuredWidth;
        final float M = this.m0 ? bm.M(4.0f) : 0.0f;
        final float M2 = (bm.M(4.0f) * 1.0f) / f;
        if (this.m0) {
            yyc.U.getClass();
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
            this.d0.setRoundCorners((bm.M(6.0f) * 1.0f) / 0.25f);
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
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: vxc
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float f13 = 1.0f - floatValue;
                hyc hycVar = hyc.this;
                hycVar.F0 = f13;
                hycVar.x();
                if (z2) {
                    float f14 = (f * floatValue) + (scaleX * f13);
                    hycVar.Z.setScaleX(f14);
                    hycVar.Z.setScaleY(f14);
                    hycVar.Z.setTranslationX((f11 * floatValue) + (x * f13));
                    hycVar.Z.setTranslationY((measuredHeight * floatValue) + (y * f13));
                    hycVar.Z.setCornerRadius((M2 * floatValue) + (M * f13));
                    hycVar.Z.setAlpha((f9 * floatValue) + (1.0f * f13));
                }
                float f15 = (f12 * floatValue) + (1.0f * f13);
                hycVar.d0.setScaleX(f15);
                hycVar.d0.setScaleY(f15);
                float f16 = 0.0f * f13;
                float f17 = (measuredWidth2 * floatValue) + f16;
                float f18 = (measuredHeight2 * floatValue) + f16;
                hycVar.d0.setTranslationX(f17);
                hycVar.d0.setTranslationY(f18);
                hycVar.d0.setRoundCorners(((bm.M(4.0f) * floatValue) * 1.0f) / f15);
                if (!hycVar.Z.Q) {
                    hycVar.e0.d(false, floatValue);
                }
                hycVar.u0.invalidate();
            }
        });
        return ofFloat;
    }

    public final void b() {
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().unregisterStateListener(this);
        }
        xw7.e().n(this, xw7.W4);
        xw7.f(this.a).n(this, xw7.U4);
        xw7.e().n(this, xw7.q4);
        xw7.e().n(this, xw7.F2);
        xw7.e().n(this, xw7.O5);
        toc tocVar = this.N;
        if (tocVar != null) {
            tocVar.dismiss();
            this.N = null;
        }
    }

    public final void c(boolean z) {
        ValueAnimator ofFloat;
        if (this.B0 && this.C0 != z && this.x0) {
            this.C0 = z;
            p0d p0dVar = this.x;
            byte b = 1;
            if (p0dVar.L && z != p0dVar.F) {
                p0dVar.F = z;
                float[] fArr = {1.0f, 0.0f};
                if (z) {
                    // fill-array-data instruction
                    fArr[0] = 0.0f;
                    fArr[1] = 1.0f;
                    ofFloat = ValueAnimator.ofFloat(fArr);
                } else {
                    ofFloat = ValueAnimator.ofFloat(fArr);
                }
                p0dVar.c = ofFloat;
                ofFloat.addUpdateListener(new o0d(p0dVar, b));
                p0dVar.c.setInterpolator(a73.f);
                p0dVar.c.setDuration(200L);
                p0dVar.c.start();
            }
            if (z) {
                int i = hqa.c1;
                if (i < 2) {
                    hqa.c1 = i + 2;
                    SharedPreferences.Editor edit = pk7.e1().edit();
                    edit.putInt("callEncryptionHintDisplayedCount", hqa.c1);
                    edit.apply();
                }
                this.O0.f(true);
                bm.r(this.S0);
                this.R0 = false;
                if (this.E.getVisibility() == 0) {
                    this.E.animate().setStartDelay(0L).translationY(bm.M(48.0f)).scaleY(0.1f).scaleX(0.1f).alpha(0.0f).setDuration(200L).setInterpolator(a73.f).start();
                }
                this.P.animate().setListener(null).cancel();
                this.P.setVisibility(0);
                this.P.setAlpha(0.0f);
                this.P.setScaleX(0.3f);
                this.P.setScaleY(0.3f);
                this.P.animate().alpha(1.0f).scaleY(1.0f).scaleX(1.0f).setDuration(340L).setInterpolator(a73.g).start();
                ViewPropertyAnimator translationY = this.O.animate().scaleX(1.72f).scaleY(1.72f).translationY(bm.M(140.0f));
                a73 a73Var = a73.f;
                vu8.u(translationY, a73Var, 400L);
                this.S.animate().setListener(null).cancel();
                this.S.setVisibility(0);
                this.S.setTranslationY(-bm.M(120.0f));
                this.S.setScaleX(0.7f);
                this.S.setScaleY(0.7f);
                this.S.setAlpha(0.0f);
                this.S.animate().alpha(1.0f).translationY(0.0f).scaleX(1.0f).scaleY(1.0f).setDuration(400L).setListener(new xxc(this, (byte) 3)).setInterpolator(a73Var).start();
            } else {
                if (this.E.getVisibility() == 0) {
                    this.E.animate().setStartDelay(50L).translationY(0.0f).scaleX(1.0f).scaleY(1.0f).alpha(1.0f).setDuration(250L).setInterpolator(a73.f).start();
                }
                this.P.animate().setListener(null).cancel();
                ViewPropertyAnimator duration = this.P.animate().alpha(0.0f).scaleY(0.3f).scaleX(0.3f).setDuration(230L);
                a73 a73Var2 = a73.f;
                duration.setInterpolator(a73Var2).setListener(new xk4(this.P)).start();
                this.O.animate().scaleX(1.0f).scaleY(1.0f).translationY(0.0f).setInterpolator(a73Var2).setDuration(280L).start();
                this.S.animate().setListener(null).cancel();
                this.S.animate().alpha(0.0f).scaleY(0.7f).scaleX(0.7f).translationY(-bm.M(120.0f)).setListener(new xxc(this, (byte) 4)).setDuration(250L).setInterpolator(a73Var2).start();
            }
            this.q0 = this.p0;
            y();
        }
    }

    public final void d() {
        this.u0.b();
    }

    @Override // tw7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == xw7.U4) {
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
        if (i == xw7.q4) {
            v(true);
            return;
        }
        if (i == xw7.F2) {
            this.u0.b();
            return;
        }
        if (i == xw7.W4) {
            this.E.setAmplitude(((Float) objArr[0]).floatValue() * 15.0f);
            return;
        }
        if (i == xw7.O5) {
            boolean booleanValue = ((Boolean) objArr[0]).booleanValue();
            this.g0 = booleanValue;
            if (booleanValue) {
                this.E.b(true, true);
            }
        }
    }

    public final void e() {
        hyc hycVar;
        byte b = 0;
        if (this.g1) {
            this.g1 = false;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
            this.i1 = ofFloat;
            hycVar = this;
            ofFloat.addUpdateListener(new hx4(hycVar, this.f1, this.Y0, this.Z0, (byte) 2));
            hycVar.i1.addListener(new xxc(hycVar, b));
            hycVar.i1.setDuration(350L);
            hycVar.i1.setInterpolator(a73.f);
            hycVar.i1.start();
        } else {
            hycVar = this;
        }
        hycVar.h1 = false;
        hycVar.a1 = false;
    }

    public final void f() {
        this.e0.d.b(VideoCapturerDevice.getEglBase().getEglBaseContext(), new yxc(this));
        this.d0.d.c(VideoCapturerDevice.getEglBase().getEglBaseContext(), new zxc(this), EglBase.CONFIG_PLAIN, new iyc());
        this.c0.b(VideoCapturerDevice.getEglBase().getEglBaseContext(), null);
    }

    public final void g() {
        if (this.G0 || this.E0) {
            return;
        }
        byc bycVar = this.o0;
        if (bycVar != null) {
            bycVar.a(false, false);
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
                hyc hycVar = m1;
                yyc.f(hycVar.b, hycVar.a, hycVar.u0.getMeasuredWidth(), measuredHeight, 1);
                WindowInsets windowInsets = m1.r0;
                if (windowInsets != null) {
                    yyc.W = windowInsets.getSystemWindowInsetTop();
                    m1.r0.getSystemWindowInsetBottom();
                }
            }
            if (yyc.d() != null) {
                ViewPropertyAnimator duration = this.L.animate().alpha(0.0f).setDuration(150L);
                a73 a73Var = a73.f;
                duration.setInterpolator(a73Var).start();
                this.I.animate().alpha(0.0f).setDuration(150L).setInterpolator(a73Var).start();
                this.J.animate().alpha(0.0f).setDuration(150L).setInterpolator(a73Var).start();
                this.O.animate().alpha(0.0f).setDuration(150L).setInterpolator(a73Var).start();
                this.Y.animate().alpha(0.0f).setDuration(150L).setInterpolator(a73Var).start();
                this.j0.animate().alpha(0.0f).setDuration(350L).setInterpolator(a73Var).start();
                this.h0.animate().alpha(0.0f).setDuration(350L).setInterpolator(a73Var).start();
                this.i0.animate().alpha(0.0f).setDuration(350L).setInterpolator(a73Var).start();
                this.a0.animate().alpha(0.0f).setDuration(350L).setInterpolator(a73Var).start();
                this.M0.animate().alpha(0.0f).setDuration(350L).setInterpolator(a73Var).start();
                yyc.T = true;
                this.E0 = true;
                ValueAnimator a = a(false);
                this.L0.d();
                a.addListener(new xxc(this, b));
                a.setDuration(350L);
                a.setInterpolator(a73Var);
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
        this.n.c(R.drawable.calls_decline, -1, -1041108, 1.0f, true, wi6.M0(2131742884, null), false, false);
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
        final int M = bm.M(24.0f);
        final int M2 = bm.M(62.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: txc
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator3) {
                float floatValue = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                hyc hycVar = hyc.this;
                hycVar.f0.setTranslationY(M2 * floatValue);
                int i = (int) (marginEnd - ((r0 + M) * floatValue));
                ViewGroup.MarginLayoutParams marginLayoutParams2 = marginLayoutParams;
                marginLayoutParams2.leftMargin = i;
                marginLayoutParams2.rightMargin = i;
                hycVar.f0.requestLayout();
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
        animatorSet.addListener(new sa8((Object) this, (Object) runnable, (byte) 24));
        animatorSet.start();
        bm.h3(new rxc(this, (byte) 7), 133L);
    }

    public final void j(a1d a1dVar, VoIPService voIPService) {
        if (!this.n0) {
            a1dVar.d(2, false, false);
            a1dVar.setOnBtnClickedListener(null);
            a1dVar.setEnabled(false);
        } else {
            a1dVar.setEnabled(true);
            if (voIPService.isFrontFaceCamera()) {
                a1dVar.d(2, !voIPService.isSwitchingCamera(), false);
            } else {
                a1dVar.d(2, voIPService.isSwitchingCamera(), false);
            }
            a1dVar.setOnBtnClickedListener(new ve8((Object) this, (Object) voIPService, (Object) a1dVar, (byte) 19));
        }
    }

    public final void k(a1d a1dVar, VoIPService voIPService, boolean z) {
        a1dVar.d(1, voIPService.isMicMute(), false);
        oxc oxcVar = this.Z;
        boolean isMicMute = voIPService.isMicMute();
        ValueAnimator valueAnimator = oxcVar.g0;
        if (z) {
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(oxcVar.L, isMicMute ? 1.0f : 0.0f);
            oxcVar.g0 = ofFloat;
            ofFloat.addUpdateListener(oxcVar.h0);
            oxcVar.g0.setDuration(150L);
            oxcVar.g0.start();
        } else {
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            oxcVar.L = isMicMute ? 1.0f : 0.0f;
            oxcVar.invalidate();
        }
        a1dVar.setOnBtnClickedListener(new qxc(this, (byte) 4));
    }

    public final void l(final a1d a1dVar, final VoIPService voIPService) {
        VoipAudioManager voipAudioManager = VoipAudioManager.get();
        final int i = 0;
        if (voIPService.isBluetoothOn()) {
            a1dVar.d(4, false, false);
            i = 2;
        } else if (voipAudioManager.isSpeakerphoneOn()) {
            a1dVar.d(5, true, false);
        } else {
            a1dVar.d(5, false, false);
            i = 1;
        }
        a1dVar.setEnabled(true);
        a1dVar.setOnBtnClickedListener(new y0d() { // from class: uxc
            @Override // y0d
            public final void c(z0d z0dVar) {
                if (VoIPService.getSharedInstance() != null) {
                    hyc hycVar = hyc.this;
                    bm.r(hycVar.S0);
                    hycVar.R0 = false;
                    VoIPService.getSharedInstance().toggleSpeakerphoneOrShowRouteSheet(hycVar.b, false, Integer.valueOf(i));
                    hycVar.l(a1dVar, voIPService);
                }
            }
        });
    }

    public final void m(a1d a1dVar, VoIPService voIPService, boolean z) {
        if (!((this.n0 || this.m0) ? true : voIPService.isVideoAvailable())) {
            a1dVar.d(3, true, false);
            a1dVar.setOnClickListener(null);
            a1dVar.setEnabled(false);
            return;
        }
        if (!this.n0) {
            a1dVar.d(3, true, z);
        } else if (voIPService.isScreencast()) {
            a1dVar.d(3, false, z);
        } else {
            a1dVar.d(3, false, z);
        }
        a1dVar.setOnBtnClickedListener(new qxc(this, (byte) 5));
        a1dVar.setEnabled(true);
    }

    public final void o(boolean z, boolean z2) {
        boolean z3 = (this.n0 || this.m0) ? false : true;
        xu5 xu5Var = this.E;
        byte b = 8;
        if (!z) {
            xu5Var.animate().setListener(null).cancel();
            this.E.setTranslationY(0.0f);
            this.E.setAlpha(1.0f);
            this.E.setScaleX(1.0f);
            this.E.setScaleY(1.0f);
            this.E.setVisibility(z3 ? 0 : 8);
        } else if (z3) {
            if (xu5Var.getTag() == null) {
                this.E.animate().setListener(null).cancel();
                this.E.setVisibility(0);
                if (!this.C0) {
                    xu5 xu5Var2 = this.E;
                    if (z2) {
                        xu5Var2.setAlpha(0.0f);
                        this.E.animate().alpha(1.0f).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(150L).setInterpolator(a73.f).start();
                    } else {
                        xu5Var2.setAlpha(0.0f);
                        this.E.setTranslationY(-bm.M(135.0f));
                        this.E.animate().alpha(1.0f).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(150L).setInterpolator(a73.f).start();
                    }
                } else if (z2) {
                    this.E.setAlpha(0.0f);
                    this.E.setTranslationY(bm.M(48.0f));
                    this.E.setScaleX(0.1f);
                    this.E.setScaleY(0.1f);
                }
            }
        } else if (xu5Var.getTag() != null) {
            this.E.animate().setListener(null).cancel();
            this.E.setTranslationY(0.0f);
            this.E.animate().alpha(0.0f).setDuration(150L).scaleX(0.1f).scaleY(0.1f).setInterpolator(a73.f).setListener(new xxc(this, b)).start();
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
        zyc.b();
        y();
    }

    @Override // org.telegram.messenger.voip.VoIPService.StateListener
    public final void onSignalBarsCountChanged(int i) {
        s0d s0dVar;
        if (i > 0) {
            this.j1 = true;
        }
        if (this.G == null || (s0dVar = this.w) == null) {
            return;
        }
        int i2 = s0dVar.W;
        byte b = 2;
        if ((i2 == 2 || i2 == 3) && this.j1) {
            bm.h3(new tpc(this, i, b), 400L);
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
        l83 l83Var = new l83(0, null, this.b);
        boolean[] zArr = new boolean[3];
        l83Var.S = wi6.M0(2131742881, null);
        l83Var.U = charSequence;
        l83Var.m0 = wi6.M0(2131747424, null);
        l83Var.n0 = null;
        l83Var.show();
        for (int i = 0; i < 3; i++) {
            if (zArr[i] && (textView = (TextView) l83Var.d(-(i + 1))) != null) {
                r1c.X(textView, p0c.k7, l83Var.j1);
            }
        }
        l83Var.setCanceledOnTouchOutside(true);
        l83Var.setOnDismissListener(new qk8(this, (byte) 16));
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
        oxc oxcVar = this.Z;
        if (i != 0) {
            boolean z2 = (oxcVar.getTag() == null || ((Integer) this.Z.getTag()).intValue() == 0) ? false : z;
            oxc oxcVar2 = this.Z;
            if (!z) {
                oxcVar2.setVisibility(0);
            } else if (oxcVar2.getTag() != null && ((Integer) this.Z.getTag()).intValue() == 0) {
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
                animatorSet3.playTogether(ObjectAnimator.ofFloat(this.Z, (Property<oxc, Float>) View.ALPHA, 0.0f, 1.0f), ObjectAnimator.ofFloat(this.Z, (Property<oxc, Float>) View.SCALE_X, 0.7f, 1.0f), ObjectAnimator.ofFloat(this.Z, (Property<oxc, Float>) View.SCALE_Y, 0.7f, 1.0f));
                this.A0 = animatorSet3;
                animatorSet3.setDuration(150L).start();
            }
            if (this.Z.getTag() == null || ((Integer) this.Z.getTag()).intValue() != 2) {
                oxc oxcVar3 = this.Z;
                if (oxcVar3.E < 0.0f) {
                    oxcVar3.d(1.0f, 1.0f);
                    this.b0 = true;
                }
            }
            this.Z.c(i == 2, z2);
            this.b0 = i != 2;
        } else if (!z) {
            oxcVar.setVisibility(8);
        } else if (oxcVar.getTag() != null && ((Integer) this.Z.getTag()).intValue() != 0) {
            AnimatorSet animatorSet4 = this.A0;
            if (animatorSet4 != null) {
                animatorSet4.removeAllListeners();
                this.A0.cancel();
            }
            AnimatorSet animatorSet5 = new AnimatorSet();
            oxc oxcVar4 = this.Z;
            animatorSet5.playTogether(ObjectAnimator.ofFloat(oxcVar4, (Property<oxc, Float>) View.ALPHA, oxcVar4.getAlpha(), 0.0f));
            if (this.Z.getTag() != null && ((Integer) this.Z.getTag()).intValue() == 2) {
                oxc oxcVar5 = this.Z;
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(oxcVar5, (Property<oxc, Float>) View.SCALE_X, oxcVar5.getScaleX(), 0.7f);
                oxc oxcVar6 = this.Z;
                animatorSet5.playTogether(ofFloat, ObjectAnimator.ofFloat(oxcVar6, (Property<oxc, Float>) View.SCALE_Y, oxcVar6.getScaleX(), 0.7f));
            }
            this.A0 = animatorSet5;
            animatorSet5.addListener(new xxc(this, (byte) 7));
            this.A0.setDuration(250L).setInterpolator(a73.f);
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
        wlb wlbVar = this.Q0;
        if (z) {
            if (!z2) {
                this.N0.f(true);
                this.O0.f(true);
                ViewPropertyAnimator translationY = this.F.animate().alpha(1.0f).setDuration(150L).translationY(0.0f);
                a73 a73Var = a73.f;
                translationY.setInterpolator(a73Var).start();
                this.G.animate().alpha(1.0f).setDuration(150L).translationY(0.0f).setInterpolator(a73Var).start();
                this.L.animate().alpha(1.0f).translationY(0.0f).setDuration(150L).setInterpolator(a73Var).start();
                this.I.animate().alpha(1.0f).translationY(0.0f).setDuration(150L).setInterpolator(a73Var).start();
                this.J.animate().alpha(1.0f).translationY(0.0f).setDuration(150L).setInterpolator(a73Var).start();
                this.O.animate().alpha(1.0f).translationY(0.0f).setDuration(150L).setInterpolator(a73Var).start();
                this.j0.animate().alpha(1.0f).translationY(0.0f).setDuration(150L).setInterpolator(a73Var).start();
                this.h0.animate().alpha(1.0f).setDuration(150L).setInterpolator(a73Var).start();
                this.i0.animate().alpha(1.0f).setDuration(150L).setInterpolator(a73Var).start();
                ValueAnimator ofFloat = ValueAnimator.ofFloat(this.y0, 1.0f);
                this.P0 = ofFloat;
                ofFloat.addUpdateListener(wlbVar);
                this.P0.setDuration(150L).setInterpolator(a73Var);
                this.P0.start();
                this.j0.setEnabled(true);
            }
        } else if (z2) {
            ViewPropertyAnimator duration = this.L.animate().alpha(0.0f).translationY(-bm.M(10.0f)).setDuration(150L);
            a73 a73Var2 = a73.f;
            duration.setInterpolator(a73Var2).start();
            this.I.animate().alpha(0.0f).translationY(-bm.M(10.0f)).setDuration(150L).setInterpolator(a73Var2).start();
            this.J.animate().alpha(0.0f).translationY(-bm.M(10.0f)).setDuration(150L).setInterpolator(a73Var2).start();
            this.O.animate().alpha(0.0f).translationY(-bm.M(10.0f)).setDuration(150L).setInterpolator(a73Var2).start();
            this.F.animate().alpha(0.0f).setDuration(150L).translationY(-bm.M(10.0f)).setInterpolator(a73Var2).start();
            this.G.animate().alpha(0.0f).setDuration(150L).translationY(-bm.M(10.0f)).setInterpolator(a73Var2).start();
            this.j0.animate().alpha(0.0f).translationY(bm.M(10.0f)).setDuration(150L).setInterpolator(a73Var2).start();
            this.h0.animate().alpha(0.0f).setDuration(150L).setInterpolator(a73Var2).start();
            this.i0.animate().alpha(0.0f).setDuration(150L).setInterpolator(a73Var2).start();
            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(this.y0, 0.0f);
            this.P0 = ofFloat2;
            ofFloat2.addUpdateListener(wlbVar);
            this.P0.setDuration(150L).setInterpolator(a73Var2);
            this.P0.start();
            bm.r(this.S0);
            this.R0 = false;
            this.j0.setEnabled(false);
            this.O0.f(true);
            i = xw7.f2;
            this.x0 = z;
            ayc aycVar = this.u0;
            if (z) {
                aycVar.setSystemUiVisibility(aycVar.getSystemUiVisibility() | 4);
            } else {
                aycVar.setSystemUiVisibility(aycVar.getSystemUiVisibility() & (-5));
            }
            this.M0.animate().translationY((-bm.M(16.0f)) - (this.x0 ? bm.M(80.0f) : 0)).setDuration(150L).setStartDelay(i).setInterpolator(a73.f).start();
        }
        i = 0;
        this.x0 = z;
        ayc aycVar2 = this.u0;
        if (z) {
        }
        this.M0.animate().translationY((-bm.M(16.0f)) - (this.x0 ? bm.M(80.0f) : 0)).setDuration(150L).setStartDelay(i).setInterpolator(a73.f).start();
    }

    public final void s() {
        if (VoIPService.getSharedInstance() != null) {
            rxc rxcVar = this.S0;
            bm.r(rxcVar);
            this.R0 = false;
            if (this.z0 && this.x0) {
                bm.h3(rxcVar, 3000L);
                this.R0 = true;
            }
        }
    }

    public final void t() {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            if (this.w0.isTouchExplorationEnabled()) {
                this.s.announceForAccessibility(!this.n0 ? wi6.M0(2131754727, null) : wi6.M0(2131754728, null));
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
                byc bycVar = new byc(this, this.s.getContext(), r0[0], r0[1]);
                this.o0 = bycVar;
                WindowInsets windowInsets = this.r0;
                if (windowInsets != null) {
                    bycVar.setBottomPadding(windowInsets.getSystemWindowInsetBottom());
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
                a73 a73Var = a73.f;
                transitionSet.addTransition(duration.setInterpolator(a73Var)).addTransition(new ChangeBounds().setDuration(250L).setInterpolator(a73Var));
                transitionSet.excludeChildren(f0d.class, true);
                transitionSet.excludeChildren(a1d.class, true);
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
                this.n.c(R.drawable.calls_decline, -1, -1041108, 1.0f, true, wi6.M0(2131742884, null), false, z);
                this.n.setOnClickListener(new sxc(this, null == true ? 1 : 0));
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
    /* JADX WARN: Removed duplicated region for block: B:37:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0155  */
    /* JADX WARN: Type inference failed for: r0v17, types: [mf0] */
    /* JADX WARN: Type inference failed for: r0v18, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r0v19 */
    /* JADX WARN: Type inference failed for: r0v20, types: [qm] */
    /* JADX WARN: Type inference failed for: r0v35 */
    /* JADX WARN: Type inference failed for: r2v19, types: [mf0] */
    /* JADX WARN: Type inference failed for: r2v20, types: [mf0] */
    /* JADX WARN: Type inference failed for: r2v3, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r2v5, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r2v6, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r2v7, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r2v8, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r2v9, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r3v12, types: [byte, int] */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v24 */
    /* JADX WARN: Type inference failed for: r6v0, types: [mf0[]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void v(boolean z) {
        VoIPService sharedInstance;
        byte[] bArr;
        ?? r6;
        Drawable[] drawableArr;
        boolean z2;
        hm hmVar;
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
            zf4.g(e, false);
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
                sy3.k(emojifyForCall[i2]);
                oy3 g = sy3.g(emojifyForCall[i2]);
                if (g != null) {
                    g.setBounds(z3 ? 1 : 0, z3 ? 1 : 0, bm.M(40.0f), bm.M(40.0f));
                    g.b();
                    int[] iArr = new int[1];
                    TextPaint textPaint = new TextPaint(1);
                    textPaint.setTextSize(bm.M(28.0f));
                    CharSequence m = sy3.m(emojifyForCall[i2], textPaint.getFontMetricsInt(), z3, iArr, z3 ? 1 : 0);
                    boolean z4 = m instanceof Spannable;
                    int i3 = this.a;
                    if (z4) {
                        Spannable spannable = (Spannable) m;
                        py3[] py3VarArr = (py3[]) spannable.getSpans(z3 ? 1 : 0, spannable.length(), py3.class);
                        bn[] bnVarArr = (bn[]) spannable.getSpans(z3 ? 1 : 0, spannable.length(), bn.class);
                        if (py3VarArr != null) {
                            if ((iArr[z3 ? 1 : 0] - py3VarArr.length) - (bnVarArr == null ? z3 ? 1 : 0 : bnVarArr.length) <= 0) {
                                int length = py3VarArr.length;
                                int i4 = z3 ? 1 : 0;
                                ?? r3 = z3;
                                while (i4 < length) {
                                    py3 py3Var = py3VarArr[i4];
                                    TLRPC.TL_inputStickerSetShortName tL_inputStickerSetShortName = new TLRPC.TL_inputStickerSetShortName();
                                    tL_inputStickerSetShortName.short_name = "StaticEmoji";
                                    TLRPC.TL_messages_stickerSet n0 = uz6.e0(i3).n0(tL_inputStickerSetShortName, Integer.valueOf((int) r3), false, true, new wxc(this, r3));
                                    if (n0 != null) {
                                        String replace = py3Var.d.replace("️", "");
                                        ArrayList<TLRPC.Document> arrayList = n0.documents;
                                        int size = arrayList.size();
                                        int i5 = r3;
                                        while (true) {
                                            if (i5 >= size) {
                                                strArr = emojifyForCall;
                                                i = length;
                                                document = null;
                                                break;
                                            }
                                            TLRPC.Document document2 = arrayList.get(i5);
                                            int i6 = i5 + 1;
                                            strArr = emojifyForCall;
                                            document = document2;
                                            ArrayList<TLRPC.Document> arrayList2 = arrayList;
                                            i = length;
                                            if (TextUtils.equals(fc7.W(document, null, null).replace("️", ""), replace)) {
                                                break;
                                            }
                                            length = i;
                                            emojifyForCall = strArr;
                                            arrayList = arrayList2;
                                            i5 = i6;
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
                            if ((drawable instanceof qm) && ((qm) drawable).h() == document.id) {
                                r0 = (qm) drawableArr[i2];
                            } else {
                                qm qmVar = new qm(21, i3, document);
                                drawableArr[i2] = qmVar;
                                r0 = qmVar;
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
            int i7 = 0;
            for (int i8 = 0; i8 < 4; i8++) {
                Drawable drawable2 = drawableArr[i8];
                if (drawable2 instanceof oy3) {
                    z2 = ((oy3) drawable2).a();
                } else {
                    if ((drawable2 instanceof qm) && (hmVar = ((qm) drawable2).k) != null) {
                        Drawable drawable3 = hmVar.b0;
                        if (!(drawable3 instanceof oy3) || ((oy3) drawable3).a()) {
                            z2 = true;
                        }
                    }
                    z2 = false;
                }
                if (z2) {
                    i7++;
                }
            }
            if (i7 == 4) {
                this.B0 = true;
                for (int i9 = 0; i9 < 4; i9++) {
                    if (r6[i9].getVisibility() != 0) {
                        r6[i9].setVisibility(0);
                        if (z) {
                            r6[i9].setAlpha(0.0f);
                            r6[i9].setScaleX(0.0f);
                            r6[i9].setScaleY(0.0f);
                            vu8.u(r6[i9].animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f), a73.k, 250L);
                        }
                    }
                }
                this.O0.postDelayed(new rxc(this, (byte) 9), 1000L);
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
        j51 j51Var = this.L;
        if (i2 != i) {
            bm.P3(j51Var, i);
        } else {
            j51Var.setImageResource(i);
        }
        this.K = i;
    }

    public final void x() {
        this.k0.setColor(fp2.p(-16777216, (int) (this.y0 * 102.0f * this.F0)));
        this.l0.setColor(fp2.p(-16777216, (int) (127.5f * this.F0)));
        cyc cycVar = this.s;
        if (cycVar != null) {
            cycVar.invalidate();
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
        oxc oxcVar;
        oxc oxcVar2;
        boolean z7;
        boolean z8;
        boolean z9;
        c0d c0dVar;
        VideoSink videoSink;
        boolean isMicMute;
        int i3;
        int remoteAudioState;
        int i4;
        int remoteVideoState;
        boolean z10;
        TL_phone.PhoneCall phoneCall;
        VoIPService.SharedUIParams sharedUIParams;
        a73 a73Var;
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
        byte b2 = 12;
        TLRPC.User user = this.d;
        int i6 = 2;
        if (i5 == 1 || i5 == 2) {
            this.G.b(wi6.M0(2131742892, null), true, z14);
        } else {
            if (i5 != 3) {
                if (i5 == 4) {
                    this.G.b(wi6.M0(2131742881, null), false, z14);
                    VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                    String lastError = sharedInstance2 != null ? sharedInstance2.getLastError() : Instance.ERROR_UNKNOWN;
                    if (TextUtils.equals(lastError, Instance.ERROR_UNKNOWN)) {
                        bm.h3(new rxc(this, (byte) 2), 1000L);
                    } else if (TextUtils.equals(lastError, Instance.ERROR_INCOMPATIBLE)) {
                        p(bm.W2(wi6.a0("VoipPeerIncompatible", null, 2131742736, yx2.m(0, user.first_name, user.last_name))));
                    } else if (TextUtils.equals(lastError, Instance.ERROR_PEER_OUTDATED)) {
                        if (this.U0) {
                            String a0 = wi6.a0("VoipPeerVideoOutdated", null, 2131742734, moc.k(user, true));
                            boolean[] zArr = new boolean[1];
                            l83 l83Var = new l83(0, null, this.b);
                            boolean[] zArr2 = new boolean[3];
                            l83Var.S = wi6.M0(2131742881, null);
                            l83Var.U = bm.W2(a0);
                            String M0 = wi6.M0(2131752564, null);
                            qxc qxcVar = new qxc(this, (byte) 1);
                            l83Var.o0 = M0;
                            l83Var.p0 = qxcVar;
                            String M02 = wi6.M0(2131742733, null);
                            n2a n2aVar = new n2a(this, zArr, (byte) 25);
                            l83Var.m0 = M02;
                            l83Var.n0 = n2aVar;
                            l83Var.show();
                            for (int i7 = 0; i7 < 3; i7++) {
                                if (zArr2[i7] && (textView = (TextView) l83Var.d(-(i7 + 1))) != null) {
                                    r1c.X(textView, p0c.k7, l83Var.j1);
                                }
                            }
                            l83Var.setCanceledOnTouchOutside(true);
                            l83Var.setOnDismissListener(new bg(this, zArr, (byte) 17));
                        } else {
                            p(bm.W2(wi6.a0("VoipPeerOutdated", null, 2131742735, moc.k(user, true))));
                        }
                    } else if (TextUtils.equals(lastError, Instance.ERROR_PRIVACY)) {
                        p(bm.W2(wi6.a0(null, null, 2131752581, yx2.m(0, user.first_name, user.last_name))));
                        dk.i0(this.b, this.a, user.id);
                    } else if (TextUtils.equals(lastError, Instance.ERROR_AUDIO_IO)) {
                        p("Error initializing audio hardware");
                    } else if (TextUtils.equals(lastError, Instance.ERROR_LOCALIZED)) {
                        this.u0.b();
                    } else if (TextUtils.equals(lastError, Instance.ERROR_CONNECTION_SERVICE)) {
                        p(wi6.M0(2131742883, null));
                    } else {
                        bm.h3(new rxc(this, (byte) 1), 1000L);
                    }
                } else if (i5 != 5) {
                    switch (i5) {
                        case 11:
                            boolean z15 = sharedInstance != null && sharedInstance.hasRate();
                            this.e0.c();
                            if (!z15 || this.G0) {
                                bm.h3(new rxc(this, (byte) 0), 200L);
                                break;
                            } else {
                                if (this.x0) {
                                    int[] iArr = new int[2];
                                    int i8 = bm.q.x;
                                    this.n.getLocationOnScreen(iArr);
                                    int measuredWidth = ((i8 - iArr[0]) - ((this.n.getMeasuredWidth() - bm.M(52.0f)) / 2)) - bm.M(52.0f);
                                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.V.getLayoutParams();
                                    marginLayoutParams.rightMargin = measuredWidth;
                                    marginLayoutParams.leftMargin = measuredWidth;
                                    this.V.setTranslationY(iArr[1]);
                                    this.V.setAlpha(1.0f);
                                    this.V.setLayoutParams(marginLayoutParams);
                                    this.j0.animate().alpha(0.0f).setDuration(80L).start();
                                    bm.h3(new dtc(this, sharedInstance, b2), 2L);
                                    b = 0;
                                } else {
                                    this.j0.setVisibility(8);
                                    FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.V.getLayoutParams();
                                    layoutParams.rightMargin = bm.M(18.0f);
                                    layoutParams.leftMargin = bm.M(18.0f);
                                    int M2 = bm.M(36.0f);
                                    layoutParams.bottomMargin = M2;
                                    WindowInsets windowInsets = this.r0;
                                    if (windowInsets != null) {
                                        layoutParams.bottomMargin = windowInsets.getSystemWindowInsetBottom() + M2;
                                    }
                                    layoutParams.gravity = 80;
                                    this.V.setLayoutParams(layoutParams);
                                    this.V.animate().alpha(1.0f).setDuration(250L).start();
                                    b = 0;
                                    this.V.a(new pxc(this, sharedInstance, b), false);
                                }
                                this.R.setVisibility(b);
                                qp0 qp0Var = this.R;
                                qxc qxcVar2 = new qxc(this, b);
                                rd9[] rd9VarArr = (rd9[]) qp0Var.d;
                                qp0Var.e = qxcVar2;
                                k9a k9aVar = (k9a) qp0Var.c;
                                k9aVar.setVisibility(b);
                                ((FrameLayout) qp0Var.b).setVisibility(b);
                                AnimatorSet animatorSet = new AnimatorSet();
                                Property property = View.ALPHA;
                                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(k9aVar, (Property<k9a, Float>) property, 0.0f, 1.0f);
                                Property property2 = View.SCALE_X;
                                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(k9aVar, (Property<k9a, Float>) property2, 0.7f, 1.0f);
                                Property property3 = View.SCALE_Y;
                                ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(k9aVar, (Property<k9a, Float>) property3, 0.7f, 1.0f);
                                float f4 = 0.0f;
                                Property property4 = View.TRANSLATION_Y;
                                animatorSet.playTogether(ofFloat, ofFloat2, ofFloat3, ObjectAnimator.ofFloat(k9aVar, (Property<k9a, Float>) property4, bm.M(24.0f), 0.0f));
                                animatorSet.setInterpolator(a73.f);
                                animatorSet.setDuration(250L);
                                int i9 = 0;
                                while (i9 < rd9VarArr.length) {
                                    AnimatorSet animatorSet2 = new AnimatorSet();
                                    rd9VarArr[i9].setAlpha(f4);
                                    float[] fArr = new float[i6];
                                    // fill-array-data instruction
                                    fArr[0] = 0.0f;
                                    fArr[1] = 1.0f;
                                    ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(rd9VarArr[i9], (Property<rd9, Float>) property, fArr);
                                    float[] fArr2 = new float[i6];
                                    // fill-array-data instruction
                                    fArr2[0] = 0.3f;
                                    fArr2[1] = 1.0f;
                                    ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(rd9VarArr[i9], (Property<rd9, Float>) property2, fArr2);
                                    AnimatorSet animatorSet3 = animatorSet;
                                    float[] fArr3 = new float[i6];
                                    // fill-array-data instruction
                                    fArr3[0] = 0.3f;
                                    fArr3[1] = 1.0f;
                                    ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat(rd9VarArr[i9], (Property<rd9, Float>) property3, fArr3);
                                    rd9 rd9Var = rd9VarArr[i9];
                                    Property property5 = property3;
                                    float[] fArr4 = new float[i6];
                                    fArr4[0] = bm.M(30.0f);
                                    fArr4[1] = 0.0f;
                                    ObjectAnimator ofFloat7 = ObjectAnimator.ofFloat(rd9Var, (Property<rd9, Float>) property4, fArr4);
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
                                    a73 a73Var2 = a73.f;
                                    duration.setInterpolator(a73Var2).setListener(new xk4(this.P)).start();
                                    this.O.animate().scaleX(1.0f).scaleY(1.0f).translationY(0.0f).setInterpolator(a73Var2).setDuration(250L).start();
                                    this.S.animate().alpha(0.0f).scaleY(0.7f).scaleX(0.7f).translationY(-bm.M(120.0f)).setListener(new xk4(this.P)).setDuration(250L).setInterpolator(a73Var2).start();
                                }
                                for (mf0 mf0Var : this.W) {
                                    mf0Var.animate().alpha(0.0f).scaleX(0.0f).scaleY(0.0f).setInterpolator(a73.f).setDuration(250L).start();
                                }
                                this.F.animate().alpha(0.0f).setDuration(70L).setListener(new xxc(this, (byte) 5)).start();
                                ViewPropertyAnimator alpha = this.L.animate().alpha(0.0f);
                                a73 a73Var3 = a73.f;
                                vu8.u(alpha, a73Var3, 250L);
                                this.L.setVisibility(8);
                                this.G.d(false, true);
                                this.G.c(false);
                                d0d d0dVar = this.G.d;
                                d0dVar.n = true;
                                d0dVar.invalidate();
                                xu5 xu5Var = this.E;
                                xu5Var.setShowWaves(false);
                                AnimatorSet animatorSet4 = xu5Var.c;
                                if (animatorSet4 != null) {
                                    animatorSet4.cancel();
                                }
                                AnimatorSet animatorSet5 = new AnimatorSet();
                                xu5Var.c = animatorSet5;
                                Property property6 = View.ALPHA;
                                float[] fArr5 = new float[i11];
                                fArr5[0] = xu5Var.getAlpha();
                                fArr5[1] = 1.0f;
                                ObjectAnimator ofFloat8 = ObjectAnimator.ofFloat(xu5Var, (Property<xu5, Float>) property6, fArr5);
                                Property property7 = View.TRANSLATION_Y;
                                float[] fArr6 = new float[i11];
                                fArr6[0] = xu5Var.getTranslationY();
                                fArr6[1] = -bm.M(24.0f);
                                ObjectAnimator ofFloat9 = ObjectAnimator.ofFloat(xu5Var, (Property<xu5, Float>) property7, fArr6);
                                Property property8 = View.SCALE_X;
                                float[] fArr7 = new float[3];
                                fArr7[0] = xu5Var.getScaleX();
                                fArr7[1] = 0.9f;
                                fArr7[i11] = 1.0f;
                                ObjectAnimator ofFloat10 = ObjectAnimator.ofFloat(xu5Var, (Property<xu5, Float>) property8, fArr7);
                                Property property9 = View.SCALE_Y;
                                float[] fArr8 = new float[3];
                                fArr8[0] = xu5Var.getScaleY();
                                fArr8[1] = 0.9f;
                                fArr8[i11] = 1.0f;
                                ObjectAnimator ofFloat11 = ObjectAnimator.ofFloat(xu5Var, (Property<xu5, Float>) property9, fArr8);
                                Animator[] animatorArr2 = new Animator[4];
                                animatorArr2[0] = ofFloat8;
                                animatorArr2[1] = ofFloat9;
                                animatorArr2[i11] = ofFloat10;
                                animatorArr2[3] = ofFloat11;
                                animatorSet5.playTogether(animatorArr2);
                                xu5Var.c.setInterpolator(a73Var3);
                                xu5Var.c.setDuration(300L);
                                xu5Var.c.setStartDelay(250L);
                                xu5Var.c.start();
                                u(true);
                                this.n.setVisibility(4);
                                this.a0.setAlpha(0.0f);
                                this.a0.setVisibility(8);
                                this.Z.setAlpha(0.0f);
                                this.Z.setVisibility(8);
                                byc bycVar = this.o0;
                                if (bycVar != null) {
                                    bycVar.a(false, false);
                                }
                                this.M0.animate().alpha(0.0f).setDuration(250L).start();
                                break;
                            }
                            break;
                        case 12:
                            if (this.q0 != 12) {
                                this.G.b(wi6.M0(2131742882, null), true, z14);
                                break;
                            }
                            break;
                        case 13:
                            this.G.b(wi6.M0(2131742691, null), true, z14);
                            break;
                        case 14:
                            this.G.b(wi6.M0(2131742719, null), true, z14);
                            break;
                        case 15:
                            this.f0.setRetryMod(false);
                            if (sharedState != null) {
                                if (sharedState.isConference()) {
                                    this.G.b(wi6.M0(2131742771, null), false, z14);
                                    this.f0.setTranslationY(0.0f);
                                } else if (sharedState.isCallingVideo()) {
                                    this.G.b(wi6.M0(2131742770, null), false, z14);
                                    this.f0.setTranslationY(-bm.M(60.0f));
                                }
                                z = false;
                                z2 = false;
                                break;
                            }
                            this.G.b(wi6.M0(2131742773, null), false, z14);
                            this.f0.setTranslationY(0.0f);
                            z = false;
                            z2 = false;
                        case 16:
                            if (this.q0 != 16) {
                                this.G.b(wi6.M0(2131742718, null), true, z14);
                                break;
                            }
                            break;
                        case 17:
                            this.G.b(wi6.M0(2131742965, null), false, z14);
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
                        c0d c0dVar2 = this.d0;
                        if (z14) {
                            c0dVar2.animate().alpha(f3).setDuration(250L).start();
                        } else {
                            c0dVar2.animate().cancel();
                            this.d0.setAlpha(f3);
                        }
                        if (!this.d0.d.c.P && !this.I0) {
                            i = 0;
                            this.m0 = false;
                            if (!this.n0 || this.m0) {
                                this.w.setVisibility(4);
                            } else {
                                this.w.setVisibility(i);
                                c0d c0dVar3 = this.d0;
                                if (z14) {
                                    c0dVar3.animate().alpha(0.0f).setDuration(250L).start();
                                } else {
                                    c0dVar3.animate().cancel();
                                    this.d0.setAlpha(0.0f);
                                }
                            }
                            z3 = this.n0;
                            if (z3 || !this.m0) {
                                this.H0 = false;
                            }
                            z4 = (z3 || !this.H0 || bm.J1(this.b)) ? false : true;
                            o(z14, z16);
                            M = this.E.getTag() != null ? 0 : bm.M(135.0f) + bm.M(12.0f);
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
                                    this.f0.animate().setListener(new xxc(this, (byte) 9)).alpha(0.0f);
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
                                bm.h3(this.S0, 3000L);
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
                                this.M0.setTranslationY((-bm.M(16.0f)) - (this.x0 ? bm.M(80.0f) : 0));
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
                                this.M0.animate().translationY((-bm.M(16.0f)) - (this.x0 ? bm.M(80.0f) : 0)).setDuration(150L).setInterpolator(a73.f).start();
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
                                M += bm.M(24.0f);
                                layout = this.U.getLayout();
                                if (layout != null && (lineCount = layout.getLineCount()) > 2) {
                                    M = xr1.l(lineCount, 2, bm.M(20.0f), M);
                                }
                            }
                            if (this.p0 == 11 && !this.n0 && !this.m0) {
                                M -= bm.M(24.0f);
                            }
                            if (!this.n0 || this.m0) {
                                M -= bm.M(60.0f);
                            }
                            if (z14) {
                                z6 = z16;
                                this.Y.setTranslationY(M);
                            } else {
                                if (this.C0 && (this.n0 || this.m0)) {
                                    ViewPropertyAnimator duration2 = this.Y.animate().setStartDelay(0L).alpha(0.0f).setDuration(150L);
                                    a73 a73Var4 = a73.f;
                                    duration2.setInterpolator(a73Var4).start();
                                    a73Var = a73Var4;
                                    z6 = z16;
                                } else {
                                    z6 = z16;
                                    ViewPropertyAnimator duration3 = this.Y.animate().setStartDelay(250L).alpha(1.0f).setDuration(150L);
                                    a73Var = a73.f;
                                    duration3.setInterpolator(a73Var).start();
                                }
                                if (M != this.v0) {
                                    this.Y.animate().setStartDelay(this.p0 == 11 ? 250L : 0L).translationY(M).setDuration(200L).setInterpolator(a73Var).start();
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
                                b0d b0dVar = (!this.n0 || sharedInstance.isScreencast()) ? null : this.e0.d;
                                if (!this.l1 || (c0dVar = this.k1) == null) {
                                    if (z4) {
                                        videoSink = this.c0;
                                        sharedInstance.setSinks(b0dVar, videoSink);
                                        if (z14) {
                                            uyc uycVar = this.M0;
                                            uycVar.f = false;
                                            if (!uycVar.e && uycVar.getParent() != null) {
                                                TransitionManager.beginDelayedTransition(uycVar, uycVar.d);
                                            }
                                        }
                                        isMicMute = sharedInstance.isMicMute();
                                        uyc uycVar2 = this.M0;
                                        if (isMicMute) {
                                            uycVar2.c("self-muted");
                                        } else {
                                            uycVar2.a(R.drawable.calls_mute_mini, wi6.M0(2131742759, null), "self-muted");
                                        }
                                        if ((!this.n0 || this.m0) && (((i3 = this.p0) == 3 || i3 == 5) && sharedInstance.getCallDuration() > 500)) {
                                            remoteAudioState = sharedInstance.getRemoteAudioState();
                                            uyc uycVar3 = this.M0;
                                            if (remoteAudioState != 0) {
                                                i4 = 1;
                                                uycVar3.a(R.drawable.calls_mute_mini, wi6.a0("VoipUserMicrophoneIsOff", null, 2131742700, uycVar3.b(moc.k(user, true))), "muted");
                                            } else {
                                                i4 = 1;
                                                uycVar3.c("muted");
                                            }
                                            remoteVideoState = sharedInstance.getRemoteVideoState();
                                            uyc uycVar4 = this.M0;
                                            if (remoteVideoState != 0) {
                                                Object[] objArr = new Object[i4];
                                                objArr[0] = uycVar4.b(moc.k(user, i4));
                                                uycVar4.a(R.drawable.calls_camera_mini, wi6.a0("VoipUserCameraIsOff", null, 2131742701, objArr), MediaStreamTrack.VIDEO_TRACK_KIND);
                                            } else {
                                                uycVar4.c(MediaStreamTrack.VIDEO_TRACK_KIND);
                                            }
                                        } else {
                                            int remoteAudioState2 = sharedInstance.getRemoteAudioState();
                                            uyc uycVar5 = this.M0;
                                            if (remoteAudioState2 == 0) {
                                                uycVar5.a(R.drawable.calls_mute_mini, wi6.a0("VoipUserMicrophoneIsOff", null, 2131742700, uycVar5.b(moc.k(user, true))), "muted");
                                            } else {
                                                uycVar5.c("muted");
                                            }
                                            this.M0.c(MediaStreamTrack.VIDEO_TRACK_KIND);
                                        }
                                        if (this.M0.getChildCount() == 0 && this.m0 && (phoneCall = sharedInstance.privateCall) != null && !phoneCall.video) {
                                            sharedUIParams = sharedInstance.sharedUIParams;
                                            if (!sharedUIParams.tapToVideoTooltipWasShowed) {
                                                sharedUIParams.tapToVideoTooltipWasShowed = true;
                                                this.N0.setTranslationY(-((this.s.getMeasuredHeight() - this.j0.getY()) + bm.M(6.0f)));
                                                this.N0.p(0.0f, this.f.getX() + this.j0.getX() + bm.M(14.0f));
                                                this.N0.x();
                                                z10 = true;
                                                if (z14) {
                                                    uyc uycVar6 = this.M0;
                                                    if (uycVar6.f) {
                                                        uycVar6.e = z10;
                                                        bm.h3(new hsc(uycVar6, (byte) 15), 700L);
                                                    }
                                                    uycVar6.f = false;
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
                                        c0dVar = this.d0;
                                    }
                                }
                                videoSink = c0dVar.d;
                                sharedInstance.setSinks(b0dVar, videoSink);
                                if (z14) {
                                }
                                isMicMute = sharedInstance.isMicMute();
                                uyc uycVar22 = this.M0;
                                if (isMicMute) {
                                }
                                if (this.n0) {
                                }
                                remoteAudioState = sharedInstance.getRemoteAudioState();
                                uyc uycVar32 = this.M0;
                                if (remoteAudioState != 0) {
                                }
                                remoteVideoState = sharedInstance.getRemoteVideoState();
                                uyc uycVar42 = this.M0;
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
                            oxcVar = this.a0;
                            if (oxcVar.getParent() == null && z14) {
                                oxcVar.U = childsHight;
                            } else {
                                oxcVar.U = childsHight;
                            }
                            oxcVar2 = this.Z;
                            if (oxcVar2.getParent() == null && z14) {
                                oxcVar2.U = childsHight;
                            } else {
                                oxcVar2.U = childsHight;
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
                            oxc oxcVar3 = this.a0;
                            if (z4) {
                                if (oxcVar3.getTag() != null) {
                                    this.a0.setIsActive(false);
                                    this.a0.animate().alpha(0.0f).scaleX(0.5f).scaleY(0.5f).setListener(new xxc(this, (byte) 6)).setDuration(150L).setInterpolator(a73.f).start();
                                    this.a0.setTag(null);
                                }
                            } else if (oxcVar3.getTag() == null) {
                                this.a0.setIsActive(z7);
                                if (this.a0.getVisibility() != 0) {
                                    this.a0.setVisibility(0);
                                    this.a0.setAlpha(0.0f);
                                    this.a0.setScaleX(0.5f);
                                    this.a0.setScaleY(0.5f);
                                }
                                this.a0.animate().setListener(null).cancel();
                                oxc oxcVar4 = this.a0;
                                oxcVar4.d0 = true;
                                oxcVar4.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).setInterpolator(a73.f).setStartDelay(150L).withEndAction(new rxc(this, (byte) 3)).start();
                                this.a0.setTag(1);
                            }
                            this.Z.a();
                            this.a0.a();
                            w();
                            if (this.p0 == 3) {
                                p0d p0dVar = this.x;
                                if (p0dVar.L && !p0dVar.E) {
                                    p0dVar.E = true;
                                    int M3 = bm.M(12.0f);
                                    p0dVar.G = M3;
                                    ValueAnimator ofInt = ValueAnimator.ofInt(0, M3);
                                    p0dVar.c = ofInt;
                                    ofInt.addUpdateListener(new o0d(p0dVar, (byte) 0));
                                    p0dVar.c.setInterpolator(a73.g);
                                    p0dVar.c.setDuration(200L);
                                    p0dVar.c.start();
                                }
                                this.E.a();
                                int i14 = this.w.W;
                                if (i14 != 2 && i14 != 3) {
                                    int[] iArr2 = new int[2];
                                    this.E.getLocationOnScreen(iArr2);
                                    z8 = true;
                                    this.w.b(bm.M(106.0f) + iArr2[0], bm.M(106.0f) + iArr2[1], this.q0 != -1);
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
                                    rxc rxcVar = this.T0;
                                    bm.r(rxcVar);
                                    if (this.p0 == 3) {
                                        bm.h3(rxcVar, 10000L);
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
                            rxc rxcVar2 = this.T0;
                            bm.r(rxcVar2);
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
                        bm.h3(this.S0, 3000L);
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
                        M += bm.M(24.0f);
                        layout = this.U.getLayout();
                        if (layout != null) {
                            M = xr1.l(lineCount, 2, bm.M(20.0f), M);
                        }
                    }
                    if (this.p0 == 11) {
                        M -= bm.M(24.0f);
                    }
                    if (!this.n0) {
                    }
                    M -= bm.M(60.0f);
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
                    oxcVar = this.a0;
                    if (oxcVar.getParent() == null) {
                    }
                    oxcVar.U = childsHight;
                    oxcVar2 = this.Z;
                    if (oxcVar2.getParent() == null) {
                    }
                    oxcVar2.U = childsHight;
                    this.Z.setUiVisible(this.x0);
                    this.a0.setUiVisible(this.x0);
                    if (this.n0) {
                    }
                    oxc oxcVar32 = this.a0;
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
                    rxc rxcVar22 = this.T0;
                    bm.r(rxcVar22);
                    if (this.p0 == 3) {
                    }
                }
            }
            v(z14);
            if (this.p0 == 5) {
                z = this.s0;
                if (!z && this.q0 != 5) {
                    this.G.b(wi6.M0(2131742892, null), true, z14);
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

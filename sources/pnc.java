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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class pnc implements VoIPService.StateListener, kp7 {
    public static pnc m1;
    public AnimatorSet A0;
    public boolean B0;
    public boolean C0;
    public boolean D0;
    public wp5 E;
    public boolean E0;
    public TextView F;
    public float F0;
    public hpc G;
    public boolean G0;
    public onc H;
    public boolean H0;
    public ImageView I;
    public boolean I0;
    public ImageView J;
    public boolean J0;
    public int K;
    public long K0;
    public d51 L;
    public int M;
    public doc M0;
    public uec N;
    public aqc N0;
    public qrb O;
    public aqc O0;
    public FrameLayout P;
    public ValueAnimator P0;
    public t8 Q;
    public jp0 R;
    public boolean R0;
    public f7 S;
    public TextView T;
    public ey0 U;
    public boolean U0;
    public w44 V;
    public float V0;
    public float W0;
    public float X0;
    public lnc Y;
    public float Y0;
    public wmc Z;
    public float Z0;
    public final int a;
    public wmc a0;
    public boolean a1;
    public Activity b;
    public boolean b0;
    public float b1;
    public final TLRPC.User c;
    public cqb c0;
    public float c1;
    public final TLRPC.User d;
    public kpc d0;
    public int d1;
    public hqc e;
    public kpc e0;
    public int e1;
    public hqc f;
    public o4 f0;
    public boolean g0;
    public boolean g1;
    public hqc h;
    public View h0;
    public boolean h1;
    public View i0;
    public ValueAnimator i1;
    public nmc j0;
    public boolean j1;
    public kpc k1;
    public boolean l1;
    public boolean m0;
    public mnc n;
    public boolean n0;
    public jnc o0;
    public int p0;
    public int q0;
    public WindowInsets r0;
    public knc s;
    public boolean s0;
    public float t0;
    public inc u0;
    public int v0;
    public zpc w;
    public AccessibilityManager w0;
    public wpc x;
    public bqc y;
    public boolean z0;
    public final mmc r = new mmc();
    public final df0[] W = new df0[4];
    public final Drawable[] X = new Drawable[4];
    public final Paint k0 = new Paint();
    public final Paint l0 = new Paint();
    public boolean x0 = true;
    public float y0 = 1.0f;
    public final qo L0 = new qo((int[]) null);
    public final w1c Q0 = new w1c(this, 10);
    public final anc S0 = new anc(this, 12);
    public final anc T0 = new anc(this, 13);
    public float f1 = 1.0f;

    public pnc(int i) {
        this.a = i;
        this.c = ye7.t1(i).Y1(Long.valueOf(aec.h(i).e()));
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
        op7.e().b(this, op7.R4);
        op7.f(i).b(this, op7.P4);
        op7.e().b(this, op7.l4);
        op7.e().b(this, op7.D2);
        op7.e().b(this, op7.J5);
    }

    public static void h(int[] iArr, int i) {
        pnc pncVar = m1;
        if (pncVar != null) {
            if (i == 101) {
                if (VoIPService.getSharedState() == null) {
                    pncVar.u0.b();
                    return;
                }
                if (iArr.length > 0 && iArr[0] == 0) {
                    pncVar.i(new jva((byte) 9));
                } else if (!pncVar.b.shouldShowRequestPermissionRationale("android.permission.RECORD_AUDIO")) {
                    if (VoIPService.getSharedState() != null) {
                        VoIPService.getSharedState().declineIncomingCall();
                    }
                    aoc.h(pncVar.b, new anc(pncVar, (byte) 4), i);
                    return;
                }
            }
            if (i == 102) {
                if (VoIPService.getSharedState() == null) {
                    pncVar.u0.b();
                } else {
                    if (iArr.length <= 0 || iArr[0] != 0) {
                        return;
                    }
                    pncVar.t();
                }
            }
        }
    }

    public static void n(Activity activity, int i) {
        int size;
        pnc pncVar = m1;
        if (pncVar != null && pncVar.u0.getParent() == null) {
            pnc pncVar2 = m1;
            if (pncVar2 != null) {
                pncVar2.d0.d.e();
                m1.e0.d.e();
                m1.c0.e();
                inc incVar = m1.u0;
                if (incVar != null) {
                    incVar.d();
                }
                m1.b();
            }
            m1 = null;
        }
        if (m1 != null || activity.isFinishing()) {
            return;
        }
        boolean z = hoc.d() != null;
        if (VoIPService.getSharedState() == null || VoIPService.getSharedState().getUser() == null) {
            return;
        }
        pnc pncVar3 = new pnc(i);
        pncVar3.b = activity;
        m1 = pncVar3;
        inc incVar2 = new inc(activity, !z, pncVar3);
        m1.J0 = ((KeyguardManager) activity.getSystemService("keyguard")).inKeyguardRestrictedInputMode();
        ((PowerManager) activity.getSystemService("power")).isInteractive();
        m1.getClass();
        incVar2.setLockOnScreen(m1.J0);
        pncVar3.u0 = incVar2;
        zmc zmcVar = new zmc(pncVar3, (byte) 3);
        WeakHashMap weakHashMap = lkc.a;
        dkc.i(incVar2, zmcVar);
        ((WindowManager) activity.getSystemService("window")).addView(incVar2, tpc.a());
        pncVar3.t0 = ViewConfiguration.get(activity).getScaledTouchSlop();
        pncVar3.w0 = (AccessibilityManager) activity.getSystemService(AccessibilityManager.class);
        knc kncVar = new knc(pncVar3, activity);
        kncVar.setClipToPadding(false);
        kncVar.setClipChildren(false);
        kncVar.setBackgroundColor(-16777216);
        pncVar3.x();
        pncVar3.s = kncVar;
        VoIPServiceState sharedState = VoIPService.getSharedState();
        boolean z2 = sharedState != null && sharedState.isConference();
        mmc mmcVar = pncVar3.r;
        pncVar3.w = new zpc(activity, z2, mmcVar);
        kpc kpcVar = new kpc(activity, false, true, false, false);
        pncVar3.d0 = kpcVar;
        RendererCommon.ScalingType scalingType = RendererCommon.ScalingType.SCALE_ASPECT_FIT;
        kpcVar.d.setScalingType(scalingType);
        pncVar3.d0.d.setEnableHardwareScaler(true);
        pncVar3.d0.d.setRotateTextureWithScreen(true);
        pncVar3.d0.b0 = (byte) 1;
        kncVar.addView(pncVar3.w, dve.c(-1.0f, -1));
        TLRPC.User user = pncVar3.d;
        wpc wpcVar = new wpc(activity, user, mmcVar);
        pncVar3.x = wpcVar;
        kncVar.addView(wpcVar, dve.c(-1.0f, -1));
        bqc bqcVar = new bqc(activity);
        byte b = 2;
        if (ga6.e(512)) {
            int i2 = brb.a;
            Calendar calendar = Calendar.getInstance();
            calendar.setTimeInMillis(System.currentTimeMillis());
            int i3 = calendar.get(2);
            int i4 = calendar.get(5);
            calendar.get(12);
            calendar.get(11);
            if ((i3 == 11 && i4 >= 24 && i4 <= 31) || (i3 == 0 && i4 == 1)) {
                bqcVar.a = new sqa(0);
            }
        }
        pncVar3.y = bqcVar;
        kncVar.addView(bqcVar, dve.c(220.0f, -1));
        kncVar.addView(pncVar3.d0);
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        new ye0(orientation, new int[]{-14994098, -14328963}).f(rk6.A(1), new btb(pncVar3, (byte) 1), 0L);
        wmc wmcVar = new wmc(activity);
        pncVar3.Z = wmcVar;
        wmcVar.setDelegate(new zmc(pncVar3, b));
        pncVar3.Z.d(1.0f, 1.0f);
        pncVar3.b0 = true;
        kpc kpcVar2 = new kpc(activity, true, false);
        pncVar3.e0 = kpcVar2;
        kpcVar2.d.setIsCamera(true);
        pncVar3.e0.d.setUseCameraRotation(true);
        pncVar3.Z.setOnTapListener(new bnc(pncVar3, (byte) 1));
        pncVar3.e0.d.setMirror(true);
        pncVar3.Z.addView(pncVar3.e0);
        wmc wmcVar2 = new wmc(activity);
        pncVar3.a0 = wmcVar2;
        wmcVar2.T = true;
        wmcVar2.c(true, false);
        cqb cqbVar = new cqb(activity);
        pncVar3.c0 = cqbVar;
        cqbVar.setEnableHardwareScaler(true);
        pncVar3.c0.setIsCamera(false);
        pncVar3.c0.setFpsReduction(30.0f);
        pncVar3.c0.setScalingType(scalingType);
        pncVar3.a0.addView(pncVar3.c0, dve.e(-1, -2, 17));
        pncVar3.a0.setOnTapListener(new bnc(pncVar3, b));
        pncVar3.a0.setVisibility(8);
        kncVar.addView(pncVar3.Z, dve.c(-2.0f, -2));
        kncVar.addView(pncVar3.a0);
        View view = new View(activity);
        pncVar3.h0 = view;
        view.setBackground(new GradientDrawable(orientation, new int[]{0, co2.p(-16777216, op7.K1)}));
        kncVar.addView(pncVar3.h0, dve.e(-1, op7.p2, 80));
        View view2 = new View(activity);
        pncVar3.i0 = view2;
        view2.setBackground(new GradientDrawable(orientation, new int[]{co2.p(-16777216, op7.m1), 0}));
        kncVar.addView(pncVar3.i0, dve.e(-1, op7.p2, 48));
        qrb qrbVar = new qrb((byte) 23, activity, pncVar3);
        pncVar3.O = qrbVar;
        qrbVar.setOrientation(0);
        pncVar3.O.setPadding(0, 0, 0, hm.L(30.0f));
        pncVar3.O.setClipToPadding(false);
        pncVar3.O.setContentDescription(nd6.M0(2131742922, null));
        pncVar3.O.setOnClickListener(new bnc(pncVar3, (byte) 3));
        pncVar3.Q = new t8(activity, mmcVar);
        FrameLayout frameLayout = new FrameLayout(activity);
        pncVar3.P = frameLayout;
        frameLayout.addView(pncVar3.Q, dve.d(-2, -2.0f, 3, 0.0f, 16.0f, 0.0f, 0.0f));
        pncVar3.P.setVisibility(8);
        pncVar3.P.setOnClickListener(new bnc(pncVar3, (byte) 4));
        f7 f7Var = new f7(activity, mmcVar);
        pncVar3.S = f7Var;
        f7Var.setOrientation(1);
        TextView textView = new TextView(activity);
        pncVar3.T = textView;
        textView.setText(nd6.M0(2131743111, null));
        pncVar3.T.setTextSize(1, 15.0f);
        pncVar3.T.setTypeface(hm.o());
        pncVar3.T.setTextColor(-1);
        pncVar3.T.setGravity(17);
        ey0 ey0Var = new ey0((byte) 8, activity, pncVar3);
        pncVar3.U = ey0Var;
        ey0Var.setTextSize(1, 15.0f);
        pncVar3.U.setTextColor(-1);
        pncVar3.U.setGravity(17);
        pncVar3.U.setText(nd6.a0("CallEmojiKeyTooltip", null, 2131752576, TextUtils.ellipsize(nec.k(user, true), pncVar3.U.getPaint(), hm.L(300.0f), TextUtils.TruncateAt.END)));
        pncVar3.S.setVisibility(8);
        pncVar3.S.addView(pncVar3.T);
        pncVar3.S.addView(pncVar3.U, dve.k(0.0f, 8.0f, 0.0f, 0.0f, -2, -2));
        pncVar3.S.setPadding(hm.L(18.0f), hm.L(80.0f), hm.L(18.0f), hm.L(18.0f));
        int i5 = 0;
        while (i5 < 4) {
            df0 df0Var = new df0(activity);
            df0[] df0VarArr = pncVar3.W;
            df0VarArr[i5] = df0Var;
            df0VarArr[i5].getImageReceiver().S0 = true;
            pncVar3.O.addView(df0VarArr[i5], dve.k(i5 == 0 ? 0.0f : 6.0f, 0.0f, 0.0f, 0.0f, 25, 25));
            i5++;
        }
        lnc lncVar = new lnc(pncVar3, activity);
        pncVar3.Y = lncVar;
        lncVar.setOrientation(1);
        pncVar3.Y.setFocusable(true);
        pncVar3.Y.setFocusableInTouchMode(true);
        pncVar3.E = new wp5(activity);
        rc0 rc0Var = new rc0((wqb) null);
        rc0Var.q(user);
        wp5 wp5Var = pncVar3.E;
        int i6 = pncVar3.a;
        wp5Var.b.n(ep5.m(i6, 0, user), null, rc0Var, user);
        pncVar3.E.setRoundRadius(hm.L(135.0f) / 2);
        TextView textView2 = new TextView(activity);
        pncVar3.F = textView2;
        textView2.setTextSize(1, 28.0f);
        pncVar3.F.setText(uw3.m(rw2.m(0, user.first_name, user.last_name), pncVar3.F.getPaint().getFontMetricsInt(), false, null, 0));
        pncVar3.F.setMaxLines(2);
        pncVar3.F.setEllipsize(TextUtils.TruncateAt.END);
        pncVar3.F.setTextColor(-1);
        pncVar3.F.setGravity(1);
        pncVar3.F.setImportantForAccessibility(2);
        pncVar3.Y.addView(pncVar3.F, dve.t(-2, -2, 1, 8, 0, 8, 6));
        hpc hpcVar = new hpc(activity);
        hpcVar.a = new TextView[2];
        int i7 = 0;
        for (int i8 = 2; i7 < i8; i8 = 2) {
            hpcVar.a[i7] = new TextView(activity);
            hpcVar.a[i7].setTextSize(1, 15.0f);
            hpcVar.a[i7].setTextColor(-1);
            hpcVar.a[i7].setGravity(1);
            hpcVar.addView(hpcVar.a[i7]);
            i7++;
        }
        FrameLayout frameLayout2 = new FrameLayout(activity);
        hpcVar.c = frameLayout2;
        qq8 qq8Var = new qq8(hpcVar, activity, mmcVar);
        qq8Var.setTextSize(1, 15.0f);
        qq8Var.setTextColor(-1);
        qq8Var.setGravity(1);
        qq8Var.setPadding(hm.L(12.0f), hm.L(2.0f), hm.L(12.0f), hm.L(2.0f));
        qq8Var.setText(nd6.M0(2131742837, null));
        frameLayout2.addView(qq8Var, dve.d(-2, -2.0f, 1, 0.0f, 0.0f, 0.0f, 0.0f));
        frameLayout2.setVisibility(8);
        hpcVar.addView(frameLayout2, dve.d(-1, -2.0f, 0, 0.0f, 44.0f, 0.0f, 0.0f));
        TextView textView3 = new TextView(activity);
        hpcVar.b = textView3;
        textView3.setTextSize(1, 15.0f);
        textView3.setTextColor(-1);
        textView3.setGravity(1);
        hpcVar.addView(textView3, dve.d(-1, -2.0f, 0, 0.0f, 22.0f, 0.0f, 0.0f));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(nd6.M0(2131742873, null));
        SpannableString spannableString = new SpannableString(".");
        spannableString.setSpan(new t0(new View[]{textView3}), 0, 1, 33);
        spannableStringBuilder.append((CharSequence) spannableString);
        textView3.setText(spannableStringBuilder);
        textView3.setVisibility(8);
        lpc lpcVar = new lpc(activity);
        hpcVar.d = lpcVar;
        hpcVar.addView(lpcVar, dve.c(-2.0f, -1));
        pncVar3.G = hpcVar;
        WeakHashMap weakHashMap2 = lkc.a;
        hpcVar.setImportantForAccessibility(4);
        pncVar3.Y.addView(pncVar3.G, dve.t(-2, -2, 1, 0, 0, 0, 6));
        if (sharedState != null && sharedState.getUser() != null && sharedState.isConference() && sharedState.getGroupCall() != null) {
            onc oncVar = new onc(activity);
            pncVar3.H = oncVar;
            long j = sharedState.getUser().id;
            ArrayList<TLRPC.GroupCallParticipant> groupParticipants = sharedState.getGroupParticipants();
            int i9 = sharedState.getGroupCall().participants_count;
            if (groupParticipants != null) {
                size = groupParticipants.size();
            } else if (i9 <= 0) {
                oncVar.setVisibility(8);
                pncVar3.Y.addView(pncVar3.H, dve.k(0.0f, 22.0f, 0.0f, 0.0f, -1, 30));
            } else {
                size = 0;
            }
            int max = Math.max(i9, size);
            int min = Math.min(3, groupParticipants == null ? 0 : groupParticipants.size());
            id0 id0Var = oncVar.b;
            id0Var.i(min);
            int i10 = 0;
            while (i10 < min) {
                id0Var.j(i10, i6, ye7.t1(i6).c2(fh3.n(groupParticipants.get(i10).peer)));
                i10++;
                j = j;
            }
            long j2 = j;
            id0Var.a(false, true);
            if (max == 1 && (groupParticipants == null || groupParticipants.size() == 0 || (groupParticipants.size() == 1 && fh3.n(groupParticipants.get(0).peer) == j2))) {
                oncVar.setVisibility(8);
            } else {
                oncVar.c = new qnb(nd6.H(',', "Participants", max), 14.0f, hm.o());
                oncVar.setVisibility(0);
                oncVar.invalidate();
            }
            pncVar3.Y.addView(pncVar3.H, dve.k(0.0f, 22.0f, 0.0f, 0.0f, -1, 30));
        }
        pncVar3.Y.setClipChildren(false);
        pncVar3.Y.setClipToPadding(false);
        pncVar3.Y.setPadding(0, 0, 0, hm.L(15.0f));
        pncVar3.V = new w44(activity);
        pncVar3.R = new jp0(activity, mmcVar);
        pncVar3.V.setAlpha(0.0f);
        pncVar3.R.setVisibility(8);
        kncVar.addView(pncVar3.E, dve.d(op7.h3, 204.0f, 1, 0.0f, 93.0f, 0.0f, 0.0f));
        kncVar.addView(pncVar3.Y, dve.d(-1, -2.0f, 0, 0.0f, 135.0f, 0.0f, 0.0f));
        kncVar.addView(pncVar3.P, dve.d(-2, -2.0f, 1, 0.0f, 0.0f, 0.0f, 0.0f));
        kncVar.addView(pncVar3.S, dve.d(op7.a5, -2.0f, 49, 0.0f, 118.0f, 0.0f, 0.0f));
        kncVar.addView(pncVar3.O, dve.d(-2, -2.0f, 1, 0.0f, 0.0f, 0.0f, 0.0f));
        kncVar.addView(pncVar3.V, dve.d(-1, 52.0f, 5, 0.0f, 0.0f, 0.0f, 0.0f));
        kncVar.addView(pncVar3.R, dve.d(-1, -2.0f, 3, 0.0f, 380.0f, 0.0f, 0.0f));
        pncVar3.j0 = new nmc(activity);
        pncVar3.e = new hqc(activity, mmcVar);
        pncVar3.f = new hqc(activity, mmcVar);
        pncVar3.h = new hqc(activity, mmcVar);
        pncVar3.n = new mnc(activity, 52.0f);
        pncVar3.e.setTranslationY(hm.L(100.0f));
        pncVar3.e.setScaleX(0.0f);
        pncVar3.e.setScaleY(0.0f);
        pncVar3.e.animate().setStartDelay(150L).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(250L).start();
        pncVar3.f.setTranslationY(hm.L(100.0f));
        pncVar3.f.setScaleX(0.0f);
        pncVar3.f.setScaleY(0.0f);
        pncVar3.f.animate().setStartDelay(166L).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(250L).start();
        pncVar3.h.setTranslationY(hm.L(100.0f));
        pncVar3.h.setScaleX(0.0f);
        pncVar3.h.setScaleY(0.0f);
        pncVar3.h.animate().setStartDelay(182L).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(250L).start();
        pncVar3.n.setTranslationY(hm.L(100.0f));
        pncVar3.n.setScaleX(0.0f);
        pncVar3.n.setScaleY(0.0f);
        pncVar3.n.animate().setStartDelay(198L).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(250L).start();
        pncVar3.j0.addView(pncVar3.e);
        pncVar3.j0.addView(pncVar3.f);
        pncVar3.j0.addView(pncVar3.h);
        pncVar3.j0.addView(pncVar3.n);
        o4 o4Var = new o4(activity);
        pncVar3.f0 = o4Var;
        o4Var.setListener(new nnc(pncVar3));
        pncVar3.f0.setScaleX(1.15f);
        pncVar3.f0.setScaleY(1.15f);
        kncVar.addView(pncVar3.j0, dve.e(-1, -2, 80));
        float f = hm.O1() ? 100 : 27;
        kncVar.addView(pncVar3.f0, dve.d(-1, 186.0f, 80, f, 0.0f, f, 0.0f));
        ImageView imageView = new ImageView(activity);
        pncVar3.J = imageView;
        imageView.setBackground(brb.f0(co2.p(-1, 76), 1, -1));
        pncVar3.J.setImageResource(R.drawable.msg_addcontact);
        pncVar3.J.setPadding(hm.L(16.0f), hm.L(16.0f), hm.L(16.0f), hm.L(16.0f));
        kncVar.addView(pncVar3.J, dve.e(56, 56, 53));
        s1f.a(pncVar3.J);
        ImageView imageView2 = new ImageView(activity);
        pncVar3.I = imageView2;
        imageView2.setBackground(brb.f0(co2.p(-1, 76), 1, -1));
        pncVar3.I.setImageResource(R.drawable.msg_call_minimize_shadow);
        pncVar3.I.setPadding(hm.L(16.0f), hm.L(16.0f), hm.L(16.0f), hm.L(16.0f));
        pncVar3.I.setContentDescription(nd6.M0(2131753717, null));
        kncVar.addView(pncVar3.I, dve.e(56, 56, 51));
        s1f.a(pncVar3.I);
        d51 d51Var = new d51((Context) activity, (byte) 5);
        pncVar3.L = d51Var;
        d51Var.setContentDescription(nd6.M0(2131742859, null));
        pncVar3.L.setBackground(brb.f0(co2.p(-1, 76), 1, -1));
        pncVar3.L.setPadding(hm.L(12.0f), hm.L(12.0f), hm.L(12.0f), hm.L(12.0f));
        kncVar.addView(pncVar3.L, dve.d(56, 56.0f, 53, 0.0f, 56.0f, 0.0f, 0.0f));
        pncVar3.L.setAlpha(0.0f);
        pncVar3.L.setOnClickListener(new bnc(pncVar3, (byte) 5));
        byte b2 = 6;
        pncVar3.I.setOnClickListener(new bnc(pncVar3, b2));
        pncVar3.J.setOnClickListener(new jmb((Object) pncVar3, (Object) activity, (byte) 13));
        if (pncVar3.u0.b) {
            pncVar3.I.setVisibility(8);
            pncVar3.J.setVisibility(8);
        }
        doc docVar = new doc(activity);
        docVar.a = new HashMap();
        docVar.b = new ArrayList();
        docVar.c = new ArrayList();
        TextPaint textPaint = new TextPaint();
        docVar.r = textPaint;
        docVar.setOrientation(1);
        docVar.n = mmcVar;
        TransitionSet transitionSet = new TransitionSet();
        docVar.d = transitionSet;
        byte b3 = 5;
        transitionSet.addTransition(new Fade(2).setDuration(150L)).addTransition(new ChangeBounds().setDuration(200L)).addTransition(new h7(b3).setDuration(200L));
        transitionSet.setOrdering(0);
        textPaint.setTextSize(hm.L(14.0f));
        pncVar3.M0 = docVar;
        docVar.setGravity(80);
        pncVar3.M0.setOnViewsUpdated(new anc(pncVar3, b3));
        kncVar.addView(pncVar3.M0, dve.d(-1, 200.0f, 80, 16.0f, 0.0f, 16.0f, 0.0f));
        aqc aqcVar = new aqc(activity, 3, mmcVar, true);
        aqcVar.q(true);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        aqcVar.L = alignment;
        aqcVar.d = -1L;
        aqcVar.r0 = new anc(pncVar3, b2);
        aqcVar.U = true;
        aqcVar.h = hm.L(320.0f);
        aqcVar.e = true;
        aqcVar.n(10.0f, 6.0f, 10.0f, 6.0f);
        aqcVar.r(8.0f);
        pncVar3.N0 = aqcVar;
        aqcVar.u(nd6.M0(2131743875, null));
        kncVar.addView(pncVar3.N0, dve.d(-2, -2.0f, 80, 19.0f, 0.0f, 19.0f, 0.0f));
        aqc aqcVar2 = new aqc(activity, 1, mmcVar, false);
        aqcVar2.q(true);
        aqcVar2.L = alignment;
        aqcVar2.d = 4000L;
        aqcVar2.U = true;
        aqcVar2.h = hm.L(320.0f);
        aqcVar2.e = true;
        aqcVar2.n(10.0f, 6.0f, 10.0f, 6.0f);
        aqcVar2.r(8.0f);
        pncVar3.O0 = aqcVar2;
        aqcVar2.u(nd6.M0(2131742922, null));
        kncVar.addView(pncVar3.O0, dve.d(-2, -2.0f, 1, 0.0f, 0.0f, 0.0f, 0.0f));
        pncVar3.y();
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            if (!pncVar3.U0) {
                TL_phone.PhoneCall phoneCall = sharedInstance.privateCall;
                pncVar3.U0 = phoneCall != null && phoneCall.video;
            }
            pncVar3.f();
        }
        incVar2.addView(kncVar);
        if (z) {
            pncVar3.F0 = 0.0f;
            pncVar3.I0 = true;
            VoIPService sharedInstance2 = VoIPService.getSharedInstance();
            if (sharedInstance2 != null && sharedInstance2.getVideoState(false) == 2) {
                pncVar3.d0.setStub(hoc.d().s);
                pncVar3.e0.setStub(hoc.d().r);
            }
            pncVar3.u0.setAlpha(0.0f);
            pncVar3.y();
            pncVar3.E0 = true;
            hoc.T = true;
            if (hoc.V != null) {
                hoc.U.getClass();
                throw null;
            }
            pncVar3.L0.d();
            hm.d3(new anc(pncVar3, (byte) 11), 32L);
        } else {
            pncVar3.F0 = 1.0f;
            pncVar3.x();
        }
        ioc.c();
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
        float f7 = hoc.d().d.x + hoc.d().F;
        float f8 = hoc.d().d.y + hoc.d().G;
        final float x = this.Z.getX();
        final float y = this.Z.getY();
        final float scaleX = this.Z.getScaleX();
        hoc.U.getClass();
        final float measuredWidth2 = f7 - ((this.d0.getMeasuredWidth() - (this.d0.getMeasuredWidth() * 0.25f)) / 2.0f);
        final float measuredHeight2 = f8 - ((this.d0.getMeasuredHeight() - (this.d0.getMeasuredHeight() * 0.25f)) / 2.0f);
        boolean z4 = this.m0;
        wmc wmcVar = this.Z;
        final float f9 = 0.0f;
        if (z4) {
            int measuredWidth3 = wmcVar.getMeasuredWidth();
            if (!this.n0 || measuredWidth3 == 0) {
                c = 0;
                f5 = 0.0f;
                measuredWidth = 1.0f;
                f6 = 1.0f;
                z3 = false;
            } else {
                f5 = (this.u0.getMeasuredWidth() / measuredWidth3) * 0.25f * 0.4f;
                c = 0;
                measuredWidth = bq1.v(hoc.d().f, 0.25f, 0.4f, (hoc.d().f * 0.25f) + (f7 - ((this.Z.getMeasuredWidth() - (this.Z.getMeasuredWidth() * f5)) / 2.0f))) - hm.L(4.0f);
                f6 = bq1.v(hoc.d().h, 0.25f, 0.4f, (hoc.d().h * 0.25f) + (f8 - ((this.Z.getMeasuredHeight() - (this.Z.getMeasuredHeight() * f5)) / 2.0f))) - hm.L(4.0f);
                z3 = true;
            }
            float f10 = f5;
            measuredHeight = f6;
            z2 = z3;
            f = f10;
        } else {
            c = 0;
            measuredWidth = f7 - ((wmcVar.getMeasuredWidth() - (this.Z.getMeasuredWidth() * 0.25f)) / 2.0f);
            measuredHeight = f8 - ((this.Z.getMeasuredHeight() - (this.Z.getMeasuredHeight() * 0.25f)) / 2.0f);
            f = 0.25f;
            z2 = true;
        }
        final float f11 = measuredWidth;
        final float L = this.m0 ? hm.L(4.0f) : 0.0f;
        final float L2 = (hm.L(4.0f) * 1.0f) / f;
        if (this.m0) {
            hoc.U.getClass();
        } else {
            f9 = 1.0f;
        }
        if (z) {
            if (z2) {
                this.Z.setScaleX(f);
                this.Z.setScaleY(f);
                this.Z.setTranslationX(f11);
                this.Z.setTranslationY(measuredHeight);
                this.Z.setCornerRadius(L2);
                this.Z.setAlpha(f9);
            }
            this.d0.setScaleX(0.25f);
            this.d0.setScaleY(0.25f);
            this.d0.setTranslationX(measuredWidth2);
            this.d0.setTranslationY(measuredHeight2);
            f2 = 0.25f;
            this.d0.setRoundCorners((hm.L(6.0f) * 1.0f) / 0.25f);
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
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: enc
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float f13 = 1.0f - floatValue;
                pnc pncVar = pnc.this;
                pncVar.F0 = f13;
                pncVar.x();
                if (z2) {
                    float f14 = (f * floatValue) + (scaleX * f13);
                    pncVar.Z.setScaleX(f14);
                    pncVar.Z.setScaleY(f14);
                    pncVar.Z.setTranslationX((f11 * floatValue) + (x * f13));
                    pncVar.Z.setTranslationY((measuredHeight * floatValue) + (y * f13));
                    pncVar.Z.setCornerRadius((L2 * floatValue) + (L * f13));
                    pncVar.Z.setAlpha((f9 * floatValue) + (1.0f * f13));
                }
                float f15 = (f12 * floatValue) + (1.0f * f13);
                pncVar.d0.setScaleX(f15);
                pncVar.d0.setScaleY(f15);
                float f16 = 0.0f * f13;
                float f17 = (measuredWidth2 * floatValue) + f16;
                float f18 = (measuredHeight2 * floatValue) + f16;
                pncVar.d0.setTranslationX(f17);
                pncVar.d0.setTranslationY(f18);
                pncVar.d0.setRoundCorners(((hm.L(4.0f) * floatValue) * 1.0f) / f15);
                if (!pncVar.Z.Q) {
                    pncVar.e0.d(false, floatValue);
                }
                pncVar.u0.invalidate();
            }
        });
        return ofFloat;
    }

    public final void b() {
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().unregisterStateListener(this);
        }
        op7.e().n(this, op7.R4);
        op7.f(this.a).n(this, op7.P4);
        op7.e().n(this, op7.l4);
        op7.e().n(this, op7.D2);
        op7.e().n(this, op7.J5);
        uec uecVar = this.N;
        if (uecVar != null) {
            uecVar.dismiss();
            this.N = null;
        }
    }

    public final void c(boolean z) {
        ValueAnimator ofFloat;
        if (this.B0 && this.C0 != z && this.x0) {
            this.C0 = z;
            wpc wpcVar = this.x;
            byte b = 1;
            if (wpcVar.L && z != wpcVar.F) {
                wpcVar.F = z;
                float[] fArr = {1.0f, 0.0f};
                if (z) {
                    // fill-array-data instruction
                    fArr[0] = 0.0f;
                    fArr[1] = 1.0f;
                    ofFloat = ValueAnimator.ofFloat(fArr);
                } else {
                    ofFloat = ValueAnimator.ofFloat(fArr);
                }
                wpcVar.c = ofFloat;
                ofFloat.addUpdateListener(new vpc(wpcVar, b));
                wpcVar.c.setInterpolator(r53.f);
                wpcVar.c.setDuration(200L);
                wpcVar.c.start();
            }
            if (z) {
                int i = rha.b1;
                if (i < 2) {
                    rha.b1 = i + 2;
                    SharedPreferences.Editor edit = ye7.f1().edit();
                    edit.putInt("callEncryptionHintDisplayedCount", rha.b1);
                    edit.apply();
                }
                this.O0.f(true);
                hm.r(this.S0);
                this.R0 = false;
                if (this.E.getVisibility() == 0) {
                    this.E.animate().setStartDelay(0L).translationY(hm.L(48.0f)).scaleY(0.1f).scaleX(0.1f).alpha(0.0f).setDuration(200L).setInterpolator(r53.f).start();
                }
                this.P.animate().setListener(null).cancel();
                this.P.setVisibility(0);
                this.P.setAlpha(0.0f);
                this.P.setScaleX(0.3f);
                this.P.setScaleY(0.3f);
                this.P.animate().alpha(1.0f).scaleY(1.0f).scaleX(1.0f).setDuration(340L).setInterpolator(r53.g).start();
                ViewPropertyAnimator translationY = this.O.animate().scaleX(1.72f).scaleY(1.72f).translationY(hm.L(140.0f));
                r53 r53Var = r53.f;
                um8.t(translationY, r53Var, 400L);
                this.S.animate().setListener(null).cancel();
                this.S.setVisibility(0);
                this.S.setTranslationY(-hm.L(120.0f));
                this.S.setScaleX(0.7f);
                this.S.setScaleY(0.7f);
                this.S.setAlpha(0.0f);
                this.S.animate().alpha(1.0f).translationY(0.0f).scaleX(1.0f).scaleY(1.0f).setDuration(400L).setListener(new fnc(this, (byte) 3)).setInterpolator(r53Var).start();
            } else {
                if (this.E.getVisibility() == 0) {
                    this.E.animate().setStartDelay(50L).translationY(0.0f).scaleX(1.0f).scaleY(1.0f).alpha(1.0f).setDuration(250L).setInterpolator(r53.f).start();
                }
                this.P.animate().setListener(null).cancel();
                ViewPropertyAnimator duration = this.P.animate().alpha(0.0f).scaleY(0.3f).scaleX(0.3f).setDuration(230L);
                r53 r53Var2 = r53.f;
                duration.setInterpolator(r53Var2).setListener(new kg4(this.P)).start();
                this.O.animate().scaleX(1.0f).scaleY(1.0f).translationY(0.0f).setInterpolator(r53Var2).setDuration(280L).start();
                this.S.animate().setListener(null).cancel();
                this.S.animate().alpha(0.0f).scaleY(0.7f).scaleX(0.7f).translationY(-hm.L(120.0f)).setListener(new fnc(this, (byte) 4)).setDuration(250L).setInterpolator(r53Var2).start();
            }
            this.q0 = this.p0;
            y();
        }
    }

    public final void d() {
        this.u0.b();
    }

    @Override // kp7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == op7.P4) {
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
        if (i == op7.l4) {
            v(true);
            return;
        }
        if (i == op7.D2) {
            this.u0.b();
            return;
        }
        if (i == op7.R4) {
            this.E.setAmplitude(((Float) objArr[0]).floatValue() * 15.0f);
            return;
        }
        if (i == op7.J5) {
            boolean booleanValue = ((Boolean) objArr[0]).booleanValue();
            this.g0 = booleanValue;
            if (booleanValue) {
                this.E.b(true, true);
            }
        }
    }

    public final void e() {
        pnc pncVar;
        byte b = 0;
        if (this.g1) {
            this.g1 = false;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
            this.i1 = ofFloat;
            pncVar = this;
            ofFloat.addUpdateListener(new du4(pncVar, this.f1, this.Y0, this.Z0, (byte) 2));
            pncVar.i1.addListener(new fnc(pncVar, b));
            pncVar.i1.setDuration(350L);
            pncVar.i1.setInterpolator(r53.f);
            pncVar.i1.start();
        } else {
            pncVar = this;
        }
        pncVar.h1 = false;
        pncVar.a1 = false;
    }

    public final void f() {
        this.e0.d.b(VideoCapturerDevice.getEglBase().getEglBaseContext(), new gnc(this));
        this.d0.d.c(VideoCapturerDevice.getEglBase().getEglBaseContext(), new hnc(this), EglBase.CONFIG_PLAIN, new qnc());
        this.c0.b(VideoCapturerDevice.getEglBase().getEglBaseContext(), null);
    }

    public final void g() {
        if (this.G0 || this.E0) {
            return;
        }
        jnc jncVar = this.o0;
        if (jncVar != null) {
            jncVar.a(false, false);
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
                pnc pncVar = m1;
                hoc.f(pncVar.b, pncVar.a, pncVar.u0.getMeasuredWidth(), measuredHeight, 1);
                WindowInsets windowInsets = m1.r0;
                if (windowInsets != null) {
                    hoc.W = windowInsets.getSystemWindowInsetTop();
                    m1.r0.getSystemWindowInsetBottom();
                }
            }
            if (hoc.d() != null) {
                ViewPropertyAnimator duration = this.L.animate().alpha(0.0f).setDuration(150L);
                r53 r53Var = r53.f;
                duration.setInterpolator(r53Var).start();
                this.I.animate().alpha(0.0f).setDuration(150L).setInterpolator(r53Var).start();
                this.J.animate().alpha(0.0f).setDuration(150L).setInterpolator(r53Var).start();
                this.O.animate().alpha(0.0f).setDuration(150L).setInterpolator(r53Var).start();
                this.Y.animate().alpha(0.0f).setDuration(150L).setInterpolator(r53Var).start();
                this.j0.animate().alpha(0.0f).setDuration(350L).setInterpolator(r53Var).start();
                this.h0.animate().alpha(0.0f).setDuration(350L).setInterpolator(r53Var).start();
                this.i0.animate().alpha(0.0f).setDuration(350L).setInterpolator(r53Var).start();
                this.a0.animate().alpha(0.0f).setDuration(350L).setInterpolator(r53Var).start();
                this.M0.animate().alpha(0.0f).setDuration(350L).setInterpolator(r53Var).start();
                hoc.T = true;
                this.E0 = true;
                ValueAnimator a = a(false);
                this.L0.d();
                a.addListener(new fnc(this, b));
                a.setDuration(350L);
                a.setInterpolator(r53Var);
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
        this.n.c(R.drawable.calls_decline, -1, -1041108, 1.0f, true, nd6.M0(2131743031, null), false, false);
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
        final int L = hm.L(24.0f);
        final int L2 = hm.L(62.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: cnc
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator3) {
                float floatValue = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                pnc pncVar = pnc.this;
                pncVar.f0.setTranslationY(L2 * floatValue);
                int i = (int) (marginEnd - ((r0 + L) * floatValue));
                ViewGroup.MarginLayoutParams marginLayoutParams2 = marginLayoutParams;
                marginLayoutParams2.leftMargin = i;
                marginLayoutParams2.rightMargin = i;
                pncVar.f0.requestLayout();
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
        animatorSet.addListener(new gg8((Object) this, (Object) runnable, (byte) 22));
        animatorSet.start();
        hm.d3(new anc(this, (byte) 7), 133L);
    }

    public final void j(hqc hqcVar, VoIPService voIPService) {
        if (!this.n0) {
            hqcVar.d(2, false, false);
            hqcVar.setOnBtnClickedListener(null);
            hqcVar.setEnabled(false);
        } else {
            hqcVar.setEnabled(true);
            if (voIPService.isFrontFaceCamera()) {
                hqcVar.d(2, !voIPService.isSwitchingCamera(), false);
            } else {
                hqcVar.d(2, voIPService.isSwitchingCamera(), false);
            }
            hqcVar.setOnBtnClickedListener(new w68((Object) this, (Object) voIPService, (Object) hqcVar, (byte) 19));
        }
    }

    public final void k(hqc hqcVar, VoIPService voIPService, boolean z) {
        hqcVar.d(1, voIPService.isMicMute(), false);
        wmc wmcVar = this.Z;
        boolean isMicMute = voIPService.isMicMute();
        ValueAnimator valueAnimator = wmcVar.g0;
        if (z) {
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(wmcVar.L, isMicMute ? 1.0f : 0.0f);
            wmcVar.g0 = ofFloat;
            ofFloat.addUpdateListener(wmcVar.h0);
            wmcVar.g0.setDuration(150L);
            wmcVar.g0.start();
        } else {
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            wmcVar.L = isMicMute ? 1.0f : 0.0f;
            wmcVar.invalidate();
        }
        hqcVar.setOnBtnClickedListener(new zmc(this, (byte) 4));
    }

    public final void l(final hqc hqcVar, final VoIPService voIPService) {
        VoipAudioManager voipAudioManager = VoipAudioManager.get();
        final int i = 0;
        if (voIPService.isBluetoothOn()) {
            hqcVar.d(4, false, false);
            i = 2;
        } else if (voipAudioManager.isSpeakerphoneOn()) {
            hqcVar.d(5, true, false);
        } else {
            hqcVar.d(5, false, false);
            i = 1;
        }
        hqcVar.setEnabled(true);
        hqcVar.setOnBtnClickedListener(new fqc() { // from class: dnc
            @Override // fqc
            public final void c(gqc gqcVar) {
                if (VoIPService.getSharedInstance() != null) {
                    pnc pncVar = pnc.this;
                    hm.r(pncVar.S0);
                    pncVar.R0 = false;
                    VoIPService.getSharedInstance().toggleSpeakerphoneOrShowRouteSheet(pncVar.b, false, Integer.valueOf(i));
                    pncVar.l(hqcVar, voIPService);
                }
            }
        });
    }

    public final void m(hqc hqcVar, VoIPService voIPService, boolean z) {
        if (!((this.n0 || this.m0) ? true : voIPService.isVideoAvailable())) {
            hqcVar.d(3, true, false);
            hqcVar.setOnClickListener(null);
            hqcVar.setEnabled(false);
            return;
        }
        if (!this.n0) {
            hqcVar.d(3, true, z);
        } else if (voIPService.isScreencast()) {
            hqcVar.d(3, false, z);
        } else {
            hqcVar.d(3, false, z);
        }
        hqcVar.setOnBtnClickedListener(new zmc(this, (byte) 5));
        hqcVar.setEnabled(true);
    }

    public final void o(boolean z, boolean z2) {
        boolean z3 = (this.n0 || this.m0) ? false : true;
        wp5 wp5Var = this.E;
        byte b = 8;
        if (!z) {
            wp5Var.animate().setListener(null).cancel();
            this.E.setTranslationY(0.0f);
            this.E.setAlpha(1.0f);
            this.E.setScaleX(1.0f);
            this.E.setScaleY(1.0f);
            this.E.setVisibility(z3 ? 0 : 8);
        } else if (z3) {
            if (wp5Var.getTag() == null) {
                this.E.animate().setListener(null).cancel();
                this.E.setVisibility(0);
                if (!this.C0) {
                    wp5 wp5Var2 = this.E;
                    if (z2) {
                        wp5Var2.setAlpha(0.0f);
                        this.E.animate().alpha(1.0f).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(150L).setInterpolator(r53.f).start();
                    } else {
                        wp5Var2.setAlpha(0.0f);
                        this.E.setTranslationY(-hm.L(135.0f));
                        this.E.animate().alpha(1.0f).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(150L).setInterpolator(r53.f).start();
                    }
                } else if (z2) {
                    this.E.setAlpha(0.0f);
                    this.E.setTranslationY(hm.L(48.0f));
                    this.E.setScaleX(0.1f);
                    this.E.setScaleY(0.1f);
                }
            }
        } else if (wp5Var.getTag() != null) {
            this.E.animate().setListener(null).cancel();
            this.E.setTranslationY(0.0f);
            this.E.animate().alpha(0.0f).setDuration(150L).scaleX(0.1f).scaleY(0.1f).setInterpolator(r53.f).setListener(new fnc(this, b)).start();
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
        ioc.c();
        y();
    }

    @Override // org.telegram.messenger.voip.VoIPService.StateListener
    public final void onSignalBarsCountChanged(int i) {
        zpc zpcVar;
        if (i > 0) {
            this.j1 = true;
        }
        if (this.G == null || (zpcVar = this.w) == null) {
            return;
        }
        int i2 = zpcVar.W;
        if ((i2 == 2 || i2 == 3) && this.j1) {
            hm.d3(new rg7((Object) this, i, (byte) 26), 400L);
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
        d73 d73Var = new d73(0, null, this.b);
        boolean[] zArr = new boolean[3];
        d73Var.S = nd6.M0(2131743028, null);
        d73Var.U = charSequence;
        d73Var.m0 = nd6.M0(2131747526, null);
        d73Var.n0 = null;
        d73Var.show();
        for (int i = 0; i < 3; i++) {
            if (zArr[i] && (textView = (TextView) d73Var.c(-(i + 1))) != null) {
                asb.X(textView, brb.q7, d73Var.j1);
            }
        }
        d73Var.setCanceledOnTouchOutside(true);
        d73Var.setOnDismissListener(new pn8(this, (byte) 14));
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
        wmc wmcVar = this.Z;
        if (i != 0) {
            boolean z2 = (wmcVar.getTag() == null || ((Integer) this.Z.getTag()).intValue() == 0) ? false : z;
            wmc wmcVar2 = this.Z;
            if (!z) {
                wmcVar2.setVisibility(0);
            } else if (wmcVar2.getTag() != null && ((Integer) this.Z.getTag()).intValue() == 0) {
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
                animatorSet3.playTogether(ObjectAnimator.ofFloat(this.Z, (Property<wmc, Float>) View.ALPHA, 0.0f, 1.0f), ObjectAnimator.ofFloat(this.Z, (Property<wmc, Float>) View.SCALE_X, 0.7f, 1.0f), ObjectAnimator.ofFloat(this.Z, (Property<wmc, Float>) View.SCALE_Y, 0.7f, 1.0f));
                this.A0 = animatorSet3;
                animatorSet3.setDuration(150L).start();
            }
            if (this.Z.getTag() == null || ((Integer) this.Z.getTag()).intValue() != 2) {
                wmc wmcVar3 = this.Z;
                if (wmcVar3.E < 0.0f) {
                    wmcVar3.d(1.0f, 1.0f);
                    this.b0 = true;
                }
            }
            this.Z.c(i == 2, z2);
            this.b0 = i != 2;
        } else if (!z) {
            wmcVar.setVisibility(8);
        } else if (wmcVar.getTag() != null && ((Integer) this.Z.getTag()).intValue() != 0) {
            AnimatorSet animatorSet4 = this.A0;
            if (animatorSet4 != null) {
                animatorSet4.removeAllListeners();
                this.A0.cancel();
            }
            AnimatorSet animatorSet5 = new AnimatorSet();
            wmc wmcVar4 = this.Z;
            animatorSet5.playTogether(ObjectAnimator.ofFloat(wmcVar4, (Property<wmc, Float>) View.ALPHA, wmcVar4.getAlpha(), 0.0f));
            if (this.Z.getTag() != null && ((Integer) this.Z.getTag()).intValue() == 2) {
                wmc wmcVar5 = this.Z;
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(wmcVar5, (Property<wmc, Float>) View.SCALE_X, wmcVar5.getScaleX(), 0.7f);
                wmc wmcVar6 = this.Z;
                animatorSet5.playTogether(ofFloat, ObjectAnimator.ofFloat(wmcVar6, (Property<wmc, Float>) View.SCALE_Y, wmcVar6.getScaleX(), 0.7f));
            }
            this.A0 = animatorSet5;
            animatorSet5.addListener(new fnc(this, (byte) 7));
            this.A0.setDuration(250L).setInterpolator(r53.f);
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
        w1c w1cVar = this.Q0;
        if (z) {
            if (!z2) {
                this.N0.f(true);
                this.O0.f(true);
                ViewPropertyAnimator translationY = this.F.animate().alpha(1.0f).setDuration(150L).translationY(0.0f);
                r53 r53Var = r53.f;
                translationY.setInterpolator(r53Var).start();
                this.G.animate().alpha(1.0f).setDuration(150L).translationY(0.0f).setInterpolator(r53Var).start();
                this.L.animate().alpha(1.0f).translationY(0.0f).setDuration(150L).setInterpolator(r53Var).start();
                this.I.animate().alpha(1.0f).translationY(0.0f).setDuration(150L).setInterpolator(r53Var).start();
                this.J.animate().alpha(1.0f).translationY(0.0f).setDuration(150L).setInterpolator(r53Var).start();
                this.O.animate().alpha(1.0f).translationY(0.0f).setDuration(150L).setInterpolator(r53Var).start();
                this.j0.animate().alpha(1.0f).translationY(0.0f).setDuration(150L).setInterpolator(r53Var).start();
                this.h0.animate().alpha(1.0f).setDuration(150L).setInterpolator(r53Var).start();
                this.i0.animate().alpha(1.0f).setDuration(150L).setInterpolator(r53Var).start();
                ValueAnimator ofFloat = ValueAnimator.ofFloat(this.y0, 1.0f);
                this.P0 = ofFloat;
                ofFloat.addUpdateListener(w1cVar);
                this.P0.setDuration(150L).setInterpolator(r53Var);
                this.P0.start();
                this.j0.setEnabled(true);
            }
        } else if (z2) {
            ViewPropertyAnimator duration = this.L.animate().alpha(0.0f).translationY(-hm.L(10.0f)).setDuration(150L);
            r53 r53Var2 = r53.f;
            duration.setInterpolator(r53Var2).start();
            this.I.animate().alpha(0.0f).translationY(-hm.L(10.0f)).setDuration(150L).setInterpolator(r53Var2).start();
            this.J.animate().alpha(0.0f).translationY(-hm.L(10.0f)).setDuration(150L).setInterpolator(r53Var2).start();
            this.O.animate().alpha(0.0f).translationY(-hm.L(10.0f)).setDuration(150L).setInterpolator(r53Var2).start();
            this.F.animate().alpha(0.0f).setDuration(150L).translationY(-hm.L(10.0f)).setInterpolator(r53Var2).start();
            this.G.animate().alpha(0.0f).setDuration(150L).translationY(-hm.L(10.0f)).setInterpolator(r53Var2).start();
            this.j0.animate().alpha(0.0f).translationY(hm.L(10.0f)).setDuration(150L).setInterpolator(r53Var2).start();
            this.h0.animate().alpha(0.0f).setDuration(150L).setInterpolator(r53Var2).start();
            this.i0.animate().alpha(0.0f).setDuration(150L).setInterpolator(r53Var2).start();
            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(this.y0, 0.0f);
            this.P0 = ofFloat2;
            ofFloat2.addUpdateListener(w1cVar);
            this.P0.setDuration(150L).setInterpolator(r53Var2);
            this.P0.start();
            hm.r(this.S0);
            this.R0 = false;
            this.j0.setEnabled(false);
            this.O0.f(true);
            i = op7.f2;
            this.x0 = z;
            inc incVar = this.u0;
            if (z) {
                incVar.setSystemUiVisibility(incVar.getSystemUiVisibility() | 4);
            } else {
                incVar.setSystemUiVisibility(incVar.getSystemUiVisibility() & (-5));
            }
            this.M0.animate().translationY((-hm.L(16.0f)) - (this.x0 ? hm.L(80.0f) : 0)).setDuration(150L).setStartDelay(i).setInterpolator(r53.f).start();
        }
        i = 0;
        this.x0 = z;
        inc incVar2 = this.u0;
        if (z) {
        }
        this.M0.animate().translationY((-hm.L(16.0f)) - (this.x0 ? hm.L(80.0f) : 0)).setDuration(150L).setStartDelay(i).setInterpolator(r53.f).start();
    }

    public final void s() {
        if (VoIPService.getSharedInstance() != null) {
            anc ancVar = this.S0;
            hm.r(ancVar);
            this.R0 = false;
            if (this.z0 && this.x0) {
                hm.d3(ancVar, 3000L);
                this.R0 = true;
            }
        }
    }

    public final void t() {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            if (this.w0.isTouchExplorationEnabled()) {
                this.s.announceForAccessibility(!this.n0 ? nd6.M0(2131754727, null) : nd6.M0(2131754728, null));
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
                jnc jncVar = new jnc(this, this.s.getContext(), r0[0], r0[1]);
                this.o0 = jncVar;
                WindowInsets windowInsets = this.r0;
                if (windowInsets != null) {
                    jncVar.setBottomPadding(windowInsets.getSystemWindowInsetBottom());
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
                r53 r53Var = r53.f;
                transitionSet.addTransition(duration.setInterpolator(r53Var)).addTransition(new ChangeBounds().setDuration(250L).setInterpolator(r53Var));
                transitionSet.excludeChildren(npc.class, true);
                transitionSet.excludeChildren(hqc.class, true);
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
                this.n.c(R.drawable.calls_decline, -1, -1041108, 1.0f, true, nd6.M0(2131743031, null), false, z);
                this.n.setOnClickListener(new bnc(this, null == true ? 1 : 0));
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
    /* JADX WARN: Type inference failed for: r0v17, types: [df0] */
    /* JADX WARN: Type inference failed for: r0v18, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r0v19 */
    /* JADX WARN: Type inference failed for: r0v20, types: [wm] */
    /* JADX WARN: Type inference failed for: r0v35 */
    /* JADX WARN: Type inference failed for: r2v19, types: [df0] */
    /* JADX WARN: Type inference failed for: r2v20, types: [df0] */
    /* JADX WARN: Type inference failed for: r2v3, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r2v5, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r2v6, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r2v7, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r2v8, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r2v9, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r3v12, types: [int] */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v25 */
    /* JADX WARN: Type inference failed for: r6v0, types: [df0[]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void v(boolean z) {
        VoIPService sharedInstance;
        byte[] bArr;
        ?? r6;
        Drawable[] drawableArr;
        boolean z2;
        nm nmVar;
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
            fd4.g(e, false);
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
                uw3.k(emojifyForCall[i2]);
                qw3 g = uw3.g(emojifyForCall[i2]);
                if (g != null) {
                    g.setBounds(z3 ? 1 : 0, z3 ? 1 : 0, hm.L(40.0f), hm.L(40.0f));
                    g.b();
                    int[] iArr = new int[1];
                    TextPaint textPaint = new TextPaint(1);
                    textPaint.setTextSize(hm.L(28.0f));
                    CharSequence m = uw3.m(emojifyForCall[i2], textPaint.getFontMetricsInt(), z3, iArr, z3 ? 1 : 0);
                    boolean z4 = m instanceof Spannable;
                    int i3 = this.a;
                    if (z4) {
                        Spannable spannable = (Spannable) m;
                        rw3[] rw3VarArr = (rw3[]) spannable.getSpans(z3 ? 1 : 0, spannable.length(), rw3.class);
                        hn[] hnVarArr = (hn[]) spannable.getSpans(z3 ? 1 : 0, spannable.length(), hn.class);
                        if (rw3VarArr != null) {
                            if ((iArr[z3 ? 1 : 0] - rw3VarArr.length) - (hnVarArr == null ? z3 ? 1 : 0 : hnVarArr.length) <= 0) {
                                int length = rw3VarArr.length;
                                int i4 = z3 ? 1 : 0;
                                ?? r3 = z3;
                                while (i4 < length) {
                                    rw3 rw3Var = rw3VarArr[i4];
                                    TLRPC.TL_inputStickerSetShortName tL_inputStickerSetShortName = new TLRPC.TL_inputStickerSetShortName();
                                    tL_inputStickerSetShortName.short_name = "StaticEmoji";
                                    TLRPC.TL_messages_stickerSet m0 = iu6.d0(i3).m0(tL_inputStickerSetShortName, Integer.valueOf((int) r3), false, true, new kk9(this, (byte) 24));
                                    if (m0 != null) {
                                        String replace = rw3Var.d.replace("️", "");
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
                                            if (TextUtils.equals(s67.V(document, null, null).replace("️", ""), replace)) {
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
                            if ((drawable instanceof wm) && ((wm) drawable).h() == document.id) {
                                r0 = (wm) drawableArr[i2];
                            } else {
                                wm wmVar = new wm(21, i3, document);
                                drawableArr[i2] = wmVar;
                                r0 = wmVar;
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
                if (drawable2 instanceof qw3) {
                    z2 = ((qw3) drawable2).a();
                } else {
                    if ((drawable2 instanceof wm) && (nmVar = ((wm) drawable2).k) != null) {
                        Drawable drawable3 = nmVar.b0;
                        if (!(drawable3 instanceof qw3) || ((qw3) drawable3).a()) {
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
                            um8.t(r6[i8].animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f), r53.k, 250L);
                        }
                    }
                }
                this.O0.postDelayed(new anc(this, (byte) 9), 1000L);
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
        d51 d51Var = this.L;
        if (i2 != i) {
            hm.L3(d51Var, i);
        } else {
            d51Var.setImageResource(i);
        }
        this.K = i;
    }

    public final void x() {
        this.k0.setColor(co2.p(-16777216, (int) (this.y0 * 102.0f * this.F0)));
        this.l0.setColor(co2.p(-16777216, (int) (127.5f * this.F0)));
        knc kncVar = this.s;
        if (kncVar != null) {
            kncVar.invalidate();
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:129:0x083a  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0914  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0968  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0643  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0a0d  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x0a52  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x0a73  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x0b36  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x0b87  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x0b7f  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x0aad  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x0ad1  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x0af0  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x0ac5  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x0a7f  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x0bd4  */
    /* JADX WARN: Removed duplicated region for block: B:282:0x0bf2  */
    /* JADX WARN: Removed duplicated region for block: B:290:0x0cb9  */
    /* JADX WARN: Removed duplicated region for block: B:305:0x0d30  */
    /* JADX WARN: Removed duplicated region for block: B:310:0x0d4b A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:315:0x0d56  */
    /* JADX WARN: Removed duplicated region for block: B:318:0x0d5d  */
    /* JADX WARN: Removed duplicated region for block: B:323:0x0d8a  */
    /* JADX WARN: Removed duplicated region for block: B:326:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:327:0x0d6f  */
    /* JADX WARN: Removed duplicated region for block: B:333:0x0c69  */
    /* JADX WARN: Removed duplicated region for block: B:337:0x0be7  */
    /* JADX WARN: Removed duplicated region for block: B:345:0x09de  */
    /* JADX WARN: Removed duplicated region for block: B:358:0x08c7  */
    /* JADX WARN: Removed duplicated region for block: B:381:0x07bd  */
    /* JADX WARN: Removed duplicated region for block: B:383:0x0747  */
    /* JADX WARN: Removed duplicated region for block: B:394:0x072e  */
    /* JADX WARN: Removed duplicated region for block: B:403:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x072c  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x073b  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x07b6  */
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
        int L;
        boolean z5;
        int i2;
        boolean z6;
        int childsHight;
        wmc wmcVar;
        wmc wmcVar2;
        boolean z7;
        boolean z8;
        boolean z9;
        kpc kpcVar;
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
        r53 r53Var;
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
        TLRPC.User user = this.d;
        int i6 = 2;
        if (i5 == 1 || i5 == 2) {
            this.G.b(nd6.M0(2131743039, null), true, z15);
        } else {
            if (i5 != 3) {
                if (i5 == 4) {
                    this.G.b(nd6.M0(2131743028, null), false, z15);
                    VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                    String lastError = sharedInstance2 != null ? sharedInstance2.getLastError() : Instance.ERROR_UNKNOWN;
                    if (TextUtils.equals(lastError, Instance.ERROR_UNKNOWN)) {
                        hm.d3(new anc(this, (byte) 2), 1000L);
                    } else if (TextUtils.equals(lastError, Instance.ERROR_INCOMPATIBLE)) {
                        p(hm.S2(nd6.a0("VoipPeerIncompatible", null, 2131742883, rw2.m(0, user.first_name, user.last_name))));
                    } else if (TextUtils.equals(lastError, Instance.ERROR_PEER_OUTDATED)) {
                        if (this.U0) {
                            String a0 = nd6.a0("VoipPeerVideoOutdated", null, 2131742881, nec.k(user, true));
                            boolean[] zArr = new boolean[1];
                            d73 d73Var = new d73(0, null, this.b);
                            boolean[] zArr2 = new boolean[3];
                            d73Var.S = nd6.M0(2131743028, null);
                            d73Var.U = hm.S2(a0);
                            String M0 = nd6.M0(2131752538, null);
                            zmc zmcVar = new zmc(this, (byte) 1);
                            d73Var.o0 = M0;
                            d73Var.p0 = zmcVar;
                            String M02 = nd6.M0(2131742880, null);
                            sz9 sz9Var = new sz9(this, zArr, (byte) 22);
                            d73Var.m0 = M02;
                            d73Var.n0 = sz9Var;
                            d73Var.show();
                            for (int i7 = 0; i7 < 3; i7++) {
                                if (zArr2[i7] && (textView = (TextView) d73Var.c(-(i7 + 1))) != null) {
                                    asb.X(textView, brb.q7, d73Var.j1);
                                }
                            }
                            d73Var.setCanceledOnTouchOutside(true);
                            d73Var.setOnDismissListener(new hg(this, zArr, (byte) 17));
                        } else {
                            p(hm.S2(nd6.a0("VoipPeerOutdated", null, 2131742882, nec.k(user, true))));
                        }
                    } else if (TextUtils.equals(lastError, Instance.ERROR_PRIVACY)) {
                        p(hm.S2(nd6.a0(null, null, 2131752555, rw2.m(0, user.first_name, user.last_name))));
                        jk.i0(this.b, this.a, user.id);
                    } else if (TextUtils.equals(lastError, Instance.ERROR_AUDIO_IO)) {
                        p("Error initializing audio hardware");
                    } else if (TextUtils.equals(lastError, Instance.ERROR_LOCALIZED)) {
                        this.u0.b();
                    } else if (TextUtils.equals(lastError, Instance.ERROR_CONNECTION_SERVICE)) {
                        p(nd6.M0(2131743030, null));
                    } else {
                        hm.d3(new anc(this, (byte) 1), 1000L);
                    }
                } else if (i5 != 5) {
                    switch (i5) {
                        case 11:
                            boolean z16 = sharedInstance != null && sharedInstance.hasRate();
                            this.e0.c();
                            if (!z16 || this.G0) {
                                hm.d3(new anc(this, (byte) 0), 200L);
                                break;
                            } else {
                                if (this.x0) {
                                    int[] iArr = new int[2];
                                    int i8 = hm.q.x;
                                    this.n.getLocationOnScreen(iArr);
                                    int measuredWidth = ((i8 - iArr[0]) - ((this.n.getMeasuredWidth() - hm.L(52.0f)) / 2)) - hm.L(52.0f);
                                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.V.getLayoutParams();
                                    marginLayoutParams.rightMargin = measuredWidth;
                                    marginLayoutParams.leftMargin = measuredWidth;
                                    this.V.setTranslationY(iArr[1]);
                                    this.V.setAlpha(1.0f);
                                    this.V.setLayoutParams(marginLayoutParams);
                                    this.j0.animate().alpha(0.0f).setDuration(80L).start();
                                    hm.d3(new xmc((Object) this, (Object) sharedInstance, (byte) 0), 2L);
                                    b = 0;
                                } else {
                                    this.j0.setVisibility(8);
                                    FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.V.getLayoutParams();
                                    layoutParams.rightMargin = hm.L(18.0f);
                                    layoutParams.leftMargin = hm.L(18.0f);
                                    int L2 = hm.L(36.0f);
                                    layoutParams.bottomMargin = L2;
                                    WindowInsets windowInsets = this.r0;
                                    if (windowInsets != null) {
                                        layoutParams.bottomMargin = windowInsets.getSystemWindowInsetBottom() + L2;
                                    }
                                    layoutParams.gravity = 80;
                                    this.V.setLayoutParams(layoutParams);
                                    this.V.animate().alpha(1.0f).setDuration(250L).start();
                                    b = 0;
                                    this.V.a(new ymc(this, sharedInstance, b), false);
                                }
                                this.R.setVisibility(b);
                                jp0 jp0Var = this.R;
                                zmc zmcVar2 = new zmc(this, b);
                                f59[] f59VarArr = (f59[]) jp0Var.d;
                                jp0Var.e = zmcVar2;
                                su suVar = (su) jp0Var.c;
                                suVar.setVisibility(b);
                                ((FrameLayout) jp0Var.b).setVisibility(b);
                                AnimatorSet animatorSet = new AnimatorSet();
                                Property property = View.ALPHA;
                                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(suVar, (Property<su, Float>) property, 0.0f, 1.0f);
                                Property property2 = View.SCALE_X;
                                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(suVar, (Property<su, Float>) property2, 0.7f, 1.0f);
                                Property property3 = View.SCALE_Y;
                                ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(suVar, (Property<su, Float>) property3, 0.7f, 1.0f);
                                float f4 = 0.0f;
                                Property property4 = View.TRANSLATION_Y;
                                animatorSet.playTogether(ofFloat, ofFloat2, ofFloat3, ObjectAnimator.ofFloat(suVar, (Property<su, Float>) property4, hm.L(24.0f), 0.0f));
                                animatorSet.setInterpolator(r53.f);
                                animatorSet.setDuration(250L);
                                int i9 = 0;
                                while (i9 < f59VarArr.length) {
                                    AnimatorSet animatorSet2 = new AnimatorSet();
                                    f59VarArr[i9].setAlpha(f4);
                                    float[] fArr = new float[i6];
                                    // fill-array-data instruction
                                    fArr[0] = 0.0f;
                                    fArr[1] = 1.0f;
                                    ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(f59VarArr[i9], (Property<f59, Float>) property, fArr);
                                    float[] fArr2 = new float[i6];
                                    // fill-array-data instruction
                                    fArr2[0] = 0.3f;
                                    fArr2[1] = 1.0f;
                                    ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(f59VarArr[i9], (Property<f59, Float>) property2, fArr2);
                                    AnimatorSet animatorSet3 = animatorSet;
                                    float[] fArr3 = new float[i6];
                                    // fill-array-data instruction
                                    fArr3[0] = 0.3f;
                                    fArr3[1] = 1.0f;
                                    ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat(f59VarArr[i9], (Property<f59, Float>) property3, fArr3);
                                    f59 f59Var = f59VarArr[i9];
                                    Property property5 = property3;
                                    float[] fArr4 = new float[i6];
                                    fArr4[0] = hm.L(30.0f);
                                    fArr4[1] = 0.0f;
                                    ObjectAnimator ofFloat7 = ObjectAnimator.ofFloat(f59Var, (Property<f59, Float>) property4, fArr4);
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
                                    r53 r53Var2 = r53.f;
                                    duration.setInterpolator(r53Var2).setListener(new kg4(this.P)).start();
                                    this.O.animate().scaleX(1.0f).scaleY(1.0f).translationY(0.0f).setInterpolator(r53Var2).setDuration(250L).start();
                                    this.S.animate().alpha(0.0f).scaleY(0.7f).scaleX(0.7f).translationY(-hm.L(120.0f)).setListener(new kg4(this.P)).setDuration(250L).setInterpolator(r53Var2).start();
                                }
                                for (df0 df0Var : this.W) {
                                    df0Var.animate().alpha(0.0f).scaleX(0.0f).scaleY(0.0f).setInterpolator(r53.f).setDuration(250L).start();
                                }
                                this.F.animate().alpha(0.0f).setDuration(70L).setListener(new fnc(this, (byte) 5)).start();
                                ViewPropertyAnimator alpha = this.L.animate().alpha(0.0f);
                                r53 r53Var3 = r53.f;
                                um8.t(alpha, r53Var3, 250L);
                                this.L.setVisibility(8);
                                this.G.d(false, true);
                                this.G.c(false);
                                lpc lpcVar = this.G.d;
                                lpcVar.n = true;
                                lpcVar.invalidate();
                                wp5 wp5Var = this.E;
                                wp5Var.setShowWaves(false);
                                AnimatorSet animatorSet4 = wp5Var.c;
                                if (animatorSet4 != null) {
                                    animatorSet4.cancel();
                                }
                                AnimatorSet animatorSet5 = new AnimatorSet();
                                wp5Var.c = animatorSet5;
                                Property property6 = View.ALPHA;
                                float[] fArr5 = new float[i11];
                                fArr5[0] = wp5Var.getAlpha();
                                fArr5[1] = 1.0f;
                                ObjectAnimator ofFloat8 = ObjectAnimator.ofFloat(wp5Var, (Property<wp5, Float>) property6, fArr5);
                                Property property7 = View.TRANSLATION_Y;
                                float[] fArr6 = new float[i11];
                                fArr6[0] = wp5Var.getTranslationY();
                                fArr6[1] = -hm.L(24.0f);
                                ObjectAnimator ofFloat9 = ObjectAnimator.ofFloat(wp5Var, (Property<wp5, Float>) property7, fArr6);
                                Property property8 = View.SCALE_X;
                                float[] fArr7 = new float[3];
                                fArr7[0] = wp5Var.getScaleX();
                                fArr7[1] = 0.9f;
                                fArr7[i11] = 1.0f;
                                ObjectAnimator ofFloat10 = ObjectAnimator.ofFloat(wp5Var, (Property<wp5, Float>) property8, fArr7);
                                Property property9 = View.SCALE_Y;
                                float[] fArr8 = new float[3];
                                fArr8[0] = wp5Var.getScaleY();
                                fArr8[1] = 0.9f;
                                fArr8[i11] = 1.0f;
                                ObjectAnimator ofFloat11 = ObjectAnimator.ofFloat(wp5Var, (Property<wp5, Float>) property9, fArr8);
                                Animator[] animatorArr2 = new Animator[4];
                                animatorArr2[0] = ofFloat8;
                                animatorArr2[1] = ofFloat9;
                                animatorArr2[i11] = ofFloat10;
                                animatorArr2[3] = ofFloat11;
                                animatorSet5.playTogether(animatorArr2);
                                wp5Var.c.setInterpolator(r53Var3);
                                wp5Var.c.setDuration(300L);
                                wp5Var.c.setStartDelay(250L);
                                wp5Var.c.start();
                                u(true);
                                this.n.setVisibility(4);
                                this.a0.setAlpha(0.0f);
                                this.a0.setVisibility(8);
                                this.Z.setAlpha(0.0f);
                                this.Z.setVisibility(8);
                                jnc jncVar = this.o0;
                                if (jncVar != null) {
                                    jncVar.a(false, false);
                                }
                                this.M0.animate().alpha(0.0f).setDuration(250L).start();
                                break;
                            }
                            break;
                        case 12:
                            if (this.q0 != 12) {
                                this.G.b(nd6.M0(2131743029, null), true, z15);
                                break;
                            }
                            break;
                        case 13:
                            this.G.b(nd6.M0(2131742838, null), true, z15);
                            break;
                        case 14:
                            this.G.b(nd6.M0(2131742866, null), true, z15);
                            break;
                        case 15:
                            this.f0.setRetryMod(false);
                            if (sharedState != null) {
                                if (sharedState.isConference()) {
                                    this.G.b(nd6.M0(2131742918, null), false, z15);
                                    this.f0.setTranslationY(0.0f);
                                } else if (sharedState.isCallingVideo()) {
                                    this.G.b(nd6.M0(2131742917, null), false, z15);
                                    this.f0.setTranslationY(-hm.L(60.0f));
                                }
                                z = false;
                                z2 = false;
                                break;
                            }
                            this.G.b(nd6.M0(2131742920, null), false, z15);
                            this.f0.setTranslationY(0.0f);
                            z = false;
                            z2 = false;
                        case 16:
                            if (this.q0 != 16) {
                                this.G.b(nd6.M0(2131742865, null), true, z15);
                                break;
                            }
                            break;
                        case 17:
                            this.G.b(nd6.M0(2131743112, null), false, z15);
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
                        kpc kpcVar2 = this.d0;
                        if (z15) {
                            kpcVar2.animate().alpha(f3).setDuration(250L).start();
                        } else {
                            kpcVar2.animate().cancel();
                            this.d0.setAlpha(f3);
                        }
                        if (!this.d0.d.c.P && !this.I0) {
                            i = 0;
                            this.m0 = false;
                            if (!this.n0 || this.m0) {
                                this.w.setVisibility(4);
                            } else {
                                this.w.setVisibility(i);
                                kpc kpcVar3 = this.d0;
                                if (z15) {
                                    kpcVar3.animate().alpha(0.0f).setDuration(250L).start();
                                } else {
                                    kpcVar3.animate().cancel();
                                    this.d0.setAlpha(0.0f);
                                }
                            }
                            z3 = this.n0;
                            if (z3 || !this.m0) {
                                this.H0 = false;
                            }
                            z4 = (z3 || !this.H0 || hm.F1(this.b)) ? false : true;
                            o(z15, z17);
                            L = this.E.getTag() != null ? 0 : hm.L(135.0f) + hm.L(12.0f);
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
                                    this.f0.animate().setListener(new fnc(this, (byte) 9)).alpha(0.0f);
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
                                hm.d3(this.S0, 3000L);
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
                                this.M0.setTranslationY((-hm.L(16.0f)) - (this.x0 ? hm.L(80.0f) : 0));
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
                                this.M0.animate().translationY((-hm.L(16.0f)) - (this.x0 ? hm.L(80.0f) : 0)).setDuration(150L).setInterpolator(r53.f).start();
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
                                L += hm.L(24.0f);
                                layout = this.U.getLayout();
                                if (layout != null && (lineCount = layout.getLineCount()) > 2) {
                                    L = bq1.h(lineCount, 2, hm.L(20.0f), L);
                                }
                            }
                            if (this.p0 == 11 && !this.n0 && !this.m0) {
                                L -= hm.L(24.0f);
                            }
                            if (!this.n0 || this.m0) {
                                L -= hm.L(60.0f);
                            }
                            if (z15) {
                                z6 = z17;
                                this.Y.setTranslationY(L);
                            } else {
                                if (this.C0 && (this.n0 || this.m0)) {
                                    ViewPropertyAnimator duration2 = this.Y.animate().setStartDelay(0L).alpha(0.0f).setDuration(150L);
                                    r53 r53Var4 = r53.f;
                                    duration2.setInterpolator(r53Var4).start();
                                    r53Var = r53Var4;
                                    z6 = z17;
                                } else {
                                    z6 = z17;
                                    ViewPropertyAnimator duration3 = this.Y.animate().setStartDelay(250L).alpha(1.0f).setDuration(150L);
                                    r53Var = r53.f;
                                    duration3.setInterpolator(r53Var).start();
                                }
                                if (L != this.v0) {
                                    this.Y.animate().setStartDelay(this.p0 == 11 ? 250L : 0L).translationY(L).setDuration(200L).setInterpolator(r53Var).start();
                                }
                            }
                            this.v0 = L;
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
                                if (!this.l1 || (kpcVar = this.k1) == null) {
                                    if (z4) {
                                        videoSink = this.c0;
                                        sharedInstance.setSinks(videoSink2, videoSink);
                                        if (z15) {
                                            doc docVar = this.M0;
                                            docVar.f = false;
                                            if (!docVar.e && docVar.getParent() != null) {
                                                TransitionManager.beginDelayedTransition(docVar, docVar.d);
                                            }
                                        }
                                        isMicMute = sharedInstance.isMicMute();
                                        doc docVar2 = this.M0;
                                        if (isMicMute) {
                                            docVar2.c("self-muted");
                                        } else {
                                            docVar2.a(R.drawable.calls_mute_mini, nd6.M0(2131742906, null), "self-muted");
                                        }
                                        if ((!this.n0 || this.m0) && (((i3 = this.p0) == 3 || i3 == 5) && sharedInstance.getCallDuration() > 500)) {
                                            remoteAudioState = sharedInstance.getRemoteAudioState();
                                            doc docVar3 = this.M0;
                                            if (remoteAudioState != 0) {
                                                i4 = 1;
                                                docVar3.a(R.drawable.calls_mute_mini, nd6.a0("VoipUserMicrophoneIsOff", null, 2131742847, docVar3.b(nec.k(user, true))), "muted");
                                            } else {
                                                i4 = 1;
                                                docVar3.c("muted");
                                            }
                                            remoteVideoState = sharedInstance.getRemoteVideoState();
                                            doc docVar4 = this.M0;
                                            if (remoteVideoState != 0) {
                                                Object[] objArr = new Object[i4];
                                                objArr[0] = docVar4.b(nec.k(user, i4));
                                                docVar4.a(R.drawable.calls_camera_mini, nd6.a0("VoipUserCameraIsOff", null, 2131742848, objArr), MediaStreamTrack.VIDEO_TRACK_KIND);
                                            } else {
                                                docVar4.c(MediaStreamTrack.VIDEO_TRACK_KIND);
                                            }
                                        } else {
                                            int remoteAudioState2 = sharedInstance.getRemoteAudioState();
                                            doc docVar5 = this.M0;
                                            if (remoteAudioState2 == 0) {
                                                docVar5.a(R.drawable.calls_mute_mini, nd6.a0("VoipUserMicrophoneIsOff", null, 2131742847, docVar5.b(nec.k(user, true))), "muted");
                                            } else {
                                                docVar5.c("muted");
                                            }
                                            this.M0.c(MediaStreamTrack.VIDEO_TRACK_KIND);
                                        }
                                        if (this.M0.getChildCount() == 0 && this.m0 && (phoneCall = sharedInstance.privateCall) != null && !phoneCall.video) {
                                            sharedUIParams = sharedInstance.sharedUIParams;
                                            if (!sharedUIParams.tapToVideoTooltipWasShowed) {
                                                sharedUIParams.tapToVideoTooltipWasShowed = true;
                                                this.N0.setTranslationY(-((this.s.getMeasuredHeight() - this.j0.getY()) + hm.L(6.0f)));
                                                this.N0.p(0.0f, this.f.getX() + this.j0.getX() + hm.L(14.0f));
                                                this.N0.w();
                                                z10 = true;
                                                if (z15) {
                                                    doc docVar6 = this.M0;
                                                    if (docVar6.f) {
                                                        docVar6.e = z10;
                                                        z11 = false;
                                                        hm.d3(new boc(docVar6, null == true ? 1 : 0), 700L);
                                                    } else {
                                                        z11 = false;
                                                    }
                                                    docVar6.f = z11;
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
                                        kpcVar = this.d0;
                                    }
                                }
                                videoSink = kpcVar.d;
                                sharedInstance.setSinks(videoSink2, videoSink);
                                if (z15) {
                                }
                                isMicMute = sharedInstance.isMicMute();
                                doc docVar22 = this.M0;
                                if (isMicMute) {
                                }
                                if (this.n0) {
                                }
                                remoteAudioState = sharedInstance.getRemoteAudioState();
                                doc docVar32 = this.M0;
                                if (remoteAudioState != 0) {
                                }
                                remoteVideoState = sharedInstance.getRemoteVideoState();
                                doc docVar42 = this.M0;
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
                            wmcVar = this.a0;
                            if (wmcVar.getParent() == null && z15) {
                                wmcVar.U = childsHight;
                            } else {
                                wmcVar.U = childsHight;
                            }
                            wmcVar2 = this.Z;
                            if (wmcVar2.getParent() == null && z15) {
                                wmcVar2.U = childsHight;
                            } else {
                                wmcVar2.U = childsHight;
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
                            wmc wmcVar3 = this.a0;
                            if (z4) {
                                if (wmcVar3.getTag() != null) {
                                    this.a0.setIsActive(false);
                                    this.a0.animate().alpha(0.0f).scaleX(0.5f).scaleY(0.5f).setListener(new fnc(this, (byte) 6)).setDuration(150L).setInterpolator(r53.f).start();
                                    this.a0.setTag(null);
                                }
                            } else if (wmcVar3.getTag() == null) {
                                this.a0.setIsActive(z7);
                                if (this.a0.getVisibility() != 0) {
                                    this.a0.setVisibility(0);
                                    this.a0.setAlpha(0.0f);
                                    this.a0.setScaleX(0.5f);
                                    this.a0.setScaleY(0.5f);
                                }
                                this.a0.animate().setListener(null).cancel();
                                wmc wmcVar4 = this.a0;
                                wmcVar4.d0 = true;
                                wmcVar4.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).setInterpolator(r53.f).setStartDelay(150L).withEndAction(new anc(this, (byte) 3)).start();
                                this.a0.setTag(1);
                            }
                            this.Z.a();
                            this.a0.a();
                            w();
                            if (this.p0 == 3) {
                                wpc wpcVar = this.x;
                                if (wpcVar.L && !wpcVar.E) {
                                    wpcVar.E = true;
                                    int L3 = hm.L(12.0f);
                                    wpcVar.G = L3;
                                    ValueAnimator ofInt = ValueAnimator.ofInt(0, L3);
                                    wpcVar.c = ofInt;
                                    ofInt.addUpdateListener(new vpc(wpcVar, (byte) 0));
                                    wpcVar.c.setInterpolator(r53.g);
                                    wpcVar.c.setDuration(200L);
                                    wpcVar.c.start();
                                }
                                this.E.a();
                                int i14 = this.w.W;
                                if (i14 != 2 && i14 != 3) {
                                    int[] iArr2 = new int[2];
                                    this.E.getLocationOnScreen(iArr2);
                                    z8 = true;
                                    this.w.b(hm.L(106.0f) + iArr2[0], hm.L(106.0f) + iArr2[1], this.q0 != -1);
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
                                    anc ancVar = this.T0;
                                    hm.r(ancVar);
                                    if (this.p0 == 3) {
                                        hm.d3(ancVar, 10000L);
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
                            anc ancVar2 = this.T0;
                            hm.r(ancVar2);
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
                        hm.d3(this.S0, 3000L);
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
                        L += hm.L(24.0f);
                        layout = this.U.getLayout();
                        if (layout != null) {
                            L = bq1.h(lineCount, 2, hm.L(20.0f), L);
                        }
                    }
                    if (this.p0 == 11) {
                        L -= hm.L(24.0f);
                    }
                    if (!this.n0) {
                    }
                    L -= hm.L(60.0f);
                    if (z15) {
                    }
                    this.v0 = L;
                    if (sharedInstance == null) {
                    }
                    int i132 = this.p0;
                    this.D0 = i132 == 11 && i132 != 17 && ((this.n0 && !z20) || this.m0);
                    if (sharedInstance != null) {
                    }
                    childsHight = this.M0.getChildsHight();
                    wmcVar = this.a0;
                    if (wmcVar.getParent() == null) {
                    }
                    wmcVar.U = childsHight;
                    wmcVar2 = this.Z;
                    if (wmcVar2.getParent() == null) {
                    }
                    wmcVar2.U = childsHight;
                    this.Z.setUiVisible(this.x0);
                    this.a0.setUiVisible(this.x0);
                    if (this.n0) {
                    }
                    wmc wmcVar32 = this.a0;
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
                    anc ancVar22 = this.T0;
                    hm.r(ancVar22);
                    if (this.p0 == 3) {
                    }
                }
            }
            v(z15);
            if (this.p0 == 5) {
                z = this.s0;
                if (!z && this.q0 != 5) {
                    this.G.b(nd6.M0(2131743039, null), true, z15);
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

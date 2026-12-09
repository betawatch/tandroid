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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class etc implements VoIPService.StateListener, zu7 {
    public static etc m1;
    public AnimatorSet A0;
    public boolean B0;
    public boolean C0;
    public boolean D0;
    public ot5 E;
    public boolean E0;
    public TextView F;
    public float F0;
    public vuc G;
    public boolean G0;
    public dtc H;
    public boolean H0;
    public ImageView I;
    public boolean I0;
    public ImageView J;
    public boolean J0;
    public int K;
    public long K0;
    public m51 L;
    public int M;
    public rtc M0;
    public ikc N;
    public pvc N0;
    public bxb O;
    public pvc O0;
    public FrameLayout P;
    public ValueAnimator P0;
    public v8 Q;
    public rp0 R;
    public boolean R0;
    public h7 S;
    public TextView T;
    public ny0 U;
    public boolean U0;
    public d64 V;
    public float V0;
    public float W0;
    public float X0;
    public atc Y;
    public float Y0;
    public msc Z;
    public float Z0;
    public final int a;
    public msc a0;
    public boolean a1;
    public Activity b;
    public boolean b0;
    public float b1;
    public final TLRPC.User c;
    public pvb c0;
    public float c1;
    public final TLRPC.User d;
    public yuc d0;
    public int d1;
    public wvc e;
    public yuc e0;
    public int e1;
    public wvc f;
    public o4 f0;
    public boolean g0;
    public boolean g1;
    public wvc h;
    public View h0;
    public boolean h1;
    public View i0;
    public ValueAnimator i1;
    public csc j0;
    public boolean j1;
    public yuc k1;
    public boolean l1;
    public boolean m0;
    public btc n;
    public boolean n0;
    public ysc o0;
    public int p0;
    public int q0;
    public WindowInsets r0;
    public zsc s;
    public boolean s0;
    public float t0;
    public xsc u0;
    public int v0;
    public ovc w;
    public AccessibilityManager w0;
    public kvc x;
    public qvc y;
    public boolean z0;
    public final bsc r = new bsc();
    public final lf0[] W = new lf0[4];
    public final Drawable[] X = new Drawable[4];
    public final Paint k0 = new Paint();
    public final Paint l0 = new Paint();
    public boolean x0 = true;
    public float y0 = 1.0f;
    public final po L0 = new po((int[]) null);
    public final whb Q0 = new whb(this, 20);
    public final psc S0 = new psc(this, 12);
    public final psc T0 = new psc(this, 13);
    public float f1 = 1.0f;

    public etc(int i) {
        this.a = i;
        this.c = xi7.s1(i).X1(Long.valueOf(njc.h(i).e()));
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
        dv7.e().b(this, dv7.T4);
        dv7.f(i).b(this, dv7.R4);
        dv7.e().b(this, dv7.n4);
        dv7.e().b(this, dv7.F2);
        dv7.e().b(this, dv7.L5);
    }

    public static void h(int[] iArr, int i) {
        etc etcVar = m1;
        if (etcVar != null) {
            if (i == 101) {
                if (VoIPService.getSharedState() == null) {
                    etcVar.u0.b();
                    return;
                }
                if (iArr.length > 0 && iArr[0] == 0) {
                    etcVar.i(new mta((byte) 13));
                } else if (!etcVar.b.shouldShowRequestPermissionRationale("android.permission.RECORD_AUDIO")) {
                    if (VoIPService.getSharedState() != null) {
                        VoIPService.getSharedState().declineIncomingCall();
                    }
                    ptc.h(etcVar.b, new psc(etcVar, (byte) 4), i);
                    return;
                }
            }
            if (i == 102) {
                if (VoIPService.getSharedState() == null) {
                    etcVar.u0.b();
                } else {
                    if (iArr.length <= 0 || iArr[0] != 0) {
                        return;
                    }
                    etcVar.t();
                }
            }
        }
    }

    public static void n(Activity activity, int i) {
        int size;
        etc etcVar = m1;
        if (etcVar != null && etcVar.u0.getParent() == null) {
            etc etcVar2 = m1;
            if (etcVar2 != null) {
                etcVar2.d0.d.e();
                m1.e0.d.e();
                m1.c0.e();
                xsc xscVar = m1.u0;
                if (xscVar != null) {
                    xscVar.d();
                }
                m1.b();
            }
            m1 = null;
        }
        if (m1 != null || activity.isFinishing()) {
            return;
        }
        boolean z = vtc.d() != null;
        if (VoIPService.getSharedState() == null || VoIPService.getSharedState().getUser() == null) {
            return;
        }
        etc etcVar3 = new etc(i);
        etcVar3.b = activity;
        m1 = etcVar3;
        xsc xscVar2 = new xsc(activity, !z, etcVar3);
        m1.J0 = ((KeyguardManager) activity.getSystemService("keyguard")).inKeyguardRestrictedInputMode();
        ((PowerManager) activity.getSystemService("power")).isInteractive();
        m1.getClass();
        xscVar2.setLockOnScreen(m1.J0);
        etcVar3.u0 = xscVar2;
        osc oscVar = new osc(etcVar3, (byte) 3);
        WeakHashMap weakHashMap = aqc.a;
        spc.i(xscVar2, oscVar);
        ((WindowManager) activity.getSystemService("window")).addView(xscVar2, hvc.a());
        etcVar3.t0 = ViewConfiguration.get(activity).getScaledTouchSlop();
        etcVar3.w0 = (AccessibilityManager) activity.getSystemService(AccessibilityManager.class);
        zsc zscVar = new zsc(etcVar3, activity);
        zscVar.setClipToPadding(false);
        zscVar.setClipChildren(false);
        zscVar.setBackgroundColor(-16777216);
        etcVar3.x();
        etcVar3.s = zscVar;
        VoIPServiceState sharedState = VoIPService.getSharedState();
        boolean z2 = sharedState != null && sharedState.isConference();
        bsc bscVar = etcVar3.r;
        etcVar3.w = new ovc(activity, z2, bscVar);
        yuc yucVar = new yuc(activity, false, true, false, false);
        etcVar3.d0 = yucVar;
        RendererCommon.ScalingType scalingType = RendererCommon.ScalingType.SCALE_ASPECT_FIT;
        yucVar.d.setScalingType(scalingType);
        etcVar3.d0.d.setEnableHardwareScaler(true);
        etcVar3.d0.d.setRotateTextureWithScreen(true);
        etcVar3.d0.b0 = (byte) 1;
        zscVar.addView(etcVar3.w, k1f.c(-1.0f, -1));
        TLRPC.User user = etcVar3.d;
        kvc kvcVar = new kvc(activity, user, bscVar);
        etcVar3.x = kvcVar;
        zscVar.addView(kvcVar, k1f.c(-1.0f, -1));
        qvc qvcVar = new qvc(activity);
        byte b = 2;
        if (be6.e(512)) {
            int i2 = nwb.a;
            Calendar calendar = Calendar.getInstance();
            calendar.setTimeInMillis(System.currentTimeMillis());
            int i3 = calendar.get(2);
            int i4 = calendar.get(5);
            calendar.get(12);
            calendar.get(11);
            if ((i3 == 11 && i4 >= 24 && i4 <= 31) || (i3 == 0 && i4 == 1)) {
                qvcVar.a = new gwa(0);
            }
        }
        etcVar3.y = qvcVar;
        zscVar.addView(qvcVar, k1f.c(220.0f, -1));
        zscVar.addView(etcVar3.d0);
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        new gf0(orientation, new int[]{-14994098, -14328963}).f(oo6.E0(1), new myb(etcVar3, (byte) 1), 0L);
        msc mscVar = new msc(activity);
        etcVar3.Z = mscVar;
        mscVar.setDelegate(new osc(etcVar3, b));
        etcVar3.Z.d(1.0f, 1.0f);
        etcVar3.b0 = true;
        yuc yucVar2 = new yuc(activity, true, false);
        etcVar3.e0 = yucVar2;
        yucVar2.d.setIsCamera(true);
        etcVar3.e0.d.setUseCameraRotation(true);
        etcVar3.Z.setOnTapListener(new qsc(etcVar3, (byte) 1));
        etcVar3.e0.d.setMirror(true);
        etcVar3.Z.addView(etcVar3.e0);
        msc mscVar2 = new msc(activity);
        etcVar3.a0 = mscVar2;
        mscVar2.T = true;
        mscVar2.c(true, false);
        pvb pvbVar = new pvb(activity);
        etcVar3.c0 = pvbVar;
        pvbVar.setEnableHardwareScaler(true);
        etcVar3.c0.setIsCamera(false);
        etcVar3.c0.setFpsReduction(30.0f);
        etcVar3.c0.setScalingType(scalingType);
        etcVar3.a0.addView(etcVar3.c0, k1f.e(-1, -2, 17));
        etcVar3.a0.setOnTapListener(new qsc(etcVar3, b));
        etcVar3.a0.setVisibility(8);
        zscVar.addView(etcVar3.Z, k1f.c(-2.0f, -2));
        zscVar.addView(etcVar3.a0);
        View view = new View(activity);
        etcVar3.h0 = view;
        view.setBackground(new GradientDrawable(orientation, new int[]{0, vo2.o(-16777216, dv7.K1)}));
        zscVar.addView(etcVar3.h0, k1f.e(-1, dv7.p2, 80));
        View view2 = new View(activity);
        etcVar3.i0 = view2;
        view2.setBackground(new GradientDrawable(orientation, new int[]{vo2.o(-16777216, dv7.m1), 0}));
        zscVar.addView(etcVar3.i0, k1f.e(-1, dv7.p2, 48));
        bxb bxbVar = new bxb((byte) 23, activity, etcVar3);
        etcVar3.O = bxbVar;
        bxbVar.setOrientation(0);
        etcVar3.O.setPadding(0, 0, 0, bm.M(30.0f));
        etcVar3.O.setClipToPadding(false);
        etcVar3.O.setContentDescription(kh6.M0(2131742887, null));
        etcVar3.O.setOnClickListener(new qsc(etcVar3, (byte) 3));
        etcVar3.Q = new v8(activity, bscVar);
        FrameLayout frameLayout = new FrameLayout(activity);
        etcVar3.P = frameLayout;
        frameLayout.addView(etcVar3.Q, k1f.d(-2, -2.0f, 3, 0.0f, 16.0f, 0.0f, 0.0f));
        etcVar3.P.setVisibility(8);
        etcVar3.P.setOnClickListener(new qsc(etcVar3, (byte) 4));
        h7 h7Var = new h7(activity, bscVar);
        etcVar3.S = h7Var;
        h7Var.setOrientation(1);
        TextView textView = new TextView(activity);
        etcVar3.T = textView;
        textView.setText(kh6.M0(2131743076, null));
        etcVar3.T.setTextSize(1, 15.0f);
        etcVar3.T.setTypeface(bm.o());
        etcVar3.T.setTextColor(-1);
        etcVar3.T.setGravity(17);
        ny0 ny0Var = new ny0((byte) 9, activity, etcVar3);
        etcVar3.U = ny0Var;
        ny0Var.setTextSize(1, 15.0f);
        etcVar3.U.setTextColor(-1);
        etcVar3.U.setGravity(17);
        etcVar3.U.setText(kh6.a0("CallEmojiKeyTooltip", null, 2131752601, TextUtils.ellipsize(bkc.k(user, true), etcVar3.U.getPaint(), bm.M(300.0f), TextUtils.TruncateAt.END)));
        etcVar3.S.setVisibility(8);
        etcVar3.S.addView(etcVar3.T);
        etcVar3.S.addView(etcVar3.U, k1f.k(0.0f, 8.0f, 0.0f, 0.0f, -2, -2));
        etcVar3.S.setPadding(bm.M(18.0f), bm.M(80.0f), bm.M(18.0f), bm.M(18.0f));
        int i5 = 0;
        while (i5 < 4) {
            lf0 lf0Var = new lf0(activity);
            lf0[] lf0VarArr = etcVar3.W;
            lf0VarArr[i5] = lf0Var;
            lf0VarArr[i5].getImageReceiver().S0 = true;
            etcVar3.O.addView(lf0VarArr[i5], k1f.k(i5 == 0 ? 0.0f : 6.0f, 0.0f, 0.0f, 0.0f, 25, 25));
            i5++;
        }
        atc atcVar = new atc(etcVar3, activity);
        etcVar3.Y = atcVar;
        atcVar.setOrientation(1);
        etcVar3.Y.setFocusable(true);
        etcVar3.Y.setFocusableInTouchMode(true);
        etcVar3.E = new ot5(activity);
        zc0 zc0Var = new zc0((iwb) null);
        zc0Var.q(user);
        ot5 ot5Var = etcVar3.E;
        int i6 = etcVar3.a;
        ot5Var.b.n(ws5.m(i6, 0, user), null, zc0Var, user);
        etcVar3.E.setRoundRadius(bm.M(135.0f) / 2);
        TextView textView2 = new TextView(activity);
        etcVar3.F = textView2;
        textView2.setTextSize(1, 28.0f);
        etcVar3.F.setText(dy3.m(sx2.m(0, user.first_name, user.last_name), etcVar3.F.getPaint().getFontMetricsInt(), false, null, 0));
        etcVar3.F.setMaxLines(2);
        etcVar3.F.setEllipsize(TextUtils.TruncateAt.END);
        etcVar3.F.setTextColor(-1);
        etcVar3.F.setGravity(1);
        etcVar3.F.setImportantForAccessibility(2);
        etcVar3.Y.addView(etcVar3.F, k1f.t(-2, -2, 1, 8, 0, 8, 6));
        vuc vucVar = new vuc(activity);
        vucVar.a = new TextView[2];
        int i7 = 0;
        for (int i8 = 2; i7 < i8; i8 = 2) {
            vucVar.a[i7] = new TextView(activity);
            vucVar.a[i7].setTextSize(1, 15.0f);
            vucVar.a[i7].setTextColor(-1);
            vucVar.a[i7].setGravity(1);
            vucVar.addView(vucVar.a[i7]);
            i7++;
        }
        FrameLayout frameLayout2 = new FrameLayout(activity);
        vucVar.c = frameLayout2;
        fw8 fw8Var = new fw8(vucVar, activity, bscVar);
        fw8Var.setTextSize(1, 15.0f);
        fw8Var.setTextColor(-1);
        fw8Var.setGravity(1);
        fw8Var.setPadding(bm.M(12.0f), bm.M(2.0f), bm.M(12.0f), bm.M(2.0f));
        fw8Var.setText(kh6.M0(2131742802, null));
        frameLayout2.addView(fw8Var, k1f.d(-2, -2.0f, 1, 0.0f, 0.0f, 0.0f, 0.0f));
        frameLayout2.setVisibility(8);
        vucVar.addView(frameLayout2, k1f.d(-1, -2.0f, 0, 0.0f, 44.0f, 0.0f, 0.0f));
        TextView textView3 = new TextView(activity);
        vucVar.b = textView3;
        textView3.setTextSize(1, 15.0f);
        textView3.setTextColor(-1);
        textView3.setGravity(1);
        vucVar.addView(textView3, k1f.d(-1, -2.0f, 0, 0.0f, 22.0f, 0.0f, 0.0f));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(kh6.M0(2131742838, null));
        SpannableString spannableString = new SpannableString(".");
        spannableString.setSpan(new jsc(new View[]{textView3}), 0, 1, 33);
        spannableStringBuilder.append((CharSequence) spannableString);
        textView3.setText(spannableStringBuilder);
        textView3.setVisibility(8);
        zuc zucVar = new zuc(activity);
        vucVar.d = zucVar;
        vucVar.addView(zucVar, k1f.c(-2.0f, -1));
        etcVar3.G = vucVar;
        WeakHashMap weakHashMap2 = aqc.a;
        vucVar.setImportantForAccessibility(4);
        etcVar3.Y.addView(etcVar3.G, k1f.t(-2, -2, 1, 0, 0, 0, 6));
        if (sharedState != null && sharedState.getUser() != null && sharedState.isConference() && sharedState.getGroupCall() != null) {
            dtc dtcVar = new dtc(activity);
            etcVar3.H = dtcVar;
            long j = sharedState.getUser().id;
            ArrayList<TLRPC.GroupCallParticipant> groupParticipants = sharedState.getGroupParticipants();
            int i9 = sharedState.getGroupCall().participants_count;
            if (groupParticipants != null) {
                size = groupParticipants.size();
            } else if (i9 <= 0) {
                dtcVar.setVisibility(8);
                etcVar3.Y.addView(etcVar3.H, k1f.k(0.0f, 22.0f, 0.0f, 0.0f, -1, 30));
            } else {
                size = 0;
            }
            int max = Math.max(i9, size);
            int min = Math.min(3, groupParticipants == null ? 0 : groupParticipants.size());
            qd0 qd0Var = dtcVar.b;
            qd0Var.i(min);
            int i10 = 0;
            while (i10 < min) {
                qd0Var.j(i10, i6, xi7.s1(i6).b2(gi3.n(groupParticipants.get(i10).peer)));
                i10++;
                j = j;
            }
            long j2 = j;
            qd0Var.a(false, true);
            if (max == 1 && (groupParticipants == null || groupParticipants.size() == 0 || (groupParticipants.size() == 1 && gi3.n(groupParticipants.get(0).peer) == j2))) {
                dtcVar.setVisibility(8);
            } else {
                dtcVar.c = new dtb(kh6.H(',', "Participants", max), 14.0f, bm.o());
                dtcVar.setVisibility(0);
                dtcVar.invalidate();
            }
            etcVar3.Y.addView(etcVar3.H, k1f.k(0.0f, 22.0f, 0.0f, 0.0f, -1, 30));
        }
        etcVar3.Y.setClipChildren(false);
        etcVar3.Y.setClipToPadding(false);
        etcVar3.Y.setPadding(0, 0, 0, bm.M(15.0f));
        etcVar3.V = new d64(activity);
        etcVar3.R = new rp0(activity, bscVar);
        etcVar3.V.setAlpha(0.0f);
        etcVar3.R.setVisibility(8);
        zscVar.addView(etcVar3.E, k1f.d(dv7.h3, 204.0f, 1, 0.0f, 93.0f, 0.0f, 0.0f));
        zscVar.addView(etcVar3.Y, k1f.d(-1, -2.0f, 0, 0.0f, 135.0f, 0.0f, 0.0f));
        zscVar.addView(etcVar3.P, k1f.d(-2, -2.0f, 1, 0.0f, 0.0f, 0.0f, 0.0f));
        zscVar.addView(etcVar3.S, k1f.d(dv7.a5, -2.0f, 49, 0.0f, 118.0f, 0.0f, 0.0f));
        zscVar.addView(etcVar3.O, k1f.d(-2, -2.0f, 1, 0.0f, 0.0f, 0.0f, 0.0f));
        zscVar.addView(etcVar3.V, k1f.d(-1, 52.0f, 5, 0.0f, 0.0f, 0.0f, 0.0f));
        zscVar.addView(etcVar3.R, k1f.d(-1, -2.0f, 3, 0.0f, 380.0f, 0.0f, 0.0f));
        etcVar3.j0 = new csc(activity);
        etcVar3.e = new wvc(activity, bscVar);
        etcVar3.f = new wvc(activity, bscVar);
        etcVar3.h = new wvc(activity, bscVar);
        etcVar3.n = new btc(activity, 52.0f);
        etcVar3.e.setTranslationY(bm.M(100.0f));
        etcVar3.e.setScaleX(0.0f);
        etcVar3.e.setScaleY(0.0f);
        etcVar3.e.animate().setStartDelay(150L).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(250L).start();
        etcVar3.f.setTranslationY(bm.M(100.0f));
        etcVar3.f.setScaleX(0.0f);
        etcVar3.f.setScaleY(0.0f);
        etcVar3.f.animate().setStartDelay(166L).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(250L).start();
        etcVar3.h.setTranslationY(bm.M(100.0f));
        etcVar3.h.setScaleX(0.0f);
        etcVar3.h.setScaleY(0.0f);
        etcVar3.h.animate().setStartDelay(182L).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(250L).start();
        etcVar3.n.setTranslationY(bm.M(100.0f));
        etcVar3.n.setScaleX(0.0f);
        etcVar3.n.setScaleY(0.0f);
        etcVar3.n.animate().setStartDelay(198L).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(250L).start();
        etcVar3.j0.addView(etcVar3.e);
        etcVar3.j0.addView(etcVar3.f);
        etcVar3.j0.addView(etcVar3.h);
        etcVar3.j0.addView(etcVar3.n);
        o4 o4Var = new o4(activity);
        etcVar3.f0 = o4Var;
        o4Var.setListener(new ctc(etcVar3));
        etcVar3.f0.setScaleX(1.15f);
        etcVar3.f0.setScaleY(1.15f);
        zscVar.addView(etcVar3.j0, k1f.e(-1, -2, 80));
        float f = bm.R1() ? 100 : 27;
        zscVar.addView(etcVar3.f0, k1f.d(-1, 186.0f, 80, f, 0.0f, f, 0.0f));
        ImageView imageView = new ImageView(activity);
        etcVar3.J = imageView;
        imageView.setBackground(nwb.f0(vo2.o(-1, 76), 1, -1));
        etcVar3.J.setImageResource(R.drawable.msg_addcontact);
        etcVar3.J.setPadding(bm.M(16.0f), bm.M(16.0f), bm.M(16.0f), bm.M(16.0f));
        zscVar.addView(etcVar3.J, k1f.e(56, 56, 53));
        w7f.a(etcVar3.J);
        ImageView imageView2 = new ImageView(activity);
        etcVar3.I = imageView2;
        imageView2.setBackground(nwb.f0(vo2.o(-1, 76), 1, -1));
        etcVar3.I.setImageResource(R.drawable.msg_call_minimize_shadow);
        etcVar3.I.setPadding(bm.M(16.0f), bm.M(16.0f), bm.M(16.0f), bm.M(16.0f));
        etcVar3.I.setContentDescription(kh6.M0(2131753741, null));
        zscVar.addView(etcVar3.I, k1f.e(56, 56, 51));
        w7f.a(etcVar3.I);
        m51 m51Var = new m51((Context) activity, (byte) 5);
        etcVar3.L = m51Var;
        m51Var.setContentDescription(kh6.M0(2131742824, null));
        etcVar3.L.setBackground(nwb.f0(vo2.o(-1, 76), 1, -1));
        etcVar3.L.setPadding(bm.M(12.0f), bm.M(12.0f), bm.M(12.0f), bm.M(12.0f));
        zscVar.addView(etcVar3.L, k1f.d(56, 56.0f, 53, 0.0f, 56.0f, 0.0f, 0.0f));
        etcVar3.L.setAlpha(0.0f);
        etcVar3.L.setOnClickListener(new qsc(etcVar3, (byte) 5));
        byte b2 = 6;
        etcVar3.I.setOnClickListener(new qsc(etcVar3, b2));
        etcVar3.J.setOnClickListener(new ahb(etcVar3, activity, (byte) 18));
        if (etcVar3.u0.b) {
            etcVar3.I.setVisibility(8);
            etcVar3.J.setVisibility(8);
        }
        rtc rtcVar = new rtc(activity);
        rtcVar.a = new HashMap();
        rtcVar.b = new ArrayList();
        rtcVar.c = new ArrayList();
        TextPaint textPaint = new TextPaint();
        rtcVar.r = textPaint;
        rtcVar.setOrientation(1);
        rtcVar.n = bscVar;
        TransitionSet transitionSet = new TransitionSet();
        rtcVar.d = transitionSet;
        byte b3 = 5;
        transitionSet.addTransition(new Fade(2).setDuration(150L)).addTransition(new ChangeBounds().setDuration(200L)).addTransition(new j7(b3).setDuration(200L));
        transitionSet.setOrdering(0);
        textPaint.setTextSize(bm.M(14.0f));
        etcVar3.M0 = rtcVar;
        rtcVar.setGravity(80);
        etcVar3.M0.setOnViewsUpdated(new psc(etcVar3, b3));
        zscVar.addView(etcVar3.M0, k1f.d(-1, 200.0f, 80, 16.0f, 0.0f, 16.0f, 0.0f));
        pvc pvcVar = new pvc(activity, 3, bscVar, true);
        pvcVar.q(true);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        pvcVar.L = alignment;
        pvcVar.d = -1L;
        pvcVar.r0 = new psc(etcVar3, b2);
        pvcVar.U = true;
        pvcVar.h = bm.M(320.0f);
        pvcVar.e = true;
        pvcVar.n(10.0f, 6.0f, 10.0f, 6.0f);
        pvcVar.r(8.0f);
        etcVar3.N0 = pvcVar;
        pvcVar.u(kh6.M0(2131743840, null));
        zscVar.addView(etcVar3.N0, k1f.d(-2, -2.0f, 80, 19.0f, 0.0f, 19.0f, 0.0f));
        pvc pvcVar2 = new pvc(activity, 1, bscVar, false);
        pvcVar2.q(true);
        pvcVar2.L = alignment;
        pvcVar2.d = 4000L;
        pvcVar2.U = true;
        pvcVar2.h = bm.M(320.0f);
        pvcVar2.e = true;
        pvcVar2.n(10.0f, 6.0f, 10.0f, 6.0f);
        pvcVar2.r(8.0f);
        etcVar3.O0 = pvcVar2;
        pvcVar2.u(kh6.M0(2131742887, null));
        zscVar.addView(etcVar3.O0, k1f.d(-2, -2.0f, 1, 0.0f, 0.0f, 0.0f, 0.0f));
        etcVar3.y();
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            if (!etcVar3.U0) {
                TL_phone.PhoneCall phoneCall = sharedInstance.privateCall;
                etcVar3.U0 = phoneCall != null && phoneCall.video;
            }
            etcVar3.f();
        }
        xscVar2.addView(zscVar);
        if (z) {
            etcVar3.F0 = 0.0f;
            etcVar3.I0 = true;
            VoIPService sharedInstance2 = VoIPService.getSharedInstance();
            if (sharedInstance2 != null && sharedInstance2.getVideoState(false) == 2) {
                etcVar3.d0.setStub(vtc.d().s);
                etcVar3.e0.setStub(vtc.d().r);
            }
            etcVar3.u0.setAlpha(0.0f);
            etcVar3.y();
            etcVar3.E0 = true;
            vtc.T = true;
            if (vtc.V != null) {
                vtc.U.getClass();
                throw null;
            }
            etcVar3.L0.d();
            bm.g3(new psc(etcVar3, (byte) 11), 32L);
        } else {
            etcVar3.F0 = 1.0f;
            etcVar3.x();
        }
        wtc.c();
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
        float f7 = vtc.d().d.x + vtc.d().F;
        float f8 = vtc.d().d.y + vtc.d().G;
        final float x = this.Z.getX();
        final float y = this.Z.getY();
        final float scaleX = this.Z.getScaleX();
        vtc.U.getClass();
        final float measuredWidth2 = f7 - ((this.d0.getMeasuredWidth() - (this.d0.getMeasuredWidth() * 0.25f)) / 2.0f);
        final float measuredHeight2 = f8 - ((this.d0.getMeasuredHeight() - (this.d0.getMeasuredHeight() * 0.25f)) / 2.0f);
        boolean z4 = this.m0;
        msc mscVar = this.Z;
        final float f9 = 0.0f;
        if (z4) {
            int measuredWidth3 = mscVar.getMeasuredWidth();
            if (!this.n0 || measuredWidth3 == 0) {
                c = 0;
                f5 = 0.0f;
                measuredWidth = 1.0f;
                f6 = 1.0f;
                z3 = false;
            } else {
                f5 = (this.u0.getMeasuredWidth() / measuredWidth3) * 0.25f * 0.4f;
                c = 0;
                measuredWidth = nq1.h(vtc.d().f, 0.25f, 0.4f, (vtc.d().f * 0.25f) + (f7 - ((this.Z.getMeasuredWidth() - (this.Z.getMeasuredWidth() * f5)) / 2.0f))) - bm.M(4.0f);
                f6 = nq1.h(vtc.d().h, 0.25f, 0.4f, (vtc.d().h * 0.25f) + (f8 - ((this.Z.getMeasuredHeight() - (this.Z.getMeasuredHeight() * f5)) / 2.0f))) - bm.M(4.0f);
                z3 = true;
            }
            float f10 = f5;
            measuredHeight = f6;
            z2 = z3;
            f = f10;
        } else {
            c = 0;
            measuredWidth = f7 - ((mscVar.getMeasuredWidth() - (this.Z.getMeasuredWidth() * 0.25f)) / 2.0f);
            measuredHeight = f8 - ((this.Z.getMeasuredHeight() - (this.Z.getMeasuredHeight() * 0.25f)) / 2.0f);
            f = 0.25f;
            z2 = true;
        }
        final float f11 = measuredWidth;
        final float M = this.m0 ? bm.M(4.0f) : 0.0f;
        final float M2 = (bm.M(4.0f) * 1.0f) / f;
        if (this.m0) {
            vtc.U.getClass();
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
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: tsc
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float f13 = 1.0f - floatValue;
                etc etcVar = etc.this;
                etcVar.F0 = f13;
                etcVar.x();
                if (z2) {
                    float f14 = (f * floatValue) + (scaleX * f13);
                    etcVar.Z.setScaleX(f14);
                    etcVar.Z.setScaleY(f14);
                    etcVar.Z.setTranslationX((f11 * floatValue) + (x * f13));
                    etcVar.Z.setTranslationY((measuredHeight * floatValue) + (y * f13));
                    etcVar.Z.setCornerRadius((M2 * floatValue) + (M * f13));
                    etcVar.Z.setAlpha((f9 * floatValue) + (1.0f * f13));
                }
                float f15 = (f12 * floatValue) + (1.0f * f13);
                etcVar.d0.setScaleX(f15);
                etcVar.d0.setScaleY(f15);
                float f16 = 0.0f * f13;
                float f17 = (measuredWidth2 * floatValue) + f16;
                float f18 = (measuredHeight2 * floatValue) + f16;
                etcVar.d0.setTranslationX(f17);
                etcVar.d0.setTranslationY(f18);
                etcVar.d0.setRoundCorners(((bm.M(4.0f) * floatValue) * 1.0f) / f15);
                if (!etcVar.Z.Q) {
                    etcVar.e0.d(false, floatValue);
                }
                etcVar.u0.invalidate();
            }
        });
        return ofFloat;
    }

    public final void b() {
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().unregisterStateListener(this);
        }
        dv7.e().n(this, dv7.T4);
        dv7.f(this.a).n(this, dv7.R4);
        dv7.e().n(this, dv7.n4);
        dv7.e().n(this, dv7.F2);
        dv7.e().n(this, dv7.L5);
        ikc ikcVar = this.N;
        if (ikcVar != null) {
            ikcVar.dismiss();
            this.N = null;
        }
    }

    public final void c(boolean z) {
        ValueAnimator ofFloat;
        if (this.B0 && this.C0 != z && this.x0) {
            this.C0 = z;
            kvc kvcVar = this.x;
            byte b = 1;
            if (kvcVar.L && z != kvcVar.F) {
                kvcVar.F = z;
                float[] fArr = {1.0f, 0.0f};
                if (z) {
                    // fill-array-data instruction
                    fArr[0] = 0.0f;
                    fArr[1] = 1.0f;
                    ofFloat = ValueAnimator.ofFloat(fArr);
                } else {
                    ofFloat = ValueAnimator.ofFloat(fArr);
                }
                kvcVar.c = ofFloat;
                ofFloat.addUpdateListener(new jvc(kvcVar, b));
                kvcVar.c.setInterpolator(t63.f);
                kvcVar.c.setDuration(200L);
                kvcVar.c.start();
            }
            if (z) {
                int i = bna.a1;
                if (i < 2) {
                    bna.a1 = i + 2;
                    SharedPreferences.Editor edit = xi7.e1().edit();
                    edit.putInt("callEncryptionHintDisplayedCount", bna.a1);
                    edit.apply();
                }
                this.O0.f(true);
                bm.r(this.S0);
                this.R0 = false;
                if (this.E.getVisibility() == 0) {
                    this.E.animate().setStartDelay(0L).translationY(bm.M(48.0f)).scaleY(0.1f).scaleX(0.1f).alpha(0.0f).setDuration(200L).setInterpolator(t63.f).start();
                }
                this.P.animate().setListener(null).cancel();
                this.P.setVisibility(0);
                this.P.setAlpha(0.0f);
                this.P.setScaleX(0.3f);
                this.P.setScaleY(0.3f);
                this.P.animate().alpha(1.0f).scaleY(1.0f).scaleX(1.0f).setDuration(340L).setInterpolator(t63.g).start();
                ViewPropertyAnimator translationY = this.O.animate().scaleX(1.72f).scaleY(1.72f).translationY(bm.M(140.0f));
                t63 t63Var = t63.f;
                js8.t(translationY, t63Var, 400L);
                this.S.animate().setListener(null).cancel();
                this.S.setVisibility(0);
                this.S.setTranslationY(-bm.M(120.0f));
                this.S.setScaleX(0.7f);
                this.S.setScaleY(0.7f);
                this.S.setAlpha(0.0f);
                this.S.animate().alpha(1.0f).translationY(0.0f).scaleX(1.0f).scaleY(1.0f).setDuration(400L).setListener(new usc(this, (byte) 3)).setInterpolator(t63Var).start();
            } else {
                if (this.E.getVisibility() == 0) {
                    this.E.animate().setStartDelay(50L).translationY(0.0f).scaleX(1.0f).scaleY(1.0f).alpha(1.0f).setDuration(250L).setInterpolator(t63.f).start();
                }
                this.P.animate().setListener(null).cancel();
                ViewPropertyAnimator duration = this.P.animate().alpha(0.0f).scaleY(0.3f).scaleX(0.3f).setDuration(230L);
                t63 t63Var2 = t63.f;
                duration.setInterpolator(t63Var2).setListener(new si4(this.P)).start();
                this.O.animate().scaleX(1.0f).scaleY(1.0f).translationY(0.0f).setInterpolator(t63Var2).setDuration(280L).start();
                this.S.animate().setListener(null).cancel();
                this.S.animate().alpha(0.0f).scaleY(0.7f).scaleX(0.7f).translationY(-bm.M(120.0f)).setListener(new usc(this, (byte) 4)).setDuration(250L).setInterpolator(t63Var2).start();
            }
            this.q0 = this.p0;
            y();
        }
    }

    public final void d() {
        this.u0.b();
    }

    @Override // zu7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == dv7.R4) {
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
        if (i == dv7.n4) {
            v(true);
            return;
        }
        if (i == dv7.F2) {
            this.u0.b();
            return;
        }
        if (i == dv7.T4) {
            this.E.setAmplitude(((Float) objArr[0]).floatValue() * 15.0f);
            return;
        }
        if (i == dv7.L5) {
            boolean booleanValue = ((Boolean) objArr[0]).booleanValue();
            this.g0 = booleanValue;
            if (booleanValue) {
                this.E.b(true, true);
            }
        }
    }

    public final void e() {
        etc etcVar;
        byte b = 0;
        if (this.g1) {
            this.g1 = false;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
            this.i1 = ofFloat;
            etcVar = this;
            ofFloat.addUpdateListener(new mw4(etcVar, this.f1, this.Y0, this.Z0, (byte) 2));
            etcVar.i1.addListener(new usc(etcVar, b));
            etcVar.i1.setDuration(350L);
            etcVar.i1.setInterpolator(t63.f);
            etcVar.i1.start();
        } else {
            etcVar = this;
        }
        etcVar.h1 = false;
        etcVar.a1 = false;
    }

    public final void f() {
        this.e0.d.b(VideoCapturerDevice.getEglBase().getEglBaseContext(), new vsc(this));
        this.d0.d.c(VideoCapturerDevice.getEglBase().getEglBaseContext(), new wsc(this), EglBase.CONFIG_PLAIN, new ftc());
        this.c0.b(VideoCapturerDevice.getEglBase().getEglBaseContext(), null);
    }

    public final void g() {
        if (this.G0 || this.E0) {
            return;
        }
        ysc yscVar = this.o0;
        if (yscVar != null) {
            yscVar.a(false, false);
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
                etc etcVar = m1;
                vtc.f(etcVar.b, etcVar.a, etcVar.u0.getMeasuredWidth(), measuredHeight, 1);
                WindowInsets windowInsets = m1.r0;
                if (windowInsets != null) {
                    vtc.W = windowInsets.getSystemWindowInsetTop();
                    m1.r0.getSystemWindowInsetBottom();
                }
            }
            if (vtc.d() != null) {
                ViewPropertyAnimator duration = this.L.animate().alpha(0.0f).setDuration(150L);
                t63 t63Var = t63.f;
                duration.setInterpolator(t63Var).start();
                this.I.animate().alpha(0.0f).setDuration(150L).setInterpolator(t63Var).start();
                this.J.animate().alpha(0.0f).setDuration(150L).setInterpolator(t63Var).start();
                this.O.animate().alpha(0.0f).setDuration(150L).setInterpolator(t63Var).start();
                this.Y.animate().alpha(0.0f).setDuration(150L).setInterpolator(t63Var).start();
                this.j0.animate().alpha(0.0f).setDuration(350L).setInterpolator(t63Var).start();
                this.h0.animate().alpha(0.0f).setDuration(350L).setInterpolator(t63Var).start();
                this.i0.animate().alpha(0.0f).setDuration(350L).setInterpolator(t63Var).start();
                this.a0.animate().alpha(0.0f).setDuration(350L).setInterpolator(t63Var).start();
                this.M0.animate().alpha(0.0f).setDuration(350L).setInterpolator(t63Var).start();
                vtc.T = true;
                this.E0 = true;
                ValueAnimator a = a(false);
                this.L0.d();
                a.addListener(new usc(this, b));
                a.setDuration(350L);
                a.setInterpolator(t63Var);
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
        this.n.c(R.drawable.calls_decline, -1, -1041108, 1.0f, true, kh6.M0(2131742996, null), false, false);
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
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: rsc
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator3) {
                float floatValue = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                etc etcVar = etc.this;
                etcVar.f0.setTranslationY(M2 * floatValue);
                int i = (int) (marginEnd - ((r0 + M) * floatValue));
                ViewGroup.MarginLayoutParams marginLayoutParams2 = marginLayoutParams;
                marginLayoutParams2.leftMargin = i;
                marginLayoutParams2.rightMargin = i;
                etcVar.f0.requestLayout();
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
        animatorSet.addListener(new qj8((Object) this, (Object) runnable, (byte) 23));
        animatorSet.start();
        bm.g3(new psc(this, (byte) 7), 133L);
    }

    public final void j(wvc wvcVar, VoIPService voIPService) {
        if (!this.n0) {
            wvcVar.d(2, false, false);
            wvcVar.setOnBtnClickedListener(null);
            wvcVar.setEnabled(false);
        } else {
            wvcVar.setEnabled(true);
            if (voIPService.isFrontFaceCamera()) {
                wvcVar.d(2, !voIPService.isSwitchingCamera(), false);
            } else {
                wvcVar.d(2, voIPService.isSwitchingCamera(), false);
            }
            wvcVar.setOnBtnClickedListener(new ic8((Object) this, (Object) voIPService, (Object) wvcVar, (byte) 19));
        }
    }

    public final void k(wvc wvcVar, VoIPService voIPService, boolean z) {
        wvcVar.d(1, voIPService.isMicMute(), false);
        msc mscVar = this.Z;
        boolean isMicMute = voIPService.isMicMute();
        ValueAnimator valueAnimator = mscVar.g0;
        if (z) {
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(mscVar.L, isMicMute ? 1.0f : 0.0f);
            mscVar.g0 = ofFloat;
            ofFloat.addUpdateListener(mscVar.h0);
            mscVar.g0.setDuration(150L);
            mscVar.g0.start();
        } else {
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            mscVar.L = isMicMute ? 1.0f : 0.0f;
            mscVar.invalidate();
        }
        wvcVar.setOnBtnClickedListener(new osc(this, (byte) 4));
    }

    public final void l(final wvc wvcVar, final VoIPService voIPService) {
        VoipAudioManager voipAudioManager = VoipAudioManager.get();
        final int i = 0;
        if (voIPService.isBluetoothOn()) {
            wvcVar.d(4, false, false);
            i = 2;
        } else if (voipAudioManager.isSpeakerphoneOn()) {
            wvcVar.d(5, true, false);
        } else {
            wvcVar.d(5, false, false);
            i = 1;
        }
        wvcVar.setEnabled(true);
        wvcVar.setOnBtnClickedListener(new uvc() { // from class: ssc
            @Override // uvc
            public final void c(vvc vvcVar) {
                if (VoIPService.getSharedInstance() != null) {
                    etc etcVar = etc.this;
                    bm.r(etcVar.S0);
                    etcVar.R0 = false;
                    VoIPService.getSharedInstance().toggleSpeakerphoneOrShowRouteSheet(etcVar.b, false, Integer.valueOf(i));
                    etcVar.l(wvcVar, voIPService);
                }
            }
        });
    }

    public final void m(wvc wvcVar, VoIPService voIPService, boolean z) {
        if (!((this.n0 || this.m0) ? true : voIPService.isVideoAvailable())) {
            wvcVar.d(3, true, false);
            wvcVar.setOnClickListener(null);
            wvcVar.setEnabled(false);
            return;
        }
        if (!this.n0) {
            wvcVar.d(3, true, z);
        } else if (voIPService.isScreencast()) {
            wvcVar.d(3, false, z);
        } else {
            wvcVar.d(3, false, z);
        }
        wvcVar.setOnBtnClickedListener(new osc(this, (byte) 5));
        wvcVar.setEnabled(true);
    }

    public final void o(boolean z, boolean z2) {
        boolean z3 = (this.n0 || this.m0) ? false : true;
        ot5 ot5Var = this.E;
        byte b = 8;
        if (!z) {
            ot5Var.animate().setListener(null).cancel();
            this.E.setTranslationY(0.0f);
            this.E.setAlpha(1.0f);
            this.E.setScaleX(1.0f);
            this.E.setScaleY(1.0f);
            this.E.setVisibility(z3 ? 0 : 8);
        } else if (z3) {
            if (ot5Var.getTag() == null) {
                this.E.animate().setListener(null).cancel();
                this.E.setVisibility(0);
                if (!this.C0) {
                    ot5 ot5Var2 = this.E;
                    if (z2) {
                        ot5Var2.setAlpha(0.0f);
                        this.E.animate().alpha(1.0f).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(150L).setInterpolator(t63.f).start();
                    } else {
                        ot5Var2.setAlpha(0.0f);
                        this.E.setTranslationY(-bm.M(135.0f));
                        this.E.animate().alpha(1.0f).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(150L).setInterpolator(t63.f).start();
                    }
                } else if (z2) {
                    this.E.setAlpha(0.0f);
                    this.E.setTranslationY(bm.M(48.0f));
                    this.E.setScaleX(0.1f);
                    this.E.setScaleY(0.1f);
                }
            }
        } else if (ot5Var.getTag() != null) {
            this.E.animate().setListener(null).cancel();
            this.E.setTranslationY(0.0f);
            this.E.animate().alpha(0.0f).setDuration(150L).scaleX(0.1f).scaleY(0.1f).setInterpolator(t63.f).setListener(new usc(this, b)).start();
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
        wtc.c();
        y();
    }

    @Override // org.telegram.messenger.voip.VoIPService.StateListener
    public final void onSignalBarsCountChanged(int i) {
        ovc ovcVar;
        if (i > 0) {
            this.j1 = true;
        }
        if (this.G == null || (ovcVar = this.w) == null) {
            return;
        }
        int i2 = ovcVar.W;
        byte b = 2;
        if ((i2 == 2 || i2 == 3) && this.j1) {
            bm.g3(new xkc(this, i, b), 400L);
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
        e83 e83Var = new e83(0, null, this.b);
        boolean[] zArr = new boolean[3];
        e83Var.S = kh6.M0(2131742993, null);
        e83Var.U = charSequence;
        e83Var.m0 = kh6.M0(2131747497, null);
        e83Var.n0 = null;
        e83Var.show();
        for (int i = 0; i < 3; i++) {
            if (zArr[i] && (textView = (TextView) e83Var.d(-(i + 1))) != null) {
                lxb.X(textView, nwb.q7, e83Var.j1);
            }
        }
        e83Var.setCanceledOnTouchOutside(true);
        e83Var.setOnDismissListener(new di8(this, (byte) 15));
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
        msc mscVar = this.Z;
        if (i != 0) {
            boolean z2 = (mscVar.getTag() == null || ((Integer) this.Z.getTag()).intValue() == 0) ? false : z;
            msc mscVar2 = this.Z;
            if (!z) {
                mscVar2.setVisibility(0);
            } else if (mscVar2.getTag() != null && ((Integer) this.Z.getTag()).intValue() == 0) {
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
                animatorSet3.playTogether(ObjectAnimator.ofFloat(this.Z, (Property<msc, Float>) View.ALPHA, 0.0f, 1.0f), ObjectAnimator.ofFloat(this.Z, (Property<msc, Float>) View.SCALE_X, 0.7f, 1.0f), ObjectAnimator.ofFloat(this.Z, (Property<msc, Float>) View.SCALE_Y, 0.7f, 1.0f));
                this.A0 = animatorSet3;
                animatorSet3.setDuration(150L).start();
            }
            if (this.Z.getTag() == null || ((Integer) this.Z.getTag()).intValue() != 2) {
                msc mscVar3 = this.Z;
                if (mscVar3.E < 0.0f) {
                    mscVar3.d(1.0f, 1.0f);
                    this.b0 = true;
                }
            }
            this.Z.c(i == 2, z2);
            this.b0 = i != 2;
        } else if (!z) {
            mscVar.setVisibility(8);
        } else if (mscVar.getTag() != null && ((Integer) this.Z.getTag()).intValue() != 0) {
            AnimatorSet animatorSet4 = this.A0;
            if (animatorSet4 != null) {
                animatorSet4.removeAllListeners();
                this.A0.cancel();
            }
            AnimatorSet animatorSet5 = new AnimatorSet();
            msc mscVar4 = this.Z;
            animatorSet5.playTogether(ObjectAnimator.ofFloat(mscVar4, (Property<msc, Float>) View.ALPHA, mscVar4.getAlpha(), 0.0f));
            if (this.Z.getTag() != null && ((Integer) this.Z.getTag()).intValue() == 2) {
                msc mscVar5 = this.Z;
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(mscVar5, (Property<msc, Float>) View.SCALE_X, mscVar5.getScaleX(), 0.7f);
                msc mscVar6 = this.Z;
                animatorSet5.playTogether(ofFloat, ObjectAnimator.ofFloat(mscVar6, (Property<msc, Float>) View.SCALE_Y, mscVar6.getScaleX(), 0.7f));
            }
            this.A0 = animatorSet5;
            animatorSet5.addListener(new usc(this, (byte) 7));
            this.A0.setDuration(250L).setInterpolator(t63.f);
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
        whb whbVar = this.Q0;
        if (z) {
            if (!z2) {
                this.N0.f(true);
                this.O0.f(true);
                ViewPropertyAnimator translationY = this.F.animate().alpha(1.0f).setDuration(150L).translationY(0.0f);
                t63 t63Var = t63.f;
                translationY.setInterpolator(t63Var).start();
                this.G.animate().alpha(1.0f).setDuration(150L).translationY(0.0f).setInterpolator(t63Var).start();
                this.L.animate().alpha(1.0f).translationY(0.0f).setDuration(150L).setInterpolator(t63Var).start();
                this.I.animate().alpha(1.0f).translationY(0.0f).setDuration(150L).setInterpolator(t63Var).start();
                this.J.animate().alpha(1.0f).translationY(0.0f).setDuration(150L).setInterpolator(t63Var).start();
                this.O.animate().alpha(1.0f).translationY(0.0f).setDuration(150L).setInterpolator(t63Var).start();
                this.j0.animate().alpha(1.0f).translationY(0.0f).setDuration(150L).setInterpolator(t63Var).start();
                this.h0.animate().alpha(1.0f).setDuration(150L).setInterpolator(t63Var).start();
                this.i0.animate().alpha(1.0f).setDuration(150L).setInterpolator(t63Var).start();
                ValueAnimator ofFloat = ValueAnimator.ofFloat(this.y0, 1.0f);
                this.P0 = ofFloat;
                ofFloat.addUpdateListener(whbVar);
                this.P0.setDuration(150L).setInterpolator(t63Var);
                this.P0.start();
                this.j0.setEnabled(true);
            }
        } else if (z2) {
            ViewPropertyAnimator duration = this.L.animate().alpha(0.0f).translationY(-bm.M(10.0f)).setDuration(150L);
            t63 t63Var2 = t63.f;
            duration.setInterpolator(t63Var2).start();
            this.I.animate().alpha(0.0f).translationY(-bm.M(10.0f)).setDuration(150L).setInterpolator(t63Var2).start();
            this.J.animate().alpha(0.0f).translationY(-bm.M(10.0f)).setDuration(150L).setInterpolator(t63Var2).start();
            this.O.animate().alpha(0.0f).translationY(-bm.M(10.0f)).setDuration(150L).setInterpolator(t63Var2).start();
            this.F.animate().alpha(0.0f).setDuration(150L).translationY(-bm.M(10.0f)).setInterpolator(t63Var2).start();
            this.G.animate().alpha(0.0f).setDuration(150L).translationY(-bm.M(10.0f)).setInterpolator(t63Var2).start();
            this.j0.animate().alpha(0.0f).translationY(bm.M(10.0f)).setDuration(150L).setInterpolator(t63Var2).start();
            this.h0.animate().alpha(0.0f).setDuration(150L).setInterpolator(t63Var2).start();
            this.i0.animate().alpha(0.0f).setDuration(150L).setInterpolator(t63Var2).start();
            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(this.y0, 0.0f);
            this.P0 = ofFloat2;
            ofFloat2.addUpdateListener(whbVar);
            this.P0.setDuration(150L).setInterpolator(t63Var2);
            this.P0.start();
            bm.r(this.S0);
            this.R0 = false;
            this.j0.setEnabled(false);
            this.O0.f(true);
            i = dv7.f2;
            this.x0 = z;
            xsc xscVar = this.u0;
            if (z) {
                xscVar.setSystemUiVisibility(xscVar.getSystemUiVisibility() | 4);
            } else {
                xscVar.setSystemUiVisibility(xscVar.getSystemUiVisibility() & (-5));
            }
            this.M0.animate().translationY((-bm.M(16.0f)) - (this.x0 ? bm.M(80.0f) : 0)).setDuration(150L).setStartDelay(i).setInterpolator(t63.f).start();
        }
        i = 0;
        this.x0 = z;
        xsc xscVar2 = this.u0;
        if (z) {
        }
        this.M0.animate().translationY((-bm.M(16.0f)) - (this.x0 ? bm.M(80.0f) : 0)).setDuration(150L).setStartDelay(i).setInterpolator(t63.f).start();
    }

    public final void s() {
        if (VoIPService.getSharedInstance() != null) {
            psc pscVar = this.S0;
            bm.r(pscVar);
            this.R0 = false;
            if (this.z0 && this.x0) {
                bm.g3(pscVar, 3000L);
                this.R0 = true;
            }
        }
    }

    public final void t() {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            if (this.w0.isTouchExplorationEnabled()) {
                this.s.announceForAccessibility(!this.n0 ? kh6.M0(2131754727, null) : kh6.M0(2131754728, null));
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
                ysc yscVar = new ysc(this, this.s.getContext(), r0[0], r0[1]);
                this.o0 = yscVar;
                WindowInsets windowInsets = this.r0;
                if (windowInsets != null) {
                    yscVar.setBottomPadding(windowInsets.getSystemWindowInsetBottom());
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
                t63 t63Var = t63.f;
                transitionSet.addTransition(duration.setInterpolator(t63Var)).addTransition(new ChangeBounds().setDuration(250L).setInterpolator(t63Var));
                transitionSet.excludeChildren(bvc.class, true);
                transitionSet.excludeChildren(wvc.class, true);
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
                this.n.c(R.drawable.calls_decline, -1, -1041108, 1.0f, true, kh6.M0(2131742996, null), false, z);
                this.n.setOnClickListener(new qsc(this, null == true ? 1 : 0));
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
    /* JADX WARN: Type inference failed for: r0v17, types: [lf0] */
    /* JADX WARN: Type inference failed for: r0v18, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r0v19 */
    /* JADX WARN: Type inference failed for: r0v20, types: [qm] */
    /* JADX WARN: Type inference failed for: r0v35 */
    /* JADX WARN: Type inference failed for: r2v19, types: [lf0] */
    /* JADX WARN: Type inference failed for: r2v20, types: [lf0] */
    /* JADX WARN: Type inference failed for: r2v3, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r2v5, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r2v6, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r2v7, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r2v8, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r2v9, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r3v12, types: [int] */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v25 */
    /* JADX WARN: Type inference failed for: r6v0, types: [lf0[]] */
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
            mf4.g(e, false);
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
                dy3.k(emojifyForCall[i2]);
                zx3 g = dy3.g(emojifyForCall[i2]);
                if (g != null) {
                    g.setBounds(z3 ? 1 : 0, z3 ? 1 : 0, bm.M(40.0f), bm.M(40.0f));
                    g.b();
                    int[] iArr = new int[1];
                    TextPaint textPaint = new TextPaint(1);
                    textPaint.setTextSize(bm.M(28.0f));
                    CharSequence m = dy3.m(emojifyForCall[i2], textPaint.getFontMetricsInt(), z3, iArr, z3 ? 1 : 0);
                    boolean z4 = m instanceof Spannable;
                    int i3 = this.a;
                    if (z4) {
                        Spannable spannable = (Spannable) m;
                        ay3[] ay3VarArr = (ay3[]) spannable.getSpans(z3 ? 1 : 0, spannable.length(), ay3.class);
                        bn[] bnVarArr = (bn[]) spannable.getSpans(z3 ? 1 : 0, spannable.length(), bn.class);
                        if (ay3VarArr != null) {
                            if ((iArr[z3 ? 1 : 0] - ay3VarArr.length) - (bnVarArr == null ? z3 ? 1 : 0 : bnVarArr.length) <= 0) {
                                int length = ay3VarArr.length;
                                int i4 = z3 ? 1 : 0;
                                ?? r3 = z3;
                                while (i4 < length) {
                                    ay3 ay3Var = ay3VarArr[i4];
                                    TLRPC.TL_inputStickerSetShortName tL_inputStickerSetShortName = new TLRPC.TL_inputStickerSetShortName();
                                    tL_inputStickerSetShortName.short_name = "StaticEmoji";
                                    TLRPC.TL_messages_stickerSet m0 = dy6.d0(i3).m0(tL_inputStickerSetShortName, Integer.valueOf((int) r3), false, true, new xx9(this, (byte) 24));
                                    if (m0 != null) {
                                        String replace = ay3Var.d.replace("️", "");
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
                                            if (TextUtils.equals(pa7.V(document, null, null).replace("️", ""), replace)) {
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
            int i6 = 0;
            for (int i7 = 0; i7 < 4; i7++) {
                Drawable drawable2 = drawableArr[i7];
                if (drawable2 instanceof zx3) {
                    z2 = ((zx3) drawable2).a();
                } else {
                    if ((drawable2 instanceof qm) && (hmVar = ((qm) drawable2).k) != null) {
                        Drawable drawable3 = hmVar.b0;
                        if (!(drawable3 instanceof zx3) || ((zx3) drawable3).a()) {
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
                            js8.t(r6[i8].animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f), t63.k, 250L);
                        }
                    }
                }
                this.O0.postDelayed(new psc(this, (byte) 9), 1000L);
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
        m51 m51Var = this.L;
        if (i2 != i) {
            bm.O3(m51Var, i);
        } else {
            m51Var.setImageResource(i);
        }
        this.K = i;
    }

    public final void x() {
        this.k0.setColor(vo2.o(-16777216, (int) (this.y0 * 102.0f * this.F0)));
        this.l0.setColor(vo2.o(-16777216, (int) (127.5f * this.F0)));
        zsc zscVar = this.s;
        if (zscVar != null) {
            zscVar.invalidate();
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:128:0x083b  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0915  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0969  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0644  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x0a0e  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x0a53  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x0a74  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x0b37  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x0b88  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x0b80  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x0aae  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x0ad2  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x0af1  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x0ac6  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x0a80  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x0bd5  */
    /* JADX WARN: Removed duplicated region for block: B:280:0x0bf3  */
    /* JADX WARN: Removed duplicated region for block: B:288:0x0cba  */
    /* JADX WARN: Removed duplicated region for block: B:303:0x0d31  */
    /* JADX WARN: Removed duplicated region for block: B:308:0x0d4c A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:313:0x0d57  */
    /* JADX WARN: Removed duplicated region for block: B:316:0x0d5e  */
    /* JADX WARN: Removed duplicated region for block: B:321:0x0d8b  */
    /* JADX WARN: Removed duplicated region for block: B:324:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:325:0x0d70  */
    /* JADX WARN: Removed duplicated region for block: B:331:0x0c6a  */
    /* JADX WARN: Removed duplicated region for block: B:335:0x0be8  */
    /* JADX WARN: Removed duplicated region for block: B:343:0x09df  */
    /* JADX WARN: Removed duplicated region for block: B:356:0x08c8  */
    /* JADX WARN: Removed duplicated region for block: B:379:0x07be  */
    /* JADX WARN: Removed duplicated region for block: B:381:0x0748  */
    /* JADX WARN: Removed duplicated region for block: B:392:0x072f  */
    /* JADX WARN: Removed duplicated region for block: B:401:? A[RETURN, SYNTHETIC] */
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
        msc mscVar;
        msc mscVar2;
        boolean z7;
        boolean z8;
        boolean z9;
        yuc yucVar;
        VideoSink videoSink;
        boolean isMicMute;
        int i3;
        int remoteAudioState;
        int i4;
        int remoteVideoState;
        boolean z10;
        TL_phone.PhoneCall phoneCall;
        VoIPService.SharedUIParams sharedUIParams;
        t63 t63Var;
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
        TLRPC.User user = this.d;
        int i6 = 2;
        if (i5 == 1 || i5 == 2) {
            this.G.b(kh6.M0(2131743004, null), true, z14);
        } else {
            if (i5 != 3) {
                if (i5 == 4) {
                    this.G.b(kh6.M0(2131742993, null), false, z14);
                    VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                    String lastError = sharedInstance2 != null ? sharedInstance2.getLastError() : Instance.ERROR_UNKNOWN;
                    if (TextUtils.equals(lastError, Instance.ERROR_UNKNOWN)) {
                        bm.g3(new psc(this, (byte) 2), 1000L);
                    } else if (TextUtils.equals(lastError, Instance.ERROR_INCOMPATIBLE)) {
                        p(bm.V2(kh6.a0("VoipPeerIncompatible", null, 2131742848, sx2.m(0, user.first_name, user.last_name))));
                    } else if (TextUtils.equals(lastError, Instance.ERROR_PEER_OUTDATED)) {
                        if (this.U0) {
                            String a0 = kh6.a0("VoipPeerVideoOutdated", null, 2131742846, bkc.k(user, true));
                            boolean[] zArr = new boolean[1];
                            e83 e83Var = new e83(0, null, this.b);
                            boolean[] zArr2 = new boolean[3];
                            e83Var.S = kh6.M0(2131742993, null);
                            e83Var.U = bm.V2(a0);
                            String M0 = kh6.M0(2131752563, null);
                            osc oscVar = new osc(this, (byte) 1);
                            e83Var.o0 = M0;
                            e83Var.p0 = oscVar;
                            String M02 = kh6.M0(2131742845, null);
                            v7a v7aVar = new v7a(this, zArr, (byte) 22);
                            e83Var.m0 = M02;
                            e83Var.n0 = v7aVar;
                            e83Var.show();
                            for (int i7 = 0; i7 < 3; i7++) {
                                if (zArr2[i7] && (textView = (TextView) e83Var.d(-(i7 + 1))) != null) {
                                    lxb.X(textView, nwb.q7, e83Var.j1);
                                }
                            }
                            e83Var.setCanceledOnTouchOutside(true);
                            e83Var.setOnDismissListener(new bg(this, zArr, (byte) 17));
                        } else {
                            p(bm.V2(kh6.a0("VoipPeerOutdated", null, 2131742847, bkc.k(user, true))));
                        }
                    } else if (TextUtils.equals(lastError, Instance.ERROR_PRIVACY)) {
                        p(bm.V2(kh6.a0(null, null, 2131752580, sx2.m(0, user.first_name, user.last_name))));
                        dk.i0(this.b, this.a, user.id);
                    } else if (TextUtils.equals(lastError, Instance.ERROR_AUDIO_IO)) {
                        p("Error initializing audio hardware");
                    } else if (TextUtils.equals(lastError, Instance.ERROR_LOCALIZED)) {
                        this.u0.b();
                    } else if (TextUtils.equals(lastError, Instance.ERROR_CONNECTION_SERVICE)) {
                        p(kh6.M0(2131742995, null));
                    } else {
                        bm.g3(new psc(this, (byte) 1), 1000L);
                    }
                } else if (i5 != 5) {
                    switch (i5) {
                        case 11:
                            boolean z15 = sharedInstance != null && sharedInstance.hasRate();
                            this.e0.c();
                            if (!z15 || this.G0) {
                                bm.g3(new psc(this, (byte) 0), 200L);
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
                                    bm.g3(new rjc(this, sharedInstance, (byte) 25), 2L);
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
                                    this.V.a(new nsc(this, sharedInstance, b), false);
                                }
                                this.R.setVisibility(b);
                                rp0 rp0Var = this.R;
                                osc oscVar2 = new osc(this, b);
                                xa9[] xa9VarArr = (xa9[]) rp0Var.d;
                                rp0Var.e = oscVar2;
                                pu puVar = (pu) rp0Var.c;
                                puVar.setVisibility(b);
                                ((FrameLayout) rp0Var.b).setVisibility(b);
                                AnimatorSet animatorSet = new AnimatorSet();
                                Property property = View.ALPHA;
                                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(puVar, (Property<pu, Float>) property, 0.0f, 1.0f);
                                Property property2 = View.SCALE_X;
                                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(puVar, (Property<pu, Float>) property2, 0.7f, 1.0f);
                                Property property3 = View.SCALE_Y;
                                ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(puVar, (Property<pu, Float>) property3, 0.7f, 1.0f);
                                float f4 = 0.0f;
                                Property property4 = View.TRANSLATION_Y;
                                animatorSet.playTogether(ofFloat, ofFloat2, ofFloat3, ObjectAnimator.ofFloat(puVar, (Property<pu, Float>) property4, bm.M(24.0f), 0.0f));
                                animatorSet.setInterpolator(t63.f);
                                animatorSet.setDuration(250L);
                                int i9 = 0;
                                while (i9 < xa9VarArr.length) {
                                    AnimatorSet animatorSet2 = new AnimatorSet();
                                    xa9VarArr[i9].setAlpha(f4);
                                    float[] fArr = new float[i6];
                                    // fill-array-data instruction
                                    fArr[0] = 0.0f;
                                    fArr[1] = 1.0f;
                                    ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(xa9VarArr[i9], (Property<xa9, Float>) property, fArr);
                                    float[] fArr2 = new float[i6];
                                    // fill-array-data instruction
                                    fArr2[0] = 0.3f;
                                    fArr2[1] = 1.0f;
                                    ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(xa9VarArr[i9], (Property<xa9, Float>) property2, fArr2);
                                    AnimatorSet animatorSet3 = animatorSet;
                                    float[] fArr3 = new float[i6];
                                    // fill-array-data instruction
                                    fArr3[0] = 0.3f;
                                    fArr3[1] = 1.0f;
                                    ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat(xa9VarArr[i9], (Property<xa9, Float>) property3, fArr3);
                                    xa9 xa9Var = xa9VarArr[i9];
                                    Property property5 = property3;
                                    float[] fArr4 = new float[i6];
                                    fArr4[0] = bm.M(30.0f);
                                    fArr4[1] = 0.0f;
                                    ObjectAnimator ofFloat7 = ObjectAnimator.ofFloat(xa9Var, (Property<xa9, Float>) property4, fArr4);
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
                                    t63 t63Var2 = t63.f;
                                    duration.setInterpolator(t63Var2).setListener(new si4(this.P)).start();
                                    this.O.animate().scaleX(1.0f).scaleY(1.0f).translationY(0.0f).setInterpolator(t63Var2).setDuration(250L).start();
                                    this.S.animate().alpha(0.0f).scaleY(0.7f).scaleX(0.7f).translationY(-bm.M(120.0f)).setListener(new si4(this.P)).setDuration(250L).setInterpolator(t63Var2).start();
                                }
                                for (lf0 lf0Var : this.W) {
                                    lf0Var.animate().alpha(0.0f).scaleX(0.0f).scaleY(0.0f).setInterpolator(t63.f).setDuration(250L).start();
                                }
                                this.F.animate().alpha(0.0f).setDuration(70L).setListener(new usc(this, (byte) 5)).start();
                                ViewPropertyAnimator alpha = this.L.animate().alpha(0.0f);
                                t63 t63Var3 = t63.f;
                                js8.t(alpha, t63Var3, 250L);
                                this.L.setVisibility(8);
                                this.G.d(false, true);
                                this.G.c(false);
                                zuc zucVar = this.G.d;
                                zucVar.n = true;
                                zucVar.invalidate();
                                ot5 ot5Var = this.E;
                                ot5Var.setShowWaves(false);
                                AnimatorSet animatorSet4 = ot5Var.c;
                                if (animatorSet4 != null) {
                                    animatorSet4.cancel();
                                }
                                AnimatorSet animatorSet5 = new AnimatorSet();
                                ot5Var.c = animatorSet5;
                                Property property6 = View.ALPHA;
                                float[] fArr5 = new float[i11];
                                fArr5[0] = ot5Var.getAlpha();
                                fArr5[1] = 1.0f;
                                ObjectAnimator ofFloat8 = ObjectAnimator.ofFloat(ot5Var, (Property<ot5, Float>) property6, fArr5);
                                Property property7 = View.TRANSLATION_Y;
                                float[] fArr6 = new float[i11];
                                fArr6[0] = ot5Var.getTranslationY();
                                fArr6[1] = -bm.M(24.0f);
                                ObjectAnimator ofFloat9 = ObjectAnimator.ofFloat(ot5Var, (Property<ot5, Float>) property7, fArr6);
                                Property property8 = View.SCALE_X;
                                float[] fArr7 = new float[3];
                                fArr7[0] = ot5Var.getScaleX();
                                fArr7[1] = 0.9f;
                                fArr7[i11] = 1.0f;
                                ObjectAnimator ofFloat10 = ObjectAnimator.ofFloat(ot5Var, (Property<ot5, Float>) property8, fArr7);
                                Property property9 = View.SCALE_Y;
                                float[] fArr8 = new float[3];
                                fArr8[0] = ot5Var.getScaleY();
                                fArr8[1] = 0.9f;
                                fArr8[i11] = 1.0f;
                                ObjectAnimator ofFloat11 = ObjectAnimator.ofFloat(ot5Var, (Property<ot5, Float>) property9, fArr8);
                                Animator[] animatorArr2 = new Animator[4];
                                animatorArr2[0] = ofFloat8;
                                animatorArr2[1] = ofFloat9;
                                animatorArr2[i11] = ofFloat10;
                                animatorArr2[3] = ofFloat11;
                                animatorSet5.playTogether(animatorArr2);
                                ot5Var.c.setInterpolator(t63Var3);
                                ot5Var.c.setDuration(300L);
                                ot5Var.c.setStartDelay(250L);
                                ot5Var.c.start();
                                u(true);
                                this.n.setVisibility(4);
                                this.a0.setAlpha(0.0f);
                                this.a0.setVisibility(8);
                                this.Z.setAlpha(0.0f);
                                this.Z.setVisibility(8);
                                ysc yscVar = this.o0;
                                if (yscVar != null) {
                                    yscVar.a(false, false);
                                }
                                this.M0.animate().alpha(0.0f).setDuration(250L).start();
                                break;
                            }
                            break;
                        case 12:
                            if (this.q0 != 12) {
                                this.G.b(kh6.M0(2131742994, null), true, z14);
                                break;
                            }
                            break;
                        case 13:
                            this.G.b(kh6.M0(2131742803, null), true, z14);
                            break;
                        case 14:
                            this.G.b(kh6.M0(2131742831, null), true, z14);
                            break;
                        case 15:
                            this.f0.setRetryMod(false);
                            if (sharedState != null) {
                                if (sharedState.isConference()) {
                                    this.G.b(kh6.M0(2131742883, null), false, z14);
                                    this.f0.setTranslationY(0.0f);
                                } else if (sharedState.isCallingVideo()) {
                                    this.G.b(kh6.M0(2131742882, null), false, z14);
                                    this.f0.setTranslationY(-bm.M(60.0f));
                                }
                                z = false;
                                z2 = false;
                                break;
                            }
                            this.G.b(kh6.M0(2131742885, null), false, z14);
                            this.f0.setTranslationY(0.0f);
                            z = false;
                            z2 = false;
                        case 16:
                            if (this.q0 != 16) {
                                this.G.b(kh6.M0(2131742830, null), true, z14);
                                break;
                            }
                            break;
                        case 17:
                            this.G.b(kh6.M0(2131743077, null), false, z14);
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
                        yuc yucVar2 = this.d0;
                        if (z14) {
                            yucVar2.animate().alpha(f3).setDuration(250L).start();
                        } else {
                            yucVar2.animate().cancel();
                            this.d0.setAlpha(f3);
                        }
                        if (!this.d0.d.c.P && !this.I0) {
                            i = 0;
                            this.m0 = false;
                            if (!this.n0 || this.m0) {
                                this.w.setVisibility(4);
                            } else {
                                this.w.setVisibility(i);
                                yuc yucVar3 = this.d0;
                                if (z14) {
                                    yucVar3.animate().alpha(0.0f).setDuration(250L).start();
                                } else {
                                    yucVar3.animate().cancel();
                                    this.d0.setAlpha(0.0f);
                                }
                            }
                            z3 = this.n0;
                            if (z3 || !this.m0) {
                                this.H0 = false;
                            }
                            z4 = (z3 || !this.H0 || bm.I1(this.b)) ? false : true;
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
                                    this.f0.animate().setListener(new usc(this, (byte) 9)).alpha(0.0f);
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
                                bm.g3(this.S0, 3000L);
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
                                this.M0.animate().translationY((-bm.M(16.0f)) - (this.x0 ? bm.M(80.0f) : 0)).setDuration(150L).setInterpolator(t63.f).start();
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
                                    M = nq1.j(lineCount, 2, bm.M(20.0f), M);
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
                                    t63 t63Var4 = t63.f;
                                    duration2.setInterpolator(t63Var4).start();
                                    t63Var = t63Var4;
                                    z6 = z16;
                                } else {
                                    z6 = z16;
                                    ViewPropertyAnimator duration3 = this.Y.animate().setStartDelay(250L).alpha(1.0f).setDuration(150L);
                                    t63Var = t63.f;
                                    duration3.setInterpolator(t63Var).start();
                                }
                                if (M != this.v0) {
                                    this.Y.animate().setStartDelay(this.p0 == 11 ? 250L : 0L).translationY(M).setDuration(200L).setInterpolator(t63Var).start();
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
                                xuc xucVar = (!this.n0 || sharedInstance.isScreencast()) ? null : this.e0.d;
                                if (!this.l1 || (yucVar = this.k1) == null) {
                                    if (z4) {
                                        videoSink = this.c0;
                                        sharedInstance.setSinks(xucVar, videoSink);
                                        if (z14) {
                                            rtc rtcVar = this.M0;
                                            rtcVar.f = false;
                                            if (!rtcVar.e && rtcVar.getParent() != null) {
                                                TransitionManager.beginDelayedTransition(rtcVar, rtcVar.d);
                                            }
                                        }
                                        isMicMute = sharedInstance.isMicMute();
                                        rtc rtcVar2 = this.M0;
                                        if (isMicMute) {
                                            rtcVar2.c("self-muted");
                                        } else {
                                            rtcVar2.a(R.drawable.calls_mute_mini, kh6.M0(2131742871, null), "self-muted");
                                        }
                                        if ((!this.n0 || this.m0) && (((i3 = this.p0) == 3 || i3 == 5) && sharedInstance.getCallDuration() > 500)) {
                                            remoteAudioState = sharedInstance.getRemoteAudioState();
                                            rtc rtcVar3 = this.M0;
                                            if (remoteAudioState != 0) {
                                                i4 = 1;
                                                rtcVar3.a(R.drawable.calls_mute_mini, kh6.a0("VoipUserMicrophoneIsOff", null, 2131742812, rtcVar3.b(bkc.k(user, true))), "muted");
                                            } else {
                                                i4 = 1;
                                                rtcVar3.c("muted");
                                            }
                                            remoteVideoState = sharedInstance.getRemoteVideoState();
                                            rtc rtcVar4 = this.M0;
                                            if (remoteVideoState != 0) {
                                                Object[] objArr = new Object[i4];
                                                objArr[0] = rtcVar4.b(bkc.k(user, i4));
                                                rtcVar4.a(R.drawable.calls_camera_mini, kh6.a0("VoipUserCameraIsOff", null, 2131742813, objArr), MediaStreamTrack.VIDEO_TRACK_KIND);
                                            } else {
                                                rtcVar4.c(MediaStreamTrack.VIDEO_TRACK_KIND);
                                            }
                                        } else {
                                            int remoteAudioState2 = sharedInstance.getRemoteAudioState();
                                            rtc rtcVar5 = this.M0;
                                            if (remoteAudioState2 == 0) {
                                                rtcVar5.a(R.drawable.calls_mute_mini, kh6.a0("VoipUserMicrophoneIsOff", null, 2131742812, rtcVar5.b(bkc.k(user, true))), "muted");
                                            } else {
                                                rtcVar5.c("muted");
                                            }
                                            this.M0.c(MediaStreamTrack.VIDEO_TRACK_KIND);
                                        }
                                        if (this.M0.getChildCount() == 0 && this.m0 && (phoneCall = sharedInstance.privateCall) != null && !phoneCall.video) {
                                            sharedUIParams = sharedInstance.sharedUIParams;
                                            if (!sharedUIParams.tapToVideoTooltipWasShowed) {
                                                sharedUIParams.tapToVideoTooltipWasShowed = true;
                                                this.N0.setTranslationY(-((this.s.getMeasuredHeight() - this.j0.getY()) + bm.M(6.0f)));
                                                this.N0.p(0.0f, this.f.getX() + this.j0.getX() + bm.M(14.0f));
                                                this.N0.w();
                                                z10 = true;
                                                if (z14) {
                                                    rtc rtcVar6 = this.M0;
                                                    if (rtcVar6.f) {
                                                        rtcVar6.e = z10;
                                                        bm.g3(new inc(rtcVar6, (byte) 14), 700L);
                                                    }
                                                    rtcVar6.f = false;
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
                                        yucVar = this.d0;
                                    }
                                }
                                videoSink = yucVar.d;
                                sharedInstance.setSinks(xucVar, videoSink);
                                if (z14) {
                                }
                                isMicMute = sharedInstance.isMicMute();
                                rtc rtcVar22 = this.M0;
                                if (isMicMute) {
                                }
                                if (this.n0) {
                                }
                                remoteAudioState = sharedInstance.getRemoteAudioState();
                                rtc rtcVar32 = this.M0;
                                if (remoteAudioState != 0) {
                                }
                                remoteVideoState = sharedInstance.getRemoteVideoState();
                                rtc rtcVar42 = this.M0;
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
                            mscVar = this.a0;
                            if (mscVar.getParent() == null && z14) {
                                mscVar.U = childsHight;
                            } else {
                                mscVar.U = childsHight;
                            }
                            mscVar2 = this.Z;
                            if (mscVar2.getParent() == null && z14) {
                                mscVar2.U = childsHight;
                            } else {
                                mscVar2.U = childsHight;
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
                            msc mscVar3 = this.a0;
                            if (z4) {
                                if (mscVar3.getTag() != null) {
                                    this.a0.setIsActive(false);
                                    this.a0.animate().alpha(0.0f).scaleX(0.5f).scaleY(0.5f).setListener(new usc(this, (byte) 6)).setDuration(150L).setInterpolator(t63.f).start();
                                    this.a0.setTag(null);
                                }
                            } else if (mscVar3.getTag() == null) {
                                this.a0.setIsActive(z7);
                                if (this.a0.getVisibility() != 0) {
                                    this.a0.setVisibility(0);
                                    this.a0.setAlpha(0.0f);
                                    this.a0.setScaleX(0.5f);
                                    this.a0.setScaleY(0.5f);
                                }
                                this.a0.animate().setListener(null).cancel();
                                msc mscVar4 = this.a0;
                                mscVar4.d0 = true;
                                mscVar4.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).setInterpolator(t63.f).setStartDelay(150L).withEndAction(new psc(this, (byte) 3)).start();
                                this.a0.setTag(1);
                            }
                            this.Z.a();
                            this.a0.a();
                            w();
                            if (this.p0 == 3) {
                                kvc kvcVar = this.x;
                                if (kvcVar.L && !kvcVar.E) {
                                    kvcVar.E = true;
                                    int M3 = bm.M(12.0f);
                                    kvcVar.G = M3;
                                    ValueAnimator ofInt = ValueAnimator.ofInt(0, M3);
                                    kvcVar.c = ofInt;
                                    ofInt.addUpdateListener(new jvc(kvcVar, (byte) 0));
                                    kvcVar.c.setInterpolator(t63.g);
                                    kvcVar.c.setDuration(200L);
                                    kvcVar.c.start();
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
                                    psc pscVar = this.T0;
                                    bm.r(pscVar);
                                    if (this.p0 == 3) {
                                        bm.g3(pscVar, 10000L);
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
                            psc pscVar2 = this.T0;
                            bm.r(pscVar2);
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
                        bm.g3(this.S0, 3000L);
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
                            M = nq1.j(lineCount, 2, bm.M(20.0f), M);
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
                    mscVar = this.a0;
                    if (mscVar.getParent() == null) {
                    }
                    mscVar.U = childsHight;
                    mscVar2 = this.Z;
                    if (mscVar2.getParent() == null) {
                    }
                    mscVar2.U = childsHight;
                    this.Z.setUiVisible(this.x0);
                    this.a0.setUiVisible(this.x0);
                    if (this.n0) {
                    }
                    msc mscVar32 = this.a0;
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
                    psc pscVar22 = this.T0;
                    bm.r(pscVar22);
                    if (this.p0 == 3) {
                    }
                }
            }
            v(z14);
            if (this.p0 == 5) {
                z = this.s0;
                if (!z && this.q0 != 5) {
                    this.G.b(kh6.M0(2131743004, null), true, z14);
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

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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class pqc implements VoIPService.StateListener, zr7 {
    public static pqc m1;
    public AnimatorSet A0;
    public boolean B0;
    public boolean C0;
    public boolean D0;
    public ur5 E;
    public boolean E0;
    public TextView F;
    public float F0;
    public gsc G;
    public boolean G0;
    public oqc H;
    public boolean H0;
    public ImageView I;
    public boolean I0;
    public ImageView J;
    public boolean J0;
    public int K;
    public long K0;
    public b51 L;
    public int M;
    public crc M0;
    public shc N;
    public zsc N0;
    public kub O;
    public zsc O0;
    public FrameLayout P;
    public ValueAnimator P0;
    public t8 Q;
    public final s2c Q0;
    public gp0 R;
    public boolean R0;
    public f7 S;
    public final zpc S0;
    public TextView T;
    public cy0 U;
    public boolean U0;
    public u54 V;
    public float V0;
    public float W0;
    public float X0;
    public lqc Y;
    public float Y0;
    public wpc Z;
    public float Z0;
    public final int a;
    public wpc a0;
    public boolean a1;
    public Activity b;
    public boolean b0;
    public float b1;
    public final TLRPC.User c;
    public ysb c0;
    public float c1;
    public final TLRPC.User d;
    public jsc d0;
    public int d1;
    public gtc e;
    public jsc e0;
    public int e1;
    public gtc f;
    public o4 f0;
    public boolean g0;
    public boolean g1;
    public gtc h;
    public View h0;
    public boolean h1;
    public View i0;
    public ValueAnimator i1;
    public mpc j0;
    public boolean j1;
    public jsc k1;
    public boolean l1;
    public boolean m0;
    public mqc n;
    public boolean n0;
    public jqc o0;
    public int p0;
    public int q0;
    public WindowInsets r0;
    public kqc s;
    public boolean s0;
    public float t0;
    public iqc u0;
    public int v0;
    public ysc w;
    public AccessibilityManager w0;
    public vsc x;
    public atc y;
    public boolean z0;
    public final lpc r = new lpc();
    public final af0[] W = new af0[4];
    public final Drawable[] X = new Drawable[4];
    public final Paint k0 = new Paint();
    public final Paint l0 = new Paint();
    public boolean x0 = true;
    public float y0 = 1.0f;
    public final bo L0 = new bo((int[]) null);
    public final zpc T0 = new zpc(this, 13);
    public float f1 = 1.0f;

    public pqc(int i) {
        byte b = 12;
        this.Q0 = new s2c(this, b);
        this.S0 = new zpc(this, b);
        this.a = i;
        this.c = yg7.s1(i).X1(Long.valueOf(xgc.h(i).e()));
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
        ds7.e().b(this, ds7.R4);
        ds7.f(i).b(this, ds7.P4);
        ds7.e().b(this, ds7.l4);
        ds7.e().b(this, ds7.D2);
        ds7.e().b(this, ds7.J5);
    }

    public static void h(int[] iArr, int i) {
        pqc pqcVar = m1;
        if (pqcVar != null) {
            if (i == 101) {
                if (VoIPService.getSharedState() == null) {
                    pqcVar.u0.b();
                    return;
                }
                if (iArr.length > 0 && iArr[0] == 0) {
                    pqcVar.i(new gya((byte) 10));
                } else if (!pqcVar.b.shouldShowRequestPermissionRationale("android.permission.RECORD_AUDIO")) {
                    if (VoIPService.getSharedState() != null) {
                        VoIPService.getSharedState().declineIncomingCall();
                    }
                    arc.h(pqcVar.b, new zpc(pqcVar, (byte) 4), i);
                    return;
                }
            }
            if (i == 102) {
                if (VoIPService.getSharedState() == null) {
                    pqcVar.u0.b();
                } else {
                    if (iArr.length <= 0 || iArr[0] != 0) {
                        return;
                    }
                    pqcVar.t();
                }
            }
        }
    }

    public static void n(Activity activity, int i) {
        int size;
        pqc pqcVar = m1;
        if (pqcVar != null && pqcVar.u0.getParent() == null) {
            pqc pqcVar2 = m1;
            if (pqcVar2 != null) {
                pqcVar2.d0.d.e();
                m1.e0.d.e();
                m1.c0.e();
                iqc iqcVar = m1.u0;
                if (iqcVar != null) {
                    iqcVar.d();
                }
                m1.b();
            }
            m1 = null;
        }
        if (m1 != null || activity.isFinishing()) {
            return;
        }
        boolean z = grc.d() != null;
        if (VoIPService.getSharedState() == null || VoIPService.getSharedState().getUser() == null) {
            return;
        }
        pqc pqcVar3 = new pqc(i);
        pqcVar3.b = activity;
        m1 = pqcVar3;
        iqc iqcVar2 = new iqc(activity, !z, pqcVar3);
        m1.J0 = ((KeyguardManager) activity.getSystemService("keyguard")).inKeyguardRestrictedInputMode();
        ((PowerManager) activity.getSystemService("power")).isInteractive();
        m1.getClass();
        iqcVar2.setLockOnScreen(m1.J0);
        pqcVar3.u0 = iqcVar2;
        ypc ypcVar = new ypc(pqcVar3, (byte) 3);
        WeakHashMap weakHashMap = jnc.a;
        bnc.i(iqcVar2, ypcVar);
        ((WindowManager) activity.getSystemService("window")).addView(iqcVar2, ssc.a());
        pqcVar3.t0 = ViewConfiguration.get(activity).getScaledTouchSlop();
        pqcVar3.w0 = (AccessibilityManager) activity.getSystemService(AccessibilityManager.class);
        kqc kqcVar = new kqc(pqcVar3, activity);
        kqcVar.setClipToPadding(false);
        kqcVar.setClipChildren(false);
        kqcVar.setBackgroundColor(-16777216);
        pqcVar3.x();
        pqcVar3.s = kqcVar;
        VoIPServiceState sharedState = VoIPService.getSharedState();
        boolean z2 = sharedState != null && sharedState.isConference();
        lpc lpcVar = pqcVar3.r;
        pqcVar3.w = new ysc(activity, z2, lpcVar);
        jsc jscVar = new jsc(activity, false, true, false, false);
        pqcVar3.d0 = jscVar;
        RendererCommon.ScalingType scalingType = RendererCommon.ScalingType.SCALE_ASPECT_FIT;
        jscVar.d.setScalingType(scalingType);
        pqcVar3.d0.d.setEnableHardwareScaler(true);
        pqcVar3.d0.d.setRotateTextureWithScreen(true);
        pqcVar3.d0.b0 = (byte) 1;
        kqcVar.addView(pqcVar3.w, sye.c(-1.0f, -1));
        TLRPC.User user = pqcVar3.d;
        vsc vscVar = new vsc(activity, user, lpcVar);
        pqcVar3.x = vscVar;
        kqcVar.addView(vscVar, sye.c(-1.0f, -1));
        atc atcVar = new atc(activity);
        byte b = 2;
        if (fc6.e(512)) {
            int i2 = wtb.a;
            Calendar calendar = Calendar.getInstance();
            calendar.setTimeInMillis(System.currentTimeMillis());
            int i3 = calendar.get(2);
            int i4 = calendar.get(5);
            calendar.get(12);
            calendar.get(11);
            if ((i3 == 11 && i4 >= 24 && i4 <= 31) || (i3 == 0 && i4 == 1)) {
                atcVar.a = new ota(0);
            }
        }
        pqcVar3.y = atcVar;
        kqcVar.addView(atcVar, sye.c(220.0f, -1));
        kqcVar.addView(pqcVar3.d0);
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        new ve0(orientation, new int[]{-14994098, -14328963}).f(hf9.J0(1), new vvb(pqcVar3, (byte) 1), 0L);
        wpc wpcVar = new wpc(activity);
        pqcVar3.Z = wpcVar;
        wpcVar.setDelegate(new ypc(pqcVar3, b));
        pqcVar3.Z.d(1.0f, 1.0f);
        pqcVar3.b0 = true;
        jsc jscVar2 = new jsc(activity, true, false);
        pqcVar3.e0 = jscVar2;
        jscVar2.d.setIsCamera(true);
        pqcVar3.e0.d.setUseCameraRotation(true);
        pqcVar3.Z.setOnTapListener(new aqc(pqcVar3, (byte) 1));
        pqcVar3.e0.d.setMirror(true);
        pqcVar3.Z.addView(pqcVar3.e0);
        wpc wpcVar2 = new wpc(activity);
        pqcVar3.a0 = wpcVar2;
        wpcVar2.T = true;
        wpcVar2.c(true, false);
        ysb ysbVar = new ysb(activity);
        pqcVar3.c0 = ysbVar;
        ysbVar.setEnableHardwareScaler(true);
        pqcVar3.c0.setIsCamera(false);
        pqcVar3.c0.setFpsReduction(30.0f);
        pqcVar3.c0.setScalingType(scalingType);
        pqcVar3.a0.addView(pqcVar3.c0, sye.e(-1, -2, 17));
        pqcVar3.a0.setOnTapListener(new aqc(pqcVar3, b));
        pqcVar3.a0.setVisibility(8);
        kqcVar.addView(pqcVar3.Z, sye.c(-2.0f, -2));
        kqcVar.addView(pqcVar3.a0);
        View view = new View(activity);
        pqcVar3.h0 = view;
        view.setBackground(new GradientDrawable(orientation, new int[]{0, lo2.o(-16777216, ds7.K1)}));
        kqcVar.addView(pqcVar3.h0, sye.e(-1, ds7.p2, 80));
        View view2 = new View(activity);
        pqcVar3.i0 = view2;
        view2.setBackground(new GradientDrawable(orientation, new int[]{lo2.o(-16777216, ds7.m1), 0}));
        kqcVar.addView(pqcVar3.i0, sye.e(-1, ds7.p2, 48));
        kub kubVar = new kub((byte) 23, activity, pqcVar3);
        pqcVar3.O = kubVar;
        kubVar.setOrientation(0);
        pqcVar3.O.setPadding(0, 0, 0, ol.M(30.0f));
        pqcVar3.O.setClipToPadding(false);
        pqcVar3.O.setContentDescription(of6.M0(2131742940, null));
        pqcVar3.O.setOnClickListener(new aqc(pqcVar3, (byte) 3));
        pqcVar3.Q = new t8(activity, lpcVar);
        FrameLayout frameLayout = new FrameLayout(activity);
        pqcVar3.P = frameLayout;
        frameLayout.addView(pqcVar3.Q, sye.d(-2, -2.0f, 3, 0.0f, 16.0f, 0.0f, 0.0f));
        pqcVar3.P.setVisibility(8);
        pqcVar3.P.setOnClickListener(new aqc(pqcVar3, (byte) 4));
        f7 f7Var = new f7(activity, lpcVar);
        pqcVar3.S = f7Var;
        f7Var.setOrientation(1);
        TextView textView = new TextView(activity);
        pqcVar3.T = textView;
        textView.setText(of6.M0(2131743129, null));
        pqcVar3.T.setTextSize(1, 15.0f);
        pqcVar3.T.setTypeface(ol.o());
        pqcVar3.T.setTextColor(-1);
        pqcVar3.T.setGravity(17);
        cy0 cy0Var = new cy0((byte) 9, activity, pqcVar3);
        pqcVar3.U = cy0Var;
        cy0Var.setTextSize(1, 15.0f);
        pqcVar3.U.setTextColor(-1);
        pqcVar3.U.setGravity(17);
        pqcVar3.U.setText(of6.a0("CallEmojiKeyTooltip", null, 2131752600, TextUtils.ellipsize(lhc.k(user, true), pqcVar3.U.getPaint(), ol.M(300.0f), TextUtils.TruncateAt.END)));
        pqcVar3.S.setVisibility(8);
        pqcVar3.S.addView(pqcVar3.T);
        pqcVar3.S.addView(pqcVar3.U, sye.k(0.0f, 8.0f, 0.0f, 0.0f, -2, -2));
        pqcVar3.S.setPadding(ol.M(18.0f), ol.M(80.0f), ol.M(18.0f), ol.M(18.0f));
        int i5 = 0;
        while (i5 < 4) {
            af0 af0Var = new af0(activity);
            af0[] af0VarArr = pqcVar3.W;
            af0VarArr[i5] = af0Var;
            af0VarArr[i5].getImageReceiver().S0 = true;
            pqcVar3.O.addView(af0VarArr[i5], sye.k(i5 == 0 ? 0.0f : 6.0f, 0.0f, 0.0f, 0.0f, 25, 25));
            i5++;
        }
        lqc lqcVar = new lqc(pqcVar3, activity);
        pqcVar3.Y = lqcVar;
        lqcVar.setOrientation(1);
        pqcVar3.Y.setFocusable(true);
        pqcVar3.Y.setFocusableInTouchMode(true);
        pqcVar3.E = new ur5(activity);
        oc0 oc0Var = new oc0((rtb) null);
        oc0Var.q(user);
        ur5 ur5Var = pqcVar3.E;
        int i6 = pqcVar3.a;
        ur5Var.b.n(cr5.m(i6, 0, user), null, oc0Var, user);
        pqcVar3.E.setRoundRadius(ol.M(135.0f) / 2);
        TextView textView2 = new TextView(activity);
        pqcVar3.F = textView2;
        textView2.setTextSize(1, 28.0f);
        pqcVar3.F.setText(sx3.m(ix2.m(0, user.first_name, user.last_name), pqcVar3.F.getPaint().getFontMetricsInt(), false, null, 0));
        pqcVar3.F.setMaxLines(2);
        pqcVar3.F.setEllipsize(TextUtils.TruncateAt.END);
        pqcVar3.F.setTextColor(-1);
        pqcVar3.F.setGravity(1);
        pqcVar3.F.setImportantForAccessibility(2);
        pqcVar3.Y.addView(pqcVar3.F, sye.t(-2, -2, 1, 8, 0, 8, 6));
        gsc gscVar = new gsc(activity);
        gscVar.a = new TextView[2];
        int i7 = 0;
        for (int i8 = 2; i7 < i8; i8 = 2) {
            gscVar.a[i7] = new TextView(activity);
            gscVar.a[i7].setTextSize(1, 15.0f);
            gscVar.a[i7].setTextColor(-1);
            gscVar.a[i7].setGravity(1);
            gscVar.addView(gscVar.a[i7]);
            i7++;
        }
        FrameLayout frameLayout2 = new FrameLayout(activity);
        gscVar.c = frameLayout2;
        kt8 kt8Var = new kt8(gscVar, activity, lpcVar);
        kt8Var.setTextSize(1, 15.0f);
        kt8Var.setTextColor(-1);
        kt8Var.setGravity(1);
        kt8Var.setPadding(ol.M(12.0f), ol.M(2.0f), ol.M(12.0f), ol.M(2.0f));
        kt8Var.setText(of6.M0(2131742855, null));
        frameLayout2.addView(kt8Var, sye.d(-2, -2.0f, 1, 0.0f, 0.0f, 0.0f, 0.0f));
        frameLayout2.setVisibility(8);
        gscVar.addView(frameLayout2, sye.d(-1, -2.0f, 0, 0.0f, 44.0f, 0.0f, 0.0f));
        TextView textView3 = new TextView(activity);
        gscVar.b = textView3;
        textView3.setTextSize(1, 15.0f);
        textView3.setTextColor(-1);
        textView3.setGravity(1);
        gscVar.addView(textView3, sye.d(-1, -2.0f, 0, 0.0f, 22.0f, 0.0f, 0.0f));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(of6.M0(2131742891, null));
        SpannableString spannableString = new SpannableString(".");
        spannableString.setSpan(new tpc(new View[]{textView3}), 0, 1, 33);
        spannableStringBuilder.append((CharSequence) spannableString);
        textView3.setText(spannableStringBuilder);
        textView3.setVisibility(8);
        ksc kscVar = new ksc(activity);
        gscVar.d = kscVar;
        gscVar.addView(kscVar, sye.c(-2.0f, -1));
        pqcVar3.G = gscVar;
        WeakHashMap weakHashMap2 = jnc.a;
        gscVar.setImportantForAccessibility(4);
        pqcVar3.Y.addView(pqcVar3.G, sye.t(-2, -2, 1, 0, 0, 0, 6));
        if (sharedState != null && sharedState.getUser() != null && sharedState.isConference() && sharedState.getGroupCall() != null) {
            oqc oqcVar = new oqc(activity);
            pqcVar3.H = oqcVar;
            long j = sharedState.getUser().id;
            ArrayList<TLRPC.GroupCallParticipant> groupParticipants = sharedState.getGroupParticipants();
            int i9 = sharedState.getGroupCall().participants_count;
            if (groupParticipants != null) {
                size = groupParticipants.size();
            } else if (i9 <= 0) {
                oqcVar.setVisibility(8);
                pqcVar3.Y.addView(pqcVar3.H, sye.k(0.0f, 22.0f, 0.0f, 0.0f, -1, 30));
            } else {
                size = 0;
            }
            int max = Math.max(i9, size);
            int min = Math.min(3, groupParticipants == null ? 0 : groupParticipants.size());
            fd0 fd0Var = oqcVar.b;
            fd0Var.i(min);
            int i10 = 0;
            while (i10 < min) {
                fd0Var.j(i10, i6, yg7.s1(i6).b2(uh3.n(groupParticipants.get(i10).peer)));
                i10++;
                j = j;
            }
            long j2 = j;
            fd0Var.a(false, true);
            if (max == 1 && (groupParticipants == null || groupParticipants.size() == 0 || (groupParticipants.size() == 1 && uh3.n(groupParticipants.get(0).peer) == j2))) {
                oqcVar.setVisibility(8);
            } else {
                oqcVar.c = new mqb(of6.H(',', "Participants", max), 14.0f, ol.o());
                oqcVar.setVisibility(0);
                oqcVar.invalidate();
            }
            pqcVar3.Y.addView(pqcVar3.H, sye.k(0.0f, 22.0f, 0.0f, 0.0f, -1, 30));
        }
        pqcVar3.Y.setClipChildren(false);
        pqcVar3.Y.setClipToPadding(false);
        pqcVar3.Y.setPadding(0, 0, 0, ol.M(15.0f));
        pqcVar3.V = new u54(activity);
        pqcVar3.R = new gp0(activity, lpcVar);
        pqcVar3.V.setAlpha(0.0f);
        pqcVar3.R.setVisibility(8);
        kqcVar.addView(pqcVar3.E, sye.d(ds7.h3, 204.0f, 1, 0.0f, 93.0f, 0.0f, 0.0f));
        kqcVar.addView(pqcVar3.Y, sye.d(-1, -2.0f, 0, 0.0f, 135.0f, 0.0f, 0.0f));
        kqcVar.addView(pqcVar3.P, sye.d(-2, -2.0f, 1, 0.0f, 0.0f, 0.0f, 0.0f));
        kqcVar.addView(pqcVar3.S, sye.d(ds7.a5, -2.0f, 49, 0.0f, 118.0f, 0.0f, 0.0f));
        kqcVar.addView(pqcVar3.O, sye.d(-2, -2.0f, 1, 0.0f, 0.0f, 0.0f, 0.0f));
        kqcVar.addView(pqcVar3.V, sye.d(-1, 52.0f, 5, 0.0f, 0.0f, 0.0f, 0.0f));
        kqcVar.addView(pqcVar3.R, sye.d(-1, -2.0f, 3, 0.0f, 380.0f, 0.0f, 0.0f));
        pqcVar3.j0 = new mpc(activity);
        pqcVar3.e = new gtc(activity, lpcVar);
        pqcVar3.f = new gtc(activity, lpcVar);
        pqcVar3.h = new gtc(activity, lpcVar);
        pqcVar3.n = new mqc(activity, 52.0f);
        pqcVar3.e.setTranslationY(ol.M(100.0f));
        pqcVar3.e.setScaleX(0.0f);
        pqcVar3.e.setScaleY(0.0f);
        pqcVar3.e.animate().setStartDelay(150L).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(250L).start();
        pqcVar3.f.setTranslationY(ol.M(100.0f));
        pqcVar3.f.setScaleX(0.0f);
        pqcVar3.f.setScaleY(0.0f);
        pqcVar3.f.animate().setStartDelay(166L).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(250L).start();
        pqcVar3.h.setTranslationY(ol.M(100.0f));
        pqcVar3.h.setScaleX(0.0f);
        pqcVar3.h.setScaleY(0.0f);
        pqcVar3.h.animate().setStartDelay(182L).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(250L).start();
        pqcVar3.n.setTranslationY(ol.M(100.0f));
        pqcVar3.n.setScaleX(0.0f);
        pqcVar3.n.setScaleY(0.0f);
        pqcVar3.n.animate().setStartDelay(198L).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(250L).start();
        pqcVar3.j0.addView(pqcVar3.e);
        pqcVar3.j0.addView(pqcVar3.f);
        pqcVar3.j0.addView(pqcVar3.h);
        pqcVar3.j0.addView(pqcVar3.n);
        o4 o4Var = new o4(activity);
        pqcVar3.f0 = o4Var;
        o4Var.setListener(new nqc(pqcVar3));
        pqcVar3.f0.setScaleX(1.15f);
        pqcVar3.f0.setScaleY(1.15f);
        kqcVar.addView(pqcVar3.j0, sye.e(-1, -2, 80));
        float f = ol.P1() ? 100 : 27;
        kqcVar.addView(pqcVar3.f0, sye.d(-1, 186.0f, 80, f, 0.0f, f, 0.0f));
        ImageView imageView = new ImageView(activity);
        pqcVar3.J = imageView;
        imageView.setBackground(wtb.f0(lo2.o(-1, 76), 1, -1));
        pqcVar3.J.setImageResource(R.drawable.msg_addcontact);
        pqcVar3.J.setPadding(ol.M(16.0f), ol.M(16.0f), ol.M(16.0f), ol.M(16.0f));
        kqcVar.addView(pqcVar3.J, sye.e(56, 56, 53));
        d5f.a(pqcVar3.J);
        ImageView imageView2 = new ImageView(activity);
        pqcVar3.I = imageView2;
        imageView2.setBackground(wtb.f0(lo2.o(-1, 76), 1, -1));
        pqcVar3.I.setImageResource(R.drawable.msg_call_minimize_shadow);
        pqcVar3.I.setPadding(ol.M(16.0f), ol.M(16.0f), ol.M(16.0f), ol.M(16.0f));
        pqcVar3.I.setContentDescription(of6.M0(2131753741, null));
        kqcVar.addView(pqcVar3.I, sye.e(56, 56, 51));
        d5f.a(pqcVar3.I);
        b51 b51Var = new b51((Context) activity, (byte) 5);
        pqcVar3.L = b51Var;
        b51Var.setContentDescription(of6.M0(2131742877, null));
        pqcVar3.L.setBackground(wtb.f0(lo2.o(-1, 76), 1, -1));
        pqcVar3.L.setPadding(ol.M(12.0f), ol.M(12.0f), ol.M(12.0f), ol.M(12.0f));
        kqcVar.addView(pqcVar3.L, sye.d(56, 56.0f, 53, 0.0f, 56.0f, 0.0f, 0.0f));
        pqcVar3.L.setAlpha(0.0f);
        pqcVar3.L.setOnClickListener(new aqc(pqcVar3, (byte) 5));
        byte b2 = 6;
        pqcVar3.I.setOnClickListener(new aqc(pqcVar3, b2));
        pqcVar3.J.setOnClickListener(new znb(pqcVar3, activity, (byte) 15));
        if (pqcVar3.u0.b) {
            pqcVar3.I.setVisibility(8);
            pqcVar3.J.setVisibility(8);
        }
        crc crcVar = new crc(activity);
        crcVar.a = new HashMap();
        crcVar.b = new ArrayList();
        crcVar.c = new ArrayList();
        TextPaint textPaint = new TextPaint();
        crcVar.r = textPaint;
        crcVar.setOrientation(1);
        crcVar.n = lpcVar;
        TransitionSet transitionSet = new TransitionSet();
        crcVar.d = transitionSet;
        byte b3 = 5;
        transitionSet.addTransition(new Fade(2).setDuration(150L)).addTransition(new ChangeBounds().setDuration(200L)).addTransition(new h7(b3).setDuration(200L));
        transitionSet.setOrdering(0);
        textPaint.setTextSize(ol.M(14.0f));
        pqcVar3.M0 = crcVar;
        crcVar.setGravity(80);
        pqcVar3.M0.setOnViewsUpdated(new zpc(pqcVar3, b3));
        kqcVar.addView(pqcVar3.M0, sye.d(-1, 200.0f, 80, 16.0f, 0.0f, 16.0f, 0.0f));
        zsc zscVar = new zsc(activity, 3, lpcVar, true);
        zscVar.q(true);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        zscVar.L = alignment;
        zscVar.d = -1L;
        zscVar.r0 = new zpc(pqcVar3, b2);
        zscVar.U = true;
        zscVar.h = ol.M(320.0f);
        zscVar.e = true;
        zscVar.n(10.0f, 6.0f, 10.0f, 6.0f);
        zscVar.r(8.0f);
        pqcVar3.N0 = zscVar;
        zscVar.u(of6.M0(2131743893, null));
        kqcVar.addView(pqcVar3.N0, sye.d(-2, -2.0f, 80, 19.0f, 0.0f, 19.0f, 0.0f));
        zsc zscVar2 = new zsc(activity, 1, lpcVar, false);
        zscVar2.q(true);
        zscVar2.L = alignment;
        zscVar2.d = 4000L;
        zscVar2.U = true;
        zscVar2.h = ol.M(320.0f);
        zscVar2.e = true;
        zscVar2.n(10.0f, 6.0f, 10.0f, 6.0f);
        zscVar2.r(8.0f);
        pqcVar3.O0 = zscVar2;
        zscVar2.u(of6.M0(2131742940, null));
        kqcVar.addView(pqcVar3.O0, sye.d(-2, -2.0f, 1, 0.0f, 0.0f, 0.0f, 0.0f));
        pqcVar3.y();
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            if (!pqcVar3.U0) {
                TL_phone.PhoneCall phoneCall = sharedInstance.privateCall;
                pqcVar3.U0 = phoneCall != null && phoneCall.video;
            }
            pqcVar3.f();
        }
        iqcVar2.addView(kqcVar);
        if (z) {
            pqcVar3.F0 = 0.0f;
            pqcVar3.I0 = true;
            VoIPService sharedInstance2 = VoIPService.getSharedInstance();
            if (sharedInstance2 != null && sharedInstance2.getVideoState(false) == 2) {
                pqcVar3.d0.setStub(grc.d().s);
                pqcVar3.e0.setStub(grc.d().r);
            }
            pqcVar3.u0.setAlpha(0.0f);
            pqcVar3.y();
            pqcVar3.E0 = true;
            grc.T = true;
            if (grc.V != null) {
                grc.U.getClass();
                throw null;
            }
            pqcVar3.L0.d();
            ol.e3(new zpc(pqcVar3, (byte) 11), 32L);
        } else {
            pqcVar3.F0 = 1.0f;
            pqcVar3.x();
        }
        hrc.c();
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
        float f7 = grc.d().d.x + grc.d().F;
        float f8 = grc.d().d.y + grc.d().G;
        final float x = this.Z.getX();
        final float y = this.Z.getY();
        final float scaleX = this.Z.getScaleX();
        grc.U.getClass();
        final float measuredWidth2 = f7 - ((this.d0.getMeasuredWidth() - (this.d0.getMeasuredWidth() * 0.25f)) / 2.0f);
        final float measuredHeight2 = f8 - ((this.d0.getMeasuredHeight() - (this.d0.getMeasuredHeight() * 0.25f)) / 2.0f);
        boolean z4 = this.m0;
        wpc wpcVar = this.Z;
        final float f9 = 0.0f;
        if (z4) {
            int measuredWidth3 = wpcVar.getMeasuredWidth();
            if (!this.n0 || measuredWidth3 == 0) {
                c = 0;
                f5 = 0.0f;
                measuredWidth = 1.0f;
                f6 = 1.0f;
                z3 = false;
            } else {
                f5 = (this.u0.getMeasuredWidth() / measuredWidth3) * 0.25f * 0.4f;
                c = 0;
                measuredWidth = cq1.v(grc.d().f, 0.25f, 0.4f, (grc.d().f * 0.25f) + (f7 - ((this.Z.getMeasuredWidth() - (this.Z.getMeasuredWidth() * f5)) / 2.0f))) - ol.M(4.0f);
                f6 = cq1.v(grc.d().h, 0.25f, 0.4f, (grc.d().h * 0.25f) + (f8 - ((this.Z.getMeasuredHeight() - (this.Z.getMeasuredHeight() * f5)) / 2.0f))) - ol.M(4.0f);
                z3 = true;
            }
            float f10 = f5;
            measuredHeight = f6;
            z2 = z3;
            f = f10;
        } else {
            c = 0;
            measuredWidth = f7 - ((wpcVar.getMeasuredWidth() - (this.Z.getMeasuredWidth() * 0.25f)) / 2.0f);
            measuredHeight = f8 - ((this.Z.getMeasuredHeight() - (this.Z.getMeasuredHeight() * 0.25f)) / 2.0f);
            f = 0.25f;
            z2 = true;
        }
        final float f11 = measuredWidth;
        final float M = this.m0 ? ol.M(4.0f) : 0.0f;
        final float M2 = (ol.M(4.0f) * 1.0f) / f;
        if (this.m0) {
            grc.U.getClass();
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
            this.d0.setRoundCorners((ol.M(6.0f) * 1.0f) / 0.25f);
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
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: dqc
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float f13 = 1.0f - floatValue;
                pqc pqcVar = pqc.this;
                pqcVar.F0 = f13;
                pqcVar.x();
                if (z2) {
                    float f14 = (f * floatValue) + (scaleX * f13);
                    pqcVar.Z.setScaleX(f14);
                    pqcVar.Z.setScaleY(f14);
                    pqcVar.Z.setTranslationX((f11 * floatValue) + (x * f13));
                    pqcVar.Z.setTranslationY((measuredHeight * floatValue) + (y * f13));
                    pqcVar.Z.setCornerRadius((M2 * floatValue) + (M * f13));
                    pqcVar.Z.setAlpha((f9 * floatValue) + (1.0f * f13));
                }
                float f15 = (f12 * floatValue) + (1.0f * f13);
                pqcVar.d0.setScaleX(f15);
                pqcVar.d0.setScaleY(f15);
                float f16 = 0.0f * f13;
                float f17 = (measuredWidth2 * floatValue) + f16;
                float f18 = (measuredHeight2 * floatValue) + f16;
                pqcVar.d0.setTranslationX(f17);
                pqcVar.d0.setTranslationY(f18);
                pqcVar.d0.setRoundCorners(((ol.M(4.0f) * floatValue) * 1.0f) / f15);
                if (!pqcVar.Z.Q) {
                    pqcVar.e0.d(false, floatValue);
                }
                pqcVar.u0.invalidate();
            }
        });
        return ofFloat;
    }

    public final void b() {
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().unregisterStateListener(this);
        }
        ds7.e().n(this, ds7.R4);
        ds7.f(this.a).n(this, ds7.P4);
        ds7.e().n(this, ds7.l4);
        ds7.e().n(this, ds7.D2);
        ds7.e().n(this, ds7.J5);
        shc shcVar = this.N;
        if (shcVar != null) {
            shcVar.dismiss();
            this.N = null;
        }
    }

    public final void c(boolean z) {
        ValueAnimator ofFloat;
        if (this.B0 && this.C0 != z && this.x0) {
            this.C0 = z;
            vsc vscVar = this.x;
            byte b = 1;
            if (vscVar.L && z != vscVar.F) {
                vscVar.F = z;
                float[] fArr = {1.0f, 0.0f};
                if (z) {
                    // fill-array-data instruction
                    fArr[0] = 0.0f;
                    fArr[1] = 1.0f;
                    ofFloat = ValueAnimator.ofFloat(fArr);
                } else {
                    ofFloat = ValueAnimator.ofFloat(fArr);
                }
                vscVar.c = ofFloat;
                ofFloat.addUpdateListener(new usc(vscVar, b));
                vscVar.c.setInterpolator(j63.f);
                vscVar.c.setDuration(200L);
                vscVar.c.start();
            }
            if (z) {
                int i = lka.a1;
                if (i < 2) {
                    lka.a1 = i + 2;
                    SharedPreferences.Editor edit = yg7.e1().edit();
                    edit.putInt("callEncryptionHintDisplayedCount", lka.a1);
                    edit.apply();
                }
                this.O0.f(true);
                ol.r(this.S0);
                this.R0 = false;
                if (this.E.getVisibility() == 0) {
                    this.E.animate().setStartDelay(0L).translationY(ol.M(48.0f)).scaleY(0.1f).scaleX(0.1f).alpha(0.0f).setDuration(200L).setInterpolator(j63.f).start();
                }
                this.P.animate().setListener(null).cancel();
                this.P.setVisibility(0);
                this.P.setAlpha(0.0f);
                this.P.setScaleX(0.3f);
                this.P.setScaleY(0.3f);
                this.P.animate().alpha(1.0f).scaleY(1.0f).scaleX(1.0f).setDuration(340L).setInterpolator(j63.g).start();
                ViewPropertyAnimator translationY = this.O.animate().scaleX(1.72f).scaleY(1.72f).translationY(ol.M(140.0f));
                j63 j63Var = j63.f;
                np8.t(translationY, j63Var, 400L);
                this.S.animate().setListener(null).cancel();
                this.S.setVisibility(0);
                this.S.setTranslationY(-ol.M(120.0f));
                this.S.setScaleX(0.7f);
                this.S.setScaleY(0.7f);
                this.S.setAlpha(0.0f);
                this.S.animate().alpha(1.0f).translationY(0.0f).scaleX(1.0f).scaleY(1.0f).setDuration(400L).setListener(new eqc(this, (byte) 3)).setInterpolator(j63Var).start();
            } else {
                if (this.E.getVisibility() == 0) {
                    this.E.animate().setStartDelay(50L).translationY(0.0f).scaleX(1.0f).scaleY(1.0f).alpha(1.0f).setDuration(250L).setInterpolator(j63.f).start();
                }
                this.P.animate().setListener(null).cancel();
                ViewPropertyAnimator duration = this.P.animate().alpha(0.0f).scaleY(0.3f).scaleX(0.3f).setDuration(230L);
                j63 j63Var2 = j63.f;
                duration.setInterpolator(j63Var2).setListener(new zh4(this.P)).start();
                this.O.animate().scaleX(1.0f).scaleY(1.0f).translationY(0.0f).setInterpolator(j63Var2).setDuration(280L).start();
                this.S.animate().setListener(null).cancel();
                this.S.animate().alpha(0.0f).scaleY(0.7f).scaleX(0.7f).translationY(-ol.M(120.0f)).setListener(new eqc(this, (byte) 4)).setDuration(250L).setInterpolator(j63Var2).start();
            }
            this.q0 = this.p0;
            y();
        }
    }

    public final void d() {
        this.u0.b();
    }

    @Override // zr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ds7.P4) {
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
        if (i == ds7.l4) {
            v(true);
            return;
        }
        if (i == ds7.D2) {
            this.u0.b();
            return;
        }
        if (i == ds7.R4) {
            this.E.setAmplitude(((Float) objArr[0]).floatValue() * 15.0f);
            return;
        }
        if (i == ds7.J5) {
            boolean booleanValue = ((Boolean) objArr[0]).booleanValue();
            this.g0 = booleanValue;
            if (booleanValue) {
                this.E.b(true, true);
            }
        }
    }

    public final void e() {
        pqc pqcVar;
        byte b = 0;
        if (this.g1) {
            this.g1 = false;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
            this.i1 = ofFloat;
            pqcVar = this;
            ofFloat.addUpdateListener(new sv4(pqcVar, this.f1, this.Y0, this.Z0, (byte) 2));
            pqcVar.i1.addListener(new eqc(pqcVar, b));
            pqcVar.i1.setDuration(350L);
            pqcVar.i1.setInterpolator(j63.f);
            pqcVar.i1.start();
        } else {
            pqcVar = this;
        }
        pqcVar.h1 = false;
        pqcVar.a1 = false;
    }

    public final void f() {
        this.e0.d.b(VideoCapturerDevice.getEglBase().getEglBaseContext(), new fqc(this));
        this.d0.d.c(VideoCapturerDevice.getEglBase().getEglBaseContext(), new gqc(this), EglBase.CONFIG_PLAIN, new qqc());
        this.c0.b(VideoCapturerDevice.getEglBase().getEglBaseContext(), null);
    }

    public final void g() {
        if (this.G0 || this.E0) {
            return;
        }
        jqc jqcVar = this.o0;
        if (jqcVar != null) {
            jqcVar.a(false, false);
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
                pqc pqcVar = m1;
                grc.f(pqcVar.b, pqcVar.a, pqcVar.u0.getMeasuredWidth(), measuredHeight, 1);
                WindowInsets windowInsets = m1.r0;
                if (windowInsets != null) {
                    grc.W = windowInsets.getSystemWindowInsetTop();
                    m1.r0.getSystemWindowInsetBottom();
                }
            }
            if (grc.d() != null) {
                ViewPropertyAnimator duration = this.L.animate().alpha(0.0f).setDuration(150L);
                j63 j63Var = j63.f;
                duration.setInterpolator(j63Var).start();
                this.I.animate().alpha(0.0f).setDuration(150L).setInterpolator(j63Var).start();
                this.J.animate().alpha(0.0f).setDuration(150L).setInterpolator(j63Var).start();
                this.O.animate().alpha(0.0f).setDuration(150L).setInterpolator(j63Var).start();
                this.Y.animate().alpha(0.0f).setDuration(150L).setInterpolator(j63Var).start();
                this.j0.animate().alpha(0.0f).setDuration(350L).setInterpolator(j63Var).start();
                this.h0.animate().alpha(0.0f).setDuration(350L).setInterpolator(j63Var).start();
                this.i0.animate().alpha(0.0f).setDuration(350L).setInterpolator(j63Var).start();
                this.a0.animate().alpha(0.0f).setDuration(350L).setInterpolator(j63Var).start();
                this.M0.animate().alpha(0.0f).setDuration(350L).setInterpolator(j63Var).start();
                grc.T = true;
                this.E0 = true;
                ValueAnimator a = a(false);
                this.L0.d();
                a.addListener(new eqc(this, b));
                a.setDuration(350L);
                a.setInterpolator(j63Var);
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
        this.n.c(R.drawable.calls_decline, -1, -1041108, 1.0f, true, of6.M0(2131743049, null), false, false);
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
        final int M = ol.M(24.0f);
        final int M2 = ol.M(62.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: bqc
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator3) {
                float floatValue = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                pqc pqcVar = pqc.this;
                pqcVar.f0.setTranslationY(M2 * floatValue);
                int i = (int) (marginEnd - ((r0 + M) * floatValue));
                ViewGroup.MarginLayoutParams marginLayoutParams2 = marginLayoutParams;
                marginLayoutParams2.leftMargin = i;
                marginLayoutParams2.rightMargin = i;
                pqcVar.f0.requestLayout();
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
        animatorSet.addListener(new zi8((Object) this, (Object) runnable, (byte) 22));
        animatorSet.start();
        ol.e3(new zpc(this, (byte) 7), 133L);
    }

    public final void j(gtc gtcVar, VoIPService voIPService) {
        if (!this.n0) {
            gtcVar.d(2, false, false);
            gtcVar.setOnBtnClickedListener(null);
            gtcVar.setEnabled(false);
        } else {
            gtcVar.setEnabled(true);
            if (voIPService.isFrontFaceCamera()) {
                gtcVar.d(2, !voIPService.isSwitchingCamera(), false);
            } else {
                gtcVar.d(2, voIPService.isSwitchingCamera(), false);
            }
            gtcVar.setOnBtnClickedListener(new n98((Object) this, (Object) voIPService, (Object) gtcVar, (byte) 19));
        }
    }

    public final void k(gtc gtcVar, VoIPService voIPService, boolean z) {
        gtcVar.d(1, voIPService.isMicMute(), false);
        wpc wpcVar = this.Z;
        boolean isMicMute = voIPService.isMicMute();
        ValueAnimator valueAnimator = wpcVar.g0;
        if (z) {
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(wpcVar.L, isMicMute ? 1.0f : 0.0f);
            wpcVar.g0 = ofFloat;
            ofFloat.addUpdateListener(wpcVar.h0);
            wpcVar.g0.setDuration(150L);
            wpcVar.g0.start();
        } else {
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            wpcVar.L = isMicMute ? 1.0f : 0.0f;
            wpcVar.invalidate();
        }
        gtcVar.setOnBtnClickedListener(new ypc(this, (byte) 4));
    }

    public final void l(final gtc gtcVar, final VoIPService voIPService) {
        VoipAudioManager voipAudioManager = VoipAudioManager.get();
        final int i = 0;
        if (voIPService.isBluetoothOn()) {
            gtcVar.d(4, false, false);
            i = 2;
        } else if (voipAudioManager.isSpeakerphoneOn()) {
            gtcVar.d(5, true, false);
        } else {
            gtcVar.d(5, false, false);
            i = 1;
        }
        gtcVar.setEnabled(true);
        gtcVar.setOnBtnClickedListener(new etc() { // from class: cqc
            @Override // etc
            public final void c(ftc ftcVar) {
                if (VoIPService.getSharedInstance() != null) {
                    pqc pqcVar = pqc.this;
                    ol.r(pqcVar.S0);
                    pqcVar.R0 = false;
                    VoIPService.getSharedInstance().toggleSpeakerphoneOrShowRouteSheet(pqcVar.b, false, Integer.valueOf(i));
                    pqcVar.l(gtcVar, voIPService);
                }
            }
        });
    }

    public final void m(gtc gtcVar, VoIPService voIPService, boolean z) {
        if (!((this.n0 || this.m0) ? true : voIPService.isVideoAvailable())) {
            gtcVar.d(3, true, false);
            gtcVar.setOnClickListener(null);
            gtcVar.setEnabled(false);
            return;
        }
        if (!this.n0) {
            gtcVar.d(3, true, z);
        } else if (voIPService.isScreencast()) {
            gtcVar.d(3, false, z);
        } else {
            gtcVar.d(3, false, z);
        }
        gtcVar.setOnBtnClickedListener(new ypc(this, (byte) 5));
        gtcVar.setEnabled(true);
    }

    public final void o(boolean z, boolean z2) {
        boolean z3 = (this.n0 || this.m0) ? false : true;
        ur5 ur5Var = this.E;
        byte b = 8;
        if (!z) {
            ur5Var.animate().setListener(null).cancel();
            this.E.setTranslationY(0.0f);
            this.E.setAlpha(1.0f);
            this.E.setScaleX(1.0f);
            this.E.setScaleY(1.0f);
            this.E.setVisibility(z3 ? 0 : 8);
        } else if (z3) {
            if (ur5Var.getTag() == null) {
                this.E.animate().setListener(null).cancel();
                this.E.setVisibility(0);
                if (!this.C0) {
                    ur5 ur5Var2 = this.E;
                    if (z2) {
                        ur5Var2.setAlpha(0.0f);
                        this.E.animate().alpha(1.0f).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(150L).setInterpolator(j63.f).start();
                    } else {
                        ur5Var2.setAlpha(0.0f);
                        this.E.setTranslationY(-ol.M(135.0f));
                        this.E.animate().alpha(1.0f).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(150L).setInterpolator(j63.f).start();
                    }
                } else if (z2) {
                    this.E.setAlpha(0.0f);
                    this.E.setTranslationY(ol.M(48.0f));
                    this.E.setScaleX(0.1f);
                    this.E.setScaleY(0.1f);
                }
            }
        } else if (ur5Var.getTag() != null) {
            this.E.animate().setListener(null).cancel();
            this.E.setTranslationY(0.0f);
            this.E.animate().alpha(0.0f).setDuration(150L).scaleX(0.1f).scaleY(0.1f).setInterpolator(j63.f).setListener(new eqc(this, b)).start();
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
        hrc.c();
        y();
    }

    @Override // org.telegram.messenger.voip.VoIPService.StateListener
    public final void onSignalBarsCountChanged(int i) {
        ysc yscVar;
        if (i > 0) {
            this.j1 = true;
        }
        if (this.G == null || (yscVar = this.w) == null) {
            return;
        }
        int i2 = yscVar.W;
        if ((i2 == 2 || i2 == 3) && this.j1) {
            ol.e3(new mi7((Object) this, i, (byte) 28), 400L);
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
        u73 u73Var = new u73(0, null, this.b);
        boolean[] zArr = new boolean[3];
        u73Var.S = of6.M0(2131743046, null);
        u73Var.U = charSequence;
        u73Var.m0 = of6.M0(2131747545, null);
        u73Var.n0 = null;
        u73Var.show();
        for (int i = 0; i < 3; i++) {
            if (zArr[i] && (textView = (TextView) u73Var.c(-(i + 1))) != null) {
                uub.X(textView, wtb.q7, u73Var.j1);
            }
        }
        u73Var.setCanceledOnTouchOutside(true);
        u73Var.setOnDismissListener(new if8(this, (byte) 15));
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
        wpc wpcVar = this.Z;
        if (i != 0) {
            boolean z2 = (wpcVar.getTag() == null || ((Integer) this.Z.getTag()).intValue() == 0) ? false : z;
            wpc wpcVar2 = this.Z;
            if (!z) {
                wpcVar2.setVisibility(0);
            } else if (wpcVar2.getTag() != null && ((Integer) this.Z.getTag()).intValue() == 0) {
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
                animatorSet3.playTogether(ObjectAnimator.ofFloat(this.Z, (Property<wpc, Float>) View.ALPHA, 0.0f, 1.0f), ObjectAnimator.ofFloat(this.Z, (Property<wpc, Float>) View.SCALE_X, 0.7f, 1.0f), ObjectAnimator.ofFloat(this.Z, (Property<wpc, Float>) View.SCALE_Y, 0.7f, 1.0f));
                this.A0 = animatorSet3;
                animatorSet3.setDuration(150L).start();
            }
            if (this.Z.getTag() == null || ((Integer) this.Z.getTag()).intValue() != 2) {
                wpc wpcVar3 = this.Z;
                if (wpcVar3.E < 0.0f) {
                    wpcVar3.d(1.0f, 1.0f);
                    this.b0 = true;
                }
            }
            this.Z.c(i == 2, z2);
            this.b0 = i != 2;
        } else if (!z) {
            wpcVar.setVisibility(8);
        } else if (wpcVar.getTag() != null && ((Integer) this.Z.getTag()).intValue() != 0) {
            AnimatorSet animatorSet4 = this.A0;
            if (animatorSet4 != null) {
                animatorSet4.removeAllListeners();
                this.A0.cancel();
            }
            AnimatorSet animatorSet5 = new AnimatorSet();
            wpc wpcVar4 = this.Z;
            animatorSet5.playTogether(ObjectAnimator.ofFloat(wpcVar4, (Property<wpc, Float>) View.ALPHA, wpcVar4.getAlpha(), 0.0f));
            if (this.Z.getTag() != null && ((Integer) this.Z.getTag()).intValue() == 2) {
                wpc wpcVar5 = this.Z;
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(wpcVar5, (Property<wpc, Float>) View.SCALE_X, wpcVar5.getScaleX(), 0.7f);
                wpc wpcVar6 = this.Z;
                animatorSet5.playTogether(ofFloat, ObjectAnimator.ofFloat(wpcVar6, (Property<wpc, Float>) View.SCALE_Y, wpcVar6.getScaleX(), 0.7f));
            }
            this.A0 = animatorSet5;
            animatorSet5.addListener(new eqc(this, (byte) 7));
            this.A0.setDuration(250L).setInterpolator(j63.f);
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
        s2c s2cVar = this.Q0;
        if (z) {
            if (!z2) {
                this.N0.f(true);
                this.O0.f(true);
                ViewPropertyAnimator translationY = this.F.animate().alpha(1.0f).setDuration(150L).translationY(0.0f);
                j63 j63Var = j63.f;
                translationY.setInterpolator(j63Var).start();
                this.G.animate().alpha(1.0f).setDuration(150L).translationY(0.0f).setInterpolator(j63Var).start();
                this.L.animate().alpha(1.0f).translationY(0.0f).setDuration(150L).setInterpolator(j63Var).start();
                this.I.animate().alpha(1.0f).translationY(0.0f).setDuration(150L).setInterpolator(j63Var).start();
                this.J.animate().alpha(1.0f).translationY(0.0f).setDuration(150L).setInterpolator(j63Var).start();
                this.O.animate().alpha(1.0f).translationY(0.0f).setDuration(150L).setInterpolator(j63Var).start();
                this.j0.animate().alpha(1.0f).translationY(0.0f).setDuration(150L).setInterpolator(j63Var).start();
                this.h0.animate().alpha(1.0f).setDuration(150L).setInterpolator(j63Var).start();
                this.i0.animate().alpha(1.0f).setDuration(150L).setInterpolator(j63Var).start();
                ValueAnimator ofFloat = ValueAnimator.ofFloat(this.y0, 1.0f);
                this.P0 = ofFloat;
                ofFloat.addUpdateListener(s2cVar);
                this.P0.setDuration(150L).setInterpolator(j63Var);
                this.P0.start();
                this.j0.setEnabled(true);
            }
        } else if (z2) {
            ViewPropertyAnimator duration = this.L.animate().alpha(0.0f).translationY(-ol.M(10.0f)).setDuration(150L);
            j63 j63Var2 = j63.f;
            duration.setInterpolator(j63Var2).start();
            this.I.animate().alpha(0.0f).translationY(-ol.M(10.0f)).setDuration(150L).setInterpolator(j63Var2).start();
            this.J.animate().alpha(0.0f).translationY(-ol.M(10.0f)).setDuration(150L).setInterpolator(j63Var2).start();
            this.O.animate().alpha(0.0f).translationY(-ol.M(10.0f)).setDuration(150L).setInterpolator(j63Var2).start();
            this.F.animate().alpha(0.0f).setDuration(150L).translationY(-ol.M(10.0f)).setInterpolator(j63Var2).start();
            this.G.animate().alpha(0.0f).setDuration(150L).translationY(-ol.M(10.0f)).setInterpolator(j63Var2).start();
            this.j0.animate().alpha(0.0f).translationY(ol.M(10.0f)).setDuration(150L).setInterpolator(j63Var2).start();
            this.h0.animate().alpha(0.0f).setDuration(150L).setInterpolator(j63Var2).start();
            this.i0.animate().alpha(0.0f).setDuration(150L).setInterpolator(j63Var2).start();
            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(this.y0, 0.0f);
            this.P0 = ofFloat2;
            ofFloat2.addUpdateListener(s2cVar);
            this.P0.setDuration(150L).setInterpolator(j63Var2);
            this.P0.start();
            ol.r(this.S0);
            this.R0 = false;
            this.j0.setEnabled(false);
            this.O0.f(true);
            i = ds7.f2;
            this.x0 = z;
            iqc iqcVar = this.u0;
            if (z) {
                iqcVar.setSystemUiVisibility(iqcVar.getSystemUiVisibility() | 4);
            } else {
                iqcVar.setSystemUiVisibility(iqcVar.getSystemUiVisibility() & (-5));
            }
            this.M0.animate().translationY((-ol.M(16.0f)) - (this.x0 ? ol.M(80.0f) : 0)).setDuration(150L).setStartDelay(i).setInterpolator(j63.f).start();
        }
        i = 0;
        this.x0 = z;
        iqc iqcVar2 = this.u0;
        if (z) {
        }
        this.M0.animate().translationY((-ol.M(16.0f)) - (this.x0 ? ol.M(80.0f) : 0)).setDuration(150L).setStartDelay(i).setInterpolator(j63.f).start();
    }

    public final void s() {
        if (VoIPService.getSharedInstance() != null) {
            zpc zpcVar = this.S0;
            ol.r(zpcVar);
            this.R0 = false;
            if (this.z0 && this.x0) {
                ol.e3(zpcVar, 3000L);
                this.R0 = true;
            }
        }
    }

    public final void t() {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            if (this.w0.isTouchExplorationEnabled()) {
                this.s.announceForAccessibility(!this.n0 ? of6.M0(2131754727, null) : of6.M0(2131754728, null));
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
                jqc jqcVar = new jqc(this, this.s.getContext(), r0[0], r0[1]);
                this.o0 = jqcVar;
                WindowInsets windowInsets = this.r0;
                if (windowInsets != null) {
                    jqcVar.setBottomPadding(windowInsets.getSystemWindowInsetBottom());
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
                j63 j63Var = j63.f;
                transitionSet.addTransition(duration.setInterpolator(j63Var)).addTransition(new ChangeBounds().setDuration(250L).setInterpolator(j63Var));
                transitionSet.excludeChildren(msc.class, true);
                transitionSet.excludeChildren(gtc.class, true);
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
                this.n.c(R.drawable.calls_decline, -1, -1041108, 1.0f, true, of6.M0(2131743049, null), false, z);
                this.n.setOnClickListener(new aqc(this, null == true ? 1 : 0));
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
    /* JADX WARN: Type inference failed for: r0v17, types: [af0] */
    /* JADX WARN: Type inference failed for: r0v18, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r0v19 */
    /* JADX WARN: Type inference failed for: r0v20, types: [dm] */
    /* JADX WARN: Type inference failed for: r0v35 */
    /* JADX WARN: Type inference failed for: r2v19, types: [af0] */
    /* JADX WARN: Type inference failed for: r2v20, types: [af0] */
    /* JADX WARN: Type inference failed for: r2v3, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r2v5, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r2v6, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r2v7, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r2v8, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r2v9, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r3v12, types: [int] */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v25 */
    /* JADX WARN: Type inference failed for: r6v0, types: [af0[]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void v(boolean z) {
        VoIPService sharedInstance;
        byte[] bArr;
        ?? r6;
        Drawable[] drawableArr;
        boolean z2;
        ul ulVar;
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
            ue4.g(e, false);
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
                sx3.k(emojifyForCall[i2]);
                ox3 g = sx3.g(emojifyForCall[i2]);
                if (g != null) {
                    g.setBounds(z3 ? 1 : 0, z3 ? 1 : 0, ol.M(40.0f), ol.M(40.0f));
                    g.b();
                    int[] iArr = new int[1];
                    TextPaint textPaint = new TextPaint(1);
                    textPaint.setTextSize(ol.M(28.0f));
                    CharSequence m = sx3.m(emojifyForCall[i2], textPaint.getFontMetricsInt(), z3, iArr, z3 ? 1 : 0);
                    boolean z4 = m instanceof Spannable;
                    int i3 = this.a;
                    if (z4) {
                        Spannable spannable = (Spannable) m;
                        px3[] px3VarArr = (px3[]) spannable.getSpans(z3 ? 1 : 0, spannable.length(), px3.class);
                        om[] omVarArr = (om[]) spannable.getSpans(z3 ? 1 : 0, spannable.length(), om.class);
                        if (px3VarArr != null) {
                            if ((iArr[z3 ? 1 : 0] - px3VarArr.length) - (omVarArr == null ? z3 ? 1 : 0 : omVarArr.length) <= 0) {
                                int length = px3VarArr.length;
                                int i4 = z3 ? 1 : 0;
                                ?? r3 = z3;
                                while (i4 < length) {
                                    px3 px3Var = px3VarArr[i4];
                                    TLRPC.TL_inputStickerSetShortName tL_inputStickerSetShortName = new TLRPC.TL_inputStickerSetShortName();
                                    tL_inputStickerSetShortName.short_name = "StaticEmoji";
                                    TLRPC.TL_messages_stickerSet m0 = gw6.d0(i3).m0(tL_inputStickerSetShortName, Integer.valueOf((int) r3), false, true, new an9(this, (byte) 24));
                                    if (m0 != null) {
                                        String replace = px3Var.d.replace("️", "");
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
                                            if (TextUtils.equals(s87.V(document, null, null).replace("️", ""), replace)) {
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
                            if ((drawable instanceof dm) && ((dm) drawable).h() == document.id) {
                                r0 = (dm) drawableArr[i2];
                            } else {
                                dm dmVar = new dm(21, i3, document);
                                drawableArr[i2] = dmVar;
                                r0 = dmVar;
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
                if (drawable2 instanceof ox3) {
                    z2 = ((ox3) drawable2).a();
                } else {
                    if ((drawable2 instanceof dm) && (ulVar = ((dm) drawable2).k) != null) {
                        Drawable drawable3 = ulVar.b0;
                        if (!(drawable3 instanceof ox3) || ((ox3) drawable3).a()) {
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
                            np8.t(r6[i8].animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f), j63.k, 250L);
                        }
                    }
                }
                this.O0.postDelayed(new zpc(this, (byte) 9), 1000L);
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
        b51 b51Var = this.L;
        if (i2 != i) {
            ol.M3(b51Var, i);
        } else {
            b51Var.setImageResource(i);
        }
        this.K = i;
    }

    public final void x() {
        this.k0.setColor(lo2.o(-16777216, (int) (this.y0 * 102.0f * this.F0)));
        this.l0.setColor(lo2.o(-16777216, (int) (127.5f * this.F0)));
        kqc kqcVar = this.s;
        if (kqcVar != null) {
            kqcVar.invalidate();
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
        wpc wpcVar;
        wpc wpcVar2;
        boolean z7;
        boolean z8;
        boolean z9;
        jsc jscVar;
        VideoSink videoSink;
        boolean isMicMute;
        int i3;
        int remoteAudioState;
        int i4;
        int remoteVideoState;
        boolean z10;
        TL_phone.PhoneCall phoneCall;
        VoIPService.SharedUIParams sharedUIParams;
        j63 j63Var;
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
        byte b2 = 4;
        TLRPC.User user = this.d;
        int i6 = 2;
        if (i5 == 1 || i5 == 2) {
            this.G.b(of6.M0(2131743057, null), true, z14);
        } else {
            if (i5 != 3) {
                if (i5 == 4) {
                    this.G.b(of6.M0(2131743046, null), false, z14);
                    VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                    String lastError = sharedInstance2 != null ? sharedInstance2.getLastError() : Instance.ERROR_UNKNOWN;
                    if (TextUtils.equals(lastError, Instance.ERROR_UNKNOWN)) {
                        ol.e3(new zpc(this, (byte) 2), 1000L);
                    } else if (TextUtils.equals(lastError, Instance.ERROR_INCOMPATIBLE)) {
                        p(ol.T2(of6.a0("VoipPeerIncompatible", null, 2131742901, ix2.m(0, user.first_name, user.last_name))));
                    } else if (TextUtils.equals(lastError, Instance.ERROR_PEER_OUTDATED)) {
                        if (this.U0) {
                            String a0 = of6.a0("VoipPeerVideoOutdated", null, 2131742899, lhc.k(user, true));
                            boolean[] zArr = new boolean[1];
                            u73 u73Var = new u73(0, null, this.b);
                            boolean[] zArr2 = new boolean[3];
                            u73Var.S = of6.M0(2131743046, null);
                            u73Var.U = ol.T2(a0);
                            String M0 = of6.M0(2131752562, null);
                            ypc ypcVar = new ypc(this, (byte) 1);
                            u73Var.o0 = M0;
                            u73Var.p0 = ypcVar;
                            String M02 = of6.M0(2131742898, null);
                            j2a j2aVar = new j2a(this, zArr, (byte) 22);
                            u73Var.m0 = M02;
                            u73Var.n0 = j2aVar;
                            u73Var.show();
                            for (int i7 = 0; i7 < 3; i7++) {
                                if (zArr2[i7] && (textView = (TextView) u73Var.c(-(i7 + 1))) != null) {
                                    uub.X(textView, wtb.q7, u73Var.j1);
                                }
                            }
                            u73Var.setCanceledOnTouchOutside(true);
                            u73Var.setOnDismissListener(new of(this, zArr, (byte) 17));
                        } else {
                            p(ol.T2(of6.a0("VoipPeerOutdated", null, 2131742900, lhc.k(user, true))));
                        }
                    } else if (TextUtils.equals(lastError, Instance.ERROR_PRIVACY)) {
                        p(ol.T2(of6.a0(null, null, 2131752579, ix2.m(0, user.first_name, user.last_name))));
                        qj.i0(this.b, this.a, user.id);
                    } else if (TextUtils.equals(lastError, Instance.ERROR_AUDIO_IO)) {
                        p("Error initializing audio hardware");
                    } else if (TextUtils.equals(lastError, Instance.ERROR_LOCALIZED)) {
                        this.u0.b();
                    } else if (TextUtils.equals(lastError, Instance.ERROR_CONNECTION_SERVICE)) {
                        p(of6.M0(2131743048, null));
                    } else {
                        ol.e3(new zpc(this, (byte) 1), 1000L);
                    }
                } else if (i5 != 5) {
                    switch (i5) {
                        case 11:
                            boolean z15 = sharedInstance != null && sharedInstance.hasRate();
                            this.e0.c();
                            if (!z15 || this.G0) {
                                ol.e3(new zpc(this, (byte) 0), 200L);
                                break;
                            } else {
                                if (this.x0) {
                                    int[] iArr = new int[2];
                                    int i8 = ol.q.x;
                                    this.n.getLocationOnScreen(iArr);
                                    int measuredWidth = ((i8 - iArr[0]) - ((this.n.getMeasuredWidth() - ol.M(52.0f)) / 2)) - ol.M(52.0f);
                                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.V.getLayoutParams();
                                    marginLayoutParams.rightMargin = measuredWidth;
                                    marginLayoutParams.leftMargin = measuredWidth;
                                    this.V.setTranslationY(iArr[1]);
                                    this.V.setAlpha(1.0f);
                                    this.V.setLayoutParams(marginLayoutParams);
                                    this.j0.animate().alpha(0.0f).setDuration(80L).start();
                                    ol.e3(new imc(this, sharedInstance, b2), 2L);
                                    b = 0;
                                } else {
                                    this.j0.setVisibility(8);
                                    FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.V.getLayoutParams();
                                    layoutParams.rightMargin = ol.M(18.0f);
                                    layoutParams.leftMargin = ol.M(18.0f);
                                    int M2 = ol.M(36.0f);
                                    layoutParams.bottomMargin = M2;
                                    WindowInsets windowInsets = this.r0;
                                    if (windowInsets != null) {
                                        layoutParams.bottomMargin = windowInsets.getSystemWindowInsetBottom() + M2;
                                    }
                                    layoutParams.gravity = 80;
                                    this.V.setLayoutParams(layoutParams);
                                    this.V.animate().alpha(1.0f).setDuration(250L).start();
                                    b = 0;
                                    this.V.a(new xpc(this, sharedInstance, b), false);
                                }
                                this.R.setVisibility(b);
                                gp0 gp0Var = this.R;
                                ypc ypcVar2 = new ypc(this, b);
                                z79[] z79VarArr = (z79[]) gp0Var.d;
                                gp0Var.e = ypcVar2;
                                eu euVar = (eu) gp0Var.c;
                                euVar.setVisibility(b);
                                ((FrameLayout) gp0Var.b).setVisibility(b);
                                AnimatorSet animatorSet = new AnimatorSet();
                                Property property = View.ALPHA;
                                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(euVar, (Property<eu, Float>) property, 0.0f, 1.0f);
                                Property property2 = View.SCALE_X;
                                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(euVar, (Property<eu, Float>) property2, 0.7f, 1.0f);
                                Property property3 = View.SCALE_Y;
                                ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(euVar, (Property<eu, Float>) property3, 0.7f, 1.0f);
                                float f4 = 0.0f;
                                Property property4 = View.TRANSLATION_Y;
                                animatorSet.playTogether(ofFloat, ofFloat2, ofFloat3, ObjectAnimator.ofFloat(euVar, (Property<eu, Float>) property4, ol.M(24.0f), 0.0f));
                                animatorSet.setInterpolator(j63.f);
                                animatorSet.setDuration(250L);
                                int i9 = 0;
                                while (i9 < z79VarArr.length) {
                                    AnimatorSet animatorSet2 = new AnimatorSet();
                                    z79VarArr[i9].setAlpha(f4);
                                    float[] fArr = new float[i6];
                                    // fill-array-data instruction
                                    fArr[0] = 0.0f;
                                    fArr[1] = 1.0f;
                                    ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(z79VarArr[i9], (Property<z79, Float>) property, fArr);
                                    float[] fArr2 = new float[i6];
                                    // fill-array-data instruction
                                    fArr2[0] = 0.3f;
                                    fArr2[1] = 1.0f;
                                    ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(z79VarArr[i9], (Property<z79, Float>) property2, fArr2);
                                    AnimatorSet animatorSet3 = animatorSet;
                                    float[] fArr3 = new float[i6];
                                    // fill-array-data instruction
                                    fArr3[0] = 0.3f;
                                    fArr3[1] = 1.0f;
                                    ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat(z79VarArr[i9], (Property<z79, Float>) property3, fArr3);
                                    z79 z79Var = z79VarArr[i9];
                                    Property property5 = property3;
                                    float[] fArr4 = new float[i6];
                                    fArr4[0] = ol.M(30.0f);
                                    fArr4[1] = 0.0f;
                                    ObjectAnimator ofFloat7 = ObjectAnimator.ofFloat(z79Var, (Property<z79, Float>) property4, fArr4);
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
                                    j63 j63Var2 = j63.f;
                                    duration.setInterpolator(j63Var2).setListener(new zh4(this.P)).start();
                                    this.O.animate().scaleX(1.0f).scaleY(1.0f).translationY(0.0f).setInterpolator(j63Var2).setDuration(250L).start();
                                    this.S.animate().alpha(0.0f).scaleY(0.7f).scaleX(0.7f).translationY(-ol.M(120.0f)).setListener(new zh4(this.P)).setDuration(250L).setInterpolator(j63Var2).start();
                                }
                                for (af0 af0Var : this.W) {
                                    af0Var.animate().alpha(0.0f).scaleX(0.0f).scaleY(0.0f).setInterpolator(j63.f).setDuration(250L).start();
                                }
                                this.F.animate().alpha(0.0f).setDuration(70L).setListener(new eqc(this, (byte) 5)).start();
                                ViewPropertyAnimator alpha = this.L.animate().alpha(0.0f);
                                j63 j63Var3 = j63.f;
                                np8.t(alpha, j63Var3, 250L);
                                this.L.setVisibility(8);
                                this.G.d(false, true);
                                this.G.c(false);
                                ksc kscVar = this.G.d;
                                kscVar.n = true;
                                kscVar.invalidate();
                                ur5 ur5Var = this.E;
                                ur5Var.setShowWaves(false);
                                AnimatorSet animatorSet4 = ur5Var.c;
                                if (animatorSet4 != null) {
                                    animatorSet4.cancel();
                                }
                                AnimatorSet animatorSet5 = new AnimatorSet();
                                ur5Var.c = animatorSet5;
                                Property property6 = View.ALPHA;
                                float[] fArr5 = new float[i11];
                                fArr5[0] = ur5Var.getAlpha();
                                fArr5[1] = 1.0f;
                                ObjectAnimator ofFloat8 = ObjectAnimator.ofFloat(ur5Var, (Property<ur5, Float>) property6, fArr5);
                                Property property7 = View.TRANSLATION_Y;
                                float[] fArr6 = new float[i11];
                                fArr6[0] = ur5Var.getTranslationY();
                                fArr6[1] = -ol.M(24.0f);
                                ObjectAnimator ofFloat9 = ObjectAnimator.ofFloat(ur5Var, (Property<ur5, Float>) property7, fArr6);
                                Property property8 = View.SCALE_X;
                                float[] fArr7 = new float[3];
                                fArr7[0] = ur5Var.getScaleX();
                                fArr7[1] = 0.9f;
                                fArr7[i11] = 1.0f;
                                ObjectAnimator ofFloat10 = ObjectAnimator.ofFloat(ur5Var, (Property<ur5, Float>) property8, fArr7);
                                Property property9 = View.SCALE_Y;
                                float[] fArr8 = new float[3];
                                fArr8[0] = ur5Var.getScaleY();
                                fArr8[1] = 0.9f;
                                fArr8[i11] = 1.0f;
                                ObjectAnimator ofFloat11 = ObjectAnimator.ofFloat(ur5Var, (Property<ur5, Float>) property9, fArr8);
                                Animator[] animatorArr2 = new Animator[4];
                                animatorArr2[0] = ofFloat8;
                                animatorArr2[1] = ofFloat9;
                                animatorArr2[i11] = ofFloat10;
                                animatorArr2[3] = ofFloat11;
                                animatorSet5.playTogether(animatorArr2);
                                ur5Var.c.setInterpolator(j63Var3);
                                ur5Var.c.setDuration(300L);
                                ur5Var.c.setStartDelay(250L);
                                ur5Var.c.start();
                                u(true);
                                this.n.setVisibility(4);
                                this.a0.setAlpha(0.0f);
                                this.a0.setVisibility(8);
                                this.Z.setAlpha(0.0f);
                                this.Z.setVisibility(8);
                                jqc jqcVar = this.o0;
                                if (jqcVar != null) {
                                    jqcVar.a(false, false);
                                }
                                this.M0.animate().alpha(0.0f).setDuration(250L).start();
                                break;
                            }
                            break;
                        case 12:
                            if (this.q0 != 12) {
                                this.G.b(of6.M0(2131743047, null), true, z14);
                                break;
                            }
                            break;
                        case 13:
                            this.G.b(of6.M0(2131742856, null), true, z14);
                            break;
                        case 14:
                            this.G.b(of6.M0(2131742884, null), true, z14);
                            break;
                        case 15:
                            this.f0.setRetryMod(false);
                            if (sharedState != null) {
                                if (sharedState.isConference()) {
                                    this.G.b(of6.M0(2131742936, null), false, z14);
                                    this.f0.setTranslationY(0.0f);
                                } else if (sharedState.isCallingVideo()) {
                                    this.G.b(of6.M0(2131742935, null), false, z14);
                                    this.f0.setTranslationY(-ol.M(60.0f));
                                }
                                z = false;
                                z2 = false;
                                break;
                            }
                            this.G.b(of6.M0(2131742938, null), false, z14);
                            this.f0.setTranslationY(0.0f);
                            z = false;
                            z2 = false;
                        case 16:
                            if (this.q0 != 16) {
                                this.G.b(of6.M0(2131742883, null), true, z14);
                                break;
                            }
                            break;
                        case 17:
                            this.G.b(of6.M0(2131743130, null), false, z14);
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
                        jsc jscVar2 = this.d0;
                        if (z14) {
                            jscVar2.animate().alpha(f3).setDuration(250L).start();
                        } else {
                            jscVar2.animate().cancel();
                            this.d0.setAlpha(f3);
                        }
                        if (!this.d0.d.c.P && !this.I0) {
                            i = 0;
                            this.m0 = false;
                            if (!this.n0 || this.m0) {
                                this.w.setVisibility(4);
                            } else {
                                this.w.setVisibility(i);
                                jsc jscVar3 = this.d0;
                                if (z14) {
                                    jscVar3.animate().alpha(0.0f).setDuration(250L).start();
                                } else {
                                    jscVar3.animate().cancel();
                                    this.d0.setAlpha(0.0f);
                                }
                            }
                            z3 = this.n0;
                            if (z3 || !this.m0) {
                                this.H0 = false;
                            }
                            z4 = (z3 || !this.H0 || ol.G1(this.b)) ? false : true;
                            o(z14, z16);
                            M = this.E.getTag() != null ? 0 : ol.M(135.0f) + ol.M(12.0f);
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
                                    this.f0.animate().setListener(new eqc(this, (byte) 9)).alpha(0.0f);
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
                                ol.e3(this.S0, 3000L);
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
                                this.M0.setTranslationY((-ol.M(16.0f)) - (this.x0 ? ol.M(80.0f) : 0));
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
                                this.M0.animate().translationY((-ol.M(16.0f)) - (this.x0 ? ol.M(80.0f) : 0)).setDuration(150L).setInterpolator(j63.f).start();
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
                                M += ol.M(24.0f);
                                layout = this.U.getLayout();
                                if (layout != null && (lineCount = layout.getLineCount()) > 2) {
                                    M = cq1.h(lineCount, 2, ol.M(20.0f), M);
                                }
                            }
                            if (this.p0 == 11 && !this.n0 && !this.m0) {
                                M -= ol.M(24.0f);
                            }
                            if (!this.n0 || this.m0) {
                                M -= ol.M(60.0f);
                            }
                            if (z14) {
                                z6 = z16;
                                this.Y.setTranslationY(M);
                            } else {
                                if (this.C0 && (this.n0 || this.m0)) {
                                    ViewPropertyAnimator duration2 = this.Y.animate().setStartDelay(0L).alpha(0.0f).setDuration(150L);
                                    j63 j63Var4 = j63.f;
                                    duration2.setInterpolator(j63Var4).start();
                                    j63Var = j63Var4;
                                    z6 = z16;
                                } else {
                                    z6 = z16;
                                    ViewPropertyAnimator duration3 = this.Y.animate().setStartDelay(250L).alpha(1.0f).setDuration(150L);
                                    j63Var = j63.f;
                                    duration3.setInterpolator(j63Var).start();
                                }
                                if (M != this.v0) {
                                    this.Y.animate().setStartDelay(this.p0 == 11 ? 250L : 0L).translationY(M).setDuration(200L).setInterpolator(j63Var).start();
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
                                isc iscVar = (!this.n0 || sharedInstance.isScreencast()) ? null : this.e0.d;
                                if (!this.l1 || (jscVar = this.k1) == null) {
                                    if (z4) {
                                        videoSink = this.c0;
                                        sharedInstance.setSinks(iscVar, videoSink);
                                        if (z14) {
                                            crc crcVar = this.M0;
                                            crcVar.f = false;
                                            if (!crcVar.e && crcVar.getParent() != null) {
                                                TransitionManager.beginDelayedTransition(crcVar, crcVar.d);
                                            }
                                        }
                                        isMicMute = sharedInstance.isMicMute();
                                        crc crcVar2 = this.M0;
                                        if (isMicMute) {
                                            crcVar2.c("self-muted");
                                        } else {
                                            crcVar2.a(R.drawable.calls_mute_mini, of6.M0(2131742924, null), "self-muted");
                                        }
                                        if ((!this.n0 || this.m0) && (((i3 = this.p0) == 3 || i3 == 5) && sharedInstance.getCallDuration() > 500)) {
                                            remoteAudioState = sharedInstance.getRemoteAudioState();
                                            crc crcVar3 = this.M0;
                                            if (remoteAudioState != 0) {
                                                i4 = 1;
                                                crcVar3.a(R.drawable.calls_mute_mini, of6.a0("VoipUserMicrophoneIsOff", null, 2131742865, crcVar3.b(lhc.k(user, true))), "muted");
                                            } else {
                                                i4 = 1;
                                                crcVar3.c("muted");
                                            }
                                            remoteVideoState = sharedInstance.getRemoteVideoState();
                                            crc crcVar4 = this.M0;
                                            if (remoteVideoState != 0) {
                                                Object[] objArr = new Object[i4];
                                                objArr[0] = crcVar4.b(lhc.k(user, i4));
                                                crcVar4.a(R.drawable.calls_camera_mini, of6.a0("VoipUserCameraIsOff", null, 2131742866, objArr), MediaStreamTrack.VIDEO_TRACK_KIND);
                                            } else {
                                                crcVar4.c(MediaStreamTrack.VIDEO_TRACK_KIND);
                                            }
                                        } else {
                                            int remoteAudioState2 = sharedInstance.getRemoteAudioState();
                                            crc crcVar5 = this.M0;
                                            if (remoteAudioState2 == 0) {
                                                crcVar5.a(R.drawable.calls_mute_mini, of6.a0("VoipUserMicrophoneIsOff", null, 2131742865, crcVar5.b(lhc.k(user, true))), "muted");
                                            } else {
                                                crcVar5.c("muted");
                                            }
                                            this.M0.c(MediaStreamTrack.VIDEO_TRACK_KIND);
                                        }
                                        if (this.M0.getChildCount() == 0 && this.m0 && (phoneCall = sharedInstance.privateCall) != null && !phoneCall.video) {
                                            sharedUIParams = sharedInstance.sharedUIParams;
                                            if (!sharedUIParams.tapToVideoTooltipWasShowed) {
                                                sharedUIParams.tapToVideoTooltipWasShowed = true;
                                                this.N0.setTranslationY(-((this.s.getMeasuredHeight() - this.j0.getY()) + ol.M(6.0f)));
                                                this.N0.p(0.0f, this.f.getX() + this.j0.getX() + ol.M(14.0f));
                                                this.N0.w();
                                                z10 = true;
                                                if (z14) {
                                                    crc crcVar6 = this.M0;
                                                    if (crcVar6.f) {
                                                        crcVar6.e = z10;
                                                        ol.e3(new hqc(crcVar6, (byte) 2), 700L);
                                                    }
                                                    crcVar6.f = false;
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
                                        jscVar = this.d0;
                                    }
                                }
                                videoSink = jscVar.d;
                                sharedInstance.setSinks(iscVar, videoSink);
                                if (z14) {
                                }
                                isMicMute = sharedInstance.isMicMute();
                                crc crcVar22 = this.M0;
                                if (isMicMute) {
                                }
                                if (this.n0) {
                                }
                                remoteAudioState = sharedInstance.getRemoteAudioState();
                                crc crcVar32 = this.M0;
                                if (remoteAudioState != 0) {
                                }
                                remoteVideoState = sharedInstance.getRemoteVideoState();
                                crc crcVar42 = this.M0;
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
                            wpcVar = this.a0;
                            if (wpcVar.getParent() == null && z14) {
                                wpcVar.U = childsHight;
                            } else {
                                wpcVar.U = childsHight;
                            }
                            wpcVar2 = this.Z;
                            if (wpcVar2.getParent() == null && z14) {
                                wpcVar2.U = childsHight;
                            } else {
                                wpcVar2.U = childsHight;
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
                            wpc wpcVar3 = this.a0;
                            if (z4) {
                                if (wpcVar3.getTag() != null) {
                                    this.a0.setIsActive(false);
                                    this.a0.animate().alpha(0.0f).scaleX(0.5f).scaleY(0.5f).setListener(new eqc(this, (byte) 6)).setDuration(150L).setInterpolator(j63.f).start();
                                    this.a0.setTag(null);
                                }
                            } else if (wpcVar3.getTag() == null) {
                                this.a0.setIsActive(z7);
                                if (this.a0.getVisibility() != 0) {
                                    this.a0.setVisibility(0);
                                    this.a0.setAlpha(0.0f);
                                    this.a0.setScaleX(0.5f);
                                    this.a0.setScaleY(0.5f);
                                }
                                this.a0.animate().setListener(null).cancel();
                                wpc wpcVar4 = this.a0;
                                wpcVar4.d0 = true;
                                wpcVar4.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).setInterpolator(j63.f).setStartDelay(150L).withEndAction(new zpc(this, (byte) 3)).start();
                                this.a0.setTag(1);
                            }
                            this.Z.a();
                            this.a0.a();
                            w();
                            if (this.p0 == 3) {
                                vsc vscVar = this.x;
                                if (vscVar.L && !vscVar.E) {
                                    vscVar.E = true;
                                    int M3 = ol.M(12.0f);
                                    vscVar.G = M3;
                                    ValueAnimator ofInt = ValueAnimator.ofInt(0, M3);
                                    vscVar.c = ofInt;
                                    ofInt.addUpdateListener(new usc(vscVar, (byte) 0));
                                    vscVar.c.setInterpolator(j63.g);
                                    vscVar.c.setDuration(200L);
                                    vscVar.c.start();
                                }
                                this.E.a();
                                int i14 = this.w.W;
                                if (i14 != 2 && i14 != 3) {
                                    int[] iArr2 = new int[2];
                                    this.E.getLocationOnScreen(iArr2);
                                    z8 = true;
                                    this.w.b(ol.M(106.0f) + iArr2[0], ol.M(106.0f) + iArr2[1], this.q0 != -1);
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
                                    zpc zpcVar = this.T0;
                                    ol.r(zpcVar);
                                    if (this.p0 == 3) {
                                        ol.e3(zpcVar, 10000L);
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
                            zpc zpcVar2 = this.T0;
                            ol.r(zpcVar2);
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
                        ol.e3(this.S0, 3000L);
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
                        M += ol.M(24.0f);
                        layout = this.U.getLayout();
                        if (layout != null) {
                            M = cq1.h(lineCount, 2, ol.M(20.0f), M);
                        }
                    }
                    if (this.p0 == 11) {
                        M -= ol.M(24.0f);
                    }
                    if (!this.n0) {
                    }
                    M -= ol.M(60.0f);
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
                    wpcVar = this.a0;
                    if (wpcVar.getParent() == null) {
                    }
                    wpcVar.U = childsHight;
                    wpcVar2 = this.Z;
                    if (wpcVar2.getParent() == null) {
                    }
                    wpcVar2.U = childsHight;
                    this.Z.setUiVisible(this.x0);
                    this.a0.setUiVisible(this.x0);
                    if (this.n0) {
                    }
                    wpc wpcVar32 = this.a0;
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
                    zpc zpcVar22 = this.T0;
                    ol.r(zpcVar22);
                    if (this.p0 == 3) {
                    }
                }
            }
            v(z14);
            if (this.p0 == 5) {
                z = this.s0;
                if (!z && this.q0 != 5) {
                    this.G.b(of6.M0(2131743057, null), true, z14);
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

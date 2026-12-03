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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class qqc implements VoIPService.StateListener, as7 {
    public static qqc m1;
    public AnimatorSet A0;
    public boolean B0;
    public boolean C0;
    public boolean D0;
    public vr5 E;
    public boolean E0;
    public TextView F;
    public float F0;
    public hsc G;
    public boolean G0;
    public pqc H;
    public boolean H0;
    public ImageView I;
    public boolean I0;
    public ImageView J;
    public boolean J0;
    public int K;
    public long K0;
    public b51 L;
    public int M;
    public drc M0;
    public thc N;
    public atc N0;
    public lub O;
    public atc O0;
    public FrameLayout P;
    public ValueAnimator P0;
    public t8 Q;
    public final t2c Q0;
    public gp0 R;
    public boolean R0;
    public f7 S;
    public final aqc S0;
    public TextView T;
    public cy0 U;
    public boolean U0;
    public u54 V;
    public float V0;
    public float W0;
    public float X0;
    public mqc Y;
    public float Y0;
    public xpc Z;
    public float Z0;
    public final int a;
    public xpc a0;
    public boolean a1;
    public Activity b;
    public boolean b0;
    public float b1;
    public final TLRPC.User c;
    public zsb c0;
    public float c1;
    public final TLRPC.User d;
    public ksc d0;
    public int d1;
    public htc e;
    public ksc e0;
    public int e1;
    public htc f;
    public o4 f0;
    public boolean g0;
    public boolean g1;
    public htc h;
    public View h0;
    public boolean h1;
    public View i0;
    public ValueAnimator i1;
    public npc j0;
    public boolean j1;
    public ksc k1;
    public boolean l1;
    public boolean m0;
    public nqc n;
    public boolean n0;
    public kqc o0;
    public int p0;
    public int q0;
    public WindowInsets r0;
    public lqc s;
    public boolean s0;
    public float t0;
    public jqc u0;
    public int v0;
    public zsc w;
    public AccessibilityManager w0;
    public wsc x;
    public btc y;
    public boolean z0;
    public final mpc r = new mpc();
    public final af0[] W = new af0[4];
    public final Drawable[] X = new Drawable[4];
    public final Paint k0 = new Paint();
    public final Paint l0 = new Paint();
    public boolean x0 = true;
    public float y0 = 1.0f;
    public final bo L0 = new bo((int[]) null);
    public final aqc T0 = new aqc(this, 13);
    public float f1 = 1.0f;

    public qqc(int i) {
        byte b = 12;
        this.Q0 = new t2c(this, b);
        this.S0 = new aqc(this, b);
        this.a = i;
        this.c = zg7.s1(i).X1(Long.valueOf(ygc.h(i).e()));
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
        es7.e().b(this, es7.R4);
        es7.f(i).b(this, es7.P4);
        es7.e().b(this, es7.l4);
        es7.e().b(this, es7.D2);
        es7.e().b(this, es7.J5);
    }

    public static void h(int[] iArr, int i) {
        qqc qqcVar = m1;
        if (qqcVar != null) {
            if (i == 101) {
                if (VoIPService.getSharedState() == null) {
                    qqcVar.u0.b();
                    return;
                }
                if (iArr.length > 0 && iArr[0] == 0) {
                    qqcVar.i(new hya((byte) 10));
                } else if (!qqcVar.b.shouldShowRequestPermissionRationale("android.permission.RECORD_AUDIO")) {
                    if (VoIPService.getSharedState() != null) {
                        VoIPService.getSharedState().declineIncomingCall();
                    }
                    brc.h(qqcVar.b, new aqc(qqcVar, (byte) 4), i);
                    return;
                }
            }
            if (i == 102) {
                if (VoIPService.getSharedState() == null) {
                    qqcVar.u0.b();
                } else {
                    if (iArr.length <= 0 || iArr[0] != 0) {
                        return;
                    }
                    qqcVar.t();
                }
            }
        }
    }

    public static void n(Activity activity, int i) {
        int size;
        qqc qqcVar = m1;
        if (qqcVar != null && qqcVar.u0.getParent() == null) {
            qqc qqcVar2 = m1;
            if (qqcVar2 != null) {
                qqcVar2.d0.d.e();
                m1.e0.d.e();
                m1.c0.e();
                jqc jqcVar = m1.u0;
                if (jqcVar != null) {
                    jqcVar.d();
                }
                m1.b();
            }
            m1 = null;
        }
        if (m1 != null || activity.isFinishing()) {
            return;
        }
        boolean z = hrc.d() != null;
        if (VoIPService.getSharedState() == null || VoIPService.getSharedState().getUser() == null) {
            return;
        }
        qqc qqcVar3 = new qqc(i);
        qqcVar3.b = activity;
        m1 = qqcVar3;
        jqc jqcVar2 = new jqc(activity, !z, qqcVar3);
        m1.J0 = ((KeyguardManager) activity.getSystemService("keyguard")).inKeyguardRestrictedInputMode();
        ((PowerManager) activity.getSystemService("power")).isInteractive();
        m1.getClass();
        jqcVar2.setLockOnScreen(m1.J0);
        qqcVar3.u0 = jqcVar2;
        zpc zpcVar = new zpc(qqcVar3, (byte) 3);
        WeakHashMap weakHashMap = knc.a;
        cnc.i(jqcVar2, zpcVar);
        ((WindowManager) activity.getSystemService("window")).addView(jqcVar2, tsc.a());
        qqcVar3.t0 = ViewConfiguration.get(activity).getScaledTouchSlop();
        qqcVar3.w0 = (AccessibilityManager) activity.getSystemService(AccessibilityManager.class);
        lqc lqcVar = new lqc(qqcVar3, activity);
        lqcVar.setClipToPadding(false);
        lqcVar.setClipChildren(false);
        lqcVar.setBackgroundColor(-16777216);
        qqcVar3.x();
        qqcVar3.s = lqcVar;
        VoIPServiceState sharedState = VoIPService.getSharedState();
        boolean z2 = sharedState != null && sharedState.isConference();
        mpc mpcVar = qqcVar3.r;
        qqcVar3.w = new zsc(activity, z2, mpcVar);
        ksc kscVar = new ksc(activity, false, true, false, false);
        qqcVar3.d0 = kscVar;
        RendererCommon.ScalingType scalingType = RendererCommon.ScalingType.SCALE_ASPECT_FIT;
        kscVar.d.setScalingType(scalingType);
        qqcVar3.d0.d.setEnableHardwareScaler(true);
        qqcVar3.d0.d.setRotateTextureWithScreen(true);
        qqcVar3.d0.b0 = (byte) 1;
        lqcVar.addView(qqcVar3.w, tye.c(-1.0f, -1));
        TLRPC.User user = qqcVar3.d;
        wsc wscVar = new wsc(activity, user, mpcVar);
        qqcVar3.x = wscVar;
        lqcVar.addView(wscVar, tye.c(-1.0f, -1));
        btc btcVar = new btc(activity);
        byte b = 2;
        if (gc6.e(512)) {
            int i2 = xtb.a;
            Calendar calendar = Calendar.getInstance();
            calendar.setTimeInMillis(System.currentTimeMillis());
            int i3 = calendar.get(2);
            int i4 = calendar.get(5);
            calendar.get(12);
            calendar.get(11);
            if ((i3 == 11 && i4 >= 24 && i4 <= 31) || (i3 == 0 && i4 == 1)) {
                btcVar.a = new pta(0);
            }
        }
        qqcVar3.y = btcVar;
        lqcVar.addView(btcVar, tye.c(220.0f, -1));
        lqcVar.addView(qqcVar3.d0);
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        new ve0(orientation, new int[]{-14994098, -14328963}).f(if9.J0(1), new wvb(qqcVar3, (byte) 1), 0L);
        xpc xpcVar = new xpc(activity);
        qqcVar3.Z = xpcVar;
        xpcVar.setDelegate(new zpc(qqcVar3, b));
        qqcVar3.Z.d(1.0f, 1.0f);
        qqcVar3.b0 = true;
        ksc kscVar2 = new ksc(activity, true, false);
        qqcVar3.e0 = kscVar2;
        kscVar2.d.setIsCamera(true);
        qqcVar3.e0.d.setUseCameraRotation(true);
        qqcVar3.Z.setOnTapListener(new bqc(qqcVar3, (byte) 1));
        qqcVar3.e0.d.setMirror(true);
        qqcVar3.Z.addView(qqcVar3.e0);
        xpc xpcVar2 = new xpc(activity);
        qqcVar3.a0 = xpcVar2;
        xpcVar2.T = true;
        xpcVar2.c(true, false);
        zsb zsbVar = new zsb(activity);
        qqcVar3.c0 = zsbVar;
        zsbVar.setEnableHardwareScaler(true);
        qqcVar3.c0.setIsCamera(false);
        qqcVar3.c0.setFpsReduction(30.0f);
        qqcVar3.c0.setScalingType(scalingType);
        qqcVar3.a0.addView(qqcVar3.c0, tye.e(-1, -2, 17));
        qqcVar3.a0.setOnTapListener(new bqc(qqcVar3, b));
        qqcVar3.a0.setVisibility(8);
        lqcVar.addView(qqcVar3.Z, tye.c(-2.0f, -2));
        lqcVar.addView(qqcVar3.a0);
        View view = new View(activity);
        qqcVar3.h0 = view;
        view.setBackground(new GradientDrawable(orientation, new int[]{0, lo2.o(-16777216, es7.K1)}));
        lqcVar.addView(qqcVar3.h0, tye.e(-1, es7.p2, 80));
        View view2 = new View(activity);
        qqcVar3.i0 = view2;
        view2.setBackground(new GradientDrawable(orientation, new int[]{lo2.o(-16777216, es7.m1), 0}));
        lqcVar.addView(qqcVar3.i0, tye.e(-1, es7.p2, 48));
        lub lubVar = new lub((byte) 23, activity, qqcVar3);
        qqcVar3.O = lubVar;
        lubVar.setOrientation(0);
        qqcVar3.O.setPadding(0, 0, 0, ol.M(30.0f));
        qqcVar3.O.setClipToPadding(false);
        qqcVar3.O.setContentDescription(pf6.M0(2131742940, null));
        qqcVar3.O.setOnClickListener(new bqc(qqcVar3, (byte) 3));
        qqcVar3.Q = new t8(activity, mpcVar);
        FrameLayout frameLayout = new FrameLayout(activity);
        qqcVar3.P = frameLayout;
        frameLayout.addView(qqcVar3.Q, tye.d(-2, -2.0f, 3, 0.0f, 16.0f, 0.0f, 0.0f));
        qqcVar3.P.setVisibility(8);
        qqcVar3.P.setOnClickListener(new bqc(qqcVar3, (byte) 4));
        f7 f7Var = new f7(activity, mpcVar);
        qqcVar3.S = f7Var;
        f7Var.setOrientation(1);
        TextView textView = new TextView(activity);
        qqcVar3.T = textView;
        textView.setText(pf6.M0(2131743129, null));
        qqcVar3.T.setTextSize(1, 15.0f);
        qqcVar3.T.setTypeface(ol.o());
        qqcVar3.T.setTextColor(-1);
        qqcVar3.T.setGravity(17);
        cy0 cy0Var = new cy0((byte) 9, activity, qqcVar3);
        qqcVar3.U = cy0Var;
        cy0Var.setTextSize(1, 15.0f);
        qqcVar3.U.setTextColor(-1);
        qqcVar3.U.setGravity(17);
        qqcVar3.U.setText(pf6.a0("CallEmojiKeyTooltip", null, 2131752600, TextUtils.ellipsize(mhc.k(user, true), qqcVar3.U.getPaint(), ol.M(300.0f), TextUtils.TruncateAt.END)));
        qqcVar3.S.setVisibility(8);
        qqcVar3.S.addView(qqcVar3.T);
        qqcVar3.S.addView(qqcVar3.U, tye.k(0.0f, 8.0f, 0.0f, 0.0f, -2, -2));
        qqcVar3.S.setPadding(ol.M(18.0f), ol.M(80.0f), ol.M(18.0f), ol.M(18.0f));
        int i5 = 0;
        while (i5 < 4) {
            af0 af0Var = new af0(activity);
            af0[] af0VarArr = qqcVar3.W;
            af0VarArr[i5] = af0Var;
            af0VarArr[i5].getImageReceiver().S0 = true;
            qqcVar3.O.addView(af0VarArr[i5], tye.k(i5 == 0 ? 0.0f : 6.0f, 0.0f, 0.0f, 0.0f, 25, 25));
            i5++;
        }
        mqc mqcVar = new mqc(qqcVar3, activity);
        qqcVar3.Y = mqcVar;
        mqcVar.setOrientation(1);
        qqcVar3.Y.setFocusable(true);
        qqcVar3.Y.setFocusableInTouchMode(true);
        qqcVar3.E = new vr5(activity);
        oc0 oc0Var = new oc0((stb) null);
        oc0Var.q(user);
        vr5 vr5Var = qqcVar3.E;
        int i6 = qqcVar3.a;
        vr5Var.b.n(dr5.m(i6, 0, user), null, oc0Var, user);
        qqcVar3.E.setRoundRadius(ol.M(135.0f) / 2);
        TextView textView2 = new TextView(activity);
        qqcVar3.F = textView2;
        textView2.setTextSize(1, 28.0f);
        qqcVar3.F.setText(sx3.m(ix2.m(0, user.first_name, user.last_name), qqcVar3.F.getPaint().getFontMetricsInt(), false, null, 0));
        qqcVar3.F.setMaxLines(2);
        qqcVar3.F.setEllipsize(TextUtils.TruncateAt.END);
        qqcVar3.F.setTextColor(-1);
        qqcVar3.F.setGravity(1);
        qqcVar3.F.setImportantForAccessibility(2);
        qqcVar3.Y.addView(qqcVar3.F, tye.t(-2, -2, 1, 8, 0, 8, 6));
        hsc hscVar = new hsc(activity);
        hscVar.a = new TextView[2];
        int i7 = 0;
        for (int i8 = 2; i7 < i8; i8 = 2) {
            hscVar.a[i7] = new TextView(activity);
            hscVar.a[i7].setTextSize(1, 15.0f);
            hscVar.a[i7].setTextColor(-1);
            hscVar.a[i7].setGravity(1);
            hscVar.addView(hscVar.a[i7]);
            i7++;
        }
        FrameLayout frameLayout2 = new FrameLayout(activity);
        hscVar.c = frameLayout2;
        lt8 lt8Var = new lt8(hscVar, activity, mpcVar);
        lt8Var.setTextSize(1, 15.0f);
        lt8Var.setTextColor(-1);
        lt8Var.setGravity(1);
        lt8Var.setPadding(ol.M(12.0f), ol.M(2.0f), ol.M(12.0f), ol.M(2.0f));
        lt8Var.setText(pf6.M0(2131742855, null));
        frameLayout2.addView(lt8Var, tye.d(-2, -2.0f, 1, 0.0f, 0.0f, 0.0f, 0.0f));
        frameLayout2.setVisibility(8);
        hscVar.addView(frameLayout2, tye.d(-1, -2.0f, 0, 0.0f, 44.0f, 0.0f, 0.0f));
        TextView textView3 = new TextView(activity);
        hscVar.b = textView3;
        textView3.setTextSize(1, 15.0f);
        textView3.setTextColor(-1);
        textView3.setGravity(1);
        hscVar.addView(textView3, tye.d(-1, -2.0f, 0, 0.0f, 22.0f, 0.0f, 0.0f));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(pf6.M0(2131742891, null));
        SpannableString spannableString = new SpannableString(".");
        spannableString.setSpan(new upc(new View[]{textView3}), 0, 1, 33);
        spannableStringBuilder.append((CharSequence) spannableString);
        textView3.setText(spannableStringBuilder);
        textView3.setVisibility(8);
        lsc lscVar = new lsc(activity);
        hscVar.d = lscVar;
        hscVar.addView(lscVar, tye.c(-2.0f, -1));
        qqcVar3.G = hscVar;
        WeakHashMap weakHashMap2 = knc.a;
        hscVar.setImportantForAccessibility(4);
        qqcVar3.Y.addView(qqcVar3.G, tye.t(-2, -2, 1, 0, 0, 0, 6));
        if (sharedState != null && sharedState.getUser() != null && sharedState.isConference() && sharedState.getGroupCall() != null) {
            pqc pqcVar = new pqc(activity);
            qqcVar3.H = pqcVar;
            long j = sharedState.getUser().id;
            ArrayList<TLRPC.GroupCallParticipant> groupParticipants = sharedState.getGroupParticipants();
            int i9 = sharedState.getGroupCall().participants_count;
            if (groupParticipants != null) {
                size = groupParticipants.size();
            } else if (i9 <= 0) {
                pqcVar.setVisibility(8);
                qqcVar3.Y.addView(qqcVar3.H, tye.k(0.0f, 22.0f, 0.0f, 0.0f, -1, 30));
            } else {
                size = 0;
            }
            int max = Math.max(i9, size);
            int min = Math.min(3, groupParticipants == null ? 0 : groupParticipants.size());
            fd0 fd0Var = pqcVar.b;
            fd0Var.i(min);
            int i10 = 0;
            while (i10 < min) {
                fd0Var.j(i10, i6, zg7.s1(i6).b2(uh3.n(groupParticipants.get(i10).peer)));
                i10++;
                j = j;
            }
            long j2 = j;
            fd0Var.a(false, true);
            if (max == 1 && (groupParticipants == null || groupParticipants.size() == 0 || (groupParticipants.size() == 1 && uh3.n(groupParticipants.get(0).peer) == j2))) {
                pqcVar.setVisibility(8);
            } else {
                pqcVar.c = new nqb(pf6.H(',', "Participants", max), 14.0f, ol.o());
                pqcVar.setVisibility(0);
                pqcVar.invalidate();
            }
            qqcVar3.Y.addView(qqcVar3.H, tye.k(0.0f, 22.0f, 0.0f, 0.0f, -1, 30));
        }
        qqcVar3.Y.setClipChildren(false);
        qqcVar3.Y.setClipToPadding(false);
        qqcVar3.Y.setPadding(0, 0, 0, ol.M(15.0f));
        qqcVar3.V = new u54(activity);
        qqcVar3.R = new gp0(activity, mpcVar);
        qqcVar3.V.setAlpha(0.0f);
        qqcVar3.R.setVisibility(8);
        lqcVar.addView(qqcVar3.E, tye.d(es7.h3, 204.0f, 1, 0.0f, 93.0f, 0.0f, 0.0f));
        lqcVar.addView(qqcVar3.Y, tye.d(-1, -2.0f, 0, 0.0f, 135.0f, 0.0f, 0.0f));
        lqcVar.addView(qqcVar3.P, tye.d(-2, -2.0f, 1, 0.0f, 0.0f, 0.0f, 0.0f));
        lqcVar.addView(qqcVar3.S, tye.d(es7.a5, -2.0f, 49, 0.0f, 118.0f, 0.0f, 0.0f));
        lqcVar.addView(qqcVar3.O, tye.d(-2, -2.0f, 1, 0.0f, 0.0f, 0.0f, 0.0f));
        lqcVar.addView(qqcVar3.V, tye.d(-1, 52.0f, 5, 0.0f, 0.0f, 0.0f, 0.0f));
        lqcVar.addView(qqcVar3.R, tye.d(-1, -2.0f, 3, 0.0f, 380.0f, 0.0f, 0.0f));
        qqcVar3.j0 = new npc(activity);
        qqcVar3.e = new htc(activity, mpcVar);
        qqcVar3.f = new htc(activity, mpcVar);
        qqcVar3.h = new htc(activity, mpcVar);
        qqcVar3.n = new nqc(activity, 52.0f);
        qqcVar3.e.setTranslationY(ol.M(100.0f));
        qqcVar3.e.setScaleX(0.0f);
        qqcVar3.e.setScaleY(0.0f);
        qqcVar3.e.animate().setStartDelay(150L).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(250L).start();
        qqcVar3.f.setTranslationY(ol.M(100.0f));
        qqcVar3.f.setScaleX(0.0f);
        qqcVar3.f.setScaleY(0.0f);
        qqcVar3.f.animate().setStartDelay(166L).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(250L).start();
        qqcVar3.h.setTranslationY(ol.M(100.0f));
        qqcVar3.h.setScaleX(0.0f);
        qqcVar3.h.setScaleY(0.0f);
        qqcVar3.h.animate().setStartDelay(182L).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(250L).start();
        qqcVar3.n.setTranslationY(ol.M(100.0f));
        qqcVar3.n.setScaleX(0.0f);
        qqcVar3.n.setScaleY(0.0f);
        qqcVar3.n.animate().setStartDelay(198L).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(250L).start();
        qqcVar3.j0.addView(qqcVar3.e);
        qqcVar3.j0.addView(qqcVar3.f);
        qqcVar3.j0.addView(qqcVar3.h);
        qqcVar3.j0.addView(qqcVar3.n);
        o4 o4Var = new o4(activity);
        qqcVar3.f0 = o4Var;
        o4Var.setListener(new oqc(qqcVar3));
        qqcVar3.f0.setScaleX(1.15f);
        qqcVar3.f0.setScaleY(1.15f);
        lqcVar.addView(qqcVar3.j0, tye.e(-1, -2, 80));
        float f = ol.P1() ? 100 : 27;
        lqcVar.addView(qqcVar3.f0, tye.d(-1, 186.0f, 80, f, 0.0f, f, 0.0f));
        ImageView imageView = new ImageView(activity);
        qqcVar3.J = imageView;
        imageView.setBackground(xtb.f0(lo2.o(-1, 76), 1, -1));
        qqcVar3.J.setImageResource(R.drawable.msg_addcontact);
        qqcVar3.J.setPadding(ol.M(16.0f), ol.M(16.0f), ol.M(16.0f), ol.M(16.0f));
        lqcVar.addView(qqcVar3.J, tye.e(56, 56, 53));
        e5f.a(qqcVar3.J);
        ImageView imageView2 = new ImageView(activity);
        qqcVar3.I = imageView2;
        imageView2.setBackground(xtb.f0(lo2.o(-1, 76), 1, -1));
        qqcVar3.I.setImageResource(R.drawable.msg_call_minimize_shadow);
        qqcVar3.I.setPadding(ol.M(16.0f), ol.M(16.0f), ol.M(16.0f), ol.M(16.0f));
        qqcVar3.I.setContentDescription(pf6.M0(2131753741, null));
        lqcVar.addView(qqcVar3.I, tye.e(56, 56, 51));
        e5f.a(qqcVar3.I);
        b51 b51Var = new b51((Context) activity, (byte) 5);
        qqcVar3.L = b51Var;
        b51Var.setContentDescription(pf6.M0(2131742877, null));
        qqcVar3.L.setBackground(xtb.f0(lo2.o(-1, 76), 1, -1));
        qqcVar3.L.setPadding(ol.M(12.0f), ol.M(12.0f), ol.M(12.0f), ol.M(12.0f));
        lqcVar.addView(qqcVar3.L, tye.d(56, 56.0f, 53, 0.0f, 56.0f, 0.0f, 0.0f));
        qqcVar3.L.setAlpha(0.0f);
        qqcVar3.L.setOnClickListener(new bqc(qqcVar3, (byte) 5));
        byte b2 = 6;
        qqcVar3.I.setOnClickListener(new bqc(qqcVar3, b2));
        qqcVar3.J.setOnClickListener(new aob(qqcVar3, activity, (byte) 15));
        if (qqcVar3.u0.b) {
            qqcVar3.I.setVisibility(8);
            qqcVar3.J.setVisibility(8);
        }
        drc drcVar = new drc(activity);
        drcVar.a = new HashMap();
        drcVar.b = new ArrayList();
        drcVar.c = new ArrayList();
        TextPaint textPaint = new TextPaint();
        drcVar.r = textPaint;
        drcVar.setOrientation(1);
        drcVar.n = mpcVar;
        TransitionSet transitionSet = new TransitionSet();
        drcVar.d = transitionSet;
        byte b3 = 5;
        transitionSet.addTransition(new Fade(2).setDuration(150L)).addTransition(new ChangeBounds().setDuration(200L)).addTransition(new h7(b3).setDuration(200L));
        transitionSet.setOrdering(0);
        textPaint.setTextSize(ol.M(14.0f));
        qqcVar3.M0 = drcVar;
        drcVar.setGravity(80);
        qqcVar3.M0.setOnViewsUpdated(new aqc(qqcVar3, b3));
        lqcVar.addView(qqcVar3.M0, tye.d(-1, 200.0f, 80, 16.0f, 0.0f, 16.0f, 0.0f));
        atc atcVar = new atc(activity, 3, mpcVar, true);
        atcVar.q(true);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        atcVar.L = alignment;
        atcVar.d = -1L;
        atcVar.r0 = new aqc(qqcVar3, b2);
        atcVar.U = true;
        atcVar.h = ol.M(320.0f);
        atcVar.e = true;
        atcVar.n(10.0f, 6.0f, 10.0f, 6.0f);
        atcVar.r(8.0f);
        qqcVar3.N0 = atcVar;
        atcVar.u(pf6.M0(2131743893, null));
        lqcVar.addView(qqcVar3.N0, tye.d(-2, -2.0f, 80, 19.0f, 0.0f, 19.0f, 0.0f));
        atc atcVar2 = new atc(activity, 1, mpcVar, false);
        atcVar2.q(true);
        atcVar2.L = alignment;
        atcVar2.d = 4000L;
        atcVar2.U = true;
        atcVar2.h = ol.M(320.0f);
        atcVar2.e = true;
        atcVar2.n(10.0f, 6.0f, 10.0f, 6.0f);
        atcVar2.r(8.0f);
        qqcVar3.O0 = atcVar2;
        atcVar2.u(pf6.M0(2131742940, null));
        lqcVar.addView(qqcVar3.O0, tye.d(-2, -2.0f, 1, 0.0f, 0.0f, 0.0f, 0.0f));
        qqcVar3.y();
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            if (!qqcVar3.U0) {
                TL_phone.PhoneCall phoneCall = sharedInstance.privateCall;
                qqcVar3.U0 = phoneCall != null && phoneCall.video;
            }
            qqcVar3.f();
        }
        jqcVar2.addView(lqcVar);
        if (z) {
            qqcVar3.F0 = 0.0f;
            qqcVar3.I0 = true;
            VoIPService sharedInstance2 = VoIPService.getSharedInstance();
            if (sharedInstance2 != null && sharedInstance2.getVideoState(false) == 2) {
                qqcVar3.d0.setStub(hrc.d().s);
                qqcVar3.e0.setStub(hrc.d().r);
            }
            qqcVar3.u0.setAlpha(0.0f);
            qqcVar3.y();
            qqcVar3.E0 = true;
            hrc.T = true;
            if (hrc.V != null) {
                hrc.U.getClass();
                throw null;
            }
            qqcVar3.L0.d();
            ol.e3(new aqc(qqcVar3, (byte) 11), 32L);
        } else {
            qqcVar3.F0 = 1.0f;
            qqcVar3.x();
        }
        irc.c();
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
        float f7 = hrc.d().d.x + hrc.d().F;
        float f8 = hrc.d().d.y + hrc.d().G;
        final float x = this.Z.getX();
        final float y = this.Z.getY();
        final float scaleX = this.Z.getScaleX();
        hrc.U.getClass();
        final float measuredWidth2 = f7 - ((this.d0.getMeasuredWidth() - (this.d0.getMeasuredWidth() * 0.25f)) / 2.0f);
        final float measuredHeight2 = f8 - ((this.d0.getMeasuredHeight() - (this.d0.getMeasuredHeight() * 0.25f)) / 2.0f);
        boolean z4 = this.m0;
        xpc xpcVar = this.Z;
        final float f9 = 0.0f;
        if (z4) {
            int measuredWidth3 = xpcVar.getMeasuredWidth();
            if (!this.n0 || measuredWidth3 == 0) {
                c = 0;
                f5 = 0.0f;
                measuredWidth = 1.0f;
                f6 = 1.0f;
                z3 = false;
            } else {
                f5 = (this.u0.getMeasuredWidth() / measuredWidth3) * 0.25f * 0.4f;
                c = 0;
                measuredWidth = cq1.v(hrc.d().f, 0.25f, 0.4f, (hrc.d().f * 0.25f) + (f7 - ((this.Z.getMeasuredWidth() - (this.Z.getMeasuredWidth() * f5)) / 2.0f))) - ol.M(4.0f);
                f6 = cq1.v(hrc.d().h, 0.25f, 0.4f, (hrc.d().h * 0.25f) + (f8 - ((this.Z.getMeasuredHeight() - (this.Z.getMeasuredHeight() * f5)) / 2.0f))) - ol.M(4.0f);
                z3 = true;
            }
            float f10 = f5;
            measuredHeight = f6;
            z2 = z3;
            f = f10;
        } else {
            c = 0;
            measuredWidth = f7 - ((xpcVar.getMeasuredWidth() - (this.Z.getMeasuredWidth() * 0.25f)) / 2.0f);
            measuredHeight = f8 - ((this.Z.getMeasuredHeight() - (this.Z.getMeasuredHeight() * 0.25f)) / 2.0f);
            f = 0.25f;
            z2 = true;
        }
        final float f11 = measuredWidth;
        final float M = this.m0 ? ol.M(4.0f) : 0.0f;
        final float M2 = (ol.M(4.0f) * 1.0f) / f;
        if (this.m0) {
            hrc.U.getClass();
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
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: eqc
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float f13 = 1.0f - floatValue;
                qqc qqcVar = qqc.this;
                qqcVar.F0 = f13;
                qqcVar.x();
                if (z2) {
                    float f14 = (f * floatValue) + (scaleX * f13);
                    qqcVar.Z.setScaleX(f14);
                    qqcVar.Z.setScaleY(f14);
                    qqcVar.Z.setTranslationX((f11 * floatValue) + (x * f13));
                    qqcVar.Z.setTranslationY((measuredHeight * floatValue) + (y * f13));
                    qqcVar.Z.setCornerRadius((M2 * floatValue) + (M * f13));
                    qqcVar.Z.setAlpha((f9 * floatValue) + (1.0f * f13));
                }
                float f15 = (f12 * floatValue) + (1.0f * f13);
                qqcVar.d0.setScaleX(f15);
                qqcVar.d0.setScaleY(f15);
                float f16 = 0.0f * f13;
                float f17 = (measuredWidth2 * floatValue) + f16;
                float f18 = (measuredHeight2 * floatValue) + f16;
                qqcVar.d0.setTranslationX(f17);
                qqcVar.d0.setTranslationY(f18);
                qqcVar.d0.setRoundCorners(((ol.M(4.0f) * floatValue) * 1.0f) / f15);
                if (!qqcVar.Z.Q) {
                    qqcVar.e0.d(false, floatValue);
                }
                qqcVar.u0.invalidate();
            }
        });
        return ofFloat;
    }

    public final void b() {
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().unregisterStateListener(this);
        }
        es7.e().n(this, es7.R4);
        es7.f(this.a).n(this, es7.P4);
        es7.e().n(this, es7.l4);
        es7.e().n(this, es7.D2);
        es7.e().n(this, es7.J5);
        thc thcVar = this.N;
        if (thcVar != null) {
            thcVar.dismiss();
            this.N = null;
        }
    }

    public final void c(boolean z) {
        ValueAnimator ofFloat;
        if (this.B0 && this.C0 != z && this.x0) {
            this.C0 = z;
            wsc wscVar = this.x;
            byte b = 1;
            if (wscVar.L && z != wscVar.F) {
                wscVar.F = z;
                float[] fArr = {1.0f, 0.0f};
                if (z) {
                    // fill-array-data instruction
                    fArr[0] = 0.0f;
                    fArr[1] = 1.0f;
                    ofFloat = ValueAnimator.ofFloat(fArr);
                } else {
                    ofFloat = ValueAnimator.ofFloat(fArr);
                }
                wscVar.c = ofFloat;
                ofFloat.addUpdateListener(new vsc(wscVar, b));
                wscVar.c.setInterpolator(j63.f);
                wscVar.c.setDuration(200L);
                wscVar.c.start();
            }
            if (z) {
                int i = mka.a1;
                if (i < 2) {
                    mka.a1 = i + 2;
                    SharedPreferences.Editor edit = zg7.e1().edit();
                    edit.putInt("callEncryptionHintDisplayedCount", mka.a1);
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
                op8.t(translationY, j63Var, 400L);
                this.S.animate().setListener(null).cancel();
                this.S.setVisibility(0);
                this.S.setTranslationY(-ol.M(120.0f));
                this.S.setScaleX(0.7f);
                this.S.setScaleY(0.7f);
                this.S.setAlpha(0.0f);
                this.S.animate().alpha(1.0f).translationY(0.0f).scaleX(1.0f).scaleY(1.0f).setDuration(400L).setListener(new fqc(this, (byte) 3)).setInterpolator(j63Var).start();
            } else {
                if (this.E.getVisibility() == 0) {
                    this.E.animate().setStartDelay(50L).translationY(0.0f).scaleX(1.0f).scaleY(1.0f).alpha(1.0f).setDuration(250L).setInterpolator(j63.f).start();
                }
                this.P.animate().setListener(null).cancel();
                ViewPropertyAnimator duration = this.P.animate().alpha(0.0f).scaleY(0.3f).scaleX(0.3f).setDuration(230L);
                j63 j63Var2 = j63.f;
                duration.setInterpolator(j63Var2).setListener(new ai4(this.P)).start();
                this.O.animate().scaleX(1.0f).scaleY(1.0f).translationY(0.0f).setInterpolator(j63Var2).setDuration(280L).start();
                this.S.animate().setListener(null).cancel();
                this.S.animate().alpha(0.0f).scaleY(0.7f).scaleX(0.7f).translationY(-ol.M(120.0f)).setListener(new fqc(this, (byte) 4)).setDuration(250L).setInterpolator(j63Var2).start();
            }
            this.q0 = this.p0;
            y();
        }
    }

    public final void d() {
        this.u0.b();
    }

    @Override // as7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == es7.P4) {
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
        if (i == es7.l4) {
            v(true);
            return;
        }
        if (i == es7.D2) {
            this.u0.b();
            return;
        }
        if (i == es7.R4) {
            this.E.setAmplitude(((Float) objArr[0]).floatValue() * 15.0f);
            return;
        }
        if (i == es7.J5) {
            boolean booleanValue = ((Boolean) objArr[0]).booleanValue();
            this.g0 = booleanValue;
            if (booleanValue) {
                this.E.b(true, true);
            }
        }
    }

    public final void e() {
        qqc qqcVar;
        byte b = 0;
        if (this.g1) {
            this.g1 = false;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
            this.i1 = ofFloat;
            qqcVar = this;
            ofFloat.addUpdateListener(new tv4(qqcVar, this.f1, this.Y0, this.Z0, (byte) 2));
            qqcVar.i1.addListener(new fqc(qqcVar, b));
            qqcVar.i1.setDuration(350L);
            qqcVar.i1.setInterpolator(j63.f);
            qqcVar.i1.start();
        } else {
            qqcVar = this;
        }
        qqcVar.h1 = false;
        qqcVar.a1 = false;
    }

    public final void f() {
        this.e0.d.b(VideoCapturerDevice.getEglBase().getEglBaseContext(), new gqc(this));
        this.d0.d.c(VideoCapturerDevice.getEglBase().getEglBaseContext(), new hqc(this), EglBase.CONFIG_PLAIN, new rqc());
        this.c0.b(VideoCapturerDevice.getEglBase().getEglBaseContext(), null);
    }

    public final void g() {
        if (this.G0 || this.E0) {
            return;
        }
        kqc kqcVar = this.o0;
        if (kqcVar != null) {
            kqcVar.a(false, false);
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
                qqc qqcVar = m1;
                hrc.f(qqcVar.b, qqcVar.a, qqcVar.u0.getMeasuredWidth(), measuredHeight, 1);
                WindowInsets windowInsets = m1.r0;
                if (windowInsets != null) {
                    hrc.W = windowInsets.getSystemWindowInsetTop();
                    m1.r0.getSystemWindowInsetBottom();
                }
            }
            if (hrc.d() != null) {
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
                hrc.T = true;
                this.E0 = true;
                ValueAnimator a = a(false);
                this.L0.d();
                a.addListener(new fqc(this, b));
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
        this.n.c(R.drawable.calls_decline, -1, -1041108, 1.0f, true, pf6.M0(2131743049, null), false, false);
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
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: cqc
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator3) {
                float floatValue = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                qqc qqcVar = qqc.this;
                qqcVar.f0.setTranslationY(M2 * floatValue);
                int i = (int) (marginEnd - ((r0 + M) * floatValue));
                ViewGroup.MarginLayoutParams marginLayoutParams2 = marginLayoutParams;
                marginLayoutParams2.leftMargin = i;
                marginLayoutParams2.rightMargin = i;
                qqcVar.f0.requestLayout();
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
        animatorSet.addListener(new aj8((Object) this, (Object) runnable, (byte) 22));
        animatorSet.start();
        ol.e3(new aqc(this, (byte) 7), 133L);
    }

    public final void j(htc htcVar, VoIPService voIPService) {
        if (!this.n0) {
            htcVar.d(2, false, false);
            htcVar.setOnBtnClickedListener(null);
            htcVar.setEnabled(false);
        } else {
            htcVar.setEnabled(true);
            if (voIPService.isFrontFaceCamera()) {
                htcVar.d(2, !voIPService.isSwitchingCamera(), false);
            } else {
                htcVar.d(2, voIPService.isSwitchingCamera(), false);
            }
            htcVar.setOnBtnClickedListener(new o98((Object) this, (Object) voIPService, (Object) htcVar, (byte) 19));
        }
    }

    public final void k(htc htcVar, VoIPService voIPService, boolean z) {
        htcVar.d(1, voIPService.isMicMute(), false);
        xpc xpcVar = this.Z;
        boolean isMicMute = voIPService.isMicMute();
        ValueAnimator valueAnimator = xpcVar.g0;
        if (z) {
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(xpcVar.L, isMicMute ? 1.0f : 0.0f);
            xpcVar.g0 = ofFloat;
            ofFloat.addUpdateListener(xpcVar.h0);
            xpcVar.g0.setDuration(150L);
            xpcVar.g0.start();
        } else {
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            xpcVar.L = isMicMute ? 1.0f : 0.0f;
            xpcVar.invalidate();
        }
        htcVar.setOnBtnClickedListener(new zpc(this, (byte) 4));
    }

    public final void l(final htc htcVar, final VoIPService voIPService) {
        VoipAudioManager voipAudioManager = VoipAudioManager.get();
        final int i = 0;
        if (voIPService.isBluetoothOn()) {
            htcVar.d(4, false, false);
            i = 2;
        } else if (voipAudioManager.isSpeakerphoneOn()) {
            htcVar.d(5, true, false);
        } else {
            htcVar.d(5, false, false);
            i = 1;
        }
        htcVar.setEnabled(true);
        htcVar.setOnBtnClickedListener(new ftc() { // from class: dqc
            @Override // ftc
            public final void c(gtc gtcVar) {
                if (VoIPService.getSharedInstance() != null) {
                    qqc qqcVar = qqc.this;
                    ol.r(qqcVar.S0);
                    qqcVar.R0 = false;
                    VoIPService.getSharedInstance().toggleSpeakerphoneOrShowRouteSheet(qqcVar.b, false, Integer.valueOf(i));
                    qqcVar.l(htcVar, voIPService);
                }
            }
        });
    }

    public final void m(htc htcVar, VoIPService voIPService, boolean z) {
        if (!((this.n0 || this.m0) ? true : voIPService.isVideoAvailable())) {
            htcVar.d(3, true, false);
            htcVar.setOnClickListener(null);
            htcVar.setEnabled(false);
            return;
        }
        if (!this.n0) {
            htcVar.d(3, true, z);
        } else if (voIPService.isScreencast()) {
            htcVar.d(3, false, z);
        } else {
            htcVar.d(3, false, z);
        }
        htcVar.setOnBtnClickedListener(new zpc(this, (byte) 5));
        htcVar.setEnabled(true);
    }

    public final void o(boolean z, boolean z2) {
        boolean z3 = (this.n0 || this.m0) ? false : true;
        vr5 vr5Var = this.E;
        byte b = 8;
        if (!z) {
            vr5Var.animate().setListener(null).cancel();
            this.E.setTranslationY(0.0f);
            this.E.setAlpha(1.0f);
            this.E.setScaleX(1.0f);
            this.E.setScaleY(1.0f);
            this.E.setVisibility(z3 ? 0 : 8);
        } else if (z3) {
            if (vr5Var.getTag() == null) {
                this.E.animate().setListener(null).cancel();
                this.E.setVisibility(0);
                if (!this.C0) {
                    vr5 vr5Var2 = this.E;
                    if (z2) {
                        vr5Var2.setAlpha(0.0f);
                        this.E.animate().alpha(1.0f).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(150L).setInterpolator(j63.f).start();
                    } else {
                        vr5Var2.setAlpha(0.0f);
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
        } else if (vr5Var.getTag() != null) {
            this.E.animate().setListener(null).cancel();
            this.E.setTranslationY(0.0f);
            this.E.animate().alpha(0.0f).setDuration(150L).scaleX(0.1f).scaleY(0.1f).setInterpolator(j63.f).setListener(new fqc(this, b)).start();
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
        irc.c();
        y();
    }

    @Override // org.telegram.messenger.voip.VoIPService.StateListener
    public final void onSignalBarsCountChanged(int i) {
        zsc zscVar;
        if (i > 0) {
            this.j1 = true;
        }
        if (this.G == null || (zscVar = this.w) == null) {
            return;
        }
        int i2 = zscVar.W;
        if ((i2 == 2 || i2 == 3) && this.j1) {
            ol.e3(new ni7((Object) this, i, (byte) 28), 400L);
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
        u73Var.S = pf6.M0(2131743046, null);
        u73Var.U = charSequence;
        u73Var.m0 = pf6.M0(2131747545, null);
        u73Var.n0 = null;
        u73Var.show();
        for (int i = 0; i < 3; i++) {
            if (zArr[i] && (textView = (TextView) u73Var.c(-(i + 1))) != null) {
                vub.X(textView, xtb.q7, u73Var.j1);
            }
        }
        u73Var.setCanceledOnTouchOutside(true);
        u73Var.setOnDismissListener(new jf8(this, (byte) 15));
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
        xpc xpcVar = this.Z;
        if (i != 0) {
            boolean z2 = (xpcVar.getTag() == null || ((Integer) this.Z.getTag()).intValue() == 0) ? false : z;
            xpc xpcVar2 = this.Z;
            if (!z) {
                xpcVar2.setVisibility(0);
            } else if (xpcVar2.getTag() != null && ((Integer) this.Z.getTag()).intValue() == 0) {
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
                animatorSet3.playTogether(ObjectAnimator.ofFloat(this.Z, (Property<xpc, Float>) View.ALPHA, 0.0f, 1.0f), ObjectAnimator.ofFloat(this.Z, (Property<xpc, Float>) View.SCALE_X, 0.7f, 1.0f), ObjectAnimator.ofFloat(this.Z, (Property<xpc, Float>) View.SCALE_Y, 0.7f, 1.0f));
                this.A0 = animatorSet3;
                animatorSet3.setDuration(150L).start();
            }
            if (this.Z.getTag() == null || ((Integer) this.Z.getTag()).intValue() != 2) {
                xpc xpcVar3 = this.Z;
                if (xpcVar3.E < 0.0f) {
                    xpcVar3.d(1.0f, 1.0f);
                    this.b0 = true;
                }
            }
            this.Z.c(i == 2, z2);
            this.b0 = i != 2;
        } else if (!z) {
            xpcVar.setVisibility(8);
        } else if (xpcVar.getTag() != null && ((Integer) this.Z.getTag()).intValue() != 0) {
            AnimatorSet animatorSet4 = this.A0;
            if (animatorSet4 != null) {
                animatorSet4.removeAllListeners();
                this.A0.cancel();
            }
            AnimatorSet animatorSet5 = new AnimatorSet();
            xpc xpcVar4 = this.Z;
            animatorSet5.playTogether(ObjectAnimator.ofFloat(xpcVar4, (Property<xpc, Float>) View.ALPHA, xpcVar4.getAlpha(), 0.0f));
            if (this.Z.getTag() != null && ((Integer) this.Z.getTag()).intValue() == 2) {
                xpc xpcVar5 = this.Z;
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(xpcVar5, (Property<xpc, Float>) View.SCALE_X, xpcVar5.getScaleX(), 0.7f);
                xpc xpcVar6 = this.Z;
                animatorSet5.playTogether(ofFloat, ObjectAnimator.ofFloat(xpcVar6, (Property<xpc, Float>) View.SCALE_Y, xpcVar6.getScaleX(), 0.7f));
            }
            this.A0 = animatorSet5;
            animatorSet5.addListener(new fqc(this, (byte) 7));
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
        t2c t2cVar = this.Q0;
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
                ofFloat.addUpdateListener(t2cVar);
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
            ofFloat2.addUpdateListener(t2cVar);
            this.P0.setDuration(150L).setInterpolator(j63Var2);
            this.P0.start();
            ol.r(this.S0);
            this.R0 = false;
            this.j0.setEnabled(false);
            this.O0.f(true);
            i = es7.f2;
            this.x0 = z;
            jqc jqcVar = this.u0;
            if (z) {
                jqcVar.setSystemUiVisibility(jqcVar.getSystemUiVisibility() | 4);
            } else {
                jqcVar.setSystemUiVisibility(jqcVar.getSystemUiVisibility() & (-5));
            }
            this.M0.animate().translationY((-ol.M(16.0f)) - (this.x0 ? ol.M(80.0f) : 0)).setDuration(150L).setStartDelay(i).setInterpolator(j63.f).start();
        }
        i = 0;
        this.x0 = z;
        jqc jqcVar2 = this.u0;
        if (z) {
        }
        this.M0.animate().translationY((-ol.M(16.0f)) - (this.x0 ? ol.M(80.0f) : 0)).setDuration(150L).setStartDelay(i).setInterpolator(j63.f).start();
    }

    public final void s() {
        if (VoIPService.getSharedInstance() != null) {
            aqc aqcVar = this.S0;
            ol.r(aqcVar);
            this.R0 = false;
            if (this.z0 && this.x0) {
                ol.e3(aqcVar, 3000L);
                this.R0 = true;
            }
        }
    }

    public final void t() {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            if (this.w0.isTouchExplorationEnabled()) {
                this.s.announceForAccessibility(!this.n0 ? pf6.M0(2131754727, null) : pf6.M0(2131754728, null));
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
                kqc kqcVar = new kqc(this, this.s.getContext(), r0[0], r0[1]);
                this.o0 = kqcVar;
                WindowInsets windowInsets = this.r0;
                if (windowInsets != null) {
                    kqcVar.setBottomPadding(windowInsets.getSystemWindowInsetBottom());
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
                transitionSet.excludeChildren(nsc.class, true);
                transitionSet.excludeChildren(htc.class, true);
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
                this.n.c(R.drawable.calls_decline, -1, -1041108, 1.0f, true, pf6.M0(2131743049, null), false, z);
                this.n.setOnClickListener(new bqc(this, null == true ? 1 : 0));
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
            ve4.g(e, false);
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
                                    TLRPC.TL_messages_stickerSet m0 = hw6.d0(i3).m0(tL_inputStickerSetShortName, Integer.valueOf((int) r3), false, true, new bn9(this, (byte) 24));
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
                                            if (TextUtils.equals(t87.V(document, null, null).replace("️", ""), replace)) {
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
                            op8.t(r6[i8].animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f), j63.k, 250L);
                        }
                    }
                }
                this.O0.postDelayed(new aqc(this, (byte) 9), 1000L);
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
        lqc lqcVar = this.s;
        if (lqcVar != null) {
            lqcVar.invalidate();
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
        xpc xpcVar;
        xpc xpcVar2;
        boolean z7;
        boolean z8;
        boolean z9;
        ksc kscVar;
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
            this.G.b(pf6.M0(2131743057, null), true, z14);
        } else {
            if (i5 != 3) {
                if (i5 == 4) {
                    this.G.b(pf6.M0(2131743046, null), false, z14);
                    VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                    String lastError = sharedInstance2 != null ? sharedInstance2.getLastError() : Instance.ERROR_UNKNOWN;
                    if (TextUtils.equals(lastError, Instance.ERROR_UNKNOWN)) {
                        ol.e3(new aqc(this, (byte) 2), 1000L);
                    } else if (TextUtils.equals(lastError, Instance.ERROR_INCOMPATIBLE)) {
                        p(ol.T2(pf6.a0("VoipPeerIncompatible", null, 2131742901, ix2.m(0, user.first_name, user.last_name))));
                    } else if (TextUtils.equals(lastError, Instance.ERROR_PEER_OUTDATED)) {
                        if (this.U0) {
                            String a0 = pf6.a0("VoipPeerVideoOutdated", null, 2131742899, mhc.k(user, true));
                            boolean[] zArr = new boolean[1];
                            u73 u73Var = new u73(0, null, this.b);
                            boolean[] zArr2 = new boolean[3];
                            u73Var.S = pf6.M0(2131743046, null);
                            u73Var.U = ol.T2(a0);
                            String M0 = pf6.M0(2131752562, null);
                            zpc zpcVar = new zpc(this, (byte) 1);
                            u73Var.o0 = M0;
                            u73Var.p0 = zpcVar;
                            String M02 = pf6.M0(2131742898, null);
                            k2a k2aVar = new k2a(this, zArr, (byte) 22);
                            u73Var.m0 = M02;
                            u73Var.n0 = k2aVar;
                            u73Var.show();
                            for (int i7 = 0; i7 < 3; i7++) {
                                if (zArr2[i7] && (textView = (TextView) u73Var.c(-(i7 + 1))) != null) {
                                    vub.X(textView, xtb.q7, u73Var.j1);
                                }
                            }
                            u73Var.setCanceledOnTouchOutside(true);
                            u73Var.setOnDismissListener(new of(this, zArr, (byte) 17));
                        } else {
                            p(ol.T2(pf6.a0("VoipPeerOutdated", null, 2131742900, mhc.k(user, true))));
                        }
                    } else if (TextUtils.equals(lastError, Instance.ERROR_PRIVACY)) {
                        p(ol.T2(pf6.a0(null, null, 2131752579, ix2.m(0, user.first_name, user.last_name))));
                        qj.i0(this.b, this.a, user.id);
                    } else if (TextUtils.equals(lastError, Instance.ERROR_AUDIO_IO)) {
                        p("Error initializing audio hardware");
                    } else if (TextUtils.equals(lastError, Instance.ERROR_LOCALIZED)) {
                        this.u0.b();
                    } else if (TextUtils.equals(lastError, Instance.ERROR_CONNECTION_SERVICE)) {
                        p(pf6.M0(2131743048, null));
                    } else {
                        ol.e3(new aqc(this, (byte) 1), 1000L);
                    }
                } else if (i5 != 5) {
                    switch (i5) {
                        case 11:
                            boolean z15 = sharedInstance != null && sharedInstance.hasRate();
                            this.e0.c();
                            if (!z15 || this.G0) {
                                ol.e3(new aqc(this, (byte) 0), 200L);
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
                                    ol.e3(new jmc(this, sharedInstance, b2), 2L);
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
                                    this.V.a(new ypc(this, sharedInstance, b), false);
                                }
                                this.R.setVisibility(b);
                                gp0 gp0Var = this.R;
                                zpc zpcVar2 = new zpc(this, b);
                                a89[] a89VarArr = (a89[]) gp0Var.d;
                                gp0Var.e = zpcVar2;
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
                                while (i9 < a89VarArr.length) {
                                    AnimatorSet animatorSet2 = new AnimatorSet();
                                    a89VarArr[i9].setAlpha(f4);
                                    float[] fArr = new float[i6];
                                    // fill-array-data instruction
                                    fArr[0] = 0.0f;
                                    fArr[1] = 1.0f;
                                    ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(a89VarArr[i9], (Property<a89, Float>) property, fArr);
                                    float[] fArr2 = new float[i6];
                                    // fill-array-data instruction
                                    fArr2[0] = 0.3f;
                                    fArr2[1] = 1.0f;
                                    ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(a89VarArr[i9], (Property<a89, Float>) property2, fArr2);
                                    AnimatorSet animatorSet3 = animatorSet;
                                    float[] fArr3 = new float[i6];
                                    // fill-array-data instruction
                                    fArr3[0] = 0.3f;
                                    fArr3[1] = 1.0f;
                                    ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat(a89VarArr[i9], (Property<a89, Float>) property3, fArr3);
                                    a89 a89Var = a89VarArr[i9];
                                    Property property5 = property3;
                                    float[] fArr4 = new float[i6];
                                    fArr4[0] = ol.M(30.0f);
                                    fArr4[1] = 0.0f;
                                    ObjectAnimator ofFloat7 = ObjectAnimator.ofFloat(a89Var, (Property<a89, Float>) property4, fArr4);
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
                                    duration.setInterpolator(j63Var2).setListener(new ai4(this.P)).start();
                                    this.O.animate().scaleX(1.0f).scaleY(1.0f).translationY(0.0f).setInterpolator(j63Var2).setDuration(250L).start();
                                    this.S.animate().alpha(0.0f).scaleY(0.7f).scaleX(0.7f).translationY(-ol.M(120.0f)).setListener(new ai4(this.P)).setDuration(250L).setInterpolator(j63Var2).start();
                                }
                                for (af0 af0Var : this.W) {
                                    af0Var.animate().alpha(0.0f).scaleX(0.0f).scaleY(0.0f).setInterpolator(j63.f).setDuration(250L).start();
                                }
                                this.F.animate().alpha(0.0f).setDuration(70L).setListener(new fqc(this, (byte) 5)).start();
                                ViewPropertyAnimator alpha = this.L.animate().alpha(0.0f);
                                j63 j63Var3 = j63.f;
                                op8.t(alpha, j63Var3, 250L);
                                this.L.setVisibility(8);
                                this.G.d(false, true);
                                this.G.c(false);
                                lsc lscVar = this.G.d;
                                lscVar.n = true;
                                lscVar.invalidate();
                                vr5 vr5Var = this.E;
                                vr5Var.setShowWaves(false);
                                AnimatorSet animatorSet4 = vr5Var.c;
                                if (animatorSet4 != null) {
                                    animatorSet4.cancel();
                                }
                                AnimatorSet animatorSet5 = new AnimatorSet();
                                vr5Var.c = animatorSet5;
                                Property property6 = View.ALPHA;
                                float[] fArr5 = new float[i11];
                                fArr5[0] = vr5Var.getAlpha();
                                fArr5[1] = 1.0f;
                                ObjectAnimator ofFloat8 = ObjectAnimator.ofFloat(vr5Var, (Property<vr5, Float>) property6, fArr5);
                                Property property7 = View.TRANSLATION_Y;
                                float[] fArr6 = new float[i11];
                                fArr6[0] = vr5Var.getTranslationY();
                                fArr6[1] = -ol.M(24.0f);
                                ObjectAnimator ofFloat9 = ObjectAnimator.ofFloat(vr5Var, (Property<vr5, Float>) property7, fArr6);
                                Property property8 = View.SCALE_X;
                                float[] fArr7 = new float[3];
                                fArr7[0] = vr5Var.getScaleX();
                                fArr7[1] = 0.9f;
                                fArr7[i11] = 1.0f;
                                ObjectAnimator ofFloat10 = ObjectAnimator.ofFloat(vr5Var, (Property<vr5, Float>) property8, fArr7);
                                Property property9 = View.SCALE_Y;
                                float[] fArr8 = new float[3];
                                fArr8[0] = vr5Var.getScaleY();
                                fArr8[1] = 0.9f;
                                fArr8[i11] = 1.0f;
                                ObjectAnimator ofFloat11 = ObjectAnimator.ofFloat(vr5Var, (Property<vr5, Float>) property9, fArr8);
                                Animator[] animatorArr2 = new Animator[4];
                                animatorArr2[0] = ofFloat8;
                                animatorArr2[1] = ofFloat9;
                                animatorArr2[i11] = ofFloat10;
                                animatorArr2[3] = ofFloat11;
                                animatorSet5.playTogether(animatorArr2);
                                vr5Var.c.setInterpolator(j63Var3);
                                vr5Var.c.setDuration(300L);
                                vr5Var.c.setStartDelay(250L);
                                vr5Var.c.start();
                                u(true);
                                this.n.setVisibility(4);
                                this.a0.setAlpha(0.0f);
                                this.a0.setVisibility(8);
                                this.Z.setAlpha(0.0f);
                                this.Z.setVisibility(8);
                                kqc kqcVar = this.o0;
                                if (kqcVar != null) {
                                    kqcVar.a(false, false);
                                }
                                this.M0.animate().alpha(0.0f).setDuration(250L).start();
                                break;
                            }
                            break;
                        case 12:
                            if (this.q0 != 12) {
                                this.G.b(pf6.M0(2131743047, null), true, z14);
                                break;
                            }
                            break;
                        case 13:
                            this.G.b(pf6.M0(2131742856, null), true, z14);
                            break;
                        case 14:
                            this.G.b(pf6.M0(2131742884, null), true, z14);
                            break;
                        case 15:
                            this.f0.setRetryMod(false);
                            if (sharedState != null) {
                                if (sharedState.isConference()) {
                                    this.G.b(pf6.M0(2131742936, null), false, z14);
                                    this.f0.setTranslationY(0.0f);
                                } else if (sharedState.isCallingVideo()) {
                                    this.G.b(pf6.M0(2131742935, null), false, z14);
                                    this.f0.setTranslationY(-ol.M(60.0f));
                                }
                                z = false;
                                z2 = false;
                                break;
                            }
                            this.G.b(pf6.M0(2131742938, null), false, z14);
                            this.f0.setTranslationY(0.0f);
                            z = false;
                            z2 = false;
                        case 16:
                            if (this.q0 != 16) {
                                this.G.b(pf6.M0(2131742883, null), true, z14);
                                break;
                            }
                            break;
                        case 17:
                            this.G.b(pf6.M0(2131743130, null), false, z14);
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
                        ksc kscVar2 = this.d0;
                        if (z14) {
                            kscVar2.animate().alpha(f3).setDuration(250L).start();
                        } else {
                            kscVar2.animate().cancel();
                            this.d0.setAlpha(f3);
                        }
                        if (!this.d0.d.c.P && !this.I0) {
                            i = 0;
                            this.m0 = false;
                            if (!this.n0 || this.m0) {
                                this.w.setVisibility(4);
                            } else {
                                this.w.setVisibility(i);
                                ksc kscVar3 = this.d0;
                                if (z14) {
                                    kscVar3.animate().alpha(0.0f).setDuration(250L).start();
                                } else {
                                    kscVar3.animate().cancel();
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
                                    this.f0.animate().setListener(new fqc(this, (byte) 9)).alpha(0.0f);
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
                                jsc jscVar = (!this.n0 || sharedInstance.isScreencast()) ? null : this.e0.d;
                                if (!this.l1 || (kscVar = this.k1) == null) {
                                    if (z4) {
                                        videoSink = this.c0;
                                        sharedInstance.setSinks(jscVar, videoSink);
                                        if (z14) {
                                            drc drcVar = this.M0;
                                            drcVar.f = false;
                                            if (!drcVar.e && drcVar.getParent() != null) {
                                                TransitionManager.beginDelayedTransition(drcVar, drcVar.d);
                                            }
                                        }
                                        isMicMute = sharedInstance.isMicMute();
                                        drc drcVar2 = this.M0;
                                        if (isMicMute) {
                                            drcVar2.c("self-muted");
                                        } else {
                                            drcVar2.a(R.drawable.calls_mute_mini, pf6.M0(2131742924, null), "self-muted");
                                        }
                                        if ((!this.n0 || this.m0) && (((i3 = this.p0) == 3 || i3 == 5) && sharedInstance.getCallDuration() > 500)) {
                                            remoteAudioState = sharedInstance.getRemoteAudioState();
                                            drc drcVar3 = this.M0;
                                            if (remoteAudioState != 0) {
                                                i4 = 1;
                                                drcVar3.a(R.drawable.calls_mute_mini, pf6.a0("VoipUserMicrophoneIsOff", null, 2131742865, drcVar3.b(mhc.k(user, true))), "muted");
                                            } else {
                                                i4 = 1;
                                                drcVar3.c("muted");
                                            }
                                            remoteVideoState = sharedInstance.getRemoteVideoState();
                                            drc drcVar4 = this.M0;
                                            if (remoteVideoState != 0) {
                                                Object[] objArr = new Object[i4];
                                                objArr[0] = drcVar4.b(mhc.k(user, i4));
                                                drcVar4.a(R.drawable.calls_camera_mini, pf6.a0("VoipUserCameraIsOff", null, 2131742866, objArr), MediaStreamTrack.VIDEO_TRACK_KIND);
                                            } else {
                                                drcVar4.c(MediaStreamTrack.VIDEO_TRACK_KIND);
                                            }
                                        } else {
                                            int remoteAudioState2 = sharedInstance.getRemoteAudioState();
                                            drc drcVar5 = this.M0;
                                            if (remoteAudioState2 == 0) {
                                                drcVar5.a(R.drawable.calls_mute_mini, pf6.a0("VoipUserMicrophoneIsOff", null, 2131742865, drcVar5.b(mhc.k(user, true))), "muted");
                                            } else {
                                                drcVar5.c("muted");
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
                                                    drc drcVar6 = this.M0;
                                                    if (drcVar6.f) {
                                                        drcVar6.e = z10;
                                                        ol.e3(new iqc(drcVar6, (byte) 2), 700L);
                                                    }
                                                    drcVar6.f = false;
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
                                        kscVar = this.d0;
                                    }
                                }
                                videoSink = kscVar.d;
                                sharedInstance.setSinks(jscVar, videoSink);
                                if (z14) {
                                }
                                isMicMute = sharedInstance.isMicMute();
                                drc drcVar22 = this.M0;
                                if (isMicMute) {
                                }
                                if (this.n0) {
                                }
                                remoteAudioState = sharedInstance.getRemoteAudioState();
                                drc drcVar32 = this.M0;
                                if (remoteAudioState != 0) {
                                }
                                remoteVideoState = sharedInstance.getRemoteVideoState();
                                drc drcVar42 = this.M0;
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
                            xpcVar = this.a0;
                            if (xpcVar.getParent() == null && z14) {
                                xpcVar.U = childsHight;
                            } else {
                                xpcVar.U = childsHight;
                            }
                            xpcVar2 = this.Z;
                            if (xpcVar2.getParent() == null && z14) {
                                xpcVar2.U = childsHight;
                            } else {
                                xpcVar2.U = childsHight;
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
                            xpc xpcVar3 = this.a0;
                            if (z4) {
                                if (xpcVar3.getTag() != null) {
                                    this.a0.setIsActive(false);
                                    this.a0.animate().alpha(0.0f).scaleX(0.5f).scaleY(0.5f).setListener(new fqc(this, (byte) 6)).setDuration(150L).setInterpolator(j63.f).start();
                                    this.a0.setTag(null);
                                }
                            } else if (xpcVar3.getTag() == null) {
                                this.a0.setIsActive(z7);
                                if (this.a0.getVisibility() != 0) {
                                    this.a0.setVisibility(0);
                                    this.a0.setAlpha(0.0f);
                                    this.a0.setScaleX(0.5f);
                                    this.a0.setScaleY(0.5f);
                                }
                                this.a0.animate().setListener(null).cancel();
                                xpc xpcVar4 = this.a0;
                                xpcVar4.d0 = true;
                                xpcVar4.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).setInterpolator(j63.f).setStartDelay(150L).withEndAction(new aqc(this, (byte) 3)).start();
                                this.a0.setTag(1);
                            }
                            this.Z.a();
                            this.a0.a();
                            w();
                            if (this.p0 == 3) {
                                wsc wscVar = this.x;
                                if (wscVar.L && !wscVar.E) {
                                    wscVar.E = true;
                                    int M3 = ol.M(12.0f);
                                    wscVar.G = M3;
                                    ValueAnimator ofInt = ValueAnimator.ofInt(0, M3);
                                    wscVar.c = ofInt;
                                    ofInt.addUpdateListener(new vsc(wscVar, (byte) 0));
                                    wscVar.c.setInterpolator(j63.g);
                                    wscVar.c.setDuration(200L);
                                    wscVar.c.start();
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
                                    aqc aqcVar = this.T0;
                                    ol.r(aqcVar);
                                    if (this.p0 == 3) {
                                        ol.e3(aqcVar, 10000L);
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
                            aqc aqcVar2 = this.T0;
                            ol.r(aqcVar2);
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
                    xpcVar = this.a0;
                    if (xpcVar.getParent() == null) {
                    }
                    xpcVar.U = childsHight;
                    xpcVar2 = this.Z;
                    if (xpcVar2.getParent() == null) {
                    }
                    xpcVar2.U = childsHight;
                    this.Z.setUiVisible(this.x0);
                    this.a0.setUiVisible(this.x0);
                    if (this.n0) {
                    }
                    xpc xpcVar32 = this.a0;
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
                    aqc aqcVar22 = this.T0;
                    ol.r(aqcVar22);
                    if (this.p0 == 3) {
                    }
                }
            }
            v(z14);
            if (this.p0 == 5) {
                z = this.s0;
                if (!z && this.q0 != 5) {
                    this.G.b(pf6.M0(2131743057, null), true, z14);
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

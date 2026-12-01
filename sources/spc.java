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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class spc implements VoIPService.StateListener, jr7 {
    public static spc m1;
    public AnimatorSet A0;
    public boolean B0;
    public boolean C0;
    public boolean D0;
    public br5 E;
    public boolean E0;
    public TextView F;
    public float F0;
    public krc G;
    public boolean G0;
    public rpc H;
    public boolean H0;
    public ImageView I;
    public boolean I0;
    public ImageView J;
    public boolean J0;
    public int K;
    public long K0;
    public p41 L;
    public int M;
    public fqc M0;
    public vgc N;
    public dsc N0;
    public qtb O;
    public dsc O0;
    public FrameLayout P;
    public ValueAnimator P0;
    public t8 Q;
    public final y1c Q0;
    public uo0 R;
    public boolean R0;
    public f7 S;
    public final cpc S0;
    public TextView T;
    public qx0 U;
    public boolean U0;
    public a54 V;
    public float V0;
    public float W0;
    public float X0;
    public opc Y;
    public float Y0;
    public zoc Z;
    public float Z0;
    public final int a;
    public zoc a0;
    public boolean a1;
    public Activity b;
    public boolean b0;
    public float b1;
    public final TLRPC.User c;
    public esb c0;
    public float c1;
    public final TLRPC.User d;
    public nrc d0;
    public int d1;
    public ksc e;
    public nrc e0;
    public int e1;
    public ksc f;
    public o4 f0;
    public boolean g0;
    public boolean g1;
    public ksc h;
    public View h0;
    public boolean h1;
    public View i0;
    public ValueAnimator i1;
    public ooc j0;
    public boolean j1;
    public nrc k1;
    public boolean l1;
    public boolean m0;
    public ppc n;
    public boolean n0;
    public mpc o0;
    public int p0;
    public int q0;
    public WindowInsets r0;
    public npc s;
    public boolean s0;
    public float t0;
    public lpc u0;
    public int v0;
    public csc w;
    public AccessibilityManager w0;
    public zrc x;
    public esc y;
    public boolean z0;
    public final noc r = new noc();
    public final ne0[] W = new ne0[4];
    public final Drawable[] X = new Drawable[4];
    public final Paint k0 = new Paint();
    public final Paint l0 = new Paint();
    public boolean x0 = true;
    public float y0 = 1.0f;
    public final on L0 = new on((int[]) null);
    public final cpc T0 = new cpc(this, 13);
    public float f1 = 1.0f;

    public spc(int i) {
        byte b = 12;
        this.Q0 = new y1c(this, b);
        this.S0 = new cpc(this, b);
        this.a = i;
        this.c = fg7.s1(i).X1(Long.valueOf(bgc.h(i).e()));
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
        nr7.e().b(this, nr7.R4);
        nr7.f(i).b(this, nr7.P4);
        nr7.e().b(this, nr7.l4);
        nr7.e().b(this, nr7.D2);
        nr7.e().b(this, nr7.J5);
    }

    public static void h(int[] iArr, int i) {
        spc spcVar = m1;
        if (spcVar != null) {
            if (i == 101) {
                if (VoIPService.getSharedState() == null) {
                    spcVar.u0.b();
                    return;
                }
                if (iArr.length > 0 && iArr[0] == 0) {
                    spcVar.i(new nxa((byte) 10));
                } else if (!spcVar.b.shouldShowRequestPermissionRationale("android.permission.RECORD_AUDIO")) {
                    if (VoIPService.getSharedState() != null) {
                        VoIPService.getSharedState().declineIncomingCall();
                    }
                    dqc.h(spcVar.b, new cpc(spcVar, (byte) 4), i);
                    return;
                }
            }
            if (i == 102) {
                if (VoIPService.getSharedState() == null) {
                    spcVar.u0.b();
                } else {
                    if (iArr.length <= 0 || iArr[0] != 0) {
                        return;
                    }
                    spcVar.t();
                }
            }
        }
    }

    public static void n(Activity activity, int i) {
        int size;
        spc spcVar = m1;
        if (spcVar != null && spcVar.u0.getParent() == null) {
            spc spcVar2 = m1;
            if (spcVar2 != null) {
                spcVar2.d0.d.e();
                m1.e0.d.e();
                m1.c0.e();
                lpc lpcVar = m1.u0;
                if (lpcVar != null) {
                    lpcVar.d();
                }
                m1.b();
            }
            m1 = null;
        }
        if (m1 != null || activity.isFinishing()) {
            return;
        }
        boolean z = jqc.d() != null;
        if (VoIPService.getSharedState() == null || VoIPService.getSharedState().getUser() == null) {
            return;
        }
        spc spcVar3 = new spc(i);
        spcVar3.b = activity;
        m1 = spcVar3;
        lpc lpcVar2 = new lpc(activity, !z, spcVar3);
        m1.J0 = ((KeyguardManager) activity.getSystemService("keyguard")).inKeyguardRestrictedInputMode();
        ((PowerManager) activity.getSystemService("power")).isInteractive();
        m1.getClass();
        lpcVar2.setLockOnScreen(m1.J0);
        spcVar3.u0 = lpcVar2;
        bpc bpcVar = new bpc(spcVar3, (byte) 3);
        WeakHashMap weakHashMap = lmc.a;
        dmc.i(lpcVar2, bpcVar);
        ((WindowManager) activity.getSystemService("window")).addView(lpcVar2, wrc.a());
        spcVar3.t0 = ViewConfiguration.get(activity).getScaledTouchSlop();
        spcVar3.w0 = (AccessibilityManager) activity.getSystemService(AccessibilityManager.class);
        npc npcVar = new npc(spcVar3, activity);
        npcVar.setClipToPadding(false);
        npcVar.setClipChildren(false);
        npcVar.setBackgroundColor(-16777216);
        spcVar3.x();
        spcVar3.s = npcVar;
        VoIPServiceState sharedState = VoIPService.getSharedState();
        boolean z2 = sharedState != null && sharedState.isConference();
        noc nocVar = spcVar3.r;
        spcVar3.w = new csc(activity, z2, nocVar);
        nrc nrcVar = new nrc(activity, false, true, false, false);
        spcVar3.d0 = nrcVar;
        RendererCommon.ScalingType scalingType = RendererCommon.ScalingType.SCALE_ASPECT_FIT;
        nrcVar.d.setScalingType(scalingType);
        spcVar3.d0.d.setEnableHardwareScaler(true);
        spcVar3.d0.d.setRotateTextureWithScreen(true);
        spcVar3.d0.b0 = (byte) 1;
        npcVar.addView(spcVar3.w, uxe.c(-1.0f, -1));
        TLRPC.User user = spcVar3.d;
        zrc zrcVar = new zrc(activity, user, nocVar);
        spcVar3.x = zrcVar;
        npcVar.addView(zrcVar, uxe.c(-1.0f, -1));
        esc escVar = new esc(activity);
        byte b = 2;
        if (mb6.e(512)) {
            int i2 = ctb.a;
            Calendar calendar = Calendar.getInstance();
            calendar.setTimeInMillis(System.currentTimeMillis());
            int i3 = calendar.get(2);
            int i4 = calendar.get(5);
            calendar.get(12);
            calendar.get(11);
            if ((i3 == 11 && i4 >= 24 && i4 <= 31) || (i3 == 0 && i4 == 1)) {
                escVar.a = new vsa(0);
            }
        }
        spcVar3.y = escVar;
        npcVar.addView(escVar, uxe.c(220.0f, -1));
        npcVar.addView(spcVar3.d0);
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        new ie0(orientation, new int[]{-14994098, -14328963}).f(yl6.J0(1), new bvb(spcVar3, (byte) 1), 0L);
        zoc zocVar = new zoc(activity);
        spcVar3.Z = zocVar;
        zocVar.setDelegate(new bpc(spcVar3, b));
        spcVar3.Z.d(1.0f, 1.0f);
        spcVar3.b0 = true;
        nrc nrcVar2 = new nrc(activity, true, false);
        spcVar3.e0 = nrcVar2;
        nrcVar2.d.setIsCamera(true);
        spcVar3.e0.d.setUseCameraRotation(true);
        spcVar3.Z.setOnTapListener(new dpc(spcVar3, (byte) 1));
        spcVar3.e0.d.setMirror(true);
        spcVar3.Z.addView(spcVar3.e0);
        zoc zocVar2 = new zoc(activity);
        spcVar3.a0 = zocVar2;
        zocVar2.T = true;
        zocVar2.c(true, false);
        esb esbVar = new esb(activity);
        spcVar3.c0 = esbVar;
        esbVar.setEnableHardwareScaler(true);
        spcVar3.c0.setIsCamera(false);
        spcVar3.c0.setFpsReduction(30.0f);
        spcVar3.c0.setScalingType(scalingType);
        spcVar3.a0.addView(spcVar3.c0, uxe.e(-1, -2, 17));
        spcVar3.a0.setOnTapListener(new dpc(spcVar3, b));
        spcVar3.a0.setVisibility(8);
        npcVar.addView(spcVar3.Z, uxe.c(-2.0f, -2));
        npcVar.addView(spcVar3.a0);
        View view = new View(activity);
        spcVar3.h0 = view;
        view.setBackground(new GradientDrawable(orientation, new int[]{0, yn2.o(-16777216, nr7.K1)}));
        npcVar.addView(spcVar3.h0, uxe.e(-1, nr7.p2, 80));
        View view2 = new View(activity);
        spcVar3.i0 = view2;
        view2.setBackground(new GradientDrawable(orientation, new int[]{yn2.o(-16777216, nr7.m1), 0}));
        npcVar.addView(spcVar3.i0, uxe.e(-1, nr7.p2, 48));
        qtb qtbVar = new qtb((byte) 23, activity, spcVar3);
        spcVar3.O = qtbVar;
        qtbVar.setOrientation(0);
        spcVar3.O.setPadding(0, 0, 0, gl.M(30.0f));
        spcVar3.O.setClipToPadding(false);
        spcVar3.O.setContentDescription(ve6.M0(2131742946, null));
        spcVar3.O.setOnClickListener(new dpc(spcVar3, (byte) 3));
        spcVar3.Q = new t8(activity, nocVar);
        FrameLayout frameLayout = new FrameLayout(activity);
        spcVar3.P = frameLayout;
        frameLayout.addView(spcVar3.Q, uxe.d(-2, -2.0f, 3, 0.0f, 16.0f, 0.0f, 0.0f));
        spcVar3.P.setVisibility(8);
        spcVar3.P.setOnClickListener(new dpc(spcVar3, (byte) 4));
        f7 f7Var = new f7(activity, nocVar);
        spcVar3.S = f7Var;
        f7Var.setOrientation(1);
        TextView textView = new TextView(activity);
        spcVar3.T = textView;
        textView.setText(ve6.M0(2131743135, null));
        spcVar3.T.setTextSize(1, 15.0f);
        spcVar3.T.setTypeface(gl.o());
        spcVar3.T.setTextColor(-1);
        spcVar3.T.setGravity(17);
        qx0 qx0Var = new qx0((byte) 9, activity, spcVar3);
        spcVar3.U = qx0Var;
        qx0Var.setTextSize(1, 15.0f);
        spcVar3.U.setTextColor(-1);
        spcVar3.U.setGravity(17);
        spcVar3.U.setText(ve6.a0("CallEmojiKeyTooltip", null, 2131752600, TextUtils.ellipsize(ogc.k(user, true), spcVar3.U.getPaint(), gl.M(300.0f), TextUtils.TruncateAt.END)));
        spcVar3.S.setVisibility(8);
        spcVar3.S.addView(spcVar3.T);
        spcVar3.S.addView(spcVar3.U, uxe.k(0.0f, 8.0f, 0.0f, 0.0f, -2, -2));
        spcVar3.S.setPadding(gl.M(18.0f), gl.M(80.0f), gl.M(18.0f), gl.M(18.0f));
        int i5 = 0;
        while (i5 < 4) {
            ne0 ne0Var = new ne0(activity);
            ne0[] ne0VarArr = spcVar3.W;
            ne0VarArr[i5] = ne0Var;
            ne0VarArr[i5].getImageReceiver().S0 = true;
            spcVar3.O.addView(ne0VarArr[i5], uxe.k(i5 == 0 ? 0.0f : 6.0f, 0.0f, 0.0f, 0.0f, 25, 25));
            i5++;
        }
        opc opcVar = new opc(spcVar3, activity);
        spcVar3.Y = opcVar;
        opcVar.setOrientation(1);
        spcVar3.Y.setFocusable(true);
        spcVar3.Y.setFocusableInTouchMode(true);
        spcVar3.E = new br5(activity);
        bc0 bc0Var = new bc0((ysb) null);
        bc0Var.q(user);
        br5 br5Var = spcVar3.E;
        int i6 = spcVar3.a;
        br5Var.b.n(jq5.m(i6, 0, user), null, bc0Var, user);
        spcVar3.E.setRoundRadius(gl.M(135.0f) / 2);
        TextView textView2 = new TextView(activity);
        spcVar3.F = textView2;
        textView2.setTextSize(1, 28.0f);
        spcVar3.F.setText(zw3.m(pw2.m(0, user.first_name, user.last_name), spcVar3.F.getPaint().getFontMetricsInt(), false, null, 0));
        spcVar3.F.setMaxLines(2);
        spcVar3.F.setEllipsize(TextUtils.TruncateAt.END);
        spcVar3.F.setTextColor(-1);
        spcVar3.F.setGravity(1);
        spcVar3.F.setImportantForAccessibility(2);
        spcVar3.Y.addView(spcVar3.F, uxe.t(-2, -2, 1, 8, 0, 8, 6));
        krc krcVar = new krc(activity);
        krcVar.a = new TextView[2];
        int i7 = 0;
        for (int i8 = 2; i7 < i8; i8 = 2) {
            krcVar.a[i7] = new TextView(activity);
            krcVar.a[i7].setTextSize(1, 15.0f);
            krcVar.a[i7].setTextColor(-1);
            krcVar.a[i7].setGravity(1);
            krcVar.addView(krcVar.a[i7]);
            i7++;
        }
        FrameLayout frameLayout2 = new FrameLayout(activity);
        krcVar.c = frameLayout2;
        vs8 vs8Var = new vs8(krcVar, activity, nocVar);
        vs8Var.setTextSize(1, 15.0f);
        vs8Var.setTextColor(-1);
        vs8Var.setGravity(1);
        vs8Var.setPadding(gl.M(12.0f), gl.M(2.0f), gl.M(12.0f), gl.M(2.0f));
        vs8Var.setText(ve6.M0(2131742861, null));
        frameLayout2.addView(vs8Var, uxe.d(-2, -2.0f, 1, 0.0f, 0.0f, 0.0f, 0.0f));
        frameLayout2.setVisibility(8);
        krcVar.addView(frameLayout2, uxe.d(-1, -2.0f, 0, 0.0f, 44.0f, 0.0f, 0.0f));
        TextView textView3 = new TextView(activity);
        krcVar.b = textView3;
        textView3.setTextSize(1, 15.0f);
        textView3.setTextColor(-1);
        textView3.setGravity(1);
        krcVar.addView(textView3, uxe.d(-1, -2.0f, 0, 0.0f, 22.0f, 0.0f, 0.0f));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(ve6.M0(2131742897, null));
        SpannableString spannableString = new SpannableString(".");
        spannableString.setSpan(new woc(new View[]{textView3}), 0, 1, 33);
        spannableStringBuilder.append((CharSequence) spannableString);
        textView3.setText(spannableStringBuilder);
        textView3.setVisibility(8);
        orc orcVar = new orc(activity);
        krcVar.d = orcVar;
        krcVar.addView(orcVar, uxe.c(-2.0f, -1));
        spcVar3.G = krcVar;
        WeakHashMap weakHashMap2 = lmc.a;
        krcVar.setImportantForAccessibility(4);
        spcVar3.Y.addView(spcVar3.G, uxe.t(-2, -2, 1, 0, 0, 0, 6));
        if (sharedState != null && sharedState.getUser() != null && sharedState.isConference() && sharedState.getGroupCall() != null) {
            rpc rpcVar = new rpc(activity);
            spcVar3.H = rpcVar;
            long j = sharedState.getUser().id;
            ArrayList<TLRPC.GroupCallParticipant> groupParticipants = sharedState.getGroupParticipants();
            int i9 = sharedState.getGroupCall().participants_count;
            if (groupParticipants != null) {
                size = groupParticipants.size();
            } else if (i9 <= 0) {
                rpcVar.setVisibility(8);
                spcVar3.Y.addView(spcVar3.H, uxe.k(0.0f, 22.0f, 0.0f, 0.0f, -1, 30));
            } else {
                size = 0;
            }
            int max = Math.max(i9, size);
            int min = Math.min(3, groupParticipants == null ? 0 : groupParticipants.size());
            sc0 sc0Var = rpcVar.b;
            sc0Var.i(min);
            int i10 = 0;
            while (i10 < min) {
                sc0Var.j(i10, i6, fg7.s1(i6).b2(bh3.n(groupParticipants.get(i10).peer)));
                i10++;
                j = j;
            }
            long j2 = j;
            sc0Var.a(false, true);
            if (max == 1 && (groupParticipants == null || groupParticipants.size() == 0 || (groupParticipants.size() == 1 && bh3.n(groupParticipants.get(0).peer) == j2))) {
                rpcVar.setVisibility(8);
            } else {
                rpcVar.c = new spb(ve6.H(',', "Participants", max), 14.0f, gl.o());
                rpcVar.setVisibility(0);
                rpcVar.invalidate();
            }
            spcVar3.Y.addView(spcVar3.H, uxe.k(0.0f, 22.0f, 0.0f, 0.0f, -1, 30));
        }
        spcVar3.Y.setClipChildren(false);
        spcVar3.Y.setClipToPadding(false);
        spcVar3.Y.setPadding(0, 0, 0, gl.M(15.0f));
        spcVar3.V = new a54(activity);
        spcVar3.R = new uo0(activity, nocVar);
        spcVar3.V.setAlpha(0.0f);
        spcVar3.R.setVisibility(8);
        npcVar.addView(spcVar3.E, uxe.d(nr7.h3, 204.0f, 1, 0.0f, 93.0f, 0.0f, 0.0f));
        npcVar.addView(spcVar3.Y, uxe.d(-1, -2.0f, 0, 0.0f, 135.0f, 0.0f, 0.0f));
        npcVar.addView(spcVar3.P, uxe.d(-2, -2.0f, 1, 0.0f, 0.0f, 0.0f, 0.0f));
        npcVar.addView(spcVar3.S, uxe.d(nr7.a5, -2.0f, 49, 0.0f, 118.0f, 0.0f, 0.0f));
        npcVar.addView(spcVar3.O, uxe.d(-2, -2.0f, 1, 0.0f, 0.0f, 0.0f, 0.0f));
        npcVar.addView(spcVar3.V, uxe.d(-1, 52.0f, 5, 0.0f, 0.0f, 0.0f, 0.0f));
        npcVar.addView(spcVar3.R, uxe.d(-1, -2.0f, 3, 0.0f, 380.0f, 0.0f, 0.0f));
        spcVar3.j0 = new ooc(activity);
        spcVar3.e = new ksc(activity, nocVar);
        spcVar3.f = new ksc(activity, nocVar);
        spcVar3.h = new ksc(activity, nocVar);
        spcVar3.n = new ppc(activity, 52.0f);
        spcVar3.e.setTranslationY(gl.M(100.0f));
        spcVar3.e.setScaleX(0.0f);
        spcVar3.e.setScaleY(0.0f);
        spcVar3.e.animate().setStartDelay(150L).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(250L).start();
        spcVar3.f.setTranslationY(gl.M(100.0f));
        spcVar3.f.setScaleX(0.0f);
        spcVar3.f.setScaleY(0.0f);
        spcVar3.f.animate().setStartDelay(166L).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(250L).start();
        spcVar3.h.setTranslationY(gl.M(100.0f));
        spcVar3.h.setScaleX(0.0f);
        spcVar3.h.setScaleY(0.0f);
        spcVar3.h.animate().setStartDelay(182L).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(250L).start();
        spcVar3.n.setTranslationY(gl.M(100.0f));
        spcVar3.n.setScaleX(0.0f);
        spcVar3.n.setScaleY(0.0f);
        spcVar3.n.animate().setStartDelay(198L).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(250L).start();
        spcVar3.j0.addView(spcVar3.e);
        spcVar3.j0.addView(spcVar3.f);
        spcVar3.j0.addView(spcVar3.h);
        spcVar3.j0.addView(spcVar3.n);
        o4 o4Var = new o4(activity);
        spcVar3.f0 = o4Var;
        o4Var.setListener(new qpc(spcVar3));
        spcVar3.f0.setScaleX(1.15f);
        spcVar3.f0.setScaleY(1.15f);
        npcVar.addView(spcVar3.j0, uxe.e(-1, -2, 80));
        float f = gl.P1() ? 100 : 27;
        npcVar.addView(spcVar3.f0, uxe.d(-1, 186.0f, 80, f, 0.0f, f, 0.0f));
        ImageView imageView = new ImageView(activity);
        spcVar3.J = imageView;
        imageView.setBackground(ctb.f0(yn2.o(-1, 76), 1, -1));
        spcVar3.J.setImageResource(R.drawable.msg_addcontact);
        spcVar3.J.setPadding(gl.M(16.0f), gl.M(16.0f), gl.M(16.0f), gl.M(16.0f));
        npcVar.addView(spcVar3.J, uxe.e(56, 56, 53));
        f4f.a(spcVar3.J);
        ImageView imageView2 = new ImageView(activity);
        spcVar3.I = imageView2;
        imageView2.setBackground(ctb.f0(yn2.o(-1, 76), 1, -1));
        spcVar3.I.setImageResource(R.drawable.msg_call_minimize_shadow);
        spcVar3.I.setPadding(gl.M(16.0f), gl.M(16.0f), gl.M(16.0f), gl.M(16.0f));
        spcVar3.I.setContentDescription(ve6.M0(2131753741, null));
        npcVar.addView(spcVar3.I, uxe.e(56, 56, 51));
        f4f.a(spcVar3.I);
        p41 p41Var = new p41((Context) activity, (byte) 5);
        spcVar3.L = p41Var;
        p41Var.setContentDescription(ve6.M0(2131742883, null));
        spcVar3.L.setBackground(ctb.f0(yn2.o(-1, 76), 1, -1));
        spcVar3.L.setPadding(gl.M(12.0f), gl.M(12.0f), gl.M(12.0f), gl.M(12.0f));
        npcVar.addView(spcVar3.L, uxe.d(56, 56.0f, 53, 0.0f, 56.0f, 0.0f, 0.0f));
        spcVar3.L.setAlpha(0.0f);
        spcVar3.L.setOnClickListener(new dpc(spcVar3, (byte) 5));
        byte b2 = 6;
        spcVar3.I.setOnClickListener(new dpc(spcVar3, b2));
        spcVar3.J.setOnClickListener(new gnb(spcVar3, activity, (byte) 15));
        if (spcVar3.u0.b) {
            spcVar3.I.setVisibility(8);
            spcVar3.J.setVisibility(8);
        }
        fqc fqcVar = new fqc(activity);
        fqcVar.a = new HashMap();
        fqcVar.b = new ArrayList();
        fqcVar.c = new ArrayList();
        TextPaint textPaint = new TextPaint();
        fqcVar.r = textPaint;
        fqcVar.setOrientation(1);
        fqcVar.n = nocVar;
        TransitionSet transitionSet = new TransitionSet();
        fqcVar.d = transitionSet;
        byte b3 = 5;
        transitionSet.addTransition(new Fade(2).setDuration(150L)).addTransition(new ChangeBounds().setDuration(200L)).addTransition(new h7(b3).setDuration(200L));
        transitionSet.setOrdering(0);
        textPaint.setTextSize(gl.M(14.0f));
        spcVar3.M0 = fqcVar;
        fqcVar.setGravity(80);
        spcVar3.M0.setOnViewsUpdated(new cpc(spcVar3, b3));
        npcVar.addView(spcVar3.M0, uxe.d(-1, 200.0f, 80, 16.0f, 0.0f, 16.0f, 0.0f));
        dsc dscVar = new dsc(activity, 3, nocVar, true);
        dscVar.q(true);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        dscVar.L = alignment;
        dscVar.d = -1L;
        dscVar.r0 = new cpc(spcVar3, b2);
        dscVar.U = true;
        dscVar.h = gl.M(320.0f);
        dscVar.e = true;
        dscVar.n(10.0f, 6.0f, 10.0f, 6.0f);
        dscVar.r(8.0f);
        spcVar3.N0 = dscVar;
        dscVar.u(ve6.M0(2131743899, null));
        npcVar.addView(spcVar3.N0, uxe.d(-2, -2.0f, 80, 19.0f, 0.0f, 19.0f, 0.0f));
        dsc dscVar2 = new dsc(activity, 1, nocVar, false);
        dscVar2.q(true);
        dscVar2.L = alignment;
        dscVar2.d = 4000L;
        dscVar2.U = true;
        dscVar2.h = gl.M(320.0f);
        dscVar2.e = true;
        dscVar2.n(10.0f, 6.0f, 10.0f, 6.0f);
        dscVar2.r(8.0f);
        spcVar3.O0 = dscVar2;
        dscVar2.u(ve6.M0(2131742946, null));
        npcVar.addView(spcVar3.O0, uxe.d(-2, -2.0f, 1, 0.0f, 0.0f, 0.0f, 0.0f));
        spcVar3.y();
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            if (!spcVar3.U0) {
                TL_phone.PhoneCall phoneCall = sharedInstance.privateCall;
                spcVar3.U0 = phoneCall != null && phoneCall.video;
            }
            spcVar3.f();
        }
        lpcVar2.addView(npcVar);
        if (z) {
            spcVar3.F0 = 0.0f;
            spcVar3.I0 = true;
            VoIPService sharedInstance2 = VoIPService.getSharedInstance();
            if (sharedInstance2 != null && sharedInstance2.getVideoState(false) == 2) {
                spcVar3.d0.setStub(jqc.d().s);
                spcVar3.e0.setStub(jqc.d().r);
            }
            spcVar3.u0.setAlpha(0.0f);
            spcVar3.y();
            spcVar3.E0 = true;
            jqc.T = true;
            if (jqc.V != null) {
                jqc.U.getClass();
                throw null;
            }
            spcVar3.L0.d();
            gl.e3(new cpc(spcVar3, (byte) 11), 32L);
        } else {
            spcVar3.F0 = 1.0f;
            spcVar3.x();
        }
        kqc.c();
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
        float f7 = jqc.d().d.x + jqc.d().F;
        float f8 = jqc.d().d.y + jqc.d().G;
        final float x = this.Z.getX();
        final float y = this.Z.getY();
        final float scaleX = this.Z.getScaleX();
        jqc.U.getClass();
        final float measuredWidth2 = f7 - ((this.d0.getMeasuredWidth() - (this.d0.getMeasuredWidth() * 0.25f)) / 2.0f);
        final float measuredHeight2 = f8 - ((this.d0.getMeasuredHeight() - (this.d0.getMeasuredHeight() * 0.25f)) / 2.0f);
        boolean z4 = this.m0;
        zoc zocVar = this.Z;
        final float f9 = 0.0f;
        if (z4) {
            int measuredWidth3 = zocVar.getMeasuredWidth();
            if (!this.n0 || measuredWidth3 == 0) {
                c = 0;
                f5 = 0.0f;
                measuredWidth = 1.0f;
                f6 = 1.0f;
                z3 = false;
            } else {
                f5 = (this.u0.getMeasuredWidth() / measuredWidth3) * 0.25f * 0.4f;
                c = 0;
                measuredWidth = pp1.v(jqc.d().f, 0.25f, 0.4f, (jqc.d().f * 0.25f) + (f7 - ((this.Z.getMeasuredWidth() - (this.Z.getMeasuredWidth() * f5)) / 2.0f))) - gl.M(4.0f);
                f6 = pp1.v(jqc.d().h, 0.25f, 0.4f, (jqc.d().h * 0.25f) + (f8 - ((this.Z.getMeasuredHeight() - (this.Z.getMeasuredHeight() * f5)) / 2.0f))) - gl.M(4.0f);
                z3 = true;
            }
            float f10 = f5;
            measuredHeight = f6;
            z2 = z3;
            f = f10;
        } else {
            c = 0;
            measuredWidth = f7 - ((zocVar.getMeasuredWidth() - (this.Z.getMeasuredWidth() * 0.25f)) / 2.0f);
            measuredHeight = f8 - ((this.Z.getMeasuredHeight() - (this.Z.getMeasuredHeight() * 0.25f)) / 2.0f);
            f = 0.25f;
            z2 = true;
        }
        final float f11 = measuredWidth;
        final float M = this.m0 ? gl.M(4.0f) : 0.0f;
        final float M2 = (gl.M(4.0f) * 1.0f) / f;
        if (this.m0) {
            jqc.U.getClass();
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
            this.d0.setRoundCorners((gl.M(6.0f) * 1.0f) / 0.25f);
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
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: gpc
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float f13 = 1.0f - floatValue;
                spc spcVar = spc.this;
                spcVar.F0 = f13;
                spcVar.x();
                if (z2) {
                    float f14 = (f * floatValue) + (scaleX * f13);
                    spcVar.Z.setScaleX(f14);
                    spcVar.Z.setScaleY(f14);
                    spcVar.Z.setTranslationX((f11 * floatValue) + (x * f13));
                    spcVar.Z.setTranslationY((measuredHeight * floatValue) + (y * f13));
                    spcVar.Z.setCornerRadius((M2 * floatValue) + (M * f13));
                    spcVar.Z.setAlpha((f9 * floatValue) + (1.0f * f13));
                }
                float f15 = (f12 * floatValue) + (1.0f * f13);
                spcVar.d0.setScaleX(f15);
                spcVar.d0.setScaleY(f15);
                float f16 = 0.0f * f13;
                float f17 = (measuredWidth2 * floatValue) + f16;
                float f18 = (measuredHeight2 * floatValue) + f16;
                spcVar.d0.setTranslationX(f17);
                spcVar.d0.setTranslationY(f18);
                spcVar.d0.setRoundCorners(((gl.M(4.0f) * floatValue) * 1.0f) / f15);
                if (!spcVar.Z.Q) {
                    spcVar.e0.d(false, floatValue);
                }
                spcVar.u0.invalidate();
            }
        });
        return ofFloat;
    }

    public final void b() {
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().unregisterStateListener(this);
        }
        nr7.e().n(this, nr7.R4);
        nr7.f(this.a).n(this, nr7.P4);
        nr7.e().n(this, nr7.l4);
        nr7.e().n(this, nr7.D2);
        nr7.e().n(this, nr7.J5);
        vgc vgcVar = this.N;
        if (vgcVar != null) {
            vgcVar.dismiss();
            this.N = null;
        }
    }

    public final void c(boolean z) {
        ValueAnimator ofFloat;
        if (this.B0 && this.C0 != z && this.x0) {
            this.C0 = z;
            zrc zrcVar = this.x;
            byte b = 1;
            if (zrcVar.L && z != zrcVar.F) {
                zrcVar.F = z;
                float[] fArr = {1.0f, 0.0f};
                if (z) {
                    // fill-array-data instruction
                    fArr[0] = 0.0f;
                    fArr[1] = 1.0f;
                    ofFloat = ValueAnimator.ofFloat(fArr);
                } else {
                    ofFloat = ValueAnimator.ofFloat(fArr);
                }
                zrcVar.c = ofFloat;
                ofFloat.addUpdateListener(new yrc(zrcVar, b));
                zrcVar.c.setInterpolator(q53.f);
                zrcVar.c.setDuration(200L);
                zrcVar.c.start();
            }
            if (z) {
                int i = vja.b1;
                if (i < 2) {
                    vja.b1 = i + 2;
                    SharedPreferences.Editor edit = fg7.e1().edit();
                    edit.putInt("callEncryptionHintDisplayedCount", vja.b1);
                    edit.apply();
                }
                this.O0.f(true);
                gl.r(this.S0);
                this.R0 = false;
                if (this.E.getVisibility() == 0) {
                    this.E.animate().setStartDelay(0L).translationY(gl.M(48.0f)).scaleY(0.1f).scaleX(0.1f).alpha(0.0f).setDuration(200L).setInterpolator(q53.f).start();
                }
                this.P.animate().setListener(null).cancel();
                this.P.setVisibility(0);
                this.P.setAlpha(0.0f);
                this.P.setScaleX(0.3f);
                this.P.setScaleY(0.3f);
                this.P.animate().alpha(1.0f).scaleY(1.0f).scaleX(1.0f).setDuration(340L).setInterpolator(q53.g).start();
                ViewPropertyAnimator translationY = this.O.animate().scaleX(1.72f).scaleY(1.72f).translationY(gl.M(140.0f));
                q53 q53Var = q53.f;
                yo8.t(translationY, q53Var, 400L);
                this.S.animate().setListener(null).cancel();
                this.S.setVisibility(0);
                this.S.setTranslationY(-gl.M(120.0f));
                this.S.setScaleX(0.7f);
                this.S.setScaleY(0.7f);
                this.S.setAlpha(0.0f);
                this.S.animate().alpha(1.0f).translationY(0.0f).scaleX(1.0f).scaleY(1.0f).setDuration(400L).setListener(new hpc(this, (byte) 3)).setInterpolator(q53Var).start();
            } else {
                if (this.E.getVisibility() == 0) {
                    this.E.animate().setStartDelay(50L).translationY(0.0f).scaleX(1.0f).scaleY(1.0f).alpha(1.0f).setDuration(250L).setInterpolator(q53.f).start();
                }
                this.P.animate().setListener(null).cancel();
                ViewPropertyAnimator duration = this.P.animate().alpha(0.0f).scaleY(0.3f).scaleX(0.3f).setDuration(230L);
                q53 q53Var2 = q53.f;
                duration.setInterpolator(q53Var2).setListener(new fh4(this.P)).start();
                this.O.animate().scaleX(1.0f).scaleY(1.0f).translationY(0.0f).setInterpolator(q53Var2).setDuration(280L).start();
                this.S.animate().setListener(null).cancel();
                this.S.animate().alpha(0.0f).scaleY(0.7f).scaleX(0.7f).translationY(-gl.M(120.0f)).setListener(new hpc(this, (byte) 4)).setDuration(250L).setInterpolator(q53Var2).start();
            }
            this.q0 = this.p0;
            y();
        }
    }

    public final void d() {
        this.u0.b();
    }

    @Override // jr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == nr7.P4) {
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
        if (i == nr7.l4) {
            v(true);
            return;
        }
        if (i == nr7.D2) {
            this.u0.b();
            return;
        }
        if (i == nr7.R4) {
            this.E.setAmplitude(((Float) objArr[0]).floatValue() * 15.0f);
            return;
        }
        if (i == nr7.J5) {
            boolean booleanValue = ((Boolean) objArr[0]).booleanValue();
            this.g0 = booleanValue;
            if (booleanValue) {
                this.E.b(true, true);
            }
        }
    }

    public final void e() {
        spc spcVar;
        byte b = 0;
        if (this.g1) {
            this.g1 = false;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
            this.i1 = ofFloat;
            spcVar = this;
            ofFloat.addUpdateListener(new av4(spcVar, this.f1, this.Y0, this.Z0, (byte) 2));
            spcVar.i1.addListener(new hpc(spcVar, b));
            spcVar.i1.setDuration(350L);
            spcVar.i1.setInterpolator(q53.f);
            spcVar.i1.start();
        } else {
            spcVar = this;
        }
        spcVar.h1 = false;
        spcVar.a1 = false;
    }

    public final void f() {
        this.e0.d.b(VideoCapturerDevice.getEglBase().getEglBaseContext(), new ipc(this));
        this.d0.d.c(VideoCapturerDevice.getEglBase().getEglBaseContext(), new jpc(this), EglBase.CONFIG_PLAIN, new tpc());
        this.c0.b(VideoCapturerDevice.getEglBase().getEglBaseContext(), null);
    }

    public final void g() {
        if (this.G0 || this.E0) {
            return;
        }
        mpc mpcVar = this.o0;
        if (mpcVar != null) {
            mpcVar.a(false, false);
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
                spc spcVar = m1;
                jqc.f(spcVar.b, spcVar.a, spcVar.u0.getMeasuredWidth(), measuredHeight, 1);
                WindowInsets windowInsets = m1.r0;
                if (windowInsets != null) {
                    jqc.W = windowInsets.getSystemWindowInsetTop();
                    m1.r0.getSystemWindowInsetBottom();
                }
            }
            if (jqc.d() != null) {
                ViewPropertyAnimator duration = this.L.animate().alpha(0.0f).setDuration(150L);
                q53 q53Var = q53.f;
                duration.setInterpolator(q53Var).start();
                this.I.animate().alpha(0.0f).setDuration(150L).setInterpolator(q53Var).start();
                this.J.animate().alpha(0.0f).setDuration(150L).setInterpolator(q53Var).start();
                this.O.animate().alpha(0.0f).setDuration(150L).setInterpolator(q53Var).start();
                this.Y.animate().alpha(0.0f).setDuration(150L).setInterpolator(q53Var).start();
                this.j0.animate().alpha(0.0f).setDuration(350L).setInterpolator(q53Var).start();
                this.h0.animate().alpha(0.0f).setDuration(350L).setInterpolator(q53Var).start();
                this.i0.animate().alpha(0.0f).setDuration(350L).setInterpolator(q53Var).start();
                this.a0.animate().alpha(0.0f).setDuration(350L).setInterpolator(q53Var).start();
                this.M0.animate().alpha(0.0f).setDuration(350L).setInterpolator(q53Var).start();
                jqc.T = true;
                this.E0 = true;
                ValueAnimator a = a(false);
                this.L0.d();
                a.addListener(new hpc(this, b));
                a.setDuration(350L);
                a.setInterpolator(q53Var);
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
        this.n.c(R.drawable.calls_decline, -1, -1041108, 1.0f, true, ve6.M0(2131743055, null), false, false);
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
        final int M = gl.M(24.0f);
        final int M2 = gl.M(62.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: epc
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator3) {
                float floatValue = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                spc spcVar = spc.this;
                spcVar.f0.setTranslationY(M2 * floatValue);
                int i = (int) (marginEnd - ((r0 + M) * floatValue));
                ViewGroup.MarginLayoutParams marginLayoutParams2 = marginLayoutParams;
                marginLayoutParams2.leftMargin = i;
                marginLayoutParams2.rightMargin = i;
                spcVar.f0.requestLayout();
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
        animatorSet.addListener(new ji8((Object) this, (Object) runnable, (byte) 22));
        animatorSet.start();
        gl.e3(new cpc(this, (byte) 7), 133L);
    }

    public final void j(ksc kscVar, VoIPService voIPService) {
        if (!this.n0) {
            kscVar.d(2, false, false);
            kscVar.setOnBtnClickedListener(null);
            kscVar.setEnabled(false);
        } else {
            kscVar.setEnabled(true);
            if (voIPService.isFrontFaceCamera()) {
                kscVar.d(2, !voIPService.isSwitchingCamera(), false);
            } else {
                kscVar.d(2, voIPService.isSwitchingCamera(), false);
            }
            kscVar.setOnBtnClickedListener(new x88((Object) this, (Object) voIPService, (Object) kscVar, (byte) 19));
        }
    }

    public final void k(ksc kscVar, VoIPService voIPService, boolean z) {
        kscVar.d(1, voIPService.isMicMute(), false);
        zoc zocVar = this.Z;
        boolean isMicMute = voIPService.isMicMute();
        ValueAnimator valueAnimator = zocVar.g0;
        if (z) {
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(zocVar.L, isMicMute ? 1.0f : 0.0f);
            zocVar.g0 = ofFloat;
            ofFloat.addUpdateListener(zocVar.h0);
            zocVar.g0.setDuration(150L);
            zocVar.g0.start();
        } else {
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            zocVar.L = isMicMute ? 1.0f : 0.0f;
            zocVar.invalidate();
        }
        kscVar.setOnBtnClickedListener(new bpc(this, (byte) 4));
    }

    public final void l(final ksc kscVar, final VoIPService voIPService) {
        VoipAudioManager voipAudioManager = VoipAudioManager.get();
        final int i = 0;
        if (voIPService.isBluetoothOn()) {
            kscVar.d(4, false, false);
            i = 2;
        } else if (voipAudioManager.isSpeakerphoneOn()) {
            kscVar.d(5, true, false);
        } else {
            kscVar.d(5, false, false);
            i = 1;
        }
        kscVar.setEnabled(true);
        kscVar.setOnBtnClickedListener(new isc() { // from class: fpc
            @Override // isc
            public final void c(jsc jscVar) {
                if (VoIPService.getSharedInstance() != null) {
                    spc spcVar = spc.this;
                    gl.r(spcVar.S0);
                    spcVar.R0 = false;
                    VoIPService.getSharedInstance().toggleSpeakerphoneOrShowRouteSheet(spcVar.b, false, Integer.valueOf(i));
                    spcVar.l(kscVar, voIPService);
                }
            }
        });
    }

    public final void m(ksc kscVar, VoIPService voIPService, boolean z) {
        if (!((this.n0 || this.m0) ? true : voIPService.isVideoAvailable())) {
            kscVar.d(3, true, false);
            kscVar.setOnClickListener(null);
            kscVar.setEnabled(false);
            return;
        }
        if (!this.n0) {
            kscVar.d(3, true, z);
        } else if (voIPService.isScreencast()) {
            kscVar.d(3, false, z);
        } else {
            kscVar.d(3, false, z);
        }
        kscVar.setOnBtnClickedListener(new bpc(this, (byte) 5));
        kscVar.setEnabled(true);
    }

    public final void o(boolean z, boolean z2) {
        boolean z3 = (this.n0 || this.m0) ? false : true;
        br5 br5Var = this.E;
        byte b = 8;
        if (!z) {
            br5Var.animate().setListener(null).cancel();
            this.E.setTranslationY(0.0f);
            this.E.setAlpha(1.0f);
            this.E.setScaleX(1.0f);
            this.E.setScaleY(1.0f);
            this.E.setVisibility(z3 ? 0 : 8);
        } else if (z3) {
            if (br5Var.getTag() == null) {
                this.E.animate().setListener(null).cancel();
                this.E.setVisibility(0);
                if (!this.C0) {
                    br5 br5Var2 = this.E;
                    if (z2) {
                        br5Var2.setAlpha(0.0f);
                        this.E.animate().alpha(1.0f).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(150L).setInterpolator(q53.f).start();
                    } else {
                        br5Var2.setAlpha(0.0f);
                        this.E.setTranslationY(-gl.M(135.0f));
                        this.E.animate().alpha(1.0f).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(150L).setInterpolator(q53.f).start();
                    }
                } else if (z2) {
                    this.E.setAlpha(0.0f);
                    this.E.setTranslationY(gl.M(48.0f));
                    this.E.setScaleX(0.1f);
                    this.E.setScaleY(0.1f);
                }
            }
        } else if (br5Var.getTag() != null) {
            this.E.animate().setListener(null).cancel();
            this.E.setTranslationY(0.0f);
            this.E.animate().alpha(0.0f).setDuration(150L).scaleX(0.1f).scaleY(0.1f).setInterpolator(q53.f).setListener(new hpc(this, b)).start();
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
        kqc.c();
        y();
    }

    @Override // org.telegram.messenger.voip.VoIPService.StateListener
    public final void onSignalBarsCountChanged(int i) {
        csc cscVar;
        if (i > 0) {
            this.j1 = true;
        }
        if (this.G == null || (cscVar = this.w) == null) {
            return;
        }
        int i2 = cscVar.W;
        if ((i2 == 2 || i2 == 3) && this.j1) {
            gl.e3(new zh7((Object) this, i, (byte) 26), 400L);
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
        b73 b73Var = new b73(0, null, this.b);
        boolean[] zArr = new boolean[3];
        b73Var.S = ve6.M0(2131743052, null);
        b73Var.U = charSequence;
        b73Var.m0 = ve6.M0(2131747550, null);
        b73Var.n0 = null;
        b73Var.show();
        for (int i = 0; i < 3; i++) {
            if (zArr[i] && (textView = (TextView) b73Var.c(-(i + 1))) != null) {
                aub.X(textView, ctb.q7, b73Var.j1);
            }
        }
        b73Var.setCanceledOnTouchOutside(true);
        b73Var.setOnDismissListener(new se8(this, (byte) 15));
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
        zoc zocVar = this.Z;
        if (i != 0) {
            boolean z2 = (zocVar.getTag() == null || ((Integer) this.Z.getTag()).intValue() == 0) ? false : z;
            zoc zocVar2 = this.Z;
            if (!z) {
                zocVar2.setVisibility(0);
            } else if (zocVar2.getTag() != null && ((Integer) this.Z.getTag()).intValue() == 0) {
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
                animatorSet3.playTogether(ObjectAnimator.ofFloat(this.Z, (Property<zoc, Float>) View.ALPHA, 0.0f, 1.0f), ObjectAnimator.ofFloat(this.Z, (Property<zoc, Float>) View.SCALE_X, 0.7f, 1.0f), ObjectAnimator.ofFloat(this.Z, (Property<zoc, Float>) View.SCALE_Y, 0.7f, 1.0f));
                this.A0 = animatorSet3;
                animatorSet3.setDuration(150L).start();
            }
            if (this.Z.getTag() == null || ((Integer) this.Z.getTag()).intValue() != 2) {
                zoc zocVar3 = this.Z;
                if (zocVar3.E < 0.0f) {
                    zocVar3.d(1.0f, 1.0f);
                    this.b0 = true;
                }
            }
            this.Z.c(i == 2, z2);
            this.b0 = i != 2;
        } else if (!z) {
            zocVar.setVisibility(8);
        } else if (zocVar.getTag() != null && ((Integer) this.Z.getTag()).intValue() != 0) {
            AnimatorSet animatorSet4 = this.A0;
            if (animatorSet4 != null) {
                animatorSet4.removeAllListeners();
                this.A0.cancel();
            }
            AnimatorSet animatorSet5 = new AnimatorSet();
            zoc zocVar4 = this.Z;
            animatorSet5.playTogether(ObjectAnimator.ofFloat(zocVar4, (Property<zoc, Float>) View.ALPHA, zocVar4.getAlpha(), 0.0f));
            if (this.Z.getTag() != null && ((Integer) this.Z.getTag()).intValue() == 2) {
                zoc zocVar5 = this.Z;
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(zocVar5, (Property<zoc, Float>) View.SCALE_X, zocVar5.getScaleX(), 0.7f);
                zoc zocVar6 = this.Z;
                animatorSet5.playTogether(ofFloat, ObjectAnimator.ofFloat(zocVar6, (Property<zoc, Float>) View.SCALE_Y, zocVar6.getScaleX(), 0.7f));
            }
            this.A0 = animatorSet5;
            animatorSet5.addListener(new hpc(this, (byte) 7));
            this.A0.setDuration(250L).setInterpolator(q53.f);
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
        y1c y1cVar = this.Q0;
        if (z) {
            if (!z2) {
                this.N0.f(true);
                this.O0.f(true);
                ViewPropertyAnimator translationY = this.F.animate().alpha(1.0f).setDuration(150L).translationY(0.0f);
                q53 q53Var = q53.f;
                translationY.setInterpolator(q53Var).start();
                this.G.animate().alpha(1.0f).setDuration(150L).translationY(0.0f).setInterpolator(q53Var).start();
                this.L.animate().alpha(1.0f).translationY(0.0f).setDuration(150L).setInterpolator(q53Var).start();
                this.I.animate().alpha(1.0f).translationY(0.0f).setDuration(150L).setInterpolator(q53Var).start();
                this.J.animate().alpha(1.0f).translationY(0.0f).setDuration(150L).setInterpolator(q53Var).start();
                this.O.animate().alpha(1.0f).translationY(0.0f).setDuration(150L).setInterpolator(q53Var).start();
                this.j0.animate().alpha(1.0f).translationY(0.0f).setDuration(150L).setInterpolator(q53Var).start();
                this.h0.animate().alpha(1.0f).setDuration(150L).setInterpolator(q53Var).start();
                this.i0.animate().alpha(1.0f).setDuration(150L).setInterpolator(q53Var).start();
                ValueAnimator ofFloat = ValueAnimator.ofFloat(this.y0, 1.0f);
                this.P0 = ofFloat;
                ofFloat.addUpdateListener(y1cVar);
                this.P0.setDuration(150L).setInterpolator(q53Var);
                this.P0.start();
                this.j0.setEnabled(true);
            }
        } else if (z2) {
            ViewPropertyAnimator duration = this.L.animate().alpha(0.0f).translationY(-gl.M(10.0f)).setDuration(150L);
            q53 q53Var2 = q53.f;
            duration.setInterpolator(q53Var2).start();
            this.I.animate().alpha(0.0f).translationY(-gl.M(10.0f)).setDuration(150L).setInterpolator(q53Var2).start();
            this.J.animate().alpha(0.0f).translationY(-gl.M(10.0f)).setDuration(150L).setInterpolator(q53Var2).start();
            this.O.animate().alpha(0.0f).translationY(-gl.M(10.0f)).setDuration(150L).setInterpolator(q53Var2).start();
            this.F.animate().alpha(0.0f).setDuration(150L).translationY(-gl.M(10.0f)).setInterpolator(q53Var2).start();
            this.G.animate().alpha(0.0f).setDuration(150L).translationY(-gl.M(10.0f)).setInterpolator(q53Var2).start();
            this.j0.animate().alpha(0.0f).translationY(gl.M(10.0f)).setDuration(150L).setInterpolator(q53Var2).start();
            this.h0.animate().alpha(0.0f).setDuration(150L).setInterpolator(q53Var2).start();
            this.i0.animate().alpha(0.0f).setDuration(150L).setInterpolator(q53Var2).start();
            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(this.y0, 0.0f);
            this.P0 = ofFloat2;
            ofFloat2.addUpdateListener(y1cVar);
            this.P0.setDuration(150L).setInterpolator(q53Var2);
            this.P0.start();
            gl.r(this.S0);
            this.R0 = false;
            this.j0.setEnabled(false);
            this.O0.f(true);
            i = nr7.f2;
            this.x0 = z;
            lpc lpcVar = this.u0;
            if (z) {
                lpcVar.setSystemUiVisibility(lpcVar.getSystemUiVisibility() | 4);
            } else {
                lpcVar.setSystemUiVisibility(lpcVar.getSystemUiVisibility() & (-5));
            }
            this.M0.animate().translationY((-gl.M(16.0f)) - (this.x0 ? gl.M(80.0f) : 0)).setDuration(150L).setStartDelay(i).setInterpolator(q53.f).start();
        }
        i = 0;
        this.x0 = z;
        lpc lpcVar2 = this.u0;
        if (z) {
        }
        this.M0.animate().translationY((-gl.M(16.0f)) - (this.x0 ? gl.M(80.0f) : 0)).setDuration(150L).setStartDelay(i).setInterpolator(q53.f).start();
    }

    public final void s() {
        if (VoIPService.getSharedInstance() != null) {
            cpc cpcVar = this.S0;
            gl.r(cpcVar);
            this.R0 = false;
            if (this.z0 && this.x0) {
                gl.e3(cpcVar, 3000L);
                this.R0 = true;
            }
        }
    }

    public final void t() {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            if (this.w0.isTouchExplorationEnabled()) {
                this.s.announceForAccessibility(!this.n0 ? ve6.M0(2131754727, null) : ve6.M0(2131754728, null));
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
                mpc mpcVar = new mpc(this, this.s.getContext(), r0[0], r0[1]);
                this.o0 = mpcVar;
                WindowInsets windowInsets = this.r0;
                if (windowInsets != null) {
                    mpcVar.setBottomPadding(windowInsets.getSystemWindowInsetBottom());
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
                q53 q53Var = q53.f;
                transitionSet.addTransition(duration.setInterpolator(q53Var)).addTransition(new ChangeBounds().setDuration(250L).setInterpolator(q53Var));
                transitionSet.excludeChildren(qrc.class, true);
                transitionSet.excludeChildren(ksc.class, true);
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
                this.n.c(R.drawable.calls_decline, -1, -1041108, 1.0f, true, ve6.M0(2131743055, null), false, z);
                this.n.setOnClickListener(new dpc(this, null == true ? 1 : 0));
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
    /* JADX WARN: Type inference failed for: r0v17, types: [ne0] */
    /* JADX WARN: Type inference failed for: r0v18, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r0v19 */
    /* JADX WARN: Type inference failed for: r0v20, types: [vl] */
    /* JADX WARN: Type inference failed for: r0v35 */
    /* JADX WARN: Type inference failed for: r2v19, types: [ne0] */
    /* JADX WARN: Type inference failed for: r2v20, types: [ne0] */
    /* JADX WARN: Type inference failed for: r2v3, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r2v5, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r2v6, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r2v7, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r2v8, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r2v9, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r3v12, types: [int] */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v25 */
    /* JADX WARN: Type inference failed for: r6v0, types: [ne0[]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void v(boolean z) {
        VoIPService sharedInstance;
        byte[] bArr;
        ?? r6;
        Drawable[] drawableArr;
        boolean z2;
        ml mlVar;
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
            ae4.g(e, false);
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
                zw3.k(emojifyForCall[i2]);
                vw3 g = zw3.g(emojifyForCall[i2]);
                if (g != null) {
                    g.setBounds(z3 ? 1 : 0, z3 ? 1 : 0, gl.M(40.0f), gl.M(40.0f));
                    g.b();
                    int[] iArr = new int[1];
                    TextPaint textPaint = new TextPaint(1);
                    textPaint.setTextSize(gl.M(28.0f));
                    CharSequence m = zw3.m(emojifyForCall[i2], textPaint.getFontMetricsInt(), z3, iArr, z3 ? 1 : 0);
                    boolean z4 = m instanceof Spannable;
                    int i3 = this.a;
                    if (z4) {
                        Spannable spannable = (Spannable) m;
                        ww3[] ww3VarArr = (ww3[]) spannable.getSpans(z3 ? 1 : 0, spannable.length(), ww3.class);
                        gm[] gmVarArr = (gm[]) spannable.getSpans(z3 ? 1 : 0, spannable.length(), gm.class);
                        if (ww3VarArr != null) {
                            if ((iArr[z3 ? 1 : 0] - ww3VarArr.length) - (gmVarArr == null ? z3 ? 1 : 0 : gmVarArr.length) <= 0) {
                                int length = ww3VarArr.length;
                                int i4 = z3 ? 1 : 0;
                                ?? r3 = z3;
                                while (i4 < length) {
                                    ww3 ww3Var = ww3VarArr[i4];
                                    TLRPC.TL_inputStickerSetShortName tL_inputStickerSetShortName = new TLRPC.TL_inputStickerSetShortName();
                                    tL_inputStickerSetShortName.short_name = "StaticEmoji";
                                    TLRPC.TL_messages_stickerSet m0 = ov6.d0(i3).m0(tL_inputStickerSetShortName, Integer.valueOf((int) r3), false, true, new km9(this, (byte) 24));
                                    if (m0 != null) {
                                        String replace = ww3Var.d.replace("️", "");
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
                                            if (TextUtils.equals(a87.V(document, null, null).replace("️", ""), replace)) {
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
                            if ((drawable instanceof vl) && ((vl) drawable).h() == document.id) {
                                r0 = (vl) drawableArr[i2];
                            } else {
                                vl vlVar = new vl(21, i3, document);
                                drawableArr[i2] = vlVar;
                                r0 = vlVar;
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
                if (drawable2 instanceof vw3) {
                    z2 = ((vw3) drawable2).a();
                } else {
                    if ((drawable2 instanceof vl) && (mlVar = ((vl) drawable2).k) != null) {
                        Drawable drawable3 = mlVar.b0;
                        if (!(drawable3 instanceof vw3) || ((vw3) drawable3).a()) {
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
                            yo8.t(r6[i8].animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f), q53.k, 250L);
                        }
                    }
                }
                this.O0.postDelayed(new cpc(this, (byte) 9), 1000L);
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
        p41 p41Var = this.L;
        if (i2 != i) {
            gl.M3(p41Var, i);
        } else {
            p41Var.setImageResource(i);
        }
        this.K = i;
    }

    public final void x() {
        this.k0.setColor(yn2.o(-16777216, (int) (this.y0 * 102.0f * this.F0)));
        this.l0.setColor(yn2.o(-16777216, (int) (127.5f * this.F0)));
        npc npcVar = this.s;
        if (npcVar != null) {
            npcVar.invalidate();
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
        zoc zocVar;
        zoc zocVar2;
        boolean z7;
        boolean z8;
        boolean z9;
        nrc nrcVar;
        VideoSink videoSink;
        boolean isMicMute;
        int i3;
        int remoteAudioState;
        int i4;
        int remoteVideoState;
        boolean z10;
        TL_phone.PhoneCall phoneCall;
        VoIPService.SharedUIParams sharedUIParams;
        q53 q53Var;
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
        byte b2 = 3;
        TLRPC.User user = this.d;
        int i6 = 2;
        if (i5 == 1 || i5 == 2) {
            this.G.b(ve6.M0(2131743063, null), true, z14);
        } else {
            if (i5 != 3) {
                if (i5 == 4) {
                    this.G.b(ve6.M0(2131743052, null), false, z14);
                    VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                    String lastError = sharedInstance2 != null ? sharedInstance2.getLastError() : Instance.ERROR_UNKNOWN;
                    if (TextUtils.equals(lastError, Instance.ERROR_UNKNOWN)) {
                        gl.e3(new cpc(this, (byte) 2), 1000L);
                    } else if (TextUtils.equals(lastError, Instance.ERROR_INCOMPATIBLE)) {
                        p(gl.T2(ve6.a0("VoipPeerIncompatible", null, 2131742907, pw2.m(0, user.first_name, user.last_name))));
                    } else if (TextUtils.equals(lastError, Instance.ERROR_PEER_OUTDATED)) {
                        if (this.U0) {
                            String a0 = ve6.a0("VoipPeerVideoOutdated", null, 2131742905, ogc.k(user, true));
                            boolean[] zArr = new boolean[1];
                            b73 b73Var = new b73(0, null, this.b);
                            boolean[] zArr2 = new boolean[3];
                            b73Var.S = ve6.M0(2131743052, null);
                            b73Var.U = gl.T2(a0);
                            String M0 = ve6.M0(2131752562, null);
                            bpc bpcVar = new bpc(this, (byte) 1);
                            b73Var.o0 = M0;
                            b73Var.p0 = bpcVar;
                            String M02 = ve6.M0(2131742904, null);
                            t1a t1aVar = new t1a(this, zArr, (byte) 22);
                            b73Var.m0 = M02;
                            b73Var.n0 = t1aVar;
                            b73Var.show();
                            for (int i7 = 0; i7 < 3; i7++) {
                                if (zArr2[i7] && (textView = (TextView) b73Var.c(-(i7 + 1))) != null) {
                                    aub.X(textView, ctb.q7, b73Var.j1);
                                }
                            }
                            b73Var.setCanceledOnTouchOutside(true);
                            b73Var.setOnDismissListener(new ff(this, zArr, (byte) 17));
                        } else {
                            p(gl.T2(ve6.a0("VoipPeerOutdated", null, 2131742906, ogc.k(user, true))));
                        }
                    } else if (TextUtils.equals(lastError, Instance.ERROR_PRIVACY)) {
                        p(gl.T2(ve6.a0(null, null, 2131752579, pw2.m(0, user.first_name, user.last_name))));
                        ij.i0(this.b, this.a, user.id);
                    } else if (TextUtils.equals(lastError, Instance.ERROR_AUDIO_IO)) {
                        p("Error initializing audio hardware");
                    } else if (TextUtils.equals(lastError, Instance.ERROR_LOCALIZED)) {
                        this.u0.b();
                    } else if (TextUtils.equals(lastError, Instance.ERROR_CONNECTION_SERVICE)) {
                        p(ve6.M0(2131743054, null));
                    } else {
                        gl.e3(new cpc(this, (byte) 1), 1000L);
                    }
                } else if (i5 != 5) {
                    switch (i5) {
                        case 11:
                            boolean z15 = sharedInstance != null && sharedInstance.hasRate();
                            this.e0.c();
                            if (!z15 || this.G0) {
                                gl.e3(new cpc(this, (byte) 0), 200L);
                                break;
                            } else {
                                if (this.x0) {
                                    int[] iArr = new int[2];
                                    int i8 = gl.q.x;
                                    this.n.getLocationOnScreen(iArr);
                                    int measuredWidth = ((i8 - iArr[0]) - ((this.n.getMeasuredWidth() - gl.M(52.0f)) / 2)) - gl.M(52.0f);
                                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.V.getLayoutParams();
                                    marginLayoutParams.rightMargin = measuredWidth;
                                    marginLayoutParams.leftMargin = measuredWidth;
                                    this.V.setTranslationY(iArr[1]);
                                    this.V.setAlpha(1.0f);
                                    this.V.setLayoutParams(marginLayoutParams);
                                    this.j0.animate().alpha(0.0f).setDuration(80L).start();
                                    gl.e3(new roc(this, sharedInstance, b2), 2L);
                                    b = 0;
                                } else {
                                    this.j0.setVisibility(8);
                                    FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.V.getLayoutParams();
                                    layoutParams.rightMargin = gl.M(18.0f);
                                    layoutParams.leftMargin = gl.M(18.0f);
                                    int M2 = gl.M(36.0f);
                                    layoutParams.bottomMargin = M2;
                                    WindowInsets windowInsets = this.r0;
                                    if (windowInsets != null) {
                                        layoutParams.bottomMargin = windowInsets.getSystemWindowInsetBottom() + M2;
                                    }
                                    layoutParams.gravity = 80;
                                    this.V.setLayoutParams(layoutParams);
                                    this.V.animate().alpha(1.0f).setDuration(250L).start();
                                    b = 0;
                                    this.V.a(new apc(this, sharedInstance, b), false);
                                }
                                this.R.setVisibility(b);
                                uo0 uo0Var = this.R;
                                bpc bpcVar2 = new bpc(this, b);
                                g79[] g79VarArr = (g79[]) uo0Var.d;
                                uo0Var.e = bpcVar2;
                                rt rtVar = (rt) uo0Var.c;
                                rtVar.setVisibility(b);
                                ((FrameLayout) uo0Var.b).setVisibility(b);
                                AnimatorSet animatorSet = new AnimatorSet();
                                Property property = View.ALPHA;
                                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(rtVar, (Property<rt, Float>) property, 0.0f, 1.0f);
                                Property property2 = View.SCALE_X;
                                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(rtVar, (Property<rt, Float>) property2, 0.7f, 1.0f);
                                Property property3 = View.SCALE_Y;
                                ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(rtVar, (Property<rt, Float>) property3, 0.7f, 1.0f);
                                Property property4 = View.TRANSLATION_Y;
                                float f4 = 0.0f;
                                animatorSet.playTogether(ofFloat, ofFloat2, ofFloat3, ObjectAnimator.ofFloat(rtVar, (Property<rt, Float>) property4, gl.M(24.0f), 0.0f));
                                animatorSet.setInterpolator(q53.f);
                                animatorSet.setDuration(250L);
                                int i9 = 0;
                                while (i9 < g79VarArr.length) {
                                    AnimatorSet animatorSet2 = new AnimatorSet();
                                    g79VarArr[i9].setAlpha(f4);
                                    float[] fArr = new float[i6];
                                    // fill-array-data instruction
                                    fArr[0] = 0.0f;
                                    fArr[1] = 1.0f;
                                    ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(g79VarArr[i9], (Property<g79, Float>) property, fArr);
                                    float[] fArr2 = new float[i6];
                                    // fill-array-data instruction
                                    fArr2[0] = 0.3f;
                                    fArr2[1] = 1.0f;
                                    ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(g79VarArr[i9], (Property<g79, Float>) property2, fArr2);
                                    AnimatorSet animatorSet3 = animatorSet;
                                    float[] fArr3 = new float[i6];
                                    // fill-array-data instruction
                                    fArr3[0] = 0.3f;
                                    fArr3[1] = 1.0f;
                                    ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat(g79VarArr[i9], (Property<g79, Float>) property3, fArr3);
                                    g79 g79Var = g79VarArr[i9];
                                    Property property5 = property3;
                                    float[] fArr4 = new float[i6];
                                    fArr4[0] = gl.M(30.0f);
                                    fArr4[1] = 0.0f;
                                    ObjectAnimator ofFloat7 = ObjectAnimator.ofFloat(g79Var, (Property<g79, Float>) property4, fArr4);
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
                                    q53 q53Var2 = q53.f;
                                    duration.setInterpolator(q53Var2).setListener(new fh4(this.P)).start();
                                    this.O.animate().scaleX(1.0f).scaleY(1.0f).translationY(0.0f).setInterpolator(q53Var2).setDuration(250L).start();
                                    this.S.animate().alpha(0.0f).scaleY(0.7f).scaleX(0.7f).translationY(-gl.M(120.0f)).setListener(new fh4(this.P)).setDuration(250L).setInterpolator(q53Var2).start();
                                }
                                for (ne0 ne0Var : this.W) {
                                    ne0Var.animate().alpha(0.0f).scaleX(0.0f).scaleY(0.0f).setInterpolator(q53.f).setDuration(250L).start();
                                }
                                this.F.animate().alpha(0.0f).setDuration(70L).setListener(new hpc(this, (byte) 5)).start();
                                ViewPropertyAnimator alpha = this.L.animate().alpha(0.0f);
                                q53 q53Var3 = q53.f;
                                yo8.t(alpha, q53Var3, 250L);
                                this.L.setVisibility(8);
                                this.G.d(false, true);
                                this.G.c(false);
                                orc orcVar = this.G.d;
                                orcVar.n = true;
                                orcVar.invalidate();
                                br5 br5Var = this.E;
                                br5Var.setShowWaves(false);
                                AnimatorSet animatorSet4 = br5Var.c;
                                if (animatorSet4 != null) {
                                    animatorSet4.cancel();
                                }
                                AnimatorSet animatorSet5 = new AnimatorSet();
                                br5Var.c = animatorSet5;
                                Property property6 = View.ALPHA;
                                float[] fArr5 = new float[i11];
                                fArr5[0] = br5Var.getAlpha();
                                fArr5[1] = 1.0f;
                                ObjectAnimator ofFloat8 = ObjectAnimator.ofFloat(br5Var, (Property<br5, Float>) property6, fArr5);
                                Property property7 = View.TRANSLATION_Y;
                                float[] fArr6 = new float[i11];
                                fArr6[0] = br5Var.getTranslationY();
                                fArr6[1] = -gl.M(24.0f);
                                ObjectAnimator ofFloat9 = ObjectAnimator.ofFloat(br5Var, (Property<br5, Float>) property7, fArr6);
                                Property property8 = View.SCALE_X;
                                float[] fArr7 = new float[3];
                                fArr7[0] = br5Var.getScaleX();
                                fArr7[1] = 0.9f;
                                fArr7[i11] = 1.0f;
                                ObjectAnimator ofFloat10 = ObjectAnimator.ofFloat(br5Var, (Property<br5, Float>) property8, fArr7);
                                Property property9 = View.SCALE_Y;
                                float[] fArr8 = new float[3];
                                fArr8[0] = br5Var.getScaleY();
                                fArr8[1] = 0.9f;
                                fArr8[i11] = 1.0f;
                                ObjectAnimator ofFloat11 = ObjectAnimator.ofFloat(br5Var, (Property<br5, Float>) property9, fArr8);
                                Animator[] animatorArr2 = new Animator[4];
                                animatorArr2[0] = ofFloat8;
                                animatorArr2[1] = ofFloat9;
                                animatorArr2[i11] = ofFloat10;
                                animatorArr2[3] = ofFloat11;
                                animatorSet5.playTogether(animatorArr2);
                                br5Var.c.setInterpolator(q53Var3);
                                br5Var.c.setDuration(300L);
                                br5Var.c.setStartDelay(250L);
                                br5Var.c.start();
                                u(true);
                                this.n.setVisibility(4);
                                this.a0.setAlpha(0.0f);
                                this.a0.setVisibility(8);
                                this.Z.setAlpha(0.0f);
                                this.Z.setVisibility(8);
                                mpc mpcVar = this.o0;
                                if (mpcVar != null) {
                                    mpcVar.a(false, false);
                                }
                                this.M0.animate().alpha(0.0f).setDuration(250L).start();
                                break;
                            }
                            break;
                        case 12:
                            if (this.q0 != 12) {
                                this.G.b(ve6.M0(2131743053, null), true, z14);
                                break;
                            }
                            break;
                        case 13:
                            this.G.b(ve6.M0(2131742862, null), true, z14);
                            break;
                        case 14:
                            this.G.b(ve6.M0(2131742890, null), true, z14);
                            break;
                        case 15:
                            this.f0.setRetryMod(false);
                            if (sharedState != null) {
                                if (sharedState.isConference()) {
                                    this.G.b(ve6.M0(2131742942, null), false, z14);
                                    this.f0.setTranslationY(0.0f);
                                } else if (sharedState.isCallingVideo()) {
                                    this.G.b(ve6.M0(2131742941, null), false, z14);
                                    this.f0.setTranslationY(-gl.M(60.0f));
                                }
                                z = false;
                                z2 = false;
                                break;
                            }
                            this.G.b(ve6.M0(2131742944, null), false, z14);
                            this.f0.setTranslationY(0.0f);
                            z = false;
                            z2 = false;
                        case 16:
                            if (this.q0 != 16) {
                                this.G.b(ve6.M0(2131742889, null), true, z14);
                                break;
                            }
                            break;
                        case 17:
                            this.G.b(ve6.M0(2131743136, null), false, z14);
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
                        nrc nrcVar2 = this.d0;
                        if (z14) {
                            nrcVar2.animate().alpha(f3).setDuration(250L).start();
                        } else {
                            nrcVar2.animate().cancel();
                            this.d0.setAlpha(f3);
                        }
                        if (!this.d0.d.c.P && !this.I0) {
                            i = 0;
                            this.m0 = false;
                            if (!this.n0 || this.m0) {
                                this.w.setVisibility(4);
                            } else {
                                this.w.setVisibility(i);
                                nrc nrcVar3 = this.d0;
                                if (z14) {
                                    nrcVar3.animate().alpha(0.0f).setDuration(250L).start();
                                } else {
                                    nrcVar3.animate().cancel();
                                    this.d0.setAlpha(0.0f);
                                }
                            }
                            z3 = this.n0;
                            if (z3 || !this.m0) {
                                this.H0 = false;
                            }
                            z4 = (z3 || !this.H0 || gl.G1(this.b)) ? false : true;
                            o(z14, z16);
                            M = this.E.getTag() != null ? 0 : gl.M(135.0f) + gl.M(12.0f);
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
                                    this.f0.animate().setListener(new hpc(this, (byte) 9)).alpha(0.0f);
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
                                gl.e3(this.S0, 3000L);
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
                                this.M0.setTranslationY((-gl.M(16.0f)) - (this.x0 ? gl.M(80.0f) : 0));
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
                                this.M0.animate().translationY((-gl.M(16.0f)) - (this.x0 ? gl.M(80.0f) : 0)).setDuration(150L).setInterpolator(q53.f).start();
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
                                M += gl.M(24.0f);
                                layout = this.U.getLayout();
                                if (layout != null && (lineCount = layout.getLineCount()) > 2) {
                                    M = pp1.h(lineCount, 2, gl.M(20.0f), M);
                                }
                            }
                            if (this.p0 == 11 && !this.n0 && !this.m0) {
                                M -= gl.M(24.0f);
                            }
                            if (!this.n0 || this.m0) {
                                M -= gl.M(60.0f);
                            }
                            if (z14) {
                                z6 = z16;
                                this.Y.setTranslationY(M);
                            } else {
                                if (this.C0 && (this.n0 || this.m0)) {
                                    ViewPropertyAnimator duration2 = this.Y.animate().setStartDelay(0L).alpha(0.0f).setDuration(150L);
                                    q53 q53Var4 = q53.f;
                                    duration2.setInterpolator(q53Var4).start();
                                    q53Var = q53Var4;
                                    z6 = z16;
                                } else {
                                    z6 = z16;
                                    ViewPropertyAnimator duration3 = this.Y.animate().setStartDelay(250L).alpha(1.0f).setDuration(150L);
                                    q53Var = q53.f;
                                    duration3.setInterpolator(q53Var).start();
                                }
                                if (M != this.v0) {
                                    this.Y.animate().setStartDelay(this.p0 == 11 ? 250L : 0L).translationY(M).setDuration(200L).setInterpolator(q53Var).start();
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
                                mrc mrcVar = (!this.n0 || sharedInstance.isScreencast()) ? null : this.e0.d;
                                if (!this.l1 || (nrcVar = this.k1) == null) {
                                    if (z4) {
                                        videoSink = this.c0;
                                        sharedInstance.setSinks(mrcVar, videoSink);
                                        if (z14) {
                                            fqc fqcVar = this.M0;
                                            fqcVar.f = false;
                                            if (!fqcVar.e && fqcVar.getParent() != null) {
                                                TransitionManager.beginDelayedTransition(fqcVar, fqcVar.d);
                                            }
                                        }
                                        isMicMute = sharedInstance.isMicMute();
                                        fqc fqcVar2 = this.M0;
                                        if (isMicMute) {
                                            fqcVar2.c("self-muted");
                                        } else {
                                            fqcVar2.a(R.drawable.calls_mute_mini, ve6.M0(2131742930, null), "self-muted");
                                        }
                                        if ((!this.n0 || this.m0) && (((i3 = this.p0) == 3 || i3 == 5) && sharedInstance.getCallDuration() > 500)) {
                                            remoteAudioState = sharedInstance.getRemoteAudioState();
                                            fqc fqcVar3 = this.M0;
                                            if (remoteAudioState != 0) {
                                                i4 = 1;
                                                fqcVar3.a(R.drawable.calls_mute_mini, ve6.a0("VoipUserMicrophoneIsOff", null, 2131742871, fqcVar3.b(ogc.k(user, true))), "muted");
                                            } else {
                                                i4 = 1;
                                                fqcVar3.c("muted");
                                            }
                                            remoteVideoState = sharedInstance.getRemoteVideoState();
                                            fqc fqcVar4 = this.M0;
                                            if (remoteVideoState != 0) {
                                                Object[] objArr = new Object[i4];
                                                objArr[0] = fqcVar4.b(ogc.k(user, i4));
                                                fqcVar4.a(R.drawable.calls_camera_mini, ve6.a0("VoipUserCameraIsOff", null, 2131742872, objArr), MediaStreamTrack.VIDEO_TRACK_KIND);
                                            } else {
                                                fqcVar4.c(MediaStreamTrack.VIDEO_TRACK_KIND);
                                            }
                                        } else {
                                            int remoteAudioState2 = sharedInstance.getRemoteAudioState();
                                            fqc fqcVar5 = this.M0;
                                            if (remoteAudioState2 == 0) {
                                                fqcVar5.a(R.drawable.calls_mute_mini, ve6.a0("VoipUserMicrophoneIsOff", null, 2131742871, fqcVar5.b(ogc.k(user, true))), "muted");
                                            } else {
                                                fqcVar5.c("muted");
                                            }
                                            this.M0.c(MediaStreamTrack.VIDEO_TRACK_KIND);
                                        }
                                        if (this.M0.getChildCount() == 0 && this.m0 && (phoneCall = sharedInstance.privateCall) != null && !phoneCall.video) {
                                            sharedUIParams = sharedInstance.sharedUIParams;
                                            if (!sharedUIParams.tapToVideoTooltipWasShowed) {
                                                sharedUIParams.tapToVideoTooltipWasShowed = true;
                                                this.N0.setTranslationY(-((this.s.getMeasuredHeight() - this.j0.getY()) + gl.M(6.0f)));
                                                this.N0.p(0.0f, this.f.getX() + this.j0.getX() + gl.M(14.0f));
                                                this.N0.w();
                                                z10 = true;
                                                if (z14) {
                                                    fqc fqcVar6 = this.M0;
                                                    if (fqcVar6.f) {
                                                        fqcVar6.e = z10;
                                                        gl.e3(new kpc(fqcVar6, (byte) 2), 700L);
                                                    }
                                                    fqcVar6.f = false;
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
                                        nrcVar = this.d0;
                                    }
                                }
                                videoSink = nrcVar.d;
                                sharedInstance.setSinks(mrcVar, videoSink);
                                if (z14) {
                                }
                                isMicMute = sharedInstance.isMicMute();
                                fqc fqcVar22 = this.M0;
                                if (isMicMute) {
                                }
                                if (this.n0) {
                                }
                                remoteAudioState = sharedInstance.getRemoteAudioState();
                                fqc fqcVar32 = this.M0;
                                if (remoteAudioState != 0) {
                                }
                                remoteVideoState = sharedInstance.getRemoteVideoState();
                                fqc fqcVar42 = this.M0;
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
                            zocVar = this.a0;
                            if (zocVar.getParent() == null && z14) {
                                zocVar.U = childsHight;
                            } else {
                                zocVar.U = childsHight;
                            }
                            zocVar2 = this.Z;
                            if (zocVar2.getParent() == null && z14) {
                                zocVar2.U = childsHight;
                            } else {
                                zocVar2.U = childsHight;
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
                            zoc zocVar3 = this.a0;
                            if (z4) {
                                if (zocVar3.getTag() != null) {
                                    this.a0.setIsActive(false);
                                    this.a0.animate().alpha(0.0f).scaleX(0.5f).scaleY(0.5f).setListener(new hpc(this, (byte) 6)).setDuration(150L).setInterpolator(q53.f).start();
                                    this.a0.setTag(null);
                                }
                            } else if (zocVar3.getTag() == null) {
                                this.a0.setIsActive(z7);
                                if (this.a0.getVisibility() != 0) {
                                    this.a0.setVisibility(0);
                                    this.a0.setAlpha(0.0f);
                                    this.a0.setScaleX(0.5f);
                                    this.a0.setScaleY(0.5f);
                                }
                                this.a0.animate().setListener(null).cancel();
                                zoc zocVar4 = this.a0;
                                zocVar4.d0 = true;
                                zocVar4.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).setInterpolator(q53.f).setStartDelay(150L).withEndAction(new cpc(this, (byte) 3)).start();
                                this.a0.setTag(1);
                            }
                            this.Z.a();
                            this.a0.a();
                            w();
                            if (this.p0 == 3) {
                                zrc zrcVar = this.x;
                                if (zrcVar.L && !zrcVar.E) {
                                    zrcVar.E = true;
                                    int M3 = gl.M(12.0f);
                                    zrcVar.G = M3;
                                    ValueAnimator ofInt = ValueAnimator.ofInt(0, M3);
                                    zrcVar.c = ofInt;
                                    ofInt.addUpdateListener(new yrc(zrcVar, (byte) 0));
                                    zrcVar.c.setInterpolator(q53.g);
                                    zrcVar.c.setDuration(200L);
                                    zrcVar.c.start();
                                }
                                this.E.a();
                                int i14 = this.w.W;
                                if (i14 != 2 && i14 != 3) {
                                    int[] iArr2 = new int[2];
                                    this.E.getLocationOnScreen(iArr2);
                                    z8 = true;
                                    this.w.b(gl.M(106.0f) + iArr2[0], gl.M(106.0f) + iArr2[1], this.q0 != -1);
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
                                    cpc cpcVar = this.T0;
                                    gl.r(cpcVar);
                                    if (this.p0 == 3) {
                                        gl.e3(cpcVar, 10000L);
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
                            cpc cpcVar2 = this.T0;
                            gl.r(cpcVar2);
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
                        gl.e3(this.S0, 3000L);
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
                        M += gl.M(24.0f);
                        layout = this.U.getLayout();
                        if (layout != null) {
                            M = pp1.h(lineCount, 2, gl.M(20.0f), M);
                        }
                    }
                    if (this.p0 == 11) {
                        M -= gl.M(24.0f);
                    }
                    if (!this.n0) {
                    }
                    M -= gl.M(60.0f);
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
                    zocVar = this.a0;
                    if (zocVar.getParent() == null) {
                    }
                    zocVar.U = childsHight;
                    zocVar2 = this.Z;
                    if (zocVar2.getParent() == null) {
                    }
                    zocVar2.U = childsHight;
                    this.Z.setUiVisible(this.x0);
                    this.a0.setUiVisible(this.x0);
                    if (this.n0) {
                    }
                    zoc zocVar32 = this.a0;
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
                    cpc cpcVar22 = this.T0;
                    gl.r(cpcVar22);
                    if (this.p0 == 3) {
                    }
                }
            }
            v(z14);
            if (this.p0 == 5) {
                z = this.s0;
                if (!z && this.q0 != 5) {
                    this.G.b(ve6.M0(2131743063, null), true, z14);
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

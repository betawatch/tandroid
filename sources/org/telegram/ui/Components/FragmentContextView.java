package org.telegram.ui.Components;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.voip.GroupCallMessage;
import org.telegram.messenger.voip.GroupCallMessagesController;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.FragmentContextView;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public class FragmentContextView extends FrameLayout implements m28, VoIPService.StateListener, GroupCallMessagesController.CallMessageListener, ypd {
    public static final float[] Z0 = {0.5f, 1.0f, 1.2f, 1.5f, 1.7f, 2.0f};
    public boolean A0;
    public boolean B0;
    public boolean C0;
    public boolean D0;
    public ls5 E0;
    public ViewGroup F0;
    public long G0;
    public qi9 H;
    public f3a H0;
    public ImageView I;
    public PorterDuffColorFilter I0;
    public t7 J;
    public PorterDuffColorFilter J0;
    public d7b K;
    public int K0;
    public x7 L;
    public int L0;
    public final r7[] M;
    public int M0;
    public FrameLayout N;
    public final n28[] N0;
    public ImageView O;
    public e4f O0;
    public vz0 P;
    public float P0;
    public int Q;
    public float Q0;
    public ch1 R;
    public boolean R0;
    public boolean S;
    public boolean S0;
    public int T;
    public final Paint T0;
    public hh7 U;
    public boolean U0;
    public float V;
    public int V0;
    public boolean W;
    public float W0;
    public final jr9 X0;
    public int Y0;
    public final zd1 a;
    public int a0;
    public ImageView b;
    public String b0;
    public hv8 c;
    public boolean c0;
    public jy4 d;
    public boolean d0;
    public jy4 e;
    public bf0 e0;
    public AnimatorSet f;
    public Paint f0;
    public LinearGradient g0;
    public final org.telegram.ui.ActionBar.e h;
    public Matrix h0;
    public int i0;
    public TextPaint j0;
    public boolean k0;
    public boolean l0;
    public final hp m0;
    public final i22 n;
    public o71 n0;
    public boolean o0;
    public final hy4 p0;
    public final int q0;
    public iy4 r;
    public final boolean r0;
    public b6 s;
    public ny4 s0;
    public final bqd t0;
    public boolean u0;
    public int v0;
    public View w;
    public final t04 w0;
    public ti9 x;
    public final pp x0;
    public ly4 y;
    public final pp y0;
    public boolean z0;

    /* JADX WARN: Multi-variable type inference failed */
    public FragmentContextView(Context context, org.telegram.ui.ActionBar.e eVar, FrameLayout frameLayout, boolean z, bqd bqdVar) {
        super(context);
        this.a = new zd1();
        this.M = new r7[6];
        this.T = -1;
        this.a0 = -1;
        this.d0 = true;
        this.m0 = new hp(false, true, true);
        this.p0 = new hy4(this);
        this.q0 = aee.w0;
        this.v0 = -1;
        this.w0 = new t04(this, (byte) 9);
        this.x0 = new pp((int[]) null);
        this.y0 = new pp(new int[]{q28.C});
        this.N0 = new n28[4];
        this.T0 = new Paint(1);
        this.V0 = 0;
        this.X0 = new jr9(new cy4(this), c93.h, 450L);
        this.Y0 = 0;
        this.t0 = bqdVar;
        this.h = eVar;
        if (eVar instanceof i22) {
            this.n = (i22) eVar;
        }
        this.W = true;
        this.r0 = z;
        if (frameLayout == null) {
            ((ViewGroup) eVar.getFragmentView()).setClipToPadding(false);
        }
        setTag(1);
    }

    private int getTitleTextColor() {
        int i = this.a0;
        bqd bqdVar = this.t0;
        return i == 4 ? fqd.u0(fqd.n7, bqdVar) : (i == 1 || i == 3) ? fqd.u0(fqd.u7, bqdVar) : fqd.u0(fqd.o7, bqdVar);
    }

    public static boolean i(float f, float f2) {
        return Math.abs(f - f2) < 0.05f;
    }

    public static boolean j() {
        hh7 hh7Var = MediaController.x().y0;
        return hh7Var != null && hh7.d5(hh7Var.k);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0127  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(boolean z) {
        boolean z2;
        boolean z3;
        vg2 groupCall;
        vg2 vg2Var;
        int i;
        int i2;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (this.W && this.a0 == 5 && (sharedInstance == null || sharedInstance.isHangingUp())) {
            return;
        }
        org.telegram.ui.ActionBar.e eVar = this.h;
        View fragmentView = eVar.getFragmentView();
        boolean z4 = (z || fragmentView == null || (fragmentView.getParent() != null && ((View) fragmentView.getParent()).getVisibility() == 0)) ? z : true;
        boolean d = um5.d();
        i22 i22Var = this.n;
        if (d) {
            z2 = false;
        } else {
            z2 = (nl5.s5 || !this.d0 || sharedInstance == null || sharedInstance.isHangingUp()) ? false : true;
            if (sharedInstance != null && (vg2Var = sharedInstance.groupCall) != null && (vg2Var.b instanceof TLRPC.TL_groupCallDiscarded)) {
                z2 = false;
            }
            if (j() || nl5.s5 || !this.d0 || z2 || i22Var == null || (groupCall = i22Var.getGroupCall()) == null || !groupCall.A()) {
                z3 = false;
                pp ppVar = this.x0;
                byte b = 8;
                if (z2) {
                    boolean z5 = this.W;
                    if (z5 && ((z4 && this.a0 == -1) || (i2 = this.a0) == 4 || i2 == 3 || i2 == 1)) {
                        this.W = false;
                        if (z4) {
                            if (getVisibility() != 8) {
                                setVisibility(8);
                            }
                            setTopPadding(0.0f);
                        } else {
                            AnimatorSet animatorSet = this.f;
                            if (animatorSet != null) {
                                animatorSet.cancel();
                                this.f = null;
                            }
                            ppVar.d();
                            AnimatorSet animatorSet2 = new AnimatorSet();
                            this.f = animatorSet2;
                            animatorSet2.playTogether(ObjectAnimator.ofFloat(this, "topPadding", 0.0f));
                            this.f.setDuration(220L);
                            this.f.setInterpolator(c93.f);
                            this.f.addListener(new gy4(this, b));
                            this.f.start();
                        }
                    } else if (z5 && ((i = this.a0) == -1 || i == 4 || i == 3 || i == 1)) {
                        this.W = false;
                        setVisibility(8);
                    }
                    if (!z4 || i22Var == null || !i22Var.O() || um5.d()) {
                        return;
                    }
                    rw2.v(null, 2131748794, w51.b0(eVar), R.raw.linkbroken, 36);
                    return;
                }
                b();
                int i3 = z3 ? 4 : sharedInstance.groupCall != null ? 3 : 1;
                int i4 = this.a0;
                if (i3 != i4 && this.f != null && !z4) {
                    this.z0 = true;
                    return;
                }
                if (i3 != i4 && this.W && !z4) {
                    AnimatorSet animatorSet3 = this.f;
                    if (animatorSet3 != null) {
                        animatorSet3.cancel();
                        this.f = null;
                    }
                    ppVar.d();
                    AnimatorSet animatorSet4 = new AnimatorSet();
                    this.f = animatorSet4;
                    animatorSet4.playTogether(ObjectAnimator.ofFloat(this, "topPadding", 0.0f));
                    this.f.setDuration(220L);
                    this.f.setInterpolator(c93.f);
                    this.f.addListener(new gy4(this, (byte) 9));
                    this.f.start();
                    return;
                }
                if (z3) {
                    boolean z6 = i4 == 4 && this.W;
                    r(4);
                    vg2 groupCall2 = i22Var.getGroupCall();
                    TLRPC.Chat e = i22Var.e();
                    if (groupCall2.k()) {
                        if (this.f0 == null) {
                            TextPaint textPaint = new TextPaint(1);
                            this.j0 = textPaint;
                            textPaint.setColor(-1);
                            this.j0.setTextSize(an.M(14.0f));
                            this.j0.setTypeface(an.o());
                            Paint paint = new Paint(1);
                            this.f0 = paint;
                            paint.setColor(-1);
                            this.h0 = new Matrix();
                        }
                        this.k0 = true;
                        oo6.M0(2131742885, null);
                        TLRPC.GroupCall groupCall3 = groupCall2.b;
                        this.l0 = groupCall3 != null && groupCall3.schedule_start_subscribed;
                        this.P.setVisibility(8);
                        if (TextUtils.isEmpty(groupCall2.b.title)) {
                            boolean W = xg2.W(e);
                            jy4 jy4Var = this.d;
                            if (W) {
                                jy4Var.b(oo6.M0(2131742906, null), false);
                            } else {
                                jy4Var.b(oo6.M0(2131742785, null), false);
                            }
                        } else {
                            this.d.b(groupCall2.b.title, false);
                        }
                        this.e.b(oo6.W(4, groupCall2.b.schedule_date, true), false);
                        if (!this.o0) {
                            this.o0 = true;
                            this.p0.run();
                        }
                    } else {
                        this.k0 = false;
                        this.P.setVisibility(0);
                        this.P.setText(oo6.M0(2131742887, null));
                        if (!TextUtils.isEmpty(groupCall2.b.title)) {
                            this.d.b(groupCall2.b.title, false);
                        } else if (groupCall2.b.rtmp_stream) {
                            this.d.b(oo6.M0(2131742892, null), false);
                        } else {
                            boolean W2 = xg2.W(e);
                            jy4 jy4Var2 = this.d;
                            if (W2) {
                                jy4Var2.b(oo6.M0(2131742892, null), false);
                            } else {
                                jy4Var2.b(oo6.M0(2131742751, null), false);
                            }
                        }
                        TLRPC.GroupCall groupCall4 = groupCall2.b;
                        int i5 = groupCall4.participants_count;
                        jy4 jy4Var3 = this.e;
                        boolean z7 = groupCall4.rtmp_stream;
                        if (i5 == 0) {
                            jy4Var3.b(oo6.M0(z7 ? 2131742981 : 2131748253, null), false);
                        } else {
                            jy4Var3.b(oo6.G(i5, z7 ? "ViewersWatching" : "Participants", new Object[0]), false);
                        }
                        this.r.invalidate();
                    }
                    o(this.e0.a.d && z6);
                } else if (sharedInstance == null || sharedInstance.groupCall == null) {
                    o(i4 == 1);
                    r(1);
                } else {
                    o(i4 == 3);
                    r(3);
                }
                if (this.W) {
                    return;
                }
                if (z4) {
                    setTopPadding(an.N(getStyleHeight()));
                    n();
                } else {
                    AnimatorSet animatorSet5 = this.f;
                    if (animatorSet5 != null) {
                        animatorSet5.cancel();
                        this.f = null;
                    }
                    this.f = new AnimatorSet();
                    this.y0.d();
                    this.f.playTogether(ObjectAnimator.ofFloat(this, "topPadding", an.N(getStyleHeight())));
                    this.f.setDuration(220L);
                    this.f.setInterpolator(c93.f);
                    this.f.addListener(new gy4(this, (byte) 10));
                    this.f.start();
                }
                this.W = true;
                setVisibility(0);
                return;
            }
            z2 = true;
        }
        z3 = z2;
        pp ppVar2 = this.x0;
        byte b2 = 8;
        if (z2) {
        }
    }

    public final void b() {
        if (this.r != null) {
            return;
        }
        Context context = getContext();
        iy4 iy4Var = new iy4(this, context);
        this.r = iy4Var;
        this.n0 = new o71(iy4Var);
        int i = an.q.x;
        hp hpVar = this.m0;
        hpVar.N = i;
        hpVar.B = 0.4f;
        hpVar.setCallback(iy4Var);
        hpVar.u(-1);
        hpVar.w(an.M(14.0f));
        hpVar.x(an.o());
        addView(this.r, hyg.d(-1, 36.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        View view = new View(context);
        this.w = view;
        this.r.addView(view, hyg.c(-1.0f, -1));
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        ImageView imageView2 = this.b;
        int i2 = fqd.q7;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        bqd bqdVar = this.t0;
        hrd.s(imageView2, i2, bqdVar, mode);
        ImageView imageView3 = this.b;
        hv8 hv8Var = new hv8(16);
        this.c = hv8Var;
        imageView3.setImageDrawable(hv8Var);
        final byte b = 1;
        this.b.setBackground(fqd.d0(fqd.u0(i2, bqdVar) & 436207615, 1, an.M(14.0f)));
        addView(this.b, hyg.e(36, 36, 51));
        final byte b2 = 2;
        this.b.setOnClickListener(new View.OnClickListener(this) { // from class: dy4
            public final /* synthetic */ FragmentContextView b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                vg2 groupCall;
                int i3;
                long j;
                TL_stories.StoryItem t;
                byte b3 = b2;
                boolean z = false;
                FragmentContextView fragmentContextView = this.b;
                switch (b3) {
                    case 0:
                        float[] fArr = FragmentContextView.Z0;
                        i22 i22Var = fragmentContextView.n;
                        bqd bqdVar2 = fragmentContextView.t0;
                        e eVar = fragmentContextView.h;
                        if (fragmentContextView.a0 == 2) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, bqdVar2, eVar.getParentActivity());
                            String M0 = oo6.M0(2131744288, null);
                            df dfVar = alertDialog$Builder.a;
                            dfVar.V = M0;
                            if (eVar instanceof yp3) {
                                dfVar.X = oo6.M0(2131744290, null);
                            } else {
                                TLRPC.Chat e = i22Var.e();
                                TLRPC.User j2 = i22Var.j();
                                if (e != null) {
                                    dfVar.X = an.X2(oo6.a0("StopLiveLocationAlertToGroupText", null, 2131744289, e.title));
                                } else if (j2 != null) {
                                    dfVar.X = an.X2(oo6.a0("StopLiveLocationAlertToUserText", null, 2131744287, nee.k(j2, true)));
                                } else {
                                    dfVar.X = oo6.M0(2131754073, null);
                                }
                            }
                            alertDialog$Builder.j(oo6.M0(2131744294, null), new cy4(fragmentContextView));
                            alertDialog$Builder.g(oo6.M0(2131752532, null), null);
                            alertDialog$Builder.o();
                            TextView textView = (TextView) dfVar.d(-1);
                            if (textView != null) {
                                hrd.X(textView, fqd.k7, bqdVar2);
                                break;
                            }
                        } else {
                            MediaController.x().l(true, true, false, false);
                            break;
                        }
                        break;
                    case 1:
                        float[] fArr2 = FragmentContextView.Z0;
                        i22 i22Var2 = fragmentContextView.n;
                        bqd bqdVar3 = fragmentContextView.t0;
                        e eVar2 = fragmentContextView.h;
                        int i4 = fragmentContextView.a0;
                        if (i4 == 6) {
                            wm6 wm6Var = wm6.Q;
                            if (wm6Var != null) {
                                long j3 = wm6Var.b;
                                int i5 = wm6Var.e;
                                if (i5 != aee.w0) {
                                    LaunchActivity launchActivity = LaunchActivity.N1;
                                    if (launchActivity != null) {
                                        launchActivity.P0(i5);
                                    }
                                }
                                e T = LaunchActivity.T();
                                if (T != null && (t = wp7.w1(i5).S1().t(wm6Var.c, j3)) != null) {
                                    t.dialogId = j3;
                                    T.getOrCreateStoryViewer(i5).E(i5, fragmentContextView.getContext(), t, null);
                                    break;
                                }
                            }
                        } else if (i4 == 0) {
                            hh7 hh7Var = MediaController.x().y0;
                            if (eVar2 != null && hh7Var != null) {
                                if (hh7Var.U3()) {
                                    Activity X = an.X(fragmentContextView.getContext());
                                    if (X instanceof LaunchActivity) {
                                        new y40(X, bqdVar3).show();
                                        break;
                                    } else if (an.G1(LaunchActivity.N1)) {
                                        new y40(LaunchActivity.N1, bqdVar3).show();
                                        break;
                                    }
                                } else if (hh7.E0(hh7Var.k) == (i22Var2 != null ? i22Var2.a() : 0L)) {
                                    fragmentContextView.n.l(hh7Var.i1(), 0, false, 0, true, 0);
                                    break;
                                } else {
                                    long E0 = hh7.E0(hh7Var.k);
                                    Bundle bundle = new Bundle();
                                    if (cm3.B(E0)) {
                                        bundle.putInt("enc_id", (int) (E0 & 4294967295L));
                                    } else if (cm3.D(E0)) {
                                        bundle.putLong("user_id", E0);
                                    } else {
                                        bundle.putLong("chat_id", -E0);
                                    }
                                    bundle.putInt("message_id", hh7Var.i1());
                                    eVar2.presentFragment(new qx1(bundle), eVar2 instanceof qx1);
                                    break;
                                }
                            }
                        } else if (i4 == 1) {
                            fragmentContextView.getContext().startActivity(new Intent(fragmentContextView.getContext(), (Class<?>) LaunchActivity.class).setAction("voip"));
                            break;
                        } else if (i4 == 2) {
                            int i6 = aee.w0;
                            if (i22Var2 != null) {
                                j = i22Var2.a();
                                i3 = eVar2.getCurrentAccount();
                            } else {
                                if (jq6.g() == 1) {
                                    for (int i7 = 0; i7 < 4; i7++) {
                                        if (!jq6.f(i7).M.isEmpty()) {
                                            iq6 iq6Var = (iq6) jq6.f(i7).M.get(0);
                                            j = iq6Var.a;
                                            i3 = iq6Var.h.K1;
                                        }
                                    }
                                }
                                i3 = i6;
                                j = 0;
                            }
                            if (j != 0) {
                                fragmentContextView.k(jq6.f(i3).h(j));
                                break;
                            } else {
                                eVar2.showDialog(new q1b(fragmentContextView.getContext(), new cy4(fragmentContextView), bqdVar3));
                                break;
                            }
                        } else if (i4 != 3) {
                            if (i4 != 4) {
                                if (i4 == 5) {
                                    qx1 qx1Var = (qx1) eVar2;
                                    if (eVar2.getSendMessagesHelper().A(qx1Var.a()) != null) {
                                        g16 g16Var = new g16(fragmentContextView.getContext(), null, qx1Var, bqdVar3);
                                        g16Var.J0 = new n1(fragmentContextView, (byte) 22);
                                        eVar2.showDialog(g16Var);
                                        fragmentContextView.c(false);
                                        break;
                                    }
                                }
                            } else if (eVar2.getParentActivity() != null && (groupCall = i22Var2.getGroupCall()) != null) {
                                TLRPC.Chat O0 = eVar2.getMessagesController().O0(Long.valueOf(groupCall.c));
                                TLRPC.GroupCall groupCall2 = groupCall.b;
                                if (groupCall2 != null && !groupCall2.rtmp_stream) {
                                    z = true;
                                }
                                wpe.l(O0, null, false, Boolean.valueOf(z), eVar2.getParentActivity(), eVar2, eVar2.getAccountInstance());
                                break;
                            }
                        } else if (VoIPService.getSharedInstance() != null && (fragmentContextView.getContext() instanceof LaunchActivity)) {
                            nl5.O0((LaunchActivity) fragmentContextView.getContext(), k5.a(VoIPService.getSharedInstance().getAccount()), null, null, false, null);
                            break;
                        }
                        break;
                    case 2:
                        float[] fArr3 = FragmentContextView.Z0;
                        if (fragmentContextView.a0 == 0) {
                            if (MediaController.x().G()) {
                                MediaController.x().Q(MediaController.x().y0);
                                break;
                            } else {
                                MediaController.x().P(MediaController.x().y0, true);
                                break;
                            }
                        }
                        break;
                    case 3:
                        float[] fArr4 = FragmentContextView.Z0;
                        fragmentContextView.callOnClick();
                        break;
                    default:
                        float[] fArr5 = FragmentContextView.Z0;
                        VoIPService sharedInstance = VoIPService.getSharedInstance();
                        if (sharedInstance != null) {
                            if (sharedInstance.groupCall != null) {
                                k5.a(sharedInstance.getAccount());
                                vg2 vg2Var = sharedInstance.groupCall;
                                TLRPC.Chat chat = sharedInstance.getChat();
                                TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) vg2Var.d.f(sharedInstance.getSelfId());
                                if (groupCallParticipant != null && !groupCallParticipant.can_self_unmute && groupCallParticipant.muted && !xg2.w(14, chat)) {
                                }
                            }
                            boolean z2 = !sharedInstance.isMicMute();
                            fragmentContextView.S = z2;
                            sharedInstance.setMicMute(z2, false, true);
                            if (fragmentContextView.H.L(fragmentContextView.S ? 15 : 29)) {
                                boolean z3 = fragmentContextView.S;
                                qi9 qi9Var = fragmentContextView.H;
                                if (z3) {
                                    qi9Var.I(0);
                                } else {
                                    qi9Var.I(14);
                                }
                            }
                            fragmentContextView.y.d();
                            fqd.E0().c(true);
                            fragmentContextView.a.h(true);
                            try {
                                fragmentContextView.y.performHapticFeedback(3, 2);
                                break;
                            } catch (Exception unused) {
                                return;
                            }
                        }
                        break;
                }
            }
        });
        ti9 ti9Var = new ti9(context);
        this.x = ti9Var;
        ti9Var.setScaleType(scaleType);
        this.x.setAutoRepeat(true);
        this.x.f(R.raw.import_progress, 30, 30, null);
        hrd.B(this.x, fqd.I(an.M(22.0f), fqd.u0(i2, bqdVar)), hrd.M(i2), bqdVar);
        addView(this.x, hyg.d(22, 22.0f, 51, 7.0f, 7.0f, 0.0f, 0.0f));
        final byte b3 = 0;
        jy4 jy4Var = new jy4(this, context, context, b3);
        this.d = jy4Var;
        addView(jy4Var, hyg.d(-1, 36.0f, 51, 35.0f, 0.0f, 36.0f, 0.0f));
        jy4 jy4Var2 = new jy4(this, context, context, b);
        this.e = jy4Var2;
        addView(jy4Var2, hyg.d(-1, 36.0f, 51, 35.0f, 10.0f, 36.0f, 0.0f));
        ch1 ch1Var = new ch1();
        this.R = ch1Var;
        ch1Var.g = 1.0f;
        ch1Var.j = false;
        final byte b4 = 3;
        vz0 vz0Var = new vz0((byte) 3, context, this);
        this.P = vz0Var;
        vz0Var.setText(oo6.M0(2131742887, null));
        hrd.X(this.P, fqd.Bi, bqdVar);
        vz0 vz0Var2 = this.P;
        int M = an.M(16.0f);
        int i3 = fqd.xi;
        int u0 = fqd.u0(i3, bqdVar);
        int i4 = fqd.zi;
        int u02 = fqd.u0(i4, bqdVar);
        hrd.R(vz0Var2, fqd.h0(M, M, M, M, u0, u02, u02), hrd.M(i3), hrd.M(i4), bqdVar);
        this.P.setTextSize(1, 14.0f);
        this.P.setTypeface(an.o());
        this.P.setGravity(17);
        this.P.setPadding(an.M(14.0f), 0, an.M(14.0f), 0);
        addView(this.P, hyg.d(-2, 28.0f, 53, 0.0f, 10.0f, 14.0f, 0.0f));
        this.P.setOnClickListener(new View.OnClickListener(this) { // from class: dy4
            public final /* synthetic */ FragmentContextView b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                vg2 groupCall;
                int i32;
                long j;
                TL_stories.StoryItem t;
                byte b32 = b4;
                boolean z = false;
                FragmentContextView fragmentContextView = this.b;
                switch (b32) {
                    case 0:
                        float[] fArr = FragmentContextView.Z0;
                        i22 i22Var = fragmentContextView.n;
                        bqd bqdVar2 = fragmentContextView.t0;
                        e eVar = fragmentContextView.h;
                        if (fragmentContextView.a0 == 2) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, bqdVar2, eVar.getParentActivity());
                            String M0 = oo6.M0(2131744288, null);
                            df dfVar = alertDialog$Builder.a;
                            dfVar.V = M0;
                            if (eVar instanceof yp3) {
                                dfVar.X = oo6.M0(2131744290, null);
                            } else {
                                TLRPC.Chat e = i22Var.e();
                                TLRPC.User j2 = i22Var.j();
                                if (e != null) {
                                    dfVar.X = an.X2(oo6.a0("StopLiveLocationAlertToGroupText", null, 2131744289, e.title));
                                } else if (j2 != null) {
                                    dfVar.X = an.X2(oo6.a0("StopLiveLocationAlertToUserText", null, 2131744287, nee.k(j2, true)));
                                } else {
                                    dfVar.X = oo6.M0(2131754073, null);
                                }
                            }
                            alertDialog$Builder.j(oo6.M0(2131744294, null), new cy4(fragmentContextView));
                            alertDialog$Builder.g(oo6.M0(2131752532, null), null);
                            alertDialog$Builder.o();
                            TextView textView = (TextView) dfVar.d(-1);
                            if (textView != null) {
                                hrd.X(textView, fqd.k7, bqdVar2);
                                break;
                            }
                        } else {
                            MediaController.x().l(true, true, false, false);
                            break;
                        }
                        break;
                    case 1:
                        float[] fArr2 = FragmentContextView.Z0;
                        i22 i22Var2 = fragmentContextView.n;
                        bqd bqdVar3 = fragmentContextView.t0;
                        e eVar2 = fragmentContextView.h;
                        int i42 = fragmentContextView.a0;
                        if (i42 == 6) {
                            wm6 wm6Var = wm6.Q;
                            if (wm6Var != null) {
                                long j3 = wm6Var.b;
                                int i5 = wm6Var.e;
                                if (i5 != aee.w0) {
                                    LaunchActivity launchActivity = LaunchActivity.N1;
                                    if (launchActivity != null) {
                                        launchActivity.P0(i5);
                                    }
                                }
                                e T = LaunchActivity.T();
                                if (T != null && (t = wp7.w1(i5).S1().t(wm6Var.c, j3)) != null) {
                                    t.dialogId = j3;
                                    T.getOrCreateStoryViewer(i5).E(i5, fragmentContextView.getContext(), t, null);
                                    break;
                                }
                            }
                        } else if (i42 == 0) {
                            hh7 hh7Var = MediaController.x().y0;
                            if (eVar2 != null && hh7Var != null) {
                                if (hh7Var.U3()) {
                                    Activity X = an.X(fragmentContextView.getContext());
                                    if (X instanceof LaunchActivity) {
                                        new y40(X, bqdVar3).show();
                                        break;
                                    } else if (an.G1(LaunchActivity.N1)) {
                                        new y40(LaunchActivity.N1, bqdVar3).show();
                                        break;
                                    }
                                } else if (hh7.E0(hh7Var.k) == (i22Var2 != null ? i22Var2.a() : 0L)) {
                                    fragmentContextView.n.l(hh7Var.i1(), 0, false, 0, true, 0);
                                    break;
                                } else {
                                    long E0 = hh7.E0(hh7Var.k);
                                    Bundle bundle = new Bundle();
                                    if (cm3.B(E0)) {
                                        bundle.putInt("enc_id", (int) (E0 & 4294967295L));
                                    } else if (cm3.D(E0)) {
                                        bundle.putLong("user_id", E0);
                                    } else {
                                        bundle.putLong("chat_id", -E0);
                                    }
                                    bundle.putInt("message_id", hh7Var.i1());
                                    eVar2.presentFragment(new qx1(bundle), eVar2 instanceof qx1);
                                    break;
                                }
                            }
                        } else if (i42 == 1) {
                            fragmentContextView.getContext().startActivity(new Intent(fragmentContextView.getContext(), (Class<?>) LaunchActivity.class).setAction("voip"));
                            break;
                        } else if (i42 == 2) {
                            int i6 = aee.w0;
                            if (i22Var2 != null) {
                                j = i22Var2.a();
                                i32 = eVar2.getCurrentAccount();
                            } else {
                                if (jq6.g() == 1) {
                                    for (int i7 = 0; i7 < 4; i7++) {
                                        if (!jq6.f(i7).M.isEmpty()) {
                                            iq6 iq6Var = (iq6) jq6.f(i7).M.get(0);
                                            j = iq6Var.a;
                                            i32 = iq6Var.h.K1;
                                        }
                                    }
                                }
                                i32 = i6;
                                j = 0;
                            }
                            if (j != 0) {
                                fragmentContextView.k(jq6.f(i32).h(j));
                                break;
                            } else {
                                eVar2.showDialog(new q1b(fragmentContextView.getContext(), new cy4(fragmentContextView), bqdVar3));
                                break;
                            }
                        } else if (i42 != 3) {
                            if (i42 != 4) {
                                if (i42 == 5) {
                                    qx1 qx1Var = (qx1) eVar2;
                                    if (eVar2.getSendMessagesHelper().A(qx1Var.a()) != null) {
                                        g16 g16Var = new g16(fragmentContextView.getContext(), null, qx1Var, bqdVar3);
                                        g16Var.J0 = new n1(fragmentContextView, (byte) 22);
                                        eVar2.showDialog(g16Var);
                                        fragmentContextView.c(false);
                                        break;
                                    }
                                }
                            } else if (eVar2.getParentActivity() != null && (groupCall = i22Var2.getGroupCall()) != null) {
                                TLRPC.Chat O0 = eVar2.getMessagesController().O0(Long.valueOf(groupCall.c));
                                TLRPC.GroupCall groupCall2 = groupCall.b;
                                if (groupCall2 != null && !groupCall2.rtmp_stream) {
                                    z = true;
                                }
                                wpe.l(O0, null, false, Boolean.valueOf(z), eVar2.getParentActivity(), eVar2, eVar2.getAccountInstance());
                                break;
                            }
                        } else if (VoIPService.getSharedInstance() != null && (fragmentContextView.getContext() instanceof LaunchActivity)) {
                            nl5.O0((LaunchActivity) fragmentContextView.getContext(), k5.a(VoIPService.getSharedInstance().getAccount()), null, null, false, null);
                            break;
                        }
                        break;
                    case 2:
                        float[] fArr3 = FragmentContextView.Z0;
                        if (fragmentContextView.a0 == 0) {
                            if (MediaController.x().G()) {
                                MediaController.x().Q(MediaController.x().y0);
                                break;
                            } else {
                                MediaController.x().P(MediaController.x().y0, true);
                                break;
                            }
                        }
                        break;
                    case 3:
                        float[] fArr4 = FragmentContextView.Z0;
                        fragmentContextView.callOnClick();
                        break;
                    default:
                        float[] fArr5 = FragmentContextView.Z0;
                        VoIPService sharedInstance = VoIPService.getSharedInstance();
                        if (sharedInstance != null) {
                            if (sharedInstance.groupCall != null) {
                                k5.a(sharedInstance.getAccount());
                                vg2 vg2Var = sharedInstance.groupCall;
                                TLRPC.Chat chat = sharedInstance.getChat();
                                TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) vg2Var.d.f(sharedInstance.getSelfId());
                                if (groupCallParticipant != null && !groupCallParticipant.can_self_unmute && groupCallParticipant.muted && !xg2.w(14, chat)) {
                                }
                            }
                            boolean z2 = !sharedInstance.isMicMute();
                            fragmentContextView.S = z2;
                            sharedInstance.setMicMute(z2, false, true);
                            if (fragmentContextView.H.L(fragmentContextView.S ? 15 : 29)) {
                                boolean z3 = fragmentContextView.S;
                                qi9 qi9Var = fragmentContextView.H;
                                if (z3) {
                                    qi9Var.I(0);
                                } else {
                                    qi9Var.I(14);
                                }
                            }
                            fragmentContextView.y.d();
                            fqd.E0().c(true);
                            fragmentContextView.a.h(true);
                            try {
                                fragmentContextView.y.performHapticFeedback(3, 2);
                                break;
                            } catch (Exception unused) {
                                return;
                            }
                        }
                        break;
                }
            }
        });
        if (this.R0) {
            n();
        }
        this.N = new FrameLayout(context);
        ImageView imageView4 = new ImageView(context);
        this.O = imageView4;
        imageView4.setImageResource(R.drawable.msg_mute);
        ImageView imageView5 = this.O;
        int i5 = fqd.r7;
        hrd.s(imageView5, i5, bqdVar, mode);
        this.N.addView(this.O, hyg.e(20, 20, 17));
        this.N.setBackground(fqd.d0(fqd.u0(i5, bqdVar) & 436207615, 1, an.M(14.0f)));
        this.N.setContentDescription(oo6.M0(2131743298, null));
        this.N.setOnClickListener(new o30((byte) 7));
        this.N.setVisibility(8);
        addView(this.N, hyg.d(36, 36.0f, 53, 0.0f, 0.0f, 36.0f, 0.0f));
        if (!this.r0) {
            h();
        }
        bf0 bf0Var = new bf0(context, false);
        this.e0 = bf0Var;
        bf0Var.setAvatarsTextSize(an.M(21.0f));
        this.e0.setDelegate(new fy4(this, (byte) 1));
        this.e0.setVisibility(8);
        addView(this.e0, hyg.e(q28.s1, 36, 51));
        this.H = new qi9(R.raw.voice_muted, an.M(16.0f), an.M(20.0f), true, null);
        ly4 ly4Var = new ly4(this, context);
        this.y = ly4Var;
        hrd.s(ly4Var, fqd.u7, bqdVar, PorterDuff.Mode.SRC_IN);
        this.y.setBackground(fqd.d0(fqd.u0(i5, bqdVar) & 436207615, 1, an.M(14.0f)));
        this.y.setAnimation(this.H);
        this.y.setScaleType(scaleType);
        this.y.setVisibility(8);
        addView(this.y, hyg.d(36, 36.0f, 53, 0.0f, 0.0f, 2.0f, 0.0f));
        final byte b5 = 4;
        this.y.setOnClickListener(new View.OnClickListener(this) { // from class: dy4
            public final /* synthetic */ FragmentContextView b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                vg2 groupCall;
                int i32;
                long j;
                TL_stories.StoryItem t;
                byte b32 = b5;
                boolean z = false;
                FragmentContextView fragmentContextView = this.b;
                switch (b32) {
                    case 0:
                        float[] fArr = FragmentContextView.Z0;
                        i22 i22Var = fragmentContextView.n;
                        bqd bqdVar2 = fragmentContextView.t0;
                        e eVar = fragmentContextView.h;
                        if (fragmentContextView.a0 == 2) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, bqdVar2, eVar.getParentActivity());
                            String M0 = oo6.M0(2131744288, null);
                            df dfVar = alertDialog$Builder.a;
                            dfVar.V = M0;
                            if (eVar instanceof yp3) {
                                dfVar.X = oo6.M0(2131744290, null);
                            } else {
                                TLRPC.Chat e = i22Var.e();
                                TLRPC.User j2 = i22Var.j();
                                if (e != null) {
                                    dfVar.X = an.X2(oo6.a0("StopLiveLocationAlertToGroupText", null, 2131744289, e.title));
                                } else if (j2 != null) {
                                    dfVar.X = an.X2(oo6.a0("StopLiveLocationAlertToUserText", null, 2131744287, nee.k(j2, true)));
                                } else {
                                    dfVar.X = oo6.M0(2131754073, null);
                                }
                            }
                            alertDialog$Builder.j(oo6.M0(2131744294, null), new cy4(fragmentContextView));
                            alertDialog$Builder.g(oo6.M0(2131752532, null), null);
                            alertDialog$Builder.o();
                            TextView textView = (TextView) dfVar.d(-1);
                            if (textView != null) {
                                hrd.X(textView, fqd.k7, bqdVar2);
                                break;
                            }
                        } else {
                            MediaController.x().l(true, true, false, false);
                            break;
                        }
                        break;
                    case 1:
                        float[] fArr2 = FragmentContextView.Z0;
                        i22 i22Var2 = fragmentContextView.n;
                        bqd bqdVar3 = fragmentContextView.t0;
                        e eVar2 = fragmentContextView.h;
                        int i42 = fragmentContextView.a0;
                        if (i42 == 6) {
                            wm6 wm6Var = wm6.Q;
                            if (wm6Var != null) {
                                long j3 = wm6Var.b;
                                int i52 = wm6Var.e;
                                if (i52 != aee.w0) {
                                    LaunchActivity launchActivity = LaunchActivity.N1;
                                    if (launchActivity != null) {
                                        launchActivity.P0(i52);
                                    }
                                }
                                e T = LaunchActivity.T();
                                if (T != null && (t = wp7.w1(i52).S1().t(wm6Var.c, j3)) != null) {
                                    t.dialogId = j3;
                                    T.getOrCreateStoryViewer(i52).E(i52, fragmentContextView.getContext(), t, null);
                                    break;
                                }
                            }
                        } else if (i42 == 0) {
                            hh7 hh7Var = MediaController.x().y0;
                            if (eVar2 != null && hh7Var != null) {
                                if (hh7Var.U3()) {
                                    Activity X = an.X(fragmentContextView.getContext());
                                    if (X instanceof LaunchActivity) {
                                        new y40(X, bqdVar3).show();
                                        break;
                                    } else if (an.G1(LaunchActivity.N1)) {
                                        new y40(LaunchActivity.N1, bqdVar3).show();
                                        break;
                                    }
                                } else if (hh7.E0(hh7Var.k) == (i22Var2 != null ? i22Var2.a() : 0L)) {
                                    fragmentContextView.n.l(hh7Var.i1(), 0, false, 0, true, 0);
                                    break;
                                } else {
                                    long E0 = hh7.E0(hh7Var.k);
                                    Bundle bundle = new Bundle();
                                    if (cm3.B(E0)) {
                                        bundle.putInt("enc_id", (int) (E0 & 4294967295L));
                                    } else if (cm3.D(E0)) {
                                        bundle.putLong("user_id", E0);
                                    } else {
                                        bundle.putLong("chat_id", -E0);
                                    }
                                    bundle.putInt("message_id", hh7Var.i1());
                                    eVar2.presentFragment(new qx1(bundle), eVar2 instanceof qx1);
                                    break;
                                }
                            }
                        } else if (i42 == 1) {
                            fragmentContextView.getContext().startActivity(new Intent(fragmentContextView.getContext(), (Class<?>) LaunchActivity.class).setAction("voip"));
                            break;
                        } else if (i42 == 2) {
                            int i6 = aee.w0;
                            if (i22Var2 != null) {
                                j = i22Var2.a();
                                i32 = eVar2.getCurrentAccount();
                            } else {
                                if (jq6.g() == 1) {
                                    for (int i7 = 0; i7 < 4; i7++) {
                                        if (!jq6.f(i7).M.isEmpty()) {
                                            iq6 iq6Var = (iq6) jq6.f(i7).M.get(0);
                                            j = iq6Var.a;
                                            i32 = iq6Var.h.K1;
                                        }
                                    }
                                }
                                i32 = i6;
                                j = 0;
                            }
                            if (j != 0) {
                                fragmentContextView.k(jq6.f(i32).h(j));
                                break;
                            } else {
                                eVar2.showDialog(new q1b(fragmentContextView.getContext(), new cy4(fragmentContextView), bqdVar3));
                                break;
                            }
                        } else if (i42 != 3) {
                            if (i42 != 4) {
                                if (i42 == 5) {
                                    qx1 qx1Var = (qx1) eVar2;
                                    if (eVar2.getSendMessagesHelper().A(qx1Var.a()) != null) {
                                        g16 g16Var = new g16(fragmentContextView.getContext(), null, qx1Var, bqdVar3);
                                        g16Var.J0 = new n1(fragmentContextView, (byte) 22);
                                        eVar2.showDialog(g16Var);
                                        fragmentContextView.c(false);
                                        break;
                                    }
                                }
                            } else if (eVar2.getParentActivity() != null && (groupCall = i22Var2.getGroupCall()) != null) {
                                TLRPC.Chat O0 = eVar2.getMessagesController().O0(Long.valueOf(groupCall.c));
                                TLRPC.GroupCall groupCall2 = groupCall.b;
                                if (groupCall2 != null && !groupCall2.rtmp_stream) {
                                    z = true;
                                }
                                wpe.l(O0, null, false, Boolean.valueOf(z), eVar2.getParentActivity(), eVar2, eVar2.getAccountInstance());
                                break;
                            }
                        } else if (VoIPService.getSharedInstance() != null && (fragmentContextView.getContext() instanceof LaunchActivity)) {
                            nl5.O0((LaunchActivity) fragmentContextView.getContext(), k5.a(VoIPService.getSharedInstance().getAccount()), null, null, false, null);
                            break;
                        }
                        break;
                    case 2:
                        float[] fArr3 = FragmentContextView.Z0;
                        if (fragmentContextView.a0 == 0) {
                            if (MediaController.x().G()) {
                                MediaController.x().Q(MediaController.x().y0);
                                break;
                            } else {
                                MediaController.x().P(MediaController.x().y0, true);
                                break;
                            }
                        }
                        break;
                    case 3:
                        float[] fArr4 = FragmentContextView.Z0;
                        fragmentContextView.callOnClick();
                        break;
                    default:
                        float[] fArr5 = FragmentContextView.Z0;
                        VoIPService sharedInstance = VoIPService.getSharedInstance();
                        if (sharedInstance != null) {
                            if (sharedInstance.groupCall != null) {
                                k5.a(sharedInstance.getAccount());
                                vg2 vg2Var = sharedInstance.groupCall;
                                TLRPC.Chat chat = sharedInstance.getChat();
                                TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) vg2Var.d.f(sharedInstance.getSelfId());
                                if (groupCallParticipant != null && !groupCallParticipant.can_self_unmute && groupCallParticipant.muted && !xg2.w(14, chat)) {
                                }
                            }
                            boolean z2 = !sharedInstance.isMicMute();
                            fragmentContextView.S = z2;
                            sharedInstance.setMicMute(z2, false, true);
                            if (fragmentContextView.H.L(fragmentContextView.S ? 15 : 29)) {
                                boolean z3 = fragmentContextView.S;
                                qi9 qi9Var = fragmentContextView.H;
                                if (z3) {
                                    qi9Var.I(0);
                                } else {
                                    qi9Var.I(14);
                                }
                            }
                            fragmentContextView.y.d();
                            fqd.E0().c(true);
                            fragmentContextView.a.h(true);
                            try {
                                fragmentContextView.y.performHapticFeedback(3, 2);
                                break;
                            } catch (Exception unused) {
                                return;
                            }
                        }
                        break;
                }
            }
        });
        ImageView imageView6 = new ImageView(context);
        this.I = imageView6;
        imageView6.setImageResource(R.drawable.miniplayer_close);
        hrd.s(this.I, i5, bqdVar, mode);
        this.I.setBackground(fqd.d0(fqd.u0(i5, bqdVar) & 436207615, 1, an.M(14.0f)));
        this.I.setScaleType(scaleType);
        addView(this.I, hyg.d(36, 36.0f, 53, 0.0f, 0.0f, 4.0f, 0.0f));
        this.I.setOnClickListener(new View.OnClickListener(this) { // from class: dy4
            public final /* synthetic */ FragmentContextView b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                vg2 groupCall;
                int i32;
                long j;
                TL_stories.StoryItem t;
                byte b32 = b3;
                boolean z = false;
                FragmentContextView fragmentContextView = this.b;
                switch (b32) {
                    case 0:
                        float[] fArr = FragmentContextView.Z0;
                        i22 i22Var = fragmentContextView.n;
                        bqd bqdVar2 = fragmentContextView.t0;
                        e eVar = fragmentContextView.h;
                        if (fragmentContextView.a0 == 2) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, bqdVar2, eVar.getParentActivity());
                            String M0 = oo6.M0(2131744288, null);
                            df dfVar = alertDialog$Builder.a;
                            dfVar.V = M0;
                            if (eVar instanceof yp3) {
                                dfVar.X = oo6.M0(2131744290, null);
                            } else {
                                TLRPC.Chat e = i22Var.e();
                                TLRPC.User j2 = i22Var.j();
                                if (e != null) {
                                    dfVar.X = an.X2(oo6.a0("StopLiveLocationAlertToGroupText", null, 2131744289, e.title));
                                } else if (j2 != null) {
                                    dfVar.X = an.X2(oo6.a0("StopLiveLocationAlertToUserText", null, 2131744287, nee.k(j2, true)));
                                } else {
                                    dfVar.X = oo6.M0(2131754073, null);
                                }
                            }
                            alertDialog$Builder.j(oo6.M0(2131744294, null), new cy4(fragmentContextView));
                            alertDialog$Builder.g(oo6.M0(2131752532, null), null);
                            alertDialog$Builder.o();
                            TextView textView = (TextView) dfVar.d(-1);
                            if (textView != null) {
                                hrd.X(textView, fqd.k7, bqdVar2);
                                break;
                            }
                        } else {
                            MediaController.x().l(true, true, false, false);
                            break;
                        }
                        break;
                    case 1:
                        float[] fArr2 = FragmentContextView.Z0;
                        i22 i22Var2 = fragmentContextView.n;
                        bqd bqdVar3 = fragmentContextView.t0;
                        e eVar2 = fragmentContextView.h;
                        int i42 = fragmentContextView.a0;
                        if (i42 == 6) {
                            wm6 wm6Var = wm6.Q;
                            if (wm6Var != null) {
                                long j3 = wm6Var.b;
                                int i52 = wm6Var.e;
                                if (i52 != aee.w0) {
                                    LaunchActivity launchActivity = LaunchActivity.N1;
                                    if (launchActivity != null) {
                                        launchActivity.P0(i52);
                                    }
                                }
                                e T = LaunchActivity.T();
                                if (T != null && (t = wp7.w1(i52).S1().t(wm6Var.c, j3)) != null) {
                                    t.dialogId = j3;
                                    T.getOrCreateStoryViewer(i52).E(i52, fragmentContextView.getContext(), t, null);
                                    break;
                                }
                            }
                        } else if (i42 == 0) {
                            hh7 hh7Var = MediaController.x().y0;
                            if (eVar2 != null && hh7Var != null) {
                                if (hh7Var.U3()) {
                                    Activity X = an.X(fragmentContextView.getContext());
                                    if (X instanceof LaunchActivity) {
                                        new y40(X, bqdVar3).show();
                                        break;
                                    } else if (an.G1(LaunchActivity.N1)) {
                                        new y40(LaunchActivity.N1, bqdVar3).show();
                                        break;
                                    }
                                } else if (hh7.E0(hh7Var.k) == (i22Var2 != null ? i22Var2.a() : 0L)) {
                                    fragmentContextView.n.l(hh7Var.i1(), 0, false, 0, true, 0);
                                    break;
                                } else {
                                    long E0 = hh7.E0(hh7Var.k);
                                    Bundle bundle = new Bundle();
                                    if (cm3.B(E0)) {
                                        bundle.putInt("enc_id", (int) (E0 & 4294967295L));
                                    } else if (cm3.D(E0)) {
                                        bundle.putLong("user_id", E0);
                                    } else {
                                        bundle.putLong("chat_id", -E0);
                                    }
                                    bundle.putInt("message_id", hh7Var.i1());
                                    eVar2.presentFragment(new qx1(bundle), eVar2 instanceof qx1);
                                    break;
                                }
                            }
                        } else if (i42 == 1) {
                            fragmentContextView.getContext().startActivity(new Intent(fragmentContextView.getContext(), (Class<?>) LaunchActivity.class).setAction("voip"));
                            break;
                        } else if (i42 == 2) {
                            int i6 = aee.w0;
                            if (i22Var2 != null) {
                                j = i22Var2.a();
                                i32 = eVar2.getCurrentAccount();
                            } else {
                                if (jq6.g() == 1) {
                                    for (int i7 = 0; i7 < 4; i7++) {
                                        if (!jq6.f(i7).M.isEmpty()) {
                                            iq6 iq6Var = (iq6) jq6.f(i7).M.get(0);
                                            j = iq6Var.a;
                                            i32 = iq6Var.h.K1;
                                        }
                                    }
                                }
                                i32 = i6;
                                j = 0;
                            }
                            if (j != 0) {
                                fragmentContextView.k(jq6.f(i32).h(j));
                                break;
                            } else {
                                eVar2.showDialog(new q1b(fragmentContextView.getContext(), new cy4(fragmentContextView), bqdVar3));
                                break;
                            }
                        } else if (i42 != 3) {
                            if (i42 != 4) {
                                if (i42 == 5) {
                                    qx1 qx1Var = (qx1) eVar2;
                                    if (eVar2.getSendMessagesHelper().A(qx1Var.a()) != null) {
                                        g16 g16Var = new g16(fragmentContextView.getContext(), null, qx1Var, bqdVar3);
                                        g16Var.J0 = new n1(fragmentContextView, (byte) 22);
                                        eVar2.showDialog(g16Var);
                                        fragmentContextView.c(false);
                                        break;
                                    }
                                }
                            } else if (eVar2.getParentActivity() != null && (groupCall = i22Var2.getGroupCall()) != null) {
                                TLRPC.Chat O0 = eVar2.getMessagesController().O0(Long.valueOf(groupCall.c));
                                TLRPC.GroupCall groupCall2 = groupCall.b;
                                if (groupCall2 != null && !groupCall2.rtmp_stream) {
                                    z = true;
                                }
                                wpe.l(O0, null, false, Boolean.valueOf(z), eVar2.getParentActivity(), eVar2, eVar2.getAccountInstance());
                                break;
                            }
                        } else if (VoIPService.getSharedInstance() != null && (fragmentContextView.getContext() instanceof LaunchActivity)) {
                            nl5.O0((LaunchActivity) fragmentContextView.getContext(), k5.a(VoIPService.getSharedInstance().getAccount()), null, null, false, null);
                            break;
                        }
                        break;
                    case 2:
                        float[] fArr3 = FragmentContextView.Z0;
                        if (fragmentContextView.a0 == 0) {
                            if (MediaController.x().G()) {
                                MediaController.x().Q(MediaController.x().y0);
                                break;
                            } else {
                                MediaController.x().P(MediaController.x().y0, true);
                                break;
                            }
                        }
                        break;
                    case 3:
                        float[] fArr4 = FragmentContextView.Z0;
                        fragmentContextView.callOnClick();
                        break;
                    default:
                        float[] fArr5 = FragmentContextView.Z0;
                        VoIPService sharedInstance = VoIPService.getSharedInstance();
                        if (sharedInstance != null) {
                            if (sharedInstance.groupCall != null) {
                                k5.a(sharedInstance.getAccount());
                                vg2 vg2Var = sharedInstance.groupCall;
                                TLRPC.Chat chat = sharedInstance.getChat();
                                TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) vg2Var.d.f(sharedInstance.getSelfId());
                                if (groupCallParticipant != null && !groupCallParticipant.can_self_unmute && groupCallParticipant.muted && !xg2.w(14, chat)) {
                                }
                            }
                            boolean z2 = !sharedInstance.isMicMute();
                            fragmentContextView.S = z2;
                            sharedInstance.setMicMute(z2, false, true);
                            if (fragmentContextView.H.L(fragmentContextView.S ? 15 : 29)) {
                                boolean z3 = fragmentContextView.S;
                                qi9 qi9Var = fragmentContextView.H;
                                if (z3) {
                                    qi9Var.I(0);
                                } else {
                                    qi9Var.I(14);
                                }
                            }
                            fragmentContextView.y.d();
                            fqd.E0().c(true);
                            fragmentContextView.a.h(true);
                            try {
                                fragmentContextView.y.performHapticFeedback(3, 2);
                                break;
                            } catch (Exception unused) {
                                return;
                            }
                        }
                        break;
                }
            }
        });
        b6 b6Var = new b6(getContext(), (byte) 15);
        this.s = b6Var;
        addView(b6Var, hyg.d(-1, -2.0f, 48, 96.0f, 3.0f, 96.0f, 0.0f));
        setOnClickListener(new View.OnClickListener(this) { // from class: dy4
            public final /* synthetic */ FragmentContextView b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                vg2 groupCall;
                int i32;
                long j;
                TL_stories.StoryItem t;
                byte b32 = b;
                boolean z = false;
                FragmentContextView fragmentContextView = this.b;
                switch (b32) {
                    case 0:
                        float[] fArr = FragmentContextView.Z0;
                        i22 i22Var = fragmentContextView.n;
                        bqd bqdVar2 = fragmentContextView.t0;
                        e eVar = fragmentContextView.h;
                        if (fragmentContextView.a0 == 2) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, bqdVar2, eVar.getParentActivity());
                            String M0 = oo6.M0(2131744288, null);
                            df dfVar = alertDialog$Builder.a;
                            dfVar.V = M0;
                            if (eVar instanceof yp3) {
                                dfVar.X = oo6.M0(2131744290, null);
                            } else {
                                TLRPC.Chat e = i22Var.e();
                                TLRPC.User j2 = i22Var.j();
                                if (e != null) {
                                    dfVar.X = an.X2(oo6.a0("StopLiveLocationAlertToGroupText", null, 2131744289, e.title));
                                } else if (j2 != null) {
                                    dfVar.X = an.X2(oo6.a0("StopLiveLocationAlertToUserText", null, 2131744287, nee.k(j2, true)));
                                } else {
                                    dfVar.X = oo6.M0(2131754073, null);
                                }
                            }
                            alertDialog$Builder.j(oo6.M0(2131744294, null), new cy4(fragmentContextView));
                            alertDialog$Builder.g(oo6.M0(2131752532, null), null);
                            alertDialog$Builder.o();
                            TextView textView = (TextView) dfVar.d(-1);
                            if (textView != null) {
                                hrd.X(textView, fqd.k7, bqdVar2);
                                break;
                            }
                        } else {
                            MediaController.x().l(true, true, false, false);
                            break;
                        }
                        break;
                    case 1:
                        float[] fArr2 = FragmentContextView.Z0;
                        i22 i22Var2 = fragmentContextView.n;
                        bqd bqdVar3 = fragmentContextView.t0;
                        e eVar2 = fragmentContextView.h;
                        int i42 = fragmentContextView.a0;
                        if (i42 == 6) {
                            wm6 wm6Var = wm6.Q;
                            if (wm6Var != null) {
                                long j3 = wm6Var.b;
                                int i52 = wm6Var.e;
                                if (i52 != aee.w0) {
                                    LaunchActivity launchActivity = LaunchActivity.N1;
                                    if (launchActivity != null) {
                                        launchActivity.P0(i52);
                                    }
                                }
                                e T = LaunchActivity.T();
                                if (T != null && (t = wp7.w1(i52).S1().t(wm6Var.c, j3)) != null) {
                                    t.dialogId = j3;
                                    T.getOrCreateStoryViewer(i52).E(i52, fragmentContextView.getContext(), t, null);
                                    break;
                                }
                            }
                        } else if (i42 == 0) {
                            hh7 hh7Var = MediaController.x().y0;
                            if (eVar2 != null && hh7Var != null) {
                                if (hh7Var.U3()) {
                                    Activity X = an.X(fragmentContextView.getContext());
                                    if (X instanceof LaunchActivity) {
                                        new y40(X, bqdVar3).show();
                                        break;
                                    } else if (an.G1(LaunchActivity.N1)) {
                                        new y40(LaunchActivity.N1, bqdVar3).show();
                                        break;
                                    }
                                } else if (hh7.E0(hh7Var.k) == (i22Var2 != null ? i22Var2.a() : 0L)) {
                                    fragmentContextView.n.l(hh7Var.i1(), 0, false, 0, true, 0);
                                    break;
                                } else {
                                    long E0 = hh7.E0(hh7Var.k);
                                    Bundle bundle = new Bundle();
                                    if (cm3.B(E0)) {
                                        bundle.putInt("enc_id", (int) (E0 & 4294967295L));
                                    } else if (cm3.D(E0)) {
                                        bundle.putLong("user_id", E0);
                                    } else {
                                        bundle.putLong("chat_id", -E0);
                                    }
                                    bundle.putInt("message_id", hh7Var.i1());
                                    eVar2.presentFragment(new qx1(bundle), eVar2 instanceof qx1);
                                    break;
                                }
                            }
                        } else if (i42 == 1) {
                            fragmentContextView.getContext().startActivity(new Intent(fragmentContextView.getContext(), (Class<?>) LaunchActivity.class).setAction("voip"));
                            break;
                        } else if (i42 == 2) {
                            int i6 = aee.w0;
                            if (i22Var2 != null) {
                                j = i22Var2.a();
                                i32 = eVar2.getCurrentAccount();
                            } else {
                                if (jq6.g() == 1) {
                                    for (int i7 = 0; i7 < 4; i7++) {
                                        if (!jq6.f(i7).M.isEmpty()) {
                                            iq6 iq6Var = (iq6) jq6.f(i7).M.get(0);
                                            j = iq6Var.a;
                                            i32 = iq6Var.h.K1;
                                        }
                                    }
                                }
                                i32 = i6;
                                j = 0;
                            }
                            if (j != 0) {
                                fragmentContextView.k(jq6.f(i32).h(j));
                                break;
                            } else {
                                eVar2.showDialog(new q1b(fragmentContextView.getContext(), new cy4(fragmentContextView), bqdVar3));
                                break;
                            }
                        } else if (i42 != 3) {
                            if (i42 != 4) {
                                if (i42 == 5) {
                                    qx1 qx1Var = (qx1) eVar2;
                                    if (eVar2.getSendMessagesHelper().A(qx1Var.a()) != null) {
                                        g16 g16Var = new g16(fragmentContextView.getContext(), null, qx1Var, bqdVar3);
                                        g16Var.J0 = new n1(fragmentContextView, (byte) 22);
                                        eVar2.showDialog(g16Var);
                                        fragmentContextView.c(false);
                                        break;
                                    }
                                }
                            } else if (eVar2.getParentActivity() != null && (groupCall = i22Var2.getGroupCall()) != null) {
                                TLRPC.Chat O0 = eVar2.getMessagesController().O0(Long.valueOf(groupCall.c));
                                TLRPC.GroupCall groupCall2 = groupCall.b;
                                if (groupCall2 != null && !groupCall2.rtmp_stream) {
                                    z = true;
                                }
                                wpe.l(O0, null, false, Boolean.valueOf(z), eVar2.getParentActivity(), eVar2, eVar2.getAccountInstance());
                                break;
                            }
                        } else if (VoIPService.getSharedInstance() != null && (fragmentContextView.getContext() instanceof LaunchActivity)) {
                            nl5.O0((LaunchActivity) fragmentContextView.getContext(), k5.a(VoIPService.getSharedInstance().getAccount()), null, null, false, null);
                            break;
                        }
                        break;
                    case 2:
                        float[] fArr3 = FragmentContextView.Z0;
                        if (fragmentContextView.a0 == 0) {
                            if (MediaController.x().G()) {
                                MediaController.x().Q(MediaController.x().y0);
                                break;
                            } else {
                                MediaController.x().P(MediaController.x().y0, true);
                                break;
                            }
                        }
                        break;
                    case 3:
                        float[] fArr4 = FragmentContextView.Z0;
                        fragmentContextView.callOnClick();
                        break;
                    default:
                        float[] fArr5 = FragmentContextView.Z0;
                        VoIPService sharedInstance = VoIPService.getSharedInstance();
                        if (sharedInstance != null) {
                            if (sharedInstance.groupCall != null) {
                                k5.a(sharedInstance.getAccount());
                                vg2 vg2Var = sharedInstance.groupCall;
                                TLRPC.Chat chat = sharedInstance.getChat();
                                TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) vg2Var.d.f(sharedInstance.getSelfId());
                                if (groupCallParticipant != null && !groupCallParticipant.can_self_unmute && groupCallParticipant.muted && !xg2.w(14, chat)) {
                                }
                            }
                            boolean z2 = !sharedInstance.isMicMute();
                            fragmentContextView.S = z2;
                            sharedInstance.setMicMute(z2, false, true);
                            if (fragmentContextView.H.L(fragmentContextView.S ? 15 : 29)) {
                                boolean z3 = fragmentContextView.S;
                                qi9 qi9Var = fragmentContextView.H;
                                if (z3) {
                                    qi9Var.I(0);
                                } else {
                                    qi9Var.I(14);
                                }
                            }
                            fragmentContextView.y.d();
                            fqd.E0().c(true);
                            fragmentContextView.a.h(true);
                            try {
                                fragmentContextView.y.performHapticFeedback(3, 2);
                                break;
                            } catch (Exception unused) {
                                return;
                            }
                        }
                        break;
                }
            }
        });
        setLeftMargin(this.W0);
    }

    public final void c(boolean z) {
        int i;
        i22 i22Var = this.n;
        if (i22Var != null) {
            byte b = 3;
            if (this.W && ((i = this.a0) == 1 || i == 3)) {
                return;
            }
            b();
            org.telegram.ui.ActionBar.e eVar = this.h;
            ooa A = eVar.getSendMessagesHelper().A(i22Var.a());
            View fragmentView = eVar.getFragmentView();
            if (!z && fragmentView != null && (fragmentView.getParent() == null || ((View) fragmentView.getParent()).getVisibility() != 0)) {
                z = true;
            }
            Dialog visibleDialog = eVar.getVisibleDialog();
            if ((j() || i22Var.p() || ((visibleDialog instanceof g16) && !((g16) visibleDialog).L)) && A != null) {
                A = null;
            }
            pp ppVar = this.x0;
            if (A == null) {
                if (!this.W || ((!z || this.a0 != -1) && this.a0 != 5)) {
                    int i2 = this.a0;
                    if (i2 == -1 || i2 == 5) {
                        this.W = false;
                        setVisibility(8);
                        return;
                    }
                    return;
                }
                this.W = false;
                if (z) {
                    if (getVisibility() != 8) {
                        setVisibility(8);
                    }
                    setTopPadding(0.0f);
                    return;
                }
                AnimatorSet animatorSet = this.f;
                if (animatorSet != null) {
                    animatorSet.cancel();
                    this.f = null;
                }
                ppVar.d();
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.f = animatorSet2;
                animatorSet2.playTogether(ObjectAnimator.ofFloat(this, "topPadding", 0.0f));
                this.f.setDuration(220L);
                this.f.setInterpolator(c93.f);
                this.f.addListener(new gy4(this, b));
                this.f.start();
                return;
            }
            if (this.a0 != 5 && this.f != null && !z) {
                this.C0 = true;
                return;
            }
            r(5);
            if (z && this.V == 0.0f) {
                setTopPadding(an.N(getStyleHeight()));
                ny4 ny4Var = this.s0;
                if (ny4Var != null) {
                    ((zwa) ny4Var).b(true);
                    ((zwa) this.s0).b(false);
                }
            }
            if (!this.W) {
                if (!z) {
                    AnimatorSet animatorSet3 = this.f;
                    if (animatorSet3 != null) {
                        animatorSet3.cancel();
                        this.f = null;
                    }
                    ppVar.d();
                    this.f = new AnimatorSet();
                    ny4 ny4Var2 = this.s0;
                    if (ny4Var2 != null) {
                        ((zwa) ny4Var2).b(true);
                    }
                    this.f.playTogether(ObjectAnimator.ofFloat(this, "topPadding", an.N(getStyleHeight())));
                    this.f.setDuration(200L);
                    this.f.addListener(new gy4(this, (byte) 4));
                    this.f.start();
                }
                this.W = true;
                setVisibility(0);
            }
            int i3 = this.T;
            int i4 = A.l;
            if (i3 != i4) {
                this.T = i4;
                this.d.b(an.X2(oo6.a0("ImportUploading", null, 2131748864, Integer.valueOf(i4))), false);
            }
        }
    }

    public final void d(boolean z) {
        String G;
        String M0;
        org.telegram.ui.ActionBar.e eVar = this.h;
        View fragmentView = eVar.getFragmentView();
        if (!z && fragmentView != null && (fragmentView.getParent() == null || ((View) fragmentView.getParent()).getVisibility() != 0)) {
            z = true;
        }
        boolean z2 = eVar instanceof yp3;
        byte b = 0;
        boolean i = z2 ? jq6.g() != 0 : jq6.f(eVar.getCurrentAccount()).i(this.n.a());
        t04 t04Var = this.w0;
        if (!i) {
            this.v0 = -1;
            an.r(t04Var);
            if (this.W || z) {
                this.W = false;
                if (z) {
                    if (getVisibility() != 8) {
                        setVisibility(8);
                    }
                    setTopPadding(0.0f);
                    return;
                }
                AnimatorSet animatorSet = this.f;
                if (animatorSet != null) {
                    animatorSet.cancel();
                    this.f = null;
                }
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.f = animatorSet2;
                animatorSet2.playTogether(ObjectAnimator.ofFloat(this, "topPadding", 0.0f));
                this.f.setDuration(200L);
                this.f.addListener(new gy4(this, (byte) 11));
                this.f.start();
                return;
            }
            return;
        }
        b();
        r(2);
        this.b.setImageDrawable(new fwa(getContext(), 1));
        if (z && this.V == 0.0f) {
            setTopPadding(an.N(getStyleHeight()));
        }
        if (!this.W) {
            if (!z) {
                AnimatorSet animatorSet3 = this.f;
                if (animatorSet3 != null) {
                    animatorSet3.cancel();
                    this.f = null;
                }
                AnimatorSet animatorSet4 = new AnimatorSet();
                this.f = animatorSet4;
                animatorSet4.playTogether(ObjectAnimator.ofFloat(this, "topPadding", an.N(getStyleHeight())));
                this.f.setDuration(200L);
                this.f.addListener(new gy4(this, b));
                this.f.start();
            }
            this.W = true;
            setVisibility(0);
        }
        if (!z2) {
            t04Var.run();
            f();
            return;
        }
        String M02 = oo6.M0(2131748479, null);
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < 4; i2++) {
            arrayList.addAll(jq6.f(i2).M);
        }
        if (arrayList.size() == 1) {
            iq6 iq6Var = (iq6) arrayList.get(0);
            long E0 = hh7.E0(iq6Var.h.k);
            boolean D = cm3.D(E0);
            hh7 hh7Var = iq6Var.h;
            if (D) {
                G = nee.k(wp7.w1(hh7Var.K1).b2(Long.valueOf(E0)), true);
                M0 = oo6.M0(2131753918, null);
            } else {
                TLRPC.Chat O0 = wp7.w1(hh7Var.K1).O0(Long.valueOf(-E0));
                G = O0 != null ? O0.title : "";
                M0 = oo6.M0(2131753917, null);
            }
        } else {
            G = oo6.G(arrayList.size(), "Chats", new Object[0]);
            M0 = oo6.M0(2131753916, null);
        }
        String format = String.format(M0, M02, G);
        int indexOf = format.indexOf(M02);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(format);
        int i3 = 0;
        while (i3 < 2) {
            jy4 jy4Var = this.d;
            TextView textView = i3 == 0 ? jy4Var.getTextView() : jy4Var.getNextTextView();
            if (textView != null) {
                textView.setEllipsize(TextUtils.TruncateAt.END);
            }
            i3++;
        }
        spannableStringBuilder.setSpan(new wae(an.o(), fqd.u0(fqd.n7, this.t0)), indexOf, M02.length() + indexOf, 18);
        this.d.b(spannableStringBuilder, false);
    }

    @Override // m28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        VoIPService sharedInstance;
        TLRPC.GroupCallParticipant groupCallParticipant;
        if (i == q28.M4) {
            d(false);
            return;
        }
        if (i == q28.H2) {
            e(false);
            return;
        }
        int i3 = q28.O4;
        i22 i22Var = this.n;
        if (i == i3) {
            if (i22Var != null) {
                if (i22Var.a() == ((Long) objArr[0]).longValue()) {
                    f();
                    return;
                }
                return;
            }
            return;
        }
        if (i == q28.j2 || i == q28.i2 || i == q28.h2 || i == q28.E2) {
            int i4 = this.a0;
            if (i4 == 1 || i4 == 3 || i4 == 4) {
                a(false);
            }
            g(false);
            return;
        }
        int i5 = q28.w2;
        if (i == i5 || i == q28.x2 || i == q28.G2) {
            a(false);
            if (this.a0 != 3 || (sharedInstance = VoIPService.getSharedInstance()) == null || sharedInstance.groupCall == null) {
                return;
            }
            if (i == i5) {
                sharedInstance.registerStateListener(this);
            }
            int callState = sharedInstance.getCallState();
            if (callState == 1 || callState == 2 || callState == 6 || callState == 5 || this.y == null || (groupCallParticipant = (TLRPC.GroupCallParticipant) sharedInstance.groupCall.d.f(sharedInstance.getSelfId())) == null || groupCallParticipant.can_self_unmute || !groupCallParticipant.muted || xg2.w(14, sharedInstance.getChat())) {
                return;
            }
            sharedInstance.setMicMute(true, false, false);
            long uptimeMillis = SystemClock.uptimeMillis();
            this.y.dispatchTouchEvent(MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0));
            return;
        }
        if (i == q28.D2) {
            b();
            if (this.W && this.a0 == 4) {
                vg2 groupCall = i22Var.getGroupCall();
                if (groupCall != null && this.e != null) {
                    if (groupCall.k()) {
                        this.e.b(oo6.W(4, groupCall.b.schedule_date, true), false);
                    } else {
                        TLRPC.GroupCall groupCall2 = groupCall.b;
                        int i6 = groupCall2.participants_count;
                        jy4 jy4Var = this.e;
                        boolean z = groupCall2.rtmp_stream;
                        if (i6 == 0) {
                            jy4Var.b(oo6.M0(z ? 2131742981 : 2131748253, null), false);
                        } else {
                            jy4Var.b(oo6.G(i6, z ? "ViewersWatching" : "Participants", new Object[0]), false);
                        }
                    }
                }
                o(true);
                return;
            }
            return;
        }
        if (i == q28.x1) {
            int i7 = this.a0;
            if (i7 == 1 || i7 == 3 || i7 == 4) {
                a(false);
            }
            c(false);
            return;
        }
        if (i == q28.S4) {
            q(true);
            return;
        }
        int i8 = q28.W4;
        zd1 zd1Var = this.a;
        if (i == i8) {
            if (VoIPService.getSharedInstance() == null || VoIPService.getSharedInstance().isMicMute()) {
                this.Q0 = 0.0f;
            } else {
                this.Q0 = Math.min(8500.0f, ((Float) objArr[0]).floatValue() * 4000.0f) / 8500.0f;
            }
            if (VoIPService.getSharedInstance() != null) {
                fqd.E0().a(Math.max(this.P0, this.Q0));
                zd1Var.f(Math.max(this.P0, this.Q0));
                return;
            }
            return;
        }
        if (i != q28.X4) {
            if (i == q28.g2 && this.a0 == 0) {
                invalidate();
                return;
            }
            return;
        }
        b();
        this.P0 = Math.max(0.0f, Math.min((((Float) objArr[0]).floatValue() * 15.0f) / 80.0f, 1.0f));
        if (VoIPService.getSharedInstance() == null || VoIPService.getSharedInstance().isMicMute()) {
            this.Q0 = 0.0f;
        }
        if (VoIPService.getSharedInstance() != null) {
            fqd.E0().a(Math.max(this.P0, this.Q0));
            zd1Var.f(Math.max(this.P0, this.Q0));
        }
        this.e0.invalidate();
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00f2  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void dispatchDraw(Canvas canvas) {
        float f;
        boolean z;
        float f2;
        long j;
        boolean z2;
        int i;
        float f3;
        float f4;
        boolean z3;
        float f5;
        boolean z4;
        float f6;
        float f7;
        float f8;
        float f9;
        long j2;
        float f10;
        float f11;
        oy4 oy4Var;
        hh7 hh7Var;
        if (this.r != null) {
            if (!this.U0 || getVisibility() == 0) {
                int i2 = this.a0;
                float f12 = 1.0f;
                if (i2 == 3 || i2 == 1) {
                    fqd.E0().c(this.S0);
                    this.a.h(this.S0);
                    getStyleHeight();
                    Typeface typeface = an.a;
                    r E0 = fqd.E0();
                    float measuredWidth = getMeasuredWidth();
                    float measuredHeight = getMeasuredHeight();
                    Paint paint = E0.m;
                    int i3 = 0;
                    while (true) {
                        oy4[] oy4VarArr = E0.a;
                        if (i3 >= oy4VarArr.length) {
                            break;
                        }
                        oy4 oy4Var2 = oy4VarArr[i3];
                        int i4 = oy4Var2.i;
                        if (i4 == 0) {
                            if (oy4Var2.j != fqd.v0(null, oy4Var2.m, false) || oy4Var2.k != fqd.v0(null, oy4Var2.n, false)) {
                                oy4Var2.a();
                            }
                        } else if (i4 == 1) {
                            if (oy4Var2.j != fqd.v0(null, oy4Var2.o, false) || oy4Var2.k != fqd.v0(null, oy4Var2.p, false)) {
                                oy4Var2.a();
                            }
                        } else if (i4 == 3 && (oy4Var2.j != fqd.v0(null, oy4Var2.q, false) || oy4Var2.k != fqd.v0(null, oy4Var2.r, false))) {
                            oy4Var2.a();
                        }
                        i3++;
                    }
                    boolean z5 = E0.l.size() > 0;
                    if (0.0f <= measuredHeight) {
                        oy4 oy4Var3 = E0.b;
                        if (oy4Var3 != null && (oy4Var = E0.c) != null) {
                            int i5 = oy4Var.i;
                            int i6 = oy4Var3.i;
                            if ((i6 == 1 && i5 == 0) || (i5 == 1 && i6 == 0)) {
                                z = true;
                                boolean z6 = z5;
                                if (z5) {
                                    f2 = 0.0f;
                                    j = 0;
                                } else {
                                    long elapsedRealtime = SystemClock.elapsedRealtime();
                                    f2 = 0.0f;
                                    long j3 = elapsedRealtime - E0.j;
                                    E0.j = elapsedRealtime;
                                    if (j3 > 20) {
                                        j3 = 17;
                                    }
                                    j = j3;
                                    if (j3 < 3) {
                                        z2 = false;
                                        float f13 = 0.0f;
                                        if (z2) {
                                            float f14 = E0.g;
                                            float f15 = E0.e;
                                            if (f14 != f15) {
                                                float f16 = E0.h;
                                                float f17 = (j * f16) + f15;
                                                E0.e = f17;
                                                if (f16 > 0.0f) {
                                                    if (f17 > f14) {
                                                        E0.e = f14;
                                                    }
                                                } else if (f17 < f14) {
                                                    E0.e = f14;
                                                }
                                                invalidate();
                                            }
                                            float f18 = E0.g;
                                            float f19 = E0.f;
                                            if (f18 != f19) {
                                                float f20 = E0.i;
                                                float f21 = (j * f20) + f19;
                                                E0.f = f21;
                                                if (f20 > 0.0f) {
                                                    if (f21 > f18) {
                                                        E0.f = f18;
                                                    }
                                                } else if (f21 < f18) {
                                                    E0.f = f18;
                                                }
                                                invalidate();
                                            }
                                            if (E0.c != null) {
                                                float f22 = (j / 250.0f) + E0.k;
                                                E0.k = f22;
                                                if (f22 > 1.0f) {
                                                    E0.k = 1.0f;
                                                    E0.c = null;
                                                }
                                                invalidate();
                                            }
                                        }
                                        i = 0;
                                        while (i < 2) {
                                            if (i != 0) {
                                                oy4 oy4Var4 = E0.b;
                                                if (oy4Var4 == null) {
                                                    break;
                                                }
                                                f3 = f12;
                                                float f23 = E0.c != null ? E0.k : f3;
                                                if (z2) {
                                                    f6 = 0.0f;
                                                    int i7 = (int) (measuredHeight - f2);
                                                    int i8 = (int) (measuredWidth - 0.0f);
                                                    float f24 = f13;
                                                    float f25 = E0.e;
                                                    f4 = f23;
                                                    Matrix matrix = oy4Var4.h;
                                                    z3 = z2;
                                                    int i9 = oy4Var4.i;
                                                    if (i9 == 2) {
                                                        f5 = measuredWidth;
                                                        z4 = z;
                                                    } else {
                                                        float f26 = oy4Var4.e;
                                                        if (f26 == f24 || oy4Var4.f >= f26) {
                                                            SecureRandom secureRandom = Utilities.b;
                                                            f8 = f25;
                                                            oy4Var4.e = secureRandom.nextInt(700) + 500;
                                                            oy4Var4.f = f24;
                                                            if (oy4Var4.a == -1.0f) {
                                                                z4 = z;
                                                                if (i9 == 3) {
                                                                    f5 = measuredWidth;
                                                                    f9 = 100.0f;
                                                                    oy4Var4.a = cz6.c(secureRandom.nextInt(100), 0.05f, 100.0f, -0.3f);
                                                                    oy4Var4.b = cz6.c(secureRandom.nextInt(100), 0.05f, 100.0f, 0.7f);
                                                                } else {
                                                                    f5 = measuredWidth;
                                                                    f9 = 100.0f;
                                                                    if (i9 == 0) {
                                                                        oy4Var4.a = cz6.c(secureRandom.nextInt(100), 0.2f, 100.0f, -0.3f);
                                                                        oy4Var4.b = cz6.c(secureRandom.nextInt(100), 0.3f, 100.0f, 0.7f);
                                                                    } else {
                                                                        oy4Var4.a = w50.B(secureRandom.nextInt(100), 100.0f, 0.2f, 1.1f);
                                                                        oy4Var4.b = (secureRandom.nextInt(100) * 4.0f) / 100.0f;
                                                                    }
                                                                }
                                                            } else {
                                                                f5 = measuredWidth;
                                                                z4 = z;
                                                                f9 = 100.0f;
                                                            }
                                                            oy4Var4.c = oy4Var4.a;
                                                            oy4Var4.d = oy4Var4.b;
                                                            if (i9 == 3) {
                                                                oy4Var4.a = cz6.c(secureRandom.nextInt(100), 0.05f, f9, -0.3f);
                                                                oy4Var4.b = cz6.c(secureRandom.nextInt(100), 0.05f, f9, 0.7f);
                                                            } else if (i9 == 0) {
                                                                oy4Var4.a = cz6.c(secureRandom.nextInt(100), 0.2f, f9, -0.3f);
                                                                oy4Var4.b = cz6.c(secureRandom.nextInt(100), 0.3f, f9, 0.7f);
                                                            } else {
                                                                oy4Var4.a = w50.B(secureRandom.nextInt(100), f9, 0.2f, 1.1f);
                                                                oy4Var4.b = (secureRandom.nextInt(100) * 4.0f) / f9;
                                                            }
                                                        } else {
                                                            f8 = f25;
                                                            f5 = measuredWidth;
                                                            z4 = z;
                                                        }
                                                        float f27 = j;
                                                        float f28 = (f27 * 0.02f * f8) + (f27 * f3) + oy4Var4.f;
                                                        oy4Var4.f = f28;
                                                        float f29 = oy4Var4.e;
                                                        if (f28 > f29) {
                                                            oy4Var4.f = f29;
                                                            f28 = f29;
                                                        }
                                                        float interpolation = c93.g.getInterpolation(f28 / f29);
                                                        float f30 = i8;
                                                        float f31 = oy4Var4.c;
                                                        float f32 = ((((oy4Var4.a - f31) * interpolation) + f31) * f30) - 200.0f;
                                                        float f33 = oy4Var4.d;
                                                        float f34 = ((((oy4Var4.b - f33) * interpolation) + f33) * i7) - 200.0f;
                                                        float f35 = (f30 / 400.0f) * ((i9 == 0 || i9 == 3) ? 3.0f : 1.5f);
                                                        matrix.reset();
                                                        matrix.postTranslate(f32, f34);
                                                        matrix.postScale(f35, f35, f32 + 200.0f, f34 + 200.0f);
                                                        oy4Var4.g.setLocalMatrix(matrix);
                                                    }
                                                } else {
                                                    f4 = f23;
                                                    z3 = z2;
                                                    f5 = measuredWidth;
                                                    z4 = z;
                                                    f6 = 0.0f;
                                                }
                                                E0.b.b(paint);
                                                f7 = f4;
                                            } else {
                                                oy4 oy4Var5 = E0.c;
                                                if (oy4Var5 == null) {
                                                    f3 = f12;
                                                    z3 = z2;
                                                    j2 = j;
                                                    f11 = f13;
                                                    z4 = z;
                                                    f10 = f2;
                                                    i++;
                                                    j = j2;
                                                    f2 = f10;
                                                    f12 = f3;
                                                    f13 = f11;
                                                    z2 = z3;
                                                    z = z4;
                                                } else {
                                                    f7 = f12 - E0.k;
                                                    oy4Var5.b(paint);
                                                    f3 = f12;
                                                    z3 = z2;
                                                    f5 = measuredWidth;
                                                    z4 = z;
                                                    f6 = 0.0f;
                                                }
                                            }
                                            if (i != 1) {
                                                paint.setAlpha(q28.d4);
                                            } else if (z4) {
                                                paint.setAlpha(q28.d4);
                                            } else {
                                                paint.setAlpha((int) (255.0f * f7));
                                            }
                                            if (i == 1 && z4) {
                                                E0.n.rewind();
                                                f10 = f2;
                                                float f36 = f6;
                                                float f37 = f5;
                                                E0.n.addCircle(f5 - an.M(18.0f), wr1.x(measuredHeight, f10, 2.0f, f10), jl4.h(f37, f36, 1.1f, f7), Path.Direction.CW);
                                                canvas.save();
                                                canvas.clipPath(E0.n);
                                                measuredWidth = f37;
                                                j2 = j;
                                                f11 = 0.0f;
                                                canvas.drawRoundRect(f36, f10, measuredWidth, measuredHeight, an.M(18.0f), an.M(18.0f), paint);
                                                canvas.restore();
                                            } else {
                                                j2 = j;
                                                f10 = f2;
                                                measuredWidth = f5;
                                                f11 = 0.0f;
                                                canvas.drawRoundRect(f6, f10, measuredWidth, measuredHeight, an.M(18.0f), an.M(18.0f), paint);
                                            }
                                            i++;
                                            j = j2;
                                            f2 = f10;
                                            f12 = f3;
                                            f13 = f11;
                                            z2 = z3;
                                            z = z4;
                                        }
                                    }
                                }
                                z2 = z6;
                                float f132 = 0.0f;
                                if (z2) {
                                }
                                i = 0;
                                while (i < 2) {
                                }
                            }
                        }
                        z = false;
                        boolean z62 = z5;
                        if (z5) {
                        }
                        z2 = z62;
                        float f1322 = 0.0f;
                        if (z2) {
                        }
                        i = 0;
                        while (i < 2) {
                        }
                    }
                    f = f12;
                    invalidate();
                } else {
                    f = 1.0f;
                }
                super.dispatchDraw(canvas);
                if (this.a0 == 0 && (hh7Var = MediaController.x().y0) != null) {
                    float f38 = -an.O(f);
                    float V1 = an.V1(f38, an.O(f) + getMeasuredWidth(), hh7Var.b0);
                    float measuredHeight2 = getMeasuredHeight();
                    float O = measuredHeight2 - an.O(2.0f);
                    int u0 = fqd.u0(fqd.Ql, this.t0);
                    Paint paint2 = this.T0;
                    paint2.setColor(u0);
                    canvas.drawRoundRect(f38, O, V1, measuredHeight2, an.O(f), an.O(f), paint2);
                }
                this.S0 = true;
            }
        }
    }

    public final void e(boolean z) {
        View fragmentView = this.h.getFragmentView();
        if (!z && fragmentView != null && (fragmentView.getParent() == null || ((View) fragmentView.getParent()).getVisibility() != 0)) {
            z = true;
        }
        wm6 wm6Var = wm6.Q;
        pp ppVar = this.x0;
        byte b = 6;
        if (wm6Var != null) {
            b();
            int i = this.a0;
            if (6 != i && this.f != null && !z) {
                this.A0 = true;
                return;
            }
            if (6 != i && this.W && !z) {
                AnimatorSet animatorSet = this.f;
                if (animatorSet != null) {
                    animatorSet.cancel();
                    this.f = null;
                }
                ppVar.d();
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.f = animatorSet2;
                animatorSet2.playTogether(ObjectAnimator.ofFloat(this, "topPadding", 0.0f));
                this.f.setDuration(220L);
                this.f.setInterpolator(c93.f);
                this.f.addListener(new gy4(this, b));
                this.f.start();
                return;
            }
            r(6);
            if (this.W) {
                setTopPadding(an.N(getStyleHeight()));
                setVisibility(0);
            } else {
                if (z) {
                    setTopPadding(an.N(getStyleHeight()));
                    n();
                } else {
                    AnimatorSet animatorSet3 = this.f;
                    if (animatorSet3 != null) {
                        animatorSet3.cancel();
                        this.f = null;
                    }
                    this.f = new AnimatorSet();
                    this.y0.d();
                    this.f.playTogether(ObjectAnimator.ofFloat(this, "topPadding", an.N(getStyleHeight())));
                    this.f.setDuration(220L);
                    this.f.setInterpolator(c93.f);
                    this.f.addListener(new gy4(this, (byte) 7));
                    this.f.start();
                }
                this.W = true;
                setVisibility(0);
            }
        } else {
            boolean z2 = this.W;
            if (z2 && ((z && this.a0 == -1) || this.a0 == 6)) {
                this.W = false;
                if (z) {
                    if (getVisibility() != 8) {
                        setVisibility(8);
                    }
                    setTopPadding(0.0f);
                } else {
                    AnimatorSet animatorSet4 = this.f;
                    if (animatorSet4 != null) {
                        animatorSet4.cancel();
                        this.f = null;
                    }
                    ppVar.d();
                    AnimatorSet animatorSet5 = new AnimatorSet();
                    this.f = animatorSet5;
                    animatorSet5.playTogether(ObjectAnimator.ofFloat(this, "topPadding", 0.0f));
                    this.f.setDuration(220L);
                    this.f.setInterpolator(c93.f);
                    this.f.addListener(new gy4(this, (byte) 5));
                    this.f.start();
                }
            } else if (z2 && this.a0 == -1) {
                this.W = false;
                setVisibility(8);
            }
        }
        wm6 wm6Var2 = wm6.Q;
        if (wm6Var2 == null || this.a0 != 6) {
            return;
        }
        jy4 jy4Var = this.d;
        TLRPC.GroupCall groupCall = wm6Var2.s;
        jy4Var.setText(oo6.H(',', "LiveStoryTopPanelWatching", Math.max(1, groupCall != null ? groupCall.participants_count : 0)));
    }

    public final void f() {
        int i;
        TLRPC.User user;
        int i2;
        String format;
        i22 i22Var = this.n;
        if (i22Var == null || this.d == null) {
            return;
        }
        b();
        long a = i22Var.a();
        int currentAccount = this.h.getCurrentAccount();
        ArrayList arrayList = (ArrayList) jq6.f(currentAccount).c.f(a);
        byte b = 2;
        if (!this.u0) {
            jq6 f = jq6.f(currentAccount);
            dv6 dv6Var = f.K;
            if (dv6Var.h(a) < 0) {
                dv6Var.k(a, Boolean.TRUE);
                i6d i6dVar = new i6d();
                i6dVar.peer = f.getMessagesController().n1(a);
                i6dVar.limit = 100;
                f.getConnectionsManager().sendRequest(i6dVar, new oz2(f, a, b));
            }
            this.u0 = true;
        }
        if (arrayList != null) {
            long e = aee.h(currentAccount).e();
            int currentTime = ConnectionsManager.getInstance(currentAccount).getCurrentTime();
            user = null;
            i2 = 0;
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                TLRPC.Message message = (TLRPC.Message) arrayList.get(i3);
                TLRPC.MessageMedia messageMedia = message.media;
                if (messageMedia != null && message.date + messageMedia.period > currentTime) {
                    long F1 = hh7.F1(message.from_id);
                    if (user == null && F1 != e) {
                        user = wp7.w1(currentAccount).b2(Long.valueOf(F1));
                    }
                    i2++;
                }
            }
            i = 0;
        } else {
            i = 0;
            user = null;
            i2 = 0;
        }
        if (this.v0 != i2) {
            this.v0 = i2;
            String M0 = oo6.M0(2131748479, null);
            if (i2 == 0) {
                format = M0;
            } else {
                int i4 = i2 - 1;
                if (!jq6.f(currentAccount).i(a)) {
                    int i5 = i;
                    if (i4 != 0) {
                        String k = nee.k(user, true);
                        String G = oo6.G(i4, "AndOther", new Object[i5]);
                        Object[] objArr = new Object[3];
                        objArr[i5] = M0;
                        objArr[1] = k;
                        objArr[2] = G;
                        format = String.format("%1$s - %2$s %3$s", objArr);
                    } else {
                        String k2 = nee.k(user, true);
                        Object[] objArr2 = new Object[2];
                        objArr2[i5] = M0;
                        objArr2[1] = k2;
                        format = String.format("%1$s - %2$s", objArr2);
                    }
                } else if (i4 == 0) {
                    String M02 = oo6.M0(2131752107, null);
                    Object[] objArr3 = new Object[2];
                    objArr3[i] = M0;
                    objArr3[1] = M02;
                    format = String.format("%1$s - %2$s", objArr3);
                } else if (i4 != 1 || user == null) {
                    String M03 = oo6.M0(2131752107, null);
                    int i6 = i;
                    String G2 = oo6.G(i4, "AndOther", new Object[i6]);
                    Object[] objArr4 = new Object[3];
                    objArr4[i6] = M0;
                    objArr4[1] = M03;
                    objArr4[2] = G2;
                    format = String.format("%1$s - %2$s %3$s", objArr4);
                } else {
                    Object[] objArr5 = new Object[1];
                    objArr5[i] = nee.k(user, true);
                    String a0 = oo6.a0("SharingYouAndOtherName", null, 2131744924, objArr5);
                    Object[] objArr6 = new Object[2];
                    objArr6[i] = M0;
                    objArr6[1] = a0;
                    format = String.format("%1$s - %2$s", objArr6);
                }
            }
            if (format.equals(this.b0)) {
                return;
            }
            this.b0 = format;
            int indexOf = format.indexOf(M0);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(format);
            int i7 = 0;
            while (i7 < 2) {
                jy4 jy4Var = this.d;
                TextView textView = i7 == 0 ? jy4Var.getTextView() : jy4Var.getNextTextView();
                if (textView != null) {
                    textView.setEllipsize(TextUtils.TruncateAt.END);
                }
                i7++;
            }
            if (indexOf >= 0) {
                spannableStringBuilder.setSpan(new wae(an.o(), fqd.u0(fqd.n7, this.t0)), indexOf, M0.length() + indexOf, 18);
            }
            this.d.b(spannableStringBuilder, false);
        }
    }

    public final void g(boolean z) {
        SpannableStringBuilder spannableStringBuilder;
        boolean z2 = true;
        if (this.W) {
            int i = this.a0;
            if (i == 1 || i == 3) {
                return;
            }
            if ((i == 4 || i == 5) && !j()) {
                return;
            }
        }
        hh7 hh7Var = MediaController.x().y0;
        View fragmentView = this.h.getFragmentView();
        boolean z3 = (z || fragmentView == null || (fragmentView.getParent() != null && ((View) fragmentView.getParent()).getVisibility() == 0)) ? z : true;
        boolean z4 = this.W;
        pp ppVar = this.x0;
        if (hh7Var == null || hh7Var.i1() == 0 || hh7.X4(hh7Var.k)) {
            this.U = null;
            boolean z5 = (!this.d0 || VoIPService.getSharedInstance() == null || VoIPService.getSharedInstance().isHangingUp() || VoIPService.getSharedInstance().getCallState() == 15 || um5.d()) ? false : true;
            boolean z6 = z5;
            z6 = z5;
            if (!j() && !z5) {
                i22 i22Var = this.n;
                z6 = z5;
                if (i22Var != null) {
                    z6 = z5;
                    if (!um5.d()) {
                        vg2 groupCall = i22Var.getGroupCall();
                        z6 = groupCall != null && groupCall.A();
                    }
                }
            }
            if (z6) {
                a(false);
                return;
            }
            if (!this.W) {
                setVisibility(8);
                return;
            }
            t7 t7Var = this.J;
            if (t7Var != null && t7Var.y()) {
                this.J.U(null, null);
            }
            this.W = false;
            if (z3) {
                if (getVisibility() != 8) {
                    setVisibility(8);
                }
                setTopPadding(0.0f);
                return;
            }
            AnimatorSet animatorSet = this.f;
            if (animatorSet != null) {
                animatorSet.cancel();
                this.f = null;
            }
            ppVar.d();
            AnimatorSet animatorSet2 = new AnimatorSet();
            this.f = animatorSet2;
            animatorSet2.playTogether(ObjectAnimator.ofFloat(this, "topPadding", 0.0f));
            this.f.setDuration(200L);
            ny4 ny4Var = this.s0;
            if (ny4Var != null) {
                ((zwa) ny4Var).b(true);
            }
            this.f.addListener(new gy4(this, z2 ? 1 : 0));
            this.f.start();
            return;
        }
        b();
        int i2 = this.a0;
        if (i2 != 0 && this.f != null && !z3) {
            this.B0 = true;
            return;
        }
        r(0);
        if (z3 && this.V == 0.0f) {
            setTopPadding(an.N(getStyleHeight()));
            ny4 ny4Var2 = this.s0;
            if (ny4Var2 != null) {
                ((zwa) ny4Var2).b(true);
                ((zwa) this.s0).b(false);
            }
        }
        byte b = 2;
        if (!this.W) {
            if (!z3) {
                AnimatorSet animatorSet3 = this.f;
                if (animatorSet3 != null) {
                    animatorSet3.cancel();
                    this.f = null;
                }
                ppVar.d();
                this.f = new AnimatorSet();
                ny4 ny4Var3 = this.s0;
                if (ny4Var3 != null) {
                    ((zwa) ny4Var3).b(true);
                }
                this.f.playTogether(ObjectAnimator.ofFloat(this, "topPadding", an.N(getStyleHeight())));
                this.f.setDuration(200L);
                this.f.addListener(new gy4(this, b));
                this.f.start();
            }
            this.W = true;
            setVisibility(0);
        }
        boolean G = MediaController.x().G();
        hv8 hv8Var = this.c;
        if (G) {
            hv8Var.a(false, !z3);
            this.b.setContentDescription(oo6.M0(2131754925, null));
        } else {
            hv8Var.a(true, !z3);
            this.b.setContentDescription(oo6.M0(2131754926, null));
        }
        if (this.U == hh7Var && i2 == 0) {
            return;
        }
        this.U = hh7Var;
        if (hh7.d5(hh7Var.k) || this.U.s4()) {
            this.c0 = false;
            t7 t7Var2 = this.J;
            if (t7Var2 != null) {
                t7Var2.setAlpha(1.0f);
                this.J.setEnabled(true);
            }
            this.d.setPadding(0, 0, an.M(44.0f) + this.Q, 0);
            spannableStringBuilder = new SpannableStringBuilder(jl4.r(hh7Var.A1(true), " ", hh7Var.C1(true)));
            int i3 = 0;
            while (i3 < 2) {
                jy4 jy4Var = this.d;
                TextView textView = i3 == 0 ? jy4Var.getTextView() : jy4Var.getNextTextView();
                if (textView != null) {
                    textView.setEllipsize(TextUtils.TruncateAt.MIDDLE);
                }
                i3++;
            }
            q(false);
        } else {
            this.c0 = true;
            if (this.J != null) {
                double P0 = hh7Var.P0();
                t7 t7Var3 = this.J;
                if (P0 >= 600.0d) {
                    t7Var3.setAlpha(1.0f);
                    this.J.setEnabled(true);
                    this.d.setPadding(0, 0, an.M(44.0f) + this.Q, 0);
                    q(false);
                } else {
                    t7Var3.setAlpha(0.0f);
                    this.J.setEnabled(false);
                    this.d.setPadding(0, 0, this.Q, 0);
                }
            } else {
                this.d.setPadding(0, 0, this.Q, 0);
            }
            spannableStringBuilder = new SpannableStringBuilder(jl4.r(hh7Var.A1(true), " - ", hh7Var.C1(true)));
            int i4 = 0;
            while (i4 < 2) {
                jy4 jy4Var2 = this.d;
                TextView textView2 = i4 == 0 ? jy4Var2.getTextView() : jy4Var2.getNextTextView();
                if (textView2 != null) {
                    textView2.setEllipsize(TextUtils.TruncateAt.END);
                }
                i4++;
            }
        }
        spannableStringBuilder.setSpan(new wae(an.o(), fqd.u0(fqd.n7, this.t0)), 0, hh7Var.A1(true).length(), 18);
        this.d.b(spannableStringBuilder, !z3 && z4 && this.c0);
    }

    public zd1 getCapsuleBlobDrawable() {
        return this.a;
    }

    public int getCurrentStyle() {
        return this.a0;
    }

    public int getStyleHeight() {
        return this.a0 == 4 ? 48 : 36;
    }

    public float getTopPadding() {
        return this.V;
    }

    public final void h() {
        if (this.J != null) {
            return;
        }
        Context context = getContext();
        int i = fqd.d5;
        bqd bqdVar = this.t0;
        t7 t7Var = new t7(context, null, 0, fqd.u0(i, bqdVar), false, this.t0);
        this.J = t7Var;
        if (t7Var.getIconView() != null) {
            hrd.s(this.J.getIconView(), i, bqdVar, PorterDuff.Mode.SRC_IN);
        }
        this.J.setAdditionalYOffset(an.M(30.0f));
        this.J.setLongClickEnabled(false);
        this.J.setVisibility(8);
        this.J.setTag(null);
        this.J.setShowSubmenuByMove(false);
        this.J.setContentDescription(oo6.M0(2131754800, null));
        this.J.setDelegate(new cy4(this));
        t7 t7Var2 = this.J;
        d7b d7bVar = new d7b();
        this.K = d7bVar;
        t7Var2.setIcon(d7bVar);
        float[] fArr = {1.0f, 1.5f, 2.0f};
        x7 x7Var = new x7(getContext(), bqdVar);
        this.L = x7Var;
        x7Var.setRoundRadiusDp(6.0f);
        this.L.setDrawShadow(true);
        this.L.setOnValueChange(new gc2(this, (byte) 29));
        r7 A = this.J.A(0, R.drawable.msg_speed_slow, oo6.M0(2131744719, null));
        r7[] r7VarArr = this.M;
        r7VarArr[0] = A;
        r7VarArr[1] = this.J.A(1, R.drawable.msg_speed_normal, oo6.M0(2131744720, null));
        r7VarArr[2] = this.J.A(2, R.drawable.msg_speed_medium, oo6.M0(2131744721, null));
        r7VarArr[3] = this.J.A(3, R.drawable.msg_speed_fast, oo6.M0(2131744723, null));
        byte b = 4;
        r7VarArr[4] = this.J.A(4, R.drawable.msg_speed_veryfast, oo6.M0(2131744717, null));
        r7VarArr[5] = this.J.A(5, R.drawable.msg_speed_superfast, oo6.M0(2131744718, null));
        if (an.p >= 3.0f) {
            this.J.setPadding(0, 1, 0, 0);
        }
        this.J.setAdditionalXOffset(an.M(8.0f));
        addView(this.J, hyg.d(36, 36.0f, 53, 0.0f, 0.0f, 36.0f, 0.0f));
        this.J.setOnClickListener(new pk3(this, fArr, (byte) 14));
        this.J.setOnLongClickListener(new yu(this, b));
        q(false);
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        int i = this.a0;
        if ((i == 3 || i == 1) && getParent() != null) {
            ((View) getParent()).invalidate();
        }
    }

    public final void k(iq6 iq6Var) {
        if (iq6Var != null) {
            org.telegram.ui.ActionBar.e eVar = this.h;
            if (eVar.getParentActivity() instanceof LaunchActivity) {
                LaunchActivity launchActivity = (LaunchActivity) eVar.getParentActivity();
                launchActivity.P0(iq6Var.h.K1);
                vp6 vp6Var = new vp6(2);
                vp6Var.O0(iq6Var.h);
                vp6Var.P0 = new d32((Object) iq6Var, hh7.E0(iq6Var.h.k), (byte) 6);
                launchActivity.u0(vp6Var);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x003a, code lost:
    
        if (r13 < r12) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x008d, code lost:
    
        r3 = org.telegram.messenger.beta.R.raw.speed_slow;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x008b, code lost:
    
        if (r13 < 1.0f) goto L30;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void l(float f, float f2, boolean z) {
        String a0;
        if (i(f, f2)) {
            return;
        }
        float abs = Math.abs(f2 - 1.0f);
        int i = R.raw.speed_fast;
        if (abs < 0.05f) {
            if (f < f2) {
                return;
            }
            a0 = oo6.M0(2131753855, null);
            if (Math.abs(f - 2.0f) < 0.05f) {
                i = R.raw.speed_2to1;
            }
        } else if (z && i(f2, 1.5f) && i(f, 1.0f)) {
            a0 = oo6.a0("AudioSpeedCustom", null, 2131753857, d7b.a(f2));
            i = R.raw.speed_1to15;
        } else if (z && i(f2, 2.0f) && i(f, 1.5f)) {
            a0 = oo6.M0(2131753856, null);
            i = R.raw.speed_15to2;
        } else {
            a0 = oo6.a0("AudioSpeedCustom", null, 2131753857, d7b.a(f2));
        }
        w51.b0(this.h).Q(i, 36, a0).j();
    }

    public final void m() {
        e4f e4fVar = this.O0;
        if (e4fVar != null) {
            e4fVar.a();
            this.O0 = null;
        }
        for (int i = 0; i < 4; i++) {
            n28[] n28VarArr = this.N0;
            n28 n28Var = n28VarArr[i];
            if (n28Var != null) {
                n28Var.a();
                n28VarArr[i] = null;
            }
        }
    }

    public final void n() {
        ch1 ch1Var = this.R;
        if (ch1Var == null || ch1Var.g < 1.0f) {
            this.R0 = true;
        } else {
            this.R0 = false;
            an.i3(new fy4(this, (byte) 0), 150L);
        }
    }

    public final void o(boolean z) {
        vg2 vg2Var;
        int i;
        TLRPC.User user;
        ValueAnimator valueAnimator;
        b();
        if (!z && (valueAnimator = this.e0.a.f) != null) {
            valueAnimator.cancel();
            this.e0.a.f = null;
        }
        af0 af0Var = this.e0.a;
        if (af0Var.f != null) {
            af0Var.g = true;
            return;
        }
        int i2 = this.a0;
        int i3 = this.q0;
        i22 i22Var = this.n;
        if (i2 == 4) {
            if (i22Var != null) {
                vg2Var = i22Var.getGroupCall();
                i3 = this.h.getCurrentAccount();
            } else {
                vg2Var = null;
            }
            i = i3;
            user = null;
        } else if (VoIPService.getSharedInstance() != null) {
            vg2Var = VoIPService.getSharedInstance().groupCall;
            user = i22Var != null ? null : VoIPService.getSharedInstance().getUser();
            i = VoIPService.getSharedInstance().getAccount();
        } else {
            vg2Var = null;
            i = i3;
            user = null;
        }
        if (vg2Var != null) {
            ArrayList arrayList = vg2Var.e;
            int size = arrayList.size();
            for (int i4 = 0; i4 < 3; i4++) {
                bf0 bf0Var = this.e0;
                if (i4 < size) {
                    bf0Var.b(i4, i, (TLObject) arrayList.get(i4));
                } else {
                    bf0Var.b(i4, i, null);
                }
            }
        } else if (user != null) {
            this.e0.b(0, i, user);
            for (int i5 = 1; i5 < 3; i5++) {
                this.e0.b(i5, i, null);
            }
        } else {
            for (int i6 = 0; i6 < 3; i6++) {
                this.e0.b(i6, i, null);
            }
        }
        this.e0.a(z);
        if (this.a0 != 4 || vg2Var == null) {
            return;
        }
        int min = vg2Var.b.rtmp_stream ? 0 : Math.min(3, vg2Var.e.size());
        int i7 = (min == 0 ? 10 : wr1.i(min, 1, 24, 52)) + 3;
        jy4 jy4Var = this.d;
        if (z) {
            int i8 = ((FrameLayout.LayoutParams) jy4Var.getLayoutParams()).leftMargin;
            if (an.M(i7) != i8) {
                float translationX = (this.d.getTranslationX() + i8) - an.M(r2);
                this.d.setTranslationX(translationX);
                this.e.setTranslationX(translationX);
                ViewPropertyAnimator duration = this.d.animate().translationX(0.0f).setDuration(220L);
                c93 c93Var = c93.f;
                duration.setInterpolator(c93Var);
                this.e.animate().translationX(0.0f).setDuration(220L).setInterpolator(c93Var);
            }
        } else {
            jy4Var.animate().cancel();
            this.e.animate().cancel();
            this.d.setTranslationX(0.0f);
            this.e.setTranslationX(0.0f);
        }
        float f = i7;
        this.d.setLayoutParams(hyg.d(-1, 20.0f, 51, f, 5.0f, vg2Var.k() ? 90 : 36, 0.0f));
        this.e.setLayoutParams(hyg.d(-1, 20.0f, 51, f, 25.0f, vg2Var.k() ? 90 : 36, 0.0f));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        m();
        if (this.r0) {
            e4f e4fVar = new e4f(q28.e(), this);
            e4fVar.b(q28.M4);
            e4fVar.b(q28.O4);
            this.O0 = e4fVar;
            d(true);
        } else {
            for (int i = 0; i < 4; i++) {
                e4f e4fVar2 = new e4f(q28.f(i), this);
                e4fVar2.b(q28.h2);
                e4fVar2.b(q28.i2);
                e4fVar2.b(q28.j2);
                e4fVar2.b(q28.x2);
                e4fVar2.b(q28.D2);
                e4fVar2.b(q28.x1);
                e4fVar2.b(q28.H2);
                e4fVar2.b(q28.g2);
                this.N0[i] = e4fVar2;
                GroupCallMessagesController.getInstance(i).subscribeToCallMessages(0L, this);
            }
            e4f e4fVar3 = new e4f(q28.e(), this);
            e4fVar3.b(q28.S4);
            e4fVar3.b(q28.w2);
            e4fVar3.b(q28.E2);
            e4fVar3.b(q28.X4);
            e4fVar3.b(q28.W4);
            e4fVar3.b(q28.G2);
            this.O0 = e4fVar3;
            if (wm6.Q != null) {
                e(true);
            } else if (VoIPService.getSharedInstance() == null || VoIPService.getSharedInstance().isHangingUp() || VoIPService.getSharedInstance().getCallState() == 15 || um5.d()) {
                i22 i22Var = this.n;
                if (i22Var != null && this.h.getSendMessagesHelper().A(i22Var.a()) != null && !j()) {
                    c(true);
                } else if (i22Var == null || i22Var.getGroupCall() == null || !i22Var.getGroupCall().A() || um5.d() || j()) {
                    a(true);
                    g(true);
                    q(false);
                } else {
                    a(true);
                }
            } else {
                a(true);
            }
        }
        int i2 = this.a0;
        if (i2 == 3 || i2 == 1) {
            ArrayList arrayList = fqd.E0().l;
            if (!arrayList.contains(this)) {
                arrayList.add(this);
            }
            zd1 zd1Var = this.a;
            if (!zd1Var.u) {
                zd1Var.u = true;
                zd1Var.t = SystemClock.elapsedRealtime();
                pl2.e().a(60, zd1Var.F);
            }
            if (VoIPService.getSharedInstance() != null) {
                VoIPService.getSharedInstance().registerStateListener(this);
            }
            boolean z = VoIPService.getSharedInstance() != null && VoIPService.getSharedInstance().isMicMute();
            if (this.S != z && this.y != null) {
                this.S = z;
                this.H.L(z ? 15 : 29);
                qi9 qi9Var = this.H;
                qi9Var.J(qi9Var.f - 1, false, true);
                this.y.invalidate();
            }
        } else if (i2 == 4 && !this.o0) {
            this.o0 = true;
            this.p0.run();
        }
        if (this.W && this.V == 0.0f) {
            setTopPadding(an.N(getStyleHeight()));
        }
        this.P0 = 0.0f;
        this.Q0 = 0.0f;
    }

    @Override // org.telegram.messenger.voip.VoIPService.StateListener
    public final void onAudioSettingsChanged() {
        boolean z = VoIPService.getSharedInstance() != null && VoIPService.getSharedInstance().isMicMute();
        boolean z2 = this.S;
        zd1 zd1Var = this.a;
        if (z2 != z) {
            this.S = z;
            this.H.L(z ? 15 : 29);
            qi9 qi9Var = this.H;
            qi9Var.J(qi9Var.f - 1, false, true);
            this.y.invalidate();
            fqd.E0().c(this.W);
            zd1Var.h(this.W);
        }
        if (this.S) {
            this.Q0 = 0.0f;
            fqd.E0().a(0.0f);
            zd1Var.f(0.0f);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        AnimatorSet animatorSet = this.f;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.f = null;
        }
        if (this.o0) {
            an.r(this.p0);
            this.o0 = false;
        }
        this.W = false;
        this.x0.e();
        this.V = 0.0f;
        m();
        if (!this.r0) {
            for (int i = 0; i < 4; i++) {
                GroupCallMessagesController.getInstance(i).unsubscribeFromCallMessages(0L, this);
            }
        }
        int i2 = this.a0;
        if (i2 == 3 || i2 == 1) {
            r E0 = fqd.E0();
            ArrayList arrayList = E0.l;
            arrayList.remove(this);
            if (arrayList.isEmpty()) {
                E0.d = E0.b;
                E0.b = null;
                E0.c = null;
            }
            zd1 zd1Var = this.a;
            if (zd1Var.u) {
                zd1Var.u = false;
                pl2.e().h(zd1Var.F);
            }
        }
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().unregisterStateListener(this);
        }
        this.S0 = false;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, an.N(getStyleHeight()));
    }

    @Override // org.telegram.messenger.voip.GroupCallMessagesController.CallMessageListener
    public final void onNewGroupCallMessage(long j, GroupCallMessage groupCallMessage) {
        if (this.s != null) {
            int i = this.a0;
            if ((i == 1 || i == 3) && VoIPService.getSharedInstance() != null && VoIPService.getSharedInstance().getGroupCallID() == j) {
                this.Y0++;
                if (groupCallMessage.isOut()) {
                    return;
                }
                this.X0.c(new my4(this.s, groupCallMessage), true);
            }
        }
    }

    @Override // org.telegram.messenger.voip.GroupCallMessagesController.CallMessageListener
    public final void onPopGroupCallMessage() {
        int i = this.Y0;
        if (i > 0) {
            int i2 = i - 1;
            this.Y0 = i2;
            if (i2 == 0) {
                this.X0.c(null, true);
            }
        }
    }

    @Override // org.telegram.messenger.voip.VoIPService.StateListener
    public final void onStateChanged(int i) {
        p();
    }

    public final void p() {
        vg2 vg2Var;
        b();
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            int i = this.a0;
            if (i == 1 || i == 3) {
                int callState = sharedInstance.getCallState();
                if (!sharedInstance.isSwitchingStream() && (callState == 1 || callState == 2 || callState == 6 || callState == 5)) {
                    this.d.b(oo6.M0(2131742837, null), false);
                    return;
                }
                if (sharedInstance.isConference() && (vg2Var = sharedInstance.groupCall) != null) {
                    if (vg2Var.e.size() <= 1) {
                        this.d.b(oo6.M0(2131751746, null), false);
                        return;
                    }
                    StringBuilder sb = new StringBuilder();
                    for (int i2 = 0; i2 < Math.min(3, sharedInstance.groupCall.e.size()); i2++) {
                        if (i2 > 0) {
                            sb.append(", ");
                        }
                        sb.append(cm3.r(sharedInstance.getAccount(), cm3.n(((TLRPC.GroupCallParticipant) sharedInstance.groupCall.e.get(i2)).peer)));
                    }
                    if (sharedInstance.groupCall.e.size() > 3) {
                        sb.append(" ");
                        sb.append(oo6.G(sharedInstance.groupCall.e.size() - 3, "AndOther", new Object[0]));
                    }
                    this.d.b(sb.toString(), false);
                    return;
                }
                TLRPC.Chat chat = sharedInstance.getChat();
                i22 i22Var = this.n;
                if (chat == null) {
                    if (sharedInstance.getUser() != null) {
                        TLRPC.User user = sharedInstance.getUser();
                        if (i22Var == null || i22Var.j() == null || i22Var.j().id != user.id) {
                            this.d.setText(a03.m(0, user.first_name, user.last_name));
                            return;
                        } else {
                            this.d.setText(oo6.M0(2131745607, null));
                            return;
                        }
                    }
                    return;
                }
                if (!TextUtils.isEmpty(sharedInstance.groupCall.b.title)) {
                    this.d.b(sharedInstance.groupCall.b.title, false);
                    return;
                }
                if (i22Var == null || i22Var.e() == null || i22Var.e().id != sharedInstance.getChat().id) {
                    this.d.b(sharedInstance.getChat().title, false);
                    return;
                }
                TLRPC.Chat e = i22Var.e();
                if (VoIPService.hasRtmpStream()) {
                    this.d.b(oo6.M0(2131742893, null), false);
                    return;
                }
                boolean W = xg2.W(e);
                jy4 jy4Var = this.d;
                if (W) {
                    jy4Var.b(oo6.M0(2131742893, null), false);
                } else {
                    jy4Var.b(oo6.M0(2131742752, null), false);
                }
            }
        }
    }

    public final void q(boolean z) {
        if (this.K == null) {
            return;
        }
        float y = MediaController.x().y(this.c0);
        this.K.b(z, y);
        updateColors();
        boolean z2 = this.D0;
        int i = 0;
        this.D0 = false;
        while (true) {
            r7[] r7VarArr = this.M;
            if (i >= r7VarArr.length) {
                this.L.e(z, y);
                return;
            }
            bqd bqdVar = this.t0;
            if (z2 || Math.abs(y - Z0[i]) >= 0.05f) {
                r7 r7Var = r7VarArr[i];
                int i2 = fqd.y8;
                r7Var.a(fqd.u0(i2, bqdVar), fqd.u0(i2, bqdVar));
            } else {
                r7 r7Var2 = r7VarArr[i];
                int i3 = fqd.zi;
                r7Var2.a(fqd.u0(i3, bqdVar), fqd.u0(i3, bqdVar));
            }
            i++;
        }
    }

    public final void r(int i) {
        jy4 jy4Var;
        jy4 jy4Var2;
        jy4 jy4Var3;
        jy4 jy4Var4;
        if (this.a0 == i) {
            return;
        }
        b();
        int i2 = this.a0;
        zd1 zd1Var = this.a;
        int i3 = 0;
        if (i2 == 3 || i2 == 1) {
            r E0 = fqd.E0();
            ArrayList arrayList = E0.l;
            arrayList.remove(this);
            if (arrayList.isEmpty()) {
                E0.d = E0.b;
                E0.b = null;
                E0.c = null;
            }
            if (zd1Var.u) {
                zd1Var.u = false;
                pl2.e().h(zd1Var.F);
            }
            if (VoIPService.getSharedInstance() != null) {
                VoIPService.getSharedInstance().unregisterStateListener(this);
            }
            jr9 jr9Var = this.X0;
            if (jr9Var != null) {
                jr9Var.c(null, true);
            }
        }
        this.a0 = i;
        this.r.setWillNotDraw(i != 4);
        if (i != 4) {
            this.k0 = false;
        }
        bf0 bf0Var = this.e0;
        if (bf0Var != null) {
            bf0Var.setStyle(this.a0);
            this.e0.setLayoutParams(hyg.e(q28.s1, getStyleHeight(), 51));
        }
        this.r.setLayoutParams(hyg.d(-1, getStyleHeight(), 51, 0.0f, 0.0f, 0.0f, 0.0f));
        float f = this.V;
        if (f > 0.0f && f != an.N(getStyleHeight())) {
            setTopPadding(an.N(getStyleHeight()));
        }
        bqd bqdVar = this.t0;
        if (i != 6) {
            if (i == 5) {
                this.w.setBackground(fqd.L0(false));
                this.r.setBackgroundColor(0);
                this.r.setTag(Integer.valueOf(fqd.p7));
                int i4 = 0;
                while (true) {
                    jy4Var4 = this.d;
                    if (i4 >= 2) {
                        break;
                    }
                    TextView textView = i4 == 0 ? jy4Var4.getTextView() : jy4Var4.getNextTextView();
                    if (textView != null) {
                        textView.setGravity(19);
                        hrd.X(textView, fqd.o7, bqdVar);
                        textView.setTypeface(Typeface.DEFAULT);
                        textView.setTextSize(1, 15.0f);
                    }
                    i4++;
                }
                jy4Var4.setTag(Integer.valueOf(fqd.o7));
                this.e.setVisibility(8);
                this.P.setVisibility(8);
                this.I.setVisibility(8);
                this.b.setVisibility(8);
                this.y.setVisibility(8);
                this.e0.setVisibility(8);
                this.x.setVisibility(0);
                this.x.d();
                this.I.setContentDescription(oo6.M0(2131754896, null));
                t7 t7Var = this.J;
                if (t7Var != null) {
                    t7Var.setVisibility(8);
                    this.J.setTag(null);
                }
                this.d.setLayoutParams(hyg.d(-1, 36.0f, 51, 35.0f, 0.0f, 36.0f, 0.0f));
                return;
            }
            if (i == 0 || i == 2) {
                this.w.setBackground(fqd.L0(false));
                this.r.setBackgroundColor(0);
                this.r.setTag(Integer.valueOf(fqd.p7));
                this.e.setVisibility(8);
                this.P.setVisibility(8);
                this.I.setVisibility(0);
                this.b.setVisibility(0);
                this.y.setVisibility(8);
                this.x.setVisibility(8);
                this.x.i();
                this.e0.setVisibility(8);
                int i5 = 0;
                while (true) {
                    jy4Var = this.d;
                    if (i5 >= 2) {
                        break;
                    }
                    TextView textView2 = i5 == 0 ? jy4Var.getTextView() : jy4Var.getNextTextView();
                    if (textView2 != null) {
                        textView2.setGravity(19);
                        hrd.X(textView2, fqd.o7, bqdVar);
                        textView2.setTypeface(Typeface.DEFAULT);
                        textView2.setTextSize(1, 15.0f);
                    }
                    i5++;
                }
                jy4Var.setTag(Integer.valueOf(fqd.o7));
                ImageView imageView = this.b;
                if (i == 6) {
                    imageView.setLayoutParams(hyg.d(36, 36.0f, 51, 8.0f, 0.0f, 0.0f, 0.0f));
                    this.d.setLayoutParams(hyg.d(-1, 36.0f, 51, 51.0f, 0.0f, 36.0f, 0.0f));
                    this.I.setVisibility(8);
                    return;
                } else {
                    if (i != 0) {
                        imageView.setLayoutParams(hyg.d(36, 36.0f, 51, 8.0f, 0.0f, 0.0f, 0.0f));
                        this.d.setLayoutParams(hyg.d(-1, 36.0f, 51, 51.0f, 0.0f, 36.0f, 0.0f));
                        this.I.setContentDescription(oo6.M0(2131754750, null));
                        return;
                    }
                    imageView.setLayoutParams(hyg.d(36, 36.0f, 51, 3.0f, 0.0f, 0.0f, 0.0f));
                    this.d.setLayoutParams(hyg.d(-1, 36.0f, 51, 37.0f, 0.0f, 36.0f, 0.0f));
                    h();
                    t7 t7Var2 = this.J;
                    if (t7Var2 != null) {
                        t7Var2.setVisibility(0);
                        this.J.setTag(1);
                    }
                    this.I.setContentDescription(oo6.M0(2131754896, null));
                    return;
                }
            }
            if (i == 4) {
                this.w.setBackground(fqd.L0(false));
                this.r.setBackgroundColor(0);
                this.r.setTag(Integer.valueOf(fqd.p7));
                this.y.setVisibility(8);
                this.e.setVisibility(0);
                int i6 = 0;
                while (true) {
                    jy4Var3 = this.d;
                    if (i6 >= 2) {
                        break;
                    }
                    TextView textView3 = i6 == 0 ? jy4Var3.getTextView() : jy4Var3.getNextTextView();
                    if (textView3 != null) {
                        textView3.setGravity(51);
                        hrd.X(textView3, fqd.n7, bqdVar);
                        textView3.setTypeface(an.o());
                        textView3.setTextSize(1, 15.0f);
                    }
                    i6++;
                }
                jy4Var3.setTag(Integer.valueOf(fqd.n7));
                this.d.setPadding(0, 0, this.Q, 0);
                this.x.setVisibility(8);
                this.x.i();
                i22 i22Var = this.n;
                this.e0.setVisibility(!((i22Var == null || i22Var.getGroupCall() == null || i22Var.getGroupCall().b == null || !i22Var.getGroupCall().b.rtmp_stream) ? false : true) ? 0 : 8);
                if (this.e0.getVisibility() != 8) {
                    o(false);
                } else {
                    this.d.setTranslationX(-an.M(36.0f));
                    this.e.setTranslationX(-an.M(36.0f));
                }
                this.I.setVisibility(8);
                this.b.setVisibility(8);
                t7 t7Var3 = this.J;
                if (t7Var3 != null) {
                    t7Var3.setVisibility(8);
                    this.J.setTag(null);
                    return;
                }
                return;
            }
            if (i == 1 || i == 3) {
                this.w.setBackground(null);
                p();
                boolean hasRtmpStream = VoIPService.hasRtmpStream();
                this.e0.setVisibility(!hasRtmpStream ? 0 : 8);
                if (i == 3 && VoIPService.getSharedInstance() != null) {
                    VoIPService.getSharedInstance().registerStateListener(this);
                }
                if (this.e0.getVisibility() != 8) {
                    o(false);
                } else {
                    this.d.setTranslationX(0.0f);
                    this.e.setTranslationX(0.0f);
                }
                this.y.setVisibility(!hasRtmpStream ? 0 : 8);
                boolean z = VoIPService.getSharedInstance() != null && VoIPService.getSharedInstance().isMicMute();
                this.S = z;
                this.H.L(z ? 15 : 29);
                qi9 qi9Var = this.H;
                qi9Var.J(qi9Var.f - 1, false, true);
                this.y.invalidate();
                this.r.setBackground(null);
                this.r.setBackgroundColor(0);
                this.x.setVisibility(8);
                this.x.i();
                ArrayList arrayList2 = fqd.E0().l;
                if (!arrayList2.contains(this)) {
                    arrayList2.add(this);
                }
                if (!zd1Var.u) {
                    zd1Var.u = true;
                    zd1Var.t = SystemClock.elapsedRealtime();
                    pl2.e().a(60, zd1Var.F);
                }
                invalidate();
                int i7 = 0;
                while (true) {
                    jy4Var2 = this.d;
                    if (i7 >= 2) {
                        break;
                    }
                    TextView textView4 = i7 == 0 ? jy4Var2.getTextView() : jy4Var2.getNextTextView();
                    if (textView4 != null) {
                        textView4.setGravity(19);
                        hrd.X(textView4, fqd.u7, bqdVar);
                        textView4.setTypeface(an.o());
                        textView4.setTextSize(1, 14.0f);
                    }
                    i7++;
                }
                jy4Var2.setTag(Integer.valueOf(fqd.u7));
                this.I.setVisibility(8);
                this.b.setVisibility(8);
                this.e.setVisibility(8);
                this.P.setVisibility(8);
                this.d.setLayoutParams(hyg.d(-2, -2.0f, 17, 0.0f, 0.0f, 0.0f, 0.0f));
                this.d.setPadding(an.M(88.0f), 0, an.M(88.0f) + this.Q, 0);
                t7 t7Var4 = this.J;
                if (t7Var4 != null) {
                    t7Var4.setVisibility(8);
                    this.J.setTag(null);
                    return;
                }
                return;
            }
            return;
        }
        this.w.setBackground(fqd.L0(false));
        this.r.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{fqd.u0(fqd.Wk, bqdVar), fqd.u0(fqd.Xk, bqdVar)}));
        this.r.setTag(null);
        this.e.setVisibility(8);
        this.P.setVisibility(8);
        this.I.setVisibility(8);
        this.b.setVisibility(8);
        this.y.setVisibility(8);
        this.x.setVisibility(8);
        this.x.i();
        this.e0.setVisibility(8);
        this.d.setTag(Integer.valueOf(fqd.u7));
        while (true) {
            jy4 jy4Var5 = this.d;
            if (i3 >= 2) {
                jy4Var5.setLayoutParams(hyg.d(-2, -2.0f, 17, 0.0f, -1.0f, 0.0f, 0.0f));
                return;
            }
            TextView textView5 = i3 == 0 ? jy4Var5.getTextView() : jy4Var5.getNextTextView();
            if (textView5 != null) {
                textView5.setGravity(19);
                hrd.X(textView5, fqd.u7, bqdVar);
                textView5.setTypeface(an.o());
                textView5.setTextSize(1, 15.0f);
            }
            i3++;
        }
    }

    public void setDelegate(ny4 ny4Var) {
        this.s0 = ny4Var;
    }

    public void setDrawOverlay(boolean z) {
        this.U0 = z;
    }

    public void setLeftMargin(float f) {
        if (this.r == null) {
            this.W0 = f;
            return;
        }
        ImageView imageView = this.b;
        if (imageView != null) {
            imageView.setTranslationX(f);
        }
        ti9 ti9Var = this.x;
        if (ti9Var != null) {
            ti9Var.setTranslationX(f);
        }
        jy4 jy4Var = this.d;
        if (jy4Var != null) {
            jy4Var.setTranslationX(f);
        }
        jy4 jy4Var2 = this.e;
        if (jy4Var2 != null) {
            jy4Var2.setTranslationX(f);
        }
        bf0 bf0Var = this.e0;
        if (bf0Var != null) {
            bf0Var.setTranslationX(f);
        }
    }

    public void setSpeedHintViewParent(ViewGroup viewGroup) {
        this.F0 = viewGroup;
    }

    public void setSupportsCalls(boolean z) {
        this.d0 = z;
    }

    public void setTopPadding(float f) {
        this.V = f;
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        setTopPadding(this.V);
        if (i == 8) {
            this.S0 = false;
        }
    }

    @Override // ypd
    public final void updateColors() {
        wae[] waeVarArr;
        zd1 zd1Var = this.a;
        int i = zd1Var.A;
        if (i >= 0) {
            zd1Var.E = 1.0f;
            zd1Var.a(zd1.e(i));
        }
        int i2 = !i(MediaController.x().y(this.c0), 1.0f) ? fqd.zi : fqd.r7;
        bqd bqdVar = this.t0;
        int u0 = fqd.u0(i2, bqdVar);
        d7b d7bVar = this.K;
        if (d7bVar != null) {
            d7bVar.a.u(u0);
            Paint paint = d7bVar.b;
            if (paint != null) {
                paint.setColor(u0);
            }
        }
        t7 t7Var = this.J;
        if (t7Var != null) {
            Drawable background = t7Var.getBackground();
            if (background == null || background != this.H0) {
                t7 t7Var2 = this.J;
                f3a d0 = fqd.d0(436207615 & u0, 1, an.M(14.0f));
                this.H0 = d0;
                t7Var2.setBackground(d0);
                this.M0 = u0;
            } else if (u0 != this.M0) {
                this.M0 = u0;
                fqd.G1(background, u0 & 436207615, true);
            }
        }
        if (this.b != null) {
            int u02 = fqd.u0(fqd.q7, bqdVar);
            if (this.I0 == null || u02 != this.K0) {
                ImageView imageView = this.b;
                this.K0 = u02;
                PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(u02, PorterDuff.Mode.MULTIPLY);
                this.I0 = porterDuffColorFilter;
                imageView.setColorFilter(porterDuffColorFilter);
            }
        }
        if (this.I != null) {
            int u03 = fqd.u0(fqd.r7, bqdVar);
            if (this.J0 == null || u03 != this.L0) {
                ImageView imageView2 = this.I;
                this.L0 = u03;
                PorterDuffColorFilter porterDuffColorFilter2 = new PorterDuffColorFilter(u03, PorterDuff.Mode.MULTIPLY);
                this.J0 = porterDuffColorFilter2;
                imageView2.setColorFilter(porterDuffColorFilter2);
            }
        }
        if (this.e != null) {
            int i3 = 0;
            while (i3 < 2) {
                jy4 jy4Var = this.e;
                TextView textView = i3 == 0 ? jy4Var.getTextView() : jy4Var.getNextTextView();
                if (textView != null) {
                    textView.setTextColor(fqd.u0(fqd.r7, bqdVar));
                }
                i3++;
            }
        }
        jy4 jy4Var2 = this.d;
        if (jy4Var2 != null) {
            Object tag = jy4Var2.getTag();
            if (tag instanceof Integer) {
                int intValue = ((Integer) tag).intValue();
                int i4 = 0;
                while (i4 < 2) {
                    jy4 jy4Var3 = this.d;
                    TextView textView2 = i4 == 0 ? jy4Var3.getTextView() : jy4Var3.getNextTextView();
                    if (textView2 != null) {
                        textView2.setTextColor(fqd.u0(intValue, bqdVar));
                        CharSequence text = textView2.getText();
                        if ((text instanceof Spanned) && (waeVarArr = (wae[]) ((Spanned) text).getSpans(0, text.length(), wae.class)) != null) {
                            for (wae waeVar : waeVarArr) {
                                waeVar.b = fqd.u0(fqd.n7, bqdVar);
                            }
                        }
                    }
                    i4++;
                }
            }
        }
    }

    @Override // org.telegram.messenger.voip.VoIPService.StateListener
    public final void onCameraFirstFrameAvailable() {
    }

    @Override // ypd
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override // org.telegram.messenger.voip.VoIPService.StateListener
    public final void onCameraSwitch(boolean z) {
    }

    @Override // org.telegram.messenger.voip.VoIPService.StateListener
    public final void onScreenOnChange(boolean z) {
    }

    @Override // org.telegram.messenger.voip.VoIPService.StateListener
    public final void onSignalBarsCountChanged(int i) {
    }

    @Override // org.telegram.messenger.voip.VoIPService.StateListener
    public final void onVideoAvailableChange(boolean z) {
    }

    @Override // org.telegram.messenger.voip.VoIPService.StateListener
    public final void onMediaStateUpdated(int i, int i2) {
    }

    public FragmentContextView(Context context, yp3 yp3Var, boolean z) {
        this(context, yp3Var, null, z, null);
    }
}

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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public class FragmentContextView extends FrameLayout implements ut7, VoIPService.StateListener, GroupCallMessagesController.CallMessageListener, kvb {
    public static final float[] W0 = {0.5f, 1.0f, 1.2f, 1.5f, 1.7f, 2.0f};
    public boolean A0;
    public uk5 B0;
    public ViewGroup C0;
    public long D0;
    public d99 E;
    public kg0 E0;
    public ImageView F;
    public PorterDuffColorFilter F0;
    public t7 G;
    public PorterDuffColorFilter G0;
    public mwa H;
    public int H0;
    public x7 I;
    public int I0;
    public final r7[] J;
    public int J0;
    public FrameLayout K;
    public final vt7[] K0;
    public ImageView L;
    public zfa L0;
    public iy0 M;
    public float M0;
    public int N;
    public float N0;
    public mf1 O;
    public boolean O0;
    public boolean P;
    public boolean P0;
    public int Q;
    public final Paint Q0;
    public k97 R;
    public boolean R0;
    public float S;
    public int S0;
    public boolean T;
    public float T0;
    public int U;
    public final xh9 U0;
    public String V;
    public int V0;
    public boolean W;
    public final ic1 a;
    public boolean a0;
    public ImageView b;
    public md0 b0;
    public gm8 c;
    public Paint c0;
    public ws4 d;
    public LinearGradient d0;
    public ws4 e;
    public Matrix e0;
    public AnimatorSet f;
    public int f0;
    public TextPaint g0;
    public final org.telegram.ui.ActionBar.e h;
    public boolean h0;
    public boolean i0;
    public final zn j0;
    public z51 k0;
    public boolean l0;
    public final us4 m0;
    public final q02 n;
    public final int n0;
    public final boolean o0;
    public at4 p0;
    public final nvb q0;
    public vs4 r;
    public boolean r0;
    public b6 s;
    public int s0;
    public final lw3 t0;
    public final io u0;
    public final io v0;
    public View w;
    public boolean w0;
    public g99 x;
    public boolean x0;
    public ys4 y;
    public boolean y0;
    public boolean z0;

    /* JADX WARN: Multi-variable type inference failed */
    public FragmentContextView(Context context, org.telegram.ui.ActionBar.e eVar, FrameLayout frameLayout, boolean z, nvb nvbVar) {
        super(context);
        this.a = new ic1();
        this.J = new r7[6];
        this.Q = -1;
        this.U = -1;
        this.a0 = true;
        this.j0 = new zn(false, true, true);
        this.m0 = new us4(this);
        this.n0 = uic.t0;
        this.s0 = -1;
        this.t0 = new lw3(this, (byte) 9);
        this.u0 = new io((int[]) null);
        this.v0 = new io(new int[]{yt7.C});
        this.K0 = new vt7[4];
        this.Q0 = new Paint(1);
        this.S0 = 0;
        this.U0 = new xh9(new ps4(this), n63.h, 450L);
        this.V0 = 0;
        this.q0 = nvbVar;
        this.h = eVar;
        if (eVar instanceof q02) {
            this.n = (q02) eVar;
        }
        this.T = true;
        this.o0 = z;
        if (frameLayout == null) {
            ((ViewGroup) eVar.getFragmentView()).setClipToPadding(false);
        }
        setTag(1);
    }

    private int getTitleTextColor() {
        int i = this.U;
        nvb nvbVar = this.q0;
        return i == 4 ? svb.w0(svb.t7, nvbVar) : (i == 1 || i == 3) ? svb.w0(svb.A7, nvbVar) : svb.w0(svb.u7, nvbVar);
    }

    public static boolean i(float f, float f2) {
        return Math.abs(f - f2) < 0.05f;
    }

    public static boolean j() {
        k97 k97Var = MediaController.z().v0;
        return k97Var != null && k97.R4(k97Var.k);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0127  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(boolean z) {
        boolean z2;
        boolean z3;
        qe2 groupCall;
        qe2 qe2Var;
        int i;
        int i2;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (this.T && this.U == 5 && (sharedInstance == null || sharedInstance.isHangingUp())) {
            return;
        }
        org.telegram.ui.ActionBar.e eVar = this.h;
        View fragmentView = eVar.getFragmentView();
        boolean z4 = (z || fragmentView == null || (fragmentView.getParent() != null && ((View) fragmentView.getParent()).getVisibility() == 0)) ? z : true;
        boolean d = af5.d();
        q02 q02Var = this.n;
        if (d) {
            z2 = false;
        } else {
            z2 = (td5.p5 || !this.a0 || sharedInstance == null || sharedInstance.isHangingUp()) ? false : true;
            if (sharedInstance != null && (qe2Var = sharedInstance.groupCall) != null && (qe2Var.b instanceof TLRPC.TL_groupCallDiscarded)) {
                z2 = false;
            }
            if (j() || td5.p5 || !this.a0 || z2 || q02Var == null || (groupCall = q02Var.getGroupCall()) == null || !groupCall.A()) {
                z3 = false;
                io ioVar = this.u0;
                byte b = 8;
                if (z2) {
                    boolean z5 = this.T;
                    if (z5 && ((z4 && this.U == -1) || (i2 = this.U) == 4 || i2 == 3 || i2 == 1)) {
                        this.T = false;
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
                            ioVar.d();
                            AnimatorSet animatorSet2 = new AnimatorSet();
                            this.f = animatorSet2;
                            animatorSet2.playTogether(ObjectAnimator.ofFloat(this, "topPadding", 0.0f));
                            this.f.setDuration(220L);
                            this.f.setInterpolator(n63.f);
                            this.f.addListener(new ts4(this, b));
                            this.f.start();
                        }
                    } else if (z5 && ((i = this.U) == -1 || i == 4 || i == 3 || i == 1)) {
                        this.T = false;
                        setVisibility(8);
                    }
                    if (!z4 || q02Var == null || !q02Var.L() || af5.d()) {
                        return;
                    }
                    gu2.u(null, 2131748899, h41.b0(eVar), R.raw.linkbroken, 36);
                    return;
                }
                b();
                int i3 = z3 ? 4 : sharedInstance.groupCall != null ? 3 : 1;
                int i4 = this.U;
                if (i3 != i4 && this.f != null && !z4) {
                    this.w0 = true;
                    return;
                }
                if (i3 != i4 && this.T && !z4) {
                    AnimatorSet animatorSet3 = this.f;
                    if (animatorSet3 != null) {
                        animatorSet3.cancel();
                        this.f = null;
                    }
                    ioVar.d();
                    AnimatorSet animatorSet4 = new AnimatorSet();
                    this.f = animatorSet4;
                    animatorSet4.playTogether(ObjectAnimator.ofFloat(this, "topPadding", 0.0f));
                    this.f.setDuration(220L);
                    this.f.setInterpolator(n63.f);
                    this.f.addListener(new ts4(this, (byte) 9));
                    this.f.start();
                    return;
                }
                if (z3) {
                    boolean z6 = i4 == 4 && this.T;
                    r(4);
                    qe2 groupCall2 = q02Var.getGroupCall();
                    TLRPC.Chat f = q02Var.f();
                    if (groupCall2.k()) {
                        if (this.c0 == null) {
                            TextPaint textPaint = new TextPaint(1);
                            this.g0 = textPaint;
                            textPaint.setColor(-1);
                            this.g0.setTextSize(ul.M(14.0f));
                            this.g0.setTypeface(ul.o());
                            Paint paint = new Paint(1);
                            this.c0 = paint;
                            paint.setColor(-1);
                            this.e0 = new Matrix();
                        }
                        this.h0 = true;
                        fg6.M0(2131743034, null);
                        TLRPC.GroupCall groupCall3 = groupCall2.b;
                        this.i0 = groupCall3 != null && groupCall3.schedule_start_subscribed;
                        this.M.setVisibility(8);
                        if (TextUtils.isEmpty(groupCall2.b.title)) {
                            boolean W = se2.W(f);
                            ws4 ws4Var = this.d;
                            if (W) {
                                ws4Var.b(fg6.M0(2131743055, null), false);
                            } else {
                                ws4Var.b(fg6.M0(2131742934, null), false);
                            }
                        } else {
                            this.d.b(groupCall2.b.title, false);
                        }
                        this.e.b(fg6.W(4, groupCall2.b.schedule_date, true), false);
                        if (!this.l0) {
                            this.l0 = true;
                            this.m0.run();
                        }
                    } else {
                        this.h0 = false;
                        this.M.setVisibility(0);
                        this.M.setText(fg6.M0(2131743036, null));
                        if (!TextUtils.isEmpty(groupCall2.b.title)) {
                            this.d.b(groupCall2.b.title, false);
                        } else if (groupCall2.b.rtmp_stream) {
                            this.d.b(fg6.M0(2131743041, null), false);
                        } else {
                            boolean W2 = se2.W(f);
                            ws4 ws4Var2 = this.d;
                            if (W2) {
                                ws4Var2.b(fg6.M0(2131743041, null), false);
                            } else {
                                ws4Var2.b(fg6.M0(2131742900, null), false);
                            }
                        }
                        TLRPC.GroupCall groupCall4 = groupCall2.b;
                        int i5 = groupCall4.participants_count;
                        ws4 ws4Var3 = this.e;
                        boolean z7 = groupCall4.rtmp_stream;
                        if (i5 == 0) {
                            ws4Var3.b(fg6.M0(z7 ? 2131743129 : 2131748358, null), false);
                        } else {
                            ws4Var3.b(fg6.G(i5, z7 ? "ViewersWatching" : "Participants", new Object[0]), false);
                        }
                        this.r.invalidate();
                    }
                    o(this.b0.a.d && z6);
                } else if (sharedInstance == null || sharedInstance.groupCall == null) {
                    o(i4 == 1);
                    r(1);
                } else {
                    o(i4 == 3);
                    r(3);
                }
                if (this.T) {
                    return;
                }
                if (z4) {
                    setTopPadding(ul.N(getStyleHeight()));
                    n();
                } else {
                    AnimatorSet animatorSet5 = this.f;
                    if (animatorSet5 != null) {
                        animatorSet5.cancel();
                        this.f = null;
                    }
                    this.f = new AnimatorSet();
                    this.v0.d();
                    this.f.playTogether(ObjectAnimator.ofFloat(this, "topPadding", ul.N(getStyleHeight())));
                    this.f.setDuration(220L);
                    this.f.setInterpolator(n63.f);
                    this.f.addListener(new ts4(this, (byte) 10));
                    this.f.start();
                }
                this.T = true;
                setVisibility(0);
                return;
            }
            z2 = true;
        }
        z3 = z2;
        io ioVar2 = this.u0;
        byte b2 = 8;
        if (z2) {
        }
    }

    public final void b() {
        if (this.r != null) {
            return;
        }
        Context context = getContext();
        vs4 vs4Var = new vs4(this, context);
        this.r = vs4Var;
        this.k0 = new z51(vs4Var);
        int i = ul.q.x;
        zn znVar = this.j0;
        znVar.N = i;
        znVar.B = 0.4f;
        znVar.setCallback(vs4Var);
        znVar.u(-1);
        znVar.w(ul.M(14.0f));
        znVar.x(ul.o());
        addView(this.r, n0f.d(-1, 36.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        View view = new View(context);
        this.w = view;
        this.r.addView(view, n0f.c(-1.0f, -1));
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        ImageView imageView2 = this.b;
        int i2 = svb.w7;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        nvb nvbVar = this.q0;
        qwb.s(imageView2, i2, nvbVar, mode);
        ImageView imageView3 = this.b;
        gm8 gm8Var = new gm8(16);
        this.c = gm8Var;
        imageView3.setImageDrawable(gm8Var);
        final byte b = 1;
        this.b.setBackground(svb.f0(svb.w0(i2, nvbVar) & 436207615, 1, ul.M(14.0f)));
        addView(this.b, n0f.e(36, 36, 51));
        final byte b2 = 2;
        this.b.setOnClickListener(new View.OnClickListener(this) { // from class: qs4
            public final /* synthetic */ FragmentContextView b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                qe2 groupCall;
                int i3;
                long j;
                TL_stories.StoryItem t;
                byte b3 = b2;
                boolean z = false;
                FragmentContextView fragmentContextView = this.b;
                switch (b3) {
                    case 0:
                        float[] fArr = FragmentContextView.W0;
                        q02 q02Var = fragmentContextView.n;
                        nvb nvbVar2 = fragmentContextView.q0;
                        e eVar = fragmentContextView.h;
                        if (fragmentContextView.U == 2) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, nvbVar2, eVar.getParentActivity());
                            String M0 = fg6.M0(2131744434, null);
                            wd wdVar = alertDialog$Builder.a;
                            wdVar.S = M0;
                            if (eVar instanceof xl3) {
                                wdVar.U = fg6.M0(2131744436, null);
                            } else {
                                TLRPC.Chat f = q02Var.f();
                                TLRPC.User i4 = q02Var.i();
                                if (f != null) {
                                    wdVar.U = ul.U2(fg6.a0("StopLiveLocationAlertToGroupText", null, 2131744435, f.title));
                                } else if (i4 != null) {
                                    wdVar.U = ul.U2(fg6.a0("StopLiveLocationAlertToUserText", null, 2131744433, ijc.k(i4, true)));
                                } else {
                                    wdVar.U = fg6.M0(2131754105, null);
                                }
                            }
                            alertDialog$Builder.j(fg6.M0(2131744440, null), new ps4(fragmentContextView));
                            alertDialog$Builder.g(fg6.M0(2131752563, null), null);
                            alertDialog$Builder.o();
                            TextView textView = (TextView) wdVar.f(-1);
                            if (textView != null) {
                                qwb.X(textView, svb.q7, nvbVar2);
                                break;
                            }
                        } else {
                            MediaController.z().m(true, true, false, false);
                            break;
                        }
                        break;
                    case 1:
                        float[] fArr2 = FragmentContextView.W0;
                        q02 q02Var2 = fragmentContextView.n;
                        nvb nvbVar3 = fragmentContextView.q0;
                        e eVar2 = fragmentContextView.h;
                        int i5 = fragmentContextView.U;
                        if (i5 == 6) {
                            ne6 ne6Var = ne6.N;
                            if (ne6Var != null) {
                                long j2 = ne6Var.b;
                                int i6 = ne6Var.e;
                                if (i6 != uic.t0) {
                                    LaunchActivity launchActivity = LaunchActivity.H1;
                                    if (launchActivity != null) {
                                        launchActivity.N0(i6);
                                    }
                                }
                                e S = LaunchActivity.S();
                                if (S != null && (t = qh7.s1(i6).O1().t(ne6Var.c, j2)) != null) {
                                    t.dialogId = j2;
                                    S.getOrCreateStoryViewer(i6).E(i6, fragmentContextView.getContext(), t, null);
                                    break;
                                }
                            }
                        } else if (i5 == 0) {
                            k97 k97Var = MediaController.z().v0;
                            if (eVar2 != null && k97Var != null) {
                                if (k97Var.J3()) {
                                    Activity X = ul.X(fragmentContextView.getContext());
                                    if (X instanceof LaunchActivity) {
                                        new l30(X, nvbVar3).show();
                                        break;
                                    } else if (ul.E1(LaunchActivity.H1)) {
                                        new l30(LaunchActivity.H1, nvbVar3).show();
                                        break;
                                    }
                                } else if (k97.B0(k97Var.k) == (q02Var2 != null ? q02Var2.a() : 0L)) {
                                    fragmentContextView.n.k(k97Var.f1(), 0, false, 0, true, 0);
                                    break;
                                } else {
                                    long B0 = k97.B0(k97Var.k);
                                    Bundle bundle = new Bundle();
                                    if (ai3.B(B0)) {
                                        bundle.putInt("enc_id", (int) (B0 & 4294967295L));
                                    } else if (ai3.D(B0)) {
                                        bundle.putLong("user_id", B0);
                                    } else {
                                        bundle.putLong("chat_id", -B0);
                                    }
                                    bundle.putInt("message_id", k97Var.f1());
                                    eVar2.presentFragment(new gw1(bundle), eVar2 instanceof gw1);
                                    break;
                                }
                            }
                        } else if (i5 == 1) {
                            fragmentContextView.getContext().startActivity(new Intent(fragmentContextView.getContext(), (Class<?>) LaunchActivity.class).setAction("voip"));
                            break;
                        } else if (i5 == 2) {
                            int i7 = uic.t0;
                            if (q02Var2 != null) {
                                j = q02Var2.a();
                                i3 = eVar2.getCurrentAccount();
                            } else {
                                if (zh6.g() == 1) {
                                    for (int i8 = 0; i8 < 4; i8++) {
                                        if (!zh6.f(i8).J.isEmpty()) {
                                            yh6 yh6Var = (yh6) zh6.f(i8).J.get(0);
                                            j = yh6Var.a;
                                            i3 = yh6Var.h.K1;
                                        }
                                    }
                                }
                                i3 = i7;
                                j = 0;
                            }
                            if (j != 0) {
                                fragmentContextView.k(zh6.f(i3).h(j));
                                break;
                            } else {
                                eVar2.showDialog(new nra(fragmentContextView.getContext(), new ps4(fragmentContextView), nvbVar3));
                                break;
                            }
                        } else if (i5 != 3) {
                            if (i5 != 4) {
                                if (i5 == 5) {
                                    gw1 gw1Var = (gw1) eVar2;
                                    if (eVar2.getSendMessagesHelper().A(gw1Var.a()) != null) {
                                        nt5 nt5Var = new nt5(fragmentContextView.getContext(), null, gw1Var, nvbVar3);
                                        nt5Var.G0 = new o1(fragmentContextView, (byte) 22);
                                        eVar2.showDialog(nt5Var);
                                        fragmentContextView.c(false);
                                        break;
                                    }
                                }
                            } else if (eVar2.getParentActivity() != null && (groupCall = q02Var2.getGroupCall()) != null) {
                                TLRPC.Chat M02 = eVar2.getMessagesController().M0(Long.valueOf(groupCall.c));
                                TLRPC.GroupCall groupCall2 = groupCall.b;
                                if (groupCall2 != null && !groupCall2.rtmp_stream) {
                                    z = true;
                                }
                                xsc.l(M02, null, false, Boolean.valueOf(z), eVar2.getParentActivity(), eVar2, eVar2.getAccountInstance());
                                break;
                            }
                        } else if (VoIPService.getSharedInstance() != null && (fragmentContextView.getContext() instanceof LaunchActivity)) {
                            td5.N0((LaunchActivity) fragmentContextView.getContext(), k5.a(VoIPService.getSharedInstance().getAccount()), null, null, false, null);
                            break;
                        }
                        break;
                    case 2:
                        float[] fArr3 = FragmentContextView.W0;
                        if (fragmentContextView.U == 0) {
                            if (MediaController.z().G()) {
                                MediaController.z().V(MediaController.z().v0);
                                break;
                            } else {
                                MediaController.z().U(MediaController.z().v0, true);
                                break;
                            }
                        }
                        break;
                    case 3:
                        float[] fArr4 = FragmentContextView.W0;
                        fragmentContextView.callOnClick();
                        break;
                    default:
                        float[] fArr5 = FragmentContextView.W0;
                        VoIPService sharedInstance = VoIPService.getSharedInstance();
                        if (sharedInstance != null) {
                            if (sharedInstance.groupCall != null) {
                                k5.a(sharedInstance.getAccount());
                                qe2 qe2Var = sharedInstance.groupCall;
                                TLRPC.Chat chat = sharedInstance.getChat();
                                TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) qe2Var.d.f(sharedInstance.getSelfId());
                                if (groupCallParticipant != null && !groupCallParticipant.can_self_unmute && groupCallParticipant.muted && !se2.w(14, chat)) {
                                }
                            }
                            boolean z2 = !sharedInstance.isMicMute();
                            fragmentContextView.P = z2;
                            sharedInstance.setMicMute(z2, false, true);
                            if (fragmentContextView.E.L(fragmentContextView.P ? 15 : 29)) {
                                boolean z3 = fragmentContextView.P;
                                d99 d99Var = fragmentContextView.E;
                                if (z3) {
                                    d99Var.I(0);
                                } else {
                                    d99Var.I(14);
                                }
                            }
                            fragmentContextView.y.d();
                            svb.F0().c(true);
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
        g99 g99Var = new g99(context);
        this.x = g99Var;
        g99Var.setScaleType(scaleType);
        this.x.setAutoRepeat(true);
        this.x.f(R.raw.import_progress, 30, 30, null);
        qwb.B(this.x, svb.K(ul.M(22.0f), svb.w0(i2, nvbVar)), qwb.M(i2), nvbVar);
        addView(this.x, n0f.d(22, 22.0f, 51, 7.0f, 7.0f, 0.0f, 0.0f));
        final byte b3 = 0;
        ws4 ws4Var = new ws4(this, context, context, b3);
        this.d = ws4Var;
        addView(ws4Var, n0f.d(-1, 36.0f, 51, 35.0f, 0.0f, 36.0f, 0.0f));
        ws4 ws4Var2 = new ws4(this, context, context, b);
        this.e = ws4Var2;
        addView(ws4Var2, n0f.d(-1, 36.0f, 51, 35.0f, 10.0f, 36.0f, 0.0f));
        mf1 mf1Var = new mf1();
        this.O = mf1Var;
        mf1Var.g = 1.0f;
        mf1Var.j = false;
        final byte b4 = 3;
        iy0 iy0Var = new iy0((byte) 3, context, this);
        this.M = iy0Var;
        iy0Var.setText(fg6.M0(2131743036, null));
        qwb.X(this.M, svb.Hi, nvbVar);
        iy0 iy0Var2 = this.M;
        int M = ul.M(16.0f);
        int i3 = svb.Di;
        int w0 = svb.w0(i3, nvbVar);
        int i4 = svb.Fi;
        int w02 = svb.w0(i4, nvbVar);
        qwb.R(iy0Var2, svb.i0(M, M, M, M, w0, w02, w02), qwb.M(i3), qwb.M(i4), nvbVar);
        this.M.setTextSize(1, 14.0f);
        this.M.setTypeface(ul.o());
        this.M.setGravity(17);
        this.M.setPadding(ul.M(14.0f), 0, ul.M(14.0f), 0);
        addView(this.M, n0f.d(-2, 28.0f, 53, 0.0f, 10.0f, 14.0f, 0.0f));
        this.M.setOnClickListener(new View.OnClickListener(this) { // from class: qs4
            public final /* synthetic */ FragmentContextView b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                qe2 groupCall;
                int i32;
                long j;
                TL_stories.StoryItem t;
                byte b32 = b4;
                boolean z = false;
                FragmentContextView fragmentContextView = this.b;
                switch (b32) {
                    case 0:
                        float[] fArr = FragmentContextView.W0;
                        q02 q02Var = fragmentContextView.n;
                        nvb nvbVar2 = fragmentContextView.q0;
                        e eVar = fragmentContextView.h;
                        if (fragmentContextView.U == 2) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, nvbVar2, eVar.getParentActivity());
                            String M0 = fg6.M0(2131744434, null);
                            wd wdVar = alertDialog$Builder.a;
                            wdVar.S = M0;
                            if (eVar instanceof xl3) {
                                wdVar.U = fg6.M0(2131744436, null);
                            } else {
                                TLRPC.Chat f = q02Var.f();
                                TLRPC.User i42 = q02Var.i();
                                if (f != null) {
                                    wdVar.U = ul.U2(fg6.a0("StopLiveLocationAlertToGroupText", null, 2131744435, f.title));
                                } else if (i42 != null) {
                                    wdVar.U = ul.U2(fg6.a0("StopLiveLocationAlertToUserText", null, 2131744433, ijc.k(i42, true)));
                                } else {
                                    wdVar.U = fg6.M0(2131754105, null);
                                }
                            }
                            alertDialog$Builder.j(fg6.M0(2131744440, null), new ps4(fragmentContextView));
                            alertDialog$Builder.g(fg6.M0(2131752563, null), null);
                            alertDialog$Builder.o();
                            TextView textView = (TextView) wdVar.f(-1);
                            if (textView != null) {
                                qwb.X(textView, svb.q7, nvbVar2);
                                break;
                            }
                        } else {
                            MediaController.z().m(true, true, false, false);
                            break;
                        }
                        break;
                    case 1:
                        float[] fArr2 = FragmentContextView.W0;
                        q02 q02Var2 = fragmentContextView.n;
                        nvb nvbVar3 = fragmentContextView.q0;
                        e eVar2 = fragmentContextView.h;
                        int i5 = fragmentContextView.U;
                        if (i5 == 6) {
                            ne6 ne6Var = ne6.N;
                            if (ne6Var != null) {
                                long j2 = ne6Var.b;
                                int i6 = ne6Var.e;
                                if (i6 != uic.t0) {
                                    LaunchActivity launchActivity = LaunchActivity.H1;
                                    if (launchActivity != null) {
                                        launchActivity.N0(i6);
                                    }
                                }
                                e S = LaunchActivity.S();
                                if (S != null && (t = qh7.s1(i6).O1().t(ne6Var.c, j2)) != null) {
                                    t.dialogId = j2;
                                    S.getOrCreateStoryViewer(i6).E(i6, fragmentContextView.getContext(), t, null);
                                    break;
                                }
                            }
                        } else if (i5 == 0) {
                            k97 k97Var = MediaController.z().v0;
                            if (eVar2 != null && k97Var != null) {
                                if (k97Var.J3()) {
                                    Activity X = ul.X(fragmentContextView.getContext());
                                    if (X instanceof LaunchActivity) {
                                        new l30(X, nvbVar3).show();
                                        break;
                                    } else if (ul.E1(LaunchActivity.H1)) {
                                        new l30(LaunchActivity.H1, nvbVar3).show();
                                        break;
                                    }
                                } else if (k97.B0(k97Var.k) == (q02Var2 != null ? q02Var2.a() : 0L)) {
                                    fragmentContextView.n.k(k97Var.f1(), 0, false, 0, true, 0);
                                    break;
                                } else {
                                    long B0 = k97.B0(k97Var.k);
                                    Bundle bundle = new Bundle();
                                    if (ai3.B(B0)) {
                                        bundle.putInt("enc_id", (int) (B0 & 4294967295L));
                                    } else if (ai3.D(B0)) {
                                        bundle.putLong("user_id", B0);
                                    } else {
                                        bundle.putLong("chat_id", -B0);
                                    }
                                    bundle.putInt("message_id", k97Var.f1());
                                    eVar2.presentFragment(new gw1(bundle), eVar2 instanceof gw1);
                                    break;
                                }
                            }
                        } else if (i5 == 1) {
                            fragmentContextView.getContext().startActivity(new Intent(fragmentContextView.getContext(), (Class<?>) LaunchActivity.class).setAction("voip"));
                            break;
                        } else if (i5 == 2) {
                            int i7 = uic.t0;
                            if (q02Var2 != null) {
                                j = q02Var2.a();
                                i32 = eVar2.getCurrentAccount();
                            } else {
                                if (zh6.g() == 1) {
                                    for (int i8 = 0; i8 < 4; i8++) {
                                        if (!zh6.f(i8).J.isEmpty()) {
                                            yh6 yh6Var = (yh6) zh6.f(i8).J.get(0);
                                            j = yh6Var.a;
                                            i32 = yh6Var.h.K1;
                                        }
                                    }
                                }
                                i32 = i7;
                                j = 0;
                            }
                            if (j != 0) {
                                fragmentContextView.k(zh6.f(i32).h(j));
                                break;
                            } else {
                                eVar2.showDialog(new nra(fragmentContextView.getContext(), new ps4(fragmentContextView), nvbVar3));
                                break;
                            }
                        } else if (i5 != 3) {
                            if (i5 != 4) {
                                if (i5 == 5) {
                                    gw1 gw1Var = (gw1) eVar2;
                                    if (eVar2.getSendMessagesHelper().A(gw1Var.a()) != null) {
                                        nt5 nt5Var = new nt5(fragmentContextView.getContext(), null, gw1Var, nvbVar3);
                                        nt5Var.G0 = new o1(fragmentContextView, (byte) 22);
                                        eVar2.showDialog(nt5Var);
                                        fragmentContextView.c(false);
                                        break;
                                    }
                                }
                            } else if (eVar2.getParentActivity() != null && (groupCall = q02Var2.getGroupCall()) != null) {
                                TLRPC.Chat M02 = eVar2.getMessagesController().M0(Long.valueOf(groupCall.c));
                                TLRPC.GroupCall groupCall2 = groupCall.b;
                                if (groupCall2 != null && !groupCall2.rtmp_stream) {
                                    z = true;
                                }
                                xsc.l(M02, null, false, Boolean.valueOf(z), eVar2.getParentActivity(), eVar2, eVar2.getAccountInstance());
                                break;
                            }
                        } else if (VoIPService.getSharedInstance() != null && (fragmentContextView.getContext() instanceof LaunchActivity)) {
                            td5.N0((LaunchActivity) fragmentContextView.getContext(), k5.a(VoIPService.getSharedInstance().getAccount()), null, null, false, null);
                            break;
                        }
                        break;
                    case 2:
                        float[] fArr3 = FragmentContextView.W0;
                        if (fragmentContextView.U == 0) {
                            if (MediaController.z().G()) {
                                MediaController.z().V(MediaController.z().v0);
                                break;
                            } else {
                                MediaController.z().U(MediaController.z().v0, true);
                                break;
                            }
                        }
                        break;
                    case 3:
                        float[] fArr4 = FragmentContextView.W0;
                        fragmentContextView.callOnClick();
                        break;
                    default:
                        float[] fArr5 = FragmentContextView.W0;
                        VoIPService sharedInstance = VoIPService.getSharedInstance();
                        if (sharedInstance != null) {
                            if (sharedInstance.groupCall != null) {
                                k5.a(sharedInstance.getAccount());
                                qe2 qe2Var = sharedInstance.groupCall;
                                TLRPC.Chat chat = sharedInstance.getChat();
                                TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) qe2Var.d.f(sharedInstance.getSelfId());
                                if (groupCallParticipant != null && !groupCallParticipant.can_self_unmute && groupCallParticipant.muted && !se2.w(14, chat)) {
                                }
                            }
                            boolean z2 = !sharedInstance.isMicMute();
                            fragmentContextView.P = z2;
                            sharedInstance.setMicMute(z2, false, true);
                            if (fragmentContextView.E.L(fragmentContextView.P ? 15 : 29)) {
                                boolean z3 = fragmentContextView.P;
                                d99 d99Var = fragmentContextView.E;
                                if (z3) {
                                    d99Var.I(0);
                                } else {
                                    d99Var.I(14);
                                }
                            }
                            fragmentContextView.y.d();
                            svb.F0().c(true);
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
        if (this.O0) {
            n();
        }
        this.K = new FrameLayout(context);
        ImageView imageView4 = new ImageView(context);
        this.L = imageView4;
        imageView4.setImageResource(R.drawable.msg_mute);
        ImageView imageView5 = this.L;
        int i5 = svb.x7;
        qwb.s(imageView5, i5, nvbVar, mode);
        this.K.addView(this.L, n0f.e(20, 20, 17));
        this.K.setBackground(svb.f0(svb.w0(i5, nvbVar) & 436207615, 1, ul.M(14.0f)));
        this.K.setContentDescription(fg6.M0(2131743446, null));
        this.K.setOnClickListener(new b20((byte) 7));
        this.K.setVisibility(8);
        addView(this.K, n0f.d(36, 36.0f, 53, 0.0f, 0.0f, 36.0f, 0.0f));
        if (!this.o0) {
            h();
        }
        md0 md0Var = new md0(context, false);
        this.b0 = md0Var;
        md0Var.setAvatarsTextSize(ul.M(21.0f));
        this.b0.setDelegate(new ss4(this, (byte) 1));
        this.b0.setVisibility(8);
        addView(this.b0, n0f.e(yt7.s1, 36, 51));
        this.E = new d99(R.raw.voice_muted, ul.M(16.0f), ul.M(20.0f), true, null);
        ys4 ys4Var = new ys4(this, context);
        this.y = ys4Var;
        qwb.s(ys4Var, svb.A7, nvbVar, PorterDuff.Mode.SRC_IN);
        this.y.setBackground(svb.f0(svb.w0(i5, nvbVar) & 436207615, 1, ul.M(14.0f)));
        this.y.setAnimation(this.E);
        this.y.setScaleType(scaleType);
        this.y.setVisibility(8);
        addView(this.y, n0f.d(36, 36.0f, 53, 0.0f, 0.0f, 2.0f, 0.0f));
        final byte b5 = 4;
        this.y.setOnClickListener(new View.OnClickListener(this) { // from class: qs4
            public final /* synthetic */ FragmentContextView b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                qe2 groupCall;
                int i32;
                long j;
                TL_stories.StoryItem t;
                byte b32 = b5;
                boolean z = false;
                FragmentContextView fragmentContextView = this.b;
                switch (b32) {
                    case 0:
                        float[] fArr = FragmentContextView.W0;
                        q02 q02Var = fragmentContextView.n;
                        nvb nvbVar2 = fragmentContextView.q0;
                        e eVar = fragmentContextView.h;
                        if (fragmentContextView.U == 2) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, nvbVar2, eVar.getParentActivity());
                            String M0 = fg6.M0(2131744434, null);
                            wd wdVar = alertDialog$Builder.a;
                            wdVar.S = M0;
                            if (eVar instanceof xl3) {
                                wdVar.U = fg6.M0(2131744436, null);
                            } else {
                                TLRPC.Chat f = q02Var.f();
                                TLRPC.User i42 = q02Var.i();
                                if (f != null) {
                                    wdVar.U = ul.U2(fg6.a0("StopLiveLocationAlertToGroupText", null, 2131744435, f.title));
                                } else if (i42 != null) {
                                    wdVar.U = ul.U2(fg6.a0("StopLiveLocationAlertToUserText", null, 2131744433, ijc.k(i42, true)));
                                } else {
                                    wdVar.U = fg6.M0(2131754105, null);
                                }
                            }
                            alertDialog$Builder.j(fg6.M0(2131744440, null), new ps4(fragmentContextView));
                            alertDialog$Builder.g(fg6.M0(2131752563, null), null);
                            alertDialog$Builder.o();
                            TextView textView = (TextView) wdVar.f(-1);
                            if (textView != null) {
                                qwb.X(textView, svb.q7, nvbVar2);
                                break;
                            }
                        } else {
                            MediaController.z().m(true, true, false, false);
                            break;
                        }
                        break;
                    case 1:
                        float[] fArr2 = FragmentContextView.W0;
                        q02 q02Var2 = fragmentContextView.n;
                        nvb nvbVar3 = fragmentContextView.q0;
                        e eVar2 = fragmentContextView.h;
                        int i52 = fragmentContextView.U;
                        if (i52 == 6) {
                            ne6 ne6Var = ne6.N;
                            if (ne6Var != null) {
                                long j2 = ne6Var.b;
                                int i6 = ne6Var.e;
                                if (i6 != uic.t0) {
                                    LaunchActivity launchActivity = LaunchActivity.H1;
                                    if (launchActivity != null) {
                                        launchActivity.N0(i6);
                                    }
                                }
                                e S = LaunchActivity.S();
                                if (S != null && (t = qh7.s1(i6).O1().t(ne6Var.c, j2)) != null) {
                                    t.dialogId = j2;
                                    S.getOrCreateStoryViewer(i6).E(i6, fragmentContextView.getContext(), t, null);
                                    break;
                                }
                            }
                        } else if (i52 == 0) {
                            k97 k97Var = MediaController.z().v0;
                            if (eVar2 != null && k97Var != null) {
                                if (k97Var.J3()) {
                                    Activity X = ul.X(fragmentContextView.getContext());
                                    if (X instanceof LaunchActivity) {
                                        new l30(X, nvbVar3).show();
                                        break;
                                    } else if (ul.E1(LaunchActivity.H1)) {
                                        new l30(LaunchActivity.H1, nvbVar3).show();
                                        break;
                                    }
                                } else if (k97.B0(k97Var.k) == (q02Var2 != null ? q02Var2.a() : 0L)) {
                                    fragmentContextView.n.k(k97Var.f1(), 0, false, 0, true, 0);
                                    break;
                                } else {
                                    long B0 = k97.B0(k97Var.k);
                                    Bundle bundle = new Bundle();
                                    if (ai3.B(B0)) {
                                        bundle.putInt("enc_id", (int) (B0 & 4294967295L));
                                    } else if (ai3.D(B0)) {
                                        bundle.putLong("user_id", B0);
                                    } else {
                                        bundle.putLong("chat_id", -B0);
                                    }
                                    bundle.putInt("message_id", k97Var.f1());
                                    eVar2.presentFragment(new gw1(bundle), eVar2 instanceof gw1);
                                    break;
                                }
                            }
                        } else if (i52 == 1) {
                            fragmentContextView.getContext().startActivity(new Intent(fragmentContextView.getContext(), (Class<?>) LaunchActivity.class).setAction("voip"));
                            break;
                        } else if (i52 == 2) {
                            int i7 = uic.t0;
                            if (q02Var2 != null) {
                                j = q02Var2.a();
                                i32 = eVar2.getCurrentAccount();
                            } else {
                                if (zh6.g() == 1) {
                                    for (int i8 = 0; i8 < 4; i8++) {
                                        if (!zh6.f(i8).J.isEmpty()) {
                                            yh6 yh6Var = (yh6) zh6.f(i8).J.get(0);
                                            j = yh6Var.a;
                                            i32 = yh6Var.h.K1;
                                        }
                                    }
                                }
                                i32 = i7;
                                j = 0;
                            }
                            if (j != 0) {
                                fragmentContextView.k(zh6.f(i32).h(j));
                                break;
                            } else {
                                eVar2.showDialog(new nra(fragmentContextView.getContext(), new ps4(fragmentContextView), nvbVar3));
                                break;
                            }
                        } else if (i52 != 3) {
                            if (i52 != 4) {
                                if (i52 == 5) {
                                    gw1 gw1Var = (gw1) eVar2;
                                    if (eVar2.getSendMessagesHelper().A(gw1Var.a()) != null) {
                                        nt5 nt5Var = new nt5(fragmentContextView.getContext(), null, gw1Var, nvbVar3);
                                        nt5Var.G0 = new o1(fragmentContextView, (byte) 22);
                                        eVar2.showDialog(nt5Var);
                                        fragmentContextView.c(false);
                                        break;
                                    }
                                }
                            } else if (eVar2.getParentActivity() != null && (groupCall = q02Var2.getGroupCall()) != null) {
                                TLRPC.Chat M02 = eVar2.getMessagesController().M0(Long.valueOf(groupCall.c));
                                TLRPC.GroupCall groupCall2 = groupCall.b;
                                if (groupCall2 != null && !groupCall2.rtmp_stream) {
                                    z = true;
                                }
                                xsc.l(M02, null, false, Boolean.valueOf(z), eVar2.getParentActivity(), eVar2, eVar2.getAccountInstance());
                                break;
                            }
                        } else if (VoIPService.getSharedInstance() != null && (fragmentContextView.getContext() instanceof LaunchActivity)) {
                            td5.N0((LaunchActivity) fragmentContextView.getContext(), k5.a(VoIPService.getSharedInstance().getAccount()), null, null, false, null);
                            break;
                        }
                        break;
                    case 2:
                        float[] fArr3 = FragmentContextView.W0;
                        if (fragmentContextView.U == 0) {
                            if (MediaController.z().G()) {
                                MediaController.z().V(MediaController.z().v0);
                                break;
                            } else {
                                MediaController.z().U(MediaController.z().v0, true);
                                break;
                            }
                        }
                        break;
                    case 3:
                        float[] fArr4 = FragmentContextView.W0;
                        fragmentContextView.callOnClick();
                        break;
                    default:
                        float[] fArr5 = FragmentContextView.W0;
                        VoIPService sharedInstance = VoIPService.getSharedInstance();
                        if (sharedInstance != null) {
                            if (sharedInstance.groupCall != null) {
                                k5.a(sharedInstance.getAccount());
                                qe2 qe2Var = sharedInstance.groupCall;
                                TLRPC.Chat chat = sharedInstance.getChat();
                                TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) qe2Var.d.f(sharedInstance.getSelfId());
                                if (groupCallParticipant != null && !groupCallParticipant.can_self_unmute && groupCallParticipant.muted && !se2.w(14, chat)) {
                                }
                            }
                            boolean z2 = !sharedInstance.isMicMute();
                            fragmentContextView.P = z2;
                            sharedInstance.setMicMute(z2, false, true);
                            if (fragmentContextView.E.L(fragmentContextView.P ? 15 : 29)) {
                                boolean z3 = fragmentContextView.P;
                                d99 d99Var = fragmentContextView.E;
                                if (z3) {
                                    d99Var.I(0);
                                } else {
                                    d99Var.I(14);
                                }
                            }
                            fragmentContextView.y.d();
                            svb.F0().c(true);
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
        this.F = imageView6;
        imageView6.setImageResource(R.drawable.miniplayer_close);
        qwb.s(this.F, i5, nvbVar, mode);
        this.F.setBackground(svb.f0(svb.w0(i5, nvbVar) & 436207615, 1, ul.M(14.0f)));
        this.F.setScaleType(scaleType);
        addView(this.F, n0f.d(36, 36.0f, 53, 0.0f, 0.0f, 4.0f, 0.0f));
        this.F.setOnClickListener(new View.OnClickListener(this) { // from class: qs4
            public final /* synthetic */ FragmentContextView b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                qe2 groupCall;
                int i32;
                long j;
                TL_stories.StoryItem t;
                byte b32 = b3;
                boolean z = false;
                FragmentContextView fragmentContextView = this.b;
                switch (b32) {
                    case 0:
                        float[] fArr = FragmentContextView.W0;
                        q02 q02Var = fragmentContextView.n;
                        nvb nvbVar2 = fragmentContextView.q0;
                        e eVar = fragmentContextView.h;
                        if (fragmentContextView.U == 2) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, nvbVar2, eVar.getParentActivity());
                            String M0 = fg6.M0(2131744434, null);
                            wd wdVar = alertDialog$Builder.a;
                            wdVar.S = M0;
                            if (eVar instanceof xl3) {
                                wdVar.U = fg6.M0(2131744436, null);
                            } else {
                                TLRPC.Chat f = q02Var.f();
                                TLRPC.User i42 = q02Var.i();
                                if (f != null) {
                                    wdVar.U = ul.U2(fg6.a0("StopLiveLocationAlertToGroupText", null, 2131744435, f.title));
                                } else if (i42 != null) {
                                    wdVar.U = ul.U2(fg6.a0("StopLiveLocationAlertToUserText", null, 2131744433, ijc.k(i42, true)));
                                } else {
                                    wdVar.U = fg6.M0(2131754105, null);
                                }
                            }
                            alertDialog$Builder.j(fg6.M0(2131744440, null), new ps4(fragmentContextView));
                            alertDialog$Builder.g(fg6.M0(2131752563, null), null);
                            alertDialog$Builder.o();
                            TextView textView = (TextView) wdVar.f(-1);
                            if (textView != null) {
                                qwb.X(textView, svb.q7, nvbVar2);
                                break;
                            }
                        } else {
                            MediaController.z().m(true, true, false, false);
                            break;
                        }
                        break;
                    case 1:
                        float[] fArr2 = FragmentContextView.W0;
                        q02 q02Var2 = fragmentContextView.n;
                        nvb nvbVar3 = fragmentContextView.q0;
                        e eVar2 = fragmentContextView.h;
                        int i52 = fragmentContextView.U;
                        if (i52 == 6) {
                            ne6 ne6Var = ne6.N;
                            if (ne6Var != null) {
                                long j2 = ne6Var.b;
                                int i6 = ne6Var.e;
                                if (i6 != uic.t0) {
                                    LaunchActivity launchActivity = LaunchActivity.H1;
                                    if (launchActivity != null) {
                                        launchActivity.N0(i6);
                                    }
                                }
                                e S = LaunchActivity.S();
                                if (S != null && (t = qh7.s1(i6).O1().t(ne6Var.c, j2)) != null) {
                                    t.dialogId = j2;
                                    S.getOrCreateStoryViewer(i6).E(i6, fragmentContextView.getContext(), t, null);
                                    break;
                                }
                            }
                        } else if (i52 == 0) {
                            k97 k97Var = MediaController.z().v0;
                            if (eVar2 != null && k97Var != null) {
                                if (k97Var.J3()) {
                                    Activity X = ul.X(fragmentContextView.getContext());
                                    if (X instanceof LaunchActivity) {
                                        new l30(X, nvbVar3).show();
                                        break;
                                    } else if (ul.E1(LaunchActivity.H1)) {
                                        new l30(LaunchActivity.H1, nvbVar3).show();
                                        break;
                                    }
                                } else if (k97.B0(k97Var.k) == (q02Var2 != null ? q02Var2.a() : 0L)) {
                                    fragmentContextView.n.k(k97Var.f1(), 0, false, 0, true, 0);
                                    break;
                                } else {
                                    long B0 = k97.B0(k97Var.k);
                                    Bundle bundle = new Bundle();
                                    if (ai3.B(B0)) {
                                        bundle.putInt("enc_id", (int) (B0 & 4294967295L));
                                    } else if (ai3.D(B0)) {
                                        bundle.putLong("user_id", B0);
                                    } else {
                                        bundle.putLong("chat_id", -B0);
                                    }
                                    bundle.putInt("message_id", k97Var.f1());
                                    eVar2.presentFragment(new gw1(bundle), eVar2 instanceof gw1);
                                    break;
                                }
                            }
                        } else if (i52 == 1) {
                            fragmentContextView.getContext().startActivity(new Intent(fragmentContextView.getContext(), (Class<?>) LaunchActivity.class).setAction("voip"));
                            break;
                        } else if (i52 == 2) {
                            int i7 = uic.t0;
                            if (q02Var2 != null) {
                                j = q02Var2.a();
                                i32 = eVar2.getCurrentAccount();
                            } else {
                                if (zh6.g() == 1) {
                                    for (int i8 = 0; i8 < 4; i8++) {
                                        if (!zh6.f(i8).J.isEmpty()) {
                                            yh6 yh6Var = (yh6) zh6.f(i8).J.get(0);
                                            j = yh6Var.a;
                                            i32 = yh6Var.h.K1;
                                        }
                                    }
                                }
                                i32 = i7;
                                j = 0;
                            }
                            if (j != 0) {
                                fragmentContextView.k(zh6.f(i32).h(j));
                                break;
                            } else {
                                eVar2.showDialog(new nra(fragmentContextView.getContext(), new ps4(fragmentContextView), nvbVar3));
                                break;
                            }
                        } else if (i52 != 3) {
                            if (i52 != 4) {
                                if (i52 == 5) {
                                    gw1 gw1Var = (gw1) eVar2;
                                    if (eVar2.getSendMessagesHelper().A(gw1Var.a()) != null) {
                                        nt5 nt5Var = new nt5(fragmentContextView.getContext(), null, gw1Var, nvbVar3);
                                        nt5Var.G0 = new o1(fragmentContextView, (byte) 22);
                                        eVar2.showDialog(nt5Var);
                                        fragmentContextView.c(false);
                                        break;
                                    }
                                }
                            } else if (eVar2.getParentActivity() != null && (groupCall = q02Var2.getGroupCall()) != null) {
                                TLRPC.Chat M02 = eVar2.getMessagesController().M0(Long.valueOf(groupCall.c));
                                TLRPC.GroupCall groupCall2 = groupCall.b;
                                if (groupCall2 != null && !groupCall2.rtmp_stream) {
                                    z = true;
                                }
                                xsc.l(M02, null, false, Boolean.valueOf(z), eVar2.getParentActivity(), eVar2, eVar2.getAccountInstance());
                                break;
                            }
                        } else if (VoIPService.getSharedInstance() != null && (fragmentContextView.getContext() instanceof LaunchActivity)) {
                            td5.N0((LaunchActivity) fragmentContextView.getContext(), k5.a(VoIPService.getSharedInstance().getAccount()), null, null, false, null);
                            break;
                        }
                        break;
                    case 2:
                        float[] fArr3 = FragmentContextView.W0;
                        if (fragmentContextView.U == 0) {
                            if (MediaController.z().G()) {
                                MediaController.z().V(MediaController.z().v0);
                                break;
                            } else {
                                MediaController.z().U(MediaController.z().v0, true);
                                break;
                            }
                        }
                        break;
                    case 3:
                        float[] fArr4 = FragmentContextView.W0;
                        fragmentContextView.callOnClick();
                        break;
                    default:
                        float[] fArr5 = FragmentContextView.W0;
                        VoIPService sharedInstance = VoIPService.getSharedInstance();
                        if (sharedInstance != null) {
                            if (sharedInstance.groupCall != null) {
                                k5.a(sharedInstance.getAccount());
                                qe2 qe2Var = sharedInstance.groupCall;
                                TLRPC.Chat chat = sharedInstance.getChat();
                                TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) qe2Var.d.f(sharedInstance.getSelfId());
                                if (groupCallParticipant != null && !groupCallParticipant.can_self_unmute && groupCallParticipant.muted && !se2.w(14, chat)) {
                                }
                            }
                            boolean z2 = !sharedInstance.isMicMute();
                            fragmentContextView.P = z2;
                            sharedInstance.setMicMute(z2, false, true);
                            if (fragmentContextView.E.L(fragmentContextView.P ? 15 : 29)) {
                                boolean z3 = fragmentContextView.P;
                                d99 d99Var = fragmentContextView.E;
                                if (z3) {
                                    d99Var.I(0);
                                } else {
                                    d99Var.I(14);
                                }
                            }
                            fragmentContextView.y.d();
                            svb.F0().c(true);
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
        b6 b6Var = new b6(getContext(), (byte) 14);
        this.s = b6Var;
        addView(b6Var, n0f.d(-1, -2.0f, 48, 96.0f, 3.0f, 96.0f, 0.0f));
        setOnClickListener(new View.OnClickListener(this) { // from class: qs4
            public final /* synthetic */ FragmentContextView b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                qe2 groupCall;
                int i32;
                long j;
                TL_stories.StoryItem t;
                byte b32 = b;
                boolean z = false;
                FragmentContextView fragmentContextView = this.b;
                switch (b32) {
                    case 0:
                        float[] fArr = FragmentContextView.W0;
                        q02 q02Var = fragmentContextView.n;
                        nvb nvbVar2 = fragmentContextView.q0;
                        e eVar = fragmentContextView.h;
                        if (fragmentContextView.U == 2) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, nvbVar2, eVar.getParentActivity());
                            String M0 = fg6.M0(2131744434, null);
                            wd wdVar = alertDialog$Builder.a;
                            wdVar.S = M0;
                            if (eVar instanceof xl3) {
                                wdVar.U = fg6.M0(2131744436, null);
                            } else {
                                TLRPC.Chat f = q02Var.f();
                                TLRPC.User i42 = q02Var.i();
                                if (f != null) {
                                    wdVar.U = ul.U2(fg6.a0("StopLiveLocationAlertToGroupText", null, 2131744435, f.title));
                                } else if (i42 != null) {
                                    wdVar.U = ul.U2(fg6.a0("StopLiveLocationAlertToUserText", null, 2131744433, ijc.k(i42, true)));
                                } else {
                                    wdVar.U = fg6.M0(2131754105, null);
                                }
                            }
                            alertDialog$Builder.j(fg6.M0(2131744440, null), new ps4(fragmentContextView));
                            alertDialog$Builder.g(fg6.M0(2131752563, null), null);
                            alertDialog$Builder.o();
                            TextView textView = (TextView) wdVar.f(-1);
                            if (textView != null) {
                                qwb.X(textView, svb.q7, nvbVar2);
                                break;
                            }
                        } else {
                            MediaController.z().m(true, true, false, false);
                            break;
                        }
                        break;
                    case 1:
                        float[] fArr2 = FragmentContextView.W0;
                        q02 q02Var2 = fragmentContextView.n;
                        nvb nvbVar3 = fragmentContextView.q0;
                        e eVar2 = fragmentContextView.h;
                        int i52 = fragmentContextView.U;
                        if (i52 == 6) {
                            ne6 ne6Var = ne6.N;
                            if (ne6Var != null) {
                                long j2 = ne6Var.b;
                                int i6 = ne6Var.e;
                                if (i6 != uic.t0) {
                                    LaunchActivity launchActivity = LaunchActivity.H1;
                                    if (launchActivity != null) {
                                        launchActivity.N0(i6);
                                    }
                                }
                                e S = LaunchActivity.S();
                                if (S != null && (t = qh7.s1(i6).O1().t(ne6Var.c, j2)) != null) {
                                    t.dialogId = j2;
                                    S.getOrCreateStoryViewer(i6).E(i6, fragmentContextView.getContext(), t, null);
                                    break;
                                }
                            }
                        } else if (i52 == 0) {
                            k97 k97Var = MediaController.z().v0;
                            if (eVar2 != null && k97Var != null) {
                                if (k97Var.J3()) {
                                    Activity X = ul.X(fragmentContextView.getContext());
                                    if (X instanceof LaunchActivity) {
                                        new l30(X, nvbVar3).show();
                                        break;
                                    } else if (ul.E1(LaunchActivity.H1)) {
                                        new l30(LaunchActivity.H1, nvbVar3).show();
                                        break;
                                    }
                                } else if (k97.B0(k97Var.k) == (q02Var2 != null ? q02Var2.a() : 0L)) {
                                    fragmentContextView.n.k(k97Var.f1(), 0, false, 0, true, 0);
                                    break;
                                } else {
                                    long B0 = k97.B0(k97Var.k);
                                    Bundle bundle = new Bundle();
                                    if (ai3.B(B0)) {
                                        bundle.putInt("enc_id", (int) (B0 & 4294967295L));
                                    } else if (ai3.D(B0)) {
                                        bundle.putLong("user_id", B0);
                                    } else {
                                        bundle.putLong("chat_id", -B0);
                                    }
                                    bundle.putInt("message_id", k97Var.f1());
                                    eVar2.presentFragment(new gw1(bundle), eVar2 instanceof gw1);
                                    break;
                                }
                            }
                        } else if (i52 == 1) {
                            fragmentContextView.getContext().startActivity(new Intent(fragmentContextView.getContext(), (Class<?>) LaunchActivity.class).setAction("voip"));
                            break;
                        } else if (i52 == 2) {
                            int i7 = uic.t0;
                            if (q02Var2 != null) {
                                j = q02Var2.a();
                                i32 = eVar2.getCurrentAccount();
                            } else {
                                if (zh6.g() == 1) {
                                    for (int i8 = 0; i8 < 4; i8++) {
                                        if (!zh6.f(i8).J.isEmpty()) {
                                            yh6 yh6Var = (yh6) zh6.f(i8).J.get(0);
                                            j = yh6Var.a;
                                            i32 = yh6Var.h.K1;
                                        }
                                    }
                                }
                                i32 = i7;
                                j = 0;
                            }
                            if (j != 0) {
                                fragmentContextView.k(zh6.f(i32).h(j));
                                break;
                            } else {
                                eVar2.showDialog(new nra(fragmentContextView.getContext(), new ps4(fragmentContextView), nvbVar3));
                                break;
                            }
                        } else if (i52 != 3) {
                            if (i52 != 4) {
                                if (i52 == 5) {
                                    gw1 gw1Var = (gw1) eVar2;
                                    if (eVar2.getSendMessagesHelper().A(gw1Var.a()) != null) {
                                        nt5 nt5Var = new nt5(fragmentContextView.getContext(), null, gw1Var, nvbVar3);
                                        nt5Var.G0 = new o1(fragmentContextView, (byte) 22);
                                        eVar2.showDialog(nt5Var);
                                        fragmentContextView.c(false);
                                        break;
                                    }
                                }
                            } else if (eVar2.getParentActivity() != null && (groupCall = q02Var2.getGroupCall()) != null) {
                                TLRPC.Chat M02 = eVar2.getMessagesController().M0(Long.valueOf(groupCall.c));
                                TLRPC.GroupCall groupCall2 = groupCall.b;
                                if (groupCall2 != null && !groupCall2.rtmp_stream) {
                                    z = true;
                                }
                                xsc.l(M02, null, false, Boolean.valueOf(z), eVar2.getParentActivity(), eVar2, eVar2.getAccountInstance());
                                break;
                            }
                        } else if (VoIPService.getSharedInstance() != null && (fragmentContextView.getContext() instanceof LaunchActivity)) {
                            td5.N0((LaunchActivity) fragmentContextView.getContext(), k5.a(VoIPService.getSharedInstance().getAccount()), null, null, false, null);
                            break;
                        }
                        break;
                    case 2:
                        float[] fArr3 = FragmentContextView.W0;
                        if (fragmentContextView.U == 0) {
                            if (MediaController.z().G()) {
                                MediaController.z().V(MediaController.z().v0);
                                break;
                            } else {
                                MediaController.z().U(MediaController.z().v0, true);
                                break;
                            }
                        }
                        break;
                    case 3:
                        float[] fArr4 = FragmentContextView.W0;
                        fragmentContextView.callOnClick();
                        break;
                    default:
                        float[] fArr5 = FragmentContextView.W0;
                        VoIPService sharedInstance = VoIPService.getSharedInstance();
                        if (sharedInstance != null) {
                            if (sharedInstance.groupCall != null) {
                                k5.a(sharedInstance.getAccount());
                                qe2 qe2Var = sharedInstance.groupCall;
                                TLRPC.Chat chat = sharedInstance.getChat();
                                TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) qe2Var.d.f(sharedInstance.getSelfId());
                                if (groupCallParticipant != null && !groupCallParticipant.can_self_unmute && groupCallParticipant.muted && !se2.w(14, chat)) {
                                }
                            }
                            boolean z2 = !sharedInstance.isMicMute();
                            fragmentContextView.P = z2;
                            sharedInstance.setMicMute(z2, false, true);
                            if (fragmentContextView.E.L(fragmentContextView.P ? 15 : 29)) {
                                boolean z3 = fragmentContextView.P;
                                d99 d99Var = fragmentContextView.E;
                                if (z3) {
                                    d99Var.I(0);
                                } else {
                                    d99Var.I(14);
                                }
                            }
                            fragmentContextView.y.d();
                            svb.F0().c(true);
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
        setLeftMargin(this.T0);
    }

    public final void c(boolean z) {
        int i;
        q02 q02Var = this.n;
        if (q02Var != null) {
            byte b = 3;
            if (this.T && ((i = this.U) == 1 || i == 3)) {
                return;
            }
            b();
            org.telegram.ui.ActionBar.e eVar = this.h;
            mea A = eVar.getSendMessagesHelper().A(q02Var.a());
            View fragmentView = eVar.getFragmentView();
            if (!z && fragmentView != null && (fragmentView.getParent() == null || ((View) fragmentView.getParent()).getVisibility() != 0)) {
                z = true;
            }
            Dialog visibleDialog = eVar.getVisibleDialog();
            if ((j() || q02Var.o() || ((visibleDialog instanceof nt5) && !((nt5) visibleDialog).I)) && A != null) {
                A = null;
            }
            io ioVar = this.u0;
            if (A == null) {
                if (!this.T || ((!z || this.U != -1) && this.U != 5)) {
                    int i2 = this.U;
                    if (i2 == -1 || i2 == 5) {
                        this.T = false;
                        setVisibility(8);
                        return;
                    }
                    return;
                }
                this.T = false;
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
                ioVar.d();
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.f = animatorSet2;
                animatorSet2.playTogether(ObjectAnimator.ofFloat(this, "topPadding", 0.0f));
                this.f.setDuration(220L);
                this.f.setInterpolator(n63.f);
                this.f.addListener(new ts4(this, b));
                this.f.start();
                return;
            }
            if (this.U != 5 && this.f != null && !z) {
                this.z0 = true;
                return;
            }
            r(5);
            if (z && this.S == 0.0f) {
                setTopPadding(ul.N(getStyleHeight()));
                at4 at4Var = this.p0;
                if (at4Var != null) {
                    ((pma) at4Var).b(true);
                    ((pma) this.p0).b(false);
                }
            }
            if (!this.T) {
                if (!z) {
                    AnimatorSet animatorSet3 = this.f;
                    if (animatorSet3 != null) {
                        animatorSet3.cancel();
                        this.f = null;
                    }
                    ioVar.d();
                    this.f = new AnimatorSet();
                    at4 at4Var2 = this.p0;
                    if (at4Var2 != null) {
                        ((pma) at4Var2).b(true);
                    }
                    this.f.playTogether(ObjectAnimator.ofFloat(this, "topPadding", ul.N(getStyleHeight())));
                    this.f.setDuration(200L);
                    this.f.addListener(new ts4(this, (byte) 4));
                    this.f.start();
                }
                this.T = true;
                setVisibility(0);
            }
            int i3 = this.Q;
            int i4 = A.l;
            if (i3 != i4) {
                this.Q = i4;
                this.d.b(ul.U2(fg6.a0("ImportUploading", null, 2131748969, Integer.valueOf(i4))), false);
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
        boolean z2 = eVar instanceof xl3;
        byte b = 0;
        boolean i = z2 ? zh6.g() != 0 : zh6.f(eVar.getCurrentAccount()).i(this.n.a());
        lw3 lw3Var = this.t0;
        if (!i) {
            this.s0 = -1;
            ul.r(lw3Var);
            if (this.T || z) {
                this.T = false;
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
                this.f.addListener(new ts4(this, (byte) 11));
                this.f.start();
                return;
            }
            return;
        }
        b();
        r(2);
        this.b.setImageDrawable(new ula(getContext(), 1));
        if (z && this.S == 0.0f) {
            setTopPadding(ul.N(getStyleHeight()));
        }
        if (!this.T) {
            if (!z) {
                AnimatorSet animatorSet3 = this.f;
                if (animatorSet3 != null) {
                    animatorSet3.cancel();
                    this.f = null;
                }
                AnimatorSet animatorSet4 = new AnimatorSet();
                this.f = animatorSet4;
                animatorSet4.playTogether(ObjectAnimator.ofFloat(this, "topPadding", ul.N(getStyleHeight())));
                this.f.setDuration(200L);
                this.f.addListener(new ts4(this, b));
                this.f.start();
            }
            this.T = true;
            setVisibility(0);
        }
        if (!z2) {
            lw3Var.run();
            f();
            return;
        }
        String M02 = fg6.M0(2131748584, null);
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < 4; i2++) {
            arrayList.addAll(zh6.f(i2).J);
        }
        if (arrayList.size() == 1) {
            yh6 yh6Var = (yh6) arrayList.get(0);
            long B0 = k97.B0(yh6Var.h.k);
            boolean D = ai3.D(B0);
            k97 k97Var = yh6Var.h;
            if (D) {
                G = ijc.k(qh7.s1(k97Var.K1).X1(Long.valueOf(B0)), true);
                M0 = fg6.M0(2131753950, null);
            } else {
                TLRPC.Chat M03 = qh7.s1(k97Var.K1).M0(Long.valueOf(-B0));
                G = M03 != null ? M03.title : "";
                M0 = fg6.M0(2131753949, null);
            }
        } else {
            G = fg6.G(arrayList.size(), "Chats", new Object[0]);
            M0 = fg6.M0(2131753948, null);
        }
        String format = String.format(M0, M02, G);
        int indexOf = format.indexOf(M02);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(format);
        int i3 = 0;
        while (i3 < 2) {
            ws4 ws4Var = this.d;
            TextView textView = i3 == 0 ? ws4Var.getTextView() : ws4Var.getNextTextView();
            if (textView != null) {
                textView.setEllipsize(TextUtils.TruncateAt.END);
            }
            i3++;
        }
        spannableStringBuilder.setSpan(new vfc(ul.o(), svb.w0(svb.t7, this.q0)), indexOf, M02.length() + indexOf, 18);
        this.d.b(spannableStringBuilder, false);
    }

    @Override // ut7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        VoIPService sharedInstance;
        TLRPC.GroupCallParticipant groupCallParticipant;
        if (i == yt7.I4) {
            d(false);
            return;
        }
        if (i == yt7.H2) {
            e(false);
            return;
        }
        int i3 = yt7.K4;
        q02 q02Var = this.n;
        if (i == i3) {
            if (q02Var != null) {
                if (q02Var.a() == ((Long) objArr[0]).longValue()) {
                    f();
                    return;
                }
                return;
            }
            return;
        }
        if (i == yt7.j2 || i == yt7.i2 || i == yt7.h2 || i == yt7.E2) {
            int i4 = this.U;
            if (i4 == 1 || i4 == 3 || i4 == 4) {
                a(false);
            }
            g(false);
            return;
        }
        int i5 = yt7.w2;
        if (i == i5 || i == yt7.x2 || i == yt7.G2) {
            a(false);
            if (this.U != 3 || (sharedInstance = VoIPService.getSharedInstance()) == null || sharedInstance.groupCall == null) {
                return;
            }
            if (i == i5) {
                sharedInstance.registerStateListener(this);
            }
            int callState = sharedInstance.getCallState();
            if (callState == 1 || callState == 2 || callState == 6 || callState == 5 || this.y == null || (groupCallParticipant = (TLRPC.GroupCallParticipant) sharedInstance.groupCall.d.f(sharedInstance.getSelfId())) == null || groupCallParticipant.can_self_unmute || !groupCallParticipant.muted || se2.w(14, sharedInstance.getChat())) {
                return;
            }
            sharedInstance.setMicMute(true, false, false);
            long uptimeMillis = SystemClock.uptimeMillis();
            this.y.dispatchTouchEvent(MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0));
            return;
        }
        if (i == yt7.D2) {
            b();
            if (this.T && this.U == 4) {
                qe2 groupCall = q02Var.getGroupCall();
                if (groupCall != null && this.e != null) {
                    if (groupCall.k()) {
                        this.e.b(fg6.W(4, groupCall.b.schedule_date, true), false);
                    } else {
                        TLRPC.GroupCall groupCall2 = groupCall.b;
                        int i6 = groupCall2.participants_count;
                        ws4 ws4Var = this.e;
                        boolean z = groupCall2.rtmp_stream;
                        if (i6 == 0) {
                            ws4Var.b(fg6.M0(z ? 2131743129 : 2131748358, null), false);
                        } else {
                            ws4Var.b(fg6.G(i6, z ? "ViewersWatching" : "Participants", new Object[0]), false);
                        }
                    }
                }
                o(true);
                return;
            }
            return;
        }
        if (i == yt7.x1) {
            int i7 = this.U;
            if (i7 == 1 || i7 == 3 || i7 == 4) {
                a(false);
            }
            c(false);
            return;
        }
        if (i == yt7.O4) {
            q(true);
            return;
        }
        int i8 = yt7.S4;
        ic1 ic1Var = this.a;
        if (i == i8) {
            if (VoIPService.getSharedInstance() == null || VoIPService.getSharedInstance().isMicMute()) {
                this.N0 = 0.0f;
            } else {
                this.N0 = Math.min(8500.0f, ((Float) objArr[0]).floatValue() * 4000.0f) / 8500.0f;
            }
            if (VoIPService.getSharedInstance() != null) {
                svb.F0().a(Math.max(this.M0, this.N0));
                ic1Var.f(Math.max(this.M0, this.N0));
                return;
            }
            return;
        }
        if (i != yt7.T4) {
            if (i == yt7.g2 && this.U == 0) {
                invalidate();
                return;
            }
            return;
        }
        b();
        this.M0 = Math.max(0.0f, Math.min((((Float) objArr[0]).floatValue() * 15.0f) / 80.0f, 1.0f));
        if (VoIPService.getSharedInstance() == null || VoIPService.getSharedInstance().isMicMute()) {
            this.N0 = 0.0f;
        }
        if (VoIPService.getSharedInstance() != null) {
            svb.F0().a(Math.max(this.M0, this.N0));
            ic1Var.f(Math.max(this.M0, this.N0));
        }
        this.b0.invalidate();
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
        bt4 bt4Var;
        k97 k97Var;
        if (this.r != null) {
            if (!this.R0 || getVisibility() == 0) {
                int i2 = this.U;
                float f12 = 1.0f;
                if (i2 == 3 || i2 == 1) {
                    svb.F0().c(this.P0);
                    this.a.h(this.P0);
                    getStyleHeight();
                    Typeface typeface = ul.a;
                    q F0 = svb.F0();
                    float measuredWidth = getMeasuredWidth();
                    float measuredHeight = getMeasuredHeight();
                    Paint paint = F0.m;
                    int i3 = 0;
                    while (true) {
                        bt4[] bt4VarArr = F0.a;
                        if (i3 >= bt4VarArr.length) {
                            break;
                        }
                        bt4 bt4Var2 = bt4VarArr[i3];
                        int i4 = bt4Var2.i;
                        if (i4 == 0) {
                            if (bt4Var2.j != svb.x0(null, bt4Var2.m, false) || bt4Var2.k != svb.x0(null, bt4Var2.n, false)) {
                                bt4Var2.a();
                            }
                        } else if (i4 == 1) {
                            if (bt4Var2.j != svb.x0(null, bt4Var2.o, false) || bt4Var2.k != svb.x0(null, bt4Var2.p, false)) {
                                bt4Var2.a();
                            }
                        } else if (i4 == 3 && (bt4Var2.j != svb.x0(null, bt4Var2.q, false) || bt4Var2.k != svb.x0(null, bt4Var2.r, false))) {
                            bt4Var2.a();
                        }
                        i3++;
                    }
                    boolean z5 = F0.l.size() > 0;
                    if (0.0f <= measuredHeight) {
                        bt4 bt4Var3 = F0.b;
                        if (bt4Var3 != null && (bt4Var = F0.c) != null) {
                            int i5 = bt4Var.i;
                            int i6 = bt4Var3.i;
                            if ((i6 == 1 && i5 == 0) || (i5 == 1 && i6 == 0)) {
                                z = true;
                                boolean z6 = z5;
                                if (z5) {
                                    f2 = 0.0f;
                                    j = 0;
                                } else {
                                    long elapsedRealtime = SystemClock.elapsedRealtime();
                                    f2 = 0.0f;
                                    long j3 = elapsedRealtime - F0.j;
                                    F0.j = elapsedRealtime;
                                    if (j3 > 20) {
                                        j3 = 17;
                                    }
                                    j = j3;
                                    if (j3 < 3) {
                                        z2 = false;
                                        float f13 = 0.0f;
                                        if (z2) {
                                            float f14 = F0.g;
                                            float f15 = F0.e;
                                            if (f14 != f15) {
                                                float f16 = F0.h;
                                                float f17 = (j * f16) + f15;
                                                F0.e = f17;
                                                if (f16 > 0.0f) {
                                                    if (f17 > f14) {
                                                        F0.e = f14;
                                                    }
                                                } else if (f17 < f14) {
                                                    F0.e = f14;
                                                }
                                                invalidate();
                                            }
                                            float f18 = F0.g;
                                            float f19 = F0.f;
                                            if (f18 != f19) {
                                                float f20 = F0.i;
                                                float f21 = (j * f20) + f19;
                                                F0.f = f21;
                                                if (f20 > 0.0f) {
                                                    if (f21 > f18) {
                                                        F0.f = f18;
                                                    }
                                                } else if (f21 < f18) {
                                                    F0.f = f18;
                                                }
                                                invalidate();
                                            }
                                            if (F0.c != null) {
                                                float f22 = (j / 250.0f) + F0.k;
                                                F0.k = f22;
                                                if (f22 > 1.0f) {
                                                    F0.k = 1.0f;
                                                    F0.c = null;
                                                }
                                                invalidate();
                                            }
                                        }
                                        i = 0;
                                        while (i < 2) {
                                            if (i != 0) {
                                                bt4 bt4Var4 = F0.b;
                                                if (bt4Var4 == null) {
                                                    break;
                                                }
                                                f3 = f12;
                                                float f23 = F0.c != null ? F0.k : f3;
                                                if (z2) {
                                                    f6 = 0.0f;
                                                    int i7 = (int) (measuredHeight - f2);
                                                    int i8 = (int) (measuredWidth - 0.0f);
                                                    float f24 = f13;
                                                    float f25 = F0.e;
                                                    f4 = f23;
                                                    Matrix matrix = bt4Var4.h;
                                                    z3 = z2;
                                                    int i9 = bt4Var4.i;
                                                    if (i9 == 2) {
                                                        f5 = measuredWidth;
                                                        z4 = z;
                                                    } else {
                                                        float f26 = bt4Var4.e;
                                                        if (f26 == f24 || bt4Var4.f >= f26) {
                                                            SecureRandom secureRandom = Utilities.b;
                                                            f8 = f25;
                                                            bt4Var4.e = secureRandom.nextInt(700) + 500;
                                                            bt4Var4.f = f24;
                                                            if (bt4Var4.a == -1.0f) {
                                                                z4 = z;
                                                                if (i9 == 3) {
                                                                    f5 = measuredWidth;
                                                                    f9 = 100.0f;
                                                                    bt4Var4.a = ez6.d(secureRandom.nextInt(100), 0.05f, 100.0f, -0.3f);
                                                                    bt4Var4.b = ez6.d(secureRandom.nextInt(100), 0.05f, 100.0f, 0.7f);
                                                                } else {
                                                                    f5 = measuredWidth;
                                                                    f9 = 100.0f;
                                                                    if (i9 == 0) {
                                                                        bt4Var4.a = ez6.d(secureRandom.nextInt(100), 0.2f, 100.0f, -0.3f);
                                                                        bt4Var4.b = ez6.d(secureRandom.nextInt(100), 0.3f, 100.0f, 0.7f);
                                                                    } else {
                                                                        bt4Var4.a = f10.B(secureRandom.nextInt(100), 100.0f, 0.2f, 1.1f);
                                                                        bt4Var4.b = (secureRandom.nextInt(100) * 4.0f) / 100.0f;
                                                                    }
                                                                }
                                                            } else {
                                                                f5 = measuredWidth;
                                                                z4 = z;
                                                                f9 = 100.0f;
                                                            }
                                                            bt4Var4.c = bt4Var4.a;
                                                            bt4Var4.d = bt4Var4.b;
                                                            if (i9 == 3) {
                                                                bt4Var4.a = ez6.d(secureRandom.nextInt(100), 0.05f, f9, -0.3f);
                                                                bt4Var4.b = ez6.d(secureRandom.nextInt(100), 0.05f, f9, 0.7f);
                                                            } else if (i9 == 0) {
                                                                bt4Var4.a = ez6.d(secureRandom.nextInt(100), 0.2f, f9, -0.3f);
                                                                bt4Var4.b = ez6.d(secureRandom.nextInt(100), 0.3f, f9, 0.7f);
                                                            } else {
                                                                bt4Var4.a = f10.B(secureRandom.nextInt(100), f9, 0.2f, 1.1f);
                                                                bt4Var4.b = (secureRandom.nextInt(100) * 4.0f) / f9;
                                                            }
                                                        } else {
                                                            f8 = f25;
                                                            f5 = measuredWidth;
                                                            z4 = z;
                                                        }
                                                        float f27 = j;
                                                        float f28 = (f27 * 0.02f * f8) + (f27 * f3) + bt4Var4.f;
                                                        bt4Var4.f = f28;
                                                        float f29 = bt4Var4.e;
                                                        if (f28 > f29) {
                                                            bt4Var4.f = f29;
                                                            f28 = f29;
                                                        }
                                                        float interpolation = n63.g.getInterpolation(f28 / f29);
                                                        float f30 = i8;
                                                        float f31 = bt4Var4.c;
                                                        float f32 = ((((bt4Var4.a - f31) * interpolation) + f31) * f30) - 200.0f;
                                                        float f33 = bt4Var4.d;
                                                        float f34 = ((((bt4Var4.b - f33) * interpolation) + f33) * i7) - 200.0f;
                                                        float f35 = (f30 / 400.0f) * ((i9 == 0 || i9 == 3) ? 3.0f : 1.5f);
                                                        matrix.reset();
                                                        matrix.postTranslate(f32, f34);
                                                        matrix.postScale(f35, f35, f32 + 200.0f, f34 + 200.0f);
                                                        bt4Var4.g.setLocalMatrix(matrix);
                                                    }
                                                } else {
                                                    f4 = f23;
                                                    z3 = z2;
                                                    f5 = measuredWidth;
                                                    z4 = z;
                                                    f6 = 0.0f;
                                                }
                                                F0.b.b(paint);
                                                f7 = f4;
                                            } else {
                                                bt4 bt4Var5 = F0.c;
                                                if (bt4Var5 == null) {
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
                                                    f7 = f12 - F0.k;
                                                    bt4Var5.b(paint);
                                                    f3 = f12;
                                                    z3 = z2;
                                                    f5 = measuredWidth;
                                                    z4 = z;
                                                    f6 = 0.0f;
                                                }
                                            }
                                            if (i != 1) {
                                                paint.setAlpha(yt7.d4);
                                            } else if (z4) {
                                                paint.setAlpha(yt7.d4);
                                            } else {
                                                paint.setAlpha((int) (255.0f * f7));
                                            }
                                            if (i == 1 && z4) {
                                                F0.n.rewind();
                                                f10 = f2;
                                                float f36 = f6;
                                                float f37 = f5;
                                                F0.n.addCircle(f5 - ul.M(18.0f), iq1.y(measuredHeight, f10, 2.0f, f10), xg4.z(f37, f36, 1.1f, f7), Path.Direction.CW);
                                                canvas.save();
                                                canvas.clipPath(F0.n);
                                                measuredWidth = f37;
                                                j2 = j;
                                                f11 = 0.0f;
                                                canvas.drawRoundRect(f36, f10, measuredWidth, measuredHeight, ul.M(18.0f), ul.M(18.0f), paint);
                                                canvas.restore();
                                            } else {
                                                j2 = j;
                                                f10 = f2;
                                                measuredWidth = f5;
                                                f11 = 0.0f;
                                                canvas.drawRoundRect(f6, f10, measuredWidth, measuredHeight, ul.M(18.0f), ul.M(18.0f), paint);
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
                if (this.U == 0 && (k97Var = MediaController.z().v0) != null) {
                    float f38 = -ul.O(f);
                    float T1 = ul.T1(f38, ul.O(f) + getMeasuredWidth(), k97Var.b0);
                    float measuredHeight2 = getMeasuredHeight();
                    float O = measuredHeight2 - ul.O(2.0f);
                    int w0 = svb.w0(svb.Wl, this.q0);
                    Paint paint2 = this.Q0;
                    paint2.setColor(w0);
                    canvas.drawRoundRect(f38, O, T1, measuredHeight2, ul.O(f), ul.O(f), paint2);
                }
                this.P0 = true;
            }
        }
    }

    public final void e(boolean z) {
        View fragmentView = this.h.getFragmentView();
        if (!z && fragmentView != null && (fragmentView.getParent() == null || ((View) fragmentView.getParent()).getVisibility() != 0)) {
            z = true;
        }
        ne6 ne6Var = ne6.N;
        io ioVar = this.u0;
        byte b = 6;
        if (ne6Var != null) {
            b();
            int i = this.U;
            if (6 != i && this.f != null && !z) {
                this.x0 = true;
                return;
            }
            if (6 != i && this.T && !z) {
                AnimatorSet animatorSet = this.f;
                if (animatorSet != null) {
                    animatorSet.cancel();
                    this.f = null;
                }
                ioVar.d();
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.f = animatorSet2;
                animatorSet2.playTogether(ObjectAnimator.ofFloat(this, "topPadding", 0.0f));
                this.f.setDuration(220L);
                this.f.setInterpolator(n63.f);
                this.f.addListener(new ts4(this, b));
                this.f.start();
                return;
            }
            r(6);
            if (this.T) {
                setTopPadding(ul.N(getStyleHeight()));
                setVisibility(0);
            } else {
                if (z) {
                    setTopPadding(ul.N(getStyleHeight()));
                    n();
                } else {
                    AnimatorSet animatorSet3 = this.f;
                    if (animatorSet3 != null) {
                        animatorSet3.cancel();
                        this.f = null;
                    }
                    this.f = new AnimatorSet();
                    this.v0.d();
                    this.f.playTogether(ObjectAnimator.ofFloat(this, "topPadding", ul.N(getStyleHeight())));
                    this.f.setDuration(220L);
                    this.f.setInterpolator(n63.f);
                    this.f.addListener(new ts4(this, (byte) 7));
                    this.f.start();
                }
                this.T = true;
                setVisibility(0);
            }
        } else {
            boolean z2 = this.T;
            if (z2 && ((z && this.U == -1) || this.U == 6)) {
                this.T = false;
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
                    ioVar.d();
                    AnimatorSet animatorSet5 = new AnimatorSet();
                    this.f = animatorSet5;
                    animatorSet5.playTogether(ObjectAnimator.ofFloat(this, "topPadding", 0.0f));
                    this.f.setDuration(220L);
                    this.f.setInterpolator(n63.f);
                    this.f.addListener(new ts4(this, (byte) 5));
                    this.f.start();
                }
            } else if (z2 && this.U == -1) {
                this.T = false;
                setVisibility(8);
            }
        }
        ne6 ne6Var2 = ne6.N;
        if (ne6Var2 == null || this.U != 6) {
            return;
        }
        ws4 ws4Var = this.d;
        TLRPC.GroupCall groupCall = ne6Var2.s;
        ws4Var.setText(fg6.H(',', "LiveStoryTopPanelWatching", Math.max(1, groupCall != null ? groupCall.participants_count : 0)));
    }

    public final void f() {
        int i;
        TLRPC.User user;
        int i2;
        String format;
        q02 q02Var = this.n;
        if (q02Var == null || this.d == null) {
            return;
        }
        b();
        long a = q02Var.a();
        int currentAccount = this.h.getCurrentAccount();
        ArrayList arrayList = (ArrayList) zh6.f(currentAccount).c.f(a);
        byte b = 2;
        if (!this.r0) {
            zh6 f = zh6.f(currentAccount);
            qm6 qm6Var = f.H;
            if (qm6Var.h(a) < 0) {
                qm6Var.k(a, Boolean.TRUE);
                TLRPC.TL_messages_getRecentLocations tL_messages_getRecentLocations = new TLRPC.TL_messages_getRecentLocations();
                tL_messages_getRecentLocations.peer = f.getMessagesController().j1(a);
                tL_messages_getRecentLocations.limit = 100;
                f.getConnectionsManager().sendRequest(tL_messages_getRecentLocations, new ax2(f, a, b));
            }
            this.r0 = true;
        }
        if (arrayList != null) {
            long e = uic.h(currentAccount).e();
            int currentTime = ConnectionsManager.getInstance(currentAccount).getCurrentTime();
            user = null;
            i2 = 0;
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                TLRPC.Message message = (TLRPC.Message) arrayList.get(i3);
                TLRPC.MessageMedia messageMedia = message.media;
                if (messageMedia != null && message.date + messageMedia.period > currentTime) {
                    long C1 = k97.C1(message.from_id);
                    if (user == null && C1 != e) {
                        user = qh7.s1(currentAccount).X1(Long.valueOf(C1));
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
        if (this.s0 != i2) {
            this.s0 = i2;
            String M0 = fg6.M0(2131748584, null);
            if (i2 == 0) {
                format = M0;
            } else {
                int i4 = i2 - 1;
                if (!zh6.f(currentAccount).i(a)) {
                    int i5 = i;
                    if (i4 != 0) {
                        String k = ijc.k(user, true);
                        String G = fg6.G(i4, "AndOther", new Object[i5]);
                        Object[] objArr = new Object[3];
                        objArr[i5] = M0;
                        objArr[1] = k;
                        objArr[2] = G;
                        format = String.format("%1$s - %2$s %3$s", objArr);
                    } else {
                        String k2 = ijc.k(user, true);
                        Object[] objArr2 = new Object[2];
                        objArr2[i5] = M0;
                        objArr2[1] = k2;
                        format = String.format("%1$s - %2$s", objArr2);
                    }
                } else if (i4 == 0) {
                    String M02 = fg6.M0(2131752142, null);
                    Object[] objArr3 = new Object[2];
                    objArr3[i] = M0;
                    objArr3[1] = M02;
                    format = String.format("%1$s - %2$s", objArr3);
                } else if (i4 != 1 || user == null) {
                    String M03 = fg6.M0(2131752142, null);
                    int i6 = i;
                    String G2 = fg6.G(i4, "AndOther", new Object[i6]);
                    Object[] objArr4 = new Object[3];
                    objArr4[i6] = M0;
                    objArr4[1] = M03;
                    objArr4[2] = G2;
                    format = String.format("%1$s - %2$s %3$s", objArr4);
                } else {
                    Object[] objArr5 = new Object[1];
                    objArr5[i] = ijc.k(user, true);
                    String a0 = fg6.a0("SharingYouAndOtherName", null, 2131745041, objArr5);
                    Object[] objArr6 = new Object[2];
                    objArr6[i] = M0;
                    objArr6[1] = a0;
                    format = String.format("%1$s - %2$s", objArr6);
                }
            }
            if (format.equals(this.V)) {
                return;
            }
            this.V = format;
            int indexOf = format.indexOf(M0);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(format);
            int i7 = 0;
            while (i7 < 2) {
                ws4 ws4Var = this.d;
                TextView textView = i7 == 0 ? ws4Var.getTextView() : ws4Var.getNextTextView();
                if (textView != null) {
                    textView.setEllipsize(TextUtils.TruncateAt.END);
                }
                i7++;
            }
            if (indexOf >= 0) {
                spannableStringBuilder.setSpan(new vfc(ul.o(), svb.w0(svb.t7, this.q0)), indexOf, M0.length() + indexOf, 18);
            }
            this.d.b(spannableStringBuilder, false);
        }
    }

    public final void g(boolean z) {
        SpannableStringBuilder spannableStringBuilder;
        boolean z2 = true;
        if (this.T) {
            int i = this.U;
            if (i == 1 || i == 3) {
                return;
            }
            if ((i == 4 || i == 5) && !j()) {
                return;
            }
        }
        k97 k97Var = MediaController.z().v0;
        View fragmentView = this.h.getFragmentView();
        boolean z3 = (z || fragmentView == null || (fragmentView.getParent() != null && ((View) fragmentView.getParent()).getVisibility() == 0)) ? z : true;
        boolean z4 = this.T;
        io ioVar = this.u0;
        if (k97Var == null || k97Var.f1() == 0 || k97.L4(k97Var.k)) {
            this.R = null;
            boolean z5 = (!this.a0 || VoIPService.getSharedInstance() == null || VoIPService.getSharedInstance().isHangingUp() || VoIPService.getSharedInstance().getCallState() == 15 || af5.d()) ? false : true;
            boolean z6 = z5;
            z6 = z5;
            if (!j() && !z5) {
                q02 q02Var = this.n;
                z6 = z5;
                if (q02Var != null) {
                    z6 = z5;
                    if (!af5.d()) {
                        qe2 groupCall = q02Var.getGroupCall();
                        z6 = groupCall != null && groupCall.A();
                    }
                }
            }
            if (z6) {
                a(false);
                return;
            }
            if (!this.T) {
                setVisibility(8);
                return;
            }
            t7 t7Var = this.G;
            if (t7Var != null && t7Var.y()) {
                this.G.U(null, null);
            }
            this.T = false;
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
            ioVar.d();
            AnimatorSet animatorSet2 = new AnimatorSet();
            this.f = animatorSet2;
            animatorSet2.playTogether(ObjectAnimator.ofFloat(this, "topPadding", 0.0f));
            this.f.setDuration(200L);
            at4 at4Var = this.p0;
            if (at4Var != null) {
                ((pma) at4Var).b(true);
            }
            this.f.addListener(new ts4(this, z2 ? 1 : 0));
            this.f.start();
            return;
        }
        b();
        int i2 = this.U;
        if (i2 != 0 && this.f != null && !z3) {
            this.y0 = true;
            return;
        }
        r(0);
        if (z3 && this.S == 0.0f) {
            setTopPadding(ul.N(getStyleHeight()));
            at4 at4Var2 = this.p0;
            if (at4Var2 != null) {
                ((pma) at4Var2).b(true);
                ((pma) this.p0).b(false);
            }
        }
        byte b = 2;
        if (!this.T) {
            if (!z3) {
                AnimatorSet animatorSet3 = this.f;
                if (animatorSet3 != null) {
                    animatorSet3.cancel();
                    this.f = null;
                }
                ioVar.d();
                this.f = new AnimatorSet();
                at4 at4Var3 = this.p0;
                if (at4Var3 != null) {
                    ((pma) at4Var3).b(true);
                }
                this.f.playTogether(ObjectAnimator.ofFloat(this, "topPadding", ul.N(getStyleHeight())));
                this.f.setDuration(200L);
                this.f.addListener(new ts4(this, b));
                this.f.start();
            }
            this.T = true;
            setVisibility(0);
        }
        boolean G = MediaController.z().G();
        gm8 gm8Var = this.c;
        if (G) {
            gm8Var.a(false, !z3);
            this.b.setContentDescription(fg6.M0(2131754925, null));
        } else {
            gm8Var.a(true, !z3);
            this.b.setContentDescription(fg6.M0(2131754926, null));
        }
        if (this.R == k97Var && i2 == 0) {
            return;
        }
        this.R = k97Var;
        if (k97.R4(k97Var.k) || this.R.h4()) {
            this.W = false;
            t7 t7Var2 = this.G;
            if (t7Var2 != null) {
                t7Var2.setAlpha(1.0f);
                this.G.setEnabled(true);
            }
            this.d.setPadding(0, 0, ul.M(44.0f) + this.N, 0);
            spannableStringBuilder = new SpannableStringBuilder(xg4.p(k97Var.x1(true), " ", k97Var.z1(true)));
            int i3 = 0;
            while (i3 < 2) {
                ws4 ws4Var = this.d;
                TextView textView = i3 == 0 ? ws4Var.getTextView() : ws4Var.getNextTextView();
                if (textView != null) {
                    textView.setEllipsize(TextUtils.TruncateAt.MIDDLE);
                }
                i3++;
            }
            q(false);
        } else {
            this.W = true;
            if (this.G != null) {
                double M0 = k97Var.M0();
                t7 t7Var3 = this.G;
                if (M0 >= 600.0d) {
                    t7Var3.setAlpha(1.0f);
                    this.G.setEnabled(true);
                    this.d.setPadding(0, 0, ul.M(44.0f) + this.N, 0);
                    q(false);
                } else {
                    t7Var3.setAlpha(0.0f);
                    this.G.setEnabled(false);
                    this.d.setPadding(0, 0, this.N, 0);
                }
            } else {
                this.d.setPadding(0, 0, this.N, 0);
            }
            spannableStringBuilder = new SpannableStringBuilder(xg4.p(k97Var.x1(true), " - ", k97Var.z1(true)));
            int i4 = 0;
            while (i4 < 2) {
                ws4 ws4Var2 = this.d;
                TextView textView2 = i4 == 0 ? ws4Var2.getTextView() : ws4Var2.getNextTextView();
                if (textView2 != null) {
                    textView2.setEllipsize(TextUtils.TruncateAt.END);
                }
                i4++;
            }
        }
        spannableStringBuilder.setSpan(new vfc(ul.o(), svb.w0(svb.t7, this.q0)), 0, k97Var.x1(true).length(), 18);
        this.d.b(spannableStringBuilder, !z3 && z4 && this.W);
    }

    public ic1 getCapsuleBlobDrawable() {
        return this.a;
    }

    public int getCurrentStyle() {
        return this.U;
    }

    public int getStyleHeight() {
        return this.U == 4 ? 48 : 36;
    }

    public float getTopPadding() {
        return this.S;
    }

    public final void h() {
        if (this.G != null) {
            return;
        }
        Context context = getContext();
        int i = svb.j5;
        nvb nvbVar = this.q0;
        t7 t7Var = new t7(context, null, 0, svb.w0(i, nvbVar), false, this.q0);
        this.G = t7Var;
        if (t7Var.getIconView() != null) {
            qwb.s(this.G.getIconView(), i, nvbVar, PorterDuff.Mode.SRC_IN);
        }
        this.G.setAdditionalYOffset(ul.M(30.0f));
        this.G.setLongClickEnabled(false);
        this.G.setVisibility(8);
        this.G.setTag(null);
        this.G.setShowSubmenuByMove(false);
        this.G.setContentDescription(fg6.M0(2131754800, null));
        this.G.setDelegate(new ps4(this));
        t7 t7Var2 = this.G;
        mwa mwaVar = new mwa();
        this.H = mwaVar;
        t7Var2.setIcon(mwaVar);
        float[] fArr = {1.0f, 1.5f, 2.0f};
        x7 x7Var = new x7(getContext(), nvbVar);
        this.I = x7Var;
        x7Var.setRoundRadiusDp(6.0f);
        this.I.setDrawShadow(true);
        this.I.setOnValueChange(new ga2(this, (byte) 29));
        r7 A = this.G.A(0, R.drawable.msg_speed_slow, fg6.M0(2131744865, null));
        r7[] r7VarArr = this.J;
        r7VarArr[0] = A;
        r7VarArr[1] = this.G.A(1, R.drawable.msg_speed_normal, fg6.M0(2131744866, null));
        r7VarArr[2] = this.G.A(2, R.drawable.msg_speed_medium, fg6.M0(2131744867, null));
        r7VarArr[3] = this.G.A(3, R.drawable.msg_speed_fast, fg6.M0(2131744869, null));
        byte b = 4;
        r7VarArr[4] = this.G.A(4, R.drawable.msg_speed_veryfast, fg6.M0(2131744863, null));
        r7VarArr[5] = this.G.A(5, R.drawable.msg_speed_superfast, fg6.M0(2131744864, null));
        if (ul.p >= 3.0f) {
            this.G.setPadding(0, 1, 0, 0);
        }
        this.G.setAdditionalXOffset(ul.M(8.0f));
        addView(this.G, n0f.d(36, 36.0f, 53, 0.0f, 0.0f, 36.0f, 0.0f));
        this.G.setOnClickListener(new og3(this, fArr, (byte) 14));
        this.G.setOnLongClickListener(new rt(this, b));
        q(false);
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        int i = this.U;
        if ((i == 3 || i == 1) && getParent() != null) {
            ((View) getParent()).invalidate();
        }
    }

    public final void k(yh6 yh6Var) {
        if (yh6Var != null) {
            org.telegram.ui.ActionBar.e eVar = this.h;
            if (eVar.getParentActivity() instanceof LaunchActivity) {
                LaunchActivity launchActivity = (LaunchActivity) eVar.getParentActivity();
                launchActivity.N0(yh6Var.h.K1);
                lh6 lh6Var = new lh6(2);
                lh6Var.G0(yh6Var.h);
                lh6Var.M0 = new m12((Object) yh6Var, k97.B0(yh6Var.h.k), (byte) 6);
                launchActivity.t0(lh6Var);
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
            a0 = fg6.M0(2131753886, null);
            if (Math.abs(f - 2.0f) < 0.05f) {
                i = R.raw.speed_2to1;
            }
        } else if (z && i(f2, 1.5f) && i(f, 1.0f)) {
            a0 = fg6.a0("AudioSpeedCustom", null, 2131753888, mwa.a(f2));
            i = R.raw.speed_1to15;
        } else if (z && i(f2, 2.0f) && i(f, 1.5f)) {
            a0 = fg6.M0(2131753887, null);
            i = R.raw.speed_15to2;
        } else {
            a0 = fg6.a0("AudioSpeedCustom", null, 2131753888, mwa.a(f2));
        }
        h41.b0(this.h).Q(i, 36, a0).j();
    }

    public final void m() {
        zfa zfaVar = this.L0;
        if (zfaVar != null) {
            zfaVar.a();
            this.L0 = null;
        }
        for (int i = 0; i < 4; i++) {
            vt7[] vt7VarArr = this.K0;
            vt7 vt7Var = vt7VarArr[i];
            if (vt7Var != null) {
                vt7Var.a();
                vt7VarArr[i] = null;
            }
        }
    }

    public final void n() {
        mf1 mf1Var = this.O;
        if (mf1Var == null || mf1Var.g < 1.0f) {
            this.O0 = true;
        } else {
            this.O0 = false;
            ul.f3(new ss4(this, (byte) 0), 150L);
        }
    }

    public final void o(boolean z) {
        qe2 qe2Var;
        int i;
        TLRPC.User user;
        ValueAnimator valueAnimator;
        b();
        if (!z && (valueAnimator = this.b0.a.f) != null) {
            valueAnimator.cancel();
            this.b0.a.f = null;
        }
        ld0 ld0Var = this.b0.a;
        if (ld0Var.f != null) {
            ld0Var.g = true;
            return;
        }
        int i2 = this.U;
        int i3 = this.n0;
        q02 q02Var = this.n;
        if (i2 == 4) {
            if (q02Var != null) {
                qe2Var = q02Var.getGroupCall();
                i3 = this.h.getCurrentAccount();
            } else {
                qe2Var = null;
            }
            i = i3;
            user = null;
        } else if (VoIPService.getSharedInstance() != null) {
            qe2Var = VoIPService.getSharedInstance().groupCall;
            user = q02Var != null ? null : VoIPService.getSharedInstance().getUser();
            i = VoIPService.getSharedInstance().getAccount();
        } else {
            qe2Var = null;
            i = i3;
            user = null;
        }
        if (qe2Var != null) {
            ArrayList arrayList = qe2Var.e;
            int size = arrayList.size();
            for (int i4 = 0; i4 < 3; i4++) {
                md0 md0Var = this.b0;
                if (i4 < size) {
                    md0Var.b(i4, i, (TLObject) arrayList.get(i4));
                } else {
                    md0Var.b(i4, i, null);
                }
            }
        } else if (user != null) {
            this.b0.b(0, i, user);
            for (int i5 = 1; i5 < 3; i5++) {
                this.b0.b(i5, i, null);
            }
        } else {
            for (int i6 = 0; i6 < 3; i6++) {
                this.b0.b(i6, i, null);
            }
        }
        this.b0.a(z);
        if (this.U != 4 || qe2Var == null) {
            return;
        }
        int min = qe2Var.b.rtmp_stream ? 0 : Math.min(3, qe2Var.e.size());
        int j = (min == 0 ? 10 : iq1.j(min, 1, 24, 52)) + 3;
        ws4 ws4Var = this.d;
        if (z) {
            int i7 = ((FrameLayout.LayoutParams) ws4Var.getLayoutParams()).leftMargin;
            if (ul.M(j) != i7) {
                float translationX = (this.d.getTranslationX() + i7) - ul.M(r2);
                this.d.setTranslationX(translationX);
                this.e.setTranslationX(translationX);
                ViewPropertyAnimator duration = this.d.animate().translationX(0.0f).setDuration(220L);
                n63 n63Var = n63.f;
                duration.setInterpolator(n63Var);
                this.e.animate().translationX(0.0f).setDuration(220L).setInterpolator(n63Var);
            }
        } else {
            ws4Var.animate().cancel();
            this.e.animate().cancel();
            this.d.setTranslationX(0.0f);
            this.e.setTranslationX(0.0f);
        }
        float f = j;
        this.d.setLayoutParams(n0f.d(-1, 20.0f, 51, f, 5.0f, qe2Var.k() ? 90 : 36, 0.0f));
        this.e.setLayoutParams(n0f.d(-1, 20.0f, 51, f, 25.0f, qe2Var.k() ? 90 : 36, 0.0f));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        m();
        if (this.o0) {
            zfa zfaVar = new zfa(yt7.e(), this);
            zfaVar.b(yt7.I4);
            zfaVar.b(yt7.K4);
            this.L0 = zfaVar;
            d(true);
        } else {
            for (int i = 0; i < 4; i++) {
                zfa zfaVar2 = new zfa(yt7.f(i), this);
                zfaVar2.b(yt7.h2);
                zfaVar2.b(yt7.i2);
                zfaVar2.b(yt7.j2);
                zfaVar2.b(yt7.x2);
                zfaVar2.b(yt7.D2);
                zfaVar2.b(yt7.x1);
                zfaVar2.b(yt7.H2);
                zfaVar2.b(yt7.g2);
                this.K0[i] = zfaVar2;
                GroupCallMessagesController.getInstance(i).subscribeToCallMessages(0L, this);
            }
            zfa zfaVar3 = new zfa(yt7.e(), this);
            zfaVar3.b(yt7.O4);
            zfaVar3.b(yt7.w2);
            zfaVar3.b(yt7.E2);
            zfaVar3.b(yt7.T4);
            zfaVar3.b(yt7.S4);
            zfaVar3.b(yt7.G2);
            this.L0 = zfaVar3;
            if (ne6.N != null) {
                e(true);
            } else if (VoIPService.getSharedInstance() == null || VoIPService.getSharedInstance().isHangingUp() || VoIPService.getSharedInstance().getCallState() == 15 || af5.d()) {
                q02 q02Var = this.n;
                if (q02Var != null && this.h.getSendMessagesHelper().A(q02Var.a()) != null && !j()) {
                    c(true);
                } else if (q02Var == null || q02Var.getGroupCall() == null || !q02Var.getGroupCall().A() || af5.d() || j()) {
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
        int i2 = this.U;
        if (i2 == 3 || i2 == 1) {
            ArrayList arrayList = svb.F0().l;
            if (!arrayList.contains(this)) {
                arrayList.add(this);
            }
            ic1 ic1Var = this.a;
            if (!ic1Var.u) {
                ic1Var.u = true;
                ic1Var.t = SystemClock.elapsedRealtime();
                dj2.d().a(60, ic1Var.F);
            }
            if (VoIPService.getSharedInstance() != null) {
                VoIPService.getSharedInstance().registerStateListener(this);
            }
            boolean z = VoIPService.getSharedInstance() != null && VoIPService.getSharedInstance().isMicMute();
            if (this.P != z && this.y != null) {
                this.P = z;
                this.E.L(z ? 15 : 29);
                d99 d99Var = this.E;
                d99Var.J(d99Var.f - 1, false, true);
                this.y.invalidate();
            }
        } else if (i2 == 4 && !this.l0) {
            this.l0 = true;
            this.m0.run();
        }
        if (this.T && this.S == 0.0f) {
            setTopPadding(ul.N(getStyleHeight()));
        }
        this.M0 = 0.0f;
        this.N0 = 0.0f;
    }

    @Override // org.telegram.messenger.voip.VoIPService.StateListener
    public final void onAudioSettingsChanged() {
        boolean z = VoIPService.getSharedInstance() != null && VoIPService.getSharedInstance().isMicMute();
        boolean z2 = this.P;
        ic1 ic1Var = this.a;
        if (z2 != z) {
            this.P = z;
            this.E.L(z ? 15 : 29);
            d99 d99Var = this.E;
            d99Var.J(d99Var.f - 1, false, true);
            this.y.invalidate();
            svb.F0().c(this.T);
            ic1Var.h(this.T);
        }
        if (this.P) {
            this.N0 = 0.0f;
            svb.F0().a(0.0f);
            ic1Var.f(0.0f);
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
        if (this.l0) {
            ul.r(this.m0);
            this.l0 = false;
        }
        this.T = false;
        this.u0.e();
        this.S = 0.0f;
        m();
        if (!this.o0) {
            for (int i = 0; i < 4; i++) {
                GroupCallMessagesController.getInstance(i).unsubscribeFromCallMessages(0L, this);
            }
        }
        int i2 = this.U;
        if (i2 == 3 || i2 == 1) {
            q F0 = svb.F0();
            ArrayList arrayList = F0.l;
            arrayList.remove(this);
            if (arrayList.isEmpty()) {
                F0.d = F0.b;
                F0.b = null;
                F0.c = null;
            }
            ic1 ic1Var = this.a;
            if (ic1Var.u) {
                ic1Var.u = false;
                dj2.d().g(ic1Var.F);
            }
        }
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().unregisterStateListener(this);
        }
        this.P0 = false;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, ul.N(getStyleHeight()));
    }

    @Override // org.telegram.messenger.voip.GroupCallMessagesController.CallMessageListener
    public final void onNewGroupCallMessage(long j, GroupCallMessage groupCallMessage) {
        if (this.s != null) {
            int i = this.U;
            if ((i == 1 || i == 3) && VoIPService.getSharedInstance() != null && VoIPService.getSharedInstance().getGroupCallID() == j) {
                this.V0++;
                if (groupCallMessage.isOut()) {
                    return;
                }
                this.U0.h(new zs4(this.s, groupCallMessage), true);
            }
        }
    }

    @Override // org.telegram.messenger.voip.GroupCallMessagesController.CallMessageListener
    public final void onPopGroupCallMessage() {
        int i = this.V0;
        if (i > 0) {
            int i2 = i - 1;
            this.V0 = i2;
            if (i2 == 0) {
                this.U0.h(null, true);
            }
        }
    }

    @Override // org.telegram.messenger.voip.VoIPService.StateListener
    public final void onStateChanged(int i) {
        p();
    }

    public final void p() {
        qe2 qe2Var;
        b();
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            int i = this.U;
            if (i == 1 || i == 3) {
                int callState = sharedInstance.getCallState();
                if (!sharedInstance.isSwitchingStream() && (callState == 1 || callState == 2 || callState == 6 || callState == 5)) {
                    this.d.b(fg6.M0(2131742986, null), false);
                    return;
                }
                if (sharedInstance.isConference() && (qe2Var = sharedInstance.groupCall) != null) {
                    if (qe2Var.e.size() <= 1) {
                        this.d.b(fg6.M0(2131751781, null), false);
                        return;
                    }
                    StringBuilder sb = new StringBuilder();
                    for (int i2 = 0; i2 < Math.min(3, sharedInstance.groupCall.e.size()); i2++) {
                        if (i2 > 0) {
                            sb.append(", ");
                        }
                        sb.append(ai3.r(sharedInstance.getAccount(), ai3.n(((TLRPC.GroupCallParticipant) sharedInstance.groupCall.e.get(i2)).peer)));
                    }
                    if (sharedInstance.groupCall.e.size() > 3) {
                        sb.append(" ");
                        sb.append(fg6.G(sharedInstance.groupCall.e.size() - 3, "AndOther", new Object[0]));
                    }
                    this.d.b(sb.toString(), false);
                    return;
                }
                TLRPC.Chat chat = sharedInstance.getChat();
                q02 q02Var = this.n;
                if (chat == null) {
                    if (sharedInstance.getUser() != null) {
                        TLRPC.User user = sharedInstance.getUser();
                        if (q02Var == null || q02Var.i() == null || q02Var.i().id != user.id) {
                            this.d.setText(nx2.m(0, user.first_name, user.last_name));
                            return;
                        } else {
                            this.d.setText(fg6.M0(2131745718, null));
                            return;
                        }
                    }
                    return;
                }
                if (!TextUtils.isEmpty(sharedInstance.groupCall.b.title)) {
                    this.d.b(sharedInstance.groupCall.b.title, false);
                    return;
                }
                if (q02Var == null || q02Var.f() == null || q02Var.f().id != sharedInstance.getChat().id) {
                    this.d.b(sharedInstance.getChat().title, false);
                    return;
                }
                TLRPC.Chat f = q02Var.f();
                if (VoIPService.hasRtmpStream()) {
                    this.d.b(fg6.M0(2131743042, null), false);
                    return;
                }
                boolean W = se2.W(f);
                ws4 ws4Var = this.d;
                if (W) {
                    ws4Var.b(fg6.M0(2131743042, null), false);
                } else {
                    ws4Var.b(fg6.M0(2131742901, null), false);
                }
            }
        }
    }

    public final void q(boolean z) {
        if (this.H == null) {
            return;
        }
        float A = MediaController.z().A(this.W);
        this.H.b(z, A);
        updateColors();
        boolean z2 = this.A0;
        int i = 0;
        this.A0 = false;
        while (true) {
            r7[] r7VarArr = this.J;
            if (i >= r7VarArr.length) {
                this.I.e(z, A);
                return;
            }
            nvb nvbVar = this.q0;
            if (z2 || Math.abs(A - W0[i]) >= 0.05f) {
                r7 r7Var = r7VarArr[i];
                int i2 = svb.E8;
                r7Var.a(svb.w0(i2, nvbVar), svb.w0(i2, nvbVar));
            } else {
                r7 r7Var2 = r7VarArr[i];
                int i3 = svb.Fi;
                r7Var2.a(svb.w0(i3, nvbVar), svb.w0(i3, nvbVar));
            }
            i++;
        }
    }

    public final void r(int i) {
        ws4 ws4Var;
        ws4 ws4Var2;
        ws4 ws4Var3;
        ws4 ws4Var4;
        if (this.U == i) {
            return;
        }
        b();
        int i2 = this.U;
        ic1 ic1Var = this.a;
        int i3 = 0;
        if (i2 == 3 || i2 == 1) {
            q F0 = svb.F0();
            ArrayList arrayList = F0.l;
            arrayList.remove(this);
            if (arrayList.isEmpty()) {
                F0.d = F0.b;
                F0.b = null;
                F0.c = null;
            }
            if (ic1Var.u) {
                ic1Var.u = false;
                dj2.d().g(ic1Var.F);
            }
            if (VoIPService.getSharedInstance() != null) {
                VoIPService.getSharedInstance().unregisterStateListener(this);
            }
            xh9 xh9Var = this.U0;
            if (xh9Var != null) {
                xh9Var.h(null, true);
            }
        }
        this.U = i;
        this.r.setWillNotDraw(i != 4);
        if (i != 4) {
            this.h0 = false;
        }
        md0 md0Var = this.b0;
        if (md0Var != null) {
            md0Var.setStyle(this.U);
            this.b0.setLayoutParams(n0f.e(yt7.s1, getStyleHeight(), 51));
        }
        this.r.setLayoutParams(n0f.d(-1, getStyleHeight(), 51, 0.0f, 0.0f, 0.0f, 0.0f));
        float f = this.S;
        if (f > 0.0f && f != ul.N(getStyleHeight())) {
            setTopPadding(ul.N(getStyleHeight()));
        }
        nvb nvbVar = this.q0;
        if (i != 6) {
            if (i == 5) {
                this.w.setBackground(svb.M0(false));
                this.r.setBackgroundColor(0);
                this.r.setTag(Integer.valueOf(svb.v7));
                int i4 = 0;
                while (true) {
                    ws4Var4 = this.d;
                    if (i4 >= 2) {
                        break;
                    }
                    TextView textView = i4 == 0 ? ws4Var4.getTextView() : ws4Var4.getNextTextView();
                    if (textView != null) {
                        textView.setGravity(19);
                        qwb.X(textView, svb.u7, nvbVar);
                        textView.setTypeface(Typeface.DEFAULT);
                        textView.setTextSize(1, 15.0f);
                    }
                    i4++;
                }
                ws4Var4.setTag(Integer.valueOf(svb.u7));
                this.e.setVisibility(8);
                this.M.setVisibility(8);
                this.F.setVisibility(8);
                this.b.setVisibility(8);
                this.y.setVisibility(8);
                this.b0.setVisibility(8);
                this.x.setVisibility(0);
                this.x.d();
                this.F.setContentDescription(fg6.M0(2131754896, null));
                t7 t7Var = this.G;
                if (t7Var != null) {
                    t7Var.setVisibility(8);
                    this.G.setTag(null);
                }
                this.d.setLayoutParams(n0f.d(-1, 36.0f, 51, 35.0f, 0.0f, 36.0f, 0.0f));
                return;
            }
            if (i == 0 || i == 2) {
                this.w.setBackground(svb.M0(false));
                this.r.setBackgroundColor(0);
                this.r.setTag(Integer.valueOf(svb.v7));
                this.e.setVisibility(8);
                this.M.setVisibility(8);
                this.F.setVisibility(0);
                this.b.setVisibility(0);
                this.y.setVisibility(8);
                this.x.setVisibility(8);
                this.x.i();
                this.b0.setVisibility(8);
                int i5 = 0;
                while (true) {
                    ws4Var = this.d;
                    if (i5 >= 2) {
                        break;
                    }
                    TextView textView2 = i5 == 0 ? ws4Var.getTextView() : ws4Var.getNextTextView();
                    if (textView2 != null) {
                        textView2.setGravity(19);
                        qwb.X(textView2, svb.u7, nvbVar);
                        textView2.setTypeface(Typeface.DEFAULT);
                        textView2.setTextSize(1, 15.0f);
                    }
                    i5++;
                }
                ws4Var.setTag(Integer.valueOf(svb.u7));
                ImageView imageView = this.b;
                if (i == 6) {
                    imageView.setLayoutParams(n0f.d(36, 36.0f, 51, 8.0f, 0.0f, 0.0f, 0.0f));
                    this.d.setLayoutParams(n0f.d(-1, 36.0f, 51, 51.0f, 0.0f, 36.0f, 0.0f));
                    this.F.setVisibility(8);
                    return;
                } else {
                    if (i != 0) {
                        imageView.setLayoutParams(n0f.d(36, 36.0f, 51, 8.0f, 0.0f, 0.0f, 0.0f));
                        this.d.setLayoutParams(n0f.d(-1, 36.0f, 51, 51.0f, 0.0f, 36.0f, 0.0f));
                        this.F.setContentDescription(fg6.M0(2131754750, null));
                        return;
                    }
                    imageView.setLayoutParams(n0f.d(36, 36.0f, 51, 3.0f, 0.0f, 0.0f, 0.0f));
                    this.d.setLayoutParams(n0f.d(-1, 36.0f, 51, 37.0f, 0.0f, 36.0f, 0.0f));
                    h();
                    t7 t7Var2 = this.G;
                    if (t7Var2 != null) {
                        t7Var2.setVisibility(0);
                        this.G.setTag(1);
                    }
                    this.F.setContentDescription(fg6.M0(2131754896, null));
                    return;
                }
            }
            if (i == 4) {
                this.w.setBackground(svb.M0(false));
                this.r.setBackgroundColor(0);
                this.r.setTag(Integer.valueOf(svb.v7));
                this.y.setVisibility(8);
                this.e.setVisibility(0);
                int i6 = 0;
                while (true) {
                    ws4Var3 = this.d;
                    if (i6 >= 2) {
                        break;
                    }
                    TextView textView3 = i6 == 0 ? ws4Var3.getTextView() : ws4Var3.getNextTextView();
                    if (textView3 != null) {
                        textView3.setGravity(51);
                        qwb.X(textView3, svb.t7, nvbVar);
                        textView3.setTypeface(ul.o());
                        textView3.setTextSize(1, 15.0f);
                    }
                    i6++;
                }
                ws4Var3.setTag(Integer.valueOf(svb.t7));
                this.d.setPadding(0, 0, this.N, 0);
                this.x.setVisibility(8);
                this.x.i();
                q02 q02Var = this.n;
                this.b0.setVisibility(!((q02Var == null || q02Var.getGroupCall() == null || q02Var.getGroupCall().b == null || !q02Var.getGroupCall().b.rtmp_stream) ? false : true) ? 0 : 8);
                if (this.b0.getVisibility() != 8) {
                    o(false);
                } else {
                    this.d.setTranslationX(-ul.M(36.0f));
                    this.e.setTranslationX(-ul.M(36.0f));
                }
                this.F.setVisibility(8);
                this.b.setVisibility(8);
                t7 t7Var3 = this.G;
                if (t7Var3 != null) {
                    t7Var3.setVisibility(8);
                    this.G.setTag(null);
                    return;
                }
                return;
            }
            if (i == 1 || i == 3) {
                this.w.setBackground(null);
                p();
                boolean hasRtmpStream = VoIPService.hasRtmpStream();
                this.b0.setVisibility(!hasRtmpStream ? 0 : 8);
                if (i == 3 && VoIPService.getSharedInstance() != null) {
                    VoIPService.getSharedInstance().registerStateListener(this);
                }
                if (this.b0.getVisibility() != 8) {
                    o(false);
                } else {
                    this.d.setTranslationX(0.0f);
                    this.e.setTranslationX(0.0f);
                }
                this.y.setVisibility(!hasRtmpStream ? 0 : 8);
                boolean z = VoIPService.getSharedInstance() != null && VoIPService.getSharedInstance().isMicMute();
                this.P = z;
                this.E.L(z ? 15 : 29);
                d99 d99Var = this.E;
                d99Var.J(d99Var.f - 1, false, true);
                this.y.invalidate();
                this.r.setBackground(null);
                this.r.setBackgroundColor(0);
                this.x.setVisibility(8);
                this.x.i();
                ArrayList arrayList2 = svb.F0().l;
                if (!arrayList2.contains(this)) {
                    arrayList2.add(this);
                }
                if (!ic1Var.u) {
                    ic1Var.u = true;
                    ic1Var.t = SystemClock.elapsedRealtime();
                    dj2.d().a(60, ic1Var.F);
                }
                invalidate();
                int i7 = 0;
                while (true) {
                    ws4Var2 = this.d;
                    if (i7 >= 2) {
                        break;
                    }
                    TextView textView4 = i7 == 0 ? ws4Var2.getTextView() : ws4Var2.getNextTextView();
                    if (textView4 != null) {
                        textView4.setGravity(19);
                        qwb.X(textView4, svb.A7, nvbVar);
                        textView4.setTypeface(ul.o());
                        textView4.setTextSize(1, 14.0f);
                    }
                    i7++;
                }
                ws4Var2.setTag(Integer.valueOf(svb.A7));
                this.F.setVisibility(8);
                this.b.setVisibility(8);
                this.e.setVisibility(8);
                this.M.setVisibility(8);
                this.d.setLayoutParams(n0f.d(-2, -2.0f, 17, 0.0f, 0.0f, 0.0f, 0.0f));
                this.d.setPadding(ul.M(88.0f), 0, ul.M(88.0f) + this.N, 0);
                t7 t7Var4 = this.G;
                if (t7Var4 != null) {
                    t7Var4.setVisibility(8);
                    this.G.setTag(null);
                    return;
                }
                return;
            }
            return;
        }
        this.w.setBackground(svb.M0(false));
        this.r.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{svb.w0(svb.cl, nvbVar), svb.w0(svb.dl, nvbVar)}));
        this.r.setTag(null);
        this.e.setVisibility(8);
        this.M.setVisibility(8);
        this.F.setVisibility(8);
        this.b.setVisibility(8);
        this.y.setVisibility(8);
        this.x.setVisibility(8);
        this.x.i();
        this.b0.setVisibility(8);
        this.d.setTag(Integer.valueOf(svb.A7));
        while (true) {
            ws4 ws4Var5 = this.d;
            if (i3 >= 2) {
                ws4Var5.setLayoutParams(n0f.d(-2, -2.0f, 17, 0.0f, -1.0f, 0.0f, 0.0f));
                return;
            }
            TextView textView5 = i3 == 0 ? ws4Var5.getTextView() : ws4Var5.getNextTextView();
            if (textView5 != null) {
                textView5.setGravity(19);
                qwb.X(textView5, svb.A7, nvbVar);
                textView5.setTypeface(ul.o());
                textView5.setTextSize(1, 15.0f);
            }
            i3++;
        }
    }

    public void setDelegate(at4 at4Var) {
        this.p0 = at4Var;
    }

    public void setDrawOverlay(boolean z) {
        this.R0 = z;
    }

    public void setLeftMargin(float f) {
        if (this.r == null) {
            this.T0 = f;
            return;
        }
        ImageView imageView = this.b;
        if (imageView != null) {
            imageView.setTranslationX(f);
        }
        g99 g99Var = this.x;
        if (g99Var != null) {
            g99Var.setTranslationX(f);
        }
        ws4 ws4Var = this.d;
        if (ws4Var != null) {
            ws4Var.setTranslationX(f);
        }
        ws4 ws4Var2 = this.e;
        if (ws4Var2 != null) {
            ws4Var2.setTranslationX(f);
        }
        md0 md0Var = this.b0;
        if (md0Var != null) {
            md0Var.setTranslationX(f);
        }
    }

    public void setSpeedHintViewParent(ViewGroup viewGroup) {
        this.C0 = viewGroup;
    }

    public void setSupportsCalls(boolean z) {
        this.a0 = z;
    }

    public void setTopPadding(float f) {
        this.S = f;
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        setTopPadding(this.S);
        if (i == 8) {
            this.P0 = false;
        }
    }

    @Override // kvb
    public final void updateColors() {
        vfc[] vfcVarArr;
        ic1 ic1Var = this.a;
        int i = ic1Var.A;
        if (i >= 0) {
            ic1Var.E = 1.0f;
            ic1Var.a(ic1.e(i));
        }
        int i2 = !i(MediaController.z().A(this.W), 1.0f) ? svb.Fi : svb.x7;
        nvb nvbVar = this.q0;
        int w0 = svb.w0(i2, nvbVar);
        mwa mwaVar = this.H;
        if (mwaVar != null) {
            mwaVar.a.u(w0);
            Paint paint = mwaVar.b;
            if (paint != null) {
                paint.setColor(w0);
            }
        }
        t7 t7Var = this.G;
        if (t7Var != null) {
            Drawable background = t7Var.getBackground();
            if (background == null || background != this.E0) {
                t7 t7Var2 = this.G;
                kg0 f0 = svb.f0(436207615 & w0, 1, ul.M(14.0f));
                this.E0 = f0;
                t7Var2.setBackground(f0);
                this.J0 = w0;
            } else if (w0 != this.J0) {
                this.J0 = w0;
                svb.H1(background, w0 & 436207615, true);
            }
        }
        if (this.b != null) {
            int w02 = svb.w0(svb.w7, nvbVar);
            if (this.F0 == null || w02 != this.H0) {
                ImageView imageView = this.b;
                this.H0 = w02;
                PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(w02, PorterDuff.Mode.MULTIPLY);
                this.F0 = porterDuffColorFilter;
                imageView.setColorFilter(porterDuffColorFilter);
            }
        }
        if (this.F != null) {
            int w03 = svb.w0(svb.x7, nvbVar);
            if (this.G0 == null || w03 != this.I0) {
                ImageView imageView2 = this.F;
                this.I0 = w03;
                PorterDuffColorFilter porterDuffColorFilter2 = new PorterDuffColorFilter(w03, PorterDuff.Mode.MULTIPLY);
                this.G0 = porterDuffColorFilter2;
                imageView2.setColorFilter(porterDuffColorFilter2);
            }
        }
        if (this.e != null) {
            int i3 = 0;
            while (i3 < 2) {
                ws4 ws4Var = this.e;
                TextView textView = i3 == 0 ? ws4Var.getTextView() : ws4Var.getNextTextView();
                if (textView != null) {
                    textView.setTextColor(svb.w0(svb.x7, nvbVar));
                }
                i3++;
            }
        }
        ws4 ws4Var2 = this.d;
        if (ws4Var2 != null) {
            Object tag = ws4Var2.getTag();
            if (tag instanceof Integer) {
                int intValue = ((Integer) tag).intValue();
                int i4 = 0;
                while (i4 < 2) {
                    ws4 ws4Var3 = this.d;
                    TextView textView2 = i4 == 0 ? ws4Var3.getTextView() : ws4Var3.getNextTextView();
                    if (textView2 != null) {
                        textView2.setTextColor(svb.w0(intValue, nvbVar));
                        CharSequence text = textView2.getText();
                        if ((text instanceof Spanned) && (vfcVarArr = (vfc[]) ((Spanned) text).getSpans(0, text.length(), vfc.class)) != null) {
                            for (vfc vfcVar : vfcVarArr) {
                                vfcVar.b = svb.w0(svb.t7, nvbVar);
                            }
                        }
                    }
                    i4++;
                }
            }
        }
    }

    @Override // kvb
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override // org.telegram.messenger.voip.VoIPService.StateListener
    public final void onCameraFirstFrameAvailable() {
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

    public FragmentContextView(Context context, xl3 xl3Var, boolean z) {
        this(context, xl3Var, null, z, null);
    }
}

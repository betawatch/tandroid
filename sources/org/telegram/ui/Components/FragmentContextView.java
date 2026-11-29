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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public class FragmentContextView extends FrameLayout implements kp7, VoIPService.StateListener, GroupCallMessagesController.CallMessageListener, tqb {
    public static final float[] W0 = {0.5f, 1.0f, 1.2f, 1.5f, 1.7f, 2.0f};
    public boolean A0;
    public ei5 B0;
    public ViewGroup C0;
    public long D0;
    public q49 E;
    public hg0 E0;
    public ImageView F;
    public PorterDuffColorFilter F0;
    public r7 G;
    public PorterDuffColorFilter G0;
    public ura H;
    public int H0;
    public v7 I;
    public int I0;
    public final p7[] J;
    public int J0;
    public FrameLayout K;
    public final lp7[] K0;
    public ImageView L;
    public nba L0;
    public ey0 M;
    public float M0;
    public int N;
    public float N0;
    public ff1 O;
    public boolean O0;
    public boolean P;
    public boolean P0;
    public int Q;
    public final Paint Q0;
    public s67 R;
    public boolean R0;
    public float S;
    public int S0;
    public boolean T;
    public float T0;
    public int U;
    public final pd9 U0;
    public String V;
    public int V0;
    public boolean W;
    public final ec1 a;
    public boolean a0;
    public ImageView b;
    public jd0 b0;
    public xh8 c;
    public Paint c0;
    public vq4 d;
    public LinearGradient d0;
    public vq4 e;
    public Matrix e0;
    public AnimatorSet f;
    public int f0;
    public TextPaint g0;
    public final org.telegram.ui.ActionBar.e h;
    public boolean h0;
    public boolean i0;
    public final io j0;
    public v51 k0;
    public boolean l0;
    public final tq4 m0;
    public final j02 n;
    public final int n0;
    public final boolean o0;
    public zq4 p0;
    public final wqb q0;
    public uq4 r;
    public boolean r0;
    public b6 s;
    public int s0;
    public final e14 t0;
    public final qo u0;
    public final qo v0;
    public View w;
    public boolean w0;
    public t49 x;
    public boolean x0;
    public xq4 y;
    public boolean y0;
    public boolean z0;

    /* JADX WARN: Multi-variable type inference failed */
    public FragmentContextView(Context context, org.telegram.ui.ActionBar.e eVar, FrameLayout frameLayout, boolean z, wqb wqbVar) {
        super(context);
        this.a = new ec1();
        this.J = new p7[6];
        this.Q = -1;
        this.U = -1;
        this.a0 = true;
        this.j0 = new io(false, true, true);
        this.m0 = new tq4(this);
        this.n0 = aec.t0;
        this.s0 = -1;
        this.t0 = new e14(this, (byte) 7);
        this.u0 = new qo((int[]) null);
        this.v0 = new qo(new int[]{op7.C});
        this.K0 = new lp7[4];
        this.Q0 = new Paint(1);
        this.S0 = 0;
        this.U0 = new pd9(new oq4(this), r53.h, 450L);
        this.V0 = 0;
        this.q0 = wqbVar;
        this.h = eVar;
        if (eVar instanceof j02) {
            this.n = (j02) eVar;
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
        wqb wqbVar = this.q0;
        return i == 4 ? brb.v0(brb.t7, wqbVar) : (i == 1 || i == 3) ? brb.v0(brb.A7, wqbVar) : brb.v0(brb.u7, wqbVar);
    }

    public static boolean i(float f, float f2) {
        return Math.abs(f - f2) < 0.05f;
    }

    public static boolean j() {
        s67 s67Var = MediaController.z().v0;
        return s67Var != null && s67.Q4(s67Var.k);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0127  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(boolean z) {
        boolean z2;
        boolean z3;
        be2 groupCall;
        be2 be2Var;
        int i;
        int i2;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (this.T && this.U == 5 && (sharedInstance == null || sharedInstance.isHangingUp())) {
            return;
        }
        org.telegram.ui.ActionBar.e eVar = this.h;
        View fragmentView = eVar.getFragmentView();
        boolean z4 = (z || fragmentView == null || (fragmentView.getParent() != null && ((View) fragmentView.getParent()).getVisibility() == 0)) ? z : true;
        boolean d = mc5.d();
        j02 j02Var = this.n;
        if (d) {
            z2 = false;
        } else {
            z2 = (db5.t5 || !this.a0 || sharedInstance == null || sharedInstance.isHangingUp()) ? false : true;
            if (sharedInstance != null && (be2Var = sharedInstance.groupCall) != null && (be2Var.b instanceof TLRPC.TL_groupCallDiscarded)) {
                z2 = false;
            }
            if (j() || db5.t5 || !this.a0 || z2 || j02Var == null || (groupCall = j02Var.getGroupCall()) == null || !groupCall.A()) {
                z3 = false;
                qo qoVar = this.u0;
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
                            qoVar.d();
                            AnimatorSet animatorSet2 = new AnimatorSet();
                            this.f = animatorSet2;
                            animatorSet2.playTogether(ObjectAnimator.ofFloat(this, "topPadding", 0.0f));
                            this.f.setDuration(220L);
                            this.f.setInterpolator(r53.f);
                            this.f.addListener(new sq4(this, b));
                            this.f.start();
                        }
                    } else if (z5 && ((i = this.U) == -1 || i == 4 || i == 3 || i == 1)) {
                        this.T = false;
                        setVisibility(8);
                    }
                    if (!z4 || j02Var == null || !j02Var.K() || mc5.d()) {
                        return;
                    }
                    ht2.v(null, 2131748874, d41.b0(eVar), R.raw.linkbroken, 36);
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
                    qoVar.d();
                    AnimatorSet animatorSet4 = new AnimatorSet();
                    this.f = animatorSet4;
                    animatorSet4.playTogether(ObjectAnimator.ofFloat(this, "topPadding", 0.0f));
                    this.f.setDuration(220L);
                    this.f.setInterpolator(r53.f);
                    this.f.addListener(new sq4(this, (byte) 9));
                    this.f.start();
                    return;
                }
                if (z3) {
                    boolean z6 = i4 == 4 && this.T;
                    r(4);
                    be2 groupCall2 = j02Var.getGroupCall();
                    TLRPC.Chat e = j02Var.e();
                    if (groupCall2.k()) {
                        if (this.c0 == null) {
                            TextPaint textPaint = new TextPaint(1);
                            this.g0 = textPaint;
                            textPaint.setColor(-1);
                            this.g0.setTextSize(hm.L(14.0f));
                            this.g0.setTypeface(hm.o());
                            Paint paint = new Paint(1);
                            this.c0 = paint;
                            paint.setColor(-1);
                            this.e0 = new Matrix();
                        }
                        this.h0 = true;
                        nd6.M0(2131743060, null);
                        TLRPC.GroupCall groupCall3 = groupCall2.b;
                        this.i0 = groupCall3 != null && groupCall3.schedule_start_subscribed;
                        this.M.setVisibility(8);
                        if (TextUtils.isEmpty(groupCall2.b.title)) {
                            boolean W = de2.W(e);
                            vq4 vq4Var = this.d;
                            if (W) {
                                vq4Var.b(nd6.M0(2131743081, null), false);
                            } else {
                                vq4Var.b(nd6.M0(2131742960, null), false);
                            }
                        } else {
                            this.d.b(groupCall2.b.title, false);
                        }
                        this.e.b(nd6.W(4, groupCall2.b.schedule_date, true), false);
                        if (!this.l0) {
                            this.l0 = true;
                            this.m0.run();
                        }
                    } else {
                        this.h0 = false;
                        this.M.setVisibility(0);
                        this.M.setText(nd6.M0(2131743062, null));
                        if (!TextUtils.isEmpty(groupCall2.b.title)) {
                            this.d.b(groupCall2.b.title, false);
                        } else if (groupCall2.b.rtmp_stream) {
                            this.d.b(nd6.M0(2131743067, null), false);
                        } else {
                            boolean W2 = de2.W(e);
                            vq4 vq4Var2 = this.d;
                            if (W2) {
                                vq4Var2.b(nd6.M0(2131743067, null), false);
                            } else {
                                vq4Var2.b(nd6.M0(2131742926, null), false);
                            }
                        }
                        TLRPC.GroupCall groupCall4 = groupCall2.b;
                        int i5 = groupCall4.participants_count;
                        vq4 vq4Var3 = this.e;
                        boolean z7 = groupCall4.rtmp_stream;
                        if (i5 == 0) {
                            vq4Var3.b(nd6.M0(z7 ? 2131743155 : 2131748336, null), false);
                        } else {
                            vq4Var3.b(nd6.G(i5, z7 ? "ViewersWatching" : "Participants", new Object[0]), false);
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
                    setTopPadding(hm.M(getStyleHeight()));
                    n();
                } else {
                    AnimatorSet animatorSet5 = this.f;
                    if (animatorSet5 != null) {
                        animatorSet5.cancel();
                        this.f = null;
                    }
                    this.f = new AnimatorSet();
                    this.v0.d();
                    this.f.playTogether(ObjectAnimator.ofFloat(this, "topPadding", hm.M(getStyleHeight())));
                    this.f.setDuration(220L);
                    this.f.setInterpolator(r53.f);
                    this.f.addListener(new sq4(this, (byte) 10));
                    this.f.start();
                }
                this.T = true;
                setVisibility(0);
                return;
            }
            z2 = true;
        }
        z3 = z2;
        qo qoVar2 = this.u0;
        byte b2 = 8;
        if (z2) {
        }
    }

    public final void b() {
        if (this.r != null) {
            return;
        }
        Context context = getContext();
        uq4 uq4Var = new uq4(this, context);
        this.r = uq4Var;
        this.k0 = new v51(uq4Var);
        int i = hm.q.x;
        io ioVar = this.j0;
        ioVar.N = i;
        ioVar.B = 0.4f;
        ioVar.setCallback(uq4Var);
        ioVar.u(-1);
        ioVar.w(hm.L(14.0f));
        ioVar.x(hm.o());
        addView(this.r, dve.d(-1, 36.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        View view = new View(context);
        this.w = view;
        this.r.addView(view, dve.c(-1.0f, -1));
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        ImageView imageView2 = this.b;
        int i2 = brb.w7;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        wqb wqbVar = this.q0;
        asb.s(imageView2, i2, wqbVar, mode);
        ImageView imageView3 = this.b;
        xh8 xh8Var = new xh8(16);
        this.c = xh8Var;
        imageView3.setImageDrawable(xh8Var);
        final byte b = 1;
        this.b.setBackground(brb.f0(brb.v0(i2, wqbVar) & 436207615, 1, hm.L(14.0f)));
        addView(this.b, dve.e(36, 36, 51));
        final byte b2 = 2;
        this.b.setOnClickListener(new View.OnClickListener(this) { // from class: pq4
            public final /* synthetic */ FragmentContextView b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                be2 groupCall;
                int i3;
                long j;
                TL_stories.StoryItem t;
                byte b3 = b2;
                boolean z = false;
                FragmentContextView fragmentContextView = this.b;
                switch (b3) {
                    case 0:
                        float[] fArr = FragmentContextView.W0;
                        j02 j02Var = fragmentContextView.n;
                        wqb wqbVar2 = fragmentContextView.q0;
                        e eVar = fragmentContextView.h;
                        if (fragmentContextView.U == 2) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wqbVar2, eVar.getParentActivity());
                            String M0 = nd6.M0(2131744460, null);
                            ie ieVar = alertDialog$Builder.a;
                            ieVar.S = M0;
                            if (eVar instanceof bl3) {
                                ieVar.U = nd6.M0(2131744462, null);
                            } else {
                                TLRPC.Chat e = j02Var.e();
                                TLRPC.User i4 = j02Var.i();
                                if (e != null) {
                                    ieVar.U = hm.S2(nd6.a0("StopLiveLocationAlertToGroupText", null, 2131744461, e.title));
                                } else if (i4 != null) {
                                    ieVar.U = hm.S2(nd6.a0("StopLiveLocationAlertToUserText", null, 2131744459, nec.k(i4, true)));
                                } else {
                                    ieVar.U = nd6.M0(2131754081, null);
                                }
                            }
                            alertDialog$Builder.j(nd6.M0(2131744466, null), new oq4(fragmentContextView));
                            alertDialog$Builder.g(nd6.M0(2131752538, null), null);
                            alertDialog$Builder.o();
                            TextView textView = (TextView) ieVar.c(-1);
                            if (textView != null) {
                                asb.X(textView, brb.q7, wqbVar2);
                                break;
                            }
                        } else {
                            MediaController.z().m(true, true, false, false);
                            break;
                        }
                        break;
                    case 1:
                        float[] fArr2 = FragmentContextView.W0;
                        j02 j02Var2 = fragmentContextView.n;
                        wqb wqbVar3 = fragmentContextView.q0;
                        e eVar2 = fragmentContextView.h;
                        int i5 = fragmentContextView.U;
                        if (i5 == 6) {
                            wb6 wb6Var = wb6.N;
                            if (wb6Var != null) {
                                long j2 = wb6Var.b;
                                int i6 = wb6Var.e;
                                if (i6 != aec.t0) {
                                    LaunchActivity launchActivity = LaunchActivity.H1;
                                    if (launchActivity != null) {
                                        launchActivity.N0(i6);
                                    }
                                }
                                e S = LaunchActivity.S();
                                if (S != null && (t = ye7.t1(i6).P1().t(wb6Var.c, j2)) != null) {
                                    t.dialogId = j2;
                                    S.getOrCreateStoryViewer(i6).E(i6, fragmentContextView.getContext(), t, null);
                                    break;
                                }
                            }
                        } else if (i5 == 0) {
                            s67 s67Var = MediaController.z().v0;
                            if (eVar2 != null && s67Var != null) {
                                if (s67Var.I3()) {
                                    Activity W = hm.W(fragmentContextView.getContext());
                                    if (W instanceof LaunchActivity) {
                                        new i30(W, wqbVar3).show();
                                        break;
                                    } else if (hm.C1(LaunchActivity.H1)) {
                                        new i30(LaunchActivity.H1, wqbVar3).show();
                                        break;
                                    }
                                } else if (s67.B0(s67Var.k) == (j02Var2 != null ? j02Var2.a() : 0L)) {
                                    fragmentContextView.n.J(s67Var.e1(), 0, 0, 0, false, true);
                                    break;
                                } else {
                                    long B0 = s67.B0(s67Var.k);
                                    Bundle bundle = new Bundle();
                                    if (fh3.B(B0)) {
                                        bundle.putInt("enc_id", (int) (B0 & 4294967295L));
                                    } else if (fh3.D(B0)) {
                                        bundle.putLong("user_id", B0);
                                    } else {
                                        bundle.putLong("chat_id", -B0);
                                    }
                                    bundle.putInt("message_id", s67Var.e1());
                                    eVar2.presentFragment(new zv1(bundle), eVar2 instanceof zv1);
                                    break;
                                }
                            }
                        } else if (i5 == 1) {
                            fragmentContextView.getContext().startActivity(new Intent(fragmentContextView.getContext(), (Class<?>) LaunchActivity.class).setAction("voip"));
                            break;
                        } else if (i5 == 2) {
                            int i7 = aec.t0;
                            if (j02Var2 != null) {
                                j = j02Var2.a();
                                i3 = eVar2.getCurrentAccount();
                            } else {
                                if (hf6.g() == 1) {
                                    for (int i8 = 0; i8 < 4; i8++) {
                                        if (!hf6.f(i8).J.isEmpty()) {
                                            gf6 gf6Var = (gf6) hf6.f(i8).J.get(0);
                                            j = gf6Var.a;
                                            i3 = gf6Var.h.K1;
                                        }
                                    }
                                }
                                i3 = i7;
                                j = 0;
                            }
                            if (j != 0) {
                                fragmentContextView.k(hf6.f(i3).h(j));
                                break;
                            } else {
                                eVar2.showDialog(new yma(fragmentContextView.getContext(), new oq4(fragmentContextView), wqbVar3));
                                break;
                            }
                        } else if (i5 != 3) {
                            if (i5 != 4) {
                                if (i5 == 5) {
                                    zv1 zv1Var = (zv1) eVar2;
                                    if (eVar2.getSendMessagesHelper().A(zv1Var.a()) != null) {
                                        zq5 zq5Var = new zq5(fragmentContextView.getContext(), null, zv1Var, wqbVar3);
                                        zq5Var.I0 = new o1(fragmentContextView, (byte) 21);
                                        eVar2.showDialog(zq5Var);
                                        fragmentContextView.c(false);
                                        break;
                                    }
                                }
                            } else if (eVar2.getParentActivity() != null && (groupCall = j02Var2.getGroupCall()) != null) {
                                TLRPC.Chat N0 = eVar2.getMessagesController().N0(Long.valueOf(groupCall.c));
                                TLRPC.GroupCall groupCall2 = groupCall.b;
                                if (groupCall2 != null && !groupCall2.rtmp_stream) {
                                    z = true;
                                }
                                aoc.l(N0, null, false, Boolean.valueOf(z), eVar2.getParentActivity(), eVar2, eVar2.getAccountInstance());
                                break;
                            }
                        } else if (VoIPService.getSharedInstance() != null && (fragmentContextView.getContext() instanceof LaunchActivity)) {
                            db5.T0((LaunchActivity) fragmentContextView.getContext(), k5.a(VoIPService.getSharedInstance().getAccount()), null, null, false, null);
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
                                be2 be2Var = sharedInstance.groupCall;
                                TLRPC.Chat chat = sharedInstance.getChat();
                                TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) be2Var.d.f(sharedInstance.getSelfId());
                                if (groupCallParticipant != null && !groupCallParticipant.can_self_unmute && groupCallParticipant.muted && !de2.w(14, chat)) {
                                }
                            }
                            boolean z2 = !sharedInstance.isMicMute();
                            fragmentContextView.P = z2;
                            sharedInstance.setMicMute(z2, false, true);
                            if (fragmentContextView.E.K(fragmentContextView.P ? 15 : 29)) {
                                boolean z3 = fragmentContextView.P;
                                q49 q49Var = fragmentContextView.E;
                                if (z3) {
                                    q49Var.H(0);
                                } else {
                                    q49Var.H(14);
                                }
                            }
                            fragmentContextView.y.d();
                            brb.E0().c(true);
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
        t49 t49Var = new t49(context);
        this.x = t49Var;
        t49Var.setScaleType(scaleType);
        this.x.setAutoRepeat(true);
        this.x.f(R.raw.import_progress, 30, 30, null);
        asb.B(this.x, brb.K(hm.L(22.0f), brb.v0(i2, wqbVar)), asb.M(i2), wqbVar);
        addView(this.x, dve.d(22, 22.0f, 51, 7.0f, 7.0f, 0.0f, 0.0f));
        final byte b3 = 0;
        vq4 vq4Var = new vq4(this, context, context, b3);
        this.d = vq4Var;
        addView(vq4Var, dve.d(-1, 36.0f, 51, 35.0f, 0.0f, 36.0f, 0.0f));
        vq4 vq4Var2 = new vq4(this, context, context, b);
        this.e = vq4Var2;
        addView(vq4Var2, dve.d(-1, 36.0f, 51, 35.0f, 10.0f, 36.0f, 0.0f));
        ff1 ff1Var = new ff1();
        this.O = ff1Var;
        ff1Var.g = 1.0f;
        ff1Var.j = false;
        ey0 ey0Var = new ey0((byte) 2, context, this);
        this.M = ey0Var;
        ey0Var.setText(nd6.M0(2131743062, null));
        asb.X(this.M, brb.Ji, wqbVar);
        ey0 ey0Var2 = this.M;
        int L = hm.L(16.0f);
        int i3 = brb.Fi;
        int v0 = brb.v0(i3, wqbVar);
        int i4 = brb.Hi;
        int v02 = brb.v0(i4, wqbVar);
        asb.R(ey0Var2, brb.i0(L, L, L, L, v0, v02, v02), asb.M(i3), asb.M(i4), wqbVar);
        this.M.setTextSize(1, 14.0f);
        this.M.setTypeface(hm.o());
        this.M.setGravity(17);
        this.M.setPadding(hm.L(14.0f), 0, hm.L(14.0f), 0);
        addView(this.M, dve.d(-2, 28.0f, 53, 0.0f, 10.0f, 14.0f, 0.0f));
        final byte b4 = 3;
        this.M.setOnClickListener(new View.OnClickListener(this) { // from class: pq4
            public final /* synthetic */ FragmentContextView b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                be2 groupCall;
                int i32;
                long j;
                TL_stories.StoryItem t;
                byte b32 = b4;
                boolean z = false;
                FragmentContextView fragmentContextView = this.b;
                switch (b32) {
                    case 0:
                        float[] fArr = FragmentContextView.W0;
                        j02 j02Var = fragmentContextView.n;
                        wqb wqbVar2 = fragmentContextView.q0;
                        e eVar = fragmentContextView.h;
                        if (fragmentContextView.U == 2) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wqbVar2, eVar.getParentActivity());
                            String M0 = nd6.M0(2131744460, null);
                            ie ieVar = alertDialog$Builder.a;
                            ieVar.S = M0;
                            if (eVar instanceof bl3) {
                                ieVar.U = nd6.M0(2131744462, null);
                            } else {
                                TLRPC.Chat e = j02Var.e();
                                TLRPC.User i42 = j02Var.i();
                                if (e != null) {
                                    ieVar.U = hm.S2(nd6.a0("StopLiveLocationAlertToGroupText", null, 2131744461, e.title));
                                } else if (i42 != null) {
                                    ieVar.U = hm.S2(nd6.a0("StopLiveLocationAlertToUserText", null, 2131744459, nec.k(i42, true)));
                                } else {
                                    ieVar.U = nd6.M0(2131754081, null);
                                }
                            }
                            alertDialog$Builder.j(nd6.M0(2131744466, null), new oq4(fragmentContextView));
                            alertDialog$Builder.g(nd6.M0(2131752538, null), null);
                            alertDialog$Builder.o();
                            TextView textView = (TextView) ieVar.c(-1);
                            if (textView != null) {
                                asb.X(textView, brb.q7, wqbVar2);
                                break;
                            }
                        } else {
                            MediaController.z().m(true, true, false, false);
                            break;
                        }
                        break;
                    case 1:
                        float[] fArr2 = FragmentContextView.W0;
                        j02 j02Var2 = fragmentContextView.n;
                        wqb wqbVar3 = fragmentContextView.q0;
                        e eVar2 = fragmentContextView.h;
                        int i5 = fragmentContextView.U;
                        if (i5 == 6) {
                            wb6 wb6Var = wb6.N;
                            if (wb6Var != null) {
                                long j2 = wb6Var.b;
                                int i6 = wb6Var.e;
                                if (i6 != aec.t0) {
                                    LaunchActivity launchActivity = LaunchActivity.H1;
                                    if (launchActivity != null) {
                                        launchActivity.N0(i6);
                                    }
                                }
                                e S = LaunchActivity.S();
                                if (S != null && (t = ye7.t1(i6).P1().t(wb6Var.c, j2)) != null) {
                                    t.dialogId = j2;
                                    S.getOrCreateStoryViewer(i6).E(i6, fragmentContextView.getContext(), t, null);
                                    break;
                                }
                            }
                        } else if (i5 == 0) {
                            s67 s67Var = MediaController.z().v0;
                            if (eVar2 != null && s67Var != null) {
                                if (s67Var.I3()) {
                                    Activity W = hm.W(fragmentContextView.getContext());
                                    if (W instanceof LaunchActivity) {
                                        new i30(W, wqbVar3).show();
                                        break;
                                    } else if (hm.C1(LaunchActivity.H1)) {
                                        new i30(LaunchActivity.H1, wqbVar3).show();
                                        break;
                                    }
                                } else if (s67.B0(s67Var.k) == (j02Var2 != null ? j02Var2.a() : 0L)) {
                                    fragmentContextView.n.J(s67Var.e1(), 0, 0, 0, false, true);
                                    break;
                                } else {
                                    long B0 = s67.B0(s67Var.k);
                                    Bundle bundle = new Bundle();
                                    if (fh3.B(B0)) {
                                        bundle.putInt("enc_id", (int) (B0 & 4294967295L));
                                    } else if (fh3.D(B0)) {
                                        bundle.putLong("user_id", B0);
                                    } else {
                                        bundle.putLong("chat_id", -B0);
                                    }
                                    bundle.putInt("message_id", s67Var.e1());
                                    eVar2.presentFragment(new zv1(bundle), eVar2 instanceof zv1);
                                    break;
                                }
                            }
                        } else if (i5 == 1) {
                            fragmentContextView.getContext().startActivity(new Intent(fragmentContextView.getContext(), (Class<?>) LaunchActivity.class).setAction("voip"));
                            break;
                        } else if (i5 == 2) {
                            int i7 = aec.t0;
                            if (j02Var2 != null) {
                                j = j02Var2.a();
                                i32 = eVar2.getCurrentAccount();
                            } else {
                                if (hf6.g() == 1) {
                                    for (int i8 = 0; i8 < 4; i8++) {
                                        if (!hf6.f(i8).J.isEmpty()) {
                                            gf6 gf6Var = (gf6) hf6.f(i8).J.get(0);
                                            j = gf6Var.a;
                                            i32 = gf6Var.h.K1;
                                        }
                                    }
                                }
                                i32 = i7;
                                j = 0;
                            }
                            if (j != 0) {
                                fragmentContextView.k(hf6.f(i32).h(j));
                                break;
                            } else {
                                eVar2.showDialog(new yma(fragmentContextView.getContext(), new oq4(fragmentContextView), wqbVar3));
                                break;
                            }
                        } else if (i5 != 3) {
                            if (i5 != 4) {
                                if (i5 == 5) {
                                    zv1 zv1Var = (zv1) eVar2;
                                    if (eVar2.getSendMessagesHelper().A(zv1Var.a()) != null) {
                                        zq5 zq5Var = new zq5(fragmentContextView.getContext(), null, zv1Var, wqbVar3);
                                        zq5Var.I0 = new o1(fragmentContextView, (byte) 21);
                                        eVar2.showDialog(zq5Var);
                                        fragmentContextView.c(false);
                                        break;
                                    }
                                }
                            } else if (eVar2.getParentActivity() != null && (groupCall = j02Var2.getGroupCall()) != null) {
                                TLRPC.Chat N0 = eVar2.getMessagesController().N0(Long.valueOf(groupCall.c));
                                TLRPC.GroupCall groupCall2 = groupCall.b;
                                if (groupCall2 != null && !groupCall2.rtmp_stream) {
                                    z = true;
                                }
                                aoc.l(N0, null, false, Boolean.valueOf(z), eVar2.getParentActivity(), eVar2, eVar2.getAccountInstance());
                                break;
                            }
                        } else if (VoIPService.getSharedInstance() != null && (fragmentContextView.getContext() instanceof LaunchActivity)) {
                            db5.T0((LaunchActivity) fragmentContextView.getContext(), k5.a(VoIPService.getSharedInstance().getAccount()), null, null, false, null);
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
                                be2 be2Var = sharedInstance.groupCall;
                                TLRPC.Chat chat = sharedInstance.getChat();
                                TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) be2Var.d.f(sharedInstance.getSelfId());
                                if (groupCallParticipant != null && !groupCallParticipant.can_self_unmute && groupCallParticipant.muted && !de2.w(14, chat)) {
                                }
                            }
                            boolean z2 = !sharedInstance.isMicMute();
                            fragmentContextView.P = z2;
                            sharedInstance.setMicMute(z2, false, true);
                            if (fragmentContextView.E.K(fragmentContextView.P ? 15 : 29)) {
                                boolean z3 = fragmentContextView.P;
                                q49 q49Var = fragmentContextView.E;
                                if (z3) {
                                    q49Var.H(0);
                                } else {
                                    q49Var.H(14);
                                }
                            }
                            fragmentContextView.y.d();
                            brb.E0().c(true);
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
        int i5 = brb.x7;
        asb.s(imageView5, i5, wqbVar, mode);
        this.K.addView(this.L, dve.e(20, 20, 17));
        this.K.setBackground(brb.f0(brb.v0(i5, wqbVar) & 436207615, 1, hm.L(14.0f)));
        this.K.setContentDescription(nd6.M0(2131743472, null));
        this.K.setOnClickListener(new x10((byte) 7));
        this.K.setVisibility(8);
        addView(this.K, dve.d(36, 36.0f, 53, 0.0f, 0.0f, 36.0f, 0.0f));
        if (!this.o0) {
            h();
        }
        jd0 jd0Var = new jd0(context, false);
        this.b0 = jd0Var;
        jd0Var.setAvatarsTextSize(hm.L(21.0f));
        this.b0.setDelegate(new rq4(this, (byte) 1));
        this.b0.setVisibility(8);
        addView(this.b0, dve.e(op7.s1, 36, 51));
        this.E = new q49(R.raw.voice_muted, hm.L(16.0f), hm.L(20.0f), true, null);
        xq4 xq4Var = new xq4(this, context);
        this.y = xq4Var;
        asb.s(xq4Var, brb.A7, wqbVar, PorterDuff.Mode.SRC_IN);
        this.y.setBackground(brb.f0(brb.v0(i5, wqbVar) & 436207615, 1, hm.L(14.0f)));
        this.y.setAnimation(this.E);
        this.y.setScaleType(scaleType);
        this.y.setVisibility(8);
        addView(this.y, dve.d(36, 36.0f, 53, 0.0f, 0.0f, 2.0f, 0.0f));
        final byte b5 = 4;
        this.y.setOnClickListener(new View.OnClickListener(this) { // from class: pq4
            public final /* synthetic */ FragmentContextView b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                be2 groupCall;
                int i32;
                long j;
                TL_stories.StoryItem t;
                byte b32 = b5;
                boolean z = false;
                FragmentContextView fragmentContextView = this.b;
                switch (b32) {
                    case 0:
                        float[] fArr = FragmentContextView.W0;
                        j02 j02Var = fragmentContextView.n;
                        wqb wqbVar2 = fragmentContextView.q0;
                        e eVar = fragmentContextView.h;
                        if (fragmentContextView.U == 2) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wqbVar2, eVar.getParentActivity());
                            String M0 = nd6.M0(2131744460, null);
                            ie ieVar = alertDialog$Builder.a;
                            ieVar.S = M0;
                            if (eVar instanceof bl3) {
                                ieVar.U = nd6.M0(2131744462, null);
                            } else {
                                TLRPC.Chat e = j02Var.e();
                                TLRPC.User i42 = j02Var.i();
                                if (e != null) {
                                    ieVar.U = hm.S2(nd6.a0("StopLiveLocationAlertToGroupText", null, 2131744461, e.title));
                                } else if (i42 != null) {
                                    ieVar.U = hm.S2(nd6.a0("StopLiveLocationAlertToUserText", null, 2131744459, nec.k(i42, true)));
                                } else {
                                    ieVar.U = nd6.M0(2131754081, null);
                                }
                            }
                            alertDialog$Builder.j(nd6.M0(2131744466, null), new oq4(fragmentContextView));
                            alertDialog$Builder.g(nd6.M0(2131752538, null), null);
                            alertDialog$Builder.o();
                            TextView textView = (TextView) ieVar.c(-1);
                            if (textView != null) {
                                asb.X(textView, brb.q7, wqbVar2);
                                break;
                            }
                        } else {
                            MediaController.z().m(true, true, false, false);
                            break;
                        }
                        break;
                    case 1:
                        float[] fArr2 = FragmentContextView.W0;
                        j02 j02Var2 = fragmentContextView.n;
                        wqb wqbVar3 = fragmentContextView.q0;
                        e eVar2 = fragmentContextView.h;
                        int i52 = fragmentContextView.U;
                        if (i52 == 6) {
                            wb6 wb6Var = wb6.N;
                            if (wb6Var != null) {
                                long j2 = wb6Var.b;
                                int i6 = wb6Var.e;
                                if (i6 != aec.t0) {
                                    LaunchActivity launchActivity = LaunchActivity.H1;
                                    if (launchActivity != null) {
                                        launchActivity.N0(i6);
                                    }
                                }
                                e S = LaunchActivity.S();
                                if (S != null && (t = ye7.t1(i6).P1().t(wb6Var.c, j2)) != null) {
                                    t.dialogId = j2;
                                    S.getOrCreateStoryViewer(i6).E(i6, fragmentContextView.getContext(), t, null);
                                    break;
                                }
                            }
                        } else if (i52 == 0) {
                            s67 s67Var = MediaController.z().v0;
                            if (eVar2 != null && s67Var != null) {
                                if (s67Var.I3()) {
                                    Activity W = hm.W(fragmentContextView.getContext());
                                    if (W instanceof LaunchActivity) {
                                        new i30(W, wqbVar3).show();
                                        break;
                                    } else if (hm.C1(LaunchActivity.H1)) {
                                        new i30(LaunchActivity.H1, wqbVar3).show();
                                        break;
                                    }
                                } else if (s67.B0(s67Var.k) == (j02Var2 != null ? j02Var2.a() : 0L)) {
                                    fragmentContextView.n.J(s67Var.e1(), 0, 0, 0, false, true);
                                    break;
                                } else {
                                    long B0 = s67.B0(s67Var.k);
                                    Bundle bundle = new Bundle();
                                    if (fh3.B(B0)) {
                                        bundle.putInt("enc_id", (int) (B0 & 4294967295L));
                                    } else if (fh3.D(B0)) {
                                        bundle.putLong("user_id", B0);
                                    } else {
                                        bundle.putLong("chat_id", -B0);
                                    }
                                    bundle.putInt("message_id", s67Var.e1());
                                    eVar2.presentFragment(new zv1(bundle), eVar2 instanceof zv1);
                                    break;
                                }
                            }
                        } else if (i52 == 1) {
                            fragmentContextView.getContext().startActivity(new Intent(fragmentContextView.getContext(), (Class<?>) LaunchActivity.class).setAction("voip"));
                            break;
                        } else if (i52 == 2) {
                            int i7 = aec.t0;
                            if (j02Var2 != null) {
                                j = j02Var2.a();
                                i32 = eVar2.getCurrentAccount();
                            } else {
                                if (hf6.g() == 1) {
                                    for (int i8 = 0; i8 < 4; i8++) {
                                        if (!hf6.f(i8).J.isEmpty()) {
                                            gf6 gf6Var = (gf6) hf6.f(i8).J.get(0);
                                            j = gf6Var.a;
                                            i32 = gf6Var.h.K1;
                                        }
                                    }
                                }
                                i32 = i7;
                                j = 0;
                            }
                            if (j != 0) {
                                fragmentContextView.k(hf6.f(i32).h(j));
                                break;
                            } else {
                                eVar2.showDialog(new yma(fragmentContextView.getContext(), new oq4(fragmentContextView), wqbVar3));
                                break;
                            }
                        } else if (i52 != 3) {
                            if (i52 != 4) {
                                if (i52 == 5) {
                                    zv1 zv1Var = (zv1) eVar2;
                                    if (eVar2.getSendMessagesHelper().A(zv1Var.a()) != null) {
                                        zq5 zq5Var = new zq5(fragmentContextView.getContext(), null, zv1Var, wqbVar3);
                                        zq5Var.I0 = new o1(fragmentContextView, (byte) 21);
                                        eVar2.showDialog(zq5Var);
                                        fragmentContextView.c(false);
                                        break;
                                    }
                                }
                            } else if (eVar2.getParentActivity() != null && (groupCall = j02Var2.getGroupCall()) != null) {
                                TLRPC.Chat N0 = eVar2.getMessagesController().N0(Long.valueOf(groupCall.c));
                                TLRPC.GroupCall groupCall2 = groupCall.b;
                                if (groupCall2 != null && !groupCall2.rtmp_stream) {
                                    z = true;
                                }
                                aoc.l(N0, null, false, Boolean.valueOf(z), eVar2.getParentActivity(), eVar2, eVar2.getAccountInstance());
                                break;
                            }
                        } else if (VoIPService.getSharedInstance() != null && (fragmentContextView.getContext() instanceof LaunchActivity)) {
                            db5.T0((LaunchActivity) fragmentContextView.getContext(), k5.a(VoIPService.getSharedInstance().getAccount()), null, null, false, null);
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
                                be2 be2Var = sharedInstance.groupCall;
                                TLRPC.Chat chat = sharedInstance.getChat();
                                TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) be2Var.d.f(sharedInstance.getSelfId());
                                if (groupCallParticipant != null && !groupCallParticipant.can_self_unmute && groupCallParticipant.muted && !de2.w(14, chat)) {
                                }
                            }
                            boolean z2 = !sharedInstance.isMicMute();
                            fragmentContextView.P = z2;
                            sharedInstance.setMicMute(z2, false, true);
                            if (fragmentContextView.E.K(fragmentContextView.P ? 15 : 29)) {
                                boolean z3 = fragmentContextView.P;
                                q49 q49Var = fragmentContextView.E;
                                if (z3) {
                                    q49Var.H(0);
                                } else {
                                    q49Var.H(14);
                                }
                            }
                            fragmentContextView.y.d();
                            brb.E0().c(true);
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
        asb.s(this.F, i5, wqbVar, mode);
        this.F.setBackground(brb.f0(brb.v0(i5, wqbVar) & 436207615, 1, hm.L(14.0f)));
        this.F.setScaleType(scaleType);
        addView(this.F, dve.d(36, 36.0f, 53, 0.0f, 0.0f, 4.0f, 0.0f));
        this.F.setOnClickListener(new View.OnClickListener(this) { // from class: pq4
            public final /* synthetic */ FragmentContextView b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                be2 groupCall;
                int i32;
                long j;
                TL_stories.StoryItem t;
                byte b32 = b3;
                boolean z = false;
                FragmentContextView fragmentContextView = this.b;
                switch (b32) {
                    case 0:
                        float[] fArr = FragmentContextView.W0;
                        j02 j02Var = fragmentContextView.n;
                        wqb wqbVar2 = fragmentContextView.q0;
                        e eVar = fragmentContextView.h;
                        if (fragmentContextView.U == 2) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wqbVar2, eVar.getParentActivity());
                            String M0 = nd6.M0(2131744460, null);
                            ie ieVar = alertDialog$Builder.a;
                            ieVar.S = M0;
                            if (eVar instanceof bl3) {
                                ieVar.U = nd6.M0(2131744462, null);
                            } else {
                                TLRPC.Chat e = j02Var.e();
                                TLRPC.User i42 = j02Var.i();
                                if (e != null) {
                                    ieVar.U = hm.S2(nd6.a0("StopLiveLocationAlertToGroupText", null, 2131744461, e.title));
                                } else if (i42 != null) {
                                    ieVar.U = hm.S2(nd6.a0("StopLiveLocationAlertToUserText", null, 2131744459, nec.k(i42, true)));
                                } else {
                                    ieVar.U = nd6.M0(2131754081, null);
                                }
                            }
                            alertDialog$Builder.j(nd6.M0(2131744466, null), new oq4(fragmentContextView));
                            alertDialog$Builder.g(nd6.M0(2131752538, null), null);
                            alertDialog$Builder.o();
                            TextView textView = (TextView) ieVar.c(-1);
                            if (textView != null) {
                                asb.X(textView, brb.q7, wqbVar2);
                                break;
                            }
                        } else {
                            MediaController.z().m(true, true, false, false);
                            break;
                        }
                        break;
                    case 1:
                        float[] fArr2 = FragmentContextView.W0;
                        j02 j02Var2 = fragmentContextView.n;
                        wqb wqbVar3 = fragmentContextView.q0;
                        e eVar2 = fragmentContextView.h;
                        int i52 = fragmentContextView.U;
                        if (i52 == 6) {
                            wb6 wb6Var = wb6.N;
                            if (wb6Var != null) {
                                long j2 = wb6Var.b;
                                int i6 = wb6Var.e;
                                if (i6 != aec.t0) {
                                    LaunchActivity launchActivity = LaunchActivity.H1;
                                    if (launchActivity != null) {
                                        launchActivity.N0(i6);
                                    }
                                }
                                e S = LaunchActivity.S();
                                if (S != null && (t = ye7.t1(i6).P1().t(wb6Var.c, j2)) != null) {
                                    t.dialogId = j2;
                                    S.getOrCreateStoryViewer(i6).E(i6, fragmentContextView.getContext(), t, null);
                                    break;
                                }
                            }
                        } else if (i52 == 0) {
                            s67 s67Var = MediaController.z().v0;
                            if (eVar2 != null && s67Var != null) {
                                if (s67Var.I3()) {
                                    Activity W = hm.W(fragmentContextView.getContext());
                                    if (W instanceof LaunchActivity) {
                                        new i30(W, wqbVar3).show();
                                        break;
                                    } else if (hm.C1(LaunchActivity.H1)) {
                                        new i30(LaunchActivity.H1, wqbVar3).show();
                                        break;
                                    }
                                } else if (s67.B0(s67Var.k) == (j02Var2 != null ? j02Var2.a() : 0L)) {
                                    fragmentContextView.n.J(s67Var.e1(), 0, 0, 0, false, true);
                                    break;
                                } else {
                                    long B0 = s67.B0(s67Var.k);
                                    Bundle bundle = new Bundle();
                                    if (fh3.B(B0)) {
                                        bundle.putInt("enc_id", (int) (B0 & 4294967295L));
                                    } else if (fh3.D(B0)) {
                                        bundle.putLong("user_id", B0);
                                    } else {
                                        bundle.putLong("chat_id", -B0);
                                    }
                                    bundle.putInt("message_id", s67Var.e1());
                                    eVar2.presentFragment(new zv1(bundle), eVar2 instanceof zv1);
                                    break;
                                }
                            }
                        } else if (i52 == 1) {
                            fragmentContextView.getContext().startActivity(new Intent(fragmentContextView.getContext(), (Class<?>) LaunchActivity.class).setAction("voip"));
                            break;
                        } else if (i52 == 2) {
                            int i7 = aec.t0;
                            if (j02Var2 != null) {
                                j = j02Var2.a();
                                i32 = eVar2.getCurrentAccount();
                            } else {
                                if (hf6.g() == 1) {
                                    for (int i8 = 0; i8 < 4; i8++) {
                                        if (!hf6.f(i8).J.isEmpty()) {
                                            gf6 gf6Var = (gf6) hf6.f(i8).J.get(0);
                                            j = gf6Var.a;
                                            i32 = gf6Var.h.K1;
                                        }
                                    }
                                }
                                i32 = i7;
                                j = 0;
                            }
                            if (j != 0) {
                                fragmentContextView.k(hf6.f(i32).h(j));
                                break;
                            } else {
                                eVar2.showDialog(new yma(fragmentContextView.getContext(), new oq4(fragmentContextView), wqbVar3));
                                break;
                            }
                        } else if (i52 != 3) {
                            if (i52 != 4) {
                                if (i52 == 5) {
                                    zv1 zv1Var = (zv1) eVar2;
                                    if (eVar2.getSendMessagesHelper().A(zv1Var.a()) != null) {
                                        zq5 zq5Var = new zq5(fragmentContextView.getContext(), null, zv1Var, wqbVar3);
                                        zq5Var.I0 = new o1(fragmentContextView, (byte) 21);
                                        eVar2.showDialog(zq5Var);
                                        fragmentContextView.c(false);
                                        break;
                                    }
                                }
                            } else if (eVar2.getParentActivity() != null && (groupCall = j02Var2.getGroupCall()) != null) {
                                TLRPC.Chat N0 = eVar2.getMessagesController().N0(Long.valueOf(groupCall.c));
                                TLRPC.GroupCall groupCall2 = groupCall.b;
                                if (groupCall2 != null && !groupCall2.rtmp_stream) {
                                    z = true;
                                }
                                aoc.l(N0, null, false, Boolean.valueOf(z), eVar2.getParentActivity(), eVar2, eVar2.getAccountInstance());
                                break;
                            }
                        } else if (VoIPService.getSharedInstance() != null && (fragmentContextView.getContext() instanceof LaunchActivity)) {
                            db5.T0((LaunchActivity) fragmentContextView.getContext(), k5.a(VoIPService.getSharedInstance().getAccount()), null, null, false, null);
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
                                be2 be2Var = sharedInstance.groupCall;
                                TLRPC.Chat chat = sharedInstance.getChat();
                                TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) be2Var.d.f(sharedInstance.getSelfId());
                                if (groupCallParticipant != null && !groupCallParticipant.can_self_unmute && groupCallParticipant.muted && !de2.w(14, chat)) {
                                }
                            }
                            boolean z2 = !sharedInstance.isMicMute();
                            fragmentContextView.P = z2;
                            sharedInstance.setMicMute(z2, false, true);
                            if (fragmentContextView.E.K(fragmentContextView.P ? 15 : 29)) {
                                boolean z3 = fragmentContextView.P;
                                q49 q49Var = fragmentContextView.E;
                                if (z3) {
                                    q49Var.H(0);
                                } else {
                                    q49Var.H(14);
                                }
                            }
                            fragmentContextView.y.d();
                            brb.E0().c(true);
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
        addView(b6Var, dve.d(-1, -2.0f, 48, 96.0f, 3.0f, 96.0f, 0.0f));
        setOnClickListener(new View.OnClickListener(this) { // from class: pq4
            public final /* synthetic */ FragmentContextView b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                be2 groupCall;
                int i32;
                long j;
                TL_stories.StoryItem t;
                byte b32 = b;
                boolean z = false;
                FragmentContextView fragmentContextView = this.b;
                switch (b32) {
                    case 0:
                        float[] fArr = FragmentContextView.W0;
                        j02 j02Var = fragmentContextView.n;
                        wqb wqbVar2 = fragmentContextView.q0;
                        e eVar = fragmentContextView.h;
                        if (fragmentContextView.U == 2) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wqbVar2, eVar.getParentActivity());
                            String M0 = nd6.M0(2131744460, null);
                            ie ieVar = alertDialog$Builder.a;
                            ieVar.S = M0;
                            if (eVar instanceof bl3) {
                                ieVar.U = nd6.M0(2131744462, null);
                            } else {
                                TLRPC.Chat e = j02Var.e();
                                TLRPC.User i42 = j02Var.i();
                                if (e != null) {
                                    ieVar.U = hm.S2(nd6.a0("StopLiveLocationAlertToGroupText", null, 2131744461, e.title));
                                } else if (i42 != null) {
                                    ieVar.U = hm.S2(nd6.a0("StopLiveLocationAlertToUserText", null, 2131744459, nec.k(i42, true)));
                                } else {
                                    ieVar.U = nd6.M0(2131754081, null);
                                }
                            }
                            alertDialog$Builder.j(nd6.M0(2131744466, null), new oq4(fragmentContextView));
                            alertDialog$Builder.g(nd6.M0(2131752538, null), null);
                            alertDialog$Builder.o();
                            TextView textView = (TextView) ieVar.c(-1);
                            if (textView != null) {
                                asb.X(textView, brb.q7, wqbVar2);
                                break;
                            }
                        } else {
                            MediaController.z().m(true, true, false, false);
                            break;
                        }
                        break;
                    case 1:
                        float[] fArr2 = FragmentContextView.W0;
                        j02 j02Var2 = fragmentContextView.n;
                        wqb wqbVar3 = fragmentContextView.q0;
                        e eVar2 = fragmentContextView.h;
                        int i52 = fragmentContextView.U;
                        if (i52 == 6) {
                            wb6 wb6Var = wb6.N;
                            if (wb6Var != null) {
                                long j2 = wb6Var.b;
                                int i6 = wb6Var.e;
                                if (i6 != aec.t0) {
                                    LaunchActivity launchActivity = LaunchActivity.H1;
                                    if (launchActivity != null) {
                                        launchActivity.N0(i6);
                                    }
                                }
                                e S = LaunchActivity.S();
                                if (S != null && (t = ye7.t1(i6).P1().t(wb6Var.c, j2)) != null) {
                                    t.dialogId = j2;
                                    S.getOrCreateStoryViewer(i6).E(i6, fragmentContextView.getContext(), t, null);
                                    break;
                                }
                            }
                        } else if (i52 == 0) {
                            s67 s67Var = MediaController.z().v0;
                            if (eVar2 != null && s67Var != null) {
                                if (s67Var.I3()) {
                                    Activity W = hm.W(fragmentContextView.getContext());
                                    if (W instanceof LaunchActivity) {
                                        new i30(W, wqbVar3).show();
                                        break;
                                    } else if (hm.C1(LaunchActivity.H1)) {
                                        new i30(LaunchActivity.H1, wqbVar3).show();
                                        break;
                                    }
                                } else if (s67.B0(s67Var.k) == (j02Var2 != null ? j02Var2.a() : 0L)) {
                                    fragmentContextView.n.J(s67Var.e1(), 0, 0, 0, false, true);
                                    break;
                                } else {
                                    long B0 = s67.B0(s67Var.k);
                                    Bundle bundle = new Bundle();
                                    if (fh3.B(B0)) {
                                        bundle.putInt("enc_id", (int) (B0 & 4294967295L));
                                    } else if (fh3.D(B0)) {
                                        bundle.putLong("user_id", B0);
                                    } else {
                                        bundle.putLong("chat_id", -B0);
                                    }
                                    bundle.putInt("message_id", s67Var.e1());
                                    eVar2.presentFragment(new zv1(bundle), eVar2 instanceof zv1);
                                    break;
                                }
                            }
                        } else if (i52 == 1) {
                            fragmentContextView.getContext().startActivity(new Intent(fragmentContextView.getContext(), (Class<?>) LaunchActivity.class).setAction("voip"));
                            break;
                        } else if (i52 == 2) {
                            int i7 = aec.t0;
                            if (j02Var2 != null) {
                                j = j02Var2.a();
                                i32 = eVar2.getCurrentAccount();
                            } else {
                                if (hf6.g() == 1) {
                                    for (int i8 = 0; i8 < 4; i8++) {
                                        if (!hf6.f(i8).J.isEmpty()) {
                                            gf6 gf6Var = (gf6) hf6.f(i8).J.get(0);
                                            j = gf6Var.a;
                                            i32 = gf6Var.h.K1;
                                        }
                                    }
                                }
                                i32 = i7;
                                j = 0;
                            }
                            if (j != 0) {
                                fragmentContextView.k(hf6.f(i32).h(j));
                                break;
                            } else {
                                eVar2.showDialog(new yma(fragmentContextView.getContext(), new oq4(fragmentContextView), wqbVar3));
                                break;
                            }
                        } else if (i52 != 3) {
                            if (i52 != 4) {
                                if (i52 == 5) {
                                    zv1 zv1Var = (zv1) eVar2;
                                    if (eVar2.getSendMessagesHelper().A(zv1Var.a()) != null) {
                                        zq5 zq5Var = new zq5(fragmentContextView.getContext(), null, zv1Var, wqbVar3);
                                        zq5Var.I0 = new o1(fragmentContextView, (byte) 21);
                                        eVar2.showDialog(zq5Var);
                                        fragmentContextView.c(false);
                                        break;
                                    }
                                }
                            } else if (eVar2.getParentActivity() != null && (groupCall = j02Var2.getGroupCall()) != null) {
                                TLRPC.Chat N0 = eVar2.getMessagesController().N0(Long.valueOf(groupCall.c));
                                TLRPC.GroupCall groupCall2 = groupCall.b;
                                if (groupCall2 != null && !groupCall2.rtmp_stream) {
                                    z = true;
                                }
                                aoc.l(N0, null, false, Boolean.valueOf(z), eVar2.getParentActivity(), eVar2, eVar2.getAccountInstance());
                                break;
                            }
                        } else if (VoIPService.getSharedInstance() != null && (fragmentContextView.getContext() instanceof LaunchActivity)) {
                            db5.T0((LaunchActivity) fragmentContextView.getContext(), k5.a(VoIPService.getSharedInstance().getAccount()), null, null, false, null);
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
                                be2 be2Var = sharedInstance.groupCall;
                                TLRPC.Chat chat = sharedInstance.getChat();
                                TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) be2Var.d.f(sharedInstance.getSelfId());
                                if (groupCallParticipant != null && !groupCallParticipant.can_self_unmute && groupCallParticipant.muted && !de2.w(14, chat)) {
                                }
                            }
                            boolean z2 = !sharedInstance.isMicMute();
                            fragmentContextView.P = z2;
                            sharedInstance.setMicMute(z2, false, true);
                            if (fragmentContextView.E.K(fragmentContextView.P ? 15 : 29)) {
                                boolean z3 = fragmentContextView.P;
                                q49 q49Var = fragmentContextView.E;
                                if (z3) {
                                    q49Var.H(0);
                                } else {
                                    q49Var.H(14);
                                }
                            }
                            fragmentContextView.y.d();
                            brb.E0().c(true);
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
        j02 j02Var = this.n;
        if (j02Var != null) {
            byte b = 3;
            if (this.T && ((i = this.U) == 1 || i == 3)) {
                return;
            }
            b();
            org.telegram.ui.ActionBar.e eVar = this.h;
            aaa A = eVar.getSendMessagesHelper().A(j02Var.a());
            View fragmentView = eVar.getFragmentView();
            if (!z && fragmentView != null && (fragmentView.getParent() == null || ((View) fragmentView.getParent()).getVisibility() != 0)) {
                z = true;
            }
            Dialog visibleDialog = eVar.getVisibleDialog();
            if ((j() || j02Var.n() || ((visibleDialog instanceof zq5) && !((zq5) visibleDialog).J)) && A != null) {
                A = null;
            }
            qo qoVar = this.u0;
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
                qoVar.d();
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.f = animatorSet2;
                animatorSet2.playTogether(ObjectAnimator.ofFloat(this, "topPadding", 0.0f));
                this.f.setDuration(220L);
                this.f.setInterpolator(r53.f);
                this.f.addListener(new sq4(this, b));
                this.f.start();
                return;
            }
            if (this.U != 5 && this.f != null && !z) {
                this.z0 = true;
                return;
            }
            r(5);
            if (z && this.S == 0.0f) {
                setTopPadding(hm.M(getStyleHeight()));
                zq4 zq4Var = this.p0;
                if (zq4Var != null) {
                    ((bia) zq4Var).b(true);
                    ((bia) this.p0).b(false);
                }
            }
            if (!this.T) {
                if (!z) {
                    AnimatorSet animatorSet3 = this.f;
                    if (animatorSet3 != null) {
                        animatorSet3.cancel();
                        this.f = null;
                    }
                    qoVar.d();
                    this.f = new AnimatorSet();
                    zq4 zq4Var2 = this.p0;
                    if (zq4Var2 != null) {
                        ((bia) zq4Var2).b(true);
                    }
                    this.f.playTogether(ObjectAnimator.ofFloat(this, "topPadding", hm.M(getStyleHeight())));
                    this.f.setDuration(200L);
                    this.f.addListener(new sq4(this, (byte) 4));
                    this.f.start();
                }
                this.T = true;
                setVisibility(0);
            }
            int i3 = this.Q;
            int i4 = A.l;
            if (i3 != i4) {
                this.Q = i4;
                this.d.b(hm.S2(nd6.a0("ImportUploading", null, 2131748944, Integer.valueOf(i4))), false);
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
        boolean z2 = eVar instanceof bl3;
        byte b = 0;
        boolean i = z2 ? hf6.g() != 0 : hf6.f(eVar.getCurrentAccount()).i(this.n.a());
        e14 e14Var = this.t0;
        if (!i) {
            this.s0 = -1;
            hm.r(e14Var);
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
                this.f.addListener(new sq4(this, (byte) 11));
                this.f.start();
                return;
            }
            return;
        }
        b();
        r(2);
        this.b.setImageDrawable(new iha(getContext(), 1));
        if (z && this.S == 0.0f) {
            setTopPadding(hm.M(getStyleHeight()));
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
                animatorSet4.playTogether(ObjectAnimator.ofFloat(this, "topPadding", hm.M(getStyleHeight())));
                this.f.setDuration(200L);
                this.f.addListener(new sq4(this, b));
                this.f.start();
            }
            this.T = true;
            setVisibility(0);
        }
        if (!z2) {
            e14Var.run();
            f();
            return;
        }
        String M02 = nd6.M0(2131748562, null);
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < 4; i2++) {
            arrayList.addAll(hf6.f(i2).J);
        }
        if (arrayList.size() == 1) {
            gf6 gf6Var = (gf6) arrayList.get(0);
            long B0 = s67.B0(gf6Var.h.k);
            boolean D = fh3.D(B0);
            s67 s67Var = gf6Var.h;
            if (D) {
                G = nec.k(ye7.t1(s67Var.K1).Y1(Long.valueOf(B0)), true);
                M0 = nd6.M0(2131753926, null);
            } else {
                TLRPC.Chat N0 = ye7.t1(s67Var.K1).N0(Long.valueOf(-B0));
                G = N0 != null ? N0.title : "";
                M0 = nd6.M0(2131753925, null);
            }
        } else {
            G = nd6.G(arrayList.size(), "Chats", new Object[0]);
            M0 = nd6.M0(2131753924, null);
        }
        String format = String.format(M0, M02, G);
        int indexOf = format.indexOf(M02);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(format);
        int i3 = 0;
        while (i3 < 2) {
            vq4 vq4Var = this.d;
            TextView textView = i3 == 0 ? vq4Var.getTextView() : vq4Var.getNextTextView();
            if (textView != null) {
                textView.setEllipsize(TextUtils.TruncateAt.END);
            }
            i3++;
        }
        spannableStringBuilder.setSpan(new bbc(hm.o(), brb.v0(brb.t7, this.q0)), indexOf, M02.length() + indexOf, 18);
        this.d.b(spannableStringBuilder, false);
    }

    @Override // kp7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        VoIPService sharedInstance;
        TLRPC.GroupCallParticipant groupCallParticipant;
        if (i == op7.G4) {
            d(false);
            return;
        }
        if (i == op7.F2) {
            e(false);
            return;
        }
        int i3 = op7.I4;
        j02 j02Var = this.n;
        if (i == i3) {
            if (j02Var != null) {
                if (j02Var.a() == ((Long) objArr[0]).longValue()) {
                    f();
                    return;
                }
                return;
            }
            return;
        }
        if (i == op7.h2 || i == op7.g2 || i == op7.f2 || i == op7.C2) {
            int i4 = this.U;
            if (i4 == 1 || i4 == 3 || i4 == 4) {
                a(false);
            }
            g(false);
            return;
        }
        int i5 = op7.u2;
        if (i == i5 || i == op7.v2 || i == op7.E2) {
            a(false);
            if (this.U != 3 || (sharedInstance = VoIPService.getSharedInstance()) == null || sharedInstance.groupCall == null) {
                return;
            }
            if (i == i5) {
                sharedInstance.registerStateListener(this);
            }
            int callState = sharedInstance.getCallState();
            if (callState == 1 || callState == 2 || callState == 6 || callState == 5 || this.y == null || (groupCallParticipant = (TLRPC.GroupCallParticipant) sharedInstance.groupCall.d.f(sharedInstance.getSelfId())) == null || groupCallParticipant.can_self_unmute || !groupCallParticipant.muted || de2.w(14, sharedInstance.getChat())) {
                return;
            }
            sharedInstance.setMicMute(true, false, false);
            long uptimeMillis = SystemClock.uptimeMillis();
            this.y.dispatchTouchEvent(MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0));
            return;
        }
        if (i == op7.B2) {
            b();
            if (this.T && this.U == 4) {
                be2 groupCall = j02Var.getGroupCall();
                if (groupCall != null && this.e != null) {
                    if (groupCall.k()) {
                        this.e.b(nd6.W(4, groupCall.b.schedule_date, true), false);
                    } else {
                        TLRPC.GroupCall groupCall2 = groupCall.b;
                        int i6 = groupCall2.participants_count;
                        vq4 vq4Var = this.e;
                        boolean z = groupCall2.rtmp_stream;
                        if (i6 == 0) {
                            vq4Var.b(nd6.M0(z ? 2131743155 : 2131748336, null), false);
                        } else {
                            vq4Var.b(nd6.G(i6, z ? "ViewersWatching" : "Participants", new Object[0]), false);
                        }
                    }
                }
                o(true);
                return;
            }
            return;
        }
        if (i == op7.v1) {
            int i7 = this.U;
            if (i7 == 1 || i7 == 3 || i7 == 4) {
                a(false);
            }
            c(false);
            return;
        }
        if (i == op7.M4) {
            q(true);
            return;
        }
        int i8 = op7.Q4;
        ec1 ec1Var = this.a;
        if (i == i8) {
            if (VoIPService.getSharedInstance() == null || VoIPService.getSharedInstance().isMicMute()) {
                this.N0 = 0.0f;
            } else {
                this.N0 = Math.min(8500.0f, ((Float) objArr[0]).floatValue() * 4000.0f) / 8500.0f;
            }
            if (VoIPService.getSharedInstance() != null) {
                brb.E0().a(Math.max(this.M0, this.N0));
                ec1Var.f(Math.max(this.M0, this.N0));
                return;
            }
            return;
        }
        if (i != op7.R4) {
            if (i == op7.e2 && this.U == 0) {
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
            brb.E0().a(Math.max(this.M0, this.N0));
            ec1Var.f(Math.max(this.M0, this.N0));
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
        ar4 ar4Var;
        s67 s67Var;
        if (this.r != null) {
            if (!this.R0 || getVisibility() == 0) {
                int i2 = this.U;
                float f12 = 1.0f;
                if (i2 == 3 || i2 == 1) {
                    brb.E0().c(this.P0);
                    this.a.h(this.P0);
                    getStyleHeight();
                    Typeface typeface = hm.a;
                    q E0 = brb.E0();
                    float measuredWidth = getMeasuredWidth();
                    float measuredHeight = getMeasuredHeight();
                    Paint paint = E0.m;
                    int i3 = 0;
                    while (true) {
                        ar4[] ar4VarArr = E0.a;
                        if (i3 >= ar4VarArr.length) {
                            break;
                        }
                        ar4 ar4Var2 = ar4VarArr[i3];
                        int i4 = ar4Var2.i;
                        if (i4 == 0) {
                            if (ar4Var2.j != brb.w0(null, ar4Var2.m, false) || ar4Var2.k != brb.w0(null, ar4Var2.n, false)) {
                                ar4Var2.a();
                            }
                        } else if (i4 == 1) {
                            if (ar4Var2.j != brb.w0(null, ar4Var2.o, false) || ar4Var2.k != brb.w0(null, ar4Var2.p, false)) {
                                ar4Var2.a();
                            }
                        } else if (i4 == 3 && (ar4Var2.j != brb.w0(null, ar4Var2.q, false) || ar4Var2.k != brb.w0(null, ar4Var2.r, false))) {
                            ar4Var2.a();
                        }
                        i3++;
                    }
                    boolean z5 = E0.l.size() > 0;
                    if (0.0f <= measuredHeight) {
                        ar4 ar4Var3 = E0.b;
                        if (ar4Var3 != null && (ar4Var = E0.c) != null) {
                            int i5 = ar4Var.i;
                            int i6 = ar4Var3.i;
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
                                                ar4 ar4Var4 = E0.b;
                                                if (ar4Var4 == null) {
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
                                                    Matrix matrix = ar4Var4.h;
                                                    z3 = z2;
                                                    int i9 = ar4Var4.i;
                                                    if (i9 == 2) {
                                                        f5 = measuredWidth;
                                                        z4 = z;
                                                    } else {
                                                        float f26 = ar4Var4.e;
                                                        if (f26 == f24 || ar4Var4.f >= f26) {
                                                            SecureRandom secureRandom = Utilities.b;
                                                            f8 = f25;
                                                            ar4Var4.e = secureRandom.nextInt(700) + 500;
                                                            ar4Var4.f = f24;
                                                            if (ar4Var4.a == -1.0f) {
                                                                z4 = z;
                                                                if (i9 == 3) {
                                                                    f5 = measuredWidth;
                                                                    f9 = 100.0f;
                                                                    ar4Var4.a = ow6.d(secureRandom.nextInt(100), 0.05f, 100.0f, -0.3f);
                                                                    ar4Var4.b = ow6.d(secureRandom.nextInt(100), 0.05f, 100.0f, 0.7f);
                                                                } else {
                                                                    f5 = measuredWidth;
                                                                    f9 = 100.0f;
                                                                    if (i9 == 0) {
                                                                        ar4Var4.a = ow6.d(secureRandom.nextInt(100), 0.2f, 100.0f, -0.3f);
                                                                        ar4Var4.b = ow6.d(secureRandom.nextInt(100), 0.3f, 100.0f, 0.7f);
                                                                    } else {
                                                                        ar4Var4.a = b10.B(secureRandom.nextInt(100), 100.0f, 0.2f, 1.1f);
                                                                        ar4Var4.b = (secureRandom.nextInt(100) * 4.0f) / 100.0f;
                                                                    }
                                                                }
                                                            } else {
                                                                f5 = measuredWidth;
                                                                z4 = z;
                                                                f9 = 100.0f;
                                                            }
                                                            ar4Var4.c = ar4Var4.a;
                                                            ar4Var4.d = ar4Var4.b;
                                                            if (i9 == 3) {
                                                                ar4Var4.a = ow6.d(secureRandom.nextInt(100), 0.05f, f9, -0.3f);
                                                                ar4Var4.b = ow6.d(secureRandom.nextInt(100), 0.05f, f9, 0.7f);
                                                            } else if (i9 == 0) {
                                                                ar4Var4.a = ow6.d(secureRandom.nextInt(100), 0.2f, f9, -0.3f);
                                                                ar4Var4.b = ow6.d(secureRandom.nextInt(100), 0.3f, f9, 0.7f);
                                                            } else {
                                                                ar4Var4.a = b10.B(secureRandom.nextInt(100), f9, 0.2f, 1.1f);
                                                                ar4Var4.b = (secureRandom.nextInt(100) * 4.0f) / f9;
                                                            }
                                                        } else {
                                                            f8 = f25;
                                                            f5 = measuredWidth;
                                                            z4 = z;
                                                        }
                                                        float f27 = j;
                                                        float f28 = (f27 * 0.02f * f8) + (f27 * f3) + ar4Var4.f;
                                                        ar4Var4.f = f28;
                                                        float f29 = ar4Var4.e;
                                                        if (f28 > f29) {
                                                            ar4Var4.f = f29;
                                                            f28 = f29;
                                                        }
                                                        float interpolation = r53.g.getInterpolation(f28 / f29);
                                                        float f30 = i8;
                                                        float f31 = ar4Var4.c;
                                                        float f32 = ((((ar4Var4.a - f31) * interpolation) + f31) * f30) - 200.0f;
                                                        float f33 = ar4Var4.d;
                                                        float f34 = ((((ar4Var4.b - f33) * interpolation) + f33) * i7) - 200.0f;
                                                        float f35 = (f30 / 400.0f) * ((i9 == 0 || i9 == 3) ? 3.0f : 1.5f);
                                                        matrix.reset();
                                                        matrix.postTranslate(f32, f34);
                                                        matrix.postScale(f35, f35, f32 + 200.0f, f34 + 200.0f);
                                                        ar4Var4.g.setLocalMatrix(matrix);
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
                                                ar4 ar4Var5 = E0.c;
                                                if (ar4Var5 == null) {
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
                                                    ar4Var5.b(paint);
                                                    f3 = f12;
                                                    z3 = z2;
                                                    f5 = measuredWidth;
                                                    z4 = z;
                                                    f6 = 0.0f;
                                                }
                                            }
                                            if (i != 1) {
                                                paint.setAlpha(op7.d4);
                                            } else if (z4) {
                                                paint.setAlpha(op7.d4);
                                            } else {
                                                paint.setAlpha((int) (255.0f * f7));
                                            }
                                            if (i == 1 && z4) {
                                                E0.n.rewind();
                                                f10 = f2;
                                                float f36 = f6;
                                                float f37 = f5;
                                                E0.n.addCircle(f5 - hm.L(18.0f), bq1.z(measuredHeight, f10, 2.0f, f10), te4.z(f37, f36, 1.1f, f7), Path.Direction.CW);
                                                canvas.save();
                                                canvas.clipPath(E0.n);
                                                measuredWidth = f37;
                                                j2 = j;
                                                f11 = 0.0f;
                                                canvas.drawRoundRect(f36, f10, measuredWidth, measuredHeight, hm.L(18.0f), hm.L(18.0f), paint);
                                                canvas.restore();
                                            } else {
                                                j2 = j;
                                                f10 = f2;
                                                measuredWidth = f5;
                                                f11 = 0.0f;
                                                canvas.drawRoundRect(f6, f10, measuredWidth, measuredHeight, hm.L(18.0f), hm.L(18.0f), paint);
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
                if (this.U == 0 && (s67Var = MediaController.z().v0) != null) {
                    float f38 = -hm.N(f);
                    float R1 = hm.R1(f38, hm.N(f) + getMeasuredWidth(), s67Var.b0);
                    float measuredHeight2 = getMeasuredHeight();
                    float N = measuredHeight2 - hm.N(2.0f);
                    int v0 = brb.v0(brb.Yl, this.q0);
                    Paint paint2 = this.Q0;
                    paint2.setColor(v0);
                    canvas.drawRoundRect(f38, N, R1, measuredHeight2, hm.N(f), hm.N(f), paint2);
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
        wb6 wb6Var = wb6.N;
        qo qoVar = this.u0;
        byte b = 6;
        if (wb6Var != null) {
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
                qoVar.d();
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.f = animatorSet2;
                animatorSet2.playTogether(ObjectAnimator.ofFloat(this, "topPadding", 0.0f));
                this.f.setDuration(220L);
                this.f.setInterpolator(r53.f);
                this.f.addListener(new sq4(this, b));
                this.f.start();
                return;
            }
            r(6);
            if (this.T) {
                setTopPadding(hm.M(getStyleHeight()));
                setVisibility(0);
            } else {
                if (z) {
                    setTopPadding(hm.M(getStyleHeight()));
                    n();
                } else {
                    AnimatorSet animatorSet3 = this.f;
                    if (animatorSet3 != null) {
                        animatorSet3.cancel();
                        this.f = null;
                    }
                    this.f = new AnimatorSet();
                    this.v0.d();
                    this.f.playTogether(ObjectAnimator.ofFloat(this, "topPadding", hm.M(getStyleHeight())));
                    this.f.setDuration(220L);
                    this.f.setInterpolator(r53.f);
                    this.f.addListener(new sq4(this, (byte) 7));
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
                    qoVar.d();
                    AnimatorSet animatorSet5 = new AnimatorSet();
                    this.f = animatorSet5;
                    animatorSet5.playTogether(ObjectAnimator.ofFloat(this, "topPadding", 0.0f));
                    this.f.setDuration(220L);
                    this.f.setInterpolator(r53.f);
                    this.f.addListener(new sq4(this, (byte) 5));
                    this.f.start();
                }
            } else if (z2 && this.U == -1) {
                this.T = false;
                setVisibility(8);
            }
        }
        wb6 wb6Var2 = wb6.N;
        if (wb6Var2 == null || this.U != 6) {
            return;
        }
        vq4 vq4Var = this.d;
        TLRPC.GroupCall groupCall = wb6Var2.s;
        vq4Var.setText(nd6.H(',', "LiveStoryTopPanelWatching", Math.max(1, groupCall != null ? groupCall.participants_count : 0)));
    }

    public final void f() {
        int i;
        TLRPC.User user;
        int i2;
        String format;
        j02 j02Var = this.n;
        if (j02Var == null || this.d == null) {
            return;
        }
        b();
        long a = j02Var.a();
        int currentAccount = this.h.getCurrentAccount();
        ArrayList arrayList = (ArrayList) hf6.f(currentAccount).c.f(a);
        byte b = 2;
        if (!this.r0) {
            hf6 f = hf6.f(currentAccount);
            zj6 zj6Var = f.H;
            if (zj6Var.h(a) < 0) {
                zj6Var.k(a, Boolean.TRUE);
                TLRPC.TL_messages_getRecentLocations tL_messages_getRecentLocations = new TLRPC.TL_messages_getRecentLocations();
                tL_messages_getRecentLocations.peer = f.getMessagesController().k1(a);
                tL_messages_getRecentLocations.limit = 100;
                f.getConnectionsManager().sendRequest(tL_messages_getRecentLocations, new ew2(f, a, b));
            }
            this.r0 = true;
        }
        if (arrayList != null) {
            long e = aec.h(currentAccount).e();
            int currentTime = ConnectionsManager.getInstance(currentAccount).getCurrentTime();
            user = null;
            i2 = 0;
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                TLRPC.Message message = (TLRPC.Message) arrayList.get(i3);
                TLRPC.MessageMedia messageMedia = message.media;
                if (messageMedia != null && message.date + messageMedia.period > currentTime) {
                    long B1 = s67.B1(message.from_id);
                    if (user == null && B1 != e) {
                        user = ye7.t1(currentAccount).Y1(Long.valueOf(B1));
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
            String M0 = nd6.M0(2131748562, null);
            if (i2 == 0) {
                format = M0;
            } else {
                int i4 = i2 - 1;
                if (!hf6.f(currentAccount).i(a)) {
                    int i5 = i;
                    if (i4 != 0) {
                        String k = nec.k(user, true);
                        String G = nd6.G(i4, "AndOther", new Object[i5]);
                        Object[] objArr = new Object[3];
                        objArr[i5] = M0;
                        objArr[1] = k;
                        objArr[2] = G;
                        format = String.format("%1$s - %2$s %3$s", objArr);
                    } else {
                        String k2 = nec.k(user, true);
                        Object[] objArr2 = new Object[2];
                        objArr2[i5] = M0;
                        objArr2[1] = k2;
                        format = String.format("%1$s - %2$s", objArr2);
                    }
                } else if (i4 == 0) {
                    String M02 = nd6.M0(2131752117, null);
                    Object[] objArr3 = new Object[2];
                    objArr3[i] = M0;
                    objArr3[1] = M02;
                    format = String.format("%1$s - %2$s", objArr3);
                } else if (i4 != 1 || user == null) {
                    String M03 = nd6.M0(2131752117, null);
                    int i6 = i;
                    String G2 = nd6.G(i4, "AndOther", new Object[i6]);
                    Object[] objArr4 = new Object[3];
                    objArr4[i6] = M0;
                    objArr4[1] = M03;
                    objArr4[2] = G2;
                    format = String.format("%1$s - %2$s %3$s", objArr4);
                } else {
                    Object[] objArr5 = new Object[1];
                    objArr5[i] = nec.k(user, true);
                    String a0 = nd6.a0("SharingYouAndOtherName", null, 2131745064, objArr5);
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
                vq4 vq4Var = this.d;
                TextView textView = i7 == 0 ? vq4Var.getTextView() : vq4Var.getNextTextView();
                if (textView != null) {
                    textView.setEllipsize(TextUtils.TruncateAt.END);
                }
                i7++;
            }
            if (indexOf >= 0) {
                spannableStringBuilder.setSpan(new bbc(hm.o(), brb.v0(brb.t7, this.q0)), indexOf, M0.length() + indexOf, 18);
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
        s67 s67Var = MediaController.z().v0;
        View fragmentView = this.h.getFragmentView();
        boolean z3 = (z || fragmentView == null || (fragmentView.getParent() != null && ((View) fragmentView.getParent()).getVisibility() == 0)) ? z : true;
        boolean z4 = this.T;
        qo qoVar = this.u0;
        if (s67Var == null || s67Var.e1() == 0 || s67.K4(s67Var.k)) {
            this.R = null;
            boolean z5 = (!this.a0 || VoIPService.getSharedInstance() == null || VoIPService.getSharedInstance().isHangingUp() || VoIPService.getSharedInstance().getCallState() == 15 || mc5.d()) ? false : true;
            boolean z6 = z5;
            z6 = z5;
            if (!j() && !z5) {
                j02 j02Var = this.n;
                z6 = z5;
                if (j02Var != null) {
                    z6 = z5;
                    if (!mc5.d()) {
                        be2 groupCall = j02Var.getGroupCall();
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
            r7 r7Var = this.G;
            if (r7Var != null && r7Var.y()) {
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
            qoVar.d();
            AnimatorSet animatorSet2 = new AnimatorSet();
            this.f = animatorSet2;
            animatorSet2.playTogether(ObjectAnimator.ofFloat(this, "topPadding", 0.0f));
            this.f.setDuration(200L);
            zq4 zq4Var = this.p0;
            if (zq4Var != null) {
                ((bia) zq4Var).b(true);
            }
            this.f.addListener(new sq4(this, z2 ? 1 : 0));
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
            setTopPadding(hm.M(getStyleHeight()));
            zq4 zq4Var2 = this.p0;
            if (zq4Var2 != null) {
                ((bia) zq4Var2).b(true);
                ((bia) this.p0).b(false);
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
                qoVar.d();
                this.f = new AnimatorSet();
                zq4 zq4Var3 = this.p0;
                if (zq4Var3 != null) {
                    ((bia) zq4Var3).b(true);
                }
                this.f.playTogether(ObjectAnimator.ofFloat(this, "topPadding", hm.M(getStyleHeight())));
                this.f.setDuration(200L);
                this.f.addListener(new sq4(this, b));
                this.f.start();
            }
            this.T = true;
            setVisibility(0);
        }
        boolean G = MediaController.z().G();
        xh8 xh8Var = this.c;
        if (G) {
            xh8Var.a(false, !z3);
            this.b.setContentDescription(nd6.M0(2131754925, null));
        } else {
            xh8Var.a(true, !z3);
            this.b.setContentDescription(nd6.M0(2131754926, null));
        }
        if (this.R == s67Var && i2 == 0) {
            return;
        }
        this.R = s67Var;
        if (s67.Q4(s67Var.k) || this.R.g4()) {
            this.W = false;
            r7 r7Var2 = this.G;
            if (r7Var2 != null) {
                r7Var2.setAlpha(1.0f);
                this.G.setEnabled(true);
            }
            this.d.setPadding(0, 0, hm.L(44.0f) + this.N, 0);
            spannableStringBuilder = new SpannableStringBuilder(te4.p(s67Var.w1(true), " ", s67Var.y1(true)));
            int i3 = 0;
            while (i3 < 2) {
                vq4 vq4Var = this.d;
                TextView textView = i3 == 0 ? vq4Var.getTextView() : vq4Var.getNextTextView();
                if (textView != null) {
                    textView.setEllipsize(TextUtils.TruncateAt.MIDDLE);
                }
                i3++;
            }
            q(false);
        } else {
            this.W = true;
            if (this.G != null) {
                double L0 = s67Var.L0();
                r7 r7Var3 = this.G;
                if (L0 >= 600.0d) {
                    r7Var3.setAlpha(1.0f);
                    this.G.setEnabled(true);
                    this.d.setPadding(0, 0, hm.L(44.0f) + this.N, 0);
                    q(false);
                } else {
                    r7Var3.setAlpha(0.0f);
                    this.G.setEnabled(false);
                    this.d.setPadding(0, 0, this.N, 0);
                }
            } else {
                this.d.setPadding(0, 0, this.N, 0);
            }
            spannableStringBuilder = new SpannableStringBuilder(te4.p(s67Var.w1(true), " - ", s67Var.y1(true)));
            int i4 = 0;
            while (i4 < 2) {
                vq4 vq4Var2 = this.d;
                TextView textView2 = i4 == 0 ? vq4Var2.getTextView() : vq4Var2.getNextTextView();
                if (textView2 != null) {
                    textView2.setEllipsize(TextUtils.TruncateAt.END);
                }
                i4++;
            }
        }
        spannableStringBuilder.setSpan(new bbc(hm.o(), brb.v0(brb.t7, this.q0)), 0, s67Var.w1(true).length(), 18);
        this.d.b(spannableStringBuilder, !z3 && z4 && this.W);
    }

    public ec1 getCapsuleBlobDrawable() {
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
        int i = brb.j5;
        wqb wqbVar = this.q0;
        r7 r7Var = new r7(context, null, 0, brb.v0(i, wqbVar), false, this.q0);
        this.G = r7Var;
        if (r7Var.getIconView() != null) {
            asb.s(this.G.getIconView(), i, wqbVar, PorterDuff.Mode.SRC_IN);
        }
        this.G.setAdditionalYOffset(hm.L(30.0f));
        this.G.setLongClickEnabled(false);
        this.G.setVisibility(8);
        this.G.setTag(null);
        this.G.setShowSubmenuByMove(false);
        this.G.setContentDescription(nd6.M0(2131754800, null));
        this.G.setDelegate(new oq4(this));
        r7 r7Var2 = this.G;
        ura uraVar = new ura();
        this.H = uraVar;
        r7Var2.setIcon(uraVar);
        float[] fArr = {1.0f, 1.5f, 2.0f};
        v7 v7Var = new v7(getContext(), wqbVar);
        this.I = v7Var;
        v7Var.setRoundRadiusDp(6.0f);
        this.I.setDrawShadow(true);
        this.I.setOnValueChange(new q92(this, (byte) 29));
        p7 A = this.G.A(0, R.drawable.msg_speed_slow, nd6.M0(2131744891, null));
        p7[] p7VarArr = this.J;
        p7VarArr[0] = A;
        p7VarArr[1] = this.G.A(1, R.drawable.msg_speed_normal, nd6.M0(2131744892, null));
        p7VarArr[2] = this.G.A(2, R.drawable.msg_speed_medium, nd6.M0(2131744893, null));
        p7VarArr[3] = this.G.A(3, R.drawable.msg_speed_fast, nd6.M0(2131744895, null));
        byte b = 4;
        p7VarArr[4] = this.G.A(4, R.drawable.msg_speed_veryfast, nd6.M0(2131744889, null));
        p7VarArr[5] = this.G.A(5, R.drawable.msg_speed_superfast, nd6.M0(2131744890, null));
        if (hm.p >= 3.0f) {
            this.G.setPadding(0, 1, 0, 0);
        }
        this.G.setAdditionalXOffset(hm.L(8.0f));
        addView(this.G, dve.d(36, 36.0f, 53, 0.0f, 0.0f, 36.0f, 0.0f));
        this.G.setOnClickListener(new sf3(this, fArr, (byte) 13));
        this.G.setOnLongClickListener(new zt(this, b));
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

    public final void k(gf6 gf6Var) {
        if (gf6Var != null) {
            org.telegram.ui.ActionBar.e eVar = this.h;
            if (eVar.getParentActivity() instanceof LaunchActivity) {
                LaunchActivity launchActivity = (LaunchActivity) eVar.getParentActivity();
                launchActivity.N0(gf6Var.h.K1);
                te6 te6Var = new te6(2);
                te6Var.G0(gf6Var.h);
                te6Var.M0 = new h12((Object) gf6Var, s67.B0(gf6Var.h.k), (byte) 6);
                launchActivity.t0(te6Var);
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
            a0 = nd6.M0(2131753862, null);
            if (Math.abs(f - 2.0f) < 0.05f) {
                i = R.raw.speed_2to1;
            }
        } else if (z && i(f2, 1.5f) && i(f, 1.0f)) {
            a0 = nd6.a0("AudioSpeedCustom", null, 2131753864, ura.a(f2));
            i = R.raw.speed_1to15;
        } else if (z && i(f2, 2.0f) && i(f, 1.5f)) {
            a0 = nd6.M0(2131753863, null);
            i = R.raw.speed_15to2;
        } else {
            a0 = nd6.a0("AudioSpeedCustom", null, 2131753864, ura.a(f2));
        }
        d41.b0(this.h).Q(i, 36, a0).j();
    }

    public final void m() {
        nba nbaVar = this.L0;
        if (nbaVar != null) {
            nbaVar.a();
            this.L0 = null;
        }
        for (int i = 0; i < 4; i++) {
            lp7[] lp7VarArr = this.K0;
            lp7 lp7Var = lp7VarArr[i];
            if (lp7Var != null) {
                lp7Var.a();
                lp7VarArr[i] = null;
            }
        }
    }

    public final void n() {
        ff1 ff1Var = this.O;
        if (ff1Var == null || ff1Var.g < 1.0f) {
            this.O0 = true;
        } else {
            this.O0 = false;
            hm.d3(new rq4(this, (byte) 0), 150L);
        }
    }

    public final void o(boolean z) {
        be2 be2Var;
        int i;
        TLRPC.User user;
        ValueAnimator valueAnimator;
        b();
        if (!z && (valueAnimator = this.b0.a.f) != null) {
            valueAnimator.cancel();
            this.b0.a.f = null;
        }
        id0 id0Var = this.b0.a;
        if (id0Var.f != null) {
            id0Var.g = true;
            return;
        }
        int i2 = this.U;
        int i3 = this.n0;
        j02 j02Var = this.n;
        if (i2 == 4) {
            if (j02Var != null) {
                be2Var = j02Var.getGroupCall();
                i3 = this.h.getCurrentAccount();
            } else {
                be2Var = null;
            }
            i = i3;
            user = null;
        } else if (VoIPService.getSharedInstance() != null) {
            be2Var = VoIPService.getSharedInstance().groupCall;
            user = j02Var != null ? null : VoIPService.getSharedInstance().getUser();
            i = VoIPService.getSharedInstance().getAccount();
        } else {
            be2Var = null;
            i = i3;
            user = null;
        }
        if (be2Var != null) {
            ArrayList arrayList = be2Var.e;
            int size = arrayList.size();
            for (int i4 = 0; i4 < 3; i4++) {
                jd0 jd0Var = this.b0;
                if (i4 < size) {
                    jd0Var.b(i4, i, (TLObject) arrayList.get(i4));
                } else {
                    jd0Var.b(i4, i, null);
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
        if (this.U != 4 || be2Var == null) {
            return;
        }
        int min = be2Var.b.rtmp_stream ? 0 : Math.min(3, be2Var.e.size());
        int h = (min == 0 ? 10 : bq1.h(min, 1, 24, 52)) + 3;
        vq4 vq4Var = this.d;
        if (z) {
            int i7 = ((FrameLayout.LayoutParams) vq4Var.getLayoutParams()).leftMargin;
            if (hm.L(h) != i7) {
                float translationX = (this.d.getTranslationX() + i7) - hm.L(r2);
                this.d.setTranslationX(translationX);
                this.e.setTranslationX(translationX);
                ViewPropertyAnimator duration = this.d.animate().translationX(0.0f).setDuration(220L);
                r53 r53Var = r53.f;
                duration.setInterpolator(r53Var);
                this.e.animate().translationX(0.0f).setDuration(220L).setInterpolator(r53Var);
            }
        } else {
            vq4Var.animate().cancel();
            this.e.animate().cancel();
            this.d.setTranslationX(0.0f);
            this.e.setTranslationX(0.0f);
        }
        float f = h;
        this.d.setLayoutParams(dve.d(-1, 20.0f, 51, f, 5.0f, be2Var.k() ? 90 : 36, 0.0f));
        this.e.setLayoutParams(dve.d(-1, 20.0f, 51, f, 25.0f, be2Var.k() ? 90 : 36, 0.0f));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        m();
        if (this.o0) {
            nba nbaVar = new nba(op7.e(), this);
            nbaVar.b(op7.G4);
            nbaVar.b(op7.I4);
            this.L0 = nbaVar;
            d(true);
        } else {
            for (int i = 0; i < 4; i++) {
                nba nbaVar2 = new nba(op7.f(i), this);
                nbaVar2.b(op7.f2);
                nbaVar2.b(op7.g2);
                nbaVar2.b(op7.h2);
                nbaVar2.b(op7.v2);
                nbaVar2.b(op7.B2);
                nbaVar2.b(op7.v1);
                nbaVar2.b(op7.F2);
                nbaVar2.b(op7.e2);
                this.K0[i] = nbaVar2;
                GroupCallMessagesController.getInstance(i).subscribeToCallMessages(0L, this);
            }
            nba nbaVar3 = new nba(op7.e(), this);
            nbaVar3.b(op7.M4);
            nbaVar3.b(op7.u2);
            nbaVar3.b(op7.C2);
            nbaVar3.b(op7.R4);
            nbaVar3.b(op7.Q4);
            nbaVar3.b(op7.E2);
            this.L0 = nbaVar3;
            if (wb6.N != null) {
                e(true);
            } else if (VoIPService.getSharedInstance() == null || VoIPService.getSharedInstance().isHangingUp() || VoIPService.getSharedInstance().getCallState() == 15 || mc5.d()) {
                j02 j02Var = this.n;
                if (j02Var != null && this.h.getSendMessagesHelper().A(j02Var.a()) != null && !j()) {
                    c(true);
                } else if (j02Var == null || j02Var.getGroupCall() == null || !j02Var.getGroupCall().A() || mc5.d() || j()) {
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
            ArrayList arrayList = brb.E0().l;
            if (!arrayList.contains(this)) {
                arrayList.add(this);
            }
            ec1 ec1Var = this.a;
            if (!ec1Var.u) {
                ec1Var.u = true;
                ec1Var.t = SystemClock.elapsedRealtime();
                qi2.d().a(60, ec1Var.F);
            }
            if (VoIPService.getSharedInstance() != null) {
                VoIPService.getSharedInstance().registerStateListener(this);
            }
            boolean z = VoIPService.getSharedInstance() != null && VoIPService.getSharedInstance().isMicMute();
            if (this.P != z && this.y != null) {
                this.P = z;
                this.E.K(z ? 15 : 29);
                q49 q49Var = this.E;
                q49Var.I(q49Var.f - 1, false, true);
                this.y.invalidate();
            }
        } else if (i2 == 4 && !this.l0) {
            this.l0 = true;
            this.m0.run();
        }
        if (this.T && this.S == 0.0f) {
            setTopPadding(hm.M(getStyleHeight()));
        }
        this.M0 = 0.0f;
        this.N0 = 0.0f;
    }

    @Override // org.telegram.messenger.voip.VoIPService.StateListener
    public final void onAudioSettingsChanged() {
        boolean z = VoIPService.getSharedInstance() != null && VoIPService.getSharedInstance().isMicMute();
        boolean z2 = this.P;
        ec1 ec1Var = this.a;
        if (z2 != z) {
            this.P = z;
            this.E.K(z ? 15 : 29);
            q49 q49Var = this.E;
            q49Var.I(q49Var.f - 1, false, true);
            this.y.invalidate();
            brb.E0().c(this.T);
            ec1Var.h(this.T);
        }
        if (this.P) {
            this.N0 = 0.0f;
            brb.E0().a(0.0f);
            ec1Var.f(0.0f);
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
            hm.r(this.m0);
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
            q E0 = brb.E0();
            ArrayList arrayList = E0.l;
            arrayList.remove(this);
            if (arrayList.isEmpty()) {
                E0.d = E0.b;
                E0.b = null;
                E0.c = null;
            }
            ec1 ec1Var = this.a;
            if (ec1Var.u) {
                ec1Var.u = false;
                qi2.d().g(ec1Var.F);
            }
        }
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().unregisterStateListener(this);
        }
        this.P0 = false;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, hm.M(getStyleHeight()));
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
                this.U0.h(new yq4(this.s, groupCallMessage), true);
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
        be2 be2Var;
        b();
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            int i = this.U;
            if (i == 1 || i == 3) {
                int callState = sharedInstance.getCallState();
                if (!sharedInstance.isSwitchingStream() && (callState == 1 || callState == 2 || callState == 6 || callState == 5)) {
                    this.d.b(nd6.M0(2131743012, null), false);
                    return;
                }
                if (sharedInstance.isConference() && (be2Var = sharedInstance.groupCall) != null) {
                    if (be2Var.e.size() <= 1) {
                        this.d.b(nd6.M0(2131751756, null), false);
                        return;
                    }
                    StringBuilder sb = new StringBuilder();
                    for (int i2 = 0; i2 < Math.min(3, sharedInstance.groupCall.e.size()); i2++) {
                        if (i2 > 0) {
                            sb.append(", ");
                        }
                        sb.append(fh3.r(sharedInstance.getAccount(), fh3.n(((TLRPC.GroupCallParticipant) sharedInstance.groupCall.e.get(i2)).peer)));
                    }
                    if (sharedInstance.groupCall.e.size() > 3) {
                        sb.append(" ");
                        sb.append(nd6.G(sharedInstance.groupCall.e.size() - 3, "AndOther", new Object[0]));
                    }
                    this.d.b(sb.toString(), false);
                    return;
                }
                TLRPC.Chat chat = sharedInstance.getChat();
                j02 j02Var = this.n;
                if (chat == null) {
                    if (sharedInstance.getUser() != null) {
                        TLRPC.User user = sharedInstance.getUser();
                        if (j02Var == null || j02Var.i() == null || j02Var.i().id != user.id) {
                            this.d.setText(rw2.m(0, user.first_name, user.last_name));
                            return;
                        } else {
                            this.d.setText(nd6.M0(2131745741, null));
                            return;
                        }
                    }
                    return;
                }
                if (!TextUtils.isEmpty(sharedInstance.groupCall.b.title)) {
                    this.d.b(sharedInstance.groupCall.b.title, false);
                    return;
                }
                if (j02Var == null || j02Var.e() == null || j02Var.e().id != sharedInstance.getChat().id) {
                    this.d.b(sharedInstance.getChat().title, false);
                    return;
                }
                TLRPC.Chat e = j02Var.e();
                if (VoIPService.hasRtmpStream()) {
                    this.d.b(nd6.M0(2131743068, null), false);
                    return;
                }
                boolean W = de2.W(e);
                vq4 vq4Var = this.d;
                if (W) {
                    vq4Var.b(nd6.M0(2131743068, null), false);
                } else {
                    vq4Var.b(nd6.M0(2131742927, null), false);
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
            p7[] p7VarArr = this.J;
            if (i >= p7VarArr.length) {
                this.I.e(z, A);
                return;
            }
            wqb wqbVar = this.q0;
            if (z2 || Math.abs(A - W0[i]) >= 0.05f) {
                p7 p7Var = p7VarArr[i];
                int i2 = brb.E8;
                p7Var.a(brb.v0(i2, wqbVar), brb.v0(i2, wqbVar));
            } else {
                p7 p7Var2 = p7VarArr[i];
                int i3 = brb.Hi;
                p7Var2.a(brb.v0(i3, wqbVar), brb.v0(i3, wqbVar));
            }
            i++;
        }
    }

    public final void r(int i) {
        vq4 vq4Var;
        vq4 vq4Var2;
        vq4 vq4Var3;
        vq4 vq4Var4;
        if (this.U == i) {
            return;
        }
        b();
        int i2 = this.U;
        ec1 ec1Var = this.a;
        int i3 = 0;
        if (i2 == 3 || i2 == 1) {
            q E0 = brb.E0();
            ArrayList arrayList = E0.l;
            arrayList.remove(this);
            if (arrayList.isEmpty()) {
                E0.d = E0.b;
                E0.b = null;
                E0.c = null;
            }
            if (ec1Var.u) {
                ec1Var.u = false;
                qi2.d().g(ec1Var.F);
            }
            if (VoIPService.getSharedInstance() != null) {
                VoIPService.getSharedInstance().unregisterStateListener(this);
            }
            pd9 pd9Var = this.U0;
            if (pd9Var != null) {
                pd9Var.h(null, true);
            }
        }
        this.U = i;
        this.r.setWillNotDraw(i != 4);
        if (i != 4) {
            this.h0 = false;
        }
        jd0 jd0Var = this.b0;
        if (jd0Var != null) {
            jd0Var.setStyle(this.U);
            this.b0.setLayoutParams(dve.e(op7.s1, getStyleHeight(), 51));
        }
        this.r.setLayoutParams(dve.d(-1, getStyleHeight(), 51, 0.0f, 0.0f, 0.0f, 0.0f));
        float f = this.S;
        if (f > 0.0f && f != hm.M(getStyleHeight())) {
            setTopPadding(hm.M(getStyleHeight()));
        }
        wqb wqbVar = this.q0;
        if (i != 6) {
            if (i == 5) {
                this.w.setBackground(brb.L0(false));
                this.r.setBackgroundColor(0);
                this.r.setTag(Integer.valueOf(brb.v7));
                int i4 = 0;
                while (true) {
                    vq4Var4 = this.d;
                    if (i4 >= 2) {
                        break;
                    }
                    TextView textView = i4 == 0 ? vq4Var4.getTextView() : vq4Var4.getNextTextView();
                    if (textView != null) {
                        textView.setGravity(19);
                        asb.X(textView, brb.u7, wqbVar);
                        textView.setTypeface(Typeface.DEFAULT);
                        textView.setTextSize(1, 15.0f);
                    }
                    i4++;
                }
                vq4Var4.setTag(Integer.valueOf(brb.u7));
                this.e.setVisibility(8);
                this.M.setVisibility(8);
                this.F.setVisibility(8);
                this.b.setVisibility(8);
                this.y.setVisibility(8);
                this.b0.setVisibility(8);
                this.x.setVisibility(0);
                this.x.d();
                this.F.setContentDescription(nd6.M0(2131754896, null));
                r7 r7Var = this.G;
                if (r7Var != null) {
                    r7Var.setVisibility(8);
                    this.G.setTag(null);
                }
                this.d.setLayoutParams(dve.d(-1, 36.0f, 51, 35.0f, 0.0f, 36.0f, 0.0f));
                return;
            }
            if (i == 0 || i == 2) {
                this.w.setBackground(brb.L0(false));
                this.r.setBackgroundColor(0);
                this.r.setTag(Integer.valueOf(brb.v7));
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
                    vq4Var = this.d;
                    if (i5 >= 2) {
                        break;
                    }
                    TextView textView2 = i5 == 0 ? vq4Var.getTextView() : vq4Var.getNextTextView();
                    if (textView2 != null) {
                        textView2.setGravity(19);
                        asb.X(textView2, brb.u7, wqbVar);
                        textView2.setTypeface(Typeface.DEFAULT);
                        textView2.setTextSize(1, 15.0f);
                    }
                    i5++;
                }
                vq4Var.setTag(Integer.valueOf(brb.u7));
                ImageView imageView = this.b;
                if (i == 6) {
                    imageView.setLayoutParams(dve.d(36, 36.0f, 51, 8.0f, 0.0f, 0.0f, 0.0f));
                    this.d.setLayoutParams(dve.d(-1, 36.0f, 51, 51.0f, 0.0f, 36.0f, 0.0f));
                    this.F.setVisibility(8);
                    return;
                } else {
                    if (i != 0) {
                        imageView.setLayoutParams(dve.d(36, 36.0f, 51, 8.0f, 0.0f, 0.0f, 0.0f));
                        this.d.setLayoutParams(dve.d(-1, 36.0f, 51, 51.0f, 0.0f, 36.0f, 0.0f));
                        this.F.setContentDescription(nd6.M0(2131754750, null));
                        return;
                    }
                    imageView.setLayoutParams(dve.d(36, 36.0f, 51, 3.0f, 0.0f, 0.0f, 0.0f));
                    this.d.setLayoutParams(dve.d(-1, 36.0f, 51, 37.0f, 0.0f, 36.0f, 0.0f));
                    h();
                    r7 r7Var2 = this.G;
                    if (r7Var2 != null) {
                        r7Var2.setVisibility(0);
                        this.G.setTag(1);
                    }
                    this.F.setContentDescription(nd6.M0(2131754896, null));
                    return;
                }
            }
            if (i == 4) {
                this.w.setBackground(brb.L0(false));
                this.r.setBackgroundColor(0);
                this.r.setTag(Integer.valueOf(brb.v7));
                this.y.setVisibility(8);
                this.e.setVisibility(0);
                int i6 = 0;
                while (true) {
                    vq4Var3 = this.d;
                    if (i6 >= 2) {
                        break;
                    }
                    TextView textView3 = i6 == 0 ? vq4Var3.getTextView() : vq4Var3.getNextTextView();
                    if (textView3 != null) {
                        textView3.setGravity(51);
                        asb.X(textView3, brb.t7, wqbVar);
                        textView3.setTypeface(hm.o());
                        textView3.setTextSize(1, 15.0f);
                    }
                    i6++;
                }
                vq4Var3.setTag(Integer.valueOf(brb.t7));
                this.d.setPadding(0, 0, this.N, 0);
                this.x.setVisibility(8);
                this.x.i();
                j02 j02Var = this.n;
                this.b0.setVisibility(!((j02Var == null || j02Var.getGroupCall() == null || j02Var.getGroupCall().b == null || !j02Var.getGroupCall().b.rtmp_stream) ? false : true) ? 0 : 8);
                if (this.b0.getVisibility() != 8) {
                    o(false);
                } else {
                    this.d.setTranslationX(-hm.L(36.0f));
                    this.e.setTranslationX(-hm.L(36.0f));
                }
                this.F.setVisibility(8);
                this.b.setVisibility(8);
                r7 r7Var3 = this.G;
                if (r7Var3 != null) {
                    r7Var3.setVisibility(8);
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
                this.E.K(z ? 15 : 29);
                q49 q49Var = this.E;
                q49Var.I(q49Var.f - 1, false, true);
                this.y.invalidate();
                this.r.setBackground(null);
                this.r.setBackgroundColor(0);
                this.x.setVisibility(8);
                this.x.i();
                ArrayList arrayList2 = brb.E0().l;
                if (!arrayList2.contains(this)) {
                    arrayList2.add(this);
                }
                if (!ec1Var.u) {
                    ec1Var.u = true;
                    ec1Var.t = SystemClock.elapsedRealtime();
                    qi2.d().a(60, ec1Var.F);
                }
                invalidate();
                int i7 = 0;
                while (true) {
                    vq4Var2 = this.d;
                    if (i7 >= 2) {
                        break;
                    }
                    TextView textView4 = i7 == 0 ? vq4Var2.getTextView() : vq4Var2.getNextTextView();
                    if (textView4 != null) {
                        textView4.setGravity(19);
                        asb.X(textView4, brb.A7, wqbVar);
                        textView4.setTypeface(hm.o());
                        textView4.setTextSize(1, 14.0f);
                    }
                    i7++;
                }
                vq4Var2.setTag(Integer.valueOf(brb.A7));
                this.F.setVisibility(8);
                this.b.setVisibility(8);
                this.e.setVisibility(8);
                this.M.setVisibility(8);
                this.d.setLayoutParams(dve.d(-2, -2.0f, 17, 0.0f, 0.0f, 0.0f, 0.0f));
                this.d.setPadding(hm.L(88.0f), 0, hm.L(88.0f) + this.N, 0);
                r7 r7Var4 = this.G;
                if (r7Var4 != null) {
                    r7Var4.setVisibility(8);
                    this.G.setTag(null);
                    return;
                }
                return;
            }
            return;
        }
        this.w.setBackground(brb.L0(false));
        this.r.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{brb.v0(brb.el, wqbVar), brb.v0(brb.fl, wqbVar)}));
        this.r.setTag(null);
        this.e.setVisibility(8);
        this.M.setVisibility(8);
        this.F.setVisibility(8);
        this.b.setVisibility(8);
        this.y.setVisibility(8);
        this.x.setVisibility(8);
        this.x.i();
        this.b0.setVisibility(8);
        this.d.setTag(Integer.valueOf(brb.A7));
        while (true) {
            vq4 vq4Var5 = this.d;
            if (i3 >= 2) {
                vq4Var5.setLayoutParams(dve.d(-2, -2.0f, 17, 0.0f, -1.0f, 0.0f, 0.0f));
                return;
            }
            TextView textView5 = i3 == 0 ? vq4Var5.getTextView() : vq4Var5.getNextTextView();
            if (textView5 != null) {
                textView5.setGravity(19);
                asb.X(textView5, brb.A7, wqbVar);
                textView5.setTypeface(hm.o());
                textView5.setTextSize(1, 15.0f);
            }
            i3++;
        }
    }

    public void setDelegate(zq4 zq4Var) {
        this.p0 = zq4Var;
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
        t49 t49Var = this.x;
        if (t49Var != null) {
            t49Var.setTranslationX(f);
        }
        vq4 vq4Var = this.d;
        if (vq4Var != null) {
            vq4Var.setTranslationX(f);
        }
        vq4 vq4Var2 = this.e;
        if (vq4Var2 != null) {
            vq4Var2.setTranslationX(f);
        }
        jd0 jd0Var = this.b0;
        if (jd0Var != null) {
            jd0Var.setTranslationX(f);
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

    @Override // tqb
    public final void updateColors() {
        bbc[] bbcVarArr;
        ec1 ec1Var = this.a;
        int i = ec1Var.A;
        if (i >= 0) {
            ec1Var.E = 1.0f;
            ec1Var.a(ec1.e(i));
        }
        int i2 = !i(MediaController.z().A(this.W), 1.0f) ? brb.Hi : brb.x7;
        wqb wqbVar = this.q0;
        int v0 = brb.v0(i2, wqbVar);
        ura uraVar = this.H;
        if (uraVar != null) {
            uraVar.a.u(v0);
            Paint paint = uraVar.b;
            if (paint != null) {
                paint.setColor(v0);
            }
        }
        r7 r7Var = this.G;
        if (r7Var != null) {
            Drawable background = r7Var.getBackground();
            if (background == null || background != this.E0) {
                r7 r7Var2 = this.G;
                hg0 f0 = brb.f0(436207615 & v0, 1, hm.L(14.0f));
                this.E0 = f0;
                r7Var2.setBackground(f0);
                this.J0 = v0;
            } else if (v0 != this.J0) {
                this.J0 = v0;
                brb.F1(background, v0 & 436207615, true);
            }
        }
        if (this.b != null) {
            int v02 = brb.v0(brb.w7, wqbVar);
            if (this.F0 == null || v02 != this.H0) {
                ImageView imageView = this.b;
                this.H0 = v02;
                PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(v02, PorterDuff.Mode.MULTIPLY);
                this.F0 = porterDuffColorFilter;
                imageView.setColorFilter(porterDuffColorFilter);
            }
        }
        if (this.F != null) {
            int v03 = brb.v0(brb.x7, wqbVar);
            if (this.G0 == null || v03 != this.I0) {
                ImageView imageView2 = this.F;
                this.I0 = v03;
                PorterDuffColorFilter porterDuffColorFilter2 = new PorterDuffColorFilter(v03, PorterDuff.Mode.MULTIPLY);
                this.G0 = porterDuffColorFilter2;
                imageView2.setColorFilter(porterDuffColorFilter2);
            }
        }
        if (this.e != null) {
            int i3 = 0;
            while (i3 < 2) {
                vq4 vq4Var = this.e;
                TextView textView = i3 == 0 ? vq4Var.getTextView() : vq4Var.getNextTextView();
                if (textView != null) {
                    textView.setTextColor(brb.v0(brb.x7, wqbVar));
                }
                i3++;
            }
        }
        vq4 vq4Var2 = this.d;
        if (vq4Var2 != null) {
            Object tag = vq4Var2.getTag();
            if (tag instanceof Integer) {
                int intValue = ((Integer) tag).intValue();
                int i4 = 0;
                while (i4 < 2) {
                    vq4 vq4Var3 = this.d;
                    TextView textView2 = i4 == 0 ? vq4Var3.getTextView() : vq4Var3.getNextTextView();
                    if (textView2 != null) {
                        textView2.setTextColor(brb.v0(intValue, wqbVar));
                        CharSequence text = textView2.getText();
                        if ((text instanceof Spanned) && (bbcVarArr = (bbc[]) ((Spanned) text).getSpans(0, text.length(), bbc.class)) != null) {
                            for (bbc bbcVar : bbcVarArr) {
                                bbcVar.b = brb.v0(brb.t7, wqbVar);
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

    @Override // tqb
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

    public FragmentContextView(Context context, bl3 bl3Var, boolean z) {
        this(context, bl3Var, null, z, null);
    }
}

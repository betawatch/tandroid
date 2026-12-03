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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public class FragmentContextView extends FrameLayout implements as7, VoIPService.StateListener, GroupCallMessagesController.CallMessageListener, ptb {
    public static final float[] W0 = {0.5f, 1.0f, 1.2f, 1.5f, 1.7f, 2.0f};
    public boolean A0;
    public gk5 B0;
    public ViewGroup C0;
    public long D0;
    public l79 E;
    public fg0 E0;
    public ImageView F;
    public PorterDuffColorFilter F0;
    public r7 G;
    public PorterDuffColorFilter G0;
    public rua H;
    public int H0;
    public v7 I;
    public int I0;
    public final p7[] J;
    public int J0;
    public FrameLayout K;
    public final bs7[] K0;
    public ImageView L;
    public hea L0;
    public dy0 M;
    public float M0;
    public int N;
    public float N0;
    public hf1 O;
    public boolean O0;
    public boolean P;
    public boolean P0;
    public int Q;
    public final Paint Q0;
    public u87 R;
    public boolean R0;
    public float S;
    public int S0;
    public boolean T;
    public float T0;
    public int U;
    public final hg9 U0;
    public String V;
    public int V0;
    public boolean W;
    public final dc1 a;
    public boolean a0;
    public ImageView b;
    public hd0 b0;
    public sk8 c;
    public Paint c0;
    public ms4 d;
    public LinearGradient d0;
    public ms4 e;
    public Matrix e0;
    public AnimatorSet f;
    public int f0;
    public TextPaint g0;
    public final org.telegram.ui.ActionBar.e h;
    public boolean h0;
    public boolean i0;
    public final un j0;
    public u51 k0;
    public boolean l0;
    public final ks4 m0;
    public final m02 n;
    public final int n0;
    public final boolean o0;
    public qs4 p0;
    public final stb q0;
    public ls4 r;
    public boolean r0;
    public b6 s;
    public int s0;
    public final gw3 t0;
    public final co u0;
    public final co v0;
    public View w;
    public boolean w0;
    public o79 x;
    public boolean x0;
    public os4 y;
    public boolean y0;
    public boolean z0;

    /* JADX WARN: Multi-variable type inference failed */
    public FragmentContextView(Context context, org.telegram.ui.ActionBar.e eVar, FrameLayout frameLayout, boolean z, stb stbVar) {
        super(context);
        this.a = new dc1();
        this.J = new p7[6];
        this.Q = -1;
        this.U = -1;
        this.a0 = true;
        this.j0 = new un(false, true, true);
        this.m0 = new ks4(this);
        this.n0 = ygc.t0;
        this.s0 = -1;
        this.t0 = new gw3(this, (byte) 9);
        this.u0 = new co((int[]) null);
        this.v0 = new co(new int[]{es7.C});
        this.K0 = new bs7[4];
        this.Q0 = new Paint(1);
        this.S0 = 0;
        this.U0 = new hg9(new fs4(this), k63.h, 450L);
        this.V0 = 0;
        this.q0 = stbVar;
        this.h = eVar;
        if (eVar instanceof m02) {
            this.n = (m02) eVar;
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
        stb stbVar = this.q0;
        return i == 4 ? wtb.v0(wtb.t7, stbVar) : (i == 1 || i == 3) ? wtb.v0(wtb.A7, stbVar) : wtb.v0(wtb.u7, stbVar);
    }

    public static boolean i(float f, float f2) {
        return Math.abs(f - f2) < 0.05f;
    }

    public static boolean j() {
        u87 u87Var = MediaController.z().v0;
        return u87Var != null && u87.R4(u87Var.k);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0127  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(boolean z) {
        boolean z2;
        boolean z3;
        me2 groupCall;
        me2 me2Var;
        int i;
        int i2;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (this.T && this.U == 5 && (sharedInstance == null || sharedInstance.isHangingUp())) {
            return;
        }
        org.telegram.ui.ActionBar.e eVar = this.h;
        View fragmentView = eVar.getFragmentView();
        boolean z4 = (z || fragmentView == null || (fragmentView.getParent() != null && ((View) fragmentView.getParent()).getVisibility() == 0)) ? z : true;
        boolean d = ne5.d();
        m02 m02Var = this.n;
        if (d) {
            z2 = false;
        } else {
            z2 = (fd5.p5 || !this.a0 || sharedInstance == null || sharedInstance.isHangingUp()) ? false : true;
            if (sharedInstance != null && (me2Var = sharedInstance.groupCall) != null && (me2Var.b instanceof TLRPC.TL_groupCallDiscarded)) {
                z2 = false;
            }
            if (j() || fd5.p5 || !this.a0 || z2 || m02Var == null || (groupCall = m02Var.getGroupCall()) == null || !groupCall.A()) {
                z3 = false;
                co coVar = this.u0;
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
                            coVar.d();
                            AnimatorSet animatorSet2 = new AnimatorSet();
                            this.f = animatorSet2;
                            animatorSet2.playTogether(ObjectAnimator.ofFloat(this, "topPadding", 0.0f));
                            this.f.setDuration(220L);
                            this.f.setInterpolator(k63.f);
                            this.f.addListener(new js4(this, b));
                            this.f.start();
                        }
                    } else if (z5 && ((i = this.U) == -1 || i == 4 || i == 3 || i == 1)) {
                        this.T = false;
                        setVisibility(8);
                    }
                    if (!z4 || m02Var == null || !m02Var.L() || ne5.d()) {
                        return;
                    }
                    zt2.v(null, 2131748898, c41.b0(eVar), R.raw.linkbroken, 36);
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
                    coVar.d();
                    AnimatorSet animatorSet4 = new AnimatorSet();
                    this.f = animatorSet4;
                    animatorSet4.playTogether(ObjectAnimator.ofFloat(this, "topPadding", 0.0f));
                    this.f.setDuration(220L);
                    this.f.setInterpolator(k63.f);
                    this.f.addListener(new js4(this, (byte) 9));
                    this.f.start();
                    return;
                }
                if (z3) {
                    boolean z6 = i4 == 4 && this.T;
                    r(4);
                    me2 groupCall2 = m02Var.getGroupCall();
                    TLRPC.Chat f = m02Var.f();
                    if (groupCall2.k()) {
                        if (this.c0 == null) {
                            TextPaint textPaint = new TextPaint(1);
                            this.g0 = textPaint;
                            textPaint.setColor(-1);
                            this.g0.setTextSize(pl.M(14.0f));
                            this.g0.setTypeface(pl.o());
                            Paint paint = new Paint(1);
                            this.c0 = paint;
                            paint.setColor(-1);
                            this.e0 = new Matrix();
                        }
                        this.h0 = true;
                        qf6.M0(2131743075, null);
                        TLRPC.GroupCall groupCall3 = groupCall2.b;
                        this.i0 = groupCall3 != null && groupCall3.schedule_start_subscribed;
                        this.M.setVisibility(8);
                        if (TextUtils.isEmpty(groupCall2.b.title)) {
                            boolean W = oe2.W(f);
                            ms4 ms4Var = this.d;
                            if (W) {
                                ms4Var.b(qf6.M0(2131743096, null), false);
                            } else {
                                ms4Var.b(qf6.M0(2131742975, null), false);
                            }
                        } else {
                            this.d.b(groupCall2.b.title, false);
                        }
                        this.e.b(qf6.W(4, groupCall2.b.schedule_date, true), false);
                        if (!this.l0) {
                            this.l0 = true;
                            this.m0.run();
                        }
                    } else {
                        this.h0 = false;
                        this.M.setVisibility(0);
                        this.M.setText(qf6.M0(2131743077, null));
                        if (!TextUtils.isEmpty(groupCall2.b.title)) {
                            this.d.b(groupCall2.b.title, false);
                        } else if (groupCall2.b.rtmp_stream) {
                            this.d.b(qf6.M0(2131743082, null), false);
                        } else {
                            boolean W2 = oe2.W(f);
                            ms4 ms4Var2 = this.d;
                            if (W2) {
                                ms4Var2.b(qf6.M0(2131743082, null), false);
                            } else {
                                ms4Var2.b(qf6.M0(2131742941, null), false);
                            }
                        }
                        TLRPC.GroupCall groupCall4 = groupCall2.b;
                        int i5 = groupCall4.participants_count;
                        ms4 ms4Var3 = this.e;
                        boolean z7 = groupCall4.rtmp_stream;
                        if (i5 == 0) {
                            ms4Var3.b(qf6.M0(z7 ? 2131743170 : 2131748357, null), false);
                        } else {
                            ms4Var3.b(qf6.G(i5, z7 ? "ViewersWatching" : "Participants", new Object[0]), false);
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
                    setTopPadding(pl.N(getStyleHeight()));
                    n();
                } else {
                    AnimatorSet animatorSet5 = this.f;
                    if (animatorSet5 != null) {
                        animatorSet5.cancel();
                        this.f = null;
                    }
                    this.f = new AnimatorSet();
                    this.v0.d();
                    this.f.playTogether(ObjectAnimator.ofFloat(this, "topPadding", pl.N(getStyleHeight())));
                    this.f.setDuration(220L);
                    this.f.setInterpolator(k63.f);
                    this.f.addListener(new js4(this, (byte) 10));
                    this.f.start();
                }
                this.T = true;
                setVisibility(0);
                return;
            }
            z2 = true;
        }
        z3 = z2;
        co coVar2 = this.u0;
        byte b2 = 8;
        if (z2) {
        }
    }

    public final void b() {
        if (this.r != null) {
            return;
        }
        Context context = getContext();
        ls4 ls4Var = new ls4(this, context);
        this.r = ls4Var;
        this.k0 = new u51(ls4Var);
        int i = pl.q.x;
        un unVar = this.j0;
        unVar.N = i;
        unVar.B = 0.4f;
        unVar.setCallback(ls4Var);
        unVar.u(-1);
        unVar.w(pl.M(14.0f));
        unVar.x(pl.o());
        addView(this.r, sye.d(-1, 36.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        View view = new View(context);
        this.w = view;
        this.r.addView(view, sye.c(-1.0f, -1));
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        ImageView imageView2 = this.b;
        int i2 = wtb.w7;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        stb stbVar = this.q0;
        uub.s(imageView2, i2, stbVar, mode);
        ImageView imageView3 = this.b;
        sk8 sk8Var = new sk8(16);
        this.c = sk8Var;
        imageView3.setImageDrawable(sk8Var);
        final byte b = 1;
        this.b.setBackground(wtb.f0(wtb.v0(i2, stbVar) & 436207615, 1, pl.M(14.0f)));
        addView(this.b, sye.e(36, 36, 51));
        final byte b2 = 2;
        this.b.setOnClickListener(new View.OnClickListener(this) { // from class: gs4
            public final /* synthetic */ FragmentContextView b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                me2 groupCall;
                int i3;
                long j;
                TL_stories.StoryItem t;
                byte b3 = b2;
                boolean z = false;
                FragmentContextView fragmentContextView = this.b;
                switch (b3) {
                    case 0:
                        float[] fArr = FragmentContextView.W0;
                        m02 m02Var = fragmentContextView.n;
                        stb stbVar2 = fragmentContextView.q0;
                        e eVar = fragmentContextView.h;
                        if (fragmentContextView.U == 2) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, stbVar2, eVar.getParentActivity());
                            String M0 = qf6.M0(2131744475, null);
                            qd qdVar = alertDialog$Builder.a;
                            qdVar.S = M0;
                            if (eVar instanceof sl3) {
                                qdVar.U = qf6.M0(2131744477, null);
                            } else {
                                TLRPC.Chat f = m02Var.f();
                                TLRPC.User i4 = m02Var.i();
                                if (f != null) {
                                    qdVar.U = pl.U2(qf6.a0("StopLiveLocationAlertToGroupText", null, 2131744476, f.title));
                                } else if (i4 != null) {
                                    qdVar.U = pl.U2(qf6.a0("StopLiveLocationAlertToUserText", null, 2131744474, mhc.k(i4, true)));
                                } else {
                                    qdVar.U = qf6.M0(2131754105, null);
                                }
                            }
                            alertDialog$Builder.j(qf6.M0(2131744481, null), new fs4(fragmentContextView));
                            alertDialog$Builder.g(qf6.M0(2131752562, null), null);
                            alertDialog$Builder.o();
                            TextView textView = (TextView) qdVar.c(-1);
                            if (textView != null) {
                                uub.X(textView, wtb.q7, stbVar2);
                                break;
                            }
                        } else {
                            MediaController.z().m(true, true, false, false);
                            break;
                        }
                        break;
                    case 1:
                        float[] fArr2 = FragmentContextView.W0;
                        m02 m02Var2 = fragmentContextView.n;
                        stb stbVar3 = fragmentContextView.q0;
                        e eVar2 = fragmentContextView.h;
                        int i5 = fragmentContextView.U;
                        if (i5 == 6) {
                            yd6 yd6Var = yd6.N;
                            if (yd6Var != null) {
                                long j2 = yd6Var.b;
                                int i6 = yd6Var.e;
                                if (i6 != ygc.t0) {
                                    LaunchActivity launchActivity = LaunchActivity.H1;
                                    if (launchActivity != null) {
                                        launchActivity.N0(i6);
                                    }
                                }
                                e S = LaunchActivity.S();
                                if (S != null && (t = ah7.s1(i6).O1().t(yd6Var.c, j2)) != null) {
                                    t.dialogId = j2;
                                    S.getOrCreateStoryViewer(i6).E(i6, fragmentContextView.getContext(), t, null);
                                    break;
                                }
                            }
                        } else if (i5 == 0) {
                            u87 u87Var = MediaController.z().v0;
                            if (eVar2 != null && u87Var != null) {
                                if (u87Var.J3()) {
                                    Activity X = pl.X(fragmentContextView.getContext());
                                    if (X instanceof LaunchActivity) {
                                        new g30(X, stbVar3).show();
                                        break;
                                    } else if (pl.E1(LaunchActivity.H1)) {
                                        new g30(LaunchActivity.H1, stbVar3).show();
                                        break;
                                    }
                                } else if (u87.B0(u87Var.k) == (m02Var2 != null ? m02Var2.a() : 0L)) {
                                    fragmentContextView.n.k(u87Var.f1(), 0, false, 0, true, 0);
                                    break;
                                } else {
                                    long B0 = u87.B0(u87Var.k);
                                    Bundle bundle = new Bundle();
                                    if (vh3.B(B0)) {
                                        bundle.putInt("enc_id", (int) (B0 & 4294967295L));
                                    } else if (vh3.D(B0)) {
                                        bundle.putLong("user_id", B0);
                                    } else {
                                        bundle.putLong("chat_id", -B0);
                                    }
                                    bundle.putInt("message_id", u87Var.f1());
                                    eVar2.presentFragment(new cw1(bundle), eVar2 instanceof cw1);
                                    break;
                                }
                            }
                        } else if (i5 == 1) {
                            fragmentContextView.getContext().startActivity(new Intent(fragmentContextView.getContext(), (Class<?>) LaunchActivity.class).setAction("voip"));
                            break;
                        } else if (i5 == 2) {
                            int i7 = ygc.t0;
                            if (m02Var2 != null) {
                                j = m02Var2.a();
                                i3 = eVar2.getCurrentAccount();
                            } else {
                                if (kh6.g() == 1) {
                                    for (int i8 = 0; i8 < 4; i8++) {
                                        if (!kh6.f(i8).J.isEmpty()) {
                                            jh6 jh6Var = (jh6) kh6.f(i8).J.get(0);
                                            j = jh6Var.a;
                                            i3 = jh6Var.h.K1;
                                        }
                                    }
                                }
                                i3 = i7;
                                j = 0;
                            }
                            if (j != 0) {
                                fragmentContextView.k(kh6.f(i3).h(j));
                                break;
                            } else {
                                eVar2.showDialog(new tpa(fragmentContextView.getContext(), new fs4(fragmentContextView), stbVar3));
                                break;
                            }
                        } else if (i5 != 3) {
                            if (i5 != 4) {
                                if (i5 == 5) {
                                    cw1 cw1Var = (cw1) eVar2;
                                    if (eVar2.getSendMessagesHelper().A(cw1Var.a()) != null) {
                                        zs5 zs5Var = new zs5(fragmentContextView.getContext(), null, cw1Var, stbVar3);
                                        zs5Var.G0 = new o1(fragmentContextView, (byte) 22);
                                        eVar2.showDialog(zs5Var);
                                        fragmentContextView.c(false);
                                        break;
                                    }
                                }
                            } else if (eVar2.getParentActivity() != null && (groupCall = m02Var2.getGroupCall()) != null) {
                                TLRPC.Chat M02 = eVar2.getMessagesController().M0(Long.valueOf(groupCall.c));
                                TLRPC.GroupCall groupCall2 = groupCall.b;
                                if (groupCall2 != null && !groupCall2.rtmp_stream) {
                                    z = true;
                                }
                                brc.l(M02, null, false, Boolean.valueOf(z), eVar2.getParentActivity(), eVar2, eVar2.getAccountInstance());
                                break;
                            }
                        } else if (VoIPService.getSharedInstance() != null && (fragmentContextView.getContext() instanceof LaunchActivity)) {
                            fd5.N0((LaunchActivity) fragmentContextView.getContext(), k5.a(VoIPService.getSharedInstance().getAccount()), null, null, false, null);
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
                                me2 me2Var = sharedInstance.groupCall;
                                TLRPC.Chat chat = sharedInstance.getChat();
                                TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) me2Var.d.f(sharedInstance.getSelfId());
                                if (groupCallParticipant != null && !groupCallParticipant.can_self_unmute && groupCallParticipant.muted && !oe2.w(14, chat)) {
                                }
                            }
                            boolean z2 = !sharedInstance.isMicMute();
                            fragmentContextView.P = z2;
                            sharedInstance.setMicMute(z2, false, true);
                            if (fragmentContextView.E.L(fragmentContextView.P ? 15 : 29)) {
                                boolean z3 = fragmentContextView.P;
                                l79 l79Var = fragmentContextView.E;
                                if (z3) {
                                    l79Var.I(0);
                                } else {
                                    l79Var.I(14);
                                }
                            }
                            fragmentContextView.y.d();
                            wtb.E0().c(true);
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
        o79 o79Var = new o79(context);
        this.x = o79Var;
        o79Var.setScaleType(scaleType);
        this.x.setAutoRepeat(true);
        this.x.f(R.raw.import_progress, 30, 30, null);
        uub.B(this.x, wtb.K(pl.M(22.0f), wtb.v0(i2, stbVar)), uub.M(i2), stbVar);
        addView(this.x, sye.d(22, 22.0f, 51, 7.0f, 7.0f, 0.0f, 0.0f));
        final byte b3 = 0;
        ms4 ms4Var = new ms4(this, context, context, b3);
        this.d = ms4Var;
        addView(ms4Var, sye.d(-1, 36.0f, 51, 35.0f, 0.0f, 36.0f, 0.0f));
        ms4 ms4Var2 = new ms4(this, context, context, b);
        this.e = ms4Var2;
        addView(ms4Var2, sye.d(-1, 36.0f, 51, 35.0f, 10.0f, 36.0f, 0.0f));
        hf1 hf1Var = new hf1();
        this.O = hf1Var;
        hf1Var.g = 1.0f;
        hf1Var.j = false;
        final byte b4 = 3;
        dy0 dy0Var = new dy0((byte) 3, context, this);
        this.M = dy0Var;
        dy0Var.setText(qf6.M0(2131743077, null));
        uub.X(this.M, wtb.Ji, stbVar);
        dy0 dy0Var2 = this.M;
        int M = pl.M(16.0f);
        int i3 = wtb.Fi;
        int v0 = wtb.v0(i3, stbVar);
        int i4 = wtb.Hi;
        int v02 = wtb.v0(i4, stbVar);
        uub.R(dy0Var2, wtb.i0(M, M, M, M, v0, v02, v02), uub.M(i3), uub.M(i4), stbVar);
        this.M.setTextSize(1, 14.0f);
        this.M.setTypeface(pl.o());
        this.M.setGravity(17);
        this.M.setPadding(pl.M(14.0f), 0, pl.M(14.0f), 0);
        addView(this.M, sye.d(-2, 28.0f, 53, 0.0f, 10.0f, 14.0f, 0.0f));
        this.M.setOnClickListener(new View.OnClickListener(this) { // from class: gs4
            public final /* synthetic */ FragmentContextView b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                me2 groupCall;
                int i32;
                long j;
                TL_stories.StoryItem t;
                byte b32 = b4;
                boolean z = false;
                FragmentContextView fragmentContextView = this.b;
                switch (b32) {
                    case 0:
                        float[] fArr = FragmentContextView.W0;
                        m02 m02Var = fragmentContextView.n;
                        stb stbVar2 = fragmentContextView.q0;
                        e eVar = fragmentContextView.h;
                        if (fragmentContextView.U == 2) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, stbVar2, eVar.getParentActivity());
                            String M0 = qf6.M0(2131744475, null);
                            qd qdVar = alertDialog$Builder.a;
                            qdVar.S = M0;
                            if (eVar instanceof sl3) {
                                qdVar.U = qf6.M0(2131744477, null);
                            } else {
                                TLRPC.Chat f = m02Var.f();
                                TLRPC.User i42 = m02Var.i();
                                if (f != null) {
                                    qdVar.U = pl.U2(qf6.a0("StopLiveLocationAlertToGroupText", null, 2131744476, f.title));
                                } else if (i42 != null) {
                                    qdVar.U = pl.U2(qf6.a0("StopLiveLocationAlertToUserText", null, 2131744474, mhc.k(i42, true)));
                                } else {
                                    qdVar.U = qf6.M0(2131754105, null);
                                }
                            }
                            alertDialog$Builder.j(qf6.M0(2131744481, null), new fs4(fragmentContextView));
                            alertDialog$Builder.g(qf6.M0(2131752562, null), null);
                            alertDialog$Builder.o();
                            TextView textView = (TextView) qdVar.c(-1);
                            if (textView != null) {
                                uub.X(textView, wtb.q7, stbVar2);
                                break;
                            }
                        } else {
                            MediaController.z().m(true, true, false, false);
                            break;
                        }
                        break;
                    case 1:
                        float[] fArr2 = FragmentContextView.W0;
                        m02 m02Var2 = fragmentContextView.n;
                        stb stbVar3 = fragmentContextView.q0;
                        e eVar2 = fragmentContextView.h;
                        int i5 = fragmentContextView.U;
                        if (i5 == 6) {
                            yd6 yd6Var = yd6.N;
                            if (yd6Var != null) {
                                long j2 = yd6Var.b;
                                int i6 = yd6Var.e;
                                if (i6 != ygc.t0) {
                                    LaunchActivity launchActivity = LaunchActivity.H1;
                                    if (launchActivity != null) {
                                        launchActivity.N0(i6);
                                    }
                                }
                                e S = LaunchActivity.S();
                                if (S != null && (t = ah7.s1(i6).O1().t(yd6Var.c, j2)) != null) {
                                    t.dialogId = j2;
                                    S.getOrCreateStoryViewer(i6).E(i6, fragmentContextView.getContext(), t, null);
                                    break;
                                }
                            }
                        } else if (i5 == 0) {
                            u87 u87Var = MediaController.z().v0;
                            if (eVar2 != null && u87Var != null) {
                                if (u87Var.J3()) {
                                    Activity X = pl.X(fragmentContextView.getContext());
                                    if (X instanceof LaunchActivity) {
                                        new g30(X, stbVar3).show();
                                        break;
                                    } else if (pl.E1(LaunchActivity.H1)) {
                                        new g30(LaunchActivity.H1, stbVar3).show();
                                        break;
                                    }
                                } else if (u87.B0(u87Var.k) == (m02Var2 != null ? m02Var2.a() : 0L)) {
                                    fragmentContextView.n.k(u87Var.f1(), 0, false, 0, true, 0);
                                    break;
                                } else {
                                    long B0 = u87.B0(u87Var.k);
                                    Bundle bundle = new Bundle();
                                    if (vh3.B(B0)) {
                                        bundle.putInt("enc_id", (int) (B0 & 4294967295L));
                                    } else if (vh3.D(B0)) {
                                        bundle.putLong("user_id", B0);
                                    } else {
                                        bundle.putLong("chat_id", -B0);
                                    }
                                    bundle.putInt("message_id", u87Var.f1());
                                    eVar2.presentFragment(new cw1(bundle), eVar2 instanceof cw1);
                                    break;
                                }
                            }
                        } else if (i5 == 1) {
                            fragmentContextView.getContext().startActivity(new Intent(fragmentContextView.getContext(), (Class<?>) LaunchActivity.class).setAction("voip"));
                            break;
                        } else if (i5 == 2) {
                            int i7 = ygc.t0;
                            if (m02Var2 != null) {
                                j = m02Var2.a();
                                i32 = eVar2.getCurrentAccount();
                            } else {
                                if (kh6.g() == 1) {
                                    for (int i8 = 0; i8 < 4; i8++) {
                                        if (!kh6.f(i8).J.isEmpty()) {
                                            jh6 jh6Var = (jh6) kh6.f(i8).J.get(0);
                                            j = jh6Var.a;
                                            i32 = jh6Var.h.K1;
                                        }
                                    }
                                }
                                i32 = i7;
                                j = 0;
                            }
                            if (j != 0) {
                                fragmentContextView.k(kh6.f(i32).h(j));
                                break;
                            } else {
                                eVar2.showDialog(new tpa(fragmentContextView.getContext(), new fs4(fragmentContextView), stbVar3));
                                break;
                            }
                        } else if (i5 != 3) {
                            if (i5 != 4) {
                                if (i5 == 5) {
                                    cw1 cw1Var = (cw1) eVar2;
                                    if (eVar2.getSendMessagesHelper().A(cw1Var.a()) != null) {
                                        zs5 zs5Var = new zs5(fragmentContextView.getContext(), null, cw1Var, stbVar3);
                                        zs5Var.G0 = new o1(fragmentContextView, (byte) 22);
                                        eVar2.showDialog(zs5Var);
                                        fragmentContextView.c(false);
                                        break;
                                    }
                                }
                            } else if (eVar2.getParentActivity() != null && (groupCall = m02Var2.getGroupCall()) != null) {
                                TLRPC.Chat M02 = eVar2.getMessagesController().M0(Long.valueOf(groupCall.c));
                                TLRPC.GroupCall groupCall2 = groupCall.b;
                                if (groupCall2 != null && !groupCall2.rtmp_stream) {
                                    z = true;
                                }
                                brc.l(M02, null, false, Boolean.valueOf(z), eVar2.getParentActivity(), eVar2, eVar2.getAccountInstance());
                                break;
                            }
                        } else if (VoIPService.getSharedInstance() != null && (fragmentContextView.getContext() instanceof LaunchActivity)) {
                            fd5.N0((LaunchActivity) fragmentContextView.getContext(), k5.a(VoIPService.getSharedInstance().getAccount()), null, null, false, null);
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
                                me2 me2Var = sharedInstance.groupCall;
                                TLRPC.Chat chat = sharedInstance.getChat();
                                TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) me2Var.d.f(sharedInstance.getSelfId());
                                if (groupCallParticipant != null && !groupCallParticipant.can_self_unmute && groupCallParticipant.muted && !oe2.w(14, chat)) {
                                }
                            }
                            boolean z2 = !sharedInstance.isMicMute();
                            fragmentContextView.P = z2;
                            sharedInstance.setMicMute(z2, false, true);
                            if (fragmentContextView.E.L(fragmentContextView.P ? 15 : 29)) {
                                boolean z3 = fragmentContextView.P;
                                l79 l79Var = fragmentContextView.E;
                                if (z3) {
                                    l79Var.I(0);
                                } else {
                                    l79Var.I(14);
                                }
                            }
                            fragmentContextView.y.d();
                            wtb.E0().c(true);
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
        int i5 = wtb.x7;
        uub.s(imageView5, i5, stbVar, mode);
        this.K.addView(this.L, sye.e(20, 20, 17));
        this.K.setBackground(wtb.f0(wtb.v0(i5, stbVar) & 436207615, 1, pl.M(14.0f)));
        this.K.setContentDescription(qf6.M0(2131743487, null));
        this.K.setOnClickListener(new w10((byte) 7));
        this.K.setVisibility(8);
        addView(this.K, sye.d(36, 36.0f, 53, 0.0f, 0.0f, 36.0f, 0.0f));
        if (!this.o0) {
            h();
        }
        hd0 hd0Var = new hd0(context, false);
        this.b0 = hd0Var;
        hd0Var.setAvatarsTextSize(pl.M(21.0f));
        this.b0.setDelegate(new is4(this, (byte) 1));
        this.b0.setVisibility(8);
        addView(this.b0, sye.e(es7.s1, 36, 51));
        this.E = new l79(R.raw.voice_muted, pl.M(16.0f), pl.M(20.0f), true, null);
        os4 os4Var = new os4(this, context);
        this.y = os4Var;
        uub.s(os4Var, wtb.A7, stbVar, PorterDuff.Mode.SRC_IN);
        this.y.setBackground(wtb.f0(wtb.v0(i5, stbVar) & 436207615, 1, pl.M(14.0f)));
        this.y.setAnimation(this.E);
        this.y.setScaleType(scaleType);
        this.y.setVisibility(8);
        addView(this.y, sye.d(36, 36.0f, 53, 0.0f, 0.0f, 2.0f, 0.0f));
        final byte b5 = 4;
        this.y.setOnClickListener(new View.OnClickListener(this) { // from class: gs4
            public final /* synthetic */ FragmentContextView b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                me2 groupCall;
                int i32;
                long j;
                TL_stories.StoryItem t;
                byte b32 = b5;
                boolean z = false;
                FragmentContextView fragmentContextView = this.b;
                switch (b32) {
                    case 0:
                        float[] fArr = FragmentContextView.W0;
                        m02 m02Var = fragmentContextView.n;
                        stb stbVar2 = fragmentContextView.q0;
                        e eVar = fragmentContextView.h;
                        if (fragmentContextView.U == 2) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, stbVar2, eVar.getParentActivity());
                            String M0 = qf6.M0(2131744475, null);
                            qd qdVar = alertDialog$Builder.a;
                            qdVar.S = M0;
                            if (eVar instanceof sl3) {
                                qdVar.U = qf6.M0(2131744477, null);
                            } else {
                                TLRPC.Chat f = m02Var.f();
                                TLRPC.User i42 = m02Var.i();
                                if (f != null) {
                                    qdVar.U = pl.U2(qf6.a0("StopLiveLocationAlertToGroupText", null, 2131744476, f.title));
                                } else if (i42 != null) {
                                    qdVar.U = pl.U2(qf6.a0("StopLiveLocationAlertToUserText", null, 2131744474, mhc.k(i42, true)));
                                } else {
                                    qdVar.U = qf6.M0(2131754105, null);
                                }
                            }
                            alertDialog$Builder.j(qf6.M0(2131744481, null), new fs4(fragmentContextView));
                            alertDialog$Builder.g(qf6.M0(2131752562, null), null);
                            alertDialog$Builder.o();
                            TextView textView = (TextView) qdVar.c(-1);
                            if (textView != null) {
                                uub.X(textView, wtb.q7, stbVar2);
                                break;
                            }
                        } else {
                            MediaController.z().m(true, true, false, false);
                            break;
                        }
                        break;
                    case 1:
                        float[] fArr2 = FragmentContextView.W0;
                        m02 m02Var2 = fragmentContextView.n;
                        stb stbVar3 = fragmentContextView.q0;
                        e eVar2 = fragmentContextView.h;
                        int i52 = fragmentContextView.U;
                        if (i52 == 6) {
                            yd6 yd6Var = yd6.N;
                            if (yd6Var != null) {
                                long j2 = yd6Var.b;
                                int i6 = yd6Var.e;
                                if (i6 != ygc.t0) {
                                    LaunchActivity launchActivity = LaunchActivity.H1;
                                    if (launchActivity != null) {
                                        launchActivity.N0(i6);
                                    }
                                }
                                e S = LaunchActivity.S();
                                if (S != null && (t = ah7.s1(i6).O1().t(yd6Var.c, j2)) != null) {
                                    t.dialogId = j2;
                                    S.getOrCreateStoryViewer(i6).E(i6, fragmentContextView.getContext(), t, null);
                                    break;
                                }
                            }
                        } else if (i52 == 0) {
                            u87 u87Var = MediaController.z().v0;
                            if (eVar2 != null && u87Var != null) {
                                if (u87Var.J3()) {
                                    Activity X = pl.X(fragmentContextView.getContext());
                                    if (X instanceof LaunchActivity) {
                                        new g30(X, stbVar3).show();
                                        break;
                                    } else if (pl.E1(LaunchActivity.H1)) {
                                        new g30(LaunchActivity.H1, stbVar3).show();
                                        break;
                                    }
                                } else if (u87.B0(u87Var.k) == (m02Var2 != null ? m02Var2.a() : 0L)) {
                                    fragmentContextView.n.k(u87Var.f1(), 0, false, 0, true, 0);
                                    break;
                                } else {
                                    long B0 = u87.B0(u87Var.k);
                                    Bundle bundle = new Bundle();
                                    if (vh3.B(B0)) {
                                        bundle.putInt("enc_id", (int) (B0 & 4294967295L));
                                    } else if (vh3.D(B0)) {
                                        bundle.putLong("user_id", B0);
                                    } else {
                                        bundle.putLong("chat_id", -B0);
                                    }
                                    bundle.putInt("message_id", u87Var.f1());
                                    eVar2.presentFragment(new cw1(bundle), eVar2 instanceof cw1);
                                    break;
                                }
                            }
                        } else if (i52 == 1) {
                            fragmentContextView.getContext().startActivity(new Intent(fragmentContextView.getContext(), (Class<?>) LaunchActivity.class).setAction("voip"));
                            break;
                        } else if (i52 == 2) {
                            int i7 = ygc.t0;
                            if (m02Var2 != null) {
                                j = m02Var2.a();
                                i32 = eVar2.getCurrentAccount();
                            } else {
                                if (kh6.g() == 1) {
                                    for (int i8 = 0; i8 < 4; i8++) {
                                        if (!kh6.f(i8).J.isEmpty()) {
                                            jh6 jh6Var = (jh6) kh6.f(i8).J.get(0);
                                            j = jh6Var.a;
                                            i32 = jh6Var.h.K1;
                                        }
                                    }
                                }
                                i32 = i7;
                                j = 0;
                            }
                            if (j != 0) {
                                fragmentContextView.k(kh6.f(i32).h(j));
                                break;
                            } else {
                                eVar2.showDialog(new tpa(fragmentContextView.getContext(), new fs4(fragmentContextView), stbVar3));
                                break;
                            }
                        } else if (i52 != 3) {
                            if (i52 != 4) {
                                if (i52 == 5) {
                                    cw1 cw1Var = (cw1) eVar2;
                                    if (eVar2.getSendMessagesHelper().A(cw1Var.a()) != null) {
                                        zs5 zs5Var = new zs5(fragmentContextView.getContext(), null, cw1Var, stbVar3);
                                        zs5Var.G0 = new o1(fragmentContextView, (byte) 22);
                                        eVar2.showDialog(zs5Var);
                                        fragmentContextView.c(false);
                                        break;
                                    }
                                }
                            } else if (eVar2.getParentActivity() != null && (groupCall = m02Var2.getGroupCall()) != null) {
                                TLRPC.Chat M02 = eVar2.getMessagesController().M0(Long.valueOf(groupCall.c));
                                TLRPC.GroupCall groupCall2 = groupCall.b;
                                if (groupCall2 != null && !groupCall2.rtmp_stream) {
                                    z = true;
                                }
                                brc.l(M02, null, false, Boolean.valueOf(z), eVar2.getParentActivity(), eVar2, eVar2.getAccountInstance());
                                break;
                            }
                        } else if (VoIPService.getSharedInstance() != null && (fragmentContextView.getContext() instanceof LaunchActivity)) {
                            fd5.N0((LaunchActivity) fragmentContextView.getContext(), k5.a(VoIPService.getSharedInstance().getAccount()), null, null, false, null);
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
                                me2 me2Var = sharedInstance.groupCall;
                                TLRPC.Chat chat = sharedInstance.getChat();
                                TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) me2Var.d.f(sharedInstance.getSelfId());
                                if (groupCallParticipant != null && !groupCallParticipant.can_self_unmute && groupCallParticipant.muted && !oe2.w(14, chat)) {
                                }
                            }
                            boolean z2 = !sharedInstance.isMicMute();
                            fragmentContextView.P = z2;
                            sharedInstance.setMicMute(z2, false, true);
                            if (fragmentContextView.E.L(fragmentContextView.P ? 15 : 29)) {
                                boolean z3 = fragmentContextView.P;
                                l79 l79Var = fragmentContextView.E;
                                if (z3) {
                                    l79Var.I(0);
                                } else {
                                    l79Var.I(14);
                                }
                            }
                            fragmentContextView.y.d();
                            wtb.E0().c(true);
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
        uub.s(this.F, i5, stbVar, mode);
        this.F.setBackground(wtb.f0(wtb.v0(i5, stbVar) & 436207615, 1, pl.M(14.0f)));
        this.F.setScaleType(scaleType);
        addView(this.F, sye.d(36, 36.0f, 53, 0.0f, 0.0f, 4.0f, 0.0f));
        this.F.setOnClickListener(new View.OnClickListener(this) { // from class: gs4
            public final /* synthetic */ FragmentContextView b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                me2 groupCall;
                int i32;
                long j;
                TL_stories.StoryItem t;
                byte b32 = b3;
                boolean z = false;
                FragmentContextView fragmentContextView = this.b;
                switch (b32) {
                    case 0:
                        float[] fArr = FragmentContextView.W0;
                        m02 m02Var = fragmentContextView.n;
                        stb stbVar2 = fragmentContextView.q0;
                        e eVar = fragmentContextView.h;
                        if (fragmentContextView.U == 2) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, stbVar2, eVar.getParentActivity());
                            String M0 = qf6.M0(2131744475, null);
                            qd qdVar = alertDialog$Builder.a;
                            qdVar.S = M0;
                            if (eVar instanceof sl3) {
                                qdVar.U = qf6.M0(2131744477, null);
                            } else {
                                TLRPC.Chat f = m02Var.f();
                                TLRPC.User i42 = m02Var.i();
                                if (f != null) {
                                    qdVar.U = pl.U2(qf6.a0("StopLiveLocationAlertToGroupText", null, 2131744476, f.title));
                                } else if (i42 != null) {
                                    qdVar.U = pl.U2(qf6.a0("StopLiveLocationAlertToUserText", null, 2131744474, mhc.k(i42, true)));
                                } else {
                                    qdVar.U = qf6.M0(2131754105, null);
                                }
                            }
                            alertDialog$Builder.j(qf6.M0(2131744481, null), new fs4(fragmentContextView));
                            alertDialog$Builder.g(qf6.M0(2131752562, null), null);
                            alertDialog$Builder.o();
                            TextView textView = (TextView) qdVar.c(-1);
                            if (textView != null) {
                                uub.X(textView, wtb.q7, stbVar2);
                                break;
                            }
                        } else {
                            MediaController.z().m(true, true, false, false);
                            break;
                        }
                        break;
                    case 1:
                        float[] fArr2 = FragmentContextView.W0;
                        m02 m02Var2 = fragmentContextView.n;
                        stb stbVar3 = fragmentContextView.q0;
                        e eVar2 = fragmentContextView.h;
                        int i52 = fragmentContextView.U;
                        if (i52 == 6) {
                            yd6 yd6Var = yd6.N;
                            if (yd6Var != null) {
                                long j2 = yd6Var.b;
                                int i6 = yd6Var.e;
                                if (i6 != ygc.t0) {
                                    LaunchActivity launchActivity = LaunchActivity.H1;
                                    if (launchActivity != null) {
                                        launchActivity.N0(i6);
                                    }
                                }
                                e S = LaunchActivity.S();
                                if (S != null && (t = ah7.s1(i6).O1().t(yd6Var.c, j2)) != null) {
                                    t.dialogId = j2;
                                    S.getOrCreateStoryViewer(i6).E(i6, fragmentContextView.getContext(), t, null);
                                    break;
                                }
                            }
                        } else if (i52 == 0) {
                            u87 u87Var = MediaController.z().v0;
                            if (eVar2 != null && u87Var != null) {
                                if (u87Var.J3()) {
                                    Activity X = pl.X(fragmentContextView.getContext());
                                    if (X instanceof LaunchActivity) {
                                        new g30(X, stbVar3).show();
                                        break;
                                    } else if (pl.E1(LaunchActivity.H1)) {
                                        new g30(LaunchActivity.H1, stbVar3).show();
                                        break;
                                    }
                                } else if (u87.B0(u87Var.k) == (m02Var2 != null ? m02Var2.a() : 0L)) {
                                    fragmentContextView.n.k(u87Var.f1(), 0, false, 0, true, 0);
                                    break;
                                } else {
                                    long B0 = u87.B0(u87Var.k);
                                    Bundle bundle = new Bundle();
                                    if (vh3.B(B0)) {
                                        bundle.putInt("enc_id", (int) (B0 & 4294967295L));
                                    } else if (vh3.D(B0)) {
                                        bundle.putLong("user_id", B0);
                                    } else {
                                        bundle.putLong("chat_id", -B0);
                                    }
                                    bundle.putInt("message_id", u87Var.f1());
                                    eVar2.presentFragment(new cw1(bundle), eVar2 instanceof cw1);
                                    break;
                                }
                            }
                        } else if (i52 == 1) {
                            fragmentContextView.getContext().startActivity(new Intent(fragmentContextView.getContext(), (Class<?>) LaunchActivity.class).setAction("voip"));
                            break;
                        } else if (i52 == 2) {
                            int i7 = ygc.t0;
                            if (m02Var2 != null) {
                                j = m02Var2.a();
                                i32 = eVar2.getCurrentAccount();
                            } else {
                                if (kh6.g() == 1) {
                                    for (int i8 = 0; i8 < 4; i8++) {
                                        if (!kh6.f(i8).J.isEmpty()) {
                                            jh6 jh6Var = (jh6) kh6.f(i8).J.get(0);
                                            j = jh6Var.a;
                                            i32 = jh6Var.h.K1;
                                        }
                                    }
                                }
                                i32 = i7;
                                j = 0;
                            }
                            if (j != 0) {
                                fragmentContextView.k(kh6.f(i32).h(j));
                                break;
                            } else {
                                eVar2.showDialog(new tpa(fragmentContextView.getContext(), new fs4(fragmentContextView), stbVar3));
                                break;
                            }
                        } else if (i52 != 3) {
                            if (i52 != 4) {
                                if (i52 == 5) {
                                    cw1 cw1Var = (cw1) eVar2;
                                    if (eVar2.getSendMessagesHelper().A(cw1Var.a()) != null) {
                                        zs5 zs5Var = new zs5(fragmentContextView.getContext(), null, cw1Var, stbVar3);
                                        zs5Var.G0 = new o1(fragmentContextView, (byte) 22);
                                        eVar2.showDialog(zs5Var);
                                        fragmentContextView.c(false);
                                        break;
                                    }
                                }
                            } else if (eVar2.getParentActivity() != null && (groupCall = m02Var2.getGroupCall()) != null) {
                                TLRPC.Chat M02 = eVar2.getMessagesController().M0(Long.valueOf(groupCall.c));
                                TLRPC.GroupCall groupCall2 = groupCall.b;
                                if (groupCall2 != null && !groupCall2.rtmp_stream) {
                                    z = true;
                                }
                                brc.l(M02, null, false, Boolean.valueOf(z), eVar2.getParentActivity(), eVar2, eVar2.getAccountInstance());
                                break;
                            }
                        } else if (VoIPService.getSharedInstance() != null && (fragmentContextView.getContext() instanceof LaunchActivity)) {
                            fd5.N0((LaunchActivity) fragmentContextView.getContext(), k5.a(VoIPService.getSharedInstance().getAccount()), null, null, false, null);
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
                                me2 me2Var = sharedInstance.groupCall;
                                TLRPC.Chat chat = sharedInstance.getChat();
                                TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) me2Var.d.f(sharedInstance.getSelfId());
                                if (groupCallParticipant != null && !groupCallParticipant.can_self_unmute && groupCallParticipant.muted && !oe2.w(14, chat)) {
                                }
                            }
                            boolean z2 = !sharedInstance.isMicMute();
                            fragmentContextView.P = z2;
                            sharedInstance.setMicMute(z2, false, true);
                            if (fragmentContextView.E.L(fragmentContextView.P ? 15 : 29)) {
                                boolean z3 = fragmentContextView.P;
                                l79 l79Var = fragmentContextView.E;
                                if (z3) {
                                    l79Var.I(0);
                                } else {
                                    l79Var.I(14);
                                }
                            }
                            fragmentContextView.y.d();
                            wtb.E0().c(true);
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
        addView(b6Var, sye.d(-1, -2.0f, 48, 96.0f, 3.0f, 96.0f, 0.0f));
        setOnClickListener(new View.OnClickListener(this) { // from class: gs4
            public final /* synthetic */ FragmentContextView b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                me2 groupCall;
                int i32;
                long j;
                TL_stories.StoryItem t;
                byte b32 = b;
                boolean z = false;
                FragmentContextView fragmentContextView = this.b;
                switch (b32) {
                    case 0:
                        float[] fArr = FragmentContextView.W0;
                        m02 m02Var = fragmentContextView.n;
                        stb stbVar2 = fragmentContextView.q0;
                        e eVar = fragmentContextView.h;
                        if (fragmentContextView.U == 2) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, stbVar2, eVar.getParentActivity());
                            String M0 = qf6.M0(2131744475, null);
                            qd qdVar = alertDialog$Builder.a;
                            qdVar.S = M0;
                            if (eVar instanceof sl3) {
                                qdVar.U = qf6.M0(2131744477, null);
                            } else {
                                TLRPC.Chat f = m02Var.f();
                                TLRPC.User i42 = m02Var.i();
                                if (f != null) {
                                    qdVar.U = pl.U2(qf6.a0("StopLiveLocationAlertToGroupText", null, 2131744476, f.title));
                                } else if (i42 != null) {
                                    qdVar.U = pl.U2(qf6.a0("StopLiveLocationAlertToUserText", null, 2131744474, mhc.k(i42, true)));
                                } else {
                                    qdVar.U = qf6.M0(2131754105, null);
                                }
                            }
                            alertDialog$Builder.j(qf6.M0(2131744481, null), new fs4(fragmentContextView));
                            alertDialog$Builder.g(qf6.M0(2131752562, null), null);
                            alertDialog$Builder.o();
                            TextView textView = (TextView) qdVar.c(-1);
                            if (textView != null) {
                                uub.X(textView, wtb.q7, stbVar2);
                                break;
                            }
                        } else {
                            MediaController.z().m(true, true, false, false);
                            break;
                        }
                        break;
                    case 1:
                        float[] fArr2 = FragmentContextView.W0;
                        m02 m02Var2 = fragmentContextView.n;
                        stb stbVar3 = fragmentContextView.q0;
                        e eVar2 = fragmentContextView.h;
                        int i52 = fragmentContextView.U;
                        if (i52 == 6) {
                            yd6 yd6Var = yd6.N;
                            if (yd6Var != null) {
                                long j2 = yd6Var.b;
                                int i6 = yd6Var.e;
                                if (i6 != ygc.t0) {
                                    LaunchActivity launchActivity = LaunchActivity.H1;
                                    if (launchActivity != null) {
                                        launchActivity.N0(i6);
                                    }
                                }
                                e S = LaunchActivity.S();
                                if (S != null && (t = ah7.s1(i6).O1().t(yd6Var.c, j2)) != null) {
                                    t.dialogId = j2;
                                    S.getOrCreateStoryViewer(i6).E(i6, fragmentContextView.getContext(), t, null);
                                    break;
                                }
                            }
                        } else if (i52 == 0) {
                            u87 u87Var = MediaController.z().v0;
                            if (eVar2 != null && u87Var != null) {
                                if (u87Var.J3()) {
                                    Activity X = pl.X(fragmentContextView.getContext());
                                    if (X instanceof LaunchActivity) {
                                        new g30(X, stbVar3).show();
                                        break;
                                    } else if (pl.E1(LaunchActivity.H1)) {
                                        new g30(LaunchActivity.H1, stbVar3).show();
                                        break;
                                    }
                                } else if (u87.B0(u87Var.k) == (m02Var2 != null ? m02Var2.a() : 0L)) {
                                    fragmentContextView.n.k(u87Var.f1(), 0, false, 0, true, 0);
                                    break;
                                } else {
                                    long B0 = u87.B0(u87Var.k);
                                    Bundle bundle = new Bundle();
                                    if (vh3.B(B0)) {
                                        bundle.putInt("enc_id", (int) (B0 & 4294967295L));
                                    } else if (vh3.D(B0)) {
                                        bundle.putLong("user_id", B0);
                                    } else {
                                        bundle.putLong("chat_id", -B0);
                                    }
                                    bundle.putInt("message_id", u87Var.f1());
                                    eVar2.presentFragment(new cw1(bundle), eVar2 instanceof cw1);
                                    break;
                                }
                            }
                        } else if (i52 == 1) {
                            fragmentContextView.getContext().startActivity(new Intent(fragmentContextView.getContext(), (Class<?>) LaunchActivity.class).setAction("voip"));
                            break;
                        } else if (i52 == 2) {
                            int i7 = ygc.t0;
                            if (m02Var2 != null) {
                                j = m02Var2.a();
                                i32 = eVar2.getCurrentAccount();
                            } else {
                                if (kh6.g() == 1) {
                                    for (int i8 = 0; i8 < 4; i8++) {
                                        if (!kh6.f(i8).J.isEmpty()) {
                                            jh6 jh6Var = (jh6) kh6.f(i8).J.get(0);
                                            j = jh6Var.a;
                                            i32 = jh6Var.h.K1;
                                        }
                                    }
                                }
                                i32 = i7;
                                j = 0;
                            }
                            if (j != 0) {
                                fragmentContextView.k(kh6.f(i32).h(j));
                                break;
                            } else {
                                eVar2.showDialog(new tpa(fragmentContextView.getContext(), new fs4(fragmentContextView), stbVar3));
                                break;
                            }
                        } else if (i52 != 3) {
                            if (i52 != 4) {
                                if (i52 == 5) {
                                    cw1 cw1Var = (cw1) eVar2;
                                    if (eVar2.getSendMessagesHelper().A(cw1Var.a()) != null) {
                                        zs5 zs5Var = new zs5(fragmentContextView.getContext(), null, cw1Var, stbVar3);
                                        zs5Var.G0 = new o1(fragmentContextView, (byte) 22);
                                        eVar2.showDialog(zs5Var);
                                        fragmentContextView.c(false);
                                        break;
                                    }
                                }
                            } else if (eVar2.getParentActivity() != null && (groupCall = m02Var2.getGroupCall()) != null) {
                                TLRPC.Chat M02 = eVar2.getMessagesController().M0(Long.valueOf(groupCall.c));
                                TLRPC.GroupCall groupCall2 = groupCall.b;
                                if (groupCall2 != null && !groupCall2.rtmp_stream) {
                                    z = true;
                                }
                                brc.l(M02, null, false, Boolean.valueOf(z), eVar2.getParentActivity(), eVar2, eVar2.getAccountInstance());
                                break;
                            }
                        } else if (VoIPService.getSharedInstance() != null && (fragmentContextView.getContext() instanceof LaunchActivity)) {
                            fd5.N0((LaunchActivity) fragmentContextView.getContext(), k5.a(VoIPService.getSharedInstance().getAccount()), null, null, false, null);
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
                                me2 me2Var = sharedInstance.groupCall;
                                TLRPC.Chat chat = sharedInstance.getChat();
                                TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) me2Var.d.f(sharedInstance.getSelfId());
                                if (groupCallParticipant != null && !groupCallParticipant.can_self_unmute && groupCallParticipant.muted && !oe2.w(14, chat)) {
                                }
                            }
                            boolean z2 = !sharedInstance.isMicMute();
                            fragmentContextView.P = z2;
                            sharedInstance.setMicMute(z2, false, true);
                            if (fragmentContextView.E.L(fragmentContextView.P ? 15 : 29)) {
                                boolean z3 = fragmentContextView.P;
                                l79 l79Var = fragmentContextView.E;
                                if (z3) {
                                    l79Var.I(0);
                                } else {
                                    l79Var.I(14);
                                }
                            }
                            fragmentContextView.y.d();
                            wtb.E0().c(true);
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
        m02 m02Var = this.n;
        if (m02Var != null) {
            byte b = 3;
            if (this.T && ((i = this.U) == 1 || i == 3)) {
                return;
            }
            b();
            org.telegram.ui.ActionBar.e eVar = this.h;
            uca A = eVar.getSendMessagesHelper().A(m02Var.a());
            View fragmentView = eVar.getFragmentView();
            if (!z && fragmentView != null && (fragmentView.getParent() == null || ((View) fragmentView.getParent()).getVisibility() != 0)) {
                z = true;
            }
            Dialog visibleDialog = eVar.getVisibleDialog();
            if ((j() || m02Var.o() || ((visibleDialog instanceof zs5) && !((zs5) visibleDialog).I)) && A != null) {
                A = null;
            }
            co coVar = this.u0;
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
                coVar.d();
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.f = animatorSet2;
                animatorSet2.playTogether(ObjectAnimator.ofFloat(this, "topPadding", 0.0f));
                this.f.setDuration(220L);
                this.f.setInterpolator(k63.f);
                this.f.addListener(new js4(this, b));
                this.f.start();
                return;
            }
            if (this.U != 5 && this.f != null && !z) {
                this.z0 = true;
                return;
            }
            r(5);
            if (z && this.S == 0.0f) {
                setTopPadding(pl.N(getStyleHeight()));
                qs4 qs4Var = this.p0;
                if (qs4Var != null) {
                    ((wka) qs4Var).b(true);
                    ((wka) this.p0).b(false);
                }
            }
            if (!this.T) {
                if (!z) {
                    AnimatorSet animatorSet3 = this.f;
                    if (animatorSet3 != null) {
                        animatorSet3.cancel();
                        this.f = null;
                    }
                    coVar.d();
                    this.f = new AnimatorSet();
                    qs4 qs4Var2 = this.p0;
                    if (qs4Var2 != null) {
                        ((wka) qs4Var2).b(true);
                    }
                    this.f.playTogether(ObjectAnimator.ofFloat(this, "topPadding", pl.N(getStyleHeight())));
                    this.f.setDuration(200L);
                    this.f.addListener(new js4(this, (byte) 4));
                    this.f.start();
                }
                this.T = true;
                setVisibility(0);
            }
            int i3 = this.Q;
            int i4 = A.l;
            if (i3 != i4) {
                this.Q = i4;
                this.d.b(pl.U2(qf6.a0("ImportUploading", null, 2131748968, Integer.valueOf(i4))), false);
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
        boolean z2 = eVar instanceof sl3;
        byte b = 0;
        boolean i = z2 ? kh6.g() != 0 : kh6.f(eVar.getCurrentAccount()).i(this.n.a());
        gw3 gw3Var = this.t0;
        if (!i) {
            this.s0 = -1;
            pl.r(gw3Var);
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
                this.f.addListener(new js4(this, (byte) 11));
                this.f.start();
                return;
            }
            return;
        }
        b();
        r(2);
        this.b.setImageDrawable(new dka(getContext(), 1));
        if (z && this.S == 0.0f) {
            setTopPadding(pl.N(getStyleHeight()));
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
                animatorSet4.playTogether(ObjectAnimator.ofFloat(this, "topPadding", pl.N(getStyleHeight())));
                this.f.setDuration(200L);
                this.f.addListener(new js4(this, b));
                this.f.start();
            }
            this.T = true;
            setVisibility(0);
        }
        if (!z2) {
            gw3Var.run();
            f();
            return;
        }
        String M02 = qf6.M0(2131748583, null);
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < 4; i2++) {
            arrayList.addAll(kh6.f(i2).J);
        }
        if (arrayList.size() == 1) {
            jh6 jh6Var = (jh6) arrayList.get(0);
            long B0 = u87.B0(jh6Var.h.k);
            boolean D = vh3.D(B0);
            u87 u87Var = jh6Var.h;
            if (D) {
                G = mhc.k(ah7.s1(u87Var.K1).X1(Long.valueOf(B0)), true);
                M0 = qf6.M0(2131753950, null);
            } else {
                TLRPC.Chat M03 = ah7.s1(u87Var.K1).M0(Long.valueOf(-B0));
                G = M03 != null ? M03.title : "";
                M0 = qf6.M0(2131753949, null);
            }
        } else {
            G = qf6.G(arrayList.size(), "Chats", new Object[0]);
            M0 = qf6.M0(2131753948, null);
        }
        String format = String.format(M0, M02, G);
        int indexOf = format.indexOf(M02);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(format);
        int i3 = 0;
        while (i3 < 2) {
            ms4 ms4Var = this.d;
            TextView textView = i3 == 0 ? ms4Var.getTextView() : ms4Var.getNextTextView();
            if (textView != null) {
                textView.setEllipsize(TextUtils.TruncateAt.END);
            }
            i3++;
        }
        spannableStringBuilder.setSpan(new zdc(pl.o(), wtb.v0(wtb.t7, this.q0)), indexOf, M02.length() + indexOf, 18);
        this.d.b(spannableStringBuilder, false);
    }

    @Override // as7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        VoIPService sharedInstance;
        TLRPC.GroupCallParticipant groupCallParticipant;
        if (i == es7.G4) {
            d(false);
            return;
        }
        if (i == es7.F2) {
            e(false);
            return;
        }
        int i3 = es7.I4;
        m02 m02Var = this.n;
        if (i == i3) {
            if (m02Var != null) {
                if (m02Var.a() == ((Long) objArr[0]).longValue()) {
                    f();
                    return;
                }
                return;
            }
            return;
        }
        if (i == es7.h2 || i == es7.g2 || i == es7.f2 || i == es7.C2) {
            int i4 = this.U;
            if (i4 == 1 || i4 == 3 || i4 == 4) {
                a(false);
            }
            g(false);
            return;
        }
        int i5 = es7.u2;
        if (i == i5 || i == es7.v2 || i == es7.E2) {
            a(false);
            if (this.U != 3 || (sharedInstance = VoIPService.getSharedInstance()) == null || sharedInstance.groupCall == null) {
                return;
            }
            if (i == i5) {
                sharedInstance.registerStateListener(this);
            }
            int callState = sharedInstance.getCallState();
            if (callState == 1 || callState == 2 || callState == 6 || callState == 5 || this.y == null || (groupCallParticipant = (TLRPC.GroupCallParticipant) sharedInstance.groupCall.d.f(sharedInstance.getSelfId())) == null || groupCallParticipant.can_self_unmute || !groupCallParticipant.muted || oe2.w(14, sharedInstance.getChat())) {
                return;
            }
            sharedInstance.setMicMute(true, false, false);
            long uptimeMillis = SystemClock.uptimeMillis();
            this.y.dispatchTouchEvent(MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0));
            return;
        }
        if (i == es7.B2) {
            b();
            if (this.T && this.U == 4) {
                me2 groupCall = m02Var.getGroupCall();
                if (groupCall != null && this.e != null) {
                    if (groupCall.k()) {
                        this.e.b(qf6.W(4, groupCall.b.schedule_date, true), false);
                    } else {
                        TLRPC.GroupCall groupCall2 = groupCall.b;
                        int i6 = groupCall2.participants_count;
                        ms4 ms4Var = this.e;
                        boolean z = groupCall2.rtmp_stream;
                        if (i6 == 0) {
                            ms4Var.b(qf6.M0(z ? 2131743170 : 2131748357, null), false);
                        } else {
                            ms4Var.b(qf6.G(i6, z ? "ViewersWatching" : "Participants", new Object[0]), false);
                        }
                    }
                }
                o(true);
                return;
            }
            return;
        }
        if (i == es7.v1) {
            int i7 = this.U;
            if (i7 == 1 || i7 == 3 || i7 == 4) {
                a(false);
            }
            c(false);
            return;
        }
        if (i == es7.M4) {
            q(true);
            return;
        }
        int i8 = es7.Q4;
        dc1 dc1Var = this.a;
        if (i == i8) {
            if (VoIPService.getSharedInstance() == null || VoIPService.getSharedInstance().isMicMute()) {
                this.N0 = 0.0f;
            } else {
                this.N0 = Math.min(8500.0f, ((Float) objArr[0]).floatValue() * 4000.0f) / 8500.0f;
            }
            if (VoIPService.getSharedInstance() != null) {
                wtb.E0().a(Math.max(this.M0, this.N0));
                dc1Var.f(Math.max(this.M0, this.N0));
                return;
            }
            return;
        }
        if (i != es7.R4) {
            if (i == es7.e2 && this.U == 0) {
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
            wtb.E0().a(Math.max(this.M0, this.N0));
            dc1Var.f(Math.max(this.M0, this.N0));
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
        rs4 rs4Var;
        u87 u87Var;
        if (this.r != null) {
            if (!this.R0 || getVisibility() == 0) {
                int i2 = this.U;
                float f12 = 1.0f;
                if (i2 == 3 || i2 == 1) {
                    wtb.E0().c(this.P0);
                    this.a.h(this.P0);
                    getStyleHeight();
                    Typeface typeface = pl.a;
                    q E0 = wtb.E0();
                    float measuredWidth = getMeasuredWidth();
                    float measuredHeight = getMeasuredHeight();
                    Paint paint = E0.m;
                    int i3 = 0;
                    while (true) {
                        rs4[] rs4VarArr = E0.a;
                        if (i3 >= rs4VarArr.length) {
                            break;
                        }
                        rs4 rs4Var2 = rs4VarArr[i3];
                        int i4 = rs4Var2.i;
                        if (i4 == 0) {
                            if (rs4Var2.j != wtb.w0(null, rs4Var2.m, false) || rs4Var2.k != wtb.w0(null, rs4Var2.n, false)) {
                                rs4Var2.a();
                            }
                        } else if (i4 == 1) {
                            if (rs4Var2.j != wtb.w0(null, rs4Var2.o, false) || rs4Var2.k != wtb.w0(null, rs4Var2.p, false)) {
                                rs4Var2.a();
                            }
                        } else if (i4 == 3 && (rs4Var2.j != wtb.w0(null, rs4Var2.q, false) || rs4Var2.k != wtb.w0(null, rs4Var2.r, false))) {
                            rs4Var2.a();
                        }
                        i3++;
                    }
                    boolean z5 = E0.l.size() > 0;
                    if (0.0f <= measuredHeight) {
                        rs4 rs4Var3 = E0.b;
                        if (rs4Var3 != null && (rs4Var = E0.c) != null) {
                            int i5 = rs4Var.i;
                            int i6 = rs4Var3.i;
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
                                                rs4 rs4Var4 = E0.b;
                                                if (rs4Var4 == null) {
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
                                                    Matrix matrix = rs4Var4.h;
                                                    z3 = z2;
                                                    int i9 = rs4Var4.i;
                                                    if (i9 == 2) {
                                                        f5 = measuredWidth;
                                                        z4 = z;
                                                    } else {
                                                        float f26 = rs4Var4.e;
                                                        if (f26 == f24 || rs4Var4.f >= f26) {
                                                            SecureRandom secureRandom = Utilities.b;
                                                            f8 = f25;
                                                            rs4Var4.e = secureRandom.nextInt(700) + 500;
                                                            rs4Var4.f = f24;
                                                            if (rs4Var4.a == -1.0f) {
                                                                z4 = z;
                                                                if (i9 == 3) {
                                                                    f5 = measuredWidth;
                                                                    f9 = 100.0f;
                                                                    rs4Var4.a = en4.A(secureRandom.nextInt(100), 0.05f, 100.0f, -0.3f);
                                                                    rs4Var4.b = en4.A(secureRandom.nextInt(100), 0.05f, 100.0f, 0.7f);
                                                                } else {
                                                                    f5 = measuredWidth;
                                                                    f9 = 100.0f;
                                                                    if (i9 == 0) {
                                                                        rs4Var4.a = en4.A(secureRandom.nextInt(100), 0.2f, 100.0f, -0.3f);
                                                                        rs4Var4.b = en4.A(secureRandom.nextInt(100), 0.3f, 100.0f, 0.7f);
                                                                    } else {
                                                                        rs4Var4.a = a10.B(secureRandom.nextInt(100), 100.0f, 0.2f, 1.1f);
                                                                        rs4Var4.b = (secureRandom.nextInt(100) * 4.0f) / 100.0f;
                                                                    }
                                                                }
                                                            } else {
                                                                f5 = measuredWidth;
                                                                z4 = z;
                                                                f9 = 100.0f;
                                                            }
                                                            rs4Var4.c = rs4Var4.a;
                                                            rs4Var4.d = rs4Var4.b;
                                                            if (i9 == 3) {
                                                                rs4Var4.a = en4.A(secureRandom.nextInt(100), 0.05f, f9, -0.3f);
                                                                rs4Var4.b = en4.A(secureRandom.nextInt(100), 0.05f, f9, 0.7f);
                                                            } else if (i9 == 0) {
                                                                rs4Var4.a = en4.A(secureRandom.nextInt(100), 0.2f, f9, -0.3f);
                                                                rs4Var4.b = en4.A(secureRandom.nextInt(100), 0.3f, f9, 0.7f);
                                                            } else {
                                                                rs4Var4.a = a10.B(secureRandom.nextInt(100), f9, 0.2f, 1.1f);
                                                                rs4Var4.b = (secureRandom.nextInt(100) * 4.0f) / f9;
                                                            }
                                                        } else {
                                                            f8 = f25;
                                                            f5 = measuredWidth;
                                                            z4 = z;
                                                        }
                                                        float f27 = j;
                                                        float f28 = (f27 * 0.02f * f8) + (f27 * f3) + rs4Var4.f;
                                                        rs4Var4.f = f28;
                                                        float f29 = rs4Var4.e;
                                                        if (f28 > f29) {
                                                            rs4Var4.f = f29;
                                                            f28 = f29;
                                                        }
                                                        float interpolation = k63.g.getInterpolation(f28 / f29);
                                                        float f30 = i8;
                                                        float f31 = rs4Var4.c;
                                                        float f32 = ((((rs4Var4.a - f31) * interpolation) + f31) * f30) - 200.0f;
                                                        float f33 = rs4Var4.d;
                                                        float f34 = ((((rs4Var4.b - f33) * interpolation) + f33) * i7) - 200.0f;
                                                        float f35 = (f30 / 400.0f) * ((i9 == 0 || i9 == 3) ? 3.0f : 1.5f);
                                                        matrix.reset();
                                                        matrix.postTranslate(f32, f34);
                                                        matrix.postScale(f35, f35, f32 + 200.0f, f34 + 200.0f);
                                                        rs4Var4.g.setLocalMatrix(matrix);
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
                                                rs4 rs4Var5 = E0.c;
                                                if (rs4Var5 == null) {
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
                                                    rs4Var5.b(paint);
                                                    f3 = f12;
                                                    z3 = z2;
                                                    f5 = measuredWidth;
                                                    z4 = z;
                                                    f6 = 0.0f;
                                                }
                                            }
                                            if (i != 1) {
                                                paint.setAlpha(es7.d4);
                                            } else if (z4) {
                                                paint.setAlpha(es7.d4);
                                            } else {
                                                paint.setAlpha((int) (255.0f * f7));
                                            }
                                            if (i == 1 && z4) {
                                                E0.n.rewind();
                                                f10 = f2;
                                                float f36 = f6;
                                                float f37 = f5;
                                                E0.n.addCircle(f5 - pl.M(18.0f), dq1.z(measuredHeight, f10, 2.0f, f10), en4.y(f37, f36, 1.1f, f7), Path.Direction.CW);
                                                canvas.save();
                                                canvas.clipPath(E0.n);
                                                measuredWidth = f37;
                                                j2 = j;
                                                f11 = 0.0f;
                                                canvas.drawRoundRect(f36, f10, measuredWidth, measuredHeight, pl.M(18.0f), pl.M(18.0f), paint);
                                                canvas.restore();
                                            } else {
                                                j2 = j;
                                                f10 = f2;
                                                measuredWidth = f5;
                                                f11 = 0.0f;
                                                canvas.drawRoundRect(f6, f10, measuredWidth, measuredHeight, pl.M(18.0f), pl.M(18.0f), paint);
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
                if (this.U == 0 && (u87Var = MediaController.z().v0) != null) {
                    float f38 = -pl.O(f);
                    float T1 = pl.T1(f38, pl.O(f) + getMeasuredWidth(), u87Var.b0);
                    float measuredHeight2 = getMeasuredHeight();
                    float O = measuredHeight2 - pl.O(2.0f);
                    int v0 = wtb.v0(wtb.Yl, this.q0);
                    Paint paint2 = this.Q0;
                    paint2.setColor(v0);
                    canvas.drawRoundRect(f38, O, T1, measuredHeight2, pl.O(f), pl.O(f), paint2);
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
        yd6 yd6Var = yd6.N;
        co coVar = this.u0;
        byte b = 6;
        if (yd6Var != null) {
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
                coVar.d();
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.f = animatorSet2;
                animatorSet2.playTogether(ObjectAnimator.ofFloat(this, "topPadding", 0.0f));
                this.f.setDuration(220L);
                this.f.setInterpolator(k63.f);
                this.f.addListener(new js4(this, b));
                this.f.start();
                return;
            }
            r(6);
            if (this.T) {
                setTopPadding(pl.N(getStyleHeight()));
                setVisibility(0);
            } else {
                if (z) {
                    setTopPadding(pl.N(getStyleHeight()));
                    n();
                } else {
                    AnimatorSet animatorSet3 = this.f;
                    if (animatorSet3 != null) {
                        animatorSet3.cancel();
                        this.f = null;
                    }
                    this.f = new AnimatorSet();
                    this.v0.d();
                    this.f.playTogether(ObjectAnimator.ofFloat(this, "topPadding", pl.N(getStyleHeight())));
                    this.f.setDuration(220L);
                    this.f.setInterpolator(k63.f);
                    this.f.addListener(new js4(this, (byte) 7));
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
                    coVar.d();
                    AnimatorSet animatorSet5 = new AnimatorSet();
                    this.f = animatorSet5;
                    animatorSet5.playTogether(ObjectAnimator.ofFloat(this, "topPadding", 0.0f));
                    this.f.setDuration(220L);
                    this.f.setInterpolator(k63.f);
                    this.f.addListener(new js4(this, (byte) 5));
                    this.f.start();
                }
            } else if (z2 && this.U == -1) {
                this.T = false;
                setVisibility(8);
            }
        }
        yd6 yd6Var2 = yd6.N;
        if (yd6Var2 == null || this.U != 6) {
            return;
        }
        ms4 ms4Var = this.d;
        TLRPC.GroupCall groupCall = yd6Var2.s;
        ms4Var.setText(qf6.H(',', "LiveStoryTopPanelWatching", Math.max(1, groupCall != null ? groupCall.participants_count : 0)));
    }

    public final void f() {
        int i;
        TLRPC.User user;
        int i2;
        String format;
        m02 m02Var = this.n;
        if (m02Var == null || this.d == null) {
            return;
        }
        b();
        long a = m02Var.a();
        int currentAccount = this.h.getCurrentAccount();
        ArrayList arrayList = (ArrayList) kh6.f(currentAccount).c.f(a);
        byte b = 2;
        if (!this.r0) {
            kh6 f = kh6.f(currentAccount);
            bm6 bm6Var = f.H;
            if (bm6Var.h(a) < 0) {
                bm6Var.k(a, Boolean.TRUE);
                TLRPC.TL_messages_getRecentLocations tL_messages_getRecentLocations = new TLRPC.TL_messages_getRecentLocations();
                tL_messages_getRecentLocations.peer = f.getMessagesController().j1(a);
                tL_messages_getRecentLocations.limit = 100;
                f.getConnectionsManager().sendRequest(tL_messages_getRecentLocations, new ww2(f, a, b));
            }
            this.r0 = true;
        }
        if (arrayList != null) {
            long e = ygc.h(currentAccount).e();
            int currentTime = ConnectionsManager.getInstance(currentAccount).getCurrentTime();
            user = null;
            i2 = 0;
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                TLRPC.Message message = (TLRPC.Message) arrayList.get(i3);
                TLRPC.MessageMedia messageMedia = message.media;
                if (messageMedia != null && message.date + messageMedia.period > currentTime) {
                    long C1 = u87.C1(message.from_id);
                    if (user == null && C1 != e) {
                        user = ah7.s1(currentAccount).X1(Long.valueOf(C1));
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
            String M0 = qf6.M0(2131748583, null);
            if (i2 == 0) {
                format = M0;
            } else {
                int i4 = i2 - 1;
                if (!kh6.f(currentAccount).i(a)) {
                    int i5 = i;
                    if (i4 != 0) {
                        String k = mhc.k(user, true);
                        String G = qf6.G(i4, "AndOther", new Object[i5]);
                        Object[] objArr = new Object[3];
                        objArr[i5] = M0;
                        objArr[1] = k;
                        objArr[2] = G;
                        format = String.format("%1$s - %2$s %3$s", objArr);
                    } else {
                        String k2 = mhc.k(user, true);
                        Object[] objArr2 = new Object[2];
                        objArr2[i5] = M0;
                        objArr2[1] = k2;
                        format = String.format("%1$s - %2$s", objArr2);
                    }
                } else if (i4 == 0) {
                    String M02 = qf6.M0(2131752141, null);
                    Object[] objArr3 = new Object[2];
                    objArr3[i] = M0;
                    objArr3[1] = M02;
                    format = String.format("%1$s - %2$s", objArr3);
                } else if (i4 != 1 || user == null) {
                    String M03 = qf6.M0(2131752141, null);
                    int i6 = i;
                    String G2 = qf6.G(i4, "AndOther", new Object[i6]);
                    Object[] objArr4 = new Object[3];
                    objArr4[i6] = M0;
                    objArr4[1] = M03;
                    objArr4[2] = G2;
                    format = String.format("%1$s - %2$s %3$s", objArr4);
                } else {
                    Object[] objArr5 = new Object[1];
                    objArr5[i] = mhc.k(user, true);
                    String a0 = qf6.a0("SharingYouAndOtherName", null, 2131745080, objArr5);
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
                ms4 ms4Var = this.d;
                TextView textView = i7 == 0 ? ms4Var.getTextView() : ms4Var.getNextTextView();
                if (textView != null) {
                    textView.setEllipsize(TextUtils.TruncateAt.END);
                }
                i7++;
            }
            if (indexOf >= 0) {
                spannableStringBuilder.setSpan(new zdc(pl.o(), wtb.v0(wtb.t7, this.q0)), indexOf, M0.length() + indexOf, 18);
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
        u87 u87Var = MediaController.z().v0;
        View fragmentView = this.h.getFragmentView();
        boolean z3 = (z || fragmentView == null || (fragmentView.getParent() != null && ((View) fragmentView.getParent()).getVisibility() == 0)) ? z : true;
        boolean z4 = this.T;
        co coVar = this.u0;
        if (u87Var == null || u87Var.f1() == 0 || u87.L4(u87Var.k)) {
            this.R = null;
            boolean z5 = (!this.a0 || VoIPService.getSharedInstance() == null || VoIPService.getSharedInstance().isHangingUp() || VoIPService.getSharedInstance().getCallState() == 15 || ne5.d()) ? false : true;
            boolean z6 = z5;
            z6 = z5;
            if (!j() && !z5) {
                m02 m02Var = this.n;
                z6 = z5;
                if (m02Var != null) {
                    z6 = z5;
                    if (!ne5.d()) {
                        me2 groupCall = m02Var.getGroupCall();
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
            coVar.d();
            AnimatorSet animatorSet2 = new AnimatorSet();
            this.f = animatorSet2;
            animatorSet2.playTogether(ObjectAnimator.ofFloat(this, "topPadding", 0.0f));
            this.f.setDuration(200L);
            qs4 qs4Var = this.p0;
            if (qs4Var != null) {
                ((wka) qs4Var).b(true);
            }
            this.f.addListener(new js4(this, z2 ? 1 : 0));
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
            setTopPadding(pl.N(getStyleHeight()));
            qs4 qs4Var2 = this.p0;
            if (qs4Var2 != null) {
                ((wka) qs4Var2).b(true);
                ((wka) this.p0).b(false);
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
                coVar.d();
                this.f = new AnimatorSet();
                qs4 qs4Var3 = this.p0;
                if (qs4Var3 != null) {
                    ((wka) qs4Var3).b(true);
                }
                this.f.playTogether(ObjectAnimator.ofFloat(this, "topPadding", pl.N(getStyleHeight())));
                this.f.setDuration(200L);
                this.f.addListener(new js4(this, b));
                this.f.start();
            }
            this.T = true;
            setVisibility(0);
        }
        boolean G = MediaController.z().G();
        sk8 sk8Var = this.c;
        if (G) {
            sk8Var.a(false, !z3);
            this.b.setContentDescription(qf6.M0(2131754925, null));
        } else {
            sk8Var.a(true, !z3);
            this.b.setContentDescription(qf6.M0(2131754926, null));
        }
        if (this.R == u87Var && i2 == 0) {
            return;
        }
        this.R = u87Var;
        if (u87.R4(u87Var.k) || this.R.h4()) {
            this.W = false;
            r7 r7Var2 = this.G;
            if (r7Var2 != null) {
                r7Var2.setAlpha(1.0f);
                this.G.setEnabled(true);
            }
            this.d.setPadding(0, 0, pl.M(44.0f) + this.N, 0);
            spannableStringBuilder = new SpannableStringBuilder(en4.p(u87Var.x1(true), " ", u87Var.z1(true)));
            int i3 = 0;
            while (i3 < 2) {
                ms4 ms4Var = this.d;
                TextView textView = i3 == 0 ? ms4Var.getTextView() : ms4Var.getNextTextView();
                if (textView != null) {
                    textView.setEllipsize(TextUtils.TruncateAt.MIDDLE);
                }
                i3++;
            }
            q(false);
        } else {
            this.W = true;
            if (this.G != null) {
                double M0 = u87Var.M0();
                r7 r7Var3 = this.G;
                if (M0 >= 600.0d) {
                    r7Var3.setAlpha(1.0f);
                    this.G.setEnabled(true);
                    this.d.setPadding(0, 0, pl.M(44.0f) + this.N, 0);
                    q(false);
                } else {
                    r7Var3.setAlpha(0.0f);
                    this.G.setEnabled(false);
                    this.d.setPadding(0, 0, this.N, 0);
                }
            } else {
                this.d.setPadding(0, 0, this.N, 0);
            }
            spannableStringBuilder = new SpannableStringBuilder(en4.p(u87Var.x1(true), " - ", u87Var.z1(true)));
            int i4 = 0;
            while (i4 < 2) {
                ms4 ms4Var2 = this.d;
                TextView textView2 = i4 == 0 ? ms4Var2.getTextView() : ms4Var2.getNextTextView();
                if (textView2 != null) {
                    textView2.setEllipsize(TextUtils.TruncateAt.END);
                }
                i4++;
            }
        }
        spannableStringBuilder.setSpan(new zdc(pl.o(), wtb.v0(wtb.t7, this.q0)), 0, u87Var.x1(true).length(), 18);
        this.d.b(spannableStringBuilder, !z3 && z4 && this.W);
    }

    public dc1 getCapsuleBlobDrawable() {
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
        int i = wtb.j5;
        stb stbVar = this.q0;
        r7 r7Var = new r7(context, null, 0, wtb.v0(i, stbVar), false, this.q0);
        this.G = r7Var;
        if (r7Var.getIconView() != null) {
            uub.s(this.G.getIconView(), i, stbVar, PorterDuff.Mode.SRC_IN);
        }
        this.G.setAdditionalYOffset(pl.M(30.0f));
        this.G.setLongClickEnabled(false);
        this.G.setVisibility(8);
        this.G.setTag(null);
        this.G.setShowSubmenuByMove(false);
        this.G.setContentDescription(qf6.M0(2131754800, null));
        this.G.setDelegate(new fs4(this));
        r7 r7Var2 = this.G;
        rua ruaVar = new rua();
        this.H = ruaVar;
        r7Var2.setIcon(ruaVar);
        float[] fArr = {1.0f, 1.5f, 2.0f};
        v7 v7Var = new v7(getContext(), stbVar);
        this.I = v7Var;
        v7Var.setRoundRadiusDp(6.0f);
        this.I.setDrawShadow(true);
        this.I.setOnValueChange(new ca2(this, (byte) 29));
        p7 A = this.G.A(0, R.drawable.msg_speed_slow, qf6.M0(2131744906, null));
        p7[] p7VarArr = this.J;
        p7VarArr[0] = A;
        p7VarArr[1] = this.G.A(1, R.drawable.msg_speed_normal, qf6.M0(2131744907, null));
        p7VarArr[2] = this.G.A(2, R.drawable.msg_speed_medium, qf6.M0(2131744908, null));
        p7VarArr[3] = this.G.A(3, R.drawable.msg_speed_fast, qf6.M0(2131744910, null));
        byte b = 4;
        p7VarArr[4] = this.G.A(4, R.drawable.msg_speed_veryfast, qf6.M0(2131744904, null));
        p7VarArr[5] = this.G.A(5, R.drawable.msg_speed_superfast, qf6.M0(2131744905, null));
        if (pl.p >= 3.0f) {
            this.G.setPadding(0, 1, 0, 0);
        }
        this.G.setAdditionalXOffset(pl.M(8.0f));
        addView(this.G, sye.d(36, 36.0f, 53, 0.0f, 0.0f, 36.0f, 0.0f));
        this.G.setOnClickListener(new jg3(this, fArr, (byte) 13));
        this.G.setOnLongClickListener(new mt(this, b));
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

    public final void k(jh6 jh6Var) {
        if (jh6Var != null) {
            org.telegram.ui.ActionBar.e eVar = this.h;
            if (eVar.getParentActivity() instanceof LaunchActivity) {
                LaunchActivity launchActivity = (LaunchActivity) eVar.getParentActivity();
                launchActivity.N0(jh6Var.h.K1);
                wg6 wg6Var = new wg6(2);
                wg6Var.G0(jh6Var.h);
                wg6Var.M0 = new i12((Object) jh6Var, u87.B0(jh6Var.h.k), (byte) 6);
                launchActivity.t0(wg6Var);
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
            a0 = qf6.M0(2131753886, null);
            if (Math.abs(f - 2.0f) < 0.05f) {
                i = R.raw.speed_2to1;
            }
        } else if (z && i(f2, 1.5f) && i(f, 1.0f)) {
            a0 = qf6.a0("AudioSpeedCustom", null, 2131753888, rua.a(f2));
            i = R.raw.speed_1to15;
        } else if (z && i(f2, 2.0f) && i(f, 1.5f)) {
            a0 = qf6.M0(2131753887, null);
            i = R.raw.speed_15to2;
        } else {
            a0 = qf6.a0("AudioSpeedCustom", null, 2131753888, rua.a(f2));
        }
        c41.b0(this.h).Q(i, 36, a0).j();
    }

    public final void m() {
        hea heaVar = this.L0;
        if (heaVar != null) {
            heaVar.a();
            this.L0 = null;
        }
        for (int i = 0; i < 4; i++) {
            bs7[] bs7VarArr = this.K0;
            bs7 bs7Var = bs7VarArr[i];
            if (bs7Var != null) {
                bs7Var.a();
                bs7VarArr[i] = null;
            }
        }
    }

    public final void n() {
        hf1 hf1Var = this.O;
        if (hf1Var == null || hf1Var.g < 1.0f) {
            this.O0 = true;
        } else {
            this.O0 = false;
            pl.f3(new is4(this, (byte) 0), 150L);
        }
    }

    public final void o(boolean z) {
        me2 me2Var;
        int i;
        TLRPC.User user;
        ValueAnimator valueAnimator;
        b();
        if (!z && (valueAnimator = this.b0.a.f) != null) {
            valueAnimator.cancel();
            this.b0.a.f = null;
        }
        gd0 gd0Var = this.b0.a;
        if (gd0Var.f != null) {
            gd0Var.g = true;
            return;
        }
        int i2 = this.U;
        int i3 = this.n0;
        m02 m02Var = this.n;
        if (i2 == 4) {
            if (m02Var != null) {
                me2Var = m02Var.getGroupCall();
                i3 = this.h.getCurrentAccount();
            } else {
                me2Var = null;
            }
            i = i3;
            user = null;
        } else if (VoIPService.getSharedInstance() != null) {
            me2Var = VoIPService.getSharedInstance().groupCall;
            user = m02Var != null ? null : VoIPService.getSharedInstance().getUser();
            i = VoIPService.getSharedInstance().getAccount();
        } else {
            me2Var = null;
            i = i3;
            user = null;
        }
        if (me2Var != null) {
            ArrayList arrayList = me2Var.e;
            int size = arrayList.size();
            for (int i4 = 0; i4 < 3; i4++) {
                hd0 hd0Var = this.b0;
                if (i4 < size) {
                    hd0Var.b(i4, i, (TLObject) arrayList.get(i4));
                } else {
                    hd0Var.b(i4, i, null);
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
        if (this.U != 4 || me2Var == null) {
            return;
        }
        int min = me2Var.b.rtmp_stream ? 0 : Math.min(3, me2Var.e.size());
        int i7 = (min == 0 ? 10 : dq1.i(min, 1, 24, 52)) + 3;
        ms4 ms4Var = this.d;
        if (z) {
            int i8 = ((FrameLayout.LayoutParams) ms4Var.getLayoutParams()).leftMargin;
            if (pl.M(i7) != i8) {
                float translationX = (this.d.getTranslationX() + i8) - pl.M(r2);
                this.d.setTranslationX(translationX);
                this.e.setTranslationX(translationX);
                ViewPropertyAnimator duration = this.d.animate().translationX(0.0f).setDuration(220L);
                k63 k63Var = k63.f;
                duration.setInterpolator(k63Var);
                this.e.animate().translationX(0.0f).setDuration(220L).setInterpolator(k63Var);
            }
        } else {
            ms4Var.animate().cancel();
            this.e.animate().cancel();
            this.d.setTranslationX(0.0f);
            this.e.setTranslationX(0.0f);
        }
        float f = i7;
        this.d.setLayoutParams(sye.d(-1, 20.0f, 51, f, 5.0f, me2Var.k() ? 90 : 36, 0.0f));
        this.e.setLayoutParams(sye.d(-1, 20.0f, 51, f, 25.0f, me2Var.k() ? 90 : 36, 0.0f));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        m();
        if (this.o0) {
            hea heaVar = new hea(es7.e(), this);
            heaVar.b(es7.G4);
            heaVar.b(es7.I4);
            this.L0 = heaVar;
            d(true);
        } else {
            for (int i = 0; i < 4; i++) {
                hea heaVar2 = new hea(es7.f(i), this);
                heaVar2.b(es7.f2);
                heaVar2.b(es7.g2);
                heaVar2.b(es7.h2);
                heaVar2.b(es7.v2);
                heaVar2.b(es7.B2);
                heaVar2.b(es7.v1);
                heaVar2.b(es7.F2);
                heaVar2.b(es7.e2);
                this.K0[i] = heaVar2;
                GroupCallMessagesController.getInstance(i).subscribeToCallMessages(0L, this);
            }
            hea heaVar3 = new hea(es7.e(), this);
            heaVar3.b(es7.M4);
            heaVar3.b(es7.u2);
            heaVar3.b(es7.C2);
            heaVar3.b(es7.R4);
            heaVar3.b(es7.Q4);
            heaVar3.b(es7.E2);
            this.L0 = heaVar3;
            if (yd6.N != null) {
                e(true);
            } else if (VoIPService.getSharedInstance() == null || VoIPService.getSharedInstance().isHangingUp() || VoIPService.getSharedInstance().getCallState() == 15 || ne5.d()) {
                m02 m02Var = this.n;
                if (m02Var != null && this.h.getSendMessagesHelper().A(m02Var.a()) != null && !j()) {
                    c(true);
                } else if (m02Var == null || m02Var.getGroupCall() == null || !m02Var.getGroupCall().A() || ne5.d() || j()) {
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
            ArrayList arrayList = wtb.E0().l;
            if (!arrayList.contains(this)) {
                arrayList.add(this);
            }
            dc1 dc1Var = this.a;
            if (!dc1Var.u) {
                dc1Var.u = true;
                dc1Var.t = SystemClock.elapsedRealtime();
                zi2.d().a(60, dc1Var.F);
            }
            if (VoIPService.getSharedInstance() != null) {
                VoIPService.getSharedInstance().registerStateListener(this);
            }
            boolean z = VoIPService.getSharedInstance() != null && VoIPService.getSharedInstance().isMicMute();
            if (this.P != z && this.y != null) {
                this.P = z;
                this.E.L(z ? 15 : 29);
                l79 l79Var = this.E;
                l79Var.J(l79Var.f - 1, false, true);
                this.y.invalidate();
            }
        } else if (i2 == 4 && !this.l0) {
            this.l0 = true;
            this.m0.run();
        }
        if (this.T && this.S == 0.0f) {
            setTopPadding(pl.N(getStyleHeight()));
        }
        this.M0 = 0.0f;
        this.N0 = 0.0f;
    }

    @Override // org.telegram.messenger.voip.VoIPService.StateListener
    public final void onAudioSettingsChanged() {
        boolean z = VoIPService.getSharedInstance() != null && VoIPService.getSharedInstance().isMicMute();
        boolean z2 = this.P;
        dc1 dc1Var = this.a;
        if (z2 != z) {
            this.P = z;
            this.E.L(z ? 15 : 29);
            l79 l79Var = this.E;
            l79Var.J(l79Var.f - 1, false, true);
            this.y.invalidate();
            wtb.E0().c(this.T);
            dc1Var.h(this.T);
        }
        if (this.P) {
            this.N0 = 0.0f;
            wtb.E0().a(0.0f);
            dc1Var.f(0.0f);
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
            pl.r(this.m0);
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
            q E0 = wtb.E0();
            ArrayList arrayList = E0.l;
            arrayList.remove(this);
            if (arrayList.isEmpty()) {
                E0.d = E0.b;
                E0.b = null;
                E0.c = null;
            }
            dc1 dc1Var = this.a;
            if (dc1Var.u) {
                dc1Var.u = false;
                zi2.d().g(dc1Var.F);
            }
        }
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().unregisterStateListener(this);
        }
        this.P0 = false;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, pl.N(getStyleHeight()));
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
                this.U0.h(new ps4(this.s, groupCallMessage), true);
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
        me2 me2Var;
        b();
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            int i = this.U;
            if (i == 1 || i == 3) {
                int callState = sharedInstance.getCallState();
                if (!sharedInstance.isSwitchingStream() && (callState == 1 || callState == 2 || callState == 6 || callState == 5)) {
                    this.d.b(qf6.M0(2131743027, null), false);
                    return;
                }
                if (sharedInstance.isConference() && (me2Var = sharedInstance.groupCall) != null) {
                    if (me2Var.e.size() <= 1) {
                        this.d.b(qf6.M0(2131751780, null), false);
                        return;
                    }
                    StringBuilder sb = new StringBuilder();
                    for (int i2 = 0; i2 < Math.min(3, sharedInstance.groupCall.e.size()); i2++) {
                        if (i2 > 0) {
                            sb.append(", ");
                        }
                        sb.append(vh3.r(sharedInstance.getAccount(), vh3.n(((TLRPC.GroupCallParticipant) sharedInstance.groupCall.e.get(i2)).peer)));
                    }
                    if (sharedInstance.groupCall.e.size() > 3) {
                        sb.append(" ");
                        sb.append(qf6.G(sharedInstance.groupCall.e.size() - 3, "AndOther", new Object[0]));
                    }
                    this.d.b(sb.toString(), false);
                    return;
                }
                TLRPC.Chat chat = sharedInstance.getChat();
                m02 m02Var = this.n;
                if (chat == null) {
                    if (sharedInstance.getUser() != null) {
                        TLRPC.User user = sharedInstance.getUser();
                        if (m02Var == null || m02Var.i() == null || m02Var.i().id != user.id) {
                            this.d.setText(jx2.m(0, user.first_name, user.last_name));
                            return;
                        } else {
                            this.d.setText(qf6.M0(2131745757, null));
                            return;
                        }
                    }
                    return;
                }
                if (!TextUtils.isEmpty(sharedInstance.groupCall.b.title)) {
                    this.d.b(sharedInstance.groupCall.b.title, false);
                    return;
                }
                if (m02Var == null || m02Var.f() == null || m02Var.f().id != sharedInstance.getChat().id) {
                    this.d.b(sharedInstance.getChat().title, false);
                    return;
                }
                TLRPC.Chat f = m02Var.f();
                if (VoIPService.hasRtmpStream()) {
                    this.d.b(qf6.M0(2131743083, null), false);
                    return;
                }
                boolean W = oe2.W(f);
                ms4 ms4Var = this.d;
                if (W) {
                    ms4Var.b(qf6.M0(2131743083, null), false);
                } else {
                    ms4Var.b(qf6.M0(2131742942, null), false);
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
            stb stbVar = this.q0;
            if (z2 || Math.abs(A - W0[i]) >= 0.05f) {
                p7 p7Var = p7VarArr[i];
                int i2 = wtb.E8;
                p7Var.a(wtb.v0(i2, stbVar), wtb.v0(i2, stbVar));
            } else {
                p7 p7Var2 = p7VarArr[i];
                int i3 = wtb.Hi;
                p7Var2.a(wtb.v0(i3, stbVar), wtb.v0(i3, stbVar));
            }
            i++;
        }
    }

    public final void r(int i) {
        ms4 ms4Var;
        ms4 ms4Var2;
        ms4 ms4Var3;
        ms4 ms4Var4;
        if (this.U == i) {
            return;
        }
        b();
        int i2 = this.U;
        dc1 dc1Var = this.a;
        int i3 = 0;
        if (i2 == 3 || i2 == 1) {
            q E0 = wtb.E0();
            ArrayList arrayList = E0.l;
            arrayList.remove(this);
            if (arrayList.isEmpty()) {
                E0.d = E0.b;
                E0.b = null;
                E0.c = null;
            }
            if (dc1Var.u) {
                dc1Var.u = false;
                zi2.d().g(dc1Var.F);
            }
            if (VoIPService.getSharedInstance() != null) {
                VoIPService.getSharedInstance().unregisterStateListener(this);
            }
            hg9 hg9Var = this.U0;
            if (hg9Var != null) {
                hg9Var.h(null, true);
            }
        }
        this.U = i;
        this.r.setWillNotDraw(i != 4);
        if (i != 4) {
            this.h0 = false;
        }
        hd0 hd0Var = this.b0;
        if (hd0Var != null) {
            hd0Var.setStyle(this.U);
            this.b0.setLayoutParams(sye.e(es7.s1, getStyleHeight(), 51));
        }
        this.r.setLayoutParams(sye.d(-1, getStyleHeight(), 51, 0.0f, 0.0f, 0.0f, 0.0f));
        float f = this.S;
        if (f > 0.0f && f != pl.N(getStyleHeight())) {
            setTopPadding(pl.N(getStyleHeight()));
        }
        stb stbVar = this.q0;
        if (i != 6) {
            if (i == 5) {
                this.w.setBackground(wtb.L0(false));
                this.r.setBackgroundColor(0);
                this.r.setTag(Integer.valueOf(wtb.v7));
                int i4 = 0;
                while (true) {
                    ms4Var4 = this.d;
                    if (i4 >= 2) {
                        break;
                    }
                    TextView textView = i4 == 0 ? ms4Var4.getTextView() : ms4Var4.getNextTextView();
                    if (textView != null) {
                        textView.setGravity(19);
                        uub.X(textView, wtb.u7, stbVar);
                        textView.setTypeface(Typeface.DEFAULT);
                        textView.setTextSize(1, 15.0f);
                    }
                    i4++;
                }
                ms4Var4.setTag(Integer.valueOf(wtb.u7));
                this.e.setVisibility(8);
                this.M.setVisibility(8);
                this.F.setVisibility(8);
                this.b.setVisibility(8);
                this.y.setVisibility(8);
                this.b0.setVisibility(8);
                this.x.setVisibility(0);
                this.x.d();
                this.F.setContentDescription(qf6.M0(2131754896, null));
                r7 r7Var = this.G;
                if (r7Var != null) {
                    r7Var.setVisibility(8);
                    this.G.setTag(null);
                }
                this.d.setLayoutParams(sye.d(-1, 36.0f, 51, 35.0f, 0.0f, 36.0f, 0.0f));
                return;
            }
            if (i == 0 || i == 2) {
                this.w.setBackground(wtb.L0(false));
                this.r.setBackgroundColor(0);
                this.r.setTag(Integer.valueOf(wtb.v7));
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
                    ms4Var = this.d;
                    if (i5 >= 2) {
                        break;
                    }
                    TextView textView2 = i5 == 0 ? ms4Var.getTextView() : ms4Var.getNextTextView();
                    if (textView2 != null) {
                        textView2.setGravity(19);
                        uub.X(textView2, wtb.u7, stbVar);
                        textView2.setTypeface(Typeface.DEFAULT);
                        textView2.setTextSize(1, 15.0f);
                    }
                    i5++;
                }
                ms4Var.setTag(Integer.valueOf(wtb.u7));
                ImageView imageView = this.b;
                if (i == 6) {
                    imageView.setLayoutParams(sye.d(36, 36.0f, 51, 8.0f, 0.0f, 0.0f, 0.0f));
                    this.d.setLayoutParams(sye.d(-1, 36.0f, 51, 51.0f, 0.0f, 36.0f, 0.0f));
                    this.F.setVisibility(8);
                    return;
                } else {
                    if (i != 0) {
                        imageView.setLayoutParams(sye.d(36, 36.0f, 51, 8.0f, 0.0f, 0.0f, 0.0f));
                        this.d.setLayoutParams(sye.d(-1, 36.0f, 51, 51.0f, 0.0f, 36.0f, 0.0f));
                        this.F.setContentDescription(qf6.M0(2131754750, null));
                        return;
                    }
                    imageView.setLayoutParams(sye.d(36, 36.0f, 51, 3.0f, 0.0f, 0.0f, 0.0f));
                    this.d.setLayoutParams(sye.d(-1, 36.0f, 51, 37.0f, 0.0f, 36.0f, 0.0f));
                    h();
                    r7 r7Var2 = this.G;
                    if (r7Var2 != null) {
                        r7Var2.setVisibility(0);
                        this.G.setTag(1);
                    }
                    this.F.setContentDescription(qf6.M0(2131754896, null));
                    return;
                }
            }
            if (i == 4) {
                this.w.setBackground(wtb.L0(false));
                this.r.setBackgroundColor(0);
                this.r.setTag(Integer.valueOf(wtb.v7));
                this.y.setVisibility(8);
                this.e.setVisibility(0);
                int i6 = 0;
                while (true) {
                    ms4Var3 = this.d;
                    if (i6 >= 2) {
                        break;
                    }
                    TextView textView3 = i6 == 0 ? ms4Var3.getTextView() : ms4Var3.getNextTextView();
                    if (textView3 != null) {
                        textView3.setGravity(51);
                        uub.X(textView3, wtb.t7, stbVar);
                        textView3.setTypeface(pl.o());
                        textView3.setTextSize(1, 15.0f);
                    }
                    i6++;
                }
                ms4Var3.setTag(Integer.valueOf(wtb.t7));
                this.d.setPadding(0, 0, this.N, 0);
                this.x.setVisibility(8);
                this.x.i();
                m02 m02Var = this.n;
                this.b0.setVisibility(!((m02Var == null || m02Var.getGroupCall() == null || m02Var.getGroupCall().b == null || !m02Var.getGroupCall().b.rtmp_stream) ? false : true) ? 0 : 8);
                if (this.b0.getVisibility() != 8) {
                    o(false);
                } else {
                    this.d.setTranslationX(-pl.M(36.0f));
                    this.e.setTranslationX(-pl.M(36.0f));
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
                this.E.L(z ? 15 : 29);
                l79 l79Var = this.E;
                l79Var.J(l79Var.f - 1, false, true);
                this.y.invalidate();
                this.r.setBackground(null);
                this.r.setBackgroundColor(0);
                this.x.setVisibility(8);
                this.x.i();
                ArrayList arrayList2 = wtb.E0().l;
                if (!arrayList2.contains(this)) {
                    arrayList2.add(this);
                }
                if (!dc1Var.u) {
                    dc1Var.u = true;
                    dc1Var.t = SystemClock.elapsedRealtime();
                    zi2.d().a(60, dc1Var.F);
                }
                invalidate();
                int i7 = 0;
                while (true) {
                    ms4Var2 = this.d;
                    if (i7 >= 2) {
                        break;
                    }
                    TextView textView4 = i7 == 0 ? ms4Var2.getTextView() : ms4Var2.getNextTextView();
                    if (textView4 != null) {
                        textView4.setGravity(19);
                        uub.X(textView4, wtb.A7, stbVar);
                        textView4.setTypeface(pl.o());
                        textView4.setTextSize(1, 14.0f);
                    }
                    i7++;
                }
                ms4Var2.setTag(Integer.valueOf(wtb.A7));
                this.F.setVisibility(8);
                this.b.setVisibility(8);
                this.e.setVisibility(8);
                this.M.setVisibility(8);
                this.d.setLayoutParams(sye.d(-2, -2.0f, 17, 0.0f, 0.0f, 0.0f, 0.0f));
                this.d.setPadding(pl.M(88.0f), 0, pl.M(88.0f) + this.N, 0);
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
        this.w.setBackground(wtb.L0(false));
        this.r.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{wtb.v0(wtb.el, stbVar), wtb.v0(wtb.fl, stbVar)}));
        this.r.setTag(null);
        this.e.setVisibility(8);
        this.M.setVisibility(8);
        this.F.setVisibility(8);
        this.b.setVisibility(8);
        this.y.setVisibility(8);
        this.x.setVisibility(8);
        this.x.i();
        this.b0.setVisibility(8);
        this.d.setTag(Integer.valueOf(wtb.A7));
        while (true) {
            ms4 ms4Var5 = this.d;
            if (i3 >= 2) {
                ms4Var5.setLayoutParams(sye.d(-2, -2.0f, 17, 0.0f, -1.0f, 0.0f, 0.0f));
                return;
            }
            TextView textView5 = i3 == 0 ? ms4Var5.getTextView() : ms4Var5.getNextTextView();
            if (textView5 != null) {
                textView5.setGravity(19);
                uub.X(textView5, wtb.A7, stbVar);
                textView5.setTypeface(pl.o());
                textView5.setTextSize(1, 15.0f);
            }
            i3++;
        }
    }

    public void setDelegate(qs4 qs4Var) {
        this.p0 = qs4Var;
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
        o79 o79Var = this.x;
        if (o79Var != null) {
            o79Var.setTranslationX(f);
        }
        ms4 ms4Var = this.d;
        if (ms4Var != null) {
            ms4Var.setTranslationX(f);
        }
        ms4 ms4Var2 = this.e;
        if (ms4Var2 != null) {
            ms4Var2.setTranslationX(f);
        }
        hd0 hd0Var = this.b0;
        if (hd0Var != null) {
            hd0Var.setTranslationX(f);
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

    @Override // ptb
    public final void updateColors() {
        zdc[] zdcVarArr;
        dc1 dc1Var = this.a;
        int i = dc1Var.A;
        if (i >= 0) {
            dc1Var.E = 1.0f;
            dc1Var.a(dc1.e(i));
        }
        int i2 = !i(MediaController.z().A(this.W), 1.0f) ? wtb.Hi : wtb.x7;
        stb stbVar = this.q0;
        int v0 = wtb.v0(i2, stbVar);
        rua ruaVar = this.H;
        if (ruaVar != null) {
            ruaVar.a.u(v0);
            Paint paint = ruaVar.b;
            if (paint != null) {
                paint.setColor(v0);
            }
        }
        r7 r7Var = this.G;
        if (r7Var != null) {
            Drawable background = r7Var.getBackground();
            if (background == null || background != this.E0) {
                r7 r7Var2 = this.G;
                fg0 f0 = wtb.f0(436207615 & v0, 1, pl.M(14.0f));
                this.E0 = f0;
                r7Var2.setBackground(f0);
                this.J0 = v0;
            } else if (v0 != this.J0) {
                this.J0 = v0;
                wtb.F1(background, v0 & 436207615, true);
            }
        }
        if (this.b != null) {
            int v02 = wtb.v0(wtb.w7, stbVar);
            if (this.F0 == null || v02 != this.H0) {
                ImageView imageView = this.b;
                this.H0 = v02;
                PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(v02, PorterDuff.Mode.MULTIPLY);
                this.F0 = porterDuffColorFilter;
                imageView.setColorFilter(porterDuffColorFilter);
            }
        }
        if (this.F != null) {
            int v03 = wtb.v0(wtb.x7, stbVar);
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
                ms4 ms4Var = this.e;
                TextView textView = i3 == 0 ? ms4Var.getTextView() : ms4Var.getNextTextView();
                if (textView != null) {
                    textView.setTextColor(wtb.v0(wtb.x7, stbVar));
                }
                i3++;
            }
        }
        ms4 ms4Var2 = this.d;
        if (ms4Var2 != null) {
            Object tag = ms4Var2.getTag();
            if (tag instanceof Integer) {
                int intValue = ((Integer) tag).intValue();
                int i4 = 0;
                while (i4 < 2) {
                    ms4 ms4Var3 = this.d;
                    TextView textView2 = i4 == 0 ? ms4Var3.getTextView() : ms4Var3.getNextTextView();
                    if (textView2 != null) {
                        textView2.setTextColor(wtb.v0(intValue, stbVar));
                        CharSequence text = textView2.getText();
                        if ((text instanceof Spanned) && (zdcVarArr = (zdc[]) ((Spanned) text).getSpans(0, text.length(), zdc.class)) != null) {
                            for (zdc zdcVar : zdcVarArr) {
                                zdcVar.b = wtb.v0(wtb.t7, stbVar);
                            }
                        }
                    }
                    i4++;
                }
            }
        }
    }

    @Override // ptb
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

    public FragmentContextView(Context context, sl3 sl3Var, boolean z) {
        this(context, sl3Var, null, z, null);
    }
}

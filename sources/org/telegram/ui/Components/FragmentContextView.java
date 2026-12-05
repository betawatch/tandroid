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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public class FragmentContextView extends FrameLayout implements nt7, VoIPService.StateListener, GroupCallMessagesController.CallMessageListener, evb {
    public static final float[] W0 = {0.5f, 1.0f, 1.2f, 1.5f, 1.7f, 2.0f};
    public boolean A0;
    public ok5 B0;
    public ViewGroup C0;
    public long D0;
    public u89 E;
    public fg0 E0;
    public ImageView F;
    public PorterDuffColorFilter F0;
    public s7 G;
    public PorterDuffColorFilter G0;
    public ewa H;
    public int H0;
    public w7 I;
    public int I0;
    public final q7[] J;
    public int J0;
    public FrameLayout K;
    public final ot7[] K0;
    public ImageView L;
    public ofa L0;
    public dy0 M;
    public float M0;
    public int N;
    public float N0;
    public gf1 O;
    public boolean O0;
    public boolean P;
    public boolean P0;
    public int Q;
    public final Paint Q0;
    public e97 R;
    public boolean R0;
    public float S;
    public int S0;
    public boolean T;
    public float T0;
    public int U;
    public final mh9 U0;
    public String V;
    public int V0;
    public boolean W;
    public final dc1 a;
    public boolean a0;
    public ImageView b;
    public hd0 b0;
    public zl8 c;
    public Paint c0;
    public us4 d;
    public LinearGradient d0;
    public us4 e;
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
    public final ss4 m0;
    public final l02 n;
    public final int n0;
    public final boolean o0;
    public ys4 p0;
    public final hvb q0;
    public ts4 r;
    public boolean r0;
    public b6 s;
    public int s0;
    public final hw3 t0;
    public final co u0;
    public final co v0;
    public View w;
    public boolean w0;
    public x89 x;
    public boolean x0;
    public ws4 y;
    public boolean y0;
    public boolean z0;

    /* JADX WARN: Multi-variable type inference failed */
    public FragmentContextView(Context context, org.telegram.ui.ActionBar.e eVar, FrameLayout frameLayout, boolean z, hvb hvbVar) {
        super(context);
        this.a = new dc1();
        this.J = new q7[6];
        this.Q = -1;
        this.U = -1;
        this.a0 = true;
        this.j0 = new un(false, true, true);
        this.m0 = new ss4(this);
        this.n0 = nic.t0;
        this.s0 = -1;
        this.t0 = new hw3(this, (byte) 9);
        this.u0 = new co((int[]) null);
        this.v0 = new co(new int[]{rt7.C});
        this.K0 = new ot7[4];
        this.Q0 = new Paint(1);
        this.S0 = 0;
        this.U0 = new mh9(new ns4(this), j63.h, 450L);
        this.V0 = 0;
        this.q0 = hvbVar;
        this.h = eVar;
        if (eVar instanceof l02) {
            this.n = (l02) eVar;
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
        hvb hvbVar = this.q0;
        return i == 4 ? lvb.v0(lvb.t7, hvbVar) : (i == 1 || i == 3) ? lvb.v0(lvb.A7, hvbVar) : lvb.v0(lvb.u7, hvbVar);
    }

    public static boolean i(float f, float f2) {
        return Math.abs(f - f2) < 0.05f;
    }

    public static boolean j() {
        e97 e97Var = MediaController.z().v0;
        return e97Var != null && e97.R4(e97Var.k);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0127  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(boolean z) {
        boolean z2;
        boolean z3;
        le2 groupCall;
        le2 le2Var;
        int i;
        int i2;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (this.T && this.U == 5 && (sharedInstance == null || sharedInstance.isHangingUp())) {
            return;
        }
        org.telegram.ui.ActionBar.e eVar = this.h;
        View fragmentView = eVar.getFragmentView();
        boolean z4 = (z || fragmentView == null || (fragmentView.getParent() != null && ((View) fragmentView.getParent()).getVisibility() == 0)) ? z : true;
        boolean d = ue5.d();
        l02 l02Var = this.n;
        if (d) {
            z2 = false;
        } else {
            z2 = (nd5.p5 || !this.a0 || sharedInstance == null || sharedInstance.isHangingUp()) ? false : true;
            if (sharedInstance != null && (le2Var = sharedInstance.groupCall) != null && (le2Var.b instanceof TLRPC.TL_groupCallDiscarded)) {
                z2 = false;
            }
            if (j() || nd5.p5 || !this.a0 || z2 || l02Var == null || (groupCall = l02Var.getGroupCall()) == null || !groupCall.A()) {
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
                            this.f.setInterpolator(j63.f);
                            this.f.addListener(new rs4(this, b));
                            this.f.start();
                        }
                    } else if (z5 && ((i = this.U) == -1 || i == 4 || i == 3 || i == 1)) {
                        this.T = false;
                        setVisibility(8);
                    }
                    if (!z4 || l02Var == null || !l02Var.L() || ue5.d()) {
                        return;
                    }
                    zt2.u(null, 2131748898, c41.b0(eVar), R.raw.linkbroken, 36);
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
                    this.f.setInterpolator(j63.f);
                    this.f.addListener(new rs4(this, (byte) 9));
                    this.f.start();
                    return;
                }
                if (z3) {
                    boolean z6 = i4 == 4 && this.T;
                    r(4);
                    le2 groupCall2 = l02Var.getGroupCall();
                    TLRPC.Chat f = l02Var.f();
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
                        ag6.M0(2131743033, null);
                        TLRPC.GroupCall groupCall3 = groupCall2.b;
                        this.i0 = groupCall3 != null && groupCall3.schedule_start_subscribed;
                        this.M.setVisibility(8);
                        if (TextUtils.isEmpty(groupCall2.b.title)) {
                            boolean W = ne2.W(f);
                            us4 us4Var = this.d;
                            if (W) {
                                us4Var.b(ag6.M0(2131743054, null), false);
                            } else {
                                us4Var.b(ag6.M0(2131742933, null), false);
                            }
                        } else {
                            this.d.b(groupCall2.b.title, false);
                        }
                        this.e.b(ag6.W(4, groupCall2.b.schedule_date, true), false);
                        if (!this.l0) {
                            this.l0 = true;
                            this.m0.run();
                        }
                    } else {
                        this.h0 = false;
                        this.M.setVisibility(0);
                        this.M.setText(ag6.M0(2131743035, null));
                        if (!TextUtils.isEmpty(groupCall2.b.title)) {
                            this.d.b(groupCall2.b.title, false);
                        } else if (groupCall2.b.rtmp_stream) {
                            this.d.b(ag6.M0(2131743040, null), false);
                        } else {
                            boolean W2 = ne2.W(f);
                            us4 us4Var2 = this.d;
                            if (W2) {
                                us4Var2.b(ag6.M0(2131743040, null), false);
                            } else {
                                us4Var2.b(ag6.M0(2131742899, null), false);
                            }
                        }
                        TLRPC.GroupCall groupCall4 = groupCall2.b;
                        int i5 = groupCall4.participants_count;
                        us4 us4Var3 = this.e;
                        boolean z7 = groupCall4.rtmp_stream;
                        if (i5 == 0) {
                            us4Var3.b(ag6.M0(z7 ? 2131743128 : 2131748357, null), false);
                        } else {
                            us4Var3.b(ag6.G(i5, z7 ? "ViewersWatching" : "Participants", new Object[0]), false);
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
                    this.f.setInterpolator(j63.f);
                    this.f.addListener(new rs4(this, (byte) 10));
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
        ts4 ts4Var = new ts4(this, context);
        this.r = ts4Var;
        this.k0 = new u51(ts4Var);
        int i = pl.q.x;
        un unVar = this.j0;
        unVar.N = i;
        unVar.B = 0.4f;
        unVar.setCallback(ts4Var);
        unVar.u(-1);
        unVar.w(pl.M(14.0f));
        unVar.x(pl.o());
        addView(this.r, j0f.d(-1, 36.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        View view = new View(context);
        this.w = view;
        this.r.addView(view, j0f.c(-1.0f, -1));
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        ImageView imageView2 = this.b;
        int i2 = lvb.w7;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        hvb hvbVar = this.q0;
        jwb.s(imageView2, i2, hvbVar, mode);
        ImageView imageView3 = this.b;
        zl8 zl8Var = new zl8(16);
        this.c = zl8Var;
        imageView3.setImageDrawable(zl8Var);
        final byte b = 1;
        this.b.setBackground(lvb.f0(lvb.v0(i2, hvbVar) & 436207615, 1, pl.M(14.0f)));
        addView(this.b, j0f.e(36, 36, 51));
        final byte b2 = 2;
        this.b.setOnClickListener(new View.OnClickListener(this) { // from class: os4
            public final /* synthetic */ FragmentContextView b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                le2 groupCall;
                int i3;
                long j;
                TL_stories.StoryItem t;
                byte b3 = b2;
                boolean z = false;
                FragmentContextView fragmentContextView = this.b;
                switch (b3) {
                    case 0:
                        float[] fArr = FragmentContextView.W0;
                        l02 l02Var = fragmentContextView.n;
                        hvb hvbVar2 = fragmentContextView.q0;
                        e eVar = fragmentContextView.h;
                        if (fragmentContextView.U == 2) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, hvbVar2, eVar.getParentActivity());
                            String M0 = ag6.M0(2131744433, null);
                            qd qdVar = alertDialog$Builder.a;
                            qdVar.S = M0;
                            if (eVar instanceof rl3) {
                                qdVar.U = ag6.M0(2131744435, null);
                            } else {
                                TLRPC.Chat f = l02Var.f();
                                TLRPC.User h = l02Var.h();
                                if (f != null) {
                                    qdVar.U = pl.U2(ag6.a0("StopLiveLocationAlertToGroupText", null, 2131744434, f.title));
                                } else if (h != null) {
                                    qdVar.U = pl.U2(ag6.a0("StopLiveLocationAlertToUserText", null, 2131744432, bjc.k(h, true)));
                                } else {
                                    qdVar.U = ag6.M0(2131754105, null);
                                }
                            }
                            alertDialog$Builder.j(ag6.M0(2131744439, null), new ns4(fragmentContextView));
                            alertDialog$Builder.g(ag6.M0(2131752562, null), null);
                            alertDialog$Builder.o();
                            TextView textView = (TextView) qdVar.c(-1);
                            if (textView != null) {
                                jwb.X(textView, lvb.q7, hvbVar2);
                                break;
                            }
                        } else {
                            MediaController.z().m(true, true, false, false);
                            break;
                        }
                        break;
                    case 1:
                        float[] fArr2 = FragmentContextView.W0;
                        l02 l02Var2 = fragmentContextView.n;
                        hvb hvbVar3 = fragmentContextView.q0;
                        e eVar2 = fragmentContextView.h;
                        int i4 = fragmentContextView.U;
                        if (i4 == 6) {
                            ie6 ie6Var = ie6.N;
                            if (ie6Var != null) {
                                long j2 = ie6Var.b;
                                int i5 = ie6Var.e;
                                if (i5 != nic.t0) {
                                    LaunchActivity launchActivity = LaunchActivity.H1;
                                    if (launchActivity != null) {
                                        launchActivity.N0(i5);
                                    }
                                }
                                e S = LaunchActivity.S();
                                if (S != null && (t = kh7.s1(i5).O1().t(ie6Var.c, j2)) != null) {
                                    t.dialogId = j2;
                                    S.getOrCreateStoryViewer(i5).E(i5, fragmentContextView.getContext(), t, null);
                                    break;
                                }
                            }
                        } else if (i4 == 0) {
                            e97 e97Var = MediaController.z().v0;
                            if (eVar2 != null && e97Var != null) {
                                if (e97Var.J3()) {
                                    Activity X = pl.X(fragmentContextView.getContext());
                                    if (X instanceof LaunchActivity) {
                                        new g30(X, hvbVar3).show();
                                        break;
                                    } else if (pl.E1(LaunchActivity.H1)) {
                                        new g30(LaunchActivity.H1, hvbVar3).show();
                                        break;
                                    }
                                } else if (e97.B0(e97Var.k) == (l02Var2 != null ? l02Var2.a() : 0L)) {
                                    fragmentContextView.n.k(e97Var.f1(), 0, false, 0, true, 0);
                                    break;
                                } else {
                                    long B0 = e97.B0(e97Var.k);
                                    Bundle bundle = new Bundle();
                                    if (uh3.B(B0)) {
                                        bundle.putInt("enc_id", (int) (B0 & 4294967295L));
                                    } else if (uh3.D(B0)) {
                                        bundle.putLong("user_id", B0);
                                    } else {
                                        bundle.putLong("chat_id", -B0);
                                    }
                                    bundle.putInt("message_id", e97Var.f1());
                                    eVar2.presentFragment(new bw1(bundle), eVar2 instanceof bw1);
                                    break;
                                }
                            }
                        } else if (i4 == 1) {
                            fragmentContextView.getContext().startActivity(new Intent(fragmentContextView.getContext(), (Class<?>) LaunchActivity.class).setAction("voip"));
                            break;
                        } else if (i4 == 2) {
                            int i6 = nic.t0;
                            if (l02Var2 != null) {
                                j = l02Var2.a();
                                i3 = eVar2.getCurrentAccount();
                            } else {
                                if (uh6.g() == 1) {
                                    for (int i7 = 0; i7 < 4; i7++) {
                                        if (!uh6.f(i7).J.isEmpty()) {
                                            th6 th6Var = (th6) uh6.f(i7).J.get(0);
                                            j = th6Var.a;
                                            i3 = th6Var.h.K1;
                                        }
                                    }
                                }
                                i3 = i6;
                                j = 0;
                            }
                            if (j != 0) {
                                fragmentContextView.k(uh6.f(i3).h(j));
                                break;
                            } else {
                                eVar2.showDialog(new ara(fragmentContextView.getContext(), new ns4(fragmentContextView), hvbVar3));
                                break;
                            }
                        } else if (i4 != 3) {
                            if (i4 != 4) {
                                if (i4 == 5) {
                                    bw1 bw1Var = (bw1) eVar2;
                                    if (eVar2.getSendMessagesHelper().A(bw1Var.a()) != null) {
                                        gt5 gt5Var = new gt5(fragmentContextView.getContext(), null, bw1Var, hvbVar3);
                                        gt5Var.G0 = new o1(fragmentContextView, (byte) 22);
                                        eVar2.showDialog(gt5Var);
                                        fragmentContextView.c(false);
                                        break;
                                    }
                                }
                            } else if (eVar2.getParentActivity() != null && (groupCall = l02Var2.getGroupCall()) != null) {
                                TLRPC.Chat M02 = eVar2.getMessagesController().M0(Long.valueOf(groupCall.c));
                                TLRPC.GroupCall groupCall2 = groupCall.b;
                                if (groupCall2 != null && !groupCall2.rtmp_stream) {
                                    z = true;
                                }
                                psc.l(M02, null, false, Boolean.valueOf(z), eVar2.getParentActivity(), eVar2, eVar2.getAccountInstance());
                                break;
                            }
                        } else if (VoIPService.getSharedInstance() != null && (fragmentContextView.getContext() instanceof LaunchActivity)) {
                            nd5.N0((LaunchActivity) fragmentContextView.getContext(), k5.a(VoIPService.getSharedInstance().getAccount()), null, null, false, null);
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
                                le2 le2Var = sharedInstance.groupCall;
                                TLRPC.Chat chat = sharedInstance.getChat();
                                TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) le2Var.d.f(sharedInstance.getSelfId());
                                if (groupCallParticipant != null && !groupCallParticipant.can_self_unmute && groupCallParticipant.muted && !ne2.w(14, chat)) {
                                }
                            }
                            boolean z2 = !sharedInstance.isMicMute();
                            fragmentContextView.P = z2;
                            sharedInstance.setMicMute(z2, false, true);
                            if (fragmentContextView.E.L(fragmentContextView.P ? 15 : 29)) {
                                boolean z3 = fragmentContextView.P;
                                u89 u89Var = fragmentContextView.E;
                                if (z3) {
                                    u89Var.I(0);
                                } else {
                                    u89Var.I(14);
                                }
                            }
                            fragmentContextView.y.d();
                            lvb.E0().c(true);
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
        x89 x89Var = new x89(context);
        this.x = x89Var;
        x89Var.setScaleType(scaleType);
        this.x.setAutoRepeat(true);
        this.x.f(R.raw.import_progress, 30, 30, null);
        jwb.B(this.x, lvb.K(pl.M(22.0f), lvb.v0(i2, hvbVar)), jwb.M(i2), hvbVar);
        addView(this.x, j0f.d(22, 22.0f, 51, 7.0f, 7.0f, 0.0f, 0.0f));
        final byte b3 = 0;
        us4 us4Var = new us4(this, context, context, b3);
        this.d = us4Var;
        addView(us4Var, j0f.d(-1, 36.0f, 51, 35.0f, 0.0f, 36.0f, 0.0f));
        us4 us4Var2 = new us4(this, context, context, b);
        this.e = us4Var2;
        addView(us4Var2, j0f.d(-1, 36.0f, 51, 35.0f, 10.0f, 36.0f, 0.0f));
        gf1 gf1Var = new gf1();
        this.O = gf1Var;
        gf1Var.g = 1.0f;
        gf1Var.j = false;
        final byte b4 = 3;
        dy0 dy0Var = new dy0((byte) 3, context, this);
        this.M = dy0Var;
        dy0Var.setText(ag6.M0(2131743035, null));
        jwb.X(this.M, lvb.Ji, hvbVar);
        dy0 dy0Var2 = this.M;
        int M = pl.M(16.0f);
        int i3 = lvb.Fi;
        int v0 = lvb.v0(i3, hvbVar);
        int i4 = lvb.Hi;
        int v02 = lvb.v0(i4, hvbVar);
        jwb.R(dy0Var2, lvb.i0(M, M, M, M, v0, v02, v02), jwb.M(i3), jwb.M(i4), hvbVar);
        this.M.setTextSize(1, 14.0f);
        this.M.setTypeface(pl.o());
        this.M.setGravity(17);
        this.M.setPadding(pl.M(14.0f), 0, pl.M(14.0f), 0);
        addView(this.M, j0f.d(-2, 28.0f, 53, 0.0f, 10.0f, 14.0f, 0.0f));
        this.M.setOnClickListener(new View.OnClickListener(this) { // from class: os4
            public final /* synthetic */ FragmentContextView b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                le2 groupCall;
                int i32;
                long j;
                TL_stories.StoryItem t;
                byte b32 = b4;
                boolean z = false;
                FragmentContextView fragmentContextView = this.b;
                switch (b32) {
                    case 0:
                        float[] fArr = FragmentContextView.W0;
                        l02 l02Var = fragmentContextView.n;
                        hvb hvbVar2 = fragmentContextView.q0;
                        e eVar = fragmentContextView.h;
                        if (fragmentContextView.U == 2) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, hvbVar2, eVar.getParentActivity());
                            String M0 = ag6.M0(2131744433, null);
                            qd qdVar = alertDialog$Builder.a;
                            qdVar.S = M0;
                            if (eVar instanceof rl3) {
                                qdVar.U = ag6.M0(2131744435, null);
                            } else {
                                TLRPC.Chat f = l02Var.f();
                                TLRPC.User h = l02Var.h();
                                if (f != null) {
                                    qdVar.U = pl.U2(ag6.a0("StopLiveLocationAlertToGroupText", null, 2131744434, f.title));
                                } else if (h != null) {
                                    qdVar.U = pl.U2(ag6.a0("StopLiveLocationAlertToUserText", null, 2131744432, bjc.k(h, true)));
                                } else {
                                    qdVar.U = ag6.M0(2131754105, null);
                                }
                            }
                            alertDialog$Builder.j(ag6.M0(2131744439, null), new ns4(fragmentContextView));
                            alertDialog$Builder.g(ag6.M0(2131752562, null), null);
                            alertDialog$Builder.o();
                            TextView textView = (TextView) qdVar.c(-1);
                            if (textView != null) {
                                jwb.X(textView, lvb.q7, hvbVar2);
                                break;
                            }
                        } else {
                            MediaController.z().m(true, true, false, false);
                            break;
                        }
                        break;
                    case 1:
                        float[] fArr2 = FragmentContextView.W0;
                        l02 l02Var2 = fragmentContextView.n;
                        hvb hvbVar3 = fragmentContextView.q0;
                        e eVar2 = fragmentContextView.h;
                        int i42 = fragmentContextView.U;
                        if (i42 == 6) {
                            ie6 ie6Var = ie6.N;
                            if (ie6Var != null) {
                                long j2 = ie6Var.b;
                                int i5 = ie6Var.e;
                                if (i5 != nic.t0) {
                                    LaunchActivity launchActivity = LaunchActivity.H1;
                                    if (launchActivity != null) {
                                        launchActivity.N0(i5);
                                    }
                                }
                                e S = LaunchActivity.S();
                                if (S != null && (t = kh7.s1(i5).O1().t(ie6Var.c, j2)) != null) {
                                    t.dialogId = j2;
                                    S.getOrCreateStoryViewer(i5).E(i5, fragmentContextView.getContext(), t, null);
                                    break;
                                }
                            }
                        } else if (i42 == 0) {
                            e97 e97Var = MediaController.z().v0;
                            if (eVar2 != null && e97Var != null) {
                                if (e97Var.J3()) {
                                    Activity X = pl.X(fragmentContextView.getContext());
                                    if (X instanceof LaunchActivity) {
                                        new g30(X, hvbVar3).show();
                                        break;
                                    } else if (pl.E1(LaunchActivity.H1)) {
                                        new g30(LaunchActivity.H1, hvbVar3).show();
                                        break;
                                    }
                                } else if (e97.B0(e97Var.k) == (l02Var2 != null ? l02Var2.a() : 0L)) {
                                    fragmentContextView.n.k(e97Var.f1(), 0, false, 0, true, 0);
                                    break;
                                } else {
                                    long B0 = e97.B0(e97Var.k);
                                    Bundle bundle = new Bundle();
                                    if (uh3.B(B0)) {
                                        bundle.putInt("enc_id", (int) (B0 & 4294967295L));
                                    } else if (uh3.D(B0)) {
                                        bundle.putLong("user_id", B0);
                                    } else {
                                        bundle.putLong("chat_id", -B0);
                                    }
                                    bundle.putInt("message_id", e97Var.f1());
                                    eVar2.presentFragment(new bw1(bundle), eVar2 instanceof bw1);
                                    break;
                                }
                            }
                        } else if (i42 == 1) {
                            fragmentContextView.getContext().startActivity(new Intent(fragmentContextView.getContext(), (Class<?>) LaunchActivity.class).setAction("voip"));
                            break;
                        } else if (i42 == 2) {
                            int i6 = nic.t0;
                            if (l02Var2 != null) {
                                j = l02Var2.a();
                                i32 = eVar2.getCurrentAccount();
                            } else {
                                if (uh6.g() == 1) {
                                    for (int i7 = 0; i7 < 4; i7++) {
                                        if (!uh6.f(i7).J.isEmpty()) {
                                            th6 th6Var = (th6) uh6.f(i7).J.get(0);
                                            j = th6Var.a;
                                            i32 = th6Var.h.K1;
                                        }
                                    }
                                }
                                i32 = i6;
                                j = 0;
                            }
                            if (j != 0) {
                                fragmentContextView.k(uh6.f(i32).h(j));
                                break;
                            } else {
                                eVar2.showDialog(new ara(fragmentContextView.getContext(), new ns4(fragmentContextView), hvbVar3));
                                break;
                            }
                        } else if (i42 != 3) {
                            if (i42 != 4) {
                                if (i42 == 5) {
                                    bw1 bw1Var = (bw1) eVar2;
                                    if (eVar2.getSendMessagesHelper().A(bw1Var.a()) != null) {
                                        gt5 gt5Var = new gt5(fragmentContextView.getContext(), null, bw1Var, hvbVar3);
                                        gt5Var.G0 = new o1(fragmentContextView, (byte) 22);
                                        eVar2.showDialog(gt5Var);
                                        fragmentContextView.c(false);
                                        break;
                                    }
                                }
                            } else if (eVar2.getParentActivity() != null && (groupCall = l02Var2.getGroupCall()) != null) {
                                TLRPC.Chat M02 = eVar2.getMessagesController().M0(Long.valueOf(groupCall.c));
                                TLRPC.GroupCall groupCall2 = groupCall.b;
                                if (groupCall2 != null && !groupCall2.rtmp_stream) {
                                    z = true;
                                }
                                psc.l(M02, null, false, Boolean.valueOf(z), eVar2.getParentActivity(), eVar2, eVar2.getAccountInstance());
                                break;
                            }
                        } else if (VoIPService.getSharedInstance() != null && (fragmentContextView.getContext() instanceof LaunchActivity)) {
                            nd5.N0((LaunchActivity) fragmentContextView.getContext(), k5.a(VoIPService.getSharedInstance().getAccount()), null, null, false, null);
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
                                le2 le2Var = sharedInstance.groupCall;
                                TLRPC.Chat chat = sharedInstance.getChat();
                                TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) le2Var.d.f(sharedInstance.getSelfId());
                                if (groupCallParticipant != null && !groupCallParticipant.can_self_unmute && groupCallParticipant.muted && !ne2.w(14, chat)) {
                                }
                            }
                            boolean z2 = !sharedInstance.isMicMute();
                            fragmentContextView.P = z2;
                            sharedInstance.setMicMute(z2, false, true);
                            if (fragmentContextView.E.L(fragmentContextView.P ? 15 : 29)) {
                                boolean z3 = fragmentContextView.P;
                                u89 u89Var = fragmentContextView.E;
                                if (z3) {
                                    u89Var.I(0);
                                } else {
                                    u89Var.I(14);
                                }
                            }
                            fragmentContextView.y.d();
                            lvb.E0().c(true);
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
        int i5 = lvb.x7;
        jwb.s(imageView5, i5, hvbVar, mode);
        this.K.addView(this.L, j0f.e(20, 20, 17));
        this.K.setBackground(lvb.f0(lvb.v0(i5, hvbVar) & 436207615, 1, pl.M(14.0f)));
        this.K.setContentDescription(ag6.M0(2131743445, null));
        this.K.setOnClickListener(new w10((byte) 7));
        this.K.setVisibility(8);
        addView(this.K, j0f.d(36, 36.0f, 53, 0.0f, 0.0f, 36.0f, 0.0f));
        if (!this.o0) {
            h();
        }
        hd0 hd0Var = new hd0(context, false);
        this.b0 = hd0Var;
        hd0Var.setAvatarsTextSize(pl.M(21.0f));
        this.b0.setDelegate(new qs4(this, (byte) 1));
        this.b0.setVisibility(8);
        addView(this.b0, j0f.e(rt7.s1, 36, 51));
        this.E = new u89(R.raw.voice_muted, pl.M(16.0f), pl.M(20.0f), true, null);
        ws4 ws4Var = new ws4(this, context);
        this.y = ws4Var;
        jwb.s(ws4Var, lvb.A7, hvbVar, PorterDuff.Mode.SRC_IN);
        this.y.setBackground(lvb.f0(lvb.v0(i5, hvbVar) & 436207615, 1, pl.M(14.0f)));
        this.y.setAnimation(this.E);
        this.y.setScaleType(scaleType);
        this.y.setVisibility(8);
        addView(this.y, j0f.d(36, 36.0f, 53, 0.0f, 0.0f, 2.0f, 0.0f));
        final byte b5 = 4;
        this.y.setOnClickListener(new View.OnClickListener(this) { // from class: os4
            public final /* synthetic */ FragmentContextView b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                le2 groupCall;
                int i32;
                long j;
                TL_stories.StoryItem t;
                byte b32 = b5;
                boolean z = false;
                FragmentContextView fragmentContextView = this.b;
                switch (b32) {
                    case 0:
                        float[] fArr = FragmentContextView.W0;
                        l02 l02Var = fragmentContextView.n;
                        hvb hvbVar2 = fragmentContextView.q0;
                        e eVar = fragmentContextView.h;
                        if (fragmentContextView.U == 2) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, hvbVar2, eVar.getParentActivity());
                            String M0 = ag6.M0(2131744433, null);
                            qd qdVar = alertDialog$Builder.a;
                            qdVar.S = M0;
                            if (eVar instanceof rl3) {
                                qdVar.U = ag6.M0(2131744435, null);
                            } else {
                                TLRPC.Chat f = l02Var.f();
                                TLRPC.User h = l02Var.h();
                                if (f != null) {
                                    qdVar.U = pl.U2(ag6.a0("StopLiveLocationAlertToGroupText", null, 2131744434, f.title));
                                } else if (h != null) {
                                    qdVar.U = pl.U2(ag6.a0("StopLiveLocationAlertToUserText", null, 2131744432, bjc.k(h, true)));
                                } else {
                                    qdVar.U = ag6.M0(2131754105, null);
                                }
                            }
                            alertDialog$Builder.j(ag6.M0(2131744439, null), new ns4(fragmentContextView));
                            alertDialog$Builder.g(ag6.M0(2131752562, null), null);
                            alertDialog$Builder.o();
                            TextView textView = (TextView) qdVar.c(-1);
                            if (textView != null) {
                                jwb.X(textView, lvb.q7, hvbVar2);
                                break;
                            }
                        } else {
                            MediaController.z().m(true, true, false, false);
                            break;
                        }
                        break;
                    case 1:
                        float[] fArr2 = FragmentContextView.W0;
                        l02 l02Var2 = fragmentContextView.n;
                        hvb hvbVar3 = fragmentContextView.q0;
                        e eVar2 = fragmentContextView.h;
                        int i42 = fragmentContextView.U;
                        if (i42 == 6) {
                            ie6 ie6Var = ie6.N;
                            if (ie6Var != null) {
                                long j2 = ie6Var.b;
                                int i52 = ie6Var.e;
                                if (i52 != nic.t0) {
                                    LaunchActivity launchActivity = LaunchActivity.H1;
                                    if (launchActivity != null) {
                                        launchActivity.N0(i52);
                                    }
                                }
                                e S = LaunchActivity.S();
                                if (S != null && (t = kh7.s1(i52).O1().t(ie6Var.c, j2)) != null) {
                                    t.dialogId = j2;
                                    S.getOrCreateStoryViewer(i52).E(i52, fragmentContextView.getContext(), t, null);
                                    break;
                                }
                            }
                        } else if (i42 == 0) {
                            e97 e97Var = MediaController.z().v0;
                            if (eVar2 != null && e97Var != null) {
                                if (e97Var.J3()) {
                                    Activity X = pl.X(fragmentContextView.getContext());
                                    if (X instanceof LaunchActivity) {
                                        new g30(X, hvbVar3).show();
                                        break;
                                    } else if (pl.E1(LaunchActivity.H1)) {
                                        new g30(LaunchActivity.H1, hvbVar3).show();
                                        break;
                                    }
                                } else if (e97.B0(e97Var.k) == (l02Var2 != null ? l02Var2.a() : 0L)) {
                                    fragmentContextView.n.k(e97Var.f1(), 0, false, 0, true, 0);
                                    break;
                                } else {
                                    long B0 = e97.B0(e97Var.k);
                                    Bundle bundle = new Bundle();
                                    if (uh3.B(B0)) {
                                        bundle.putInt("enc_id", (int) (B0 & 4294967295L));
                                    } else if (uh3.D(B0)) {
                                        bundle.putLong("user_id", B0);
                                    } else {
                                        bundle.putLong("chat_id", -B0);
                                    }
                                    bundle.putInt("message_id", e97Var.f1());
                                    eVar2.presentFragment(new bw1(bundle), eVar2 instanceof bw1);
                                    break;
                                }
                            }
                        } else if (i42 == 1) {
                            fragmentContextView.getContext().startActivity(new Intent(fragmentContextView.getContext(), (Class<?>) LaunchActivity.class).setAction("voip"));
                            break;
                        } else if (i42 == 2) {
                            int i6 = nic.t0;
                            if (l02Var2 != null) {
                                j = l02Var2.a();
                                i32 = eVar2.getCurrentAccount();
                            } else {
                                if (uh6.g() == 1) {
                                    for (int i7 = 0; i7 < 4; i7++) {
                                        if (!uh6.f(i7).J.isEmpty()) {
                                            th6 th6Var = (th6) uh6.f(i7).J.get(0);
                                            j = th6Var.a;
                                            i32 = th6Var.h.K1;
                                        }
                                    }
                                }
                                i32 = i6;
                                j = 0;
                            }
                            if (j != 0) {
                                fragmentContextView.k(uh6.f(i32).h(j));
                                break;
                            } else {
                                eVar2.showDialog(new ara(fragmentContextView.getContext(), new ns4(fragmentContextView), hvbVar3));
                                break;
                            }
                        } else if (i42 != 3) {
                            if (i42 != 4) {
                                if (i42 == 5) {
                                    bw1 bw1Var = (bw1) eVar2;
                                    if (eVar2.getSendMessagesHelper().A(bw1Var.a()) != null) {
                                        gt5 gt5Var = new gt5(fragmentContextView.getContext(), null, bw1Var, hvbVar3);
                                        gt5Var.G0 = new o1(fragmentContextView, (byte) 22);
                                        eVar2.showDialog(gt5Var);
                                        fragmentContextView.c(false);
                                        break;
                                    }
                                }
                            } else if (eVar2.getParentActivity() != null && (groupCall = l02Var2.getGroupCall()) != null) {
                                TLRPC.Chat M02 = eVar2.getMessagesController().M0(Long.valueOf(groupCall.c));
                                TLRPC.GroupCall groupCall2 = groupCall.b;
                                if (groupCall2 != null && !groupCall2.rtmp_stream) {
                                    z = true;
                                }
                                psc.l(M02, null, false, Boolean.valueOf(z), eVar2.getParentActivity(), eVar2, eVar2.getAccountInstance());
                                break;
                            }
                        } else if (VoIPService.getSharedInstance() != null && (fragmentContextView.getContext() instanceof LaunchActivity)) {
                            nd5.N0((LaunchActivity) fragmentContextView.getContext(), k5.a(VoIPService.getSharedInstance().getAccount()), null, null, false, null);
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
                                le2 le2Var = sharedInstance.groupCall;
                                TLRPC.Chat chat = sharedInstance.getChat();
                                TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) le2Var.d.f(sharedInstance.getSelfId());
                                if (groupCallParticipant != null && !groupCallParticipant.can_self_unmute && groupCallParticipant.muted && !ne2.w(14, chat)) {
                                }
                            }
                            boolean z2 = !sharedInstance.isMicMute();
                            fragmentContextView.P = z2;
                            sharedInstance.setMicMute(z2, false, true);
                            if (fragmentContextView.E.L(fragmentContextView.P ? 15 : 29)) {
                                boolean z3 = fragmentContextView.P;
                                u89 u89Var = fragmentContextView.E;
                                if (z3) {
                                    u89Var.I(0);
                                } else {
                                    u89Var.I(14);
                                }
                            }
                            fragmentContextView.y.d();
                            lvb.E0().c(true);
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
        jwb.s(this.F, i5, hvbVar, mode);
        this.F.setBackground(lvb.f0(lvb.v0(i5, hvbVar) & 436207615, 1, pl.M(14.0f)));
        this.F.setScaleType(scaleType);
        addView(this.F, j0f.d(36, 36.0f, 53, 0.0f, 0.0f, 4.0f, 0.0f));
        this.F.setOnClickListener(new View.OnClickListener(this) { // from class: os4
            public final /* synthetic */ FragmentContextView b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                le2 groupCall;
                int i32;
                long j;
                TL_stories.StoryItem t;
                byte b32 = b3;
                boolean z = false;
                FragmentContextView fragmentContextView = this.b;
                switch (b32) {
                    case 0:
                        float[] fArr = FragmentContextView.W0;
                        l02 l02Var = fragmentContextView.n;
                        hvb hvbVar2 = fragmentContextView.q0;
                        e eVar = fragmentContextView.h;
                        if (fragmentContextView.U == 2) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, hvbVar2, eVar.getParentActivity());
                            String M0 = ag6.M0(2131744433, null);
                            qd qdVar = alertDialog$Builder.a;
                            qdVar.S = M0;
                            if (eVar instanceof rl3) {
                                qdVar.U = ag6.M0(2131744435, null);
                            } else {
                                TLRPC.Chat f = l02Var.f();
                                TLRPC.User h = l02Var.h();
                                if (f != null) {
                                    qdVar.U = pl.U2(ag6.a0("StopLiveLocationAlertToGroupText", null, 2131744434, f.title));
                                } else if (h != null) {
                                    qdVar.U = pl.U2(ag6.a0("StopLiveLocationAlertToUserText", null, 2131744432, bjc.k(h, true)));
                                } else {
                                    qdVar.U = ag6.M0(2131754105, null);
                                }
                            }
                            alertDialog$Builder.j(ag6.M0(2131744439, null), new ns4(fragmentContextView));
                            alertDialog$Builder.g(ag6.M0(2131752562, null), null);
                            alertDialog$Builder.o();
                            TextView textView = (TextView) qdVar.c(-1);
                            if (textView != null) {
                                jwb.X(textView, lvb.q7, hvbVar2);
                                break;
                            }
                        } else {
                            MediaController.z().m(true, true, false, false);
                            break;
                        }
                        break;
                    case 1:
                        float[] fArr2 = FragmentContextView.W0;
                        l02 l02Var2 = fragmentContextView.n;
                        hvb hvbVar3 = fragmentContextView.q0;
                        e eVar2 = fragmentContextView.h;
                        int i42 = fragmentContextView.U;
                        if (i42 == 6) {
                            ie6 ie6Var = ie6.N;
                            if (ie6Var != null) {
                                long j2 = ie6Var.b;
                                int i52 = ie6Var.e;
                                if (i52 != nic.t0) {
                                    LaunchActivity launchActivity = LaunchActivity.H1;
                                    if (launchActivity != null) {
                                        launchActivity.N0(i52);
                                    }
                                }
                                e S = LaunchActivity.S();
                                if (S != null && (t = kh7.s1(i52).O1().t(ie6Var.c, j2)) != null) {
                                    t.dialogId = j2;
                                    S.getOrCreateStoryViewer(i52).E(i52, fragmentContextView.getContext(), t, null);
                                    break;
                                }
                            }
                        } else if (i42 == 0) {
                            e97 e97Var = MediaController.z().v0;
                            if (eVar2 != null && e97Var != null) {
                                if (e97Var.J3()) {
                                    Activity X = pl.X(fragmentContextView.getContext());
                                    if (X instanceof LaunchActivity) {
                                        new g30(X, hvbVar3).show();
                                        break;
                                    } else if (pl.E1(LaunchActivity.H1)) {
                                        new g30(LaunchActivity.H1, hvbVar3).show();
                                        break;
                                    }
                                } else if (e97.B0(e97Var.k) == (l02Var2 != null ? l02Var2.a() : 0L)) {
                                    fragmentContextView.n.k(e97Var.f1(), 0, false, 0, true, 0);
                                    break;
                                } else {
                                    long B0 = e97.B0(e97Var.k);
                                    Bundle bundle = new Bundle();
                                    if (uh3.B(B0)) {
                                        bundle.putInt("enc_id", (int) (B0 & 4294967295L));
                                    } else if (uh3.D(B0)) {
                                        bundle.putLong("user_id", B0);
                                    } else {
                                        bundle.putLong("chat_id", -B0);
                                    }
                                    bundle.putInt("message_id", e97Var.f1());
                                    eVar2.presentFragment(new bw1(bundle), eVar2 instanceof bw1);
                                    break;
                                }
                            }
                        } else if (i42 == 1) {
                            fragmentContextView.getContext().startActivity(new Intent(fragmentContextView.getContext(), (Class<?>) LaunchActivity.class).setAction("voip"));
                            break;
                        } else if (i42 == 2) {
                            int i6 = nic.t0;
                            if (l02Var2 != null) {
                                j = l02Var2.a();
                                i32 = eVar2.getCurrentAccount();
                            } else {
                                if (uh6.g() == 1) {
                                    for (int i7 = 0; i7 < 4; i7++) {
                                        if (!uh6.f(i7).J.isEmpty()) {
                                            th6 th6Var = (th6) uh6.f(i7).J.get(0);
                                            j = th6Var.a;
                                            i32 = th6Var.h.K1;
                                        }
                                    }
                                }
                                i32 = i6;
                                j = 0;
                            }
                            if (j != 0) {
                                fragmentContextView.k(uh6.f(i32).h(j));
                                break;
                            } else {
                                eVar2.showDialog(new ara(fragmentContextView.getContext(), new ns4(fragmentContextView), hvbVar3));
                                break;
                            }
                        } else if (i42 != 3) {
                            if (i42 != 4) {
                                if (i42 == 5) {
                                    bw1 bw1Var = (bw1) eVar2;
                                    if (eVar2.getSendMessagesHelper().A(bw1Var.a()) != null) {
                                        gt5 gt5Var = new gt5(fragmentContextView.getContext(), null, bw1Var, hvbVar3);
                                        gt5Var.G0 = new o1(fragmentContextView, (byte) 22);
                                        eVar2.showDialog(gt5Var);
                                        fragmentContextView.c(false);
                                        break;
                                    }
                                }
                            } else if (eVar2.getParentActivity() != null && (groupCall = l02Var2.getGroupCall()) != null) {
                                TLRPC.Chat M02 = eVar2.getMessagesController().M0(Long.valueOf(groupCall.c));
                                TLRPC.GroupCall groupCall2 = groupCall.b;
                                if (groupCall2 != null && !groupCall2.rtmp_stream) {
                                    z = true;
                                }
                                psc.l(M02, null, false, Boolean.valueOf(z), eVar2.getParentActivity(), eVar2, eVar2.getAccountInstance());
                                break;
                            }
                        } else if (VoIPService.getSharedInstance() != null && (fragmentContextView.getContext() instanceof LaunchActivity)) {
                            nd5.N0((LaunchActivity) fragmentContextView.getContext(), k5.a(VoIPService.getSharedInstance().getAccount()), null, null, false, null);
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
                                le2 le2Var = sharedInstance.groupCall;
                                TLRPC.Chat chat = sharedInstance.getChat();
                                TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) le2Var.d.f(sharedInstance.getSelfId());
                                if (groupCallParticipant != null && !groupCallParticipant.can_self_unmute && groupCallParticipant.muted && !ne2.w(14, chat)) {
                                }
                            }
                            boolean z2 = !sharedInstance.isMicMute();
                            fragmentContextView.P = z2;
                            sharedInstance.setMicMute(z2, false, true);
                            if (fragmentContextView.E.L(fragmentContextView.P ? 15 : 29)) {
                                boolean z3 = fragmentContextView.P;
                                u89 u89Var = fragmentContextView.E;
                                if (z3) {
                                    u89Var.I(0);
                                } else {
                                    u89Var.I(14);
                                }
                            }
                            fragmentContextView.y.d();
                            lvb.E0().c(true);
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
        addView(b6Var, j0f.d(-1, -2.0f, 48, 96.0f, 3.0f, 96.0f, 0.0f));
        setOnClickListener(new View.OnClickListener(this) { // from class: os4
            public final /* synthetic */ FragmentContextView b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                le2 groupCall;
                int i32;
                long j;
                TL_stories.StoryItem t;
                byte b32 = b;
                boolean z = false;
                FragmentContextView fragmentContextView = this.b;
                switch (b32) {
                    case 0:
                        float[] fArr = FragmentContextView.W0;
                        l02 l02Var = fragmentContextView.n;
                        hvb hvbVar2 = fragmentContextView.q0;
                        e eVar = fragmentContextView.h;
                        if (fragmentContextView.U == 2) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, hvbVar2, eVar.getParentActivity());
                            String M0 = ag6.M0(2131744433, null);
                            qd qdVar = alertDialog$Builder.a;
                            qdVar.S = M0;
                            if (eVar instanceof rl3) {
                                qdVar.U = ag6.M0(2131744435, null);
                            } else {
                                TLRPC.Chat f = l02Var.f();
                                TLRPC.User h = l02Var.h();
                                if (f != null) {
                                    qdVar.U = pl.U2(ag6.a0("StopLiveLocationAlertToGroupText", null, 2131744434, f.title));
                                } else if (h != null) {
                                    qdVar.U = pl.U2(ag6.a0("StopLiveLocationAlertToUserText", null, 2131744432, bjc.k(h, true)));
                                } else {
                                    qdVar.U = ag6.M0(2131754105, null);
                                }
                            }
                            alertDialog$Builder.j(ag6.M0(2131744439, null), new ns4(fragmentContextView));
                            alertDialog$Builder.g(ag6.M0(2131752562, null), null);
                            alertDialog$Builder.o();
                            TextView textView = (TextView) qdVar.c(-1);
                            if (textView != null) {
                                jwb.X(textView, lvb.q7, hvbVar2);
                                break;
                            }
                        } else {
                            MediaController.z().m(true, true, false, false);
                            break;
                        }
                        break;
                    case 1:
                        float[] fArr2 = FragmentContextView.W0;
                        l02 l02Var2 = fragmentContextView.n;
                        hvb hvbVar3 = fragmentContextView.q0;
                        e eVar2 = fragmentContextView.h;
                        int i42 = fragmentContextView.U;
                        if (i42 == 6) {
                            ie6 ie6Var = ie6.N;
                            if (ie6Var != null) {
                                long j2 = ie6Var.b;
                                int i52 = ie6Var.e;
                                if (i52 != nic.t0) {
                                    LaunchActivity launchActivity = LaunchActivity.H1;
                                    if (launchActivity != null) {
                                        launchActivity.N0(i52);
                                    }
                                }
                                e S = LaunchActivity.S();
                                if (S != null && (t = kh7.s1(i52).O1().t(ie6Var.c, j2)) != null) {
                                    t.dialogId = j2;
                                    S.getOrCreateStoryViewer(i52).E(i52, fragmentContextView.getContext(), t, null);
                                    break;
                                }
                            }
                        } else if (i42 == 0) {
                            e97 e97Var = MediaController.z().v0;
                            if (eVar2 != null && e97Var != null) {
                                if (e97Var.J3()) {
                                    Activity X = pl.X(fragmentContextView.getContext());
                                    if (X instanceof LaunchActivity) {
                                        new g30(X, hvbVar3).show();
                                        break;
                                    } else if (pl.E1(LaunchActivity.H1)) {
                                        new g30(LaunchActivity.H1, hvbVar3).show();
                                        break;
                                    }
                                } else if (e97.B0(e97Var.k) == (l02Var2 != null ? l02Var2.a() : 0L)) {
                                    fragmentContextView.n.k(e97Var.f1(), 0, false, 0, true, 0);
                                    break;
                                } else {
                                    long B0 = e97.B0(e97Var.k);
                                    Bundle bundle = new Bundle();
                                    if (uh3.B(B0)) {
                                        bundle.putInt("enc_id", (int) (B0 & 4294967295L));
                                    } else if (uh3.D(B0)) {
                                        bundle.putLong("user_id", B0);
                                    } else {
                                        bundle.putLong("chat_id", -B0);
                                    }
                                    bundle.putInt("message_id", e97Var.f1());
                                    eVar2.presentFragment(new bw1(bundle), eVar2 instanceof bw1);
                                    break;
                                }
                            }
                        } else if (i42 == 1) {
                            fragmentContextView.getContext().startActivity(new Intent(fragmentContextView.getContext(), (Class<?>) LaunchActivity.class).setAction("voip"));
                            break;
                        } else if (i42 == 2) {
                            int i6 = nic.t0;
                            if (l02Var2 != null) {
                                j = l02Var2.a();
                                i32 = eVar2.getCurrentAccount();
                            } else {
                                if (uh6.g() == 1) {
                                    for (int i7 = 0; i7 < 4; i7++) {
                                        if (!uh6.f(i7).J.isEmpty()) {
                                            th6 th6Var = (th6) uh6.f(i7).J.get(0);
                                            j = th6Var.a;
                                            i32 = th6Var.h.K1;
                                        }
                                    }
                                }
                                i32 = i6;
                                j = 0;
                            }
                            if (j != 0) {
                                fragmentContextView.k(uh6.f(i32).h(j));
                                break;
                            } else {
                                eVar2.showDialog(new ara(fragmentContextView.getContext(), new ns4(fragmentContextView), hvbVar3));
                                break;
                            }
                        } else if (i42 != 3) {
                            if (i42 != 4) {
                                if (i42 == 5) {
                                    bw1 bw1Var = (bw1) eVar2;
                                    if (eVar2.getSendMessagesHelper().A(bw1Var.a()) != null) {
                                        gt5 gt5Var = new gt5(fragmentContextView.getContext(), null, bw1Var, hvbVar3);
                                        gt5Var.G0 = new o1(fragmentContextView, (byte) 22);
                                        eVar2.showDialog(gt5Var);
                                        fragmentContextView.c(false);
                                        break;
                                    }
                                }
                            } else if (eVar2.getParentActivity() != null && (groupCall = l02Var2.getGroupCall()) != null) {
                                TLRPC.Chat M02 = eVar2.getMessagesController().M0(Long.valueOf(groupCall.c));
                                TLRPC.GroupCall groupCall2 = groupCall.b;
                                if (groupCall2 != null && !groupCall2.rtmp_stream) {
                                    z = true;
                                }
                                psc.l(M02, null, false, Boolean.valueOf(z), eVar2.getParentActivity(), eVar2, eVar2.getAccountInstance());
                                break;
                            }
                        } else if (VoIPService.getSharedInstance() != null && (fragmentContextView.getContext() instanceof LaunchActivity)) {
                            nd5.N0((LaunchActivity) fragmentContextView.getContext(), k5.a(VoIPService.getSharedInstance().getAccount()), null, null, false, null);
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
                                le2 le2Var = sharedInstance.groupCall;
                                TLRPC.Chat chat = sharedInstance.getChat();
                                TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) le2Var.d.f(sharedInstance.getSelfId());
                                if (groupCallParticipant != null && !groupCallParticipant.can_self_unmute && groupCallParticipant.muted && !ne2.w(14, chat)) {
                                }
                            }
                            boolean z2 = !sharedInstance.isMicMute();
                            fragmentContextView.P = z2;
                            sharedInstance.setMicMute(z2, false, true);
                            if (fragmentContextView.E.L(fragmentContextView.P ? 15 : 29)) {
                                boolean z3 = fragmentContextView.P;
                                u89 u89Var = fragmentContextView.E;
                                if (z3) {
                                    u89Var.I(0);
                                } else {
                                    u89Var.I(14);
                                }
                            }
                            fragmentContextView.y.d();
                            lvb.E0().c(true);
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
        l02 l02Var = this.n;
        if (l02Var != null) {
            byte b = 3;
            if (this.T && ((i = this.U) == 1 || i == 3)) {
                return;
            }
            b();
            org.telegram.ui.ActionBar.e eVar = this.h;
            bea A = eVar.getSendMessagesHelper().A(l02Var.a());
            View fragmentView = eVar.getFragmentView();
            if (!z && fragmentView != null && (fragmentView.getParent() == null || ((View) fragmentView.getParent()).getVisibility() != 0)) {
                z = true;
            }
            Dialog visibleDialog = eVar.getVisibleDialog();
            if ((j() || l02Var.o() || ((visibleDialog instanceof gt5) && !((gt5) visibleDialog).I)) && A != null) {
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
                this.f.setInterpolator(j63.f);
                this.f.addListener(new rs4(this, b));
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
                ys4 ys4Var = this.p0;
                if (ys4Var != null) {
                    ((dma) ys4Var).b(true);
                    ((dma) this.p0).b(false);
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
                    ys4 ys4Var2 = this.p0;
                    if (ys4Var2 != null) {
                        ((dma) ys4Var2).b(true);
                    }
                    this.f.playTogether(ObjectAnimator.ofFloat(this, "topPadding", pl.N(getStyleHeight())));
                    this.f.setDuration(200L);
                    this.f.addListener(new rs4(this, (byte) 4));
                    this.f.start();
                }
                this.T = true;
                setVisibility(0);
            }
            int i3 = this.Q;
            int i4 = A.l;
            if (i3 != i4) {
                this.Q = i4;
                this.d.b(pl.U2(ag6.a0("ImportUploading", null, 2131748968, Integer.valueOf(i4))), false);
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
        boolean z2 = eVar instanceof rl3;
        byte b = 0;
        boolean i = z2 ? uh6.g() != 0 : uh6.f(eVar.getCurrentAccount()).i(this.n.a());
        hw3 hw3Var = this.t0;
        if (!i) {
            this.s0 = -1;
            pl.r(hw3Var);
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
                this.f.addListener(new rs4(this, (byte) 11));
                this.f.start();
                return;
            }
            return;
        }
        b();
        r(2);
        this.b.setImageDrawable(new jla(getContext(), 1));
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
                this.f.addListener(new rs4(this, b));
                this.f.start();
            }
            this.T = true;
            setVisibility(0);
        }
        if (!z2) {
            hw3Var.run();
            f();
            return;
        }
        String M02 = ag6.M0(2131748583, null);
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < 4; i2++) {
            arrayList.addAll(uh6.f(i2).J);
        }
        if (arrayList.size() == 1) {
            th6 th6Var = (th6) arrayList.get(0);
            long B0 = e97.B0(th6Var.h.k);
            boolean D = uh3.D(B0);
            e97 e97Var = th6Var.h;
            if (D) {
                G = bjc.k(kh7.s1(e97Var.K1).X1(Long.valueOf(B0)), true);
                M0 = ag6.M0(2131753950, null);
            } else {
                TLRPC.Chat M03 = kh7.s1(e97Var.K1).M0(Long.valueOf(-B0));
                G = M03 != null ? M03.title : "";
                M0 = ag6.M0(2131753949, null);
            }
        } else {
            G = ag6.G(arrayList.size(), "Chats", new Object[0]);
            M0 = ag6.M0(2131753948, null);
        }
        String format = String.format(M0, M02, G);
        int indexOf = format.indexOf(M02);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(format);
        int i3 = 0;
        while (i3 < 2) {
            us4 us4Var = this.d;
            TextView textView = i3 == 0 ? us4Var.getTextView() : us4Var.getNextTextView();
            if (textView != null) {
                textView.setEllipsize(TextUtils.TruncateAt.END);
            }
            i3++;
        }
        spannableStringBuilder.setSpan(new ofc(pl.o(), lvb.v0(lvb.t7, this.q0)), indexOf, M02.length() + indexOf, 18);
        this.d.b(spannableStringBuilder, false);
    }

    @Override // nt7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        VoIPService sharedInstance;
        TLRPC.GroupCallParticipant groupCallParticipant;
        if (i == rt7.I4) {
            d(false);
            return;
        }
        if (i == rt7.H2) {
            e(false);
            return;
        }
        int i3 = rt7.K4;
        l02 l02Var = this.n;
        if (i == i3) {
            if (l02Var != null) {
                if (l02Var.a() == ((Long) objArr[0]).longValue()) {
                    f();
                    return;
                }
                return;
            }
            return;
        }
        if (i == rt7.j2 || i == rt7.i2 || i == rt7.h2 || i == rt7.E2) {
            int i4 = this.U;
            if (i4 == 1 || i4 == 3 || i4 == 4) {
                a(false);
            }
            g(false);
            return;
        }
        int i5 = rt7.w2;
        if (i == i5 || i == rt7.x2 || i == rt7.G2) {
            a(false);
            if (this.U != 3 || (sharedInstance = VoIPService.getSharedInstance()) == null || sharedInstance.groupCall == null) {
                return;
            }
            if (i == i5) {
                sharedInstance.registerStateListener(this);
            }
            int callState = sharedInstance.getCallState();
            if (callState == 1 || callState == 2 || callState == 6 || callState == 5 || this.y == null || (groupCallParticipant = (TLRPC.GroupCallParticipant) sharedInstance.groupCall.d.f(sharedInstance.getSelfId())) == null || groupCallParticipant.can_self_unmute || !groupCallParticipant.muted || ne2.w(14, sharedInstance.getChat())) {
                return;
            }
            sharedInstance.setMicMute(true, false, false);
            long uptimeMillis = SystemClock.uptimeMillis();
            this.y.dispatchTouchEvent(MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0));
            return;
        }
        if (i == rt7.D2) {
            b();
            if (this.T && this.U == 4) {
                le2 groupCall = l02Var.getGroupCall();
                if (groupCall != null && this.e != null) {
                    if (groupCall.k()) {
                        this.e.b(ag6.W(4, groupCall.b.schedule_date, true), false);
                    } else {
                        TLRPC.GroupCall groupCall2 = groupCall.b;
                        int i6 = groupCall2.participants_count;
                        us4 us4Var = this.e;
                        boolean z = groupCall2.rtmp_stream;
                        if (i6 == 0) {
                            us4Var.b(ag6.M0(z ? 2131743128 : 2131748357, null), false);
                        } else {
                            us4Var.b(ag6.G(i6, z ? "ViewersWatching" : "Participants", new Object[0]), false);
                        }
                    }
                }
                o(true);
                return;
            }
            return;
        }
        if (i == rt7.x1) {
            int i7 = this.U;
            if (i7 == 1 || i7 == 3 || i7 == 4) {
                a(false);
            }
            c(false);
            return;
        }
        if (i == rt7.O4) {
            q(true);
            return;
        }
        int i8 = rt7.S4;
        dc1 dc1Var = this.a;
        if (i == i8) {
            if (VoIPService.getSharedInstance() == null || VoIPService.getSharedInstance().isMicMute()) {
                this.N0 = 0.0f;
            } else {
                this.N0 = Math.min(8500.0f, ((Float) objArr[0]).floatValue() * 4000.0f) / 8500.0f;
            }
            if (VoIPService.getSharedInstance() != null) {
                lvb.E0().a(Math.max(this.M0, this.N0));
                dc1Var.f(Math.max(this.M0, this.N0));
                return;
            }
            return;
        }
        if (i != rt7.T4) {
            if (i == rt7.g2 && this.U == 0) {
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
            lvb.E0().a(Math.max(this.M0, this.N0));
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
        zs4 zs4Var;
        e97 e97Var;
        if (this.r != null) {
            if (!this.R0 || getVisibility() == 0) {
                int i2 = this.U;
                float f12 = 1.0f;
                if (i2 == 3 || i2 == 1) {
                    lvb.E0().c(this.P0);
                    this.a.h(this.P0);
                    getStyleHeight();
                    Typeface typeface = pl.a;
                    q E0 = lvb.E0();
                    float measuredWidth = getMeasuredWidth();
                    float measuredHeight = getMeasuredHeight();
                    Paint paint = E0.m;
                    int i3 = 0;
                    while (true) {
                        zs4[] zs4VarArr = E0.a;
                        if (i3 >= zs4VarArr.length) {
                            break;
                        }
                        zs4 zs4Var2 = zs4VarArr[i3];
                        int i4 = zs4Var2.i;
                        if (i4 == 0) {
                            if (zs4Var2.j != lvb.w0(null, zs4Var2.m, false) || zs4Var2.k != lvb.w0(null, zs4Var2.n, false)) {
                                zs4Var2.a();
                            }
                        } else if (i4 == 1) {
                            if (zs4Var2.j != lvb.w0(null, zs4Var2.o, false) || zs4Var2.k != lvb.w0(null, zs4Var2.p, false)) {
                                zs4Var2.a();
                            }
                        } else if (i4 == 3 && (zs4Var2.j != lvb.w0(null, zs4Var2.q, false) || zs4Var2.k != lvb.w0(null, zs4Var2.r, false))) {
                            zs4Var2.a();
                        }
                        i3++;
                    }
                    boolean z5 = E0.l.size() > 0;
                    if (0.0f <= measuredHeight) {
                        zs4 zs4Var3 = E0.b;
                        if (zs4Var3 != null && (zs4Var = E0.c) != null) {
                            int i5 = zs4Var.i;
                            int i6 = zs4Var3.i;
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
                                                zs4 zs4Var4 = E0.b;
                                                if (zs4Var4 == null) {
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
                                                    Matrix matrix = zs4Var4.h;
                                                    z3 = z2;
                                                    int i9 = zs4Var4.i;
                                                    if (i9 == 2) {
                                                        f5 = measuredWidth;
                                                        z4 = z;
                                                    } else {
                                                        float f26 = zs4Var4.e;
                                                        if (f26 == f24 || zs4Var4.f >= f26) {
                                                            SecureRandom secureRandom = Utilities.b;
                                                            f8 = f25;
                                                            zs4Var4.e = secureRandom.nextInt(700) + 500;
                                                            zs4Var4.f = f24;
                                                            if (zs4Var4.a == -1.0f) {
                                                                z4 = z;
                                                                if (i9 == 3) {
                                                                    f5 = measuredWidth;
                                                                    f9 = 100.0f;
                                                                    zs4Var4.a = wx6.d(secureRandom.nextInt(100), 0.05f, 100.0f, -0.3f);
                                                                    zs4Var4.b = wx6.d(secureRandom.nextInt(100), 0.05f, 100.0f, 0.7f);
                                                                } else {
                                                                    f5 = measuredWidth;
                                                                    f9 = 100.0f;
                                                                    if (i9 == 0) {
                                                                        zs4Var4.a = wx6.d(secureRandom.nextInt(100), 0.2f, 100.0f, -0.3f);
                                                                        zs4Var4.b = wx6.d(secureRandom.nextInt(100), 0.3f, 100.0f, 0.7f);
                                                                    } else {
                                                                        zs4Var4.a = a10.B(secureRandom.nextInt(100), 100.0f, 0.2f, 1.1f);
                                                                        zs4Var4.b = (secureRandom.nextInt(100) * 4.0f) / 100.0f;
                                                                    }
                                                                }
                                                            } else {
                                                                f5 = measuredWidth;
                                                                z4 = z;
                                                                f9 = 100.0f;
                                                            }
                                                            zs4Var4.c = zs4Var4.a;
                                                            zs4Var4.d = zs4Var4.b;
                                                            if (i9 == 3) {
                                                                zs4Var4.a = wx6.d(secureRandom.nextInt(100), 0.05f, f9, -0.3f);
                                                                zs4Var4.b = wx6.d(secureRandom.nextInt(100), 0.05f, f9, 0.7f);
                                                            } else if (i9 == 0) {
                                                                zs4Var4.a = wx6.d(secureRandom.nextInt(100), 0.2f, f9, -0.3f);
                                                                zs4Var4.b = wx6.d(secureRandom.nextInt(100), 0.3f, f9, 0.7f);
                                                            } else {
                                                                zs4Var4.a = a10.B(secureRandom.nextInt(100), f9, 0.2f, 1.1f);
                                                                zs4Var4.b = (secureRandom.nextInt(100) * 4.0f) / f9;
                                                            }
                                                        } else {
                                                            f8 = f25;
                                                            f5 = measuredWidth;
                                                            z4 = z;
                                                        }
                                                        float f27 = j;
                                                        float f28 = (f27 * 0.02f * f8) + (f27 * f3) + zs4Var4.f;
                                                        zs4Var4.f = f28;
                                                        float f29 = zs4Var4.e;
                                                        if (f28 > f29) {
                                                            zs4Var4.f = f29;
                                                            f28 = f29;
                                                        }
                                                        float interpolation = j63.g.getInterpolation(f28 / f29);
                                                        float f30 = i8;
                                                        float f31 = zs4Var4.c;
                                                        float f32 = ((((zs4Var4.a - f31) * interpolation) + f31) * f30) - 200.0f;
                                                        float f33 = zs4Var4.d;
                                                        float f34 = ((((zs4Var4.b - f33) * interpolation) + f33) * i7) - 200.0f;
                                                        float f35 = (f30 / 400.0f) * ((i9 == 0 || i9 == 3) ? 3.0f : 1.5f);
                                                        matrix.reset();
                                                        matrix.postTranslate(f32, f34);
                                                        matrix.postScale(f35, f35, f32 + 200.0f, f34 + 200.0f);
                                                        zs4Var4.g.setLocalMatrix(matrix);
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
                                                zs4 zs4Var5 = E0.c;
                                                if (zs4Var5 == null) {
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
                                                    zs4Var5.b(paint);
                                                    f3 = f12;
                                                    z3 = z2;
                                                    f5 = measuredWidth;
                                                    z4 = z;
                                                    f6 = 0.0f;
                                                }
                                            }
                                            if (i != 1) {
                                                paint.setAlpha(rt7.d4);
                                            } else if (z4) {
                                                paint.setAlpha(rt7.d4);
                                            } else {
                                                paint.setAlpha((int) (255.0f * f7));
                                            }
                                            if (i == 1 && z4) {
                                                E0.n.rewind();
                                                f10 = f2;
                                                float f36 = f6;
                                                float f37 = f5;
                                                E0.n.addCircle(f5 - pl.M(18.0f), cq1.y(measuredHeight, f10, 2.0f, f10), tg4.z(f37, f36, 1.1f, f7), Path.Direction.CW);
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
                if (this.U == 0 && (e97Var = MediaController.z().v0) != null) {
                    float f38 = -pl.O(f);
                    float T1 = pl.T1(f38, pl.O(f) + getMeasuredWidth(), e97Var.b0);
                    float measuredHeight2 = getMeasuredHeight();
                    float O = measuredHeight2 - pl.O(2.0f);
                    int v0 = lvb.v0(lvb.Yl, this.q0);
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
        ie6 ie6Var = ie6.N;
        co coVar = this.u0;
        byte b = 6;
        if (ie6Var != null) {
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
                this.f.setInterpolator(j63.f);
                this.f.addListener(new rs4(this, b));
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
                    this.f.setInterpolator(j63.f);
                    this.f.addListener(new rs4(this, (byte) 7));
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
                    this.f.setInterpolator(j63.f);
                    this.f.addListener(new rs4(this, (byte) 5));
                    this.f.start();
                }
            } else if (z2 && this.U == -1) {
                this.T = false;
                setVisibility(8);
            }
        }
        ie6 ie6Var2 = ie6.N;
        if (ie6Var2 == null || this.U != 6) {
            return;
        }
        us4 us4Var = this.d;
        TLRPC.GroupCall groupCall = ie6Var2.s;
        us4Var.setText(ag6.H(',', "LiveStoryTopPanelWatching", Math.max(1, groupCall != null ? groupCall.participants_count : 0)));
    }

    public final void f() {
        int i;
        TLRPC.User user;
        int i2;
        String format;
        l02 l02Var = this.n;
        if (l02Var == null || this.d == null) {
            return;
        }
        b();
        long a = l02Var.a();
        int currentAccount = this.h.getCurrentAccount();
        ArrayList arrayList = (ArrayList) uh6.f(currentAccount).c.f(a);
        byte b = 2;
        if (!this.r0) {
            uh6 f = uh6.f(currentAccount);
            lm6 lm6Var = f.H;
            if (lm6Var.h(a) < 0) {
                lm6Var.k(a, Boolean.TRUE);
                TLRPC.TL_messages_getRecentLocations tL_messages_getRecentLocations = new TLRPC.TL_messages_getRecentLocations();
                tL_messages_getRecentLocations.peer = f.getMessagesController().j1(a);
                tL_messages_getRecentLocations.limit = 100;
                f.getConnectionsManager().sendRequest(tL_messages_getRecentLocations, new vw2(f, a, b));
            }
            this.r0 = true;
        }
        if (arrayList != null) {
            long e = nic.h(currentAccount).e();
            int currentTime = ConnectionsManager.getInstance(currentAccount).getCurrentTime();
            user = null;
            i2 = 0;
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                TLRPC.Message message = (TLRPC.Message) arrayList.get(i3);
                TLRPC.MessageMedia messageMedia = message.media;
                if (messageMedia != null && message.date + messageMedia.period > currentTime) {
                    long C1 = e97.C1(message.from_id);
                    if (user == null && C1 != e) {
                        user = kh7.s1(currentAccount).X1(Long.valueOf(C1));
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
            String M0 = ag6.M0(2131748583, null);
            if (i2 == 0) {
                format = M0;
            } else {
                int i4 = i2 - 1;
                if (!uh6.f(currentAccount).i(a)) {
                    int i5 = i;
                    if (i4 != 0) {
                        String k = bjc.k(user, true);
                        String G = ag6.G(i4, "AndOther", new Object[i5]);
                        Object[] objArr = new Object[3];
                        objArr[i5] = M0;
                        objArr[1] = k;
                        objArr[2] = G;
                        format = String.format("%1$s - %2$s %3$s", objArr);
                    } else {
                        String k2 = bjc.k(user, true);
                        Object[] objArr2 = new Object[2];
                        objArr2[i5] = M0;
                        objArr2[1] = k2;
                        format = String.format("%1$s - %2$s", objArr2);
                    }
                } else if (i4 == 0) {
                    String M02 = ag6.M0(2131752141, null);
                    Object[] objArr3 = new Object[2];
                    objArr3[i] = M0;
                    objArr3[1] = M02;
                    format = String.format("%1$s - %2$s", objArr3);
                } else if (i4 != 1 || user == null) {
                    String M03 = ag6.M0(2131752141, null);
                    int i6 = i;
                    String G2 = ag6.G(i4, "AndOther", new Object[i6]);
                    Object[] objArr4 = new Object[3];
                    objArr4[i6] = M0;
                    objArr4[1] = M03;
                    objArr4[2] = G2;
                    format = String.format("%1$s - %2$s %3$s", objArr4);
                } else {
                    Object[] objArr5 = new Object[1];
                    objArr5[i] = bjc.k(user, true);
                    String a0 = ag6.a0("SharingYouAndOtherName", null, 2131745040, objArr5);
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
                us4 us4Var = this.d;
                TextView textView = i7 == 0 ? us4Var.getTextView() : us4Var.getNextTextView();
                if (textView != null) {
                    textView.setEllipsize(TextUtils.TruncateAt.END);
                }
                i7++;
            }
            if (indexOf >= 0) {
                spannableStringBuilder.setSpan(new ofc(pl.o(), lvb.v0(lvb.t7, this.q0)), indexOf, M0.length() + indexOf, 18);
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
        e97 e97Var = MediaController.z().v0;
        View fragmentView = this.h.getFragmentView();
        boolean z3 = (z || fragmentView == null || (fragmentView.getParent() != null && ((View) fragmentView.getParent()).getVisibility() == 0)) ? z : true;
        boolean z4 = this.T;
        co coVar = this.u0;
        if (e97Var == null || e97Var.f1() == 0 || e97.L4(e97Var.k)) {
            this.R = null;
            boolean z5 = (!this.a0 || VoIPService.getSharedInstance() == null || VoIPService.getSharedInstance().isHangingUp() || VoIPService.getSharedInstance().getCallState() == 15 || ue5.d()) ? false : true;
            boolean z6 = z5;
            z6 = z5;
            if (!j() && !z5) {
                l02 l02Var = this.n;
                z6 = z5;
                if (l02Var != null) {
                    z6 = z5;
                    if (!ue5.d()) {
                        le2 groupCall = l02Var.getGroupCall();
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
            s7 s7Var = this.G;
            if (s7Var != null && s7Var.y()) {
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
            ys4 ys4Var = this.p0;
            if (ys4Var != null) {
                ((dma) ys4Var).b(true);
            }
            this.f.addListener(new rs4(this, z2 ? 1 : 0));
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
            ys4 ys4Var2 = this.p0;
            if (ys4Var2 != null) {
                ((dma) ys4Var2).b(true);
                ((dma) this.p0).b(false);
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
                ys4 ys4Var3 = this.p0;
                if (ys4Var3 != null) {
                    ((dma) ys4Var3).b(true);
                }
                this.f.playTogether(ObjectAnimator.ofFloat(this, "topPadding", pl.N(getStyleHeight())));
                this.f.setDuration(200L);
                this.f.addListener(new rs4(this, b));
                this.f.start();
            }
            this.T = true;
            setVisibility(0);
        }
        boolean G = MediaController.z().G();
        zl8 zl8Var = this.c;
        if (G) {
            zl8Var.a(false, !z3);
            this.b.setContentDescription(ag6.M0(2131754925, null));
        } else {
            zl8Var.a(true, !z3);
            this.b.setContentDescription(ag6.M0(2131754926, null));
        }
        if (this.R == e97Var && i2 == 0) {
            return;
        }
        this.R = e97Var;
        if (e97.R4(e97Var.k) || this.R.h4()) {
            this.W = false;
            s7 s7Var2 = this.G;
            if (s7Var2 != null) {
                s7Var2.setAlpha(1.0f);
                this.G.setEnabled(true);
            }
            this.d.setPadding(0, 0, pl.M(44.0f) + this.N, 0);
            spannableStringBuilder = new SpannableStringBuilder(tg4.q(e97Var.x1(true), " ", e97Var.z1(true)));
            int i3 = 0;
            while (i3 < 2) {
                us4 us4Var = this.d;
                TextView textView = i3 == 0 ? us4Var.getTextView() : us4Var.getNextTextView();
                if (textView != null) {
                    textView.setEllipsize(TextUtils.TruncateAt.MIDDLE);
                }
                i3++;
            }
            q(false);
        } else {
            this.W = true;
            if (this.G != null) {
                double M0 = e97Var.M0();
                s7 s7Var3 = this.G;
                if (M0 >= 600.0d) {
                    s7Var3.setAlpha(1.0f);
                    this.G.setEnabled(true);
                    this.d.setPadding(0, 0, pl.M(44.0f) + this.N, 0);
                    q(false);
                } else {
                    s7Var3.setAlpha(0.0f);
                    this.G.setEnabled(false);
                    this.d.setPadding(0, 0, this.N, 0);
                }
            } else {
                this.d.setPadding(0, 0, this.N, 0);
            }
            spannableStringBuilder = new SpannableStringBuilder(tg4.q(e97Var.x1(true), " - ", e97Var.z1(true)));
            int i4 = 0;
            while (i4 < 2) {
                us4 us4Var2 = this.d;
                TextView textView2 = i4 == 0 ? us4Var2.getTextView() : us4Var2.getNextTextView();
                if (textView2 != null) {
                    textView2.setEllipsize(TextUtils.TruncateAt.END);
                }
                i4++;
            }
        }
        spannableStringBuilder.setSpan(new ofc(pl.o(), lvb.v0(lvb.t7, this.q0)), 0, e97Var.x1(true).length(), 18);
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
        int i = lvb.j5;
        hvb hvbVar = this.q0;
        s7 s7Var = new s7(context, null, 0, lvb.v0(i, hvbVar), false, this.q0);
        this.G = s7Var;
        if (s7Var.getIconView() != null) {
            jwb.s(this.G.getIconView(), i, hvbVar, PorterDuff.Mode.SRC_IN);
        }
        this.G.setAdditionalYOffset(pl.M(30.0f));
        this.G.setLongClickEnabled(false);
        this.G.setVisibility(8);
        this.G.setTag(null);
        this.G.setShowSubmenuByMove(false);
        this.G.setContentDescription(ag6.M0(2131754800, null));
        this.G.setDelegate(new ns4(this));
        s7 s7Var2 = this.G;
        ewa ewaVar = new ewa();
        this.H = ewaVar;
        s7Var2.setIcon(ewaVar);
        float[] fArr = {1.0f, 1.5f, 2.0f};
        w7 w7Var = new w7(getContext(), hvbVar);
        this.I = w7Var;
        w7Var.setRoundRadiusDp(6.0f);
        this.I.setDrawShadow(true);
        this.I.setOnValueChange(new ba2(this, (byte) 29));
        q7 A = this.G.A(0, R.drawable.msg_speed_slow, ag6.M0(2131744864, null));
        q7[] q7VarArr = this.J;
        q7VarArr[0] = A;
        q7VarArr[1] = this.G.A(1, R.drawable.msg_speed_normal, ag6.M0(2131744865, null));
        q7VarArr[2] = this.G.A(2, R.drawable.msg_speed_medium, ag6.M0(2131744866, null));
        q7VarArr[3] = this.G.A(3, R.drawable.msg_speed_fast, ag6.M0(2131744868, null));
        byte b = 4;
        q7VarArr[4] = this.G.A(4, R.drawable.msg_speed_veryfast, ag6.M0(2131744862, null));
        q7VarArr[5] = this.G.A(5, R.drawable.msg_speed_superfast, ag6.M0(2131744863, null));
        if (pl.p >= 3.0f) {
            this.G.setPadding(0, 1, 0, 0);
        }
        this.G.setAdditionalXOffset(pl.M(8.0f));
        addView(this.G, j0f.d(36, 36.0f, 53, 0.0f, 0.0f, 36.0f, 0.0f));
        this.G.setOnClickListener(new ig3(this, fArr, (byte) 14));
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

    public final void k(th6 th6Var) {
        if (th6Var != null) {
            org.telegram.ui.ActionBar.e eVar = this.h;
            if (eVar.getParentActivity() instanceof LaunchActivity) {
                LaunchActivity launchActivity = (LaunchActivity) eVar.getParentActivity();
                launchActivity.N0(th6Var.h.K1);
                gh6 gh6Var = new gh6(2);
                gh6Var.G0(th6Var.h);
                gh6Var.M0 = new h12((Object) th6Var, e97.B0(th6Var.h.k), (byte) 6);
                launchActivity.t0(gh6Var);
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
            a0 = ag6.M0(2131753886, null);
            if (Math.abs(f - 2.0f) < 0.05f) {
                i = R.raw.speed_2to1;
            }
        } else if (z && i(f2, 1.5f) && i(f, 1.0f)) {
            a0 = ag6.a0("AudioSpeedCustom", null, 2131753888, ewa.a(f2));
            i = R.raw.speed_1to15;
        } else if (z && i(f2, 2.0f) && i(f, 1.5f)) {
            a0 = ag6.M0(2131753887, null);
            i = R.raw.speed_15to2;
        } else {
            a0 = ag6.a0("AudioSpeedCustom", null, 2131753888, ewa.a(f2));
        }
        c41.b0(this.h).Q(i, 36, a0).j();
    }

    public final void m() {
        ofa ofaVar = this.L0;
        if (ofaVar != null) {
            ofaVar.a();
            this.L0 = null;
        }
        for (int i = 0; i < 4; i++) {
            ot7[] ot7VarArr = this.K0;
            ot7 ot7Var = ot7VarArr[i];
            if (ot7Var != null) {
                ot7Var.a();
                ot7VarArr[i] = null;
            }
        }
    }

    public final void n() {
        gf1 gf1Var = this.O;
        if (gf1Var == null || gf1Var.g < 1.0f) {
            this.O0 = true;
        } else {
            this.O0 = false;
            pl.f3(new qs4(this, (byte) 0), 150L);
        }
    }

    public final void o(boolean z) {
        le2 le2Var;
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
        l02 l02Var = this.n;
        if (i2 == 4) {
            if (l02Var != null) {
                le2Var = l02Var.getGroupCall();
                i3 = this.h.getCurrentAccount();
            } else {
                le2Var = null;
            }
            i = i3;
            user = null;
        } else if (VoIPService.getSharedInstance() != null) {
            le2Var = VoIPService.getSharedInstance().groupCall;
            user = l02Var != null ? null : VoIPService.getSharedInstance().getUser();
            i = VoIPService.getSharedInstance().getAccount();
        } else {
            le2Var = null;
            i = i3;
            user = null;
        }
        if (le2Var != null) {
            ArrayList arrayList = le2Var.e;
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
        if (this.U != 4 || le2Var == null) {
            return;
        }
        int min = le2Var.b.rtmp_stream ? 0 : Math.min(3, le2Var.e.size());
        int i7 = (min == 0 ? 10 : cq1.i(min, 1, 24, 52)) + 3;
        us4 us4Var = this.d;
        if (z) {
            int i8 = ((FrameLayout.LayoutParams) us4Var.getLayoutParams()).leftMargin;
            if (pl.M(i7) != i8) {
                float translationX = (this.d.getTranslationX() + i8) - pl.M(r2);
                this.d.setTranslationX(translationX);
                this.e.setTranslationX(translationX);
                ViewPropertyAnimator duration = this.d.animate().translationX(0.0f).setDuration(220L);
                j63 j63Var = j63.f;
                duration.setInterpolator(j63Var);
                this.e.animate().translationX(0.0f).setDuration(220L).setInterpolator(j63Var);
            }
        } else {
            us4Var.animate().cancel();
            this.e.animate().cancel();
            this.d.setTranslationX(0.0f);
            this.e.setTranslationX(0.0f);
        }
        float f = i7;
        this.d.setLayoutParams(j0f.d(-1, 20.0f, 51, f, 5.0f, le2Var.k() ? 90 : 36, 0.0f));
        this.e.setLayoutParams(j0f.d(-1, 20.0f, 51, f, 25.0f, le2Var.k() ? 90 : 36, 0.0f));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        m();
        if (this.o0) {
            ofa ofaVar = new ofa(rt7.e(), this);
            ofaVar.b(rt7.I4);
            ofaVar.b(rt7.K4);
            this.L0 = ofaVar;
            d(true);
        } else {
            for (int i = 0; i < 4; i++) {
                ofa ofaVar2 = new ofa(rt7.f(i), this);
                ofaVar2.b(rt7.h2);
                ofaVar2.b(rt7.i2);
                ofaVar2.b(rt7.j2);
                ofaVar2.b(rt7.x2);
                ofaVar2.b(rt7.D2);
                ofaVar2.b(rt7.x1);
                ofaVar2.b(rt7.H2);
                ofaVar2.b(rt7.g2);
                this.K0[i] = ofaVar2;
                GroupCallMessagesController.getInstance(i).subscribeToCallMessages(0L, this);
            }
            ofa ofaVar3 = new ofa(rt7.e(), this);
            ofaVar3.b(rt7.O4);
            ofaVar3.b(rt7.w2);
            ofaVar3.b(rt7.E2);
            ofaVar3.b(rt7.T4);
            ofaVar3.b(rt7.S4);
            ofaVar3.b(rt7.G2);
            this.L0 = ofaVar3;
            if (ie6.N != null) {
                e(true);
            } else if (VoIPService.getSharedInstance() == null || VoIPService.getSharedInstance().isHangingUp() || VoIPService.getSharedInstance().getCallState() == 15 || ue5.d()) {
                l02 l02Var = this.n;
                if (l02Var != null && this.h.getSendMessagesHelper().A(l02Var.a()) != null && !j()) {
                    c(true);
                } else if (l02Var == null || l02Var.getGroupCall() == null || !l02Var.getGroupCall().A() || ue5.d() || j()) {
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
            ArrayList arrayList = lvb.E0().l;
            if (!arrayList.contains(this)) {
                arrayList.add(this);
            }
            dc1 dc1Var = this.a;
            if (!dc1Var.u) {
                dc1Var.u = true;
                dc1Var.t = SystemClock.elapsedRealtime();
                yi2.d().a(60, dc1Var.F);
            }
            if (VoIPService.getSharedInstance() != null) {
                VoIPService.getSharedInstance().registerStateListener(this);
            }
            boolean z = VoIPService.getSharedInstance() != null && VoIPService.getSharedInstance().isMicMute();
            if (this.P != z && this.y != null) {
                this.P = z;
                this.E.L(z ? 15 : 29);
                u89 u89Var = this.E;
                u89Var.J(u89Var.f - 1, false, true);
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
            u89 u89Var = this.E;
            u89Var.J(u89Var.f - 1, false, true);
            this.y.invalidate();
            lvb.E0().c(this.T);
            dc1Var.h(this.T);
        }
        if (this.P) {
            this.N0 = 0.0f;
            lvb.E0().a(0.0f);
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
            q E0 = lvb.E0();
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
                yi2.d().g(dc1Var.F);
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
                this.U0.h(new xs4(this.s, groupCallMessage), true);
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
        le2 le2Var;
        b();
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            int i = this.U;
            if (i == 1 || i == 3) {
                int callState = sharedInstance.getCallState();
                if (!sharedInstance.isSwitchingStream() && (callState == 1 || callState == 2 || callState == 6 || callState == 5)) {
                    this.d.b(ag6.M0(2131742985, null), false);
                    return;
                }
                if (sharedInstance.isConference() && (le2Var = sharedInstance.groupCall) != null) {
                    if (le2Var.e.size() <= 1) {
                        this.d.b(ag6.M0(2131751780, null), false);
                        return;
                    }
                    StringBuilder sb = new StringBuilder();
                    for (int i2 = 0; i2 < Math.min(3, sharedInstance.groupCall.e.size()); i2++) {
                        if (i2 > 0) {
                            sb.append(", ");
                        }
                        sb.append(uh3.r(sharedInstance.getAccount(), uh3.n(((TLRPC.GroupCallParticipant) sharedInstance.groupCall.e.get(i2)).peer)));
                    }
                    if (sharedInstance.groupCall.e.size() > 3) {
                        sb.append(" ");
                        sb.append(ag6.G(sharedInstance.groupCall.e.size() - 3, "AndOther", new Object[0]));
                    }
                    this.d.b(sb.toString(), false);
                    return;
                }
                TLRPC.Chat chat = sharedInstance.getChat();
                l02 l02Var = this.n;
                if (chat == null) {
                    if (sharedInstance.getUser() != null) {
                        TLRPC.User user = sharedInstance.getUser();
                        if (l02Var == null || l02Var.h() == null || l02Var.h().id != user.id) {
                            this.d.setText(ix2.m(0, user.first_name, user.last_name));
                            return;
                        } else {
                            this.d.setText(ag6.M0(2131745717, null));
                            return;
                        }
                    }
                    return;
                }
                if (!TextUtils.isEmpty(sharedInstance.groupCall.b.title)) {
                    this.d.b(sharedInstance.groupCall.b.title, false);
                    return;
                }
                if (l02Var == null || l02Var.f() == null || l02Var.f().id != sharedInstance.getChat().id) {
                    this.d.b(sharedInstance.getChat().title, false);
                    return;
                }
                TLRPC.Chat f = l02Var.f();
                if (VoIPService.hasRtmpStream()) {
                    this.d.b(ag6.M0(2131743041, null), false);
                    return;
                }
                boolean W = ne2.W(f);
                us4 us4Var = this.d;
                if (W) {
                    us4Var.b(ag6.M0(2131743041, null), false);
                } else {
                    us4Var.b(ag6.M0(2131742900, null), false);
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
            q7[] q7VarArr = this.J;
            if (i >= q7VarArr.length) {
                this.I.e(z, A);
                return;
            }
            hvb hvbVar = this.q0;
            if (z2 || Math.abs(A - W0[i]) >= 0.05f) {
                q7 q7Var = q7VarArr[i];
                int i2 = lvb.E8;
                q7Var.a(lvb.v0(i2, hvbVar), lvb.v0(i2, hvbVar));
            } else {
                q7 q7Var2 = q7VarArr[i];
                int i3 = lvb.Hi;
                q7Var2.a(lvb.v0(i3, hvbVar), lvb.v0(i3, hvbVar));
            }
            i++;
        }
    }

    public final void r(int i) {
        us4 us4Var;
        us4 us4Var2;
        us4 us4Var3;
        us4 us4Var4;
        if (this.U == i) {
            return;
        }
        b();
        int i2 = this.U;
        dc1 dc1Var = this.a;
        int i3 = 0;
        if (i2 == 3 || i2 == 1) {
            q E0 = lvb.E0();
            ArrayList arrayList = E0.l;
            arrayList.remove(this);
            if (arrayList.isEmpty()) {
                E0.d = E0.b;
                E0.b = null;
                E0.c = null;
            }
            if (dc1Var.u) {
                dc1Var.u = false;
                yi2.d().g(dc1Var.F);
            }
            if (VoIPService.getSharedInstance() != null) {
                VoIPService.getSharedInstance().unregisterStateListener(this);
            }
            mh9 mh9Var = this.U0;
            if (mh9Var != null) {
                mh9Var.h(null, true);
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
            this.b0.setLayoutParams(j0f.e(rt7.s1, getStyleHeight(), 51));
        }
        this.r.setLayoutParams(j0f.d(-1, getStyleHeight(), 51, 0.0f, 0.0f, 0.0f, 0.0f));
        float f = this.S;
        if (f > 0.0f && f != pl.N(getStyleHeight())) {
            setTopPadding(pl.N(getStyleHeight()));
        }
        hvb hvbVar = this.q0;
        if (i != 6) {
            if (i == 5) {
                this.w.setBackground(lvb.L0(false));
                this.r.setBackgroundColor(0);
                this.r.setTag(Integer.valueOf(lvb.v7));
                int i4 = 0;
                while (true) {
                    us4Var4 = this.d;
                    if (i4 >= 2) {
                        break;
                    }
                    TextView textView = i4 == 0 ? us4Var4.getTextView() : us4Var4.getNextTextView();
                    if (textView != null) {
                        textView.setGravity(19);
                        jwb.X(textView, lvb.u7, hvbVar);
                        textView.setTypeface(Typeface.DEFAULT);
                        textView.setTextSize(1, 15.0f);
                    }
                    i4++;
                }
                us4Var4.setTag(Integer.valueOf(lvb.u7));
                this.e.setVisibility(8);
                this.M.setVisibility(8);
                this.F.setVisibility(8);
                this.b.setVisibility(8);
                this.y.setVisibility(8);
                this.b0.setVisibility(8);
                this.x.setVisibility(0);
                this.x.d();
                this.F.setContentDescription(ag6.M0(2131754896, null));
                s7 s7Var = this.G;
                if (s7Var != null) {
                    s7Var.setVisibility(8);
                    this.G.setTag(null);
                }
                this.d.setLayoutParams(j0f.d(-1, 36.0f, 51, 35.0f, 0.0f, 36.0f, 0.0f));
                return;
            }
            if (i == 0 || i == 2) {
                this.w.setBackground(lvb.L0(false));
                this.r.setBackgroundColor(0);
                this.r.setTag(Integer.valueOf(lvb.v7));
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
                    us4Var = this.d;
                    if (i5 >= 2) {
                        break;
                    }
                    TextView textView2 = i5 == 0 ? us4Var.getTextView() : us4Var.getNextTextView();
                    if (textView2 != null) {
                        textView2.setGravity(19);
                        jwb.X(textView2, lvb.u7, hvbVar);
                        textView2.setTypeface(Typeface.DEFAULT);
                        textView2.setTextSize(1, 15.0f);
                    }
                    i5++;
                }
                us4Var.setTag(Integer.valueOf(lvb.u7));
                ImageView imageView = this.b;
                if (i == 6) {
                    imageView.setLayoutParams(j0f.d(36, 36.0f, 51, 8.0f, 0.0f, 0.0f, 0.0f));
                    this.d.setLayoutParams(j0f.d(-1, 36.0f, 51, 51.0f, 0.0f, 36.0f, 0.0f));
                    this.F.setVisibility(8);
                    return;
                } else {
                    if (i != 0) {
                        imageView.setLayoutParams(j0f.d(36, 36.0f, 51, 8.0f, 0.0f, 0.0f, 0.0f));
                        this.d.setLayoutParams(j0f.d(-1, 36.0f, 51, 51.0f, 0.0f, 36.0f, 0.0f));
                        this.F.setContentDescription(ag6.M0(2131754750, null));
                        return;
                    }
                    imageView.setLayoutParams(j0f.d(36, 36.0f, 51, 3.0f, 0.0f, 0.0f, 0.0f));
                    this.d.setLayoutParams(j0f.d(-1, 36.0f, 51, 37.0f, 0.0f, 36.0f, 0.0f));
                    h();
                    s7 s7Var2 = this.G;
                    if (s7Var2 != null) {
                        s7Var2.setVisibility(0);
                        this.G.setTag(1);
                    }
                    this.F.setContentDescription(ag6.M0(2131754896, null));
                    return;
                }
            }
            if (i == 4) {
                this.w.setBackground(lvb.L0(false));
                this.r.setBackgroundColor(0);
                this.r.setTag(Integer.valueOf(lvb.v7));
                this.y.setVisibility(8);
                this.e.setVisibility(0);
                int i6 = 0;
                while (true) {
                    us4Var3 = this.d;
                    if (i6 >= 2) {
                        break;
                    }
                    TextView textView3 = i6 == 0 ? us4Var3.getTextView() : us4Var3.getNextTextView();
                    if (textView3 != null) {
                        textView3.setGravity(51);
                        jwb.X(textView3, lvb.t7, hvbVar);
                        textView3.setTypeface(pl.o());
                        textView3.setTextSize(1, 15.0f);
                    }
                    i6++;
                }
                us4Var3.setTag(Integer.valueOf(lvb.t7));
                this.d.setPadding(0, 0, this.N, 0);
                this.x.setVisibility(8);
                this.x.i();
                l02 l02Var = this.n;
                this.b0.setVisibility(!((l02Var == null || l02Var.getGroupCall() == null || l02Var.getGroupCall().b == null || !l02Var.getGroupCall().b.rtmp_stream) ? false : true) ? 0 : 8);
                if (this.b0.getVisibility() != 8) {
                    o(false);
                } else {
                    this.d.setTranslationX(-pl.M(36.0f));
                    this.e.setTranslationX(-pl.M(36.0f));
                }
                this.F.setVisibility(8);
                this.b.setVisibility(8);
                s7 s7Var3 = this.G;
                if (s7Var3 != null) {
                    s7Var3.setVisibility(8);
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
                u89 u89Var = this.E;
                u89Var.J(u89Var.f - 1, false, true);
                this.y.invalidate();
                this.r.setBackground(null);
                this.r.setBackgroundColor(0);
                this.x.setVisibility(8);
                this.x.i();
                ArrayList arrayList2 = lvb.E0().l;
                if (!arrayList2.contains(this)) {
                    arrayList2.add(this);
                }
                if (!dc1Var.u) {
                    dc1Var.u = true;
                    dc1Var.t = SystemClock.elapsedRealtime();
                    yi2.d().a(60, dc1Var.F);
                }
                invalidate();
                int i7 = 0;
                while (true) {
                    us4Var2 = this.d;
                    if (i7 >= 2) {
                        break;
                    }
                    TextView textView4 = i7 == 0 ? us4Var2.getTextView() : us4Var2.getNextTextView();
                    if (textView4 != null) {
                        textView4.setGravity(19);
                        jwb.X(textView4, lvb.A7, hvbVar);
                        textView4.setTypeface(pl.o());
                        textView4.setTextSize(1, 14.0f);
                    }
                    i7++;
                }
                us4Var2.setTag(Integer.valueOf(lvb.A7));
                this.F.setVisibility(8);
                this.b.setVisibility(8);
                this.e.setVisibility(8);
                this.M.setVisibility(8);
                this.d.setLayoutParams(j0f.d(-2, -2.0f, 17, 0.0f, 0.0f, 0.0f, 0.0f));
                this.d.setPadding(pl.M(88.0f), 0, pl.M(88.0f) + this.N, 0);
                s7 s7Var4 = this.G;
                if (s7Var4 != null) {
                    s7Var4.setVisibility(8);
                    this.G.setTag(null);
                    return;
                }
                return;
            }
            return;
        }
        this.w.setBackground(lvb.L0(false));
        this.r.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{lvb.v0(lvb.el, hvbVar), lvb.v0(lvb.fl, hvbVar)}));
        this.r.setTag(null);
        this.e.setVisibility(8);
        this.M.setVisibility(8);
        this.F.setVisibility(8);
        this.b.setVisibility(8);
        this.y.setVisibility(8);
        this.x.setVisibility(8);
        this.x.i();
        this.b0.setVisibility(8);
        this.d.setTag(Integer.valueOf(lvb.A7));
        while (true) {
            us4 us4Var5 = this.d;
            if (i3 >= 2) {
                us4Var5.setLayoutParams(j0f.d(-2, -2.0f, 17, 0.0f, -1.0f, 0.0f, 0.0f));
                return;
            }
            TextView textView5 = i3 == 0 ? us4Var5.getTextView() : us4Var5.getNextTextView();
            if (textView5 != null) {
                textView5.setGravity(19);
                jwb.X(textView5, lvb.A7, hvbVar);
                textView5.setTypeface(pl.o());
                textView5.setTextSize(1, 15.0f);
            }
            i3++;
        }
    }

    public void setDelegate(ys4 ys4Var) {
        this.p0 = ys4Var;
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
        x89 x89Var = this.x;
        if (x89Var != null) {
            x89Var.setTranslationX(f);
        }
        us4 us4Var = this.d;
        if (us4Var != null) {
            us4Var.setTranslationX(f);
        }
        us4 us4Var2 = this.e;
        if (us4Var2 != null) {
            us4Var2.setTranslationX(f);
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

    @Override // evb
    public final void updateColors() {
        ofc[] ofcVarArr;
        dc1 dc1Var = this.a;
        int i = dc1Var.A;
        if (i >= 0) {
            dc1Var.E = 1.0f;
            dc1Var.a(dc1.e(i));
        }
        int i2 = !i(MediaController.z().A(this.W), 1.0f) ? lvb.Hi : lvb.x7;
        hvb hvbVar = this.q0;
        int v0 = lvb.v0(i2, hvbVar);
        ewa ewaVar = this.H;
        if (ewaVar != null) {
            ewaVar.a.u(v0);
            Paint paint = ewaVar.b;
            if (paint != null) {
                paint.setColor(v0);
            }
        }
        s7 s7Var = this.G;
        if (s7Var != null) {
            Drawable background = s7Var.getBackground();
            if (background == null || background != this.E0) {
                s7 s7Var2 = this.G;
                fg0 f0 = lvb.f0(436207615 & v0, 1, pl.M(14.0f));
                this.E0 = f0;
                s7Var2.setBackground(f0);
                this.J0 = v0;
            } else if (v0 != this.J0) {
                this.J0 = v0;
                lvb.F1(background, v0 & 436207615, true);
            }
        }
        if (this.b != null) {
            int v02 = lvb.v0(lvb.w7, hvbVar);
            if (this.F0 == null || v02 != this.H0) {
                ImageView imageView = this.b;
                this.H0 = v02;
                PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(v02, PorterDuff.Mode.MULTIPLY);
                this.F0 = porterDuffColorFilter;
                imageView.setColorFilter(porterDuffColorFilter);
            }
        }
        if (this.F != null) {
            int v03 = lvb.v0(lvb.x7, hvbVar);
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
                us4 us4Var = this.e;
                TextView textView = i3 == 0 ? us4Var.getTextView() : us4Var.getNextTextView();
                if (textView != null) {
                    textView.setTextColor(lvb.v0(lvb.x7, hvbVar));
                }
                i3++;
            }
        }
        us4 us4Var2 = this.d;
        if (us4Var2 != null) {
            Object tag = us4Var2.getTag();
            if (tag instanceof Integer) {
                int intValue = ((Integer) tag).intValue();
                int i4 = 0;
                while (i4 < 2) {
                    us4 us4Var3 = this.d;
                    TextView textView2 = i4 == 0 ? us4Var3.getTextView() : us4Var3.getNextTextView();
                    if (textView2 != null) {
                        textView2.setTextColor(lvb.v0(intValue, hvbVar));
                        CharSequence text = textView2.getText();
                        if ((text instanceof Spanned) && (ofcVarArr = (ofc[]) ((Spanned) text).getSpans(0, text.length(), ofc.class)) != null) {
                            for (ofc ofcVar : ofcVarArr) {
                                ofcVar.b = lvb.v0(lvb.t7, hvbVar);
                            }
                        }
                    }
                    i4++;
                }
            }
        }
    }

    @Override // evb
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

    public FragmentContextView(Context context, rl3 rl3Var, boolean z) {
        this(context, rl3Var, null, z, null);
    }
}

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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public class FragmentContextView extends FrameLayout implements as7, VoIPService.StateListener, GroupCallMessagesController.CallMessageListener, ptb {
    public static final float[] W0 = {0.5f, 1.0f, 1.2f, 1.5f, 1.7f, 2.0f};
    public boolean A0;
    public fk5 B0;
    public ViewGroup C0;
    public long D0;
    public l79 E;
    public eg0 E0;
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
    public cy0 M;
    public float M0;
    public int N;
    public float N0;
    public gf1 O;
    public boolean O0;
    public boolean P;
    public boolean P0;
    public int Q;
    public final Paint Q0;
    public t87 R;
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
    public final cc1 a;
    public boolean a0;
    public ImageView b;
    public gd0 b0;
    public sk8 c;
    public Paint c0;
    public ls4 d;
    public LinearGradient d0;
    public ls4 e;
    public Matrix e0;
    public AnimatorSet f;
    public int f0;
    public TextPaint g0;
    public final org.telegram.ui.ActionBar.e h;
    public boolean h0;
    public boolean i0;
    public final tn j0;
    public t51 k0;
    public boolean l0;
    public final js4 m0;
    public final l02 n;
    public final int n0;
    public final boolean o0;
    public ps4 p0;
    public final stb q0;
    public ks4 r;
    public boolean r0;
    public b6 s;
    public int s0;
    public final fw3 t0;
    public final bo u0;
    public final bo v0;
    public View w;
    public boolean w0;
    public o79 x;
    public boolean x0;
    public ns4 y;
    public boolean y0;
    public boolean z0;

    /* JADX WARN: Multi-variable type inference failed */
    public FragmentContextView(Context context, org.telegram.ui.ActionBar.e eVar, FrameLayout frameLayout, boolean z, stb stbVar) {
        super(context);
        this.a = new cc1();
        this.J = new p7[6];
        this.Q = -1;
        this.U = -1;
        this.a0 = true;
        this.j0 = new tn(false, true, true);
        this.m0 = new js4(this);
        this.n0 = ygc.t0;
        this.s0 = -1;
        this.t0 = new fw3(this, (byte) 9);
        this.u0 = new bo((int[]) null);
        this.v0 = new bo(new int[]{es7.C});
        this.K0 = new bs7[4];
        this.Q0 = new Paint(1);
        this.S0 = 0;
        this.U0 = new hg9(new es4(this), j63.h, 450L);
        this.V0 = 0;
        this.q0 = stbVar;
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
        stb stbVar = this.q0;
        return i == 4 ? xtb.v0(xtb.t7, stbVar) : (i == 1 || i == 3) ? xtb.v0(xtb.A7, stbVar) : xtb.v0(xtb.u7, stbVar);
    }

    public static boolean i(float f, float f2) {
        return Math.abs(f - f2) < 0.05f;
    }

    public static boolean j() {
        t87 t87Var = MediaController.y().v0;
        return t87Var != null && t87.Q4(t87Var.k);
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
        boolean d = me5.d();
        l02 l02Var = this.n;
        if (d) {
            z2 = false;
        } else {
            z2 = (ed5.p5 || !this.a0 || sharedInstance == null || sharedInstance.isHangingUp()) ? false : true;
            if (sharedInstance != null && (le2Var = sharedInstance.groupCall) != null && (le2Var.b instanceof TLRPC.TL_groupCallDiscarded)) {
                z2 = false;
            }
            if (j() || ed5.p5 || !this.a0 || z2 || l02Var == null || (groupCall = l02Var.getGroupCall()) == null || !groupCall.A()) {
                z3 = false;
                bo boVar = this.u0;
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
                            boVar.d();
                            AnimatorSet animatorSet2 = new AnimatorSet();
                            this.f = animatorSet2;
                            animatorSet2.playTogether(ObjectAnimator.ofFloat(this, "topPadding", 0.0f));
                            this.f.setDuration(220L);
                            this.f.setInterpolator(j63.f);
                            this.f.addListener(new is4(this, b));
                            this.f.start();
                        }
                    } else if (z5 && ((i = this.U) == -1 || i == 4 || i == 3 || i == 1)) {
                        this.T = false;
                        setVisibility(8);
                    }
                    if (!z4 || l02Var == null || !l02Var.L() || me5.d()) {
                        return;
                    }
                    wt2.v(null, 2131748898, b41.b0(eVar), R.raw.linkbroken, 36);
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
                    boVar.d();
                    AnimatorSet animatorSet4 = new AnimatorSet();
                    this.f = animatorSet4;
                    animatorSet4.playTogether(ObjectAnimator.ofFloat(this, "topPadding", 0.0f));
                    this.f.setDuration(220L);
                    this.f.setInterpolator(j63.f);
                    this.f.addListener(new is4(this, (byte) 9));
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
                            this.g0.setTextSize(ol.M(14.0f));
                            this.g0.setTypeface(ol.o());
                            Paint paint = new Paint(1);
                            this.c0 = paint;
                            paint.setColor(-1);
                            this.e0 = new Matrix();
                        }
                        this.h0 = true;
                        pf6.M0(2131743078, null);
                        TLRPC.GroupCall groupCall3 = groupCall2.b;
                        this.i0 = groupCall3 != null && groupCall3.schedule_start_subscribed;
                        this.M.setVisibility(8);
                        if (TextUtils.isEmpty(groupCall2.b.title)) {
                            boolean W = ne2.W(f);
                            ls4 ls4Var = this.d;
                            if (W) {
                                ls4Var.b(pf6.M0(2131743099, null), false);
                            } else {
                                ls4Var.b(pf6.M0(2131742978, null), false);
                            }
                        } else {
                            this.d.b(groupCall2.b.title, false);
                        }
                        this.e.b(pf6.W(4, groupCall2.b.schedule_date, true), false);
                        if (!this.l0) {
                            this.l0 = true;
                            this.m0.run();
                        }
                    } else {
                        this.h0 = false;
                        this.M.setVisibility(0);
                        this.M.setText(pf6.M0(2131743080, null));
                        if (!TextUtils.isEmpty(groupCall2.b.title)) {
                            this.d.b(groupCall2.b.title, false);
                        } else if (groupCall2.b.rtmp_stream) {
                            this.d.b(pf6.M0(2131743085, null), false);
                        } else {
                            boolean W2 = ne2.W(f);
                            ls4 ls4Var2 = this.d;
                            if (W2) {
                                ls4Var2.b(pf6.M0(2131743085, null), false);
                            } else {
                                ls4Var2.b(pf6.M0(2131742944, null), false);
                            }
                        }
                        TLRPC.GroupCall groupCall4 = groupCall2.b;
                        int i5 = groupCall4.participants_count;
                        ls4 ls4Var3 = this.e;
                        boolean z7 = groupCall4.rtmp_stream;
                        if (i5 == 0) {
                            ls4Var3.b(pf6.M0(z7 ? 2131743173 : 2131748357, null), false);
                        } else {
                            ls4Var3.b(pf6.G(i5, z7 ? "ViewersWatching" : "Participants", new Object[0]), false);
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
                    setTopPadding(ol.N(getStyleHeight()));
                    n();
                } else {
                    AnimatorSet animatorSet5 = this.f;
                    if (animatorSet5 != null) {
                        animatorSet5.cancel();
                        this.f = null;
                    }
                    this.f = new AnimatorSet();
                    this.v0.d();
                    this.f.playTogether(ObjectAnimator.ofFloat(this, "topPadding", ol.N(getStyleHeight())));
                    this.f.setDuration(220L);
                    this.f.setInterpolator(j63.f);
                    this.f.addListener(new is4(this, (byte) 10));
                    this.f.start();
                }
                this.T = true;
                setVisibility(0);
                return;
            }
            z2 = true;
        }
        z3 = z2;
        bo boVar2 = this.u0;
        byte b2 = 8;
        if (z2) {
        }
    }

    public final void b() {
        if (this.r != null) {
            return;
        }
        Context context = getContext();
        ks4 ks4Var = new ks4(this, context);
        this.r = ks4Var;
        this.k0 = new t51(ks4Var);
        int i = ol.q.x;
        tn tnVar = this.j0;
        tnVar.N = i;
        tnVar.B = 0.4f;
        tnVar.setCallback(ks4Var);
        tnVar.u(-1);
        tnVar.w(ol.M(14.0f));
        tnVar.x(ol.o());
        addView(this.r, tye.d(-1, 36.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        View view = new View(context);
        this.w = view;
        this.r.addView(view, tye.c(-1.0f, -1));
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        ImageView imageView2 = this.b;
        int i2 = xtb.w7;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        stb stbVar = this.q0;
        vub.s(imageView2, i2, stbVar, mode);
        ImageView imageView3 = this.b;
        sk8 sk8Var = new sk8(16);
        this.c = sk8Var;
        imageView3.setImageDrawable(sk8Var);
        final byte b = 1;
        this.b.setBackground(xtb.f0(xtb.v0(i2, stbVar) & 436207615, 1, ol.M(14.0f)));
        addView(this.b, tye.e(36, 36, 51));
        final byte b2 = 2;
        this.b.setOnClickListener(new View.OnClickListener(this) { // from class: fs4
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
                        stb stbVar2 = fragmentContextView.q0;
                        e eVar = fragmentContextView.h;
                        if (fragmentContextView.U == 2) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, stbVar2, eVar.getParentActivity());
                            String M0 = pf6.M0(2131744478, null);
                            pd pdVar = alertDialog$Builder.a;
                            pdVar.S = M0;
                            if (eVar instanceof rl3) {
                                pdVar.U = pf6.M0(2131744480, null);
                            } else {
                                TLRPC.Chat f = l02Var.f();
                                TLRPC.User i4 = l02Var.i();
                                if (f != null) {
                                    pdVar.U = ol.T2(pf6.a0("StopLiveLocationAlertToGroupText", null, 2131744479, f.title));
                                } else if (i4 != null) {
                                    pdVar.U = ol.T2(pf6.a0("StopLiveLocationAlertToUserText", null, 2131744477, mhc.k(i4, true)));
                                } else {
                                    pdVar.U = pf6.M0(2131754105, null);
                                }
                            }
                            alertDialog$Builder.j(pf6.M0(2131744484, null), new es4(fragmentContextView));
                            alertDialog$Builder.g(pf6.M0(2131752562, null), null);
                            alertDialog$Builder.o();
                            TextView textView = (TextView) pdVar.c(-1);
                            if (textView != null) {
                                vub.X(textView, xtb.q7, stbVar2);
                                break;
                            }
                        } else {
                            MediaController.y().m(true, true, false, false);
                            break;
                        }
                        break;
                    case 1:
                        float[] fArr2 = FragmentContextView.W0;
                        l02 l02Var2 = fragmentContextView.n;
                        stb stbVar3 = fragmentContextView.q0;
                        e eVar2 = fragmentContextView.h;
                        int i5 = fragmentContextView.U;
                        if (i5 == 6) {
                            xd6 xd6Var = xd6.N;
                            if (xd6Var != null) {
                                long j2 = xd6Var.b;
                                int i6 = xd6Var.e;
                                if (i6 != ygc.t0) {
                                    LaunchActivity launchActivity = LaunchActivity.H1;
                                    if (launchActivity != null) {
                                        launchActivity.N0(i6);
                                    }
                                }
                                e S = LaunchActivity.S();
                                if (S != null && (t = zg7.s1(i6).O1().t(xd6Var.c, j2)) != null) {
                                    t.dialogId = j2;
                                    S.getOrCreateStoryViewer(i6).E(i6, fragmentContextView.getContext(), t, null);
                                    break;
                                }
                            }
                        } else if (i5 == 0) {
                            t87 t87Var = MediaController.y().v0;
                            if (eVar2 != null && t87Var != null) {
                                if (t87Var.I3()) {
                                    Activity X = ol.X(fragmentContextView.getContext());
                                    if (X instanceof LaunchActivity) {
                                        new f30(X, stbVar3).show();
                                        break;
                                    } else if (ol.D1(LaunchActivity.H1)) {
                                        new f30(LaunchActivity.H1, stbVar3).show();
                                        break;
                                    }
                                } else if (t87.B0(t87Var.k) == (l02Var2 != null ? l02Var2.a() : 0L)) {
                                    fragmentContextView.n.k(t87Var.e1(), 0, false, 0, true, 0);
                                    break;
                                } else {
                                    long B0 = t87.B0(t87Var.k);
                                    Bundle bundle = new Bundle();
                                    if (uh3.B(B0)) {
                                        bundle.putInt("enc_id", (int) (B0 & 4294967295L));
                                    } else if (uh3.D(B0)) {
                                        bundle.putLong("user_id", B0);
                                    } else {
                                        bundle.putLong("chat_id", -B0);
                                    }
                                    bundle.putInt("message_id", t87Var.e1());
                                    eVar2.presentFragment(new bw1(bundle), eVar2 instanceof bw1);
                                    break;
                                }
                            }
                        } else if (i5 == 1) {
                            fragmentContextView.getContext().startActivity(new Intent(fragmentContextView.getContext(), (Class<?>) LaunchActivity.class).setAction("voip"));
                            break;
                        } else if (i5 == 2) {
                            int i7 = ygc.t0;
                            if (l02Var2 != null) {
                                j = l02Var2.a();
                                i3 = eVar2.getCurrentAccount();
                            } else {
                                if (jh6.g() == 1) {
                                    for (int i8 = 0; i8 < 4; i8++) {
                                        if (!jh6.f(i8).J.isEmpty()) {
                                            ih6 ih6Var = (ih6) jh6.f(i8).J.get(0);
                                            j = ih6Var.a;
                                            i3 = ih6Var.h.K1;
                                        }
                                    }
                                }
                                i3 = i7;
                                j = 0;
                            }
                            if (j != 0) {
                                fragmentContextView.k(jh6.f(i3).h(j));
                                break;
                            } else {
                                eVar2.showDialog(new tpa(fragmentContextView.getContext(), new es4(fragmentContextView), stbVar3));
                                break;
                            }
                        } else if (i5 != 3) {
                            if (i5 != 4) {
                                if (i5 == 5) {
                                    bw1 bw1Var = (bw1) eVar2;
                                    if (eVar2.getSendMessagesHelper().A(bw1Var.a()) != null) {
                                        ys5 ys5Var = new ys5(fragmentContextView.getContext(), null, bw1Var, stbVar3);
                                        ys5Var.G0 = new o1(fragmentContextView, (byte) 22);
                                        eVar2.showDialog(ys5Var);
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
                                brc.l(M02, null, false, Boolean.valueOf(z), eVar2.getParentActivity(), eVar2, eVar2.getAccountInstance());
                                break;
                            }
                        } else if (VoIPService.getSharedInstance() != null && (fragmentContextView.getContext() instanceof LaunchActivity)) {
                            ed5.N0((LaunchActivity) fragmentContextView.getContext(), k5.a(VoIPService.getSharedInstance().getAccount()), null, null, false, null);
                            break;
                        }
                        break;
                    case 2:
                        float[] fArr3 = FragmentContextView.W0;
                        if (fragmentContextView.U == 0) {
                            if (MediaController.y().F()) {
                                MediaController.y().U(MediaController.y().v0);
                                break;
                            } else {
                                MediaController.y().T(MediaController.y().v0, true);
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
                            if (fragmentContextView.E.K(fragmentContextView.P ? 15 : 29)) {
                                boolean z3 = fragmentContextView.P;
                                l79 l79Var = fragmentContextView.E;
                                if (z3) {
                                    l79Var.H(0);
                                } else {
                                    l79Var.H(14);
                                }
                            }
                            fragmentContextView.y.d();
                            xtb.E0().c(true);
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
        vub.B(this.x, xtb.K(ol.M(22.0f), xtb.v0(i2, stbVar)), vub.M(i2), stbVar);
        addView(this.x, tye.d(22, 22.0f, 51, 7.0f, 7.0f, 0.0f, 0.0f));
        final byte b3 = 0;
        ls4 ls4Var = new ls4(this, context, context, b3);
        this.d = ls4Var;
        addView(ls4Var, tye.d(-1, 36.0f, 51, 35.0f, 0.0f, 36.0f, 0.0f));
        ls4 ls4Var2 = new ls4(this, context, context, b);
        this.e = ls4Var2;
        addView(ls4Var2, tye.d(-1, 36.0f, 51, 35.0f, 10.0f, 36.0f, 0.0f));
        gf1 gf1Var = new gf1();
        this.O = gf1Var;
        gf1Var.g = 1.0f;
        gf1Var.j = false;
        final byte b4 = 3;
        cy0 cy0Var = new cy0((byte) 3, context, this);
        this.M = cy0Var;
        cy0Var.setText(pf6.M0(2131743080, null));
        vub.X(this.M, xtb.Ji, stbVar);
        cy0 cy0Var2 = this.M;
        int M = ol.M(16.0f);
        int i3 = xtb.Fi;
        int v0 = xtb.v0(i3, stbVar);
        int i4 = xtb.Hi;
        int v02 = xtb.v0(i4, stbVar);
        vub.R(cy0Var2, xtb.i0(M, M, M, M, v0, v02, v02), vub.M(i3), vub.M(i4), stbVar);
        this.M.setTextSize(1, 14.0f);
        this.M.setTypeface(ol.o());
        this.M.setGravity(17);
        this.M.setPadding(ol.M(14.0f), 0, ol.M(14.0f), 0);
        addView(this.M, tye.d(-2, 28.0f, 53, 0.0f, 10.0f, 14.0f, 0.0f));
        this.M.setOnClickListener(new View.OnClickListener(this) { // from class: fs4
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
                        stb stbVar2 = fragmentContextView.q0;
                        e eVar = fragmentContextView.h;
                        if (fragmentContextView.U == 2) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, stbVar2, eVar.getParentActivity());
                            String M0 = pf6.M0(2131744478, null);
                            pd pdVar = alertDialog$Builder.a;
                            pdVar.S = M0;
                            if (eVar instanceof rl3) {
                                pdVar.U = pf6.M0(2131744480, null);
                            } else {
                                TLRPC.Chat f = l02Var.f();
                                TLRPC.User i42 = l02Var.i();
                                if (f != null) {
                                    pdVar.U = ol.T2(pf6.a0("StopLiveLocationAlertToGroupText", null, 2131744479, f.title));
                                } else if (i42 != null) {
                                    pdVar.U = ol.T2(pf6.a0("StopLiveLocationAlertToUserText", null, 2131744477, mhc.k(i42, true)));
                                } else {
                                    pdVar.U = pf6.M0(2131754105, null);
                                }
                            }
                            alertDialog$Builder.j(pf6.M0(2131744484, null), new es4(fragmentContextView));
                            alertDialog$Builder.g(pf6.M0(2131752562, null), null);
                            alertDialog$Builder.o();
                            TextView textView = (TextView) pdVar.c(-1);
                            if (textView != null) {
                                vub.X(textView, xtb.q7, stbVar2);
                                break;
                            }
                        } else {
                            MediaController.y().m(true, true, false, false);
                            break;
                        }
                        break;
                    case 1:
                        float[] fArr2 = FragmentContextView.W0;
                        l02 l02Var2 = fragmentContextView.n;
                        stb stbVar3 = fragmentContextView.q0;
                        e eVar2 = fragmentContextView.h;
                        int i5 = fragmentContextView.U;
                        if (i5 == 6) {
                            xd6 xd6Var = xd6.N;
                            if (xd6Var != null) {
                                long j2 = xd6Var.b;
                                int i6 = xd6Var.e;
                                if (i6 != ygc.t0) {
                                    LaunchActivity launchActivity = LaunchActivity.H1;
                                    if (launchActivity != null) {
                                        launchActivity.N0(i6);
                                    }
                                }
                                e S = LaunchActivity.S();
                                if (S != null && (t = zg7.s1(i6).O1().t(xd6Var.c, j2)) != null) {
                                    t.dialogId = j2;
                                    S.getOrCreateStoryViewer(i6).E(i6, fragmentContextView.getContext(), t, null);
                                    break;
                                }
                            }
                        } else if (i5 == 0) {
                            t87 t87Var = MediaController.y().v0;
                            if (eVar2 != null && t87Var != null) {
                                if (t87Var.I3()) {
                                    Activity X = ol.X(fragmentContextView.getContext());
                                    if (X instanceof LaunchActivity) {
                                        new f30(X, stbVar3).show();
                                        break;
                                    } else if (ol.D1(LaunchActivity.H1)) {
                                        new f30(LaunchActivity.H1, stbVar3).show();
                                        break;
                                    }
                                } else if (t87.B0(t87Var.k) == (l02Var2 != null ? l02Var2.a() : 0L)) {
                                    fragmentContextView.n.k(t87Var.e1(), 0, false, 0, true, 0);
                                    break;
                                } else {
                                    long B0 = t87.B0(t87Var.k);
                                    Bundle bundle = new Bundle();
                                    if (uh3.B(B0)) {
                                        bundle.putInt("enc_id", (int) (B0 & 4294967295L));
                                    } else if (uh3.D(B0)) {
                                        bundle.putLong("user_id", B0);
                                    } else {
                                        bundle.putLong("chat_id", -B0);
                                    }
                                    bundle.putInt("message_id", t87Var.e1());
                                    eVar2.presentFragment(new bw1(bundle), eVar2 instanceof bw1);
                                    break;
                                }
                            }
                        } else if (i5 == 1) {
                            fragmentContextView.getContext().startActivity(new Intent(fragmentContextView.getContext(), (Class<?>) LaunchActivity.class).setAction("voip"));
                            break;
                        } else if (i5 == 2) {
                            int i7 = ygc.t0;
                            if (l02Var2 != null) {
                                j = l02Var2.a();
                                i32 = eVar2.getCurrentAccount();
                            } else {
                                if (jh6.g() == 1) {
                                    for (int i8 = 0; i8 < 4; i8++) {
                                        if (!jh6.f(i8).J.isEmpty()) {
                                            ih6 ih6Var = (ih6) jh6.f(i8).J.get(0);
                                            j = ih6Var.a;
                                            i32 = ih6Var.h.K1;
                                        }
                                    }
                                }
                                i32 = i7;
                                j = 0;
                            }
                            if (j != 0) {
                                fragmentContextView.k(jh6.f(i32).h(j));
                                break;
                            } else {
                                eVar2.showDialog(new tpa(fragmentContextView.getContext(), new es4(fragmentContextView), stbVar3));
                                break;
                            }
                        } else if (i5 != 3) {
                            if (i5 != 4) {
                                if (i5 == 5) {
                                    bw1 bw1Var = (bw1) eVar2;
                                    if (eVar2.getSendMessagesHelper().A(bw1Var.a()) != null) {
                                        ys5 ys5Var = new ys5(fragmentContextView.getContext(), null, bw1Var, stbVar3);
                                        ys5Var.G0 = new o1(fragmentContextView, (byte) 22);
                                        eVar2.showDialog(ys5Var);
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
                                brc.l(M02, null, false, Boolean.valueOf(z), eVar2.getParentActivity(), eVar2, eVar2.getAccountInstance());
                                break;
                            }
                        } else if (VoIPService.getSharedInstance() != null && (fragmentContextView.getContext() instanceof LaunchActivity)) {
                            ed5.N0((LaunchActivity) fragmentContextView.getContext(), k5.a(VoIPService.getSharedInstance().getAccount()), null, null, false, null);
                            break;
                        }
                        break;
                    case 2:
                        float[] fArr3 = FragmentContextView.W0;
                        if (fragmentContextView.U == 0) {
                            if (MediaController.y().F()) {
                                MediaController.y().U(MediaController.y().v0);
                                break;
                            } else {
                                MediaController.y().T(MediaController.y().v0, true);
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
                            if (fragmentContextView.E.K(fragmentContextView.P ? 15 : 29)) {
                                boolean z3 = fragmentContextView.P;
                                l79 l79Var = fragmentContextView.E;
                                if (z3) {
                                    l79Var.H(0);
                                } else {
                                    l79Var.H(14);
                                }
                            }
                            fragmentContextView.y.d();
                            xtb.E0().c(true);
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
        int i5 = xtb.x7;
        vub.s(imageView5, i5, stbVar, mode);
        this.K.addView(this.L, tye.e(20, 20, 17));
        this.K.setBackground(xtb.f0(xtb.v0(i5, stbVar) & 436207615, 1, ol.M(14.0f)));
        this.K.setContentDescription(pf6.M0(2131743490, null));
        this.K.setOnClickListener(new v10((byte) 7));
        this.K.setVisibility(8);
        addView(this.K, tye.d(36, 36.0f, 53, 0.0f, 0.0f, 36.0f, 0.0f));
        if (!this.o0) {
            h();
        }
        gd0 gd0Var = new gd0(context, false);
        this.b0 = gd0Var;
        gd0Var.setAvatarsTextSize(ol.M(21.0f));
        this.b0.setDelegate(new hs4(this, (byte) 1));
        this.b0.setVisibility(8);
        addView(this.b0, tye.e(es7.s1, 36, 51));
        this.E = new l79(R.raw.voice_muted, ol.M(16.0f), ol.M(20.0f), true, null);
        ns4 ns4Var = new ns4(this, context);
        this.y = ns4Var;
        vub.s(ns4Var, xtb.A7, stbVar, PorterDuff.Mode.SRC_IN);
        this.y.setBackground(xtb.f0(xtb.v0(i5, stbVar) & 436207615, 1, ol.M(14.0f)));
        this.y.setAnimation(this.E);
        this.y.setScaleType(scaleType);
        this.y.setVisibility(8);
        addView(this.y, tye.d(36, 36.0f, 53, 0.0f, 0.0f, 2.0f, 0.0f));
        final byte b5 = 4;
        this.y.setOnClickListener(new View.OnClickListener(this) { // from class: fs4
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
                        stb stbVar2 = fragmentContextView.q0;
                        e eVar = fragmentContextView.h;
                        if (fragmentContextView.U == 2) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, stbVar2, eVar.getParentActivity());
                            String M0 = pf6.M0(2131744478, null);
                            pd pdVar = alertDialog$Builder.a;
                            pdVar.S = M0;
                            if (eVar instanceof rl3) {
                                pdVar.U = pf6.M0(2131744480, null);
                            } else {
                                TLRPC.Chat f = l02Var.f();
                                TLRPC.User i42 = l02Var.i();
                                if (f != null) {
                                    pdVar.U = ol.T2(pf6.a0("StopLiveLocationAlertToGroupText", null, 2131744479, f.title));
                                } else if (i42 != null) {
                                    pdVar.U = ol.T2(pf6.a0("StopLiveLocationAlertToUserText", null, 2131744477, mhc.k(i42, true)));
                                } else {
                                    pdVar.U = pf6.M0(2131754105, null);
                                }
                            }
                            alertDialog$Builder.j(pf6.M0(2131744484, null), new es4(fragmentContextView));
                            alertDialog$Builder.g(pf6.M0(2131752562, null), null);
                            alertDialog$Builder.o();
                            TextView textView = (TextView) pdVar.c(-1);
                            if (textView != null) {
                                vub.X(textView, xtb.q7, stbVar2);
                                break;
                            }
                        } else {
                            MediaController.y().m(true, true, false, false);
                            break;
                        }
                        break;
                    case 1:
                        float[] fArr2 = FragmentContextView.W0;
                        l02 l02Var2 = fragmentContextView.n;
                        stb stbVar3 = fragmentContextView.q0;
                        e eVar2 = fragmentContextView.h;
                        int i52 = fragmentContextView.U;
                        if (i52 == 6) {
                            xd6 xd6Var = xd6.N;
                            if (xd6Var != null) {
                                long j2 = xd6Var.b;
                                int i6 = xd6Var.e;
                                if (i6 != ygc.t0) {
                                    LaunchActivity launchActivity = LaunchActivity.H1;
                                    if (launchActivity != null) {
                                        launchActivity.N0(i6);
                                    }
                                }
                                e S = LaunchActivity.S();
                                if (S != null && (t = zg7.s1(i6).O1().t(xd6Var.c, j2)) != null) {
                                    t.dialogId = j2;
                                    S.getOrCreateStoryViewer(i6).E(i6, fragmentContextView.getContext(), t, null);
                                    break;
                                }
                            }
                        } else if (i52 == 0) {
                            t87 t87Var = MediaController.y().v0;
                            if (eVar2 != null && t87Var != null) {
                                if (t87Var.I3()) {
                                    Activity X = ol.X(fragmentContextView.getContext());
                                    if (X instanceof LaunchActivity) {
                                        new f30(X, stbVar3).show();
                                        break;
                                    } else if (ol.D1(LaunchActivity.H1)) {
                                        new f30(LaunchActivity.H1, stbVar3).show();
                                        break;
                                    }
                                } else if (t87.B0(t87Var.k) == (l02Var2 != null ? l02Var2.a() : 0L)) {
                                    fragmentContextView.n.k(t87Var.e1(), 0, false, 0, true, 0);
                                    break;
                                } else {
                                    long B0 = t87.B0(t87Var.k);
                                    Bundle bundle = new Bundle();
                                    if (uh3.B(B0)) {
                                        bundle.putInt("enc_id", (int) (B0 & 4294967295L));
                                    } else if (uh3.D(B0)) {
                                        bundle.putLong("user_id", B0);
                                    } else {
                                        bundle.putLong("chat_id", -B0);
                                    }
                                    bundle.putInt("message_id", t87Var.e1());
                                    eVar2.presentFragment(new bw1(bundle), eVar2 instanceof bw1);
                                    break;
                                }
                            }
                        } else if (i52 == 1) {
                            fragmentContextView.getContext().startActivity(new Intent(fragmentContextView.getContext(), (Class<?>) LaunchActivity.class).setAction("voip"));
                            break;
                        } else if (i52 == 2) {
                            int i7 = ygc.t0;
                            if (l02Var2 != null) {
                                j = l02Var2.a();
                                i32 = eVar2.getCurrentAccount();
                            } else {
                                if (jh6.g() == 1) {
                                    for (int i8 = 0; i8 < 4; i8++) {
                                        if (!jh6.f(i8).J.isEmpty()) {
                                            ih6 ih6Var = (ih6) jh6.f(i8).J.get(0);
                                            j = ih6Var.a;
                                            i32 = ih6Var.h.K1;
                                        }
                                    }
                                }
                                i32 = i7;
                                j = 0;
                            }
                            if (j != 0) {
                                fragmentContextView.k(jh6.f(i32).h(j));
                                break;
                            } else {
                                eVar2.showDialog(new tpa(fragmentContextView.getContext(), new es4(fragmentContextView), stbVar3));
                                break;
                            }
                        } else if (i52 != 3) {
                            if (i52 != 4) {
                                if (i52 == 5) {
                                    bw1 bw1Var = (bw1) eVar2;
                                    if (eVar2.getSendMessagesHelper().A(bw1Var.a()) != null) {
                                        ys5 ys5Var = new ys5(fragmentContextView.getContext(), null, bw1Var, stbVar3);
                                        ys5Var.G0 = new o1(fragmentContextView, (byte) 22);
                                        eVar2.showDialog(ys5Var);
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
                                brc.l(M02, null, false, Boolean.valueOf(z), eVar2.getParentActivity(), eVar2, eVar2.getAccountInstance());
                                break;
                            }
                        } else if (VoIPService.getSharedInstance() != null && (fragmentContextView.getContext() instanceof LaunchActivity)) {
                            ed5.N0((LaunchActivity) fragmentContextView.getContext(), k5.a(VoIPService.getSharedInstance().getAccount()), null, null, false, null);
                            break;
                        }
                        break;
                    case 2:
                        float[] fArr3 = FragmentContextView.W0;
                        if (fragmentContextView.U == 0) {
                            if (MediaController.y().F()) {
                                MediaController.y().U(MediaController.y().v0);
                                break;
                            } else {
                                MediaController.y().T(MediaController.y().v0, true);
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
                            if (fragmentContextView.E.K(fragmentContextView.P ? 15 : 29)) {
                                boolean z3 = fragmentContextView.P;
                                l79 l79Var = fragmentContextView.E;
                                if (z3) {
                                    l79Var.H(0);
                                } else {
                                    l79Var.H(14);
                                }
                            }
                            fragmentContextView.y.d();
                            xtb.E0().c(true);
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
        vub.s(this.F, i5, stbVar, mode);
        this.F.setBackground(xtb.f0(xtb.v0(i5, stbVar) & 436207615, 1, ol.M(14.0f)));
        this.F.setScaleType(scaleType);
        addView(this.F, tye.d(36, 36.0f, 53, 0.0f, 0.0f, 4.0f, 0.0f));
        this.F.setOnClickListener(new View.OnClickListener(this) { // from class: fs4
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
                        stb stbVar2 = fragmentContextView.q0;
                        e eVar = fragmentContextView.h;
                        if (fragmentContextView.U == 2) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, stbVar2, eVar.getParentActivity());
                            String M0 = pf6.M0(2131744478, null);
                            pd pdVar = alertDialog$Builder.a;
                            pdVar.S = M0;
                            if (eVar instanceof rl3) {
                                pdVar.U = pf6.M0(2131744480, null);
                            } else {
                                TLRPC.Chat f = l02Var.f();
                                TLRPC.User i42 = l02Var.i();
                                if (f != null) {
                                    pdVar.U = ol.T2(pf6.a0("StopLiveLocationAlertToGroupText", null, 2131744479, f.title));
                                } else if (i42 != null) {
                                    pdVar.U = ol.T2(pf6.a0("StopLiveLocationAlertToUserText", null, 2131744477, mhc.k(i42, true)));
                                } else {
                                    pdVar.U = pf6.M0(2131754105, null);
                                }
                            }
                            alertDialog$Builder.j(pf6.M0(2131744484, null), new es4(fragmentContextView));
                            alertDialog$Builder.g(pf6.M0(2131752562, null), null);
                            alertDialog$Builder.o();
                            TextView textView = (TextView) pdVar.c(-1);
                            if (textView != null) {
                                vub.X(textView, xtb.q7, stbVar2);
                                break;
                            }
                        } else {
                            MediaController.y().m(true, true, false, false);
                            break;
                        }
                        break;
                    case 1:
                        float[] fArr2 = FragmentContextView.W0;
                        l02 l02Var2 = fragmentContextView.n;
                        stb stbVar3 = fragmentContextView.q0;
                        e eVar2 = fragmentContextView.h;
                        int i52 = fragmentContextView.U;
                        if (i52 == 6) {
                            xd6 xd6Var = xd6.N;
                            if (xd6Var != null) {
                                long j2 = xd6Var.b;
                                int i6 = xd6Var.e;
                                if (i6 != ygc.t0) {
                                    LaunchActivity launchActivity = LaunchActivity.H1;
                                    if (launchActivity != null) {
                                        launchActivity.N0(i6);
                                    }
                                }
                                e S = LaunchActivity.S();
                                if (S != null && (t = zg7.s1(i6).O1().t(xd6Var.c, j2)) != null) {
                                    t.dialogId = j2;
                                    S.getOrCreateStoryViewer(i6).E(i6, fragmentContextView.getContext(), t, null);
                                    break;
                                }
                            }
                        } else if (i52 == 0) {
                            t87 t87Var = MediaController.y().v0;
                            if (eVar2 != null && t87Var != null) {
                                if (t87Var.I3()) {
                                    Activity X = ol.X(fragmentContextView.getContext());
                                    if (X instanceof LaunchActivity) {
                                        new f30(X, stbVar3).show();
                                        break;
                                    } else if (ol.D1(LaunchActivity.H1)) {
                                        new f30(LaunchActivity.H1, stbVar3).show();
                                        break;
                                    }
                                } else if (t87.B0(t87Var.k) == (l02Var2 != null ? l02Var2.a() : 0L)) {
                                    fragmentContextView.n.k(t87Var.e1(), 0, false, 0, true, 0);
                                    break;
                                } else {
                                    long B0 = t87.B0(t87Var.k);
                                    Bundle bundle = new Bundle();
                                    if (uh3.B(B0)) {
                                        bundle.putInt("enc_id", (int) (B0 & 4294967295L));
                                    } else if (uh3.D(B0)) {
                                        bundle.putLong("user_id", B0);
                                    } else {
                                        bundle.putLong("chat_id", -B0);
                                    }
                                    bundle.putInt("message_id", t87Var.e1());
                                    eVar2.presentFragment(new bw1(bundle), eVar2 instanceof bw1);
                                    break;
                                }
                            }
                        } else if (i52 == 1) {
                            fragmentContextView.getContext().startActivity(new Intent(fragmentContextView.getContext(), (Class<?>) LaunchActivity.class).setAction("voip"));
                            break;
                        } else if (i52 == 2) {
                            int i7 = ygc.t0;
                            if (l02Var2 != null) {
                                j = l02Var2.a();
                                i32 = eVar2.getCurrentAccount();
                            } else {
                                if (jh6.g() == 1) {
                                    for (int i8 = 0; i8 < 4; i8++) {
                                        if (!jh6.f(i8).J.isEmpty()) {
                                            ih6 ih6Var = (ih6) jh6.f(i8).J.get(0);
                                            j = ih6Var.a;
                                            i32 = ih6Var.h.K1;
                                        }
                                    }
                                }
                                i32 = i7;
                                j = 0;
                            }
                            if (j != 0) {
                                fragmentContextView.k(jh6.f(i32).h(j));
                                break;
                            } else {
                                eVar2.showDialog(new tpa(fragmentContextView.getContext(), new es4(fragmentContextView), stbVar3));
                                break;
                            }
                        } else if (i52 != 3) {
                            if (i52 != 4) {
                                if (i52 == 5) {
                                    bw1 bw1Var = (bw1) eVar2;
                                    if (eVar2.getSendMessagesHelper().A(bw1Var.a()) != null) {
                                        ys5 ys5Var = new ys5(fragmentContextView.getContext(), null, bw1Var, stbVar3);
                                        ys5Var.G0 = new o1(fragmentContextView, (byte) 22);
                                        eVar2.showDialog(ys5Var);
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
                                brc.l(M02, null, false, Boolean.valueOf(z), eVar2.getParentActivity(), eVar2, eVar2.getAccountInstance());
                                break;
                            }
                        } else if (VoIPService.getSharedInstance() != null && (fragmentContextView.getContext() instanceof LaunchActivity)) {
                            ed5.N0((LaunchActivity) fragmentContextView.getContext(), k5.a(VoIPService.getSharedInstance().getAccount()), null, null, false, null);
                            break;
                        }
                        break;
                    case 2:
                        float[] fArr3 = FragmentContextView.W0;
                        if (fragmentContextView.U == 0) {
                            if (MediaController.y().F()) {
                                MediaController.y().U(MediaController.y().v0);
                                break;
                            } else {
                                MediaController.y().T(MediaController.y().v0, true);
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
                            if (fragmentContextView.E.K(fragmentContextView.P ? 15 : 29)) {
                                boolean z3 = fragmentContextView.P;
                                l79 l79Var = fragmentContextView.E;
                                if (z3) {
                                    l79Var.H(0);
                                } else {
                                    l79Var.H(14);
                                }
                            }
                            fragmentContextView.y.d();
                            xtb.E0().c(true);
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
        addView(b6Var, tye.d(-1, -2.0f, 48, 96.0f, 3.0f, 96.0f, 0.0f));
        setOnClickListener(new View.OnClickListener(this) { // from class: fs4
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
                        stb stbVar2 = fragmentContextView.q0;
                        e eVar = fragmentContextView.h;
                        if (fragmentContextView.U == 2) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, stbVar2, eVar.getParentActivity());
                            String M0 = pf6.M0(2131744478, null);
                            pd pdVar = alertDialog$Builder.a;
                            pdVar.S = M0;
                            if (eVar instanceof rl3) {
                                pdVar.U = pf6.M0(2131744480, null);
                            } else {
                                TLRPC.Chat f = l02Var.f();
                                TLRPC.User i42 = l02Var.i();
                                if (f != null) {
                                    pdVar.U = ol.T2(pf6.a0("StopLiveLocationAlertToGroupText", null, 2131744479, f.title));
                                } else if (i42 != null) {
                                    pdVar.U = ol.T2(pf6.a0("StopLiveLocationAlertToUserText", null, 2131744477, mhc.k(i42, true)));
                                } else {
                                    pdVar.U = pf6.M0(2131754105, null);
                                }
                            }
                            alertDialog$Builder.j(pf6.M0(2131744484, null), new es4(fragmentContextView));
                            alertDialog$Builder.g(pf6.M0(2131752562, null), null);
                            alertDialog$Builder.o();
                            TextView textView = (TextView) pdVar.c(-1);
                            if (textView != null) {
                                vub.X(textView, xtb.q7, stbVar2);
                                break;
                            }
                        } else {
                            MediaController.y().m(true, true, false, false);
                            break;
                        }
                        break;
                    case 1:
                        float[] fArr2 = FragmentContextView.W0;
                        l02 l02Var2 = fragmentContextView.n;
                        stb stbVar3 = fragmentContextView.q0;
                        e eVar2 = fragmentContextView.h;
                        int i52 = fragmentContextView.U;
                        if (i52 == 6) {
                            xd6 xd6Var = xd6.N;
                            if (xd6Var != null) {
                                long j2 = xd6Var.b;
                                int i6 = xd6Var.e;
                                if (i6 != ygc.t0) {
                                    LaunchActivity launchActivity = LaunchActivity.H1;
                                    if (launchActivity != null) {
                                        launchActivity.N0(i6);
                                    }
                                }
                                e S = LaunchActivity.S();
                                if (S != null && (t = zg7.s1(i6).O1().t(xd6Var.c, j2)) != null) {
                                    t.dialogId = j2;
                                    S.getOrCreateStoryViewer(i6).E(i6, fragmentContextView.getContext(), t, null);
                                    break;
                                }
                            }
                        } else if (i52 == 0) {
                            t87 t87Var = MediaController.y().v0;
                            if (eVar2 != null && t87Var != null) {
                                if (t87Var.I3()) {
                                    Activity X = ol.X(fragmentContextView.getContext());
                                    if (X instanceof LaunchActivity) {
                                        new f30(X, stbVar3).show();
                                        break;
                                    } else if (ol.D1(LaunchActivity.H1)) {
                                        new f30(LaunchActivity.H1, stbVar3).show();
                                        break;
                                    }
                                } else if (t87.B0(t87Var.k) == (l02Var2 != null ? l02Var2.a() : 0L)) {
                                    fragmentContextView.n.k(t87Var.e1(), 0, false, 0, true, 0);
                                    break;
                                } else {
                                    long B0 = t87.B0(t87Var.k);
                                    Bundle bundle = new Bundle();
                                    if (uh3.B(B0)) {
                                        bundle.putInt("enc_id", (int) (B0 & 4294967295L));
                                    } else if (uh3.D(B0)) {
                                        bundle.putLong("user_id", B0);
                                    } else {
                                        bundle.putLong("chat_id", -B0);
                                    }
                                    bundle.putInt("message_id", t87Var.e1());
                                    eVar2.presentFragment(new bw1(bundle), eVar2 instanceof bw1);
                                    break;
                                }
                            }
                        } else if (i52 == 1) {
                            fragmentContextView.getContext().startActivity(new Intent(fragmentContextView.getContext(), (Class<?>) LaunchActivity.class).setAction("voip"));
                            break;
                        } else if (i52 == 2) {
                            int i7 = ygc.t0;
                            if (l02Var2 != null) {
                                j = l02Var2.a();
                                i32 = eVar2.getCurrentAccount();
                            } else {
                                if (jh6.g() == 1) {
                                    for (int i8 = 0; i8 < 4; i8++) {
                                        if (!jh6.f(i8).J.isEmpty()) {
                                            ih6 ih6Var = (ih6) jh6.f(i8).J.get(0);
                                            j = ih6Var.a;
                                            i32 = ih6Var.h.K1;
                                        }
                                    }
                                }
                                i32 = i7;
                                j = 0;
                            }
                            if (j != 0) {
                                fragmentContextView.k(jh6.f(i32).h(j));
                                break;
                            } else {
                                eVar2.showDialog(new tpa(fragmentContextView.getContext(), new es4(fragmentContextView), stbVar3));
                                break;
                            }
                        } else if (i52 != 3) {
                            if (i52 != 4) {
                                if (i52 == 5) {
                                    bw1 bw1Var = (bw1) eVar2;
                                    if (eVar2.getSendMessagesHelper().A(bw1Var.a()) != null) {
                                        ys5 ys5Var = new ys5(fragmentContextView.getContext(), null, bw1Var, stbVar3);
                                        ys5Var.G0 = new o1(fragmentContextView, (byte) 22);
                                        eVar2.showDialog(ys5Var);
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
                                brc.l(M02, null, false, Boolean.valueOf(z), eVar2.getParentActivity(), eVar2, eVar2.getAccountInstance());
                                break;
                            }
                        } else if (VoIPService.getSharedInstance() != null && (fragmentContextView.getContext() instanceof LaunchActivity)) {
                            ed5.N0((LaunchActivity) fragmentContextView.getContext(), k5.a(VoIPService.getSharedInstance().getAccount()), null, null, false, null);
                            break;
                        }
                        break;
                    case 2:
                        float[] fArr3 = FragmentContextView.W0;
                        if (fragmentContextView.U == 0) {
                            if (MediaController.y().F()) {
                                MediaController.y().U(MediaController.y().v0);
                                break;
                            } else {
                                MediaController.y().T(MediaController.y().v0, true);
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
                            if (fragmentContextView.E.K(fragmentContextView.P ? 15 : 29)) {
                                boolean z3 = fragmentContextView.P;
                                l79 l79Var = fragmentContextView.E;
                                if (z3) {
                                    l79Var.H(0);
                                } else {
                                    l79Var.H(14);
                                }
                            }
                            fragmentContextView.y.d();
                            xtb.E0().c(true);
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
            uca A = eVar.getSendMessagesHelper().A(l02Var.a());
            View fragmentView = eVar.getFragmentView();
            if (!z && fragmentView != null && (fragmentView.getParent() == null || ((View) fragmentView.getParent()).getVisibility() != 0)) {
                z = true;
            }
            Dialog visibleDialog = eVar.getVisibleDialog();
            if ((j() || l02Var.o() || ((visibleDialog instanceof ys5) && !((ys5) visibleDialog).I)) && A != null) {
                A = null;
            }
            bo boVar = this.u0;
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
                boVar.d();
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.f = animatorSet2;
                animatorSet2.playTogether(ObjectAnimator.ofFloat(this, "topPadding", 0.0f));
                this.f.setDuration(220L);
                this.f.setInterpolator(j63.f);
                this.f.addListener(new is4(this, b));
                this.f.start();
                return;
            }
            if (this.U != 5 && this.f != null && !z) {
                this.z0 = true;
                return;
            }
            r(5);
            if (z && this.S == 0.0f) {
                setTopPadding(ol.N(getStyleHeight()));
                ps4 ps4Var = this.p0;
                if (ps4Var != null) {
                    ((wka) ps4Var).b(true);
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
                    boVar.d();
                    this.f = new AnimatorSet();
                    ps4 ps4Var2 = this.p0;
                    if (ps4Var2 != null) {
                        ((wka) ps4Var2).b(true);
                    }
                    this.f.playTogether(ObjectAnimator.ofFloat(this, "topPadding", ol.N(getStyleHeight())));
                    this.f.setDuration(200L);
                    this.f.addListener(new is4(this, (byte) 4));
                    this.f.start();
                }
                this.T = true;
                setVisibility(0);
            }
            int i3 = this.Q;
            int i4 = A.l;
            if (i3 != i4) {
                this.Q = i4;
                this.d.b(ol.T2(pf6.a0("ImportUploading", null, 2131748968, Integer.valueOf(i4))), false);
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
        boolean i = z2 ? jh6.g() != 0 : jh6.f(eVar.getCurrentAccount()).i(this.n.a());
        fw3 fw3Var = this.t0;
        if (!i) {
            this.s0 = -1;
            ol.r(fw3Var);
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
                this.f.addListener(new is4(this, (byte) 11));
                this.f.start();
                return;
            }
            return;
        }
        b();
        r(2);
        this.b.setImageDrawable(new dka(getContext(), 1));
        if (z && this.S == 0.0f) {
            setTopPadding(ol.N(getStyleHeight()));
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
                animatorSet4.playTogether(ObjectAnimator.ofFloat(this, "topPadding", ol.N(getStyleHeight())));
                this.f.setDuration(200L);
                this.f.addListener(new is4(this, b));
                this.f.start();
            }
            this.T = true;
            setVisibility(0);
        }
        if (!z2) {
            fw3Var.run();
            f();
            return;
        }
        String M02 = pf6.M0(2131748583, null);
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < 4; i2++) {
            arrayList.addAll(jh6.f(i2).J);
        }
        if (arrayList.size() == 1) {
            ih6 ih6Var = (ih6) arrayList.get(0);
            long B0 = t87.B0(ih6Var.h.k);
            boolean D = uh3.D(B0);
            t87 t87Var = ih6Var.h;
            if (D) {
                G = mhc.k(zg7.s1(t87Var.K1).X1(Long.valueOf(B0)), true);
                M0 = pf6.M0(2131753950, null);
            } else {
                TLRPC.Chat M03 = zg7.s1(t87Var.K1).M0(Long.valueOf(-B0));
                G = M03 != null ? M03.title : "";
                M0 = pf6.M0(2131753949, null);
            }
        } else {
            G = pf6.G(arrayList.size(), "Chats", new Object[0]);
            M0 = pf6.M0(2131753948, null);
        }
        String format = String.format(M0, M02, G);
        int indexOf = format.indexOf(M02);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(format);
        int i3 = 0;
        while (i3 < 2) {
            ls4 ls4Var = this.d;
            TextView textView = i3 == 0 ? ls4Var.getTextView() : ls4Var.getNextTextView();
            if (textView != null) {
                textView.setEllipsize(TextUtils.TruncateAt.END);
            }
            i3++;
        }
        spannableStringBuilder.setSpan(new zdc(ol.o(), xtb.v0(xtb.t7, this.q0)), indexOf, M02.length() + indexOf, 18);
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
            if (callState == 1 || callState == 2 || callState == 6 || callState == 5 || this.y == null || (groupCallParticipant = (TLRPC.GroupCallParticipant) sharedInstance.groupCall.d.f(sharedInstance.getSelfId())) == null || groupCallParticipant.can_self_unmute || !groupCallParticipant.muted || ne2.w(14, sharedInstance.getChat())) {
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
                le2 groupCall = l02Var.getGroupCall();
                if (groupCall != null && this.e != null) {
                    if (groupCall.k()) {
                        this.e.b(pf6.W(4, groupCall.b.schedule_date, true), false);
                    } else {
                        TLRPC.GroupCall groupCall2 = groupCall.b;
                        int i6 = groupCall2.participants_count;
                        ls4 ls4Var = this.e;
                        boolean z = groupCall2.rtmp_stream;
                        if (i6 == 0) {
                            ls4Var.b(pf6.M0(z ? 2131743173 : 2131748357, null), false);
                        } else {
                            ls4Var.b(pf6.G(i6, z ? "ViewersWatching" : "Participants", new Object[0]), false);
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
        cc1 cc1Var = this.a;
        if (i == i8) {
            if (VoIPService.getSharedInstance() == null || VoIPService.getSharedInstance().isMicMute()) {
                this.N0 = 0.0f;
            } else {
                this.N0 = Math.min(8500.0f, ((Float) objArr[0]).floatValue() * 4000.0f) / 8500.0f;
            }
            if (VoIPService.getSharedInstance() != null) {
                xtb.E0().a(Math.max(this.M0, this.N0));
                cc1Var.f(Math.max(this.M0, this.N0));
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
            xtb.E0().a(Math.max(this.M0, this.N0));
            cc1Var.f(Math.max(this.M0, this.N0));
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
        qs4 qs4Var;
        t87 t87Var;
        if (this.r != null) {
            if (!this.R0 || getVisibility() == 0) {
                int i2 = this.U;
                float f12 = 1.0f;
                if (i2 == 3 || i2 == 1) {
                    xtb.E0().c(this.P0);
                    this.a.h(this.P0);
                    getStyleHeight();
                    Typeface typeface = ol.a;
                    q E0 = xtb.E0();
                    float measuredWidth = getMeasuredWidth();
                    float measuredHeight = getMeasuredHeight();
                    Paint paint = E0.m;
                    int i3 = 0;
                    while (true) {
                        qs4[] qs4VarArr = E0.a;
                        if (i3 >= qs4VarArr.length) {
                            break;
                        }
                        qs4 qs4Var2 = qs4VarArr[i3];
                        int i4 = qs4Var2.i;
                        if (i4 == 0) {
                            if (qs4Var2.j != xtb.w0(null, qs4Var2.m, false) || qs4Var2.k != xtb.w0(null, qs4Var2.n, false)) {
                                qs4Var2.a();
                            }
                        } else if (i4 == 1) {
                            if (qs4Var2.j != xtb.w0(null, qs4Var2.o, false) || qs4Var2.k != xtb.w0(null, qs4Var2.p, false)) {
                                qs4Var2.a();
                            }
                        } else if (i4 == 3 && (qs4Var2.j != xtb.w0(null, qs4Var2.q, false) || qs4Var2.k != xtb.w0(null, qs4Var2.r, false))) {
                            qs4Var2.a();
                        }
                        i3++;
                    }
                    boolean z5 = E0.l.size() > 0;
                    if (0.0f <= measuredHeight) {
                        qs4 qs4Var3 = E0.b;
                        if (qs4Var3 != null && (qs4Var = E0.c) != null) {
                            int i5 = qs4Var.i;
                            int i6 = qs4Var3.i;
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
                                                qs4 qs4Var4 = E0.b;
                                                if (qs4Var4 == null) {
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
                                                    Matrix matrix = qs4Var4.h;
                                                    z3 = z2;
                                                    int i9 = qs4Var4.i;
                                                    if (i9 == 2) {
                                                        f5 = measuredWidth;
                                                        z4 = z;
                                                    } else {
                                                        float f26 = qs4Var4.e;
                                                        if (f26 == f24 || qs4Var4.f >= f26) {
                                                            SecureRandom secureRandom = Utilities.b;
                                                            f8 = f25;
                                                            qs4Var4.e = secureRandom.nextInt(700) + 500;
                                                            qs4Var4.f = f24;
                                                            if (qs4Var4.a == -1.0f) {
                                                                z4 = z;
                                                                if (i9 == 3) {
                                                                    f5 = measuredWidth;
                                                                    f9 = 100.0f;
                                                                    qs4Var4.a = ny6.d(secureRandom.nextInt(100), 0.05f, 100.0f, -0.3f);
                                                                    qs4Var4.b = ny6.d(secureRandom.nextInt(100), 0.05f, 100.0f, 0.7f);
                                                                } else {
                                                                    f5 = measuredWidth;
                                                                    f9 = 100.0f;
                                                                    if (i9 == 0) {
                                                                        qs4Var4.a = ny6.d(secureRandom.nextInt(100), 0.2f, 100.0f, -0.3f);
                                                                        qs4Var4.b = ny6.d(secureRandom.nextInt(100), 0.3f, 100.0f, 0.7f);
                                                                    } else {
                                                                        qs4Var4.a = z00.B(secureRandom.nextInt(100), 100.0f, 0.2f, 1.1f);
                                                                        qs4Var4.b = (secureRandom.nextInt(100) * 4.0f) / 100.0f;
                                                                    }
                                                                }
                                                            } else {
                                                                f5 = measuredWidth;
                                                                z4 = z;
                                                                f9 = 100.0f;
                                                            }
                                                            qs4Var4.c = qs4Var4.a;
                                                            qs4Var4.d = qs4Var4.b;
                                                            if (i9 == 3) {
                                                                qs4Var4.a = ny6.d(secureRandom.nextInt(100), 0.05f, f9, -0.3f);
                                                                qs4Var4.b = ny6.d(secureRandom.nextInt(100), 0.05f, f9, 0.7f);
                                                            } else if (i9 == 0) {
                                                                qs4Var4.a = ny6.d(secureRandom.nextInt(100), 0.2f, f9, -0.3f);
                                                                qs4Var4.b = ny6.d(secureRandom.nextInt(100), 0.3f, f9, 0.7f);
                                                            } else {
                                                                qs4Var4.a = z00.B(secureRandom.nextInt(100), f9, 0.2f, 1.1f);
                                                                qs4Var4.b = (secureRandom.nextInt(100) * 4.0f) / f9;
                                                            }
                                                        } else {
                                                            f8 = f25;
                                                            f5 = measuredWidth;
                                                            z4 = z;
                                                        }
                                                        float f27 = j;
                                                        float f28 = (f27 * 0.02f * f8) + (f27 * f3) + qs4Var4.f;
                                                        qs4Var4.f = f28;
                                                        float f29 = qs4Var4.e;
                                                        if (f28 > f29) {
                                                            qs4Var4.f = f29;
                                                            f28 = f29;
                                                        }
                                                        float interpolation = j63.g.getInterpolation(f28 / f29);
                                                        float f30 = i8;
                                                        float f31 = qs4Var4.c;
                                                        float f32 = ((((qs4Var4.a - f31) * interpolation) + f31) * f30) - 200.0f;
                                                        float f33 = qs4Var4.d;
                                                        float f34 = ((((qs4Var4.b - f33) * interpolation) + f33) * i7) - 200.0f;
                                                        float f35 = (f30 / 400.0f) * ((i9 == 0 || i9 == 3) ? 3.0f : 1.5f);
                                                        matrix.reset();
                                                        matrix.postTranslate(f32, f34);
                                                        matrix.postScale(f35, f35, f32 + 200.0f, f34 + 200.0f);
                                                        qs4Var4.g.setLocalMatrix(matrix);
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
                                                qs4 qs4Var5 = E0.c;
                                                if (qs4Var5 == null) {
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
                                                    qs4Var5.b(paint);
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
                                                E0.n.addCircle(f5 - ol.M(18.0f), cq1.z(measuredHeight, f10, 2.0f, f10), jg4.z(f37, f36, 1.1f, f7), Path.Direction.CW);
                                                canvas.save();
                                                canvas.clipPath(E0.n);
                                                measuredWidth = f37;
                                                j2 = j;
                                                f11 = 0.0f;
                                                canvas.drawRoundRect(f36, f10, measuredWidth, measuredHeight, ol.M(18.0f), ol.M(18.0f), paint);
                                                canvas.restore();
                                            } else {
                                                j2 = j;
                                                f10 = f2;
                                                measuredWidth = f5;
                                                f11 = 0.0f;
                                                canvas.drawRoundRect(f6, f10, measuredWidth, measuredHeight, ol.M(18.0f), ol.M(18.0f), paint);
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
                if (this.U == 0 && (t87Var = MediaController.y().v0) != null) {
                    float f38 = -ol.O(f);
                    float S1 = ol.S1(f38, ol.O(f) + getMeasuredWidth(), t87Var.b0);
                    float measuredHeight2 = getMeasuredHeight();
                    float O = measuredHeight2 - ol.O(2.0f);
                    int v0 = xtb.v0(xtb.Yl, this.q0);
                    Paint paint2 = this.Q0;
                    paint2.setColor(v0);
                    canvas.drawRoundRect(f38, O, S1, measuredHeight2, ol.O(f), ol.O(f), paint2);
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
        xd6 xd6Var = xd6.N;
        bo boVar = this.u0;
        byte b = 6;
        if (xd6Var != null) {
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
                boVar.d();
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.f = animatorSet2;
                animatorSet2.playTogether(ObjectAnimator.ofFloat(this, "topPadding", 0.0f));
                this.f.setDuration(220L);
                this.f.setInterpolator(j63.f);
                this.f.addListener(new is4(this, b));
                this.f.start();
                return;
            }
            r(6);
            if (this.T) {
                setTopPadding(ol.N(getStyleHeight()));
                setVisibility(0);
            } else {
                if (z) {
                    setTopPadding(ol.N(getStyleHeight()));
                    n();
                } else {
                    AnimatorSet animatorSet3 = this.f;
                    if (animatorSet3 != null) {
                        animatorSet3.cancel();
                        this.f = null;
                    }
                    this.f = new AnimatorSet();
                    this.v0.d();
                    this.f.playTogether(ObjectAnimator.ofFloat(this, "topPadding", ol.N(getStyleHeight())));
                    this.f.setDuration(220L);
                    this.f.setInterpolator(j63.f);
                    this.f.addListener(new is4(this, (byte) 7));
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
                    boVar.d();
                    AnimatorSet animatorSet5 = new AnimatorSet();
                    this.f = animatorSet5;
                    animatorSet5.playTogether(ObjectAnimator.ofFloat(this, "topPadding", 0.0f));
                    this.f.setDuration(220L);
                    this.f.setInterpolator(j63.f);
                    this.f.addListener(new is4(this, (byte) 5));
                    this.f.start();
                }
            } else if (z2 && this.U == -1) {
                this.T = false;
                setVisibility(8);
            }
        }
        xd6 xd6Var2 = xd6.N;
        if (xd6Var2 == null || this.U != 6) {
            return;
        }
        ls4 ls4Var = this.d;
        TLRPC.GroupCall groupCall = xd6Var2.s;
        ls4Var.setText(pf6.H(',', "LiveStoryTopPanelWatching", Math.max(1, groupCall != null ? groupCall.participants_count : 0)));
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
        ArrayList arrayList = (ArrayList) jh6.f(currentAccount).c.f(a);
        byte b = 2;
        if (!this.r0) {
            jh6 f = jh6.f(currentAccount);
            am6 am6Var = f.H;
            if (am6Var.h(a) < 0) {
                am6Var.k(a, Boolean.TRUE);
                TLRPC.TL_messages_getRecentLocations tL_messages_getRecentLocations = new TLRPC.TL_messages_getRecentLocations();
                tL_messages_getRecentLocations.peer = f.getMessagesController().j1(a);
                tL_messages_getRecentLocations.limit = 100;
                f.getConnectionsManager().sendRequest(tL_messages_getRecentLocations, new vw2(f, a, b));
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
                    long B1 = t87.B1(message.from_id);
                    if (user == null && B1 != e) {
                        user = zg7.s1(currentAccount).X1(Long.valueOf(B1));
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
            String M0 = pf6.M0(2131748583, null);
            if (i2 == 0) {
                format = M0;
            } else {
                int i4 = i2 - 1;
                if (!jh6.f(currentAccount).i(a)) {
                    int i5 = i;
                    if (i4 != 0) {
                        String k = mhc.k(user, true);
                        String G = pf6.G(i4, "AndOther", new Object[i5]);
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
                    String M02 = pf6.M0(2131752141, null);
                    Object[] objArr3 = new Object[2];
                    objArr3[i] = M0;
                    objArr3[1] = M02;
                    format = String.format("%1$s - %2$s", objArr3);
                } else if (i4 != 1 || user == null) {
                    String M03 = pf6.M0(2131752141, null);
                    int i6 = i;
                    String G2 = pf6.G(i4, "AndOther", new Object[i6]);
                    Object[] objArr4 = new Object[3];
                    objArr4[i6] = M0;
                    objArr4[1] = M03;
                    objArr4[2] = G2;
                    format = String.format("%1$s - %2$s %3$s", objArr4);
                } else {
                    Object[] objArr5 = new Object[1];
                    objArr5[i] = mhc.k(user, true);
                    String a0 = pf6.a0("SharingYouAndOtherName", null, 2131745083, objArr5);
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
                ls4 ls4Var = this.d;
                TextView textView = i7 == 0 ? ls4Var.getTextView() : ls4Var.getNextTextView();
                if (textView != null) {
                    textView.setEllipsize(TextUtils.TruncateAt.END);
                }
                i7++;
            }
            if (indexOf >= 0) {
                spannableStringBuilder.setSpan(new zdc(ol.o(), xtb.v0(xtb.t7, this.q0)), indexOf, M0.length() + indexOf, 18);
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
        t87 t87Var = MediaController.y().v0;
        View fragmentView = this.h.getFragmentView();
        boolean z3 = (z || fragmentView == null || (fragmentView.getParent() != null && ((View) fragmentView.getParent()).getVisibility() == 0)) ? z : true;
        boolean z4 = this.T;
        bo boVar = this.u0;
        if (t87Var == null || t87Var.e1() == 0 || t87.K4(t87Var.k)) {
            this.R = null;
            boolean z5 = (!this.a0 || VoIPService.getSharedInstance() == null || VoIPService.getSharedInstance().isHangingUp() || VoIPService.getSharedInstance().getCallState() == 15 || me5.d()) ? false : true;
            boolean z6 = z5;
            z6 = z5;
            if (!j() && !z5) {
                l02 l02Var = this.n;
                z6 = z5;
                if (l02Var != null) {
                    z6 = z5;
                    if (!me5.d()) {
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
            boVar.d();
            AnimatorSet animatorSet2 = new AnimatorSet();
            this.f = animatorSet2;
            animatorSet2.playTogether(ObjectAnimator.ofFloat(this, "topPadding", 0.0f));
            this.f.setDuration(200L);
            ps4 ps4Var = this.p0;
            if (ps4Var != null) {
                ((wka) ps4Var).b(true);
            }
            this.f.addListener(new is4(this, z2 ? 1 : 0));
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
            setTopPadding(ol.N(getStyleHeight()));
            ps4 ps4Var2 = this.p0;
            if (ps4Var2 != null) {
                ((wka) ps4Var2).b(true);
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
                boVar.d();
                this.f = new AnimatorSet();
                ps4 ps4Var3 = this.p0;
                if (ps4Var3 != null) {
                    ((wka) ps4Var3).b(true);
                }
                this.f.playTogether(ObjectAnimator.ofFloat(this, "topPadding", ol.N(getStyleHeight())));
                this.f.setDuration(200L);
                this.f.addListener(new is4(this, b));
                this.f.start();
            }
            this.T = true;
            setVisibility(0);
        }
        boolean F = MediaController.y().F();
        sk8 sk8Var = this.c;
        if (F) {
            sk8Var.a(false, !z3);
            this.b.setContentDescription(pf6.M0(2131754925, null));
        } else {
            sk8Var.a(true, !z3);
            this.b.setContentDescription(pf6.M0(2131754926, null));
        }
        if (this.R == t87Var && i2 == 0) {
            return;
        }
        this.R = t87Var;
        if (t87.Q4(t87Var.k) || this.R.g4()) {
            this.W = false;
            r7 r7Var2 = this.G;
            if (r7Var2 != null) {
                r7Var2.setAlpha(1.0f);
                this.G.setEnabled(true);
            }
            this.d.setPadding(0, 0, ol.M(44.0f) + this.N, 0);
            spannableStringBuilder = new SpannableStringBuilder(jg4.p(t87Var.w1(true), " ", t87Var.y1(true)));
            int i3 = 0;
            while (i3 < 2) {
                ls4 ls4Var = this.d;
                TextView textView = i3 == 0 ? ls4Var.getTextView() : ls4Var.getNextTextView();
                if (textView != null) {
                    textView.setEllipsize(TextUtils.TruncateAt.MIDDLE);
                }
                i3++;
            }
            q(false);
        } else {
            this.W = true;
            if (this.G != null) {
                double L0 = t87Var.L0();
                r7 r7Var3 = this.G;
                if (L0 >= 600.0d) {
                    r7Var3.setAlpha(1.0f);
                    this.G.setEnabled(true);
                    this.d.setPadding(0, 0, ol.M(44.0f) + this.N, 0);
                    q(false);
                } else {
                    r7Var3.setAlpha(0.0f);
                    this.G.setEnabled(false);
                    this.d.setPadding(0, 0, this.N, 0);
                }
            } else {
                this.d.setPadding(0, 0, this.N, 0);
            }
            spannableStringBuilder = new SpannableStringBuilder(jg4.p(t87Var.w1(true), " - ", t87Var.y1(true)));
            int i4 = 0;
            while (i4 < 2) {
                ls4 ls4Var2 = this.d;
                TextView textView2 = i4 == 0 ? ls4Var2.getTextView() : ls4Var2.getNextTextView();
                if (textView2 != null) {
                    textView2.setEllipsize(TextUtils.TruncateAt.END);
                }
                i4++;
            }
        }
        spannableStringBuilder.setSpan(new zdc(ol.o(), xtb.v0(xtb.t7, this.q0)), 0, t87Var.w1(true).length(), 18);
        this.d.b(spannableStringBuilder, !z3 && z4 && this.W);
    }

    public cc1 getCapsuleBlobDrawable() {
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
        int i = xtb.j5;
        stb stbVar = this.q0;
        r7 r7Var = new r7(context, null, 0, xtb.v0(i, stbVar), false, this.q0);
        this.G = r7Var;
        if (r7Var.getIconView() != null) {
            vub.s(this.G.getIconView(), i, stbVar, PorterDuff.Mode.SRC_IN);
        }
        this.G.setAdditionalYOffset(ol.M(30.0f));
        this.G.setLongClickEnabled(false);
        this.G.setVisibility(8);
        this.G.setTag(null);
        this.G.setShowSubmenuByMove(false);
        this.G.setContentDescription(pf6.M0(2131754800, null));
        this.G.setDelegate(new es4(this));
        r7 r7Var2 = this.G;
        rua ruaVar = new rua();
        this.H = ruaVar;
        r7Var2.setIcon(ruaVar);
        float[] fArr = {1.0f, 1.5f, 2.0f};
        v7 v7Var = new v7(getContext(), stbVar);
        this.I = v7Var;
        v7Var.setRoundRadiusDp(6.0f);
        this.I.setDrawShadow(true);
        this.I.setOnValueChange(new ba2(this, (byte) 29));
        p7 A = this.G.A(0, R.drawable.msg_speed_slow, pf6.M0(2131744909, null));
        p7[] p7VarArr = this.J;
        p7VarArr[0] = A;
        p7VarArr[1] = this.G.A(1, R.drawable.msg_speed_normal, pf6.M0(2131744910, null));
        p7VarArr[2] = this.G.A(2, R.drawable.msg_speed_medium, pf6.M0(2131744911, null));
        p7VarArr[3] = this.G.A(3, R.drawable.msg_speed_fast, pf6.M0(2131744913, null));
        byte b = 4;
        p7VarArr[4] = this.G.A(4, R.drawable.msg_speed_veryfast, pf6.M0(2131744907, null));
        p7VarArr[5] = this.G.A(5, R.drawable.msg_speed_superfast, pf6.M0(2131744908, null));
        if (ol.p >= 3.0f) {
            this.G.setPadding(0, 1, 0, 0);
        }
        this.G.setAdditionalXOffset(ol.M(8.0f));
        addView(this.G, tye.d(36, 36.0f, 53, 0.0f, 0.0f, 36.0f, 0.0f));
        this.G.setOnClickListener(new ig3(this, fArr, (byte) 13));
        this.G.setOnLongClickListener(new lt(this, b));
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

    public final void k(ih6 ih6Var) {
        if (ih6Var != null) {
            org.telegram.ui.ActionBar.e eVar = this.h;
            if (eVar.getParentActivity() instanceof LaunchActivity) {
                LaunchActivity launchActivity = (LaunchActivity) eVar.getParentActivity();
                launchActivity.N0(ih6Var.h.K1);
                vg6 vg6Var = new vg6(2);
                vg6Var.G0(ih6Var.h);
                vg6Var.M0 = new h12((Object) ih6Var, t87.B0(ih6Var.h.k), (byte) 6);
                launchActivity.t0(vg6Var);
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
            a0 = pf6.M0(2131753886, null);
            if (Math.abs(f - 2.0f) < 0.05f) {
                i = R.raw.speed_2to1;
            }
        } else if (z && i(f2, 1.5f) && i(f, 1.0f)) {
            a0 = pf6.a0("AudioSpeedCustom", null, 2131753888, rua.a(f2));
            i = R.raw.speed_1to15;
        } else if (z && i(f2, 2.0f) && i(f, 1.5f)) {
            a0 = pf6.M0(2131753887, null);
            i = R.raw.speed_15to2;
        } else {
            a0 = pf6.a0("AudioSpeedCustom", null, 2131753888, rua.a(f2));
        }
        b41.b0(this.h).Q(i, 36, a0).j();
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
        gf1 gf1Var = this.O;
        if (gf1Var == null || gf1Var.g < 1.0f) {
            this.O0 = true;
        } else {
            this.O0 = false;
            ol.e3(new hs4(this, (byte) 0), 150L);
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
        fd0 fd0Var = this.b0.a;
        if (fd0Var.f != null) {
            fd0Var.g = true;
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
                gd0 gd0Var = this.b0;
                if (i4 < size) {
                    gd0Var.b(i4, i, (TLObject) arrayList.get(i4));
                } else {
                    gd0Var.b(i4, i, null);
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
        int h = (min == 0 ? 10 : cq1.h(min, 1, 24, 52)) + 3;
        ls4 ls4Var = this.d;
        if (z) {
            int i7 = ((FrameLayout.LayoutParams) ls4Var.getLayoutParams()).leftMargin;
            if (ol.M(h) != i7) {
                float translationX = (this.d.getTranslationX() + i7) - ol.M(r2);
                this.d.setTranslationX(translationX);
                this.e.setTranslationX(translationX);
                ViewPropertyAnimator duration = this.d.animate().translationX(0.0f).setDuration(220L);
                j63 j63Var = j63.f;
                duration.setInterpolator(j63Var);
                this.e.animate().translationX(0.0f).setDuration(220L).setInterpolator(j63Var);
            }
        } else {
            ls4Var.animate().cancel();
            this.e.animate().cancel();
            this.d.setTranslationX(0.0f);
            this.e.setTranslationX(0.0f);
        }
        float f = h;
        this.d.setLayoutParams(tye.d(-1, 20.0f, 51, f, 5.0f, le2Var.k() ? 90 : 36, 0.0f));
        this.e.setLayoutParams(tye.d(-1, 20.0f, 51, f, 25.0f, le2Var.k() ? 90 : 36, 0.0f));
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
            if (xd6.N != null) {
                e(true);
            } else if (VoIPService.getSharedInstance() == null || VoIPService.getSharedInstance().isHangingUp() || VoIPService.getSharedInstance().getCallState() == 15 || me5.d()) {
                l02 l02Var = this.n;
                if (l02Var != null && this.h.getSendMessagesHelper().A(l02Var.a()) != null && !j()) {
                    c(true);
                } else if (l02Var == null || l02Var.getGroupCall() == null || !l02Var.getGroupCall().A() || me5.d() || j()) {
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
            ArrayList arrayList = xtb.E0().l;
            if (!arrayList.contains(this)) {
                arrayList.add(this);
            }
            cc1 cc1Var = this.a;
            if (!cc1Var.u) {
                cc1Var.u = true;
                cc1Var.t = SystemClock.elapsedRealtime();
                yi2.d().a(60, cc1Var.F);
            }
            if (VoIPService.getSharedInstance() != null) {
                VoIPService.getSharedInstance().registerStateListener(this);
            }
            boolean z = VoIPService.getSharedInstance() != null && VoIPService.getSharedInstance().isMicMute();
            if (this.P != z && this.y != null) {
                this.P = z;
                this.E.K(z ? 15 : 29);
                l79 l79Var = this.E;
                l79Var.I(l79Var.f - 1, false, true);
                this.y.invalidate();
            }
        } else if (i2 == 4 && !this.l0) {
            this.l0 = true;
            this.m0.run();
        }
        if (this.T && this.S == 0.0f) {
            setTopPadding(ol.N(getStyleHeight()));
        }
        this.M0 = 0.0f;
        this.N0 = 0.0f;
    }

    @Override // org.telegram.messenger.voip.VoIPService.StateListener
    public final void onAudioSettingsChanged() {
        boolean z = VoIPService.getSharedInstance() != null && VoIPService.getSharedInstance().isMicMute();
        boolean z2 = this.P;
        cc1 cc1Var = this.a;
        if (z2 != z) {
            this.P = z;
            this.E.K(z ? 15 : 29);
            l79 l79Var = this.E;
            l79Var.I(l79Var.f - 1, false, true);
            this.y.invalidate();
            xtb.E0().c(this.T);
            cc1Var.h(this.T);
        }
        if (this.P) {
            this.N0 = 0.0f;
            xtb.E0().a(0.0f);
            cc1Var.f(0.0f);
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
            ol.r(this.m0);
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
            q E0 = xtb.E0();
            ArrayList arrayList = E0.l;
            arrayList.remove(this);
            if (arrayList.isEmpty()) {
                E0.d = E0.b;
                E0.b = null;
                E0.c = null;
            }
            cc1 cc1Var = this.a;
            if (cc1Var.u) {
                cc1Var.u = false;
                yi2.d().g(cc1Var.F);
            }
        }
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().unregisterStateListener(this);
        }
        this.P0 = false;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, ol.N(getStyleHeight()));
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
                this.U0.h(new os4(this.s, groupCallMessage), true);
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
                    this.d.b(pf6.M0(2131743030, null), false);
                    return;
                }
                if (sharedInstance.isConference() && (le2Var = sharedInstance.groupCall) != null) {
                    if (le2Var.e.size() <= 1) {
                        this.d.b(pf6.M0(2131751780, null), false);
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
                        sb.append(pf6.G(sharedInstance.groupCall.e.size() - 3, "AndOther", new Object[0]));
                    }
                    this.d.b(sb.toString(), false);
                    return;
                }
                TLRPC.Chat chat = sharedInstance.getChat();
                l02 l02Var = this.n;
                if (chat == null) {
                    if (sharedInstance.getUser() != null) {
                        TLRPC.User user = sharedInstance.getUser();
                        if (l02Var == null || l02Var.i() == null || l02Var.i().id != user.id) {
                            this.d.setText(ix2.m(0, user.first_name, user.last_name));
                            return;
                        } else {
                            this.d.setText(pf6.M0(2131745760, null));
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
                    this.d.b(pf6.M0(2131743086, null), false);
                    return;
                }
                boolean W = ne2.W(f);
                ls4 ls4Var = this.d;
                if (W) {
                    ls4Var.b(pf6.M0(2131743086, null), false);
                } else {
                    ls4Var.b(pf6.M0(2131742945, null), false);
                }
            }
        }
    }

    public final void q(boolean z) {
        if (this.H == null) {
            return;
        }
        float z2 = MediaController.y().z(this.W);
        this.H.b(z, z2);
        updateColors();
        boolean z3 = this.A0;
        int i = 0;
        this.A0 = false;
        while (true) {
            p7[] p7VarArr = this.J;
            if (i >= p7VarArr.length) {
                this.I.e(z, z2);
                return;
            }
            stb stbVar = this.q0;
            if (z3 || Math.abs(z2 - W0[i]) >= 0.05f) {
                p7 p7Var = p7VarArr[i];
                int i2 = xtb.E8;
                p7Var.a(xtb.v0(i2, stbVar), xtb.v0(i2, stbVar));
            } else {
                p7 p7Var2 = p7VarArr[i];
                int i3 = xtb.Hi;
                p7Var2.a(xtb.v0(i3, stbVar), xtb.v0(i3, stbVar));
            }
            i++;
        }
    }

    public final void r(int i) {
        ls4 ls4Var;
        ls4 ls4Var2;
        ls4 ls4Var3;
        ls4 ls4Var4;
        if (this.U == i) {
            return;
        }
        b();
        int i2 = this.U;
        cc1 cc1Var = this.a;
        int i3 = 0;
        if (i2 == 3 || i2 == 1) {
            q E0 = xtb.E0();
            ArrayList arrayList = E0.l;
            arrayList.remove(this);
            if (arrayList.isEmpty()) {
                E0.d = E0.b;
                E0.b = null;
                E0.c = null;
            }
            if (cc1Var.u) {
                cc1Var.u = false;
                yi2.d().g(cc1Var.F);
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
        gd0 gd0Var = this.b0;
        if (gd0Var != null) {
            gd0Var.setStyle(this.U);
            this.b0.setLayoutParams(tye.e(es7.s1, getStyleHeight(), 51));
        }
        this.r.setLayoutParams(tye.d(-1, getStyleHeight(), 51, 0.0f, 0.0f, 0.0f, 0.0f));
        float f = this.S;
        if (f > 0.0f && f != ol.N(getStyleHeight())) {
            setTopPadding(ol.N(getStyleHeight()));
        }
        stb stbVar = this.q0;
        if (i != 6) {
            if (i == 5) {
                this.w.setBackground(xtb.L0(false));
                this.r.setBackgroundColor(0);
                this.r.setTag(Integer.valueOf(xtb.v7));
                int i4 = 0;
                while (true) {
                    ls4Var4 = this.d;
                    if (i4 >= 2) {
                        break;
                    }
                    TextView textView = i4 == 0 ? ls4Var4.getTextView() : ls4Var4.getNextTextView();
                    if (textView != null) {
                        textView.setGravity(19);
                        vub.X(textView, xtb.u7, stbVar);
                        textView.setTypeface(Typeface.DEFAULT);
                        textView.setTextSize(1, 15.0f);
                    }
                    i4++;
                }
                ls4Var4.setTag(Integer.valueOf(xtb.u7));
                this.e.setVisibility(8);
                this.M.setVisibility(8);
                this.F.setVisibility(8);
                this.b.setVisibility(8);
                this.y.setVisibility(8);
                this.b0.setVisibility(8);
                this.x.setVisibility(0);
                this.x.d();
                this.F.setContentDescription(pf6.M0(2131754896, null));
                r7 r7Var = this.G;
                if (r7Var != null) {
                    r7Var.setVisibility(8);
                    this.G.setTag(null);
                }
                this.d.setLayoutParams(tye.d(-1, 36.0f, 51, 35.0f, 0.0f, 36.0f, 0.0f));
                return;
            }
            if (i == 0 || i == 2) {
                this.w.setBackground(xtb.L0(false));
                this.r.setBackgroundColor(0);
                this.r.setTag(Integer.valueOf(xtb.v7));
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
                    ls4Var = this.d;
                    if (i5 >= 2) {
                        break;
                    }
                    TextView textView2 = i5 == 0 ? ls4Var.getTextView() : ls4Var.getNextTextView();
                    if (textView2 != null) {
                        textView2.setGravity(19);
                        vub.X(textView2, xtb.u7, stbVar);
                        textView2.setTypeface(Typeface.DEFAULT);
                        textView2.setTextSize(1, 15.0f);
                    }
                    i5++;
                }
                ls4Var.setTag(Integer.valueOf(xtb.u7));
                ImageView imageView = this.b;
                if (i == 6) {
                    imageView.setLayoutParams(tye.d(36, 36.0f, 51, 8.0f, 0.0f, 0.0f, 0.0f));
                    this.d.setLayoutParams(tye.d(-1, 36.0f, 51, 51.0f, 0.0f, 36.0f, 0.0f));
                    this.F.setVisibility(8);
                    return;
                } else {
                    if (i != 0) {
                        imageView.setLayoutParams(tye.d(36, 36.0f, 51, 8.0f, 0.0f, 0.0f, 0.0f));
                        this.d.setLayoutParams(tye.d(-1, 36.0f, 51, 51.0f, 0.0f, 36.0f, 0.0f));
                        this.F.setContentDescription(pf6.M0(2131754750, null));
                        return;
                    }
                    imageView.setLayoutParams(tye.d(36, 36.0f, 51, 3.0f, 0.0f, 0.0f, 0.0f));
                    this.d.setLayoutParams(tye.d(-1, 36.0f, 51, 37.0f, 0.0f, 36.0f, 0.0f));
                    h();
                    r7 r7Var2 = this.G;
                    if (r7Var2 != null) {
                        r7Var2.setVisibility(0);
                        this.G.setTag(1);
                    }
                    this.F.setContentDescription(pf6.M0(2131754896, null));
                    return;
                }
            }
            if (i == 4) {
                this.w.setBackground(xtb.L0(false));
                this.r.setBackgroundColor(0);
                this.r.setTag(Integer.valueOf(xtb.v7));
                this.y.setVisibility(8);
                this.e.setVisibility(0);
                int i6 = 0;
                while (true) {
                    ls4Var3 = this.d;
                    if (i6 >= 2) {
                        break;
                    }
                    TextView textView3 = i6 == 0 ? ls4Var3.getTextView() : ls4Var3.getNextTextView();
                    if (textView3 != null) {
                        textView3.setGravity(51);
                        vub.X(textView3, xtb.t7, stbVar);
                        textView3.setTypeface(ol.o());
                        textView3.setTextSize(1, 15.0f);
                    }
                    i6++;
                }
                ls4Var3.setTag(Integer.valueOf(xtb.t7));
                this.d.setPadding(0, 0, this.N, 0);
                this.x.setVisibility(8);
                this.x.i();
                l02 l02Var = this.n;
                this.b0.setVisibility(!((l02Var == null || l02Var.getGroupCall() == null || l02Var.getGroupCall().b == null || !l02Var.getGroupCall().b.rtmp_stream) ? false : true) ? 0 : 8);
                if (this.b0.getVisibility() != 8) {
                    o(false);
                } else {
                    this.d.setTranslationX(-ol.M(36.0f));
                    this.e.setTranslationX(-ol.M(36.0f));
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
                l79 l79Var = this.E;
                l79Var.I(l79Var.f - 1, false, true);
                this.y.invalidate();
                this.r.setBackground(null);
                this.r.setBackgroundColor(0);
                this.x.setVisibility(8);
                this.x.i();
                ArrayList arrayList2 = xtb.E0().l;
                if (!arrayList2.contains(this)) {
                    arrayList2.add(this);
                }
                if (!cc1Var.u) {
                    cc1Var.u = true;
                    cc1Var.t = SystemClock.elapsedRealtime();
                    yi2.d().a(60, cc1Var.F);
                }
                invalidate();
                int i7 = 0;
                while (true) {
                    ls4Var2 = this.d;
                    if (i7 >= 2) {
                        break;
                    }
                    TextView textView4 = i7 == 0 ? ls4Var2.getTextView() : ls4Var2.getNextTextView();
                    if (textView4 != null) {
                        textView4.setGravity(19);
                        vub.X(textView4, xtb.A7, stbVar);
                        textView4.setTypeface(ol.o());
                        textView4.setTextSize(1, 14.0f);
                    }
                    i7++;
                }
                ls4Var2.setTag(Integer.valueOf(xtb.A7));
                this.F.setVisibility(8);
                this.b.setVisibility(8);
                this.e.setVisibility(8);
                this.M.setVisibility(8);
                this.d.setLayoutParams(tye.d(-2, -2.0f, 17, 0.0f, 0.0f, 0.0f, 0.0f));
                this.d.setPadding(ol.M(88.0f), 0, ol.M(88.0f) + this.N, 0);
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
        this.w.setBackground(xtb.L0(false));
        this.r.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{xtb.v0(xtb.el, stbVar), xtb.v0(xtb.fl, stbVar)}));
        this.r.setTag(null);
        this.e.setVisibility(8);
        this.M.setVisibility(8);
        this.F.setVisibility(8);
        this.b.setVisibility(8);
        this.y.setVisibility(8);
        this.x.setVisibility(8);
        this.x.i();
        this.b0.setVisibility(8);
        this.d.setTag(Integer.valueOf(xtb.A7));
        while (true) {
            ls4 ls4Var5 = this.d;
            if (i3 >= 2) {
                ls4Var5.setLayoutParams(tye.d(-2, -2.0f, 17, 0.0f, -1.0f, 0.0f, 0.0f));
                return;
            }
            TextView textView5 = i3 == 0 ? ls4Var5.getTextView() : ls4Var5.getNextTextView();
            if (textView5 != null) {
                textView5.setGravity(19);
                vub.X(textView5, xtb.A7, stbVar);
                textView5.setTypeface(ol.o());
                textView5.setTextSize(1, 15.0f);
            }
            i3++;
        }
    }

    public void setDelegate(ps4 ps4Var) {
        this.p0 = ps4Var;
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
        ls4 ls4Var = this.d;
        if (ls4Var != null) {
            ls4Var.setTranslationX(f);
        }
        ls4 ls4Var2 = this.e;
        if (ls4Var2 != null) {
            ls4Var2.setTranslationX(f);
        }
        gd0 gd0Var = this.b0;
        if (gd0Var != null) {
            gd0Var.setTranslationX(f);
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
        cc1 cc1Var = this.a;
        int i = cc1Var.A;
        if (i >= 0) {
            cc1Var.E = 1.0f;
            cc1Var.a(cc1.e(i));
        }
        int i2 = !i(MediaController.y().z(this.W), 1.0f) ? xtb.Hi : xtb.x7;
        stb stbVar = this.q0;
        int v0 = xtb.v0(i2, stbVar);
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
                eg0 f0 = xtb.f0(436207615 & v0, 1, ol.M(14.0f));
                this.E0 = f0;
                r7Var2.setBackground(f0);
                this.J0 = v0;
            } else if (v0 != this.J0) {
                this.J0 = v0;
                xtb.F1(background, v0 & 436207615, true);
            }
        }
        if (this.b != null) {
            int v02 = xtb.v0(xtb.w7, stbVar);
            if (this.F0 == null || v02 != this.H0) {
                ImageView imageView = this.b;
                this.H0 = v02;
                PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(v02, PorterDuff.Mode.MULTIPLY);
                this.F0 = porterDuffColorFilter;
                imageView.setColorFilter(porterDuffColorFilter);
            }
        }
        if (this.F != null) {
            int v03 = xtb.v0(xtb.x7, stbVar);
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
                ls4 ls4Var = this.e;
                TextView textView = i3 == 0 ? ls4Var.getTextView() : ls4Var.getNextTextView();
                if (textView != null) {
                    textView.setTextColor(xtb.v0(xtb.x7, stbVar));
                }
                i3++;
            }
        }
        ls4 ls4Var2 = this.d;
        if (ls4Var2 != null) {
            Object tag = ls4Var2.getTag();
            if (tag instanceof Integer) {
                int intValue = ((Integer) tag).intValue();
                int i4 = 0;
                while (i4 < 2) {
                    ls4 ls4Var3 = this.d;
                    TextView textView2 = i4 == 0 ? ls4Var3.getTextView() : ls4Var3.getNextTextView();
                    if (textView2 != null) {
                        textView2.setTextColor(xtb.v0(intValue, stbVar));
                        CharSequence text = textView2.getText();
                        if ((text instanceof Spanned) && (zdcVarArr = (zdc[]) ((Spanned) text).getSpans(0, text.length(), zdc.class)) != null) {
                            for (zdc zdcVar : zdcVarArr) {
                                zdcVar.b = xtb.v0(xtb.t7, stbVar);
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

    public FragmentContextView(Context context, rl3 rl3Var, boolean z) {
        this(context, rl3Var, null, z, null);
    }
}

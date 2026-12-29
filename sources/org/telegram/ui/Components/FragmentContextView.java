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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public class FragmentContextView extends FrameLayout implements ax7, VoIPService.StateListener, GroupCallMessagesController.CallMessageListener, rle {
    public static final float[] Z0 = {0.5f, 1.0f, 1.2f, 1.5f, 1.7f, 2.0f};
    public boolean A0;
    public boolean B0;
    public boolean C0;
    public boolean D0;
    public an5 E0;
    public ViewGroup F0;
    public long G0;
    public ic9 H;
    public qw9 H0;
    public ImageView I;
    public PorterDuffColorFilter I0;
    public r7 J;
    public PorterDuffColorFilter J0;
    public vya K;
    public int K0;
    public v7 L;
    public int L0;
    public final p7[] M;
    public int M0;
    public FrameLayout N;
    public final bx7[] N0;
    public ImageView O;
    public zia O0;
    public vy0 P;
    public float P0;
    public int Q;
    public float Q0;
    public vf1 R;
    public boolean R0;
    public boolean S;
    public boolean S0;
    public int T;
    public final Paint T0;
    public dc7 U;
    public boolean U0;
    public float V;
    public int V0;
    public boolean W;
    public float W0;
    public final wk9 X0;
    public int Y0;
    public final tc1 a;
    public int a0;
    public ImageView b;
    public String b0;
    public pp8 c;
    public boolean c0;
    public lu4 d;
    public boolean d0;
    public lu4 e;
    public ie0 e0;
    public AnimatorSet f;
    public Paint f0;
    public LinearGradient g0;
    public final org.telegram.ui.ActionBar.e h;
    public Matrix h0;
    public int i0;
    public TextPaint j0;
    public boolean k0;
    public boolean l0;
    public final uo m0;
    public final p02 n;
    public m61 n0;
    public boolean o0;
    public final ku4 p0;
    public final int q0;
    public p8a r;
    public final boolean r0;
    public a6 s;
    public pu4 s0;
    public final ule t0;
    public boolean u0;
    public int v0;
    public View w;
    public final ku4 w0;
    public lc9 x;
    public final cp x0;
    public nu4 y;
    public final cp y0;
    public boolean z0;

    /* JADX WARN: Multi-variable type inference failed */
    public FragmentContextView(Context context, org.telegram.ui.ActionBar.e eVar, FrameLayout frameLayout, boolean z, ule uleVar) {
        super(context);
        this.a = new tc1();
        this.M = new p7[6];
        this.T = -1;
        this.a0 = -1;
        this.d0 = true;
        this.m0 = new uo(false, true, true);
        this.p0 = new ku4(this, (byte) 0);
        this.q0 = t9f.w0;
        this.v0 = -1;
        this.w0 = new ku4(this, (byte) 1);
        this.x0 = new cp((int[]) null);
        this.y0 = new cp(new int[]{ex7.C});
        this.N0 = new bx7[4];
        this.T0 = new Paint(1);
        this.V0 = 0;
        this.X0 = new wk9(new fu4(this), i63.h, 450L);
        this.Y0 = 0;
        this.t0 = uleVar;
        this.h = eVar;
        if (eVar instanceof p02) {
            this.n = (p02) eVar;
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
        ule uleVar = this.t0;
        return i == 4 ? yle.u0(yle.n7, uleVar) : (i == 1 || i == 3) ? yle.u0(yle.u7, uleVar) : yle.u0(yle.o7, uleVar);
    }

    public static boolean i(float f, float f2) {
        return Math.abs(f - f2) < 0.05f;
    }

    public static boolean j() {
        dc7 dc7Var = MediaController.x().y0;
        return dc7Var != null && dc7.f5(dc7Var.k);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0127  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(boolean z) {
        boolean z2;
        boolean z3;
        oe2 groupCall;
        oe2 oe2Var;
        int i;
        int i2;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (this.W && this.a0 == 5 && (sharedInstance == null || sharedInstance.isHangingUp())) {
            return;
        }
        org.telegram.ui.ActionBar.e eVar = this.h;
        View fragmentView = eVar.getFragmentView();
        boolean z4 = (z || fragmentView == null || (fragmentView.getParent() != null && ((View) fragmentView.getParent()).getVisibility() == 0)) ? z : true;
        boolean d = th5.d();
        p02 p02Var = this.n;
        if (d) {
            z2 = false;
        } else {
            z2 = (og5.s5 || !this.d0 || sharedInstance == null || sharedInstance.isHangingUp()) ? false : true;
            if (sharedInstance != null && (oe2Var = sharedInstance.groupCall) != null && (oe2Var.b instanceof b4c)) {
                z2 = false;
            }
            if (j() || og5.s5 || !this.d0 || z2 || p02Var == null || (groupCall = p02Var.getGroupCall()) == null || !groupCall.A()) {
                z3 = false;
                cp cpVar = this.x0;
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
                            cpVar.d();
                            AnimatorSet animatorSet2 = new AnimatorSet();
                            this.f = animatorSet2;
                            animatorSet2.playTogether(ObjectAnimator.ofFloat(this, "topPadding", 0.0f));
                            this.f.setDuration(220L);
                            this.f.setInterpolator(i63.f);
                            this.f.addListener(new ju4(this, b));
                            this.f.start();
                        }
                    } else if (z5 && ((i = this.a0) == -1 || i == 4 || i == 3 || i == 1)) {
                        this.W = false;
                        setVisibility(8);
                    }
                    if (!z4 || p02Var == null || !p02Var.Q() || th5.d()) {
                        return;
                    }
                    eu2.v(null, 2131748794, v41.b0(eVar), R.raw.linkbroken, 36);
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
                    cpVar.d();
                    AnimatorSet animatorSet4 = new AnimatorSet();
                    this.f = animatorSet4;
                    animatorSet4.playTogether(ObjectAnimator.ofFloat(this, "topPadding", 0.0f));
                    this.f.setDuration(220L);
                    this.f.setInterpolator(i63.f);
                    this.f.addListener(new ju4(this, (byte) 9));
                    this.f.start();
                    return;
                }
                if (z3) {
                    boolean z6 = i4 == 4 && this.W;
                    r(4);
                    oe2 groupCall2 = p02Var.getGroupCall();
                    bxb e = p02Var.e();
                    if (groupCall2.k()) {
                        if (this.f0 == null) {
                            TextPaint textPaint = new TextPaint(1);
                            this.j0 = textPaint;
                            textPaint.setColor(-1);
                            this.j0.setTextSize(nm.M(14.0f));
                            this.j0.setTypeface(nm.o());
                            Paint paint = new Paint(1);
                            this.f0 = paint;
                            paint.setColor(-1);
                            this.h0 = new Matrix();
                        }
                        this.k0 = true;
                        fj6.M0(2131742850, null);
                        r3c r3cVar = groupCall2.b;
                        this.l0 = r3cVar != null && r3cVar.schedule_start_subscribed;
                        this.P.setVisibility(8);
                        if (TextUtils.isEmpty(groupCall2.b.title)) {
                            boolean W = qe2.W(e);
                            lu4 lu4Var = this.d;
                            if (W) {
                                lu4Var.b(fj6.M0(2131742871, null), false);
                            } else {
                                lu4Var.b(fj6.M0(2131742750, null), false);
                            }
                        } else {
                            this.d.b(groupCall2.b.title, false);
                        }
                        this.e.b(fj6.W(4, groupCall2.b.schedule_date, true), false);
                        if (!this.o0) {
                            this.o0 = true;
                            this.p0.run();
                        }
                    } else {
                        this.k0 = false;
                        this.P.setVisibility(0);
                        this.P.setText(fj6.M0(2131742852, null));
                        if (!TextUtils.isEmpty(groupCall2.b.title)) {
                            this.d.b(groupCall2.b.title, false);
                        } else if (groupCall2.b.rtmp_stream) {
                            this.d.b(fj6.M0(2131742857, null), false);
                        } else {
                            boolean W2 = qe2.W(e);
                            lu4 lu4Var2 = this.d;
                            if (W2) {
                                lu4Var2.b(fj6.M0(2131742857, null), false);
                            } else {
                                lu4Var2.b(fj6.M0(2131742716, null), false);
                            }
                        }
                        r3c r3cVar2 = groupCall2.b;
                        int i5 = r3cVar2.participants_count;
                        lu4 lu4Var3 = this.e;
                        boolean z7 = r3cVar2.rtmp_stream;
                        if (i5 == 0) {
                            lu4Var3.b(fj6.M0(z7 ? 2131742946 : 2131748220, null), false);
                        } else {
                            lu4Var3.b(fj6.G(i5, z7 ? "ViewersWatching" : "Participants", new Object[0]), false);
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
                    setTopPadding(nm.N(getStyleHeight()));
                    n();
                } else {
                    AnimatorSet animatorSet5 = this.f;
                    if (animatorSet5 != null) {
                        animatorSet5.cancel();
                        this.f = null;
                    }
                    this.f = new AnimatorSet();
                    this.y0.d();
                    this.f.playTogether(ObjectAnimator.ofFloat(this, "topPadding", nm.N(getStyleHeight())));
                    this.f.setDuration(220L);
                    this.f.setInterpolator(i63.f);
                    this.f.addListener(new ju4(this, (byte) 10));
                    this.f.start();
                }
                this.W = true;
                setVisibility(0);
                return;
            }
            z2 = true;
        }
        z3 = z2;
        cp cpVar2 = this.x0;
        byte b2 = 8;
        if (z2) {
        }
    }

    public final void b() {
        if (this.r != null) {
            return;
        }
        Context context = getContext();
        p8a p8aVar = new p8a(this, context);
        this.r = p8aVar;
        this.n0 = new m61(p8aVar);
        int i = nm.q.x;
        uo uoVar = this.m0;
        uoVar.N = i;
        uoVar.B = 0.4f;
        uoVar.setCallback(p8aVar);
        uoVar.u(-1);
        uoVar.w(nm.M(14.0f));
        uoVar.x(nm.o());
        addView(this.r, euh.d(-1, 36.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        View view = new View(context);
        this.w = view;
        this.r.addView(view, euh.c(-1.0f, -1));
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        ImageView imageView2 = this.b;
        int i2 = yle.q7;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        ule uleVar = this.t0;
        ane.s(imageView2, i2, uleVar, mode);
        ImageView imageView3 = this.b;
        pp8 pp8Var = new pp8(16);
        this.c = pp8Var;
        imageView3.setImageDrawable(pp8Var);
        final byte b = 1;
        this.b.setBackground(yle.d0(yle.u0(i2, uleVar) & 436207615, 1, nm.M(14.0f)));
        addView(this.b, euh.e(36, 36, 51));
        final byte b2 = 2;
        this.b.setOnClickListener(new View.OnClickListener(this) { // from class: gu4
            public final /* synthetic */ FragmentContextView b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                oe2 groupCall;
                int i3;
                long j;
                TL_stories.StoryItem t;
                byte b3 = b2;
                boolean z = false;
                FragmentContextView fragmentContextView = this.b;
                switch (b3) {
                    case 0:
                        float[] fArr = FragmentContextView.Z0;
                        p02 p02Var = fragmentContextView.n;
                        ule uleVar2 = fragmentContextView.t0;
                        e eVar = fragmentContextView.h;
                        if (fragmentContextView.a0 == 2) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, uleVar2, eVar.getParentActivity());
                            String M0 = fj6.M0(2131744255, null);
                            ze zeVar = alertDialog$Builder.a;
                            zeVar.V = M0;
                            if (eVar instanceof an3) {
                                zeVar.X = fj6.M0(2131744257, null);
                            } else {
                                bxb e = p02Var.e();
                                k2d i4 = p02Var.i();
                                if (e != null) {
                                    zeVar.X = nm.X2(fj6.a0("StopLiveLocationAlertToGroupText", null, 2131744256, e.title));
                                } else if (i4 != null) {
                                    zeVar.X = nm.X2(fj6.a0("StopLiveLocationAlertToUserText", null, 2131744254, faf.k(i4, true)));
                                } else {
                                    zeVar.X = fj6.M0(2131754073, null);
                                }
                            }
                            alertDialog$Builder.j(fj6.M0(2131744261, null), new fu4(fragmentContextView));
                            alertDialog$Builder.g(fj6.M0(2131752532, null), null);
                            alertDialog$Builder.o();
                            TextView textView = (TextView) zeVar.d(-1);
                            if (textView != null) {
                                ane.X(textView, yle.k7, uleVar2);
                                break;
                            }
                        } else {
                            MediaController.x().l(true, true, false, false);
                            break;
                        }
                        break;
                    case 1:
                        float[] fArr2 = FragmentContextView.Z0;
                        p02 p02Var2 = fragmentContextView.n;
                        ule uleVar3 = fragmentContextView.t0;
                        e eVar2 = fragmentContextView.h;
                        int i5 = fragmentContextView.a0;
                        if (i5 == 6) {
                            wg6 wg6Var = wg6.Q;
                            if (wg6Var != null) {
                                long j2 = wg6Var.b;
                                int i6 = wg6Var.e;
                                if (i6 != t9f.w0) {
                                    LaunchActivity launchActivity = LaunchActivity.N1;
                                    if (launchActivity != null) {
                                        launchActivity.P0(i6);
                                    }
                                }
                                e T = LaunchActivity.T();
                                if (T != null && (t = mk7.w1(i6).S1().t(wg6Var.c, j2)) != null) {
                                    t.dialogId = j2;
                                    T.getOrCreateStoryViewer(i6).E(i6, fragmentContextView.getContext(), t, null);
                                    break;
                                }
                            }
                        } else if (i5 == 0) {
                            dc7 dc7Var = MediaController.x().y0;
                            if (eVar2 != null && dc7Var != null) {
                                if (dc7Var.W3()) {
                                    Activity X = nm.X(fragmentContextView.getContext());
                                    if (X instanceof LaunchActivity) {
                                        new j40(X, uleVar3).show();
                                        break;
                                    } else if (nm.G1(LaunchActivity.N1)) {
                                        new j40(LaunchActivity.N1, uleVar3).show();
                                        break;
                                    }
                                } else if (dc7.E0(dc7Var.k) == (p02Var2 != null ? p02Var2.a() : 0L)) {
                                    fragmentContextView.n.l(dc7Var.j1(), 0, false, 0, true, 0);
                                    break;
                                } else {
                                    long E0 = dc7.E0(dc7Var.k);
                                    Bundle bundle = new Bundle();
                                    if (gj3.B(E0)) {
                                        bundle.putInt("enc_id", (int) (E0 & 4294967295L));
                                    } else if (gj3.D(E0)) {
                                        bundle.putLong("user_id", E0);
                                    } else {
                                        bundle.putLong("chat_id", -E0);
                                    }
                                    bundle.putInt("message_id", dc7Var.j1());
                                    eVar2.presentFragment(new yv1(bundle), eVar2 instanceof yv1);
                                    break;
                                }
                            }
                        } else if (i5 == 1) {
                            fragmentContextView.getContext().startActivity(new Intent(fragmentContextView.getContext(), (Class<?>) LaunchActivity.class).setAction("voip"));
                            break;
                        } else if (i5 == 2) {
                            int i7 = t9f.w0;
                            if (p02Var2 != null) {
                                j = p02Var2.a();
                                i3 = eVar2.getCurrentAccount();
                            } else {
                                if (zk6.g() == 1) {
                                    for (int i8 = 0; i8 < 4; i8++) {
                                        if (!zk6.f(i8).M.isEmpty()) {
                                            yk6 yk6Var = (yk6) zk6.f(i8).M.get(0);
                                            j = yk6Var.a;
                                            i3 = yk6Var.h.K1;
                                        }
                                    }
                                }
                                i3 = i7;
                                j = 0;
                            }
                            if (j != 0) {
                                fragmentContextView.k(zk6.f(i3).h(j));
                                break;
                            } else {
                                eVar2.showDialog(new kta(fragmentContextView.getContext(), new fu4(fragmentContextView), uleVar3));
                                break;
                            }
                        } else if (i5 != 3) {
                            if (i5 != 4) {
                                if (i5 == 5) {
                                    yv1 yv1Var = (yv1) eVar2;
                                    if (eVar2.getSendMessagesHelper().A(yv1Var.a()) != null) {
                                        uv5 uv5Var = new uv5(fragmentContextView.getContext(), null, yv1Var, uleVar3);
                                        uv5Var.J0 = new n1(fragmentContextView, (byte) 22);
                                        eVar2.showDialog(uv5Var);
                                        fragmentContextView.c(false);
                                        break;
                                    }
                                }
                            } else if (eVar2.getParentActivity() != null && (groupCall = p02Var2.getGroupCall()) != null) {
                                bxb O0 = eVar2.getMessagesController().O0(Long.valueOf(groupCall.c));
                                r3c r3cVar = groupCall.b;
                                if (r3cVar != null && !r3cVar.rtmp_stream) {
                                    z = true;
                                }
                                ulf.l(O0, null, false, Boolean.valueOf(z), eVar2.getParentActivity(), eVar2, eVar2.getAccountInstance());
                                break;
                            }
                        } else if (VoIPService.getSharedInstance() != null && (fragmentContextView.getContext() instanceof LaunchActivity)) {
                            og5.O0((LaunchActivity) fragmentContextView.getContext(), j5.a(VoIPService.getSharedInstance().getAccount()), null, null, false, null);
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
                                j5.a(sharedInstance.getAccount());
                                oe2 oe2Var = sharedInstance.groupCall;
                                bxb chat = sharedInstance.getChat();
                                u3c u3cVar = (u3c) oe2Var.d.f(sharedInstance.getSelfId());
                                if (u3cVar != null && !u3cVar.can_self_unmute && u3cVar.muted && !qe2.w(14, chat)) {
                                }
                            }
                            boolean z2 = !sharedInstance.isMicMute();
                            fragmentContextView.S = z2;
                            sharedInstance.setMicMute(z2, false, true);
                            if (fragmentContextView.H.L(fragmentContextView.S ? 15 : 29)) {
                                boolean z3 = fragmentContextView.S;
                                ic9 ic9Var = fragmentContextView.H;
                                if (z3) {
                                    ic9Var.I(0);
                                } else {
                                    ic9Var.I(14);
                                }
                            }
                            fragmentContextView.y.d();
                            yle.E0().c(true);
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
        lc9 lc9Var = new lc9(context);
        this.x = lc9Var;
        lc9Var.setScaleType(scaleType);
        this.x.setAutoRepeat(true);
        this.x.f(R.raw.import_progress, 30, 30, null);
        ane.B(this.x, yle.I(nm.M(22.0f), yle.u0(i2, uleVar)), ane.M(i2), uleVar);
        addView(this.x, euh.d(22, 22.0f, 51, 7.0f, 7.0f, 0.0f, 0.0f));
        final byte b3 = 0;
        lu4 lu4Var = new lu4(this, context, context, b3);
        this.d = lu4Var;
        addView(lu4Var, euh.d(-1, 36.0f, 51, 35.0f, 0.0f, 36.0f, 0.0f));
        lu4 lu4Var2 = new lu4(this, context, context, b);
        this.e = lu4Var2;
        addView(lu4Var2, euh.d(-1, 36.0f, 51, 35.0f, 10.0f, 36.0f, 0.0f));
        vf1 vf1Var = new vf1();
        this.R = vf1Var;
        vf1Var.g = 1.0f;
        vf1Var.j = false;
        final byte b4 = 3;
        vy0 vy0Var = new vy0((byte) 3, context, this);
        this.P = vy0Var;
        vy0Var.setText(fj6.M0(2131742852, null));
        ane.X(this.P, yle.Bi, uleVar);
        vy0 vy0Var2 = this.P;
        int M = nm.M(16.0f);
        int i3 = yle.xi;
        int u0 = yle.u0(i3, uleVar);
        int i4 = yle.zi;
        int u02 = yle.u0(i4, uleVar);
        ane.R(vy0Var2, yle.h0(M, M, M, M, u0, u02, u02), ane.M(i3), ane.M(i4), uleVar);
        this.P.setTextSize(1, 14.0f);
        this.P.setTypeface(nm.o());
        this.P.setGravity(17);
        this.P.setPadding(nm.M(14.0f), 0, nm.M(14.0f), 0);
        addView(this.P, euh.d(-2, 28.0f, 53, 0.0f, 10.0f, 14.0f, 0.0f));
        this.P.setOnClickListener(new View.OnClickListener(this) { // from class: gu4
            public final /* synthetic */ FragmentContextView b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                oe2 groupCall;
                int i32;
                long j;
                TL_stories.StoryItem t;
                byte b32 = b4;
                boolean z = false;
                FragmentContextView fragmentContextView = this.b;
                switch (b32) {
                    case 0:
                        float[] fArr = FragmentContextView.Z0;
                        p02 p02Var = fragmentContextView.n;
                        ule uleVar2 = fragmentContextView.t0;
                        e eVar = fragmentContextView.h;
                        if (fragmentContextView.a0 == 2) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, uleVar2, eVar.getParentActivity());
                            String M0 = fj6.M0(2131744255, null);
                            ze zeVar = alertDialog$Builder.a;
                            zeVar.V = M0;
                            if (eVar instanceof an3) {
                                zeVar.X = fj6.M0(2131744257, null);
                            } else {
                                bxb e = p02Var.e();
                                k2d i42 = p02Var.i();
                                if (e != null) {
                                    zeVar.X = nm.X2(fj6.a0("StopLiveLocationAlertToGroupText", null, 2131744256, e.title));
                                } else if (i42 != null) {
                                    zeVar.X = nm.X2(fj6.a0("StopLiveLocationAlertToUserText", null, 2131744254, faf.k(i42, true)));
                                } else {
                                    zeVar.X = fj6.M0(2131754073, null);
                                }
                            }
                            alertDialog$Builder.j(fj6.M0(2131744261, null), new fu4(fragmentContextView));
                            alertDialog$Builder.g(fj6.M0(2131752532, null), null);
                            alertDialog$Builder.o();
                            TextView textView = (TextView) zeVar.d(-1);
                            if (textView != null) {
                                ane.X(textView, yle.k7, uleVar2);
                                break;
                            }
                        } else {
                            MediaController.x().l(true, true, false, false);
                            break;
                        }
                        break;
                    case 1:
                        float[] fArr2 = FragmentContextView.Z0;
                        p02 p02Var2 = fragmentContextView.n;
                        ule uleVar3 = fragmentContextView.t0;
                        e eVar2 = fragmentContextView.h;
                        int i5 = fragmentContextView.a0;
                        if (i5 == 6) {
                            wg6 wg6Var = wg6.Q;
                            if (wg6Var != null) {
                                long j2 = wg6Var.b;
                                int i6 = wg6Var.e;
                                if (i6 != t9f.w0) {
                                    LaunchActivity launchActivity = LaunchActivity.N1;
                                    if (launchActivity != null) {
                                        launchActivity.P0(i6);
                                    }
                                }
                                e T = LaunchActivity.T();
                                if (T != null && (t = mk7.w1(i6).S1().t(wg6Var.c, j2)) != null) {
                                    t.dialogId = j2;
                                    T.getOrCreateStoryViewer(i6).E(i6, fragmentContextView.getContext(), t, null);
                                    break;
                                }
                            }
                        } else if (i5 == 0) {
                            dc7 dc7Var = MediaController.x().y0;
                            if (eVar2 != null && dc7Var != null) {
                                if (dc7Var.W3()) {
                                    Activity X = nm.X(fragmentContextView.getContext());
                                    if (X instanceof LaunchActivity) {
                                        new j40(X, uleVar3).show();
                                        break;
                                    } else if (nm.G1(LaunchActivity.N1)) {
                                        new j40(LaunchActivity.N1, uleVar3).show();
                                        break;
                                    }
                                } else if (dc7.E0(dc7Var.k) == (p02Var2 != null ? p02Var2.a() : 0L)) {
                                    fragmentContextView.n.l(dc7Var.j1(), 0, false, 0, true, 0);
                                    break;
                                } else {
                                    long E0 = dc7.E0(dc7Var.k);
                                    Bundle bundle = new Bundle();
                                    if (gj3.B(E0)) {
                                        bundle.putInt("enc_id", (int) (E0 & 4294967295L));
                                    } else if (gj3.D(E0)) {
                                        bundle.putLong("user_id", E0);
                                    } else {
                                        bundle.putLong("chat_id", -E0);
                                    }
                                    bundle.putInt("message_id", dc7Var.j1());
                                    eVar2.presentFragment(new yv1(bundle), eVar2 instanceof yv1);
                                    break;
                                }
                            }
                        } else if (i5 == 1) {
                            fragmentContextView.getContext().startActivity(new Intent(fragmentContextView.getContext(), (Class<?>) LaunchActivity.class).setAction("voip"));
                            break;
                        } else if (i5 == 2) {
                            int i7 = t9f.w0;
                            if (p02Var2 != null) {
                                j = p02Var2.a();
                                i32 = eVar2.getCurrentAccount();
                            } else {
                                if (zk6.g() == 1) {
                                    for (int i8 = 0; i8 < 4; i8++) {
                                        if (!zk6.f(i8).M.isEmpty()) {
                                            yk6 yk6Var = (yk6) zk6.f(i8).M.get(0);
                                            j = yk6Var.a;
                                            i32 = yk6Var.h.K1;
                                        }
                                    }
                                }
                                i32 = i7;
                                j = 0;
                            }
                            if (j != 0) {
                                fragmentContextView.k(zk6.f(i32).h(j));
                                break;
                            } else {
                                eVar2.showDialog(new kta(fragmentContextView.getContext(), new fu4(fragmentContextView), uleVar3));
                                break;
                            }
                        } else if (i5 != 3) {
                            if (i5 != 4) {
                                if (i5 == 5) {
                                    yv1 yv1Var = (yv1) eVar2;
                                    if (eVar2.getSendMessagesHelper().A(yv1Var.a()) != null) {
                                        uv5 uv5Var = new uv5(fragmentContextView.getContext(), null, yv1Var, uleVar3);
                                        uv5Var.J0 = new n1(fragmentContextView, (byte) 22);
                                        eVar2.showDialog(uv5Var);
                                        fragmentContextView.c(false);
                                        break;
                                    }
                                }
                            } else if (eVar2.getParentActivity() != null && (groupCall = p02Var2.getGroupCall()) != null) {
                                bxb O0 = eVar2.getMessagesController().O0(Long.valueOf(groupCall.c));
                                r3c r3cVar = groupCall.b;
                                if (r3cVar != null && !r3cVar.rtmp_stream) {
                                    z = true;
                                }
                                ulf.l(O0, null, false, Boolean.valueOf(z), eVar2.getParentActivity(), eVar2, eVar2.getAccountInstance());
                                break;
                            }
                        } else if (VoIPService.getSharedInstance() != null && (fragmentContextView.getContext() instanceof LaunchActivity)) {
                            og5.O0((LaunchActivity) fragmentContextView.getContext(), j5.a(VoIPService.getSharedInstance().getAccount()), null, null, false, null);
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
                                j5.a(sharedInstance.getAccount());
                                oe2 oe2Var = sharedInstance.groupCall;
                                bxb chat = sharedInstance.getChat();
                                u3c u3cVar = (u3c) oe2Var.d.f(sharedInstance.getSelfId());
                                if (u3cVar != null && !u3cVar.can_self_unmute && u3cVar.muted && !qe2.w(14, chat)) {
                                }
                            }
                            boolean z2 = !sharedInstance.isMicMute();
                            fragmentContextView.S = z2;
                            sharedInstance.setMicMute(z2, false, true);
                            if (fragmentContextView.H.L(fragmentContextView.S ? 15 : 29)) {
                                boolean z3 = fragmentContextView.S;
                                ic9 ic9Var = fragmentContextView.H;
                                if (z3) {
                                    ic9Var.I(0);
                                } else {
                                    ic9Var.I(14);
                                }
                            }
                            fragmentContextView.y.d();
                            yle.E0().c(true);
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
        int i5 = yle.r7;
        ane.s(imageView5, i5, uleVar, mode);
        this.N.addView(this.O, euh.e(20, 20, 17));
        this.N.setBackground(yle.d0(yle.u0(i5, uleVar) & 436207615, 1, nm.M(14.0f)));
        this.N.setContentDescription(fj6.M0(2131743264, null));
        this.N.setOnClickListener(new z20((byte) 7));
        this.N.setVisibility(8);
        addView(this.N, euh.d(36, 36.0f, 53, 0.0f, 0.0f, 36.0f, 0.0f));
        if (!this.r0) {
            h();
        }
        ie0 ie0Var = new ie0(context, false);
        this.e0 = ie0Var;
        ie0Var.setAvatarsTextSize(nm.M(21.0f));
        this.e0.setDelegate(new iu4(this, (byte) 1));
        this.e0.setVisibility(8);
        addView(this.e0, euh.e(ex7.s1, 36, 51));
        this.H = new ic9(R.raw.voice_muted, nm.M(16.0f), nm.M(20.0f), true, null);
        nu4 nu4Var = new nu4(this, context);
        this.y = nu4Var;
        ane.s(nu4Var, yle.u7, uleVar, PorterDuff.Mode.SRC_IN);
        this.y.setBackground(yle.d0(yle.u0(i5, uleVar) & 436207615, 1, nm.M(14.0f)));
        this.y.setAnimation(this.H);
        this.y.setScaleType(scaleType);
        this.y.setVisibility(8);
        addView(this.y, euh.d(36, 36.0f, 53, 0.0f, 0.0f, 2.0f, 0.0f));
        final byte b5 = 4;
        this.y.setOnClickListener(new View.OnClickListener(this) { // from class: gu4
            public final /* synthetic */ FragmentContextView b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                oe2 groupCall;
                int i32;
                long j;
                TL_stories.StoryItem t;
                byte b32 = b5;
                boolean z = false;
                FragmentContextView fragmentContextView = this.b;
                switch (b32) {
                    case 0:
                        float[] fArr = FragmentContextView.Z0;
                        p02 p02Var = fragmentContextView.n;
                        ule uleVar2 = fragmentContextView.t0;
                        e eVar = fragmentContextView.h;
                        if (fragmentContextView.a0 == 2) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, uleVar2, eVar.getParentActivity());
                            String M0 = fj6.M0(2131744255, null);
                            ze zeVar = alertDialog$Builder.a;
                            zeVar.V = M0;
                            if (eVar instanceof an3) {
                                zeVar.X = fj6.M0(2131744257, null);
                            } else {
                                bxb e = p02Var.e();
                                k2d i42 = p02Var.i();
                                if (e != null) {
                                    zeVar.X = nm.X2(fj6.a0("StopLiveLocationAlertToGroupText", null, 2131744256, e.title));
                                } else if (i42 != null) {
                                    zeVar.X = nm.X2(fj6.a0("StopLiveLocationAlertToUserText", null, 2131744254, faf.k(i42, true)));
                                } else {
                                    zeVar.X = fj6.M0(2131754073, null);
                                }
                            }
                            alertDialog$Builder.j(fj6.M0(2131744261, null), new fu4(fragmentContextView));
                            alertDialog$Builder.g(fj6.M0(2131752532, null), null);
                            alertDialog$Builder.o();
                            TextView textView = (TextView) zeVar.d(-1);
                            if (textView != null) {
                                ane.X(textView, yle.k7, uleVar2);
                                break;
                            }
                        } else {
                            MediaController.x().l(true, true, false, false);
                            break;
                        }
                        break;
                    case 1:
                        float[] fArr2 = FragmentContextView.Z0;
                        p02 p02Var2 = fragmentContextView.n;
                        ule uleVar3 = fragmentContextView.t0;
                        e eVar2 = fragmentContextView.h;
                        int i52 = fragmentContextView.a0;
                        if (i52 == 6) {
                            wg6 wg6Var = wg6.Q;
                            if (wg6Var != null) {
                                long j2 = wg6Var.b;
                                int i6 = wg6Var.e;
                                if (i6 != t9f.w0) {
                                    LaunchActivity launchActivity = LaunchActivity.N1;
                                    if (launchActivity != null) {
                                        launchActivity.P0(i6);
                                    }
                                }
                                e T = LaunchActivity.T();
                                if (T != null && (t = mk7.w1(i6).S1().t(wg6Var.c, j2)) != null) {
                                    t.dialogId = j2;
                                    T.getOrCreateStoryViewer(i6).E(i6, fragmentContextView.getContext(), t, null);
                                    break;
                                }
                            }
                        } else if (i52 == 0) {
                            dc7 dc7Var = MediaController.x().y0;
                            if (eVar2 != null && dc7Var != null) {
                                if (dc7Var.W3()) {
                                    Activity X = nm.X(fragmentContextView.getContext());
                                    if (X instanceof LaunchActivity) {
                                        new j40(X, uleVar3).show();
                                        break;
                                    } else if (nm.G1(LaunchActivity.N1)) {
                                        new j40(LaunchActivity.N1, uleVar3).show();
                                        break;
                                    }
                                } else if (dc7.E0(dc7Var.k) == (p02Var2 != null ? p02Var2.a() : 0L)) {
                                    fragmentContextView.n.l(dc7Var.j1(), 0, false, 0, true, 0);
                                    break;
                                } else {
                                    long E0 = dc7.E0(dc7Var.k);
                                    Bundle bundle = new Bundle();
                                    if (gj3.B(E0)) {
                                        bundle.putInt("enc_id", (int) (E0 & 4294967295L));
                                    } else if (gj3.D(E0)) {
                                        bundle.putLong("user_id", E0);
                                    } else {
                                        bundle.putLong("chat_id", -E0);
                                    }
                                    bundle.putInt("message_id", dc7Var.j1());
                                    eVar2.presentFragment(new yv1(bundle), eVar2 instanceof yv1);
                                    break;
                                }
                            }
                        } else if (i52 == 1) {
                            fragmentContextView.getContext().startActivity(new Intent(fragmentContextView.getContext(), (Class<?>) LaunchActivity.class).setAction("voip"));
                            break;
                        } else if (i52 == 2) {
                            int i7 = t9f.w0;
                            if (p02Var2 != null) {
                                j = p02Var2.a();
                                i32 = eVar2.getCurrentAccount();
                            } else {
                                if (zk6.g() == 1) {
                                    for (int i8 = 0; i8 < 4; i8++) {
                                        if (!zk6.f(i8).M.isEmpty()) {
                                            yk6 yk6Var = (yk6) zk6.f(i8).M.get(0);
                                            j = yk6Var.a;
                                            i32 = yk6Var.h.K1;
                                        }
                                    }
                                }
                                i32 = i7;
                                j = 0;
                            }
                            if (j != 0) {
                                fragmentContextView.k(zk6.f(i32).h(j));
                                break;
                            } else {
                                eVar2.showDialog(new kta(fragmentContextView.getContext(), new fu4(fragmentContextView), uleVar3));
                                break;
                            }
                        } else if (i52 != 3) {
                            if (i52 != 4) {
                                if (i52 == 5) {
                                    yv1 yv1Var = (yv1) eVar2;
                                    if (eVar2.getSendMessagesHelper().A(yv1Var.a()) != null) {
                                        uv5 uv5Var = new uv5(fragmentContextView.getContext(), null, yv1Var, uleVar3);
                                        uv5Var.J0 = new n1(fragmentContextView, (byte) 22);
                                        eVar2.showDialog(uv5Var);
                                        fragmentContextView.c(false);
                                        break;
                                    }
                                }
                            } else if (eVar2.getParentActivity() != null && (groupCall = p02Var2.getGroupCall()) != null) {
                                bxb O0 = eVar2.getMessagesController().O0(Long.valueOf(groupCall.c));
                                r3c r3cVar = groupCall.b;
                                if (r3cVar != null && !r3cVar.rtmp_stream) {
                                    z = true;
                                }
                                ulf.l(O0, null, false, Boolean.valueOf(z), eVar2.getParentActivity(), eVar2, eVar2.getAccountInstance());
                                break;
                            }
                        } else if (VoIPService.getSharedInstance() != null && (fragmentContextView.getContext() instanceof LaunchActivity)) {
                            og5.O0((LaunchActivity) fragmentContextView.getContext(), j5.a(VoIPService.getSharedInstance().getAccount()), null, null, false, null);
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
                                j5.a(sharedInstance.getAccount());
                                oe2 oe2Var = sharedInstance.groupCall;
                                bxb chat = sharedInstance.getChat();
                                u3c u3cVar = (u3c) oe2Var.d.f(sharedInstance.getSelfId());
                                if (u3cVar != null && !u3cVar.can_self_unmute && u3cVar.muted && !qe2.w(14, chat)) {
                                }
                            }
                            boolean z2 = !sharedInstance.isMicMute();
                            fragmentContextView.S = z2;
                            sharedInstance.setMicMute(z2, false, true);
                            if (fragmentContextView.H.L(fragmentContextView.S ? 15 : 29)) {
                                boolean z3 = fragmentContextView.S;
                                ic9 ic9Var = fragmentContextView.H;
                                if (z3) {
                                    ic9Var.I(0);
                                } else {
                                    ic9Var.I(14);
                                }
                            }
                            fragmentContextView.y.d();
                            yle.E0().c(true);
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
        ane.s(this.I, i5, uleVar, mode);
        this.I.setBackground(yle.d0(yle.u0(i5, uleVar) & 436207615, 1, nm.M(14.0f)));
        this.I.setScaleType(scaleType);
        addView(this.I, euh.d(36, 36.0f, 53, 0.0f, 0.0f, 4.0f, 0.0f));
        this.I.setOnClickListener(new View.OnClickListener(this) { // from class: gu4
            public final /* synthetic */ FragmentContextView b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                oe2 groupCall;
                int i32;
                long j;
                TL_stories.StoryItem t;
                byte b32 = b3;
                boolean z = false;
                FragmentContextView fragmentContextView = this.b;
                switch (b32) {
                    case 0:
                        float[] fArr = FragmentContextView.Z0;
                        p02 p02Var = fragmentContextView.n;
                        ule uleVar2 = fragmentContextView.t0;
                        e eVar = fragmentContextView.h;
                        if (fragmentContextView.a0 == 2) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, uleVar2, eVar.getParentActivity());
                            String M0 = fj6.M0(2131744255, null);
                            ze zeVar = alertDialog$Builder.a;
                            zeVar.V = M0;
                            if (eVar instanceof an3) {
                                zeVar.X = fj6.M0(2131744257, null);
                            } else {
                                bxb e = p02Var.e();
                                k2d i42 = p02Var.i();
                                if (e != null) {
                                    zeVar.X = nm.X2(fj6.a0("StopLiveLocationAlertToGroupText", null, 2131744256, e.title));
                                } else if (i42 != null) {
                                    zeVar.X = nm.X2(fj6.a0("StopLiveLocationAlertToUserText", null, 2131744254, faf.k(i42, true)));
                                } else {
                                    zeVar.X = fj6.M0(2131754073, null);
                                }
                            }
                            alertDialog$Builder.j(fj6.M0(2131744261, null), new fu4(fragmentContextView));
                            alertDialog$Builder.g(fj6.M0(2131752532, null), null);
                            alertDialog$Builder.o();
                            TextView textView = (TextView) zeVar.d(-1);
                            if (textView != null) {
                                ane.X(textView, yle.k7, uleVar2);
                                break;
                            }
                        } else {
                            MediaController.x().l(true, true, false, false);
                            break;
                        }
                        break;
                    case 1:
                        float[] fArr2 = FragmentContextView.Z0;
                        p02 p02Var2 = fragmentContextView.n;
                        ule uleVar3 = fragmentContextView.t0;
                        e eVar2 = fragmentContextView.h;
                        int i52 = fragmentContextView.a0;
                        if (i52 == 6) {
                            wg6 wg6Var = wg6.Q;
                            if (wg6Var != null) {
                                long j2 = wg6Var.b;
                                int i6 = wg6Var.e;
                                if (i6 != t9f.w0) {
                                    LaunchActivity launchActivity = LaunchActivity.N1;
                                    if (launchActivity != null) {
                                        launchActivity.P0(i6);
                                    }
                                }
                                e T = LaunchActivity.T();
                                if (T != null && (t = mk7.w1(i6).S1().t(wg6Var.c, j2)) != null) {
                                    t.dialogId = j2;
                                    T.getOrCreateStoryViewer(i6).E(i6, fragmentContextView.getContext(), t, null);
                                    break;
                                }
                            }
                        } else if (i52 == 0) {
                            dc7 dc7Var = MediaController.x().y0;
                            if (eVar2 != null && dc7Var != null) {
                                if (dc7Var.W3()) {
                                    Activity X = nm.X(fragmentContextView.getContext());
                                    if (X instanceof LaunchActivity) {
                                        new j40(X, uleVar3).show();
                                        break;
                                    } else if (nm.G1(LaunchActivity.N1)) {
                                        new j40(LaunchActivity.N1, uleVar3).show();
                                        break;
                                    }
                                } else if (dc7.E0(dc7Var.k) == (p02Var2 != null ? p02Var2.a() : 0L)) {
                                    fragmentContextView.n.l(dc7Var.j1(), 0, false, 0, true, 0);
                                    break;
                                } else {
                                    long E0 = dc7.E0(dc7Var.k);
                                    Bundle bundle = new Bundle();
                                    if (gj3.B(E0)) {
                                        bundle.putInt("enc_id", (int) (E0 & 4294967295L));
                                    } else if (gj3.D(E0)) {
                                        bundle.putLong("user_id", E0);
                                    } else {
                                        bundle.putLong("chat_id", -E0);
                                    }
                                    bundle.putInt("message_id", dc7Var.j1());
                                    eVar2.presentFragment(new yv1(bundle), eVar2 instanceof yv1);
                                    break;
                                }
                            }
                        } else if (i52 == 1) {
                            fragmentContextView.getContext().startActivity(new Intent(fragmentContextView.getContext(), (Class<?>) LaunchActivity.class).setAction("voip"));
                            break;
                        } else if (i52 == 2) {
                            int i7 = t9f.w0;
                            if (p02Var2 != null) {
                                j = p02Var2.a();
                                i32 = eVar2.getCurrentAccount();
                            } else {
                                if (zk6.g() == 1) {
                                    for (int i8 = 0; i8 < 4; i8++) {
                                        if (!zk6.f(i8).M.isEmpty()) {
                                            yk6 yk6Var = (yk6) zk6.f(i8).M.get(0);
                                            j = yk6Var.a;
                                            i32 = yk6Var.h.K1;
                                        }
                                    }
                                }
                                i32 = i7;
                                j = 0;
                            }
                            if (j != 0) {
                                fragmentContextView.k(zk6.f(i32).h(j));
                                break;
                            } else {
                                eVar2.showDialog(new kta(fragmentContextView.getContext(), new fu4(fragmentContextView), uleVar3));
                                break;
                            }
                        } else if (i52 != 3) {
                            if (i52 != 4) {
                                if (i52 == 5) {
                                    yv1 yv1Var = (yv1) eVar2;
                                    if (eVar2.getSendMessagesHelper().A(yv1Var.a()) != null) {
                                        uv5 uv5Var = new uv5(fragmentContextView.getContext(), null, yv1Var, uleVar3);
                                        uv5Var.J0 = new n1(fragmentContextView, (byte) 22);
                                        eVar2.showDialog(uv5Var);
                                        fragmentContextView.c(false);
                                        break;
                                    }
                                }
                            } else if (eVar2.getParentActivity() != null && (groupCall = p02Var2.getGroupCall()) != null) {
                                bxb O0 = eVar2.getMessagesController().O0(Long.valueOf(groupCall.c));
                                r3c r3cVar = groupCall.b;
                                if (r3cVar != null && !r3cVar.rtmp_stream) {
                                    z = true;
                                }
                                ulf.l(O0, null, false, Boolean.valueOf(z), eVar2.getParentActivity(), eVar2, eVar2.getAccountInstance());
                                break;
                            }
                        } else if (VoIPService.getSharedInstance() != null && (fragmentContextView.getContext() instanceof LaunchActivity)) {
                            og5.O0((LaunchActivity) fragmentContextView.getContext(), j5.a(VoIPService.getSharedInstance().getAccount()), null, null, false, null);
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
                                j5.a(sharedInstance.getAccount());
                                oe2 oe2Var = sharedInstance.groupCall;
                                bxb chat = sharedInstance.getChat();
                                u3c u3cVar = (u3c) oe2Var.d.f(sharedInstance.getSelfId());
                                if (u3cVar != null && !u3cVar.can_self_unmute && u3cVar.muted && !qe2.w(14, chat)) {
                                }
                            }
                            boolean z2 = !sharedInstance.isMicMute();
                            fragmentContextView.S = z2;
                            sharedInstance.setMicMute(z2, false, true);
                            if (fragmentContextView.H.L(fragmentContextView.S ? 15 : 29)) {
                                boolean z3 = fragmentContextView.S;
                                ic9 ic9Var = fragmentContextView.H;
                                if (z3) {
                                    ic9Var.I(0);
                                } else {
                                    ic9Var.I(14);
                                }
                            }
                            fragmentContextView.y.d();
                            yle.E0().c(true);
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
        a6 a6Var = new a6(getContext(), (byte) 16);
        this.s = a6Var;
        addView(a6Var, euh.d(-1, -2.0f, 48, 96.0f, 3.0f, 96.0f, 0.0f));
        setOnClickListener(new View.OnClickListener(this) { // from class: gu4
            public final /* synthetic */ FragmentContextView b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                oe2 groupCall;
                int i32;
                long j;
                TL_stories.StoryItem t;
                byte b32 = b;
                boolean z = false;
                FragmentContextView fragmentContextView = this.b;
                switch (b32) {
                    case 0:
                        float[] fArr = FragmentContextView.Z0;
                        p02 p02Var = fragmentContextView.n;
                        ule uleVar2 = fragmentContextView.t0;
                        e eVar = fragmentContextView.h;
                        if (fragmentContextView.a0 == 2) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, uleVar2, eVar.getParentActivity());
                            String M0 = fj6.M0(2131744255, null);
                            ze zeVar = alertDialog$Builder.a;
                            zeVar.V = M0;
                            if (eVar instanceof an3) {
                                zeVar.X = fj6.M0(2131744257, null);
                            } else {
                                bxb e = p02Var.e();
                                k2d i42 = p02Var.i();
                                if (e != null) {
                                    zeVar.X = nm.X2(fj6.a0("StopLiveLocationAlertToGroupText", null, 2131744256, e.title));
                                } else if (i42 != null) {
                                    zeVar.X = nm.X2(fj6.a0("StopLiveLocationAlertToUserText", null, 2131744254, faf.k(i42, true)));
                                } else {
                                    zeVar.X = fj6.M0(2131754073, null);
                                }
                            }
                            alertDialog$Builder.j(fj6.M0(2131744261, null), new fu4(fragmentContextView));
                            alertDialog$Builder.g(fj6.M0(2131752532, null), null);
                            alertDialog$Builder.o();
                            TextView textView = (TextView) zeVar.d(-1);
                            if (textView != null) {
                                ane.X(textView, yle.k7, uleVar2);
                                break;
                            }
                        } else {
                            MediaController.x().l(true, true, false, false);
                            break;
                        }
                        break;
                    case 1:
                        float[] fArr2 = FragmentContextView.Z0;
                        p02 p02Var2 = fragmentContextView.n;
                        ule uleVar3 = fragmentContextView.t0;
                        e eVar2 = fragmentContextView.h;
                        int i52 = fragmentContextView.a0;
                        if (i52 == 6) {
                            wg6 wg6Var = wg6.Q;
                            if (wg6Var != null) {
                                long j2 = wg6Var.b;
                                int i6 = wg6Var.e;
                                if (i6 != t9f.w0) {
                                    LaunchActivity launchActivity = LaunchActivity.N1;
                                    if (launchActivity != null) {
                                        launchActivity.P0(i6);
                                    }
                                }
                                e T = LaunchActivity.T();
                                if (T != null && (t = mk7.w1(i6).S1().t(wg6Var.c, j2)) != null) {
                                    t.dialogId = j2;
                                    T.getOrCreateStoryViewer(i6).E(i6, fragmentContextView.getContext(), t, null);
                                    break;
                                }
                            }
                        } else if (i52 == 0) {
                            dc7 dc7Var = MediaController.x().y0;
                            if (eVar2 != null && dc7Var != null) {
                                if (dc7Var.W3()) {
                                    Activity X = nm.X(fragmentContextView.getContext());
                                    if (X instanceof LaunchActivity) {
                                        new j40(X, uleVar3).show();
                                        break;
                                    } else if (nm.G1(LaunchActivity.N1)) {
                                        new j40(LaunchActivity.N1, uleVar3).show();
                                        break;
                                    }
                                } else if (dc7.E0(dc7Var.k) == (p02Var2 != null ? p02Var2.a() : 0L)) {
                                    fragmentContextView.n.l(dc7Var.j1(), 0, false, 0, true, 0);
                                    break;
                                } else {
                                    long E0 = dc7.E0(dc7Var.k);
                                    Bundle bundle = new Bundle();
                                    if (gj3.B(E0)) {
                                        bundle.putInt("enc_id", (int) (E0 & 4294967295L));
                                    } else if (gj3.D(E0)) {
                                        bundle.putLong("user_id", E0);
                                    } else {
                                        bundle.putLong("chat_id", -E0);
                                    }
                                    bundle.putInt("message_id", dc7Var.j1());
                                    eVar2.presentFragment(new yv1(bundle), eVar2 instanceof yv1);
                                    break;
                                }
                            }
                        } else if (i52 == 1) {
                            fragmentContextView.getContext().startActivity(new Intent(fragmentContextView.getContext(), (Class<?>) LaunchActivity.class).setAction("voip"));
                            break;
                        } else if (i52 == 2) {
                            int i7 = t9f.w0;
                            if (p02Var2 != null) {
                                j = p02Var2.a();
                                i32 = eVar2.getCurrentAccount();
                            } else {
                                if (zk6.g() == 1) {
                                    for (int i8 = 0; i8 < 4; i8++) {
                                        if (!zk6.f(i8).M.isEmpty()) {
                                            yk6 yk6Var = (yk6) zk6.f(i8).M.get(0);
                                            j = yk6Var.a;
                                            i32 = yk6Var.h.K1;
                                        }
                                    }
                                }
                                i32 = i7;
                                j = 0;
                            }
                            if (j != 0) {
                                fragmentContextView.k(zk6.f(i32).h(j));
                                break;
                            } else {
                                eVar2.showDialog(new kta(fragmentContextView.getContext(), new fu4(fragmentContextView), uleVar3));
                                break;
                            }
                        } else if (i52 != 3) {
                            if (i52 != 4) {
                                if (i52 == 5) {
                                    yv1 yv1Var = (yv1) eVar2;
                                    if (eVar2.getSendMessagesHelper().A(yv1Var.a()) != null) {
                                        uv5 uv5Var = new uv5(fragmentContextView.getContext(), null, yv1Var, uleVar3);
                                        uv5Var.J0 = new n1(fragmentContextView, (byte) 22);
                                        eVar2.showDialog(uv5Var);
                                        fragmentContextView.c(false);
                                        break;
                                    }
                                }
                            } else if (eVar2.getParentActivity() != null && (groupCall = p02Var2.getGroupCall()) != null) {
                                bxb O0 = eVar2.getMessagesController().O0(Long.valueOf(groupCall.c));
                                r3c r3cVar = groupCall.b;
                                if (r3cVar != null && !r3cVar.rtmp_stream) {
                                    z = true;
                                }
                                ulf.l(O0, null, false, Boolean.valueOf(z), eVar2.getParentActivity(), eVar2, eVar2.getAccountInstance());
                                break;
                            }
                        } else if (VoIPService.getSharedInstance() != null && (fragmentContextView.getContext() instanceof LaunchActivity)) {
                            og5.O0((LaunchActivity) fragmentContextView.getContext(), j5.a(VoIPService.getSharedInstance().getAccount()), null, null, false, null);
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
                                j5.a(sharedInstance.getAccount());
                                oe2 oe2Var = sharedInstance.groupCall;
                                bxb chat = sharedInstance.getChat();
                                u3c u3cVar = (u3c) oe2Var.d.f(sharedInstance.getSelfId());
                                if (u3cVar != null && !u3cVar.can_self_unmute && u3cVar.muted && !qe2.w(14, chat)) {
                                }
                            }
                            boolean z2 = !sharedInstance.isMicMute();
                            fragmentContextView.S = z2;
                            sharedInstance.setMicMute(z2, false, true);
                            if (fragmentContextView.H.L(fragmentContextView.S ? 15 : 29)) {
                                boolean z3 = fragmentContextView.S;
                                ic9 ic9Var = fragmentContextView.H;
                                if (z3) {
                                    ic9Var.I(0);
                                } else {
                                    ic9Var.I(14);
                                }
                            }
                            fragmentContextView.y.d();
                            yle.E0().c(true);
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
        p02 p02Var = this.n;
        if (p02Var != null) {
            byte b = 3;
            if (this.W && ((i = this.a0) == 1 || i == 3)) {
                return;
            }
            b();
            org.telegram.ui.ActionBar.e eVar = this.h;
            fha A = eVar.getSendMessagesHelper().A(p02Var.a());
            View fragmentView = eVar.getFragmentView();
            if (!z && fragmentView != null && (fragmentView.getParent() == null || ((View) fragmentView.getParent()).getVisibility() != 0)) {
                z = true;
            }
            Dialog visibleDialog = eVar.getVisibleDialog();
            if ((j() || p02Var.q() || ((visibleDialog instanceof uv5) && !((uv5) visibleDialog).L)) && A != null) {
                A = null;
            }
            cp cpVar = this.x0;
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
                cpVar.d();
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.f = animatorSet2;
                animatorSet2.playTogether(ObjectAnimator.ofFloat(this, "topPadding", 0.0f));
                this.f.setDuration(220L);
                this.f.setInterpolator(i63.f);
                this.f.addListener(new ju4(this, b));
                this.f.start();
                return;
            }
            if (this.a0 != 5 && this.f != null && !z) {
                this.C0 = true;
                return;
            }
            r(5);
            if (z && this.V == 0.0f) {
                setTopPadding(nm.N(getStyleHeight()));
                pu4 pu4Var = this.s0;
                if (pu4Var != null) {
                    ((kpa) pu4Var).b(true);
                    ((kpa) this.s0).b(false);
                }
            }
            if (!this.W) {
                if (!z) {
                    AnimatorSet animatorSet3 = this.f;
                    if (animatorSet3 != null) {
                        animatorSet3.cancel();
                        this.f = null;
                    }
                    cpVar.d();
                    this.f = new AnimatorSet();
                    pu4 pu4Var2 = this.s0;
                    if (pu4Var2 != null) {
                        ((kpa) pu4Var2).b(true);
                    }
                    this.f.playTogether(ObjectAnimator.ofFloat(this, "topPadding", nm.N(getStyleHeight())));
                    this.f.setDuration(200L);
                    this.f.addListener(new ju4(this, (byte) 4));
                    this.f.start();
                }
                this.W = true;
                setVisibility(0);
            }
            int i3 = this.T;
            int i4 = A.l;
            if (i3 != i4) {
                this.T = i4;
                this.d.b(nm.X2(fj6.a0("ImportUploading", null, 2131748864, Integer.valueOf(i4))), false);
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
        boolean z2 = eVar instanceof an3;
        byte b = 0;
        boolean i = z2 ? zk6.g() != 0 : zk6.f(eVar.getCurrentAccount()).i(this.n.a());
        ku4 ku4Var = this.w0;
        if (!i) {
            this.v0 = -1;
            nm.r(ku4Var);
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
                this.f.addListener(new ju4(this, (byte) 11));
                this.f.start();
                return;
            }
            return;
        }
        b();
        r(2);
        this.b.setImageDrawable(new roa(getContext(), 1));
        if (z && this.V == 0.0f) {
            setTopPadding(nm.N(getStyleHeight()));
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
                animatorSet4.playTogether(ObjectAnimator.ofFloat(this, "topPadding", nm.N(getStyleHeight())));
                this.f.setDuration(200L);
                this.f.addListener(new ju4(this, b));
                this.f.start();
            }
            this.W = true;
            setVisibility(0);
        }
        if (!z2) {
            ku4Var.run();
            f();
            return;
        }
        String M02 = fj6.M0(2131748476, null);
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < 4; i2++) {
            arrayList.addAll(zk6.f(i2).M);
        }
        if (arrayList.size() == 1) {
            yk6 yk6Var = (yk6) arrayList.get(0);
            long E0 = dc7.E0(yk6Var.h.k);
            boolean D = gj3.D(E0);
            dc7 dc7Var = yk6Var.h;
            if (D) {
                G = faf.k(mk7.w1(dc7Var.K1).b2(Long.valueOf(E0)), true);
                M0 = fj6.M0(2131753918, null);
            } else {
                bxb O0 = mk7.w1(dc7Var.K1).O0(Long.valueOf(-E0));
                G = O0 != null ? O0.title : "";
                M0 = fj6.M0(2131753917, null);
            }
        } else {
            G = fj6.G(arrayList.size(), "Chats", new Object[0]);
            M0 = fj6.M0(2131753916, null);
        }
        String format = String.format(M0, M02, G);
        int indexOf = format.indexOf(M02);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(format);
        int i3 = 0;
        while (i3 < 2) {
            lu4 lu4Var = this.d;
            TextView textView = i3 == 0 ? lu4Var.getTextView() : lu4Var.getNextTextView();
            if (textView != null) {
                textView.setEllipsize(TextUtils.TruncateAt.END);
            }
            i3++;
        }
        spannableStringBuilder.setSpan(new s6f(nm.o(), yle.u0(yle.n7, this.t0)), indexOf, M02.length() + indexOf, 18);
        this.d.b(spannableStringBuilder, false);
    }

    @Override // ax7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        VoIPService sharedInstance;
        u3c u3cVar;
        if (i == ex7.M4) {
            d(false);
            return;
        }
        if (i == ex7.H2) {
            e(false);
            return;
        }
        int i3 = ex7.O4;
        p02 p02Var = this.n;
        if (i == i3) {
            if (p02Var != null) {
                if (p02Var.a() == ((Long) objArr[0]).longValue()) {
                    f();
                    return;
                }
                return;
            }
            return;
        }
        if (i == ex7.j2 || i == ex7.i2 || i == ex7.h2 || i == ex7.E2) {
            int i4 = this.a0;
            if (i4 == 1 || i4 == 3 || i4 == 4) {
                a(false);
            }
            g(false);
            return;
        }
        int i5 = ex7.w2;
        if (i == i5 || i == ex7.x2 || i == ex7.G2) {
            a(false);
            if (this.a0 != 3 || (sharedInstance = VoIPService.getSharedInstance()) == null || sharedInstance.groupCall == null) {
                return;
            }
            if (i == i5) {
                sharedInstance.registerStateListener(this);
            }
            int callState = sharedInstance.getCallState();
            if (callState == 1 || callState == 2 || callState == 6 || callState == 5 || this.y == null || (u3cVar = (u3c) sharedInstance.groupCall.d.f(sharedInstance.getSelfId())) == null || u3cVar.can_self_unmute || !u3cVar.muted || qe2.w(14, sharedInstance.getChat())) {
                return;
            }
            sharedInstance.setMicMute(true, false, false);
            long uptimeMillis = SystemClock.uptimeMillis();
            this.y.dispatchTouchEvent(MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0));
            return;
        }
        if (i == ex7.D2) {
            b();
            if (this.W && this.a0 == 4) {
                oe2 groupCall = p02Var.getGroupCall();
                if (groupCall != null && this.e != null) {
                    if (groupCall.k()) {
                        this.e.b(fj6.W(4, groupCall.b.schedule_date, true), false);
                    } else {
                        r3c r3cVar = groupCall.b;
                        int i6 = r3cVar.participants_count;
                        lu4 lu4Var = this.e;
                        boolean z = r3cVar.rtmp_stream;
                        if (i6 == 0) {
                            lu4Var.b(fj6.M0(z ? 2131742946 : 2131748220, null), false);
                        } else {
                            lu4Var.b(fj6.G(i6, z ? "ViewersWatching" : "Participants", new Object[0]), false);
                        }
                    }
                }
                o(true);
                return;
            }
            return;
        }
        if (i == ex7.x1) {
            int i7 = this.a0;
            if (i7 == 1 || i7 == 3 || i7 == 4) {
                a(false);
            }
            c(false);
            return;
        }
        if (i == ex7.S4) {
            q(true);
            return;
        }
        int i8 = ex7.W4;
        tc1 tc1Var = this.a;
        if (i == i8) {
            if (VoIPService.getSharedInstance() == null || VoIPService.getSharedInstance().isMicMute()) {
                this.Q0 = 0.0f;
            } else {
                this.Q0 = Math.min(8500.0f, ((Float) objArr[0]).floatValue() * 4000.0f) / 8500.0f;
            }
            if (VoIPService.getSharedInstance() != null) {
                yle.E0().a(Math.max(this.P0, this.Q0));
                tc1Var.f(Math.max(this.P0, this.Q0));
                return;
            }
            return;
        }
        if (i != ex7.X4) {
            if (i == ex7.g2 && this.a0 == 0) {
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
            yle.E0().a(Math.max(this.P0, this.Q0));
            tc1Var.f(Math.max(this.P0, this.Q0));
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
        qu4 qu4Var;
        dc7 dc7Var;
        if (this.r != null) {
            if (!this.U0 || getVisibility() == 0) {
                int i2 = this.a0;
                float f12 = 1.0f;
                if (i2 == 3 || i2 == 1) {
                    yle.E0().c(this.S0);
                    this.a.h(this.S0);
                    getStyleHeight();
                    Typeface typeface = nm.a;
                    r E0 = yle.E0();
                    float measuredWidth = getMeasuredWidth();
                    float measuredHeight = getMeasuredHeight();
                    Paint paint = E0.m;
                    int i3 = 0;
                    while (true) {
                        qu4[] qu4VarArr = E0.a;
                        if (i3 >= qu4VarArr.length) {
                            break;
                        }
                        qu4 qu4Var2 = qu4VarArr[i3];
                        int i4 = qu4Var2.i;
                        if (i4 == 0) {
                            if (qu4Var2.j != yle.v0(null, qu4Var2.m, false) || qu4Var2.k != yle.v0(null, qu4Var2.n, false)) {
                                qu4Var2.a();
                            }
                        } else if (i4 == 1) {
                            if (qu4Var2.j != yle.v0(null, qu4Var2.o, false) || qu4Var2.k != yle.v0(null, qu4Var2.p, false)) {
                                qu4Var2.a();
                            }
                        } else if (i4 == 3 && (qu4Var2.j != yle.v0(null, qu4Var2.q, false) || qu4Var2.k != yle.v0(null, qu4Var2.r, false))) {
                            qu4Var2.a();
                        }
                        i3++;
                    }
                    boolean z5 = E0.l.size() > 0;
                    if (0.0f <= measuredHeight) {
                        qu4 qu4Var3 = E0.b;
                        if (qu4Var3 != null && (qu4Var = E0.c) != null) {
                            int i5 = qu4Var.i;
                            int i6 = qu4Var3.i;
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
                                                qu4 qu4Var4 = E0.b;
                                                if (qu4Var4 == null) {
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
                                                    Matrix matrix = qu4Var4.h;
                                                    z3 = z2;
                                                    int i9 = qu4Var4.i;
                                                    if (i9 == 2) {
                                                        f5 = measuredWidth;
                                                        z4 = z;
                                                    } else {
                                                        float f26 = qu4Var4.e;
                                                        if (f26 == f24 || qu4Var4.f >= f26) {
                                                            SecureRandom secureRandom = Utilities.b;
                                                            f8 = f25;
                                                            qu4Var4.e = secureRandom.nextInt(700) + 500;
                                                            qu4Var4.f = f24;
                                                            if (qu4Var4.a == -1.0f) {
                                                                z4 = z;
                                                                if (i9 == 3) {
                                                                    f5 = measuredWidth;
                                                                    f9 = 100.0f;
                                                                    qu4Var4.a = zt6.d(secureRandom.nextInt(100), 0.05f, 100.0f, -0.3f);
                                                                    qu4Var4.b = zt6.d(secureRandom.nextInt(100), 0.05f, 100.0f, 0.7f);
                                                                } else {
                                                                    f5 = measuredWidth;
                                                                    f9 = 100.0f;
                                                                    if (i9 == 0) {
                                                                        qu4Var4.a = zt6.d(secureRandom.nextInt(100), 0.2f, 100.0f, -0.3f);
                                                                        qu4Var4.b = zt6.d(secureRandom.nextInt(100), 0.3f, 100.0f, 0.7f);
                                                                    } else {
                                                                        qu4Var4.a = h50.B(secureRandom.nextInt(100), 100.0f, 0.2f, 1.1f);
                                                                        qu4Var4.b = (secureRandom.nextInt(100) * 4.0f) / 100.0f;
                                                                    }
                                                                }
                                                            } else {
                                                                f5 = measuredWidth;
                                                                z4 = z;
                                                                f9 = 100.0f;
                                                            }
                                                            qu4Var4.c = qu4Var4.a;
                                                            qu4Var4.d = qu4Var4.b;
                                                            if (i9 == 3) {
                                                                qu4Var4.a = zt6.d(secureRandom.nextInt(100), 0.05f, f9, -0.3f);
                                                                qu4Var4.b = zt6.d(secureRandom.nextInt(100), 0.05f, f9, 0.7f);
                                                            } else if (i9 == 0) {
                                                                qu4Var4.a = zt6.d(secureRandom.nextInt(100), 0.2f, f9, -0.3f);
                                                                qu4Var4.b = zt6.d(secureRandom.nextInt(100), 0.3f, f9, 0.7f);
                                                            } else {
                                                                qu4Var4.a = h50.B(secureRandom.nextInt(100), f9, 0.2f, 1.1f);
                                                                qu4Var4.b = (secureRandom.nextInt(100) * 4.0f) / f9;
                                                            }
                                                        } else {
                                                            f8 = f25;
                                                            f5 = measuredWidth;
                                                            z4 = z;
                                                        }
                                                        float f27 = j;
                                                        float f28 = (f27 * 0.02f * f8) + (f27 * f3) + qu4Var4.f;
                                                        qu4Var4.f = f28;
                                                        float f29 = qu4Var4.e;
                                                        if (f28 > f29) {
                                                            qu4Var4.f = f29;
                                                            f28 = f29;
                                                        }
                                                        float interpolation = i63.g.getInterpolation(f28 / f29);
                                                        float f30 = i8;
                                                        float f31 = qu4Var4.c;
                                                        float f32 = ((((qu4Var4.a - f31) * interpolation) + f31) * f30) - 200.0f;
                                                        float f33 = qu4Var4.d;
                                                        float f34 = ((((qu4Var4.b - f33) * interpolation) + f33) * i7) - 200.0f;
                                                        float f35 = (f30 / 400.0f) * ((i9 == 0 || i9 == 3) ? 3.0f : 1.5f);
                                                        matrix.reset();
                                                        matrix.postTranslate(f32, f34);
                                                        matrix.postScale(f35, f35, f32 + 200.0f, f34 + 200.0f);
                                                        qu4Var4.g.setLocalMatrix(matrix);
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
                                                qu4 qu4Var5 = E0.c;
                                                if (qu4Var5 == null) {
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
                                                    qu4Var5.b(paint);
                                                    f3 = f12;
                                                    z3 = z2;
                                                    f5 = measuredWidth;
                                                    z4 = z;
                                                    f6 = 0.0f;
                                                }
                                            }
                                            if (i != 1) {
                                                paint.setAlpha(ex7.d4);
                                            } else if (z4) {
                                                paint.setAlpha(ex7.d4);
                                            } else {
                                                paint.setAlpha((int) (255.0f * f7));
                                            }
                                            if (i == 1 && z4) {
                                                E0.n.rewind();
                                                f10 = f2;
                                                float f36 = f6;
                                                float f37 = f5;
                                                E0.n.addCircle(f5 - nm.M(18.0f), oq1.x(measuredHeight, f10, 2.0f, f10), sh4.h(f37, f36, 1.1f, f7), Path.Direction.CW);
                                                canvas.save();
                                                canvas.clipPath(E0.n);
                                                measuredWidth = f37;
                                                j2 = j;
                                                f11 = 0.0f;
                                                canvas.drawRoundRect(f36, f10, measuredWidth, measuredHeight, nm.M(18.0f), nm.M(18.0f), paint);
                                                canvas.restore();
                                            } else {
                                                j2 = j;
                                                f10 = f2;
                                                measuredWidth = f5;
                                                f11 = 0.0f;
                                                canvas.drawRoundRect(f6, f10, measuredWidth, measuredHeight, nm.M(18.0f), nm.M(18.0f), paint);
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
                if (this.a0 == 0 && (dc7Var = MediaController.x().y0) != null) {
                    float f38 = -nm.O(f);
                    float V1 = nm.V1(f38, nm.O(f) + getMeasuredWidth(), dc7Var.b0);
                    float measuredHeight2 = getMeasuredHeight();
                    float O = measuredHeight2 - nm.O(2.0f);
                    int u0 = yle.u0(yle.Ql, this.t0);
                    Paint paint2 = this.T0;
                    paint2.setColor(u0);
                    canvas.drawRoundRect(f38, O, V1, measuredHeight2, nm.O(f), nm.O(f), paint2);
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
        wg6 wg6Var = wg6.Q;
        cp cpVar = this.x0;
        byte b = 6;
        if (wg6Var != null) {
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
                cpVar.d();
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.f = animatorSet2;
                animatorSet2.playTogether(ObjectAnimator.ofFloat(this, "topPadding", 0.0f));
                this.f.setDuration(220L);
                this.f.setInterpolator(i63.f);
                this.f.addListener(new ju4(this, b));
                this.f.start();
                return;
            }
            r(6);
            if (this.W) {
                setTopPadding(nm.N(getStyleHeight()));
                setVisibility(0);
            } else {
                if (z) {
                    setTopPadding(nm.N(getStyleHeight()));
                    n();
                } else {
                    AnimatorSet animatorSet3 = this.f;
                    if (animatorSet3 != null) {
                        animatorSet3.cancel();
                        this.f = null;
                    }
                    this.f = new AnimatorSet();
                    this.y0.d();
                    this.f.playTogether(ObjectAnimator.ofFloat(this, "topPadding", nm.N(getStyleHeight())));
                    this.f.setDuration(220L);
                    this.f.setInterpolator(i63.f);
                    this.f.addListener(new ju4(this, (byte) 7));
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
                    cpVar.d();
                    AnimatorSet animatorSet5 = new AnimatorSet();
                    this.f = animatorSet5;
                    animatorSet5.playTogether(ObjectAnimator.ofFloat(this, "topPadding", 0.0f));
                    this.f.setDuration(220L);
                    this.f.setInterpolator(i63.f);
                    this.f.addListener(new ju4(this, (byte) 5));
                    this.f.start();
                }
            } else if (z2 && this.a0 == -1) {
                this.W = false;
                setVisibility(8);
            }
        }
        wg6 wg6Var2 = wg6.Q;
        if (wg6Var2 == null || this.a0 != 6) {
            return;
        }
        lu4 lu4Var = this.d;
        r3c r3cVar = wg6Var2.s;
        lu4Var.setText(fj6.H(',', "LiveStoryTopPanelWatching", Math.max(1, r3cVar != null ? r3cVar.participants_count : 0)));
    }

    public final void f() {
        int i;
        k2d k2dVar;
        int i2;
        String format;
        p02 p02Var = this.n;
        if (p02Var == null || this.d == null) {
            return;
        }
        b();
        long a = p02Var.a();
        int currentAccount = this.h.getCurrentAccount();
        ArrayList arrayList = (ArrayList) zk6.f(currentAccount).c.f(a);
        byte b = 3;
        if (!this.u0) {
            zk6 f = zk6.f(currentAccount);
            sp6 sp6Var = f.K;
            if (sp6Var.h(a) < 0) {
                sp6Var.k(a, Boolean.TRUE);
                n2e n2eVar = new n2e();
                n2eVar.peer = f.getMessagesController().n1(a);
                n2eVar.limit = 100;
                f.getConnectionsManager().sendRequest(n2eVar, new ww2(f, a, b));
            }
            this.u0 = true;
        }
        if (arrayList != null) {
            long e = t9f.h(currentAccount).e();
            int currentTime = ConnectionsManager.getInstance(currentAccount).getCurrentTime();
            k2dVar = null;
            i2 = 0;
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                TLRPC.Message message = (TLRPC.Message) arrayList.get(i3);
                TLRPC.MessageMedia messageMedia = message.media;
                if (messageMedia != null && message.date + messageMedia.period > currentTime) {
                    long G1 = dc7.G1(message.from_id);
                    if (k2dVar == null && G1 != e) {
                        k2dVar = mk7.w1(currentAccount).b2(Long.valueOf(G1));
                    }
                    i2++;
                }
            }
            i = 0;
        } else {
            i = 0;
            k2dVar = null;
            i2 = 0;
        }
        if (this.v0 != i2) {
            this.v0 = i2;
            String M0 = fj6.M0(2131748476, null);
            if (i2 == 0) {
                format = M0;
            } else {
                int i4 = i2 - 1;
                if (!zk6.f(currentAccount).i(a)) {
                    int i5 = i;
                    if (i4 != 0) {
                        String k = faf.k(k2dVar, true);
                        String G = fj6.G(i4, "AndOther", new Object[i5]);
                        Object[] objArr = new Object[3];
                        objArr[i5] = M0;
                        objArr[1] = k;
                        objArr[2] = G;
                        format = String.format("%1$s - %2$s %3$s", objArr);
                    } else {
                        String k2 = faf.k(k2dVar, true);
                        Object[] objArr2 = new Object[2];
                        objArr2[i5] = M0;
                        objArr2[1] = k2;
                        format = String.format("%1$s - %2$s", objArr2);
                    }
                } else if (i4 == 0) {
                    String M02 = fj6.M0(2131752107, null);
                    Object[] objArr3 = new Object[2];
                    objArr3[i] = M0;
                    objArr3[1] = M02;
                    format = String.format("%1$s - %2$s", objArr3);
                } else if (i4 != 1 || k2dVar == null) {
                    String M03 = fj6.M0(2131752107, null);
                    int i6 = i;
                    String G2 = fj6.G(i4, "AndOther", new Object[i6]);
                    Object[] objArr4 = new Object[3];
                    objArr4[i6] = M0;
                    objArr4[1] = M03;
                    objArr4[2] = G2;
                    format = String.format("%1$s - %2$s %3$s", objArr4);
                } else {
                    Object[] objArr5 = new Object[1];
                    objArr5[i] = faf.k(k2dVar, true);
                    String a0 = fj6.a0("SharingYouAndOtherName", null, 2131744891, objArr5);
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
                lu4 lu4Var = this.d;
                TextView textView = i7 == 0 ? lu4Var.getTextView() : lu4Var.getNextTextView();
                if (textView != null) {
                    textView.setEllipsize(TextUtils.TruncateAt.END);
                }
                i7++;
            }
            if (indexOf >= 0) {
                spannableStringBuilder.setSpan(new s6f(nm.o(), yle.u0(yle.n7, this.t0)), indexOf, M0.length() + indexOf, 18);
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
        dc7 dc7Var = MediaController.x().y0;
        View fragmentView = this.h.getFragmentView();
        boolean z3 = (z || fragmentView == null || (fragmentView.getParent() != null && ((View) fragmentView.getParent()).getVisibility() == 0)) ? z : true;
        boolean z4 = this.W;
        cp cpVar = this.x0;
        if (dc7Var == null || dc7Var.j1() == 0 || dc7.Z4(dc7Var.k)) {
            this.U = null;
            boolean z5 = (!this.d0 || VoIPService.getSharedInstance() == null || VoIPService.getSharedInstance().isHangingUp() || VoIPService.getSharedInstance().getCallState() == 15 || th5.d()) ? false : true;
            boolean z6 = z5;
            z6 = z5;
            if (!j() && !z5) {
                p02 p02Var = this.n;
                z6 = z5;
                if (p02Var != null) {
                    z6 = z5;
                    if (!th5.d()) {
                        oe2 groupCall = p02Var.getGroupCall();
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
            r7 r7Var = this.J;
            if (r7Var != null && r7Var.z()) {
                this.J.V(null, null);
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
            cpVar.d();
            AnimatorSet animatorSet2 = new AnimatorSet();
            this.f = animatorSet2;
            animatorSet2.playTogether(ObjectAnimator.ofFloat(this, "topPadding", 0.0f));
            this.f.setDuration(200L);
            pu4 pu4Var = this.s0;
            if (pu4Var != null) {
                ((kpa) pu4Var).b(true);
            }
            this.f.addListener(new ju4(this, z2 ? 1 : 0));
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
            setTopPadding(nm.N(getStyleHeight()));
            pu4 pu4Var2 = this.s0;
            if (pu4Var2 != null) {
                ((kpa) pu4Var2).b(true);
                ((kpa) this.s0).b(false);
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
                cpVar.d();
                this.f = new AnimatorSet();
                pu4 pu4Var3 = this.s0;
                if (pu4Var3 != null) {
                    ((kpa) pu4Var3).b(true);
                }
                this.f.playTogether(ObjectAnimator.ofFloat(this, "topPadding", nm.N(getStyleHeight())));
                this.f.setDuration(200L);
                this.f.addListener(new ju4(this, b));
                this.f.start();
            }
            this.W = true;
            setVisibility(0);
        }
        boolean G = MediaController.x().G();
        pp8 pp8Var = this.c;
        if (G) {
            pp8Var.a(false, !z3);
            this.b.setContentDescription(fj6.M0(2131754925, null));
        } else {
            pp8Var.a(true, !z3);
            this.b.setContentDescription(fj6.M0(2131754926, null));
        }
        if (this.U == dc7Var && i2 == 0) {
            return;
        }
        this.U = dc7Var;
        if (dc7.f5(dc7Var.k) || this.U.u4()) {
            this.c0 = false;
            r7 r7Var2 = this.J;
            if (r7Var2 != null) {
                r7Var2.setAlpha(1.0f);
                this.J.setEnabled(true);
            }
            this.d.setPadding(0, 0, nm.M(44.0f) + this.Q, 0);
            spannableStringBuilder = new SpannableStringBuilder(sh4.r(dc7Var.B1(true), " ", dc7Var.D1(true)));
            int i3 = 0;
            while (i3 < 2) {
                lu4 lu4Var = this.d;
                TextView textView = i3 == 0 ? lu4Var.getTextView() : lu4Var.getNextTextView();
                if (textView != null) {
                    textView.setEllipsize(TextUtils.TruncateAt.MIDDLE);
                }
                i3++;
            }
            q(false);
        } else {
            this.c0 = true;
            if (this.J != null) {
                double P0 = dc7Var.P0();
                r7 r7Var3 = this.J;
                if (P0 >= 600.0d) {
                    r7Var3.setAlpha(1.0f);
                    this.J.setEnabled(true);
                    this.d.setPadding(0, 0, nm.M(44.0f) + this.Q, 0);
                    q(false);
                } else {
                    r7Var3.setAlpha(0.0f);
                    this.J.setEnabled(false);
                    this.d.setPadding(0, 0, this.Q, 0);
                }
            } else {
                this.d.setPadding(0, 0, this.Q, 0);
            }
            spannableStringBuilder = new SpannableStringBuilder(sh4.r(dc7Var.B1(true), " - ", dc7Var.D1(true)));
            int i4 = 0;
            while (i4 < 2) {
                lu4 lu4Var2 = this.d;
                TextView textView2 = i4 == 0 ? lu4Var2.getTextView() : lu4Var2.getNextTextView();
                if (textView2 != null) {
                    textView2.setEllipsize(TextUtils.TruncateAt.END);
                }
                i4++;
            }
        }
        spannableStringBuilder.setSpan(new s6f(nm.o(), yle.u0(yle.n7, this.t0)), 0, dc7Var.B1(true).length(), 18);
        this.d.b(spannableStringBuilder, !z3 && z4 && this.c0);
    }

    public tc1 getCapsuleBlobDrawable() {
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
        int i = yle.d5;
        ule uleVar = this.t0;
        r7 r7Var = new r7(context, null, 0, yle.u0(i, uleVar), false, this.t0);
        this.J = r7Var;
        if (r7Var.getIconView() != null) {
            ane.s(this.J.getIconView(), i, uleVar, PorterDuff.Mode.SRC_IN);
        }
        this.J.setAdditionalYOffset(nm.M(30.0f));
        this.J.setLongClickEnabled(false);
        this.J.setVisibility(8);
        this.J.setTag(null);
        this.J.setShowSubmenuByMove(false);
        this.J.setContentDescription(fj6.M0(2131754800, null));
        this.J.setDelegate(new fu4(this));
        r7 r7Var2 = this.J;
        vya vyaVar = new vya();
        this.K = vyaVar;
        r7Var2.setIcon(vyaVar);
        float[] fArr = {1.0f, 1.5f, 2.0f};
        v7 v7Var = new v7(getContext(), uleVar);
        this.L = v7Var;
        v7Var.setRoundRadiusDp(6.0f);
        this.L.setDrawShadow(true);
        this.L.setOnValueChange(new ga2(this, (byte) 29));
        p7 B = this.J.B(0, R.drawable.msg_speed_slow, fj6.M0(2131744686, null));
        p7[] p7VarArr = this.M;
        p7VarArr[0] = B;
        p7VarArr[1] = this.J.B(1, R.drawable.msg_speed_normal, fj6.M0(2131744687, null));
        p7VarArr[2] = this.J.B(2, R.drawable.msg_speed_medium, fj6.M0(2131744688, null));
        p7VarArr[3] = this.J.B(3, R.drawable.msg_speed_fast, fj6.M0(2131744690, null));
        byte b = 4;
        p7VarArr[4] = this.J.B(4, R.drawable.msg_speed_veryfast, fj6.M0(2131744684, null));
        p7VarArr[5] = this.J.B(5, R.drawable.msg_speed_superfast, fj6.M0(2131744685, null));
        if (nm.p >= 3.0f) {
            this.J.setPadding(0, 1, 0, 0);
        }
        this.J.setAdditionalXOffset(nm.M(8.0f));
        addView(this.J, euh.d(36, 36.0f, 53, 0.0f, 0.0f, 36.0f, 0.0f));
        this.J.setOnClickListener(new vh3(this, fArr, (byte) 14));
        this.J.setOnLongClickListener(new ku(this, b));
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

    public final void k(yk6 yk6Var) {
        if (yk6Var != null) {
            org.telegram.ui.ActionBar.e eVar = this.h;
            if (eVar.getParentActivity() instanceof LaunchActivity) {
                LaunchActivity launchActivity = (LaunchActivity) eVar.getParentActivity();
                launchActivity.P0(yk6Var.h.K1);
                lk6 lk6Var = new lk6(2);
                lk6Var.O0(yk6Var.h);
                lk6Var.P0 = new k12((Object) yk6Var, dc7.E0(yk6Var.h.k), (byte) 6);
                launchActivity.u0(lk6Var);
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
            a0 = fj6.M0(2131753855, null);
            if (Math.abs(f - 2.0f) < 0.05f) {
                i = R.raw.speed_2to1;
            }
        } else if (z && i(f2, 1.5f) && i(f, 1.0f)) {
            a0 = fj6.a0("AudioSpeedCustom", null, 2131753857, vya.a(f2));
            i = R.raw.speed_1to15;
        } else if (z && i(f2, 2.0f) && i(f, 1.5f)) {
            a0 = fj6.M0(2131753856, null);
            i = R.raw.speed_15to2;
        } else {
            a0 = fj6.a0("AudioSpeedCustom", null, 2131753857, vya.a(f2));
        }
        v41.b0(this.h).Q(i, 36, a0).j();
    }

    public final void m() {
        zia ziaVar = this.O0;
        if (ziaVar != null) {
            ziaVar.a();
            this.O0 = null;
        }
        for (int i = 0; i < 4; i++) {
            bx7[] bx7VarArr = this.N0;
            bx7 bx7Var = bx7VarArr[i];
            if (bx7Var != null) {
                bx7Var.a();
                bx7VarArr[i] = null;
            }
        }
    }

    public final void n() {
        vf1 vf1Var = this.R;
        if (vf1Var == null || vf1Var.g < 1.0f) {
            this.R0 = true;
        } else {
            this.R0 = false;
            nm.i3(new iu4(this, (byte) 0), 150L);
        }
    }

    public final void o(boolean z) {
        oe2 oe2Var;
        int i;
        k2d k2dVar;
        ValueAnimator valueAnimator;
        b();
        if (!z && (valueAnimator = this.e0.a.f) != null) {
            valueAnimator.cancel();
            this.e0.a.f = null;
        }
        he0 he0Var = this.e0.a;
        if (he0Var.f != null) {
            he0Var.g = true;
            return;
        }
        int i2 = this.a0;
        int i3 = this.q0;
        p02 p02Var = this.n;
        if (i2 == 4) {
            if (p02Var != null) {
                oe2Var = p02Var.getGroupCall();
                i3 = this.h.getCurrentAccount();
            } else {
                oe2Var = null;
            }
            i = i3;
            k2dVar = null;
        } else if (VoIPService.getSharedInstance() != null) {
            oe2Var = VoIPService.getSharedInstance().groupCall;
            k2dVar = p02Var != null ? null : VoIPService.getSharedInstance().getUser();
            i = VoIPService.getSharedInstance().getAccount();
        } else {
            oe2Var = null;
            i = i3;
            k2dVar = null;
        }
        if (oe2Var != null) {
            ArrayList arrayList = oe2Var.e;
            int size = arrayList.size();
            for (int i4 = 0; i4 < 3; i4++) {
                ie0 ie0Var = this.e0;
                if (i4 < size) {
                    ie0Var.b(i4, i, (TLObject) arrayList.get(i4));
                } else {
                    ie0Var.b(i4, i, null);
                }
            }
        } else if (k2dVar != null) {
            this.e0.b(0, i, k2dVar);
            for (int i5 = 1; i5 < 3; i5++) {
                this.e0.b(i5, i, null);
            }
        } else {
            for (int i6 = 0; i6 < 3; i6++) {
                this.e0.b(i6, i, null);
            }
        }
        this.e0.a(z);
        if (this.a0 != 4 || oe2Var == null) {
            return;
        }
        int min = oe2Var.b.rtmp_stream ? 0 : Math.min(3, oe2Var.e.size());
        int i7 = (min == 0 ? 10 : oq1.i(min, 1, 24, 52)) + 3;
        lu4 lu4Var = this.d;
        if (z) {
            int i8 = ((FrameLayout.LayoutParams) lu4Var.getLayoutParams()).leftMargin;
            if (nm.M(i7) != i8) {
                float translationX = (this.d.getTranslationX() + i8) - nm.M(r2);
                this.d.setTranslationX(translationX);
                this.e.setTranslationX(translationX);
                ViewPropertyAnimator duration = this.d.animate().translationX(0.0f).setDuration(220L);
                i63 i63Var = i63.f;
                duration.setInterpolator(i63Var);
                this.e.animate().translationX(0.0f).setDuration(220L).setInterpolator(i63Var);
            }
        } else {
            lu4Var.animate().cancel();
            this.e.animate().cancel();
            this.d.setTranslationX(0.0f);
            this.e.setTranslationX(0.0f);
        }
        float f = i7;
        this.d.setLayoutParams(euh.d(-1, 20.0f, 51, f, 5.0f, oe2Var.k() ? 90 : 36, 0.0f));
        this.e.setLayoutParams(euh.d(-1, 20.0f, 51, f, 25.0f, oe2Var.k() ? 90 : 36, 0.0f));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        m();
        if (this.r0) {
            zia ziaVar = new zia(ex7.e(), this);
            ziaVar.b(ex7.M4);
            ziaVar.b(ex7.O4);
            this.O0 = ziaVar;
            d(true);
        } else {
            for (int i = 0; i < 4; i++) {
                zia ziaVar2 = new zia(ex7.f(i), this);
                ziaVar2.b(ex7.h2);
                ziaVar2.b(ex7.i2);
                ziaVar2.b(ex7.j2);
                ziaVar2.b(ex7.x2);
                ziaVar2.b(ex7.D2);
                ziaVar2.b(ex7.x1);
                ziaVar2.b(ex7.H2);
                ziaVar2.b(ex7.g2);
                this.N0[i] = ziaVar2;
                GroupCallMessagesController.getInstance(i).subscribeToCallMessages(0L, this);
            }
            zia ziaVar3 = new zia(ex7.e(), this);
            ziaVar3.b(ex7.S4);
            ziaVar3.b(ex7.w2);
            ziaVar3.b(ex7.E2);
            ziaVar3.b(ex7.X4);
            ziaVar3.b(ex7.W4);
            ziaVar3.b(ex7.G2);
            this.O0 = ziaVar3;
            if (wg6.Q != null) {
                e(true);
            } else if (VoIPService.getSharedInstance() == null || VoIPService.getSharedInstance().isHangingUp() || VoIPService.getSharedInstance().getCallState() == 15 || th5.d()) {
                p02 p02Var = this.n;
                if (p02Var != null && this.h.getSendMessagesHelper().A(p02Var.a()) != null && !j()) {
                    c(true);
                } else if (p02Var == null || p02Var.getGroupCall() == null || !p02Var.getGroupCall().A() || th5.d() || j()) {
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
            ArrayList arrayList = yle.E0().l;
            if (!arrayList.contains(this)) {
                arrayList.add(this);
            }
            tc1 tc1Var = this.a;
            if (!tc1Var.u) {
                tc1Var.u = true;
                tc1Var.t = SystemClock.elapsedRealtime();
                ej2.e().a(60, tc1Var.F);
            }
            if (VoIPService.getSharedInstance() != null) {
                VoIPService.getSharedInstance().registerStateListener(this);
            }
            boolean z = VoIPService.getSharedInstance() != null && VoIPService.getSharedInstance().isMicMute();
            if (this.S != z && this.y != null) {
                this.S = z;
                this.H.L(z ? 15 : 29);
                ic9 ic9Var = this.H;
                ic9Var.J(ic9Var.f - 1, false, true);
                this.y.invalidate();
            }
        } else if (i2 == 4 && !this.o0) {
            this.o0 = true;
            this.p0.run();
        }
        if (this.W && this.V == 0.0f) {
            setTopPadding(nm.N(getStyleHeight()));
        }
        this.P0 = 0.0f;
        this.Q0 = 0.0f;
    }

    @Override // org.telegram.messenger.voip.VoIPService.StateListener
    public final void onAudioSettingsChanged() {
        boolean z = VoIPService.getSharedInstance() != null && VoIPService.getSharedInstance().isMicMute();
        boolean z2 = this.S;
        tc1 tc1Var = this.a;
        if (z2 != z) {
            this.S = z;
            this.H.L(z ? 15 : 29);
            ic9 ic9Var = this.H;
            ic9Var.J(ic9Var.f - 1, false, true);
            this.y.invalidate();
            yle.E0().c(this.W);
            tc1Var.h(this.W);
        }
        if (this.S) {
            this.Q0 = 0.0f;
            yle.E0().a(0.0f);
            tc1Var.f(0.0f);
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
            nm.r(this.p0);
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
            r E0 = yle.E0();
            ArrayList arrayList = E0.l;
            arrayList.remove(this);
            if (arrayList.isEmpty()) {
                E0.d = E0.b;
                E0.b = null;
                E0.c = null;
            }
            tc1 tc1Var = this.a;
            if (tc1Var.u) {
                tc1Var.u = false;
                ej2.e().h(tc1Var.F);
            }
        }
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().unregisterStateListener(this);
        }
        this.S0 = false;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, nm.N(getStyleHeight()));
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
                this.X0.c(new ou4(this.s, groupCallMessage), true);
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
        oe2 oe2Var;
        b();
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            int i = this.a0;
            if (i == 1 || i == 3) {
                int callState = sharedInstance.getCallState();
                if (!sharedInstance.isSwitchingStream() && (callState == 1 || callState == 2 || callState == 6 || callState == 5)) {
                    this.d.b(fj6.M0(2131742802, null), false);
                    return;
                }
                if (sharedInstance.isConference() && (oe2Var = sharedInstance.groupCall) != null) {
                    if (oe2Var.e.size() <= 1) {
                        this.d.b(fj6.M0(2131751746, null), false);
                        return;
                    }
                    StringBuilder sb = new StringBuilder();
                    for (int i2 = 0; i2 < Math.min(3, sharedInstance.groupCall.e.size()); i2++) {
                        if (i2 > 0) {
                            sb.append(", ");
                        }
                        sb.append(gj3.r(sharedInstance.getAccount(), gj3.n(((u3c) sharedInstance.groupCall.e.get(i2)).peer)));
                    }
                    if (sharedInstance.groupCall.e.size() > 3) {
                        sb.append(" ");
                        sb.append(fj6.G(sharedInstance.groupCall.e.size() - 3, "AndOther", new Object[0]));
                    }
                    this.d.b(sb.toString(), false);
                    return;
                }
                bxb chat = sharedInstance.getChat();
                p02 p02Var = this.n;
                if (chat == null) {
                    if (sharedInstance.getUser() != null) {
                        k2d user = sharedInstance.getUser();
                        if (p02Var == null || p02Var.i() == null || p02Var.i().id != user.id) {
                            this.d.setText(jx2.m(0, user.first_name, user.last_name));
                            return;
                        } else {
                            this.d.setText(fj6.M0(2131745574, null));
                            return;
                        }
                    }
                    return;
                }
                if (!TextUtils.isEmpty(sharedInstance.groupCall.b.title)) {
                    this.d.b(sharedInstance.groupCall.b.title, false);
                    return;
                }
                if (p02Var == null || p02Var.e() == null || p02Var.e().id != sharedInstance.getChat().id) {
                    this.d.b(sharedInstance.getChat().title, false);
                    return;
                }
                bxb e = p02Var.e();
                if (VoIPService.hasRtmpStream()) {
                    this.d.b(fj6.M0(2131742858, null), false);
                    return;
                }
                boolean W = qe2.W(e);
                lu4 lu4Var = this.d;
                if (W) {
                    lu4Var.b(fj6.M0(2131742858, null), false);
                } else {
                    lu4Var.b(fj6.M0(2131742717, null), false);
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
            p7[] p7VarArr = this.M;
            if (i >= p7VarArr.length) {
                this.L.e(z, y);
                return;
            }
            ule uleVar = this.t0;
            if (z2 || Math.abs(y - Z0[i]) >= 0.05f) {
                p7 p7Var = p7VarArr[i];
                int i2 = yle.y8;
                p7Var.a(yle.u0(i2, uleVar), yle.u0(i2, uleVar));
            } else {
                p7 p7Var2 = p7VarArr[i];
                int i3 = yle.zi;
                p7Var2.a(yle.u0(i3, uleVar), yle.u0(i3, uleVar));
            }
            i++;
        }
    }

    public final void r(int i) {
        lu4 lu4Var;
        lu4 lu4Var2;
        lu4 lu4Var3;
        lu4 lu4Var4;
        if (this.a0 == i) {
            return;
        }
        b();
        int i2 = this.a0;
        tc1 tc1Var = this.a;
        int i3 = 0;
        if (i2 == 3 || i2 == 1) {
            r E0 = yle.E0();
            ArrayList arrayList = E0.l;
            arrayList.remove(this);
            if (arrayList.isEmpty()) {
                E0.d = E0.b;
                E0.b = null;
                E0.c = null;
            }
            if (tc1Var.u) {
                tc1Var.u = false;
                ej2.e().h(tc1Var.F);
            }
            if (VoIPService.getSharedInstance() != null) {
                VoIPService.getSharedInstance().unregisterStateListener(this);
            }
            wk9 wk9Var = this.X0;
            if (wk9Var != null) {
                wk9Var.c(null, true);
            }
        }
        this.a0 = i;
        this.r.setWillNotDraw(i != 4);
        if (i != 4) {
            this.k0 = false;
        }
        ie0 ie0Var = this.e0;
        if (ie0Var != null) {
            ie0Var.setStyle(this.a0);
            this.e0.setLayoutParams(euh.e(ex7.s1, getStyleHeight(), 51));
        }
        this.r.setLayoutParams(euh.d(-1, getStyleHeight(), 51, 0.0f, 0.0f, 0.0f, 0.0f));
        float f = this.V;
        if (f > 0.0f && f != nm.N(getStyleHeight())) {
            setTopPadding(nm.N(getStyleHeight()));
        }
        ule uleVar = this.t0;
        if (i != 6) {
            if (i == 5) {
                this.w.setBackground(yle.L0(false));
                this.r.setBackgroundColor(0);
                this.r.setTag(Integer.valueOf(yle.p7));
                int i4 = 0;
                while (true) {
                    lu4Var4 = this.d;
                    if (i4 >= 2) {
                        break;
                    }
                    TextView textView = i4 == 0 ? lu4Var4.getTextView() : lu4Var4.getNextTextView();
                    if (textView != null) {
                        textView.setGravity(19);
                        ane.X(textView, yle.o7, uleVar);
                        textView.setTypeface(Typeface.DEFAULT);
                        textView.setTextSize(1, 15.0f);
                    }
                    i4++;
                }
                lu4Var4.setTag(Integer.valueOf(yle.o7));
                this.e.setVisibility(8);
                this.P.setVisibility(8);
                this.I.setVisibility(8);
                this.b.setVisibility(8);
                this.y.setVisibility(8);
                this.e0.setVisibility(8);
                this.x.setVisibility(0);
                this.x.d();
                this.I.setContentDescription(fj6.M0(2131754896, null));
                r7 r7Var = this.J;
                if (r7Var != null) {
                    r7Var.setVisibility(8);
                    this.J.setTag(null);
                }
                this.d.setLayoutParams(euh.d(-1, 36.0f, 51, 35.0f, 0.0f, 36.0f, 0.0f));
                return;
            }
            if (i == 0 || i == 2) {
                this.w.setBackground(yle.L0(false));
                this.r.setBackgroundColor(0);
                this.r.setTag(Integer.valueOf(yle.p7));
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
                    lu4Var = this.d;
                    if (i5 >= 2) {
                        break;
                    }
                    TextView textView2 = i5 == 0 ? lu4Var.getTextView() : lu4Var.getNextTextView();
                    if (textView2 != null) {
                        textView2.setGravity(19);
                        ane.X(textView2, yle.o7, uleVar);
                        textView2.setTypeface(Typeface.DEFAULT);
                        textView2.setTextSize(1, 15.0f);
                    }
                    i5++;
                }
                lu4Var.setTag(Integer.valueOf(yle.o7));
                ImageView imageView = this.b;
                if (i == 6) {
                    imageView.setLayoutParams(euh.d(36, 36.0f, 51, 8.0f, 0.0f, 0.0f, 0.0f));
                    this.d.setLayoutParams(euh.d(-1, 36.0f, 51, 51.0f, 0.0f, 36.0f, 0.0f));
                    this.I.setVisibility(8);
                    return;
                } else {
                    if (i != 0) {
                        imageView.setLayoutParams(euh.d(36, 36.0f, 51, 8.0f, 0.0f, 0.0f, 0.0f));
                        this.d.setLayoutParams(euh.d(-1, 36.0f, 51, 51.0f, 0.0f, 36.0f, 0.0f));
                        this.I.setContentDescription(fj6.M0(2131754750, null));
                        return;
                    }
                    imageView.setLayoutParams(euh.d(36, 36.0f, 51, 3.0f, 0.0f, 0.0f, 0.0f));
                    this.d.setLayoutParams(euh.d(-1, 36.0f, 51, 37.0f, 0.0f, 36.0f, 0.0f));
                    h();
                    r7 r7Var2 = this.J;
                    if (r7Var2 != null) {
                        r7Var2.setVisibility(0);
                        this.J.setTag(1);
                    }
                    this.I.setContentDescription(fj6.M0(2131754896, null));
                    return;
                }
            }
            if (i == 4) {
                this.w.setBackground(yle.L0(false));
                this.r.setBackgroundColor(0);
                this.r.setTag(Integer.valueOf(yle.p7));
                this.y.setVisibility(8);
                this.e.setVisibility(0);
                int i6 = 0;
                while (true) {
                    lu4Var3 = this.d;
                    if (i6 >= 2) {
                        break;
                    }
                    TextView textView3 = i6 == 0 ? lu4Var3.getTextView() : lu4Var3.getNextTextView();
                    if (textView3 != null) {
                        textView3.setGravity(51);
                        ane.X(textView3, yle.n7, uleVar);
                        textView3.setTypeface(nm.o());
                        textView3.setTextSize(1, 15.0f);
                    }
                    i6++;
                }
                lu4Var3.setTag(Integer.valueOf(yle.n7));
                this.d.setPadding(0, 0, this.Q, 0);
                this.x.setVisibility(8);
                this.x.i();
                p02 p02Var = this.n;
                this.e0.setVisibility(!((p02Var == null || p02Var.getGroupCall() == null || p02Var.getGroupCall().b == null || !p02Var.getGroupCall().b.rtmp_stream) ? false : true) ? 0 : 8);
                if (this.e0.getVisibility() != 8) {
                    o(false);
                } else {
                    this.d.setTranslationX(-nm.M(36.0f));
                    this.e.setTranslationX(-nm.M(36.0f));
                }
                this.I.setVisibility(8);
                this.b.setVisibility(8);
                r7 r7Var3 = this.J;
                if (r7Var3 != null) {
                    r7Var3.setVisibility(8);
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
                ic9 ic9Var = this.H;
                ic9Var.J(ic9Var.f - 1, false, true);
                this.y.invalidate();
                this.r.setBackground(null);
                this.r.setBackgroundColor(0);
                this.x.setVisibility(8);
                this.x.i();
                ArrayList arrayList2 = yle.E0().l;
                if (!arrayList2.contains(this)) {
                    arrayList2.add(this);
                }
                if (!tc1Var.u) {
                    tc1Var.u = true;
                    tc1Var.t = SystemClock.elapsedRealtime();
                    ej2.e().a(60, tc1Var.F);
                }
                invalidate();
                int i7 = 0;
                while (true) {
                    lu4Var2 = this.d;
                    if (i7 >= 2) {
                        break;
                    }
                    TextView textView4 = i7 == 0 ? lu4Var2.getTextView() : lu4Var2.getNextTextView();
                    if (textView4 != null) {
                        textView4.setGravity(19);
                        ane.X(textView4, yle.u7, uleVar);
                        textView4.setTypeface(nm.o());
                        textView4.setTextSize(1, 14.0f);
                    }
                    i7++;
                }
                lu4Var2.setTag(Integer.valueOf(yle.u7));
                this.I.setVisibility(8);
                this.b.setVisibility(8);
                this.e.setVisibility(8);
                this.P.setVisibility(8);
                this.d.setLayoutParams(euh.d(-2, -2.0f, 17, 0.0f, 0.0f, 0.0f, 0.0f));
                this.d.setPadding(nm.M(88.0f), 0, nm.M(88.0f) + this.Q, 0);
                r7 r7Var4 = this.J;
                if (r7Var4 != null) {
                    r7Var4.setVisibility(8);
                    this.J.setTag(null);
                    return;
                }
                return;
            }
            return;
        }
        this.w.setBackground(yle.L0(false));
        this.r.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{yle.u0(yle.Wk, uleVar), yle.u0(yle.Xk, uleVar)}));
        this.r.setTag(null);
        this.e.setVisibility(8);
        this.P.setVisibility(8);
        this.I.setVisibility(8);
        this.b.setVisibility(8);
        this.y.setVisibility(8);
        this.x.setVisibility(8);
        this.x.i();
        this.e0.setVisibility(8);
        this.d.setTag(Integer.valueOf(yle.u7));
        while (true) {
            lu4 lu4Var5 = this.d;
            if (i3 >= 2) {
                lu4Var5.setLayoutParams(euh.d(-2, -2.0f, 17, 0.0f, -1.0f, 0.0f, 0.0f));
                return;
            }
            TextView textView5 = i3 == 0 ? lu4Var5.getTextView() : lu4Var5.getNextTextView();
            if (textView5 != null) {
                textView5.setGravity(19);
                ane.X(textView5, yle.u7, uleVar);
                textView5.setTypeface(nm.o());
                textView5.setTextSize(1, 15.0f);
            }
            i3++;
        }
    }

    public void setDelegate(pu4 pu4Var) {
        this.s0 = pu4Var;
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
        lc9 lc9Var = this.x;
        if (lc9Var != null) {
            lc9Var.setTranslationX(f);
        }
        lu4 lu4Var = this.d;
        if (lu4Var != null) {
            lu4Var.setTranslationX(f);
        }
        lu4 lu4Var2 = this.e;
        if (lu4Var2 != null) {
            lu4Var2.setTranslationX(f);
        }
        ie0 ie0Var = this.e0;
        if (ie0Var != null) {
            ie0Var.setTranslationX(f);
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

    @Override // rle
    public final void updateColors() {
        s6f[] s6fVarArr;
        tc1 tc1Var = this.a;
        int i = tc1Var.A;
        if (i >= 0) {
            tc1Var.E = 1.0f;
            tc1Var.a(tc1.e(i));
        }
        int i2 = !i(MediaController.x().y(this.c0), 1.0f) ? yle.zi : yle.r7;
        ule uleVar = this.t0;
        int u0 = yle.u0(i2, uleVar);
        vya vyaVar = this.K;
        if (vyaVar != null) {
            vyaVar.a.u(u0);
            Paint paint = vyaVar.b;
            if (paint != null) {
                paint.setColor(u0);
            }
        }
        r7 r7Var = this.J;
        if (r7Var != null) {
            Drawable background = r7Var.getBackground();
            if (background == null || background != this.H0) {
                r7 r7Var2 = this.J;
                qw9 d0 = yle.d0(436207615 & u0, 1, nm.M(14.0f));
                this.H0 = d0;
                r7Var2.setBackground(d0);
                this.M0 = u0;
            } else if (u0 != this.M0) {
                this.M0 = u0;
                yle.G1(background, u0 & 436207615, true);
            }
        }
        if (this.b != null) {
            int u02 = yle.u0(yle.q7, uleVar);
            if (this.I0 == null || u02 != this.K0) {
                ImageView imageView = this.b;
                this.K0 = u02;
                PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(u02, PorterDuff.Mode.MULTIPLY);
                this.I0 = porterDuffColorFilter;
                imageView.setColorFilter(porterDuffColorFilter);
            }
        }
        if (this.I != null) {
            int u03 = yle.u0(yle.r7, uleVar);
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
                lu4 lu4Var = this.e;
                TextView textView = i3 == 0 ? lu4Var.getTextView() : lu4Var.getNextTextView();
                if (textView != null) {
                    textView.setTextColor(yle.u0(yle.r7, uleVar));
                }
                i3++;
            }
        }
        lu4 lu4Var2 = this.d;
        if (lu4Var2 != null) {
            Object tag = lu4Var2.getTag();
            if (tag instanceof Integer) {
                int intValue = ((Integer) tag).intValue();
                int i4 = 0;
                while (i4 < 2) {
                    lu4 lu4Var3 = this.d;
                    TextView textView2 = i4 == 0 ? lu4Var3.getTextView() : lu4Var3.getNextTextView();
                    if (textView2 != null) {
                        textView2.setTextColor(yle.u0(intValue, uleVar));
                        CharSequence text = textView2.getText();
                        if ((text instanceof Spanned) && (s6fVarArr = (s6f[]) ((Spanned) text).getSpans(0, text.length(), s6f.class)) != null) {
                            for (s6f s6fVar : s6fVarArr) {
                                s6fVar.b = yle.u0(yle.n7, uleVar);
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

    @Override // rle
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

    public FragmentContextView(Context context, an3 an3Var, boolean z) {
        this(context, an3Var, null, z, null);
    }
}

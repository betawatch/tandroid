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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public class FragmentContextView extends FrameLayout implements uv7, VoIPService.StateListener, GroupCallMessagesController.CallMessageListener, tie {
    public static final float[] Z0 = {0.5f, 1.0f, 1.2f, 1.5f, 1.7f, 2.0f};
    public boolean A0;
    public boolean B0;
    public boolean C0;
    public boolean D0;
    public ym5 E0;
    public ViewGroup F0;
    public long G0;
    public pa9 H;
    public wu9 H0;
    public ImageView I;
    public PorterDuffColorFilter I0;
    public r7 J;
    public PorterDuffColorFilter J0;
    public axa K;
    public int K0;
    public v7 L;
    public int L0;
    public final p7[] M;
    public int M0;
    public FrameLayout N;
    public final vv7[] N0;
    public ImageView O;
    public fha O0;
    public vy0 P;
    public float P0;
    public int Q;
    public float Q0;
    public uf1 R;
    public boolean R0;
    public boolean S;
    public boolean S0;
    public int T;
    public final Paint T0;
    public xa7 U;
    public boolean U0;
    public float V;
    public int V0;
    public boolean W;
    public float W0;
    public final ej9 X0;
    public int Y0;
    public final sc1 a;
    public int a0;
    public ImageView b;
    public String b0;
    public xn8 c;
    public boolean c0;
    public ku4 d;
    public boolean d0;
    public ku4 e;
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
    public final o02 n;
    public l61 n0;
    public boolean o0;
    public final ju4 p0;
    public final int q0;
    public u6a r;
    public final boolean r0;
    public a6 s;
    public ou4 s0;
    public final wie t0;
    public boolean u0;
    public int v0;
    public View w;
    public final ju4 w0;
    public sa9 x;
    public final cp x0;
    public mu4 y;
    public final cp y0;
    public boolean z0;

    /* JADX WARN: Multi-variable type inference failed */
    public FragmentContextView(Context context, org.telegram.ui.ActionBar.e eVar, FrameLayout frameLayout, boolean z, wie wieVar) {
        super(context);
        this.a = new sc1();
        this.M = new p7[6];
        this.T = -1;
        this.a0 = -1;
        this.d0 = true;
        this.m0 = new uo(false, true, true);
        this.p0 = new ju4(this, (byte) 0);
        this.q0 = b6f.w0;
        this.v0 = -1;
        this.w0 = new ju4(this, (byte) 1);
        this.x0 = new cp((int[]) null);
        this.y0 = new cp(new int[]{yv7.C});
        this.N0 = new vv7[4];
        this.T0 = new Paint(1);
        this.V0 = 0;
        this.X0 = new ej9(new eu4(this), h63.h, 450L);
        this.Y0 = 0;
        this.t0 = wieVar;
        this.h = eVar;
        if (eVar instanceof o02) {
            this.n = (o02) eVar;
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
        wie wieVar = this.t0;
        return i == 4 ? aje.u0(aje.n7, wieVar) : (i == 1 || i == 3) ? aje.u0(aje.u7, wieVar) : aje.u0(aje.o7, wieVar);
    }

    public static boolean i(float f, float f2) {
        return Math.abs(f - f2) < 0.05f;
    }

    public static boolean j() {
        xa7 xa7Var = MediaController.x().y0;
        return xa7Var != null && xa7.e5(xa7Var.k);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0127  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(boolean z) {
        boolean z2;
        boolean z3;
        ne2 groupCall;
        ne2 ne2Var;
        int i;
        int i2;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (this.W && this.a0 == 5 && (sharedInstance == null || sharedInstance.isHangingUp())) {
            return;
        }
        org.telegram.ui.ActionBar.e eVar = this.h;
        View fragmentView = eVar.getFragmentView();
        boolean z4 = (z || fragmentView == null || (fragmentView.getParent() != null && ((View) fragmentView.getParent()).getVisibility() == 0)) ? z : true;
        boolean d = rh5.d();
        o02 o02Var = this.n;
        if (d) {
            z2 = false;
        } else {
            z2 = (mg5.s5 || !this.d0 || sharedInstance == null || sharedInstance.isHangingUp()) ? false : true;
            if (sharedInstance != null && (ne2Var = sharedInstance.groupCall) != null && (ne2Var.b instanceof k1c)) {
                z2 = false;
            }
            if (j() || mg5.s5 || !this.d0 || z2 || o02Var == null || (groupCall = o02Var.getGroupCall()) == null || !groupCall.A()) {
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
                            this.f.setInterpolator(h63.f);
                            this.f.addListener(new iu4(this, b));
                            this.f.start();
                        }
                    } else if (z5 && ((i = this.a0) == -1 || i == 4 || i == 3 || i == 1)) {
                        this.W = false;
                        setVisibility(8);
                    }
                    if (!z4 || o02Var == null || !o02Var.Q() || rh5.d()) {
                        return;
                    }
                    du2.v(null, 2131748794, u41.b0(eVar), R.raw.linkbroken, 36);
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
                    this.f.setInterpolator(h63.f);
                    this.f.addListener(new iu4(this, (byte) 9));
                    this.f.start();
                    return;
                }
                if (z3) {
                    boolean z6 = i4 == 4 && this.W;
                    r(4);
                    ne2 groupCall2 = o02Var.getGroupCall();
                    tub e = o02Var.e();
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
                        ki6.M0(2131742885, null);
                        a1c a1cVar = groupCall2.b;
                        this.l0 = a1cVar != null && a1cVar.schedule_start_subscribed;
                        this.P.setVisibility(8);
                        if (TextUtils.isEmpty(groupCall2.b.title)) {
                            boolean W = pe2.W(e);
                            ku4 ku4Var = this.d;
                            if (W) {
                                ku4Var.b(ki6.M0(2131742906, null), false);
                            } else {
                                ku4Var.b(ki6.M0(2131742785, null), false);
                            }
                        } else {
                            this.d.b(groupCall2.b.title, false);
                        }
                        this.e.b(ki6.W(4, groupCall2.b.schedule_date, true), false);
                        if (!this.o0) {
                            this.o0 = true;
                            this.p0.run();
                        }
                    } else {
                        this.k0 = false;
                        this.P.setVisibility(0);
                        this.P.setText(ki6.M0(2131742887, null));
                        if (!TextUtils.isEmpty(groupCall2.b.title)) {
                            this.d.b(groupCall2.b.title, false);
                        } else if (groupCall2.b.rtmp_stream) {
                            this.d.b(ki6.M0(2131742892, null), false);
                        } else {
                            boolean W2 = pe2.W(e);
                            ku4 ku4Var2 = this.d;
                            if (W2) {
                                ku4Var2.b(ki6.M0(2131742892, null), false);
                            } else {
                                ku4Var2.b(ki6.M0(2131742751, null), false);
                            }
                        }
                        a1c a1cVar2 = groupCall2.b;
                        int i5 = a1cVar2.participants_count;
                        ku4 ku4Var3 = this.e;
                        boolean z7 = a1cVar2.rtmp_stream;
                        if (i5 == 0) {
                            ku4Var3.b(ki6.M0(z7 ? 2131742981 : 2131748253, null), false);
                        } else {
                            ku4Var3.b(ki6.G(i5, z7 ? "ViewersWatching" : "Participants", new Object[0]), false);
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
                    this.f.setInterpolator(h63.f);
                    this.f.addListener(new iu4(this, (byte) 10));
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
        u6a u6aVar = new u6a(this, context);
        this.r = u6aVar;
        this.n0 = new l61(u6aVar);
        int i = nm.q.x;
        uo uoVar = this.m0;
        uoVar.N = i;
        uoVar.B = 0.4f;
        uoVar.setCallback(u6aVar);
        uoVar.u(-1);
        uoVar.w(nm.M(14.0f));
        uoVar.x(nm.o());
        addView(this.r, nqh.d(-1, 36.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        View view = new View(context);
        this.w = view;
        this.r.addView(view, nqh.c(-1.0f, -1));
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        ImageView imageView2 = this.b;
        int i2 = aje.q7;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        wie wieVar = this.t0;
        cke.s(imageView2, i2, wieVar, mode);
        ImageView imageView3 = this.b;
        xn8 xn8Var = new xn8(16);
        this.c = xn8Var;
        imageView3.setImageDrawable(xn8Var);
        final byte b = 1;
        this.b.setBackground(aje.d0(aje.u0(i2, wieVar) & 436207615, 1, nm.M(14.0f)));
        addView(this.b, nqh.e(36, 36, 51));
        final byte b2 = 2;
        this.b.setOnClickListener(new View.OnClickListener(this) { // from class: fu4
            public final /* synthetic */ FragmentContextView b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ne2 groupCall;
                int i3;
                long j;
                TL_stories.StoryItem t;
                byte b3 = b2;
                boolean z = false;
                FragmentContextView fragmentContextView = this.b;
                switch (b3) {
                    case 0:
                        float[] fArr = FragmentContextView.Z0;
                        o02 o02Var = fragmentContextView.n;
                        wie wieVar2 = fragmentContextView.t0;
                        e eVar = fragmentContextView.h;
                        if (fragmentContextView.a0 == 2) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wieVar2, eVar.getParentActivity());
                            String M0 = ki6.M0(2131744288, null);
                            ze zeVar = alertDialog$Builder.a;
                            zeVar.V = M0;
                            if (eVar instanceof zm3) {
                                zeVar.X = ki6.M0(2131744290, null);
                            } else {
                                tub e = o02Var.e();
                                qzc i4 = o02Var.i();
                                if (e != null) {
                                    zeVar.X = nm.X2(ki6.a0("StopLiveLocationAlertToGroupText", null, 2131744289, e.title));
                                } else if (i4 != null) {
                                    zeVar.X = nm.X2(ki6.a0("StopLiveLocationAlertToUserText", null, 2131744287, n6f.k(i4, true)));
                                } else {
                                    zeVar.X = ki6.M0(2131754073, null);
                                }
                            }
                            alertDialog$Builder.j(ki6.M0(2131744294, null), new eu4(fragmentContextView));
                            alertDialog$Builder.g(ki6.M0(2131752532, null), null);
                            alertDialog$Builder.o();
                            TextView textView = (TextView) zeVar.d(-1);
                            if (textView != null) {
                                cke.X(textView, aje.k7, wieVar2);
                                break;
                            }
                        } else {
                            MediaController.x().l(true, true, false, false);
                            break;
                        }
                        break;
                    case 1:
                        float[] fArr2 = FragmentContextView.Z0;
                        o02 o02Var2 = fragmentContextView.n;
                        wie wieVar3 = fragmentContextView.t0;
                        e eVar2 = fragmentContextView.h;
                        int i5 = fragmentContextView.a0;
                        if (i5 == 6) {
                            sg6 sg6Var = sg6.Q;
                            if (sg6Var != null) {
                                long j2 = sg6Var.b;
                                int i6 = sg6Var.e;
                                if (i6 != b6f.w0) {
                                    LaunchActivity launchActivity = LaunchActivity.N1;
                                    if (launchActivity != null) {
                                        launchActivity.P0(i6);
                                    }
                                }
                                e T = LaunchActivity.T();
                                if (T != null && (t = gj7.w1(i6).S1().t(sg6Var.c, j2)) != null) {
                                    t.dialogId = j2;
                                    T.getOrCreateStoryViewer(i6).E(i6, fragmentContextView.getContext(), t, null);
                                    break;
                                }
                            }
                        } else if (i5 == 0) {
                            xa7 xa7Var = MediaController.x().y0;
                            if (eVar2 != null && xa7Var != null) {
                                if (xa7Var.V3()) {
                                    Activity X = nm.X(fragmentContextView.getContext());
                                    if (X instanceof LaunchActivity) {
                                        new j40(X, wieVar3).show();
                                        break;
                                    } else if (nm.G1(LaunchActivity.N1)) {
                                        new j40(LaunchActivity.N1, wieVar3).show();
                                        break;
                                    }
                                } else if (xa7.E0(xa7Var.k) == (o02Var2 != null ? o02Var2.a() : 0L)) {
                                    fragmentContextView.n.l(xa7Var.j1(), 0, false, 0, true, 0);
                                    break;
                                } else {
                                    long E0 = xa7.E0(xa7Var.k);
                                    Bundle bundle = new Bundle();
                                    if (fj3.B(E0)) {
                                        bundle.putInt("enc_id", (int) (E0 & 4294967295L));
                                    } else if (fj3.D(E0)) {
                                        bundle.putLong("user_id", E0);
                                    } else {
                                        bundle.putLong("chat_id", -E0);
                                    }
                                    bundle.putInt("message_id", xa7Var.j1());
                                    eVar2.presentFragment(new yv1(bundle), eVar2 instanceof yv1);
                                    break;
                                }
                            }
                        } else if (i5 == 1) {
                            fragmentContextView.getContext().startActivity(new Intent(fragmentContextView.getContext(), (Class<?>) LaunchActivity.class).setAction("voip"));
                            break;
                        } else if (i5 == 2) {
                            int i7 = b6f.w0;
                            if (o02Var2 != null) {
                                j = o02Var2.a();
                                i3 = eVar2.getCurrentAccount();
                            } else {
                                if (ek6.g() == 1) {
                                    for (int i8 = 0; i8 < 4; i8++) {
                                        if (!ek6.f(i8).M.isEmpty()) {
                                            dk6 dk6Var = (dk6) ek6.f(i8).M.get(0);
                                            j = dk6Var.a;
                                            i3 = dk6Var.h.K1;
                                        }
                                    }
                                }
                                i3 = i7;
                                j = 0;
                            }
                            if (j != 0) {
                                fragmentContextView.k(ek6.f(i3).h(j));
                                break;
                            } else {
                                eVar2.showDialog(new rra(fragmentContextView.getContext(), new eu4(fragmentContextView), wieVar3));
                                break;
                            }
                        } else if (i5 != 3) {
                            if (i5 != 4) {
                                if (i5 == 5) {
                                    yv1 yv1Var = (yv1) eVar2;
                                    if (eVar2.getSendMessagesHelper().A(yv1Var.a()) != null) {
                                        sv5 sv5Var = new sv5(fragmentContextView.getContext(), null, yv1Var, wieVar3);
                                        sv5Var.J0 = new n1(fragmentContextView, (byte) 22);
                                        eVar2.showDialog(sv5Var);
                                        fragmentContextView.c(false);
                                        break;
                                    }
                                }
                            } else if (eVar2.getParentActivity() != null && (groupCall = o02Var2.getGroupCall()) != null) {
                                tub O0 = eVar2.getMessagesController().O0(Long.valueOf(groupCall.c));
                                a1c a1cVar = groupCall.b;
                                if (a1cVar != null && !a1cVar.rtmp_stream) {
                                    z = true;
                                }
                                yhf.l(O0, null, false, Boolean.valueOf(z), eVar2.getParentActivity(), eVar2, eVar2.getAccountInstance());
                                break;
                            }
                        } else if (VoIPService.getSharedInstance() != null && (fragmentContextView.getContext() instanceof LaunchActivity)) {
                            mg5.O0((LaunchActivity) fragmentContextView.getContext(), j5.a(VoIPService.getSharedInstance().getAccount()), null, null, false, null);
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
                                ne2 ne2Var = sharedInstance.groupCall;
                                tub chat = sharedInstance.getChat();
                                d1c d1cVar = (d1c) ne2Var.d.f(sharedInstance.getSelfId());
                                if (d1cVar != null && !d1cVar.can_self_unmute && d1cVar.muted && !pe2.w(14, chat)) {
                                }
                            }
                            boolean z2 = !sharedInstance.isMicMute();
                            fragmentContextView.S = z2;
                            sharedInstance.setMicMute(z2, false, true);
                            if (fragmentContextView.H.L(fragmentContextView.S ? 15 : 29)) {
                                boolean z3 = fragmentContextView.S;
                                pa9 pa9Var = fragmentContextView.H;
                                if (z3) {
                                    pa9Var.I(0);
                                } else {
                                    pa9Var.I(14);
                                }
                            }
                            fragmentContextView.y.d();
                            aje.E0().c(true);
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
        sa9 sa9Var = new sa9(context);
        this.x = sa9Var;
        sa9Var.setScaleType(scaleType);
        this.x.setAutoRepeat(true);
        this.x.f(R.raw.import_progress, 30, 30, null);
        cke.B(this.x, aje.I(nm.M(22.0f), aje.u0(i2, wieVar)), cke.M(i2), wieVar);
        addView(this.x, nqh.d(22, 22.0f, 51, 7.0f, 7.0f, 0.0f, 0.0f));
        final byte b3 = 0;
        ku4 ku4Var = new ku4(this, context, context, b3);
        this.d = ku4Var;
        addView(ku4Var, nqh.d(-1, 36.0f, 51, 35.0f, 0.0f, 36.0f, 0.0f));
        ku4 ku4Var2 = new ku4(this, context, context, b);
        this.e = ku4Var2;
        addView(ku4Var2, nqh.d(-1, 36.0f, 51, 35.0f, 10.0f, 36.0f, 0.0f));
        uf1 uf1Var = new uf1();
        this.R = uf1Var;
        uf1Var.g = 1.0f;
        uf1Var.j = false;
        final byte b4 = 3;
        vy0 vy0Var = new vy0((byte) 3, context, this);
        this.P = vy0Var;
        vy0Var.setText(ki6.M0(2131742887, null));
        cke.X(this.P, aje.Bi, wieVar);
        vy0 vy0Var2 = this.P;
        int M = nm.M(16.0f);
        int i3 = aje.xi;
        int u0 = aje.u0(i3, wieVar);
        int i4 = aje.zi;
        int u02 = aje.u0(i4, wieVar);
        cke.R(vy0Var2, aje.h0(M, M, M, M, u0, u02, u02), cke.M(i3), cke.M(i4), wieVar);
        this.P.setTextSize(1, 14.0f);
        this.P.setTypeface(nm.o());
        this.P.setGravity(17);
        this.P.setPadding(nm.M(14.0f), 0, nm.M(14.0f), 0);
        addView(this.P, nqh.d(-2, 28.0f, 53, 0.0f, 10.0f, 14.0f, 0.0f));
        this.P.setOnClickListener(new View.OnClickListener(this) { // from class: fu4
            public final /* synthetic */ FragmentContextView b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ne2 groupCall;
                int i32;
                long j;
                TL_stories.StoryItem t;
                byte b32 = b4;
                boolean z = false;
                FragmentContextView fragmentContextView = this.b;
                switch (b32) {
                    case 0:
                        float[] fArr = FragmentContextView.Z0;
                        o02 o02Var = fragmentContextView.n;
                        wie wieVar2 = fragmentContextView.t0;
                        e eVar = fragmentContextView.h;
                        if (fragmentContextView.a0 == 2) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wieVar2, eVar.getParentActivity());
                            String M0 = ki6.M0(2131744288, null);
                            ze zeVar = alertDialog$Builder.a;
                            zeVar.V = M0;
                            if (eVar instanceof zm3) {
                                zeVar.X = ki6.M0(2131744290, null);
                            } else {
                                tub e = o02Var.e();
                                qzc i42 = o02Var.i();
                                if (e != null) {
                                    zeVar.X = nm.X2(ki6.a0("StopLiveLocationAlertToGroupText", null, 2131744289, e.title));
                                } else if (i42 != null) {
                                    zeVar.X = nm.X2(ki6.a0("StopLiveLocationAlertToUserText", null, 2131744287, n6f.k(i42, true)));
                                } else {
                                    zeVar.X = ki6.M0(2131754073, null);
                                }
                            }
                            alertDialog$Builder.j(ki6.M0(2131744294, null), new eu4(fragmentContextView));
                            alertDialog$Builder.g(ki6.M0(2131752532, null), null);
                            alertDialog$Builder.o();
                            TextView textView = (TextView) zeVar.d(-1);
                            if (textView != null) {
                                cke.X(textView, aje.k7, wieVar2);
                                break;
                            }
                        } else {
                            MediaController.x().l(true, true, false, false);
                            break;
                        }
                        break;
                    case 1:
                        float[] fArr2 = FragmentContextView.Z0;
                        o02 o02Var2 = fragmentContextView.n;
                        wie wieVar3 = fragmentContextView.t0;
                        e eVar2 = fragmentContextView.h;
                        int i5 = fragmentContextView.a0;
                        if (i5 == 6) {
                            sg6 sg6Var = sg6.Q;
                            if (sg6Var != null) {
                                long j2 = sg6Var.b;
                                int i6 = sg6Var.e;
                                if (i6 != b6f.w0) {
                                    LaunchActivity launchActivity = LaunchActivity.N1;
                                    if (launchActivity != null) {
                                        launchActivity.P0(i6);
                                    }
                                }
                                e T = LaunchActivity.T();
                                if (T != null && (t = gj7.w1(i6).S1().t(sg6Var.c, j2)) != null) {
                                    t.dialogId = j2;
                                    T.getOrCreateStoryViewer(i6).E(i6, fragmentContextView.getContext(), t, null);
                                    break;
                                }
                            }
                        } else if (i5 == 0) {
                            xa7 xa7Var = MediaController.x().y0;
                            if (eVar2 != null && xa7Var != null) {
                                if (xa7Var.V3()) {
                                    Activity X = nm.X(fragmentContextView.getContext());
                                    if (X instanceof LaunchActivity) {
                                        new j40(X, wieVar3).show();
                                        break;
                                    } else if (nm.G1(LaunchActivity.N1)) {
                                        new j40(LaunchActivity.N1, wieVar3).show();
                                        break;
                                    }
                                } else if (xa7.E0(xa7Var.k) == (o02Var2 != null ? o02Var2.a() : 0L)) {
                                    fragmentContextView.n.l(xa7Var.j1(), 0, false, 0, true, 0);
                                    break;
                                } else {
                                    long E0 = xa7.E0(xa7Var.k);
                                    Bundle bundle = new Bundle();
                                    if (fj3.B(E0)) {
                                        bundle.putInt("enc_id", (int) (E0 & 4294967295L));
                                    } else if (fj3.D(E0)) {
                                        bundle.putLong("user_id", E0);
                                    } else {
                                        bundle.putLong("chat_id", -E0);
                                    }
                                    bundle.putInt("message_id", xa7Var.j1());
                                    eVar2.presentFragment(new yv1(bundle), eVar2 instanceof yv1);
                                    break;
                                }
                            }
                        } else if (i5 == 1) {
                            fragmentContextView.getContext().startActivity(new Intent(fragmentContextView.getContext(), (Class<?>) LaunchActivity.class).setAction("voip"));
                            break;
                        } else if (i5 == 2) {
                            int i7 = b6f.w0;
                            if (o02Var2 != null) {
                                j = o02Var2.a();
                                i32 = eVar2.getCurrentAccount();
                            } else {
                                if (ek6.g() == 1) {
                                    for (int i8 = 0; i8 < 4; i8++) {
                                        if (!ek6.f(i8).M.isEmpty()) {
                                            dk6 dk6Var = (dk6) ek6.f(i8).M.get(0);
                                            j = dk6Var.a;
                                            i32 = dk6Var.h.K1;
                                        }
                                    }
                                }
                                i32 = i7;
                                j = 0;
                            }
                            if (j != 0) {
                                fragmentContextView.k(ek6.f(i32).h(j));
                                break;
                            } else {
                                eVar2.showDialog(new rra(fragmentContextView.getContext(), new eu4(fragmentContextView), wieVar3));
                                break;
                            }
                        } else if (i5 != 3) {
                            if (i5 != 4) {
                                if (i5 == 5) {
                                    yv1 yv1Var = (yv1) eVar2;
                                    if (eVar2.getSendMessagesHelper().A(yv1Var.a()) != null) {
                                        sv5 sv5Var = new sv5(fragmentContextView.getContext(), null, yv1Var, wieVar3);
                                        sv5Var.J0 = new n1(fragmentContextView, (byte) 22);
                                        eVar2.showDialog(sv5Var);
                                        fragmentContextView.c(false);
                                        break;
                                    }
                                }
                            } else if (eVar2.getParentActivity() != null && (groupCall = o02Var2.getGroupCall()) != null) {
                                tub O0 = eVar2.getMessagesController().O0(Long.valueOf(groupCall.c));
                                a1c a1cVar = groupCall.b;
                                if (a1cVar != null && !a1cVar.rtmp_stream) {
                                    z = true;
                                }
                                yhf.l(O0, null, false, Boolean.valueOf(z), eVar2.getParentActivity(), eVar2, eVar2.getAccountInstance());
                                break;
                            }
                        } else if (VoIPService.getSharedInstance() != null && (fragmentContextView.getContext() instanceof LaunchActivity)) {
                            mg5.O0((LaunchActivity) fragmentContextView.getContext(), j5.a(VoIPService.getSharedInstance().getAccount()), null, null, false, null);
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
                                ne2 ne2Var = sharedInstance.groupCall;
                                tub chat = sharedInstance.getChat();
                                d1c d1cVar = (d1c) ne2Var.d.f(sharedInstance.getSelfId());
                                if (d1cVar != null && !d1cVar.can_self_unmute && d1cVar.muted && !pe2.w(14, chat)) {
                                }
                            }
                            boolean z2 = !sharedInstance.isMicMute();
                            fragmentContextView.S = z2;
                            sharedInstance.setMicMute(z2, false, true);
                            if (fragmentContextView.H.L(fragmentContextView.S ? 15 : 29)) {
                                boolean z3 = fragmentContextView.S;
                                pa9 pa9Var = fragmentContextView.H;
                                if (z3) {
                                    pa9Var.I(0);
                                } else {
                                    pa9Var.I(14);
                                }
                            }
                            fragmentContextView.y.d();
                            aje.E0().c(true);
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
        int i5 = aje.r7;
        cke.s(imageView5, i5, wieVar, mode);
        this.N.addView(this.O, nqh.e(20, 20, 17));
        this.N.setBackground(aje.d0(aje.u0(i5, wieVar) & 436207615, 1, nm.M(14.0f)));
        this.N.setContentDescription(ki6.M0(2131743298, null));
        this.N.setOnClickListener(new z20((byte) 7));
        this.N.setVisibility(8);
        addView(this.N, nqh.d(36, 36.0f, 53, 0.0f, 0.0f, 36.0f, 0.0f));
        if (!this.r0) {
            h();
        }
        ie0 ie0Var = new ie0(context, false);
        this.e0 = ie0Var;
        ie0Var.setAvatarsTextSize(nm.M(21.0f));
        this.e0.setDelegate(new hu4(this, (byte) 1));
        this.e0.setVisibility(8);
        addView(this.e0, nqh.e(yv7.s1, 36, 51));
        this.H = new pa9(R.raw.voice_muted, nm.M(16.0f), nm.M(20.0f), true, null);
        mu4 mu4Var = new mu4(this, context);
        this.y = mu4Var;
        cke.s(mu4Var, aje.u7, wieVar, PorterDuff.Mode.SRC_IN);
        this.y.setBackground(aje.d0(aje.u0(i5, wieVar) & 436207615, 1, nm.M(14.0f)));
        this.y.setAnimation(this.H);
        this.y.setScaleType(scaleType);
        this.y.setVisibility(8);
        addView(this.y, nqh.d(36, 36.0f, 53, 0.0f, 0.0f, 2.0f, 0.0f));
        final byte b5 = 4;
        this.y.setOnClickListener(new View.OnClickListener(this) { // from class: fu4
            public final /* synthetic */ FragmentContextView b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ne2 groupCall;
                int i32;
                long j;
                TL_stories.StoryItem t;
                byte b32 = b5;
                boolean z = false;
                FragmentContextView fragmentContextView = this.b;
                switch (b32) {
                    case 0:
                        float[] fArr = FragmentContextView.Z0;
                        o02 o02Var = fragmentContextView.n;
                        wie wieVar2 = fragmentContextView.t0;
                        e eVar = fragmentContextView.h;
                        if (fragmentContextView.a0 == 2) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wieVar2, eVar.getParentActivity());
                            String M0 = ki6.M0(2131744288, null);
                            ze zeVar = alertDialog$Builder.a;
                            zeVar.V = M0;
                            if (eVar instanceof zm3) {
                                zeVar.X = ki6.M0(2131744290, null);
                            } else {
                                tub e = o02Var.e();
                                qzc i42 = o02Var.i();
                                if (e != null) {
                                    zeVar.X = nm.X2(ki6.a0("StopLiveLocationAlertToGroupText", null, 2131744289, e.title));
                                } else if (i42 != null) {
                                    zeVar.X = nm.X2(ki6.a0("StopLiveLocationAlertToUserText", null, 2131744287, n6f.k(i42, true)));
                                } else {
                                    zeVar.X = ki6.M0(2131754073, null);
                                }
                            }
                            alertDialog$Builder.j(ki6.M0(2131744294, null), new eu4(fragmentContextView));
                            alertDialog$Builder.g(ki6.M0(2131752532, null), null);
                            alertDialog$Builder.o();
                            TextView textView = (TextView) zeVar.d(-1);
                            if (textView != null) {
                                cke.X(textView, aje.k7, wieVar2);
                                break;
                            }
                        } else {
                            MediaController.x().l(true, true, false, false);
                            break;
                        }
                        break;
                    case 1:
                        float[] fArr2 = FragmentContextView.Z0;
                        o02 o02Var2 = fragmentContextView.n;
                        wie wieVar3 = fragmentContextView.t0;
                        e eVar2 = fragmentContextView.h;
                        int i52 = fragmentContextView.a0;
                        if (i52 == 6) {
                            sg6 sg6Var = sg6.Q;
                            if (sg6Var != null) {
                                long j2 = sg6Var.b;
                                int i6 = sg6Var.e;
                                if (i6 != b6f.w0) {
                                    LaunchActivity launchActivity = LaunchActivity.N1;
                                    if (launchActivity != null) {
                                        launchActivity.P0(i6);
                                    }
                                }
                                e T = LaunchActivity.T();
                                if (T != null && (t = gj7.w1(i6).S1().t(sg6Var.c, j2)) != null) {
                                    t.dialogId = j2;
                                    T.getOrCreateStoryViewer(i6).E(i6, fragmentContextView.getContext(), t, null);
                                    break;
                                }
                            }
                        } else if (i52 == 0) {
                            xa7 xa7Var = MediaController.x().y0;
                            if (eVar2 != null && xa7Var != null) {
                                if (xa7Var.V3()) {
                                    Activity X = nm.X(fragmentContextView.getContext());
                                    if (X instanceof LaunchActivity) {
                                        new j40(X, wieVar3).show();
                                        break;
                                    } else if (nm.G1(LaunchActivity.N1)) {
                                        new j40(LaunchActivity.N1, wieVar3).show();
                                        break;
                                    }
                                } else if (xa7.E0(xa7Var.k) == (o02Var2 != null ? o02Var2.a() : 0L)) {
                                    fragmentContextView.n.l(xa7Var.j1(), 0, false, 0, true, 0);
                                    break;
                                } else {
                                    long E0 = xa7.E0(xa7Var.k);
                                    Bundle bundle = new Bundle();
                                    if (fj3.B(E0)) {
                                        bundle.putInt("enc_id", (int) (E0 & 4294967295L));
                                    } else if (fj3.D(E0)) {
                                        bundle.putLong("user_id", E0);
                                    } else {
                                        bundle.putLong("chat_id", -E0);
                                    }
                                    bundle.putInt("message_id", xa7Var.j1());
                                    eVar2.presentFragment(new yv1(bundle), eVar2 instanceof yv1);
                                    break;
                                }
                            }
                        } else if (i52 == 1) {
                            fragmentContextView.getContext().startActivity(new Intent(fragmentContextView.getContext(), (Class<?>) LaunchActivity.class).setAction("voip"));
                            break;
                        } else if (i52 == 2) {
                            int i7 = b6f.w0;
                            if (o02Var2 != null) {
                                j = o02Var2.a();
                                i32 = eVar2.getCurrentAccount();
                            } else {
                                if (ek6.g() == 1) {
                                    for (int i8 = 0; i8 < 4; i8++) {
                                        if (!ek6.f(i8).M.isEmpty()) {
                                            dk6 dk6Var = (dk6) ek6.f(i8).M.get(0);
                                            j = dk6Var.a;
                                            i32 = dk6Var.h.K1;
                                        }
                                    }
                                }
                                i32 = i7;
                                j = 0;
                            }
                            if (j != 0) {
                                fragmentContextView.k(ek6.f(i32).h(j));
                                break;
                            } else {
                                eVar2.showDialog(new rra(fragmentContextView.getContext(), new eu4(fragmentContextView), wieVar3));
                                break;
                            }
                        } else if (i52 != 3) {
                            if (i52 != 4) {
                                if (i52 == 5) {
                                    yv1 yv1Var = (yv1) eVar2;
                                    if (eVar2.getSendMessagesHelper().A(yv1Var.a()) != null) {
                                        sv5 sv5Var = new sv5(fragmentContextView.getContext(), null, yv1Var, wieVar3);
                                        sv5Var.J0 = new n1(fragmentContextView, (byte) 22);
                                        eVar2.showDialog(sv5Var);
                                        fragmentContextView.c(false);
                                        break;
                                    }
                                }
                            } else if (eVar2.getParentActivity() != null && (groupCall = o02Var2.getGroupCall()) != null) {
                                tub O0 = eVar2.getMessagesController().O0(Long.valueOf(groupCall.c));
                                a1c a1cVar = groupCall.b;
                                if (a1cVar != null && !a1cVar.rtmp_stream) {
                                    z = true;
                                }
                                yhf.l(O0, null, false, Boolean.valueOf(z), eVar2.getParentActivity(), eVar2, eVar2.getAccountInstance());
                                break;
                            }
                        } else if (VoIPService.getSharedInstance() != null && (fragmentContextView.getContext() instanceof LaunchActivity)) {
                            mg5.O0((LaunchActivity) fragmentContextView.getContext(), j5.a(VoIPService.getSharedInstance().getAccount()), null, null, false, null);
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
                                ne2 ne2Var = sharedInstance.groupCall;
                                tub chat = sharedInstance.getChat();
                                d1c d1cVar = (d1c) ne2Var.d.f(sharedInstance.getSelfId());
                                if (d1cVar != null && !d1cVar.can_self_unmute && d1cVar.muted && !pe2.w(14, chat)) {
                                }
                            }
                            boolean z2 = !sharedInstance.isMicMute();
                            fragmentContextView.S = z2;
                            sharedInstance.setMicMute(z2, false, true);
                            if (fragmentContextView.H.L(fragmentContextView.S ? 15 : 29)) {
                                boolean z3 = fragmentContextView.S;
                                pa9 pa9Var = fragmentContextView.H;
                                if (z3) {
                                    pa9Var.I(0);
                                } else {
                                    pa9Var.I(14);
                                }
                            }
                            fragmentContextView.y.d();
                            aje.E0().c(true);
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
        cke.s(this.I, i5, wieVar, mode);
        this.I.setBackground(aje.d0(aje.u0(i5, wieVar) & 436207615, 1, nm.M(14.0f)));
        this.I.setScaleType(scaleType);
        addView(this.I, nqh.d(36, 36.0f, 53, 0.0f, 0.0f, 4.0f, 0.0f));
        this.I.setOnClickListener(new View.OnClickListener(this) { // from class: fu4
            public final /* synthetic */ FragmentContextView b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ne2 groupCall;
                int i32;
                long j;
                TL_stories.StoryItem t;
                byte b32 = b3;
                boolean z = false;
                FragmentContextView fragmentContextView = this.b;
                switch (b32) {
                    case 0:
                        float[] fArr = FragmentContextView.Z0;
                        o02 o02Var = fragmentContextView.n;
                        wie wieVar2 = fragmentContextView.t0;
                        e eVar = fragmentContextView.h;
                        if (fragmentContextView.a0 == 2) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wieVar2, eVar.getParentActivity());
                            String M0 = ki6.M0(2131744288, null);
                            ze zeVar = alertDialog$Builder.a;
                            zeVar.V = M0;
                            if (eVar instanceof zm3) {
                                zeVar.X = ki6.M0(2131744290, null);
                            } else {
                                tub e = o02Var.e();
                                qzc i42 = o02Var.i();
                                if (e != null) {
                                    zeVar.X = nm.X2(ki6.a0("StopLiveLocationAlertToGroupText", null, 2131744289, e.title));
                                } else if (i42 != null) {
                                    zeVar.X = nm.X2(ki6.a0("StopLiveLocationAlertToUserText", null, 2131744287, n6f.k(i42, true)));
                                } else {
                                    zeVar.X = ki6.M0(2131754073, null);
                                }
                            }
                            alertDialog$Builder.j(ki6.M0(2131744294, null), new eu4(fragmentContextView));
                            alertDialog$Builder.g(ki6.M0(2131752532, null), null);
                            alertDialog$Builder.o();
                            TextView textView = (TextView) zeVar.d(-1);
                            if (textView != null) {
                                cke.X(textView, aje.k7, wieVar2);
                                break;
                            }
                        } else {
                            MediaController.x().l(true, true, false, false);
                            break;
                        }
                        break;
                    case 1:
                        float[] fArr2 = FragmentContextView.Z0;
                        o02 o02Var2 = fragmentContextView.n;
                        wie wieVar3 = fragmentContextView.t0;
                        e eVar2 = fragmentContextView.h;
                        int i52 = fragmentContextView.a0;
                        if (i52 == 6) {
                            sg6 sg6Var = sg6.Q;
                            if (sg6Var != null) {
                                long j2 = sg6Var.b;
                                int i6 = sg6Var.e;
                                if (i6 != b6f.w0) {
                                    LaunchActivity launchActivity = LaunchActivity.N1;
                                    if (launchActivity != null) {
                                        launchActivity.P0(i6);
                                    }
                                }
                                e T = LaunchActivity.T();
                                if (T != null && (t = gj7.w1(i6).S1().t(sg6Var.c, j2)) != null) {
                                    t.dialogId = j2;
                                    T.getOrCreateStoryViewer(i6).E(i6, fragmentContextView.getContext(), t, null);
                                    break;
                                }
                            }
                        } else if (i52 == 0) {
                            xa7 xa7Var = MediaController.x().y0;
                            if (eVar2 != null && xa7Var != null) {
                                if (xa7Var.V3()) {
                                    Activity X = nm.X(fragmentContextView.getContext());
                                    if (X instanceof LaunchActivity) {
                                        new j40(X, wieVar3).show();
                                        break;
                                    } else if (nm.G1(LaunchActivity.N1)) {
                                        new j40(LaunchActivity.N1, wieVar3).show();
                                        break;
                                    }
                                } else if (xa7.E0(xa7Var.k) == (o02Var2 != null ? o02Var2.a() : 0L)) {
                                    fragmentContextView.n.l(xa7Var.j1(), 0, false, 0, true, 0);
                                    break;
                                } else {
                                    long E0 = xa7.E0(xa7Var.k);
                                    Bundle bundle = new Bundle();
                                    if (fj3.B(E0)) {
                                        bundle.putInt("enc_id", (int) (E0 & 4294967295L));
                                    } else if (fj3.D(E0)) {
                                        bundle.putLong("user_id", E0);
                                    } else {
                                        bundle.putLong("chat_id", -E0);
                                    }
                                    bundle.putInt("message_id", xa7Var.j1());
                                    eVar2.presentFragment(new yv1(bundle), eVar2 instanceof yv1);
                                    break;
                                }
                            }
                        } else if (i52 == 1) {
                            fragmentContextView.getContext().startActivity(new Intent(fragmentContextView.getContext(), (Class<?>) LaunchActivity.class).setAction("voip"));
                            break;
                        } else if (i52 == 2) {
                            int i7 = b6f.w0;
                            if (o02Var2 != null) {
                                j = o02Var2.a();
                                i32 = eVar2.getCurrentAccount();
                            } else {
                                if (ek6.g() == 1) {
                                    for (int i8 = 0; i8 < 4; i8++) {
                                        if (!ek6.f(i8).M.isEmpty()) {
                                            dk6 dk6Var = (dk6) ek6.f(i8).M.get(0);
                                            j = dk6Var.a;
                                            i32 = dk6Var.h.K1;
                                        }
                                    }
                                }
                                i32 = i7;
                                j = 0;
                            }
                            if (j != 0) {
                                fragmentContextView.k(ek6.f(i32).h(j));
                                break;
                            } else {
                                eVar2.showDialog(new rra(fragmentContextView.getContext(), new eu4(fragmentContextView), wieVar3));
                                break;
                            }
                        } else if (i52 != 3) {
                            if (i52 != 4) {
                                if (i52 == 5) {
                                    yv1 yv1Var = (yv1) eVar2;
                                    if (eVar2.getSendMessagesHelper().A(yv1Var.a()) != null) {
                                        sv5 sv5Var = new sv5(fragmentContextView.getContext(), null, yv1Var, wieVar3);
                                        sv5Var.J0 = new n1(fragmentContextView, (byte) 22);
                                        eVar2.showDialog(sv5Var);
                                        fragmentContextView.c(false);
                                        break;
                                    }
                                }
                            } else if (eVar2.getParentActivity() != null && (groupCall = o02Var2.getGroupCall()) != null) {
                                tub O0 = eVar2.getMessagesController().O0(Long.valueOf(groupCall.c));
                                a1c a1cVar = groupCall.b;
                                if (a1cVar != null && !a1cVar.rtmp_stream) {
                                    z = true;
                                }
                                yhf.l(O0, null, false, Boolean.valueOf(z), eVar2.getParentActivity(), eVar2, eVar2.getAccountInstance());
                                break;
                            }
                        } else if (VoIPService.getSharedInstance() != null && (fragmentContextView.getContext() instanceof LaunchActivity)) {
                            mg5.O0((LaunchActivity) fragmentContextView.getContext(), j5.a(VoIPService.getSharedInstance().getAccount()), null, null, false, null);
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
                                ne2 ne2Var = sharedInstance.groupCall;
                                tub chat = sharedInstance.getChat();
                                d1c d1cVar = (d1c) ne2Var.d.f(sharedInstance.getSelfId());
                                if (d1cVar != null && !d1cVar.can_self_unmute && d1cVar.muted && !pe2.w(14, chat)) {
                                }
                            }
                            boolean z2 = !sharedInstance.isMicMute();
                            fragmentContextView.S = z2;
                            sharedInstance.setMicMute(z2, false, true);
                            if (fragmentContextView.H.L(fragmentContextView.S ? 15 : 29)) {
                                boolean z3 = fragmentContextView.S;
                                pa9 pa9Var = fragmentContextView.H;
                                if (z3) {
                                    pa9Var.I(0);
                                } else {
                                    pa9Var.I(14);
                                }
                            }
                            fragmentContextView.y.d();
                            aje.E0().c(true);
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
        addView(a6Var, nqh.d(-1, -2.0f, 48, 96.0f, 3.0f, 96.0f, 0.0f));
        setOnClickListener(new View.OnClickListener(this) { // from class: fu4
            public final /* synthetic */ FragmentContextView b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ne2 groupCall;
                int i32;
                long j;
                TL_stories.StoryItem t;
                byte b32 = b;
                boolean z = false;
                FragmentContextView fragmentContextView = this.b;
                switch (b32) {
                    case 0:
                        float[] fArr = FragmentContextView.Z0;
                        o02 o02Var = fragmentContextView.n;
                        wie wieVar2 = fragmentContextView.t0;
                        e eVar = fragmentContextView.h;
                        if (fragmentContextView.a0 == 2) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wieVar2, eVar.getParentActivity());
                            String M0 = ki6.M0(2131744288, null);
                            ze zeVar = alertDialog$Builder.a;
                            zeVar.V = M0;
                            if (eVar instanceof zm3) {
                                zeVar.X = ki6.M0(2131744290, null);
                            } else {
                                tub e = o02Var.e();
                                qzc i42 = o02Var.i();
                                if (e != null) {
                                    zeVar.X = nm.X2(ki6.a0("StopLiveLocationAlertToGroupText", null, 2131744289, e.title));
                                } else if (i42 != null) {
                                    zeVar.X = nm.X2(ki6.a0("StopLiveLocationAlertToUserText", null, 2131744287, n6f.k(i42, true)));
                                } else {
                                    zeVar.X = ki6.M0(2131754073, null);
                                }
                            }
                            alertDialog$Builder.j(ki6.M0(2131744294, null), new eu4(fragmentContextView));
                            alertDialog$Builder.g(ki6.M0(2131752532, null), null);
                            alertDialog$Builder.o();
                            TextView textView = (TextView) zeVar.d(-1);
                            if (textView != null) {
                                cke.X(textView, aje.k7, wieVar2);
                                break;
                            }
                        } else {
                            MediaController.x().l(true, true, false, false);
                            break;
                        }
                        break;
                    case 1:
                        float[] fArr2 = FragmentContextView.Z0;
                        o02 o02Var2 = fragmentContextView.n;
                        wie wieVar3 = fragmentContextView.t0;
                        e eVar2 = fragmentContextView.h;
                        int i52 = fragmentContextView.a0;
                        if (i52 == 6) {
                            sg6 sg6Var = sg6.Q;
                            if (sg6Var != null) {
                                long j2 = sg6Var.b;
                                int i6 = sg6Var.e;
                                if (i6 != b6f.w0) {
                                    LaunchActivity launchActivity = LaunchActivity.N1;
                                    if (launchActivity != null) {
                                        launchActivity.P0(i6);
                                    }
                                }
                                e T = LaunchActivity.T();
                                if (T != null && (t = gj7.w1(i6).S1().t(sg6Var.c, j2)) != null) {
                                    t.dialogId = j2;
                                    T.getOrCreateStoryViewer(i6).E(i6, fragmentContextView.getContext(), t, null);
                                    break;
                                }
                            }
                        } else if (i52 == 0) {
                            xa7 xa7Var = MediaController.x().y0;
                            if (eVar2 != null && xa7Var != null) {
                                if (xa7Var.V3()) {
                                    Activity X = nm.X(fragmentContextView.getContext());
                                    if (X instanceof LaunchActivity) {
                                        new j40(X, wieVar3).show();
                                        break;
                                    } else if (nm.G1(LaunchActivity.N1)) {
                                        new j40(LaunchActivity.N1, wieVar3).show();
                                        break;
                                    }
                                } else if (xa7.E0(xa7Var.k) == (o02Var2 != null ? o02Var2.a() : 0L)) {
                                    fragmentContextView.n.l(xa7Var.j1(), 0, false, 0, true, 0);
                                    break;
                                } else {
                                    long E0 = xa7.E0(xa7Var.k);
                                    Bundle bundle = new Bundle();
                                    if (fj3.B(E0)) {
                                        bundle.putInt("enc_id", (int) (E0 & 4294967295L));
                                    } else if (fj3.D(E0)) {
                                        bundle.putLong("user_id", E0);
                                    } else {
                                        bundle.putLong("chat_id", -E0);
                                    }
                                    bundle.putInt("message_id", xa7Var.j1());
                                    eVar2.presentFragment(new yv1(bundle), eVar2 instanceof yv1);
                                    break;
                                }
                            }
                        } else if (i52 == 1) {
                            fragmentContextView.getContext().startActivity(new Intent(fragmentContextView.getContext(), (Class<?>) LaunchActivity.class).setAction("voip"));
                            break;
                        } else if (i52 == 2) {
                            int i7 = b6f.w0;
                            if (o02Var2 != null) {
                                j = o02Var2.a();
                                i32 = eVar2.getCurrentAccount();
                            } else {
                                if (ek6.g() == 1) {
                                    for (int i8 = 0; i8 < 4; i8++) {
                                        if (!ek6.f(i8).M.isEmpty()) {
                                            dk6 dk6Var = (dk6) ek6.f(i8).M.get(0);
                                            j = dk6Var.a;
                                            i32 = dk6Var.h.K1;
                                        }
                                    }
                                }
                                i32 = i7;
                                j = 0;
                            }
                            if (j != 0) {
                                fragmentContextView.k(ek6.f(i32).h(j));
                                break;
                            } else {
                                eVar2.showDialog(new rra(fragmentContextView.getContext(), new eu4(fragmentContextView), wieVar3));
                                break;
                            }
                        } else if (i52 != 3) {
                            if (i52 != 4) {
                                if (i52 == 5) {
                                    yv1 yv1Var = (yv1) eVar2;
                                    if (eVar2.getSendMessagesHelper().A(yv1Var.a()) != null) {
                                        sv5 sv5Var = new sv5(fragmentContextView.getContext(), null, yv1Var, wieVar3);
                                        sv5Var.J0 = new n1(fragmentContextView, (byte) 22);
                                        eVar2.showDialog(sv5Var);
                                        fragmentContextView.c(false);
                                        break;
                                    }
                                }
                            } else if (eVar2.getParentActivity() != null && (groupCall = o02Var2.getGroupCall()) != null) {
                                tub O0 = eVar2.getMessagesController().O0(Long.valueOf(groupCall.c));
                                a1c a1cVar = groupCall.b;
                                if (a1cVar != null && !a1cVar.rtmp_stream) {
                                    z = true;
                                }
                                yhf.l(O0, null, false, Boolean.valueOf(z), eVar2.getParentActivity(), eVar2, eVar2.getAccountInstance());
                                break;
                            }
                        } else if (VoIPService.getSharedInstance() != null && (fragmentContextView.getContext() instanceof LaunchActivity)) {
                            mg5.O0((LaunchActivity) fragmentContextView.getContext(), j5.a(VoIPService.getSharedInstance().getAccount()), null, null, false, null);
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
                                ne2 ne2Var = sharedInstance.groupCall;
                                tub chat = sharedInstance.getChat();
                                d1c d1cVar = (d1c) ne2Var.d.f(sharedInstance.getSelfId());
                                if (d1cVar != null && !d1cVar.can_self_unmute && d1cVar.muted && !pe2.w(14, chat)) {
                                }
                            }
                            boolean z2 = !sharedInstance.isMicMute();
                            fragmentContextView.S = z2;
                            sharedInstance.setMicMute(z2, false, true);
                            if (fragmentContextView.H.L(fragmentContextView.S ? 15 : 29)) {
                                boolean z3 = fragmentContextView.S;
                                pa9 pa9Var = fragmentContextView.H;
                                if (z3) {
                                    pa9Var.I(0);
                                } else {
                                    pa9Var.I(14);
                                }
                            }
                            fragmentContextView.y.d();
                            aje.E0().c(true);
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
        o02 o02Var = this.n;
        if (o02Var != null) {
            byte b = 3;
            if (this.W && ((i = this.a0) == 1 || i == 3)) {
                return;
            }
            b();
            org.telegram.ui.ActionBar.e eVar = this.h;
            mfa A = eVar.getSendMessagesHelper().A(o02Var.a());
            View fragmentView = eVar.getFragmentView();
            if (!z && fragmentView != null && (fragmentView.getParent() == null || ((View) fragmentView.getParent()).getVisibility() != 0)) {
                z = true;
            }
            Dialog visibleDialog = eVar.getVisibleDialog();
            if ((j() || o02Var.q() || ((visibleDialog instanceof sv5) && !((sv5) visibleDialog).L)) && A != null) {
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
                this.f.setInterpolator(h63.f);
                this.f.addListener(new iu4(this, b));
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
                ou4 ou4Var = this.s0;
                if (ou4Var != null) {
                    ((pna) ou4Var).b(true);
                    ((pna) this.s0).b(false);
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
                    ou4 ou4Var2 = this.s0;
                    if (ou4Var2 != null) {
                        ((pna) ou4Var2).b(true);
                    }
                    this.f.playTogether(ObjectAnimator.ofFloat(this, "topPadding", nm.N(getStyleHeight())));
                    this.f.setDuration(200L);
                    this.f.addListener(new iu4(this, (byte) 4));
                    this.f.start();
                }
                this.W = true;
                setVisibility(0);
            }
            int i3 = this.T;
            int i4 = A.l;
            if (i3 != i4) {
                this.T = i4;
                this.d.b(nm.X2(ki6.a0("ImportUploading", null, 2131748864, Integer.valueOf(i4))), false);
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
        boolean z2 = eVar instanceof zm3;
        byte b = 0;
        boolean i = z2 ? ek6.g() != 0 : ek6.f(eVar.getCurrentAccount()).i(this.n.a());
        ju4 ju4Var = this.w0;
        if (!i) {
            this.v0 = -1;
            nm.r(ju4Var);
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
                this.f.addListener(new iu4(this, (byte) 11));
                this.f.start();
                return;
            }
            return;
        }
        b();
        r(2);
        this.b.setImageDrawable(new vma(getContext(), 1));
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
                this.f.addListener(new iu4(this, b));
                this.f.start();
            }
            this.W = true;
            setVisibility(0);
        }
        if (!z2) {
            ju4Var.run();
            f();
            return;
        }
        String M02 = ki6.M0(2131748479, null);
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < 4; i2++) {
            arrayList.addAll(ek6.f(i2).M);
        }
        if (arrayList.size() == 1) {
            dk6 dk6Var = (dk6) arrayList.get(0);
            long E0 = xa7.E0(dk6Var.h.k);
            boolean D = fj3.D(E0);
            xa7 xa7Var = dk6Var.h;
            if (D) {
                G = n6f.k(gj7.w1(xa7Var.K1).b2(Long.valueOf(E0)), true);
                M0 = ki6.M0(2131753918, null);
            } else {
                tub O0 = gj7.w1(xa7Var.K1).O0(Long.valueOf(-E0));
                G = O0 != null ? O0.title : "";
                M0 = ki6.M0(2131753917, null);
            }
        } else {
            G = ki6.G(arrayList.size(), "Chats", new Object[0]);
            M0 = ki6.M0(2131753916, null);
        }
        String format = String.format(M0, M02, G);
        int indexOf = format.indexOf(M02);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(format);
        int i3 = 0;
        while (i3 < 2) {
            ku4 ku4Var = this.d;
            TextView textView = i3 == 0 ? ku4Var.getTextView() : ku4Var.getNextTextView();
            if (textView != null) {
                textView.setEllipsize(TextUtils.TruncateAt.END);
            }
            i3++;
        }
        spannableStringBuilder.setSpan(new a3f(nm.o(), aje.u0(aje.n7, this.t0)), indexOf, M02.length() + indexOf, 18);
        this.d.b(spannableStringBuilder, false);
    }

    @Override // uv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        VoIPService sharedInstance;
        d1c d1cVar;
        if (i == yv7.M4) {
            d(false);
            return;
        }
        if (i == yv7.H2) {
            e(false);
            return;
        }
        int i3 = yv7.O4;
        o02 o02Var = this.n;
        if (i == i3) {
            if (o02Var != null) {
                if (o02Var.a() == ((Long) objArr[0]).longValue()) {
                    f();
                    return;
                }
                return;
            }
            return;
        }
        if (i == yv7.j2 || i == yv7.i2 || i == yv7.h2 || i == yv7.E2) {
            int i4 = this.a0;
            if (i4 == 1 || i4 == 3 || i4 == 4) {
                a(false);
            }
            g(false);
            return;
        }
        int i5 = yv7.w2;
        if (i == i5 || i == yv7.x2 || i == yv7.G2) {
            a(false);
            if (this.a0 != 3 || (sharedInstance = VoIPService.getSharedInstance()) == null || sharedInstance.groupCall == null) {
                return;
            }
            if (i == i5) {
                sharedInstance.registerStateListener(this);
            }
            int callState = sharedInstance.getCallState();
            if (callState == 1 || callState == 2 || callState == 6 || callState == 5 || this.y == null || (d1cVar = (d1c) sharedInstance.groupCall.d.f(sharedInstance.getSelfId())) == null || d1cVar.can_self_unmute || !d1cVar.muted || pe2.w(14, sharedInstance.getChat())) {
                return;
            }
            sharedInstance.setMicMute(true, false, false);
            long uptimeMillis = SystemClock.uptimeMillis();
            this.y.dispatchTouchEvent(MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0));
            return;
        }
        if (i == yv7.D2) {
            b();
            if (this.W && this.a0 == 4) {
                ne2 groupCall = o02Var.getGroupCall();
                if (groupCall != null && this.e != null) {
                    if (groupCall.k()) {
                        this.e.b(ki6.W(4, groupCall.b.schedule_date, true), false);
                    } else {
                        a1c a1cVar = groupCall.b;
                        int i6 = a1cVar.participants_count;
                        ku4 ku4Var = this.e;
                        boolean z = a1cVar.rtmp_stream;
                        if (i6 == 0) {
                            ku4Var.b(ki6.M0(z ? 2131742981 : 2131748253, null), false);
                        } else {
                            ku4Var.b(ki6.G(i6, z ? "ViewersWatching" : "Participants", new Object[0]), false);
                        }
                    }
                }
                o(true);
                return;
            }
            return;
        }
        if (i == yv7.x1) {
            int i7 = this.a0;
            if (i7 == 1 || i7 == 3 || i7 == 4) {
                a(false);
            }
            c(false);
            return;
        }
        if (i == yv7.S4) {
            q(true);
            return;
        }
        int i8 = yv7.W4;
        sc1 sc1Var = this.a;
        if (i == i8) {
            if (VoIPService.getSharedInstance() == null || VoIPService.getSharedInstance().isMicMute()) {
                this.Q0 = 0.0f;
            } else {
                this.Q0 = Math.min(8500.0f, ((Float) objArr[0]).floatValue() * 4000.0f) / 8500.0f;
            }
            if (VoIPService.getSharedInstance() != null) {
                aje.E0().a(Math.max(this.P0, this.Q0));
                sc1Var.f(Math.max(this.P0, this.Q0));
                return;
            }
            return;
        }
        if (i != yv7.X4) {
            if (i == yv7.g2 && this.a0 == 0) {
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
            aje.E0().a(Math.max(this.P0, this.Q0));
            sc1Var.f(Math.max(this.P0, this.Q0));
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
        pu4 pu4Var;
        xa7 xa7Var;
        if (this.r != null) {
            if (!this.U0 || getVisibility() == 0) {
                int i2 = this.a0;
                float f12 = 1.0f;
                if (i2 == 3 || i2 == 1) {
                    aje.E0().c(this.S0);
                    this.a.h(this.S0);
                    getStyleHeight();
                    Typeface typeface = nm.a;
                    r E0 = aje.E0();
                    float measuredWidth = getMeasuredWidth();
                    float measuredHeight = getMeasuredHeight();
                    Paint paint = E0.m;
                    int i3 = 0;
                    while (true) {
                        pu4[] pu4VarArr = E0.a;
                        if (i3 >= pu4VarArr.length) {
                            break;
                        }
                        pu4 pu4Var2 = pu4VarArr[i3];
                        int i4 = pu4Var2.i;
                        if (i4 == 0) {
                            if (pu4Var2.j != aje.v0(null, pu4Var2.m, false) || pu4Var2.k != aje.v0(null, pu4Var2.n, false)) {
                                pu4Var2.a();
                            }
                        } else if (i4 == 1) {
                            if (pu4Var2.j != aje.v0(null, pu4Var2.o, false) || pu4Var2.k != aje.v0(null, pu4Var2.p, false)) {
                                pu4Var2.a();
                            }
                        } else if (i4 == 3 && (pu4Var2.j != aje.v0(null, pu4Var2.q, false) || pu4Var2.k != aje.v0(null, pu4Var2.r, false))) {
                            pu4Var2.a();
                        }
                        i3++;
                    }
                    boolean z5 = E0.l.size() > 0;
                    if (0.0f <= measuredHeight) {
                        pu4 pu4Var3 = E0.b;
                        if (pu4Var3 != null && (pu4Var = E0.c) != null) {
                            int i5 = pu4Var.i;
                            int i6 = pu4Var3.i;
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
                                                pu4 pu4Var4 = E0.b;
                                                if (pu4Var4 == null) {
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
                                                    Matrix matrix = pu4Var4.h;
                                                    z3 = z2;
                                                    int i9 = pu4Var4.i;
                                                    if (i9 == 2) {
                                                        f5 = measuredWidth;
                                                        z4 = z;
                                                    } else {
                                                        float f26 = pu4Var4.e;
                                                        if (f26 == f24 || pu4Var4.f >= f26) {
                                                            SecureRandom secureRandom = Utilities.b;
                                                            f8 = f25;
                                                            pu4Var4.e = secureRandom.nextInt(700) + 500;
                                                            pu4Var4.f = f24;
                                                            if (pu4Var4.a == -1.0f) {
                                                                z4 = z;
                                                                if (i9 == 3) {
                                                                    f5 = measuredWidth;
                                                                    f9 = 100.0f;
                                                                    pu4Var4.a = ss6.d(secureRandom.nextInt(100), 0.05f, 100.0f, -0.3f);
                                                                    pu4Var4.b = ss6.d(secureRandom.nextInt(100), 0.05f, 100.0f, 0.7f);
                                                                } else {
                                                                    f5 = measuredWidth;
                                                                    f9 = 100.0f;
                                                                    if (i9 == 0) {
                                                                        pu4Var4.a = ss6.d(secureRandom.nextInt(100), 0.2f, 100.0f, -0.3f);
                                                                        pu4Var4.b = ss6.d(secureRandom.nextInt(100), 0.3f, 100.0f, 0.7f);
                                                                    } else {
                                                                        pu4Var4.a = h50.B(secureRandom.nextInt(100), 100.0f, 0.2f, 1.1f);
                                                                        pu4Var4.b = (secureRandom.nextInt(100) * 4.0f) / 100.0f;
                                                                    }
                                                                }
                                                            } else {
                                                                f5 = measuredWidth;
                                                                z4 = z;
                                                                f9 = 100.0f;
                                                            }
                                                            pu4Var4.c = pu4Var4.a;
                                                            pu4Var4.d = pu4Var4.b;
                                                            if (i9 == 3) {
                                                                pu4Var4.a = ss6.d(secureRandom.nextInt(100), 0.05f, f9, -0.3f);
                                                                pu4Var4.b = ss6.d(secureRandom.nextInt(100), 0.05f, f9, 0.7f);
                                                            } else if (i9 == 0) {
                                                                pu4Var4.a = ss6.d(secureRandom.nextInt(100), 0.2f, f9, -0.3f);
                                                                pu4Var4.b = ss6.d(secureRandom.nextInt(100), 0.3f, f9, 0.7f);
                                                            } else {
                                                                pu4Var4.a = h50.B(secureRandom.nextInt(100), f9, 0.2f, 1.1f);
                                                                pu4Var4.b = (secureRandom.nextInt(100) * 4.0f) / f9;
                                                            }
                                                        } else {
                                                            f8 = f25;
                                                            f5 = measuredWidth;
                                                            z4 = z;
                                                        }
                                                        float f27 = j;
                                                        float f28 = (f27 * 0.02f * f8) + (f27 * f3) + pu4Var4.f;
                                                        pu4Var4.f = f28;
                                                        float f29 = pu4Var4.e;
                                                        if (f28 > f29) {
                                                            pu4Var4.f = f29;
                                                            f28 = f29;
                                                        }
                                                        float interpolation = h63.g.getInterpolation(f28 / f29);
                                                        float f30 = i8;
                                                        float f31 = pu4Var4.c;
                                                        float f32 = ((((pu4Var4.a - f31) * interpolation) + f31) * f30) - 200.0f;
                                                        float f33 = pu4Var4.d;
                                                        float f34 = ((((pu4Var4.b - f33) * interpolation) + f33) * i7) - 200.0f;
                                                        float f35 = (f30 / 400.0f) * ((i9 == 0 || i9 == 3) ? 3.0f : 1.5f);
                                                        matrix.reset();
                                                        matrix.postTranslate(f32, f34);
                                                        matrix.postScale(f35, f35, f32 + 200.0f, f34 + 200.0f);
                                                        pu4Var4.g.setLocalMatrix(matrix);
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
                                                pu4 pu4Var5 = E0.c;
                                                if (pu4Var5 == null) {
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
                                                    pu4Var5.b(paint);
                                                    f3 = f12;
                                                    z3 = z2;
                                                    f5 = measuredWidth;
                                                    z4 = z;
                                                    f6 = 0.0f;
                                                }
                                            }
                                            if (i != 1) {
                                                paint.setAlpha(yv7.d4);
                                            } else if (z4) {
                                                paint.setAlpha(yv7.d4);
                                            } else {
                                                paint.setAlpha((int) (255.0f * f7));
                                            }
                                            if (i == 1 && z4) {
                                                E0.n.rewind();
                                                f10 = f2;
                                                float f36 = f6;
                                                float f37 = f5;
                                                E0.n.addCircle(f5 - nm.M(18.0f), mq1.x(measuredHeight, f10, 2.0f, f10), rh4.h(f37, f36, 1.1f, f7), Path.Direction.CW);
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
                if (this.a0 == 0 && (xa7Var = MediaController.x().y0) != null) {
                    float f38 = -nm.O(f);
                    float V1 = nm.V1(f38, nm.O(f) + getMeasuredWidth(), xa7Var.b0);
                    float measuredHeight2 = getMeasuredHeight();
                    float O = measuredHeight2 - nm.O(2.0f);
                    int u0 = aje.u0(aje.Ql, this.t0);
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
        sg6 sg6Var = sg6.Q;
        cp cpVar = this.x0;
        byte b = 6;
        if (sg6Var != null) {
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
                this.f.setInterpolator(h63.f);
                this.f.addListener(new iu4(this, b));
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
                    this.f.setInterpolator(h63.f);
                    this.f.addListener(new iu4(this, (byte) 7));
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
                    this.f.setInterpolator(h63.f);
                    this.f.addListener(new iu4(this, (byte) 5));
                    this.f.start();
                }
            } else if (z2 && this.a0 == -1) {
                this.W = false;
                setVisibility(8);
            }
        }
        sg6 sg6Var2 = sg6.Q;
        if (sg6Var2 == null || this.a0 != 6) {
            return;
        }
        ku4 ku4Var = this.d;
        a1c a1cVar = sg6Var2.s;
        ku4Var.setText(ki6.H(',', "LiveStoryTopPanelWatching", Math.max(1, a1cVar != null ? a1cVar.participants_count : 0)));
    }

    public final void f() {
        int i;
        qzc qzcVar;
        int i2;
        String format;
        o02 o02Var = this.n;
        if (o02Var == null || this.d == null) {
            return;
        }
        b();
        long a = o02Var.a();
        int currentAccount = this.h.getCurrentAccount();
        ArrayList arrayList = (ArrayList) ek6.f(currentAccount).c.f(a);
        byte b = 3;
        if (!this.u0) {
            ek6 f = ek6.f(currentAccount);
            xo6 xo6Var = f.K;
            if (xo6Var.h(a) < 0) {
                xo6Var.k(a, Boolean.TRUE);
                qzd qzdVar = new qzd();
                qzdVar.peer = f.getMessagesController().n1(a);
                qzdVar.limit = 100;
                f.getConnectionsManager().sendRequest(qzdVar, new vw2(f, a, b));
            }
            this.u0 = true;
        }
        if (arrayList != null) {
            long e = b6f.h(currentAccount).e();
            int currentTime = ConnectionsManager.getInstance(currentAccount).getCurrentTime();
            qzcVar = null;
            i2 = 0;
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                TLRPC.Message message = (TLRPC.Message) arrayList.get(i3);
                TLRPC.MessageMedia messageMedia = message.media;
                if (messageMedia != null && message.date + messageMedia.period > currentTime) {
                    long G1 = xa7.G1(message.from_id);
                    if (qzcVar == null && G1 != e) {
                        qzcVar = gj7.w1(currentAccount).b2(Long.valueOf(G1));
                    }
                    i2++;
                }
            }
            i = 0;
        } else {
            i = 0;
            qzcVar = null;
            i2 = 0;
        }
        if (this.v0 != i2) {
            this.v0 = i2;
            String M0 = ki6.M0(2131748479, null);
            if (i2 == 0) {
                format = M0;
            } else {
                int i4 = i2 - 1;
                if (!ek6.f(currentAccount).i(a)) {
                    int i5 = i;
                    if (i4 != 0) {
                        String k = n6f.k(qzcVar, true);
                        String G = ki6.G(i4, "AndOther", new Object[i5]);
                        Object[] objArr = new Object[3];
                        objArr[i5] = M0;
                        objArr[1] = k;
                        objArr[2] = G;
                        format = String.format("%1$s - %2$s %3$s", objArr);
                    } else {
                        String k2 = n6f.k(qzcVar, true);
                        Object[] objArr2 = new Object[2];
                        objArr2[i5] = M0;
                        objArr2[1] = k2;
                        format = String.format("%1$s - %2$s", objArr2);
                    }
                } else if (i4 == 0) {
                    String M02 = ki6.M0(2131752107, null);
                    Object[] objArr3 = new Object[2];
                    objArr3[i] = M0;
                    objArr3[1] = M02;
                    format = String.format("%1$s - %2$s", objArr3);
                } else if (i4 != 1 || qzcVar == null) {
                    String M03 = ki6.M0(2131752107, null);
                    int i6 = i;
                    String G2 = ki6.G(i4, "AndOther", new Object[i6]);
                    Object[] objArr4 = new Object[3];
                    objArr4[i6] = M0;
                    objArr4[1] = M03;
                    objArr4[2] = G2;
                    format = String.format("%1$s - %2$s %3$s", objArr4);
                } else {
                    Object[] objArr5 = new Object[1];
                    objArr5[i] = n6f.k(qzcVar, true);
                    String a0 = ki6.a0("SharingYouAndOtherName", null, 2131744924, objArr5);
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
                ku4 ku4Var = this.d;
                TextView textView = i7 == 0 ? ku4Var.getTextView() : ku4Var.getNextTextView();
                if (textView != null) {
                    textView.setEllipsize(TextUtils.TruncateAt.END);
                }
                i7++;
            }
            if (indexOf >= 0) {
                spannableStringBuilder.setSpan(new a3f(nm.o(), aje.u0(aje.n7, this.t0)), indexOf, M0.length() + indexOf, 18);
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
        xa7 xa7Var = MediaController.x().y0;
        View fragmentView = this.h.getFragmentView();
        boolean z3 = (z || fragmentView == null || (fragmentView.getParent() != null && ((View) fragmentView.getParent()).getVisibility() == 0)) ? z : true;
        boolean z4 = this.W;
        cp cpVar = this.x0;
        if (xa7Var == null || xa7Var.j1() == 0 || xa7.Y4(xa7Var.k)) {
            this.U = null;
            boolean z5 = (!this.d0 || VoIPService.getSharedInstance() == null || VoIPService.getSharedInstance().isHangingUp() || VoIPService.getSharedInstance().getCallState() == 15 || rh5.d()) ? false : true;
            boolean z6 = z5;
            z6 = z5;
            if (!j() && !z5) {
                o02 o02Var = this.n;
                z6 = z5;
                if (o02Var != null) {
                    z6 = z5;
                    if (!rh5.d()) {
                        ne2 groupCall = o02Var.getGroupCall();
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
            if (r7Var != null && r7Var.y()) {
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
            cpVar.d();
            AnimatorSet animatorSet2 = new AnimatorSet();
            this.f = animatorSet2;
            animatorSet2.playTogether(ObjectAnimator.ofFloat(this, "topPadding", 0.0f));
            this.f.setDuration(200L);
            ou4 ou4Var = this.s0;
            if (ou4Var != null) {
                ((pna) ou4Var).b(true);
            }
            this.f.addListener(new iu4(this, z2 ? 1 : 0));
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
            ou4 ou4Var2 = this.s0;
            if (ou4Var2 != null) {
                ((pna) ou4Var2).b(true);
                ((pna) this.s0).b(false);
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
                ou4 ou4Var3 = this.s0;
                if (ou4Var3 != null) {
                    ((pna) ou4Var3).b(true);
                }
                this.f.playTogether(ObjectAnimator.ofFloat(this, "topPadding", nm.N(getStyleHeight())));
                this.f.setDuration(200L);
                this.f.addListener(new iu4(this, b));
                this.f.start();
            }
            this.W = true;
            setVisibility(0);
        }
        boolean G = MediaController.x().G();
        xn8 xn8Var = this.c;
        if (G) {
            xn8Var.a(false, !z3);
            this.b.setContentDescription(ki6.M0(2131754925, null));
        } else {
            xn8Var.a(true, !z3);
            this.b.setContentDescription(ki6.M0(2131754926, null));
        }
        if (this.U == xa7Var && i2 == 0) {
            return;
        }
        this.U = xa7Var;
        if (xa7.e5(xa7Var.k) || this.U.t4()) {
            this.c0 = false;
            r7 r7Var2 = this.J;
            if (r7Var2 != null) {
                r7Var2.setAlpha(1.0f);
                this.J.setEnabled(true);
            }
            this.d.setPadding(0, 0, nm.M(44.0f) + this.Q, 0);
            spannableStringBuilder = new SpannableStringBuilder(rh4.r(xa7Var.B1(true), " ", xa7Var.D1(true)));
            int i3 = 0;
            while (i3 < 2) {
                ku4 ku4Var = this.d;
                TextView textView = i3 == 0 ? ku4Var.getTextView() : ku4Var.getNextTextView();
                if (textView != null) {
                    textView.setEllipsize(TextUtils.TruncateAt.MIDDLE);
                }
                i3++;
            }
            q(false);
        } else {
            this.c0 = true;
            if (this.J != null) {
                double P0 = xa7Var.P0();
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
            spannableStringBuilder = new SpannableStringBuilder(rh4.r(xa7Var.B1(true), " - ", xa7Var.D1(true)));
            int i4 = 0;
            while (i4 < 2) {
                ku4 ku4Var2 = this.d;
                TextView textView2 = i4 == 0 ? ku4Var2.getTextView() : ku4Var2.getNextTextView();
                if (textView2 != null) {
                    textView2.setEllipsize(TextUtils.TruncateAt.END);
                }
                i4++;
            }
        }
        spannableStringBuilder.setSpan(new a3f(nm.o(), aje.u0(aje.n7, this.t0)), 0, xa7Var.B1(true).length(), 18);
        this.d.b(spannableStringBuilder, !z3 && z4 && this.c0);
    }

    public sc1 getCapsuleBlobDrawable() {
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
        int i = aje.d5;
        wie wieVar = this.t0;
        r7 r7Var = new r7(context, null, 0, aje.u0(i, wieVar), false, this.t0);
        this.J = r7Var;
        if (r7Var.getIconView() != null) {
            cke.s(this.J.getIconView(), i, wieVar, PorterDuff.Mode.SRC_IN);
        }
        this.J.setAdditionalYOffset(nm.M(30.0f));
        this.J.setLongClickEnabled(false);
        this.J.setVisibility(8);
        this.J.setTag(null);
        this.J.setShowSubmenuByMove(false);
        this.J.setContentDescription(ki6.M0(2131754800, null));
        this.J.setDelegate(new eu4(this));
        r7 r7Var2 = this.J;
        axa axaVar = new axa();
        this.K = axaVar;
        r7Var2.setIcon(axaVar);
        float[] fArr = {1.0f, 1.5f, 2.0f};
        v7 v7Var = new v7(getContext(), wieVar);
        this.L = v7Var;
        v7Var.setRoundRadiusDp(6.0f);
        this.L.setDrawShadow(true);
        this.L.setOnValueChange(new fa2(this, (byte) 29));
        p7 A = this.J.A(0, R.drawable.msg_speed_slow, ki6.M0(2131744719, null));
        p7[] p7VarArr = this.M;
        p7VarArr[0] = A;
        p7VarArr[1] = this.J.A(1, R.drawable.msg_speed_normal, ki6.M0(2131744720, null));
        p7VarArr[2] = this.J.A(2, R.drawable.msg_speed_medium, ki6.M0(2131744721, null));
        p7VarArr[3] = this.J.A(3, R.drawable.msg_speed_fast, ki6.M0(2131744723, null));
        byte b = 4;
        p7VarArr[4] = this.J.A(4, R.drawable.msg_speed_veryfast, ki6.M0(2131744717, null));
        p7VarArr[5] = this.J.A(5, R.drawable.msg_speed_superfast, ki6.M0(2131744718, null));
        if (nm.p >= 3.0f) {
            this.J.setPadding(0, 1, 0, 0);
        }
        this.J.setAdditionalXOffset(nm.M(8.0f));
        addView(this.J, nqh.d(36, 36.0f, 53, 0.0f, 0.0f, 36.0f, 0.0f));
        this.J.setOnClickListener(new uh3(this, fArr, (byte) 14));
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

    public final void k(dk6 dk6Var) {
        if (dk6Var != null) {
            org.telegram.ui.ActionBar.e eVar = this.h;
            if (eVar.getParentActivity() instanceof LaunchActivity) {
                LaunchActivity launchActivity = (LaunchActivity) eVar.getParentActivity();
                launchActivity.P0(dk6Var.h.K1);
                qj6 qj6Var = new qj6(2);
                qj6Var.O0(dk6Var.h);
                qj6Var.P0 = new j12((Object) dk6Var, xa7.E0(dk6Var.h.k), (byte) 6);
                launchActivity.u0(qj6Var);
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
            a0 = ki6.M0(2131753855, null);
            if (Math.abs(f - 2.0f) < 0.05f) {
                i = R.raw.speed_2to1;
            }
        } else if (z && i(f2, 1.5f) && i(f, 1.0f)) {
            a0 = ki6.a0("AudioSpeedCustom", null, 2131753857, axa.a(f2));
            i = R.raw.speed_1to15;
        } else if (z && i(f2, 2.0f) && i(f, 1.5f)) {
            a0 = ki6.M0(2131753856, null);
            i = R.raw.speed_15to2;
        } else {
            a0 = ki6.a0("AudioSpeedCustom", null, 2131753857, axa.a(f2));
        }
        u41.b0(this.h).Q(i, 36, a0).j();
    }

    public final void m() {
        fha fhaVar = this.O0;
        if (fhaVar != null) {
            fhaVar.a();
            this.O0 = null;
        }
        for (int i = 0; i < 4; i++) {
            vv7[] vv7VarArr = this.N0;
            vv7 vv7Var = vv7VarArr[i];
            if (vv7Var != null) {
                vv7Var.a();
                vv7VarArr[i] = null;
            }
        }
    }

    public final void n() {
        uf1 uf1Var = this.R;
        if (uf1Var == null || uf1Var.g < 1.0f) {
            this.R0 = true;
        } else {
            this.R0 = false;
            nm.i3(new hu4(this, (byte) 0), 150L);
        }
    }

    public final void o(boolean z) {
        ne2 ne2Var;
        int i;
        qzc qzcVar;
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
        o02 o02Var = this.n;
        if (i2 == 4) {
            if (o02Var != null) {
                ne2Var = o02Var.getGroupCall();
                i3 = this.h.getCurrentAccount();
            } else {
                ne2Var = null;
            }
            i = i3;
            qzcVar = null;
        } else if (VoIPService.getSharedInstance() != null) {
            ne2Var = VoIPService.getSharedInstance().groupCall;
            qzcVar = o02Var != null ? null : VoIPService.getSharedInstance().getUser();
            i = VoIPService.getSharedInstance().getAccount();
        } else {
            ne2Var = null;
            i = i3;
            qzcVar = null;
        }
        if (ne2Var != null) {
            ArrayList arrayList = ne2Var.e;
            int size = arrayList.size();
            for (int i4 = 0; i4 < 3; i4++) {
                ie0 ie0Var = this.e0;
                if (i4 < size) {
                    ie0Var.b(i4, i, (TLObject) arrayList.get(i4));
                } else {
                    ie0Var.b(i4, i, null);
                }
            }
        } else if (qzcVar != null) {
            this.e0.b(0, i, qzcVar);
            for (int i5 = 1; i5 < 3; i5++) {
                this.e0.b(i5, i, null);
            }
        } else {
            for (int i6 = 0; i6 < 3; i6++) {
                this.e0.b(i6, i, null);
            }
        }
        this.e0.a(z);
        if (this.a0 != 4 || ne2Var == null) {
            return;
        }
        int min = ne2Var.b.rtmp_stream ? 0 : Math.min(3, ne2Var.e.size());
        int i7 = (min == 0 ? 10 : mq1.i(min, 1, 24, 52)) + 3;
        ku4 ku4Var = this.d;
        if (z) {
            int i8 = ((FrameLayout.LayoutParams) ku4Var.getLayoutParams()).leftMargin;
            if (nm.M(i7) != i8) {
                float translationX = (this.d.getTranslationX() + i8) - nm.M(r2);
                this.d.setTranslationX(translationX);
                this.e.setTranslationX(translationX);
                ViewPropertyAnimator duration = this.d.animate().translationX(0.0f).setDuration(220L);
                h63 h63Var = h63.f;
                duration.setInterpolator(h63Var);
                this.e.animate().translationX(0.0f).setDuration(220L).setInterpolator(h63Var);
            }
        } else {
            ku4Var.animate().cancel();
            this.e.animate().cancel();
            this.d.setTranslationX(0.0f);
            this.e.setTranslationX(0.0f);
        }
        float f = i7;
        this.d.setLayoutParams(nqh.d(-1, 20.0f, 51, f, 5.0f, ne2Var.k() ? 90 : 36, 0.0f));
        this.e.setLayoutParams(nqh.d(-1, 20.0f, 51, f, 25.0f, ne2Var.k() ? 90 : 36, 0.0f));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        m();
        if (this.r0) {
            fha fhaVar = new fha(yv7.e(), this);
            fhaVar.b(yv7.M4);
            fhaVar.b(yv7.O4);
            this.O0 = fhaVar;
            d(true);
        } else {
            for (int i = 0; i < 4; i++) {
                fha fhaVar2 = new fha(yv7.f(i), this);
                fhaVar2.b(yv7.h2);
                fhaVar2.b(yv7.i2);
                fhaVar2.b(yv7.j2);
                fhaVar2.b(yv7.x2);
                fhaVar2.b(yv7.D2);
                fhaVar2.b(yv7.x1);
                fhaVar2.b(yv7.H2);
                fhaVar2.b(yv7.g2);
                this.N0[i] = fhaVar2;
                GroupCallMessagesController.getInstance(i).subscribeToCallMessages(0L, this);
            }
            fha fhaVar3 = new fha(yv7.e(), this);
            fhaVar3.b(yv7.S4);
            fhaVar3.b(yv7.w2);
            fhaVar3.b(yv7.E2);
            fhaVar3.b(yv7.X4);
            fhaVar3.b(yv7.W4);
            fhaVar3.b(yv7.G2);
            this.O0 = fhaVar3;
            if (sg6.Q != null) {
                e(true);
            } else if (VoIPService.getSharedInstance() == null || VoIPService.getSharedInstance().isHangingUp() || VoIPService.getSharedInstance().getCallState() == 15 || rh5.d()) {
                o02 o02Var = this.n;
                if (o02Var != null && this.h.getSendMessagesHelper().A(o02Var.a()) != null && !j()) {
                    c(true);
                } else if (o02Var == null || o02Var.getGroupCall() == null || !o02Var.getGroupCall().A() || rh5.d() || j()) {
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
            ArrayList arrayList = aje.E0().l;
            if (!arrayList.contains(this)) {
                arrayList.add(this);
            }
            sc1 sc1Var = this.a;
            if (!sc1Var.u) {
                sc1Var.u = true;
                sc1Var.t = SystemClock.elapsedRealtime();
                dj2.e().a(60, sc1Var.F);
            }
            if (VoIPService.getSharedInstance() != null) {
                VoIPService.getSharedInstance().registerStateListener(this);
            }
            boolean z = VoIPService.getSharedInstance() != null && VoIPService.getSharedInstance().isMicMute();
            if (this.S != z && this.y != null) {
                this.S = z;
                this.H.L(z ? 15 : 29);
                pa9 pa9Var = this.H;
                pa9Var.J(pa9Var.f - 1, false, true);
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
        sc1 sc1Var = this.a;
        if (z2 != z) {
            this.S = z;
            this.H.L(z ? 15 : 29);
            pa9 pa9Var = this.H;
            pa9Var.J(pa9Var.f - 1, false, true);
            this.y.invalidate();
            aje.E0().c(this.W);
            sc1Var.h(this.W);
        }
        if (this.S) {
            this.Q0 = 0.0f;
            aje.E0().a(0.0f);
            sc1Var.f(0.0f);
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
            r E0 = aje.E0();
            ArrayList arrayList = E0.l;
            arrayList.remove(this);
            if (arrayList.isEmpty()) {
                E0.d = E0.b;
                E0.b = null;
                E0.c = null;
            }
            sc1 sc1Var = this.a;
            if (sc1Var.u) {
                sc1Var.u = false;
                dj2.e().h(sc1Var.F);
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
                this.X0.c(new nu4(this.s, groupCallMessage), true);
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
        ne2 ne2Var;
        b();
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            int i = this.a0;
            if (i == 1 || i == 3) {
                int callState = sharedInstance.getCallState();
                if (!sharedInstance.isSwitchingStream() && (callState == 1 || callState == 2 || callState == 6 || callState == 5)) {
                    this.d.b(ki6.M0(2131742837, null), false);
                    return;
                }
                if (sharedInstance.isConference() && (ne2Var = sharedInstance.groupCall) != null) {
                    if (ne2Var.e.size() <= 1) {
                        this.d.b(ki6.M0(2131751746, null), false);
                        return;
                    }
                    StringBuilder sb = new StringBuilder();
                    for (int i2 = 0; i2 < Math.min(3, sharedInstance.groupCall.e.size()); i2++) {
                        if (i2 > 0) {
                            sb.append(", ");
                        }
                        sb.append(fj3.r(sharedInstance.getAccount(), fj3.n(((d1c) sharedInstance.groupCall.e.get(i2)).peer)));
                    }
                    if (sharedInstance.groupCall.e.size() > 3) {
                        sb.append(" ");
                        sb.append(ki6.G(sharedInstance.groupCall.e.size() - 3, "AndOther", new Object[0]));
                    }
                    this.d.b(sb.toString(), false);
                    return;
                }
                tub chat = sharedInstance.getChat();
                o02 o02Var = this.n;
                if (chat == null) {
                    if (sharedInstance.getUser() != null) {
                        qzc user = sharedInstance.getUser();
                        if (o02Var == null || o02Var.i() == null || o02Var.i().id != user.id) {
                            this.d.setText(hx2.m(0, user.first_name, user.last_name));
                            return;
                        } else {
                            this.d.setText(ki6.M0(2131745607, null));
                            return;
                        }
                    }
                    return;
                }
                if (!TextUtils.isEmpty(sharedInstance.groupCall.b.title)) {
                    this.d.b(sharedInstance.groupCall.b.title, false);
                    return;
                }
                if (o02Var == null || o02Var.e() == null || o02Var.e().id != sharedInstance.getChat().id) {
                    this.d.b(sharedInstance.getChat().title, false);
                    return;
                }
                tub e = o02Var.e();
                if (VoIPService.hasRtmpStream()) {
                    this.d.b(ki6.M0(2131742893, null), false);
                    return;
                }
                boolean W = pe2.W(e);
                ku4 ku4Var = this.d;
                if (W) {
                    ku4Var.b(ki6.M0(2131742893, null), false);
                } else {
                    ku4Var.b(ki6.M0(2131742752, null), false);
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
            wie wieVar = this.t0;
            if (z2 || Math.abs(y - Z0[i]) >= 0.05f) {
                p7 p7Var = p7VarArr[i];
                int i2 = aje.y8;
                p7Var.a(aje.u0(i2, wieVar), aje.u0(i2, wieVar));
            } else {
                p7 p7Var2 = p7VarArr[i];
                int i3 = aje.zi;
                p7Var2.a(aje.u0(i3, wieVar), aje.u0(i3, wieVar));
            }
            i++;
        }
    }

    public final void r(int i) {
        ku4 ku4Var;
        ku4 ku4Var2;
        ku4 ku4Var3;
        ku4 ku4Var4;
        if (this.a0 == i) {
            return;
        }
        b();
        int i2 = this.a0;
        sc1 sc1Var = this.a;
        int i3 = 0;
        if (i2 == 3 || i2 == 1) {
            r E0 = aje.E0();
            ArrayList arrayList = E0.l;
            arrayList.remove(this);
            if (arrayList.isEmpty()) {
                E0.d = E0.b;
                E0.b = null;
                E0.c = null;
            }
            if (sc1Var.u) {
                sc1Var.u = false;
                dj2.e().h(sc1Var.F);
            }
            if (VoIPService.getSharedInstance() != null) {
                VoIPService.getSharedInstance().unregisterStateListener(this);
            }
            ej9 ej9Var = this.X0;
            if (ej9Var != null) {
                ej9Var.c(null, true);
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
            this.e0.setLayoutParams(nqh.e(yv7.s1, getStyleHeight(), 51));
        }
        this.r.setLayoutParams(nqh.d(-1, getStyleHeight(), 51, 0.0f, 0.0f, 0.0f, 0.0f));
        float f = this.V;
        if (f > 0.0f && f != nm.N(getStyleHeight())) {
            setTopPadding(nm.N(getStyleHeight()));
        }
        wie wieVar = this.t0;
        if (i != 6) {
            if (i == 5) {
                this.w.setBackground(aje.L0(false));
                this.r.setBackgroundColor(0);
                this.r.setTag(Integer.valueOf(aje.p7));
                int i4 = 0;
                while (true) {
                    ku4Var4 = this.d;
                    if (i4 >= 2) {
                        break;
                    }
                    TextView textView = i4 == 0 ? ku4Var4.getTextView() : ku4Var4.getNextTextView();
                    if (textView != null) {
                        textView.setGravity(19);
                        cke.X(textView, aje.o7, wieVar);
                        textView.setTypeface(Typeface.DEFAULT);
                        textView.setTextSize(1, 15.0f);
                    }
                    i4++;
                }
                ku4Var4.setTag(Integer.valueOf(aje.o7));
                this.e.setVisibility(8);
                this.P.setVisibility(8);
                this.I.setVisibility(8);
                this.b.setVisibility(8);
                this.y.setVisibility(8);
                this.e0.setVisibility(8);
                this.x.setVisibility(0);
                this.x.d();
                this.I.setContentDescription(ki6.M0(2131754896, null));
                r7 r7Var = this.J;
                if (r7Var != null) {
                    r7Var.setVisibility(8);
                    this.J.setTag(null);
                }
                this.d.setLayoutParams(nqh.d(-1, 36.0f, 51, 35.0f, 0.0f, 36.0f, 0.0f));
                return;
            }
            if (i == 0 || i == 2) {
                this.w.setBackground(aje.L0(false));
                this.r.setBackgroundColor(0);
                this.r.setTag(Integer.valueOf(aje.p7));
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
                    ku4Var = this.d;
                    if (i5 >= 2) {
                        break;
                    }
                    TextView textView2 = i5 == 0 ? ku4Var.getTextView() : ku4Var.getNextTextView();
                    if (textView2 != null) {
                        textView2.setGravity(19);
                        cke.X(textView2, aje.o7, wieVar);
                        textView2.setTypeface(Typeface.DEFAULT);
                        textView2.setTextSize(1, 15.0f);
                    }
                    i5++;
                }
                ku4Var.setTag(Integer.valueOf(aje.o7));
                ImageView imageView = this.b;
                if (i == 6) {
                    imageView.setLayoutParams(nqh.d(36, 36.0f, 51, 8.0f, 0.0f, 0.0f, 0.0f));
                    this.d.setLayoutParams(nqh.d(-1, 36.0f, 51, 51.0f, 0.0f, 36.0f, 0.0f));
                    this.I.setVisibility(8);
                    return;
                } else {
                    if (i != 0) {
                        imageView.setLayoutParams(nqh.d(36, 36.0f, 51, 8.0f, 0.0f, 0.0f, 0.0f));
                        this.d.setLayoutParams(nqh.d(-1, 36.0f, 51, 51.0f, 0.0f, 36.0f, 0.0f));
                        this.I.setContentDescription(ki6.M0(2131754750, null));
                        return;
                    }
                    imageView.setLayoutParams(nqh.d(36, 36.0f, 51, 3.0f, 0.0f, 0.0f, 0.0f));
                    this.d.setLayoutParams(nqh.d(-1, 36.0f, 51, 37.0f, 0.0f, 36.0f, 0.0f));
                    h();
                    r7 r7Var2 = this.J;
                    if (r7Var2 != null) {
                        r7Var2.setVisibility(0);
                        this.J.setTag(1);
                    }
                    this.I.setContentDescription(ki6.M0(2131754896, null));
                    return;
                }
            }
            if (i == 4) {
                this.w.setBackground(aje.L0(false));
                this.r.setBackgroundColor(0);
                this.r.setTag(Integer.valueOf(aje.p7));
                this.y.setVisibility(8);
                this.e.setVisibility(0);
                int i6 = 0;
                while (true) {
                    ku4Var3 = this.d;
                    if (i6 >= 2) {
                        break;
                    }
                    TextView textView3 = i6 == 0 ? ku4Var3.getTextView() : ku4Var3.getNextTextView();
                    if (textView3 != null) {
                        textView3.setGravity(51);
                        cke.X(textView3, aje.n7, wieVar);
                        textView3.setTypeface(nm.o());
                        textView3.setTextSize(1, 15.0f);
                    }
                    i6++;
                }
                ku4Var3.setTag(Integer.valueOf(aje.n7));
                this.d.setPadding(0, 0, this.Q, 0);
                this.x.setVisibility(8);
                this.x.i();
                o02 o02Var = this.n;
                this.e0.setVisibility(!((o02Var == null || o02Var.getGroupCall() == null || o02Var.getGroupCall().b == null || !o02Var.getGroupCall().b.rtmp_stream) ? false : true) ? 0 : 8);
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
                pa9 pa9Var = this.H;
                pa9Var.J(pa9Var.f - 1, false, true);
                this.y.invalidate();
                this.r.setBackground(null);
                this.r.setBackgroundColor(0);
                this.x.setVisibility(8);
                this.x.i();
                ArrayList arrayList2 = aje.E0().l;
                if (!arrayList2.contains(this)) {
                    arrayList2.add(this);
                }
                if (!sc1Var.u) {
                    sc1Var.u = true;
                    sc1Var.t = SystemClock.elapsedRealtime();
                    dj2.e().a(60, sc1Var.F);
                }
                invalidate();
                int i7 = 0;
                while (true) {
                    ku4Var2 = this.d;
                    if (i7 >= 2) {
                        break;
                    }
                    TextView textView4 = i7 == 0 ? ku4Var2.getTextView() : ku4Var2.getNextTextView();
                    if (textView4 != null) {
                        textView4.setGravity(19);
                        cke.X(textView4, aje.u7, wieVar);
                        textView4.setTypeface(nm.o());
                        textView4.setTextSize(1, 14.0f);
                    }
                    i7++;
                }
                ku4Var2.setTag(Integer.valueOf(aje.u7));
                this.I.setVisibility(8);
                this.b.setVisibility(8);
                this.e.setVisibility(8);
                this.P.setVisibility(8);
                this.d.setLayoutParams(nqh.d(-2, -2.0f, 17, 0.0f, 0.0f, 0.0f, 0.0f));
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
        this.w.setBackground(aje.L0(false));
        this.r.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{aje.u0(aje.Wk, wieVar), aje.u0(aje.Xk, wieVar)}));
        this.r.setTag(null);
        this.e.setVisibility(8);
        this.P.setVisibility(8);
        this.I.setVisibility(8);
        this.b.setVisibility(8);
        this.y.setVisibility(8);
        this.x.setVisibility(8);
        this.x.i();
        this.e0.setVisibility(8);
        this.d.setTag(Integer.valueOf(aje.u7));
        while (true) {
            ku4 ku4Var5 = this.d;
            if (i3 >= 2) {
                ku4Var5.setLayoutParams(nqh.d(-2, -2.0f, 17, 0.0f, -1.0f, 0.0f, 0.0f));
                return;
            }
            TextView textView5 = i3 == 0 ? ku4Var5.getTextView() : ku4Var5.getNextTextView();
            if (textView5 != null) {
                textView5.setGravity(19);
                cke.X(textView5, aje.u7, wieVar);
                textView5.setTypeface(nm.o());
                textView5.setTextSize(1, 15.0f);
            }
            i3++;
        }
    }

    public void setDelegate(ou4 ou4Var) {
        this.s0 = ou4Var;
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
        sa9 sa9Var = this.x;
        if (sa9Var != null) {
            sa9Var.setTranslationX(f);
        }
        ku4 ku4Var = this.d;
        if (ku4Var != null) {
            ku4Var.setTranslationX(f);
        }
        ku4 ku4Var2 = this.e;
        if (ku4Var2 != null) {
            ku4Var2.setTranslationX(f);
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

    @Override // tie
    public final void updateColors() {
        a3f[] a3fVarArr;
        sc1 sc1Var = this.a;
        int i = sc1Var.A;
        if (i >= 0) {
            sc1Var.E = 1.0f;
            sc1Var.a(sc1.e(i));
        }
        int i2 = !i(MediaController.x().y(this.c0), 1.0f) ? aje.zi : aje.r7;
        wie wieVar = this.t0;
        int u0 = aje.u0(i2, wieVar);
        axa axaVar = this.K;
        if (axaVar != null) {
            axaVar.a.u(u0);
            Paint paint = axaVar.b;
            if (paint != null) {
                paint.setColor(u0);
            }
        }
        r7 r7Var = this.J;
        if (r7Var != null) {
            Drawable background = r7Var.getBackground();
            if (background == null || background != this.H0) {
                r7 r7Var2 = this.J;
                wu9 d0 = aje.d0(436207615 & u0, 1, nm.M(14.0f));
                this.H0 = d0;
                r7Var2.setBackground(d0);
                this.M0 = u0;
            } else if (u0 != this.M0) {
                this.M0 = u0;
                aje.G1(background, u0 & 436207615, true);
            }
        }
        if (this.b != null) {
            int u02 = aje.u0(aje.q7, wieVar);
            if (this.I0 == null || u02 != this.K0) {
                ImageView imageView = this.b;
                this.K0 = u02;
                PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(u02, PorterDuff.Mode.MULTIPLY);
                this.I0 = porterDuffColorFilter;
                imageView.setColorFilter(porterDuffColorFilter);
            }
        }
        if (this.I != null) {
            int u03 = aje.u0(aje.r7, wieVar);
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
                ku4 ku4Var = this.e;
                TextView textView = i3 == 0 ? ku4Var.getTextView() : ku4Var.getNextTextView();
                if (textView != null) {
                    textView.setTextColor(aje.u0(aje.r7, wieVar));
                }
                i3++;
            }
        }
        ku4 ku4Var2 = this.d;
        if (ku4Var2 != null) {
            Object tag = ku4Var2.getTag();
            if (tag instanceof Integer) {
                int intValue = ((Integer) tag).intValue();
                int i4 = 0;
                while (i4 < 2) {
                    ku4 ku4Var3 = this.d;
                    TextView textView2 = i4 == 0 ? ku4Var3.getTextView() : ku4Var3.getNextTextView();
                    if (textView2 != null) {
                        textView2.setTextColor(aje.u0(intValue, wieVar));
                        CharSequence text = textView2.getText();
                        if ((text instanceof Spanned) && (a3fVarArr = (a3f[]) ((Spanned) text).getSpans(0, text.length(), a3f.class)) != null) {
                            for (a3f a3fVar : a3fVarArr) {
                                a3fVar.b = aje.u0(aje.n7, wieVar);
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

    @Override // tie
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

    public FragmentContextView(Context context, zm3 zm3Var, boolean z) {
        this(context, zm3Var, null, z, null);
    }
}

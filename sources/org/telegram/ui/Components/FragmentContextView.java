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
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.FragmentContextView;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public class FragmentContextView extends FrameLayout implements ss7, VoIPService.StateListener, GroupCallMessagesController.CallMessageListener, tue {
    public static final float[] Z0 = {0.5f, 1.0f, 1.2f, 1.5f, 1.7f, 2.0f};
    public boolean A0;
    public boolean B0;
    public boolean C0;
    public boolean D0;
    public wj5 E0;
    public ViewGroup F0;
    public long G0;
    public a79 H;
    public rq9 H0;
    public ImageView I;
    public PorterDuffColorFilter I0;
    public t7 J;
    public PorterDuffColorFilter J0;
    public dsa K;
    public int K0;
    public x7 L;
    public int L0;
    public final r7[] M;
    public int M0;
    public FrameLayout N;
    public final ts7[] N0;
    public ImageView O;
    public r7g O0;
    public ky0 P;
    public float P0;
    public int Q;
    public float Q0;
    public gf1 R;
    public boolean R0;
    public boolean S;
    public boolean S0;
    public int T;
    public final Paint T0;
    public z77 U;
    public boolean U0;
    public float V;
    public int V0;
    public boolean W;
    public float W0;
    public final lf9 X0;
    public int Y0;
    public final ec1 a;
    public int a0;
    public ImageView b;
    public String b0;
    public vk8 c;
    public boolean c0;
    public xr4 d;
    public boolean d0;
    public xr4 e;
    public de0 e0;
    public AnimatorSet f;
    public Paint f0;
    public LinearGradient g0;
    public final org.telegram.ui.ActionBar.e h;
    public Matrix h0;
    public int i0;
    public TextPaint j0;
    public boolean k0;
    public boolean l0;
    public final wo m0;
    public final lz1 n;
    public a61 n0;
    public boolean o0;
    public final wr4 p0;
    public final int q0;
    public o2a r;
    public final boolean r0;
    public c6 s;
    public bs4 s0;
    public final wue t0;
    public boolean u0;
    public int v0;
    public View w;
    public final wr4 w0;
    public d79 x;
    public final ep x0;
    public zr4 y;
    public final ep y0;
    public boolean z0;

    /* JADX WARN: Multi-variable type inference failed */
    public FragmentContextView(Context context, org.telegram.ui.ActionBar.e eVar, FrameLayout frameLayout, boolean z, wue wueVar) {
        super(context);
        this.a = new ec1();
        this.M = new r7[6];
        this.T = -1;
        this.a0 = -1;
        this.d0 = true;
        this.m0 = new wo(false, true, true);
        this.p0 = new wr4(this, (byte) 0);
        this.q0 = zhf.w0;
        this.v0 = -1;
        this.w0 = new wr4(this, (byte) 1);
        this.x0 = new ep((int[]) null);
        this.y0 = new ep(new int[]{ws7.C});
        this.N0 = new ts7[4];
        this.T0 = new Paint(1);
        this.V0 = 0;
        this.X0 = new lf9(new rr4(this), t43.h, 450L);
        this.Y0 = 0;
        this.t0 = wueVar;
        this.h = eVar;
        if (eVar instanceof lz1) {
            this.n = (lz1) eVar;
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
        wue wueVar = this.t0;
        return i == 4 ? ave.u0(ave.n7, wueVar) : (i == 1 || i == 3) ? ave.u0(ave.u7, wueVar) : ave.u0(ave.o7, wueVar);
    }

    public static boolean i(float f, float f2) {
        return Math.abs(f - f2) < 0.05f;
    }

    public static boolean j() {
        z77 z77Var = MediaController.x().y0;
        return z77Var != null && z77.f5(z77Var.k);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0127  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(boolean z) {
        boolean z2;
        boolean z3;
        ed2 groupCall;
        ed2 ed2Var;
        int i;
        int i2;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (this.W && this.a0 == 5 && (sharedInstance == null || sharedInstance.isHangingUp())) {
            return;
        }
        org.telegram.ui.ActionBar.e eVar = this.h;
        View fragmentView = eVar.getFragmentView();
        boolean z4 = (z || fragmentView == null || (fragmentView.getParent() != null && ((View) fragmentView.getParent()).getVisibility() == 0)) ? z : true;
        boolean d = we5.d();
        lz1 lz1Var = this.n;
        if (d) {
            z2 = false;
        } else {
            z2 = (rd5.s5 || !this.d0 || sharedInstance == null || sharedInstance.isHangingUp()) ? false : true;
            if (sharedInstance != null && (ed2Var = sharedInstance.groupCall) != null && (ed2Var.b instanceof ezb)) {
                z2 = false;
            }
            if (j() || rd5.s5 || !this.d0 || z2 || lz1Var == null || (groupCall = lz1Var.getGroupCall()) == null || !groupCall.A()) {
                z3 = false;
                ep epVar = this.x0;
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
                            epVar.d();
                            AnimatorSet animatorSet2 = new AnimatorSet();
                            this.f = animatorSet2;
                            animatorSet2.playTogether(ObjectAnimator.ofFloat(this, "topPadding", 0.0f));
                            this.f.setDuration(220L);
                            this.f.setInterpolator(t43.f);
                            this.f.addListener(new vr4(this, (byte) 8));
                            this.f.start();
                        }
                    } else if (z5 && ((i = this.a0) == -1 || i == 4 || i == 3 || i == 1)) {
                        this.W = false;
                        setVisibility(8);
                    }
                    if (!z4 || lz1Var == null || !lz1Var.O() || we5.d()) {
                        return;
                    }
                    os2.v(null, 2131748794, j41.b0(eVar), R.raw.linkbroken, 36);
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
                    epVar.d();
                    AnimatorSet animatorSet4 = new AnimatorSet();
                    this.f = animatorSet4;
                    animatorSet4.playTogether(ObjectAnimator.ofFloat(this, "topPadding", 0.0f));
                    this.f.setDuration(220L);
                    this.f.setInterpolator(t43.f);
                    this.f.addListener(new vr4(this, (byte) 9));
                    this.f.start();
                    return;
                }
                if (z3) {
                    boolean z6 = i4 == 4 && this.W;
                    r(4);
                    ed2 groupCall2 = lz1Var.getGroupCall();
                    iqb g = lz1Var.g();
                    if (groupCall2.k()) {
                        if (this.f0 == null) {
                            TextPaint textPaint = new TextPaint(1);
                            this.j0 = textPaint;
                            textPaint.setColor(-1);
                            this.j0.setTextSize(pm.M(14.0f));
                            this.j0.setTypeface(pm.o());
                            Paint paint = new Paint(1);
                            this.f0 = paint;
                            paint.setColor(-1);
                            this.h0 = new Matrix();
                        }
                        this.k0 = true;
                        rf6.M0(2131742848, null);
                        tyb tybVar = groupCall2.b;
                        this.l0 = tybVar != null && tybVar.schedule_start_subscribed;
                        this.P.setVisibility(8);
                        if (TextUtils.isEmpty(groupCall2.b.title)) {
                            boolean W = gd2.W(g);
                            xr4 xr4Var = this.d;
                            if (W) {
                                xr4Var.b(rf6.M0(2131742869, null), false);
                            } else {
                                xr4Var.b(rf6.M0(2131742748, null), false);
                            }
                        } else {
                            this.d.b(groupCall2.b.title, false);
                        }
                        this.e.b(rf6.W(4, groupCall2.b.schedule_date, true), false);
                        if (!this.o0) {
                            this.o0 = true;
                            this.p0.run();
                        }
                    } else {
                        this.k0 = false;
                        this.P.setVisibility(0);
                        this.P.setText(rf6.M0(2131742850, null));
                        if (!TextUtils.isEmpty(groupCall2.b.title)) {
                            this.d.b(groupCall2.b.title, false);
                        } else if (groupCall2.b.rtmp_stream) {
                            this.d.b(rf6.M0(2131742855, null), false);
                        } else {
                            boolean W2 = gd2.W(g);
                            xr4 xr4Var2 = this.d;
                            if (W2) {
                                xr4Var2.b(rf6.M0(2131742855, null), false);
                            } else {
                                xr4Var2.b(rf6.M0(2131742714, null), false);
                            }
                        }
                        tyb tybVar2 = groupCall2.b;
                        int i5 = tybVar2.participants_count;
                        xr4 xr4Var3 = this.e;
                        boolean z7 = tybVar2.rtmp_stream;
                        if (i5 == 0) {
                            xr4Var3.b(rf6.M0(z7 ? 2131742944 : 2131748220, null), false);
                        } else {
                            xr4Var3.b(rf6.G(i5, z7 ? "ViewersWatching" : "Participants", new Object[0]), false);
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
                    setTopPadding(pm.N(getStyleHeight()));
                    n();
                } else {
                    AnimatorSet animatorSet5 = this.f;
                    if (animatorSet5 != null) {
                        animatorSet5.cancel();
                        this.f = null;
                    }
                    this.f = new AnimatorSet();
                    this.y0.d();
                    this.f.playTogether(ObjectAnimator.ofFloat(this, "topPadding", pm.N(getStyleHeight())));
                    this.f.setDuration(220L);
                    this.f.setInterpolator(t43.f);
                    this.f.addListener(new vr4(this, (byte) 10));
                    this.f.start();
                }
                this.W = true;
                setVisibility(0);
                return;
            }
            z2 = true;
        }
        z3 = z2;
        ep epVar2 = this.x0;
        if (z2) {
        }
    }

    public final void b() {
        if (this.r != null) {
            return;
        }
        Context context = getContext();
        o2a o2aVar = new o2a(this, context);
        this.r = o2aVar;
        this.n0 = new a61(o2aVar);
        int i = pm.q.x;
        wo woVar = this.m0;
        woVar.N = i;
        woVar.B = 0.4f;
        woVar.setCallback(o2aVar);
        woVar.u(-1);
        woVar.w(pm.M(14.0f));
        woVar.x(pm.o());
        addView(this.r, g2i.d(-1, 36.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        View view = new View(context);
        this.w = view;
        this.r.addView(view, g2i.c(-1.0f, -1));
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        ImageView imageView2 = this.b;
        int i2 = ave.q7;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        wue wueVar = this.t0;
        bwe.s(imageView2, i2, wueVar, mode);
        ImageView imageView3 = this.b;
        vk8 vk8Var = new vk8(16);
        this.c = vk8Var;
        imageView3.setImageDrawable(vk8Var);
        final byte b = 1;
        this.b.setBackground(ave.d0(ave.u0(i2, wueVar) & 436207615, 1, pm.M(14.0f)));
        addView(this.b, g2i.e(36, 36, 51));
        final byte b2 = 2;
        this.b.setOnClickListener(new View.OnClickListener(this) { // from class: sr4
            public final /* synthetic */ FragmentContextView b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ed2 groupCall;
                int i3;
                long j;
                e0d t;
                byte b3 = b2;
                boolean z = false;
                FragmentContextView fragmentContextView = this.b;
                switch (b3) {
                    case 0:
                        float[] fArr = FragmentContextView.Z0;
                        lz1 lz1Var = fragmentContextView.n;
                        wue wueVar2 = fragmentContextView.t0;
                        e eVar = fragmentContextView.h;
                        if (fragmentContextView.a0 == 2) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wueVar2, eVar.getParentActivity());
                            String M0 = rf6.M0(2131744253, null);
                            bf bfVar = alertDialog$Builder.a;
                            bfVar.V = M0;
                            if (eVar instanceof jl3) {
                                bfVar.X = rf6.M0(2131744255, null);
                            } else {
                                iqb g = lz1Var.g();
                                s8d h = lz1Var.h();
                                if (g != null) {
                                    bfVar.X = pm.X2(rf6.a0("StopLiveLocationAlertToGroupText", null, 2131744254, g.title));
                                } else if (h != null) {
                                    bfVar.X = pm.X2(rf6.a0("StopLiveLocationAlertToUserText", null, 2131744252, iif.k(h, true)));
                                } else {
                                    bfVar.X = rf6.M0(2131754073, null);
                                }
                            }
                            alertDialog$Builder.j(rf6.M0(2131744259, null), new rr4(fragmentContextView));
                            alertDialog$Builder.g(rf6.M0(2131752532, null), null);
                            alertDialog$Builder.o();
                            TextView textView = (TextView) bfVar.d(-1);
                            if (textView != null) {
                                bwe.X(textView, ave.k7, wueVar2);
                                break;
                            }
                        } else {
                            MediaController.x().l(true, true, false, false);
                            break;
                        }
                        break;
                    case 1:
                        float[] fArr2 = FragmentContextView.Z0;
                        lz1 lz1Var2 = fragmentContextView.n;
                        wue wueVar3 = fragmentContextView.t0;
                        e eVar2 = fragmentContextView.h;
                        int i4 = fragmentContextView.a0;
                        if (i4 == 6) {
                            id6 id6Var = id6.Q;
                            if (id6Var != null) {
                                long j2 = id6Var.b;
                                int i5 = id6Var.e;
                                if (i5 != zhf.w0) {
                                    LaunchActivity launchActivity = LaunchActivity.N1;
                                    if (launchActivity != null) {
                                        launchActivity.P0(i5);
                                    }
                                }
                                e T = LaunchActivity.T();
                                if (T != null && (t = gg7.w1(i5).S1().t(id6Var.c, j2)) != null) {
                                    t.dialogId = j2;
                                    T.getOrCreateStoryViewer(i5).E(i5, fragmentContextView.getContext(), t, null);
                                    break;
                                }
                            }
                        } else if (i4 == 0) {
                            z77 z77Var = MediaController.x().y0;
                            if (eVar2 != null && z77Var != null) {
                                if (z77Var.W3()) {
                                    Activity X = pm.X(fragmentContextView.getContext());
                                    if (X instanceof LaunchActivity) {
                                        new e40(X, wueVar3).show();
                                        break;
                                    } else if (pm.G1(LaunchActivity.N1)) {
                                        new e40(LaunchActivity.N1, wueVar3).show();
                                        break;
                                    }
                                } else if (z77.E0(z77Var.k) == (lz1Var2 != null ? lz1Var2.a() : 0L)) {
                                    fragmentContextView.n.k(z77Var.j1(), 0, false, 0, true, 0);
                                    break;
                                } else {
                                    long E0 = z77.E0(z77Var.k);
                                    Bundle bundle = new Bundle();
                                    if (nth.B(E0)) {
                                        bundle.putInt("enc_id", (int) (E0 & 4294967295L));
                                    } else if (nth.D(E0)) {
                                        bundle.putLong("user_id", E0);
                                    } else {
                                        bundle.putLong("chat_id", -E0);
                                    }
                                    bundle.putInt("message_id", z77Var.j1());
                                    eVar2.presentFragment(new wu1(bundle), eVar2 instanceof wu1);
                                    break;
                                }
                            }
                        } else if (i4 == 1) {
                            fragmentContextView.getContext().startActivity(new Intent(fragmentContextView.getContext(), (Class<?>) LaunchActivity.class).setAction("voip"));
                            break;
                        } else if (i4 == 2) {
                            int i6 = zhf.w0;
                            if (lz1Var2 != null) {
                                j = lz1Var2.a();
                                i3 = eVar2.getCurrentAccount();
                            } else {
                                if (ih6.g() == 1) {
                                    for (int i7 = 0; i7 < 4; i7++) {
                                        if (!ih6.f(i7).M.isEmpty()) {
                                            hh6 hh6Var = (hh6) ih6.f(i7).M.get(0);
                                            j = hh6Var.a;
                                            i3 = hh6Var.h.K1;
                                        }
                                    }
                                }
                                i3 = i6;
                                j = 0;
                            }
                            if (j != 0) {
                                fragmentContextView.k(ih6.f(i3).h(j));
                                break;
                            } else {
                                eVar2.showDialog(new sma(fragmentContextView.getContext(), new rr4(fragmentContextView), wueVar3));
                                break;
                            }
                        } else if (i4 != 3) {
                            if (i4 != 4) {
                                if (i4 == 5) {
                                    wu1 wu1Var = (wu1) eVar2;
                                    if (eVar2.getSendMessagesHelper().A(wu1Var.a()) != null) {
                                        ks5 ks5Var = new ks5(fragmentContextView.getContext(), null, wu1Var, wueVar3);
                                        ks5Var.J0 = new n1(fragmentContextView, (byte) 22);
                                        eVar2.showDialog(ks5Var);
                                        fragmentContextView.c(false);
                                        break;
                                    }
                                }
                            } else if (eVar2.getParentActivity() != null && (groupCall = lz1Var2.getGroupCall()) != null) {
                                iqb O0 = eVar2.getMessagesController().O0(Long.valueOf(groupCall.c));
                                tyb tybVar = groupCall.b;
                                if (tybVar != null && !tybVar.rtmp_stream) {
                                    z = true;
                                }
                                pei.l(O0, null, false, Boolean.valueOf(z), eVar2.getParentActivity(), eVar2, eVar2.getAccountInstance());
                                break;
                            }
                        } else if (VoIPService.getSharedInstance() != null && (fragmentContextView.getContext() instanceof LaunchActivity)) {
                            rd5.O0((LaunchActivity) fragmentContextView.getContext(), l5.a(VoIPService.getSharedInstance().getAccount()), null, null, false, null);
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
                                l5.a(sharedInstance.getAccount());
                                ed2 ed2Var = sharedInstance.groupCall;
                                iqb chat = sharedInstance.getChat();
                                xyb xybVar = (xyb) ed2Var.d.f(sharedInstance.getSelfId());
                                if (xybVar != null && !xybVar.can_self_unmute && xybVar.muted && !gd2.w(14, chat)) {
                                }
                            }
                            boolean z2 = !sharedInstance.isMicMute();
                            fragmentContextView.S = z2;
                            sharedInstance.setMicMute(z2, false, true);
                            if (fragmentContextView.H.L(fragmentContextView.S ? 15 : 29)) {
                                boolean z3 = fragmentContextView.S;
                                a79 a79Var = fragmentContextView.H;
                                if (z3) {
                                    a79Var.I(0);
                                } else {
                                    a79Var.I(14);
                                }
                            }
                            fragmentContextView.y.d();
                            ave.E0().c(true);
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
        d79 d79Var = new d79(context);
        this.x = d79Var;
        d79Var.setScaleType(scaleType);
        this.x.setAutoRepeat(true);
        this.x.f(R.raw.import_progress, 30, 30, null);
        bwe.B(this.x, ave.I(pm.M(22.0f), ave.u0(i2, wueVar)), bwe.M(i2), wueVar);
        addView(this.x, g2i.d(22, 22.0f, 51, 7.0f, 7.0f, 0.0f, 0.0f));
        final byte b3 = 0;
        xr4 xr4Var = new xr4(this, context, context, b3);
        this.d = xr4Var;
        addView(xr4Var, g2i.d(-1, 36.0f, 51, 35.0f, 0.0f, 36.0f, 0.0f));
        xr4 xr4Var2 = new xr4(this, context, context, b);
        this.e = xr4Var2;
        addView(xr4Var2, g2i.d(-1, 36.0f, 51, 35.0f, 10.0f, 36.0f, 0.0f));
        gf1 gf1Var = new gf1();
        this.R = gf1Var;
        gf1Var.g = 1.0f;
        gf1Var.j = false;
        final byte b4 = 3;
        ky0 ky0Var = new ky0((byte) 3, context, this);
        this.P = ky0Var;
        ky0Var.setText(rf6.M0(2131742850, null));
        bwe.X(this.P, ave.Bi, wueVar);
        ky0 ky0Var2 = this.P;
        int M = pm.M(16.0f);
        int i3 = ave.xi;
        int u0 = ave.u0(i3, wueVar);
        int i4 = ave.zi;
        int u02 = ave.u0(i4, wueVar);
        bwe.R(ky0Var2, ave.h0(M, M, M, M, u0, u02, u02), bwe.M(i3), bwe.M(i4), wueVar);
        this.P.setTextSize(1, 14.0f);
        this.P.setTypeface(pm.o());
        this.P.setGravity(17);
        this.P.setPadding(pm.M(14.0f), 0, pm.M(14.0f), 0);
        addView(this.P, g2i.d(-2, 28.0f, 53, 0.0f, 10.0f, 14.0f, 0.0f));
        this.P.setOnClickListener(new View.OnClickListener(this) { // from class: sr4
            public final /* synthetic */ FragmentContextView b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ed2 groupCall;
                int i32;
                long j;
                e0d t;
                byte b32 = b4;
                boolean z = false;
                FragmentContextView fragmentContextView = this.b;
                switch (b32) {
                    case 0:
                        float[] fArr = FragmentContextView.Z0;
                        lz1 lz1Var = fragmentContextView.n;
                        wue wueVar2 = fragmentContextView.t0;
                        e eVar = fragmentContextView.h;
                        if (fragmentContextView.a0 == 2) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wueVar2, eVar.getParentActivity());
                            String M0 = rf6.M0(2131744253, null);
                            bf bfVar = alertDialog$Builder.a;
                            bfVar.V = M0;
                            if (eVar instanceof jl3) {
                                bfVar.X = rf6.M0(2131744255, null);
                            } else {
                                iqb g = lz1Var.g();
                                s8d h = lz1Var.h();
                                if (g != null) {
                                    bfVar.X = pm.X2(rf6.a0("StopLiveLocationAlertToGroupText", null, 2131744254, g.title));
                                } else if (h != null) {
                                    bfVar.X = pm.X2(rf6.a0("StopLiveLocationAlertToUserText", null, 2131744252, iif.k(h, true)));
                                } else {
                                    bfVar.X = rf6.M0(2131754073, null);
                                }
                            }
                            alertDialog$Builder.j(rf6.M0(2131744259, null), new rr4(fragmentContextView));
                            alertDialog$Builder.g(rf6.M0(2131752532, null), null);
                            alertDialog$Builder.o();
                            TextView textView = (TextView) bfVar.d(-1);
                            if (textView != null) {
                                bwe.X(textView, ave.k7, wueVar2);
                                break;
                            }
                        } else {
                            MediaController.x().l(true, true, false, false);
                            break;
                        }
                        break;
                    case 1:
                        float[] fArr2 = FragmentContextView.Z0;
                        lz1 lz1Var2 = fragmentContextView.n;
                        wue wueVar3 = fragmentContextView.t0;
                        e eVar2 = fragmentContextView.h;
                        int i42 = fragmentContextView.a0;
                        if (i42 == 6) {
                            id6 id6Var = id6.Q;
                            if (id6Var != null) {
                                long j2 = id6Var.b;
                                int i5 = id6Var.e;
                                if (i5 != zhf.w0) {
                                    LaunchActivity launchActivity = LaunchActivity.N1;
                                    if (launchActivity != null) {
                                        launchActivity.P0(i5);
                                    }
                                }
                                e T = LaunchActivity.T();
                                if (T != null && (t = gg7.w1(i5).S1().t(id6Var.c, j2)) != null) {
                                    t.dialogId = j2;
                                    T.getOrCreateStoryViewer(i5).E(i5, fragmentContextView.getContext(), t, null);
                                    break;
                                }
                            }
                        } else if (i42 == 0) {
                            z77 z77Var = MediaController.x().y0;
                            if (eVar2 != null && z77Var != null) {
                                if (z77Var.W3()) {
                                    Activity X = pm.X(fragmentContextView.getContext());
                                    if (X instanceof LaunchActivity) {
                                        new e40(X, wueVar3).show();
                                        break;
                                    } else if (pm.G1(LaunchActivity.N1)) {
                                        new e40(LaunchActivity.N1, wueVar3).show();
                                        break;
                                    }
                                } else if (z77.E0(z77Var.k) == (lz1Var2 != null ? lz1Var2.a() : 0L)) {
                                    fragmentContextView.n.k(z77Var.j1(), 0, false, 0, true, 0);
                                    break;
                                } else {
                                    long E0 = z77.E0(z77Var.k);
                                    Bundle bundle = new Bundle();
                                    if (nth.B(E0)) {
                                        bundle.putInt("enc_id", (int) (E0 & 4294967295L));
                                    } else if (nth.D(E0)) {
                                        bundle.putLong("user_id", E0);
                                    } else {
                                        bundle.putLong("chat_id", -E0);
                                    }
                                    bundle.putInt("message_id", z77Var.j1());
                                    eVar2.presentFragment(new wu1(bundle), eVar2 instanceof wu1);
                                    break;
                                }
                            }
                        } else if (i42 == 1) {
                            fragmentContextView.getContext().startActivity(new Intent(fragmentContextView.getContext(), (Class<?>) LaunchActivity.class).setAction("voip"));
                            break;
                        } else if (i42 == 2) {
                            int i6 = zhf.w0;
                            if (lz1Var2 != null) {
                                j = lz1Var2.a();
                                i32 = eVar2.getCurrentAccount();
                            } else {
                                if (ih6.g() == 1) {
                                    for (int i7 = 0; i7 < 4; i7++) {
                                        if (!ih6.f(i7).M.isEmpty()) {
                                            hh6 hh6Var = (hh6) ih6.f(i7).M.get(0);
                                            j = hh6Var.a;
                                            i32 = hh6Var.h.K1;
                                        }
                                    }
                                }
                                i32 = i6;
                                j = 0;
                            }
                            if (j != 0) {
                                fragmentContextView.k(ih6.f(i32).h(j));
                                break;
                            } else {
                                eVar2.showDialog(new sma(fragmentContextView.getContext(), new rr4(fragmentContextView), wueVar3));
                                break;
                            }
                        } else if (i42 != 3) {
                            if (i42 != 4) {
                                if (i42 == 5) {
                                    wu1 wu1Var = (wu1) eVar2;
                                    if (eVar2.getSendMessagesHelper().A(wu1Var.a()) != null) {
                                        ks5 ks5Var = new ks5(fragmentContextView.getContext(), null, wu1Var, wueVar3);
                                        ks5Var.J0 = new n1(fragmentContextView, (byte) 22);
                                        eVar2.showDialog(ks5Var);
                                        fragmentContextView.c(false);
                                        break;
                                    }
                                }
                            } else if (eVar2.getParentActivity() != null && (groupCall = lz1Var2.getGroupCall()) != null) {
                                iqb O0 = eVar2.getMessagesController().O0(Long.valueOf(groupCall.c));
                                tyb tybVar = groupCall.b;
                                if (tybVar != null && !tybVar.rtmp_stream) {
                                    z = true;
                                }
                                pei.l(O0, null, false, Boolean.valueOf(z), eVar2.getParentActivity(), eVar2, eVar2.getAccountInstance());
                                break;
                            }
                        } else if (VoIPService.getSharedInstance() != null && (fragmentContextView.getContext() instanceof LaunchActivity)) {
                            rd5.O0((LaunchActivity) fragmentContextView.getContext(), l5.a(VoIPService.getSharedInstance().getAccount()), null, null, false, null);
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
                                l5.a(sharedInstance.getAccount());
                                ed2 ed2Var = sharedInstance.groupCall;
                                iqb chat = sharedInstance.getChat();
                                xyb xybVar = (xyb) ed2Var.d.f(sharedInstance.getSelfId());
                                if (xybVar != null && !xybVar.can_self_unmute && xybVar.muted && !gd2.w(14, chat)) {
                                }
                            }
                            boolean z2 = !sharedInstance.isMicMute();
                            fragmentContextView.S = z2;
                            sharedInstance.setMicMute(z2, false, true);
                            if (fragmentContextView.H.L(fragmentContextView.S ? 15 : 29)) {
                                boolean z3 = fragmentContextView.S;
                                a79 a79Var = fragmentContextView.H;
                                if (z3) {
                                    a79Var.I(0);
                                } else {
                                    a79Var.I(14);
                                }
                            }
                            fragmentContextView.y.d();
                            ave.E0().c(true);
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
        int i5 = ave.r7;
        bwe.s(imageView5, i5, wueVar, mode);
        this.N.addView(this.O, g2i.e(20, 20, 17));
        this.N.setBackground(ave.d0(ave.u0(i5, wueVar) & 436207615, 1, pm.M(14.0f)));
        this.N.setContentDescription(rf6.M0(2131743262, null));
        this.N.setOnClickListener(new u20((byte) 7));
        this.N.setVisibility(8);
        addView(this.N, g2i.d(36, 36.0f, 53, 0.0f, 0.0f, 36.0f, 0.0f));
        if (!this.r0) {
            h();
        }
        de0 de0Var = new de0(context, false);
        this.e0 = de0Var;
        de0Var.setAvatarsTextSize(pm.M(21.0f));
        this.e0.setDelegate(new ur4(this, (byte) 1));
        this.e0.setVisibility(8);
        addView(this.e0, g2i.e(ws7.s1, 36, 51));
        this.H = new a79(R.raw.voice_muted, pm.M(16.0f), pm.M(20.0f), true, null);
        zr4 zr4Var = new zr4(this, context);
        this.y = zr4Var;
        bwe.s(zr4Var, ave.u7, wueVar, PorterDuff.Mode.SRC_IN);
        this.y.setBackground(ave.d0(ave.u0(i5, wueVar) & 436207615, 1, pm.M(14.0f)));
        this.y.setAnimation(this.H);
        this.y.setScaleType(scaleType);
        this.y.setVisibility(8);
        addView(this.y, g2i.d(36, 36.0f, 53, 0.0f, 0.0f, 2.0f, 0.0f));
        final byte b5 = 4;
        this.y.setOnClickListener(new View.OnClickListener(this) { // from class: sr4
            public final /* synthetic */ FragmentContextView b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ed2 groupCall;
                int i32;
                long j;
                e0d t;
                byte b32 = b5;
                boolean z = false;
                FragmentContextView fragmentContextView = this.b;
                switch (b32) {
                    case 0:
                        float[] fArr = FragmentContextView.Z0;
                        lz1 lz1Var = fragmentContextView.n;
                        wue wueVar2 = fragmentContextView.t0;
                        e eVar = fragmentContextView.h;
                        if (fragmentContextView.a0 == 2) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wueVar2, eVar.getParentActivity());
                            String M0 = rf6.M0(2131744253, null);
                            bf bfVar = alertDialog$Builder.a;
                            bfVar.V = M0;
                            if (eVar instanceof jl3) {
                                bfVar.X = rf6.M0(2131744255, null);
                            } else {
                                iqb g = lz1Var.g();
                                s8d h = lz1Var.h();
                                if (g != null) {
                                    bfVar.X = pm.X2(rf6.a0("StopLiveLocationAlertToGroupText", null, 2131744254, g.title));
                                } else if (h != null) {
                                    bfVar.X = pm.X2(rf6.a0("StopLiveLocationAlertToUserText", null, 2131744252, iif.k(h, true)));
                                } else {
                                    bfVar.X = rf6.M0(2131754073, null);
                                }
                            }
                            alertDialog$Builder.j(rf6.M0(2131744259, null), new rr4(fragmentContextView));
                            alertDialog$Builder.g(rf6.M0(2131752532, null), null);
                            alertDialog$Builder.o();
                            TextView textView = (TextView) bfVar.d(-1);
                            if (textView != null) {
                                bwe.X(textView, ave.k7, wueVar2);
                                break;
                            }
                        } else {
                            MediaController.x().l(true, true, false, false);
                            break;
                        }
                        break;
                    case 1:
                        float[] fArr2 = FragmentContextView.Z0;
                        lz1 lz1Var2 = fragmentContextView.n;
                        wue wueVar3 = fragmentContextView.t0;
                        e eVar2 = fragmentContextView.h;
                        int i42 = fragmentContextView.a0;
                        if (i42 == 6) {
                            id6 id6Var = id6.Q;
                            if (id6Var != null) {
                                long j2 = id6Var.b;
                                int i52 = id6Var.e;
                                if (i52 != zhf.w0) {
                                    LaunchActivity launchActivity = LaunchActivity.N1;
                                    if (launchActivity != null) {
                                        launchActivity.P0(i52);
                                    }
                                }
                                e T = LaunchActivity.T();
                                if (T != null && (t = gg7.w1(i52).S1().t(id6Var.c, j2)) != null) {
                                    t.dialogId = j2;
                                    T.getOrCreateStoryViewer(i52).E(i52, fragmentContextView.getContext(), t, null);
                                    break;
                                }
                            }
                        } else if (i42 == 0) {
                            z77 z77Var = MediaController.x().y0;
                            if (eVar2 != null && z77Var != null) {
                                if (z77Var.W3()) {
                                    Activity X = pm.X(fragmentContextView.getContext());
                                    if (X instanceof LaunchActivity) {
                                        new e40(X, wueVar3).show();
                                        break;
                                    } else if (pm.G1(LaunchActivity.N1)) {
                                        new e40(LaunchActivity.N1, wueVar3).show();
                                        break;
                                    }
                                } else if (z77.E0(z77Var.k) == (lz1Var2 != null ? lz1Var2.a() : 0L)) {
                                    fragmentContextView.n.k(z77Var.j1(), 0, false, 0, true, 0);
                                    break;
                                } else {
                                    long E0 = z77.E0(z77Var.k);
                                    Bundle bundle = new Bundle();
                                    if (nth.B(E0)) {
                                        bundle.putInt("enc_id", (int) (E0 & 4294967295L));
                                    } else if (nth.D(E0)) {
                                        bundle.putLong("user_id", E0);
                                    } else {
                                        bundle.putLong("chat_id", -E0);
                                    }
                                    bundle.putInt("message_id", z77Var.j1());
                                    eVar2.presentFragment(new wu1(bundle), eVar2 instanceof wu1);
                                    break;
                                }
                            }
                        } else if (i42 == 1) {
                            fragmentContextView.getContext().startActivity(new Intent(fragmentContextView.getContext(), (Class<?>) LaunchActivity.class).setAction("voip"));
                            break;
                        } else if (i42 == 2) {
                            int i6 = zhf.w0;
                            if (lz1Var2 != null) {
                                j = lz1Var2.a();
                                i32 = eVar2.getCurrentAccount();
                            } else {
                                if (ih6.g() == 1) {
                                    for (int i7 = 0; i7 < 4; i7++) {
                                        if (!ih6.f(i7).M.isEmpty()) {
                                            hh6 hh6Var = (hh6) ih6.f(i7).M.get(0);
                                            j = hh6Var.a;
                                            i32 = hh6Var.h.K1;
                                        }
                                    }
                                }
                                i32 = i6;
                                j = 0;
                            }
                            if (j != 0) {
                                fragmentContextView.k(ih6.f(i32).h(j));
                                break;
                            } else {
                                eVar2.showDialog(new sma(fragmentContextView.getContext(), new rr4(fragmentContextView), wueVar3));
                                break;
                            }
                        } else if (i42 != 3) {
                            if (i42 != 4) {
                                if (i42 == 5) {
                                    wu1 wu1Var = (wu1) eVar2;
                                    if (eVar2.getSendMessagesHelper().A(wu1Var.a()) != null) {
                                        ks5 ks5Var = new ks5(fragmentContextView.getContext(), null, wu1Var, wueVar3);
                                        ks5Var.J0 = new n1(fragmentContextView, (byte) 22);
                                        eVar2.showDialog(ks5Var);
                                        fragmentContextView.c(false);
                                        break;
                                    }
                                }
                            } else if (eVar2.getParentActivity() != null && (groupCall = lz1Var2.getGroupCall()) != null) {
                                iqb O0 = eVar2.getMessagesController().O0(Long.valueOf(groupCall.c));
                                tyb tybVar = groupCall.b;
                                if (tybVar != null && !tybVar.rtmp_stream) {
                                    z = true;
                                }
                                pei.l(O0, null, false, Boolean.valueOf(z), eVar2.getParentActivity(), eVar2, eVar2.getAccountInstance());
                                break;
                            }
                        } else if (VoIPService.getSharedInstance() != null && (fragmentContextView.getContext() instanceof LaunchActivity)) {
                            rd5.O0((LaunchActivity) fragmentContextView.getContext(), l5.a(VoIPService.getSharedInstance().getAccount()), null, null, false, null);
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
                                l5.a(sharedInstance.getAccount());
                                ed2 ed2Var = sharedInstance.groupCall;
                                iqb chat = sharedInstance.getChat();
                                xyb xybVar = (xyb) ed2Var.d.f(sharedInstance.getSelfId());
                                if (xybVar != null && !xybVar.can_self_unmute && xybVar.muted && !gd2.w(14, chat)) {
                                }
                            }
                            boolean z2 = !sharedInstance.isMicMute();
                            fragmentContextView.S = z2;
                            sharedInstance.setMicMute(z2, false, true);
                            if (fragmentContextView.H.L(fragmentContextView.S ? 15 : 29)) {
                                boolean z3 = fragmentContextView.S;
                                a79 a79Var = fragmentContextView.H;
                                if (z3) {
                                    a79Var.I(0);
                                } else {
                                    a79Var.I(14);
                                }
                            }
                            fragmentContextView.y.d();
                            ave.E0().c(true);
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
        bwe.s(this.I, i5, wueVar, mode);
        this.I.setBackground(ave.d0(ave.u0(i5, wueVar) & 436207615, 1, pm.M(14.0f)));
        this.I.setScaleType(scaleType);
        addView(this.I, g2i.d(36, 36.0f, 53, 0.0f, 0.0f, 4.0f, 0.0f));
        this.I.setOnClickListener(new View.OnClickListener(this) { // from class: sr4
            public final /* synthetic */ FragmentContextView b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ed2 groupCall;
                int i32;
                long j;
                e0d t;
                byte b32 = b3;
                boolean z = false;
                FragmentContextView fragmentContextView = this.b;
                switch (b32) {
                    case 0:
                        float[] fArr = FragmentContextView.Z0;
                        lz1 lz1Var = fragmentContextView.n;
                        wue wueVar2 = fragmentContextView.t0;
                        e eVar = fragmentContextView.h;
                        if (fragmentContextView.a0 == 2) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wueVar2, eVar.getParentActivity());
                            String M0 = rf6.M0(2131744253, null);
                            bf bfVar = alertDialog$Builder.a;
                            bfVar.V = M0;
                            if (eVar instanceof jl3) {
                                bfVar.X = rf6.M0(2131744255, null);
                            } else {
                                iqb g = lz1Var.g();
                                s8d h = lz1Var.h();
                                if (g != null) {
                                    bfVar.X = pm.X2(rf6.a0("StopLiveLocationAlertToGroupText", null, 2131744254, g.title));
                                } else if (h != null) {
                                    bfVar.X = pm.X2(rf6.a0("StopLiveLocationAlertToUserText", null, 2131744252, iif.k(h, true)));
                                } else {
                                    bfVar.X = rf6.M0(2131754073, null);
                                }
                            }
                            alertDialog$Builder.j(rf6.M0(2131744259, null), new rr4(fragmentContextView));
                            alertDialog$Builder.g(rf6.M0(2131752532, null), null);
                            alertDialog$Builder.o();
                            TextView textView = (TextView) bfVar.d(-1);
                            if (textView != null) {
                                bwe.X(textView, ave.k7, wueVar2);
                                break;
                            }
                        } else {
                            MediaController.x().l(true, true, false, false);
                            break;
                        }
                        break;
                    case 1:
                        float[] fArr2 = FragmentContextView.Z0;
                        lz1 lz1Var2 = fragmentContextView.n;
                        wue wueVar3 = fragmentContextView.t0;
                        e eVar2 = fragmentContextView.h;
                        int i42 = fragmentContextView.a0;
                        if (i42 == 6) {
                            id6 id6Var = id6.Q;
                            if (id6Var != null) {
                                long j2 = id6Var.b;
                                int i52 = id6Var.e;
                                if (i52 != zhf.w0) {
                                    LaunchActivity launchActivity = LaunchActivity.N1;
                                    if (launchActivity != null) {
                                        launchActivity.P0(i52);
                                    }
                                }
                                e T = LaunchActivity.T();
                                if (T != null && (t = gg7.w1(i52).S1().t(id6Var.c, j2)) != null) {
                                    t.dialogId = j2;
                                    T.getOrCreateStoryViewer(i52).E(i52, fragmentContextView.getContext(), t, null);
                                    break;
                                }
                            }
                        } else if (i42 == 0) {
                            z77 z77Var = MediaController.x().y0;
                            if (eVar2 != null && z77Var != null) {
                                if (z77Var.W3()) {
                                    Activity X = pm.X(fragmentContextView.getContext());
                                    if (X instanceof LaunchActivity) {
                                        new e40(X, wueVar3).show();
                                        break;
                                    } else if (pm.G1(LaunchActivity.N1)) {
                                        new e40(LaunchActivity.N1, wueVar3).show();
                                        break;
                                    }
                                } else if (z77.E0(z77Var.k) == (lz1Var2 != null ? lz1Var2.a() : 0L)) {
                                    fragmentContextView.n.k(z77Var.j1(), 0, false, 0, true, 0);
                                    break;
                                } else {
                                    long E0 = z77.E0(z77Var.k);
                                    Bundle bundle = new Bundle();
                                    if (nth.B(E0)) {
                                        bundle.putInt("enc_id", (int) (E0 & 4294967295L));
                                    } else if (nth.D(E0)) {
                                        bundle.putLong("user_id", E0);
                                    } else {
                                        bundle.putLong("chat_id", -E0);
                                    }
                                    bundle.putInt("message_id", z77Var.j1());
                                    eVar2.presentFragment(new wu1(bundle), eVar2 instanceof wu1);
                                    break;
                                }
                            }
                        } else if (i42 == 1) {
                            fragmentContextView.getContext().startActivity(new Intent(fragmentContextView.getContext(), (Class<?>) LaunchActivity.class).setAction("voip"));
                            break;
                        } else if (i42 == 2) {
                            int i6 = zhf.w0;
                            if (lz1Var2 != null) {
                                j = lz1Var2.a();
                                i32 = eVar2.getCurrentAccount();
                            } else {
                                if (ih6.g() == 1) {
                                    for (int i7 = 0; i7 < 4; i7++) {
                                        if (!ih6.f(i7).M.isEmpty()) {
                                            hh6 hh6Var = (hh6) ih6.f(i7).M.get(0);
                                            j = hh6Var.a;
                                            i32 = hh6Var.h.K1;
                                        }
                                    }
                                }
                                i32 = i6;
                                j = 0;
                            }
                            if (j != 0) {
                                fragmentContextView.k(ih6.f(i32).h(j));
                                break;
                            } else {
                                eVar2.showDialog(new sma(fragmentContextView.getContext(), new rr4(fragmentContextView), wueVar3));
                                break;
                            }
                        } else if (i42 != 3) {
                            if (i42 != 4) {
                                if (i42 == 5) {
                                    wu1 wu1Var = (wu1) eVar2;
                                    if (eVar2.getSendMessagesHelper().A(wu1Var.a()) != null) {
                                        ks5 ks5Var = new ks5(fragmentContextView.getContext(), null, wu1Var, wueVar3);
                                        ks5Var.J0 = new n1(fragmentContextView, (byte) 22);
                                        eVar2.showDialog(ks5Var);
                                        fragmentContextView.c(false);
                                        break;
                                    }
                                }
                            } else if (eVar2.getParentActivity() != null && (groupCall = lz1Var2.getGroupCall()) != null) {
                                iqb O0 = eVar2.getMessagesController().O0(Long.valueOf(groupCall.c));
                                tyb tybVar = groupCall.b;
                                if (tybVar != null && !tybVar.rtmp_stream) {
                                    z = true;
                                }
                                pei.l(O0, null, false, Boolean.valueOf(z), eVar2.getParentActivity(), eVar2, eVar2.getAccountInstance());
                                break;
                            }
                        } else if (VoIPService.getSharedInstance() != null && (fragmentContextView.getContext() instanceof LaunchActivity)) {
                            rd5.O0((LaunchActivity) fragmentContextView.getContext(), l5.a(VoIPService.getSharedInstance().getAccount()), null, null, false, null);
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
                                l5.a(sharedInstance.getAccount());
                                ed2 ed2Var = sharedInstance.groupCall;
                                iqb chat = sharedInstance.getChat();
                                xyb xybVar = (xyb) ed2Var.d.f(sharedInstance.getSelfId());
                                if (xybVar != null && !xybVar.can_self_unmute && xybVar.muted && !gd2.w(14, chat)) {
                                }
                            }
                            boolean z2 = !sharedInstance.isMicMute();
                            fragmentContextView.S = z2;
                            sharedInstance.setMicMute(z2, false, true);
                            if (fragmentContextView.H.L(fragmentContextView.S ? 15 : 29)) {
                                boolean z3 = fragmentContextView.S;
                                a79 a79Var = fragmentContextView.H;
                                if (z3) {
                                    a79Var.I(0);
                                } else {
                                    a79Var.I(14);
                                }
                            }
                            fragmentContextView.y.d();
                            ave.E0().c(true);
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
        c6 c6Var = new c6(getContext(), (byte) 16);
        this.s = c6Var;
        addView(c6Var, g2i.d(-1, -2.0f, 48, 96.0f, 3.0f, 96.0f, 0.0f));
        setOnClickListener(new View.OnClickListener(this) { // from class: sr4
            public final /* synthetic */ FragmentContextView b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ed2 groupCall;
                int i32;
                long j;
                e0d t;
                byte b32 = b;
                boolean z = false;
                FragmentContextView fragmentContextView = this.b;
                switch (b32) {
                    case 0:
                        float[] fArr = FragmentContextView.Z0;
                        lz1 lz1Var = fragmentContextView.n;
                        wue wueVar2 = fragmentContextView.t0;
                        e eVar = fragmentContextView.h;
                        if (fragmentContextView.a0 == 2) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wueVar2, eVar.getParentActivity());
                            String M0 = rf6.M0(2131744253, null);
                            bf bfVar = alertDialog$Builder.a;
                            bfVar.V = M0;
                            if (eVar instanceof jl3) {
                                bfVar.X = rf6.M0(2131744255, null);
                            } else {
                                iqb g = lz1Var.g();
                                s8d h = lz1Var.h();
                                if (g != null) {
                                    bfVar.X = pm.X2(rf6.a0("StopLiveLocationAlertToGroupText", null, 2131744254, g.title));
                                } else if (h != null) {
                                    bfVar.X = pm.X2(rf6.a0("StopLiveLocationAlertToUserText", null, 2131744252, iif.k(h, true)));
                                } else {
                                    bfVar.X = rf6.M0(2131754073, null);
                                }
                            }
                            alertDialog$Builder.j(rf6.M0(2131744259, null), new rr4(fragmentContextView));
                            alertDialog$Builder.g(rf6.M0(2131752532, null), null);
                            alertDialog$Builder.o();
                            TextView textView = (TextView) bfVar.d(-1);
                            if (textView != null) {
                                bwe.X(textView, ave.k7, wueVar2);
                                break;
                            }
                        } else {
                            MediaController.x().l(true, true, false, false);
                            break;
                        }
                        break;
                    case 1:
                        float[] fArr2 = FragmentContextView.Z0;
                        lz1 lz1Var2 = fragmentContextView.n;
                        wue wueVar3 = fragmentContextView.t0;
                        e eVar2 = fragmentContextView.h;
                        int i42 = fragmentContextView.a0;
                        if (i42 == 6) {
                            id6 id6Var = id6.Q;
                            if (id6Var != null) {
                                long j2 = id6Var.b;
                                int i52 = id6Var.e;
                                if (i52 != zhf.w0) {
                                    LaunchActivity launchActivity = LaunchActivity.N1;
                                    if (launchActivity != null) {
                                        launchActivity.P0(i52);
                                    }
                                }
                                e T = LaunchActivity.T();
                                if (T != null && (t = gg7.w1(i52).S1().t(id6Var.c, j2)) != null) {
                                    t.dialogId = j2;
                                    T.getOrCreateStoryViewer(i52).E(i52, fragmentContextView.getContext(), t, null);
                                    break;
                                }
                            }
                        } else if (i42 == 0) {
                            z77 z77Var = MediaController.x().y0;
                            if (eVar2 != null && z77Var != null) {
                                if (z77Var.W3()) {
                                    Activity X = pm.X(fragmentContextView.getContext());
                                    if (X instanceof LaunchActivity) {
                                        new e40(X, wueVar3).show();
                                        break;
                                    } else if (pm.G1(LaunchActivity.N1)) {
                                        new e40(LaunchActivity.N1, wueVar3).show();
                                        break;
                                    }
                                } else if (z77.E0(z77Var.k) == (lz1Var2 != null ? lz1Var2.a() : 0L)) {
                                    fragmentContextView.n.k(z77Var.j1(), 0, false, 0, true, 0);
                                    break;
                                } else {
                                    long E0 = z77.E0(z77Var.k);
                                    Bundle bundle = new Bundle();
                                    if (nth.B(E0)) {
                                        bundle.putInt("enc_id", (int) (E0 & 4294967295L));
                                    } else if (nth.D(E0)) {
                                        bundle.putLong("user_id", E0);
                                    } else {
                                        bundle.putLong("chat_id", -E0);
                                    }
                                    bundle.putInt("message_id", z77Var.j1());
                                    eVar2.presentFragment(new wu1(bundle), eVar2 instanceof wu1);
                                    break;
                                }
                            }
                        } else if (i42 == 1) {
                            fragmentContextView.getContext().startActivity(new Intent(fragmentContextView.getContext(), (Class<?>) LaunchActivity.class).setAction("voip"));
                            break;
                        } else if (i42 == 2) {
                            int i6 = zhf.w0;
                            if (lz1Var2 != null) {
                                j = lz1Var2.a();
                                i32 = eVar2.getCurrentAccount();
                            } else {
                                if (ih6.g() == 1) {
                                    for (int i7 = 0; i7 < 4; i7++) {
                                        if (!ih6.f(i7).M.isEmpty()) {
                                            hh6 hh6Var = (hh6) ih6.f(i7).M.get(0);
                                            j = hh6Var.a;
                                            i32 = hh6Var.h.K1;
                                        }
                                    }
                                }
                                i32 = i6;
                                j = 0;
                            }
                            if (j != 0) {
                                fragmentContextView.k(ih6.f(i32).h(j));
                                break;
                            } else {
                                eVar2.showDialog(new sma(fragmentContextView.getContext(), new rr4(fragmentContextView), wueVar3));
                                break;
                            }
                        } else if (i42 != 3) {
                            if (i42 != 4) {
                                if (i42 == 5) {
                                    wu1 wu1Var = (wu1) eVar2;
                                    if (eVar2.getSendMessagesHelper().A(wu1Var.a()) != null) {
                                        ks5 ks5Var = new ks5(fragmentContextView.getContext(), null, wu1Var, wueVar3);
                                        ks5Var.J0 = new n1(fragmentContextView, (byte) 22);
                                        eVar2.showDialog(ks5Var);
                                        fragmentContextView.c(false);
                                        break;
                                    }
                                }
                            } else if (eVar2.getParentActivity() != null && (groupCall = lz1Var2.getGroupCall()) != null) {
                                iqb O0 = eVar2.getMessagesController().O0(Long.valueOf(groupCall.c));
                                tyb tybVar = groupCall.b;
                                if (tybVar != null && !tybVar.rtmp_stream) {
                                    z = true;
                                }
                                pei.l(O0, null, false, Boolean.valueOf(z), eVar2.getParentActivity(), eVar2, eVar2.getAccountInstance());
                                break;
                            }
                        } else if (VoIPService.getSharedInstance() != null && (fragmentContextView.getContext() instanceof LaunchActivity)) {
                            rd5.O0((LaunchActivity) fragmentContextView.getContext(), l5.a(VoIPService.getSharedInstance().getAccount()), null, null, false, null);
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
                                l5.a(sharedInstance.getAccount());
                                ed2 ed2Var = sharedInstance.groupCall;
                                iqb chat = sharedInstance.getChat();
                                xyb xybVar = (xyb) ed2Var.d.f(sharedInstance.getSelfId());
                                if (xybVar != null && !xybVar.can_self_unmute && xybVar.muted && !gd2.w(14, chat)) {
                                }
                            }
                            boolean z2 = !sharedInstance.isMicMute();
                            fragmentContextView.S = z2;
                            sharedInstance.setMicMute(z2, false, true);
                            if (fragmentContextView.H.L(fragmentContextView.S ? 15 : 29)) {
                                boolean z3 = fragmentContextView.S;
                                a79 a79Var = fragmentContextView.H;
                                if (z3) {
                                    a79Var.I(0);
                                } else {
                                    a79Var.I(14);
                                }
                            }
                            fragmentContextView.y.d();
                            ave.E0().c(true);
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
        lz1 lz1Var = this.n;
        if (lz1Var != null) {
            if (this.W && ((i = this.a0) == 1 || i == 3)) {
                return;
            }
            b();
            org.telegram.ui.ActionBar.e eVar = this.h;
            zaa A = eVar.getSendMessagesHelper().A(lz1Var.a());
            View fragmentView = eVar.getFragmentView();
            if (!z && fragmentView != null && (fragmentView.getParent() == null || ((View) fragmentView.getParent()).getVisibility() != 0)) {
                z = true;
            }
            Dialog visibleDialog = eVar.getVisibleDialog();
            if ((j() || lz1Var.p() || ((visibleDialog instanceof ks5) && !((ks5) visibleDialog).L)) && A != null) {
                A = null;
            }
            ep epVar = this.x0;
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
                epVar.d();
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.f = animatorSet2;
                animatorSet2.playTogether(ObjectAnimator.ofFloat(this, "topPadding", 0.0f));
                this.f.setDuration(220L);
                this.f.setInterpolator(t43.f);
                this.f.addListener(new vr4(this, (byte) 3));
                this.f.start();
                return;
            }
            if (this.a0 != 5 && this.f != null && !z) {
                this.C0 = true;
                return;
            }
            r(5);
            if (z && this.V == 0.0f) {
                setTopPadding(pm.N(getStyleHeight()));
                bs4 bs4Var = this.s0;
                if (bs4Var != null) {
                    ((yia) bs4Var).b(true);
                    ((yia) this.s0).b(false);
                }
            }
            if (!this.W) {
                if (!z) {
                    AnimatorSet animatorSet3 = this.f;
                    if (animatorSet3 != null) {
                        animatorSet3.cancel();
                        this.f = null;
                    }
                    epVar.d();
                    this.f = new AnimatorSet();
                    bs4 bs4Var2 = this.s0;
                    if (bs4Var2 != null) {
                        ((yia) bs4Var2).b(true);
                    }
                    this.f.playTogether(ObjectAnimator.ofFloat(this, "topPadding", pm.N(getStyleHeight())));
                    this.f.setDuration(200L);
                    this.f.addListener(new vr4(this, (byte) 4));
                    this.f.start();
                }
                this.W = true;
                setVisibility(0);
            }
            int i3 = this.T;
            int i4 = A.l;
            if (i3 != i4) {
                this.T = i4;
                this.d.b(pm.X2(rf6.a0("ImportUploading", null, 2131748864, Integer.valueOf(i4))), false);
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
        boolean z2 = eVar instanceof jl3;
        boolean i = z2 ? ih6.g() != 0 : ih6.f(eVar.getCurrentAccount()).i(this.n.a());
        wr4 wr4Var = this.w0;
        if (!i) {
            this.v0 = -1;
            pm.r(wr4Var);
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
                this.f.addListener(new vr4(this, (byte) 11));
                this.f.start();
                return;
            }
            return;
        }
        b();
        r(2);
        this.b.setImageDrawable(new fia(getContext(), 1));
        if (z && this.V == 0.0f) {
            setTopPadding(pm.N(getStyleHeight()));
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
                animatorSet4.playTogether(ObjectAnimator.ofFloat(this, "topPadding", pm.N(getStyleHeight())));
                this.f.setDuration(200L);
                this.f.addListener(new vr4(this, (byte) 0));
                this.f.start();
            }
            this.W = true;
            setVisibility(0);
        }
        if (!z2) {
            wr4Var.run();
            f();
            return;
        }
        String M02 = rf6.M0(2131748476, null);
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < 4; i2++) {
            arrayList.addAll(ih6.f(i2).M);
        }
        if (arrayList.size() == 1) {
            hh6 hh6Var = (hh6) arrayList.get(0);
            long E0 = z77.E0(hh6Var.h.k);
            boolean D = nth.D(E0);
            z77 z77Var = hh6Var.h;
            if (D) {
                G = iif.k(gg7.w1(z77Var.K1).b2(Long.valueOf(E0)), true);
                M0 = rf6.M0(2131753918, null);
            } else {
                iqb O0 = gg7.w1(z77Var.K1).O0(Long.valueOf(-E0));
                G = O0 != null ? O0.title : "";
                M0 = rf6.M0(2131753917, null);
            }
        } else {
            G = rf6.G(arrayList.size(), "Chats", new Object[0]);
            M0 = rf6.M0(2131753916, null);
        }
        String format = String.format(M0, M02, G);
        int indexOf = format.indexOf(M02);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(format);
        int i3 = 0;
        while (i3 < 2) {
            xr4 xr4Var = this.d;
            TextView textView = i3 == 0 ? xr4Var.getTextView() : xr4Var.getNextTextView();
            if (textView != null) {
                textView.setEllipsize(TextUtils.TruncateAt.END);
            }
            i3++;
        }
        spannableStringBuilder.setSpan(new xef(pm.o(), ave.u0(ave.n7, this.t0)), indexOf, M02.length() + indexOf, 18);
        this.d.b(spannableStringBuilder, false);
    }

    @Override // ss7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        VoIPService sharedInstance;
        xyb xybVar;
        if (i == ws7.M4) {
            d(false);
            return;
        }
        if (i == ws7.H2) {
            e(false);
            return;
        }
        int i3 = ws7.O4;
        lz1 lz1Var = this.n;
        if (i == i3) {
            if (lz1Var != null) {
                if (lz1Var.a() == ((Long) objArr[0]).longValue()) {
                    f();
                    return;
                }
                return;
            }
            return;
        }
        if (i == ws7.j2 || i == ws7.i2 || i == ws7.h2 || i == ws7.E2) {
            int i4 = this.a0;
            if (i4 == 1 || i4 == 3 || i4 == 4) {
                a(false);
            }
            g(false);
            return;
        }
        int i5 = ws7.w2;
        if (i == i5 || i == ws7.x2 || i == ws7.G2) {
            a(false);
            if (this.a0 != 3 || (sharedInstance = VoIPService.getSharedInstance()) == null || sharedInstance.groupCall == null) {
                return;
            }
            if (i == i5) {
                sharedInstance.registerStateListener(this);
            }
            int callState = sharedInstance.getCallState();
            if (callState == 1 || callState == 2 || callState == 6 || callState == 5 || this.y == null || (xybVar = (xyb) sharedInstance.groupCall.d.f(sharedInstance.getSelfId())) == null || xybVar.can_self_unmute || !xybVar.muted || gd2.w(14, sharedInstance.getChat())) {
                return;
            }
            sharedInstance.setMicMute(true, false, false);
            long uptimeMillis = SystemClock.uptimeMillis();
            this.y.dispatchTouchEvent(MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0));
            return;
        }
        if (i == ws7.D2) {
            b();
            if (this.W && this.a0 == 4) {
                ed2 groupCall = lz1Var.getGroupCall();
                if (groupCall != null && this.e != null) {
                    if (groupCall.k()) {
                        this.e.b(rf6.W(4, groupCall.b.schedule_date, true), false);
                    } else {
                        tyb tybVar = groupCall.b;
                        int i6 = tybVar.participants_count;
                        xr4 xr4Var = this.e;
                        boolean z = tybVar.rtmp_stream;
                        if (i6 == 0) {
                            xr4Var.b(rf6.M0(z ? 2131742944 : 2131748220, null), false);
                        } else {
                            xr4Var.b(rf6.G(i6, z ? "ViewersWatching" : "Participants", new Object[0]), false);
                        }
                    }
                }
                o(true);
                return;
            }
            return;
        }
        if (i == ws7.x1) {
            int i7 = this.a0;
            if (i7 == 1 || i7 == 3 || i7 == 4) {
                a(false);
            }
            c(false);
            return;
        }
        if (i == ws7.S4) {
            q(true);
            return;
        }
        int i8 = ws7.W4;
        ec1 ec1Var = this.a;
        if (i == i8) {
            if (VoIPService.getSharedInstance() == null || VoIPService.getSharedInstance().isMicMute()) {
                this.Q0 = 0.0f;
            } else {
                this.Q0 = Math.min(8500.0f, ((Float) objArr[0]).floatValue() * 4000.0f) / 8500.0f;
            }
            if (VoIPService.getSharedInstance() != null) {
                ave.E0().a(Math.max(this.P0, this.Q0));
                ec1Var.f(Math.max(this.P0, this.Q0));
                return;
            }
            return;
        }
        if (i != ws7.X4) {
            if (i == ws7.g2 && this.a0 == 0) {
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
            ave.E0().a(Math.max(this.P0, this.Q0));
            ec1Var.f(Math.max(this.P0, this.Q0));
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
        cs4 cs4Var;
        z77 z77Var;
        if (this.r != null) {
            if (!this.U0 || getVisibility() == 0) {
                int i2 = this.a0;
                float f12 = 1.0f;
                if (i2 == 3 || i2 == 1) {
                    ave.E0().c(this.S0);
                    this.a.h(this.S0);
                    getStyleHeight();
                    Typeface typeface = pm.a;
                    r E0 = ave.E0();
                    float measuredWidth = getMeasuredWidth();
                    float measuredHeight = getMeasuredHeight();
                    Paint paint = E0.m;
                    int i3 = 0;
                    while (true) {
                        cs4[] cs4VarArr = E0.a;
                        if (i3 >= cs4VarArr.length) {
                            break;
                        }
                        cs4 cs4Var2 = cs4VarArr[i3];
                        int i4 = cs4Var2.i;
                        if (i4 == 0) {
                            if (cs4Var2.j != ave.v0(null, cs4Var2.m, false) || cs4Var2.k != ave.v0(null, cs4Var2.n, false)) {
                                cs4Var2.a();
                            }
                        } else if (i4 == 1) {
                            if (cs4Var2.j != ave.v0(null, cs4Var2.o, false) || cs4Var2.k != ave.v0(null, cs4Var2.p, false)) {
                                cs4Var2.a();
                            }
                        } else if (i4 == 3 && (cs4Var2.j != ave.v0(null, cs4Var2.q, false) || cs4Var2.k != ave.v0(null, cs4Var2.r, false))) {
                            cs4Var2.a();
                        }
                        i3++;
                    }
                    boolean z5 = E0.l.size() > 0;
                    if (0.0f <= measuredHeight) {
                        cs4 cs4Var3 = E0.b;
                        if (cs4Var3 != null && (cs4Var = E0.c) != null) {
                            int i5 = cs4Var.i;
                            int i6 = cs4Var3.i;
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
                                                cs4 cs4Var4 = E0.b;
                                                if (cs4Var4 == null) {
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
                                                    Matrix matrix = cs4Var4.h;
                                                    z3 = z2;
                                                    int i9 = cs4Var4.i;
                                                    if (i9 == 2) {
                                                        f5 = measuredWidth;
                                                        z4 = z;
                                                    } else {
                                                        float f26 = cs4Var4.e;
                                                        if (f26 == f24 || cs4Var4.f >= f26) {
                                                            SecureRandom secureRandom = Utilities.b;
                                                            f8 = f25;
                                                            cs4Var4.e = secureRandom.nextInt(700) + 500;
                                                            cs4Var4.f = f24;
                                                            if (cs4Var4.a == -1.0f) {
                                                                z4 = z;
                                                                if (i9 == 3) {
                                                                    f5 = measuredWidth;
                                                                    f9 = 100.0f;
                                                                    cs4Var4.a = zo6.e(secureRandom.nextInt(100), 0.05f, 100.0f, -0.3f);
                                                                    cs4Var4.b = zo6.e(secureRandom.nextInt(100), 0.05f, 100.0f, 0.7f);
                                                                } else {
                                                                    f5 = measuredWidth;
                                                                    f9 = 100.0f;
                                                                    if (i9 == 0) {
                                                                        cs4Var4.a = zo6.e(secureRandom.nextInt(100), 0.2f, 100.0f, -0.3f);
                                                                        cs4Var4.b = zo6.e(secureRandom.nextInt(100), 0.3f, 100.0f, 0.7f);
                                                                    } else {
                                                                        cs4Var4.a = c50.B(secureRandom.nextInt(100), 100.0f, 0.2f, 1.1f);
                                                                        cs4Var4.b = (secureRandom.nextInt(100) * 4.0f) / 100.0f;
                                                                    }
                                                                }
                                                            } else {
                                                                f5 = measuredWidth;
                                                                z4 = z;
                                                                f9 = 100.0f;
                                                            }
                                                            cs4Var4.c = cs4Var4.a;
                                                            cs4Var4.d = cs4Var4.b;
                                                            if (i9 == 3) {
                                                                cs4Var4.a = zo6.e(secureRandom.nextInt(100), 0.05f, f9, -0.3f);
                                                                cs4Var4.b = zo6.e(secureRandom.nextInt(100), 0.05f, f9, 0.7f);
                                                            } else if (i9 == 0) {
                                                                cs4Var4.a = zo6.e(secureRandom.nextInt(100), 0.2f, f9, -0.3f);
                                                                cs4Var4.b = zo6.e(secureRandom.nextInt(100), 0.3f, f9, 0.7f);
                                                            } else {
                                                                cs4Var4.a = c50.B(secureRandom.nextInt(100), f9, 0.2f, 1.1f);
                                                                cs4Var4.b = (secureRandom.nextInt(100) * 4.0f) / f9;
                                                            }
                                                        } else {
                                                            f8 = f25;
                                                            f5 = measuredWidth;
                                                            z4 = z;
                                                        }
                                                        float f27 = j;
                                                        float f28 = (f27 * 0.02f * f8) + (f27 * f3) + cs4Var4.f;
                                                        cs4Var4.f = f28;
                                                        float f29 = cs4Var4.e;
                                                        if (f28 > f29) {
                                                            cs4Var4.f = f29;
                                                            f28 = f29;
                                                        }
                                                        float interpolation = t43.g.getInterpolation(f28 / f29);
                                                        float f30 = i8;
                                                        float f31 = cs4Var4.c;
                                                        float f32 = ((((cs4Var4.a - f31) * interpolation) + f31) * f30) - 200.0f;
                                                        float f33 = cs4Var4.d;
                                                        float f34 = ((((cs4Var4.b - f33) * interpolation) + f33) * i7) - 200.0f;
                                                        float f35 = (f30 / 400.0f) * ((i9 == 0 || i9 == 3) ? 3.0f : 1.5f);
                                                        matrix.reset();
                                                        matrix.postTranslate(f32, f34);
                                                        matrix.postScale(f35, f35, f32 + 200.0f, f34 + 200.0f);
                                                        cs4Var4.g.setLocalMatrix(matrix);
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
                                                cs4 cs4Var5 = E0.c;
                                                if (cs4Var5 == null) {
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
                                                    cs4Var5.b(paint);
                                                    f3 = f12;
                                                    z3 = z2;
                                                    f5 = measuredWidth;
                                                    z4 = z;
                                                    f6 = 0.0f;
                                                }
                                            }
                                            if (i != 1) {
                                                paint.setAlpha(ws7.d4);
                                            } else if (z4) {
                                                paint.setAlpha(ws7.d4);
                                            } else {
                                                paint.setAlpha((int) (255.0f * f7));
                                            }
                                            if (i == 1 && z4) {
                                                E0.n.rewind();
                                                f10 = f2;
                                                float f36 = f6;
                                                float f37 = f5;
                                                E0.n.addCircle(f5 - pm.M(18.0f), vp1.x(measuredHeight, f10, 2.0f, f10), of4.g(f37, f36, 1.1f, f7), Path.Direction.CW);
                                                canvas.save();
                                                canvas.clipPath(E0.n);
                                                measuredWidth = f37;
                                                j2 = j;
                                                f11 = 0.0f;
                                                canvas.drawRoundRect(f36, f10, measuredWidth, measuredHeight, pm.M(18.0f), pm.M(18.0f), paint);
                                                canvas.restore();
                                            } else {
                                                j2 = j;
                                                f10 = f2;
                                                measuredWidth = f5;
                                                f11 = 0.0f;
                                                canvas.drawRoundRect(f6, f10, measuredWidth, measuredHeight, pm.M(18.0f), pm.M(18.0f), paint);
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
                if (this.a0 == 0 && (z77Var = MediaController.x().y0) != null) {
                    float f38 = -pm.O(f);
                    float V1 = pm.V1(f38, pm.O(f) + getMeasuredWidth(), z77Var.b0);
                    float measuredHeight2 = getMeasuredHeight();
                    float O = measuredHeight2 - pm.O(2.0f);
                    int u0 = ave.u0(ave.Ql, this.t0);
                    Paint paint2 = this.T0;
                    paint2.setColor(u0);
                    canvas.drawRoundRect(f38, O, V1, measuredHeight2, pm.O(f), pm.O(f), paint2);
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
        id6 id6Var = id6.Q;
        ep epVar = this.x0;
        if (id6Var != null) {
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
                epVar.d();
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.f = animatorSet2;
                animatorSet2.playTogether(ObjectAnimator.ofFloat(this, "topPadding", 0.0f));
                this.f.setDuration(220L);
                this.f.setInterpolator(t43.f);
                this.f.addListener(new vr4(this, (byte) 6));
                this.f.start();
                return;
            }
            r(6);
            if (this.W) {
                setTopPadding(pm.N(getStyleHeight()));
                setVisibility(0);
            } else {
                if (z) {
                    setTopPadding(pm.N(getStyleHeight()));
                    n();
                } else {
                    AnimatorSet animatorSet3 = this.f;
                    if (animatorSet3 != null) {
                        animatorSet3.cancel();
                        this.f = null;
                    }
                    this.f = new AnimatorSet();
                    this.y0.d();
                    this.f.playTogether(ObjectAnimator.ofFloat(this, "topPadding", pm.N(getStyleHeight())));
                    this.f.setDuration(220L);
                    this.f.setInterpolator(t43.f);
                    this.f.addListener(new vr4(this, (byte) 7));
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
                    epVar.d();
                    AnimatorSet animatorSet5 = new AnimatorSet();
                    this.f = animatorSet5;
                    animatorSet5.playTogether(ObjectAnimator.ofFloat(this, "topPadding", 0.0f));
                    this.f.setDuration(220L);
                    this.f.setInterpolator(t43.f);
                    this.f.addListener(new vr4(this, (byte) 5));
                    this.f.start();
                }
            } else if (z2 && this.a0 == -1) {
                this.W = false;
                setVisibility(8);
            }
        }
        id6 id6Var2 = id6.Q;
        if (id6Var2 == null || this.a0 != 6) {
            return;
        }
        xr4 xr4Var = this.d;
        tyb tybVar = id6Var2.s;
        xr4Var.setText(rf6.H(',', "LiveStoryTopPanelWatching", Math.max(1, tybVar != null ? tybVar.participants_count : 0)));
    }

    public final void f() {
        int i;
        s8d s8dVar;
        int i2;
        String format;
        lz1 lz1Var = this.n;
        if (lz1Var == null || this.d == null) {
            return;
        }
        b();
        long a = lz1Var.a();
        int currentAccount = this.h.getCurrentAccount();
        ArrayList arrayList = (ArrayList) ih6.f(currentAccount).c.f(a);
        byte b = 3;
        if (!this.u0) {
            ih6 f = ih6.f(currentAccount);
            bm6 bm6Var = f.K;
            if (bm6Var.h(a) < 0) {
                bm6Var.k(a, Boolean.TRUE);
                obe obeVar = new obe();
                obeVar.peer = f.getMessagesController().n1(a);
                obeVar.limit = 100;
                f.getConnectionsManager().sendRequest(obeVar, new hv2(f, a, b));
            }
            this.u0 = true;
        }
        if (arrayList != null) {
            long e = zhf.h(currentAccount).e();
            int currentTime = ConnectionsManager.getInstance(currentAccount).getCurrentTime();
            s8dVar = null;
            i2 = 0;
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                fac facVar = (fac) arrayList.get(i3);
                mfc mfcVar = facVar.media;
                if (mfcVar != null && facVar.date + mfcVar.period > currentTime) {
                    long G1 = z77.G1(facVar.from_id);
                    if (s8dVar == null && G1 != e) {
                        s8dVar = gg7.w1(currentAccount).b2(Long.valueOf(G1));
                    }
                    i2++;
                }
            }
            i = 0;
        } else {
            i = 0;
            s8dVar = null;
            i2 = 0;
        }
        if (this.v0 != i2) {
            this.v0 = i2;
            String M0 = rf6.M0(2131748476, null);
            if (i2 == 0) {
                format = M0;
            } else {
                int i4 = i2 - 1;
                if (!ih6.f(currentAccount).i(a)) {
                    int i5 = i;
                    if (i4 != 0) {
                        String k = iif.k(s8dVar, true);
                        String G = rf6.G(i4, "AndOther", new Object[i5]);
                        Object[] objArr = new Object[3];
                        objArr[i5] = M0;
                        objArr[1] = k;
                        objArr[2] = G;
                        format = String.format("%1$s - %2$s %3$s", objArr);
                    } else {
                        String k2 = iif.k(s8dVar, true);
                        Object[] objArr2 = new Object[2];
                        objArr2[i5] = M0;
                        objArr2[1] = k2;
                        format = String.format("%1$s - %2$s", objArr2);
                    }
                } else if (i4 == 0) {
                    String M02 = rf6.M0(2131752107, null);
                    Object[] objArr3 = new Object[2];
                    objArr3[i] = M0;
                    objArr3[1] = M02;
                    format = String.format("%1$s - %2$s", objArr3);
                } else if (i4 != 1 || s8dVar == null) {
                    String M03 = rf6.M0(2131752107, null);
                    int i6 = i;
                    String G2 = rf6.G(i4, "AndOther", new Object[i6]);
                    Object[] objArr4 = new Object[3];
                    objArr4[i6] = M0;
                    objArr4[1] = M03;
                    objArr4[2] = G2;
                    format = String.format("%1$s - %2$s %3$s", objArr4);
                } else {
                    Object[] objArr5 = new Object[1];
                    objArr5[i] = iif.k(s8dVar, true);
                    String a0 = rf6.a0("SharingYouAndOtherName", null, 2131744891, objArr5);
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
                xr4 xr4Var = this.d;
                TextView textView = i7 == 0 ? xr4Var.getTextView() : xr4Var.getNextTextView();
                if (textView != null) {
                    textView.setEllipsize(TextUtils.TruncateAt.END);
                }
                i7++;
            }
            if (indexOf >= 0) {
                spannableStringBuilder.setSpan(new xef(pm.o(), ave.u0(ave.n7, this.t0)), indexOf, M0.length() + indexOf, 18);
            }
            this.d.b(spannableStringBuilder, false);
        }
    }

    public final void g(boolean z) {
        lz1 lz1Var;
        SpannableStringBuilder spannableStringBuilder;
        if (this.W) {
            int i = this.a0;
            if (i == 1 || i == 3) {
                return;
            }
            if ((i == 4 || i == 5) && !j()) {
                return;
            }
        }
        z77 z77Var = MediaController.x().y0;
        View fragmentView = this.h.getFragmentView();
        boolean z2 = (z || fragmentView == null || (fragmentView.getParent() != null && ((View) fragmentView.getParent()).getVisibility() == 0)) ? z : true;
        boolean z3 = this.W;
        ep epVar = this.x0;
        if (z77Var == null || z77Var.j1() == 0 || z77.Z4(z77Var.k)) {
            this.U = null;
            boolean z4 = (!this.d0 || VoIPService.getSharedInstance() == null || VoIPService.getSharedInstance().isHangingUp() || VoIPService.getSharedInstance().getCallState() == 15 || we5.d()) ? false : true;
            if (!j() && !z4 && (lz1Var = this.n) != null && !we5.d()) {
                ed2 groupCall = lz1Var.getGroupCall();
                z4 = groupCall != null && groupCall.A();
            }
            if (z4) {
                a(false);
                return;
            }
            if (!this.W) {
                setVisibility(8);
                return;
            }
            t7 t7Var = this.J;
            if (t7Var != null && t7Var.z()) {
                this.J.V(null, null);
            }
            this.W = false;
            if (z2) {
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
            epVar.d();
            AnimatorSet animatorSet2 = new AnimatorSet();
            this.f = animatorSet2;
            animatorSet2.playTogether(ObjectAnimator.ofFloat(this, "topPadding", 0.0f));
            this.f.setDuration(200L);
            bs4 bs4Var = this.s0;
            if (bs4Var != null) {
                ((yia) bs4Var).b(true);
            }
            this.f.addListener(new vr4(this, (byte) 1));
            this.f.start();
            return;
        }
        b();
        int i2 = this.a0;
        if (i2 != 0 && this.f != null && !z2) {
            this.B0 = true;
            return;
        }
        r(0);
        if (z2 && this.V == 0.0f) {
            setTopPadding(pm.N(getStyleHeight()));
            bs4 bs4Var2 = this.s0;
            if (bs4Var2 != null) {
                ((yia) bs4Var2).b(true);
                ((yia) this.s0).b(false);
            }
        }
        if (!this.W) {
            if (!z2) {
                AnimatorSet animatorSet3 = this.f;
                if (animatorSet3 != null) {
                    animatorSet3.cancel();
                    this.f = null;
                }
                epVar.d();
                this.f = new AnimatorSet();
                bs4 bs4Var3 = this.s0;
                if (bs4Var3 != null) {
                    ((yia) bs4Var3).b(true);
                }
                this.f.playTogether(ObjectAnimator.ofFloat(this, "topPadding", pm.N(getStyleHeight())));
                this.f.setDuration(200L);
                this.f.addListener(new vr4(this, (byte) 2));
                this.f.start();
            }
            this.W = true;
            setVisibility(0);
        }
        boolean G = MediaController.x().G();
        vk8 vk8Var = this.c;
        if (G) {
            vk8Var.a(false, !z2);
            this.b.setContentDescription(rf6.M0(2131754925, null));
        } else {
            vk8Var.a(true, !z2);
            this.b.setContentDescription(rf6.M0(2131754926, null));
        }
        if (this.U == z77Var && i2 == 0) {
            return;
        }
        this.U = z77Var;
        if (z77.f5(z77Var.k) || this.U.u4()) {
            this.c0 = false;
            t7 t7Var2 = this.J;
            if (t7Var2 != null) {
                t7Var2.setAlpha(1.0f);
                this.J.setEnabled(true);
            }
            this.d.setPadding(0, 0, pm.M(44.0f) + this.Q, 0);
            spannableStringBuilder = new SpannableStringBuilder(of4.s(z77Var.B1(true), " ", z77Var.D1(true)));
            int i3 = 0;
            while (i3 < 2) {
                xr4 xr4Var = this.d;
                TextView textView = i3 == 0 ? xr4Var.getTextView() : xr4Var.getNextTextView();
                if (textView != null) {
                    textView.setEllipsize(TextUtils.TruncateAt.MIDDLE);
                }
                i3++;
            }
            q(false);
        } else {
            this.c0 = true;
            if (this.J != null) {
                double P0 = z77Var.P0();
                t7 t7Var3 = this.J;
                if (P0 >= 600.0d) {
                    t7Var3.setAlpha(1.0f);
                    this.J.setEnabled(true);
                    this.d.setPadding(0, 0, pm.M(44.0f) + this.Q, 0);
                    q(false);
                } else {
                    t7Var3.setAlpha(0.0f);
                    this.J.setEnabled(false);
                    this.d.setPadding(0, 0, this.Q, 0);
                }
            } else {
                this.d.setPadding(0, 0, this.Q, 0);
            }
            spannableStringBuilder = new SpannableStringBuilder(of4.s(z77Var.B1(true), " - ", z77Var.D1(true)));
            int i4 = 0;
            while (i4 < 2) {
                xr4 xr4Var2 = this.d;
                TextView textView2 = i4 == 0 ? xr4Var2.getTextView() : xr4Var2.getNextTextView();
                if (textView2 != null) {
                    textView2.setEllipsize(TextUtils.TruncateAt.END);
                }
                i4++;
            }
        }
        spannableStringBuilder.setSpan(new xef(pm.o(), ave.u0(ave.n7, this.t0)), 0, z77Var.B1(true).length(), 18);
        this.d.b(spannableStringBuilder, !z2 && z3 && this.c0);
    }

    public ec1 getCapsuleBlobDrawable() {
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
        int i = ave.d5;
        wue wueVar = this.t0;
        t7 t7Var = new t7(context, null, 0, ave.u0(i, wueVar), false, this.t0);
        this.J = t7Var;
        if (t7Var.getIconView() != null) {
            bwe.s(this.J.getIconView(), i, wueVar, PorterDuff.Mode.SRC_IN);
        }
        this.J.setAdditionalYOffset(pm.M(30.0f));
        this.J.setLongClickEnabled(false);
        this.J.setVisibility(8);
        this.J.setTag(null);
        this.J.setShowSubmenuByMove(false);
        this.J.setContentDescription(rf6.M0(2131754800, null));
        this.J.setDelegate(new rr4(this));
        t7 t7Var2 = this.J;
        dsa dsaVar = new dsa();
        this.K = dsaVar;
        t7Var2.setIcon(dsaVar);
        float[] fArr = {1.0f, 1.5f, 2.0f};
        x7 x7Var = new x7(getContext(), wueVar);
        this.L = x7Var;
        x7Var.setRoundRadiusDp(6.0f);
        this.L.setDrawShadow(true);
        this.L.setOnValueChange(new z82(this, (byte) 29));
        r7 B = this.J.B(0, R.drawable.msg_speed_slow, rf6.M0(2131744684, null));
        r7[] r7VarArr = this.M;
        r7VarArr[0] = B;
        r7VarArr[1] = this.J.B(1, R.drawable.msg_speed_normal, rf6.M0(2131744685, null));
        r7VarArr[2] = this.J.B(2, R.drawable.msg_speed_medium, rf6.M0(2131744686, null));
        r7VarArr[3] = this.J.B(3, R.drawable.msg_speed_fast, rf6.M0(2131744688, null));
        byte b = 4;
        r7VarArr[4] = this.J.B(4, R.drawable.msg_speed_veryfast, rf6.M0(2131744682, null));
        r7VarArr[5] = this.J.B(5, R.drawable.msg_speed_superfast, rf6.M0(2131744683, null));
        if (pm.p >= 3.0f) {
            this.J.setPadding(0, 1, 0, 0);
        }
        this.J.setAdditionalXOffset(pm.M(8.0f));
        addView(this.J, g2i.d(36, 36.0f, 53, 0.0f, 0.0f, 36.0f, 0.0f));
        this.J.setOnClickListener(new ug3(this, fArr, (byte) 13));
        this.J.setOnLongClickListener(new lu(this, b));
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

    public final void k(hh6 hh6Var) {
        if (hh6Var != null) {
            org.telegram.ui.ActionBar.e eVar = this.h;
            if (eVar.getParentActivity() instanceof LaunchActivity) {
                LaunchActivity launchActivity = (LaunchActivity) eVar.getParentActivity();
                launchActivity.P0(hh6Var.h.K1);
                vg6 vg6Var = new vg6(2);
                vg6Var.O0(hh6Var.h);
                vg6Var.P0 = new g02((Object) hh6Var, z77.E0(hh6Var.h.k), (byte) 6);
                launchActivity.u0(vg6Var);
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
            a0 = rf6.M0(2131753855, null);
            if (Math.abs(f - 2.0f) < 0.05f) {
                i = R.raw.speed_2to1;
            }
        } else if (z && i(f2, 1.5f) && i(f, 1.0f)) {
            a0 = rf6.a0("AudioSpeedCustom", null, 2131753857, dsa.a(f2));
            i = R.raw.speed_1to15;
        } else if (z && i(f2, 2.0f) && i(f, 1.5f)) {
            a0 = rf6.M0(2131753856, null);
            i = R.raw.speed_15to2;
        } else {
            a0 = rf6.a0("AudioSpeedCustom", null, 2131753857, dsa.a(f2));
        }
        j41.b0(this.h).Q(i, 36, a0).j();
    }

    public final void m() {
        r7g r7gVar = this.O0;
        if (r7gVar != null) {
            r7gVar.a();
            this.O0 = null;
        }
        for (int i = 0; i < 4; i++) {
            ts7[] ts7VarArr = this.N0;
            ts7 ts7Var = ts7VarArr[i];
            if (ts7Var != null) {
                ts7Var.a();
                ts7VarArr[i] = null;
            }
        }
    }

    public final void n() {
        gf1 gf1Var = this.R;
        if (gf1Var == null || gf1Var.g < 1.0f) {
            this.R0 = true;
        } else {
            this.R0 = false;
            pm.i3(new ur4(this, (byte) 0), 150L);
        }
    }

    public final void o(boolean z) {
        ed2 ed2Var;
        int i;
        s8d s8dVar;
        ValueAnimator valueAnimator;
        b();
        if (!z && (valueAnimator = this.e0.a.f) != null) {
            valueAnimator.cancel();
            this.e0.a.f = null;
        }
        ce0 ce0Var = this.e0.a;
        if (ce0Var.f != null) {
            ce0Var.g = true;
            return;
        }
        int i2 = this.a0;
        int i3 = this.q0;
        lz1 lz1Var = this.n;
        if (i2 == 4) {
            if (lz1Var != null) {
                ed2Var = lz1Var.getGroupCall();
                i3 = this.h.getCurrentAccount();
            } else {
                ed2Var = null;
            }
            i = i3;
            s8dVar = null;
        } else if (VoIPService.getSharedInstance() != null) {
            ed2Var = VoIPService.getSharedInstance().groupCall;
            s8dVar = lz1Var != null ? null : VoIPService.getSharedInstance().getUser();
            i = VoIPService.getSharedInstance().getAccount();
        } else {
            ed2Var = null;
            i = i3;
            s8dVar = null;
        }
        if (ed2Var != null) {
            ArrayList arrayList = ed2Var.e;
            int size = arrayList.size();
            for (int i4 = 0; i4 < 3; i4++) {
                de0 de0Var = this.e0;
                if (i4 < size) {
                    de0Var.b(i4, i, (TLObject) arrayList.get(i4));
                } else {
                    de0Var.b(i4, i, null);
                }
            }
        } else if (s8dVar != null) {
            this.e0.b(0, i, s8dVar);
            for (int i5 = 1; i5 < 3; i5++) {
                this.e0.b(i5, i, null);
            }
        } else {
            for (int i6 = 0; i6 < 3; i6++) {
                this.e0.b(i6, i, null);
            }
        }
        this.e0.a(z);
        if (this.a0 != 4 || ed2Var == null) {
            return;
        }
        int min = ed2Var.b.rtmp_stream ? 0 : Math.min(3, ed2Var.e.size());
        int i7 = (min == 0 ? 10 : vp1.i(min, 1, 24, 52)) + 3;
        xr4 xr4Var = this.d;
        if (z) {
            int i8 = ((FrameLayout.LayoutParams) xr4Var.getLayoutParams()).leftMargin;
            if (pm.M(i7) != i8) {
                float translationX = (this.d.getTranslationX() + i8) - pm.M(r2);
                this.d.setTranslationX(translationX);
                this.e.setTranslationX(translationX);
                ViewPropertyAnimator duration = this.d.animate().translationX(0.0f).setDuration(220L);
                t43 t43Var = t43.f;
                duration.setInterpolator(t43Var);
                this.e.animate().translationX(0.0f).setDuration(220L).setInterpolator(t43Var);
            }
        } else {
            xr4Var.animate().cancel();
            this.e.animate().cancel();
            this.d.setTranslationX(0.0f);
            this.e.setTranslationX(0.0f);
        }
        float f = i7;
        this.d.setLayoutParams(g2i.d(-1, 20.0f, 51, f, 5.0f, ed2Var.k() ? 90 : 36, 0.0f));
        this.e.setLayoutParams(g2i.d(-1, 20.0f, 51, f, 25.0f, ed2Var.k() ? 90 : 36, 0.0f));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        m();
        if (this.r0) {
            r7g r7gVar = new r7g(ws7.e(), this);
            r7gVar.b(ws7.M4);
            r7gVar.b(ws7.O4);
            this.O0 = r7gVar;
            d(true);
        } else {
            for (int i = 0; i < 4; i++) {
                r7g r7gVar2 = new r7g(ws7.f(i), this);
                r7gVar2.b(ws7.h2);
                r7gVar2.b(ws7.i2);
                r7gVar2.b(ws7.j2);
                r7gVar2.b(ws7.x2);
                r7gVar2.b(ws7.D2);
                r7gVar2.b(ws7.x1);
                r7gVar2.b(ws7.H2);
                r7gVar2.b(ws7.g2);
                this.N0[i] = r7gVar2;
                GroupCallMessagesController.getInstance(i).subscribeToCallMessages(0L, this);
            }
            r7g r7gVar3 = new r7g(ws7.e(), this);
            r7gVar3.b(ws7.S4);
            r7gVar3.b(ws7.w2);
            r7gVar3.b(ws7.E2);
            r7gVar3.b(ws7.X4);
            r7gVar3.b(ws7.W4);
            r7gVar3.b(ws7.G2);
            this.O0 = r7gVar3;
            if (id6.Q != null) {
                e(true);
            } else if (VoIPService.getSharedInstance() == null || VoIPService.getSharedInstance().isHangingUp() || VoIPService.getSharedInstance().getCallState() == 15 || we5.d()) {
                lz1 lz1Var = this.n;
                if (lz1Var != null && this.h.getSendMessagesHelper().A(lz1Var.a()) != null && !j()) {
                    c(true);
                } else if (lz1Var == null || lz1Var.getGroupCall() == null || !lz1Var.getGroupCall().A() || we5.d() || j()) {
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
            ArrayList arrayList = ave.E0().l;
            if (!arrayList.contains(this)) {
                arrayList.add(this);
            }
            ec1 ec1Var = this.a;
            if (!ec1Var.u) {
                ec1Var.u = true;
                ec1Var.t = SystemClock.elapsedRealtime();
                sh2.e().a(60, ec1Var.F);
            }
            if (VoIPService.getSharedInstance() != null) {
                VoIPService.getSharedInstance().registerStateListener(this);
            }
            boolean z = VoIPService.getSharedInstance() != null && VoIPService.getSharedInstance().isMicMute();
            if (this.S != z && this.y != null) {
                this.S = z;
                this.H.L(z ? 15 : 29);
                a79 a79Var = this.H;
                a79Var.J(a79Var.f - 1, false, true);
                this.y.invalidate();
            }
        } else if (i2 == 4 && !this.o0) {
            this.o0 = true;
            this.p0.run();
        }
        if (this.W && this.V == 0.0f) {
            setTopPadding(pm.N(getStyleHeight()));
        }
        this.P0 = 0.0f;
        this.Q0 = 0.0f;
    }

    @Override // org.telegram.messenger.voip.VoIPService.StateListener
    public final void onAudioSettingsChanged() {
        boolean z = VoIPService.getSharedInstance() != null && VoIPService.getSharedInstance().isMicMute();
        boolean z2 = this.S;
        ec1 ec1Var = this.a;
        if (z2 != z) {
            this.S = z;
            this.H.L(z ? 15 : 29);
            a79 a79Var = this.H;
            a79Var.J(a79Var.f - 1, false, true);
            this.y.invalidate();
            ave.E0().c(this.W);
            ec1Var.h(this.W);
        }
        if (this.S) {
            this.Q0 = 0.0f;
            ave.E0().a(0.0f);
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
        if (this.o0) {
            pm.r(this.p0);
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
            r E0 = ave.E0();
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
                sh2.e().h(ec1Var.F);
            }
        }
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().unregisterStateListener(this);
        }
        this.S0 = false;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, pm.N(getStyleHeight()));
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
                this.X0.c(new as4(this.s, groupCallMessage), true);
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
        ed2 ed2Var;
        b();
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            int i = this.a0;
            if (i == 1 || i == 3) {
                int callState = sharedInstance.getCallState();
                if (!sharedInstance.isSwitchingStream() && (callState == 1 || callState == 2 || callState == 6 || callState == 5)) {
                    this.d.b(rf6.M0(2131742800, null), false);
                    return;
                }
                if (sharedInstance.isConference() && (ed2Var = sharedInstance.groupCall) != null) {
                    if (ed2Var.e.size() <= 1) {
                        this.d.b(rf6.M0(2131751746, null), false);
                        return;
                    }
                    StringBuilder sb = new StringBuilder();
                    for (int i2 = 0; i2 < Math.min(3, sharedInstance.groupCall.e.size()); i2++) {
                        if (i2 > 0) {
                            sb.append(", ");
                        }
                        sb.append(nth.r(sharedInstance.getAccount(), nth.n(((xyb) sharedInstance.groupCall.e.get(i2)).peer)));
                    }
                    if (sharedInstance.groupCall.e.size() > 3) {
                        sb.append(" ");
                        sb.append(rf6.G(sharedInstance.groupCall.e.size() - 3, "AndOther", new Object[0]));
                    }
                    this.d.b(sb.toString(), false);
                    return;
                }
                iqb chat = sharedInstance.getChat();
                lz1 lz1Var = this.n;
                if (chat == null) {
                    if (sharedInstance.getUser() != null) {
                        s8d user = sharedInstance.getUser();
                        if (lz1Var == null || lz1Var.h() == null || lz1Var.h().id != user.id) {
                            this.d.setText(uv2.m(0, user.first_name, user.last_name));
                            return;
                        } else {
                            this.d.setText(rf6.M0(2131745574, null));
                            return;
                        }
                    }
                    return;
                }
                if (!TextUtils.isEmpty(sharedInstance.groupCall.b.title)) {
                    this.d.b(sharedInstance.groupCall.b.title, false);
                    return;
                }
                if (lz1Var == null || lz1Var.g() == null || lz1Var.g().id != sharedInstance.getChat().id) {
                    this.d.b(sharedInstance.getChat().title, false);
                    return;
                }
                iqb g = lz1Var.g();
                if (VoIPService.hasRtmpStream()) {
                    this.d.b(rf6.M0(2131742856, null), false);
                    return;
                }
                boolean W = gd2.W(g);
                xr4 xr4Var = this.d;
                if (W) {
                    xr4Var.b(rf6.M0(2131742856, null), false);
                } else {
                    xr4Var.b(rf6.M0(2131742715, null), false);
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
            wue wueVar = this.t0;
            if (z2 || Math.abs(y - Z0[i]) >= 0.05f) {
                r7 r7Var = r7VarArr[i];
                int i2 = ave.y8;
                r7Var.a(ave.u0(i2, wueVar), ave.u0(i2, wueVar));
            } else {
                r7 r7Var2 = r7VarArr[i];
                int i3 = ave.zi;
                r7Var2.a(ave.u0(i3, wueVar), ave.u0(i3, wueVar));
            }
            i++;
        }
    }

    public final void r(int i) {
        xr4 xr4Var;
        xr4 xr4Var2;
        xr4 xr4Var3;
        xr4 xr4Var4;
        if (this.a0 == i) {
            return;
        }
        b();
        int i2 = this.a0;
        ec1 ec1Var = this.a;
        int i3 = 0;
        if (i2 == 3 || i2 == 1) {
            r E0 = ave.E0();
            ArrayList arrayList = E0.l;
            arrayList.remove(this);
            if (arrayList.isEmpty()) {
                E0.d = E0.b;
                E0.b = null;
                E0.c = null;
            }
            if (ec1Var.u) {
                ec1Var.u = false;
                sh2.e().h(ec1Var.F);
            }
            if (VoIPService.getSharedInstance() != null) {
                VoIPService.getSharedInstance().unregisterStateListener(this);
            }
            lf9 lf9Var = this.X0;
            if (lf9Var != null) {
                lf9Var.c(null, true);
            }
        }
        this.a0 = i;
        this.r.setWillNotDraw(i != 4);
        if (i != 4) {
            this.k0 = false;
        }
        de0 de0Var = this.e0;
        if (de0Var != null) {
            de0Var.setStyle(this.a0);
            this.e0.setLayoutParams(g2i.e(ws7.s1, getStyleHeight(), 51));
        }
        this.r.setLayoutParams(g2i.d(-1, getStyleHeight(), 51, 0.0f, 0.0f, 0.0f, 0.0f));
        float f = this.V;
        if (f > 0.0f && f != pm.N(getStyleHeight())) {
            setTopPadding(pm.N(getStyleHeight()));
        }
        wue wueVar = this.t0;
        if (i != 6) {
            if (i == 5) {
                this.w.setBackground(ave.L0(false));
                this.r.setBackgroundColor(0);
                this.r.setTag(Integer.valueOf(ave.p7));
                int i4 = 0;
                while (true) {
                    xr4Var4 = this.d;
                    if (i4 >= 2) {
                        break;
                    }
                    TextView textView = i4 == 0 ? xr4Var4.getTextView() : xr4Var4.getNextTextView();
                    if (textView != null) {
                        textView.setGravity(19);
                        bwe.X(textView, ave.o7, wueVar);
                        textView.setTypeface(Typeface.DEFAULT);
                        textView.setTextSize(1, 15.0f);
                    }
                    i4++;
                }
                xr4Var4.setTag(Integer.valueOf(ave.o7));
                this.e.setVisibility(8);
                this.P.setVisibility(8);
                this.I.setVisibility(8);
                this.b.setVisibility(8);
                this.y.setVisibility(8);
                this.e0.setVisibility(8);
                this.x.setVisibility(0);
                this.x.d();
                this.I.setContentDescription(rf6.M0(2131754896, null));
                t7 t7Var = this.J;
                if (t7Var != null) {
                    t7Var.setVisibility(8);
                    this.J.setTag(null);
                }
                this.d.setLayoutParams(g2i.d(-1, 36.0f, 51, 35.0f, 0.0f, 36.0f, 0.0f));
                return;
            }
            if (i == 0 || i == 2) {
                this.w.setBackground(ave.L0(false));
                this.r.setBackgroundColor(0);
                this.r.setTag(Integer.valueOf(ave.p7));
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
                    xr4Var = this.d;
                    if (i5 >= 2) {
                        break;
                    }
                    TextView textView2 = i5 == 0 ? xr4Var.getTextView() : xr4Var.getNextTextView();
                    if (textView2 != null) {
                        textView2.setGravity(19);
                        bwe.X(textView2, ave.o7, wueVar);
                        textView2.setTypeface(Typeface.DEFAULT);
                        textView2.setTextSize(1, 15.0f);
                    }
                    i5++;
                }
                xr4Var.setTag(Integer.valueOf(ave.o7));
                ImageView imageView = this.b;
                if (i == 6) {
                    imageView.setLayoutParams(g2i.d(36, 36.0f, 51, 8.0f, 0.0f, 0.0f, 0.0f));
                    this.d.setLayoutParams(g2i.d(-1, 36.0f, 51, 51.0f, 0.0f, 36.0f, 0.0f));
                    this.I.setVisibility(8);
                    return;
                } else {
                    if (i != 0) {
                        imageView.setLayoutParams(g2i.d(36, 36.0f, 51, 8.0f, 0.0f, 0.0f, 0.0f));
                        this.d.setLayoutParams(g2i.d(-1, 36.0f, 51, 51.0f, 0.0f, 36.0f, 0.0f));
                        this.I.setContentDescription(rf6.M0(2131754750, null));
                        return;
                    }
                    imageView.setLayoutParams(g2i.d(36, 36.0f, 51, 3.0f, 0.0f, 0.0f, 0.0f));
                    this.d.setLayoutParams(g2i.d(-1, 36.0f, 51, 37.0f, 0.0f, 36.0f, 0.0f));
                    h();
                    t7 t7Var2 = this.J;
                    if (t7Var2 != null) {
                        t7Var2.setVisibility(0);
                        this.J.setTag(1);
                    }
                    this.I.setContentDescription(rf6.M0(2131754896, null));
                    return;
                }
            }
            if (i == 4) {
                this.w.setBackground(ave.L0(false));
                this.r.setBackgroundColor(0);
                this.r.setTag(Integer.valueOf(ave.p7));
                this.y.setVisibility(8);
                this.e.setVisibility(0);
                int i6 = 0;
                while (true) {
                    xr4Var3 = this.d;
                    if (i6 >= 2) {
                        break;
                    }
                    TextView textView3 = i6 == 0 ? xr4Var3.getTextView() : xr4Var3.getNextTextView();
                    if (textView3 != null) {
                        textView3.setGravity(51);
                        bwe.X(textView3, ave.n7, wueVar);
                        textView3.setTypeface(pm.o());
                        textView3.setTextSize(1, 15.0f);
                    }
                    i6++;
                }
                xr4Var3.setTag(Integer.valueOf(ave.n7));
                this.d.setPadding(0, 0, this.Q, 0);
                this.x.setVisibility(8);
                this.x.i();
                lz1 lz1Var = this.n;
                this.e0.setVisibility(!((lz1Var == null || lz1Var.getGroupCall() == null || lz1Var.getGroupCall().b == null || !lz1Var.getGroupCall().b.rtmp_stream) ? false : true) ? 0 : 8);
                if (this.e0.getVisibility() != 8) {
                    o(false);
                } else {
                    this.d.setTranslationX(-pm.M(36.0f));
                    this.e.setTranslationX(-pm.M(36.0f));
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
                a79 a79Var = this.H;
                a79Var.J(a79Var.f - 1, false, true);
                this.y.invalidate();
                this.r.setBackground(null);
                this.r.setBackgroundColor(0);
                this.x.setVisibility(8);
                this.x.i();
                ArrayList arrayList2 = ave.E0().l;
                if (!arrayList2.contains(this)) {
                    arrayList2.add(this);
                }
                if (!ec1Var.u) {
                    ec1Var.u = true;
                    ec1Var.t = SystemClock.elapsedRealtime();
                    sh2.e().a(60, ec1Var.F);
                }
                invalidate();
                int i7 = 0;
                while (true) {
                    xr4Var2 = this.d;
                    if (i7 >= 2) {
                        break;
                    }
                    TextView textView4 = i7 == 0 ? xr4Var2.getTextView() : xr4Var2.getNextTextView();
                    if (textView4 != null) {
                        textView4.setGravity(19);
                        bwe.X(textView4, ave.u7, wueVar);
                        textView4.setTypeface(pm.o());
                        textView4.setTextSize(1, 14.0f);
                    }
                    i7++;
                }
                xr4Var2.setTag(Integer.valueOf(ave.u7));
                this.I.setVisibility(8);
                this.b.setVisibility(8);
                this.e.setVisibility(8);
                this.P.setVisibility(8);
                this.d.setLayoutParams(g2i.d(-2, -2.0f, 17, 0.0f, 0.0f, 0.0f, 0.0f));
                this.d.setPadding(pm.M(88.0f), 0, pm.M(88.0f) + this.Q, 0);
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
        this.w.setBackground(ave.L0(false));
        this.r.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{ave.u0(ave.Wk, wueVar), ave.u0(ave.Xk, wueVar)}));
        this.r.setTag(null);
        this.e.setVisibility(8);
        this.P.setVisibility(8);
        this.I.setVisibility(8);
        this.b.setVisibility(8);
        this.y.setVisibility(8);
        this.x.setVisibility(8);
        this.x.i();
        this.e0.setVisibility(8);
        this.d.setTag(Integer.valueOf(ave.u7));
        while (true) {
            xr4 xr4Var5 = this.d;
            if (i3 >= 2) {
                xr4Var5.setLayoutParams(g2i.d(-2, -2.0f, 17, 0.0f, -1.0f, 0.0f, 0.0f));
                return;
            }
            TextView textView5 = i3 == 0 ? xr4Var5.getTextView() : xr4Var5.getNextTextView();
            if (textView5 != null) {
                textView5.setGravity(19);
                bwe.X(textView5, ave.u7, wueVar);
                textView5.setTypeface(pm.o());
                textView5.setTextSize(1, 15.0f);
            }
            i3++;
        }
    }

    public void setDelegate(bs4 bs4Var) {
        this.s0 = bs4Var;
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
        d79 d79Var = this.x;
        if (d79Var != null) {
            d79Var.setTranslationX(f);
        }
        xr4 xr4Var = this.d;
        if (xr4Var != null) {
            xr4Var.setTranslationX(f);
        }
        xr4 xr4Var2 = this.e;
        if (xr4Var2 != null) {
            xr4Var2.setTranslationX(f);
        }
        de0 de0Var = this.e0;
        if (de0Var != null) {
            de0Var.setTranslationX(f);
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

    @Override // tue
    public final void updateColors() {
        xef[] xefVarArr;
        ec1 ec1Var = this.a;
        int i = ec1Var.A;
        if (i >= 0) {
            ec1Var.E = 1.0f;
            ec1Var.a(ec1.e(i));
        }
        int i2 = !i(MediaController.x().y(this.c0), 1.0f) ? ave.zi : ave.r7;
        wue wueVar = this.t0;
        int u0 = ave.u0(i2, wueVar);
        dsa dsaVar = this.K;
        if (dsaVar != null) {
            dsaVar.a.u(u0);
            Paint paint = dsaVar.b;
            if (paint != null) {
                paint.setColor(u0);
            }
        }
        t7 t7Var = this.J;
        if (t7Var != null) {
            Drawable background = t7Var.getBackground();
            if (background == null || background != this.H0) {
                t7 t7Var2 = this.J;
                rq9 d0 = ave.d0(436207615 & u0, 1, pm.M(14.0f));
                this.H0 = d0;
                t7Var2.setBackground(d0);
                this.M0 = u0;
            } else if (u0 != this.M0) {
                this.M0 = u0;
                ave.G1(background, u0 & 436207615, true);
            }
        }
        if (this.b != null) {
            int u02 = ave.u0(ave.q7, wueVar);
            if (this.I0 == null || u02 != this.K0) {
                ImageView imageView = this.b;
                this.K0 = u02;
                PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(u02, PorterDuff.Mode.MULTIPLY);
                this.I0 = porterDuffColorFilter;
                imageView.setColorFilter(porterDuffColorFilter);
            }
        }
        if (this.I != null) {
            int u03 = ave.u0(ave.r7, wueVar);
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
                xr4 xr4Var = this.e;
                TextView textView = i3 == 0 ? xr4Var.getTextView() : xr4Var.getNextTextView();
                if (textView != null) {
                    textView.setTextColor(ave.u0(ave.r7, wueVar));
                }
                i3++;
            }
        }
        xr4 xr4Var2 = this.d;
        if (xr4Var2 != null) {
            Object tag = xr4Var2.getTag();
            if (tag instanceof Integer) {
                int intValue = ((Integer) tag).intValue();
                int i4 = 0;
                while (i4 < 2) {
                    xr4 xr4Var3 = this.d;
                    TextView textView2 = i4 == 0 ? xr4Var3.getTextView() : xr4Var3.getNextTextView();
                    if (textView2 != null) {
                        textView2.setTextColor(ave.u0(intValue, wueVar));
                        CharSequence text = textView2.getText();
                        if ((text instanceof Spanned) && (xefVarArr = (xef[]) ((Spanned) text).getSpans(0, text.length(), xef.class)) != null) {
                            for (xef xefVar : xefVarArr) {
                                xefVar.b = ave.u0(ave.n7, wueVar);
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

    @Override // tue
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

    public FragmentContextView(Context context, jl3 jl3Var, boolean z) {
        this(context, jl3Var, null, z, null);
    }
}

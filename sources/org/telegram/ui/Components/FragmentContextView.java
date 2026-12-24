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
import org.telegram.tlgen.TLMethod_messages_getRecentLocations;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.FragmentContextView;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public class FragmentContextView extends FrameLayout implements f38, VoIPService.StateListener, GroupCallMessagesController.CallMessageListener, e8c {
    public static final float[] Z0 = {0.5f, 1.0f, 1.2f, 1.5f, 1.7f, 2.0f};
    public boolean A0;
    public boolean B0;
    public boolean C0;
    public boolean D0;
    public ws5 E0;
    public ViewGroup F0;
    public long G0;
    public vj9 H;
    public l4a H0;
    public ImageView I;
    public PorterDuffColorFilter I0;
    public t7 J;
    public PorterDuffColorFilter J0;
    public j8b K;
    public int K0;
    public x7 L;
    public int L0;
    public final r7[] M;
    public int M0;
    public FrameLayout N;
    public final g38[] N0;
    public ImageView O;
    public qra O0;
    public a01 P;
    public float P0;
    public int Q;
    public float Q0;
    public jh1 R;
    public boolean R0;
    public boolean S;
    public boolean S0;
    public int T;
    public final Paint T0;
    public fi7 U;
    public boolean U0;
    public float V;
    public int V0;
    public boolean W;
    public float W0;
    public final os9 X0;
    public int Y0;
    public final ge1 a;
    public int a0;
    public ImageView b;
    public String b0;
    public mw8 c;
    public boolean c0;
    public qy4 d;
    public boolean d0;
    public qy4 e;
    public df0 e0;
    public AnimatorSet f;
    public Paint f0;
    public LinearGradient g0;
    public final org.telegram.ui.ActionBar.e h;
    public Matrix h0;
    public int i0;
    public TextPaint j0;
    public boolean k0;
    public boolean l0;
    public final jp m0;
    public final q22 n;
    public v71 n0;
    public boolean o0;
    public final oy4 p0;
    public final int q0;
    public py4 r;
    public final boolean r0;
    public b6 s;
    public uy4 s0;
    public final h8c t0;
    public boolean u0;
    public int v0;
    public View w;
    public final z04 w0;
    public yj9 x;
    public final rp x0;
    public sy4 y;
    public final rp y0;
    public boolean z0;

    /* JADX WARN: Multi-variable type inference failed */
    public FragmentContextView(Context context, org.telegram.ui.ActionBar.e eVar, FrameLayout frameLayout, boolean z, h8c h8cVar) {
        super(context);
        this.a = new ge1();
        this.M = new r7[6];
        this.T = -1;
        this.a0 = -1;
        this.d0 = true;
        this.m0 = new jp(false, true, true);
        this.p0 = new oy4(this);
        this.q0 = hwc.w0;
        this.v0 = -1;
        this.w0 = new z04(this, (byte) 9);
        this.x0 = new rp((int[]) null);
        this.y0 = new rp(new int[]{j38.C});
        this.N0 = new g38[4];
        this.T0 = new Paint(1);
        this.V0 = 0;
        this.X0 = new os9(new jy4(this), m93.h, 450L);
        this.Y0 = 0;
        this.t0 = h8cVar;
        this.h = eVar;
        if (eVar instanceof q22) {
            this.n = (q22) eVar;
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
        h8c h8cVar = this.t0;
        return i == 4 ? l8c.u0(l8c.n7, h8cVar) : (i == 1 || i == 3) ? l8c.u0(l8c.u7, h8cVar) : l8c.u0(l8c.o7, h8cVar);
    }

    public static boolean i(float f, float f2) {
        return Math.abs(f - f2) < 0.05f;
    }

    public static boolean j() {
        fi7 fi7Var = MediaController.x().y0;
        return fi7Var != null && fi7.d5(fi7Var.k);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0127  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(boolean z) {
        boolean z2;
        boolean z3;
        fh2 groupCall;
        fh2 fh2Var;
        int i;
        int i2;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (this.W && this.a0 == 5 && (sharedInstance == null || sharedInstance.isHangingUp())) {
            return;
        }
        org.telegram.ui.ActionBar.e eVar = this.h;
        View fragmentView = eVar.getFragmentView();
        boolean z4 = (z || fragmentView == null || (fragmentView.getParent() != null && ((View) fragmentView.getParent()).getVisibility() == 0)) ? z : true;
        boolean d = fn5.d();
        q22 q22Var = this.n;
        if (d) {
            z2 = false;
        } else {
            z2 = (yl5.s5 || !this.d0 || sharedInstance == null || sharedInstance.isHangingUp()) ? false : true;
            if (sharedInstance != null && (fh2Var = sharedInstance.groupCall) != null && (fh2Var.b instanceof TLRPC.TL_groupCallDiscarded)) {
                z2 = false;
            }
            if (j() || yl5.s5 || !this.d0 || z2 || q22Var == null || (groupCall = q22Var.getGroupCall()) == null || !groupCall.A()) {
                z3 = false;
                rp rpVar = this.x0;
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
                            rpVar.d();
                            AnimatorSet animatorSet2 = new AnimatorSet();
                            this.f = animatorSet2;
                            animatorSet2.playTogether(ObjectAnimator.ofFloat(this, "topPadding", 0.0f));
                            this.f.setDuration(220L);
                            this.f.setInterpolator(m93.f);
                            this.f.addListener(new ny4(this, b));
                            this.f.start();
                        }
                    } else if (z5 && ((i = this.a0) == -1 || i == 4 || i == 3 || i == 1)) {
                        this.W = false;
                        setVisibility(8);
                    }
                    if (!z4 || q22Var == null || !q22Var.P() || fn5.d()) {
                        return;
                    }
                    ax2.v(null, 2131748791, d61.b0(eVar), R.raw.linkbroken, 36);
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
                    rpVar.d();
                    AnimatorSet animatorSet4 = new AnimatorSet();
                    this.f = animatorSet4;
                    animatorSet4.playTogether(ObjectAnimator.ofFloat(this, "topPadding", 0.0f));
                    this.f.setDuration(220L);
                    this.f.setInterpolator(m93.f);
                    this.f.addListener(new ny4(this, (byte) 9));
                    this.f.start();
                    return;
                }
                if (z3) {
                    boolean z6 = i4 == 4 && this.W;
                    r(4);
                    fh2 groupCall2 = q22Var.getGroupCall();
                    TLRPC.Chat e = q22Var.e();
                    if (groupCall2.k()) {
                        if (this.f0 == null) {
                            TextPaint textPaint = new TextPaint(1);
                            this.j0 = textPaint;
                            textPaint.setColor(-1);
                            this.j0.setTextSize(cn.M(14.0f));
                            this.j0.setTypeface(cn.o());
                            Paint paint = new Paint(1);
                            this.f0 = paint;
                            paint.setColor(-1);
                            this.h0 = new Matrix();
                        }
                        this.k0 = true;
                        xo6.M0(2131742882, null);
                        TLRPC.GroupCall groupCall3 = groupCall2.b;
                        this.l0 = groupCall3 != null && groupCall3.schedule_start_subscribed;
                        this.P.setVisibility(8);
                        if (TextUtils.isEmpty(groupCall2.b.title)) {
                            boolean W = hh2.W(e);
                            qy4 qy4Var = this.d;
                            if (W) {
                                qy4Var.b(xo6.M0(2131742903, null), false);
                            } else {
                                qy4Var.b(xo6.M0(2131742782, null), false);
                            }
                        } else {
                            this.d.b(groupCall2.b.title, false);
                        }
                        this.e.b(xo6.W(4, groupCall2.b.schedule_date, true), false);
                        if (!this.o0) {
                            this.o0 = true;
                            this.p0.run();
                        }
                    } else {
                        this.k0 = false;
                        this.P.setVisibility(0);
                        this.P.setText(xo6.M0(2131742884, null));
                        if (!TextUtils.isEmpty(groupCall2.b.title)) {
                            this.d.b(groupCall2.b.title, false);
                        } else if (groupCall2.b.rtmp_stream) {
                            this.d.b(xo6.M0(2131742889, null), false);
                        } else {
                            boolean W2 = hh2.W(e);
                            qy4 qy4Var2 = this.d;
                            if (W2) {
                                qy4Var2.b(xo6.M0(2131742889, null), false);
                            } else {
                                qy4Var2.b(xo6.M0(2131742748, null), false);
                            }
                        }
                        TLRPC.GroupCall groupCall4 = groupCall2.b;
                        int i5 = groupCall4.participants_count;
                        qy4 qy4Var3 = this.e;
                        boolean z7 = groupCall4.rtmp_stream;
                        if (i5 == 0) {
                            qy4Var3.b(xo6.M0(z7 ? 2131742978 : 2131748250, null), false);
                        } else {
                            qy4Var3.b(xo6.G(i5, z7 ? "ViewersWatching" : "Participants", new Object[0]), false);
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
                    setTopPadding(cn.N(getStyleHeight()));
                    n();
                } else {
                    AnimatorSet animatorSet5 = this.f;
                    if (animatorSet5 != null) {
                        animatorSet5.cancel();
                        this.f = null;
                    }
                    this.f = new AnimatorSet();
                    this.y0.d();
                    this.f.playTogether(ObjectAnimator.ofFloat(this, "topPadding", cn.N(getStyleHeight())));
                    this.f.setDuration(220L);
                    this.f.setInterpolator(m93.f);
                    this.f.addListener(new ny4(this, (byte) 10));
                    this.f.start();
                }
                this.W = true;
                setVisibility(0);
                return;
            }
            z2 = true;
        }
        z3 = z2;
        rp rpVar2 = this.x0;
        byte b2 = 8;
        if (z2) {
        }
    }

    public final void b() {
        if (this.r != null) {
            return;
        }
        Context context = getContext();
        py4 py4Var = new py4(this, context);
        this.r = py4Var;
        this.n0 = new v71(py4Var);
        int i = cn.q.x;
        jp jpVar = this.m0;
        jpVar.N = i;
        jpVar.B = 0.4f;
        jpVar.setCallback(py4Var);
        jpVar.u(-1);
        jpVar.w(cn.M(14.0f));
        jpVar.x(cn.o());
        addView(this.r, mgf.d(-1, 36.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        View view = new View(context);
        this.w = view;
        this.r.addView(view, mgf.c(-1.0f, -1));
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        ImageView imageView2 = this.b;
        int i2 = l8c.q7;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        h8c h8cVar = this.t0;
        n9c.s(imageView2, i2, h8cVar, mode);
        ImageView imageView3 = this.b;
        mw8 mw8Var = new mw8(16);
        this.c = mw8Var;
        imageView3.setImageDrawable(mw8Var);
        final byte b = 1;
        this.b.setBackground(l8c.d0(l8c.u0(i2, h8cVar) & 436207615, 1, cn.M(14.0f)));
        addView(this.b, mgf.e(36, 36, 51));
        final byte b2 = 2;
        this.b.setOnClickListener(new View.OnClickListener(this) { // from class: ky4
            public final /* synthetic */ FragmentContextView b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                fh2 groupCall;
                int i3;
                long j;
                TL_stories.StoryItem t;
                byte b3 = b2;
                boolean z = false;
                FragmentContextView fragmentContextView = this.b;
                switch (b3) {
                    case 0:
                        float[] fArr = FragmentContextView.Z0;
                        q22 q22Var = fragmentContextView.n;
                        h8c h8cVar2 = fragmentContextView.t0;
                        e eVar = fragmentContextView.h;
                        if (fragmentContextView.a0 == 2) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, h8cVar2, eVar.getParentActivity());
                            String M0 = xo6.M0(2131744285, null);
                            ef efVar = alertDialog$Builder.a;
                            efVar.V = M0;
                            if (eVar instanceof gq3) {
                                efVar.X = xo6.M0(2131744287, null);
                            } else {
                                TLRPC.Chat e = q22Var.e();
                                TLRPC.User j2 = q22Var.j();
                                if (e != null) {
                                    efVar.X = cn.W2(xo6.a0("StopLiveLocationAlertToGroupText", null, 2131744286, e.title));
                                } else if (j2 != null) {
                                    efVar.X = cn.W2(xo6.a0("StopLiveLocationAlertToUserText", null, 2131744284, uwc.k(j2, true)));
                                } else {
                                    efVar.X = xo6.M0(2131754073, null);
                                }
                            }
                            alertDialog$Builder.j(xo6.M0(2131744291, null), new jy4(fragmentContextView));
                            alertDialog$Builder.g(xo6.M0(2131752532, null), null);
                            alertDialog$Builder.o();
                            TextView textView = (TextView) efVar.d(-1);
                            if (textView != null) {
                                n9c.X(textView, l8c.k7, h8cVar2);
                                break;
                            }
                        } else {
                            MediaController.x().l(true, true, false, false);
                            break;
                        }
                        break;
                    case 1:
                        float[] fArr2 = FragmentContextView.Z0;
                        q22 q22Var2 = fragmentContextView.n;
                        h8c h8cVar3 = fragmentContextView.t0;
                        e eVar2 = fragmentContextView.h;
                        int i4 = fragmentContextView.a0;
                        if (i4 == 6) {
                            fn6 fn6Var = fn6.Q;
                            if (fn6Var != null) {
                                long j3 = fn6Var.b;
                                int i5 = fn6Var.e;
                                if (i5 != hwc.w0) {
                                    LaunchActivity launchActivity = LaunchActivity.O1;
                                    if (launchActivity != null) {
                                        launchActivity.P0(i5);
                                    }
                                }
                                e T = LaunchActivity.T();
                                if (T != null && (t = pq7.v1(i5).R1().t(fn6Var.c, j3)) != null) {
                                    t.dialogId = j3;
                                    T.getOrCreateStoryViewer(i5).E(i5, fragmentContextView.getContext(), t, null);
                                    break;
                                }
                            }
                        } else if (i4 == 0) {
                            fi7 fi7Var = MediaController.x().y0;
                            if (eVar2 != null && fi7Var != null) {
                                if (fi7Var.U3()) {
                                    Activity X = cn.X(fragmentContextView.getContext());
                                    if (X instanceof LaunchActivity) {
                                        new a50(X, h8cVar3).show();
                                        break;
                                    } else if (cn.G1(LaunchActivity.O1)) {
                                        new a50(LaunchActivity.O1, h8cVar3).show();
                                        break;
                                    }
                                } else if (fi7.E0(fi7Var.k) == (q22Var2 != null ? q22Var2.a() : 0L)) {
                                    fragmentContextView.n.l(fi7Var.i1(), 0, false, 0, true, 0);
                                    break;
                                } else {
                                    long E0 = fi7.E0(fi7Var.k);
                                    Bundle bundle = new Bundle();
                                    if (km3.B(E0)) {
                                        bundle.putInt("enc_id", (int) (E0 & 4294967295L));
                                    } else if (km3.D(E0)) {
                                        bundle.putLong("user_id", E0);
                                    } else {
                                        bundle.putLong("chat_id", -E0);
                                    }
                                    bundle.putInt("message_id", fi7Var.i1());
                                    eVar2.presentFragment(new yx1(bundle), eVar2 instanceof yx1);
                                    break;
                                }
                            }
                        } else if (i4 == 1) {
                            fragmentContextView.getContext().startActivity(new Intent(fragmentContextView.getContext(), (Class<?>) LaunchActivity.class).setAction("voip"));
                            break;
                        } else if (i4 == 2) {
                            int i6 = hwc.w0;
                            if (q22Var2 != null) {
                                j = q22Var2.a();
                                i3 = eVar2.getCurrentAccount();
                            } else {
                                if (sq6.g() == 1) {
                                    for (int i7 = 0; i7 < 4; i7++) {
                                        if (!sq6.f(i7).M.isEmpty()) {
                                            rq6 rq6Var = (rq6) sq6.f(i7).M.get(0);
                                            j = rq6Var.a;
                                            i3 = rq6Var.h.K1;
                                        }
                                    }
                                }
                                i3 = i6;
                                j = 0;
                            }
                            if (j != 0) {
                                fragmentContextView.k(sq6.f(i3).h(j));
                                break;
                            } else {
                                eVar2.showDialog(new x2b(fragmentContextView.getContext(), new jy4(fragmentContextView), h8cVar3));
                                break;
                            }
                        } else if (i4 != 3) {
                            if (i4 != 4) {
                                if (i4 == 5) {
                                    yx1 yx1Var = (yx1) eVar2;
                                    if (eVar2.getSendMessagesHelper().A(yx1Var.a()) != null) {
                                        q16 q16Var = new q16(fragmentContextView.getContext(), null, yx1Var, h8cVar3);
                                        q16Var.J0 = new n1(fragmentContextView, (byte) 22);
                                        eVar2.showDialog(q16Var);
                                        fragmentContextView.c(false);
                                        break;
                                    }
                                }
                            } else if (eVar2.getParentActivity() != null && (groupCall = q22Var2.getGroupCall()) != null) {
                                TLRPC.Chat N0 = eVar2.getMessagesController().N0(Long.valueOf(groupCall.c));
                                TLRPC.GroupCall groupCall2 = groupCall.b;
                                if (groupCall2 != null && !groupCall2.rtmp_stream) {
                                    z = true;
                                }
                                d8d.l(N0, null, false, Boolean.valueOf(z), eVar2.getParentActivity(), eVar2, eVar2.getAccountInstance());
                                break;
                            }
                        } else if (VoIPService.getSharedInstance() != null && (fragmentContextView.getContext() instanceof LaunchActivity)) {
                            yl5.O0((LaunchActivity) fragmentContextView.getContext(), k5.a(VoIPService.getSharedInstance().getAccount()), null, null, false, null);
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
                                fh2 fh2Var = sharedInstance.groupCall;
                                TLRPC.Chat chat = sharedInstance.getChat();
                                TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) fh2Var.d.f(sharedInstance.getSelfId());
                                if (groupCallParticipant != null && !groupCallParticipant.can_self_unmute && groupCallParticipant.muted && !hh2.w(14, chat)) {
                                }
                            }
                            boolean z2 = !sharedInstance.isMicMute();
                            fragmentContextView.S = z2;
                            sharedInstance.setMicMute(z2, false, true);
                            if (fragmentContextView.H.L(fragmentContextView.S ? 15 : 29)) {
                                boolean z3 = fragmentContextView.S;
                                vj9 vj9Var = fragmentContextView.H;
                                if (z3) {
                                    vj9Var.I(0);
                                } else {
                                    vj9Var.I(14);
                                }
                            }
                            fragmentContextView.y.d();
                            l8c.E0().c(true);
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
        yj9 yj9Var = new yj9(context);
        this.x = yj9Var;
        yj9Var.setScaleType(scaleType);
        this.x.setAutoRepeat(true);
        this.x.f(R.raw.import_progress, 30, 30, null);
        n9c.B(this.x, l8c.I(cn.M(22.0f), l8c.u0(i2, h8cVar)), n9c.M(i2), h8cVar);
        addView(this.x, mgf.d(22, 22.0f, 51, 7.0f, 7.0f, 0.0f, 0.0f));
        final byte b3 = 0;
        qy4 qy4Var = new qy4(this, context, context, b3);
        this.d = qy4Var;
        addView(qy4Var, mgf.d(-1, 36.0f, 51, 35.0f, 0.0f, 36.0f, 0.0f));
        qy4 qy4Var2 = new qy4(this, context, context, b);
        this.e = qy4Var2;
        addView(qy4Var2, mgf.d(-1, 36.0f, 51, 35.0f, 10.0f, 36.0f, 0.0f));
        jh1 jh1Var = new jh1();
        this.R = jh1Var;
        jh1Var.g = 1.0f;
        jh1Var.j = false;
        final byte b4 = 3;
        a01 a01Var = new a01((byte) 3, context, this);
        this.P = a01Var;
        a01Var.setText(xo6.M0(2131742884, null));
        n9c.X(this.P, l8c.Bi, h8cVar);
        a01 a01Var2 = this.P;
        int M = cn.M(16.0f);
        int i3 = l8c.xi;
        int u0 = l8c.u0(i3, h8cVar);
        int i4 = l8c.zi;
        int u02 = l8c.u0(i4, h8cVar);
        n9c.R(a01Var2, l8c.h0(M, M, M, M, u0, u02, u02), n9c.M(i3), n9c.M(i4), h8cVar);
        this.P.setTextSize(1, 14.0f);
        this.P.setTypeface(cn.o());
        this.P.setGravity(17);
        this.P.setPadding(cn.M(14.0f), 0, cn.M(14.0f), 0);
        addView(this.P, mgf.d(-2, 28.0f, 53, 0.0f, 10.0f, 14.0f, 0.0f));
        this.P.setOnClickListener(new View.OnClickListener(this) { // from class: ky4
            public final /* synthetic */ FragmentContextView b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                fh2 groupCall;
                int i32;
                long j;
                TL_stories.StoryItem t;
                byte b32 = b4;
                boolean z = false;
                FragmentContextView fragmentContextView = this.b;
                switch (b32) {
                    case 0:
                        float[] fArr = FragmentContextView.Z0;
                        q22 q22Var = fragmentContextView.n;
                        h8c h8cVar2 = fragmentContextView.t0;
                        e eVar = fragmentContextView.h;
                        if (fragmentContextView.a0 == 2) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, h8cVar2, eVar.getParentActivity());
                            String M0 = xo6.M0(2131744285, null);
                            ef efVar = alertDialog$Builder.a;
                            efVar.V = M0;
                            if (eVar instanceof gq3) {
                                efVar.X = xo6.M0(2131744287, null);
                            } else {
                                TLRPC.Chat e = q22Var.e();
                                TLRPC.User j2 = q22Var.j();
                                if (e != null) {
                                    efVar.X = cn.W2(xo6.a0("StopLiveLocationAlertToGroupText", null, 2131744286, e.title));
                                } else if (j2 != null) {
                                    efVar.X = cn.W2(xo6.a0("StopLiveLocationAlertToUserText", null, 2131744284, uwc.k(j2, true)));
                                } else {
                                    efVar.X = xo6.M0(2131754073, null);
                                }
                            }
                            alertDialog$Builder.j(xo6.M0(2131744291, null), new jy4(fragmentContextView));
                            alertDialog$Builder.g(xo6.M0(2131752532, null), null);
                            alertDialog$Builder.o();
                            TextView textView = (TextView) efVar.d(-1);
                            if (textView != null) {
                                n9c.X(textView, l8c.k7, h8cVar2);
                                break;
                            }
                        } else {
                            MediaController.x().l(true, true, false, false);
                            break;
                        }
                        break;
                    case 1:
                        float[] fArr2 = FragmentContextView.Z0;
                        q22 q22Var2 = fragmentContextView.n;
                        h8c h8cVar3 = fragmentContextView.t0;
                        e eVar2 = fragmentContextView.h;
                        int i42 = fragmentContextView.a0;
                        if (i42 == 6) {
                            fn6 fn6Var = fn6.Q;
                            if (fn6Var != null) {
                                long j3 = fn6Var.b;
                                int i5 = fn6Var.e;
                                if (i5 != hwc.w0) {
                                    LaunchActivity launchActivity = LaunchActivity.O1;
                                    if (launchActivity != null) {
                                        launchActivity.P0(i5);
                                    }
                                }
                                e T = LaunchActivity.T();
                                if (T != null && (t = pq7.v1(i5).R1().t(fn6Var.c, j3)) != null) {
                                    t.dialogId = j3;
                                    T.getOrCreateStoryViewer(i5).E(i5, fragmentContextView.getContext(), t, null);
                                    break;
                                }
                            }
                        } else if (i42 == 0) {
                            fi7 fi7Var = MediaController.x().y0;
                            if (eVar2 != null && fi7Var != null) {
                                if (fi7Var.U3()) {
                                    Activity X = cn.X(fragmentContextView.getContext());
                                    if (X instanceof LaunchActivity) {
                                        new a50(X, h8cVar3).show();
                                        break;
                                    } else if (cn.G1(LaunchActivity.O1)) {
                                        new a50(LaunchActivity.O1, h8cVar3).show();
                                        break;
                                    }
                                } else if (fi7.E0(fi7Var.k) == (q22Var2 != null ? q22Var2.a() : 0L)) {
                                    fragmentContextView.n.l(fi7Var.i1(), 0, false, 0, true, 0);
                                    break;
                                } else {
                                    long E0 = fi7.E0(fi7Var.k);
                                    Bundle bundle = new Bundle();
                                    if (km3.B(E0)) {
                                        bundle.putInt("enc_id", (int) (E0 & 4294967295L));
                                    } else if (km3.D(E0)) {
                                        bundle.putLong("user_id", E0);
                                    } else {
                                        bundle.putLong("chat_id", -E0);
                                    }
                                    bundle.putInt("message_id", fi7Var.i1());
                                    eVar2.presentFragment(new yx1(bundle), eVar2 instanceof yx1);
                                    break;
                                }
                            }
                        } else if (i42 == 1) {
                            fragmentContextView.getContext().startActivity(new Intent(fragmentContextView.getContext(), (Class<?>) LaunchActivity.class).setAction("voip"));
                            break;
                        } else if (i42 == 2) {
                            int i6 = hwc.w0;
                            if (q22Var2 != null) {
                                j = q22Var2.a();
                                i32 = eVar2.getCurrentAccount();
                            } else {
                                if (sq6.g() == 1) {
                                    for (int i7 = 0; i7 < 4; i7++) {
                                        if (!sq6.f(i7).M.isEmpty()) {
                                            rq6 rq6Var = (rq6) sq6.f(i7).M.get(0);
                                            j = rq6Var.a;
                                            i32 = rq6Var.h.K1;
                                        }
                                    }
                                }
                                i32 = i6;
                                j = 0;
                            }
                            if (j != 0) {
                                fragmentContextView.k(sq6.f(i32).h(j));
                                break;
                            } else {
                                eVar2.showDialog(new x2b(fragmentContextView.getContext(), new jy4(fragmentContextView), h8cVar3));
                                break;
                            }
                        } else if (i42 != 3) {
                            if (i42 != 4) {
                                if (i42 == 5) {
                                    yx1 yx1Var = (yx1) eVar2;
                                    if (eVar2.getSendMessagesHelper().A(yx1Var.a()) != null) {
                                        q16 q16Var = new q16(fragmentContextView.getContext(), null, yx1Var, h8cVar3);
                                        q16Var.J0 = new n1(fragmentContextView, (byte) 22);
                                        eVar2.showDialog(q16Var);
                                        fragmentContextView.c(false);
                                        break;
                                    }
                                }
                            } else if (eVar2.getParentActivity() != null && (groupCall = q22Var2.getGroupCall()) != null) {
                                TLRPC.Chat N0 = eVar2.getMessagesController().N0(Long.valueOf(groupCall.c));
                                TLRPC.GroupCall groupCall2 = groupCall.b;
                                if (groupCall2 != null && !groupCall2.rtmp_stream) {
                                    z = true;
                                }
                                d8d.l(N0, null, false, Boolean.valueOf(z), eVar2.getParentActivity(), eVar2, eVar2.getAccountInstance());
                                break;
                            }
                        } else if (VoIPService.getSharedInstance() != null && (fragmentContextView.getContext() instanceof LaunchActivity)) {
                            yl5.O0((LaunchActivity) fragmentContextView.getContext(), k5.a(VoIPService.getSharedInstance().getAccount()), null, null, false, null);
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
                                fh2 fh2Var = sharedInstance.groupCall;
                                TLRPC.Chat chat = sharedInstance.getChat();
                                TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) fh2Var.d.f(sharedInstance.getSelfId());
                                if (groupCallParticipant != null && !groupCallParticipant.can_self_unmute && groupCallParticipant.muted && !hh2.w(14, chat)) {
                                }
                            }
                            boolean z2 = !sharedInstance.isMicMute();
                            fragmentContextView.S = z2;
                            sharedInstance.setMicMute(z2, false, true);
                            if (fragmentContextView.H.L(fragmentContextView.S ? 15 : 29)) {
                                boolean z3 = fragmentContextView.S;
                                vj9 vj9Var = fragmentContextView.H;
                                if (z3) {
                                    vj9Var.I(0);
                                } else {
                                    vj9Var.I(14);
                                }
                            }
                            fragmentContextView.y.d();
                            l8c.E0().c(true);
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
        int i5 = l8c.r7;
        n9c.s(imageView5, i5, h8cVar, mode);
        this.N.addView(this.O, mgf.e(20, 20, 17));
        this.N.setBackground(l8c.d0(l8c.u0(i5, h8cVar) & 436207615, 1, cn.M(14.0f)));
        this.N.setContentDescription(xo6.M0(2131743295, null));
        this.N.setOnClickListener(new q30((byte) 7));
        this.N.setVisibility(8);
        addView(this.N, mgf.d(36, 36.0f, 53, 0.0f, 0.0f, 36.0f, 0.0f));
        if (!this.r0) {
            h();
        }
        df0 df0Var = new df0(context, false);
        this.e0 = df0Var;
        df0Var.setAvatarsTextSize(cn.M(21.0f));
        this.e0.setDelegate(new my4(this, (byte) 1));
        this.e0.setVisibility(8);
        addView(this.e0, mgf.e(j38.s1, 36, 51));
        this.H = new vj9(R.raw.voice_muted, cn.M(16.0f), cn.M(20.0f), true, null);
        sy4 sy4Var = new sy4(this, context);
        this.y = sy4Var;
        n9c.s(sy4Var, l8c.u7, h8cVar, PorterDuff.Mode.SRC_IN);
        this.y.setBackground(l8c.d0(l8c.u0(i5, h8cVar) & 436207615, 1, cn.M(14.0f)));
        this.y.setAnimation(this.H);
        this.y.setScaleType(scaleType);
        this.y.setVisibility(8);
        addView(this.y, mgf.d(36, 36.0f, 53, 0.0f, 0.0f, 2.0f, 0.0f));
        final byte b5 = 4;
        this.y.setOnClickListener(new View.OnClickListener(this) { // from class: ky4
            public final /* synthetic */ FragmentContextView b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                fh2 groupCall;
                int i32;
                long j;
                TL_stories.StoryItem t;
                byte b32 = b5;
                boolean z = false;
                FragmentContextView fragmentContextView = this.b;
                switch (b32) {
                    case 0:
                        float[] fArr = FragmentContextView.Z0;
                        q22 q22Var = fragmentContextView.n;
                        h8c h8cVar2 = fragmentContextView.t0;
                        e eVar = fragmentContextView.h;
                        if (fragmentContextView.a0 == 2) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, h8cVar2, eVar.getParentActivity());
                            String M0 = xo6.M0(2131744285, null);
                            ef efVar = alertDialog$Builder.a;
                            efVar.V = M0;
                            if (eVar instanceof gq3) {
                                efVar.X = xo6.M0(2131744287, null);
                            } else {
                                TLRPC.Chat e = q22Var.e();
                                TLRPC.User j2 = q22Var.j();
                                if (e != null) {
                                    efVar.X = cn.W2(xo6.a0("StopLiveLocationAlertToGroupText", null, 2131744286, e.title));
                                } else if (j2 != null) {
                                    efVar.X = cn.W2(xo6.a0("StopLiveLocationAlertToUserText", null, 2131744284, uwc.k(j2, true)));
                                } else {
                                    efVar.X = xo6.M0(2131754073, null);
                                }
                            }
                            alertDialog$Builder.j(xo6.M0(2131744291, null), new jy4(fragmentContextView));
                            alertDialog$Builder.g(xo6.M0(2131752532, null), null);
                            alertDialog$Builder.o();
                            TextView textView = (TextView) efVar.d(-1);
                            if (textView != null) {
                                n9c.X(textView, l8c.k7, h8cVar2);
                                break;
                            }
                        } else {
                            MediaController.x().l(true, true, false, false);
                            break;
                        }
                        break;
                    case 1:
                        float[] fArr2 = FragmentContextView.Z0;
                        q22 q22Var2 = fragmentContextView.n;
                        h8c h8cVar3 = fragmentContextView.t0;
                        e eVar2 = fragmentContextView.h;
                        int i42 = fragmentContextView.a0;
                        if (i42 == 6) {
                            fn6 fn6Var = fn6.Q;
                            if (fn6Var != null) {
                                long j3 = fn6Var.b;
                                int i52 = fn6Var.e;
                                if (i52 != hwc.w0) {
                                    LaunchActivity launchActivity = LaunchActivity.O1;
                                    if (launchActivity != null) {
                                        launchActivity.P0(i52);
                                    }
                                }
                                e T = LaunchActivity.T();
                                if (T != null && (t = pq7.v1(i52).R1().t(fn6Var.c, j3)) != null) {
                                    t.dialogId = j3;
                                    T.getOrCreateStoryViewer(i52).E(i52, fragmentContextView.getContext(), t, null);
                                    break;
                                }
                            }
                        } else if (i42 == 0) {
                            fi7 fi7Var = MediaController.x().y0;
                            if (eVar2 != null && fi7Var != null) {
                                if (fi7Var.U3()) {
                                    Activity X = cn.X(fragmentContextView.getContext());
                                    if (X instanceof LaunchActivity) {
                                        new a50(X, h8cVar3).show();
                                        break;
                                    } else if (cn.G1(LaunchActivity.O1)) {
                                        new a50(LaunchActivity.O1, h8cVar3).show();
                                        break;
                                    }
                                } else if (fi7.E0(fi7Var.k) == (q22Var2 != null ? q22Var2.a() : 0L)) {
                                    fragmentContextView.n.l(fi7Var.i1(), 0, false, 0, true, 0);
                                    break;
                                } else {
                                    long E0 = fi7.E0(fi7Var.k);
                                    Bundle bundle = new Bundle();
                                    if (km3.B(E0)) {
                                        bundle.putInt("enc_id", (int) (E0 & 4294967295L));
                                    } else if (km3.D(E0)) {
                                        bundle.putLong("user_id", E0);
                                    } else {
                                        bundle.putLong("chat_id", -E0);
                                    }
                                    bundle.putInt("message_id", fi7Var.i1());
                                    eVar2.presentFragment(new yx1(bundle), eVar2 instanceof yx1);
                                    break;
                                }
                            }
                        } else if (i42 == 1) {
                            fragmentContextView.getContext().startActivity(new Intent(fragmentContextView.getContext(), (Class<?>) LaunchActivity.class).setAction("voip"));
                            break;
                        } else if (i42 == 2) {
                            int i6 = hwc.w0;
                            if (q22Var2 != null) {
                                j = q22Var2.a();
                                i32 = eVar2.getCurrentAccount();
                            } else {
                                if (sq6.g() == 1) {
                                    for (int i7 = 0; i7 < 4; i7++) {
                                        if (!sq6.f(i7).M.isEmpty()) {
                                            rq6 rq6Var = (rq6) sq6.f(i7).M.get(0);
                                            j = rq6Var.a;
                                            i32 = rq6Var.h.K1;
                                        }
                                    }
                                }
                                i32 = i6;
                                j = 0;
                            }
                            if (j != 0) {
                                fragmentContextView.k(sq6.f(i32).h(j));
                                break;
                            } else {
                                eVar2.showDialog(new x2b(fragmentContextView.getContext(), new jy4(fragmentContextView), h8cVar3));
                                break;
                            }
                        } else if (i42 != 3) {
                            if (i42 != 4) {
                                if (i42 == 5) {
                                    yx1 yx1Var = (yx1) eVar2;
                                    if (eVar2.getSendMessagesHelper().A(yx1Var.a()) != null) {
                                        q16 q16Var = new q16(fragmentContextView.getContext(), null, yx1Var, h8cVar3);
                                        q16Var.J0 = new n1(fragmentContextView, (byte) 22);
                                        eVar2.showDialog(q16Var);
                                        fragmentContextView.c(false);
                                        break;
                                    }
                                }
                            } else if (eVar2.getParentActivity() != null && (groupCall = q22Var2.getGroupCall()) != null) {
                                TLRPC.Chat N0 = eVar2.getMessagesController().N0(Long.valueOf(groupCall.c));
                                TLRPC.GroupCall groupCall2 = groupCall.b;
                                if (groupCall2 != null && !groupCall2.rtmp_stream) {
                                    z = true;
                                }
                                d8d.l(N0, null, false, Boolean.valueOf(z), eVar2.getParentActivity(), eVar2, eVar2.getAccountInstance());
                                break;
                            }
                        } else if (VoIPService.getSharedInstance() != null && (fragmentContextView.getContext() instanceof LaunchActivity)) {
                            yl5.O0((LaunchActivity) fragmentContextView.getContext(), k5.a(VoIPService.getSharedInstance().getAccount()), null, null, false, null);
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
                                fh2 fh2Var = sharedInstance.groupCall;
                                TLRPC.Chat chat = sharedInstance.getChat();
                                TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) fh2Var.d.f(sharedInstance.getSelfId());
                                if (groupCallParticipant != null && !groupCallParticipant.can_self_unmute && groupCallParticipant.muted && !hh2.w(14, chat)) {
                                }
                            }
                            boolean z2 = !sharedInstance.isMicMute();
                            fragmentContextView.S = z2;
                            sharedInstance.setMicMute(z2, false, true);
                            if (fragmentContextView.H.L(fragmentContextView.S ? 15 : 29)) {
                                boolean z3 = fragmentContextView.S;
                                vj9 vj9Var = fragmentContextView.H;
                                if (z3) {
                                    vj9Var.I(0);
                                } else {
                                    vj9Var.I(14);
                                }
                            }
                            fragmentContextView.y.d();
                            l8c.E0().c(true);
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
        n9c.s(this.I, i5, h8cVar, mode);
        this.I.setBackground(l8c.d0(l8c.u0(i5, h8cVar) & 436207615, 1, cn.M(14.0f)));
        this.I.setScaleType(scaleType);
        addView(this.I, mgf.d(36, 36.0f, 53, 0.0f, 0.0f, 4.0f, 0.0f));
        this.I.setOnClickListener(new View.OnClickListener(this) { // from class: ky4
            public final /* synthetic */ FragmentContextView b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                fh2 groupCall;
                int i32;
                long j;
                TL_stories.StoryItem t;
                byte b32 = b3;
                boolean z = false;
                FragmentContextView fragmentContextView = this.b;
                switch (b32) {
                    case 0:
                        float[] fArr = FragmentContextView.Z0;
                        q22 q22Var = fragmentContextView.n;
                        h8c h8cVar2 = fragmentContextView.t0;
                        e eVar = fragmentContextView.h;
                        if (fragmentContextView.a0 == 2) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, h8cVar2, eVar.getParentActivity());
                            String M0 = xo6.M0(2131744285, null);
                            ef efVar = alertDialog$Builder.a;
                            efVar.V = M0;
                            if (eVar instanceof gq3) {
                                efVar.X = xo6.M0(2131744287, null);
                            } else {
                                TLRPC.Chat e = q22Var.e();
                                TLRPC.User j2 = q22Var.j();
                                if (e != null) {
                                    efVar.X = cn.W2(xo6.a0("StopLiveLocationAlertToGroupText", null, 2131744286, e.title));
                                } else if (j2 != null) {
                                    efVar.X = cn.W2(xo6.a0("StopLiveLocationAlertToUserText", null, 2131744284, uwc.k(j2, true)));
                                } else {
                                    efVar.X = xo6.M0(2131754073, null);
                                }
                            }
                            alertDialog$Builder.j(xo6.M0(2131744291, null), new jy4(fragmentContextView));
                            alertDialog$Builder.g(xo6.M0(2131752532, null), null);
                            alertDialog$Builder.o();
                            TextView textView = (TextView) efVar.d(-1);
                            if (textView != null) {
                                n9c.X(textView, l8c.k7, h8cVar2);
                                break;
                            }
                        } else {
                            MediaController.x().l(true, true, false, false);
                            break;
                        }
                        break;
                    case 1:
                        float[] fArr2 = FragmentContextView.Z0;
                        q22 q22Var2 = fragmentContextView.n;
                        h8c h8cVar3 = fragmentContextView.t0;
                        e eVar2 = fragmentContextView.h;
                        int i42 = fragmentContextView.a0;
                        if (i42 == 6) {
                            fn6 fn6Var = fn6.Q;
                            if (fn6Var != null) {
                                long j3 = fn6Var.b;
                                int i52 = fn6Var.e;
                                if (i52 != hwc.w0) {
                                    LaunchActivity launchActivity = LaunchActivity.O1;
                                    if (launchActivity != null) {
                                        launchActivity.P0(i52);
                                    }
                                }
                                e T = LaunchActivity.T();
                                if (T != null && (t = pq7.v1(i52).R1().t(fn6Var.c, j3)) != null) {
                                    t.dialogId = j3;
                                    T.getOrCreateStoryViewer(i52).E(i52, fragmentContextView.getContext(), t, null);
                                    break;
                                }
                            }
                        } else if (i42 == 0) {
                            fi7 fi7Var = MediaController.x().y0;
                            if (eVar2 != null && fi7Var != null) {
                                if (fi7Var.U3()) {
                                    Activity X = cn.X(fragmentContextView.getContext());
                                    if (X instanceof LaunchActivity) {
                                        new a50(X, h8cVar3).show();
                                        break;
                                    } else if (cn.G1(LaunchActivity.O1)) {
                                        new a50(LaunchActivity.O1, h8cVar3).show();
                                        break;
                                    }
                                } else if (fi7.E0(fi7Var.k) == (q22Var2 != null ? q22Var2.a() : 0L)) {
                                    fragmentContextView.n.l(fi7Var.i1(), 0, false, 0, true, 0);
                                    break;
                                } else {
                                    long E0 = fi7.E0(fi7Var.k);
                                    Bundle bundle = new Bundle();
                                    if (km3.B(E0)) {
                                        bundle.putInt("enc_id", (int) (E0 & 4294967295L));
                                    } else if (km3.D(E0)) {
                                        bundle.putLong("user_id", E0);
                                    } else {
                                        bundle.putLong("chat_id", -E0);
                                    }
                                    bundle.putInt("message_id", fi7Var.i1());
                                    eVar2.presentFragment(new yx1(bundle), eVar2 instanceof yx1);
                                    break;
                                }
                            }
                        } else if (i42 == 1) {
                            fragmentContextView.getContext().startActivity(new Intent(fragmentContextView.getContext(), (Class<?>) LaunchActivity.class).setAction("voip"));
                            break;
                        } else if (i42 == 2) {
                            int i6 = hwc.w0;
                            if (q22Var2 != null) {
                                j = q22Var2.a();
                                i32 = eVar2.getCurrentAccount();
                            } else {
                                if (sq6.g() == 1) {
                                    for (int i7 = 0; i7 < 4; i7++) {
                                        if (!sq6.f(i7).M.isEmpty()) {
                                            rq6 rq6Var = (rq6) sq6.f(i7).M.get(0);
                                            j = rq6Var.a;
                                            i32 = rq6Var.h.K1;
                                        }
                                    }
                                }
                                i32 = i6;
                                j = 0;
                            }
                            if (j != 0) {
                                fragmentContextView.k(sq6.f(i32).h(j));
                                break;
                            } else {
                                eVar2.showDialog(new x2b(fragmentContextView.getContext(), new jy4(fragmentContextView), h8cVar3));
                                break;
                            }
                        } else if (i42 != 3) {
                            if (i42 != 4) {
                                if (i42 == 5) {
                                    yx1 yx1Var = (yx1) eVar2;
                                    if (eVar2.getSendMessagesHelper().A(yx1Var.a()) != null) {
                                        q16 q16Var = new q16(fragmentContextView.getContext(), null, yx1Var, h8cVar3);
                                        q16Var.J0 = new n1(fragmentContextView, (byte) 22);
                                        eVar2.showDialog(q16Var);
                                        fragmentContextView.c(false);
                                        break;
                                    }
                                }
                            } else if (eVar2.getParentActivity() != null && (groupCall = q22Var2.getGroupCall()) != null) {
                                TLRPC.Chat N0 = eVar2.getMessagesController().N0(Long.valueOf(groupCall.c));
                                TLRPC.GroupCall groupCall2 = groupCall.b;
                                if (groupCall2 != null && !groupCall2.rtmp_stream) {
                                    z = true;
                                }
                                d8d.l(N0, null, false, Boolean.valueOf(z), eVar2.getParentActivity(), eVar2, eVar2.getAccountInstance());
                                break;
                            }
                        } else if (VoIPService.getSharedInstance() != null && (fragmentContextView.getContext() instanceof LaunchActivity)) {
                            yl5.O0((LaunchActivity) fragmentContextView.getContext(), k5.a(VoIPService.getSharedInstance().getAccount()), null, null, false, null);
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
                                fh2 fh2Var = sharedInstance.groupCall;
                                TLRPC.Chat chat = sharedInstance.getChat();
                                TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) fh2Var.d.f(sharedInstance.getSelfId());
                                if (groupCallParticipant != null && !groupCallParticipant.can_self_unmute && groupCallParticipant.muted && !hh2.w(14, chat)) {
                                }
                            }
                            boolean z2 = !sharedInstance.isMicMute();
                            fragmentContextView.S = z2;
                            sharedInstance.setMicMute(z2, false, true);
                            if (fragmentContextView.H.L(fragmentContextView.S ? 15 : 29)) {
                                boolean z3 = fragmentContextView.S;
                                vj9 vj9Var = fragmentContextView.H;
                                if (z3) {
                                    vj9Var.I(0);
                                } else {
                                    vj9Var.I(14);
                                }
                            }
                            fragmentContextView.y.d();
                            l8c.E0().c(true);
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
        addView(b6Var, mgf.d(-1, -2.0f, 48, 96.0f, 3.0f, 96.0f, 0.0f));
        setOnClickListener(new View.OnClickListener(this) { // from class: ky4
            public final /* synthetic */ FragmentContextView b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                fh2 groupCall;
                int i32;
                long j;
                TL_stories.StoryItem t;
                byte b32 = b;
                boolean z = false;
                FragmentContextView fragmentContextView = this.b;
                switch (b32) {
                    case 0:
                        float[] fArr = FragmentContextView.Z0;
                        q22 q22Var = fragmentContextView.n;
                        h8c h8cVar2 = fragmentContextView.t0;
                        e eVar = fragmentContextView.h;
                        if (fragmentContextView.a0 == 2) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, h8cVar2, eVar.getParentActivity());
                            String M0 = xo6.M0(2131744285, null);
                            ef efVar = alertDialog$Builder.a;
                            efVar.V = M0;
                            if (eVar instanceof gq3) {
                                efVar.X = xo6.M0(2131744287, null);
                            } else {
                                TLRPC.Chat e = q22Var.e();
                                TLRPC.User j2 = q22Var.j();
                                if (e != null) {
                                    efVar.X = cn.W2(xo6.a0("StopLiveLocationAlertToGroupText", null, 2131744286, e.title));
                                } else if (j2 != null) {
                                    efVar.X = cn.W2(xo6.a0("StopLiveLocationAlertToUserText", null, 2131744284, uwc.k(j2, true)));
                                } else {
                                    efVar.X = xo6.M0(2131754073, null);
                                }
                            }
                            alertDialog$Builder.j(xo6.M0(2131744291, null), new jy4(fragmentContextView));
                            alertDialog$Builder.g(xo6.M0(2131752532, null), null);
                            alertDialog$Builder.o();
                            TextView textView = (TextView) efVar.d(-1);
                            if (textView != null) {
                                n9c.X(textView, l8c.k7, h8cVar2);
                                break;
                            }
                        } else {
                            MediaController.x().l(true, true, false, false);
                            break;
                        }
                        break;
                    case 1:
                        float[] fArr2 = FragmentContextView.Z0;
                        q22 q22Var2 = fragmentContextView.n;
                        h8c h8cVar3 = fragmentContextView.t0;
                        e eVar2 = fragmentContextView.h;
                        int i42 = fragmentContextView.a0;
                        if (i42 == 6) {
                            fn6 fn6Var = fn6.Q;
                            if (fn6Var != null) {
                                long j3 = fn6Var.b;
                                int i52 = fn6Var.e;
                                if (i52 != hwc.w0) {
                                    LaunchActivity launchActivity = LaunchActivity.O1;
                                    if (launchActivity != null) {
                                        launchActivity.P0(i52);
                                    }
                                }
                                e T = LaunchActivity.T();
                                if (T != null && (t = pq7.v1(i52).R1().t(fn6Var.c, j3)) != null) {
                                    t.dialogId = j3;
                                    T.getOrCreateStoryViewer(i52).E(i52, fragmentContextView.getContext(), t, null);
                                    break;
                                }
                            }
                        } else if (i42 == 0) {
                            fi7 fi7Var = MediaController.x().y0;
                            if (eVar2 != null && fi7Var != null) {
                                if (fi7Var.U3()) {
                                    Activity X = cn.X(fragmentContextView.getContext());
                                    if (X instanceof LaunchActivity) {
                                        new a50(X, h8cVar3).show();
                                        break;
                                    } else if (cn.G1(LaunchActivity.O1)) {
                                        new a50(LaunchActivity.O1, h8cVar3).show();
                                        break;
                                    }
                                } else if (fi7.E0(fi7Var.k) == (q22Var2 != null ? q22Var2.a() : 0L)) {
                                    fragmentContextView.n.l(fi7Var.i1(), 0, false, 0, true, 0);
                                    break;
                                } else {
                                    long E0 = fi7.E0(fi7Var.k);
                                    Bundle bundle = new Bundle();
                                    if (km3.B(E0)) {
                                        bundle.putInt("enc_id", (int) (E0 & 4294967295L));
                                    } else if (km3.D(E0)) {
                                        bundle.putLong("user_id", E0);
                                    } else {
                                        bundle.putLong("chat_id", -E0);
                                    }
                                    bundle.putInt("message_id", fi7Var.i1());
                                    eVar2.presentFragment(new yx1(bundle), eVar2 instanceof yx1);
                                    break;
                                }
                            }
                        } else if (i42 == 1) {
                            fragmentContextView.getContext().startActivity(new Intent(fragmentContextView.getContext(), (Class<?>) LaunchActivity.class).setAction("voip"));
                            break;
                        } else if (i42 == 2) {
                            int i6 = hwc.w0;
                            if (q22Var2 != null) {
                                j = q22Var2.a();
                                i32 = eVar2.getCurrentAccount();
                            } else {
                                if (sq6.g() == 1) {
                                    for (int i7 = 0; i7 < 4; i7++) {
                                        if (!sq6.f(i7).M.isEmpty()) {
                                            rq6 rq6Var = (rq6) sq6.f(i7).M.get(0);
                                            j = rq6Var.a;
                                            i32 = rq6Var.h.K1;
                                        }
                                    }
                                }
                                i32 = i6;
                                j = 0;
                            }
                            if (j != 0) {
                                fragmentContextView.k(sq6.f(i32).h(j));
                                break;
                            } else {
                                eVar2.showDialog(new x2b(fragmentContextView.getContext(), new jy4(fragmentContextView), h8cVar3));
                                break;
                            }
                        } else if (i42 != 3) {
                            if (i42 != 4) {
                                if (i42 == 5) {
                                    yx1 yx1Var = (yx1) eVar2;
                                    if (eVar2.getSendMessagesHelper().A(yx1Var.a()) != null) {
                                        q16 q16Var = new q16(fragmentContextView.getContext(), null, yx1Var, h8cVar3);
                                        q16Var.J0 = new n1(fragmentContextView, (byte) 22);
                                        eVar2.showDialog(q16Var);
                                        fragmentContextView.c(false);
                                        break;
                                    }
                                }
                            } else if (eVar2.getParentActivity() != null && (groupCall = q22Var2.getGroupCall()) != null) {
                                TLRPC.Chat N0 = eVar2.getMessagesController().N0(Long.valueOf(groupCall.c));
                                TLRPC.GroupCall groupCall2 = groupCall.b;
                                if (groupCall2 != null && !groupCall2.rtmp_stream) {
                                    z = true;
                                }
                                d8d.l(N0, null, false, Boolean.valueOf(z), eVar2.getParentActivity(), eVar2, eVar2.getAccountInstance());
                                break;
                            }
                        } else if (VoIPService.getSharedInstance() != null && (fragmentContextView.getContext() instanceof LaunchActivity)) {
                            yl5.O0((LaunchActivity) fragmentContextView.getContext(), k5.a(VoIPService.getSharedInstance().getAccount()), null, null, false, null);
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
                                fh2 fh2Var = sharedInstance.groupCall;
                                TLRPC.Chat chat = sharedInstance.getChat();
                                TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) fh2Var.d.f(sharedInstance.getSelfId());
                                if (groupCallParticipant != null && !groupCallParticipant.can_self_unmute && groupCallParticipant.muted && !hh2.w(14, chat)) {
                                }
                            }
                            boolean z2 = !sharedInstance.isMicMute();
                            fragmentContextView.S = z2;
                            sharedInstance.setMicMute(z2, false, true);
                            if (fragmentContextView.H.L(fragmentContextView.S ? 15 : 29)) {
                                boolean z3 = fragmentContextView.S;
                                vj9 vj9Var = fragmentContextView.H;
                                if (z3) {
                                    vj9Var.I(0);
                                } else {
                                    vj9Var.I(14);
                                }
                            }
                            fragmentContextView.y.d();
                            l8c.E0().c(true);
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
        q22 q22Var = this.n;
        if (q22Var != null) {
            byte b = 3;
            if (this.W && ((i = this.a0) == 1 || i == 3)) {
                return;
            }
            b();
            org.telegram.ui.ActionBar.e eVar = this.h;
            vpa A = eVar.getSendMessagesHelper().A(q22Var.a());
            View fragmentView = eVar.getFragmentView();
            if (!z && fragmentView != null && (fragmentView.getParent() == null || ((View) fragmentView.getParent()).getVisibility() != 0)) {
                z = true;
            }
            Dialog visibleDialog = eVar.getVisibleDialog();
            if ((j() || q22Var.p() || ((visibleDialog instanceof q16) && !((q16) visibleDialog).L)) && A != null) {
                A = null;
            }
            rp rpVar = this.x0;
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
                rpVar.d();
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.f = animatorSet2;
                animatorSet2.playTogether(ObjectAnimator.ofFloat(this, "topPadding", 0.0f));
                this.f.setDuration(220L);
                this.f.setInterpolator(m93.f);
                this.f.addListener(new ny4(this, b));
                this.f.start();
                return;
            }
            if (this.a0 != 5 && this.f != null && !z) {
                this.C0 = true;
                return;
            }
            r(5);
            if (z && this.V == 0.0f) {
                setTopPadding(cn.N(getStyleHeight()));
                uy4 uy4Var = this.s0;
                if (uy4Var != null) {
                    ((iya) uy4Var).b(true);
                    ((iya) this.s0).b(false);
                }
            }
            if (!this.W) {
                if (!z) {
                    AnimatorSet animatorSet3 = this.f;
                    if (animatorSet3 != null) {
                        animatorSet3.cancel();
                        this.f = null;
                    }
                    rpVar.d();
                    this.f = new AnimatorSet();
                    uy4 uy4Var2 = this.s0;
                    if (uy4Var2 != null) {
                        ((iya) uy4Var2).b(true);
                    }
                    this.f.playTogether(ObjectAnimator.ofFloat(this, "topPadding", cn.N(getStyleHeight())));
                    this.f.setDuration(200L);
                    this.f.addListener(new ny4(this, (byte) 4));
                    this.f.start();
                }
                this.W = true;
                setVisibility(0);
            }
            int i3 = this.T;
            int i4 = A.l;
            if (i3 != i4) {
                this.T = i4;
                this.d.b(cn.W2(xo6.a0("ImportUploading", null, 2131748861, Integer.valueOf(i4))), false);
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
        boolean z2 = eVar instanceof gq3;
        byte b = 0;
        boolean i = z2 ? sq6.g() != 0 : sq6.f(eVar.getCurrentAccount()).i(this.n.a());
        z04 z04Var = this.w0;
        if (!i) {
            this.v0 = -1;
            cn.r(z04Var);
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
                this.f.addListener(new ny4(this, (byte) 11));
                this.f.start();
                return;
            }
            return;
        }
        b();
        r(2);
        this.b.setImageDrawable(new nxa(getContext(), 1));
        if (z && this.V == 0.0f) {
            setTopPadding(cn.N(getStyleHeight()));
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
                animatorSet4.playTogether(ObjectAnimator.ofFloat(this, "topPadding", cn.N(getStyleHeight())));
                this.f.setDuration(200L);
                this.f.addListener(new ny4(this, b));
                this.f.start();
            }
            this.W = true;
            setVisibility(0);
        }
        if (!z2) {
            z04Var.run();
            f();
            return;
        }
        String M02 = xo6.M0(2131748476, null);
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < 4; i2++) {
            arrayList.addAll(sq6.f(i2).M);
        }
        if (arrayList.size() == 1) {
            rq6 rq6Var = (rq6) arrayList.get(0);
            long E0 = fi7.E0(rq6Var.h.k);
            boolean D = km3.D(E0);
            fi7 fi7Var = rq6Var.h;
            if (D) {
                G = uwc.k(pq7.v1(fi7Var.K1).a2(Long.valueOf(E0)), true);
                M0 = xo6.M0(2131753918, null);
            } else {
                TLRPC.Chat N0 = pq7.v1(fi7Var.K1).N0(Long.valueOf(-E0));
                G = N0 != null ? N0.title : "";
                M0 = xo6.M0(2131753917, null);
            }
        } else {
            G = xo6.G(arrayList.size(), "Chats", new Object[0]);
            M0 = xo6.M0(2131753916, null);
        }
        String format = String.format(M0, M02, G);
        int indexOf = format.indexOf(M02);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(format);
        int i3 = 0;
        while (i3 < 2) {
            qy4 qy4Var = this.d;
            TextView textView = i3 == 0 ? qy4Var.getTextView() : qy4Var.getNextTextView();
            if (textView != null) {
                textView.setEllipsize(TextUtils.TruncateAt.END);
            }
            i3++;
        }
        spannableStringBuilder.setSpan(new etc(cn.o(), l8c.u0(l8c.n7, this.t0)), indexOf, M02.length() + indexOf, 18);
        this.d.b(spannableStringBuilder, false);
    }

    @Override // f38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        VoIPService sharedInstance;
        TLRPC.GroupCallParticipant groupCallParticipant;
        if (i == j38.M4) {
            d(false);
            return;
        }
        if (i == j38.H2) {
            e(false);
            return;
        }
        int i3 = j38.O4;
        q22 q22Var = this.n;
        if (i == i3) {
            if (q22Var != null) {
                if (q22Var.a() == ((Long) objArr[0]).longValue()) {
                    f();
                    return;
                }
                return;
            }
            return;
        }
        if (i == j38.j2 || i == j38.i2 || i == j38.h2 || i == j38.E2) {
            int i4 = this.a0;
            if (i4 == 1 || i4 == 3 || i4 == 4) {
                a(false);
            }
            g(false);
            return;
        }
        int i5 = j38.w2;
        if (i == i5 || i == j38.x2 || i == j38.G2) {
            a(false);
            if (this.a0 != 3 || (sharedInstance = VoIPService.getSharedInstance()) == null || sharedInstance.groupCall == null) {
                return;
            }
            if (i == i5) {
                sharedInstance.registerStateListener(this);
            }
            int callState = sharedInstance.getCallState();
            if (callState == 1 || callState == 2 || callState == 6 || callState == 5 || this.y == null || (groupCallParticipant = (TLRPC.GroupCallParticipant) sharedInstance.groupCall.d.f(sharedInstance.getSelfId())) == null || groupCallParticipant.can_self_unmute || !groupCallParticipant.muted || hh2.w(14, sharedInstance.getChat())) {
                return;
            }
            sharedInstance.setMicMute(true, false, false);
            long uptimeMillis = SystemClock.uptimeMillis();
            this.y.dispatchTouchEvent(MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0));
            return;
        }
        if (i == j38.D2) {
            b();
            if (this.W && this.a0 == 4) {
                fh2 groupCall = q22Var.getGroupCall();
                if (groupCall != null && this.e != null) {
                    if (groupCall.k()) {
                        this.e.b(xo6.W(4, groupCall.b.schedule_date, true), false);
                    } else {
                        TLRPC.GroupCall groupCall2 = groupCall.b;
                        int i6 = groupCall2.participants_count;
                        qy4 qy4Var = this.e;
                        boolean z = groupCall2.rtmp_stream;
                        if (i6 == 0) {
                            qy4Var.b(xo6.M0(z ? 2131742978 : 2131748250, null), false);
                        } else {
                            qy4Var.b(xo6.G(i6, z ? "ViewersWatching" : "Participants", new Object[0]), false);
                        }
                    }
                }
                o(true);
                return;
            }
            return;
        }
        if (i == j38.x1) {
            int i7 = this.a0;
            if (i7 == 1 || i7 == 3 || i7 == 4) {
                a(false);
            }
            c(false);
            return;
        }
        if (i == j38.S4) {
            q(true);
            return;
        }
        int i8 = j38.W4;
        ge1 ge1Var = this.a;
        if (i == i8) {
            if (VoIPService.getSharedInstance() == null || VoIPService.getSharedInstance().isMicMute()) {
                this.Q0 = 0.0f;
            } else {
                this.Q0 = Math.min(8500.0f, ((Float) objArr[0]).floatValue() * 4000.0f) / 8500.0f;
            }
            if (VoIPService.getSharedInstance() != null) {
                l8c.E0().a(Math.max(this.P0, this.Q0));
                ge1Var.f(Math.max(this.P0, this.Q0));
                return;
            }
            return;
        }
        if (i != j38.X4) {
            if (i == j38.g2 && this.a0 == 0) {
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
            l8c.E0().a(Math.max(this.P0, this.Q0));
            ge1Var.f(Math.max(this.P0, this.Q0));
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
        vy4 vy4Var;
        fi7 fi7Var;
        if (this.r != null) {
            if (!this.U0 || getVisibility() == 0) {
                int i2 = this.a0;
                float f12 = 1.0f;
                if (i2 == 3 || i2 == 1) {
                    l8c.E0().c(this.S0);
                    this.a.h(this.S0);
                    getStyleHeight();
                    Typeface typeface = cn.a;
                    r E0 = l8c.E0();
                    float measuredWidth = getMeasuredWidth();
                    float measuredHeight = getMeasuredHeight();
                    Paint paint = E0.m;
                    int i3 = 0;
                    while (true) {
                        vy4[] vy4VarArr = E0.a;
                        if (i3 >= vy4VarArr.length) {
                            break;
                        }
                        vy4 vy4Var2 = vy4VarArr[i3];
                        int i4 = vy4Var2.i;
                        if (i4 == 0) {
                            if (vy4Var2.j != l8c.v0(null, vy4Var2.m, false) || vy4Var2.k != l8c.v0(null, vy4Var2.n, false)) {
                                vy4Var2.a();
                            }
                        } else if (i4 == 1) {
                            if (vy4Var2.j != l8c.v0(null, vy4Var2.o, false) || vy4Var2.k != l8c.v0(null, vy4Var2.p, false)) {
                                vy4Var2.a();
                            }
                        } else if (i4 == 3 && (vy4Var2.j != l8c.v0(null, vy4Var2.q, false) || vy4Var2.k != l8c.v0(null, vy4Var2.r, false))) {
                            vy4Var2.a();
                        }
                        i3++;
                    }
                    boolean z5 = E0.l.size() > 0;
                    if (0.0f <= measuredHeight) {
                        vy4 vy4Var3 = E0.b;
                        if (vy4Var3 != null && (vy4Var = E0.c) != null) {
                            int i5 = vy4Var.i;
                            int i6 = vy4Var3.i;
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
                                                vy4 vy4Var4 = E0.b;
                                                if (vy4Var4 == null) {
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
                                                    Matrix matrix = vy4Var4.h;
                                                    z3 = z2;
                                                    int i9 = vy4Var4.i;
                                                    if (i9 == 2) {
                                                        f5 = measuredWidth;
                                                        z4 = z;
                                                    } else {
                                                        float f26 = vy4Var4.e;
                                                        if (f26 == f24 || vy4Var4.f >= f26) {
                                                            SecureRandom secureRandom = Utilities.b;
                                                            f8 = f25;
                                                            vy4Var4.e = secureRandom.nextInt(700) + 500;
                                                            vy4Var4.f = f24;
                                                            if (vy4Var4.a == -1.0f) {
                                                                z4 = z;
                                                                if (i9 == 3) {
                                                                    f5 = measuredWidth;
                                                                    f9 = 100.0f;
                                                                    vy4Var4.a = yz6.b(secureRandom.nextInt(100), 0.05f, 100.0f, -0.3f);
                                                                    vy4Var4.b = yz6.b(secureRandom.nextInt(100), 0.05f, 100.0f, 0.7f);
                                                                } else {
                                                                    f5 = measuredWidth;
                                                                    f9 = 100.0f;
                                                                    if (i9 == 0) {
                                                                        vy4Var4.a = yz6.b(secureRandom.nextInt(100), 0.2f, 100.0f, -0.3f);
                                                                        vy4Var4.b = yz6.b(secureRandom.nextInt(100), 0.3f, 100.0f, 0.7f);
                                                                    } else {
                                                                        vy4Var4.a = y50.B(secureRandom.nextInt(100), 100.0f, 0.2f, 1.1f);
                                                                        vy4Var4.b = (secureRandom.nextInt(100) * 4.0f) / 100.0f;
                                                                    }
                                                                }
                                                            } else {
                                                                f5 = measuredWidth;
                                                                z4 = z;
                                                                f9 = 100.0f;
                                                            }
                                                            vy4Var4.c = vy4Var4.a;
                                                            vy4Var4.d = vy4Var4.b;
                                                            if (i9 == 3) {
                                                                vy4Var4.a = yz6.b(secureRandom.nextInt(100), 0.05f, f9, -0.3f);
                                                                vy4Var4.b = yz6.b(secureRandom.nextInt(100), 0.05f, f9, 0.7f);
                                                            } else if (i9 == 0) {
                                                                vy4Var4.a = yz6.b(secureRandom.nextInt(100), 0.2f, f9, -0.3f);
                                                                vy4Var4.b = yz6.b(secureRandom.nextInt(100), 0.3f, f9, 0.7f);
                                                            } else {
                                                                vy4Var4.a = y50.B(secureRandom.nextInt(100), f9, 0.2f, 1.1f);
                                                                vy4Var4.b = (secureRandom.nextInt(100) * 4.0f) / f9;
                                                            }
                                                        } else {
                                                            f8 = f25;
                                                            f5 = measuredWidth;
                                                            z4 = z;
                                                        }
                                                        float f27 = j;
                                                        float f28 = (f27 * 0.02f * f8) + (f27 * f3) + vy4Var4.f;
                                                        vy4Var4.f = f28;
                                                        float f29 = vy4Var4.e;
                                                        if (f28 > f29) {
                                                            vy4Var4.f = f29;
                                                            f28 = f29;
                                                        }
                                                        float interpolation = m93.g.getInterpolation(f28 / f29);
                                                        float f30 = i8;
                                                        float f31 = vy4Var4.c;
                                                        float f32 = ((((vy4Var4.a - f31) * interpolation) + f31) * f30) - 200.0f;
                                                        float f33 = vy4Var4.d;
                                                        float f34 = ((((vy4Var4.b - f33) * interpolation) + f33) * i7) - 200.0f;
                                                        float f35 = (f30 / 400.0f) * ((i9 == 0 || i9 == 3) ? 3.0f : 1.5f);
                                                        matrix.reset();
                                                        matrix.postTranslate(f32, f34);
                                                        matrix.postScale(f35, f35, f32 + 200.0f, f34 + 200.0f);
                                                        vy4Var4.g.setLocalMatrix(matrix);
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
                                                vy4 vy4Var5 = E0.c;
                                                if (vy4Var5 == null) {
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
                                                    vy4Var5.b(paint);
                                                    f3 = f12;
                                                    z3 = z2;
                                                    f5 = measuredWidth;
                                                    z4 = z;
                                                    f6 = 0.0f;
                                                }
                                            }
                                            if (i != 1) {
                                                paint.setAlpha(j38.d4);
                                            } else if (z4) {
                                                paint.setAlpha(j38.d4);
                                            } else {
                                                paint.setAlpha((int) (255.0f * f7));
                                            }
                                            if (i == 1 && z4) {
                                                E0.n.rewind();
                                                f10 = f2;
                                                float f36 = f6;
                                                float f37 = f5;
                                                E0.n.addCircle(f5 - cn.M(18.0f), ds1.x(measuredHeight, f10, 2.0f, f10), rl4.h(f37, f36, 1.1f, f7), Path.Direction.CW);
                                                canvas.save();
                                                canvas.clipPath(E0.n);
                                                measuredWidth = f37;
                                                j2 = j;
                                                f11 = 0.0f;
                                                canvas.drawRoundRect(f36, f10, measuredWidth, measuredHeight, cn.M(18.0f), cn.M(18.0f), paint);
                                                canvas.restore();
                                            } else {
                                                j2 = j;
                                                f10 = f2;
                                                measuredWidth = f5;
                                                f11 = 0.0f;
                                                canvas.drawRoundRect(f6, f10, measuredWidth, measuredHeight, cn.M(18.0f), cn.M(18.0f), paint);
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
                if (this.a0 == 0 && (fi7Var = MediaController.x().y0) != null) {
                    float f38 = -cn.O(f);
                    float V1 = cn.V1(f38, cn.O(f) + getMeasuredWidth(), fi7Var.b0);
                    float measuredHeight2 = getMeasuredHeight();
                    float O = measuredHeight2 - cn.O(2.0f);
                    int u0 = l8c.u0(l8c.Ql, this.t0);
                    Paint paint2 = this.T0;
                    paint2.setColor(u0);
                    canvas.drawRoundRect(f38, O, V1, measuredHeight2, cn.O(f), cn.O(f), paint2);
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
        fn6 fn6Var = fn6.Q;
        rp rpVar = this.x0;
        byte b = 6;
        if (fn6Var != null) {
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
                rpVar.d();
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.f = animatorSet2;
                animatorSet2.playTogether(ObjectAnimator.ofFloat(this, "topPadding", 0.0f));
                this.f.setDuration(220L);
                this.f.setInterpolator(m93.f);
                this.f.addListener(new ny4(this, b));
                this.f.start();
                return;
            }
            r(6);
            if (this.W) {
                setTopPadding(cn.N(getStyleHeight()));
                setVisibility(0);
            } else {
                if (z) {
                    setTopPadding(cn.N(getStyleHeight()));
                    n();
                } else {
                    AnimatorSet animatorSet3 = this.f;
                    if (animatorSet3 != null) {
                        animatorSet3.cancel();
                        this.f = null;
                    }
                    this.f = new AnimatorSet();
                    this.y0.d();
                    this.f.playTogether(ObjectAnimator.ofFloat(this, "topPadding", cn.N(getStyleHeight())));
                    this.f.setDuration(220L);
                    this.f.setInterpolator(m93.f);
                    this.f.addListener(new ny4(this, (byte) 7));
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
                    rpVar.d();
                    AnimatorSet animatorSet5 = new AnimatorSet();
                    this.f = animatorSet5;
                    animatorSet5.playTogether(ObjectAnimator.ofFloat(this, "topPadding", 0.0f));
                    this.f.setDuration(220L);
                    this.f.setInterpolator(m93.f);
                    this.f.addListener(new ny4(this, (byte) 5));
                    this.f.start();
                }
            } else if (z2 && this.a0 == -1) {
                this.W = false;
                setVisibility(8);
            }
        }
        fn6 fn6Var2 = fn6.Q;
        if (fn6Var2 == null || this.a0 != 6) {
            return;
        }
        qy4 qy4Var = this.d;
        TLRPC.GroupCall groupCall = fn6Var2.s;
        qy4Var.setText(xo6.H(',', "LiveStoryTopPanelWatching", Math.max(1, groupCall != null ? groupCall.participants_count : 0)));
    }

    public final void f() {
        int i;
        TLRPC.User user;
        int i2;
        String format;
        q22 q22Var = this.n;
        if (q22Var == null || this.d == null) {
            return;
        }
        b();
        long a = q22Var.a();
        int currentAccount = this.h.getCurrentAccount();
        ArrayList arrayList = (ArrayList) sq6.f(currentAccount).c.f(a);
        byte b = 2;
        if (!this.u0) {
            sq6 f = sq6.f(currentAccount);
            mv6 mv6Var = f.K;
            if (mv6Var.h(a) < 0) {
                mv6Var.k(a, Boolean.TRUE);
                TLMethod_messages_getRecentLocations tLMethod_messages_getRecentLocations = new TLMethod_messages_getRecentLocations();
                tLMethod_messages_getRecentLocations.peer = f.getMessagesController().m1(a);
                tLMethod_messages_getRecentLocations.limit = 100;
                f.getConnectionsManager().sendRequest(tLMethod_messages_getRecentLocations, new xz2(f, a, b));
            }
            this.u0 = true;
        }
        if (arrayList != null) {
            long e = hwc.h(currentAccount).e();
            int currentTime = ConnectionsManager.getInstance(currentAccount).getCurrentTime();
            user = null;
            i2 = 0;
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                TLRPC.Message message = (TLRPC.Message) arrayList.get(i3);
                TLRPC.MessageMedia messageMedia = message.media;
                if (messageMedia != null && message.date + messageMedia.period > currentTime) {
                    long F1 = fi7.F1(message.from_id);
                    if (user == null && F1 != e) {
                        user = pq7.v1(currentAccount).a2(Long.valueOf(F1));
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
            String M0 = xo6.M0(2131748476, null);
            if (i2 == 0) {
                format = M0;
            } else {
                int i4 = i2 - 1;
                if (!sq6.f(currentAccount).i(a)) {
                    int i5 = i;
                    if (i4 != 0) {
                        String k = uwc.k(user, true);
                        String G = xo6.G(i4, "AndOther", new Object[i5]);
                        Object[] objArr = new Object[3];
                        objArr[i5] = M0;
                        objArr[1] = k;
                        objArr[2] = G;
                        format = String.format("%1$s - %2$s %3$s", objArr);
                    } else {
                        String k2 = uwc.k(user, true);
                        Object[] objArr2 = new Object[2];
                        objArr2[i5] = M0;
                        objArr2[1] = k2;
                        format = String.format("%1$s - %2$s", objArr2);
                    }
                } else if (i4 == 0) {
                    String M02 = xo6.M0(2131752107, null);
                    Object[] objArr3 = new Object[2];
                    objArr3[i] = M0;
                    objArr3[1] = M02;
                    format = String.format("%1$s - %2$s", objArr3);
                } else if (i4 != 1 || user == null) {
                    String M03 = xo6.M0(2131752107, null);
                    int i6 = i;
                    String G2 = xo6.G(i4, "AndOther", new Object[i6]);
                    Object[] objArr4 = new Object[3];
                    objArr4[i6] = M0;
                    objArr4[1] = M03;
                    objArr4[2] = G2;
                    format = String.format("%1$s - %2$s %3$s", objArr4);
                } else {
                    Object[] objArr5 = new Object[1];
                    objArr5[i] = uwc.k(user, true);
                    String a0 = xo6.a0("SharingYouAndOtherName", null, 2131744921, objArr5);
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
                qy4 qy4Var = this.d;
                TextView textView = i7 == 0 ? qy4Var.getTextView() : qy4Var.getNextTextView();
                if (textView != null) {
                    textView.setEllipsize(TextUtils.TruncateAt.END);
                }
                i7++;
            }
            if (indexOf >= 0) {
                spannableStringBuilder.setSpan(new etc(cn.o(), l8c.u0(l8c.n7, this.t0)), indexOf, M0.length() + indexOf, 18);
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
        fi7 fi7Var = MediaController.x().y0;
        View fragmentView = this.h.getFragmentView();
        boolean z3 = (z || fragmentView == null || (fragmentView.getParent() != null && ((View) fragmentView.getParent()).getVisibility() == 0)) ? z : true;
        boolean z4 = this.W;
        rp rpVar = this.x0;
        if (fi7Var == null || fi7Var.i1() == 0 || fi7.X4(fi7Var.k)) {
            this.U = null;
            boolean z5 = (!this.d0 || VoIPService.getSharedInstance() == null || VoIPService.getSharedInstance().isHangingUp() || VoIPService.getSharedInstance().getCallState() == 15 || fn5.d()) ? false : true;
            boolean z6 = z5;
            z6 = z5;
            if (!j() && !z5) {
                q22 q22Var = this.n;
                z6 = z5;
                if (q22Var != null) {
                    z6 = z5;
                    if (!fn5.d()) {
                        fh2 groupCall = q22Var.getGroupCall();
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
            rpVar.d();
            AnimatorSet animatorSet2 = new AnimatorSet();
            this.f = animatorSet2;
            animatorSet2.playTogether(ObjectAnimator.ofFloat(this, "topPadding", 0.0f));
            this.f.setDuration(200L);
            uy4 uy4Var = this.s0;
            if (uy4Var != null) {
                ((iya) uy4Var).b(true);
            }
            this.f.addListener(new ny4(this, z2 ? 1 : 0));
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
            setTopPadding(cn.N(getStyleHeight()));
            uy4 uy4Var2 = this.s0;
            if (uy4Var2 != null) {
                ((iya) uy4Var2).b(true);
                ((iya) this.s0).b(false);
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
                rpVar.d();
                this.f = new AnimatorSet();
                uy4 uy4Var3 = this.s0;
                if (uy4Var3 != null) {
                    ((iya) uy4Var3).b(true);
                }
                this.f.playTogether(ObjectAnimator.ofFloat(this, "topPadding", cn.N(getStyleHeight())));
                this.f.setDuration(200L);
                this.f.addListener(new ny4(this, b));
                this.f.start();
            }
            this.W = true;
            setVisibility(0);
        }
        boolean G = MediaController.x().G();
        mw8 mw8Var = this.c;
        if (G) {
            mw8Var.a(false, !z3);
            this.b.setContentDescription(xo6.M0(2131754925, null));
        } else {
            mw8Var.a(true, !z3);
            this.b.setContentDescription(xo6.M0(2131754926, null));
        }
        if (this.U == fi7Var && i2 == 0) {
            return;
        }
        this.U = fi7Var;
        if (fi7.d5(fi7Var.k) || this.U.s4()) {
            this.c0 = false;
            t7 t7Var2 = this.J;
            if (t7Var2 != null) {
                t7Var2.setAlpha(1.0f);
                this.J.setEnabled(true);
            }
            this.d.setPadding(0, 0, cn.M(44.0f) + this.Q, 0);
            spannableStringBuilder = new SpannableStringBuilder(rl4.r(fi7Var.A1(true), " ", fi7Var.C1(true)));
            int i3 = 0;
            while (i3 < 2) {
                qy4 qy4Var = this.d;
                TextView textView = i3 == 0 ? qy4Var.getTextView() : qy4Var.getNextTextView();
                if (textView != null) {
                    textView.setEllipsize(TextUtils.TruncateAt.MIDDLE);
                }
                i3++;
            }
            q(false);
        } else {
            this.c0 = true;
            if (this.J != null) {
                double P0 = fi7Var.P0();
                t7 t7Var3 = this.J;
                if (P0 >= 600.0d) {
                    t7Var3.setAlpha(1.0f);
                    this.J.setEnabled(true);
                    this.d.setPadding(0, 0, cn.M(44.0f) + this.Q, 0);
                    q(false);
                } else {
                    t7Var3.setAlpha(0.0f);
                    this.J.setEnabled(false);
                    this.d.setPadding(0, 0, this.Q, 0);
                }
            } else {
                this.d.setPadding(0, 0, this.Q, 0);
            }
            spannableStringBuilder = new SpannableStringBuilder(rl4.r(fi7Var.A1(true), " - ", fi7Var.C1(true)));
            int i4 = 0;
            while (i4 < 2) {
                qy4 qy4Var2 = this.d;
                TextView textView2 = i4 == 0 ? qy4Var2.getTextView() : qy4Var2.getNextTextView();
                if (textView2 != null) {
                    textView2.setEllipsize(TextUtils.TruncateAt.END);
                }
                i4++;
            }
        }
        spannableStringBuilder.setSpan(new etc(cn.o(), l8c.u0(l8c.n7, this.t0)), 0, fi7Var.A1(true).length(), 18);
        this.d.b(spannableStringBuilder, !z3 && z4 && this.c0);
    }

    public ge1 getCapsuleBlobDrawable() {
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
        int i = l8c.d5;
        h8c h8cVar = this.t0;
        t7 t7Var = new t7(context, null, 0, l8c.u0(i, h8cVar), false, this.t0);
        this.J = t7Var;
        if (t7Var.getIconView() != null) {
            n9c.s(this.J.getIconView(), i, h8cVar, PorterDuff.Mode.SRC_IN);
        }
        this.J.setAdditionalYOffset(cn.M(30.0f));
        this.J.setLongClickEnabled(false);
        this.J.setVisibility(8);
        this.J.setTag(null);
        this.J.setShowSubmenuByMove(false);
        this.J.setContentDescription(xo6.M0(2131754800, null));
        this.J.setDelegate(new jy4(this));
        t7 t7Var2 = this.J;
        j8b j8bVar = new j8b();
        this.K = j8bVar;
        t7Var2.setIcon(j8bVar);
        float[] fArr = {1.0f, 1.5f, 2.0f};
        x7 x7Var = new x7(getContext(), h8cVar);
        this.L = x7Var;
        x7Var.setRoundRadiusDp(6.0f);
        this.L.setDrawShadow(true);
        this.L.setOnValueChange(new pc2(this, (byte) 29));
        r7 A = this.J.A(0, R.drawable.msg_speed_slow, xo6.M0(2131744716, null));
        r7[] r7VarArr = this.M;
        r7VarArr[0] = A;
        r7VarArr[1] = this.J.A(1, R.drawable.msg_speed_normal, xo6.M0(2131744717, null));
        r7VarArr[2] = this.J.A(2, R.drawable.msg_speed_medium, xo6.M0(2131744718, null));
        r7VarArr[3] = this.J.A(3, R.drawable.msg_speed_fast, xo6.M0(2131744720, null));
        byte b = 4;
        r7VarArr[4] = this.J.A(4, R.drawable.msg_speed_veryfast, xo6.M0(2131744714, null));
        r7VarArr[5] = this.J.A(5, R.drawable.msg_speed_superfast, xo6.M0(2131744715, null));
        if (cn.p >= 3.0f) {
            this.J.setPadding(0, 1, 0, 0);
        }
        this.J.setAdditionalXOffset(cn.M(8.0f));
        addView(this.J, mgf.d(36, 36.0f, 53, 0.0f, 0.0f, 36.0f, 0.0f));
        this.J.setOnClickListener(new yk3(this, fArr, (byte) 14));
        this.J.setOnLongClickListener(new av(this, b));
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

    public final void k(rq6 rq6Var) {
        if (rq6Var != null) {
            org.telegram.ui.ActionBar.e eVar = this.h;
            if (eVar.getParentActivity() instanceof LaunchActivity) {
                LaunchActivity launchActivity = (LaunchActivity) eVar.getParentActivity();
                launchActivity.P0(rq6Var.h.K1);
                eq6 eq6Var = new eq6(2);
                eq6Var.O0(rq6Var.h);
                eq6Var.P0 = new l32((Object) rq6Var, fi7.E0(rq6Var.h.k), (byte) 6);
                launchActivity.u0(eq6Var);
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
            a0 = xo6.M0(2131753855, null);
            if (Math.abs(f - 2.0f) < 0.05f) {
                i = R.raw.speed_2to1;
            }
        } else if (z && i(f2, 1.5f) && i(f, 1.0f)) {
            a0 = xo6.a0("AudioSpeedCustom", null, 2131753857, j8b.a(f2));
            i = R.raw.speed_1to15;
        } else if (z && i(f2, 2.0f) && i(f, 1.5f)) {
            a0 = xo6.M0(2131753856, null);
            i = R.raw.speed_15to2;
        } else {
            a0 = xo6.a0("AudioSpeedCustom", null, 2131753857, j8b.a(f2));
        }
        d61.b0(this.h).Q(i, 36, a0).j();
    }

    public final void m() {
        qra qraVar = this.O0;
        if (qraVar != null) {
            qraVar.a();
            this.O0 = null;
        }
        for (int i = 0; i < 4; i++) {
            g38[] g38VarArr = this.N0;
            g38 g38Var = g38VarArr[i];
            if (g38Var != null) {
                g38Var.a();
                g38VarArr[i] = null;
            }
        }
    }

    public final void n() {
        jh1 jh1Var = this.R;
        if (jh1Var == null || jh1Var.g < 1.0f) {
            this.R0 = true;
        } else {
            this.R0 = false;
            cn.h3(new my4(this, (byte) 0), 150L);
        }
    }

    public final void o(boolean z) {
        fh2 fh2Var;
        int i;
        TLRPC.User user;
        ValueAnimator valueAnimator;
        b();
        if (!z && (valueAnimator = this.e0.a.f) != null) {
            valueAnimator.cancel();
            this.e0.a.f = null;
        }
        cf0 cf0Var = this.e0.a;
        if (cf0Var.f != null) {
            cf0Var.g = true;
            return;
        }
        int i2 = this.a0;
        int i3 = this.q0;
        q22 q22Var = this.n;
        if (i2 == 4) {
            if (q22Var != null) {
                fh2Var = q22Var.getGroupCall();
                i3 = this.h.getCurrentAccount();
            } else {
                fh2Var = null;
            }
            i = i3;
            user = null;
        } else if (VoIPService.getSharedInstance() != null) {
            fh2Var = VoIPService.getSharedInstance().groupCall;
            user = q22Var != null ? null : VoIPService.getSharedInstance().getUser();
            i = VoIPService.getSharedInstance().getAccount();
        } else {
            fh2Var = null;
            i = i3;
            user = null;
        }
        if (fh2Var != null) {
            ArrayList arrayList = fh2Var.e;
            int size = arrayList.size();
            for (int i4 = 0; i4 < 3; i4++) {
                df0 df0Var = this.e0;
                if (i4 < size) {
                    df0Var.b(i4, i, (TLObject) arrayList.get(i4));
                } else {
                    df0Var.b(i4, i, null);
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
        if (this.a0 != 4 || fh2Var == null) {
            return;
        }
        int min = fh2Var.b.rtmp_stream ? 0 : Math.min(3, fh2Var.e.size());
        int i7 = (min == 0 ? 10 : ds1.i(min, 1, 24, 52)) + 3;
        qy4 qy4Var = this.d;
        if (z) {
            int i8 = ((FrameLayout.LayoutParams) qy4Var.getLayoutParams()).leftMargin;
            if (cn.M(i7) != i8) {
                float translationX = (this.d.getTranslationX() + i8) - cn.M(r2);
                this.d.setTranslationX(translationX);
                this.e.setTranslationX(translationX);
                ViewPropertyAnimator duration = this.d.animate().translationX(0.0f).setDuration(220L);
                m93 m93Var = m93.f;
                duration.setInterpolator(m93Var);
                this.e.animate().translationX(0.0f).setDuration(220L).setInterpolator(m93Var);
            }
        } else {
            qy4Var.animate().cancel();
            this.e.animate().cancel();
            this.d.setTranslationX(0.0f);
            this.e.setTranslationX(0.0f);
        }
        float f = i7;
        this.d.setLayoutParams(mgf.d(-1, 20.0f, 51, f, 5.0f, fh2Var.k() ? 90 : 36, 0.0f));
        this.e.setLayoutParams(mgf.d(-1, 20.0f, 51, f, 25.0f, fh2Var.k() ? 90 : 36, 0.0f));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        m();
        if (this.r0) {
            qra qraVar = new qra(j38.e(), this);
            qraVar.b(j38.M4);
            qraVar.b(j38.O4);
            this.O0 = qraVar;
            d(true);
        } else {
            for (int i = 0; i < 4; i++) {
                qra qraVar2 = new qra(j38.f(i), this);
                qraVar2.b(j38.h2);
                qraVar2.b(j38.i2);
                qraVar2.b(j38.j2);
                qraVar2.b(j38.x2);
                qraVar2.b(j38.D2);
                qraVar2.b(j38.x1);
                qraVar2.b(j38.H2);
                qraVar2.b(j38.g2);
                this.N0[i] = qraVar2;
                GroupCallMessagesController.getInstance(i).subscribeToCallMessages(0L, this);
            }
            qra qraVar3 = new qra(j38.e(), this);
            qraVar3.b(j38.S4);
            qraVar3.b(j38.w2);
            qraVar3.b(j38.E2);
            qraVar3.b(j38.X4);
            qraVar3.b(j38.W4);
            qraVar3.b(j38.G2);
            this.O0 = qraVar3;
            if (fn6.Q != null) {
                e(true);
            } else if (VoIPService.getSharedInstance() == null || VoIPService.getSharedInstance().isHangingUp() || VoIPService.getSharedInstance().getCallState() == 15 || fn5.d()) {
                q22 q22Var = this.n;
                if (q22Var != null && this.h.getSendMessagesHelper().A(q22Var.a()) != null && !j()) {
                    c(true);
                } else if (q22Var == null || q22Var.getGroupCall() == null || !q22Var.getGroupCall().A() || fn5.d() || j()) {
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
            ArrayList arrayList = l8c.E0().l;
            if (!arrayList.contains(this)) {
                arrayList.add(this);
            }
            ge1 ge1Var = this.a;
            if (!ge1Var.u) {
                ge1Var.u = true;
                ge1Var.t = SystemClock.elapsedRealtime();
                zl2.e().a(60, ge1Var.F);
            }
            if (VoIPService.getSharedInstance() != null) {
                VoIPService.getSharedInstance().registerStateListener(this);
            }
            boolean z = VoIPService.getSharedInstance() != null && VoIPService.getSharedInstance().isMicMute();
            if (this.S != z && this.y != null) {
                this.S = z;
                this.H.L(z ? 15 : 29);
                vj9 vj9Var = this.H;
                vj9Var.J(vj9Var.f - 1, false, true);
                this.y.invalidate();
            }
        } else if (i2 == 4 && !this.o0) {
            this.o0 = true;
            this.p0.run();
        }
        if (this.W && this.V == 0.0f) {
            setTopPadding(cn.N(getStyleHeight()));
        }
        this.P0 = 0.0f;
        this.Q0 = 0.0f;
    }

    @Override // org.telegram.messenger.voip.VoIPService.StateListener
    public final void onAudioSettingsChanged() {
        boolean z = VoIPService.getSharedInstance() != null && VoIPService.getSharedInstance().isMicMute();
        boolean z2 = this.S;
        ge1 ge1Var = this.a;
        if (z2 != z) {
            this.S = z;
            this.H.L(z ? 15 : 29);
            vj9 vj9Var = this.H;
            vj9Var.J(vj9Var.f - 1, false, true);
            this.y.invalidate();
            l8c.E0().c(this.W);
            ge1Var.h(this.W);
        }
        if (this.S) {
            this.Q0 = 0.0f;
            l8c.E0().a(0.0f);
            ge1Var.f(0.0f);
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
            cn.r(this.p0);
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
            r E0 = l8c.E0();
            ArrayList arrayList = E0.l;
            arrayList.remove(this);
            if (arrayList.isEmpty()) {
                E0.d = E0.b;
                E0.b = null;
                E0.c = null;
            }
            ge1 ge1Var = this.a;
            if (ge1Var.u) {
                ge1Var.u = false;
                zl2.e().h(ge1Var.F);
            }
        }
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().unregisterStateListener(this);
        }
        this.S0 = false;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, cn.N(getStyleHeight()));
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
                this.X0.c(new ty4(this.s, groupCallMessage), true);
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
        fh2 fh2Var;
        b();
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            int i = this.a0;
            if (i == 1 || i == 3) {
                int callState = sharedInstance.getCallState();
                if (!sharedInstance.isSwitchingStream() && (callState == 1 || callState == 2 || callState == 6 || callState == 5)) {
                    this.d.b(xo6.M0(2131742834, null), false);
                    return;
                }
                if (sharedInstance.isConference() && (fh2Var = sharedInstance.groupCall) != null) {
                    if (fh2Var.e.size() <= 1) {
                        this.d.b(xo6.M0(2131751746, null), false);
                        return;
                    }
                    StringBuilder sb = new StringBuilder();
                    for (int i2 = 0; i2 < Math.min(3, sharedInstance.groupCall.e.size()); i2++) {
                        if (i2 > 0) {
                            sb.append(", ");
                        }
                        sb.append(km3.r(sharedInstance.getAccount(), km3.n(((TLRPC.GroupCallParticipant) sharedInstance.groupCall.e.get(i2)).peer)));
                    }
                    if (sharedInstance.groupCall.e.size() > 3) {
                        sb.append(" ");
                        sb.append(xo6.G(sharedInstance.groupCall.e.size() - 3, "AndOther", new Object[0]));
                    }
                    this.d.b(sb.toString(), false);
                    return;
                }
                TLRPC.Chat chat = sharedInstance.getChat();
                q22 q22Var = this.n;
                if (chat == null) {
                    if (sharedInstance.getUser() != null) {
                        TLRPC.User user = sharedInstance.getUser();
                        if (q22Var == null || q22Var.j() == null || q22Var.j().id != user.id) {
                            this.d.setText(j03.m(0, user.first_name, user.last_name));
                            return;
                        } else {
                            this.d.setText(xo6.M0(2131745604, null));
                            return;
                        }
                    }
                    return;
                }
                if (!TextUtils.isEmpty(sharedInstance.groupCall.b.title)) {
                    this.d.b(sharedInstance.groupCall.b.title, false);
                    return;
                }
                if (q22Var == null || q22Var.e() == null || q22Var.e().id != sharedInstance.getChat().id) {
                    this.d.b(sharedInstance.getChat().title, false);
                    return;
                }
                TLRPC.Chat e = q22Var.e();
                if (VoIPService.hasRtmpStream()) {
                    this.d.b(xo6.M0(2131742890, null), false);
                    return;
                }
                boolean W = hh2.W(e);
                qy4 qy4Var = this.d;
                if (W) {
                    qy4Var.b(xo6.M0(2131742890, null), false);
                } else {
                    qy4Var.b(xo6.M0(2131742749, null), false);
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
            h8c h8cVar = this.t0;
            if (z2 || Math.abs(y - Z0[i]) >= 0.05f) {
                r7 r7Var = r7VarArr[i];
                int i2 = l8c.y8;
                r7Var.a(l8c.u0(i2, h8cVar), l8c.u0(i2, h8cVar));
            } else {
                r7 r7Var2 = r7VarArr[i];
                int i3 = l8c.zi;
                r7Var2.a(l8c.u0(i3, h8cVar), l8c.u0(i3, h8cVar));
            }
            i++;
        }
    }

    public final void r(int i) {
        qy4 qy4Var;
        qy4 qy4Var2;
        qy4 qy4Var3;
        qy4 qy4Var4;
        if (this.a0 == i) {
            return;
        }
        b();
        int i2 = this.a0;
        ge1 ge1Var = this.a;
        int i3 = 0;
        if (i2 == 3 || i2 == 1) {
            r E0 = l8c.E0();
            ArrayList arrayList = E0.l;
            arrayList.remove(this);
            if (arrayList.isEmpty()) {
                E0.d = E0.b;
                E0.b = null;
                E0.c = null;
            }
            if (ge1Var.u) {
                ge1Var.u = false;
                zl2.e().h(ge1Var.F);
            }
            if (VoIPService.getSharedInstance() != null) {
                VoIPService.getSharedInstance().unregisterStateListener(this);
            }
            os9 os9Var = this.X0;
            if (os9Var != null) {
                os9Var.c(null, true);
            }
        }
        this.a0 = i;
        this.r.setWillNotDraw(i != 4);
        if (i != 4) {
            this.k0 = false;
        }
        df0 df0Var = this.e0;
        if (df0Var != null) {
            df0Var.setStyle(this.a0);
            this.e0.setLayoutParams(mgf.e(j38.s1, getStyleHeight(), 51));
        }
        this.r.setLayoutParams(mgf.d(-1, getStyleHeight(), 51, 0.0f, 0.0f, 0.0f, 0.0f));
        float f = this.V;
        if (f > 0.0f && f != cn.N(getStyleHeight())) {
            setTopPadding(cn.N(getStyleHeight()));
        }
        h8c h8cVar = this.t0;
        if (i != 6) {
            if (i == 5) {
                this.w.setBackground(l8c.L0(false));
                this.r.setBackgroundColor(0);
                this.r.setTag(Integer.valueOf(l8c.p7));
                int i4 = 0;
                while (true) {
                    qy4Var4 = this.d;
                    if (i4 >= 2) {
                        break;
                    }
                    TextView textView = i4 == 0 ? qy4Var4.getTextView() : qy4Var4.getNextTextView();
                    if (textView != null) {
                        textView.setGravity(19);
                        n9c.X(textView, l8c.o7, h8cVar);
                        textView.setTypeface(Typeface.DEFAULT);
                        textView.setTextSize(1, 15.0f);
                    }
                    i4++;
                }
                qy4Var4.setTag(Integer.valueOf(l8c.o7));
                this.e.setVisibility(8);
                this.P.setVisibility(8);
                this.I.setVisibility(8);
                this.b.setVisibility(8);
                this.y.setVisibility(8);
                this.e0.setVisibility(8);
                this.x.setVisibility(0);
                this.x.d();
                this.I.setContentDescription(xo6.M0(2131754896, null));
                t7 t7Var = this.J;
                if (t7Var != null) {
                    t7Var.setVisibility(8);
                    this.J.setTag(null);
                }
                this.d.setLayoutParams(mgf.d(-1, 36.0f, 51, 35.0f, 0.0f, 36.0f, 0.0f));
                return;
            }
            if (i == 0 || i == 2) {
                this.w.setBackground(l8c.L0(false));
                this.r.setBackgroundColor(0);
                this.r.setTag(Integer.valueOf(l8c.p7));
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
                    qy4Var = this.d;
                    if (i5 >= 2) {
                        break;
                    }
                    TextView textView2 = i5 == 0 ? qy4Var.getTextView() : qy4Var.getNextTextView();
                    if (textView2 != null) {
                        textView2.setGravity(19);
                        n9c.X(textView2, l8c.o7, h8cVar);
                        textView2.setTypeface(Typeface.DEFAULT);
                        textView2.setTextSize(1, 15.0f);
                    }
                    i5++;
                }
                qy4Var.setTag(Integer.valueOf(l8c.o7));
                ImageView imageView = this.b;
                if (i == 6) {
                    imageView.setLayoutParams(mgf.d(36, 36.0f, 51, 8.0f, 0.0f, 0.0f, 0.0f));
                    this.d.setLayoutParams(mgf.d(-1, 36.0f, 51, 51.0f, 0.0f, 36.0f, 0.0f));
                    this.I.setVisibility(8);
                    return;
                } else {
                    if (i != 0) {
                        imageView.setLayoutParams(mgf.d(36, 36.0f, 51, 8.0f, 0.0f, 0.0f, 0.0f));
                        this.d.setLayoutParams(mgf.d(-1, 36.0f, 51, 51.0f, 0.0f, 36.0f, 0.0f));
                        this.I.setContentDescription(xo6.M0(2131754750, null));
                        return;
                    }
                    imageView.setLayoutParams(mgf.d(36, 36.0f, 51, 3.0f, 0.0f, 0.0f, 0.0f));
                    this.d.setLayoutParams(mgf.d(-1, 36.0f, 51, 37.0f, 0.0f, 36.0f, 0.0f));
                    h();
                    t7 t7Var2 = this.J;
                    if (t7Var2 != null) {
                        t7Var2.setVisibility(0);
                        this.J.setTag(1);
                    }
                    this.I.setContentDescription(xo6.M0(2131754896, null));
                    return;
                }
            }
            if (i == 4) {
                this.w.setBackground(l8c.L0(false));
                this.r.setBackgroundColor(0);
                this.r.setTag(Integer.valueOf(l8c.p7));
                this.y.setVisibility(8);
                this.e.setVisibility(0);
                int i6 = 0;
                while (true) {
                    qy4Var3 = this.d;
                    if (i6 >= 2) {
                        break;
                    }
                    TextView textView3 = i6 == 0 ? qy4Var3.getTextView() : qy4Var3.getNextTextView();
                    if (textView3 != null) {
                        textView3.setGravity(51);
                        n9c.X(textView3, l8c.n7, h8cVar);
                        textView3.setTypeface(cn.o());
                        textView3.setTextSize(1, 15.0f);
                    }
                    i6++;
                }
                qy4Var3.setTag(Integer.valueOf(l8c.n7));
                this.d.setPadding(0, 0, this.Q, 0);
                this.x.setVisibility(8);
                this.x.i();
                q22 q22Var = this.n;
                this.e0.setVisibility(!((q22Var == null || q22Var.getGroupCall() == null || q22Var.getGroupCall().b == null || !q22Var.getGroupCall().b.rtmp_stream) ? false : true) ? 0 : 8);
                if (this.e0.getVisibility() != 8) {
                    o(false);
                } else {
                    this.d.setTranslationX(-cn.M(36.0f));
                    this.e.setTranslationX(-cn.M(36.0f));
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
                vj9 vj9Var = this.H;
                vj9Var.J(vj9Var.f - 1, false, true);
                this.y.invalidate();
                this.r.setBackground(null);
                this.r.setBackgroundColor(0);
                this.x.setVisibility(8);
                this.x.i();
                ArrayList arrayList2 = l8c.E0().l;
                if (!arrayList2.contains(this)) {
                    arrayList2.add(this);
                }
                if (!ge1Var.u) {
                    ge1Var.u = true;
                    ge1Var.t = SystemClock.elapsedRealtime();
                    zl2.e().a(60, ge1Var.F);
                }
                invalidate();
                int i7 = 0;
                while (true) {
                    qy4Var2 = this.d;
                    if (i7 >= 2) {
                        break;
                    }
                    TextView textView4 = i7 == 0 ? qy4Var2.getTextView() : qy4Var2.getNextTextView();
                    if (textView4 != null) {
                        textView4.setGravity(19);
                        n9c.X(textView4, l8c.u7, h8cVar);
                        textView4.setTypeface(cn.o());
                        textView4.setTextSize(1, 14.0f);
                    }
                    i7++;
                }
                qy4Var2.setTag(Integer.valueOf(l8c.u7));
                this.I.setVisibility(8);
                this.b.setVisibility(8);
                this.e.setVisibility(8);
                this.P.setVisibility(8);
                this.d.setLayoutParams(mgf.d(-2, -2.0f, 17, 0.0f, 0.0f, 0.0f, 0.0f));
                this.d.setPadding(cn.M(88.0f), 0, cn.M(88.0f) + this.Q, 0);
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
        this.w.setBackground(l8c.L0(false));
        this.r.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{l8c.u0(l8c.Wk, h8cVar), l8c.u0(l8c.Xk, h8cVar)}));
        this.r.setTag(null);
        this.e.setVisibility(8);
        this.P.setVisibility(8);
        this.I.setVisibility(8);
        this.b.setVisibility(8);
        this.y.setVisibility(8);
        this.x.setVisibility(8);
        this.x.i();
        this.e0.setVisibility(8);
        this.d.setTag(Integer.valueOf(l8c.u7));
        while (true) {
            qy4 qy4Var5 = this.d;
            if (i3 >= 2) {
                qy4Var5.setLayoutParams(mgf.d(-2, -2.0f, 17, 0.0f, -1.0f, 0.0f, 0.0f));
                return;
            }
            TextView textView5 = i3 == 0 ? qy4Var5.getTextView() : qy4Var5.getNextTextView();
            if (textView5 != null) {
                textView5.setGravity(19);
                n9c.X(textView5, l8c.u7, h8cVar);
                textView5.setTypeface(cn.o());
                textView5.setTextSize(1, 15.0f);
            }
            i3++;
        }
    }

    public void setDelegate(uy4 uy4Var) {
        this.s0 = uy4Var;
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
        yj9 yj9Var = this.x;
        if (yj9Var != null) {
            yj9Var.setTranslationX(f);
        }
        qy4 qy4Var = this.d;
        if (qy4Var != null) {
            qy4Var.setTranslationX(f);
        }
        qy4 qy4Var2 = this.e;
        if (qy4Var2 != null) {
            qy4Var2.setTranslationX(f);
        }
        df0 df0Var = this.e0;
        if (df0Var != null) {
            df0Var.setTranslationX(f);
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

    @Override // e8c
    public final void updateColors() {
        etc[] etcVarArr;
        ge1 ge1Var = this.a;
        int i = ge1Var.A;
        if (i >= 0) {
            ge1Var.E = 1.0f;
            ge1Var.a(ge1.e(i));
        }
        int i2 = !i(MediaController.x().y(this.c0), 1.0f) ? l8c.zi : l8c.r7;
        h8c h8cVar = this.t0;
        int u0 = l8c.u0(i2, h8cVar);
        j8b j8bVar = this.K;
        if (j8bVar != null) {
            j8bVar.a.u(u0);
            Paint paint = j8bVar.b;
            if (paint != null) {
                paint.setColor(u0);
            }
        }
        t7 t7Var = this.J;
        if (t7Var != null) {
            Drawable background = t7Var.getBackground();
            if (background == null || background != this.H0) {
                t7 t7Var2 = this.J;
                l4a d0 = l8c.d0(436207615 & u0, 1, cn.M(14.0f));
                this.H0 = d0;
                t7Var2.setBackground(d0);
                this.M0 = u0;
            } else if (u0 != this.M0) {
                this.M0 = u0;
                l8c.G1(background, u0 & 436207615, true);
            }
        }
        if (this.b != null) {
            int u02 = l8c.u0(l8c.q7, h8cVar);
            if (this.I0 == null || u02 != this.K0) {
                ImageView imageView = this.b;
                this.K0 = u02;
                PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(u02, PorterDuff.Mode.MULTIPLY);
                this.I0 = porterDuffColorFilter;
                imageView.setColorFilter(porterDuffColorFilter);
            }
        }
        if (this.I != null) {
            int u03 = l8c.u0(l8c.r7, h8cVar);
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
                qy4 qy4Var = this.e;
                TextView textView = i3 == 0 ? qy4Var.getTextView() : qy4Var.getNextTextView();
                if (textView != null) {
                    textView.setTextColor(l8c.u0(l8c.r7, h8cVar));
                }
                i3++;
            }
        }
        qy4 qy4Var2 = this.d;
        if (qy4Var2 != null) {
            Object tag = qy4Var2.getTag();
            if (tag instanceof Integer) {
                int intValue = ((Integer) tag).intValue();
                int i4 = 0;
                while (i4 < 2) {
                    qy4 qy4Var3 = this.d;
                    TextView textView2 = i4 == 0 ? qy4Var3.getTextView() : qy4Var3.getNextTextView();
                    if (textView2 != null) {
                        textView2.setTextColor(l8c.u0(intValue, h8cVar));
                        CharSequence text = textView2.getText();
                        if ((text instanceof Spanned) && (etcVarArr = (etc[]) ((Spanned) text).getSpans(0, text.length(), etc.class)) != null) {
                            for (etc etcVar : etcVarArr) {
                                etcVar.b = l8c.u0(l8c.n7, h8cVar);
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

    @Override // e8c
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

    public FragmentContextView(Context context, gq3 gq3Var, boolean z) {
        this(context, gq3Var, null, z, null);
    }
}

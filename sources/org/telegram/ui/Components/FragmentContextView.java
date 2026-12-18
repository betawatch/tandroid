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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public class FragmentContextView extends FrameLayout implements r18, VoIPService.StateListener, GroupCallMessagesController.CallMessageListener, c6c {
    public static final float[] Z0 = {0.5f, 1.0f, 1.2f, 1.5f, 1.7f, 2.0f};
    public boolean A0;
    public boolean B0;
    public boolean C0;
    public boolean D0;
    public pr5 E0;
    public ViewGroup F0;
    public long G0;
    public bi9 H;
    public w2a H0;
    public ImageView I;
    public PorterDuffColorFilter I0;
    public t7 J;
    public PorterDuffColorFilter J0;
    public n6b K;
    public int K0;
    public x7 L;
    public int L0;
    public final r7[] M;
    public int M0;
    public FrameLayout N;
    public final s18[] N0;
    public ImageView O;
    public zpa O0;
    public bz0 P;
    public float P0;
    public int Q;
    public float Q0;
    public lg1 R;
    public boolean R0;
    public boolean S;
    public boolean S0;
    public int T;
    public final Paint T0;
    public ug7 U;
    public boolean U0;
    public float V;
    public int V0;
    public boolean W;
    public float W0;
    public final wq9 X0;
    public int Y0;
    public final hd1 a;
    public int a0;
    public ImageView b;
    public String b0;
    public zu8 c;
    public boolean c0;
    public mx4 d;
    public boolean d0;
    public mx4 e;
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
    public final jo m0;
    public final t12 n;
    public v61 n0;
    public boolean o0;
    public final kx4 p0;
    public final int q0;
    public lx4 r;
    public final boolean r0;
    public b6 s;
    public qx4 s0;
    public final f6c t0;
    public boolean u0;
    public int v0;
    public View w;
    public final rz3 w0;
    public ei9 x;
    public final ro x0;
    public ox4 y;
    public final ro y0;
    public boolean z0;

    /* JADX WARN: Multi-variable type inference failed */
    public FragmentContextView(Context context, org.telegram.ui.ActionBar.e eVar, FrameLayout frameLayout, boolean z, f6c f6cVar) {
        super(context);
        this.a = new hd1();
        this.M = new r7[6];
        this.T = -1;
        this.a0 = -1;
        this.d0 = true;
        this.m0 = new jo(false, true, true);
        this.p0 = new kx4(this);
        this.q0 = ztc.w0;
        this.v0 = -1;
        this.w0 = new rz3(this, (byte) 9);
        this.x0 = new ro((int[]) null);
        this.y0 = new ro(new int[]{v18.C});
        this.N0 = new s18[4];
        this.T0 = new Paint(1);
        this.V0 = 0;
        this.X0 = new wq9(new fx4(this), i83.h, 450L);
        this.Y0 = 0;
        this.t0 = f6cVar;
        this.h = eVar;
        if (eVar instanceof t12) {
            this.n = (t12) eVar;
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
        f6c f6cVar = this.t0;
        return i == 4 ? j6c.u0(j6c.n7, f6cVar) : (i == 1 || i == 3) ? j6c.u0(j6c.u7, f6cVar) : j6c.u0(j6c.o7, f6cVar);
    }

    public static boolean i(float f, float f2) {
        return Math.abs(f - f2) < 0.05f;
    }

    public static boolean j() {
        ug7 ug7Var = MediaController.x().y0;
        return ug7Var != null && ug7.W4(ug7Var.k);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0127  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(boolean z) {
        boolean z2;
        boolean z3;
        bg2 groupCall;
        bg2 bg2Var;
        int i;
        int i2;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (this.W && this.a0 == 5 && (sharedInstance == null || sharedInstance.isHangingUp())) {
            return;
        }
        org.telegram.ui.ActionBar.e eVar = this.h;
        View fragmentView = eVar.getFragmentView();
        boolean z4 = (z || fragmentView == null || (fragmentView.getParent() != null && ((View) fragmentView.getParent()).getVisibility() == 0)) ? z : true;
        boolean d = yl5.d();
        t12 t12Var = this.n;
        if (d) {
            z2 = false;
        } else {
            z2 = (rk5.s5 || !this.d0 || sharedInstance == null || sharedInstance.isHangingUp()) ? false : true;
            if (sharedInstance != null && (bg2Var = sharedInstance.groupCall) != null && (bg2Var.b instanceof TLRPC.TL_groupCallDiscarded)) {
                z2 = false;
            }
            if (j() || rk5.s5 || !this.d0 || z2 || t12Var == null || (groupCall = t12Var.getGroupCall()) == null || !groupCall.A()) {
                z3 = false;
                ro roVar = this.x0;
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
                            roVar.d();
                            AnimatorSet animatorSet2 = new AnimatorSet();
                            this.f = animatorSet2;
                            animatorSet2.playTogether(ObjectAnimator.ofFloat(this, "topPadding", 0.0f));
                            this.f.setDuration(220L);
                            this.f.setInterpolator(i83.f);
                            this.f.addListener(new jx4(this, b));
                            this.f.start();
                        }
                    } else if (z5 && ((i = this.a0) == -1 || i == 4 || i == 3 || i == 1)) {
                        this.W = false;
                        setVisibility(8);
                    }
                    if (!z4 || t12Var == null || !t12Var.P() || yl5.d()) {
                        return;
                    }
                    xv2.v(null, 2131748837, d51.b0(eVar), R.raw.linkbroken, 36);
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
                    roVar.d();
                    AnimatorSet animatorSet4 = new AnimatorSet();
                    this.f = animatorSet4;
                    animatorSet4.playTogether(ObjectAnimator.ofFloat(this, "topPadding", 0.0f));
                    this.f.setDuration(220L);
                    this.f.setInterpolator(i83.f);
                    this.f.addListener(new jx4(this, (byte) 9));
                    this.f.start();
                    return;
                }
                if (z3) {
                    boolean z6 = i4 == 4 && this.W;
                    r(4);
                    bg2 groupCall2 = t12Var.getGroupCall();
                    TLRPC.Chat e = t12Var.e();
                    if (groupCall2.k()) {
                        if (this.f0 == null) {
                            TextPaint textPaint = new TextPaint(1);
                            this.j0 = textPaint;
                            textPaint.setColor(-1);
                            this.j0.setTextSize(cm.M(14.0f));
                            this.j0.setTypeface(cm.o());
                            Paint paint = new Paint(1);
                            this.f0 = paint;
                            paint.setColor(-1);
                            this.h0 = new Matrix();
                        }
                        this.k0 = true;
                        on6.M0(2131742958, null);
                        TLRPC.GroupCall groupCall3 = groupCall2.b;
                        this.l0 = groupCall3 != null && groupCall3.schedule_start_subscribed;
                        this.P.setVisibility(8);
                        if (TextUtils.isEmpty(groupCall2.b.title)) {
                            boolean W = dg2.W(e);
                            mx4 mx4Var = this.d;
                            if (W) {
                                mx4Var.b(on6.M0(2131742979, null), false);
                            } else {
                                mx4Var.b(on6.M0(2131742858, null), false);
                            }
                        } else {
                            this.d.b(groupCall2.b.title, false);
                        }
                        this.e.b(on6.W(4, groupCall2.b.schedule_date, true), false);
                        if (!this.o0) {
                            this.o0 = true;
                            this.p0.run();
                        }
                    } else {
                        this.k0 = false;
                        this.P.setVisibility(0);
                        this.P.setText(on6.M0(2131742960, null));
                        if (!TextUtils.isEmpty(groupCall2.b.title)) {
                            this.d.b(groupCall2.b.title, false);
                        } else if (groupCall2.b.rtmp_stream) {
                            this.d.b(on6.M0(2131742965, null), false);
                        } else {
                            boolean W2 = dg2.W(e);
                            mx4 mx4Var2 = this.d;
                            if (W2) {
                                mx4Var2.b(on6.M0(2131742965, null), false);
                            } else {
                                mx4Var2.b(on6.M0(2131742824, null), false);
                            }
                        }
                        TLRPC.GroupCall groupCall4 = groupCall2.b;
                        int i5 = groupCall4.participants_count;
                        mx4 mx4Var3 = this.e;
                        boolean z7 = groupCall4.rtmp_stream;
                        if (i5 == 0) {
                            mx4Var3.b(on6.M0(z7 ? 2131743054 : 2131748296, null), false);
                        } else {
                            mx4Var3.b(on6.G(i5, z7 ? "ViewersWatching" : "Participants", new Object[0]), false);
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
                    setTopPadding(cm.N(getStyleHeight()));
                    n();
                } else {
                    AnimatorSet animatorSet5 = this.f;
                    if (animatorSet5 != null) {
                        animatorSet5.cancel();
                        this.f = null;
                    }
                    this.f = new AnimatorSet();
                    this.y0.d();
                    this.f.playTogether(ObjectAnimator.ofFloat(this, "topPadding", cm.N(getStyleHeight())));
                    this.f.setDuration(220L);
                    this.f.setInterpolator(i83.f);
                    this.f.addListener(new jx4(this, (byte) 10));
                    this.f.start();
                }
                this.W = true;
                setVisibility(0);
                return;
            }
            z2 = true;
        }
        z3 = z2;
        ro roVar2 = this.x0;
        byte b2 = 8;
        if (z2) {
        }
    }

    public final void b() {
        if (this.r != null) {
            return;
        }
        Context context = getContext();
        lx4 lx4Var = new lx4(this, context);
        this.r = lx4Var;
        this.n0 = new v61(lx4Var);
        int i = cm.q.x;
        jo joVar = this.m0;
        joVar.N = i;
        joVar.B = 0.4f;
        joVar.setCallback(lx4Var);
        joVar.u(-1);
        joVar.w(cm.M(14.0f));
        joVar.x(cm.o());
        addView(this.r, zdf.d(-1, 36.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        View view = new View(context);
        this.w = view;
        this.r.addView(view, zdf.c(-1.0f, -1));
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        ImageView imageView2 = this.b;
        int i2 = j6c.q7;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        f6c f6cVar = this.t0;
        m7c.s(imageView2, i2, f6cVar, mode);
        ImageView imageView3 = this.b;
        zu8 zu8Var = new zu8(16);
        this.c = zu8Var;
        imageView3.setImageDrawable(zu8Var);
        final byte b = 1;
        this.b.setBackground(j6c.c0(j6c.u0(i2, f6cVar) & 436207615, 1, cm.M(14.0f)));
        addView(this.b, zdf.e(36, 36, 51));
        final byte b2 = 2;
        this.b.setOnClickListener(new View.OnClickListener(this) { // from class: gx4
            public final /* synthetic */ FragmentContextView b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                bg2 groupCall;
                int i3;
                long j;
                TL_stories.StoryItem t;
                byte b3 = b2;
                boolean z = false;
                FragmentContextView fragmentContextView = this.b;
                switch (b3) {
                    case 0:
                        float[] fArr = FragmentContextView.Z0;
                        t12 t12Var = fragmentContextView.n;
                        f6c f6cVar2 = fragmentContextView.t0;
                        e eVar = fragmentContextView.h;
                        if (fragmentContextView.a0 == 2) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, f6cVar2, eVar.getParentActivity());
                            String M0 = on6.M0(2131744359, null);
                            ee eeVar = alertDialog$Builder.a;
                            eeVar.V = M0;
                            if (eVar instanceof bp3) {
                                eeVar.X = on6.M0(2131744361, null);
                            } else {
                                TLRPC.Chat e = t12Var.e();
                                TLRPC.User j2 = t12Var.j();
                                if (e != null) {
                                    eeVar.X = cm.V2(on6.a0("StopLiveLocationAlertToGroupText", null, 2131744360, e.title));
                                } else if (j2 != null) {
                                    eeVar.X = cm.V2(on6.a0("StopLiveLocationAlertToUserText", null, 2131744358, muc.k(j2, true)));
                                } else {
                                    eeVar.X = on6.M0(2131754105, null);
                                }
                            }
                            alertDialog$Builder.j(on6.M0(2131744365, null), new fx4(fragmentContextView));
                            alertDialog$Builder.g(on6.M0(2131752564, null), null);
                            alertDialog$Builder.o();
                            TextView textView = (TextView) eeVar.d(-1);
                            if (textView != null) {
                                m7c.X(textView, j6c.k7, f6cVar2);
                                break;
                            }
                        } else {
                            MediaController.x().l(true, true, false, false);
                            break;
                        }
                        break;
                    case 1:
                        float[] fArr2 = FragmentContextView.Z0;
                        t12 t12Var2 = fragmentContextView.n;
                        f6c f6cVar3 = fragmentContextView.t0;
                        e eVar2 = fragmentContextView.h;
                        int i4 = fragmentContextView.a0;
                        if (i4 == 6) {
                            wl6 wl6Var = wl6.Q;
                            if (wl6Var != null) {
                                long j3 = wl6Var.b;
                                int i5 = wl6Var.e;
                                if (i5 != ztc.w0) {
                                    LaunchActivity launchActivity = LaunchActivity.L1;
                                    if (launchActivity != null) {
                                        launchActivity.N0(i5);
                                    }
                                }
                                e S = LaunchActivity.S();
                                if (S != null && (t = ep7.s1(i5).O1().t(wl6Var.c, j3)) != null) {
                                    t.dialogId = j3;
                                    S.getOrCreateStoryViewer(i5).E(i5, fragmentContextView.getContext(), t, null);
                                    break;
                                }
                            }
                        } else if (i4 == 0) {
                            ug7 ug7Var = MediaController.x().y0;
                            if (eVar2 != null && ug7Var != null) {
                                if (ug7Var.N3()) {
                                    Activity X = cm.X(fragmentContextView.getContext());
                                    if (X instanceof LaunchActivity) {
                                        new z30(X, f6cVar3).show();
                                        break;
                                    } else if (cm.F1(LaunchActivity.L1)) {
                                        new z30(LaunchActivity.L1, f6cVar3).show();
                                        break;
                                    }
                                } else if (ug7.B0(ug7Var.k) == (t12Var2 != null ? t12Var2.a() : 0L)) {
                                    fragmentContextView.n.l(ug7Var.f1(), 0, false, 0, true, 0);
                                    break;
                                } else {
                                    long B0 = ug7.B0(ug7Var.k);
                                    Bundle bundle = new Bundle();
                                    if (gl3.B(B0)) {
                                        bundle.putInt("enc_id", (int) (B0 & 4294967295L));
                                    } else if (gl3.D(B0)) {
                                        bundle.putLong("user_id", B0);
                                    } else {
                                        bundle.putLong("chat_id", -B0);
                                    }
                                    bundle.putInt("message_id", ug7Var.f1());
                                    eVar2.presentFragment(new zw1(bundle), eVar2 instanceof zw1);
                                    break;
                                }
                            }
                        } else if (i4 == 1) {
                            fragmentContextView.getContext().startActivity(new Intent(fragmentContextView.getContext(), (Class<?>) LaunchActivity.class).setAction("voip"));
                            break;
                        } else if (i4 == 2) {
                            int i6 = ztc.w0;
                            if (t12Var2 != null) {
                                j = t12Var2.a();
                                i3 = eVar2.getCurrentAccount();
                            } else {
                                if (jp6.g() == 1) {
                                    for (int i7 = 0; i7 < 4; i7++) {
                                        if (!jp6.f(i7).M.isEmpty()) {
                                            ip6 ip6Var = (ip6) jp6.f(i7).M.get(0);
                                            j = ip6Var.a;
                                            i3 = ip6Var.h.K1;
                                        }
                                    }
                                }
                                i3 = i6;
                                j = 0;
                            }
                            if (j != 0) {
                                fragmentContextView.k(jp6.f(i3).h(j));
                                break;
                            } else {
                                eVar2.showDialog(new j1b(fragmentContextView.getContext(), new fx4(fragmentContextView), f6cVar3));
                                break;
                            }
                        } else if (i4 != 3) {
                            if (i4 != 4) {
                                if (i4 == 5) {
                                    zw1 zw1Var = (zw1) eVar2;
                                    if (eVar2.getSendMessagesHelper().A(zw1Var.a()) != null) {
                                        j06 j06Var = new j06(fragmentContextView.getContext(), null, zw1Var, f6cVar3);
                                        j06Var.J0 = new n1(fragmentContextView, (byte) 22);
                                        eVar2.showDialog(j06Var);
                                        fragmentContextView.c(false);
                                        break;
                                    }
                                }
                            } else if (eVar2.getParentActivity() != null && (groupCall = t12Var2.getGroupCall()) != null) {
                                TLRPC.Chat M02 = eVar2.getMessagesController().M0(Long.valueOf(groupCall.c));
                                TLRPC.GroupCall groupCall2 = groupCall.b;
                                if (groupCall2 != null && !groupCall2.rtmp_stream) {
                                    z = true;
                                }
                                u5d.l(M02, null, false, Boolean.valueOf(z), eVar2.getParentActivity(), eVar2, eVar2.getAccountInstance());
                                break;
                            }
                        } else if (VoIPService.getSharedInstance() != null && (fragmentContextView.getContext() instanceof LaunchActivity)) {
                            rk5.N0((LaunchActivity) fragmentContextView.getContext(), k5.a(VoIPService.getSharedInstance().getAccount()), null, null, false, null);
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
                                bg2 bg2Var = sharedInstance.groupCall;
                                TLRPC.Chat chat = sharedInstance.getChat();
                                TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) bg2Var.d.f(sharedInstance.getSelfId());
                                if (groupCallParticipant != null && !groupCallParticipant.can_self_unmute && groupCallParticipant.muted && !dg2.w(14, chat)) {
                                }
                            }
                            boolean z2 = !sharedInstance.isMicMute();
                            fragmentContextView.S = z2;
                            sharedInstance.setMicMute(z2, false, true);
                            if (fragmentContextView.H.L(fragmentContextView.S ? 15 : 29)) {
                                boolean z3 = fragmentContextView.S;
                                bi9 bi9Var = fragmentContextView.H;
                                if (z3) {
                                    bi9Var.I(0);
                                } else {
                                    bi9Var.I(14);
                                }
                            }
                            fragmentContextView.y.d();
                            j6c.D0().c(true);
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
        ei9 ei9Var = new ei9(context);
        this.x = ei9Var;
        ei9Var.setScaleType(scaleType);
        this.x.setAutoRepeat(true);
        this.x.f(R.raw.import_progress, 30, 30, null);
        m7c.B(this.x, j6c.H(cm.M(22.0f), j6c.u0(i2, f6cVar)), m7c.M(i2), f6cVar);
        addView(this.x, zdf.d(22, 22.0f, 51, 7.0f, 7.0f, 0.0f, 0.0f));
        final byte b3 = 0;
        mx4 mx4Var = new mx4(this, context, context, b3);
        this.d = mx4Var;
        addView(mx4Var, zdf.d(-1, 36.0f, 51, 35.0f, 0.0f, 36.0f, 0.0f));
        mx4 mx4Var2 = new mx4(this, context, context, b);
        this.e = mx4Var2;
        addView(mx4Var2, zdf.d(-1, 36.0f, 51, 35.0f, 10.0f, 36.0f, 0.0f));
        lg1 lg1Var = new lg1();
        this.R = lg1Var;
        lg1Var.g = 1.0f;
        lg1Var.j = false;
        final byte b4 = 3;
        bz0 bz0Var = new bz0((byte) 3, context, this);
        this.P = bz0Var;
        bz0Var.setText(on6.M0(2131742960, null));
        m7c.X(this.P, j6c.Bi, f6cVar);
        bz0 bz0Var2 = this.P;
        int M = cm.M(16.0f);
        int i3 = j6c.xi;
        int u0 = j6c.u0(i3, f6cVar);
        int i4 = j6c.zi;
        int u02 = j6c.u0(i4, f6cVar);
        m7c.R(bz0Var2, j6c.g0(M, M, M, M, u0, u02, u02), m7c.M(i3), m7c.M(i4), f6cVar);
        this.P.setTextSize(1, 14.0f);
        this.P.setTypeface(cm.o());
        this.P.setGravity(17);
        this.P.setPadding(cm.M(14.0f), 0, cm.M(14.0f), 0);
        addView(this.P, zdf.d(-2, 28.0f, 53, 0.0f, 10.0f, 14.0f, 0.0f));
        this.P.setOnClickListener(new View.OnClickListener(this) { // from class: gx4
            public final /* synthetic */ FragmentContextView b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                bg2 groupCall;
                int i32;
                long j;
                TL_stories.StoryItem t;
                byte b32 = b4;
                boolean z = false;
                FragmentContextView fragmentContextView = this.b;
                switch (b32) {
                    case 0:
                        float[] fArr = FragmentContextView.Z0;
                        t12 t12Var = fragmentContextView.n;
                        f6c f6cVar2 = fragmentContextView.t0;
                        e eVar = fragmentContextView.h;
                        if (fragmentContextView.a0 == 2) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, f6cVar2, eVar.getParentActivity());
                            String M0 = on6.M0(2131744359, null);
                            ee eeVar = alertDialog$Builder.a;
                            eeVar.V = M0;
                            if (eVar instanceof bp3) {
                                eeVar.X = on6.M0(2131744361, null);
                            } else {
                                TLRPC.Chat e = t12Var.e();
                                TLRPC.User j2 = t12Var.j();
                                if (e != null) {
                                    eeVar.X = cm.V2(on6.a0("StopLiveLocationAlertToGroupText", null, 2131744360, e.title));
                                } else if (j2 != null) {
                                    eeVar.X = cm.V2(on6.a0("StopLiveLocationAlertToUserText", null, 2131744358, muc.k(j2, true)));
                                } else {
                                    eeVar.X = on6.M0(2131754105, null);
                                }
                            }
                            alertDialog$Builder.j(on6.M0(2131744365, null), new fx4(fragmentContextView));
                            alertDialog$Builder.g(on6.M0(2131752564, null), null);
                            alertDialog$Builder.o();
                            TextView textView = (TextView) eeVar.d(-1);
                            if (textView != null) {
                                m7c.X(textView, j6c.k7, f6cVar2);
                                break;
                            }
                        } else {
                            MediaController.x().l(true, true, false, false);
                            break;
                        }
                        break;
                    case 1:
                        float[] fArr2 = FragmentContextView.Z0;
                        t12 t12Var2 = fragmentContextView.n;
                        f6c f6cVar3 = fragmentContextView.t0;
                        e eVar2 = fragmentContextView.h;
                        int i42 = fragmentContextView.a0;
                        if (i42 == 6) {
                            wl6 wl6Var = wl6.Q;
                            if (wl6Var != null) {
                                long j3 = wl6Var.b;
                                int i5 = wl6Var.e;
                                if (i5 != ztc.w0) {
                                    LaunchActivity launchActivity = LaunchActivity.L1;
                                    if (launchActivity != null) {
                                        launchActivity.N0(i5);
                                    }
                                }
                                e S = LaunchActivity.S();
                                if (S != null && (t = ep7.s1(i5).O1().t(wl6Var.c, j3)) != null) {
                                    t.dialogId = j3;
                                    S.getOrCreateStoryViewer(i5).E(i5, fragmentContextView.getContext(), t, null);
                                    break;
                                }
                            }
                        } else if (i42 == 0) {
                            ug7 ug7Var = MediaController.x().y0;
                            if (eVar2 != null && ug7Var != null) {
                                if (ug7Var.N3()) {
                                    Activity X = cm.X(fragmentContextView.getContext());
                                    if (X instanceof LaunchActivity) {
                                        new z30(X, f6cVar3).show();
                                        break;
                                    } else if (cm.F1(LaunchActivity.L1)) {
                                        new z30(LaunchActivity.L1, f6cVar3).show();
                                        break;
                                    }
                                } else if (ug7.B0(ug7Var.k) == (t12Var2 != null ? t12Var2.a() : 0L)) {
                                    fragmentContextView.n.l(ug7Var.f1(), 0, false, 0, true, 0);
                                    break;
                                } else {
                                    long B0 = ug7.B0(ug7Var.k);
                                    Bundle bundle = new Bundle();
                                    if (gl3.B(B0)) {
                                        bundle.putInt("enc_id", (int) (B0 & 4294967295L));
                                    } else if (gl3.D(B0)) {
                                        bundle.putLong("user_id", B0);
                                    } else {
                                        bundle.putLong("chat_id", -B0);
                                    }
                                    bundle.putInt("message_id", ug7Var.f1());
                                    eVar2.presentFragment(new zw1(bundle), eVar2 instanceof zw1);
                                    break;
                                }
                            }
                        } else if (i42 == 1) {
                            fragmentContextView.getContext().startActivity(new Intent(fragmentContextView.getContext(), (Class<?>) LaunchActivity.class).setAction("voip"));
                            break;
                        } else if (i42 == 2) {
                            int i6 = ztc.w0;
                            if (t12Var2 != null) {
                                j = t12Var2.a();
                                i32 = eVar2.getCurrentAccount();
                            } else {
                                if (jp6.g() == 1) {
                                    for (int i7 = 0; i7 < 4; i7++) {
                                        if (!jp6.f(i7).M.isEmpty()) {
                                            ip6 ip6Var = (ip6) jp6.f(i7).M.get(0);
                                            j = ip6Var.a;
                                            i32 = ip6Var.h.K1;
                                        }
                                    }
                                }
                                i32 = i6;
                                j = 0;
                            }
                            if (j != 0) {
                                fragmentContextView.k(jp6.f(i32).h(j));
                                break;
                            } else {
                                eVar2.showDialog(new j1b(fragmentContextView.getContext(), new fx4(fragmentContextView), f6cVar3));
                                break;
                            }
                        } else if (i42 != 3) {
                            if (i42 != 4) {
                                if (i42 == 5) {
                                    zw1 zw1Var = (zw1) eVar2;
                                    if (eVar2.getSendMessagesHelper().A(zw1Var.a()) != null) {
                                        j06 j06Var = new j06(fragmentContextView.getContext(), null, zw1Var, f6cVar3);
                                        j06Var.J0 = new n1(fragmentContextView, (byte) 22);
                                        eVar2.showDialog(j06Var);
                                        fragmentContextView.c(false);
                                        break;
                                    }
                                }
                            } else if (eVar2.getParentActivity() != null && (groupCall = t12Var2.getGroupCall()) != null) {
                                TLRPC.Chat M02 = eVar2.getMessagesController().M0(Long.valueOf(groupCall.c));
                                TLRPC.GroupCall groupCall2 = groupCall.b;
                                if (groupCall2 != null && !groupCall2.rtmp_stream) {
                                    z = true;
                                }
                                u5d.l(M02, null, false, Boolean.valueOf(z), eVar2.getParentActivity(), eVar2, eVar2.getAccountInstance());
                                break;
                            }
                        } else if (VoIPService.getSharedInstance() != null && (fragmentContextView.getContext() instanceof LaunchActivity)) {
                            rk5.N0((LaunchActivity) fragmentContextView.getContext(), k5.a(VoIPService.getSharedInstance().getAccount()), null, null, false, null);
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
                                bg2 bg2Var = sharedInstance.groupCall;
                                TLRPC.Chat chat = sharedInstance.getChat();
                                TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) bg2Var.d.f(sharedInstance.getSelfId());
                                if (groupCallParticipant != null && !groupCallParticipant.can_self_unmute && groupCallParticipant.muted && !dg2.w(14, chat)) {
                                }
                            }
                            boolean z2 = !sharedInstance.isMicMute();
                            fragmentContextView.S = z2;
                            sharedInstance.setMicMute(z2, false, true);
                            if (fragmentContextView.H.L(fragmentContextView.S ? 15 : 29)) {
                                boolean z3 = fragmentContextView.S;
                                bi9 bi9Var = fragmentContextView.H;
                                if (z3) {
                                    bi9Var.I(0);
                                } else {
                                    bi9Var.I(14);
                                }
                            }
                            fragmentContextView.y.d();
                            j6c.D0().c(true);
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
        int i5 = j6c.r7;
        m7c.s(imageView5, i5, f6cVar, mode);
        this.N.addView(this.O, zdf.e(20, 20, 17));
        this.N.setBackground(j6c.c0(j6c.u0(i5, f6cVar) & 436207615, 1, cm.M(14.0f)));
        this.N.setContentDescription(on6.M0(2131743371, null));
        this.N.setOnClickListener(new p20((byte) 7));
        this.N.setVisibility(8);
        addView(this.N, zdf.d(36, 36.0f, 53, 0.0f, 0.0f, 36.0f, 0.0f));
        if (!this.r0) {
            h();
        }
        de0 de0Var = new de0(context, false);
        this.e0 = de0Var;
        de0Var.setAvatarsTextSize(cm.M(21.0f));
        this.e0.setDelegate(new ix4(this, (byte) 1));
        this.e0.setVisibility(8);
        addView(this.e0, zdf.e(v18.s1, 36, 51));
        this.H = new bi9(R.raw.voice_muted, cm.M(16.0f), cm.M(20.0f), true, null);
        ox4 ox4Var = new ox4(this, context);
        this.y = ox4Var;
        m7c.s(ox4Var, j6c.u7, f6cVar, PorterDuff.Mode.SRC_IN);
        this.y.setBackground(j6c.c0(j6c.u0(i5, f6cVar) & 436207615, 1, cm.M(14.0f)));
        this.y.setAnimation(this.H);
        this.y.setScaleType(scaleType);
        this.y.setVisibility(8);
        addView(this.y, zdf.d(36, 36.0f, 53, 0.0f, 0.0f, 2.0f, 0.0f));
        final byte b5 = 4;
        this.y.setOnClickListener(new View.OnClickListener(this) { // from class: gx4
            public final /* synthetic */ FragmentContextView b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                bg2 groupCall;
                int i32;
                long j;
                TL_stories.StoryItem t;
                byte b32 = b5;
                boolean z = false;
                FragmentContextView fragmentContextView = this.b;
                switch (b32) {
                    case 0:
                        float[] fArr = FragmentContextView.Z0;
                        t12 t12Var = fragmentContextView.n;
                        f6c f6cVar2 = fragmentContextView.t0;
                        e eVar = fragmentContextView.h;
                        if (fragmentContextView.a0 == 2) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, f6cVar2, eVar.getParentActivity());
                            String M0 = on6.M0(2131744359, null);
                            ee eeVar = alertDialog$Builder.a;
                            eeVar.V = M0;
                            if (eVar instanceof bp3) {
                                eeVar.X = on6.M0(2131744361, null);
                            } else {
                                TLRPC.Chat e = t12Var.e();
                                TLRPC.User j2 = t12Var.j();
                                if (e != null) {
                                    eeVar.X = cm.V2(on6.a0("StopLiveLocationAlertToGroupText", null, 2131744360, e.title));
                                } else if (j2 != null) {
                                    eeVar.X = cm.V2(on6.a0("StopLiveLocationAlertToUserText", null, 2131744358, muc.k(j2, true)));
                                } else {
                                    eeVar.X = on6.M0(2131754105, null);
                                }
                            }
                            alertDialog$Builder.j(on6.M0(2131744365, null), new fx4(fragmentContextView));
                            alertDialog$Builder.g(on6.M0(2131752564, null), null);
                            alertDialog$Builder.o();
                            TextView textView = (TextView) eeVar.d(-1);
                            if (textView != null) {
                                m7c.X(textView, j6c.k7, f6cVar2);
                                break;
                            }
                        } else {
                            MediaController.x().l(true, true, false, false);
                            break;
                        }
                        break;
                    case 1:
                        float[] fArr2 = FragmentContextView.Z0;
                        t12 t12Var2 = fragmentContextView.n;
                        f6c f6cVar3 = fragmentContextView.t0;
                        e eVar2 = fragmentContextView.h;
                        int i42 = fragmentContextView.a0;
                        if (i42 == 6) {
                            wl6 wl6Var = wl6.Q;
                            if (wl6Var != null) {
                                long j3 = wl6Var.b;
                                int i52 = wl6Var.e;
                                if (i52 != ztc.w0) {
                                    LaunchActivity launchActivity = LaunchActivity.L1;
                                    if (launchActivity != null) {
                                        launchActivity.N0(i52);
                                    }
                                }
                                e S = LaunchActivity.S();
                                if (S != null && (t = ep7.s1(i52).O1().t(wl6Var.c, j3)) != null) {
                                    t.dialogId = j3;
                                    S.getOrCreateStoryViewer(i52).E(i52, fragmentContextView.getContext(), t, null);
                                    break;
                                }
                            }
                        } else if (i42 == 0) {
                            ug7 ug7Var = MediaController.x().y0;
                            if (eVar2 != null && ug7Var != null) {
                                if (ug7Var.N3()) {
                                    Activity X = cm.X(fragmentContextView.getContext());
                                    if (X instanceof LaunchActivity) {
                                        new z30(X, f6cVar3).show();
                                        break;
                                    } else if (cm.F1(LaunchActivity.L1)) {
                                        new z30(LaunchActivity.L1, f6cVar3).show();
                                        break;
                                    }
                                } else if (ug7.B0(ug7Var.k) == (t12Var2 != null ? t12Var2.a() : 0L)) {
                                    fragmentContextView.n.l(ug7Var.f1(), 0, false, 0, true, 0);
                                    break;
                                } else {
                                    long B0 = ug7.B0(ug7Var.k);
                                    Bundle bundle = new Bundle();
                                    if (gl3.B(B0)) {
                                        bundle.putInt("enc_id", (int) (B0 & 4294967295L));
                                    } else if (gl3.D(B0)) {
                                        bundle.putLong("user_id", B0);
                                    } else {
                                        bundle.putLong("chat_id", -B0);
                                    }
                                    bundle.putInt("message_id", ug7Var.f1());
                                    eVar2.presentFragment(new zw1(bundle), eVar2 instanceof zw1);
                                    break;
                                }
                            }
                        } else if (i42 == 1) {
                            fragmentContextView.getContext().startActivity(new Intent(fragmentContextView.getContext(), (Class<?>) LaunchActivity.class).setAction("voip"));
                            break;
                        } else if (i42 == 2) {
                            int i6 = ztc.w0;
                            if (t12Var2 != null) {
                                j = t12Var2.a();
                                i32 = eVar2.getCurrentAccount();
                            } else {
                                if (jp6.g() == 1) {
                                    for (int i7 = 0; i7 < 4; i7++) {
                                        if (!jp6.f(i7).M.isEmpty()) {
                                            ip6 ip6Var = (ip6) jp6.f(i7).M.get(0);
                                            j = ip6Var.a;
                                            i32 = ip6Var.h.K1;
                                        }
                                    }
                                }
                                i32 = i6;
                                j = 0;
                            }
                            if (j != 0) {
                                fragmentContextView.k(jp6.f(i32).h(j));
                                break;
                            } else {
                                eVar2.showDialog(new j1b(fragmentContextView.getContext(), new fx4(fragmentContextView), f6cVar3));
                                break;
                            }
                        } else if (i42 != 3) {
                            if (i42 != 4) {
                                if (i42 == 5) {
                                    zw1 zw1Var = (zw1) eVar2;
                                    if (eVar2.getSendMessagesHelper().A(zw1Var.a()) != null) {
                                        j06 j06Var = new j06(fragmentContextView.getContext(), null, zw1Var, f6cVar3);
                                        j06Var.J0 = new n1(fragmentContextView, (byte) 22);
                                        eVar2.showDialog(j06Var);
                                        fragmentContextView.c(false);
                                        break;
                                    }
                                }
                            } else if (eVar2.getParentActivity() != null && (groupCall = t12Var2.getGroupCall()) != null) {
                                TLRPC.Chat M02 = eVar2.getMessagesController().M0(Long.valueOf(groupCall.c));
                                TLRPC.GroupCall groupCall2 = groupCall.b;
                                if (groupCall2 != null && !groupCall2.rtmp_stream) {
                                    z = true;
                                }
                                u5d.l(M02, null, false, Boolean.valueOf(z), eVar2.getParentActivity(), eVar2, eVar2.getAccountInstance());
                                break;
                            }
                        } else if (VoIPService.getSharedInstance() != null && (fragmentContextView.getContext() instanceof LaunchActivity)) {
                            rk5.N0((LaunchActivity) fragmentContextView.getContext(), k5.a(VoIPService.getSharedInstance().getAccount()), null, null, false, null);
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
                                bg2 bg2Var = sharedInstance.groupCall;
                                TLRPC.Chat chat = sharedInstance.getChat();
                                TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) bg2Var.d.f(sharedInstance.getSelfId());
                                if (groupCallParticipant != null && !groupCallParticipant.can_self_unmute && groupCallParticipant.muted && !dg2.w(14, chat)) {
                                }
                            }
                            boolean z2 = !sharedInstance.isMicMute();
                            fragmentContextView.S = z2;
                            sharedInstance.setMicMute(z2, false, true);
                            if (fragmentContextView.H.L(fragmentContextView.S ? 15 : 29)) {
                                boolean z3 = fragmentContextView.S;
                                bi9 bi9Var = fragmentContextView.H;
                                if (z3) {
                                    bi9Var.I(0);
                                } else {
                                    bi9Var.I(14);
                                }
                            }
                            fragmentContextView.y.d();
                            j6c.D0().c(true);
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
        m7c.s(this.I, i5, f6cVar, mode);
        this.I.setBackground(j6c.c0(j6c.u0(i5, f6cVar) & 436207615, 1, cm.M(14.0f)));
        this.I.setScaleType(scaleType);
        addView(this.I, zdf.d(36, 36.0f, 53, 0.0f, 0.0f, 4.0f, 0.0f));
        this.I.setOnClickListener(new View.OnClickListener(this) { // from class: gx4
            public final /* synthetic */ FragmentContextView b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                bg2 groupCall;
                int i32;
                long j;
                TL_stories.StoryItem t;
                byte b32 = b3;
                boolean z = false;
                FragmentContextView fragmentContextView = this.b;
                switch (b32) {
                    case 0:
                        float[] fArr = FragmentContextView.Z0;
                        t12 t12Var = fragmentContextView.n;
                        f6c f6cVar2 = fragmentContextView.t0;
                        e eVar = fragmentContextView.h;
                        if (fragmentContextView.a0 == 2) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, f6cVar2, eVar.getParentActivity());
                            String M0 = on6.M0(2131744359, null);
                            ee eeVar = alertDialog$Builder.a;
                            eeVar.V = M0;
                            if (eVar instanceof bp3) {
                                eeVar.X = on6.M0(2131744361, null);
                            } else {
                                TLRPC.Chat e = t12Var.e();
                                TLRPC.User j2 = t12Var.j();
                                if (e != null) {
                                    eeVar.X = cm.V2(on6.a0("StopLiveLocationAlertToGroupText", null, 2131744360, e.title));
                                } else if (j2 != null) {
                                    eeVar.X = cm.V2(on6.a0("StopLiveLocationAlertToUserText", null, 2131744358, muc.k(j2, true)));
                                } else {
                                    eeVar.X = on6.M0(2131754105, null);
                                }
                            }
                            alertDialog$Builder.j(on6.M0(2131744365, null), new fx4(fragmentContextView));
                            alertDialog$Builder.g(on6.M0(2131752564, null), null);
                            alertDialog$Builder.o();
                            TextView textView = (TextView) eeVar.d(-1);
                            if (textView != null) {
                                m7c.X(textView, j6c.k7, f6cVar2);
                                break;
                            }
                        } else {
                            MediaController.x().l(true, true, false, false);
                            break;
                        }
                        break;
                    case 1:
                        float[] fArr2 = FragmentContextView.Z0;
                        t12 t12Var2 = fragmentContextView.n;
                        f6c f6cVar3 = fragmentContextView.t0;
                        e eVar2 = fragmentContextView.h;
                        int i42 = fragmentContextView.a0;
                        if (i42 == 6) {
                            wl6 wl6Var = wl6.Q;
                            if (wl6Var != null) {
                                long j3 = wl6Var.b;
                                int i52 = wl6Var.e;
                                if (i52 != ztc.w0) {
                                    LaunchActivity launchActivity = LaunchActivity.L1;
                                    if (launchActivity != null) {
                                        launchActivity.N0(i52);
                                    }
                                }
                                e S = LaunchActivity.S();
                                if (S != null && (t = ep7.s1(i52).O1().t(wl6Var.c, j3)) != null) {
                                    t.dialogId = j3;
                                    S.getOrCreateStoryViewer(i52).E(i52, fragmentContextView.getContext(), t, null);
                                    break;
                                }
                            }
                        } else if (i42 == 0) {
                            ug7 ug7Var = MediaController.x().y0;
                            if (eVar2 != null && ug7Var != null) {
                                if (ug7Var.N3()) {
                                    Activity X = cm.X(fragmentContextView.getContext());
                                    if (X instanceof LaunchActivity) {
                                        new z30(X, f6cVar3).show();
                                        break;
                                    } else if (cm.F1(LaunchActivity.L1)) {
                                        new z30(LaunchActivity.L1, f6cVar3).show();
                                        break;
                                    }
                                } else if (ug7.B0(ug7Var.k) == (t12Var2 != null ? t12Var2.a() : 0L)) {
                                    fragmentContextView.n.l(ug7Var.f1(), 0, false, 0, true, 0);
                                    break;
                                } else {
                                    long B0 = ug7.B0(ug7Var.k);
                                    Bundle bundle = new Bundle();
                                    if (gl3.B(B0)) {
                                        bundle.putInt("enc_id", (int) (B0 & 4294967295L));
                                    } else if (gl3.D(B0)) {
                                        bundle.putLong("user_id", B0);
                                    } else {
                                        bundle.putLong("chat_id", -B0);
                                    }
                                    bundle.putInt("message_id", ug7Var.f1());
                                    eVar2.presentFragment(new zw1(bundle), eVar2 instanceof zw1);
                                    break;
                                }
                            }
                        } else if (i42 == 1) {
                            fragmentContextView.getContext().startActivity(new Intent(fragmentContextView.getContext(), (Class<?>) LaunchActivity.class).setAction("voip"));
                            break;
                        } else if (i42 == 2) {
                            int i6 = ztc.w0;
                            if (t12Var2 != null) {
                                j = t12Var2.a();
                                i32 = eVar2.getCurrentAccount();
                            } else {
                                if (jp6.g() == 1) {
                                    for (int i7 = 0; i7 < 4; i7++) {
                                        if (!jp6.f(i7).M.isEmpty()) {
                                            ip6 ip6Var = (ip6) jp6.f(i7).M.get(0);
                                            j = ip6Var.a;
                                            i32 = ip6Var.h.K1;
                                        }
                                    }
                                }
                                i32 = i6;
                                j = 0;
                            }
                            if (j != 0) {
                                fragmentContextView.k(jp6.f(i32).h(j));
                                break;
                            } else {
                                eVar2.showDialog(new j1b(fragmentContextView.getContext(), new fx4(fragmentContextView), f6cVar3));
                                break;
                            }
                        } else if (i42 != 3) {
                            if (i42 != 4) {
                                if (i42 == 5) {
                                    zw1 zw1Var = (zw1) eVar2;
                                    if (eVar2.getSendMessagesHelper().A(zw1Var.a()) != null) {
                                        j06 j06Var = new j06(fragmentContextView.getContext(), null, zw1Var, f6cVar3);
                                        j06Var.J0 = new n1(fragmentContextView, (byte) 22);
                                        eVar2.showDialog(j06Var);
                                        fragmentContextView.c(false);
                                        break;
                                    }
                                }
                            } else if (eVar2.getParentActivity() != null && (groupCall = t12Var2.getGroupCall()) != null) {
                                TLRPC.Chat M02 = eVar2.getMessagesController().M0(Long.valueOf(groupCall.c));
                                TLRPC.GroupCall groupCall2 = groupCall.b;
                                if (groupCall2 != null && !groupCall2.rtmp_stream) {
                                    z = true;
                                }
                                u5d.l(M02, null, false, Boolean.valueOf(z), eVar2.getParentActivity(), eVar2, eVar2.getAccountInstance());
                                break;
                            }
                        } else if (VoIPService.getSharedInstance() != null && (fragmentContextView.getContext() instanceof LaunchActivity)) {
                            rk5.N0((LaunchActivity) fragmentContextView.getContext(), k5.a(VoIPService.getSharedInstance().getAccount()), null, null, false, null);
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
                                bg2 bg2Var = sharedInstance.groupCall;
                                TLRPC.Chat chat = sharedInstance.getChat();
                                TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) bg2Var.d.f(sharedInstance.getSelfId());
                                if (groupCallParticipant != null && !groupCallParticipant.can_self_unmute && groupCallParticipant.muted && !dg2.w(14, chat)) {
                                }
                            }
                            boolean z2 = !sharedInstance.isMicMute();
                            fragmentContextView.S = z2;
                            sharedInstance.setMicMute(z2, false, true);
                            if (fragmentContextView.H.L(fragmentContextView.S ? 15 : 29)) {
                                boolean z3 = fragmentContextView.S;
                                bi9 bi9Var = fragmentContextView.H;
                                if (z3) {
                                    bi9Var.I(0);
                                } else {
                                    bi9Var.I(14);
                                }
                            }
                            fragmentContextView.y.d();
                            j6c.D0().c(true);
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
        addView(b6Var, zdf.d(-1, -2.0f, 48, 96.0f, 3.0f, 96.0f, 0.0f));
        setOnClickListener(new View.OnClickListener(this) { // from class: gx4
            public final /* synthetic */ FragmentContextView b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                bg2 groupCall;
                int i32;
                long j;
                TL_stories.StoryItem t;
                byte b32 = b;
                boolean z = false;
                FragmentContextView fragmentContextView = this.b;
                switch (b32) {
                    case 0:
                        float[] fArr = FragmentContextView.Z0;
                        t12 t12Var = fragmentContextView.n;
                        f6c f6cVar2 = fragmentContextView.t0;
                        e eVar = fragmentContextView.h;
                        if (fragmentContextView.a0 == 2) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, f6cVar2, eVar.getParentActivity());
                            String M0 = on6.M0(2131744359, null);
                            ee eeVar = alertDialog$Builder.a;
                            eeVar.V = M0;
                            if (eVar instanceof bp3) {
                                eeVar.X = on6.M0(2131744361, null);
                            } else {
                                TLRPC.Chat e = t12Var.e();
                                TLRPC.User j2 = t12Var.j();
                                if (e != null) {
                                    eeVar.X = cm.V2(on6.a0("StopLiveLocationAlertToGroupText", null, 2131744360, e.title));
                                } else if (j2 != null) {
                                    eeVar.X = cm.V2(on6.a0("StopLiveLocationAlertToUserText", null, 2131744358, muc.k(j2, true)));
                                } else {
                                    eeVar.X = on6.M0(2131754105, null);
                                }
                            }
                            alertDialog$Builder.j(on6.M0(2131744365, null), new fx4(fragmentContextView));
                            alertDialog$Builder.g(on6.M0(2131752564, null), null);
                            alertDialog$Builder.o();
                            TextView textView = (TextView) eeVar.d(-1);
                            if (textView != null) {
                                m7c.X(textView, j6c.k7, f6cVar2);
                                break;
                            }
                        } else {
                            MediaController.x().l(true, true, false, false);
                            break;
                        }
                        break;
                    case 1:
                        float[] fArr2 = FragmentContextView.Z0;
                        t12 t12Var2 = fragmentContextView.n;
                        f6c f6cVar3 = fragmentContextView.t0;
                        e eVar2 = fragmentContextView.h;
                        int i42 = fragmentContextView.a0;
                        if (i42 == 6) {
                            wl6 wl6Var = wl6.Q;
                            if (wl6Var != null) {
                                long j3 = wl6Var.b;
                                int i52 = wl6Var.e;
                                if (i52 != ztc.w0) {
                                    LaunchActivity launchActivity = LaunchActivity.L1;
                                    if (launchActivity != null) {
                                        launchActivity.N0(i52);
                                    }
                                }
                                e S = LaunchActivity.S();
                                if (S != null && (t = ep7.s1(i52).O1().t(wl6Var.c, j3)) != null) {
                                    t.dialogId = j3;
                                    S.getOrCreateStoryViewer(i52).E(i52, fragmentContextView.getContext(), t, null);
                                    break;
                                }
                            }
                        } else if (i42 == 0) {
                            ug7 ug7Var = MediaController.x().y0;
                            if (eVar2 != null && ug7Var != null) {
                                if (ug7Var.N3()) {
                                    Activity X = cm.X(fragmentContextView.getContext());
                                    if (X instanceof LaunchActivity) {
                                        new z30(X, f6cVar3).show();
                                        break;
                                    } else if (cm.F1(LaunchActivity.L1)) {
                                        new z30(LaunchActivity.L1, f6cVar3).show();
                                        break;
                                    }
                                } else if (ug7.B0(ug7Var.k) == (t12Var2 != null ? t12Var2.a() : 0L)) {
                                    fragmentContextView.n.l(ug7Var.f1(), 0, false, 0, true, 0);
                                    break;
                                } else {
                                    long B0 = ug7.B0(ug7Var.k);
                                    Bundle bundle = new Bundle();
                                    if (gl3.B(B0)) {
                                        bundle.putInt("enc_id", (int) (B0 & 4294967295L));
                                    } else if (gl3.D(B0)) {
                                        bundle.putLong("user_id", B0);
                                    } else {
                                        bundle.putLong("chat_id", -B0);
                                    }
                                    bundle.putInt("message_id", ug7Var.f1());
                                    eVar2.presentFragment(new zw1(bundle), eVar2 instanceof zw1);
                                    break;
                                }
                            }
                        } else if (i42 == 1) {
                            fragmentContextView.getContext().startActivity(new Intent(fragmentContextView.getContext(), (Class<?>) LaunchActivity.class).setAction("voip"));
                            break;
                        } else if (i42 == 2) {
                            int i6 = ztc.w0;
                            if (t12Var2 != null) {
                                j = t12Var2.a();
                                i32 = eVar2.getCurrentAccount();
                            } else {
                                if (jp6.g() == 1) {
                                    for (int i7 = 0; i7 < 4; i7++) {
                                        if (!jp6.f(i7).M.isEmpty()) {
                                            ip6 ip6Var = (ip6) jp6.f(i7).M.get(0);
                                            j = ip6Var.a;
                                            i32 = ip6Var.h.K1;
                                        }
                                    }
                                }
                                i32 = i6;
                                j = 0;
                            }
                            if (j != 0) {
                                fragmentContextView.k(jp6.f(i32).h(j));
                                break;
                            } else {
                                eVar2.showDialog(new j1b(fragmentContextView.getContext(), new fx4(fragmentContextView), f6cVar3));
                                break;
                            }
                        } else if (i42 != 3) {
                            if (i42 != 4) {
                                if (i42 == 5) {
                                    zw1 zw1Var = (zw1) eVar2;
                                    if (eVar2.getSendMessagesHelper().A(zw1Var.a()) != null) {
                                        j06 j06Var = new j06(fragmentContextView.getContext(), null, zw1Var, f6cVar3);
                                        j06Var.J0 = new n1(fragmentContextView, (byte) 22);
                                        eVar2.showDialog(j06Var);
                                        fragmentContextView.c(false);
                                        break;
                                    }
                                }
                            } else if (eVar2.getParentActivity() != null && (groupCall = t12Var2.getGroupCall()) != null) {
                                TLRPC.Chat M02 = eVar2.getMessagesController().M0(Long.valueOf(groupCall.c));
                                TLRPC.GroupCall groupCall2 = groupCall.b;
                                if (groupCall2 != null && !groupCall2.rtmp_stream) {
                                    z = true;
                                }
                                u5d.l(M02, null, false, Boolean.valueOf(z), eVar2.getParentActivity(), eVar2, eVar2.getAccountInstance());
                                break;
                            }
                        } else if (VoIPService.getSharedInstance() != null && (fragmentContextView.getContext() instanceof LaunchActivity)) {
                            rk5.N0((LaunchActivity) fragmentContextView.getContext(), k5.a(VoIPService.getSharedInstance().getAccount()), null, null, false, null);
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
                                bg2 bg2Var = sharedInstance.groupCall;
                                TLRPC.Chat chat = sharedInstance.getChat();
                                TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) bg2Var.d.f(sharedInstance.getSelfId());
                                if (groupCallParticipant != null && !groupCallParticipant.can_self_unmute && groupCallParticipant.muted && !dg2.w(14, chat)) {
                                }
                            }
                            boolean z2 = !sharedInstance.isMicMute();
                            fragmentContextView.S = z2;
                            sharedInstance.setMicMute(z2, false, true);
                            if (fragmentContextView.H.L(fragmentContextView.S ? 15 : 29)) {
                                boolean z3 = fragmentContextView.S;
                                bi9 bi9Var = fragmentContextView.H;
                                if (z3) {
                                    bi9Var.I(0);
                                } else {
                                    bi9Var.I(14);
                                }
                            }
                            fragmentContextView.y.d();
                            j6c.D0().c(true);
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
        t12 t12Var = this.n;
        if (t12Var != null) {
            byte b = 3;
            if (this.W && ((i = this.a0) == 1 || i == 3)) {
                return;
            }
            b();
            org.telegram.ui.ActionBar.e eVar = this.h;
            eoa A = eVar.getSendMessagesHelper().A(t12Var.a());
            View fragmentView = eVar.getFragmentView();
            if (!z && fragmentView != null && (fragmentView.getParent() == null || ((View) fragmentView.getParent()).getVisibility() != 0)) {
                z = true;
            }
            Dialog visibleDialog = eVar.getVisibleDialog();
            if ((j() || t12Var.p() || ((visibleDialog instanceof j06) && !((j06) visibleDialog).L)) && A != null) {
                A = null;
            }
            ro roVar = this.x0;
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
                roVar.d();
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.f = animatorSet2;
                animatorSet2.playTogether(ObjectAnimator.ofFloat(this, "topPadding", 0.0f));
                this.f.setDuration(220L);
                this.f.setInterpolator(i83.f);
                this.f.addListener(new jx4(this, b));
                this.f.start();
                return;
            }
            if (this.a0 != 5 && this.f != null && !z) {
                this.C0 = true;
                return;
            }
            r(5);
            if (z && this.V == 0.0f) {
                setTopPadding(cm.N(getStyleHeight()));
                qx4 qx4Var = this.s0;
                if (qx4Var != null) {
                    ((rwa) qx4Var).b(true);
                    ((rwa) this.s0).b(false);
                }
            }
            if (!this.W) {
                if (!z) {
                    AnimatorSet animatorSet3 = this.f;
                    if (animatorSet3 != null) {
                        animatorSet3.cancel();
                        this.f = null;
                    }
                    roVar.d();
                    this.f = new AnimatorSet();
                    qx4 qx4Var2 = this.s0;
                    if (qx4Var2 != null) {
                        ((rwa) qx4Var2).b(true);
                    }
                    this.f.playTogether(ObjectAnimator.ofFloat(this, "topPadding", cm.N(getStyleHeight())));
                    this.f.setDuration(200L);
                    this.f.addListener(new jx4(this, (byte) 4));
                    this.f.start();
                }
                this.W = true;
                setVisibility(0);
            }
            int i3 = this.T;
            int i4 = A.l;
            if (i3 != i4) {
                this.T = i4;
                this.d.b(cm.V2(on6.a0("ImportUploading", null, 2131748907, Integer.valueOf(i4))), false);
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
        boolean z2 = eVar instanceof bp3;
        byte b = 0;
        boolean i = z2 ? jp6.g() != 0 : jp6.f(eVar.getCurrentAccount()).i(this.n.a());
        rz3 rz3Var = this.w0;
        if (!i) {
            this.v0 = -1;
            cm.r(rz3Var);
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
                this.f.addListener(new jx4(this, (byte) 11));
                this.f.start();
                return;
            }
            return;
        }
        b();
        r(2);
        this.b.setImageDrawable(new yva(getContext(), 1));
        if (z && this.V == 0.0f) {
            setTopPadding(cm.N(getStyleHeight()));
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
                animatorSet4.playTogether(ObjectAnimator.ofFloat(this, "topPadding", cm.N(getStyleHeight())));
                this.f.setDuration(200L);
                this.f.addListener(new jx4(this, b));
                this.f.start();
            }
            this.W = true;
            setVisibility(0);
        }
        if (!z2) {
            rz3Var.run();
            f();
            return;
        }
        String M02 = on6.M0(2131748522, null);
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < 4; i2++) {
            arrayList.addAll(jp6.f(i2).M);
        }
        if (arrayList.size() == 1) {
            ip6 ip6Var = (ip6) arrayList.get(0);
            long B0 = ug7.B0(ip6Var.h.k);
            boolean D = gl3.D(B0);
            ug7 ug7Var = ip6Var.h;
            if (D) {
                G = muc.k(ep7.s1(ug7Var.K1).X1(Long.valueOf(B0)), true);
                M0 = on6.M0(2131753950, null);
            } else {
                TLRPC.Chat M03 = ep7.s1(ug7Var.K1).M0(Long.valueOf(-B0));
                G = M03 != null ? M03.title : "";
                M0 = on6.M0(2131753949, null);
            }
        } else {
            G = on6.G(arrayList.size(), "Chats", new Object[0]);
            M0 = on6.M0(2131753948, null);
        }
        String format = String.format(M0, M02, G);
        int indexOf = format.indexOf(M02);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(format);
        int i3 = 0;
        while (i3 < 2) {
            mx4 mx4Var = this.d;
            TextView textView = i3 == 0 ? mx4Var.getTextView() : mx4Var.getNextTextView();
            if (textView != null) {
                textView.setEllipsize(TextUtils.TruncateAt.END);
            }
            i3++;
        }
        spannableStringBuilder.setSpan(new wqc(cm.o(), j6c.u0(j6c.n7, this.t0)), indexOf, M02.length() + indexOf, 18);
        this.d.b(spannableStringBuilder, false);
    }

    @Override // r18
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        VoIPService sharedInstance;
        TLRPC.GroupCallParticipant groupCallParticipant;
        if (i == v18.I4) {
            d(false);
            return;
        }
        if (i == v18.H2) {
            e(false);
            return;
        }
        int i3 = v18.K4;
        t12 t12Var = this.n;
        if (i == i3) {
            if (t12Var != null) {
                if (t12Var.a() == ((Long) objArr[0]).longValue()) {
                    f();
                    return;
                }
                return;
            }
            return;
        }
        if (i == v18.j2 || i == v18.i2 || i == v18.h2 || i == v18.E2) {
            int i4 = this.a0;
            if (i4 == 1 || i4 == 3 || i4 == 4) {
                a(false);
            }
            g(false);
            return;
        }
        int i5 = v18.w2;
        if (i == i5 || i == v18.x2 || i == v18.G2) {
            a(false);
            if (this.a0 != 3 || (sharedInstance = VoIPService.getSharedInstance()) == null || sharedInstance.groupCall == null) {
                return;
            }
            if (i == i5) {
                sharedInstance.registerStateListener(this);
            }
            int callState = sharedInstance.getCallState();
            if (callState == 1 || callState == 2 || callState == 6 || callState == 5 || this.y == null || (groupCallParticipant = (TLRPC.GroupCallParticipant) sharedInstance.groupCall.d.f(sharedInstance.getSelfId())) == null || groupCallParticipant.can_self_unmute || !groupCallParticipant.muted || dg2.w(14, sharedInstance.getChat())) {
                return;
            }
            sharedInstance.setMicMute(true, false, false);
            long uptimeMillis = SystemClock.uptimeMillis();
            this.y.dispatchTouchEvent(MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0));
            return;
        }
        if (i == v18.D2) {
            b();
            if (this.W && this.a0 == 4) {
                bg2 groupCall = t12Var.getGroupCall();
                if (groupCall != null && this.e != null) {
                    if (groupCall.k()) {
                        this.e.b(on6.W(4, groupCall.b.schedule_date, true), false);
                    } else {
                        TLRPC.GroupCall groupCall2 = groupCall.b;
                        int i6 = groupCall2.participants_count;
                        mx4 mx4Var = this.e;
                        boolean z = groupCall2.rtmp_stream;
                        if (i6 == 0) {
                            mx4Var.b(on6.M0(z ? 2131743054 : 2131748296, null), false);
                        } else {
                            mx4Var.b(on6.G(i6, z ? "ViewersWatching" : "Participants", new Object[0]), false);
                        }
                    }
                }
                o(true);
                return;
            }
            return;
        }
        if (i == v18.x1) {
            int i7 = this.a0;
            if (i7 == 1 || i7 == 3 || i7 == 4) {
                a(false);
            }
            c(false);
            return;
        }
        if (i == v18.O4) {
            q(true);
            return;
        }
        int i8 = v18.S4;
        hd1 hd1Var = this.a;
        if (i == i8) {
            if (VoIPService.getSharedInstance() == null || VoIPService.getSharedInstance().isMicMute()) {
                this.Q0 = 0.0f;
            } else {
                this.Q0 = Math.min(8500.0f, ((Float) objArr[0]).floatValue() * 4000.0f) / 8500.0f;
            }
            if (VoIPService.getSharedInstance() != null) {
                j6c.D0().a(Math.max(this.P0, this.Q0));
                hd1Var.f(Math.max(this.P0, this.Q0));
                return;
            }
            return;
        }
        if (i != v18.T4) {
            if (i == v18.g2 && this.a0 == 0) {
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
            j6c.D0().a(Math.max(this.P0, this.Q0));
            hd1Var.f(Math.max(this.P0, this.Q0));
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
        rx4 rx4Var;
        ug7 ug7Var;
        if (this.r != null) {
            if (!this.U0 || getVisibility() == 0) {
                int i2 = this.a0;
                float f12 = 1.0f;
                if (i2 == 3 || i2 == 1) {
                    j6c.D0().c(this.S0);
                    this.a.h(this.S0);
                    getStyleHeight();
                    Typeface typeface = cm.a;
                    r D0 = j6c.D0();
                    float measuredWidth = getMeasuredWidth();
                    float measuredHeight = getMeasuredHeight();
                    Paint paint = D0.m;
                    int i3 = 0;
                    while (true) {
                        rx4[] rx4VarArr = D0.a;
                        if (i3 >= rx4VarArr.length) {
                            break;
                        }
                        rx4 rx4Var2 = rx4VarArr[i3];
                        int i4 = rx4Var2.i;
                        if (i4 == 0) {
                            if (rx4Var2.j != j6c.v0(null, rx4Var2.m, false) || rx4Var2.k != j6c.v0(null, rx4Var2.n, false)) {
                                rx4Var2.a();
                            }
                        } else if (i4 == 1) {
                            if (rx4Var2.j != j6c.v0(null, rx4Var2.o, false) || rx4Var2.k != j6c.v0(null, rx4Var2.p, false)) {
                                rx4Var2.a();
                            }
                        } else if (i4 == 3 && (rx4Var2.j != j6c.v0(null, rx4Var2.q, false) || rx4Var2.k != j6c.v0(null, rx4Var2.r, false))) {
                            rx4Var2.a();
                        }
                        i3++;
                    }
                    boolean z5 = D0.l.size() > 0;
                    if (0.0f <= measuredHeight) {
                        rx4 rx4Var3 = D0.b;
                        if (rx4Var3 != null && (rx4Var = D0.c) != null) {
                            int i5 = rx4Var.i;
                            int i6 = rx4Var3.i;
                            if ((i6 == 1 && i5 == 0) || (i5 == 1 && i6 == 0)) {
                                z = true;
                                boolean z6 = z5;
                                if (z5) {
                                    f2 = 0.0f;
                                    j = 0;
                                } else {
                                    long elapsedRealtime = SystemClock.elapsedRealtime();
                                    f2 = 0.0f;
                                    long j3 = elapsedRealtime - D0.j;
                                    D0.j = elapsedRealtime;
                                    if (j3 > 20) {
                                        j3 = 17;
                                    }
                                    j = j3;
                                    if (j3 < 3) {
                                        z2 = false;
                                        float f13 = 0.0f;
                                        if (z2) {
                                            float f14 = D0.g;
                                            float f15 = D0.e;
                                            if (f14 != f15) {
                                                float f16 = D0.h;
                                                float f17 = (j * f16) + f15;
                                                D0.e = f17;
                                                if (f16 > 0.0f) {
                                                    if (f17 > f14) {
                                                        D0.e = f14;
                                                    }
                                                } else if (f17 < f14) {
                                                    D0.e = f14;
                                                }
                                                invalidate();
                                            }
                                            float f18 = D0.g;
                                            float f19 = D0.f;
                                            if (f18 != f19) {
                                                float f20 = D0.i;
                                                float f21 = (j * f20) + f19;
                                                D0.f = f21;
                                                if (f20 > 0.0f) {
                                                    if (f21 > f18) {
                                                        D0.f = f18;
                                                    }
                                                } else if (f21 < f18) {
                                                    D0.f = f18;
                                                }
                                                invalidate();
                                            }
                                            if (D0.c != null) {
                                                float f22 = (j / 250.0f) + D0.k;
                                                D0.k = f22;
                                                if (f22 > 1.0f) {
                                                    D0.k = 1.0f;
                                                    D0.c = null;
                                                }
                                                invalidate();
                                            }
                                        }
                                        i = 0;
                                        while (i < 2) {
                                            if (i != 0) {
                                                rx4 rx4Var4 = D0.b;
                                                if (rx4Var4 == null) {
                                                    break;
                                                }
                                                f3 = f12;
                                                float f23 = D0.c != null ? D0.k : f3;
                                                if (z2) {
                                                    f6 = 0.0f;
                                                    int i7 = (int) (measuredHeight - f2);
                                                    int i8 = (int) (measuredWidth - 0.0f);
                                                    float f24 = f13;
                                                    float f25 = D0.e;
                                                    f4 = f23;
                                                    Matrix matrix = rx4Var4.h;
                                                    z3 = z2;
                                                    int i9 = rx4Var4.i;
                                                    if (i9 == 2) {
                                                        f5 = measuredWidth;
                                                        z4 = z;
                                                    } else {
                                                        float f26 = rx4Var4.e;
                                                        if (f26 == f24 || rx4Var4.f >= f26) {
                                                            SecureRandom secureRandom = Utilities.b;
                                                            f8 = f25;
                                                            rx4Var4.e = secureRandom.nextInt(700) + 500;
                                                            rx4Var4.f = f24;
                                                            if (rx4Var4.a == -1.0f) {
                                                                z4 = z;
                                                                if (i9 == 3) {
                                                                    f5 = measuredWidth;
                                                                    f9 = 100.0f;
                                                                    rx4Var4.a = ny6.b(secureRandom.nextInt(100), 0.05f, 100.0f, -0.3f);
                                                                    rx4Var4.b = ny6.b(secureRandom.nextInt(100), 0.05f, 100.0f, 0.7f);
                                                                } else {
                                                                    f5 = measuredWidth;
                                                                    f9 = 100.0f;
                                                                    if (i9 == 0) {
                                                                        rx4Var4.a = ny6.b(secureRandom.nextInt(100), 0.2f, 100.0f, -0.3f);
                                                                        rx4Var4.b = ny6.b(secureRandom.nextInt(100), 0.3f, 100.0f, 0.7f);
                                                                    } else {
                                                                        rx4Var4.a = y40.B(secureRandom.nextInt(100), 100.0f, 0.2f, 1.1f);
                                                                        rx4Var4.b = (secureRandom.nextInt(100) * 4.0f) / 100.0f;
                                                                    }
                                                                }
                                                            } else {
                                                                f5 = measuredWidth;
                                                                z4 = z;
                                                                f9 = 100.0f;
                                                            }
                                                            rx4Var4.c = rx4Var4.a;
                                                            rx4Var4.d = rx4Var4.b;
                                                            if (i9 == 3) {
                                                                rx4Var4.a = ny6.b(secureRandom.nextInt(100), 0.05f, f9, -0.3f);
                                                                rx4Var4.b = ny6.b(secureRandom.nextInt(100), 0.05f, f9, 0.7f);
                                                            } else if (i9 == 0) {
                                                                rx4Var4.a = ny6.b(secureRandom.nextInt(100), 0.2f, f9, -0.3f);
                                                                rx4Var4.b = ny6.b(secureRandom.nextInt(100), 0.3f, f9, 0.7f);
                                                            } else {
                                                                rx4Var4.a = y40.B(secureRandom.nextInt(100), f9, 0.2f, 1.1f);
                                                                rx4Var4.b = (secureRandom.nextInt(100) * 4.0f) / f9;
                                                            }
                                                        } else {
                                                            f8 = f25;
                                                            f5 = measuredWidth;
                                                            z4 = z;
                                                        }
                                                        float f27 = j;
                                                        float f28 = (f27 * 0.02f * f8) + (f27 * f3) + rx4Var4.f;
                                                        rx4Var4.f = f28;
                                                        float f29 = rx4Var4.e;
                                                        if (f28 > f29) {
                                                            rx4Var4.f = f29;
                                                            f28 = f29;
                                                        }
                                                        float interpolation = i83.g.getInterpolation(f28 / f29);
                                                        float f30 = i8;
                                                        float f31 = rx4Var4.c;
                                                        float f32 = ((((rx4Var4.a - f31) * interpolation) + f31) * f30) - 200.0f;
                                                        float f33 = rx4Var4.d;
                                                        float f34 = ((((rx4Var4.b - f33) * interpolation) + f33) * i7) - 200.0f;
                                                        float f35 = (f30 / 400.0f) * ((i9 == 0 || i9 == 3) ? 3.0f : 1.5f);
                                                        matrix.reset();
                                                        matrix.postTranslate(f32, f34);
                                                        matrix.postScale(f35, f35, f32 + 200.0f, f34 + 200.0f);
                                                        rx4Var4.g.setLocalMatrix(matrix);
                                                    }
                                                } else {
                                                    f4 = f23;
                                                    z3 = z2;
                                                    f5 = measuredWidth;
                                                    z4 = z;
                                                    f6 = 0.0f;
                                                }
                                                D0.b.b(paint);
                                                f7 = f4;
                                            } else {
                                                rx4 rx4Var5 = D0.c;
                                                if (rx4Var5 == null) {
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
                                                    f7 = f12 - D0.k;
                                                    rx4Var5.b(paint);
                                                    f3 = f12;
                                                    z3 = z2;
                                                    f5 = measuredWidth;
                                                    z4 = z;
                                                    f6 = 0.0f;
                                                }
                                            }
                                            if (i != 1) {
                                                paint.setAlpha(v18.d4);
                                            } else if (z4) {
                                                paint.setAlpha(v18.d4);
                                            } else {
                                                paint.setAlpha((int) (255.0f * f7));
                                            }
                                            if (i == 1 && z4) {
                                                D0.n.rewind();
                                                f10 = f2;
                                                float f36 = f6;
                                                float f37 = f5;
                                                D0.n.addCircle(f5 - cm.M(18.0f), fr1.x(measuredHeight, f10, 2.0f, f10), nk4.h(f37, f36, 1.1f, f7), Path.Direction.CW);
                                                canvas.save();
                                                canvas.clipPath(D0.n);
                                                measuredWidth = f37;
                                                j2 = j;
                                                f11 = 0.0f;
                                                canvas.drawRoundRect(f36, f10, measuredWidth, measuredHeight, cm.M(18.0f), cm.M(18.0f), paint);
                                                canvas.restore();
                                            } else {
                                                j2 = j;
                                                f10 = f2;
                                                measuredWidth = f5;
                                                f11 = 0.0f;
                                                canvas.drawRoundRect(f6, f10, measuredWidth, measuredHeight, cm.M(18.0f), cm.M(18.0f), paint);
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
                if (this.a0 == 0 && (ug7Var = MediaController.x().y0) != null) {
                    float f38 = -cm.O(f);
                    float U1 = cm.U1(f38, cm.O(f) + getMeasuredWidth(), ug7Var.b0);
                    float measuredHeight2 = getMeasuredHeight();
                    float O = measuredHeight2 - cm.O(2.0f);
                    int u0 = j6c.u0(j6c.Ql, this.t0);
                    Paint paint2 = this.T0;
                    paint2.setColor(u0);
                    canvas.drawRoundRect(f38, O, U1, measuredHeight2, cm.O(f), cm.O(f), paint2);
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
        wl6 wl6Var = wl6.Q;
        ro roVar = this.x0;
        byte b = 6;
        if (wl6Var != null) {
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
                roVar.d();
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.f = animatorSet2;
                animatorSet2.playTogether(ObjectAnimator.ofFloat(this, "topPadding", 0.0f));
                this.f.setDuration(220L);
                this.f.setInterpolator(i83.f);
                this.f.addListener(new jx4(this, b));
                this.f.start();
                return;
            }
            r(6);
            if (this.W) {
                setTopPadding(cm.N(getStyleHeight()));
                setVisibility(0);
            } else {
                if (z) {
                    setTopPadding(cm.N(getStyleHeight()));
                    n();
                } else {
                    AnimatorSet animatorSet3 = this.f;
                    if (animatorSet3 != null) {
                        animatorSet3.cancel();
                        this.f = null;
                    }
                    this.f = new AnimatorSet();
                    this.y0.d();
                    this.f.playTogether(ObjectAnimator.ofFloat(this, "topPadding", cm.N(getStyleHeight())));
                    this.f.setDuration(220L);
                    this.f.setInterpolator(i83.f);
                    this.f.addListener(new jx4(this, (byte) 7));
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
                    roVar.d();
                    AnimatorSet animatorSet5 = new AnimatorSet();
                    this.f = animatorSet5;
                    animatorSet5.playTogether(ObjectAnimator.ofFloat(this, "topPadding", 0.0f));
                    this.f.setDuration(220L);
                    this.f.setInterpolator(i83.f);
                    this.f.addListener(new jx4(this, (byte) 5));
                    this.f.start();
                }
            } else if (z2 && this.a0 == -1) {
                this.W = false;
                setVisibility(8);
            }
        }
        wl6 wl6Var2 = wl6.Q;
        if (wl6Var2 == null || this.a0 != 6) {
            return;
        }
        mx4 mx4Var = this.d;
        TLRPC.GroupCall groupCall = wl6Var2.s;
        mx4Var.setText(on6.H(',', "LiveStoryTopPanelWatching", Math.max(1, groupCall != null ? groupCall.participants_count : 0)));
    }

    public final void f() {
        int i;
        TLRPC.User user;
        int i2;
        String format;
        t12 t12Var = this.n;
        if (t12Var == null || this.d == null) {
            return;
        }
        b();
        long a = t12Var.a();
        int currentAccount = this.h.getCurrentAccount();
        ArrayList arrayList = (ArrayList) jp6.f(currentAccount).c.f(a);
        byte b = 2;
        if (!this.u0) {
            jp6 f = jp6.f(currentAccount);
            cu6 cu6Var = f.K;
            if (cu6Var.h(a) < 0) {
                cu6Var.k(a, Boolean.TRUE);
                TLRPC.TL_messages_getRecentLocations tL_messages_getRecentLocations = new TLRPC.TL_messages_getRecentLocations();
                tL_messages_getRecentLocations.peer = f.getMessagesController().j1(a);
                tL_messages_getRecentLocations.limit = 100;
                f.getConnectionsManager().sendRequest(tL_messages_getRecentLocations, new uy2(f, a, b));
            }
            this.u0 = true;
        }
        if (arrayList != null) {
            long e = ztc.h(currentAccount).e();
            int currentTime = ConnectionsManager.getInstance(currentAccount).getCurrentTime();
            user = null;
            i2 = 0;
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                TLRPC.Message message = (TLRPC.Message) arrayList.get(i3);
                TLRPC.MessageMedia messageMedia = message.media;
                if (messageMedia != null && message.date + messageMedia.period > currentTime) {
                    long C1 = ug7.C1(message.from_id);
                    if (user == null && C1 != e) {
                        user = ep7.s1(currentAccount).X1(Long.valueOf(C1));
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
            String M0 = on6.M0(2131748522, null);
            if (i2 == 0) {
                format = M0;
            } else {
                int i4 = i2 - 1;
                if (!jp6.f(currentAccount).i(a)) {
                    int i5 = i;
                    if (i4 != 0) {
                        String k = muc.k(user, true);
                        String G = on6.G(i4, "AndOther", new Object[i5]);
                        Object[] objArr = new Object[3];
                        objArr[i5] = M0;
                        objArr[1] = k;
                        objArr[2] = G;
                        format = String.format("%1$s - %2$s %3$s", objArr);
                    } else {
                        String k2 = muc.k(user, true);
                        Object[] objArr2 = new Object[2];
                        objArr2[i5] = M0;
                        objArr2[1] = k2;
                        format = String.format("%1$s - %2$s", objArr2);
                    }
                } else if (i4 == 0) {
                    String M02 = on6.M0(2131752143, null);
                    Object[] objArr3 = new Object[2];
                    objArr3[i] = M0;
                    objArr3[1] = M02;
                    format = String.format("%1$s - %2$s", objArr3);
                } else if (i4 != 1 || user == null) {
                    String M03 = on6.M0(2131752143, null);
                    int i6 = i;
                    String G2 = on6.G(i4, "AndOther", new Object[i6]);
                    Object[] objArr4 = new Object[3];
                    objArr4[i6] = M0;
                    objArr4[1] = M03;
                    objArr4[2] = G2;
                    format = String.format("%1$s - %2$s %3$s", objArr4);
                } else {
                    Object[] objArr5 = new Object[1];
                    objArr5[i] = muc.k(user, true);
                    String a0 = on6.a0("SharingYouAndOtherName", null, 2131744966, objArr5);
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
                mx4 mx4Var = this.d;
                TextView textView = i7 == 0 ? mx4Var.getTextView() : mx4Var.getNextTextView();
                if (textView != null) {
                    textView.setEllipsize(TextUtils.TruncateAt.END);
                }
                i7++;
            }
            if (indexOf >= 0) {
                spannableStringBuilder.setSpan(new wqc(cm.o(), j6c.u0(j6c.n7, this.t0)), indexOf, M0.length() + indexOf, 18);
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
        ug7 ug7Var = MediaController.x().y0;
        View fragmentView = this.h.getFragmentView();
        boolean z3 = (z || fragmentView == null || (fragmentView.getParent() != null && ((View) fragmentView.getParent()).getVisibility() == 0)) ? z : true;
        boolean z4 = this.W;
        ro roVar = this.x0;
        if (ug7Var == null || ug7Var.f1() == 0 || ug7.Q4(ug7Var.k)) {
            this.U = null;
            boolean z5 = (!this.d0 || VoIPService.getSharedInstance() == null || VoIPService.getSharedInstance().isHangingUp() || VoIPService.getSharedInstance().getCallState() == 15 || yl5.d()) ? false : true;
            boolean z6 = z5;
            z6 = z5;
            if (!j() && !z5) {
                t12 t12Var = this.n;
                z6 = z5;
                if (t12Var != null) {
                    z6 = z5;
                    if (!yl5.d()) {
                        bg2 groupCall = t12Var.getGroupCall();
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
            roVar.d();
            AnimatorSet animatorSet2 = new AnimatorSet();
            this.f = animatorSet2;
            animatorSet2.playTogether(ObjectAnimator.ofFloat(this, "topPadding", 0.0f));
            this.f.setDuration(200L);
            qx4 qx4Var = this.s0;
            if (qx4Var != null) {
                ((rwa) qx4Var).b(true);
            }
            this.f.addListener(new jx4(this, z2 ? 1 : 0));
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
            setTopPadding(cm.N(getStyleHeight()));
            qx4 qx4Var2 = this.s0;
            if (qx4Var2 != null) {
                ((rwa) qx4Var2).b(true);
                ((rwa) this.s0).b(false);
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
                roVar.d();
                this.f = new AnimatorSet();
                qx4 qx4Var3 = this.s0;
                if (qx4Var3 != null) {
                    ((rwa) qx4Var3).b(true);
                }
                this.f.playTogether(ObjectAnimator.ofFloat(this, "topPadding", cm.N(getStyleHeight())));
                this.f.setDuration(200L);
                this.f.addListener(new jx4(this, b));
                this.f.start();
            }
            this.W = true;
            setVisibility(0);
        }
        boolean G = MediaController.x().G();
        zu8 zu8Var = this.c;
        if (G) {
            zu8Var.a(false, !z3);
            this.b.setContentDescription(on6.M0(2131754925, null));
        } else {
            zu8Var.a(true, !z3);
            this.b.setContentDescription(on6.M0(2131754926, null));
        }
        if (this.U == ug7Var && i2 == 0) {
            return;
        }
        this.U = ug7Var;
        if (ug7.W4(ug7Var.k) || this.U.l4()) {
            this.c0 = false;
            t7 t7Var2 = this.J;
            if (t7Var2 != null) {
                t7Var2.setAlpha(1.0f);
                this.J.setEnabled(true);
            }
            this.d.setPadding(0, 0, cm.M(44.0f) + this.Q, 0);
            spannableStringBuilder = new SpannableStringBuilder(nk4.r(ug7Var.x1(true), " ", ug7Var.z1(true)));
            int i3 = 0;
            while (i3 < 2) {
                mx4 mx4Var = this.d;
                TextView textView = i3 == 0 ? mx4Var.getTextView() : mx4Var.getNextTextView();
                if (textView != null) {
                    textView.setEllipsize(TextUtils.TruncateAt.MIDDLE);
                }
                i3++;
            }
            q(false);
        } else {
            this.c0 = true;
            if (this.J != null) {
                double M0 = ug7Var.M0();
                t7 t7Var3 = this.J;
                if (M0 >= 600.0d) {
                    t7Var3.setAlpha(1.0f);
                    this.J.setEnabled(true);
                    this.d.setPadding(0, 0, cm.M(44.0f) + this.Q, 0);
                    q(false);
                } else {
                    t7Var3.setAlpha(0.0f);
                    this.J.setEnabled(false);
                    this.d.setPadding(0, 0, this.Q, 0);
                }
            } else {
                this.d.setPadding(0, 0, this.Q, 0);
            }
            spannableStringBuilder = new SpannableStringBuilder(nk4.r(ug7Var.x1(true), " - ", ug7Var.z1(true)));
            int i4 = 0;
            while (i4 < 2) {
                mx4 mx4Var2 = this.d;
                TextView textView2 = i4 == 0 ? mx4Var2.getTextView() : mx4Var2.getNextTextView();
                if (textView2 != null) {
                    textView2.setEllipsize(TextUtils.TruncateAt.END);
                }
                i4++;
            }
        }
        spannableStringBuilder.setSpan(new wqc(cm.o(), j6c.u0(j6c.n7, this.t0)), 0, ug7Var.x1(true).length(), 18);
        this.d.b(spannableStringBuilder, !z3 && z4 && this.c0);
    }

    public hd1 getCapsuleBlobDrawable() {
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
        int i = j6c.d5;
        f6c f6cVar = this.t0;
        t7 t7Var = new t7(context, null, 0, j6c.u0(i, f6cVar), false, this.t0);
        this.J = t7Var;
        if (t7Var.getIconView() != null) {
            m7c.s(this.J.getIconView(), i, f6cVar, PorterDuff.Mode.SRC_IN);
        }
        this.J.setAdditionalYOffset(cm.M(30.0f));
        this.J.setLongClickEnabled(false);
        this.J.setVisibility(8);
        this.J.setTag(null);
        this.J.setShowSubmenuByMove(false);
        this.J.setContentDescription(on6.M0(2131754800, null));
        this.J.setDelegate(new fx4(this));
        t7 t7Var2 = this.J;
        n6b n6bVar = new n6b();
        this.K = n6bVar;
        t7Var2.setIcon(n6bVar);
        float[] fArr = {1.0f, 1.5f, 2.0f};
        x7 x7Var = new x7(getContext(), f6cVar);
        this.L = x7Var;
        x7Var.setRoundRadiusDp(6.0f);
        this.L.setDrawShadow(true);
        this.L.setOnValueChange(new ob2(this, (byte) 29));
        r7 A = this.J.A(0, R.drawable.msg_speed_slow, on6.M0(2131744790, null));
        r7[] r7VarArr = this.M;
        r7VarArr[0] = A;
        r7VarArr[1] = this.J.A(1, R.drawable.msg_speed_normal, on6.M0(2131744791, null));
        r7VarArr[2] = this.J.A(2, R.drawable.msg_speed_medium, on6.M0(2131744792, null));
        r7VarArr[3] = this.J.A(3, R.drawable.msg_speed_fast, on6.M0(2131744794, null));
        byte b = 4;
        r7VarArr[4] = this.J.A(4, R.drawable.msg_speed_veryfast, on6.M0(2131744788, null));
        r7VarArr[5] = this.J.A(5, R.drawable.msg_speed_superfast, on6.M0(2131744789, null));
        if (cm.p >= 3.0f) {
            this.J.setPadding(0, 1, 0, 0);
        }
        this.J.setAdditionalXOffset(cm.M(8.0f));
        addView(this.J, zdf.d(36, 36.0f, 53, 0.0f, 0.0f, 36.0f, 0.0f));
        this.J.setOnClickListener(new tj3(this, fArr, (byte) 14));
        this.J.setOnLongClickListener(new au(this, b));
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

    public final void k(ip6 ip6Var) {
        if (ip6Var != null) {
            org.telegram.ui.ActionBar.e eVar = this.h;
            if (eVar.getParentActivity() instanceof LaunchActivity) {
                LaunchActivity launchActivity = (LaunchActivity) eVar.getParentActivity();
                launchActivity.N0(ip6Var.h.K1);
                vo6 vo6Var = new vo6(2);
                vo6Var.O0(ip6Var.h);
                vo6Var.P0 = new o22((Object) ip6Var, ug7.B0(ip6Var.h.k), (byte) 6);
                launchActivity.t0(vo6Var);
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
            a0 = on6.M0(2131753887, null);
            if (Math.abs(f - 2.0f) < 0.05f) {
                i = R.raw.speed_2to1;
            }
        } else if (z && i(f2, 1.5f) && i(f, 1.0f)) {
            a0 = on6.a0("AudioSpeedCustom", null, 2131753889, n6b.a(f2));
            i = R.raw.speed_1to15;
        } else if (z && i(f2, 2.0f) && i(f, 1.5f)) {
            a0 = on6.M0(2131753888, null);
            i = R.raw.speed_15to2;
        } else {
            a0 = on6.a0("AudioSpeedCustom", null, 2131753889, n6b.a(f2));
        }
        d51.b0(this.h).Q(i, 36, a0).j();
    }

    public final void m() {
        zpa zpaVar = this.O0;
        if (zpaVar != null) {
            zpaVar.a();
            this.O0 = null;
        }
        for (int i = 0; i < 4; i++) {
            s18[] s18VarArr = this.N0;
            s18 s18Var = s18VarArr[i];
            if (s18Var != null) {
                s18Var.a();
                s18VarArr[i] = null;
            }
        }
    }

    public final void n() {
        lg1 lg1Var = this.R;
        if (lg1Var == null || lg1Var.g < 1.0f) {
            this.R0 = true;
        } else {
            this.R0 = false;
            cm.g3(new ix4(this, (byte) 0), 150L);
        }
    }

    public final void o(boolean z) {
        bg2 bg2Var;
        int i;
        TLRPC.User user;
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
        t12 t12Var = this.n;
        if (i2 == 4) {
            if (t12Var != null) {
                bg2Var = t12Var.getGroupCall();
                i3 = this.h.getCurrentAccount();
            } else {
                bg2Var = null;
            }
            i = i3;
            user = null;
        } else if (VoIPService.getSharedInstance() != null) {
            bg2Var = VoIPService.getSharedInstance().groupCall;
            user = t12Var != null ? null : VoIPService.getSharedInstance().getUser();
            i = VoIPService.getSharedInstance().getAccount();
        } else {
            bg2Var = null;
            i = i3;
            user = null;
        }
        if (bg2Var != null) {
            ArrayList arrayList = bg2Var.e;
            int size = arrayList.size();
            for (int i4 = 0; i4 < 3; i4++) {
                de0 de0Var = this.e0;
                if (i4 < size) {
                    de0Var.b(i4, i, (TLObject) arrayList.get(i4));
                } else {
                    de0Var.b(i4, i, null);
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
        if (this.a0 != 4 || bg2Var == null) {
            return;
        }
        int min = bg2Var.b.rtmp_stream ? 0 : Math.min(3, bg2Var.e.size());
        int i7 = (min == 0 ? 10 : fr1.i(min, 1, 24, 52)) + 3;
        mx4 mx4Var = this.d;
        if (z) {
            int i8 = ((FrameLayout.LayoutParams) mx4Var.getLayoutParams()).leftMargin;
            if (cm.M(i7) != i8) {
                float translationX = (this.d.getTranslationX() + i8) - cm.M(r2);
                this.d.setTranslationX(translationX);
                this.e.setTranslationX(translationX);
                ViewPropertyAnimator duration = this.d.animate().translationX(0.0f).setDuration(220L);
                i83 i83Var = i83.f;
                duration.setInterpolator(i83Var);
                this.e.animate().translationX(0.0f).setDuration(220L).setInterpolator(i83Var);
            }
        } else {
            mx4Var.animate().cancel();
            this.e.animate().cancel();
            this.d.setTranslationX(0.0f);
            this.e.setTranslationX(0.0f);
        }
        float f = i7;
        this.d.setLayoutParams(zdf.d(-1, 20.0f, 51, f, 5.0f, bg2Var.k() ? 90 : 36, 0.0f));
        this.e.setLayoutParams(zdf.d(-1, 20.0f, 51, f, 25.0f, bg2Var.k() ? 90 : 36, 0.0f));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        m();
        if (this.r0) {
            zpa zpaVar = new zpa(v18.e(), this);
            zpaVar.c(v18.I4);
            zpaVar.c(v18.K4);
            this.O0 = zpaVar;
            d(true);
        } else {
            for (int i = 0; i < 4; i++) {
                zpa zpaVar2 = new zpa(v18.f(i), this);
                zpaVar2.c(v18.h2);
                zpaVar2.c(v18.i2);
                zpaVar2.c(v18.j2);
                zpaVar2.c(v18.x2);
                zpaVar2.c(v18.D2);
                zpaVar2.c(v18.x1);
                zpaVar2.c(v18.H2);
                zpaVar2.c(v18.g2);
                this.N0[i] = zpaVar2;
                GroupCallMessagesController.getInstance(i).subscribeToCallMessages(0L, this);
            }
            zpa zpaVar3 = new zpa(v18.e(), this);
            zpaVar3.c(v18.O4);
            zpaVar3.c(v18.w2);
            zpaVar3.c(v18.E2);
            zpaVar3.c(v18.T4);
            zpaVar3.c(v18.S4);
            zpaVar3.c(v18.G2);
            this.O0 = zpaVar3;
            if (wl6.Q != null) {
                e(true);
            } else if (VoIPService.getSharedInstance() == null || VoIPService.getSharedInstance().isHangingUp() || VoIPService.getSharedInstance().getCallState() == 15 || yl5.d()) {
                t12 t12Var = this.n;
                if (t12Var != null && this.h.getSendMessagesHelper().A(t12Var.a()) != null && !j()) {
                    c(true);
                } else if (t12Var == null || t12Var.getGroupCall() == null || !t12Var.getGroupCall().A() || yl5.d() || j()) {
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
            ArrayList arrayList = j6c.D0().l;
            if (!arrayList.contains(this)) {
                arrayList.add(this);
            }
            hd1 hd1Var = this.a;
            if (!hd1Var.u) {
                hd1Var.u = true;
                hd1Var.t = SystemClock.elapsedRealtime();
                wk2.e().a(60, hd1Var.F);
            }
            if (VoIPService.getSharedInstance() != null) {
                VoIPService.getSharedInstance().registerStateListener(this);
            }
            boolean z = VoIPService.getSharedInstance() != null && VoIPService.getSharedInstance().isMicMute();
            if (this.S != z && this.y != null) {
                this.S = z;
                this.H.L(z ? 15 : 29);
                bi9 bi9Var = this.H;
                bi9Var.J(bi9Var.f - 1, false, true);
                this.y.invalidate();
            }
        } else if (i2 == 4 && !this.o0) {
            this.o0 = true;
            this.p0.run();
        }
        if (this.W && this.V == 0.0f) {
            setTopPadding(cm.N(getStyleHeight()));
        }
        this.P0 = 0.0f;
        this.Q0 = 0.0f;
    }

    @Override // org.telegram.messenger.voip.VoIPService.StateListener
    public final void onAudioSettingsChanged() {
        boolean z = VoIPService.getSharedInstance() != null && VoIPService.getSharedInstance().isMicMute();
        boolean z2 = this.S;
        hd1 hd1Var = this.a;
        if (z2 != z) {
            this.S = z;
            this.H.L(z ? 15 : 29);
            bi9 bi9Var = this.H;
            bi9Var.J(bi9Var.f - 1, false, true);
            this.y.invalidate();
            j6c.D0().c(this.W);
            hd1Var.h(this.W);
        }
        if (this.S) {
            this.Q0 = 0.0f;
            j6c.D0().a(0.0f);
            hd1Var.f(0.0f);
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
            cm.r(this.p0);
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
            r D0 = j6c.D0();
            ArrayList arrayList = D0.l;
            arrayList.remove(this);
            if (arrayList.isEmpty()) {
                D0.d = D0.b;
                D0.b = null;
                D0.c = null;
            }
            hd1 hd1Var = this.a;
            if (hd1Var.u) {
                hd1Var.u = false;
                wk2.e().h(hd1Var.F);
            }
        }
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().unregisterStateListener(this);
        }
        this.S0 = false;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, cm.N(getStyleHeight()));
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
                this.X0.f(new px4(this.s, groupCallMessage), true);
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
                this.X0.f(null, true);
            }
        }
    }

    @Override // org.telegram.messenger.voip.VoIPService.StateListener
    public final void onStateChanged(int i) {
        p();
    }

    public final void p() {
        bg2 bg2Var;
        b();
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            int i = this.a0;
            if (i == 1 || i == 3) {
                int callState = sharedInstance.getCallState();
                if (!sharedInstance.isSwitchingStream() && (callState == 1 || callState == 2 || callState == 6 || callState == 5)) {
                    this.d.b(on6.M0(2131742910, null), false);
                    return;
                }
                if (sharedInstance.isConference() && (bg2Var = sharedInstance.groupCall) != null) {
                    if (bg2Var.e.size() <= 1) {
                        this.d.b(on6.M0(2131751782, null), false);
                        return;
                    }
                    StringBuilder sb = new StringBuilder();
                    for (int i2 = 0; i2 < Math.min(3, sharedInstance.groupCall.e.size()); i2++) {
                        if (i2 > 0) {
                            sb.append(", ");
                        }
                        sb.append(gl3.r(sharedInstance.getAccount(), gl3.n(((TLRPC.GroupCallParticipant) sharedInstance.groupCall.e.get(i2)).peer)));
                    }
                    if (sharedInstance.groupCall.e.size() > 3) {
                        sb.append(" ");
                        sb.append(on6.G(sharedInstance.groupCall.e.size() - 3, "AndOther", new Object[0]));
                    }
                    this.d.b(sb.toString(), false);
                    return;
                }
                TLRPC.Chat chat = sharedInstance.getChat();
                t12 t12Var = this.n;
                if (chat == null) {
                    if (sharedInstance.getUser() != null) {
                        TLRPC.User user = sharedInstance.getUser();
                        if (t12Var == null || t12Var.j() == null || t12Var.j().id != user.id) {
                            this.d.setText(gz2.m(0, user.first_name, user.last_name));
                            return;
                        } else {
                            this.d.setText(on6.M0(2131745649, null));
                            return;
                        }
                    }
                    return;
                }
                if (!TextUtils.isEmpty(sharedInstance.groupCall.b.title)) {
                    this.d.b(sharedInstance.groupCall.b.title, false);
                    return;
                }
                if (t12Var == null || t12Var.e() == null || t12Var.e().id != sharedInstance.getChat().id) {
                    this.d.b(sharedInstance.getChat().title, false);
                    return;
                }
                TLRPC.Chat e = t12Var.e();
                if (VoIPService.hasRtmpStream()) {
                    this.d.b(on6.M0(2131742966, null), false);
                    return;
                }
                boolean W = dg2.W(e);
                mx4 mx4Var = this.d;
                if (W) {
                    mx4Var.b(on6.M0(2131742966, null), false);
                } else {
                    mx4Var.b(on6.M0(2131742825, null), false);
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
            f6c f6cVar = this.t0;
            if (z2 || Math.abs(y - Z0[i]) >= 0.05f) {
                r7 r7Var = r7VarArr[i];
                int i2 = j6c.y8;
                r7Var.a(j6c.u0(i2, f6cVar), j6c.u0(i2, f6cVar));
            } else {
                r7 r7Var2 = r7VarArr[i];
                int i3 = j6c.zi;
                r7Var2.a(j6c.u0(i3, f6cVar), j6c.u0(i3, f6cVar));
            }
            i++;
        }
    }

    public final void r(int i) {
        mx4 mx4Var;
        mx4 mx4Var2;
        mx4 mx4Var3;
        mx4 mx4Var4;
        if (this.a0 == i) {
            return;
        }
        b();
        int i2 = this.a0;
        hd1 hd1Var = this.a;
        int i3 = 0;
        if (i2 == 3 || i2 == 1) {
            r D0 = j6c.D0();
            ArrayList arrayList = D0.l;
            arrayList.remove(this);
            if (arrayList.isEmpty()) {
                D0.d = D0.b;
                D0.b = null;
                D0.c = null;
            }
            if (hd1Var.u) {
                hd1Var.u = false;
                wk2.e().h(hd1Var.F);
            }
            if (VoIPService.getSharedInstance() != null) {
                VoIPService.getSharedInstance().unregisterStateListener(this);
            }
            wq9 wq9Var = this.X0;
            if (wq9Var != null) {
                wq9Var.f(null, true);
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
            this.e0.setLayoutParams(zdf.e(v18.s1, getStyleHeight(), 51));
        }
        this.r.setLayoutParams(zdf.d(-1, getStyleHeight(), 51, 0.0f, 0.0f, 0.0f, 0.0f));
        float f = this.V;
        if (f > 0.0f && f != cm.N(getStyleHeight())) {
            setTopPadding(cm.N(getStyleHeight()));
        }
        f6c f6cVar = this.t0;
        if (i != 6) {
            if (i == 5) {
                this.w.setBackground(j6c.K0(false));
                this.r.setBackgroundColor(0);
                this.r.setTag(Integer.valueOf(j6c.p7));
                int i4 = 0;
                while (true) {
                    mx4Var4 = this.d;
                    if (i4 >= 2) {
                        break;
                    }
                    TextView textView = i4 == 0 ? mx4Var4.getTextView() : mx4Var4.getNextTextView();
                    if (textView != null) {
                        textView.setGravity(19);
                        m7c.X(textView, j6c.o7, f6cVar);
                        textView.setTypeface(Typeface.DEFAULT);
                        textView.setTextSize(1, 15.0f);
                    }
                    i4++;
                }
                mx4Var4.setTag(Integer.valueOf(j6c.o7));
                this.e.setVisibility(8);
                this.P.setVisibility(8);
                this.I.setVisibility(8);
                this.b.setVisibility(8);
                this.y.setVisibility(8);
                this.e0.setVisibility(8);
                this.x.setVisibility(0);
                this.x.d();
                this.I.setContentDescription(on6.M0(2131754896, null));
                t7 t7Var = this.J;
                if (t7Var != null) {
                    t7Var.setVisibility(8);
                    this.J.setTag(null);
                }
                this.d.setLayoutParams(zdf.d(-1, 36.0f, 51, 35.0f, 0.0f, 36.0f, 0.0f));
                return;
            }
            if (i == 0 || i == 2) {
                this.w.setBackground(j6c.K0(false));
                this.r.setBackgroundColor(0);
                this.r.setTag(Integer.valueOf(j6c.p7));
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
                    mx4Var = this.d;
                    if (i5 >= 2) {
                        break;
                    }
                    TextView textView2 = i5 == 0 ? mx4Var.getTextView() : mx4Var.getNextTextView();
                    if (textView2 != null) {
                        textView2.setGravity(19);
                        m7c.X(textView2, j6c.o7, f6cVar);
                        textView2.setTypeface(Typeface.DEFAULT);
                        textView2.setTextSize(1, 15.0f);
                    }
                    i5++;
                }
                mx4Var.setTag(Integer.valueOf(j6c.o7));
                ImageView imageView = this.b;
                if (i == 6) {
                    imageView.setLayoutParams(zdf.d(36, 36.0f, 51, 8.0f, 0.0f, 0.0f, 0.0f));
                    this.d.setLayoutParams(zdf.d(-1, 36.0f, 51, 51.0f, 0.0f, 36.0f, 0.0f));
                    this.I.setVisibility(8);
                    return;
                } else {
                    if (i != 0) {
                        imageView.setLayoutParams(zdf.d(36, 36.0f, 51, 8.0f, 0.0f, 0.0f, 0.0f));
                        this.d.setLayoutParams(zdf.d(-1, 36.0f, 51, 51.0f, 0.0f, 36.0f, 0.0f));
                        this.I.setContentDescription(on6.M0(2131754750, null));
                        return;
                    }
                    imageView.setLayoutParams(zdf.d(36, 36.0f, 51, 3.0f, 0.0f, 0.0f, 0.0f));
                    this.d.setLayoutParams(zdf.d(-1, 36.0f, 51, 37.0f, 0.0f, 36.0f, 0.0f));
                    h();
                    t7 t7Var2 = this.J;
                    if (t7Var2 != null) {
                        t7Var2.setVisibility(0);
                        this.J.setTag(1);
                    }
                    this.I.setContentDescription(on6.M0(2131754896, null));
                    return;
                }
            }
            if (i == 4) {
                this.w.setBackground(j6c.K0(false));
                this.r.setBackgroundColor(0);
                this.r.setTag(Integer.valueOf(j6c.p7));
                this.y.setVisibility(8);
                this.e.setVisibility(0);
                int i6 = 0;
                while (true) {
                    mx4Var3 = this.d;
                    if (i6 >= 2) {
                        break;
                    }
                    TextView textView3 = i6 == 0 ? mx4Var3.getTextView() : mx4Var3.getNextTextView();
                    if (textView3 != null) {
                        textView3.setGravity(51);
                        m7c.X(textView3, j6c.n7, f6cVar);
                        textView3.setTypeface(cm.o());
                        textView3.setTextSize(1, 15.0f);
                    }
                    i6++;
                }
                mx4Var3.setTag(Integer.valueOf(j6c.n7));
                this.d.setPadding(0, 0, this.Q, 0);
                this.x.setVisibility(8);
                this.x.i();
                t12 t12Var = this.n;
                this.e0.setVisibility(!((t12Var == null || t12Var.getGroupCall() == null || t12Var.getGroupCall().b == null || !t12Var.getGroupCall().b.rtmp_stream) ? false : true) ? 0 : 8);
                if (this.e0.getVisibility() != 8) {
                    o(false);
                } else {
                    this.d.setTranslationX(-cm.M(36.0f));
                    this.e.setTranslationX(-cm.M(36.0f));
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
                bi9 bi9Var = this.H;
                bi9Var.J(bi9Var.f - 1, false, true);
                this.y.invalidate();
                this.r.setBackground(null);
                this.r.setBackgroundColor(0);
                this.x.setVisibility(8);
                this.x.i();
                ArrayList arrayList2 = j6c.D0().l;
                if (!arrayList2.contains(this)) {
                    arrayList2.add(this);
                }
                if (!hd1Var.u) {
                    hd1Var.u = true;
                    hd1Var.t = SystemClock.elapsedRealtime();
                    wk2.e().a(60, hd1Var.F);
                }
                invalidate();
                int i7 = 0;
                while (true) {
                    mx4Var2 = this.d;
                    if (i7 >= 2) {
                        break;
                    }
                    TextView textView4 = i7 == 0 ? mx4Var2.getTextView() : mx4Var2.getNextTextView();
                    if (textView4 != null) {
                        textView4.setGravity(19);
                        m7c.X(textView4, j6c.u7, f6cVar);
                        textView4.setTypeface(cm.o());
                        textView4.setTextSize(1, 14.0f);
                    }
                    i7++;
                }
                mx4Var2.setTag(Integer.valueOf(j6c.u7));
                this.I.setVisibility(8);
                this.b.setVisibility(8);
                this.e.setVisibility(8);
                this.P.setVisibility(8);
                this.d.setLayoutParams(zdf.d(-2, -2.0f, 17, 0.0f, 0.0f, 0.0f, 0.0f));
                this.d.setPadding(cm.M(88.0f), 0, cm.M(88.0f) + this.Q, 0);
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
        this.w.setBackground(j6c.K0(false));
        this.r.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{j6c.u0(j6c.Wk, f6cVar), j6c.u0(j6c.Xk, f6cVar)}));
        this.r.setTag(null);
        this.e.setVisibility(8);
        this.P.setVisibility(8);
        this.I.setVisibility(8);
        this.b.setVisibility(8);
        this.y.setVisibility(8);
        this.x.setVisibility(8);
        this.x.i();
        this.e0.setVisibility(8);
        this.d.setTag(Integer.valueOf(j6c.u7));
        while (true) {
            mx4 mx4Var5 = this.d;
            if (i3 >= 2) {
                mx4Var5.setLayoutParams(zdf.d(-2, -2.0f, 17, 0.0f, -1.0f, 0.0f, 0.0f));
                return;
            }
            TextView textView5 = i3 == 0 ? mx4Var5.getTextView() : mx4Var5.getNextTextView();
            if (textView5 != null) {
                textView5.setGravity(19);
                m7c.X(textView5, j6c.u7, f6cVar);
                textView5.setTypeface(cm.o());
                textView5.setTextSize(1, 15.0f);
            }
            i3++;
        }
    }

    public void setDelegate(qx4 qx4Var) {
        this.s0 = qx4Var;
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
        ei9 ei9Var = this.x;
        if (ei9Var != null) {
            ei9Var.setTranslationX(f);
        }
        mx4 mx4Var = this.d;
        if (mx4Var != null) {
            mx4Var.setTranslationX(f);
        }
        mx4 mx4Var2 = this.e;
        if (mx4Var2 != null) {
            mx4Var2.setTranslationX(f);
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

    @Override // c6c
    public final void updateColors() {
        wqc[] wqcVarArr;
        hd1 hd1Var = this.a;
        int i = hd1Var.A;
        if (i >= 0) {
            hd1Var.E = 1.0f;
            hd1Var.a(hd1.e(i));
        }
        int i2 = !i(MediaController.x().y(this.c0), 1.0f) ? j6c.zi : j6c.r7;
        f6c f6cVar = this.t0;
        int u0 = j6c.u0(i2, f6cVar);
        n6b n6bVar = this.K;
        if (n6bVar != null) {
            n6bVar.a.u(u0);
            Paint paint = n6bVar.b;
            if (paint != null) {
                paint.setColor(u0);
            }
        }
        t7 t7Var = this.J;
        if (t7Var != null) {
            Drawable background = t7Var.getBackground();
            if (background == null || background != this.H0) {
                t7 t7Var2 = this.J;
                w2a c0 = j6c.c0(436207615 & u0, 1, cm.M(14.0f));
                this.H0 = c0;
                t7Var2.setBackground(c0);
                this.M0 = u0;
            } else if (u0 != this.M0) {
                this.M0 = u0;
                j6c.F1(background, u0 & 436207615, true);
            }
        }
        if (this.b != null) {
            int u02 = j6c.u0(j6c.q7, f6cVar);
            if (this.I0 == null || u02 != this.K0) {
                ImageView imageView = this.b;
                this.K0 = u02;
                PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(u02, PorterDuff.Mode.MULTIPLY);
                this.I0 = porterDuffColorFilter;
                imageView.setColorFilter(porterDuffColorFilter);
            }
        }
        if (this.I != null) {
            int u03 = j6c.u0(j6c.r7, f6cVar);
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
                mx4 mx4Var = this.e;
                TextView textView = i3 == 0 ? mx4Var.getTextView() : mx4Var.getNextTextView();
                if (textView != null) {
                    textView.setTextColor(j6c.u0(j6c.r7, f6cVar));
                }
                i3++;
            }
        }
        mx4 mx4Var2 = this.d;
        if (mx4Var2 != null) {
            Object tag = mx4Var2.getTag();
            if (tag instanceof Integer) {
                int intValue = ((Integer) tag).intValue();
                int i4 = 0;
                while (i4 < 2) {
                    mx4 mx4Var3 = this.d;
                    TextView textView2 = i4 == 0 ? mx4Var3.getTextView() : mx4Var3.getNextTextView();
                    if (textView2 != null) {
                        textView2.setTextColor(j6c.u0(intValue, f6cVar));
                        CharSequence text = textView2.getText();
                        if ((text instanceof Spanned) && (wqcVarArr = (wqc[]) ((Spanned) text).getSpans(0, text.length(), wqc.class)) != null) {
                            for (wqc wqcVar : wqcVarArr) {
                                wqcVar.b = j6c.u0(j6c.n7, f6cVar);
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

    @Override // c6c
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

    public FragmentContextView(Context context, bp3 bp3Var, boolean z) {
        this(context, bp3Var, null, z, null);
    }
}

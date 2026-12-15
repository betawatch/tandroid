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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public class FragmentContextView extends FrameLayout implements kv7, VoIPService.StateListener, GroupCallMessagesController.CallMessageListener, oxb {
    public static final float[] W0 = {0.5f, 1.0f, 1.2f, 1.5f, 1.7f, 2.0f};
    public boolean A0;
    public sm5 B0;
    public ViewGroup C0;
    public long D0;
    public ab9 E;
    public tv9 E0;
    public ImageView F;
    public PorterDuffColorFilter F0;
    public t7 G;
    public PorterDuffColorFilter G0;
    public lya H;
    public int H0;
    public x7 I;
    public int I0;
    public final r7[] J;
    public int J0;
    public FrameLayout K;
    public final lv7[] K0;
    public ImageView L;
    public f9d L0;
    public ny0 M;
    public float M0;
    public int N;
    public float N0;
    public tf1 O;
    public boolean O0;
    public boolean P;
    public boolean P0;
    public int Q;
    public final Paint Q0;
    public xa7 R;
    public boolean R0;
    public float S;
    public int S0;
    public boolean T;
    public float T0;
    public int U;
    public final tj9 U0;
    public String V;
    public int V0;
    public boolean W;
    public final qc1 a;
    public boolean a0;
    public ImageView b;
    public sd0 b0;
    public do8 c;
    public Paint c0;
    public nt4 d;
    public LinearGradient d0;
    public nt4 e;
    public Matrix e0;
    public AnimatorSet f;
    public int f0;
    public TextPaint g0;
    public final org.telegram.ui.ActionBar.e h;
    public boolean h0;
    public boolean i0;
    public final io j0;
    public e61 k0;
    public boolean l0;
    public final lt4 m0;
    public final r02 n;
    public final int n0;
    public final boolean o0;
    public rt4 p0;
    public final rxb q0;
    public mt4 r;
    public boolean r0;
    public b6 s;
    public int s0;
    public final bx3 t0;
    public final qo u0;
    public final qo v0;
    public View w;
    public boolean w0;
    public db9 x;
    public boolean x0;
    public pt4 y;
    public boolean y0;
    public boolean z0;

    /* JADX WARN: Multi-variable type inference failed */
    public FragmentContextView(Context context, org.telegram.ui.ActionBar.e eVar, FrameLayout frameLayout, boolean z, rxb rxbVar) {
        super(context);
        this.a = new qc1();
        this.J = new r7[6];
        this.Q = -1;
        this.U = -1;
        this.a0 = true;
        this.j0 = new io(false, true, true);
        this.m0 = new lt4(this);
        this.n0 = wkc.t0;
        this.s0 = -1;
        this.t0 = new bx3(this, (byte) 9);
        this.u0 = new qo((int[]) null);
        this.v0 = new qo(new int[]{ov7.C});
        this.K0 = new lv7[4];
        this.Q0 = new Paint(1);
        this.S0 = 0;
        this.U0 = new tj9(new gt4(this), f73.h, 450L);
        this.V0 = 0;
        this.q0 = rxbVar;
        this.h = eVar;
        if (eVar instanceof r02) {
            this.n = (r02) eVar;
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
        rxb rxbVar = this.q0;
        return i == 4 ? vxb.u0(vxb.n7, rxbVar) : (i == 1 || i == 3) ? vxb.u0(vxb.u7, rxbVar) : vxb.u0(vxb.o7, rxbVar);
    }

    public static boolean i(float f, float f2) {
        return Math.abs(f - f2) < 0.05f;
    }

    public static boolean j() {
        xa7 xa7Var = MediaController.y().v0;
        return xa7Var != null && xa7.T4(xa7Var.k);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0127  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(boolean z) {
        boolean z2;
        boolean z3;
        ze2 groupCall;
        ze2 ze2Var;
        int i;
        int i2;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (this.T && this.U == 5 && (sharedInstance == null || sharedInstance.isHangingUp())) {
            return;
        }
        org.telegram.ui.ActionBar.e eVar = this.h;
        View fragmentView = eVar.getFragmentView();
        boolean z4 = (z || fragmentView == null || (fragmentView.getParent() != null && ((View) fragmentView.getParent()).getVisibility() == 0)) ? z : true;
        boolean d = ah5.d();
        r02 r02Var = this.n;
        if (d) {
            z2 = false;
        } else {
            z2 = (sf5.p5 || !this.a0 || sharedInstance == null || sharedInstance.isHangingUp()) ? false : true;
            if (sharedInstance != null && (ze2Var = sharedInstance.groupCall) != null && (ze2Var.b instanceof TLRPC.TL_groupCallDiscarded)) {
                z2 = false;
            }
            if (j() || sf5.p5 || !this.a0 || z2 || r02Var == null || (groupCall = r02Var.getGroupCall()) == null || !groupCall.A()) {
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
                            this.f.setInterpolator(f73.f);
                            this.f.addListener(new kt4(this, b));
                            this.f.start();
                        }
                    } else if (z5 && ((i = this.U) == -1 || i == 4 || i == 3 || i == 1)) {
                        this.T = false;
                        setVisibility(8);
                    }
                    if (!z4 || r02Var == null || !r02Var.L() || ah5.d()) {
                        return;
                    }
                    zu2.u(null, 2131748873, m41.b0(eVar), R.raw.linkbroken, 36);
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
                    this.f.setInterpolator(f73.f);
                    this.f.addListener(new kt4(this, (byte) 9));
                    this.f.start();
                    return;
                }
                if (z3) {
                    boolean z6 = i4 == 4 && this.T;
                    r(4);
                    ze2 groupCall2 = r02Var.getGroupCall();
                    TLRPC.Chat f = r02Var.f();
                    if (groupCall2.k()) {
                        if (this.c0 == null) {
                            TextPaint textPaint = new TextPaint(1);
                            this.g0 = textPaint;
                            textPaint.setColor(-1);
                            this.g0.setTextSize(bm.M(14.0f));
                            this.g0.setTypeface(bm.o());
                            Paint paint = new Paint(1);
                            this.c0 = paint;
                            paint.setColor(-1);
                            this.e0 = new Matrix();
                        }
                        this.h0 = true;
                        fi6.M0(2131742994, null);
                        TLRPC.GroupCall groupCall3 = groupCall2.b;
                        this.i0 = groupCall3 != null && groupCall3.schedule_start_subscribed;
                        this.M.setVisibility(8);
                        if (TextUtils.isEmpty(groupCall2.b.title)) {
                            boolean W = bf2.W(f);
                            nt4 nt4Var = this.d;
                            if (W) {
                                nt4Var.b(fi6.M0(2131743015, null), false);
                            } else {
                                nt4Var.b(fi6.M0(2131742894, null), false);
                            }
                        } else {
                            this.d.b(groupCall2.b.title, false);
                        }
                        this.e.b(fi6.W(4, groupCall2.b.schedule_date, true), false);
                        if (!this.l0) {
                            this.l0 = true;
                            this.m0.run();
                        }
                    } else {
                        this.h0 = false;
                        this.M.setVisibility(0);
                        this.M.setText(fi6.M0(2131742996, null));
                        if (!TextUtils.isEmpty(groupCall2.b.title)) {
                            this.d.b(groupCall2.b.title, false);
                        } else if (groupCall2.b.rtmp_stream) {
                            this.d.b(fi6.M0(2131743001, null), false);
                        } else {
                            boolean W2 = bf2.W(f);
                            nt4 nt4Var2 = this.d;
                            if (W2) {
                                nt4Var2.b(fi6.M0(2131743001, null), false);
                            } else {
                                nt4Var2.b(fi6.M0(2131742860, null), false);
                            }
                        }
                        TLRPC.GroupCall groupCall4 = groupCall2.b;
                        int i5 = groupCall4.participants_count;
                        nt4 nt4Var3 = this.e;
                        boolean z7 = groupCall4.rtmp_stream;
                        if (i5 == 0) {
                            nt4Var3.b(fi6.M0(z7 ? 2131743090 : 2131748332, null), false);
                        } else {
                            nt4Var3.b(fi6.G(i5, z7 ? "ViewersWatching" : "Participants", new Object[0]), false);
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
                    setTopPadding(bm.N(getStyleHeight()));
                    n();
                } else {
                    AnimatorSet animatorSet5 = this.f;
                    if (animatorSet5 != null) {
                        animatorSet5.cancel();
                        this.f = null;
                    }
                    this.f = new AnimatorSet();
                    this.v0.d();
                    this.f.playTogether(ObjectAnimator.ofFloat(this, "topPadding", bm.N(getStyleHeight())));
                    this.f.setDuration(220L);
                    this.f.setInterpolator(f73.f);
                    this.f.addListener(new kt4(this, (byte) 10));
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
        mt4 mt4Var = new mt4(this, context);
        this.r = mt4Var;
        this.k0 = new e61(mt4Var);
        int i = bm.q.x;
        io ioVar = this.j0;
        ioVar.N = i;
        ioVar.B = 0.4f;
        ioVar.setCallback(mt4Var);
        ioVar.u(-1);
        ioVar.w(bm.M(14.0f));
        ioVar.x(bm.o());
        addView(this.r, x2f.d(-1, 36.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        View view = new View(context);
        this.w = view;
        this.r.addView(view, x2f.c(-1.0f, -1));
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        ImageView imageView2 = this.b;
        int i2 = vxb.q7;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        rxb rxbVar = this.q0;
        xyb.s(imageView2, i2, rxbVar, mode);
        ImageView imageView3 = this.b;
        do8 do8Var = new do8(16);
        this.c = do8Var;
        imageView3.setImageDrawable(do8Var);
        final byte b = 1;
        this.b.setBackground(vxb.c0(vxb.u0(i2, rxbVar) & 436207615, 1, bm.M(14.0f)));
        addView(this.b, x2f.e(36, 36, 51));
        final byte b2 = 2;
        this.b.setOnClickListener(new View.OnClickListener(this) { // from class: ht4
            public final /* synthetic */ FragmentContextView b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ze2 groupCall;
                int i3;
                long j;
                TL_stories.StoryItem t;
                byte b3 = b2;
                boolean z = false;
                FragmentContextView fragmentContextView = this.b;
                switch (b3) {
                    case 0:
                        float[] fArr = FragmentContextView.W0;
                        r02 r02Var = fragmentContextView.n;
                        rxb rxbVar2 = fragmentContextView.q0;
                        e eVar = fragmentContextView.h;
                        if (fragmentContextView.U == 2) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, rxbVar2, eVar.getParentActivity());
                            String M0 = fi6.M0(2131744395, null);
                            de deVar = alertDialog$Builder.a;
                            deVar.S = M0;
                            if (eVar instanceof nm3) {
                                deVar.U = fi6.M0(2131744397, null);
                            } else {
                                TLRPC.Chat f = r02Var.f();
                                TLRPC.User h = r02Var.h();
                                if (f != null) {
                                    deVar.U = bm.V2(fi6.a0("StopLiveLocationAlertToGroupText", null, 2131744396, f.title));
                                } else if (h != null) {
                                    deVar.U = bm.V2(fi6.a0("StopLiveLocationAlertToUserText", null, 2131744394, klc.k(h, true)));
                                } else {
                                    deVar.U = fi6.M0(2131754105, null);
                                }
                            }
                            alertDialog$Builder.j(fi6.M0(2131744401, null), new gt4(fragmentContextView));
                            alertDialog$Builder.g(fi6.M0(2131752564, null), null);
                            alertDialog$Builder.o();
                            TextView textView = (TextView) deVar.d(-1);
                            if (textView != null) {
                                xyb.X(textView, vxb.k7, rxbVar2);
                                break;
                            }
                        } else {
                            MediaController.y().l(true, true, false, false);
                            break;
                        }
                        break;
                    case 1:
                        float[] fArr2 = FragmentContextView.W0;
                        r02 r02Var2 = fragmentContextView.n;
                        rxb rxbVar3 = fragmentContextView.q0;
                        e eVar2 = fragmentContextView.h;
                        int i4 = fragmentContextView.U;
                        if (i4 == 6) {
                            ng6 ng6Var = ng6.N;
                            if (ng6Var != null) {
                                long j2 = ng6Var.b;
                                int i5 = ng6Var.e;
                                if (i5 != wkc.t0) {
                                    LaunchActivity launchActivity = LaunchActivity.I1;
                                    if (launchActivity != null) {
                                        launchActivity.N0(i5);
                                    }
                                }
                                e S = LaunchActivity.S();
                                if (S != null && (t = ij7.s1(i5).O1().t(ng6Var.c, j2)) != null) {
                                    t.dialogId = j2;
                                    S.getOrCreateStoryViewer(i5).E(i5, fragmentContextView.getContext(), t, null);
                                    break;
                                }
                            }
                        } else if (i4 == 0) {
                            xa7 xa7Var = MediaController.y().v0;
                            if (eVar2 != null && xa7Var != null) {
                                if (xa7Var.K3()) {
                                    Activity X = bm.X(fragmentContextView.getContext());
                                    if (X instanceof LaunchActivity) {
                                        new p30(X, rxbVar3).show();
                                        break;
                                    } else if (bm.F1(LaunchActivity.I1)) {
                                        new p30(LaunchActivity.I1, rxbVar3).show();
                                        break;
                                    }
                                } else if (xa7.B0(xa7Var.k) == (r02Var2 != null ? r02Var2.a() : 0L)) {
                                    fragmentContextView.n.k(xa7Var.f1(), 0, false, 0, true, 0);
                                    break;
                                } else {
                                    long B0 = xa7.B0(xa7Var.k);
                                    Bundle bundle = new Bundle();
                                    if (ri3.B(B0)) {
                                        bundle.putInt("enc_id", (int) (B0 & 4294967295L));
                                    } else if (ri3.D(B0)) {
                                        bundle.putLong("user_id", B0);
                                    } else {
                                        bundle.putLong("chat_id", -B0);
                                    }
                                    bundle.putInt("message_id", xa7Var.f1());
                                    eVar2.presentFragment(new gw1(bundle), eVar2 instanceof gw1);
                                    break;
                                }
                            }
                        } else if (i4 == 1) {
                            fragmentContextView.getContext().startActivity(new Intent(fragmentContextView.getContext(), (Class<?>) LaunchActivity.class).setAction("voip"));
                            break;
                        } else if (i4 == 2) {
                            int i6 = wkc.t0;
                            if (r02Var2 != null) {
                                j = r02Var2.a();
                                i3 = eVar2.getCurrentAccount();
                            } else {
                                if (zj6.g() == 1) {
                                    for (int i7 = 0; i7 < 4; i7++) {
                                        if (!zj6.f(i7).J.isEmpty()) {
                                            yj6 yj6Var = (yj6) zj6.f(i7).J.get(0);
                                            j = yj6Var.a;
                                            i3 = yj6Var.h.K1;
                                        }
                                    }
                                }
                                i3 = i6;
                                j = 0;
                            }
                            if (j != 0) {
                                fragmentContextView.k(zj6.f(i3).h(j));
                                break;
                            } else {
                                eVar2.showDialog(new kta(fragmentContextView.getContext(), new gt4(fragmentContextView), rxbVar3));
                                break;
                            }
                        } else if (i4 != 3) {
                            if (i4 != 4) {
                                if (i4 == 5) {
                                    gw1 gw1Var = (gw1) eVar2;
                                    if (eVar2.getSendMessagesHelper().A(gw1Var.a()) != null) {
                                        lv5 lv5Var = new lv5(fragmentContextView.getContext(), null, gw1Var, rxbVar3);
                                        lv5Var.G0 = new o1(fragmentContextView, (byte) 22);
                                        eVar2.showDialog(lv5Var);
                                        fragmentContextView.c(false);
                                        break;
                                    }
                                }
                            } else if (eVar2.getParentActivity() != null && (groupCall = r02Var2.getGroupCall()) != null) {
                                TLRPC.Chat M02 = eVar2.getMessagesController().M0(Long.valueOf(groupCall.c));
                                TLRPC.GroupCall groupCall2 = groupCall.b;
                                if (groupCall2 != null && !groupCall2.rtmp_stream) {
                                    z = true;
                                }
                                zuc.l(M02, null, false, Boolean.valueOf(z), eVar2.getParentActivity(), eVar2, eVar2.getAccountInstance());
                                break;
                            }
                        } else if (VoIPService.getSharedInstance() != null && (fragmentContextView.getContext() instanceof LaunchActivity)) {
                            sf5.N0((LaunchActivity) fragmentContextView.getContext(), k5.a(VoIPService.getSharedInstance().getAccount()), null, null, false, null);
                            break;
                        }
                        break;
                    case 2:
                        float[] fArr3 = FragmentContextView.W0;
                        if (fragmentContextView.U == 0) {
                            if (MediaController.y().G()) {
                                MediaController.y().Q(MediaController.y().v0);
                                break;
                            } else {
                                MediaController.y().P(MediaController.y().v0, true);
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
                                ze2 ze2Var = sharedInstance.groupCall;
                                TLRPC.Chat chat = sharedInstance.getChat();
                                TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) ze2Var.d.f(sharedInstance.getSelfId());
                                if (groupCallParticipant != null && !groupCallParticipant.can_self_unmute && groupCallParticipant.muted && !bf2.w(14, chat)) {
                                }
                            }
                            boolean z2 = !sharedInstance.isMicMute();
                            fragmentContextView.P = z2;
                            sharedInstance.setMicMute(z2, false, true);
                            if (fragmentContextView.E.L(fragmentContextView.P ? 15 : 29)) {
                                boolean z3 = fragmentContextView.P;
                                ab9 ab9Var = fragmentContextView.E;
                                if (z3) {
                                    ab9Var.I(0);
                                } else {
                                    ab9Var.I(14);
                                }
                            }
                            fragmentContextView.y.d();
                            vxb.D0().c(true);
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
        db9 db9Var = new db9(context);
        this.x = db9Var;
        db9Var.setScaleType(scaleType);
        this.x.setAutoRepeat(true);
        this.x.f(R.raw.import_progress, 30, 30, null);
        xyb.B(this.x, vxb.H(bm.M(22.0f), vxb.u0(i2, rxbVar)), xyb.M(i2), rxbVar);
        addView(this.x, x2f.d(22, 22.0f, 51, 7.0f, 7.0f, 0.0f, 0.0f));
        final byte b3 = 0;
        nt4 nt4Var = new nt4(this, context, context, b3);
        this.d = nt4Var;
        addView(nt4Var, x2f.d(-1, 36.0f, 51, 35.0f, 0.0f, 36.0f, 0.0f));
        nt4 nt4Var2 = new nt4(this, context, context, b);
        this.e = nt4Var2;
        addView(nt4Var2, x2f.d(-1, 36.0f, 51, 35.0f, 10.0f, 36.0f, 0.0f));
        tf1 tf1Var = new tf1();
        this.O = tf1Var;
        tf1Var.g = 1.0f;
        tf1Var.j = false;
        final byte b4 = 3;
        ny0 ny0Var = new ny0((byte) 3, context, this);
        this.M = ny0Var;
        ny0Var.setText(fi6.M0(2131742996, null));
        xyb.X(this.M, vxb.Bi, rxbVar);
        ny0 ny0Var2 = this.M;
        int M = bm.M(16.0f);
        int i3 = vxb.xi;
        int u0 = vxb.u0(i3, rxbVar);
        int i4 = vxb.zi;
        int u02 = vxb.u0(i4, rxbVar);
        xyb.R(ny0Var2, vxb.g0(M, M, M, M, u0, u02, u02), xyb.M(i3), xyb.M(i4), rxbVar);
        this.M.setTextSize(1, 14.0f);
        this.M.setTypeface(bm.o());
        this.M.setGravity(17);
        this.M.setPadding(bm.M(14.0f), 0, bm.M(14.0f), 0);
        addView(this.M, x2f.d(-2, 28.0f, 53, 0.0f, 10.0f, 14.0f, 0.0f));
        this.M.setOnClickListener(new View.OnClickListener(this) { // from class: ht4
            public final /* synthetic */ FragmentContextView b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ze2 groupCall;
                int i32;
                long j;
                TL_stories.StoryItem t;
                byte b32 = b4;
                boolean z = false;
                FragmentContextView fragmentContextView = this.b;
                switch (b32) {
                    case 0:
                        float[] fArr = FragmentContextView.W0;
                        r02 r02Var = fragmentContextView.n;
                        rxb rxbVar2 = fragmentContextView.q0;
                        e eVar = fragmentContextView.h;
                        if (fragmentContextView.U == 2) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, rxbVar2, eVar.getParentActivity());
                            String M0 = fi6.M0(2131744395, null);
                            de deVar = alertDialog$Builder.a;
                            deVar.S = M0;
                            if (eVar instanceof nm3) {
                                deVar.U = fi6.M0(2131744397, null);
                            } else {
                                TLRPC.Chat f = r02Var.f();
                                TLRPC.User h = r02Var.h();
                                if (f != null) {
                                    deVar.U = bm.V2(fi6.a0("StopLiveLocationAlertToGroupText", null, 2131744396, f.title));
                                } else if (h != null) {
                                    deVar.U = bm.V2(fi6.a0("StopLiveLocationAlertToUserText", null, 2131744394, klc.k(h, true)));
                                } else {
                                    deVar.U = fi6.M0(2131754105, null);
                                }
                            }
                            alertDialog$Builder.j(fi6.M0(2131744401, null), new gt4(fragmentContextView));
                            alertDialog$Builder.g(fi6.M0(2131752564, null), null);
                            alertDialog$Builder.o();
                            TextView textView = (TextView) deVar.d(-1);
                            if (textView != null) {
                                xyb.X(textView, vxb.k7, rxbVar2);
                                break;
                            }
                        } else {
                            MediaController.y().l(true, true, false, false);
                            break;
                        }
                        break;
                    case 1:
                        float[] fArr2 = FragmentContextView.W0;
                        r02 r02Var2 = fragmentContextView.n;
                        rxb rxbVar3 = fragmentContextView.q0;
                        e eVar2 = fragmentContextView.h;
                        int i42 = fragmentContextView.U;
                        if (i42 == 6) {
                            ng6 ng6Var = ng6.N;
                            if (ng6Var != null) {
                                long j2 = ng6Var.b;
                                int i5 = ng6Var.e;
                                if (i5 != wkc.t0) {
                                    LaunchActivity launchActivity = LaunchActivity.I1;
                                    if (launchActivity != null) {
                                        launchActivity.N0(i5);
                                    }
                                }
                                e S = LaunchActivity.S();
                                if (S != null && (t = ij7.s1(i5).O1().t(ng6Var.c, j2)) != null) {
                                    t.dialogId = j2;
                                    S.getOrCreateStoryViewer(i5).E(i5, fragmentContextView.getContext(), t, null);
                                    break;
                                }
                            }
                        } else if (i42 == 0) {
                            xa7 xa7Var = MediaController.y().v0;
                            if (eVar2 != null && xa7Var != null) {
                                if (xa7Var.K3()) {
                                    Activity X = bm.X(fragmentContextView.getContext());
                                    if (X instanceof LaunchActivity) {
                                        new p30(X, rxbVar3).show();
                                        break;
                                    } else if (bm.F1(LaunchActivity.I1)) {
                                        new p30(LaunchActivity.I1, rxbVar3).show();
                                        break;
                                    }
                                } else if (xa7.B0(xa7Var.k) == (r02Var2 != null ? r02Var2.a() : 0L)) {
                                    fragmentContextView.n.k(xa7Var.f1(), 0, false, 0, true, 0);
                                    break;
                                } else {
                                    long B0 = xa7.B0(xa7Var.k);
                                    Bundle bundle = new Bundle();
                                    if (ri3.B(B0)) {
                                        bundle.putInt("enc_id", (int) (B0 & 4294967295L));
                                    } else if (ri3.D(B0)) {
                                        bundle.putLong("user_id", B0);
                                    } else {
                                        bundle.putLong("chat_id", -B0);
                                    }
                                    bundle.putInt("message_id", xa7Var.f1());
                                    eVar2.presentFragment(new gw1(bundle), eVar2 instanceof gw1);
                                    break;
                                }
                            }
                        } else if (i42 == 1) {
                            fragmentContextView.getContext().startActivity(new Intent(fragmentContextView.getContext(), (Class<?>) LaunchActivity.class).setAction("voip"));
                            break;
                        } else if (i42 == 2) {
                            int i6 = wkc.t0;
                            if (r02Var2 != null) {
                                j = r02Var2.a();
                                i32 = eVar2.getCurrentAccount();
                            } else {
                                if (zj6.g() == 1) {
                                    for (int i7 = 0; i7 < 4; i7++) {
                                        if (!zj6.f(i7).J.isEmpty()) {
                                            yj6 yj6Var = (yj6) zj6.f(i7).J.get(0);
                                            j = yj6Var.a;
                                            i32 = yj6Var.h.K1;
                                        }
                                    }
                                }
                                i32 = i6;
                                j = 0;
                            }
                            if (j != 0) {
                                fragmentContextView.k(zj6.f(i32).h(j));
                                break;
                            } else {
                                eVar2.showDialog(new kta(fragmentContextView.getContext(), new gt4(fragmentContextView), rxbVar3));
                                break;
                            }
                        } else if (i42 != 3) {
                            if (i42 != 4) {
                                if (i42 == 5) {
                                    gw1 gw1Var = (gw1) eVar2;
                                    if (eVar2.getSendMessagesHelper().A(gw1Var.a()) != null) {
                                        lv5 lv5Var = new lv5(fragmentContextView.getContext(), null, gw1Var, rxbVar3);
                                        lv5Var.G0 = new o1(fragmentContextView, (byte) 22);
                                        eVar2.showDialog(lv5Var);
                                        fragmentContextView.c(false);
                                        break;
                                    }
                                }
                            } else if (eVar2.getParentActivity() != null && (groupCall = r02Var2.getGroupCall()) != null) {
                                TLRPC.Chat M02 = eVar2.getMessagesController().M0(Long.valueOf(groupCall.c));
                                TLRPC.GroupCall groupCall2 = groupCall.b;
                                if (groupCall2 != null && !groupCall2.rtmp_stream) {
                                    z = true;
                                }
                                zuc.l(M02, null, false, Boolean.valueOf(z), eVar2.getParentActivity(), eVar2, eVar2.getAccountInstance());
                                break;
                            }
                        } else if (VoIPService.getSharedInstance() != null && (fragmentContextView.getContext() instanceof LaunchActivity)) {
                            sf5.N0((LaunchActivity) fragmentContextView.getContext(), k5.a(VoIPService.getSharedInstance().getAccount()), null, null, false, null);
                            break;
                        }
                        break;
                    case 2:
                        float[] fArr3 = FragmentContextView.W0;
                        if (fragmentContextView.U == 0) {
                            if (MediaController.y().G()) {
                                MediaController.y().Q(MediaController.y().v0);
                                break;
                            } else {
                                MediaController.y().P(MediaController.y().v0, true);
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
                                ze2 ze2Var = sharedInstance.groupCall;
                                TLRPC.Chat chat = sharedInstance.getChat();
                                TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) ze2Var.d.f(sharedInstance.getSelfId());
                                if (groupCallParticipant != null && !groupCallParticipant.can_self_unmute && groupCallParticipant.muted && !bf2.w(14, chat)) {
                                }
                            }
                            boolean z2 = !sharedInstance.isMicMute();
                            fragmentContextView.P = z2;
                            sharedInstance.setMicMute(z2, false, true);
                            if (fragmentContextView.E.L(fragmentContextView.P ? 15 : 29)) {
                                boolean z3 = fragmentContextView.P;
                                ab9 ab9Var = fragmentContextView.E;
                                if (z3) {
                                    ab9Var.I(0);
                                } else {
                                    ab9Var.I(14);
                                }
                            }
                            fragmentContextView.y.d();
                            vxb.D0().c(true);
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
        int i5 = vxb.r7;
        xyb.s(imageView5, i5, rxbVar, mode);
        this.K.addView(this.L, x2f.e(20, 20, 17));
        this.K.setBackground(vxb.c0(vxb.u0(i5, rxbVar) & 436207615, 1, bm.M(14.0f)));
        this.K.setContentDescription(fi6.M0(2131743407, null));
        this.K.setOnClickListener(new f20((byte) 7));
        this.K.setVisibility(8);
        addView(this.K, x2f.d(36, 36.0f, 53, 0.0f, 0.0f, 36.0f, 0.0f));
        if (!this.o0) {
            h();
        }
        sd0 sd0Var = new sd0(context, false);
        this.b0 = sd0Var;
        sd0Var.setAvatarsTextSize(bm.M(21.0f));
        this.b0.setDelegate(new jt4(this, (byte) 1));
        this.b0.setVisibility(8);
        addView(this.b0, x2f.e(ov7.s1, 36, 51));
        this.E = new ab9(R.raw.voice_muted, bm.M(16.0f), bm.M(20.0f), true, null);
        pt4 pt4Var = new pt4(this, context);
        this.y = pt4Var;
        xyb.s(pt4Var, vxb.u7, rxbVar, PorterDuff.Mode.SRC_IN);
        this.y.setBackground(vxb.c0(vxb.u0(i5, rxbVar) & 436207615, 1, bm.M(14.0f)));
        this.y.setAnimation(this.E);
        this.y.setScaleType(scaleType);
        this.y.setVisibility(8);
        addView(this.y, x2f.d(36, 36.0f, 53, 0.0f, 0.0f, 2.0f, 0.0f));
        final byte b5 = 4;
        this.y.setOnClickListener(new View.OnClickListener(this) { // from class: ht4
            public final /* synthetic */ FragmentContextView b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ze2 groupCall;
                int i32;
                long j;
                TL_stories.StoryItem t;
                byte b32 = b5;
                boolean z = false;
                FragmentContextView fragmentContextView = this.b;
                switch (b32) {
                    case 0:
                        float[] fArr = FragmentContextView.W0;
                        r02 r02Var = fragmentContextView.n;
                        rxb rxbVar2 = fragmentContextView.q0;
                        e eVar = fragmentContextView.h;
                        if (fragmentContextView.U == 2) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, rxbVar2, eVar.getParentActivity());
                            String M0 = fi6.M0(2131744395, null);
                            de deVar = alertDialog$Builder.a;
                            deVar.S = M0;
                            if (eVar instanceof nm3) {
                                deVar.U = fi6.M0(2131744397, null);
                            } else {
                                TLRPC.Chat f = r02Var.f();
                                TLRPC.User h = r02Var.h();
                                if (f != null) {
                                    deVar.U = bm.V2(fi6.a0("StopLiveLocationAlertToGroupText", null, 2131744396, f.title));
                                } else if (h != null) {
                                    deVar.U = bm.V2(fi6.a0("StopLiveLocationAlertToUserText", null, 2131744394, klc.k(h, true)));
                                } else {
                                    deVar.U = fi6.M0(2131754105, null);
                                }
                            }
                            alertDialog$Builder.j(fi6.M0(2131744401, null), new gt4(fragmentContextView));
                            alertDialog$Builder.g(fi6.M0(2131752564, null), null);
                            alertDialog$Builder.o();
                            TextView textView = (TextView) deVar.d(-1);
                            if (textView != null) {
                                xyb.X(textView, vxb.k7, rxbVar2);
                                break;
                            }
                        } else {
                            MediaController.y().l(true, true, false, false);
                            break;
                        }
                        break;
                    case 1:
                        float[] fArr2 = FragmentContextView.W0;
                        r02 r02Var2 = fragmentContextView.n;
                        rxb rxbVar3 = fragmentContextView.q0;
                        e eVar2 = fragmentContextView.h;
                        int i42 = fragmentContextView.U;
                        if (i42 == 6) {
                            ng6 ng6Var = ng6.N;
                            if (ng6Var != null) {
                                long j2 = ng6Var.b;
                                int i52 = ng6Var.e;
                                if (i52 != wkc.t0) {
                                    LaunchActivity launchActivity = LaunchActivity.I1;
                                    if (launchActivity != null) {
                                        launchActivity.N0(i52);
                                    }
                                }
                                e S = LaunchActivity.S();
                                if (S != null && (t = ij7.s1(i52).O1().t(ng6Var.c, j2)) != null) {
                                    t.dialogId = j2;
                                    S.getOrCreateStoryViewer(i52).E(i52, fragmentContextView.getContext(), t, null);
                                    break;
                                }
                            }
                        } else if (i42 == 0) {
                            xa7 xa7Var = MediaController.y().v0;
                            if (eVar2 != null && xa7Var != null) {
                                if (xa7Var.K3()) {
                                    Activity X = bm.X(fragmentContextView.getContext());
                                    if (X instanceof LaunchActivity) {
                                        new p30(X, rxbVar3).show();
                                        break;
                                    } else if (bm.F1(LaunchActivity.I1)) {
                                        new p30(LaunchActivity.I1, rxbVar3).show();
                                        break;
                                    }
                                } else if (xa7.B0(xa7Var.k) == (r02Var2 != null ? r02Var2.a() : 0L)) {
                                    fragmentContextView.n.k(xa7Var.f1(), 0, false, 0, true, 0);
                                    break;
                                } else {
                                    long B0 = xa7.B0(xa7Var.k);
                                    Bundle bundle = new Bundle();
                                    if (ri3.B(B0)) {
                                        bundle.putInt("enc_id", (int) (B0 & 4294967295L));
                                    } else if (ri3.D(B0)) {
                                        bundle.putLong("user_id", B0);
                                    } else {
                                        bundle.putLong("chat_id", -B0);
                                    }
                                    bundle.putInt("message_id", xa7Var.f1());
                                    eVar2.presentFragment(new gw1(bundle), eVar2 instanceof gw1);
                                    break;
                                }
                            }
                        } else if (i42 == 1) {
                            fragmentContextView.getContext().startActivity(new Intent(fragmentContextView.getContext(), (Class<?>) LaunchActivity.class).setAction("voip"));
                            break;
                        } else if (i42 == 2) {
                            int i6 = wkc.t0;
                            if (r02Var2 != null) {
                                j = r02Var2.a();
                                i32 = eVar2.getCurrentAccount();
                            } else {
                                if (zj6.g() == 1) {
                                    for (int i7 = 0; i7 < 4; i7++) {
                                        if (!zj6.f(i7).J.isEmpty()) {
                                            yj6 yj6Var = (yj6) zj6.f(i7).J.get(0);
                                            j = yj6Var.a;
                                            i32 = yj6Var.h.K1;
                                        }
                                    }
                                }
                                i32 = i6;
                                j = 0;
                            }
                            if (j != 0) {
                                fragmentContextView.k(zj6.f(i32).h(j));
                                break;
                            } else {
                                eVar2.showDialog(new kta(fragmentContextView.getContext(), new gt4(fragmentContextView), rxbVar3));
                                break;
                            }
                        } else if (i42 != 3) {
                            if (i42 != 4) {
                                if (i42 == 5) {
                                    gw1 gw1Var = (gw1) eVar2;
                                    if (eVar2.getSendMessagesHelper().A(gw1Var.a()) != null) {
                                        lv5 lv5Var = new lv5(fragmentContextView.getContext(), null, gw1Var, rxbVar3);
                                        lv5Var.G0 = new o1(fragmentContextView, (byte) 22);
                                        eVar2.showDialog(lv5Var);
                                        fragmentContextView.c(false);
                                        break;
                                    }
                                }
                            } else if (eVar2.getParentActivity() != null && (groupCall = r02Var2.getGroupCall()) != null) {
                                TLRPC.Chat M02 = eVar2.getMessagesController().M0(Long.valueOf(groupCall.c));
                                TLRPC.GroupCall groupCall2 = groupCall.b;
                                if (groupCall2 != null && !groupCall2.rtmp_stream) {
                                    z = true;
                                }
                                zuc.l(M02, null, false, Boolean.valueOf(z), eVar2.getParentActivity(), eVar2, eVar2.getAccountInstance());
                                break;
                            }
                        } else if (VoIPService.getSharedInstance() != null && (fragmentContextView.getContext() instanceof LaunchActivity)) {
                            sf5.N0((LaunchActivity) fragmentContextView.getContext(), k5.a(VoIPService.getSharedInstance().getAccount()), null, null, false, null);
                            break;
                        }
                        break;
                    case 2:
                        float[] fArr3 = FragmentContextView.W0;
                        if (fragmentContextView.U == 0) {
                            if (MediaController.y().G()) {
                                MediaController.y().Q(MediaController.y().v0);
                                break;
                            } else {
                                MediaController.y().P(MediaController.y().v0, true);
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
                                ze2 ze2Var = sharedInstance.groupCall;
                                TLRPC.Chat chat = sharedInstance.getChat();
                                TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) ze2Var.d.f(sharedInstance.getSelfId());
                                if (groupCallParticipant != null && !groupCallParticipant.can_self_unmute && groupCallParticipant.muted && !bf2.w(14, chat)) {
                                }
                            }
                            boolean z2 = !sharedInstance.isMicMute();
                            fragmentContextView.P = z2;
                            sharedInstance.setMicMute(z2, false, true);
                            if (fragmentContextView.E.L(fragmentContextView.P ? 15 : 29)) {
                                boolean z3 = fragmentContextView.P;
                                ab9 ab9Var = fragmentContextView.E;
                                if (z3) {
                                    ab9Var.I(0);
                                } else {
                                    ab9Var.I(14);
                                }
                            }
                            fragmentContextView.y.d();
                            vxb.D0().c(true);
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
        xyb.s(this.F, i5, rxbVar, mode);
        this.F.setBackground(vxb.c0(vxb.u0(i5, rxbVar) & 436207615, 1, bm.M(14.0f)));
        this.F.setScaleType(scaleType);
        addView(this.F, x2f.d(36, 36.0f, 53, 0.0f, 0.0f, 4.0f, 0.0f));
        this.F.setOnClickListener(new View.OnClickListener(this) { // from class: ht4
            public final /* synthetic */ FragmentContextView b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ze2 groupCall;
                int i32;
                long j;
                TL_stories.StoryItem t;
                byte b32 = b3;
                boolean z = false;
                FragmentContextView fragmentContextView = this.b;
                switch (b32) {
                    case 0:
                        float[] fArr = FragmentContextView.W0;
                        r02 r02Var = fragmentContextView.n;
                        rxb rxbVar2 = fragmentContextView.q0;
                        e eVar = fragmentContextView.h;
                        if (fragmentContextView.U == 2) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, rxbVar2, eVar.getParentActivity());
                            String M0 = fi6.M0(2131744395, null);
                            de deVar = alertDialog$Builder.a;
                            deVar.S = M0;
                            if (eVar instanceof nm3) {
                                deVar.U = fi6.M0(2131744397, null);
                            } else {
                                TLRPC.Chat f = r02Var.f();
                                TLRPC.User h = r02Var.h();
                                if (f != null) {
                                    deVar.U = bm.V2(fi6.a0("StopLiveLocationAlertToGroupText", null, 2131744396, f.title));
                                } else if (h != null) {
                                    deVar.U = bm.V2(fi6.a0("StopLiveLocationAlertToUserText", null, 2131744394, klc.k(h, true)));
                                } else {
                                    deVar.U = fi6.M0(2131754105, null);
                                }
                            }
                            alertDialog$Builder.j(fi6.M0(2131744401, null), new gt4(fragmentContextView));
                            alertDialog$Builder.g(fi6.M0(2131752564, null), null);
                            alertDialog$Builder.o();
                            TextView textView = (TextView) deVar.d(-1);
                            if (textView != null) {
                                xyb.X(textView, vxb.k7, rxbVar2);
                                break;
                            }
                        } else {
                            MediaController.y().l(true, true, false, false);
                            break;
                        }
                        break;
                    case 1:
                        float[] fArr2 = FragmentContextView.W0;
                        r02 r02Var2 = fragmentContextView.n;
                        rxb rxbVar3 = fragmentContextView.q0;
                        e eVar2 = fragmentContextView.h;
                        int i42 = fragmentContextView.U;
                        if (i42 == 6) {
                            ng6 ng6Var = ng6.N;
                            if (ng6Var != null) {
                                long j2 = ng6Var.b;
                                int i52 = ng6Var.e;
                                if (i52 != wkc.t0) {
                                    LaunchActivity launchActivity = LaunchActivity.I1;
                                    if (launchActivity != null) {
                                        launchActivity.N0(i52);
                                    }
                                }
                                e S = LaunchActivity.S();
                                if (S != null && (t = ij7.s1(i52).O1().t(ng6Var.c, j2)) != null) {
                                    t.dialogId = j2;
                                    S.getOrCreateStoryViewer(i52).E(i52, fragmentContextView.getContext(), t, null);
                                    break;
                                }
                            }
                        } else if (i42 == 0) {
                            xa7 xa7Var = MediaController.y().v0;
                            if (eVar2 != null && xa7Var != null) {
                                if (xa7Var.K3()) {
                                    Activity X = bm.X(fragmentContextView.getContext());
                                    if (X instanceof LaunchActivity) {
                                        new p30(X, rxbVar3).show();
                                        break;
                                    } else if (bm.F1(LaunchActivity.I1)) {
                                        new p30(LaunchActivity.I1, rxbVar3).show();
                                        break;
                                    }
                                } else if (xa7.B0(xa7Var.k) == (r02Var2 != null ? r02Var2.a() : 0L)) {
                                    fragmentContextView.n.k(xa7Var.f1(), 0, false, 0, true, 0);
                                    break;
                                } else {
                                    long B0 = xa7.B0(xa7Var.k);
                                    Bundle bundle = new Bundle();
                                    if (ri3.B(B0)) {
                                        bundle.putInt("enc_id", (int) (B0 & 4294967295L));
                                    } else if (ri3.D(B0)) {
                                        bundle.putLong("user_id", B0);
                                    } else {
                                        bundle.putLong("chat_id", -B0);
                                    }
                                    bundle.putInt("message_id", xa7Var.f1());
                                    eVar2.presentFragment(new gw1(bundle), eVar2 instanceof gw1);
                                    break;
                                }
                            }
                        } else if (i42 == 1) {
                            fragmentContextView.getContext().startActivity(new Intent(fragmentContextView.getContext(), (Class<?>) LaunchActivity.class).setAction("voip"));
                            break;
                        } else if (i42 == 2) {
                            int i6 = wkc.t0;
                            if (r02Var2 != null) {
                                j = r02Var2.a();
                                i32 = eVar2.getCurrentAccount();
                            } else {
                                if (zj6.g() == 1) {
                                    for (int i7 = 0; i7 < 4; i7++) {
                                        if (!zj6.f(i7).J.isEmpty()) {
                                            yj6 yj6Var = (yj6) zj6.f(i7).J.get(0);
                                            j = yj6Var.a;
                                            i32 = yj6Var.h.K1;
                                        }
                                    }
                                }
                                i32 = i6;
                                j = 0;
                            }
                            if (j != 0) {
                                fragmentContextView.k(zj6.f(i32).h(j));
                                break;
                            } else {
                                eVar2.showDialog(new kta(fragmentContextView.getContext(), new gt4(fragmentContextView), rxbVar3));
                                break;
                            }
                        } else if (i42 != 3) {
                            if (i42 != 4) {
                                if (i42 == 5) {
                                    gw1 gw1Var = (gw1) eVar2;
                                    if (eVar2.getSendMessagesHelper().A(gw1Var.a()) != null) {
                                        lv5 lv5Var = new lv5(fragmentContextView.getContext(), null, gw1Var, rxbVar3);
                                        lv5Var.G0 = new o1(fragmentContextView, (byte) 22);
                                        eVar2.showDialog(lv5Var);
                                        fragmentContextView.c(false);
                                        break;
                                    }
                                }
                            } else if (eVar2.getParentActivity() != null && (groupCall = r02Var2.getGroupCall()) != null) {
                                TLRPC.Chat M02 = eVar2.getMessagesController().M0(Long.valueOf(groupCall.c));
                                TLRPC.GroupCall groupCall2 = groupCall.b;
                                if (groupCall2 != null && !groupCall2.rtmp_stream) {
                                    z = true;
                                }
                                zuc.l(M02, null, false, Boolean.valueOf(z), eVar2.getParentActivity(), eVar2, eVar2.getAccountInstance());
                                break;
                            }
                        } else if (VoIPService.getSharedInstance() != null && (fragmentContextView.getContext() instanceof LaunchActivity)) {
                            sf5.N0((LaunchActivity) fragmentContextView.getContext(), k5.a(VoIPService.getSharedInstance().getAccount()), null, null, false, null);
                            break;
                        }
                        break;
                    case 2:
                        float[] fArr3 = FragmentContextView.W0;
                        if (fragmentContextView.U == 0) {
                            if (MediaController.y().G()) {
                                MediaController.y().Q(MediaController.y().v0);
                                break;
                            } else {
                                MediaController.y().P(MediaController.y().v0, true);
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
                                ze2 ze2Var = sharedInstance.groupCall;
                                TLRPC.Chat chat = sharedInstance.getChat();
                                TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) ze2Var.d.f(sharedInstance.getSelfId());
                                if (groupCallParticipant != null && !groupCallParticipant.can_self_unmute && groupCallParticipant.muted && !bf2.w(14, chat)) {
                                }
                            }
                            boolean z2 = !sharedInstance.isMicMute();
                            fragmentContextView.P = z2;
                            sharedInstance.setMicMute(z2, false, true);
                            if (fragmentContextView.E.L(fragmentContextView.P ? 15 : 29)) {
                                boolean z3 = fragmentContextView.P;
                                ab9 ab9Var = fragmentContextView.E;
                                if (z3) {
                                    ab9Var.I(0);
                                } else {
                                    ab9Var.I(14);
                                }
                            }
                            fragmentContextView.y.d();
                            vxb.D0().c(true);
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
        addView(b6Var, x2f.d(-1, -2.0f, 48, 96.0f, 3.0f, 96.0f, 0.0f));
        setOnClickListener(new View.OnClickListener(this) { // from class: ht4
            public final /* synthetic */ FragmentContextView b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ze2 groupCall;
                int i32;
                long j;
                TL_stories.StoryItem t;
                byte b32 = b;
                boolean z = false;
                FragmentContextView fragmentContextView = this.b;
                switch (b32) {
                    case 0:
                        float[] fArr = FragmentContextView.W0;
                        r02 r02Var = fragmentContextView.n;
                        rxb rxbVar2 = fragmentContextView.q0;
                        e eVar = fragmentContextView.h;
                        if (fragmentContextView.U == 2) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, rxbVar2, eVar.getParentActivity());
                            String M0 = fi6.M0(2131744395, null);
                            de deVar = alertDialog$Builder.a;
                            deVar.S = M0;
                            if (eVar instanceof nm3) {
                                deVar.U = fi6.M0(2131744397, null);
                            } else {
                                TLRPC.Chat f = r02Var.f();
                                TLRPC.User h = r02Var.h();
                                if (f != null) {
                                    deVar.U = bm.V2(fi6.a0("StopLiveLocationAlertToGroupText", null, 2131744396, f.title));
                                } else if (h != null) {
                                    deVar.U = bm.V2(fi6.a0("StopLiveLocationAlertToUserText", null, 2131744394, klc.k(h, true)));
                                } else {
                                    deVar.U = fi6.M0(2131754105, null);
                                }
                            }
                            alertDialog$Builder.j(fi6.M0(2131744401, null), new gt4(fragmentContextView));
                            alertDialog$Builder.g(fi6.M0(2131752564, null), null);
                            alertDialog$Builder.o();
                            TextView textView = (TextView) deVar.d(-1);
                            if (textView != null) {
                                xyb.X(textView, vxb.k7, rxbVar2);
                                break;
                            }
                        } else {
                            MediaController.y().l(true, true, false, false);
                            break;
                        }
                        break;
                    case 1:
                        float[] fArr2 = FragmentContextView.W0;
                        r02 r02Var2 = fragmentContextView.n;
                        rxb rxbVar3 = fragmentContextView.q0;
                        e eVar2 = fragmentContextView.h;
                        int i42 = fragmentContextView.U;
                        if (i42 == 6) {
                            ng6 ng6Var = ng6.N;
                            if (ng6Var != null) {
                                long j2 = ng6Var.b;
                                int i52 = ng6Var.e;
                                if (i52 != wkc.t0) {
                                    LaunchActivity launchActivity = LaunchActivity.I1;
                                    if (launchActivity != null) {
                                        launchActivity.N0(i52);
                                    }
                                }
                                e S = LaunchActivity.S();
                                if (S != null && (t = ij7.s1(i52).O1().t(ng6Var.c, j2)) != null) {
                                    t.dialogId = j2;
                                    S.getOrCreateStoryViewer(i52).E(i52, fragmentContextView.getContext(), t, null);
                                    break;
                                }
                            }
                        } else if (i42 == 0) {
                            xa7 xa7Var = MediaController.y().v0;
                            if (eVar2 != null && xa7Var != null) {
                                if (xa7Var.K3()) {
                                    Activity X = bm.X(fragmentContextView.getContext());
                                    if (X instanceof LaunchActivity) {
                                        new p30(X, rxbVar3).show();
                                        break;
                                    } else if (bm.F1(LaunchActivity.I1)) {
                                        new p30(LaunchActivity.I1, rxbVar3).show();
                                        break;
                                    }
                                } else if (xa7.B0(xa7Var.k) == (r02Var2 != null ? r02Var2.a() : 0L)) {
                                    fragmentContextView.n.k(xa7Var.f1(), 0, false, 0, true, 0);
                                    break;
                                } else {
                                    long B0 = xa7.B0(xa7Var.k);
                                    Bundle bundle = new Bundle();
                                    if (ri3.B(B0)) {
                                        bundle.putInt("enc_id", (int) (B0 & 4294967295L));
                                    } else if (ri3.D(B0)) {
                                        bundle.putLong("user_id", B0);
                                    } else {
                                        bundle.putLong("chat_id", -B0);
                                    }
                                    bundle.putInt("message_id", xa7Var.f1());
                                    eVar2.presentFragment(new gw1(bundle), eVar2 instanceof gw1);
                                    break;
                                }
                            }
                        } else if (i42 == 1) {
                            fragmentContextView.getContext().startActivity(new Intent(fragmentContextView.getContext(), (Class<?>) LaunchActivity.class).setAction("voip"));
                            break;
                        } else if (i42 == 2) {
                            int i6 = wkc.t0;
                            if (r02Var2 != null) {
                                j = r02Var2.a();
                                i32 = eVar2.getCurrentAccount();
                            } else {
                                if (zj6.g() == 1) {
                                    for (int i7 = 0; i7 < 4; i7++) {
                                        if (!zj6.f(i7).J.isEmpty()) {
                                            yj6 yj6Var = (yj6) zj6.f(i7).J.get(0);
                                            j = yj6Var.a;
                                            i32 = yj6Var.h.K1;
                                        }
                                    }
                                }
                                i32 = i6;
                                j = 0;
                            }
                            if (j != 0) {
                                fragmentContextView.k(zj6.f(i32).h(j));
                                break;
                            } else {
                                eVar2.showDialog(new kta(fragmentContextView.getContext(), new gt4(fragmentContextView), rxbVar3));
                                break;
                            }
                        } else if (i42 != 3) {
                            if (i42 != 4) {
                                if (i42 == 5) {
                                    gw1 gw1Var = (gw1) eVar2;
                                    if (eVar2.getSendMessagesHelper().A(gw1Var.a()) != null) {
                                        lv5 lv5Var = new lv5(fragmentContextView.getContext(), null, gw1Var, rxbVar3);
                                        lv5Var.G0 = new o1(fragmentContextView, (byte) 22);
                                        eVar2.showDialog(lv5Var);
                                        fragmentContextView.c(false);
                                        break;
                                    }
                                }
                            } else if (eVar2.getParentActivity() != null && (groupCall = r02Var2.getGroupCall()) != null) {
                                TLRPC.Chat M02 = eVar2.getMessagesController().M0(Long.valueOf(groupCall.c));
                                TLRPC.GroupCall groupCall2 = groupCall.b;
                                if (groupCall2 != null && !groupCall2.rtmp_stream) {
                                    z = true;
                                }
                                zuc.l(M02, null, false, Boolean.valueOf(z), eVar2.getParentActivity(), eVar2, eVar2.getAccountInstance());
                                break;
                            }
                        } else if (VoIPService.getSharedInstance() != null && (fragmentContextView.getContext() instanceof LaunchActivity)) {
                            sf5.N0((LaunchActivity) fragmentContextView.getContext(), k5.a(VoIPService.getSharedInstance().getAccount()), null, null, false, null);
                            break;
                        }
                        break;
                    case 2:
                        float[] fArr3 = FragmentContextView.W0;
                        if (fragmentContextView.U == 0) {
                            if (MediaController.y().G()) {
                                MediaController.y().Q(MediaController.y().v0);
                                break;
                            } else {
                                MediaController.y().P(MediaController.y().v0, true);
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
                                ze2 ze2Var = sharedInstance.groupCall;
                                TLRPC.Chat chat = sharedInstance.getChat();
                                TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) ze2Var.d.f(sharedInstance.getSelfId());
                                if (groupCallParticipant != null && !groupCallParticipant.can_self_unmute && groupCallParticipant.muted && !bf2.w(14, chat)) {
                                }
                            }
                            boolean z2 = !sharedInstance.isMicMute();
                            fragmentContextView.P = z2;
                            sharedInstance.setMicMute(z2, false, true);
                            if (fragmentContextView.E.L(fragmentContextView.P ? 15 : 29)) {
                                boolean z3 = fragmentContextView.P;
                                ab9 ab9Var = fragmentContextView.E;
                                if (z3) {
                                    ab9Var.I(0);
                                } else {
                                    ab9Var.I(14);
                                }
                            }
                            fragmentContextView.y.d();
                            vxb.D0().c(true);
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
        r02 r02Var = this.n;
        if (r02Var != null) {
            byte b = 3;
            if (this.T && ((i = this.U) == 1 || i == 3)) {
                return;
            }
            b();
            org.telegram.ui.ActionBar.e eVar = this.h;
            ega A = eVar.getSendMessagesHelper().A(r02Var.a());
            View fragmentView = eVar.getFragmentView();
            if (!z && fragmentView != null && (fragmentView.getParent() == null || ((View) fragmentView.getParent()).getVisibility() != 0)) {
                z = true;
            }
            Dialog visibleDialog = eVar.getVisibleDialog();
            if ((j() || r02Var.o() || ((visibleDialog instanceof lv5) && !((lv5) visibleDialog).I)) && A != null) {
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
                this.f.setInterpolator(f73.f);
                this.f.addListener(new kt4(this, b));
                this.f.start();
                return;
            }
            if (this.U != 5 && this.f != null && !z) {
                this.z0 = true;
                return;
            }
            r(5);
            if (z && this.S == 0.0f) {
                setTopPadding(bm.N(getStyleHeight()));
                rt4 rt4Var = this.p0;
                if (rt4Var != null) {
                    ((noa) rt4Var).b(true);
                    ((noa) this.p0).b(false);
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
                    rt4 rt4Var2 = this.p0;
                    if (rt4Var2 != null) {
                        ((noa) rt4Var2).b(true);
                    }
                    this.f.playTogether(ObjectAnimator.ofFloat(this, "topPadding", bm.N(getStyleHeight())));
                    this.f.setDuration(200L);
                    this.f.addListener(new kt4(this, (byte) 4));
                    this.f.start();
                }
                this.T = true;
                setVisibility(0);
            }
            int i3 = this.Q;
            int i4 = A.l;
            if (i3 != i4) {
                this.Q = i4;
                this.d.b(bm.V2(fi6.a0("ImportUploading", null, 2131748943, Integer.valueOf(i4))), false);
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
        boolean z2 = eVar instanceof nm3;
        byte b = 0;
        boolean i = z2 ? zj6.g() != 0 : zj6.f(eVar.getCurrentAccount()).i(this.n.a());
        bx3 bx3Var = this.t0;
        if (!i) {
            this.s0 = -1;
            bm.r(bx3Var);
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
                this.f.addListener(new kt4(this, (byte) 11));
                this.f.start();
                return;
            }
            return;
        }
        b();
        r(2);
        this.b.setImageDrawable(new una(getContext(), 1));
        if (z && this.S == 0.0f) {
            setTopPadding(bm.N(getStyleHeight()));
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
                animatorSet4.playTogether(ObjectAnimator.ofFloat(this, "topPadding", bm.N(getStyleHeight())));
                this.f.setDuration(200L);
                this.f.addListener(new kt4(this, b));
                this.f.start();
            }
            this.T = true;
            setVisibility(0);
        }
        if (!z2) {
            bx3Var.run();
            f();
            return;
        }
        String M02 = fi6.M0(2131748558, null);
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < 4; i2++) {
            arrayList.addAll(zj6.f(i2).J);
        }
        if (arrayList.size() == 1) {
            yj6 yj6Var = (yj6) arrayList.get(0);
            long B0 = xa7.B0(yj6Var.h.k);
            boolean D = ri3.D(B0);
            xa7 xa7Var = yj6Var.h;
            if (D) {
                G = klc.k(ij7.s1(xa7Var.K1).X1(Long.valueOf(B0)), true);
                M0 = fi6.M0(2131753950, null);
            } else {
                TLRPC.Chat M03 = ij7.s1(xa7Var.K1).M0(Long.valueOf(-B0));
                G = M03 != null ? M03.title : "";
                M0 = fi6.M0(2131753949, null);
            }
        } else {
            G = fi6.G(arrayList.size(), "Chats", new Object[0]);
            M0 = fi6.M0(2131753948, null);
        }
        String format = String.format(M0, M02, G);
        int indexOf = format.indexOf(M02);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(format);
        int i3 = 0;
        while (i3 < 2) {
            nt4 nt4Var = this.d;
            TextView textView = i3 == 0 ? nt4Var.getTextView() : nt4Var.getNextTextView();
            if (textView != null) {
                textView.setEllipsize(TextUtils.TruncateAt.END);
            }
            i3++;
        }
        spannableStringBuilder.setSpan(new whc(bm.o(), vxb.u0(vxb.n7, this.q0)), indexOf, M02.length() + indexOf, 18);
        this.d.b(spannableStringBuilder, false);
    }

    @Override // kv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        VoIPService sharedInstance;
        TLRPC.GroupCallParticipant groupCallParticipant;
        if (i == ov7.I4) {
            d(false);
            return;
        }
        if (i == ov7.H2) {
            e(false);
            return;
        }
        int i3 = ov7.K4;
        r02 r02Var = this.n;
        if (i == i3) {
            if (r02Var != null) {
                if (r02Var.a() == ((Long) objArr[0]).longValue()) {
                    f();
                    return;
                }
                return;
            }
            return;
        }
        if (i == ov7.j2 || i == ov7.i2 || i == ov7.h2 || i == ov7.E2) {
            int i4 = this.U;
            if (i4 == 1 || i4 == 3 || i4 == 4) {
                a(false);
            }
            g(false);
            return;
        }
        int i5 = ov7.w2;
        if (i == i5 || i == ov7.x2 || i == ov7.G2) {
            a(false);
            if (this.U != 3 || (sharedInstance = VoIPService.getSharedInstance()) == null || sharedInstance.groupCall == null) {
                return;
            }
            if (i == i5) {
                sharedInstance.registerStateListener(this);
            }
            int callState = sharedInstance.getCallState();
            if (callState == 1 || callState == 2 || callState == 6 || callState == 5 || this.y == null || (groupCallParticipant = (TLRPC.GroupCallParticipant) sharedInstance.groupCall.d.f(sharedInstance.getSelfId())) == null || groupCallParticipant.can_self_unmute || !groupCallParticipant.muted || bf2.w(14, sharedInstance.getChat())) {
                return;
            }
            sharedInstance.setMicMute(true, false, false);
            long uptimeMillis = SystemClock.uptimeMillis();
            this.y.dispatchTouchEvent(MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0));
            return;
        }
        if (i == ov7.D2) {
            b();
            if (this.T && this.U == 4) {
                ze2 groupCall = r02Var.getGroupCall();
                if (groupCall != null && this.e != null) {
                    if (groupCall.k()) {
                        this.e.b(fi6.W(4, groupCall.b.schedule_date, true), false);
                    } else {
                        TLRPC.GroupCall groupCall2 = groupCall.b;
                        int i6 = groupCall2.participants_count;
                        nt4 nt4Var = this.e;
                        boolean z = groupCall2.rtmp_stream;
                        if (i6 == 0) {
                            nt4Var.b(fi6.M0(z ? 2131743090 : 2131748332, null), false);
                        } else {
                            nt4Var.b(fi6.G(i6, z ? "ViewersWatching" : "Participants", new Object[0]), false);
                        }
                    }
                }
                o(true);
                return;
            }
            return;
        }
        if (i == ov7.x1) {
            int i7 = this.U;
            if (i7 == 1 || i7 == 3 || i7 == 4) {
                a(false);
            }
            c(false);
            return;
        }
        if (i == ov7.O4) {
            q(true);
            return;
        }
        int i8 = ov7.S4;
        qc1 qc1Var = this.a;
        if (i == i8) {
            if (VoIPService.getSharedInstance() == null || VoIPService.getSharedInstance().isMicMute()) {
                this.N0 = 0.0f;
            } else {
                this.N0 = Math.min(8500.0f, ((Float) objArr[0]).floatValue() * 4000.0f) / 8500.0f;
            }
            if (VoIPService.getSharedInstance() != null) {
                vxb.D0().a(Math.max(this.M0, this.N0));
                qc1Var.f(Math.max(this.M0, this.N0));
                return;
            }
            return;
        }
        if (i != ov7.T4) {
            if (i == ov7.g2 && this.U == 0) {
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
            vxb.D0().a(Math.max(this.M0, this.N0));
            qc1Var.f(Math.max(this.M0, this.N0));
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
        st4 st4Var;
        xa7 xa7Var;
        if (this.r != null) {
            if (!this.R0 || getVisibility() == 0) {
                int i2 = this.U;
                float f12 = 1.0f;
                if (i2 == 3 || i2 == 1) {
                    vxb.D0().c(this.P0);
                    this.a.h(this.P0);
                    getStyleHeight();
                    Typeface typeface = bm.a;
                    q D0 = vxb.D0();
                    float measuredWidth = getMeasuredWidth();
                    float measuredHeight = getMeasuredHeight();
                    Paint paint = D0.m;
                    int i3 = 0;
                    while (true) {
                        st4[] st4VarArr = D0.a;
                        if (i3 >= st4VarArr.length) {
                            break;
                        }
                        st4 st4Var2 = st4VarArr[i3];
                        int i4 = st4Var2.i;
                        if (i4 == 0) {
                            if (st4Var2.j != vxb.v0(null, st4Var2.m, false) || st4Var2.k != vxb.v0(null, st4Var2.n, false)) {
                                st4Var2.a();
                            }
                        } else if (i4 == 1) {
                            if (st4Var2.j != vxb.v0(null, st4Var2.o, false) || st4Var2.k != vxb.v0(null, st4Var2.p, false)) {
                                st4Var2.a();
                            }
                        } else if (i4 == 3 && (st4Var2.j != vxb.v0(null, st4Var2.q, false) || st4Var2.k != vxb.v0(null, st4Var2.r, false))) {
                            st4Var2.a();
                        }
                        i3++;
                    }
                    boolean z5 = D0.l.size() > 0;
                    if (0.0f <= measuredHeight) {
                        st4 st4Var3 = D0.b;
                        if (st4Var3 != null && (st4Var = D0.c) != null) {
                            int i5 = st4Var.i;
                            int i6 = st4Var3.i;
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
                                                st4 st4Var4 = D0.b;
                                                if (st4Var4 == null) {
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
                                                    Matrix matrix = st4Var4.h;
                                                    z3 = z2;
                                                    int i9 = st4Var4.i;
                                                    if (i9 == 2) {
                                                        f5 = measuredWidth;
                                                        z4 = z;
                                                    } else {
                                                        float f26 = st4Var4.e;
                                                        if (f26 == f24 || st4Var4.f >= f26) {
                                                            SecureRandom secureRandom = Utilities.b;
                                                            f8 = f25;
                                                            st4Var4.e = secureRandom.nextInt(700) + 500;
                                                            st4Var4.f = f24;
                                                            if (st4Var4.a == -1.0f) {
                                                                z4 = z;
                                                                if (i9 == 3) {
                                                                    f5 = measuredWidth;
                                                                    f9 = 100.0f;
                                                                    st4Var4.a = go4.A(secureRandom.nextInt(100), 0.05f, 100.0f, -0.3f);
                                                                    st4Var4.b = go4.A(secureRandom.nextInt(100), 0.05f, 100.0f, 0.7f);
                                                                } else {
                                                                    f5 = measuredWidth;
                                                                    f9 = 100.0f;
                                                                    if (i9 == 0) {
                                                                        st4Var4.a = go4.A(secureRandom.nextInt(100), 0.2f, 100.0f, -0.3f);
                                                                        st4Var4.b = go4.A(secureRandom.nextInt(100), 0.3f, 100.0f, 0.7f);
                                                                    } else {
                                                                        st4Var4.a = o40.B(secureRandom.nextInt(100), 100.0f, 0.2f, 1.1f);
                                                                        st4Var4.b = (secureRandom.nextInt(100) * 4.0f) / 100.0f;
                                                                    }
                                                                }
                                                            } else {
                                                                f5 = measuredWidth;
                                                                z4 = z;
                                                                f9 = 100.0f;
                                                            }
                                                            st4Var4.c = st4Var4.a;
                                                            st4Var4.d = st4Var4.b;
                                                            if (i9 == 3) {
                                                                st4Var4.a = go4.A(secureRandom.nextInt(100), 0.05f, f9, -0.3f);
                                                                st4Var4.b = go4.A(secureRandom.nextInt(100), 0.05f, f9, 0.7f);
                                                            } else if (i9 == 0) {
                                                                st4Var4.a = go4.A(secureRandom.nextInt(100), 0.2f, f9, -0.3f);
                                                                st4Var4.b = go4.A(secureRandom.nextInt(100), 0.3f, f9, 0.7f);
                                                            } else {
                                                                st4Var4.a = o40.B(secureRandom.nextInt(100), f9, 0.2f, 1.1f);
                                                                st4Var4.b = (secureRandom.nextInt(100) * 4.0f) / f9;
                                                            }
                                                        } else {
                                                            f8 = f25;
                                                            f5 = measuredWidth;
                                                            z4 = z;
                                                        }
                                                        float f27 = j;
                                                        float f28 = (f27 * 0.02f * f8) + (f27 * f3) + st4Var4.f;
                                                        st4Var4.f = f28;
                                                        float f29 = st4Var4.e;
                                                        if (f28 > f29) {
                                                            st4Var4.f = f29;
                                                            f28 = f29;
                                                        }
                                                        float interpolation = f73.g.getInterpolation(f28 / f29);
                                                        float f30 = i8;
                                                        float f31 = st4Var4.c;
                                                        float f32 = ((((st4Var4.a - f31) * interpolation) + f31) * f30) - 200.0f;
                                                        float f33 = st4Var4.d;
                                                        float f34 = ((((st4Var4.b - f33) * interpolation) + f33) * i7) - 200.0f;
                                                        float f35 = (f30 / 400.0f) * ((i9 == 0 || i9 == 3) ? 3.0f : 1.5f);
                                                        matrix.reset();
                                                        matrix.postTranslate(f32, f34);
                                                        matrix.postScale(f35, f35, f32 + 200.0f, f34 + 200.0f);
                                                        st4Var4.g.setLocalMatrix(matrix);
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
                                                st4 st4Var5 = D0.c;
                                                if (st4Var5 == null) {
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
                                                    st4Var5.b(paint);
                                                    f3 = f12;
                                                    z3 = z2;
                                                    f5 = measuredWidth;
                                                    z4 = z;
                                                    f6 = 0.0f;
                                                }
                                            }
                                            if (i != 1) {
                                                paint.setAlpha(ov7.d4);
                                            } else if (z4) {
                                                paint.setAlpha(ov7.d4);
                                            } else {
                                                paint.setAlpha((int) (255.0f * f7));
                                            }
                                            if (i == 1 && z4) {
                                                D0.n.rewind();
                                                f10 = f2;
                                                float f36 = f6;
                                                float f37 = f5;
                                                D0.n.addCircle(f5 - bm.M(18.0f), ds1.y(measuredHeight, f10, 2.0f, f10), go4.y(f37, f36, 1.1f, f7), Path.Direction.CW);
                                                canvas.save();
                                                canvas.clipPath(D0.n);
                                                measuredWidth = f37;
                                                j2 = j;
                                                f11 = 0.0f;
                                                canvas.drawRoundRect(f36, f10, measuredWidth, measuredHeight, bm.M(18.0f), bm.M(18.0f), paint);
                                                canvas.restore();
                                            } else {
                                                j2 = j;
                                                f10 = f2;
                                                measuredWidth = f5;
                                                f11 = 0.0f;
                                                canvas.drawRoundRect(f6, f10, measuredWidth, measuredHeight, bm.M(18.0f), bm.M(18.0f), paint);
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
                if (this.U == 0 && (xa7Var = MediaController.y().v0) != null) {
                    float f38 = -bm.O(f);
                    float U1 = bm.U1(f38, bm.O(f) + getMeasuredWidth(), xa7Var.b0);
                    float measuredHeight2 = getMeasuredHeight();
                    float O = measuredHeight2 - bm.O(2.0f);
                    int u0 = vxb.u0(vxb.Ql, this.q0);
                    Paint paint2 = this.Q0;
                    paint2.setColor(u0);
                    canvas.drawRoundRect(f38, O, U1, measuredHeight2, bm.O(f), bm.O(f), paint2);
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
        ng6 ng6Var = ng6.N;
        qo qoVar = this.u0;
        byte b = 6;
        if (ng6Var != null) {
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
                this.f.setInterpolator(f73.f);
                this.f.addListener(new kt4(this, b));
                this.f.start();
                return;
            }
            r(6);
            if (this.T) {
                setTopPadding(bm.N(getStyleHeight()));
                setVisibility(0);
            } else {
                if (z) {
                    setTopPadding(bm.N(getStyleHeight()));
                    n();
                } else {
                    AnimatorSet animatorSet3 = this.f;
                    if (animatorSet3 != null) {
                        animatorSet3.cancel();
                        this.f = null;
                    }
                    this.f = new AnimatorSet();
                    this.v0.d();
                    this.f.playTogether(ObjectAnimator.ofFloat(this, "topPadding", bm.N(getStyleHeight())));
                    this.f.setDuration(220L);
                    this.f.setInterpolator(f73.f);
                    this.f.addListener(new kt4(this, (byte) 7));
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
                    this.f.setInterpolator(f73.f);
                    this.f.addListener(new kt4(this, (byte) 5));
                    this.f.start();
                }
            } else if (z2 && this.U == -1) {
                this.T = false;
                setVisibility(8);
            }
        }
        ng6 ng6Var2 = ng6.N;
        if (ng6Var2 == null || this.U != 6) {
            return;
        }
        nt4 nt4Var = this.d;
        TLRPC.GroupCall groupCall = ng6Var2.s;
        nt4Var.setText(fi6.H(',', "LiveStoryTopPanelWatching", Math.max(1, groupCall != null ? groupCall.participants_count : 0)));
    }

    public final void f() {
        int i;
        TLRPC.User user;
        int i2;
        String format;
        r02 r02Var = this.n;
        if (r02Var == null || this.d == null) {
            return;
        }
        b();
        long a = r02Var.a();
        int currentAccount = this.h.getCurrentAccount();
        ArrayList arrayList = (ArrayList) zj6.f(currentAccount).c.f(a);
        byte b = 2;
        if (!this.r0) {
            zj6 f = zj6.f(currentAccount);
            ro6 ro6Var = f.H;
            if (ro6Var.h(a) < 0) {
                ro6Var.k(a, Boolean.TRUE);
                TLRPC.TL_messages_getRecentLocations tL_messages_getRecentLocations = new TLRPC.TL_messages_getRecentLocations();
                tL_messages_getRecentLocations.peer = f.getMessagesController().j1(a);
                tL_messages_getRecentLocations.limit = 100;
                f.getConnectionsManager().sendRequest(tL_messages_getRecentLocations, new qx2(f, a, b));
            }
            this.r0 = true;
        }
        if (arrayList != null) {
            long e = wkc.h(currentAccount).e();
            int currentTime = ConnectionsManager.getInstance(currentAccount).getCurrentTime();
            user = null;
            i2 = 0;
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                TLRPC.Message message = (TLRPC.Message) arrayList.get(i3);
                TLRPC.MessageMedia messageMedia = message.media;
                if (messageMedia != null && message.date + messageMedia.period > currentTime) {
                    long C1 = xa7.C1(message.from_id);
                    if (user == null && C1 != e) {
                        user = ij7.s1(currentAccount).X1(Long.valueOf(C1));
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
            String M0 = fi6.M0(2131748558, null);
            if (i2 == 0) {
                format = M0;
            } else {
                int i4 = i2 - 1;
                if (!zj6.f(currentAccount).i(a)) {
                    int i5 = i;
                    if (i4 != 0) {
                        String k = klc.k(user, true);
                        String G = fi6.G(i4, "AndOther", new Object[i5]);
                        Object[] objArr = new Object[3];
                        objArr[i5] = M0;
                        objArr[1] = k;
                        objArr[2] = G;
                        format = String.format("%1$s - %2$s %3$s", objArr);
                    } else {
                        String k2 = klc.k(user, true);
                        Object[] objArr2 = new Object[2];
                        objArr2[i5] = M0;
                        objArr2[1] = k2;
                        format = String.format("%1$s - %2$s", objArr2);
                    }
                } else if (i4 == 0) {
                    String M02 = fi6.M0(2131752143, null);
                    Object[] objArr3 = new Object[2];
                    objArr3[i] = M0;
                    objArr3[1] = M02;
                    format = String.format("%1$s - %2$s", objArr3);
                } else if (i4 != 1 || user == null) {
                    String M03 = fi6.M0(2131752143, null);
                    int i6 = i;
                    String G2 = fi6.G(i4, "AndOther", new Object[i6]);
                    Object[] objArr4 = new Object[3];
                    objArr4[i6] = M0;
                    objArr4[1] = M03;
                    objArr4[2] = G2;
                    format = String.format("%1$s - %2$s %3$s", objArr4);
                } else {
                    Object[] objArr5 = new Object[1];
                    objArr5[i] = klc.k(user, true);
                    String a0 = fi6.a0("SharingYouAndOtherName", null, 2131745002, objArr5);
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
                nt4 nt4Var = this.d;
                TextView textView = i7 == 0 ? nt4Var.getTextView() : nt4Var.getNextTextView();
                if (textView != null) {
                    textView.setEllipsize(TextUtils.TruncateAt.END);
                }
                i7++;
            }
            if (indexOf >= 0) {
                spannableStringBuilder.setSpan(new whc(bm.o(), vxb.u0(vxb.n7, this.q0)), indexOf, M0.length() + indexOf, 18);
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
        xa7 xa7Var = MediaController.y().v0;
        View fragmentView = this.h.getFragmentView();
        boolean z3 = (z || fragmentView == null || (fragmentView.getParent() != null && ((View) fragmentView.getParent()).getVisibility() == 0)) ? z : true;
        boolean z4 = this.T;
        qo qoVar = this.u0;
        if (xa7Var == null || xa7Var.f1() == 0 || xa7.N4(xa7Var.k)) {
            this.R = null;
            boolean z5 = (!this.a0 || VoIPService.getSharedInstance() == null || VoIPService.getSharedInstance().isHangingUp() || VoIPService.getSharedInstance().getCallState() == 15 || ah5.d()) ? false : true;
            boolean z6 = z5;
            z6 = z5;
            if (!j() && !z5) {
                r02 r02Var = this.n;
                z6 = z5;
                if (r02Var != null) {
                    z6 = z5;
                    if (!ah5.d()) {
                        ze2 groupCall = r02Var.getGroupCall();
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
            qoVar.d();
            AnimatorSet animatorSet2 = new AnimatorSet();
            this.f = animatorSet2;
            animatorSet2.playTogether(ObjectAnimator.ofFloat(this, "topPadding", 0.0f));
            this.f.setDuration(200L);
            rt4 rt4Var = this.p0;
            if (rt4Var != null) {
                ((noa) rt4Var).b(true);
            }
            this.f.addListener(new kt4(this, z2 ? 1 : 0));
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
            setTopPadding(bm.N(getStyleHeight()));
            rt4 rt4Var2 = this.p0;
            if (rt4Var2 != null) {
                ((noa) rt4Var2).b(true);
                ((noa) this.p0).b(false);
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
                rt4 rt4Var3 = this.p0;
                if (rt4Var3 != null) {
                    ((noa) rt4Var3).b(true);
                }
                this.f.playTogether(ObjectAnimator.ofFloat(this, "topPadding", bm.N(getStyleHeight())));
                this.f.setDuration(200L);
                this.f.addListener(new kt4(this, b));
                this.f.start();
            }
            this.T = true;
            setVisibility(0);
        }
        boolean G = MediaController.y().G();
        do8 do8Var = this.c;
        if (G) {
            do8Var.a(false, !z3);
            this.b.setContentDescription(fi6.M0(2131754925, null));
        } else {
            do8Var.a(true, !z3);
            this.b.setContentDescription(fi6.M0(2131754926, null));
        }
        if (this.R == xa7Var && i2 == 0) {
            return;
        }
        this.R = xa7Var;
        if (xa7.T4(xa7Var.k) || this.R.i4()) {
            this.W = false;
            t7 t7Var2 = this.G;
            if (t7Var2 != null) {
                t7Var2.setAlpha(1.0f);
                this.G.setEnabled(true);
            }
            this.d.setPadding(0, 0, bm.M(44.0f) + this.N, 0);
            spannableStringBuilder = new SpannableStringBuilder(go4.p(xa7Var.x1(true), " ", xa7Var.z1(true)));
            int i3 = 0;
            while (i3 < 2) {
                nt4 nt4Var = this.d;
                TextView textView = i3 == 0 ? nt4Var.getTextView() : nt4Var.getNextTextView();
                if (textView != null) {
                    textView.setEllipsize(TextUtils.TruncateAt.MIDDLE);
                }
                i3++;
            }
            q(false);
        } else {
            this.W = true;
            if (this.G != null) {
                double M0 = xa7Var.M0();
                t7 t7Var3 = this.G;
                if (M0 >= 600.0d) {
                    t7Var3.setAlpha(1.0f);
                    this.G.setEnabled(true);
                    this.d.setPadding(0, 0, bm.M(44.0f) + this.N, 0);
                    q(false);
                } else {
                    t7Var3.setAlpha(0.0f);
                    this.G.setEnabled(false);
                    this.d.setPadding(0, 0, this.N, 0);
                }
            } else {
                this.d.setPadding(0, 0, this.N, 0);
            }
            spannableStringBuilder = new SpannableStringBuilder(go4.p(xa7Var.x1(true), " - ", xa7Var.z1(true)));
            int i4 = 0;
            while (i4 < 2) {
                nt4 nt4Var2 = this.d;
                TextView textView2 = i4 == 0 ? nt4Var2.getTextView() : nt4Var2.getNextTextView();
                if (textView2 != null) {
                    textView2.setEllipsize(TextUtils.TruncateAt.END);
                }
                i4++;
            }
        }
        spannableStringBuilder.setSpan(new whc(bm.o(), vxb.u0(vxb.n7, this.q0)), 0, xa7Var.x1(true).length(), 18);
        this.d.b(spannableStringBuilder, !z3 && z4 && this.W);
    }

    public qc1 getCapsuleBlobDrawable() {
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
        int i = vxb.d5;
        rxb rxbVar = this.q0;
        t7 t7Var = new t7(context, null, 0, vxb.u0(i, rxbVar), false, this.q0);
        this.G = t7Var;
        if (t7Var.getIconView() != null) {
            xyb.s(this.G.getIconView(), i, rxbVar, PorterDuff.Mode.SRC_IN);
        }
        this.G.setAdditionalYOffset(bm.M(30.0f));
        this.G.setLongClickEnabled(false);
        this.G.setVisibility(8);
        this.G.setTag(null);
        this.G.setShowSubmenuByMove(false);
        this.G.setContentDescription(fi6.M0(2131754800, null));
        this.G.setDelegate(new gt4(this));
        t7 t7Var2 = this.G;
        lya lyaVar = new lya();
        this.H = lyaVar;
        t7Var2.setIcon(lyaVar);
        float[] fArr = {1.0f, 1.5f, 2.0f};
        x7 x7Var = new x7(getContext(), rxbVar);
        this.I = x7Var;
        x7Var.setRoundRadiusDp(6.0f);
        this.I.setDrawShadow(true);
        this.I.setOnValueChange(new la2(this, (byte) 29));
        r7 A = this.G.A(0, R.drawable.msg_speed_slow, fi6.M0(2131744826, null));
        r7[] r7VarArr = this.J;
        r7VarArr[0] = A;
        r7VarArr[1] = this.G.A(1, R.drawable.msg_speed_normal, fi6.M0(2131744827, null));
        r7VarArr[2] = this.G.A(2, R.drawable.msg_speed_medium, fi6.M0(2131744828, null));
        r7VarArr[3] = this.G.A(3, R.drawable.msg_speed_fast, fi6.M0(2131744830, null));
        byte b = 4;
        r7VarArr[4] = this.G.A(4, R.drawable.msg_speed_veryfast, fi6.M0(2131744824, null));
        r7VarArr[5] = this.G.A(5, R.drawable.msg_speed_superfast, fi6.M0(2131744825, null));
        if (bm.p >= 3.0f) {
            this.G.setPadding(0, 1, 0, 0);
        }
        this.G.setAdditionalXOffset(bm.M(8.0f));
        addView(this.G, x2f.d(36, 36.0f, 53, 0.0f, 0.0f, 36.0f, 0.0f));
        this.G.setOnClickListener(new eh3(this, fArr, (byte) 14));
        this.G.setOnLongClickListener(new yt(this, b));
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

    public final void k(yj6 yj6Var) {
        if (yj6Var != null) {
            org.telegram.ui.ActionBar.e eVar = this.h;
            if (eVar.getParentActivity() instanceof LaunchActivity) {
                LaunchActivity launchActivity = (LaunchActivity) eVar.getParentActivity();
                launchActivity.N0(yj6Var.h.K1);
                lj6 lj6Var = new lj6(2);
                lj6Var.H0(yj6Var.h);
                lj6Var.M0 = new m12((Object) yj6Var, xa7.B0(yj6Var.h.k), (byte) 6);
                launchActivity.t0(lj6Var);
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
            a0 = fi6.M0(2131753887, null);
            if (Math.abs(f - 2.0f) < 0.05f) {
                i = R.raw.speed_2to1;
            }
        } else if (z && i(f2, 1.5f) && i(f, 1.0f)) {
            a0 = fi6.a0("AudioSpeedCustom", null, 2131753889, lya.a(f2));
            i = R.raw.speed_1to15;
        } else if (z && i(f2, 2.0f) && i(f, 1.5f)) {
            a0 = fi6.M0(2131753888, null);
            i = R.raw.speed_15to2;
        } else {
            a0 = fi6.a0("AudioSpeedCustom", null, 2131753889, lya.a(f2));
        }
        m41.b0(this.h).Q(i, 36, a0).j();
    }

    public final void m() {
        f9d f9dVar = this.L0;
        if (f9dVar != null) {
            f9dVar.a();
            this.L0 = null;
        }
        for (int i = 0; i < 4; i++) {
            lv7[] lv7VarArr = this.K0;
            lv7 lv7Var = lv7VarArr[i];
            if (lv7Var != null) {
                lv7Var.a();
                lv7VarArr[i] = null;
            }
        }
    }

    public final void n() {
        tf1 tf1Var = this.O;
        if (tf1Var == null || tf1Var.g < 1.0f) {
            this.O0 = true;
        } else {
            this.O0 = false;
            bm.g3(new jt4(this, (byte) 0), 150L);
        }
    }

    public final void o(boolean z) {
        ze2 ze2Var;
        int i;
        TLRPC.User user;
        ValueAnimator valueAnimator;
        b();
        if (!z && (valueAnimator = this.b0.a.f) != null) {
            valueAnimator.cancel();
            this.b0.a.f = null;
        }
        rd0 rd0Var = this.b0.a;
        if (rd0Var.f != null) {
            rd0Var.g = true;
            return;
        }
        int i2 = this.U;
        int i3 = this.n0;
        r02 r02Var = this.n;
        if (i2 == 4) {
            if (r02Var != null) {
                ze2Var = r02Var.getGroupCall();
                i3 = this.h.getCurrentAccount();
            } else {
                ze2Var = null;
            }
            i = i3;
            user = null;
        } else if (VoIPService.getSharedInstance() != null) {
            ze2Var = VoIPService.getSharedInstance().groupCall;
            user = r02Var != null ? null : VoIPService.getSharedInstance().getUser();
            i = VoIPService.getSharedInstance().getAccount();
        } else {
            ze2Var = null;
            i = i3;
            user = null;
        }
        if (ze2Var != null) {
            ArrayList arrayList = ze2Var.e;
            int size = arrayList.size();
            for (int i4 = 0; i4 < 3; i4++) {
                sd0 sd0Var = this.b0;
                if (i4 < size) {
                    sd0Var.b(i4, i, (TLObject) arrayList.get(i4));
                } else {
                    sd0Var.b(i4, i, null);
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
        if (this.U != 4 || ze2Var == null) {
            return;
        }
        int min = ze2Var.b.rtmp_stream ? 0 : Math.min(3, ze2Var.e.size());
        int l = (min == 0 ? 10 : ds1.l(min, 1, 24, 52)) + 3;
        nt4 nt4Var = this.d;
        if (z) {
            int i7 = ((FrameLayout.LayoutParams) nt4Var.getLayoutParams()).leftMargin;
            if (bm.M(l) != i7) {
                float translationX = (this.d.getTranslationX() + i7) - bm.M(r2);
                this.d.setTranslationX(translationX);
                this.e.setTranslationX(translationX);
                ViewPropertyAnimator duration = this.d.animate().translationX(0.0f).setDuration(220L);
                f73 f73Var = f73.f;
                duration.setInterpolator(f73Var);
                this.e.animate().translationX(0.0f).setDuration(220L).setInterpolator(f73Var);
            }
        } else {
            nt4Var.animate().cancel();
            this.e.animate().cancel();
            this.d.setTranslationX(0.0f);
            this.e.setTranslationX(0.0f);
        }
        float f = l;
        this.d.setLayoutParams(x2f.d(-1, 20.0f, 51, f, 5.0f, ze2Var.k() ? 90 : 36, 0.0f));
        this.e.setLayoutParams(x2f.d(-1, 20.0f, 51, f, 25.0f, ze2Var.k() ? 90 : 36, 0.0f));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        m();
        if (this.o0) {
            f9d f9dVar = new f9d(ov7.e(), this);
            f9dVar.b(ov7.I4);
            f9dVar.b(ov7.K4);
            this.L0 = f9dVar;
            d(true);
        } else {
            for (int i = 0; i < 4; i++) {
                f9d f9dVar2 = new f9d(ov7.f(i), this);
                f9dVar2.b(ov7.h2);
                f9dVar2.b(ov7.i2);
                f9dVar2.b(ov7.j2);
                f9dVar2.b(ov7.x2);
                f9dVar2.b(ov7.D2);
                f9dVar2.b(ov7.x1);
                f9dVar2.b(ov7.H2);
                f9dVar2.b(ov7.g2);
                this.K0[i] = f9dVar2;
                GroupCallMessagesController.getInstance(i).subscribeToCallMessages(0L, this);
            }
            f9d f9dVar3 = new f9d(ov7.e(), this);
            f9dVar3.b(ov7.O4);
            f9dVar3.b(ov7.w2);
            f9dVar3.b(ov7.E2);
            f9dVar3.b(ov7.T4);
            f9dVar3.b(ov7.S4);
            f9dVar3.b(ov7.G2);
            this.L0 = f9dVar3;
            if (ng6.N != null) {
                e(true);
            } else if (VoIPService.getSharedInstance() == null || VoIPService.getSharedInstance().isHangingUp() || VoIPService.getSharedInstance().getCallState() == 15 || ah5.d()) {
                r02 r02Var = this.n;
                if (r02Var != null && this.h.getSendMessagesHelper().A(r02Var.a()) != null && !j()) {
                    c(true);
                } else if (r02Var == null || r02Var.getGroupCall() == null || !r02Var.getGroupCall().A() || ah5.d() || j()) {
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
            ArrayList arrayList = vxb.D0().l;
            if (!arrayList.contains(this)) {
                arrayList.add(this);
            }
            qc1 qc1Var = this.a;
            if (!qc1Var.u) {
                qc1Var.u = true;
                qc1Var.t = SystemClock.elapsedRealtime();
                tj2.d().a(60, qc1Var.F);
            }
            if (VoIPService.getSharedInstance() != null) {
                VoIPService.getSharedInstance().registerStateListener(this);
            }
            boolean z = VoIPService.getSharedInstance() != null && VoIPService.getSharedInstance().isMicMute();
            if (this.P != z && this.y != null) {
                this.P = z;
                this.E.L(z ? 15 : 29);
                ab9 ab9Var = this.E;
                ab9Var.J(ab9Var.f - 1, false, true);
                this.y.invalidate();
            }
        } else if (i2 == 4 && !this.l0) {
            this.l0 = true;
            this.m0.run();
        }
        if (this.T && this.S == 0.0f) {
            setTopPadding(bm.N(getStyleHeight()));
        }
        this.M0 = 0.0f;
        this.N0 = 0.0f;
    }

    @Override // org.telegram.messenger.voip.VoIPService.StateListener
    public final void onAudioSettingsChanged() {
        boolean z = VoIPService.getSharedInstance() != null && VoIPService.getSharedInstance().isMicMute();
        boolean z2 = this.P;
        qc1 qc1Var = this.a;
        if (z2 != z) {
            this.P = z;
            this.E.L(z ? 15 : 29);
            ab9 ab9Var = this.E;
            ab9Var.J(ab9Var.f - 1, false, true);
            this.y.invalidate();
            vxb.D0().c(this.T);
            qc1Var.h(this.T);
        }
        if (this.P) {
            this.N0 = 0.0f;
            vxb.D0().a(0.0f);
            qc1Var.f(0.0f);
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
            bm.r(this.m0);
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
            q D0 = vxb.D0();
            ArrayList arrayList = D0.l;
            arrayList.remove(this);
            if (arrayList.isEmpty()) {
                D0.d = D0.b;
                D0.b = null;
                D0.c = null;
            }
            qc1 qc1Var = this.a;
            if (qc1Var.u) {
                qc1Var.u = false;
                tj2.d().g(qc1Var.F);
            }
        }
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().unregisterStateListener(this);
        }
        this.P0 = false;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, bm.N(getStyleHeight()));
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
                this.U0.h(new qt4(this.s, groupCallMessage), true);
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
        ze2 ze2Var;
        b();
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            int i = this.U;
            if (i == 1 || i == 3) {
                int callState = sharedInstance.getCallState();
                if (!sharedInstance.isSwitchingStream() && (callState == 1 || callState == 2 || callState == 6 || callState == 5)) {
                    this.d.b(fi6.M0(2131742946, null), false);
                    return;
                }
                if (sharedInstance.isConference() && (ze2Var = sharedInstance.groupCall) != null) {
                    if (ze2Var.e.size() <= 1) {
                        this.d.b(fi6.M0(2131751782, null), false);
                        return;
                    }
                    StringBuilder sb = new StringBuilder();
                    for (int i2 = 0; i2 < Math.min(3, sharedInstance.groupCall.e.size()); i2++) {
                        if (i2 > 0) {
                            sb.append(", ");
                        }
                        sb.append(ri3.r(sharedInstance.getAccount(), ri3.n(((TLRPC.GroupCallParticipant) sharedInstance.groupCall.e.get(i2)).peer)));
                    }
                    if (sharedInstance.groupCall.e.size() > 3) {
                        sb.append(" ");
                        sb.append(fi6.G(sharedInstance.groupCall.e.size() - 3, "AndOther", new Object[0]));
                    }
                    this.d.b(sb.toString(), false);
                    return;
                }
                TLRPC.Chat chat = sharedInstance.getChat();
                r02 r02Var = this.n;
                if (chat == null) {
                    if (sharedInstance.getUser() != null) {
                        TLRPC.User user = sharedInstance.getUser();
                        if (r02Var == null || r02Var.h() == null || r02Var.h().id != user.id) {
                            this.d.setText(by2.m(0, user.first_name, user.last_name));
                            return;
                        } else {
                            this.d.setText(fi6.M0(2131745685, null));
                            return;
                        }
                    }
                    return;
                }
                if (!TextUtils.isEmpty(sharedInstance.groupCall.b.title)) {
                    this.d.b(sharedInstance.groupCall.b.title, false);
                    return;
                }
                if (r02Var == null || r02Var.f() == null || r02Var.f().id != sharedInstance.getChat().id) {
                    this.d.b(sharedInstance.getChat().title, false);
                    return;
                }
                TLRPC.Chat f = r02Var.f();
                if (VoIPService.hasRtmpStream()) {
                    this.d.b(fi6.M0(2131743002, null), false);
                    return;
                }
                boolean W = bf2.W(f);
                nt4 nt4Var = this.d;
                if (W) {
                    nt4Var.b(fi6.M0(2131743002, null), false);
                } else {
                    nt4Var.b(fi6.M0(2131742861, null), false);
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
            r7[] r7VarArr = this.J;
            if (i >= r7VarArr.length) {
                this.I.e(z, z2);
                return;
            }
            rxb rxbVar = this.q0;
            if (z3 || Math.abs(z2 - W0[i]) >= 0.05f) {
                r7 r7Var = r7VarArr[i];
                int i2 = vxb.y8;
                r7Var.a(vxb.u0(i2, rxbVar), vxb.u0(i2, rxbVar));
            } else {
                r7 r7Var2 = r7VarArr[i];
                int i3 = vxb.zi;
                r7Var2.a(vxb.u0(i3, rxbVar), vxb.u0(i3, rxbVar));
            }
            i++;
        }
    }

    public final void r(int i) {
        nt4 nt4Var;
        nt4 nt4Var2;
        nt4 nt4Var3;
        nt4 nt4Var4;
        if (this.U == i) {
            return;
        }
        b();
        int i2 = this.U;
        qc1 qc1Var = this.a;
        int i3 = 0;
        if (i2 == 3 || i2 == 1) {
            q D0 = vxb.D0();
            ArrayList arrayList = D0.l;
            arrayList.remove(this);
            if (arrayList.isEmpty()) {
                D0.d = D0.b;
                D0.b = null;
                D0.c = null;
            }
            if (qc1Var.u) {
                qc1Var.u = false;
                tj2.d().g(qc1Var.F);
            }
            if (VoIPService.getSharedInstance() != null) {
                VoIPService.getSharedInstance().unregisterStateListener(this);
            }
            tj9 tj9Var = this.U0;
            if (tj9Var != null) {
                tj9Var.h(null, true);
            }
        }
        this.U = i;
        this.r.setWillNotDraw(i != 4);
        if (i != 4) {
            this.h0 = false;
        }
        sd0 sd0Var = this.b0;
        if (sd0Var != null) {
            sd0Var.setStyle(this.U);
            this.b0.setLayoutParams(x2f.e(ov7.s1, getStyleHeight(), 51));
        }
        this.r.setLayoutParams(x2f.d(-1, getStyleHeight(), 51, 0.0f, 0.0f, 0.0f, 0.0f));
        float f = this.S;
        if (f > 0.0f && f != bm.N(getStyleHeight())) {
            setTopPadding(bm.N(getStyleHeight()));
        }
        rxb rxbVar = this.q0;
        if (i != 6) {
            if (i == 5) {
                this.w.setBackground(vxb.K0(false));
                this.r.setBackgroundColor(0);
                this.r.setTag(Integer.valueOf(vxb.p7));
                int i4 = 0;
                while (true) {
                    nt4Var4 = this.d;
                    if (i4 >= 2) {
                        break;
                    }
                    TextView textView = i4 == 0 ? nt4Var4.getTextView() : nt4Var4.getNextTextView();
                    if (textView != null) {
                        textView.setGravity(19);
                        xyb.X(textView, vxb.o7, rxbVar);
                        textView.setTypeface(Typeface.DEFAULT);
                        textView.setTextSize(1, 15.0f);
                    }
                    i4++;
                }
                nt4Var4.setTag(Integer.valueOf(vxb.o7));
                this.e.setVisibility(8);
                this.M.setVisibility(8);
                this.F.setVisibility(8);
                this.b.setVisibility(8);
                this.y.setVisibility(8);
                this.b0.setVisibility(8);
                this.x.setVisibility(0);
                this.x.d();
                this.F.setContentDescription(fi6.M0(2131754896, null));
                t7 t7Var = this.G;
                if (t7Var != null) {
                    t7Var.setVisibility(8);
                    this.G.setTag(null);
                }
                this.d.setLayoutParams(x2f.d(-1, 36.0f, 51, 35.0f, 0.0f, 36.0f, 0.0f));
                return;
            }
            if (i == 0 || i == 2) {
                this.w.setBackground(vxb.K0(false));
                this.r.setBackgroundColor(0);
                this.r.setTag(Integer.valueOf(vxb.p7));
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
                    nt4Var = this.d;
                    if (i5 >= 2) {
                        break;
                    }
                    TextView textView2 = i5 == 0 ? nt4Var.getTextView() : nt4Var.getNextTextView();
                    if (textView2 != null) {
                        textView2.setGravity(19);
                        xyb.X(textView2, vxb.o7, rxbVar);
                        textView2.setTypeface(Typeface.DEFAULT);
                        textView2.setTextSize(1, 15.0f);
                    }
                    i5++;
                }
                nt4Var.setTag(Integer.valueOf(vxb.o7));
                ImageView imageView = this.b;
                if (i == 6) {
                    imageView.setLayoutParams(x2f.d(36, 36.0f, 51, 8.0f, 0.0f, 0.0f, 0.0f));
                    this.d.setLayoutParams(x2f.d(-1, 36.0f, 51, 51.0f, 0.0f, 36.0f, 0.0f));
                    this.F.setVisibility(8);
                    return;
                } else {
                    if (i != 0) {
                        imageView.setLayoutParams(x2f.d(36, 36.0f, 51, 8.0f, 0.0f, 0.0f, 0.0f));
                        this.d.setLayoutParams(x2f.d(-1, 36.0f, 51, 51.0f, 0.0f, 36.0f, 0.0f));
                        this.F.setContentDescription(fi6.M0(2131754750, null));
                        return;
                    }
                    imageView.setLayoutParams(x2f.d(36, 36.0f, 51, 3.0f, 0.0f, 0.0f, 0.0f));
                    this.d.setLayoutParams(x2f.d(-1, 36.0f, 51, 37.0f, 0.0f, 36.0f, 0.0f));
                    h();
                    t7 t7Var2 = this.G;
                    if (t7Var2 != null) {
                        t7Var2.setVisibility(0);
                        this.G.setTag(1);
                    }
                    this.F.setContentDescription(fi6.M0(2131754896, null));
                    return;
                }
            }
            if (i == 4) {
                this.w.setBackground(vxb.K0(false));
                this.r.setBackgroundColor(0);
                this.r.setTag(Integer.valueOf(vxb.p7));
                this.y.setVisibility(8);
                this.e.setVisibility(0);
                int i6 = 0;
                while (true) {
                    nt4Var3 = this.d;
                    if (i6 >= 2) {
                        break;
                    }
                    TextView textView3 = i6 == 0 ? nt4Var3.getTextView() : nt4Var3.getNextTextView();
                    if (textView3 != null) {
                        textView3.setGravity(51);
                        xyb.X(textView3, vxb.n7, rxbVar);
                        textView3.setTypeface(bm.o());
                        textView3.setTextSize(1, 15.0f);
                    }
                    i6++;
                }
                nt4Var3.setTag(Integer.valueOf(vxb.n7));
                this.d.setPadding(0, 0, this.N, 0);
                this.x.setVisibility(8);
                this.x.i();
                r02 r02Var = this.n;
                this.b0.setVisibility(!((r02Var == null || r02Var.getGroupCall() == null || r02Var.getGroupCall().b == null || !r02Var.getGroupCall().b.rtmp_stream) ? false : true) ? 0 : 8);
                if (this.b0.getVisibility() != 8) {
                    o(false);
                } else {
                    this.d.setTranslationX(-bm.M(36.0f));
                    this.e.setTranslationX(-bm.M(36.0f));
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
                ab9 ab9Var = this.E;
                ab9Var.J(ab9Var.f - 1, false, true);
                this.y.invalidate();
                this.r.setBackground(null);
                this.r.setBackgroundColor(0);
                this.x.setVisibility(8);
                this.x.i();
                ArrayList arrayList2 = vxb.D0().l;
                if (!arrayList2.contains(this)) {
                    arrayList2.add(this);
                }
                if (!qc1Var.u) {
                    qc1Var.u = true;
                    qc1Var.t = SystemClock.elapsedRealtime();
                    tj2.d().a(60, qc1Var.F);
                }
                invalidate();
                int i7 = 0;
                while (true) {
                    nt4Var2 = this.d;
                    if (i7 >= 2) {
                        break;
                    }
                    TextView textView4 = i7 == 0 ? nt4Var2.getTextView() : nt4Var2.getNextTextView();
                    if (textView4 != null) {
                        textView4.setGravity(19);
                        xyb.X(textView4, vxb.u7, rxbVar);
                        textView4.setTypeface(bm.o());
                        textView4.setTextSize(1, 14.0f);
                    }
                    i7++;
                }
                nt4Var2.setTag(Integer.valueOf(vxb.u7));
                this.F.setVisibility(8);
                this.b.setVisibility(8);
                this.e.setVisibility(8);
                this.M.setVisibility(8);
                this.d.setLayoutParams(x2f.d(-2, -2.0f, 17, 0.0f, 0.0f, 0.0f, 0.0f));
                this.d.setPadding(bm.M(88.0f), 0, bm.M(88.0f) + this.N, 0);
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
        this.w.setBackground(vxb.K0(false));
        this.r.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{vxb.u0(vxb.Wk, rxbVar), vxb.u0(vxb.Xk, rxbVar)}));
        this.r.setTag(null);
        this.e.setVisibility(8);
        this.M.setVisibility(8);
        this.F.setVisibility(8);
        this.b.setVisibility(8);
        this.y.setVisibility(8);
        this.x.setVisibility(8);
        this.x.i();
        this.b0.setVisibility(8);
        this.d.setTag(Integer.valueOf(vxb.u7));
        while (true) {
            nt4 nt4Var5 = this.d;
            if (i3 >= 2) {
                nt4Var5.setLayoutParams(x2f.d(-2, -2.0f, 17, 0.0f, -1.0f, 0.0f, 0.0f));
                return;
            }
            TextView textView5 = i3 == 0 ? nt4Var5.getTextView() : nt4Var5.getNextTextView();
            if (textView5 != null) {
                textView5.setGravity(19);
                xyb.X(textView5, vxb.u7, rxbVar);
                textView5.setTypeface(bm.o());
                textView5.setTextSize(1, 15.0f);
            }
            i3++;
        }
    }

    public void setDelegate(rt4 rt4Var) {
        this.p0 = rt4Var;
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
        db9 db9Var = this.x;
        if (db9Var != null) {
            db9Var.setTranslationX(f);
        }
        nt4 nt4Var = this.d;
        if (nt4Var != null) {
            nt4Var.setTranslationX(f);
        }
        nt4 nt4Var2 = this.e;
        if (nt4Var2 != null) {
            nt4Var2.setTranslationX(f);
        }
        sd0 sd0Var = this.b0;
        if (sd0Var != null) {
            sd0Var.setTranslationX(f);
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

    @Override // oxb
    public final void updateColors() {
        whc[] whcVarArr;
        qc1 qc1Var = this.a;
        int i = qc1Var.A;
        if (i >= 0) {
            qc1Var.E = 1.0f;
            qc1Var.a(qc1.e(i));
        }
        int i2 = !i(MediaController.y().z(this.W), 1.0f) ? vxb.zi : vxb.r7;
        rxb rxbVar = this.q0;
        int u0 = vxb.u0(i2, rxbVar);
        lya lyaVar = this.H;
        if (lyaVar != null) {
            lyaVar.a.u(u0);
            Paint paint = lyaVar.b;
            if (paint != null) {
                paint.setColor(u0);
            }
        }
        t7 t7Var = this.G;
        if (t7Var != null) {
            Drawable background = t7Var.getBackground();
            if (background == null || background != this.E0) {
                t7 t7Var2 = this.G;
                tv9 c0 = vxb.c0(436207615 & u0, 1, bm.M(14.0f));
                this.E0 = c0;
                t7Var2.setBackground(c0);
                this.J0 = u0;
            } else if (u0 != this.J0) {
                this.J0 = u0;
                vxb.F1(background, u0 & 436207615, true);
            }
        }
        if (this.b != null) {
            int u02 = vxb.u0(vxb.q7, rxbVar);
            if (this.F0 == null || u02 != this.H0) {
                ImageView imageView = this.b;
                this.H0 = u02;
                PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(u02, PorterDuff.Mode.MULTIPLY);
                this.F0 = porterDuffColorFilter;
                imageView.setColorFilter(porterDuffColorFilter);
            }
        }
        if (this.F != null) {
            int u03 = vxb.u0(vxb.r7, rxbVar);
            if (this.G0 == null || u03 != this.I0) {
                ImageView imageView2 = this.F;
                this.I0 = u03;
                PorterDuffColorFilter porterDuffColorFilter2 = new PorterDuffColorFilter(u03, PorterDuff.Mode.MULTIPLY);
                this.G0 = porterDuffColorFilter2;
                imageView2.setColorFilter(porterDuffColorFilter2);
            }
        }
        if (this.e != null) {
            int i3 = 0;
            while (i3 < 2) {
                nt4 nt4Var = this.e;
                TextView textView = i3 == 0 ? nt4Var.getTextView() : nt4Var.getNextTextView();
                if (textView != null) {
                    textView.setTextColor(vxb.u0(vxb.r7, rxbVar));
                }
                i3++;
            }
        }
        nt4 nt4Var2 = this.d;
        if (nt4Var2 != null) {
            Object tag = nt4Var2.getTag();
            if (tag instanceof Integer) {
                int intValue = ((Integer) tag).intValue();
                int i4 = 0;
                while (i4 < 2) {
                    nt4 nt4Var3 = this.d;
                    TextView textView2 = i4 == 0 ? nt4Var3.getTextView() : nt4Var3.getNextTextView();
                    if (textView2 != null) {
                        textView2.setTextColor(vxb.u0(intValue, rxbVar));
                        CharSequence text = textView2.getText();
                        if ((text instanceof Spanned) && (whcVarArr = (whc[]) ((Spanned) text).getSpans(0, text.length(), whc.class)) != null) {
                            for (whc whcVar : whcVarArr) {
                                whcVar.b = vxb.u0(vxb.n7, rxbVar);
                            }
                        }
                    }
                    i4++;
                }
            }
        }
    }

    @Override // oxb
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

    public FragmentContextView(Context context, nm3 nm3Var, boolean z) {
        this(context, nm3Var, null, z, null);
    }
}

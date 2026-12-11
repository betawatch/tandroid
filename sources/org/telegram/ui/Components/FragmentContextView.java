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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public class FragmentContextView extends FrameLayout implements nu7, VoIPService.StateListener, GroupCallMessagesController.CallMessageListener, bwb {
    public static final float[] W0 = {0.5f, 1.0f, 1.2f, 1.5f, 1.7f, 2.0f};
    public boolean A0;
    public xl5 B0;
    public ViewGroup C0;
    public long D0;
    public z99 E;
    public pg0 E0;
    public ImageView F;
    public PorterDuffColorFilter F0;
    public t7 G;
    public PorterDuffColorFilter G0;
    public cxa H;
    public int H0;
    public x7 I;
    public int I0;
    public final r7[] J;
    public int J0;
    public FrameLayout K;
    public final ou7[] K0;
    public ImageView L;
    public k7d L0;
    public ny0 M;
    public float M0;
    public int N;
    public float N0;
    public pf1 O;
    public boolean O0;
    public boolean P;
    public boolean P0;
    public int Q;
    public final Paint Q0;
    public ca7 R;
    public boolean R0;
    public float S;
    public int S0;
    public boolean T;
    public float T0;
    public int U;
    public final ri9 U0;
    public String V;
    public int V0;
    public boolean W;
    public final nc1 a;
    public boolean a0;
    public ImageView b;
    public rd0 b0;
    public dn8 c;
    public Paint c0;
    public at4 d;
    public LinearGradient d0;
    public at4 e;
    public Matrix e0;
    public AnimatorSet f;
    public int f0;
    public TextPaint g0;
    public final org.telegram.ui.ActionBar.e h;
    public boolean h0;
    public boolean i0;
    public final ho j0;
    public e61 k0;
    public boolean l0;
    public final ys4 m0;
    public final r02 n;
    public final int n0;
    public final boolean o0;
    public et4 p0;
    public final ewb q0;
    public zs4 r;
    public boolean r0;
    public b6 s;
    public int s0;
    public final ow3 t0;
    public final po u0;
    public final po v0;
    public View w;
    public boolean w0;
    public ca9 x;
    public boolean x0;
    public ct4 y;
    public boolean y0;
    public boolean z0;

    /* JADX WARN: Multi-variable type inference failed */
    public FragmentContextView(Context context, org.telegram.ui.ActionBar.e eVar, FrameLayout frameLayout, boolean z, ewb ewbVar) {
        super(context);
        this.a = new nc1();
        this.J = new r7[6];
        this.Q = -1;
        this.U = -1;
        this.a0 = true;
        this.j0 = new ho(false, true, true);
        this.m0 = new ys4(this);
        this.n0 = djc.t0;
        this.s0 = -1;
        this.t0 = new ow3(this, (byte) 9);
        this.u0 = new po((int[]) null);
        this.v0 = new po(new int[]{ru7.C});
        this.K0 = new ou7[4];
        this.Q0 = new Paint(1);
        this.S0 = 0;
        this.U0 = new ri9(new ts4(this), r63.h, 450L);
        this.V0 = 0;
        this.q0 = ewbVar;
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
        ewb ewbVar = this.q0;
        return i == 4 ? jwb.w0(jwb.t7, ewbVar) : (i == 1 || i == 3) ? jwb.w0(jwb.A7, ewbVar) : jwb.w0(jwb.u7, ewbVar);
    }

    public static boolean i(float f, float f2) {
        return Math.abs(f - f2) < 0.05f;
    }

    public static boolean j() {
        ca7 ca7Var = MediaController.y().v0;
        return ca7Var != null && ca7.R4(ca7Var.k);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0127  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(boolean z) {
        boolean z2;
        boolean z3;
        te2 groupCall;
        te2 te2Var;
        int i;
        int i2;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (this.T && this.U == 5 && (sharedInstance == null || sharedInstance.isHangingUp())) {
            return;
        }
        org.telegram.ui.ActionBar.e eVar = this.h;
        View fragmentView = eVar.getFragmentView();
        boolean z4 = (z || fragmentView == null || (fragmentView.getParent() != null && ((View) fragmentView.getParent()).getVisibility() == 0)) ? z : true;
        boolean d = fg5.d();
        r02 r02Var = this.n;
        if (d) {
            z2 = false;
        } else {
            z2 = (xe5.p5 || !this.a0 || sharedInstance == null || sharedInstance.isHangingUp()) ? false : true;
            if (sharedInstance != null && (te2Var = sharedInstance.groupCall) != null && (te2Var.b instanceof TLRPC.TL_groupCallDiscarded)) {
                z2 = false;
            }
            if (j() || xe5.p5 || !this.a0 || z2 || r02Var == null || (groupCall = r02Var.getGroupCall()) == null || !groupCall.A()) {
                z3 = false;
                po poVar = this.u0;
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
                            poVar.d();
                            AnimatorSet animatorSet2 = new AnimatorSet();
                            this.f = animatorSet2;
                            animatorSet2.playTogether(ObjectAnimator.ofFloat(this, "topPadding", 0.0f));
                            this.f.setDuration(220L);
                            this.f.setInterpolator(r63.f);
                            this.f.addListener(new xs4(this, b));
                            this.f.start();
                        }
                    } else if (z5 && ((i = this.U) == -1 || i == 4 || i == 3 || i == 1)) {
                        this.T = false;
                        setVisibility(8);
                    }
                    if (!z4 || r02Var == null || !r02Var.L() || fg5.d()) {
                        return;
                    }
                    ku2.u(null, 2131748882, m41.b0(eVar), R.raw.linkbroken, 36);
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
                    poVar.d();
                    AnimatorSet animatorSet4 = new AnimatorSet();
                    this.f = animatorSet4;
                    animatorSet4.playTogether(ObjectAnimator.ofFloat(this, "topPadding", 0.0f));
                    this.f.setDuration(220L);
                    this.f.setInterpolator(r63.f);
                    this.f.addListener(new xs4(this, (byte) 9));
                    this.f.start();
                    return;
                }
                if (z3) {
                    boolean z6 = i4 == 4 && this.T;
                    r(4);
                    te2 groupCall2 = r02Var.getGroupCall();
                    TLRPC.Chat f = r02Var.f();
                    if (groupCall2.k()) {
                        if (this.c0 == null) {
                            TextPaint textPaint = new TextPaint(1);
                            this.g0 = textPaint;
                            textPaint.setColor(-1);
                            this.g0.setTextSize(am.M(14.0f));
                            this.g0.setTypeface(am.o());
                            Paint paint = new Paint(1);
                            this.c0 = paint;
                            paint.setColor(-1);
                            this.e0 = new Matrix();
                        }
                        this.h0 = true;
                        jh6.M0(2131743011, null);
                        TLRPC.GroupCall groupCall3 = groupCall2.b;
                        this.i0 = groupCall3 != null && groupCall3.schedule_start_subscribed;
                        this.M.setVisibility(8);
                        if (TextUtils.isEmpty(groupCall2.b.title)) {
                            boolean W = ve2.W(f);
                            at4 at4Var = this.d;
                            if (W) {
                                at4Var.b(jh6.M0(2131743032, null), false);
                            } else {
                                at4Var.b(jh6.M0(2131742911, null), false);
                            }
                        } else {
                            this.d.b(groupCall2.b.title, false);
                        }
                        this.e.b(jh6.W(4, groupCall2.b.schedule_date, true), false);
                        if (!this.l0) {
                            this.l0 = true;
                            this.m0.run();
                        }
                    } else {
                        this.h0 = false;
                        this.M.setVisibility(0);
                        this.M.setText(jh6.M0(2131743013, null));
                        if (!TextUtils.isEmpty(groupCall2.b.title)) {
                            this.d.b(groupCall2.b.title, false);
                        } else if (groupCall2.b.rtmp_stream) {
                            this.d.b(jh6.M0(2131743018, null), false);
                        } else {
                            boolean W2 = ve2.W(f);
                            at4 at4Var2 = this.d;
                            if (W2) {
                                at4Var2.b(jh6.M0(2131743018, null), false);
                            } else {
                                at4Var2.b(jh6.M0(2131742877, null), false);
                            }
                        }
                        TLRPC.GroupCall groupCall4 = groupCall2.b;
                        int i5 = groupCall4.participants_count;
                        at4 at4Var3 = this.e;
                        boolean z7 = groupCall4.rtmp_stream;
                        if (i5 == 0) {
                            at4Var3.b(jh6.M0(z7 ? 2131743106 : 2131748341, null), false);
                        } else {
                            at4Var3.b(jh6.G(i5, z7 ? "ViewersWatching" : "Participants", new Object[0]), false);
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
                    setTopPadding(am.N(getStyleHeight()));
                    n();
                } else {
                    AnimatorSet animatorSet5 = this.f;
                    if (animatorSet5 != null) {
                        animatorSet5.cancel();
                        this.f = null;
                    }
                    this.f = new AnimatorSet();
                    this.v0.d();
                    this.f.playTogether(ObjectAnimator.ofFloat(this, "topPadding", am.N(getStyleHeight())));
                    this.f.setDuration(220L);
                    this.f.setInterpolator(r63.f);
                    this.f.addListener(new xs4(this, (byte) 10));
                    this.f.start();
                }
                this.T = true;
                setVisibility(0);
                return;
            }
            z2 = true;
        }
        z3 = z2;
        po poVar2 = this.u0;
        byte b2 = 8;
        if (z2) {
        }
    }

    public final void b() {
        if (this.r != null) {
            return;
        }
        Context context = getContext();
        zs4 zs4Var = new zs4(this, context);
        this.r = zs4Var;
        this.k0 = new e61(zs4Var);
        int i = am.q.x;
        ho hoVar = this.j0;
        hoVar.N = i;
        hoVar.B = 0.4f;
        hoVar.setCallback(zs4Var);
        hoVar.u(-1);
        hoVar.w(am.M(14.0f));
        hoVar.x(am.o());
        addView(this.r, b1f.d(-1, 36.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        View view = new View(context);
        this.w = view;
        this.r.addView(view, b1f.c(-1.0f, -1));
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        ImageView imageView2 = this.b;
        int i2 = jwb.w7;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        ewb ewbVar = this.q0;
        hxb.s(imageView2, i2, ewbVar, mode);
        ImageView imageView3 = this.b;
        dn8 dn8Var = new dn8(16);
        this.c = dn8Var;
        imageView3.setImageDrawable(dn8Var);
        final byte b = 1;
        this.b.setBackground(jwb.f0(jwb.w0(i2, ewbVar) & 436207615, 1, am.M(14.0f)));
        addView(this.b, b1f.e(36, 36, 51));
        final byte b2 = 2;
        this.b.setOnClickListener(new View.OnClickListener(this) { // from class: us4
            public final /* synthetic */ FragmentContextView b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                te2 groupCall;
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
                        ewb ewbVar2 = fragmentContextView.q0;
                        e eVar = fragmentContextView.h;
                        if (fragmentContextView.U == 2) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ewbVar2, eVar.getParentActivity());
                            String M0 = jh6.M0(2131744411, null);
                            ce ceVar = alertDialog$Builder.a;
                            ceVar.S = M0;
                            if (eVar instanceof am3) {
                                ceVar.U = jh6.M0(2131744413, null);
                            } else {
                                TLRPC.Chat f = r02Var.f();
                                TLRPC.User i4 = r02Var.i();
                                if (f != null) {
                                    ceVar.U = am.V2(jh6.a0("StopLiveLocationAlertToGroupText", null, 2131744412, f.title));
                                } else if (i4 != null) {
                                    ceVar.U = am.V2(jh6.a0("StopLiveLocationAlertToUserText", null, 2131744410, rjc.k(i4, true)));
                                } else {
                                    ceVar.U = jh6.M0(2131754105, null);
                                }
                            }
                            alertDialog$Builder.j(jh6.M0(2131744417, null), new ts4(fragmentContextView));
                            alertDialog$Builder.g(jh6.M0(2131752564, null), null);
                            alertDialog$Builder.o();
                            TextView textView = (TextView) ceVar.d(-1);
                            if (textView != null) {
                                hxb.X(textView, jwb.q7, ewbVar2);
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
                        ewb ewbVar3 = fragmentContextView.q0;
                        e eVar2 = fragmentContextView.h;
                        int i5 = fragmentContextView.U;
                        if (i5 == 6) {
                            rf6 rf6Var = rf6.N;
                            if (rf6Var != null) {
                                long j2 = rf6Var.b;
                                int i6 = rf6Var.e;
                                if (i6 != djc.t0) {
                                    LaunchActivity launchActivity = LaunchActivity.I1;
                                    if (launchActivity != null) {
                                        launchActivity.N0(i6);
                                    }
                                }
                                e S = LaunchActivity.S();
                                if (S != null && (t = li7.s1(i6).O1().t(rf6Var.c, j2)) != null) {
                                    t.dialogId = j2;
                                    S.getOrCreateStoryViewer(i6).E(i6, fragmentContextView.getContext(), t, null);
                                    break;
                                }
                            }
                        } else if (i5 == 0) {
                            ca7 ca7Var = MediaController.y().v0;
                            if (eVar2 != null && ca7Var != null) {
                                if (ca7Var.J3()) {
                                    Activity X = am.X(fragmentContextView.getContext());
                                    if (X instanceof LaunchActivity) {
                                        new p30(X, ewbVar3).show();
                                        break;
                                    } else if (am.F1(LaunchActivity.I1)) {
                                        new p30(LaunchActivity.I1, ewbVar3).show();
                                        break;
                                    }
                                } else if (ca7.B0(ca7Var.k) == (r02Var2 != null ? r02Var2.a() : 0L)) {
                                    fragmentContextView.n.k(ca7Var.f1(), 0, false, 0, true, 0);
                                    break;
                                } else {
                                    long B0 = ca7.B0(ca7Var.k);
                                    Bundle bundle = new Bundle();
                                    if (fi3.B(B0)) {
                                        bundle.putInt("enc_id", (int) (B0 & 4294967295L));
                                    } else if (fi3.D(B0)) {
                                        bundle.putLong("user_id", B0);
                                    } else {
                                        bundle.putLong("chat_id", -B0);
                                    }
                                    bundle.putInt("message_id", ca7Var.f1());
                                    eVar2.presentFragment(new hw1(bundle), eVar2 instanceof hw1);
                                    break;
                                }
                            }
                        } else if (i5 == 1) {
                            fragmentContextView.getContext().startActivity(new Intent(fragmentContextView.getContext(), (Class<?>) LaunchActivity.class).setAction("voip"));
                            break;
                        } else if (i5 == 2) {
                            int i7 = djc.t0;
                            if (r02Var2 != null) {
                                j = r02Var2.a();
                                i3 = eVar2.getCurrentAccount();
                            } else {
                                if (dj6.g() == 1) {
                                    for (int i8 = 0; i8 < 4; i8++) {
                                        if (!dj6.f(i8).J.isEmpty()) {
                                            cj6 cj6Var = (cj6) dj6.f(i8).J.get(0);
                                            j = cj6Var.a;
                                            i3 = cj6Var.h.K1;
                                        }
                                    }
                                }
                                i3 = i7;
                                j = 0;
                            }
                            if (j != 0) {
                                fragmentContextView.k(dj6.f(i3).h(j));
                                break;
                            } else {
                                eVar2.showDialog(new bsa(fragmentContextView.getContext(), new ts4(fragmentContextView), ewbVar3));
                                break;
                            }
                        } else if (i5 != 3) {
                            if (i5 != 4) {
                                if (i5 == 5) {
                                    hw1 hw1Var = (hw1) eVar2;
                                    if (eVar2.getSendMessagesHelper().A(hw1Var.a()) != null) {
                                        qu5 qu5Var = new qu5(fragmentContextView.getContext(), null, hw1Var, ewbVar3);
                                        qu5Var.G0 = new o1(fragmentContextView, (byte) 22);
                                        eVar2.showDialog(qu5Var);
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
                                gtc.l(M02, null, false, Boolean.valueOf(z), eVar2.getParentActivity(), eVar2, eVar2.getAccountInstance());
                                break;
                            }
                        } else if (VoIPService.getSharedInstance() != null && (fragmentContextView.getContext() instanceof LaunchActivity)) {
                            xe5.N0((LaunchActivity) fragmentContextView.getContext(), k5.a(VoIPService.getSharedInstance().getAccount()), null, null, false, null);
                            break;
                        }
                        break;
                    case 2:
                        float[] fArr3 = FragmentContextView.W0;
                        if (fragmentContextView.U == 0) {
                            if (MediaController.y().H()) {
                                MediaController.y().R(MediaController.y().v0);
                                break;
                            } else {
                                MediaController.y().Q(MediaController.y().v0, true);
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
                                te2 te2Var = sharedInstance.groupCall;
                                TLRPC.Chat chat = sharedInstance.getChat();
                                TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) te2Var.d.f(sharedInstance.getSelfId());
                                if (groupCallParticipant != null && !groupCallParticipant.can_self_unmute && groupCallParticipant.muted && !ve2.w(14, chat)) {
                                }
                            }
                            boolean z2 = !sharedInstance.isMicMute();
                            fragmentContextView.P = z2;
                            sharedInstance.setMicMute(z2, false, true);
                            if (fragmentContextView.E.L(fragmentContextView.P ? 15 : 29)) {
                                boolean z3 = fragmentContextView.P;
                                z99 z99Var = fragmentContextView.E;
                                if (z3) {
                                    z99Var.I(0);
                                } else {
                                    z99Var.I(14);
                                }
                            }
                            fragmentContextView.y.d();
                            jwb.F0().c(true);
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
        ca9 ca9Var = new ca9(context);
        this.x = ca9Var;
        ca9Var.setScaleType(scaleType);
        this.x.setAutoRepeat(true);
        this.x.f(R.raw.import_progress, 30, 30, null);
        hxb.B(this.x, jwb.K(am.M(22.0f), jwb.w0(i2, ewbVar)), hxb.M(i2), ewbVar);
        addView(this.x, b1f.d(22, 22.0f, 51, 7.0f, 7.0f, 0.0f, 0.0f));
        final byte b3 = 0;
        at4 at4Var = new at4(this, context, context, b3);
        this.d = at4Var;
        addView(at4Var, b1f.d(-1, 36.0f, 51, 35.0f, 0.0f, 36.0f, 0.0f));
        at4 at4Var2 = new at4(this, context, context, b);
        this.e = at4Var2;
        addView(at4Var2, b1f.d(-1, 36.0f, 51, 35.0f, 10.0f, 36.0f, 0.0f));
        pf1 pf1Var = new pf1();
        this.O = pf1Var;
        pf1Var.g = 1.0f;
        pf1Var.j = false;
        final byte b4 = 3;
        ny0 ny0Var = new ny0((byte) 3, context, this);
        this.M = ny0Var;
        ny0Var.setText(jh6.M0(2131743013, null));
        hxb.X(this.M, jwb.Hi, ewbVar);
        ny0 ny0Var2 = this.M;
        int M = am.M(16.0f);
        int i3 = jwb.Di;
        int w0 = jwb.w0(i3, ewbVar);
        int i4 = jwb.Fi;
        int w02 = jwb.w0(i4, ewbVar);
        hxb.R(ny0Var2, jwb.i0(M, M, M, M, w0, w02, w02), hxb.M(i3), hxb.M(i4), ewbVar);
        this.M.setTextSize(1, 14.0f);
        this.M.setTypeface(am.o());
        this.M.setGravity(17);
        this.M.setPadding(am.M(14.0f), 0, am.M(14.0f), 0);
        addView(this.M, b1f.d(-2, 28.0f, 53, 0.0f, 10.0f, 14.0f, 0.0f));
        this.M.setOnClickListener(new View.OnClickListener(this) { // from class: us4
            public final /* synthetic */ FragmentContextView b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                te2 groupCall;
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
                        ewb ewbVar2 = fragmentContextView.q0;
                        e eVar = fragmentContextView.h;
                        if (fragmentContextView.U == 2) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ewbVar2, eVar.getParentActivity());
                            String M0 = jh6.M0(2131744411, null);
                            ce ceVar = alertDialog$Builder.a;
                            ceVar.S = M0;
                            if (eVar instanceof am3) {
                                ceVar.U = jh6.M0(2131744413, null);
                            } else {
                                TLRPC.Chat f = r02Var.f();
                                TLRPC.User i42 = r02Var.i();
                                if (f != null) {
                                    ceVar.U = am.V2(jh6.a0("StopLiveLocationAlertToGroupText", null, 2131744412, f.title));
                                } else if (i42 != null) {
                                    ceVar.U = am.V2(jh6.a0("StopLiveLocationAlertToUserText", null, 2131744410, rjc.k(i42, true)));
                                } else {
                                    ceVar.U = jh6.M0(2131754105, null);
                                }
                            }
                            alertDialog$Builder.j(jh6.M0(2131744417, null), new ts4(fragmentContextView));
                            alertDialog$Builder.g(jh6.M0(2131752564, null), null);
                            alertDialog$Builder.o();
                            TextView textView = (TextView) ceVar.d(-1);
                            if (textView != null) {
                                hxb.X(textView, jwb.q7, ewbVar2);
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
                        ewb ewbVar3 = fragmentContextView.q0;
                        e eVar2 = fragmentContextView.h;
                        int i5 = fragmentContextView.U;
                        if (i5 == 6) {
                            rf6 rf6Var = rf6.N;
                            if (rf6Var != null) {
                                long j2 = rf6Var.b;
                                int i6 = rf6Var.e;
                                if (i6 != djc.t0) {
                                    LaunchActivity launchActivity = LaunchActivity.I1;
                                    if (launchActivity != null) {
                                        launchActivity.N0(i6);
                                    }
                                }
                                e S = LaunchActivity.S();
                                if (S != null && (t = li7.s1(i6).O1().t(rf6Var.c, j2)) != null) {
                                    t.dialogId = j2;
                                    S.getOrCreateStoryViewer(i6).E(i6, fragmentContextView.getContext(), t, null);
                                    break;
                                }
                            }
                        } else if (i5 == 0) {
                            ca7 ca7Var = MediaController.y().v0;
                            if (eVar2 != null && ca7Var != null) {
                                if (ca7Var.J3()) {
                                    Activity X = am.X(fragmentContextView.getContext());
                                    if (X instanceof LaunchActivity) {
                                        new p30(X, ewbVar3).show();
                                        break;
                                    } else if (am.F1(LaunchActivity.I1)) {
                                        new p30(LaunchActivity.I1, ewbVar3).show();
                                        break;
                                    }
                                } else if (ca7.B0(ca7Var.k) == (r02Var2 != null ? r02Var2.a() : 0L)) {
                                    fragmentContextView.n.k(ca7Var.f1(), 0, false, 0, true, 0);
                                    break;
                                } else {
                                    long B0 = ca7.B0(ca7Var.k);
                                    Bundle bundle = new Bundle();
                                    if (fi3.B(B0)) {
                                        bundle.putInt("enc_id", (int) (B0 & 4294967295L));
                                    } else if (fi3.D(B0)) {
                                        bundle.putLong("user_id", B0);
                                    } else {
                                        bundle.putLong("chat_id", -B0);
                                    }
                                    bundle.putInt("message_id", ca7Var.f1());
                                    eVar2.presentFragment(new hw1(bundle), eVar2 instanceof hw1);
                                    break;
                                }
                            }
                        } else if (i5 == 1) {
                            fragmentContextView.getContext().startActivity(new Intent(fragmentContextView.getContext(), (Class<?>) LaunchActivity.class).setAction("voip"));
                            break;
                        } else if (i5 == 2) {
                            int i7 = djc.t0;
                            if (r02Var2 != null) {
                                j = r02Var2.a();
                                i32 = eVar2.getCurrentAccount();
                            } else {
                                if (dj6.g() == 1) {
                                    for (int i8 = 0; i8 < 4; i8++) {
                                        if (!dj6.f(i8).J.isEmpty()) {
                                            cj6 cj6Var = (cj6) dj6.f(i8).J.get(0);
                                            j = cj6Var.a;
                                            i32 = cj6Var.h.K1;
                                        }
                                    }
                                }
                                i32 = i7;
                                j = 0;
                            }
                            if (j != 0) {
                                fragmentContextView.k(dj6.f(i32).h(j));
                                break;
                            } else {
                                eVar2.showDialog(new bsa(fragmentContextView.getContext(), new ts4(fragmentContextView), ewbVar3));
                                break;
                            }
                        } else if (i5 != 3) {
                            if (i5 != 4) {
                                if (i5 == 5) {
                                    hw1 hw1Var = (hw1) eVar2;
                                    if (eVar2.getSendMessagesHelper().A(hw1Var.a()) != null) {
                                        qu5 qu5Var = new qu5(fragmentContextView.getContext(), null, hw1Var, ewbVar3);
                                        qu5Var.G0 = new o1(fragmentContextView, (byte) 22);
                                        eVar2.showDialog(qu5Var);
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
                                gtc.l(M02, null, false, Boolean.valueOf(z), eVar2.getParentActivity(), eVar2, eVar2.getAccountInstance());
                                break;
                            }
                        } else if (VoIPService.getSharedInstance() != null && (fragmentContextView.getContext() instanceof LaunchActivity)) {
                            xe5.N0((LaunchActivity) fragmentContextView.getContext(), k5.a(VoIPService.getSharedInstance().getAccount()), null, null, false, null);
                            break;
                        }
                        break;
                    case 2:
                        float[] fArr3 = FragmentContextView.W0;
                        if (fragmentContextView.U == 0) {
                            if (MediaController.y().H()) {
                                MediaController.y().R(MediaController.y().v0);
                                break;
                            } else {
                                MediaController.y().Q(MediaController.y().v0, true);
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
                                te2 te2Var = sharedInstance.groupCall;
                                TLRPC.Chat chat = sharedInstance.getChat();
                                TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) te2Var.d.f(sharedInstance.getSelfId());
                                if (groupCallParticipant != null && !groupCallParticipant.can_self_unmute && groupCallParticipant.muted && !ve2.w(14, chat)) {
                                }
                            }
                            boolean z2 = !sharedInstance.isMicMute();
                            fragmentContextView.P = z2;
                            sharedInstance.setMicMute(z2, false, true);
                            if (fragmentContextView.E.L(fragmentContextView.P ? 15 : 29)) {
                                boolean z3 = fragmentContextView.P;
                                z99 z99Var = fragmentContextView.E;
                                if (z3) {
                                    z99Var.I(0);
                                } else {
                                    z99Var.I(14);
                                }
                            }
                            fragmentContextView.y.d();
                            jwb.F0().c(true);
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
        int i5 = jwb.x7;
        hxb.s(imageView5, i5, ewbVar, mode);
        this.K.addView(this.L, b1f.e(20, 20, 17));
        this.K.setBackground(jwb.f0(jwb.w0(i5, ewbVar) & 436207615, 1, am.M(14.0f)));
        this.K.setContentDescription(jh6.M0(2131743423, null));
        this.K.setOnClickListener(new f20((byte) 7));
        this.K.setVisibility(8);
        addView(this.K, b1f.d(36, 36.0f, 53, 0.0f, 0.0f, 36.0f, 0.0f));
        if (!this.o0) {
            h();
        }
        rd0 rd0Var = new rd0(context, false);
        this.b0 = rd0Var;
        rd0Var.setAvatarsTextSize(am.M(21.0f));
        this.b0.setDelegate(new ws4(this, (byte) 1));
        this.b0.setVisibility(8);
        addView(this.b0, b1f.e(ru7.s1, 36, 51));
        this.E = new z99(R.raw.voice_muted, am.M(16.0f), am.M(20.0f), true, null);
        ct4 ct4Var = new ct4(this, context);
        this.y = ct4Var;
        hxb.s(ct4Var, jwb.A7, ewbVar, PorterDuff.Mode.SRC_IN);
        this.y.setBackground(jwb.f0(jwb.w0(i5, ewbVar) & 436207615, 1, am.M(14.0f)));
        this.y.setAnimation(this.E);
        this.y.setScaleType(scaleType);
        this.y.setVisibility(8);
        addView(this.y, b1f.d(36, 36.0f, 53, 0.0f, 0.0f, 2.0f, 0.0f));
        final byte b5 = 4;
        this.y.setOnClickListener(new View.OnClickListener(this) { // from class: us4
            public final /* synthetic */ FragmentContextView b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                te2 groupCall;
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
                        ewb ewbVar2 = fragmentContextView.q0;
                        e eVar = fragmentContextView.h;
                        if (fragmentContextView.U == 2) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ewbVar2, eVar.getParentActivity());
                            String M0 = jh6.M0(2131744411, null);
                            ce ceVar = alertDialog$Builder.a;
                            ceVar.S = M0;
                            if (eVar instanceof am3) {
                                ceVar.U = jh6.M0(2131744413, null);
                            } else {
                                TLRPC.Chat f = r02Var.f();
                                TLRPC.User i42 = r02Var.i();
                                if (f != null) {
                                    ceVar.U = am.V2(jh6.a0("StopLiveLocationAlertToGroupText", null, 2131744412, f.title));
                                } else if (i42 != null) {
                                    ceVar.U = am.V2(jh6.a0("StopLiveLocationAlertToUserText", null, 2131744410, rjc.k(i42, true)));
                                } else {
                                    ceVar.U = jh6.M0(2131754105, null);
                                }
                            }
                            alertDialog$Builder.j(jh6.M0(2131744417, null), new ts4(fragmentContextView));
                            alertDialog$Builder.g(jh6.M0(2131752564, null), null);
                            alertDialog$Builder.o();
                            TextView textView = (TextView) ceVar.d(-1);
                            if (textView != null) {
                                hxb.X(textView, jwb.q7, ewbVar2);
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
                        ewb ewbVar3 = fragmentContextView.q0;
                        e eVar2 = fragmentContextView.h;
                        int i52 = fragmentContextView.U;
                        if (i52 == 6) {
                            rf6 rf6Var = rf6.N;
                            if (rf6Var != null) {
                                long j2 = rf6Var.b;
                                int i6 = rf6Var.e;
                                if (i6 != djc.t0) {
                                    LaunchActivity launchActivity = LaunchActivity.I1;
                                    if (launchActivity != null) {
                                        launchActivity.N0(i6);
                                    }
                                }
                                e S = LaunchActivity.S();
                                if (S != null && (t = li7.s1(i6).O1().t(rf6Var.c, j2)) != null) {
                                    t.dialogId = j2;
                                    S.getOrCreateStoryViewer(i6).E(i6, fragmentContextView.getContext(), t, null);
                                    break;
                                }
                            }
                        } else if (i52 == 0) {
                            ca7 ca7Var = MediaController.y().v0;
                            if (eVar2 != null && ca7Var != null) {
                                if (ca7Var.J3()) {
                                    Activity X = am.X(fragmentContextView.getContext());
                                    if (X instanceof LaunchActivity) {
                                        new p30(X, ewbVar3).show();
                                        break;
                                    } else if (am.F1(LaunchActivity.I1)) {
                                        new p30(LaunchActivity.I1, ewbVar3).show();
                                        break;
                                    }
                                } else if (ca7.B0(ca7Var.k) == (r02Var2 != null ? r02Var2.a() : 0L)) {
                                    fragmentContextView.n.k(ca7Var.f1(), 0, false, 0, true, 0);
                                    break;
                                } else {
                                    long B0 = ca7.B0(ca7Var.k);
                                    Bundle bundle = new Bundle();
                                    if (fi3.B(B0)) {
                                        bundle.putInt("enc_id", (int) (B0 & 4294967295L));
                                    } else if (fi3.D(B0)) {
                                        bundle.putLong("user_id", B0);
                                    } else {
                                        bundle.putLong("chat_id", -B0);
                                    }
                                    bundle.putInt("message_id", ca7Var.f1());
                                    eVar2.presentFragment(new hw1(bundle), eVar2 instanceof hw1);
                                    break;
                                }
                            }
                        } else if (i52 == 1) {
                            fragmentContextView.getContext().startActivity(new Intent(fragmentContextView.getContext(), (Class<?>) LaunchActivity.class).setAction("voip"));
                            break;
                        } else if (i52 == 2) {
                            int i7 = djc.t0;
                            if (r02Var2 != null) {
                                j = r02Var2.a();
                                i32 = eVar2.getCurrentAccount();
                            } else {
                                if (dj6.g() == 1) {
                                    for (int i8 = 0; i8 < 4; i8++) {
                                        if (!dj6.f(i8).J.isEmpty()) {
                                            cj6 cj6Var = (cj6) dj6.f(i8).J.get(0);
                                            j = cj6Var.a;
                                            i32 = cj6Var.h.K1;
                                        }
                                    }
                                }
                                i32 = i7;
                                j = 0;
                            }
                            if (j != 0) {
                                fragmentContextView.k(dj6.f(i32).h(j));
                                break;
                            } else {
                                eVar2.showDialog(new bsa(fragmentContextView.getContext(), new ts4(fragmentContextView), ewbVar3));
                                break;
                            }
                        } else if (i52 != 3) {
                            if (i52 != 4) {
                                if (i52 == 5) {
                                    hw1 hw1Var = (hw1) eVar2;
                                    if (eVar2.getSendMessagesHelper().A(hw1Var.a()) != null) {
                                        qu5 qu5Var = new qu5(fragmentContextView.getContext(), null, hw1Var, ewbVar3);
                                        qu5Var.G0 = new o1(fragmentContextView, (byte) 22);
                                        eVar2.showDialog(qu5Var);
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
                                gtc.l(M02, null, false, Boolean.valueOf(z), eVar2.getParentActivity(), eVar2, eVar2.getAccountInstance());
                                break;
                            }
                        } else if (VoIPService.getSharedInstance() != null && (fragmentContextView.getContext() instanceof LaunchActivity)) {
                            xe5.N0((LaunchActivity) fragmentContextView.getContext(), k5.a(VoIPService.getSharedInstance().getAccount()), null, null, false, null);
                            break;
                        }
                        break;
                    case 2:
                        float[] fArr3 = FragmentContextView.W0;
                        if (fragmentContextView.U == 0) {
                            if (MediaController.y().H()) {
                                MediaController.y().R(MediaController.y().v0);
                                break;
                            } else {
                                MediaController.y().Q(MediaController.y().v0, true);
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
                                te2 te2Var = sharedInstance.groupCall;
                                TLRPC.Chat chat = sharedInstance.getChat();
                                TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) te2Var.d.f(sharedInstance.getSelfId());
                                if (groupCallParticipant != null && !groupCallParticipant.can_self_unmute && groupCallParticipant.muted && !ve2.w(14, chat)) {
                                }
                            }
                            boolean z2 = !sharedInstance.isMicMute();
                            fragmentContextView.P = z2;
                            sharedInstance.setMicMute(z2, false, true);
                            if (fragmentContextView.E.L(fragmentContextView.P ? 15 : 29)) {
                                boolean z3 = fragmentContextView.P;
                                z99 z99Var = fragmentContextView.E;
                                if (z3) {
                                    z99Var.I(0);
                                } else {
                                    z99Var.I(14);
                                }
                            }
                            fragmentContextView.y.d();
                            jwb.F0().c(true);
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
        hxb.s(this.F, i5, ewbVar, mode);
        this.F.setBackground(jwb.f0(jwb.w0(i5, ewbVar) & 436207615, 1, am.M(14.0f)));
        this.F.setScaleType(scaleType);
        addView(this.F, b1f.d(36, 36.0f, 53, 0.0f, 0.0f, 4.0f, 0.0f));
        this.F.setOnClickListener(new View.OnClickListener(this) { // from class: us4
            public final /* synthetic */ FragmentContextView b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                te2 groupCall;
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
                        ewb ewbVar2 = fragmentContextView.q0;
                        e eVar = fragmentContextView.h;
                        if (fragmentContextView.U == 2) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ewbVar2, eVar.getParentActivity());
                            String M0 = jh6.M0(2131744411, null);
                            ce ceVar = alertDialog$Builder.a;
                            ceVar.S = M0;
                            if (eVar instanceof am3) {
                                ceVar.U = jh6.M0(2131744413, null);
                            } else {
                                TLRPC.Chat f = r02Var.f();
                                TLRPC.User i42 = r02Var.i();
                                if (f != null) {
                                    ceVar.U = am.V2(jh6.a0("StopLiveLocationAlertToGroupText", null, 2131744412, f.title));
                                } else if (i42 != null) {
                                    ceVar.U = am.V2(jh6.a0("StopLiveLocationAlertToUserText", null, 2131744410, rjc.k(i42, true)));
                                } else {
                                    ceVar.U = jh6.M0(2131754105, null);
                                }
                            }
                            alertDialog$Builder.j(jh6.M0(2131744417, null), new ts4(fragmentContextView));
                            alertDialog$Builder.g(jh6.M0(2131752564, null), null);
                            alertDialog$Builder.o();
                            TextView textView = (TextView) ceVar.d(-1);
                            if (textView != null) {
                                hxb.X(textView, jwb.q7, ewbVar2);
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
                        ewb ewbVar3 = fragmentContextView.q0;
                        e eVar2 = fragmentContextView.h;
                        int i52 = fragmentContextView.U;
                        if (i52 == 6) {
                            rf6 rf6Var = rf6.N;
                            if (rf6Var != null) {
                                long j2 = rf6Var.b;
                                int i6 = rf6Var.e;
                                if (i6 != djc.t0) {
                                    LaunchActivity launchActivity = LaunchActivity.I1;
                                    if (launchActivity != null) {
                                        launchActivity.N0(i6);
                                    }
                                }
                                e S = LaunchActivity.S();
                                if (S != null && (t = li7.s1(i6).O1().t(rf6Var.c, j2)) != null) {
                                    t.dialogId = j2;
                                    S.getOrCreateStoryViewer(i6).E(i6, fragmentContextView.getContext(), t, null);
                                    break;
                                }
                            }
                        } else if (i52 == 0) {
                            ca7 ca7Var = MediaController.y().v0;
                            if (eVar2 != null && ca7Var != null) {
                                if (ca7Var.J3()) {
                                    Activity X = am.X(fragmentContextView.getContext());
                                    if (X instanceof LaunchActivity) {
                                        new p30(X, ewbVar3).show();
                                        break;
                                    } else if (am.F1(LaunchActivity.I1)) {
                                        new p30(LaunchActivity.I1, ewbVar3).show();
                                        break;
                                    }
                                } else if (ca7.B0(ca7Var.k) == (r02Var2 != null ? r02Var2.a() : 0L)) {
                                    fragmentContextView.n.k(ca7Var.f1(), 0, false, 0, true, 0);
                                    break;
                                } else {
                                    long B0 = ca7.B0(ca7Var.k);
                                    Bundle bundle = new Bundle();
                                    if (fi3.B(B0)) {
                                        bundle.putInt("enc_id", (int) (B0 & 4294967295L));
                                    } else if (fi3.D(B0)) {
                                        bundle.putLong("user_id", B0);
                                    } else {
                                        bundle.putLong("chat_id", -B0);
                                    }
                                    bundle.putInt("message_id", ca7Var.f1());
                                    eVar2.presentFragment(new hw1(bundle), eVar2 instanceof hw1);
                                    break;
                                }
                            }
                        } else if (i52 == 1) {
                            fragmentContextView.getContext().startActivity(new Intent(fragmentContextView.getContext(), (Class<?>) LaunchActivity.class).setAction("voip"));
                            break;
                        } else if (i52 == 2) {
                            int i7 = djc.t0;
                            if (r02Var2 != null) {
                                j = r02Var2.a();
                                i32 = eVar2.getCurrentAccount();
                            } else {
                                if (dj6.g() == 1) {
                                    for (int i8 = 0; i8 < 4; i8++) {
                                        if (!dj6.f(i8).J.isEmpty()) {
                                            cj6 cj6Var = (cj6) dj6.f(i8).J.get(0);
                                            j = cj6Var.a;
                                            i32 = cj6Var.h.K1;
                                        }
                                    }
                                }
                                i32 = i7;
                                j = 0;
                            }
                            if (j != 0) {
                                fragmentContextView.k(dj6.f(i32).h(j));
                                break;
                            } else {
                                eVar2.showDialog(new bsa(fragmentContextView.getContext(), new ts4(fragmentContextView), ewbVar3));
                                break;
                            }
                        } else if (i52 != 3) {
                            if (i52 != 4) {
                                if (i52 == 5) {
                                    hw1 hw1Var = (hw1) eVar2;
                                    if (eVar2.getSendMessagesHelper().A(hw1Var.a()) != null) {
                                        qu5 qu5Var = new qu5(fragmentContextView.getContext(), null, hw1Var, ewbVar3);
                                        qu5Var.G0 = new o1(fragmentContextView, (byte) 22);
                                        eVar2.showDialog(qu5Var);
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
                                gtc.l(M02, null, false, Boolean.valueOf(z), eVar2.getParentActivity(), eVar2, eVar2.getAccountInstance());
                                break;
                            }
                        } else if (VoIPService.getSharedInstance() != null && (fragmentContextView.getContext() instanceof LaunchActivity)) {
                            xe5.N0((LaunchActivity) fragmentContextView.getContext(), k5.a(VoIPService.getSharedInstance().getAccount()), null, null, false, null);
                            break;
                        }
                        break;
                    case 2:
                        float[] fArr3 = FragmentContextView.W0;
                        if (fragmentContextView.U == 0) {
                            if (MediaController.y().H()) {
                                MediaController.y().R(MediaController.y().v0);
                                break;
                            } else {
                                MediaController.y().Q(MediaController.y().v0, true);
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
                                te2 te2Var = sharedInstance.groupCall;
                                TLRPC.Chat chat = sharedInstance.getChat();
                                TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) te2Var.d.f(sharedInstance.getSelfId());
                                if (groupCallParticipant != null && !groupCallParticipant.can_self_unmute && groupCallParticipant.muted && !ve2.w(14, chat)) {
                                }
                            }
                            boolean z2 = !sharedInstance.isMicMute();
                            fragmentContextView.P = z2;
                            sharedInstance.setMicMute(z2, false, true);
                            if (fragmentContextView.E.L(fragmentContextView.P ? 15 : 29)) {
                                boolean z3 = fragmentContextView.P;
                                z99 z99Var = fragmentContextView.E;
                                if (z3) {
                                    z99Var.I(0);
                                } else {
                                    z99Var.I(14);
                                }
                            }
                            fragmentContextView.y.d();
                            jwb.F0().c(true);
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
        addView(b6Var, b1f.d(-1, -2.0f, 48, 96.0f, 3.0f, 96.0f, 0.0f));
        setOnClickListener(new View.OnClickListener(this) { // from class: us4
            public final /* synthetic */ FragmentContextView b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                te2 groupCall;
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
                        ewb ewbVar2 = fragmentContextView.q0;
                        e eVar = fragmentContextView.h;
                        if (fragmentContextView.U == 2) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ewbVar2, eVar.getParentActivity());
                            String M0 = jh6.M0(2131744411, null);
                            ce ceVar = alertDialog$Builder.a;
                            ceVar.S = M0;
                            if (eVar instanceof am3) {
                                ceVar.U = jh6.M0(2131744413, null);
                            } else {
                                TLRPC.Chat f = r02Var.f();
                                TLRPC.User i42 = r02Var.i();
                                if (f != null) {
                                    ceVar.U = am.V2(jh6.a0("StopLiveLocationAlertToGroupText", null, 2131744412, f.title));
                                } else if (i42 != null) {
                                    ceVar.U = am.V2(jh6.a0("StopLiveLocationAlertToUserText", null, 2131744410, rjc.k(i42, true)));
                                } else {
                                    ceVar.U = jh6.M0(2131754105, null);
                                }
                            }
                            alertDialog$Builder.j(jh6.M0(2131744417, null), new ts4(fragmentContextView));
                            alertDialog$Builder.g(jh6.M0(2131752564, null), null);
                            alertDialog$Builder.o();
                            TextView textView = (TextView) ceVar.d(-1);
                            if (textView != null) {
                                hxb.X(textView, jwb.q7, ewbVar2);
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
                        ewb ewbVar3 = fragmentContextView.q0;
                        e eVar2 = fragmentContextView.h;
                        int i52 = fragmentContextView.U;
                        if (i52 == 6) {
                            rf6 rf6Var = rf6.N;
                            if (rf6Var != null) {
                                long j2 = rf6Var.b;
                                int i6 = rf6Var.e;
                                if (i6 != djc.t0) {
                                    LaunchActivity launchActivity = LaunchActivity.I1;
                                    if (launchActivity != null) {
                                        launchActivity.N0(i6);
                                    }
                                }
                                e S = LaunchActivity.S();
                                if (S != null && (t = li7.s1(i6).O1().t(rf6Var.c, j2)) != null) {
                                    t.dialogId = j2;
                                    S.getOrCreateStoryViewer(i6).E(i6, fragmentContextView.getContext(), t, null);
                                    break;
                                }
                            }
                        } else if (i52 == 0) {
                            ca7 ca7Var = MediaController.y().v0;
                            if (eVar2 != null && ca7Var != null) {
                                if (ca7Var.J3()) {
                                    Activity X = am.X(fragmentContextView.getContext());
                                    if (X instanceof LaunchActivity) {
                                        new p30(X, ewbVar3).show();
                                        break;
                                    } else if (am.F1(LaunchActivity.I1)) {
                                        new p30(LaunchActivity.I1, ewbVar3).show();
                                        break;
                                    }
                                } else if (ca7.B0(ca7Var.k) == (r02Var2 != null ? r02Var2.a() : 0L)) {
                                    fragmentContextView.n.k(ca7Var.f1(), 0, false, 0, true, 0);
                                    break;
                                } else {
                                    long B0 = ca7.B0(ca7Var.k);
                                    Bundle bundle = new Bundle();
                                    if (fi3.B(B0)) {
                                        bundle.putInt("enc_id", (int) (B0 & 4294967295L));
                                    } else if (fi3.D(B0)) {
                                        bundle.putLong("user_id", B0);
                                    } else {
                                        bundle.putLong("chat_id", -B0);
                                    }
                                    bundle.putInt("message_id", ca7Var.f1());
                                    eVar2.presentFragment(new hw1(bundle), eVar2 instanceof hw1);
                                    break;
                                }
                            }
                        } else if (i52 == 1) {
                            fragmentContextView.getContext().startActivity(new Intent(fragmentContextView.getContext(), (Class<?>) LaunchActivity.class).setAction("voip"));
                            break;
                        } else if (i52 == 2) {
                            int i7 = djc.t0;
                            if (r02Var2 != null) {
                                j = r02Var2.a();
                                i32 = eVar2.getCurrentAccount();
                            } else {
                                if (dj6.g() == 1) {
                                    for (int i8 = 0; i8 < 4; i8++) {
                                        if (!dj6.f(i8).J.isEmpty()) {
                                            cj6 cj6Var = (cj6) dj6.f(i8).J.get(0);
                                            j = cj6Var.a;
                                            i32 = cj6Var.h.K1;
                                        }
                                    }
                                }
                                i32 = i7;
                                j = 0;
                            }
                            if (j != 0) {
                                fragmentContextView.k(dj6.f(i32).h(j));
                                break;
                            } else {
                                eVar2.showDialog(new bsa(fragmentContextView.getContext(), new ts4(fragmentContextView), ewbVar3));
                                break;
                            }
                        } else if (i52 != 3) {
                            if (i52 != 4) {
                                if (i52 == 5) {
                                    hw1 hw1Var = (hw1) eVar2;
                                    if (eVar2.getSendMessagesHelper().A(hw1Var.a()) != null) {
                                        qu5 qu5Var = new qu5(fragmentContextView.getContext(), null, hw1Var, ewbVar3);
                                        qu5Var.G0 = new o1(fragmentContextView, (byte) 22);
                                        eVar2.showDialog(qu5Var);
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
                                gtc.l(M02, null, false, Boolean.valueOf(z), eVar2.getParentActivity(), eVar2, eVar2.getAccountInstance());
                                break;
                            }
                        } else if (VoIPService.getSharedInstance() != null && (fragmentContextView.getContext() instanceof LaunchActivity)) {
                            xe5.N0((LaunchActivity) fragmentContextView.getContext(), k5.a(VoIPService.getSharedInstance().getAccount()), null, null, false, null);
                            break;
                        }
                        break;
                    case 2:
                        float[] fArr3 = FragmentContextView.W0;
                        if (fragmentContextView.U == 0) {
                            if (MediaController.y().H()) {
                                MediaController.y().R(MediaController.y().v0);
                                break;
                            } else {
                                MediaController.y().Q(MediaController.y().v0, true);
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
                                te2 te2Var = sharedInstance.groupCall;
                                TLRPC.Chat chat = sharedInstance.getChat();
                                TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) te2Var.d.f(sharedInstance.getSelfId());
                                if (groupCallParticipant != null && !groupCallParticipant.can_self_unmute && groupCallParticipant.muted && !ve2.w(14, chat)) {
                                }
                            }
                            boolean z2 = !sharedInstance.isMicMute();
                            fragmentContextView.P = z2;
                            sharedInstance.setMicMute(z2, false, true);
                            if (fragmentContextView.E.L(fragmentContextView.P ? 15 : 29)) {
                                boolean z3 = fragmentContextView.P;
                                z99 z99Var = fragmentContextView.E;
                                if (z3) {
                                    z99Var.I(0);
                                } else {
                                    z99Var.I(14);
                                }
                            }
                            fragmentContextView.y.d();
                            jwb.F0().c(true);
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
            zea A = eVar.getSendMessagesHelper().A(r02Var.a());
            View fragmentView = eVar.getFragmentView();
            if (!z && fragmentView != null && (fragmentView.getParent() == null || ((View) fragmentView.getParent()).getVisibility() != 0)) {
                z = true;
            }
            Dialog visibleDialog = eVar.getVisibleDialog();
            if ((j() || r02Var.o() || ((visibleDialog instanceof qu5) && !((qu5) visibleDialog).I)) && A != null) {
                A = null;
            }
            po poVar = this.u0;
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
                poVar.d();
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.f = animatorSet2;
                animatorSet2.playTogether(ObjectAnimator.ofFloat(this, "topPadding", 0.0f));
                this.f.setDuration(220L);
                this.f.setInterpolator(r63.f);
                this.f.addListener(new xs4(this, b));
                this.f.start();
                return;
            }
            if (this.U != 5 && this.f != null && !z) {
                this.z0 = true;
                return;
            }
            r(5);
            if (z && this.S == 0.0f) {
                setTopPadding(am.N(getStyleHeight()));
                et4 et4Var = this.p0;
                if (et4Var != null) {
                    ((ena) et4Var).b(true);
                    ((ena) this.p0).b(false);
                }
            }
            if (!this.T) {
                if (!z) {
                    AnimatorSet animatorSet3 = this.f;
                    if (animatorSet3 != null) {
                        animatorSet3.cancel();
                        this.f = null;
                    }
                    poVar.d();
                    this.f = new AnimatorSet();
                    et4 et4Var2 = this.p0;
                    if (et4Var2 != null) {
                        ((ena) et4Var2).b(true);
                    }
                    this.f.playTogether(ObjectAnimator.ofFloat(this, "topPadding", am.N(getStyleHeight())));
                    this.f.setDuration(200L);
                    this.f.addListener(new xs4(this, (byte) 4));
                    this.f.start();
                }
                this.T = true;
                setVisibility(0);
            }
            int i3 = this.Q;
            int i4 = A.l;
            if (i3 != i4) {
                this.Q = i4;
                this.d.b(am.V2(jh6.a0("ImportUploading", null, 2131748952, Integer.valueOf(i4))), false);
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
        boolean z2 = eVar instanceof am3;
        byte b = 0;
        boolean i = z2 ? dj6.g() != 0 : dj6.f(eVar.getCurrentAccount()).i(this.n.a());
        ow3 ow3Var = this.t0;
        if (!i) {
            this.s0 = -1;
            am.r(ow3Var);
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
                this.f.addListener(new xs4(this, (byte) 11));
                this.f.start();
                return;
            }
            return;
        }
        b();
        r(2);
        this.b.setImageDrawable(new kma(getContext(), 1));
        if (z && this.S == 0.0f) {
            setTopPadding(am.N(getStyleHeight()));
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
                animatorSet4.playTogether(ObjectAnimator.ofFloat(this, "topPadding", am.N(getStyleHeight())));
                this.f.setDuration(200L);
                this.f.addListener(new xs4(this, b));
                this.f.start();
            }
            this.T = true;
            setVisibility(0);
        }
        if (!z2) {
            ow3Var.run();
            f();
            return;
        }
        String M02 = jh6.M0(2131748567, null);
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < 4; i2++) {
            arrayList.addAll(dj6.f(i2).J);
        }
        if (arrayList.size() == 1) {
            cj6 cj6Var = (cj6) arrayList.get(0);
            long B0 = ca7.B0(cj6Var.h.k);
            boolean D = fi3.D(B0);
            ca7 ca7Var = cj6Var.h;
            if (D) {
                G = rjc.k(li7.s1(ca7Var.K1).X1(Long.valueOf(B0)), true);
                M0 = jh6.M0(2131753950, null);
            } else {
                TLRPC.Chat M03 = li7.s1(ca7Var.K1).M0(Long.valueOf(-B0));
                G = M03 != null ? M03.title : "";
                M0 = jh6.M0(2131753949, null);
            }
        } else {
            G = jh6.G(arrayList.size(), "Chats", new Object[0]);
            M0 = jh6.M0(2131753948, null);
        }
        String format = String.format(M0, M02, G);
        int indexOf = format.indexOf(M02);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(format);
        int i3 = 0;
        while (i3 < 2) {
            at4 at4Var = this.d;
            TextView textView = i3 == 0 ? at4Var.getTextView() : at4Var.getNextTextView();
            if (textView != null) {
                textView.setEllipsize(TextUtils.TruncateAt.END);
            }
            i3++;
        }
        spannableStringBuilder.setSpan(new dgc(am.o(), jwb.w0(jwb.t7, this.q0)), indexOf, M02.length() + indexOf, 18);
        this.d.b(spannableStringBuilder, false);
    }

    @Override // nu7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        VoIPService sharedInstance;
        TLRPC.GroupCallParticipant groupCallParticipant;
        if (i == ru7.I4) {
            d(false);
            return;
        }
        if (i == ru7.H2) {
            e(false);
            return;
        }
        int i3 = ru7.K4;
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
        if (i == ru7.j2 || i == ru7.i2 || i == ru7.h2 || i == ru7.E2) {
            int i4 = this.U;
            if (i4 == 1 || i4 == 3 || i4 == 4) {
                a(false);
            }
            g(false);
            return;
        }
        int i5 = ru7.w2;
        if (i == i5 || i == ru7.x2 || i == ru7.G2) {
            a(false);
            if (this.U != 3 || (sharedInstance = VoIPService.getSharedInstance()) == null || sharedInstance.groupCall == null) {
                return;
            }
            if (i == i5) {
                sharedInstance.registerStateListener(this);
            }
            int callState = sharedInstance.getCallState();
            if (callState == 1 || callState == 2 || callState == 6 || callState == 5 || this.y == null || (groupCallParticipant = (TLRPC.GroupCallParticipant) sharedInstance.groupCall.d.f(sharedInstance.getSelfId())) == null || groupCallParticipant.can_self_unmute || !groupCallParticipant.muted || ve2.w(14, sharedInstance.getChat())) {
                return;
            }
            sharedInstance.setMicMute(true, false, false);
            long uptimeMillis = SystemClock.uptimeMillis();
            this.y.dispatchTouchEvent(MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0));
            return;
        }
        if (i == ru7.D2) {
            b();
            if (this.T && this.U == 4) {
                te2 groupCall = r02Var.getGroupCall();
                if (groupCall != null && this.e != null) {
                    if (groupCall.k()) {
                        this.e.b(jh6.W(4, groupCall.b.schedule_date, true), false);
                    } else {
                        TLRPC.GroupCall groupCall2 = groupCall.b;
                        int i6 = groupCall2.participants_count;
                        at4 at4Var = this.e;
                        boolean z = groupCall2.rtmp_stream;
                        if (i6 == 0) {
                            at4Var.b(jh6.M0(z ? 2131743106 : 2131748341, null), false);
                        } else {
                            at4Var.b(jh6.G(i6, z ? "ViewersWatching" : "Participants", new Object[0]), false);
                        }
                    }
                }
                o(true);
                return;
            }
            return;
        }
        if (i == ru7.x1) {
            int i7 = this.U;
            if (i7 == 1 || i7 == 3 || i7 == 4) {
                a(false);
            }
            c(false);
            return;
        }
        if (i == ru7.O4) {
            q(true);
            return;
        }
        int i8 = ru7.S4;
        nc1 nc1Var = this.a;
        if (i == i8) {
            if (VoIPService.getSharedInstance() == null || VoIPService.getSharedInstance().isMicMute()) {
                this.N0 = 0.0f;
            } else {
                this.N0 = Math.min(8500.0f, ((Float) objArr[0]).floatValue() * 4000.0f) / 8500.0f;
            }
            if (VoIPService.getSharedInstance() != null) {
                jwb.F0().a(Math.max(this.M0, this.N0));
                nc1Var.f(Math.max(this.M0, this.N0));
                return;
            }
            return;
        }
        if (i != ru7.T4) {
            if (i == ru7.g2 && this.U == 0) {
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
            jwb.F0().a(Math.max(this.M0, this.N0));
            nc1Var.f(Math.max(this.M0, this.N0));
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
        ft4 ft4Var;
        ca7 ca7Var;
        if (this.r != null) {
            if (!this.R0 || getVisibility() == 0) {
                int i2 = this.U;
                float f12 = 1.0f;
                if (i2 == 3 || i2 == 1) {
                    jwb.F0().c(this.P0);
                    this.a.h(this.P0);
                    getStyleHeight();
                    Typeface typeface = am.a;
                    q F0 = jwb.F0();
                    float measuredWidth = getMeasuredWidth();
                    float measuredHeight = getMeasuredHeight();
                    Paint paint = F0.m;
                    int i3 = 0;
                    while (true) {
                        ft4[] ft4VarArr = F0.a;
                        if (i3 >= ft4VarArr.length) {
                            break;
                        }
                        ft4 ft4Var2 = ft4VarArr[i3];
                        int i4 = ft4Var2.i;
                        if (i4 == 0) {
                            if (ft4Var2.j != jwb.x0(null, ft4Var2.m, false) || ft4Var2.k != jwb.x0(null, ft4Var2.n, false)) {
                                ft4Var2.a();
                            }
                        } else if (i4 == 1) {
                            if (ft4Var2.j != jwb.x0(null, ft4Var2.o, false) || ft4Var2.k != jwb.x0(null, ft4Var2.p, false)) {
                                ft4Var2.a();
                            }
                        } else if (i4 == 3 && (ft4Var2.j != jwb.x0(null, ft4Var2.q, false) || ft4Var2.k != jwb.x0(null, ft4Var2.r, false))) {
                            ft4Var2.a();
                        }
                        i3++;
                    }
                    boolean z5 = F0.l.size() > 0;
                    if (0.0f <= measuredHeight) {
                        ft4 ft4Var3 = F0.b;
                        if (ft4Var3 != null && (ft4Var = F0.c) != null) {
                            int i5 = ft4Var.i;
                            int i6 = ft4Var3.i;
                            if ((i6 == 1 && i5 == 0) || (i5 == 1 && i6 == 0)) {
                                z = true;
                                boolean z6 = z5;
                                if (z5) {
                                    f2 = 0.0f;
                                    j = 0;
                                } else {
                                    long elapsedRealtime = SystemClock.elapsedRealtime();
                                    f2 = 0.0f;
                                    long j3 = elapsedRealtime - F0.j;
                                    F0.j = elapsedRealtime;
                                    if (j3 > 20) {
                                        j3 = 17;
                                    }
                                    j = j3;
                                    if (j3 < 3) {
                                        z2 = false;
                                        float f13 = 0.0f;
                                        if (z2) {
                                            float f14 = F0.g;
                                            float f15 = F0.e;
                                            if (f14 != f15) {
                                                float f16 = F0.h;
                                                float f17 = (j * f16) + f15;
                                                F0.e = f17;
                                                if (f16 > 0.0f) {
                                                    if (f17 > f14) {
                                                        F0.e = f14;
                                                    }
                                                } else if (f17 < f14) {
                                                    F0.e = f14;
                                                }
                                                invalidate();
                                            }
                                            float f18 = F0.g;
                                            float f19 = F0.f;
                                            if (f18 != f19) {
                                                float f20 = F0.i;
                                                float f21 = (j * f20) + f19;
                                                F0.f = f21;
                                                if (f20 > 0.0f) {
                                                    if (f21 > f18) {
                                                        F0.f = f18;
                                                    }
                                                } else if (f21 < f18) {
                                                    F0.f = f18;
                                                }
                                                invalidate();
                                            }
                                            if (F0.c != null) {
                                                float f22 = (j / 250.0f) + F0.k;
                                                F0.k = f22;
                                                if (f22 > 1.0f) {
                                                    F0.k = 1.0f;
                                                    F0.c = null;
                                                }
                                                invalidate();
                                            }
                                        }
                                        i = 0;
                                        while (i < 2) {
                                            if (i != 0) {
                                                ft4 ft4Var4 = F0.b;
                                                if (ft4Var4 == null) {
                                                    break;
                                                }
                                                f3 = f12;
                                                float f23 = F0.c != null ? F0.k : f3;
                                                if (z2) {
                                                    f6 = 0.0f;
                                                    int i7 = (int) (measuredHeight - f2);
                                                    int i8 = (int) (measuredWidth - 0.0f);
                                                    float f24 = f13;
                                                    float f25 = F0.e;
                                                    f4 = f23;
                                                    Matrix matrix = ft4Var4.h;
                                                    z3 = z2;
                                                    int i9 = ft4Var4.i;
                                                    if (i9 == 2) {
                                                        f5 = measuredWidth;
                                                        z4 = z;
                                                    } else {
                                                        float f26 = ft4Var4.e;
                                                        if (f26 == f24 || ft4Var4.f >= f26) {
                                                            SecureRandom secureRandom = Utilities.b;
                                                            f8 = f25;
                                                            ft4Var4.e = secureRandom.nextInt(700) + 500;
                                                            ft4Var4.f = f24;
                                                            if (ft4Var4.a == -1.0f) {
                                                                z4 = z;
                                                                if (i9 == 3) {
                                                                    f5 = measuredWidth;
                                                                    f9 = 100.0f;
                                                                    ft4Var4.a = xz6.d(secureRandom.nextInt(100), 0.05f, 100.0f, -0.3f);
                                                                    ft4Var4.b = xz6.d(secureRandom.nextInt(100), 0.05f, 100.0f, 0.7f);
                                                                } else {
                                                                    f5 = measuredWidth;
                                                                    f9 = 100.0f;
                                                                    if (i9 == 0) {
                                                                        ft4Var4.a = xz6.d(secureRandom.nextInt(100), 0.2f, 100.0f, -0.3f);
                                                                        ft4Var4.b = xz6.d(secureRandom.nextInt(100), 0.3f, 100.0f, 0.7f);
                                                                    } else {
                                                                        ft4Var4.a = j10.B(secureRandom.nextInt(100), 100.0f, 0.2f, 1.1f);
                                                                        ft4Var4.b = (secureRandom.nextInt(100) * 4.0f) / 100.0f;
                                                                    }
                                                                }
                                                            } else {
                                                                f5 = measuredWidth;
                                                                z4 = z;
                                                                f9 = 100.0f;
                                                            }
                                                            ft4Var4.c = ft4Var4.a;
                                                            ft4Var4.d = ft4Var4.b;
                                                            if (i9 == 3) {
                                                                ft4Var4.a = xz6.d(secureRandom.nextInt(100), 0.05f, f9, -0.3f);
                                                                ft4Var4.b = xz6.d(secureRandom.nextInt(100), 0.05f, f9, 0.7f);
                                                            } else if (i9 == 0) {
                                                                ft4Var4.a = xz6.d(secureRandom.nextInt(100), 0.2f, f9, -0.3f);
                                                                ft4Var4.b = xz6.d(secureRandom.nextInt(100), 0.3f, f9, 0.7f);
                                                            } else {
                                                                ft4Var4.a = j10.B(secureRandom.nextInt(100), f9, 0.2f, 1.1f);
                                                                ft4Var4.b = (secureRandom.nextInt(100) * 4.0f) / f9;
                                                            }
                                                        } else {
                                                            f8 = f25;
                                                            f5 = measuredWidth;
                                                            z4 = z;
                                                        }
                                                        float f27 = j;
                                                        float f28 = (f27 * 0.02f * f8) + (f27 * f3) + ft4Var4.f;
                                                        ft4Var4.f = f28;
                                                        float f29 = ft4Var4.e;
                                                        if (f28 > f29) {
                                                            ft4Var4.f = f29;
                                                            f28 = f29;
                                                        }
                                                        float interpolation = r63.g.getInterpolation(f28 / f29);
                                                        float f30 = i8;
                                                        float f31 = ft4Var4.c;
                                                        float f32 = ((((ft4Var4.a - f31) * interpolation) + f31) * f30) - 200.0f;
                                                        float f33 = ft4Var4.d;
                                                        float f34 = ((((ft4Var4.b - f33) * interpolation) + f33) * i7) - 200.0f;
                                                        float f35 = (f30 / 400.0f) * ((i9 == 0 || i9 == 3) ? 3.0f : 1.5f);
                                                        matrix.reset();
                                                        matrix.postTranslate(f32, f34);
                                                        matrix.postScale(f35, f35, f32 + 200.0f, f34 + 200.0f);
                                                        ft4Var4.g.setLocalMatrix(matrix);
                                                    }
                                                } else {
                                                    f4 = f23;
                                                    z3 = z2;
                                                    f5 = measuredWidth;
                                                    z4 = z;
                                                    f6 = 0.0f;
                                                }
                                                F0.b.b(paint);
                                                f7 = f4;
                                            } else {
                                                ft4 ft4Var5 = F0.c;
                                                if (ft4Var5 == null) {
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
                                                    f7 = f12 - F0.k;
                                                    ft4Var5.b(paint);
                                                    f3 = f12;
                                                    z3 = z2;
                                                    f5 = measuredWidth;
                                                    z4 = z;
                                                    f6 = 0.0f;
                                                }
                                            }
                                            if (i != 1) {
                                                paint.setAlpha(ru7.d4);
                                            } else if (z4) {
                                                paint.setAlpha(ru7.d4);
                                            } else {
                                                paint.setAlpha((int) (255.0f * f7));
                                            }
                                            if (i == 1 && z4) {
                                                F0.n.rewind();
                                                f10 = f2;
                                                float f36 = f6;
                                                float f37 = f5;
                                                F0.n.addCircle(f5 - am.M(18.0f), kq1.y(measuredHeight, f10, 2.0f, f10), ah4.z(f37, f36, 1.1f, f7), Path.Direction.CW);
                                                canvas.save();
                                                canvas.clipPath(F0.n);
                                                measuredWidth = f37;
                                                j2 = j;
                                                f11 = 0.0f;
                                                canvas.drawRoundRect(f36, f10, measuredWidth, measuredHeight, am.M(18.0f), am.M(18.0f), paint);
                                                canvas.restore();
                                            } else {
                                                j2 = j;
                                                f10 = f2;
                                                measuredWidth = f5;
                                                f11 = 0.0f;
                                                canvas.drawRoundRect(f6, f10, measuredWidth, measuredHeight, am.M(18.0f), am.M(18.0f), paint);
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
                if (this.U == 0 && (ca7Var = MediaController.y().v0) != null) {
                    float f38 = -am.O(f);
                    float U1 = am.U1(f38, am.O(f) + getMeasuredWidth(), ca7Var.b0);
                    float measuredHeight2 = getMeasuredHeight();
                    float O = measuredHeight2 - am.O(2.0f);
                    int w0 = jwb.w0(jwb.Wl, this.q0);
                    Paint paint2 = this.Q0;
                    paint2.setColor(w0);
                    canvas.drawRoundRect(f38, O, U1, measuredHeight2, am.O(f), am.O(f), paint2);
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
        rf6 rf6Var = rf6.N;
        po poVar = this.u0;
        byte b = 6;
        if (rf6Var != null) {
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
                poVar.d();
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.f = animatorSet2;
                animatorSet2.playTogether(ObjectAnimator.ofFloat(this, "topPadding", 0.0f));
                this.f.setDuration(220L);
                this.f.setInterpolator(r63.f);
                this.f.addListener(new xs4(this, b));
                this.f.start();
                return;
            }
            r(6);
            if (this.T) {
                setTopPadding(am.N(getStyleHeight()));
                setVisibility(0);
            } else {
                if (z) {
                    setTopPadding(am.N(getStyleHeight()));
                    n();
                } else {
                    AnimatorSet animatorSet3 = this.f;
                    if (animatorSet3 != null) {
                        animatorSet3.cancel();
                        this.f = null;
                    }
                    this.f = new AnimatorSet();
                    this.v0.d();
                    this.f.playTogether(ObjectAnimator.ofFloat(this, "topPadding", am.N(getStyleHeight())));
                    this.f.setDuration(220L);
                    this.f.setInterpolator(r63.f);
                    this.f.addListener(new xs4(this, (byte) 7));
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
                    poVar.d();
                    AnimatorSet animatorSet5 = new AnimatorSet();
                    this.f = animatorSet5;
                    animatorSet5.playTogether(ObjectAnimator.ofFloat(this, "topPadding", 0.0f));
                    this.f.setDuration(220L);
                    this.f.setInterpolator(r63.f);
                    this.f.addListener(new xs4(this, (byte) 5));
                    this.f.start();
                }
            } else if (z2 && this.U == -1) {
                this.T = false;
                setVisibility(8);
            }
        }
        rf6 rf6Var2 = rf6.N;
        if (rf6Var2 == null || this.U != 6) {
            return;
        }
        at4 at4Var = this.d;
        TLRPC.GroupCall groupCall = rf6Var2.s;
        at4Var.setText(jh6.H(',', "LiveStoryTopPanelWatching", Math.max(1, groupCall != null ? groupCall.participants_count : 0)));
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
        ArrayList arrayList = (ArrayList) dj6.f(currentAccount).c.f(a);
        byte b = 2;
        if (!this.r0) {
            dj6 f = dj6.f(currentAccount);
            vn6 vn6Var = f.H;
            if (vn6Var.h(a) < 0) {
                vn6Var.k(a, Boolean.TRUE);
                TLRPC.TL_messages_getRecentLocations tL_messages_getRecentLocations = new TLRPC.TL_messages_getRecentLocations();
                tL_messages_getRecentLocations.peer = f.getMessagesController().j1(a);
                tL_messages_getRecentLocations.limit = 100;
                f.getConnectionsManager().sendRequest(tL_messages_getRecentLocations, new dx2(f, a, b));
            }
            this.r0 = true;
        }
        if (arrayList != null) {
            long e = djc.h(currentAccount).e();
            int currentTime = ConnectionsManager.getInstance(currentAccount).getCurrentTime();
            user = null;
            i2 = 0;
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                TLRPC.Message message = (TLRPC.Message) arrayList.get(i3);
                TLRPC.MessageMedia messageMedia = message.media;
                if (messageMedia != null && message.date + messageMedia.period > currentTime) {
                    long C1 = ca7.C1(message.from_id);
                    if (user == null && C1 != e) {
                        user = li7.s1(currentAccount).X1(Long.valueOf(C1));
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
            String M0 = jh6.M0(2131748567, null);
            if (i2 == 0) {
                format = M0;
            } else {
                int i4 = i2 - 1;
                if (!dj6.f(currentAccount).i(a)) {
                    int i5 = i;
                    if (i4 != 0) {
                        String k = rjc.k(user, true);
                        String G = jh6.G(i4, "AndOther", new Object[i5]);
                        Object[] objArr = new Object[3];
                        objArr[i5] = M0;
                        objArr[1] = k;
                        objArr[2] = G;
                        format = String.format("%1$s - %2$s %3$s", objArr);
                    } else {
                        String k2 = rjc.k(user, true);
                        Object[] objArr2 = new Object[2];
                        objArr2[i5] = M0;
                        objArr2[1] = k2;
                        format = String.format("%1$s - %2$s", objArr2);
                    }
                } else if (i4 == 0) {
                    String M02 = jh6.M0(2131752143, null);
                    Object[] objArr3 = new Object[2];
                    objArr3[i] = M0;
                    objArr3[1] = M02;
                    format = String.format("%1$s - %2$s", objArr3);
                } else if (i4 != 1 || user == null) {
                    String M03 = jh6.M0(2131752143, null);
                    int i6 = i;
                    String G2 = jh6.G(i4, "AndOther", new Object[i6]);
                    Object[] objArr4 = new Object[3];
                    objArr4[i6] = M0;
                    objArr4[1] = M03;
                    objArr4[2] = G2;
                    format = String.format("%1$s - %2$s %3$s", objArr4);
                } else {
                    Object[] objArr5 = new Object[1];
                    objArr5[i] = rjc.k(user, true);
                    String a0 = jh6.a0("SharingYouAndOtherName", null, 2131745018, objArr5);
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
                at4 at4Var = this.d;
                TextView textView = i7 == 0 ? at4Var.getTextView() : at4Var.getNextTextView();
                if (textView != null) {
                    textView.setEllipsize(TextUtils.TruncateAt.END);
                }
                i7++;
            }
            if (indexOf >= 0) {
                spannableStringBuilder.setSpan(new dgc(am.o(), jwb.w0(jwb.t7, this.q0)), indexOf, M0.length() + indexOf, 18);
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
        ca7 ca7Var = MediaController.y().v0;
        View fragmentView = this.h.getFragmentView();
        boolean z3 = (z || fragmentView == null || (fragmentView.getParent() != null && ((View) fragmentView.getParent()).getVisibility() == 0)) ? z : true;
        boolean z4 = this.T;
        po poVar = this.u0;
        if (ca7Var == null || ca7Var.f1() == 0 || ca7.L4(ca7Var.k)) {
            this.R = null;
            boolean z5 = (!this.a0 || VoIPService.getSharedInstance() == null || VoIPService.getSharedInstance().isHangingUp() || VoIPService.getSharedInstance().getCallState() == 15 || fg5.d()) ? false : true;
            boolean z6 = z5;
            z6 = z5;
            if (!j() && !z5) {
                r02 r02Var = this.n;
                z6 = z5;
                if (r02Var != null) {
                    z6 = z5;
                    if (!fg5.d()) {
                        te2 groupCall = r02Var.getGroupCall();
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
            poVar.d();
            AnimatorSet animatorSet2 = new AnimatorSet();
            this.f = animatorSet2;
            animatorSet2.playTogether(ObjectAnimator.ofFloat(this, "topPadding", 0.0f));
            this.f.setDuration(200L);
            et4 et4Var = this.p0;
            if (et4Var != null) {
                ((ena) et4Var).b(true);
            }
            this.f.addListener(new xs4(this, z2 ? 1 : 0));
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
            setTopPadding(am.N(getStyleHeight()));
            et4 et4Var2 = this.p0;
            if (et4Var2 != null) {
                ((ena) et4Var2).b(true);
                ((ena) this.p0).b(false);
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
                poVar.d();
                this.f = new AnimatorSet();
                et4 et4Var3 = this.p0;
                if (et4Var3 != null) {
                    ((ena) et4Var3).b(true);
                }
                this.f.playTogether(ObjectAnimator.ofFloat(this, "topPadding", am.N(getStyleHeight())));
                this.f.setDuration(200L);
                this.f.addListener(new xs4(this, b));
                this.f.start();
            }
            this.T = true;
            setVisibility(0);
        }
        boolean H = MediaController.y().H();
        dn8 dn8Var = this.c;
        if (H) {
            dn8Var.a(false, !z3);
            this.b.setContentDescription(jh6.M0(2131754925, null));
        } else {
            dn8Var.a(true, !z3);
            this.b.setContentDescription(jh6.M0(2131754926, null));
        }
        if (this.R == ca7Var && i2 == 0) {
            return;
        }
        this.R = ca7Var;
        if (ca7.R4(ca7Var.k) || this.R.h4()) {
            this.W = false;
            t7 t7Var2 = this.G;
            if (t7Var2 != null) {
                t7Var2.setAlpha(1.0f);
                this.G.setEnabled(true);
            }
            this.d.setPadding(0, 0, am.M(44.0f) + this.N, 0);
            spannableStringBuilder = new SpannableStringBuilder(ah4.p(ca7Var.x1(true), " ", ca7Var.z1(true)));
            int i3 = 0;
            while (i3 < 2) {
                at4 at4Var = this.d;
                TextView textView = i3 == 0 ? at4Var.getTextView() : at4Var.getNextTextView();
                if (textView != null) {
                    textView.setEllipsize(TextUtils.TruncateAt.MIDDLE);
                }
                i3++;
            }
            q(false);
        } else {
            this.W = true;
            if (this.G != null) {
                double M0 = ca7Var.M0();
                t7 t7Var3 = this.G;
                if (M0 >= 600.0d) {
                    t7Var3.setAlpha(1.0f);
                    this.G.setEnabled(true);
                    this.d.setPadding(0, 0, am.M(44.0f) + this.N, 0);
                    q(false);
                } else {
                    t7Var3.setAlpha(0.0f);
                    this.G.setEnabled(false);
                    this.d.setPadding(0, 0, this.N, 0);
                }
            } else {
                this.d.setPadding(0, 0, this.N, 0);
            }
            spannableStringBuilder = new SpannableStringBuilder(ah4.p(ca7Var.x1(true), " - ", ca7Var.z1(true)));
            int i4 = 0;
            while (i4 < 2) {
                at4 at4Var2 = this.d;
                TextView textView2 = i4 == 0 ? at4Var2.getTextView() : at4Var2.getNextTextView();
                if (textView2 != null) {
                    textView2.setEllipsize(TextUtils.TruncateAt.END);
                }
                i4++;
            }
        }
        spannableStringBuilder.setSpan(new dgc(am.o(), jwb.w0(jwb.t7, this.q0)), 0, ca7Var.x1(true).length(), 18);
        this.d.b(spannableStringBuilder, !z3 && z4 && this.W);
    }

    public nc1 getCapsuleBlobDrawable() {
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
        int i = jwb.j5;
        ewb ewbVar = this.q0;
        t7 t7Var = new t7(context, null, 0, jwb.w0(i, ewbVar), false, this.q0);
        this.G = t7Var;
        if (t7Var.getIconView() != null) {
            hxb.s(this.G.getIconView(), i, ewbVar, PorterDuff.Mode.SRC_IN);
        }
        this.G.setAdditionalYOffset(am.M(30.0f));
        this.G.setLongClickEnabled(false);
        this.G.setVisibility(8);
        this.G.setTag(null);
        this.G.setShowSubmenuByMove(false);
        this.G.setContentDescription(jh6.M0(2131754800, null));
        this.G.setDelegate(new ts4(this));
        t7 t7Var2 = this.G;
        cxa cxaVar = new cxa();
        this.H = cxaVar;
        t7Var2.setIcon(cxaVar);
        float[] fArr = {1.0f, 1.5f, 2.0f};
        x7 x7Var = new x7(getContext(), ewbVar);
        this.I = x7Var;
        x7Var.setRoundRadiusDp(6.0f);
        this.I.setDrawShadow(true);
        this.I.setOnValueChange(new ia2(this, (byte) 29));
        r7 A = this.G.A(0, R.drawable.msg_speed_slow, jh6.M0(2131744842, null));
        r7[] r7VarArr = this.J;
        r7VarArr[0] = A;
        r7VarArr[1] = this.G.A(1, R.drawable.msg_speed_normal, jh6.M0(2131744843, null));
        r7VarArr[2] = this.G.A(2, R.drawable.msg_speed_medium, jh6.M0(2131744844, null));
        r7VarArr[3] = this.G.A(3, R.drawable.msg_speed_fast, jh6.M0(2131744846, null));
        byte b = 4;
        r7VarArr[4] = this.G.A(4, R.drawable.msg_speed_veryfast, jh6.M0(2131744840, null));
        r7VarArr[5] = this.G.A(5, R.drawable.msg_speed_superfast, jh6.M0(2131744841, null));
        if (am.p >= 3.0f) {
            this.G.setPadding(0, 1, 0, 0);
        }
        this.G.setAdditionalXOffset(am.M(8.0f));
        addView(this.G, b1f.d(36, 36.0f, 53, 0.0f, 0.0f, 36.0f, 0.0f));
        this.G.setOnClickListener(new sg3(this, fArr, (byte) 14));
        this.G.setOnLongClickListener(new xt(this, b));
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

    public final void k(cj6 cj6Var) {
        if (cj6Var != null) {
            org.telegram.ui.ActionBar.e eVar = this.h;
            if (eVar.getParentActivity() instanceof LaunchActivity) {
                LaunchActivity launchActivity = (LaunchActivity) eVar.getParentActivity();
                launchActivity.N0(cj6Var.h.K1);
                pi6 pi6Var = new pi6(2);
                pi6Var.H0(cj6Var.h);
                pi6Var.M0 = new m12((Object) cj6Var, ca7.B0(cj6Var.h.k), (byte) 6);
                launchActivity.t0(pi6Var);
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
            a0 = jh6.M0(2131753887, null);
            if (Math.abs(f - 2.0f) < 0.05f) {
                i = R.raw.speed_2to1;
            }
        } else if (z && i(f2, 1.5f) && i(f, 1.0f)) {
            a0 = jh6.a0("AudioSpeedCustom", null, 2131753889, cxa.a(f2));
            i = R.raw.speed_1to15;
        } else if (z && i(f2, 2.0f) && i(f, 1.5f)) {
            a0 = jh6.M0(2131753888, null);
            i = R.raw.speed_15to2;
        } else {
            a0 = jh6.a0("AudioSpeedCustom", null, 2131753889, cxa.a(f2));
        }
        m41.b0(this.h).Q(i, 36, a0).j();
    }

    public final void m() {
        k7d k7dVar = this.L0;
        if (k7dVar != null) {
            k7dVar.a();
            this.L0 = null;
        }
        for (int i = 0; i < 4; i++) {
            ou7[] ou7VarArr = this.K0;
            ou7 ou7Var = ou7VarArr[i];
            if (ou7Var != null) {
                ou7Var.a();
                ou7VarArr[i] = null;
            }
        }
    }

    public final void n() {
        pf1 pf1Var = this.O;
        if (pf1Var == null || pf1Var.g < 1.0f) {
            this.O0 = true;
        } else {
            this.O0 = false;
            am.g3(new ws4(this, (byte) 0), 150L);
        }
    }

    public final void o(boolean z) {
        te2 te2Var;
        int i;
        TLRPC.User user;
        ValueAnimator valueAnimator;
        b();
        if (!z && (valueAnimator = this.b0.a.f) != null) {
            valueAnimator.cancel();
            this.b0.a.f = null;
        }
        qd0 qd0Var = this.b0.a;
        if (qd0Var.f != null) {
            qd0Var.g = true;
            return;
        }
        int i2 = this.U;
        int i3 = this.n0;
        r02 r02Var = this.n;
        if (i2 == 4) {
            if (r02Var != null) {
                te2Var = r02Var.getGroupCall();
                i3 = this.h.getCurrentAccount();
            } else {
                te2Var = null;
            }
            i = i3;
            user = null;
        } else if (VoIPService.getSharedInstance() != null) {
            te2Var = VoIPService.getSharedInstance().groupCall;
            user = r02Var != null ? null : VoIPService.getSharedInstance().getUser();
            i = VoIPService.getSharedInstance().getAccount();
        } else {
            te2Var = null;
            i = i3;
            user = null;
        }
        if (te2Var != null) {
            ArrayList arrayList = te2Var.e;
            int size = arrayList.size();
            for (int i4 = 0; i4 < 3; i4++) {
                rd0 rd0Var = this.b0;
                if (i4 < size) {
                    rd0Var.b(i4, i, (TLObject) arrayList.get(i4));
                } else {
                    rd0Var.b(i4, i, null);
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
        if (this.U != 4 || te2Var == null) {
            return;
        }
        int min = te2Var.b.rtmp_stream ? 0 : Math.min(3, te2Var.e.size());
        int j = (min == 0 ? 10 : kq1.j(min, 1, 24, 52)) + 3;
        at4 at4Var = this.d;
        if (z) {
            int i7 = ((FrameLayout.LayoutParams) at4Var.getLayoutParams()).leftMargin;
            if (am.M(j) != i7) {
                float translationX = (this.d.getTranslationX() + i7) - am.M(r2);
                this.d.setTranslationX(translationX);
                this.e.setTranslationX(translationX);
                ViewPropertyAnimator duration = this.d.animate().translationX(0.0f).setDuration(220L);
                r63 r63Var = r63.f;
                duration.setInterpolator(r63Var);
                this.e.animate().translationX(0.0f).setDuration(220L).setInterpolator(r63Var);
            }
        } else {
            at4Var.animate().cancel();
            this.e.animate().cancel();
            this.d.setTranslationX(0.0f);
            this.e.setTranslationX(0.0f);
        }
        float f = j;
        this.d.setLayoutParams(b1f.d(-1, 20.0f, 51, f, 5.0f, te2Var.k() ? 90 : 36, 0.0f));
        this.e.setLayoutParams(b1f.d(-1, 20.0f, 51, f, 25.0f, te2Var.k() ? 90 : 36, 0.0f));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        m();
        if (this.o0) {
            k7d k7dVar = new k7d(ru7.e(), this);
            k7dVar.b(ru7.I4);
            k7dVar.b(ru7.K4);
            this.L0 = k7dVar;
            d(true);
        } else {
            for (int i = 0; i < 4; i++) {
                k7d k7dVar2 = new k7d(ru7.f(i), this);
                k7dVar2.b(ru7.h2);
                k7dVar2.b(ru7.i2);
                k7dVar2.b(ru7.j2);
                k7dVar2.b(ru7.x2);
                k7dVar2.b(ru7.D2);
                k7dVar2.b(ru7.x1);
                k7dVar2.b(ru7.H2);
                k7dVar2.b(ru7.g2);
                this.K0[i] = k7dVar2;
                GroupCallMessagesController.getInstance(i).subscribeToCallMessages(0L, this);
            }
            k7d k7dVar3 = new k7d(ru7.e(), this);
            k7dVar3.b(ru7.O4);
            k7dVar3.b(ru7.w2);
            k7dVar3.b(ru7.E2);
            k7dVar3.b(ru7.T4);
            k7dVar3.b(ru7.S4);
            k7dVar3.b(ru7.G2);
            this.L0 = k7dVar3;
            if (rf6.N != null) {
                e(true);
            } else if (VoIPService.getSharedInstance() == null || VoIPService.getSharedInstance().isHangingUp() || VoIPService.getSharedInstance().getCallState() == 15 || fg5.d()) {
                r02 r02Var = this.n;
                if (r02Var != null && this.h.getSendMessagesHelper().A(r02Var.a()) != null && !j()) {
                    c(true);
                } else if (r02Var == null || r02Var.getGroupCall() == null || !r02Var.getGroupCall().A() || fg5.d() || j()) {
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
            ArrayList arrayList = jwb.F0().l;
            if (!arrayList.contains(this)) {
                arrayList.add(this);
            }
            nc1 nc1Var = this.a;
            if (!nc1Var.u) {
                nc1Var.u = true;
                nc1Var.t = SystemClock.elapsedRealtime();
                hj2.d().a(60, nc1Var.F);
            }
            if (VoIPService.getSharedInstance() != null) {
                VoIPService.getSharedInstance().registerStateListener(this);
            }
            boolean z = VoIPService.getSharedInstance() != null && VoIPService.getSharedInstance().isMicMute();
            if (this.P != z && this.y != null) {
                this.P = z;
                this.E.L(z ? 15 : 29);
                z99 z99Var = this.E;
                z99Var.J(z99Var.f - 1, false, true);
                this.y.invalidate();
            }
        } else if (i2 == 4 && !this.l0) {
            this.l0 = true;
            this.m0.run();
        }
        if (this.T && this.S == 0.0f) {
            setTopPadding(am.N(getStyleHeight()));
        }
        this.M0 = 0.0f;
        this.N0 = 0.0f;
    }

    @Override // org.telegram.messenger.voip.VoIPService.StateListener
    public final void onAudioSettingsChanged() {
        boolean z = VoIPService.getSharedInstance() != null && VoIPService.getSharedInstance().isMicMute();
        boolean z2 = this.P;
        nc1 nc1Var = this.a;
        if (z2 != z) {
            this.P = z;
            this.E.L(z ? 15 : 29);
            z99 z99Var = this.E;
            z99Var.J(z99Var.f - 1, false, true);
            this.y.invalidate();
            jwb.F0().c(this.T);
            nc1Var.h(this.T);
        }
        if (this.P) {
            this.N0 = 0.0f;
            jwb.F0().a(0.0f);
            nc1Var.f(0.0f);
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
            am.r(this.m0);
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
            q F0 = jwb.F0();
            ArrayList arrayList = F0.l;
            arrayList.remove(this);
            if (arrayList.isEmpty()) {
                F0.d = F0.b;
                F0.b = null;
                F0.c = null;
            }
            nc1 nc1Var = this.a;
            if (nc1Var.u) {
                nc1Var.u = false;
                hj2.d().g(nc1Var.F);
            }
        }
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().unregisterStateListener(this);
        }
        this.P0 = false;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, am.N(getStyleHeight()));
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
                this.U0.h(new dt4(this.s, groupCallMessage), true);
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
        te2 te2Var;
        b();
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            int i = this.U;
            if (i == 1 || i == 3) {
                int callState = sharedInstance.getCallState();
                if (!sharedInstance.isSwitchingStream() && (callState == 1 || callState == 2 || callState == 6 || callState == 5)) {
                    this.d.b(jh6.M0(2131742963, null), false);
                    return;
                }
                if (sharedInstance.isConference() && (te2Var = sharedInstance.groupCall) != null) {
                    if (te2Var.e.size() <= 1) {
                        this.d.b(jh6.M0(2131751782, null), false);
                        return;
                    }
                    StringBuilder sb = new StringBuilder();
                    for (int i2 = 0; i2 < Math.min(3, sharedInstance.groupCall.e.size()); i2++) {
                        if (i2 > 0) {
                            sb.append(", ");
                        }
                        sb.append(fi3.r(sharedInstance.getAccount(), fi3.n(((TLRPC.GroupCallParticipant) sharedInstance.groupCall.e.get(i2)).peer)));
                    }
                    if (sharedInstance.groupCall.e.size() > 3) {
                        sb.append(" ");
                        sb.append(jh6.G(sharedInstance.groupCall.e.size() - 3, "AndOther", new Object[0]));
                    }
                    this.d.b(sb.toString(), false);
                    return;
                }
                TLRPC.Chat chat = sharedInstance.getChat();
                r02 r02Var = this.n;
                if (chat == null) {
                    if (sharedInstance.getUser() != null) {
                        TLRPC.User user = sharedInstance.getUser();
                        if (r02Var == null || r02Var.i() == null || r02Var.i().id != user.id) {
                            this.d.setText(px2.m(0, user.first_name, user.last_name));
                            return;
                        } else {
                            this.d.setText(jh6.M0(2131745701, null));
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
                    this.d.b(jh6.M0(2131743019, null), false);
                    return;
                }
                boolean W = ve2.W(f);
                at4 at4Var = this.d;
                if (W) {
                    at4Var.b(jh6.M0(2131743019, null), false);
                } else {
                    at4Var.b(jh6.M0(2131742878, null), false);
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
            ewb ewbVar = this.q0;
            if (z3 || Math.abs(z2 - W0[i]) >= 0.05f) {
                r7 r7Var = r7VarArr[i];
                int i2 = jwb.E8;
                r7Var.a(jwb.w0(i2, ewbVar), jwb.w0(i2, ewbVar));
            } else {
                r7 r7Var2 = r7VarArr[i];
                int i3 = jwb.Fi;
                r7Var2.a(jwb.w0(i3, ewbVar), jwb.w0(i3, ewbVar));
            }
            i++;
        }
    }

    public final void r(int i) {
        at4 at4Var;
        at4 at4Var2;
        at4 at4Var3;
        at4 at4Var4;
        if (this.U == i) {
            return;
        }
        b();
        int i2 = this.U;
        nc1 nc1Var = this.a;
        int i3 = 0;
        if (i2 == 3 || i2 == 1) {
            q F0 = jwb.F0();
            ArrayList arrayList = F0.l;
            arrayList.remove(this);
            if (arrayList.isEmpty()) {
                F0.d = F0.b;
                F0.b = null;
                F0.c = null;
            }
            if (nc1Var.u) {
                nc1Var.u = false;
                hj2.d().g(nc1Var.F);
            }
            if (VoIPService.getSharedInstance() != null) {
                VoIPService.getSharedInstance().unregisterStateListener(this);
            }
            ri9 ri9Var = this.U0;
            if (ri9Var != null) {
                ri9Var.h(null, true);
            }
        }
        this.U = i;
        this.r.setWillNotDraw(i != 4);
        if (i != 4) {
            this.h0 = false;
        }
        rd0 rd0Var = this.b0;
        if (rd0Var != null) {
            rd0Var.setStyle(this.U);
            this.b0.setLayoutParams(b1f.e(ru7.s1, getStyleHeight(), 51));
        }
        this.r.setLayoutParams(b1f.d(-1, getStyleHeight(), 51, 0.0f, 0.0f, 0.0f, 0.0f));
        float f = this.S;
        if (f > 0.0f && f != am.N(getStyleHeight())) {
            setTopPadding(am.N(getStyleHeight()));
        }
        ewb ewbVar = this.q0;
        if (i != 6) {
            if (i == 5) {
                this.w.setBackground(jwb.M0(false));
                this.r.setBackgroundColor(0);
                this.r.setTag(Integer.valueOf(jwb.v7));
                int i4 = 0;
                while (true) {
                    at4Var4 = this.d;
                    if (i4 >= 2) {
                        break;
                    }
                    TextView textView = i4 == 0 ? at4Var4.getTextView() : at4Var4.getNextTextView();
                    if (textView != null) {
                        textView.setGravity(19);
                        hxb.X(textView, jwb.u7, ewbVar);
                        textView.setTypeface(Typeface.DEFAULT);
                        textView.setTextSize(1, 15.0f);
                    }
                    i4++;
                }
                at4Var4.setTag(Integer.valueOf(jwb.u7));
                this.e.setVisibility(8);
                this.M.setVisibility(8);
                this.F.setVisibility(8);
                this.b.setVisibility(8);
                this.y.setVisibility(8);
                this.b0.setVisibility(8);
                this.x.setVisibility(0);
                this.x.d();
                this.F.setContentDescription(jh6.M0(2131754896, null));
                t7 t7Var = this.G;
                if (t7Var != null) {
                    t7Var.setVisibility(8);
                    this.G.setTag(null);
                }
                this.d.setLayoutParams(b1f.d(-1, 36.0f, 51, 35.0f, 0.0f, 36.0f, 0.0f));
                return;
            }
            if (i == 0 || i == 2) {
                this.w.setBackground(jwb.M0(false));
                this.r.setBackgroundColor(0);
                this.r.setTag(Integer.valueOf(jwb.v7));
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
                    at4Var = this.d;
                    if (i5 >= 2) {
                        break;
                    }
                    TextView textView2 = i5 == 0 ? at4Var.getTextView() : at4Var.getNextTextView();
                    if (textView2 != null) {
                        textView2.setGravity(19);
                        hxb.X(textView2, jwb.u7, ewbVar);
                        textView2.setTypeface(Typeface.DEFAULT);
                        textView2.setTextSize(1, 15.0f);
                    }
                    i5++;
                }
                at4Var.setTag(Integer.valueOf(jwb.u7));
                ImageView imageView = this.b;
                if (i == 6) {
                    imageView.setLayoutParams(b1f.d(36, 36.0f, 51, 8.0f, 0.0f, 0.0f, 0.0f));
                    this.d.setLayoutParams(b1f.d(-1, 36.0f, 51, 51.0f, 0.0f, 36.0f, 0.0f));
                    this.F.setVisibility(8);
                    return;
                } else {
                    if (i != 0) {
                        imageView.setLayoutParams(b1f.d(36, 36.0f, 51, 8.0f, 0.0f, 0.0f, 0.0f));
                        this.d.setLayoutParams(b1f.d(-1, 36.0f, 51, 51.0f, 0.0f, 36.0f, 0.0f));
                        this.F.setContentDescription(jh6.M0(2131754750, null));
                        return;
                    }
                    imageView.setLayoutParams(b1f.d(36, 36.0f, 51, 3.0f, 0.0f, 0.0f, 0.0f));
                    this.d.setLayoutParams(b1f.d(-1, 36.0f, 51, 37.0f, 0.0f, 36.0f, 0.0f));
                    h();
                    t7 t7Var2 = this.G;
                    if (t7Var2 != null) {
                        t7Var2.setVisibility(0);
                        this.G.setTag(1);
                    }
                    this.F.setContentDescription(jh6.M0(2131754896, null));
                    return;
                }
            }
            if (i == 4) {
                this.w.setBackground(jwb.M0(false));
                this.r.setBackgroundColor(0);
                this.r.setTag(Integer.valueOf(jwb.v7));
                this.y.setVisibility(8);
                this.e.setVisibility(0);
                int i6 = 0;
                while (true) {
                    at4Var3 = this.d;
                    if (i6 >= 2) {
                        break;
                    }
                    TextView textView3 = i6 == 0 ? at4Var3.getTextView() : at4Var3.getNextTextView();
                    if (textView3 != null) {
                        textView3.setGravity(51);
                        hxb.X(textView3, jwb.t7, ewbVar);
                        textView3.setTypeface(am.o());
                        textView3.setTextSize(1, 15.0f);
                    }
                    i6++;
                }
                at4Var3.setTag(Integer.valueOf(jwb.t7));
                this.d.setPadding(0, 0, this.N, 0);
                this.x.setVisibility(8);
                this.x.i();
                r02 r02Var = this.n;
                this.b0.setVisibility(!((r02Var == null || r02Var.getGroupCall() == null || r02Var.getGroupCall().b == null || !r02Var.getGroupCall().b.rtmp_stream) ? false : true) ? 0 : 8);
                if (this.b0.getVisibility() != 8) {
                    o(false);
                } else {
                    this.d.setTranslationX(-am.M(36.0f));
                    this.e.setTranslationX(-am.M(36.0f));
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
                z99 z99Var = this.E;
                z99Var.J(z99Var.f - 1, false, true);
                this.y.invalidate();
                this.r.setBackground(null);
                this.r.setBackgroundColor(0);
                this.x.setVisibility(8);
                this.x.i();
                ArrayList arrayList2 = jwb.F0().l;
                if (!arrayList2.contains(this)) {
                    arrayList2.add(this);
                }
                if (!nc1Var.u) {
                    nc1Var.u = true;
                    nc1Var.t = SystemClock.elapsedRealtime();
                    hj2.d().a(60, nc1Var.F);
                }
                invalidate();
                int i7 = 0;
                while (true) {
                    at4Var2 = this.d;
                    if (i7 >= 2) {
                        break;
                    }
                    TextView textView4 = i7 == 0 ? at4Var2.getTextView() : at4Var2.getNextTextView();
                    if (textView4 != null) {
                        textView4.setGravity(19);
                        hxb.X(textView4, jwb.A7, ewbVar);
                        textView4.setTypeface(am.o());
                        textView4.setTextSize(1, 14.0f);
                    }
                    i7++;
                }
                at4Var2.setTag(Integer.valueOf(jwb.A7));
                this.F.setVisibility(8);
                this.b.setVisibility(8);
                this.e.setVisibility(8);
                this.M.setVisibility(8);
                this.d.setLayoutParams(b1f.d(-2, -2.0f, 17, 0.0f, 0.0f, 0.0f, 0.0f));
                this.d.setPadding(am.M(88.0f), 0, am.M(88.0f) + this.N, 0);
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
        this.w.setBackground(jwb.M0(false));
        this.r.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{jwb.w0(jwb.cl, ewbVar), jwb.w0(jwb.dl, ewbVar)}));
        this.r.setTag(null);
        this.e.setVisibility(8);
        this.M.setVisibility(8);
        this.F.setVisibility(8);
        this.b.setVisibility(8);
        this.y.setVisibility(8);
        this.x.setVisibility(8);
        this.x.i();
        this.b0.setVisibility(8);
        this.d.setTag(Integer.valueOf(jwb.A7));
        while (true) {
            at4 at4Var5 = this.d;
            if (i3 >= 2) {
                at4Var5.setLayoutParams(b1f.d(-2, -2.0f, 17, 0.0f, -1.0f, 0.0f, 0.0f));
                return;
            }
            TextView textView5 = i3 == 0 ? at4Var5.getTextView() : at4Var5.getNextTextView();
            if (textView5 != null) {
                textView5.setGravity(19);
                hxb.X(textView5, jwb.A7, ewbVar);
                textView5.setTypeface(am.o());
                textView5.setTextSize(1, 15.0f);
            }
            i3++;
        }
    }

    public void setDelegate(et4 et4Var) {
        this.p0 = et4Var;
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
        ca9 ca9Var = this.x;
        if (ca9Var != null) {
            ca9Var.setTranslationX(f);
        }
        at4 at4Var = this.d;
        if (at4Var != null) {
            at4Var.setTranslationX(f);
        }
        at4 at4Var2 = this.e;
        if (at4Var2 != null) {
            at4Var2.setTranslationX(f);
        }
        rd0 rd0Var = this.b0;
        if (rd0Var != null) {
            rd0Var.setTranslationX(f);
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

    @Override // bwb
    public final void updateColors() {
        dgc[] dgcVarArr;
        nc1 nc1Var = this.a;
        int i = nc1Var.A;
        if (i >= 0) {
            nc1Var.E = 1.0f;
            nc1Var.a(nc1.e(i));
        }
        int i2 = !i(MediaController.y().z(this.W), 1.0f) ? jwb.Fi : jwb.x7;
        ewb ewbVar = this.q0;
        int w0 = jwb.w0(i2, ewbVar);
        cxa cxaVar = this.H;
        if (cxaVar != null) {
            cxaVar.a.u(w0);
            Paint paint = cxaVar.b;
            if (paint != null) {
                paint.setColor(w0);
            }
        }
        t7 t7Var = this.G;
        if (t7Var != null) {
            Drawable background = t7Var.getBackground();
            if (background == null || background != this.E0) {
                t7 t7Var2 = this.G;
                pg0 f0 = jwb.f0(436207615 & w0, 1, am.M(14.0f));
                this.E0 = f0;
                t7Var2.setBackground(f0);
                this.J0 = w0;
            } else if (w0 != this.J0) {
                this.J0 = w0;
                jwb.H1(background, w0 & 436207615, true);
            }
        }
        if (this.b != null) {
            int w02 = jwb.w0(jwb.w7, ewbVar);
            if (this.F0 == null || w02 != this.H0) {
                ImageView imageView = this.b;
                this.H0 = w02;
                PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(w02, PorterDuff.Mode.MULTIPLY);
                this.F0 = porterDuffColorFilter;
                imageView.setColorFilter(porterDuffColorFilter);
            }
        }
        if (this.F != null) {
            int w03 = jwb.w0(jwb.x7, ewbVar);
            if (this.G0 == null || w03 != this.I0) {
                ImageView imageView2 = this.F;
                this.I0 = w03;
                PorterDuffColorFilter porterDuffColorFilter2 = new PorterDuffColorFilter(w03, PorterDuff.Mode.MULTIPLY);
                this.G0 = porterDuffColorFilter2;
                imageView2.setColorFilter(porterDuffColorFilter2);
            }
        }
        if (this.e != null) {
            int i3 = 0;
            while (i3 < 2) {
                at4 at4Var = this.e;
                TextView textView = i3 == 0 ? at4Var.getTextView() : at4Var.getNextTextView();
                if (textView != null) {
                    textView.setTextColor(jwb.w0(jwb.x7, ewbVar));
                }
                i3++;
            }
        }
        at4 at4Var2 = this.d;
        if (at4Var2 != null) {
            Object tag = at4Var2.getTag();
            if (tag instanceof Integer) {
                int intValue = ((Integer) tag).intValue();
                int i4 = 0;
                while (i4 < 2) {
                    at4 at4Var3 = this.d;
                    TextView textView2 = i4 == 0 ? at4Var3.getTextView() : at4Var3.getNextTextView();
                    if (textView2 != null) {
                        textView2.setTextColor(jwb.w0(intValue, ewbVar));
                        CharSequence text = textView2.getText();
                        if ((text instanceof Spanned) && (dgcVarArr = (dgc[]) ((Spanned) text).getSpans(0, text.length(), dgc.class)) != null) {
                            for (dgc dgcVar : dgcVarArr) {
                                dgcVar.b = jwb.w0(jwb.t7, ewbVar);
                            }
                        }
                    }
                    i4++;
                }
            }
        }
    }

    @Override // bwb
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

    public FragmentContextView(Context context, am3 am3Var, boolean z) {
        this(context, am3Var, null, z, null);
    }
}

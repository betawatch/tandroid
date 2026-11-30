// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.os.Build;
import android.os.SystemClock;
import android.os.Vibrator;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.Property;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.WindowManager;
import android.view.animation.OvershootInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class tc5 implements hq7 {
    public static tc5 f0 = null;
    public static boolean g0 = true;
    public boolean E;
    public boolean F;
    public boolean H;
    public int K;
    public int L;
    public int O;
    public int P;
    public float Q;
    public float R;
    public float S;
    public float T;
    public final pc5 U;
    public final pc5 V;
    public final zc5 W;
    public final s59 X;
    public boolean Y;
    public boolean Z;
    public final rc5 a;
    public boolean a0;
    public final zc b;
    public AnimatorSet b0;
    public final b81 c;
    public final FrameLayout d;
    public final a81 e;
    public ValueAnimator e0;
    public final xc5 f;
    public final int h;
    public WindowManager n;
    public boolean r;
    public WindowManager.LayoutParams s;
    public final jc0 w;
    public final p59 x;
    public boolean y;
    public float G = 0.0f;
    public final int[] I = new int[2];
    public final float[] J = new float[2];
    public float M = -1.0f;
    public float N = -1.0f;
    public boolean c0 = false;
    public float d0 = 0.0f;

    public tc5(final Context context, int i) {
        final byte b = 2;
        final byte b2 = 0;
        this.U = new pc5(this, b2);
        final byte b3 = 1;
        this.V = new pc5(this, b3);
        this.h = i;
        rc5 rc5Var = new rc5(this, context, ViewConfiguration.get(context).getScaledTouchSlop());
        this.a = rc5Var;
        rc5Var.setAlpha(0.7f);
        zc5 zc5Var = new zc5(context, i);
        this.W = zc5Var;
        rc5Var.addView(zc5Var, rwe.e(-1, -1, 17));
        jc0 jc0Var = new jc0(context, true);
        this.w = jc0Var;
        jc0Var.setStyle(5);
        jc0Var.setCentered(true);
        jc0Var.setVisibility(8);
        jc0Var.setDelegate(new ub5(this, b));
        h(false);
        rc5Var.addView(jc0Var, rwe.e(lq7.s1, 36, 49));
        zc zcVar = new zc((byte) 24, context, (Object) this);
        this.b = zcVar;
        b81 b81Var = new b81(this, context);
        this.c = b81Var;
        zcVar.addView(b81Var);
        FrameLayout frameLayout = new FrameLayout(context);
        this.d = frameLayout;
        s59 s59Var = new s59(context);
        this.X = s59Var;
        s59Var.setScaleType(ImageView.ScaleType.CENTER);
        p59 p59Var = new p59(R.raw.group_pip_delete_icon, hl.M(40.0f), hl.M(40.0f), true, null);
        this.x = p59Var;
        p59Var.h = true;
        s59Var.setAnimation(p59Var);
        s59Var.setColorFilter(-1);
        frameLayout.addView(s59Var, rwe.d(40, 40.0f, 17, 0.0f, 0.0f, 0.0f, 25.0f));
        a81 a81Var = new a81(this, context, b);
        this.e = a81Var;
        a81Var.setOnClickListener(new yh3(this, (byte) 29));
        a81Var.setClipChildren(false);
        final xc5 xc5Var = new xc5(context);
        xc5Var.f = new RectF();
        Paint paint = new Paint(1);
        xc5Var.h = paint;
        xc5Var.x = true;
        xc5Var.setOrientation(1);
        xc5Var.y = i;
        paint.setAlpha(lq7.J3);
        wc5 wc5Var = new wc5(context);
        wc5Var.setPadding(hl.M(8.0f), hl.M(8.0f), hl.M(8.0f), hl.M(8.0f));
        de0 de0Var = new de0(context);
        xc5Var.e = de0Var;
        de0Var.setRoundRadius(hl.M(22.0f));
        wc5Var.addView(de0Var, rwe.c(44.0f, 44));
        int M = hl.M(6.0f);
        int o = fn2.o(-1, 76);
        wc5Var.setBackground(xrb.i0(M, M, M, M, 0, o, o));
        wc5Var.setOnClickListener(new uc5(xc5Var, b2));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        TextView textView = new TextView(context);
        xc5Var.a = textView;
        textView.setTextColor(-1);
        textView.setTextSize(15.0f);
        textView.setMaxLines(2);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setTypeface(hl.o());
        TextView m = tn8.m(linearLayout, textView, rwe.o(-1, -2), context);
        xc5Var.b = m;
        m.setTextSize(12.0f);
        m.setTextColor(fn2.o(-1, lq7.i2));
        linearLayout.addView(m, rwe.o(-1, -2));
        wc5Var.addView(linearLayout, rwe.d(-1, -2.0f, 16, 55.0f, 0.0f, 0.0f, 0.0f));
        xc5Var.addView(wc5Var, rwe.t(-1, -2, 0, 10, 10, 10, 10));
        nqc nqcVar = new nqc(context, 44.0f);
        xc5Var.c = nqcVar;
        nqcVar.setTextSize(12);
        nqcVar.setOnClickListener(new View.OnClickListener() { // from class: vc5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b2;
                Context context2 = context;
                xc5 xc5Var2 = xc5Var;
                switch (b4) {
                    case 0:
                        if (VoIPService.getSharedInstance() != null) {
                            VoIPService.getSharedInstance().toggleSpeakerphoneOrShowRouteSheet(xc5Var2.getContext(), Settings.canDrawOverlays(context2));
                            break;
                        }
                        break;
                    case 1:
                        if (VoIPService.getSharedInstance() != null) {
                            if (!VoIPService.getSharedInstance().mutedByAdmin()) {
                                VoIPService.getSharedInstance().setMicMute(!VoIPService.getSharedInstance().isMicMute(), false, true);
                                break;
                            } else {
                                TextView[] textViewArr = xc5Var2.d.h;
                                hl.A3(textViewArr[0]);
                                hl.A3(textViewArr[1]);
                                try {
                                    Vibrator vibrator = (Vibrator) context2.getSystemService("vibrator");
                                    if (vibrator != null) {
                                        vibrator.vibrate(200L);
                                        break;
                                    }
                                } catch (Exception e) {
                                    ed4.g(e, true);
                                    return;
                                }
                            }
                        }
                        break;
                    default:
                        lb5.m1(xc5Var2.getContext(), new zf1(context2, (byte) 3), Settings.canDrawOverlays(context2), false);
                        break;
                }
            }
        });
        nqcVar.setCheckable(true);
        nqcVar.a(fn2.o(-1, 38), fn2.o(-1, 76));
        nqc nqcVar2 = new nqc(context, 44.0f);
        xc5Var.d = nqcVar2;
        nqcVar2.setTextSize(12);
        nqcVar2.setOnClickListener(new View.OnClickListener() { // from class: vc5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b3;
                Context context2 = context;
                xc5 xc5Var2 = xc5Var;
                switch (b4) {
                    case 0:
                        if (VoIPService.getSharedInstance() != null) {
                            VoIPService.getSharedInstance().toggleSpeakerphoneOrShowRouteSheet(xc5Var2.getContext(), Settings.canDrawOverlays(context2));
                            break;
                        }
                        break;
                    case 1:
                        if (VoIPService.getSharedInstance() != null) {
                            if (!VoIPService.getSharedInstance().mutedByAdmin()) {
                                VoIPService.getSharedInstance().setMicMute(!VoIPService.getSharedInstance().isMicMute(), false, true);
                                break;
                            } else {
                                TextView[] textViewArr = xc5Var2.d.h;
                                hl.A3(textViewArr[0]);
                                hl.A3(textViewArr[1]);
                                try {
                                    Vibrator vibrator = (Vibrator) context2.getSystemService("vibrator");
                                    if (vibrator != null) {
                                        vibrator.vibrate(200L);
                                        break;
                                    }
                                } catch (Exception e) {
                                    ed4.g(e, true);
                                    return;
                                }
                            }
                        }
                        break;
                    default:
                        lb5.m1(xc5Var2.getContext(), new zf1(context2, (byte) 3), Settings.canDrawOverlays(context2), false);
                        break;
                }
            }
        });
        nqc nqcVar3 = new nqc(context, 44.0f);
        nqcVar3.setTextSize(12);
        nqcVar3.c(R.drawable.calls_decline, -1, -3257782, 0.3f, false, xd6.M0(2131743008, null), false, false);
        nqcVar3.setOnClickListener(new View.OnClickListener() { // from class: vc5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b;
                Context context2 = context;
                xc5 xc5Var2 = xc5Var;
                switch (b4) {
                    case 0:
                        if (VoIPService.getSharedInstance() != null) {
                            VoIPService.getSharedInstance().toggleSpeakerphoneOrShowRouteSheet(xc5Var2.getContext(), Settings.canDrawOverlays(context2));
                            break;
                        }
                        break;
                    case 1:
                        if (VoIPService.getSharedInstance() != null) {
                            if (!VoIPService.getSharedInstance().mutedByAdmin()) {
                                VoIPService.getSharedInstance().setMicMute(!VoIPService.getSharedInstance().isMicMute(), false, true);
                                break;
                            } else {
                                TextView[] textViewArr = xc5Var2.d.h;
                                hl.A3(textViewArr[0]);
                                hl.A3(textViewArr[1]);
                                try {
                                    Vibrator vibrator = (Vibrator) context2.getSystemService("vibrator");
                                    if (vibrator != null) {
                                        vibrator.vibrate(200L);
                                        break;
                                    }
                                } catch (Exception e) {
                                    ed4.g(e, true);
                                    return;
                                }
                            }
                        }
                        break;
                    default:
                        lb5.m1(xc5Var2.getContext(), new zf1(context2, (byte) 3), Settings.canDrawOverlays(context2), false);
                        break;
                }
            }
        });
        knc kncVar = new knc(context);
        kncVar.setChildSize(68);
        kncVar.setUseStartPadding(false);
        kncVar.addView(nqcVar, rwe.c(63.0f, 68));
        kncVar.addView(nqcVar2, rwe.c(63.0f, 68));
        kncVar.addView(nqcVar3, rwe.c(63.0f, 68));
        xc5Var.setWillNotDraw(false);
        xc5Var.addView(kncVar, rwe.t(-1, -2, 0, 6, 0, 6, 0));
        this.f = xc5Var;
        a81Var.addView(xc5Var, rwe.c(-2.0f, -2));
    }

    public static WindowManager.LayoutParams b(Context context) {
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        layoutParams.height = hl.M(105.0f);
        layoutParams.width = hl.M(105.0f);
        layoutParams.gravity = 51;
        layoutParams.format = -3;
        if (!Settings.canDrawOverlays(context)) {
            layoutParams.type = 99;
        } else if (Build.VERSION.SDK_INT >= 26) {
            layoutParams.type = 2038;
        } else {
            layoutParams.type = 2003;
        }
        layoutParams.flags = 520;
        return layoutParams;
    }

    public static void c() {
        tc5 tc5Var = f0;
        if (tc5Var != null) {
            tc5Var.f(false);
            tc5 tc5Var2 = f0;
            WindowManager windowManager = tc5Var2.n;
            rc5 rc5Var = tc5Var2.a;
            rc5Var.animate().scaleX(0.5f).scaleY(0.5f).alpha(0.0f).setListener(new nc5(rc5Var, tc5Var2.b, tc5Var2.d, windowManager, tc5Var2.e)).start();
            f0.e();
            f0 = null;
            ed5.d();
            lq7.e().k(lq7.E2, new Object[0]);
        }
    }

    public static boolean d() {
        VoIPService sharedInstance;
        if (av9.d() || f0 != null) {
            return true;
        }
        if (!a.G || (sharedInstance = VoIPService.getSharedInstance()) == null || sharedInstance.groupCall == null || sharedInstance.isHangingUp() || g0) {
            return false;
        }
        return a.y || !lb5.t5;
    }

    public static void k(Context context) {
        tc5 tc5Var;
        ed5 ed5Var;
        ed5.e();
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        boolean z = (sharedInstance == null || sharedInstance.groupCall == null || sharedInstance.isHangingUp()) ? false : true;
        Context context2 = a.b;
        Typeface typeface = hl.a;
        boolean canDrawOverlays = Settings.canDrawOverlays(context2);
        Activity X = hl.X(context);
        boolean z2 = !av9.d() && (!canDrawOverlays ? !z || g0 || X == null || a.y || lb5.t5 || hl.G1(X) || !((ed5Var = ed5.e) == null || ed5Var.b == null) : !z || g0 || (!a.y && lb5.t5));
        if (z2 && (tc5Var = f0) != null && tc5Var.r != canDrawOverlays) {
            c();
        }
        if (!z2) {
            tc5 tc5Var2 = f0;
            if (tc5Var2 != null && !tc5Var2.r) {
                tc5Var2.a.setVisibility(8);
            }
            c();
            return;
        }
        int account = sharedInstance.getAccount();
        if (f0 == null) {
            boolean canDrawOverlays2 = Settings.canDrawOverlays(a.b);
            Activity X2 = hl.X(context);
            if (canDrawOverlays2 || X2 != null) {
                tc5 tc5Var3 = new tc5(context, account);
                f0 = tc5Var3;
                tc5Var3.r = canDrawOverlays2;
                WindowManager windowManager = canDrawOverlays2 ? (WindowManager) a.b.getSystemService("window") : X2.getWindowManager();
                f0.n = windowManager;
                WindowManager.LayoutParams b = b(context);
                b.width = -1;
                b.height = -1;
                b.dimAmount = 0.25f;
                b.flags = 522;
                windowManager.addView(f0.e, b);
                f0.e.setVisibility(8);
                WindowManager.LayoutParams b2 = b(context);
                b2.gravity = 81;
                b2.width = hl.M(100.0f);
                b2.height = hl.M(150.0f);
                windowManager.addView(f0.b, b2);
                WindowManager.LayoutParams b3 = b(context);
                tc5 tc5Var4 = f0;
                tc5Var4.s = b3;
                windowManager.addView(tc5Var4.a, b3);
                WindowManager.LayoutParams b4 = b(context);
                b4.gravity = 81;
                b4.width = hl.M(100.0f);
                b4.height = hl.M(150.0f);
                windowManager.addView(f0.d, b4);
                f0.b.setVisibility(8);
                f0.a.setScaleX(0.5f);
                f0.a.setScaleY(0.5f);
                f0.a.setAlpha(0.0f);
                f0.a.animate().alpha(0.7f).scaleY(1.0f).scaleX(1.0f).setDuration(350L).setInterpolator(new OvershootInterpolator()).start();
                lq7.f(f0.h).a(f0, lq7.v2);
                lq7.e().a(f0, lq7.R4);
                lq7.e().a(f0, lq7.C2);
                ed5.d();
            }
        }
        tc5 tc5Var5 = f0;
        if (tc5Var5 != null) {
            jc0 jc0Var = tc5Var5.w;
            if (jc0Var.getTag() == null) {
                jc0Var.animate().setListener(null).cancel();
                if (jc0Var.getVisibility() != 0) {
                    jc0Var.setVisibility(0);
                    jc0Var.setAlpha(0.0f);
                    jc0Var.setScaleX(0.5f);
                    jc0Var.setScaleY(0.5f);
                }
                jc0Var.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
                jc0Var.setTag(1);
            }
        }
    }

    public final void a() {
        boolean z = this.Z || this.y;
        if (this.a0 != z) {
            this.a0 = z;
            rc5 rc5Var = this.a;
            if (z) {
                rc5Var.animate().alpha(1.0f).start();
            } else {
                rc5Var.animate().alpha(0.7f).start();
            }
            this.W.setPressedState(z);
        }
    }

    @Override // hq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == lq7.v2 || i == lq7.R4) {
            h(true);
        } else if (i == lq7.C2) {
            k(a.b);
        }
    }

    public final void e() {
        lq7.f(this.h).n(this, lq7.v2);
        lq7.e().n(this, lq7.R4);
        lq7.e().n(this, lq7.E2);
        lq7.e().n(this, lq7.C2);
    }

    public final void f(boolean z) {
        if (z != this.y) {
            this.y = z;
            a81 a81Var = this.e;
            a81Var.animate().setListener(null).cancel();
            boolean z2 = this.y;
            xc5 xc5Var = this.f;
            if (z2) {
                if (a81Var.getVisibility() != 0) {
                    a81Var.setVisibility(0);
                    a81Var.setAlpha(0.0f);
                    xc5Var.setScaleX(0.7f);
                    xc5Var.setScaleY(0.7f);
                }
                a81Var.getViewTreeObserver().addOnPreDrawListener(new gb(this, (byte) 4));
                a81Var.animate().alpha(1.0f).setDuration(150L).start();
                xc5Var.animate().scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
            } else {
                xc5Var.animate().scaleX(0.7f).scaleY(0.7f).setDuration(150L).start();
                a81Var.animate().alpha(0.0f).setDuration(150L).setListener(new oc5(this, (byte) 1)).start();
            }
        }
        a();
    }

    public final void g(boolean z) {
        if (this.E != z) {
            this.E = z;
            AnimatorSet animatorSet = this.b0;
            if (animatorSet != null) {
                animatorSet.removeAllListeners();
                this.b0.cancel();
            }
            byte b = 0;
            b81 b81Var = this.c;
            if (!z) {
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.b0 = animatorSet2;
                animatorSet2.playTogether(ObjectAnimator.ofFloat(b81Var, (Property<b81, Float>) View.ALPHA, b81Var.getAlpha(), 0.0f), ObjectAnimator.ofFloat(b81Var, (Property<b81, Float>) View.SCALE_X, b81Var.getScaleX(), 0.5f), ObjectAnimator.ofFloat(b81Var, (Property<b81, Float>) View.SCALE_Y, b81Var.getScaleY(), 0.5f));
                this.b0.addListener(new oc5(this, b));
                this.b0.setDuration(150L);
                this.b0.start();
                return;
            }
            zc zcVar = this.b;
            if (zcVar.getVisibility() != 0) {
                zcVar.setVisibility(0);
                b81Var.setAlpha(0.0f);
                b81Var.setScaleX(0.5f);
                b81Var.setScaleY(0.5f);
                this.x.H(0);
            }
            AnimatorSet animatorSet3 = new AnimatorSet();
            this.b0 = animatorSet3;
            animatorSet3.playTogether(ObjectAnimator.ofFloat(b81Var, (Property<b81, Float>) View.ALPHA, b81Var.getAlpha(), 1.0f), ObjectAnimator.ofFloat(b81Var, (Property<b81, Float>) View.SCALE_X, b81Var.getScaleX(), 1.0f), ObjectAnimator.ofFloat(b81Var, (Property<b81, Float>) View.SCALE_Y, b81Var.getScaleY(), 1.0f));
            this.b0.setDuration(150L).start();
        }
    }

    public final void h(boolean z) {
        jc0 jc0Var = this.w;
        ic0 ic0Var = jc0Var.a;
        if (ic0Var.f != null) {
            ic0Var.g = true;
            return;
        }
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        ed2 ed2Var = sharedInstance != null ? sharedInstance.groupCall : null;
        int i = 0;
        int i2 = this.h;
        if (ed2Var == null) {
            while (i < 3) {
                jc0Var.b(i, i2, null);
                i++;
            }
            jc0Var.a(z);
            return;
        }
        ArrayList arrayList = ed2Var.e;
        long selfId = sharedInstance.getSelfId();
        int size = arrayList.size();
        int i3 = 0;
        while (i < 2) {
            if (i3 < size) {
                TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) arrayList.get(i3);
                if (a77.B1(groupCallParticipant.peer) != selfId && SystemClock.uptimeMillis() - groupCallParticipant.lastSpeakTime <= 500) {
                    jc0Var.b(i, i2, groupCallParticipant);
                }
                i3++;
            } else {
                jc0Var.b(i, i2, null);
            }
            i++;
            i3++;
        }
        jc0Var.b(2, i2, null);
        jc0Var.a(z);
    }

    public final void i() {
        float max = Math.max(this.s.x, -hl.M(36.0f));
        int i = hl.q.x;
        rc5 rc5Var = this.a;
        float min = Math.min(max, hl.M(36.0f) + (i - rc5Var.getMeasuredWidth()));
        jc0 jc0Var = this.w;
        if (min < 0.0f) {
            jc0Var.setTranslationX(Math.abs(min) / 3.0f);
        } else if (min > i - rc5Var.getMeasuredWidth()) {
            jc0Var.setTranslationX((-Math.abs(min - (i - rc5Var.getMeasuredWidth()))) / 3.0f);
        } else {
            jc0Var.setTranslationX(0.0f);
        }
    }

    public final void j() {
        float f = this.P - this.S;
        zc zcVar = this.b;
        float measuredWidth = (zcVar.getMeasuredWidth() / 2.0f) + f;
        rc5 rc5Var = this.a;
        float measuredHeight = (((zcVar.getMeasuredHeight() / 2.0f) + (this.O - this.T)) - (rc5Var.getMeasuredHeight() / 2.0f)) - hl.M(25.0f);
        WindowManager.LayoutParams layoutParams = this.s;
        float f2 = this.Q;
        float f3 = this.d0;
        float f4 = 1.0f - f3;
        layoutParams.x = (int) (((measuredWidth - (rc5Var.getMeasuredWidth() / 2.0f)) * f3) + (f2 * f4));
        layoutParams.y = (int) ((measuredHeight * f3) + (f4 * this.R));
        i();
        if (rc5Var.getParent() != null) {
            this.n.updateViewLayout(rc5Var, this.s);
        }
    }
}

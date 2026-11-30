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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class pb5 implements ap7 {
    public static pb5 f0 = null;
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
    public final lb5 U;
    public final lb5 V;
    public final vb5 W;
    public final m49 X;
    public boolean Y;
    public boolean Z;
    public final nb5 a;
    public boolean a0;
    public final yc b;
    public AnimatorSet b0;
    public final b81 c;
    public final FrameLayout d;
    public final a81 e;
    public ValueAnimator e0;
    public final tb5 f;
    public final int h;
    public WindowManager n;
    public boolean r;
    public WindowManager.LayoutParams s;
    public final jc0 w;
    public final j49 x;
    public boolean y;
    public float G = 0.0f;
    public final int[] I = new int[2];
    public final float[] J = new float[2];
    public float M = -1.0f;
    public float N = -1.0f;
    public boolean c0 = false;
    public float d0 = 0.0f;

    public pb5(final Context context, int i) {
        final byte b = 2;
        final byte b2 = 0;
        this.U = new lb5(this, b2);
        final byte b3 = 1;
        this.V = new lb5(this, b3);
        this.h = i;
        nb5 nb5Var = new nb5(this, context, ViewConfiguration.get(context).getScaledTouchSlop());
        this.a = nb5Var;
        nb5Var.setAlpha(0.7f);
        vb5 vb5Var = new vb5(context, i);
        this.W = vb5Var;
        nb5Var.addView(vb5Var, que.e(-1, -1, 17));
        jc0 jc0Var = new jc0(context, true);
        this.w = jc0Var;
        jc0Var.setStyle(5);
        jc0Var.setCentered(true);
        jc0Var.setVisibility(8);
        jc0Var.setDelegate(new ib5(this, b2));
        h(false);
        nb5Var.addView(jc0Var, que.e(ep7.s1, 36, 49));
        yc ycVar = new yc((byte) 24, context, (Object) this);
        this.b = ycVar;
        b81 b81Var = new b81(this, context);
        this.c = b81Var;
        ycVar.addView(b81Var);
        FrameLayout frameLayout = new FrameLayout(context);
        this.d = frameLayout;
        m49 m49Var = new m49(context);
        this.X = m49Var;
        m49Var.setScaleType(ImageView.ScaleType.CENTER);
        j49 j49Var = new j49(R.raw.group_pip_delete_icon, gl.M(40.0f), gl.M(40.0f), true, null);
        this.x = j49Var;
        j49Var.h = true;
        m49Var.setAnimation(j49Var);
        m49Var.setColorFilter(-1);
        frameLayout.addView(m49Var, que.d(40, 40.0f, 17, 0.0f, 0.0f, 0.0f, 25.0f));
        a81 a81Var = new a81(this, context, b);
        this.e = a81Var;
        a81Var.setOnClickListener(new vh3(this, (byte) 29));
        a81Var.setClipChildren(false);
        final tb5 tb5Var = new tb5(context);
        tb5Var.f = new RectF();
        Paint paint = new Paint(1);
        tb5Var.h = paint;
        tb5Var.x = true;
        tb5Var.setOrientation(1);
        tb5Var.y = i;
        paint.setAlpha(ep7.J3);
        sb5 sb5Var = new sb5(context);
        sb5Var.setPadding(gl.M(8.0f), gl.M(8.0f), gl.M(8.0f), gl.M(8.0f));
        de0 de0Var = new de0(context);
        tb5Var.e = de0Var;
        de0Var.setRoundRadius(gl.M(22.0f));
        sb5Var.addView(de0Var, que.c(44.0f, 44));
        int M = gl.M(6.0f);
        int o = en2.o(-1, 76);
        sb5Var.setBackground(pqb.i0(M, M, M, M, 0, o, o));
        sb5Var.setOnClickListener(new qb5(tb5Var, b2));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        TextView textView = new TextView(context);
        tb5Var.a = textView;
        textView.setTextColor(-1);
        textView.setTextSize(15.0f);
        textView.setMaxLines(2);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setTypeface(gl.o());
        TextView m = km8.m(linearLayout, textView, que.o(-1, -2), context);
        tb5Var.b = m;
        m.setTextSize(12.0f);
        m.setTextColor(en2.o(-1, ep7.i2));
        linearLayout.addView(m, que.o(-1, -2));
        sb5Var.addView(linearLayout, que.d(-1, -2.0f, 16, 55.0f, 0.0f, 0.0f, 0.0f));
        tb5Var.addView(sb5Var, que.t(-1, -2, 0, 10, 10, 10, 10));
        dpc dpcVar = new dpc(context, 44.0f);
        tb5Var.c = dpcVar;
        dpcVar.setTextSize(12);
        dpcVar.setOnClickListener(new View.OnClickListener() { // from class: rb5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b2;
                Context context2 = context;
                tb5 tb5Var2 = tb5Var;
                switch (b4) {
                    case 0:
                        if (VoIPService.getSharedInstance() != null) {
                            VoIPService.getSharedInstance().toggleSpeakerphoneOrShowRouteSheet(tb5Var2.getContext(), Settings.canDrawOverlays(context2));
                            break;
                        }
                        break;
                    case 1:
                        if (VoIPService.getSharedInstance() != null) {
                            if (!VoIPService.getSharedInstance().mutedByAdmin()) {
                                VoIPService.getSharedInstance().setMicMute(!VoIPService.getSharedInstance().isMicMute(), false, true);
                                break;
                            } else {
                                TextView[] textViewArr = tb5Var2.d.h;
                                gl.A3(textViewArr[0]);
                                gl.A3(textViewArr[1]);
                                try {
                                    Vibrator vibrator = (Vibrator) context2.getSystemService("vibrator");
                                    if (vibrator != null) {
                                        vibrator.vibrate(200L);
                                        break;
                                    }
                                } catch (Exception e) {
                                    yc4.g(e, true);
                                    return;
                                }
                            }
                        }
                        break;
                    default:
                        ha5.m1(tb5Var2.getContext(), new zf1(context2, (byte) 3), Settings.canDrawOverlays(context2), false);
                        break;
                }
            }
        });
        dpcVar.setCheckable(true);
        dpcVar.a(en2.o(-1, 38), en2.o(-1, 76));
        dpc dpcVar2 = new dpc(context, 44.0f);
        tb5Var.d = dpcVar2;
        dpcVar2.setTextSize(12);
        dpcVar2.setOnClickListener(new View.OnClickListener() { // from class: rb5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b3;
                Context context2 = context;
                tb5 tb5Var2 = tb5Var;
                switch (b4) {
                    case 0:
                        if (VoIPService.getSharedInstance() != null) {
                            VoIPService.getSharedInstance().toggleSpeakerphoneOrShowRouteSheet(tb5Var2.getContext(), Settings.canDrawOverlays(context2));
                            break;
                        }
                        break;
                    case 1:
                        if (VoIPService.getSharedInstance() != null) {
                            if (!VoIPService.getSharedInstance().mutedByAdmin()) {
                                VoIPService.getSharedInstance().setMicMute(!VoIPService.getSharedInstance().isMicMute(), false, true);
                                break;
                            } else {
                                TextView[] textViewArr = tb5Var2.d.h;
                                gl.A3(textViewArr[0]);
                                gl.A3(textViewArr[1]);
                                try {
                                    Vibrator vibrator = (Vibrator) context2.getSystemService("vibrator");
                                    if (vibrator != null) {
                                        vibrator.vibrate(200L);
                                        break;
                                    }
                                } catch (Exception e) {
                                    yc4.g(e, true);
                                    return;
                                }
                            }
                        }
                        break;
                    default:
                        ha5.m1(tb5Var2.getContext(), new zf1(context2, (byte) 3), Settings.canDrawOverlays(context2), false);
                        break;
                }
            }
        });
        dpc dpcVar3 = new dpc(context, 44.0f);
        dpcVar3.setTextSize(12);
        dpcVar3.c(R.drawable.calls_decline, -1, -3257782, 0.3f, false, sc6.M0(2131743008, null), false, false);
        dpcVar3.setOnClickListener(new View.OnClickListener() { // from class: rb5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b;
                Context context2 = context;
                tb5 tb5Var2 = tb5Var;
                switch (b4) {
                    case 0:
                        if (VoIPService.getSharedInstance() != null) {
                            VoIPService.getSharedInstance().toggleSpeakerphoneOrShowRouteSheet(tb5Var2.getContext(), Settings.canDrawOverlays(context2));
                            break;
                        }
                        break;
                    case 1:
                        if (VoIPService.getSharedInstance() != null) {
                            if (!VoIPService.getSharedInstance().mutedByAdmin()) {
                                VoIPService.getSharedInstance().setMicMute(!VoIPService.getSharedInstance().isMicMute(), false, true);
                                break;
                            } else {
                                TextView[] textViewArr = tb5Var2.d.h;
                                gl.A3(textViewArr[0]);
                                gl.A3(textViewArr[1]);
                                try {
                                    Vibrator vibrator = (Vibrator) context2.getSystemService("vibrator");
                                    if (vibrator != null) {
                                        vibrator.vibrate(200L);
                                        break;
                                    }
                                } catch (Exception e) {
                                    yc4.g(e, true);
                                    return;
                                }
                            }
                        }
                        break;
                    default:
                        ha5.m1(tb5Var2.getContext(), new zf1(context2, (byte) 3), Settings.canDrawOverlays(context2), false);
                        break;
                }
            }
        });
        cmc cmcVar = new cmc(context);
        cmcVar.setChildSize(68);
        cmcVar.setUseStartPadding(false);
        cmcVar.addView(dpcVar, que.c(63.0f, 68));
        cmcVar.addView(dpcVar2, que.c(63.0f, 68));
        cmcVar.addView(dpcVar3, que.c(63.0f, 68));
        tb5Var.setWillNotDraw(false);
        tb5Var.addView(cmcVar, que.t(-1, -2, 0, 6, 0, 6, 0));
        this.f = tb5Var;
        a81Var.addView(tb5Var, que.c(-2.0f, -2));
    }

    public static WindowManager.LayoutParams b(Context context) {
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        layoutParams.height = gl.M(105.0f);
        layoutParams.width = gl.M(105.0f);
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
        pb5 pb5Var = f0;
        if (pb5Var != null) {
            pb5Var.f(false);
            pb5 pb5Var2 = f0;
            WindowManager windowManager = pb5Var2.n;
            nb5 nb5Var = pb5Var2.a;
            nb5Var.animate().scaleX(0.5f).scaleY(0.5f).alpha(0.0f).setListener(new jb5(nb5Var, pb5Var2.b, pb5Var2.d, windowManager, pb5Var2.e)).start();
            f0.e();
            f0 = null;
            ac5.d();
            ep7.e().k(ep7.F2, new Object[0]);
        }
    }

    public static boolean d() {
        VoIPService sharedInstance;
        if (st9.d() || f0 != null) {
            return true;
        }
        if (!a.G || (sharedInstance = VoIPService.getSharedInstance()) == null || sharedInstance.groupCall == null || sharedInstance.isHangingUp() || g0) {
            return false;
        }
        return a.y || !ha5.t5;
    }

    public static void k(Context context) {
        pb5 pb5Var;
        ac5 ac5Var;
        ac5.e();
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        boolean z = (sharedInstance == null || sharedInstance.groupCall == null || sharedInstance.isHangingUp()) ? false : true;
        Context context2 = a.b;
        Typeface typeface = gl.a;
        boolean canDrawOverlays = Settings.canDrawOverlays(context2);
        Activity X = gl.X(context);
        boolean z2 = !st9.d() && (!canDrawOverlays ? !z || g0 || X == null || a.y || ha5.t5 || gl.G1(X) || !((ac5Var = ac5.e) == null || ac5Var.b == null) : !z || g0 || (!a.y && ha5.t5));
        if (z2 && (pb5Var = f0) != null && pb5Var.r != canDrawOverlays) {
            c();
        }
        if (!z2) {
            pb5 pb5Var2 = f0;
            if (pb5Var2 != null && !pb5Var2.r) {
                pb5Var2.a.setVisibility(8);
            }
            c();
            return;
        }
        int account = sharedInstance.getAccount();
        if (f0 == null) {
            boolean canDrawOverlays2 = Settings.canDrawOverlays(a.b);
            Activity X2 = gl.X(context);
            if (canDrawOverlays2 || X2 != null) {
                pb5 pb5Var3 = new pb5(context, account);
                f0 = pb5Var3;
                pb5Var3.r = canDrawOverlays2;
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
                b2.width = gl.M(100.0f);
                b2.height = gl.M(150.0f);
                windowManager.addView(f0.b, b2);
                WindowManager.LayoutParams b3 = b(context);
                pb5 pb5Var4 = f0;
                pb5Var4.s = b3;
                windowManager.addView(pb5Var4.a, b3);
                WindowManager.LayoutParams b4 = b(context);
                b4.gravity = 81;
                b4.width = gl.M(100.0f);
                b4.height = gl.M(150.0f);
                windowManager.addView(f0.d, b4);
                f0.b.setVisibility(8);
                f0.a.setScaleX(0.5f);
                f0.a.setScaleY(0.5f);
                f0.a.setAlpha(0.0f);
                f0.a.animate().alpha(0.7f).scaleY(1.0f).scaleX(1.0f).setDuration(350L).setInterpolator(new OvershootInterpolator()).start();
                ep7.f(f0.h).a(f0, ep7.w2);
                ep7.e().a(f0, ep7.R4);
                ep7.e().a(f0, ep7.D2);
                ac5.d();
            }
        }
        pb5 pb5Var5 = f0;
        if (pb5Var5 != null) {
            jc0 jc0Var = pb5Var5.w;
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
            nb5 nb5Var = this.a;
            if (z) {
                nb5Var.animate().alpha(1.0f).start();
            } else {
                nb5Var.animate().alpha(0.7f).start();
            }
            this.W.setPressedState(z);
        }
    }

    @Override // ap7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ep7.w2 || i == ep7.R4) {
            h(true);
        } else if (i == ep7.D2) {
            k(a.b);
        }
    }

    public final void e() {
        ep7.f(this.h).n(this, ep7.w2);
        ep7.e().n(this, ep7.R4);
        ep7.e().n(this, ep7.F2);
        ep7.e().n(this, ep7.D2);
    }

    public final void f(boolean z) {
        if (z != this.y) {
            this.y = z;
            a81 a81Var = this.e;
            a81Var.animate().setListener(null).cancel();
            boolean z2 = this.y;
            tb5 tb5Var = this.f;
            if (z2) {
                if (a81Var.getVisibility() != 0) {
                    a81Var.setVisibility(0);
                    a81Var.setAlpha(0.0f);
                    tb5Var.setScaleX(0.7f);
                    tb5Var.setScaleY(0.7f);
                }
                a81Var.getViewTreeObserver().addOnPreDrawListener(new fb(this, (byte) 4));
                a81Var.animate().alpha(1.0f).setDuration(150L).start();
                tb5Var.animate().scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
            } else {
                tb5Var.animate().scaleX(0.7f).scaleY(0.7f).setDuration(150L).start();
                a81Var.animate().alpha(0.0f).setDuration(150L).setListener(new kb5(this, (byte) 1)).start();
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
                this.b0.addListener(new kb5(this, b));
                this.b0.setDuration(150L);
                this.b0.start();
                return;
            }
            yc ycVar = this.b;
            if (ycVar.getVisibility() != 0) {
                ycVar.setVisibility(0);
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
        dd2 dd2Var = sharedInstance != null ? sharedInstance.groupCall : null;
        int i = 0;
        int i2 = this.h;
        if (dd2Var == null) {
            while (i < 3) {
                jc0Var.b(i, i2, null);
                i++;
            }
            jc0Var.a(z);
            return;
        }
        ArrayList arrayList = dd2Var.e;
        long selfId = sharedInstance.getSelfId();
        int size = arrayList.size();
        int i3 = 0;
        while (i < 2) {
            if (i3 < size) {
                TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) arrayList.get(i3);
                if (y57.B1(groupCallParticipant.peer) != selfId && SystemClock.uptimeMillis() - groupCallParticipant.lastSpeakTime <= 500) {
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
        float max = Math.max(this.s.x, -gl.M(36.0f));
        int i = gl.q.x;
        nb5 nb5Var = this.a;
        float min = Math.min(max, gl.M(36.0f) + (i - nb5Var.getMeasuredWidth()));
        jc0 jc0Var = this.w;
        if (min < 0.0f) {
            jc0Var.setTranslationX(Math.abs(min) / 3.0f);
        } else if (min > i - nb5Var.getMeasuredWidth()) {
            jc0Var.setTranslationX((-Math.abs(min - (i - nb5Var.getMeasuredWidth()))) / 3.0f);
        } else {
            jc0Var.setTranslationX(0.0f);
        }
    }

    public final void j() {
        float f = this.P - this.S;
        yc ycVar = this.b;
        float measuredWidth = (ycVar.getMeasuredWidth() / 2.0f) + f;
        nb5 nb5Var = this.a;
        float measuredHeight = (((ycVar.getMeasuredHeight() / 2.0f) + (this.O - this.T)) - (nb5Var.getMeasuredHeight() / 2.0f)) - gl.M(25.0f);
        WindowManager.LayoutParams layoutParams = this.s;
        float f2 = this.Q;
        float f3 = this.d0;
        float f4 = 1.0f - f3;
        layoutParams.x = (int) (((measuredWidth - (nb5Var.getMeasuredWidth() / 2.0f)) * f3) + (f2 * f4));
        layoutParams.y = (int) ((measuredHeight * f3) + (f4 * this.R));
        i();
        if (nb5Var.getParent() != null) {
            this.n.updateViewLayout(nb5Var, this.s);
        }
    }
}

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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class rh5 implements uv7 {
    public static rh5 i0 = null;
    public static boolean j0 = true;
    public boolean H;
    public boolean I;
    public boolean K;
    public int N;
    public int O;
    public int R;
    public int S;
    public float T;
    public float U;
    public float V;
    public float W;
    public final oh5 X;
    public final oh5 Y;
    public final vh5 Z;
    public final ph5 a;
    public final sa9 a0;
    public final ie b;
    public boolean b0;
    public final t91 c;
    public boolean c0;
    public final FrameLayout d;
    public boolean d0;
    public final s91 e;
    public AnimatorSet e0;
    public final th5 f;
    public final int h;
    public ValueAnimator h0;
    public WindowManager n;
    public boolean r;
    public WindowManager.LayoutParams s;
    public final ie0 w;
    public final pa9 x;
    public boolean y;
    public float J = 0.0f;
    public final int[] L = new int[2];
    public final float[] M = new float[2];
    public float P = -1.0f;
    public float Q = -1.0f;
    public boolean f0 = false;
    public float g0 = 0.0f;

    public rh5(final Context context, int i) {
        final byte b = 2;
        final byte b2 = 0;
        this.X = new oh5(this, b2);
        final byte b3 = 1;
        this.Y = new oh5(this, b3);
        this.h = i;
        ph5 ph5Var = new ph5(this, context, ViewConfiguration.get(context).getScaledTouchSlop());
        this.a = ph5Var;
        ph5Var.setAlpha(0.7f);
        vh5 vh5Var = new vh5(context, i);
        this.Z = vh5Var;
        ph5Var.addView(vh5Var, nqh.e(-1, -1, 17));
        ie0 ie0Var = new ie0(context, true);
        this.w = ie0Var;
        ie0Var.setStyle(5);
        ie0Var.setCentered(true);
        ie0Var.setVisibility(8);
        ie0Var.setDelegate(new r45(this, (byte) 16));
        h(false);
        ph5Var.addView(ie0Var, nqh.e(yv7.s1, 36, 49));
        ie ieVar = new ie((byte) 26, context, (Object) this);
        this.b = ieVar;
        t91 t91Var = new t91(this, context);
        this.c = t91Var;
        ieVar.addView(t91Var);
        FrameLayout frameLayout = new FrameLayout(context);
        this.d = frameLayout;
        sa9 sa9Var = new sa9(context);
        this.a0 = sa9Var;
        sa9Var.setScaleType(ImageView.ScaleType.CENTER);
        pa9 pa9Var = new pa9(R.raw.group_pip_delete_icon, nm.M(40.0f), nm.M(40.0f), true, null);
        this.x = pa9Var;
        pa9Var.h = true;
        sa9Var.setAnimation(pa9Var);
        sa9Var.setColorFilter(-1);
        frameLayout.addView(sa9Var, nqh.d(40, 40.0f, 17, 0.0f, 0.0f, 0.0f, 25.0f));
        s91 s91Var = new s91(this, context, b);
        this.e = s91Var;
        s91Var.setOnClickListener(new s35(this, (byte) 4));
        s91Var.setClipChildren(false);
        final th5 th5Var = new th5(context);
        th5Var.f = new RectF();
        Paint paint = new Paint(1);
        th5Var.h = paint;
        th5Var.x = true;
        th5Var.setOrientation(1);
        th5Var.y = i;
        paint.setAlpha(234);
        a6 a6Var = new a6(context, (byte) 20);
        a6Var.setPadding(nm.M(8.0f), nm.M(8.0f), nm.M(8.0f), nm.M(8.0f));
        cg0 cg0Var = new cg0(context);
        th5Var.e = cg0Var;
        cg0Var.setRoundRadius(nm.M(22.0f));
        a6Var.addView(cg0Var, nqh.c(44.0f, 44));
        int M = nm.M(6.0f);
        int p = ro2.p(-1, 76);
        a6Var.setBackground(aje.h0(M, M, M, M, 0, p, p));
        a6Var.setOnClickListener(new s35(th5Var, (byte) 5));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        TextView textView = new TextView(context);
        th5Var.a = textView;
        textView.setTextColor(-1);
        textView.setTextSize(15.0f);
        textView.setMaxLines(2);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setTypeface(nm.o());
        TextView l = g59.l(linearLayout, textView, nqh.o(-1, -2), context);
        th5Var.b = l;
        l.setTextSize(12.0f);
        l.setTextColor(ro2.p(-1, yv7.i2));
        linearLayout.addView(l, nqh.o(-1, -2));
        a6Var.addView(linearLayout, nqh.d(-1, -2.0f, 16, 55.0f, 0.0f, 0.0f, 0.0f));
        th5Var.addView(a6Var, nqh.t(-1, -2, 0, 10, 10, 10, 10));
        mjf mjfVar = new mjf(context, 44.0f);
        th5Var.c = mjfVar;
        mjfVar.setTextSize(12);
        mjfVar.setOnClickListener(new View.OnClickListener() { // from class: sh5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b2;
                Context context2 = context;
                th5 th5Var2 = th5Var;
                switch (b4) {
                    case 0:
                        if (VoIPService.getSharedInstance() != null) {
                            VoIPService.getSharedInstance().toggleSpeakerphoneOrShowRouteSheet(th5Var2.getContext(), Settings.canDrawOverlays(context2));
                            break;
                        }
                        break;
                    case 1:
                        if (VoIPService.getSharedInstance() != null) {
                            if (!VoIPService.getSharedInstance().mutedByAdmin()) {
                                VoIPService.getSharedInstance().setMicMute(!VoIPService.getSharedInstance().isMicMute(), false, true);
                                break;
                            } else {
                                TextView[] textViewArr = th5Var2.d.h;
                                nm.E3(textViewArr[0]);
                                nm.E3(textViewArr[1]);
                                try {
                                    Vibrator vibrator = (Vibrator) context2.getSystemService("vibrator");
                                    if (vibrator != null) {
                                        vibrator.vibrate(200L);
                                        break;
                                    }
                                } catch (Exception e) {
                                    tg4.g(e, true);
                                    return;
                                }
                            }
                        }
                        break;
                    default:
                        mg5.h1(th5Var2.getContext(), new qh1(context2, (byte) 3), Settings.canDrawOverlays(context2), false);
                        break;
                }
            }
        });
        mjfVar.setCheckable(true);
        mjfVar.a(ro2.p(-1, 38), ro2.p(-1, 76));
        mjf mjfVar2 = new mjf(context, 44.0f);
        th5Var.d = mjfVar2;
        mjfVar2.setTextSize(12);
        mjfVar2.setOnClickListener(new View.OnClickListener() { // from class: sh5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b3;
                Context context2 = context;
                th5 th5Var2 = th5Var;
                switch (b4) {
                    case 0:
                        if (VoIPService.getSharedInstance() != null) {
                            VoIPService.getSharedInstance().toggleSpeakerphoneOrShowRouteSheet(th5Var2.getContext(), Settings.canDrawOverlays(context2));
                            break;
                        }
                        break;
                    case 1:
                        if (VoIPService.getSharedInstance() != null) {
                            if (!VoIPService.getSharedInstance().mutedByAdmin()) {
                                VoIPService.getSharedInstance().setMicMute(!VoIPService.getSharedInstance().isMicMute(), false, true);
                                break;
                            } else {
                                TextView[] textViewArr = th5Var2.d.h;
                                nm.E3(textViewArr[0]);
                                nm.E3(textViewArr[1]);
                                try {
                                    Vibrator vibrator = (Vibrator) context2.getSystemService("vibrator");
                                    if (vibrator != null) {
                                        vibrator.vibrate(200L);
                                        break;
                                    }
                                } catch (Exception e) {
                                    tg4.g(e, true);
                                    return;
                                }
                            }
                        }
                        break;
                    default:
                        mg5.h1(th5Var2.getContext(), new qh1(context2, (byte) 3), Settings.canDrawOverlays(context2), false);
                        break;
                }
            }
        });
        mjf mjfVar3 = new mjf(context, 44.0f);
        mjfVar3.setTextSize(12);
        mjfVar3.c(R.drawable.calls_decline, -1, -3257782, 0.3f, false, ki6.M0(2131742809, null), false, false);
        mjfVar3.setOnClickListener(new View.OnClickListener() { // from class: sh5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b;
                Context context2 = context;
                th5 th5Var2 = th5Var;
                switch (b4) {
                    case 0:
                        if (VoIPService.getSharedInstance() != null) {
                            VoIPService.getSharedInstance().toggleSpeakerphoneOrShowRouteSheet(th5Var2.getContext(), Settings.canDrawOverlays(context2));
                            break;
                        }
                        break;
                    case 1:
                        if (VoIPService.getSharedInstance() != null) {
                            if (!VoIPService.getSharedInstance().mutedByAdmin()) {
                                VoIPService.getSharedInstance().setMicMute(!VoIPService.getSharedInstance().isMicMute(), false, true);
                                break;
                            } else {
                                TextView[] textViewArr = th5Var2.d.h;
                                nm.E3(textViewArr[0]);
                                nm.E3(textViewArr[1]);
                                try {
                                    Vibrator vibrator = (Vibrator) context2.getSystemService("vibrator");
                                    if (vibrator != null) {
                                        vibrator.vibrate(200L);
                                        break;
                                    }
                                } catch (Exception e) {
                                    tg4.g(e, true);
                                    return;
                                }
                            }
                        }
                        break;
                    default:
                        mg5.h1(th5Var2.getContext(), new qh1(context2, (byte) 3), Settings.canDrawOverlays(context2), false);
                        break;
                }
            }
        });
        kgf kgfVar = new kgf(context);
        kgfVar.setChildSize(68);
        kgfVar.setUseStartPadding(false);
        kgfVar.addView(mjfVar, nqh.c(63.0f, 68));
        kgfVar.addView(mjfVar2, nqh.c(63.0f, 68));
        kgfVar.addView(mjfVar3, nqh.c(63.0f, 68));
        th5Var.setWillNotDraw(false);
        th5Var.addView(kgfVar, nqh.t(-1, -2, 0, 6, 0, 6, 0));
        this.f = th5Var;
        s91Var.addView(th5Var, nqh.c(-2.0f, -2));
    }

    public static WindowManager.LayoutParams b(Context context) {
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        layoutParams.height = nm.M(105.0f);
        layoutParams.width = nm.M(105.0f);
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
        rh5 rh5Var = i0;
        if (rh5Var != null) {
            rh5Var.f(false);
            rh5 rh5Var2 = i0;
            WindowManager windowManager = rh5Var2.n;
            ph5 ph5Var = rh5Var2.a;
            ph5Var.animate().scaleX(0.5f).scaleY(0.5f).alpha(0.0f).setListener(new mh5(ph5Var, rh5Var2.b, rh5Var2.d, windowManager, rh5Var2.e)).start();
            i0.e();
            i0 = null;
            ix0.f();
            yv7.e().k(yv7.G2, new Object[0]);
        }
    }

    public static boolean d() {
        VoIPService sharedInstance;
        if (oz9.e() || i0 != null) {
            return true;
        }
        if (!a.J || (sharedInstance = VoIPService.getSharedInstance()) == null || sharedInstance.groupCall == null || sharedInstance.isHangingUp() || j0) {
            return false;
        }
        return a.y || !mg5.s5;
    }

    public static void k(Context context) {
        rh5 rh5Var;
        ix0 ix0Var;
        ix0.h();
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        boolean z = (sharedInstance == null || sharedInstance.groupCall == null || sharedInstance.isHangingUp()) ? false : true;
        Context context2 = a.b;
        Typeface typeface = nm.a;
        boolean canDrawOverlays = Settings.canDrawOverlays(context2);
        Activity X = nm.X(context);
        boolean z2 = !oz9.e() && (!canDrawOverlays ? !z || j0 || X == null || a.y || mg5.s5 || nm.J1(X) || !((ix0Var = ix0.e) == null || ((xh5) ix0Var.c) == null) : !z || j0 || (!a.y && mg5.s5));
        if (z2 && (rh5Var = i0) != null && rh5Var.r != canDrawOverlays) {
            c();
        }
        if (!z2) {
            rh5 rh5Var2 = i0;
            if (rh5Var2 != null && !rh5Var2.r) {
                rh5Var2.a.setVisibility(8);
            }
            c();
            return;
        }
        int account = sharedInstance.getAccount();
        if (i0 == null) {
            boolean canDrawOverlays2 = Settings.canDrawOverlays(a.b);
            Activity X2 = nm.X(context);
            if (canDrawOverlays2 || X2 != null) {
                rh5 rh5Var3 = new rh5(context, account);
                i0 = rh5Var3;
                rh5Var3.r = canDrawOverlays2;
                WindowManager windowManager = canDrawOverlays2 ? (WindowManager) a.b.getSystemService("window") : X2.getWindowManager();
                i0.n = windowManager;
                WindowManager.LayoutParams b = b(context);
                b.width = -1;
                b.height = -1;
                b.dimAmount = 0.25f;
                b.flags = 522;
                windowManager.addView(i0.e, b);
                i0.e.setVisibility(8);
                WindowManager.LayoutParams b2 = b(context);
                b2.gravity = 81;
                b2.width = nm.M(100.0f);
                b2.height = nm.M(150.0f);
                windowManager.addView(i0.b, b2);
                WindowManager.LayoutParams b3 = b(context);
                rh5 rh5Var4 = i0;
                rh5Var4.s = b3;
                windowManager.addView(rh5Var4.a, b3);
                WindowManager.LayoutParams b4 = b(context);
                b4.gravity = 81;
                b4.width = nm.M(100.0f);
                b4.height = nm.M(150.0f);
                windowManager.addView(i0.d, b4);
                i0.b.setVisibility(8);
                i0.a.setScaleX(0.5f);
                i0.a.setScaleY(0.5f);
                i0.a.setAlpha(0.0f);
                i0.a.animate().alpha(0.7f).scaleY(1.0f).scaleX(1.0f).setDuration(350L).setInterpolator(new OvershootInterpolator()).start();
                yv7.f(i0.h).a(i0, yv7.x2);
                yv7.e().a(i0, yv7.X4);
                yv7.e().a(i0, yv7.E2);
                ix0.f();
            }
        }
        rh5 rh5Var5 = i0;
        if (rh5Var5 != null) {
            ie0 ie0Var = rh5Var5.w;
            if (ie0Var.getTag() == null) {
                ie0Var.animate().setListener(null).cancel();
                if (ie0Var.getVisibility() != 0) {
                    ie0Var.setVisibility(0);
                    ie0Var.setAlpha(0.0f);
                    ie0Var.setScaleX(0.5f);
                    ie0Var.setScaleY(0.5f);
                }
                ie0Var.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
                ie0Var.setTag(1);
            }
        }
    }

    public final void a() {
        boolean z = this.c0 || this.y;
        if (this.d0 != z) {
            this.d0 = z;
            ph5 ph5Var = this.a;
            if (z) {
                ph5Var.animate().alpha(1.0f).start();
            } else {
                ph5Var.animate().alpha(0.7f).start();
            }
            this.Z.setPressedState(z);
        }
    }

    @Override // uv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yv7.x2 || i == yv7.X4) {
            h(true);
        } else if (i == yv7.E2) {
            k(a.b);
        }
    }

    public final void e() {
        yv7.f(this.h).n(this, yv7.x2);
        yv7.e().n(this, yv7.X4);
        yv7.e().n(this, yv7.G2);
        yv7.e().n(this, yv7.E2);
    }

    public final void f(boolean z) {
        if (z != this.y) {
            this.y = z;
            s91 s91Var = this.e;
            s91Var.animate().setListener(null).cancel();
            boolean z2 = this.y;
            th5 th5Var = this.f;
            if (z2) {
                if (s91Var.getVisibility() != 0) {
                    s91Var.setVisibility(0);
                    s91Var.setAlpha(0.0f);
                    th5Var.setScaleX(0.7f);
                    th5Var.setScaleY(0.7f);
                }
                s91Var.getViewTreeObserver().addOnPreDrawListener(new hb(this, (byte) 4));
                s91Var.animate().alpha(1.0f).setDuration(150L).start();
                th5Var.animate().scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
            } else {
                th5Var.animate().scaleX(0.7f).scaleY(0.7f).setDuration(150L).start();
                s91Var.animate().alpha(0.0f).setDuration(150L).setListener(new nh5(this, (byte) 1)).start();
            }
        }
        a();
    }

    public final void g(boolean z) {
        if (this.H != z) {
            this.H = z;
            AnimatorSet animatorSet = this.e0;
            if (animatorSet != null) {
                animatorSet.removeAllListeners();
                this.e0.cancel();
            }
            byte b = 0;
            t91 t91Var = this.c;
            if (!z) {
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.e0 = animatorSet2;
                animatorSet2.playTogether(ObjectAnimator.ofFloat(t91Var, (Property<t91, Float>) View.ALPHA, t91Var.getAlpha(), 0.0f), ObjectAnimator.ofFloat(t91Var, (Property<t91, Float>) View.SCALE_X, t91Var.getScaleX(), 0.5f), ObjectAnimator.ofFloat(t91Var, (Property<t91, Float>) View.SCALE_Y, t91Var.getScaleY(), 0.5f));
                this.e0.addListener(new nh5(this, b));
                this.e0.setDuration(150L);
                this.e0.start();
                return;
            }
            ie ieVar = this.b;
            if (ieVar.getVisibility() != 0) {
                ieVar.setVisibility(0);
                t91Var.setAlpha(0.0f);
                t91Var.setScaleX(0.5f);
                t91Var.setScaleY(0.5f);
                this.x.I(0);
            }
            AnimatorSet animatorSet3 = new AnimatorSet();
            this.e0 = animatorSet3;
            animatorSet3.playTogether(ObjectAnimator.ofFloat(t91Var, (Property<t91, Float>) View.ALPHA, t91Var.getAlpha(), 1.0f), ObjectAnimator.ofFloat(t91Var, (Property<t91, Float>) View.SCALE_X, t91Var.getScaleX(), 1.0f), ObjectAnimator.ofFloat(t91Var, (Property<t91, Float>) View.SCALE_Y, t91Var.getScaleY(), 1.0f));
            this.e0.setDuration(150L).start();
        }
    }

    public final void h(boolean z) {
        ie0 ie0Var = this.w;
        he0 he0Var = ie0Var.a;
        if (he0Var.f != null) {
            he0Var.g = true;
            return;
        }
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        ne2 ne2Var = sharedInstance != null ? sharedInstance.groupCall : null;
        int i = 0;
        int i2 = this.h;
        if (ne2Var == null) {
            while (i < 3) {
                ie0Var.b(i, i2, null);
                i++;
            }
            ie0Var.a(z);
            return;
        }
        ArrayList arrayList = ne2Var.e;
        long selfId = sharedInstance.getSelfId();
        int size = arrayList.size();
        int i3 = 0;
        while (i < 2) {
            if (i3 < size) {
                d1c d1cVar = (d1c) arrayList.get(i3);
                if (xa7.G1(d1cVar.peer) != selfId && SystemClock.uptimeMillis() - d1cVar.lastSpeakTime <= 500) {
                    ie0Var.b(i, i2, d1cVar);
                }
                i3++;
            } else {
                ie0Var.b(i, i2, null);
            }
            i++;
            i3++;
        }
        ie0Var.b(2, i2, null);
        ie0Var.a(z);
    }

    public final void i() {
        float max = Math.max(this.s.x, -nm.M(36.0f));
        int i = nm.q.x;
        ph5 ph5Var = this.a;
        float min = Math.min(max, nm.M(36.0f) + (i - ph5Var.getMeasuredWidth()));
        ie0 ie0Var = this.w;
        if (min < 0.0f) {
            ie0Var.setTranslationX(Math.abs(min) / 3.0f);
        } else if (min > i - ph5Var.getMeasuredWidth()) {
            ie0Var.setTranslationX((-Math.abs(min - (i - ph5Var.getMeasuredWidth()))) / 3.0f);
        } else {
            ie0Var.setTranslationX(0.0f);
        }
    }

    public final void j() {
        float f = this.S - this.V;
        ie ieVar = this.b;
        float measuredWidth = (ieVar.getMeasuredWidth() / 2.0f) + f;
        ph5 ph5Var = this.a;
        float measuredHeight = (((ieVar.getMeasuredHeight() / 2.0f) + (this.R - this.W)) - (ph5Var.getMeasuredHeight() / 2.0f)) - nm.M(25.0f);
        WindowManager.LayoutParams layoutParams = this.s;
        float f2 = this.T;
        float f3 = this.g0;
        float f4 = 1.0f - f3;
        layoutParams.x = (int) (((measuredWidth - (ph5Var.getMeasuredWidth() / 2.0f)) * f3) + (f2 * f4));
        layoutParams.y = (int) ((measuredHeight * f3) + (f4 * this.U));
        i();
        if (ph5Var.getParent() != null) {
            this.n.updateViewLayout(ph5Var, this.s);
        }
    }
}

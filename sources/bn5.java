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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class bn5 implements r28 {
    public static bn5 i0 = null;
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
    public final xm5 X;
    public final xm5 Y;
    public final gn5 Z;
    public final zm5 a;
    public final yi9 a0;
    public final me b;
    public boolean b0;
    public final cb1 c;
    public boolean c0;
    public final FrameLayout d;
    public boolean d0;
    public final bb1 e;
    public AnimatorSet e0;
    public final en5 f;
    public final int h;
    public ValueAnimator h0;
    public WindowManager n;
    public boolean r;
    public WindowManager.LayoutParams s;
    public final df0 w;
    public final vi9 x;
    public boolean y;
    public float J = 0.0f;
    public final int[] L = new int[2];
    public final float[] M = new float[2];
    public float P = -1.0f;
    public float Q = -1.0f;
    public boolean f0 = false;
    public float g0 = 0.0f;

    public bn5(final Context context, int i) {
        final byte b = 2;
        final byte b2 = 0;
        this.X = new xm5(this, b2);
        final byte b3 = 1;
        this.Y = new xm5(this, b3);
        this.h = i;
        zm5 zm5Var = new zm5(this, context, ViewConfiguration.get(context).getScaledTouchSlop());
        this.a = zm5Var;
        zm5Var.setAlpha(0.7f);
        gn5 gn5Var = new gn5(context, i);
        this.Z = gn5Var;
        zm5Var.addView(gn5Var, eff.e(-1, -1, 17));
        df0 df0Var = new df0(context, true);
        this.w = df0Var;
        df0Var.setStyle(5);
        df0Var.setCentered(true);
        df0Var.setVisibility(8);
        df0Var.setDelegate(new w85(this, (byte) 16));
        h(false);
        zm5Var.addView(df0Var, eff.e(v28.s1, 36, 49));
        me meVar = new me((byte) 25, context, (Object) this);
        this.b = meVar;
        cb1 cb1Var = new cb1(this, context);
        this.c = cb1Var;
        meVar.addView(cb1Var);
        FrameLayout frameLayout = new FrameLayout(context);
        this.d = frameLayout;
        yi9 yi9Var = new yi9(context);
        this.a0 = yi9Var;
        yi9Var.setScaleType(ImageView.ScaleType.CENTER);
        vi9 vi9Var = new vi9(R.raw.group_pip_delete_icon, cn.M(40.0f), cn.M(40.0f), true, null);
        this.x = vi9Var;
        vi9Var.h = true;
        yi9Var.setAnimation(vi9Var);
        yi9Var.setColorFilter(-1);
        frameLayout.addView(yi9Var, eff.d(40, 40.0f, 17, 0.0f, 0.0f, 0.0f, 25.0f));
        bb1 bb1Var = new bb1(this, context, b);
        this.e = bb1Var;
        bb1Var.setOnClickListener(new w75(this, (byte) 4));
        bb1Var.setClipChildren(false);
        final en5 en5Var = new en5(context);
        en5Var.f = new RectF();
        Paint paint = new Paint(1);
        en5Var.h = paint;
        en5Var.x = true;
        en5Var.setOrientation(1);
        en5Var.y = i;
        paint.setAlpha(234);
        dn5 dn5Var = new dn5(context);
        dn5Var.setPadding(cn.M(8.0f), cn.M(8.0f), cn.M(8.0f), cn.M(8.0f));
        yg0 yg0Var = new yg0(context);
        en5Var.e = yg0Var;
        yg0Var.setRoundRadius(cn.M(22.0f));
        dn5Var.addView(yg0Var, eff.c(44.0f, 44));
        int M = cn.M(6.0f);
        int p = mr2.p(-1, 76);
        dn5Var.setBackground(d7c.h0(M, M, M, M, 0, p, p));
        dn5Var.setOnClickListener(new w75(en5Var, (byte) 5));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        TextView textView = new TextView(context);
        en5Var.a = textView;
        textView.setTextColor(-1);
        textView.setTextSize(15.0f);
        textView.setMaxLines(2);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setTypeface(cn.o());
        TextView l = hd9.l(linearLayout, textView, eff.o(-1, -2), context);
        en5Var.b = l;
        l.setTextSize(12.0f);
        l.setTextColor(mr2.p(-1, v28.i2));
        linearLayout.addView(l, eff.o(-1, -2));
        dn5Var.addView(linearLayout, eff.d(-1, -2.0f, 16, 55.0f, 0.0f, 0.0f, 0.0f));
        en5Var.addView(dn5Var, eff.t(-1, -2, 0, 10, 10, 10, 10));
        i8d i8dVar = new i8d(context, 44.0f);
        en5Var.c = i8dVar;
        i8dVar.setTextSize(12);
        i8dVar.setOnClickListener(new View.OnClickListener() { // from class: cn5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b2;
                Context context2 = context;
                en5 en5Var2 = en5Var;
                switch (b4) {
                    case 0:
                        if (VoIPService.getSharedInstance() != null) {
                            VoIPService.getSharedInstance().toggleSpeakerphoneOrShowRouteSheet(en5Var2.getContext(), Settings.canDrawOverlays(context2));
                            break;
                        }
                        break;
                    case 1:
                        if (VoIPService.getSharedInstance() != null) {
                            if (!VoIPService.getSharedInstance().mutedByAdmin()) {
                                VoIPService.getSharedInstance().setMicMute(!VoIPService.getSharedInstance().isMicMute(), false, true);
                                break;
                            } else {
                                TextView[] textViewArr = en5Var2.d.h;
                                cn.D3(textViewArr[0]);
                                cn.D3(textViewArr[1]);
                                try {
                                    Vibrator vibrator = (Vibrator) context2.getSystemService("vibrator");
                                    if (vibrator != null) {
                                        vibrator.vibrate(200L);
                                        break;
                                    }
                                } catch (Exception e) {
                                    rk4.g(e, true);
                                    return;
                                }
                            }
                        }
                        break;
                    default:
                        ul5.h1(en5Var2.getContext(), new zi1(context2, (byte) 3), Settings.canDrawOverlays(context2), false);
                        break;
                }
            }
        });
        i8dVar.setCheckable(true);
        i8dVar.a(mr2.p(-1, 38), mr2.p(-1, 76));
        i8d i8dVar2 = new i8d(context, 44.0f);
        en5Var.d = i8dVar2;
        i8dVar2.setTextSize(12);
        i8dVar2.setOnClickListener(new View.OnClickListener() { // from class: cn5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b3;
                Context context2 = context;
                en5 en5Var2 = en5Var;
                switch (b4) {
                    case 0:
                        if (VoIPService.getSharedInstance() != null) {
                            VoIPService.getSharedInstance().toggleSpeakerphoneOrShowRouteSheet(en5Var2.getContext(), Settings.canDrawOverlays(context2));
                            break;
                        }
                        break;
                    case 1:
                        if (VoIPService.getSharedInstance() != null) {
                            if (!VoIPService.getSharedInstance().mutedByAdmin()) {
                                VoIPService.getSharedInstance().setMicMute(!VoIPService.getSharedInstance().isMicMute(), false, true);
                                break;
                            } else {
                                TextView[] textViewArr = en5Var2.d.h;
                                cn.D3(textViewArr[0]);
                                cn.D3(textViewArr[1]);
                                try {
                                    Vibrator vibrator = (Vibrator) context2.getSystemService("vibrator");
                                    if (vibrator != null) {
                                        vibrator.vibrate(200L);
                                        break;
                                    }
                                } catch (Exception e) {
                                    rk4.g(e, true);
                                    return;
                                }
                            }
                        }
                        break;
                    default:
                        ul5.h1(en5Var2.getContext(), new zi1(context2, (byte) 3), Settings.canDrawOverlays(context2), false);
                        break;
                }
            }
        });
        i8d i8dVar3 = new i8d(context, 44.0f);
        i8dVar3.setTextSize(12);
        i8dVar3.c(R.drawable.calls_decline, -1, -3257782, 0.3f, false, uo6.M0(2131742809, null), false, false);
        i8dVar3.setOnClickListener(new View.OnClickListener() { // from class: cn5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b;
                Context context2 = context;
                en5 en5Var2 = en5Var;
                switch (b4) {
                    case 0:
                        if (VoIPService.getSharedInstance() != null) {
                            VoIPService.getSharedInstance().toggleSpeakerphoneOrShowRouteSheet(en5Var2.getContext(), Settings.canDrawOverlays(context2));
                            break;
                        }
                        break;
                    case 1:
                        if (VoIPService.getSharedInstance() != null) {
                            if (!VoIPService.getSharedInstance().mutedByAdmin()) {
                                VoIPService.getSharedInstance().setMicMute(!VoIPService.getSharedInstance().isMicMute(), false, true);
                                break;
                            } else {
                                TextView[] textViewArr = en5Var2.d.h;
                                cn.D3(textViewArr[0]);
                                cn.D3(textViewArr[1]);
                                try {
                                    Vibrator vibrator = (Vibrator) context2.getSystemService("vibrator");
                                    if (vibrator != null) {
                                        vibrator.vibrate(200L);
                                        break;
                                    }
                                } catch (Exception e) {
                                    rk4.g(e, true);
                                    return;
                                }
                            }
                        }
                        break;
                    default:
                        ul5.h1(en5Var2.getContext(), new zi1(context2, (byte) 3), Settings.canDrawOverlays(context2), false);
                        break;
                }
            }
        });
        e5d e5dVar = new e5d(context);
        e5dVar.setChildSize(68);
        e5dVar.setUseStartPadding(false);
        e5dVar.addView(i8dVar, eff.c(63.0f, 68));
        e5dVar.addView(i8dVar2, eff.c(63.0f, 68));
        e5dVar.addView(i8dVar3, eff.c(63.0f, 68));
        en5Var.setWillNotDraw(false);
        en5Var.addView(e5dVar, eff.t(-1, -2, 0, 6, 0, 6, 0));
        this.f = en5Var;
        bb1Var.addView(en5Var, eff.c(-2.0f, -2));
    }

    public static WindowManager.LayoutParams b(Context context) {
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        layoutParams.height = cn.M(105.0f);
        layoutParams.width = cn.M(105.0f);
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
        bn5 bn5Var = i0;
        if (bn5Var != null) {
            bn5Var.f(false);
            bn5 bn5Var2 = i0;
            WindowManager windowManager = bn5Var2.n;
            zm5 zm5Var = bn5Var2.a;
            zm5Var.animate().scaleX(0.5f).scaleY(0.5f).alpha(0.0f).setListener(new vm5(zm5Var, bn5Var2.b, bn5Var2.d, windowManager, bn5Var2.e)).start();
            i0.e();
            i0 = null;
            ln5.e();
            v28.e().k(v28.G2, new Object[0]);
        }
    }

    public static boolean d() {
        VoIPService sharedInstance;
        if (j8a.e() || i0 != null) {
            return true;
        }
        if (!a.J || (sharedInstance = VoIPService.getSharedInstance()) == null || sharedInstance.groupCall == null || sharedInstance.isHangingUp() || j0) {
            return false;
        }
        return a.y || !ul5.s5;
    }

    public static void k(Context context) {
        bn5 bn5Var;
        ln5 ln5Var;
        ln5.f();
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        boolean z = (sharedInstance == null || sharedInstance.groupCall == null || sharedInstance.isHangingUp()) ? false : true;
        Context context2 = a.b;
        Typeface typeface = cn.a;
        boolean canDrawOverlays = Settings.canDrawOverlays(context2);
        Activity X = cn.X(context);
        boolean z2 = !j8a.e() && (!canDrawOverlays ? !z || j0 || X == null || a.y || ul5.s5 || cn.J1(X) || !((ln5Var = ln5.e) == null || ln5Var.b == null) : !z || j0 || (!a.y && ul5.s5));
        if (z2 && (bn5Var = i0) != null && bn5Var.r != canDrawOverlays) {
            c();
        }
        if (!z2) {
            bn5 bn5Var2 = i0;
            if (bn5Var2 != null && !bn5Var2.r) {
                bn5Var2.a.setVisibility(8);
            }
            c();
            return;
        }
        int account = sharedInstance.getAccount();
        if (i0 == null) {
            boolean canDrawOverlays2 = Settings.canDrawOverlays(a.b);
            Activity X2 = cn.X(context);
            if (canDrawOverlays2 || X2 != null) {
                bn5 bn5Var3 = new bn5(context, account);
                i0 = bn5Var3;
                bn5Var3.r = canDrawOverlays2;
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
                b2.width = cn.M(100.0f);
                b2.height = cn.M(150.0f);
                windowManager.addView(i0.b, b2);
                WindowManager.LayoutParams b3 = b(context);
                bn5 bn5Var4 = i0;
                bn5Var4.s = b3;
                windowManager.addView(bn5Var4.a, b3);
                WindowManager.LayoutParams b4 = b(context);
                b4.gravity = 81;
                b4.width = cn.M(100.0f);
                b4.height = cn.M(150.0f);
                windowManager.addView(i0.d, b4);
                i0.b.setVisibility(8);
                i0.a.setScaleX(0.5f);
                i0.a.setScaleY(0.5f);
                i0.a.setAlpha(0.0f);
                i0.a.animate().alpha(0.7f).scaleY(1.0f).scaleX(1.0f).setDuration(350L).setInterpolator(new OvershootInterpolator()).start();
                v28.f(i0.h).a(i0, v28.x2);
                v28.e().a(i0, v28.X4);
                v28.e().a(i0, v28.E2);
                ln5.e();
            }
        }
        bn5 bn5Var5 = i0;
        if (bn5Var5 != null) {
            df0 df0Var = bn5Var5.w;
            if (df0Var.getTag() == null) {
                df0Var.animate().setListener(null).cancel();
                if (df0Var.getVisibility() != 0) {
                    df0Var.setVisibility(0);
                    df0Var.setAlpha(0.0f);
                    df0Var.setScaleX(0.5f);
                    df0Var.setScaleY(0.5f);
                }
                df0Var.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
                df0Var.setTag(1);
            }
        }
    }

    public final void a() {
        boolean z = this.c0 || this.y;
        if (this.d0 != z) {
            this.d0 = z;
            zm5 zm5Var = this.a;
            if (z) {
                zm5Var.animate().alpha(1.0f).start();
            } else {
                zm5Var.animate().alpha(0.7f).start();
            }
            this.Z.setPressedState(z);
        }
    }

    @Override // r28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v28.x2 || i == v28.X4) {
            h(true);
        } else if (i == v28.E2) {
            k(a.b);
        }
    }

    public final void e() {
        v28.f(this.h).n(this, v28.x2);
        v28.e().n(this, v28.X4);
        v28.e().n(this, v28.G2);
        v28.e().n(this, v28.E2);
    }

    public final void f(boolean z) {
        if (z != this.y) {
            this.y = z;
            bb1 bb1Var = this.e;
            bb1Var.animate().setListener(null).cancel();
            boolean z2 = this.y;
            en5 en5Var = this.f;
            if (z2) {
                if (bb1Var.getVisibility() != 0) {
                    bb1Var.setVisibility(0);
                    bb1Var.setAlpha(0.0f);
                    en5Var.setScaleX(0.7f);
                    en5Var.setScaleY(0.7f);
                }
                bb1Var.getViewTreeObserver().addOnPreDrawListener(new jb(this, (byte) 4));
                bb1Var.animate().alpha(1.0f).setDuration(150L).start();
                en5Var.animate().scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
            } else {
                en5Var.animate().scaleX(0.7f).scaleY(0.7f).setDuration(150L).start();
                bb1Var.animate().alpha(0.0f).setDuration(150L).setListener(new wm5(this, (byte) 1)).start();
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
            cb1 cb1Var = this.c;
            if (!z) {
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.e0 = animatorSet2;
                animatorSet2.playTogether(ObjectAnimator.ofFloat(cb1Var, (Property<cb1, Float>) View.ALPHA, cb1Var.getAlpha(), 0.0f), ObjectAnimator.ofFloat(cb1Var, (Property<cb1, Float>) View.SCALE_X, cb1Var.getScaleX(), 0.5f), ObjectAnimator.ofFloat(cb1Var, (Property<cb1, Float>) View.SCALE_Y, cb1Var.getScaleY(), 0.5f));
                this.e0.addListener(new wm5(this, b));
                this.e0.setDuration(150L);
                this.e0.start();
                return;
            }
            me meVar = this.b;
            if (meVar.getVisibility() != 0) {
                meVar.setVisibility(0);
                cb1Var.setAlpha(0.0f);
                cb1Var.setScaleX(0.5f);
                cb1Var.setScaleY(0.5f);
                this.x.I(0);
            }
            AnimatorSet animatorSet3 = new AnimatorSet();
            this.e0 = animatorSet3;
            animatorSet3.playTogether(ObjectAnimator.ofFloat(cb1Var, (Property<cb1, Float>) View.ALPHA, cb1Var.getAlpha(), 1.0f), ObjectAnimator.ofFloat(cb1Var, (Property<cb1, Float>) View.SCALE_X, cb1Var.getScaleX(), 1.0f), ObjectAnimator.ofFloat(cb1Var, (Property<cb1, Float>) View.SCALE_Y, cb1Var.getScaleY(), 1.0f));
            this.e0.setDuration(150L).start();
        }
    }

    public final void h(boolean z) {
        df0 df0Var = this.w;
        cf0 cf0Var = df0Var.a;
        if (cf0Var.f != null) {
            cf0Var.g = true;
            return;
        }
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        dh2 dh2Var = sharedInstance != null ? sharedInstance.groupCall : null;
        int i = 0;
        int i2 = this.h;
        if (dh2Var == null) {
            while (i < 3) {
                df0Var.b(i, i2, null);
                i++;
            }
            df0Var.a(z);
            return;
        }
        ArrayList arrayList = dh2Var.e;
        long selfId = sharedInstance.getSelfId();
        int size = arrayList.size();
        int i3 = 0;
        while (i < 2) {
            if (i3 < size) {
                TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) arrayList.get(i3);
                if (qh7.F1(groupCallParticipant.peer) != selfId && SystemClock.uptimeMillis() - groupCallParticipant.lastSpeakTime <= 500) {
                    df0Var.b(i, i2, groupCallParticipant);
                }
                i3++;
            } else {
                df0Var.b(i, i2, null);
            }
            i++;
            i3++;
        }
        df0Var.b(2, i2, null);
        df0Var.a(z);
    }

    public final void i() {
        float max = Math.max(this.s.x, -cn.M(36.0f));
        int i = cn.q.x;
        zm5 zm5Var = this.a;
        float min = Math.min(max, cn.M(36.0f) + (i - zm5Var.getMeasuredWidth()));
        df0 df0Var = this.w;
        if (min < 0.0f) {
            df0Var.setTranslationX(Math.abs(min) / 3.0f);
        } else if (min > i - zm5Var.getMeasuredWidth()) {
            df0Var.setTranslationX((-Math.abs(min - (i - zm5Var.getMeasuredWidth()))) / 3.0f);
        } else {
            df0Var.setTranslationX(0.0f);
        }
    }

    public final void j() {
        float f = this.S - this.V;
        me meVar = this.b;
        float measuredWidth = (meVar.getMeasuredWidth() / 2.0f) + f;
        zm5 zm5Var = this.a;
        float measuredHeight = (((meVar.getMeasuredHeight() / 2.0f) + (this.R - this.W)) - (zm5Var.getMeasuredHeight() / 2.0f)) - cn.M(25.0f);
        WindowManager.LayoutParams layoutParams = this.s;
        float f2 = this.T;
        float f3 = this.g0;
        float f4 = 1.0f - f3;
        layoutParams.x = (int) (((measuredWidth - (zm5Var.getMeasuredWidth() / 2.0f)) * f3) + (f2 * f4));
        layoutParams.y = (int) ((measuredHeight * f3) + (f4 * this.U));
        i();
        if (zm5Var.getParent() != null) {
            this.n.updateViewLayout(zm5Var, this.s);
        }
    }
}

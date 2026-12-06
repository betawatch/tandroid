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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class af5 implements ut7 {
    public static af5 f0 = null;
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
    public final we5 U;
    public final we5 V;
    public final gf5 W;
    public final g99 X;
    public boolean Y;
    public boolean Z;
    public final ye5 a;
    public boolean a0;
    public final ld b;
    public AnimatorSet b0;
    public final e91 c;
    public final FrameLayout d;
    public final d91 e;
    public ValueAnimator e0;
    public final ef5 f;
    public final int h;
    public WindowManager n;
    public boolean r;
    public WindowManager.LayoutParams s;
    public final md0 w;
    public final d99 x;
    public boolean y;
    public float G = 0.0f;
    public final int[] I = new int[2];
    public final float[] J = new float[2];
    public float M = -1.0f;
    public float N = -1.0f;
    public boolean c0 = false;
    public float d0 = 0.0f;

    public af5(final Context context, int i) {
        final byte b = 2;
        final byte b2 = 0;
        this.U = new we5(this, b2);
        final byte b3 = 1;
        this.V = new we5(this, b3);
        this.h = i;
        ye5 ye5Var = new ye5(this, context, ViewConfiguration.get(context).getScaledTouchSlop());
        this.a = ye5Var;
        ye5Var.setAlpha(0.7f);
        gf5 gf5Var = new gf5(context, i);
        this.W = gf5Var;
        ye5Var.addView(gf5Var, n0f.e(-1, -1, 17));
        md0 md0Var = new md0(context, true);
        this.w = md0Var;
        md0Var.setStyle(5);
        md0Var.setCentered(true);
        md0Var.setVisibility(8);
        md0Var.setDelegate(new dd5(this, (byte) 5));
        h(false);
        ye5Var.addView(md0Var, n0f.e(yt7.s1, 36, 49));
        ld ldVar = new ld((byte) 24, context, (Object) this);
        this.b = ldVar;
        e91 e91Var = new e91(this, context);
        this.c = e91Var;
        ldVar.addView(e91Var);
        FrameLayout frameLayout = new FrameLayout(context);
        this.d = frameLayout;
        g99 g99Var = new g99(context);
        this.X = g99Var;
        g99Var.setScaleType(ImageView.ScaleType.CENTER);
        d99 d99Var = new d99(R.raw.group_pip_delete_icon, ul.M(40.0f), ul.M(40.0f), true, null);
        this.x = d99Var;
        d99Var.h = true;
        g99Var.setAnimation(d99Var);
        g99Var.setColorFilter(-1);
        frameLayout.addView(g99Var, n0f.d(40, 40.0f, 17, 0.0f, 0.0f, 0.0f, 25.0f));
        d91 d91Var = new d91(this, context, b);
        this.e = d91Var;
        d91Var.setOnClickListener(new qj3(this, (byte) 29));
        d91Var.setClipChildren(false);
        final ef5 ef5Var = new ef5(context);
        ef5Var.f = new RectF();
        Paint paint = new Paint(1);
        ef5Var.h = paint;
        ef5Var.x = true;
        ef5Var.setOrientation(1);
        ef5Var.y = i;
        paint.setAlpha(yt7.J3);
        df5 df5Var = new df5(context);
        df5Var.setPadding(ul.M(8.0f), ul.M(8.0f), ul.M(8.0f), ul.M(8.0f));
        gf0 gf0Var = new gf0(context);
        ef5Var.e = gf0Var;
        gf0Var.setRoundRadius(ul.M(22.0f));
        df5Var.addView(gf0Var, n0f.c(44.0f, 44));
        int M = ul.M(6.0f);
        int o = qo2.o(-1, 76);
        df5Var.setBackground(svb.i0(M, M, M, M, 0, o, o));
        df5Var.setOnClickListener(new bf5(ef5Var, b2));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        TextView textView = new TextView(context);
        ef5Var.a = textView;
        textView.setTextColor(-1);
        textView.setTextSize(15.0f);
        textView.setMaxLines(2);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setTypeface(ul.o());
        TextView m = er8.m(linearLayout, textView, n0f.o(-1, -2), context);
        ef5Var.b = m;
        m.setTextSize(12.0f);
        m.setTextColor(qo2.o(-1, yt7.i2));
        linearLayout.addView(m, n0f.o(-1, -2));
        df5Var.addView(linearLayout, n0f.d(-1, -2.0f, 16, 55.0f, 0.0f, 0.0f, 0.0f));
        ef5Var.addView(df5Var, n0f.t(-1, -2, 0, 10, 10, 10, 10));
        juc jucVar = new juc(context, 44.0f);
        ef5Var.c = jucVar;
        jucVar.setTextSize(12);
        jucVar.setOnClickListener(new View.OnClickListener() { // from class: cf5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b2;
                Context context2 = context;
                ef5 ef5Var2 = ef5Var;
                switch (b4) {
                    case 0:
                        if (VoIPService.getSharedInstance() != null) {
                            VoIPService.getSharedInstance().toggleSpeakerphoneOrShowRouteSheet(ef5Var2.getContext(), Settings.canDrawOverlays(context2));
                            break;
                        }
                        break;
                    case 1:
                        if (VoIPService.getSharedInstance() != null) {
                            if (!VoIPService.getSharedInstance().mutedByAdmin()) {
                                VoIPService.getSharedInstance().setMicMute(!VoIPService.getSharedInstance().isMicMute(), false, true);
                                break;
                            } else {
                                TextView[] textViewArr = ef5Var2.d.h;
                                ul.B3(textViewArr[0]);
                                ul.B3(textViewArr[1]);
                                try {
                                    Vibrator vibrator = (Vibrator) context2.getSystemService("vibrator");
                                    if (vibrator != null) {
                                        vibrator.vibrate(200L);
                                        break;
                                    }
                                } catch (Exception e) {
                                    if4.g(e, true);
                                    return;
                                }
                            }
                        }
                        break;
                    default:
                        td5.g1(ef5Var2.getContext(), new eh1(context2, (byte) 3), Settings.canDrawOverlays(context2), false);
                        break;
                }
            }
        });
        jucVar.setCheckable(true);
        jucVar.a(qo2.o(-1, 38), qo2.o(-1, 76));
        juc jucVar2 = new juc(context, 44.0f);
        ef5Var.d = jucVar2;
        jucVar2.setTextSize(12);
        jucVar2.setOnClickListener(new View.OnClickListener() { // from class: cf5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b3;
                Context context2 = context;
                ef5 ef5Var2 = ef5Var;
                switch (b4) {
                    case 0:
                        if (VoIPService.getSharedInstance() != null) {
                            VoIPService.getSharedInstance().toggleSpeakerphoneOrShowRouteSheet(ef5Var2.getContext(), Settings.canDrawOverlays(context2));
                            break;
                        }
                        break;
                    case 1:
                        if (VoIPService.getSharedInstance() != null) {
                            if (!VoIPService.getSharedInstance().mutedByAdmin()) {
                                VoIPService.getSharedInstance().setMicMute(!VoIPService.getSharedInstance().isMicMute(), false, true);
                                break;
                            } else {
                                TextView[] textViewArr = ef5Var2.d.h;
                                ul.B3(textViewArr[0]);
                                ul.B3(textViewArr[1]);
                                try {
                                    Vibrator vibrator = (Vibrator) context2.getSystemService("vibrator");
                                    if (vibrator != null) {
                                        vibrator.vibrate(200L);
                                        break;
                                    }
                                } catch (Exception e) {
                                    if4.g(e, true);
                                    return;
                                }
                            }
                        }
                        break;
                    default:
                        td5.g1(ef5Var2.getContext(), new eh1(context2, (byte) 3), Settings.canDrawOverlays(context2), false);
                        break;
                }
            }
        });
        juc jucVar3 = new juc(context, 44.0f);
        jucVar3.setTextSize(12);
        jucVar3.c(R.drawable.calls_decline, -1, -3257782, 0.3f, false, fg6.M0(2131742958, null), false, false);
        jucVar3.setOnClickListener(new View.OnClickListener() { // from class: cf5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b;
                Context context2 = context;
                ef5 ef5Var2 = ef5Var;
                switch (b4) {
                    case 0:
                        if (VoIPService.getSharedInstance() != null) {
                            VoIPService.getSharedInstance().toggleSpeakerphoneOrShowRouteSheet(ef5Var2.getContext(), Settings.canDrawOverlays(context2));
                            break;
                        }
                        break;
                    case 1:
                        if (VoIPService.getSharedInstance() != null) {
                            if (!VoIPService.getSharedInstance().mutedByAdmin()) {
                                VoIPService.getSharedInstance().setMicMute(!VoIPService.getSharedInstance().isMicMute(), false, true);
                                break;
                            } else {
                                TextView[] textViewArr = ef5Var2.d.h;
                                ul.B3(textViewArr[0]);
                                ul.B3(textViewArr[1]);
                                try {
                                    Vibrator vibrator = (Vibrator) context2.getSystemService("vibrator");
                                    if (vibrator != null) {
                                        vibrator.vibrate(200L);
                                        break;
                                    }
                                } catch (Exception e) {
                                    if4.g(e, true);
                                    return;
                                }
                            }
                        }
                        break;
                    default:
                        td5.g1(ef5Var2.getContext(), new eh1(context2, (byte) 3), Settings.canDrawOverlays(context2), false);
                        break;
                }
            }
        });
        jrc jrcVar = new jrc(context);
        jrcVar.setChildSize(68);
        jrcVar.setUseStartPadding(false);
        jrcVar.addView(jucVar, n0f.c(63.0f, 68));
        jrcVar.addView(jucVar2, n0f.c(63.0f, 68));
        jrcVar.addView(jucVar3, n0f.c(63.0f, 68));
        ef5Var.setWillNotDraw(false);
        ef5Var.addView(jrcVar, n0f.t(-1, -2, 0, 6, 0, 6, 0));
        this.f = ef5Var;
        d91Var.addView(ef5Var, n0f.c(-2.0f, -2));
    }

    public static WindowManager.LayoutParams b(Context context) {
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        layoutParams.height = ul.M(105.0f);
        layoutParams.width = ul.M(105.0f);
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
        af5 af5Var = f0;
        if (af5Var != null) {
            af5Var.f(false);
            af5 af5Var2 = f0;
            WindowManager windowManager = af5Var2.n;
            ye5 ye5Var = af5Var2.a;
            ye5Var.animate().scaleX(0.5f).scaleY(0.5f).alpha(0.0f).setListener(new ue5(ye5Var, af5Var2.b, af5Var2.d, windowManager, af5Var2.e)).start();
            f0.e();
            f0 = null;
            lf5.d();
            yt7.e().k(yt7.G2, new Object[0]);
        }
    }

    public static boolean d() {
        VoIPService sharedInstance;
        if (my9.d() || f0 != null) {
            return true;
        }
        if (!a.G || (sharedInstance = VoIPService.getSharedInstance()) == null || sharedInstance.groupCall == null || sharedInstance.isHangingUp() || g0) {
            return false;
        }
        return a.y || !td5.p5;
    }

    public static void k(Context context) {
        af5 af5Var;
        lf5 lf5Var;
        lf5.e();
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        boolean z = (sharedInstance == null || sharedInstance.groupCall == null || sharedInstance.isHangingUp()) ? false : true;
        Context context2 = a.b;
        Typeface typeface = ul.a;
        boolean canDrawOverlays = Settings.canDrawOverlays(context2);
        Activity X = ul.X(context);
        boolean z2 = !my9.d() && (!canDrawOverlays ? !z || g0 || X == null || a.y || td5.p5 || ul.H1(X) || !((lf5Var = lf5.e) == null || lf5Var.b == null) : !z || g0 || (!a.y && td5.p5));
        if (z2 && (af5Var = f0) != null && af5Var.r != canDrawOverlays) {
            c();
        }
        if (!z2) {
            af5 af5Var2 = f0;
            if (af5Var2 != null && !af5Var2.r) {
                af5Var2.a.setVisibility(8);
            }
            c();
            return;
        }
        int account = sharedInstance.getAccount();
        if (f0 == null) {
            boolean canDrawOverlays2 = Settings.canDrawOverlays(a.b);
            Activity X2 = ul.X(context);
            if (canDrawOverlays2 || X2 != null) {
                af5 af5Var3 = new af5(context, account);
                f0 = af5Var3;
                af5Var3.r = canDrawOverlays2;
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
                b2.width = ul.M(100.0f);
                b2.height = ul.M(150.0f);
                windowManager.addView(f0.b, b2);
                WindowManager.LayoutParams b3 = b(context);
                af5 af5Var4 = f0;
                af5Var4.s = b3;
                windowManager.addView(af5Var4.a, b3);
                WindowManager.LayoutParams b4 = b(context);
                b4.gravity = 81;
                b4.width = ul.M(100.0f);
                b4.height = ul.M(150.0f);
                windowManager.addView(f0.d, b4);
                f0.b.setVisibility(8);
                f0.a.setScaleX(0.5f);
                f0.a.setScaleY(0.5f);
                f0.a.setAlpha(0.0f);
                f0.a.animate().alpha(0.7f).scaleY(1.0f).scaleX(1.0f).setDuration(350L).setInterpolator(new OvershootInterpolator()).start();
                yt7.f(f0.h).a(f0, yt7.x2);
                yt7.e().a(f0, yt7.T4);
                yt7.e().a(f0, yt7.E2);
                lf5.d();
            }
        }
        af5 af5Var5 = f0;
        if (af5Var5 != null) {
            md0 md0Var = af5Var5.w;
            if (md0Var.getTag() == null) {
                md0Var.animate().setListener(null).cancel();
                if (md0Var.getVisibility() != 0) {
                    md0Var.setVisibility(0);
                    md0Var.setAlpha(0.0f);
                    md0Var.setScaleX(0.5f);
                    md0Var.setScaleY(0.5f);
                }
                md0Var.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
                md0Var.setTag(1);
            }
        }
    }

    public final void a() {
        boolean z = this.Z || this.y;
        if (this.a0 != z) {
            this.a0 = z;
            ye5 ye5Var = this.a;
            if (z) {
                ye5Var.animate().alpha(1.0f).start();
            } else {
                ye5Var.animate().alpha(0.7f).start();
            }
            this.W.setPressedState(z);
        }
    }

    @Override // ut7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yt7.x2 || i == yt7.T4) {
            h(true);
        } else if (i == yt7.E2) {
            k(a.b);
        }
    }

    public final void e() {
        yt7.f(this.h).n(this, yt7.x2);
        yt7.e().n(this, yt7.T4);
        yt7.e().n(this, yt7.G2);
        yt7.e().n(this, yt7.E2);
    }

    public final void f(boolean z) {
        if (z != this.y) {
            this.y = z;
            d91 d91Var = this.e;
            d91Var.animate().setListener(null).cancel();
            boolean z2 = this.y;
            ef5 ef5Var = this.f;
            if (z2) {
                if (d91Var.getVisibility() != 0) {
                    d91Var.setVisibility(0);
                    d91Var.setAlpha(0.0f);
                    ef5Var.setScaleX(0.7f);
                    ef5Var.setScaleY(0.7f);
                }
                d91Var.getViewTreeObserver().addOnPreDrawListener(new ib(this, (byte) 4));
                d91Var.animate().alpha(1.0f).setDuration(150L).start();
                ef5Var.animate().scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
            } else {
                ef5Var.animate().scaleX(0.7f).scaleY(0.7f).setDuration(150L).start();
                d91Var.animate().alpha(0.0f).setDuration(150L).setListener(new ve5(this, (byte) 1)).start();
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
            e91 e91Var = this.c;
            if (!z) {
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.b0 = animatorSet2;
                animatorSet2.playTogether(ObjectAnimator.ofFloat(e91Var, (Property<e91, Float>) View.ALPHA, e91Var.getAlpha(), 0.0f), ObjectAnimator.ofFloat(e91Var, (Property<e91, Float>) View.SCALE_X, e91Var.getScaleX(), 0.5f), ObjectAnimator.ofFloat(e91Var, (Property<e91, Float>) View.SCALE_Y, e91Var.getScaleY(), 0.5f));
                this.b0.addListener(new ve5(this, b));
                this.b0.setDuration(150L);
                this.b0.start();
                return;
            }
            ld ldVar = this.b;
            if (ldVar.getVisibility() != 0) {
                ldVar.setVisibility(0);
                e91Var.setAlpha(0.0f);
                e91Var.setScaleX(0.5f);
                e91Var.setScaleY(0.5f);
                this.x.I(0);
            }
            AnimatorSet animatorSet3 = new AnimatorSet();
            this.b0 = animatorSet3;
            animatorSet3.playTogether(ObjectAnimator.ofFloat(e91Var, (Property<e91, Float>) View.ALPHA, e91Var.getAlpha(), 1.0f), ObjectAnimator.ofFloat(e91Var, (Property<e91, Float>) View.SCALE_X, e91Var.getScaleX(), 1.0f), ObjectAnimator.ofFloat(e91Var, (Property<e91, Float>) View.SCALE_Y, e91Var.getScaleY(), 1.0f));
            this.b0.setDuration(150L).start();
        }
    }

    public final void h(boolean z) {
        md0 md0Var = this.w;
        ld0 ld0Var = md0Var.a;
        if (ld0Var.f != null) {
            ld0Var.g = true;
            return;
        }
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        qe2 qe2Var = sharedInstance != null ? sharedInstance.groupCall : null;
        int i = 0;
        int i2 = this.h;
        if (qe2Var == null) {
            while (i < 3) {
                md0Var.b(i, i2, null);
                i++;
            }
            md0Var.a(z);
            return;
        }
        ArrayList arrayList = qe2Var.e;
        long selfId = sharedInstance.getSelfId();
        int size = arrayList.size();
        int i3 = 0;
        while (i < 2) {
            if (i3 < size) {
                TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) arrayList.get(i3);
                if (k97.C1(groupCallParticipant.peer) != selfId && SystemClock.uptimeMillis() - groupCallParticipant.lastSpeakTime <= 500) {
                    md0Var.b(i, i2, groupCallParticipant);
                }
                i3++;
            } else {
                md0Var.b(i, i2, null);
            }
            i++;
            i3++;
        }
        md0Var.b(2, i2, null);
        md0Var.a(z);
    }

    public final void i() {
        float max = Math.max(this.s.x, -ul.M(36.0f));
        int i = ul.q.x;
        ye5 ye5Var = this.a;
        float min = Math.min(max, ul.M(36.0f) + (i - ye5Var.getMeasuredWidth()));
        md0 md0Var = this.w;
        if (min < 0.0f) {
            md0Var.setTranslationX(Math.abs(min) / 3.0f);
        } else if (min > i - ye5Var.getMeasuredWidth()) {
            md0Var.setTranslationX((-Math.abs(min - (i - ye5Var.getMeasuredWidth()))) / 3.0f);
        } else {
            md0Var.setTranslationX(0.0f);
        }
    }

    public final void j() {
        float f = this.P - this.S;
        ld ldVar = this.b;
        float measuredWidth = (ldVar.getMeasuredWidth() / 2.0f) + f;
        ye5 ye5Var = this.a;
        float measuredHeight = (((ldVar.getMeasuredHeight() / 2.0f) + (this.O - this.T)) - (ye5Var.getMeasuredHeight() / 2.0f)) - ul.M(25.0f);
        WindowManager.LayoutParams layoutParams = this.s;
        float f2 = this.Q;
        float f3 = this.d0;
        float f4 = 1.0f - f3;
        layoutParams.x = (int) (((measuredWidth - (ye5Var.getMeasuredWidth() / 2.0f)) * f3) + (f2 * f4));
        layoutParams.y = (int) ((measuredHeight * f3) + (f4 * this.R));
        i();
        if (ye5Var.getParent() != null) {
            this.n.updateViewLayout(ye5Var, this.s);
        }
    }
}

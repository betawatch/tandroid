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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class fg5 implements nu7 {
    public static fg5 f0 = null;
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
    public final bg5 U;
    public final bg5 V;
    public final kg5 W;
    public final ca9 X;
    public boolean Y;
    public boolean Z;
    public final dg5 a;
    public boolean a0;
    public final jd b;
    public AnimatorSet b0;
    public final k91 c;
    public final FrameLayout d;
    public final j91 e;
    public ValueAnimator e0;
    public final ig5 f;
    public final int h;
    public WindowManager n;
    public boolean r;
    public WindowManager.LayoutParams s;
    public final rd0 w;
    public final z99 x;
    public boolean y;
    public float G = 0.0f;
    public final int[] I = new int[2];
    public final float[] J = new float[2];
    public float M = -1.0f;
    public float N = -1.0f;
    public boolean c0 = false;
    public float d0 = 0.0f;

    public fg5(final Context context, int i) {
        final byte b = 2;
        final byte b2 = 0;
        this.U = new bg5(this, b2);
        final byte b3 = 1;
        this.V = new bg5(this, b3);
        this.h = i;
        dg5 dg5Var = new dg5(this, context, ViewConfiguration.get(context).getScaledTouchSlop());
        this.a = dg5Var;
        dg5Var.setAlpha(0.7f);
        kg5 kg5Var = new kg5(context, i);
        this.W = kg5Var;
        dg5Var.addView(kg5Var, b1f.e(-1, -1, 17));
        rd0 rd0Var = new rd0(context, true);
        this.w = rd0Var;
        rd0Var.setStyle(5);
        rd0Var.setCentered(true);
        rd0Var.setVisibility(8);
        rd0Var.setDelegate(new cb5(this, (byte) 6));
        h(false);
        dg5Var.addView(rd0Var, b1f.e(ru7.s1, 36, 49));
        jd jdVar = new jd((byte) 25, context, (Object) this);
        this.b = jdVar;
        k91 k91Var = new k91(this, context);
        this.c = k91Var;
        jdVar.addView(k91Var);
        FrameLayout frameLayout = new FrameLayout(context);
        this.d = frameLayout;
        ca9 ca9Var = new ca9(context);
        this.X = ca9Var;
        ca9Var.setScaleType(ImageView.ScaleType.CENTER);
        z99 z99Var = new z99(R.raw.group_pip_delete_icon, am.M(40.0f), am.M(40.0f), true, null);
        this.x = z99Var;
        z99Var.h = true;
        ca9Var.setAnimation(z99Var);
        ca9Var.setColorFilter(-1);
        frameLayout.addView(ca9Var, b1f.d(40, 40.0f, 17, 0.0f, 0.0f, 0.0f, 25.0f));
        j91 j91Var = new j91(this, context, b);
        this.e = j91Var;
        j91Var.setOnClickListener(new tf5(this, b3));
        j91Var.setClipChildren(false);
        final ig5 ig5Var = new ig5(context);
        ig5Var.f = new RectF();
        Paint paint = new Paint(1);
        ig5Var.h = paint;
        ig5Var.x = true;
        ig5Var.setOrientation(1);
        ig5Var.y = i;
        paint.setAlpha(ru7.J3);
        hg5 hg5Var = new hg5(context);
        hg5Var.setPadding(am.M(8.0f), am.M(8.0f), am.M(8.0f), am.M(8.0f));
        lf0 lf0Var = new lf0(context);
        ig5Var.e = lf0Var;
        lf0Var.setRoundRadius(am.M(22.0f));
        hg5Var.addView(lf0Var, b1f.c(44.0f, 44));
        int M = am.M(6.0f);
        int o = vo2.o(-1, 76);
        hg5Var.setBackground(jwb.i0(M, M, M, M, 0, o, o));
        hg5Var.setOnClickListener(new tf5(ig5Var, b));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        TextView textView = new TextView(context);
        ig5Var.a = textView;
        textView.setTextColor(-1);
        textView.setTextSize(15.0f);
        textView.setMaxLines(2);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setTypeface(am.o());
        TextView m = zr8.m(linearLayout, textView, b1f.o(-1, -2), context);
        ig5Var.b = m;
        m.setTextSize(12.0f);
        m.setTextColor(vo2.o(-1, ru7.i2));
        linearLayout.addView(m, b1f.o(-1, -2));
        hg5Var.addView(linearLayout, b1f.d(-1, -2.0f, 16, 55.0f, 0.0f, 0.0f, 0.0f));
        ig5Var.addView(hg5Var, b1f.t(-1, -2, 0, 10, 10, 10, 10));
        suc sucVar = new suc(context, 44.0f);
        ig5Var.c = sucVar;
        sucVar.setTextSize(12);
        sucVar.setOnClickListener(new View.OnClickListener() { // from class: gg5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b2;
                Context context2 = context;
                ig5 ig5Var2 = ig5Var;
                switch (b4) {
                    case 0:
                        if (VoIPService.getSharedInstance() != null) {
                            VoIPService.getSharedInstance().toggleSpeakerphoneOrShowRouteSheet(ig5Var2.getContext(), Settings.canDrawOverlays(context2));
                            break;
                        }
                        break;
                    case 1:
                        if (VoIPService.getSharedInstance() != null) {
                            if (!VoIPService.getSharedInstance().mutedByAdmin()) {
                                VoIPService.getSharedInstance().setMicMute(!VoIPService.getSharedInstance().isMicMute(), false, true);
                                break;
                            } else {
                                TextView[] textViewArr = ig5Var2.d.h;
                                am.C3(textViewArr[0]);
                                am.C3(textViewArr[1]);
                                try {
                                    Vibrator vibrator = (Vibrator) context2.getSystemService("vibrator");
                                    if (vibrator != null) {
                                        vibrator.vibrate(200L);
                                        break;
                                    }
                                } catch (Exception e) {
                                    lf4.g(e, true);
                                    return;
                                }
                            }
                        }
                        break;
                    default:
                        xe5.g1(ig5Var2.getContext(), new gh1(context2, (byte) 3), Settings.canDrawOverlays(context2), false);
                        break;
                }
            }
        });
        sucVar.setCheckable(true);
        sucVar.a(vo2.o(-1, 38), vo2.o(-1, 76));
        suc sucVar2 = new suc(context, 44.0f);
        ig5Var.d = sucVar2;
        sucVar2.setTextSize(12);
        sucVar2.setOnClickListener(new View.OnClickListener() { // from class: gg5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b3;
                Context context2 = context;
                ig5 ig5Var2 = ig5Var;
                switch (b4) {
                    case 0:
                        if (VoIPService.getSharedInstance() != null) {
                            VoIPService.getSharedInstance().toggleSpeakerphoneOrShowRouteSheet(ig5Var2.getContext(), Settings.canDrawOverlays(context2));
                            break;
                        }
                        break;
                    case 1:
                        if (VoIPService.getSharedInstance() != null) {
                            if (!VoIPService.getSharedInstance().mutedByAdmin()) {
                                VoIPService.getSharedInstance().setMicMute(!VoIPService.getSharedInstance().isMicMute(), false, true);
                                break;
                            } else {
                                TextView[] textViewArr = ig5Var2.d.h;
                                am.C3(textViewArr[0]);
                                am.C3(textViewArr[1]);
                                try {
                                    Vibrator vibrator = (Vibrator) context2.getSystemService("vibrator");
                                    if (vibrator != null) {
                                        vibrator.vibrate(200L);
                                        break;
                                    }
                                } catch (Exception e) {
                                    lf4.g(e, true);
                                    return;
                                }
                            }
                        }
                        break;
                    default:
                        xe5.g1(ig5Var2.getContext(), new gh1(context2, (byte) 3), Settings.canDrawOverlays(context2), false);
                        break;
                }
            }
        });
        suc sucVar3 = new suc(context, 44.0f);
        sucVar3.setTextSize(12);
        sucVar3.c(R.drawable.calls_decline, -1, -3257782, 0.3f, false, jh6.M0(2131742935, null), false, false);
        sucVar3.setOnClickListener(new View.OnClickListener() { // from class: gg5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b;
                Context context2 = context;
                ig5 ig5Var2 = ig5Var;
                switch (b4) {
                    case 0:
                        if (VoIPService.getSharedInstance() != null) {
                            VoIPService.getSharedInstance().toggleSpeakerphoneOrShowRouteSheet(ig5Var2.getContext(), Settings.canDrawOverlays(context2));
                            break;
                        }
                        break;
                    case 1:
                        if (VoIPService.getSharedInstance() != null) {
                            if (!VoIPService.getSharedInstance().mutedByAdmin()) {
                                VoIPService.getSharedInstance().setMicMute(!VoIPService.getSharedInstance().isMicMute(), false, true);
                                break;
                            } else {
                                TextView[] textViewArr = ig5Var2.d.h;
                                am.C3(textViewArr[0]);
                                am.C3(textViewArr[1]);
                                try {
                                    Vibrator vibrator = (Vibrator) context2.getSystemService("vibrator");
                                    if (vibrator != null) {
                                        vibrator.vibrate(200L);
                                        break;
                                    }
                                } catch (Exception e) {
                                    lf4.g(e, true);
                                    return;
                                }
                            }
                        }
                        break;
                    default:
                        xe5.g1(ig5Var2.getContext(), new gh1(context2, (byte) 3), Settings.canDrawOverlays(context2), false);
                        break;
                }
            }
        });
        src srcVar = new src(context);
        srcVar.setChildSize(68);
        srcVar.setUseStartPadding(false);
        srcVar.addView(sucVar, b1f.c(63.0f, 68));
        srcVar.addView(sucVar2, b1f.c(63.0f, 68));
        srcVar.addView(sucVar3, b1f.c(63.0f, 68));
        ig5Var.setWillNotDraw(false);
        ig5Var.addView(srcVar, b1f.t(-1, -2, 0, 6, 0, 6, 0));
        this.f = ig5Var;
        j91Var.addView(ig5Var, b1f.c(-2.0f, -2));
    }

    public static WindowManager.LayoutParams b(Context context) {
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        layoutParams.height = am.M(105.0f);
        layoutParams.width = am.M(105.0f);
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
        fg5 fg5Var = f0;
        if (fg5Var != null) {
            fg5Var.f(false);
            fg5 fg5Var2 = f0;
            WindowManager windowManager = fg5Var2.n;
            dg5 dg5Var = fg5Var2.a;
            dg5Var.animate().scaleX(0.5f).scaleY(0.5f).alpha(0.0f).setListener(new zf5(dg5Var, fg5Var2.b, fg5Var2.d, windowManager, fg5Var2.e)).start();
            f0.e();
            f0 = null;
            pg5.d();
            ru7.e().k(ru7.G2, new Object[0]);
        }
    }

    public static boolean d() {
        VoIPService sharedInstance;
        if (yy9.d() || f0 != null) {
            return true;
        }
        if (!a.G || (sharedInstance = VoIPService.getSharedInstance()) == null || sharedInstance.groupCall == null || sharedInstance.isHangingUp() || g0) {
            return false;
        }
        return a.y || !xe5.p5;
    }

    public static void k(Context context) {
        fg5 fg5Var;
        pg5 pg5Var;
        pg5.g();
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        boolean z = (sharedInstance == null || sharedInstance.groupCall == null || sharedInstance.isHangingUp()) ? false : true;
        Context context2 = a.b;
        Typeface typeface = am.a;
        boolean canDrawOverlays = Settings.canDrawOverlays(context2);
        Activity X = am.X(context);
        boolean z2 = !yy9.d() && (!canDrawOverlays ? !z || g0 || X == null || a.y || xe5.p5 || am.I1(X) || !((pg5Var = pg5.e) == null || pg5Var.b == null) : !z || g0 || (!a.y && xe5.p5));
        if (z2 && (fg5Var = f0) != null && fg5Var.r != canDrawOverlays) {
            c();
        }
        if (!z2) {
            fg5 fg5Var2 = f0;
            if (fg5Var2 != null && !fg5Var2.r) {
                fg5Var2.a.setVisibility(8);
            }
            c();
            return;
        }
        int account = sharedInstance.getAccount();
        if (f0 == null) {
            boolean canDrawOverlays2 = Settings.canDrawOverlays(a.b);
            Activity X2 = am.X(context);
            if (canDrawOverlays2 || X2 != null) {
                fg5 fg5Var3 = new fg5(context, account);
                f0 = fg5Var3;
                fg5Var3.r = canDrawOverlays2;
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
                b2.width = am.M(100.0f);
                b2.height = am.M(150.0f);
                windowManager.addView(f0.b, b2);
                WindowManager.LayoutParams b3 = b(context);
                fg5 fg5Var4 = f0;
                fg5Var4.s = b3;
                windowManager.addView(fg5Var4.a, b3);
                WindowManager.LayoutParams b4 = b(context);
                b4.gravity = 81;
                b4.width = am.M(100.0f);
                b4.height = am.M(150.0f);
                windowManager.addView(f0.d, b4);
                f0.b.setVisibility(8);
                f0.a.setScaleX(0.5f);
                f0.a.setScaleY(0.5f);
                f0.a.setAlpha(0.0f);
                f0.a.animate().alpha(0.7f).scaleY(1.0f).scaleX(1.0f).setDuration(350L).setInterpolator(new OvershootInterpolator()).start();
                ru7.f(f0.h).a(f0, ru7.x2);
                ru7.e().a(f0, ru7.T4);
                ru7.e().a(f0, ru7.E2);
                pg5.d();
            }
        }
        fg5 fg5Var5 = f0;
        if (fg5Var5 != null) {
            rd0 rd0Var = fg5Var5.w;
            if (rd0Var.getTag() == null) {
                rd0Var.animate().setListener(null).cancel();
                if (rd0Var.getVisibility() != 0) {
                    rd0Var.setVisibility(0);
                    rd0Var.setAlpha(0.0f);
                    rd0Var.setScaleX(0.5f);
                    rd0Var.setScaleY(0.5f);
                }
                rd0Var.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
                rd0Var.setTag(1);
            }
        }
    }

    public final void a() {
        boolean z = this.Z || this.y;
        if (this.a0 != z) {
            this.a0 = z;
            dg5 dg5Var = this.a;
            if (z) {
                dg5Var.animate().alpha(1.0f).start();
            } else {
                dg5Var.animate().alpha(0.7f).start();
            }
            this.W.setPressedState(z);
        }
    }

    @Override // nu7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ru7.x2 || i == ru7.T4) {
            h(true);
        } else if (i == ru7.E2) {
            k(a.b);
        }
    }

    public final void e() {
        ru7.f(this.h).n(this, ru7.x2);
        ru7.e().n(this, ru7.T4);
        ru7.e().n(this, ru7.G2);
        ru7.e().n(this, ru7.E2);
    }

    public final void f(boolean z) {
        if (z != this.y) {
            this.y = z;
            j91 j91Var = this.e;
            j91Var.animate().setListener(null).cancel();
            boolean z2 = this.y;
            ig5 ig5Var = this.f;
            if (z2) {
                if (j91Var.getVisibility() != 0) {
                    j91Var.setVisibility(0);
                    j91Var.setAlpha(0.0f);
                    ig5Var.setScaleX(0.7f);
                    ig5Var.setScaleY(0.7f);
                }
                j91Var.getViewTreeObserver().addOnPreDrawListener(new ib(this, (byte) 4));
                j91Var.animate().alpha(1.0f).setDuration(150L).start();
                ig5Var.animate().scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
            } else {
                ig5Var.animate().scaleX(0.7f).scaleY(0.7f).setDuration(150L).start();
                j91Var.animate().alpha(0.0f).setDuration(150L).setListener(new ag5(this, (byte) 1)).start();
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
            k91 k91Var = this.c;
            if (!z) {
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.b0 = animatorSet2;
                animatorSet2.playTogether(ObjectAnimator.ofFloat(k91Var, (Property<k91, Float>) View.ALPHA, k91Var.getAlpha(), 0.0f), ObjectAnimator.ofFloat(k91Var, (Property<k91, Float>) View.SCALE_X, k91Var.getScaleX(), 0.5f), ObjectAnimator.ofFloat(k91Var, (Property<k91, Float>) View.SCALE_Y, k91Var.getScaleY(), 0.5f));
                this.b0.addListener(new ag5(this, b));
                this.b0.setDuration(150L);
                this.b0.start();
                return;
            }
            jd jdVar = this.b;
            if (jdVar.getVisibility() != 0) {
                jdVar.setVisibility(0);
                k91Var.setAlpha(0.0f);
                k91Var.setScaleX(0.5f);
                k91Var.setScaleY(0.5f);
                this.x.I(0);
            }
            AnimatorSet animatorSet3 = new AnimatorSet();
            this.b0 = animatorSet3;
            animatorSet3.playTogether(ObjectAnimator.ofFloat(k91Var, (Property<k91, Float>) View.ALPHA, k91Var.getAlpha(), 1.0f), ObjectAnimator.ofFloat(k91Var, (Property<k91, Float>) View.SCALE_X, k91Var.getScaleX(), 1.0f), ObjectAnimator.ofFloat(k91Var, (Property<k91, Float>) View.SCALE_Y, k91Var.getScaleY(), 1.0f));
            this.b0.setDuration(150L).start();
        }
    }

    public final void h(boolean z) {
        rd0 rd0Var = this.w;
        qd0 qd0Var = rd0Var.a;
        if (qd0Var.f != null) {
            qd0Var.g = true;
            return;
        }
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        te2 te2Var = sharedInstance != null ? sharedInstance.groupCall : null;
        int i = 0;
        int i2 = this.h;
        if (te2Var == null) {
            while (i < 3) {
                rd0Var.b(i, i2, null);
                i++;
            }
            rd0Var.a(z);
            return;
        }
        ArrayList arrayList = te2Var.e;
        long selfId = sharedInstance.getSelfId();
        int size = arrayList.size();
        int i3 = 0;
        while (i < 2) {
            if (i3 < size) {
                TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) arrayList.get(i3);
                if (ca7.C1(groupCallParticipant.peer) != selfId && SystemClock.uptimeMillis() - groupCallParticipant.lastSpeakTime <= 500) {
                    rd0Var.b(i, i2, groupCallParticipant);
                }
                i3++;
            } else {
                rd0Var.b(i, i2, null);
            }
            i++;
            i3++;
        }
        rd0Var.b(2, i2, null);
        rd0Var.a(z);
    }

    public final void i() {
        float max = Math.max(this.s.x, -am.M(36.0f));
        int i = am.q.x;
        dg5 dg5Var = this.a;
        float min = Math.min(max, am.M(36.0f) + (i - dg5Var.getMeasuredWidth()));
        rd0 rd0Var = this.w;
        if (min < 0.0f) {
            rd0Var.setTranslationX(Math.abs(min) / 3.0f);
        } else if (min > i - dg5Var.getMeasuredWidth()) {
            rd0Var.setTranslationX((-Math.abs(min - (i - dg5Var.getMeasuredWidth()))) / 3.0f);
        } else {
            rd0Var.setTranslationX(0.0f);
        }
    }

    public final void j() {
        float f = this.P - this.S;
        jd jdVar = this.b;
        float measuredWidth = (jdVar.getMeasuredWidth() / 2.0f) + f;
        dg5 dg5Var = this.a;
        float measuredHeight = (((jdVar.getMeasuredHeight() / 2.0f) + (this.O - this.T)) - (dg5Var.getMeasuredHeight() / 2.0f)) - am.M(25.0f);
        WindowManager.LayoutParams layoutParams = this.s;
        float f2 = this.Q;
        float f3 = this.d0;
        float f4 = 1.0f - f3;
        layoutParams.x = (int) (((measuredWidth - (dg5Var.getMeasuredWidth() / 2.0f)) * f3) + (f2 * f4));
        layoutParams.y = (int) ((measuredHeight * f3) + (f4 * this.R));
        i();
        if (dg5Var.getParent() != null) {
            this.n.updateViewLayout(dg5Var, this.s);
        }
    }
}

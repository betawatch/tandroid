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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ad5 implements fq7 {
    public static ad5 i0 = null;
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
    public final xc5 X;
    public final xc5 Y;
    public final ed5 Z;
    public final yc5 a;
    public final p39 a0;
    public final ke b;
    public boolean b0;
    public final c91 c;
    public boolean c0;
    public final FrameLayout d;
    public boolean d0;
    public final b91 e;
    public AnimatorSet e0;
    public final cd5 f;
    public final int h;
    public ValueAnimator h0;
    public WindowManager n;
    public boolean r;
    public WindowManager.LayoutParams s;
    public final ce0 w;
    public final n39 x;
    public boolean y;
    public float J = 0.0f;
    public final int[] L = new int[2];
    public final float[] M = new float[2];
    public float P = -1.0f;
    public float Q = -1.0f;
    public boolean f0 = false;
    public float g0 = 0.0f;

    public ad5(final Context context, int i) {
        final byte b = 2;
        final byte b2 = 0;
        this.X = new xc5(this, b2);
        final byte b3 = 1;
        this.Y = new xc5(this, b3);
        this.h = i;
        yc5 yc5Var = new yc5(this, context, ViewConfiguration.get(context).getScaledTouchSlop());
        this.a = yc5Var;
        yc5Var.setAlpha(0.7f);
        ed5 ed5Var = new ed5(context, i);
        this.Z = ed5Var;
        yc5Var.addView(ed5Var, f2i.e(-1, -1, 17));
        ce0 ce0Var = new ce0(context, true);
        this.w = ce0Var;
        ce0Var.setStyle(5);
        ce0Var.setCentered(true);
        ce0Var.setVisibility(8);
        ce0Var.setDelegate(new c55(this, (byte) 12));
        h(false);
        yc5Var.addView(ce0Var, f2i.e(jq7.s1, 36, 49));
        ke keVar = new ke((byte) 26, context, (Object) this);
        this.b = keVar;
        c91 c91Var = new c91(this, context);
        this.c = c91Var;
        keVar.addView(c91Var);
        FrameLayout frameLayout = new FrameLayout(context);
        this.d = frameLayout;
        p39 p39Var = new p39(context);
        this.a0 = p39Var;
        p39Var.setScaleType(ImageView.ScaleType.CENTER);
        n39 n39Var = new n39(R.raw.group_pip_delete_icon, pm.M(40.0f), pm.M(40.0f), true, null);
        this.x = n39Var;
        n39Var.h = true;
        p39Var.setAnimation(n39Var);
        p39Var.setColorFilter(-1);
        frameLayout.addView(p39Var, f2i.d(40, 40.0f, 17, 0.0f, 0.0f, 0.0f, 25.0f));
        b91 b91Var = new b91(this, context, b);
        this.e = b91Var;
        b91Var.setOnClickListener(new gz4(this, (byte) 4));
        b91Var.setClipChildren(false);
        final cd5 cd5Var = new cd5(context);
        cd5Var.f = new RectF();
        Paint paint = new Paint(1);
        cd5Var.h = paint;
        cd5Var.x = true;
        cd5Var.setOrientation(1);
        cd5Var.y = i;
        paint.setAlpha(234);
        c6 c6Var = new c6(context, (byte) 20);
        c6Var.setPadding(pm.M(8.0f), pm.M(8.0f), pm.M(8.0f), pm.M(8.0f));
        vf0 vf0Var = new vf0(context);
        cd5Var.e = vf0Var;
        vf0Var.setRoundRadius(pm.M(22.0f));
        c6Var.addView(vf0Var, f2i.c(44.0f, 44));
        int M = pm.M(6.0f);
        int p = im2.p(-1, 76);
        c6Var.setBackground(eve.h0(M, M, M, M, 0, p, p));
        c6Var.setOnClickListener(new gz4(cd5Var, (byte) 5));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        TextView textView = new TextView(context);
        cd5Var.a = textView;
        textView.setTextColor(-1);
        textView.setTextSize(15.0f);
        textView.setMaxLines(2);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setTypeface(pm.o());
        TextView i2 = dja.i(linearLayout, textView, f2i.o(-1, -2), context);
        cd5Var.b = i2;
        i2.setTextSize(12.0f);
        i2.setTextColor(im2.p(-1, jq7.i2));
        linearLayout.addView(i2, f2i.o(-1, -2));
        c6Var.addView(linearLayout, f2i.d(-1, -2.0f, 16, 55.0f, 0.0f, 0.0f, 0.0f));
        cd5Var.addView(c6Var, f2i.t(-1, -2, 0, 10, 10, 10, 10));
        ivf ivfVar = new ivf(context, 44.0f);
        cd5Var.c = ivfVar;
        ivfVar.setTextSize(12);
        ivfVar.setOnClickListener(new View.OnClickListener() { // from class: bd5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b2;
                Context context2 = context;
                cd5 cd5Var2 = cd5Var;
                switch (b4) {
                    case 0:
                        if (VoIPService.getSharedInstance() != null) {
                            VoIPService.getSharedInstance().toggleSpeakerphoneOrShowRouteSheet(cd5Var2.getContext(), Settings.canDrawOverlays(context2));
                            break;
                        }
                        break;
                    case 1:
                        if (VoIPService.getSharedInstance() != null) {
                            if (!VoIPService.getSharedInstance().mutedByAdmin()) {
                                VoIPService.getSharedInstance().setMicMute(!VoIPService.getSharedInstance().isMicMute(), false, true);
                                break;
                            } else {
                                TextView[] textViewArr = cd5Var2.d.h;
                                pm.E3(textViewArr[0]);
                                pm.E3(textViewArr[1]);
                                try {
                                    Vibrator vibrator = (Vibrator) context2.getSystemService("vibrator");
                                    if (vibrator != null) {
                                        vibrator.vibrate(200L);
                                        break;
                                    }
                                } catch (Exception e) {
                                    xc4.g(e, true);
                                    return;
                                }
                            }
                        }
                        break;
                    default:
                        vb5.h1(cd5Var2.getContext(), new wg1(context2, (byte) 3), Settings.canDrawOverlays(context2), false);
                        break;
                }
            }
        });
        ivfVar.setCheckable(true);
        ivfVar.a(im2.p(-1, 38), im2.p(-1, 76));
        ivf ivfVar2 = new ivf(context, 44.0f);
        cd5Var.d = ivfVar2;
        ivfVar2.setTextSize(12);
        ivfVar2.setOnClickListener(new View.OnClickListener() { // from class: bd5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b3;
                Context context2 = context;
                cd5 cd5Var2 = cd5Var;
                switch (b4) {
                    case 0:
                        if (VoIPService.getSharedInstance() != null) {
                            VoIPService.getSharedInstance().toggleSpeakerphoneOrShowRouteSheet(cd5Var2.getContext(), Settings.canDrawOverlays(context2));
                            break;
                        }
                        break;
                    case 1:
                        if (VoIPService.getSharedInstance() != null) {
                            if (!VoIPService.getSharedInstance().mutedByAdmin()) {
                                VoIPService.getSharedInstance().setMicMute(!VoIPService.getSharedInstance().isMicMute(), false, true);
                                break;
                            } else {
                                TextView[] textViewArr = cd5Var2.d.h;
                                pm.E3(textViewArr[0]);
                                pm.E3(textViewArr[1]);
                                try {
                                    Vibrator vibrator = (Vibrator) context2.getSystemService("vibrator");
                                    if (vibrator != null) {
                                        vibrator.vibrate(200L);
                                        break;
                                    }
                                } catch (Exception e) {
                                    xc4.g(e, true);
                                    return;
                                }
                            }
                        }
                        break;
                    default:
                        vb5.h1(cd5Var2.getContext(), new wg1(context2, (byte) 3), Settings.canDrawOverlays(context2), false);
                        break;
                }
            }
        });
        ivf ivfVar3 = new ivf(context, 44.0f);
        ivfVar3.setTextSize(12);
        ivfVar3.c(R.drawable.calls_decline, -1, -3257782, 0.3f, false, md6.M0(2131742710, null), false, false);
        ivfVar3.setOnClickListener(new View.OnClickListener() { // from class: bd5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b;
                Context context2 = context;
                cd5 cd5Var2 = cd5Var;
                switch (b4) {
                    case 0:
                        if (VoIPService.getSharedInstance() != null) {
                            VoIPService.getSharedInstance().toggleSpeakerphoneOrShowRouteSheet(cd5Var2.getContext(), Settings.canDrawOverlays(context2));
                            break;
                        }
                        break;
                    case 1:
                        if (VoIPService.getSharedInstance() != null) {
                            if (!VoIPService.getSharedInstance().mutedByAdmin()) {
                                VoIPService.getSharedInstance().setMicMute(!VoIPService.getSharedInstance().isMicMute(), false, true);
                                break;
                            } else {
                                TextView[] textViewArr = cd5Var2.d.h;
                                pm.E3(textViewArr[0]);
                                pm.E3(textViewArr[1]);
                                try {
                                    Vibrator vibrator = (Vibrator) context2.getSystemService("vibrator");
                                    if (vibrator != null) {
                                        vibrator.vibrate(200L);
                                        break;
                                    }
                                } catch (Exception e) {
                                    xc4.g(e, true);
                                    return;
                                }
                            }
                        }
                        break;
                    default:
                        vb5.h1(cd5Var2.getContext(), new wg1(context2, (byte) 3), Settings.canDrawOverlays(context2), false);
                        break;
                }
            }
        });
        jsf jsfVar = new jsf(context);
        jsfVar.setChildSize(68);
        jsfVar.setUseStartPadding(false);
        jsfVar.addView(ivfVar, f2i.c(63.0f, 68));
        jsfVar.addView(ivfVar2, f2i.c(63.0f, 68));
        jsfVar.addView(ivfVar3, f2i.c(63.0f, 68));
        cd5Var.setWillNotDraw(false);
        cd5Var.addView(jsfVar, f2i.t(-1, -2, 0, 6, 0, 6, 0));
        this.f = cd5Var;
        b91Var.addView(cd5Var, f2i.c(-2.0f, -2));
    }

    public static WindowManager.LayoutParams b(Context context) {
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        layoutParams.height = pm.M(105.0f);
        layoutParams.width = pm.M(105.0f);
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
        ad5 ad5Var = i0;
        if (ad5Var != null) {
            ad5Var.f(false);
            ad5 ad5Var2 = i0;
            WindowManager windowManager = ad5Var2.n;
            yc5 yc5Var = ad5Var2.a;
            yc5Var.animate().scaleX(0.5f).scaleY(0.5f).alpha(0.0f).setListener(new vc5(yc5Var, ad5Var2.b, ad5Var2.d, windowManager, ad5Var2.e)).start();
            i0.e();
            i0 = null;
            tw0.e();
            jq7.e().k(jq7.G2, new Object[0]);
        }
    }

    public static boolean d() {
        VoIPService sharedInstance;
        if (ar9.d() || i0 != null) {
            return true;
        }
        if (!a.J || (sharedInstance = VoIPService.getSharedInstance()) == null || sharedInstance.groupCall == null || sharedInstance.isHangingUp() || j0) {
            return false;
        }
        return a.y || !vb5.s5;
    }

    public static void k(Context context) {
        ad5 ad5Var;
        tw0 tw0Var;
        tw0.g();
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        boolean z = (sharedInstance == null || sharedInstance.groupCall == null || sharedInstance.isHangingUp()) ? false : true;
        Context context2 = a.b;
        Typeface typeface = pm.a;
        boolean canDrawOverlays = Settings.canDrawOverlays(context2);
        Activity X = pm.X(context);
        boolean z2 = !ar9.d() && (!canDrawOverlays ? !z || j0 || X == null || a.y || vb5.s5 || pm.J1(X) || !((tw0Var = tw0.e) == null || ((gd5) tw0Var.c) == null) : !z || j0 || (!a.y && vb5.s5));
        if (z2 && (ad5Var = i0) != null && ad5Var.r != canDrawOverlays) {
            c();
        }
        if (!z2) {
            ad5 ad5Var2 = i0;
            if (ad5Var2 != null && !ad5Var2.r) {
                ad5Var2.a.setVisibility(8);
            }
            c();
            return;
        }
        int account = sharedInstance.getAccount();
        if (i0 == null) {
            boolean canDrawOverlays2 = Settings.canDrawOverlays(a.b);
            Activity X2 = pm.X(context);
            if (canDrawOverlays2 || X2 != null) {
                ad5 ad5Var3 = new ad5(context, account);
                i0 = ad5Var3;
                ad5Var3.r = canDrawOverlays2;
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
                b2.width = pm.M(100.0f);
                b2.height = pm.M(150.0f);
                windowManager.addView(i0.b, b2);
                WindowManager.LayoutParams b3 = b(context);
                ad5 ad5Var4 = i0;
                ad5Var4.s = b3;
                windowManager.addView(ad5Var4.a, b3);
                WindowManager.LayoutParams b4 = b(context);
                b4.gravity = 81;
                b4.width = pm.M(100.0f);
                b4.height = pm.M(150.0f);
                windowManager.addView(i0.d, b4);
                i0.b.setVisibility(8);
                i0.a.setScaleX(0.5f);
                i0.a.setScaleY(0.5f);
                i0.a.setAlpha(0.0f);
                i0.a.animate().alpha(0.7f).scaleY(1.0f).scaleX(1.0f).setDuration(350L).setInterpolator(new OvershootInterpolator()).start();
                jq7.f(i0.h).a(i0, jq7.x2);
                jq7.e().a(i0, jq7.X4);
                jq7.e().a(i0, jq7.E2);
                tw0.e();
            }
        }
        ad5 ad5Var5 = i0;
        if (ad5Var5 != null) {
            ce0 ce0Var = ad5Var5.w;
            if (ce0Var.getTag() == null) {
                ce0Var.animate().setListener(null).cancel();
                if (ce0Var.getVisibility() != 0) {
                    ce0Var.setVisibility(0);
                    ce0Var.setAlpha(0.0f);
                    ce0Var.setScaleX(0.5f);
                    ce0Var.setScaleY(0.5f);
                }
                ce0Var.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
                ce0Var.setTag(1);
            }
        }
    }

    public final void a() {
        boolean z = this.c0 || this.y;
        if (this.d0 != z) {
            this.d0 = z;
            yc5 yc5Var = this.a;
            if (z) {
                yc5Var.animate().alpha(1.0f).start();
            } else {
                yc5Var.animate().alpha(0.7f).start();
            }
            this.Z.setPressedState(z);
        }
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == jq7.x2 || i == jq7.X4) {
            h(true);
        } else if (i == jq7.E2) {
            k(a.b);
        }
    }

    public final void e() {
        jq7.f(this.h).n(this, jq7.x2);
        jq7.e().n(this, jq7.X4);
        jq7.e().n(this, jq7.G2);
        jq7.e().n(this, jq7.E2);
    }

    public final void f(boolean z) {
        if (z != this.y) {
            this.y = z;
            b91 b91Var = this.e;
            b91Var.animate().setListener(null).cancel();
            boolean z2 = this.y;
            cd5 cd5Var = this.f;
            if (z2) {
                if (b91Var.getVisibility() != 0) {
                    b91Var.setVisibility(0);
                    b91Var.setAlpha(0.0f);
                    cd5Var.setScaleX(0.7f);
                    cd5Var.setScaleY(0.7f);
                }
                b91Var.getViewTreeObserver().addOnPreDrawListener(new jb(this, (byte) 4));
                b91Var.animate().alpha(1.0f).setDuration(150L).start();
                cd5Var.animate().scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
            } else {
                cd5Var.animate().scaleX(0.7f).scaleY(0.7f).setDuration(150L).start();
                b91Var.animate().alpha(0.0f).setDuration(150L).setListener(new wc5(this, (byte) 1)).start();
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
            c91 c91Var = this.c;
            if (!z) {
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.e0 = animatorSet2;
                animatorSet2.playTogether(ObjectAnimator.ofFloat(c91Var, (Property<c91, Float>) View.ALPHA, c91Var.getAlpha(), 0.0f), ObjectAnimator.ofFloat(c91Var, (Property<c91, Float>) View.SCALE_X, c91Var.getScaleX(), 0.5f), ObjectAnimator.ofFloat(c91Var, (Property<c91, Float>) View.SCALE_Y, c91Var.getScaleY(), 0.5f));
                this.e0.addListener(new wc5(this, b));
                this.e0.setDuration(150L);
                this.e0.start();
                return;
            }
            ke keVar = this.b;
            if (keVar.getVisibility() != 0) {
                keVar.setVisibility(0);
                c91Var.setAlpha(0.0f);
                c91Var.setScaleX(0.5f);
                c91Var.setScaleY(0.5f);
                this.x.I(0);
            }
            AnimatorSet animatorSet3 = new AnimatorSet();
            this.e0 = animatorSet3;
            animatorSet3.playTogether(ObjectAnimator.ofFloat(c91Var, (Property<c91, Float>) View.ALPHA, c91Var.getAlpha(), 1.0f), ObjectAnimator.ofFloat(c91Var, (Property<c91, Float>) View.SCALE_X, c91Var.getScaleX(), 1.0f), ObjectAnimator.ofFloat(c91Var, (Property<c91, Float>) View.SCALE_Y, c91Var.getScaleY(), 1.0f));
            this.e0.setDuration(150L).start();
        }
    }

    public final void h(boolean z) {
        ce0 ce0Var = this.w;
        be0 be0Var = ce0Var.a;
        if (be0Var.f != null) {
            be0Var.g = true;
            return;
        }
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        jc2 jc2Var = sharedInstance != null ? sharedInstance.groupCall : null;
        int i = 0;
        int i2 = this.h;
        if (jc2Var == null) {
            while (i < 3) {
                ce0Var.b(i, i2, null);
                i++;
            }
            ce0Var.a(z);
            return;
        }
        ArrayList arrayList = jc2Var.e;
        long selfId = sharedInstance.getSelfId();
        int size = arrayList.size();
        int i3 = 0;
        while (i < 2) {
            if (i3 < size) {
                pwb pwbVar = (pwb) arrayList.get(i3);
                if (n57.G1(pwbVar.peer) != selfId && SystemClock.uptimeMillis() - pwbVar.lastSpeakTime <= 500) {
                    ce0Var.b(i, i2, pwbVar);
                }
                i3++;
            } else {
                ce0Var.b(i, i2, null);
            }
            i++;
            i3++;
        }
        ce0Var.b(2, i2, null);
        ce0Var.a(z);
    }

    public final void i() {
        float max = Math.max(this.s.x, -pm.M(36.0f));
        int i = pm.q.x;
        yc5 yc5Var = this.a;
        float min = Math.min(max, pm.M(36.0f) + (i - yc5Var.getMeasuredWidth()));
        ce0 ce0Var = this.w;
        if (min < 0.0f) {
            ce0Var.setTranslationX(Math.abs(min) / 3.0f);
        } else if (min > i - yc5Var.getMeasuredWidth()) {
            ce0Var.setTranslationX((-Math.abs(min - (i - yc5Var.getMeasuredWidth()))) / 3.0f);
        } else {
            ce0Var.setTranslationX(0.0f);
        }
    }

    public final void j() {
        float f = this.S - this.V;
        ke keVar = this.b;
        float measuredWidth = (keVar.getMeasuredWidth() / 2.0f) + f;
        yc5 yc5Var = this.a;
        float measuredHeight = (((keVar.getMeasuredHeight() / 2.0f) + (this.R - this.W)) - (yc5Var.getMeasuredHeight() / 2.0f)) - pm.M(25.0f);
        WindowManager.LayoutParams layoutParams = this.s;
        float f2 = this.T;
        float f3 = this.g0;
        float f4 = 1.0f - f3;
        layoutParams.x = (int) (((measuredWidth - (yc5Var.getMeasuredWidth() / 2.0f)) * f3) + (f2 * f4));
        layoutParams.y = (int) ((measuredHeight * f3) + (f4 * this.U));
        i();
        if (yc5Var.getParent() != null) {
            this.n.updateViewLayout(yc5Var, this.s);
        }
    }
}

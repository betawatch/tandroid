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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class um5 implements m28 {
    public static um5 i0 = null;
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
    public final qm5 X;
    public final qm5 Y;
    public final zm5 Z;
    public final sm5 a;
    public final ti9 a0;
    public final me b;
    public boolean b0;
    public final xa1 c;
    public boolean c0;
    public final FrameLayout d;
    public boolean d0;
    public final wa1 e;
    public AnimatorSet e0;
    public final xm5 f;
    public final int h;
    public ValueAnimator h0;
    public WindowManager n;
    public boolean r;
    public WindowManager.LayoutParams s;
    public final bf0 w;
    public final qi9 x;
    public boolean y;
    public float J = 0.0f;
    public final int[] L = new int[2];
    public final float[] M = new float[2];
    public float P = -1.0f;
    public float Q = -1.0f;
    public boolean f0 = false;
    public float g0 = 0.0f;

    public um5(final Context context, int i) {
        final byte b = 2;
        final byte b2 = 0;
        this.X = new qm5(this, b2);
        final byte b3 = 1;
        this.Y = new qm5(this, b3);
        this.h = i;
        sm5 sm5Var = new sm5(this, context, ViewConfiguration.get(context).getScaledTouchSlop());
        this.a = sm5Var;
        sm5Var.setAlpha(0.7f);
        zm5 zm5Var = new zm5(context, i);
        this.Z = zm5Var;
        sm5Var.addView(zm5Var, hyg.e(-1, -1, 17));
        bf0 bf0Var = new bf0(context, true);
        this.w = bf0Var;
        bf0Var.setStyle(5);
        bf0Var.setCentered(true);
        bf0Var.setVisibility(8);
        bf0Var.setDelegate(new kb5(this, (byte) 14));
        h(false);
        sm5Var.addView(bf0Var, hyg.e(q28.s1, 36, 49));
        me meVar = new me((byte) 25, context, (Object) this);
        this.b = meVar;
        xa1 xa1Var = new xa1(this, context);
        this.c = xa1Var;
        meVar.addView(xa1Var);
        FrameLayout frameLayout = new FrameLayout(context);
        this.d = frameLayout;
        ti9 ti9Var = new ti9(context);
        this.a0 = ti9Var;
        ti9Var.setScaleType(ImageView.ScaleType.CENTER);
        qi9 qi9Var = new qi9(R.raw.group_pip_delete_icon, an.M(40.0f), an.M(40.0f), true, null);
        this.x = qi9Var;
        qi9Var.h = true;
        ti9Var.setAnimation(qi9Var);
        ti9Var.setColorFilter(-1);
        frameLayout.addView(ti9Var, hyg.d(40, 40.0f, 17, 0.0f, 0.0f, 0.0f, 25.0f));
        wa1 wa1Var = new wa1(this, context, b);
        this.e = wa1Var;
        wa1Var.setOnClickListener(new s75(this, (byte) 4));
        wa1Var.setClipChildren(false);
        final xm5 xm5Var = new xm5(context);
        xm5Var.f = new RectF();
        Paint paint = new Paint(1);
        xm5Var.h = paint;
        xm5Var.x = true;
        xm5Var.setOrientation(1);
        xm5Var.y = i;
        paint.setAlpha(234);
        wm5 wm5Var = new wm5(context);
        wm5Var.setPadding(an.M(8.0f), an.M(8.0f), an.M(8.0f), an.M(8.0f));
        vg0 vg0Var = new vg0(context);
        xm5Var.e = vg0Var;
        vg0Var.setRoundRadius(an.M(22.0f));
        wm5Var.addView(vg0Var, hyg.c(44.0f, 44));
        int M = an.M(6.0f);
        int p = fr2.p(-1, 76);
        wm5Var.setBackground(fqd.h0(M, M, M, M, 0, p, p));
        wm5Var.setOnClickListener(new s75(xm5Var, (byte) 5));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        TextView textView = new TextView(context);
        xm5Var.a = textView;
        textView.setTextColor(-1);
        textView.setTextSize(15.0f);
        textView.setMaxLines(2);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setTypeface(an.o());
        TextView l = dd9.l(linearLayout, textView, hyg.o(-1, -2), context);
        xm5Var.b = l;
        l.setTextSize(12.0f);
        l.setTextColor(fr2.p(-1, q28.i2));
        linearLayout.addView(l, hyg.o(-1, -2));
        wm5Var.addView(linearLayout, hyg.d(-1, -2.0f, 16, 55.0f, 0.0f, 0.0f, 0.0f));
        xm5Var.addView(wm5Var, hyg.t(-1, -2, 0, 10, 10, 10, 10));
        lre lreVar = new lre(context, 44.0f);
        xm5Var.c = lreVar;
        lreVar.setTextSize(12);
        lreVar.setOnClickListener(new View.OnClickListener() { // from class: vm5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b2;
                Context context2 = context;
                xm5 xm5Var2 = xm5Var;
                switch (b4) {
                    case 0:
                        if (VoIPService.getSharedInstance() != null) {
                            VoIPService.getSharedInstance().toggleSpeakerphoneOrShowRouteSheet(xm5Var2.getContext(), Settings.canDrawOverlays(context2));
                            break;
                        }
                        break;
                    case 1:
                        if (VoIPService.getSharedInstance() != null) {
                            if (!VoIPService.getSharedInstance().mutedByAdmin()) {
                                VoIPService.getSharedInstance().setMicMute(!VoIPService.getSharedInstance().isMicMute(), false, true);
                                break;
                            } else {
                                TextView[] textViewArr = xm5Var2.d.h;
                                an.E3(textViewArr[0]);
                                an.E3(textViewArr[1]);
                                try {
                                    Vibrator vibrator = (Vibrator) context2.getSystemService("vibrator");
                                    if (vibrator != null) {
                                        vibrator.vibrate(200L);
                                        break;
                                    }
                                } catch (Exception e) {
                                    lk4.g(e, true);
                                    return;
                                }
                            }
                        }
                        break;
                    default:
                        nl5.h1(xm5Var2.getContext(), new bj1(context2, (byte) 3), Settings.canDrawOverlays(context2), false);
                        break;
                }
            }
        });
        lreVar.setCheckable(true);
        lreVar.a(fr2.p(-1, 38), fr2.p(-1, 76));
        lre lreVar2 = new lre(context, 44.0f);
        xm5Var.d = lreVar2;
        lreVar2.setTextSize(12);
        lreVar2.setOnClickListener(new View.OnClickListener() { // from class: vm5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b3;
                Context context2 = context;
                xm5 xm5Var2 = xm5Var;
                switch (b4) {
                    case 0:
                        if (VoIPService.getSharedInstance() != null) {
                            VoIPService.getSharedInstance().toggleSpeakerphoneOrShowRouteSheet(xm5Var2.getContext(), Settings.canDrawOverlays(context2));
                            break;
                        }
                        break;
                    case 1:
                        if (VoIPService.getSharedInstance() != null) {
                            if (!VoIPService.getSharedInstance().mutedByAdmin()) {
                                VoIPService.getSharedInstance().setMicMute(!VoIPService.getSharedInstance().isMicMute(), false, true);
                                break;
                            } else {
                                TextView[] textViewArr = xm5Var2.d.h;
                                an.E3(textViewArr[0]);
                                an.E3(textViewArr[1]);
                                try {
                                    Vibrator vibrator = (Vibrator) context2.getSystemService("vibrator");
                                    if (vibrator != null) {
                                        vibrator.vibrate(200L);
                                        break;
                                    }
                                } catch (Exception e) {
                                    lk4.g(e, true);
                                    return;
                                }
                            }
                        }
                        break;
                    default:
                        nl5.h1(xm5Var2.getContext(), new bj1(context2, (byte) 3), Settings.canDrawOverlays(context2), false);
                        break;
                }
            }
        });
        lre lreVar3 = new lre(context, 44.0f);
        lreVar3.setTextSize(12);
        lreVar3.c(R.drawable.calls_decline, -1, -3257782, 0.3f, false, oo6.M0(2131742809, null), false, false);
        lreVar3.setOnClickListener(new View.OnClickListener() { // from class: vm5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b;
                Context context2 = context;
                xm5 xm5Var2 = xm5Var;
                switch (b4) {
                    case 0:
                        if (VoIPService.getSharedInstance() != null) {
                            VoIPService.getSharedInstance().toggleSpeakerphoneOrShowRouteSheet(xm5Var2.getContext(), Settings.canDrawOverlays(context2));
                            break;
                        }
                        break;
                    case 1:
                        if (VoIPService.getSharedInstance() != null) {
                            if (!VoIPService.getSharedInstance().mutedByAdmin()) {
                                VoIPService.getSharedInstance().setMicMute(!VoIPService.getSharedInstance().isMicMute(), false, true);
                                break;
                            } else {
                                TextView[] textViewArr = xm5Var2.d.h;
                                an.E3(textViewArr[0]);
                                an.E3(textViewArr[1]);
                                try {
                                    Vibrator vibrator = (Vibrator) context2.getSystemService("vibrator");
                                    if (vibrator != null) {
                                        vibrator.vibrate(200L);
                                        break;
                                    }
                                } catch (Exception e) {
                                    lk4.g(e, true);
                                    return;
                                }
                            }
                        }
                        break;
                    default:
                        nl5.h1(xm5Var2.getContext(), new bj1(context2, (byte) 3), Settings.canDrawOverlays(context2), false);
                        break;
                }
            }
        });
        goe goeVar = new goe(context);
        goeVar.setChildSize(68);
        goeVar.setUseStartPadding(false);
        goeVar.addView(lreVar, hyg.c(63.0f, 68));
        goeVar.addView(lreVar2, hyg.c(63.0f, 68));
        goeVar.addView(lreVar3, hyg.c(63.0f, 68));
        xm5Var.setWillNotDraw(false);
        xm5Var.addView(goeVar, hyg.t(-1, -2, 0, 6, 0, 6, 0));
        this.f = xm5Var;
        wa1Var.addView(xm5Var, hyg.c(-2.0f, -2));
    }

    public static WindowManager.LayoutParams b(Context context) {
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        layoutParams.height = an.M(105.0f);
        layoutParams.width = an.M(105.0f);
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
        um5 um5Var = i0;
        if (um5Var != null) {
            um5Var.f(false);
            um5 um5Var2 = i0;
            WindowManager windowManager = um5Var2.n;
            sm5 sm5Var = um5Var2.a;
            sm5Var.animate().scaleX(0.5f).scaleY(0.5f).alpha(0.0f).setListener(new om5(sm5Var, um5Var2.b, um5Var2.d, windowManager, um5Var2.e)).start();
            i0.e();
            i0 = null;
            en5.e();
            q28.e().k(q28.G2, new Object[0]);
        }
    }

    public static boolean d() {
        VoIPService sharedInstance;
        if (d8a.e() || i0 != null) {
            return true;
        }
        if (!a.J || (sharedInstance = VoIPService.getSharedInstance()) == null || sharedInstance.groupCall == null || sharedInstance.isHangingUp() || j0) {
            return false;
        }
        return a.y || !nl5.s5;
    }

    public static void k(Context context) {
        um5 um5Var;
        en5 en5Var;
        en5.f();
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        boolean z = (sharedInstance == null || sharedInstance.groupCall == null || sharedInstance.isHangingUp()) ? false : true;
        Context context2 = a.b;
        Typeface typeface = an.a;
        boolean canDrawOverlays = Settings.canDrawOverlays(context2);
        Activity X = an.X(context);
        boolean z2 = !d8a.e() && (!canDrawOverlays ? !z || j0 || X == null || a.y || nl5.s5 || an.J1(X) || !((en5Var = en5.e) == null || en5Var.b == null) : !z || j0 || (!a.y && nl5.s5));
        if (z2 && (um5Var = i0) != null && um5Var.r != canDrawOverlays) {
            c();
        }
        if (!z2) {
            um5 um5Var2 = i0;
            if (um5Var2 != null && !um5Var2.r) {
                um5Var2.a.setVisibility(8);
            }
            c();
            return;
        }
        int account = sharedInstance.getAccount();
        if (i0 == null) {
            boolean canDrawOverlays2 = Settings.canDrawOverlays(a.b);
            Activity X2 = an.X(context);
            if (canDrawOverlays2 || X2 != null) {
                um5 um5Var3 = new um5(context, account);
                i0 = um5Var3;
                um5Var3.r = canDrawOverlays2;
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
                b2.width = an.M(100.0f);
                b2.height = an.M(150.0f);
                windowManager.addView(i0.b, b2);
                WindowManager.LayoutParams b3 = b(context);
                um5 um5Var4 = i0;
                um5Var4.s = b3;
                windowManager.addView(um5Var4.a, b3);
                WindowManager.LayoutParams b4 = b(context);
                b4.gravity = 81;
                b4.width = an.M(100.0f);
                b4.height = an.M(150.0f);
                windowManager.addView(i0.d, b4);
                i0.b.setVisibility(8);
                i0.a.setScaleX(0.5f);
                i0.a.setScaleY(0.5f);
                i0.a.setAlpha(0.0f);
                i0.a.animate().alpha(0.7f).scaleY(1.0f).scaleX(1.0f).setDuration(350L).setInterpolator(new OvershootInterpolator()).start();
                q28.f(i0.h).a(i0, q28.x2);
                q28.e().a(i0, q28.X4);
                q28.e().a(i0, q28.E2);
                en5.e();
            }
        }
        um5 um5Var5 = i0;
        if (um5Var5 != null) {
            bf0 bf0Var = um5Var5.w;
            if (bf0Var.getTag() == null) {
                bf0Var.animate().setListener(null).cancel();
                if (bf0Var.getVisibility() != 0) {
                    bf0Var.setVisibility(0);
                    bf0Var.setAlpha(0.0f);
                    bf0Var.setScaleX(0.5f);
                    bf0Var.setScaleY(0.5f);
                }
                bf0Var.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
                bf0Var.setTag(1);
            }
        }
    }

    public final void a() {
        boolean z = this.c0 || this.y;
        if (this.d0 != z) {
            this.d0 = z;
            sm5 sm5Var = this.a;
            if (z) {
                sm5Var.animate().alpha(1.0f).start();
            } else {
                sm5Var.animate().alpha(0.7f).start();
            }
            this.Z.setPressedState(z);
        }
    }

    @Override // m28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == q28.x2 || i == q28.X4) {
            h(true);
        } else if (i == q28.E2) {
            k(a.b);
        }
    }

    public final void e() {
        q28.f(this.h).n(this, q28.x2);
        q28.e().n(this, q28.X4);
        q28.e().n(this, q28.G2);
        q28.e().n(this, q28.E2);
    }

    public final void f(boolean z) {
        if (z != this.y) {
            this.y = z;
            wa1 wa1Var = this.e;
            wa1Var.animate().setListener(null).cancel();
            boolean z2 = this.y;
            xm5 xm5Var = this.f;
            if (z2) {
                if (wa1Var.getVisibility() != 0) {
                    wa1Var.setVisibility(0);
                    wa1Var.setAlpha(0.0f);
                    xm5Var.setScaleX(0.7f);
                    xm5Var.setScaleY(0.7f);
                }
                wa1Var.getViewTreeObserver().addOnPreDrawListener(new jb(this, (byte) 4));
                wa1Var.animate().alpha(1.0f).setDuration(150L).start();
                xm5Var.animate().scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
            } else {
                xm5Var.animate().scaleX(0.7f).scaleY(0.7f).setDuration(150L).start();
                wa1Var.animate().alpha(0.0f).setDuration(150L).setListener(new pm5(this, (byte) 1)).start();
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
            xa1 xa1Var = this.c;
            if (!z) {
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.e0 = animatorSet2;
                animatorSet2.playTogether(ObjectAnimator.ofFloat(xa1Var, (Property<xa1, Float>) View.ALPHA, xa1Var.getAlpha(), 0.0f), ObjectAnimator.ofFloat(xa1Var, (Property<xa1, Float>) View.SCALE_X, xa1Var.getScaleX(), 0.5f), ObjectAnimator.ofFloat(xa1Var, (Property<xa1, Float>) View.SCALE_Y, xa1Var.getScaleY(), 0.5f));
                this.e0.addListener(new pm5(this, b));
                this.e0.setDuration(150L);
                this.e0.start();
                return;
            }
            me meVar = this.b;
            if (meVar.getVisibility() != 0) {
                meVar.setVisibility(0);
                xa1Var.setAlpha(0.0f);
                xa1Var.setScaleX(0.5f);
                xa1Var.setScaleY(0.5f);
                this.x.I(0);
            }
            AnimatorSet animatorSet3 = new AnimatorSet();
            this.e0 = animatorSet3;
            animatorSet3.playTogether(ObjectAnimator.ofFloat(xa1Var, (Property<xa1, Float>) View.ALPHA, xa1Var.getAlpha(), 1.0f), ObjectAnimator.ofFloat(xa1Var, (Property<xa1, Float>) View.SCALE_X, xa1Var.getScaleX(), 1.0f), ObjectAnimator.ofFloat(xa1Var, (Property<xa1, Float>) View.SCALE_Y, xa1Var.getScaleY(), 1.0f));
            this.e0.setDuration(150L).start();
        }
    }

    public final void h(boolean z) {
        bf0 bf0Var = this.w;
        af0 af0Var = bf0Var.a;
        if (af0Var.f != null) {
            af0Var.g = true;
            return;
        }
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        vg2 vg2Var = sharedInstance != null ? sharedInstance.groupCall : null;
        int i = 0;
        int i2 = this.h;
        if (vg2Var == null) {
            while (i < 3) {
                bf0Var.b(i, i2, null);
                i++;
            }
            bf0Var.a(z);
            return;
        }
        ArrayList arrayList = vg2Var.e;
        long selfId = sharedInstance.getSelfId();
        int size = arrayList.size();
        int i3 = 0;
        while (i < 2) {
            if (i3 < size) {
                TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) arrayList.get(i3);
                if (hh7.F1(groupCallParticipant.peer) != selfId && SystemClock.uptimeMillis() - groupCallParticipant.lastSpeakTime <= 500) {
                    bf0Var.b(i, i2, groupCallParticipant);
                }
                i3++;
            } else {
                bf0Var.b(i, i2, null);
            }
            i++;
            i3++;
        }
        bf0Var.b(2, i2, null);
        bf0Var.a(z);
    }

    public final void i() {
        float max = Math.max(this.s.x, -an.M(36.0f));
        int i = an.q.x;
        sm5 sm5Var = this.a;
        float min = Math.min(max, an.M(36.0f) + (i - sm5Var.getMeasuredWidth()));
        bf0 bf0Var = this.w;
        if (min < 0.0f) {
            bf0Var.setTranslationX(Math.abs(min) / 3.0f);
        } else if (min > i - sm5Var.getMeasuredWidth()) {
            bf0Var.setTranslationX((-Math.abs(min - (i - sm5Var.getMeasuredWidth()))) / 3.0f);
        } else {
            bf0Var.setTranslationX(0.0f);
        }
    }

    public final void j() {
        float f = this.S - this.V;
        me meVar = this.b;
        float measuredWidth = (meVar.getMeasuredWidth() / 2.0f) + f;
        sm5 sm5Var = this.a;
        float measuredHeight = (((meVar.getMeasuredHeight() / 2.0f) + (this.R - this.W)) - (sm5Var.getMeasuredHeight() / 2.0f)) - an.M(25.0f);
        WindowManager.LayoutParams layoutParams = this.s;
        float f2 = this.T;
        float f3 = this.g0;
        float f4 = 1.0f - f3;
        layoutParams.x = (int) (((measuredWidth - (sm5Var.getMeasuredWidth() / 2.0f)) * f3) + (f2 * f4));
        layoutParams.y = (int) ((measuredHeight * f3) + (f4 * this.U));
        i();
        if (sm5Var.getParent() != null) {
            this.n.updateViewLayout(sm5Var, this.s);
        }
    }
}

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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class qh5 implements tw7 {
    public static qh5 f0 = null;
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
    public final mh5 U;
    public final mh5 V;
    public final vh5 W;
    public final fd9 X;
    public boolean Y;
    public boolean Z;
    public final oh5 a;
    public boolean a0;
    public final kd b;
    public AnimatorSet b0;
    public final k91 c;
    public final FrameLayout d;
    public final j91 e;
    public ValueAnimator e0;
    public final th5 f;
    public final int h;
    public WindowManager n;
    public boolean r;
    public WindowManager.LayoutParams s;
    public final sd0 w;
    public final cd9 x;
    public boolean y;
    public float G = 0.0f;
    public final int[] I = new int[2];
    public final float[] J = new float[2];
    public float M = -1.0f;
    public float N = -1.0f;
    public boolean c0 = false;
    public float d0 = 0.0f;

    public qh5(final Context context, int i) {
        final byte b = 2;
        final byte b2 = 0;
        this.U = new mh5(this, b2);
        final byte b3 = 1;
        this.V = new mh5(this, b3);
        this.h = i;
        oh5 oh5Var = new oh5(this, context, ViewConfiguration.get(context).getScaledTouchSlop());
        this.a = oh5Var;
        oh5Var.setAlpha(0.7f);
        vh5 vh5Var = new vh5(context, i);
        this.W = vh5Var;
        oh5Var.addView(vh5Var, o6f.e(-1, -1, 17));
        sd0 sd0Var = new sd0(context, true);
        this.w = sd0Var;
        sd0Var.setStyle(5);
        sd0Var.setCentered(true);
        sd0Var.setVisibility(8);
        sd0Var.setDelegate(new ya5(this, (byte) 8));
        h(false);
        oh5Var.addView(sd0Var, o6f.e(xw7.s1, 36, 49));
        kd kdVar = new kd((byte) 25, context, (Object) this);
        this.b = kdVar;
        k91 k91Var = new k91(this, context);
        this.c = k91Var;
        kdVar.addView(k91Var);
        FrameLayout frameLayout = new FrameLayout(context);
        this.d = frameLayout;
        fd9 fd9Var = new fd9(context);
        this.X = fd9Var;
        fd9Var.setScaleType(ImageView.ScaleType.CENTER);
        cd9 cd9Var = new cd9(R.raw.group_pip_delete_icon, bm.M(40.0f), bm.M(40.0f), true, null);
        this.x = cd9Var;
        cd9Var.h = true;
        fd9Var.setAnimation(cd9Var);
        fd9Var.setColorFilter(-1);
        frameLayout.addView(fd9Var, o6f.d(40, 40.0f, 17, 0.0f, 0.0f, 0.0f, 25.0f));
        j91 j91Var = new j91(this, context, b);
        this.e = j91Var;
        j91Var.setOnClickListener(new uf5(this, b));
        j91Var.setClipChildren(false);
        final th5 th5Var = new th5(context);
        th5Var.f = new RectF();
        Paint paint = new Paint(1);
        th5Var.h = paint;
        th5Var.x = true;
        th5Var.setOrientation(1);
        th5Var.y = i;
        paint.setAlpha(234);
        sh5 sh5Var = new sh5(context);
        sh5Var.setPadding(bm.M(8.0f), bm.M(8.0f), bm.M(8.0f), bm.M(8.0f));
        mf0 mf0Var = new mf0(context);
        th5Var.e = mf0Var;
        mf0Var.setRoundRadius(bm.M(22.0f));
        sh5Var.addView(mf0Var, o6f.c(44.0f, 44));
        int M = bm.M(6.0f);
        int p = fp2.p(-1, 76);
        sh5Var.setBackground(p0c.h0(M, M, M, M, 0, p, p));
        sh5Var.setOnClickListener(new uf5(th5Var, (byte) 3));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        TextView textView = new TextView(context);
        th5Var.a = textView;
        textView.setTextColor(-1);
        textView.setTextSize(15.0f);
        textView.setMaxLines(2);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setTypeface(bm.o());
        TextView j = nu9.j(linearLayout, textView, o6f.o(-1, -2), context);
        th5Var.b = j;
        j.setTextSize(12.0f);
        j.setTextColor(fp2.p(-1, xw7.i2));
        linearLayout.addView(j, o6f.o(-1, -2));
        sh5Var.addView(linearLayout, o6f.d(-1, -2.0f, 16, 55.0f, 0.0f, 0.0f, 0.0f));
        th5Var.addView(sh5Var, o6f.t(-1, -2, 0, 10, 10, 10, 10));
        f0d f0dVar = new f0d(context, 44.0f);
        th5Var.c = f0dVar;
        f0dVar.setTextSize(12);
        f0dVar.setOnClickListener(new View.OnClickListener() { // from class: rh5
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
                                bm.D3(textViewArr[0]);
                                bm.D3(textViewArr[1]);
                                try {
                                    Vibrator vibrator = (Vibrator) context2.getSystemService("vibrator");
                                    if (vibrator != null) {
                                        vibrator.vibrate(200L);
                                        break;
                                    }
                                } catch (Exception e) {
                                    zf4.g(e, true);
                                    return;
                                }
                            }
                        }
                        break;
                    default:
                        jg5.h1(th5Var2.getContext(), new gh1(context2, (byte) 3), Settings.canDrawOverlays(context2), false);
                        break;
                }
            }
        });
        f0dVar.setCheckable(true);
        f0dVar.a(fp2.p(-1, 38), fp2.p(-1, 76));
        f0d f0dVar2 = new f0d(context, 44.0f);
        th5Var.d = f0dVar2;
        f0dVar2.setTextSize(12);
        f0dVar2.setOnClickListener(new View.OnClickListener() { // from class: rh5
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
                                bm.D3(textViewArr[0]);
                                bm.D3(textViewArr[1]);
                                try {
                                    Vibrator vibrator = (Vibrator) context2.getSystemService("vibrator");
                                    if (vibrator != null) {
                                        vibrator.vibrate(200L);
                                        break;
                                    }
                                } catch (Exception e) {
                                    zf4.g(e, true);
                                    return;
                                }
                            }
                        }
                        break;
                    default:
                        jg5.h1(th5Var2.getContext(), new gh1(context2, (byte) 3), Settings.canDrawOverlays(context2), false);
                        break;
                }
            }
        });
        f0d f0dVar3 = new f0d(context, 44.0f);
        f0dVar3.setTextSize(12);
        f0dVar3.c(R.drawable.calls_decline, -1, -3257782, 0.3f, false, wi6.M0(2131742837, null), false, false);
        f0dVar3.setOnClickListener(new View.OnClickListener() { // from class: rh5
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
                                bm.D3(textViewArr[0]);
                                bm.D3(textViewArr[1]);
                                try {
                                    Vibrator vibrator = (Vibrator) context2.getSystemService("vibrator");
                                    if (vibrator != null) {
                                        vibrator.vibrate(200L);
                                        break;
                                    }
                                } catch (Exception e) {
                                    zf4.g(e, true);
                                    return;
                                }
                            }
                        }
                        break;
                    default:
                        jg5.h1(th5Var2.getContext(), new gh1(context2, (byte) 3), Settings.canDrawOverlays(context2), false);
                        break;
                }
            }
        });
        exc excVar = new exc(context);
        excVar.setChildSize(68);
        excVar.setUseStartPadding(false);
        excVar.addView(f0dVar, o6f.c(63.0f, 68));
        excVar.addView(f0dVar2, o6f.c(63.0f, 68));
        excVar.addView(f0dVar3, o6f.c(63.0f, 68));
        th5Var.setWillNotDraw(false);
        th5Var.addView(excVar, o6f.t(-1, -2, 0, 6, 0, 6, 0));
        this.f = th5Var;
        j91Var.addView(th5Var, o6f.c(-2.0f, -2));
    }

    public static WindowManager.LayoutParams b(Context context) {
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        layoutParams.height = bm.M(105.0f);
        layoutParams.width = bm.M(105.0f);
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
        qh5 qh5Var = f0;
        if (qh5Var != null) {
            qh5Var.f(false);
            qh5 qh5Var2 = f0;
            WindowManager windowManager = qh5Var2.n;
            oh5 oh5Var = qh5Var2.a;
            oh5Var.animate().scaleX(0.5f).scaleY(0.5f).alpha(0.0f).setListener(new kh5(oh5Var, qh5Var2.b, qh5Var2.d, windowManager, qh5Var2.e)).start();
            f0.e();
            f0 = null;
            ai5.e();
            xw7.e().k(xw7.G2, new Object[0]);
        }
    }

    public static boolean d() {
        VoIPService sharedInstance;
        if (c2a.e() || f0 != null) {
            return true;
        }
        if (!a.G || (sharedInstance = VoIPService.getSharedInstance()) == null || sharedInstance.groupCall == null || sharedInstance.isHangingUp() || g0) {
            return false;
        }
        return a.y || !jg5.p5;
    }

    public static void k(Context context) {
        qh5 qh5Var;
        ai5 ai5Var;
        ai5.f();
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        boolean z = (sharedInstance == null || sharedInstance.groupCall == null || sharedInstance.isHangingUp()) ? false : true;
        Context context2 = a.b;
        Typeface typeface = bm.a;
        boolean canDrawOverlays = Settings.canDrawOverlays(context2);
        Activity X = bm.X(context);
        boolean z2 = !c2a.e() && (!canDrawOverlays ? !z || g0 || X == null || a.y || jg5.p5 || bm.J1(X) || !((ai5Var = ai5.e) == null || ai5Var.b == null) : !z || g0 || (!a.y && jg5.p5));
        if (z2 && (qh5Var = f0) != null && qh5Var.r != canDrawOverlays) {
            c();
        }
        if (!z2) {
            qh5 qh5Var2 = f0;
            if (qh5Var2 != null && !qh5Var2.r) {
                qh5Var2.a.setVisibility(8);
            }
            c();
            return;
        }
        int account = sharedInstance.getAccount();
        if (f0 == null) {
            boolean canDrawOverlays2 = Settings.canDrawOverlays(a.b);
            Activity X2 = bm.X(context);
            if (canDrawOverlays2 || X2 != null) {
                qh5 qh5Var3 = new qh5(context, account);
                f0 = qh5Var3;
                qh5Var3.r = canDrawOverlays2;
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
                b2.width = bm.M(100.0f);
                b2.height = bm.M(150.0f);
                windowManager.addView(f0.b, b2);
                WindowManager.LayoutParams b3 = b(context);
                qh5 qh5Var4 = f0;
                qh5Var4.s = b3;
                windowManager.addView(qh5Var4.a, b3);
                WindowManager.LayoutParams b4 = b(context);
                b4.gravity = 81;
                b4.width = bm.M(100.0f);
                b4.height = bm.M(150.0f);
                windowManager.addView(f0.d, b4);
                f0.b.setVisibility(8);
                f0.a.setScaleX(0.5f);
                f0.a.setScaleY(0.5f);
                f0.a.setAlpha(0.0f);
                f0.a.animate().alpha(0.7f).scaleY(1.0f).scaleX(1.0f).setDuration(350L).setInterpolator(new OvershootInterpolator()).start();
                xw7.f(f0.h).a(f0, xw7.x2);
                xw7.e().a(f0, xw7.W4);
                xw7.e().a(f0, xw7.E2);
                ai5.e();
            }
        }
        qh5 qh5Var5 = f0;
        if (qh5Var5 != null) {
            sd0 sd0Var = qh5Var5.w;
            if (sd0Var.getTag() == null) {
                sd0Var.animate().setListener(null).cancel();
                if (sd0Var.getVisibility() != 0) {
                    sd0Var.setVisibility(0);
                    sd0Var.setAlpha(0.0f);
                    sd0Var.setScaleX(0.5f);
                    sd0Var.setScaleY(0.5f);
                }
                sd0Var.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
                sd0Var.setTag(1);
            }
        }
    }

    public final void a() {
        boolean z = this.Z || this.y;
        if (this.a0 != z) {
            this.a0 = z;
            oh5 oh5Var = this.a;
            if (z) {
                oh5Var.animate().alpha(1.0f).start();
            } else {
                oh5Var.animate().alpha(0.7f).start();
            }
            this.W.setPressedState(z);
        }
    }

    @Override // tw7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == xw7.x2 || i == xw7.W4) {
            h(true);
        } else if (i == xw7.E2) {
            k(a.b);
        }
    }

    public final void e() {
        xw7.f(this.h).n(this, xw7.x2);
        xw7.e().n(this, xw7.W4);
        xw7.e().n(this, xw7.G2);
        xw7.e().n(this, xw7.E2);
    }

    public final void f(boolean z) {
        if (z != this.y) {
            this.y = z;
            j91 j91Var = this.e;
            j91Var.animate().setListener(null).cancel();
            boolean z2 = this.y;
            th5 th5Var = this.f;
            if (z2) {
                if (j91Var.getVisibility() != 0) {
                    j91Var.setVisibility(0);
                    j91Var.setAlpha(0.0f);
                    th5Var.setScaleX(0.7f);
                    th5Var.setScaleY(0.7f);
                }
                j91Var.getViewTreeObserver().addOnPreDrawListener(new jb(this, (byte) 4));
                j91Var.animate().alpha(1.0f).setDuration(150L).start();
                th5Var.animate().scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
            } else {
                th5Var.animate().scaleX(0.7f).scaleY(0.7f).setDuration(150L).start();
                j91Var.animate().alpha(0.0f).setDuration(150L).setListener(new lh5(this, (byte) 1)).start();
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
                this.b0.addListener(new lh5(this, b));
                this.b0.setDuration(150L);
                this.b0.start();
                return;
            }
            kd kdVar = this.b;
            if (kdVar.getVisibility() != 0) {
                kdVar.setVisibility(0);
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
        sd0 sd0Var = this.w;
        rd0 rd0Var = sd0Var.a;
        if (rd0Var.f != null) {
            rd0Var.g = true;
            return;
        }
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        ze2 ze2Var = sharedInstance != null ? sharedInstance.groupCall : null;
        int i = 0;
        int i2 = this.h;
        if (ze2Var == null) {
            while (i < 3) {
                sd0Var.b(i, i2, null);
                i++;
            }
            sd0Var.a(z);
            return;
        }
        ArrayList arrayList = ze2Var.e;
        long selfId = sharedInstance.getSelfId();
        int size = arrayList.size();
        int i3 = 0;
        while (i < 2) {
            if (i3 < size) {
                TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) arrayList.get(i3);
                if (fc7.F1(groupCallParticipant.peer) != selfId && SystemClock.uptimeMillis() - groupCallParticipant.lastSpeakTime <= 500) {
                    sd0Var.b(i, i2, groupCallParticipant);
                }
                i3++;
            } else {
                sd0Var.b(i, i2, null);
            }
            i++;
            i3++;
        }
        sd0Var.b(2, i2, null);
        sd0Var.a(z);
    }

    public final void i() {
        float max = Math.max(this.s.x, -bm.M(36.0f));
        int i = bm.q.x;
        oh5 oh5Var = this.a;
        float min = Math.min(max, bm.M(36.0f) + (i - oh5Var.getMeasuredWidth()));
        sd0 sd0Var = this.w;
        if (min < 0.0f) {
            sd0Var.setTranslationX(Math.abs(min) / 3.0f);
        } else if (min > i - oh5Var.getMeasuredWidth()) {
            sd0Var.setTranslationX((-Math.abs(min - (i - oh5Var.getMeasuredWidth()))) / 3.0f);
        } else {
            sd0Var.setTranslationX(0.0f);
        }
    }

    public final void j() {
        float f = this.P - this.S;
        kd kdVar = this.b;
        float measuredWidth = (kdVar.getMeasuredWidth() / 2.0f) + f;
        oh5 oh5Var = this.a;
        float measuredHeight = (((kdVar.getMeasuredHeight() / 2.0f) + (this.O - this.T)) - (oh5Var.getMeasuredHeight() / 2.0f)) - bm.M(25.0f);
        WindowManager.LayoutParams layoutParams = this.s;
        float f2 = this.Q;
        float f3 = this.d0;
        float f4 = 1.0f - f3;
        layoutParams.x = (int) (((measuredWidth - (oh5Var.getMeasuredWidth() / 2.0f)) * f3) + (f2 * f4));
        layoutParams.y = (int) ((measuredHeight * f3) + (f4 * this.R));
        i();
        if (oh5Var.getParent() != null) {
            this.n.updateViewLayout(oh5Var, this.s);
        }
    }
}

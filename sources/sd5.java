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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class sd5 implements jr7 {
    public static sd5 f0 = null;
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
    public final od5 U;
    public final od5 V;
    public final yd5 W;
    public final u69 X;
    public boolean Y;
    public boolean Z;
    public final qd5 a;
    public boolean a0;
    public final yc b;
    public AnimatorSet b0;
    public final m81 c;
    public final FrameLayout d;
    public final l81 e;
    public ValueAnimator e0;
    public final wd5 f;
    public final int h;
    public WindowManager n;
    public boolean r;
    public WindowManager.LayoutParams s;
    public final tc0 w;
    public final r69 x;
    public boolean y;
    public float G = 0.0f;
    public final int[] I = new int[2];
    public final float[] J = new float[2];
    public float M = -1.0f;
    public float N = -1.0f;
    public boolean c0 = false;
    public float d0 = 0.0f;

    public sd5(final Context context, int i) {
        final byte b = 2;
        final byte b2 = 0;
        this.U = new od5(this, b2);
        final byte b3 = 1;
        this.V = new od5(this, b3);
        this.h = i;
        qd5 qd5Var = new qd5(this, context, ViewConfiguration.get(context).getScaledTouchSlop());
        this.a = qd5Var;
        qd5Var.setAlpha(0.7f);
        yd5 yd5Var = new yd5(context, i);
        this.W = yd5Var;
        qd5Var.addView(yd5Var, uxe.e(-1, -1, 17));
        tc0 tc0Var = new tc0(context, true);
        this.w = tc0Var;
        tc0Var.setStyle(5);
        tc0Var.setCentered(true);
        tc0Var.setVisibility(8);
        tc0Var.setDelegate(new kc5(this, (byte) 3));
        h(false);
        qd5Var.addView(tc0Var, uxe.e(nr7.s1, 36, 49));
        yc ycVar = new yc((byte) 24, context, (Object) this);
        this.b = ycVar;
        m81 m81Var = new m81(this, context);
        this.c = m81Var;
        ycVar.addView(m81Var);
        FrameLayout frameLayout = new FrameLayout(context);
        this.d = frameLayout;
        u69 u69Var = new u69(context);
        this.X = u69Var;
        u69Var.setScaleType(ImageView.ScaleType.CENTER);
        r69 r69Var = new r69(R.raw.group_pip_delete_icon, gl.M(40.0f), gl.M(40.0f), true, null);
        this.x = r69Var;
        r69Var.h = true;
        u69Var.setAnimation(r69Var);
        u69Var.setColorFilter(-1);
        frameLayout.addView(u69Var, uxe.d(40, 40.0f, 17, 0.0f, 0.0f, 0.0f, 25.0f));
        l81 l81Var = new l81(this, context, b);
        this.e = l81Var;
        l81Var.setOnClickListener(new ri3(this, (byte) 29));
        l81Var.setClipChildren(false);
        final wd5 wd5Var = new wd5(context);
        wd5Var.f = new RectF();
        Paint paint = new Paint(1);
        wd5Var.h = paint;
        wd5Var.x = true;
        wd5Var.setOrientation(1);
        wd5Var.y = i;
        paint.setAlpha(nr7.J3);
        vd5 vd5Var = new vd5(context);
        vd5Var.setPadding(gl.M(8.0f), gl.M(8.0f), gl.M(8.0f), gl.M(8.0f));
        ne0 ne0Var = new ne0(context);
        wd5Var.e = ne0Var;
        ne0Var.setRoundRadius(gl.M(22.0f));
        vd5Var.addView(ne0Var, uxe.c(44.0f, 44));
        int M = gl.M(6.0f);
        int o = yn2.o(-1, 76);
        vd5Var.setBackground(ctb.i0(M, M, M, M, 0, o, o));
        vd5Var.setOnClickListener(new td5(wd5Var, b2));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        TextView textView = new TextView(context);
        wd5Var.a = textView;
        textView.setTextColor(-1);
        textView.setTextSize(15.0f);
        textView.setMaxLines(2);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setTypeface(gl.o());
        TextView m = yo8.m(linearLayout, textView, uxe.o(-1, -2), context);
        wd5Var.b = m;
        m.setTextSize(12.0f);
        m.setTextColor(yn2.o(-1, nr7.i2));
        linearLayout.addView(m, uxe.o(-1, -2));
        vd5Var.addView(linearLayout, uxe.d(-1, -2.0f, 16, 55.0f, 0.0f, 0.0f, 0.0f));
        wd5Var.addView(vd5Var, uxe.t(-1, -2, 0, 10, 10, 10, 10));
        qrc qrcVar = new qrc(context, 44.0f);
        wd5Var.c = qrcVar;
        qrcVar.setTextSize(12);
        qrcVar.setOnClickListener(new View.OnClickListener() { // from class: ud5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b2;
                Context context2 = context;
                wd5 wd5Var2 = wd5Var;
                switch (b4) {
                    case 0:
                        if (VoIPService.getSharedInstance() != null) {
                            VoIPService.getSharedInstance().toggleSpeakerphoneOrShowRouteSheet(wd5Var2.getContext(), Settings.canDrawOverlays(context2));
                            break;
                        }
                        break;
                    case 1:
                        if (VoIPService.getSharedInstance() != null) {
                            if (!VoIPService.getSharedInstance().mutedByAdmin()) {
                                VoIPService.getSharedInstance().setMicMute(!VoIPService.getSharedInstance().isMicMute(), false, true);
                                break;
                            } else {
                                TextView[] textViewArr = wd5Var2.d.h;
                                gl.A3(textViewArr[0]);
                                gl.A3(textViewArr[1]);
                                try {
                                    Vibrator vibrator = (Vibrator) context2.getSystemService("vibrator");
                                    if (vibrator != null) {
                                        vibrator.vibrate(200L);
                                        break;
                                    }
                                } catch (Exception e) {
                                    ae4.g(e, true);
                                    return;
                                }
                            }
                        }
                        break;
                    default:
                        jc5.g1(wd5Var2.getContext(), new lg1(context2, (byte) 3), Settings.canDrawOverlays(context2), false);
                        break;
                }
            }
        });
        qrcVar.setCheckable(true);
        qrcVar.a(yn2.o(-1, 38), yn2.o(-1, 76));
        qrc qrcVar2 = new qrc(context, 44.0f);
        wd5Var.d = qrcVar2;
        qrcVar2.setTextSize(12);
        qrcVar2.setOnClickListener(new View.OnClickListener() { // from class: ud5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b3;
                Context context2 = context;
                wd5 wd5Var2 = wd5Var;
                switch (b4) {
                    case 0:
                        if (VoIPService.getSharedInstance() != null) {
                            VoIPService.getSharedInstance().toggleSpeakerphoneOrShowRouteSheet(wd5Var2.getContext(), Settings.canDrawOverlays(context2));
                            break;
                        }
                        break;
                    case 1:
                        if (VoIPService.getSharedInstance() != null) {
                            if (!VoIPService.getSharedInstance().mutedByAdmin()) {
                                VoIPService.getSharedInstance().setMicMute(!VoIPService.getSharedInstance().isMicMute(), false, true);
                                break;
                            } else {
                                TextView[] textViewArr = wd5Var2.d.h;
                                gl.A3(textViewArr[0]);
                                gl.A3(textViewArr[1]);
                                try {
                                    Vibrator vibrator = (Vibrator) context2.getSystemService("vibrator");
                                    if (vibrator != null) {
                                        vibrator.vibrate(200L);
                                        break;
                                    }
                                } catch (Exception e) {
                                    ae4.g(e, true);
                                    return;
                                }
                            }
                        }
                        break;
                    default:
                        jc5.g1(wd5Var2.getContext(), new lg1(context2, (byte) 3), Settings.canDrawOverlays(context2), false);
                        break;
                }
            }
        });
        qrc qrcVar3 = new qrc(context, 44.0f);
        qrcVar3.setTextSize(12);
        qrcVar3.c(R.drawable.calls_decline, -1, -3257782, 0.3f, false, ve6.M0(2131743008, null), false, false);
        qrcVar3.setOnClickListener(new View.OnClickListener() { // from class: ud5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b;
                Context context2 = context;
                wd5 wd5Var2 = wd5Var;
                switch (b4) {
                    case 0:
                        if (VoIPService.getSharedInstance() != null) {
                            VoIPService.getSharedInstance().toggleSpeakerphoneOrShowRouteSheet(wd5Var2.getContext(), Settings.canDrawOverlays(context2));
                            break;
                        }
                        break;
                    case 1:
                        if (VoIPService.getSharedInstance() != null) {
                            if (!VoIPService.getSharedInstance().mutedByAdmin()) {
                                VoIPService.getSharedInstance().setMicMute(!VoIPService.getSharedInstance().isMicMute(), false, true);
                                break;
                            } else {
                                TextView[] textViewArr = wd5Var2.d.h;
                                gl.A3(textViewArr[0]);
                                gl.A3(textViewArr[1]);
                                try {
                                    Vibrator vibrator = (Vibrator) context2.getSystemService("vibrator");
                                    if (vibrator != null) {
                                        vibrator.vibrate(200L);
                                        break;
                                    }
                                } catch (Exception e) {
                                    ae4.g(e, true);
                                    return;
                                }
                            }
                        }
                        break;
                    default:
                        jc5.g1(wd5Var2.getContext(), new lg1(context2, (byte) 3), Settings.canDrawOverlays(context2), false);
                        break;
                }
            }
        });
        ooc oocVar = new ooc(context);
        oocVar.setChildSize(68);
        oocVar.setUseStartPadding(false);
        oocVar.addView(qrcVar, uxe.c(63.0f, 68));
        oocVar.addView(qrcVar2, uxe.c(63.0f, 68));
        oocVar.addView(qrcVar3, uxe.c(63.0f, 68));
        wd5Var.setWillNotDraw(false);
        wd5Var.addView(oocVar, uxe.t(-1, -2, 0, 6, 0, 6, 0));
        this.f = wd5Var;
        l81Var.addView(wd5Var, uxe.c(-2.0f, -2));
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
        sd5 sd5Var = f0;
        if (sd5Var != null) {
            sd5Var.f(false);
            sd5 sd5Var2 = f0;
            WindowManager windowManager = sd5Var2.n;
            qd5 qd5Var = sd5Var2.a;
            qd5Var.animate().scaleX(0.5f).scaleY(0.5f).alpha(0.0f).setListener(new md5(qd5Var, sd5Var2.b, sd5Var2.d, windowManager, sd5Var2.e)).start();
            f0.e();
            f0 = null;
            de5.e();
            nr7.e().k(nr7.E2, new Object[0]);
        }
    }

    public static boolean d() {
        VoIPService sharedInstance;
        if (cw9.e() || f0 != null) {
            return true;
        }
        if (!a.G || (sharedInstance = VoIPService.getSharedInstance()) == null || sharedInstance.groupCall == null || sharedInstance.isHangingUp() || g0) {
            return false;
        }
        return a.y || !jc5.p5;
    }

    public static void k(Context context) {
        sd5 sd5Var;
        de5 de5Var;
        de5.f();
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        boolean z = (sharedInstance == null || sharedInstance.groupCall == null || sharedInstance.isHangingUp()) ? false : true;
        Context context2 = a.b;
        Typeface typeface = gl.a;
        boolean canDrawOverlays = Settings.canDrawOverlays(context2);
        Activity X = gl.X(context);
        boolean z2 = !cw9.e() && (!canDrawOverlays ? !z || g0 || X == null || a.y || jc5.p5 || gl.G1(X) || !((de5Var = de5.e) == null || de5Var.b == null) : !z || g0 || (!a.y && jc5.p5));
        if (z2 && (sd5Var = f0) != null && sd5Var.r != canDrawOverlays) {
            c();
        }
        if (!z2) {
            sd5 sd5Var2 = f0;
            if (sd5Var2 != null && !sd5Var2.r) {
                sd5Var2.a.setVisibility(8);
            }
            c();
            return;
        }
        int account = sharedInstance.getAccount();
        if (f0 == null) {
            boolean canDrawOverlays2 = Settings.canDrawOverlays(a.b);
            Activity X2 = gl.X(context);
            if (canDrawOverlays2 || X2 != null) {
                sd5 sd5Var3 = new sd5(context, account);
                f0 = sd5Var3;
                sd5Var3.r = canDrawOverlays2;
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
                sd5 sd5Var4 = f0;
                sd5Var4.s = b3;
                windowManager.addView(sd5Var4.a, b3);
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
                nr7.f(f0.h).a(f0, nr7.v2);
                nr7.e().a(f0, nr7.R4);
                nr7.e().a(f0, nr7.C2);
                de5.e();
            }
        }
        sd5 sd5Var5 = f0;
        if (sd5Var5 != null) {
            tc0 tc0Var = sd5Var5.w;
            if (tc0Var.getTag() == null) {
                tc0Var.animate().setListener(null).cancel();
                if (tc0Var.getVisibility() != 0) {
                    tc0Var.setVisibility(0);
                    tc0Var.setAlpha(0.0f);
                    tc0Var.setScaleX(0.5f);
                    tc0Var.setScaleY(0.5f);
                }
                tc0Var.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
                tc0Var.setTag(1);
            }
        }
    }

    public final void a() {
        boolean z = this.Z || this.y;
        if (this.a0 != z) {
            this.a0 = z;
            qd5 qd5Var = this.a;
            if (z) {
                qd5Var.animate().alpha(1.0f).start();
            } else {
                qd5Var.animate().alpha(0.7f).start();
            }
            this.W.setPressedState(z);
        }
    }

    @Override // jr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == nr7.v2 || i == nr7.R4) {
            h(true);
        } else if (i == nr7.C2) {
            k(a.b);
        }
    }

    public final void e() {
        nr7.f(this.h).n(this, nr7.v2);
        nr7.e().n(this, nr7.R4);
        nr7.e().n(this, nr7.E2);
        nr7.e().n(this, nr7.C2);
    }

    public final void f(boolean z) {
        if (z != this.y) {
            this.y = z;
            l81 l81Var = this.e;
            l81Var.animate().setListener(null).cancel();
            boolean z2 = this.y;
            wd5 wd5Var = this.f;
            if (z2) {
                if (l81Var.getVisibility() != 0) {
                    l81Var.setVisibility(0);
                    l81Var.setAlpha(0.0f);
                    wd5Var.setScaleX(0.7f);
                    wd5Var.setScaleY(0.7f);
                }
                l81Var.getViewTreeObserver().addOnPreDrawListener(new fb(this, (byte) 4));
                l81Var.animate().alpha(1.0f).setDuration(150L).start();
                wd5Var.animate().scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
            } else {
                wd5Var.animate().scaleX(0.7f).scaleY(0.7f).setDuration(150L).start();
                l81Var.animate().alpha(0.0f).setDuration(150L).setListener(new nd5(this, (byte) 1)).start();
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
            m81 m81Var = this.c;
            if (!z) {
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.b0 = animatorSet2;
                animatorSet2.playTogether(ObjectAnimator.ofFloat(m81Var, (Property<m81, Float>) View.ALPHA, m81Var.getAlpha(), 0.0f), ObjectAnimator.ofFloat(m81Var, (Property<m81, Float>) View.SCALE_X, m81Var.getScaleX(), 0.5f), ObjectAnimator.ofFloat(m81Var, (Property<m81, Float>) View.SCALE_Y, m81Var.getScaleY(), 0.5f));
                this.b0.addListener(new nd5(this, b));
                this.b0.setDuration(150L);
                this.b0.start();
                return;
            }
            yc ycVar = this.b;
            if (ycVar.getVisibility() != 0) {
                ycVar.setVisibility(0);
                m81Var.setAlpha(0.0f);
                m81Var.setScaleX(0.5f);
                m81Var.setScaleY(0.5f);
                this.x.H(0);
            }
            AnimatorSet animatorSet3 = new AnimatorSet();
            this.b0 = animatorSet3;
            animatorSet3.playTogether(ObjectAnimator.ofFloat(m81Var, (Property<m81, Float>) View.ALPHA, m81Var.getAlpha(), 1.0f), ObjectAnimator.ofFloat(m81Var, (Property<m81, Float>) View.SCALE_X, m81Var.getScaleX(), 1.0f), ObjectAnimator.ofFloat(m81Var, (Property<m81, Float>) View.SCALE_Y, m81Var.getScaleY(), 1.0f));
            this.b0.setDuration(150L).start();
        }
    }

    public final void h(boolean z) {
        tc0 tc0Var = this.w;
        sc0 sc0Var = tc0Var.a;
        if (sc0Var.f != null) {
            sc0Var.g = true;
            return;
        }
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        yd2 yd2Var = sharedInstance != null ? sharedInstance.groupCall : null;
        int i = 0;
        int i2 = this.h;
        if (yd2Var == null) {
            while (i < 3) {
                tc0Var.b(i, i2, null);
                i++;
            }
            tc0Var.a(z);
            return;
        }
        ArrayList arrayList = yd2Var.e;
        long selfId = sharedInstance.getSelfId();
        int size = arrayList.size();
        int i3 = 0;
        while (i < 2) {
            if (i3 < size) {
                TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) arrayList.get(i3);
                if (a87.B1(groupCallParticipant.peer) != selfId && SystemClock.uptimeMillis() - groupCallParticipant.lastSpeakTime <= 500) {
                    tc0Var.b(i, i2, groupCallParticipant);
                }
                i3++;
            } else {
                tc0Var.b(i, i2, null);
            }
            i++;
            i3++;
        }
        tc0Var.b(2, i2, null);
        tc0Var.a(z);
    }

    public final void i() {
        float max = Math.max(this.s.x, -gl.M(36.0f));
        int i = gl.q.x;
        qd5 qd5Var = this.a;
        float min = Math.min(max, gl.M(36.0f) + (i - qd5Var.getMeasuredWidth()));
        tc0 tc0Var = this.w;
        if (min < 0.0f) {
            tc0Var.setTranslationX(Math.abs(min) / 3.0f);
        } else if (min > i - qd5Var.getMeasuredWidth()) {
            tc0Var.setTranslationX((-Math.abs(min - (i - qd5Var.getMeasuredWidth()))) / 3.0f);
        } else {
            tc0Var.setTranslationX(0.0f);
        }
    }

    public final void j() {
        float f = this.P - this.S;
        yc ycVar = this.b;
        float measuredWidth = (ycVar.getMeasuredWidth() / 2.0f) + f;
        qd5 qd5Var = this.a;
        float measuredHeight = (((ycVar.getMeasuredHeight() / 2.0f) + (this.O - this.T)) - (qd5Var.getMeasuredHeight() / 2.0f)) - gl.M(25.0f);
        WindowManager.LayoutParams layoutParams = this.s;
        float f2 = this.Q;
        float f3 = this.d0;
        float f4 = 1.0f - f3;
        layoutParams.x = (int) (((measuredWidth - (qd5Var.getMeasuredWidth() / 2.0f)) * f3) + (f2 * f4));
        layoutParams.y = (int) ((measuredHeight * f3) + (f4 * this.R));
        i();
        if (qd5Var.getParent() != null) {
            this.n.updateViewLayout(qd5Var, this.s);
        }
    }
}

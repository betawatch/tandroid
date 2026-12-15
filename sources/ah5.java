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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class ah5 implements kv7 {
    public static ah5 f0 = null;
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
    public final wg5 U;
    public final wg5 V;
    public final fh5 W;
    public final db9 X;
    public boolean Y;
    public boolean Z;
    public final yg5 a;
    public boolean a0;
    public final kd b;
    public AnimatorSet b0;
    public final n91 c;
    public final FrameLayout d;
    public final m91 e;
    public ValueAnimator e0;
    public final dh5 f;
    public final int h;
    public WindowManager n;
    public boolean r;
    public WindowManager.LayoutParams s;
    public final sd0 w;
    public final ab9 x;
    public boolean y;
    public float G = 0.0f;
    public final int[] I = new int[2];
    public final float[] J = new float[2];
    public float M = -1.0f;
    public float N = -1.0f;
    public boolean c0 = false;
    public float d0 = 0.0f;

    public ah5(final Context context, int i) {
        final byte b = 2;
        final byte b2 = 0;
        this.U = new wg5(this, b2);
        final byte b3 = 1;
        this.V = new wg5(this, b3);
        this.h = i;
        yg5 yg5Var = new yg5(this, context, ViewConfiguration.get(context).getScaledTouchSlop());
        this.a = yg5Var;
        yg5Var.setAlpha(0.7f);
        fh5 fh5Var = new fh5(context, i);
        this.W = fh5Var;
        yg5Var.addView(fh5Var, x2f.e(-1, -1, 17));
        sd0 sd0Var = new sd0(context, true);
        this.w = sd0Var;
        sd0Var.setStyle(5);
        sd0Var.setCentered(true);
        sd0Var.setVisibility(8);
        sd0Var.setDelegate(new ub5(this, (byte) 7));
        h(false);
        yg5Var.addView(sd0Var, x2f.e(ov7.s1, 36, 49));
        kd kdVar = new kd((byte) 25, context, (Object) this);
        this.b = kdVar;
        n91 n91Var = new n91(this, context);
        this.c = n91Var;
        kdVar.addView(n91Var);
        FrameLayout frameLayout = new FrameLayout(context);
        this.d = frameLayout;
        db9 db9Var = new db9(context);
        this.X = db9Var;
        db9Var.setScaleType(ImageView.ScaleType.CENTER);
        ab9 ab9Var = new ab9(R.raw.group_pip_delete_icon, bm.M(40.0f), bm.M(40.0f), true, null);
        this.x = ab9Var;
        ab9Var.h = true;
        db9Var.setAnimation(ab9Var);
        db9Var.setColorFilter(-1);
        frameLayout.addView(db9Var, x2f.d(40, 40.0f, 17, 0.0f, 0.0f, 0.0f, 25.0f));
        m91 m91Var = new m91(this, context, b);
        this.e = m91Var;
        m91Var.setOnClickListener(new og5(this, b3));
        m91Var.setClipChildren(false);
        final dh5 dh5Var = new dh5(context);
        dh5Var.f = new RectF();
        Paint paint = new Paint(1);
        dh5Var.h = paint;
        dh5Var.x = true;
        dh5Var.setOrientation(1);
        dh5Var.y = i;
        paint.setAlpha(ov7.J3);
        ch5 ch5Var = new ch5(context);
        ch5Var.setPadding(bm.M(8.0f), bm.M(8.0f), bm.M(8.0f), bm.M(8.0f));
        mf0 mf0Var = new mf0(context);
        dh5Var.e = mf0Var;
        mf0Var.setRoundRadius(bm.M(22.0f));
        ch5Var.addView(mf0Var, x2f.c(44.0f, 44));
        int M = bm.M(6.0f);
        int o = hp2.o(-1, 76);
        ch5Var.setBackground(vxb.g0(M, M, M, M, 0, o, o));
        ch5Var.setOnClickListener(new og5(dh5Var, b));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        TextView textView = new TextView(context);
        dh5Var.a = textView;
        textView.setTextColor(-1);
        textView.setTextSize(15.0f);
        textView.setMaxLines(2);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setTypeface(bm.o());
        TextView m = zs8.m(linearLayout, textView, x2f.o(-1, -2), context);
        dh5Var.b = m;
        m.setTextSize(12.0f);
        m.setTextColor(hp2.o(-1, ov7.i2));
        linearLayout.addView(m, x2f.o(-1, -2));
        ch5Var.addView(linearLayout, x2f.d(-1, -2.0f, 16, 55.0f, 0.0f, 0.0f, 0.0f));
        dh5Var.addView(ch5Var, x2f.t(-1, -2, 0, 10, 10, 10, 10));
        lwc lwcVar = new lwc(context, 44.0f);
        dh5Var.c = lwcVar;
        lwcVar.setTextSize(12);
        lwcVar.setOnClickListener(new View.OnClickListener() { // from class: bh5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b2;
                Context context2 = context;
                dh5 dh5Var2 = dh5Var;
                switch (b4) {
                    case 0:
                        if (VoIPService.getSharedInstance() != null) {
                            VoIPService.getSharedInstance().toggleSpeakerphoneOrShowRouteSheet(dh5Var2.getContext(), Settings.canDrawOverlays(context2));
                            break;
                        }
                        break;
                    case 1:
                        if (VoIPService.getSharedInstance() != null) {
                            if (!VoIPService.getSharedInstance().mutedByAdmin()) {
                                VoIPService.getSharedInstance().setMicMute(!VoIPService.getSharedInstance().isMicMute(), false, true);
                                break;
                            } else {
                                TextView[] textViewArr = dh5Var2.d.h;
                                bm.C3(textViewArr[0]);
                                bm.C3(textViewArr[1]);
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
                        sf5.g1(dh5Var2.getContext(), new jh1(context2, (byte) 3), Settings.canDrawOverlays(context2), false);
                        break;
                }
            }
        });
        lwcVar.setCheckable(true);
        lwcVar.a(hp2.o(-1, 38), hp2.o(-1, 76));
        lwc lwcVar2 = new lwc(context, 44.0f);
        dh5Var.d = lwcVar2;
        lwcVar2.setTextSize(12);
        lwcVar2.setOnClickListener(new View.OnClickListener() { // from class: bh5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b3;
                Context context2 = context;
                dh5 dh5Var2 = dh5Var;
                switch (b4) {
                    case 0:
                        if (VoIPService.getSharedInstance() != null) {
                            VoIPService.getSharedInstance().toggleSpeakerphoneOrShowRouteSheet(dh5Var2.getContext(), Settings.canDrawOverlays(context2));
                            break;
                        }
                        break;
                    case 1:
                        if (VoIPService.getSharedInstance() != null) {
                            if (!VoIPService.getSharedInstance().mutedByAdmin()) {
                                VoIPService.getSharedInstance().setMicMute(!VoIPService.getSharedInstance().isMicMute(), false, true);
                                break;
                            } else {
                                TextView[] textViewArr = dh5Var2.d.h;
                                bm.C3(textViewArr[0]);
                                bm.C3(textViewArr[1]);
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
                        sf5.g1(dh5Var2.getContext(), new jh1(context2, (byte) 3), Settings.canDrawOverlays(context2), false);
                        break;
                }
            }
        });
        lwc lwcVar3 = new lwc(context, 44.0f);
        lwcVar3.setTextSize(12);
        lwcVar3.c(R.drawable.calls_decline, -1, -3257782, 0.3f, false, fi6.M0(2131742918, null), false, false);
        lwcVar3.setOnClickListener(new View.OnClickListener() { // from class: bh5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b;
                Context context2 = context;
                dh5 dh5Var2 = dh5Var;
                switch (b4) {
                    case 0:
                        if (VoIPService.getSharedInstance() != null) {
                            VoIPService.getSharedInstance().toggleSpeakerphoneOrShowRouteSheet(dh5Var2.getContext(), Settings.canDrawOverlays(context2));
                            break;
                        }
                        break;
                    case 1:
                        if (VoIPService.getSharedInstance() != null) {
                            if (!VoIPService.getSharedInstance().mutedByAdmin()) {
                                VoIPService.getSharedInstance().setMicMute(!VoIPService.getSharedInstance().isMicMute(), false, true);
                                break;
                            } else {
                                TextView[] textViewArr = dh5Var2.d.h;
                                bm.C3(textViewArr[0]);
                                bm.C3(textViewArr[1]);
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
                        sf5.g1(dh5Var2.getContext(), new jh1(context2, (byte) 3), Settings.canDrawOverlays(context2), false);
                        break;
                }
            }
        });
        ltc ltcVar = new ltc(context);
        ltcVar.setChildSize(68);
        ltcVar.setUseStartPadding(false);
        ltcVar.addView(lwcVar, x2f.c(63.0f, 68));
        ltcVar.addView(lwcVar2, x2f.c(63.0f, 68));
        ltcVar.addView(lwcVar3, x2f.c(63.0f, 68));
        dh5Var.setWillNotDraw(false);
        dh5Var.addView(ltcVar, x2f.t(-1, -2, 0, 6, 0, 6, 0));
        this.f = dh5Var;
        m91Var.addView(dh5Var, x2f.c(-2.0f, -2));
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
        ah5 ah5Var = f0;
        if (ah5Var != null) {
            ah5Var.f(false);
            ah5 ah5Var2 = f0;
            WindowManager windowManager = ah5Var2.n;
            yg5 yg5Var = ah5Var2.a;
            yg5Var.animate().scaleX(0.5f).scaleY(0.5f).alpha(0.0f).setListener(new ug5(yg5Var, ah5Var2.b, ah5Var2.d, windowManager, ah5Var2.e)).start();
            f0.e();
            f0 = null;
            kh5.c();
            ov7.e().k(ov7.G2, new Object[0]);
        }
    }

    public static boolean d() {
        VoIPService sharedInstance;
        if (d0a.c() || f0 != null) {
            return true;
        }
        if (!a.G || (sharedInstance = VoIPService.getSharedInstance()) == null || sharedInstance.groupCall == null || sharedInstance.isHangingUp() || g0) {
            return false;
        }
        return a.y || !sf5.p5;
    }

    public static void k(Context context) {
        ah5 ah5Var;
        kh5 kh5Var;
        kh5.d();
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        boolean z = (sharedInstance == null || sharedInstance.groupCall == null || sharedInstance.isHangingUp()) ? false : true;
        Context context2 = a.b;
        Typeface typeface = bm.a;
        boolean canDrawOverlays = Settings.canDrawOverlays(context2);
        Activity X = bm.X(context);
        boolean z2 = !d0a.c() && (!canDrawOverlays ? !z || g0 || X == null || a.y || sf5.p5 || bm.I1(X) || !((kh5Var = kh5.e) == null || kh5Var.b == null) : !z || g0 || (!a.y && sf5.p5));
        if (z2 && (ah5Var = f0) != null && ah5Var.r != canDrawOverlays) {
            c();
        }
        if (!z2) {
            ah5 ah5Var2 = f0;
            if (ah5Var2 != null && !ah5Var2.r) {
                ah5Var2.a.setVisibility(8);
            }
            c();
            return;
        }
        int account = sharedInstance.getAccount();
        if (f0 == null) {
            boolean canDrawOverlays2 = Settings.canDrawOverlays(a.b);
            Activity X2 = bm.X(context);
            if (canDrawOverlays2 || X2 != null) {
                ah5 ah5Var3 = new ah5(context, account);
                f0 = ah5Var3;
                ah5Var3.r = canDrawOverlays2;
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
                ah5 ah5Var4 = f0;
                ah5Var4.s = b3;
                windowManager.addView(ah5Var4.a, b3);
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
                ov7.f(f0.h).a(f0, ov7.x2);
                ov7.e().a(f0, ov7.T4);
                ov7.e().a(f0, ov7.E2);
                kh5.c();
            }
        }
        ah5 ah5Var5 = f0;
        if (ah5Var5 != null) {
            sd0 sd0Var = ah5Var5.w;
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
            yg5 yg5Var = this.a;
            if (z) {
                yg5Var.animate().alpha(1.0f).start();
            } else {
                yg5Var.animate().alpha(0.7f).start();
            }
            this.W.setPressedState(z);
        }
    }

    @Override // kv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ov7.x2 || i == ov7.T4) {
            h(true);
        } else if (i == ov7.E2) {
            k(a.b);
        }
    }

    public final void e() {
        ov7.f(this.h).n(this, ov7.x2);
        ov7.e().n(this, ov7.T4);
        ov7.e().n(this, ov7.G2);
        ov7.e().n(this, ov7.E2);
    }

    public final void f(boolean z) {
        if (z != this.y) {
            this.y = z;
            m91 m91Var = this.e;
            m91Var.animate().setListener(null).cancel();
            boolean z2 = this.y;
            dh5 dh5Var = this.f;
            if (z2) {
                if (m91Var.getVisibility() != 0) {
                    m91Var.setVisibility(0);
                    m91Var.setAlpha(0.0f);
                    dh5Var.setScaleX(0.7f);
                    dh5Var.setScaleY(0.7f);
                }
                m91Var.getViewTreeObserver().addOnPreDrawListener(new jb(this, (byte) 4));
                m91Var.animate().alpha(1.0f).setDuration(150L).start();
                dh5Var.animate().scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
            } else {
                dh5Var.animate().scaleX(0.7f).scaleY(0.7f).setDuration(150L).start();
                m91Var.animate().alpha(0.0f).setDuration(150L).setListener(new vg5(this, (byte) 1)).start();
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
            n91 n91Var = this.c;
            if (!z) {
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.b0 = animatorSet2;
                animatorSet2.playTogether(ObjectAnimator.ofFloat(n91Var, (Property<n91, Float>) View.ALPHA, n91Var.getAlpha(), 0.0f), ObjectAnimator.ofFloat(n91Var, (Property<n91, Float>) View.SCALE_X, n91Var.getScaleX(), 0.5f), ObjectAnimator.ofFloat(n91Var, (Property<n91, Float>) View.SCALE_Y, n91Var.getScaleY(), 0.5f));
                this.b0.addListener(new vg5(this, b));
                this.b0.setDuration(150L);
                this.b0.start();
                return;
            }
            kd kdVar = this.b;
            if (kdVar.getVisibility() != 0) {
                kdVar.setVisibility(0);
                n91Var.setAlpha(0.0f);
                n91Var.setScaleX(0.5f);
                n91Var.setScaleY(0.5f);
                this.x.I(0);
            }
            AnimatorSet animatorSet3 = new AnimatorSet();
            this.b0 = animatorSet3;
            animatorSet3.playTogether(ObjectAnimator.ofFloat(n91Var, (Property<n91, Float>) View.ALPHA, n91Var.getAlpha(), 1.0f), ObjectAnimator.ofFloat(n91Var, (Property<n91, Float>) View.SCALE_X, n91Var.getScaleX(), 1.0f), ObjectAnimator.ofFloat(n91Var, (Property<n91, Float>) View.SCALE_Y, n91Var.getScaleY(), 1.0f));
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
                if (xa7.C1(groupCallParticipant.peer) != selfId && SystemClock.uptimeMillis() - groupCallParticipant.lastSpeakTime <= 500) {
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
        yg5 yg5Var = this.a;
        float min = Math.min(max, bm.M(36.0f) + (i - yg5Var.getMeasuredWidth()));
        sd0 sd0Var = this.w;
        if (min < 0.0f) {
            sd0Var.setTranslationX(Math.abs(min) / 3.0f);
        } else if (min > i - yg5Var.getMeasuredWidth()) {
            sd0Var.setTranslationX((-Math.abs(min - (i - yg5Var.getMeasuredWidth()))) / 3.0f);
        } else {
            sd0Var.setTranslationX(0.0f);
        }
    }

    public final void j() {
        float f = this.P - this.S;
        kd kdVar = this.b;
        float measuredWidth = (kdVar.getMeasuredWidth() / 2.0f) + f;
        yg5 yg5Var = this.a;
        float measuredHeight = (((kdVar.getMeasuredHeight() / 2.0f) + (this.O - this.T)) - (yg5Var.getMeasuredHeight() / 2.0f)) - bm.M(25.0f);
        WindowManager.LayoutParams layoutParams = this.s;
        float f2 = this.Q;
        float f3 = this.d0;
        float f4 = 1.0f - f3;
        layoutParams.x = (int) (((measuredWidth - (yg5Var.getMeasuredWidth() / 2.0f)) * f3) + (f2 * f4));
        layoutParams.y = (int) ((measuredHeight * f3) + (f4 * this.R));
        i();
        if (yg5Var.getParent() != null) {
            this.n.updateViewLayout(yg5Var, this.s);
        }
    }
}

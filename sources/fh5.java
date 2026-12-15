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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class fh5 implements qv7 {
    public static fh5 f0 = null;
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
    public final bh5 U;
    public final bh5 V;
    public final kh5 W;
    public final jb9 X;
    public boolean Y;
    public boolean Z;
    public final dh5 a;
    public boolean a0;
    public final kd b;
    public AnimatorSet b0;
    public final n91 c;
    public final FrameLayout d;
    public final m91 e;
    public ValueAnimator e0;
    public final ih5 f;
    public final int h;
    public WindowManager n;
    public boolean r;
    public WindowManager.LayoutParams s;
    public final sd0 w;
    public final gb9 x;
    public boolean y;
    public float G = 0.0f;
    public final int[] I = new int[2];
    public final float[] J = new float[2];
    public float M = -1.0f;
    public float N = -1.0f;
    public boolean c0 = false;
    public float d0 = 0.0f;

    public fh5(final Context context, int i) {
        final byte b = 2;
        final byte b2 = 0;
        this.U = new bh5(this, b2);
        final byte b3 = 1;
        this.V = new bh5(this, b3);
        this.h = i;
        dh5 dh5Var = new dh5(this, context, ViewConfiguration.get(context).getScaledTouchSlop());
        this.a = dh5Var;
        dh5Var.setAlpha(0.7f);
        kh5 kh5Var = new kh5(context, i);
        this.W = kh5Var;
        dh5Var.addView(kh5Var, l3f.e(-1, -1, 17));
        sd0 sd0Var = new sd0(context, true);
        this.w = sd0Var;
        sd0Var.setStyle(5);
        sd0Var.setCentered(true);
        sd0Var.setVisibility(8);
        sd0Var.setDelegate(new ra5(this, (byte) 8));
        h(false);
        dh5Var.addView(sd0Var, l3f.e(uv7.s1, 36, 49));
        kd kdVar = new kd((byte) 25, context, (Object) this);
        this.b = kdVar;
        n91 n91Var = new n91(this, context);
        this.c = n91Var;
        kdVar.addView(n91Var);
        FrameLayout frameLayout = new FrameLayout(context);
        this.d = frameLayout;
        jb9 jb9Var = new jb9(context);
        this.X = jb9Var;
        jb9Var.setScaleType(ImageView.ScaleType.CENTER);
        gb9 gb9Var = new gb9(R.raw.group_pip_delete_icon, bm.M(40.0f), bm.M(40.0f), true, null);
        this.x = gb9Var;
        gb9Var.h = true;
        jb9Var.setAnimation(gb9Var);
        jb9Var.setColorFilter(-1);
        frameLayout.addView(jb9Var, l3f.d(40, 40.0f, 17, 0.0f, 0.0f, 0.0f, 25.0f));
        m91 m91Var = new m91(this, context, b);
        this.e = m91Var;
        m91Var.setOnClickListener(new tg5(this, b3));
        m91Var.setClipChildren(false);
        final ih5 ih5Var = new ih5(context);
        ih5Var.f = new RectF();
        Paint paint = new Paint(1);
        ih5Var.h = paint;
        ih5Var.x = true;
        ih5Var.setOrientation(1);
        ih5Var.y = i;
        paint.setAlpha(uv7.J3);
        hh5 hh5Var = new hh5(context);
        hh5Var.setPadding(bm.M(8.0f), bm.M(8.0f), bm.M(8.0f), bm.M(8.0f));
        mf0 mf0Var = new mf0(context);
        ih5Var.e = mf0Var;
        mf0Var.setRoundRadius(bm.M(22.0f));
        hh5Var.addView(mf0Var, l3f.c(44.0f, 44));
        int M = bm.M(6.0f);
        int o = hp2.o(-1, 76);
        hh5Var.setBackground(gyb.g0(M, M, M, M, 0, o, o));
        hh5Var.setOnClickListener(new tg5(ih5Var, b));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        TextView textView = new TextView(context);
        ih5Var.a = textView;
        textView.setTextColor(-1);
        textView.setTextSize(15.0f);
        textView.setMaxLines(2);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setTypeface(bm.o());
        TextView m = ft8.m(linearLayout, textView, l3f.o(-1, -2), context);
        ih5Var.b = m;
        m.setTextSize(12.0f);
        m.setTextColor(hp2.o(-1, uv7.i2));
        linearLayout.addView(m, l3f.o(-1, -2));
        hh5Var.addView(linearLayout, l3f.d(-1, -2.0f, 16, 55.0f, 0.0f, 0.0f, 0.0f));
        ih5Var.addView(hh5Var, l3f.t(-1, -2, 0, 10, 10, 10, 10));
        ywc ywcVar = new ywc(context, 44.0f);
        ih5Var.c = ywcVar;
        ywcVar.setTextSize(12);
        ywcVar.setOnClickListener(new View.OnClickListener() { // from class: gh5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b2;
                Context context2 = context;
                ih5 ih5Var2 = ih5Var;
                switch (b4) {
                    case 0:
                        if (VoIPService.getSharedInstance() != null) {
                            VoIPService.getSharedInstance().toggleSpeakerphoneOrShowRouteSheet(ih5Var2.getContext(), Settings.canDrawOverlays(context2));
                            break;
                        }
                        break;
                    case 1:
                        if (VoIPService.getSharedInstance() != null) {
                            if (!VoIPService.getSharedInstance().mutedByAdmin()) {
                                VoIPService.getSharedInstance().setMicMute(!VoIPService.getSharedInstance().isMicMute(), false, true);
                                break;
                            } else {
                                TextView[] textViewArr = ih5Var2.d.h;
                                bm.C3(textViewArr[0]);
                                bm.C3(textViewArr[1]);
                                try {
                                    Vibrator vibrator = (Vibrator) context2.getSystemService("vibrator");
                                    if (vibrator != null) {
                                        vibrator.vibrate(200L);
                                        break;
                                    }
                                } catch (Exception e) {
                                    cg4.g(e, true);
                                    return;
                                }
                            }
                        }
                        break;
                    default:
                        xf5.g1(ih5Var2.getContext(), new jh1(context2, (byte) 3), Settings.canDrawOverlays(context2), false);
                        break;
                }
            }
        });
        ywcVar.setCheckable(true);
        ywcVar.a(hp2.o(-1, 38), hp2.o(-1, 76));
        ywc ywcVar2 = new ywc(context, 44.0f);
        ih5Var.d = ywcVar2;
        ywcVar2.setTextSize(12);
        ywcVar2.setOnClickListener(new View.OnClickListener() { // from class: gh5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b3;
                Context context2 = context;
                ih5 ih5Var2 = ih5Var;
                switch (b4) {
                    case 0:
                        if (VoIPService.getSharedInstance() != null) {
                            VoIPService.getSharedInstance().toggleSpeakerphoneOrShowRouteSheet(ih5Var2.getContext(), Settings.canDrawOverlays(context2));
                            break;
                        }
                        break;
                    case 1:
                        if (VoIPService.getSharedInstance() != null) {
                            if (!VoIPService.getSharedInstance().mutedByAdmin()) {
                                VoIPService.getSharedInstance().setMicMute(!VoIPService.getSharedInstance().isMicMute(), false, true);
                                break;
                            } else {
                                TextView[] textViewArr = ih5Var2.d.h;
                                bm.C3(textViewArr[0]);
                                bm.C3(textViewArr[1]);
                                try {
                                    Vibrator vibrator = (Vibrator) context2.getSystemService("vibrator");
                                    if (vibrator != null) {
                                        vibrator.vibrate(200L);
                                        break;
                                    }
                                } catch (Exception e) {
                                    cg4.g(e, true);
                                    return;
                                }
                            }
                        }
                        break;
                    default:
                        xf5.g1(ih5Var2.getContext(), new jh1(context2, (byte) 3), Settings.canDrawOverlays(context2), false);
                        break;
                }
            }
        });
        ywc ywcVar3 = new ywc(context, 44.0f);
        ywcVar3.setTextSize(12);
        ywcVar3.c(R.drawable.calls_decline, -1, -3257782, 0.3f, false, ki6.M0(2131742918, null), false, false);
        ywcVar3.setOnClickListener(new View.OnClickListener() { // from class: gh5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b;
                Context context2 = context;
                ih5 ih5Var2 = ih5Var;
                switch (b4) {
                    case 0:
                        if (VoIPService.getSharedInstance() != null) {
                            VoIPService.getSharedInstance().toggleSpeakerphoneOrShowRouteSheet(ih5Var2.getContext(), Settings.canDrawOverlays(context2));
                            break;
                        }
                        break;
                    case 1:
                        if (VoIPService.getSharedInstance() != null) {
                            if (!VoIPService.getSharedInstance().mutedByAdmin()) {
                                VoIPService.getSharedInstance().setMicMute(!VoIPService.getSharedInstance().isMicMute(), false, true);
                                break;
                            } else {
                                TextView[] textViewArr = ih5Var2.d.h;
                                bm.C3(textViewArr[0]);
                                bm.C3(textViewArr[1]);
                                try {
                                    Vibrator vibrator = (Vibrator) context2.getSystemService("vibrator");
                                    if (vibrator != null) {
                                        vibrator.vibrate(200L);
                                        break;
                                    }
                                } catch (Exception e) {
                                    cg4.g(e, true);
                                    return;
                                }
                            }
                        }
                        break;
                    default:
                        xf5.g1(ih5Var2.getContext(), new jh1(context2, (byte) 3), Settings.canDrawOverlays(context2), false);
                        break;
                }
            }
        });
        xtc xtcVar = new xtc(context);
        xtcVar.setChildSize(68);
        xtcVar.setUseStartPadding(false);
        xtcVar.addView(ywcVar, l3f.c(63.0f, 68));
        xtcVar.addView(ywcVar2, l3f.c(63.0f, 68));
        xtcVar.addView(ywcVar3, l3f.c(63.0f, 68));
        ih5Var.setWillNotDraw(false);
        ih5Var.addView(xtcVar, l3f.t(-1, -2, 0, 6, 0, 6, 0));
        this.f = ih5Var;
        m91Var.addView(ih5Var, l3f.c(-2.0f, -2));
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
        fh5 fh5Var = f0;
        if (fh5Var != null) {
            fh5Var.f(false);
            fh5 fh5Var2 = f0;
            WindowManager windowManager = fh5Var2.n;
            dh5 dh5Var = fh5Var2.a;
            dh5Var.animate().scaleX(0.5f).scaleY(0.5f).alpha(0.0f).setListener(new zg5(dh5Var, fh5Var2.b, fh5Var2.d, windowManager, fh5Var2.e)).start();
            f0.e();
            f0 = null;
            ph5.c();
            uv7.e().k(uv7.G2, new Object[0]);
        }
    }

    public static boolean d() {
        VoIPService sharedInstance;
        if (j0a.c() || f0 != null) {
            return true;
        }
        if (!a.G || (sharedInstance = VoIPService.getSharedInstance()) == null || sharedInstance.groupCall == null || sharedInstance.isHangingUp() || g0) {
            return false;
        }
        return a.y || !xf5.p5;
    }

    public static void k(Context context) {
        fh5 fh5Var;
        ph5 ph5Var;
        ph5.d();
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        boolean z = (sharedInstance == null || sharedInstance.groupCall == null || sharedInstance.isHangingUp()) ? false : true;
        Context context2 = a.b;
        Typeface typeface = bm.a;
        boolean canDrawOverlays = Settings.canDrawOverlays(context2);
        Activity X = bm.X(context);
        boolean z2 = !j0a.c() && (!canDrawOverlays ? !z || g0 || X == null || a.y || xf5.p5 || bm.I1(X) || !((ph5Var = ph5.e) == null || ph5Var.b == null) : !z || g0 || (!a.y && xf5.p5));
        if (z2 && (fh5Var = f0) != null && fh5Var.r != canDrawOverlays) {
            c();
        }
        if (!z2) {
            fh5 fh5Var2 = f0;
            if (fh5Var2 != null && !fh5Var2.r) {
                fh5Var2.a.setVisibility(8);
            }
            c();
            return;
        }
        int account = sharedInstance.getAccount();
        if (f0 == null) {
            boolean canDrawOverlays2 = Settings.canDrawOverlays(a.b);
            Activity X2 = bm.X(context);
            if (canDrawOverlays2 || X2 != null) {
                fh5 fh5Var3 = new fh5(context, account);
                f0 = fh5Var3;
                fh5Var3.r = canDrawOverlays2;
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
                fh5 fh5Var4 = f0;
                fh5Var4.s = b3;
                windowManager.addView(fh5Var4.a, b3);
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
                uv7.f(f0.h).a(f0, uv7.x2);
                uv7.e().a(f0, uv7.T4);
                uv7.e().a(f0, uv7.E2);
                ph5.c();
            }
        }
        fh5 fh5Var5 = f0;
        if (fh5Var5 != null) {
            sd0 sd0Var = fh5Var5.w;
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
            dh5 dh5Var = this.a;
            if (z) {
                dh5Var.animate().alpha(1.0f).start();
            } else {
                dh5Var.animate().alpha(0.7f).start();
            }
            this.W.setPressedState(z);
        }
    }

    @Override // qv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == uv7.x2 || i == uv7.T4) {
            h(true);
        } else if (i == uv7.E2) {
            k(a.b);
        }
    }

    public final void e() {
        uv7.f(this.h).n(this, uv7.x2);
        uv7.e().n(this, uv7.T4);
        uv7.e().n(this, uv7.G2);
        uv7.e().n(this, uv7.E2);
    }

    public final void f(boolean z) {
        if (z != this.y) {
            this.y = z;
            m91 m91Var = this.e;
            m91Var.animate().setListener(null).cancel();
            boolean z2 = this.y;
            ih5 ih5Var = this.f;
            if (z2) {
                if (m91Var.getVisibility() != 0) {
                    m91Var.setVisibility(0);
                    m91Var.setAlpha(0.0f);
                    ih5Var.setScaleX(0.7f);
                    ih5Var.setScaleY(0.7f);
                }
                m91Var.getViewTreeObserver().addOnPreDrawListener(new jb(this, (byte) 4));
                m91Var.animate().alpha(1.0f).setDuration(150L).start();
                ih5Var.animate().scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
            } else {
                ih5Var.animate().scaleX(0.7f).scaleY(0.7f).setDuration(150L).start();
                m91Var.animate().alpha(0.0f).setDuration(150L).setListener(new ah5(this, (byte) 1)).start();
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
                this.b0.addListener(new ah5(this, b));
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
                if (db7.C1(groupCallParticipant.peer) != selfId && SystemClock.uptimeMillis() - groupCallParticipant.lastSpeakTime <= 500) {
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
        dh5 dh5Var = this.a;
        float min = Math.min(max, bm.M(36.0f) + (i - dh5Var.getMeasuredWidth()));
        sd0 sd0Var = this.w;
        if (min < 0.0f) {
            sd0Var.setTranslationX(Math.abs(min) / 3.0f);
        } else if (min > i - dh5Var.getMeasuredWidth()) {
            sd0Var.setTranslationX((-Math.abs(min - (i - dh5Var.getMeasuredWidth()))) / 3.0f);
        } else {
            sd0Var.setTranslationX(0.0f);
        }
    }

    public final void j() {
        float f = this.P - this.S;
        kd kdVar = this.b;
        float measuredWidth = (kdVar.getMeasuredWidth() / 2.0f) + f;
        dh5 dh5Var = this.a;
        float measuredHeight = (((kdVar.getMeasuredHeight() / 2.0f) + (this.O - this.T)) - (dh5Var.getMeasuredHeight() / 2.0f)) - bm.M(25.0f);
        WindowManager.LayoutParams layoutParams = this.s;
        float f2 = this.Q;
        float f3 = this.d0;
        float f4 = 1.0f - f3;
        layoutParams.x = (int) (((measuredWidth - (dh5Var.getMeasuredWidth() / 2.0f)) * f3) + (f2 * f4));
        layoutParams.y = (int) ((measuredHeight * f3) + (f4 * this.R));
        i();
        if (dh5Var.getParent() != null) {
            this.n.updateViewLayout(dh5Var, this.s);
        }
    }
}

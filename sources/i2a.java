// default package

import android.animation.ValueAnimator;
import android.app.Activity;
import android.app.Dialog;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.os.Build;
import android.os.Bundle;
import android.os.PowerManager;
import android.view.Choreographer;
import android.view.TextureView;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import java.util.WeakHashMap;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class i2a extends Dialog {
    public TextView H;
    public final cv3 I;
    public float J;
    public float K;
    public boolean L;
    public float M;
    public boolean N;
    public float O;
    public wue P;
    public z77 Q;
    public h2a R;
    public hc2 S;
    public TextureView T;
    public boolean U;
    public final RectF V;
    public boolean W;
    public qr9 X;
    public float Y;
    public float Z;
    public final Activity a;
    public m60 a0;
    public final ju5 b;
    public boolean b0;
    public final g2a c;
    public ym1 c0;
    public jue d;
    public bf2 d0;
    public ut5 e;
    public final c2a e0;
    public Bitmap f;
    public float f0;
    public boolean g0;
    public BitmapShader h;
    public bf h0;
    public ValueAnimator i0;
    public ValueAnimator j0;
    public Paint n;
    public Matrix r;
    public float s;
    public float w;
    public bof x;
    public wj5 y;

    public i2a(Activity activity) {
        super(activity, R.style.TransparentDialog);
        this.e = ut5.e;
        this.V = new RectF();
        this.Y = 0.0f;
        this.Z = 0.0f;
        byte b = 0;
        this.e0 = new c2a(this, b);
        this.f0 = 0.0f;
        this.g0 = false;
        this.a = activity;
        pm.T(getWindow());
        ju5 ju5Var = new ju5((byte) 24, activity, this);
        this.b = ju5Var;
        ju5Var.setOnClickListener(new d2a(this, b));
        g2a g2aVar = new g2a(this, activity);
        this.c = g2aVar;
        g2aVar.setClipToPadding(false);
        ju5Var.addView(g2aVar, g2i.e(-1, -1, ws7.D1));
        e2a e2aVar = new e2a(this, b);
        WeakHashMap weakHashMap = fqf.a;
        xpf.i(ju5Var, e2aVar);
        if (oia.n0) {
            this.I = new cv3();
        }
    }

    public final void a(boolean z, c2a c2aVar) {
        ValueAnimator valueAnimator = this.i0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimator2 = this.j0;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
        }
        d();
        byte b = 0;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.s, z ? 1.0f : 0.0f);
        this.i0 = ofFloat;
        ofFloat.addUpdateListener(new z30(this, z, (byte) 8));
        this.i0.addListener(new ux((Object) this, z, (Object) c2aVar, (byte) 12));
        long j = (z || this.d0 != null) ? 520L : 330L;
        ValueAnimator valueAnimator3 = this.i0;
        t43 t43Var = t43.h;
        valueAnimator3.setInterpolator(t43Var);
        this.i0.setDuration(j);
        this.i0.start();
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(this.w, z ? 1.0f : 0.0f);
        this.j0 = ofFloat2;
        ofFloat2.addUpdateListener(new f2a(this, b));
        this.j0.addListener(new ij4(this, z, (byte) 27));
        this.j0.setDuration((long) (j * 1.5f));
        this.j0.setInterpolator(t43Var);
        this.j0.start();
    }

    public final /* synthetic */ void b() {
        super.dismiss();
    }

    public final /* synthetic */ void c() {
        super.dismiss();
    }

    public final void d() {
        if (this.L) {
            return;
        }
        ju5 ju5Var = this.b;
        if (ju5Var.getWidth() > 0) {
            hc2 hc2Var = this.S;
            if (hc2Var != null) {
                int[] iArr = new int[2];
                hc2Var.getLocationOnScreen(iArr);
                float f = iArr[0] - this.e.a;
                int width = ju5Var.getWidth();
                ut5 ut5Var = this.e;
                this.J = f - ((((width - ut5Var.a) - ut5Var.c) - this.S.getWidth()) / 2.0f);
                float f2 = iArr[1] - this.e.b;
                int height = ju5Var.getHeight();
                ut5 ut5Var2 = this.e;
                this.K = of4.z(((height - ut5Var2.b) - ut5Var2.d) - this.S.getHeight(), this.O, 2.0f, f2);
                if (!this.N) {
                    this.N = true;
                    float i = (Utilities.i((this.S.getHeight() / 2.0f) + iArr[1], ju5Var.getHeight() * 0.7f, ju5Var.getHeight() * 0.3f) - (this.S.getHeight() / 2.0f)) - ((ju5Var.getHeight() - this.S.getHeight()) / 2.0f);
                    this.M = i;
                    if (this.W) {
                        this.M = 0.0f;
                    } else {
                        this.M = pm.V1(0.0f, i, 0.78f);
                    }
                }
                e();
            } else {
                this.K = 0.0f;
                this.J = 0.0f;
            }
            this.L = true;
        }
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public final void dismiss() {
        h2a h2aVar;
        if (this.g0) {
            return;
        }
        bf bfVar = this.h0;
        if (bfVar != null) {
            bfVar.dismiss();
            this.h0 = null;
        }
        byte b = 1;
        this.g0 = true;
        wj5 wj5Var = this.y;
        if (wj5Var != null) {
            wj5Var.f(true);
        }
        bof bofVar = this.x;
        if (bofVar != null) {
            bofVar.f0();
            this.x.l0();
            this.x = null;
        }
        if (!this.W && (h2aVar = this.R) != null && h2aVar.getSeekBarWaveform() != null) {
            y2a seekBarWaveform = this.R.getSeekBarWaveform();
            seekBarWaveform.L = this.s;
            hc2 hc2Var = seekBarWaveform.n;
            if (hc2Var != null) {
                hc2Var.invalidate();
            }
        }
        this.L = false;
        d();
        a(false, new c2a(this, (byte) 3));
        ju5 ju5Var = this.b;
        ju5Var.invalidate();
        bf2 bf2Var = this.d0;
        if (bf2Var != null) {
            hc2 hc2Var2 = this.S;
            if (hc2Var2 != null) {
                hc2Var2.bc = true;
            }
            pm.h3(bf2Var);
            this.d0 = null;
            jue jueVar = new jue(this.a, null);
            this.d = jueVar;
            ju5Var.addView(jueVar, g2i.e(-1, -1, ws7.D1));
            jue jueVar2 = this.d;
            h2a h2aVar2 = this.R;
            c2a c2aVar = new c2a(this, b);
            hue hueVar = jueVar2.a;
            if (hueVar != null) {
                hueVar.b(1.5f, h2aVar2, c2aVar);
                Choreographer.getInstance().postFrameCallback(jueVar2.b);
            } else {
                iue iueVar = new iue(h2aVar2, c2aVar);
                iueVar.g = 1.5f;
                jueVar2.c.add(iueVar);
            }
            WindowManager.LayoutParams attributes = getWindow().getAttributes();
            attributes.flags |= 16;
            getWindow().setAttributes(attributes);
        }
        cv3 cv3Var = this.I;
        if (cv3Var != null) {
            PowerManager.WakeLock wakeLock = cv3Var.h;
            SensorManager sensorManager = cv3Var.a;
            if (cv3Var.n) {
                Sensor sensor = cv3Var.f;
                if (sensor != null) {
                    sensorManager.unregisterListener(cv3Var, sensor);
                }
                Sensor sensor2 = cv3Var.e;
                if (sensor2 != null) {
                    sensorManager.unregisterListener(cv3Var, sensor2);
                }
                Sensor sensor3 = cv3Var.d;
                if (sensor3 != null) {
                    sensorManager.unregisterListener(cv3Var, sensor3);
                }
                sensorManager.unregisterListener(cv3Var, cv3Var.c);
                if (wakeLock != null && wakeLock.isHeld()) {
                    wakeLock.release();
                }
                cv3Var.n = false;
            }
        }
    }

    public final void e() {
        if (this.d == null) {
            this.R.setTranslationX(pm.V1(this.J, 0.0f, this.s));
            this.R.setTranslationY(pm.V1(this.K, this.M, this.s));
            wj5 wj5Var = this.y;
            if (wj5Var != null) {
                wj5Var.setTranslationX(pm.V1(this.J, 0.0f, this.s));
                this.y.setTranslationY(pm.V1(this.K, this.M, this.s));
            }
            if (this.T != null) {
                this.c.invalidate();
            }
        }
    }

    @Override // android.app.Dialog
    public final void onBackPressed() {
        z77 z77Var;
        bf bfVar = this.h0;
        if (bfVar != null) {
            bfVar.dismiss();
            this.h0 = null;
            return;
        }
        if (this.g0 || (z77Var = this.Q) == null || z77Var.c4()) {
            super.onBackPressed();
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.P, getContext());
        String M0 = rf6.M0(this.W ? 2131743005 : 2131742926, null);
        bf bfVar2 = alertDialog$Builder.a;
        bfVar2.V = M0;
        bfVar2.X = rf6.M0(this.W ? 2131743006 : 2131742927, null);
        alertDialog$Builder.j(rf6.M0(2131751694, null), new e2a(this, (byte) 1));
        alertDialog$Builder.g(rf6.M0(2131751521, null), new e2a(this, (byte) 2));
        this.h0 = bfVar2;
        bfVar2.show();
        TextView textView = (TextView) this.h0.d(-2);
        if (textView != null) {
            bwe.X(textView, ave.k7, null);
        }
    }

    @Override // android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        window.setWindowAnimations(R.style.DialogNoAnimation);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        ju5 ju5Var = this.b;
        setContentView(ju5Var, layoutParams);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.height = -1;
        attributes.gravity = ws7.D1;
        attributes.dimAmount = 0.0f;
        int i = attributes.flags & (-3);
        attributes.softInputMode = 48;
        attributes.flags = (-2013069056) | i;
        boolean z = n21.a;
        attributes.flags = i | (-2013060864);
        pm.j2();
        attributes.flags |= 1152;
        window.setAttributes(attributes);
        ju5Var.setSystemUiVisibility(1284);
        pm.o3(ju5Var, !ave.I.o());
    }

    @Override // android.app.Dialog
    public final void show() {
        if (pm.O1(getContext())) {
            super.show();
            hc2 hc2Var = this.S;
            if (hc2Var != null) {
                hc2Var.setVisibility(4);
            }
            pm.n2(new li9(this, hc2Var, (byte) 6), 14.0f);
            this.b0 = true;
            a(true, null);
            ym1 ym1Var = this.c0;
            if (ym1Var != null) {
                pm.h3(ym1Var);
                this.c0 = null;
            }
            cv3 cv3Var = this.I;
            if (cv3Var != null) {
                PowerManager.WakeLock wakeLock = cv3Var.h;
                SensorManager sensorManager = cv3Var.a;
                if (cv3Var.n) {
                    return;
                }
                Sensor sensor = cv3Var.f;
                if (sensor != null) {
                    sensorManager.registerListener(cv3Var, sensor, 30000);
                }
                Sensor sensor2 = cv3Var.e;
                if (sensor2 != null) {
                    sensorManager.registerListener(cv3Var, sensor2, 30000);
                }
                Sensor sensor3 = cv3Var.d;
                if (sensor3 != null) {
                    sensorManager.registerListener(cv3Var, sensor3, 30000);
                }
                sensorManager.registerListener(cv3Var, cv3Var.c, 3);
                if (wakeLock != null && Build.MANUFACTURER.equalsIgnoreCase("samsung")) {
                    wakeLock.acquire();
                }
                cv3Var.n = true;
            }
        }
    }
}

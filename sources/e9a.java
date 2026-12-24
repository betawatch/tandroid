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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class e9a extends Dialog {
    public TextView E;
    public final ew3 F;
    public float G;
    public float H;
    public boolean I;
    public float J;
    public boolean K;
    public float L;
    public k0c M;
    public fc7 N;
    public d9a O;
    public yd2 P;
    public TextureView Q;
    public boolean R;
    public final RectF S;
    public boolean T;
    public float U;
    public float V;
    public x50 W;
    public boolean X;
    public kn1 Y;
    public bh2 Z;
    public final Activity a;
    public final z8a a0;
    public final bm6 b;
    public float b0;
    public final c9a c;
    public boolean c0;
    public wzb d;
    public de d0;
    public hx5 e;
    public ValueAnimator e0;
    public Bitmap f;
    public ValueAnimator f0;
    public BitmapShader h;
    public Paint n;
    public Matrix r;
    public float s;
    public float w;
    public ctc x;
    public in5 y;

    public e9a(Activity activity) {
        super(activity, R.style.TransparentDialog);
        this.e = hx5.e;
        this.S = new RectF();
        this.U = 0.0f;
        this.V = 0.0f;
        byte b = 0;
        this.a0 = new z8a(this, b);
        this.b0 = 0.0f;
        this.c0 = false;
        this.a = activity;
        bm.T(getWindow());
        bm6 bm6Var = new bm6((byte) 19, activity, this);
        this.b = bm6Var;
        bm6Var.setOnClickListener(new a9a(this, b));
        c9a c9aVar = new c9a(this, activity);
        this.c = c9aVar;
        c9aVar.setClipToPadding(false);
        bm6Var.addView(c9aVar, n6f.e(-1, -1, xw7.D1));
        b9a b9aVar = new b9a(this, b);
        WeakHashMap weakHashMap = cvc.a;
        uuc.i(bm6Var, b9aVar);
        if (hqa.n0) {
            this.F = new ew3();
        }
    }

    public final void a(boolean z, z8a z8aVar) {
        ValueAnimator valueAnimator = this.e0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimator2 = this.f0;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
        }
        d();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.s, z ? 1.0f : 0.0f);
        this.e0 = ofFloat;
        ofFloat.addUpdateListener(new k30((byte) 8, this, z));
        this.e0.addListener(new nx((Object) this, z, (Object) z8aVar, (byte) 12));
        long j = (z || this.Z != null) ? 520L : 330L;
        ValueAnimator valueAnimator3 = this.e0;
        a73 a73Var = a73.h;
        valueAnimator3.setInterpolator(a73Var);
        this.e0.setDuration(j);
        this.e0.start();
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(this.w, z ? 1.0f : 0.0f);
        this.f0 = ofFloat2;
        ofFloat2.addUpdateListener(new s39(this, (byte) 27));
        this.f0.addListener(new xk4((byte) 28, this, z));
        this.f0.setDuration((long) (j * 1.5f));
        this.f0.setInterpolator(a73Var);
        this.f0.start();
    }

    public final /* synthetic */ void b() {
        super.dismiss();
    }

    public final /* synthetic */ void c() {
        super.dismiss();
    }

    public final void d() {
        if (this.I) {
            return;
        }
        bm6 bm6Var = this.b;
        if (bm6Var.getWidth() > 0) {
            yd2 yd2Var = this.P;
            if (yd2Var != null) {
                int[] iArr = new int[2];
                yd2Var.getLocationOnScreen(iArr);
                float f = iArr[0] - this.e.a;
                int width = bm6Var.getWidth();
                hx5 hx5Var = this.e;
                this.G = f - ((((width - hx5Var.a) - hx5Var.c) - this.P.getWidth()) / 2.0f);
                float f2 = iArr[1] - this.e.b;
                int height = bm6Var.getHeight();
                hx5 hx5Var2 = this.e;
                this.H = ho4.y(((height - hx5Var2.b) - hx5Var2.d) - this.P.getHeight(), this.L, 2.0f, f2);
                if (!this.K) {
                    this.K = true;
                    float i = (Utilities.i((this.P.getHeight() / 2.0f) + iArr[1], bm6Var.getHeight() * 0.7f, bm6Var.getHeight() * 0.3f) - (this.P.getHeight() / 2.0f)) - ((bm6Var.getHeight() - this.P.getHeight()) / 2.0f);
                    this.J = i;
                    if (this.T) {
                        this.J = 0.0f;
                    } else {
                        this.J = bm.V1(0.0f, i, 0.78f);
                    }
                }
                e();
            } else {
                this.H = 0.0f;
                this.G = 0.0f;
            }
            this.I = true;
        }
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public final void dismiss() {
        d9a d9aVar;
        if (this.c0) {
            return;
        }
        de deVar = this.d0;
        if (deVar != null) {
            deVar.dismiss();
            this.d0 = null;
        }
        byte b = 1;
        this.c0 = true;
        in5 in5Var = this.y;
        if (in5Var != null) {
            in5Var.f(true);
        }
        ctc ctcVar = this.x;
        if (ctcVar != null) {
            ctcVar.f0();
            this.x.l0();
            this.x = null;
        }
        if (!this.T && (d9aVar = this.O) != null && d9aVar.getSeekBarWaveform() != null) {
            t9a seekBarWaveform = this.O.getSeekBarWaveform();
            seekBarWaveform.L = this.s;
            yd2 yd2Var = seekBarWaveform.n;
            if (yd2Var != null) {
                yd2Var.invalidate();
            }
        }
        this.I = false;
        d();
        a(false, new z8a(this, (byte) 3));
        bm6 bm6Var = this.b;
        bm6Var.invalidate();
        bh2 bh2Var = this.Z;
        if (bh2Var != null) {
            yd2 yd2Var2 = this.P;
            if (yd2Var2 != null) {
                yd2Var2.Gb = true;
            }
            bm.g3(bh2Var);
            this.Z = null;
            wzb wzbVar = new wzb(this.a, null);
            this.d = wzbVar;
            bm6Var.addView(wzbVar, n6f.e(-1, -1, xw7.D1));
            wzb wzbVar2 = this.d;
            d9a d9aVar2 = this.O;
            z8a z8aVar = new z8a(this, b);
            uzb uzbVar = wzbVar2.a;
            if (uzbVar != null) {
                uzbVar.b(1.5f, d9aVar2, z8aVar);
                Choreographer.getInstance().postFrameCallback(wzbVar2.b);
            } else {
                vzb vzbVar = new vzb(d9aVar2, z8aVar);
                vzbVar.g = 1.5f;
                wzbVar2.c.add(vzbVar);
            }
            WindowManager.LayoutParams attributes = getWindow().getAttributes();
            attributes.flags |= 16;
            getWindow().setAttributes(attributes);
        }
        ew3 ew3Var = this.F;
        if (ew3Var != null) {
            PowerManager.WakeLock wakeLock = ew3Var.h;
            SensorManager sensorManager = ew3Var.a;
            if (ew3Var.n) {
                Sensor sensor = ew3Var.f;
                if (sensor != null) {
                    sensorManager.unregisterListener(ew3Var, sensor);
                }
                Sensor sensor2 = ew3Var.e;
                if (sensor2 != null) {
                    sensorManager.unregisterListener(ew3Var, sensor2);
                }
                Sensor sensor3 = ew3Var.d;
                if (sensor3 != null) {
                    sensorManager.unregisterListener(ew3Var, sensor3);
                }
                sensorManager.unregisterListener(ew3Var, ew3Var.c);
                if (wakeLock != null && wakeLock.isHeld()) {
                    wakeLock.release();
                }
                ew3Var.n = false;
            }
        }
    }

    public final void e() {
        if (this.d == null) {
            this.O.setTranslationX(bm.V1(this.G, 0.0f, this.s));
            this.O.setTranslationY(bm.V1(this.H, this.J, this.s));
            in5 in5Var = this.y;
            if (in5Var != null) {
                in5Var.setTranslationX(bm.V1(this.G, 0.0f, this.s));
                this.y.setTranslationY(bm.V1(this.H, this.J, this.s));
            }
            if (this.Q != null) {
                this.c.invalidate();
            }
        }
    }

    @Override // android.app.Dialog
    public final void onBackPressed() {
        fc7 fc7Var;
        de deVar = this.d0;
        if (deVar != null) {
            deVar.dismiss();
            this.d0 = null;
            return;
        }
        if (this.c0 || (fc7Var = this.N) == null || fc7Var.Y3()) {
            super.onBackPressed();
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.M, getContext());
        String M0 = wi6.M0(this.T ? 2131743069 : 2131742991, null);
        de deVar2 = alertDialog$Builder.a;
        deVar2.S = M0;
        deVar2.U = wi6.M0(this.T ? 2131743070 : 2131742992, null);
        alertDialog$Builder.j(wi6.M0(2131751727, null), new b9a(this, (byte) 1));
        alertDialog$Builder.g(wi6.M0(2131751554, null), new b9a(this, (byte) 2));
        this.d0 = deVar2;
        deVar2.show();
        TextView textView = (TextView) this.d0.d(-2);
        if (textView != null) {
            r1c.X(textView, p0c.k7, null);
        }
    }

    @Override // android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        window.setWindowAnimations(R.style.DialogNoAnimation);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        bm6 bm6Var = this.b;
        setContentView(bm6Var, layoutParams);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.height = -1;
        attributes.gravity = xw7.D1;
        attributes.dimAmount = 0.0f;
        int i = attributes.flags & (-3);
        attributes.softInputMode = 48;
        attributes.flags = (-2013069056) | i;
        boolean z = l21.a;
        attributes.flags = i | (-2013060864);
        bm.j2();
        attributes.flags |= 1152;
        window.setAttributes(attributes);
        bm6Var.setSystemUiVisibility(1284);
        bm.n3(bm6Var, !p0c.I.o());
    }

    @Override // android.app.Dialog
    public final void show() {
        if (bm.O1(getContext())) {
            super.show();
            yd2 yd2Var = this.P;
            if (yd2Var != null) {
                yd2Var.setVisibility(4);
            }
            bm.n2(new co9(this, yd2Var, (byte) 7), 14.0f);
            this.X = true;
            a(true, null);
            kn1 kn1Var = this.Y;
            if (kn1Var != null) {
                bm.g3(kn1Var);
                this.Y = null;
            }
            ew3 ew3Var = this.F;
            if (ew3Var != null) {
                PowerManager.WakeLock wakeLock = ew3Var.h;
                SensorManager sensorManager = ew3Var.a;
                if (ew3Var.n) {
                    return;
                }
                Sensor sensor = ew3Var.f;
                if (sensor != null) {
                    sensorManager.registerListener(ew3Var, sensor, 30000);
                }
                Sensor sensor2 = ew3Var.e;
                if (sensor2 != null) {
                    sensorManager.registerListener(ew3Var, sensor2, 30000);
                }
                Sensor sensor3 = ew3Var.d;
                if (sensor3 != null) {
                    sensorManager.registerListener(ew3Var, sensor3, 30000);
                }
                sensorManager.registerListener(ew3Var, ew3Var.c, 3);
                if (wakeLock != null && Build.MANUFACTURER.equalsIgnoreCase("samsung")) {
                    wakeLock.acquire();
                }
                ew3Var.n = true;
            }
        }
    }
}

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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class e3a extends Dialog {
    public TextView E;
    public final lu3 F;
    public float G;
    public float H;
    public boolean I;
    public float J;
    public boolean K;
    public float L;
    public ysb M;
    public a87 N;
    public d3a O;
    public yc2 P;
    public TextureView Q;
    public boolean R;
    public final RectF S;
    public boolean T;
    public float U;
    public float V;
    public y40 W;
    public boolean X;
    public tm1 Y;
    public xf2 Z;
    public final Activity a;
    public final z2a a0;
    public final g56 b;
    public float b0;
    public final c3a c;
    public boolean c0;
    public ksb d;
    public hd d0;
    public lt5 e;
    public ValueAnimator e0;
    public Bitmap f;
    public ValueAnimator f0;
    public BitmapShader h;
    public Paint n;
    public Matrix r;
    public float s;
    public float w;
    public okc x;
    public lj5 y;

    public e3a(Activity activity) {
        super(activity, R.style.TransparentDialog);
        this.e = lt5.e;
        this.S = new RectF();
        this.U = 0.0f;
        this.V = 0.0f;
        byte b = 0;
        this.a0 = new z2a(this, b);
        this.b0 = 0.0f;
        this.c0 = false;
        this.a = activity;
        gl.T(getWindow());
        g56 g56Var = new g56((byte) 20, activity, this);
        this.b = g56Var;
        g56Var.setOnClickListener(new a3a(this, b));
        c3a c3aVar = new c3a(this, activity);
        this.c = c3aVar;
        c3aVar.setClipToPadding(false);
        g56Var.addView(c3aVar, uxe.e(-1, -1, nr7.D1));
        b3a b3aVar = new b3a(this, b);
        WeakHashMap weakHashMap = lmc.a;
        dmc.i(g56Var, b3aVar);
        if (vja.p0) {
            this.F = new lu3();
        }
    }

    public final void a(boolean z, z2a z2aVar) {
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
        ofFloat.addUpdateListener(new n20((byte) 8, this, z));
        this.e0.addListener(new pw((Object) this, z, (Object) z2aVar, (byte) 12));
        long j = (z || this.Z != null) ? 520L : 330L;
        ValueAnimator valueAnimator3 = this.e0;
        q53 q53Var = q53.h;
        valueAnimator3.setInterpolator(q53Var);
        this.e0.setDuration(j);
        this.e0.start();
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(this.w, z ? 1.0f : 0.0f);
        this.f0 = ofFloat2;
        ofFloat2.addUpdateListener(new w79(this, (byte) 20));
        this.f0.addListener(new fh4((byte) 29, this, z));
        this.f0.setDuration((long) (j * 1.5f));
        this.f0.setInterpolator(q53Var);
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
        g56 g56Var = this.b;
        if (g56Var.getWidth() > 0) {
            yc2 yc2Var = this.P;
            if (yc2Var != null) {
                int[] iArr = new int[2];
                yc2Var.getLocationOnScreen(iArr);
                float f = iArr[0] - this.e.a;
                int width = g56Var.getWidth();
                lt5 lt5Var = this.e;
                this.G = f - ((((width - lt5Var.a) - lt5Var.c) - this.P.getWidth()) / 2.0f);
                float f2 = iArr[1] - this.e.b;
                int height = g56Var.getHeight();
                lt5 lt5Var2 = this.e;
                this.H = of4.y(((height - lt5Var2.b) - lt5Var2.d) - this.P.getHeight(), this.L, 2.0f, f2);
                if (!this.K) {
                    this.K = true;
                    float i = (Utilities.i((this.P.getHeight() / 2.0f) + iArr[1], g56Var.getHeight() * 0.7f, g56Var.getHeight() * 0.3f) - (this.P.getHeight() / 2.0f)) - ((g56Var.getHeight() - this.P.getHeight()) / 2.0f);
                    this.J = i;
                    if (this.T) {
                        this.J = 0.0f;
                    } else {
                        this.J = gl.S1(0.0f, i, 0.78f);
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
        d3a d3aVar;
        if (this.c0) {
            return;
        }
        hd hdVar = this.d0;
        if (hdVar != null) {
            hdVar.dismiss();
            this.d0 = null;
        }
        byte b = 1;
        this.c0 = true;
        lj5 lj5Var = this.y;
        if (lj5Var != null) {
            lj5Var.f(true);
        }
        okc okcVar = this.x;
        if (okcVar != null) {
            okcVar.f0();
            this.x.l0();
            this.x = null;
        }
        if (!this.T && (d3aVar = this.O) != null && d3aVar.getSeekBarWaveform() != null) {
            r3a seekBarWaveform = this.O.getSeekBarWaveform();
            seekBarWaveform.L = this.s;
            yc2 yc2Var = seekBarWaveform.n;
            if (yc2Var != null) {
                yc2Var.invalidate();
            }
        }
        this.I = false;
        d();
        a(false, new z2a(this, (byte) 3));
        g56 g56Var = this.b;
        g56Var.invalidate();
        xf2 xf2Var = this.Z;
        if (xf2Var != null) {
            yc2 yc2Var2 = this.P;
            if (yc2Var2 != null) {
                yc2Var2.Bb = true;
            }
            gl.d3(xf2Var);
            this.Z = null;
            ksb ksbVar = new ksb(this.a, null);
            this.d = ksbVar;
            g56Var.addView(ksbVar, uxe.e(-1, -1, nr7.D1));
            ksb ksbVar2 = this.d;
            d3a d3aVar2 = this.O;
            z2a z2aVar = new z2a(this, b);
            isb isbVar = ksbVar2.a;
            if (isbVar != null) {
                isbVar.b(1.5f, d3aVar2, z2aVar);
                Choreographer.getInstance().postFrameCallback(ksbVar2.b);
            } else {
                jsb jsbVar = new jsb(d3aVar2, z2aVar);
                jsbVar.g = 1.5f;
                ksbVar2.c.add(jsbVar);
            }
            WindowManager.LayoutParams attributes = getWindow().getAttributes();
            attributes.flags |= 16;
            getWindow().setAttributes(attributes);
        }
        lu3 lu3Var = this.F;
        if (lu3Var != null) {
            PowerManager.WakeLock wakeLock = lu3Var.h;
            SensorManager sensorManager = lu3Var.a;
            if (lu3Var.n) {
                Sensor sensor = lu3Var.f;
                if (sensor != null) {
                    sensorManager.unregisterListener(lu3Var, sensor);
                }
                Sensor sensor2 = lu3Var.e;
                if (sensor2 != null) {
                    sensorManager.unregisterListener(lu3Var, sensor2);
                }
                Sensor sensor3 = lu3Var.d;
                if (sensor3 != null) {
                    sensorManager.unregisterListener(lu3Var, sensor3);
                }
                sensorManager.unregisterListener(lu3Var, lu3Var.c);
                if (wakeLock != null && wakeLock.isHeld()) {
                    wakeLock.release();
                }
                lu3Var.n = false;
            }
        }
    }

    public final void e() {
        if (this.d == null) {
            this.O.setTranslationX(gl.S1(this.G, 0.0f, this.s));
            this.O.setTranslationY(gl.S1(this.H, this.J, this.s));
            lj5 lj5Var = this.y;
            if (lj5Var != null) {
                lj5Var.setTranslationX(gl.S1(this.G, 0.0f, this.s));
                this.y.setTranslationY(gl.S1(this.H, this.J, this.s));
            }
        }
    }

    @Override // android.app.Dialog
    public final void onBackPressed() {
        a87 a87Var;
        hd hdVar = this.d0;
        if (hdVar != null) {
            hdVar.dismiss();
            this.d0 = null;
            return;
        }
        if (this.c0 || (a87Var = this.N) == null || a87Var.O3()) {
            super.onBackPressed();
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.M, getContext());
        String M0 = ve6.M0(this.T ? 2131743239 : 2131743161, null);
        hd hdVar2 = alertDialog$Builder.a;
        hdVar2.S = M0;
        hdVar2.U = ve6.M0(this.T ? 2131743240 : 2131743162, null);
        alertDialog$Builder.j(ve6.M0(2131751728, null), new b3a(this, (byte) 1));
        alertDialog$Builder.g(ve6.M0(2131751555, null), new b3a(this, (byte) 2));
        this.d0 = hdVar2;
        hdVar2.show();
        TextView textView = (TextView) this.d0.c(-2);
        if (textView != null) {
            aub.X(textView, ctb.q7, null);
        }
    }

    @Override // android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        window.setWindowAnimations(R.style.DialogNoAnimation);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        g56 g56Var = this.b;
        setContentView(g56Var, layoutParams);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.height = -1;
        attributes.gravity = nr7.D1;
        attributes.dimAmount = 0.0f;
        int i = attributes.flags & (-3);
        attributes.softInputMode = 48;
        attributes.flags = (-2013069056) | i;
        boolean z = r11.a;
        attributes.flags = i | (-2013060864);
        gl.g2();
        attributes.flags |= 1152;
        window.setAttributes(attributes);
        g56Var.setSystemUiVisibility(1284);
        gl.k3(g56Var, !ctb.I.o());
    }

    @Override // android.app.Dialog
    public final void show() {
        if (gl.L1(getContext())) {
            super.show();
            yc2 yc2Var = this.P;
            if (yc2Var != null) {
                yc2Var.setVisibility(4);
            }
            gl.k2(new yv9(this, yc2Var, (byte) 2), 14.0f);
            this.X = true;
            a(true, null);
            tm1 tm1Var = this.Y;
            if (tm1Var != null) {
                gl.d3(tm1Var);
                this.Y = null;
            }
            lu3 lu3Var = this.F;
            if (lu3Var != null) {
                PowerManager.WakeLock wakeLock = lu3Var.h;
                SensorManager sensorManager = lu3Var.a;
                if (lu3Var.n) {
                    return;
                }
                Sensor sensor = lu3Var.f;
                if (sensor != null) {
                    sensorManager.registerListener(lu3Var, sensor, 30000);
                }
                Sensor sensor2 = lu3Var.e;
                if (sensor2 != null) {
                    sensorManager.registerListener(lu3Var, sensor2, 30000);
                }
                Sensor sensor3 = lu3Var.d;
                if (sensor3 != null) {
                    sensorManager.registerListener(lu3Var, sensor3, 30000);
                }
                sensorManager.registerListener(lu3Var, lu3Var.c, 3);
                if (wakeLock != null && Build.MANUFACTURER.equalsIgnoreCase("samsung")) {
                    wakeLock.acquire();
                }
                lu3Var.n = true;
            }
        }
    }
}

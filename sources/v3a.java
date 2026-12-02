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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class v3a extends Dialog {
    public TextView E;
    public final ev3 F;
    public float G;
    public float H;
    public boolean I;
    public float J;
    public boolean K;
    public float L;
    public stb M;
    public t87 N;
    public u3a O;
    public ld2 P;
    public TextureView Q;
    public boolean R;
    public final RectF S;
    public boolean T;
    public float U;
    public float V;
    public l50 W;
    public boolean X;
    public gn1 Y;
    public kg2 Z;
    public final Activity a;
    public final q3a a0;
    public final a66 b;
    public float b0;
    public final t3a c;
    public boolean c0;
    public ftb d;
    public pd d0;
    public fu5 e;
    public ValueAnimator e0;
    public Bitmap f;
    public ValueAnimator f0;
    public BitmapShader h;
    public Paint n;
    public Matrix r;
    public float s;
    public float w;
    public mlc x;
    public fk5 y;

    public v3a(Activity activity) {
        super(activity, R.style.TransparentDialog);
        this.e = fu5.e;
        this.S = new RectF();
        this.U = 0.0f;
        this.V = 0.0f;
        byte b = 0;
        this.a0 = new q3a(this, b);
        this.b0 = 0.0f;
        this.c0 = false;
        this.a = activity;
        ol.T(getWindow());
        a66 a66Var = new a66((byte) 20, activity, this);
        this.b = a66Var;
        a66Var.setOnClickListener(new r3a(this, b));
        t3a t3aVar = new t3a(this, activity);
        this.c = t3aVar;
        t3aVar.setClipToPadding(false);
        a66Var.addView(t3aVar, tye.e(-1, -1, es7.D1));
        s3a s3aVar = new s3a(this, b);
        WeakHashMap weakHashMap = knc.a;
        cnc.i(a66Var, s3aVar);
        if (mka.o0) {
            this.F = new ev3();
        }
    }

    public final void a(boolean z, q3a q3aVar) {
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
        ofFloat.addUpdateListener(new a30((byte) 8, this, z));
        this.e0.addListener(new cx((Object) this, z, (Object) q3aVar, (byte) 12));
        long j = (z || this.Z != null) ? 520L : 330L;
        ValueAnimator valueAnimator3 = this.e0;
        j63 j63Var = j63.h;
        valueAnimator3.setInterpolator(j63Var);
        this.e0.setDuration(j);
        this.e0.start();
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(this.w, z ? 1.0f : 0.0f);
        this.f0 = ofFloat2;
        ofFloat2.addUpdateListener(new p89(this, (byte) 20));
        this.f0.addListener(new ai4((byte) 29, this, z));
        this.f0.setDuration((long) (j * 1.5f));
        this.f0.setInterpolator(j63Var);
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
        a66 a66Var = this.b;
        if (a66Var.getWidth() > 0) {
            ld2 ld2Var = this.P;
            if (ld2Var != null) {
                int[] iArr = new int[2];
                ld2Var.getLocationOnScreen(iArr);
                float f = iArr[0] - this.e.a;
                int width = a66Var.getWidth();
                fu5 fu5Var = this.e;
                this.G = f - ((((width - fu5Var.a) - fu5Var.c) - this.P.getWidth()) / 2.0f);
                float f2 = iArr[1] - this.e.b;
                int height = a66Var.getHeight();
                fu5 fu5Var2 = this.e;
                this.H = jg4.x(((height - fu5Var2.b) - fu5Var2.d) - this.P.getHeight(), this.L, 2.0f, f2);
                if (!this.K) {
                    this.K = true;
                    float i = (Utilities.i((this.P.getHeight() / 2.0f) + iArr[1], a66Var.getHeight() * 0.7f, a66Var.getHeight() * 0.3f) - (this.P.getHeight() / 2.0f)) - ((a66Var.getHeight() - this.P.getHeight()) / 2.0f);
                    this.J = i;
                    if (this.T) {
                        this.J = 0.0f;
                    } else {
                        this.J = ol.S1(0.0f, i, 0.78f);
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
        u3a u3aVar;
        if (this.c0) {
            return;
        }
        pd pdVar = this.d0;
        if (pdVar != null) {
            pdVar.dismiss();
            this.d0 = null;
        }
        byte b = 1;
        this.c0 = true;
        fk5 fk5Var = this.y;
        if (fk5Var != null) {
            fk5Var.f(true);
        }
        mlc mlcVar = this.x;
        if (mlcVar != null) {
            mlcVar.f0();
            this.x.l0();
            this.x = null;
        }
        if (!this.T && (u3aVar = this.O) != null && u3aVar.getSeekBarWaveform() != null) {
            i4a seekBarWaveform = this.O.getSeekBarWaveform();
            seekBarWaveform.L = this.s;
            ld2 ld2Var = seekBarWaveform.n;
            if (ld2Var != null) {
                ld2Var.invalidate();
            }
        }
        this.I = false;
        d();
        a(false, new q3a(this, (byte) 3));
        a66 a66Var = this.b;
        a66Var.invalidate();
        kg2 kg2Var = this.Z;
        if (kg2Var != null) {
            ld2 ld2Var2 = this.P;
            if (ld2Var2 != null) {
                ld2Var2.Eb = true;
            }
            ol.d3(kg2Var);
            this.Z = null;
            ftb ftbVar = new ftb(this.a, null);
            this.d = ftbVar;
            a66Var.addView(ftbVar, tye.e(-1, -1, es7.D1));
            ftb ftbVar2 = this.d;
            u3a u3aVar2 = this.O;
            q3a q3aVar = new q3a(this, b);
            dtb dtbVar = ftbVar2.a;
            if (dtbVar != null) {
                dtbVar.b(1.5f, u3aVar2, q3aVar);
                Choreographer.getInstance().postFrameCallback(ftbVar2.b);
            } else {
                etb etbVar = new etb(u3aVar2, q3aVar);
                etbVar.g = 1.5f;
                ftbVar2.c.add(etbVar);
            }
            WindowManager.LayoutParams attributes = getWindow().getAttributes();
            attributes.flags |= 16;
            getWindow().setAttributes(attributes);
        }
        ev3 ev3Var = this.F;
        if (ev3Var != null) {
            PowerManager.WakeLock wakeLock = ev3Var.h;
            SensorManager sensorManager = ev3Var.a;
            if (ev3Var.n) {
                Sensor sensor = ev3Var.f;
                if (sensor != null) {
                    sensorManager.unregisterListener(ev3Var, sensor);
                }
                Sensor sensor2 = ev3Var.e;
                if (sensor2 != null) {
                    sensorManager.unregisterListener(ev3Var, sensor2);
                }
                Sensor sensor3 = ev3Var.d;
                if (sensor3 != null) {
                    sensorManager.unregisterListener(ev3Var, sensor3);
                }
                sensorManager.unregisterListener(ev3Var, ev3Var.c);
                if (wakeLock != null && wakeLock.isHeld()) {
                    wakeLock.release();
                }
                ev3Var.n = false;
            }
        }
    }

    public final void e() {
        if (this.d == null) {
            this.O.setTranslationX(ol.S1(this.G, 0.0f, this.s));
            this.O.setTranslationY(ol.S1(this.H, this.J, this.s));
            fk5 fk5Var = this.y;
            if (fk5Var != null) {
                fk5Var.setTranslationX(ol.S1(this.G, 0.0f, this.s));
                this.y.setTranslationY(ol.S1(this.H, this.J, this.s));
            }
            if (this.Q != null) {
                this.c.invalidate();
            }
        }
    }

    @Override // android.app.Dialog
    public final void onBackPressed() {
        t87 t87Var;
        pd pdVar = this.d0;
        if (pdVar != null) {
            pdVar.dismiss();
            this.d0 = null;
            return;
        }
        if (this.c0 || (t87Var = this.N) == null || t87Var.O3()) {
            super.onBackPressed();
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.M, getContext());
        String M0 = pf6.M0(this.T ? 2131743233 : 2131743155, null);
        pd pdVar2 = alertDialog$Builder.a;
        pdVar2.S = M0;
        pdVar2.U = pf6.M0(this.T ? 2131743234 : 2131743156, null);
        alertDialog$Builder.j(pf6.M0(2131751728, null), new s3a(this, (byte) 1));
        alertDialog$Builder.g(pf6.M0(2131751555, null), new s3a(this, (byte) 2));
        this.d0 = pdVar2;
        pdVar2.show();
        TextView textView = (TextView) this.d0.c(-2);
        if (textView != null) {
            vub.X(textView, xtb.q7, null);
        }
    }

    @Override // android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        window.setWindowAnimations(R.style.DialogNoAnimation);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        a66 a66Var = this.b;
        setContentView(a66Var, layoutParams);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.height = -1;
        attributes.gravity = es7.D1;
        attributes.dimAmount = 0.0f;
        int i = attributes.flags & (-3);
        attributes.softInputMode = 48;
        attributes.flags = (-2013069056) | i;
        boolean z = d21.a;
        attributes.flags = i | (-2013060864);
        ol.g2();
        attributes.flags |= 1152;
        window.setAttributes(attributes);
        a66Var.setSystemUiVisibility(1284);
        ol.k3(a66Var, !xtb.I.o());
    }

    @Override // android.app.Dialog
    public final void show() {
        if (ol.L1(getContext())) {
            super.show();
            ld2 ld2Var = this.P;
            if (ld2Var != null) {
                ld2Var.setVisibility(4);
            }
            ol.k2(new pw9(this, ld2Var, (byte) 2), 14.0f);
            this.X = true;
            a(true, null);
            gn1 gn1Var = this.Y;
            if (gn1Var != null) {
                ol.d3(gn1Var);
                this.Y = null;
            }
            ev3 ev3Var = this.F;
            if (ev3Var != null) {
                PowerManager.WakeLock wakeLock = ev3Var.h;
                SensorManager sensorManager = ev3Var.a;
                if (ev3Var.n) {
                    return;
                }
                Sensor sensor = ev3Var.f;
                if (sensor != null) {
                    sensorManager.registerListener(ev3Var, sensor, 30000);
                }
                Sensor sensor2 = ev3Var.e;
                if (sensor2 != null) {
                    sensorManager.registerListener(ev3Var, sensor2, 30000);
                }
                Sensor sensor3 = ev3Var.d;
                if (sensor3 != null) {
                    sensorManager.registerListener(ev3Var, sensor3, 30000);
                }
                sensorManager.registerListener(ev3Var, ev3Var.c, 3);
                if (wakeLock != null && Build.MANUFACTURER.equalsIgnoreCase("samsung")) {
                    wakeLock.acquire();
                }
                ev3Var.n = true;
            }
        }
    }
}

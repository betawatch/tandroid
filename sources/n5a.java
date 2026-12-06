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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class n5a extends Dialog {
    public TextView E;
    public final kv3 F;
    public float G;
    public float H;
    public boolean I;
    public float J;
    public boolean K;
    public float L;
    public nvb M;
    public k97 N;
    public m5a O;
    public qd2 P;
    public TextureView Q;
    public boolean R;
    public final RectF S;
    public boolean T;
    public float U;
    public float V;
    public r50 W;
    public boolean X;
    public mn1 Y;
    public pg2 Z;
    public final Activity a;
    public final i5a a0;
    public final p66 b;
    public float b0;
    public final l5a c;
    public boolean c0;
    public avb d;
    public wd d0;
    public uu5 e;
    public ValueAnimator e0;
    public Bitmap f;
    public ValueAnimator f0;
    public BitmapShader h;
    public Paint n;
    public Matrix r;
    public float s;
    public float w;
    public inc x;
    public uk5 y;

    public n5a(Activity activity) {
        super(activity, R.style.TransparentDialog);
        this.e = uu5.e;
        this.S = new RectF();
        this.U = 0.0f;
        this.V = 0.0f;
        byte b = 0;
        this.a0 = new i5a(this, b);
        this.b0 = 0.0f;
        this.c0 = false;
        this.a = activity;
        ul.T(getWindow());
        p66 p66Var = new p66((byte) 20, activity, this);
        this.b = p66Var;
        p66Var.setOnClickListener(new j5a(this, b));
        l5a l5aVar = new l5a(this, activity);
        this.c = l5aVar;
        l5aVar.setClipToPadding(false);
        p66Var.addView(l5aVar, n0f.e(-1, -1, yt7.D1));
        k5a k5aVar = new k5a(this, b);
        WeakHashMap weakHashMap = gpc.a;
        yoc.i(p66Var, k5aVar);
        if (fma.o0) {
            this.F = new kv3();
        }
    }

    public final void a(boolean z, i5a i5aVar) {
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
        ofFloat.addUpdateListener(new g30((byte) 8, this, z));
        this.e0.addListener(new ix((Object) this, z, (Object) i5aVar, (byte) 12));
        long j = (z || this.Z != null) ? 520L : 330L;
        ValueAnimator valueAnimator3 = this.e0;
        n63 n63Var = n63.h;
        valueAnimator3.setInterpolator(n63Var);
        this.e0.setDuration(j);
        this.e0.start();
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(this.w, z ? 1.0f : 0.0f);
        this.f0 = ofFloat2;
        ofFloat2.addUpdateListener(new n49(this, (byte) 24));
        this.f0.addListener(new oi4((byte) 29, this, z));
        this.f0.setDuration((long) (j * 1.5f));
        this.f0.setInterpolator(n63Var);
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
        p66 p66Var = this.b;
        if (p66Var.getWidth() > 0) {
            qd2 qd2Var = this.P;
            if (qd2Var != null) {
                int[] iArr = new int[2];
                qd2Var.getLocationOnScreen(iArr);
                float f = iArr[0] - this.e.a;
                int width = p66Var.getWidth();
                uu5 uu5Var = this.e;
                this.G = f - ((((width - uu5Var.a) - uu5Var.c) - this.P.getWidth()) / 2.0f);
                float f2 = iArr[1] - this.e.b;
                int height = p66Var.getHeight();
                uu5 uu5Var2 = this.e;
                this.H = xg4.x(((height - uu5Var2.b) - uu5Var2.d) - this.P.getHeight(), this.L, 2.0f, f2);
                if (!this.K) {
                    this.K = true;
                    float i = (Utilities.i((this.P.getHeight() / 2.0f) + iArr[1], p66Var.getHeight() * 0.7f, p66Var.getHeight() * 0.3f) - (this.P.getHeight() / 2.0f)) - ((p66Var.getHeight() - this.P.getHeight()) / 2.0f);
                    this.J = i;
                    if (this.T) {
                        this.J = 0.0f;
                    } else {
                        this.J = ul.T1(0.0f, i, 0.78f);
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
        m5a m5aVar;
        if (this.c0) {
            return;
        }
        wd wdVar = this.d0;
        if (wdVar != null) {
            wdVar.dismiss();
            this.d0 = null;
        }
        byte b = 1;
        this.c0 = true;
        uk5 uk5Var = this.y;
        if (uk5Var != null) {
            uk5Var.f(true);
        }
        inc incVar = this.x;
        if (incVar != null) {
            incVar.f0();
            this.x.l0();
            this.x = null;
        }
        if (!this.T && (m5aVar = this.O) != null && m5aVar.getSeekBarWaveform() != null) {
            a6a seekBarWaveform = this.O.getSeekBarWaveform();
            seekBarWaveform.L = this.s;
            qd2 qd2Var = seekBarWaveform.n;
            if (qd2Var != null) {
                qd2Var.invalidate();
            }
        }
        this.I = false;
        d();
        a(false, new i5a(this, (byte) 3));
        p66 p66Var = this.b;
        p66Var.invalidate();
        pg2 pg2Var = this.Z;
        if (pg2Var != null) {
            qd2 qd2Var2 = this.P;
            if (qd2Var2 != null) {
                qd2Var2.Db = true;
            }
            ul.e3(pg2Var);
            this.Z = null;
            avb avbVar = new avb(this.a, null);
            this.d = avbVar;
            p66Var.addView(avbVar, n0f.e(-1, -1, yt7.D1));
            avb avbVar2 = this.d;
            m5a m5aVar2 = this.O;
            i5a i5aVar = new i5a(this, b);
            yub yubVar = avbVar2.a;
            if (yubVar != null) {
                yubVar.b(1.5f, m5aVar2, i5aVar);
                Choreographer.getInstance().postFrameCallback(avbVar2.b);
            } else {
                zub zubVar = new zub(m5aVar2, i5aVar);
                zubVar.g = 1.5f;
                avbVar2.c.add(zubVar);
            }
            WindowManager.LayoutParams attributes = getWindow().getAttributes();
            attributes.flags |= 16;
            getWindow().setAttributes(attributes);
        }
        kv3 kv3Var = this.F;
        if (kv3Var != null) {
            PowerManager.WakeLock wakeLock = kv3Var.h;
            SensorManager sensorManager = kv3Var.a;
            if (kv3Var.n) {
                Sensor sensor = kv3Var.f;
                if (sensor != null) {
                    sensorManager.unregisterListener(kv3Var, sensor);
                }
                Sensor sensor2 = kv3Var.e;
                if (sensor2 != null) {
                    sensorManager.unregisterListener(kv3Var, sensor2);
                }
                Sensor sensor3 = kv3Var.d;
                if (sensor3 != null) {
                    sensorManager.unregisterListener(kv3Var, sensor3);
                }
                sensorManager.unregisterListener(kv3Var, kv3Var.c);
                if (wakeLock != null && wakeLock.isHeld()) {
                    wakeLock.release();
                }
                kv3Var.n = false;
            }
        }
    }

    public final void e() {
        if (this.d == null) {
            this.O.setTranslationX(ul.T1(this.G, 0.0f, this.s));
            this.O.setTranslationY(ul.T1(this.H, this.J, this.s));
            uk5 uk5Var = this.y;
            if (uk5Var != null) {
                uk5Var.setTranslationX(ul.T1(this.G, 0.0f, this.s));
                this.y.setTranslationY(ul.T1(this.H, this.J, this.s));
            }
            if (this.Q != null) {
                this.c.invalidate();
            }
        }
    }

    @Override // android.app.Dialog
    public final void onBackPressed() {
        k97 k97Var;
        wd wdVar = this.d0;
        if (wdVar != null) {
            wdVar.dismiss();
            this.d0 = null;
            return;
        }
        if (this.c0 || (k97Var = this.N) == null || k97Var.P3()) {
            super.onBackPressed();
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.M, getContext());
        String M0 = fg6.M0(this.T ? 2131743189 : 2131743111, null);
        wd wdVar2 = alertDialog$Builder.a;
        wdVar2.S = M0;
        wdVar2.U = fg6.M0(this.T ? 2131743190 : 2131743112, null);
        alertDialog$Builder.j(fg6.M0(2131751729, null), new k5a(this, (byte) 1));
        alertDialog$Builder.g(fg6.M0(2131751556, null), new k5a(this, (byte) 2));
        this.d0 = wdVar2;
        wdVar2.show();
        TextView textView = (TextView) this.d0.f(-2);
        if (textView != null) {
            qwb.X(textView, svb.q7, null);
        }
    }

    @Override // android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        window.setWindowAnimations(R.style.DialogNoAnimation);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        p66 p66Var = this.b;
        setContentView(p66Var, layoutParams);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.height = -1;
        attributes.gravity = yt7.D1;
        attributes.dimAmount = 0.0f;
        int i = attributes.flags & (-3);
        attributes.softInputMode = 48;
        attributes.flags = (-2013069056) | i;
        boolean z = j21.a;
        attributes.flags = i | (-2013060864);
        ul.h2();
        attributes.flags |= 1152;
        window.setAttributes(attributes);
        p66Var.setSystemUiVisibility(1284);
        ul.l3(p66Var, !svb.I.o());
    }

    @Override // android.app.Dialog
    public final void show() {
        if (ul.M1(getContext())) {
            super.show();
            qd2 qd2Var = this.P;
            if (qd2Var != null) {
                qd2Var.setVisibility(4);
            }
            ul.l2(new iy9(this, qd2Var, (byte) 2), 14.0f);
            this.X = true;
            a(true, null);
            mn1 mn1Var = this.Y;
            if (mn1Var != null) {
                ul.e3(mn1Var);
                this.Y = null;
            }
            kv3 kv3Var = this.F;
            if (kv3Var != null) {
                PowerManager.WakeLock wakeLock = kv3Var.h;
                SensorManager sensorManager = kv3Var.a;
                if (kv3Var.n) {
                    return;
                }
                Sensor sensor = kv3Var.f;
                if (sensor != null) {
                    sensorManager.registerListener(kv3Var, sensor, 30000);
                }
                Sensor sensor2 = kv3Var.e;
                if (sensor2 != null) {
                    sensorManager.registerListener(kv3Var, sensor2, 30000);
                }
                Sensor sensor3 = kv3Var.d;
                if (sensor3 != null) {
                    sensorManager.registerListener(kv3Var, sensor3, 30000);
                }
                sensorManager.registerListener(kv3Var, kv3Var.c, 3);
                if (wakeLock != null && Build.MANUFACTURER.equalsIgnoreCase("samsung")) {
                    wakeLock.acquire();
                }
                kv3Var.n = true;
            }
        }
    }
}

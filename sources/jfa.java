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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class jfa extends Dialog {
    public TextView H;
    public final rz3 I;
    public float J;
    public float K;
    public boolean L;
    public float M;
    public boolean N;
    public float O;
    public bqd P;
    public hh7 Q;
    public ifa R;
    public vf2 S;
    public TextureView T;
    public boolean U;
    public final RectF V;
    public boolean W;
    public e4a X;
    public float Y;
    public float Z;
    public final Activity a;
    public g70 a0;
    public final ye6 b;
    public boolean b0;
    public final hfa c;
    public ap1 c0;
    public opd d;
    public yi2 d0;
    public r26 e;
    public final dfa e0;
    public Bitmap f;
    public float f0;
    public boolean g0;
    public BitmapShader h;
    public df h0;
    public ValueAnimator i0;
    public ValueAnimator j0;
    public Paint n;
    public Matrix r;
    public float s;
    public float w;
    public cke x;
    public ls5 y;

    public jfa(Activity activity) {
        super(activity, R.style.TransparentDialog);
        this.e = r26.e;
        this.V = new RectF();
        this.Y = 0.0f;
        this.Z = 0.0f;
        byte b = 0;
        this.e0 = new dfa(this, b);
        this.f0 = 0.0f;
        this.g0 = false;
        this.a = activity;
        an.T(getWindow());
        ye6 ye6Var = new ye6((byte) 20, activity, this);
        this.b = ye6Var;
        ye6Var.setOnClickListener(new efa(this, b));
        hfa hfaVar = new hfa(this, activity);
        this.c = hfaVar;
        hfaVar.setClipToPadding(false);
        ye6Var.addView(hfaVar, hyg.e(-1, -1, q28.D1));
        ffa ffaVar = new ffa(this, b);
        WeakHashMap weakHashMap = dme.a;
        vle.i(ye6Var, ffaVar);
        if (pwa.n0) {
            this.I = new rz3();
        }
    }

    public final void a(boolean z, dfa dfaVar) {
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
        ofFloat.addUpdateListener(new t40((byte) 8, this, z));
        this.i0.addListener(new oy((Object) this, z, (Object) dfaVar, (byte) 12));
        long j = (z || this.d0 != null) ? 520L : 330L;
        ValueAnimator valueAnimator3 = this.i0;
        c93 c93Var = c93.h;
        valueAnimator3.setInterpolator(c93Var);
        this.i0.setDuration(j);
        this.i0.start();
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(this.w, z ? 1.0f : 0.0f);
        this.j0 = ofFloat2;
        ofFloat2.addUpdateListener(new gfa(this, b));
        this.j0.addListener(new op4((byte) 27, this, z));
        this.j0.setDuration((long) (j * 1.5f));
        this.j0.setInterpolator(c93Var);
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
        ye6 ye6Var = this.b;
        if (ye6Var.getWidth() > 0) {
            vf2 vf2Var = this.S;
            if (vf2Var != null) {
                int[] iArr = new int[2];
                vf2Var.getLocationOnScreen(iArr);
                float f = iArr[0] - this.e.a;
                int width = ye6Var.getWidth();
                r26 r26Var = this.e;
                this.J = f - ((((width - r26Var.a) - r26Var.c) - this.S.getWidth()) / 2.0f);
                float f2 = iArr[1] - this.e.b;
                int height = ye6Var.getHeight();
                r26 r26Var2 = this.e;
                this.K = jl4.y(((height - r26Var2.b) - r26Var2.d) - this.S.getHeight(), this.O, 2.0f, f2);
                if (!this.N) {
                    this.N = true;
                    float i = (Utilities.i((this.S.getHeight() / 2.0f) + iArr[1], ye6Var.getHeight() * 0.7f, ye6Var.getHeight() * 0.3f) - (this.S.getHeight() / 2.0f)) - ((ye6Var.getHeight() - this.S.getHeight()) / 2.0f);
                    this.M = i;
                    if (this.W) {
                        this.M = 0.0f;
                    } else {
                        this.M = an.V1(0.0f, i, 0.78f);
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
        ifa ifaVar;
        if (this.g0) {
            return;
        }
        df dfVar = this.h0;
        if (dfVar != null) {
            dfVar.dismiss();
            this.h0 = null;
        }
        byte b = 1;
        this.g0 = true;
        ls5 ls5Var = this.y;
        if (ls5Var != null) {
            ls5Var.f(true);
        }
        cke ckeVar = this.x;
        if (ckeVar != null) {
            ckeVar.f0();
            this.x.l0();
            this.x = null;
        }
        if (!this.W && (ifaVar = this.R) != null && ifaVar.getSeekBarWaveform() != null) {
            zfa seekBarWaveform = this.R.getSeekBarWaveform();
            seekBarWaveform.L = this.s;
            vf2 vf2Var = seekBarWaveform.n;
            if (vf2Var != null) {
                vf2Var.invalidate();
            }
        }
        this.L = false;
        d();
        a(false, new dfa(this, (byte) 3));
        ye6 ye6Var = this.b;
        ye6Var.invalidate();
        yi2 yi2Var = this.d0;
        if (yi2Var != null) {
            vf2 vf2Var2 = this.S;
            if (vf2Var2 != null) {
                vf2Var2.Nb = true;
            }
            an.h3(yi2Var);
            this.d0 = null;
            opd opdVar = new opd(this.a, null);
            this.d = opdVar;
            ye6Var.addView(opdVar, hyg.e(-1, -1, q28.D1));
            opd opdVar2 = this.d;
            ifa ifaVar2 = this.R;
            dfa dfaVar = new dfa(this, b);
            mpd mpdVar = opdVar2.a;
            if (mpdVar != null) {
                mpdVar.b(1.5f, ifaVar2, dfaVar);
                Choreographer.getInstance().postFrameCallback(opdVar2.b);
            } else {
                npd npdVar = new npd(ifaVar2, dfaVar);
                npdVar.g = 1.5f;
                opdVar2.c.add(npdVar);
            }
            WindowManager.LayoutParams attributes = getWindow().getAttributes();
            attributes.flags |= 16;
            getWindow().setAttributes(attributes);
        }
        rz3 rz3Var = this.I;
        if (rz3Var != null) {
            PowerManager.WakeLock wakeLock = rz3Var.h;
            SensorManager sensorManager = rz3Var.a;
            if (rz3Var.n) {
                Sensor sensor = rz3Var.f;
                if (sensor != null) {
                    sensorManager.unregisterListener(rz3Var, sensor);
                }
                Sensor sensor2 = rz3Var.e;
                if (sensor2 != null) {
                    sensorManager.unregisterListener(rz3Var, sensor2);
                }
                Sensor sensor3 = rz3Var.d;
                if (sensor3 != null) {
                    sensorManager.unregisterListener(rz3Var, sensor3);
                }
                sensorManager.unregisterListener(rz3Var, rz3Var.c);
                if (wakeLock != null && wakeLock.isHeld()) {
                    wakeLock.release();
                }
                rz3Var.n = false;
            }
        }
    }

    public final void e() {
        if (this.d == null) {
            this.R.setTranslationX(an.V1(this.J, 0.0f, this.s));
            this.R.setTranslationY(an.V1(this.K, this.M, this.s));
            ls5 ls5Var = this.y;
            if (ls5Var != null) {
                ls5Var.setTranslationX(an.V1(this.J, 0.0f, this.s));
                this.y.setTranslationY(an.V1(this.K, this.M, this.s));
            }
            if (this.T != null) {
                this.c.invalidate();
            }
        }
    }

    @Override // android.app.Dialog
    public final void onBackPressed() {
        hh7 hh7Var;
        df dfVar = this.h0;
        if (dfVar != null) {
            dfVar.dismiss();
            this.h0 = null;
            return;
        }
        if (this.g0 || (hh7Var = this.Q) == null || hh7Var.a4()) {
            super.onBackPressed();
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.P, getContext());
        String M0 = oo6.M0(this.W ? 2131743041 : 2131742963, null);
        df dfVar2 = alertDialog$Builder.a;
        dfVar2.V = M0;
        dfVar2.X = oo6.M0(this.W ? 2131743042 : 2131742964, null);
        alertDialog$Builder.j(oo6.M0(2131751694, null), new ffa(this, (byte) 1));
        alertDialog$Builder.g(oo6.M0(2131751521, null), new ffa(this, (byte) 2));
        this.h0 = dfVar2;
        dfVar2.show();
        TextView textView = (TextView) this.h0.d(-2);
        if (textView != null) {
            hrd.X(textView, fqd.k7, null);
        }
    }

    @Override // android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        window.setWindowAnimations(R.style.DialogNoAnimation);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        ye6 ye6Var = this.b;
        setContentView(ye6Var, layoutParams);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.height = -1;
        attributes.gravity = q28.D1;
        attributes.dimAmount = 0.0f;
        int i = attributes.flags & (-3);
        attributes.softInputMode = 48;
        attributes.flags = (-2013069056) | i;
        boolean z = z31.a;
        attributes.flags = i | (-2013060864);
        an.j2();
        attributes.flags |= 1152;
        window.setAttributes(attributes);
        ye6Var.setSystemUiVisibility(1284);
        an.o3(ye6Var, !fqd.I.o());
    }

    @Override // android.app.Dialog
    public final void show() {
        if (an.O1(getContext())) {
            super.show();
            vf2 vf2Var = this.S;
            if (vf2Var != null) {
                vf2Var.setVisibility(4);
            }
            an.n2(new qt9(this, vf2Var, (byte) 7), 14.0f);
            this.b0 = true;
            a(true, null);
            ap1 ap1Var = this.c0;
            if (ap1Var != null) {
                an.h3(ap1Var);
                this.c0 = null;
            }
            rz3 rz3Var = this.I;
            if (rz3Var != null) {
                PowerManager.WakeLock wakeLock = rz3Var.h;
                SensorManager sensorManager = rz3Var.a;
                if (rz3Var.n) {
                    return;
                }
                Sensor sensor = rz3Var.f;
                if (sensor != null) {
                    sensorManager.registerListener(rz3Var, sensor, 30000);
                }
                Sensor sensor2 = rz3Var.e;
                if (sensor2 != null) {
                    sensorManager.registerListener(rz3Var, sensor2, 30000);
                }
                Sensor sensor3 = rz3Var.d;
                if (sensor3 != null) {
                    sensorManager.registerListener(rz3Var, sensor3, 30000);
                }
                sensorManager.registerListener(rz3Var, rz3Var.c, 3);
                if (wakeLock != null && Build.MANUFACTURER.equalsIgnoreCase("samsung")) {
                    wakeLock.acquire();
                }
                rz3Var.n = true;
            }
        }
    }
}

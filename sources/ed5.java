// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Shader;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.animation.OvershootInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.voip.VoIPService;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ed5 extends FrameLayout implements fq7, VoIPService.StateListener {
    public float H;
    public final int I;
    public final p39 J;
    public final n39 K;
    public boolean L;
    public final dd5[] M;
    public boolean N;
    public float O;
    public float P;
    public final OvershootInterpolator Q;
    public float R;
    public final Paint a;
    public final yl0 b;
    public final yl0 c;
    public float d;
    public float e;
    public float f;
    public dd5 h;
    public dd5 n;
    public float r;
    public boolean s;
    public float w;
    public final LinearGradient x;
    public final Matrix y;

    public ed5(Context context, int i) {
        super(context);
        this.a = new Paint(1);
        this.b = new yl0(8);
        this.c = new yl0(9);
        this.r = 1.0f;
        this.y = new Matrix();
        this.H = 0.0f;
        this.M = new dd5[4];
        this.Q = new OvershootInterpolator();
        this.I = i;
        for (int i2 = 0; i2 < 4; i2++) {
            this.M[i2] = new dd5(i2);
        }
        this.b.b = pm.M(37.0f);
        this.b.a = pm.M(32.0f);
        this.c.b = pm.M(37.0f);
        this.c.a = pm.M(32.0f);
        this.b.b();
        this.c.b();
        n39 n39Var = new n39(R.raw.voice_outlined, pm.M(22.0f), pm.M(30.0f), true, null);
        this.K = n39Var;
        setWillNotDraw(false);
        p39 p39Var = new p39(context);
        this.J = p39Var;
        p39Var.setAnimation(n39Var);
        p39Var.setScaleType(ImageView.ScaleType.CENTER);
        addView(p39Var);
        this.x = new LinearGradient(0.0f, 0.0f, pm.M(350.0f), 0.0f, new int[]{-2801343, -561538, 0}, new float[]{0.0f, 0.4f, 1.0f}, Shader.TileMode.CLAMP);
    }

    private void setAmplitude(double d) {
        float min = (float) (Math.min(8500.0d, d) / 8500.0d);
        this.e = min;
        this.f = (min - this.d) / 265.0f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a() {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance == null || sharedInstance.groupCall == null) {
            return;
        }
        int callState = sharedInstance.getCallState();
        if (callState == 1 || callState == 2 || callState == 6 || callState == 5) {
            setState(2);
            return;
        }
        pwb pwbVar = (pwb) sharedInstance.groupCall.d.f(sharedInstance.getSelfId());
        if (pwbVar == null || pwbVar.can_self_unmute || !pwbVar.muted || lc2.w(14, sharedInstance.getChat())) {
            setState(sharedInstance.isMicMute() ? 1 : 0);
            return;
        }
        if (!sharedInstance.isMicMute()) {
            sharedInstance.setMicMute(true, false, false);
        }
        setState(3);
        long uptimeMillis = SystemClock.uptimeMillis();
        MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
        if (getParent() != null) {
            ((View) getParent()).dispatchTouchEvent(obtain);
        }
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == jq7.W4) {
            setAmplitude(((Float) objArr[0]).floatValue() * 4000.0f);
        } else if (i == jq7.x2) {
            a();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        setAmplitude(0.0d);
        jq7.e().b(this, jq7.W4);
        jq7.f(this.I).b(this, jq7.x2);
        boolean z = VoIPService.getSharedInstance() != null && VoIPService.getSharedInstance().isMicMute();
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().registerStateListener(this);
        }
        int i = z ? 13 : 24;
        n39 n39Var = this.K;
        n39Var.L(i);
        n39Var.J(n39Var.f - 1, false, true);
        a();
    }

    @Override // org.telegram.messenger.voip.VoIPService.StateListener
    public final void onAudioSettingsChanged() {
        boolean z = VoIPService.getSharedInstance() != null && VoIPService.getSharedInstance().isMicMute();
        int i = z ? 13 : 24;
        n39 n39Var = this.K;
        if (n39Var.L(i)) {
            if (z) {
                n39Var.I(0);
            } else {
                n39Var.I(12);
            }
        }
        this.J.d();
        a();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        jq7.e().n(this, jq7.W4);
        jq7.f(this.I).n(this, jq7.x2);
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().unregisterStateListener(this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01df  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01f6  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0245  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x024e  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x023c  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x01e8  */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v18 */
    /* JADX WARN: Type inference failed for: r10v2, types: [android.graphics.Shader, boolean[]] */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onDraw(Canvas canvas) {
        float f;
        int i;
        float f2;
        int i2;
        float f3;
        super.onDraw(canvas);
        if (getAlpha() != 0.0f) {
            int i3 = 1;
            float measuredWidth = getMeasuredWidth() >> 1;
            float measuredHeight = getMeasuredHeight() >> 1;
            boolean z = this.N;
            float f4 = this.O;
            if (z) {
                if (f4 != 1.0f) {
                    f4 += 0.10666667f;
                    this.O = f4;
                    if (f4 > 1.0f) {
                        this.O = 1.0f;
                        f4 = 1.0f;
                    }
                }
            } else if (f4 != 0.0f) {
                f4 -= 0.10666667f;
                this.O = f4;
                if (f4 < 0.0f) {
                    this.O = 0.0f;
                    f4 = 0.0f;
                }
            }
            float interpolation = q33.f.getInterpolation(f4) * 0.1f;
            float f5 = interpolation + 1.0f;
            p39 p39Var = this.J;
            p39Var.setScaleY(f5);
            p39Var.setScaleX(f5);
            float f6 = this.e;
            float f7 = this.d;
            if (f6 != f7) {
                float f8 = this.f;
                float f9 = (16.0f * f8) + f7;
                this.d = f9;
                if (f8 > 0.0f) {
                    if (f9 > f6) {
                        this.d = f6;
                    }
                } else if (f9 < f6) {
                    this.d = f6;
                }
            }
            ?? r10 = 0;
            if (this.n != null) {
                float f10 = this.r + 0.064f;
                this.r = f10;
                if (f10 > 1.0f) {
                    this.r = 1.0f;
                    this.n = null;
                }
            }
            boolean z2 = this.s;
            float f11 = this.w;
            if (z2) {
                if (f11 != 1.0f) {
                    float f12 = f11 + 0.045714285f;
                    this.w = f12;
                    if (f12 > 1.0f) {
                        this.w = 1.0f;
                    }
                    if (this.L) {
                        invalidate();
                    }
                }
            } else if (f11 != 0.0f) {
                float f13 = f11 - 0.045714285f;
                this.w = f13;
                if (f13 < 0.0f) {
                    this.w = 0.0f;
                }
            }
            int i4 = this.h.i;
            int i5 = 3;
            int i6 = 2;
            boolean z3 = (i4 == 3 || i4 == 2) ? false : true;
            float f14 = this.H;
            if (z3) {
                if (f14 != 1.0f) {
                    f14 += 0.045714285f;
                    this.H = f14;
                    if (f14 > 1.0f) {
                        this.H = 1.0f;
                        f14 = 1.0f;
                    }
                }
            } else if (f14 != 0.0f) {
                f14 -= 0.045714285f;
                this.H = f14;
                if (f14 < 0.0f) {
                    this.H = 0.0f;
                    f14 = 0.0f;
                }
            }
            float interpolation2 = (this.Q.getInterpolation(f14) * 0.35f) + 0.65f;
            float f15 = this.d;
            yl0 yl0Var = this.b;
            float f16 = 1.0f;
            yl0Var.e(f15, 0.8f);
            float f17 = this.d;
            float f18 = 0.0f;
            yl0 yl0Var2 = this.c;
            yl0Var2.e(f17, 0.8f);
            int i7 = 0;
            while (i7 < i5) {
                Paint paint = this.a;
                if (i7 == 0) {
                    dd5 dd5Var = this.n;
                    if (dd5Var == null) {
                        i = i6;
                        f2 = f16;
                        i2 = i3;
                    } else {
                        if (this.w != f16) {
                            f = f16 - this.r;
                            dd5Var.a(this.d);
                            dd5 dd5Var2 = this.n;
                            if (dd5Var2.i == i6) {
                                paint.setShader(r10);
                                paint.setColor(eve.v0(r10, eve.Kh, false));
                            } else {
                                paint.setShader(dd5Var2.g);
                            }
                            yl0Var.b = pm.M(40.0f);
                            yl0Var.a = pm.M(32.0f);
                            yl0Var2.b = pm.M(38.0f);
                            yl0Var2.a = pm.M(33.0f);
                            float f19 = this.w;
                            float f20 = 76.0f * f;
                            if (i7 != i6) {
                                paint.setAlpha((int) ((f16 - f19) * f20));
                            } else {
                                paint.setAlpha((int) (f19 * f20));
                            }
                            if (this.H != 0.0f) {
                                f3 = 32.0f;
                                f2 = f16;
                                float min = Math.min((f2 - this.P) * sr2.i(this.d, 0.3f, f2, interpolation), 1.3f) * interpolation2;
                                canvas.save();
                                canvas.scale(min, min, measuredWidth, measuredHeight);
                                yl0Var.a(measuredWidth, measuredHeight, canvas, paint);
                                canvas.restore();
                                float min2 = Math.min((f2 - this.P) * sr2.i(this.d, 0.26f, f2, interpolation), 1.3f) * interpolation2;
                                canvas.save();
                                canvas.scale(min2, min2, measuredWidth, measuredHeight);
                                yl0Var2.a(measuredWidth, measuredHeight, canvas, paint);
                                canvas.restore();
                            } else {
                                f3 = 32.0f;
                                f2 = f16;
                            }
                            i = 2;
                            if (i7 == 2) {
                                paint.setAlpha((int) (this.w * 255.0f));
                                i2 = 1;
                            } else {
                                i2 = 1;
                                if (i7 == 1) {
                                    paint.setAlpha((int) (f * 255.0f));
                                } else {
                                    paint.setAlpha(jq7.d4);
                                }
                            }
                            canvas.save();
                            canvas.scale(f5, f5, measuredWidth, measuredHeight);
                            canvas.drawCircle(measuredWidth, measuredHeight, pm.M(f3), paint);
                            canvas.restore();
                        }
                        i = i6;
                        f2 = f16;
                        i2 = 1;
                    }
                } else if (i7 == i3) {
                    dd5 dd5Var3 = this.h;
                    if (dd5Var3 == null) {
                        return;
                    }
                    if (this.w != f16) {
                        float f21 = this.n != null ? this.r : f16;
                        dd5Var3.a(this.d);
                        dd5 dd5Var4 = this.h;
                        if (dd5Var4.i == i6) {
                            paint.setShader(r10);
                            paint.setColor(eve.v0(r10, eve.Kh, false));
                        } else {
                            paint.setShader(dd5Var4.g);
                        }
                        f = f21;
                        yl0Var.b = pm.M(40.0f);
                        yl0Var.a = pm.M(32.0f);
                        yl0Var2.b = pm.M(38.0f);
                        yl0Var2.a = pm.M(33.0f);
                        float f192 = this.w;
                        float f202 = 76.0f * f;
                        if (i7 != i6) {
                        }
                        if (this.H != 0.0f) {
                        }
                        i = 2;
                        if (i7 == 2) {
                        }
                        canvas.save();
                        canvas.scale(f5, f5, measuredWidth, measuredHeight);
                        canvas.drawCircle(measuredWidth, measuredHeight, pm.M(f3), paint);
                        canvas.restore();
                    }
                    i = i6;
                    f2 = f16;
                    i2 = 1;
                } else {
                    if (this.w != f18) {
                        paint.setColor(-65536);
                        Matrix matrix = this.y;
                        matrix.reset();
                        matrix.postTranslate((f16 - this.w) * (-pm.M(250.0f)), f18);
                        matrix.postRotate(this.R, measuredWidth, measuredHeight);
                        LinearGradient linearGradient = this.x;
                        linearGradient.setLocalMatrix(matrix);
                        paint.setShader(linearGradient);
                        f = f16;
                        yl0Var.b = pm.M(40.0f);
                        yl0Var.a = pm.M(32.0f);
                        yl0Var2.b = pm.M(38.0f);
                        yl0Var2.a = pm.M(33.0f);
                        float f1922 = this.w;
                        float f2022 = 76.0f * f;
                        if (i7 != i6) {
                        }
                        if (this.H != 0.0f) {
                        }
                        i = 2;
                        if (i7 == 2) {
                        }
                        canvas.save();
                        canvas.scale(f5, f5, measuredWidth, measuredHeight);
                        canvas.drawCircle(measuredWidth, measuredHeight, pm.M(f3), paint);
                        canvas.restore();
                    }
                    i = i6;
                    f2 = f16;
                    i2 = 1;
                }
                i7++;
                f16 = f2;
                i3 = i2;
                r10 = 0;
                i5 = 3;
                f18 = 0.0f;
                i6 = i;
            }
            if (this.L || this.H <= 0.0f) {
                return;
            }
            invalidate();
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        ad5 ad5Var = ad5.i0;
        if (ad5Var != null) {
            accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, md6.M0(ad5Var.y ? 2131754897 : 2131754811, null)));
        }
    }

    @Override // org.telegram.messenger.voip.VoIPService.StateListener
    public final void onStateChanged(int i) {
        a();
    }

    public void setPinnedProgress(float f) {
        this.P = f;
    }

    public void setPressedState(boolean z) {
        this.N = z;
    }

    public void setRemoveAngle(double d) {
        this.R = (float) d;
    }

    public void setState(int i) {
        dd5 dd5Var = this.h;
        if (dd5Var == null || dd5Var.i != i) {
            this.n = dd5Var;
            dd5 dd5Var2 = this.M[i];
            this.h = dd5Var2;
            float f = 0.0f;
            if (dd5Var != null) {
                this.r = 0.0f;
            } else {
                this.r = 1.0f;
                int i2 = dd5Var2.i;
                if (i2 != 3 && i2 != 2) {
                    f = 1.0f;
                }
                this.H = f;
            }
            VoIPService sharedInstance = VoIPService.getSharedInstance();
            String M0 = (sharedInstance == null || !lc2.W(sharedInstance.getChat())) ? md6.M0(2131742652, null) : md6.M0(2131742793, null);
            if (i == 0) {
                StringBuilder l = b50.l(M0, ", ");
                l.append(md6.M0(2131742579, null));
                M0 = l.toString();
            } else if (i == 2) {
                StringBuilder l2 = b50.l(M0, ", ");
                l2.append(md6.M0(2131751732, null));
                M0 = l2.toString();
            } else if (i == 3) {
                StringBuilder l3 = b50.l(M0, ", ");
                l3.append(md6.M0(2131742638, null));
                M0 = l3.toString();
            }
            setContentDescription(M0);
            invalidate();
        }
    }

    @Override // org.telegram.messenger.voip.VoIPService.StateListener
    public final void onCameraFirstFrameAvailable() {
    }

    @Override // org.telegram.messenger.voip.VoIPService.StateListener
    public final void onCameraSwitch(boolean z) {
    }

    @Override // org.telegram.messenger.voip.VoIPService.StateListener
    public final void onScreenOnChange(boolean z) {
    }

    @Override // org.telegram.messenger.voip.VoIPService.StateListener
    public final void onSignalBarsCountChanged(int i) {
    }

    @Override // org.telegram.messenger.voip.VoIPService.StateListener
    public final void onVideoAvailableChange(boolean z) {
    }

    @Override // org.telegram.messenger.voip.VoIPService.StateListener
    public final void onMediaStateUpdated(int i, int i2) {
    }
}

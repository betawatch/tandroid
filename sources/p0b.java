// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.ShapeDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.animation.AccelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class p0b extends FrameLayout implements fq7 {
    public static final AccelerateInterpolator R = new AccelerateInterpolator(0.5f);
    public boolean H;
    public final int I;
    public final boolean J;
    public boolean K;
    public final float L;
    public boolean M;
    public final ImageView N;
    public int O;
    public boolean P;
    public final ave Q;
    public final o0b a;
    public final ln8 b;
    public dsb c;
    public o6a d;
    public Object e;
    public String f;
    public final TextView h;
    public float n;
    public boolean r;
    public long s;
    public boolean w;
    public float x;
    public long y;

    public p0b(ave aveVar, Context context, boolean z) {
        super(context);
        this.n = 1.0f;
        this.I = yhf.w0;
        this.L = 1.0f;
        this.Q = aveVar;
        this.J = z;
        o0b o0bVar = new o0b(this, aveVar);
        this.a = o0bVar;
        o0bVar.V0 = true;
        o0bVar.C1 = true;
        o0bVar.k0(1);
        TextView textView = new TextView(context);
        this.h = textView;
        textView.setTextSize(1, 16.0f);
        new Paint(1).setColor(eve.v0(null, eve.xi, false));
        ln8 ln8Var = new ln8(1, null, context);
        this.b = ln8Var;
        ln8Var.setImageReceiver(o0bVar);
        ln8Var.setPadding(pm.M(4.0f), pm.M(4.0f), pm.M(4.0f), pm.M(4.0f));
        ln8Var.setImageReceiver(o0bVar);
        addView(ln8Var, f2i.d(24, 24.0f, 81, 0.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.N = imageView;
        imageView.setImageResource(R.drawable.mini_more_dots);
        imageView.setPadding(pm.M(2.0f), pm.M(2.0f), pm.M(2.0f), pm.M(2.0f));
        int M = pm.M(12.0f);
        int i = eve.k5;
        ShapeDrawable Z = eve.Z(M, eve.u0(i, aveVar));
        bwe M2 = fwe.M(i);
        imageView.setBackground(Z);
        fwe.j(imageView, Z, M2, null, aveVar);
        imageView.setAlpha(0.0f);
        addView(imageView, f2i.e(-2, -2, 5));
        setFocusable(true);
    }

    public final void a(boolean z) {
        ImageView imageView = this.N;
        if (z) {
            imageView.animate().alpha(0.0f).scaleX(0.4f).scaleY(0.4f).setDuration(200L).setInterpolator(q33.f).start();
        } else {
            imageView.setAlpha(0.0f);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x00bb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(Canvas canvas, ViewGroup viewGroup) {
        boolean z = this.r;
        float f = this.L;
        o0b o0bVar = this.a;
        if (!z) {
            boolean z2 = this.w;
            float f2 = this.x;
            if (!z2) {
            }
            int min = Math.min(pm.M(66.0f), Math.min(getMeasuredHeight(), getMeasuredWidth()));
            float measuredWidth = getMeasuredWidth() >> 1;
            float f3 = min;
            float f4 = f3 / 2.0f;
            float measuredHeight = getMeasuredHeight() >> 1;
            o0bVar.g0(measuredWidth - f4, measuredHeight - f4, f3, f3);
            o0bVar.setAlpha(this.n * f);
            if (this.x != 1.0f) {
                o0bVar.g(canvas);
                return;
            }
            canvas.save();
            float f5 = this.x;
            canvas.scale(f5, f5, measuredWidth, measuredHeight);
            o0bVar.g(canvas);
            canvas.restore();
            return;
        }
        long currentTimeMillis = System.currentTimeMillis();
        long j = currentTimeMillis - this.s;
        this.s = currentTimeMillis;
        if (this.r) {
            long j2 = this.y + j;
            this.y = j2;
            if (j2 > 1050) {
                this.y = 1050L;
                j2 = 1050;
            }
            float interpolation = (R.getInterpolation(j2 / 150.0f) * 0.5f) + 0.5f;
            this.n = interpolation;
            if (interpolation >= 1.0f) {
                this.r = false;
                this.n = 1.0f;
                interpolation = 1.0f;
            }
            o0bVar.setAlpha(interpolation * f);
        } else {
            if (this.w) {
                float f6 = this.x;
                if (f6 != 0.8f) {
                    float f7 = f6 - (j / 400.0f);
                    this.x = f7;
                    if (f7 < 0.8f) {
                        this.x = 0.8f;
                    }
                }
            }
            float f8 = (j / 400.0f) + this.x;
            this.x = f8;
            if (f8 > 1.0f) {
                this.x = 1.0f;
            }
        }
        viewGroup.invalidate();
        int min2 = Math.min(pm.M(66.0f), Math.min(getMeasuredHeight(), getMeasuredWidth()));
        float measuredWidth2 = getMeasuredWidth() >> 1;
        float f32 = min2;
        float f42 = f32 / 2.0f;
        float measuredHeight2 = getMeasuredHeight() >> 1;
        o0bVar.g0(measuredWidth2 - f42, measuredHeight2 - f42, f32, f32);
        o0bVar.setAlpha(this.n * f);
        if (this.x != 1.0f) {
        }
    }

    public final void c(boolean z) {
        ImageView imageView = this.N;
        if (!z) {
            imageView.setAlpha(1.0f);
            imageView.setScaleX(1.0f);
            imageView.setScaleY(1.0f);
        } else {
            imageView.setAlpha(0.0f);
            imageView.setScaleX(0.4f);
            imageView.setScaleY(0.4f);
            imageView.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(200L).setInterpolator(q33.f).start();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0223  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x022f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d(dsb dsbVar, o6a o6aVar, Object obj, String str, boolean z, boolean z2) {
        int i;
        float f;
        boolean z3;
        boolean z4;
        int[] iArr;
        TextView textView;
        int i2;
        this.f = str;
        this.K = n57.k4(dsbVar);
        this.P = false;
        o0b o0bVar = this.a;
        o0bVar.r1 = null;
        this.O = 0;
        int M = pm.M(12.0f);
        int i3 = eve.k5;
        fwe.B(this.N, eve.Z(M, eve.v0(null, i3, false)), fwe.M(i3), null);
        if (z2) {
            c(false);
        } else {
            a(false);
        }
        if (this.K) {
            int v0 = eve.v0(null, eve.X5, false);
            ln8 ln8Var = this.b;
            ln8Var.setColor(v0);
            ln8Var.L = true;
            ln8Var.M = false;
            ln8Var.invalidate();
        }
        TextView textView2 = this.h;
        if (o6aVar != null) {
            this.d = o6aVar;
            if (o6aVar.c) {
                i2 = 4;
                iArr = null;
                textView = textView2;
                o0bVar.X(vo5.g(o6aVar.a), "80_80", null, null, iuh.b(eve.c5), 0L, o6aVar.e ? "tgs" : null, 0, 1);
            } else {
                iArr = null;
                textView = textView2;
                i2 = 4;
                o0bVar.X(null, null, null, null, iuh.b(eve.c5), 0L, o6aVar.e ? "tgs" : null, 0, 1);
            }
            if (str != null) {
                TextView textView3 = textView;
                textView3.setText(lw3.m(str, textView.getPaint().getFontMetricsInt(), false, iArr, 0));
                textView3.setVisibility(0);
            } else {
                textView.setVisibility(i2);
            }
        } else if (dsbVar != null) {
            this.c = dsbVar;
            this.e = obj;
            qnc y = sc4.y(dsbVar.thumbs, 90, false, null, false);
            boolean z5 = this.J;
            if (z5) {
                i = eve.W6;
                f = 0.2f;
            } else {
                i = eve.U6;
                f = 1.0f;
            }
            ave aveVar = this.Q;
            aeb e = iuh.e(dsbVar, i, f, aveVar);
            String str2 = z5 ? "66_66_pcache_compress" : "66_66";
            if (n57.P4(dsbVar)) {
                o0bVar.r1 = eve.m0(aveVar);
            }
            if (n57.p(dsbVar)) {
                if (z5) {
                    z4 = true;
                    this.P = true;
                } else {
                    z4 = true;
                }
                if (e != null) {
                    o0bVar.W(vo5.b(dsbVar), str2, vo5.c(y, dsbVar), null, null, null, e, 0L, null, this.e, 1);
                    z3 = z4;
                } else if (y != null) {
                    z3 = z4;
                    o0bVar.Z(vo5.b(dsbVar), str2, vo5.c(y, dsbVar), null, null, this.e, 1);
                } else {
                    z3 = z4;
                    o0bVar.b0(vo5.b(dsbVar), str2, null, null, this.e, 1);
                }
            } else {
                z3 = true;
                if (e != null) {
                    if (y != null) {
                        o0bVar.b0(vo5.c(y, dsbVar), str2, e, "webp", this.e, 1);
                    } else {
                        o0bVar.b0(vo5.b(dsbVar), str2, e, "webp", this.e, 1);
                    }
                } else if (y != null) {
                    o0bVar.b0(vo5.c(y, dsbVar), str2, null, "webp", this.e, 1);
                } else {
                    o0bVar.b0(vo5.b(dsbVar), str2, null, "webp", this.e, 1);
                }
            }
            if (str != null) {
                textView2.setText(lw3.m(str, textView2.getPaint().getFontMetricsInt(), false, null, 0));
                textView2.setVisibility(0);
            } else if (z) {
                int i4 = 0;
                while (true) {
                    if (i4 >= dsbVar.attributes.size()) {
                        break;
                    }
                    esb esbVar = dsbVar.attributes.get(i4);
                    if (esbVar instanceof msb) {
                        String str3 = esbVar.alt;
                        if (str3 != null && str3.length() > 0) {
                            textView2.setText(lw3.m(esbVar.alt, textView2.getPaint().getFontMetricsInt(), false, null, 0));
                        }
                    } else {
                        i4++;
                    }
                }
                String str4 = (String) ut6.e0(this.I).g0.f(this.c.id);
                if (str4 == null) {
                    str4 = "";
                }
                textView2.setText(lw3.m(str4, textView2.getPaint().getFontMetricsInt(), false, null, 0));
                textView2.setVisibility(0);
            } else {
                textView2.setVisibility(4);
            }
            e(false);
            o0bVar.setAlpha(this.n * this.L);
            if (this.P) {
                o0bVar.n0(this);
                return;
            } else {
                o0bVar.N0 = z3;
                o0bVar.n0((View) getParent());
                return;
            }
        }
        z3 = true;
        e(false);
        o0bVar.setAlpha(this.n * this.L);
        if (this.P) {
        }
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == jq7.o5) {
            e(true);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        if (!this.P) {
            b(canvas, this);
        }
        super.dispatchDraw(canvas);
    }

    public final void e(boolean z) {
        if (this.K) {
            this.M = true;
        } else {
            this.M = false;
        }
        ln8 ln8Var = this.b;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) ln8Var.getLayoutParams();
        if (yhf.h(this.I).p()) {
            int M = pm.M(16.0f);
            layoutParams.width = M;
            layoutParams.height = M;
            layoutParams.gravity = 85;
            layoutParams.bottomMargin = pm.M(8.0f);
            layoutParams.rightMargin = pm.M(8.0f);
            ln8Var.setPadding(pm.M(1.0f), pm.M(1.0f), pm.M(1.0f), pm.M(1.0f));
        } else {
            int M2 = pm.M(24.0f);
            layoutParams.width = M2;
            layoutParams.height = M2;
            layoutParams.gravity = 81;
            layoutParams.rightMargin = 0;
            layoutParams.bottomMargin = pm.M(8.0f);
            ln8Var.setPadding(pm.M(4.0f), pm.M(4.0f), pm.M(4.0f), pm.M(4.0f));
        }
        ln8Var.setLocked(!yhf.h(r4).p());
        pm.Y3(ln8Var, this.M, 0.9f, true, z);
        invalidate();
    }

    public String getEmoji() {
        return this.f;
    }

    public ImageReceiver getImageView() {
        return this.a;
    }

    public Object getParentObject() {
        return this.e;
    }

    public j57 getSendAnimationData() {
        o0b o0bVar = this.a;
        if (!o0bVar.D()) {
            return null;
        }
        j57 j57Var = new j57();
        getLocationInWindow(new int[2]);
        j57Var.a = o0bVar.q() + r2[0];
        j57Var.b = o0bVar.r() + r2[1];
        j57Var.c = o0bVar.Q0;
        return j57Var;
    }

    public dsb getSticker() {
        return this.c;
    }

    public o6a getStickerPath() {
        o6a o6aVar = this.d;
        if (o6aVar == null || !o6aVar.c) {
            return null;
        }
        return o6aVar;
    }

    @Override // android.view.View
    public final void invalidate() {
        if (this.P && getParent() != null) {
            ((View) getParent()).invalidate();
        }
        this.h.invalidate();
        super.invalidate();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        boolean z = this.P;
        o0b o0bVar = this.a;
        if (z) {
            o0bVar.N0 = true;
            o0bVar.n0((View) getParent());
        } else {
            o0bVar.n0(this);
        }
        o0bVar.H();
        jq7.f(this.I).b(this, jq7.o5);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.a.J();
        jq7.f(this.I).n(this, jq7.o5);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        String M0 = md6.M0(2131753889, null);
        if (this.c != null) {
            int i = 0;
            while (true) {
                if (i >= this.c.attributes.size()) {
                    break;
                }
                esb esbVar = this.c.attributes.get(i);
                if (esbVar instanceof msb) {
                    String str = esbVar.alt;
                    if (str != null && str.length() > 0) {
                        String str2 = esbVar.alt;
                        TextView textView = this.h;
                        textView.setText(lw3.m(str2, textView.getPaint().getFontMetricsInt(), false, null, 0));
                        M0 = tm6.r(esbVar.alt, " ", M0, new StringBuilder());
                    }
                } else {
                    i++;
                }
            }
        }
        accessibilityNodeInfo.setContentDescription(M0);
        accessibilityNodeInfo.setEnabled(true);
    }

    public void setRecent(boolean z) {
        this.H = z;
    }

    public void setScaled(boolean z) {
        this.w = z;
        this.s = System.currentTimeMillis();
        invalidate();
    }

    public void setSticker(o6a o6aVar) {
        String str = o6aVar.b;
        d(null, o6aVar, null, str, str != null, false);
    }
}

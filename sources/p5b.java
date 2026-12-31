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
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public class p5b extends FrameLayout implements ss7, sb9 {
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
    public final wue Q;
    public final o5b a;
    public final lq8 b;
    public TLRPC.Document c;
    public bba d;
    public Object e;
    public String f;
    public final TextView h;
    public float n;
    public boolean r;
    public long s;
    public boolean w;
    public float x;
    public long y;

    public p5b(wue wueVar, Context context, boolean z) {
        super(context);
        this.n = 1.0f;
        this.I = zhf.w0;
        this.L = 1.0f;
        this.Q = wueVar;
        this.J = z;
        o5b o5bVar = new o5b(this, wueVar);
        this.a = o5bVar;
        o5bVar.V0 = true;
        o5bVar.C1 = true;
        o5bVar.k0(1);
        TextView textView = new TextView(context);
        this.h = textView;
        textView.setTextSize(1, 16.0f);
        new Paint(1).setColor(ave.v0(null, ave.xi, false));
        lq8 lq8Var = new lq8(1, null, context);
        this.b = lq8Var;
        lq8Var.setImageReceiver(o5bVar);
        lq8Var.setPadding(pm.M(4.0f), pm.M(4.0f), pm.M(4.0f), pm.M(4.0f));
        lq8Var.setImageReceiver(o5bVar);
        addView(lq8Var, g2i.d(24, 24.0f, 81, 0.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.N = imageView;
        imageView.setImageResource(R.drawable.mini_more_dots);
        imageView.setPadding(pm.M(2.0f), pm.M(2.0f), pm.M(2.0f), pm.M(2.0f));
        int M = pm.M(12.0f);
        int i = ave.k5;
        ShapeDrawable Z = ave.Z(M, ave.u0(i, wueVar));
        xve M2 = bwe.M(i);
        imageView.setBackground(Z);
        bwe.j(imageView, Z, M2, null, wueVar);
        imageView.setAlpha(0.0f);
        addView(imageView, g2i.e(-2, -2, 5));
        setFocusable(true);
    }

    public final void a(boolean z) {
        ImageView imageView = this.N;
        if (z) {
            imageView.animate().alpha(0.0f).scaleX(0.4f).scaleY(0.4f).setDuration(200L).setInterpolator(t43.f).start();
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
        o5b o5bVar = this.a;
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
            o5bVar.g0(measuredWidth - f4, measuredHeight - f4, f3, f3);
            o5bVar.setAlpha(this.n * f);
            if (this.x != 1.0f) {
                o5bVar.g(canvas);
                return;
            }
            canvas.save();
            float f5 = this.x;
            canvas.scale(f5, f5, measuredWidth, measuredHeight);
            o5bVar.g(canvas);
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
            o5bVar.setAlpha(interpolation * f);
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
        o5bVar.g0(measuredWidth2 - f42, measuredHeight2 - f42, f32, f32);
        o5bVar.setAlpha(this.n * f);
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
            imageView.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(200L).setInterpolator(t43.f).start();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0223  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x022f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d(TLRPC.Document document, bba bbaVar, Object obj, String str, boolean z, boolean z2) {
        int i;
        float f;
        boolean z3;
        boolean z4;
        int[] iArr;
        TextView textView;
        int i2;
        this.f = str;
        this.K = z77.k4(document);
        this.P = false;
        o5b o5bVar = this.a;
        o5bVar.r1 = null;
        this.O = 0;
        int M = pm.M(12.0f);
        int i3 = ave.k5;
        bwe.B(this.N, ave.Z(M, ave.v0(null, i3, false)), bwe.M(i3), null);
        if (z2) {
            c(false);
        } else {
            a(false);
        }
        if (this.K) {
            int v0 = ave.v0(null, ave.X5, false);
            lq8 lq8Var = this.b;
            lq8Var.setColor(v0);
            lq8Var.L = true;
            lq8Var.M = false;
            lq8Var.invalidate();
        }
        TextView textView2 = this.h;
        if (bbaVar != null) {
            this.d = bbaVar;
            if (bbaVar.c) {
                i2 = 4;
                iArr = null;
                textView = textView2;
                o5bVar.X(tq5.g(bbaVar.a), "80_80", null, null, lr3.b(ave.c5), 0L, bbaVar.e ? "tgs" : null, 0, 1);
            } else {
                iArr = null;
                textView = textView2;
                i2 = 4;
                o5bVar.X(null, null, null, null, lr3.b(ave.c5), 0L, bbaVar.e ? "tgs" : null, 0, 1);
            }
            if (str != null) {
                TextView textView3 = textView;
                textView3.setText(wx3.m(str, textView.getPaint().getFontMetricsInt(), false, iArr, 0));
                textView3.setVisibility(0);
            } else {
                textView.setVisibility(i2);
            }
        } else if (document != null) {
            this.c = document;
            this.e = obj;
            TLRPC.PhotoSize y = le4.y(document.thumbs, 90, false, null, false);
            boolean z5 = this.J;
            if (z5) {
                i = ave.W6;
                f = 0.2f;
            } else {
                i = ave.U6;
                f = 1.0f;
            }
            wue wueVar = this.Q;
            ijb f2 = lr3.f(document, i, f, wueVar);
            String str2 = z5 ? "66_66_pcache_compress" : "66_66";
            if (z77.P4(document)) {
                o5bVar.r1 = ave.m0(wueVar);
            }
            if (z77.p(document)) {
                if (z5) {
                    z4 = true;
                    this.P = true;
                } else {
                    z4 = true;
                }
                if (f2 != null) {
                    o5bVar.W(tq5.c(document), str2, tq5.d(y, document), null, null, null, f2, 0L, null, this.e, 1);
                    z3 = z4;
                } else if (y != null) {
                    z3 = z4;
                    o5bVar.Z(tq5.c(document), str2, tq5.d(y, document), null, null, this.e, 1);
                } else {
                    z3 = z4;
                    o5bVar.b0(tq5.c(document), str2, null, null, this.e, 1);
                }
            } else {
                z3 = true;
                if (f2 != null) {
                    if (y != null) {
                        o5bVar.b0(tq5.d(y, document), str2, f2, "webp", this.e, 1);
                    } else {
                        o5bVar.b0(tq5.c(document), str2, f2, "webp", this.e, 1);
                    }
                } else if (y != null) {
                    o5bVar.b0(tq5.d(y, document), str2, null, "webp", this.e, 1);
                } else {
                    o5bVar.b0(tq5.c(document), str2, null, "webp", this.e, 1);
                }
            }
            if (str != null) {
                textView2.setText(wx3.m(str, textView2.getPaint().getFontMetricsInt(), false, null, 0));
                textView2.setVisibility(0);
            } else if (z) {
                int i4 = 0;
                while (true) {
                    if (i4 >= document.attributes.size()) {
                        break;
                    }
                    jvb jvbVar = document.attributes.get(i4);
                    if (jvbVar instanceof pvb) {
                        String str3 = jvbVar.alt;
                        if (str3 != null && str3.length() > 0) {
                            textView2.setText(wx3.m(jvbVar.alt, textView2.getPaint().getFontMetricsInt(), false, null, 0));
                        }
                    } else {
                        i4++;
                    }
                }
                String str4 = (String) cw6.e0(this.I).g0.f(this.c.id);
                if (str4 == null) {
                    str4 = "";
                }
                textView2.setText(wx3.m(str4, textView2.getPaint().getFontMetricsInt(), false, null, 0));
                textView2.setVisibility(0);
            } else {
                textView2.setVisibility(4);
            }
            e(false);
            o5bVar.setAlpha(this.n * this.L);
            if (this.P) {
                o5bVar.n0(this);
                return;
            } else {
                o5bVar.N0 = z3;
                o5bVar.n0((View) getParent());
                return;
            }
        }
        z3 = true;
        e(false);
        o5bVar.setAlpha(this.n * this.L);
        if (this.P) {
        }
    }

    @Override // ss7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ws7.o5) {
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
        lq8 lq8Var = this.b;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) lq8Var.getLayoutParams();
        if (zhf.h(this.I).p()) {
            int M = pm.M(16.0f);
            layoutParams.width = M;
            layoutParams.height = M;
            layoutParams.gravity = 85;
            layoutParams.bottomMargin = pm.M(8.0f);
            layoutParams.rightMargin = pm.M(8.0f);
            lq8Var.setPadding(pm.M(1.0f), pm.M(1.0f), pm.M(1.0f), pm.M(1.0f));
        } else {
            int M2 = pm.M(24.0f);
            layoutParams.width = M2;
            layoutParams.height = M2;
            layoutParams.gravity = 81;
            layoutParams.rightMargin = 0;
            layoutParams.bottomMargin = pm.M(8.0f);
            lq8Var.setPadding(pm.M(4.0f), pm.M(4.0f), pm.M(4.0f), pm.M(4.0f));
        }
        lq8Var.setLocked(!zhf.h(r4).p());
        pm.Y3(lq8Var, this.M, 0.9f, true, z);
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

    public v77 getSendAnimationData() {
        o5b o5bVar = this.a;
        if (!o5bVar.D()) {
            return null;
        }
        v77 v77Var = new v77();
        getLocationInWindow(new int[2]);
        v77Var.a = o5bVar.q() + r2[0];
        v77Var.b = o5bVar.r() + r2[1];
        v77Var.c = o5bVar.Q0;
        return v77Var;
    }

    public TLRPC.Document getSticker() {
        return this.c;
    }

    public bba getStickerPath() {
        bba bbaVar = this.d;
        if (bbaVar == null || !bbaVar.c) {
            return null;
        }
        return bbaVar;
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
        o5b o5bVar = this.a;
        if (z) {
            o5bVar.N0 = true;
            o5bVar.n0((View) getParent());
        } else {
            o5bVar.n0(this);
        }
        o5bVar.H();
        ws7.f(this.I).b(this, ws7.o5);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.a.J();
        ws7.f(this.I).n(this, ws7.o5);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        String M0 = rf6.M0(2131753889, null);
        if (this.c != null) {
            int i = 0;
            while (true) {
                if (i >= this.c.attributes.size()) {
                    break;
                }
                jvb jvbVar = this.c.attributes.get(i);
                if (jvbVar instanceof pvb) {
                    String str = jvbVar.alt;
                    if (str != null && str.length() > 0) {
                        String str2 = jvbVar.alt;
                        TextView textView = this.h;
                        textView.setText(wx3.m(str2, textView.getPaint().getFontMetricsInt(), false, null, 0));
                        M0 = zo6.q(jvbVar.alt, " ", M0, new StringBuilder());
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

    public void setSticker(bba bbaVar) {
        String str = bbaVar.b;
        d(null, bbaVar, null, str, str != null, false);
    }
}

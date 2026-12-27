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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public class glb extends FrameLayout implements m28, qn9 {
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
    public final bqd Q;
    public final flb a;
    public final b19 b;
    public TLRPC.Document c;
    public qoa d;
    public Object e;
    public String f;
    public final TextView h;
    public float n;
    public boolean r;
    public long s;
    public boolean w;
    public float x;
    public long y;

    public glb(bqd bqdVar, Context context, boolean z) {
        super(context);
        this.n = 1.0f;
        this.I = aee.w0;
        this.L = 1.0f;
        this.Q = bqdVar;
        this.J = z;
        flb flbVar = new flb(this, bqdVar);
        this.a = flbVar;
        flbVar.V0 = true;
        flbVar.C1 = true;
        flbVar.l0(1);
        TextView textView = new TextView(context);
        this.h = textView;
        textView.setTextSize(1, 16.0f);
        new Paint(1).setColor(fqd.v0(null, fqd.xi, false));
        b19 b19Var = new b19(1, null, context);
        this.b = b19Var;
        b19Var.setImageReceiver(flbVar);
        b19Var.setPadding(an.M(4.0f), an.M(4.0f), an.M(4.0f), an.M(4.0f));
        b19Var.setImageReceiver(flbVar);
        addView(b19Var, hyg.d(24, 24.0f, 81, 0.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.N = imageView;
        imageView.setImageResource(R.drawable.mini_more_dots);
        imageView.setPadding(an.M(2.0f), an.M(2.0f), an.M(2.0f), an.M(2.0f));
        int M = an.M(12.0f);
        int i = fqd.k5;
        ShapeDrawable Z = fqd.Z(M, fqd.u0(i, bqdVar));
        drd M2 = hrd.M(i);
        imageView.setBackground(Z);
        hrd.j(imageView, Z, M2, null, bqdVar);
        imageView.setAlpha(0.0f);
        addView(imageView, hyg.e(-2, -2, 5));
        setFocusable(true);
    }

    public final void a(boolean z) {
        ImageView imageView = this.N;
        if (z) {
            imageView.animate().alpha(0.0f).scaleX(0.4f).scaleY(0.4f).setDuration(200L).setInterpolator(c93.f).start();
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
        flb flbVar = this.a;
        if (!z) {
            boolean z2 = this.w;
            float f2 = this.x;
            if (!z2) {
            }
            int min = Math.min(an.M(66.0f), Math.min(getMeasuredHeight(), getMeasuredWidth()));
            float measuredWidth = getMeasuredWidth() >> 1;
            float f3 = min;
            float f4 = f3 / 2.0f;
            float measuredHeight = getMeasuredHeight() >> 1;
            flbVar.h0(measuredWidth - f4, measuredHeight - f4, f3, f3);
            flbVar.setAlpha(this.n * f);
            if (this.x != 1.0f) {
                flbVar.g(canvas);
                return;
            }
            canvas.save();
            float f5 = this.x;
            canvas.scale(f5, f5, measuredWidth, measuredHeight);
            flbVar.g(canvas);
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
            flbVar.setAlpha(interpolation * f);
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
        int min2 = Math.min(an.M(66.0f), Math.min(getMeasuredHeight(), getMeasuredWidth()));
        float measuredWidth2 = getMeasuredWidth() >> 1;
        float f32 = min2;
        float f42 = f32 / 2.0f;
        float measuredHeight2 = getMeasuredHeight() >> 1;
        flbVar.h0(measuredWidth2 - f42, measuredHeight2 - f42, f32, f32);
        flbVar.setAlpha(this.n * f);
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
            imageView.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(200L).setInterpolator(c93.f).start();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0223  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x022f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d(TLRPC.Document document, qoa qoaVar, Object obj, String str, boolean z, boolean z2) {
        int i;
        float f;
        boolean z3;
        boolean z4;
        int[] iArr;
        TextView textView;
        int i2;
        this.f = str;
        this.K = hh7.i4(document);
        this.P = false;
        flb flbVar = this.a;
        flbVar.r1 = null;
        this.O = 0;
        int M = an.M(12.0f);
        int i3 = fqd.k5;
        hrd.B(this.N, fqd.Z(M, fqd.v0(null, i3, false)), hrd.M(i3), null);
        if (z2) {
            c(false);
        } else {
            a(false);
        }
        if (this.K) {
            int v0 = fqd.v0(null, fqd.X5, false);
            b19 b19Var = this.b;
            b19Var.setColor(v0);
            b19Var.L = true;
            b19Var.M = false;
            b19Var.invalidate();
        }
        TextView textView2 = this.h;
        if (qoaVar != null) {
            this.d = qoaVar;
            if (qoaVar.c) {
                i2 = 4;
                iArr = null;
                textView = textView2;
                flbVar.Y(mz5.g(qoaVar.a), "80_80", null, null, aw3.b(fqd.c5), 0L, qoaVar.e ? "tgs" : null, 0, 1);
            } else {
                iArr = null;
                textView = textView2;
                i2 = 4;
                flbVar.Y(null, null, null, null, aw3.b(fqd.c5), 0L, qoaVar.e ? "tgs" : null, 0, 1);
            }
            if (str != null) {
                TextView textView3 = textView;
                textView3.setText(o24.m(str, textView.getPaint().getFontMetricsInt(), false, iArr, 0));
                textView3.setVisibility(0);
            } else {
                textView.setVisibility(i2);
            }
        } else if (document != null) {
            this.c = document;
            this.e = obj;
            TLRPC.PhotoSize y = gk4.y(document.thumbs, 90, false, null, false);
            boolean z5 = this.J;
            if (z5) {
                i = fqd.W6;
                f = 0.2f;
            } else {
                i = fqd.U6;
                f = 1.0f;
            }
            bqd bqdVar = this.Q;
            czb f2 = aw3.f(document, i, f, bqdVar);
            String str2 = z5 ? "66_66_pcache_compress" : "66_66";
            if (hh7.N4(document)) {
                flbVar.r1 = fqd.m0(bqdVar);
            }
            if (hh7.p(document)) {
                if (z5) {
                    z4 = true;
                    this.P = true;
                } else {
                    z4 = true;
                }
                if (f2 != null) {
                    flbVar.X(mz5.b(document), str2, mz5.c(y, document), null, null, null, f2, 0L, null, this.e, 1);
                    z3 = z4;
                } else if (y != null) {
                    z3 = z4;
                    flbVar.a0(mz5.b(document), str2, mz5.c(y, document), null, null, this.e, 1);
                } else {
                    z3 = z4;
                    flbVar.c0(mz5.b(document), str2, null, null, this.e, 1);
                }
            } else {
                z3 = true;
                if (f2 != null) {
                    if (y != null) {
                        flbVar.c0(mz5.c(y, document), str2, f2, "webp", this.e, 1);
                    } else {
                        flbVar.c0(mz5.b(document), str2, f2, "webp", this.e, 1);
                    }
                } else if (y != null) {
                    flbVar.c0(mz5.c(y, document), str2, null, "webp", this.e, 1);
                } else {
                    flbVar.c0(mz5.b(document), str2, null, "webp", this.e, 1);
                }
            }
            if (str != null) {
                textView2.setText(o24.m(str, textView2.getPaint().getFontMetricsInt(), false, null, 0));
                textView2.setVisibility(0);
            } else if (z) {
                int i4 = 0;
                while (true) {
                    if (i4 >= document.attributes.size()) {
                        break;
                    }
                    TLRPC.DocumentAttribute documentAttribute = document.attributes.get(i4);
                    if (documentAttribute instanceof TLRPC.TL_documentAttributeSticker) {
                        String str3 = documentAttribute.alt;
                        if (str3 != null && str3.length() > 0) {
                            textView2.setText(o24.m(documentAttribute.alt, textView2.getPaint().getFontMetricsInt(), false, null, 0));
                        }
                    } else {
                        i4++;
                    }
                }
                String str4 = (String) c57.e0(this.I).g0.f(this.c.id);
                if (str4 == null) {
                    str4 = "";
                }
                textView2.setText(o24.m(str4, textView2.getPaint().getFontMetricsInt(), false, null, 0));
                textView2.setVisibility(0);
            } else {
                textView2.setVisibility(4);
            }
            e(false);
            flbVar.setAlpha(this.n * this.L);
            if (this.P) {
                flbVar.o0(this);
                return;
            } else {
                flbVar.N0 = z3;
                flbVar.o0((View) getParent());
                return;
            }
        }
        z3 = true;
        e(false);
        flbVar.setAlpha(this.n * this.L);
        if (this.P) {
        }
    }

    @Override // m28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == q28.o5) {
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
        b19 b19Var = this.b;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) b19Var.getLayoutParams();
        if (aee.h(this.I).p()) {
            int M = an.M(16.0f);
            layoutParams.width = M;
            layoutParams.height = M;
            layoutParams.gravity = 85;
            layoutParams.bottomMargin = an.M(8.0f);
            layoutParams.rightMargin = an.M(8.0f);
            b19Var.setPadding(an.M(1.0f), an.M(1.0f), an.M(1.0f), an.M(1.0f));
        } else {
            int M2 = an.M(24.0f);
            layoutParams.width = M2;
            layoutParams.height = M2;
            layoutParams.gravity = 81;
            layoutParams.rightMargin = 0;
            layoutParams.bottomMargin = an.M(8.0f);
            b19Var.setPadding(an.M(4.0f), an.M(4.0f), an.M(4.0f), an.M(4.0f));
        }
        b19Var.setLocked(!aee.h(r4).p());
        an.Y3(b19Var, this.M, 0.9f, true, z);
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

    public dh7 getSendAnimationData() {
        flb flbVar = this.a;
        if (!flbVar.D()) {
            return null;
        }
        dh7 dh7Var = new dh7();
        getLocationInWindow(new int[2]);
        dh7Var.a = flbVar.q() + r2[0];
        dh7Var.b = flbVar.r() + r2[1];
        dh7Var.c = flbVar.Q0;
        return dh7Var;
    }

    public TLRPC.Document getSticker() {
        return this.c;
    }

    public qoa getStickerPath() {
        qoa qoaVar = this.d;
        if (qoaVar == null || !qoaVar.c) {
            return null;
        }
        return qoaVar;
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
        flb flbVar = this.a;
        if (z) {
            flbVar.N0 = true;
            flbVar.o0((View) getParent());
        } else {
            flbVar.o0(this);
        }
        flbVar.H();
        q28.f(this.I).b(this, q28.o5);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.a.J();
        q28.f(this.I).n(this, q28.o5);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        String M0 = oo6.M0(2131753889, null);
        if (this.c != null) {
            int i = 0;
            while (true) {
                if (i >= this.c.attributes.size()) {
                    break;
                }
                TLRPC.DocumentAttribute documentAttribute = this.c.attributes.get(i);
                if (documentAttribute instanceof TLRPC.TL_documentAttributeSticker) {
                    String str = documentAttribute.alt;
                    if (str != null && str.length() > 0) {
                        String str2 = documentAttribute.alt;
                        TextView textView = this.h;
                        textView.setText(o24.m(str2, textView.getPaint().getFontMetricsInt(), false, null, 0));
                        M0 = cz6.p(documentAttribute.alt, " ", M0, new StringBuilder());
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

    public void setSticker(qoa qoaVar) {
        String str = qoaVar.b;
        d(null, qoaVar, null, str, str != null, false);
    }
}

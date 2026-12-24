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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public class mmb extends FrameLayout implements f38, vo9 {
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
    public final h8c Q;
    public final lmb a;
    public final e29 b;
    public TLRPC.Document c;
    public xpa d;
    public Object e;
    public String f;
    public final TextView h;
    public float n;
    public boolean r;
    public long s;
    public boolean w;
    public float x;
    public long y;

    public mmb(h8c h8cVar, Context context, boolean z) {
        super(context);
        this.n = 1.0f;
        this.I = hwc.w0;
        this.L = 1.0f;
        this.Q = h8cVar;
        this.J = z;
        lmb lmbVar = new lmb(this, h8cVar);
        this.a = lmbVar;
        lmbVar.V0 = true;
        lmbVar.C1 = true;
        lmbVar.l0(1);
        TextView textView = new TextView(context);
        this.h = textView;
        textView.setTextSize(1, 16.0f);
        new Paint(1).setColor(l8c.v0(null, l8c.xi, false));
        e29 e29Var = new e29(1, null, context);
        this.b = e29Var;
        e29Var.setImageReceiver(lmbVar);
        e29Var.setPadding(cn.M(4.0f), cn.M(4.0f), cn.M(4.0f), cn.M(4.0f));
        e29Var.setImageReceiver(lmbVar);
        addView(e29Var, mgf.d(24, 24.0f, 81, 0.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.N = imageView;
        imageView.setImageResource(R.drawable.mini_more_dots);
        imageView.setPadding(cn.M(2.0f), cn.M(2.0f), cn.M(2.0f), cn.M(2.0f));
        int M = cn.M(12.0f);
        int i = l8c.k5;
        ShapeDrawable Z = l8c.Z(M, l8c.u0(i, h8cVar));
        j9c M2 = n9c.M(i);
        imageView.setBackground(Z);
        n9c.j(imageView, Z, M2, null, h8cVar);
        imageView.setAlpha(0.0f);
        addView(imageView, mgf.e(-2, -2, 5));
        setFocusable(true);
    }

    public final void a(boolean z) {
        ImageView imageView = this.N;
        if (z) {
            imageView.animate().alpha(0.0f).scaleX(0.4f).scaleY(0.4f).setDuration(200L).setInterpolator(m93.f).start();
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
        lmb lmbVar = this.a;
        if (!z) {
            boolean z2 = this.w;
            float f2 = this.x;
            if (!z2) {
            }
            int min = Math.min(cn.M(66.0f), Math.min(getMeasuredHeight(), getMeasuredWidth()));
            float measuredWidth = getMeasuredWidth() >> 1;
            float f3 = min;
            float f4 = f3 / 2.0f;
            float measuredHeight = getMeasuredHeight() >> 1;
            lmbVar.h0(measuredWidth - f4, measuredHeight - f4, f3, f3);
            lmbVar.setAlpha(this.n * f);
            if (this.x != 1.0f) {
                lmbVar.g(canvas);
                return;
            }
            canvas.save();
            float f5 = this.x;
            canvas.scale(f5, f5, measuredWidth, measuredHeight);
            lmbVar.g(canvas);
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
            lmbVar.setAlpha(interpolation * f);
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
        int min2 = Math.min(cn.M(66.0f), Math.min(getMeasuredHeight(), getMeasuredWidth()));
        float measuredWidth2 = getMeasuredWidth() >> 1;
        float f32 = min2;
        float f42 = f32 / 2.0f;
        float measuredHeight2 = getMeasuredHeight() >> 1;
        lmbVar.h0(measuredWidth2 - f42, measuredHeight2 - f42, f32, f32);
        lmbVar.setAlpha(this.n * f);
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
            imageView.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(200L).setInterpolator(m93.f).start();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0223  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x022f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d(TLRPC.Document document, xpa xpaVar, Object obj, String str, boolean z, boolean z2) {
        int i;
        float f;
        boolean z3;
        boolean z4;
        int[] iArr;
        TextView textView;
        int i2;
        this.f = str;
        this.K = fi7.i4(document);
        this.P = false;
        lmb lmbVar = this.a;
        lmbVar.r1 = null;
        this.O = 0;
        int M = cn.M(12.0f);
        int i3 = l8c.k5;
        n9c.B(this.N, l8c.Z(M, l8c.v0(null, i3, false)), n9c.M(i3), null);
        if (z2) {
            c(false);
        } else {
            a(false);
        }
        if (this.K) {
            int v0 = l8c.v0(null, l8c.X5, false);
            e29 e29Var = this.b;
            e29Var.setColor(v0);
            e29Var.L = true;
            e29Var.M = false;
            e29Var.invalidate();
        }
        TextView textView2 = this.h;
        if (xpaVar != null) {
            this.d = xpaVar;
            if (xpaVar.c) {
                i2 = 4;
                iArr = null;
                textView = textView2;
                lmbVar.Y(xz5.g(xpaVar.a), "80_80", null, null, hw3.b(l8c.c5), 0L, xpaVar.e ? "tgs" : null, 0, 1);
            } else {
                iArr = null;
                textView = textView2;
                i2 = 4;
                lmbVar.Y(null, null, null, null, hw3.b(l8c.c5), 0L, xpaVar.e ? "tgs" : null, 0, 1);
            }
            if (str != null) {
                TextView textView3 = textView;
                textView3.setText(u24.m(str, textView.getPaint().getFontMetricsInt(), false, iArr, 0));
                textView3.setVisibility(0);
            } else {
                textView.setVisibility(i2);
            }
        } else if (document != null) {
            this.c = document;
            this.e = obj;
            TLRPC.PhotoSize y = ok4.y(document.thumbs, 90, false, null, false);
            boolean z5 = this.J;
            if (z5) {
                i = l8c.W6;
                f = 0.2f;
            } else {
                i = l8c.U6;
                f = 1.0f;
            }
            h8c h8cVar = this.Q;
            q0c f2 = hw3.f(document, i, f, h8cVar);
            String str2 = z5 ? "66_66_pcache_compress" : "66_66";
            if (fi7.N4(document)) {
                lmbVar.r1 = l8c.m0(h8cVar);
            }
            if (fi7.p(document)) {
                if (z5) {
                    z4 = true;
                    this.P = true;
                } else {
                    z4 = true;
                }
                if (f2 != null) {
                    lmbVar.X(xz5.b(document), str2, xz5.c(y, document), null, null, null, f2, 0L, null, this.e, 1);
                    z3 = z4;
                } else if (y != null) {
                    z3 = z4;
                    lmbVar.a0(xz5.b(document), str2, xz5.c(y, document), null, null, this.e, 1);
                } else {
                    z3 = z4;
                    lmbVar.c0(xz5.b(document), str2, null, null, this.e, 1);
                }
            } else {
                z3 = true;
                if (f2 != null) {
                    if (y != null) {
                        lmbVar.c0(xz5.c(y, document), str2, f2, "webp", this.e, 1);
                    } else {
                        lmbVar.c0(xz5.b(document), str2, f2, "webp", this.e, 1);
                    }
                } else if (y != null) {
                    lmbVar.c0(xz5.c(y, document), str2, null, "webp", this.e, 1);
                } else {
                    lmbVar.c0(xz5.b(document), str2, null, "webp", this.e, 1);
                }
            }
            if (str != null) {
                textView2.setText(u24.m(str, textView2.getPaint().getFontMetricsInt(), false, null, 0));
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
                            textView2.setText(u24.m(documentAttribute.alt, textView2.getPaint().getFontMetricsInt(), false, null, 0));
                        }
                    } else {
                        i4++;
                    }
                }
                String str4 = (String) x57.e0(this.I).g0.f(this.c.id);
                if (str4 == null) {
                    str4 = "";
                }
                textView2.setText(u24.m(str4, textView2.getPaint().getFontMetricsInt(), false, null, 0));
                textView2.setVisibility(0);
            } else {
                textView2.setVisibility(4);
            }
            e(false);
            lmbVar.setAlpha(this.n * this.L);
            if (this.P) {
                lmbVar.o0(this);
                return;
            } else {
                lmbVar.N0 = z3;
                lmbVar.o0((View) getParent());
                return;
            }
        }
        z3 = true;
        e(false);
        lmbVar.setAlpha(this.n * this.L);
        if (this.P) {
        }
    }

    @Override // f38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == j38.o5) {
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
        e29 e29Var = this.b;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) e29Var.getLayoutParams();
        if (hwc.h(this.I).p()) {
            int M = cn.M(16.0f);
            layoutParams.width = M;
            layoutParams.height = M;
            layoutParams.gravity = 85;
            layoutParams.bottomMargin = cn.M(8.0f);
            layoutParams.rightMargin = cn.M(8.0f);
            e29Var.setPadding(cn.M(1.0f), cn.M(1.0f), cn.M(1.0f), cn.M(1.0f));
        } else {
            int M2 = cn.M(24.0f);
            layoutParams.width = M2;
            layoutParams.height = M2;
            layoutParams.gravity = 81;
            layoutParams.rightMargin = 0;
            layoutParams.bottomMargin = cn.M(8.0f);
            e29Var.setPadding(cn.M(4.0f), cn.M(4.0f), cn.M(4.0f), cn.M(4.0f));
        }
        e29Var.setLocked(!hwc.h(r4).p());
        cn.X3(e29Var, this.M, 0.9f, true, z);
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

    public bi7 getSendAnimationData() {
        lmb lmbVar = this.a;
        if (!lmbVar.D()) {
            return null;
        }
        bi7 bi7Var = new bi7();
        getLocationInWindow(new int[2]);
        bi7Var.a = lmbVar.q() + r2[0];
        bi7Var.b = lmbVar.r() + r2[1];
        bi7Var.c = lmbVar.Q0;
        return bi7Var;
    }

    public TLRPC.Document getSticker() {
        return this.c;
    }

    public xpa getStickerPath() {
        xpa xpaVar = this.d;
        if (xpaVar == null || !xpaVar.c) {
            return null;
        }
        return xpaVar;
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
        lmb lmbVar = this.a;
        if (z) {
            lmbVar.N0 = true;
            lmbVar.o0((View) getParent());
        } else {
            lmbVar.o0(this);
        }
        lmbVar.H();
        j38.f(this.I).b(this, j38.o5);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.a.J();
        j38.f(this.I).n(this, j38.o5);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        String M0 = xo6.M0(2131753889, null);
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
                        textView.setText(u24.m(str2, textView.getPaint().getFontMetricsInt(), false, null, 0));
                        M0 = yz6.o(documentAttribute.alt, " ", M0, new StringBuilder());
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

    public void setSticker(xpa xpaVar) {
        String str = xpaVar.b;
        d(null, xpaVar, null, str, str != null, false);
    }
}

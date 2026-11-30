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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public class m5b extends FrameLayout implements ap7, m99 {
    public static final AccelerateInterpolator O = new AccelerateInterpolator(0.5f);
    public boolean E;
    public final int F;
    public final boolean G;
    public boolean H;
    public final float I;
    public boolean J;
    public final ImageView K;
    public int L;
    public boolean M;
    public final kqb N;
    public final l5b a;
    public final fn8 b;
    public TLRPC.Document c;
    public w9a d;
    public Object e;
    public String f;
    public final TextView h;
    public float n;
    public boolean r;
    public long s;
    public boolean w;
    public float x;
    public long y;

    public m5b(kqb kqbVar, Context context, boolean z) {
        super(context);
        this.n = 1.0f;
        this.F = pdc.t0;
        this.I = 1.0f;
        this.N = kqbVar;
        this.G = z;
        l5b l5bVar = new l5b(this, kqbVar);
        this.a = l5bVar;
        l5bVar.S0 = true;
        l5bVar.A1 = true;
        l5bVar.m0(1);
        TextView textView = new TextView(context);
        this.h = textView;
        textView.setTextSize(1, 16.0f);
        new Paint(1).setColor(pqb.w0(null, pqb.Fi, false));
        fn8 fn8Var = new fn8(1, null, context);
        this.b = fn8Var;
        fn8Var.setImageReceiver(l5bVar);
        fn8Var.setPadding(gl.M(4.0f), gl.M(4.0f), gl.M(4.0f), gl.M(4.0f));
        fn8Var.setImageReceiver(l5bVar);
        addView(fn8Var, que.d(24, 24.0f, 81, 0.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.K = imageView;
        imageView.setImageResource(R.drawable.mini_more_dots);
        imageView.setPadding(gl.M(2.0f), gl.M(2.0f), gl.M(2.0f), gl.M(2.0f));
        int M = gl.M(12.0f);
        int i = pqb.q5;
        ShapeDrawable b0 = pqb.b0(M, pqb.v0(i, kqbVar));
        jrb M2 = nrb.M(i);
        imageView.setBackground(b0);
        nrb.j(imageView, b0, M2, null, kqbVar);
        imageView.setAlpha(0.0f);
        addView(imageView, que.e(-2, -2, 5));
        setFocusable(true);
    }

    public final void a(boolean z) {
        ImageView imageView = this.K;
        if (z) {
            imageView.animate().alpha(0.0f).scaleX(0.4f).scaleY(0.4f).setDuration(200L).setInterpolator(t43.f).start();
        } else {
            imageView.setAlpha(0.0f);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x00bc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(Canvas canvas, ViewGroup viewGroup) {
        boolean z = this.r;
        float f = this.I;
        l5b l5bVar = this.a;
        if (!z) {
            boolean z2 = this.w;
            float f2 = this.x;
            if (!z2) {
            }
            int min = Math.min(gl.M(66.0f), Math.min(getMeasuredHeight(), getMeasuredWidth()));
            float measuredWidth = getMeasuredWidth() >> 1;
            float f3 = min;
            float f4 = f3 / 2.0f;
            float measuredHeight = getMeasuredHeight() >> 1;
            l5bVar.i0(measuredWidth - f4, measuredHeight - f4, f3, f3);
            l5bVar.setAlpha(this.n * f);
            if (this.x != 1.0f) {
                l5bVar.h(canvas, null);
                return;
            }
            canvas.save();
            float f5 = this.x;
            canvas.scale(f5, f5, measuredWidth, measuredHeight);
            l5bVar.h(canvas, null);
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
            float interpolation = (O.getInterpolation(j2 / 150.0f) * 0.5f) + 0.5f;
            this.n = interpolation;
            if (interpolation >= 1.0f) {
                this.r = false;
                this.n = 1.0f;
                interpolation = 1.0f;
            }
            l5bVar.setAlpha(interpolation * f);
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
        int min2 = Math.min(gl.M(66.0f), Math.min(getMeasuredHeight(), getMeasuredWidth()));
        float measuredWidth2 = getMeasuredWidth() >> 1;
        float f32 = min2;
        float f42 = f32 / 2.0f;
        float measuredHeight2 = getMeasuredHeight() >> 1;
        l5bVar.i0(measuredWidth2 - f42, measuredHeight2 - f42, f32, f32);
        l5bVar.setAlpha(this.n * f);
        if (this.x != 1.0f) {
        }
    }

    public final void c(boolean z) {
        ImageView imageView = this.K;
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
    public final void d(TLRPC.Document document, w9a w9aVar, Object obj, String str, boolean z, boolean z2) {
        int i;
        float f;
        boolean z3;
        boolean z4;
        int[] iArr;
        TextView textView;
        int i2;
        this.f = str;
        this.H = y57.W3(document);
        this.M = false;
        l5b l5bVar = this.a;
        l5bVar.p1 = null;
        this.L = 0;
        int M = gl.M(12.0f);
        int i3 = pqb.q5;
        nrb.B(this.K, pqb.b0(M, pqb.w0(null, i3, false)), nrb.M(i3), null);
        if (z2) {
            c(false);
        } else {
            a(false);
        }
        if (this.H) {
            int w0 = pqb.w0(null, pqb.d6, false);
            fn8 fn8Var = this.b;
            fn8Var.setColor(w0);
            fn8Var.I = true;
            fn8Var.J = false;
            fn8Var.invalidate();
        }
        TextView textView2 = this.h;
        if (w9aVar != null) {
            this.d = w9aVar;
            if (w9aVar.c) {
                i2 = 4;
                iArr = null;
                textView = textView2;
                l5bVar.Z(io5.g(w9aVar.a), "80_80", null, null, vp3.b(pqb.i5), 0L, w9aVar.e ? "tgs" : null, 0, 1);
            } else {
                iArr = null;
                textView = textView2;
                i2 = 4;
                l5bVar.Z(null, null, null, null, vp3.b(pqb.i5), 0L, w9aVar.e ? "tgs" : null, 0, 1);
            }
            if (str != null) {
                TextView textView3 = textView;
                textView3.setText(yv3.m(str, textView.getPaint().getFontMetricsInt(), false, iArr, 0));
                textView3.setVisibility(0);
            } else {
                textView.setVisibility(i2);
            }
        } else if (document != null) {
            this.c = document;
            this.e = obj;
            TLRPC.PhotoSize x = tc4.x(document.thumbs, 90, false, null, false);
            boolean z5 = this.G;
            if (z5) {
                i = pqb.c7;
                f = 0.2f;
            } else {
                i = pqb.a7;
                f = 1.0f;
            }
            kqb kqbVar = this.N;
            wib f2 = vp3.f(document, i, f, kqbVar);
            String str2 = z5 ? "66_66_pcache_compress" : "66_66";
            if (y57.B4(document)) {
                l5bVar.p1 = pqb.n0(kqbVar);
            }
            if (y57.p(document)) {
                if (z5) {
                    z4 = true;
                    this.M = true;
                } else {
                    z4 = true;
                }
                if (f2 != null) {
                    l5bVar.Y(io5.b(document), str2, io5.c(x, document), null, null, null, f2, 0L, null, this.e, 1);
                    z3 = z4;
                } else if (x != null) {
                    z3 = z4;
                    l5bVar.b0(io5.b(document), str2, io5.c(x, document), null, null, this.e, 1);
                } else {
                    z3 = z4;
                    l5bVar.d0(io5.b(document), str2, null, null, this.e, 1);
                }
            } else {
                z3 = true;
                if (f2 != null) {
                    if (x != null) {
                        l5bVar.d0(io5.c(x, document), str2, f2, "webp", this.e, 1);
                    } else {
                        l5bVar.d0(io5.b(document), str2, f2, "webp", this.e, 1);
                    }
                } else if (x != null) {
                    l5bVar.d0(io5.c(x, document), str2, null, "webp", this.e, 1);
                } else {
                    l5bVar.d0(io5.b(document), str2, null, "webp", this.e, 1);
                }
            }
            if (str != null) {
                textView2.setText(yv3.m(str, textView2.getPaint().getFontMetricsInt(), false, null, 0));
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
                            textView2.setText(yv3.m(documentAttribute.alt, textView2.getPaint().getFontMetricsInt(), false, null, 0));
                        }
                    } else {
                        i4++;
                    }
                }
                String str4 = (String) ot6.d0(this.F).d0.f(this.c.id);
                if (str4 == null) {
                    str4 = "";
                }
                textView2.setText(yv3.m(str4, textView2.getPaint().getFontMetricsInt(), false, null, 0));
                textView2.setVisibility(0);
            } else {
                textView2.setVisibility(4);
            }
            e(false);
            l5bVar.setAlpha(this.n * this.I);
            if (this.M) {
                l5bVar.p0(this);
                return;
            } else {
                l5bVar.K0 = z3;
                l5bVar.p0((View) getParent());
                return;
            }
        }
        z3 = true;
        e(false);
        l5bVar.setAlpha(this.n * this.I);
        if (this.M) {
        }
    }

    @Override // ap7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ep7.i5) {
            e(true);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        if (!this.M) {
            b(canvas, this);
        }
        super.dispatchDraw(canvas);
    }

    public final void e(boolean z) {
        if (this.H) {
            this.J = true;
        } else {
            this.J = false;
        }
        fn8 fn8Var = this.b;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) fn8Var.getLayoutParams();
        if (pdc.h(this.F).p()) {
            int M = gl.M(16.0f);
            layoutParams.width = M;
            layoutParams.height = M;
            layoutParams.gravity = 85;
            layoutParams.bottomMargin = gl.M(8.0f);
            layoutParams.rightMargin = gl.M(8.0f);
            fn8Var.setPadding(gl.M(1.0f), gl.M(1.0f), gl.M(1.0f), gl.M(1.0f));
        } else {
            int M2 = gl.M(24.0f);
            layoutParams.width = M2;
            layoutParams.height = M2;
            layoutParams.gravity = 81;
            layoutParams.rightMargin = 0;
            layoutParams.bottomMargin = gl.M(8.0f);
            fn8Var.setPadding(gl.M(4.0f), gl.M(4.0f), gl.M(4.0f), gl.M(4.0f));
        }
        fn8Var.setLocked(!pdc.h(r4).p());
        gl.U3(fn8Var, this.J, 0.9f, true, z);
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

    public u57 getSendAnimationData() {
        l5b l5bVar = this.a;
        if (!l5bVar.E()) {
            return null;
        }
        u57 u57Var = new u57();
        getLocationInWindow(new int[2]);
        u57Var.a = l5bVar.r() + r2[0];
        u57Var.b = l5bVar.s() + r2[1];
        u57Var.c = l5bVar.N0;
        return u57Var;
    }

    public TLRPC.Document getSticker() {
        return this.c;
    }

    public w9a getStickerPath() {
        w9a w9aVar = this.d;
        if (w9aVar == null || !w9aVar.c) {
            return null;
        }
        return w9aVar;
    }

    @Override // android.view.View
    public final void invalidate() {
        if (this.M && getParent() != null) {
            ((View) getParent()).invalidate();
        }
        this.h.invalidate();
        super.invalidate();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        boolean z = this.M;
        l5b l5bVar = this.a;
        if (z) {
            l5bVar.K0 = true;
            l5bVar.p0((View) getParent());
        } else {
            l5bVar.p0(this);
        }
        l5bVar.I();
        ep7.f(this.F).b(this, ep7.i5);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.a.K();
        ep7.f(this.F).n(this, ep7.i5);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        String M0 = sc6.M0(2131753921, null);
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
                        textView.setText(yv3.m(str2, textView.getPaint().getFontMetricsInt(), false, null, 0));
                        M0 = uv6.o(documentAttribute.alt, " ", M0, new StringBuilder());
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
        this.E = z;
    }

    public void setScaled(boolean z) {
        this.w = z;
        this.s = System.currentTimeMillis();
        invalidate();
    }

    public void setSticker(w9a w9aVar) {
        String str = w9aVar.b;
        d(null, w9aVar, null, str, str != null, false);
    }
}

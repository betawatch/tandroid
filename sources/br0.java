// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.CornerPathEffect;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RecordingCanvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.RenderEffect;
import android.graphics.RenderNode;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.MotionEvent;
import android.view.View;
import android.webkit.WebView;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class br0 extends View {
    public final RectF E;
    public final RectF F;
    public final z51 G;
    public final RectF H;
    public final RectF I;
    public final z51 J;
    public final long K;
    public boolean L;
    public final zm M;
    public boolean N;
    public final zm O;
    public boolean P;
    public final zm Q;
    public final hsb R;
    public final hsb S;
    public final uo3 T;
    public hsb U;
    public Drawable V;
    public Drawable W;
    public final Paint a;
    public RenderNode a0;
    public final Paint b;
    public final k00 b0;
    public final Paint c;
    public Runnable c0;
    private final Path d;
    public Runnable d0;
    public final Paint e;
    public Runnable e0;
    private final Path f;
    public Object f0;
    public WebView g0;
    public final RectF h;
    public int h0;
    public final RectF n;
    public final z51 r;
    public final RectF s;
    public final RectF w;
    public final z51 x;
    public final RectF y;

    public br0(Context context) {
        super(context);
        this.a = new Paint(1);
        this.b = new Paint(1);
        Paint paint = new Paint(1);
        this.c = paint;
        this.d = new Path();
        Paint paint2 = new Paint(1);
        this.e = paint2;
        Path path = new Path();
        this.f = path;
        this.h = new RectF();
        this.n = new RectF();
        this.r = new z51((View) null);
        this.s = new RectF();
        this.w = new RectF();
        this.x = new z51(this);
        this.y = new RectF();
        this.E = new RectF();
        this.F = new RectF();
        this.G = new z51(this);
        this.H = new RectF();
        this.I = new RectF();
        this.J = new z51(this);
        n63 n63Var = n63.h;
        this.M = new zm(this, 0L, 320L, n63Var);
        this.N = true;
        this.O = new zm(this, 0L, 420L, n63Var);
        this.P = false;
        this.Q = new zm(this, 0L, 420L, n63Var);
        this.T = new uo3((byte) 8);
        this.b0 = new k00(this, (byte) 23);
        this.K = System.currentTimeMillis();
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeJoin(Paint.Join.ROUND);
        this.R = new hsb(fg6.M0(2131753049, null), 13.0f, ul.o());
        this.S = new hsb(fg6.M0(2131753048, null), 13.0f, ul.o());
        paint2.setPathEffect(new CornerPathEffect(ul.M(1.0f)));
        path.rewind();
        path.moveTo(-ul.O(1.33f), ul.O(0.16f));
        path.lineTo(-ul.O(1.33f), -ul.O(3.5f));
        path.lineTo(ul.O(1.33f), -ul.O(3.5f));
        path.lineTo(ul.O(1.33f), ul.O(0.16f));
        path.lineTo(ul.O(3.5f), ul.O(0.16f));
        path.lineTo(0.0f, ul.O(3.5f));
        path.lineTo(-ul.O(3.5f), ul.O(0.16f));
        path.close();
    }

    public final z51 a(int i) {
        return i != 1 ? i != 2 ? i != 3 ? this.r : this.J : this.G : this.x;
    }

    public final int b(MotionEvent motionEvent) {
        if (this.w.contains(motionEvent.getX(), motionEvent.getY())) {
            return 1;
        }
        if (this.F.contains(motionEvent.getX(), motionEvent.getY())) {
            return 2;
        }
        return this.I.contains(motionEvent.getX(), motionEvent.getY()) ? 3 : 0;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f;
        float M;
        float f2;
        float f3;
        WebView webView;
        super.onDraw(canvas);
        Paint paint = this.b;
        paint.setColor(-1);
        Paint paint2 = this.c;
        paint2.setColor(-1);
        paint2.setStrokeWidth(ul.M(2.0f));
        this.d.rewind();
        float width = getWidth();
        RectF rectF = this.h;
        float M2 = (width - rectF.right) - ul.M(79.66f);
        float M3 = rectF.top + ul.M(8.0f);
        float width2 = (getWidth() - rectF.right) - ul.M(8.0f);
        float M4 = rectF.top + ul.M(38.0f);
        RectF rectF2 = this.y;
        rectF2.set(M2, M3, width2, M4);
        float f4 = rectF2.left;
        float f5 = rectF2.top;
        float centerX = rectF2.centerX();
        float f6 = rectF2.bottom;
        RectF rectF3 = this.E;
        rectF3.set(f4, f5, centerX, f6);
        this.F.set(rectF3.left - ul.M(8.0f), rectF3.top - ul.M(8.0f), rectF3.right, rectF3.bottom + ul.M(8.0f));
        float centerX2 = rectF2.centerX();
        float f7 = rectF2.top;
        float f8 = rectF2.right;
        float f9 = rectF2.bottom;
        RectF rectF4 = this.H;
        rectF4.set(centerX2, f7, f8, f9);
        this.I.set(rectF4.left, rectF4.top - ul.M(8.0f), rectF4.right + ul.M(8.0f), rectF4.bottom + ul.M(8.0f));
        Path path = this.d;
        float M5 = ul.M(15.0f);
        float M6 = ul.M(15.0f);
        Path.Direction direction = Path.Direction.CW;
        path.addRoundRect(rectF2, M5, M6, direction);
        float d = this.M.d(this.L);
        float d2 = this.O.d(this.N);
        float M7 = (rectF2.left - ul.M(18.0f)) - (rectF.left + ul.M(38.0f));
        hsb hsbVar = this.U;
        if (hsbVar == null) {
            f = 38.0f;
            M = 0.0f;
        } else {
            f = 38.0f;
            M = hsbVar.c + ul.M(this.V != null ? 30.0f : 12.0f);
        }
        float min = Math.min(M7, M);
        float T1 = ul.T1(ul.T1(this.S.c, this.R.c, d) + ul.M(12.0f), min, d2);
        float M8 = rectF.left + ul.M(8.0f);
        float M9 = rectF.top + ul.M(8.0f);
        float M10 = rectF.left + ul.M(f) + T1;
        float M11 = rectF.top + ul.M(f);
        RectF rectF5 = this.n;
        rectF5.set(M8, M9, M10, M11);
        float f10 = rectF5.left;
        float f11 = rectF5.bottom;
        RectF rectF6 = this.s;
        rectF6.set(f10, rectF5.top, ul.M(30.0f) + f10, f11);
        RectF rectF7 = this.w;
        rectF7.set(rectF6);
        rectF7.right = ul.T1(rectF5.right, rectF6.left + ul.M(30.0f), d2);
        rectF7.inset(-ul.M(8.0f), -ul.M(8.0f));
        this.d.addRoundRect(rectF5, ul.M(15.0f), ul.M(15.0f), direction);
        Object obj = this.f0;
        Paint paint3 = this.a;
        if (obj == null || Build.VERSION.SDK_INT < 31 || !canvas.isHardwareAccelerated() || !((webView = this.g0) == null || webView.getLayerType() == 2)) {
            paint3.setColor(svb.r1(0.35f, -16777216));
            canvas.drawPath(this.d, paint3);
        } else {
            if (this.a0 == null) {
                RenderNode renderNode = new RenderNode("bot_fullscreen_blur");
                this.a0 = renderNode;
                renderNode.setRenderEffect(RenderEffect.createBlurEffect(ul.M(18.0f), ul.M(18.0f), Shader.TileMode.CLAMP));
            }
            RenderNode f12 = un0.f(this.f0);
            this.a0.setPosition(0, 0, f10.d(16.0f, f12.getWidth(), 1), Math.max(1, (int) Math.min(rectF.top + ul.M(46.0f), f12.getHeight())));
            RecordingCanvas beginRecording = this.a0.beginRecording();
            beginRecording.translate(-ul.M(8.0f), 0.0f);
            beginRecording.drawRenderNode(f12);
            this.a0.endRecording();
            canvas.save();
            canvas.clipPath(this.d);
            canvas.save();
            canvas.translate(ul.M(8.0f), 0.0f);
            canvas.drawRenderNode(this.a0);
            canvas.restore();
            paint3.setColor(svb.r1(0.22f, -16777216));
            canvas.drawPaint(paint3);
            canvas.restore();
        }
        canvas.save();
        canvas.translate(rectF6.centerX(), rectF6.centerY());
        z51 z51Var = this.x;
        float a = z51Var.a(0.1f);
        canvas.scale(a, a);
        canvas.translate((-ul.M(6.5f)) * d, 0.0f);
        float T12 = ul.T1(ul.M(4.66f), ul.M(5.5f), d);
        float f13 = -T12;
        canvas.drawLine(ul.T1(f13, 0.0f, d), ul.T1(f13, 0.0f, d), T12, T12, paint2);
        canvas.drawLine(ul.T1(f13, 0.0f, d), ul.T1(T12, 0.0f, d), T12, f13, paint2);
        if (d > 0.0f) {
            canvas.drawLine(0.0f, 0.0f, ul.M(11.6f) * d, 0.0f, paint2);
        }
        canvas.restore();
        Canvas canvas2 = canvas;
        canvas2.saveLayerAlpha((rectF5.left + ul.M(30.0f)) - ul.M(10.0f), rectF5.top, rectF5.right, rectF5.bottom, yt7.d4, 31);
        if (d2 <= 0.0f || this.U == null) {
            f2 = d2;
            f3 = 1.0f;
        } else {
            canvas2.save();
            canvas2.translate(ez6.B(1.0f, d2, min, rectF5.left + ul.M(30.0f)), rectF5.centerY());
            hsb hsbVar2 = this.U;
            hsbVar2.p = ((rectF5.right - ul.M(this.V != null ? 30.0f : 12.0f)) - (rectF5.left + ul.M(30.0f))) + 2.0f;
            f3 = 1.0f;
            hsbVar2.c(0.0f, 0.0f, d2, -1, canvas);
            f2 = d2;
            canvas2 = canvas;
            canvas2.translate(this.U.j() + ul.M(5.0f), 0.0f);
            int M12 = ul.M(16.0f);
            Drawable drawable = this.V;
            if (drawable != null) {
                drawable.setBounds(0, (-M12) / 2, M12, M12 / 2);
                this.V.setAlpha((int) (75.0f * f2));
                this.V.draw(canvas2);
            }
            Drawable drawable2 = this.W;
            if (drawable2 != null) {
                drawable2.setBounds(0, (-M12) / 2, M12, M12 / 2);
                this.W.setAlpha((int) (255.0f * f2));
                this.W.draw(canvas2);
            }
            RectF rectF8 = ul.P;
            rectF8.set((rectF5.left + ul.M(30.0f)) - ul.M(10.0f), rectF5.top, rectF5.left + ul.M(30.0f), rectF5.bottom);
            this.T.r(canvas2, rectF8, 2, 1.0f);
            canvas2.restore();
        }
        if (f2 < f3) {
            canvas2.save();
            float a2 = z51Var.a(0.1f);
            canvas2.scale(a2, a2, rectF6.centerX(), rectF6.centerY());
            float f14 = f3 - d;
            if (f14 > 0.0f) {
                this.S.c(((rectF6.left + ul.M(30.0f)) - (ul.M(12.0f) * d)) + (ul.M(32.0f) * f2), rectF6.centerY(), (f3 - f2) * f14, -1, canvas);
            }
            if (d > 0.0f) {
                this.R.c((ul.M(12.0f) * f14) + rectF6.left + ul.M(30.0f) + (ul.M(32.0f) * f2), rectF6.centerY(), (f3 - f2) * d, -1, canvas);
                canvas2 = canvas;
            } else {
                canvas2 = canvas;
            }
            canvas2.restore();
        }
        canvas2.restore();
        canvas2.save();
        canvas2.translate(rectF3.centerX() + ul.M(2.0f), rectF3.centerY());
        float a3 = this.G.a(0.1f);
        canvas2.scale(a3, a3);
        float M13 = ul.M(6.0f);
        float M14 = ul.M(3.0f);
        float f15 = -M14;
        canvas2.drawLine(-M13, f15, 0.0f, M14, paint2);
        canvas.drawLine(0.0f, M14, M13, f15, paint2);
        canvas.restore();
        canvas.save();
        canvas.translate(rectF4.centerX() + ul.M(f3), rectF4.centerY());
        float a4 = this.J.a(0.1f);
        canvas.scale(a4, a4);
        canvas.drawCircle(0.0f, -ul.M(5.0f), ul.M(1.66f), paint);
        canvas.drawCircle(0.0f, 0.0f, ul.M(1.66f), paint);
        canvas.drawCircle(0.0f, ul.M(5.0f), ul.M(1.66f), paint);
        float d3 = this.Q.d(this.P);
        if (d3 > 0.0f) {
            canvas.translate(-ul.O(8.166f), ul.O(3.5f));
            float f16 = (d3 * 0.5f) + 0.5f;
            canvas.scale(f16, f16);
            int r1 = svb.r1(0.4f, -1);
            Paint paint4 = this.e;
            paint4.setColor(r1);
            canvas.drawPath(this.f, paint4);
            float currentTimeMillis = ((System.currentTimeMillis() - this.K) % 450) / 450.0f;
            float f17 = 0.5f + currentTimeMillis;
            canvas.save();
            canvas.clipRect(-ul.M(5.0f), ul.T1(-ul.O(3.5f), ul.O(3.5f), currentTimeMillis), ul.M(5.0f), ul.T1(-ul.O(3.5f), ul.O(3.5f), f17));
            paint4.setColor(svb.r1(f3, -1));
            canvas.drawPath(this.f, paint4);
            canvas.restore();
            if (f17 > f3) {
                canvas.save();
                canvas.clipRect(-ul.M(5.0f), ul.T1(-ul.O(3.5f), ul.O(3.5f), 0.0f), ul.M(5.0f), ul.T1(-ul.O(3.5f), ul.O(3.5f), f17 - f3));
                paint4.setColor(svb.r1(f3, -1));
                canvas.drawPath(this.f, paint4);
                canvas.restore();
            }
            invalidate();
        }
        canvas.restore();
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Runnable runnable;
        Runnable runnable2;
        Runnable runnable3;
        if (motionEvent.getAction() == 0) {
            a(this.h0).c(false);
            int b = b(motionEvent);
            this.h0 = b;
            a(b).c(true);
        } else if (motionEvent.getAction() == 2) {
            if (b(motionEvent) != this.h0) {
                this.h0 = 0;
                a(0).c(false);
            }
        } else if (motionEvent.getAction() == 1) {
            int i = this.h0;
            if (i == 1 && (runnable3 = this.c0) != null) {
                runnable3.run();
            } else if (i == 2 && (runnable2 = this.d0) != null) {
                runnable2.run();
            } else if (i == 3 && (runnable = this.e0) != null) {
                runnable.run();
            }
            a(this.h0).c(false);
            this.h0 = 0;
        } else if (motionEvent.getAction() == 3) {
            a(this.h0).c(false);
            this.h0 = 0;
        }
        return this.h0 != 0;
    }

    public void setBack(boolean z) {
        this.L = z;
        invalidate();
    }

    public void setDownloading(boolean z) {
        if (this.P == z) {
            return;
        }
        this.P = z;
        invalidate();
    }

    public void setInsets(RectF rectF) {
        this.h.set(rectF);
    }

    public void setOnCloseClickListener(Runnable runnable) {
        this.c0 = runnable;
    }

    public void setOnCollapseClickListener(Runnable runnable) {
        this.d0 = runnable;
    }

    public void setOnMenuClickListener(Runnable runnable) {
        this.e0 = runnable;
    }

    public void setParentRenderNode(Object obj) {
        this.f0 = obj;
    }

    public void setWebView(WebView webView) {
        this.g0 = webView;
    }

    public void setInsets(Rect rect) {
        this.h.set(rect);
    }
}

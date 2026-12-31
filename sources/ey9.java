// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.RenderNode;
import android.os.Build;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class ey9 extends View {
    public boolean H;
    public dy9 I;
    public ceb J;
    public Object K;
    public i0f L;
    public String M;
    public final int[] N;
    public final int[] O;
    public boolean P;
    public final int a;
    public final xcb b;
    public ycb c;
    public final un d;
    public final RectF e;
    public final RectF f;
    public final ImageReceiver h;
    public boolean n;
    public ore r;
    public ore s;
    private final Path w;
    public final Paint x;
    public final a61 y;

    public ey9(Activity activity, int i, xcb xcbVar) {
        super(activity);
        this.d = new un(this, 0L, 320L, t43.h);
        this.e = new RectF();
        this.f = new RectF();
        this.h = new ImageReceiver(this);
        this.w = new Path();
        this.x = new Paint(1);
        this.y = new a61(this);
        this.N = new int[2];
        this.O = new int[2];
        this.a = i;
        this.b = xcbVar;
    }

    public final void a() {
        String r;
        dy9 dy9Var = this.I;
        if (dy9Var == null) {
            return;
        }
        switch (dy9Var.b) {
            case 0:
                r = iif.r((s8d) dy9Var.c);
                break;
            default:
                r = ((iqb) dy9Var.c).title;
                break;
        }
        this.r = new ore(r, 16.0f, pm.o());
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.I.a());
        if (spannableStringBuilder.toString().contains(">")) {
            spannableStringBuilder.clear();
            spannableStringBuilder.append((CharSequence) pm.I2(this.I.a(), false));
        } else {
            spannableStringBuilder.append((CharSequence) " ");
            spannableStringBuilder.append((CharSequence) ">");
            fn2 fn2Var = new fn2(R.drawable.settings_arrow, 0);
            fn2Var.L = 1.25f;
            fn2Var.M = 1.25f;
            spannableStringBuilder.setSpan(fn2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        }
        this.s = new ore(spannableStringBuilder, 14.0f, null);
        dy9 dy9Var2 = this.I;
        byte b = dy9Var2.b;
        ImageReceiver imageReceiver = this.h;
        switch (b) {
            case 0:
                nd0 nd0Var = new nd0((wue) null);
                s8d s8dVar = (s8d) dy9Var2.c;
                nd0Var.p(s8dVar);
                imageReceiver.S(s8dVar, nd0Var, null);
                break;
            default:
                nd0 nd0Var2 = new nd0((wue) null);
                iqb iqbVar = (iqb) dy9Var2.c;
                nd0Var2.o(iqbVar);
                imageReceiver.S(iqbVar, nd0Var2, null);
                break;
        }
        this.n = true;
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float f;
        float f2;
        Object obj;
        float e = this.d.e(this.H);
        ore oreVar = this.r;
        if (oreVar == null || this.s == null || e <= 0.0f) {
            return;
        }
        oreVar.p = getWidth() * 0.7f;
        this.s.p = getWidth() * 0.7f;
        float M = pm.M(5.0f);
        float M2 = pm.M(10.0f);
        float M3 = pm.M(32.0f);
        float M4 = pm.M(2.0f);
        float M5 = pm.M(11.0f);
        float max = Math.max(Math.min(pm.M(200.0f), getWidth() * 0.8f), Math.max(this.r.c, this.s.c) + (this.n ? M5 + M3 + M5 : 0.0f) + M + pm.M(15.0f) + M);
        float max2 = Math.max(this.n ? M3 : 0.0f, this.s.h() + this.r.h() + M4) + M2 + M2;
        float V1 = pm.V1(0.6f, 1.0f, e) * this.y.a(0.05f);
        float M6 = (1.0f - e) * pm.M(15.0f);
        float width = (getWidth() - max) / 2.0f;
        float height = (getHeight() - max2) / 2.0f;
        float width2 = (getWidth() + max) / 2.0f;
        float height2 = (getHeight() + max2) / 2.0f;
        RectF rectF = this.e;
        rectF.set(width, height, width2, height2);
        RectF rectF2 = this.f;
        rectF2.set(rectF);
        pm.j3(rectF2, V1, rectF2.centerX(), rectF2.centerY());
        rectF2.offset(0.0f, M6);
        int i = Build.VERSION.SDK_INT;
        Paint paint = this.x;
        if (i < 29 || (obj = this.K) == null || this.J == null) {
            f = M;
            f2 = 2.0f;
            paint.setColor(ave.q1(e, -587202560));
            canvas.drawRoundRect(rectF2, pm.M(12.0f), pm.M(12.0f), paint);
        } else {
            RenderNode h = jn0.h(obj);
            this.w.rewind();
            f2 = 2.0f;
            f = M;
            this.w.addRoundRect(rectF2, pm.M(12.0f), pm.M(12.0f), Path.Direction.CW);
            getLocationOnScreen(this.N);
            this.J.getLocationOnScreen(this.O);
            canvas.saveLayerAlpha(rectF2, (int) (255.0f * e), 31);
            canvas.clipPath(this.w);
            canvas.translate(r8[0] - r4[0], r8[1] - r4[1]);
            float max3 = Math.max(this.J.getWidth() / h.getWidth(), this.J.getHeight() / h.getHeight());
            canvas.scale(max3, max3);
            canvas.drawRenderNode(h);
            canvas.restore();
            paint.setColor(ave.q1(e, 1879048192));
            canvas.drawRoundRect(rectF2, pm.M(12.0f), pm.M(12.0f), paint);
        }
        canvas.save();
        canvas.translate(0.0f, M6);
        canvas.scale(V1, V1, rectF.centerX(), rectF.centerY());
        if (this.n) {
            float f3 = M3 / f2;
            ImageReceiver imageReceiver = this.h;
            imageReceiver.o0((int) f3);
            imageReceiver.g0(rectF.left + f + M5, rectF.centerY() - f3, M3, M3);
            imageReceiver.setAlpha(e);
            imageReceiver.g(canvas);
        }
        float centerY = rectF.centerY() - ((this.s.h() + (this.r.h() + M4)) / f2);
        ore oreVar2 = this.r;
        oreVar2.c(rectF.left + (this.n ? M5 + M3 + M5 : 0.0f) + f, (oreVar2.h() / f2) + centerY, e, -1, canvas);
        this.s.c(rectF.left + (this.n ? M3 + M5 + M5 : 0.0f) + f, (this.s.h() / f2) + this.r.h() + centerY + M4, e, ave.s(-16777216, -1610612737), canvas);
        canvas.restore();
    }

    @Override // android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        ycb ycbVar;
        boolean z = this.H;
        a61 a61Var = this.y;
        if (!z || this.I == null) {
            this.P = false;
            a61Var.c(false);
            return false;
        }
        int action = motionEvent.getAction();
        RectF rectF = this.e;
        byte b = 1;
        if (action == 0) {
            if (rectF.contains(motionEvent.getX(), motionEvent.getY())) {
                this.P = true;
                a61Var.c(true);
            }
        } else if (motionEvent.getAction() == 2) {
            if (a61Var.i && !rectF.contains(motionEvent.getX(), motionEvent.getY())) {
                a61Var.c(false);
            }
        } else if (motionEvent.getAction() == 1) {
            if (a61Var.i && (ycbVar = this.c) != null && this.I != null) {
                ycbVar.a(new cy9(this, b));
            }
            a61Var.c(false);
            this.P = false;
        } else if (motionEvent.getAction() == 3) {
            a61Var.c(false);
            this.P = false;
        }
        return this.P || a61Var.i;
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.h.H();
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.h.J();
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x003f, code lost:
    
        r0 = r9.L;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0041, code lost:
    
        if (r0 == null) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0043, code lost:
    
        r0.run();
        r9.L = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0048, code lost:
    
        r9.I = null;
        r9.M = r10;
        r0 = r9.a;
        r1 = new cy9(r9, r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0053, code lost:
    
        r0 = gg7.w1(r0);
        r5 = r0.S2;
        r6 = android.net.Uri.parse(r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0065, code lost:
    
        if (android.text.TextUtils.equals(r6.getHost(), r5) == false) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0067, code lost:
    
        r5 = r6.getPathSegments();
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x006f, code lost:
    
        if (r5.isEmpty() != false) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0071, code lost:
    
        r5 = r5.get(0);
        r6 = r6.getQueryParameter("ref");
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0081, code lost:
    
        if (android.text.TextUtils.isEmpty(r6) == false) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0083, code lost:
    
        r7 = r0.g2(r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0089, code lost:
    
        if ((r7 instanceof s8d) == false) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x008b, code lost:
    
        r1.a(new dy9(r10, (s8d) r7, (byte) 0));
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0098, code lost:
    
        if ((r7 instanceof iqb) == false) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x009a, code lost:
    
        r1.a(new dy9(r10, (iqb) r7, (byte) 1));
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00a5, code lost:
    
        r3 = r0.e2().A(r5, r6, new av6((java.lang.Object) r1, (java.lang.Object) r0, (java.lang.Object) r10, (byte) 9));
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00b5, code lost:
    
        r10 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00b6, code lost:
    
        qe4.g(r10, true);
        r1.a(r3);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void setLink(String str) {
        dy9 dy9Var;
        boolean isEmpty = TextUtils.isEmpty(str);
        xcb xcbVar = this.b;
        byte b = 0;
        i0f i0fVar = null;
        if (isEmpty) {
            i0f i0fVar2 = this.L;
            if (i0fVar2 != null) {
                i0fVar2.run();
                this.L = null;
            }
            if (this.H) {
                invalidate();
            }
            this.H = false;
            this.M = null;
            if (xcbVar != null) {
                xcbVar.run();
                return;
            }
            return;
        }
        if ((r0 = this.I) != null) {
            dy9Var = this.I;
            if (dy9Var == null) {
                return;
            } else {
                return;
            }
        }
        dy9Var = this.I;
        if (dy9Var == null && !this.H && TextUtils.equals(dy9Var.a, str)) {
            this.H = true;
            a();
            invalidate();
            if (xcbVar != null) {
                xcbVar.run();
                return;
            }
            return;
        }
        return;
        this.L = i0fVar;
    }
}

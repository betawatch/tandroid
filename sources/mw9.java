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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final class mw9 extends View {
    public boolean E;
    public lw9 F;
    public xdb G;
    public Object H;
    public i59 I;
    public String J;
    public final int[] K;
    public final int[] L;
    public boolean M;
    public final int a;
    public final tcb b;
    public vcb c;
    public final lm d;
    public final RectF e;
    public final RectF f;
    public final ImageReceiver h;
    public boolean n;
    public enb r;
    public enb s;
    private final Path w;
    public final Paint x;
    public final w41 y;

    public mw9(Activity activity, int i, tcb tcbVar) {
        super(activity);
        this.d = new lm(this, 0L, 320L, t43.h);
        this.e = new RectF();
        this.f = new RectF();
        this.h = new ImageReceiver(this);
        this.w = new Path();
        this.x = new Paint(1);
        this.y = new w41(this);
        this.K = new int[2];
        this.L = new int[2];
        this.a = i;
        this.b = tcbVar;
    }

    public final void a() {
        lw9 lw9Var = this.F;
        if (lw9Var == null) {
            return;
        }
        this.r = new enb(lw9Var.b(), 16.0f, gl.o());
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.F.a());
        if (spannableStringBuilder.toString().contains(">")) {
            spannableStringBuilder.clear();
            spannableStringBuilder.append((CharSequence) gl.E2(this.F.a(), false));
        } else {
            spannableStringBuilder.append((CharSequence) " ");
            spannableStringBuilder.append((CharSequence) ">");
            fn2 fn2Var = new fn2(R.drawable.settings_arrow, 0);
            fn2Var.I = 1.25f;
            fn2Var.J = 1.25f;
            spannableStringBuilder.setSpan(fn2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        }
        this.s = new enb(spannableStringBuilder, 14.0f, null);
        this.F.d(this.h);
        this.n = true;
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float f;
        float f2;
        Object obj;
        float d = this.d.d(this.E);
        enb enbVar = this.r;
        if (enbVar == null || this.s == null || d <= 0.0f) {
            return;
        }
        enbVar.p = getWidth() * 0.7f;
        this.s.p = getWidth() * 0.7f;
        float M = gl.M(5.0f);
        float M2 = gl.M(10.0f);
        float M3 = gl.M(32.0f);
        float M4 = gl.M(2.0f);
        float M5 = gl.M(11.0f);
        float max = Math.max(Math.min(gl.M(200.0f), getWidth() * 0.8f), Math.max(this.r.c, this.s.c) + (this.n ? M5 + M3 + M5 : 0.0f) + M + gl.M(15.0f) + M);
        float max2 = Math.max(this.n ? M3 : 0.0f, this.s.h() + this.r.h() + M4) + M2 + M2;
        float S1 = gl.S1(0.6f, 1.0f, d) * this.y.a(0.05f);
        float M6 = (1.0f - d) * gl.M(15.0f);
        float width = (getWidth() - max) / 2.0f;
        float height = (getHeight() - max2) / 2.0f;
        float width2 = (getWidth() + max) / 2.0f;
        float height2 = (getHeight() + max2) / 2.0f;
        RectF rectF = this.e;
        rectF.set(width, height, width2, height2);
        RectF rectF2 = this.f;
        rectF2.set(rectF);
        gl.f3(rectF2, S1, rectF2.centerX(), rectF2.centerY());
        rectF2.offset(0.0f, M6);
        int i = Build.VERSION.SDK_INT;
        Paint paint = this.x;
        if (i < 29 || (obj = this.H) == null || this.G == null) {
            f = M;
            f2 = 2.0f;
            paint.setColor(pqb.p1(d, -587202560));
            canvas.drawRoundRect(rectF2, gl.M(12.0f), gl.M(12.0f), paint);
        } else {
            RenderNode f3 = rm0.f(obj);
            this.w.rewind();
            f2 = 2.0f;
            f = M;
            this.w.addRoundRect(rectF2, gl.M(12.0f), gl.M(12.0f), Path.Direction.CW);
            getLocationOnScreen(this.K);
            this.G.getLocationOnScreen(this.L);
            canvas.saveLayerAlpha(rectF2, (int) (255.0f * d), 31);
            canvas.clipPath(this.w);
            canvas.translate(r8[0] - r4[0], r8[1] - r4[1]);
            float max3 = Math.max(this.G.getWidth() / f3.getWidth(), this.G.getHeight() / f3.getHeight());
            canvas.scale(max3, max3);
            canvas.drawRenderNode(f3);
            canvas.restore();
            paint.setColor(pqb.p1(d, 1879048192));
            canvas.drawRoundRect(rectF2, gl.M(12.0f), gl.M(12.0f), paint);
        }
        canvas.save();
        canvas.translate(0.0f, M6);
        canvas.scale(S1, S1, rectF.centerX(), rectF.centerY());
        if (this.n) {
            float f4 = M3 / f2;
            ImageReceiver imageReceiver = this.h;
            imageReceiver.q0((int) f4);
            imageReceiver.i0(rectF.left + f + M5, rectF.centerY() - f4, M3, M3);
            imageReceiver.setAlpha(d);
            imageReceiver.h(canvas, null);
        }
        float centerY = rectF.centerY() - ((this.s.h() + (this.r.h() + M4)) / f2);
        enb enbVar2 = this.r;
        enbVar2.c(rectF.left + (this.n ? M5 + M3 + M5 : 0.0f) + f, (enbVar2.h() / f2) + centerY, d, -1, canvas);
        this.s.c(rectF.left + (this.n ? M3 + M5 + M5 : 0.0f) + f, (this.s.h() / f2) + this.r.h() + centerY + M4, d, pqb.v(-16777216, -1610612737), canvas);
        canvas.restore();
    }

    @Override // android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        vcb vcbVar;
        boolean z = this.E;
        w41 w41Var = this.y;
        if (!z || this.F == null) {
            this.M = false;
            w41Var.c(false);
            return false;
        }
        int action = motionEvent.getAction();
        RectF rectF = this.e;
        byte b = 1;
        if (action == 0) {
            if (rectF.contains(motionEvent.getX(), motionEvent.getY())) {
                this.M = true;
                w41Var.c(true);
            }
        } else if (motionEvent.getAction() == 2) {
            if (w41Var.i && !rectF.contains(motionEvent.getX(), motionEvent.getY())) {
                w41Var.c(false);
            }
        } else if (motionEvent.getAction() == 1) {
            if (w41Var.i && (vcbVar = this.c) != null && this.F != null) {
                vcbVar.a(new iw9(this, b));
            }
            w41Var.c(false);
            this.M = false;
        } else if (motionEvent.getAction() == 3) {
            w41Var.c(false);
            this.M = false;
        }
        return this.M || w41Var.i;
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.h.I();
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.h.K();
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x003f, code lost:
    
        r0 = r9.I;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0041, code lost:
    
        if (r0 == null) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0043, code lost:
    
        r0.run();
        r9.I = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0048, code lost:
    
        r9.F = null;
        r9.J = r10;
        r0 = r9.a;
        r1 = new iw9(r9, r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0053, code lost:
    
        r0 = ce7.s1(r0);
        r5 = r0.N2;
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
    
        r2 = r5.get(0);
        r5 = r6.getQueryParameter("ref");
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0081, code lost:
    
        if (android.text.TextUtils.isEmpty(r5) == false) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0083, code lost:
    
        r6 = r0.c2(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0089, code lost:
    
        if ((r6 instanceof org.telegram.tgnet.TLRPC.User) == false) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x008b, code lost:
    
        r1.a(new jw9(r10, (org.telegram.tgnet.TLRPC.User) r6));
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0098, code lost:
    
        if ((r6 instanceof org.telegram.tgnet.TLRPC.Chat) == false) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x009a, code lost:
    
        r1.a(new kw9(r10, (org.telegram.tgnet.TLRPC.Chat) r6));
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00a5, code lost:
    
        r3 = r0.a2().a(r2, r5, new uu7((java.lang.Object) r1, (java.lang.Object) r0, (java.lang.Object) r10, (byte) 5));
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00b4, code lost:
    
        r10 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00b5, code lost:
    
        yc4.g(r10, true);
        r1.a(r3);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void setLink(String str) {
        lw9 lw9Var;
        boolean isEmpty = TextUtils.isEmpty(str);
        tcb tcbVar = this.b;
        byte b = 0;
        i59 i59Var = null;
        if (isEmpty) {
            i59 i59Var2 = this.I;
            if (i59Var2 != null) {
                i59Var2.run();
                this.I = null;
            }
            if (this.E) {
                invalidate();
            }
            this.E = false;
            this.J = null;
            if (tcbVar != null) {
                tcbVar.run();
                return;
            }
            return;
        }
        if ((r0 = this.F) != null) {
            lw9Var = this.F;
            if (lw9Var == null) {
                return;
            } else {
                return;
            }
        }
        lw9Var = this.F;
        if (lw9Var == null && !this.E && TextUtils.equals(lw9Var.a, str)) {
            this.E = true;
            a();
            invalidate();
            if (tcbVar != null) {
                tcbVar.run();
                return;
            }
            return;
        }
        return;
        this.I = i59Var;
    }
}

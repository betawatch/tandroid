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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class c4a extends View {
    public boolean H;
    public b4a I;
    public glb J;
    public Object K;
    public mre L;
    public String M;
    public final int[] N;
    public final int[] O;
    public boolean P;
    public final int a;
    public final bkb b;
    public dkb c;
    public final sn d;
    public final RectF e;
    public final RectF f;
    public final ImageReceiver h;
    public boolean n;
    public mie r;
    public mie s;
    private final Path w;
    public final Paint x;
    public final m61 y;

    public c4a(Activity activity, int i, bkb bkbVar) {
        super(activity);
        this.d = new sn(this, 0L, 320L, i63.h);
        this.e = new RectF();
        this.f = new RectF();
        this.h = new ImageReceiver(this);
        this.w = new Path();
        this.x = new Paint(1);
        this.y = new m61(this);
        this.N = new int[2];
        this.O = new int[2];
        this.a = i;
        this.b = bkbVar;
    }

    public final void a() {
        String r;
        b4a b4aVar = this.I;
        if (b4aVar == null) {
            return;
        }
        switch (b4aVar.b) {
            case 0:
                r = faf.r((k2d) b4aVar.c);
                break;
            default:
                r = ((bxb) b4aVar.c).title;
                break;
        }
        this.r = new mie(r, 16.0f, nm.o());
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.I.a());
        if (spannableStringBuilder.toString().contains(">")) {
            spannableStringBuilder.clear();
            spannableStringBuilder.append((CharSequence) nm.I2(this.I.a(), false));
        } else {
            spannableStringBuilder.append((CharSequence) " ");
            spannableStringBuilder.append((CharSequence) ">");
            to2 to2Var = new to2(R.drawable.settings_arrow, 0);
            to2Var.L = 1.25f;
            to2Var.M = 1.25f;
            spannableStringBuilder.setSpan(to2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        }
        this.s = new mie(spannableStringBuilder, 14.0f, null);
        b4a b4aVar2 = this.I;
        byte b = b4aVar2.b;
        ImageReceiver imageReceiver = this.h;
        switch (b) {
            case 0:
                sd0 sd0Var = new sd0((ule) null);
                k2d k2dVar = (k2d) b4aVar2.c;
                sd0Var.p(k2dVar);
                imageReceiver.S(k2dVar, sd0Var, null);
                break;
            default:
                sd0 sd0Var2 = new sd0((ule) null);
                bxb bxbVar = (bxb) b4aVar2.c;
                sd0Var2.o(bxbVar);
                imageReceiver.S(bxbVar, sd0Var2, null);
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
        mie mieVar = this.r;
        if (mieVar == null || this.s == null || e <= 0.0f) {
            return;
        }
        mieVar.p = getWidth() * 0.7f;
        this.s.p = getWidth() * 0.7f;
        float M = nm.M(5.0f);
        float M2 = nm.M(10.0f);
        float M3 = nm.M(32.0f);
        float M4 = nm.M(2.0f);
        float M5 = nm.M(11.0f);
        float max = Math.max(Math.min(nm.M(200.0f), getWidth() * 0.8f), Math.max(this.r.c, this.s.c) + (this.n ? M5 + M3 + M5 : 0.0f) + M + nm.M(15.0f) + M);
        float max2 = Math.max(this.n ? M3 : 0.0f, this.s.h() + this.r.h() + M4) + M2 + M2;
        float V1 = nm.V1(0.6f, 1.0f, e) * this.y.a(0.05f);
        float M6 = (1.0f - e) * nm.M(15.0f);
        float width = (getWidth() - max) / 2.0f;
        float height = (getHeight() - max2) / 2.0f;
        float width2 = (getWidth() + max) / 2.0f;
        float height2 = (getHeight() + max2) / 2.0f;
        RectF rectF = this.e;
        rectF.set(width, height, width2, height2);
        RectF rectF2 = this.f;
        rectF2.set(rectF);
        nm.j3(rectF2, V1, rectF2.centerX(), rectF2.centerY());
        rectF2.offset(0.0f, M6);
        int i = Build.VERSION.SDK_INT;
        Paint paint = this.x;
        if (i < 29 || (obj = this.K) == null || this.J == null) {
            f = M;
            f2 = 2.0f;
            paint.setColor(yle.q1(e, -587202560));
            canvas.drawRoundRect(rectF2, nm.M(12.0f), nm.M(12.0f), paint);
        } else {
            RenderNode h = pn0.h(obj);
            this.w.rewind();
            f2 = 2.0f;
            f = M;
            this.w.addRoundRect(rectF2, nm.M(12.0f), nm.M(12.0f), Path.Direction.CW);
            getLocationOnScreen(this.N);
            this.J.getLocationOnScreen(this.O);
            canvas.saveLayerAlpha(rectF2, (int) (255.0f * e), 31);
            canvas.clipPath(this.w);
            canvas.translate(r8[0] - r4[0], r8[1] - r4[1]);
            float max3 = Math.max(this.J.getWidth() / h.getWidth(), this.J.getHeight() / h.getHeight());
            canvas.scale(max3, max3);
            canvas.drawRenderNode(h);
            canvas.restore();
            paint.setColor(yle.q1(e, 1879048192));
            canvas.drawRoundRect(rectF2, nm.M(12.0f), nm.M(12.0f), paint);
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
        mie mieVar2 = this.r;
        mieVar2.c(rectF.left + (this.n ? M5 + M3 + M5 : 0.0f) + f, (mieVar2.h() / f2) + centerY, e, -1, canvas);
        this.s.c(rectF.left + (this.n ? M3 + M5 + M5 : 0.0f) + f, (this.s.h() / f2) + this.r.h() + centerY + M4, e, yle.s(-16777216, -1610612737), canvas);
        canvas.restore();
    }

    @Override // android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        dkb dkbVar;
        boolean z = this.H;
        m61 m61Var = this.y;
        if (!z || this.I == null) {
            this.P = false;
            m61Var.c(false);
            return false;
        }
        int action = motionEvent.getAction();
        RectF rectF = this.e;
        byte b = 1;
        if (action == 0) {
            if (rectF.contains(motionEvent.getX(), motionEvent.getY())) {
                this.P = true;
                m61Var.c(true);
            }
        } else if (motionEvent.getAction() == 2) {
            if (m61Var.i && !rectF.contains(motionEvent.getX(), motionEvent.getY())) {
                m61Var.c(false);
            }
        } else if (motionEvent.getAction() == 1) {
            if (m61Var.i && (dkbVar = this.c) != null && this.I != null) {
                dkbVar.a(new a4a(this, b));
            }
            m61Var.c(false);
            this.P = false;
        } else if (motionEvent.getAction() == 3) {
            m61Var.c(false);
            this.P = false;
        }
        return this.P || m61Var.i;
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
        r1 = new a4a(r9, r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0053, code lost:
    
        r0 = mk7.w1(r0);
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
    
        if ((r7 instanceof k2d) == false) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x008b, code lost:
    
        r1.a(new b4a(r10, (k2d) r7, (byte) 0));
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0098, code lost:
    
        if ((r7 instanceof bxb) == false) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x009a, code lost:
    
        r1.a(new b4a(r10, (bxb) r7, (byte) 1));
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00a5, code lost:
    
        r3 = r0.e2().a(r5, r6, new wy6((java.lang.Object) r1, (java.lang.Object) r0, (java.lang.Object) r10, (byte) 9));
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00b5, code lost:
    
        r10 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00b6, code lost:
    
        ug4.g(r10, true);
        r1.a(r3);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void setLink(String str) {
        b4a b4aVar;
        boolean isEmpty = TextUtils.isEmpty(str);
        bkb bkbVar = this.b;
        byte b = 0;
        mre mreVar = null;
        if (isEmpty) {
            mre mreVar2 = this.L;
            if (mreVar2 != null) {
                mreVar2.run();
                this.L = null;
            }
            if (this.H) {
                invalidate();
            }
            this.H = false;
            this.M = null;
            if (bkbVar != null) {
                bkbVar.run();
                return;
            }
            return;
        }
        if ((r0 = this.I) != null) {
            b4aVar = this.I;
            if (b4aVar == null) {
                return;
            } else {
                return;
            }
        }
        b4aVar = this.I;
        if (b4aVar == null && !this.H && TextUtils.equals(b4aVar.a, str)) {
            this.H = true;
            a();
            invalidate();
            if (bkbVar != null) {
                bkbVar.run();
                return;
            }
            return;
        }
        return;
        this.L = mreVar;
    }
}

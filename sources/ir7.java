// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public abstract class ir7 extends FrameLayout {
    public final RectF H;
    public final Paint I;
    public final RectF J;
    public final RectF K;
    private final Path L;
    public boolean M;
    public final sn N;
    public mie O;
    private final Path P;
    public boolean Q;
    public final xn0 a;
    public final xa b;
    public ArrayList c;
    public ArrayList d;
    public ArrayList e;
    public int f;
    public final yv6 h;
    public final m61 n;
    public final RectF r;
    public final RectF s;
    public final Paint w;
    public mie x;
    private final Path y;

    /* JADX WARN: Type inference failed for: r5v0, types: [dr7] */
    public ir7(Activity activity, y73 y73Var, tn0 tn0Var) {
        super(activity);
        this.c = new ArrayList();
        this.d = new ArrayList();
        this.e = new ArrayList();
        final okb okbVar = (okb) this;
        this.h = new yv6(okbVar, (byte) 20);
        this.n = new m61(this);
        this.r = new RectF();
        this.s = new RectF();
        final byte b = 1;
        Paint paint = new Paint(1);
        this.w = paint;
        Path path = new Path();
        this.y = path;
        this.H = new RectF();
        this.I = new Paint(1);
        this.J = new RectF();
        this.K = new RectF();
        this.L = new Path();
        this.N = new sn(this, 0L, 320L, i63.h);
        this.P = new Path();
        this.Q = true;
        path.rewind();
        path.moveTo(-nm.M(4.33f), -nm.M(4.33f));
        path.lineTo(nm.M(4.33f), nm.M(4.33f));
        path.moveTo(-nm.M(4.33f), nm.M(4.33f));
        path.lineTo(nm.M(4.33f), -nm.M(4.33f));
        final byte b2 = 0;
        this.a = new xn0(tn0Var, this, 0, !okbVar.S.v0.c());
        setPadding(nm.M(12.0f), nm.M(12.0f), nm.M(12.0f), nm.M(44.0f));
        xa xaVar = new xa(okbVar, activity, t9f.w0, (dr7) new nbf() { // from class: dr7
            @Override // nbf
            public final void a(Object obj, Object obj2) {
                byte b3 = b2;
                int i = 0;
                okb okbVar2 = okbVar;
                switch (b3) {
                    case 0:
                        ArrayList arrayList = (ArrayList) obj;
                        f8f f8fVar = (f8f) obj2;
                        f8fVar.M();
                        int i2 = 0;
                        for (int i3 = 0; i3 < okbVar2.d.size(); i3++) {
                            Integer num = (Integer) okbVar2.d.get(i3);
                            int intValue = num.intValue();
                            fib fibVar = (fib) okbVar2.c.get(intValue);
                            int i4 = gr7.b;
                            v6f M = v6f.M(gr7.class);
                            M.d = intValue;
                            M.H = fibVar;
                            M.A = i2;
                            M.N(okbVar2.f == intValue);
                            M.f = okbVar2.e.contains(num);
                            M.E = new v0(okbVar2, intValue, (byte) 13);
                            arrayList.add(M);
                            if (okbVar2.e.contains(num)) {
                                i2++;
                            }
                        }
                        f8fVar.L();
                        break;
                    default:
                        ((Integer) obj).getClass();
                        ArrayList arrayList2 = (ArrayList) obj2;
                        okbVar2.d.clear();
                        int size = arrayList2.size();
                        while (i < size) {
                            Object obj3 = arrayList2.get(i);
                            i++;
                            okbVar2.d.add(Integer.valueOf(((v6f) obj3).d));
                        }
                        nm.e0(okbVar2.b, new mc7(okbVar2, (byte) 3));
                        break;
                }
            }
        }, new b96(okbVar, (byte) 22), y73Var);
        this.b = xaVar;
        xaVar.j3.r = false;
        xaVar.setClipToPadding(false);
        xaVar.setClipChildren(false);
        xaVar.setPadding(nm.M(2.0f), 0, nm.M(2.0f), 0);
        addView(xaVar, euh.e(-2, ex7.E1, 85));
        xaVar.I1(true);
        xaVar.N1(new nbf() { // from class: dr7
            @Override // nbf
            public final void a(Object obj, Object obj2) {
                byte b3 = b;
                int i = 0;
                okb okbVar2 = okbVar;
                switch (b3) {
                    case 0:
                        ArrayList arrayList = (ArrayList) obj;
                        f8f f8fVar = (f8f) obj2;
                        f8fVar.M();
                        int i2 = 0;
                        for (int i3 = 0; i3 < okbVar2.d.size(); i3++) {
                            Integer num = (Integer) okbVar2.d.get(i3);
                            int intValue = num.intValue();
                            fib fibVar = (fib) okbVar2.c.get(intValue);
                            int i4 = gr7.b;
                            v6f M = v6f.M(gr7.class);
                            M.d = intValue;
                            M.H = fibVar;
                            M.A = i2;
                            M.N(okbVar2.f == intValue);
                            M.f = okbVar2.e.contains(num);
                            M.E = new v0(okbVar2, intValue, (byte) 13);
                            arrayList.add(M);
                            if (okbVar2.e.contains(num)) {
                                i2++;
                            }
                        }
                        f8fVar.L();
                        break;
                    default:
                        ((Integer) obj).getClass();
                        ArrayList arrayList2 = (ArrayList) obj2;
                        okbVar2.d.clear();
                        int size = arrayList2.size();
                        while (i < size) {
                            Object obj3 = arrayList2.get(i);
                            i++;
                            okbVar2.d.add(Integer.valueOf(((v6f) obj3).d));
                        }
                        nm.e0(okbVar2.b, new mc7(okbVar2, (byte) 3));
                        break;
                }
            }
        }, true);
        d(false, false);
        setWillNotDraw(false);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeJoin(Paint.Join.ROUND);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setColor(-1);
    }

    public abstract void a(xn0 xn0Var, Canvas canvas, RectF rectF, float f);

    public final void b(Canvas canvas, RectF rectF, float f, float f2) {
        if (f2 < 1.0f) {
            canvas.saveLayerAlpha(rectF, (int) (255.0f * f2), 31);
        }
        boolean c = ((okb) this).S.v0.c();
        Paint paint = this.I;
        xn0 xn0Var = this.a;
        if (c) {
            a(xn0Var, canvas, rectF, f);
            paint.setAlpha(38);
            canvas.drawRoundRect(rectF, f, f, paint);
        } else {
            Paint[] d = xn0Var.d();
            if (d[1] == null) {
                paint.setAlpha(128);
                canvas.drawRoundRect(rectF, f, f, paint);
            } else {
                Paint paint2 = d[0];
                if (paint2 != null) {
                    canvas.drawRoundRect(rectF, f, f, paint2);
                }
                Paint paint3 = d[1];
                if (paint3 != null) {
                    canvas.drawRoundRect(rectF, f, f, paint3);
                }
                paint.setAlpha((int) (f2 * 51.0f));
                canvas.drawRoundRect(rectF, f, f, paint);
            }
        }
        if (f2 < 1.0f) {
            canvas.restore();
        }
    }

    public final int c(int i) {
        if (!this.d.contains(Integer.valueOf(i))) {
            return -1;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < Math.min(i, this.c.size()); i3++) {
            if (this.d.contains(Integer.valueOf(i3))) {
                i2++;
            }
        }
        return i2;
    }

    public final void d(boolean z, boolean z2) {
        if (this.Q != z) {
            this.Q = z;
            xa xaVar = this.b;
            xaVar.animate().cancel();
            if (z2) {
                xaVar.setVisibility(0);
                nu8.u(xaVar.animate().alpha(z ? 1.0f : 0.0f).scaleX(z ? 1.0f : 0.65f).scaleY(z ? 1.0f : 0.65f).setListener(new wl4(this, z, (byte) 15)).setUpdateListener(new na6(this, (byte) 9)), i63.h, 360L);
            } else {
                xaVar.setVisibility(z ? 0 : 8);
                xaVar.setAlpha(z ? 1.0f : 0.0f);
                xaVar.setScaleX(z ? 1.0f : 0.65f);
                xaVar.setScaleY(z ? 1.0f : 0.65f);
                invalidate();
            }
            if (z && this.M) {
                this.M = false;
                invalidate();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float a = this.n.a(0.1f);
        canvas.save();
        float width = getWidth() - nm.M(42.0f);
        float height = getHeight() - nm.M(34.0f);
        float width2 = getWidth() - nm.M(12.0f);
        float height2 = getHeight() - nm.M(4.0f);
        RectF rectF = this.r;
        rectF.set(width, height, width2, height2);
        RectF rectF2 = this.s;
        rectF2.set(rectF);
        rectF2.inset(-nm.M(8.0f), -nm.M(8.0f));
        canvas.scale(a, a, rectF.centerX(), rectF.centerY());
        b(canvas, rectF, rectF.width() / 2.0f, 1.0f);
        float M = nm.M(2.0f);
        Paint paint = this.w;
        paint.setStrokeWidth(M);
        paint.setAlpha(ex7.d4);
        canvas.drawCircle(rectF.centerX(), rectF.centerY(), (rectF.width() / 2.0f) - nm.M(0.9f), paint);
        mie mieVar = this.x;
        xa xaVar = this.b;
        if (mieVar != null) {
            mieVar.c(rectF.centerX() - (this.x.c / 2.0f), rectF.centerY() - nm.M(0.6f), 1.0f - xaVar.getAlpha(), -1, canvas);
        }
        if (xaVar.getAlpha() > 0.0f) {
            canvas.save();
            canvas.translate(rectF.centerX(), rectF.centerY());
            paint.setAlpha((int) (xaVar.getAlpha() * 255.0f));
            canvas.drawPath(this.y, paint);
            canvas.restore();
        }
        canvas.restore();
        if (this.O != null) {
            float e = this.N.e(this.M);
            if (e > 0.0f) {
                float V1 = nm.V1(0.6f, 1.0f, e);
                float j = this.O.j() + nm.M(11.0f) + nm.M(11.0f);
                float M2 = nm.M(32.0f);
                float f = rectF.right - j;
                float M3 = (rectF.top - nm.M(9.66f)) - M2;
                float f2 = rectF.right;
                float M4 = rectF.top - nm.M(9.66f);
                RectF rectF3 = this.J;
                rectF3.set(f, M3, f2, M4);
                rectF3.set(rectF3.right - (rectF3.width() * V1), rectF3.bottom - (rectF3.height() * V1), rectF3.right, rectF3.bottom);
                rectF3.offset(0.0f, (1.0f - e) * nm.M(4.0f));
                this.L.rewind();
                float M5 = nm.M(8.0f);
                float f3 = rectF3.left;
                float f4 = rectF3.top;
                RectF rectF4 = this.K;
                rectF4.set(f3, f4, f3 + M5, f4 + M5);
                this.L.arcTo(rectF4, 180.0f, 90.0f, false);
                float f5 = rectF3.right;
                float f6 = rectF3.top;
                rectF4.set(f5 - M5, f6, f5, f6 + M5);
                this.L.arcTo(rectF4, 270.0f, 90.0f, false);
                float f7 = rectF3.right;
                float f8 = rectF3.bottom;
                rectF4.set(f7 - M5, f8 - M5, f7, f8);
                this.L.arcTo(rectF4, 0.0f, 90.0f, false);
                this.L.lineTo(rectF3.right - nm.M(8.0f), rectF3.bottom);
                this.L.lineTo(rectF3.right - nm.M(14.5f), rectF3.bottom + nm.M(5.66f));
                this.L.lineTo(rectF3.right - nm.M(21.0f), rectF3.bottom);
                float f9 = rectF3.left;
                float f10 = rectF3.bottom;
                rectF4.set(f9, f10 - M5, f9 + M5, f10);
                this.L.arcTo(rectF4, 90.0f, 90.0f, false);
                this.L.close();
                rectF3.bottom += nm.M(5.66f);
                canvas.save();
                canvas.clipPath(this.L);
                b(canvas, rectF3, M5, e);
                canvas.restore();
                canvas.save();
                canvas.scale(V1, V1, rectF3.right, rectF3.bottom);
                this.O.c((rectF.right - j) + nm.M(11.0f), (rectF.top - nm.M(9.66f)) - (M2 / 2.0f), e, -1, canvas);
                canvas.restore();
            }
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        xa xaVar = this.b;
        if (view != xaVar) {
            return super.drawChild(canvas, view, j);
        }
        float x = xaVar.getX();
        float y = xaVar.getY();
        float x2 = xaVar.getX() + xaVar.getWidth();
        float y2 = xaVar.getY() + xaVar.getHeight();
        RectF rectF = this.H;
        rectF.set(x, y, x2, y2);
        nm.j3(rectF, xaVar.getScaleX(), xaVar.getPivotX() + xaVar.getX(), xaVar.getPivotY() + xaVar.getY());
        b(canvas, rectF, nm.M(10.0f), xaVar.getAlpha());
        this.P.rewind();
        this.P.addRoundRect(rectF, nm.M(10.0f), nm.M(10.0f), Path.Direction.CW);
        canvas.save();
        canvas.clipPath(this.P);
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        xa xaVar = this.b;
        xaVar.setPivotX(xaVar.getWidth() - nm.M(15.0f));
        xaVar.setPivotY(xaVar.getHeight());
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(nm.M(176.0f), TLObject.FLAG_30));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean contains = this.r.contains(motionEvent.getX(), motionEvent.getY());
        int action = motionEvent.getAction();
        m61 m61Var = this.n;
        if (action == 0) {
            m61Var.c(contains);
            if (this.Q && !contains) {
                if (!this.H.contains(motionEvent.getX(), motionEvent.getY())) {
                    d(false, true);
                    return true;
                }
            }
        } else if (motionEvent.getAction() == 2) {
            if (!contains) {
                m61Var.c(false);
            }
        } else if (motionEvent.getAction() == 1) {
            if (m61Var.i) {
                d(!this.Q, true);
            }
            m61Var.c(false);
        } else if (motionEvent.getAction() == 3) {
            m61Var.c(false);
        }
        return m61Var.i || super.onTouchEvent(motionEvent);
    }

    public void setSelected(int i) {
        if (this.f == i) {
            return;
        }
        this.f = i;
        nm.e0(this.b, new fs0((Object) this, i, (byte) 2));
    }
}

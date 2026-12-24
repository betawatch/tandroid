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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public abstract class lx7 extends FrameLayout {
    public final RectF H;
    public final Paint I;
    public final RectF J;
    public final RectF K;
    private final Path L;
    public boolean M;
    public final io N;
    public z4c O;
    private final Path P;
    public boolean Q;
    public final xo0 a;
    public final za b;
    public ArrayList c;
    public ArrayList d;
    public ArrayList e;
    public int f;
    public final j57 h;
    public final v71 n;
    public final RectF r;
    public final RectF s;
    public final Paint w;
    public z4c x;
    private final Path y;

    /* JADX WARN: Type inference failed for: r5v0, types: [gx7] */
    public lx7(Activity activity, cb3 cb3Var, to0 to0Var) {
        super(activity);
        this.c = new ArrayList();
        this.d = new ArrayList();
        this.e = new ArrayList();
        final oub oubVar = (oub) this;
        this.h = new j57(oubVar, (byte) 16);
        this.n = new v71(this);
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
        this.N = new io(this, 0L, 320L, m93.h);
        this.P = new Path();
        this.Q = true;
        path.rewind();
        path.moveTo(-cn.M(4.33f), -cn.M(4.33f));
        path.lineTo(cn.M(4.33f), cn.M(4.33f));
        path.moveTo(-cn.M(4.33f), cn.M(4.33f));
        path.lineTo(cn.M(4.33f), -cn.M(4.33f));
        final byte b2 = 0;
        this.a = new xo0(to0Var, this, 0, !oubVar.S.v0.c());
        setPadding(cn.M(12.0f), cn.M(12.0f), cn.M(12.0f), cn.M(44.0f));
        za zaVar = new za(oubVar, activity, hwc.w0, (gx7) new dyc() { // from class: gx7
            @Override // dyc
            public final void a(Object obj, Object obj2) {
                byte b3 = b2;
                int i = 0;
                oub oubVar2 = oubVar;
                switch (b3) {
                    case 0:
                        ArrayList arrayList = (ArrayList) obj;
                        suc sucVar = (suc) obj2;
                        sucVar.M();
                        int i2 = 0;
                        for (int i3 = 0; i3 < oubVar2.d.size(); i3++) {
                            Integer num = (Integer) oubVar2.d.get(i3);
                            int intValue = num.intValue();
                            bsb bsbVar = (bsb) oubVar2.c.get(intValue);
                            int i4 = jx7.b;
                            htc M = htc.M(jx7.class);
                            M.d = intValue;
                            M.H = bsbVar;
                            M.A = i2;
                            M.N(oubVar2.f == intValue);
                            M.f = oubVar2.e.contains(num);
                            M.E = new v0(oubVar2, intValue, (byte) 13);
                            arrayList.add(M);
                            if (oubVar2.e.contains(num)) {
                                i2++;
                            }
                        }
                        sucVar.L();
                        break;
                    default:
                        ((Integer) obj).getClass();
                        ArrayList arrayList2 = (ArrayList) obj2;
                        oubVar2.d.clear();
                        int size = arrayList2.size();
                        while (i < size) {
                            Object obj3 = arrayList2.get(i);
                            i++;
                            oubVar2.d.add(Integer.valueOf(((htc) obj3).d));
                        }
                        cn.e0(oubVar2.b, new sj7(oubVar2, (byte) 2));
                        break;
                }
            }
        }, new xs6(oubVar, (byte) 19), cb3Var);
        this.b = zaVar;
        zaVar.j3.r = false;
        zaVar.setClipToPadding(false);
        zaVar.setClipChildren(false);
        zaVar.setPadding(cn.M(2.0f), 0, cn.M(2.0f), 0);
        addView(zaVar, mgf.e(-2, j38.E1, 85));
        zaVar.H1(true);
        zaVar.M1(new dyc() { // from class: gx7
            @Override // dyc
            public final void a(Object obj, Object obj2) {
                byte b3 = b;
                int i = 0;
                oub oubVar2 = oubVar;
                switch (b3) {
                    case 0:
                        ArrayList arrayList = (ArrayList) obj;
                        suc sucVar = (suc) obj2;
                        sucVar.M();
                        int i2 = 0;
                        for (int i3 = 0; i3 < oubVar2.d.size(); i3++) {
                            Integer num = (Integer) oubVar2.d.get(i3);
                            int intValue = num.intValue();
                            bsb bsbVar = (bsb) oubVar2.c.get(intValue);
                            int i4 = jx7.b;
                            htc M = htc.M(jx7.class);
                            M.d = intValue;
                            M.H = bsbVar;
                            M.A = i2;
                            M.N(oubVar2.f == intValue);
                            M.f = oubVar2.e.contains(num);
                            M.E = new v0(oubVar2, intValue, (byte) 13);
                            arrayList.add(M);
                            if (oubVar2.e.contains(num)) {
                                i2++;
                            }
                        }
                        sucVar.L();
                        break;
                    default:
                        ((Integer) obj).getClass();
                        ArrayList arrayList2 = (ArrayList) obj2;
                        oubVar2.d.clear();
                        int size = arrayList2.size();
                        while (i < size) {
                            Object obj3 = arrayList2.get(i);
                            i++;
                            oubVar2.d.add(Integer.valueOf(((htc) obj3).d));
                        }
                        cn.e0(oubVar2.b, new sj7(oubVar2, (byte) 2));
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

    public abstract void a(xo0 xo0Var, Canvas canvas, RectF rectF, float f);

    public final void b(Canvas canvas, RectF rectF, float f, float f2) {
        if (f2 < 1.0f) {
            canvas.saveLayerAlpha(rectF, (int) (255.0f * f2), 31);
        }
        boolean c = ((oub) this).S.v0.c();
        Paint paint = this.I;
        xo0 xo0Var = this.a;
        if (c) {
            a(xo0Var, canvas, rectF, f);
            paint.setAlpha(38);
            canvas.drawRoundRect(rectF, f, f, paint);
        } else {
            Paint[] d = xo0Var.d();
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
            za zaVar = this.b;
            zaVar.animate().cancel();
            if (z2) {
                zaVar.setVisibility(0);
                j19.u(zaVar.animate().alpha(z ? 1.0f : 0.0f).scaleX(z ? 1.0f : 0.65f).scaleY(z ? 1.0f : 0.65f).setListener(new yp4((byte) 15, this, z)).setUpdateListener(new bm6(this, r1)), m93.h, 360L);
            } else {
                zaVar.setVisibility(z ? (byte) 0 : (byte) 8);
                zaVar.setAlpha(z ? 1.0f : 0.0f);
                zaVar.setScaleX(z ? 1.0f : 0.65f);
                zaVar.setScaleY(z ? 1.0f : 0.65f);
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
        float width = getWidth() - cn.M(42.0f);
        float height = getHeight() - cn.M(34.0f);
        float width2 = getWidth() - cn.M(12.0f);
        float height2 = getHeight() - cn.M(4.0f);
        RectF rectF = this.r;
        rectF.set(width, height, width2, height2);
        RectF rectF2 = this.s;
        rectF2.set(rectF);
        rectF2.inset(-cn.M(8.0f), -cn.M(8.0f));
        canvas.scale(a, a, rectF.centerX(), rectF.centerY());
        b(canvas, rectF, rectF.width() / 2.0f, 1.0f);
        float M = cn.M(2.0f);
        Paint paint = this.w;
        paint.setStrokeWidth(M);
        paint.setAlpha(j38.d4);
        canvas.drawCircle(rectF.centerX(), rectF.centerY(), (rectF.width() / 2.0f) - cn.M(0.9f), paint);
        z4c z4cVar = this.x;
        za zaVar = this.b;
        if (z4cVar != null) {
            z4cVar.c(rectF.centerX() - (this.x.c / 2.0f), rectF.centerY() - cn.M(0.6f), 1.0f - zaVar.getAlpha(), -1, canvas);
        }
        if (zaVar.getAlpha() > 0.0f) {
            canvas.save();
            canvas.translate(rectF.centerX(), rectF.centerY());
            paint.setAlpha((int) (zaVar.getAlpha() * 255.0f));
            canvas.drawPath(this.y, paint);
            canvas.restore();
        }
        canvas.restore();
        if (this.O != null) {
            float e = this.N.e(this.M);
            if (e > 0.0f) {
                float V1 = cn.V1(0.6f, 1.0f, e);
                float j = this.O.j() + cn.M(11.0f) + cn.M(11.0f);
                float M2 = cn.M(32.0f);
                float f = rectF.right - j;
                float M3 = (rectF.top - cn.M(9.66f)) - M2;
                float f2 = rectF.right;
                float M4 = rectF.top - cn.M(9.66f);
                RectF rectF3 = this.J;
                rectF3.set(f, M3, f2, M4);
                rectF3.set(rectF3.right - (rectF3.width() * V1), rectF3.bottom - (rectF3.height() * V1), rectF3.right, rectF3.bottom);
                rectF3.offset(0.0f, (1.0f - e) * cn.M(4.0f));
                this.L.rewind();
                float M5 = cn.M(8.0f);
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
                this.L.lineTo(rectF3.right - cn.M(8.0f), rectF3.bottom);
                this.L.lineTo(rectF3.right - cn.M(14.5f), rectF3.bottom + cn.M(5.66f));
                this.L.lineTo(rectF3.right - cn.M(21.0f), rectF3.bottom);
                float f9 = rectF3.left;
                float f10 = rectF3.bottom;
                rectF4.set(f9, f10 - M5, f9 + M5, f10);
                this.L.arcTo(rectF4, 90.0f, 90.0f, false);
                this.L.close();
                rectF3.bottom += cn.M(5.66f);
                canvas.save();
                canvas.clipPath(this.L);
                b(canvas, rectF3, M5, e);
                canvas.restore();
                canvas.save();
                canvas.scale(V1, V1, rectF3.right, rectF3.bottom);
                this.O.c((rectF.right - j) + cn.M(11.0f), (rectF.top - cn.M(9.66f)) - (M2 / 2.0f), e, -1, canvas);
                canvas.restore();
            }
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        za zaVar = this.b;
        if (view != zaVar) {
            return super.drawChild(canvas, view, j);
        }
        float x = zaVar.getX();
        float y = zaVar.getY();
        float x2 = zaVar.getX() + zaVar.getWidth();
        float y2 = zaVar.getY() + zaVar.getHeight();
        RectF rectF = this.H;
        rectF.set(x, y, x2, y2);
        cn.i3(rectF, zaVar.getScaleX(), zaVar.getPivotX() + zaVar.getX(), zaVar.getPivotY() + zaVar.getY());
        b(canvas, rectF, cn.M(10.0f), zaVar.getAlpha());
        this.P.rewind();
        this.P.addRoundRect(rectF, cn.M(10.0f), cn.M(10.0f), Path.Direction.CW);
        canvas.save();
        canvas.clipPath(this.P);
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        za zaVar = this.b;
        zaVar.setPivotX(zaVar.getWidth() - cn.M(15.0f));
        zaVar.setPivotY(zaVar.getHeight());
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(cn.M(176.0f), TLObject.FLAG_30));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean contains = this.r.contains(motionEvent.getX(), motionEvent.getY());
        int action = motionEvent.getAction();
        v71 v71Var = this.n;
        if (action == 0) {
            v71Var.c(contains);
            if (this.Q && !contains) {
                if (!this.H.contains(motionEvent.getX(), motionEvent.getY())) {
                    d(false, true);
                    return true;
                }
            }
        } else if (motionEvent.getAction() == 2) {
            if (!contains) {
                v71Var.c(false);
            }
        } else if (motionEvent.getAction() == 1) {
            if (v71Var.i) {
                d(!this.Q, true);
            }
            v71Var.c(false);
        } else if (motionEvent.getAction() == 3) {
            v71Var.c(false);
        }
        return v71Var.i || super.onTouchEvent(motionEvent);
    }

    public void setSelected(int i) {
        if (this.f == i) {
            return;
        }
        this.f = i;
        cn.e0(this.b, new it0(this, i, (byte) 2));
    }
}

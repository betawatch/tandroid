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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public abstract class rl7 extends FrameLayout {
    public final RectF E;
    public final Paint F;
    public final RectF G;
    public final RectF H;
    private final Path I;
    public boolean J;
    public final mn K;
    public qnb L;
    private final Path M;
    public boolean N;
    public final xm0 a;
    public final wa b;
    public ArrayList c;
    public ArrayList d;
    public ArrayList e;
    public int f;
    public final c97 h;
    public final v51 n;
    public final RectF r;
    public final RectF s;
    public final Paint w;
    public qnb x;
    private final Path y;

    /* JADX WARN: Type inference failed for: r5v0, types: [ml7] */
    public rl7(Activity activity, f73 f73Var, tm0 tm0Var) {
        super(activity);
        this.c = new ArrayList();
        this.d = new ArrayList();
        this.e = new ArrayList();
        final odb odbVar = (odb) this;
        this.h = new c97(odbVar, (byte) 5);
        this.n = new v51(this);
        this.r = new RectF();
        this.s = new RectF();
        final byte b = 1;
        Paint paint = new Paint(1);
        this.w = paint;
        Path path = new Path();
        this.y = path;
        this.E = new RectF();
        this.F = new Paint(1);
        this.G = new RectF();
        this.H = new RectF();
        this.I = new Path();
        this.K = new mn(this, 0L, 320L, r53.h);
        this.M = new Path();
        this.N = true;
        path.rewind();
        path.moveTo(-hm.L(4.33f), -hm.L(4.33f));
        path.lineTo(hm.L(4.33f), hm.L(4.33f));
        path.moveTo(-hm.L(4.33f), hm.L(4.33f));
        path.lineTo(hm.L(4.33f), -hm.L(4.33f));
        final byte b2 = 0;
        this.a = new xm0(tm0Var, this, 0, !odbVar.P.s0.c());
        setPadding(hm.L(12.0f), hm.L(12.0f), hm.L(12.0f), hm.L(44.0f));
        wa waVar = new wa(odbVar, activity, aec.t0, (ml7) new kfc() { // from class: ml7
            @Override // kfc
            public final void a(Object obj, Object obj2) {
                byte b3 = b2;
                int i = 0;
                odb odbVar2 = odbVar;
                switch (b3) {
                    case 0:
                        ArrayList arrayList = (ArrayList) obj;
                        ncc nccVar = (ncc) obj2;
                        nccVar.M();
                        int i2 = 0;
                        for (int i3 = 0; i3 < odbVar2.d.size(); i3++) {
                            Integer num = (Integer) odbVar2.d.get(i3);
                            int intValue = num.intValue();
                            zab zabVar = (zab) odbVar2.c.get(intValue);
                            int i4 = pl7.b;
                            ebc K = ebc.K(pl7.class);
                            K.d = intValue;
                            K.H = zabVar;
                            K.A = i2;
                            K.L(odbVar2.f == intValue);
                            K.f = odbVar2.e.contains(num);
                            K.E = new w0(odbVar2, intValue, (byte) 12);
                            arrayList.add(K);
                            if (odbVar2.e.contains(num)) {
                                i2++;
                            }
                        }
                        nccVar.L();
                        break;
                    default:
                        ((Integer) obj).getClass();
                        ArrayList arrayList2 = (ArrayList) obj2;
                        odbVar2.d.clear();
                        int size = arrayList2.size();
                        while (i < size) {
                            Object obj3 = arrayList2.get(i);
                            i++;
                            odbVar2.d.add(Integer.valueOf(((ebc) obj3).d));
                        }
                        hm.d0(odbVar2.b, new nk7(odbVar2, (byte) 1));
                        break;
                }
            }
        }, new lh6(odbVar, (byte) 18), f73Var);
        this.b = waVar;
        waVar.g3.r = false;
        waVar.setClipToPadding(false);
        waVar.setClipChildren(false);
        waVar.setPadding(hm.L(2.0f), 0, hm.L(2.0f), 0);
        addView(waVar, dve.e(-2, op7.E1, 85));
        waVar.B1(true);
        waVar.G1(new kfc() { // from class: ml7
            @Override // kfc
            public final void a(Object obj, Object obj2) {
                byte b3 = b;
                int i = 0;
                odb odbVar2 = odbVar;
                switch (b3) {
                    case 0:
                        ArrayList arrayList = (ArrayList) obj;
                        ncc nccVar = (ncc) obj2;
                        nccVar.M();
                        int i2 = 0;
                        for (int i3 = 0; i3 < odbVar2.d.size(); i3++) {
                            Integer num = (Integer) odbVar2.d.get(i3);
                            int intValue = num.intValue();
                            zab zabVar = (zab) odbVar2.c.get(intValue);
                            int i4 = pl7.b;
                            ebc K = ebc.K(pl7.class);
                            K.d = intValue;
                            K.H = zabVar;
                            K.A = i2;
                            K.L(odbVar2.f == intValue);
                            K.f = odbVar2.e.contains(num);
                            K.E = new w0(odbVar2, intValue, (byte) 12);
                            arrayList.add(K);
                            if (odbVar2.e.contains(num)) {
                                i2++;
                            }
                        }
                        nccVar.L();
                        break;
                    default:
                        ((Integer) obj).getClass();
                        ArrayList arrayList2 = (ArrayList) obj2;
                        odbVar2.d.clear();
                        int size = arrayList2.size();
                        while (i < size) {
                            Object obj3 = arrayList2.get(i);
                            i++;
                            odbVar2.d.add(Integer.valueOf(((ebc) obj3).d));
                        }
                        hm.d0(odbVar2.b, new nk7(odbVar2, (byte) 1));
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

    public abstract void a(xm0 xm0Var, Canvas canvas, RectF rectF, float f);

    public final void b(Canvas canvas, RectF rectF, float f, float f2) {
        if (f2 < 1.0f) {
            canvas.saveLayerAlpha(rectF, (int) (255.0f * f2), 31);
        }
        boolean c = ((odb) this).P.s0.c();
        Paint paint = this.F;
        xm0 xm0Var = this.a;
        if (c) {
            a(xm0Var, canvas, rectF, f);
            paint.setAlpha(38);
            canvas.drawRoundRect(rectF, f, f, paint);
        } else {
            Paint[] d = xm0Var.d();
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
        if (this.N != z) {
            this.N = z;
            wa waVar = this.b;
            waVar.animate().cancel();
            if (z2) {
                waVar.setVisibility(0);
                um8.t(waVar.animate().alpha(z ? 1.0f : 0.0f).scaleX(z ? 1.0f : 0.65f).scaleY(z ? 1.0f : 0.65f).setListener(new kg4((byte) 16, this, z)).setUpdateListener(new ah4(this, (byte) 27)), r53.h, 360L);
            } else {
                waVar.setVisibility(z ? 0 : 8);
                waVar.setAlpha(z ? 1.0f : 0.0f);
                waVar.setScaleX(z ? 1.0f : 0.65f);
                waVar.setScaleY(z ? 1.0f : 0.65f);
                invalidate();
            }
            if (z && this.J) {
                this.J = false;
                invalidate();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float a = this.n.a(0.1f);
        canvas.save();
        float width = getWidth() - hm.L(42.0f);
        float height = getHeight() - hm.L(34.0f);
        float width2 = getWidth() - hm.L(12.0f);
        float height2 = getHeight() - hm.L(4.0f);
        RectF rectF = this.r;
        rectF.set(width, height, width2, height2);
        RectF rectF2 = this.s;
        rectF2.set(rectF);
        rectF2.inset(-hm.L(8.0f), -hm.L(8.0f));
        canvas.scale(a, a, rectF.centerX(), rectF.centerY());
        b(canvas, rectF, rectF.width() / 2.0f, 1.0f);
        float L = hm.L(2.0f);
        Paint paint = this.w;
        paint.setStrokeWidth(L);
        paint.setAlpha(op7.d4);
        canvas.drawCircle(rectF.centerX(), rectF.centerY(), (rectF.width() / 2.0f) - hm.L(0.9f), paint);
        qnb qnbVar = this.x;
        wa waVar = this.b;
        if (qnbVar != null) {
            qnbVar.c(rectF.centerX() - (this.x.c / 2.0f), rectF.centerY() - hm.L(0.6f), 1.0f - waVar.getAlpha(), -1, canvas);
        }
        if (waVar.getAlpha() > 0.0f) {
            canvas.save();
            canvas.translate(rectF.centerX(), rectF.centerY());
            paint.setAlpha((int) (waVar.getAlpha() * 255.0f));
            canvas.drawPath(this.y, paint);
            canvas.restore();
        }
        canvas.restore();
        if (this.L != null) {
            float d = this.K.d(this.J);
            if (d > 0.0f) {
                float R1 = hm.R1(0.6f, 1.0f, d);
                float j = this.L.j() + hm.L(11.0f) + hm.L(11.0f);
                float L2 = hm.L(32.0f);
                float f = rectF.right - j;
                float L3 = (rectF.top - hm.L(9.66f)) - L2;
                float f2 = rectF.right;
                float L4 = rectF.top - hm.L(9.66f);
                RectF rectF3 = this.G;
                rectF3.set(f, L3, f2, L4);
                rectF3.set(rectF3.right - (rectF3.width() * R1), rectF3.bottom - (rectF3.height() * R1), rectF3.right, rectF3.bottom);
                rectF3.offset(0.0f, (1.0f - d) * hm.L(4.0f));
                this.I.rewind();
                float L5 = hm.L(8.0f);
                float f3 = rectF3.left;
                float f4 = rectF3.top;
                RectF rectF4 = this.H;
                rectF4.set(f3, f4, f3 + L5, f4 + L5);
                this.I.arcTo(rectF4, 180.0f, 90.0f, false);
                float f5 = rectF3.right;
                float f6 = rectF3.top;
                rectF4.set(f5 - L5, f6, f5, f6 + L5);
                this.I.arcTo(rectF4, 270.0f, 90.0f, false);
                float f7 = rectF3.right;
                float f8 = rectF3.bottom;
                rectF4.set(f7 - L5, f8 - L5, f7, f8);
                this.I.arcTo(rectF4, 0.0f, 90.0f, false);
                this.I.lineTo(rectF3.right - hm.L(8.0f), rectF3.bottom);
                this.I.lineTo(rectF3.right - hm.L(14.5f), rectF3.bottom + hm.L(5.66f));
                this.I.lineTo(rectF3.right - hm.L(21.0f), rectF3.bottom);
                float f9 = rectF3.left;
                float f10 = rectF3.bottom;
                rectF4.set(f9, f10 - L5, f9 + L5, f10);
                this.I.arcTo(rectF4, 90.0f, 90.0f, false);
                this.I.close();
                rectF3.bottom += hm.L(5.66f);
                canvas.save();
                canvas.clipPath(this.I);
                b(canvas, rectF3, L5, d);
                canvas.restore();
                canvas.save();
                canvas.scale(R1, R1, rectF3.right, rectF3.bottom);
                this.L.c((rectF.right - j) + hm.L(11.0f), (rectF.top - hm.L(9.66f)) - (L2 / 2.0f), d, -1, canvas);
                canvas.restore();
            }
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        wa waVar = this.b;
        if (view != waVar) {
            return super.drawChild(canvas, view, j);
        }
        float x = waVar.getX();
        float y = waVar.getY();
        float x2 = waVar.getX() + waVar.getWidth();
        float y2 = waVar.getY() + waVar.getHeight();
        RectF rectF = this.E;
        rectF.set(x, y, x2, y2);
        hm.e3(rectF, waVar.getScaleX(), waVar.getPivotX() + waVar.getX(), waVar.getPivotY() + waVar.getY());
        b(canvas, rectF, hm.L(10.0f), waVar.getAlpha());
        this.M.rewind();
        this.M.addRoundRect(rectF, hm.L(10.0f), hm.L(10.0f), Path.Direction.CW);
        canvas.save();
        canvas.clipPath(this.M);
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        wa waVar = this.b;
        waVar.setPivotX(waVar.getWidth() - hm.L(15.0f));
        waVar.setPivotY(waVar.getHeight());
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(hm.L(176.0f), TLObject.FLAG_30));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean contains = this.r.contains(motionEvent.getX(), motionEvent.getY());
        int action = motionEvent.getAction();
        v51 v51Var = this.n;
        if (action == 0) {
            v51Var.c(contains);
            if (this.N && !contains) {
                if (!this.E.contains(motionEvent.getX(), motionEvent.getY())) {
                    d(false, true);
                    return true;
                }
            }
        } else if (motionEvent.getAction() == 2) {
            if (!contains) {
                v51Var.c(false);
            }
        } else if (motionEvent.getAction() == 1) {
            if (v51Var.i) {
                d(!this.N, true);
            }
            v51Var.c(false);
        } else if (motionEvent.getAction() == 3) {
            v51Var.c(false);
        }
        return v51Var.i || super.onTouchEvent(motionEvent);
    }

    public void setSelected(int i) {
        if (this.f == i) {
            return;
        }
        this.f = i;
        hm.d0(this.b, new jr0(this, i, (byte) 2));
    }
}

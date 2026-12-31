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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public abstract class dn7 extends FrameLayout {
    public final RectF H;
    public final Paint I;
    public final RectF J;
    public final RectF K;
    private final Path L;
    public boolean M;
    public final un N;
    public ore O;
    private final Path P;
    public boolean Q;
    public final rn0 a;
    public final za b;
    public ArrayList c;
    public ArrayList d;
    public ArrayList e;
    public int f;
    public final pt6 h;
    public final a61 n;
    public final RectF r;
    public final RectF s;
    public final Paint w;
    public ore x;
    private final Path y;

    /* JADX WARN: Type inference failed for: r5v0, types: [ym7] */
    public dn7(Activity activity, j63 j63Var, nn0 nn0Var) {
        super(activity);
        this.c = new ArrayList();
        this.d = new ArrayList();
        this.e = new ArrayList();
        final kdb kdbVar = (kdb) this;
        this.h = new pt6(kdbVar, (byte) 17);
        this.n = new a61(this);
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
        this.N = new un(this, 0L, 320L, t43.h);
        this.P = new Path();
        this.Q = true;
        path.rewind();
        path.moveTo(-pm.M(4.33f), -pm.M(4.33f));
        path.lineTo(pm.M(4.33f), pm.M(4.33f));
        path.moveTo(-pm.M(4.33f), pm.M(4.33f));
        path.lineTo(pm.M(4.33f), -pm.M(4.33f));
        final byte b2 = 0;
        this.a = new rn0(nn0Var, this, 0, !kdbVar.S.v0.c());
        setPadding(pm.M(12.0f), pm.M(12.0f), pm.M(12.0f), pm.M(44.0f));
        za zaVar = new za(kdbVar, activity, zhf.w0, (ym7) new rjf() { // from class: ym7
            @Override // rjf
            public final void a(Object obj, Object obj2) {
                byte b3 = b2;
                int i = 0;
                kdb kdbVar2 = kdbVar;
                switch (b3) {
                    case 0:
                        ArrayList arrayList = (ArrayList) obj;
                        kgf kgfVar = (kgf) obj2;
                        kgfVar.M();
                        int i2 = 0;
                        for (int i3 = 0; i3 < kdbVar2.d.size(); i3++) {
                            Integer num = (Integer) kdbVar2.d.get(i3);
                            int intValue = num.intValue();
                            bbb bbbVar = (bbb) kdbVar2.c.get(intValue);
                            int i4 = bn7.b;
                            aff M = aff.M(bn7.class);
                            M.d = intValue;
                            M.H = bbbVar;
                            M.A = i2;
                            M.N(kdbVar2.f == intValue);
                            M.f = kdbVar2.e.contains(num);
                            M.E = new v0(kdbVar2, intValue, (byte) 13);
                            arrayList.add(M);
                            if (kdbVar2.e.contains(num)) {
                                i2++;
                            }
                        }
                        kgfVar.L();
                        break;
                    default:
                        ((Integer) obj).getClass();
                        ArrayList arrayList2 = (ArrayList) obj2;
                        kdbVar2.d.clear();
                        int size = arrayList2.size();
                        while (i < size) {
                            Object obj3 = arrayList2.get(i);
                            i++;
                            kdbVar2.d.add(Integer.valueOf(((aff) obj3).d));
                        }
                        pm.e0(kdbVar2.b, new i87(kdbVar2, (byte) 3));
                        break;
                }
            }
        }, new q56(kdbVar, (byte) 24), j63Var);
        this.b = zaVar;
        zaVar.j3.r = false;
        zaVar.setClipToPadding(false);
        zaVar.setClipChildren(false);
        zaVar.setPadding(pm.M(2.0f), 0, pm.M(2.0f), 0);
        addView(zaVar, g2i.e(-2, ws7.E1, 85));
        zaVar.I1(true);
        zaVar.N1(new rjf() { // from class: ym7
            @Override // rjf
            public final void a(Object obj, Object obj2) {
                byte b3 = b;
                int i = 0;
                kdb kdbVar2 = kdbVar;
                switch (b3) {
                    case 0:
                        ArrayList arrayList = (ArrayList) obj;
                        kgf kgfVar = (kgf) obj2;
                        kgfVar.M();
                        int i2 = 0;
                        for (int i3 = 0; i3 < kdbVar2.d.size(); i3++) {
                            Integer num = (Integer) kdbVar2.d.get(i3);
                            int intValue = num.intValue();
                            bbb bbbVar = (bbb) kdbVar2.c.get(intValue);
                            int i4 = bn7.b;
                            aff M = aff.M(bn7.class);
                            M.d = intValue;
                            M.H = bbbVar;
                            M.A = i2;
                            M.N(kdbVar2.f == intValue);
                            M.f = kdbVar2.e.contains(num);
                            M.E = new v0(kdbVar2, intValue, (byte) 13);
                            arrayList.add(M);
                            if (kdbVar2.e.contains(num)) {
                                i2++;
                            }
                        }
                        kgfVar.L();
                        break;
                    default:
                        ((Integer) obj).getClass();
                        ArrayList arrayList2 = (ArrayList) obj2;
                        kdbVar2.d.clear();
                        int size = arrayList2.size();
                        while (i < size) {
                            Object obj3 = arrayList2.get(i);
                            i++;
                            kdbVar2.d.add(Integer.valueOf(((aff) obj3).d));
                        }
                        pm.e0(kdbVar2.b, new i87(kdbVar2, (byte) 3));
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

    public abstract void a(rn0 rn0Var, Canvas canvas, RectF rectF, float f);

    public final void b(Canvas canvas, RectF rectF, float f, float f2) {
        if (f2 < 1.0f) {
            canvas.saveLayerAlpha(rectF, (int) (255.0f * f2), 31);
        }
        boolean c = ((kdb) this).S.v0.c();
        Paint paint = this.I;
        rn0 rn0Var = this.a;
        if (c) {
            a(rn0Var, canvas, rectF, f);
            paint.setAlpha(38);
            canvas.drawRoundRect(rectF, f, f, paint);
        } else {
            Paint[] d = rn0Var.d();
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
                qp8.u(zaVar.animate().alpha(z ? 1.0f : 0.0f).scaleX(z ? 1.0f : 0.65f).scaleY(z ? 1.0f : 0.65f).setListener(new ij4(this, z, (byte) 15)).setUpdateListener(new c76(this, (byte) 9)), t43.h, 360L);
            } else {
                zaVar.setVisibility(z ? 0 : 8);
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
        float width = getWidth() - pm.M(42.0f);
        float height = getHeight() - pm.M(34.0f);
        float width2 = getWidth() - pm.M(12.0f);
        float height2 = getHeight() - pm.M(4.0f);
        RectF rectF = this.r;
        rectF.set(width, height, width2, height2);
        RectF rectF2 = this.s;
        rectF2.set(rectF);
        rectF2.inset(-pm.M(8.0f), -pm.M(8.0f));
        canvas.scale(a, a, rectF.centerX(), rectF.centerY());
        b(canvas, rectF, rectF.width() / 2.0f, 1.0f);
        float M = pm.M(2.0f);
        Paint paint = this.w;
        paint.setStrokeWidth(M);
        paint.setAlpha(ws7.d4);
        canvas.drawCircle(rectF.centerX(), rectF.centerY(), (rectF.width() / 2.0f) - pm.M(0.9f), paint);
        ore oreVar = this.x;
        za zaVar = this.b;
        if (oreVar != null) {
            oreVar.c(rectF.centerX() - (this.x.c / 2.0f), rectF.centerY() - pm.M(0.6f), 1.0f - zaVar.getAlpha(), -1, canvas);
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
                float V1 = pm.V1(0.6f, 1.0f, e);
                float j = this.O.j() + pm.M(11.0f) + pm.M(11.0f);
                float M2 = pm.M(32.0f);
                float f = rectF.right - j;
                float M3 = (rectF.top - pm.M(9.66f)) - M2;
                float f2 = rectF.right;
                float M4 = rectF.top - pm.M(9.66f);
                RectF rectF3 = this.J;
                rectF3.set(f, M3, f2, M4);
                rectF3.set(rectF3.right - (rectF3.width() * V1), rectF3.bottom - (rectF3.height() * V1), rectF3.right, rectF3.bottom);
                rectF3.offset(0.0f, (1.0f - e) * pm.M(4.0f));
                this.L.rewind();
                float M5 = pm.M(8.0f);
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
                this.L.lineTo(rectF3.right - pm.M(8.0f), rectF3.bottom);
                this.L.lineTo(rectF3.right - pm.M(14.5f), rectF3.bottom + pm.M(5.66f));
                this.L.lineTo(rectF3.right - pm.M(21.0f), rectF3.bottom);
                float f9 = rectF3.left;
                float f10 = rectF3.bottom;
                rectF4.set(f9, f10 - M5, f9 + M5, f10);
                this.L.arcTo(rectF4, 90.0f, 90.0f, false);
                this.L.close();
                rectF3.bottom += pm.M(5.66f);
                canvas.save();
                canvas.clipPath(this.L);
                b(canvas, rectF3, M5, e);
                canvas.restore();
                canvas.save();
                canvas.scale(V1, V1, rectF3.right, rectF3.bottom);
                this.O.c((rectF.right - j) + pm.M(11.0f), (rectF.top - pm.M(9.66f)) - (M2 / 2.0f), e, -1, canvas);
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
        pm.j3(rectF, zaVar.getScaleX(), zaVar.getPivotX() + zaVar.getX(), zaVar.getPivotY() + zaVar.getY());
        b(canvas, rectF, pm.M(10.0f), zaVar.getAlpha());
        this.P.rewind();
        this.P.addRoundRect(rectF, pm.M(10.0f), pm.M(10.0f), Path.Direction.CW);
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
        zaVar.setPivotX(zaVar.getWidth() - pm.M(15.0f));
        zaVar.setPivotY(zaVar.getHeight());
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(pm.M(176.0f), TLObject.FLAG_30));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean contains = this.r.contains(motionEvent.getX(), motionEvent.getY());
        int action = motionEvent.getAction();
        a61 a61Var = this.n;
        if (action == 0) {
            a61Var.c(contains);
            if (this.Q && !contains) {
                if (!this.H.contains(motionEvent.getX(), motionEvent.getY())) {
                    d(false, true);
                    return true;
                }
            }
        } else if (motionEvent.getAction() == 2) {
            if (!contains) {
                a61Var.c(false);
            }
        } else if (motionEvent.getAction() == 1) {
            if (a61Var.i) {
                d(!this.Q, true);
            }
            a61Var.c(false);
        } else if (motionEvent.getAction() == 3) {
            a61Var.c(false);
        }
        return a61Var.i || super.onTouchEvent(motionEvent);
    }

    public void setSelected(int i) {
        if (this.f == i) {
            return;
        }
        this.f = i;
        pm.e0(this.b, new xr0((Object) this, i, (byte) 2));
    }
}

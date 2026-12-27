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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public abstract class hx7 extends FrameLayout {
    public final RectF H;
    public final Paint I;
    public final RectF J;
    public final RectF K;
    private final Path L;
    public boolean M;
    public final go N;
    public eod O;
    private final Path P;
    public boolean Q;
    public final to0 a;
    public final za b;
    public ArrayList c;
    public ArrayList d;
    public ArrayList e;
    public int f;
    public final c57 h;
    public final p71 n;
    public final RectF r;
    public final RectF s;
    public final Paint w;
    public eod x;
    private final Path y;

    /* JADX WARN: Type inference failed for: r5v0, types: [cx7] */
    public hx7(Activity activity, ua3 ua3Var, po0 po0Var) {
        super(activity);
        this.c = new ArrayList();
        this.d = new ArrayList();
        this.e = new ArrayList();
        final hub hubVar = (hub) this;
        this.h = new c57(hubVar, (byte) 16);
        this.n = new p71(this);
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
        this.N = new go(this, 0L, 320L, d93.h);
        this.P = new Path();
        this.Q = true;
        path.rewind();
        path.moveTo(-an.M(4.33f), -an.M(4.33f));
        path.lineTo(an.M(4.33f), an.M(4.33f));
        path.moveTo(-an.M(4.33f), an.M(4.33f));
        path.lineTo(an.M(4.33f), -an.M(4.33f));
        final byte b2 = 0;
        this.a = new to0(po0Var, this, 0, !hubVar.S.v0.c());
        setPadding(an.M(12.0f), an.M(12.0f), an.M(12.0f), an.M(44.0f));
        za zaVar = new za(hubVar, activity, mfe.w0, (cx7) new jhe() { // from class: cx7
            @Override // jhe
            public final void a(Object obj, Object obj2) {
                byte b3 = b2;
                int i = 0;
                hub hubVar2 = hubVar;
                switch (b3) {
                    case 0:
                        ArrayList arrayList = (ArrayList) obj;
                        wde wdeVar = (wde) obj2;
                        wdeVar.M();
                        int i2 = 0;
                        for (int i3 = 0; i3 < hubVar2.d.size(); i3++) {
                            Integer num = (Integer) hubVar2.d.get(i3);
                            int intValue = num.intValue();
                            urb urbVar = (urb) hubVar2.c.get(intValue);
                            int i4 = fx7.b;
                            lce M = lce.M(fx7.class);
                            M.d = intValue;
                            M.H = urbVar;
                            M.A = i2;
                            M.N(hubVar2.f == intValue);
                            M.f = hubVar2.e.contains(num);
                            M.E = new v0(hubVar2, intValue, (byte) 13);
                            arrayList.add(M);
                            if (hubVar2.e.contains(num)) {
                                i2++;
                            }
                        }
                        wdeVar.L();
                        break;
                    default:
                        ((Integer) obj).getClass();
                        ArrayList arrayList2 = (ArrayList) obj2;
                        hubVar2.d.clear();
                        int size = arrayList2.size();
                        while (i < size) {
                            Object obj3 = arrayList2.get(i);
                            i++;
                            hubVar2.d.add(Integer.valueOf(((lce) obj3).d));
                        }
                        an.e0(hubVar2.b, new gi7(hubVar2, (byte) 3));
                        break;
                }
            }
        }, new cs6(hubVar, (byte) 20), ua3Var);
        this.b = zaVar;
        zaVar.j3.r = false;
        zaVar.setClipToPadding(false);
        zaVar.setClipChildren(false);
        zaVar.setPadding(an.M(2.0f), 0, an.M(2.0f), 0);
        addView(zaVar, tzg.e(-2, e38.E1, 85));
        zaVar.I1(true);
        zaVar.N1(new jhe() { // from class: cx7
            @Override // jhe
            public final void a(Object obj, Object obj2) {
                byte b3 = b;
                int i = 0;
                hub hubVar2 = hubVar;
                switch (b3) {
                    case 0:
                        ArrayList arrayList = (ArrayList) obj;
                        wde wdeVar = (wde) obj2;
                        wdeVar.M();
                        int i2 = 0;
                        for (int i3 = 0; i3 < hubVar2.d.size(); i3++) {
                            Integer num = (Integer) hubVar2.d.get(i3);
                            int intValue = num.intValue();
                            urb urbVar = (urb) hubVar2.c.get(intValue);
                            int i4 = fx7.b;
                            lce M = lce.M(fx7.class);
                            M.d = intValue;
                            M.H = urbVar;
                            M.A = i2;
                            M.N(hubVar2.f == intValue);
                            M.f = hubVar2.e.contains(num);
                            M.E = new v0(hubVar2, intValue, (byte) 13);
                            arrayList.add(M);
                            if (hubVar2.e.contains(num)) {
                                i2++;
                            }
                        }
                        wdeVar.L();
                        break;
                    default:
                        ((Integer) obj).getClass();
                        ArrayList arrayList2 = (ArrayList) obj2;
                        hubVar2.d.clear();
                        int size = arrayList2.size();
                        while (i < size) {
                            Object obj3 = arrayList2.get(i);
                            i++;
                            hubVar2.d.add(Integer.valueOf(((lce) obj3).d));
                        }
                        an.e0(hubVar2.b, new gi7(hubVar2, (byte) 3));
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

    public abstract void a(to0 to0Var, Canvas canvas, RectF rectF, float f);

    public final void b(Canvas canvas, RectF rectF, float f, float f2) {
        if (f2 < 1.0f) {
            canvas.saveLayerAlpha(rectF, (int) (255.0f * f2), 31);
        }
        boolean c = ((hub) this).S.v0.c();
        Paint paint = this.I;
        to0 to0Var = this.a;
        if (c) {
            a(to0Var, canvas, rectF, f);
            paint.setAlpha(38);
            canvas.drawRoundRect(rectF, f, f, paint);
        } else {
            Paint[] d = to0Var.d();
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
                g19.u(zaVar.animate().alpha(z ? 1.0f : 0.0f).scaleX(z ? 1.0f : 0.65f).scaleY(z ? 1.0f : 0.65f).setListener(new pp4((byte) 15, this, z)).setUpdateListener(new lg6(this, (byte) 9)), d93.h, 360L);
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
        float width = getWidth() - an.M(42.0f);
        float height = getHeight() - an.M(34.0f);
        float width2 = getWidth() - an.M(12.0f);
        float height2 = getHeight() - an.M(4.0f);
        RectF rectF = this.r;
        rectF.set(width, height, width2, height2);
        RectF rectF2 = this.s;
        rectF2.set(rectF);
        rectF2.inset(-an.M(8.0f), -an.M(8.0f));
        canvas.scale(a, a, rectF.centerX(), rectF.centerY());
        b(canvas, rectF, rectF.width() / 2.0f, 1.0f);
        float M = an.M(2.0f);
        Paint paint = this.w;
        paint.setStrokeWidth(M);
        paint.setAlpha(e38.d4);
        canvas.drawCircle(rectF.centerX(), rectF.centerY(), (rectF.width() / 2.0f) - an.M(0.9f), paint);
        eod eodVar = this.x;
        za zaVar = this.b;
        if (eodVar != null) {
            eodVar.c(rectF.centerX() - (this.x.c / 2.0f), rectF.centerY() - an.M(0.6f), 1.0f - zaVar.getAlpha(), -1, canvas);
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
                float V1 = an.V1(0.6f, 1.0f, e);
                float j = this.O.j() + an.M(11.0f) + an.M(11.0f);
                float M2 = an.M(32.0f);
                float f = rectF.right - j;
                float M3 = (rectF.top - an.M(9.66f)) - M2;
                float f2 = rectF.right;
                float M4 = rectF.top - an.M(9.66f);
                RectF rectF3 = this.J;
                rectF3.set(f, M3, f2, M4);
                rectF3.set(rectF3.right - (rectF3.width() * V1), rectF3.bottom - (rectF3.height() * V1), rectF3.right, rectF3.bottom);
                rectF3.offset(0.0f, (1.0f - e) * an.M(4.0f));
                this.L.rewind();
                float M5 = an.M(8.0f);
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
                this.L.lineTo(rectF3.right - an.M(8.0f), rectF3.bottom);
                this.L.lineTo(rectF3.right - an.M(14.5f), rectF3.bottom + an.M(5.66f));
                this.L.lineTo(rectF3.right - an.M(21.0f), rectF3.bottom);
                float f9 = rectF3.left;
                float f10 = rectF3.bottom;
                rectF4.set(f9, f10 - M5, f9 + M5, f10);
                this.L.arcTo(rectF4, 90.0f, 90.0f, false);
                this.L.close();
                rectF3.bottom += an.M(5.66f);
                canvas.save();
                canvas.clipPath(this.L);
                b(canvas, rectF3, M5, e);
                canvas.restore();
                canvas.save();
                canvas.scale(V1, V1, rectF3.right, rectF3.bottom);
                this.O.c((rectF.right - j) + an.M(11.0f), (rectF.top - an.M(9.66f)) - (M2 / 2.0f), e, -1, canvas);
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
        an.j3(rectF, zaVar.getScaleX(), zaVar.getPivotX() + zaVar.getX(), zaVar.getPivotY() + zaVar.getY());
        b(canvas, rectF, an.M(10.0f), zaVar.getAlpha());
        this.P.rewind();
        this.P.addRoundRect(rectF, an.M(10.0f), an.M(10.0f), Path.Direction.CW);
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
        zaVar.setPivotX(zaVar.getWidth() - an.M(15.0f));
        zaVar.setPivotY(zaVar.getHeight());
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(an.M(176.0f), TLObject.FLAG_30));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean contains = this.r.contains(motionEvent.getX(), motionEvent.getY());
        int action = motionEvent.getAction();
        p71 p71Var = this.n;
        if (action == 0) {
            p71Var.c(contains);
            if (this.Q && !contains) {
                if (!this.H.contains(motionEvent.getX(), motionEvent.getY())) {
                    d(false, true);
                    return true;
                }
            }
        } else if (motionEvent.getAction() == 2) {
            if (!contains) {
                p71Var.c(false);
            }
        } else if (motionEvent.getAction() == 1) {
            if (p71Var.i) {
                d(!this.Q, true);
            }
            p71Var.c(false);
        } else if (motionEvent.getAction() == 3) {
            p71Var.c(false);
        }
        return p71Var.i || super.onTouchEvent(motionEvent);
    }

    public void setSelected(int i) {
        if (this.f == i) {
            return;
        }
        this.f = i;
        an.e0(this.b, new dt0(this, i, (byte) 2));
    }
}

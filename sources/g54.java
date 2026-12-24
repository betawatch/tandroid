// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.util.LongSparseArray;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class g54 extends FrameLayout {
    public final Paint a;
    private Path b;
    public Boolean c;
    public boolean d;
    public final SparseArray e;
    public final ArrayList f;
    public final bm2 h;
    public final io n;
    public ImageReceiver r;
    public boolean s;
    public final io w;
    public final /* synthetic */ o54 x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g54(o54 o54Var, Context context) {
        super(context);
        this.x = o54Var;
        this.a = new Paint();
        this.b = new Path();
        this.c = null;
        this.e = new SparseArray();
        this.f = new ArrayList();
        this.h = new bm2(this);
        m93 m93Var = m93.h;
        this.n = new io(this, 0L, 350L, m93Var);
        this.w = new io(this, 0L, 320L, m93Var);
    }

    public final void a() {
        co[] coVarArr;
        o54 o54Var = this.x;
        hy hyVar = o54Var.p1;
        if (hyVar == null) {
            coVarArr = new co[0];
        } else {
            co[] coVarArr2 = new co[hyVar.getChildCount()];
            for (int i = 0; i < hyVar.getChildCount(); i++) {
                View childAt = hyVar.getChildAt(i);
                if (childAt instanceof h54) {
                    coVarArr2[i] = ((h54) childAt).a;
                }
            }
            coVarArr = coVarArr2;
        }
        o54Var.k1 = co.update(3, this, coVarArr, (LongSparseArray<rn>) o54Var.k1);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float f;
        float f2;
        SparseArray sparseArray;
        ArrayList arrayList;
        bm2 bm2Var;
        tm2 tm2Var;
        SparseArray sparseArray2;
        long j;
        in inVar;
        long j2;
        PorterDuffColorFilter porterDuffColorFilter;
        float f3;
        float f4;
        co coVar;
        PorterDuffColorFilter porterDuffColorFilter2;
        g54 g54Var = this;
        o54 o54Var = g54Var.x;
        tm2 tm2Var2 = o54Var.y1;
        hy hyVar = o54Var.p1;
        if (g54Var.d) {
            int u0 = l8c.u0(l8c.b5, o54Var.K0);
            Paint paint = g54Var.a;
            paint.setColor(u0);
            l8c.m(paint);
            g54Var.b.reset();
            float z0 = o54Var.z0();
            float e = g54Var.n.e(z0 <= ((float) o54Var.b.getPaddingTop()));
            float f5 = 0.0f;
            float V1 = cn.V1(z0, 0.0f, e);
            if (g54Var.r != null) {
                float M = cn.M(140.0f);
                float M2 = cn.M(20.0f);
                if (V1 < M + M2) {
                    g54Var.s = false;
                }
                f = 20.0f;
                f2 = 2.0f;
                g54Var.r.setAlpha(g54Var.w.e(g54Var.s));
                float alpha = g54Var.r.getAlpha();
                ImageReceiver imageReceiver = g54Var.r;
                if (alpha > 0.0f) {
                    float alpha2 = ((imageReceiver.getAlpha() * 0.4f) + 0.6f) * M;
                    float f6 = alpha2 / 2.0f;
                    g54Var.r.h0((g54Var.getWidth() / 2.0f) - f6, ((V1 - M2) - (M / 2.0f)) - f6, alpha2, alpha2);
                    g54Var.r.g(canvas);
                } else {
                    imageReceiver.J();
                    g54Var.r = null;
                }
            } else {
                f = 20.0f;
                f2 = 2.0f;
            }
            float f7 = 1.0f;
            float M3 = cn.M((1.0f - e) * 14.0f);
            RectF rectF = cn.P;
            rectF.set(g54Var.getPaddingLeft(), V1, g54Var.getWidth() - g54Var.getPaddingRight(), g54Var.getBottom() + M3);
            g54Var.b.addRoundRect(rectF, M3, M3, Path.Direction.CW);
            canvas.drawPath(g54Var.b, paint);
            boolean z = e > 0.5f;
            Boolean bool = g54Var.c;
            if (bool == null || z != bool.booleanValue()) {
                g54Var.c = Boolean.valueOf(z);
                o54Var.F0(z);
            }
            l8c.q0.setColor(l8c.u0(l8c.rj, o54Var.K0));
            l8c.q0.setAlpha((int) (qhf.a(V1 / cn.M(f), 0.0f, 1.0f) * l8c.q0.getAlpha()));
            int M4 = cn.M(36.0f);
            float M5 = V1 + cn.M(10.0f);
            rectF.set((g54Var.getMeasuredWidth() - M4) / 2, M5, (g54Var.getMeasuredWidth() + M4) / 2, cn.M(4.0f) + M5);
            canvas.drawRoundRect(rectF, cn.M(f2), cn.M(f2), l8c.q0);
            o54Var.r1.setVisibility((hyVar.canScrollVertically(1) || o54Var.u1.getVisibility() == 0) ? 0 : 4);
            if (hyVar != null) {
                canvas.save();
                canvas.translate(hyVar.getLeft(), hyVar.getY() + 0.0f);
                canvas.clipRect(0, 0, hyVar.getWidth(), hyVar.getHeight());
                float f8 = 255.0f;
                canvas.saveLayerAlpha(0.0f, 0.0f, hyVar.getWidth(), hyVar.getHeight(), (int) (hyVar.getAlpha() * 255.0f), 31);
                int i = 0;
                while (true) {
                    sparseArray = g54Var.e;
                    int size = sparseArray.size();
                    arrayList = g54Var.f;
                    if (i >= size) {
                        break;
                    }
                    ArrayList arrayList2 = (ArrayList) sparseArray.valueAt(i);
                    arrayList2.clear();
                    arrayList.add(arrayList2);
                    i++;
                }
                sparseArray.clear();
                int i2 = 0;
                while (i2 < hyVar.getChildCount()) {
                    View childAt = hyVar.getChildAt(i2);
                    if (childAt instanceof h54) {
                        h54 h54Var = (h54) childAt;
                        if (h54Var.isPressed()) {
                            float f9 = h54Var.c;
                            if (f9 != f7) {
                                h54Var.c = Utilities.i(f9 + 0.16f, f7, f5);
                                h54Var.invalidate();
                            }
                        }
                        if (o54Var.k1 == null || (coVar = h54Var.a) == null) {
                            f3 = f7;
                        } else {
                            f3 = f7;
                            rn rnVar = (rn) o54Var.k1.get(coVar.getDocumentId());
                            if (rnVar != null) {
                                int u02 = l8c.u0(l8c.A6, o54Var.K0);
                                if (u02 != o54Var.N1 || (porterDuffColorFilter2 = o54Var.M1) == null) {
                                    o54Var.N1 = u02;
                                    f4 = f8;
                                    porterDuffColorFilter2 = new PorterDuffColorFilter(u02, PorterDuff.Mode.SRC_IN);
                                    o54Var.M1 = porterDuffColorFilter2;
                                } else {
                                    f4 = f8;
                                }
                                rnVar.setColorFilter(porterDuffColorFilter2);
                                ArrayList arrayList3 = (ArrayList) sparseArray.get(childAt.getTop());
                                if (arrayList3 == null) {
                                    arrayList3 = !arrayList.isEmpty() ? (ArrayList) rl4.n(1, arrayList) : new ArrayList();
                                    sparseArray.put(childAt.getTop(), arrayList3);
                                }
                                arrayList3.add(h54Var);
                            }
                        }
                        f4 = f8;
                    } else {
                        f3 = f7;
                        f4 = f8;
                        canvas.save();
                        canvas.translate(childAt.getLeft(), childAt.getTop());
                        childAt.draw(canvas);
                        canvas.restore();
                    }
                    i2++;
                    f7 = f3;
                    f8 = f4;
                    f5 = 0.0f;
                }
                float f10 = f7;
                float f11 = f8;
                long currentTimeMillis = System.currentTimeMillis();
                int i3 = 0;
                while (true) {
                    int size2 = sparseArray.size();
                    bm2Var = g54Var.h;
                    if (i3 >= size2) {
                        break;
                    }
                    ArrayList arrayList4 = (ArrayList) sparseArray.valueAt(i3);
                    View view = (View) arrayList4.get(0);
                    bm2Var.b = arrayList4;
                    canvas.save();
                    canvas.translate(0.0f, view.getY() + view.getPaddingTop());
                    o54 o54Var2 = ((g54) bm2Var.c).x;
                    if (((ArrayList) bm2Var.b) != null) {
                        int i4 = 0;
                        while (i4 < ((ArrayList) bm2Var.b).size()) {
                            h54 h54Var2 = (h54) ((ArrayList) bm2Var.b).get(i4);
                            co coVar2 = h54Var2.a;
                            if (coVar2 == null) {
                                sparseArray2 = sparseArray;
                                j = currentTimeMillis;
                                tm2Var = tm2Var2;
                            } else {
                                tm2Var = tm2Var2;
                                rn rnVar2 = (rn) o54Var2.k1.get(coVar2.getDocumentId());
                                if (rnVar2 == null || (inVar = rnVar2.k) == null) {
                                    sparseArray2 = sparseArray;
                                    j = currentTimeMillis;
                                } else {
                                    if (rnVar2.g == 8) {
                                        sparseArray2 = sparseArray;
                                        j = currentTimeMillis;
                                        j2 = 0;
                                    } else {
                                        sparseArray2 = sparseArray;
                                        j = currentTimeMillis;
                                        j2 = j;
                                    }
                                    if (inVar.x() != null) {
                                        rnVar2.k.x().R(j2);
                                    }
                                    if (rnVar2.k.l() != null) {
                                        rnVar2.k.l().D(j2);
                                    }
                                    int u03 = l8c.u0(l8c.A6, o54Var2.K0);
                                    if (u03 != o54Var2.N1 || (porterDuffColorFilter = o54Var2.M1) == null) {
                                        o54Var2.N1 = u03;
                                        porterDuffColorFilter = new PorterDuffColorFilter(u03, PorterDuff.Mode.SRC_IN);
                                        o54Var2.M1 = porterDuffColorFilter;
                                    }
                                    rnVar2.setColorFilter(porterDuffColorFilter);
                                    rnVar2.setAlpha((int) (h54Var2.getAlpha() * f11));
                                    float width = ((h54Var2.getWidth() - h54Var2.getPaddingLeft()) - h54Var2.getPaddingRight()) / f2;
                                    float height = ((h54Var2.getHeight() - h54Var2.getPaddingTop()) - h54Var2.getPaddingBottom()) / f2;
                                    float right = (h54Var2.getRight() + h54Var2.getLeft()) / f2;
                                    float paddingTop = h54Var2.getPaddingTop() + height;
                                    float f12 = h54Var2.c;
                                    float f13 = f12 != 0.0f ? (((f10 - f12) * 0.2f) + 0.8f) * f10 : f10;
                                    rnVar2.setBounds((int) (right - ((h54Var2.getScaleX() * width) * f13)), (int) (paddingTop - ((h54Var2.getScaleY() * height) * f13)), (int) ((h54Var2.getScaleX() * width * f13) + right), (int) ((h54Var2.getScaleY() * height * f13) + paddingTop));
                                    rnVar2.draw(canvas);
                                }
                            }
                            i4++;
                            sparseArray = sparseArray2;
                            tm2Var2 = tm2Var;
                            currentTimeMillis = j;
                        }
                    }
                    canvas.restore();
                    i3++;
                    g54Var = this;
                    sparseArray = sparseArray;
                    tm2Var2 = tm2Var2;
                    currentTimeMillis = currentTimeMillis;
                }
                tm2 tm2Var3 = tm2Var2;
                bm2Var.b = null;
                canvas.restore();
                canvas.restore();
                if (hyVar.getAlpha() < f10) {
                    int width2 = getWidth() / 2;
                    int height2 = (getHeight() + ((int) M5)) / 2;
                    int M6 = cn.M(16.0f);
                    tm2Var3.setAlpha((int) ((f10 - hyVar.getAlpha()) * f11));
                    tm2Var3.setBounds(width2 - M6, height2 - M6, width2 + M6, height2 + M6);
                    tm2Var3.draw(canvas);
                    invalidate();
                }
            }
            super.dispatchDraw(canvas);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            float y = motionEvent.getY();
            o54 o54Var = this.x;
            if (y < o54Var.z0() - cn.M(6.0f)) {
                o54Var.dismiss();
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.d = true;
        ImageReceiver imageReceiver = this.r;
        if (imageReceiver != null) {
            imageReceiver.H();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.d = false;
        co.release(this, (LongSparseArray<rn>) this.x.k1);
        ImageReceiver imageReceiver = this.r;
        if (imageReceiver != null) {
            imageReceiver.J();
        }
    }
}

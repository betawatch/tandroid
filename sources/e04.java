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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class e04 extends FrameLayout {
    public final Paint a;
    private Path b;
    public Boolean c;
    public boolean d;
    public final SparseArray e;
    public final ArrayList f;
    public final oj3 h;
    public final un n;
    public ImageReceiver r;
    public boolean s;
    public final un w;
    public final /* synthetic */ l04 x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e04(l04 l04Var, Context context) {
        super(context);
        this.x = l04Var;
        this.a = new Paint();
        this.b = new Path();
        this.c = null;
        this.e = new SparseArray();
        this.f = new ArrayList();
        this.h = new oj3(this);
        t43 t43Var = t43.h;
        this.n = new un(this, 0L, 350L, t43Var);
        this.w = new un(this, 0L, 320L, t43Var);
    }

    public final void a() {
        pn[] pnVarArr;
        l04 l04Var = this.x;
        mx mxVar = l04Var.p1;
        if (mxVar == null) {
            pnVarArr = new pn[0];
        } else {
            pn[] pnVarArr2 = new pn[mxVar.getChildCount()];
            for (int i = 0; i < mxVar.getChildCount(); i++) {
                View childAt = mxVar.getChildAt(i);
                if (childAt instanceof f04) {
                    pnVarArr2[i] = ((f04) childAt).a;
                }
            }
            pnVarArr = pnVarArr2;
        }
        l04Var.k1 = pn.update(3, this, pnVarArr, (LongSparseArray<en>) l04Var.k1);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float f;
        float f2;
        SparseArray sparseArray;
        ArrayList arrayList;
        oj3 oj3Var;
        mi2 mi2Var;
        SparseArray sparseArray2;
        long j;
        vm vmVar;
        long j2;
        PorterDuffColorFilter porterDuffColorFilter;
        float f3;
        float f4;
        pn pnVar;
        PorterDuffColorFilter porterDuffColorFilter2;
        e04 e04Var = this;
        l04 l04Var = e04Var.x;
        mi2 mi2Var2 = l04Var.y1;
        mx mxVar = l04Var.p1;
        if (e04Var.d) {
            int u0 = ave.u0(ave.b5, l04Var.K0);
            Paint paint = e04Var.a;
            paint.setColor(u0);
            ave.m(paint);
            e04Var.b.reset();
            float y0 = l04Var.y0();
            float e = e04Var.n.e(y0 <= ((float) l04Var.b.getPaddingTop()));
            float f5 = 0.0f;
            float V1 = pm.V1(y0, 0.0f, e);
            if (e04Var.r != null) {
                float M = pm.M(140.0f);
                float M2 = pm.M(20.0f);
                if (V1 < M + M2) {
                    e04Var.s = false;
                }
                f = 20.0f;
                f2 = 2.0f;
                e04Var.r.setAlpha(e04Var.w.e(e04Var.s));
                float alpha = e04Var.r.getAlpha();
                ImageReceiver imageReceiver = e04Var.r;
                if (alpha > 0.0f) {
                    float alpha2 = ((imageReceiver.getAlpha() * 0.4f) + 0.6f) * M;
                    float f6 = alpha2 / 2.0f;
                    e04Var.r.g0((e04Var.getWidth() / 2.0f) - f6, ((V1 - M2) - (M / 2.0f)) - f6, alpha2, alpha2);
                    e04Var.r.g(canvas);
                } else {
                    imageReceiver.J();
                    e04Var.r = null;
                }
            } else {
                f = 20.0f;
                f2 = 2.0f;
            }
            float f7 = 1.0f;
            float M3 = pm.M((1.0f - e) * 14.0f);
            RectF rectF = pm.P;
            rectF.set(e04Var.getPaddingLeft(), V1, e04Var.getWidth() - e04Var.getPaddingRight(), e04Var.getBottom() + M3);
            e04Var.b.addRoundRect(rectF, M3, M3, Path.Direction.CW);
            canvas.drawPath(e04Var.b, paint);
            boolean z = e > 0.5f;
            Boolean bool = e04Var.c;
            if (bool == null || z != bool.booleanValue()) {
                e04Var.c = Boolean.valueOf(z);
                l04Var.E0(z);
            }
            ave.q0.setColor(ave.u0(ave.rj, l04Var.K0));
            ave.q0.setAlpha((int) (o3i.a(V1 / pm.M(f), 0.0f, 1.0f) * ave.q0.getAlpha()));
            int M4 = pm.M(36.0f);
            float M5 = V1 + pm.M(10.0f);
            rectF.set((e04Var.getMeasuredWidth() - M4) / 2, M5, (e04Var.getMeasuredWidth() + M4) / 2, pm.M(4.0f) + M5);
            canvas.drawRoundRect(rectF, pm.M(f2), pm.M(f2), ave.q0);
            l04Var.r1.setVisibility((mxVar.canScrollVertically(1) || l04Var.u1.getVisibility() == 0) ? 0 : 4);
            if (mxVar != null) {
                canvas.save();
                canvas.translate(mxVar.getLeft(), mxVar.getY() + 0.0f);
                canvas.clipRect(0, 0, mxVar.getWidth(), mxVar.getHeight());
                float f8 = 255.0f;
                canvas.saveLayerAlpha(0.0f, 0.0f, mxVar.getWidth(), mxVar.getHeight(), (int) (mxVar.getAlpha() * 255.0f), 31);
                int i = 0;
                while (true) {
                    sparseArray = e04Var.e;
                    int size = sparseArray.size();
                    arrayList = e04Var.f;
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
                while (i2 < mxVar.getChildCount()) {
                    View childAt = mxVar.getChildAt(i2);
                    if (childAt instanceof f04) {
                        f04 f04Var = (f04) childAt;
                        if (f04Var.isPressed()) {
                            float f9 = f04Var.c;
                            if (f9 != f7) {
                                f04Var.c = Utilities.i(f9 + 0.16f, f7, f5);
                                f04Var.invalidate();
                            }
                        }
                        if (l04Var.k1 == null || (pnVar = f04Var.a) == null) {
                            f3 = f7;
                        } else {
                            f3 = f7;
                            en enVar = (en) l04Var.k1.get(pnVar.getDocumentId());
                            if (enVar != null) {
                                int u02 = ave.u0(ave.A6, l04Var.K0);
                                if (u02 != l04Var.N1 || (porterDuffColorFilter2 = l04Var.M1) == null) {
                                    l04Var.N1 = u02;
                                    f4 = f8;
                                    porterDuffColorFilter2 = new PorterDuffColorFilter(u02, PorterDuff.Mode.SRC_IN);
                                    l04Var.M1 = porterDuffColorFilter2;
                                } else {
                                    f4 = f8;
                                }
                                enVar.setColorFilter(porterDuffColorFilter2);
                                ArrayList arrayList3 = (ArrayList) sparseArray.get(childAt.getTop());
                                if (arrayList3 == null) {
                                    arrayList3 = !arrayList.isEmpty() ? (ArrayList) of4.o(1, arrayList) : new ArrayList();
                                    sparseArray.put(childAt.getTop(), arrayList3);
                                }
                                arrayList3.add(f04Var);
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
                    oj3Var = e04Var.h;
                    if (i3 >= size2) {
                        break;
                    }
                    ArrayList arrayList4 = (ArrayList) sparseArray.valueAt(i3);
                    View view = (View) arrayList4.get(0);
                    oj3Var.b = arrayList4;
                    canvas.save();
                    canvas.translate(0.0f, view.getY() + view.getPaddingTop());
                    l04 l04Var2 = ((e04) oj3Var.c).x;
                    if (((ArrayList) oj3Var.b) != null) {
                        int i4 = 0;
                        while (i4 < ((ArrayList) oj3Var.b).size()) {
                            f04 f04Var2 = (f04) ((ArrayList) oj3Var.b).get(i4);
                            pn pnVar2 = f04Var2.a;
                            if (pnVar2 == null) {
                                sparseArray2 = sparseArray;
                                j = currentTimeMillis;
                                mi2Var = mi2Var2;
                            } else {
                                mi2Var = mi2Var2;
                                en enVar2 = (en) l04Var2.k1.get(pnVar2.getDocumentId());
                                if (enVar2 == null || (vmVar = enVar2.k) == null) {
                                    sparseArray2 = sparseArray;
                                    j = currentTimeMillis;
                                } else {
                                    if (enVar2.g == 8) {
                                        sparseArray2 = sparseArray;
                                        j = currentTimeMillis;
                                        j2 = 0;
                                    } else {
                                        sparseArray2 = sparseArray;
                                        j = currentTimeMillis;
                                        j2 = j;
                                    }
                                    if (vmVar.x() != null) {
                                        enVar2.k.x().R(j2);
                                    }
                                    if (enVar2.k.l() != null) {
                                        enVar2.k.l().D(j2);
                                    }
                                    int u03 = ave.u0(ave.A6, l04Var2.K0);
                                    if (u03 != l04Var2.N1 || (porterDuffColorFilter = l04Var2.M1) == null) {
                                        l04Var2.N1 = u03;
                                        porterDuffColorFilter = new PorterDuffColorFilter(u03, PorterDuff.Mode.SRC_IN);
                                        l04Var2.M1 = porterDuffColorFilter;
                                    }
                                    enVar2.setColorFilter(porterDuffColorFilter);
                                    enVar2.setAlpha((int) (f04Var2.getAlpha() * f11));
                                    float width = ((f04Var2.getWidth() - f04Var2.getPaddingLeft()) - f04Var2.getPaddingRight()) / f2;
                                    float height = ((f04Var2.getHeight() - f04Var2.getPaddingTop()) - f04Var2.getPaddingBottom()) / f2;
                                    float right = (f04Var2.getRight() + f04Var2.getLeft()) / f2;
                                    float paddingTop = f04Var2.getPaddingTop() + height;
                                    float f12 = f04Var2.c;
                                    float f13 = f12 != 0.0f ? (((f10 - f12) * 0.2f) + 0.8f) * f10 : f10;
                                    enVar2.setBounds((int) (right - ((f04Var2.getScaleX() * width) * f13)), (int) (paddingTop - ((f04Var2.getScaleY() * height) * f13)), (int) ((f04Var2.getScaleX() * width * f13) + right), (int) ((f04Var2.getScaleY() * height * f13) + paddingTop));
                                    enVar2.draw(canvas);
                                }
                            }
                            i4++;
                            sparseArray = sparseArray2;
                            mi2Var2 = mi2Var;
                            currentTimeMillis = j;
                        }
                    }
                    canvas.restore();
                    i3++;
                    e04Var = this;
                    sparseArray = sparseArray;
                    mi2Var2 = mi2Var2;
                    currentTimeMillis = currentTimeMillis;
                }
                mi2 mi2Var3 = mi2Var2;
                oj3Var.b = null;
                canvas.restore();
                canvas.restore();
                if (mxVar.getAlpha() < f10) {
                    int width2 = getWidth() / 2;
                    int height2 = (getHeight() + ((int) M5)) / 2;
                    int M6 = pm.M(16.0f);
                    mi2Var3.setAlpha((int) ((f10 - mxVar.getAlpha()) * f11));
                    mi2Var3.setBounds(width2 - M6, height2 - M6, width2 + M6, height2 + M6);
                    mi2Var3.draw(canvas);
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
            l04 l04Var = this.x;
            if (y < l04Var.y0() - pm.M(6.0f)) {
                l04Var.dismiss();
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
        pn.release(this, (LongSparseArray<en>) this.x.k1);
        ImageReceiver imageReceiver = this.r;
        if (imageReceiver != null) {
            imageReceiver.J();
        }
    }
}

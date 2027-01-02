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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class py3 extends FrameLayout {
    public final Paint a;
    private Path b;
    public Boolean c;
    public boolean d;
    public final SparseArray e;
    public final ArrayList f;
    public final cu3 h;
    public final un n;
    public ImageReceiver r;
    public boolean s;
    public final un w;
    public final /* synthetic */ wy3 x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public py3(wy3 wy3Var, Context context) {
        super(context);
        this.x = wy3Var;
        this.a = new Paint();
        this.b = new Path();
        this.c = null;
        this.e = new SparseArray();
        this.f = new ArrayList();
        this.h = new cu3(this);
        q33 q33Var = q33.h;
        this.n = new un(this, 0L, 350L, q33Var);
        this.w = new un(this, 0L, 320L, q33Var);
    }

    public final void a() {
        pn[] pnVarArr;
        wy3 wy3Var = this.x;
        mx mxVar = wy3Var.p1;
        if (mxVar == null) {
            pnVarArr = new pn[0];
        } else {
            pn[] pnVarArr2 = new pn[mxVar.getChildCount()];
            for (int i = 0; i < mxVar.getChildCount(); i++) {
                View childAt = mxVar.getChildAt(i);
                if (childAt instanceof qy3) {
                    pnVarArr2[i] = ((qy3) childAt).a;
                }
            }
            pnVarArr = pnVarArr2;
        }
        wy3Var.k1 = pn.update(3, this, pnVarArr, (LongSparseArray<en>) wy3Var.k1);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float f;
        float f2;
        SparseArray sparseArray;
        ArrayList arrayList;
        cu3 cu3Var;
        qh2 qh2Var;
        SparseArray sparseArray2;
        long j;
        vm vmVar;
        long j2;
        PorterDuffColorFilter porterDuffColorFilter;
        float f3;
        float f4;
        pn pnVar;
        PorterDuffColorFilter porterDuffColorFilter2;
        py3 py3Var = this;
        wy3 wy3Var = py3Var.x;
        qh2 qh2Var2 = wy3Var.y1;
        mx mxVar = wy3Var.p1;
        if (py3Var.d) {
            int u0 = eve.u0(eve.b5, wy3Var.K0);
            Paint paint = py3Var.a;
            paint.setColor(u0);
            eve.m(paint);
            py3Var.b.reset();
            float z0 = wy3Var.z0();
            float e = py3Var.n.e(z0 <= ((float) wy3Var.b.getPaddingTop()));
            float f5 = 0.0f;
            float V1 = pm.V1(z0, 0.0f, e);
            if (py3Var.r != null) {
                float M = pm.M(140.0f);
                float M2 = pm.M(20.0f);
                if (V1 < M + M2) {
                    py3Var.s = false;
                }
                f = 20.0f;
                f2 = 2.0f;
                py3Var.r.setAlpha(py3Var.w.e(py3Var.s));
                float alpha = py3Var.r.getAlpha();
                ImageReceiver imageReceiver = py3Var.r;
                if (alpha > 0.0f) {
                    float alpha2 = ((imageReceiver.getAlpha() * 0.4f) + 0.6f) * M;
                    float f6 = alpha2 / 2.0f;
                    py3Var.r.g0((py3Var.getWidth() / 2.0f) - f6, ((V1 - M2) - (M / 2.0f)) - f6, alpha2, alpha2);
                    py3Var.r.g(canvas);
                } else {
                    imageReceiver.J();
                    py3Var.r = null;
                }
            } else {
                f = 20.0f;
                f2 = 2.0f;
            }
            float f7 = 1.0f;
            float M3 = pm.M((1.0f - e) * 14.0f);
            RectF rectF = pm.P;
            rectF.set(py3Var.getPaddingLeft(), V1, py3Var.getWidth() - py3Var.getPaddingRight(), py3Var.getBottom() + M3);
            py3Var.b.addRoundRect(rectF, M3, M3, Path.Direction.CW);
            canvas.drawPath(py3Var.b, paint);
            boolean z = e > 0.5f;
            Boolean bool = py3Var.c;
            if (bool == null || z != bool.booleanValue()) {
                py3Var.c = Boolean.valueOf(z);
                wy3Var.F0(z);
            }
            eve.q0.setColor(eve.u0(eve.rj, wy3Var.K0));
            eve.q0.setAlpha((int) (s3i.a(V1 / pm.M(f), 0.0f, 1.0f) * eve.q0.getAlpha()));
            int M4 = pm.M(36.0f);
            float M5 = V1 + pm.M(10.0f);
            rectF.set((py3Var.getMeasuredWidth() - M4) / 2, M5, (py3Var.getMeasuredWidth() + M4) / 2, pm.M(4.0f) + M5);
            canvas.drawRoundRect(rectF, pm.M(f2), pm.M(f2), eve.q0);
            wy3Var.r1.setVisibility((mxVar.canScrollVertically(1) || wy3Var.u1.getVisibility() == 0) ? 0 : 4);
            if (mxVar != null) {
                canvas.save();
                canvas.translate(mxVar.getLeft(), mxVar.getY() + 0.0f);
                canvas.clipRect(0, 0, mxVar.getWidth(), mxVar.getHeight());
                float f8 = 255.0f;
                canvas.saveLayerAlpha(0.0f, 0.0f, mxVar.getWidth(), mxVar.getHeight(), (int) (mxVar.getAlpha() * 255.0f), 31);
                int i = 0;
                while (true) {
                    sparseArray = py3Var.e;
                    int size = sparseArray.size();
                    arrayList = py3Var.f;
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
                    if (childAt instanceof qy3) {
                        qy3 qy3Var = (qy3) childAt;
                        if (qy3Var.isPressed()) {
                            float f9 = qy3Var.c;
                            if (f9 != f7) {
                                qy3Var.c = Utilities.i(f9 + 0.16f, f7, f5);
                                qy3Var.invalidate();
                            }
                        }
                        if (wy3Var.k1 == null || (pnVar = qy3Var.a) == null) {
                            f3 = f7;
                        } else {
                            f3 = f7;
                            en enVar = (en) wy3Var.k1.get(pnVar.getDocumentId());
                            if (enVar != null) {
                                int u02 = eve.u0(eve.A6, wy3Var.K0);
                                if (u02 != wy3Var.N1 || (porterDuffColorFilter2 = wy3Var.M1) == null) {
                                    wy3Var.N1 = u02;
                                    f4 = f8;
                                    porterDuffColorFilter2 = new PorterDuffColorFilter(u02, PorterDuff.Mode.SRC_IN);
                                    wy3Var.M1 = porterDuffColorFilter2;
                                } else {
                                    f4 = f8;
                                }
                                enVar.setColorFilter(porterDuffColorFilter2);
                                ArrayList arrayList3 = (ArrayList) sparseArray.get(childAt.getTop());
                                if (arrayList3 == null) {
                                    arrayList3 = !arrayList.isEmpty() ? (ArrayList) vd4.o(1, arrayList) : new ArrayList();
                                    sparseArray.put(childAt.getTop(), arrayList3);
                                }
                                arrayList3.add(qy3Var);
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
                    cu3Var = py3Var.h;
                    if (i3 >= size2) {
                        break;
                    }
                    ArrayList arrayList4 = (ArrayList) sparseArray.valueAt(i3);
                    View view = (View) arrayList4.get(0);
                    cu3Var.b = arrayList4;
                    canvas.save();
                    canvas.translate(0.0f, view.getY() + view.getPaddingTop());
                    wy3 wy3Var2 = ((py3) cu3Var.c).x;
                    if (((ArrayList) cu3Var.b) != null) {
                        int i4 = 0;
                        while (i4 < ((ArrayList) cu3Var.b).size()) {
                            qy3 qy3Var2 = (qy3) ((ArrayList) cu3Var.b).get(i4);
                            pn pnVar2 = qy3Var2.a;
                            if (pnVar2 == null) {
                                sparseArray2 = sparseArray;
                                j = currentTimeMillis;
                                qh2Var = qh2Var2;
                            } else {
                                qh2Var = qh2Var2;
                                en enVar2 = (en) wy3Var2.k1.get(pnVar2.getDocumentId());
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
                                    int u03 = eve.u0(eve.A6, wy3Var2.K0);
                                    if (u03 != wy3Var2.N1 || (porterDuffColorFilter = wy3Var2.M1) == null) {
                                        wy3Var2.N1 = u03;
                                        porterDuffColorFilter = new PorterDuffColorFilter(u03, PorterDuff.Mode.SRC_IN);
                                        wy3Var2.M1 = porterDuffColorFilter;
                                    }
                                    enVar2.setColorFilter(porterDuffColorFilter);
                                    enVar2.setAlpha((int) (qy3Var2.getAlpha() * f11));
                                    float width = ((qy3Var2.getWidth() - qy3Var2.getPaddingLeft()) - qy3Var2.getPaddingRight()) / f2;
                                    float height = ((qy3Var2.getHeight() - qy3Var2.getPaddingTop()) - qy3Var2.getPaddingBottom()) / f2;
                                    float right = (qy3Var2.getRight() + qy3Var2.getLeft()) / f2;
                                    float paddingTop = qy3Var2.getPaddingTop() + height;
                                    float f12 = qy3Var2.c;
                                    float f13 = f12 != 0.0f ? (((f10 - f12) * 0.2f) + 0.8f) * f10 : f10;
                                    enVar2.setBounds((int) (right - ((qy3Var2.getScaleX() * width) * f13)), (int) (paddingTop - ((qy3Var2.getScaleY() * height) * f13)), (int) ((qy3Var2.getScaleX() * width * f13) + right), (int) ((qy3Var2.getScaleY() * height * f13) + paddingTop));
                                    enVar2.draw(canvas);
                                }
                            }
                            i4++;
                            sparseArray = sparseArray2;
                            qh2Var2 = qh2Var;
                            currentTimeMillis = j;
                        }
                    }
                    canvas.restore();
                    i3++;
                    py3Var = this;
                    sparseArray = sparseArray;
                    qh2Var2 = qh2Var2;
                    currentTimeMillis = currentTimeMillis;
                }
                qh2 qh2Var3 = qh2Var2;
                cu3Var.b = null;
                canvas.restore();
                canvas.restore();
                if (mxVar.getAlpha() < f10) {
                    int width2 = getWidth() / 2;
                    int height2 = (getHeight() + ((int) M5)) / 2;
                    int M6 = pm.M(16.0f);
                    qh2Var3.setAlpha((int) ((f10 - mxVar.getAlpha()) * f11));
                    qh2Var3.setBounds(width2 - M6, height2 - M6, width2 + M6, height2 + M6);
                    qh2Var3.draw(canvas);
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
            wy3 wy3Var = this.x;
            if (y < wy3Var.z0() - pm.M(6.0f)) {
                wy3Var.dismiss();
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

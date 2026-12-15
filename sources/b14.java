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
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class b14 extends FrameLayout {
    public final /* synthetic */ j14 E;
    public final Paint a;
    private Path b;
    public Boolean c;
    public boolean d;
    public final SparseArray e;
    public final ArrayList f;
    public final ArrayList h;
    public final ArrayList n;
    public final ArrayList r;
    public final gn s;
    public ImageReceiver w;
    public boolean x;
    public final gn y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b14(j14 j14Var, Context context) {
        super(context);
        this.E = j14Var;
        this.a = new Paint();
        this.b = new Path();
        this.c = null;
        this.e = new SparseArray();
        this.f = new ArrayList();
        this.h = new ArrayList();
        this.n = new ArrayList();
        this.r = new ArrayList();
        f73 f73Var = f73.h;
        this.s = new gn(this, 0L, 350L, f73Var);
        this.y = new gn(this, 0L, 320L, f73Var);
    }

    public final void a() {
        bn[] bnVarArr;
        j14 j14Var = this.E;
        ex exVar = j14Var.m1;
        if (exVar == null) {
            bnVarArr = new bn[0];
        } else {
            bn[] bnVarArr2 = new bn[exVar.getChildCount()];
            for (int i = 0; i < exVar.getChildCount(); i++) {
                View childAt = exVar.getChildAt(i);
                if (childAt instanceof c14) {
                    bnVarArr2[i] = ((c14) childAt).c;
                }
            }
            bnVarArr = bnVarArr2;
        }
        j14Var.h1 = bn.update(3, this, bnVarArr, (LongSparseArray<qm>) j14Var.h1);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float f;
        float f2;
        SparseArray sparseArray;
        ArrayList arrayList;
        ArrayList arrayList2;
        a14 a14Var;
        float f3;
        float f4;
        bn bnVar;
        PorterDuffColorFilter porterDuffColorFilter;
        Canvas canvas2 = canvas;
        j14 j14Var = this.E;
        nk2 nk2Var = j14Var.v1;
        ex exVar = j14Var.m1;
        if (this.d) {
            int u0 = vxb.u0(vxb.b5, j14Var.H0);
            Paint paint = this.a;
            paint.setColor(u0);
            vxb.m(paint);
            this.b.reset();
            float y0 = j14Var.y0();
            float d = this.s.d(y0 <= ((float) j14Var.b.getPaddingTop()));
            float f5 = 0.0f;
            float U1 = bm.U1(y0, 0.0f, d);
            if (this.w != null) {
                float M = bm.M(140.0f);
                float M2 = bm.M(20.0f);
                if (U1 < M + M2) {
                    this.x = false;
                }
                f = 20.0f;
                f2 = 2.0f;
                this.w.setAlpha(this.y.d(this.x));
                float alpha = this.w.getAlpha();
                ImageReceiver imageReceiver = this.w;
                if (alpha > 0.0f) {
                    float alpha2 = ((imageReceiver.getAlpha() * 0.4f) + 0.6f) * M;
                    float f6 = (U1 - M2) - (M / 2.0f);
                    float f7 = alpha2 / 2.0f;
                    this.w.i0((getWidth() / 2.0f) - f7, f6 - f7, alpha2, alpha2);
                    this.w.h(canvas2, null);
                } else {
                    imageReceiver.K();
                    this.w = null;
                }
            } else {
                f = 20.0f;
                f2 = 2.0f;
            }
            float f8 = 1.0f;
            float M3 = bm.M((1.0f - d) * 14.0f);
            RectF rectF = bm.P;
            rectF.set(getPaddingLeft(), U1, getWidth() - getPaddingRight(), getBottom() + M3);
            this.b.addRoundRect(rectF, M3, M3, Path.Direction.CW);
            canvas2.drawPath(this.b, paint);
            boolean z = d > 0.5f;
            Boolean bool = this.c;
            if (bool == null || z != bool.booleanValue()) {
                this.c = Boolean.valueOf(z);
                j14Var.E0(z);
            }
            vxb.q0.setColor(vxb.u0(vxb.rj, j14Var.H0));
            vxb.q0.setAlpha((int) (c4f.a(U1 / bm.M(f), 0.0f, 1.0f) * vxb.q0.getAlpha()));
            int M4 = bm.M(36.0f);
            float M5 = U1 + bm.M(10.0f);
            rectF.set((getMeasuredWidth() - M4) / 2, M5, (getMeasuredWidth() + M4) / 2, bm.M(4.0f) + M5);
            canvas2.drawRoundRect(rectF, bm.M(f2), bm.M(f2), vxb.q0);
            j14Var.o1.setVisibility((exVar.canScrollVertically(1) || j14Var.r1.getVisibility() == 0) ? 0 : 4);
            if (exVar != null) {
                canvas2.save();
                canvas2.translate(exVar.getLeft(), exVar.getY() + 0.0f);
                canvas2.clipRect(0, 0, exVar.getWidth(), exVar.getHeight());
                float f9 = 255.0f;
                canvas2.saveLayerAlpha(0.0f, 0.0f, exVar.getWidth(), exVar.getHeight(), (int) (exVar.getAlpha() * 255.0f), 31);
                int i = 0;
                while (true) {
                    sparseArray = this.e;
                    int size = sparseArray.size();
                    arrayList = this.n;
                    if (i >= size) {
                        break;
                    }
                    ArrayList arrayList3 = (ArrayList) sparseArray.valueAt(i);
                    arrayList3.clear();
                    arrayList.add(arrayList3);
                    i++;
                }
                sparseArray.clear();
                int i2 = 0;
                while (i2 < exVar.getChildCount()) {
                    View childAt = exVar.getChildAt(i2);
                    if (childAt instanceof c14) {
                        c14 c14Var = (c14) childAt;
                        if (c14Var.isPressed()) {
                            float f10 = c14Var.e;
                            if (f10 != f8) {
                                c14Var.e = Utilities.i(f10 + 0.16f, f8, f5);
                                c14Var.invalidate();
                            }
                        }
                        if (j14Var.h1 == null || (bnVar = c14Var.c) == null) {
                            f3 = f8;
                        } else {
                            f3 = f8;
                            qm qmVar = (qm) j14Var.h1.get(bnVar.getDocumentId());
                            if (qmVar != null) {
                                int u02 = vxb.u0(vxb.A6, j14Var.H0);
                                if (u02 != j14Var.K1 || (porterDuffColorFilter = j14Var.J1) == null) {
                                    j14Var.K1 = u02;
                                    f4 = f9;
                                    porterDuffColorFilter = new PorterDuffColorFilter(u02, PorterDuff.Mode.SRC_IN);
                                    j14Var.J1 = porterDuffColorFilter;
                                } else {
                                    f4 = f9;
                                }
                                qmVar.setColorFilter(porterDuffColorFilter);
                                ArrayList arrayList4 = (ArrayList) sparseArray.get(childAt.getTop());
                                if (arrayList4 == null) {
                                    arrayList4 = !arrayList.isEmpty() ? (ArrayList) go4.l(1, arrayList) : new ArrayList();
                                    sparseArray.put(childAt.getTop(), arrayList4);
                                }
                                arrayList4.add(c14Var);
                            }
                        }
                        f4 = f9;
                    } else {
                        f3 = f8;
                        f4 = f9;
                        canvas2.save();
                        canvas2.translate(childAt.getLeft(), childAt.getTop());
                        childAt.draw(canvas2);
                        canvas2.restore();
                    }
                    i2++;
                    f8 = f3;
                    f9 = f4;
                    f5 = 0.0f;
                }
                float f11 = f8;
                float f12 = f9;
                ArrayList arrayList5 = this.h;
                arrayList5.clear();
                ArrayList arrayList6 = this.f;
                arrayList5.addAll(arrayList6);
                arrayList6.clear();
                long currentTimeMillis = System.currentTimeMillis();
                int i3 = 0;
                while (true) {
                    int size2 = sparseArray.size();
                    arrayList2 = this.r;
                    if (i3 >= size2) {
                        break;
                    }
                    ArrayList arrayList7 = (ArrayList) sparseArray.valueAt(i3);
                    View view = (View) arrayList7.get(0);
                    exVar.getClass();
                    int T = RecyclerView.T(view);
                    SparseArray sparseArray2 = sparseArray;
                    int i4 = 0;
                    while (true) {
                        if (i4 >= arrayList5.size()) {
                            a14Var = null;
                            break;
                        } else {
                            if (((a14) arrayList5.get(i4)).N == T) {
                                a14Var = (a14) arrayList5.get(i4);
                                arrayList5.remove(i4);
                                break;
                            }
                            i4++;
                        }
                    }
                    if (a14Var == null) {
                        if (arrayList2.isEmpty()) {
                            a14Var = new a14(this);
                            a14Var.l(7);
                        } else {
                            a14Var = (a14) go4.l(1, arrayList2);
                        }
                        a14Var.N = T;
                        a14Var.e();
                    }
                    arrayList6.add(a14Var);
                    a14Var.O = arrayList7;
                    canvas2.save();
                    canvas2.translate(0.0f, view.getY() + view.getPaddingTop());
                    a14 a14Var2 = a14Var;
                    Canvas canvas3 = canvas2;
                    a14Var2.a(canvas3, currentTimeMillis, getMeasuredWidth(), view.getMeasuredHeight() - view.getPaddingBottom(), 1.0f);
                    canvas2 = canvas3;
                    canvas2.restore();
                    i3++;
                    sparseArray = sparseArray2;
                }
                for (int i5 = 0; i5 < arrayList5.size(); i5++) {
                    if (arrayList2.size() < 3) {
                        arrayList2.add((a14) arrayList5.get(i5));
                        ((a14) arrayList5.get(i5)).O = null;
                        ((a14) arrayList5.get(i5)).k();
                    } else {
                        ((a14) arrayList5.get(i5)).f();
                    }
                }
                arrayList5.clear();
                canvas2.restore();
                canvas2.restore();
                if (exVar.getAlpha() < f11) {
                    int width = getWidth() / 2;
                    int height = (getHeight() + ((int) M5)) / 2;
                    int M6 = bm.M(16.0f);
                    nk2Var.setAlpha((int) ((f11 - exVar.getAlpha()) * f12));
                    nk2Var.setBounds(width - M6, height - M6, width + M6, height + M6);
                    nk2Var.draw(canvas2);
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
            j14 j14Var = this.E;
            if (y < j14Var.y0() - bm.M(6.0f)) {
                j14Var.dismiss();
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.d = true;
        ImageReceiver imageReceiver = this.w;
        if (imageReceiver != null) {
            imageReceiver.I();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        ArrayList arrayList;
        super.onDetachedFromWindow();
        int i = 0;
        this.d = false;
        int i2 = 0;
        while (true) {
            arrayList = this.f;
            if (i2 >= arrayList.size()) {
                break;
            }
            ((a14) arrayList.get(i2)).f();
            i2++;
        }
        while (true) {
            ArrayList arrayList2 = this.r;
            if (i >= arrayList2.size()) {
                break;
            }
            ((a14) arrayList2.get(i)).f();
            i++;
        }
        arrayList.clear();
        bn.release(this, (LongSparseArray<qm>) this.E.h1);
        ImageReceiver imageReceiver = this.w;
        if (imageReceiver != null) {
            imageReceiver.K();
        }
    }
}

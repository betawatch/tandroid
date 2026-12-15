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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class e14 extends FrameLayout {
    public final /* synthetic */ m14 E;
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
    public e14(m14 m14Var, Context context) {
        super(context);
        this.E = m14Var;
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
        m14 m14Var = this.E;
        ex exVar = m14Var.m1;
        if (exVar == null) {
            bnVarArr = new bn[0];
        } else {
            bn[] bnVarArr2 = new bn[exVar.getChildCount()];
            for (int i = 0; i < exVar.getChildCount(); i++) {
                View childAt = exVar.getChildAt(i);
                if (childAt instanceof f14) {
                    bnVarArr2[i] = ((f14) childAt).c;
                }
            }
            bnVarArr = bnVarArr2;
        }
        m14Var.h1 = bn.update(3, this, bnVarArr, (LongSparseArray<qm>) m14Var.h1);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float f;
        float f2;
        SparseArray sparseArray;
        ArrayList arrayList;
        ArrayList arrayList2;
        d14 d14Var;
        float f3;
        float f4;
        bn bnVar;
        PorterDuffColorFilter porterDuffColorFilter;
        Canvas canvas2 = canvas;
        m14 m14Var = this.E;
        nk2 nk2Var = m14Var.v1;
        ex exVar = m14Var.m1;
        if (this.d) {
            int u0 = gyb.u0(gyb.b5, m14Var.H0);
            Paint paint = this.a;
            paint.setColor(u0);
            gyb.m(paint);
            this.b.reset();
            float y0 = m14Var.y0();
            float d = this.s.d(y0 <= ((float) m14Var.b.getPaddingTop()));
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
                m14Var.E0(z);
            }
            gyb.q0.setColor(gyb.u0(gyb.rj, m14Var.H0));
            gyb.q0.setAlpha((int) (q4f.a(U1 / bm.M(f), 0.0f, 1.0f) * gyb.q0.getAlpha()));
            int M4 = bm.M(36.0f);
            float M5 = U1 + bm.M(10.0f);
            rectF.set((getMeasuredWidth() - M4) / 2, M5, (getMeasuredWidth() + M4) / 2, bm.M(4.0f) + M5);
            canvas2.drawRoundRect(rectF, bm.M(f2), bm.M(f2), gyb.q0);
            m14Var.o1.setVisibility((exVar.canScrollVertically(1) || m14Var.r1.getVisibility() == 0) ? 0 : 4);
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
                    if (childAt instanceof f14) {
                        f14 f14Var = (f14) childAt;
                        if (f14Var.isPressed()) {
                            float f10 = f14Var.e;
                            if (f10 != f8) {
                                f14Var.e = Utilities.i(f10 + 0.16f, f8, f5);
                                f14Var.invalidate();
                            }
                        }
                        if (m14Var.h1 == null || (bnVar = f14Var.c) == null) {
                            f3 = f8;
                        } else {
                            f3 = f8;
                            qm qmVar = (qm) m14Var.h1.get(bnVar.getDocumentId());
                            if (qmVar != null) {
                                int u02 = gyb.u0(gyb.A6, m14Var.H0);
                                if (u02 != m14Var.K1 || (porterDuffColorFilter = m14Var.J1) == null) {
                                    m14Var.K1 = u02;
                                    f4 = f9;
                                    porterDuffColorFilter = new PorterDuffColorFilter(u02, PorterDuff.Mode.SRC_IN);
                                    m14Var.J1 = porterDuffColorFilter;
                                } else {
                                    f4 = f9;
                                }
                                qmVar.setColorFilter(porterDuffColorFilter);
                                ArrayList arrayList4 = (ArrayList) sparseArray.get(childAt.getTop());
                                if (arrayList4 == null) {
                                    arrayList4 = !arrayList.isEmpty() ? (ArrayList) jo4.l(1, arrayList) : new ArrayList();
                                    sparseArray.put(childAt.getTop(), arrayList4);
                                }
                                arrayList4.add(f14Var);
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
                            d14Var = null;
                            break;
                        } else {
                            if (((d14) arrayList5.get(i4)).N == T) {
                                d14Var = (d14) arrayList5.get(i4);
                                arrayList5.remove(i4);
                                break;
                            }
                            i4++;
                        }
                    }
                    if (d14Var == null) {
                        if (arrayList2.isEmpty()) {
                            d14Var = new d14(this);
                            d14Var.l(7);
                        } else {
                            d14Var = (d14) jo4.l(1, arrayList2);
                        }
                        d14Var.N = T;
                        d14Var.e();
                    }
                    arrayList6.add(d14Var);
                    d14Var.O = arrayList7;
                    canvas2.save();
                    canvas2.translate(0.0f, view.getY() + view.getPaddingTop());
                    d14 d14Var2 = d14Var;
                    Canvas canvas3 = canvas2;
                    d14Var2.a(canvas3, currentTimeMillis, getMeasuredWidth(), view.getMeasuredHeight() - view.getPaddingBottom(), 1.0f);
                    canvas2 = canvas3;
                    canvas2.restore();
                    i3++;
                    sparseArray = sparseArray2;
                }
                for (int i5 = 0; i5 < arrayList5.size(); i5++) {
                    if (arrayList2.size() < 3) {
                        arrayList2.add((d14) arrayList5.get(i5));
                        ((d14) arrayList5.get(i5)).O = null;
                        ((d14) arrayList5.get(i5)).k();
                    } else {
                        ((d14) arrayList5.get(i5)).f();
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
            m14 m14Var = this.E;
            if (y < m14Var.y0() - bm.M(6.0f)) {
                m14Var.dismiss();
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
            ((d14) arrayList.get(i2)).f();
            i2++;
        }
        while (true) {
            ArrayList arrayList2 = this.r;
            if (i >= arrayList2.size()) {
                break;
            }
            ((d14) arrayList2.get(i)).f();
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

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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class a54 extends FrameLayout {
    public final Paint a;
    private Path b;
    public Boolean c;
    public boolean d;
    public final SparseArray e;
    public final ArrayList f;
    public final sl2 h;
    public final go n;
    public ImageReceiver r;
    public boolean s;
    public final go w;
    public final /* synthetic */ i54 x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a54(i54 i54Var, Context context) {
        super(context);
        this.x = i54Var;
        this.a = new Paint();
        this.b = new Path();
        this.c = null;
        this.e = new SparseArray();
        this.f = new ArrayList();
        this.h = new sl2(this);
        d93 d93Var = d93.h;
        this.n = new go(this, 0L, 350L, d93Var);
        this.w = new go(this, 0L, 320L, d93Var);
    }

    public final void a() {
        ao[] aoVarArr;
        i54 i54Var = this.x;
        fy fyVar = i54Var.p1;
        if (fyVar == null) {
            aoVarArr = new ao[0];
        } else {
            ao[] aoVarArr2 = new ao[fyVar.getChildCount()];
            for (int i = 0; i < fyVar.getChildCount(); i++) {
                View childAt = fyVar.getChildAt(i);
                if (childAt instanceof b54) {
                    aoVarArr2[i] = ((b54) childAt).a;
                }
            }
            aoVarArr = aoVarArr2;
        }
        i54Var.k1 = ao.update(3, this, aoVarArr, (LongSparseArray<pn>) i54Var.k1);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float f;
        float f2;
        SparseArray sparseArray;
        ArrayList arrayList;
        sl2 sl2Var;
        lm2 lm2Var;
        SparseArray sparseArray2;
        long j;
        gn gnVar;
        long j2;
        PorterDuffColorFilter porterDuffColorFilter;
        float f3;
        float f4;
        ao aoVar;
        PorterDuffColorFilter porterDuffColorFilter2;
        a54 a54Var = this;
        i54 i54Var = a54Var.x;
        lm2 lm2Var2 = i54Var.y1;
        fy fyVar = i54Var.p1;
        if (a54Var.d) {
            int u0 = ord.u0(ord.b5, i54Var.K0);
            Paint paint = a54Var.a;
            paint.setColor(u0);
            ord.m(paint);
            a54Var.b.reset();
            float z0 = i54Var.z0();
            float e = a54Var.n.e(z0 <= ((float) i54Var.b.getPaddingTop()));
            float f5 = 0.0f;
            float V1 = an.V1(z0, 0.0f, e);
            if (a54Var.r != null) {
                float M = an.M(140.0f);
                float M2 = an.M(20.0f);
                if (V1 < M + M2) {
                    a54Var.s = false;
                }
                f = 20.0f;
                f2 = 2.0f;
                a54Var.r.setAlpha(a54Var.w.e(a54Var.s));
                float alpha = a54Var.r.getAlpha();
                ImageReceiver imageReceiver = a54Var.r;
                if (alpha > 0.0f) {
                    float alpha2 = ((imageReceiver.getAlpha() * 0.4f) + 0.6f) * M;
                    float f6 = alpha2 / 2.0f;
                    a54Var.r.h0((a54Var.getWidth() / 2.0f) - f6, ((V1 - M2) - (M / 2.0f)) - f6, alpha2, alpha2);
                    a54Var.r.g(canvas);
                } else {
                    imageReceiver.J();
                    a54Var.r = null;
                }
            } else {
                f = 20.0f;
                f2 = 2.0f;
            }
            float f7 = 1.0f;
            float M3 = an.M((1.0f - e) * 14.0f);
            RectF rectF = an.P;
            rectF.set(a54Var.getPaddingLeft(), V1, a54Var.getWidth() - a54Var.getPaddingRight(), a54Var.getBottom() + M3);
            a54Var.b.addRoundRect(rectF, M3, M3, Path.Direction.CW);
            canvas.drawPath(a54Var.b, paint);
            boolean z = e > 0.5f;
            Boolean bool = a54Var.c;
            if (bool == null || z != bool.booleanValue()) {
                a54Var.c = Boolean.valueOf(z);
                i54Var.F0(z);
            }
            ord.q0.setColor(ord.u0(ord.rj, i54Var.K0));
            ord.q0.setAlpha((int) (x0h.a(V1 / an.M(f), 0.0f, 1.0f) * ord.q0.getAlpha()));
            int M4 = an.M(36.0f);
            float M5 = V1 + an.M(10.0f);
            rectF.set((a54Var.getMeasuredWidth() - M4) / 2, M5, (a54Var.getMeasuredWidth() + M4) / 2, an.M(4.0f) + M5);
            canvas.drawRoundRect(rectF, an.M(f2), an.M(f2), ord.q0);
            i54Var.r1.setVisibility((fyVar.canScrollVertically(1) || i54Var.u1.getVisibility() == 0) ? 0 : 4);
            if (fyVar != null) {
                canvas.save();
                canvas.translate(fyVar.getLeft(), fyVar.getY() + 0.0f);
                canvas.clipRect(0, 0, fyVar.getWidth(), fyVar.getHeight());
                float f8 = 255.0f;
                canvas.saveLayerAlpha(0.0f, 0.0f, fyVar.getWidth(), fyVar.getHeight(), (int) (fyVar.getAlpha() * 255.0f), 31);
                int i = 0;
                while (true) {
                    sparseArray = a54Var.e;
                    int size = sparseArray.size();
                    arrayList = a54Var.f;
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
                while (i2 < fyVar.getChildCount()) {
                    View childAt = fyVar.getChildAt(i2);
                    if (childAt instanceof b54) {
                        b54 b54Var = (b54) childAt;
                        if (b54Var.isPressed()) {
                            float f9 = b54Var.c;
                            if (f9 != f7) {
                                b54Var.c = Utilities.i(f9 + 0.16f, f7, f5);
                                b54Var.invalidate();
                            }
                        }
                        if (i54Var.k1 == null || (aoVar = b54Var.a) == null) {
                            f3 = f7;
                        } else {
                            f3 = f7;
                            pn pnVar = (pn) i54Var.k1.get(aoVar.getDocumentId());
                            if (pnVar != null) {
                                int u02 = ord.u0(ord.A6, i54Var.K0);
                                if (u02 != i54Var.N1 || (porterDuffColorFilter2 = i54Var.M1) == null) {
                                    i54Var.N1 = u02;
                                    f4 = f8;
                                    porterDuffColorFilter2 = new PorterDuffColorFilter(u02, PorterDuff.Mode.SRC_IN);
                                    i54Var.M1 = porterDuffColorFilter2;
                                } else {
                                    f4 = f8;
                                }
                                pnVar.setColorFilter(porterDuffColorFilter2);
                                ArrayList arrayList3 = (ArrayList) sparseArray.get(childAt.getTop());
                                if (arrayList3 == null) {
                                    arrayList3 = !arrayList.isEmpty() ? (ArrayList) kl4.n(1, arrayList) : new ArrayList();
                                    sparseArray.put(childAt.getTop(), arrayList3);
                                }
                                arrayList3.add(b54Var);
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
                    sl2Var = a54Var.h;
                    if (i3 >= size2) {
                        break;
                    }
                    ArrayList arrayList4 = (ArrayList) sparseArray.valueAt(i3);
                    View view = (View) arrayList4.get(0);
                    sl2Var.b = arrayList4;
                    canvas.save();
                    canvas.translate(0.0f, view.getY() + view.getPaddingTop());
                    i54 i54Var2 = ((a54) sl2Var.c).x;
                    if (((ArrayList) sl2Var.b) != null) {
                        int i4 = 0;
                        while (i4 < ((ArrayList) sl2Var.b).size()) {
                            b54 b54Var2 = (b54) ((ArrayList) sl2Var.b).get(i4);
                            ao aoVar2 = b54Var2.a;
                            if (aoVar2 == null) {
                                sparseArray2 = sparseArray;
                                j = currentTimeMillis;
                                lm2Var = lm2Var2;
                            } else {
                                lm2Var = lm2Var2;
                                pn pnVar2 = (pn) i54Var2.k1.get(aoVar2.getDocumentId());
                                if (pnVar2 == null || (gnVar = pnVar2.k) == null) {
                                    sparseArray2 = sparseArray;
                                    j = currentTimeMillis;
                                } else {
                                    if (pnVar2.g == 8) {
                                        sparseArray2 = sparseArray;
                                        j = currentTimeMillis;
                                        j2 = 0;
                                    } else {
                                        sparseArray2 = sparseArray;
                                        j = currentTimeMillis;
                                        j2 = j;
                                    }
                                    if (gnVar.x() != null) {
                                        pnVar2.k.x().R(j2);
                                    }
                                    if (pnVar2.k.l() != null) {
                                        pnVar2.k.l().D(j2);
                                    }
                                    int u03 = ord.u0(ord.A6, i54Var2.K0);
                                    if (u03 != i54Var2.N1 || (porterDuffColorFilter = i54Var2.M1) == null) {
                                        i54Var2.N1 = u03;
                                        porterDuffColorFilter = new PorterDuffColorFilter(u03, PorterDuff.Mode.SRC_IN);
                                        i54Var2.M1 = porterDuffColorFilter;
                                    }
                                    pnVar2.setColorFilter(porterDuffColorFilter);
                                    pnVar2.setAlpha((int) (b54Var2.getAlpha() * f11));
                                    float width = ((b54Var2.getWidth() - b54Var2.getPaddingLeft()) - b54Var2.getPaddingRight()) / f2;
                                    float height = ((b54Var2.getHeight() - b54Var2.getPaddingTop()) - b54Var2.getPaddingBottom()) / f2;
                                    float right = (b54Var2.getRight() + b54Var2.getLeft()) / f2;
                                    float paddingTop = b54Var2.getPaddingTop() + height;
                                    float f12 = b54Var2.c;
                                    float f13 = f12 != 0.0f ? (((f10 - f12) * 0.2f) + 0.8f) * f10 : f10;
                                    pnVar2.setBounds((int) (right - ((b54Var2.getScaleX() * width) * f13)), (int) (paddingTop - ((b54Var2.getScaleY() * height) * f13)), (int) ((b54Var2.getScaleX() * width * f13) + right), (int) ((b54Var2.getScaleY() * height * f13) + paddingTop));
                                    pnVar2.draw(canvas);
                                }
                            }
                            i4++;
                            sparseArray = sparseArray2;
                            lm2Var2 = lm2Var;
                            currentTimeMillis = j;
                        }
                    }
                    canvas.restore();
                    i3++;
                    a54Var = this;
                    sparseArray = sparseArray;
                    lm2Var2 = lm2Var2;
                    currentTimeMillis = currentTimeMillis;
                }
                lm2 lm2Var3 = lm2Var2;
                sl2Var.b = null;
                canvas.restore();
                canvas.restore();
                if (fyVar.getAlpha() < f10) {
                    int width2 = getWidth() / 2;
                    int height2 = (getHeight() + ((int) M5)) / 2;
                    int M6 = an.M(16.0f);
                    lm2Var3.setAlpha((int) ((f10 - fyVar.getAlpha()) * f11));
                    lm2Var3.setBounds(width2 - M6, height2 - M6, width2 + M6, height2 + M6);
                    lm2Var3.draw(canvas);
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
            i54 i54Var = this.x;
            if (y < i54Var.z0() - an.M(6.0f)) {
                i54Var.dismiss();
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
        ao.release(this, (LongSparseArray<pn>) this.x.k1);
        ImageReceiver imageReceiver = this.r;
        if (imageReceiver != null) {
            imageReceiver.J();
        }
    }
}

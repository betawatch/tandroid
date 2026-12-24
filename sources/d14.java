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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class d14 extends FrameLayout {
    public final Paint a;
    private Path b;
    public Boolean c;
    public boolean d;
    public final SparseArray e;
    public final ArrayList f;
    public final a57 h;
    public final gn n;
    public ImageReceiver r;
    public boolean s;
    public final gn w;
    public final /* synthetic */ l14 x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d14(l14 l14Var, Context context) {
        super(context);
        this.x = l14Var;
        this.a = new Paint();
        this.b = new Path();
        this.c = null;
        this.e = new SparseArray();
        this.f = new ArrayList();
        this.h = new a57((Object) this, (byte) 24);
        a73 a73Var = a73.h;
        this.n = new gn(this, 0L, 350L, a73Var);
        this.w = new gn(this, 0L, 320L, a73Var);
    }

    public final void a() {
        bn[] bnVarArr;
        l14 l14Var = this.x;
        ex exVar = l14Var.m1;
        if (exVar == null) {
            bnVarArr = new bn[0];
        } else {
            bn[] bnVarArr2 = new bn[exVar.getChildCount()];
            for (int i = 0; i < exVar.getChildCount(); i++) {
                View childAt = exVar.getChildAt(i);
                if (childAt instanceof e14) {
                    bnVarArr2[i] = ((e14) childAt).a;
                }
            }
            bnVarArr = bnVarArr2;
        }
        l14Var.h1 = bn.update(3, this, bnVarArr, (LongSparseArray<qm>) l14Var.h1);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float f;
        float f2;
        SparseArray sparseArray;
        ArrayList arrayList;
        a57 a57Var;
        nk2 nk2Var;
        SparseArray sparseArray2;
        long j;
        hm hmVar;
        long j2;
        PorterDuffColorFilter porterDuffColorFilter;
        float f3;
        float f4;
        bn bnVar;
        PorterDuffColorFilter porterDuffColorFilter2;
        d14 d14Var = this;
        l14 l14Var = d14Var.x;
        nk2 nk2Var2 = l14Var.v1;
        ex exVar = l14Var.m1;
        if (d14Var.d) {
            int u0 = p0c.u0(p0c.b5, l14Var.H0);
            Paint paint = d14Var.a;
            paint.setColor(u0);
            p0c.m(paint);
            d14Var.b.reset();
            float z0 = l14Var.z0();
            float e = d14Var.n.e(z0 <= ((float) l14Var.b.getPaddingTop()));
            float f5 = 0.0f;
            float V1 = bm.V1(z0, 0.0f, e);
            if (d14Var.r != null) {
                float M = bm.M(140.0f);
                float M2 = bm.M(20.0f);
                if (V1 < M + M2) {
                    d14Var.s = false;
                }
                f = 20.0f;
                f2 = 2.0f;
                d14Var.r.setAlpha(d14Var.w.e(d14Var.s));
                float alpha = d14Var.r.getAlpha();
                ImageReceiver imageReceiver = d14Var.r;
                if (alpha > 0.0f) {
                    float alpha2 = ((imageReceiver.getAlpha() * 0.4f) + 0.6f) * M;
                    float f6 = alpha2 / 2.0f;
                    d14Var.r.g0((d14Var.getWidth() / 2.0f) - f6, ((V1 - M2) - (M / 2.0f)) - f6, alpha2, alpha2);
                    d14Var.r.g(canvas);
                } else {
                    imageReceiver.J();
                    d14Var.r = null;
                }
            } else {
                f = 20.0f;
                f2 = 2.0f;
            }
            float f7 = 1.0f;
            float M3 = bm.M((1.0f - e) * 14.0f);
            RectF rectF = bm.P;
            rectF.set(d14Var.getPaddingLeft(), V1, d14Var.getWidth() - d14Var.getPaddingRight(), d14Var.getBottom() + M3);
            d14Var.b.addRoundRect(rectF, M3, M3, Path.Direction.CW);
            canvas.drawPath(d14Var.b, paint);
            boolean z = e > 0.5f;
            Boolean bool = d14Var.c;
            if (bool == null || z != bool.booleanValue()) {
                d14Var.c = Boolean.valueOf(z);
                l14Var.F0(z);
            }
            p0c.q0.setColor(p0c.u0(p0c.rj, l14Var.H0));
            p0c.q0.setAlpha((int) (u7f.a(V1 / bm.M(f), 0.0f, 1.0f) * p0c.q0.getAlpha()));
            int M4 = bm.M(36.0f);
            float M5 = V1 + bm.M(10.0f);
            rectF.set((d14Var.getMeasuredWidth() - M4) / 2, M5, (d14Var.getMeasuredWidth() + M4) / 2, bm.M(4.0f) + M5);
            canvas.drawRoundRect(rectF, bm.M(f2), bm.M(f2), p0c.q0);
            l14Var.o1.setVisibility((exVar.canScrollVertically(1) || l14Var.r1.getVisibility() == 0) ? 0 : 4);
            if (exVar != null) {
                canvas.save();
                canvas.translate(exVar.getLeft(), exVar.getY() + 0.0f);
                canvas.clipRect(0, 0, exVar.getWidth(), exVar.getHeight());
                float f8 = 255.0f;
                canvas.saveLayerAlpha(0.0f, 0.0f, exVar.getWidth(), exVar.getHeight(), (int) (exVar.getAlpha() * 255.0f), 31);
                int i = 0;
                while (true) {
                    sparseArray = d14Var.e;
                    int size = sparseArray.size();
                    arrayList = d14Var.f;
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
                while (i2 < exVar.getChildCount()) {
                    View childAt = exVar.getChildAt(i2);
                    if (childAt instanceof e14) {
                        e14 e14Var = (e14) childAt;
                        if (e14Var.isPressed()) {
                            float f9 = e14Var.c;
                            if (f9 != f7) {
                                e14Var.c = Utilities.i(f9 + 0.16f, f7, f5);
                                e14Var.invalidate();
                            }
                        }
                        if (l14Var.h1 == null || (bnVar = e14Var.a) == null) {
                            f3 = f7;
                        } else {
                            f3 = f7;
                            qm qmVar = (qm) l14Var.h1.get(bnVar.getDocumentId());
                            if (qmVar != null) {
                                int u02 = p0c.u0(p0c.A6, l14Var.H0);
                                if (u02 != l14Var.K1 || (porterDuffColorFilter2 = l14Var.J1) == null) {
                                    l14Var.K1 = u02;
                                    f4 = f8;
                                    porterDuffColorFilter2 = new PorterDuffColorFilter(u02, PorterDuff.Mode.SRC_IN);
                                    l14Var.J1 = porterDuffColorFilter2;
                                } else {
                                    f4 = f8;
                                }
                                qmVar.setColorFilter(porterDuffColorFilter2);
                                ArrayList arrayList3 = (ArrayList) sparseArray.get(childAt.getTop());
                                if (arrayList3 == null) {
                                    arrayList3 = !arrayList.isEmpty() ? (ArrayList) ho4.l(1, arrayList) : new ArrayList();
                                    sparseArray.put(childAt.getTop(), arrayList3);
                                }
                                arrayList3.add(e14Var);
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
                    a57Var = d14Var.h;
                    if (i3 >= size2) {
                        break;
                    }
                    ArrayList arrayList4 = (ArrayList) sparseArray.valueAt(i3);
                    View view = (View) arrayList4.get(0);
                    a57Var.b = arrayList4;
                    canvas.save();
                    canvas.translate(0.0f, view.getY() + view.getPaddingTop());
                    l14 l14Var2 = ((d14) a57Var.c).x;
                    if (((ArrayList) a57Var.b) != null) {
                        int i4 = 0;
                        while (i4 < ((ArrayList) a57Var.b).size()) {
                            e14 e14Var2 = (e14) ((ArrayList) a57Var.b).get(i4);
                            bn bnVar2 = e14Var2.a;
                            if (bnVar2 == null) {
                                sparseArray2 = sparseArray;
                                j = currentTimeMillis;
                                nk2Var = nk2Var2;
                            } else {
                                nk2Var = nk2Var2;
                                qm qmVar2 = (qm) l14Var2.h1.get(bnVar2.getDocumentId());
                                if (qmVar2 == null || (hmVar = qmVar2.k) == null) {
                                    sparseArray2 = sparseArray;
                                    j = currentTimeMillis;
                                } else {
                                    if (qmVar2.g == 8) {
                                        sparseArray2 = sparseArray;
                                        j = currentTimeMillis;
                                        j2 = 0;
                                    } else {
                                        sparseArray2 = sparseArray;
                                        j = currentTimeMillis;
                                        j2 = j;
                                    }
                                    if (hmVar.x() != null) {
                                        qmVar2.k.x().R(j2);
                                    }
                                    if (qmVar2.k.l() != null) {
                                        qmVar2.k.l().D(j2);
                                    }
                                    int u03 = p0c.u0(p0c.A6, l14Var2.H0);
                                    if (u03 != l14Var2.K1 || (porterDuffColorFilter = l14Var2.J1) == null) {
                                        l14Var2.K1 = u03;
                                        porterDuffColorFilter = new PorterDuffColorFilter(u03, PorterDuff.Mode.SRC_IN);
                                        l14Var2.J1 = porterDuffColorFilter;
                                    }
                                    qmVar2.setColorFilter(porterDuffColorFilter);
                                    qmVar2.setAlpha((int) (e14Var2.getAlpha() * f11));
                                    float width = ((e14Var2.getWidth() - e14Var2.getPaddingLeft()) - e14Var2.getPaddingRight()) / f2;
                                    float height = ((e14Var2.getHeight() - e14Var2.getPaddingTop()) - e14Var2.getPaddingBottom()) / f2;
                                    float right = (e14Var2.getRight() + e14Var2.getLeft()) / f2;
                                    float paddingTop = e14Var2.getPaddingTop() + height;
                                    float f12 = e14Var2.c;
                                    float f13 = f12 != 0.0f ? (((f10 - f12) * 0.2f) + 0.8f) * f10 : f10;
                                    qmVar2.setBounds((int) (right - ((e14Var2.getScaleX() * width) * f13)), (int) (paddingTop - ((e14Var2.getScaleY() * height) * f13)), (int) ((e14Var2.getScaleX() * width * f13) + right), (int) ((e14Var2.getScaleY() * height * f13) + paddingTop));
                                    qmVar2.draw(canvas);
                                }
                            }
                            i4++;
                            sparseArray = sparseArray2;
                            nk2Var2 = nk2Var;
                            currentTimeMillis = j;
                        }
                    }
                    canvas.restore();
                    i3++;
                    d14Var = this;
                    sparseArray = sparseArray;
                    nk2Var2 = nk2Var2;
                    currentTimeMillis = currentTimeMillis;
                }
                nk2 nk2Var3 = nk2Var2;
                a57Var.b = null;
                canvas.restore();
                canvas.restore();
                if (exVar.getAlpha() < f10) {
                    int width2 = getWidth() / 2;
                    int height2 = (getHeight() + ((int) M5)) / 2;
                    int M6 = bm.M(16.0f);
                    nk2Var3.setAlpha((int) ((f10 - exVar.getAlpha()) * f11));
                    nk2Var3.setBounds(width2 - M6, height2 - M6, width2 + M6, height2 + M6);
                    nk2Var3.draw(canvas);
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
            l14 l14Var = this.x;
            if (y < l14Var.z0() - bm.M(6.0f)) {
                l14Var.dismiss();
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
        bn.release(this, (LongSparseArray<qm>) this.x.h1);
        ImageReceiver imageReceiver = this.r;
        if (imageReceiver != null) {
            imageReceiver.J();
        }
    }
}

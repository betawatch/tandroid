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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class my3 extends FrameLayout {
    public final /* synthetic */ uy3 E;
    public final Paint a;
    private Path b;
    public Boolean c;
    public boolean d;
    public final SparseArray e;
    public final ArrayList f;
    public final ArrayList h;
    public final ArrayList n;
    public final ArrayList r;
    public final lm s;
    public ImageReceiver w;
    public boolean x;
    public final lm y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public my3(uy3 uy3Var, Context context) {
        super(context);
        this.E = uy3Var;
        this.a = new Paint();
        this.b = new Path();
        this.c = null;
        this.e = new SparseArray();
        this.f = new ArrayList();
        this.h = new ArrayList();
        this.n = new ArrayList();
        this.r = new ArrayList();
        t43 t43Var = t43.h;
        this.s = new lm(this, 0L, 350L, t43Var);
        this.y = new lm(this, 0L, 320L, t43Var);
    }

    public final void a() {
        gm[] gmVarArr;
        uy3 uy3Var = this.E;
        hw hwVar = uy3Var.q1;
        if (hwVar == null) {
            gmVarArr = new gm[0];
        } else {
            gm[] gmVarArr2 = new gm[hwVar.getChildCount()];
            for (int i = 0; i < hwVar.getChildCount(); i++) {
                View childAt = hwVar.getChildAt(i);
                if (childAt instanceof ny3) {
                    gmVarArr2[i] = ((ny3) childAt).c;
                }
            }
            gmVarArr = gmVarArr2;
        }
        uy3Var.l1 = gm.update(3, this, gmVarArr, (LongSparseArray<vl>) uy3Var.l1);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float f;
        float f2;
        SparseArray sparseArray;
        ArrayList arrayList;
        ArrayList arrayList2;
        ly3 ly3Var;
        float f3;
        float f4;
        gm gmVar;
        PorterDuffColorFilter porterDuffColorFilter;
        Canvas canvas2 = canvas;
        uy3 uy3Var = this.E;
        li2 li2Var = uy3Var.z1;
        hw hwVar = uy3Var.q1;
        if (this.d) {
            int v0 = pqb.v0(pqb.h5, uy3Var.J0);
            Paint paint = this.a;
            paint.setColor(v0);
            pqb.m(paint);
            this.b.reset();
            float E0 = uy3Var.E0();
            float d = this.s.d(E0 <= ((float) uy3Var.b.getPaddingTop()));
            float f5 = 0.0f;
            float S1 = gl.S1(E0, 0.0f, d);
            if (this.w != null) {
                float M = gl.M(140.0f);
                float M2 = gl.M(20.0f);
                if (S1 < M + M2) {
                    this.x = false;
                }
                f = 20.0f;
                f2 = 2.0f;
                this.w.setAlpha(this.y.d(this.x));
                float alpha = this.w.getAlpha();
                ImageReceiver imageReceiver = this.w;
                if (alpha > 0.0f) {
                    float alpha2 = ((imageReceiver.getAlpha() * 0.4f) + 0.6f) * M;
                    float f6 = (S1 - M2) - (M / 2.0f);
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
            float M3 = gl.M((1.0f - d) * 14.0f);
            RectF rectF = gl.P;
            rectF.set(getPaddingLeft(), S1, getWidth() - getPaddingRight(), getBottom() + M3);
            this.b.addRoundRect(rectF, M3, M3, Path.Direction.CW);
            canvas2.drawPath(this.b, paint);
            boolean z = d > 0.5f;
            Boolean bool = this.c;
            if (bool == null || z != bool.booleanValue()) {
                this.c = Boolean.valueOf(z);
                uy3Var.K0(z);
            }
            pqb.s0.setColor(pqb.v0(pqb.zj, uy3Var.J0));
            pqb.s0.setAlpha((int) (bwe.a(S1 / gl.M(f), 0.0f, 1.0f) * pqb.s0.getAlpha()));
            int M4 = gl.M(36.0f);
            float M5 = S1 + gl.M(10.0f);
            rectF.set((getMeasuredWidth() - M4) / 2, M5, (getMeasuredWidth() + M4) / 2, gl.M(4.0f) + M5);
            canvas2.drawRoundRect(rectF, gl.M(f2), gl.M(f2), pqb.s0);
            uy3Var.s1.setVisibility((hwVar.canScrollVertically(1) || uy3Var.v1.getVisibility() == 0) ? 0 : 4);
            if (hwVar != null) {
                canvas2.save();
                canvas2.translate(hwVar.getLeft(), hwVar.getY() + 0.0f);
                canvas2.clipRect(0, 0, hwVar.getWidth(), hwVar.getHeight());
                float f9 = 255.0f;
                canvas2.saveLayerAlpha(0.0f, 0.0f, hwVar.getWidth(), hwVar.getHeight(), (int) (hwVar.getAlpha() * 255.0f), 31);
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
                while (i2 < hwVar.getChildCount()) {
                    View childAt = hwVar.getChildAt(i2);
                    if (childAt instanceof ny3) {
                        ny3 ny3Var = (ny3) childAt;
                        if (ny3Var.isPressed()) {
                            float f10 = ny3Var.e;
                            if (f10 != f8) {
                                ny3Var.e = Utilities.i(f10 + 0.16f, f8, f5);
                                ny3Var.invalidate();
                            }
                        }
                        if (uy3Var.l1 == null || (gmVar = ny3Var.c) == null) {
                            f3 = f8;
                        } else {
                            f3 = f8;
                            vl vlVar = (vl) uy3Var.l1.get(gmVar.getDocumentId());
                            if (vlVar != null) {
                                int v02 = pqb.v0(pqb.G6, uy3Var.J0);
                                if (v02 != uy3Var.O1 || (porterDuffColorFilter = uy3Var.N1) == null) {
                                    uy3Var.O1 = v02;
                                    f4 = f9;
                                    porterDuffColorFilter = new PorterDuffColorFilter(v02, PorterDuff.Mode.SRC_IN);
                                    uy3Var.N1 = porterDuffColorFilter;
                                } else {
                                    f4 = f9;
                                }
                                vlVar.setColorFilter(porterDuffColorFilter);
                                ArrayList arrayList4 = (ArrayList) sparseArray.get(childAt.getTop());
                                if (arrayList4 == null) {
                                    arrayList4 = !arrayList.isEmpty() ? (ArrayList) me4.l(1, arrayList) : new ArrayList();
                                    sparseArray.put(childAt.getTop(), arrayList4);
                                }
                                arrayList4.add(ny3Var);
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
                    hwVar.getClass();
                    int S = RecyclerView.S(view);
                    SparseArray sparseArray2 = sparseArray;
                    int i4 = 0;
                    while (true) {
                        if (i4 >= arrayList5.size()) {
                            ly3Var = null;
                            break;
                        } else {
                            if (((ly3) arrayList5.get(i4)).N == S) {
                                ly3Var = (ly3) arrayList5.get(i4);
                                arrayList5.remove(i4);
                                break;
                            }
                            i4++;
                        }
                    }
                    if (ly3Var == null) {
                        if (arrayList2.isEmpty()) {
                            ly3Var = new ly3(this);
                            ly3Var.l(7);
                        } else {
                            ly3Var = (ly3) me4.l(1, arrayList2);
                        }
                        ly3Var.N = S;
                        ly3Var.e();
                    }
                    arrayList6.add(ly3Var);
                    ly3Var.O = arrayList7;
                    canvas2.save();
                    canvas2.translate(0.0f, view.getY() + view.getPaddingTop());
                    ly3 ly3Var2 = ly3Var;
                    Canvas canvas3 = canvas2;
                    ly3Var2.a(canvas3, currentTimeMillis, getMeasuredWidth(), view.getMeasuredHeight() - view.getPaddingBottom(), 1.0f);
                    canvas2 = canvas3;
                    canvas2.restore();
                    i3++;
                    sparseArray = sparseArray2;
                }
                for (int i5 = 0; i5 < arrayList5.size(); i5++) {
                    if (arrayList2.size() < 3) {
                        arrayList2.add((ly3) arrayList5.get(i5));
                        ((ly3) arrayList5.get(i5)).O = null;
                        ((ly3) arrayList5.get(i5)).k();
                    } else {
                        ((ly3) arrayList5.get(i5)).f();
                    }
                }
                arrayList5.clear();
                canvas2.restore();
                canvas2.restore();
                if (hwVar.getAlpha() < f11) {
                    int width = getWidth() / 2;
                    int height = (getHeight() + ((int) M5)) / 2;
                    int M6 = gl.M(16.0f);
                    li2Var.setAlpha((int) ((f11 - hwVar.getAlpha()) * f12));
                    li2Var.setBounds(width - M6, height - M6, width + M6, height + M6);
                    li2Var.draw(canvas2);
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
            uy3 uy3Var = this.E;
            if (y < uy3Var.E0() - gl.M(6.0f)) {
                uy3Var.dismiss();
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
            ((ly3) arrayList.get(i2)).f();
            i2++;
        }
        while (true) {
            ArrayList arrayList2 = this.r;
            if (i >= arrayList2.size()) {
                break;
            }
            ((ly3) arrayList2.get(i)).f();
            i++;
        }
        arrayList.clear();
        gm.release(this, (LongSparseArray<vl>) this.E.l1);
        ImageReceiver imageReceiver = this.w;
        if (imageReceiver != null) {
            imageReceiver.K();
        }
    }
}

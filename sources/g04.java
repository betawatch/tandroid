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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class g04 extends FrameLayout {
    public final /* synthetic */ o04 E;
    public final Paint a;
    private Path b;
    public Boolean c;
    public boolean d;
    public final SparseArray e;
    public final ArrayList f;
    public final ArrayList h;
    public final ArrayList n;
    public final ArrayList r;
    public final tm s;
    public ImageReceiver w;
    public boolean x;
    public final tm y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g04(o04 o04Var, Context context) {
        super(context);
        this.E = o04Var;
        this.a = new Paint();
        this.b = new Path();
        this.c = null;
        this.e = new SparseArray();
        this.f = new ArrayList();
        this.h = new ArrayList();
        this.n = new ArrayList();
        this.r = new ArrayList();
        j63 j63Var = j63.h;
        this.s = new tm(this, 0L, 350L, j63Var);
        this.y = new tm(this, 0L, 320L, j63Var);
    }

    public final void a() {
        om[] omVarArr;
        o04 o04Var = this.E;
        tw twVar = o04Var.m1;
        if (twVar == null) {
            omVarArr = new om[0];
        } else {
            om[] omVarArr2 = new om[twVar.getChildCount()];
            for (int i = 0; i < twVar.getChildCount(); i++) {
                View childAt = twVar.getChildAt(i);
                if (childAt instanceof h04) {
                    omVarArr2[i] = ((h04) childAt).c;
                }
            }
            omVarArr = omVarArr2;
        }
        o04Var.h1 = om.update(3, this, omVarArr, (LongSparseArray<dm>) o04Var.h1);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float f;
        float f2;
        SparseArray sparseArray;
        ArrayList arrayList;
        ArrayList arrayList2;
        f04 f04Var;
        float f3;
        float f4;
        om omVar;
        PorterDuffColorFilter porterDuffColorFilter;
        Canvas canvas2 = canvas;
        o04 o04Var = this.E;
        sj2 sj2Var = o04Var.v1;
        tw twVar = o04Var.m1;
        if (this.d) {
            int v0 = xtb.v0(xtb.h5, o04Var.H0);
            Paint paint = this.a;
            paint.setColor(v0);
            xtb.m(paint);
            this.b.reset();
            float y0 = o04Var.y0();
            float d = this.s.d(y0 <= ((float) o04Var.b.getPaddingTop()));
            float f5 = 0.0f;
            float S1 = ol.S1(y0, 0.0f, d);
            if (this.w != null) {
                float M = ol.M(140.0f);
                float M2 = ol.M(20.0f);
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
            float M3 = ol.M((1.0f - d) * 14.0f);
            RectF rectF = ol.P;
            rectF.set(getPaddingLeft(), S1, getWidth() - getPaddingRight(), getBottom() + M3);
            this.b.addRoundRect(rectF, M3, M3, Path.Direction.CW);
            canvas2.drawPath(this.b, paint);
            boolean z = d > 0.5f;
            Boolean bool = this.c;
            if (bool == null || z != bool.booleanValue()) {
                this.c = Boolean.valueOf(z);
                o04Var.E0(z);
            }
            xtb.s0.setColor(xtb.v0(xtb.zj, o04Var.H0));
            xtb.s0.setAlpha((int) (zze.a(S1 / ol.M(f), 0.0f, 1.0f) * xtb.s0.getAlpha()));
            int M4 = ol.M(36.0f);
            float M5 = S1 + ol.M(10.0f);
            rectF.set((getMeasuredWidth() - M4) / 2, M5, (getMeasuredWidth() + M4) / 2, ol.M(4.0f) + M5);
            canvas2.drawRoundRect(rectF, ol.M(f2), ol.M(f2), xtb.s0);
            o04Var.o1.setVisibility((twVar.canScrollVertically(1) || o04Var.r1.getVisibility() == 0) ? 0 : 4);
            if (twVar != null) {
                canvas2.save();
                canvas2.translate(twVar.getLeft(), twVar.getY() + 0.0f);
                canvas2.clipRect(0, 0, twVar.getWidth(), twVar.getHeight());
                float f9 = 255.0f;
                canvas2.saveLayerAlpha(0.0f, 0.0f, twVar.getWidth(), twVar.getHeight(), (int) (twVar.getAlpha() * 255.0f), 31);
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
                while (i2 < twVar.getChildCount()) {
                    View childAt = twVar.getChildAt(i2);
                    if (childAt instanceof h04) {
                        h04 h04Var = (h04) childAt;
                        if (h04Var.isPressed()) {
                            float f10 = h04Var.e;
                            if (f10 != f8) {
                                h04Var.e = Utilities.i(f10 + 0.16f, f8, f5);
                                h04Var.invalidate();
                            }
                        }
                        if (o04Var.h1 == null || (omVar = h04Var.c) == null) {
                            f3 = f8;
                        } else {
                            f3 = f8;
                            dm dmVar = (dm) o04Var.h1.get(omVar.getDocumentId());
                            if (dmVar != null) {
                                int v02 = xtb.v0(xtb.G6, o04Var.H0);
                                if (v02 != o04Var.K1 || (porterDuffColorFilter = o04Var.J1) == null) {
                                    o04Var.K1 = v02;
                                    f4 = f9;
                                    porterDuffColorFilter = new PorterDuffColorFilter(v02, PorterDuff.Mode.SRC_IN);
                                    o04Var.J1 = porterDuffColorFilter;
                                } else {
                                    f4 = f9;
                                }
                                dmVar.setColorFilter(porterDuffColorFilter);
                                ArrayList arrayList4 = (ArrayList) sparseArray.get(childAt.getTop());
                                if (arrayList4 == null) {
                                    arrayList4 = !arrayList.isEmpty() ? (ArrayList) jg4.l(1, arrayList) : new ArrayList();
                                    sparseArray.put(childAt.getTop(), arrayList4);
                                }
                                arrayList4.add(h04Var);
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
                    twVar.getClass();
                    int S = RecyclerView.S(view);
                    SparseArray sparseArray2 = sparseArray;
                    int i4 = 0;
                    while (true) {
                        if (i4 >= arrayList5.size()) {
                            f04Var = null;
                            break;
                        } else {
                            if (((f04) arrayList5.get(i4)).N == S) {
                                f04Var = (f04) arrayList5.get(i4);
                                arrayList5.remove(i4);
                                break;
                            }
                            i4++;
                        }
                    }
                    if (f04Var == null) {
                        if (arrayList2.isEmpty()) {
                            f04Var = new f04(this);
                            f04Var.l(7);
                        } else {
                            f04Var = (f04) jg4.l(1, arrayList2);
                        }
                        f04Var.N = S;
                        f04Var.e();
                    }
                    arrayList6.add(f04Var);
                    f04Var.O = arrayList7;
                    canvas2.save();
                    canvas2.translate(0.0f, view.getY() + view.getPaddingTop());
                    f04 f04Var2 = f04Var;
                    Canvas canvas3 = canvas2;
                    f04Var2.a(canvas3, currentTimeMillis, getMeasuredWidth(), view.getMeasuredHeight() - view.getPaddingBottom(), 1.0f);
                    canvas2 = canvas3;
                    canvas2.restore();
                    i3++;
                    sparseArray = sparseArray2;
                }
                for (int i5 = 0; i5 < arrayList5.size(); i5++) {
                    if (arrayList2.size() < 3) {
                        arrayList2.add((f04) arrayList5.get(i5));
                        ((f04) arrayList5.get(i5)).O = null;
                        ((f04) arrayList5.get(i5)).k();
                    } else {
                        ((f04) arrayList5.get(i5)).f();
                    }
                }
                arrayList5.clear();
                canvas2.restore();
                canvas2.restore();
                if (twVar.getAlpha() < f11) {
                    int width = getWidth() / 2;
                    int height = (getHeight() + ((int) M5)) / 2;
                    int M6 = ol.M(16.0f);
                    sj2Var.setAlpha((int) ((f11 - twVar.getAlpha()) * f12));
                    sj2Var.setBounds(width - M6, height - M6, width + M6, height + M6);
                    sj2Var.draw(canvas2);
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
            o04 o04Var = this.E;
            if (y < o04Var.y0() - ol.M(6.0f)) {
                o04Var.dismiss();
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
            ((f04) arrayList.get(i2)).f();
            i2++;
        }
        while (true) {
            ArrayList arrayList2 = this.r;
            if (i >= arrayList2.size()) {
                break;
            }
            ((f04) arrayList2.get(i)).f();
            i++;
        }
        arrayList.clear();
        om.release(this, (LongSparseArray<dm>) this.E.h1);
        ImageReceiver imageReceiver = this.w;
        if (imageReceiver != null) {
            imageReceiver.K();
        }
    }
}

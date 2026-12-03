// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.LongSparseArray;
import android.view.MotionEvent;
import android.view.View;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class go2 extends View {
    public final Paint a;
    public final int[] b;
    public final Paint c;
    public final LongSparseArray d;
    public long e;
    private Path f;
    public final float[] h;
    public final HashMap n;
    public final /* synthetic */ jo2 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public go2(jo2 jo2Var, Context context) {
        super(context);
        this.r = jo2Var;
        this.a = new Paint(1);
        this.b = new int[]{-16735784, -16752387, -11788361, -6804548, -4707235, -180718, -38656, -152832, -211200, -198077, -2495689, -8996289};
        Paint paint = new Paint(1);
        this.c = paint;
        this.d = new LongSparseArray();
        this.e = Long.MIN_VALUE;
        this.f = new Path();
        this.h = new float[8];
        this.n = new HashMap();
        setPadding(ol.M(14.0f), ol.M(3.0f), ol.M(14.0f), ol.M(3.0f));
        paint.setColor(-1);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeJoin(Paint.Join.ROUND);
        for (int i = 0; i < 12; i++) {
            for (int i2 = 0; i2 < 10; i2++) {
                if (i2 == 0) {
                    this.n.put(Long.valueOf((i << 16) + i2), Integer.valueOf(lo2.f(i / 11.0f, -1, -16777216)));
                } else {
                    int[] iArr = this.b;
                    this.n.put(Long.valueOf((i << 16) + i2), Integer.valueOf(i2 < 6 ? lo2.f(((5 - i2) / 4.0f) * 0.5f, iArr[i], -16777216) : lo2.f(cn9.x(9 - i2, 5.0f, 0.5f, 0.5f), iArr[i], -1)));
                }
            }
        }
    }

    public final void a(int i) {
        for (Map.Entry entry : this.n.entrySet()) {
            if (((Integer) entry.getValue()).intValue() == i) {
                long longValue = ((Long) entry.getKey()).longValue();
                b((int) (longValue >> 16), (int) (longValue - (r5 << 16)));
                return;
            }
        }
        this.e = Long.MIN_VALUE;
        invalidate();
    }

    public final void b(int i, int i2) {
        long j = (i << 16) + i2;
        this.e = j;
        LongSparseArray longSparseArray = this.d;
        if (longSparseArray.get(j) == null) {
            longSparseArray.put(this.e, Float.valueOf(0.0f));
        }
        invalidate();
    }

    public final void c(MotionEvent motionEvent) {
        int width = ((getWidth() - getPaddingLeft()) - getPaddingRight()) / 12;
        int height = ((getHeight() - getPaddingTop()) - getPaddingBottom()) / 10;
        int x = (int) ((motionEvent.getX() - getPaddingLeft()) / width);
        int y = (int) (motionEvent.getY() / height);
        Integer num = (Integer) this.n.get(Long.valueOf((x << 16) + y));
        if (num != null) {
            int intValue = num.intValue();
            int i = jo2.p1;
            this.r.z0(intValue, 3);
            b(x, y);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Path path;
        Path path2;
        Path path3;
        HashMap hashMap;
        super.onDraw(canvas);
        RectF rectF = ol.P;
        rectF.set(getPaddingLeft(), getPaddingTop(), getWidth() - getPaddingRight(), getHeight() - getPaddingBottom());
        canvas.save();
        jo2 jo2Var = this.r;
        path = jo2Var.k1;
        path.rewind();
        path2 = jo2Var.k1;
        float f = 10.0f;
        path2.addRoundRect(rectF, ol.M(10.0f), ol.M(10.0f), Path.Direction.CW);
        path3 = jo2Var.k1;
        canvas.clipPath(path3);
        float width = ((getWidth() - getPaddingLeft()) - getPaddingRight()) / 12.0f;
        float height = ((getHeight() - getPaddingTop()) - getPaddingBottom()) / 10.0f;
        int i = 0;
        while (true) {
            hashMap = this.n;
            if (i >= 12) {
                break;
            }
            for (int i2 = 0; i2 < 10; i2++) {
                Integer num = (Integer) hashMap.get(Long.valueOf((i << 16) + i2));
                if (num != null) {
                    int intValue = num.intValue();
                    Paint paint = this.a;
                    paint.setColor(intValue);
                    RectF rectF2 = ol.P;
                    rectF2.set((i * width) + getPaddingLeft(), (i2 * height) + getPaddingTop(), ((i + 1) * width) + getPaddingLeft(), ((i2 + 1) * height) + getPaddingTop());
                    canvas.drawRect(rectF2, paint);
                }
            }
            i++;
        }
        canvas.restore();
        int i3 = 0;
        while (true) {
            LongSparseArray longSparseArray = this.d;
            if (i3 >= longSparseArray.size()) {
                return;
            }
            long keyAt = longSparseArray.keyAt(i3);
            float floatValue = ((Float) longSparseArray.valueAt(i3)).floatValue();
            float min = this.e == keyAt ? Math.min(1.0f, floatValue + 0.045714285f) : Math.max(0.0f, floatValue - 0.10666667f);
            float f2 = f;
            int i4 = (int) (keyAt >> 16);
            int i5 = (int) (keyAt - (i4 << 16));
            Integer num2 = (Integer) hashMap.get(Long.valueOf(keyAt));
            Paint paint2 = this.c;
            if (num2 != null) {
                paint2.setColor(ol.B(num2.intValue()) > 0.721f ? -15658735 : -1);
            }
            paint2.setStrokeWidth(j63.h.getInterpolation(min) * ol.M(3.0f));
            this.f.rewind();
            RectF rectF3 = ol.P;
            float f3 = width;
            float f4 = height;
            HashMap hashMap2 = hashMap;
            rectF3.set((i4 * width) + getPaddingLeft(), (i5 * height) + getPaddingTop(), ((i4 + 1) * f3) + getPaddingLeft(), ((i5 + 1) * f4) + getPaddingTop());
            float M = (i4 == 0 && i5 == 0) ? ol.M(f2) : 0.0f;
            float[] fArr = this.h;
            fArr[1] = M;
            fArr[0] = M;
            float M2 = (i4 == 11 && i5 == 0) ? ol.M(f2) : 0.0f;
            fArr[3] = M2;
            fArr[2] = M2;
            float M3 = (i4 == 11 && i5 == 9) ? ol.M(f2) : 0.0f;
            fArr[5] = M3;
            fArr[4] = M3;
            float M4 = (i4 == 0 && i5 == 9) ? ol.M(f2) : 0.0f;
            fArr[7] = M4;
            fArr[6] = M4;
            this.f.addRoundRect(rectF3, fArr, Path.Direction.CW);
            canvas.drawPath(this.f, paint2);
            if (min > 0.0f || this.e == keyAt) {
                if (min < 1.0f) {
                    invalidate();
                }
                longSparseArray.setValueAt(i3, Float.valueOf(min));
            } else {
                longSparseArray.removeAt(i3);
                i3--;
                invalidate();
            }
            i3++;
            f = f2;
            width = f3;
            height = f4;
            hashMap = hashMap2;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x000d, code lost:
    
        if (r0 != 3) goto L14;
     */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0) {
            if (actionMasked == 1) {
                c(motionEvent);
            } else if (actionMasked == 2) {
                c(motionEvent);
            }
            getParent().requestDisallowInterceptTouchEvent(false);
        } else {
            c(motionEvent);
            getParent().requestDisallowInterceptTouchEvent(true);
        }
        return true;
    }
}

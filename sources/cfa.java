// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import j$.util.Objects;
import java.util.ArrayList;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public class cfa extends ScrollView implements cu5 {
    public boolean H;
    public float[] I;
    public int J;
    public float[] K;
    public int L;
    public boolean M;
    public ArrayList N;
    public final w0a O;
    public final ArrayList P;
    public final ArrayList Q;
    public final f6c a;
    public final t1 b;
    public final float c;
    public final Paint d;
    public final Paint e;
    public final Paint f;
    public final Rect h;
    public final RectF n;
    public final RectF r;
    public final Matrix s;
    public Bitmap w;
    public int x;
    public int y;

    public cfa(Context context, t1 t1Var, f6c f6cVar, boolean z) {
        super(context);
        this.c = cm.M(16.0f);
        this.d = new Paint();
        this.e = new Paint();
        this.f = new Paint(3);
        this.h = new Rect();
        this.n = new RectF();
        this.r = new RectF();
        this.s = new Matrix();
        this.I = new float[80];
        this.K = new float[32];
        this.O = new w0a(this, (byte) 21);
        this.P = new ArrayList();
        this.Q = new ArrayList();
        this.a = f6cVar;
        this.b = t1Var;
        setWillNotDraw(false);
        t1Var.setPadding(cm.M(12.0f), cm.M(z ? 12.0f : 4.0f), cm.M(12.0f), cm.M(12.0f));
    }

    private void setOverscrolling(boolean z) {
        if (this.M != z) {
            this.M = z;
            invalidate();
            ArrayList arrayList = this.N;
            if (arrayList != null) {
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    w85 w85Var = (w85) this.N.get(size);
                    if (w85Var.a != z) {
                        w85Var.a = z;
                        b95 b95Var = w85Var.b;
                        b95Var.h++;
                        b95Var.j += z ? 1 : -1;
                    }
                }
            }
        }
    }

    @Override // cu5
    public final void a(xwb xwbVar, RectF rectF) {
        xwbVar.b = true;
    }

    public final void b(View view, View view2) {
        if (view == null || view2 == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        ViewGroup.LayoutParams layoutParams2 = view2.getLayoutParams();
        ViewParent parent = view.getParent();
        float f = 0.0f;
        t1 t1Var = this.b;
        float f2 = (parent == t1Var || !(layoutParams instanceof ViewGroup.MarginLayoutParams)) ? 0.0f : ((ViewGroup.MarginLayoutParams) layoutParams).topMargin;
        float f3 = (view2.getParent() == t1Var || !(layoutParams2 instanceof ViewGroup.MarginLayoutParams)) ? 0.0f : ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin;
        View view3 = view2;
        while ((view3.getParent() instanceof ViewGroup) && view3.getParent() != t1Var) {
            ViewGroup viewGroup = (ViewGroup) view3.getParent();
            int childCount = viewGroup.getChildCount() - 1;
            while (true) {
                if (childCount >= 0) {
                    View childAt = viewGroup.getChildAt(childCount);
                    if (childAt.getVisibility() != 8) {
                        if (childAt != view3) {
                            break;
                        }
                    } else {
                        childCount--;
                    }
                }
            }
            f += viewGroup.getPaddingBottom();
            view3 = viewGroup;
        }
        float f4 = f3 + f;
        float i = i(view) + t1Var.getX();
        float j = (j(view) + t1Var.getY()) - f2;
        float width = view.getWidth() + i;
        float j2 = j(view2) + t1Var.getY() + view2.getHeight() + f4;
        if (width <= i || j2 <= j) {
            return;
        }
        int i2 = this.J;
        int i3 = i2 + 5;
        float[] fArr = this.I;
        if (i3 > fArr.length) {
            float[] fArr2 = new float[fArr.length << 1];
            System.arraycopy(fArr, 0, fArr2, 0, i2);
            this.I = fArr2;
            fArr = fArr2;
        }
        int i4 = this.J;
        int i5 = i4 + 1;
        this.J = i5;
        fArr[i4] = i;
        int i6 = i4 + 2;
        this.J = i6;
        fArr[i5] = j;
        int i7 = i4 + 3;
        this.J = i7;
        fArr[i6] = width;
        int i8 = i4 + 4;
        this.J = i8;
        fArr[i7] = j2;
        this.J = i4 + 5;
        fArr[i8] = view.getAlpha();
    }

    public final void c() {
        int i = 0;
        this.J = 0;
        ArrayList arrayList = this.Q;
        arrayList.clear();
        h(this.b, 0.0f, 0.0f);
        int size = arrayList.size();
        while (true) {
            View view = null;
            View view2 = null;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                View view3 = (View) obj;
                if (Objects.equals(view3.getTag(), -33024) || (view3 instanceof r3c) || (view3 instanceof aua) || (view3 instanceof wo4)) {
                    b(view, view2);
                } else {
                    if (view != null && Math.abs(view2.getAlpha() - view3.getAlpha()) > 0.1f) {
                        b(view, view2);
                        view = null;
                    }
                    if (view == null) {
                        view = view3;
                    }
                    view2 = view3;
                }
            }
            b(view, view2);
            return;
        }
    }

    public final void d(Canvas canvas, int i, float f, float f2, float f3, float f4, RectF rectF) {
        if (rectF.intersects(f, f2, f3, f4)) {
            int i2 = (i & 1) == 0 ? 0 : this.x;
            int i3 = i >= 2 ? this.x : 0;
            int i4 = this.x;
            Rect rect = this.h;
            rect.set(i2, i3, i2 + i4, i4 + i3);
            RectF rectF2 = this.n;
            rectF2.set(f, f2, f3, f4);
            canvas.drawBitmap(this.w, rect, rectF2, this.f);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        float f;
        float f2;
        float f3;
        boolean z;
        int o = lq2.o(j6c.u0(j6c.U6, this.a), v18.d4);
        Paint paint = this.d;
        paint.setColor(o);
        if (this.y != o) {
            this.y = o;
            this.w = null;
        }
        c();
        if (this.H) {
            float scrollX = getScrollX();
            float scrollY = getScrollY();
            float width = scrollX + getWidth();
            float height = getHeight() + scrollY;
            t1 t1Var = this.b;
            float y = cyb.y(t1Var.getX(), t1Var.getPaddingLeft(), width, scrollX);
            float z2 = cyb.z(t1Var.getX() + t1Var.getWidth(), t1Var.getPaddingRight(), width, y);
            boolean z3 = false;
            this.L = 0;
            for (int i = 0; i < this.J; i += 5) {
                float max = Math.max(scrollY, this.I[i + 1]);
                float min = Math.min(height, this.I[i + 3]);
                if (min > max) {
                    int i2 = this.L;
                    int i3 = i2 + 2;
                    float[] fArr = this.K;
                    if (i3 > fArr.length) {
                        float[] fArr2 = new float[fArr.length << 1];
                        System.arraycopy(fArr, 0, fArr2, 0, i2);
                        this.K = fArr2;
                        fArr = fArr2;
                    }
                    int i4 = this.L;
                    int i5 = i4 + 1;
                    this.L = i5;
                    fArr[i4] = max;
                    this.L = i4 + 2;
                    fArr[i5] = min;
                }
            }
            for (int i6 = 2; i6 < this.L; i6 += 2) {
                float[] fArr3 = this.K;
                float f4 = fArr3[i6];
                float f5 = fArr3[i6 + 1];
                int i7 = i6 - 2;
                while (i7 >= 0) {
                    float[] fArr4 = this.K;
                    float f6 = fArr4[i7];
                    if (f6 > f4) {
                        fArr4[i7 + 2] = f6;
                        fArr4[i7 + 3] = fArr4[i7 + 1];
                        i7 -= 2;
                    }
                }
                float[] fArr5 = this.K;
                fArr5[i7 + 2] = f4;
                fArr5[i7 + 3] = f5;
            }
            int i8 = 0;
            int i9 = 0;
            while (i8 < this.L) {
                float[] fArr6 = this.K;
                float f7 = fArr6[i8];
                float f8 = fArr6[i8 + 1];
                if (i9 > 0) {
                    int i10 = i9 - 1;
                    z = z3;
                    float f9 = fArr6[i10];
                    if (f7 <= 1.0f + f9) {
                        fArr6[i10] = Math.max(f9, f8);
                        i8 += 2;
                        z3 = z;
                    }
                } else {
                    z = z3;
                }
                int i11 = i9 + 1;
                fArr6[i9] = f7;
                i9 += 2;
                fArr6[i11] = f8;
                i8 += 2;
                z3 = z;
            }
            boolean z4 = z3;
            this.L = i9;
            if (i9 == 0 || y >= z2) {
                canvas.drawRect(scrollX, scrollY, width, height, paint);
            } else {
                float[] fArr7 = this.K;
                float f10 = fArr7[z4 ? 1 : 0];
                float f11 = fArr7[i9 - 1];
                if (f10 > scrollY) {
                    canvas.drawRect(scrollX, scrollY, width, Math.min(height, f10 + 1.0f), paint);
                }
                if (f11 < height) {
                    canvas.drawRect(scrollX, Math.max(scrollY, f11 - 1.0f), width, height, paint);
                    f = height;
                } else {
                    f = height;
                }
                float max2 = Math.max(scrollY, f10);
                float min2 = Math.min(f, f11);
                if (min2 > max2) {
                    canvas.drawRect(scrollX, max2, Math.min(width, y + 1.0f), min2, paint);
                    canvas.drawRect(Math.max(scrollX, z2 - 1.0f), max2, width, min2, paint);
                }
                int i12 = 2;
                while (i12 < this.L) {
                    float[] fArr8 = this.K;
                    float f12 = fArr8[i12 - 1];
                    float f13 = fArr8[i12];
                    if (f13 > f12) {
                        f2 = y;
                        f3 = z2;
                        canvas.drawRect(f2, Math.max(scrollY, f12 - 1.0f), f3, Math.min(f, f13 + 1.0f), paint);
                    } else {
                        f2 = y;
                        f3 = z2;
                    }
                    i12 += 2;
                    y = f2;
                    z2 = f3;
                }
            }
            g(canvas);
        } else {
            g(canvas);
        }
        super.dispatchDraw(canvas);
        float scrollX2 = getScrollX();
        float scrollY2 = getScrollY();
        float width2 = getWidth() + getScrollX();
        float height2 = getHeight() + getScrollY();
        RectF rectF = this.r;
        rectF.set(scrollX2, scrollY2, width2, height2);
        f(canvas, rectF);
    }

    /* JADX WARN: Code restructure failed: missing block: B:60:0x013b, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x013f, code lost:
    
        throw r0;
     */
    @Override // cu5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void e(Canvas canvas, RectF rectF) {
        RectF rectF2 = this.n;
        Paint paint = this.e;
        Matrix matrix = this.s;
        t1 t1Var = this.b;
        long uptimeMillis = SystemClock.uptimeMillis();
        if (this.M && getOverScrollMode() != 2) {
            canvas.save();
            try {
                canvas.clipRect(rectF);
                if (getMatrix().invert(matrix)) {
                    canvas.concat(matrix);
                }
                canvas.translate(-getX(), -getY());
                try {
                    super.drawChild(canvas, this, uptimeMillis);
                } catch (Throwable th) {
                    pj4.g(th, true);
                }
                return;
            } finally {
            }
        }
        int i = j6c.U6;
        f6c f6cVar = this.a;
        int o = lq2.o(j6c.u0(i, f6cVar), v18.d4);
        this.d.setColor(o);
        if (this.y != o) {
            this.y = o;
            this.w = null;
        }
        float scrollX = getScrollX();
        float scrollY = getScrollY();
        RectF rectF3 = this.r;
        rectF3.set(rectF);
        rectF3.offset(scrollX, scrollY);
        c();
        int u0 = j6c.u0(j6c.X5, f6cVar);
        canvas.save();
        try {
            canvas.clipRect(rectF);
            canvas.translate(-scrollX, -scrollY);
            for (int i2 = 0; i2 < this.J; i2 += 5) {
                float[] fArr = this.I;
                int i3 = i2 + 1;
                int i4 = i2 + 2;
                int i5 = i2 + 3;
                if (rectF3.intersects(fArr[i2], fArr[i3], fArr[i4], fArr[i5])) {
                    paint.setColor(lq2.o(u0, Math.round(Color.alpha(u0) * Math.max(0.0f, Math.min(1.0f, this.I[i2 + 4])))));
                    float[] fArr2 = this.I;
                    rectF2.set(fArr2[i2], fArr2[i3], fArr2[i4], fArr2[i5]);
                    float f = this.c;
                    canvas.drawRoundRect(rectF2, f, f, paint);
                }
            }
            canvas.save();
            canvas.translate(t1Var.getX(), t1Var.getY());
            float x = t1Var.getX();
            float y = t1Var.getY();
            for (int i6 = 0; i6 < t1Var.getChildCount(); i6++) {
                View childAt = t1Var.getChildAt(i6);
                if (childAt.getVisibility() == 0) {
                    float x2 = childAt.getX() + x;
                    float y2 = childAt.getY() + y;
                    if (rectF3.intersects(x2, y2, childAt.getWidth() + x2, childAt.getHeight() + y2)) {
                        t1Var.drawChild(canvas, childAt, uptimeMillis);
                    }
                }
            }
            canvas.restore();
            f(canvas, rectF3);
        } finally {
        }
    }

    public final void f(Canvas canvas, RectF rectF) {
        if (this.J != 0) {
            float f = this.c;
            if (f > 0.0f) {
                int max = Math.max(1, (int) Math.ceil(f));
                if (this.w == null || this.x != max) {
                    this.x = max;
                    int i = max << 1;
                    this.w = Bitmap.createBitmap(i, i, Bitmap.Config.ARGB_8888);
                    Canvas canvas2 = new Canvas(this.w);
                    canvas2.drawColor(this.d.getColor());
                    Paint paint = new Paint(1);
                    paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                    float f2 = max;
                    canvas2.drawCircle(f2, f2, f, paint);
                }
                for (int i2 = 0; i2 < this.J; i2 += 5) {
                    float[] fArr = this.I;
                    float f3 = fArr[i2];
                    float f4 = fArr[i2 + 1];
                    float f5 = fArr[i2 + 2];
                    float f6 = fArr[i2 + 3];
                    float f7 = this.x;
                    d(canvas, 0, f3, f4, f3 + f7, f4 + f7, rectF);
                    float f8 = this.x;
                    d(canvas, 1, f5 - f8, f4, f5, f4 + f8, rectF);
                    float f9 = this.x;
                    d(canvas, 2, f3, f6 - f9, f3 + f9, f6, rectF);
                    float f10 = this.x;
                    d(canvas, 3, f5 - f10, f6 - f10, f5, f6, rectF);
                }
            }
        }
    }

    public final void g(Canvas canvas) {
        float scrollX = getScrollX();
        float scrollY = getScrollY();
        float width = getWidth() + getScrollX();
        float height = getHeight() + getScrollY();
        RectF rectF = this.r;
        rectF.set(scrollX, scrollY, width, height);
        for (int i = 0; i < this.J; i += 5) {
            float[] fArr = this.I;
            int i2 = i + 1;
            int i3 = i + 2;
            int i4 = i + 3;
            if (rectF.intersects(fArr[i], fArr[i2], fArr[i3], fArr[i4])) {
                float f = this.I[i + 4];
                int u0 = j6c.u0(j6c.X5, this.a);
                int round = Math.round(Math.max(0.0f, Math.min(1.0f, f)) * Color.alpha(u0));
                int o = !this.H ? lq2.o(u0, round) : lq2.k(lq2.o(u0, round), this.d.getColor());
                Paint paint = this.e;
                paint.setColor(o);
                float[] fArr2 = this.I;
                canvas.drawRect(fArr2[i], fArr2[i2], fArr2[i3], fArr2[i4], paint);
            }
        }
    }

    public final void h(LinearLayout linearLayout, float f, float f2) {
        for (int i = 0; i < linearLayout.getChildCount(); i++) {
            View childAt = linearLayout.getChildAt(i);
            if (childAt.getVisibility() == 0) {
                if (childAt instanceof LinearLayout) {
                    LinearLayout linearLayout2 = (LinearLayout) childAt;
                    if (linearLayout2.getOrientation() == 1) {
                        float x = childAt.getX() + f;
                        t1 t1Var = this.b;
                        if (x <= t1Var.getPaddingLeft() && childAt.getX() + f + childAt.getWidth() >= t1Var.getWidth() - t1Var.getPaddingRight()) {
                            h(linearLayout2, childAt.getX() + f, childAt.getY() + f2);
                        }
                    }
                }
                this.Q.add(childAt);
            }
        }
    }

    public final float i(View view) {
        if (view == this.b) {
            return 0.0f;
        }
        if (!(view.getParent() instanceof View)) {
            return view.getX();
        }
        return view.getX() + i((View) view.getParent());
    }

    public final float j(View view) {
        if (view == this.b) {
            return 0.0f;
        }
        if (!(view.getParent() instanceof View)) {
            return view.getY();
        }
        return view.getY() + j((View) view.getParent());
    }

    public final /* synthetic */ void k() {
        setOverscrolling(false);
    }

    @Override // android.widget.ScrollView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        removeCallbacks(this.O);
        setOverscrolling(false);
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final void onScrollChanged(int i, int i2, int i3, int i4) {
        super.onScrollChanged(i, i2, i3, i4);
        ArrayList arrayList = this.P;
        int size = arrayList.size();
        int i5 = 0;
        while (i5 < size) {
            Object obj = arrayList.get(i5);
            i5++;
            ((Runnable) obj).run();
        }
        invalidate();
        this.b.invalidate();
    }

    @Override // android.view.View
    public final boolean overScrollBy(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, boolean z) {
        long j = i4 + i2;
        if (getOverScrollMode() != 2 && (j < 0 || j > i6)) {
            setOverscrolling(true);
            w0a w0aVar = this.O;
            removeCallbacks(w0aVar);
            postDelayed(w0aVar, 500L);
        }
        return super.overScrollBy(i, i2, i3, i4, i5, i6, i7, i8, z);
    }

    public void setDrawBackground(boolean z) {
        if (this.H == z) {
            return;
        }
        this.H = z;
        invalidate();
    }
}

// default package

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Shader;
import android.text.Layout;
import android.view.Choreographer;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class gl7 implements Choreographer.FrameCallback {
    public static final LinearGradient E;
    public static final Matrix F = new Matrix();
    public static final Paint y;
    public final Choreographer a = Choreographer.getInstance();
    public ArrayList b = new ArrayList();
    public final ArrayList c = new ArrayList();
    public int d = 0;
    public int e = 0;
    public float f = 0.0f;
    public boolean h = false;
    public boolean n = true;
    public long r = 0;
    public float s = hl.M(40.0f);
    public View w;
    public tb2 x;

    static {
        Paint paint = new Paint(1);
        y = paint;
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 1.0f, 0.0f, -1, 16777215, Shader.TileMode.CLAMP);
        E = linearGradient;
        paint.setShader(linearGradient);
    }

    public static void b(Canvas canvas, Layout layout, int i, float f, fl7 fl7Var) {
        if (layout != null) {
            int lineCount = layout.getLineCount();
            if (i < 0 || i >= lineCount) {
                return;
            }
            fl7 fp6Var = fl7Var != null ? fl7Var : new fp6(layout, (byte) 12);
            int width = layout.getWidth();
            layout.getHeight();
            int lineTop = layout.getLineTop(i);
            int lineBottom = layout.getLineBottom(i);
            if (lineTop > 0) {
                canvas.save();
                canvas.clipRect(0.0f, 0.0f, width, lineTop);
                fp6Var.a(canvas);
                canvas.restore();
            }
            float lineLeft = layout.getLineLeft(i);
            float lineRight = layout.getLineRight(i);
            float min = Math.min(lineLeft, lineRight);
            float max = Math.max(lineLeft, lineRight);
            if (max > min) {
                int paragraphDirection = layout.getParagraphDirection(i);
                float f2 = max - min;
                float a = xxe.a(f, 0.0f, f2);
                float f3 = a / f2;
                if (a > 0.0f) {
                    if (a >= f2) {
                        canvas.save();
                        canvas.clipRect(0.0f, lineTop, width, lineBottom);
                        fp6Var.a(canvas);
                        canvas.restore();
                        return;
                    }
                    float S1 = hl.S1(-hl.M(50.0f), f2, f3);
                    float f4 = lineTop;
                    float f5 = lineBottom;
                    int saveLayer = canvas.saveLayer(min, f4, max, f5, null);
                    canvas.save();
                    canvas.clipRect(min, f4, max, f5);
                    fp6Var.a(canvas);
                    canvas.restore();
                    Matrix matrix = F;
                    matrix.reset();
                    if (paragraphDirection >= 0) {
                        matrix.setScale(hl.M(50.0f), 1.0f);
                        matrix.postTranslate(S1, 0.0f);
                    } else {
                        matrix.setScale(-hl.M(50.0f), 1.0f);
                        matrix.postTranslate(f2 - S1, 0.0f);
                    }
                    E.setLocalMatrix(matrix);
                    canvas.drawRect(min, f4, max, f5, y);
                    canvas.restoreToCount(saveLayer);
                }
            }
        }
    }

    public static float h(Layout layout, int i) {
        float lineRight = layout.getLineRight(i) - layout.getLineLeft(i);
        return lineRight >= 0.0f ? lineRight : -lineRight;
    }

    public final void a(float f) {
        int size = this.b.size();
        View view = null;
        int i = 0;
        while (i < size) {
            el7 el7Var = (el7) this.b.get(i);
            float f2 = (this.n || i <= this.d) ? 1.0f : 0.0f;
            ArrayList arrayList = this.c;
            float floatValue = i < arrayList.size() ? ((Float) arrayList.get(i)).floatValue() : f2;
            if (floatValue == f2) {
                f2 = floatValue;
            } else if (f > 0.0f && !el7Var.e()) {
                float f3 = f / 0.2f;
                f2 = f2 > floatValue ? Math.min(f2, f3 + floatValue) : Math.max(f2, floatValue - f3);
            }
            if (i < arrayList.size() && f2 != floatValue) {
                arrayList.set(i, Float.valueOf(f2));
            }
            View f4 = el7Var.f();
            if (f4 != null && f4 != view) {
                if (f4.getAlpha() != f2) {
                    f4.setAlpha(f2);
                }
                view = f4;
            }
            i++;
        }
    }

    public final float c(el7 el7Var) {
        int d = d(el7Var);
        if (d < 0) {
            return 1.0f;
        }
        ArrayList arrayList = this.c;
        if (d < arrayList.size()) {
            return ((Float) arrayList.get(d)).floatValue();
        }
        return 1.0f;
    }

    public final int d(el7 el7Var) {
        int size = this.b.size();
        for (int i = 0; i < size; i++) {
            if (this.b.get(i) == el7Var) {
                return i;
            }
        }
        return -1;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        if (this.h) {
            float f = 0.0f;
            if (this.r != 0) {
                float f2 = (j - r0) * 1.0E-9f;
                if (this.b.isEmpty() || f2 <= 0.0f) {
                    this.n = this.b.isEmpty();
                } else {
                    float f3 = this.s * f2;
                    while (true) {
                        if (f3 <= 0.0f) {
                            break;
                        }
                        if (this.d >= this.b.size()) {
                            this.n = true;
                            break;
                        }
                        el7 el7Var = (el7) this.b.get(this.d);
                        Layout a = el7Var.a();
                        if (a != null && a.getLineCount() != 0 && !el7Var.e()) {
                            if (this.e >= a.getLineCount()) {
                                int lineCount = a.getLineCount() - 1;
                                this.e = lineCount;
                                this.f = h(a, lineCount);
                            }
                            float h = h(a, this.e);
                            if (h <= 0.001f) {
                                if (j(a)) {
                                    break;
                                }
                            } else {
                                float f4 = this.f;
                                float f5 = h - f4;
                                if (f5 <= 0.001f) {
                                    if (j(a)) {
                                        break;
                                    }
                                } else {
                                    if (f3 < f5) {
                                        f5 = f3;
                                    }
                                    float f6 = f4 + f5;
                                    this.f = f6;
                                    f3 -= f5;
                                    if (h - f6 <= 0.001f && !j(a)) {
                                        f3 = 0.0f;
                                    }
                                }
                            }
                        } else {
                            this.d++;
                            this.e = 0;
                            this.f = 0.0f;
                        }
                    }
                    this.n = f();
                }
                f = f2;
            }
            this.r = j;
            a(f);
            e();
            if (!this.n) {
                this.a.postFrameCallback(this);
                return;
            }
            this.h = false;
            ArrayList arrayList = this.c;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                arrayList.set(i, Float.valueOf(1.0f));
            }
            int size2 = this.b.size();
            View view = null;
            for (int i2 = 0; i2 < size2; i2++) {
                View f7 = ((el7) this.b.get(i2)).f();
                if (f7 != null && f7 != view) {
                    if (f7.getAlpha() != 1.0f) {
                        f7.setAlpha(1.0f);
                    }
                    view = f7;
                }
            }
            tb2 tb2Var = this.x;
            if (tb2Var != null) {
                tb2Var.run();
                this.x = null;
            }
        }
    }

    public final void e() {
        el7 el7Var;
        int i = this.d;
        View f = (i < 0 || i >= this.b.size() || (el7Var = (el7) this.b.get(this.d)) == null) ? null : el7Var.f();
        if (f != null) {
            f.invalidate();
            View view = this.w;
            if (view != null && view != f) {
                view.invalidate();
            }
            this.w = f;
        }
    }

    public final boolean f() {
        if (!this.b.isEmpty()) {
            int size = this.b.size() - 1;
            Layout layout = null;
            while (size >= 0 && (((el7) this.b.get(size)).e() || (layout = ((el7) this.b.get(size)).a()) == null || layout.getLineCount() <= 0)) {
                size--;
            }
            if (size >= 0 && layout != null) {
                int i = this.d;
                if (i < size) {
                    return false;
                }
                if (i <= size) {
                    int lineCount = layout.getLineCount() - 1;
                    float h = h(layout, lineCount);
                    if (this.e < lineCount || this.f < h - 0.001f) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    public final boolean g(el7 el7Var) {
        Layout a;
        return d(el7Var) == this.d && !el7Var.e() && (a = el7Var.a()) != null && this.e < a.getLineCount();
    }

    public final boolean i(el7 el7Var) {
        int d = d(el7Var);
        if (d < 0 || this.b.isEmpty()) {
            return false;
        }
        int i = this.d;
        return d < i || d <= i;
    }

    public final boolean j(Layout layout) {
        int i = this.e + 1;
        this.e = i;
        this.f = 0.0f;
        if (i >= layout.getLineCount()) {
            int i2 = this.d + 1;
            this.d = i2;
            this.e = 0;
            this.f = 0.0f;
            if (i2 >= this.b.size()) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x018b A[LOOP:2: B:68:0x017d->B:70:0x018b, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x018f A[EDGE_INSN: B:71:0x018f->B:72:0x018f BREAK  A[LOOP:2: B:68:0x017d->B:70:0x018b], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01b1 A[EDGE_INSN: B:83:0x01b1->B:84:0x01b1 BREAK  A[LOOP:3: B:73:0x0193->B:80:0x01a7], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x01c1  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x00fc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void k(ArrayList arrayList) {
        String str;
        int i;
        float f;
        Layout a;
        ArrayList arrayList2;
        int size;
        int size2;
        boolean z;
        boolean z2;
        if (!this.b.isEmpty() && this.d >= this.b.size()) {
            int size3 = this.b.size() - 1;
            this.d = size3;
            Layout a2 = ((el7) this.b.get(size3)).a();
            int max = Math.max(0, a2 == null ? 0 : a2.getLineCount() - 1);
            this.e = max;
            this.f = a2 == null ? 0.0f : a2.getLineWidth(max);
        }
        int i2 = this.d;
        if (i2 < 0 || i2 >= this.b.size()) {
            str = null;
        } else {
            str = ((el7) this.b.get(this.d)).g();
            if (str != null) {
                int i3 = this.d;
                while (i3 > 0 && str.equals(((el7) this.b.get(i3 - 1)).g())) {
                    i3--;
                }
                i = this.d - i3;
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                this.b = arrayList;
                if (str != null) {
                    int size4 = arrayList.size();
                    int i4 = -1;
                    int i5 = -1;
                    for (int i6 = 0; i6 < size4; i6++) {
                        if (!str.equals(((el7) this.b.get(i6)).g())) {
                            if (i4 >= 0) {
                                break;
                            }
                        } else {
                            if (i4 < 0) {
                                i4 = i6;
                            }
                            i5 = i6 + 1;
                        }
                    }
                    if (i4 >= 0) {
                        int i7 = i4 + i;
                        if (i7 >= i5) {
                            this.d = i5;
                            this.e = 0;
                            this.f = 0.0f;
                        } else if (i7 != this.d) {
                            this.d = i7;
                            Layout a3 = ((el7) this.b.get(i7)).a();
                            int lineCount = a3 == null ? 0 : a3.getLineCount();
                            if (this.e >= lineCount) {
                                int max2 = Math.max(0, lineCount - 1);
                                this.e = max2;
                                this.f = lineCount == 0 ? 0.0f : h(a3, max2);
                            }
                        }
                    }
                }
                if (this.b.isEmpty()) {
                    int i8 = this.d;
                    f = 0.0f;
                    while (i8 < this.b.size()) {
                        if (!((el7) this.b.get(i8)).e() && (a = ((el7) this.b.get(i8)).a()) != null) {
                            int min = i8 == this.d ? Math.min(Math.max(this.e, 0), Math.max(0, a.getLineCount() - 1)) : 0;
                            for (int i9 = min; i9 < a.getLineCount(); i9++) {
                                float h = h(a, i9);
                                if (h > 0.001f) {
                                    if (i8 == this.d && i9 == min) {
                                        h -= this.f;
                                        if (h <= 0.001f) {
                                        }
                                    }
                                    f += h;
                                }
                            }
                        }
                        i8++;
                    }
                } else {
                    f = 0.0f;
                }
                float M = hl.M(40.0f);
                if (f > 0.001f) {
                    this.s = M;
                } else {
                    this.s = Math.max(M, f / 1.05f);
                }
                this.n = f();
                while (true) {
                    arrayList2 = this.c;
                    if (arrayList2.size() > this.b.size()) {
                        break;
                    } else {
                        se4.w(1, arrayList2);
                    }
                }
                size = arrayList2.size();
                while (true) {
                    size2 = this.b.size();
                    z = this.n;
                    if (size < size2) {
                        break;
                    }
                    arrayList2.add(Float.valueOf((z || size <= this.d) ? 1.0f : 0.0f));
                    size++;
                }
                if (!z && !(z2 = this.h) && !z2) {
                    this.h = true;
                    if (f()) {
                        this.n = true;
                    }
                    this.r = 0L;
                    this.a.postFrameCallback(this);
                }
                a(0.0f);
                e();
            }
        }
        i = 0;
        if (arrayList == null) {
        }
        this.b = arrayList;
        if (str != null) {
        }
        if (this.b.isEmpty()) {
        }
        float M2 = hl.M(40.0f);
        if (f > 0.001f) {
        }
        this.n = f();
        while (true) {
            arrayList2 = this.c;
            if (arrayList2.size() > this.b.size()) {
            }
            se4.w(1, arrayList2);
        }
        size = arrayList2.size();
        while (true) {
            size2 = this.b.size();
            z = this.n;
            if (size < size2) {
            }
            arrayList2.add(Float.valueOf((z || size <= this.d) ? 1.0f : 0.0f));
            size++;
        }
        if (!z) {
            this.h = true;
            if (f()) {
            }
            this.r = 0L;
            this.a.postFrameCallback(this);
        }
        a(0.0f);
        e();
    }
}

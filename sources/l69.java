// default package

import android.graphics.Canvas;
import android.graphics.CornerPathEffect;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.text.Layout;
import android.text.StaticLayout;
import android.view.View;
import android.view.ViewParent;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public class l69 extends Path {
    public static final /* synthetic */ int v = 0;
    public final hc2 a;
    public final int b;
    public final int c;
    public final int d;
    public final boolean e;
    public final boolean f;
    public final byte[] g;
    public int h;
    public final Paint i;
    public final rx2 j;
    public final un k;
    public final ArrayList l;
    public final ArrayList m;
    public final float n;
    public final float o;
    public final float p;
    public k69 q;
    public final int r;
    public final kte s;
    public final int t;
    public final ArrayList u;

    public l69(final View view, final ViewParent viewParent, int i, ArrayList<w77> arrayList, int i2, int i3, float f) {
        int i4;
        Paint paint = new Paint(1);
        this.i = paint;
        this.j = new rx2();
        this.l = new ArrayList();
        this.m = new ArrayList();
        this.t = 1;
        this.u = new ArrayList();
        this.a = null;
        final byte b = 0;
        this.k = new un(0.0f, new Runnable() { // from class: j69
            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                Object obj = viewParent;
                View view2 = view;
                switch (b2) {
                    case 0:
                        int i5 = l69.v;
                        if (view2 != null) {
                            view2.invalidate();
                        }
                        if (obj instanceof View) {
                            ((View) obj).invalidate();
                            break;
                        }
                        break;
                    default:
                        int i6 = l69.v;
                        if (view2 != null) {
                            view2.invalidate();
                        }
                        if (obj instanceof View) {
                            ((View) obj).invalidate();
                            break;
                        }
                        break;
                }
            }
        }, 350L, 420L, t43.h);
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = false;
        this.f = false;
        if (arrayList == null) {
            return;
        }
        int M = pm.M(4.0f);
        this.h = M;
        paint.setPathEffect(new CornerPathEffect(M));
        boolean z = false;
        for (int i5 = 0; i5 < arrayList.size(); i5++) {
            w77 w77Var = arrayList.get(i5);
            if (w77Var != null && i2 <= w77Var.r && i3 >= (i4 = w77Var.n)) {
                int max = Math.max(0, i2 - i4);
                int i6 = w77Var.n;
                int min = Math.min(i3 - i6, w77Var.r - i6);
                float f2 = -f;
                this.n = f2;
                if (w77Var.L && !w77Var.M) {
                    this.n = f2 + (w77Var.Y ? pm.M(14.0f) : pm.M(10.0f));
                }
                this.o = w77Var.s(arrayList) + w77Var.f;
                this.p = w77Var.M ? pm.M(10.0f) : 0.0f;
                z = z || pm.N1(w77Var.e.getText());
                StaticLayout staticLayout = w77Var.e;
                if (z) {
                    staticLayout.getSelectionPath(max, min, this);
                } else {
                    e(staticLayout, max, min);
                }
                if (w77Var.N && w77Var.h()) {
                    this.m.add(Integer.valueOf(w77Var.c));
                }
            }
        }
        d();
    }

    public static void b(rx2 rx2Var, k69 k69Var, float f, float f2, Rect rect, float f3) {
        float x = k69Var.j != null ? r0.getX() - k69Var.k : 0.0f;
        float y = k69Var.j != null ? r2.getY() - k69Var.l : 0.0f;
        rx2Var.addRect(pm.V1(rect.left - f, k69Var.a + x, f3), pm.V1(k69Var.e ? rect.top - f2 : k69Var.g + y, k69Var.c + y, f3), pm.V1(rect.right - f, k69Var.b + x, f3), pm.V1(k69Var.f ? rect.bottom - f2 : k69Var.h + y, k69Var.d + y, f3), Path.Direction.CW);
    }

    public final void a(float f, float f2, float f3, float f4) {
        if (f >= f3) {
            return;
        }
        float f5 = this.p;
        float max = Math.max(f5, f);
        float max2 = Math.max(f5, f3);
        float f6 = this.n;
        float f7 = max + f6;
        float f8 = this.o;
        float f9 = f2 + f8;
        float f10 = max2 + f6;
        k69 k69Var = new k69();
        k69Var.a = f7 - pm.M(3.0f);
        k69Var.b = f10 + pm.M(3.0f);
        k69Var.c = f9;
        k69Var.d = f4 + f8;
        k69Var.i = this.r;
        kte kteVar = this.s;
        k69Var.j = kteVar;
        if (kteVar != null) {
            k69Var.k = kteVar.getX();
            k69Var.l = kteVar.getY();
        }
        k69 k69Var2 = this.q;
        if (k69Var2 != null) {
            float f11 = k69Var2.d;
            k69Var2.h = (f11 + f9) / 2.0f;
            k69Var.g = (f11 + f9) / 2.0f;
        }
        this.l.add(k69Var);
        this.q = k69Var;
    }

    @Override // android.graphics.Path
    public final void addRect(float f, float f2, float f3, float f4, Path.Direction direction) {
        a(f, f2, f3, f4);
    }

    public final void c(Canvas canvas, float f, float f2, Rect rect, float f3) {
        rx2 rx2Var;
        ArrayList arrayList;
        Rect rect2 = rect;
        int i = 0;
        float f4 = this.k.f(false, 1.0f);
        canvas.save();
        boolean z = this.f;
        rx2 rx2Var2 = this.j;
        hc2 hc2Var = this.a;
        Paint paint = this.i;
        if (z) {
            int Y1 = pm.Y1(f4, pm.M(4.0f), 0);
            if (this.h != Y1) {
                this.h = Y1;
                paint.setPathEffect(new CornerPathEffect(Y1));
            }
            rx2Var2.rewind();
            int e2 = hc2Var.e2(this.g);
            RectF rectF = pm.P;
            rectF.set(hc2Var.getBackgroundDrawableLeft(), hc2Var.d2(e2), hc2Var.getBackgroundDrawableRight(), hc2Var.c2(e2));
            pm.b2(rect2, rectF, f4, rectF);
            rx2Var2.addRect(rectF, Path.Direction.CW);
            rx2Var2.a();
        } else {
            if (!this.e) {
                int i2 = this.t;
                ArrayList arrayList2 = this.l;
                if (i2 <= 1) {
                    canvas.translate(f, f2);
                    rx2Var2.rewind();
                    while (i < arrayList2.size()) {
                        rx2 rx2Var3 = rx2Var2;
                        b(rx2Var3, (k69) arrayList2.get(i), f, f2, rect2, f4);
                        i++;
                        rect2 = rect;
                        rx2Var2 = rx2Var3;
                    }
                    rx2Var = rx2Var2;
                    rx2Var.a();
                    int alpha = paint.getAlpha();
                    paint.setAlpha((int) (alpha * f3));
                    canvas.drawPath(rx2Var, paint);
                    paint.setAlpha(alpha);
                    canvas.restore();
                }
                canvas.translate(f, f2);
                rx2 rx2Var4 = null;
                int i3 = -1;
                int i4 = 0;
                while (true) {
                    int size = arrayList2.size();
                    arrayList = this.u;
                    if (i4 >= size) {
                        break;
                    }
                    k69 k69Var = (k69) arrayList2.get(i4);
                    if (rx2Var4 != null) {
                        if (k69Var.e) {
                            rx2Var4.a();
                        }
                        rx2 rx2Var5 = rx2Var4;
                        float f5 = f4;
                        Rect rect3 = rect2;
                        b(rx2Var5, k69Var, f, f2, rect3, f5);
                        rx2Var4 = rx2Var5;
                        rect2 = rect3;
                        f4 = f5;
                        i4++;
                    }
                    i3++;
                    if (i3 >= arrayList.size()) {
                        arrayList.add(new rx2());
                    }
                    rx2Var4 = (rx2) arrayList.get(i3);
                    rx2Var4.rewind();
                    rx2 rx2Var52 = rx2Var4;
                    float f52 = f4;
                    Rect rect32 = rect2;
                    b(rx2Var52, k69Var, f, f2, rect32, f52);
                    rx2Var4 = rx2Var52;
                    rect2 = rect32;
                    f4 = f52;
                    i4++;
                }
                if (rx2Var4 != null) {
                    rx2Var4.a();
                }
                int alpha2 = paint.getAlpha();
                canvas.saveLayerAlpha(rect2.left - f, rect2.top - f2, rect2.right - f, rect2.bottom - f2, (int) (alpha2 * f3), 31);
                paint.setAlpha(ws7.d4);
                while (i <= i3) {
                    canvas.drawPath((Path) arrayList.get(i), paint);
                    i++;
                }
                paint.setAlpha(alpha2);
                canvas.restore();
                canvas.restore();
                return;
            }
            int Y12 = pm.Y1(f4, pm.M(4.0f), 0);
            if (this.h != Y12) {
                this.h = Y12;
                paint.setPathEffect(new CornerPathEffect(Y12));
            }
            rx2Var2.rewind();
            int l2 = hc2Var.l2(-this.c);
            RectF rectF2 = pm.P;
            rectF2.set(hc2Var.getBackgroundDrawableLeft(), hc2Var.d2(l2), hc2Var.getBackgroundDrawableRight(), hc2Var.c2(l2));
            pm.b2(rect2, rectF2, f4, rectF2);
            rx2Var2.addRect(rectF2, Path.Direction.CW);
            rx2Var2.a();
        }
        rx2Var = rx2Var2;
        int alpha3 = paint.getAlpha();
        paint.setAlpha((int) (alpha3 * f3));
        canvas.drawPath(rx2Var, paint);
        paint.setAlpha(alpha3);
        canvas.restore();
    }

    public final void d() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.l;
            if (i >= arrayList.size()) {
                return;
            }
            k69 k69Var = (k69) arrayList.get(i);
            if (i == 0 || ((k69) arrayList.get(i - 1)).i != k69Var.i) {
                k69Var.e = true;
                k69Var.c -= pm.M(0.66f);
            }
            if (i == arrayList.size() - 1 || ((k69) arrayList.get(i + 1)).i != k69Var.i) {
                k69Var.f = true;
                k69Var.d += pm.M(0.66f);
            }
            i++;
        }
    }

    public final void e(Layout layout, int i, int i2) {
        if (i != i2) {
            if (i2 < i) {
                i2 = i;
                i = i2;
            }
            int lineForOffset = layout.getLineForOffset(i);
            int lineForOffset2 = layout.getLineForOffset(i2);
            int i3 = lineForOffset;
            while (i3 <= lineForOffset2) {
                int lineStart = layout.getLineStart(i3);
                int lineEnd = layout.getLineEnd(i3);
                if (lineEnd != lineStart && (lineStart + 1 != lineEnd || !Character.isWhitespace(layout.getText().charAt(lineStart)))) {
                    float lineLeft = (i3 != lineForOffset || i <= lineStart) ? layout.getLineLeft(i3) : layout.getPrimaryHorizontal(i);
                    float lineRight = (i3 != lineForOffset2 || i2 >= lineEnd) ? layout.getLineRight(i3) : layout.getPrimaryHorizontal(i2);
                    a(Math.min(lineLeft, lineRight), layout.getLineTop(i3), Math.max(lineLeft, lineRight), layout.getLineBottom(i3));
                }
                i3++;
            }
        }
    }

    public l69(hc2 hc2Var, int i, byte[] bArr) {
        Paint paint = new Paint(1);
        this.i = paint;
        this.j = new rx2();
        this.l = new ArrayList();
        this.m = new ArrayList();
        this.t = 1;
        this.u = new ArrayList();
        this.a = hc2Var;
        this.k = new un(0.0f, new pb2(hc2Var, (byte) 14), 350L, 420L, t43.h);
        this.b = i;
        this.g = bArr;
        this.c = 0;
        this.d = 0;
        this.e = false;
        this.f = true;
        int M = pm.M(4.0f);
        this.h = M;
        paint.setPathEffect(new CornerPathEffect(M));
    }

    public l69(hc2 hc2Var, int i, int i2) {
        Paint paint = new Paint(1);
        this.i = paint;
        this.j = new rx2();
        this.l = new ArrayList();
        this.m = new ArrayList();
        this.t = 1;
        this.u = new ArrayList();
        this.a = hc2Var;
        this.k = new un(0.0f, new pb2(hc2Var, (byte) 13), 350L, 420L, t43.h);
        this.b = i;
        int i3 = -i2;
        this.c = i3;
        this.d = i3;
        this.e = true;
        this.f = false;
        int M = pm.M(4.0f);
        this.h = M;
        paint.setPathEffect(new CornerPathEffect(M));
    }

    public l69(final View view, final ViewParent viewParent, int i, fp9 fp9Var, int i2, int i3) {
        final byte b = 1;
        Paint paint = new Paint(1);
        this.i = paint;
        this.j = new rx2();
        this.l = new ArrayList();
        this.m = new ArrayList();
        this.t = 1;
        this.u = new ArrayList();
        this.a = null;
        this.k = new un(0.0f, new Runnable() { // from class: j69
            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                Object obj = viewParent;
                View view2 = view;
                switch (b2) {
                    case 0:
                        int i5 = l69.v;
                        if (view2 != null) {
                            view2.invalidate();
                        }
                        if (obj instanceof View) {
                            ((View) obj).invalidate();
                            break;
                        }
                        break;
                    default:
                        int i6 = l69.v;
                        if (view2 != null) {
                            view2.invalidate();
                        }
                        if (obj instanceof View) {
                            ((View) obj).invalidate();
                            break;
                        }
                        break;
                }
            }
        }, 350L, 420L, t43.h);
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = false;
        this.f = false;
        if (fp9Var == null) {
            return;
        }
        ArrayList arrayList = fp9Var.n;
        int M = pm.M(4.0f);
        this.h = M;
        paint.setPathEffect(new CornerPathEffect(M));
        this.p = -3.4028235E38f;
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            kte kteVar = (kte) arrayList.get(i4);
            Layout a = kteVar == null ? null : kteVar.a();
            if (a != null && a.getText() != null) {
                int intValue = ((Integer) fp9Var.o.get(i4)).intValue();
                int length = a.getText().length();
                int j = Utilities.j(i2 - intValue, length, 0);
                int j2 = Utilities.j(i3 - intValue, length, 0);
                if (j < j2) {
                    this.n = kteVar.getX();
                    this.o = kteVar.getY();
                    this.s = kteVar;
                    this.q = null;
                    int size = this.l.size();
                    if (pm.N1(a.getText())) {
                        a.getSelectionPath(j, j2, this);
                    } else {
                        e(a, j, j2);
                    }
                    if (this.l.size() > size) {
                        this.r++;
                    }
                }
            }
        }
        this.t = Math.max(1, this.r);
        d();
    }
}

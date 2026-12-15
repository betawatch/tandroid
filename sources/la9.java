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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public class la9 extends Path {
    public static final /* synthetic */ int v = 0;
    public final yd2 a;
    public final int b;
    public final int c;
    public final int d;
    public final boolean e;
    public final boolean f;
    public final byte[] g;
    public int h;
    public final Paint i;
    public final a03 j;
    public final gn k;
    public final ArrayList l;
    public final ArrayList m;
    public final float n;
    public final float o;
    public final float p;
    public ka9 q;
    public final int r;
    public final iwb s;
    public final int t;
    public final ArrayList u;

    public la9(final View view, final ViewParent viewParent, int i, ArrayList<ua7> arrayList, int i2, int i3, float f) {
        int i4;
        Paint paint = new Paint(1);
        this.i = paint;
        this.j = new a03();
        this.l = new ArrayList();
        this.m = new ArrayList();
        this.t = 1;
        this.u = new ArrayList();
        this.a = null;
        final byte b = 0;
        this.k = new gn(0.0f, new Runnable() { // from class: ja9
            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                Object obj = viewParent;
                View view2 = view;
                switch (b2) {
                    case 0:
                        int i5 = la9.v;
                        if (view2 != null) {
                            view2.invalidate();
                        }
                        if (obj instanceof View) {
                            ((View) obj).invalidate();
                            break;
                        }
                        break;
                    default:
                        int i6 = la9.v;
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
        }, 350L, 420L, f73.h);
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = false;
        this.f = false;
        if (arrayList == null) {
            return;
        }
        int M = bm.M(4.0f);
        this.h = M;
        paint.setPathEffect(new CornerPathEffect(M));
        boolean z = false;
        for (int i5 = 0; i5 < arrayList.size(); i5++) {
            ua7 ua7Var = arrayList.get(i5);
            if (ua7Var != null && i2 <= ua7Var.r && i3 >= (i4 = ua7Var.n)) {
                int max = Math.max(0, i2 - i4);
                int i6 = ua7Var.n;
                int min = Math.min(i3 - i6, ua7Var.r - i6);
                float f2 = -f;
                this.n = f2;
                if (ua7Var.I && !ua7Var.J) {
                    this.n = f2 + (ua7Var.V ? bm.M(14.0f) : bm.M(10.0f));
                }
                this.o = ua7Var.q(arrayList) + ua7Var.f;
                this.p = ua7Var.J ? bm.M(10.0f) : 0.0f;
                z = z || bm.M1(ua7Var.e.getText());
                StaticLayout staticLayout = ua7Var.e;
                if (z) {
                    staticLayout.getSelectionPath(max, min, this);
                } else {
                    e(staticLayout, max, min);
                }
                if (ua7Var.K && ua7Var.h()) {
                    this.m.add(Integer.valueOf(ua7Var.c));
                }
            }
        }
        d();
    }

    public static void b(a03 a03Var, ka9 ka9Var, float f, float f2, Rect rect, float f3) {
        float x = ka9Var.j != null ? r0.getX() - ka9Var.k : 0.0f;
        float y = ka9Var.j != null ? r2.getY() - ka9Var.l : 0.0f;
        a03Var.addRect(bm.U1(rect.left - f, ka9Var.a + x, f3), bm.U1(ka9Var.e ? rect.top - f2 : ka9Var.g + y, ka9Var.c + y, f3), bm.U1(rect.right - f, ka9Var.b + x, f3), bm.U1(ka9Var.f ? rect.bottom - f2 : ka9Var.h + y, ka9Var.d + y, f3), Path.Direction.CW);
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
        ka9 ka9Var = new ka9();
        ka9Var.a = f7 - bm.M(3.0f);
        ka9Var.b = f10 + bm.M(3.0f);
        ka9Var.c = f9;
        ka9Var.d = f4 + f8;
        ka9Var.i = this.r;
        iwb iwbVar = this.s;
        ka9Var.j = iwbVar;
        if (iwbVar != null) {
            ka9Var.k = iwbVar.getX();
            ka9Var.l = iwbVar.getY();
        }
        ka9 ka9Var2 = this.q;
        if (ka9Var2 != null) {
            float f11 = ka9Var2.d;
            ka9Var2.h = (f11 + f9) / 2.0f;
            ka9Var.g = (f11 + f9) / 2.0f;
        }
        this.l.add(ka9Var);
        this.q = ka9Var;
    }

    @Override // android.graphics.Path
    public final void addRect(float f, float f2, float f3, float f4, Path.Direction direction) {
        a(f, f2, f3, f4);
    }

    public final void c(Canvas canvas, float f, float f2, Rect rect, float f3) {
        a03 a03Var;
        ArrayList arrayList;
        Rect rect2 = rect;
        int i = 0;
        float e = this.k.e(false, 1.0f);
        canvas.save();
        boolean z = this.f;
        a03 a03Var2 = this.j;
        yd2 yd2Var = this.a;
        Paint paint = this.i;
        if (z) {
            int X1 = bm.X1(e, bm.M(4.0f), 0);
            if (this.h != X1) {
                this.h = X1;
                paint.setPathEffect(new CornerPathEffect(X1));
            }
            a03Var2.rewind();
            int X12 = yd2Var.X1(this.g);
            RectF rectF = bm.P;
            rectF.set(yd2Var.getBackgroundDrawableLeft(), yd2Var.W1(X12), yd2Var.getBackgroundDrawableRight(), yd2Var.V1(X12));
            bm.a2(rect2, rectF, e, rectF);
            a03Var2.addRect(rectF, Path.Direction.CW);
            a03Var2.a();
        } else {
            if (!this.e) {
                int i2 = this.t;
                ArrayList arrayList2 = this.l;
                if (i2 <= 1) {
                    canvas.translate(f, f2);
                    a03Var2.rewind();
                    while (i < arrayList2.size()) {
                        a03 a03Var3 = a03Var2;
                        b(a03Var3, (ka9) arrayList2.get(i), f, f2, rect2, e);
                        i++;
                        rect2 = rect;
                        a03Var2 = a03Var3;
                    }
                    a03Var = a03Var2;
                    a03Var.a();
                    int alpha = paint.getAlpha();
                    paint.setAlpha((int) (alpha * f3));
                    canvas.drawPath(a03Var, paint);
                    paint.setAlpha(alpha);
                    canvas.restore();
                }
                canvas.translate(f, f2);
                a03 a03Var4 = null;
                int i3 = -1;
                int i4 = 0;
                while (true) {
                    int size = arrayList2.size();
                    arrayList = this.u;
                    if (i4 >= size) {
                        break;
                    }
                    ka9 ka9Var = (ka9) arrayList2.get(i4);
                    if (a03Var4 != null) {
                        if (ka9Var.e) {
                            a03Var4.a();
                        }
                        a03 a03Var5 = a03Var4;
                        float f4 = e;
                        Rect rect3 = rect2;
                        b(a03Var5, ka9Var, f, f2, rect3, f4);
                        a03Var4 = a03Var5;
                        rect2 = rect3;
                        e = f4;
                        i4++;
                    }
                    i3++;
                    if (i3 >= arrayList.size()) {
                        arrayList.add(new a03());
                    }
                    a03Var4 = (a03) arrayList.get(i3);
                    a03Var4.rewind();
                    a03 a03Var52 = a03Var4;
                    float f42 = e;
                    Rect rect32 = rect2;
                    b(a03Var52, ka9Var, f, f2, rect32, f42);
                    a03Var4 = a03Var52;
                    rect2 = rect32;
                    e = f42;
                    i4++;
                }
                if (a03Var4 != null) {
                    a03Var4.a();
                }
                int alpha2 = paint.getAlpha();
                canvas.saveLayerAlpha(rect2.left - f, rect2.top - f2, rect2.right - f, rect2.bottom - f2, (int) (alpha2 * f3), 31);
                paint.setAlpha(ov7.d4);
                while (i <= i3) {
                    canvas.drawPath((Path) arrayList.get(i), paint);
                    i++;
                }
                paint.setAlpha(alpha2);
                canvas.restore();
                canvas.restore();
                return;
            }
            int X13 = bm.X1(e, bm.M(4.0f), 0);
            if (this.h != X13) {
                this.h = X13;
                paint.setPathEffect(new CornerPathEffect(X13));
            }
            a03Var2.rewind();
            int e2 = yd2Var.e2(-this.c);
            RectF rectF2 = bm.P;
            rectF2.set(yd2Var.getBackgroundDrawableLeft(), yd2Var.W1(e2), yd2Var.getBackgroundDrawableRight(), yd2Var.V1(e2));
            bm.a2(rect2, rectF2, e, rectF2);
            a03Var2.addRect(rectF2, Path.Direction.CW);
            a03Var2.a();
        }
        a03Var = a03Var2;
        int alpha3 = paint.getAlpha();
        paint.setAlpha((int) (alpha3 * f3));
        canvas.drawPath(a03Var, paint);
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
            ka9 ka9Var = (ka9) arrayList.get(i);
            if (i == 0 || ((ka9) arrayList.get(i - 1)).i != ka9Var.i) {
                ka9Var.e = true;
                ka9Var.c -= bm.M(0.66f);
            }
            if (i == arrayList.size() - 1 || ((ka9) arrayList.get(i + 1)).i != ka9Var.i) {
                ka9Var.f = true;
                ka9Var.d += bm.M(0.66f);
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

    public la9(yd2 yd2Var, int i, byte[] bArr) {
        Paint paint = new Paint(1);
        this.i = paint;
        this.j = new a03();
        this.l = new ArrayList();
        this.m = new ArrayList();
        this.t = 1;
        this.u = new ArrayList();
        this.a = yd2Var;
        this.k = new gn(0.0f, new id2(yd2Var, (byte) 13), 350L, 420L, f73.h);
        this.b = i;
        this.g = bArr;
        this.c = 0;
        this.d = 0;
        this.e = false;
        this.f = true;
        int M = bm.M(4.0f);
        this.h = M;
        paint.setPathEffect(new CornerPathEffect(M));
    }

    public la9(yd2 yd2Var, int i, int i2) {
        Paint paint = new Paint(1);
        this.i = paint;
        this.j = new a03();
        this.l = new ArrayList();
        this.m = new ArrayList();
        this.t = 1;
        this.u = new ArrayList();
        this.a = yd2Var;
        this.k = new gn(0.0f, new id2(yd2Var, (byte) 12), 350L, 420L, f73.h);
        this.b = i;
        int i3 = -i2;
        this.c = i3;
        this.d = i3;
        this.e = true;
        this.f = false;
        int M = bm.M(4.0f);
        this.h = M;
        paint.setPathEffect(new CornerPathEffect(M));
    }

    public la9(final View view, final ViewParent viewParent, int i, zt9 zt9Var, int i2, int i3) {
        final byte b = 1;
        Paint paint = new Paint(1);
        this.i = paint;
        this.j = new a03();
        this.l = new ArrayList();
        this.m = new ArrayList();
        this.t = 1;
        this.u = new ArrayList();
        this.a = null;
        this.k = new gn(0.0f, new Runnable() { // from class: ja9
            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                Object obj = viewParent;
                View view2 = view;
                switch (b2) {
                    case 0:
                        int i5 = la9.v;
                        if (view2 != null) {
                            view2.invalidate();
                        }
                        if (obj instanceof View) {
                            ((View) obj).invalidate();
                            break;
                        }
                        break;
                    default:
                        int i6 = la9.v;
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
        }, 350L, 420L, f73.h);
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = false;
        this.f = false;
        if (zt9Var == null) {
            return;
        }
        ArrayList arrayList = zt9Var.n;
        int M = bm.M(4.0f);
        this.h = M;
        paint.setPathEffect(new CornerPathEffect(M));
        this.p = -3.4028235E38f;
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            iwb iwbVar = (iwb) arrayList.get(i4);
            Layout a = iwbVar == null ? null : iwbVar.a();
            if (a != null && a.getText() != null) {
                int intValue = ((Integer) zt9Var.o.get(i4)).intValue();
                int length = a.getText().length();
                int j = Utilities.j(i2 - intValue, length, 0);
                int j2 = Utilities.j(i3 - intValue, length, 0);
                if (j < j2) {
                    this.n = iwbVar.getX();
                    this.o = iwbVar.getY();
                    this.s = iwbVar;
                    this.q = null;
                    int size = this.l.size();
                    if (bm.M1(a.getText())) {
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

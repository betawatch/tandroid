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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public class mc9 extends Path {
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
    public final xz2 j;
    public final gn k;
    public final ArrayList l;
    public final ArrayList m;
    public final float n;
    public final float o;
    public final float p;
    public lc9 q;
    public final int r;
    public final azb s;
    public final int t;
    public final ArrayList u;

    public mc9(final View view, final ViewParent viewParent, int i, ArrayList<cc7> arrayList, int i2, int i3, float f) {
        int i4;
        Paint paint = new Paint(1);
        this.i = paint;
        this.j = new xz2();
        this.l = new ArrayList();
        this.m = new ArrayList();
        this.t = 1;
        this.u = new ArrayList();
        this.a = null;
        final byte b = 0;
        this.k = new gn(0.0f, new Runnable() { // from class: kc9
            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                Object obj = viewParent;
                View view2 = view;
                switch (b2) {
                    case 0:
                        int i5 = mc9.v;
                        if (view2 != null) {
                            view2.invalidate();
                        }
                        if (obj instanceof View) {
                            ((View) obj).invalidate();
                            break;
                        }
                        break;
                    default:
                        int i6 = mc9.v;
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
        }, 350L, 420L, a73.h);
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
            cc7 cc7Var = arrayList.get(i5);
            if (cc7Var != null && i2 <= cc7Var.r && i3 >= (i4 = cc7Var.n)) {
                int max = Math.max(0, i2 - i4);
                int i6 = cc7Var.n;
                int min = Math.min(i3 - i6, cc7Var.r - i6);
                float f2 = -f;
                this.n = f2;
                if (cc7Var.I && !cc7Var.J) {
                    this.n = f2 + (cc7Var.V ? bm.M(14.0f) : bm.M(10.0f));
                }
                this.o = cc7Var.q(arrayList) + cc7Var.f;
                this.p = cc7Var.J ? bm.M(10.0f) : 0.0f;
                z = z || bm.N1(cc7Var.e.getText());
                StaticLayout staticLayout = cc7Var.e;
                if (z) {
                    staticLayout.getSelectionPath(max, min, this);
                } else {
                    e(staticLayout, max, min);
                }
                if (cc7Var.K && cc7Var.h()) {
                    this.m.add(Integer.valueOf(cc7Var.c));
                }
            }
        }
        d();
    }

    public static void b(xz2 xz2Var, lc9 lc9Var, float f, float f2, Rect rect, float f3) {
        float x = lc9Var.j != null ? r0.getX() - lc9Var.k : 0.0f;
        float y = lc9Var.j != null ? r2.getY() - lc9Var.l : 0.0f;
        xz2Var.addRect(bm.V1(rect.left - f, lc9Var.a + x, f3), bm.V1(lc9Var.e ? rect.top - f2 : lc9Var.g + y, lc9Var.c + y, f3), bm.V1(rect.right - f, lc9Var.b + x, f3), bm.V1(lc9Var.f ? rect.bottom - f2 : lc9Var.h + y, lc9Var.d + y, f3), Path.Direction.CW);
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
        lc9 lc9Var = new lc9();
        lc9Var.a = f7 - bm.M(3.0f);
        lc9Var.b = f10 + bm.M(3.0f);
        lc9Var.c = f9;
        lc9Var.d = f4 + f8;
        lc9Var.i = this.r;
        azb azbVar = this.s;
        lc9Var.j = azbVar;
        if (azbVar != null) {
            lc9Var.k = azbVar.getX();
            lc9Var.l = azbVar.getY();
        }
        lc9 lc9Var2 = this.q;
        if (lc9Var2 != null) {
            float f11 = lc9Var2.d;
            lc9Var2.h = (f11 + f9) / 2.0f;
            lc9Var.g = (f11 + f9) / 2.0f;
        }
        this.l.add(lc9Var);
        this.q = lc9Var;
    }

    @Override // android.graphics.Path
    public final void addRect(float f, float f2, float f3, float f4, Path.Direction direction) {
        a(f, f2, f3, f4);
    }

    public final void c(Canvas canvas, float f, float f2, Rect rect, float f3) {
        xz2 xz2Var;
        ArrayList arrayList;
        Rect rect2 = rect;
        int i = 0;
        float f4 = this.k.f(false, 1.0f);
        canvas.save();
        boolean z = this.f;
        xz2 xz2Var2 = this.j;
        yd2 yd2Var = this.a;
        Paint paint = this.i;
        if (z) {
            int Y1 = bm.Y1(f4, bm.M(4.0f), 0);
            if (this.h != Y1) {
                this.h = Y1;
                paint.setPathEffect(new CornerPathEffect(Y1));
            }
            xz2Var2.rewind();
            int b2 = yd2Var.b2(this.g);
            RectF rectF = bm.P;
            rectF.set(yd2Var.getBackgroundDrawableLeft(), yd2Var.a2(b2), yd2Var.getBackgroundDrawableRight(), yd2Var.Z1(b2));
            bm.b2(rect2, rectF, f4, rectF);
            xz2Var2.addRect(rectF, Path.Direction.CW);
            xz2Var2.a();
        } else {
            if (!this.e) {
                int i2 = this.t;
                ArrayList arrayList2 = this.l;
                if (i2 <= 1) {
                    canvas.translate(f, f2);
                    xz2Var2.rewind();
                    while (i < arrayList2.size()) {
                        xz2 xz2Var3 = xz2Var2;
                        b(xz2Var3, (lc9) arrayList2.get(i), f, f2, rect2, f4);
                        i++;
                        rect2 = rect;
                        xz2Var2 = xz2Var3;
                    }
                    xz2Var = xz2Var2;
                    xz2Var.a();
                    int alpha = paint.getAlpha();
                    paint.setAlpha((int) (alpha * f3));
                    canvas.drawPath(xz2Var, paint);
                    paint.setAlpha(alpha);
                    canvas.restore();
                }
                canvas.translate(f, f2);
                xz2 xz2Var4 = null;
                int i3 = -1;
                int i4 = 0;
                while (true) {
                    int size = arrayList2.size();
                    arrayList = this.u;
                    if (i4 >= size) {
                        break;
                    }
                    lc9 lc9Var = (lc9) arrayList2.get(i4);
                    if (xz2Var4 != null) {
                        if (lc9Var.e) {
                            xz2Var4.a();
                        }
                        xz2 xz2Var5 = xz2Var4;
                        float f5 = f4;
                        Rect rect3 = rect2;
                        b(xz2Var5, lc9Var, f, f2, rect3, f5);
                        xz2Var4 = xz2Var5;
                        rect2 = rect3;
                        f4 = f5;
                        i4++;
                    }
                    i3++;
                    if (i3 >= arrayList.size()) {
                        arrayList.add(new xz2());
                    }
                    xz2Var4 = (xz2) arrayList.get(i3);
                    xz2Var4.rewind();
                    xz2 xz2Var52 = xz2Var4;
                    float f52 = f4;
                    Rect rect32 = rect2;
                    b(xz2Var52, lc9Var, f, f2, rect32, f52);
                    xz2Var4 = xz2Var52;
                    rect2 = rect32;
                    f4 = f52;
                    i4++;
                }
                if (xz2Var4 != null) {
                    xz2Var4.a();
                }
                int alpha2 = paint.getAlpha();
                canvas.saveLayerAlpha(rect2.left - f, rect2.top - f2, rect2.right - f, rect2.bottom - f2, (int) (alpha2 * f3), 31);
                paint.setAlpha(xw7.d4);
                while (i <= i3) {
                    canvas.drawPath((Path) arrayList.get(i), paint);
                    i++;
                }
                paint.setAlpha(alpha2);
                canvas.restore();
                canvas.restore();
                return;
            }
            int Y12 = bm.Y1(f4, bm.M(4.0f), 0);
            if (this.h != Y12) {
                this.h = Y12;
                paint.setPathEffect(new CornerPathEffect(Y12));
            }
            xz2Var2.rewind();
            int i22 = yd2Var.i2(-this.c);
            RectF rectF2 = bm.P;
            rectF2.set(yd2Var.getBackgroundDrawableLeft(), yd2Var.a2(i22), yd2Var.getBackgroundDrawableRight(), yd2Var.Z1(i22));
            bm.b2(rect2, rectF2, f4, rectF2);
            xz2Var2.addRect(rectF2, Path.Direction.CW);
            xz2Var2.a();
        }
        xz2Var = xz2Var2;
        int alpha3 = paint.getAlpha();
        paint.setAlpha((int) (alpha3 * f3));
        canvas.drawPath(xz2Var, paint);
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
            lc9 lc9Var = (lc9) arrayList.get(i);
            if (i == 0 || ((lc9) arrayList.get(i - 1)).i != lc9Var.i) {
                lc9Var.e = true;
                lc9Var.c -= bm.M(0.66f);
            }
            if (i == arrayList.size() - 1 || ((lc9) arrayList.get(i + 1)).i != lc9Var.i) {
                lc9Var.f = true;
                lc9Var.d += bm.M(0.66f);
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

    public mc9(yd2 yd2Var, int i, byte[] bArr) {
        Paint paint = new Paint(1);
        this.i = paint;
        this.j = new xz2();
        this.l = new ArrayList();
        this.m = new ArrayList();
        this.t = 1;
        this.u = new ArrayList();
        this.a = yd2Var;
        this.k = new gn(0.0f, new hd2(yd2Var, (byte) 13), 350L, 420L, a73.h);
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

    public mc9(yd2 yd2Var, int i, int i2) {
        Paint paint = new Paint(1);
        this.i = paint;
        this.j = new xz2();
        this.l = new ArrayList();
        this.m = new ArrayList();
        this.t = 1;
        this.u = new ArrayList();
        this.a = yd2Var;
        this.k = new gn(0.0f, new hd2(yd2Var, (byte) 12), 350L, 420L, a73.h);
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

    public mc9(final View view, final ViewParent viewParent, int i, aw9 aw9Var, int i2, int i3) {
        final byte b = 1;
        Paint paint = new Paint(1);
        this.i = paint;
        this.j = new xz2();
        this.l = new ArrayList();
        this.m = new ArrayList();
        this.t = 1;
        this.u = new ArrayList();
        this.a = null;
        this.k = new gn(0.0f, new Runnable() { // from class: kc9
            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                Object obj = viewParent;
                View view2 = view;
                switch (b2) {
                    case 0:
                        int i5 = mc9.v;
                        if (view2 != null) {
                            view2.invalidate();
                        }
                        if (obj instanceof View) {
                            ((View) obj).invalidate();
                            break;
                        }
                        break;
                    default:
                        int i6 = mc9.v;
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
        }, 350L, 420L, a73.h);
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = false;
        this.f = false;
        if (aw9Var == null) {
            return;
        }
        ArrayList arrayList = aw9Var.n;
        int M = bm.M(4.0f);
        this.h = M;
        paint.setPathEffect(new CornerPathEffect(M));
        this.p = -3.4028235E38f;
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            azb azbVar = (azb) arrayList.get(i4);
            Layout a = azbVar == null ? null : azbVar.a();
            if (a != null && a.getText() != null) {
                int intValue = ((Integer) aw9Var.o.get(i4)).intValue();
                int length = a.getText().length();
                int j = Utilities.j(i2 - intValue, length, 0);
                int j2 = Utilities.j(i3 - intValue, length, 0);
                if (j < j2) {
                    this.n = azbVar.getX();
                    this.o = azbVar.getY();
                    this.s = azbVar;
                    this.q = null;
                    int size = this.l.size();
                    if (bm.N1(a.getText())) {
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

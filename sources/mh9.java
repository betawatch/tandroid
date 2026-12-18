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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public class mh9 extends Path {
    public static final /* synthetic */ int v = 0;
    public final bf2 a;
    public final int b;
    public final int c;
    public final int d;
    public final boolean e;
    public final boolean f;
    public final byte[] g;
    public int h;
    public final Paint i;
    public final f13 j;
    public final hn k;
    public final ArrayList l;
    public final ArrayList m;
    public final float n;
    public final float o;
    public final float p;
    public lh9 q;
    public final int r;
    public final u4c s;
    public final int t;
    public final ArrayList u;

    public mh9(final View view, final ViewParent viewParent, int i, ArrayList<rg7> arrayList, int i2, int i3, float f) {
        int i4;
        Paint paint = new Paint(1);
        this.i = paint;
        this.j = new f13();
        this.l = new ArrayList();
        this.m = new ArrayList();
        this.t = 1;
        this.u = new ArrayList();
        this.a = null;
        final byte b = 0;
        this.k = new hn(0.0f, new Runnable() { // from class: kh9
            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                Object obj = viewParent;
                View view2 = view;
                switch (b2) {
                    case 0:
                        int i5 = mh9.v;
                        if (view2 != null) {
                            view2.invalidate();
                        }
                        if (obj instanceof View) {
                            ((View) obj).invalidate();
                            break;
                        }
                        break;
                    default:
                        int i6 = mh9.v;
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
        }, 350L, 420L, i83.h);
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = false;
        this.f = false;
        if (arrayList == null) {
            return;
        }
        int M = cm.M(4.0f);
        this.h = M;
        paint.setPathEffect(new CornerPathEffect(M));
        boolean z = false;
        for (int i5 = 0; i5 < arrayList.size(); i5++) {
            rg7 rg7Var = arrayList.get(i5);
            if (rg7Var != null && i2 <= rg7Var.r && i3 >= (i4 = rg7Var.n)) {
                int max = Math.max(0, i2 - i4);
                int i6 = rg7Var.n;
                int min = Math.min(i3 - i6, rg7Var.r - i6);
                float f2 = -f;
                this.n = f2;
                if (rg7Var.L && !rg7Var.M) {
                    this.n = f2 + (rg7Var.Y ? cm.M(14.0f) : cm.M(10.0f));
                }
                this.o = rg7Var.q(arrayList) + rg7Var.f;
                this.p = rg7Var.M ? cm.M(10.0f) : 0.0f;
                z = z || cm.M1(rg7Var.e.getText());
                StaticLayout staticLayout = rg7Var.e;
                if (z) {
                    staticLayout.getSelectionPath(max, min, this);
                } else {
                    e(staticLayout, max, min);
                }
                if (rg7Var.N && rg7Var.h()) {
                    this.m.add(Integer.valueOf(rg7Var.c));
                }
            }
        }
        d();
    }

    public static void b(f13 f13Var, lh9 lh9Var, float f, float f2, Rect rect, float f3) {
        float x = lh9Var.j != null ? r0.getX() - lh9Var.k : 0.0f;
        float y = lh9Var.j != null ? r2.getY() - lh9Var.l : 0.0f;
        f13Var.addRect(cm.U1(rect.left - f, lh9Var.a + x, f3), cm.U1(lh9Var.e ? rect.top - f2 : lh9Var.g + y, lh9Var.c + y, f3), cm.U1(rect.right - f, lh9Var.b + x, f3), cm.U1(lh9Var.f ? rect.bottom - f2 : lh9Var.h + y, lh9Var.d + y, f3), Path.Direction.CW);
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
        lh9 lh9Var = new lh9();
        lh9Var.a = f7 - cm.M(3.0f);
        lh9Var.b = f10 + cm.M(3.0f);
        lh9Var.c = f9;
        lh9Var.d = f4 + f8;
        lh9Var.i = this.r;
        u4c u4cVar = this.s;
        lh9Var.j = u4cVar;
        if (u4cVar != null) {
            lh9Var.k = u4cVar.getX();
            lh9Var.l = u4cVar.getY();
        }
        lh9 lh9Var2 = this.q;
        if (lh9Var2 != null) {
            float f11 = lh9Var2.d;
            lh9Var2.h = (f11 + f9) / 2.0f;
            lh9Var.g = (f11 + f9) / 2.0f;
        }
        this.l.add(lh9Var);
        this.q = lh9Var;
    }

    @Override // android.graphics.Path
    public final void addRect(float f, float f2, float f3, float f4, Path.Direction direction) {
        a(f, f2, f3, f4);
    }

    public final void c(Canvas canvas, float f, float f2, Rect rect, float f3) {
        f13 f13Var;
        ArrayList arrayList;
        Rect rect2 = rect;
        int i = 0;
        float e = this.k.e(false, 1.0f);
        canvas.save();
        boolean z = this.f;
        f13 f13Var2 = this.j;
        bf2 bf2Var = this.a;
        Paint paint = this.i;
        if (z) {
            int X1 = cm.X1(e, cm.M(4.0f), 0);
            if (this.h != X1) {
                this.h = X1;
                paint.setPathEffect(new CornerPathEffect(X1));
            }
            f13Var2.rewind();
            int Y1 = bf2Var.Y1(this.g);
            RectF rectF = cm.P;
            rectF.set(bf2Var.getBackgroundDrawableLeft(), bf2Var.X1(Y1), bf2Var.getBackgroundDrawableRight(), bf2Var.W1(Y1));
            cm.a2(rect2, rectF, e, rectF);
            f13Var2.addRect(rectF, Path.Direction.CW);
            f13Var2.a();
        } else {
            if (!this.e) {
                int i2 = this.t;
                ArrayList arrayList2 = this.l;
                if (i2 <= 1) {
                    canvas.translate(f, f2);
                    f13Var2.rewind();
                    while (i < arrayList2.size()) {
                        f13 f13Var3 = f13Var2;
                        b(f13Var3, (lh9) arrayList2.get(i), f, f2, rect2, e);
                        i++;
                        rect2 = rect;
                        f13Var2 = f13Var3;
                    }
                    f13Var = f13Var2;
                    f13Var.a();
                    int alpha = paint.getAlpha();
                    paint.setAlpha((int) (alpha * f3));
                    canvas.drawPath(f13Var, paint);
                    paint.setAlpha(alpha);
                    canvas.restore();
                }
                canvas.translate(f, f2);
                f13 f13Var4 = null;
                int i3 = -1;
                int i4 = 0;
                while (true) {
                    int size = arrayList2.size();
                    arrayList = this.u;
                    if (i4 >= size) {
                        break;
                    }
                    lh9 lh9Var = (lh9) arrayList2.get(i4);
                    if (f13Var4 != null) {
                        if (lh9Var.e) {
                            f13Var4.a();
                        }
                        f13 f13Var5 = f13Var4;
                        float f4 = e;
                        Rect rect3 = rect2;
                        b(f13Var5, lh9Var, f, f2, rect3, f4);
                        f13Var4 = f13Var5;
                        rect2 = rect3;
                        e = f4;
                        i4++;
                    }
                    i3++;
                    if (i3 >= arrayList.size()) {
                        arrayList.add(new f13());
                    }
                    f13Var4 = (f13) arrayList.get(i3);
                    f13Var4.rewind();
                    f13 f13Var52 = f13Var4;
                    float f42 = e;
                    Rect rect32 = rect2;
                    b(f13Var52, lh9Var, f, f2, rect32, f42);
                    f13Var4 = f13Var52;
                    rect2 = rect32;
                    e = f42;
                    i4++;
                }
                if (f13Var4 != null) {
                    f13Var4.a();
                }
                int alpha2 = paint.getAlpha();
                canvas.saveLayerAlpha(rect2.left - f, rect2.top - f2, rect2.right - f, rect2.bottom - f2, (int) (alpha2 * f3), 31);
                paint.setAlpha(v18.d4);
                while (i <= i3) {
                    canvas.drawPath((Path) arrayList.get(i), paint);
                    i++;
                }
                paint.setAlpha(alpha2);
                canvas.restore();
                canvas.restore();
                return;
            }
            int X12 = cm.X1(e, cm.M(4.0f), 0);
            if (this.h != X12) {
                this.h = X12;
                paint.setPathEffect(new CornerPathEffect(X12));
            }
            f13Var2.rewind();
            int f22 = bf2Var.f2(-this.c);
            RectF rectF2 = cm.P;
            rectF2.set(bf2Var.getBackgroundDrawableLeft(), bf2Var.X1(f22), bf2Var.getBackgroundDrawableRight(), bf2Var.W1(f22));
            cm.a2(rect2, rectF2, e, rectF2);
            f13Var2.addRect(rectF2, Path.Direction.CW);
            f13Var2.a();
        }
        f13Var = f13Var2;
        int alpha3 = paint.getAlpha();
        paint.setAlpha((int) (alpha3 * f3));
        canvas.drawPath(f13Var, paint);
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
            lh9 lh9Var = (lh9) arrayList.get(i);
            if (i == 0 || ((lh9) arrayList.get(i - 1)).i != lh9Var.i) {
                lh9Var.e = true;
                lh9Var.c -= cm.M(0.66f);
            }
            if (i == arrayList.size() - 1 || ((lh9) arrayList.get(i + 1)).i != lh9Var.i) {
                lh9Var.f = true;
                lh9Var.d += cm.M(0.66f);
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

    public mh9(bf2 bf2Var, int i, byte[] bArr) {
        Paint paint = new Paint(1);
        this.i = paint;
        this.j = new f13();
        this.l = new ArrayList();
        this.m = new ArrayList();
        this.t = 1;
        this.u = new ArrayList();
        this.a = bf2Var;
        this.k = new hn(0.0f, new le2(bf2Var, (byte) 14), 350L, 420L, i83.h);
        this.b = i;
        this.g = bArr;
        this.c = 0;
        this.d = 0;
        this.e = false;
        this.f = true;
        int M = cm.M(4.0f);
        this.h = M;
        paint.setPathEffect(new CornerPathEffect(M));
    }

    public mh9(bf2 bf2Var, int i, int i2) {
        Paint paint = new Paint(1);
        this.i = paint;
        this.j = new f13();
        this.l = new ArrayList();
        this.m = new ArrayList();
        this.t = 1;
        this.u = new ArrayList();
        this.a = bf2Var;
        this.k = new hn(0.0f, new le2(bf2Var, (byte) 13), 350L, 420L, i83.h);
        this.b = i;
        int i3 = -i2;
        this.c = i3;
        this.d = i3;
        this.e = true;
        this.f = false;
        int M = cm.M(4.0f);
        this.h = M;
        paint.setPathEffect(new CornerPathEffect(M));
    }

    public mh9(final View view, final ViewParent viewParent, int i, d1a d1aVar, int i2, int i3) {
        final byte b = 1;
        Paint paint = new Paint(1);
        this.i = paint;
        this.j = new f13();
        this.l = new ArrayList();
        this.m = new ArrayList();
        this.t = 1;
        this.u = new ArrayList();
        this.a = null;
        this.k = new hn(0.0f, new Runnable() { // from class: kh9
            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                Object obj = viewParent;
                View view2 = view;
                switch (b2) {
                    case 0:
                        int i5 = mh9.v;
                        if (view2 != null) {
                            view2.invalidate();
                        }
                        if (obj instanceof View) {
                            ((View) obj).invalidate();
                            break;
                        }
                        break;
                    default:
                        int i6 = mh9.v;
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
        }, 350L, 420L, i83.h);
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = false;
        this.f = false;
        if (d1aVar == null) {
            return;
        }
        ArrayList arrayList = d1aVar.n;
        int M = cm.M(4.0f);
        this.h = M;
        paint.setPathEffect(new CornerPathEffect(M));
        this.p = -3.4028235E38f;
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            u4c u4cVar = (u4c) arrayList.get(i4);
            Layout a = u4cVar == null ? null : u4cVar.a();
            if (a != null && a.getText() != null) {
                int intValue = ((Integer) d1aVar.o.get(i4)).intValue();
                int length = a.getText().length();
                int j = Utilities.j(i2 - intValue, length, 0);
                int j2 = Utilities.j(i3 - intValue, length, 0);
                if (j < j2) {
                    this.n = u4cVar.getX();
                    this.o = u4cVar.getY();
                    this.s = u4cVar;
                    this.q = null;
                    int size = this.l.size();
                    if (cm.M1(a.getText())) {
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

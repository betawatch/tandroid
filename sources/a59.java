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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public class a59 extends Path {
    public static final /* synthetic */ int v = 0;
    public final fc2 a;
    public final int b;
    public final int c;
    public final int d;
    public final boolean e;
    public final boolean f;
    public final byte[] g;
    public int h;
    public final Paint i;
    public final ux2 j;
    public final mm k;
    public final ArrayList l;
    public final ArrayList m;
    public final float n;
    public final float o;
    public final float p;
    public z49 q;
    public final int r;
    public final iqb s;
    public final int t;
    public final ArrayList u;

    public a59(final View view, final ViewParent viewParent, int i, ArrayList<x67> arrayList, int i2, int i3, float f) {
        int i4;
        Paint paint = new Paint(1);
        this.i = paint;
        this.j = new ux2();
        this.l = new ArrayList();
        this.m = new ArrayList();
        this.t = 1;
        this.u = new ArrayList();
        this.a = null;
        final byte b = 0;
        this.k = new mm(0.0f, new Runnable() { // from class: y49
            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                Object obj = viewParent;
                View view2 = view;
                switch (b2) {
                    case 0:
                        int i5 = a59.v;
                        if (view2 != null) {
                            view2.invalidate();
                        }
                        if (obj instanceof View) {
                            ((View) obj).invalidate();
                            break;
                        }
                        break;
                    default:
                        int i6 = a59.v;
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
        }, 350L, 420L, v43.h);
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = false;
        this.f = false;
        if (arrayList == null) {
            return;
        }
        int M = hl.M(4.0f);
        this.h = M;
        paint.setPathEffect(new CornerPathEffect(M));
        boolean z = false;
        for (int i5 = 0; i5 < arrayList.size(); i5++) {
            x67 x67Var = arrayList.get(i5);
            if (x67Var != null && i2 <= x67Var.r && i3 >= (i4 = x67Var.n)) {
                int max = Math.max(0, i2 - i4);
                int i6 = x67Var.n;
                int min = Math.min(i3 - i6, x67Var.r - i6);
                float f2 = -f;
                this.n = f2;
                if (x67Var.I && !x67Var.J) {
                    this.n = f2 + (x67Var.V ? hl.M(14.0f) : hl.M(10.0f));
                }
                this.o = x67Var.q(arrayList) + x67Var.f;
                this.p = x67Var.J ? hl.M(10.0f) : 0.0f;
                z = z || hl.K1(x67Var.e.getText());
                StaticLayout staticLayout = x67Var.e;
                if (z) {
                    staticLayout.getSelectionPath(max, min, this);
                } else {
                    e(staticLayout, max, min);
                }
                if (x67Var.K && x67Var.h()) {
                    this.m.add(Integer.valueOf(x67Var.c));
                }
            }
        }
        d();
    }

    public static void b(ux2 ux2Var, z49 z49Var, float f, float f2, Rect rect, float f3) {
        float x = z49Var.j != null ? r0.getX() - z49Var.k : 0.0f;
        float y = z49Var.j != null ? r2.getY() - z49Var.l : 0.0f;
        ux2Var.addRect(hl.S1(rect.left - f, z49Var.a + x, f3), hl.S1(z49Var.e ? rect.top - f2 : z49Var.g + y, z49Var.c + y, f3), hl.S1(rect.right - f, z49Var.b + x, f3), hl.S1(z49Var.f ? rect.bottom - f2 : z49Var.h + y, z49Var.d + y, f3), Path.Direction.CW);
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
        z49 z49Var = new z49();
        z49Var.a = f7 - hl.M(3.0f);
        z49Var.b = f10 + hl.M(3.0f);
        z49Var.c = f9;
        z49Var.d = f4 + f8;
        z49Var.i = this.r;
        iqb iqbVar = this.s;
        z49Var.j = iqbVar;
        if (iqbVar != null) {
            z49Var.k = iqbVar.getX();
            z49Var.l = iqbVar.getY();
        }
        z49 z49Var2 = this.q;
        if (z49Var2 != null) {
            float f11 = z49Var2.d;
            z49Var2.h = (f11 + f9) / 2.0f;
            z49Var.g = (f11 + f9) / 2.0f;
        }
        this.l.add(z49Var);
        this.q = z49Var;
    }

    @Override // android.graphics.Path
    public final void addRect(float f, float f2, float f3, float f4, Path.Direction direction) {
        a(f, f2, f3, f4);
    }

    public final void c(Canvas canvas, float f, float f2, Rect rect, float f3) {
        ux2 ux2Var;
        ArrayList arrayList;
        Rect rect2 = rect;
        int i = 0;
        float e = this.k.e(false, 1.0f);
        canvas.save();
        boolean z = this.f;
        ux2 ux2Var2 = this.j;
        fc2 fc2Var = this.a;
        Paint paint = this.i;
        if (z) {
            int V1 = hl.V1(e, hl.M(4.0f), 0);
            if (this.h != V1) {
                this.h = V1;
                paint.setPathEffect(new CornerPathEffect(V1));
            }
            ux2Var2.rewind();
            int Y1 = fc2Var.Y1(this.g);
            RectF rectF = hl.P;
            rectF.set(fc2Var.getBackgroundDrawableLeft(), fc2Var.X1(Y1), fc2Var.getBackgroundDrawableRight(), fc2Var.W1(Y1));
            hl.Y1(rect2, rectF, e, rectF);
            ux2Var2.addRect(rectF, Path.Direction.CW);
            ux2Var2.a();
        } else {
            if (!this.e) {
                int i2 = this.t;
                ArrayList arrayList2 = this.l;
                if (i2 <= 1) {
                    canvas.translate(f, f2);
                    ux2Var2.rewind();
                    while (i < arrayList2.size()) {
                        ux2 ux2Var3 = ux2Var2;
                        b(ux2Var3, (z49) arrayList2.get(i), f, f2, rect2, e);
                        i++;
                        rect2 = rect;
                        ux2Var2 = ux2Var3;
                    }
                    ux2Var = ux2Var2;
                    ux2Var.a();
                    int alpha = paint.getAlpha();
                    paint.setAlpha((int) (alpha * f3));
                    canvas.drawPath(ux2Var, paint);
                    paint.setAlpha(alpha);
                    canvas.restore();
                }
                canvas.translate(f, f2);
                ux2 ux2Var4 = null;
                int i3 = -1;
                int i4 = 0;
                while (true) {
                    int size = arrayList2.size();
                    arrayList = this.u;
                    if (i4 >= size) {
                        break;
                    }
                    z49 z49Var = (z49) arrayList2.get(i4);
                    if (ux2Var4 != null) {
                        if (z49Var.e) {
                            ux2Var4.a();
                        }
                        ux2 ux2Var5 = ux2Var4;
                        float f4 = e;
                        Rect rect3 = rect2;
                        b(ux2Var5, z49Var, f, f2, rect3, f4);
                        ux2Var4 = ux2Var5;
                        rect2 = rect3;
                        e = f4;
                        i4++;
                    }
                    i3++;
                    if (i3 >= arrayList.size()) {
                        arrayList.add(new ux2());
                    }
                    ux2Var4 = (ux2) arrayList.get(i3);
                    ux2Var4.rewind();
                    ux2 ux2Var52 = ux2Var4;
                    float f42 = e;
                    Rect rect32 = rect2;
                    b(ux2Var52, z49Var, f, f2, rect32, f42);
                    ux2Var4 = ux2Var52;
                    rect2 = rect32;
                    e = f42;
                    i4++;
                }
                if (ux2Var4 != null) {
                    ux2Var4.a();
                }
                int alpha2 = paint.getAlpha();
                canvas.saveLayerAlpha(rect2.left - f, rect2.top - f2, rect2.right - f, rect2.bottom - f2, (int) (alpha2 * f3), 31);
                paint.setAlpha(lq7.d4);
                while (i <= i3) {
                    canvas.drawPath((Path) arrayList.get(i), paint);
                    i++;
                }
                paint.setAlpha(alpha2);
                canvas.restore();
                canvas.restore();
                return;
            }
            int V12 = hl.V1(e, hl.M(4.0f), 0);
            if (this.h != V12) {
                this.h = V12;
                paint.setPathEffect(new CornerPathEffect(V12));
            }
            ux2Var2.rewind();
            int e2 = fc2Var.e2(-this.c);
            RectF rectF2 = hl.P;
            rectF2.set(fc2Var.getBackgroundDrawableLeft(), fc2Var.X1(e2), fc2Var.getBackgroundDrawableRight(), fc2Var.W1(e2));
            hl.Y1(rect2, rectF2, e, rectF2);
            ux2Var2.addRect(rectF2, Path.Direction.CW);
            ux2Var2.a();
        }
        ux2Var = ux2Var2;
        int alpha3 = paint.getAlpha();
        paint.setAlpha((int) (alpha3 * f3));
        canvas.drawPath(ux2Var, paint);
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
            z49 z49Var = (z49) arrayList.get(i);
            if (i == 0 || ((z49) arrayList.get(i - 1)).i != z49Var.i) {
                z49Var.e = true;
                z49Var.c -= hl.M(0.66f);
            }
            if (i == arrayList.size() - 1 || ((z49) arrayList.get(i + 1)).i != z49Var.i) {
                z49Var.f = true;
                z49Var.d += hl.M(0.66f);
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

    public a59(fc2 fc2Var, int i, byte[] bArr) {
        Paint paint = new Paint(1);
        this.i = paint;
        this.j = new ux2();
        this.l = new ArrayList();
        this.m = new ArrayList();
        this.t = 1;
        this.u = new ArrayList();
        this.a = fc2Var;
        this.k = new mm(0.0f, new qb2(fc2Var, (byte) 13), 350L, 420L, v43.h);
        this.b = i;
        this.g = bArr;
        this.c = 0;
        this.d = 0;
        this.e = false;
        this.f = true;
        int M = hl.M(4.0f);
        this.h = M;
        paint.setPathEffect(new CornerPathEffect(M));
    }

    public a59(fc2 fc2Var, int i, int i2) {
        Paint paint = new Paint(1);
        this.i = paint;
        this.j = new ux2();
        this.l = new ArrayList();
        this.m = new ArrayList();
        this.t = 1;
        this.u = new ArrayList();
        this.a = fc2Var;
        this.k = new mm(0.0f, new qb2(fc2Var, (byte) 12), 350L, 420L, v43.h);
        this.b = i;
        int i3 = -i2;
        this.c = i3;
        this.d = i3;
        this.e = true;
        this.f = false;
        int M = hl.M(4.0f);
        this.h = M;
        paint.setPathEffect(new CornerPathEffect(M));
    }

    public a59(final View view, final ViewParent viewParent, int i, wo9 wo9Var, int i2, int i3) {
        final byte b = 1;
        Paint paint = new Paint(1);
        this.i = paint;
        this.j = new ux2();
        this.l = new ArrayList();
        this.m = new ArrayList();
        this.t = 1;
        this.u = new ArrayList();
        this.a = null;
        this.k = new mm(0.0f, new Runnable() { // from class: y49
            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                Object obj = viewParent;
                View view2 = view;
                switch (b2) {
                    case 0:
                        int i5 = a59.v;
                        if (view2 != null) {
                            view2.invalidate();
                        }
                        if (obj instanceof View) {
                            ((View) obj).invalidate();
                            break;
                        }
                        break;
                    default:
                        int i6 = a59.v;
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
        }, 350L, 420L, v43.h);
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = false;
        this.f = false;
        if (wo9Var == null) {
            return;
        }
        ArrayList arrayList = wo9Var.n;
        int M = hl.M(4.0f);
        this.h = M;
        paint.setPathEffect(new CornerPathEffect(M));
        this.p = -3.4028235E38f;
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            iqb iqbVar = (iqb) arrayList.get(i4);
            Layout a = iqbVar == null ? null : iqbVar.a();
            if (a != null && a.getText() != null) {
                int intValue = ((Integer) wo9Var.o.get(i4)).intValue();
                int length = a.getText().length();
                int j = Utilities.j(i2 - intValue, length, 0);
                int j2 = Utilities.j(i3 - intValue, length, 0);
                if (j < j2) {
                    this.n = iqbVar.getX();
                    this.o = iqbVar.getY();
                    this.s = iqbVar;
                    this.q = null;
                    int size = this.l.size();
                    if (hl.K1(a.getText())) {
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

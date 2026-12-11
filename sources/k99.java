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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public class k99 extends Path {
    public static final /* synthetic */ int v = 0;
    public final td2 a;
    public final int b;
    public final int c;
    public final int d;
    public final boolean e;
    public final boolean f;
    public final byte[] g;
    public int h;
    public final Paint i;
    public final nz2 j;
    public final fn k;
    public final ArrayList l;
    public final ArrayList m;
    public final float n;
    public final float o;
    public final float p;
    public j99 q;
    public final int r;
    public final vub s;
    public final int t;
    public final ArrayList u;

    public k99(final View view, final ViewParent viewParent, int i, ArrayList<z97> arrayList, int i2, int i3, float f) {
        int i4;
        Paint paint = new Paint(1);
        this.i = paint;
        this.j = new nz2();
        this.l = new ArrayList();
        this.m = new ArrayList();
        this.t = 1;
        this.u = new ArrayList();
        this.a = null;
        final byte b = 0;
        this.k = new fn(0.0f, new Runnable() { // from class: i99
            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                Object obj = viewParent;
                View view2 = view;
                switch (b2) {
                    case 0:
                        int i5 = k99.v;
                        if (view2 != null) {
                            view2.invalidate();
                        }
                        if (obj instanceof View) {
                            ((View) obj).invalidate();
                            break;
                        }
                        break;
                    default:
                        int i6 = k99.v;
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
        }, 350L, 420L, r63.h);
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = false;
        this.f = false;
        if (arrayList == null) {
            return;
        }
        int M = am.M(4.0f);
        this.h = M;
        paint.setPathEffect(new CornerPathEffect(M));
        boolean z = false;
        for (int i5 = 0; i5 < arrayList.size(); i5++) {
            z97 z97Var = arrayList.get(i5);
            if (z97Var != null && i2 <= z97Var.r && i3 >= (i4 = z97Var.n)) {
                int max = Math.max(0, i2 - i4);
                int i6 = z97Var.n;
                int min = Math.min(i3 - i6, z97Var.r - i6);
                float f2 = -f;
                this.n = f2;
                if (z97Var.I && !z97Var.J) {
                    this.n = f2 + (z97Var.V ? am.M(14.0f) : am.M(10.0f));
                }
                this.o = z97Var.q(arrayList) + z97Var.f;
                this.p = z97Var.J ? am.M(10.0f) : 0.0f;
                z = z || am.M1(z97Var.e.getText());
                StaticLayout staticLayout = z97Var.e;
                if (z) {
                    staticLayout.getSelectionPath(max, min, this);
                } else {
                    e(staticLayout, max, min);
                }
                if (z97Var.K && z97Var.h()) {
                    this.m.add(Integer.valueOf(z97Var.c));
                }
            }
        }
        d();
    }

    public static void b(nz2 nz2Var, j99 j99Var, float f, float f2, Rect rect, float f3) {
        float x = j99Var.j != null ? r0.getX() - j99Var.k : 0.0f;
        float y = j99Var.j != null ? r2.getY() - j99Var.l : 0.0f;
        nz2Var.addRect(am.U1(rect.left - f, j99Var.a + x, f3), am.U1(j99Var.e ? rect.top - f2 : j99Var.g + y, j99Var.c + y, f3), am.U1(rect.right - f, j99Var.b + x, f3), am.U1(j99Var.f ? rect.bottom - f2 : j99Var.h + y, j99Var.d + y, f3), Path.Direction.CW);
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
        j99 j99Var = new j99();
        j99Var.a = f7 - am.M(3.0f);
        j99Var.b = f10 + am.M(3.0f);
        j99Var.c = f9;
        j99Var.d = f4 + f8;
        j99Var.i = this.r;
        vub vubVar = this.s;
        j99Var.j = vubVar;
        if (vubVar != null) {
            j99Var.k = vubVar.getX();
            j99Var.l = vubVar.getY();
        }
        j99 j99Var2 = this.q;
        if (j99Var2 != null) {
            float f11 = j99Var2.d;
            j99Var2.h = (f11 + f9) / 2.0f;
            j99Var.g = (f11 + f9) / 2.0f;
        }
        this.l.add(j99Var);
        this.q = j99Var;
    }

    @Override // android.graphics.Path
    public final void addRect(float f, float f2, float f3, float f4, Path.Direction direction) {
        a(f, f2, f3, f4);
    }

    public final void c(Canvas canvas, float f, float f2, Rect rect, float f3) {
        nz2 nz2Var;
        ArrayList arrayList;
        Rect rect2 = rect;
        int i = 0;
        float e = this.k.e(false, 1.0f);
        canvas.save();
        boolean z = this.f;
        nz2 nz2Var2 = this.j;
        td2 td2Var = this.a;
        Paint paint = this.i;
        if (z) {
            int X1 = am.X1(e, am.M(4.0f), 0);
            if (this.h != X1) {
                this.h = X1;
                paint.setPathEffect(new CornerPathEffect(X1));
            }
            nz2Var2.rewind();
            int a2 = td2Var.a2(this.g);
            RectF rectF = am.P;
            rectF.set(td2Var.getBackgroundDrawableLeft(), td2Var.Z1(a2), td2Var.getBackgroundDrawableRight(), td2Var.Y1(a2));
            am.a2(rect2, rectF, e, rectF);
            nz2Var2.addRect(rectF, Path.Direction.CW);
            nz2Var2.a();
        } else {
            if (!this.e) {
                int i2 = this.t;
                ArrayList arrayList2 = this.l;
                if (i2 <= 1) {
                    canvas.translate(f, f2);
                    nz2Var2.rewind();
                    while (i < arrayList2.size()) {
                        nz2 nz2Var3 = nz2Var2;
                        b(nz2Var3, (j99) arrayList2.get(i), f, f2, rect2, e);
                        i++;
                        rect2 = rect;
                        nz2Var2 = nz2Var3;
                    }
                    nz2Var = nz2Var2;
                    nz2Var.a();
                    int alpha = paint.getAlpha();
                    paint.setAlpha((int) (alpha * f3));
                    canvas.drawPath(nz2Var, paint);
                    paint.setAlpha(alpha);
                    canvas.restore();
                }
                canvas.translate(f, f2);
                nz2 nz2Var4 = null;
                int i3 = -1;
                int i4 = 0;
                while (true) {
                    int size = arrayList2.size();
                    arrayList = this.u;
                    if (i4 >= size) {
                        break;
                    }
                    j99 j99Var = (j99) arrayList2.get(i4);
                    if (nz2Var4 != null) {
                        if (j99Var.e) {
                            nz2Var4.a();
                        }
                        nz2 nz2Var5 = nz2Var4;
                        float f4 = e;
                        Rect rect3 = rect2;
                        b(nz2Var5, j99Var, f, f2, rect3, f4);
                        nz2Var4 = nz2Var5;
                        rect2 = rect3;
                        e = f4;
                        i4++;
                    }
                    i3++;
                    if (i3 >= arrayList.size()) {
                        arrayList.add(new nz2());
                    }
                    nz2Var4 = (nz2) arrayList.get(i3);
                    nz2Var4.rewind();
                    nz2 nz2Var52 = nz2Var4;
                    float f42 = e;
                    Rect rect32 = rect2;
                    b(nz2Var52, j99Var, f, f2, rect32, f42);
                    nz2Var4 = nz2Var52;
                    rect2 = rect32;
                    e = f42;
                    i4++;
                }
                if (nz2Var4 != null) {
                    nz2Var4.a();
                }
                int alpha2 = paint.getAlpha();
                canvas.saveLayerAlpha(rect2.left - f, rect2.top - f2, rect2.right - f, rect2.bottom - f2, (int) (alpha2 * f3), 31);
                paint.setAlpha(ru7.d4);
                while (i <= i3) {
                    canvas.drawPath((Path) arrayList.get(i), paint);
                    i++;
                }
                paint.setAlpha(alpha2);
                canvas.restore();
                canvas.restore();
                return;
            }
            int X12 = am.X1(e, am.M(4.0f), 0);
            if (this.h != X12) {
                this.h = X12;
                paint.setPathEffect(new CornerPathEffect(X12));
            }
            nz2Var2.rewind();
            int g2 = td2Var.g2(-this.c);
            RectF rectF2 = am.P;
            rectF2.set(td2Var.getBackgroundDrawableLeft(), td2Var.Z1(g2), td2Var.getBackgroundDrawableRight(), td2Var.Y1(g2));
            am.a2(rect2, rectF2, e, rectF2);
            nz2Var2.addRect(rectF2, Path.Direction.CW);
            nz2Var2.a();
        }
        nz2Var = nz2Var2;
        int alpha3 = paint.getAlpha();
        paint.setAlpha((int) (alpha3 * f3));
        canvas.drawPath(nz2Var, paint);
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
            j99 j99Var = (j99) arrayList.get(i);
            if (i == 0 || ((j99) arrayList.get(i - 1)).i != j99Var.i) {
                j99Var.e = true;
                j99Var.c -= am.M(0.66f);
            }
            if (i == arrayList.size() - 1 || ((j99) arrayList.get(i + 1)).i != j99Var.i) {
                j99Var.f = true;
                j99Var.d += am.M(0.66f);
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

    public k99(td2 td2Var, int i, byte[] bArr) {
        Paint paint = new Paint(1);
        this.i = paint;
        this.j = new nz2();
        this.l = new ArrayList();
        this.m = new ArrayList();
        this.t = 1;
        this.u = new ArrayList();
        this.a = td2Var;
        this.k = new fn(0.0f, new dd2(td2Var, (byte) 13), 350L, 420L, r63.h);
        this.b = i;
        this.g = bArr;
        this.c = 0;
        this.d = 0;
        this.e = false;
        this.f = true;
        int M = am.M(4.0f);
        this.h = M;
        paint.setPathEffect(new CornerPathEffect(M));
    }

    public k99(td2 td2Var, int i, int i2) {
        Paint paint = new Paint(1);
        this.i = paint;
        this.j = new nz2();
        this.l = new ArrayList();
        this.m = new ArrayList();
        this.t = 1;
        this.u = new ArrayList();
        this.a = td2Var;
        this.k = new fn(0.0f, new dd2(td2Var, (byte) 12), 350L, 420L, r63.h);
        this.b = i;
        int i3 = -i2;
        this.c = i3;
        this.d = i3;
        this.e = true;
        this.f = false;
        int M = am.M(4.0f);
        this.h = M;
        paint.setPathEffect(new CornerPathEffect(M));
    }

    public k99(final View view, final ViewParent viewParent, int i, us9 us9Var, int i2, int i3) {
        final byte b = 1;
        Paint paint = new Paint(1);
        this.i = paint;
        this.j = new nz2();
        this.l = new ArrayList();
        this.m = new ArrayList();
        this.t = 1;
        this.u = new ArrayList();
        this.a = null;
        this.k = new fn(0.0f, new Runnable() { // from class: i99
            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                Object obj = viewParent;
                View view2 = view;
                switch (b2) {
                    case 0:
                        int i5 = k99.v;
                        if (view2 != null) {
                            view2.invalidate();
                        }
                        if (obj instanceof View) {
                            ((View) obj).invalidate();
                            break;
                        }
                        break;
                    default:
                        int i6 = k99.v;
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
        }, 350L, 420L, r63.h);
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = false;
        this.f = false;
        if (us9Var == null) {
            return;
        }
        ArrayList arrayList = us9Var.n;
        int M = am.M(4.0f);
        this.h = M;
        paint.setPathEffect(new CornerPathEffect(M));
        this.p = -3.4028235E38f;
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            vub vubVar = (vub) arrayList.get(i4);
            Layout a = vubVar == null ? null : vubVar.a();
            if (a != null && a.getText() != null) {
                int intValue = ((Integer) us9Var.o.get(i4)).intValue();
                int length = a.getText().length();
                int j = Utilities.j(i2 - intValue, length, 0);
                int j2 = Utilities.j(i3 - intValue, length, 0);
                if (j < j2) {
                    this.n = vubVar.getX();
                    this.o = vubVar.getY();
                    this.s = vubVar;
                    this.q = null;
                    int size = this.l.size();
                    if (am.M1(a.getText())) {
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

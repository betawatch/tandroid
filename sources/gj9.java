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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public class gj9 extends Path {
    public static final /* synthetic */ int v = 0;
    public final eg2 a;
    public final int b;
    public final int c;
    public final int d;
    public final boolean e;
    public final boolean f;
    public final byte[] g;
    public int h;
    public final Paint i;
    public final h23 j;
    public final io k;
    public final ArrayList l;
    public final ArrayList m;
    public final float n;
    public final float o;
    public final float p;
    public fj9 q;
    public final int r;
    public final w6c s;
    public final int t;
    public final ArrayList u;

    public gj9(final View view, final ViewParent viewParent, int i, ArrayList<ci7> arrayList, int i2, int i3, float f) {
        int i4;
        Paint paint = new Paint(1);
        this.i = paint;
        this.j = new h23();
        this.l = new ArrayList();
        this.m = new ArrayList();
        this.t = 1;
        this.u = new ArrayList();
        this.a = null;
        final byte b = 0;
        this.k = new io(0.0f, new Runnable() { // from class: ej9
            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                Object obj = viewParent;
                View view2 = view;
                switch (b2) {
                    case 0:
                        int i5 = gj9.v;
                        if (view2 != null) {
                            view2.invalidate();
                        }
                        if (obj instanceof View) {
                            ((View) obj).invalidate();
                            break;
                        }
                        break;
                    default:
                        int i6 = gj9.v;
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
        }, 350L, 420L, m93.h);
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = false;
        this.f = false;
        if (arrayList == null) {
            return;
        }
        int M = cn.M(4.0f);
        this.h = M;
        paint.setPathEffect(new CornerPathEffect(M));
        boolean z = false;
        for (int i5 = 0; i5 < arrayList.size(); i5++) {
            ci7 ci7Var = arrayList.get(i5);
            if (ci7Var != null && i2 <= ci7Var.r && i3 >= (i4 = ci7Var.n)) {
                int max = Math.max(0, i2 - i4);
                int i6 = ci7Var.n;
                int min = Math.min(i3 - i6, ci7Var.r - i6);
                float f2 = -f;
                this.n = f2;
                if (ci7Var.L && !ci7Var.M) {
                    this.n = f2 + (ci7Var.Y ? cn.M(14.0f) : cn.M(10.0f));
                }
                this.o = ci7Var.q(arrayList) + ci7Var.f;
                this.p = ci7Var.M ? cn.M(10.0f) : 0.0f;
                z = z || cn.N1(ci7Var.e.getText());
                StaticLayout staticLayout = ci7Var.e;
                if (z) {
                    staticLayout.getSelectionPath(max, min, this);
                } else {
                    e(staticLayout, max, min);
                }
                if (ci7Var.N && ci7Var.h()) {
                    this.m.add(Integer.valueOf(ci7Var.c));
                }
            }
        }
        d();
    }

    public static void b(h23 h23Var, fj9 fj9Var, float f, float f2, Rect rect, float f3) {
        float x = fj9Var.j != null ? r0.getX() - fj9Var.k : 0.0f;
        float y = fj9Var.j != null ? r2.getY() - fj9Var.l : 0.0f;
        h23Var.addRect(cn.V1(rect.left - f, fj9Var.a + x, f3), cn.V1(fj9Var.e ? rect.top - f2 : fj9Var.g + y, fj9Var.c + y, f3), cn.V1(rect.right - f, fj9Var.b + x, f3), cn.V1(fj9Var.f ? rect.bottom - f2 : fj9Var.h + y, fj9Var.d + y, f3), Path.Direction.CW);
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
        fj9 fj9Var = new fj9();
        fj9Var.a = f7 - cn.M(3.0f);
        fj9Var.b = f10 + cn.M(3.0f);
        fj9Var.c = f9;
        fj9Var.d = f4 + f8;
        fj9Var.i = this.r;
        w6c w6cVar = this.s;
        fj9Var.j = w6cVar;
        if (w6cVar != null) {
            fj9Var.k = w6cVar.getX();
            fj9Var.l = w6cVar.getY();
        }
        fj9 fj9Var2 = this.q;
        if (fj9Var2 != null) {
            float f11 = fj9Var2.d;
            fj9Var2.h = (f11 + f9) / 2.0f;
            fj9Var.g = (f11 + f9) / 2.0f;
        }
        this.l.add(fj9Var);
        this.q = fj9Var;
    }

    @Override // android.graphics.Path
    public final void addRect(float f, float f2, float f3, float f4, Path.Direction direction) {
        a(f, f2, f3, f4);
    }

    public final void c(Canvas canvas, float f, float f2, Rect rect, float f3) {
        h23 h23Var;
        ArrayList arrayList;
        Rect rect2 = rect;
        int i = 0;
        float f4 = this.k.f(false, 1.0f);
        canvas.save();
        boolean z = this.f;
        h23 h23Var2 = this.j;
        eg2 eg2Var = this.a;
        Paint paint = this.i;
        if (z) {
            int Y1 = cn.Y1(f4, cn.M(4.0f), 0);
            if (this.h != Y1) {
                this.h = Y1;
                paint.setPathEffect(new CornerPathEffect(Y1));
            }
            h23Var2.rewind();
            int b2 = eg2Var.b2(this.g);
            RectF rectF = cn.P;
            rectF.set(eg2Var.getBackgroundDrawableLeft(), eg2Var.a2(b2), eg2Var.getBackgroundDrawableRight(), eg2Var.Z1(b2));
            cn.b2(rect2, rectF, f4, rectF);
            h23Var2.addRect(rectF, Path.Direction.CW);
            h23Var2.a();
        } else {
            if (!this.e) {
                int i2 = this.t;
                ArrayList arrayList2 = this.l;
                if (i2 <= 1) {
                    canvas.translate(f, f2);
                    h23Var2.rewind();
                    while (i < arrayList2.size()) {
                        h23 h23Var3 = h23Var2;
                        b(h23Var3, (fj9) arrayList2.get(i), f, f2, rect2, f4);
                        i++;
                        rect2 = rect;
                        h23Var2 = h23Var3;
                    }
                    h23Var = h23Var2;
                    h23Var.a();
                    int alpha = paint.getAlpha();
                    paint.setAlpha((int) (alpha * f3));
                    canvas.drawPath(h23Var, paint);
                    paint.setAlpha(alpha);
                    canvas.restore();
                }
                canvas.translate(f, f2);
                h23 h23Var4 = null;
                int i3 = -1;
                int i4 = 0;
                while (true) {
                    int size = arrayList2.size();
                    arrayList = this.u;
                    if (i4 >= size) {
                        break;
                    }
                    fj9 fj9Var = (fj9) arrayList2.get(i4);
                    if (h23Var4 != null) {
                        if (fj9Var.e) {
                            h23Var4.a();
                        }
                        h23 h23Var5 = h23Var4;
                        float f5 = f4;
                        Rect rect3 = rect2;
                        b(h23Var5, fj9Var, f, f2, rect3, f5);
                        h23Var4 = h23Var5;
                        rect2 = rect3;
                        f4 = f5;
                        i4++;
                    }
                    i3++;
                    if (i3 >= arrayList.size()) {
                        arrayList.add(new h23());
                    }
                    h23Var4 = (h23) arrayList.get(i3);
                    h23Var4.rewind();
                    h23 h23Var52 = h23Var4;
                    float f52 = f4;
                    Rect rect32 = rect2;
                    b(h23Var52, fj9Var, f, f2, rect32, f52);
                    h23Var4 = h23Var52;
                    rect2 = rect32;
                    f4 = f52;
                    i4++;
                }
                if (h23Var4 != null) {
                    h23Var4.a();
                }
                int alpha2 = paint.getAlpha();
                canvas.saveLayerAlpha(rect2.left - f, rect2.top - f2, rect2.right - f, rect2.bottom - f2, (int) (alpha2 * f3), 31);
                paint.setAlpha(j38.d4);
                while (i <= i3) {
                    canvas.drawPath((Path) arrayList.get(i), paint);
                    i++;
                }
                paint.setAlpha(alpha2);
                canvas.restore();
                canvas.restore();
                return;
            }
            int Y12 = cn.Y1(f4, cn.M(4.0f), 0);
            if (this.h != Y12) {
                this.h = Y12;
                paint.setPathEffect(new CornerPathEffect(Y12));
            }
            h23Var2.rewind();
            int i22 = eg2Var.i2(-this.c);
            RectF rectF2 = cn.P;
            rectF2.set(eg2Var.getBackgroundDrawableLeft(), eg2Var.a2(i22), eg2Var.getBackgroundDrawableRight(), eg2Var.Z1(i22));
            cn.b2(rect2, rectF2, f4, rectF2);
            h23Var2.addRect(rectF2, Path.Direction.CW);
            h23Var2.a();
        }
        h23Var = h23Var2;
        int alpha3 = paint.getAlpha();
        paint.setAlpha((int) (alpha3 * f3));
        canvas.drawPath(h23Var, paint);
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
            fj9 fj9Var = (fj9) arrayList.get(i);
            if (i == 0 || ((fj9) arrayList.get(i - 1)).i != fj9Var.i) {
                fj9Var.e = true;
                fj9Var.c -= cn.M(0.66f);
            }
            if (i == arrayList.size() - 1 || ((fj9) arrayList.get(i + 1)).i != fj9Var.i) {
                fj9Var.f = true;
                fj9Var.d += cn.M(0.66f);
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

    public gj9(eg2 eg2Var, int i, byte[] bArr) {
        Paint paint = new Paint(1);
        this.i = paint;
        this.j = new h23();
        this.l = new ArrayList();
        this.m = new ArrayList();
        this.t = 1;
        this.u = new ArrayList();
        this.a = eg2Var;
        this.k = new io(0.0f, new mf2(eg2Var, (byte) 14), 350L, 420L, m93.h);
        this.b = i;
        this.g = bArr;
        this.c = 0;
        this.d = 0;
        this.e = false;
        this.f = true;
        int M = cn.M(4.0f);
        this.h = M;
        paint.setPathEffect(new CornerPathEffect(M));
    }

    public gj9(eg2 eg2Var, int i, int i2) {
        Paint paint = new Paint(1);
        this.i = paint;
        this.j = new h23();
        this.l = new ArrayList();
        this.m = new ArrayList();
        this.t = 1;
        this.u = new ArrayList();
        this.a = eg2Var;
        this.k = new io(0.0f, new mf2(eg2Var, (byte) 13), 350L, 420L, m93.h);
        this.b = i;
        int i3 = -i2;
        this.c = i3;
        this.d = i3;
        this.e = true;
        this.f = false;
        int M = cn.M(4.0f);
        this.h = M;
        paint.setPathEffect(new CornerPathEffect(M));
    }

    public gj9(final View view, final ViewParent viewParent, int i, t2a t2aVar, int i2, int i3) {
        final byte b = 1;
        Paint paint = new Paint(1);
        this.i = paint;
        this.j = new h23();
        this.l = new ArrayList();
        this.m = new ArrayList();
        this.t = 1;
        this.u = new ArrayList();
        this.a = null;
        this.k = new io(0.0f, new Runnable() { // from class: ej9
            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                Object obj = viewParent;
                View view2 = view;
                switch (b2) {
                    case 0:
                        int i5 = gj9.v;
                        if (view2 != null) {
                            view2.invalidate();
                        }
                        if (obj instanceof View) {
                            ((View) obj).invalidate();
                            break;
                        }
                        break;
                    default:
                        int i6 = gj9.v;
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
        }, 350L, 420L, m93.h);
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = false;
        this.f = false;
        if (t2aVar == null) {
            return;
        }
        ArrayList arrayList = t2aVar.n;
        int M = cn.M(4.0f);
        this.h = M;
        paint.setPathEffect(new CornerPathEffect(M));
        this.p = -3.4028235E38f;
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            w6c w6cVar = (w6c) arrayList.get(i4);
            Layout a = w6cVar == null ? null : w6cVar.a();
            if (a != null && a.getText() != null) {
                int intValue = ((Integer) t2aVar.o.get(i4)).intValue();
                int length = a.getText().length();
                int j = Utilities.j(i2 - intValue, length, 0);
                int j2 = Utilities.j(i3 - intValue, length, 0);
                if (j < j2) {
                    this.n = w6cVar.getX();
                    this.o = w6cVar.getY();
                    this.s = w6cVar;
                    this.q = null;
                    int size = this.l.size();
                    if (cn.N1(a.getText())) {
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

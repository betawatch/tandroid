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

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public class e69 extends Path {
    public static final /* synthetic */ int v = 0;
    public final yc2 a;
    public final int b;
    public final int c;
    public final int d;
    public final boolean e;
    public final boolean f;
    public final byte[] g;
    public int h;
    public final Paint i;
    public final ny2 j;
    public final lm k;
    public final ArrayList l;
    public final ArrayList m;
    public final float n;
    public final float o;
    public final float p;
    public d69 q;
    public final int r;
    public final qrb s;
    public final int t;
    public final ArrayList u;

    public e69(final View view, final ViewParent viewParent, int i, ArrayList<w77> arrayList, int i2, int i3, float f) {
        int i4;
        Paint paint = new Paint(1);
        this.i = paint;
        this.j = new ny2();
        this.l = new ArrayList();
        this.m = new ArrayList();
        this.t = 1;
        this.u = new ArrayList();
        this.a = null;
        final byte b = 0;
        this.k = new lm(0.0f, new Runnable() { // from class: c69
            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                Object obj = viewParent;
                View view2 = view;
                switch (b2) {
                    case 0:
                        int i5 = e69.v;
                        if (view2 != null) {
                            view2.invalidate();
                        }
                        if (obj instanceof View) {
                            ((View) obj).invalidate();
                            break;
                        }
                        break;
                    default:
                        int i6 = e69.v;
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
        }, 350L, 420L, q53.h);
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = false;
        this.f = false;
        if (arrayList == null) {
            return;
        }
        int M = gl.M(4.0f);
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
                if (w77Var.I && !w77Var.J) {
                    this.n = f2 + (w77Var.V ? gl.M(14.0f) : gl.M(10.0f));
                }
                this.o = w77Var.q(arrayList) + w77Var.f;
                this.p = w77Var.J ? gl.M(10.0f) : 0.0f;
                z = z || gl.K1(w77Var.e.getText());
                StaticLayout staticLayout = w77Var.e;
                if (z) {
                    staticLayout.getSelectionPath(max, min, this);
                } else {
                    e(staticLayout, max, min);
                }
                if (w77Var.K && w77Var.h()) {
                    this.m.add(Integer.valueOf(w77Var.c));
                }
            }
        }
        d();
    }

    public static void b(ny2 ny2Var, d69 d69Var, float f, float f2, Rect rect, float f3) {
        float x = d69Var.j != null ? r0.getX() - d69Var.k : 0.0f;
        float y = d69Var.j != null ? r2.getY() - d69Var.l : 0.0f;
        ny2Var.addRect(gl.S1(rect.left - f, d69Var.a + x, f3), gl.S1(d69Var.e ? rect.top - f2 : d69Var.g + y, d69Var.c + y, f3), gl.S1(rect.right - f, d69Var.b + x, f3), gl.S1(d69Var.f ? rect.bottom - f2 : d69Var.h + y, d69Var.d + y, f3), Path.Direction.CW);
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
        d69 d69Var = new d69();
        d69Var.a = f7 - gl.M(3.0f);
        d69Var.b = f10 + gl.M(3.0f);
        d69Var.c = f9;
        d69Var.d = f4 + f8;
        d69Var.i = this.r;
        qrb qrbVar = this.s;
        d69Var.j = qrbVar;
        if (qrbVar != null) {
            d69Var.k = qrbVar.getX();
            d69Var.l = qrbVar.getY();
        }
        d69 d69Var2 = this.q;
        if (d69Var2 != null) {
            float f11 = d69Var2.d;
            d69Var2.h = (f11 + f9) / 2.0f;
            d69Var.g = (f11 + f9) / 2.0f;
        }
        this.l.add(d69Var);
        this.q = d69Var;
    }

    @Override // android.graphics.Path
    public final void addRect(float f, float f2, float f3, float f4, Path.Direction direction) {
        a(f, f2, f3, f4);
    }

    public final void c(Canvas canvas, float f, float f2, Rect rect, float f3) {
        ny2 ny2Var;
        ArrayList arrayList;
        Rect rect2 = rect;
        int i = 0;
        float e = this.k.e(false, 1.0f);
        canvas.save();
        boolean z = this.f;
        ny2 ny2Var2 = this.j;
        yc2 yc2Var = this.a;
        Paint paint = this.i;
        if (z) {
            int V1 = gl.V1(e, gl.M(4.0f), 0);
            if (this.h != V1) {
                this.h = V1;
                paint.setPathEffect(new CornerPathEffect(V1));
            }
            ny2Var2.rewind();
            int Y1 = yc2Var.Y1(this.g);
            RectF rectF = gl.P;
            rectF.set(yc2Var.getBackgroundDrawableLeft(), yc2Var.X1(Y1), yc2Var.getBackgroundDrawableRight(), yc2Var.W1(Y1));
            gl.Y1(rect2, rectF, e, rectF);
            ny2Var2.addRect(rectF, Path.Direction.CW);
            ny2Var2.a();
        } else {
            if (!this.e) {
                int i2 = this.t;
                ArrayList arrayList2 = this.l;
                if (i2 <= 1) {
                    canvas.translate(f, f2);
                    ny2Var2.rewind();
                    while (i < arrayList2.size()) {
                        ny2 ny2Var3 = ny2Var2;
                        b(ny2Var3, (d69) arrayList2.get(i), f, f2, rect2, e);
                        i++;
                        rect2 = rect;
                        ny2Var2 = ny2Var3;
                    }
                    ny2Var = ny2Var2;
                    ny2Var.a();
                    int alpha = paint.getAlpha();
                    paint.setAlpha((int) (alpha * f3));
                    canvas.drawPath(ny2Var, paint);
                    paint.setAlpha(alpha);
                    canvas.restore();
                }
                canvas.translate(f, f2);
                ny2 ny2Var4 = null;
                int i3 = -1;
                int i4 = 0;
                while (true) {
                    int size = arrayList2.size();
                    arrayList = this.u;
                    if (i4 >= size) {
                        break;
                    }
                    d69 d69Var = (d69) arrayList2.get(i4);
                    if (ny2Var4 != null) {
                        if (d69Var.e) {
                            ny2Var4.a();
                        }
                        ny2 ny2Var5 = ny2Var4;
                        float f4 = e;
                        Rect rect3 = rect2;
                        b(ny2Var5, d69Var, f, f2, rect3, f4);
                        ny2Var4 = ny2Var5;
                        rect2 = rect3;
                        e = f4;
                        i4++;
                    }
                    i3++;
                    if (i3 >= arrayList.size()) {
                        arrayList.add(new ny2());
                    }
                    ny2Var4 = (ny2) arrayList.get(i3);
                    ny2Var4.rewind();
                    ny2 ny2Var52 = ny2Var4;
                    float f42 = e;
                    Rect rect32 = rect2;
                    b(ny2Var52, d69Var, f, f2, rect32, f42);
                    ny2Var4 = ny2Var52;
                    rect2 = rect32;
                    e = f42;
                    i4++;
                }
                if (ny2Var4 != null) {
                    ny2Var4.a();
                }
                int alpha2 = paint.getAlpha();
                canvas.saveLayerAlpha(rect2.left - f, rect2.top - f2, rect2.right - f, rect2.bottom - f2, (int) (alpha2 * f3), 31);
                paint.setAlpha(or7.d4);
                while (i <= i3) {
                    canvas.drawPath((Path) arrayList.get(i), paint);
                    i++;
                }
                paint.setAlpha(alpha2);
                canvas.restore();
                canvas.restore();
                return;
            }
            int V12 = gl.V1(e, gl.M(4.0f), 0);
            if (this.h != V12) {
                this.h = V12;
                paint.setPathEffect(new CornerPathEffect(V12));
            }
            ny2Var2.rewind();
            int e2 = yc2Var.e2(-this.c);
            RectF rectF2 = gl.P;
            rectF2.set(yc2Var.getBackgroundDrawableLeft(), yc2Var.X1(e2), yc2Var.getBackgroundDrawableRight(), yc2Var.W1(e2));
            gl.Y1(rect2, rectF2, e, rectF2);
            ny2Var2.addRect(rectF2, Path.Direction.CW);
            ny2Var2.a();
        }
        ny2Var = ny2Var2;
        int alpha3 = paint.getAlpha();
        paint.setAlpha((int) (alpha3 * f3));
        canvas.drawPath(ny2Var, paint);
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
            d69 d69Var = (d69) arrayList.get(i);
            if (i == 0 || ((d69) arrayList.get(i - 1)).i != d69Var.i) {
                d69Var.e = true;
                d69Var.c -= gl.M(0.66f);
            }
            if (i == arrayList.size() - 1 || ((d69) arrayList.get(i + 1)).i != d69Var.i) {
                d69Var.f = true;
                d69Var.d += gl.M(0.66f);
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

    public e69(yc2 yc2Var, int i, byte[] bArr) {
        Paint paint = new Paint(1);
        this.i = paint;
        this.j = new ny2();
        this.l = new ArrayList();
        this.m = new ArrayList();
        this.t = 1;
        this.u = new ArrayList();
        this.a = yc2Var;
        this.k = new lm(0.0f, new jc2(yc2Var, (byte) 13), 350L, 420L, q53.h);
        this.b = i;
        this.g = bArr;
        this.c = 0;
        this.d = 0;
        this.e = false;
        this.f = true;
        int M = gl.M(4.0f);
        this.h = M;
        paint.setPathEffect(new CornerPathEffect(M));
    }

    public e69(yc2 yc2Var, int i, int i2) {
        Paint paint = new Paint(1);
        this.i = paint;
        this.j = new ny2();
        this.l = new ArrayList();
        this.m = new ArrayList();
        this.t = 1;
        this.u = new ArrayList();
        this.a = yc2Var;
        this.k = new lm(0.0f, new jc2(yc2Var, (byte) 12), 350L, 420L, q53.h);
        this.b = i;
        int i3 = -i2;
        this.c = i3;
        this.d = i3;
        this.e = true;
        this.f = false;
        int M = gl.M(4.0f);
        this.h = M;
        paint.setPathEffect(new CornerPathEffect(M));
    }

    public e69(final View view, final ViewParent viewParent, int i, bq9 bq9Var, int i2, int i3) {
        final byte b = 1;
        Paint paint = new Paint(1);
        this.i = paint;
        this.j = new ny2();
        this.l = new ArrayList();
        this.m = new ArrayList();
        this.t = 1;
        this.u = new ArrayList();
        this.a = null;
        this.k = new lm(0.0f, new Runnable() { // from class: c69
            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                Object obj = viewParent;
                View view2 = view;
                switch (b2) {
                    case 0:
                        int i5 = e69.v;
                        if (view2 != null) {
                            view2.invalidate();
                        }
                        if (obj instanceof View) {
                            ((View) obj).invalidate();
                            break;
                        }
                        break;
                    default:
                        int i6 = e69.v;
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
        }, 350L, 420L, q53.h);
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = false;
        this.f = false;
        if (bq9Var == null) {
            return;
        }
        ArrayList arrayList = bq9Var.n;
        int M = gl.M(4.0f);
        this.h = M;
        paint.setPathEffect(new CornerPathEffect(M));
        this.p = -3.4028235E38f;
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            qrb qrbVar = (qrb) arrayList.get(i4);
            Layout a = qrbVar == null ? null : qrbVar.a();
            if (a != null && a.getText() != null) {
                int intValue = ((Integer) bq9Var.o.get(i4)).intValue();
                int length = a.getText().length();
                int j = Utilities.j(i2 - intValue, length, 0);
                int j2 = Utilities.j(i3 - intValue, length, 0);
                if (j < j2) {
                    this.n = qrbVar.getX();
                    this.o = qrbVar.getY();
                    this.s = qrbVar;
                    this.q = null;
                    int size = this.l.size();
                    if (gl.K1(a.getText())) {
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

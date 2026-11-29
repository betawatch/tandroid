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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public class b49 extends Path {
    public static final /* synthetic */ int v = 0;
    public final bd2 a;
    public final int b;
    public final int c;
    public final int d;
    public final boolean e;
    public final boolean f;
    public final byte[] g;
    public int h;
    public final Paint i;
    public final py2 j;
    public final mn k;
    public final ArrayList l;
    public final ArrayList m;
    public final float n;
    public final float o;
    public final float p;
    public a49 q;
    public final int r;
    public final mpb s;
    public final int t;
    public final ArrayList u;

    public b49(final View view, final ViewParent viewParent, int i, ArrayList<p67> arrayList, int i2, int i3, float f) {
        int i4;
        Paint paint = new Paint(1);
        this.i = paint;
        this.j = new py2();
        this.l = new ArrayList();
        this.m = new ArrayList();
        this.t = 1;
        this.u = new ArrayList();
        this.a = null;
        final byte b = 0;
        this.k = new mn(0.0f, new Runnable() { // from class: z39
            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                Object obj = viewParent;
                View view2 = view;
                switch (b2) {
                    case 0:
                        int i5 = b49.v;
                        if (view2 != null) {
                            view2.invalidate();
                        }
                        if (obj instanceof View) {
                            ((View) obj).invalidate();
                            break;
                        }
                        break;
                    default:
                        int i6 = b49.v;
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
        }, 350L, 420L, r53.h);
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = false;
        this.f = false;
        if (arrayList == null) {
            return;
        }
        int L = hm.L(4.0f);
        this.h = L;
        paint.setPathEffect(new CornerPathEffect(L));
        boolean z = false;
        for (int i5 = 0; i5 < arrayList.size(); i5++) {
            p67 p67Var = arrayList.get(i5);
            if (p67Var != null && i2 <= p67Var.r && i3 >= (i4 = p67Var.n)) {
                int max = Math.max(0, i2 - i4);
                int i6 = p67Var.n;
                int min = Math.min(i3 - i6, p67Var.r - i6);
                float f2 = -f;
                this.n = f2;
                if (p67Var.I && !p67Var.J) {
                    this.n = f2 + (p67Var.V ? hm.L(14.0f) : hm.L(10.0f));
                }
                this.o = p67Var.o(arrayList) + p67Var.f;
                this.p = p67Var.J ? hm.L(10.0f) : 0.0f;
                z = z || hm.J1(p67Var.e.getText());
                StaticLayout staticLayout = p67Var.e;
                if (z) {
                    staticLayout.getSelectionPath(max, min, this);
                } else {
                    e(staticLayout, max, min);
                }
                if (p67Var.K && p67Var.f()) {
                    this.m.add(Integer.valueOf(p67Var.c));
                }
            }
        }
        d();
    }

    public static void b(py2 py2Var, a49 a49Var, float f, float f2, Rect rect, float f3) {
        float x = a49Var.j != null ? r0.getX() - a49Var.k : 0.0f;
        float y = a49Var.j != null ? r2.getY() - a49Var.l : 0.0f;
        py2Var.addRect(hm.R1(rect.left - f, a49Var.a + x, f3), hm.R1(a49Var.e ? rect.top - f2 : a49Var.g + y, a49Var.c + y, f3), hm.R1(rect.right - f, a49Var.b + x, f3), hm.R1(a49Var.f ? rect.bottom - f2 : a49Var.h + y, a49Var.d + y, f3), Path.Direction.CW);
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
        a49 a49Var = new a49();
        a49Var.a = f7 - hm.L(3.0f);
        a49Var.b = f10 + hm.L(3.0f);
        a49Var.c = f9;
        a49Var.d = f4 + f8;
        a49Var.i = this.r;
        mpb mpbVar = this.s;
        a49Var.j = mpbVar;
        if (mpbVar != null) {
            a49Var.k = mpbVar.getX();
            a49Var.l = mpbVar.getY();
        }
        a49 a49Var2 = this.q;
        if (a49Var2 != null) {
            float f11 = a49Var2.d;
            a49Var2.h = (f11 + f9) / 2.0f;
            a49Var.g = (f11 + f9) / 2.0f;
        }
        this.l.add(a49Var);
        this.q = a49Var;
    }

    @Override // android.graphics.Path
    public final void addRect(float f, float f2, float f3, float f4, Path.Direction direction) {
        a(f, f2, f3, f4);
    }

    public final void c(Canvas canvas, float f, float f2, Rect rect, float f3) {
        py2 py2Var;
        ArrayList arrayList;
        Rect rect2 = rect;
        int i = 0;
        float e = this.k.e(false, 1.0f);
        canvas.save();
        boolean z = this.f;
        py2 py2Var2 = this.j;
        bd2 bd2Var = this.a;
        Paint paint = this.i;
        if (z) {
            int U1 = hm.U1(e, hm.L(4.0f), 0);
            if (this.h != U1) {
                this.h = U1;
                paint.setPathEffect(new CornerPathEffect(U1));
            }
            py2Var2.rewind();
            int Y1 = bd2Var.Y1(this.g);
            RectF rectF = hm.P;
            rectF.set(bd2Var.getBackgroundDrawableLeft(), bd2Var.X1(Y1), bd2Var.getBackgroundDrawableRight(), bd2Var.W1(Y1));
            hm.W1(rect2, rectF, e, rectF);
            py2Var2.addRect(rectF, Path.Direction.CW);
            py2Var2.a();
        } else {
            if (!this.e) {
                int i2 = this.t;
                ArrayList arrayList2 = this.l;
                if (i2 <= 1) {
                    canvas.translate(f, f2);
                    py2Var2.rewind();
                    while (i < arrayList2.size()) {
                        py2 py2Var3 = py2Var2;
                        b(py2Var3, (a49) arrayList2.get(i), f, f2, rect2, e);
                        i++;
                        rect2 = rect;
                        py2Var2 = py2Var3;
                    }
                    py2Var = py2Var2;
                    py2Var.a();
                    int alpha = paint.getAlpha();
                    paint.setAlpha((int) (alpha * f3));
                    canvas.drawPath(py2Var, paint);
                    paint.setAlpha(alpha);
                    canvas.restore();
                }
                canvas.translate(f, f2);
                py2 py2Var4 = null;
                int i3 = -1;
                int i4 = 0;
                while (true) {
                    int size = arrayList2.size();
                    arrayList = this.u;
                    if (i4 >= size) {
                        break;
                    }
                    a49 a49Var = (a49) arrayList2.get(i4);
                    if (py2Var4 != null) {
                        if (a49Var.e) {
                            py2Var4.a();
                        }
                        py2 py2Var5 = py2Var4;
                        float f4 = e;
                        Rect rect3 = rect2;
                        b(py2Var5, a49Var, f, f2, rect3, f4);
                        py2Var4 = py2Var5;
                        rect2 = rect3;
                        e = f4;
                        i4++;
                    }
                    i3++;
                    if (i3 >= arrayList.size()) {
                        arrayList.add(new py2());
                    }
                    py2Var4 = (py2) arrayList.get(i3);
                    py2Var4.rewind();
                    py2 py2Var52 = py2Var4;
                    float f42 = e;
                    Rect rect32 = rect2;
                    b(py2Var52, a49Var, f, f2, rect32, f42);
                    py2Var4 = py2Var52;
                    rect2 = rect32;
                    e = f42;
                    i4++;
                }
                if (py2Var4 != null) {
                    py2Var4.a();
                }
                int alpha2 = paint.getAlpha();
                canvas.saveLayerAlpha(rect2.left - f, rect2.top - f2, rect2.right - f, rect2.bottom - f2, (int) (alpha2 * f3), 31);
                paint.setAlpha(op7.d4);
                while (i <= i3) {
                    canvas.drawPath((Path) arrayList.get(i), paint);
                    i++;
                }
                paint.setAlpha(alpha2);
                canvas.restore();
                canvas.restore();
                return;
            }
            int U12 = hm.U1(e, hm.L(4.0f), 0);
            if (this.h != U12) {
                this.h = U12;
                paint.setPathEffect(new CornerPathEffect(U12));
            }
            py2Var2.rewind();
            int e2 = bd2Var.e2(-this.c);
            RectF rectF2 = hm.P;
            rectF2.set(bd2Var.getBackgroundDrawableLeft(), bd2Var.X1(e2), bd2Var.getBackgroundDrawableRight(), bd2Var.W1(e2));
            hm.W1(rect2, rectF2, e, rectF2);
            py2Var2.addRect(rectF2, Path.Direction.CW);
            py2Var2.a();
        }
        py2Var = py2Var2;
        int alpha3 = paint.getAlpha();
        paint.setAlpha((int) (alpha3 * f3));
        canvas.drawPath(py2Var, paint);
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
            a49 a49Var = (a49) arrayList.get(i);
            if (i == 0 || ((a49) arrayList.get(i - 1)).i != a49Var.i) {
                a49Var.e = true;
                a49Var.c -= hm.L(0.66f);
            }
            if (i == arrayList.size() - 1 || ((a49) arrayList.get(i + 1)).i != a49Var.i) {
                a49Var.f = true;
                a49Var.d += hm.L(0.66f);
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

    public b49(bd2 bd2Var, int i, byte[] bArr) {
        Paint paint = new Paint(1);
        this.i = paint;
        this.j = new py2();
        this.l = new ArrayList();
        this.m = new ArrayList();
        this.t = 1;
        this.u = new ArrayList();
        this.a = bd2Var;
        this.k = new mn(0.0f, new mc2(bd2Var, (byte) 13), 350L, 420L, r53.h);
        this.b = i;
        this.g = bArr;
        this.c = 0;
        this.d = 0;
        this.e = false;
        this.f = true;
        int L = hm.L(4.0f);
        this.h = L;
        paint.setPathEffect(new CornerPathEffect(L));
    }

    public b49(bd2 bd2Var, int i, int i2) {
        Paint paint = new Paint(1);
        this.i = paint;
        this.j = new py2();
        this.l = new ArrayList();
        this.m = new ArrayList();
        this.t = 1;
        this.u = new ArrayList();
        this.a = bd2Var;
        this.k = new mn(0.0f, new mc2(bd2Var, (byte) 12), 350L, 420L, r53.h);
        this.b = i;
        int i3 = -i2;
        this.c = i3;
        this.d = i3;
        this.e = true;
        this.f = false;
        int L = hm.L(4.0f);
        this.h = L;
        paint.setPathEffect(new CornerPathEffect(L));
    }

    public b49(final View view, final ViewParent viewParent, int i, zn9 zn9Var, int i2, int i3) {
        final byte b = 1;
        Paint paint = new Paint(1);
        this.i = paint;
        this.j = new py2();
        this.l = new ArrayList();
        this.m = new ArrayList();
        this.t = 1;
        this.u = new ArrayList();
        this.a = null;
        this.k = new mn(0.0f, new Runnable() { // from class: z39
            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                Object obj = viewParent;
                View view2 = view;
                switch (b2) {
                    case 0:
                        int i5 = b49.v;
                        if (view2 != null) {
                            view2.invalidate();
                        }
                        if (obj instanceof View) {
                            ((View) obj).invalidate();
                            break;
                        }
                        break;
                    default:
                        int i6 = b49.v;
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
        }, 350L, 420L, r53.h);
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = false;
        this.f = false;
        if (zn9Var == null) {
            return;
        }
        ArrayList arrayList = zn9Var.n;
        int L = hm.L(4.0f);
        this.h = L;
        paint.setPathEffect(new CornerPathEffect(L));
        this.p = -3.4028235E38f;
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            mpb mpbVar = (mpb) arrayList.get(i4);
            Layout a = mpbVar == null ? null : mpbVar.a();
            if (a != null && a.getText() != null) {
                int intValue = ((Integer) zn9Var.o.get(i4)).intValue();
                int length = a.getText().length();
                int j = Utilities.j(i2 - intValue, length, 0);
                int j2 = Utilities.j(i3 - intValue, length, 0);
                if (j < j2) {
                    this.n = mpbVar.getX();
                    this.o = mpbVar.getY();
                    this.s = mpbVar;
                    this.q = null;
                    int size = this.l.size();
                    if (hm.J1(a.getText())) {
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

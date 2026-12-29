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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public class tb9 extends Path {
    public static final /* synthetic */ int v = 0;
    public final pd2 a;
    public final int b;
    public final int c;
    public final int d;
    public final boolean e;
    public final boolean f;
    public final byte[] g;
    public int h;
    public final Paint i;
    public final gz2 j;
    public final sn k;
    public final ArrayList l;
    public final ArrayList m;
    public final float n;
    public final float o;
    public final float p;
    public sb9 q;
    public final int r;
    public final ike s;
    public final int t;
    public final ArrayList u;

    public tb9(final View view, final ViewParent viewParent, int i, ArrayList<zb7> arrayList, int i2, int i3, float f) {
        int i4;
        Paint paint = new Paint(1);
        this.i = paint;
        this.j = new gz2();
        this.l = new ArrayList();
        this.m = new ArrayList();
        this.t = 1;
        this.u = new ArrayList();
        this.a = null;
        final byte b = 0;
        this.k = new sn(0.0f, new Runnable() { // from class: rb9
            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                Object obj = viewParent;
                View view2 = view;
                switch (b2) {
                    case 0:
                        int i5 = tb9.v;
                        if (view2 != null) {
                            view2.invalidate();
                        }
                        if (obj instanceof View) {
                            ((View) obj).invalidate();
                            break;
                        }
                        break;
                    default:
                        int i6 = tb9.v;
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
        }, 350L, 420L, i63.h);
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = false;
        this.f = false;
        if (arrayList == null) {
            return;
        }
        int M = nm.M(4.0f);
        this.h = M;
        paint.setPathEffect(new CornerPathEffect(M));
        boolean z = false;
        for (int i5 = 0; i5 < arrayList.size(); i5++) {
            zb7 zb7Var = arrayList.get(i5);
            if (zb7Var != null && i2 <= zb7Var.r && i3 >= (i4 = zb7Var.n)) {
                int max = Math.max(0, i2 - i4);
                int i6 = zb7Var.n;
                int min = Math.min(i3 - i6, zb7Var.r - i6);
                float f2 = -f;
                this.n = f2;
                if (zb7Var.L && !zb7Var.M) {
                    this.n = f2 + (zb7Var.Y ? nm.M(14.0f) : nm.M(10.0f));
                }
                this.o = zb7Var.r(arrayList) + zb7Var.f;
                this.p = zb7Var.M ? nm.M(10.0f) : 0.0f;
                z = z || nm.N1(zb7Var.e.getText());
                StaticLayout staticLayout = zb7Var.e;
                if (z) {
                    staticLayout.getSelectionPath(max, min, this);
                } else {
                    e(staticLayout, max, min);
                }
                if (zb7Var.N && zb7Var.h()) {
                    this.m.add(Integer.valueOf(zb7Var.c));
                }
            }
        }
        d();
    }

    public static void b(gz2 gz2Var, sb9 sb9Var, float f, float f2, Rect rect, float f3) {
        float x = sb9Var.j != null ? r0.getX() - sb9Var.k : 0.0f;
        float y = sb9Var.j != null ? r2.getY() - sb9Var.l : 0.0f;
        gz2Var.addRect(nm.V1(rect.left - f, sb9Var.a + x, f3), nm.V1(sb9Var.e ? rect.top - f2 : sb9Var.g + y, sb9Var.c + y, f3), nm.V1(rect.right - f, sb9Var.b + x, f3), nm.V1(sb9Var.f ? rect.bottom - f2 : sb9Var.h + y, sb9Var.d + y, f3), Path.Direction.CW);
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
        sb9 sb9Var = new sb9();
        sb9Var.a = f7 - nm.M(3.0f);
        sb9Var.b = f10 + nm.M(3.0f);
        sb9Var.c = f9;
        sb9Var.d = f4 + f8;
        sb9Var.i = this.r;
        ike ikeVar = this.s;
        sb9Var.j = ikeVar;
        if (ikeVar != null) {
            sb9Var.k = ikeVar.getX();
            sb9Var.l = ikeVar.getY();
        }
        sb9 sb9Var2 = this.q;
        if (sb9Var2 != null) {
            float f11 = sb9Var2.d;
            sb9Var2.h = (f11 + f9) / 2.0f;
            sb9Var.g = (f11 + f9) / 2.0f;
        }
        this.l.add(sb9Var);
        this.q = sb9Var;
    }

    @Override // android.graphics.Path
    public final void addRect(float f, float f2, float f3, float f4, Path.Direction direction) {
        a(f, f2, f3, f4);
    }

    public final void c(Canvas canvas, float f, float f2, Rect rect, float f3) {
        gz2 gz2Var;
        ArrayList arrayList;
        Rect rect2 = rect;
        int i = 0;
        float f4 = this.k.f(false, 1.0f);
        canvas.save();
        boolean z = this.f;
        gz2 gz2Var2 = this.j;
        pd2 pd2Var = this.a;
        Paint paint = this.i;
        if (z) {
            int Y1 = nm.Y1(f4, nm.M(4.0f), 0);
            if (this.h != Y1) {
                this.h = Y1;
                paint.setPathEffect(new CornerPathEffect(Y1));
            }
            gz2Var2.rewind();
            int e2 = pd2Var.e2(this.g);
            RectF rectF = nm.P;
            rectF.set(pd2Var.getBackgroundDrawableLeft(), pd2Var.d2(e2), pd2Var.getBackgroundDrawableRight(), pd2Var.c2(e2));
            nm.b2(rect2, rectF, f4, rectF);
            gz2Var2.addRect(rectF, Path.Direction.CW);
            gz2Var2.a();
        } else {
            if (!this.e) {
                int i2 = this.t;
                ArrayList arrayList2 = this.l;
                if (i2 <= 1) {
                    canvas.translate(f, f2);
                    gz2Var2.rewind();
                    while (i < arrayList2.size()) {
                        gz2 gz2Var3 = gz2Var2;
                        b(gz2Var3, (sb9) arrayList2.get(i), f, f2, rect2, f4);
                        i++;
                        rect2 = rect;
                        gz2Var2 = gz2Var3;
                    }
                    gz2Var = gz2Var2;
                    gz2Var.a();
                    int alpha = paint.getAlpha();
                    paint.setAlpha((int) (alpha * f3));
                    canvas.drawPath(gz2Var, paint);
                    paint.setAlpha(alpha);
                    canvas.restore();
                }
                canvas.translate(f, f2);
                gz2 gz2Var4 = null;
                int i3 = -1;
                int i4 = 0;
                while (true) {
                    int size = arrayList2.size();
                    arrayList = this.u;
                    if (i4 >= size) {
                        break;
                    }
                    sb9 sb9Var = (sb9) arrayList2.get(i4);
                    if (gz2Var4 != null) {
                        if (sb9Var.e) {
                            gz2Var4.a();
                        }
                        gz2 gz2Var5 = gz2Var4;
                        float f5 = f4;
                        Rect rect3 = rect2;
                        b(gz2Var5, sb9Var, f, f2, rect3, f5);
                        gz2Var4 = gz2Var5;
                        rect2 = rect3;
                        f4 = f5;
                        i4++;
                    }
                    i3++;
                    if (i3 >= arrayList.size()) {
                        arrayList.add(new gz2());
                    }
                    gz2Var4 = (gz2) arrayList.get(i3);
                    gz2Var4.rewind();
                    gz2 gz2Var52 = gz2Var4;
                    float f52 = f4;
                    Rect rect32 = rect2;
                    b(gz2Var52, sb9Var, f, f2, rect32, f52);
                    gz2Var4 = gz2Var52;
                    rect2 = rect32;
                    f4 = f52;
                    i4++;
                }
                if (gz2Var4 != null) {
                    gz2Var4.a();
                }
                int alpha2 = paint.getAlpha();
                canvas.saveLayerAlpha(rect2.left - f, rect2.top - f2, rect2.right - f, rect2.bottom - f2, (int) (alpha2 * f3), 31);
                paint.setAlpha(ex7.d4);
                while (i <= i3) {
                    canvas.drawPath((Path) arrayList.get(i), paint);
                    i++;
                }
                paint.setAlpha(alpha2);
                canvas.restore();
                canvas.restore();
                return;
            }
            int Y12 = nm.Y1(f4, nm.M(4.0f), 0);
            if (this.h != Y12) {
                this.h = Y12;
                paint.setPathEffect(new CornerPathEffect(Y12));
            }
            gz2Var2.rewind();
            int l2 = pd2Var.l2(-this.c);
            RectF rectF2 = nm.P;
            rectF2.set(pd2Var.getBackgroundDrawableLeft(), pd2Var.d2(l2), pd2Var.getBackgroundDrawableRight(), pd2Var.c2(l2));
            nm.b2(rect2, rectF2, f4, rectF2);
            gz2Var2.addRect(rectF2, Path.Direction.CW);
            gz2Var2.a();
        }
        gz2Var = gz2Var2;
        int alpha3 = paint.getAlpha();
        paint.setAlpha((int) (alpha3 * f3));
        canvas.drawPath(gz2Var, paint);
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
            sb9 sb9Var = (sb9) arrayList.get(i);
            if (i == 0 || ((sb9) arrayList.get(i - 1)).i != sb9Var.i) {
                sb9Var.e = true;
                sb9Var.c -= nm.M(0.66f);
            }
            if (i == arrayList.size() - 1 || ((sb9) arrayList.get(i + 1)).i != sb9Var.i) {
                sb9Var.f = true;
                sb9Var.d += nm.M(0.66f);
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

    public tb9(pd2 pd2Var, int i, byte[] bArr) {
        Paint paint = new Paint(1);
        this.i = paint;
        this.j = new gz2();
        this.l = new ArrayList();
        this.m = new ArrayList();
        this.t = 1;
        this.u = new ArrayList();
        this.a = pd2Var;
        this.k = new sn(0.0f, new xc2(pd2Var, (byte) 14), 350L, 420L, i63.h);
        this.b = i;
        this.g = bArr;
        this.c = 0;
        this.d = 0;
        this.e = false;
        this.f = true;
        int M = nm.M(4.0f);
        this.h = M;
        paint.setPathEffect(new CornerPathEffect(M));
    }

    public tb9(pd2 pd2Var, int i, int i2) {
        Paint paint = new Paint(1);
        this.i = paint;
        this.j = new gz2();
        this.l = new ArrayList();
        this.m = new ArrayList();
        this.t = 1;
        this.u = new ArrayList();
        this.a = pd2Var;
        this.k = new sn(0.0f, new xc2(pd2Var, (byte) 13), 350L, 420L, i63.h);
        this.b = i;
        int i3 = -i2;
        this.c = i3;
        this.d = i3;
        this.e = true;
        this.f = false;
        int M = nm.M(4.0f);
        this.h = M;
        paint.setPathEffect(new CornerPathEffect(M));
    }

    public tb9(final View view, final ViewParent viewParent, int i, xu9 xu9Var, int i2, int i3) {
        final byte b = 1;
        Paint paint = new Paint(1);
        this.i = paint;
        this.j = new gz2();
        this.l = new ArrayList();
        this.m = new ArrayList();
        this.t = 1;
        this.u = new ArrayList();
        this.a = null;
        this.k = new sn(0.0f, new Runnable() { // from class: rb9
            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                Object obj = viewParent;
                View view2 = view;
                switch (b2) {
                    case 0:
                        int i5 = tb9.v;
                        if (view2 != null) {
                            view2.invalidate();
                        }
                        if (obj instanceof View) {
                            ((View) obj).invalidate();
                            break;
                        }
                        break;
                    default:
                        int i6 = tb9.v;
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
        }, 350L, 420L, i63.h);
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = false;
        this.f = false;
        if (xu9Var == null) {
            return;
        }
        ArrayList arrayList = xu9Var.n;
        int M = nm.M(4.0f);
        this.h = M;
        paint.setPathEffect(new CornerPathEffect(M));
        this.p = -3.4028235E38f;
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            ike ikeVar = (ike) arrayList.get(i4);
            Layout a = ikeVar == null ? null : ikeVar.a();
            if (a != null && a.getText() != null) {
                int intValue = ((Integer) xu9Var.o.get(i4)).intValue();
                int length = a.getText().length();
                int j = Utilities.j(i2 - intValue, length, 0);
                int j2 = Utilities.j(i3 - intValue, length, 0);
                if (j < j2) {
                    this.n = ikeVar.getX();
                    this.o = ikeVar.getY();
                    this.s = ikeVar;
                    this.q = null;
                    int size = this.l.size();
                    if (nm.N1(a.getText())) {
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

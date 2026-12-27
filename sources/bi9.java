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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public class bi9 extends Path {
    public static final /* synthetic */ int v = 0;
    public final vf2 a;
    public final int b;
    public final int c;
    public final int d;
    public final boolean e;
    public final boolean f;
    public final byte[] g;
    public int h;
    public final Paint i;
    public final y13 j;
    public final go k;
    public final ArrayList l;
    public final ArrayList m;
    public final float n;
    public final float o;
    public final float p;
    public ai9 q;
    public final int r;
    public final rod s;
    public final int t;
    public final ArrayList u;

    public bi9(final View view, final ViewParent viewParent, int i, ArrayList<eh7> arrayList, int i2, int i3, float f) {
        int i4;
        Paint paint = new Paint(1);
        this.i = paint;
        this.j = new y13();
        this.l = new ArrayList();
        this.m = new ArrayList();
        this.t = 1;
        this.u = new ArrayList();
        this.a = null;
        final byte b = 0;
        this.k = new go(0.0f, new Runnable() { // from class: zh9
            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                Object obj = viewParent;
                View view2 = view;
                switch (b2) {
                    case 0:
                        int i5 = bi9.v;
                        if (view2 != null) {
                            view2.invalidate();
                        }
                        if (obj instanceof View) {
                            ((View) obj).invalidate();
                            break;
                        }
                        break;
                    default:
                        int i6 = bi9.v;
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
        }, 350L, 420L, c93.h);
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = false;
        this.f = false;
        if (arrayList == null) {
            return;
        }
        int M = an.M(4.0f);
        this.h = M;
        paint.setPathEffect(new CornerPathEffect(M));
        boolean z = false;
        for (int i5 = 0; i5 < arrayList.size(); i5++) {
            eh7 eh7Var = arrayList.get(i5);
            if (eh7Var != null && i2 <= eh7Var.r && i3 >= (i4 = eh7Var.n)) {
                int max = Math.max(0, i2 - i4);
                int i6 = eh7Var.n;
                int min = Math.min(i3 - i6, eh7Var.r - i6);
                float f2 = -f;
                this.n = f2;
                if (eh7Var.L && !eh7Var.M) {
                    this.n = f2 + (eh7Var.Y ? an.M(14.0f) : an.M(10.0f));
                }
                this.o = eh7Var.q(arrayList) + eh7Var.f;
                this.p = eh7Var.M ? an.M(10.0f) : 0.0f;
                z = z || an.N1(eh7Var.e.getText());
                StaticLayout staticLayout = eh7Var.e;
                if (z) {
                    staticLayout.getSelectionPath(max, min, this);
                } else {
                    e(staticLayout, max, min);
                }
                if (eh7Var.N && eh7Var.h()) {
                    this.m.add(Integer.valueOf(eh7Var.c));
                }
            }
        }
        d();
    }

    public static void b(y13 y13Var, ai9 ai9Var, float f, float f2, Rect rect, float f3) {
        float x = ai9Var.j != null ? r0.getX() - ai9Var.k : 0.0f;
        float y = ai9Var.j != null ? r2.getY() - ai9Var.l : 0.0f;
        y13Var.addRect(an.V1(rect.left - f, ai9Var.a + x, f3), an.V1(ai9Var.e ? rect.top - f2 : ai9Var.g + y, ai9Var.c + y, f3), an.V1(rect.right - f, ai9Var.b + x, f3), an.V1(ai9Var.f ? rect.bottom - f2 : ai9Var.h + y, ai9Var.d + y, f3), Path.Direction.CW);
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
        ai9 ai9Var = new ai9();
        ai9Var.a = f7 - an.M(3.0f);
        ai9Var.b = f10 + an.M(3.0f);
        ai9Var.c = f9;
        ai9Var.d = f4 + f8;
        ai9Var.i = this.r;
        rod rodVar = this.s;
        ai9Var.j = rodVar;
        if (rodVar != null) {
            ai9Var.k = rodVar.getX();
            ai9Var.l = rodVar.getY();
        }
        ai9 ai9Var2 = this.q;
        if (ai9Var2 != null) {
            float f11 = ai9Var2.d;
            ai9Var2.h = (f11 + f9) / 2.0f;
            ai9Var.g = (f11 + f9) / 2.0f;
        }
        this.l.add(ai9Var);
        this.q = ai9Var;
    }

    @Override // android.graphics.Path
    public final void addRect(float f, float f2, float f3, float f4, Path.Direction direction) {
        a(f, f2, f3, f4);
    }

    public final void c(Canvas canvas, float f, float f2, Rect rect, float f3) {
        y13 y13Var;
        ArrayList arrayList;
        Rect rect2 = rect;
        int i = 0;
        float f4 = this.k.f(false, 1.0f);
        canvas.save();
        boolean z = this.f;
        y13 y13Var2 = this.j;
        vf2 vf2Var = this.a;
        Paint paint = this.i;
        if (z) {
            int Y1 = an.Y1(f4, an.M(4.0f), 0);
            if (this.h != Y1) {
                this.h = Y1;
                paint.setPathEffect(new CornerPathEffect(Y1));
            }
            y13Var2.rewind();
            int c2 = vf2Var.c2(this.g);
            RectF rectF = an.P;
            rectF.set(vf2Var.getBackgroundDrawableLeft(), vf2Var.b2(c2), vf2Var.getBackgroundDrawableRight(), vf2Var.a2(c2));
            an.b2(rect2, rectF, f4, rectF);
            y13Var2.addRect(rectF, Path.Direction.CW);
            y13Var2.a();
        } else {
            if (!this.e) {
                int i2 = this.t;
                ArrayList arrayList2 = this.l;
                if (i2 <= 1) {
                    canvas.translate(f, f2);
                    y13Var2.rewind();
                    while (i < arrayList2.size()) {
                        y13 y13Var3 = y13Var2;
                        b(y13Var3, (ai9) arrayList2.get(i), f, f2, rect2, f4);
                        i++;
                        rect2 = rect;
                        y13Var2 = y13Var3;
                    }
                    y13Var = y13Var2;
                    y13Var.a();
                    int alpha = paint.getAlpha();
                    paint.setAlpha((int) (alpha * f3));
                    canvas.drawPath(y13Var, paint);
                    paint.setAlpha(alpha);
                    canvas.restore();
                }
                canvas.translate(f, f2);
                y13 y13Var4 = null;
                int i3 = -1;
                int i4 = 0;
                while (true) {
                    int size = arrayList2.size();
                    arrayList = this.u;
                    if (i4 >= size) {
                        break;
                    }
                    ai9 ai9Var = (ai9) arrayList2.get(i4);
                    if (y13Var4 != null) {
                        if (ai9Var.e) {
                            y13Var4.a();
                        }
                        y13 y13Var5 = y13Var4;
                        float f5 = f4;
                        Rect rect3 = rect2;
                        b(y13Var5, ai9Var, f, f2, rect3, f5);
                        y13Var4 = y13Var5;
                        rect2 = rect3;
                        f4 = f5;
                        i4++;
                    }
                    i3++;
                    if (i3 >= arrayList.size()) {
                        arrayList.add(new y13());
                    }
                    y13Var4 = (y13) arrayList.get(i3);
                    y13Var4.rewind();
                    y13 y13Var52 = y13Var4;
                    float f52 = f4;
                    Rect rect32 = rect2;
                    b(y13Var52, ai9Var, f, f2, rect32, f52);
                    y13Var4 = y13Var52;
                    rect2 = rect32;
                    f4 = f52;
                    i4++;
                }
                if (y13Var4 != null) {
                    y13Var4.a();
                }
                int alpha2 = paint.getAlpha();
                canvas.saveLayerAlpha(rect2.left - f, rect2.top - f2, rect2.right - f, rect2.bottom - f2, (int) (alpha2 * f3), 31);
                paint.setAlpha(q28.d4);
                while (i <= i3) {
                    canvas.drawPath((Path) arrayList.get(i), paint);
                    i++;
                }
                paint.setAlpha(alpha2);
                canvas.restore();
                canvas.restore();
                return;
            }
            int Y12 = an.Y1(f4, an.M(4.0f), 0);
            if (this.h != Y12) {
                this.h = Y12;
                paint.setPathEffect(new CornerPathEffect(Y12));
            }
            y13Var2.rewind();
            int j2 = vf2Var.j2(-this.c);
            RectF rectF2 = an.P;
            rectF2.set(vf2Var.getBackgroundDrawableLeft(), vf2Var.b2(j2), vf2Var.getBackgroundDrawableRight(), vf2Var.a2(j2));
            an.b2(rect2, rectF2, f4, rectF2);
            y13Var2.addRect(rectF2, Path.Direction.CW);
            y13Var2.a();
        }
        y13Var = y13Var2;
        int alpha3 = paint.getAlpha();
        paint.setAlpha((int) (alpha3 * f3));
        canvas.drawPath(y13Var, paint);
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
            ai9 ai9Var = (ai9) arrayList.get(i);
            if (i == 0 || ((ai9) arrayList.get(i - 1)).i != ai9Var.i) {
                ai9Var.e = true;
                ai9Var.c -= an.M(0.66f);
            }
            if (i == arrayList.size() - 1 || ((ai9) arrayList.get(i + 1)).i != ai9Var.i) {
                ai9Var.f = true;
                ai9Var.d += an.M(0.66f);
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

    public bi9(vf2 vf2Var, int i, byte[] bArr) {
        Paint paint = new Paint(1);
        this.i = paint;
        this.j = new y13();
        this.l = new ArrayList();
        this.m = new ArrayList();
        this.t = 1;
        this.u = new ArrayList();
        this.a = vf2Var;
        this.k = new go(0.0f, new df2(vf2Var, (byte) 14), 350L, 420L, c93.h);
        this.b = i;
        this.g = bArr;
        this.c = 0;
        this.d = 0;
        this.e = false;
        this.f = true;
        int M = an.M(4.0f);
        this.h = M;
        paint.setPathEffect(new CornerPathEffect(M));
    }

    public bi9(vf2 vf2Var, int i, int i2) {
        Paint paint = new Paint(1);
        this.i = paint;
        this.j = new y13();
        this.l = new ArrayList();
        this.m = new ArrayList();
        this.t = 1;
        this.u = new ArrayList();
        this.a = vf2Var;
        this.k = new go(0.0f, new df2(vf2Var, (byte) 13), 350L, 420L, c93.h);
        this.b = i;
        int i3 = -i2;
        this.c = i3;
        this.d = i3;
        this.e = true;
        this.f = false;
        int M = an.M(4.0f);
        this.h = M;
        paint.setPathEffect(new CornerPathEffect(M));
    }

    public bi9(final View view, final ViewParent viewParent, int i, n1a n1aVar, int i2, int i3) {
        final byte b = 1;
        Paint paint = new Paint(1);
        this.i = paint;
        this.j = new y13();
        this.l = new ArrayList();
        this.m = new ArrayList();
        this.t = 1;
        this.u = new ArrayList();
        this.a = null;
        this.k = new go(0.0f, new Runnable() { // from class: zh9
            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                Object obj = viewParent;
                View view2 = view;
                switch (b2) {
                    case 0:
                        int i5 = bi9.v;
                        if (view2 != null) {
                            view2.invalidate();
                        }
                        if (obj instanceof View) {
                            ((View) obj).invalidate();
                            break;
                        }
                        break;
                    default:
                        int i6 = bi9.v;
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
        }, 350L, 420L, c93.h);
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = false;
        this.f = false;
        if (n1aVar == null) {
            return;
        }
        ArrayList arrayList = n1aVar.n;
        int M = an.M(4.0f);
        this.h = M;
        paint.setPathEffect(new CornerPathEffect(M));
        this.p = -3.4028235E38f;
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            rod rodVar = (rod) arrayList.get(i4);
            Layout a = rodVar == null ? null : rodVar.a();
            if (a != null && a.getText() != null) {
                int intValue = ((Integer) n1aVar.o.get(i4)).intValue();
                int length = a.getText().length();
                int j = Utilities.j(i2 - intValue, length, 0);
                int j2 = Utilities.j(i3 - intValue, length, 0);
                if (j < j2) {
                    this.n = rodVar.getX();
                    this.o = rodVar.getY();
                    this.s = rodVar;
                    this.q = null;
                    int size = this.l.size();
                    if (an.N1(a.getText())) {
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

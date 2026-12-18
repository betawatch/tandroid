// default package

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class fe0 extends Drawable {
    public final View a;
    public final int b;
    public boolean d;
    public final int e;
    public final int f;
    public final float g;
    public final yi6 c = new yi6(new uu6(this), i83.h, 380);
    public final ArrayList h = new ArrayList();
    public int i = v18.d4;

    public fe0(int i, View view, int i2, int i3, float f) {
        this.b = i;
        this.a = view;
        this.e = i2;
        this.f = i3;
        this.g = f;
    }

    public final void a() {
        if (this.d) {
            return;
        }
        this.d = true;
        ArrayList arrayList = this.h;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ee0 ee0Var = (ee0) obj;
            if (ee0Var.c != 0 && !ee0Var.d) {
                ee0Var.d = true;
                ee0Var.a.H();
            }
        }
    }

    public final void b() {
        if (this.d) {
            this.d = false;
            ArrayList arrayList = this.h;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ee0 ee0Var = (ee0) obj;
                if (ee0Var.d) {
                    ee0Var.d = false;
                    ee0Var.a.J();
                }
            }
        }
    }

    public final void c(Canvas canvas) {
        Rect bounds = getBounds();
        if (bounds.isEmpty() || this.i == 0) {
            return;
        }
        float f = bounds.left;
        float f2 = bounds.top;
        yi6 yi6Var = this.c;
        canvas.saveLayer(f, f2, f + yi6Var.d.f.a, f2 + this.e, null);
        for (int size = yi6Var.b.size() - 1; size >= 0; size--) {
            vi6 g = yi6Var.g(size);
            RectF b = g.b();
            Object obj = g.a;
            float f3 = g.f.a;
            float c = g.c();
            float f4 = b.left + f3;
            float width = b.width() - f3;
            float f5 = f + f4;
            float f6 = width / 2.0f;
            float f7 = f5 + f6;
            float f8 = f2 + f6;
            canvas.save();
            canvas.scale(c, c, f7, f8);
            canvas.drawCircle(f7, f8, f6 + this.g, j6c.ym);
            ee0 ee0Var = (ee0) obj;
            ee0Var.a.h0(f5, f2, width, width);
            ee0Var.a.setAlpha((this.i / 255.0f) * g.c());
            ee0Var.a.g(canvas);
            canvas.restore();
        }
        canvas.restore();
    }

    public final void d(List list, boolean z) {
        ee0 ee0Var;
        yi6 yi6Var = this.c;
        if (list == null || list.isEmpty()) {
            yi6Var.m(null, z);
            return;
        }
        if (!z) {
            yi6Var.m(null, false);
        }
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            long n = gl3.n((TLRPC.Peer) it.next());
            ArrayList arrayList2 = this.h;
            int size = arrayList2.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    ee0Var = null;
                    break;
                }
                Object obj = arrayList2.get(i);
                i++;
                ee0Var = (ee0) obj;
                if (ee0Var.c == n) {
                    break;
                }
            }
            if (ee0Var == null) {
                int size2 = arrayList2.size();
                int i2 = 0;
                while (true) {
                    if (i2 >= size2) {
                        ee0Var = null;
                        break;
                    }
                    Object obj2 = arrayList2.get(i2);
                    i2++;
                    ee0Var = (ee0) obj2;
                    if (ee0Var.c == 0) {
                        break;
                    }
                }
            }
            if (ee0Var == null) {
                ee0Var = new ee0(this, this.a);
                arrayList2.add(ee0Var);
            }
            ee0 ee0Var2 = ee0Var;
            ImageReceiver imageReceiver = ee0Var2.a;
            ld0 ld0Var = ee0Var2.b;
            if (ee0Var2.c != n) {
                ee0Var2.c = n;
                TLObject b2 = ep7.s1(this.b).b2(n);
                if (b2 != null) {
                    ld0Var.o(b2);
                    imageReceiver.T(b2, ld0Var, null);
                } else {
                    ld0Var.j(n, "", "", null);
                    imageReceiver.f();
                }
            }
            arrayList.add(ee0Var2);
            if (this.d && !ee0Var2.d) {
                ee0Var2.d = true;
                imageReceiver.H();
            }
        }
        yi6Var.m(arrayList, z);
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        c(canvas);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        return this.i;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return 0;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        this.i = i;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}

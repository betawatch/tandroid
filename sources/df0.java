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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class df0 extends Drawable {
    public final View a;
    public final int b;
    public boolean d;
    public final int e;
    public final int f;
    public final float g;
    public final zj6 c = new zj6(new vv6(this), c93.h, 380);
    public final ArrayList h = new ArrayList();
    public int i = q28.d4;

    public df0(int i, View view, int i2, int i3, float f) {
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
            cf0 cf0Var = (cf0) obj;
            if (cf0Var.c != 0 && !cf0Var.d) {
                cf0Var.d = true;
                cf0Var.a.H();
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
                cf0 cf0Var = (cf0) obj;
                if (cf0Var.d) {
                    cf0Var.d = false;
                    cf0Var.a.J();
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
        zj6 zj6Var = this.c;
        canvas.saveLayer(f, f2, f + zj6Var.d.f.a, f2 + this.e, null);
        for (int size = zj6Var.b.size() - 1; size >= 0; size--) {
            wj6 g = zj6Var.g(size);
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
            canvas.drawCircle(f7, f8, f6 + this.g, fqd.ym);
            cf0 cf0Var = (cf0) obj;
            cf0Var.a.h0(f5, f2, width, width);
            cf0Var.a.setAlpha((this.i / 255.0f) * g.c());
            cf0Var.a.g(canvas);
            canvas.restore();
        }
        canvas.restore();
    }

    public final void d(List list, boolean z) {
        cf0 cf0Var;
        zj6 zj6Var = this.c;
        if (list == null || list.isEmpty()) {
            zj6Var.m(null, z);
            return;
        }
        if (!z) {
            zj6Var.m(null, false);
        }
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            long n = cm3.n((TLRPC.Peer) it.next());
            ArrayList arrayList2 = this.h;
            int size = arrayList2.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    cf0Var = null;
                    break;
                }
                Object obj = arrayList2.get(i);
                i++;
                cf0Var = (cf0) obj;
                if (cf0Var.c == n) {
                    break;
                }
            }
            if (cf0Var == null) {
                int size2 = arrayList2.size();
                int i2 = 0;
                while (true) {
                    if (i2 >= size2) {
                        cf0Var = null;
                        break;
                    }
                    Object obj2 = arrayList2.get(i2);
                    i2++;
                    cf0Var = (cf0) obj2;
                    if (cf0Var.c == 0) {
                        break;
                    }
                }
            }
            if (cf0Var == null) {
                cf0Var = new cf0(this, this.a);
                arrayList2.add(cf0Var);
            }
            cf0 cf0Var2 = cf0Var;
            ImageReceiver imageReceiver = cf0Var2.a;
            je0 je0Var = cf0Var2.b;
            if (cf0Var2.c != n) {
                cf0Var2.c = n;
                TLObject f2 = wp7.w1(this.b).f2(n);
                if (f2 != null) {
                    je0Var.o(f2);
                    imageReceiver.T(f2, je0Var, null);
                } else {
                    je0Var.j(n, "", "", null);
                    imageReceiver.f();
                }
            }
            arrayList.add(cf0Var2);
            if (this.d && !cf0Var2.d) {
                cf0Var2.d = true;
                imageReceiver.H();
            }
        }
        zj6Var.m(arrayList, z);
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

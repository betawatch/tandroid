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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ee0 extends Drawable {
    public final View a;
    public final int b;
    public boolean d;
    public final int e;
    public final int f;
    public final float g;
    public final j86 c = new j86(new yhg(this, 9), q33.h, 380);
    public final ArrayList h = new ArrayList();
    public int i = jq7.d4;

    public ee0(int i, View view, int i2, int i3, float f) {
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
            de0 de0Var = (de0) obj;
            if (de0Var.c != 0 && !de0Var.d) {
                de0Var.d = true;
                de0Var.a.H();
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
                de0 de0Var = (de0) obj;
                if (de0Var.d) {
                    de0Var.d = false;
                    de0Var.a.J();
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
        j86 j86Var = this.c;
        canvas.saveLayer(f, f2, f + j86Var.d.f.a, f2 + this.e, null);
        for (int size = j86Var.b.size() - 1; size >= 0; size--) {
            g86 g = j86Var.g(size);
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
            canvas.drawCircle(f7, f8, f6 + this.g, eve.ym);
            de0 de0Var = (de0) obj;
            de0Var.a.g0(f5, f2, width, width);
            de0Var.a.setAlpha((this.i / 255.0f) * g.c());
            de0Var.a.g(canvas);
            canvas.restore();
        }
        canvas.restore();
    }

    public final void d(List list, boolean z) {
        de0 de0Var;
        j86 j86Var = this.c;
        if (list == null || list.isEmpty()) {
            j86Var.m(null, z);
            return;
        }
        if (!z) {
            j86Var.m(null, false);
        }
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            long n = pth.n((ylc) it.next());
            ArrayList arrayList2 = this.h;
            int size = arrayList2.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    de0Var = null;
                    break;
                }
                Object obj = arrayList2.get(i);
                i++;
                de0Var = (de0) obj;
                if (de0Var.c == n) {
                    break;
                }
            }
            if (de0Var == null) {
                int size2 = arrayList2.size();
                int i2 = 0;
                while (true) {
                    if (i2 >= size2) {
                        de0Var = null;
                        break;
                    }
                    Object obj2 = arrayList2.get(i2);
                    i2++;
                    de0Var = (de0) obj2;
                    if (de0Var.c == 0) {
                        break;
                    }
                }
            }
            if (de0Var == null) {
                de0Var = new de0(this, this.a);
                arrayList2.add(de0Var);
            }
            de0 de0Var2 = de0Var;
            ImageReceiver imageReceiver = de0Var2.a;
            md0 md0Var = de0Var2.b;
            if (de0Var2.c != n) {
                de0Var2.c = n;
                TLObject f2 = rd7.w1(this.b).f2(n);
                if (f2 != null) {
                    md0Var.q(f2);
                    imageReceiver.S(f2, md0Var, null);
                } else {
                    md0Var.j(n, "", "", null);
                    imageReceiver.f();
                }
            }
            arrayList.add(de0Var2);
            if (this.d && !de0Var2.d) {
                de0Var2.d = true;
                imageReceiver.H();
            }
        }
        j86Var.m(arrayList, z);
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

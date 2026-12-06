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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class od0 extends Drawable {
    public final View a;
    public final int b;
    public boolean d;
    public final int e;
    public final int f;
    public final float g;
    public final pb6 c = new pb6(new v35(this, (byte) 8), n63.h, 380);
    public final ArrayList h = new ArrayList();
    public int i = yt7.d4;

    public od0(int i, View view, int i2, int i3, float f) {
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
            nd0 nd0Var = (nd0) obj;
            if (nd0Var.c != 0 && !nd0Var.d) {
                nd0Var.d = true;
                nd0Var.a.I();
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
                nd0 nd0Var = (nd0) obj;
                if (nd0Var.d) {
                    nd0Var.d = false;
                    nd0Var.a.K();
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
        pb6 pb6Var = this.c;
        canvas.saveLayer(f, f2, f + pb6Var.d.f.a, f2 + this.e, null);
        for (int size = pb6Var.b.size() - 1; size >= 0; size--) {
            mb6 i = pb6Var.i(size);
            RectF b = i.b();
            Object obj = i.a;
            float f3 = i.f.a;
            float c = i.c();
            float f4 = b.left + f3;
            float width = b.width() - f3;
            float f5 = f + f4;
            float f6 = width / 2.0f;
            float f7 = f5 + f6;
            float f8 = f2 + f6;
            canvas.save();
            canvas.scale(c, c, f7, f8);
            canvas.drawCircle(f7, f8, f6 + this.g, svb.Em);
            nd0 nd0Var = (nd0) obj;
            nd0Var.a.i0(f5, f2, width, width);
            nd0Var.a.setAlpha((this.i / 255.0f) * i.c());
            nd0Var.a.h(canvas, null);
            canvas.restore();
        }
        canvas.restore();
    }

    public final void d(List list, boolean z) {
        nd0 nd0Var;
        pb6 pb6Var = this.c;
        if (list == null || list.isEmpty()) {
            pb6Var.m(null, z);
            return;
        }
        if (!z) {
            pb6Var.m(null, false);
        }
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            long n = ai3.n((TLRPC.Peer) it.next());
            ArrayList arrayList2 = this.h;
            int size = arrayList2.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    nd0Var = null;
                    break;
                }
                Object obj = arrayList2.get(i);
                i++;
                nd0Var = (nd0) obj;
                if (nd0Var.c == n) {
                    break;
                }
            }
            if (nd0Var == null) {
                int size2 = arrayList2.size();
                int i2 = 0;
                while (true) {
                    if (i2 >= size2) {
                        nd0Var = null;
                        break;
                    }
                    Object obj2 = arrayList2.get(i2);
                    i2++;
                    nd0Var = (nd0) obj2;
                    if (nd0Var.c == 0) {
                        break;
                    }
                }
            }
            if (nd0Var == null) {
                nd0Var = new nd0(this, this.a);
                arrayList2.add(nd0Var);
            }
            nd0 nd0Var2 = nd0Var;
            ImageReceiver imageReceiver = nd0Var2.a;
            uc0 uc0Var = nd0Var2.b;
            if (nd0Var2.c != n) {
                nd0Var2.c = n;
                TLObject b2 = qh7.s1(this.b).b2(n);
                if (b2 != null) {
                    uc0Var.o(b2);
                    imageReceiver.U(b2, uc0Var, null);
                } else {
                    uc0Var.j(n, "", "", null);
                    imageReceiver.f();
                }
            }
            arrayList.add(nd0Var2);
            if (this.d && !nd0Var2.d) {
                nd0Var2.d = true;
                imageReceiver.I();
            }
        }
        pb6Var.m(arrayList, z);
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

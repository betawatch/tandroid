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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class ld0 extends Drawable {
    public final View a;
    public final int b;
    public boolean d;
    public final int e;
    public final int f;
    public final float g;
    public final z86 c = new z86(new p15(this), r53.h, 380);
    public final ArrayList h = new ArrayList();
    public int i = op7.d4;

    public ld0(int i, View view, int i2, int i3, float f) {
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
            kd0 kd0Var = (kd0) obj;
            if (kd0Var.c != 0 && !kd0Var.d) {
                kd0Var.d = true;
                kd0Var.a.I();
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
                kd0 kd0Var = (kd0) obj;
                if (kd0Var.d) {
                    kd0Var.d = false;
                    kd0Var.a.K();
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
        z86 z86Var = this.c;
        canvas.saveLayer(f, f2, f + z86Var.d.f.a, f2 + this.e, null);
        for (int size = z86Var.b.size() - 1; size >= 0; size--) {
            w86 i = z86Var.i(size);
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
            canvas.drawCircle(f7, f8, f6 + this.g, brb.Gm);
            kd0 kd0Var = (kd0) obj;
            kd0Var.a.i0(f5, f2, width, width);
            kd0Var.a.setAlpha((this.i / 255.0f) * i.c());
            kd0Var.a.h(canvas, null);
            canvas.restore();
        }
        canvas.restore();
    }

    public final void d(List list, boolean z) {
        kd0 kd0Var;
        z86 z86Var = this.c;
        if (list == null || list.isEmpty()) {
            z86Var.m(null, z);
            return;
        }
        if (!z) {
            z86Var.m(null, false);
        }
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            long n = fh3.n((TLRPC.Peer) it.next());
            ArrayList arrayList2 = this.h;
            int size = arrayList2.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    kd0Var = null;
                    break;
                }
                Object obj = arrayList2.get(i);
                i++;
                kd0Var = (kd0) obj;
                if (kd0Var.c == n) {
                    break;
                }
            }
            if (kd0Var == null) {
                int size2 = arrayList2.size();
                int i2 = 0;
                while (true) {
                    if (i2 >= size2) {
                        kd0Var = null;
                        break;
                    }
                    Object obj2 = arrayList2.get(i2);
                    i2++;
                    kd0Var = (kd0) obj2;
                    if (kd0Var.c == 0) {
                        break;
                    }
                }
            }
            if (kd0Var == null) {
                kd0Var = new kd0(this, this.a);
                arrayList2.add(kd0Var);
            }
            kd0 kd0Var2 = kd0Var;
            ImageReceiver imageReceiver = kd0Var2.a;
            rc0 rc0Var = kd0Var2.b;
            if (kd0Var2.c != n) {
                kd0Var2.c = n;
                TLObject c2 = ye7.t1(this.b).c2(n);
                if (c2 != null) {
                    rc0Var.o(c2);
                    imageReceiver.U(c2, rc0Var, null);
                } else {
                    rc0Var.j(n, "", "", null);
                    imageReceiver.f();
                }
            }
            arrayList.add(kd0Var2);
            if (this.d && !kd0Var2.d) {
                kd0Var2.d = true;
                imageReceiver.I();
            }
        }
        z86Var.m(arrayList, z);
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

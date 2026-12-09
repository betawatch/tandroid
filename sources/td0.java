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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class td0 extends Drawable {
    public final View a;
    public final int b;
    public boolean d;
    public final int e;
    public final int f;
    public final float g;
    public final uc6 c = new uc6(new a55(this, (byte) 8), t63.h, 380);
    public final ArrayList h = new ArrayList();
    public int i = dv7.d4;

    public td0(int i, View view, int i2, int i3, float f) {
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
            sd0 sd0Var = (sd0) obj;
            if (sd0Var.c != 0 && !sd0Var.d) {
                sd0Var.d = true;
                sd0Var.a.I();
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
                sd0 sd0Var = (sd0) obj;
                if (sd0Var.d) {
                    sd0Var.d = false;
                    sd0Var.a.K();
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
        uc6 uc6Var = this.c;
        canvas.saveLayer(f, f2, f + uc6Var.d.f.a, f2 + this.e, null);
        for (int size = uc6Var.b.size() - 1; size >= 0; size--) {
            rc6 i = uc6Var.i(size);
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
            canvas.drawCircle(f7, f8, f6 + this.g, nwb.Em);
            sd0 sd0Var = (sd0) obj;
            sd0Var.a.i0(f5, f2, width, width);
            sd0Var.a.setAlpha((this.i / 255.0f) * i.c());
            sd0Var.a.h(canvas, null);
            canvas.restore();
        }
        canvas.restore();
    }

    public final void d(List list, boolean z) {
        sd0 sd0Var;
        uc6 uc6Var = this.c;
        if (list == null || list.isEmpty()) {
            uc6Var.m(null, z);
            return;
        }
        if (!z) {
            uc6Var.m(null, false);
        }
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            long n = gi3.n((TLRPC.Peer) it.next());
            ArrayList arrayList2 = this.h;
            int size = arrayList2.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    sd0Var = null;
                    break;
                }
                Object obj = arrayList2.get(i);
                i++;
                sd0Var = (sd0) obj;
                if (sd0Var.c == n) {
                    break;
                }
            }
            if (sd0Var == null) {
                int size2 = arrayList2.size();
                int i2 = 0;
                while (true) {
                    if (i2 >= size2) {
                        sd0Var = null;
                        break;
                    }
                    Object obj2 = arrayList2.get(i2);
                    i2++;
                    sd0Var = (sd0) obj2;
                    if (sd0Var.c == 0) {
                        break;
                    }
                }
            }
            if (sd0Var == null) {
                sd0Var = new sd0(this, this.a);
                arrayList2.add(sd0Var);
            }
            sd0 sd0Var2 = sd0Var;
            ImageReceiver imageReceiver = sd0Var2.a;
            zc0 zc0Var = sd0Var2.b;
            if (sd0Var2.c != n) {
                sd0Var2.c = n;
                TLObject b2 = xi7.s1(this.b).b2(n);
                if (b2 != null) {
                    zc0Var.o(b2);
                    imageReceiver.U(b2, zc0Var, null);
                } else {
                    zc0Var.j(n, "", "", null);
                    imageReceiver.f();
                }
            }
            arrayList.add(sd0Var2);
            if (this.d && !sd0Var2.d) {
                sd0Var2.d = true;
                imageReceiver.I();
            }
        }
        uc6Var.m(arrayList, z);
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

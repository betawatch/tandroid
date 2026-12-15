// default package

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class qdb extends Drawable {
    public final int a;
    public final int b;
    public final qm[] c;
    public final boolean e;
    public int d = sv7.d4;
    public final RectF f = new RectF();
    public boolean g = false;

    public qdb(int i, ArrayList arrayList, boolean z) {
        this.e = z;
        int max = (int) Math.max(1.0d, Math.sqrt(arrayList.size()));
        this.a = max;
        int min = Math.min(max * max, arrayList.size());
        this.b = min;
        this.c = new qm[min];
        if (!arrayList.isEmpty()) {
            bb7.J2((TLRPC.Document) arrayList.get(0));
        }
        int i2 = max < 2 ? 1 : 0;
        for (int i3 = 0; i3 < this.b; i3++) {
            this.c[i3] = qm.l(i, i2, (TLRPC.Document) arrayList.get(i3));
        }
    }

    public final void a(yd2 yd2Var) {
        for (int i = 0; i < this.b; i++) {
            this.c[i].o(yd2Var);
        }
    }

    public final boolean b(ArrayList arrayList) {
        qm[] qmVarArr = this.c;
        if (qmVarArr.length == arrayList.size()) {
            for (int i = 0; i < qmVarArr.length; i++) {
                TLRPC.Document document = qmVarArr[i].e;
                if ((document == null ? 0L : document.id) == ((TLRPC.Document) arrayList.get(i)).id) {
                }
            }
            return true;
        }
        return false;
    }

    public final void c() {
        this.g = false;
    }

    public final void d() {
        this.g = true;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        qm qmVar;
        if (this.d <= 0) {
            return;
        }
        Rect bounds = getBounds();
        RectF rectF = this.f;
        rectF.set(bounds);
        float centerX = rectF.centerX() - (bm.M(48.0f) / 2.0f);
        float centerY = rectF.centerY() - (bm.M(48.0f) / 2.0f);
        int M = bm.M(48.0f);
        int i = this.a;
        float f = M / i;
        float M2 = bm.M(48.0f) / i;
        canvas.save();
        canvas.clipRect(centerX, centerY, bm.M(48.0f) + centerX, bm.M(48.0f) + centerY);
        for (int i2 = 0; i2 < i; i2++) {
            for (int i3 = 0; i3 < i; i3++) {
                int i4 = (i2 * i) + i3;
                if (i4 >= 0) {
                    qm[] qmVarArr = this.c;
                    if (i4 < qmVarArr.length && (qmVar = qmVarArr[i4]) != null) {
                        qmVar.setBounds((int) ((i3 * f) + centerX), (int) ((i2 * M2) + centerY), (int) (((i3 + 1) * f) + centerX), (int) (((i2 + 1) * M2) + centerY));
                        qmVarArr[i4].setAlpha(this.d);
                        qmVarArr[i4].setColorFilter(this.e ? eyb.q3 : eyb.p3);
                        qmVarArr[i4].draw(canvas);
                    }
                }
            }
        }
        canvas.restore();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return bm.M(48.0f);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return bm.M(48.0f);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -2;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        this.d = i;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}

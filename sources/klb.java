// default package

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class klb extends Drawable {
    public final int a;
    public final int b;
    public final rm[] c;
    public final boolean e;
    public int d = v18.d4;
    public final RectF f = new RectF();
    public boolean g = false;

    public klb(int i, ArrayList arrayList, boolean z) {
        this.e = z;
        int max = (int) Math.max(1.0d, Math.sqrt(arrayList.size()));
        this.a = max;
        int min = Math.min(max * max, arrayList.size());
        this.b = min;
        this.c = new rm[min];
        if (!arrayList.isEmpty()) {
            ug7.M2((TLRPC.Document) arrayList.get(0));
        }
        int i2 = max < 2 ? 1 : 0;
        for (int i3 = 0; i3 < this.b; i3++) {
            this.c[i3] = rm.l(i, i2, (TLRPC.Document) arrayList.get(i3));
        }
    }

    public final void a(bf2 bf2Var) {
        for (int i = 0; i < this.b; i++) {
            this.c[i].o(bf2Var);
        }
    }

    public final boolean b(ArrayList arrayList) {
        rm[] rmVarArr = this.c;
        if (rmVarArr.length == arrayList.size()) {
            for (int i = 0; i < rmVarArr.length; i++) {
                TLRPC.Document document = rmVarArr[i].e;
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
        rm rmVar;
        if (this.d <= 0) {
            return;
        }
        Rect bounds = getBounds();
        RectF rectF = this.f;
        rectF.set(bounds);
        float centerX = rectF.centerX() - (cm.M(48.0f) / 2.0f);
        float centerY = rectF.centerY() - (cm.M(48.0f) / 2.0f);
        int M = cm.M(48.0f);
        int i = this.a;
        float f = M / i;
        float M2 = cm.M(48.0f) / i;
        canvas.save();
        canvas.clipRect(centerX, centerY, cm.M(48.0f) + centerX, cm.M(48.0f) + centerY);
        for (int i2 = 0; i2 < i; i2++) {
            for (int i3 = 0; i3 < i; i3++) {
                int i4 = (i2 * i) + i3;
                if (i4 >= 0) {
                    rm[] rmVarArr = this.c;
                    if (i4 < rmVarArr.length && (rmVar = rmVarArr[i4]) != null) {
                        rmVar.setBounds((int) ((i3 * f) + centerX), (int) ((i2 * M2) + centerY), (int) (((i3 + 1) * f) + centerX), (int) (((i2 + 1) * M2) + centerY));
                        rmVarArr[i4].setAlpha(this.d);
                        rmVarArr[i4].setColorFilter(this.e ? j6c.q3 : j6c.p3);
                        rmVarArr[i4].draw(canvas);
                    }
                }
            }
        }
        canvas.restore();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return cm.M(48.0f);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return cm.M(48.0f);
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

// default package

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class cmb extends Drawable {
    public final int a;
    public final int b;
    public final pn[] c;
    public final boolean e;
    public int d = q28.d4;
    public final RectF f = new RectF();
    public boolean g = false;

    public cmb(int i, ArrayList arrayList, boolean z) {
        this.e = z;
        int max = (int) Math.max(1.0d, Math.sqrt(arrayList.size()));
        this.a = max;
        int min = Math.min(max * max, arrayList.size());
        this.b = min;
        this.c = new pn[min];
        if (!arrayList.isEmpty()) {
            hh7.R2((TLRPC.Document) arrayList.get(0));
        }
        int i2 = max < 2 ? 1 : 0;
        for (int i3 = 0; i3 < this.b; i3++) {
            this.c[i3] = pn.l(i, i2, (TLRPC.Document) arrayList.get(i3));
        }
    }

    public final void a(vf2 vf2Var) {
        for (int i = 0; i < this.b; i++) {
            this.c[i].o(vf2Var);
        }
    }

    public final boolean b(ArrayList arrayList) {
        pn[] pnVarArr = this.c;
        if (pnVarArr.length == arrayList.size()) {
            for (int i = 0; i < pnVarArr.length; i++) {
                TLRPC.Document document = pnVarArr[i].e;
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
        pn pnVar;
        if (this.d <= 0) {
            return;
        }
        Rect bounds = getBounds();
        RectF rectF = this.f;
        rectF.set(bounds);
        float centerX = rectF.centerX() - (an.M(48.0f) / 2.0f);
        float centerY = rectF.centerY() - (an.M(48.0f) / 2.0f);
        int M = an.M(48.0f);
        int i = this.a;
        float f = M / i;
        float M2 = an.M(48.0f) / i;
        canvas.save();
        canvas.clipRect(centerX, centerY, an.M(48.0f) + centerX, an.M(48.0f) + centerY);
        for (int i2 = 0; i2 < i; i2++) {
            for (int i3 = 0; i3 < i; i3++) {
                int i4 = (i2 * i) + i3;
                if (i4 >= 0) {
                    pn[] pnVarArr = this.c;
                    if (i4 < pnVarArr.length && (pnVar = pnVarArr[i4]) != null) {
                        pnVar.setBounds((int) ((i3 * f) + centerX), (int) ((i2 * M2) + centerY), (int) (((i3 + 1) * f) + centerX), (int) (((i2 + 1) * M2) + centerY));
                        pnVarArr[i4].setAlpha(this.d);
                        pnVarArr[i4].setColorFilter(this.e ? fqd.q3 : fqd.p3);
                        pnVarArr[i4].draw(canvas);
                    }
                }
            }
        }
        canvas.restore();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return an.M(48.0f);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return an.M(48.0f);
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

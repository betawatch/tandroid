// default package

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class l1b extends Drawable {
    public final int a;
    public final int b;
    public final en[] c;
    public final boolean e;
    public int d = jq7.d4;
    public final RectF f = new RectF();
    public boolean g = false;

    public l1b(int i, ArrayList arrayList, boolean z) {
        this.e = z;
        int max = (int) Math.max(1.0d, Math.sqrt(arrayList.size()));
        this.a = max;
        int min = Math.min(max * max, arrayList.size());
        this.b = min;
        this.c = new en[min];
        if (!arrayList.isEmpty()) {
            n57.T2((dsb) arrayList.get(0));
        }
        int i2 = max < 2 ? 1 : 0;
        for (int i3 = 0; i3 < this.b; i3++) {
            this.c[i3] = en.l(i, i2, (dsb) arrayList.get(i3));
        }
    }

    public final void a(nb2 nb2Var) {
        for (int i = 0; i < this.b; i++) {
            this.c[i].o(nb2Var);
        }
    }

    public final boolean b(ArrayList arrayList) {
        en[] enVarArr = this.c;
        if (enVarArr.length == arrayList.size()) {
            for (int i = 0; i < enVarArr.length; i++) {
                dsb dsbVar = enVarArr[i].e;
                if ((dsbVar == null ? 0L : dsbVar.id) == ((dsb) arrayList.get(i)).id) {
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
        en enVar;
        if (this.d <= 0) {
            return;
        }
        Rect bounds = getBounds();
        RectF rectF = this.f;
        rectF.set(bounds);
        float centerX = rectF.centerX() - (pm.M(48.0f) / 2.0f);
        float centerY = rectF.centerY() - (pm.M(48.0f) / 2.0f);
        int M = pm.M(48.0f);
        int i = this.a;
        float f = M / i;
        float M2 = pm.M(48.0f) / i;
        canvas.save();
        canvas.clipRect(centerX, centerY, pm.M(48.0f) + centerX, pm.M(48.0f) + centerY);
        for (int i2 = 0; i2 < i; i2++) {
            for (int i3 = 0; i3 < i; i3++) {
                int i4 = (i2 * i) + i3;
                if (i4 >= 0) {
                    en[] enVarArr = this.c;
                    if (i4 < enVarArr.length && (enVar = enVarArr[i4]) != null) {
                        enVar.setBounds((int) ((i3 * f) + centerX), (int) ((i2 * M2) + centerY), (int) (((i3 + 1) * f) + centerX), (int) (((i2 + 1) * M2) + centerY));
                        enVarArr[i4].setAlpha(this.d);
                        enVarArr[i4].setColorFilter(this.e ? eve.q3 : eve.p3);
                        enVarArr[i4].draw(canvas);
                    }
                }
            }
        }
        canvas.restore();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return pm.M(48.0f);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return pm.M(48.0f);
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

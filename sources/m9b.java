// default package

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class m9b extends Drawable {
    public final int a;
    public final int b;
    public final dm[] c;
    public final boolean e;
    public int d = es7.d4;
    public final RectF f = new RectF();
    public boolean g = false;

    public m9b(int i, ArrayList arrayList, boolean z) {
        this.e = z;
        int max = (int) Math.max(1.0d, Math.sqrt(arrayList.size()));
        this.a = max;
        int min = Math.min(max * max, arrayList.size());
        this.b = min;
        this.c = new dm[min];
        if (!arrayList.isEmpty()) {
            t87.H2((TLRPC.Document) arrayList.get(0));
        }
        int i2 = max < 2 ? 1 : 0;
        for (int i3 = 0; i3 < this.b; i3++) {
            this.c[i3] = dm.l(i, i2, (TLRPC.Document) arrayList.get(i3));
        }
    }

    public final void a(ld2 ld2Var) {
        for (int i = 0; i < this.b; i++) {
            this.c[i].o(ld2Var);
        }
    }

    public final boolean b(ArrayList arrayList) {
        dm[] dmVarArr = this.c;
        if (dmVarArr.length == arrayList.size()) {
            for (int i = 0; i < dmVarArr.length; i++) {
                TLRPC.Document document = dmVarArr[i].e;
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
        dm dmVar;
        if (this.d <= 0) {
            return;
        }
        Rect bounds = getBounds();
        RectF rectF = this.f;
        rectF.set(bounds);
        float centerX = rectF.centerX() - (ol.M(48.0f) / 2.0f);
        float centerY = rectF.centerY() - (ol.M(48.0f) / 2.0f);
        int M = ol.M(48.0f);
        int i = this.a;
        float f = M / i;
        float M2 = ol.M(48.0f) / i;
        canvas.save();
        canvas.clipRect(centerX, centerY, ol.M(48.0f) + centerX, ol.M(48.0f) + centerY);
        for (int i2 = 0; i2 < i; i2++) {
            for (int i3 = 0; i3 < i; i3++) {
                int i4 = (i2 * i) + i3;
                if (i4 >= 0) {
                    dm[] dmVarArr = this.c;
                    if (i4 < dmVarArr.length && (dmVar = dmVarArr[i4]) != null) {
                        dmVar.setBounds((int) ((i3 * f) + centerX), (int) ((i2 * M2) + centerY), (int) (((i3 + 1) * f) + centerX), (int) (((i2 + 1) * M2) + centerY));
                        dmVarArr[i4].setAlpha(this.d);
                        dmVarArr[i4].setColorFilter(this.e ? xtb.w3 : xtb.v3);
                        dmVarArr[i4].draw(canvas);
                    }
                }
            }
        }
        canvas.restore();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return ol.M(48.0f);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return ol.M(48.0f);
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

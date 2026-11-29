// default package

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class o6b extends Drawable {
    public final int a;
    public final int b;
    public final wm[] c;
    public final boolean e;
    public int d = op7.d4;
    public final RectF f = new RectF();
    public boolean g = false;

    public o6b(int i, ArrayList arrayList, boolean z) {
        this.e = z;
        int max = (int) Math.max(1.0d, Math.sqrt(arrayList.size()));
        this.a = max;
        int min = Math.min(max * max, arrayList.size());
        this.b = min;
        this.c = new wm[min];
        if (!arrayList.isEmpty()) {
            s67.H2((TLRPC.Document) arrayList.get(0));
        }
        int i2 = max < 2 ? 1 : 0;
        for (int i3 = 0; i3 < this.b; i3++) {
            this.c[i3] = wm.l(i, i2, (TLRPC.Document) arrayList.get(i3));
        }
    }

    public final void a(bd2 bd2Var) {
        for (int i = 0; i < this.b; i++) {
            this.c[i].o(bd2Var);
        }
    }

    public final boolean b(ArrayList arrayList) {
        wm[] wmVarArr = this.c;
        if (wmVarArr.length == arrayList.size()) {
            for (int i = 0; i < wmVarArr.length; i++) {
                TLRPC.Document document = wmVarArr[i].e;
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
        wm wmVar;
        if (this.d <= 0) {
            return;
        }
        Rect bounds = getBounds();
        RectF rectF = this.f;
        rectF.set(bounds);
        float centerX = rectF.centerX() - (hm.L(48.0f) / 2.0f);
        float centerY = rectF.centerY() - (hm.L(48.0f) / 2.0f);
        int L = hm.L(48.0f);
        int i = this.a;
        float f = L / i;
        float L2 = hm.L(48.0f) / i;
        canvas.save();
        canvas.clipRect(centerX, centerY, hm.L(48.0f) + centerX, hm.L(48.0f) + centerY);
        for (int i2 = 0; i2 < i; i2++) {
            for (int i3 = 0; i3 < i; i3++) {
                int i4 = (i2 * i) + i3;
                if (i4 >= 0) {
                    wm[] wmVarArr = this.c;
                    if (i4 < wmVarArr.length && (wmVar = wmVarArr[i4]) != null) {
                        wmVar.setBounds((int) ((i3 * f) + centerX), (int) ((i2 * L2) + centerY), (int) (((i3 + 1) * f) + centerX), (int) (((i2 + 1) * L2) + centerY));
                        wmVarArr[i4].setAlpha(this.d);
                        wmVarArr[i4].setColorFilter(this.e ? brb.w3 : brb.v3);
                        wmVarArr[i4].draw(canvas);
                    }
                }
            }
        }
        canvas.restore();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return hm.L(48.0f);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return hm.L(48.0f);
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

// default package

import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class dd2 extends jd2 {
    public final /* synthetic */ boolean d;
    public final /* synthetic */ ld2 e;

    /* JADX WARN: Multi-variable type inference failed */
    public dd2(ld2 ld2Var, int i) {
        this.e = ld2Var;
        this.d = i;
    }

    @Override // jd2
    public final void a() {
        k87 k87Var;
        rd2 rd2Var;
        Rect bounds = getBounds();
        float f = bounds.left;
        float f2 = bounds.top;
        float f3 = bounds.right;
        float f4 = bounds.bottom;
        RectF rectF = this.b;
        rectF.set(f, f2, f3, f4);
        this.c.rewind();
        ld2 ld2Var = this.e;
        int[] iArr = ld2Var.L2;
        boolean z = this.d;
        int i = iArr[z ? 1 : 0];
        if (i == 3 || i == 4) {
            this.c.addCircle(rectF.centerX(), rectF.centerY(), ol.M(iArr[z ? 1 : 0] == 3 ? 16.0f : 20.0f), Path.Direction.CW);
            return;
        }
        if (i != 2) {
            float M = i == 0 ? ol.M(6.0f) : 0.0f;
            this.c.addRoundRect(rectF, M, M, Path.Direction.CW);
            return;
        }
        s87 s87Var = ld2Var.T5;
        boolean z2 = s87Var != null && s87Var.O3();
        for (int i2 = 0; i2 < 4; i2++) {
            if (!ld2Var.E2) {
                if (i2 == (z2 ? 3 : 2)) {
                    float[] fArr = ld2.Md;
                    int i3 = i2 << 1;
                    float M2 = ol.M(lka.T0);
                    fArr[i3 + 1] = M2;
                    fArr[i3] = M2;
                } else if (((ld2Var.F6 && ld2Var.M == null) || ld2Var.G) && (i2 == 2 || i2 == 3)) {
                    float[] fArr2 = ld2.Md;
                    int i4 = i2 << 1;
                    int i5 = i4 + 1;
                    float M3 = ol.M(ld2Var.G ? Math.min(5, lka.T0) : lka.T0);
                    fArr2[i5] = M3;
                    fArr2[i4] = M3;
                }
            }
            float[] fArr3 = ld2.Md;
            int i6 = i2 << 1;
            fArr3[i6 + 1] = 0.0f;
            fArr3[i6] = 0.0f;
        }
        if (z2 || ld2Var.K || (k87Var = ld2Var.M) != null || (k87Var != null && ((rd2Var = ld2Var.x2) == null || !rd2Var.b))) {
            this.c.addRoundRect(rectF, ld2.Md, Path.Direction.CW);
        } else {
            this.c.moveTo(rectF.left + ol.M(6.0f), rectF.top);
            this.c.lineTo(rectF.left + ol.M(6.0f), (rectF.bottom - ol.M(6.0f)) - ol.M(5.0f));
            RectF rectF2 = ol.P;
            rectF2.set(rectF.left + ol.M(-7.0f), rectF.bottom - ol.M(23.0f), rectF.left + ol.M(6.0f), rectF.bottom);
            this.c.arcTo(rectF2, 0.0f, 83.0f, false);
            float f5 = rectF.right;
            float[] fArr4 = ld2.Md;
            float f6 = f5 - (fArr4[4] * 2.0f);
            float f7 = rectF.bottom;
            rectF2.set(f6, f7 - (fArr4[5] * 2.0f), f5, f7);
            this.c.arcTo(rectF2, 90.0f, -90.0f, false);
            this.c.lineTo(rectF.right, rectF.top);
            this.c.close();
        }
        this.c.close();
    }
}

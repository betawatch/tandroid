// default package

import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class ed2 extends kd2 {
    public final /* synthetic */ boolean d;
    public final /* synthetic */ md2 e;

    /* JADX WARN: Multi-variable type inference failed */
    public ed2(md2 md2Var, int i) {
        this.e = md2Var;
        this.d = i;
    }

    @Override // kd2
    public final void a() {
        m87 m87Var;
        sd2 sd2Var;
        Rect bounds = getBounds();
        float f = bounds.left;
        float f2 = bounds.top;
        float f3 = bounds.right;
        float f4 = bounds.bottom;
        RectF rectF = this.b;
        rectF.set(f, f2, f3, f4);
        this.c.rewind();
        md2 md2Var = this.e;
        int[] iArr = md2Var.L2;
        boolean z = this.d;
        int i = iArr[z ? 1 : 0];
        if (i == 3 || i == 4) {
            this.c.addCircle(rectF.centerX(), rectF.centerY(), pl.M(iArr[z ? 1 : 0] == 3 ? 16.0f : 20.0f), Path.Direction.CW);
            return;
        }
        if (i != 2) {
            float M = i == 0 ? pl.M(6.0f) : 0.0f;
            this.c.addRoundRect(rectF, M, M, Path.Direction.CW);
            return;
        }
        u87 u87Var = md2Var.T5;
        boolean z2 = u87Var != null && u87Var.P3();
        for (int i2 = 0; i2 < 4; i2++) {
            if (!md2Var.E2) {
                if (i2 == (z2 ? 3 : 2)) {
                    float[] fArr = md2.Md;
                    int i3 = i2 << 1;
                    float M2 = pl.M(mka.T0);
                    fArr[i3 + 1] = M2;
                    fArr[i3] = M2;
                } else if (((md2Var.F6 && md2Var.M == null) || md2Var.G) && (i2 == 2 || i2 == 3)) {
                    float[] fArr2 = md2.Md;
                    int i4 = i2 << 1;
                    int i5 = i4 + 1;
                    float M3 = pl.M(md2Var.G ? Math.min(5, mka.T0) : mka.T0);
                    fArr2[i5] = M3;
                    fArr2[i4] = M3;
                }
            }
            float[] fArr3 = md2.Md;
            int i6 = i2 << 1;
            fArr3[i6 + 1] = 0.0f;
            fArr3[i6] = 0.0f;
        }
        if (z2 || md2Var.K || (m87Var = md2Var.M) != null || (m87Var != null && ((sd2Var = md2Var.x2) == null || !sd2Var.b))) {
            this.c.addRoundRect(rectF, md2.Md, Path.Direction.CW);
        } else {
            this.c.moveTo(rectF.left + pl.M(6.0f), rectF.top);
            this.c.lineTo(rectF.left + pl.M(6.0f), (rectF.bottom - pl.M(6.0f)) - pl.M(5.0f));
            RectF rectF2 = pl.P;
            rectF2.set(rectF.left + pl.M(-7.0f), rectF.bottom - pl.M(23.0f), rectF.left + pl.M(6.0f), rectF.bottom);
            this.c.arcTo(rectF2, 0.0f, 83.0f, false);
            float f5 = rectF.right;
            float[] fArr4 = md2.Md;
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

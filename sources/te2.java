// default package

import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class te2 extends ze2 {
    public final /* synthetic */ boolean d;
    public final /* synthetic */ bf2 e;

    /* JADX WARN: Multi-variable type inference failed */
    public te2(bf2 bf2Var, int i) {
        this.e = bf2Var;
        this.d = i;
    }

    @Override // ze2
    public final void a() {
        mg7 mg7Var;
        hf2 hf2Var;
        Rect bounds = getBounds();
        float f = bounds.left;
        float f2 = bounds.top;
        float f3 = bounds.right;
        float f4 = bounds.bottom;
        RectF rectF = this.b;
        rectF.set(f, f2, f3, f4);
        this.c.rewind();
        bf2 bf2Var = this.e;
        int[] iArr = bf2Var.O2;
        boolean z = this.d;
        int i = iArr[z ? 1 : 0];
        if (i == 3 || i == 4) {
            this.c.addCircle(rectF.centerX(), rectF.centerY(), cm.M(iArr[z ? 1 : 0] == 3 ? 16.0f : 20.0f), Path.Direction.CW);
            return;
        }
        if (i != 2) {
            float M = i == 0 ? cm.M(6.0f) : 0.0f;
            this.c.addRoundRect(rectF, M, M, Path.Direction.CW);
            return;
        }
        ug7 ug7Var = bf2Var.W5;
        boolean z2 = ug7Var != null && ug7Var.T3();
        for (int i2 = 0; i2 < 4; i2++) {
            if (!bf2Var.H2) {
                if (i2 == (z2 ? 3 : 2)) {
                    float[] fArr = bf2.ne;
                    int i3 = i2 << 1;
                    float M2 = cm.M(hwa.U0);
                    fArr[i3 + 1] = M2;
                    fArr[i3] = M2;
                } else if (((bf2Var.I6 && bf2Var.O == null) || bf2Var.I) && (i2 == 2 || i2 == 3)) {
                    float[] fArr2 = bf2.ne;
                    int i4 = i2 << 1;
                    int i5 = i4 + 1;
                    float M3 = cm.M(bf2Var.I ? Math.min(5, hwa.U0) : hwa.U0);
                    fArr2[i5] = M3;
                    fArr2[i4] = M3;
                }
            }
            float[] fArr3 = bf2.ne;
            int i6 = i2 << 1;
            fArr3[i6 + 1] = 0.0f;
            fArr3[i6] = 0.0f;
        }
        if (z2 || bf2Var.M || (mg7Var = bf2Var.O) != null || (mg7Var != null && ((hf2Var = bf2Var.A2) == null || !hf2Var.b))) {
            this.c.addRoundRect(rectF, bf2.ne, Path.Direction.CW);
        } else {
            this.c.moveTo(rectF.left + cm.M(6.0f), rectF.top);
            this.c.lineTo(rectF.left + cm.M(6.0f), (rectF.bottom - cm.M(6.0f)) - cm.M(5.0f));
            RectF rectF2 = cm.P;
            rectF2.set(rectF.left + cm.M(-7.0f), rectF.bottom - cm.M(23.0f), rectF.left + cm.M(6.0f), rectF.bottom);
            this.c.arcTo(rectF2, 0.0f, 83.0f, false);
            float f5 = rectF.right;
            float[] fArr4 = bf2.ne;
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

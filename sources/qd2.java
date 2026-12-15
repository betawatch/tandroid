// default package

import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class qd2 extends wd2 {
    public final /* synthetic */ boolean d;
    public final /* synthetic */ yd2 e;

    /* JADX WARN: Multi-variable type inference failed */
    public qd2(yd2 yd2Var, int i) {
        this.e = yd2Var;
        this.d = i;
    }

    @Override // wd2
    public final void a() {
        va7 va7Var;
        ee2 ee2Var;
        Rect bounds = getBounds();
        float f = bounds.left;
        float f2 = bounds.top;
        float f3 = bounds.right;
        float f4 = bounds.bottom;
        RectF rectF = this.b;
        rectF.set(f, f2, f3, f4);
        this.c.rewind();
        yd2 yd2Var = this.e;
        int[] iArr = yd2Var.L2;
        boolean z = this.d;
        int i = iArr[z ? 1 : 0];
        if (i == 3 || i == 4) {
            this.c.addCircle(rectF.centerX(), rectF.centerY(), bm.M(iArr[z ? 1 : 0] == 3 ? 16.0f : 20.0f), Path.Direction.CW);
            return;
        }
        if (i != 2) {
            float M = i == 0 ? bm.M(6.0f) : 0.0f;
            this.c.addRoundRect(rectF, M, M, Path.Direction.CW);
            return;
        }
        db7 db7Var = yd2Var.T5;
        boolean z2 = db7Var != null && db7Var.Q3();
        for (int i2 = 0; i2 < 4; i2++) {
            if (!yd2Var.E2) {
                if (i2 == (z2 ? 3 : 2)) {
                    float[] fArr = yd2.ge;
                    int i3 = i2 << 1;
                    float M2 = bm.M(joa.U0);
                    fArr[i3 + 1] = M2;
                    fArr[i3] = M2;
                } else if (((yd2Var.F6 && yd2Var.L == null) || yd2Var.F) && (i2 == 2 || i2 == 3)) {
                    float[] fArr2 = yd2.ge;
                    int i4 = i2 << 1;
                    int i5 = i4 + 1;
                    float M3 = bm.M(yd2Var.F ? Math.min(5, joa.U0) : joa.U0);
                    fArr2[i5] = M3;
                    fArr2[i4] = M3;
                }
            }
            float[] fArr3 = yd2.ge;
            int i6 = i2 << 1;
            fArr3[i6 + 1] = 0.0f;
            fArr3[i6] = 0.0f;
        }
        if (z2 || yd2Var.J || (va7Var = yd2Var.L) != null || (va7Var != null && ((ee2Var = yd2Var.x2) == null || !ee2Var.b))) {
            this.c.addRoundRect(rectF, yd2.ge, Path.Direction.CW);
        } else {
            this.c.moveTo(rectF.left + bm.M(6.0f), rectF.top);
            this.c.lineTo(rectF.left + bm.M(6.0f), (rectF.bottom - bm.M(6.0f)) - bm.M(5.0f));
            RectF rectF2 = bm.P;
            rectF2.set(rectF.left + bm.M(-7.0f), rectF.bottom - bm.M(23.0f), rectF.left + bm.M(6.0f), rectF.bottom);
            this.c.arcTo(rectF2, 0.0f, 83.0f, false);
            float f5 = rectF.right;
            float[] fArr4 = yd2.ge;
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

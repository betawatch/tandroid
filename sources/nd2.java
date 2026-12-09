// default package

import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class nd2 extends td2 {
    public final /* synthetic */ boolean d;
    public final /* synthetic */ vd2 e;

    /* JADX WARN: Multi-variable type inference failed */
    public nd2(vd2 vd2Var, int i) {
        this.e = vd2Var;
        this.d = i;
    }

    @Override // td2
    public final void a() {
        ha7 ha7Var;
        be2 be2Var;
        Rect bounds = getBounds();
        float f = bounds.left;
        float f2 = bounds.top;
        float f3 = bounds.right;
        float f4 = bounds.bottom;
        RectF rectF = this.b;
        rectF.set(f, f2, f3, f4);
        this.c.rewind();
        vd2 vd2Var = this.e;
        int[] iArr = vd2Var.K2;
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
        pa7 pa7Var = vd2Var.S5;
        boolean z2 = pa7Var != null && pa7Var.P3();
        for (int i2 = 0; i2 < 4; i2++) {
            if (!vd2Var.D2) {
                if (i2 == (z2 ? 3 : 2)) {
                    float[] fArr = vd2.Kd;
                    int i3 = i2 << 1;
                    float M2 = bm.M(bna.T0);
                    fArr[i3 + 1] = M2;
                    fArr[i3] = M2;
                } else if (((vd2Var.E6 && vd2Var.L == null) || vd2Var.F) && (i2 == 2 || i2 == 3)) {
                    float[] fArr2 = vd2.Kd;
                    int i4 = i2 << 1;
                    int i5 = i4 + 1;
                    float M3 = bm.M(vd2Var.F ? Math.min(5, bna.T0) : bna.T0);
                    fArr2[i5] = M3;
                    fArr2[i4] = M3;
                }
            }
            float[] fArr3 = vd2.Kd;
            int i6 = i2 << 1;
            fArr3[i6 + 1] = 0.0f;
            fArr3[i6] = 0.0f;
        }
        if (z2 || vd2Var.J || (ha7Var = vd2Var.L) != null || (ha7Var != null && ((be2Var = vd2Var.w2) == null || !be2Var.b))) {
            this.c.addRoundRect(rectF, vd2.Kd, Path.Direction.CW);
        } else {
            this.c.moveTo(rectF.left + bm.M(6.0f), rectF.top);
            this.c.lineTo(rectF.left + bm.M(6.0f), (rectF.bottom - bm.M(6.0f)) - bm.M(5.0f));
            RectF rectF2 = bm.P;
            rectF2.set(rectF.left + bm.M(-7.0f), rectF.bottom - bm.M(23.0f), rectF.left + bm.M(6.0f), rectF.bottom);
            this.c.arcTo(rectF2, 0.0f, 83.0f, false);
            float f5 = rectF.right;
            float[] fArr4 = vd2.Kd;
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

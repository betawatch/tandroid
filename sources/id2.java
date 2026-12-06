// default package

import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class id2 extends od2 {
    public final /* synthetic */ boolean d;
    public final /* synthetic */ qd2 e;

    /* JADX WARN: Multi-variable type inference failed */
    public id2(qd2 qd2Var, int i) {
        this.e = qd2Var;
        this.d = i;
    }

    @Override // od2
    public final void a() {
        c97 c97Var;
        wd2 wd2Var;
        Rect bounds = getBounds();
        float f = bounds.left;
        float f2 = bounds.top;
        float f3 = bounds.right;
        float f4 = bounds.bottom;
        RectF rectF = this.b;
        rectF.set(f, f2, f3, f4);
        this.c.rewind();
        qd2 qd2Var = this.e;
        int[] iArr = qd2Var.K2;
        boolean z = this.d;
        int i = iArr[z ? 1 : 0];
        if (i == 3 || i == 4) {
            this.c.addCircle(rectF.centerX(), rectF.centerY(), ul.M(iArr[z ? 1 : 0] == 3 ? 16.0f : 20.0f), Path.Direction.CW);
            return;
        }
        if (i != 2) {
            float M = i == 0 ? ul.M(6.0f) : 0.0f;
            this.c.addRoundRect(rectF, M, M, Path.Direction.CW);
            return;
        }
        k97 k97Var = qd2Var.S5;
        boolean z2 = k97Var != null && k97Var.P3();
        for (int i2 = 0; i2 < 4; i2++) {
            if (!qd2Var.D2) {
                if (i2 == (z2 ? 3 : 2)) {
                    float[] fArr = qd2.Kd;
                    int i3 = i2 << 1;
                    float M2 = ul.M(fma.T0);
                    fArr[i3 + 1] = M2;
                    fArr[i3] = M2;
                } else if (((qd2Var.E6 && qd2Var.L == null) || qd2Var.F) && (i2 == 2 || i2 == 3)) {
                    float[] fArr2 = qd2.Kd;
                    int i4 = i2 << 1;
                    int i5 = i4 + 1;
                    float M3 = ul.M(qd2Var.F ? Math.min(5, fma.T0) : fma.T0);
                    fArr2[i5] = M3;
                    fArr2[i4] = M3;
                }
            }
            float[] fArr3 = qd2.Kd;
            int i6 = i2 << 1;
            fArr3[i6 + 1] = 0.0f;
            fArr3[i6] = 0.0f;
        }
        if (z2 || qd2Var.J || (c97Var = qd2Var.L) != null || (c97Var != null && ((wd2Var = qd2Var.w2) == null || !wd2Var.b))) {
            this.c.addRoundRect(rectF, qd2.Kd, Path.Direction.CW);
        } else {
            this.c.moveTo(rectF.left + ul.M(6.0f), rectF.top);
            this.c.lineTo(rectF.left + ul.M(6.0f), (rectF.bottom - ul.M(6.0f)) - ul.M(5.0f));
            RectF rectF2 = ul.P;
            rectF2.set(rectF.left + ul.M(-7.0f), rectF.bottom - ul.M(23.0f), rectF.left + ul.M(6.0f), rectF.bottom);
            this.c.arcTo(rectF2, 0.0f, 83.0f, false);
            float f5 = rectF.right;
            float[] fArr4 = qd2.Kd;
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

// default package

import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class qc2 extends wc2 {
    public final /* synthetic */ boolean d;
    public final /* synthetic */ yc2 e;

    /* JADX WARN: Multi-variable type inference failed */
    public qc2(yc2 yc2Var, int i) {
        this.e = yc2Var;
        this.d = i;
    }

    @Override // wc2
    public final void a() {
        r77 r77Var;
        ed2 ed2Var;
        Rect bounds = getBounds();
        float f = bounds.left;
        float f2 = bounds.top;
        float f3 = bounds.right;
        float f4 = bounds.bottom;
        RectF rectF = this.b;
        rectF.set(f, f2, f3, f4);
        this.c.rewind();
        yc2 yc2Var = this.e;
        int[] iArr = yc2Var.L2;
        boolean z = this.d;
        int i = iArr[z ? 1 : 0];
        if (i == 3 || i == 4) {
            this.c.addCircle(rectF.centerX(), rectF.centerY(), gl.M(iArr[z ? 1 : 0] == 3 ? 16.0f : 20.0f), Path.Direction.CW);
            return;
        }
        if (i != 2) {
            float M = i == 0 ? gl.M(6.0f) : 0.0f;
            this.c.addRoundRect(rectF, M, M, Path.Direction.CW);
            return;
        }
        z77 z77Var = yc2Var.Q5;
        boolean z2 = z77Var != null && z77Var.O3();
        for (int i2 = 0; i2 < 4; i2++) {
            if (!yc2Var.E2) {
                if (i2 == (z2 ? 3 : 2)) {
                    float[] fArr = yc2.Jd;
                    int i3 = i2 << 1;
                    float M2 = gl.M(wja.U0);
                    fArr[i3 + 1] = M2;
                    fArr[i3] = M2;
                } else if (((yc2Var.C6 && yc2Var.M == null) || yc2Var.G) && (i2 == 2 || i2 == 3)) {
                    float[] fArr2 = yc2.Jd;
                    int i4 = i2 << 1;
                    int i5 = i4 + 1;
                    float M3 = gl.M(yc2Var.G ? Math.min(5, wja.U0) : wja.U0);
                    fArr2[i5] = M3;
                    fArr2[i4] = M3;
                }
            }
            float[] fArr3 = yc2.Jd;
            int i6 = i2 << 1;
            fArr3[i6 + 1] = 0.0f;
            fArr3[i6] = 0.0f;
        }
        if (z2 || yc2Var.K || (r77Var = yc2Var.M) != null || (r77Var != null && ((ed2Var = yc2Var.x2) == null || !ed2Var.b))) {
            this.c.addRoundRect(rectF, yc2.Jd, Path.Direction.CW);
        } else {
            this.c.moveTo(rectF.left + gl.M(6.0f), rectF.top);
            this.c.lineTo(rectF.left + gl.M(6.0f), (rectF.bottom - gl.M(6.0f)) - gl.M(5.0f));
            RectF rectF2 = gl.P;
            rectF2.set(rectF.left + gl.M(-7.0f), rectF.bottom - gl.M(23.0f), rectF.left + gl.M(6.0f), rectF.bottom);
            this.c.arcTo(rectF2, 0.0f, 83.0f, false);
            float f5 = rectF.right;
            float[] fArr4 = yc2.Jd;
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

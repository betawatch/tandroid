// default package

import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class tc2 extends zc2 {
    public final /* synthetic */ boolean d;
    public final /* synthetic */ bd2 e;

    /* JADX WARN: Multi-variable type inference failed */
    public tc2(bd2 bd2Var, int i) {
        this.e = bd2Var;
        this.d = i;
    }

    @Override // zc2
    public final void a() {
        k67 k67Var;
        hd2 hd2Var;
        Rect bounds = getBounds();
        float f = bounds.left;
        float f2 = bounds.top;
        float f3 = bounds.right;
        float f4 = bounds.bottom;
        RectF rectF = this.b;
        rectF.set(f, f2, f3, f4);
        this.c.rewind();
        bd2 bd2Var = this.e;
        int[] iArr = bd2Var.L2;
        boolean z = this.d;
        int i = iArr[z ? 1 : 0];
        if (i == 3 || i == 4) {
            this.c.addCircle(rectF.centerX(), rectF.centerY(), hm.L(iArr[z ? 1 : 0] == 3 ? 16.0f : 20.0f), Path.Direction.CW);
            return;
        }
        if (i != 2) {
            float L = i == 0 ? hm.L(6.0f) : 0.0f;
            this.c.addRoundRect(rectF, L, L, Path.Direction.CW);
            return;
        }
        s67 s67Var = bd2Var.Q5;
        boolean z2 = s67Var != null && s67Var.O3();
        for (int i2 = 0; i2 < 4; i2++) {
            if (!bd2Var.E2) {
                if (i2 == (z2 ? 3 : 2)) {
                    float[] fArr = bd2.Jd;
                    int i3 = i2 << 1;
                    float L2 = hm.L(rha.U0);
                    fArr[i3 + 1] = L2;
                    fArr[i3] = L2;
                } else if (((bd2Var.C6 && bd2Var.M == null) || bd2Var.G) && (i2 == 2 || i2 == 3)) {
                    float[] fArr2 = bd2.Jd;
                    int i4 = i2 << 1;
                    int i5 = i4 + 1;
                    float L3 = hm.L(bd2Var.G ? Math.min(5, rha.U0) : rha.U0);
                    fArr2[i5] = L3;
                    fArr2[i4] = L3;
                }
            }
            float[] fArr3 = bd2.Jd;
            int i6 = i2 << 1;
            fArr3[i6 + 1] = 0.0f;
            fArr3[i6] = 0.0f;
        }
        if (z2 || bd2Var.K || (k67Var = bd2Var.M) != null || (k67Var != null && ((hd2Var = bd2Var.x2) == null || !hd2Var.b))) {
            this.c.addRoundRect(rectF, bd2.Jd, Path.Direction.CW);
        } else {
            this.c.moveTo(rectF.left + hm.L(6.0f), rectF.top);
            this.c.lineTo(rectF.left + hm.L(6.0f), (rectF.bottom - hm.L(6.0f)) - hm.L(5.0f));
            RectF rectF2 = hm.P;
            rectF2.set(rectF.left + hm.L(-7.0f), rectF.bottom - hm.L(23.0f), rectF.left + hm.L(6.0f), rectF.bottom);
            this.c.arcTo(rectF2, 0.0f, 83.0f, false);
            float f5 = rectF.right;
            float[] fArr4 = bd2.Jd;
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

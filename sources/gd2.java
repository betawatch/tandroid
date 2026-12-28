// default package

import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class gd2 extends ld2 {
    public final /* synthetic */ boolean d;
    public final /* synthetic */ od2 e;

    /* JADX WARN: Multi-variable type inference failed */
    public gd2(od2 od2Var, int i) {
        this.e = od2Var;
        this.d = i;
    }

    @Override // ld2
    public final void a() {
        oa7 oa7Var;
        ud2 ud2Var;
        Rect bounds = getBounds();
        float f = bounds.left;
        float f2 = bounds.top;
        float f3 = bounds.right;
        float f4 = bounds.bottom;
        RectF rectF = this.b;
        rectF.set(f, f2, f3, f4);
        this.c.rewind();
        od2 od2Var = this.e;
        int[] iArr = od2Var.O2;
        boolean z = this.d;
        int i = iArr[z ? 1 : 0];
        if (i == 3 || i == 4) {
            this.c.addCircle(rectF.centerX(), rectF.centerY(), nm.M(iArr[z ? 1 : 0] == 3 ? 16.0f : 20.0f), Path.Direction.CW);
            return;
        }
        if (i != 2) {
            float M = i == 0 ? nm.M(6.0f) : 0.0f;
            this.c.addRoundRect(rectF, M, M, Path.Direction.CW);
            return;
        }
        xa7 xa7Var = od2Var.W5;
        boolean z2 = xa7Var != null && xa7Var.b4();
        for (int i2 = 0; i2 < 4; i2++) {
            if (!od2Var.H2) {
                if (i2 == (z2 ? 3 : 2)) {
                    float[] fArr = od2.Ee;
                    int i3 = i2 << 1;
                    float M2 = nm.M(fna.U0);
                    fArr[i3 + 1] = M2;
                    fArr[i3] = M2;
                } else if (((od2Var.I6 && od2Var.O == null) || od2Var.I) && (i2 == 2 || i2 == 3)) {
                    float[] fArr2 = od2.Ee;
                    int i4 = i2 << 1;
                    int i5 = i4 + 1;
                    float M3 = nm.M(od2Var.I ? Math.min(5, fna.U0) : fna.U0);
                    fArr2[i5] = M3;
                    fArr2[i4] = M3;
                }
            }
            float[] fArr3 = od2.Ee;
            int i6 = i2 << 1;
            fArr3[i6 + 1] = 0.0f;
            fArr3[i6] = 0.0f;
        }
        if (z2 || od2Var.M || (oa7Var = od2Var.O) != null || (oa7Var != null && ((ud2Var = od2Var.A2) == null || !ud2Var.b))) {
            this.c.addRoundRect(rectF, od2.Ee, Path.Direction.CW);
        } else {
            this.c.moveTo(rectF.left + nm.M(6.0f), rectF.top);
            this.c.lineTo(rectF.left + nm.M(6.0f), (rectF.bottom - nm.M(6.0f)) - nm.M(5.0f));
            RectF rectF2 = nm.P;
            rectF2.set(rectF.left + nm.M(-7.0f), rectF.bottom - nm.M(23.0f), rectF.left + nm.M(6.0f), rectF.bottom);
            this.c.arcTo(rectF2, 0.0f, 83.0f, false);
            float f5 = rectF.right;
            float[] fArr4 = od2.Ee;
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

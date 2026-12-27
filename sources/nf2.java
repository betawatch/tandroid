// default package

import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class nf2 extends sf2 {
    public final /* synthetic */ boolean d;
    public final /* synthetic */ vf2 e;

    /* JADX WARN: Multi-variable type inference failed */
    public nf2(vf2 vf2Var, int i) {
        this.e = vf2Var;
        this.d = i;
    }

    @Override // sf2
    public final void a() {
        zg7 zg7Var;
        bg2 bg2Var;
        Rect bounds = getBounds();
        float f = bounds.left;
        float f2 = bounds.top;
        float f3 = bounds.right;
        float f4 = bounds.bottom;
        RectF rectF = this.b;
        rectF.set(f, f2, f3, f4);
        this.c.rewind();
        vf2 vf2Var = this.e;
        int[] iArr = vf2Var.O2;
        boolean z = this.d;
        int i = iArr[z ? 1 : 0];
        if (i == 3 || i == 4) {
            this.c.addCircle(rectF.centerX(), rectF.centerY(), an.M(iArr[z ? 1 : 0] == 3 ? 16.0f : 20.0f), Path.Direction.CW);
            return;
        }
        if (i != 2) {
            float M = i == 0 ? an.M(6.0f) : 0.0f;
            this.c.addRoundRect(rectF, M, M, Path.Direction.CW);
            return;
        }
        hh7 hh7Var = vf2Var.W5;
        boolean z2 = hh7Var != null && hh7Var.a4();
        for (int i2 = 0; i2 < 4; i2++) {
            if (!vf2Var.H2) {
                if (i2 == (z2 ? 3 : 2)) {
                    float[] fArr = vf2.Ee;
                    int i3 = i2 << 1;
                    float M2 = an.M(pwa.U0);
                    fArr[i3 + 1] = M2;
                    fArr[i3] = M2;
                } else if (((vf2Var.I6 && vf2Var.O == null) || vf2Var.I) && (i2 == 2 || i2 == 3)) {
                    float[] fArr2 = vf2.Ee;
                    int i4 = i2 << 1;
                    int i5 = i4 + 1;
                    float M3 = an.M(vf2Var.I ? Math.min(5, pwa.U0) : pwa.U0);
                    fArr2[i5] = M3;
                    fArr2[i4] = M3;
                }
            }
            float[] fArr3 = vf2.Ee;
            int i6 = i2 << 1;
            fArr3[i6 + 1] = 0.0f;
            fArr3[i6] = 0.0f;
        }
        if (z2 || vf2Var.M || (zg7Var = vf2Var.O) != null || (zg7Var != null && ((bg2Var = vf2Var.A2) == null || !bg2Var.b))) {
            this.c.addRoundRect(rectF, vf2.Ee, Path.Direction.CW);
        } else {
            this.c.moveTo(rectF.left + an.M(6.0f), rectF.top);
            this.c.lineTo(rectF.left + an.M(6.0f), (rectF.bottom - an.M(6.0f)) - an.M(5.0f));
            RectF rectF2 = an.P;
            rectF2.set(rectF.left + an.M(-7.0f), rectF.bottom - an.M(23.0f), rectF.left + an.M(6.0f), rectF.bottom);
            this.c.arcTo(rectF2, 0.0f, 83.0f, false);
            float f5 = rectF.right;
            float[] fArr4 = vf2.Ee;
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

// default package

import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class ld2 extends rd2 {
    public final /* synthetic */ boolean d;
    public final /* synthetic */ td2 e;

    /* JADX WARN: Multi-variable type inference failed */
    public ld2(td2 td2Var, int i) {
        this.e = td2Var;
        this.d = i;
    }

    @Override // rd2
    public final void a() {
        u97 u97Var;
        zd2 zd2Var;
        Rect bounds = getBounds();
        float f = bounds.left;
        float f2 = bounds.top;
        float f3 = bounds.right;
        float f4 = bounds.bottom;
        RectF rectF = this.b;
        rectF.set(f, f2, f3, f4);
        this.c.rewind();
        td2 td2Var = this.e;
        int[] iArr = td2Var.K2;
        boolean z = this.d;
        int i = iArr[z ? 1 : 0];
        if (i == 3 || i == 4) {
            this.c.addCircle(rectF.centerX(), rectF.centerY(), am.M(iArr[z ? 1 : 0] == 3 ? 16.0f : 20.0f), Path.Direction.CW);
            return;
        }
        if (i != 2) {
            float M = i == 0 ? am.M(6.0f) : 0.0f;
            this.c.addRoundRect(rectF, M, M, Path.Direction.CW);
            return;
        }
        ca7 ca7Var = td2Var.S5;
        boolean z2 = ca7Var != null && ca7Var.P3();
        for (int i2 = 0; i2 < 4; i2++) {
            if (!td2Var.D2) {
                if (i2 == (z2 ? 3 : 2)) {
                    float[] fArr = td2.Vd;
                    int i3 = i2 << 1;
                    float M2 = am.M(uma.T0);
                    fArr[i3 + 1] = M2;
                    fArr[i3] = M2;
                } else if (((td2Var.E6 && td2Var.L == null) || td2Var.F) && (i2 == 2 || i2 == 3)) {
                    float[] fArr2 = td2.Vd;
                    int i4 = i2 << 1;
                    int i5 = i4 + 1;
                    float M3 = am.M(td2Var.F ? Math.min(5, uma.T0) : uma.T0);
                    fArr2[i5] = M3;
                    fArr2[i4] = M3;
                }
            }
            float[] fArr3 = td2.Vd;
            int i6 = i2 << 1;
            fArr3[i6 + 1] = 0.0f;
            fArr3[i6] = 0.0f;
        }
        if (z2 || td2Var.J || (u97Var = td2Var.L) != null || (u97Var != null && ((zd2Var = td2Var.w2) == null || !zd2Var.b))) {
            this.c.addRoundRect(rectF, td2.Vd, Path.Direction.CW);
        } else {
            this.c.moveTo(rectF.left + am.M(6.0f), rectF.top);
            this.c.lineTo(rectF.left + am.M(6.0f), (rectF.bottom - am.M(6.0f)) - am.M(5.0f));
            RectF rectF2 = am.P;
            rectF2.set(rectF.left + am.M(-7.0f), rectF.bottom - am.M(23.0f), rectF.left + am.M(6.0f), rectF.bottom);
            this.c.arcTo(rectF2, 0.0f, 83.0f, false);
            float f5 = rectF.right;
            float[] fArr4 = td2.Vd;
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

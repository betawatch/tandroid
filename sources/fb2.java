// default package

import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class fb2 extends kb2 {
    public final /* synthetic */ boolean d;
    public final /* synthetic */ nb2 e;

    /* JADX WARN: Multi-variable type inference failed */
    public fb2(nb2 nb2Var, int i) {
        this.e = nb2Var;
        this.d = i;
    }

    @Override // kb2
    public final void a() {
        f57 f57Var;
        sb2 sb2Var;
        Rect bounds = getBounds();
        float f = bounds.left;
        float f2 = bounds.top;
        float f3 = bounds.right;
        float f4 = bounds.bottom;
        RectF rectF = this.b;
        rectF.set(f, f2, f3, f4);
        this.c.rewind();
        nb2 nb2Var = this.e;
        int[] iArr = nb2Var.O2;
        boolean z = this.d;
        int i = iArr[z ? 1 : 0];
        if (i == 3 || i == 4) {
            this.c.addCircle(rectF.centerX(), rectF.centerY(), pm.M(iArr[z ? 1 : 0] == 3 ? 16.0f : 20.0f), Path.Direction.CW);
            return;
        }
        if (i != 2) {
            float M = i == 0 ? pm.M(6.0f) : 0.0f;
            this.c.addRoundRect(rectF, M, M, Path.Direction.CW);
            return;
        }
        n57 n57Var = nb2Var.W5;
        boolean z2 = n57Var != null && n57Var.c4();
        for (int i2 = 0; i2 < 4; i2++) {
            if (!nb2Var.H2) {
                if (i2 == (z2 ? 3 : 2)) {
                    float[] fArr = nb2.Se;
                    int i3 = i2 << 1;
                    float M2 = pm.M(yda.U0);
                    fArr[i3 + 1] = M2;
                    fArr[i3] = M2;
                } else if (((nb2Var.I6 && nb2Var.O == null) || nb2Var.I) && (i2 == 2 || i2 == 3)) {
                    float[] fArr2 = nb2.Se;
                    int i4 = i2 << 1;
                    int i5 = i4 + 1;
                    float M3 = pm.M(nb2Var.I ? Math.min(5, yda.U0) : yda.U0);
                    fArr2[i5] = M3;
                    fArr2[i4] = M3;
                }
            }
            float[] fArr3 = nb2.Se;
            int i6 = i2 << 1;
            fArr3[i6 + 1] = 0.0f;
            fArr3[i6] = 0.0f;
        }
        if (z2 || nb2Var.M || (f57Var = nb2Var.O) != null || (f57Var != null && ((sb2Var = nb2Var.A2) == null || !sb2Var.b))) {
            this.c.addRoundRect(rectF, nb2.Se, Path.Direction.CW);
        } else {
            this.c.moveTo(rectF.left + pm.M(6.0f), rectF.top);
            this.c.lineTo(rectF.left + pm.M(6.0f), (rectF.bottom - pm.M(6.0f)) - pm.M(5.0f));
            RectF rectF2 = pm.P;
            rectF2.set(rectF.left + pm.M(-7.0f), rectF.bottom - pm.M(23.0f), rectF.left + pm.M(6.0f), rectF.bottom);
            this.c.arcTo(rectF2, 0.0f, 83.0f, false);
            float f5 = rectF.right;
            float[] fArr4 = nb2.Se;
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

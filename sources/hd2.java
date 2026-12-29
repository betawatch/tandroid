// default package

import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class hd2 extends md2 {
    public final /* synthetic */ boolean d;
    public final /* synthetic */ pd2 e;

    /* JADX WARN: Multi-variable type inference failed */
    public hd2(pd2 pd2Var, int i) {
        this.e = pd2Var;
        this.d = i;
    }

    @Override // md2
    public final void a() {
        ub7 ub7Var;
        vd2 vd2Var;
        Rect bounds = getBounds();
        float f = bounds.left;
        float f2 = bounds.top;
        float f3 = bounds.right;
        float f4 = bounds.bottom;
        RectF rectF = this.b;
        rectF.set(f, f2, f3, f4);
        this.c.rewind();
        pd2 pd2Var = this.e;
        int[] iArr = pd2Var.O2;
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
        dc7 dc7Var = pd2Var.W5;
        boolean z2 = dc7Var != null && dc7Var.c4();
        for (int i2 = 0; i2 < 4; i2++) {
            if (!pd2Var.H2) {
                if (i2 == (z2 ? 3 : 2)) {
                    float[] fArr = pd2.Se;
                    int i3 = i2 << 1;
                    float M2 = nm.M(apa.U0);
                    fArr[i3 + 1] = M2;
                    fArr[i3] = M2;
                } else if (((pd2Var.I6 && pd2Var.O == null) || pd2Var.I) && (i2 == 2 || i2 == 3)) {
                    float[] fArr2 = pd2.Se;
                    int i4 = i2 << 1;
                    int i5 = i4 + 1;
                    float M3 = nm.M(pd2Var.I ? Math.min(5, apa.U0) : apa.U0);
                    fArr2[i5] = M3;
                    fArr2[i4] = M3;
                }
            }
            float[] fArr3 = pd2.Se;
            int i6 = i2 << 1;
            fArr3[i6 + 1] = 0.0f;
            fArr3[i6] = 0.0f;
        }
        if (z2 || pd2Var.M || (ub7Var = pd2Var.O) != null || (ub7Var != null && ((vd2Var = pd2Var.A2) == null || !vd2Var.b))) {
            this.c.addRoundRect(rectF, pd2.Se, Path.Direction.CW);
        } else {
            this.c.moveTo(rectF.left + nm.M(6.0f), rectF.top);
            this.c.lineTo(rectF.left + nm.M(6.0f), (rectF.bottom - nm.M(6.0f)) - nm.M(5.0f));
            RectF rectF2 = nm.P;
            rectF2.set(rectF.left + nm.M(-7.0f), rectF.bottom - nm.M(23.0f), rectF.left + nm.M(6.0f), rectF.bottom);
            this.c.arcTo(rectF2, 0.0f, 83.0f, false);
            float f5 = rectF.right;
            float[] fArr4 = pd2.Se;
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

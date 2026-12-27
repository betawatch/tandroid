// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.style.ReplacementSpan;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class em6 extends ReplacementSpan {
    public final /* synthetic */ byte a;
    public final Object b;
    public final Paint c;
    public final vmd d;

    public em6(byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.b = new RectF();
                this.c = new Paint(1);
                this.d = new vmd(oo6.M0(2131748464, null), 9.0f, an.o());
                break;
            default:
                this.b = new RectF();
                this.c = new Paint(1);
                this.d = new vmd(oo6.M0(2131748464, null), 8.0f, an.o());
                break;
        }
    }

    @Override // android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        byte b = this.a;
        vmd vmdVar = this.d;
        Object obj = this.b;
        Paint paint2 = this.c;
        switch (b) {
            case 0:
                float M = ((i3 + i5) / 2.0f) + an.M(0.0f);
                RectF rectF = (RectF) obj;
                rectF.set(f, M - an.M(6.0f), vmdVar.j() + f + an.M(8.0f), an.M(6.0f) + M);
                paint2.setColor(-572850);
                canvas.drawRoundRect(rectF, rectF.height() / 2.0f, rectF.height() / 2.0f, paint2);
                this.d.c(an.M(4.0f) + f, M, 1.0f, -1, canvas);
                break;
            case 1:
                float M2 = ((i3 + i5) / 2.0f) + an.M(1.33f);
                RectF rectF2 = (RectF) obj;
                rectF2.set(f, M2 - an.M(7.0f), vmdVar.j() + f + an.M(12.0f), an.M(7.0f) + M2);
                paint2.setColor(-572850);
                canvas.drawRoundRect(rectF2, rectF2.height() / 2.0f, rectF2.height() / 2.0f, paint2);
                this.d.c(an.M(6.0f) + f, M2, 1.0f, -1, canvas);
                break;
            default:
                float M3 = ((i3 + i5) / 2.0f) + an.M(1.0f);
                paint2.setColor(fqd.u0(fqd.xi, (bqd) obj));
                RectF rectF3 = an.P;
                rectF3.set(f, M3 - an.M(9.0f), an.M(16.0f) + f + vmdVar.c, an.M(9.0f) + M3);
                canvas.drawRoundRect(rectF3, an.M(9.0f), an.M(9.0f), paint2);
                this.d.c(f + an.M(8.0f), M3, 1.0f, -1, canvas);
                break;
        }
    }

    @Override // android.text.style.ReplacementSpan
    public final int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        switch (this.a) {
            case 0:
                return (int) (this.d.j() + an.M(8.0f));
            case 1:
                return (int) (this.d.j() + an.M(12.0f));
            default:
                return (int) (an.M(16.0f) + this.d.c);
        }
    }

    public em6(bqd bqdVar) {
        this.a = (byte) 2;
        this.b = bqdVar;
        this.d = new vmd(oo6.M0(2131744690, null), 12.0f, an.o());
        this.c = new Paint(1);
    }
}

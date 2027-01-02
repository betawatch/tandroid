// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class m47 extends pn {
    public final /* synthetic */ byte a;
    public final Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m47(m82 m82Var) {
        super(-1L, (Paint.FontMetricsInt) null);
        this.a = (byte) 2;
        Bitmap createBitmap = Bitmap.createBitmap(pm.M(24.0f), pm.M(24.0f), Bitmap.Config.ARGB_8888);
        this.b = createBitmap;
        Drawable mutate = m82Var.getParentActivity().getResources().getDrawable(R.drawable.star_small_inner).mutate();
        mutate.setBounds(0, 0, pm.M(24.0f), pm.M(24.0f));
        mutate.draw(new Canvas(createBitmap));
    }

    @Override // pn, android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                int i6 = i5 + i3;
                int i7 = this.measuredSize;
                ((n47) obj).c.set((int) f, (i6 - i7) / 2, (int) (f + i7), (i6 + i7) / 2);
                break;
            case 1:
                n47 n47Var = (n47) obj;
                int i8 = n47Var.H;
                int i9 = i5 + i3;
                int i10 = this.measuredSize;
                n47Var.c.set((int) f, qm8.h(i9, i10, 2, i8), (int) (f + i10), ((i9 + i10) / 2) + i8);
                break;
            default:
                super.draw(canvas, charSequence, i, i2, f, i3, i4, i5, paint);
                canvas.save();
                canvas.translate(f, ((i3 + i5) / 2.0f) - pm.M(12.0f));
                float f2 = this.extraScale;
                canvas.scale(f2, f2, f + pm.M(12.0f), pm.M(12.0f));
                canvas.drawBitmap((Bitmap) obj, 0.0f, 0.0f, (Paint) null);
                canvas.restore();
                break;
        }
    }

    @Override // pn, android.text.style.ReplacementSpan
    public final int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        switch (this.a) {
            case 2:
                return pm.M(5.0f) + super.getSize(paint, charSequence, i, i2, fontMetricsInt);
            default:
                return super.getSize(paint, charSequence, i, i2, fontMetricsInt);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ m47(n47 n47Var, dsb dsbVar, Paint.FontMetricsInt fontMetricsInt, byte b) {
        super(dsbVar, fontMetricsInt);
        this.a = b;
        this.b = n47Var;
    }
}

// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.ui.Components.s;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class is5 extends View {
    public final Paint a;
    public final Paint b;
    public final RectF c;
    private final Path d;
    private final Path e;
    public final /* synthetic */ s f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public is5(s sVar, Context context) {
        super(context);
        this.f = sVar;
        this.a = new Paint(1);
        this.b = new Paint(1);
        this.c = new RectF();
        this.d = new Path();
        this.e = new Path();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        s sVar = this.f;
        int[] iArr = sVar.A2;
        bl4 bl4Var = sVar.N;
        if (sVar.J2 > 0.001f) {
            bl4Var.getLocationInWindow(iArr);
            int i = iArr[0];
            int i2 = iArr[1];
            getLocationInWindow(iArr);
            float width = (bl4Var.getWidth() / 2.0f) + (i - iArr[0]);
            float height = (bl4Var.getHeight() + (i2 - iArr[1])) - pm.M(3.0f);
            float M = pm.M(44.0f);
            float M2 = ((pm.M(160.0f) - M) * sVar.J2) + M;
            float f = M / 2.0f;
            RectF rectF = this.c;
            rectF.set(width - f, height - M2, width + f, height);
            Paint paint = this.b;
            paint.setColor(-218959120);
            paint.setShadowLayer(pm.M(8.0f), 0.0f, pm.M(2.0f), 687865856);
            canvas.drawRoundRect(rectF, f, f, paint);
            this.d.rewind();
            Path path = this.d;
            Path.Direction direction = Path.Direction.CW;
            path.addRoundRect(rectF, f, f, direction);
            this.e.rewind();
            this.e.addRect(rectF.left - 1.0f, rectF.bottom - (rectF.height() * sVar.I2), rectF.right + 1.0f, rectF.bottom + 1.0f, direction);
            this.d.op(this.e, Path.Op.INTERSECT);
            LinearGradient linearGradient = new LinearGradient(0.0f, rectF.top, 0.0f, rectF.bottom, -167772169, -167775545, Shader.TileMode.CLAMP);
            Paint paint2 = this.a;
            paint2.setShader(linearGradient);
            canvas.drawPath(this.d, paint2);
            Drawable drawable = bl4Var.getDrawable();
            if (drawable != null) {
                int intrinsicWidth = drawable.getIntrinsicWidth();
                int intrinsicHeight = drawable.getIntrinsicHeight();
                canvas.save();
                dja.q(intrinsicHeight, 2.0f, height - f, width - (intrinsicWidth / 2.0f), canvas);
                drawable.draw(canvas);
                canvas.restore();
            }
        }
    }
}

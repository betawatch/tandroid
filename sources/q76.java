// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class q76 extends View {
    public final /* synthetic */ byte a = 1;
    public final Paint b;
    public final Drawable c;

    public q76(Context context, Context context2) {
        super(context);
        this.b = new Paint(1);
        this.c = context2.getDrawable(R.drawable.large_ads_info).mutate();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        byte b = this.a;
        Paint paint = this.b;
        Drawable drawable = this.c;
        switch (b) {
            case 0:
                float measuredWidth = getMeasuredWidth() / 2.0f;
                float measuredHeight = getMeasuredHeight() / 2.0f;
                canvas.drawCircle(measuredWidth, measuredHeight, getMeasuredWidth() / 2.0f, paint);
                kq8.d().f(-pm.M(10.0f), 0.0f, getMeasuredWidth(), getMeasuredHeight());
                canvas.drawCircle(measuredWidth, measuredHeight, (getMeasuredWidth() / 2.0f) - pm.M(2.0f), kq8.d().e());
                float M = pm.M(18.0f) / 2.0f;
                drawable.setBounds((int) (measuredWidth - M), (int) (measuredHeight - M), (int) (measuredWidth + M), (int) (measuredHeight + M));
                drawable.draw(canvas);
                break;
            default:
                float width = getWidth();
                float height = getHeight();
                if (paint.getShader() == null) {
                    paint.setShader(new LinearGradient(width, 0.0f, 0.0f, height, -4690704, -9794305, Shader.TileMode.CLAMP));
                }
                canvas.drawCircle(width / 2.0f, height / 2.0f, Math.min(width, height) / 2.0f, paint);
                int min = (int) (Math.min(width, height) * 0.68f);
                drawable.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
                float f = min;
                drawable.setBounds(((int) (width - f)) / 2, ((int) (height - f)) / 2, ((int) (width + f)) / 2, ((int) (height + f)) / 2);
                drawable.draw(canvas);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q76(Context context, Paint paint, Drawable drawable) {
        super(context);
        this.b = paint;
        this.c = drawable;
    }
}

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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class ra6 extends View {
    public final /* synthetic */ byte a = 1;
    public final Paint b;
    public final Drawable c;

    public ra6(Context context, Context context2) {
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
                wt8.d().f(-bm.M(10.0f), 0.0f, getMeasuredWidth(), getMeasuredHeight());
                canvas.drawCircle(measuredWidth, measuredHeight, (getMeasuredWidth() / 2.0f) - bm.M(2.0f), wt8.d().e());
                float M = bm.M(18.0f) / 2.0f;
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
    public ra6(Context context, Paint paint, Drawable drawable) {
        super(context);
        this.b = paint;
        this.c = drawable;
    }
}

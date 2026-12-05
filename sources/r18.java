// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.widget.TextView;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class r18 extends TextView {
    public boolean a;
    public Drawable b;

    public r18(Context context) {
        super(context);
        setTextColor(-1);
        setTextSize(1, 14.0f);
        setCurrent(false);
        setEllipsize(TextUtils.TruncateAt.END);
        setSingleLine();
    }

    @Override // android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.save();
        canvas.translate(0.0f, pl.M(-1.0f));
        super.onDraw(canvas);
        canvas.restore();
        if (this.a) {
            int D = xq8.D(16.0f, getHeight(), 2);
            boolean z = ag6.a0;
            Drawable drawable = this.b;
            if (z) {
                drawable.setBounds(pl.M(7.0f), D, pl.M(23.0f), pl.M(16.0f) + D);
            } else {
                drawable.setBounds(getWidth() - pl.M(23.0f), D, getWidth() - pl.M(7.0f), pl.M(16.0f) + D);
            }
            this.b.draw(canvas);
        }
    }

    public void setCurrent(boolean z) {
        this.a = z;
        if (z) {
            setPadding(pl.M(ag6.a0 ? 27.0f : 12.0f), pl.M(6.0f), pl.M(ag6.a0 ? 12.0f : 27.0f), pl.M(6.0f));
            setBackground(dvb.d(0, dvb.b(1090519039), pl.M(32.0f)));
        } else {
            setPadding(pl.M(24.0f), pl.M(14.0f), pl.M(24.0f), pl.M(14.0f));
            setBackground(dvb.d(0, dvb.b(-14145495), 0.0f));
        }
        if (this.a && this.b == null) {
            Drawable drawable = getContext().getDrawable(R.drawable.photo_expand);
            this.b = drawable;
            drawable.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        }
        invalidate();
    }
}

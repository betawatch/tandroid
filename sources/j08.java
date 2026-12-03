// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.widget.TextView;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class j08 extends TextView {
    public boolean a;
    public Drawable b;

    public j08(Context context) {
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
        canvas.translate(0.0f, ol.M(-1.0f));
        super.onDraw(canvas);
        canvas.restore();
        if (this.a) {
            int D = np8.D(16.0f, getHeight(), 2);
            boolean z = of6.a0;
            Drawable drawable = this.b;
            if (z) {
                drawable.setBounds(ol.M(7.0f), D, ol.M(23.0f), ol.M(16.0f) + D);
            } else {
                drawable.setBounds(getWidth() - ol.M(23.0f), D, getWidth() - ol.M(7.0f), ol.M(16.0f) + D);
            }
            this.b.draw(canvas);
        }
    }

    public void setCurrent(boolean z) {
        this.a = z;
        if (z) {
            setPadding(ol.M(of6.a0 ? 27.0f : 12.0f), ol.M(6.0f), ol.M(of6.a0 ? 12.0f : 27.0f), ol.M(6.0f));
            setBackground(ntb.d(0, ntb.b(1090519039), ol.M(32.0f)));
        } else {
            setPadding(ol.M(24.0f), ol.M(14.0f), ol.M(24.0f), ol.M(14.0f));
            setBackground(ntb.d(0, ntb.b(-14145495), 0.0f));
        }
        if (this.a && this.b == null) {
            Drawable drawable = getContext().getDrawable(R.drawable.photo_expand);
            this.b = drawable;
            drawable.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        }
        invalidate();
    }
}

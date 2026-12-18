// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.widget.TextView;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class oa8 extends TextView {
    public boolean a;
    public Drawable b;

    public oa8(Context context) {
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
        canvas.translate(0.0f, cm.M(-1.0f));
        super.onDraw(canvas);
        canvas.restore();
        if (this.a) {
            int E = wz8.E(16.0f, getHeight(), 2);
            boolean z = on6.a0;
            Drawable drawable = this.b;
            if (z) {
                drawable.setBounds(cm.M(7.0f), E, cm.M(23.0f), cm.M(16.0f) + E);
            } else {
                drawable.setBounds(getWidth() - cm.M(23.0f), E, getWidth() - cm.M(7.0f), cm.M(16.0f) + E);
            }
            this.b.draw(canvas);
        }
    }

    public void setCurrent(boolean z) {
        this.a = z;
        if (z) {
            setPadding(cm.M(on6.a0 ? 27.0f : 12.0f), cm.M(6.0f), cm.M(on6.a0 ? 12.0f : 27.0f), cm.M(6.0f));
            setBackground(b6c.d(0, b6c.b(1090519039), cm.M(32.0f)));
        } else {
            setPadding(cm.M(24.0f), cm.M(14.0f), cm.M(24.0f), cm.M(14.0f));
            setBackground(b6c.d(0, b6c.b(-14145495), 0.0f));
        }
        if (this.a && this.b == null) {
            Drawable drawable = getContext().getDrawable(R.drawable.photo_expand);
            this.b = drawable;
            drawable.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        }
        invalidate();
    }
}

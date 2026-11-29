// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.widget.TextView;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class tx7 extends TextView {
    public boolean a;
    public Drawable b;

    public tx7(Context context) {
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
        canvas.translate(0.0f, hm.L(-1.0f));
        super.onDraw(canvas);
        canvas.restore();
        if (this.a) {
            int D = um8.D(16.0f, getHeight(), 2);
            boolean z = nd6.a0;
            Drawable drawable = this.b;
            if (z) {
                drawable.setBounds(hm.L(7.0f), D, hm.L(23.0f), hm.L(16.0f) + D);
            } else {
                drawable.setBounds(getWidth() - hm.L(23.0f), D, getWidth() - hm.L(7.0f), hm.L(16.0f) + D);
            }
            this.b.draw(canvas);
        }
    }

    public void setCurrent(boolean z) {
        this.a = z;
        if (z) {
            setPadding(hm.L(nd6.a0 ? 27.0f : 12.0f), hm.L(6.0f), hm.L(nd6.a0 ? 12.0f : 27.0f), hm.L(6.0f));
            setBackground(sqb.d(0, sqb.b(1090519039), hm.L(32.0f)));
        } else {
            setPadding(hm.L(24.0f), hm.L(14.0f), hm.L(24.0f), hm.L(14.0f));
            setBackground(sqb.d(0, sqb.b(-14145495), 0.0f));
        }
        if (this.a && this.b == null) {
            Drawable drawable = getContext().getDrawable(R.drawable.photo_expand);
            this.b = drawable;
            drawable.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        }
        invalidate();
    }
}

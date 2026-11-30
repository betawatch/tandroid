// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.widget.TextView;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class py7 extends TextView {
    public boolean a;
    public Drawable b;

    public py7(Context context) {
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
        canvas.translate(0.0f, hl.M(-1.0f));
        super.onDraw(canvas);
        canvas.restore();
        if (this.a) {
            int D = tn8.D(16.0f, getHeight(), 2);
            boolean z = xd6.a0;
            Drawable drawable = this.b;
            if (z) {
                drawable.setBounds(hl.M(7.0f), D, hl.M(23.0f), hl.M(16.0f) + D);
            } else {
                drawable.setBounds(getWidth() - hl.M(23.0f), D, getWidth() - hl.M(7.0f), hl.M(16.0f) + D);
            }
            this.b.draw(canvas);
        }
    }

    public void setCurrent(boolean z) {
        this.a = z;
        if (z) {
            setPadding(hl.M(xd6.a0 ? 27.0f : 12.0f), hl.M(6.0f), hl.M(xd6.a0 ? 12.0f : 27.0f), hl.M(6.0f));
            setBackground(prb.d(0, prb.b(1090519039), hl.M(32.0f)));
        } else {
            setPadding(hl.M(24.0f), hl.M(14.0f), hl.M(24.0f), hl.M(14.0f));
            setBackground(prb.d(0, prb.b(-14145495), 0.0f));
        }
        if (this.a && this.b == null) {
            Drawable drawable = getContext().getDrawable(R.drawable.photo_expand);
            this.b = drawable;
            drawable.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        }
        invalidate();
    }
}

// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.widget.TextView;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class ix7 extends TextView {
    public boolean a;
    public Drawable b;

    public ix7(Context context) {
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
        canvas.translate(0.0f, gl.M(-1.0f));
        super.onDraw(canvas);
        canvas.restore();
        if (this.a) {
            int D = km8.D(16.0f, getHeight(), 2);
            boolean z = sc6.a0;
            Drawable drawable = this.b;
            if (z) {
                drawable.setBounds(gl.M(7.0f), D, gl.M(23.0f), gl.M(16.0f) + D);
            } else {
                drawable.setBounds(getWidth() - gl.M(23.0f), D, getWidth() - gl.M(7.0f), gl.M(16.0f) + D);
            }
            this.b.draw(canvas);
        }
    }

    public void setCurrent(boolean z) {
        this.a = z;
        if (z) {
            setPadding(gl.M(sc6.a0 ? 27.0f : 12.0f), gl.M(6.0f), gl.M(sc6.a0 ? 12.0f : 27.0f), gl.M(6.0f));
            setBackground(gqb.d(0, gqb.b(1090519039), gl.M(32.0f)));
        } else {
            setPadding(gl.M(24.0f), gl.M(14.0f), gl.M(24.0f), gl.M(14.0f));
            setBackground(gqb.d(0, gqb.b(-14145495), 0.0f));
        }
        if (this.a && this.b == null) {
            Drawable drawable = getContext().getDrawable(R.drawable.photo_expand);
            this.b = drawable;
            drawable.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        }
        invalidate();
    }
}

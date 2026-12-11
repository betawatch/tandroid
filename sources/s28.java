// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.widget.TextView;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class s28 extends TextView {
    public boolean a;
    public Drawable b;

    public s28(Context context) {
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
        canvas.translate(0.0f, am.M(-1.0f));
        super.onDraw(canvas);
        canvas.restore();
        if (this.a) {
            int E = zr8.E(16.0f, getHeight(), 2);
            boolean z = jh6.a0;
            Drawable drawable = this.b;
            if (z) {
                drawable.setBounds(am.M(7.0f), E, am.M(23.0f), am.M(16.0f) + E);
            } else {
                drawable.setBounds(getWidth() - am.M(23.0f), E, getWidth() - am.M(7.0f), am.M(16.0f) + E);
            }
            this.b.draw(canvas);
        }
    }

    public void setCurrent(boolean z) {
        this.a = z;
        if (z) {
            setPadding(am.M(jh6.a0 ? 27.0f : 12.0f), am.M(6.0f), am.M(jh6.a0 ? 12.0f : 27.0f), am.M(6.0f));
            setBackground(awb.d(0, awb.b(1090519039), am.M(32.0f)));
        } else {
            setPadding(am.M(24.0f), am.M(14.0f), am.M(24.0f), am.M(14.0f));
            setBackground(awb.d(0, awb.b(-14145495), 0.0f));
        }
        if (this.a && this.b == null) {
            Drawable drawable = getContext().getDrawable(R.drawable.photo_expand);
            this.b = drawable;
            drawable.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        }
        invalidate();
    }
}

// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.widget.TextView;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class o18 extends TextView {
    public boolean a;
    public Drawable b;

    public o18(Context context) {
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
        canvas.translate(0.0f, pm.M(-1.0f));
        super.onDraw(canvas);
        canvas.restore();
        if (this.a) {
            int E = qp8.E(16.0f, getHeight(), 2);
            boolean z = rf6.a0;
            Drawable drawable = this.b;
            if (z) {
                drawable.setBounds(pm.M(7.0f), E, pm.M(23.0f), pm.M(16.0f) + E);
            } else {
                drawable.setBounds(getWidth() - pm.M(23.0f), E, getWidth() - pm.M(7.0f), pm.M(16.0f) + E);
            }
            this.b.draw(canvas);
        }
    }

    public void setCurrent(boolean z) {
        this.a = z;
        if (z) {
            setPadding(pm.M(rf6.a0 ? 27.0f : 12.0f), pm.M(6.0f), pm.M(rf6.a0 ? 12.0f : 27.0f), pm.M(6.0f));
            setBackground(sue.d(0, sue.b(1090519039), pm.M(32.0f)));
        } else {
            setPadding(pm.M(24.0f), pm.M(14.0f), pm.M(24.0f), pm.M(14.0f));
            setBackground(sue.d(0, sue.b(-14145495), 0.0f));
        }
        if (this.a && this.b == null) {
            Drawable drawable = getContext().getDrawable(R.drawable.photo_expand);
            this.b = drawable;
            drawable.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        }
        invalidate();
    }
}

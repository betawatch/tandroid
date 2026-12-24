// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class md extends FrameLayout {
    public final TextView a;
    public final ImageView b;

    public md(Context context, k0c k0cVar) {
        super(context);
        int i = p0c.C5;
        Drawable d0 = p0c.d0(p0c.u0(i, k0cVar), 2, -1);
        n1c M = r1c.M(i);
        setBackground(d0);
        r1c.j(this, d0, null, M, k0cVar);
        setPadding(bm.M(23.0f), 0, bm.M(23.0f), 0);
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        r1c.s(imageView, p0c.D5, k0cVar, PorterDuff.Mode.MULTIPLY);
        addView(imageView, o6f.e(-2, 40, (wi6.a0 ? 5 : 3) | 16));
        TextView textView = new TextView(context);
        this.a = textView;
        textView.setLines(1);
        textView.setSingleLine(true);
        textView.setGravity(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        r1c.X(textView, p0c.d5, k0cVar);
        textView.setTextSize(1, 16.0f);
        addView(textView, o6f.e(-2, -2, (wi6.a0 ? 5 : 3) | 16));
    }

    public final void a(int i, CharSequence charSequence) {
        TextView textView = this.a;
        textView.setText(charSequence);
        ImageView imageView = this.b;
        if (i == 0) {
            imageView.setVisibility(4);
            textView.setPadding(0, 0, 0, 0);
        } else {
            imageView.setImageResource(i);
            imageView.setVisibility(0);
            textView.setPadding(wi6.a0 ? 0 : bm.M(56.0f), 0, wi6.a0 ? bm.M(56.0f) : 0, 0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(bm.M(48.0f), TLObject.FLAG_30));
    }

    public void setGravity(int i) {
        this.a.setGravity(i);
    }

    public void setTextColor(int i) {
        this.a.setTextColor(i);
    }
}

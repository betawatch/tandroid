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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class oe extends FrameLayout {
    public final TextView a;
    public final ImageView b;

    public oe(Context context, bqd bqdVar) {
        super(context);
        int i = fqd.C5;
        Drawable d0 = fqd.d0(fqd.u0(i, bqdVar), 2, -1);
        drd M = hrd.M(i);
        setBackground(d0);
        hrd.j(this, d0, null, M, bqdVar);
        setPadding(an.M(23.0f), 0, an.M(23.0f), 0);
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        hrd.s(imageView, fqd.D5, bqdVar, PorterDuff.Mode.MULTIPLY);
        addView(imageView, hyg.e(-2, 40, (oo6.a0 ? 5 : 3) | 16));
        TextView textView = new TextView(context);
        this.a = textView;
        textView.setLines(1);
        textView.setSingleLine(true);
        textView.setGravity(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        hrd.X(textView, fqd.d5, bqdVar);
        textView.setTextSize(1, 16.0f);
        addView(textView, hyg.e(-2, -2, (oo6.a0 ? 5 : 3) | 16));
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
            textView.setPadding(oo6.a0 ? 0 : an.M(56.0f), 0, oo6.a0 ? an.M(56.0f) : 0, 0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(an.M(48.0f), TLObject.FLAG_30));
    }

    public void setGravity(int i) {
        this.a.setGravity(i);
    }

    public void setTextColor(int i) {
        this.a.setTextColor(i);
    }
}

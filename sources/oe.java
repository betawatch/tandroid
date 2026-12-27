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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class oe extends FrameLayout {
    public final TextView a;
    public final ImageView b;

    public oe(Context context, krd krdVar) {
        super(context);
        int i = ord.C5;
        Drawable d0 = ord.d0(ord.u0(i, krdVar), 2, -1);
        msd M = qsd.M(i);
        setBackground(d0);
        qsd.j(this, d0, null, M, krdVar);
        setPadding(an.M(23.0f), 0, an.M(23.0f), 0);
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        qsd.s(imageView, ord.D5, krdVar, PorterDuff.Mode.MULTIPLY);
        addView(imageView, tzg.e(-2, 40, (qo6.a0 ? 5 : 3) | 16));
        TextView textView = new TextView(context);
        this.a = textView;
        textView.setLines(1);
        textView.setSingleLine(true);
        textView.setGravity(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        qsd.X(textView, ord.d5, krdVar);
        textView.setTextSize(1, 16.0f);
        addView(textView, tzg.e(-2, -2, (qo6.a0 ? 5 : 3) | 16));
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
            textView.setPadding(qo6.a0 ? 0 : an.M(56.0f), 0, qo6.a0 ? an.M(56.0f) : 0, 0);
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

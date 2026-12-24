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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class oe extends FrameLayout {
    public final TextView a;
    public final ImageView b;

    public oe(Context context, h8c h8cVar) {
        super(context);
        int i = l8c.C5;
        Drawable d0 = l8c.d0(l8c.u0(i, h8cVar), 2, -1);
        j9c M = n9c.M(i);
        setBackground(d0);
        n9c.j(this, d0, null, M, h8cVar);
        setPadding(cn.M(23.0f), 0, cn.M(23.0f), 0);
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        n9c.s(imageView, l8c.D5, h8cVar, PorterDuff.Mode.MULTIPLY);
        addView(imageView, mgf.e(-2, 40, (xo6.a0 ? 5 : 3) | 16));
        TextView textView = new TextView(context);
        this.a = textView;
        textView.setLines(1);
        textView.setSingleLine(true);
        textView.setGravity(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        n9c.X(textView, l8c.d5, h8cVar);
        textView.setTextSize(1, 16.0f);
        addView(textView, mgf.e(-2, -2, (xo6.a0 ? 5 : 3) | 16));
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
            textView.setPadding(xo6.a0 ? 0 : cn.M(56.0f), 0, xo6.a0 ? cn.M(56.0f) : 0, 0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(cn.M(48.0f), TLObject.FLAG_30));
    }

    public void setGravity(int i) {
        this.a.setGravity(i);
    }

    public void setTextColor(int i) {
        this.a.setTextColor(i);
    }
}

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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class me extends FrameLayout {
    public final TextView a;
    public final ImageView b;

    public me(Context context, wue wueVar) {
        super(context);
        int i = ave.C5;
        Drawable d0 = ave.d0(ave.u0(i, wueVar), 2, -1);
        xve M = bwe.M(i);
        setBackground(d0);
        bwe.j(this, d0, null, M, wueVar);
        setPadding(pm.M(23.0f), 0, pm.M(23.0f), 0);
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        bwe.s(imageView, ave.D5, wueVar, PorterDuff.Mode.MULTIPLY);
        addView(imageView, g2i.e(-2, 40, (rf6.a0 ? 5 : 3) | 16));
        TextView textView = new TextView(context);
        this.a = textView;
        textView.setLines(1);
        textView.setSingleLine(true);
        textView.setGravity(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        bwe.X(textView, ave.d5, wueVar);
        textView.setTextSize(1, 16.0f);
        addView(textView, g2i.e(-2, -2, (rf6.a0 ? 5 : 3) | 16));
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
            textView.setPadding(rf6.a0 ? 0 : pm.M(56.0f), 0, rf6.a0 ? pm.M(56.0f) : 0, 0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(pm.M(48.0f), TLObject.FLAG_30));
    }

    public void setGravity(int i) {
        this.a.setGravity(i);
    }

    public void setTextColor(int i) {
        this.a.setTextColor(i);
    }
}

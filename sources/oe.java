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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class oe extends FrameLayout {
    public final TextView a;
    public final ImageView b;

    public oe(Context context, z6c z6cVar) {
        super(context);
        int i = d7c.C5;
        Drawable d0 = d7c.d0(d7c.u0(i, z6cVar), 2, -1);
        b8c M = f8c.M(i);
        setBackground(d0);
        f8c.j(this, d0, null, M, z6cVar);
        setPadding(cn.M(23.0f), 0, cn.M(23.0f), 0);
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        f8c.s(imageView, d7c.D5, z6cVar, PorterDuff.Mode.MULTIPLY);
        addView(imageView, eff.e(-2, 40, (uo6.a0 ? 5 : 3) | 16));
        TextView textView = new TextView(context);
        this.a = textView;
        textView.setLines(1);
        textView.setSingleLine(true);
        textView.setGravity(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        f8c.X(textView, d7c.d5, z6cVar);
        textView.setTextSize(1, 16.0f);
        addView(textView, eff.e(-2, -2, (uo6.a0 ? 5 : 3) | 16));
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
            textView.setPadding(uo6.a0 ? 0 : cn.M(56.0f), 0, uo6.a0 ? cn.M(56.0f) : 0, 0);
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

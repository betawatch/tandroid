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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class id extends FrameLayout {
    public final TextView a;
    public final ImageView b;

    public id(Context context, stb stbVar) {
        super(context);
        int i = xtb.I5;
        Drawable f0 = xtb.f0(xtb.v0(i, stbVar), 2, -1);
        rub M = vub.M(i);
        setBackground(f0);
        vub.j(this, f0, null, M, stbVar);
        setPadding(ol.M(23.0f), 0, ol.M(23.0f), 0);
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        vub.s(imageView, xtb.J5, stbVar, PorterDuff.Mode.MULTIPLY);
        addView(imageView, tye.e(-2, 40, (pf6.a0 ? 5 : 3) | 16));
        TextView textView = new TextView(context);
        this.a = textView;
        textView.setLines(1);
        textView.setSingleLine(true);
        textView.setGravity(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        vub.X(textView, xtb.j5, stbVar);
        textView.setTextSize(1, 16.0f);
        addView(textView, tye.e(-2, -2, (pf6.a0 ? 5 : 3) | 16));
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
            textView.setPadding(pf6.a0 ? 0 : ol.M(56.0f), 0, pf6.a0 ? ol.M(56.0f) : 0, 0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(ol.M(48.0f), TLObject.FLAG_30));
    }

    public void setGravity(int i) {
        this.a.setGravity(i);
    }

    public void setTextColor(int i) {
        this.a.setTextColor(i);
    }
}

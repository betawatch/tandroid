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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class nd extends FrameLayout {
    public final TextView a;
    public final ImageView b;

    public nd(Context context, f6c f6cVar) {
        super(context);
        int i = j6c.C5;
        Drawable c0 = j6c.c0(j6c.u0(i, f6cVar), 2, -1);
        i7c M = m7c.M(i);
        setBackground(c0);
        m7c.j(this, c0, null, M, f6cVar);
        setPadding(cm.M(23.0f), 0, cm.M(23.0f), 0);
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        m7c.s(imageView, j6c.D5, f6cVar, PorterDuff.Mode.MULTIPLY);
        addView(imageView, zdf.e(-2, 40, (on6.a0 ? 5 : 3) | 16));
        TextView textView = new TextView(context);
        this.a = textView;
        textView.setLines(1);
        textView.setSingleLine(true);
        textView.setGravity(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        m7c.X(textView, j6c.d5, f6cVar);
        textView.setTextSize(1, 16.0f);
        addView(textView, zdf.e(-2, -2, (on6.a0 ? 5 : 3) | 16));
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
            textView.setPadding(on6.a0 ? 0 : cm.M(56.0f), 0, on6.a0 ? cm.M(56.0f) : 0, 0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(cm.M(48.0f), TLObject.FLAG_30));
    }

    public void setGravity(int i) {
        this.a.setGravity(i);
    }

    public void setTextColor(int i) {
        this.a.setTextColor(i);
    }
}

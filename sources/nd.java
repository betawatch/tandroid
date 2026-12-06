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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class nd extends FrameLayout {
    public final TextView a;
    public final ImageView b;

    public nd(Context context, nvb nvbVar) {
        super(context);
        int i = svb.I5;
        Drawable f0 = svb.f0(svb.w0(i, nvbVar), 2, -1);
        mwb M = qwb.M(i);
        setBackground(f0);
        qwb.j(this, f0, null, M, nvbVar);
        setPadding(ul.M(23.0f), 0, ul.M(23.0f), 0);
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        qwb.s(imageView, svb.J5, nvbVar, PorterDuff.Mode.MULTIPLY);
        addView(imageView, n0f.e(-2, 40, (fg6.a0 ? 5 : 3) | 16));
        TextView textView = new TextView(context);
        this.a = textView;
        textView.setLines(1);
        textView.setSingleLine(true);
        textView.setGravity(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        qwb.X(textView, svb.j5, nvbVar);
        textView.setTextSize(1, 16.0f);
        addView(textView, n0f.e(-2, -2, (fg6.a0 ? 5 : 3) | 16));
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
            textView.setPadding(fg6.a0 ? 0 : ul.M(56.0f), 0, fg6.a0 ? ul.M(56.0f) : 0, 0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(ul.M(48.0f), TLObject.FLAG_30));
    }

    public void setGravity(int i) {
        this.a.setGravity(i);
    }

    public void setTextColor(int i) {
        this.a.setTextColor(i);
    }
}

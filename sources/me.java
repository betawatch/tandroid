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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class me extends FrameLayout {
    public final TextView a;
    public final ImageView b;

    public me(Context context, ave aveVar) {
        super(context);
        int i = eve.C5;
        Drawable d0 = eve.d0(eve.u0(i, aveVar), 2, -1);
        bwe M = fwe.M(i);
        setBackground(d0);
        fwe.j(this, d0, null, M, aveVar);
        setPadding(pm.M(23.0f), 0, pm.M(23.0f), 0);
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        fwe.s(imageView, eve.D5, aveVar, PorterDuff.Mode.MULTIPLY);
        addView(imageView, f2i.e(-2, 40, (md6.a0 ? 5 : 3) | 16));
        TextView textView = new TextView(context);
        this.a = textView;
        textView.setLines(1);
        textView.setSingleLine(true);
        textView.setGravity(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        fwe.X(textView, eve.d5, aveVar);
        textView.setTextSize(1, 16.0f);
        addView(textView, f2i.e(-2, -2, (md6.a0 ? 5 : 3) | 16));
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
            textView.setPadding(md6.a0 ? 0 : pm.M(56.0f), 0, md6.a0 ? pm.M(56.0f) : 0, 0);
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

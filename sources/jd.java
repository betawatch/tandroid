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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class jd extends FrameLayout {
    public final TextView a;
    public final ImageView b;

    public jd(Context context, hvb hvbVar) {
        super(context);
        int i = lvb.I5;
        Drawable f0 = lvb.f0(lvb.v0(i, hvbVar), 2, -1);
        fwb M = jwb.M(i);
        setBackground(f0);
        jwb.j(this, f0, null, M, hvbVar);
        setPadding(pl.M(23.0f), 0, pl.M(23.0f), 0);
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        jwb.s(imageView, lvb.J5, hvbVar, PorterDuff.Mode.MULTIPLY);
        addView(imageView, j0f.e(-2, 40, (ag6.a0 ? 5 : 3) | 16));
        TextView textView = new TextView(context);
        this.a = textView;
        textView.setLines(1);
        textView.setSingleLine(true);
        textView.setGravity(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        jwb.X(textView, lvb.j5, hvbVar);
        textView.setTextSize(1, 16.0f);
        addView(textView, j0f.e(-2, -2, (ag6.a0 ? 5 : 3) | 16));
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
            textView.setPadding(ag6.a0 ? 0 : pl.M(56.0f), 0, ag6.a0 ? pl.M(56.0f) : 0, 0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(pl.M(48.0f), TLObject.FLAG_30));
    }

    public void setGravity(int i) {
        this.a.setGravity(i);
    }

    public void setTextColor(int i) {
        this.a.setTextColor(i);
    }
}

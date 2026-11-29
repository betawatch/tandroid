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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class be extends FrameLayout {
    public final TextView a;
    public final ImageView b;

    public be(Context context, wqb wqbVar) {
        super(context);
        int i = brb.I5;
        Drawable f0 = brb.f0(brb.v0(i, wqbVar), 2, -1);
        wrb M = asb.M(i);
        setBackground(f0);
        asb.j(this, f0, null, M, wqbVar);
        setPadding(hm.L(23.0f), 0, hm.L(23.0f), 0);
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        asb.s(imageView, brb.J5, wqbVar, PorterDuff.Mode.MULTIPLY);
        addView(imageView, dve.e(-2, 40, (nd6.a0 ? 5 : 3) | 16));
        TextView textView = new TextView(context);
        this.a = textView;
        textView.setLines(1);
        textView.setSingleLine(true);
        textView.setGravity(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        asb.X(textView, brb.j5, wqbVar);
        textView.setTextSize(1, 16.0f);
        addView(textView, dve.e(-2, -2, (nd6.a0 ? 5 : 3) | 16));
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
            textView.setPadding(nd6.a0 ? 0 : hm.L(56.0f), 0, nd6.a0 ? hm.L(56.0f) : 0, 0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(hm.L(48.0f), TLObject.FLAG_30));
    }

    public void setGravity(int i) {
        this.a.setGravity(i);
    }

    public void setTextColor(int i) {
        this.a.setTextColor(i);
    }
}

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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class ad extends FrameLayout {
    public final TextView a;
    public final ImageView b;

    public ad(Context context, kqb kqbVar) {
        super(context);
        int i = pqb.I5;
        Drawable f0 = pqb.f0(pqb.v0(i, kqbVar), 2, -1);
        jrb M = nrb.M(i);
        setBackground(f0);
        nrb.j(this, f0, null, M, kqbVar);
        setPadding(gl.M(23.0f), 0, gl.M(23.0f), 0);
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        nrb.s(imageView, pqb.J5, kqbVar, PorterDuff.Mode.MULTIPLY);
        addView(imageView, que.e(-2, 40, (sc6.a0 ? 5 : 3) | 16));
        TextView textView = new TextView(context);
        this.a = textView;
        textView.setLines(1);
        textView.setSingleLine(true);
        textView.setGravity(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        nrb.X(textView, pqb.j5, kqbVar);
        textView.setTextSize(1, 16.0f);
        addView(textView, que.e(-2, -2, (sc6.a0 ? 5 : 3) | 16));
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
            textView.setPadding(sc6.a0 ? 0 : gl.M(56.0f), 0, sc6.a0 ? gl.M(56.0f) : 0, 0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(gl.M(48.0f), TLObject.FLAG_30));
    }

    public void setGravity(int i) {
        this.a.setGravity(i);
    }

    public void setTextColor(int i) {
        this.a.setTextColor(i);
    }
}

// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class qj2 extends FrameLayout implements e8c {
    public final TextView a;
    public final ImageView b;
    public final FrameLayout c;
    public final h8c d;
    public int e;

    public qj2(Context context, h8c h8cVar) {
        super(context);
        this.d = h8cVar;
        FrameLayout frameLayout = new FrameLayout(context);
        this.c = frameLayout;
        frameLayout.setBackgroundResource(R.drawable.newmsg_divider);
        Drawable background = frameLayout.getBackground();
        int i = l8c.rf;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        n9c.x(frameLayout, background, i, h8cVar, mode);
        addView(frameLayout, mgf.d(-1, 27.0f, 51, 0.0f, 7.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        imageView.setImageResource(R.drawable.ic_ab_new);
        imageView.setColorFilter(new PorterDuffColorFilter(a(l8c.pf), mode));
        imageView.setPadding(0, cn.M(2.0f), 0, 0);
        frameLayout.addView(imageView, mgf.d(-2, -2.0f, 21, 0.0f, 0.0f, 10.0f, 0.0f));
        TextView textView = new TextView(context);
        this.a = textView;
        textView.setPadding(0, 0, 0, cn.M(1.0f));
        textView.setTextSize(1, 14.0f);
        n9c.X(textView, l8c.h1(h8cVar) ? l8c.Bi : l8c.qf, h8cVar);
        textView.setTypeface(cn.o());
        addView(textView, mgf.d(-2, -2.0f, 17, 32.0f, 0.0f, 32.0f, 0.0f));
        if (l8c.h1(h8cVar)) {
            int i2 = l8c.xi;
            n9c.B(frameLayout, l8c.Z(0, a(i2)), n9c.M(i2), h8cVar);
            imageView.setVisibility(8);
        }
    }

    public final int a(int i) {
        h8c h8cVar = this.d;
        Integer valueOf = h8cVar != null ? Integer.valueOf(h8cVar.h(i)) : null;
        return valueOf != null ? valueOf.intValue() : l8c.v0(null, i, false);
    }

    public FrameLayout getBackgroundLayout() {
        return this.c;
    }

    public ImageView getImageView() {
        return this.b;
    }

    public TextView getTextView() {
        return this.a;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cn.M(40.0f), TLObject.FLAG_30));
    }

    public void setText(String str) {
        this.a.setText(str);
    }

    @Override // e8c
    public final void updateColors() {
        try {
            int a = a(l8c.pf);
            ImageView imageView = this.b;
            if (imageView != null && a != this.e) {
                this.e = a;
                imageView.setColorFilter(new PorterDuffColorFilter(a, PorterDuff.Mode.MULTIPLY));
            }
            invalidate();
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    @Override // e8c
    public final void addColorKeys(HashSet hashSet) {
    }
}

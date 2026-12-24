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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class jh2 extends FrameLayout implements h0c {
    public final TextView a;
    public final ImageView b;
    public final FrameLayout c;
    public final k0c d;
    public int e;

    public jh2(Context context, k0c k0cVar) {
        super(context);
        this.d = k0cVar;
        FrameLayout frameLayout = new FrameLayout(context);
        this.c = frameLayout;
        frameLayout.setBackgroundResource(R.drawable.newmsg_divider);
        Drawable background = frameLayout.getBackground();
        int i = p0c.rf;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        r1c.x(frameLayout, background, i, k0cVar, mode);
        addView(frameLayout, o6f.d(-1, 27.0f, 51, 0.0f, 7.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        imageView.setImageResource(R.drawable.ic_ab_new);
        imageView.setColorFilter(new PorterDuffColorFilter(a(p0c.pf), mode));
        imageView.setPadding(0, bm.M(2.0f), 0, 0);
        frameLayout.addView(imageView, o6f.d(-2, -2.0f, 21, 0.0f, 0.0f, 10.0f, 0.0f));
        TextView textView = new TextView(context);
        this.a = textView;
        textView.setPadding(0, 0, 0, bm.M(1.0f));
        textView.setTextSize(1, 14.0f);
        r1c.X(textView, p0c.g1(k0cVar) ? p0c.Bi : p0c.qf, k0cVar);
        textView.setTypeface(bm.o());
        addView(textView, o6f.d(-2, -2.0f, 17, 32.0f, 0.0f, 32.0f, 0.0f));
        if (p0c.g1(k0cVar)) {
            int i2 = p0c.xi;
            r1c.B(frameLayout, p0c.Z(0, a(i2)), r1c.M(i2), k0cVar);
            imageView.setVisibility(8);
        }
    }

    public final int a(int i) {
        k0c k0cVar = this.d;
        Integer valueOf = k0cVar != null ? Integer.valueOf(k0cVar.h(i)) : null;
        return valueOf != null ? valueOf.intValue() : p0c.v0(null, i, false);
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
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(40.0f), TLObject.FLAG_30));
    }

    public void setText(String str) {
        this.a.setText(str);
    }

    @Override // h0c
    public final void updateColors() {
        try {
            int a = a(p0c.pf);
            ImageView imageView = this.b;
            if (imageView != null && a != this.e) {
                this.e = a;
                imageView.setColorFilter(new PorterDuffColorFilter(a, PorterDuff.Mode.MULTIPLY));
            }
            invalidate();
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override // h0c
    public final void addColorKeys(HashSet hashSet) {
    }
}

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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class gj2 extends FrameLayout implements ypd {
    public final TextView a;
    public final ImageView b;
    public final FrameLayout c;
    public final bqd d;
    public int e;

    public gj2(Context context, bqd bqdVar) {
        super(context);
        this.d = bqdVar;
        FrameLayout frameLayout = new FrameLayout(context);
        this.c = frameLayout;
        frameLayout.setBackgroundResource(R.drawable.newmsg_divider);
        Drawable background = frameLayout.getBackground();
        int i = fqd.rf;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        hrd.x(frameLayout, background, i, bqdVar, mode);
        addView(frameLayout, hyg.d(-1, 27.0f, 51, 0.0f, 7.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        imageView.setImageResource(R.drawable.ic_ab_new);
        imageView.setColorFilter(new PorterDuffColorFilter(a(fqd.pf), mode));
        imageView.setPadding(0, an.M(2.0f), 0, 0);
        frameLayout.addView(imageView, hyg.d(-2, -2.0f, 21, 0.0f, 0.0f, 10.0f, 0.0f));
        TextView textView = new TextView(context);
        this.a = textView;
        textView.setPadding(0, 0, 0, an.M(1.0f));
        textView.setTextSize(1, 14.0f);
        hrd.X(textView, fqd.h1(bqdVar) ? fqd.Bi : fqd.qf, bqdVar);
        textView.setTypeface(an.o());
        addView(textView, hyg.d(-2, -2.0f, 17, 32.0f, 0.0f, 32.0f, 0.0f));
        if (fqd.h1(bqdVar)) {
            int i2 = fqd.xi;
            hrd.B(frameLayout, fqd.Z(0, a(i2)), hrd.M(i2), bqdVar);
            imageView.setVisibility(8);
        }
    }

    public final int a(int i) {
        bqd bqdVar = this.d;
        Integer valueOf = bqdVar != null ? Integer.valueOf(bqdVar.h(i)) : null;
        return valueOf != null ? valueOf.intValue() : fqd.v0(null, i, false);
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
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(an.M(40.0f), TLObject.FLAG_30));
    }

    public void setText(String str) {
        this.a.setText(str);
    }

    @Override // ypd
    public final void updateColors() {
        try {
            int a = a(fqd.pf);
            ImageView imageView = this.b;
            if (imageView != null && a != this.e) {
                this.e = a;
                imageView.setColorFilter(new PorterDuffColorFilter(a, PorterDuff.Mode.MULTIPLY));
            }
            invalidate();
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }

    @Override // ypd
    public final void addColorKeys(HashSet hashSet) {
    }
}

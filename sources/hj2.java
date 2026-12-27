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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class hj2 extends FrameLayout implements hrd {
    public final TextView a;
    public final ImageView b;
    public final FrameLayout c;
    public final krd d;
    public int e;

    public hj2(Context context, krd krdVar) {
        super(context);
        this.d = krdVar;
        FrameLayout frameLayout = new FrameLayout(context);
        this.c = frameLayout;
        frameLayout.setBackgroundResource(R.drawable.newmsg_divider);
        Drawable background = frameLayout.getBackground();
        int i = ord.rf;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        qsd.x(frameLayout, background, i, krdVar, mode);
        addView(frameLayout, tzg.d(-1, 27.0f, 51, 0.0f, 7.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        imageView.setImageResource(R.drawable.ic_ab_new);
        imageView.setColorFilter(new PorterDuffColorFilter(a(ord.pf), mode));
        imageView.setPadding(0, an.M(2.0f), 0, 0);
        frameLayout.addView(imageView, tzg.d(-2, -2.0f, 21, 0.0f, 0.0f, 10.0f, 0.0f));
        TextView textView = new TextView(context);
        this.a = textView;
        textView.setPadding(0, 0, 0, an.M(1.0f));
        textView.setTextSize(1, 14.0f);
        qsd.X(textView, ord.h1(krdVar) ? ord.Bi : ord.qf, krdVar);
        textView.setTypeface(an.o());
        addView(textView, tzg.d(-2, -2.0f, 17, 32.0f, 0.0f, 32.0f, 0.0f));
        if (ord.h1(krdVar)) {
            int i2 = ord.xi;
            qsd.B(frameLayout, ord.Z(0, a(i2)), qsd.M(i2), krdVar);
            imageView.setVisibility(8);
        }
    }

    public final int a(int i) {
        krd krdVar = this.d;
        Integer valueOf = krdVar != null ? Integer.valueOf(krdVar.h(i)) : null;
        return valueOf != null ? valueOf.intValue() : ord.v0(null, i, false);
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

    @Override // hrd
    public final void updateColors() {
        try {
            int a = a(ord.pf);
            ImageView imageView = this.b;
            if (imageView != null && a != this.e) {
                this.e = a;
                imageView.setColorFilter(new PorterDuffColorFilter(a, PorterDuff.Mode.MULTIPLY));
            }
            invalidate();
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    @Override // hrd
    public final void addColorKeys(HashSet hashSet) {
    }
}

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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class oj2 extends FrameLayout implements w6c {
    public final TextView a;
    public final ImageView b;
    public final FrameLayout c;
    public final z6c d;
    public int e;

    public oj2(Context context, z6c z6cVar) {
        super(context);
        this.d = z6cVar;
        FrameLayout frameLayout = new FrameLayout(context);
        this.c = frameLayout;
        frameLayout.setBackgroundResource(R.drawable.newmsg_divider);
        Drawable background = frameLayout.getBackground();
        int i = d7c.rf;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        f8c.x(frameLayout, background, i, z6cVar, mode);
        addView(frameLayout, eff.d(-1, 27.0f, 51, 0.0f, 7.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        imageView.setImageResource(R.drawable.ic_ab_new);
        imageView.setColorFilter(new PorterDuffColorFilter(a(d7c.pf), mode));
        imageView.setPadding(0, cn.M(2.0f), 0, 0);
        frameLayout.addView(imageView, eff.d(-2, -2.0f, 21, 0.0f, 0.0f, 10.0f, 0.0f));
        TextView textView = new TextView(context);
        this.a = textView;
        textView.setPadding(0, 0, 0, cn.M(1.0f));
        textView.setTextSize(1, 14.0f);
        f8c.X(textView, d7c.h1(z6cVar) ? d7c.Bi : d7c.qf, z6cVar);
        textView.setTypeface(cn.o());
        addView(textView, eff.d(-2, -2.0f, 17, 32.0f, 0.0f, 32.0f, 0.0f));
        if (d7c.h1(z6cVar)) {
            int i2 = d7c.xi;
            f8c.B(frameLayout, d7c.Z(0, a(i2)), f8c.M(i2), z6cVar);
            imageView.setVisibility(8);
        }
    }

    public final int a(int i) {
        z6c z6cVar = this.d;
        Integer valueOf = z6cVar != null ? Integer.valueOf(z6cVar.h(i)) : null;
        return valueOf != null ? valueOf.intValue() : d7c.v0(null, i, false);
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

    @Override // w6c
    public final void updateColors() {
        try {
            int a = a(d7c.pf);
            ImageView imageView = this.b;
            if (imageView != null && a != this.e) {
                this.e = a;
                imageView.setColorFilter(new PorterDuffColorFilter(a, PorterDuff.Mode.MULTIPLY));
            }
            invalidate();
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    @Override // w6c
    public final void addColorKeys(HashSet hashSet) {
    }
}

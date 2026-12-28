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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class ug2 extends FrameLayout implements tie {
    public final TextView a;
    public final ImageView b;
    public final FrameLayout c;
    public final wie d;
    public int e;

    public ug2(Context context, wie wieVar) {
        super(context);
        this.d = wieVar;
        FrameLayout frameLayout = new FrameLayout(context);
        this.c = frameLayout;
        frameLayout.setBackgroundResource(R.drawable.newmsg_divider);
        Drawable background = frameLayout.getBackground();
        int i = aje.rf;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        cke.x(frameLayout, background, i, wieVar, mode);
        addView(frameLayout, nqh.d(-1, 27.0f, 51, 0.0f, 7.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        imageView.setImageResource(R.drawable.ic_ab_new);
        imageView.setColorFilter(new PorterDuffColorFilter(a(aje.pf), mode));
        imageView.setPadding(0, nm.M(2.0f), 0, 0);
        frameLayout.addView(imageView, nqh.d(-2, -2.0f, 21, 0.0f, 0.0f, 10.0f, 0.0f));
        TextView textView = new TextView(context);
        this.a = textView;
        textView.setPadding(0, 0, 0, nm.M(1.0f));
        textView.setTextSize(1, 14.0f);
        cke.X(textView, aje.h1(wieVar) ? aje.Bi : aje.qf, wieVar);
        textView.setTypeface(nm.o());
        addView(textView, nqh.d(-2, -2.0f, 17, 32.0f, 0.0f, 32.0f, 0.0f));
        if (aje.h1(wieVar)) {
            int i2 = aje.xi;
            cke.B(frameLayout, aje.Z(0, a(i2)), cke.M(i2), wieVar);
            imageView.setVisibility(8);
        }
    }

    public final int a(int i) {
        wie wieVar = this.d;
        Integer valueOf = wieVar != null ? Integer.valueOf(wieVar.h(i)) : null;
        return valueOf != null ? valueOf.intValue() : aje.v0(null, i, false);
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
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(nm.M(40.0f), TLObject.FLAG_30));
    }

    public void setText(String str) {
        this.a.setText(str);
    }

    @Override // tie
    public final void updateColors() {
        try {
            int a = a(aje.pf);
            ImageView imageView = this.b;
            if (imageView != null && a != this.e) {
                this.e = a;
                imageView.setColorFilter(new PorterDuffColorFilter(a, PorterDuff.Mode.MULTIPLY));
            }
            invalidate();
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    @Override // tie
    public final void addColorKeys(HashSet hashSet) {
    }
}

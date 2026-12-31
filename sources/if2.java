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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class if2 extends FrameLayout implements tue {
    public final TextView a;
    public final ImageView b;
    public final FrameLayout c;
    public final wue d;
    public int e;

    public if2(Context context, wue wueVar) {
        super(context);
        this.d = wueVar;
        FrameLayout frameLayout = new FrameLayout(context);
        this.c = frameLayout;
        frameLayout.setBackgroundResource(R.drawable.newmsg_divider);
        Drawable background = frameLayout.getBackground();
        int i = ave.rf;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        bwe.x(frameLayout, background, i, wueVar, mode);
        addView(frameLayout, g2i.d(-1, 27.0f, 51, 0.0f, 7.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        imageView.setImageResource(R.drawable.ic_ab_new);
        imageView.setColorFilter(new PorterDuffColorFilter(a(ave.pf), mode));
        imageView.setPadding(0, pm.M(2.0f), 0, 0);
        frameLayout.addView(imageView, g2i.d(-2, -2.0f, 21, 0.0f, 0.0f, 10.0f, 0.0f));
        TextView textView = new TextView(context);
        this.a = textView;
        textView.setPadding(0, 0, 0, pm.M(1.0f));
        textView.setTextSize(1, 14.0f);
        bwe.X(textView, ave.h1(wueVar) ? ave.Bi : ave.qf, wueVar);
        textView.setTypeface(pm.o());
        addView(textView, g2i.d(-2, -2.0f, 17, 32.0f, 0.0f, 32.0f, 0.0f));
        if (ave.h1(wueVar)) {
            int i2 = ave.xi;
            bwe.B(frameLayout, ave.Z(0, a(i2)), bwe.M(i2), wueVar);
            imageView.setVisibility(8);
        }
    }

    public final int a(int i) {
        wue wueVar = this.d;
        Integer valueOf = wueVar != null ? Integer.valueOf(wueVar.h(i)) : null;
        return valueOf != null ? valueOf.intValue() : ave.v0(null, i, false);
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
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pm.M(40.0f), TLObject.FLAG_30));
    }

    public void setText(String str) {
        this.a.setText(str);
    }

    @Override // tue
    public final void updateColors() {
        try {
            int a = a(ave.pf);
            ImageView imageView = this.b;
            if (imageView != null && a != this.e) {
                this.e = a;
                imageView.setColorFilter(new PorterDuffColorFilter(a, PorterDuff.Mode.MULTIPLY));
            }
            invalidate();
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override // tue
    public final void addColorKeys(HashSet hashSet) {
    }
}

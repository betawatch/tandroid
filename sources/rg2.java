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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class rg2 extends FrameLayout implements otb {
    public final TextView a;
    public final ImageView b;
    public final FrameLayout c;
    public final rtb d;
    public int e;

    public rg2(Context context, rtb rtbVar) {
        super(context);
        this.d = rtbVar;
        FrameLayout frameLayout = new FrameLayout(context);
        this.c = frameLayout;
        frameLayout.setBackgroundResource(R.drawable.newmsg_divider);
        Drawable background = frameLayout.getBackground();
        int i = wtb.xf;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        uub.x(frameLayout, background, i, rtbVar, mode);
        addView(frameLayout, sye.d(-1, 27.0f, 51, 0.0f, 7.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        imageView.setImageResource(R.drawable.ic_ab_new);
        imageView.setColorFilter(new PorterDuffColorFilter(a(wtb.vf), mode));
        imageView.setPadding(0, ol.M(2.0f), 0, 0);
        frameLayout.addView(imageView, sye.d(-2, -2.0f, 21, 0.0f, 0.0f, 10.0f, 0.0f));
        TextView textView = new TextView(context);
        this.a = textView;
        textView.setPadding(0, 0, 0, ol.M(1.0f));
        textView.setTextSize(1, 14.0f);
        uub.X(textView, wtb.g1(rtbVar) ? wtb.Fa : wtb.wf, rtbVar);
        textView.setTypeface(ol.o());
        addView(textView, sye.d(-2, -2.0f, 17, 32.0f, 0.0f, 32.0f, 0.0f));
        if (wtb.g1(rtbVar)) {
            int i2 = wtb.Ea;
            uub.B(frameLayout, wtb.b0(0, a(i2)), uub.M(i2), rtbVar);
            imageView.setVisibility(8);
        }
    }

    public final int a(int i) {
        rtb rtbVar = this.d;
        Integer valueOf = rtbVar != null ? Integer.valueOf(rtbVar.i(i)) : null;
        return valueOf != null ? valueOf.intValue() : wtb.w0(null, i, false);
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
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ol.M(40.0f), TLObject.FLAG_30));
    }

    public void setText(String str) {
        this.a.setText(str);
    }

    @Override // otb
    public final void updateColors() {
        try {
            int a = a(wtb.vf);
            ImageView imageView = this.b;
            if (imageView != null && a != this.e) {
                this.e = a;
                imageView.setColorFilter(new PorterDuffColorFilter(a, PorterDuff.Mode.MULTIPLY));
            }
            invalidate();
        } catch (Exception e) {
            ue4.g(e, true);
        }
    }

    @Override // otb
    public final void addColorKeys(HashSet hashSet) {
    }
}

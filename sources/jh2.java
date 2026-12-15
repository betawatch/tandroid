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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class jh2 extends FrameLayout implements xxb {
    public final TextView a;
    public final ImageView b;
    public final FrameLayout c;
    public final ayb d;
    public int e;

    public jh2(Context context, ayb aybVar) {
        super(context);
        this.d = aybVar;
        FrameLayout frameLayout = new FrameLayout(context);
        this.c = frameLayout;
        frameLayout.setBackgroundResource(R.drawable.newmsg_divider);
        Drawable background = frameLayout.getBackground();
        int i = eyb.rf;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        gzb.x(frameLayout, background, i, aybVar, mode);
        addView(frameLayout, j3f.d(-1, 27.0f, 51, 0.0f, 7.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        imageView.setImageResource(R.drawable.ic_ab_new);
        imageView.setColorFilter(new PorterDuffColorFilter(a(eyb.pf), mode));
        imageView.setPadding(0, bm.M(2.0f), 0, 0);
        frameLayout.addView(imageView, j3f.d(-2, -2.0f, 21, 0.0f, 0.0f, 10.0f, 0.0f));
        TextView textView = new TextView(context);
        this.a = textView;
        textView.setPadding(0, 0, 0, bm.M(1.0f));
        textView.setTextSize(1, 14.0f);
        gzb.X(textView, eyb.g1(aybVar) ? eyb.za : eyb.qf, aybVar);
        textView.setTypeface(bm.o());
        addView(textView, j3f.d(-2, -2.0f, 17, 32.0f, 0.0f, 32.0f, 0.0f));
        if (eyb.g1(aybVar)) {
            int i2 = eyb.ya;
            gzb.B(frameLayout, eyb.Y(0, a(i2)), gzb.M(i2), aybVar);
            imageView.setVisibility(8);
        }
    }

    public final int a(int i) {
        ayb aybVar = this.d;
        Integer valueOf = aybVar != null ? Integer.valueOf(aybVar.i(i)) : null;
        return valueOf != null ? valueOf.intValue() : eyb.v0(null, i, false);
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

    @Override // xxb
    public final void updateColors() {
        try {
            int a = a(eyb.pf);
            ImageView imageView = this.b;
            if (imageView != null && a != this.e) {
                this.e = a;
                imageView.setColorFilter(new PorterDuffColorFilter(a, PorterDuff.Mode.MULTIPLY));
            }
            invalidate();
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    @Override // xxb
    public final void addColorKeys(HashSet hashSet) {
    }
}

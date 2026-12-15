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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class jh2 extends FrameLayout implements zxb {
    public final TextView a;
    public final ImageView b;
    public final FrameLayout c;
    public final cyb d;
    public int e;

    public jh2(Context context, cyb cybVar) {
        super(context);
        this.d = cybVar;
        FrameLayout frameLayout = new FrameLayout(context);
        this.c = frameLayout;
        frameLayout.setBackgroundResource(R.drawable.newmsg_divider);
        Drawable background = frameLayout.getBackground();
        int i = gyb.rf;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        izb.x(frameLayout, background, i, cybVar, mode);
        addView(frameLayout, l3f.d(-1, 27.0f, 51, 0.0f, 7.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        imageView.setImageResource(R.drawable.ic_ab_new);
        imageView.setColorFilter(new PorterDuffColorFilter(a(gyb.pf), mode));
        imageView.setPadding(0, bm.M(2.0f), 0, 0);
        frameLayout.addView(imageView, l3f.d(-2, -2.0f, 21, 0.0f, 0.0f, 10.0f, 0.0f));
        TextView textView = new TextView(context);
        this.a = textView;
        textView.setPadding(0, 0, 0, bm.M(1.0f));
        textView.setTextSize(1, 14.0f);
        izb.X(textView, gyb.g1(cybVar) ? gyb.za : gyb.qf, cybVar);
        textView.setTypeface(bm.o());
        addView(textView, l3f.d(-2, -2.0f, 17, 32.0f, 0.0f, 32.0f, 0.0f));
        if (gyb.g1(cybVar)) {
            int i2 = gyb.ya;
            izb.B(frameLayout, gyb.Y(0, a(i2)), izb.M(i2), cybVar);
            imageView.setVisibility(8);
        }
    }

    public final int a(int i) {
        cyb cybVar = this.d;
        Integer valueOf = cybVar != null ? Integer.valueOf(cybVar.i(i)) : null;
        return valueOf != null ? valueOf.intValue() : gyb.v0(null, i, false);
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

    @Override // zxb
    public final void updateColors() {
        try {
            int a = a(gyb.pf);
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

    @Override // zxb
    public final void addColorKeys(HashSet hashSet) {
    }
}

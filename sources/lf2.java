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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class lf2 extends FrameLayout implements qrb {
    public final TextView a;
    public final ImageView b;
    public final FrameLayout c;
    public final trb d;
    public int e;

    public lf2(Context context, trb trbVar) {
        super(context);
        this.d = trbVar;
        FrameLayout frameLayout = new FrameLayout(context);
        this.c = frameLayout;
        frameLayout.setBackgroundResource(R.drawable.newmsg_divider);
        Drawable background = frameLayout.getBackground();
        int i = xrb.xf;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        vsb.x(frameLayout, background, i, trbVar, mode);
        addView(frameLayout, rwe.d(-1, 27.0f, 51, 0.0f, 7.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        imageView.setImageResource(R.drawable.ic_ab_new);
        imageView.setColorFilter(new PorterDuffColorFilter(a(xrb.vf), mode));
        imageView.setPadding(0, hl.M(2.0f), 0, 0);
        frameLayout.addView(imageView, rwe.d(-2, -2.0f, 21, 0.0f, 0.0f, 10.0f, 0.0f));
        TextView textView = new TextView(context);
        this.a = textView;
        textView.setPadding(0, 0, 0, hl.M(1.0f));
        textView.setTextSize(1, 14.0f);
        vsb.X(textView, xrb.g1(trbVar) ? xrb.Fa : xrb.wf, trbVar);
        textView.setTypeface(hl.o());
        addView(textView, rwe.d(-2, -2.0f, 17, 32.0f, 0.0f, 32.0f, 0.0f));
        if (xrb.g1(trbVar)) {
            int i2 = xrb.Ea;
            vsb.B(frameLayout, xrb.b0(0, a(i2)), vsb.M(i2), trbVar);
            imageView.setVisibility(8);
        }
    }

    public final int a(int i) {
        trb trbVar = this.d;
        Integer valueOf = trbVar != null ? Integer.valueOf(trbVar.h(i)) : null;
        return valueOf != null ? valueOf.intValue() : xrb.w0(null, i, false);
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
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(hl.M(40.0f), TLObject.FLAG_30));
    }

    public void setText(String str) {
        this.a.setText(str);
    }

    @Override // qrb
    public final void updateColors() {
        try {
            int a = a(xrb.vf);
            ImageView imageView = this.b;
            if (imageView != null && a != this.e) {
                this.e = a;
                imageView.setColorFilter(new PorterDuffColorFilter(a, PorterDuff.Mode.MULTIPLY));
            }
            invalidate();
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    @Override // qrb
    public final void addColorKeys(HashSet hashSet) {
    }
}

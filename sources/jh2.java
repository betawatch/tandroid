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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class jh2 extends FrameLayout implements oxb {
    public final TextView a;
    public final ImageView b;
    public final FrameLayout c;
    public final rxb d;
    public int e;

    public jh2(Context context, rxb rxbVar) {
        super(context);
        this.d = rxbVar;
        FrameLayout frameLayout = new FrameLayout(context);
        this.c = frameLayout;
        frameLayout.setBackgroundResource(R.drawable.newmsg_divider);
        Drawable background = frameLayout.getBackground();
        int i = vxb.rf;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        xyb.x(frameLayout, background, i, rxbVar, mode);
        addView(frameLayout, x2f.d(-1, 27.0f, 51, 0.0f, 7.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        imageView.setImageResource(R.drawable.ic_ab_new);
        imageView.setColorFilter(new PorterDuffColorFilter(a(vxb.pf), mode));
        imageView.setPadding(0, bm.M(2.0f), 0, 0);
        frameLayout.addView(imageView, x2f.d(-2, -2.0f, 21, 0.0f, 0.0f, 10.0f, 0.0f));
        TextView textView = new TextView(context);
        this.a = textView;
        textView.setPadding(0, 0, 0, bm.M(1.0f));
        textView.setTextSize(1, 14.0f);
        xyb.X(textView, vxb.g1(rxbVar) ? vxb.za : vxb.qf, rxbVar);
        textView.setTypeface(bm.o());
        addView(textView, x2f.d(-2, -2.0f, 17, 32.0f, 0.0f, 32.0f, 0.0f));
        if (vxb.g1(rxbVar)) {
            int i2 = vxb.ya;
            xyb.B(frameLayout, vxb.Y(0, a(i2)), xyb.M(i2), rxbVar);
            imageView.setVisibility(8);
        }
    }

    public final int a(int i) {
        rxb rxbVar = this.d;
        Integer valueOf = rxbVar != null ? Integer.valueOf(rxbVar.i(i)) : null;
        return valueOf != null ? valueOf.intValue() : vxb.v0(null, i, false);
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

    @Override // oxb
    public final void updateColors() {
        try {
            int a = a(vxb.pf);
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

    @Override // oxb
    public final void addColorKeys(HashSet hashSet) {
    }
}

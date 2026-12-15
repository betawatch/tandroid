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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class jh2 extends FrameLayout implements vxb {
    public final TextView a;
    public final ImageView b;
    public final FrameLayout c;
    public final yxb d;
    public int e;

    public jh2(Context context, yxb yxbVar) {
        super(context);
        this.d = yxbVar;
        FrameLayout frameLayout = new FrameLayout(context);
        this.c = frameLayout;
        frameLayout.setBackgroundResource(R.drawable.newmsg_divider);
        Drawable background = frameLayout.getBackground();
        int i = cyb.rf;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        ezb.x(frameLayout, background, i, yxbVar, mode);
        addView(frameLayout, h3f.d(-1, 27.0f, 51, 0.0f, 7.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        imageView.setImageResource(R.drawable.ic_ab_new);
        imageView.setColorFilter(new PorterDuffColorFilter(a(cyb.pf), mode));
        imageView.setPadding(0, bm.M(2.0f), 0, 0);
        frameLayout.addView(imageView, h3f.d(-2, -2.0f, 21, 0.0f, 0.0f, 10.0f, 0.0f));
        TextView textView = new TextView(context);
        this.a = textView;
        textView.setPadding(0, 0, 0, bm.M(1.0f));
        textView.setTextSize(1, 14.0f);
        ezb.X(textView, cyb.g1(yxbVar) ? cyb.za : cyb.qf, yxbVar);
        textView.setTypeface(bm.o());
        addView(textView, h3f.d(-2, -2.0f, 17, 32.0f, 0.0f, 32.0f, 0.0f));
        if (cyb.g1(yxbVar)) {
            int i2 = cyb.ya;
            ezb.B(frameLayout, cyb.Y(0, a(i2)), ezb.M(i2), yxbVar);
            imageView.setVisibility(8);
        }
    }

    public final int a(int i) {
        yxb yxbVar = this.d;
        Integer valueOf = yxbVar != null ? Integer.valueOf(yxbVar.i(i)) : null;
        return valueOf != null ? valueOf.intValue() : cyb.v0(null, i, false);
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

    @Override // vxb
    public final void updateColors() {
        try {
            int a = a(cyb.pf);
            ImageView imageView = this.b;
            if (imageView != null && a != this.e) {
                this.e = a;
                imageView.setColorFilter(new PorterDuffColorFilter(a, PorterDuff.Mode.MULTIPLY));
            }
            invalidate();
        } catch (Exception e) {
            bg4.g(e, true);
        }
    }

    @Override // vxb
    public final void addColorKeys(HashSet hashSet) {
    }
}

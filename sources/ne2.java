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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ne2 extends FrameLayout implements xue {
    public final TextView a;
    public final ImageView b;
    public final FrameLayout c;
    public final ave d;
    public int e;

    public ne2(Context context, ave aveVar) {
        super(context);
        this.d = aveVar;
        FrameLayout frameLayout = new FrameLayout(context);
        this.c = frameLayout;
        frameLayout.setBackgroundResource(R.drawable.newmsg_divider);
        Drawable background = frameLayout.getBackground();
        int i = eve.rf;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        fwe.x(frameLayout, background, i, aveVar, mode);
        addView(frameLayout, f2i.d(-1, 27.0f, 51, 0.0f, 7.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        imageView.setImageResource(R.drawable.ic_ab_new);
        imageView.setColorFilter(new PorterDuffColorFilter(a(eve.pf), mode));
        imageView.setPadding(0, pm.M(2.0f), 0, 0);
        frameLayout.addView(imageView, f2i.d(-2, -2.0f, 21, 0.0f, 0.0f, 10.0f, 0.0f));
        TextView textView = new TextView(context);
        this.a = textView;
        textView.setPadding(0, 0, 0, pm.M(1.0f));
        textView.setTextSize(1, 14.0f);
        fwe.X(textView, eve.h1(aveVar) ? eve.Bi : eve.qf, aveVar);
        textView.setTypeface(pm.o());
        addView(textView, f2i.d(-2, -2.0f, 17, 32.0f, 0.0f, 32.0f, 0.0f));
        if (eve.h1(aveVar)) {
            int i2 = eve.xi;
            fwe.B(frameLayout, eve.Z(0, a(i2)), fwe.M(i2), aveVar);
            imageView.setVisibility(8);
        }
    }

    public final int a(int i) {
        ave aveVar = this.d;
        Integer valueOf = aveVar != null ? Integer.valueOf(aveVar.h(i)) : null;
        return valueOf != null ? valueOf.intValue() : eve.v0(null, i, false);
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

    @Override // xue
    public final void updateColors() {
        try {
            int a = a(eve.pf);
            ImageView imageView = this.b;
            if (imageView != null && a != this.e) {
                this.e = a;
                imageView.setColorFilter(new PorterDuffColorFilter(a, PorterDuff.Mode.MULTIPLY));
            }
            invalidate();
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    @Override // xue
    public final void addColorKeys(HashSet hashSet) {
    }
}

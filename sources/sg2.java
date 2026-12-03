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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class sg2 extends FrameLayout implements ptb {
    public final TextView a;
    public final ImageView b;
    public final FrameLayout c;
    public final stb d;
    public int e;

    public sg2(Context context, stb stbVar) {
        super(context);
        this.d = stbVar;
        FrameLayout frameLayout = new FrameLayout(context);
        this.c = frameLayout;
        frameLayout.setBackgroundResource(R.drawable.newmsg_divider);
        Drawable background = frameLayout.getBackground();
        int i = wtb.xf;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        uub.x(frameLayout, background, i, stbVar, mode);
        addView(frameLayout, sye.d(-1, 27.0f, 51, 0.0f, 7.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        imageView.setImageResource(R.drawable.ic_ab_new);
        imageView.setColorFilter(new PorterDuffColorFilter(a(wtb.vf), mode));
        imageView.setPadding(0, pl.M(2.0f), 0, 0);
        frameLayout.addView(imageView, sye.d(-2, -2.0f, 21, 0.0f, 0.0f, 10.0f, 0.0f));
        TextView textView = new TextView(context);
        this.a = textView;
        textView.setPadding(0, 0, 0, pl.M(1.0f));
        textView.setTextSize(1, 14.0f);
        uub.X(textView, wtb.g1(stbVar) ? wtb.Fa : wtb.wf, stbVar);
        textView.setTypeface(pl.o());
        addView(textView, sye.d(-2, -2.0f, 17, 32.0f, 0.0f, 32.0f, 0.0f));
        if (wtb.g1(stbVar)) {
            int i2 = wtb.Ea;
            uub.B(frameLayout, wtb.b0(0, a(i2)), uub.M(i2), stbVar);
            imageView.setVisibility(8);
        }
    }

    public final int a(int i) {
        stb stbVar = this.d;
        Integer valueOf = stbVar != null ? Integer.valueOf(stbVar.i(i)) : null;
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
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pl.M(40.0f), TLObject.FLAG_30));
    }

    public void setText(String str) {
        this.a.setText(str);
    }

    @Override // ptb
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
            ve4.g(e, true);
        }
    }

    @Override // ptb
    public final void addColorKeys(HashSet hashSet) {
    }
}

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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class kf2 extends FrameLayout implements hqb {
    public final TextView a;
    public final ImageView b;
    public final FrameLayout c;
    public final kqb d;
    public int e;

    public kf2(Context context, kqb kqbVar) {
        super(context);
        this.d = kqbVar;
        FrameLayout frameLayout = new FrameLayout(context);
        this.c = frameLayout;
        frameLayout.setBackgroundResource(R.drawable.newmsg_divider);
        Drawable background = frameLayout.getBackground();
        int i = pqb.xf;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        nrb.x(frameLayout, background, i, kqbVar, mode);
        addView(frameLayout, que.d(-1, 27.0f, 51, 0.0f, 7.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        imageView.setImageResource(R.drawable.ic_ab_new);
        imageView.setColorFilter(new PorterDuffColorFilter(a(pqb.vf), mode));
        imageView.setPadding(0, gl.M(2.0f), 0, 0);
        frameLayout.addView(imageView, que.d(-2, -2.0f, 21, 0.0f, 0.0f, 10.0f, 0.0f));
        TextView textView = new TextView(context);
        this.a = textView;
        textView.setPadding(0, 0, 0, gl.M(1.0f));
        textView.setTextSize(1, 14.0f);
        nrb.X(textView, pqb.g1(kqbVar) ? pqb.Fa : pqb.wf, kqbVar);
        textView.setTypeface(gl.o());
        addView(textView, que.d(-2, -2.0f, 17, 32.0f, 0.0f, 32.0f, 0.0f));
        if (pqb.g1(kqbVar)) {
            int i2 = pqb.Ea;
            nrb.B(frameLayout, pqb.b0(0, a(i2)), nrb.M(i2), kqbVar);
            imageView.setVisibility(8);
        }
    }

    public final int a(int i) {
        kqb kqbVar = this.d;
        Integer valueOf = kqbVar != null ? Integer.valueOf(kqbVar.h(i)) : null;
        return valueOf != null ? valueOf.intValue() : pqb.w0(null, i, false);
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
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(gl.M(40.0f), TLObject.FLAG_30));
    }

    public void setText(String str) {
        this.a.setText(str);
    }

    @Override // hqb
    public final void updateColors() {
        try {
            int a = a(pqb.vf);
            ImageView imageView = this.b;
            if (imageView != null && a != this.e) {
                this.e = a;
                imageView.setColorFilter(new PorterDuffColorFilter(a, PorterDuff.Mode.MULTIPLY));
            }
            invalidate();
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    @Override // hqb
    public final void addColorKeys(HashSet hashSet) {
    }
}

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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class mi2 extends FrameLayout implements c6c {
    public final TextView a;
    public final ImageView b;
    public final FrameLayout c;
    public final f6c d;
    public int e;

    public mi2(Context context, f6c f6cVar) {
        super(context);
        this.d = f6cVar;
        FrameLayout frameLayout = new FrameLayout(context);
        this.c = frameLayout;
        frameLayout.setBackgroundResource(R.drawable.newmsg_divider);
        Drawable background = frameLayout.getBackground();
        int i = j6c.rf;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        m7c.x(frameLayout, background, i, f6cVar, mode);
        addView(frameLayout, zdf.d(-1, 27.0f, 51, 0.0f, 7.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        imageView.setImageResource(R.drawable.ic_ab_new);
        imageView.setColorFilter(new PorterDuffColorFilter(a(j6c.pf), mode));
        imageView.setPadding(0, cm.M(2.0f), 0, 0);
        frameLayout.addView(imageView, zdf.d(-2, -2.0f, 21, 0.0f, 0.0f, 10.0f, 0.0f));
        TextView textView = new TextView(context);
        this.a = textView;
        textView.setPadding(0, 0, 0, cm.M(1.0f));
        textView.setTextSize(1, 14.0f);
        m7c.X(textView, j6c.g1(f6cVar) ? j6c.za : j6c.qf, f6cVar);
        textView.setTypeface(cm.o());
        addView(textView, zdf.d(-2, -2.0f, 17, 32.0f, 0.0f, 32.0f, 0.0f));
        if (j6c.g1(f6cVar)) {
            int i2 = j6c.ya;
            m7c.B(frameLayout, j6c.Y(0, a(i2)), m7c.M(i2), f6cVar);
            imageView.setVisibility(8);
        }
    }

    public final int a(int i) {
        f6c f6cVar = this.d;
        Integer valueOf = f6cVar != null ? Integer.valueOf(f6cVar.i(i)) : null;
        return valueOf != null ? valueOf.intValue() : j6c.v0(null, i, false);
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
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cm.M(40.0f), TLObject.FLAG_30));
    }

    public void setText(String str) {
        this.a.setText(str);
    }

    @Override // c6c
    public final void updateColors() {
        try {
            int a = a(j6c.pf);
            ImageView imageView = this.b;
            if (imageView != null && a != this.e) {
                this.e = a;
                imageView.setColorFilter(new PorterDuffColorFilter(a, PorterDuff.Mode.MULTIPLY));
            }
            invalidate();
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override // c6c
    public final void addColorKeys(HashSet hashSet) {
    }
}

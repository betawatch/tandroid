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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class rg2 extends FrameLayout implements evb {
    public final TextView a;
    public final ImageView b;
    public final FrameLayout c;
    public final hvb d;
    public int e;

    public rg2(Context context, hvb hvbVar) {
        super(context);
        this.d = hvbVar;
        FrameLayout frameLayout = new FrameLayout(context);
        this.c = frameLayout;
        frameLayout.setBackgroundResource(R.drawable.newmsg_divider);
        Drawable background = frameLayout.getBackground();
        int i = lvb.xf;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        jwb.x(frameLayout, background, i, hvbVar, mode);
        addView(frameLayout, j0f.d(-1, 27.0f, 51, 0.0f, 7.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        imageView.setImageResource(R.drawable.ic_ab_new);
        imageView.setColorFilter(new PorterDuffColorFilter(a(lvb.vf), mode));
        imageView.setPadding(0, pl.M(2.0f), 0, 0);
        frameLayout.addView(imageView, j0f.d(-2, -2.0f, 21, 0.0f, 0.0f, 10.0f, 0.0f));
        TextView textView = new TextView(context);
        this.a = textView;
        textView.setPadding(0, 0, 0, pl.M(1.0f));
        textView.setTextSize(1, 14.0f);
        jwb.X(textView, lvb.g1(hvbVar) ? lvb.Fa : lvb.wf, hvbVar);
        textView.setTypeface(pl.o());
        addView(textView, j0f.d(-2, -2.0f, 17, 32.0f, 0.0f, 32.0f, 0.0f));
        if (lvb.g1(hvbVar)) {
            int i2 = lvb.Ea;
            jwb.B(frameLayout, lvb.b0(0, a(i2)), jwb.M(i2), hvbVar);
            imageView.setVisibility(8);
        }
    }

    public final int a(int i) {
        hvb hvbVar = this.d;
        Integer valueOf = hvbVar != null ? Integer.valueOf(hvbVar.i(i)) : null;
        return valueOf != null ? valueOf.intValue() : lvb.w0(null, i, false);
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

    @Override // evb
    public final void updateColors() {
        try {
            int a = a(lvb.vf);
            ImageView imageView = this.b;
            if (imageView != null && a != this.e) {
                this.e = a;
                imageView.setColorFilter(new PorterDuffColorFilter(a, PorterDuff.Mode.MULTIPLY));
            }
            invalidate();
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }

    @Override // evb
    public final void addColorKeys(HashSet hashSet) {
    }
}

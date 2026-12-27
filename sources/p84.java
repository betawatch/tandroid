// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.Components.RadialProgressView;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class p84 extends FrameLayout implements ypd {
    public final ImageView a;
    public final TextView b;
    public final RadialProgressView c;
    public boolean d;
    public final /* synthetic */ i94 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p84(i94 i94Var, Context context) {
        super(context);
        this.e = i94Var;
        grd grdVar = hrd.a;
        ImageView imageView = new ImageView(getContext());
        this.a = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.gif_empty);
        int i = fqd.xf;
        bqd bqdVar = i94Var.d2;
        hrd.s(imageView, i, bqdVar, PorterDuff.Mode.MULTIPLY);
        addView(imageView, hyg.d(-2, -2.0f, 17, 0.0f, 8.0f, 0.0f, 0.0f));
        TextView textView = new TextView(getContext());
        this.b = textView;
        jl4.u(16.0f, 2131747776, 1, textView, null);
        hrd.X(textView, i, bqdVar);
        addView(textView, hyg.d(-2, -2.0f, 17, 0.0f, 42.0f, 0.0f, 0.0f));
        RadialProgressView radialProgressView = new RadialProgressView(context, bqdVar);
        this.c = radialProgressView;
        radialProgressView.setVisibility(8);
        radialProgressView.setProgressColor(i94Var.x(fqd.b6));
        addView(radialProgressView, hyg.e(-2, -2, 17));
    }

    public final void a(boolean z) {
        if (this.d != z) {
            this.d = z;
            this.a.setVisibility(z ? 8 : 0);
            this.b.setVisibility(z ? 8 : 0);
            this.c.setVisibility(z ? 0 : 8);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(!this.d ? (int) (g09.E(8.0f, r0 - r4.f1, 3) * 1.7f) : this.e.l0.getMeasuredHeight() - an.M(80.0f), TLObject.FLAG_30));
    }

    @Override // ypd
    public final void updateColors() {
        try {
            this.c.setProgressColor(this.e.x(fqd.b6));
            invalidate();
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }

    @Override // ypd
    public final void addColorKeys(HashSet hashSet) {
    }
}

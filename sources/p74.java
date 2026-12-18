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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class p74 extends FrameLayout implements c6c {
    public final ImageView a;
    public final TextView b;
    public final RadialProgressView c;
    public boolean d;
    public final /* synthetic */ i84 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p74(i84 i84Var, Context context) {
        super(context);
        this.e = i84Var;
        l7c l7cVar = m7c.a;
        ImageView imageView = new ImageView(getContext());
        this.a = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.gif_empty);
        int i = j6c.xf;
        f6c f6cVar = i84Var.d2;
        m7c.s(imageView, i, f6cVar, PorterDuff.Mode.MULTIPLY);
        addView(imageView, zdf.d(-2, -2.0f, 17, 0.0f, 8.0f, 0.0f, 0.0f));
        TextView textView = new TextView(getContext());
        this.b = textView;
        nk4.u(16.0f, 2131747817, 1, textView, null);
        m7c.X(textView, i, f6cVar);
        addView(textView, zdf.d(-2, -2.0f, 17, 0.0f, 42.0f, 0.0f, 0.0f));
        RadialProgressView radialProgressView = new RadialProgressView(context, f6cVar);
        this.c = radialProgressView;
        radialProgressView.setVisibility(8);
        radialProgressView.setProgressColor(i84Var.x(j6c.b6));
        addView(radialProgressView, zdf.e(-2, -2, 17));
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
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(!this.d ? (int) (wz8.E(8.0f, r0 - r4.f1, 3) * 1.7f) : this.e.l0.getMeasuredHeight() - cm.M(80.0f), TLObject.FLAG_30));
    }

    @Override // c6c
    public final void updateColors() {
        try {
            this.c.setProgressColor(this.e.x(j6c.b6));
            invalidate();
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override // c6c
    public final void addColorKeys(HashSet hashSet) {
    }
}

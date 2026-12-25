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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class u84 extends FrameLayout implements w6c {
    public final ImageView a;
    public final TextView b;
    public final RadialProgressView c;
    public boolean d;
    public final /* synthetic */ n94 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u84(n94 n94Var, Context context) {
        super(context);
        this.e = n94Var;
        e8c e8cVar = f8c.a;
        ImageView imageView = new ImageView(getContext());
        this.a = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.gif_empty);
        int i = d7c.xf;
        z6c z6cVar = n94Var.d2;
        f8c.s(imageView, i, z6cVar, PorterDuff.Mode.MULTIPLY);
        addView(imageView, eff.d(-2, -2.0f, 17, 0.0f, 8.0f, 0.0f, 0.0f));
        TextView textView = new TextView(getContext());
        this.b = textView;
        pl4.u(16.0f, 2131747776, 1, textView, null);
        f8c.X(textView, i, z6cVar);
        addView(textView, eff.d(-2, -2.0f, 17, 0.0f, 42.0f, 0.0f, 0.0f));
        RadialProgressView radialProgressView = new RadialProgressView(context, z6cVar);
        this.c = radialProgressView;
        radialProgressView.setVisibility(8);
        radialProgressView.setProgressColor(n94Var.y(d7c.b6));
        addView(radialProgressView, eff.e(-2, -2, 17));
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
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(!this.d ? (int) (k09.E(8.0f, r0 - r4.f1, 3) * 1.7f) : this.e.l0.getMeasuredHeight() - cn.M(80.0f), TLObject.FLAG_30));
    }

    @Override // w6c
    public final void updateColors() {
        try {
            this.c.setProgressColor(this.e.y(d7c.b6));
            invalidate();
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    @Override // w6c
    public final void addColorKeys(HashSet hashSet) {
    }
}

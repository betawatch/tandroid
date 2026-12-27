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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class q84 extends FrameLayout implements hrd {
    public final ImageView a;
    public final TextView b;
    public final RadialProgressView c;
    public boolean d;
    public final /* synthetic */ j94 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q84(j94 j94Var, Context context) {
        super(context);
        this.e = j94Var;
        psd psdVar = qsd.a;
        ImageView imageView = new ImageView(getContext());
        this.a = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.gif_empty);
        int i = ord.xf;
        krd krdVar = j94Var.d2;
        qsd.s(imageView, i, krdVar, PorterDuff.Mode.MULTIPLY);
        addView(imageView, tzg.d(-2, -2.0f, 17, 0.0f, 8.0f, 0.0f, 0.0f));
        TextView textView = new TextView(getContext());
        this.b = textView;
        kl4.u(16.0f, 2131747776, 1, textView, null);
        qsd.X(textView, i, krdVar);
        addView(textView, tzg.d(-2, -2.0f, 17, 0.0f, 42.0f, 0.0f, 0.0f));
        RadialProgressView radialProgressView = new RadialProgressView(context, krdVar);
        this.c = radialProgressView;
        radialProgressView.setVisibility(8);
        radialProgressView.setProgressColor(j94Var.x(ord.b6));
        addView(radialProgressView, tzg.e(-2, -2, 17));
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
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(!this.d ? (int) (g19.E(8.0f, r0 - r4.f1, 3) * 1.7f) : this.e.l0.getMeasuredHeight() - an.M(80.0f), TLObject.FLAG_30));
    }

    @Override // hrd
    public final void updateColors() {
        try {
            this.c.setProgressColor(this.e.x(ord.b6));
            invalidate();
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    @Override // hrd
    public final void addColorKeys(HashSet hashSet) {
    }
}

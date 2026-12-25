// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class kh6 extends FrameLayout {
    public final ImageView a;
    public final q4b b;
    public final hr0 c;
    public final q4b d;
    public jh6 e;
    public ih6 f;

    public kh6(ph6 ph6Var, Context context, z6c z6cVar) {
        super(context);
        int i = ph6.Q2;
        int i2 = ph6Var.v0;
        setPadding(i2, 0, i2, 0);
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        f8c.s(imageView, d7c.uk, z6cVar, PorterDuff.Mode.SRC_IN);
        addView(imageView, eff.d(24, 24.0f, (uo6.a0 ? 5 : 3) | 16, 24.0f, 0.0f, 24.0f, 0.0f));
        q4b q4bVar = new q4b(context);
        this.b = q4bVar;
        q4bVar.setWidthWrapContent(true);
        f8c.W(q4bVar, d7c.d5, z6cVar);
        q4bVar.setTextSize(14);
        boolean z = uo6.a0;
        addView(q4bVar, eff.d(-2, -2.0f, (z ? 5 : 3) | 16, z ? 30.0f : 60.0f, 0.0f, z ? 60.0f : 30.0f, 0.0f));
        q4b q4bVar2 = new q4b(context);
        this.d = q4bVar2;
        q4bVar2.setTextColor(-1);
        q4bVar2.setWidthWrapContent(true);
        q4bVar2.setTypeface(cn.o());
        q4bVar2.setTextSize(14);
        hr0 hr0Var = new hr0(this, context, z6cVar);
        this.c = hr0Var;
        hr0Var.setWillNotDraw(false);
        hr0Var.addView(q4bVar2, eff.e(-2, -2, 17));
        addView(hr0Var, eff.c(-1.0f, -1));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(cn.M(this.f != null ? 49.0f : 36.0f), TLObject.FLAG_30));
    }
}

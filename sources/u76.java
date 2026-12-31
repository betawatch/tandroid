// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class u76 extends FrameLayout {
    public final ImageView a;
    public final kpa b;
    public final xp0 c;
    public final kpa d;
    public t76 e;
    public s76 f;

    public u76(z76 z76Var, Context context, wue wueVar) {
        super(context);
        int i = z76.Q2;
        int i2 = z76Var.v0;
        setPadding(i2, 0, i2, 0);
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        bwe.s(imageView, ave.uk, wueVar, PorterDuff.Mode.SRC_IN);
        addView(imageView, g2i.d(24, 24.0f, (rf6.a0 ? 5 : 3) | 16, 24.0f, 0.0f, 24.0f, 0.0f));
        kpa kpaVar = new kpa(context);
        this.b = kpaVar;
        kpaVar.setWidthWrapContent(true);
        bwe.W(kpaVar, ave.d5, wueVar);
        kpaVar.setTextSize(14);
        boolean z = rf6.a0;
        addView(kpaVar, g2i.d(-2, -2.0f, (z ? 5 : 3) | 16, z ? 30.0f : 60.0f, 0.0f, z ? 60.0f : 30.0f, 0.0f));
        kpa kpaVar2 = new kpa(context);
        this.d = kpaVar2;
        kpaVar2.setTextColor(-1);
        kpaVar2.setWidthWrapContent(true);
        kpaVar2.setTypeface(pm.o());
        kpaVar2.setTextSize(14);
        xp0 xp0Var = new xp0(this, context, wueVar);
        this.c = xp0Var;
        xp0Var.setWillNotDraw(false);
        xp0Var.addView(kpaVar2, g2i.e(-2, -2, 17));
        addView(xp0Var, g2i.c(-1.0f, -1));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(pm.M(this.f != null ? 49.0f : 36.0f), TLObject.FLAG_30));
    }
}

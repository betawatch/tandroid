// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class lb6 extends FrameLayout {
    public final ImageView a;
    public final xxa b;
    public final qp0 c;
    public final xxa d;
    public kb6 e;
    public jb6 f;

    public lb6(qb6 qb6Var, Context context, k0c k0cVar) {
        super(context);
        int i = qb6.N2;
        int i2 = qb6Var.s0;
        setPadding(i2, 0, i2, 0);
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        r1c.s(imageView, p0c.uk, k0cVar, PorterDuff.Mode.SRC_IN);
        addView(imageView, n6f.d(24, 24.0f, (wi6.a0 ? 5 : 3) | 16, 24.0f, 0.0f, 24.0f, 0.0f));
        xxa xxaVar = new xxa(context);
        this.b = xxaVar;
        xxaVar.setWidthWrapContent(true);
        r1c.W(xxaVar, p0c.d5, k0cVar);
        xxaVar.setTextSize(14);
        boolean z = wi6.a0;
        addView(xxaVar, n6f.d(-2, -2.0f, (z ? 5 : 3) | 16, z ? 30.0f : 60.0f, 0.0f, z ? 60.0f : 30.0f, 0.0f));
        xxa xxaVar2 = new xxa(context);
        this.d = xxaVar2;
        xxaVar2.setTextColor(-1);
        xxaVar2.setWidthWrapContent(true);
        xxaVar2.setTypeface(bm.o());
        xxaVar2.setTextSize(14);
        qp0 qp0Var = new qp0(this, context, k0cVar);
        this.c = qp0Var;
        qp0Var.setWillNotDraw(false);
        qp0Var.addView(xxaVar2, n6f.e(-2, -2, 17));
        addView(qp0Var, n6f.c(-1.0f, -1));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(bm.M(this.f != null ? 49.0f : 36.0f), TLObject.FLAG_30));
    }
}

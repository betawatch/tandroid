// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class d86 extends FrameLayout {
    public final ImageView a;
    public final tra b;
    public final gp0 c;
    public final tra d;
    public c86 e;
    public b86 f;

    public d86(i86 i86Var, Context context, rtb rtbVar) {
        super(context);
        int i = i86.N2;
        int i2 = i86Var.s0;
        setPadding(i2, 0, i2, 0);
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        uub.s(imageView, wtb.Ck, rtbVar, PorterDuff.Mode.SRC_IN);
        addView(imageView, sye.d(24, 24.0f, (of6.a0 ? 5 : 3) | 16, 24.0f, 0.0f, 24.0f, 0.0f));
        tra traVar = new tra(context);
        this.b = traVar;
        traVar.setWidthWrapContent(true);
        uub.W(traVar, wtb.j5, rtbVar);
        traVar.setTextSize(14);
        boolean z = of6.a0;
        addView(traVar, sye.d(-2, -2.0f, (z ? 5 : 3) | 16, z ? 30.0f : 60.0f, 0.0f, z ? 60.0f : 30.0f, 0.0f));
        tra traVar2 = new tra(context);
        this.d = traVar2;
        traVar2.setTextColor(-1);
        traVar2.setWidthWrapContent(true);
        traVar2.setTypeface(ol.o());
        traVar2.setTextSize(14);
        gp0 gp0Var = new gp0(this, context, rtbVar);
        this.c = gp0Var;
        gp0Var.setWillNotDraw(false);
        gp0Var.addView(traVar2, sye.e(-2, -2, 17));
        addView(gp0Var, sye.c(-1.0f, -1));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(ol.M(this.f != null ? 49.0f : 36.0f), TLObject.FLAG_30));
    }
}

// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class bb6 extends FrameLayout {
    public final ImageView a;
    public final hua b;
    public final fq0 c;
    public final hua d;
    public ab6 e;
    public za6 f;

    public bb6(gb6 gb6Var, Context context, wie wieVar) {
        super(context);
        int i = gb6.Q2;
        int i2 = gb6Var.v0;
        setPadding(i2, 0, i2, 0);
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        cke.s(imageView, aje.uk, wieVar, PorterDuff.Mode.SRC_IN);
        addView(imageView, nqh.d(24, 24.0f, (ki6.a0 ? 5 : 3) | 16, 24.0f, 0.0f, 24.0f, 0.0f));
        hua huaVar = new hua(context);
        this.b = huaVar;
        huaVar.setWidthWrapContent(true);
        cke.W(huaVar, aje.d5, wieVar);
        huaVar.setTextSize(14);
        boolean z = ki6.a0;
        addView(huaVar, nqh.d(-2, -2.0f, (z ? 5 : 3) | 16, z ? 30.0f : 60.0f, 0.0f, z ? 60.0f : 30.0f, 0.0f));
        hua huaVar2 = new hua(context);
        this.d = huaVar2;
        huaVar2.setTextColor(-1);
        huaVar2.setWidthWrapContent(true);
        huaVar2.setTypeface(nm.o());
        huaVar2.setTextSize(14);
        fq0 fq0Var = new fq0(this, context, wieVar);
        this.c = fq0Var;
        fq0Var.setWillNotDraw(false);
        fq0Var.addView(huaVar2, nqh.e(-2, -2, 17));
        addView(fq0Var, nqh.c(-1.0f, -1));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(nm.M(this.f != null ? 49.0f : 36.0f), TLObject.FLAG_30));
    }
}

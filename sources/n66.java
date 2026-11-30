// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class n66 extends FrameLayout {
    public final ImageView a;
    public final xpa b;
    public final jo0 c;
    public final xpa d;
    public m66 e;
    public l66 f;

    public n66(s66 s66Var, Context context, trb trbVar) {
        super(context);
        int i = s66.R2;
        int i2 = s66Var.u0;
        setPadding(i2, 0, i2, 0);
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        vsb.s(imageView, xrb.Ck, trbVar, PorterDuff.Mode.SRC_IN);
        addView(imageView, rwe.d(24, 24.0f, (xd6.a0 ? 5 : 3) | 16, 24.0f, 0.0f, 24.0f, 0.0f));
        xpa xpaVar = new xpa(context);
        this.b = xpaVar;
        xpaVar.setWidthWrapContent(true);
        vsb.W(xpaVar, xrb.j5, trbVar);
        xpaVar.setTextSize(14);
        boolean z = xd6.a0;
        addView(xpaVar, rwe.d(-2, -2.0f, (z ? 5 : 3) | 16, z ? 30.0f : 60.0f, 0.0f, z ? 60.0f : 30.0f, 0.0f));
        xpa xpaVar2 = new xpa(context);
        this.d = xpaVar2;
        xpaVar2.setTextColor(-1);
        xpaVar2.setWidthWrapContent(true);
        xpaVar2.setTypeface(hl.o());
        xpaVar2.setTextSize(14);
        jo0 jo0Var = new jo0(this, context, trbVar);
        this.c = jo0Var;
        jo0Var.setWillNotDraw(false);
        jo0Var.addView(xpaVar2, rwe.e(-2, -2, 17));
        addView(jo0Var, rwe.c(-1.0f, -1));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(hl.M(this.f != null ? 49.0f : 36.0f), TLObject.FLAG_30));
    }
}

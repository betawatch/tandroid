// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class dh6 extends FrameLayout {
    public final ImageView a;
    public final j4b b;
    public final dr0 c;
    public final j4b d;
    public ch6 e;
    public bh6 f;

    public dh6(ih6 ih6Var, Context context, bqd bqdVar) {
        super(context);
        int i = ih6.Q2;
        int i2 = ih6Var.v0;
        setPadding(i2, 0, i2, 0);
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        hrd.s(imageView, fqd.uk, bqdVar, PorterDuff.Mode.SRC_IN);
        addView(imageView, hyg.d(24, 24.0f, (oo6.a0 ? 5 : 3) | 16, 24.0f, 0.0f, 24.0f, 0.0f));
        j4b j4bVar = new j4b(context);
        this.b = j4bVar;
        j4bVar.setWidthWrapContent(true);
        hrd.W(j4bVar, fqd.d5, bqdVar);
        j4bVar.setTextSize(14);
        boolean z = oo6.a0;
        addView(j4bVar, hyg.d(-2, -2.0f, (z ? 5 : 3) | 16, z ? 30.0f : 60.0f, 0.0f, z ? 60.0f : 30.0f, 0.0f));
        j4b j4bVar2 = new j4b(context);
        this.d = j4bVar2;
        j4bVar2.setTextColor(-1);
        j4bVar2.setWidthWrapContent(true);
        j4bVar2.setTypeface(an.o());
        j4bVar2.setTextSize(14);
        dr0 dr0Var = new dr0(this, context, bqdVar);
        this.c = dr0Var;
        dr0Var.setWillNotDraw(false);
        dr0Var.addView(j4bVar2, hyg.e(-2, -2, 17));
        addView(dr0Var, hyg.c(-1.0f, -1));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(an.M(this.f != null ? 49.0f : 36.0f), TLObject.FLAG_30));
    }
}

// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class fb6 extends FrameLayout {
    public final ImageView a;
    public final bwa b;
    public final fq0 c;
    public final bwa d;
    public eb6 e;
    public db6 f;

    public fb6(kb6 kb6Var, Context context, ule uleVar) {
        super(context);
        int i = kb6.Q2;
        int i2 = kb6Var.v0;
        setPadding(i2, 0, i2, 0);
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        ane.s(imageView, yle.uk, uleVar, PorterDuff.Mode.SRC_IN);
        addView(imageView, euh.d(24, 24.0f, (fj6.a0 ? 5 : 3) | 16, 24.0f, 0.0f, 24.0f, 0.0f));
        bwa bwaVar = new bwa(context);
        this.b = bwaVar;
        bwaVar.setWidthWrapContent(true);
        ane.W(bwaVar, yle.d5, uleVar);
        bwaVar.setTextSize(14);
        boolean z = fj6.a0;
        addView(bwaVar, euh.d(-2, -2.0f, (z ? 5 : 3) | 16, z ? 30.0f : 60.0f, 0.0f, z ? 60.0f : 30.0f, 0.0f));
        bwa bwaVar2 = new bwa(context);
        this.d = bwaVar2;
        bwaVar2.setTextColor(-1);
        bwaVar2.setWidthWrapContent(true);
        bwaVar2.setTypeface(nm.o());
        bwaVar2.setTextSize(14);
        fq0 fq0Var = new fq0(this, context, uleVar);
        this.c = fq0Var;
        fq0Var.setWillNotDraw(false);
        fq0Var.addView(bwaVar2, euh.e(-2, -2, 17));
        addView(fq0Var, euh.c(-1.0f, -1));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(nm.M(this.f != null ? 49.0f : 36.0f), TLObject.FLAG_30));
    }
}

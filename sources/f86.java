// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class f86 extends FrameLayout {
    public final ImageView a;
    public final ura b;
    public final hp0 c;
    public final ura d;
    public e86 e;
    public d86 f;

    public f86(k86 k86Var, Context context, stb stbVar) {
        super(context);
        int i = k86.N2;
        int i2 = k86Var.s0;
        setPadding(i2, 0, i2, 0);
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        uub.s(imageView, wtb.Ck, stbVar, PorterDuff.Mode.SRC_IN);
        addView(imageView, sye.d(24, 24.0f, (qf6.a0 ? 5 : 3) | 16, 24.0f, 0.0f, 24.0f, 0.0f));
        ura uraVar = new ura(context);
        this.b = uraVar;
        uraVar.setWidthWrapContent(true);
        uub.W(uraVar, wtb.j5, stbVar);
        uraVar.setTextSize(14);
        boolean z = qf6.a0;
        addView(uraVar, sye.d(-2, -2.0f, (z ? 5 : 3) | 16, z ? 30.0f : 60.0f, 0.0f, z ? 60.0f : 30.0f, 0.0f));
        ura uraVar2 = new ura(context);
        this.d = uraVar2;
        uraVar2.setTextColor(-1);
        uraVar2.setWidthWrapContent(true);
        uraVar2.setTypeface(pl.o());
        uraVar2.setTextSize(14);
        hp0 hp0Var = new hp0(this, context, stbVar);
        this.c = hp0Var;
        hp0Var.setWillNotDraw(false);
        hp0Var.addView(uraVar2, sye.e(-2, -2, 17));
        addView(hp0Var, sye.c(-1.0f, -1));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(pl.M(this.f != null ? 49.0f : 36.0f), TLObject.FLAG_30));
    }
}

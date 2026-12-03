// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class e86 extends FrameLayout {
    public final ImageView a;
    public final ura b;
    public final gp0 c;
    public final ura d;
    public d86 e;
    public c86 f;

    public e86(j86 j86Var, Context context, stb stbVar) {
        super(context);
        int i = j86.N2;
        int i2 = j86Var.s0;
        setPadding(i2, 0, i2, 0);
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        vub.s(imageView, xtb.Ck, stbVar, PorterDuff.Mode.SRC_IN);
        addView(imageView, tye.d(24, 24.0f, (pf6.a0 ? 5 : 3) | 16, 24.0f, 0.0f, 24.0f, 0.0f));
        ura uraVar = new ura(context);
        this.b = uraVar;
        uraVar.setWidthWrapContent(true);
        vub.W(uraVar, xtb.j5, stbVar);
        uraVar.setTextSize(14);
        boolean z = pf6.a0;
        addView(uraVar, tye.d(-2, -2.0f, (z ? 5 : 3) | 16, z ? 30.0f : 60.0f, 0.0f, z ? 60.0f : 30.0f, 0.0f));
        ura uraVar2 = new ura(context);
        this.d = uraVar2;
        uraVar2.setTextColor(-1);
        uraVar2.setWidthWrapContent(true);
        uraVar2.setTypeface(ol.o());
        uraVar2.setTextSize(14);
        gp0 gp0Var = new gp0(this, context, stbVar);
        this.c = gp0Var;
        gp0Var.setWillNotDraw(false);
        gp0Var.addView(uraVar2, tye.e(-2, -2, 17));
        addView(gp0Var, tye.c(-1.0f, -1));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(ol.M(this.f != null ? 49.0f : 36.0f), TLObject.FLAG_30));
    }
}

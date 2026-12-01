// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class j76 extends FrameLayout {
    public final ImageView a;
    public final era b;
    public final uo0 c;
    public final era d;
    public i76 e;
    public h76 f;

    public j76(o76 o76Var, Context context, atb atbVar) {
        super(context);
        int i = o76.N2;
        int i2 = o76Var.s0;
        setPadding(i2, 0, i2, 0);
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        cub.s(imageView, etb.Ck, atbVar, PorterDuff.Mode.SRC_IN);
        addView(imageView, vxe.d(24, 24.0f, (ue6.a0 ? 5 : 3) | 16, 24.0f, 0.0f, 24.0f, 0.0f));
        era eraVar = new era(context);
        this.b = eraVar;
        eraVar.setWidthWrapContent(true);
        cub.W(eraVar, etb.j5, atbVar);
        eraVar.setTextSize(14);
        boolean z = ue6.a0;
        addView(eraVar, vxe.d(-2, -2.0f, (z ? 5 : 3) | 16, z ? 30.0f : 60.0f, 0.0f, z ? 60.0f : 30.0f, 0.0f));
        era eraVar2 = new era(context);
        this.d = eraVar2;
        eraVar2.setTextColor(-1);
        eraVar2.setWidthWrapContent(true);
        eraVar2.setTypeface(gl.o());
        eraVar2.setTextSize(14);
        uo0 uo0Var = new uo0(this, context, atbVar);
        this.c = uo0Var;
        uo0Var.setWillNotDraw(false);
        uo0Var.addView(eraVar2, vxe.e(-2, -2, 17));
        addView(uo0Var, vxe.c(-1.0f, -1));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(gl.M(this.f != null ? 49.0f : 36.0f), TLObject.FLAG_30));
    }
}

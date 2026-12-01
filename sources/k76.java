// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class k76 extends FrameLayout {
    public final ImageView a;
    public final dra b;
    public final uo0 c;
    public final dra d;
    public j76 e;
    public i76 f;

    public k76(p76 p76Var, Context context, ysb ysbVar) {
        super(context);
        int i = p76.N2;
        int i2 = p76Var.s0;
        setPadding(i2, 0, i2, 0);
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        aub.s(imageView, ctb.Ck, ysbVar, PorterDuff.Mode.SRC_IN);
        addView(imageView, uxe.d(24, 24.0f, (ve6.a0 ? 5 : 3) | 16, 24.0f, 0.0f, 24.0f, 0.0f));
        dra draVar = new dra(context);
        this.b = draVar;
        draVar.setWidthWrapContent(true);
        aub.W(draVar, ctb.j5, ysbVar);
        draVar.setTextSize(14);
        boolean z = ve6.a0;
        addView(draVar, uxe.d(-2, -2.0f, (z ? 5 : 3) | 16, z ? 30.0f : 60.0f, 0.0f, z ? 60.0f : 30.0f, 0.0f));
        dra draVar2 = new dra(context);
        this.d = draVar2;
        draVar2.setTextColor(-1);
        draVar2.setWidthWrapContent(true);
        draVar2.setTypeface(gl.o());
        draVar2.setTextSize(14);
        uo0 uo0Var = new uo0(this, context, ysbVar);
        this.c = uo0Var;
        uo0Var.setWillNotDraw(false);
        uo0Var.addView(draVar2, uxe.e(-2, -2, 17));
        addView(uo0Var, uxe.c(-1.0f, -1));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(gl.M(this.f != null ? 49.0f : 36.0f), TLObject.FLAG_30));
    }
}

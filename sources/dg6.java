// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class dg6 extends FrameLayout {
    public final ImageView a;
    public final t3b b;
    public final iq0 c;
    public final t3b d;
    public cg6 e;
    public bg6 f;

    public dg6(ig6 ig6Var, Context context, f6c f6cVar) {
        super(context);
        int i = ig6.Q2;
        int i2 = ig6Var.v0;
        setPadding(i2, 0, i2, 0);
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        m7c.s(imageView, j6c.uk, f6cVar, PorterDuff.Mode.SRC_IN);
        addView(imageView, zdf.d(24, 24.0f, (on6.a0 ? 5 : 3) | 16, 24.0f, 0.0f, 24.0f, 0.0f));
        t3b t3bVar = new t3b(context);
        this.b = t3bVar;
        t3bVar.setWidthWrapContent(true);
        m7c.W(t3bVar, j6c.d5, f6cVar);
        t3bVar.setTextSize(14);
        boolean z = on6.a0;
        addView(t3bVar, zdf.d(-2, -2.0f, (z ? 5 : 3) | 16, z ? 30.0f : 60.0f, 0.0f, z ? 60.0f : 30.0f, 0.0f));
        t3b t3bVar2 = new t3b(context);
        this.d = t3bVar2;
        t3bVar2.setTextColor(-1);
        t3bVar2.setWidthWrapContent(true);
        t3bVar2.setTypeface(cm.o());
        t3bVar2.setTextSize(14);
        iq0 iq0Var = new iq0(this, context, f6cVar);
        this.c = iq0Var;
        iq0Var.setWillNotDraw(false);
        iq0Var.addView(t3bVar2, zdf.e(-2, -2, 17));
        addView(iq0Var, zdf.c(-1.0f, -1));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(cm.M(this.f != null ? 49.0f : 36.0f), TLObject.FLAG_30));
    }
}

// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class fh6 extends FrameLayout {
    public final ImageView a;
    public final i5b b;
    public final dr0 c;
    public final i5b d;
    public eh6 e;
    public dh6 f;

    public fh6(kh6 kh6Var, Context context, krd krdVar) {
        super(context);
        int i = kh6.Q2;
        int i2 = kh6Var.v0;
        setPadding(i2, 0, i2, 0);
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        qsd.s(imageView, ord.uk, krdVar, PorterDuff.Mode.SRC_IN);
        addView(imageView, tzg.d(24, 24.0f, (qo6.a0 ? 5 : 3) | 16, 24.0f, 0.0f, 24.0f, 0.0f));
        i5b i5bVar = new i5b(context);
        this.b = i5bVar;
        i5bVar.setWidthWrapContent(true);
        qsd.W(i5bVar, ord.d5, krdVar);
        i5bVar.setTextSize(14);
        boolean z = qo6.a0;
        addView(i5bVar, tzg.d(-2, -2.0f, (z ? 5 : 3) | 16, z ? 30.0f : 60.0f, 0.0f, z ? 60.0f : 30.0f, 0.0f));
        i5b i5bVar2 = new i5b(context);
        this.d = i5bVar2;
        i5bVar2.setTextColor(-1);
        i5bVar2.setWidthWrapContent(true);
        i5bVar2.setTypeface(an.o());
        i5bVar2.setTextSize(14);
        dr0 dr0Var = new dr0(this, context, krdVar);
        this.c = dr0Var;
        dr0Var.setWillNotDraw(false);
        dr0Var.addView(i5bVar2, tzg.e(-2, -2, 17));
        addView(dr0Var, tzg.c(-1.0f, -1));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(an.M(this.f != null ? 49.0f : 36.0f), TLObject.FLAG_30));
    }
}

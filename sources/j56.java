// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class j56 extends FrameLayout {
    public final ImageView a;
    public final qoa b;
    public final jo0 c;
    public final qoa d;
    public i56 e;
    public h56 f;

    public j56(o56 o56Var, Context context, kqb kqbVar) {
        super(context);
        int i = o56.R2;
        int i2 = o56Var.u0;
        setPadding(i2, 0, i2, 0);
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        nrb.s(imageView, pqb.Ck, kqbVar, PorterDuff.Mode.SRC_IN);
        addView(imageView, que.d(24, 24.0f, (sc6.a0 ? 5 : 3) | 16, 24.0f, 0.0f, 24.0f, 0.0f));
        qoa qoaVar = new qoa(context);
        this.b = qoaVar;
        qoaVar.setWidthWrapContent(true);
        nrb.W(qoaVar, pqb.j5, kqbVar);
        qoaVar.setTextSize(14);
        boolean z = sc6.a0;
        addView(qoaVar, que.d(-2, -2.0f, (z ? 5 : 3) | 16, z ? 30.0f : 60.0f, 0.0f, z ? 60.0f : 30.0f, 0.0f));
        qoa qoaVar2 = new qoa(context);
        this.d = qoaVar2;
        qoaVar2.setTextColor(-1);
        qoaVar2.setWidthWrapContent(true);
        qoaVar2.setTypeface(gl.o());
        qoaVar2.setTextSize(14);
        jo0 jo0Var = new jo0(this, context, kqbVar);
        this.c = jo0Var;
        jo0Var.setWillNotDraw(false);
        jo0Var.addView(qoaVar2, que.e(-2, -2, 17));
        addView(jo0Var, que.c(-1.0f, -1));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(gl.M(this.f != null ? 49.0f : 36.0f), TLObject.FLAG_30));
    }
}

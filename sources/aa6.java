// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class aa6 extends FrameLayout {
    public final ImageView a;
    public final qua b;
    public final rp0 c;
    public final qua d;
    public z96 e;
    public y96 f;

    public aa6(fa6 fa6Var, Context context, iwb iwbVar) {
        super(context);
        int i = fa6.N2;
        int i2 = fa6Var.s0;
        setPadding(i2, 0, i2, 0);
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        lxb.s(imageView, nwb.Ak, iwbVar, PorterDuff.Mode.SRC_IN);
        addView(imageView, k1f.d(24, 24.0f, (kh6.a0 ? 5 : 3) | 16, 24.0f, 0.0f, 24.0f, 0.0f));
        qua quaVar = new qua(context);
        this.b = quaVar;
        quaVar.setWidthWrapContent(true);
        lxb.W(quaVar, nwb.j5, iwbVar);
        quaVar.setTextSize(14);
        boolean z = kh6.a0;
        addView(quaVar, k1f.d(-2, -2.0f, (z ? 5 : 3) | 16, z ? 30.0f : 60.0f, 0.0f, z ? 60.0f : 30.0f, 0.0f));
        qua quaVar2 = new qua(context);
        this.d = quaVar2;
        quaVar2.setTextColor(-1);
        quaVar2.setWidthWrapContent(true);
        quaVar2.setTypeface(bm.o());
        quaVar2.setTextSize(14);
        rp0 rp0Var = new rp0(this, context, iwbVar);
        this.c = rp0Var;
        rp0Var.setWillNotDraw(false);
        rp0Var.addView(quaVar2, k1f.e(-2, -2, 17));
        addView(rp0Var, k1f.c(-1.0f, -1));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(bm.M(this.f != null ? 49.0f : 36.0f), TLObject.FLAG_30));
    }
}

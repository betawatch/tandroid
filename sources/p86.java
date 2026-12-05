// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class p86 extends FrameLayout {
    public final ImageView a;
    public final gta b;
    public final hp0 c;
    public final gta d;
    public o86 e;
    public n86 f;

    public p86(u86 u86Var, Context context, hvb hvbVar) {
        super(context);
        int i = u86.N2;
        int i2 = u86Var.s0;
        setPadding(i2, 0, i2, 0);
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        jwb.s(imageView, lvb.Ck, hvbVar, PorterDuff.Mode.SRC_IN);
        addView(imageView, j0f.d(24, 24.0f, (ag6.a0 ? 5 : 3) | 16, 24.0f, 0.0f, 24.0f, 0.0f));
        gta gtaVar = new gta(context);
        this.b = gtaVar;
        gtaVar.setWidthWrapContent(true);
        jwb.W(gtaVar, lvb.j5, hvbVar);
        gtaVar.setTextSize(14);
        boolean z = ag6.a0;
        addView(gtaVar, j0f.d(-2, -2.0f, (z ? 5 : 3) | 16, z ? 30.0f : 60.0f, 0.0f, z ? 60.0f : 30.0f, 0.0f));
        gta gtaVar2 = new gta(context);
        this.d = gtaVar2;
        gtaVar2.setTextColor(-1);
        gtaVar2.setWidthWrapContent(true);
        gtaVar2.setTypeface(pl.o());
        gtaVar2.setTextSize(14);
        hp0 hp0Var = new hp0(this, context, hvbVar);
        this.c = hp0Var;
        hp0Var.setWillNotDraw(false);
        hp0Var.addView(gtaVar2, j0f.e(-2, -2, 17));
        addView(hp0Var, j0f.c(-1.0f, -1));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(pl.M(this.f != null ? 49.0f : 36.0f), TLObject.FLAG_30));
    }
}

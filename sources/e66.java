// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class e66 extends FrameLayout {
    public final ImageView a;
    public final yoa b;
    public final jp0 c;
    public final yoa d;
    public d66 e;
    public c66 f;

    public e66(j66 j66Var, Context context, wqb wqbVar) {
        super(context);
        int i = j66.R2;
        int i2 = j66Var.u0;
        setPadding(i2, 0, i2, 0);
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        asb.s(imageView, brb.Ck, wqbVar, PorterDuff.Mode.SRC_IN);
        addView(imageView, dve.d(24, 24.0f, (nd6.a0 ? 5 : 3) | 16, 24.0f, 0.0f, 24.0f, 0.0f));
        yoa yoaVar = new yoa(context);
        this.b = yoaVar;
        yoaVar.setWidthWrapContent(true);
        asb.W(yoaVar, brb.j5, wqbVar);
        yoaVar.setTextSize(14);
        boolean z = nd6.a0;
        addView(yoaVar, dve.d(-2, -2.0f, (z ? 5 : 3) | 16, z ? 30.0f : 60.0f, 0.0f, z ? 60.0f : 30.0f, 0.0f));
        yoa yoaVar2 = new yoa(context);
        this.d = yoaVar2;
        yoaVar2.setTextColor(-1);
        yoaVar2.setWidthWrapContent(true);
        yoaVar2.setTypeface(hm.o());
        yoaVar2.setTextSize(14);
        jp0 jp0Var = new jp0(this, context, wqbVar);
        this.c = jp0Var;
        jp0Var.setWillNotDraw(false);
        jp0Var.addView(yoaVar2, dve.e(-2, -2, 17));
        addView(jp0Var, dve.c(-1.0f, -1));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(hm.L(this.f != null ? 49.0f : 36.0f), TLObject.FLAG_30));
    }
}

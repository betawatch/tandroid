// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class p56 extends FrameLayout {
    public final ImageView a;
    public final nka b;
    public final up0 c;
    public final nka d;
    public o56 e;
    public n56 f;

    public p56(u56 u56Var, Context context, ave aveVar) {
        super(context);
        int i = u56.Q2;
        int i2 = u56Var.v0;
        setPadding(i2, 0, i2, 0);
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        fwe.s(imageView, eve.uk, aveVar, PorterDuff.Mode.SRC_IN);
        addView(imageView, f2i.d(24, 24.0f, (md6.a0 ? 5 : 3) | 16, 24.0f, 0.0f, 24.0f, 0.0f));
        nka nkaVar = new nka(context);
        this.b = nkaVar;
        nkaVar.setWidthWrapContent(true);
        fwe.W(nkaVar, eve.d5, aveVar);
        nkaVar.setTextSize(14);
        boolean z = md6.a0;
        addView(nkaVar, f2i.d(-2, -2.0f, (z ? 5 : 3) | 16, z ? 30.0f : 60.0f, 0.0f, z ? 60.0f : 30.0f, 0.0f));
        nka nkaVar2 = new nka(context);
        this.d = nkaVar2;
        nkaVar2.setTextColor(-1);
        nkaVar2.setWidthWrapContent(true);
        nkaVar2.setTypeface(pm.o());
        nkaVar2.setTextSize(14);
        up0 up0Var = new up0(this, context, aveVar);
        this.c = up0Var;
        up0Var.setWillNotDraw(false);
        up0Var.addView(nkaVar2, f2i.e(-2, -2, 17));
        addView(up0Var, f2i.c(-1.0f, -1));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(pm.M(this.f != null ? 49.0f : 36.0f), TLObject.FLAG_30));
    }
}

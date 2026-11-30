// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class ue6 extends View {
    public final Drawable a;
    public final ImageReceiver b;

    public ue6(cf6 cf6Var, Context context) {
        super(context);
        this.a = getContext().getResources().getDrawable(R.drawable.map_pin_photo).mutate();
        rb0 rb0Var = new rb0((trb) null);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.b = imageReceiver;
        rb0Var.q(cf6Var.getUserConfig().f());
        imageReceiver.U(cf6Var.getUserConfig().f(), rb0Var, null);
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int M = hl.M(62.0f);
        int M2 = hl.M(85.0f);
        Drawable drawable = this.a;
        drawable.setBounds(0, 0, M, M2);
        drawable.draw(canvas);
        int M3 = hl.M(62.0f);
        ImageReceiver imageReceiver = this.b;
        imageReceiver.q0(M3);
        imageReceiver.i0(hl.M(6.0f), hl.M(6.0f), hl.M(50.0f), hl.M(50.0f));
        imageReceiver.h(canvas, null);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(hl.M(62.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(hl.M(85.0f), TLObject.FLAG_30));
    }
}

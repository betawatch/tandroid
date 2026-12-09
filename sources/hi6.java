// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class hi6 extends View {
    public final Drawable a;
    public final ImageReceiver b;

    public hi6(pi6 pi6Var, Context context) {
        super(context);
        this.a = getContext().getResources().getDrawable(R.drawable.map_pin_photo).mutate();
        zc0 zc0Var = new zc0((iwb) null);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.b = imageReceiver;
        zc0Var.q(pi6Var.getUserConfig().f());
        imageReceiver.U(pi6Var.getUserConfig().f(), zc0Var, null);
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int M = bm.M(62.0f);
        int M2 = bm.M(85.0f);
        Drawable drawable = this.a;
        drawable.setBounds(0, 0, M, M2);
        drawable.draw(canvas);
        int M3 = bm.M(62.0f);
        ImageReceiver imageReceiver = this.b;
        imageReceiver.q0(M3);
        imageReceiver.i0(bm.M(6.0f), bm.M(6.0f), bm.M(50.0f), bm.M(50.0f));
        imageReceiver.h(canvas, null);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(bm.M(62.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(85.0f), TLObject.FLAG_30));
    }
}

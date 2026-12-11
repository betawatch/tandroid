// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class gi6 extends View {
    public final Drawable a;
    public final ImageReceiver b;

    public gi6(oi6 oi6Var, Context context) {
        super(context);
        this.a = getContext().getResources().getDrawable(R.drawable.map_pin_photo).mutate();
        zc0 zc0Var = new zc0((ewb) null);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.b = imageReceiver;
        zc0Var.q(oi6Var.getUserConfig().f());
        imageReceiver.U(oi6Var.getUserConfig().f(), zc0Var, null);
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int M = am.M(62.0f);
        int M2 = am.M(85.0f);
        Drawable drawable = this.a;
        drawable.setBounds(0, 0, M, M2);
        drawable.draw(canvas);
        int M3 = am.M(62.0f);
        ImageReceiver imageReceiver = this.b;
        imageReceiver.q0(M3);
        imageReceiver.i0(am.M(6.0f), am.M(6.0f), am.M(50.0f), am.M(50.0f));
        imageReceiver.h(canvas, null);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(am.M(62.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(am.M(85.0f), TLObject.FLAG_30));
    }
}

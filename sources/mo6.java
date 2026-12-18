// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class mo6 extends View {
    public final Drawable a;
    public final ImageReceiver b;

    public mo6(uo6 uo6Var, Context context) {
        super(context);
        this.a = getContext().getResources().getDrawable(R.drawable.map_pin_photo).mutate();
        ld0 ld0Var = new ld0((f6c) null);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.b = imageReceiver;
        ld0Var.q(uo6Var.getUserConfig().f());
        imageReceiver.T(uo6Var.getUserConfig().f(), ld0Var, null);
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int M = cm.M(62.0f);
        int M2 = cm.M(85.0f);
        Drawable drawable = this.a;
        drawable.setBounds(0, 0, M, M2);
        drawable.draw(canvas);
        int M3 = cm.M(62.0f);
        ImageReceiver imageReceiver = this.b;
        imageReceiver.p0(M3);
        imageReceiver.h0(cm.M(6.0f), cm.M(6.0f), cm.M(50.0f), cm.M(50.0f));
        imageReceiver.g(canvas);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(cm.M(62.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cm.M(85.0f), TLObject.FLAG_30));
    }
}

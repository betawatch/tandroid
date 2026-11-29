// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class ke6 extends View {
    public final Drawable a;
    public final ImageReceiver b;

    public ke6(se6 se6Var, Context context) {
        super(context);
        this.a = getContext().getResources().getDrawable(R.drawable.map_pin_photo).mutate();
        rc0 rc0Var = new rc0((wqb) null);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.b = imageReceiver;
        rc0Var.q(se6Var.getUserConfig().f());
        imageReceiver.U(se6Var.getUserConfig().f(), rc0Var, null);
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int L = hm.L(62.0f);
        int L2 = hm.L(85.0f);
        Drawable drawable = this.a;
        drawable.setBounds(0, 0, L, L2);
        drawable.draw(canvas);
        int L3 = hm.L(62.0f);
        ImageReceiver imageReceiver = this.b;
        imageReceiver.q0(L3);
        imageReceiver.i0(hm.L(6.0f), hm.L(6.0f), hm.L(50.0f), hm.L(50.0f));
        imageReceiver.h(canvas, null);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(hm.L(62.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(hm.L(85.0f), TLObject.FLAG_30));
    }
}

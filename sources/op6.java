// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class op6 extends View {
    public final Drawable a;
    public final ImageReceiver b;

    public op6(wp6 wp6Var, Context context) {
        super(context);
        this.a = getContext().getResources().getDrawable(R.drawable.map_pin_photo).mutate();
        je0 je0Var = new je0((krd) null);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.b = imageReceiver;
        je0Var.q(wp6Var.getUserConfig().f());
        imageReceiver.T(wp6Var.getUserConfig().f(), je0Var, null);
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int M = an.M(62.0f);
        int M2 = an.M(85.0f);
        Drawable drawable = this.a;
        drawable.setBounds(0, 0, M, M2);
        drawable.draw(canvas);
        int M3 = an.M(62.0f);
        ImageReceiver imageReceiver = this.b;
        imageReceiver.p0(M3);
        imageReceiver.h0(an.M(6.0f), an.M(6.0f), an.M(50.0f), an.M(50.0f));
        imageReceiver.g(canvas);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(an.M(62.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(an.M(85.0f), TLObject.FLAG_30));
    }
}

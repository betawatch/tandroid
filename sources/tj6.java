// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class tj6 extends View {
    public final Drawable a;
    public final ImageReceiver b;

    public tj6(bk6 bk6Var, Context context) {
        super(context);
        this.a = getContext().getResources().getDrawable(R.drawable.map_pin_photo).mutate();
        ad0 ad0Var = new ad0((k0c) null);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.b = imageReceiver;
        ad0Var.q(bk6Var.getUserConfig().f());
        imageReceiver.S(bk6Var.getUserConfig().f(), ad0Var, null);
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
        imageReceiver.o0(M3);
        imageReceiver.g0(bm.M(6.0f), bm.M(6.0f), bm.M(50.0f), bm.M(50.0f));
        imageReceiver.g(canvas);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(bm.M(62.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(85.0f), TLObject.FLAG_30));
    }
}

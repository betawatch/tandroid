// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class pbb extends View {
    public final dcb a;
    public final ImageReceiver b;
    public final Drawable c;

    public pbb(Context context, TL_stars.StarGift starGift, TLObject tLObject) {
        super(context);
        dcb dcbVar = new dcb(this, starGift, 60, 0.27f);
        this.a = dcbVar;
        dcbVar.O = (byte) 3;
        ld0 ld0Var = new ld0((f6c) null);
        ld0Var.k(tLObject);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.b = imageReceiver;
        imageReceiver.p0(cm.M(30.0f));
        imageReceiver.T(tLObject, ld0Var, null);
        Drawable mutate = context.getDrawable(R.drawable.chats_undo).mutate();
        this.c = mutate;
        m7c.x(this, mutate, j6c.t6, null, PorterDuff.Mode.MULTIPLY);
        mutate.setBounds(cm.M(-12.0f), cm.M(-12.0f), cm.M(12.0f), cm.M(12.0f));
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.b.H();
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.b.J();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int width = (getWidth() / 2) - (cm.M(156.0f) / 2);
        int height = (getHeight() / 2) - cm.M(30.0f);
        int M = cm.M(60.0f) + width;
        int M2 = cm.M(60.0f) + height;
        dcb dcbVar = this.a;
        dcbVar.setBounds(width, height, M, M2);
        dcbVar.draw(canvas);
        canvas.save();
        canvas.translate(getWidth() / 2.0f, getHeight() / 2.0f);
        this.c.draw(canvas);
        canvas.restore();
        float M3 = cm.M(60.0f);
        float M4 = cm.M(60.0f);
        ImageReceiver imageReceiver = this.b;
        imageReceiver.h0(cm.M(96.0f) + width, height, M3, M4);
        imageReceiver.g(canvas);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cm.M(100.0f), TLObject.FLAG_30));
    }
}

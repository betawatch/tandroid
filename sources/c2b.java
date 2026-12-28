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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class c2b extends View {
    public final q2b a;
    public final ImageReceiver b;
    public final Drawable c;

    public c2b(Context context, TL_stars.StarGift starGift, TLObject tLObject) {
        super(context);
        q2b q2bVar = new q2b(this, starGift, 60, 0.27f);
        this.a = q2bVar;
        q2bVar.O = (byte) 3;
        sd0 sd0Var = new sd0((wie) null);
        sd0Var.n(tLObject);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.b = imageReceiver;
        imageReceiver.o0(nm.M(30.0f));
        imageReceiver.S(tLObject, sd0Var, null);
        Drawable mutate = context.getDrawable(R.drawable.chats_undo).mutate();
        this.c = mutate;
        cke.x(this, mutate, aje.t6, null, PorterDuff.Mode.MULTIPLY);
        mutate.setBounds(nm.M(-12.0f), nm.M(-12.0f), nm.M(12.0f), nm.M(12.0f));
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
        int width = (getWidth() / 2) - (nm.M(156.0f) / 2);
        int height = (getHeight() / 2) - nm.M(30.0f);
        int M = nm.M(60.0f) + width;
        int M2 = nm.M(60.0f) + height;
        q2b q2bVar = this.a;
        q2bVar.setBounds(width, height, M, M2);
        q2bVar.draw(canvas);
        canvas.save();
        canvas.translate(getWidth() / 2.0f, getHeight() / 2.0f);
        this.c.draw(canvas);
        canvas.restore();
        float M3 = nm.M(60.0f);
        float M4 = nm.M(60.0f);
        ImageReceiver imageReceiver = this.b;
        imageReceiver.g0(nm.M(96.0f) + width, height, M3, M4);
        imageReceiver.g(canvas);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(nm.M(100.0f), TLObject.FLAG_30));
    }
}

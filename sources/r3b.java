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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class r3b extends View {
    public final f4b a;
    public final ImageReceiver b;
    public final Drawable c;

    public r3b(Context context, TL_stars.StarGift starGift, TLObject tLObject) {
        super(context);
        f4b f4bVar = new f4b(this, starGift, 60, 0.27f);
        this.a = f4bVar;
        f4bVar.L = (byte) 3;
        ad0 ad0Var = new ad0((yxb) null);
        ad0Var.k(tLObject);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.b = imageReceiver;
        imageReceiver.q0(bm.M(30.0f));
        imageReceiver.U(tLObject, ad0Var, null);
        Drawable mutate = context.getDrawable(R.drawable.chats_undo).mutate();
        this.c = mutate;
        ezb.x(this, mutate, cyb.t6, null, PorterDuff.Mode.MULTIPLY);
        mutate.setBounds(bm.M(-12.0f), bm.M(-12.0f), bm.M(12.0f), bm.M(12.0f));
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.b.I();
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.b.K();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int width = (getWidth() / 2) - (bm.M(156.0f) / 2);
        int height = (getHeight() / 2) - bm.M(30.0f);
        int M = bm.M(60.0f) + width;
        int M2 = bm.M(60.0f) + height;
        f4b f4bVar = this.a;
        f4bVar.setBounds(width, height, M, M2);
        f4bVar.draw(canvas);
        canvas.save();
        canvas.translate(getWidth() / 2.0f, getHeight() / 2.0f);
        this.c.draw(canvas);
        canvas.restore();
        float M3 = bm.M(60.0f);
        float M4 = bm.M(60.0f);
        ImageReceiver imageReceiver = this.b;
        imageReceiver.i0(bm.M(96.0f) + width, height, M3, M4);
        imageReceiver.h(canvas, null);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(100.0f), TLObject.FLAG_30));
    }
}

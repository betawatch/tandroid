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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class mdb extends View {
    public final aeb a;
    public final ImageReceiver b;
    public final Drawable c;

    public mdb(Context context, TL_stars.StarGift starGift, TLObject tLObject) {
        super(context);
        aeb aebVar = new aeb(this, starGift, 60, 0.27f);
        this.a = aebVar;
        aebVar.O = (byte) 3;
        le0 le0Var = new le0((h8c) null);
        le0Var.k(tLObject);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.b = imageReceiver;
        imageReceiver.p0(cn.M(30.0f));
        imageReceiver.T(tLObject, le0Var, null);
        Drawable mutate = context.getDrawable(R.drawable.chats_undo).mutate();
        this.c = mutate;
        n9c.x(this, mutate, l8c.t6, null, PorterDuff.Mode.MULTIPLY);
        mutate.setBounds(cn.M(-12.0f), cn.M(-12.0f), cn.M(12.0f), cn.M(12.0f));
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
        int width = (getWidth() / 2) - (cn.M(156.0f) / 2);
        int height = (getHeight() / 2) - cn.M(30.0f);
        int M = cn.M(60.0f) + width;
        int M2 = cn.M(60.0f) + height;
        aeb aebVar = this.a;
        aebVar.setBounds(width, height, M, M2);
        aebVar.draw(canvas);
        canvas.save();
        canvas.translate(getWidth() / 2.0f, getHeight() / 2.0f);
        this.c.draw(canvas);
        canvas.restore();
        float M3 = cn.M(60.0f);
        float M4 = cn.M(60.0f);
        ImageReceiver imageReceiver = this.b;
        imageReceiver.h0(cn.M(96.0f) + width, height, M3, M4);
        imageReceiver.g(canvas);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cn.M(100.0f), TLObject.FLAG_30));
    }
}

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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class s3b extends View {
    public final g4b a;
    public final ImageReceiver b;
    public final Drawable c;

    public s3b(Context context, TL_stars.StarGift starGift, TLObject tLObject) {
        super(context);
        g4b g4bVar = new g4b(this, starGift, 60, 0.27f);
        this.a = g4bVar;
        g4bVar.L = (byte) 3;
        ad0 ad0Var = new ad0((ayb) null);
        ad0Var.k(tLObject);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.b = imageReceiver;
        imageReceiver.q0(bm.M(30.0f));
        imageReceiver.U(tLObject, ad0Var, null);
        Drawable mutate = context.getDrawable(R.drawable.chats_undo).mutate();
        this.c = mutate;
        gzb.x(this, mutate, eyb.t6, null, PorterDuff.Mode.MULTIPLY);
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
        g4b g4bVar = this.a;
        g4bVar.setBounds(width, height, M, M2);
        g4bVar.draw(canvas);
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

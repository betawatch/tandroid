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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class sxa extends View {
    public final gya a;
    public final ImageReceiver b;
    public final Drawable c;

    public sxa(Context context, TL_stars.StarGift starGift, TLObject tLObject) {
        super(context);
        gya gyaVar = new gya(this, starGift, 60, 0.27f);
        this.a = gyaVar;
        gyaVar.L = (byte) 3;
        rb0 rb0Var = new rb0((trb) null);
        rb0Var.k(tLObject);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.b = imageReceiver;
        imageReceiver.q0(hl.M(30.0f));
        imageReceiver.U(tLObject, rb0Var, null);
        Drawable mutate = context.getDrawable(R.drawable.chats_undo).mutate();
        this.c = mutate;
        vsb.x(this, mutate, xrb.z6, null, PorterDuff.Mode.MULTIPLY);
        mutate.setBounds(hl.M(-12.0f), hl.M(-12.0f), hl.M(12.0f), hl.M(12.0f));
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
        int width = (getWidth() / 2) - (hl.M(156.0f) / 2);
        int height = (getHeight() / 2) - hl.M(30.0f);
        int M = hl.M(60.0f) + width;
        int M2 = hl.M(60.0f) + height;
        gya gyaVar = this.a;
        gyaVar.setBounds(width, height, M, M2);
        gyaVar.draw(canvas);
        canvas.save();
        canvas.translate(getWidth() / 2.0f, getHeight() / 2.0f);
        this.c.draw(canvas);
        canvas.restore();
        float M3 = hl.M(60.0f);
        float M4 = hl.M(60.0f);
        ImageReceiver imageReceiver = this.b;
        imageReceiver.i0(hl.M(96.0f) + width, height, M3, M4);
        imageReceiver.h(canvas, null);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(hl.M(100.0f), TLObject.FLAG_30));
    }
}

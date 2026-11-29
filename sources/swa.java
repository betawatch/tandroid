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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class swa extends View {
    public final gxa a;
    public final ImageReceiver b;
    public final Drawable c;

    public swa(Context context, TL_stars.StarGift starGift, TLObject tLObject) {
        super(context);
        gxa gxaVar = new gxa(this, starGift, 60, 0.27f);
        this.a = gxaVar;
        gxaVar.L = (byte) 3;
        rc0 rc0Var = new rc0((wqb) null);
        rc0Var.k(tLObject);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.b = imageReceiver;
        imageReceiver.q0(hm.L(30.0f));
        imageReceiver.U(tLObject, rc0Var, null);
        Drawable mutate = context.getDrawable(R.drawable.chats_undo).mutate();
        this.c = mutate;
        asb.x(this, mutate, brb.z6, null, PorterDuff.Mode.MULTIPLY);
        mutate.setBounds(hm.L(-12.0f), hm.L(-12.0f), hm.L(12.0f), hm.L(12.0f));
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
        int width = (getWidth() / 2) - (hm.L(156.0f) / 2);
        int height = (getHeight() / 2) - hm.L(30.0f);
        int L = hm.L(60.0f) + width;
        int L2 = hm.L(60.0f) + height;
        gxa gxaVar = this.a;
        gxaVar.setBounds(width, height, L, L2);
        gxaVar.draw(canvas);
        canvas.save();
        canvas.translate(getWidth() / 2.0f, getHeight() / 2.0f);
        this.c.draw(canvas);
        canvas.restore();
        float L3 = hm.L(60.0f);
        float L4 = hm.L(60.0f);
        ImageReceiver imageReceiver = this.b;
        imageReceiver.i0(hm.L(96.0f) + width, height, L3, L4);
        imageReceiver.h(canvas, null);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(hm.L(100.0f), TLObject.FLAG_30));
    }
}

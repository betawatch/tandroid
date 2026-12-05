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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class d1b extends View {
    public final r1b a;
    public final ImageReceiver b;
    public final Drawable c;

    public d1b(Context context, TL_stars.StarGift starGift, TLObject tLObject) {
        super(context);
        r1b r1bVar = new r1b(this, starGift, 60, 0.27f);
        this.a = r1bVar;
        r1bVar.L = (byte) 3;
        pc0 pc0Var = new pc0((hvb) null);
        pc0Var.k(tLObject);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.b = imageReceiver;
        imageReceiver.q0(pl.M(30.0f));
        imageReceiver.U(tLObject, pc0Var, null);
        Drawable mutate = context.getDrawable(R.drawable.chats_undo).mutate();
        this.c = mutate;
        jwb.x(this, mutate, lvb.z6, null, PorterDuff.Mode.MULTIPLY);
        mutate.setBounds(pl.M(-12.0f), pl.M(-12.0f), pl.M(12.0f), pl.M(12.0f));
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
        int width = (getWidth() / 2) - (pl.M(156.0f) / 2);
        int height = (getHeight() / 2) - pl.M(30.0f);
        int M = pl.M(60.0f) + width;
        int M2 = pl.M(60.0f) + height;
        r1b r1bVar = this.a;
        r1bVar.setBounds(width, height, M, M2);
        r1bVar.draw(canvas);
        canvas.save();
        canvas.translate(getWidth() / 2.0f, getHeight() / 2.0f);
        this.c.draw(canvas);
        canvas.restore();
        float M3 = pl.M(60.0f);
        float M4 = pl.M(60.0f);
        ImageReceiver imageReceiver = this.b;
        imageReceiver.i0(pl.M(96.0f) + width, height, M3, M4);
        imageReceiver.h(canvas, null);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pl.M(100.0f), TLObject.FLAG_30));
    }
}

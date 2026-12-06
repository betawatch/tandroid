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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class m1b extends View {
    public final a2b a;
    public final ImageReceiver b;
    public final Drawable c;

    public m1b(Context context, TL_stars.StarGift starGift, TLObject tLObject) {
        super(context);
        a2b a2bVar = new a2b(this, starGift, 60, 0.27f);
        this.a = a2bVar;
        a2bVar.L = (byte) 3;
        uc0 uc0Var = new uc0((nvb) null);
        uc0Var.k(tLObject);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.b = imageReceiver;
        imageReceiver.q0(ul.M(30.0f));
        imageReceiver.U(tLObject, uc0Var, null);
        Drawable mutate = context.getDrawable(R.drawable.chats_undo).mutate();
        this.c = mutate;
        qwb.x(this, mutate, svb.z6, null, PorterDuff.Mode.MULTIPLY);
        mutate.setBounds(ul.M(-12.0f), ul.M(-12.0f), ul.M(12.0f), ul.M(12.0f));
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
        int width = (getWidth() / 2) - (ul.M(156.0f) / 2);
        int height = (getHeight() / 2) - ul.M(30.0f);
        int M = ul.M(60.0f) + width;
        int M2 = ul.M(60.0f) + height;
        a2b a2bVar = this.a;
        a2bVar.setBounds(width, height, M, M2);
        a2bVar.draw(canvas);
        canvas.save();
        canvas.translate(getWidth() / 2.0f, getHeight() / 2.0f);
        this.c.draw(canvas);
        canvas.restore();
        float M3 = ul.M(60.0f);
        float M4 = ul.M(60.0f);
        ImageReceiver imageReceiver = this.b;
        imageReceiver.i0(ul.M(96.0f) + width, height, M3, M4);
        imageReceiver.h(canvas, null);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ul.M(100.0f), TLObject.FLAG_30));
    }
}

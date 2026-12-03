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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class qza extends View {
    public final e0b a;
    public final ImageReceiver b;
    public final Drawable c;

    public qza(Context context, TL_stars.StarGift starGift, TLObject tLObject) {
        super(context);
        e0b e0bVar = new e0b(this, starGift, 60, 0.27f);
        this.a = e0bVar;
        e0bVar.L = (byte) 3;
        oc0 oc0Var = new oc0((stb) null);
        oc0Var.k(tLObject);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.b = imageReceiver;
        imageReceiver.q0(ol.M(30.0f));
        imageReceiver.U(tLObject, oc0Var, null);
        Drawable mutate = context.getDrawable(R.drawable.chats_undo).mutate();
        this.c = mutate;
        vub.x(this, mutate, xtb.z6, null, PorterDuff.Mode.MULTIPLY);
        mutate.setBounds(ol.M(-12.0f), ol.M(-12.0f), ol.M(12.0f), ol.M(12.0f));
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
        int width = (getWidth() / 2) - (ol.M(156.0f) / 2);
        int height = (getHeight() / 2) - ol.M(30.0f);
        int M = ol.M(60.0f) + width;
        int M2 = ol.M(60.0f) + height;
        e0b e0bVar = this.a;
        e0bVar.setBounds(width, height, M, M2);
        e0bVar.draw(canvas);
        canvas.save();
        canvas.translate(getWidth() / 2.0f, getHeight() / 2.0f);
        this.c.draw(canvas);
        canvas.restore();
        float M3 = ol.M(60.0f);
        float M4 = ol.M(60.0f);
        ImageReceiver imageReceiver = this.b;
        imageReceiver.i0(ol.M(96.0f) + width, height, M3, M4);
        imageReceiver.h(canvas, null);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ol.M(100.0f), TLObject.FLAG_30));
    }
}

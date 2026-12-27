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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class hcb extends View {
    public final vcb a;
    public final ImageReceiver b;
    public final Drawable c;

    public hcb(Context context, TL_stars.StarGift starGift, TLObject tLObject) {
        super(context);
        vcb vcbVar = new vcb(this, starGift, 60, 0.27f);
        this.a = vcbVar;
        vcbVar.O = (byte) 3;
        je0 je0Var = new je0((bqd) null);
        je0Var.k(tLObject);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.b = imageReceiver;
        imageReceiver.p0(an.M(30.0f));
        imageReceiver.T(tLObject, je0Var, null);
        Drawable mutate = context.getDrawable(R.drawable.chats_undo).mutate();
        this.c = mutate;
        hrd.x(this, mutate, fqd.t6, null, PorterDuff.Mode.MULTIPLY);
        mutate.setBounds(an.M(-12.0f), an.M(-12.0f), an.M(12.0f), an.M(12.0f));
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
        int width = (getWidth() / 2) - (an.M(156.0f) / 2);
        int height = (getHeight() / 2) - an.M(30.0f);
        int M = an.M(60.0f) + width;
        int M2 = an.M(60.0f) + height;
        vcb vcbVar = this.a;
        vcbVar.setBounds(width, height, M, M2);
        vcbVar.draw(canvas);
        canvas.save();
        canvas.translate(getWidth() / 2.0f, getHeight() / 2.0f);
        this.c.draw(canvas);
        canvas.restore();
        float M3 = an.M(60.0f);
        float M4 = an.M(60.0f);
        ImageReceiver imageReceiver = this.b;
        imageReceiver.h0(an.M(96.0f) + width, height, M3, M4);
        imageReceiver.g(canvas);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(an.M(100.0f), TLObject.FLAG_30));
    }
}

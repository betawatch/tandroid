// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.view.View;
import java.util.HashSet;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class qza extends View implements otb {
    public final d0b a;
    public final ImageReceiver b;
    private final Path c;
    public final Paint d;

    public qza(Context context, TL_stars.StarGift starGift, TLObject tLObject) {
        super(context);
        Path path = new Path();
        this.c = path;
        Paint paint = new Paint(1);
        this.d = paint;
        tub tubVar = uub.a;
        d0b d0bVar = new d0b(this, starGift, 60, 0.27f);
        this.a = d0bVar;
        d0bVar.L = (byte) 3;
        oc0 oc0Var = new oc0((rtb) null);
        oc0Var.k(tLObject);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.b = imageReceiver;
        imageReceiver.q0(ol.M(30.0f));
        imageReceiver.U(tLObject, oc0Var, null);
        paint.setColor(wtb.w0(null, wtb.E6, false));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeJoin(Paint.Join.ROUND);
        paint.setStrokeWidth(ol.M(2.0f));
        path.rewind();
        path.moveTo(0.0f, -ol.M(8.0f));
        path.lineTo(ol.M(6.166f), 0.0f);
        path.lineTo(0.0f, ol.M(8.0f));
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
        d0b d0bVar = this.a;
        d0bVar.setBounds(width, height, M, M2);
        d0bVar.draw(canvas);
        canvas.save();
        canvas.translate((getWidth() / 2.0f) - (ol.M(6.166f) / 2.0f), getHeight() / 2.0f);
        canvas.drawPath(this.c, this.d);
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

    @Override // otb
    public final void updateColors() {
        Paint paint = this.d;
        try {
            int i = wtb.E6;
            paint.setColor(wtb.w0(null, i, false));
            paint.setColor(wtb.w0(null, i, false));
            invalidate();
        } catch (Exception e) {
            ue4.g(e, true);
        }
    }

    @Override // otb
    public final void addColorKeys(HashSet hashSet) {
    }

    public qza(Context context, TL_stars.StarGift starGift) {
        super(context);
        Path path = new Path();
        this.c = path;
        Paint paint = new Paint(1);
        this.d = paint;
        tub tubVar = uub.a;
        d0b d0bVar = new d0b(this, starGift, 60, 0.27f);
        this.a = d0bVar;
        d0bVar.L = (byte) 3;
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.b = imageReceiver;
        imageReceiver.q0(ol.M(30.0f));
        imageReceiver.g0(sea.a(60, "fragment"));
        paint.setColor(wtb.w0(null, wtb.E6, false));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeJoin(Paint.Join.ROUND);
        paint.setStrokeWidth(ol.M(2.33f));
        path.rewind();
        path.moveTo(0.0f, -ol.M(8.0f));
        path.lineTo(ol.M(6.166f), 0.0f);
        path.lineTo(0.0f, ol.M(8.0f));
    }
}

// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.view.View;
import java.util.HashSet;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class leb extends View implements e8c {
    public final ImageReceiver a;
    public final ImageReceiver b;
    private final Path c;
    public final Paint d;

    public leb(Context context, TLObject tLObject, TLObject tLObject2) {
        super(context);
        Path path = new Path();
        this.c = path;
        Paint paint = new Paint(1);
        this.d = paint;
        m9c m9cVar = n9c.a;
        le0 le0Var = new le0((h8c) null);
        le0Var.k(tLObject);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.a = imageReceiver;
        imageReceiver.p0(cn.M(30.0f));
        imageReceiver.T(tLObject, le0Var, null);
        le0 le0Var2 = new le0((h8c) null);
        le0Var2.k(tLObject2);
        ImageReceiver imageReceiver2 = new ImageReceiver(this);
        this.b = imageReceiver2;
        imageReceiver2.p0(cn.M(30.0f));
        imageReceiver2.T(tLObject2, le0Var2, null);
        paint.setColor(l8c.v0(null, l8c.y6, false));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeJoin(Paint.Join.ROUND);
        paint.setStrokeWidth(cn.M(2.0f));
        path.rewind();
        path.moveTo(0.0f, -cn.M(8.0f));
        path.lineTo(cn.M(6.166f), 0.0f);
        path.lineTo(0.0f, cn.M(8.0f));
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.a.H();
        this.b.H();
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.a.J();
        this.b.J();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int width = (getWidth() / 2) - (cn.M(156.0f) / 2);
        float height = (getHeight() / 2) - cn.M(30.0f);
        float M = cn.M(60.0f);
        float M2 = cn.M(60.0f);
        ImageReceiver imageReceiver = this.a;
        imageReceiver.h0(width, height, M, M2);
        imageReceiver.g(canvas);
        canvas.save();
        canvas.translate((getWidth() / 2.0f) - (cn.M(6.166f) / 2.0f), getHeight() / 2.0f);
        canvas.drawPath(this.c, this.d);
        canvas.restore();
        float M3 = cn.M(96.0f) + width;
        float M4 = cn.M(60.0f);
        float M5 = cn.M(60.0f);
        ImageReceiver imageReceiver2 = this.b;
        imageReceiver2.h0(M3, height, M4, M5);
        imageReceiver2.g(canvas);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cn.M(100.0f), TLObject.FLAG_30));
    }

    @Override // e8c
    public final void updateColors() {
        try {
            this.d.setColor(l8c.v0(null, l8c.y6, false));
            invalidate();
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    @Override // e8c
    public final void addColorKeys(HashSet hashSet) {
    }
}

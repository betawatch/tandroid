// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.view.View;
import java.util.HashSet;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class gdb extends View implements ypd {
    public final ImageReceiver a;
    public final ImageReceiver b;
    private final Path c;
    public final Paint d;

    public gdb(Context context, TLObject tLObject, TLObject tLObject2) {
        super(context);
        Path path = new Path();
        this.c = path;
        Paint paint = new Paint(1);
        this.d = paint;
        grd grdVar = hrd.a;
        je0 je0Var = new je0((bqd) null);
        je0Var.k(tLObject);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.a = imageReceiver;
        imageReceiver.p0(an.M(30.0f));
        imageReceiver.T(tLObject, je0Var, null);
        je0 je0Var2 = new je0((bqd) null);
        je0Var2.k(tLObject2);
        ImageReceiver imageReceiver2 = new ImageReceiver(this);
        this.b = imageReceiver2;
        imageReceiver2.p0(an.M(30.0f));
        imageReceiver2.T(tLObject2, je0Var2, null);
        paint.setColor(fqd.v0(null, fqd.y6, false));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeJoin(Paint.Join.ROUND);
        paint.setStrokeWidth(an.M(2.0f));
        path.rewind();
        path.moveTo(0.0f, -an.M(8.0f));
        path.lineTo(an.M(6.166f), 0.0f);
        path.lineTo(0.0f, an.M(8.0f));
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
        int width = (getWidth() / 2) - (an.M(156.0f) / 2);
        float height = (getHeight() / 2) - an.M(30.0f);
        float M = an.M(60.0f);
        float M2 = an.M(60.0f);
        ImageReceiver imageReceiver = this.a;
        imageReceiver.h0(width, height, M, M2);
        imageReceiver.g(canvas);
        canvas.save();
        canvas.translate((getWidth() / 2.0f) - (an.M(6.166f) / 2.0f), getHeight() / 2.0f);
        canvas.drawPath(this.c, this.d);
        canvas.restore();
        float M3 = an.M(96.0f) + width;
        float M4 = an.M(60.0f);
        float M5 = an.M(60.0f);
        ImageReceiver imageReceiver2 = this.b;
        imageReceiver2.h0(M3, height, M4, M5);
        imageReceiver2.g(canvas);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(an.M(100.0f), TLObject.FLAG_30));
    }

    @Override // ypd
    public final void updateColors() {
        try {
            this.d.setColor(fqd.v0(null, fqd.y6, false));
            invalidate();
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }

    @Override // ypd
    public final void addColorKeys(HashSet hashSet) {
    }
}

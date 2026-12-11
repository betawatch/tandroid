// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.view.View;
import java.util.HashSet;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class c3b extends View implements bwb {
    public final ImageReceiver a;
    public final ImageReceiver b;
    private final Path c;
    public final Paint d;

    public c3b(Context context, TLObject tLObject, TLObject tLObject2) {
        super(context);
        Path path = new Path();
        this.c = path;
        Paint paint = new Paint(1);
        this.d = paint;
        gxb gxbVar = hxb.a;
        zc0 zc0Var = new zc0((ewb) null);
        zc0Var.k(tLObject);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.a = imageReceiver;
        imageReceiver.q0(am.M(30.0f));
        imageReceiver.U(tLObject, zc0Var, null);
        zc0 zc0Var2 = new zc0((ewb) null);
        zc0Var2.k(tLObject2);
        ImageReceiver imageReceiver2 = new ImageReceiver(this);
        this.b = imageReceiver2;
        imageReceiver2.q0(am.M(30.0f));
        imageReceiver2.U(tLObject2, zc0Var2, null);
        paint.setColor(jwb.x0(null, jwb.E6, false));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeJoin(Paint.Join.ROUND);
        paint.setStrokeWidth(am.M(2.0f));
        path.rewind();
        path.moveTo(0.0f, -am.M(8.0f));
        path.lineTo(am.M(6.166f), 0.0f);
        path.lineTo(0.0f, am.M(8.0f));
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.a.I();
        this.b.I();
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.a.K();
        this.b.K();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int width = (getWidth() / 2) - (am.M(156.0f) / 2);
        float height = (getHeight() / 2) - am.M(30.0f);
        float M = am.M(60.0f);
        float M2 = am.M(60.0f);
        ImageReceiver imageReceiver = this.a;
        imageReceiver.i0(width, height, M, M2);
        imageReceiver.h(canvas, null);
        canvas.save();
        canvas.translate((getWidth() / 2.0f) - (am.M(6.166f) / 2.0f), getHeight() / 2.0f);
        canvas.drawPath(this.c, this.d);
        canvas.restore();
        float M3 = am.M(96.0f) + width;
        float M4 = am.M(60.0f);
        float M5 = am.M(60.0f);
        ImageReceiver imageReceiver2 = this.b;
        imageReceiver2.i0(M3, height, M4, M5);
        imageReceiver2.h(canvas, null);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(am.M(100.0f), TLObject.FLAG_30));
    }

    @Override // bwb
    public final void updateColors() {
        try {
            this.d.setColor(jwb.x0(null, jwb.E6, false));
            invalidate();
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    @Override // bwb
    public final void addColorKeys(HashSet hashSet) {
    }
}

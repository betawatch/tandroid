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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class qbb extends View implements c6c {
    public final dcb a;
    public final ImageReceiver b;
    private final Path c;
    public final Paint d;

    public qbb(Context context, TL_stars.StarGift starGift, TLObject tLObject) {
        super(context);
        Path path = new Path();
        this.c = path;
        Paint paint = new Paint(1);
        this.d = paint;
        l7c l7cVar = m7c.a;
        dcb dcbVar = new dcb(this, starGift, 60, 0.27f);
        this.a = dcbVar;
        dcbVar.O = (byte) 3;
        ld0 ld0Var = new ld0((f6c) null);
        ld0Var.k(tLObject);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.b = imageReceiver;
        imageReceiver.p0(cm.M(30.0f));
        imageReceiver.T(tLObject, ld0Var, null);
        paint.setColor(j6c.v0(null, j6c.y6, false));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeJoin(Paint.Join.ROUND);
        paint.setStrokeWidth(cm.M(2.0f));
        path.rewind();
        path.moveTo(0.0f, -cm.M(8.0f));
        path.lineTo(cm.M(6.166f), 0.0f);
        path.lineTo(0.0f, cm.M(8.0f));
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
        int width = (getWidth() / 2) - (cm.M(156.0f) / 2);
        int height = (getHeight() / 2) - cm.M(30.0f);
        int M = cm.M(60.0f) + width;
        int M2 = cm.M(60.0f) + height;
        dcb dcbVar = this.a;
        dcbVar.setBounds(width, height, M, M2);
        dcbVar.draw(canvas);
        canvas.save();
        canvas.translate((getWidth() / 2.0f) - (cm.M(6.166f) / 2.0f), getHeight() / 2.0f);
        canvas.drawPath(this.c, this.d);
        canvas.restore();
        float M3 = cm.M(60.0f);
        float M4 = cm.M(60.0f);
        ImageReceiver imageReceiver = this.b;
        imageReceiver.h0(cm.M(96.0f) + width, height, M3, M4);
        imageReceiver.g(canvas);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cm.M(100.0f), TLObject.FLAG_30));
    }

    @Override // c6c
    public final void updateColors() {
        Paint paint = this.d;
        try {
            int i = j6c.y6;
            paint.setColor(j6c.v0(null, i, false));
            paint.setColor(j6c.v0(null, i, false));
            invalidate();
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override // c6c
    public final void addColorKeys(HashSet hashSet) {
    }

    public qbb(Context context, TL_stars.StarGift starGift) {
        super(context);
        Path path = new Path();
        this.c = path;
        Paint paint = new Paint(1);
        this.d = paint;
        l7c l7cVar = m7c.a;
        dcb dcbVar = new dcb(this, starGift, 60, 0.27f);
        this.a = dcbVar;
        dcbVar.O = (byte) 3;
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.b = imageReceiver;
        imageReceiver.p0(cm.M(30.0f));
        imageReceiver.f0(lqa.a(60, "fragment"));
        paint.setColor(j6c.v0(null, j6c.y6, false));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeJoin(Paint.Join.ROUND);
        paint.setStrokeWidth(cm.M(2.33f));
        path.rewind();
        path.moveTo(0.0f, -cm.M(8.0f));
        path.lineTo(cm.M(6.166f), 0.0f);
        path.lineTo(0.0f, cm.M(8.0f));
    }
}

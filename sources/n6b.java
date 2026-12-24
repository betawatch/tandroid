// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.view.View;
import java.util.HashSet;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class n6b extends View implements h0c {
    public final ImageReceiver a;
    public final ImageReceiver b;
    private final Path c;
    public final Paint d;

    public n6b(Context context, TLObject tLObject, TLObject tLObject2) {
        super(context);
        Path path = new Path();
        this.c = path;
        Paint paint = new Paint(1);
        this.d = paint;
        q1c q1cVar = r1c.a;
        ad0 ad0Var = new ad0((k0c) null);
        ad0Var.k(tLObject);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.a = imageReceiver;
        imageReceiver.o0(bm.M(30.0f));
        imageReceiver.S(tLObject, ad0Var, null);
        ad0 ad0Var2 = new ad0((k0c) null);
        ad0Var2.k(tLObject2);
        ImageReceiver imageReceiver2 = new ImageReceiver(this);
        this.b = imageReceiver2;
        imageReceiver2.o0(bm.M(30.0f));
        imageReceiver2.S(tLObject2, ad0Var2, null);
        paint.setColor(p0c.v0(null, p0c.y6, false));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeJoin(Paint.Join.ROUND);
        paint.setStrokeWidth(bm.M(2.0f));
        path.rewind();
        path.moveTo(0.0f, -bm.M(8.0f));
        path.lineTo(bm.M(6.166f), 0.0f);
        path.lineTo(0.0f, bm.M(8.0f));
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
        int width = (getWidth() / 2) - (bm.M(156.0f) / 2);
        float height = (getHeight() / 2) - bm.M(30.0f);
        float M = bm.M(60.0f);
        float M2 = bm.M(60.0f);
        ImageReceiver imageReceiver = this.a;
        imageReceiver.g0(width, height, M, M2);
        imageReceiver.g(canvas);
        canvas.save();
        canvas.translate((getWidth() / 2.0f) - (bm.M(6.166f) / 2.0f), getHeight() / 2.0f);
        canvas.drawPath(this.c, this.d);
        canvas.restore();
        float M3 = bm.M(96.0f) + width;
        float M4 = bm.M(60.0f);
        float M5 = bm.M(60.0f);
        ImageReceiver imageReceiver2 = this.b;
        imageReceiver2.g0(M3, height, M4, M5);
        imageReceiver2.g(canvas);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(100.0f), TLObject.FLAG_30));
    }

    @Override // h0c
    public final void updateColors() {
        try {
            this.d.setColor(p0c.v0(null, p0c.y6, false));
            invalidate();
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override // h0c
    public final void addColorKeys(HashSet hashSet) {
    }
}

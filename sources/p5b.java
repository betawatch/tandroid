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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class p5b extends View implements h0c {
    public final c6b a;
    public final ImageReceiver b;
    private final Path c;
    public final Paint d;

    public p5b(Context context, TL_stars.StarGift starGift, TLObject tLObject) {
        super(context);
        Path path = new Path();
        this.c = path;
        Paint paint = new Paint(1);
        this.d = paint;
        q1c q1cVar = r1c.a;
        c6b c6bVar = new c6b(this, starGift, 60, 0.27f);
        this.a = c6bVar;
        c6bVar.L = (byte) 3;
        ad0 ad0Var = new ad0((k0c) null);
        ad0Var.k(tLObject);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.b = imageReceiver;
        imageReceiver.o0(bm.M(30.0f));
        imageReceiver.S(tLObject, ad0Var, null);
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
        this.b.H();
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.b.J();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int width = (getWidth() / 2) - (bm.M(156.0f) / 2);
        int height = (getHeight() / 2) - bm.M(30.0f);
        int M = bm.M(60.0f) + width;
        int M2 = bm.M(60.0f) + height;
        c6b c6bVar = this.a;
        c6bVar.setBounds(width, height, M, M2);
        c6bVar.draw(canvas);
        canvas.save();
        canvas.translate((getWidth() / 2.0f) - (bm.M(6.166f) / 2.0f), getHeight() / 2.0f);
        canvas.drawPath(this.c, this.d);
        canvas.restore();
        float M3 = bm.M(60.0f);
        float M4 = bm.M(60.0f);
        ImageReceiver imageReceiver = this.b;
        imageReceiver.g0(bm.M(96.0f) + width, height, M3, M4);
        imageReceiver.g(canvas);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(100.0f), TLObject.FLAG_30));
    }

    @Override // h0c
    public final void updateColors() {
        Paint paint = this.d;
        try {
            int i = p0c.y6;
            paint.setColor(p0c.v0(null, i, false));
            paint.setColor(p0c.v0(null, i, false));
            invalidate();
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override // h0c
    public final void addColorKeys(HashSet hashSet) {
    }

    public p5b(Context context, TL_stars.StarGift starGift) {
        super(context);
        Path path = new Path();
        this.c = path;
        Paint paint = new Paint(1);
        this.d = paint;
        q1c q1cVar = r1c.a;
        c6b c6bVar = new c6b(this, starGift, 60, 0.27f);
        this.a = c6bVar;
        c6bVar.L = (byte) 3;
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.b = imageReceiver;
        imageReceiver.o0(bm.M(30.0f));
        imageReceiver.e0(kka.a(60, "fragment"));
        paint.setColor(p0c.v0(null, p0c.y6, false));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeJoin(Paint.Join.ROUND);
        paint.setStrokeWidth(bm.M(2.33f));
        path.rewind();
        path.moveTo(0.0f, -bm.M(8.0f));
        path.lineTo(bm.M(6.166f), 0.0f);
        path.lineTo(0.0f, bm.M(8.0f));
    }
}

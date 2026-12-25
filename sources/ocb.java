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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class ocb extends View implements w6c {
    public final bdb a;
    public final ImageReceiver b;
    private final Path c;
    public final Paint d;

    public ocb(Context context, TL_stars.StarGift starGift, TLObject tLObject) {
        super(context);
        Path path = new Path();
        this.c = path;
        Paint paint = new Paint(1);
        this.d = paint;
        e8c e8cVar = f8c.a;
        bdb bdbVar = new bdb(this, starGift, 60, 0.27f);
        this.a = bdbVar;
        bdbVar.O = (byte) 3;
        le0 le0Var = new le0((z6c) null);
        le0Var.k(tLObject);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.b = imageReceiver;
        imageReceiver.p0(cn.M(30.0f));
        imageReceiver.T(tLObject, le0Var, null);
        paint.setColor(d7c.v0(null, d7c.y6, false));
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
        this.b.H();
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.b.J();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int width = (getWidth() / 2) - (cn.M(156.0f) / 2);
        int height = (getHeight() / 2) - cn.M(30.0f);
        int M = cn.M(60.0f) + width;
        int M2 = cn.M(60.0f) + height;
        bdb bdbVar = this.a;
        bdbVar.setBounds(width, height, M, M2);
        bdbVar.draw(canvas);
        canvas.save();
        canvas.translate((getWidth() / 2.0f) - (cn.M(6.166f) / 2.0f), getHeight() / 2.0f);
        canvas.drawPath(this.c, this.d);
        canvas.restore();
        float M3 = cn.M(60.0f);
        float M4 = cn.M(60.0f);
        ImageReceiver imageReceiver = this.b;
        imageReceiver.h0(cn.M(96.0f) + width, height, M3, M4);
        imageReceiver.g(canvas);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cn.M(100.0f), TLObject.FLAG_30));
    }

    @Override // w6c
    public final void updateColors() {
        Paint paint = this.d;
        try {
            int i = d7c.y6;
            paint.setColor(d7c.v0(null, i, false));
            paint.setColor(d7c.v0(null, i, false));
            invalidate();
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    @Override // w6c
    public final void addColorKeys(HashSet hashSet) {
    }

    public ocb(Context context, TL_stars.StarGift starGift) {
        super(context);
        Path path = new Path();
        this.c = path;
        Paint paint = new Paint(1);
        this.d = paint;
        e8c e8cVar = f8c.a;
        bdb bdbVar = new bdb(this, starGift, 60, 0.27f);
        this.a = bdbVar;
        bdbVar.O = (byte) 3;
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.b = imageReceiver;
        imageReceiver.p0(cn.M(30.0f));
        imageReceiver.f0(cra.a(60, "fragment"));
        paint.setColor(d7c.v0(null, d7c.y6, false));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeJoin(Paint.Join.ROUND);
        paint.setStrokeWidth(cn.M(2.33f));
        path.rewind();
        path.moveTo(0.0f, -cn.M(8.0f));
        path.lineTo(cn.M(6.166f), 0.0f);
        path.lineTo(0.0f, cn.M(8.0f));
    }
}

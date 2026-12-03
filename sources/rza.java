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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class rza extends View implements ptb {
    public final e0b a;
    public final ImageReceiver b;
    private final Path c;
    public final Paint d;

    public rza(Context context, TL_stars.StarGift starGift, TLObject tLObject) {
        super(context);
        Path path = new Path();
        this.c = path;
        Paint paint = new Paint(1);
        this.d = paint;
        tub tubVar = uub.a;
        e0b e0bVar = new e0b(this, starGift, 60, 0.27f);
        this.a = e0bVar;
        e0bVar.L = (byte) 3;
        pc0 pc0Var = new pc0((stb) null);
        pc0Var.k(tLObject);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.b = imageReceiver;
        imageReceiver.q0(pl.M(30.0f));
        imageReceiver.U(tLObject, pc0Var, null);
        paint.setColor(wtb.w0(null, wtb.E6, false));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeJoin(Paint.Join.ROUND);
        paint.setStrokeWidth(pl.M(2.0f));
        path.rewind();
        path.moveTo(0.0f, -pl.M(8.0f));
        path.lineTo(pl.M(6.166f), 0.0f);
        path.lineTo(0.0f, pl.M(8.0f));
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
        int width = (getWidth() / 2) - (pl.M(156.0f) / 2);
        int height = (getHeight() / 2) - pl.M(30.0f);
        int M = pl.M(60.0f) + width;
        int M2 = pl.M(60.0f) + height;
        e0b e0bVar = this.a;
        e0bVar.setBounds(width, height, M, M2);
        e0bVar.draw(canvas);
        canvas.save();
        canvas.translate((getWidth() / 2.0f) - (pl.M(6.166f) / 2.0f), getHeight() / 2.0f);
        canvas.drawPath(this.c, this.d);
        canvas.restore();
        float M3 = pl.M(60.0f);
        float M4 = pl.M(60.0f);
        ImageReceiver imageReceiver = this.b;
        imageReceiver.i0(pl.M(96.0f) + width, height, M3, M4);
        imageReceiver.h(canvas, null);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pl.M(100.0f), TLObject.FLAG_30));
    }

    @Override // ptb
    public final void updateColors() {
        Paint paint = this.d;
        try {
            int i = wtb.E6;
            paint.setColor(wtb.w0(null, i, false));
            paint.setColor(wtb.w0(null, i, false));
            invalidate();
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override // ptb
    public final void addColorKeys(HashSet hashSet) {
    }

    public rza(Context context, TL_stars.StarGift starGift) {
        super(context);
        Path path = new Path();
        this.c = path;
        Paint paint = new Paint(1);
        this.d = paint;
        tub tubVar = uub.a;
        e0b e0bVar = new e0b(this, starGift, 60, 0.27f);
        this.a = e0bVar;
        e0bVar.L = (byte) 3;
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.b = imageReceiver;
        imageReceiver.q0(pl.M(30.0f));
        imageReceiver.g0(tea.a(60, "fragment"));
        paint.setColor(wtb.w0(null, wtb.E6, false));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeJoin(Paint.Join.ROUND);
        paint.setStrokeWidth(pl.M(2.33f));
        path.rewind();
        path.moveTo(0.0f, -pl.M(8.0f));
        path.lineTo(pl.M(6.166f), 0.0f);
        path.lineTo(0.0f, pl.M(8.0f));
    }
}

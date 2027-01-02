// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.view.View;
import java.util.HashSet;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ata extends View implements xue {
    public final ImageReceiver a;
    public final ImageReceiver b;
    private final Path c;
    public final Paint d;

    public ata(Context context, TLObject tLObject, TLObject tLObject2) {
        super(context);
        Path path = new Path();
        this.c = path;
        Paint paint = new Paint(1);
        this.d = paint;
        ewe eweVar = fwe.a;
        md0 md0Var = new md0((ave) null);
        md0Var.n(tLObject);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.a = imageReceiver;
        imageReceiver.o0(pm.M(30.0f));
        imageReceiver.S(tLObject, md0Var, null);
        md0 md0Var2 = new md0((ave) null);
        md0Var2.n(tLObject2);
        ImageReceiver imageReceiver2 = new ImageReceiver(this);
        this.b = imageReceiver2;
        imageReceiver2.o0(pm.M(30.0f));
        imageReceiver2.S(tLObject2, md0Var2, null);
        paint.setColor(eve.v0(null, eve.y6, false));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeJoin(Paint.Join.ROUND);
        paint.setStrokeWidth(pm.M(2.0f));
        path.rewind();
        path.moveTo(0.0f, -pm.M(8.0f));
        path.lineTo(pm.M(6.166f), 0.0f);
        path.lineTo(0.0f, pm.M(8.0f));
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
        int width = (getWidth() / 2) - (pm.M(156.0f) / 2);
        float height = (getHeight() / 2) - pm.M(30.0f);
        float M = pm.M(60.0f);
        float M2 = pm.M(60.0f);
        ImageReceiver imageReceiver = this.a;
        imageReceiver.g0(width, height, M, M2);
        imageReceiver.g(canvas);
        canvas.save();
        canvas.translate((getWidth() / 2.0f) - (pm.M(6.166f) / 2.0f), getHeight() / 2.0f);
        canvas.drawPath(this.c, this.d);
        canvas.restore();
        float M3 = pm.M(96.0f) + width;
        float M4 = pm.M(60.0f);
        float M5 = pm.M(60.0f);
        ImageReceiver imageReceiver2 = this.b;
        imageReceiver2.g0(M3, height, M4, M5);
        imageReceiver2.g(canvas);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pm.M(100.0f), TLObject.FLAG_30));
    }

    @Override // xue
    public final void updateColors() {
        try {
            this.d.setColor(eve.v0(null, eve.y6, false));
            invalidate();
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    @Override // xue
    public final void addColorKeys(HashSet hashSet) {
    }
}

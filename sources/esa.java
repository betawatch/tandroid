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
public final class esa extends View implements xue {
    public final qsa a;
    public final ImageReceiver b;
    private final Path c;
    public final Paint d;

    public esa(Context context, cwc cwcVar, TLObject tLObject) {
        super(context);
        Path path = new Path();
        this.c = path;
        Paint paint = new Paint(1);
        this.d = paint;
        ewe eweVar = fwe.a;
        qsa qsaVar = new qsa(this, cwcVar, 60, 0.27f);
        this.a = qsaVar;
        qsaVar.O = (byte) 3;
        md0 md0Var = new md0((ave) null);
        md0Var.n(tLObject);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.b = imageReceiver;
        imageReceiver.o0(pm.M(30.0f));
        imageReceiver.S(tLObject, md0Var, null);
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
        this.b.H();
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.b.J();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int width = (getWidth() / 2) - (pm.M(156.0f) / 2);
        int height = (getHeight() / 2) - pm.M(30.0f);
        int M = pm.M(60.0f) + width;
        int M2 = pm.M(60.0f) + height;
        qsa qsaVar = this.a;
        qsaVar.setBounds(width, height, M, M2);
        qsaVar.draw(canvas);
        canvas.save();
        canvas.translate((getWidth() / 2.0f) - (pm.M(6.166f) / 2.0f), getHeight() / 2.0f);
        canvas.drawPath(this.c, this.d);
        canvas.restore();
        float M3 = pm.M(60.0f);
        float M4 = pm.M(60.0f);
        ImageReceiver imageReceiver = this.b;
        imageReceiver.g0(pm.M(96.0f) + width, height, M3, M4);
        imageReceiver.g(canvas);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pm.M(100.0f), TLObject.FLAG_30));
    }

    @Override // xue
    public final void updateColors() {
        Paint paint = this.d;
        try {
            int i = eve.y6;
            paint.setColor(eve.v0(null, i, false));
            paint.setColor(eve.v0(null, i, false));
            invalidate();
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    @Override // xue
    public final void addColorKeys(HashSet hashSet) {
    }

    public esa(Context context, cwc cwcVar) {
        super(context);
        Path path = new Path();
        this.c = path;
        Paint paint = new Paint(1);
        this.d = paint;
        ewe eweVar = fwe.a;
        qsa qsaVar = new qsa(this, cwcVar, 60, 0.27f);
        this.a = qsaVar;
        qsaVar.O = (byte) 3;
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.b = imageReceiver;
        imageReceiver.o0(pm.M(30.0f));
        imageReceiver.e0(l8a.b(60, "fragment"));
        paint.setColor(eve.v0(null, eve.y6, false));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeJoin(Paint.Join.ROUND);
        paint.setStrokeWidth(pm.M(2.33f));
        path.rewind();
        path.moveTo(0.0f, -pm.M(8.0f));
        path.lineTo(pm.M(6.166f), 0.0f);
        path.lineTo(0.0f, pm.M(8.0f));
    }
}

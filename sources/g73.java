// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Typeface;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class g73 extends FrameLayout {
    public final p5b a;
    public final ImageView b;
    public boolean c;
    public byte d;

    /* JADX WARN: Multi-variable type inference failed */
    public g73(int i, h8c h8cVar, Context context) {
        super(context);
        this.d = i;
        p5b p5bVar = new p5b(context);
        this.a = p5bVar;
        p5bVar.setTextSize(16);
        p5bVar.setGravity(xo6.a0 ? 5 : 3);
        int i2 = l8c.i6;
        n9c.W(p5bVar, i2, h8cVar);
        p5bVar.setTag(Integer.valueOf(i2));
        addView(p5bVar);
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView);
        setWillNotDraw(false);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.c) {
            canvas.drawLine(cn.M(this.d), getMeasuredHeight() - 1, cn.M(23.0f) + getMeasuredWidth(), getMeasuredHeight(), l8c.h0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int M;
        int i5 = i3 - i;
        p5b p5bVar = this.a;
        int textHeight = ((i4 - i2) - p5bVar.getTextHeight()) / 2;
        boolean z2 = xo6.a0;
        ImageView imageView = this.b;
        if (z2) {
            M = (getMeasuredWidth() - p5bVar.getMeasuredWidth()) - cn.M(imageView.getVisibility() == 0 ? this.d : 25.0f);
        } else {
            M = cn.M(imageView.getVisibility() == 0 ? this.d : 25.0f);
        }
        p5bVar.layout(M, textHeight, p5bVar.getMeasuredWidth() + M, p5bVar.getMeasuredHeight() + textHeight);
        int M2 = !xo6.a0 ? (cn.M(this.d) - imageView.getMeasuredWidth()) / 2 : (i5 - imageView.getMeasuredWidth()) - cn.M(25.0f);
        imageView.layout(M2, 0, imageView.getMeasuredWidth() + M2, imageView.getMeasuredHeight());
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        Typeface typeface = cn.a;
        this.a.measure(j19.g(94.0f, size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(cn.M(20.0f), TLObject.FLAG_30));
        this.b.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(cn.M(50.0f), TLObject.FLAG_30));
        setMeasuredDimension(size, cn.M(50.0f));
    }
}

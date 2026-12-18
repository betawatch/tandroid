// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Typeface;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class c63 extends FrameLayout {
    public final t3b a;
    public final ImageView b;
    public boolean c;
    public byte d;

    /* JADX WARN: Multi-variable type inference failed */
    public c63(int i, f6c f6cVar, Context context) {
        super(context);
        this.d = i;
        t3b t3bVar = new t3b(context);
        this.a = t3bVar;
        t3bVar.setTextSize(16);
        t3bVar.setGravity(on6.a0 ? 5 : 3);
        int i2 = j6c.i6;
        m7c.W(t3bVar, i2, f6cVar);
        t3bVar.setTag(Integer.valueOf(i2));
        addView(t3bVar);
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
            canvas.drawLine(cm.M(this.d), getMeasuredHeight() - 1, cm.M(23.0f) + getMeasuredWidth(), getMeasuredHeight(), j6c.h0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int M;
        int i5 = i3 - i;
        t3b t3bVar = this.a;
        int textHeight = ((i4 - i2) - t3bVar.getTextHeight()) / 2;
        boolean z2 = on6.a0;
        ImageView imageView = this.b;
        if (z2) {
            M = (getMeasuredWidth() - t3bVar.getMeasuredWidth()) - cm.M(imageView.getVisibility() == 0 ? this.d : 25.0f);
        } else {
            M = cm.M(imageView.getVisibility() == 0 ? this.d : 25.0f);
        }
        t3bVar.layout(M, textHeight, t3bVar.getMeasuredWidth() + M, t3bVar.getMeasuredHeight() + textHeight);
        int M2 = !on6.a0 ? (cm.M(this.d) - imageView.getMeasuredWidth()) / 2 : (i5 - imageView.getMeasuredWidth()) - cm.M(25.0f);
        imageView.layout(M2, 0, imageView.getMeasuredWidth() + M2, imageView.getMeasuredHeight());
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        Typeface typeface = cm.a;
        this.a.measure(wz8.f(94.0f, size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(cm.M(20.0f), TLObject.FLAG_30));
        this.b.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(cm.M(50.0f), TLObject.FLAG_30));
        setMeasuredDimension(size, cm.M(50.0f));
    }
}

// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Typeface;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class c43 extends FrameLayout {
    public final tra a;
    public final ImageView b;
    public boolean c;
    public byte d;

    /* JADX WARN: Multi-variable type inference failed */
    public c43(int i, rtb rtbVar, Context context) {
        super(context);
        this.d = i;
        tra traVar = new tra(context);
        this.a = traVar;
        traVar.setTextSize(16);
        traVar.setGravity(of6.a0 ? 5 : 3);
        int i2 = wtb.o6;
        uub.W(traVar, i2, rtbVar);
        traVar.setTag(Integer.valueOf(i2));
        addView(traVar);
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
            canvas.drawLine(ol.M(this.d), getMeasuredHeight() - 1, ol.M(23.0f) + getMeasuredWidth(), getMeasuredHeight(), wtb.j0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int M;
        int i5 = i3 - i;
        tra traVar = this.a;
        int textHeight = ((i4 - i2) - traVar.getTextHeight()) / 2;
        boolean z2 = of6.a0;
        ImageView imageView = this.b;
        if (z2) {
            M = (getMeasuredWidth() - traVar.getMeasuredWidth()) - ol.M(imageView.getVisibility() == 0 ? this.d : 25.0f);
        } else {
            M = ol.M(imageView.getVisibility() == 0 ? this.d : 25.0f);
        }
        traVar.layout(M, textHeight, traVar.getMeasuredWidth() + M, traVar.getMeasuredHeight() + textHeight);
        int M2 = !of6.a0 ? (ol.M(this.d) - imageView.getMeasuredWidth()) / 2 : (i5 - imageView.getMeasuredWidth()) - ol.M(25.0f);
        imageView.layout(M2, 0, imageView.getMeasuredWidth() + M2, imageView.getMeasuredHeight());
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        Typeface typeface = ol.a;
        this.a.measure(np8.f(94.0f, size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(ol.M(20.0f), TLObject.FLAG_30));
        this.b.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(ol.M(50.0f), TLObject.FLAG_30));
        setMeasuredDimension(size, ol.M(50.0f));
    }
}

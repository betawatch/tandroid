// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Typeface;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class a43 extends FrameLayout {
    public final hua a;
    public final ImageView b;
    public boolean c;
    public byte d;

    /* JADX WARN: Multi-variable type inference failed */
    public a43(int i, wie wieVar, Context context) {
        super(context);
        this.d = i;
        hua huaVar = new hua(context);
        this.a = huaVar;
        huaVar.setTextSize(16);
        huaVar.setGravity(ki6.a0 ? 5 : 3);
        int i2 = aje.i6;
        cke.W(huaVar, i2, wieVar);
        huaVar.setTag(Integer.valueOf(i2));
        addView(huaVar);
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
            canvas.drawLine(nm.M(this.d), getMeasuredHeight() - 1, nm.M(23.0f) + getMeasuredWidth(), getMeasuredHeight(), aje.h0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int M;
        int i5 = i3 - i;
        hua huaVar = this.a;
        int textHeight = ((i4 - i2) - huaVar.getTextHeight()) / 2;
        boolean z2 = ki6.a0;
        ImageView imageView = this.b;
        if (z2) {
            M = (getMeasuredWidth() - huaVar.getMeasuredWidth()) - nm.M(imageView.getVisibility() == 0 ? this.d : 25.0f);
        } else {
            M = nm.M(imageView.getVisibility() == 0 ? this.d : 25.0f);
        }
        huaVar.layout(M, textHeight, huaVar.getMeasuredWidth() + M, huaVar.getMeasuredHeight() + textHeight);
        int M2 = !ki6.a0 ? (nm.M(this.d) - imageView.getMeasuredWidth()) / 2 : (i5 - imageView.getMeasuredWidth()) - nm.M(25.0f);
        imageView.layout(M2, 0, imageView.getMeasuredWidth() + M2, imageView.getMeasuredHeight());
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        Typeface typeface = nm.a;
        this.a.measure(vs8.g(94.0f, size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(nm.M(20.0f), TLObject.FLAG_30));
        this.b.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(nm.M(50.0f), TLObject.FLAG_30));
        setMeasuredDimension(size, nm.M(50.0f));
    }
}

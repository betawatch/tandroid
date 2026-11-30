// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Typeface;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class p23 extends FrameLayout {
    public final xpa a;
    public final ImageView b;
    public boolean c;
    public byte d;

    /* JADX WARN: Multi-variable type inference failed */
    public p23(int i, trb trbVar, Context context) {
        super(context);
        this.d = i;
        xpa xpaVar = new xpa(context);
        this.a = xpaVar;
        xpaVar.setTextSize(16);
        xpaVar.setGravity(xd6.a0 ? 5 : 3);
        int i2 = xrb.o6;
        vsb.W(xpaVar, i2, trbVar);
        xpaVar.setTag(Integer.valueOf(i2));
        addView(xpaVar);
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
            canvas.drawLine(hl.M(this.d), getMeasuredHeight() - 1, hl.M(23.0f) + getMeasuredWidth(), getMeasuredHeight(), xrb.j0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int M;
        int i5 = i3 - i;
        xpa xpaVar = this.a;
        int textHeight = ((i4 - i2) - xpaVar.getTextHeight()) / 2;
        boolean z2 = xd6.a0;
        ImageView imageView = this.b;
        if (z2) {
            M = (getMeasuredWidth() - xpaVar.getMeasuredWidth()) - hl.M(imageView.getVisibility() == 0 ? this.d : 25.0f);
        } else {
            M = hl.M(imageView.getVisibility() == 0 ? this.d : 25.0f);
        }
        xpaVar.layout(M, textHeight, xpaVar.getMeasuredWidth() + M, xpaVar.getMeasuredHeight() + textHeight);
        int M2 = !xd6.a0 ? (hl.M(this.d) - imageView.getMeasuredWidth()) / 2 : (i5 - imageView.getMeasuredWidth()) - hl.M(25.0f);
        imageView.layout(M2, 0, imageView.getMeasuredWidth() + M2, imageView.getMeasuredHeight());
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        Typeface typeface = hl.a;
        this.a.measure(tn8.f(94.0f, size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(hl.M(20.0f), TLObject.FLAG_30));
        this.b.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(hl.M(50.0f), TLObject.FLAG_30));
        setMeasuredDimension(size, hl.M(50.0f));
    }
}

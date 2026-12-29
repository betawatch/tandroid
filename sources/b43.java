// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Typeface;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class b43 extends FrameLayout {
    public final bwa a;
    public final ImageView b;
    public boolean c;
    public byte d;

    /* JADX WARN: Multi-variable type inference failed */
    public b43(int i, ule uleVar, Context context) {
        super(context);
        this.d = i;
        bwa bwaVar = new bwa(context);
        this.a = bwaVar;
        bwaVar.setTextSize(16);
        bwaVar.setGravity(fj6.a0 ? 5 : 3);
        int i2 = yle.i6;
        ane.W(bwaVar, i2, uleVar);
        bwaVar.setTag(Integer.valueOf(i2));
        addView(bwaVar);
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
            canvas.drawLine(nm.M(this.d), getMeasuredHeight() - 1, nm.M(23.0f) + getMeasuredWidth(), getMeasuredHeight(), yle.h0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int M;
        int i5 = i3 - i;
        bwa bwaVar = this.a;
        int textHeight = ((i4 - i2) - bwaVar.getTextHeight()) / 2;
        boolean z2 = fj6.a0;
        ImageView imageView = this.b;
        if (z2) {
            M = (getMeasuredWidth() - bwaVar.getMeasuredWidth()) - nm.M(imageView.getVisibility() == 0 ? this.d : 25.0f);
        } else {
            M = nm.M(imageView.getVisibility() == 0 ? this.d : 25.0f);
        }
        bwaVar.layout(M, textHeight, bwaVar.getMeasuredWidth() + M, bwaVar.getMeasuredHeight() + textHeight);
        int M2 = !fj6.a0 ? (nm.M(this.d) - imageView.getMeasuredWidth()) / 2 : (i5 - imageView.getMeasuredWidth()) - nm.M(25.0f);
        imageView.layout(M2, 0, imageView.getMeasuredWidth() + M2, imageView.getMeasuredHeight());
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        Typeface typeface = nm.a;
        this.a.measure(nu8.g(94.0f, size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(nm.M(20.0f), TLObject.FLAG_30));
        this.b.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(nm.M(50.0f), TLObject.FLAG_30));
        setMeasuredDimension(size, nm.M(50.0f));
    }
}

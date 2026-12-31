// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Typeface;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class n23 extends FrameLayout {
    public final kpa a;
    public final ImageView b;
    public boolean c;
    public byte d;

    /* JADX WARN: Multi-variable type inference failed */
    public n23(int i, wue wueVar, Context context) {
        super(context);
        this.d = i;
        kpa kpaVar = new kpa(context);
        this.a = kpaVar;
        kpaVar.setTextSize(16);
        kpaVar.setGravity(rf6.a0 ? 5 : 3);
        int i2 = ave.i6;
        bwe.W(kpaVar, i2, wueVar);
        kpaVar.setTag(Integer.valueOf(i2));
        addView(kpaVar);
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
            canvas.drawLine(pm.M(this.d), getMeasuredHeight() - 1, pm.M(23.0f) + getMeasuredWidth(), getMeasuredHeight(), ave.h0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int M;
        int i5 = i3 - i;
        kpa kpaVar = this.a;
        int textHeight = ((i4 - i2) - kpaVar.getTextHeight()) / 2;
        boolean z2 = rf6.a0;
        ImageView imageView = this.b;
        if (z2) {
            M = (getMeasuredWidth() - kpaVar.getMeasuredWidth()) - pm.M(imageView.getVisibility() == 0 ? this.d : 25.0f);
        } else {
            M = pm.M(imageView.getVisibility() == 0 ? this.d : 25.0f);
        }
        kpaVar.layout(M, textHeight, kpaVar.getMeasuredWidth() + M, kpaVar.getMeasuredHeight() + textHeight);
        int M2 = !rf6.a0 ? (pm.M(this.d) - imageView.getMeasuredWidth()) / 2 : (i5 - imageView.getMeasuredWidth()) - pm.M(25.0f);
        imageView.layout(M2, 0, imageView.getMeasuredWidth() + M2, imageView.getMeasuredHeight());
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        Typeface typeface = pm.a;
        this.a.measure(qp8.g(94.0f, size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(pm.M(20.0f), TLObject.FLAG_30));
        this.b.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(pm.M(50.0f), TLObject.FLAG_30));
        setMeasuredDimension(size, pm.M(50.0f));
    }
}

// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Typeface;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class h43 extends FrameLayout {
    public final tta a;
    public final ImageView b;
    public boolean c;
    public byte d;

    /* JADX WARN: Multi-variable type inference failed */
    public h43(int i, nvb nvbVar, Context context) {
        super(context);
        this.d = i;
        tta ttaVar = new tta(context);
        this.a = ttaVar;
        ttaVar.setTextSize(16);
        ttaVar.setGravity(fg6.a0 ? 5 : 3);
        int i2 = svb.o6;
        qwb.W(ttaVar, i2, nvbVar);
        ttaVar.setTag(Integer.valueOf(i2));
        addView(ttaVar);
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
            canvas.drawLine(ul.M(this.d), getMeasuredHeight() - 1, ul.M(23.0f) + getMeasuredWidth(), getMeasuredHeight(), svb.j0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int M;
        int i5 = i3 - i;
        tta ttaVar = this.a;
        int textHeight = ((i4 - i2) - ttaVar.getTextHeight()) / 2;
        boolean z2 = fg6.a0;
        ImageView imageView = this.b;
        if (z2) {
            M = (getMeasuredWidth() - ttaVar.getMeasuredWidth()) - ul.M(imageView.getVisibility() == 0 ? this.d : 25.0f);
        } else {
            M = ul.M(imageView.getVisibility() == 0 ? this.d : 25.0f);
        }
        ttaVar.layout(M, textHeight, ttaVar.getMeasuredWidth() + M, ttaVar.getMeasuredHeight() + textHeight);
        int M2 = !fg6.a0 ? (ul.M(this.d) - imageView.getMeasuredWidth()) / 2 : (i5 - imageView.getMeasuredWidth()) - ul.M(25.0f);
        imageView.layout(M2, 0, imageView.getMeasuredWidth() + M2, imageView.getMeasuredHeight());
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        Typeface typeface = ul.a;
        this.a.measure(er8.f(94.0f, size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(ul.M(20.0f), TLObject.FLAG_30));
        this.b.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(ul.M(50.0f), TLObject.FLAG_30));
        setMeasuredDimension(size, ul.M(50.0f));
    }
}

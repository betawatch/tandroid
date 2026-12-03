// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Typeface;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class d43 extends FrameLayout {
    public final ura a;
    public final ImageView b;
    public boolean c;
    public byte d;

    /* JADX WARN: Multi-variable type inference failed */
    public d43(int i, stb stbVar, Context context) {
        super(context);
        this.d = i;
        ura uraVar = new ura(context);
        this.a = uraVar;
        uraVar.setTextSize(16);
        uraVar.setGravity(qf6.a0 ? 5 : 3);
        int i2 = wtb.o6;
        uub.W(uraVar, i2, stbVar);
        uraVar.setTag(Integer.valueOf(i2));
        addView(uraVar);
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
            canvas.drawLine(pl.M(this.d), getMeasuredHeight() - 1, pl.M(23.0f) + getMeasuredWidth(), getMeasuredHeight(), wtb.j0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int M;
        int i5 = i3 - i;
        ura uraVar = this.a;
        int textHeight = ((i4 - i2) - uraVar.getTextHeight()) / 2;
        boolean z2 = qf6.a0;
        ImageView imageView = this.b;
        if (z2) {
            M = (getMeasuredWidth() - uraVar.getMeasuredWidth()) - pl.M(imageView.getVisibility() == 0 ? this.d : 25.0f);
        } else {
            M = pl.M(imageView.getVisibility() == 0 ? this.d : 25.0f);
        }
        uraVar.layout(M, textHeight, uraVar.getMeasuredWidth() + M, uraVar.getMeasuredHeight() + textHeight);
        int M2 = !qf6.a0 ? (pl.M(this.d) - imageView.getMeasuredWidth()) / 2 : (i5 - imageView.getMeasuredWidth()) - pl.M(25.0f);
        imageView.layout(M2, 0, imageView.getMeasuredWidth() + M2, imageView.getMeasuredHeight());
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        Typeface typeface = pl.a;
        this.a.measure(op8.f(94.0f, size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(pl.M(20.0f), TLObject.FLAG_30));
        this.b.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(pl.M(50.0f), TLObject.FLAG_30));
        setMeasuredDimension(size, pl.M(50.0f));
    }
}

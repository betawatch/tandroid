// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Typeface;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class e73 extends FrameLayout {
    public final q4b a;
    public final ImageView b;
    public boolean c;
    public byte d;

    /* JADX WARN: Multi-variable type inference failed */
    public e73(int i, z6c z6cVar, Context context) {
        super(context);
        this.d = i;
        q4b q4bVar = new q4b(context);
        this.a = q4bVar;
        q4bVar.setTextSize(16);
        q4bVar.setGravity(uo6.a0 ? 5 : 3);
        int i2 = d7c.i6;
        f8c.W(q4bVar, i2, z6cVar);
        q4bVar.setTag(Integer.valueOf(i2));
        addView(q4bVar);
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
            canvas.drawLine(cn.M(this.d), getMeasuredHeight() - 1, cn.M(23.0f) + getMeasuredWidth(), getMeasuredHeight(), d7c.h0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int M;
        int i5 = i3 - i;
        q4b q4bVar = this.a;
        int textHeight = ((i4 - i2) - q4bVar.getTextHeight()) / 2;
        boolean z2 = uo6.a0;
        ImageView imageView = this.b;
        if (z2) {
            M = (getMeasuredWidth() - q4bVar.getMeasuredWidth()) - cn.M(imageView.getVisibility() == 0 ? this.d : 25.0f);
        } else {
            M = cn.M(imageView.getVisibility() == 0 ? this.d : 25.0f);
        }
        q4bVar.layout(M, textHeight, q4bVar.getMeasuredWidth() + M, q4bVar.getMeasuredHeight() + textHeight);
        int M2 = !uo6.a0 ? (cn.M(this.d) - imageView.getMeasuredWidth()) / 2 : (i5 - imageView.getMeasuredWidth()) - cn.M(25.0f);
        imageView.layout(M2, 0, imageView.getMeasuredWidth() + M2, imageView.getMeasuredHeight());
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        Typeface typeface = cn.a;
        this.a.measure(k09.g(94.0f, size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(cn.M(20.0f), TLObject.FLAG_30));
        this.b.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(cn.M(50.0f), TLObject.FLAG_30));
        setMeasuredDimension(size, cn.M(50.0f));
    }
}

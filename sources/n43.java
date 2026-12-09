// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Typeface;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class n43 extends FrameLayout {
    public final qua a;
    public final ImageView b;
    public boolean c;
    public byte d;

    /* JADX WARN: Multi-variable type inference failed */
    public n43(int i, iwb iwbVar, Context context) {
        super(context);
        this.d = i;
        qua quaVar = new qua(context);
        this.a = quaVar;
        quaVar.setTextSize(16);
        quaVar.setGravity(kh6.a0 ? 5 : 3);
        int i2 = nwb.o6;
        lxb.W(quaVar, i2, iwbVar);
        quaVar.setTag(Integer.valueOf(i2));
        addView(quaVar);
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
            canvas.drawLine(bm.M(this.d), getMeasuredHeight() - 1, bm.M(23.0f) + getMeasuredWidth(), getMeasuredHeight(), nwb.j0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int M;
        int i5 = i3 - i;
        qua quaVar = this.a;
        int textHeight = ((i4 - i2) - quaVar.getTextHeight()) / 2;
        boolean z2 = kh6.a0;
        ImageView imageView = this.b;
        if (z2) {
            M = (getMeasuredWidth() - quaVar.getMeasuredWidth()) - bm.M(imageView.getVisibility() == 0 ? this.d : 25.0f);
        } else {
            M = bm.M(imageView.getVisibility() == 0 ? this.d : 25.0f);
        }
        quaVar.layout(M, textHeight, quaVar.getMeasuredWidth() + M, quaVar.getMeasuredHeight() + textHeight);
        int M2 = !kh6.a0 ? (bm.M(this.d) - imageView.getMeasuredWidth()) / 2 : (i5 - imageView.getMeasuredWidth()) - bm.M(25.0f);
        imageView.layout(M2, 0, imageView.getMeasuredWidth() + M2, imageView.getMeasuredHeight());
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        Typeface typeface = bm.a;
        this.a.measure(js8.f(94.0f, size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(bm.M(20.0f), TLObject.FLAG_30));
        this.b.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(bm.M(50.0f), TLObject.FLAG_30));
        setMeasuredDimension(size, bm.M(50.0f));
    }
}

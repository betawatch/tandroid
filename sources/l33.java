// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Typeface;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class l33 extends FrameLayout {
    public final yoa a;
    public final ImageView b;
    public boolean c;
    public byte d;

    /* JADX WARN: Multi-variable type inference failed */
    public l33(int i, wqb wqbVar, Context context) {
        super(context);
        this.d = i;
        yoa yoaVar = new yoa(context);
        this.a = yoaVar;
        yoaVar.setTextSize(16);
        yoaVar.setGravity(nd6.a0 ? 5 : 3);
        int i2 = brb.o6;
        asb.W(yoaVar, i2, wqbVar);
        yoaVar.setTag(Integer.valueOf(i2));
        addView(yoaVar);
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
            canvas.drawLine(hm.L(this.d), getMeasuredHeight() - 1, hm.L(23.0f) + getMeasuredWidth(), getMeasuredHeight(), brb.j0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int L;
        int i5 = i3 - i;
        yoa yoaVar = this.a;
        int textHeight = ((i4 - i2) - yoaVar.getTextHeight()) / 2;
        boolean z2 = nd6.a0;
        ImageView imageView = this.b;
        if (z2) {
            L = (getMeasuredWidth() - yoaVar.getMeasuredWidth()) - hm.L(imageView.getVisibility() == 0 ? this.d : 25.0f);
        } else {
            L = hm.L(imageView.getVisibility() == 0 ? this.d : 25.0f);
        }
        yoaVar.layout(L, textHeight, yoaVar.getMeasuredWidth() + L, yoaVar.getMeasuredHeight() + textHeight);
        int L2 = !nd6.a0 ? (hm.L(this.d) - imageView.getMeasuredWidth()) / 2 : (i5 - imageView.getMeasuredWidth()) - hm.L(25.0f);
        imageView.layout(L2, 0, imageView.getMeasuredWidth() + L2, imageView.getMeasuredHeight());
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        Typeface typeface = hm.a;
        this.a.measure(um8.f(94.0f, size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(hm.L(20.0f), TLObject.FLAG_30));
        this.b.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(hm.L(50.0f), TLObject.FLAG_30));
        setMeasuredDimension(size, hm.L(50.0f));
    }
}

// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Typeface;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class l43 extends FrameLayout {
    public final kua a;
    public final ImageView b;
    public boolean c;
    public byte d;

    /* JADX WARN: Multi-variable type inference failed */
    public l43(int i, ewb ewbVar, Context context) {
        super(context);
        this.d = i;
        kua kuaVar = new kua(context);
        this.a = kuaVar;
        kuaVar.setTextSize(16);
        kuaVar.setGravity(jh6.a0 ? 5 : 3);
        int i2 = jwb.o6;
        hxb.W(kuaVar, i2, ewbVar);
        kuaVar.setTag(Integer.valueOf(i2));
        addView(kuaVar);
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
            canvas.drawLine(am.M(this.d), getMeasuredHeight() - 1, am.M(23.0f) + getMeasuredWidth(), getMeasuredHeight(), jwb.j0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int M;
        int i5 = i3 - i;
        kua kuaVar = this.a;
        int textHeight = ((i4 - i2) - kuaVar.getTextHeight()) / 2;
        boolean z2 = jh6.a0;
        ImageView imageView = this.b;
        if (z2) {
            M = (getMeasuredWidth() - kuaVar.getMeasuredWidth()) - am.M(imageView.getVisibility() == 0 ? this.d : 25.0f);
        } else {
            M = am.M(imageView.getVisibility() == 0 ? this.d : 25.0f);
        }
        kuaVar.layout(M, textHeight, kuaVar.getMeasuredWidth() + M, kuaVar.getMeasuredHeight() + textHeight);
        int M2 = !jh6.a0 ? (am.M(this.d) - imageView.getMeasuredWidth()) / 2 : (i5 - imageView.getMeasuredWidth()) - am.M(25.0f);
        imageView.layout(M2, 0, imageView.getMeasuredWidth() + M2, imageView.getMeasuredHeight());
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        Typeface typeface = am.a;
        this.a.measure(zr8.f(94.0f, size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(am.M(20.0f), TLObject.FLAG_30));
        this.b.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(am.M(50.0f), TLObject.FLAG_30));
        setMeasuredDimension(size, am.M(50.0f));
    }
}

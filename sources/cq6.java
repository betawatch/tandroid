// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public class cq6 extends FrameLayout {
    public final wva a;
    public final wva b;
    public final ImageView c;
    public boolean d;
    public int e;
    public int f;
    public final ayb h;

    public cq6(Context context, ayb aybVar) {
        super(context);
        this.e = 0;
        this.f = 71;
        this.h = aybVar;
        wva wvaVar = new wva(context);
        this.a = wvaVar;
        gzb.W(wvaVar, eyb.A6, aybVar);
        wvaVar.setTextSize(16);
        wvaVar.setGravity(ii6.a0 ? 5 : 3);
        addView(wvaVar);
        wva wvaVar2 = new wva(context);
        this.b = wvaVar2;
        gzb.W(wvaVar2, eyb.C6, aybVar);
        wvaVar2.setTextSize(16);
        wvaVar2.setGravity(ii6.a0 ? 3 : 5);
        addView(wvaVar2);
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        gzb.s(imageView, eyb.g6, aybVar, PorterDuff.Mode.MULTIPLY);
        addView(imageView);
    }

    public final void a(int i, int i2) {
        wva wvaVar = this.a;
        ayb aybVar = this.h;
        gzb.W(wvaVar, i2, aybVar);
        wvaVar.setTag(Integer.valueOf(i2));
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        ImageView imageView = this.c;
        gzb.s(imageView, i, aybVar, mode);
        imageView.setTag(Integer.valueOf(i));
    }

    public final void b(int i, int i2, String str, boolean z) {
        this.a.l(str, false);
        this.b.setVisibility(4);
        int M = bm.M(i2);
        ImageView imageView = this.c;
        imageView.setPadding(0, M, 0, 0);
        imageView.setImageResource(i);
        this.d = z;
        setWillNotDraw(!z);
    }

    public int getFullHeight() {
        return bm.M(56.0f);
    }

    public wva getTextView() {
        return this.a;
    }

    public wva getValueTextView() {
        return this.b;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.d) {
            int i = this.e;
            ayb aybVar = this.h;
            if (i != 0) {
                eyb.i0.setColor(eyb.u0(i, aybVar));
            }
            canvas.drawLine(bm.M(this.f), getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, this.e != 0 ? eyb.i0 : eyb.T0(aybVar));
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5 = i4 - i2;
        int i6 = i3 - i;
        wva wvaVar = this.b;
        int textHeight = (i5 - wvaVar.getTextHeight()) / 2;
        int M = ii6.a0 ? bm.M(24.0f) : 0;
        wvaVar.layout(M, textHeight, wvaVar.getMeasuredWidth() + M, wvaVar.getMeasuredHeight() + textHeight);
        wva wvaVar2 = this.a;
        int textHeight2 = (i5 - wvaVar2.getTextHeight()) / 2;
        int M2 = !ii6.a0 ? bm.M(this.f) : bm.M(24.0f);
        wvaVar2.layout(M2, textHeight2, wvaVar2.getMeasuredWidth() + M2, wvaVar2.getMeasuredHeight() + textHeight2);
        int M3 = bm.M(9.0f);
        boolean z2 = ii6.a0;
        ImageView imageView = this.c;
        int M4 = !z2 ? bm.M(21.0f) : (i6 - imageView.getMeasuredWidth()) - bm.M(21.0f);
        imageView.layout(M4, M3, imageView.getMeasuredWidth() + M4, imageView.getMeasuredHeight() + M3);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int M = bm.M(48.0f);
        this.b.measure(dt8.f(24.0f, size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(bm.M(20.0f), TLObject.FLAG_30));
        this.a.measure(dt8.f(this.f + 24, size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(bm.M(20.0f), TLObject.FLAG_30));
        this.c.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(M, TLObject.FLAG_31));
        setMeasuredDimension(size, getFullHeight() + (this.d ? 1 : 0));
    }

    public void setDividerColor(int i) {
        this.e = i;
    }

    public void setTextColor(int i) {
        this.a.setTextColor(i);
    }

    public void setTextLeft(int i) {
        this.f = i;
        requestLayout();
    }
}

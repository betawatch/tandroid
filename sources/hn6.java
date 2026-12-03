// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public class hn6 extends FrameLayout {
    public final tra a;
    public final tra b;
    public final ImageView c;
    public boolean d;
    public int e;
    public int f;

    public hn6(Context context) {
        super(context);
        this.e = 0;
        this.f = 71;
        tra traVar = new tra(context);
        this.a = traVar;
        uub.W(traVar, wtb.G6, null);
        traVar.setTextSize(16);
        traVar.setGravity(of6.a0 ? 5 : 3);
        addView(traVar);
        tra traVar2 = new tra(context);
        this.b = traVar2;
        uub.W(traVar2, wtb.I6, null);
        traVar2.setTextSize(16);
        traVar2.setGravity(of6.a0 ? 3 : 5);
        addView(traVar2);
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        uub.s(imageView, wtb.m6, null, PorterDuff.Mode.MULTIPLY);
        addView(imageView);
    }

    public final void a(int i, int i2) {
        tra traVar = this.a;
        uub.W(traVar, i2, null);
        traVar.setTag(Integer.valueOf(i2));
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        ImageView imageView = this.c;
        uub.s(imageView, i, null, mode);
        imageView.setTag(Integer.valueOf(i));
    }

    public final void b(int i, int i2, String str, boolean z) {
        this.a.l(str, false);
        this.b.setVisibility(4);
        int M = ol.M(i2);
        ImageView imageView = this.c;
        imageView.setPadding(0, M, 0, 0);
        imageView.setImageResource(i);
        this.d = z;
        setWillNotDraw(!z);
    }

    public int getFullHeight() {
        return ol.M(56.0f);
    }

    public tra getTextView() {
        return this.a;
    }

    public tra getValueTextView() {
        return this.b;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.d) {
            int i = this.e;
            if (i != 0) {
                wtb.k0.setColor(wtb.w0(null, i, false));
            }
            canvas.drawLine(ol.M(this.f), getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, this.e != 0 ? wtb.k0 : wtb.j0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5 = i4 - i2;
        int i6 = i3 - i;
        tra traVar = this.b;
        int textHeight = (i5 - traVar.getTextHeight()) / 2;
        int M = of6.a0 ? ol.M(24.0f) : 0;
        traVar.layout(M, textHeight, traVar.getMeasuredWidth() + M, traVar.getMeasuredHeight() + textHeight);
        tra traVar2 = this.a;
        int textHeight2 = (i5 - traVar2.getTextHeight()) / 2;
        int M2 = !of6.a0 ? ol.M(this.f) : ol.M(24.0f);
        traVar2.layout(M2, textHeight2, traVar2.getMeasuredWidth() + M2, traVar2.getMeasuredHeight() + textHeight2);
        int M3 = ol.M(9.0f);
        boolean z2 = of6.a0;
        ImageView imageView = this.c;
        int M4 = !z2 ? ol.M(21.0f) : (i6 - imageView.getMeasuredWidth()) - ol.M(21.0f);
        imageView.layout(M4, M3, imageView.getMeasuredWidth() + M4, imageView.getMeasuredHeight() + M3);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int M = ol.M(48.0f);
        this.b.measure(np8.f(24.0f, size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(ol.M(20.0f), TLObject.FLAG_30));
        this.a.measure(np8.f(this.f + 24, size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(ol.M(20.0f), TLObject.FLAG_30));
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

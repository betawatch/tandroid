// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public class kn6 extends FrameLayout {
    public final kpa a;
    public final kpa b;
    public final ImageView c;
    public boolean d;
    public int e;
    public int f;
    public final wue h;

    public kn6(Context context, wue wueVar) {
        super(context);
        this.e = 0;
        this.f = 71;
        this.h = wueVar;
        kpa kpaVar = new kpa(context);
        this.a = kpaVar;
        bwe.W(kpaVar, ave.A6, wueVar);
        kpaVar.setTextSize(16);
        kpaVar.setGravity(rf6.a0 ? 5 : 3);
        addView(kpaVar);
        kpa kpaVar2 = new kpa(context);
        this.b = kpaVar2;
        bwe.W(kpaVar2, ave.C6, wueVar);
        kpaVar2.setTextSize(16);
        kpaVar2.setGravity(rf6.a0 ? 3 : 5);
        addView(kpaVar2);
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        bwe.s(imageView, ave.g6, wueVar, PorterDuff.Mode.MULTIPLY);
        addView(imageView);
    }

    public final void a(int i, int i2) {
        kpa kpaVar = this.a;
        wue wueVar = this.h;
        bwe.W(kpaVar, i2, wueVar);
        kpaVar.setTag(Integer.valueOf(i2));
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        ImageView imageView = this.c;
        bwe.s(imageView, i, wueVar, mode);
        imageView.setTag(Integer.valueOf(i));
    }

    public final void b(int i, int i2, String str, boolean z) {
        this.a.l(str, false);
        this.b.setVisibility(4);
        int M = pm.M(i2);
        ImageView imageView = this.c;
        imageView.setPadding(0, M, 0, 0);
        imageView.setImageResource(i);
        this.d = z;
        setWillNotDraw(!z);
    }

    public int getFullHeight() {
        return pm.M(56.0f);
    }

    public kpa getTextView() {
        return this.a;
    }

    public kpa getValueTextView() {
        return this.b;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.d) {
            int i = this.e;
            wue wueVar = this.h;
            if (i != 0) {
                ave.i0.setColor(ave.u0(i, wueVar));
            }
            canvas.drawLine(pm.M(this.f), getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, this.e != 0 ? ave.i0 : ave.V0(wueVar));
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5 = i4 - i2;
        int i6 = i3 - i;
        kpa kpaVar = this.b;
        int textHeight = (i5 - kpaVar.getTextHeight()) / 2;
        int M = rf6.a0 ? pm.M(24.0f) : 0;
        kpaVar.layout(M, textHeight, kpaVar.getMeasuredWidth() + M, kpaVar.getMeasuredHeight() + textHeight);
        kpa kpaVar2 = this.a;
        int textHeight2 = (i5 - kpaVar2.getTextHeight()) / 2;
        int M2 = !rf6.a0 ? pm.M(this.f) : pm.M(24.0f);
        kpaVar2.layout(M2, textHeight2, kpaVar2.getMeasuredWidth() + M2, kpaVar2.getMeasuredHeight() + textHeight2);
        int M3 = pm.M(9.0f);
        boolean z2 = rf6.a0;
        ImageView imageView = this.c;
        int M4 = !z2 ? pm.M(21.0f) : (i6 - imageView.getMeasuredWidth()) - pm.M(21.0f);
        imageView.layout(M4, M3, imageView.getMeasuredWidth() + M4, imageView.getMeasuredHeight() + M3);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int M = pm.M(48.0f);
        this.b.measure(qp8.g(24.0f, size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(pm.M(20.0f), TLObject.FLAG_30));
        this.a.measure(qp8.g(this.f + 24, size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(pm.M(20.0f), TLObject.FLAG_30));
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

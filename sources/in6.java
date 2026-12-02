// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public class in6 extends FrameLayout {
    public final ura a;
    public final ura b;
    public final ImageView c;
    public boolean d;
    public int e;
    public int f;

    public in6(Context context) {
        super(context);
        this.e = 0;
        this.f = 71;
        ura uraVar = new ura(context);
        this.a = uraVar;
        vub.W(uraVar, xtb.G6, null);
        uraVar.setTextSize(16);
        uraVar.setGravity(pf6.a0 ? 5 : 3);
        addView(uraVar);
        ura uraVar2 = new ura(context);
        this.b = uraVar2;
        vub.W(uraVar2, xtb.I6, null);
        uraVar2.setTextSize(16);
        uraVar2.setGravity(pf6.a0 ? 3 : 5);
        addView(uraVar2);
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        vub.s(imageView, xtb.m6, null, PorterDuff.Mode.MULTIPLY);
        addView(imageView);
    }

    public final void a(int i, int i2) {
        ura uraVar = this.a;
        vub.W(uraVar, i2, null);
        uraVar.setTag(Integer.valueOf(i2));
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        ImageView imageView = this.c;
        vub.s(imageView, i, null, mode);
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

    public ura getTextView() {
        return this.a;
    }

    public ura getValueTextView() {
        return this.b;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.d) {
            int i = this.e;
            if (i != 0) {
                xtb.k0.setColor(xtb.w0(null, i, false));
            }
            canvas.drawLine(ol.M(this.f), getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, this.e != 0 ? xtb.k0 : xtb.j0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5 = i4 - i2;
        int i6 = i3 - i;
        ura uraVar = this.b;
        int textHeight = (i5 - uraVar.getTextHeight()) / 2;
        int M = pf6.a0 ? ol.M(24.0f) : 0;
        uraVar.layout(M, textHeight, uraVar.getMeasuredWidth() + M, uraVar.getMeasuredHeight() + textHeight);
        ura uraVar2 = this.a;
        int textHeight2 = (i5 - uraVar2.getTextHeight()) / 2;
        int M2 = !pf6.a0 ? ol.M(this.f) : ol.M(24.0f);
        uraVar2.layout(M2, textHeight2, uraVar2.getMeasuredWidth() + M2, uraVar2.getMeasuredHeight() + textHeight2);
        int M3 = ol.M(9.0f);
        boolean z2 = pf6.a0;
        ImageView imageView = this.c;
        int M4 = !z2 ? ol.M(21.0f) : (i6 - imageView.getMeasuredWidth()) - ol.M(21.0f);
        imageView.layout(M4, M3, imageView.getMeasuredWidth() + M4, imageView.getMeasuredHeight() + M3);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int M = ol.M(48.0f);
        this.b.measure(op8.f(24.0f, size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(ol.M(20.0f), TLObject.FLAG_30));
        this.a.measure(op8.f(this.f + 24, size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(ol.M(20.0f), TLObject.FLAG_30));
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

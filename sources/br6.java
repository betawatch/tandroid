// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public class br6 extends FrameLayout {
    public final bwa a;
    public final bwa b;
    public final ImageView c;
    public boolean d;
    public int e;
    public int f;
    public final ule h;

    public br6(Context context, ule uleVar) {
        super(context);
        this.e = 0;
        this.f = 71;
        this.h = uleVar;
        bwa bwaVar = new bwa(context);
        this.a = bwaVar;
        ane.W(bwaVar, yle.A6, uleVar);
        bwaVar.setTextSize(16);
        bwaVar.setGravity(fj6.a0 ? 5 : 3);
        addView(bwaVar);
        bwa bwaVar2 = new bwa(context);
        this.b = bwaVar2;
        ane.W(bwaVar2, yle.C6, uleVar);
        bwaVar2.setTextSize(16);
        bwaVar2.setGravity(fj6.a0 ? 3 : 5);
        addView(bwaVar2);
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        ane.s(imageView, yle.g6, uleVar, PorterDuff.Mode.MULTIPLY);
        addView(imageView);
    }

    public final void a(int i, int i2) {
        bwa bwaVar = this.a;
        ule uleVar = this.h;
        ane.W(bwaVar, i2, uleVar);
        bwaVar.setTag(Integer.valueOf(i2));
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        ImageView imageView = this.c;
        ane.s(imageView, i, uleVar, mode);
        imageView.setTag(Integer.valueOf(i));
    }

    public final void b(int i, int i2, String str, boolean z) {
        this.a.l(str, false);
        this.b.setVisibility(4);
        int M = nm.M(i2);
        ImageView imageView = this.c;
        imageView.setPadding(0, M, 0, 0);
        imageView.setImageResource(i);
        this.d = z;
        setWillNotDraw(!z);
    }

    public int getFullHeight() {
        return nm.M(56.0f);
    }

    public bwa getTextView() {
        return this.a;
    }

    public bwa getValueTextView() {
        return this.b;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.d) {
            int i = this.e;
            ule uleVar = this.h;
            if (i != 0) {
                yle.i0.setColor(yle.u0(i, uleVar));
            }
            canvas.drawLine(nm.M(this.f), getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, this.e != 0 ? yle.i0 : yle.V0(uleVar));
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5 = i4 - i2;
        int i6 = i3 - i;
        bwa bwaVar = this.b;
        int textHeight = (i5 - bwaVar.getTextHeight()) / 2;
        int M = fj6.a0 ? nm.M(24.0f) : 0;
        bwaVar.layout(M, textHeight, bwaVar.getMeasuredWidth() + M, bwaVar.getMeasuredHeight() + textHeight);
        bwa bwaVar2 = this.a;
        int textHeight2 = (i5 - bwaVar2.getTextHeight()) / 2;
        int M2 = !fj6.a0 ? nm.M(this.f) : nm.M(24.0f);
        bwaVar2.layout(M2, textHeight2, bwaVar2.getMeasuredWidth() + M2, bwaVar2.getMeasuredHeight() + textHeight2);
        int M3 = nm.M(9.0f);
        boolean z2 = fj6.a0;
        ImageView imageView = this.c;
        int M4 = !z2 ? nm.M(21.0f) : (i6 - imageView.getMeasuredWidth()) - nm.M(21.0f);
        imageView.layout(M4, M3, imageView.getMeasuredWidth() + M4, imageView.getMeasuredHeight() + M3);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int M = nm.M(48.0f);
        this.b.measure(nu8.g(24.0f, size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(nm.M(20.0f), TLObject.FLAG_30));
        this.a.measure(nu8.g(this.f + 24, size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(nm.M(20.0f), TLObject.FLAG_30));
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
